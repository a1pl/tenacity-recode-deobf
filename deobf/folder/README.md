# Skidfuscator deobfuscation toolkit

Tooling for analysing Java malware obfuscated with
[Skidfuscator](https://github.com/skidfuscatordev/skidfuscator-java-obfuscator).
Every pattern here was derived from the obfuscator's own transformer sources
(`dev.skidfuscator.obfuscator.transform.impl.*`) rather than guessed from
samples, so the passes target what it actually emits — and every claim of
"recoverable" below was verified empirically, not assumed (see the hasher
section — the obvious closed-form guess for the guard hasher was wrong on
~half of all inputs, and a naive "invert then verify" check couldn't have
caught it because the wrong formula still self-verifies for any input).

## What Skidfuscator does, and how each part is attacked

| Obfuscator transformer | Emitted shape | Handled by |
|---|---|---|
| `StringTransformerV2` (+ V3 generators) | `decryptor(byte[], int)` / `(byte[], byte[], int)` XOR stubs | `skid_triage.py` locates, agent recovers plaintext |
| `NumberTransformer` / `XorNumberTransformer` | `LDC enc; <predicate-expr>; IXOR` | `SkidStatic` pass 4 (needs a resolved predicate — see below) |
| `BasicExceptionTransformer` | `if (hash(pred) != K) goto trap` | `SkidStatic` passes 1–2 (hash-independent) |
| `BasicConditionTransformer` | real branch routed via `if (hash(pred) == K) goto real; goto trap` | `SkidStatic` pass 3 (hash-independent) |
| `InterproceduralTransformer` / `DriverTransformer` | extra trailing `int` param on every non-entry method, XORed into the callee's predicate | absorbed by pass 4's multi-instruction scanner, not "unwrapped" — see Limitations |
| `InstanceOfHashTransformer`, `StringEquals(IgnoreCase)HashTransformer` | `instanceof`/`.equals()` routed through `sdk/SDK.checkType`/`sdk/SDK.hash`, comparison target replaced by its xx3 hash | flagged by `skid_triage.py`, not reversed (needs XXH3 — see Limitations) |
| `AhegaoTransformer` | one unused `private static String[]` field of ASCII art per class | flagged by `skid_triage.py` as pure noise |
| `BasicRangeTransformer` | every plain `goto` rerouted through a fake `throw`/`catch` (see below) | `SkidStatic` pass 0, hash-independent |

## Small, cheaply-exploitable bugs found while reading the source

A few things the obfuscator does that are weaker than they look, found by reading
rather than guessed:

- **Every plain `goto` gets a fake `throw`/`catch` wrapped around it, and it
  folds for free.** `BasicRangeTransformer` is in the default pipeline and
  rewrites *every* `UnconditionalJumpStmt` into: jump to a bridge block that
  evaluates a guard; on true, jump to a block that throws some exception type;
  a surrounding try/catch (typed to that same exception) catches it and jumps
  to the real target; on false, the bridge throws a bare `null`. That `null`
  throw is the tell: it raises a `NullPointerException`, which the catch
  clause (typed to whatever *other* exception `BasicRangeTransformer` picked)
  does not match — so if that arm ever ran, it would propagate uncaught and
  crash a program Skidfuscator guarantees behaves identically to the
  original. It can't legitimately run, so the guard is unconditionally true
  by construction, and the whole chain folds to a single `goto realTarget` —
  **without inverting anything**, the same structural argument pass 3 already
  uses for `BasicConditionTransformer`'s stubs. This turned out to be the
  single highest-value pass to add: it fires on essentially every `goto` in
  the program, independent of which guard hasher is active.
- **Switch/case dispatch never uses the hard-to-invert `VmHashTransformer`.**
  `SwitchTransformer` re-hashes every case label via `NumberManager.randomHasher()`
  — but despite the name, that method is hardcoded to always return
  `skidfuscator.getLegacyHasher()`; the actual random-selection line is
  commented out (and the array it would have picked from is empty, so calling
  it as originally written would throw). Switch case obfuscation is therefore
  always the one hasher `SkidStatic` doesn't currently attack — but unlike the
  main guard path, the key space here is small and enumerable (the table size
  is visible directly in the bytecode), so it's brute-forceable once a
  block's predicate is known, without needing a closed-form inverse. Not
  implemented yet — flagged here as the next concrete lever if switch-heavy
  methods matter for a given sample.
- **The trap exception type is drawn from a 4-element array with
  `RandomUtil.nextInt(length - 1)`** in both `Blocks.exception0` and
  `RandomUtil.nextException()` — an off-by-one that means the 4th entry
  (`ArrayStoreException`) can never actually be selected. Only `IllegalAccessException`,
  `IOException`, and `RuntimeException` ever appear as trap types in practice.
  Harmless to over-include in a detection set (as `SkidStatic`'s
  `TRAP_EXCEPTIONS` does), but confirms the signature can be narrower than it
  looks.
- **`NegationTransformer` and `BasicSimplifierTransformer` are dead code** —
  defined, but never instantiated anywhere in `Skidfuscator.getTransformers()`.
  They cannot appear in real output from this codebase. If you ever do see
  Negation's shape (a constant preceded by one or two `ineg`s), it needs no
  predicate at all: `LDC c; ineg` → `-c`, `LDC c; ineg; ineg` → `c`.
- **`CaesarEncryptionGenerator.decryptStatic` ships a single hardcoded global
  key** (`{1728, 733, 772, 3772}`), but it's unreachable too — `StringTransformerV2`
  (the only string transformer the default pipeline registers) only ever
  selects among the three V3 generators. Worth checking for only if a sample
  turns out to come from a different/older Skidfuscator build than this
  repo's `HEAD`.

## The guard hasher — the part that determines how much of this actually works

Skidfuscator XORs numeric constants against a per-block predicate integer, and
guards blocks by comparing a **hash** of that same integer against a literal
baked into the bytecode. If that hash is invertible, the guard literal leaks
the predicate — which is the same key that encrypts numbers in that block.
Whether that's actually true depends on which hasher is wired in, and the
obfuscator's own source has two contradictory answers:

- `IntegerBlockPredicateRenderer.java:104` unconditionally sets the guard
  hasher to `BitwiseHashTransformer`.
- `Skidfuscator.java:749` unconditionally *also* registers
  `PureHashTransformer`, which immediately overwrites that with
  `VmHashTransformer` (`number/pure/VmHashTransformer.java`).

`VmHashTransformer` hashes the predicate with `LegacyHashTransformer`'s
formula, then feeds it as one argument to a **public static method picked at
random from the entire JDK + app classpath** (any `(..int..)->int` signature
qualifies), executed inside an embedded SSVM at build time to bake in the
expected result. That is not a fixed formula and is **not statically
invertible** — on a default-config build, most guards will be reported as
`guards unrecoverable` in `SkidStatic`'s output, and that is the correct,
honest answer, not a bug. `IntelliJHashTransformer`, `SkidHashTransformer` and
`LegacyHashTransformer` are, per a repo-wide grep, never actually instantiated
anywhere outside their own files — they cannot appear in real output, so
`SkidStatic` doesn't try to detect them.

The one hasher that **is** still recoverable is `BitwiseHashTransformer`
itself, whenever it's used directly (an older/custom config, or wherever
`VmHashTransformer`'s scan doesn't apply). `SkidStatic` confirms it by
matching the *exact* fixed 12-instruction sequence its constructor always
emits — never by guessing. That distinction matters: `s ^ (s >>> 16)`
(IntelliJ/Skid's formula) is a mathematical involution, so "invert the guard
literal, then verify by re-hashing" *always* reports success, whether or not
that was really the hasher in play. An earlier version of this tool did
exactly that and would have silently produced wrong predicates. Bitwise's own
formula turned out to have a sharper trap:

```
((s & (7 << 29)) >> 29) | (s << 3)      // note: >> is a SIGNED shift
```

Verified empirically over 2M random trials each: every negative `s` collapses
to exactly one of `{-4, -3, -2, -1}`, independent of its other 29 bits — the
sign-extension from the arithmetic shift ORs an all-ones run across bits
2–31, swallowing whatever `s << 3` put there. So a guard literal in that set
carries no information about which predicate produced it, and `SkidHash`
reports it as unrecoverable rather than returning an arbitrary guess. Outside
that set the mapping is a clean bijection (confirmed with zero mismatches over
2M trials), and recovery is exact.

## Layout

```
triage/skid_triage.py   static triage over javap output - no execution
agent/src/SkidAgent     -javaagent that logs decrypted strings at runtime
agent/src/SkidLogger    bootstrap-loaded sink for recovered plaintext
agent/src/SkidHash      BitwiseHashTransformer's formula and its verified inverse
agent/src/SkidStatic    static CFG cleaner (7 passes)
agent/src/SkidDebugger  JDI-based runtime hook - no bytecode modification
debug/skid_debug.py     Python IPC consumer for SkidDebugger's JSON-lines stream
agent/build.ps1         builds skid-agent.jar with ASM shaded in
```

## Build

```powershell
.\agent\build.ps1
```

Needs a JDK and a matching `asm-9.x.jar` + `asm-tree-9.x.jar` pair; the script
finds them in your Gradle/Maven caches, or drop both next to `build.ps1`.

## 1. Triage (safe — never executes the sample)

```powershell
python triage\skid_triage.py sample.jar --json triage.json
```

Reports:
- candidate string decryptor methods, with variant, call-site counts, and any
  predicate keys visible as literals
- hash-wrapped `instanceof`/`.equals()` call sites — flagged, not decoded (the
  hidden value needs an XXH3 implementation to brute-force, or a runtime read)
- Ahegao decoy fields — flagged as pure noise, safe to ignore entirely
- the most control-flow-flattened classes

## 2. Static cleaning (safe)

```powershell
java -cp agent\skid-agent.jar SkidStatic sample.jar sample-clean.jar --report report.txt
```

Passes:

0. **Throw-bridge folding** — collapses `BasicRangeTransformer`'s
   `goto`→`throw`→`catch` indirection (see above) back to a direct `goto`.
   Runs independently of everything below: hash-independent, and doesn't need
   trap detection to have found anything first. Conservative — skipped
   entirely unless the handler is exactly `pop; goto`, the guard's true arm
   lands on a confirmed trap throw, and exactly one jump in the method targets
   the bridge.
1. **Helper fingerprinting** (jar-wide, before any class is touched) — finds
   every injected static `(I)I` method matching `BitwiseHashTransformer`'s
   fixed instruction sequence byte-for-byte. This is what pass 5 trusts, and
   only this — never a bare formula guess.
2. **Trap detection** — finds `new <Ex>(); athrow` blocks (`Blocks.exception`),
   matched on the no-arg constructor to stay off genuine throw sites.
3. **Dead branch removal** — conditional jumps into a trap are never taken by
   construction, *regardless of which function guards them*, so they become
   the equivalent stack pop.
4. **Opaque folding** — always-true stub blocks collapse to a direct `goto`.
   Also hash-independent.
5. **Number decryption** — only for guards resolved via a confirmed bitwise
   helper. Folds `LDC enc; <predicate-expr>; IXOR` back to a literal, where
   `<predicate-expr>` may be arbitrarily many instructions — a backward
   stack-effect scanner finds its exact boundary rather than assuming a single
   local load, because `InterproceduralTransformer`/`DriverTransformer` route
   most real methods' predicates through multi-level XOR chains, not a bare
   `ILOAD`.
6. **Dead-computation strip** — removes the arithmetic orphaned by passes 3–5,
   conservatively: only side-effect-free instructions (plus confirmed bitwise
   helper calls) are ever deleted; anything else aborts that fold.

Passes can interact usefully across a method: pass 0 severs the only live path
into a `BasicRangeTransformer` bridge, which leaves its guard for pass 3 to
"cut" as a dead branch (harmless — it's already unreachable dead code by that
point) and its arithmetic for pass 6 to strip, all in one run.

Frames are recomputed on output, with hierarchy lookups degrading to
`java/lang/Object` so unresolvable sample types don't lose the class.

Feed `sample-clean.jar` to CFR/Fernflower — dead branches and opaque stubs are
gone, and whatever numbers had a resolvable guard now read literally.

## 3. Runtime recovery — two ways

Both execute the sample. **Use an isolated VM for anything you didn't write
yourself** — for your own project, running it locally is exactly the point.
Either way, only code paths that actually execute produce anything; drive the
program toward what you care about.

### 3a. javaagent (bytecode instrumentation)

```powershell
java -javaagent:agent\skid-agent.jar=out=strings.txt,include=com/evil,stacks=true -jar sample.jar
```

| Option | Meaning |
|---|---|
| `out=` | output file (default `skid-strings.txt`) |
| `include=` | only instrument this package prefix — keep it narrow |
| `stacks=true` | record call stacks, showing *where* each string is used |

Output is `[key] owner.method -> "plaintext"`, deduplicated.

### 3b. JDI debugger (no bytecode touched at all) — `SkidDebugger` + `skid_debug.py`

```powershell
python debug\skid_debug.py sample.jar [mainClass] [--json report.json] [-- program-args...]
```

Instead of rewriting the class to log values, this attaches a real Java
debugger (`com.sun.jdi`, ships with the JDK — no extra dependency) and hooks
method entry/exit directly on the live stack frame:

- Every method matching the string-decryptor signature gets a
  `MethodExitRequest` — `MethodExitEvent.returnValue()` hands back the
  **actual decrypted `String` object**, generically, regardless of which V3
  generator variant produced it. No XOR algorithm needs to be known at all.
- Every method statically confirmed as `BitwiseHashTransformer`'s helper (the
  same fingerprint `SkidStatic` uses — `SkidDebugger` calls
  `SkidStatic.matchesBitwiseHelper` directly, same package, zero duplication)
  gets a precise `BreakpointRequest` at its entry location — argument 0,
  read via `getArgumentValues()`, is the block's **live runtime predicate**.
  No hash inversion, no `VmHashTransformer` unpredictability to work around —
  the JVM already evaluated it; this just reads the answer off the frame.

Candidates are found by statically pre-scanning the jar (reusing
`SkidStatic`'s proven fingerprints) *before* launch, so only classes that
actually contain something worth watching get instrumented — JDI's per-event
cost stays low even on a program that does plenty else.

**IPC**: `SkidDebugger` prints one JSON object per line to stdout (`{"type":
"string"|"predicate"|"exit", ...}`); the target's *own* stdout/stderr are
redirected to `SkidDebugger`'s stderr, prefixed `[out]`/`[err]`, so they never
interleave with the JSON-lines protocol. `skid_debug.py` launches
`SkidDebugger` as a subprocess, streams the target's console live, parses the
JSON lines into a report, and can dump the full structured report with
`--json`. Talk to `SkidDebugger` from anything else the same way — it's just
newline-delimited JSON on a pipe.

Recovered predicates from 3b feed directly back into `SkidStatic --report`
output — the same `owner.method(desc)` keys — as an independent, runtime-verified
cross-check of what pass 5's static inversion claims.

## Limitations

- **On a default-config build, most guards resolve to "unrecoverable."** This
  is the single biggest scope boundary — see the hasher section above. Passes
  2–4 (trap removal, dead-branch cut, opaque fold) don't need a resolved
  predicate and stay fully reliable regardless; only pass 5 (number
  decryption) needs one.
- Blocks with no guard at all (an exception check wasn't inserted on them —
  `WeakRandomSkipStrategy` skips some blocks probabilistically) have no guard
  literal to recover a predicate from either, even when other blocks in the
  same method resolve fine. Predicates are per-block, not shared.
- The hash-wrapped `instanceof`/`.equals()` calls (`InstanceOfHashTransformer`,
  `StringEquals(IgnoreCase)HashTransformer`) are flagged, not reversed. Doing
  so needs an XXH3 (`sdk.LongHashFunction.xx3`) implementation to brute-force
  candidate strings against the visible hash — not attempted here.
- The trap heuristic keys on a bare no-arg exception throw. Real code that
  throws `new RuntimeException()` with no message could in principle match —
  check `--report` if a cleaned method misbehaves.
- Skidfuscator's virtualized-string generator variant is not handled by the
  triage script's decryptor patterns.

## Next step worth taking

`BytesClinitV3` keeps its key array in a static field, and the per-call key is
the block predicate. Wherever `SkidStatic` resolves that predicate (a
confirmed-bitwise guard on the same block) and the key array is a plain `()[B`
factory, those strings are decryptable **fully statically** — no execution.
That would close part of the gap the runtime agent currently fills, on
whatever fraction of guards aren't `VmHashTransformer`-wrapped.
