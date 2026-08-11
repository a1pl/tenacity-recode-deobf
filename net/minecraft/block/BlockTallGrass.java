package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IStringSerializable;
import net.minecraft.world.ColorizerGrass;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockTallGrass extends BlockBush implements IGrowable {
    public static final PropertyEnum<BlockTallGrass.EnumType> TYPE = PropertyEnum.create(
        "type", BlockTallGrass.EnumType.class
    );

    protected BlockTallGrass() {
        super(Material.vine);
        this.setDefaultState(this.blockState.getBaseState().withProperty(TYPE, BlockTallGrass.EnumType.DEAD_BUSH));
        float var1 = 0.4F;
        this.setBlockBounds(0.5F - var1, 0.0F, 0.5F - var1, 0.5F + var1, 0.8F, 0.5F + var1);
    }

    @Override
    public int getBlockColor() {
        return ColorizerGrass.getGrassColor(0.5, 1.0);
    }

    @Override
    public boolean canBlockStay(World par0, BlockPos par1, IBlockState par2) {
        return this.canPlaceBlockOn(par0.getBlockState(par1.down()).getBlock());
    }

    @Override
    public boolean isReplaceable(World par0, BlockPos par1) {
        return true;
    }

    @Override
    public int getRenderColor(IBlockState par0) {
        if (par0.getBlock() != this) {
            return super.getRenderColor(par0);
        }

        BlockTallGrass.EnumType var2 = par0.getValue(TYPE);
        return var2 == BlockTallGrass.EnumType.DEAD_BUSH ? 16777215 : ColorizerGrass.getGrassColor(0.5, 1.0);
    }

    @Override
    public int colorMultiplier(IBlockAccess par0, BlockPos par1, int par2) {
        return par0.getBiomeGenForCoords(par1).getGrassColorAtPos(par1);
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return par1.nextInt(8) == 0 ? Items.wheat_seeds : null;
    }

    @Override
    public int quantityDroppedWithBonus(int par0, Random par1) {
        return 1 + par1.nextInt(par0 * 2 + 1);
    }

    @Override
    public void harvestBlock(World par0, EntityPlayer par1, BlockPos par2, IBlockState par3, TileEntity par4) {
        if (!par0.isRemote
            && par1.getCurrentEquippedItem() != null
            && par1.getCurrentEquippedItem().getItem() == Items.shears) {
            par1.triggerAchievement(StatList.mineBlockStatArray[Block.getIdFromBlock(this)]);
            spawnAsEntity(par0, par2, new ItemStack(Blocks.tallgrass, 1, par3.getValue(TYPE).getMeta()));
        } else {
            super.harvestBlock(par0, par1, par2, par3, par4);
        }
    }

    @Override
    public int getDamageValue(World par0, BlockPos par1) {
        IBlockState var3 = par0.getBlockState(par1);
        return var3.getBlock().getMetaFromState(var3);
    }

    @Override
    public void getSubBlocks(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        for (int var4 = 1; var4 < 3; var4++) {
            par2.add(new ItemStack(par0, 1, var4));
        }
    }

    @Override
    public boolean canGrow(World par0, BlockPos par1, IBlockState par2, boolean par3) {
        return par2.getValue(TYPE) != BlockTallGrass.EnumType.DEAD_BUSH;
    }

    @Override
    public boolean canUseBonemeal(World par0, Random par1, BlockPos par2, IBlockState par3) {
        return true;
    }

    @Override
    public void grow(World par0, Random par1, BlockPos par2, IBlockState par3) {
        BlockDoublePlant.EnumPlantType var5 = BlockDoublePlant.EnumPlantType.GRASS;
        if (par3.getValue(TYPE) == BlockTallGrass.EnumType.FERN) {
            var5 = BlockDoublePlant.EnumPlantType.FERN;
        }

        if (Blocks.double_plant.canPlaceBlockAt(par0, par2)) {
            Blocks.double_plant.placeAt(par0, par2, var5, 2);
        }
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(TYPE, BlockTallGrass.EnumType.byMetadata(par0));
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(TYPE).getMeta();
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, TYPE);
    }

    @Override
    public Block.EnumOffsetType getOffsetType() {
        return Block.EnumOffsetType.XYZ;
    }

    public enum EnumType implements IStringSerializable {
        DEAD_BUSH(0, "dead_bush"),
        GRASS(1, "tall_grass"),
        FERN(2, "fern");

        private static final BlockTallGrass.EnumType[] META_LOOKUP = new BlockTallGrass.EnumType[values().length];
        private final int meta;
        private final String name;

        EnumType(int par2, String par3) {
            this.meta = par2;
            this.name = par3;
        }

        public int getMeta() {
            return this.meta;
        }

        @Override
        public String toString() {
            return this.name;
        }

        public static BlockTallGrass.EnumType byMetadata(int par0) {
            if (par0 < 0 || par0 >= META_LOOKUP.length) {
                par0 = 0;
            }

            return META_LOOKUP[par0];
        }

        @Override
        public String getName() {
            return this.name;
        }

        static {
            for (BlockTallGrass.EnumType var3 : values()) {
                META_LOOKUP[var3.getMeta()] = var3;
            }
        }
    }
}
