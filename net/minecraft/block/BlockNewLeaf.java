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
import net.minecraft.world.World;

public class BlockNewLeaf extends BlockLeaves {
    public static final PropertyEnum<BlockPlanks.EnumType> VARIANT = PropertyEnum.create(
        "variant", BlockPlanks.EnumType.class, new Predicate<BlockPlanks.EnumType>() {
            public boolean apply(BlockPlanks.EnumType par0) {
                return par0.getMetadata() >= 4;
            }
        }
    );

    public BlockNewLeaf() {
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(VARIANT, BlockPlanks.EnumType.ACACIA)
                .withProperty(CHECK_DECAY, true)
                .withProperty(DECAYABLE, true)
        );
    }

    @Override
    protected void dropApple(World par0, BlockPos par1, IBlockState par2, int par3) {
        if (par2.getValue(VARIANT) == BlockPlanks.EnumType.DARK_OAK && par0.rand.nextInt(par3) == 0) {
            spawnAsEntity(par0, par1, new ItemStack(Items.apple, 1, 0));
        }
    }

    @Override
    public int damageDropped(IBlockState par0) {
        return par0.getValue(VARIANT).getMetadata();
    }

    @Override
    public int getDamageValue(World par0, BlockPos par1) {
        IBlockState var3 = par0.getBlockState(par1);
        return var3.getBlock().getMetaFromState(var3) & 3;
    }

    @Override
    public void getSubBlocks(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        par2.add(new ItemStack(par0, 1, 0));
        par2.add(new ItemStack(par0, 1, 1));
    }

    @Override
    protected ItemStack createStackedBlock(IBlockState par0) {
        return new ItemStack(Item.getItemFromBlock(this), 1, par0.getValue(VARIANT).getMetadata() - 4);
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
        var2 |= par0.getValue(VARIANT).getMetadata() - 4;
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
        return BlockPlanks.EnumType.byMetadata((par0 & 3) + 4);
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, VARIANT, CHECK_DECAY, DECAYABLE);
    }

    @Override
    public void harvestBlock(World par0, EntityPlayer par1, BlockPos par2, IBlockState par3, TileEntity par4) {
        if (!par0.isRemote
            && par1.getCurrentEquippedItem() != null
            && par1.getCurrentEquippedItem().getItem() == Items.shears) {
            par1.triggerAchievement(StatList.mineBlockStatArray[Block.getIdFromBlock(this)]);
            spawnAsEntity(
                par0, par2, new ItemStack(Item.getItemFromBlock(this), 1, par3.getValue(VARIANT).getMetadata() - 4)
            );
        } else {
            super.harvestBlock(par0, par1, par2, par3, par4);
        }
    }
}
