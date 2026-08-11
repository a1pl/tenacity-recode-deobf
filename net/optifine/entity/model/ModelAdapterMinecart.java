package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelMinecart;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderMinecart;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.src.Config;
import net.optifine.reflect.Reflector;

public class ModelAdapterMinecart extends ModelAdapter {
    public ModelAdapterMinecart() {
        super(EntityMinecart.class, "minecart", 0.5F);
    }

    protected ModelAdapterMinecart(Class par0, String par1, float par2) {
        super(par0, par1, par2);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelMinecart();
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase par0, String par1) {
        if (!(par0 instanceof ModelMinecart)) {
            return null;
        }

        ModelMinecart var3 = (ModelMinecart)par0;
        return par1.equals("bottom")
            ? var3.sideModels[0]
            : (
                par1.equals("back")
                    ? var3.sideModels[1]
                    : (
                        par1.equals("front")
                            ? var3.sideModels[2]
                            : (
                                par1.equals("right")
                                    ? var3.sideModels[3]
                                    : (
                                        par1.equals("left")
                                            ? var3.sideModels[4]
                                            : (par1.equals("dirt") ? var3.sideModels[5] : null)
                                    )
                            )
                    )
            );
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"bottom", "back", "front", "right", "left", "dirt"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase par0, float par1) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        RenderMinecart var4 = new RenderMinecart(var3);
        if (!Reflector.RenderMinecart_modelMinecart.exists()) {
            Config.warn("Field not found: RenderMinecart.modelMinecart");
            return null;
        } else {
            Reflector.setFieldValue(var4, Reflector.RenderMinecart_modelMinecart, par0);
            var4.shadowSize = par1;
            return var4;
        }
    }
}
