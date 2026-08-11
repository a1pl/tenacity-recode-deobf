package net.minecraft.client.renderer;

import net.minecraft.client.renderer.texture.Stitcher;

public class StitcherException extends RuntimeException {
    private final Stitcher.Holder holder;

    public StitcherException(Stitcher.Holder par0, String par1) {
        super(par1);
        this.holder = par0;
    }
}
