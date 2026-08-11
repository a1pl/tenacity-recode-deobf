package net.minecraft.block.state.pattern;

import com.google.common.base.MoreObjects;
import com.google.common.base.Predicate;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.LoadingCache;
import net.minecraft.block.state.BlockWorldState;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3i;
import net.minecraft.world.World;

public class BlockPattern {
    private final Predicate<BlockWorldState>[][][] blockMatches;
    private final int fingerLength;
    private final int thumbLength;
    private final int palmLength;

    public BlockPattern(Predicate<BlockWorldState>[][][] par0) {
        this.blockMatches = par0;
        this.fingerLength = par0.length;
        if (this.fingerLength > 0) {
            this.thumbLength = par0[0].length;
            if (this.thumbLength > 0) {
                this.palmLength = par0[0][0].length;
            } else {
                this.palmLength = 0;
            }
        } else {
            this.thumbLength = 0;
            this.palmLength = 0;
        }
    }

    public int getThumbLength() {
        return this.thumbLength;
    }

    public int getPalmLength() {
        return this.palmLength;
    }

    private BlockPattern.PatternHelper checkPatternAt(
        BlockPos par0, EnumFacing par1, EnumFacing par2, LoadingCache<BlockPos, BlockWorldState> par3
    ) {
        for (int var5 = 0; var5 < this.palmLength; var5++) {
            for (int var6 = 0; var6 < this.thumbLength; var6++) {
                for (int var7 = 0; var7 < this.fingerLength; var7++) {
                    if (!this.blockMatches[var7][var6][var5]
                        .apply(par3.getUnchecked(translateOffset(par0, par1, par2, var5, var6, var7)))) {
                        return null;
                    }
                }
            }
        }

        return new BlockPattern.PatternHelper(
            par0, par1, par2, par3, this.palmLength, this.thumbLength, this.fingerLength
        );
    }

    public BlockPattern.PatternHelper match(World par0, BlockPos par1) {
        LoadingCache var3 = func_181627_a(par0, false);
        int var4 = Math.max(Math.max(this.palmLength, this.thumbLength), this.fingerLength);

        for (BlockPos var6 : BlockPos.getAllInBox(par1, par1.add(var4 - 1, var4 - 1, var4 - 1))) {
            for (EnumFacing var10 : EnumFacing.values()) {
                for (EnumFacing var14 : EnumFacing.values()) {
                    if (var14 != var10 && var14 != var10.getOpposite()) {
                        BlockPattern.PatternHelper var15 = this.checkPatternAt(var6, var10, var14, var3);
                        if (var15 != null) {
                            return var15;
                        }
                    }
                }
            }
        }

        return null;
    }

    public static LoadingCache<BlockPos, BlockWorldState> func_181627_a(World par0, boolean par1) {
        return CacheBuilder.newBuilder().build(new BlockPattern.CacheLoader(par0, par1));
    }

    protected static BlockPos translateOffset(
        BlockPos par0, EnumFacing par1, EnumFacing par2, int par3, int par4, int par5
    ) {
        if (par1 != par2 && par1 != par2.getOpposite()) {
            Vec3i var6 = new Vec3i(par1.getFrontOffsetX(), par1.getFrontOffsetY(), par1.getFrontOffsetZ());
            Vec3i var7 = new Vec3i(par2.getFrontOffsetX(), par2.getFrontOffsetY(), par2.getFrontOffsetZ());
            Vec3i var8 = var6.crossProduct(var7);
            return par0.add(
                var7.getX() * -par4 + var8.getX() * par3 + var6.getX() * par5,
                var7.getY() * -par4 + var8.getY() * par3 + var6.getY() * par5,
                var7.getZ() * -par4 + var8.getZ() * par3 + var6.getZ() * par5
            );
        } else {
            throw new IllegalArgumentException("Invalid forwards & up combination");
        }
    }

    static class CacheLoader extends com.google.common.cache.CacheLoader<BlockPos, BlockWorldState> {
        private final World world;
        private final boolean field_181626_b;

        public CacheLoader(World par0, boolean par1) {
            this.world = par0;
            this.field_181626_b = par1;
        }

        public BlockWorldState load(BlockPos par0) throws Exception {
            return new BlockWorldState(this.world, par0, this.field_181626_b);
        }
    }

    public static class PatternHelper {
        private final BlockPos pos;
        private final EnumFacing finger;
        private final EnumFacing thumb;
        private final LoadingCache<BlockPos, BlockWorldState> lcache;
        private final int field_181120_e;
        private final int field_181121_f;
        private final int field_181122_g;

        public PatternHelper(
            BlockPos par0,
            EnumFacing par1,
            EnumFacing par2,
            LoadingCache<BlockPos, BlockWorldState> par3,
            int par4,
            int par5,
            int par6
        ) {
            this.pos = par0;
            this.finger = par1;
            this.thumb = par2;
            this.lcache = par3;
            this.field_181120_e = par4;
            this.field_181121_f = par5;
            this.field_181122_g = par6;
        }

        public BlockPos getPos() {
            return this.pos;
        }

        public EnumFacing getFinger() {
            return this.finger;
        }

        public EnumFacing getThumb() {
            return this.thumb;
        }

        public int func_181118_d() {
            return this.field_181120_e;
        }

        public int func_181119_e() {
            return this.field_181121_f;
        }

        public BlockWorldState translateOffset(int par0, int par1, int par2) {
            return (BlockWorldState)this.lcache
                .getUnchecked(
                    BlockPattern.translateOffset(this.pos, this.getFinger(), this.getThumb(), par0, par1, par2)
                );
        }

        @Override
        public String toString() {
            return MoreObjects.toStringHelper(this)
                .add("up", this.thumb)
                .add("forwards", this.finger)
                .add("frontTopLeft", this.pos)
                .toString();
        }
    }
}
