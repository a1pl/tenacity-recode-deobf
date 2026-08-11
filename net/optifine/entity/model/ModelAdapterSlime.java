package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelSlime;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderSlime;
import net.minecraft.entity.monster.EntitySlime;
import net.optifine.reflect.Reflector;

public class ModelAdapterSlime extends ModelAdapter {
    public ModelAdapterSlime() {
        super(EntitySlime.class, "slime", 0.25F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelSlime(16);
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase par0, String par1) {
        if (!(par0 instanceof ModelSlime)) {
            return null;
        }

        ModelSlime var3 = (ModelSlime)par0;
        return par1.equals("body")
            ? (ModelRenderer)Reflector.getFieldValue(var3, Reflector.ModelSlime_ModelRenderers, 0)
            : (
                par1.equals("left_eye")
                    ? (ModelRenderer)Reflector.getFieldValue(var3, Reflector.ModelSlime_ModelRenderers, 1)
                    : (
                        par1.equals("right_eye")
                            ? (ModelRenderer)Reflector.getFieldValue(var3, Reflector.ModelSlime_ModelRenderers, 2)
                            : (
                                par1.equals("mouth")
                                    ? (ModelRenderer)Reflector.getFieldValue(
                                        var3, Reflector.ModelSlime_ModelRenderers, 3
                                    )
                                    : null
                            )
                    )
            );
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"body", "left_eye", "right_eye", "mouth"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase par0, float par1) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        return new RenderSlime(var3, par0, par1);
    }
}
