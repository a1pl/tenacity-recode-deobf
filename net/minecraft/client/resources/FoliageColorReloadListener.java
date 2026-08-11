package net.minecraft.client.resources;

import java.io.IOException;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.ColorizerFoliage;

public class FoliageColorReloadListener implements IResourceManagerReloadListener {
    private static final ResourceLocation LOC_FOLIAGE_PNG = new ResourceLocation("textures/colormap/foliage.png");

    @Override
    public void onResourceManagerReload(IResourceManager par0) {
        try {
            ColorizerFoliage.setFoliageBiomeColorizer(TextureUtil.readImageData(par0, LOC_FOLIAGE_PNG));
        } catch (IOException var3) {
        }
    }
}
