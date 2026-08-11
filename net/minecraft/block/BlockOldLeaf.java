package net.minecraft.block;

import com.google.common.base.Predicate;
import java.util.List;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.ColorizerFoliage;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockOldLeaf extends BlockLeaves {
    public static final PropertyEnum<BlockPlanks.EnumType> VARIANT = PropertyEnum.create(
        "variant", BlockPlanks.EnumType.class, new Predicate<BlockPlanks.EnumType>() {
            public boolean apply(BlockPlanks.EnumType par0) {
                return par0.getMetadata() < 4;
            }
        }
    );

    public BlockOldLeaf() {
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(VARIANT, BlockPlanks.EnumType.OAK)
                .withProperty(CHECK_DECAY, true)
                .withProperty(DECAYABLE, true)
        );
    }

    @Override
    public int getRenderColor(IBlockState par0) {
        if (par0.getBlock() != this) {
            return super.getRenderColor(par0);
        }

        BlockPlanks.EnumType var2 = par0.getValue(VARIANT);
        return var2 == BlockPlanks.EnumType.SPRUCE
            ? ColorizerFoliage.getFoliageColorPine()
            : (
                var2 == BlockPlanks.EnumType.BIRCH
                    ? ColorizerFoliage.getFoliageColorBirch()
                    : super.getRenderColor(par0)
            );
    }

    @Override
    public int colorMultiplier(IBlockAccess par0, BlockPos par1, int par2) {
        IBlockState var4 = par0.getBlockState(par1);
        if (var4.getBlock() == this) {
            BlockPlanks.EnumType var5 = var4.getValue(VARIANT);
            if (var5 == BlockPlanks.EnumType.SPRUCE) {
                return ColorizerFoliage.getFoliageColorPine();
            }

            if (var5 == BlockPlanks.EnumType.BIRCH) {
                return ColorizerFoliage.getFoliageColorBirch();
            }
        }

        return super.colorMultiplier(par0, par1, par2);
    }

    @Override
    protected void dropApple(World par0, BlockPos par1, IBlockState par2, int par3) {
        if (par2.getValue(VARIANT) == BlockPlanks.EnumType.OAK && par0.rand.nextInt(par3) == 0) {
            spawnAsEntity(par0, par1, new ItemStack(Items.apple, 1, 0));
        }
    }

    @Override
    protected int getSaplingDropChance(IBlockState par0) {
        return par0.getValue(VARIANT) == BlockPlanks.EnumType.JUNGLE ? 40 : super.getSaplingDropChance(par0);
    }

    @Override
    public void getSubBlocks(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        par2.add(new ItemStack(par0, 1, BlockPlanks.EnumType.OAK.getMetadata()));
        par2.add(new ItemStack(par0, 1, BlockPlanks.EnumType.SPRUCE.getMetadata()));
        par2.add(new ItemStack(par0, 1, BlockPlanks.EnumType.BIRCH.getMetadata()));
        par2.add(new ItemStack(par0, 1, BlockPlanks.EnumType.JUNGLE.getMetadata()));
    }

    @Override
    protected ItemStack createStackedBlock(IBlockState par0) {
        return new ItemStack(Item.getItemFromBlock(this), 1, par0.getValue(VARIANT).getMetadata());
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState()
            .withProperty(VARIANT, this.getWoodType(par0))
            .withProperty(DECAYABLE, (par0 & 4) == 0)
            .withProperty(CHECK_DECAY, (par0 & 8) > 0);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        int var2 = 0;
        var2 |= par0.getValue(VARIANT).getMetadata();
        if (!par0.getValue(DECAYABLE)) {
            var2 |= 4;
        }

        if (par0.getValue(CHECK_DECAY)) {
            var2 |= 8;
        }

        return var2;
    }

    @Override
    public BlockPlanks.EnumType getWoodType(int par0) {
        return BlockPlanks.EnumType.byMetadata((par0 & 3) % 4);
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, VARIANT, CHECK_DECAY, DECAYABLE);
    }

    @Override
    public int damageDropped(IBlockState par0) {
        return par0.getValue(VARIANT).getMetadata();
    }

    @Override
    public void harvestBlock(World par0, EntityPlayer par1, BlockPos par2, IBlockState par3, TileEntity par4) {
        if (!par0.isRemote
            && par1.getCurrentEquippedItem() != null
            && par1.getCurrentEquippedItem().getItem() == Items.shears) {
            par1.triggerAchievement(StatList.mineBlockStatArray[Block.getIdFromBlock(this)]);
            spawnAsEntity(
                par0, par2, new ItemStack(Item.getItemFromBlock(this), 1, par3.getValue(VARIANT).getMetadata())
            );
        } else {
            super.harvestBlock(par0, par1, par2, par3, par4);
        }
    }
}
