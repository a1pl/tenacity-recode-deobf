package dev.tenacity;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class C17 extends ModelBase {
    private final ResourceLocation f67 = new ResourceLocation("Tenacity/Models/wings.png");
    private final ModelRenderer f68;
    private final ModelRenderer f69;

    public C17() {
        this.setTextureOffset("wing.bone", 0, 0);
        this.setTextureOffset("wing.skin", -10, 8);
        this.setTextureOffset("wingtip.bone", 0, 5);
        this.setTextureOffset("wingtip.skin", -10, 18);
        (this.f69 = new ModelRenderer(this, "wing")).setTextureSize(30, 30);
        this.f69.setRotationPoint(-2.0F, 0.0F, 0.0F);
        this.f69.addBox("bone", -10.0F, -1.0F, -1.0F, 10, 2, 2);
        this.f69.addBox("skin", -10.0F, 0.0F, 0.5F, 10, 0, 10);
        (this.f68 = new ModelRenderer(this, "wingtip")).setTextureSize(30, 30);
        this.f68.setRotationPoint(-10.0F, 0.0F, 0.0F);
        this.f68.addBox("bone", -10.0F, -0.5F, -0.5F, 10, 1, 1);
        this.f68.addBox("skin", -10.0F, 0.0F, 0.5F, 10, 0, 10);
        this.f69.addChild(this.f68);
    }

    public void renderWings(EntityPlayer par0, float par1, double par2, Color par3) {
        double var6 = this.m67(
            MathHelper.wrapAngleTo180_float(par0.prevRenderYawOffset),
            MathHelper.wrapAngleTo180_float(par0.renderYawOffset),
            par1
        );
        GL11.glPushMatrix();
        GL11.glScaled(-par2, -par2, par2);
        GL11.glRotated(var6 + 180.0, 0.0, 1.0, 0.0);
        GL11.glTranslated(0.0, C368.enabled ? -0.65 : -1.25 / par2, 0.0);
        GL11.glTranslated(0.0, 0.0, 0.2 / par2);
        if (par0.isSneaking()) {
            GL11.glTranslated(0.0, 0.125 / par2, 0.0);
        }

        C335.color(par3.getRGB());
        Minecraft.getMinecraft().getTextureManager().bindTexture(this.f67);

        for (int var8 = 0; var8 < 2; var8++) {
            GL11.glEnable(2884);
            float var9 = (float)(System.currentTimeMillis() % 1500L) / 1500.0F * MathHelper.PI * 2.0F;
            this.f69.rotateAngleX = -1.4F - (float)Math.cos(var9) * 0.2F;
            this.f69.rotateAngleY = 0.35F + (float)Math.sin(var9) * 0.4F;
            this.f69.rotateAngleZ = 0.35F;
            this.f68.rotateAngleZ = -((float)(Math.sin(var9 + 2.0F) + 0.5)) * 0.75F;
            this.f69.render(0.0625F);
            GL11.glScalef(-1.0F, 1.0F, 1.0F);
            if (var8 == 0) {
                GL11.glCullFace(1028);
            }
        }

        GL11.glCullFace(1029);
        GL11.glDisable(2884);
        GL11.glColor3f(1.0F, 1.0F, 1.0F);
        GL11.glPopMatrix();
    }

    private float m67(float par0, float par1, float par2) {
        float var4 = (par0 + (par1 - par0) * par2) % 360.0F;
        return var4 < 0.0F ? var4 + 360.0F : var4;
    }
}
