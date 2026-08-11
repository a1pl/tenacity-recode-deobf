package net.minecraft.client.renderer.block.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.src.Config;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import net.minecraftforge.client.model.pipeline.IVertexProducer;
import net.optifine.model.QuadBounds;

public class BakedQuad implements IVertexProducer {
    protected int[] vertexData;
    protected final int tintIndex;
    protected EnumFacing face;
    protected TextureAtlasSprite sprite;
    private int[] vertexDataSingle = null;
    private QuadBounds quadBounds;
    private boolean quadEmissiveChecked;
    private BakedQuad quadEmissive;

    public BakedQuad(int[] par0, int par1, EnumFacing par2, TextureAtlasSprite par3) {
        this.vertexData = par0;
        this.tintIndex = par1;
        this.face = par2;
        this.sprite = par3;
        this.fixVertexData();
    }

    public BakedQuad(int[] par0, int par1, EnumFacing par2) {
        this.vertexData = par0;
        this.tintIndex = par1;
        this.face = par2;
        this.fixVertexData();
    }

    public TextureAtlasSprite getSprite() {
        if (this.sprite == null) {
            this.sprite = getSpriteByUv(this.getVertexData());
        }

        return this.sprite;
    }

    public int[] getVertexData() {
        this.fixVertexData();
        return this.vertexData;
    }

    public void setVertexData(int[] par0) {
        this.vertexData = par0;
        this.vertexDataSingle = null;
    }

    public boolean hasTintIndex() {
        return this.tintIndex != -1;
    }

    public int getTintIndex() {
        return this.tintIndex;
    }

    public EnumFacing getFace() {
        if (this.face == null) {
            this.face = FaceBakery.getFacingFromVertexData(this.getVertexData());
        }

        return this.face;
    }

    public int[] getVertexDataSingle() {
        if (this.vertexDataSingle == null) {
            this.vertexDataSingle = makeVertexDataSingle(this.getVertexData(), this.getSprite());
        }

        return this.vertexDataSingle;
    }

    private static int[] makeVertexDataSingle(int[] par0, TextureAtlasSprite par1) {
        int[] var2 = (int[])par0.clone();
        int var3 = var2.length / 4;

        for (int var4 = 0; var4 < 4; var4++) {
            int var5 = var4 * var3;
            float var6 = Float.intBitsToFloat(var2[var5 + 4]);
            float var7 = Float.intBitsToFloat(var2[var5 + 4 + 1]);
            float var8 = par1.toSingleU(var6);
            float var9 = par1.toSingleV(var7);
            var2[var5 + 4] = Float.floatToRawIntBits(var8);
            var2[var5 + 4 + 1] = Float.floatToRawIntBits(var9);
        }

        return var2;
    }

    @Override
    public void pipe(IVertexConsumer par0) {
    }

    private static TextureAtlasSprite getSpriteByUv(int[] par0) {
        float var1 = 1.0F;
        float var2 = 1.0F;
        float var3 = 0.0F;
        float var4 = 0.0F;
        int var5 = par0.length / 4;

        for (int var6 = 0; var6 < 4; var6++) {
            int var7 = var6 * var5;
            float var8 = Float.intBitsToFloat(par0[var7 + 4]);
            float var9 = Float.intBitsToFloat(par0[var7 + 4 + 1]);
            var1 = Math.min(var1, var8);
            var2 = Math.min(var2, var9);
            var3 = Math.max(var3, var8);
            var4 = Math.max(var4, var9);
        }

        float var10 = (var1 + var3) / 2.0F;
        float var11 = (var2 + var4) / 2.0F;
        return Minecraft.getMinecraft().getTextureMapBlocks().getIconByUV(var10, var11);
    }

    protected void fixVertexData() {
        if (Config.isShaders()) {
            if (this.vertexData.length == 28) {
                this.vertexData = expandVertexData(this.vertexData);
            }
        } else if (this.vertexData.length == 56) {
            this.vertexData = compactVertexData(this.vertexData);
        }
    }

    private static int[] expandVertexData(int[] par0) {
        int var1 = par0.length / 4;
        int var2 = var1 * 2;
        int[] var3 = new int[var2 * 4];

        for (int var4 = 0; var4 < 4; var4++) {
            System.arraycopy(par0, var4 * var1, var3, var4 * var2, var1);
        }

        return var3;
    }

    private static int[] compactVertexData(int[] par0) {
        int var1 = par0.length / 4;
        int var2 = var1 / 2;
        int[] var3 = new int[var2 * 4];

        for (int var4 = 0; var4 < 4; var4++) {
            System.arraycopy(par0, var4 * var1, var3, var4 * var2, var2);
        }

        return var3;
    }

    public QuadBounds getQuadBounds() {
        if (this.quadBounds == null) {
            this.quadBounds = new QuadBounds(this.getVertexData());
        }

        return this.quadBounds;
    }

    public float getMidX() {
        QuadBounds var1 = this.getQuadBounds();
        return (var1.getMaxX() + var1.getMinX()) / 2.0F;
    }

    public double getMidY() {
        QuadBounds var1 = this.getQuadBounds();
        return (var1.getMaxY() + var1.getMinY()) / 2.0F;
    }

    public double getMidZ() {
        QuadBounds var1 = this.getQuadBounds();
        return (var1.getMaxZ() + var1.getMinZ()) / 2.0F;
    }

    public boolean isFaceQuad() {
        QuadBounds var1 = this.getQuadBounds();
        return var1.isFaceQuad(this.face);
    }

    public boolean isFullQuad() {
        QuadBounds var1 = this.getQuadBounds();
        return var1.isFullQuad(this.face);
    }

    public boolean isFullFaceQuad() {
        return this.isFullQuad() && this.isFaceQuad();
    }

    public BakedQuad getQuadEmissive() {
        if (this.quadEmissiveChecked) {
            return this.quadEmissive;
        }

        if (this.quadEmissive == null && this.sprite != null && this.sprite.spriteEmissive != null) {
            this.quadEmissive = new BreakingFour(this, this.sprite.spriteEmissive);
        }

        this.quadEmissiveChecked = true;
        return this.quadEmissive;
    }

    @Override
    public String toString() {
        return "vertex: "
            + this.vertexData.length / 7
            + ", tint: "
            + this.tintIndex
            + ", facing: "
            + this.face
            + ", sprite: "
            + this.sprite;
    }
}
