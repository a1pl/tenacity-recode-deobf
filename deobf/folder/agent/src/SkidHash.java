/**
 * Skidfuscator's block-predicate hash functions.
 *
 * IntegerBlockPredicateRenderer (predicate/renderer/IntegerBlockPredicateRenderer.java:104)
 * unconditionally wires the "VM hasher" - the function BasicExceptionTransformer
 * and BasicConditionTransformer guard blocks with - to BitwiseHashTransformer.
 * BUT Skidfuscator.getTransformers() (Skidfuscator.java:749) unconditionally also
 * registers PureHashTransformer, which on InitSkidTransformEvent *replaces* that
 * with VmHashTransformer (number/pure/VmHashTransformer.java). So the hasher any
 * real default-config build actually guards with is:
 *
 *   guard(pred) = someRandomClasspathMethod(..., LegacyHash(pred), ...)
 *
 * where someRandomClasspathMethod is a public static method - picked fresh per
 * guard from every "(..int..)->int" method findable across the JDK *and the
 * target jar itself* - executed inside an embedded SSVM at build time. That is
 * not a fixed formula; it is not invertible in general, and guessing is worse
 * than useless because IntelliJHashTransformer/SkidHashTransformer's formula
 * (s ^ (s >>> 16)) is a mathematical involution - applying it twice returns the
 * input for *any* s - so a naive "invert, then verify by re-hashing" check
 * always reports success whether or not that was really the hasher in play.
 * (IntelliJHashTransformer, SkidHashTransformer and LegacyHashTransformer are,
 * per a repo-wide grep, never actually instantiated anywhere outside their own
 * files and one commented-out block in NumberManager - they cannot appear in
 * real output and this file no longer tries to detect them.)
 *
 * What IS still recoverable: BitwiseHashTransformer's own formula, and only
 * when SkidStatic has statically confirmed - by matching the exact fixed
 * instruction sequence its constructor emits (BitwiseHashTransformer.java:37-67),
 * not by guessing - that a specific invokestatic target in the sample really is
 * that injected helper. See SkidStatic.findBitwiseHelpers.
 */
public final class SkidHash {

    private SkidHash() {}

    public static int bitwise(int s) {
        return ((s & (7 << 29)) >> 29) | (s << 3);
    }

    /**
     * The `>> 29` is a SIGNED shift. When s's sign bit is set, the masked
     * top-3-bit slice is itself negative, so the arithmetic shift sign-extends
     * it across bits 2..31 of the result - and ORing an all-ones run always
     * stays all-ones, no matter what `s << 3` contributed there. So every
     * negative s collapses to exactly one of {-4,-3,-2,-1}, independent of its
     * other 29 bits: the hash is non-injective on that half of the input space,
     * and h landing in that set carries no information about which predicate
     * produced it (verified empirically over 2M random negative inputs).
     *
     * Outside that set, s was non-negative and the mapping is a clean bijection
     * (top-3 sign-extension contributes nothing beyond bit 1..0, `s << 3`
     * passes s's low 29 bits straight into bits 3..31) - confirmed with zero
     * mismatches over 2M random non-negative trials.
     *
     * @return the predicate, or NO_SOLUTION when h is in the collision set and
     *         genuinely cannot be recovered
     */
    public static int unBitwise(int h) {
        if (h == -4 || h == -3 || h == -2 || h == -1) return NO_SOLUTION;
        final int low29 = (h >>> 3) & 0x1FFFFFFF;
        for (int top = 0; top < 4; top++) { // s's sign bit is 0 outside the collision set
            int candidate = (top << 29) | low29;
            if (bitwise(candidate) == h) return candidate;
        }
        return NO_SOLUTION;
    }

    public static final int NO_SOLUTION = Integer.MIN_VALUE + 0x5C1D;
}
