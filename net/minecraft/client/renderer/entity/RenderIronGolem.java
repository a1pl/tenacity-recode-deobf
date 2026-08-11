package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelIronGolem;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.layers.LayerIronGolemFlower;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.util.ResourceLocation;

public class RenderIronGolem extends RenderLiving<EntityIronGolem> {
    private static final ResourceLocation ironGolemTextures = new ResourceLocation("textures/entity/iron_golem.png");

    public RenderIronGolem(RenderManager par0) {
        super(par0, new ModelIronGolem(), 0.5F);
        this.addLayer(new LayerIronGolemFlower(this));
    }

    protected ResourceLocation getEntityTexture(EntityIronGolem par0) {
        return ironGolemTextures;
    }

    protected void rotateCorpse(EntityIronGolem par0, float par1, float par2, float par3) {
        super.rotateCorpse(par0, par1, par2, par3);
        if (par0.limbSwingAmount >= 0.01) {
            float var5 = 13.0F;
            float var6 = par0.limbSwing - par0.limbSwingAmount * (1.0F - par3) + 6.0F;
            float var7 = (Math.abs(var6 % var5 - var5 * 0.5F) - var5 * 0.25F) / (var5 * 0.25F);
            GlStateManager.rotate(6.5F * var7, 0.0F, 0.0F, 1.0F);
        }
    }
}
