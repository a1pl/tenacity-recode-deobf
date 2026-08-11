package net.minecraft.block;

import com.google.common.cache.LoadingCache;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.BlockWorldState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.pattern.BlockPattern;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockPortal extends BlockBreakable {
    public static final PropertyEnum<EnumFacing.Axis> AXIS = PropertyEnum.create(
        "axis", EnumFacing.Axis.class, EnumFacing.Axis.X, EnumFacing.Axis.Z
    );

    public BlockPortal() {
        super(Material.portal, false);
        this.setDefaultState(this.blockState.getBaseState().withProperty(AXIS, EnumFacing.Axis.X));
        this.setTickRandomly(true);
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        super.updateTick(par0, par1, par2, par3);
        if (par0.provider.isSurfaceWorld()
            && par0.getGameRules().getBoolean("doMobSpawning")
            && par3.nextInt(2000) < par0.getDifficulty().getDifficultyId()) {
            int var5 = par1.getY();
            BlockPos var6 = par1;

            while (!World.doesBlockHaveSolidTopSurface(par0, var6) && var6.getY() > 0) {
                var6 = var6.down();
            }

            if (var5 > 0 && !par0.getBlockState(var6.up()).getBlock().isNormalCube()) {
                Entity var7 = ItemMonsterPlacer.spawnCreature(
                    par0, 57, var6.getX() + 0.5, var6.getY() + 1.1, var6.getZ() + 0.5
                );
                if (var7 != null) {
                    var7.timeUntilPortal = var7.getPortalCooldown();
                }
            }
        }
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World par0, BlockPos par1, IBlockState par2) {
        return null;
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        EnumFacing.Axis var3 = par0.getBlockState(par1).getValue(AXIS);
        float var4 = 0.125F;
        float var5 = 0.125F;
        if (var3 == EnumFacing.Axis.X) {
            var4 = 0.5F;
        }

        if (var3 == EnumFacing.Axis.Z) {
            var5 = 0.5F;
        }

        this.setBlockBounds(0.5F - var4, 0.0F, 0.5F - var5, 0.5F + var4, 1.0F, 0.5F + var5);
    }

    public static int getMetaForAxis(EnumFacing.Axis par0) {
        return par0 == EnumFacing.Axis.X ? 1 : (par0 == EnumFacing.Axis.Z ? 2 : 0);
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    public boolean func_176548_d(World par0, BlockPos par1) {
        BlockPortal.Size var3 = new BlockPortal.Size(par0, par1, EnumFacing.Axis.X);
        if (var3.func_150860_b() && var3.field_150864_e == 0) {
            var3.func_150859_c();
            return true;
        } else {
            BlockPortal.Size var4 = new BlockPortal.Size(par0, par1, EnumFacing.Axis.Z);
            if (var4.func_150860_b() && var4.field_150864_e == 0) {
                var4.func_150859_c();
                return true;
            } else {
                return false;
            }
        }
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        EnumFacing.Axis var5 = par2.getValue(AXIS);
        if (var5 == EnumFacing.Axis.X) {
            BlockPortal.Size var6 = new BlockPortal.Size(par0, par1, EnumFacing.Axis.X);
            if (!var6.func_150860_b() || var6.field_150864_e < var6.field_150868_h * var6.field_150862_g) {
                par0.setBlockState(par1, Blocks.air.getDefaultState());
            }
        } else if (var5 == EnumFacing.Axis.Z) {
            BlockPortal.Size var7 = new BlockPortal.Size(par0, par1, EnumFacing.Axis.Z);
            if (!var7.func_150860_b() || var7.field_150864_e < var7.field_150868_h * var7.field_150862_g) {
                par0.setBlockState(par1, Blocks.air.getDefaultState());
            }
        }
    }

    @Override
    public boolean shouldSideBeRendered(IBlockAccess par0, BlockPos par1, EnumFacing par2) {
        EnumFacing.Axis var4 = null;
        IBlockState var5 = par0.getBlockState(par1);
        if (par0.getBlockState(par1).getBlock() == this) {
            var4 = var5.getValue(AXIS);
            if (var4 == null) {
                return false;
            }

            if (var4 == EnumFacing.Axis.Z && par2 != EnumFacing.EAST && par2 != EnumFacing.WEST) {
                return false;
            }

            if (var4 == EnumFacing.Axis.X && par2 != EnumFacing.SOUTH && par2 != EnumFacing.NORTH) {
                return false;
            }
        }

        boolean var6 = par0.getBlockState(par1.west()).getBlock() == this
            && par0.getBlockState(par1.west(2)).getBlock() != this;
        boolean var7 = par0.getBlockState(par1.east()).getBlock() == this
            && par0.getBlockState(par1.east(2)).getBlock() != this;
        boolean var8 = par0.getBlockState(par1.north()).getBlock() == this
            && par0.getBlockState(par1.north(2)).getBlock() != this;
        boolean var9 = par0.getBlockState(par1.south()).getBlock() == this
            && par0.getBlockState(par1.south(2)).getBlock() != this;
        boolean var10 = var6 || var7 || var4 == EnumFacing.Axis.X;
        boolean var11 = var8 || var9 || var4 == EnumFacing.Axis.Z;
        return var10 && par2 == EnumFacing.WEST
            ? true
            : (
                var10 && par2 == EnumFacing.EAST
                    ? true
                    : (var11 && par2 == EnumFacing.NORTH ? true : var11 && par2 == EnumFacing.SOUTH)
            );
    }

    @Override
    public int quantityDropped(Random par0) {
        return 0;
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.TRANSLUCENT;
    }

    @Override
    public void onEntityCollidedWithBlock(World par0, BlockPos par1, IBlockState par2, Entity par3) {
        if (par3.ridingEntity == null && par3.riddenByEntity == null) {
            par3.setPortal(par1);
        }
    }

    @Override
    public void randomDisplayTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (par3.nextInt(100) == 0) {
            par0.playSound(
                par1.getX() + 0.5,
                par1.getY() + 0.5,
                par1.getZ() + 0.5,
                "portal.portal",
                0.5F,
                par3.nextFloat() * 0.4F + 0.8F,
                false
            );
        }

        for (int var5 = 0; var5 < 4; var5++) {
            double var6 = par1.getX() + par3.nextFloat();
            double var8 = par1.getY() + par3.nextFloat();
            double var10 = par1.getZ() + par3.nextFloat();
            double var12 = (par3.nextFloat() - 0.5) * 0.5;
            double var14 = (par3.nextFloat() - 0.5) * 0.5;
            double var16 = (par3.nextFloat() - 0.5) * 0.5;
            int var18 = par3.nextInt(2) * 2 - 1;
            if (par0.getBlockState(par1.west()).getBlock() != this
                && par0.getBlockState(par1.east()).getBlock() != this) {
                var6 = par1.getX() + 0.5 + 0.25 * var18;
                var12 = par3.nextFloat() * 2.0F * var18;
            } else {
                var10 = par1.getZ() + 0.5 + 0.25 * var18;
                var16 = par3.nextFloat() * 2.0F * var18;
            }

            par0.spawnParticle(EnumParticleTypes.PORTAL, var6, var8, var10, var12, var14, var16);
        }
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return null;
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(AXIS, (par0 & 3) == 2 ? EnumFacing.Axis.Z : EnumFacing.Axis.X);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return getMetaForAxis(par0.getValue(AXIS));
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, AXIS);
    }

    public BlockPattern.PatternHelper func_181089_f(World par0, BlockPos par1) {
        EnumFacing.Axis var3 = EnumFacing.Axis.Z;
        BlockPortal.Size var4 = new BlockPortal.Size(par0, par1, EnumFacing.Axis.X);
        LoadingCache var5 = BlockPattern.func_181627_a(par0, true);
        if (!var4.func_150860_b()) {
            var3 = EnumFacing.Axis.X;
            var4 = new BlockPortal.Size(par0, par1, EnumFacing.Axis.Z);
        }

        if (!var4.func_150860_b()) {
            return new BlockPattern.PatternHelper(par1, EnumFacing.NORTH, EnumFacing.UP, var5, 1, 1, 1);
        }

        int[] var6 = new int[EnumFacing.AxisDirection.values().length];
        EnumFacing var7 = var4.field_150866_c.rotateYCCW();
        BlockPos var8 = var4.field_150861_f.up(var4.func_181100_a() - 1);

        for (EnumFacing.AxisDirection var12 : EnumFacing.AxisDirection.values()) {
            BlockPattern.PatternHelper var13 = new BlockPattern.PatternHelper(
                var7.getAxisDirection() == var12 ? var8 : var8.offset(var4.field_150866_c, var4.func_181101_b() - 1),
                EnumFacing.getFacingFromAxis(var12, var3),
                EnumFacing.UP,
                var5,
                var4.func_181101_b(),
                var4.func_181100_a(),
                1
            );

            for (int var14 = 0; var14 < var4.func_181101_b(); var14++) {
                for (int var15 = 0; var15 < var4.func_181100_a(); var15++) {
                    BlockWorldState var16 = var13.translateOffset(var14, var15, 1);
                    if (var16.getBlockState() != null && var16.getBlockState().getBlock().getMaterial() != Material.air
                        )
                     {
                        var6[var12.ordinal()]++;
                    }
                }
            }
        }

        EnumFacing.AxisDirection var17 = EnumFacing.AxisDirection.POSITIVE;

        for (EnumFacing.AxisDirection var21 : EnumFacing.AxisDirection.values()) {
            if (var6[var21.ordinal()] < var6[var17.ordinal()]) {
                var17 = var21;
            }
        }

        return new BlockPattern.PatternHelper(
            var7.getAxisDirection() == var17 ? var8 : var8.offset(var4.field_150866_c, var4.func_181101_b() - 1),
            EnumFacing.getFacingFromAxis(var17, var3),
            EnumFacing.UP,
            var5,
            var4.func_181101_b(),
            var4.func_181100_a(),
            1
        );
    }

    public static class Size {
        private final World world;
        private final EnumFacing.Axis axis;
        private final EnumFacing field_150866_c;
        private final EnumFacing field_150863_d;
        private int field_150864_e = 0;
        private BlockPos field_150861_f;
        private int field_150862_g;
        private int field_150868_h;

        public Size(World par0, BlockPos par1, EnumFacing.Axis par2) {
            this.world = par0;
            this.axis = par2;
            if (par2 == EnumFacing.Axis.X) {
                this.field_150863_d = EnumFacing.EAST;
                this.field_150866_c = EnumFacing.WEST;
            } else {
                this.field_150863_d = EnumFacing.NORTH;
                this.field_150866_c = EnumFacing.SOUTH;
            }

            BlockPos var4 = par1;

            while (
                par1.getY() > var4.getY() - 21
                    && par1.getY() > 0
                    && this.func_150857_a(par0.getBlockState(par1.down()).getBlock())
            ) {
                par1 = par1.down();
            }

            int var5 = this.func_180120_a(par1, this.field_150863_d) - 1;
            if (var5 >= 0) {
                this.field_150861_f = par1.offset(this.field_150863_d, var5);
                this.field_150868_h = this.func_180120_a(this.field_150861_f, this.field_150866_c);
                if (this.field_150868_h < 2 || this.field_150868_h > 21) {
                    this.field_150861_f = null;
                    this.field_150868_h = 0;
                }
            }

            if (this.field_150861_f != null) {
                this.field_150862_g = this.func_150858_a();
            }
        }

        protected int func_180120_a(BlockPos par0, EnumFacing par1) {
            int var3;
            for (var3 = 0; var3 < 22; var3++) {
                BlockPos var4 = par0.offset(par1, var3);
                if (!this.func_150857_a(this.world.getBlockState(var4).getBlock())
                    || this.world.getBlockState(var4.down()).getBlock() != Blocks.obsidian) {
                    break;
                }
            }

            Block var5 = this.world.getBlockState(par0.offset(par1, var3)).getBlock();
            return var5 == Blocks.obsidian ? var3 : 0;
        }

        public int func_181100_a() {
            return this.field_150862_g;
        }

        public int func_181101_b() {
            return this.field_150868_h;
        }

        protected int func_150858_a() {
            label56:
            for (this.field_150862_g = 0; this.field_150862_g < 21; this.field_150862_g++) {
                for (int var1 = 0; var1 < this.field_150868_h; var1++) {
                    BlockPos var2 = this.field_150861_f.offset(this.field_150866_c, var1).up(this.field_150862_g);
                    Block var3 = this.world.getBlockState(var2).getBlock();
                    if (!this.func_150857_a(var3)) {
                        break label56;
                    }

                    if (var3 == Blocks.portal) {
                        this.field_150864_e++;
                    }

                    if (var1 == 0) {
                        var3 = this.world.getBlockState(var2.offset(this.field_150863_d)).getBlock();
                        if (var3 != Blocks.obsidian) {
                            break label56;
                        }
                    } else if (var1 == this.field_150868_h - 1) {
                        var3 = this.world.getBlockState(var2.offset(this.field_150866_c)).getBlock();
                        if (var3 != Blocks.obsidian) {
                            break label56;
                        }
                    }
                }
            }

            for (int var4 = 0; var4 < this.field_150868_h; var4++) {
                if (this.world
                        .getBlockState(this.field_150861_f.offset(this.field_150866_c, var4).up(this.field_150862_g))
                        .getBlock()
                    != Blocks.obsidian) {
                    this.field_150862_g = 0;
                    break;
                }
            }

            if (this.field_150862_g <= 21 && this.field_150862_g >= 3) {
                return this.field_150862_g;
            }

            this.field_150861_f = null;
            this.field_150868_h = 0;
            this.field_150862_g = 0;
            return 0;
        }

        protected boolean func_150857_a(Block par0) {
            return par0.blockMaterial == Material.air || par0 == Blocks.fire || par0 == Blocks.portal;
        }

        public boolean func_150860_b() {
            return this.field_150861_f != null
                && this.field_150868_h >= 2
                && this.field_150868_h <= 21
                && this.field_150862_g >= 3
                && this.field_150862_g <= 21;
        }

        public void func_150859_c() {
            for (int var1 = 0; var1 < this.field_150868_h; var1++) {
                BlockPos var2 = this.field_150861_f.offset(this.field_150866_c, var1);

                for (int var3 = 0; var3 < this.field_150862_g; var3++) {
                    this.world
                        .setBlockState(
                            var2.up(var3), Blocks.portal.getDefaultState().withProperty(BlockPortal.AXIS, this.axis), 2
                        );
                }
            }
        }
    }
}
