package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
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
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IStringSerializable;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeColorHelper;

public class BlockDoublePlant extends BlockBush implements IGrowable {
    public static final PropertyEnum<BlockDoublePlant.EnumPlantType> VARIANT = PropertyEnum.create(
        "variant", BlockDoublePlant.EnumPlantType.class
    );
    public static final PropertyEnum<BlockDoublePlant.EnumBlockHalf> HALF = PropertyEnum.create(
        "half", BlockDoublePlant.EnumBlockHalf.class
    );
    public static final PropertyEnum<EnumFacing> FACING = BlockDirectional.FACING;

    public BlockDoublePlant() {
        super(Material.vine);
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(VARIANT, BlockDoublePlant.EnumPlantType.SUNFLOWER)
                .withProperty(HALF, BlockDoublePlant.EnumBlockHalf.LOWER)
                .withProperty(FACING, EnumFacing.NORTH)
        );
        this.setHardness(0.0F);
        this.setStepSound(soundTypeGrass);
        this.setUnlocalizedName("doublePlant");
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
    }

    public BlockDoublePlant.EnumPlantType getVariant(IBlockAccess par0, BlockPos par1) {
        IBlockState var3 = par0.getBlockState(par1);
        if (var3.getBlock() == this) {
            var3 = this.getActualState(var3, par0, par1);
            return var3.getValue(VARIANT);
        } else {
            return BlockDoublePlant.EnumPlantType.FERN;
        }
    }

    @Override
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        return super.canPlaceBlockAt(par0, par1) && par0.isAirBlock(par1.up());
    }

    @Override
    public boolean isReplaceable(World par0, BlockPos par1) {
        IBlockState var3 = par0.getBlockState(par1);
        if (var3.getBlock() != this) {
            return true;
        }

        BlockDoublePlant.EnumPlantType var4 = this.getActualState(var3, par0, par1).getValue(VARIANT);
        return var4 == BlockDoublePlant.EnumPlantType.FERN || var4 == BlockDoublePlant.EnumPlantType.GRASS;
    }

    @Override
    protected void checkAndDropBlock(World par0, BlockPos par1, IBlockState par2) {
        if (!this.canBlockStay(par0, par1, par2)) {
            boolean var4 = par2.getValue(HALF) == BlockDoublePlant.EnumBlockHalf.UPPER;
            BlockPos var5 = var4 ? par1 : par1.up();
            BlockPos var6 = var4 ? par1.down() : par1;
            Block var7 = var4 ? this : par0.getBlockState(var5).getBlock();
            Block var8 = var4 ? par0.getBlockState(var6).getBlock() : this;
            if (var7 == this) {
                par0.setBlockState(var5, Blocks.air.getDefaultState(), 2);
            }

            if (var8 == this) {
                par0.setBlockState(var6, Blocks.air.getDefaultState(), 3);
                if (!var4) {
                    this.dropBlockAsItem(par0, var6, par2, 0);
                }
            }
        }
    }

    @Override
    public boolean canBlockStay(World par0, BlockPos par1, IBlockState par2) {
        if (par2.getValue(HALF) == BlockDoublePlant.EnumBlockHalf.UPPER) {
            return par0.getBlockState(par1.down()).getBlock() == this;
        }

        IBlockState var4 = par0.getBlockState(par1.up());
        return var4.getBlock() == this && super.canBlockStay(par0, par1, var4);
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        if (par0.getValue(HALF) == BlockDoublePlant.EnumBlockHalf.UPPER) {
            return null;
        }

        BlockDoublePlant.EnumPlantType var4 = par0.getValue(VARIANT);
        return var4 == BlockDoublePlant.EnumPlantType.FERN
            ? null
            : (
                var4 == BlockDoublePlant.EnumPlantType.GRASS
                    ? (par1.nextInt(8) == 0 ? Items.wheat_seeds : null)
                    : Item.getItemFromBlock(this)
            );
    }

    @Override
    public int damageDropped(IBlockState par0) {
        return par0.getValue(HALF) != BlockDoublePlant.EnumBlockHalf.UPPER
                && par0.getValue(VARIANT) != BlockDoublePlant.EnumPlantType.GRASS
            ? par0.getValue(VARIANT).getMeta()
            : 0;
    }

    @Override
    public int colorMultiplier(IBlockAccess par0, BlockPos par1, int par2) {
        BlockDoublePlant.EnumPlantType var4 = this.getVariant(par0, par1);
        return var4 != BlockDoublePlant.EnumPlantType.GRASS && var4 != BlockDoublePlant.EnumPlantType.FERN
            ? 16777215
            : BiomeColorHelper.getGrassColorAtPos(par0, par1);
    }

    public void placeAt(World par0, BlockPos par1, BlockDoublePlant.EnumPlantType par2, int par3) {
        par0.setBlockState(
            par1,
            this.getDefaultState().withProperty(HALF, BlockDoublePlant.EnumBlockHalf.LOWER).withProperty(VARIANT, par2),
            par3
        );
        par0.setBlockState(
            par1.up(), this.getDefaultState().withProperty(HALF, BlockDoublePlant.EnumBlockHalf.UPPER), par3
        );
    }

    @Override
    public void onBlockPlacedBy(World par0, BlockPos par1, IBlockState par2, EntityLivingBase par3, ItemStack par4) {
        par0.setBlockState(
            par1.up(), this.getDefaultState().withProperty(HALF, BlockDoublePlant.EnumBlockHalf.UPPER), 2
        );
    }

    @Override
    public void harvestBlock(World par0, EntityPlayer par1, BlockPos par2, IBlockState par3, TileEntity par4) {
        if (par0.isRemote
            || par1.getCurrentEquippedItem() == null
            || par1.getCurrentEquippedItem().getItem() != Items.shears
            || par3.getValue(HALF) != BlockDoublePlant.EnumBlockHalf.LOWER
            || !this.onHarvest(par0, par2, par3, par1)) {
            super.harvestBlock(par0, par1, par2, par3, par4);
        }
    }

    @Override
    public void onBlockHarvested(World par0, BlockPos par1, IBlockState par2, EntityPlayer par3) {
        if (par2.getValue(HALF) == BlockDoublePlant.EnumBlockHalf.UPPER) {
            if (par0.getBlockState(par1.down()).getBlock() == this) {
                if (!par3.capabilities.isCreativeMode) {
                    IBlockState var5 = par0.getBlockState(par1.down());
                    BlockDoublePlant.EnumPlantType var6 = var5.getValue(VARIANT);
                    if (var6 != BlockDoublePlant.EnumPlantType.FERN && var6 != BlockDoublePlant.EnumPlantType.GRASS) {
                        par0.destroyBlock(par1.down(), true);
                    } else if (!par0.isRemote) {
                        if (par3.getCurrentEquippedItem() != null
                            && par3.getCurrentEquippedItem().getItem() == Items.shears) {
                            this.onHarvest(par0, par1, var5, par3);
                            par0.setBlockToAir(par1.down());
                        } else {
                            par0.destroyBlock(par1.down(), true);
                        }
                    } else {
                        par0.setBlockToAir(par1.down());
                    }
                } else {
                    par0.setBlockToAir(par1.down());
                }
            }
        } else if (par3.capabilities.isCreativeMode && par0.getBlockState(par1.up()).getBlock() == this) {
            par0.setBlockState(par1.up(), Blocks.air.getDefaultState(), 2);
        }

        super.onBlockHarvested(par0, par1, par2, par3);
    }

    private boolean onHarvest(World par0, BlockPos par1, IBlockState par2, EntityPlayer par3) {
        BlockDoublePlant.EnumPlantType var5 = par2.getValue(VARIANT);
        if (var5 != BlockDoublePlant.EnumPlantType.FERN && var5 != BlockDoublePlant.EnumPlantType.GRASS) {
            return false;
        }

        par3.triggerAchievement(StatList.mineBlockStatArray[Block.getIdFromBlock(this)]);
        int var6 = (var5 == BlockDoublePlant.EnumPlantType.GRASS
                ? BlockTallGrass.EnumType.GRASS
                : BlockTallGrass.EnumType.FERN)
            .getMeta();
        spawnAsEntity(par0, par1, new ItemStack(Blocks.tallgrass, 2, var6));
        return true;
    }

    @Override
    public void getSubBlocks(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        for (BlockDoublePlant.EnumPlantType var7 : BlockDoublePlant.EnumPlantType.values()) {
            par2.add(new ItemStack(par0, 1, var7.getMeta()));
        }
    }

    @Override
    public int getDamageValue(World par0, BlockPos par1) {
        return this.getVariant(par0, par1).getMeta();
    }

    @Override
    public boolean canGrow(World par0, BlockPos par1, IBlockState par2, boolean par3) {
        BlockDoublePlant.EnumPlantType var5 = this.getVariant(par0, par1);
        return var5 != BlockDoublePlant.EnumPlantType.GRASS && var5 != BlockDoublePlant.EnumPlantType.FERN;
    }

    @Override
    public boolean canUseBonemeal(World par0, Random par1, BlockPos par2, IBlockState par3) {
        return true;
    }

    @Override
    public void grow(World par0, Random par1, BlockPos par2, IBlockState par3) {
        spawnAsEntity(par0, par2, new ItemStack(this, 1, this.getVariant(par0, par2).getMeta()));
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return (par0 & 8) > 0
            ? this.getDefaultState().withProperty(HALF, BlockDoublePlant.EnumBlockHalf.UPPER)
            : this.getDefaultState()
                .withProperty(HALF, BlockDoublePlant.EnumBlockHalf.LOWER)
                .withProperty(VARIANT, BlockDoublePlant.EnumPlantType.byMetadata(par0 & 7));
    }

    @Override
    public IBlockState getActualState(IBlockState par0, IBlockAccess par1, BlockPos par2) {
        if (par0.getValue(HALF) == BlockDoublePlant.EnumBlockHalf.UPPER) {
            IBlockState var4 = par1.getBlockState(par2.down());
            if (var4.getBlock() == this) {
                par0 = par0.withProperty(VARIANT, var4.getValue(VARIANT));
            }
        }

        return par0;
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(HALF) == BlockDoublePlant.EnumBlockHalf.UPPER
            ? 8 | par0.getValue(FACING).getHorizontalIndex()
            : par0.getValue(VARIANT).getMeta();
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, HALF, VARIANT, FACING);
    }

    @Override
    public Block.EnumOffsetType getOffsetType() {
        return Block.EnumOffsetType.XZ;
    }

    public enum EnumBlockHalf implements IStringSerializable {
        UPPER,
        LOWER;

        @Override
        public String toString() {
            return this.getName();
        }

        @Override
        public String getName() {
            return this == UPPER ? "upper" : "lower";
        }
    }

    public enum EnumPlantType implements IStringSerializable {
        SUNFLOWER(0, "sunflower"),
        SYRINGA(1, "syringa"),
        GRASS(2, "double_grass", "grass"),
        FERN(3, "double_fern", "fern"),
        ROSE(4, "double_rose", "rose"),
        PAEONIA(5, "paeonia");

        private static final BlockDoublePlant.EnumPlantType[] META_LOOKUP = new BlockDoublePlant.EnumPlantType[values().length];
        private final int meta;
        private final String name;
        private final String unlocalizedName;

        EnumPlantType(int par2, String par3) {
            this(par2, par3, par3);
        }

        EnumPlantType(int par2, String par3, String par4) {
            this.meta = par2;
            this.name = par3;
            this.unlocalizedName = par4;
        }

        public int getMeta() {
            return this.meta;
        }

        @Override
        public String toString() {
            return this.name;
        }

        public static BlockDoublePlant.EnumPlantType byMetadata(int par0) {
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

        static {
            for (BlockDoublePlant.EnumPlantType var3 : values()) {
                META_LOOKUP[var3.getMeta()] = var3;
            }
        }
    }
}
