package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBoat;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderBoat;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.src.Config;
import net.optifine.reflect.Reflector;

public class ModelAdapterBoat extends ModelAdapter {
    public ModelAdapterBoat() {
        super(EntityBoat.class, "boat", 0.5F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelBoat();
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase par0, String par1) {
        if (!(par0 instanceof ModelBoat)) {
            return null;
        }

        ModelBoat var3 = (ModelBoat)par0;
        return par1.equals("bottom")
            ? var3.boatSides[0]
            : (
                par1.equals("back")
                    ? var3.boatSides[1]
                    : (
                        par1.equals("front")
                            ? var3.boatSides[2]
                            : (
                                par1.equals("right")
                                    ? var3.boatSides[3]
                                    : (par1.equals("left") ? var3.boatSides[4] : null)
                            )
                    )
            );
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"bottom", "back", "front", "right", "left"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase par0, float par1) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        RenderBoat var4 = new RenderBoat(var3);
        if (!Reflector.RenderBoat_modelBoat.exists()) {
            Config.warn("Field not found: RenderBoat.modelBoat");
            return null;
        } else {
            Reflector.setFieldValue(var4, Reflector.RenderBoat_modelBoat, par0);
            var4.shadowSize = par1;
            return var4;
        }
    }
}
