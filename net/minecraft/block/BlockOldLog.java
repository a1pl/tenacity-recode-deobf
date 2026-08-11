package net.minecraft.block;

import com.google.common.base.Predicate;
import java.util.List;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class BlockOldLog extends BlockLog {
    public static final PropertyEnum<BlockPlanks.EnumType> VARIANT = PropertyEnum.create(
        "variant", BlockPlanks.EnumType.class, new Predicate<BlockPlanks.EnumType>() {
            public boolean apply(BlockPlanks.EnumType par0) {
                return par0.getMetadata() < 4;
            }
        }
    );

    public BlockOldLog() {
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(VARIANT, BlockPlanks.EnumType.OAK)
                .withProperty(LOG_AXIS, BlockLog.EnumAxis.Y)
        );
    }

    @Override
    public MapColor getMapColor(IBlockState par0) {
        BlockPlanks.EnumType var2 = par0.getValue(VARIANT);
        switch ((BlockLog.EnumAxis)par0.getValue(LOG_AXIS)) {
            case X:
            case Z:
            case NONE:
            default:
                switch (var2) {
                    case OAK:
                    default:
                        return BlockPlanks.EnumType.SPRUCE.getMapColor();
                    case SPRUCE:
                        return BlockPlanks.EnumType.DARK_OAK.getMapColor();
                    case BIRCH:
                        return MapColor.quartzColor;
                    case JUNGLE:
                        return BlockPlanks.EnumType.SPRUCE.getMapColor();
                }
            case Y:
                return var2.getMapColor();
        }
    }

    @Override
    public void getSubBlocks(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        par2.add(new ItemStack(par0, 1, BlockPlanks.EnumType.OAK.getMetadata()));
        par2.add(new ItemStack(par0, 1, BlockPlanks.EnumType.SPRUCE.getMetadata()));
        par2.add(new ItemStack(par0, 1, BlockPlanks.EnumType.BIRCH.getMetadata()));
        par2.add(new ItemStack(par0, 1, BlockPlanks.EnumType.JUNGLE.getMetadata()));
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        IBlockState var2 = this.getDefaultState()
            .withProperty(VARIANT, BlockPlanks.EnumType.byMetadata((par0 & 3) % 4));
        switch (par0 & 12) {
            case 0:
                var2 = var2.withProperty(LOG_AXIS, BlockLog.EnumAxis.Y);
                break;
            case 4:
                var2 = var2.withProperty(LOG_AXIS, BlockLog.EnumAxis.X);
                break;
            case 8:
                var2 = var2.withProperty(LOG_AXIS, BlockLog.EnumAxis.Z);
                break;
            default:
                var2 = var2.withProperty(LOG_AXIS, BlockLog.EnumAxis.NONE);
        }

        return var2;
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        int var2 = 0;
        var2 |= par0.getValue(VARIANT).getMetadata();
        switch ((BlockLog.EnumAxis)par0.getValue(LOG_AXIS)) {
            case X:
                var2 |= 4;
                break;
            case Z:
                var2 |= 8;
                break;
            case NONE:
                var2 |= 12;
        }

        return var2;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, VARIANT, LOG_AXIS);
    }

    @Override
    protected ItemStack createStackedBlock(IBlockState par0) {
        return new ItemStack(Item.getItemFromBlock(this), 1, par0.getValue(VARIANT).getMetadata());
    }

    @Override
    public int damageDropped(IBlockState par0) {
        return par0.getValue(VARIANT).getMetadata();
    }
}
