package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelCreeper;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderCreeper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.monster.EntityCreeper;

public class ModelAdapterCreeper extends ModelAdapter {
    public ModelAdapterCreeper() {
        super(EntityCreeper.class, "creeper", 0.5F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelCreeper();
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase par0, String par1) {
        if (!(par0 instanceof ModelCreeper)) {
            return null;
        }

        ModelCreeper var3 = (ModelCreeper)par0;
        return par1.equals("head")
            ? var3.head
            : (
                par1.equals("armor")
                    ? var3.creeperArmor
                    : (
                        par1.equals("body")
                            ? var3.body
                            : (
                                par1.equals("leg1")
                                    ? var3.leg1
                                    : (
                                        par1.equals("leg2")
                                            ? var3.leg2
                                            : (
                                                par1.equals("leg3")
                                                    ? var3.leg3
                                                    : (par1.equals("leg4") ? var3.leg4 : null)
                                            )
                                    )
                            )
                    )
            );
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"head", "armor", "body", "leg1", "leg2", "leg3", "leg4"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase par0, float par1) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        RenderCreeper var4 = new RenderCreeper(var3);
        var4.mainModel = par0;
        var4.shadowSize = par1;
        return var4;
    }
}
