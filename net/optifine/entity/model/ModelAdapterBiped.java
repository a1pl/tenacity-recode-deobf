package net.optifine.entity.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;

public abstract class ModelAdapterBiped extends ModelAdapter {
    public ModelAdapterBiped(Class par0, String par1, float par2) {
        super(par0, par1, par2);
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase par0, String par1) {
        if (!(par0 instanceof ModelBiped)) {
            return null;
        }

        ModelBiped var3 = (ModelBiped)par0;
        return par1.equals("head")
            ? var3.bipedHead
            : (
                par1.equals("headwear")
                    ? var3.bipedHeadwear
                    : (
                        par1.equals("body")
                            ? var3.bipedBody
                            : (
                                par1.equals("left_arm")
                                    ? var3.bipedLeftArm
                                    : (
                                        par1.equals("right_arm")
                                            ? var3.bipedRightArm
                                            : (
                                                par1.equals("left_leg")
                                                    ? var3.bipedLeftLeg
                                                    : (par1.equals("right_leg") ? var3.bipedRightLeg : null)
                                            )
                                    )
                            )
                    )
            );
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"head", "headwear", "body", "left_arm", "right_arm", "left_leg", "right_leg"};
    }
}
