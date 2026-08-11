package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelIronGolem;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderIronGolem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.monster.EntityIronGolem;

public class ModelAdapterIronGolem extends ModelAdapter {
    public ModelAdapterIronGolem() {
        super(EntityIronGolem.class, "iron_golem", 0.5F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelIronGolem();
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase par0, String par1) {
        if (!(par0 instanceof ModelIronGolem)) {
            return null;
        }

        ModelIronGolem var3 = (ModelIronGolem)par0;
        return par1.equals("head")
            ? var3.ironGolemHead
            : (
                par1.equals("body")
                    ? var3.ironGolemBody
                    : (
                        par1.equals("left_arm")
                            ? var3.ironGolemLeftArm
                            : (
                                par1.equals("right_arm")
                                    ? var3.ironGolemRightArm
                                    : (
                                        par1.equals("left_leg")
                                            ? var3.ironGolemLeftLeg
                                            : (par1.equals("right_leg") ? var3.ironGolemRightLeg : null)
                                    )
                            )
                    )
            );
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"head", "body", "right_arm", "left_arm", "left_leg", "right_leg"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase par0, float par1) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        RenderIronGolem var4 = new RenderIronGolem(var3);
        var4.mainModel = par0;
        var4.shadowSize = par1;
        return var4;
    }
}
