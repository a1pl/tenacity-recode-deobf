package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelArmorStand;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.ArmorStandRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.src.Config;

public class ModelAdapterArmorStand extends ModelAdapterBiped {
    public ModelAdapterArmorStand() {
        super(EntityArmorStand.class, "armor_stand", 0.0F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelArmorStand();
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase par0, String par1) {
        if (!(par0 instanceof ModelArmorStand)) {
            return null;
        }

        ModelArmorStand var3 = (ModelArmorStand)par0;
        return par1.equals("right")
            ? var3.standRightSide
            : (
                par1.equals("left")
                    ? var3.standLeftSide
                    : (
                        par1.equals("waist")
                            ? var3.standWaist
                            : (par1.equals("base") ? var3.standBase : super.getModelRenderer(var3, par1))
                    )
            );
    }

    @Override
    public String[] getModelRendererNames() {
        String[] var1 = super.getModelRendererNames();
        return (String[])Config.addObjectsToArray(var1, new String[]{"right", "left", "waist", "base"});
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase par0, float par1) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        ArmorStandRenderer var4 = new ArmorStandRenderer(var3);
        var4.mainModel = par0;
        var4.shadowSize = par1;
        return var4;
    }
}
