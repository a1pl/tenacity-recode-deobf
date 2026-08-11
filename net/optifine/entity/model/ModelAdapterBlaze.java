package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBlaze;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderBlaze;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.src.Config;
import net.optifine.reflect.Reflector;

public class ModelAdapterBlaze extends ModelAdapter {
    public ModelAdapterBlaze() {
        super(EntityBlaze.class, "blaze", 0.5F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelBlaze();
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase par0, String par1) {
        if (!(par0 instanceof ModelBlaze)) {
            return null;
        }

        ModelBlaze var3 = (ModelBlaze)par0;
        if (par1.equals("head")) {
            return (ModelRenderer)Reflector.getFieldValue(var3, Reflector.ModelBlaze_blazeHead);
        }

        String var4 = "stick";
        if (par1.startsWith(var4)) {
            ModelRenderer[] var5 = (ModelRenderer[])Reflector.getFieldValue(var3, Reflector.ModelBlaze_blazeSticks);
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
        return new String[]{
            "head",
            "stick1",
            "stick2",
            "stick3",
            "stick4",
            "stick5",
            "stick6",
            "stick7",
            "stick8",
            "stick9",
            "stick10",
            "stick11",
            "stick12"
        };
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase par0, float par1) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        RenderBlaze var4 = new RenderBlaze(var3);
        var4.mainModel = par0;
        var4.shadowSize = par1;
        return var4;
    }
}
