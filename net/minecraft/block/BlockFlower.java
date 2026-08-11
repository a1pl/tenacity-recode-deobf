package net.minecraft.block;

import com.google.common.base.Predicate;
import com.google.common.collect.Collections2;
import com.google.common.collect.Lists;
import java.util.Collection;
import java.util.List;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IStringSerializable;

public abstract class BlockFlower extends BlockBush {
    protected PropertyEnum<BlockFlower.EnumFlowerType> type;

    protected BlockFlower() {
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(
                    this.getTypeProperty(),
                    this.getBlockType() == BlockFlower.EnumFlowerColor.RED
                        ? BlockFlower.EnumFlowerType.POPPY
                        : BlockFlower.EnumFlowerType.DANDELION
                )
        );
    }

    @Override
    public int damageDropped(IBlockState par0) {
        return par0.getValue(this.getTypeProperty()).getMeta();
    }

    @Override
    public void getSubBlocks(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        for (BlockFlower.EnumFlowerType var7 : BlockFlower.EnumFlowerType.getTypes(this.getBlockType())) {
            par2.add(new ItemStack(par0, 1, var7.getMeta()));
        }
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState()
            .withProperty(this.getTypeProperty(), BlockFlower.EnumFlowerType.getType(this.getBlockType(), par0));
    }

    public abstract BlockFlower.EnumFlowerColor getBlockType();

    public IProperty<BlockFlower.EnumFlowerType> getTypeProperty() {
        if (this.type == null) {
            this.type = PropertyEnum.create(
                "type", BlockFlower.EnumFlowerType.class, new Predicate<BlockFlower.EnumFlowerType>() {
                    public boolean apply(BlockFlower.EnumFlowerType par0) {
                        return par0.getBlockType() == BlockFlower.this.getBlockType();
                    }
                }
            );
        }

        return this.type;
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(this.getTypeProperty()).getMeta();
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, this.getTypeProperty());
    }

    @Override
    public Block.EnumOffsetType getOffsetType() {
        return Block.EnumOffsetType.XZ;
    }

    public enum EnumFlowerColor {
        YELLOW,
        RED;

        public BlockFlower getBlock() {
            return this == YELLOW ? Blocks.yellow_flower : Blocks.red_flower;
        }
    }

    public enum EnumFlowerType implements IStringSerializable {
        DANDELION(BlockFlower.EnumFlowerColor.YELLOW, 0, "dandelion"),
        POPPY(BlockFlower.EnumFlowerColor.RED, 0, "poppy"),
        BLUE_ORCHID(BlockFlower.EnumFlowerColor.RED, 1, "blue_orchid", "blueOrchid"),
        ALLIUM(BlockFlower.EnumFlowerColor.RED, 2, "allium"),
        HOUSTONIA(BlockFlower.EnumFlowerColor.RED, 3, "houstonia"),
        RED_TULIP(BlockFlower.EnumFlowerColor.RED, 4, "red_tulip", "tulipRed"),
        ORANGE_TULIP(BlockFlower.EnumFlowerColor.RED, 5, "orange_tulip", "tulipOrange"),
        WHITE_TULIP(BlockFlower.EnumFlowerColor.RED, 6, "white_tulip", "tulipWhite"),
        PINK_TULIP(BlockFlower.EnumFlowerColor.RED, 7, "pink_tulip", "tulipPink"),
        OXEYE_DAISY(BlockFlower.EnumFlowerColor.RED, 8, "oxeye_daisy", "oxeyeDaisy");

        private static final BlockFlower.EnumFlowerType[][] TYPES_FOR_BLOCK = new BlockFlower.EnumFlowerType[BlockFlower.EnumFlowerColor.values().length][];
        private final BlockFlower.EnumFlowerColor blockType;
        private final int meta;
        private final String name;
        private final String unlocalizedName;

        EnumFlowerType(BlockFlower.EnumFlowerColor par2, int par3, String par4) {
            this(par2, par3, par4, par4);
        }

        EnumFlowerType(BlockFlower.EnumFlowerColor par2, int par3, String par4, String par5) {
            this.blockType = par2;
            this.meta = par3;
            this.name = par4;
            this.unlocalizedName = par5;
        }

        public BlockFlower.EnumFlowerColor getBlockType() {
            return this.blockType;
        }

        public int getMeta() {
            return this.meta;
        }

        public static BlockFlower.EnumFlowerType getType(BlockFlower.EnumFlowerColor par0, int par1) {
            BlockFlower.EnumFlowerType[] var2 = TYPES_FOR_BLOCK[par0.ordinal()];
            if (par1 < 0 || par1 >= var2.length) {
                par1 = 0;
            }

            return var2[par1];
        }

        public static BlockFlower.EnumFlowerType[] getTypes(BlockFlower.EnumFlowerColor par0) {
            return TYPES_FOR_BLOCK[par0.ordinal()];
        }

        @Override
        public String toString() {
            return this.name;
        }

        @Override
        public String getName() {
            return this.name;
        }

        public String getUnlocalizedName() {
            return this.unlocalizedName;
        }

        static {
            for (final BlockFlower.EnumFlowerColor var3 : BlockFlower.EnumFlowerColor.values()) {
                Collection var4 = Collections2.filter(
                    Lists.newArrayList(values()), new Predicate<BlockFlower.EnumFlowerType>() {
                        public boolean apply(BlockFlower.EnumFlowerType par0) {
                            return par0.getBlockType() == var3;
                        }
                    }
                );
                TYPES_FOR_BLOCK[var3.ordinal()] = var4.toArray(new BlockFlower.EnumFlowerType[var4.size()]);
            }
        }
    }
}
