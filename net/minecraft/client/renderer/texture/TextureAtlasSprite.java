package net.minecraft.client.renderer.texture;

import com.google.common.collect.Lists;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.data.AnimationFrame;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.src.Config;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import net.optifine.SmartAnimations;
import net.optifine.shaders.Shaders;
import net.optifine.util.CounterInt;
import net.optifine.util.TextureUtils;

public class TextureAtlasSprite {
    private final String iconName;
    protected List<int[][]> framesTextureData = Lists.newArrayList();
    protected int[][] interpolatedFrameData;
    private AnimationMetadataSection animationMetadata;
    protected boolean rotated;
    protected int originX;
    protected int originY;
    protected int width;
    protected int height;
    private float minU;
    private float maxU;
    private float minV;
    private float maxV;
    protected int frameCounter;
    protected int tickCounter;
    private static String locationNameClock = "builtin/clock";
    private static String locationNameCompass = "builtin/compass";
    private int indexInMap = -1;
    public float baseU;
    public float baseV;
    public int sheetWidth;
    public int sheetHeight;
    public int glSpriteTextureId = -1;
    public TextureAtlasSprite spriteSingle = null;
    public boolean isSpriteSingle = false;
    public int mipmapLevels = 0;
    public TextureAtlasSprite spriteNormal = null;
    public TextureAtlasSprite spriteSpecular = null;
    public boolean isShadersSprite = false;
    public boolean isEmissive = false;
    public TextureAtlasSprite spriteEmissive = null;
    private int animationIndex = -1;
    private boolean animationActive = false;

    private TextureAtlasSprite(String par0, boolean par1) {
        this.iconName = par0;
        this.isSpriteSingle = par1;
    }

    public TextureAtlasSprite(String par0) {
        this.iconName = par0;
        if (Config.isMultiTexture()) {
            this.spriteSingle = new TextureAtlasSprite(this.getIconName() + ".spriteSingle", true);
        }
    }

    protected static TextureAtlasSprite makeAtlasSprite(ResourceLocation par0) {
        String var1 = par0.toString();
        return locationNameClock.equals(var1)
            ? new TextureClock(var1)
            : (locationNameCompass.equals(var1) ? new TextureCompass(var1) : new TextureAtlasSprite(var1));
    }

    public static void setLocationNameClock(String par0) {
        locationNameClock = par0;
    }

    public static void setLocationNameCompass(String par0) {
        locationNameCompass = par0;
    }

    public void initSprite(int par0, int par1, int par2, int par3, boolean par4) {
        this.originX = par2;
        this.originY = par3;
        this.rotated = par4;
        float var6 = (float)(0.01F / par0);
        float var7 = (float)(0.01F / par1);
        this.minU = par2 / (float)par0 + var6;
        this.maxU = (par2 + this.width) / (float)par0 - var6;
        this.minV = (float)par3 / par1 + var7;
        this.maxV = (float)(par3 + this.height) / par1 - var7;
        this.baseU = Math.min(this.minU, this.maxU);
        this.baseV = Math.min(this.minV, this.maxV);
        if (this.spriteSingle != null) {
            this.spriteSingle.initSprite(this.width, this.height, 0, 0, false);
        }

        if (this.spriteNormal != null) {
            this.spriteNormal.copyFrom(this);
        }

        if (this.spriteSpecular != null) {
            this.spriteSpecular.copyFrom(this);
        }
    }

    public void copyFrom(TextureAtlasSprite par0) {
        this.originX = par0.originX;
        this.originY = par0.originY;
        this.width = par0.width;
        this.height = par0.height;
        this.rotated = par0.rotated;
        this.minU = par0.minU;
        this.maxU = par0.maxU;
        this.minV = par0.minV;
        this.maxV = par0.maxV;
        if (par0 != Config.getTextureMap().getMissingSprite()) {
            this.indexInMap = par0.indexInMap;
        }

        this.baseU = par0.baseU;
        this.baseV = par0.baseV;
        this.sheetWidth = par0.sheetWidth;
        this.sheetHeight = par0.sheetHeight;
        this.glSpriteTextureId = par0.glSpriteTextureId;
        this.mipmapLevels = par0.mipmapLevels;
        if (this.spriteSingle != null) {
            this.spriteSingle.initSprite(this.width, this.height, 0, 0, false);
        }

        this.animationIndex = par0.animationIndex;
    }

    public int getOriginX() {
        return this.originX;
    }

    public int getOriginY() {
        return this.originY;
    }

    public int getIconWidth() {
        return this.width;
    }

    public int getIconHeight() {
        return this.height;
    }

    public float getMinU() {
        return this.minU;
    }

    public float getMaxU() {
        return this.maxU;
    }

    public float getInterpolatedU(double par0) {
        float var3 = this.maxU - this.minU;
        return this.minU + var3 * (float)par0 / 16.0F;
    }

    public float getMinV() {
        return this.minV;
    }

    public float getMaxV() {
        return this.maxV;
    }

    public float getInterpolatedV(double par0) {
        float var3 = this.maxV - this.minV;
        return this.minV + var3 * ((float)par0 / 16.0F);
    }

    public String getIconName() {
        return this.iconName;
    }

    public void updateAnimation() {
        if (this.animationMetadata != null) {
            this.animationActive = !SmartAnimations.isActive() || SmartAnimations.isSpriteRendered(this.animationIndex);
            this.tickCounter++;
            if (this.tickCounter >= this.animationMetadata.getFrameTimeSingle(this.frameCounter)) {
                int var1 = this.animationMetadata.getFrameIndex(this.frameCounter);
                int var2 = this.animationMetadata.getFrameCount() == 0
                    ? this.framesTextureData.size()
                    : this.animationMetadata.getFrameCount();
                this.frameCounter = (this.frameCounter + 1) % var2;
                this.tickCounter = 0;
                int var3 = this.animationMetadata.getFrameIndex(this.frameCounter);
                boolean var4 = false;
                boolean var5 = this.isSpriteSingle;
                if (!this.animationActive) {
                    return;
                }

                if (var1 != var3 && var3 >= 0 && var3 < this.framesTextureData.size()) {
                    TextureUtil.uploadTextureMipmap(
                        this.framesTextureData.get(var3),
                        this.width,
                        this.height,
                        this.originX,
                        this.originY,
                        var4,
                        var5
                    );
                }
            } else if (this.animationMetadata.isInterpolate()) {
                if (!this.animationActive) {
                    return;
                }

                this.updateAnimationInterpolated();
            }
        }
    }

    private void updateAnimationInterpolated() {
        double var1 = 1.0 - (double)this.tickCounter / this.animationMetadata.getFrameTimeSingle(this.frameCounter);
        int var3 = this.animationMetadata.getFrameIndex(this.frameCounter);
        int var4 = this.animationMetadata.getFrameCount() == 0
            ? this.framesTextureData.size()
            : this.animationMetadata.getFrameCount();
        int var5 = this.animationMetadata.getFrameIndex((this.frameCounter + 1) % var4);
        if (var3 != var5 && var5 >= 0 && var5 < this.framesTextureData.size()) {
            int[][] var6 = this.framesTextureData.get(var3);
            int[][] var7 = this.framesTextureData.get(var5);
            if (this.interpolatedFrameData == null || this.interpolatedFrameData.length != var6.length) {
                this.interpolatedFrameData = new int[var6.length][];
            }

            for (int var8 = 0; var8 < var6.length; var8++) {
                if (this.interpolatedFrameData[var8] == null) {
                    this.interpolatedFrameData[var8] = new int[var6[var8].length];
                }

                if (var8 < var7.length && var7[var8].length == var6[var8].length) {
                    for (int var9 = 0; var9 < var6[var8].length; var9++) {
                        int var10 = var6[var8][var9];
                        int var11 = var7[var8][var9];
                        int var12 = (int)(((var10 & 0xFF0000) >> 16) * var1 + ((var11 & 0xFF0000) >> 16) * (1.0 - var1));
                        int var13 = (int)(((var10 & 0xFF00) >> 8) * var1 + ((var11 & 0xFF00) >> 8) * (1.0 - var1));
                        int var14 = (int)((var10 & 0xFF) * var1 + (var11 & 0xFF) * (1.0 - var1));
                        this.interpolatedFrameData[var8][var9] = var10 & 0xFF000000 | var12 << 16 | var13 << 8 | var14;
                    }
                }
            }

            TextureUtil.uploadTextureMipmap(
                this.interpolatedFrameData, this.width, this.height, this.originX, this.originY, false, false
            );
        }
    }

    public int[][] getFrameTextureData(int par0) {
        return this.framesTextureData.get(par0);
    }

    public int getFrameCount() {
        return this.framesTextureData.size();
    }

    public void setIconWidth(int par0) {
        this.width = par0;
        if (this.spriteSingle != null) {
            this.spriteSingle.setIconWidth(this.width);
        }
    }

    public void setIconHeight(int par0) {
        this.height = par0;
        if (this.spriteSingle != null) {
            this.spriteSingle.setIconHeight(this.height);
        }
    }

    public void loadSprite(BufferedImage[] par0, AnimationMetadataSection par1) throws IOException {
        this.resetSprite();
        int var3 = par0[0].getWidth();
        int var4 = par0[0].getHeight();
        this.width = var3;
        this.height = var4;
        if (this.spriteSingle != null) {
            this.spriteSingle.width = this.width;
            this.spriteSingle.height = this.height;
        }

        int[][] var5 = new int[par0.length][];

        for (int var6 = 0; var6 < par0.length; var6++) {
            BufferedImage var7 = par0[var6];
            if (var7 != null) {
                if (this.width >> var6 != var7.getWidth()) {
                    var7 = TextureUtils.scaleImage(var7, this.width >> var6);
                }

                if (var6 > 0 && (var7.getWidth() != var3 >> var6 || var7.getHeight() != var4 >> var6)) {
                    throw new RuntimeException(
                        String.format(
                            "Unable to load miplevel: %d, image is size: %dx%d, expected %dx%d",
                            var6,
                            var7.getWidth(),
                            var7.getHeight(),
                            var3 >> var6,
                            var4 >> var6
                        )
                    );
                }

                var5[var6] = new int[var7.getWidth() * var7.getHeight()];
                var7.getRGB(0, 0, var7.getWidth(), var7.getHeight(), var5[var6], 0, var7.getWidth());
            }
        }

        if (par1 == null) {
            if (var4 != var3) {
                throw new RuntimeException("broken aspect ratio and not an animation");
            }

            this.framesTextureData.add(var5);
        } else {
            int var10 = var4 / var3;
            this.height = this.width;
            if (par1.getFrameCount() > 0) {
                for (Integer var8 : par1.getFrameIndexSet()) {
                    int var9 = var8;
                    if (var9 >= var10) {
                        throw new RuntimeException("invalid frameindex " + var9);
                    }

                    this.allocateFrameTextureData(var9);
                    this.framesTextureData.set(var9, getFrameTextureData(var5, var3, var3, var9));
                }

                this.animationMetadata = par1;
            } else {
                ArrayList var13 = Lists.newArrayList();

                for (int var15 = 0; var15 < var10; var15++) {
                    this.framesTextureData.add(getFrameTextureData(var5, var3, var3, var15));
                    var13.add(new AnimationFrame(var15, -1));
                }

                this.animationMetadata = new AnimationMetadataSection(
                    var13, this.width, this.height, par1.getFrameTime(), par1.isInterpolate()
                );
            }
        }

        if (!this.isShadersSprite) {
            if (Config.isShaders()) {
                this.loadShadersSprites();
            }

            for (int[][] var14 : this.framesTextureData) {
                if (var14 != null && !this.iconName.startsWith("minecraft:blocks/leaves_")) {
                    for (int var16 = 0; var16 < var14.length; var16++) {
                        int[] var17 = var14[var16];
                        this.fixTransparentColor(var17);
                    }
                }
            }

            if (this.spriteSingle != null) {
                this.spriteSingle.loadSprite(par0, par1);
            }
        }
    }

    public void generateMipmaps(int par0) {
        ArrayList var2 = Lists.newArrayList();

        for (int var3 = 0; var3 < this.framesTextureData.size(); var3++) {
            int[][] var4 = this.framesTextureData.get(var3);
            if (var4 != null) {
                try {
                    var2.add(TextureUtil.generateMipmapData(par0, this.width, var4));
                } catch (Throwable var8) {
                    CrashReport var6 = CrashReport.makeCrashReport(var8, "Generating mipmaps for frame");
                    CrashReportCategory var7 = var6.makeCategory("Frame being iterated");
                    var7.addCrashSection("Frame index", var3);
                    var7.addCrashSectionCallable("Frame sizes", () -> {
                        StringBuilder var1 = new StringBuilder();

                        for (int[] var5 : var4) {
                            if (var1.length() > 0) {
                                var1.append(", ");
                            }

                            var1.append(var5 == null ? "null" : var5.length);
                        }

                        return var1.toString();
                    });
                    throw new ReportedException(var6);
                }
            }
        }

        this.setFramesTextureData(var2);
        if (this.spriteSingle != null) {
            this.spriteSingle.generateMipmaps(par0);
        }
    }

    private void allocateFrameTextureData(int par0) {
        if (this.framesTextureData.size() <= par0) {
            for (int var2 = this.framesTextureData.size(); var2 <= par0; var2++) {
                this.framesTextureData.add(null);
            }
        }

        if (this.spriteSingle != null) {
            this.spriteSingle.allocateFrameTextureData(par0);
        }
    }

    private static int[][] getFrameTextureData(int[][] par0, int par1, int par2, int par3) {
        int[][] var4 = new int[par0.length][];

        for (int var5 = 0; var5 < par0.length; var5++) {
            int[] var6 = par0[var5];
            if (var6 != null) {
                var4[var5] = new int[(par1 >> var5) * (par2 >> var5)];
                System.arraycopy(var6, par3 * var4[var5].length, var4[var5], 0, var4[var5].length);
            }
        }

        return var4;
    }

    public void clearFramesTextureData() {
        this.framesTextureData.clear();
        if (this.spriteSingle != null) {
            this.spriteSingle.clearFramesTextureData();
        }
    }

    public boolean hasAnimationMetadata() {
        return this.animationMetadata != null;
    }

    public void setFramesTextureData(List<int[][]> par0) {
        this.framesTextureData = par0;
        if (this.spriteSingle != null) {
            this.spriteSingle.setFramesTextureData(par0);
        }
    }

    private void resetSprite() {
        this.animationMetadata = null;
        this.setFramesTextureData(Lists.newArrayList());
        this.frameCounter = 0;
        this.tickCounter = 0;
        if (this.spriteSingle != null) {
            this.spriteSingle.resetSprite();
        }
    }

    @Override
    public String toString() {
        return "TextureAtlasSprite{name='"
            + this.iconName
            + '\''
            + ", frameCount="
            + this.framesTextureData.size()
            + ", rotated="
            + this.rotated
            + ", x="
            + this.originX
            + ", y="
            + this.originY
            + ", height="
            + this.height
            + ", width="
            + this.width
            + ", u0="
            + this.minU
            + ", u1="
            + this.maxU
            + ", v0="
            + this.minV
            + ", v1="
            + this.maxV
            + '}';
    }

    public boolean hasCustomLoader(IResourceManager par0, ResourceLocation par1) {
        return false;
    }

    public boolean load(IResourceManager par0, ResourceLocation par1) {
        return true;
    }

    public int getIndexInMap() {
        return this.indexInMap;
    }

    public void setIndexInMap(int par0) {
        this.indexInMap = par0;
    }

    public void updateIndexInMap(CounterInt par0) {
        if (this.indexInMap < 0) {
            this.indexInMap = par0.nextValue();
        }
    }

    public int getAnimationIndex() {
        return this.animationIndex;
    }

    public void setAnimationIndex(int par0) {
        this.animationIndex = par0;
        if (this.spriteNormal != null) {
            this.spriteNormal.setAnimationIndex(par0);
        }

        if (this.spriteSpecular != null) {
            this.spriteSpecular.setAnimationIndex(par0);
        }
    }

    public boolean isAnimationActive() {
        return this.animationActive;
    }

    private void fixTransparentColor(int[] par0) {
        if (par0 != null) {
            long var2 = 0L;
            long var4 = 0L;
            long var6 = 0L;
            long var8 = 0L;

            for (int var13 : par0) {
                int var14 = var13 >> 24 & 0xFF;
                if (var14 >= 16) {
                    int var15 = var13 >> 16 & 0xFF;
                    int var16 = var13 >> 8 & 0xFF;
                    int var17 = var13 & 0xFF;
                    var2 += var15;
                    var4 += var16;
                    var6 += var17;
                    var8++;
                }
            }

            if (var8 > 0L) {
                int var18 = (int)(var2 / var8);
                int var19 = (int)(var4 / var8);
                int var20 = (int)(var6 / var8);
                int var21 = var18 << 16 | var19 << 8 | var20;

                for (int var22 = 0; var22 < par0.length; var22++) {
                    int var23 = par0[var22];
                    int var24 = var23 >> 24 & 0xFF;
                    if (var24 <= 16) {
                        par0[var22] = var21;
                    }
                }
            }
        }
    }

    public double getSpriteU16(float par0) {
        float var2 = this.maxU - this.minU;
        return (par0 - this.minU) / var2 * 16.0F;
    }

    public double getSpriteV16(float par0) {
        float var2 = this.maxV - this.minV;
        return (par0 - this.minV) / var2 * 16.0F;
    }

    public void bindSpriteTexture() {
        if (this.glSpriteTextureId < 0) {
            this.glSpriteTextureId = TextureUtil.glGenTextures();
            TextureUtil.allocateTextureImpl(this.glSpriteTextureId, this.mipmapLevels, this.width, this.height);
            TextureUtils.applyAnisotropicLevel();
        }

        TextureUtils.bindTexture(this.glSpriteTextureId);
    }

    public void deleteSpriteTexture() {
        if (this.glSpriteTextureId >= 0) {
            TextureUtil.deleteTexture(this.glSpriteTextureId);
            this.glSpriteTextureId = -1;
        }
    }

    public float toSingleU(float par0) {
        par0 -= this.baseU;
        float var2 = (float)this.sheetWidth / this.width;
        return par0 * var2;
    }

    public float toSingleV(float par0) {
        par0 -= this.baseV;
        float var2 = (float)this.sheetHeight / this.height;
        return par0 * var2;
    }

    public List<int[][]> getFramesTextureData() {
        ArrayList var1 = new ArrayList();
        var1.addAll(this.framesTextureData);
        return var1;
    }

    public AnimationMetadataSection getAnimationMetadata() {
        return this.animationMetadata;
    }

    public void setAnimationMetadata(AnimationMetadataSection par0) {
        this.animationMetadata = par0;
    }

    private void loadShadersSprites() {
        if (Shaders.configNormalMap) {
            String var1 = this.iconName + "_n";
            ResourceLocation var2 = new ResourceLocation(var1);
            var2 = Config.getTextureMap().completeResourceLocation(var2);
            if (Config.hasResource(var2)) {
                this.spriteNormal = new TextureAtlasSprite(var1);
                this.spriteNormal.isShadersSprite = true;
                this.spriteNormal.copyFrom(this);
                this.spriteNormal.generateMipmaps(this.mipmapLevels);
            }
        }

        if (Shaders.configSpecularMap) {
            String var3 = this.iconName + "_s";
            ResourceLocation var5 = new ResourceLocation(var3);
            var5 = Config.getTextureMap().completeResourceLocation(var5);
            if (Config.hasResource(var5)) {
                this.spriteSpecular = new TextureAtlasSprite(var3);
                this.spriteSpecular.isShadersSprite = true;
                this.spriteSpecular.copyFrom(this);
                this.spriteSpecular.generateMipmaps(this.mipmapLevels);
            }
        }
    }
}
