package net.optifine.entity.model;

import net.minecraft.client.model.ModelBanner;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityBannerRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.src.Config;
import net.minecraft.tileentity.TileEntityBanner;
import net.optifine.reflect.Reflector;

public class ModelAdapterBanner extends ModelAdapter {
    public ModelAdapterBanner() {
        super(TileEntityBanner.class, "banner", 0.0F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelBanner();
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase par0, String par1) {
        if (!(par0 instanceof ModelBanner)) {
            return null;
        }

        ModelBanner var3 = (ModelBanner)par0;
        return par1.equals("slate")
            ? var3.bannerSlate
            : (par1.equals("stand") ? var3.bannerStand : (par1.equals("top") ? var3.bannerTop : null));
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"slate", "stand", "top"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase par0, float par1) {
        TileEntityRendererDispatcher var3 = TileEntityRendererDispatcher.instance;
        TileEntitySpecialRenderer var4 = var3.getSpecialRendererByClass(TileEntityBanner.class);
        if (!(var4 instanceof TileEntityBannerRenderer)) {
            return null;
        }

        if (var4.getEntityClass() == null) {
            var4 = new TileEntityBannerRenderer();
            var4.setRendererDispatcher(var3);
        }

        if (!Reflector.TileEntityBannerRenderer_bannerModel.exists()) {
            Config.warn("Field not found: TileEntityBannerRenderer.bannerModel");
            return null;
        } else {
            Reflector.setFieldValue(var4, Reflector.TileEntityBannerRenderer_bannerModel, par0);
            return var4;
        }
    }
}
