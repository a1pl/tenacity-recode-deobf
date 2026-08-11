package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.World;

public class BlockSlime extends BlockBreakable {
    public BlockSlime() {
        super(Material.clay, false, MapColor.grassColor);
        this.setCreativeTab(CreativeTabs.tabDecorations);
        this.slipperiness = 0.8F;
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.TRANSLUCENT;
    }

    @Override
    public void onFallenUpon(World par0, BlockPos par1, Entity par2, float par3) {
        if (par2.isSneaking()) {
            super.onFallenUpon(par0, par1, par2, par3);
        } else {
            par2.fall(par3, 0.0F);
        }
    }

    @Override
    public void onLanded(World par0, Entity par1) {
        if (par1.isSneaking()) {
            super.onLanded(par0, par1);
        } else if (par1.motionY < 0.0) {
            par1.motionY = -par1.motionY;
        }
    }

    @Override
    public void onEntityCollidedWithBlock(World par0, BlockPos par1, Entity par2) {
        if (Math.abs(par2.motionY) < 0.1 && !par2.isSneaking()) {
            double var4 = 0.4 + Math.abs(par2.motionY) * 0.2;
            par2.motionX *= var4;
            par2.motionZ *= var4;
        }

        super.onEntityCollidedWithBlock(par0, par1, par2);
    }
}
