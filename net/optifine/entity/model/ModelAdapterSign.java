package net.optifine.entity.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelSign;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySignRenderer;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.src.Config;
import net.minecraft.tileentity.TileEntitySign;
import net.optifine.reflect.Reflector;

public class ModelAdapterSign extends ModelAdapter {
    public ModelAdapterSign() {
        super(TileEntitySign.class, "sign", 0.0F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelSign();
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase par0, String par1) {
        if (!(par0 instanceof ModelSign)) {
            return null;
        }

        ModelSign var3 = (ModelSign)par0;
        return par1.equals("board") ? var3.signBoard : (par1.equals("stick") ? var3.signStick : null);
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"board", "stick"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase par0, float par1) {
        TileEntityRendererDispatcher var3 = TileEntityRendererDispatcher.instance;
        TileEntitySpecialRenderer var4 = var3.getSpecialRendererByClass(TileEntitySign.class);
        if (!(var4 instanceof TileEntitySignRenderer)) {
            return null;
        }

        if (var4.getEntityClass() == null) {
            var4 = new TileEntitySignRenderer();
            var4.setRendererDispatcher(var3);
        }

        if (!Reflector.TileEntitySignRenderer_model.exists()) {
            Config.warn("Field not found: TileEntitySignRenderer.model");
            return null;
        } else {
            Reflector.setFieldValue(var4, Reflector.TileEntitySignRenderer_model, par0);
            return var4;
        }
    }
}
