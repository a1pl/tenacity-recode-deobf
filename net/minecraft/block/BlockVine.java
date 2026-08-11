package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.ColorizerFoliage;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockVine extends Block {
    public static final PropertyBool UP = PropertyBool.create("up");
    public static final PropertyBool NORTH = PropertyBool.create("north");
    public static final PropertyBool EAST = PropertyBool.create("east");
    public static final PropertyBool SOUTH = PropertyBool.create("south");
    public static final PropertyBool WEST = PropertyBool.create("west");
    public static final PropertyBool[] ALL_FACES = new PropertyBool[]{UP, NORTH, SOUTH, WEST, EAST};

    public BlockVine() {
        super(Material.vine);
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(UP, false)
                .withProperty(NORTH, false)
                .withProperty(EAST, false)
                .withProperty(SOUTH, false)
                .withProperty(WEST, false)
        );
        this.setTickRandomly(true);
        this.setCreativeTab(CreativeTabs.tabDecorations);
    }

    @Override
    public IBlockState getActualState(IBlockState par0, IBlockAccess par1, BlockPos par2) {
        return par0.withProperty(UP, par1.getBlockState(par2.up()).getBlock().isBlockNormalCube());
    }

    @Override
    public void setBlockBoundsForItemRender() {
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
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
    public boolean isReplaceable(World par0, BlockPos par1) {
        return true;
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        float var3 = 0.0625F;
        float var4 = 1.0F;
        float var5 = 1.0F;
        float var6 = 1.0F;
        float var7 = 0.0F;
        float var8 = 0.0F;
        float var9 = 0.0F;
        boolean var10 = false;
        if (par0.getBlockState(par1).getValue(WEST)) {
            var7 = Math.max(var7, 0.0625F);
            var4 = 0.0F;
            var5 = 0.0F;
            var8 = 1.0F;
            var6 = 0.0F;
            var9 = 1.0F;
            var10 = true;
        }

        if (par0.getBlockState(par1).getValue(EAST)) {
            var4 = Math.min(var4, 0.9375F);
            var7 = 1.0F;
            var5 = 0.0F;
            var8 = 1.0F;
            var6 = 0.0F;
            var9 = 1.0F;
            var10 = true;
        }

        if (par0.getBlockState(par1).getValue(NORTH)) {
            var9 = Math.max(var9, 0.0625F);
            var6 = 0.0F;
            var4 = 0.0F;
            var7 = 1.0F;
            var5 = 0.0F;
            var8 = 1.0F;
            var10 = true;
        }

        if (par0.getBlockState(par1).getValue(SOUTH)) {
            var6 = Math.min(var6, 0.9375F);
            var9 = 1.0F;
            var4 = 0.0F;
            var7 = 1.0F;
            var5 = 0.0F;
            var8 = 1.0F;
            var10 = true;
        }

        if (!var10 && this.canPlaceOn(par0.getBlockState(par1.up()).getBlock())) {
            var5 = Math.min(var5, 0.9375F);
            var8 = 1.0F;
            var4 = 0.0F;
            var7 = 1.0F;
            var6 = 0.0F;
            var9 = 1.0F;
        }

        this.setBlockBounds(var4, var5, var6, var7, var8, var9);
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World par0, BlockPos par1, IBlockState par2) {
        return null;
    }

    @Override
    public boolean canPlaceBlockOnSide(World par0, BlockPos par1, EnumFacing par2) {
        switch (par2) {
            case UP:
                return this.canPlaceOn(par0.getBlockState(par1.up()).getBlock());
            case NORTH:
            case SOUTH:
            case EAST:
            case WEST:
                return this.canPlaceOn(par0.getBlockState(par1.offset(par2.getOpposite())).getBlock());
            default:
                return false;
        }
    }

    private boolean canPlaceOn(Block par0) {
        return par0.isFullCube() && par0.blockMaterial.blocksMovement();
    }

    private boolean recheckGrownSides(World par0, BlockPos par1, IBlockState par2) {
        IBlockState var4 = par2;

        for (EnumFacing var6 : EnumFacing.Plane.HORIZONTAL) {
            PropertyBool var7 = getPropertyFor(var6);
            if (par2.getValue(var7) && !this.canPlaceOn(par0.getBlockState(par1.offset(var6)).getBlock())) {
                IBlockState var8 = par0.getBlockState(par1.up());
                if (var8.getBlock() != this || !var8.getValue(var7)) {
                    par2 = par2.withProperty(var7, false);
                }
            }
        }

        if (getNumGrownFaces(par2) == 0) {
            return false;
        }

        if (var4 != par2) {
            par0.setBlockState(par1, par2, 2);
        }

        return true;
    }

    @Override
    public int getBlockColor() {
        return ColorizerFoliage.getFoliageColorBasic();
    }

    @Override
    public int getRenderColor(IBlockState par0) {
        return ColorizerFoliage.getFoliageColorBasic();
    }

    @Override
    public int colorMultiplier(IBlockAccess par0, BlockPos par1, int par2) {
        return par0.getBiomeGenForCoords(par1).getFoliageColorAtPos(par1);
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        if (!par0.isRemote && !this.recheckGrownSides(par0, par1, par2)) {
            this.dropBlockAsItem(par0, par1, par2, 0);
            par0.setBlockToAir(par1);
        }
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (!par0.isRemote && par0.rand.nextInt(4) == 0) {
            byte var5 = 4;
            int var6 = 5;
            boolean var7 = false;

            label182:
            for (int var8 = -var5; var8 <= var5; var8++) {
                for (int var9 = -var5; var9 <= var5; var9++) {
                    for (int var10 = -1; var10 <= 1; var10++) {
                        if (par0.getBlockState(par1.add(var8, var10, var9)).getBlock() == this) {
                            if (--var6 <= 0) {
                                var7 = true;
                                break label182;
                            }
                        }
                    }
                }
            }

            EnumFacing var18 = EnumFacing.random(par3);
            BlockPos var19 = par1.up();
            if (var18 == EnumFacing.UP && par1.getY() < 255 && par0.isAirBlock(var19)) {
                if (!var7) {
                    IBlockState var22 = par2;

                    for (EnumFacing var26 : EnumFacing.Plane.HORIZONTAL) {
                        if (par3.nextBoolean() || !this.canPlaceOn(par0.getBlockState(var19.offset(var26)).getBlock())) {
                            var22 = var22.withProperty(getPropertyFor(var26), false);
                        }
                    }

                    if (var22.getValue(NORTH) || var22.getValue(EAST) || var22.getValue(SOUTH) || var22.getValue(WEST)) {
                        par0.setBlockState(var19, var22, 2);
                    }
                }
            } else if (!var18.getAxis().isHorizontal() || par2.getValue(getPropertyFor(var18))) {
                if (par1.getY() > 1) {
                    BlockPos var21 = par1.down();
                    IBlockState var23 = par0.getBlockState(var21);
                    Block var25 = var23.getBlock();
                    if (var25.blockMaterial == Material.air) {
                        IBlockState var27 = par2;

                        for (EnumFacing var31 : EnumFacing.Plane.HORIZONTAL) {
                            if (par3.nextBoolean()) {
                                var27 = var27.withProperty(getPropertyFor(var31), false);
                            }
                        }

                        if (var27.getValue(NORTH)
                            || var27.getValue(EAST)
                            || var27.getValue(SOUTH)
                            || var27.getValue(WEST)) {
                            par0.setBlockState(var21, var27, 2);
                        }
                    } else if (var25 == this) {
                        IBlockState var28 = var23;

                        for (EnumFacing var32 : EnumFacing.Plane.HORIZONTAL) {
                            PropertyBool var33 = getPropertyFor(var32);
                            if (par3.nextBoolean() && par2.getValue(var33)) {
                                var28 = var28.withProperty(var33, true);
                            }
                        }

                        if (var28.getValue(NORTH)
                            || var28.getValue(EAST)
                            || var28.getValue(SOUTH)
                            || var28.getValue(WEST)) {
                            par0.setBlockState(var21, var28, 2);
                        }
                    }
                }
            } else if (!var7) {
                BlockPos var20 = par1.offset(var18);
                Block var11 = par0.getBlockState(var20).getBlock();
                if (var11.blockMaterial == Material.air) {
                    EnumFacing var12 = var18.rotateY();
                    EnumFacing var13 = var18.rotateYCCW();
                    boolean var14 = par2.getValue(getPropertyFor(var12));
                    boolean var15 = par2.getValue(getPropertyFor(var13));
                    BlockPos var16 = var20.offset(var12);
                    BlockPos var17 = var20.offset(var13);
                    if (var14 && this.canPlaceOn(par0.getBlockState(var16).getBlock())) {
                        par0.setBlockState(var20, this.getDefaultState().withProperty(getPropertyFor(var12), true), 2);
                    } else if (var15 && this.canPlaceOn(par0.getBlockState(var17).getBlock())) {
                        par0.setBlockState(var20, this.getDefaultState().withProperty(getPropertyFor(var13), true), 2);
                    } else if (var14
                        && par0.isAirBlock(var16)
                        && this.canPlaceOn(par0.getBlockState(par1.offset(var12)).getBlock())) {
                        par0.setBlockState(
                            var16, this.getDefaultState().withProperty(getPropertyFor(var18.getOpposite()), true), 2
                        );
                    } else if (var15
                        && par0.isAirBlock(var17)
                        && this.canPlaceOn(par0.getBlockState(par1.offset(var13)).getBlock())) {
                        par0.setBlockState(
                            var17, this.getDefaultState().withProperty(getPropertyFor(var18.getOpposite()), true), 2
                        );
                    } else if (this.canPlaceOn(par0.getBlockState(var20.up()).getBlock())) {
                        par0.setBlockState(var20, this.getDefaultState(), 2);
                    }
                } else if (var11.blockMaterial.isOpaque() && var11.isFullCube()) {
                    par0.setBlockState(par1, par2.withProperty(getPropertyFor(var18), true), 2);
                }
            }
        }
    }

    @Override
    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        IBlockState var9 = this.getDefaultState()
            .withProperty(UP, false)
            .withProperty(NORTH, false)
            .withProperty(EAST, false)
            .withProperty(SOUTH, false)
            .withProperty(WEST, false);
        return par2.getAxis().isHorizontal() ? var9.withProperty(getPropertyFor(par2.getOpposite()), true) : var9;
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return null;
    }

    @Override
    public int quantityDropped(Random par0) {
        return 0;
    }

    @Override
    public void harvestBlock(World par0, EntityPlayer par1, BlockPos par2, IBlockState par3, TileEntity par4) {
        if (!par0.isRemote
            && par1.getCurrentEquippedItem() != null
            && par1.getCurrentEquippedItem().getItem() == Items.shears) {
            par1.triggerAchievement(StatList.mineBlockStatArray[Block.getIdFromBlock(this)]);
            spawnAsEntity(par0, par2, new ItemStack(Blocks.vine, 1, 0));
        } else {
            super.harvestBlock(par0, par1, par2, par3, par4);
        }
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.CUTOUT;
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState()
            .withProperty(SOUTH, (par0 & 1) > 0)
            .withProperty(WEST, (par0 & 2) > 0)
            .withProperty(NORTH, (par0 & 4) > 0)
            .withProperty(EAST, (par0 & 8) > 0);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        byte var2 = 0;
        if (par0.getValue(SOUTH)) {
            var2 |= 1;
        }

        if (par0.getValue(WEST)) {
            var2 |= 2;
        }

        if (par0.getValue(NORTH)) {
            var2 |= 4;
        }

        if (par0.getValue(EAST)) {
            var2 |= 8;
        }

        return var2;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, UP, NORTH, EAST, SOUTH, WEST);
    }

    public static PropertyBool getPropertyFor(EnumFacing par0) {
        switch (par0) {
            case UP:
                return UP;
            case NORTH:
                return NORTH;
            case SOUTH:
                return SOUTH;
            case EAST:
                return EAST;
            case WEST:
                return WEST;
            default:
                throw new IllegalArgumentException(par0 + " is an invalid choice");
        }
    }

    public static int getNumGrownFaces(IBlockState par0) {
        int var1 = 0;

        for (PropertyBool var5 : ALL_FACES) {
            if (par0.getValue(var5)) {
                var1++;
            }
        }

        return var1;
    }
}
