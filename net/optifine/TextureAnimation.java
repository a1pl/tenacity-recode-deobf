package net.optifine;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Properties;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import net.optifine.util.TextureUtils;
import org.lwjgl.opengl.GL11;

public class TextureAnimation {
    private String srcTex = null;
    private String dstTex = null;
    ResourceLocation dstTexLoc = null;
    private int dstTextId = -1;
    private int dstX = 0;
    private int dstY = 0;
    private int frameWidth = 0;
    private int frameHeight = 0;
    private TextureAnimationFrame[] frames = null;
    private int currentFrameIndex = 0;
    private boolean interpolate = false;
    private int interpolateSkip = 0;
    private ByteBuffer interpolateData = null;
    byte[] srcData = null;
    private ByteBuffer imageData = null;
    private boolean active = true;
    private boolean valid = true;

    public TextureAnimation(
        String par0,
        byte[] par1,
        String par2,
        ResourceLocation par3,
        int par4,
        int par5,
        int par6,
        int par7,
        Properties par8
    ) {
        this.srcTex = par0;
        this.dstTex = par2;
        this.dstTexLoc = par3;
        this.dstX = par4;
        this.dstY = par5;
        this.frameWidth = par6;
        this.frameHeight = par7;
        int var10 = par6 * par7 * 4;
        if (par1.length % var10 != 0) {
            Config.warn(
                "Invalid animated texture length: " + par1.length + ", frameWidth: " + par6 + ", frameHeight: " + par7
            );
        }

        this.srcData = par1;
        int var11 = par1.length / var10;
        if (par8.get("tile.0") != null) {
            for (int var12 = 0; par8.get("tile." + var12) != null; var12++) {
                var11 = var12 + 1;
            }
        }

        String var20 = (String)par8.get("duration");
        int var13 = Math.max(Config.parseInt(var20, 1), 1);
        this.frames = new TextureAnimationFrame[var11];

        for (int var14 = 0; var14 < this.frames.length; var14++) {
            String var15 = (String)par8.get("tile." + var14);
            int var16 = Config.parseInt(var15, var14);
            String var17 = (String)par8.get("duration." + var14);
            int var18 = Math.max(Config.parseInt(var17, var13), 1);
            TextureAnimationFrame var19 = new TextureAnimationFrame(var16, var18);
            this.frames[var14] = var19;
        }

        this.interpolate = Config.parseBoolean(par8.getProperty("interpolate"), false);
        this.interpolateSkip = Config.parseInt(par8.getProperty("skip"), 0);
        if (this.interpolate) {
            this.interpolateData = GLAllocation.createDirectByteBuffer(var10);
        }
    }

    public boolean nextFrame() {
        TextureAnimationFrame var1 = this.getCurrentFrame();
        if (var1 == null) {
            return false;
        }

        var1.counter++;
        if (var1.counter < var1.duration) {
            return this.interpolate;
        }

        var1.counter = 0;
        this.currentFrameIndex++;
        if (this.currentFrameIndex >= this.frames.length) {
            this.currentFrameIndex = 0;
        }

        return true;
    }

    public TextureAnimationFrame getCurrentFrame() {
        return this.getFrame(this.currentFrameIndex);
    }

    public TextureAnimationFrame getFrame(int par0) {
        if (this.frames.length <= 0) {
            return null;
        }

        if (par0 < 0 || par0 >= this.frames.length) {
            par0 = 0;
        }

        return this.frames[par0];
    }

    public int getFrameCount() {
        return this.frames.length;
    }

    public void updateTexture() {
        if (this.valid) {
            if (this.dstTextId < 0) {
                ITextureObject var1 = TextureUtils.getTexture(this.dstTexLoc);
                if (var1 == null) {
                    this.valid = false;
                    return;
                }

                this.dstTextId = var1.getGlTextureId();
            }

            if (this.imageData == null) {
                this.imageData = GLAllocation.createDirectByteBuffer(this.srcData.length);
                this.imageData.put(this.srcData);
                ((Buffer)this.imageData).flip();
                this.srcData = null;
            }

            this.active = SmartAnimations.isActive() ? SmartAnimations.isTextureRendered(this.dstTextId) : true;
            if (this.nextFrame() && this.active) {
                int var7 = this.frameWidth * this.frameHeight * 4;
                TextureAnimationFrame var2 = this.getCurrentFrame();
                if (var2 != null) {
                    int var3 = var7 * var2.index;
                    if (var3 + var7 <= this.imageData.limit()) {
                        if (!this.interpolate || var2.counter <= 0) {
                            ((Buffer)this.imageData).position(var3);
                            GlStateManager.bindTexture(this.dstTextId);
                            GL11.glTexSubImage2D(
                                3553,
                                0,
                                this.dstX,
                                this.dstY,
                                this.frameWidth,
                                this.frameHeight,
                                6408,
                                5121,
                                this.imageData
                            );
                        } else if (this.interpolateSkip <= 1 || var2.counter % this.interpolateSkip == 0) {
                            TextureAnimationFrame var4 = this.getFrame(this.currentFrameIndex + 1);
                            double var5 = 1.0 * var2.counter / var2.duration;
                            this.updateTextureInerpolate(var2, var4, var5);
                        }
                    }
                }
            }
        }
    }

    private void updateTextureInerpolate(TextureAnimationFrame par0, TextureAnimationFrame par1, double par2) {
        int var5 = this.frameWidth * this.frameHeight * 4;
        int var6 = var5 * par0.index;
        if (var6 + var5 <= this.imageData.limit()) {
            int var7 = var5 * par1.index;
            if (var7 + var5 <= this.imageData.limit()) {
                ((Buffer)this.interpolateData).clear();

                for (int var8 = 0; var8 < var5; var8++) {
                    int var9 = this.imageData.get(var6 + var8) & 255;
                    int var10 = this.imageData.get(var7 + var8) & 255;
                    int var11 = this.mix(var9, var10, par2);
                    byte var12 = (byte)var11;
                    this.interpolateData.put(var12);
                }

                ((Buffer)this.interpolateData).flip();
                GlStateManager.bindTexture(this.dstTextId);
                GL11.glTexSubImage2D(
                    3553, 0, this.dstX, this.dstY, this.frameWidth, this.frameHeight, 6408, 5121, this.interpolateData
                );
            }
        }
    }

    private int mix(int par0, int par1, double par2) {
        return (int)(par0 * (1.0 - par2) + par1 * par2);
    }

    public String getSrcTex() {
        return this.srcTex;
    }

    public String getDstTex() {
        return this.dstTex;
    }

    public ResourceLocation getDstTexLoc() {
        return this.dstTexLoc;
    }

    public boolean isActive() {
        return this.active;
    }
}
