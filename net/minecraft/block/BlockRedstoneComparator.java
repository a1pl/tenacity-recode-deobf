package net.minecraft.block;

import com.google.common.base.Predicate;
import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityComparator;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.StatCollector;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockRedstoneComparator extends BlockRedstoneDiode implements ITileEntityProvider {
    public static final PropertyBool POWERED = PropertyBool.create("powered");
    public static final PropertyEnum<BlockRedstoneComparator.Mode> MODE = PropertyEnum.create(
        "mode", BlockRedstoneComparator.Mode.class
    );

    public BlockRedstoneComparator(boolean par0) {
        super(par0);
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(FACING, EnumFacing.NORTH)
                .withProperty(POWERED, false)
                .withProperty(MODE, BlockRedstoneComparator.Mode.COMPARE)
        );
        this.isBlockContainer = true;
    }

    @Override
    public String getLocalizedName() {
        return StatCollector.translateToLocal("item.comparator.name");
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Items.comparator;
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return Items.comparator;
    }

    @Override
    protected int getDelay(IBlockState par0) {
        return 2;
    }

    @Override
    protected IBlockState getPoweredState(IBlockState par0) {
        Boolean var2 = par0.getValue(POWERED);
        BlockRedstoneComparator.Mode var3 = par0.getValue(MODE);
        EnumFacing var4 = par0.getValue(FACING);
        return Blocks.powered_comparator
            .getDefaultState()
            .withProperty(FACING, var4)
            .withProperty(POWERED, var2)
            .withProperty(MODE, var3);
    }

    @Override
    protected IBlockState getUnpoweredState(IBlockState par0) {
        Boolean var2 = par0.getValue(POWERED);
        BlockRedstoneComparator.Mode var3 = par0.getValue(MODE);
        EnumFacing var4 = par0.getValue(FACING);
        return Blocks.unpowered_comparator
            .getDefaultState()
            .withProperty(FACING, var4)
            .withProperty(POWERED, var2)
            .withProperty(MODE, var3);
    }

    @Override
    protected boolean isPowered(IBlockState par0) {
        return this.isRepeaterPowered || par0.getValue(POWERED);
    }

    @Override
    protected int getActiveSignal(IBlockAccess par0, BlockPos par1, IBlockState par2) {
        TileEntity var4 = par0.getTileEntity(par1);
        return var4 instanceof TileEntityComparator ? ((TileEntityComparator)var4).getOutputSignal() : 0;
    }

    private int calculateOutput(World par0, BlockPos par1, IBlockState par2) {
        return par2.getValue(MODE) == BlockRedstoneComparator.Mode.SUBTRACT
            ? Math.max(this.calculateInputStrength(par0, par1, par2) - this.getPowerOnSides(par0, par1, par2), 0)
            : this.calculateInputStrength(par0, par1, par2);
    }

    @Override
    protected boolean shouldBePowered(World par0, BlockPos par1, IBlockState par2) {
        int var4 = this.calculateInputStrength(par0, par1, par2);
        if (var4 >= 15) {
            return true;
        }

        if (var4 == 0) {
            return false;
        }

        int var5 = this.getPowerOnSides(par0, par1, par2);
        return var5 == 0 ? true : var4 >= var5;
    }

    @Override
    protected int calculateInputStrength(World par0, BlockPos par1, IBlockState par2) {
        int var4 = super.calculateInputStrength(par0, par1, par2);
        EnumFacing var5 = par2.getValue(FACING);
        BlockPos var6 = par1.offset(var5);
        Block var7 = par0.getBlockState(var6).getBlock();
        if (var7.hasComparatorInputOverride()) {
            var4 = var7.getComparatorInputOverride(par0, var6);
        } else if (var4 < 15 && var7.isNormalCube()) {
            var6 = var6.offset(var5);
            var7 = par0.getBlockState(var6).getBlock();
            if (var7.hasComparatorInputOverride()) {
                var4 = var7.getComparatorInputOverride(par0, var6);
            } else if (var7.getMaterial() == Material.air) {
                EntityItemFrame var8 = this.findItemFrame(par0, var5, var6);
                if (var8 != null) {
                    var4 = var8.func_174866_q();
                }
            }
        }

        return var4;
    }

    private EntityItemFrame findItemFrame(World par0, EnumFacing par1, BlockPos par2) {
        List var4 = par0.getEntitiesWithinAABB(
            EntityItemFrame.class,
            new AxisAlignedBB(par2.getX(), par2.getY(), par2.getZ(), par2.getX() + 1, par2.getY() + 1, par2.getZ() + 1),
            new Predicate<Entity>() {
                public boolean apply(Entity par0) {
                    return par0 != null && par0.getHorizontalFacing() == par1;
                }
            }
        );
        return var4.size() == 1 ? (EntityItemFrame)var4.get(0) : null;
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
        if (!par3.capabilities.allowEdit) {
            return false;
        }

        par2 = par2.cycleProperty(MODE);
        par0.playSoundEffect(
            par1.getX() + 0.5,
            par1.getY() + 0.5,
            par1.getZ() + 0.5,
            "random.click",
            0.3F,
            par2.getValue(MODE) == BlockRedstoneComparator.Mode.SUBTRACT ? 0.55F : 0.5F
        );
        par0.setBlockState(par1, par2, 2);
        this.onStateChange(par0, par1, par2);
        return true;
    }

    @Override
    protected void updateState(World par0, BlockPos par1, IBlockState par2) {
        if (!par0.isBlockTickPending(par1, this)) {
            int var4 = this.calculateOutput(par0, par1, par2);
            TileEntity var5 = par0.getTileEntity(par1);
            int var6 = var5 instanceof TileEntityComparator ? ((TileEntityComparator)var5).getOutputSignal() : 0;
            if (var4 != var6 || this.isPowered(par2) != this.shouldBePowered(par0, par1, par2)) {
                if (this.isFacingTowardsRepeater(par0, par1, par2)) {
                    par0.updateBlockTick(par1, this, 2, -1);
                } else {
                    par0.updateBlockTick(par1, this, 2, 0);
                }
            }
        }
    }

    private void onStateChange(World par0, BlockPos par1, IBlockState par2) {
        int var4 = this.calculateOutput(par0, par1, par2);
        TileEntity var5 = par0.getTileEntity(par1);
        int var6 = 0;
        if (var5 instanceof TileEntityComparator) {
            TileEntityComparator var7 = (TileEntityComparator)var5;
            var6 = var7.getOutputSignal();
            var7.setOutputSignal(var4);
        }

        if (var6 != var4 || par2.getValue(MODE) == BlockRedstoneComparator.Mode.COMPARE) {
            boolean var9 = this.shouldBePowered(par0, par1, par2);
            boolean var8 = this.isPowered(par2);
            if (var8 && !var9) {
                par0.setBlockState(par1, par2.withProperty(POWERED, false), 2);
            } else if (!var8 && var9) {
                par0.setBlockState(par1, par2.withProperty(POWERED, true), 2);
            }

            this.notifyNeighbors(par0, par1, par2);
        }
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (this.isRepeaterPowered) {
            par0.setBlockState(par1, this.getUnpoweredState(par2).withProperty(POWERED, true), 4);
        }

        this.onStateChange(par0, par1, par2);
    }

    @Override
    public void onBlockAdded(World par0, BlockPos par1, IBlockState par2) {
        super.onBlockAdded(par0, par1, par2);
        par0.setTileEntity(par1, this.createNewTileEntity(par0, 0));
    }

    @Override
    public void breakBlock(World par0, BlockPos par1, IBlockState par2) {
        super.breakBlock(par0, par1, par2);
        par0.removeTileEntity(par1);
        this.notifyNeighbors(par0, par1, par2);
    }

    @Override
    public boolean onBlockEventReceived(World par0, BlockPos par1, IBlockState par2, int par3, int par4) {
        super.onBlockEventReceived(par0, par1, par2, par3, par4);
        TileEntity var6 = par0.getTileEntity(par1);
        return var6 == null ? false : var6.receiveClientEvent(par3, par4);
    }

    @Override
    public TileEntity createNewTileEntity(World par0, int par1) {
        return new TileEntityComparator();
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState()
            .withProperty(FACING, EnumFacing.getHorizontal(par0))
            .withProperty(POWERED, (par0 & 8) > 0)
            .withProperty(
                MODE, (par0 & 4) > 0 ? BlockRedstoneComparator.Mode.SUBTRACT : BlockRedstoneComparator.Mode.COMPARE
            );
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        int var2 = 0;
        var2 |= par0.getValue(FACING).getHorizontalIndex();
        if (par0.getValue(POWERED)) {
            var2 |= 8;
        }

        if (par0.getValue(MODE) == BlockRedstoneComparator.Mode.SUBTRACT) {
            var2 |= 4;
        }

        return var2;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, FACING, MODE, POWERED);
    }

    @Override
    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        return this.getDefaultState()
            .withProperty(FACING, par7.getHorizontalFacing().getOpposite())
            .withProperty(POWERED, false)
            .withProperty(MODE, BlockRedstoneComparator.Mode.COMPARE);
    }

    public enum Mode implements IStringSerializable {
        COMPARE("compare"),
        SUBTRACT("subtract");

        private final String name;

        Mode(String par2) {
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
