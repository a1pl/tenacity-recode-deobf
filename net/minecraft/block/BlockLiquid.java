package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeColorHelper;

public abstract class BlockLiquid extends Block {
    public static final PropertyInteger LEVEL = PropertyInteger.create("level", 0, 15);

    protected BlockLiquid(Material par0) {
        super(par0);
        this.setDefaultState(this.blockState.getBaseState().withProperty(LEVEL, 0));
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
        this.setTickRandomly(true);
    }

    @Override
    public boolean isPassable(IBlockAccess par0, BlockPos par1) {
        return this.blockMaterial != Material.lava;
    }

    @Override
    public int colorMultiplier(IBlockAccess par0, BlockPos par1, int par2) {
        return this.blockMaterial == Material.water ? BiomeColorHelper.getWaterColorAtPos(par0, par1) : 16777215;
    }

    public static float getLiquidHeightPercent(int par0) {
        if (par0 >= 8) {
            par0 = 0;
        }

        return (par0 + 1) / 9.0F;
    }

    protected int getLevel(IBlockAccess par0, BlockPos par1) {
        return par0.getBlockState(par1).getBlock().getMaterial() == this.blockMaterial
            ? par0.getBlockState(par1).getValue(LEVEL)
            : -1;
    }

    protected int getEffectiveFlowDecay(IBlockAccess par0, BlockPos par1) {
        int var3 = this.getLevel(par0, par1);
        return var3 >= 8 ? 0 : var3;
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean canCollideCheck(IBlockState par0, boolean par1) {
        return par1 && par0.getValue(LEVEL) == 0;
    }

    @Override
    public boolean isBlockSolid(IBlockAccess par0, BlockPos par1, EnumFacing par2) {
        Material var4 = par0.getBlockState(par1).getBlock().getMaterial();
        return var4 == this.blockMaterial
            ? false
            : (par2 == EnumFacing.UP ? true : (var4 == Material.ice ? false : super.isBlockSolid(par0, par1, par2)));
    }

    @Override
    public boolean shouldSideBeRendered(IBlockAccess par0, BlockPos par1, EnumFacing par2) {
        return par0.getBlockState(par1).getBlock().getMaterial() == this.blockMaterial
            ? false
            : (par2 == EnumFacing.UP ? true : super.shouldSideBeRendered(par0, par1, par2));
    }

    public boolean shouldRenderSides(IBlockAccess par0, BlockPos par1) {
        for (int var3 = -1; var3 <= 1; var3++) {
            for (int var4 = -1; var4 <= 1; var4++) {
                IBlockState var5 = par0.getBlockState(par1.add(var3, 0, var4));
                Block var6 = var5.getBlock();
                Material var7 = var6.getMaterial();
                if (var7 != this.blockMaterial && !var6.isFullBlock()) {
                    return true;
                }
            }
        }

        return false;
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World par0, BlockPos par1, IBlockState par2) {
        return null;
    }

    @Override
    public int getRenderType() {
        return 1;
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return null;
    }

    @Override
    public int quantityDropped(Random par0) {
        return 0;
    }

    protected Vec3 getFlowVector(IBlockAccess par0, BlockPos par1) {
        Vec3 var3 = new Vec3(0.0, 0.0, 0.0);
        int var4 = this.getEffectiveFlowDecay(par0, par1);

        for (EnumFacing var6 : EnumFacing.Plane.HORIZONTAL) {
            BlockPos var7 = par1.offset(var6);
            int var8 = this.getEffectiveFlowDecay(par0, var7);
            if (var8 < 0) {
                if (!par0.getBlockState(var7).getBlock().getMaterial().blocksMovement()) {
                    var8 = this.getEffectiveFlowDecay(par0, var7.down());
                    if (var8 >= 0) {
                        int var9 = var8 - (var4 - 8);
                        var3 = var3.addVector(
                            (var7.getX() - par1.getX()) * var9,
                            (var7.getY() - par1.getY()) * var9,
                            (var7.getZ() - par1.getZ()) * var9
                        );
                    }
                }
            } else if (var8 >= 0) {
                int var14 = var8 - var4;
                var3 = var3.addVector(
                    (var7.getX() - par1.getX()) * var14,
                    (var7.getY() - par1.getY()) * var14,
                    (var7.getZ() - par1.getZ()) * var14
                );
            }
        }

        if (par0.getBlockState(par1).getValue(LEVEL) >= 8) {
            for (EnumFacing var11 : EnumFacing.Plane.HORIZONTAL) {
                BlockPos var12 = par1.offset(var11);
                if (this.isBlockSolid(par0, var12, var11) || this.isBlockSolid(par0, var12.up(), var11)) {
                    var3 = var3.normalize().addVector(0.0, -6.0, 0.0);
                    break;
                }
            }
        }

        return var3.normalize();
    }

    @Override
    public Vec3 modifyAcceleration(World par0, BlockPos par1, Entity par2, Vec3 par3) {
        return par3.add(this.getFlowVector(par0, par1));
    }

    @Override
    public int tickRate(World par0) {
        return this.blockMaterial == Material.water
            ? 5
            : (this.blockMaterial == Material.lava ? (par0.provider.getHasNoSky() ? 10 : 30) : 0);
    }

    @Override
    public int getMixedBrightnessForBlock(IBlockAccess par0, BlockPos par1) {
        int var3 = par0.getCombinedLight(par1, 0);
        int var4 = par0.getCombinedLight(par1.up(), 0);
        int var5 = var3 & 0xFF;
        int var6 = var4 & 0xFF;
        int var7 = var3 >> 16 & 0xFF;
        int var8 = var4 >> 16 & 0xFF;
        return (var5 > var6 ? var5 : var6) | (var7 > var8 ? var7 : var8) << 16;
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return this.blockMaterial == Material.water ? EnumWorldBlockLayer.TRANSLUCENT : EnumWorldBlockLayer.SOLID;
    }

    @Override
    public void randomDisplayTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        double var5 = par1.getX();
        double var7 = par1.getY();
        double var9 = par1.getZ();
        if (this.blockMaterial == Material.water) {
            int var11 = par2.getValue(LEVEL);
            if (var11 > 0 && var11 < 8) {
                if (par3.nextInt(64) == 0) {
                    par0.playSound(
                        var5 + 0.5,
                        var7 + 0.5,
                        var9 + 0.5,
                        "liquid.water",
                        par3.nextFloat() * 0.25F + 0.75F,
                        par3.nextFloat() * 1.0F + 0.5F,
                        false
                    );
                }
            } else if (par3.nextInt(10) == 0) {
                par0.spawnParticle(
                    EnumParticleTypes.SUSPENDED,
                    var5 + par3.nextFloat(),
                    var7 + par3.nextFloat(),
                    var9 + par3.nextFloat(),
                    0.0,
                    0.0,
                    0.0
                );
            }
        }

        if (this.blockMaterial == Material.lava
            && par0.getBlockState(par1.up()).getBlock().getMaterial() == Material.air
            && !par0.getBlockState(par1.up()).getBlock().isOpaqueCube()) {
            if (par3.nextInt(100) == 0) {
                double var18 = var5 + par3.nextFloat();
                double var13 = var7 + this.maxY;
                double var15 = var9 + par3.nextFloat();
                par0.spawnParticle(EnumParticleTypes.LAVA, var18, var13, var15, 0.0, 0.0, 0.0);
                par0.playSound(
                    var18,
                    var13,
                    var15,
                    "liquid.lavapop",
                    0.2F + par3.nextFloat() * 0.2F,
                    0.9F + par3.nextFloat() * 0.15F,
                    false
                );
            }

            if (par3.nextInt(200) == 0) {
                par0.playSound(
                    var5,
                    var7,
                    var9,
                    "liquid.lava",
                    0.2F + par3.nextFloat() * 0.2F,
                    0.9F + par3.nextFloat() * 0.15F,
                    false
                );
            }
        }

        if (par3.nextInt(10) == 0 && World.doesBlockHaveSolidTopSurface(par0, par1.down())) {
            Material var19 = par0.getBlockState(par1.down(2)).getBlock().getMaterial();
            if (!var19.blocksMovement() && !var19.isLiquid()) {
                double var12 = var5 + par3.nextFloat();
                double var14 = var7 - 1.05;
                double var16 = var9 + par3.nextFloat();
                if (this.blockMaterial == Material.water) {
                    par0.spawnParticle(EnumParticleTypes.DRIP_WATER, var12, var14, var16, 0.0, 0.0, 0.0);
                } else {
                    par0.spawnParticle(EnumParticleTypes.DRIP_LAVA, var12, var14, var16, 0.0, 0.0, 0.0);
                }
            }
        }
    }

    public static double getFlowDirection(IBlockAccess par0, BlockPos par1, Material par2) {
        Vec3 var3 = getFlowingBlock(par2).getFlowVector(par0, par1);
        return var3.xCoord == 0.0 && var3.zCoord == 0.0
            ? -1000.0
            : MathHelper.atan2(var3.zCoord, var3.xCoord) - (Math.PI / 2);
    }

    @Override
    public void onBlockAdded(World par0, BlockPos par1, IBlockState par2) {
        this.checkForMixing(par0, par1, par2);
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        this.checkForMixing(par0, par1, par2);
    }

    public boolean checkForMixing(World par0, BlockPos par1, IBlockState par2) {
        if (this.blockMaterial == Material.lava) {
            boolean var4 = false;

            for (EnumFacing var8 : EnumFacing.values()) {
                if (var8 != EnumFacing.DOWN
                    && par0.getBlockState(par1.offset(var8)).getBlock().getMaterial() == Material.water) {
                    var4 = true;
                    break;
                }
            }

            if (var4) {
                Integer var9 = par2.getValue(LEVEL);
                if (var9 == 0) {
                    par0.setBlockState(par1, Blocks.obsidian.getDefaultState());
                    this.triggerMixEffects(par0, par1);
                    return true;
                }

                if (var9 <= 4) {
                    par0.setBlockState(par1, Blocks.cobblestone.getDefaultState());
                    this.triggerMixEffects(par0, par1);
                    return true;
                }
            }
        }

        return false;
    }

    protected void triggerMixEffects(World par0, BlockPos par1) {
        double var3 = par1.getX();
        double var5 = par1.getY();
        double var7 = par1.getZ();
        par0.playSoundEffect(
            var3 + 0.5,
            var5 + 0.5,
            var7 + 0.5,
            "random.fizz",
            0.5F,
            2.6F + (par0.rand.nextFloat() - par0.rand.nextFloat()) * 0.8F
        );

        for (int var9 = 0; var9 < 8; var9++) {
            par0.spawnParticle(
                EnumParticleTypes.SMOKE_LARGE, var3 + Math.random(), var5 + 1.2, var7 + Math.random(), 0.0, 0.0, 0.0
            );
        }
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(LEVEL, par0);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(LEVEL);
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, LEVEL);
    }

    public static BlockDynamicLiquid getFlowingBlock(Material par0) {
        if (par0 == Material.water) {
            return Blocks.flowing_water;
        } else if (par0 == Material.lava) {
            return Blocks.flowing_lava;
        } else {
            throw new IllegalArgumentException("Invalid material");
        }
    }

    public static BlockStaticLiquid getStaticBlock(Material par0) {
        if (par0 == Material.water) {
            return Blocks.water;
        } else if (par0 == Material.lava) {
            return Blocks.lava;
        } else {
            throw new IllegalArgumentException("Invalid material");
        }
    }
}
