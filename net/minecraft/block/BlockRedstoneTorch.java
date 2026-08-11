package net.minecraft.block;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.WeakHashMap;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockRedstoneTorch extends BlockTorch {
    private static final Map<World, List<BlockRedstoneTorch.Toggle>> toggles = new WeakHashMap<>();
    private final boolean isOn;

    private boolean isBurnedOut(World par0, BlockPos par1, boolean par2) {
        if (!toggles.containsKey(par0)) {
            toggles.put(par0, Lists.newArrayList());
        }

        List var4 = toggles.get(par0);
        if (par2) {
            var4.add(new BlockRedstoneTorch.Toggle(new BlockPos(par1), par0.getTotalWorldTime()));
        }

        int var5 = 0;

        for (int var6 = 0; var6 < var4.size(); var6++) {
            BlockRedstoneTorch.Toggle var7 = (BlockRedstoneTorch.Toggle)var4.get(var6);
            if (var7.pos.equals(par1)) {
                if (++var5 >= 8) {
                    return true;
                }
            }
        }

        return false;
    }

    protected BlockRedstoneTorch(boolean par0) {
        this.isOn = par0;
        this.setTickRandomly(true);
        this.setCreativeTab((CreativeTabs)null);
    }

    @Override
    public int tickRate(World par0) {
        return 2;
    }

    @Override
    public void onBlockAdded(World par0, BlockPos par1, IBlockState par2) {
        if (this.isOn) {
            for (EnumFacing var7 : EnumFacing.values()) {
                par0.notifyNeighborsOfStateChange(par1.offset(var7), this);
            }
        }
    }

    @Override
    public void breakBlock(World par0, BlockPos par1, IBlockState par2) {
        if (this.isOn) {
            for (EnumFacing var7 : EnumFacing.values()) {
                par0.notifyNeighborsOfStateChange(par1.offset(var7), this);
            }
        }
    }

    @Override
    public int getWeakPower(IBlockAccess par0, BlockPos par1, IBlockState par2, EnumFacing par3) {
        return this.isOn && par2.getValue(FACING) != par3 ? 15 : 0;
    }

    private boolean shouldBeOff(World par0, BlockPos par1, IBlockState par2) {
        EnumFacing var4 = par2.getValue(FACING).getOpposite();
        return par0.isSidePowered(par1.offset(var4), var4);
    }

    @Override
    public void randomTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        boolean var5 = this.shouldBeOff(par0, par1, par2);
        List var6 = toggles.get(par0);

        while (
            var6 != null
                && !var6.isEmpty()
                && par0.getTotalWorldTime() - ((BlockRedstoneTorch.Toggle)var6.get(0)).time > 60L
        ) {
            var6.remove(0);
        }

        if (var6 != null && var6.isEmpty()) {
            toggles.remove(par0);
        }

        if (this.isOn) {
            if (var5) {
                par0.setBlockState(
                    par1, Blocks.unlit_redstone_torch.getDefaultState().withProperty(FACING, par2.getValue(FACING)), 3
                );
                if (this.isBurnedOut(par0, par1, true)) {
                    par0.playSoundEffect(
                        par1.getX() + 0.5F,
                        par1.getY() + 0.5F,
                        par1.getZ() + 0.5F,
                        "random.fizz",
                        0.5F,
                        2.6F + (par0.rand.nextFloat() - par0.rand.nextFloat()) * 0.8F
                    );

                    for (int var7 = 0; var7 < 5; var7++) {
                        double var8 = par1.getX() + par3.nextDouble() * 0.6 + 0.2;
                        double var10 = par1.getY() + par3.nextDouble() * 0.6 + 0.2;
                        double var12 = par1.getZ() + par3.nextDouble() * 0.6 + 0.2;
                        par0.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, var8, var10, var12, 0.0, 0.0, 0.0);
                    }

                    par0.scheduleUpdate(par1, par0.getBlockState(par1).getBlock(), 160);
                }
            }
        } else if (!var5 && !this.isBurnedOut(par0, par1, false)) {
            par0.setBlockState(
                par1, Blocks.redstone_torch.getDefaultState().withProperty(FACING, par2.getValue(FACING)), 3
            );
        }
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        if (!this.onNeighborChangeInternal(par0, par1, par2) && this.isOn == this.shouldBeOff(par0, par1, par2)) {
            par0.scheduleUpdate(par1, this, this.tickRate(par0));
        }
    }

    @Override
    public int getStrongPower(IBlockAccess par0, BlockPos par1, IBlockState par2, EnumFacing par3) {
        return par3 == EnumFacing.DOWN ? this.getWeakPower(par0, par1, par2, par3) : 0;
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Item.getItemFromBlock(Blocks.redstone_torch);
    }

    @Override
    public boolean canProvidePower() {
        return true;
    }

    @Override
    public void randomDisplayTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (this.isOn) {
            double var5 = par1.getX() + 0.5 + (par3.nextDouble() - 0.5) * 0.2;
            double var7 = par1.getY() + 0.7 + (par3.nextDouble() - 0.5) * 0.2;
            double var9 = par1.getZ() + 0.5 + (par3.nextDouble() - 0.5) * 0.2;
            EnumFacing var11 = par2.getValue(FACING);
            if (var11.getAxis().isHorizontal()) {
                EnumFacing var12 = var11.getOpposite();
                double var13 = 0.27;
                var5 += 0.27 * var12.getFrontOffsetX();
                var7 += 0.22;
                var9 += 0.27 * var12.getFrontOffsetZ();
            }

            par0.spawnParticle(EnumParticleTypes.REDSTONE, var5, var7, var9, 0.0, 0.0, 0.0);
        }
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return Item.getItemFromBlock(Blocks.redstone_torch);
    }

    @Override
    public boolean isAssociatedBlock(Block par0) {
        return par0 == Blocks.unlit_redstone_torch || par0 == Blocks.redstone_torch;
    }

    static class Toggle {
        BlockPos pos;
        long time;

        public Toggle(BlockPos par0, long par1) {
            this.pos = par0;
            this.time = par1;
        }
    }
}
