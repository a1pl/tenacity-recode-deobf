package net.minecraft.client.renderer;

import dev.tenacity.module.impl.render.XRay;
import dev.tenacity.utils.render.ColorUtil;
import com.google.common.primitives.Floats;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Comparator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.MathHelper;
import net.optifine.SmartAnimations;
import net.optifine.render.RenderEnv;
import net.optifine.shaders.SVertexBuilder;
import net.optifine.util.TextureUtils;
import org.apache.logging.log4j.LogManager;
import org.lwjgl.opengl.GL11;

public class WorldRenderer {
    private ByteBuffer byteBuffer;
    public IntBuffer rawIntBuffer;
    private ShortBuffer rawShortBuffer;
    public FloatBuffer rawFloatBuffer;
    public int vertexCount;
    private VertexFormatElement vertexFormatElement;
    private int vertexFormatIndex;
    private boolean noColor;
    public int drawMode;
    private double xOffset;
    private double yOffset;
    private double zOffset;
    private VertexFormat vertexFormat;
    private boolean isDrawing;
    private EnumWorldBlockLayer blockLayer = null;
    private boolean[] drawnIcons = new boolean[256];
    private TextureAtlasSprite[] quadSprites = null;
    private TextureAtlasSprite[] quadSpritesPrev = null;
    private TextureAtlasSprite quadSprite = null;
    public SVertexBuilder sVertexBuilder;
    public RenderEnv renderEnv = null;
    public BitSet animatedSprites = null;
    public BitSet animatedSpritesCached = new BitSet();
    private boolean modeTriangles = false;
    private ByteBuffer byteBufferTriangles;

    public WorldRenderer(int par0) {
        this.byteBuffer = GLAllocation.createDirectByteBuffer(par0 * 4);
        this.rawIntBuffer = this.byteBuffer.asIntBuffer();
        this.rawShortBuffer = this.byteBuffer.asShortBuffer();
        this.rawFloatBuffer = this.byteBuffer.asFloatBuffer();
        SVertexBuilder.initVertexBuilder(this);
    }

    private void growBuffer(int par0) {
        if (par0 > this.rawIntBuffer.remaining()) {
            int var2 = this.byteBuffer.capacity();
            int var3 = var2 % 2097152;
            int var4 = var3 + (((this.rawIntBuffer.position() + par0) * 4 - var3) / 2097152 + 1) * 2097152;
            LogManager.getLogger()
                .warn("Needed to grow BufferBuilder buffer: Old size " + var2 + " bytes, new size " + var4 + " bytes.");
            int var5 = this.rawIntBuffer.position();
            ByteBuffer var6 = GLAllocation.createDirectByteBuffer(var4);
            ((Buffer)this.byteBuffer).position(0);
            var6.put(this.byteBuffer);
            ((Buffer)var6).rewind();
            this.byteBuffer = var6;
            this.rawFloatBuffer = this.byteBuffer.asFloatBuffer();
            this.rawIntBuffer = this.byteBuffer.asIntBuffer();
            ((Buffer)this.rawIntBuffer).position(var5);
            this.rawShortBuffer = this.byteBuffer.asShortBuffer();
            ((Buffer)this.rawShortBuffer).position(var5 << 1);
            if (this.quadSprites != null) {
                TextureAtlasSprite[] var7 = this.quadSprites;
                int var8 = this.getBufferQuadSize();
                this.quadSprites = new TextureAtlasSprite[var8];
                System.arraycopy(var7, 0, this.quadSprites, 0, Math.min(var7.length, this.quadSprites.length));
                this.quadSpritesPrev = null;
            }
        }
    }

    public void sortVertexData(float par0, float par1, float par2) {
        int var4 = this.vertexCount / 4;
        final float[] var5 = new float[var4];

        for (int var6 = 0; var6 < var4; var6++) {
            var5[var6] = getDistanceSq(
                this.rawFloatBuffer,
                (float)(par0 + this.xOffset),
                (float)(par1 + this.yOffset),
                (float)(par2 + this.zOffset),
                this.vertexFormat.getIntegerSize(),
                var6 * this.vertexFormat.getNextOffset()
            );
        }

        Integer[] var15 = new Integer[var4];

        for (int var7 = 0; var7 < var15.length; var7++) {
            var15[var7] = var7;
        }

        Arrays.sort(var15, new Comparator<Integer>() {
            public int compare(Integer par0, Integer par1x) {
                return Floats.compare(var5[par1x], var5[par0]);
            }
        });
        BitSet var16 = new BitSet();
        int var8 = this.vertexFormat.getNextOffset();
        int[] var9 = new int[var8];

        for (int var17 = 0; (var17 = var16.nextClearBit(var17)) < var15.length; var17++) {
            int var11 = var15[var17];
            if (var11 != var17) {
                ((Buffer)this.rawIntBuffer).limit(var11 * var8 + var8);
                ((Buffer)this.rawIntBuffer).position(var11 * var8);
                this.rawIntBuffer.get(var9);
                int var12 = var11;

                for (int var13 = var15[var11]; var12 != var17; var13 = var15[var13]) {
                    ((Buffer)this.rawIntBuffer).limit(var13 * var8 + var8);
                    ((Buffer)this.rawIntBuffer).position(var13 * var8);
                    IntBuffer var14 = this.rawIntBuffer.slice();
                    ((Buffer)this.rawIntBuffer).limit(var12 * var8 + var8);
                    ((Buffer)this.rawIntBuffer).position(var12 * var8);
                    this.rawIntBuffer.put(var14);
                    var16.set(var12);
                    var12 = var13;
                }

                ((Buffer)this.rawIntBuffer).limit(var17 * var8 + var8);
                ((Buffer)this.rawIntBuffer).position(var17 * var8);
                this.rawIntBuffer.put(var9);
            }

            var16.set(var17);
        }

        ((Buffer)this.rawIntBuffer).limit(this.rawIntBuffer.capacity());
        ((Buffer)this.rawIntBuffer).position(this.getBufferSize());
        if (this.quadSprites != null) {
            TextureAtlasSprite[] var18 = new TextureAtlasSprite[this.vertexCount / 4];
            int var19 = this.vertexFormat.getNextOffset() / 4 * 4;

            for (int var20 = 0; var20 < var15.length; var20++) {
                int var21 = var15[var20];
                var18[var20] = this.quadSprites[var21];
            }

            System.arraycopy(var18, 0, this.quadSprites, 0, var18.length);
        }
    }

    public WorldRenderer.State getVertexState() {
        ((Buffer)this.rawIntBuffer).rewind();
        int var1 = this.getBufferSize();
        ((Buffer)this.rawIntBuffer).limit(var1);
        int[] var2 = new int[var1];
        this.rawIntBuffer.get(var2);
        ((Buffer)this.rawIntBuffer).limit(this.rawIntBuffer.capacity());
        ((Buffer)this.rawIntBuffer).position(var1);
        TextureAtlasSprite[] var3 = null;
        if (this.quadSprites != null) {
            int var4 = this.vertexCount / 4;
            var3 = new TextureAtlasSprite[var4];
            System.arraycopy(this.quadSprites, 0, var3, 0, var4);
        }

        return new WorldRenderer.State(var2, new VertexFormat(this.vertexFormat), var3);
    }

    public int getBufferSize() {
        return this.vertexCount * this.vertexFormat.getIntegerSize();
    }

    private static float getDistanceSq(FloatBuffer par0, float par1, float par2, float par3, int par4, int par5) {
        float var6 = par0.get(par5 + par4 * 0 + 0);
        float var7 = par0.get(par5 + par4 * 0 + 1);
        float var8 = par0.get(par5 + par4 * 0 + 2);
        float var9 = par0.get(par5 + par4 * 1 + 0);
        float var10 = par0.get(par5 + par4 * 1 + 1);
        float var11 = par0.get(par5 + par4 * 1 + 2);
        float var12 = par0.get(par5 + par4 * 2 + 0);
        float var13 = par0.get(par5 + par4 * 2 + 1);
        float var14 = par0.get(par5 + par4 * 2 + 2);
        float var15 = par0.get(par5 + par4 * 3 + 0);
        float var16 = par0.get(par5 + par4 * 3 + 1);
        float var17 = par0.get(par5 + par4 * 3 + 2);
        float var18 = (var6 + var9 + var12 + var15) * 0.25F - par1;
        float var19 = (var7 + var10 + var13 + var16) * 0.25F - par2;
        float var20 = (var8 + var11 + var14 + var17) * 0.25F - par3;
        return var18 * var18 + var19 * var19 + var20 * var20;
    }

    public void setVertexState(WorldRenderer.State par0) {
        ((Buffer)this.rawIntBuffer).clear();
        this.growBuffer(par0.getRawBuffer().length);
        this.rawIntBuffer.put(par0.getRawBuffer());
        this.vertexCount = par0.getVertexCount();
        this.vertexFormat = new VertexFormat(par0.getVertexFormat());
        if (par0.stateQuadSprites != null) {
            if (this.quadSprites == null) {
                this.quadSprites = this.quadSpritesPrev;
            }

            if (this.quadSprites == null || this.quadSprites.length < this.getBufferQuadSize()) {
                this.quadSprites = new TextureAtlasSprite[this.getBufferQuadSize()];
            }

            TextureAtlasSprite[] var2 = par0.stateQuadSprites;
            System.arraycopy(var2, 0, this.quadSprites, 0, var2.length);
        } else {
            if (this.quadSprites != null) {
                this.quadSpritesPrev = this.quadSprites;
            }

            this.quadSprites = null;
        }
    }

    public void reset() {
        this.vertexCount = 0;
        this.vertexFormatElement = null;
        this.vertexFormatIndex = 0;
        this.quadSprite = null;
        if (SmartAnimations.isActive()) {
            if (this.animatedSprites == null) {
                this.animatedSprites = this.animatedSpritesCached;
            }

            this.animatedSprites.clear();
        } else if (this.animatedSprites != null) {
            this.animatedSprites = null;
        }

        this.modeTriangles = false;
    }

    public void begin(int par0, VertexFormat par1) {
        if (this.isDrawing) {
            throw new IllegalStateException("Already building!");
        }

        this.isDrawing = true;
        this.reset();
        this.drawMode = par0;
        this.vertexFormat = par1;
        this.vertexFormatElement = par1.getElement(this.vertexFormatIndex);
        this.noColor = false;
        ((Buffer)this.byteBuffer).limit(this.byteBuffer.capacity());
        if (Config.isShaders()) {
            SVertexBuilder.endSetVertexFormat(this);
        }

        if (Config.isMultiTexture()) {
            if (this.blockLayer != null) {
                if (this.quadSprites == null) {
                    this.quadSprites = this.quadSpritesPrev;
                }

                if (this.quadSprites == null || this.quadSprites.length < this.getBufferQuadSize()) {
                    this.quadSprites = new TextureAtlasSprite[this.getBufferQuadSize()];
                }
            }
        } else {
            if (this.quadSprites != null) {
                this.quadSpritesPrev = this.quadSprites;
            }

            this.quadSprites = null;
        }
    }

    public WorldRenderer tex(double par0, double par1) {
        if (this.quadSprite != null && this.quadSprites != null) {
            par0 = this.quadSprite.toSingleU((float)par0);
            par1 = this.quadSprite.toSingleV((float)par1);
            this.quadSprites[this.vertexCount / 4] = this.quadSprite;
        }

        int var5 = this.vertexCount * this.vertexFormat.getNextOffset()
            + this.vertexFormat.getOffset(this.vertexFormatIndex);
        switch (this.vertexFormatElement.getType()) {
            case FLOAT:
                this.byteBuffer.putFloat(var5, (float)par0);
                this.byteBuffer.putFloat(var5 + 4, (float)par1);
                break;
            case UINT:
            case INT:
                this.byteBuffer.putInt(var5, (int)par0);
                this.byteBuffer.putInt(var5 + 4, (int)par1);
                break;
            case USHORT:
            case SHORT:
                this.byteBuffer.putShort(var5, (short)par1);
                this.byteBuffer.putShort(var5 + 2, (short)par0);
                break;
            case UBYTE:
            case BYTE:
                this.byteBuffer.put(var5, (byte)par1);
                this.byteBuffer.put(var5 + 1, (byte)par0);
        }

        this.nextVertexFormatIndex();
        return this;
    }

    public WorldRenderer lightmap(int par0, int par1) {
        int var3 = this.vertexCount * this.vertexFormat.getNextOffset()
            + this.vertexFormat.getOffset(this.vertexFormatIndex);
        switch (this.vertexFormatElement.getType()) {
            case FLOAT:
                this.byteBuffer.putFloat(var3, par0);
                this.byteBuffer.putFloat(var3 + 4, par1);
                break;
            case UINT:
            case INT:
                this.byteBuffer.putInt(var3, par0);
                this.byteBuffer.putInt(var3 + 4, par1);
                break;
            case USHORT:
            case SHORT:
                this.byteBuffer.putShort(var3, (short)par1);
                this.byteBuffer.putShort(var3 + 2, (short)par0);
                break;
            case UBYTE:
            case BYTE:
                this.byteBuffer.put(var3, (byte)par1);
                this.byteBuffer.put(var3 + 1, (byte)par0);
        }

        this.nextVertexFormatIndex();
        return this;
    }

    public void putBrightness4(int par0, int par1, int par2, int par3) {
        int var5 = (this.vertexCount - 4) * this.vertexFormat.getIntegerSize()
            + this.vertexFormat.getUvOffsetById(1) / 4;
        int var6 = this.vertexFormat.getNextOffset() >> 2;
        this.rawIntBuffer.put(var5, par0);
        this.rawIntBuffer.put(var5 + var6, par1);
        this.rawIntBuffer.put(var5 + var6 * 2, par2);
        this.rawIntBuffer.put(var5 + var6 * 3, par3);
    }

    public void putPosition(double par0, double par1, double par2) {
        int var7 = this.vertexFormat.getIntegerSize();
        int var8 = (this.vertexCount - 4) * var7;

        for (int var9 = 0; var9 < 4; var9++) {
            int var10 = var8 + var9 * var7;
            int var11 = var10 + 1;
            int var12 = var11 + 1;
            this.rawIntBuffer
                .put(
                    var10,
                    Float.floatToRawIntBits(
                        (float)(par0 + this.xOffset) + Float.intBitsToFloat(this.rawIntBuffer.get(var10))
                    )
                );
            this.rawIntBuffer
                .put(
                    var11,
                    Float.floatToRawIntBits(
                        (float)(par2 + this.yOffset) + Float.intBitsToFloat(this.rawIntBuffer.get(var11))
                    )
                );
            this.rawIntBuffer
                .put(
                    var12,
                    Float.floatToRawIntBits(
                        (float)(par2 + this.zOffset) + Float.intBitsToFloat(this.rawIntBuffer.get(var12))
                    )
                );
        }
    }

    public int getColorIndex(int par0) {
        return ((this.vertexCount - par0) * this.vertexFormat.getNextOffset() + this.vertexFormat.getColorOffset()) / 4;
    }

    public void putColorMultiplier(float par0, float par1, float par2, int par3) {
        int var5 = this.getColorIndex(par3);
        int var6 = -1;
        if (!this.noColor) {
            var6 = this.rawIntBuffer.get(var5);
            if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
                int var7 = (int)((var6 & 0xFF) * par0);
                int var8 = (int)((var6 >> 8 & 0xFF) * par1);
                int var9 = (int)((var6 >> 16 & 0xFF) * par2);
                var6 &= -16777216;
                var6 = var6 | var9 << 16 | var8 << 8 | var7;
            } else {
                int var13 = (int)((var6 >> 24 & 0xFF) * par0);
                int var14 = (int)((var6 >> 16 & 0xFF) * par1);
                int var15 = (int)((var6 >> 8 & 0xFF) * par2);
                var6 &= 255;
                var6 = var6 | var13 << 24 | var14 << 16 | var15 << 8;
            }
        }

        if (XRay.enabled) {
            var6 = ColorUtil.applyOpacity(var6, XRay.opacity.getValue().intValue() / 255.0F);
        }

        this.rawIntBuffer.put(var5, var6);
    }

    private void putColor(int par0, int par1) {
        int var3 = this.getColorIndex(par1);
        int var4 = par0 >> 16 & 0xFF;
        int var5 = par0 >> 8 & 0xFF;
        int var6 = par0 & 0xFF;
        int var7 = par0 >> 24 & 0xFF;
        this.putColorRGBA(var3, var4, var5, var6, var7);
    }

    public void putColorRGB_F(float par0, float par1, float par2, int par3) {
        int var5 = this.getColorIndex(par3);
        int var6 = MathHelper.clamp_int((int)(par0 * 255.0F), 0, 255);
        int var7 = MathHelper.clamp_int((int)(par1 * 255.0F), 0, 255);
        int var8 = MathHelper.clamp_int((int)(par2 * 255.0F), 0, 255);
        this.putColorRGBA(var5, var6, var7, var8, 255);
    }

    public void putColorRGBA(int par0, int par1, int par2, int par3, int par4) {
        if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
            this.rawIntBuffer.put(par0, par4 << 24 | par3 << 16 | par2 << 8 | par1);
        } else {
            this.rawIntBuffer.put(par0, par1 << 24 | par2 << 16 | par3 << 8 | par4);
        }
    }

    public void noColor() {
        this.noColor = true;
    }

    public WorldRenderer color(float par0, float par1, float par2, float par3) {
        return this.color((int)(par0 * 255.0F), (int)(par1 * 255.0F), (int)(par2 * 255.0F), (int)(par3 * 255.0F));
    }

    public WorldRenderer color(int par0) {
        return this.color(par0 >> 16 & 0xFF, par0 >> 8 & 0xFF, par0 & 0xFF, par0 >> 24 & 0xFF);
    }

    public WorldRenderer color(int par0, int par1, int par2, int par3) {
        if (!this.noColor) {
            int var5 = this.vertexCount * this.vertexFormat.getNextOffset()
                + this.vertexFormat.getOffset(this.vertexFormatIndex);
            switch (this.vertexFormatElement.getType()) {
                case FLOAT:
                    this.byteBuffer.putFloat(var5, par0 / 255.0F);
                    this.byteBuffer.putFloat(var5 + 4, par1 / 255.0F);
                    this.byteBuffer.putFloat(var5 + 8, par2 / 255.0F);
                    this.byteBuffer.putFloat(var5 + 12, par3 / 255.0F);
                    break;
                case UINT:
                case INT:
                    this.byteBuffer.putFloat(var5, par0);
                    this.byteBuffer.putFloat(var5 + 4, par1);
                    this.byteBuffer.putFloat(var5 + 8, par2);
                    this.byteBuffer.putFloat(var5 + 12, par3);
                    break;
                case USHORT:
                case SHORT:
                    this.byteBuffer.putShort(var5, (short)par0);
                    this.byteBuffer.putShort(var5 + 2, (short)par1);
                    this.byteBuffer.putShort(var5 + 4, (short)par2);
                    this.byteBuffer.putShort(var5 + 6, (short)par3);
                    break;
                case UBYTE:
                case BYTE:
                    if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
                        this.byteBuffer.put(var5, (byte)par0);
                        this.byteBuffer.put(var5 + 1, (byte)par1);
                        this.byteBuffer.put(var5 + 2, (byte)par2);
                        this.byteBuffer.put(var5 + 3, (byte)par3);
                    } else {
                        this.byteBuffer.put(var5, (byte)par3);
                        this.byteBuffer.put(var5 + 1, (byte)par2);
                        this.byteBuffer.put(var5 + 2, (byte)par1);
                        this.byteBuffer.put(var5 + 3, (byte)par0);
                    }
            }

            this.nextVertexFormatIndex();
        }

        return this;
    }

    public void addVertexData(int[] par0) {
        if (Config.isShaders()) {
            SVertexBuilder.beginAddVertexData(this, par0);
        }

        this.growBuffer(par0.length);
        ((Buffer)this.rawIntBuffer).position(this.getBufferSize());
        this.rawIntBuffer.put(par0);
        this.vertexCount = this.vertexCount + par0.length / this.vertexFormat.getIntegerSize();
        if (Config.isShaders()) {
            SVertexBuilder.endAddVertexData(this);
        }
    }

    public void endVertex() {
        this.vertexCount++;
        this.growBuffer(this.vertexFormat.getIntegerSize());
        this.vertexFormatIndex = 0;
        this.vertexFormatElement = this.vertexFormat.getElement(this.vertexFormatIndex);
        if (Config.isShaders()) {
            SVertexBuilder.endAddVertex(this);
        }
    }

    public WorldRenderer pos(double par0, double par1, double par2) {
        if (Config.isShaders()) {
            SVertexBuilder.beginAddVertex(this);
        }

        int var7 = this.vertexCount * this.vertexFormat.getNextOffset()
            + this.vertexFormat.getOffset(this.vertexFormatIndex);
        switch (this.vertexFormatElement.getType()) {
            case FLOAT:
                this.byteBuffer.putFloat(var7, (float)(par0 + this.xOffset));
                this.byteBuffer.putFloat(var7 + 4, (float)(par2 + this.yOffset));
                this.byteBuffer.putFloat(var7 + 8, (float)(par2 + this.zOffset));
                break;
            case UINT:
            case INT:
                this.byteBuffer.putInt(var7, Float.floatToRawIntBits((float)(par0 + this.xOffset)));
                this.byteBuffer.putInt(var7 + 4, Float.floatToRawIntBits((float)(par2 + this.yOffset)));
                this.byteBuffer.putInt(var7 + 8, Float.floatToRawIntBits((float)(par2 + this.zOffset)));
                break;
            case USHORT:
            case SHORT:
                this.byteBuffer.putShort(var7, (short)(par0 + this.xOffset));
                this.byteBuffer.putShort(var7 + 2, (short)(par2 + this.yOffset));
                this.byteBuffer.putShort(var7 + 4, (short)(par2 + this.zOffset));
                break;
            case UBYTE:
            case BYTE:
                this.byteBuffer.put(var7, (byte)(par0 + this.xOffset));
                this.byteBuffer.put(var7 + 1, (byte)(par2 + this.yOffset));
                this.byteBuffer.put(var7 + 2, (byte)(par2 + this.zOffset));
        }

        this.nextVertexFormatIndex();
        return this;
    }

    public void putNormal(float par0, float par1, float par2) {
        int var4 = (byte)(par0 * 127.0F) & 255;
        int var5 = (byte)(par1 * 127.0F) & 255;
        int var6 = (byte)(par2 * 127.0F) & 255;
        int var7 = var4 | var5 << 8 | var6 << 16;
        int var8 = this.vertexFormat.getNextOffset() >> 2;
        int var9 = (this.vertexCount - 4) * var8 + this.vertexFormat.getNormalOffset() / 4;
        this.rawIntBuffer.put(var9, var7);
        this.rawIntBuffer.put(var9 + var8, var7);
        this.rawIntBuffer.put(var9 + var8 * 2, var7);
        this.rawIntBuffer.put(var9 + var8 * 3, var7);
    }

    private void nextVertexFormatIndex() {
        this.vertexFormatIndex++;
        this.vertexFormatIndex = this.vertexFormatIndex % this.vertexFormat.getElementCount();
        this.vertexFormatElement = this.vertexFormat.getElement(this.vertexFormatIndex);
        if (this.vertexFormatElement.getUsage() == VertexFormatElement.EnumUsage.PADDING) {
            this.nextVertexFormatIndex();
        }
    }

    public WorldRenderer normal(float par0, float par1, float par2) {
        int var4 = this.vertexCount * this.vertexFormat.getNextOffset()
            + this.vertexFormat.getOffset(this.vertexFormatIndex);
        switch (this.vertexFormatElement.getType()) {
            case FLOAT:
                this.byteBuffer.putFloat(var4, par0);
                this.byteBuffer.putFloat(var4 + 4, par1);
                this.byteBuffer.putFloat(var4 + 8, par2);
                break;
            case UINT:
            case INT:
                this.byteBuffer.putInt(var4, (int)par0);
                this.byteBuffer.putInt(var4 + 4, (int)par1);
                this.byteBuffer.putInt(var4 + 8, (int)par2);
                break;
            case USHORT:
            case SHORT:
                this.byteBuffer.putShort(var4, (short)((int)(par0 * 32767.0F) & 65535));
                this.byteBuffer.putShort(var4 + 2, (short)((int)(par1 * 32767.0F) & 65535));
                this.byteBuffer.putShort(var4 + 4, (short)((int)(par2 * 32767.0F) & 65535));
                break;
            case UBYTE:
            case BYTE:
                this.byteBuffer.put(var4, (byte)((int)(par0 * 127.0F) & 0xFF));
                this.byteBuffer.put(var4 + 1, (byte)((int)(par1 * 127.0F) & 0xFF));
                this.byteBuffer.put(var4 + 2, (byte)((int)(par2 * 127.0F) & 0xFF));
        }

        this.nextVertexFormatIndex();
        return this;
    }

    public void setTranslation(double par0, double par1, double par2) {
        this.xOffset = par0;
        this.yOffset = par2;
        this.zOffset = par2;
    }

    public void finishDrawing() {
        if (!this.isDrawing) {
            throw new IllegalStateException("Not building!");
        }

        this.isDrawing = false;
        ((Buffer)this.byteBuffer).position(0);
        ((Buffer)this.byteBuffer).limit(this.getBufferSize() * 4);
    }

    public ByteBuffer getByteBuffer() {
        return this.modeTriangles ? this.byteBufferTriangles : this.byteBuffer;
    }

    public VertexFormat getVertexFormat() {
        return this.vertexFormat;
    }

    public int getVertexCount() {
        return this.modeTriangles ? this.vertexCount / 4 * 6 : this.vertexCount;
    }

    public int getDrawMode() {
        return this.modeTriangles ? 4 : this.drawMode;
    }

    public void putColor4(int par0) {
        for (int var2 = 0; var2 < 4; var2++) {
            this.putColor(par0, var2 + 1);
        }
    }

    public void putColorRGB_F4(float par0, float par1, float par2) {
        for (int var4 = 0; var4 < 4; var4++) {
            this.putColorRGB_F(par0, par1, par2, var4 + 1);
        }
    }

    public void putSprite(TextureAtlasSprite par0) {
        if (this.animatedSprites != null && par0 != null && par0.getAnimationIndex() >= 0) {
            this.animatedSprites.set(par0.getAnimationIndex());
        }

        if (this.quadSprites != null) {
            int var2 = this.vertexCount / 4;
            this.quadSprites[var2 - 1] = par0;
        }
    }

    public void setSprite(TextureAtlasSprite par0) {
        if (this.animatedSprites != null && par0 != null && par0.getAnimationIndex() >= 0) {
            this.animatedSprites.set(par0.getAnimationIndex());
        }

        if (this.quadSprites != null) {
            this.quadSprite = par0;
        }
    }

    public boolean isMultiTexture() {
        return this.quadSprites != null;
    }

    public void drawMultiTexture() {
        if (this.quadSprites != null) {
            int var1 = Config.getMinecraft().getTextureMapBlocks().getCountRegisteredSprites();
            if (this.drawnIcons.length <= var1) {
                this.drawnIcons = new boolean[var1 + 1];
            }

            Arrays.fill(this.drawnIcons, false);
            int var2 = 0;
            int var3 = -1;
            int var4 = this.vertexCount / 4;

            for (int var5 = 0; var5 < var4; var5++) {
                TextureAtlasSprite var6 = this.quadSprites[var5];
                if (var6 != null) {
                    int var7 = var6.getIndexInMap();
                    if (!this.drawnIcons[var7]) {
                        if (var6 == TextureUtils.iconGrassSideOverlay) {
                            if (var3 < 0) {
                                var3 = var5;
                            }
                        } else {
                            var5 = this.drawForIcon(var6, var5) - 1;
                            var2++;
                            if (this.blockLayer != EnumWorldBlockLayer.TRANSLUCENT) {
                                this.drawnIcons[var7] = true;
                            }
                        }
                    }
                }
            }

            if (var3 >= 0) {
                this.drawForIcon(TextureUtils.iconGrassSideOverlay, var3);
                var2++;
            }

            if (var2 > 0) {
            }
        }
    }

    private int drawForIcon(TextureAtlasSprite par0, int par1) {
        GL11.glBindTexture(3553, par0.glSpriteTextureId);
        int var3 = -1;
        int var4 = -1;
        int var5 = this.vertexCount / 4;

        for (int var6 = par1; var6 < var5; var6++) {
            TextureAtlasSprite var7 = this.quadSprites[var6];
            if (var7 == par0) {
                if (var4 < 0) {
                    var4 = var6;
                }
            } else if (var4 >= 0) {
                this.draw(var4, var6);
                if (this.blockLayer == EnumWorldBlockLayer.TRANSLUCENT) {
                    return var6;
                }

                var4 = -1;
                if (var3 < 0) {
                    var3 = var6;
                }
            }
        }

        if (var4 >= 0) {
            this.draw(var4, var5);
        }

        if (var3 < 0) {
            var3 = var5;
        }

        return var3;
    }

    private void draw(int par0, int par1) {
        int var3 = par1 - par0;
        if (var3 > 0) {
            int var4 = par0 * 4;
            int var5 = var3 * 4;
            GL11.glDrawArrays(this.drawMode, var4, var5);
        }
    }

    public void setBlockLayer(EnumWorldBlockLayer par0) {
        this.blockLayer = par0;
        if (par0 == null) {
            if (this.quadSprites != null) {
                this.quadSpritesPrev = this.quadSprites;
            }

            this.quadSprites = null;
            this.quadSprite = null;
        }
    }

    private int getBufferQuadSize() {
        return this.rawIntBuffer.capacity() * 4 / (this.vertexFormat.getIntegerSize() * 4);
    }

    public RenderEnv getRenderEnv(IBlockState par0, BlockPos par1) {
        if (this.renderEnv == null) {
            this.renderEnv = new RenderEnv(par0, par1);
            return this.renderEnv;
        } else {
            this.renderEnv.reset(par0, par1);
            return this.renderEnv;
        }
    }

    public boolean isDrawing() {
        return this.isDrawing;
    }

    public double getXOffset() {
        return this.xOffset;
    }

    public double getYOffset() {
        return this.yOffset;
    }

    public double getZOffset() {
        return this.zOffset;
    }

    public EnumWorldBlockLayer getBlockLayer() {
        return this.blockLayer;
    }

    public void putColorMultiplierRgba(float par0, float par1, float par2, float par3, int par4) {
        int var6 = this.getColorIndex(par4);
        int var7 = -1;
        if (!this.noColor) {
            var7 = this.rawIntBuffer.get(var6);
            if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
                int var8 = (int)((var7 & 0xFF) * par0);
                int var9 = (int)((var7 >> 8 & 0xFF) * par1);
                int var10 = (int)((var7 >> 16 & 0xFF) * par2);
                int var11 = (int)((var7 >> 24 & 0xFF) * par3);
                var7 = var11 << 24 | var10 << 16 | var9 << 8 | var8;
            } else {
                int var13 = (int)((var7 >> 24 & 0xFF) * par0);
                int var14 = (int)((var7 >> 16 & 0xFF) * par1);
                int var15 = (int)((var7 >> 8 & 0xFF) * par2);
                int var16 = (int)((var7 & 0xFF) * par3);
                var7 = var13 << 24 | var14 << 16 | var15 << 8 | var16;
            }
        }

        this.rawIntBuffer.put(var6, var7);
    }

    public void quadsToTriangles() {
        if (this.drawMode == 7) {
            if (this.byteBufferTriangles == null) {
                this.byteBufferTriangles = GLAllocation.createDirectByteBuffer(this.byteBuffer.capacity() * 2);
            }

            if (this.byteBufferTriangles.capacity() < this.byteBuffer.capacity() * 2) {
                this.byteBufferTriangles = GLAllocation.createDirectByteBuffer(this.byteBuffer.capacity() * 2);
            }

            int var1 = this.vertexFormat.getNextOffset();
            int var2 = this.byteBuffer.limit();
            ((Buffer)this.byteBuffer).rewind();
            ((Buffer)this.byteBufferTriangles).clear();

            for (byte var3 = 0; var3 < this.vertexCount; var3 += 4) {
                ((Buffer)this.byteBuffer).limit((var3 + 3) * var1);
                ((Buffer)this.byteBuffer).position(var3 * var1);
                this.byteBufferTriangles.put(this.byteBuffer);
                ((Buffer)this.byteBuffer).limit((var3 + 1) * var1);
                ((Buffer)this.byteBuffer).position(var3 * var1);
                this.byteBufferTriangles.put(this.byteBuffer);
                ((Buffer)this.byteBuffer).limit((var3 + 2 + 2) * var1);
                ((Buffer)this.byteBuffer).position((var3 + 2) * var1);
                this.byteBufferTriangles.put(this.byteBuffer);
            }

            ((Buffer)this.byteBuffer).limit(var2);
            ((Buffer)this.byteBuffer).rewind();
            ((Buffer)this.byteBufferTriangles).flip();
            this.modeTriangles = true;
        }
    }

    public boolean isColorDisabled() {
        return this.noColor;
    }

    public class State {
        private final int[] stateRawBuffer;
        private final VertexFormat stateVertexFormat;
        private TextureAtlasSprite[] stateQuadSprites;

        public State(int[] par1, VertexFormat par2, TextureAtlasSprite[] par3) {
            this.stateRawBuffer = par1;
            this.stateVertexFormat = par2;
            this.stateQuadSprites = par3;
        }

        public State(int[] par1, VertexFormat par2) {
            this.stateRawBuffer = par1;
            this.stateVertexFormat = par2;
        }

        public int[] getRawBuffer() {
            return this.stateRawBuffer;
        }

        public int getVertexCount() {
            return this.stateRawBuffer.length / this.stateVertexFormat.getIntegerSize();
        }

        public VertexFormat getVertexFormat() {
            return this.stateVertexFormat;
        }
    }
}
