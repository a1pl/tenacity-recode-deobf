package net.minecraft.block;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldProviderEnd;

public class BlockFire extends Block {
    public static final PropertyInteger AGE = PropertyInteger.create("age", 0, 15);
    public static final PropertyBool FLIP = PropertyBool.create("flip");
    public static final PropertyBool ALT = PropertyBool.create("alt");
    public static final PropertyBool NORTH = PropertyBool.create("north");
    public static final PropertyBool EAST = PropertyBool.create("east");
    public static final PropertyBool SOUTH = PropertyBool.create("south");
    public static final PropertyBool WEST = PropertyBool.create("west");
    public static final PropertyInteger UPPER = PropertyInteger.create("upper", 0, 2);
    private final Map<Block, Integer> encouragements = Maps.newIdentityHashMap();
    private final Map<Block, Integer> flammabilities = Maps.newIdentityHashMap();

    @Override
    public IBlockState getActualState(IBlockState par0, IBlockAccess par1, BlockPos par2) {
        int var4 = par2.getX();
        int var5 = par2.getY();
        int var6 = par2.getZ();
        if (!World.doesBlockHaveSolidTopSurface(par1, par2.down()) && !Blocks.fire.canCatchFire(par1, par2.down())) {
            boolean var7 = (var4 + var5 + var6 & 1) == 1;
            boolean var8 = (var4 / 2 + var5 / 2 + var6 / 2 & 1) == 1;
            byte var9 = 0;
            if (this.canCatchFire(par1, par2.up())) {
                var9 = (byte)(var7 ? 1 : 2);
            }

            return par0.withProperty(NORTH, this.canCatchFire(par1, par2.north()))
                .withProperty(EAST, this.canCatchFire(par1, par2.east()))
                .withProperty(SOUTH, this.canCatchFire(par1, par2.south()))
                .withProperty(WEST, this.canCatchFire(par1, par2.west()))
                .withProperty(UPPER, Integer.valueOf(var9))
                .withProperty(FLIP, var8)
                .withProperty(ALT, var7);
        } else {
            return this.getDefaultState();
        }
    }

    protected BlockFire() {
        super(Material.fire);
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(AGE, 0)
                .withProperty(FLIP, false)
                .withProperty(ALT, false)
                .withProperty(NORTH, false)
                .withProperty(EAST, false)
                .withProperty(SOUTH, false)
                .withProperty(WEST, false)
                .withProperty(UPPER, 0)
        );
        this.setTickRandomly(true);
    }

    public static void init() {
        Blocks.fire.setFireInfo(Blocks.planks, 5, 20);
        Blocks.fire.setFireInfo(Blocks.double_wooden_slab, 5, 20);
        Blocks.fire.setFireInfo(Blocks.wooden_slab, 5, 20);
        Blocks.fire.setFireInfo(Blocks.oak_fence_gate, 5, 20);
        Blocks.fire.setFireInfo(Blocks.spruce_fence_gate, 5, 20);
        Blocks.fire.setFireInfo(Blocks.birch_fence_gate, 5, 20);
        Blocks.fire.setFireInfo(Blocks.jungle_fence_gate, 5, 20);
        Blocks.fire.setFireInfo(Blocks.dark_oak_fence_gate, 5, 20);
        Blocks.fire.setFireInfo(Blocks.acacia_fence_gate, 5, 20);
        Blocks.fire.setFireInfo(Blocks.oak_fence, 5, 20);
        Blocks.fire.setFireInfo(Blocks.spruce_fence, 5, 20);
        Blocks.fire.setFireInfo(Blocks.birch_fence, 5, 20);
        Blocks.fire.setFireInfo(Blocks.jungle_fence, 5, 20);
        Blocks.fire.setFireInfo(Blocks.dark_oak_fence, 5, 20);
        Blocks.fire.setFireInfo(Blocks.acacia_fence, 5, 20);
        Blocks.fire.setFireInfo(Blocks.oak_stairs, 5, 20);
        Blocks.fire.setFireInfo(Blocks.birch_stairs, 5, 20);
        Blocks.fire.setFireInfo(Blocks.spruce_stairs, 5, 20);
        Blocks.fire.setFireInfo(Blocks.jungle_stairs, 5, 20);
        Blocks.fire.setFireInfo(Blocks.log, 5, 5);
        Blocks.fire.setFireInfo(Blocks.log2, 5, 5);
        Blocks.fire.setFireInfo(Blocks.leaves, 30, 60);
        Blocks.fire.setFireInfo(Blocks.leaves2, 30, 60);
        Blocks.fire.setFireInfo(Blocks.bookshelf, 30, 20);
        Blocks.fire.setFireInfo(Blocks.tnt, 15, 100);
        Blocks.fire.setFireInfo(Blocks.tallgrass, 60, 100);
        Blocks.fire.setFireInfo(Blocks.double_plant, 60, 100);
        Blocks.fire.setFireInfo(Blocks.yellow_flower, 60, 100);
        Blocks.fire.setFireInfo(Blocks.red_flower, 60, 100);
        Blocks.fire.setFireInfo(Blocks.deadbush, 60, 100);
        Blocks.fire.setFireInfo(Blocks.wool, 30, 60);
        Blocks.fire.setFireInfo(Blocks.vine, 15, 100);
        Blocks.fire.setFireInfo(Blocks.coal_block, 5, 5);
        Blocks.fire.setFireInfo(Blocks.hay_block, 60, 20);
        Blocks.fire.setFireInfo(Blocks.carpet, 60, 20);
    }

    public void setFireInfo(Block par0, int par1, int par2) {
        this.encouragements.put(par0, par1);
        this.flammabilities.put(par0, par2);
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World par0, BlockPos par1, IBlockState par2) {
        return null;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public int quantityDropped(Random par0) {
        return 0;
    }

    @Override
    public int tickRate(World par0) {
        return 30;
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (par0.getGameRules().getBoolean("doFireTick")) {
            if (!this.canPlaceBlockAt(par0, par1)) {
                par0.setBlockToAir(par1);
            }

            Block var5 = par0.getBlockState(par1.down()).getBlock();
            boolean var6 = var5 == Blocks.netherrack;
            if (par0.provider instanceof WorldProviderEnd && var5 == Blocks.bedrock) {
                var6 = true;
            }

            if (!var6 && par0.isRaining() && this.canDie(par0, par1)) {
                par0.setBlockToAir(par1);
            } else {
                int var7 = par2.getValue(AGE);
                if (var7 < 15) {
                    par2 = par2.withProperty(AGE, var7 + par3.nextInt(3) / 2);
                    par0.setBlockState(par1, par2, 4);
                }

                par0.scheduleUpdate(par1, this, this.tickRate(par0) + par3.nextInt(10));
                if (!var6) {
                    if (!this.canNeighborCatchFire(par0, par1)) {
                        if (!World.doesBlockHaveSolidTopSurface(par0, par1.down()) || var7 > 3) {
                            par0.setBlockToAir(par1);
                        }

                        return;
                    }

                    if (!this.canCatchFire(par0, par1.down()) && var7 == 15 && par3.nextInt(4) == 0) {
                        par0.setBlockToAir(par1);
                        return;
                    }
                }

                boolean var8 = par0.isBlockinHighHumidity(par1);
                byte var9 = 0;
                if (var8) {
                    var9 = -50;
                }

                this.catchOnFire(par0, par1.east(), 300 + var9, par3, var7);
                this.catchOnFire(par0, par1.west(), 300 + var9, par3, var7);
                this.catchOnFire(par0, par1.down(), 250 + var9, par3, var7);
                this.catchOnFire(par0, par1.up(), 250 + var9, par3, var7);
                this.catchOnFire(par0, par1.north(), 300 + var9, par3, var7);
                this.catchOnFire(par0, par1.south(), 300 + var9, par3, var7);

                for (int var10 = -1; var10 <= 1; var10++) {
                    for (int var11 = -1; var11 <= 1; var11++) {
                        for (int var12 = -1; var12 <= 4; var12++) {
                            if (var10 != 0 || var12 != 0 || var11 != 0) {
                                int var13 = 100;
                                if (var12 > 1) {
                                    var13 += (var12 - 1) * 100;
                                }

                                BlockPos var14 = par1.add(var10, var12, var11);
                                int var15 = this.getNeighborEncouragement(par0, var14);
                                if (var15 > 0) {
                                    int var16 = (var15 + 40 + par0.getDifficulty().getDifficultyId() * 7) / (var7 + 30);
                                    if (var8) {
                                        var16 /= 2;
                                    }

                                    if (var16 > 0
                                        && par3.nextInt(var13) <= var16
                                        && (!par0.isRaining() || !this.canDie(par0, var14))) {
                                        int var17 = var7 + par3.nextInt(5) / 4;
                                        if (var17 > 15) {
                                            var17 = 15;
                                        }

                                        par0.setBlockState(var14, par2.withProperty(AGE, var17), 3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    protected boolean canDie(World par0, BlockPos par1) {
        return par0.isRainingAt(par1)
            || par0.isRainingAt(par1.west())
            || par0.isRainingAt(par1.east())
            || par0.isRainingAt(par1.north())
            || par0.isRainingAt(par1.south());
    }

    @Override
    public boolean requiresUpdates() {
        return false;
    }

    private int getFlammability(Block par0) {
        Integer var2 = this.flammabilities.get(par0);
        return var2 == null ? 0 : var2;
    }

    private int getEncouragement(Block par0) {
        Integer var2 = this.encouragements.get(par0);
        return var2 == null ? 0 : var2;
    }

    private void catchOnFire(World par0, BlockPos par1, int par2, Random par3, int par4) {
        int var6 = this.getFlammability(par0.getBlockState(par1).getBlock());
        if (par3.nextInt(par2) < var6) {
            IBlockState var7 = par0.getBlockState(par1);
            if (par3.nextInt(par4 + 10) < 5 && !par0.isRainingAt(par1)) {
                int var8 = par4 + par3.nextInt(5) / 4;
                if (var8 > 15) {
                    var8 = 15;
                }

                par0.setBlockState(par1, this.getDefaultState().withProperty(AGE, var8), 3);
            } else {
                par0.setBlockToAir(par1);
            }

            if (var7.getBlock() == Blocks.tnt) {
                Blocks.tnt.onBlockDestroyedByPlayer(par0, par1, var7.withProperty(BlockTNT.EXPLODE, true));
            }
        }
    }

    private boolean canNeighborCatchFire(World par0, BlockPos par1) {
        for (EnumFacing var6 : EnumFacing.values()) {
            if (this.canCatchFire(par0, par1.offset(var6))) {
                return true;
            }
        }

        return false;
    }

    private int getNeighborEncouragement(World par0, BlockPos par1) {
        if (!par0.isAirBlock(par1)) {
            return 0;
        }

        int var3 = 0;

        for (EnumFacing var7 : EnumFacing.values()) {
            var3 = Math.max(this.getEncouragement(par0.getBlockState(par1.offset(var7)).getBlock()), var3);
        }

        return var3;
    }

    @Override
    public boolean isCollidable() {
        return false;
    }

    public boolean canCatchFire(IBlockAccess par0, BlockPos par1) {
        return this.getEncouragement(par0.getBlockState(par1).getBlock()) > 0;
    }

    @Override
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        return World.doesBlockHaveSolidTopSurface(par0, par1.down()) || this.canNeighborCatchFire(par0, par1);
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        if (!World.doesBlockHaveSolidTopSurface(par0, par1.down()) && !this.canNeighborCatchFire(par0, par1)) {
            par0.setBlockToAir(par1);
        }
    }

    @Override
    public void onBlockAdded(World par0, BlockPos par1, IBlockState par2) {
        if (par0.provider.getDimensionId() > 0 || !Blocks.portal.func_176548_d(par0, par1)) {
            if (!World.doesBlockHaveSolidTopSurface(par0, par1.down()) && !this.canNeighborCatchFire(par0, par1)) {
                par0.setBlockToAir(par1);
            } else {
                par0.scheduleUpdate(par1, this, this.tickRate(par0) + par0.rand.nextInt(10));
            }
        }
    }

    @Override
    public void randomDisplayTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (par3.nextInt(24) == 0) {
            par0.playSound(
                par1.getX() + 0.5F,
                par1.getY() + 0.5F,
                par1.getZ() + 0.5F,
                "fire.fire",
                1.0F + par3.nextFloat(),
                par3.nextFloat() * 0.7F + 0.3F,
                false
            );
        }

        if (!World.doesBlockHaveSolidTopSurface(par0, par1.down()) && !Blocks.fire.canCatchFire(par0, par1.down())) {
            if (Blocks.fire.canCatchFire(par0, par1.west())) {
                for (int var12 = 0; var12 < 2; var12++) {
                    double var17 = par1.getX() + par3.nextDouble() * 0.1F;
                    double var22 = par1.getY() + par3.nextDouble();
                    double var27 = par1.getZ() + par3.nextDouble();
                    par0.spawnParticle(EnumParticleTypes.SMOKE_LARGE, var17, var22, var27, 0.0, 0.0, 0.0);
                }
            }

            if (Blocks.fire.canCatchFire(par0, par1.east())) {
                for (int var13 = 0; var13 < 2; var13++) {
                    double var18 = par1.getX() + 1 - par3.nextDouble() * 0.1F;
                    double var23 = par1.getY() + par3.nextDouble();
                    double var28 = par1.getZ() + par3.nextDouble();
                    par0.spawnParticle(EnumParticleTypes.SMOKE_LARGE, var18, var23, var28, 0.0, 0.0, 0.0);
                }
            }

            if (Blocks.fire.canCatchFire(par0, par1.north())) {
                for (int var14 = 0; var14 < 2; var14++) {
                    double var19 = par1.getX() + par3.nextDouble();
                    double var24 = par1.getY() + par3.nextDouble();
                    double var29 = par1.getZ() + par3.nextDouble() * 0.1F;
                    par0.spawnParticle(EnumParticleTypes.SMOKE_LARGE, var19, var24, var29, 0.0, 0.0, 0.0);
                }
            }

            if (Blocks.fire.canCatchFire(par0, par1.south())) {
                for (int var15 = 0; var15 < 2; var15++) {
                    double var20 = par1.getX() + par3.nextDouble();
                    double var25 = par1.getY() + par3.nextDouble();
                    double var30 = par1.getZ() + 1 - par3.nextDouble() * 0.1F;
                    par0.spawnParticle(EnumParticleTypes.SMOKE_LARGE, var20, var25, var30, 0.0, 0.0, 0.0);
                }
            }

            if (Blocks.fire.canCatchFire(par0, par1.up())) {
                for (int var16 = 0; var16 < 2; var16++) {
                    double var21 = par1.getX() + par3.nextDouble();
                    double var26 = par1.getY() + 1 - par3.nextDouble() * 0.1F;
                    double var31 = par1.getZ() + par3.nextDouble();
                    par0.spawnParticle(EnumParticleTypes.SMOKE_LARGE, var21, var26, var31, 0.0, 0.0, 0.0);
                }
            }
        } else {
            for (int var5 = 0; var5 < 3; var5++) {
                double var6 = par1.getX() + par3.nextDouble();
                double var8 = par1.getY() + par3.nextDouble() * 0.5 + 0.5;
                double var10 = par1.getZ() + par3.nextDouble();
                par0.spawnParticle(EnumParticleTypes.SMOKE_LARGE, var6, var8, var10, 0.0, 0.0, 0.0);
            }
        }
    }

    @Override
    public MapColor getMapColor(IBlockState par0) {
        return MapColor.tntColor;
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.CUTOUT;
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(AGE, par0);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(AGE);
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, AGE, NORTH, EAST, SOUTH, WEST, UPPER, FLIP, ALT);
    }
}
