package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelEnderman;
import net.minecraft.client.renderer.entity.RenderEnderman;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.monster.EntityEnderman;

public class ModelAdapterEnderman extends ModelAdapterBiped {
    public ModelAdapterEnderman() {
        super(EntityEnderman.class, "enderman", 0.5F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelEnderman(0.0F);
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase par0, float par1) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        RenderEnderman var4 = new RenderEnderman(var3);
        var4.mainModel = par0;
        var4.shadowSize = par1;
        return var4;
    }
}
