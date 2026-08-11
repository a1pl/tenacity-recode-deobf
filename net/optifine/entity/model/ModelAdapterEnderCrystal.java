package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelEnderCrystal;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.tileentity.RenderEnderCrystal;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.src.Config;
import net.optifine.reflect.Reflector;

public class ModelAdapterEnderCrystal extends ModelAdapter {
    public ModelAdapterEnderCrystal() {
        this("end_crystal");
    }

    protected ModelAdapterEnderCrystal(String par0) {
        super(EntityEnderCrystal.class, par0, 0.5F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelEnderCrystal(0.0F, true);
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase par0, String par1) {
        if (!(par0 instanceof ModelEnderCrystal)) {
            return null;
        }

        ModelEnderCrystal var3 = (ModelEnderCrystal)par0;
        return par1.equals("cube")
            ? (ModelRenderer)Reflector.getFieldValue(var3, Reflector.ModelEnderCrystal_ModelRenderers, 0)
            : (
                par1.equals("glass")
                    ? (ModelRenderer)Reflector.getFieldValue(var3, Reflector.ModelEnderCrystal_ModelRenderers, 1)
                    : (
                        par1.equals("base")
                            ? (ModelRenderer)Reflector.getFieldValue(
                                var3, Reflector.ModelEnderCrystal_ModelRenderers, 2
                            )
                            : null
                    )
            );
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"cube", "glass", "base"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase par0, float par1) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        Render var4 = var3.getEntityRenderMap().get(EntityEnderCrystal.class);
        if (!(var4 instanceof RenderEnderCrystal)) {
            Config.warn("Not an instance of RenderEnderCrystal: " + var4);
            return null;
        } else {
            RenderEnderCrystal var5 = (RenderEnderCrystal)var4;
            if (!Reflector.RenderEnderCrystal_modelEnderCrystal.exists()) {
                Config.warn("Field not found: RenderEnderCrystal.modelEnderCrystal");
                return null;
            } else {
                Reflector.setFieldValue(var5, Reflector.RenderEnderCrystal_modelEnderCrystal, par0);
                var5.shadowSize = par1;
                return var5;
            }
        }
    }
}
