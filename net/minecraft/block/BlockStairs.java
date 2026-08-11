package net.minecraft.block;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockStairs extends Block {
    public static final PropertyDirection FACING = PropertyDirection.create("facing", EnumFacing.Plane.HORIZONTAL);
    public static final PropertyEnum<BlockStairs.EnumHalf> HALF = PropertyEnum.create(
        "half", BlockStairs.EnumHalf.class
    );
    public static final PropertyEnum<BlockStairs.EnumShape> SHAPE = PropertyEnum.create(
        "shape", BlockStairs.EnumShape.class
    );
    private static final int[][] field_150150_a = new int[][]{
        {4, 5}, {5, 7}, {6, 7}, {4, 6}, {0, 1}, {1, 3}, {2, 3}, {0, 2}
    };
    private final Block modelBlock;
    private final IBlockState modelState;
    private boolean hasRaytraced;
    private int rayTracePass;

    protected BlockStairs(IBlockState par0) {
        super(par0.getBlock().blockMaterial);
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(FACING, EnumFacing.NORTH)
                .withProperty(HALF, BlockStairs.EnumHalf.BOTTOM)
                .withProperty(SHAPE, BlockStairs.EnumShape.STRAIGHT)
        );
        this.modelBlock = par0.getBlock();
        this.modelState = par0;
        this.setHardness(this.modelBlock.blockHardness);
        this.setResistance(this.modelBlock.blockResistance / 3.0F);
        this.setStepSound(this.modelBlock.stepSound);
        this.setLightOpacity(255);
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        if (this.hasRaytraced) {
            this.setBlockBounds(
                0.5F * (this.rayTracePass % 2),
                0.5F * (this.rayTracePass / 4 % 2),
                0.5F * (this.rayTracePass / 2 % 2),
                0.5F + 0.5F * (this.rayTracePass % 2),
                0.5F + 0.5F * (this.rayTracePass / 4 % 2),
                0.5F + 0.5F * (this.rayTracePass / 2 % 2)
            );
        } else {
            this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    public void setBaseCollisionBounds(IBlockAccess par0, BlockPos par1) {
        if (par0.getBlockState(par1).getValue(HALF) == BlockStairs.EnumHalf.TOP) {
            this.setBlockBounds(0.0F, 0.5F, 0.0F, 1.0F, 1.0F, 1.0F);
        } else {
            this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F);
        }
    }

    public static boolean isBlockStairs(Block par0) {
        return par0 instanceof BlockStairs;
    }

    public static boolean isSameStair(IBlockAccess par0, BlockPos par1, IBlockState par2) {
        IBlockState var3 = par0.getBlockState(par1);
        Block var4 = var3.getBlock();
        return isBlockStairs(var4)
            && var3.getValue(HALF) == par2.getValue(HALF)
            && var3.getValue(FACING) == par2.getValue(FACING);
    }

    public int func_176307_f(IBlockAccess par0, BlockPos par1) {
        IBlockState var3 = par0.getBlockState(par1);
        EnumFacing var4 = var3.getValue(FACING);
        BlockStairs.EnumHalf var5 = var3.getValue(HALF);
        boolean var6 = var5 == BlockStairs.EnumHalf.TOP;
        if (var4 == EnumFacing.EAST) {
            IBlockState var7 = par0.getBlockState(par1.east());
            Block var8 = var7.getBlock();
            if (isBlockStairs(var8) && var5 == var7.getValue(HALF)) {
                EnumFacing var9 = var7.getValue(FACING);
                if (var9 == EnumFacing.NORTH && !isSameStair(par0, par1.south(), var3)) {
                    return var6 ? 1 : 2;
                }

                if (var9 == EnumFacing.SOUTH && !isSameStair(par0, par1.north(), var3)) {
                    return var6 ? 2 : 1;
                }
            }
        } else if (var4 == EnumFacing.WEST) {
            IBlockState var10 = par0.getBlockState(par1.west());
            Block var13 = var10.getBlock();
            if (isBlockStairs(var13) && var5 == var10.getValue(HALF)) {
                EnumFacing var16 = var10.getValue(FACING);
                if (var16 == EnumFacing.NORTH && !isSameStair(par0, par1.south(), var3)) {
                    return var6 ? 2 : 1;
                }

                if (var16 == EnumFacing.SOUTH && !isSameStair(par0, par1.north(), var3)) {
                    return var6 ? 1 : 2;
                }
            }
        } else if (var4 == EnumFacing.SOUTH) {
            IBlockState var11 = par0.getBlockState(par1.south());
            Block var14 = var11.getBlock();
            if (isBlockStairs(var14) && var5 == var11.getValue(HALF)) {
                EnumFacing var17 = var11.getValue(FACING);
                if (var17 == EnumFacing.WEST && !isSameStair(par0, par1.east(), var3)) {
                    return var6 ? 2 : 1;
                }

                if (var17 == EnumFacing.EAST && !isSameStair(par0, par1.west(), var3)) {
                    return var6 ? 1 : 2;
                }
            }
        } else if (var4 == EnumFacing.NORTH) {
            IBlockState var12 = par0.getBlockState(par1.north());
            Block var15 = var12.getBlock();
            if (isBlockStairs(var15) && var5 == var12.getValue(HALF)) {
                EnumFacing var18 = var12.getValue(FACING);
                if (var18 == EnumFacing.WEST && !isSameStair(par0, par1.east(), var3)) {
                    return var6 ? 1 : 2;
                }

                if (var18 == EnumFacing.EAST && !isSameStair(par0, par1.west(), var3)) {
                    return var6 ? 2 : 1;
                }
            }
        }

        return 0;
    }

    public int func_176305_g(IBlockAccess par0, BlockPos par1) {
        IBlockState var3 = par0.getBlockState(par1);
        EnumFacing var4 = var3.getValue(FACING);
        BlockStairs.EnumHalf var5 = var3.getValue(HALF);
        boolean var6 = var5 == BlockStairs.EnumHalf.TOP;
        if (var4 == EnumFacing.EAST) {
            IBlockState var7 = par0.getBlockState(par1.west());
            Block var8 = var7.getBlock();
            if (isBlockStairs(var8) && var5 == var7.getValue(HALF)) {
                EnumFacing var9 = var7.getValue(FACING);
                if (var9 == EnumFacing.NORTH && !isSameStair(par0, par1.north(), var3)) {
                    return var6 ? 1 : 2;
                }

                if (var9 == EnumFacing.SOUTH && !isSameStair(par0, par1.south(), var3)) {
                    return var6 ? 2 : 1;
                }
            }
        } else if (var4 == EnumFacing.WEST) {
            IBlockState var10 = par0.getBlockState(par1.east());
            Block var13 = var10.getBlock();
            if (isBlockStairs(var13) && var5 == var10.getValue(HALF)) {
                EnumFacing var16 = var10.getValue(FACING);
                if (var16 == EnumFacing.NORTH && !isSameStair(par0, par1.north(), var3)) {
                    return var6 ? 2 : 1;
                }

                if (var16 == EnumFacing.SOUTH && !isSameStair(par0, par1.south(), var3)) {
                    return var6 ? 1 : 2;
                }
            }
        } else if (var4 == EnumFacing.SOUTH) {
            IBlockState var11 = par0.getBlockState(par1.north());
            Block var14 = var11.getBlock();
            if (isBlockStairs(var14) && var5 == var11.getValue(HALF)) {
                EnumFacing var17 = var11.getValue(FACING);
                if (var17 == EnumFacing.WEST && !isSameStair(par0, par1.west(), var3)) {
                    return var6 ? 2 : 1;
                }

                if (var17 == EnumFacing.EAST && !isSameStair(par0, par1.east(), var3)) {
                    return var6 ? 1 : 2;
                }
            }
        } else if (var4 == EnumFacing.NORTH) {
            IBlockState var12 = par0.getBlockState(par1.south());
            Block var15 = var12.getBlock();
            if (isBlockStairs(var15) && var5 == var12.getValue(HALF)) {
                EnumFacing var18 = var12.getValue(FACING);
                if (var18 == EnumFacing.WEST && !isSameStair(par0, par1.west(), var3)) {
                    return var6 ? 1 : 2;
                }

                if (var18 == EnumFacing.EAST && !isSameStair(par0, par1.east(), var3)) {
                    return var6 ? 2 : 1;
                }
            }
        }

        return 0;
    }

    public boolean func_176306_h(IBlockAccess par0, BlockPos par1) {
        IBlockState var3 = par0.getBlockState(par1);
        EnumFacing var4 = var3.getValue(FACING);
        BlockStairs.EnumHalf var5 = var3.getValue(HALF);
        boolean var6 = var5 == BlockStairs.EnumHalf.TOP;
        float var7 = 0.5F;
        float var8 = 1.0F;
        if (var6) {
            var7 = 0.0F;
            var8 = 0.5F;
        }

        float var9 = 0.0F;
        float var10 = 1.0F;
        float var11 = 0.0F;
        float var12 = 0.5F;
        boolean var13 = true;
        if (var4 == EnumFacing.EAST) {
            var9 = 0.5F;
            var12 = 1.0F;
            IBlockState var14 = par0.getBlockState(par1.east());
            Block var15 = var14.getBlock();
            if (isBlockStairs(var15) && var5 == var14.getValue(HALF)) {
                EnumFacing var16 = var14.getValue(FACING);
                if (var16 == EnumFacing.NORTH && !isSameStair(par0, par1.south(), var3)) {
                    var12 = 0.5F;
                    var13 = false;
                } else if (var16 == EnumFacing.SOUTH && !isSameStair(par0, par1.north(), var3)) {
                    var11 = 0.5F;
                    var13 = false;
                }
            }
        } else if (var4 == EnumFacing.WEST) {
            var10 = 0.5F;
            var12 = 1.0F;
            IBlockState var17 = par0.getBlockState(par1.west());
            Block var20 = var17.getBlock();
            if (isBlockStairs(var20) && var5 == var17.getValue(HALF)) {
                EnumFacing var23 = var17.getValue(FACING);
                if (var23 == EnumFacing.NORTH && !isSameStair(par0, par1.south(), var3)) {
                    var12 = 0.5F;
                    var13 = false;
                } else if (var23 == EnumFacing.SOUTH && !isSameStair(par0, par1.north(), var3)) {
                    var11 = 0.5F;
                    var13 = false;
                }
            }
        } else if (var4 == EnumFacing.SOUTH) {
            var11 = 0.5F;
            var12 = 1.0F;
            IBlockState var18 = par0.getBlockState(par1.south());
            Block var21 = var18.getBlock();
            if (isBlockStairs(var21) && var5 == var18.getValue(HALF)) {
                EnumFacing var24 = var18.getValue(FACING);
                if (var24 == EnumFacing.WEST && !isSameStair(par0, par1.east(), var3)) {
                    var10 = 0.5F;
                    var13 = false;
                } else if (var24 == EnumFacing.EAST && !isSameStair(par0, par1.west(), var3)) {
                    var9 = 0.5F;
                    var13 = false;
                }
            }
        } else if (var4 == EnumFacing.NORTH) {
            IBlockState var19 = par0.getBlockState(par1.north());
            Block var22 = var19.getBlock();
            if (isBlockStairs(var22) && var5 == var19.getValue(HALF)) {
                EnumFacing var25 = var19.getValue(FACING);
                if (var25 == EnumFacing.WEST && !isSameStair(par0, par1.east(), var3)) {
                    var10 = 0.5F;
                    var13 = false;
                } else if (var25 == EnumFacing.EAST && !isSameStair(par0, par1.west(), var3)) {
                    var9 = 0.5F;
                    var13 = false;
                }
            }
        }

        this.setBlockBounds(var9, var7, var11, var10, var8, var12);
        return var13;
    }

    public boolean func_176304_i(IBlockAccess par0, BlockPos par1) {
        IBlockState var3 = par0.getBlockState(par1);
        EnumFacing var4 = var3.getValue(FACING);
        BlockStairs.EnumHalf var5 = var3.getValue(HALF);
        boolean var6 = var5 == BlockStairs.EnumHalf.TOP;
        float var7 = 0.5F;
        float var8 = 1.0F;
        if (var6) {
            var7 = 0.0F;
            var8 = 0.5F;
        }

        float var9 = 0.0F;
        float var10 = 0.5F;
        float var11 = 0.5F;
        float var12 = 1.0F;
        boolean var13 = false;
        if (var4 == EnumFacing.EAST) {
            IBlockState var14 = par0.getBlockState(par1.west());
            Block var15 = var14.getBlock();
            if (isBlockStairs(var15) && var5 == var14.getValue(HALF)) {
                EnumFacing var16 = var14.getValue(FACING);
                if (var16 == EnumFacing.NORTH && !isSameStair(par0, par1.north(), var3)) {
                    var11 = 0.0F;
                    var12 = 0.5F;
                    var13 = true;
                } else if (var16 == EnumFacing.SOUTH && !isSameStair(par0, par1.south(), var3)) {
                    var11 = 0.5F;
                    var12 = 1.0F;
                    var13 = true;
                }
            }
        } else if (var4 == EnumFacing.WEST) {
            IBlockState var17 = par0.getBlockState(par1.east());
            Block var20 = var17.getBlock();
            if (isBlockStairs(var20) && var5 == var17.getValue(HALF)) {
                var9 = 0.5F;
                var10 = 1.0F;
                EnumFacing var23 = var17.getValue(FACING);
                if (var23 == EnumFacing.NORTH && !isSameStair(par0, par1.north(), var3)) {
                    var11 = 0.0F;
                    var12 = 0.5F;
                    var13 = true;
                } else if (var23 == EnumFacing.SOUTH && !isSameStair(par0, par1.south(), var3)) {
                    var11 = 0.5F;
                    var12 = 1.0F;
                    var13 = true;
                }
            }
        } else if (var4 == EnumFacing.SOUTH) {
            IBlockState var18 = par0.getBlockState(par1.north());
            Block var21 = var18.getBlock();
            if (isBlockStairs(var21) && var5 == var18.getValue(HALF)) {
                var11 = 0.0F;
                var12 = 0.5F;
                EnumFacing var24 = var18.getValue(FACING);
                if (var24 == EnumFacing.WEST && !isSameStair(par0, par1.west(), var3)) {
                    var13 = true;
                } else if (var24 == EnumFacing.EAST && !isSameStair(par0, par1.east(), var3)) {
                    var9 = 0.5F;
                    var10 = 1.0F;
                    var13 = true;
                }
            }
        } else if (var4 == EnumFacing.NORTH) {
            IBlockState var19 = par0.getBlockState(par1.south());
            Block var22 = var19.getBlock();
            if (isBlockStairs(var22) && var5 == var19.getValue(HALF)) {
                EnumFacing var25 = var19.getValue(FACING);
                if (var25 == EnumFacing.WEST && !isSameStair(par0, par1.west(), var3)) {
                    var13 = true;
                } else if (var25 == EnumFacing.EAST && !isSameStair(par0, par1.east(), var3)) {
                    var9 = 0.5F;
                    var10 = 1.0F;
                    var13 = true;
                }
            }
        }

        if (var13) {
            this.setBlockBounds(var9, var7, var11, var10, var8, var12);
        }

        return var13;
    }

    @Override
    public void addCollisionBoxesToList(
        World par0, BlockPos par1, IBlockState par2, AxisAlignedBB par3, List<AxisAlignedBB> par4, Entity par5
    ) {
        this.setBaseCollisionBounds(par0, par1);
        super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
        boolean var7 = this.func_176306_h(par0, par1);
        super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
        if (var7 && this.func_176304_i(par0, par1)) {
            super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
        }

        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
    }

    @Override
    public void randomDisplayTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        this.modelBlock.randomDisplayTick(par0, par1, par2, par3);
    }

    @Override
    public void onBlockClicked(World par0, BlockPos par1, EntityPlayer par2) {
        this.modelBlock.onBlockClicked(par0, par1, par2);
    }

    @Override
    public void onBlockDestroyedByPlayer(World par0, BlockPos par1, IBlockState par2) {
        this.modelBlock.onBlockDestroyedByPlayer(par0, par1, par2);
    }

    @Override
    public int getMixedBrightnessForBlock(IBlockAccess par0, BlockPos par1) {
        return this.modelBlock.getMixedBrightnessForBlock(par0, par1);
    }

    @Override
    public float getExplosionResistance(Entity par0) {
        return this.modelBlock.getExplosionResistance(par0);
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return this.modelBlock.getBlockLayer();
    }

    @Override
    public int tickRate(World par0) {
        return this.modelBlock.tickRate(par0);
    }

    @Override
    public AxisAlignedBB getSelectedBoundingBox(World par0, BlockPos par1) {
        return this.modelBlock.getSelectedBoundingBox(par0, par1);
    }

    @Override
    public Vec3 modifyAcceleration(World par0, BlockPos par1, Entity par2, Vec3 par3) {
        return this.modelBlock.modifyAcceleration(par0, par1, par2, par3);
    }

    @Override
    public boolean isCollidable() {
        return this.modelBlock.isCollidable();
    }

    @Override
    public boolean canCollideCheck(IBlockState par0, boolean par1) {
        return this.modelBlock.canCollideCheck(par0, par1);
    }

    @Override
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        return this.modelBlock.canPlaceBlockAt(par0, par1);
    }

    @Override
    public void onBlockAdded(World par0, BlockPos par1, IBlockState par2) {
        this.onNeighborBlockChange(par0, par1, this.modelState, Blocks.air);
        this.modelBlock.onBlockAdded(par0, par1, this.modelState);
    }

    @Override
    public void breakBlock(World par0, BlockPos par1, IBlockState par2) {
        this.modelBlock.breakBlock(par0, par1, this.modelState);
    }

    @Override
    public void onEntityCollidedWithBlock(World par0, BlockPos par1, Entity par2) {
        this.modelBlock.onEntityCollidedWithBlock(par0, par1, par2);
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        this.modelBlock.updateTick(par0, par1, par2, par3);
    }

    @Override
    public boolean onBlockActivated(
        World par0,
        BlockPos par1,
        IBlockState par2,
        EntityPlayer par3,
        EnumFacing par4,
        float par5,
        float par6,
        float par7
    ) {
        return this.modelBlock.onBlockActivated(par0, par1, this.modelState, par3, EnumFacing.DOWN, 0.0F, 0.0F, 0.0F);
    }

    @Override
    public void onBlockDestroyedByExplosion(World par0, BlockPos par1, Explosion par2) {
        this.modelBlock.onBlockDestroyedByExplosion(par0, par1, par2);
    }

    @Override
    public MapColor getMapColor(IBlockState par0) {
        return this.modelBlock.getMapColor(this.modelState);
    }

    @Override
    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        IBlockState var9 = super.onBlockPlaced(par0, par1, par2, par3, par4, par5, par6, par7);
        var9 = var9.withProperty(FACING, par7.getHorizontalFacing())
            .withProperty(SHAPE, BlockStairs.EnumShape.STRAIGHT);
        return par2 == EnumFacing.DOWN || par2 != EnumFacing.UP && !(par4 <= 0.5)
            ? var9.withProperty(HALF, BlockStairs.EnumHalf.TOP)
            : var9.withProperty(HALF, BlockStairs.EnumHalf.BOTTOM);
    }

    @Override
    public MovingObjectPosition collisionRayTrace(World par0, BlockPos par1, Vec3 par2, Vec3 par3) {
        MovingObjectPosition[] var5 = new MovingObjectPosition[8];
        IBlockState var6 = par0.getBlockState(par1);
        int var7 = var6.getValue(FACING).getHorizontalIndex();
        boolean var8 = var6.getValue(HALF) == BlockStairs.EnumHalf.TOP;
        int[] var9 = field_150150_a[var7 + (var8 ? 4 : 0)];
        this.hasRaytraced = true;

        for (int var10 = 0; var10 < 8; var10++) {
            this.rayTracePass = var10;
            if (Arrays.binarySearch(var9, var10) < 0) {
                var5[var10] = super.collisionRayTrace(par0, par1, par2, par3);
            }
        }

        for (int var13 : var9) {
            var5[var13] = null;
        }

        MovingObjectPosition var20 = null;
        double var21 = 0.0;

        for (MovingObjectPosition var16 : var5) {
            if (var16 != null) {
                double var17 = var16.hitVec.squareDistanceTo(par3);
                if (var17 > var21) {
                    var20 = var16;
                    var21 = var17;
                }
            }
        }

        return var20;
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        IBlockState var2 = this.getDefaultState()
            .withProperty(HALF, (par0 & 4) > 0 ? BlockStairs.EnumHalf.TOP : BlockStairs.EnumHalf.BOTTOM);
        return var2.withProperty(FACING, EnumFacing.getFront(5 - (par0 & 3)));
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        byte var2 = 0;
        if (par0.getValue(HALF) == BlockStairs.EnumHalf.TOP) {
            var2 |= 4;
        }

        return var2 | 5 - par0.getValue(FACING).getIndex();
    }

    @Override
    public IBlockState getActualState(IBlockState par0, IBlockAccess par1, BlockPos par2) {
        if (this.func_176306_h(par1, par2)) {
            switch (this.func_176305_g(par1, par2)) {
                case 0:
                    par0 = par0.withProperty(SHAPE, BlockStairs.EnumShape.STRAIGHT);
                    break;
                case 1:
                    par0 = par0.withProperty(SHAPE, BlockStairs.EnumShape.INNER_RIGHT);
                    break;
                case 2:
                    par0 = par0.withProperty(SHAPE, BlockStairs.EnumShape.INNER_LEFT);
            }
        } else {
            switch (this.func_176307_f(par1, par2)) {
                case 0:
                    par0 = par0.withProperty(SHAPE, BlockStairs.EnumShape.STRAIGHT);
                    break;
                case 1:
                    par0 = par0.withProperty(SHAPE, BlockStairs.EnumShape.OUTER_RIGHT);
                    break;
                case 2:
                    par0 = par0.withProperty(SHAPE, BlockStairs.EnumShape.OUTER_LEFT);
            }
        }

        return par0;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, FACING, HALF, SHAPE);
    }

    public enum EnumHalf implements IStringSerializable {
        TOP("top"),
        BOTTOM("bottom");

        private final String name;

        EnumHalf(String par2) {
            this.name = par2;
        }

        @Override
        public String toString() {
            return this.name;
        }

        @Override
        public String getName() {
            return this.name;
        }
    }

    public enum EnumShape implements IStringSerializable {
        STRAIGHT("straight"),
        INNER_LEFT("inner_left"),
        INNER_RIGHT("inner_right"),
        OUTER_LEFT("outer_left"),
        OUTER_RIGHT("outer_right");

        private final String name;

        EnumShape(String par2) {
            this.name = par2;
        }

        @Override
        public String toString() {
            return this.name;
        }

        @Override
        public String getName() {
            return this.name;
        }
    }
}
