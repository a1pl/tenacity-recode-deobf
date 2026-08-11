package net.minecraft.client.renderer.tileentity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelEnderCrystal;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class RenderEnderCrystal extends Render<EntityEnderCrystal> {
    private static final ResourceLocation enderCrystalTextures = new ResourceLocation(
        "textures/entity/endercrystal/endercrystal.png"
    );
    private ModelBase modelEnderCrystal = new ModelEnderCrystal(0.0F, true);

    public RenderEnderCrystal(RenderManager par0) {
        super(par0);
        this.shadowSize = 0.5F;
    }

    public void doRender(EntityEnderCrystal par0, double par1, double par2, double par3, float par4, float par5) {
        float var10 = par0.innerRotation + par5;
        GlStateManager.pushMatrix();
        GlStateManager.translate((float)par1, (float)par3, (float)par5);
        this.bindTexture(enderCrystalTextures);
        float var11 = MathHelper.sin(var10 * 0.2F) / 2.0F + 0.5F;
        var11 = var11 * var11 + var11;
        this.modelEnderCrystal.render(par0, 0.0F, var10 * 3.0F, var11 * 0.2F, 0.0F, 0.0F, 0.0625F);
        GlStateManager.popMatrix();
        super.doRender(par0, par1, par3, (double)par5, par4, par5);
    }

    protected ResourceLocation getEntityTexture(EntityEnderCrystal par0) {
        return enderCrystalTextures;
    }
}
