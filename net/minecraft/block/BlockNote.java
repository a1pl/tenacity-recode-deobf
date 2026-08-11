package net.minecraft.block;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityNote;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;

public class BlockNote extends BlockContainer {
    private static final List<String> INSTRUMENTS = Lists.newArrayList(
        new String[]{"harp", "bd", "snare", "hat", "bassattack"}
    );

    public BlockNote() {
        super(Material.wood);
        this.setCreativeTab(CreativeTabs.tabRedstone);
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        boolean var5 = par0.isBlockPowered(par1);
        TileEntity var6 = par0.getTileEntity(par1);
        if (var6 instanceof TileEntityNote) {
            TileEntityNote var7 = (TileEntityNote)var6;
            if (var7.previousRedstoneState != var5) {
                if (var5) {
                    var7.triggerNote(par0, par1);
                }

                var7.previousRedstoneState = var5;
            }
        }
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
        if (par0.isRemote) {
            return true;
        }

        TileEntity var9 = par0.getTileEntity(par1);
        if (var9 instanceof TileEntityNote) {
            TileEntityNote var10 = (TileEntityNote)var9;
            var10.changePitch();
            var10.triggerNote(par0, par1);
            par3.triggerAchievement(StatList.field_181735_S);
        }

        return true;
    }

    @Override
    public void onBlockClicked(World par0, BlockPos par1, EntityPlayer par2) {
        if (!par0.isRemote) {
            TileEntity var4 = par0.getTileEntity(par1);
            if (var4 instanceof TileEntityNote) {
                ((TileEntityNote)var4).triggerNote(par0, par1);
                par2.triggerAchievement(StatList.field_181734_R);
            }
        }
    }

    @Override
    public TileEntity createNewTileEntity(World par0, int par1) {
        return new TileEntityNote();
    }

    private String getInstrument(int par0) {
        if (par0 < 0 || par0 >= INSTRUMENTS.size()) {
            par0 = 0;
        }

        return INSTRUMENTS.get(par0);
    }

    @Override
    public boolean onBlockEventReceived(World par0, BlockPos par1, IBlockState par2, int par3, int par4) {
        float var6 = (float)Math.pow(2.0, (par4 - 12) / 12.0);
        par0.playSoundEffect(
            par1.getX() + 0.5, par1.getY() + 0.5, par1.getZ() + 0.5, "note." + this.getInstrument(par3), 3.0F, var6
        );
        par0.spawnParticle(
            EnumParticleTypes.NOTE, par1.getX() + 0.5, par1.getY() + 1.2, par1.getZ() + 0.5, par4 / 24.0, 0.0, 0.0
        );
        return true;
    }

    @Override
    public int getRenderType() {
        return 3;
    }
}
