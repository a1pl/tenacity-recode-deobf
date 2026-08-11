package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelSpider;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderSpider;
import net.minecraft.entity.monster.EntitySpider;

public class ModelAdapterSpider extends ModelAdapter {
    public ModelAdapterSpider() {
        super(EntitySpider.class, "spider", 1.0F);
    }

    protected ModelAdapterSpider(Class par0, String par1, float par2) {
        super(par0, par1, par2);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelSpider();
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase par0, String par1) {
        if (!(par0 instanceof ModelSpider)) {
            return null;
        }

        ModelSpider var3 = (ModelSpider)par0;
        return par1.equals("head")
            ? var3.spiderHead
            : (
                par1.equals("neck")
                    ? var3.spiderNeck
                    : (
                        par1.equals("body")
                            ? var3.spiderBody
                            : (
                                par1.equals("leg1")
                                    ? var3.spiderLeg1
                                    : (
                                        par1.equals("leg2")
                                            ? var3.spiderLeg2
                                            : (
                                                par1.equals("leg3")
                                                    ? var3.spiderLeg3
                                                    : (
                                                        par1.equals("leg4")
                                                            ? var3.spiderLeg4
                                                            : (
                                                                par1.equals("leg5")
                                                                    ? var3.spiderLeg5
                                                                    : (
                                                                        par1.equals("leg6")
                                                                            ? var3.spiderLeg6
                                                                            : (
                                                                                par1.equals("leg7")
                                                                                    ? var3.spiderLeg7
                                                                                    : (
                                                                                        par1.equals("leg8")
                                                                                            ? var3.spiderLeg8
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
            );
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"head", "neck", "body", "leg1", "leg2", "leg3", "leg4", "leg5", "leg6", "leg7", "leg8"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase par0, float par1) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        RenderSpider var4 = new RenderSpider(var3);
        var4.mainModel = par0;
        var4.shadowSize = par1;
        return var4;
    }
}
