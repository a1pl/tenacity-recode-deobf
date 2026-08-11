package net.minecraft.client.model;

import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.src.Config;
import net.minecraft.util.Vec3;
import net.optifine.shaders.SVertexFormat;

public class TexturedQuad {
    public PositionTextureVertex[] vertexPositions;
    public int nVertices;
    private boolean invertNormal;

    public TexturedQuad(PositionTextureVertex[] par0) {
        this.vertexPositions = par0;
        this.nVertices = par0.length;
    }

    public TexturedQuad(PositionTextureVertex[] par0, int par1, int par2, int par3, int par4, float par5, float par6) {
        this(par0);
        float var8 = 0.0F / par5;
        float var9 = 0.0F / par6;
        par0[0] = par0[0].setTexturePosition(par3 / par5 - var8, par2 / par6 + var9);
        par0[1] = par0[1].setTexturePosition(par1 / par5 + var8, par2 / par6 + var9);
        par0[2] = par0[2].setTexturePosition(par1 / par5 + var8, par4 / par6 - var9);
        par0[3] = par0[3].setTexturePosition(par3 / par5 - var8, par4 / par6 - var9);
    }

    public void flipFace() {
        PositionTextureVertex[] var1 = new PositionTextureVertex[this.vertexPositions.length];

        for (int var2 = 0; var2 < this.vertexPositions.length; var2++) {
            var1[var2] = this.vertexPositions[this.vertexPositions.length - var2 - 1];
        }

        this.vertexPositions = var1;
    }

    public void draw(WorldRenderer par0, float par1) {
        Vec3 var3 = this.vertexPositions[1].vector3D.subtractReverse(this.vertexPositions[0].vector3D);
        Vec3 var4 = this.vertexPositions[1].vector3D.subtractReverse(this.vertexPositions[2].vector3D);
        Vec3 var5 = var4.crossProduct(var3).normalize();
        float var6 = (float)var5.xCoord;
        float var7 = (float)var5.yCoord;
        float var8 = (float)var5.zCoord;
        if (this.invertNormal) {
            var6 = -var6;
            var7 = -var7;
            var8 = -var8;
        }

        if (Config.isShaders()) {
            par0.begin(7, SVertexFormat.defVertexFormatTextured);
        } else {
            par0.begin(7, DefaultVertexFormats.OLDMODEL_POSITION_TEX_NORMAL);
        }

        for (int var9 = 0; var9 < 4; var9++) {
            PositionTextureVertex var10 = this.vertexPositions[var9];
            par0.pos(var10.vector3D.xCoord * par1, var10.vector3D.yCoord * par1, var10.vector3D.zCoord * par1)
                .tex(var10.texturePositionX, var10.texturePositionY)
                .normal(var6, var7, var8)
                .endVertex();
        }

        Tessellator.getInstance().draw();
    }
}
