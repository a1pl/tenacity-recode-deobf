package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.entity.RendererLivingEntity;

public class LayerBipedArmor extends LayerArmorBase<ModelBiped> {
    public LayerBipedArmor(RendererLivingEntity<?> par0) {
        super(par0);
    }

    @Override
    protected void initArmor() {
        this.modelLeggings = new ModelBiped(0.5F);
        this.modelArmor = new ModelBiped(1.0F);
    }

    protected void setModelPartVisible(ModelBiped par0, int par1) {
        this.setModelVisible(par0);
        switch (par1) {
            case 1:
                par0.bipedRightLeg.showModel = true;
                par0.bipedLeftLeg.showModel = true;
                break;
            case 2:
                par0.bipedBody.showModel = true;
                par0.bipedRightLeg.showModel = true;
                par0.bipedLeftLeg.showModel = true;
                break;
            case 3:
                par0.bipedBody.showModel = true;
                par0.bipedRightArm.showModel = true;
                par0.bipedLeftArm.showModel = true;
                break;
            case 4:
                par0.bipedHead.showModel = true;
                par0.bipedHeadwear.showModel = true;
        }
    }

    protected void setModelVisible(ModelBiped par0) {
        par0.setInvisible(false);
    }
}
