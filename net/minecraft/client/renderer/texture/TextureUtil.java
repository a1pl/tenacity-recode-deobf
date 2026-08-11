package net.minecraft.client.renderer.texture;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.IntBuffer;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import net.optifine.Mipmaps;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class TextureUtil {
    private static final Logger logger = LogManager.getLogger();
    private static final IntBuffer dataBuffer = GLAllocation.createDirectIntBuffer(4194304);
    public static final DynamicTexture missingTexture = new DynamicTexture(16, 16);
    public static final int[] missingTextureData = missingTexture.getTextureData();
    private static final int[] mipmapBuffer;
    private static int[] dataArray = new int[4194304];

    public static int glGenTextures() {
        return GlStateManager.generateTexture();
    }

    public static void deleteTexture(int par0) {
        GlStateManager.deleteTexture(par0);
    }

    public static int uploadTextureImage(int par0, BufferedImage par1) {
        return uploadTextureImageAllocate(par0, par1, false, false);
    }

    public static void uploadTexture(int par0, int[] par1, int par2, int par3) {
        bindTexture(par0);
        uploadTextureSub(0, par1, par2, par3, 0, 0, false, false, false);
    }

    public static int[][] generateMipmapData(int par0, int par1, int[][] par2) {
        int[][] var3 = new int[par0 + 1][];
        var3[0] = par2[0];
        if (par0 > 0) {
            boolean var4 = false;

            for (int var5 = 0; var5 < par2[0].length; var5++) {
                if (par2[0][var5] >> 24 == 0) {
                    var4 = true;
                    break;
                }
            }

            for (int var14 = 1; var14 <= par0; var14++) {
                if (par2[var14] != null) {
                    var3[var14] = par2[var14];
                } else {
                    int[] var6 = var3[var14 - 1];
                    int[] var7 = new int[var6.length >> 2];
                    int var8 = par1 >> var14;
                    int var9 = var7.length / var8;
                    int var10 = var8 << 1;

                    for (int var11 = 0; var11 < var8; var11++) {
                        for (int var12 = 0; var12 < var9; var12++) {
                            int var13 = 2 * (var11 + var12 * var10);
                            var7[var11 + var12 * var8] = blendColors(
                                var6[var13 + 0],
                                var6[var13 + 1],
                                var6[var13 + 0 + var10],
                                var6[var13 + 1 + var10],
                                var4
                            );
                        }
                    }

                    var3[var14] = var7;
                }
            }
        }

        return var3;
    }

    private static int blendColors(int par0, int par1, int par2, int par3, boolean par4) {
        return Mipmaps.alphaBlend(par0, par1, par2, par3);
    }

    private static int blendColorComponent(int par0, int par1, int par2, int par3, int par4) {
        float var5 = (float)Math.pow((par0 >> par4 & 0xFF) / 255.0F, 2.2);
        float var6 = (float)Math.pow((par1 >> par4 & 0xFF) / 255.0F, 2.2);
        float var7 = (float)Math.pow((par2 >> par4 & 0xFF) / 255.0F, 2.2);
        float var8 = (float)Math.pow((par3 >> par4 & 0xFF) / 255.0F, 2.2);
        float var9 = (float)Math.pow((var5 + var6 + var7 + var8) * 0.25, 0.45454545454545453);
        return (int)(var9 * 255.0);
    }

    public static void uploadTextureMipmap(
        int[][] par0, int par1, int par2, int par3, int par4, boolean par5, boolean par6
    ) {
        for (int var7 = 0; var7 < par0.length; var7++) {
            int[] var8 = par0[var7];
            uploadTextureSub(
                var7, var8, par1 >> var7, par2 >> var7, par3 >> var7, par4 >> var7, par5, par6, par0.length > 1
            );
        }
    }

    private static void uploadTextureSub(
        int par0, int[] par1, int par2, int par3, int par4, int par5, boolean par6, boolean par7, boolean par8
    ) {
        int var9 = 4194304 / par2;
        setTextureBlurMipmap(par6, par8);
        setTextureClamped(par7);
        int var11 = 0;

        while (var11 < par2 * par3) {
            int var12 = var11 / par2;
            int var10 = Math.min(var9, par3 - var12);
            int var13 = par2 * var10;
            copyToBufferPos(par1, var11, var13);
            GL11.glTexSubImage2D(3553, par0, par4, par5 + var12, par2, var10, 32993, 33639, dataBuffer);
            var11 += par2 * var10;
        }
    }

    public static int uploadTextureImageAllocate(int par0, BufferedImage par1, boolean par2, boolean par3) {
        allocateTexture(par0, par1.getWidth(), par1.getHeight());
        return uploadTextureImageSub(par0, par1, 0, 0, par2, par3);
    }

    public static void allocateTexture(int par0, int par1, int par2) {
        allocateTextureImpl(par0, 0, par1, par2);
    }

    public static void allocateTextureImpl(int par0, int par1, int par2, int par3) {
        synchronized (TextureUtil.class) {
            deleteTexture(par0);
            bindTexture(par0);
        }

        if (par1 >= 0) {
            GL11.glTexParameteri(3553, 33085, par1);
            GL11.glTexParameterf(3553, 33082, 0.0F);
            GL11.glTexParameterf(3553, 33083, par1);
            GL11.glTexParameterf(3553, 34049, 0.0F);
        }

        for (int var5 = 0; var5 <= par1; var5++) {
            GL11.glTexImage2D(3553, var5, 6408, par2 >> var5, par3 >> var5, 0, 32993, 33639, (IntBuffer)null);
        }
    }

    public static int uploadTextureImageSub(
        int par0, BufferedImage par1, int par2, int par3, boolean par4, boolean par5
    ) {
        bindTexture(par0);
        uploadTextureImageSubImpl(par1, par2, par3, par4, par5);
        return par0;
    }

    private static void uploadTextureImageSubImpl(BufferedImage par0, int par1, int par2, boolean par3, boolean par4) {
        int var5 = par0.getWidth();
        int var6 = par0.getHeight();
        int var7 = 4194304 / var5;
        int[] var8 = dataArray;
        setTextureBlurred(par3);
        setTextureClamped(par4);

        for (int var9 = 0; var9 < var5 * var6; var9 += var5 * var7) {
            int var10 = var9 / var5;
            int var11 = Math.min(var7, var6 - var10);
            int var12 = var5 * var11;
            par0.getRGB(0, var10, var5, var11, var8, 0, var5);
            copyToBuffer(var8, var12);
            GL11.glTexSubImage2D(3553, 0, par1, par2 + var10, var5, var11, 32993, 33639, dataBuffer);
        }
    }

    public static void setTextureClamped(boolean par0) {
        if (par0) {
            GL11.glTexParameteri(3553, 10242, 33071);
            GL11.glTexParameteri(3553, 10243, 33071);
        } else {
            GL11.glTexParameteri(3553, 10242, 10497);
            GL11.glTexParameteri(3553, 10243, 10497);
        }
    }

    private static void setTextureBlurred(boolean par0) {
        setTextureBlurMipmap(par0, false);
    }

    public static void setTextureBlurMipmap(boolean par0, boolean par1) {
        if (par0) {
            GL11.glTexParameteri(3553, 10241, par1 ? 9987 : 9729);
            GL11.glTexParameteri(3553, 10240, 9729);
        } else {
            int var2 = Config.getMipmapType();
            GL11.glTexParameteri(3553, 10241, par1 ? var2 : 9728);
            GL11.glTexParameteri(3553, 10240, 9728);
        }
    }

    private static void copyToBuffer(int[] par0, int par1) {
        copyToBufferPos(par0, 0, par1);
    }

    private static void copyToBufferPos(int[] par0, int par1, int par2) {
        int[] var3 = par0;
        if (Minecraft.getMinecraft().gameSettings.anaglyph) {
            var3 = updateAnaglyph(par0);
        }

        ((Buffer)dataBuffer).clear();
        dataBuffer.put(var3, par1, par2);
        ((Buffer)dataBuffer).position(0).limit(par2);
    }

    static void bindTexture(int par0) {
        GlStateManager.bindTexture(par0);
    }

    public static int[] readImageData(IResourceManager par0, ResourceLocation par1) throws IOException {
        BufferedImage var2 = readBufferedImage(par0.getResource(par1).getInputStream());
        if (var2 == null) {
            return null;
        }

        int var3 = var2.getWidth();
        int var4 = var2.getHeight();
        int[] var5 = new int[var3 * var4];
        var2.getRGB(0, 0, var3, var4, var5, 0, var3);
        return var5;
    }

    public static BufferedImage readBufferedImage(InputStream par0) throws IOException {
        if (par0 == null) {
            return null;
        }

        BufferedImage var1;
        try {
            var1 = ImageIO.read(par0);
        } finally {
            IOUtils.closeQuietly(par0);
        }

        return var1;
    }

    public static int[] updateAnaglyph(int[] par0) {
        int[] var1 = new int[par0.length];

        for (int var2 = 0; var2 < par0.length; var2++) {
            var1[var2] = anaglyphColor(par0[var2]);
        }

        return var1;
    }

    public static int anaglyphColor(int par0) {
        int var1 = par0 >> 24 & 0xFF;
        int var2 = par0 >> 16 & 0xFF;
        int var3 = par0 >> 8 & 0xFF;
        int var4 = par0 & 0xFF;
        int var5 = (var2 * 30 + var3 * 59 + var4 * 11) / 100;
        int var6 = (var2 * 30 + var3 * 70) / 100;
        int var7 = (var2 * 30 + var4 * 70) / 100;
        return var1 << 24 | var5 << 16 | var6 << 8 | var7;
    }

    public static void processPixelValues(int[] par0, int par1, int par2) {
        int[] var3 = new int[par1];
        int var4 = par2 / 2;

        for (int var5 = 0; var5 < var4; var5++) {
            System.arraycopy(par0, var5 * par1, var3, 0, par1);
            System.arraycopy(par0, (par2 - 1 - var5) * par1, par0, var5 * par1, par1);
            System.arraycopy(var3, 0, par0, (par2 - 1 - var5) * par1, par1);
        }
    }

    static {
        int var0 = -16777216;
        int var1 = -524040;
        int[] var2 = new int[]{-524040, -524040, -524040, -524040, -524040, -524040, -524040, -524040};
        int[] var3 = new int[]{-16777216, -16777216, -16777216, -16777216, -16777216, -16777216, -16777216, -16777216};
        int var4 = var2.length;

        for (int var5 = 0; var5 < 16; var5++) {
            System.arraycopy(var5 < var4 ? var2 : var3, 0, missingTextureData, 16 * var5, var4);
            System.arraycopy(var5 < var4 ? var3 : var2, 0, missingTextureData, 16 * var5 + var4, var4);
        }

        missingTexture.updateDynamicTexture();
        mipmapBuffer = new int[4];
    }
}
