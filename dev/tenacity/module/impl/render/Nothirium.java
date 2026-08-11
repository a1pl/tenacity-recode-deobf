package dev.tenacity.module.impl.render;


import dev.tenacity.module.Category;
import dev.tenacity.module.Module;
import net.minecraft.client.renderer.nothirium.NothiriumRenderer;
import net.minecraft.client.renderer.nothirium.TerrainRendererMode;

public final class Nothirium extends Module {
    public Nothirium() {
        super("Nothirium", Category.RENDER, "Uses the Nothirium chunk renderer");
    }

    @Override
    public void onEnable() {
        NothiriumRenderer.requestMode(TerrainRendererMode.NOTHIRIUM);
        super.onEnable();
    }

    @Override
    public void onDisable() {
        NothiriumRenderer.requestMode(TerrainRendererMode.LEGACY_OPTIFINE);
        super.onDisable();
    }
}
