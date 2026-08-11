package net.optifine.model;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;

public class ModelSprite {
    private ModelRenderer modelRenderer = null;
    private int textureOffsetX = 0;
    private int textureOffsetY = 0;
    private float posX = 0.0F;
    private float posY = 0.0F;
    private float posZ = 0.0F;
    private int sizeX = 0;
    private int sizeY = 0;
    private int sizeZ = 0;
    private float sizeAdd = 0.0F;
    private float minU = 0.0F;
    private float minV = 0.0F;
    private float maxU = 0.0F;
    private float maxV = 0.0F;

    public ModelSprite(
        ModelRenderer par0,
        int par1,
        int par2,
        float par3,
        float par4,
        float par5,
        int par6,
        int par7,
        int par8,
        float par9
    ) {
        this.modelRenderer = par0;
        this.textureOffsetX = par1;
        this.textureOffsetY = par2;
        this.posX = par3;
        this.posY = par4;
        this.posZ = par5;
        this.sizeX = par6;
        this.sizeY = par7;
        this.sizeZ = par8;
        this.sizeAdd = par9;
        this.minU = par1 / par0.textureWidth;
        this.minV = par2 / par0.textureHeight;
        this.maxU = (par1 + par6) / par0.textureWidth;
        this.maxV = (par2 + par7) / par0.textureHeight;
    }

    public void render(Tessellator par0, float par1) {
        GlStateManager.translate(this.posX * par1, this.posY * par1, this.posZ * par1);
        float var3 = this.minU;
        float var4 = this.maxU;
        float var5 = this.minV;
        float var6 = this.maxV;
        if (this.modelRenderer.mirror) {
            var3 = this.maxU;
            var4 = this.minU;
        }

        if (this.modelRenderer.mirrorV) {
            var5 = this.maxV;
            var6 = this.minV;
        }

        renderItemIn2D(
            par0,
            var3,
            var5,
            var4,
            var6,
            this.sizeX,
            this.sizeY,
            par1 * this.sizeZ,
            this.modelRenderer.textureWidth,
            this.modelRenderer.textureHeight
        );
        GlStateManager.translate(-this.posX * par1, -this.posY * par1, -this.posZ * par1);
    }

    public static void renderItemIn2D(
        Tessellator par0,
        float par1,
        float par2,
        float par3,
        float par4,
        int par5,
        int par6,
        float par7,
        float par8,
        float par9
    ) {
        if (par7 < 6.25E-4F) {
            par7 = 6.25E-4F;
        }

        float var10 = par3 - par1;
        float var11 = par4 - par2;
        double var12 = MathHelper.abs(var10) * (par8 / 16.0F);
        double var14 = MathHelper.abs(var11) * (par9 / 16.0F);
        WorldRenderer var16 = par0.getWorldRenderer();
        GL11.glNormal3f(0.0F, 0.0F, -1.0F);
        var16.begin(7, DefaultVertexFormats.POSITION_TEX);
        var16.pos(0.0, var14, 0.0).tex(par1, par4).endVertex();
        var16.pos(var12, var14, 0.0).tex(par3, par4).endVertex();
        var16.pos(var12, 0.0, 0.0).tex(par3, par2).endVertex();
        var16.pos(0.0, 0.0, 0.0).tex(par1, par2).endVertex();
        par0.draw();
        GL11.glNormal3f(0.0F, 0.0F, 1.0F);
        var16.begin(7, DefaultVertexFormats.POSITION_TEX);
        var16.pos(0.0, 0.0, par7).tex(par1, par2).endVertex();
        var16.pos(var12, 0.0, par7).tex(par3, par2).endVertex();
        var16.pos(var12, var14, par7).tex(par3, par4).endVertex();
        var16.pos(0.0, var14, par7).tex(par1, par4).endVertex();
        par0.draw();
        float var17 = 0.5F * var10 / par5;
        float var18 = 0.5F * var11 / par6;
        GL11.glNormal3f(-1.0F, 0.0F, 0.0F);
        var16.begin(7, DefaultVertexFormats.POSITION_TEX);

        for (int var19 = 0; var19 < par5; var19++) {
            float var20 = (float)var19 / par5;
            float var21 = par1 + var10 * var20 + var17;
            var16.pos(var20 * var12, var14, par7).tex(var21, par4).endVertex();
            var16.pos(var20 * var12, var14, 0.0).tex(var21, par4).endVertex();
            var16.pos(var20 * var12, 0.0, 0.0).tex(var21, par2).endVertex();
            var16.pos(var20 * var12, 0.0, par7).tex(var21, par2).endVertex();
        }

        par0.draw();
        GL11.glNormal3f(1.0F, 0.0F, 0.0F);
        var16.begin(7, DefaultVertexFormats.POSITION_TEX);

        for (int var23 = 0; var23 < par5; var23++) {
            float var26 = (float)var23 / par5;
            float var29 = par1 + var10 * var26 + var17;
            float var22 = var26 + 1.0F / par5;
            var16.pos(var22 * var12, 0.0, par7).tex(var29, par2).endVertex();
            var16.pos(var22 * var12, 0.0, 0.0).tex(var29, par2).endVertex();
            var16.pos(var22 * var12, var14, 0.0).tex(var29, par4).endVertex();
            var16.pos(var22 * var12, var14, par7).tex(var29, par4).endVertex();
        }

        par0.draw();
        GL11.glNormal3f(0.0F, 1.0F, 0.0F);
        var16.begin(7, DefaultVertexFormats.POSITION_TEX);

        for (int var24 = 0; var24 < par6; var24++) {
            float var27 = (float)var24 / par6;
            float var30 = par2 + var11 * var27 + var18;
            float var32 = var27 + 1.0F / par6;
            var16.pos(0.0, var32 * var14, par7).tex(par1, var30).endVertex();
            var16.pos(var12, var32 * var14, par7).tex(par3, var30).endVertex();
            var16.pos(var12, var32 * var14, 0.0).tex(par3, var30).endVertex();
            var16.pos(0.0, var32 * var14, 0.0).tex(par1, var30).endVertex();
        }

        par0.draw();
        GL11.glNormal3f(0.0F, -1.0F, 0.0F);
        var16.begin(7, DefaultVertexFormats.POSITION_TEX);

        for (int var25 = 0; var25 < par6; var25++) {
            float var28 = (float)var25 / par6;
            float var31 = par2 + var11 * var28 + var18;
            var16.pos(var12, var28 * var14, par7).tex(par3, var31).endVertex();
            var16.pos(0.0, var28 * var14, par7).tex(par1, var31).endVertex();
            var16.pos(0.0, var28 * var14, 0.0).tex(par1, var31).endVertex();
            var16.pos(var12, var28 * var14, 0.0).tex(par3, var31).endVertex();
        }

        par0.draw();
    }
}
