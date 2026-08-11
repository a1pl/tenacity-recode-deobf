package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelVillager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderVillager;
import net.minecraft.entity.passive.EntityVillager;

public class ModelAdapterVillager extends ModelAdapter {
    public ModelAdapterVillager() {
        super(EntityVillager.class, "villager", 0.5F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelVillager(0.0F);
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase par0, String par1) {
        if (!(par0 instanceof ModelVillager)) {
            return null;
        }

        ModelVillager var3 = (ModelVillager)par0;
        return par1.equals("head")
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
            );
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"head", "body", "arms", "right_leg", "left_leg", "nose"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase par0, float par1) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        RenderVillager var4 = new RenderVillager(var3);
        var4.mainModel = par0;
        var4.shadowSize = par1;
        return var4;
    }
}
