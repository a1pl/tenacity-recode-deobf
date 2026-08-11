package net.minecraft.client.renderer.texture;

import java.awt.image.BufferedImage;
import java.io.IOException;
import net.minecraft.client.resources.IResourceManager;

public class DynamicTexture extends AbstractTexture {
    private final int[] dynamicTextureData;
    private final int width;
    private final int height;

    public DynamicTexture(BufferedImage par0) {
        this(par0.getWidth(), par0.getHeight());
        par0.getRGB(0, 0, par0.getWidth(), par0.getHeight(), this.dynamicTextureData, 0, par0.getWidth());
        this.updateDynamicTexture();
    }

    public DynamicTexture(int par0, int par1) {
        this.width = par0;
        this.height = par1;
        this.dynamicTextureData = new int[par0 * par1];
        TextureUtil.allocateTexture(this.getGlTextureId(), par0, par1);
    }

    @Override
    public void loadTexture(IResourceManager par0) throws IOException {
    }

    public void updateDynamicTexture() {
        TextureUtil.uploadTexture(this.getGlTextureId(), this.dynamicTextureData, this.width, this.height);
    }

    public int[] getTextureData() {
        return this.dynamicTextureData;
    }
}
