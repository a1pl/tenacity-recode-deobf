package net.minecraft.block;

import dev.tenacity.module.impl.render.XRay;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.EnumWorldBlockLayer;

public class BlockGlass extends BlockBreakable {
    public BlockGlass(Material par0, boolean par1) {
        super(par0, par1);
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    @Override
    public int quantityDropped(Random par0) {
        return 0;
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return XRay.enabled ? EnumWorldBlockLayer.TRANSLUCENT : EnumWorldBlockLayer.CUTOUT;
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    protected boolean canSilkHarvest() {
        return true;
    }
}
