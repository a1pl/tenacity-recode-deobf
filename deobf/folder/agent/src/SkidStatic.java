import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.IntInsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TryCatchBlockNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.JarOutputStream;

/**
 * Static Skidfuscator control-flow cleaner.
 *
 * Six passes, run per method:
 *
 *   0. HELPER FINGERPRINTING (jar-wide, before any class is touched)
 *      Finds the one injected static (I)I method matching
 *      BitwiseHashTransformer's fixed instruction sequence byte-for-byte
 *      (number/hash/impl/BitwiseHashTransformer.java:37-67). This is the ONLY
 *      guard hasher whose formula is invertible, and confirming it by shape -
 *      not by guessing - is what makes pass 4 safe. See the note on
 *      PureHashTransformer below for why this matters.
 *
 *   1. TRAP DETECTION      Locates the "fuckup" blocks Skidfuscator branches to
 *                          when a guard fails: `new <Ex>(); athrow` with a
 *                          no-arg constructor (util/cfg/Blocks.java).
 *
 *   2. DEAD BRANCH REMOVAL Any conditional jump into a trap is never taken at
 *                          runtime by construction - Skidfuscator guarantees
 *                          this regardless of which hash function guards it -
 *                          so the branch becomes the equivalent stack pop.
 *
 *   3. OPAQUE FOLDING      BasicConditionTransformer routes real branches
 *                          through a stub: `if (hash(pred)==K) goto real; goto
 *                          trap;`. The compare always holds, so it collapses to
 *                          `goto real`. Also hash-independent.
 *
 *   4. NUMBER DECRYPTION   NumberTransformer emits `LDC enc; <predicate-expr>;
 *                          IXOR`. Recovering the plaintext needs the block's
 *                          predicate VALUE, which only pass 0's confirmed
 *                          bitwise helper can supply - see the limitation note
 *                          below before relying on this pass.
 *
 *   5. DEAD-COMPUTATION STRIP  Cleans up the arithmetic orphaned by passes 2-4.
 *
 * ---------------------------------------------------------------------------
 * IMPORTANT LIMITATION - read before trusting pass 4's output on a real sample
 * ---------------------------------------------------------------------------
 * IntegerBlockPredicateRenderer.java:104 wires the guard hasher to
 * BitwiseHashTransformer unconditionally - but Skidfuscator.getTransformers()
 * (Skidfuscator.java:749) unconditionally ALSO registers PureHashTransformer,
 * which immediately replaces it with VmHashTransformer
 * (number/pure/VmHashTransformer.java). That wrapper hashes the predicate with
 * LegacyHashTransformer's formula and feeds it as one argument to a
 * *randomly chosen public static method scraped from the entire JDK and app
 * classpath*, executed inside an embedded SSVM at build time to bake in the
 * expected result. That is not a fixed formula and is not statically
 * invertible - so on a default-config build, most guards will be reported as
 * "unrecoverable (non-bitwise guard)" in the log, and that is the CORRECT,
 * honest answer, not a bug. Passes 1-3 do not depend on inversion at all and
 * remain fully reliable regardless: trap-unreachability is guaranteed by
 * Skidfuscator's own construction, independent of which function guards it.
 *
 * Frames are recomputed on output, with hierarchy lookups degrading to
 * java/lang/Object so unresolvable sample types don't lose the whole class.
 *
 * Usage:
 *   java -cp skid-agent.jar SkidStatic <in.jar> <out.jar> [--report r.txt]
 */
public final class SkidStatic {

    private SkidStatic() {}

    private static final Set<String> TRAP_EXCEPTIONS = new HashSet<>(java.util.Arrays.asList(
            "java/lang/IllegalAccessException",
            "java/io/IOException",
            "java/lang/RuntimeException",
            "java/lang/ArrayStoreException"
    ));

    /** owner+"."+name+desc of every jar-wide confirmed BitwiseHashTransformer helper. */
    private static Set<String> BITWISE_HELPERS = Collections.emptySet();

    static final class Stats {
        int classes, methods, traps, deadBranches, foldedConditions, numbers, deadComputations;
        int bitwiseHelpersFound, guardsResolved, guardsUnrecoverable, throwBridgesFolded;
        final Map<String, Integer> recoveredPredicates = new LinkedHashMap<>();
    }

    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            System.err.println("usage: SkidStatic <in.jar> <out.jar> [--report r.txt]");
            System.exit(2);
        }
        Path in = Paths.get(args[0]);
        Path out = Paths.get(args[1]);
        Path report = null;
        for (int i = 2; i < args.length; i++) {
            if ("--report".equals(args[i]) && i + 1 < args.length) report = Paths.get(args[++i]);
        }

        Stats stats = new Stats();
        List<String> log = new ArrayList<>();

        // ---- phase 0: load every entry once; parse class nodes up front so the
        // helper fingerprint scan can see the whole jar before any class is edited.
        List<String> order = new ArrayList<>();
        Map<String, byte[]> originals = new LinkedHashMap<>();
        Map<String, ClassNode> parsed = new LinkedHashMap<>();

        try (JarFile jar = new JarFile(in.toFile())) {
            Enumeration<JarEntry> entries = jar.entries();
            while (entries.hasMoreElements()) {
                JarEntry entry = entries.nextElement();
                byte[] data = readAll(jar, entry);
                order.add(entry.getName());
                originals.put(entry.getName(), data);

                if (entry.getName().endsWith(".class")) {
                    try {
                        ClassNode cn = new ClassNode();
                        new ClassReader(data).accept(cn, 0);
                        parsed.put(entry.getName(), cn);
                    } catch (Throwable t) {
                        log.add("!! failed to parse " + entry.getName() + ": " + t);
                    }
                }
            }
        }

        // ---- phase 1: jar-wide bitwise-helper fingerprint scan (static only).
        Set<String> bitwiseHelpers = new LinkedHashSet<>();
        for (ClassNode cn : parsed.values()) {
            for (MethodNode mn : cn.methods) {
                if (matchesBitwiseHelper(mn)) {
                    bitwiseHelpers.add(helperKey(cn.name, mn.name, mn.desc));
                }
            }
        }
        BITWISE_HELPERS = bitwiseHelpers;
        stats.bitwiseHelpersFound = bitwiseHelpers.size();
        for (String h : bitwiseHelpers) log.add("confirmed bitwise-hash helper: " + h);

        // ---- phase 2: clean each class, using the confirmed-helper registry.
        try (JarOutputStream jos = new JarOutputStream(Files.newOutputStream(out))) {
            for (String name : order) {
                byte[] data = originals.get(name);
                ClassNode cn = parsed.get(name);
                if (cn != null) {
                    try {
                        data = process(cn, stats, log, data);
                    } catch (Throwable t) {
                        log.add("!! failed to clean " + name + ": " + t);
                        data = originals.get(name);
                    }
                }
                JarEntry copy = new JarEntry(name);
                jos.putNextEntry(copy);
                jos.write(data);
                jos.closeEntry();
            }
        }

        System.out.println("=== SkidStatic ===");
        System.out.println("  classes processed   : " + stats.classes);
        System.out.println("  methods processed    : " + stats.methods);
        System.out.println("  bitwise helpers found: " + stats.bitwiseHelpersFound);
        System.out.println("  throw-bridges folded  : " + stats.throwBridgesFolded);
        System.out.println("  trap blocks found    : " + stats.traps);
        System.out.println("  dead branches cut     : " + stats.deadBranches);
        System.out.println("  opaque conds folded   : " + stats.foldedConditions);
        System.out.println("  guards resolved       : " + stats.guardsResolved);
        System.out.println("  guards unrecoverable  : " + stats.guardsUnrecoverable);
        System.out.println("  numbers decrypted     : " + stats.numbers);
        System.out.println("  dead computations     : " + stats.deadComputations);
        System.out.println("  wrote " + out);

        if (report != null) {
            try (PrintWriter pw = new PrintWriter(Files.newBufferedWriter(report))) {
                pw.println("# SkidStatic report");
                pw.println("# recovered block predicates (method @guard-literal = predicate)");
                for (Map.Entry<String, Integer> e : stats.recoveredPredicates.entrySet()) {
                    pw.println("  " + e.getKey() + " = " + e.getValue());
                }
                pw.println();
                pw.println("# events");
                for (String l : log) pw.println(l);
            }
            System.out.println("  report -> " + report);
        }
    }

    static byte[] process(ClassNode cn, Stats stats, List<String> log) {
        stats.classes++;

        boolean changed = false;
        for (MethodNode mn : cn.methods) {
            if (mn.instructions == null || mn.instructions.size() == 0) continue;
            stats.methods++;
            changed |= clean(cn, mn, stats, log);
        }
        if (!changed) return null; // caller falls back to the original bytes

        // Frames must be recomputed: removing branches leaves stale stackmap
        // entries at offsets that are no longer jump targets, which the verifier
        // rejects. Obfuscated samples routinely reference types that are not on
        // our classpath, so the hierarchy lookup degrades to Object instead of
        // throwing and losing the whole class.
        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_FRAMES) {
            @Override
            protected String getCommonSuperClass(String type1, String type2) {
                try {
                    return super.getCommonSuperClass(type1, type2);
                } catch (RuntimeException e) {
                    return "java/lang/Object";
                }
            }
        };
        cn.accept(cw);
        return cw.toByteArray();
    }

    static byte[] process(ClassNode cn, Stats stats, List<String> log, byte[] fallback) {
        byte[] result = process(cn, stats, log);
        return result != null ? result : fallback;
    }

    static boolean clean(ClassNode cn, MethodNode mn, Stats stats, List<String> log) {
        InsnList insns = mn.instructions;
        String id = cn.name + "." + mn.name + mn.desc;
        boolean changed = false;

        // --- pass 0: fold BasicRangeTransformer's goto->throw->catch indirection.
        // Independent of trap detection below (it has its own trap-shaped check
        // inline) since a method can carry one without the other, e.g. under
        // WeakRandomSkipStrategy skipping every block for BasicExceptionTransformer.
        int foldedBridges = foldThrowBridges(cn, mn, log);
        if (foldedBridges > 0) {
            stats.throwBridgesFolded += foldedBridges;
            changed = true;
        }

        Set<LabelNode> traps = findTraps(insns);
        if (traps.isEmpty()) return changed;
        stats.traps += traps.size();

        Set<AbstractInsnNode> consumed = new HashSet<>();

        // --- passes 1+2+4: cut branches into traps, harvesting the guard's
        // predicate (when the hasher is a confirmed bitwise helper) to decrypt
        // any numbers XOR-encrypted against it earlier in the same block.
        for (AbstractInsnNode insn = insns.getFirst(); insn != null; ) {
            AbstractInsnNode next = insn.getNext();
            if (!(insn instanceof JumpInsnNode)) { insn = next; continue; }

            JumpInsnNode jump = (JumpInsnNode) insn;
            if (!traps.contains(jump.label)) { insn = next; continue; }

            AbstractInsnNode literalInsn = prevReal(jump.getPrevious());
            if (literalInsn != null && constantOf(literalInsn) != NO_CONST) {
                int predicate = resolvePredicate(literalInsn, stats);
                if (predicate != SkidHash.NO_SOLUTION) {
                    stats.recoveredPredicates.put(id + " @" + constantOf(literalInsn), predicate);
                    stats.numbers += decryptNumbers(insns, jump, predicate, consumed, log, id);
                }
            }

            AbstractInsnNode replacement = popFor(jump.getOpcode());
            if (replacement != null) {
                insns.set(jump, replacement);
                stats.deadBranches++;
                changed = true;
                log.add("cut dead branch in " + id);
            }
            insn = next;
        }

        // --- pass 3: fold always-true opaque conditions into a direct goto.
        // Hash-independent: the stub's true branch is always taken by
        // construction, regardless of which function computed the compare.
        for (AbstractInsnNode insn = insns.getFirst(); insn != null; ) {
            AbstractInsnNode next = insn.getNext();
            if (insn.getOpcode() == Opcodes.IF_ICMPEQ) {
                JumpInsnNode jump = (JumpInsnNode) insn;
                AbstractInsnNode after = nextReal(jump.getNext());
                if (after instanceof JumpInsnNode
                        && after.getOpcode() == Opcodes.GOTO
                        && traps.contains(((JumpInsnNode) after).label)) {
                    insns.set(jump, new InsnNode(Opcodes.POP2));
                    insns.set(after, new JumpInsnNode(Opcodes.GOTO, jump.label));
                    stats.foldedConditions++;
                    changed = true;
                    log.add("folded opaque condition in " + id);
                }
            }
            insn = next;
        }

        // --- pass 5: strip the now-dead predicate/hash arithmetic left feeding pops.
        int stripped = stripDeadPure(insns);
        if (stripped > 0) {
            stats.deadComputations += stripped;
            changed = true;
            log.add("stripped " + stripped + " dead computations in " + id);
        }

        return changed;
    }

    /**
     * A trap block ends in `new <trapEx>(); athrow` with a no-arg constructor -
     * what Blocks.exception emits. The throw is not necessarily first in the
     * block: BasicExceptionTransformer prepends a self-referential poison guard
     * at index 0 (an always-taken jump to the block's own label - an
     * anti-tampering trip wire, not something reachable in normal flow), so the
     * sequence is matched wherever it sits and the enclosing label is taken as
     * the trap entry. Requiring the ()V constructor keeps this off genuine
     * throw sites, which nearly always pass a message.
     */
    static Set<LabelNode> findTraps(InsnList insns) {
        Set<LabelNode> traps = new HashSet<>();
        for (AbstractInsnNode insn = insns.getFirst(); insn != null; insn = insn.getNext()) {
            if (!isTrapThrowAt(insn)) continue;
            for (AbstractInsnNode back = insn.getPrevious(); back != null; back = back.getPrevious()) {
                if (back instanceof LabelNode) { traps.add((LabelNode) back); break; }
            }
        }
        return traps;
    }

    /** True when `insn` starts `new <trapEx>(); athrow` with a no-arg constructor. */
    static boolean isTrapThrowAt(AbstractInsnNode insn) {
        if (!(insn instanceof TypeInsnNode) || insn.getOpcode() != Opcodes.NEW) return false;
        if (!TRAP_EXCEPTIONS.contains(((TypeInsnNode) insn).desc)) return false;

        AbstractInsnNode b = nextReal(insn.getNext());
        if (b == null || b.getOpcode() != Opcodes.DUP) return false;

        AbstractInsnNode c = nextReal(b.getNext());
        if (!(c instanceof MethodInsnNode) || c.getOpcode() != Opcodes.INVOKESPECIAL) return false;
        MethodInsnNode ctor = (MethodInsnNode) c;
        if (!"<init>".equals(ctor.name) || !"()V".equals(ctor.desc)) return false;

        AbstractInsnNode d = nextReal(c.getNext());
        return d != null && d.getOpcode() == Opcodes.ATHROW;
    }

    /**
     * Folds BasicRangeTransformer's indirection for a plain `goto target`:
     *
     *   entry: goto bridge
     *   bridge: if hash(pred)==K goto blockThrow   // always true, see below
     *           aconst_null; athrow                // never reached
     *   blockThrow: new <trapEx>(); athrow          // always what actually runs
     *   (try [bridge,blockThrow] catch <trapEx> -> handler)
     *   handler: pop; goto target
     *
     * The fold needs no hash inversion: whichever way the guard really
     * evaluates, the false arm throws a bare `null`, which raises a
     * NullPointerException that the surrounding catch (typed to a *different*
     * exception - whatever BasicRangeTransformer picked) does not match. That
     * would propagate uncaught and crash a program Skidfuscator guarantees
     * behaves identically to the original, so the false arm can never
     * legitimately run - the same "one arm structurally cannot survive"
     * argument pass 3 uses for BasicConditionTransformer's stubs, just with a
     * type-mismatched throw standing in for an unreachable branch target.
     *
     * Conservative on purpose: skipped entirely unless the handler is exactly
     * `pop; goto`, the try range's only conditional jump lands on a confirmed
     * trap throw, and exactly one jump in the whole method targets the try's
     * start label. Only that single inbound jump is rewritten; the now-dead
     * bridge/throw/handler bytecode is left in place (still valid, just
     * unreachable) rather than risk deleting something this pass got wrong
     * about, and the try-catch table entry is dropped since nothing reaches it.
     */
    static int foldThrowBridges(ClassNode cn, MethodNode mn, List<String> log) {
        if (mn.tryCatchBlocks == null || mn.tryCatchBlocks.isEmpty()) return 0;
        InsnList insns = mn.instructions;
        String id = cn.name + "." + mn.name + mn.desc;

        List<TryCatchBlockNode> fold = new ArrayList<>();
        Map<TryCatchBlockNode, LabelNode> redirectTo = new LinkedHashMap<>();

        for (TryCatchBlockNode tcb : mn.tryCatchBlocks) {
            AbstractInsnNode h1 = nextReal(tcb.handler.getNext());
            if (h1 == null || h1.getOpcode() != Opcodes.POP) continue;
            AbstractInsnNode h2 = nextReal(h1.getNext());
            if (!(h2 instanceof JumpInsnNode) || h2.getOpcode() != Opcodes.GOTO) continue;

            JumpInsnNode guard = null;
            for (AbstractInsnNode n = tcb.start; n != null && n != tcb.end; n = n.getNext()) {
                if (n instanceof JumpInsnNode && isConditionalJump(n.getOpcode())) { guard = (JumpInsnNode) n; break; }
            }
            if (guard == null) continue;

            AbstractInsnNode nullPush = nextReal(guard.getNext());
            if (nullPush == null || nullPush.getOpcode() != Opcodes.ACONST_NULL) continue;
            AbstractInsnNode nullThrow = nextReal(nullPush.getNext());
            if (nullThrow == null || nullThrow.getOpcode() != Opcodes.ATHROW) continue;

            if (!isTrapThrowAt(nextReal(guard.label))) continue;

            List<JumpInsnNode> inbound = new ArrayList<>();
            for (AbstractInsnNode n = insns.getFirst(); n != null; n = n.getNext()) {
                if (n instanceof JumpInsnNode && ((JumpInsnNode) n).label == tcb.start) inbound.add((JumpInsnNode) n);
            }
            if (inbound.size() != 1) continue; // not the bespoke-per-goto shape; be conservative

            redirectTo.put(tcb, ((JumpInsnNode) h2).label);
            fold.add(tcb);
        }

        for (TryCatchBlockNode tcb : fold) {
            LabelNode real = redirectTo.get(tcb);
            for (AbstractInsnNode n = insns.getFirst(); n != null; n = n.getNext()) {
                if (n instanceof JumpInsnNode && ((JumpInsnNode) n).label == tcb.start) {
                    ((JumpInsnNode) n).label = real;
                }
            }
            log.add("folded throw-bridge in " + id);
        }
        mn.tryCatchBlocks.removeAll(fold);
        return fold.size();
    }

    static boolean isConditionalJump(int opcode) {
        switch (opcode) {
            case Opcodes.IFEQ: case Opcodes.IFNE: case Opcodes.IFLT: case Opcodes.IFGE:
            case Opcodes.IFGT: case Opcodes.IFLE: case Opcodes.IFNULL: case Opcodes.IFNONNULL:
            case Opcodes.IF_ICMPEQ: case Opcodes.IF_ICMPNE: case Opcodes.IF_ICMPLT: case Opcodes.IF_ICMPGE:
            case Opcodes.IF_ICMPGT: case Opcodes.IF_ICMPLE: case Opcodes.IF_ACMPEQ: case Opcodes.IF_ACMPNE:
                return true;
            default:
                return false;
        }
    }

    /**
     * Resolves the block predicate for a guard whose compared literal is
     * `literalInsn`, ONLY when the hash computation immediately preceding it is
     * an invokestatic to a jar-confirmed BitwiseHashTransformer helper.
     *
     * Any other shape - an unrecognized invokestatic (VmHashTransformer's
     * classpath-scraped wrapper, almost certainly what a default-config build
     * uses), or anything else - is reported as unrecoverable rather than
     * guessed at. See the class-level doc comment for why guessing here would
     * be actively misleading.
     */
    static int resolvePredicate(AbstractInsnNode literalInsn, Stats stats) {
        AbstractInsnNode hashEnd = prevReal(literalInsn.getPrevious());
        if (hashEnd instanceof MethodInsnNode && hashEnd.getOpcode() == Opcodes.INVOKESTATIC) {
            MethodInsnNode call = (MethodInsnNode) hashEnd;
            if ("(I)I".equals(call.desc) && BITWISE_HELPERS.contains(helperKey(call.owner, call.name, call.desc))) {
                int predicate = SkidHash.unBitwise(constantOf(literalInsn));
                if (predicate != SkidHash.NO_SOLUTION) {
                    stats.guardsResolved++;
                    return predicate;
                }
            }
        }
        stats.guardsUnrecoverable++;
        return SkidHash.NO_SOLUTION;
    }

    static String helperKey(String owner, String name, String desc) {
        return owner + "." + name + desc;
    }

    /**
     * BitwiseHashTransformer's constructor (number/hash/impl/BitwiseHashTransformer.java:37-67)
     * emits this exact 12-instruction sequence every time - only the method's
     * name is randomized, never its body - so matching it byte-for-byte is a
     * sound, zero-execution fingerprint: ILOAD v; CONST 7; CONST 29; ISHL;
     * IAND; CONST 29; ISHR; ILOAD v; CONST 3; ISHL; IOR; IRETURN.
     */
    static boolean matchesBitwiseHelper(MethodNode mn) {
        if ((mn.access & Opcodes.ACC_STATIC) == 0) return false;
        if (!"(I)I".equals(mn.desc)) return false;

        List<AbstractInsnNode> ops = new ArrayList<>();
        for (AbstractInsnNode n = mn.instructions.getFirst(); n != null; n = n.getNext()) {
            if (n.getOpcode() >= 0) ops.add(n);
        }
        if (ops.size() != 12) return false;

        Integer v = varOf(ops.get(0), Opcodes.ILOAD);
        if (v == null) return false;
        return constantOf(ops.get(1)) == 7
                && constantOf(ops.get(2)) == 29
                && ops.get(3).getOpcode() == Opcodes.ISHL
                && ops.get(4).getOpcode() == Opcodes.IAND
                && constantOf(ops.get(5)) == 29
                && ops.get(6).getOpcode() == Opcodes.ISHR
                && v.equals(varOf(ops.get(7), Opcodes.ILOAD))
                && constantOf(ops.get(8)) == 3
                && ops.get(9).getOpcode() == Opcodes.ISHL
                && ops.get(10).getOpcode() == Opcodes.IOR
                && ops.get(11).getOpcode() == Opcodes.IRETURN;
    }

    static Integer varOf(AbstractInsnNode n, int opcode) {
        return (n instanceof VarInsnNode && n.getOpcode() == opcode) ? ((VarInsnNode) n).var : null;
    }

    /**
     * Folds `LDC enc; <predicate-expr>; IXOR` back to a plain literal for every
     * XOR in the guarded block, where <predicate-expr> may be arbitrarily many
     * instructions - DriverTransformer/InterproceduralTransformer route most
     * real methods' predicates through multi-level XOR chains (an extra
     * trailing int parameter threading a per-call-group value, itself XORed
     * against a per-class value), not a single local load, so matching only a
     * single instruction here would silently miss the common case.
     *
     * The two operands are told apart structurally, not by guessing: only
     * NumberTransformer emits a bare compile-time literal as one XOR operand -
     * every predicate-derivation XOR combines two already-derived
     * sub-expressions (var loads, field loads, nested XORs), never a literal -
     * so "one operand is a single constant instruction, the other is an
     * arbitrary pure run" reliably identifies the encryption site and nothing
     * else, including the guard's own internal hash XOR sitting right next to it.
     */
    static int decryptNumbers(InsnList insns, AbstractInsnNode guard, int predicate,
                              Set<AbstractInsnNode> consumed, List<String> log, String id) {
        List<AbstractInsnNode> xors = new ArrayList<>();
        for (AbstractInsnNode insn = guard.getPrevious(); insn != null; insn = insn.getPrevious()) {
            if (insn instanceof LabelNode) break; // block boundary
            if (insn.getOpcode() == Opcodes.IXOR) xors.add(insn);
        }

        int count = 0;
        for (AbstractInsnNode xor : xors) {
            if (consumed.contains(xor)) continue;

            List<AbstractInsnNode> predRange = findPureValueRun(xor, 1);
            if (predRange == null || predRange.isEmpty() || overlaps(predRange, consumed)) continue;

            AbstractInsnNode constInsn = prevReal(predRange.get(0).getPrevious());
            if (constInsn == null || consumed.contains(constInsn)) continue;
            int enc = constantOf(constInsn);
            if (enc == NO_CONST) continue;

            int plain = enc ^ predicate;
            insns.insertBefore(constInsn, pushInt(plain));
            insns.remove(constInsn);
            for (AbstractInsnNode n : predRange) insns.remove(n);
            insns.remove(xor);

            consumed.add(constInsn);
            consumed.addAll(predRange);
            consumed.add(xor);

            log.add("decrypted number in " + id + ": " + enc + " ^ " + predicate + " = " + plain);
            count++;
        }
        return count;
    }

    static boolean overlaps(List<AbstractInsnNode> range, Set<AbstractInsnNode> consumed) {
        for (AbstractInsnNode n : range) if (consumed.contains(n)) return true;
        return false;
    }

    static final int NO_CONST = Integer.MIN_VALUE + 0x4B1D;

    static int constantOf(AbstractInsnNode n) {
        if (n == null) return NO_CONST;
        int op = n.getOpcode();
        if (op >= Opcodes.ICONST_M1 && op <= Opcodes.ICONST_5) return op - Opcodes.ICONST_0;
        if (n instanceof IntInsnNode && (op == Opcodes.BIPUSH || op == Opcodes.SIPUSH)) {
            return ((IntInsnNode) n).operand;
        }
        if (n instanceof LdcInsnNode && ((LdcInsnNode) n).cst instanceof Integer) {
            return (Integer) ((LdcInsnNode) n).cst;
        }
        return NO_CONST;
    }

    static AbstractInsnNode pushInt(int value) {
        if (value >= -1 && value <= 5) return new InsnNode(Opcodes.ICONST_0 + value);
        if (value >= Byte.MIN_VALUE && value <= Byte.MAX_VALUE) return new IntInsnNode(Opcodes.BIPUSH, value);
        if (value >= Short.MIN_VALUE && value <= Short.MAX_VALUE) return new IntInsnNode(Opcodes.SIPUSH, value);
        return new LdcInsnNode(value);
    }

    /** Stack-neutral replacement for a removed conditional jump. */
    static AbstractInsnNode popFor(int opcode) {
        switch (opcode) {
            case Opcodes.IF_ICMPEQ: case Opcodes.IF_ICMPNE:
            case Opcodes.IF_ICMPLT: case Opcodes.IF_ICMPGE:
            case Opcodes.IF_ICMPGT: case Opcodes.IF_ICMPLE:
            case Opcodes.IF_ACMPEQ: case Opcodes.IF_ACMPNE:
                return new InsnNode(Opcodes.POP2);
            case Opcodes.IFEQ: case Opcodes.IFNE:
            case Opcodes.IFLT: case Opcodes.IFGE:
            case Opcodes.IFGT: case Opcodes.IFLE:
            case Opcodes.IFNULL: case Opcodes.IFNONNULL:
                return new InsnNode(Opcodes.POP);
            default:
                return null; // GOTO/JSR: not a predicate guard, leave it alone
        }
    }

    /**
     * Removes side-effect-free computations whose only consumer is a POP/POP2
     * that pass 2 or 3 introduced - the leftover hash/predicate arithmetic.
     * Reuses the same backward pure-range scanner as pass 4.
     */
    static int stripDeadPure(InsnList insns) {
        List<AbstractInsnNode> pops = new ArrayList<>();
        for (AbstractInsnNode insn = insns.getFirst(); insn != null; insn = insn.getNext()) {
            if (insn.getOpcode() == Opcodes.POP || insn.getOpcode() == Opcodes.POP2) pops.add(insn);
        }

        Set<AbstractInsnNode> consumed = new HashSet<>();
        int removed = 0;
        for (AbstractInsnNode pop : pops) {
            if (consumed.contains(pop)) continue;
            int need = pop.getOpcode() == Opcodes.POP ? 1 : 2;

            List<AbstractInsnNode> doomed = findPureValueRun(pop, need);
            if (doomed == null || overlaps(doomed, consumed)) continue;

            for (AbstractInsnNode d : doomed) insns.remove(d);
            insns.remove(pop);
            consumed.addAll(doomed);
            consumed.add(pop);
            removed += doomed.size();
        }
        return removed;
    }

    /**
     * Backward-scans the pure instruction range immediately preceding `end`
     * that nets to producing exactly `need` stack values - i.e. the operand(s)
     * `end` consumes. Returns the range in forward order, or null if it isn't
     * fully pure or doesn't balance (crosses a block boundary, hits an unknown
     * opcode, etc). Works for arbitrarily complex sub-expressions since it
     * simulates stack depth rather than assuming any fixed shape.
     */
    static List<AbstractInsnNode> findPureValueRun(AbstractInsnNode end, int need) {
        List<AbstractInsnNode> collected = new ArrayList<>();
        AbstractInsnNode cur = prevReal(end.getPrevious());
        while (need > 0) {
            if (cur == null) return null;
            int[] effect = pureEffect(cur);
            if (effect == null || effect[0] > need) return null;
            need = need - effect[0] + effect[1];
            collected.add(cur);
            cur = prevReal(cur.getPrevious());
        }
        Collections.reverse(collected);
        return collected;
    }

    /**
     * @return {produced, consumed} slot counts for side-effect-free single-slot
     *         instructions, or null if the instruction may have side effects
     */
    static int[] pureEffect(AbstractInsnNode n) {
        int op = n.getOpcode();
        if (op >= Opcodes.ICONST_M1 && op <= Opcodes.ICONST_5) return new int[]{1, 0};
        switch (op) {
            case Opcodes.BIPUSH: case Opcodes.SIPUSH:
            case Opcodes.ILOAD: case Opcodes.FLOAD: case Opcodes.ALOAD:
                return new int[]{1, 0};
            case Opcodes.DUP:
                return new int[]{2, 1};
            case Opcodes.INEG:
                return new int[]{1, 1};
            case Opcodes.IXOR: case Opcodes.IOR: case Opcodes.IAND:
            case Opcodes.IADD: case Opcodes.ISUB: case Opcodes.IMUL:
            case Opcodes.ISHL: case Opcodes.ISHR: case Opcodes.IUSHR:
                return new int[]{1, 2};
            case Opcodes.LDC: {
                Object cst = ((LdcInsnNode) n).cst;
                // long/double occupy two slots and would unbalance the count
                return (cst instanceof Long || cst instanceof Double) ? null : new int[]{1, 0};
            }
            case Opcodes.GETSTATIC: {
                String desc = ((FieldInsnNode) n).desc;
                if ("J".equals(desc) || "D".equals(desc)) return null;
                return new int[]{1, 0}; // reading a static field cannot mutate state
            }
            case Opcodes.INVOKESTATIC: {
                // Only a jar-confirmed bitwise-hash helper is trusted as pure -
                // never an arbitrary invokestatic, which could be anything.
                if (n instanceof MethodInsnNode) {
                    MethodInsnNode call = (MethodInsnNode) n;
                    if ("(I)I".equals(call.desc) && BITWISE_HELPERS.contains(helperKey(call.owner, call.name, call.desc))) {
                        return new int[]{1, 1};
                    }
                }
                return null;
            }
            default:
                return null; // invokes, stores, array ops: assume side effects
        }
    }

    /** Next actual opcode, skipping labels, line numbers and frames. */
    static AbstractInsnNode nextReal(AbstractInsnNode n) {
        while (n != null && n.getOpcode() < 0) n = n.getNext();
        return n;
    }

    /** Previous actual opcode; stops (returns null) at a block boundary. */
    static AbstractInsnNode prevReal(AbstractInsnNode n) {
        while (n != null && n.getOpcode() < 0) {
            if (n instanceof LabelNode) return null;
            n = n.getPrevious();
        }
        return n;
    }

    static byte[] readAll(JarFile jar, JarEntry entry) throws IOException {
        try (java.io.InputStream is = jar.getInputStream(entry);
             java.io.ByteArrayOutputStream bos = new java.io.ByteArrayOutputStream()) {
            byte[] buf = new byte[8192];
            int r;
            while ((r = is.read(buf)) != -1) bos.write(buf, 0, r);
            return bos.toByteArray();
        }
    }
}
