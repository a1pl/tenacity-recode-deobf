package net.minecraft.block;

import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockPistonStructureHelper;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityPiston;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockPistonBase extends Block {
    public static final PropertyDirection FACING = PropertyDirection.create("facing");
    public static final PropertyBool EXTENDED = PropertyBool.create("extended");
    private final boolean isSticky;

    public BlockPistonBase(boolean par0) {
        super(Material.piston);
        this.setDefaultState(
            this.blockState.getBaseState().withProperty(FACING, EnumFacing.NORTH).withProperty(EXTENDED, false)
        );
        this.isSticky = par0;
        this.setStepSound(soundTypePiston);
        this.setHardness(0.5F);
        this.setCreativeTab(CreativeTabs.tabRedstone);
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public void onBlockPlacedBy(World par0, BlockPos par1, IBlockState par2, EntityLivingBase par3, ItemStack par4) {
        par0.setBlockState(par1, par2.withProperty(FACING, getFacingFromEntity(par0, par1, par3)), 2);
        if (!par0.isRemote) {
            this.checkForMove(par0, par1, par2);
        }
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        if (!par0.isRemote) {
            this.checkForMove(par0, par1, par2);
        }
    }

    @Override
    public void onBlockAdded(World par0, BlockPos par1, IBlockState par2) {
        if (!par0.isRemote && par0.getTileEntity(par1) == null) {
            this.checkForMove(par0, par1, par2);
        }
    }

    @Override
    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        return this.getDefaultState()
            .withProperty(FACING, getFacingFromEntity(par0, par1, par7))
            .withProperty(EXTENDED, false);
    }

    private void checkForMove(World par0, BlockPos par1, IBlockState par2) {
        EnumFacing var4 = par2.getValue(FACING);
        boolean var5 = this.shouldBeExtended(par0, par1, var4);
        if (var5 && !par2.getValue(EXTENDED)) {
            if (new BlockPistonStructureHelper(par0, par1, var4, true).canMove()) {
                par0.addBlockEvent(par1, this, 0, var4.getIndex());
            }
        } else if (!var5 && par2.getValue(EXTENDED)) {
            par0.setBlockState(par1, par2.withProperty(EXTENDED, false), 2);
            par0.addBlockEvent(par1, this, 1, var4.getIndex());
        }
    }

    private boolean shouldBeExtended(World par0, BlockPos par1, EnumFacing par2) {
        for (EnumFacing var7 : EnumFacing.values()) {
            if (var7 != par2 && par0.isSidePowered(par1.offset(var7), var7)) {
                return true;
            }
        }

        if (par0.isSidePowered(par1, EnumFacing.DOWN)) {
            return true;
        }

        BlockPos var9 = par1.up();

        for (EnumFacing var8 : EnumFacing.values()) {
            if (var8 != EnumFacing.DOWN && par0.isSidePowered(var9.offset(var8), var8)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean onBlockEventReceived(World par0, BlockPos par1, IBlockState par2, int par3, int par4) {
        EnumFacing var6 = par2.getValue(FACING);
        if (!par0.isRemote) {
            boolean var7 = this.shouldBeExtended(par0, par1, var6);
            if (var7 && par3 == 1) {
                par0.setBlockState(par1, par2.withProperty(EXTENDED, true), 2);
                return false;
            }

            if (!var7 && par3 == 0) {
                return false;
            }
        }

        if (par3 == 0) {
            if (!this.doMove(par0, par1, var6, true)) {
                return false;
            }

            par0.setBlockState(par1, par2.withProperty(EXTENDED, true), 2);
            par0.playSoundEffect(
                par1.getX() + 0.5,
                par1.getY() + 0.5,
                par1.getZ() + 0.5,
                "tile.piston.out",
                0.5F,
                par0.rand.nextFloat() * 0.25F + 0.6F
            );
        } else if (par3 == 1) {
            TileEntity var13 = par0.getTileEntity(par1.offset(var6));
            if (var13 instanceof TileEntityPiston) {
                ((TileEntityPiston)var13).clearPistonTileEntity();
            }

            par0.setBlockState(
                par1,
                Blocks.piston_extension
                    .getDefaultState()
                    .withProperty(BlockPistonMoving.FACING, var6)
                    .withProperty(
                        BlockPistonMoving.TYPE,
                        this.isSticky
                            ? BlockPistonExtension.EnumPistonType.STICKY
                            : BlockPistonExtension.EnumPistonType.DEFAULT
                    ),
                3
            );
            par0.setTileEntity(par1, BlockPistonMoving.newTileEntity(this.getStateFromMeta(par4), var6, false, true));
            if (this.isSticky) {
                BlockPos var8 = par1.add(
                    var6.getFrontOffsetX() * 2, var6.getFrontOffsetY() * 2, var6.getFrontOffsetZ() * 2
                );
                Block var9 = par0.getBlockState(var8).getBlock();
                boolean var10 = false;
                if (var9 == Blocks.piston_extension) {
                    TileEntity var11 = par0.getTileEntity(var8);
                    if (var11 instanceof TileEntityPiston) {
                        TileEntityPiston var12 = (TileEntityPiston)var11;
                        if (var12.getFacing() == var6 && var12.isExtending()) {
                            var12.clearPistonTileEntity();
                            var10 = true;
                        }
                    }
                }

                if (!var10
                    && var9.getMaterial() != Material.air
                    && canPush(var9, par0, var8, var6.getOpposite(), false)
                    && (var9.getMobilityFlag() == 0 || var9 == Blocks.piston || var9 == Blocks.sticky_piston)) {
                    this.doMove(par0, par1, var6, false);
                }
            } else {
                par0.setBlockToAir(par1.offset(var6));
            }

            par0.playSoundEffect(
                par1.getX() + 0.5,
                par1.getY() + 0.5,
                par1.getZ() + 0.5,
                "tile.piston.in",
                0.5F,
                par0.rand.nextFloat() * 0.15F + 0.6F
            );
        }

        return true;
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        IBlockState var3 = par0.getBlockState(par1);
        if (var3.getBlock() == this && var3.getValue(EXTENDED)) {
            float var4 = 0.25F;
            EnumFacing var5 = var3.getValue(FACING);
            if (var5 != null) {
                switch (var5) {
                    case DOWN:
                        this.setBlockBounds(0.0F, 0.25F, 0.0F, 1.0F, 1.0F, 1.0F);
                        break;
                    case UP:
                        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.75F, 1.0F);
                        break;
                    case NORTH:
                        this.setBlockBounds(0.0F, 0.0F, 0.25F, 1.0F, 1.0F, 1.0F);
                        break;
                    case SOUTH:
                        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.75F);
                        break;
                    case WEST:
                        this.setBlockBounds(0.25F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
                        break;
                    case EAST:
                        this.setBlockBounds(0.0F, 0.0F, 0.0F, 0.75F, 1.0F, 1.0F);
                }
            }
        } else {
            this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    @Override
    public void setBlockBoundsForItemRender() {
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
    }

    @Override
    public void addCollisionBoxesToList(
        World par0, BlockPos par1, IBlockState par2, AxisAlignedBB par3, List<AxisAlignedBB> par4, Entity par5
    ) {
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
        super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World par0, BlockPos par1, IBlockState par2) {
        this.setBlockBoundsBasedOnState(par0, par1);
        return super.getCollisionBoundingBox(par0, par1, par2);
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    public static EnumFacing getFacing(int par0) {
        int var1 = par0 & 7;
        return var1 > 5 ? null : EnumFacing.getFront(var1);
    }

    public static EnumFacing getFacingFromEntity(World par0, BlockPos par1, EntityLivingBase par2) {
        if (MathHelper.abs((float)par2.posX - par1.getX()) < 2.0F
            && MathHelper.abs((float)par2.posZ - par1.getZ()) < 2.0F) {
            double var3 = par2.posY + par2.getEyeHeight();
            if (var3 - par1.getY() > 2.0) {
                return EnumFacing.UP;
            }

            if (par1.getY() - var3 > 0.0) {
                return EnumFacing.DOWN;
            }
        }

        return par2.getHorizontalFacing().getOpposite();
    }

    public static boolean canPush(Block par0, World par1, BlockPos par2, EnumFacing par3, boolean par4) {
        if (par0 == Blocks.obsidian) {
            return false;
        }

        if (!par1.getWorldBorder().contains(par2)) {
            return false;
        }

        if (par2.getY() >= 0 && (par3 != EnumFacing.DOWN || par2.getY() != 0)) {
            if (par2.getY() <= par1.getHeight() - 1 && (par3 != EnumFacing.UP || par2.getY() != par1.getHeight() - 1)) {
                if (par0 != Blocks.piston && par0 != Blocks.sticky_piston) {
                    if (par0.getBlockHardness() == -1.0F) {
                        return false;
                    }

                    if (par0.getMobilityFlag() == 2) {
                        return false;
                    }

                    if (par0.getMobilityFlag() == 1) {
                        if (!par4) {
                            return false;
                        }

                        return true;
                    }
                } else if (par1.getBlockState(par2).getValue(EXTENDED)) {
                    return false;
                }

                return !(par0 instanceof ITileEntityProvider);
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    private boolean doMove(World par0, BlockPos par1, EnumFacing par2, boolean par3) {
        if (!par3) {
            par0.setBlockToAir(par1.offset(par2));
        }

        BlockPistonStructureHelper var5 = new BlockPistonStructureHelper(par0, par1, par2, par3);
        List var6 = var5.getBlocksToMove();
        List var7 = var5.getBlocksToDestroy();
        if (!var5.canMove()) {
            return false;
        }

        int var8 = var6.size() + var7.size();
        Block[] var9 = new Block[var8];
        EnumFacing var10 = par3 ? par2 : par2.getOpposite();

        for (int var11 = var7.size() - 1; var11 >= 0; var11--) {
            BlockPos var12 = (BlockPos)var7.get(var11);
            Block var13 = par0.getBlockState(var12).getBlock();
            var13.dropBlockAsItem(par0, var12, par0.getBlockState(var12), 0);
            par0.setBlockToAir(var12);
            var9[--var8] = var13;
        }

        for (int var15 = var6.size() - 1; var15 >= 0; var15--) {
            BlockPos var17 = (BlockPos)var6.get(var15);
            IBlockState var22 = par0.getBlockState(var17);
            Block var14 = var22.getBlock();
            var14.getMetaFromState(var22);
            par0.setBlockToAir(var17);
            var17 = var17.offset(var10);
            par0.setBlockState(var17, Blocks.piston_extension.getDefaultState().withProperty(FACING, par2), 4);
            par0.setTileEntity(var17, BlockPistonMoving.newTileEntity(var22, par2, par3, false));
            var9[--var8] = var14;
        }

        BlockPos var16 = par1.offset(par2);
        if (par3) {
            BlockPistonExtension.EnumPistonType var19 = this.isSticky
                ? BlockPistonExtension.EnumPistonType.STICKY
                : BlockPistonExtension.EnumPistonType.DEFAULT;
            IBlockState var23 = Blocks.piston_head
                .getDefaultState()
                .withProperty(BlockPistonExtension.FACING, par2)
                .withProperty(BlockPistonExtension.TYPE, var19);
            IBlockState var24 = Blocks.piston_extension
                .getDefaultState()
                .withProperty(BlockPistonMoving.FACING, par2)
                .withProperty(
                    BlockPistonMoving.TYPE,
                    this.isSticky
                        ? BlockPistonExtension.EnumPistonType.STICKY
                        : BlockPistonExtension.EnumPistonType.DEFAULT
                );
            par0.setBlockState(var16, var24, 4);
            par0.setTileEntity(var16, BlockPistonMoving.newTileEntity(var23, par2, true, false));
        }

        for (int var20 = var7.size() - 1; var20 >= 0; var20--) {
            par0.notifyNeighborsOfStateChange((BlockPos)var7.get(var20), var9[var8++]);
        }

        for (int var21 = var6.size() - 1; var21 >= 0; var21--) {
            par0.notifyNeighborsOfStateChange((BlockPos)var6.get(var21), var9[var8++]);
        }

        if (par3) {
            par0.notifyNeighborsOfStateChange(var16, Blocks.piston_head);
            par0.notifyNeighborsOfStateChange(par1, this);
        }

        return true;
    }

    @Override
    public IBlockState getStateForEntityRender(IBlockState par0) {
        return this.getDefaultState().withProperty(FACING, EnumFacing.UP);
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(FACING, getFacing(par0)).withProperty(EXTENDED, (par0 & 8) > 0);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        int var2 = 0;
        var2 |= par0.getValue(FACING).getIndex();
        if (par0.getValue(EXTENDED)) {
            var2 |= 8;
        }

        return var2;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, FACING, EXTENDED);
    }
}
