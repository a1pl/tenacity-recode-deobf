package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.monster.EntitySilverfish;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IStringSerializable;
import net.minecraft.world.World;

public class BlockSilverfish extends Block {
    public static final PropertyEnum<BlockSilverfish.EnumType> VARIANT = PropertyEnum.create(
        "variant", BlockSilverfish.EnumType.class
    );

    public BlockSilverfish() {
        super(Material.clay);
        this.setDefaultState(this.blockState.getBaseState().withProperty(VARIANT, BlockSilverfish.EnumType.STONE));
        this.setHardness(0.0F);
        this.setCreativeTab(CreativeTabs.tabDecorations);
    }

    @Override
    public int quantityDropped(Random par0) {
        return 0;
    }

    public static boolean canContainSilverfish(IBlockState par0) {
        Block var1 = par0.getBlock();
        return par0 == Blocks.stone.getDefaultState().withProperty(BlockStone.VARIANT, BlockStone.EnumType.STONE)
            || var1 == Blocks.cobblestone
            || var1 == Blocks.stonebrick;
    }

    @Override
    protected ItemStack createStackedBlock(IBlockState par0) {
        switch ((BlockSilverfish.EnumType)par0.getValue(VARIANT)) {
            case COBBLESTONE:
                return new ItemStack(Blocks.cobblestone);
            case STONEBRICK:
                return new ItemStack(Blocks.stonebrick);
            case MOSSY_STONEBRICK:
                return new ItemStack(Blocks.stonebrick, 1, BlockStoneBrick.EnumType.MOSSY.getMetadata());
            case CRACKED_STONEBRICK:
                return new ItemStack(Blocks.stonebrick, 1, BlockStoneBrick.EnumType.CRACKED.getMetadata());
            case CHISELED_STONEBRICK:
                return new ItemStack(Blocks.stonebrick, 1, BlockStoneBrick.EnumType.CHISELED.getMetadata());
            default:
                return new ItemStack(Blocks.stone);
        }
    }

    @Override
    public void dropBlockAsItemWithChance(World par0, BlockPos par1, IBlockState par2, float par3, int par4) {
        if (!par0.isRemote && par0.getGameRules().getBoolean("doTileDrops")) {
            EntitySilverfish var6 = new EntitySilverfish(par0);
            var6.setLocationAndAngles(par1.getX() + 0.5, par1.getY(), par1.getZ() + 0.5, 0.0F, 0.0F);
            par0.spawnEntityInWorld(var6);
            var6.spawnExplosionParticle();
        }
    }

    @Override
    public int getDamageValue(World par0, BlockPos par1) {
        IBlockState var3 = par0.getBlockState(par1);
        return var3.getBlock().getMetaFromState(var3);
    }

    @Override
    public void getSubBlocks(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        for (BlockSilverfish.EnumType var7 : BlockSilverfish.EnumType.values()) {
            par2.add(new ItemStack(par0, 1, var7.getMetadata()));
        }
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(VARIANT, BlockSilverfish.EnumType.byMetadata(par0));
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(VARIANT).getMetadata();
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, VARIANT);
    }

    public enum EnumType implements IStringSerializable {
        STONE(0, "stone") {
            @Override
            public IBlockState getModelBlock() {
                return Blocks.stone.getDefaultState().withProperty(BlockStone.VARIANT, BlockStone.EnumType.STONE);
            }
        },
        COBBLESTONE(1, "cobblestone", "cobble") {
            @Override
            public IBlockState getModelBlock() {
                return Blocks.cobblestone.getDefaultState();
            }
        },
        STONEBRICK(2, "stone_brick", "brick") {
            @Override
            public IBlockState getModelBlock() {
                return Blocks.stonebrick
                    .getDefaultState()
                    .withProperty(BlockStoneBrick.VARIANT, BlockStoneBrick.EnumType.DEFAULT);
            }
        },
        MOSSY_STONEBRICK(3, "mossy_brick", "mossybrick") {
            @Override
            public IBlockState getModelBlock() {
                return Blocks.stonebrick
                    .getDefaultState()
                    .withProperty(BlockStoneBrick.VARIANT, BlockStoneBrick.EnumType.MOSSY);
            }
        },
        CRACKED_STONEBRICK(4, "cracked_brick", "crackedbrick") {
            @Override
            public IBlockState getModelBlock() {
                return Blocks.stonebrick
                    .getDefaultState()
                    .withProperty(BlockStoneBrick.VARIANT, BlockStoneBrick.EnumType.CRACKED);
            }
        },
        CHISELED_STONEBRICK(5, "chiseled_brick", "chiseledbrick") {
            @Override
            public IBlockState getModelBlock() {
                return Blocks.stonebrick
                    .getDefaultState()
                    .withProperty(BlockStoneBrick.VARIANT, BlockStoneBrick.EnumType.CHISELED);
            }
        };

        private static final BlockSilverfish.EnumType[] META_LOOKUP = new BlockSilverfish.EnumType[values().length];
        private final int meta;
        private final String name;
        private final String unlocalizedName;

        EnumType(int par2, String par3) {
            this(par2, par3, par3);
        }

        EnumType(int par2, String par3, String par4) {
            this.meta = par2;
            this.name = par3;
            this.unlocalizedName = par4;
        }

        public int getMetadata() {
            return this.meta;
        }

        @Override
        public String toString() {
            return this.name;
        }

        public static BlockSilverfish.EnumType byMetadata(int par0) {
            if (par0 < 0 || par0 >= META_LOOKUP.length) {
                par0 = 0;
            }

            return META_LOOKUP[par0];
        }

        @Override
        public String getName() {
            return this.name;
        }

        public String getUnlocalizedName() {
            return this.unlocalizedName;
        }

        public abstract IBlockState getModelBlock();

        public static BlockSilverfish.EnumType forModelBlock(IBlockState par0) {
            for (BlockSilverfish.EnumType var4 : values()) {
                if (par0 == var4.getModelBlock()) {
                    return var4;
                }
            }

            return STONE;
        }

        static {
            for (BlockSilverfish.EnumType var3 : values()) {
                META_LOOKUP[var3.getMetadata()] = var3;
            }
        }
    }
}
