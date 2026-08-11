package net.optifine.entity.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelQuadruped;
import net.minecraft.client.model.ModelRenderer;

public abstract class ModelAdapterQuadruped extends ModelAdapter {
    public ModelAdapterQuadruped(Class par0, String par1, float par2) {
        super(par0, par1, par2);
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase par0, String par1) {
        if (!(par0 instanceof ModelQuadruped)) {
            return null;
        }

        ModelQuadruped var3 = (ModelQuadruped)par0;
        return par1.equals("head")
            ? var3.head
            : (
                par1.equals("body")
                    ? var3.body
                    : (
                        par1.equals("leg1")
                            ? var3.leg1
                            : (
                                par1.equals("leg2")
                                    ? var3.leg2
                                    : (par1.equals("leg3") ? var3.leg3 : (par1.equals("leg4") ? var3.leg4 : null))
                            )
                    )
            );
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"head", "body", "leg1", "leg2", "leg3", "leg4"};
    }
}
