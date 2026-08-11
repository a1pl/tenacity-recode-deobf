package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelDragon;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderDragon;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.boss.EntityDragon;
import net.optifine.reflect.Reflector;

public class ModelAdapterDragon extends ModelAdapter {
    public ModelAdapterDragon() {
        super(EntityDragon.class, "dragon", 0.5F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelDragon(0.0F);
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase par0, String par1) {
        if (!(par0 instanceof ModelDragon)) {
            return null;
        }

        ModelDragon var3 = (ModelDragon)par0;
        return par1.equals("head")
            ? (ModelRenderer)Reflector.getFieldValue(var3, Reflector.ModelDragon_ModelRenderers, 0)
            : (
                par1.equals("spine")
                    ? (ModelRenderer)Reflector.getFieldValue(var3, Reflector.ModelDragon_ModelRenderers, 1)
                    : (
                        par1.equals("jaw")
                            ? (ModelRenderer)Reflector.getFieldValue(var3, Reflector.ModelDragon_ModelRenderers, 2)
                            : (
                                par1.equals("body")
                                    ? (ModelRenderer)Reflector.getFieldValue(
                                        var3, Reflector.ModelDragon_ModelRenderers, 3
                                    )
                                    : (
                                        par1.equals("rear_leg")
                                            ? (ModelRenderer)Reflector.getFieldValue(
                                                var3, Reflector.ModelDragon_ModelRenderers, 4
                                            )
                                            : (
                                                par1.equals("front_leg")
                                                    ? (ModelRenderer)Reflector.getFieldValue(
                                                        var3, Reflector.ModelDragon_ModelRenderers, 5
                                                    )
                                                    : (
                                                        par1.equals("rear_leg_tip")
                                                            ? (ModelRenderer)Reflector.getFieldValue(
                                                                var3, Reflector.ModelDragon_ModelRenderers, 6
                                                            )
                                                            : (
                                                                par1.equals("front_leg_tip")
                                                                    ? (ModelRenderer)Reflector.getFieldValue(
                                                                        var3, Reflector.ModelDragon_ModelRenderers, 7
                                                                    )
                                                                    : (
                                                                        par1.equals("rear_foot")
                                                                            ? (ModelRenderer)Reflector.getFieldValue(
                                                                                var3,
                                                                                Reflector.ModelDragon_ModelRenderers,
                                                                                8
                                                                            )
                                                                            : (
                                                                                par1.equals("front_foot")
                                                                                    ? (ModelRenderer)Reflector.getFieldValue(
                                                                                        var3,
                                                                                        Reflector.ModelDragon_ModelRenderers,
                                                                                        9
                                                                                    )
                                                                                    : (
                                                                                        par1.equals("wing")
                                                                                            ? (ModelRenderer)Reflector.getFieldValue(
                                                                                                var3,
                                                                                                Reflector.ModelDragon_ModelRenderers,
                                                                                                10
                                                                                            )
                                                                                            : (
                                                                                                par1.equals("wing_tip")
                                                                                                    ? (ModelRenderer)Reflector.getFieldValue(
                                                                                                        var3,
                                                                                                        Reflector.ModelDragon_ModelRenderers,
                                                                                                        11
                                                                                                    )
                                                                                                    : null
                                                                                            )
                                                                                    )
                                                                            )
                                                                    )
                                                            )
                                                    )
                                            )
                                    )
                            )
                    )
            );
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{
            "head",
            "spine",
            "jaw",
            "body",
            "rear_leg",
            "front_leg",
            "rear_leg_tip",
            "front_leg_tip",
            "rear_foot",
            "front_foot",
            "wing",
            "wing_tip"
        };
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase par0, float par1) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        RenderDragon var4 = new RenderDragon(var3);
        var4.mainModel = par0;
        var4.shadowSize = par1;
        return var4;
    }
}
