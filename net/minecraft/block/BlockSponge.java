package net.minecraft.block;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.StatCollector;
import net.minecraft.util.Tuple;
import net.minecraft.world.World;

public class BlockSponge extends Block {
    public static final PropertyBool WET = PropertyBool.create("wet");

    protected BlockSponge() {
        super(Material.sponge);
        this.setDefaultState(this.blockState.getBaseState().withProperty(WET, false));
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    @Override
    public String getLocalizedName() {
        return StatCollector.translateToLocal(this.getUnlocalizedName() + ".dry.name");
    }

    @Override
    public int damageDropped(IBlockState par0) {
        return par0.getValue(WET) ? 1 : 0;
    }

    @Override
    public void onBlockAdded(World par0, BlockPos par1, IBlockState par2) {
        this.tryAbsorb(par0, par1, par2);
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        this.tryAbsorb(par0, par1, par2);
        super.onNeighborBlockChange(par0, par1, par2, par3);
    }

    protected void tryAbsorb(World par0, BlockPos par1, IBlockState par2) {
        if (!par2.getValue(WET) && this.absorb(par0, par1)) {
            par0.setBlockState(par1, par2.withProperty(WET, true), 2);
            par0.playAuxSFX(2001, par1, Block.getIdFromBlock(Blocks.water));
        }
    }

    private boolean absorb(World par0, BlockPos par1) {
        LinkedList var3 = Lists.newLinkedList();
        ArrayList var4 = Lists.newArrayList();
        var3.add(new Tuple<>(par1, 0));
        int var5 = 0;

        while (!var3.isEmpty()) {
            Tuple var6 = (Tuple)var3.poll();
            BlockPos var7 = (BlockPos)var6.getFirst();
            int var8 = (Integer)var6.getSecond();

            for (EnumFacing var12 : EnumFacing.values()) {
                BlockPos var13 = var7.offset(var12);
                if (par0.getBlockState(var13).getBlock().getMaterial() == Material.water) {
                    par0.setBlockState(var13, Blocks.air.getDefaultState(), 2);
                    var4.add(var13);
                    var5++;
                    if (var8 < 6) {
                        var3.add(new Tuple<>(var13, var8 + 1));
                    }
                }
            }

            if (var5 > 64) {
                break;
            }
        }

        for (BlockPos var15 : var4) {
            par0.notifyNeighborsOfStateChange(var15, Blocks.air);
        }

        return var5 > 0;
    }

    @Override
    public void getSubBlocks(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        par2.add(new ItemStack(par0, 1, 0));
        par2.add(new ItemStack(par0, 1, 1));
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(WET, (par0 & 1) == 1);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(WET) ? 1 : 0;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, WET);
    }

    @Override
    public void randomDisplayTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (par2.getValue(WET)) {
            EnumFacing var5 = EnumFacing.random(par3);
            if (var5 != EnumFacing.UP && !World.doesBlockHaveSolidTopSurface(par0, par1.offset(var5))) {
                double var6 = par1.getX();
                double var8 = par1.getY();
                double var10 = par1.getZ();
                if (var5 == EnumFacing.DOWN) {
                    var8 -= 0.05;
                    var6 += par3.nextDouble();
                    var10 += par3.nextDouble();
                } else {
                    var8 += par3.nextDouble() * 0.8;
                    if (var5.getAxis() == EnumFacing.Axis.X) {
                        var10 += par3.nextDouble();
                        if (var5 == EnumFacing.EAST) {
                            var6++;
                        } else {
                            var6 += 0.05;
                        }
                    } else {
                        var6 += par3.nextDouble();
                        if (var5 == EnumFacing.SOUTH) {
                            var10++;
                        } else {
                            var10 += 0.05;
                        }
                    }
                }

                par0.spawnParticle(EnumParticleTypes.DRIP_WATER, var6, var8, var10, 0.0, 0.0, 0.0);
            }
        }
    }
}
