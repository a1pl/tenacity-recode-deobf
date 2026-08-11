package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelWolf;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderWolf;
import net.minecraft.entity.passive.EntityWolf;
import net.optifine.reflect.Reflector;

public class ModelAdapterWolf extends ModelAdapter {
    public ModelAdapterWolf() {
        super(EntityWolf.class, "wolf", 0.5F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelWolf();
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase par0, String par1) {
        if (!(par0 instanceof ModelWolf)) {
            return null;
        }

        ModelWolf var3 = (ModelWolf)par0;
        return par1.equals("head")
            ? var3.wolfHeadMain
            : (
                par1.equals("body")
                    ? var3.wolfBody
                    : (
                        par1.equals("leg1")
                            ? var3.wolfLeg1
                            : (
                                par1.equals("leg2")
                                    ? var3.wolfLeg2
                                    : (
                                        par1.equals("leg3")
                                            ? var3.wolfLeg3
                                            : (
                                                par1.equals("leg4")
                                                    ? var3.wolfLeg4
                                                    : (
                                                        par1.equals("tail")
                                                            ? (ModelRenderer)Reflector.getFieldValue(
                                                                var3, Reflector.ModelWolf_tail
                                                            )
                                                            : (
                                                                par1.equals("mane")
                                                                    ? (ModelRenderer)Reflector.getFieldValue(
                                                                        var3, Reflector.ModelWolf_mane
                                                                    )
                                                                    : null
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
        return new String[]{"head", "body", "leg1", "leg2", "leg3", "leg4", "tail", "mane"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase par0, float par1) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        return new RenderWolf(var3, par0, par1);
    }
}
