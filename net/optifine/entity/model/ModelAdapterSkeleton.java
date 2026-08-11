package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelSkeleton;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderSkeleton;
import net.minecraft.entity.monster.EntitySkeleton;

public class ModelAdapterSkeleton extends ModelAdapterBiped {
    public ModelAdapterSkeleton() {
        super(EntitySkeleton.class, "skeleton", 0.7F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelSkeleton();
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase par0, float par1) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        RenderSkeleton var4 = new RenderSkeleton(var3);
        Render.setModelBipedMain(var4, (ModelBiped)par0);
        var4.mainModel = par0;
        var4.shadowSize = par1;
        return var4;
    }
}
