package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelWitch;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderWitch;
import net.minecraft.entity.monster.EntityWitch;
import net.optifine.reflect.Reflector;

public class ModelAdapterWitch extends ModelAdapter {
    public ModelAdapterWitch() {
        super(EntityWitch.class, "witch", 0.5F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelWitch(0.0F);
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase par0, String par1) {
        if (!(par0 instanceof ModelWitch)) {
            return null;
        }

        ModelWitch var3 = (ModelWitch)par0;
        return par1.equals("mole")
            ? (ModelRenderer)Reflector.getFieldValue(var3, Reflector.ModelWitch_mole)
            : (
                par1.equals("hat")
                    ? (ModelRenderer)Reflector.getFieldValue(var3, Reflector.ModelWitch_hat)
                    : (
                        par1.equals("head")
                            ? var3.villagerHead
                            : (
                                par1.equals("body")
                                    ? var3.villagerBody
                                    : (
                                        par1.equals("arms")
                                            ? var3.villagerArms
                                            : (
                                                par1.equals("left_leg")
                                                    ? var3.leftVillagerLeg
                                                    : (
                                                        par1.equals("right_leg")
                                                            ? var3.rightVillagerLeg
                                                            : (par1.equals("nose") ? var3.villagerNose : null)
                                                    )
                                            )
                                    )
                            )
                    )
            );
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"mole", "head", "body", "arms", "right_leg", "left_leg", "nose"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase par0, float par1) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        RenderWitch var4 = new RenderWitch(var3);
        var4.mainModel = par0;
        var4.shadowSize = par1;
        return var4;
    }
}
