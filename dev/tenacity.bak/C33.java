package dev.tenacity;

import net.minecraft.tileentity.TileEntityChest;

public class C33 extends C121 {
    private final TileEntityChest f173;
    private final Runnable f174;

    public C33(TileEntityChest par0, Runnable par1) {
        this.f173 = par0;
        this.f174 = par1;
    }

    public TileEntityChest getEntity() {
        return this.f173;
    }

    public void drawChest() {
        this.f174.run();
    }
}
