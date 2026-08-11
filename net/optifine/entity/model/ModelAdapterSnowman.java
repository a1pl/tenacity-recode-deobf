package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelSnowMan;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderSnowMan;
import net.minecraft.entity.monster.EntitySnowman;

public class ModelAdapterSnowman extends ModelAdapter {
    public ModelAdapterSnowman() {
        super(EntitySnowman.class, "snow_golem", 0.5F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelSnowMan();
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase par0, String par1) {
        if (!(par0 instanceof ModelSnowMan)) {
            return null;
        }

        ModelSnowMan var3 = (ModelSnowMan)par0;
        return par1.equals("body")
            ? var3.body
            : (
                par1.equals("body_bottom")
                    ? var3.bottomBody
                    : (
                        par1.equals("head")
                            ? var3.head
                            : (
                                par1.equals("left_hand")
                                    ? var3.leftHand
                                    : (par1.equals("right_hand") ? var3.rightHand : null)
                            )
                    )
            );
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"body", "body_bottom", "head", "right_hand", "left_hand"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase par0, float par1) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        RenderSnowMan var4 = new RenderSnowMan(var3);
        var4.mainModel = par0;
        var4.shadowSize = par1;
        return var4;
    }
}
