package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityFlowerPot;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.StatCollector;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockFlowerPot extends BlockContainer {
    public static final PropertyInteger LEGACY_DATA = PropertyInteger.create("legacy_data", 0, 15);
    public static final PropertyEnum<BlockFlowerPot.EnumFlowerType> CONTENTS = PropertyEnum.create(
        "contents", BlockFlowerPot.EnumFlowerType.class
    );

    public BlockFlowerPot() {
        super(Material.circuits);
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(CONTENTS, BlockFlowerPot.EnumFlowerType.EMPTY)
                .withProperty(LEGACY_DATA, 0)
        );
        this.setBlockBoundsForItemRender();
    }

    @Override
    public String getLocalizedName() {
        return StatCollector.translateToLocal("item.flowerPot.name");
    }

    @Override
    public void setBlockBoundsForItemRender() {
        float var1 = 0.375F;
        float var2 = var1 / 2.0F;
        this.setBlockBounds(0.5F - var2, 0.0F, 0.5F - var2, 0.5F + var2, var1, 0.5F + var2);
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public int getRenderType() {
        return 3;
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public int colorMultiplier(IBlockAccess par0, BlockPos par1, int par2) {
        TileEntity var4 = par0.getTileEntity(par1);
        if (var4 instanceof TileEntityFlowerPot) {
            Item var5 = ((TileEntityFlowerPot)var4).getFlowerPotItem();
            if (var5 instanceof ItemBlock) {
                return Block.getBlockFromItem(var5).colorMultiplier(par0, par1, par2);
            }
        }

        return 16777215;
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
        ItemStack var9 = par3.inventory.getCurrentItem();
        if (var9 != null && var9.getItem() instanceof ItemBlock) {
            TileEntityFlowerPot var10 = this.getTileEntity(par0, par1);
            if (var10 == null) {
                return false;
            }

            if (var10.getFlowerPotItem() != null) {
                return false;
            }

            Block var11 = Block.getBlockFromItem(var9.getItem());
            if (!this.canNotContain(var11, var9.getMetadata())) {
                return false;
            }

            var10.setFlowerPotData(var9.getItem(), var9.getMetadata());
            var10.markDirty();
            par0.markBlockForUpdate(par1);
            par3.triggerAchievement(StatList.field_181736_T);
            if (!par3.capabilities.isCreativeMode && --var9.stackSize <= 0) {
                par3.inventory.setInventorySlotContents(par3.inventory.currentItem, (ItemStack)null);
            }

            return true;
        } else {
            return false;
        }
    }

    private boolean canNotContain(Block par0, int par1) {
        return par0 != Blocks.yellow_flower
                && par0 != Blocks.red_flower
                && par0 != Blocks.cactus
                && par0 != Blocks.brown_mushroom
                && par0 != Blocks.red_mushroom
                && par0 != Blocks.sapling
                && par0 != Blocks.deadbush
            ? par0 == Blocks.tallgrass && par1 == BlockTallGrass.EnumType.FERN.getMeta()
            : true;
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        TileEntityFlowerPot var3 = this.getTileEntity(par0, par1);
        return var3 != null && var3.getFlowerPotItem() != null ? var3.getFlowerPotItem() : Items.flower_pot;
    }

    @Override
    public int getDamageValue(World par0, BlockPos par1) {
        TileEntityFlowerPot var3 = this.getTileEntity(par0, par1);
        return var3 != null && var3.getFlowerPotItem() != null ? var3.getFlowerPotData() : 0;
    }

    @Override
    public boolean isFlowerPot() {
        return true;
    }

    @Override
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        return super.canPlaceBlockAt(par0, par1) && World.doesBlockHaveSolidTopSurface(par0, par1.down());
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        if (!World.doesBlockHaveSolidTopSurface(par0, par1.down())) {
            this.dropBlockAsItem(par0, par1, par2, 0);
            par0.setBlockToAir(par1);
        }
    }

    @Override
    public void breakBlock(World par0, BlockPos par1, IBlockState par2) {
        TileEntityFlowerPot var4 = this.getTileEntity(par0, par1);
        if (var4 != null && var4.getFlowerPotItem() != null) {
            spawnAsEntity(par0, par1, new ItemStack(var4.getFlowerPotItem(), 1, var4.getFlowerPotData()));
        }

        super.breakBlock(par0, par1, par2);
    }

    @Override
    public void onBlockHarvested(World par0, BlockPos par1, IBlockState par2, EntityPlayer par3) {
        super.onBlockHarvested(par0, par1, par2, par3);
        if (par3.capabilities.isCreativeMode) {
            TileEntityFlowerPot var5 = this.getTileEntity(par0, par1);
            if (var5 != null) {
                var5.setFlowerPotData((Item)null, 0);
            }
        }
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Items.flower_pot;
    }

    private TileEntityFlowerPot getTileEntity(World par0, BlockPos par1) {
        TileEntity var3 = par0.getTileEntity(par1);
        return var3 instanceof TileEntityFlowerPot ? (TileEntityFlowerPot)var3 : null;
    }

    @Override
    public TileEntity createNewTileEntity(World par0, int par1) {
        Block var3 = null;
        int var4 = 0;
        switch (par1) {
            case 1:
                var3 = Blocks.red_flower;
                var4 = BlockFlower.EnumFlowerType.POPPY.getMeta();
                break;
            case 2:
                var3 = Blocks.yellow_flower;
                break;
            case 3:
                var3 = Blocks.sapling;
                var4 = BlockPlanks.EnumType.OAK.getMetadata();
                break;
            case 4:
                var3 = Blocks.sapling;
                var4 = BlockPlanks.EnumType.SPRUCE.getMetadata();
                break;
            case 5:
                var3 = Blocks.sapling;
                var4 = BlockPlanks.EnumType.BIRCH.getMetadata();
                break;
            case 6:
                var3 = Blocks.sapling;
                var4 = BlockPlanks.EnumType.JUNGLE.getMetadata();
                break;
            case 7:
                var3 = Blocks.red_mushroom;
                break;
            case 8:
                var3 = Blocks.brown_mushroom;
                break;
            case 9:
                var3 = Blocks.cactus;
                break;
            case 10:
                var3 = Blocks.deadbush;
                break;
            case 11:
                var3 = Blocks.tallgrass;
                var4 = BlockTallGrass.EnumType.FERN.getMeta();
                break;
            case 12:
                var3 = Blocks.sapling;
                var4 = BlockPlanks.EnumType.ACACIA.getMetadata();
                break;
            case 13:
                var3 = Blocks.sapling;
                var4 = BlockPlanks.EnumType.DARK_OAK.getMetadata();
        }

        return new TileEntityFlowerPot(Item.getItemFromBlock(var3), var4);
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, CONTENTS, LEGACY_DATA);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(LEGACY_DATA);
    }

    @Override
    public IBlockState getActualState(IBlockState par0, IBlockAccess par1, BlockPos par2) {
        BlockFlowerPot.EnumFlowerType var4 = BlockFlowerPot.EnumFlowerType.EMPTY;
        TileEntity var5 = par1.getTileEntity(par2);
        if (var5 instanceof TileEntityFlowerPot) {
            TileEntityFlowerPot var6 = (TileEntityFlowerPot)var5;
            Item var7 = var6.getFlowerPotItem();
            if (var7 instanceof ItemBlock) {
                int var8 = var6.getFlowerPotData();
                Block var9 = Block.getBlockFromItem(var7);
                if (var9 == Blocks.sapling) {
                    switch (BlockPlanks.EnumType.byMetadata(var8)) {
                        case OAK:
                            var4 = BlockFlowerPot.EnumFlowerType.OAK_SAPLING;
                            break;
                        case SPRUCE:
                            var4 = BlockFlowerPot.EnumFlowerType.SPRUCE_SAPLING;
                            break;
                        case BIRCH:
                            var4 = BlockFlowerPot.EnumFlowerType.BIRCH_SAPLING;
                            break;
                        case JUNGLE:
                            var4 = BlockFlowerPot.EnumFlowerType.JUNGLE_SAPLING;
                            break;
                        case ACACIA:
                            var4 = BlockFlowerPot.EnumFlowerType.ACACIA_SAPLING;
                            break;
                        case DARK_OAK:
                            var4 = BlockFlowerPot.EnumFlowerType.DARK_OAK_SAPLING;
                            break;
                        default:
                            var4 = BlockFlowerPot.EnumFlowerType.EMPTY;
                    }
                } else if (var9 == Blocks.tallgrass) {
                    switch (var8) {
                        case 0:
                            var4 = BlockFlowerPot.EnumFlowerType.DEAD_BUSH;
                            break;
                        case 2:
                            var4 = BlockFlowerPot.EnumFlowerType.FERN;
                            break;
                        default:
                            var4 = BlockFlowerPot.EnumFlowerType.EMPTY;
                    }
                } else if (var9 == Blocks.yellow_flower) {
                    var4 = BlockFlowerPot.EnumFlowerType.DANDELION;
                } else if (var9 == Blocks.red_flower) {
                    switch (BlockFlower.EnumFlowerType.getType(BlockFlower.EnumFlowerColor.RED, var8)) {
                        case POPPY:
                            var4 = BlockFlowerPot.EnumFlowerType.POPPY;
                            break;
                        case BLUE_ORCHID:
                            var4 = BlockFlowerPot.EnumFlowerType.BLUE_ORCHID;
                            break;
                        case ALLIUM:
                            var4 = BlockFlowerPot.EnumFlowerType.ALLIUM;
                            break;
                        case HOUSTONIA:
                            var4 = BlockFlowerPot.EnumFlowerType.HOUSTONIA;
                            break;
                        case RED_TULIP:
                            var4 = BlockFlowerPot.EnumFlowerType.RED_TULIP;
                            break;
                        case ORANGE_TULIP:
                            var4 = BlockFlowerPot.EnumFlowerType.ORANGE_TULIP;
                            break;
                        case WHITE_TULIP:
                            var4 = BlockFlowerPot.EnumFlowerType.WHITE_TULIP;
                            break;
                        case PINK_TULIP:
                            var4 = BlockFlowerPot.EnumFlowerType.PINK_TULIP;
                            break;
                        case OXEYE_DAISY:
                            var4 = BlockFlowerPot.EnumFlowerType.OXEYE_DAISY;
                            break;
                        default:
                            var4 = BlockFlowerPot.EnumFlowerType.EMPTY;
                    }
                } else if (var9 == Blocks.red_mushroom) {
                    var4 = BlockFlowerPot.EnumFlowerType.MUSHROOM_RED;
                } else if (var9 == Blocks.brown_mushroom) {
                    var4 = BlockFlowerPot.EnumFlowerType.MUSHROOM_BROWN;
                } else if (var9 == Blocks.deadbush) {
                    var4 = BlockFlowerPot.EnumFlowerType.DEAD_BUSH;
                } else if (var9 == Blocks.cactus) {
                    var4 = BlockFlowerPot.EnumFlowerType.CACTUS;
                }
            }
        }

        return par0.withProperty(CONTENTS, var4);
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.CUTOUT;
    }

    public enum EnumFlowerType implements IStringSerializable {
        EMPTY("empty"),
        POPPY("rose"),
        BLUE_ORCHID("blue_orchid"),
        ALLIUM("allium"),
        HOUSTONIA("houstonia"),
        RED_TULIP("red_tulip"),
        ORANGE_TULIP("orange_tulip"),
        WHITE_TULIP("white_tulip"),
        PINK_TULIP("pink_tulip"),
        OXEYE_DAISY("oxeye_daisy"),
        DANDELION("dandelion"),
        OAK_SAPLING("oak_sapling"),
        SPRUCE_SAPLING("spruce_sapling"),
        BIRCH_SAPLING("birch_sapling"),
        JUNGLE_SAPLING("jungle_sapling"),
        ACACIA_SAPLING("acacia_sapling"),
        DARK_OAK_SAPLING("dark_oak_sapling"),
        MUSHROOM_RED("mushroom_red"),
        MUSHROOM_BROWN("mushroom_brown"),
        DEAD_BUSH("dead_bush"),
        FERN("fern"),
        CACTUS("cactus");

        private final String name;

        EnumFlowerType(String par2) {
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
