package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelEnderMite;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderEndermite;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.monster.EntityEndermite;
import net.minecraft.src.Config;
import net.optifine.reflect.Reflector;

public class ModelAdapterEndermite extends ModelAdapter {
    public ModelAdapterEndermite() {
        super(EntityEndermite.class, "endermite", 0.3F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelEnderMite();
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase par0, String par1) {
        if (!(par0 instanceof ModelEnderMite)) {
            return null;
        }

        ModelEnderMite var3 = (ModelEnderMite)par0;
        String var4 = "body";
        if (par1.startsWith(var4)) {
            ModelRenderer[] var5 = (ModelRenderer[])Reflector.getFieldValue(var3, Reflector.ModelEnderMite_bodyParts);
            if (var5 == null) {
                return null;
            }

            String var6 = par1.substring(var4.length());
            int var7 = Config.parseInt(var6, -1);
            var7--;
            return var7 >= 0 && var7 < var5.length ? var5[var7] : null;
        } else {
            return null;
        }
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"body1", "body2", "body3", "body4"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase par0, float par1) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        RenderEndermite var4 = new RenderEndermite(var3);
        var4.mainModel = par0;
        var4.shadowSize = par1;
        return var4;
    }
}
