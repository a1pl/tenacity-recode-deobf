package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelChicken;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderChicken;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.passive.EntityChicken;

public class ModelAdapterChicken extends ModelAdapter {
    public ModelAdapterChicken() {
        super(EntityChicken.class, "chicken", 0.3F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelChicken();
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase par0, String par1) {
        if (!(par0 instanceof ModelChicken)) {
            return null;
        }

        ModelChicken var3 = (ModelChicken)par0;
        return par1.equals("head")
            ? var3.head
            : (
                par1.equals("body")
                    ? var3.body
                    : (
                        par1.equals("right_leg")
                            ? var3.rightLeg
                            : (
                                par1.equals("left_leg")
                                    ? var3.leftLeg
                                    : (
                                        par1.equals("right_wing")
                                            ? var3.rightWing
                                            : (
                                                par1.equals("left_wing")
                                                    ? var3.leftWing
                                                    : (
                                                        par1.equals("bill")
                                                            ? var3.bill
                                                            : (par1.equals("chin") ? var3.chin : null)
                                                    )
                                            )
                                    )
                            )
                    )
            );
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"head", "body", "right_leg", "left_leg", "right_wing", "left_wing", "bill", "chin"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase par0, float par1) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        return new RenderChicken(var3, par0, par1);
    }
}
