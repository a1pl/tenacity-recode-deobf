package net.minecraft.client.model;

import net.minecraft.client.renderer.WorldRenderer;

public class ModelBox {
    private PositionTextureVertex[] vertexPositions;
    private TexturedQuad[] quadList;
    public final float posX1;
    public final float posY1;
    public final float posZ1;
    public final float posX2;
    public final float posY2;
    public final float posZ2;
    public String boxName;

    public ModelBox(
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
        this(par0, par1, par2, par3, par4, par5, par6, par7, par8, par9, par0.mirror);
    }

    public ModelBox(
        ModelRenderer par0,
        int[][] par1,
        float par2,
        float par3,
        float par4,
        float par5,
        float par6,
        float par7,
        float par8,
        boolean par9
    ) {
        this.posX1 = par2;
        this.posY1 = par3;
        this.posZ1 = par4;
        this.posX2 = par2 + par5;
        this.posY2 = par3 + par6;
        this.posZ2 = par4 + par7;
        this.vertexPositions = new PositionTextureVertex[8];
        this.quadList = new TexturedQuad[6];
        float var11 = par2 + par5;
        float var12 = par3 + par6;
        float var13 = par4 + par7;
        par2 -= par8;
        par3 -= par8;
        par4 -= par8;
        var11 += par8;
        var12 += par8;
        var13 += par8;
        if (par9) {
            float var14 = var11;
            var11 = par2;
            par2 = var14;
        }

        PositionTextureVertex var32 = new PositionTextureVertex(par2, par3, par4, 0.0F, 0.0F);
        PositionTextureVertex var15 = new PositionTextureVertex(var11, par3, par4, 0.0F, 8.0F);
        PositionTextureVertex var16 = new PositionTextureVertex(var11, var12, par4, 8.0F, 8.0F);
        PositionTextureVertex var17 = new PositionTextureVertex(par2, var12, par4, 8.0F, 0.0F);
        PositionTextureVertex var18 = new PositionTextureVertex(par2, par3, var13, 0.0F, 0.0F);
        PositionTextureVertex var19 = new PositionTextureVertex(var11, par3, var13, 0.0F, 8.0F);
        PositionTextureVertex var20 = new PositionTextureVertex(var11, var12, var13, 8.0F, 8.0F);
        PositionTextureVertex var21 = new PositionTextureVertex(par2, var12, var13, 8.0F, 0.0F);
        this.vertexPositions[0] = var32;
        this.vertexPositions[1] = var15;
        this.vertexPositions[2] = var16;
        this.vertexPositions[3] = var17;
        this.vertexPositions[4] = var18;
        this.vertexPositions[5] = var19;
        this.vertexPositions[6] = var20;
        this.vertexPositions[7] = var21;
        this.quadList[0] = this.makeTexturedQuad(
            new PositionTextureVertex[]{var19, var15, var16, var20},
            par1[4],
            false,
            par0.textureWidth,
            par0.textureHeight
        );
        this.quadList[1] = this.makeTexturedQuad(
            new PositionTextureVertex[]{var32, var18, var21, var17},
            par1[5],
            false,
            par0.textureWidth,
            par0.textureHeight
        );
        this.quadList[2] = this.makeTexturedQuad(
            new PositionTextureVertex[]{var19, var18, var32, var15},
            par1[1],
            true,
            par0.textureWidth,
            par0.textureHeight
        );
        this.quadList[3] = this.makeTexturedQuad(
            new PositionTextureVertex[]{var16, var17, var21, var20},
            par1[0],
            true,
            par0.textureWidth,
            par0.textureHeight
        );
        this.quadList[4] = this.makeTexturedQuad(
            new PositionTextureVertex[]{var15, var32, var17, var16},
            par1[2],
            false,
            par0.textureWidth,
            par0.textureHeight
        );
        this.quadList[5] = this.makeTexturedQuad(
            new PositionTextureVertex[]{var18, var19, var20, var21},
            par1[3],
            false,
            par0.textureWidth,
            par0.textureHeight
        );
        if (par9) {
            for (TexturedQuad var25 : this.quadList) {
                var25.flipFace();
            }
        }
    }

    private TexturedQuad makeTexturedQuad(
        PositionTextureVertex[] par0, int[] par1, boolean par2, float par3, float par4
    ) {
        return par1 == null
            ? null
            : (
                par2
                    ? new TexturedQuad(par0, par1[2], par1[3], par1[0], par1[1], par3, par4)
                    : new TexturedQuad(par0, par1[0], par1[1], par1[2], par1[3], par3, par4)
            );
    }

    public ModelBox(
        ModelRenderer par0,
        int par1,
        int par2,
        float par3,
        float par4,
        float par5,
        int par6,
        int par7,
        int par8,
        float par9,
        boolean par10
    ) {
        this.posX1 = par3;
        this.posY1 = par4;
        this.posZ1 = par5;
        this.posX2 = par3 + par6;
        this.posY2 = par4 + par7;
        this.posZ2 = par5 + par8;
        this.vertexPositions = new PositionTextureVertex[8];
        this.quadList = new TexturedQuad[6];
        float var12 = par3 + par6;
        float var13 = par4 + par7;
        float var14 = par5 + par8;
        par3 -= par9;
        par4 -= par9;
        par5 -= par9;
        var12 += par9;
        var13 += par9;
        var14 += par9;
        if (par10) {
            float var15 = var12;
            var12 = par3;
            par3 = var15;
        }

        PositionTextureVertex var30 = new PositionTextureVertex(par3, par4, par5, 0.0F, 0.0F);
        PositionTextureVertex var16 = new PositionTextureVertex(var12, par4, par5, 0.0F, 8.0F);
        PositionTextureVertex var17 = new PositionTextureVertex(var12, var13, par5, 8.0F, 8.0F);
        PositionTextureVertex var18 = new PositionTextureVertex(par3, var13, par5, 8.0F, 0.0F);
        PositionTextureVertex var19 = new PositionTextureVertex(par3, par4, var14, 0.0F, 0.0F);
        PositionTextureVertex var20 = new PositionTextureVertex(var12, par4, var14, 0.0F, 8.0F);
        PositionTextureVertex var21 = new PositionTextureVertex(var12, var13, var14, 8.0F, 8.0F);
        PositionTextureVertex var22 = new PositionTextureVertex(par3, var13, var14, 8.0F, 0.0F);
        this.vertexPositions[0] = var30;
        this.vertexPositions[1] = var16;
        this.vertexPositions[2] = var17;
        this.vertexPositions[3] = var18;
        this.vertexPositions[4] = var19;
        this.vertexPositions[5] = var20;
        this.vertexPositions[6] = var21;
        this.vertexPositions[7] = var22;
        this.quadList[0] = new TexturedQuad(
            new PositionTextureVertex[]{var20, var16, var17, var21},
            par1 + par8 + par6,
            par2 + par8,
            par1 + par8 + par6 + par8,
            par2 + par8 + par7,
            par0.textureWidth,
            par0.textureHeight
        );
        this.quadList[1] = new TexturedQuad(
            new PositionTextureVertex[]{var30, var19, var22, var18},
            par1,
            par2 + par8,
            par1 + par8,
            par2 + par8 + par7,
            par0.textureWidth,
            par0.textureHeight
        );
        this.quadList[2] = new TexturedQuad(
            new PositionTextureVertex[]{var20, var19, var30, var16},
            par1 + par8,
            par2,
            par1 + par8 + par6,
            par2 + par8,
            par0.textureWidth,
            par0.textureHeight
        );
        this.quadList[3] = new TexturedQuad(
            new PositionTextureVertex[]{var17, var18, var22, var21},
            par1 + par8 + par6,
            par2 + par8,
            par1 + par8 + par6 + par6,
            par2,
            par0.textureWidth,
            par0.textureHeight
        );
        this.quadList[4] = new TexturedQuad(
            new PositionTextureVertex[]{var16, var30, var18, var17},
            par1 + par8,
            par2 + par8,
            par1 + par8 + par6,
            par2 + par8 + par7,
            par0.textureWidth,
            par0.textureHeight
        );
        this.quadList[5] = new TexturedQuad(
            new PositionTextureVertex[]{var19, var20, var21, var22},
            par1 + par8 + par6 + par8,
            par2 + par8,
            par1 + par8 + par6 + par8 + par6,
            par2 + par8 + par7,
            par0.textureWidth,
            par0.textureHeight
        );
        if (par10) {
            for (int var23 = 0; var23 < this.quadList.length; var23++) {
                this.quadList[var23].flipFace();
            }
        }
    }

    public void render(WorldRenderer par0, float par1) {
        for (int var3 = 0; var3 < this.quadList.length; var3++) {
            TexturedQuad var4 = this.quadList[var3];
            if (var4 != null) {
                var4.draw(par0, par1);
            }
        }
    }

    public ModelBox setBoxName(String par0) {
        this.boxName = par0;
        return this;
    }
}
