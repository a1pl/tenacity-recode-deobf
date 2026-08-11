package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBat;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderBat;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.passive.EntityBat;
import net.optifine.reflect.Reflector;

public class ModelAdapterBat extends ModelAdapter {
    public ModelAdapterBat() {
        super(EntityBat.class, "bat", 0.25F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelBat();
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase par0, String par1) {
        if (!(par0 instanceof ModelBat)) {
            return null;
        }

        ModelBat var3 = (ModelBat)par0;
        return par1.equals("head")
            ? (ModelRenderer)Reflector.getFieldValue(var3, Reflector.ModelBat_ModelRenderers, 0)
            : (
                par1.equals("body")
                    ? (ModelRenderer)Reflector.getFieldValue(var3, Reflector.ModelBat_ModelRenderers, 1)
                    : (
                        par1.equals("right_wing")
                            ? (ModelRenderer)Reflector.getFieldValue(var3, Reflector.ModelBat_ModelRenderers, 2)
                            : (
                                par1.equals("left_wing")
                                    ? (ModelRenderer)Reflector.getFieldValue(var3, Reflector.ModelBat_ModelRenderers, 3)
                                    : (
                                        par1.equals("outer_right_wing")
                                            ? (ModelRenderer)Reflector.getFieldValue(
                                                var3, Reflector.ModelBat_ModelRenderers, 4
                                            )
                                            : (
                                                par1.equals("outer_left_wing")
                                                    ? (ModelRenderer)Reflector.getFieldValue(
                                                        var3, Reflector.ModelBat_ModelRenderers, 5
                                                    )
                                                    : null
                                            )
                                    )
                            )
                    )
            );
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"head", "body", "right_wing", "left_wing", "outer_right_wing", "outer_left_wing"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase par0, float par1) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        RenderBat var4 = new RenderBat(var3);
        var4.mainModel = par0;
        var4.shadowSize = par1;
        return var4;
    }
}
