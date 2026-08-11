package net.optifine.shaders;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.LayeredTexture;
import net.minecraft.client.renderer.texture.Stitcher;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class ShadersTex {
    public static final int initialBufferSize = 1048576;
    public static ByteBuffer byteBuffer = BufferUtils.createByteBuffer(4194304);
    public static IntBuffer intBuffer = byteBuffer.asIntBuffer();
    public static int[] intArray = new int[1048576];
    public static final int defBaseTexColor = 0;
    public static final int defNormTexColor = -8421377;
    public static final int defSpecTexColor = 0;
    public static Map<Integer, MultiTexID> multiTexMap = new HashMap<>();

    public static IntBuffer getIntBuffer(int par0) {
        if (intBuffer.capacity() < par0) {
            int var1 = roundUpPOT(par0);
            byteBuffer = BufferUtils.createByteBuffer(var1 * 4);
            intBuffer = byteBuffer.asIntBuffer();
        }

        return intBuffer;
    }

    public static int[] getIntArray(int par0) {
        if (intArray == null) {
            intArray = new int[1048576];
        }

        if (intArray.length < par0) {
            intArray = new int[roundUpPOT(par0)];
        }

        return intArray;
    }

    public static int roundUpPOT(int par0) {
        int var1 = par0 - 1;
        var1 |= var1 >> 1;
        var1 |= var1 >> 2;
        var1 |= var1 >> 4;
        var1 |= var1 >> 8;
        var1 |= var1 >> 16;
        return var1 + 1;
    }

    public static int log2(int par0) {
        int var1 = 0;
        if ((par0 & -65536) != 0) {
            var1 += 16;
            par0 >>= 16;
        }

        if ((par0 & 0xFF00) != 0) {
            var1 += 8;
            par0 >>= 8;
        }

        if ((par0 & 240) != 0) {
            var1 += 4;
            par0 >>= 4;
        }

        if ((par0 & 6) != 0) {
            var1 += 2;
            par0 >>= 2;
        }

        if ((par0 & 2) != 0) {
            var1++;
        }

        return var1;
    }

    public static IntBuffer fillIntBuffer(int par0, int par1) {
        int[] var2 = getIntArray(par0);
        IntBuffer var3 = getIntBuffer(par0);
        Arrays.fill(intArray, 0, par0, par1);
        intBuffer.put(intArray, 0, par0);
        return intBuffer;
    }

    public static int[] createAIntImage(int par0) {
        int[] var1 = new int[par0 * 3];
        Arrays.fill(var1, 0, par0, 0);
        Arrays.fill(var1, par0, par0 * 2, -8421377);
        Arrays.fill(var1, par0 * 2, par0 * 3, 0);
        return var1;
    }

    public static int[] createAIntImage(int par0, int par1) {
        int[] var2 = new int[par0 * 3];
        Arrays.fill(var2, 0, par0, par1);
        Arrays.fill(var2, par0, par0 * 2, -8421377);
        Arrays.fill(var2, par0 * 2, par0 * 3, 0);
        return var2;
    }

    public static MultiTexID getMultiTexID(AbstractTexture par0) {
        MultiTexID var1 = par0.multiTex;
        if (var1 == null) {
            int var2 = par0.getGlTextureId();
            var1 = multiTexMap.get(var2);
            if (var1 == null) {
                var1 = new MultiTexID(var2, GL11.glGenTextures(), GL11.glGenTextures());
                multiTexMap.put(var2, var1);
            }

            par0.multiTex = var1;
        }

        return var1;
    }

    public static void deleteTextures(AbstractTexture par0, int par1) {
        MultiTexID var2 = par0.multiTex;
        if (var2 != null) {
            par0.multiTex = null;
            multiTexMap.remove(var2.base);
            GlStateManager.deleteTexture(var2.norm);
            GlStateManager.deleteTexture(var2.spec);
            if (var2.base != par1) {
                SMCLog.warning("Error : MultiTexID.base mismatch: " + var2.base + ", texid: " + par1);
                GlStateManager.deleteTexture(var2.base);
            }
        }
    }

    public static void bindNSTextures(int par0, int par1) {
        if (Shaders.isRenderingWorld && GlStateManager.getActiveTextureUnit() == 33984) {
            GlStateManager.setActiveTexture(33986);
            GlStateManager.bindTexture(par0);
            GlStateManager.setActiveTexture(33987);
            GlStateManager.bindTexture(par1);
            GlStateManager.setActiveTexture(33984);
        }
    }

    public static void bindNSTextures(MultiTexID par0) {
        bindNSTextures(par0.norm, par0.spec);
    }

    public static void bindTextures(int par0, int par1, int par2) {
        if (Shaders.isRenderingWorld && GlStateManager.getActiveTextureUnit() == 33984) {
            GlStateManager.setActiveTexture(33986);
            GlStateManager.bindTexture(par1);
            GlStateManager.setActiveTexture(33987);
            GlStateManager.bindTexture(par2);
            GlStateManager.setActiveTexture(33984);
        }

        GlStateManager.bindTexture(par0);
    }

    public static void bindTextures(MultiTexID par0) {
        if (Shaders.isRenderingWorld && GlStateManager.getActiveTextureUnit() == 33984) {
            if (Shaders.configNormalMap) {
                GlStateManager.setActiveTexture(33986);
                GlStateManager.bindTexture(par0.norm);
            }

            if (Shaders.configSpecularMap) {
                GlStateManager.setActiveTexture(33987);
                GlStateManager.bindTexture(par0.spec);
            }

            GlStateManager.setActiveTexture(33984);
        }

        GlStateManager.bindTexture(par0.base);
    }

    public static void bindTexture(ITextureObject par0) {
        int var1 = par0.getGlTextureId();
        bindTextures(par0.getMultiTexID());
        if (GlStateManager.getActiveTextureUnit() == 33984) {
            int var2 = Shaders.atlasSizeX;
            int var3 = Shaders.atlasSizeY;
            if (par0 instanceof TextureMap) {
                Shaders.atlasSizeX = ((TextureMap)par0).atlasWidth;
                Shaders.atlasSizeY = ((TextureMap)par0).atlasHeight;
            } else {
                Shaders.atlasSizeX = 0;
                Shaders.atlasSizeY = 0;
            }

            if (Shaders.atlasSizeX != var2 || Shaders.atlasSizeY != var3) {
                Shaders.uniform_atlasSize.setValue(Shaders.atlasSizeX, Shaders.atlasSizeY);
            }
        }
    }

    public static void bindTextures(int par0) {
        MultiTexID var1 = multiTexMap.get(par0);
        bindTextures(var1);
    }

    public static void initDynamicTexture(int par0, int par1, int par2, DynamicTexture par3) {
        MultiTexID var4 = par3.getMultiTexID();
        int[] var5 = par3.getTextureData();
        int var6 = par1 * par2;
        Arrays.fill(var5, var6, var6 * 2, -8421377);
        Arrays.fill(var5, var6 * 2, var6 * 3, 0);
        TextureUtil.allocateTexture(var4.base, par1, par2);
        TextureUtil.setTextureBlurMipmap(false, false);
        TextureUtil.setTextureClamped(false);
        TextureUtil.allocateTexture(var4.norm, par1, par2);
        TextureUtil.setTextureBlurMipmap(false, false);
        TextureUtil.setTextureClamped(false);
        TextureUtil.allocateTexture(var4.spec, par1, par2);
        TextureUtil.setTextureBlurMipmap(false, false);
        TextureUtil.setTextureClamped(false);
        GlStateManager.bindTexture(var4.base);
    }

    public static void updateDynamicTexture(int par0, int[] par1, int par2, int par3, DynamicTexture par4) {
        MultiTexID var5 = par4.getMultiTexID();
        GlStateManager.bindTexture(var5.base);
        updateDynTexSubImage1(par1, par2, par3, 0, 0, 0);
        GlStateManager.bindTexture(var5.norm);
        updateDynTexSubImage1(par1, par2, par3, 0, 0, 1);
        GlStateManager.bindTexture(var5.spec);
        updateDynTexSubImage1(par1, par2, par3, 0, 0, 2);
        GlStateManager.bindTexture(var5.base);
    }

    public static void updateDynTexSubImage1(int[] par0, int par1, int par2, int par3, int par4, int par5) {
        int var6 = par1 * par2;
        IntBuffer var7 = getIntBuffer(var6);
        ((Buffer)var7).clear();
        int var8 = par5 * var6;
        if (par0.length >= var8 + var6) {
            ((Buffer)var7.put(par0, var8, var6)).position(0).limit(var6);
            GL11.glTexSubImage2D(3553, 0, par3, par4, par1, par2, 32993, 33639, var7);
            ((Buffer)var7).clear();
        }
    }

    public static ITextureObject createDefaultTexture() {
        DynamicTexture var0 = new DynamicTexture(1, 1);
        var0.getTextureData()[0] = -1;
        var0.updateDynamicTexture();
        return var0;
    }

    public static void allocateTextureMap(int par0, int par1, int par2, int par3, Stitcher par4, TextureMap par5) {
        SMCLog.info("allocateTextureMap " + par1 + " " + par2 + " " + par3 + " ");
        par5.atlasWidth = par2;
        par5.atlasHeight = par3;
        MultiTexID var6 = getMultiTexID(par5);
        TextureUtil.allocateTextureImpl(var6.base, par1, par2, par3);
        if (Shaders.configNormalMap) {
            TextureUtil.allocateTextureImpl(var6.norm, par1, par2, par3);
        }

        if (Shaders.configSpecularMap) {
            TextureUtil.allocateTextureImpl(var6.spec, par1, par2, par3);
        }

        GlStateManager.bindTexture(par0);
    }

    public static void uploadTexSubForLoadAtlas(
        TextureMap par0, String par1, int[][] par2, int par3, int par4, int par5, int par6, boolean par7, boolean par8
    ) {
        MultiTexID var9 = par0.multiTex;
        TextureUtil.uploadTextureMipmap(par2, par3, par4, par5, par6, par7, par8);
        boolean var10 = false;
        if (Shaders.configNormalMap) {
            int[][] var11 = readImageAndMipmaps(par0, par1 + "_n", par3, par4, par2.length, var10, -8421377);
            GlStateManager.bindTexture(var9.norm);
            TextureUtil.uploadTextureMipmap(var11, par3, par4, par5, par6, par7, par8);
        }

        if (Shaders.configSpecularMap) {
            int[][] var12 = readImageAndMipmaps(par0, par1 + "_s", par3, par4, par2.length, var10, 0);
            GlStateManager.bindTexture(var9.spec);
            TextureUtil.uploadTextureMipmap(var12, par3, par4, par5, par6, par7, par8);
        }

        GlStateManager.bindTexture(var9.base);
    }

    public static int[][] readImageAndMipmaps(
        TextureMap par0, String par1, int par2, int par3, int par4, boolean par5, int par6
    ) {
        MultiTexID var7 = par0.multiTex;
        int[][] var8 = new int[par4][];
        int[] var9;
        var8[0] = var9 = new int[par2 * par3];
        boolean var10 = false;
        BufferedImage var11 = readImage(par0.completeResourceLocation(new ResourceLocation(par1)));
        if (var11 != null) {
            int var12 = var11.getWidth();
            int var13 = var11.getHeight();
            if (var12 + (par5 ? 16 : 0) == par2) {
                var10 = true;
                var11.getRGB(0, 0, var12, var12, var9, 0, var12);
            }
        }

        if (!var10) {
            Arrays.fill(var9, par6);
        }

        GlStateManager.bindTexture(var7.spec);
        return genMipmapsSimple(var8.length - 1, par2, var8);
    }

    public static BufferedImage readImage(ResourceLocation par0) {
        try {
            if (!Config.hasResource(par0)) {
                return null;
            }

            InputStream var1 = Config.getResourceStream(par0);
            if (var1 == null) {
                return null;
            }

            BufferedImage var2 = ImageIO.read(var1);
            var1.close();
            return var2;
        } catch (IOException var3) {
            return null;
        }
    }

    public static int[][] genMipmapsSimple(int par0, int par1, int[][] par2) {
        for (int var3 = 1; var3 <= par0; var3++) {
            if (par2[var3] == null) {
                int var4 = par1 >> var3;
                int var5 = var4 * 2;
                int[] var6 = par2[var3 - 1];
                int[] var7 = par2[var3] = new int[var4 * var4];

                for (int var8 = 0; var8 < var4; var8++) {
                    for (int var9 = 0; var9 < var4; var9++) {
                        int var10 = var8 * 2 * var5 + var9 * 2;
                        var7[var8 * var4 + var9] = blend4Simple(
                            var6[var10], var6[var10 + 1], var6[var10 + var5], var6[var10 + var5 + 1]
                        );
                    }
                }
            }
        }

        return par2;
    }

    public static void uploadTexSub1(int[][] par0, int par1, int par2, int par3, int par4, int par5) {
        int var6 = par1 * par2;
        IntBuffer var7 = getIntBuffer(var6);
        int var8 = par0.length;
        int var9 = 0;
        int var10 = par1;
        int var11 = par2;
        int var12 = par3;
        int var13 = par4;

        while (var10 > 0 && var11 > 0 && var9 < var8) {
            int var14 = var10 * var11;
            int[] var15 = par0[var9];
            ((Buffer)var7).clear();
            if (var15.length >= var14 * (par5 + 1)) {
                ((Buffer)var7.put(var15, var14 * par5, var14)).position(0).limit(var14);
                GL11.glTexSubImage2D(3553, var9, var12, var13, var10, var11, 32993, 33639, var7);
            }

            var10 >>= 1;
            var11 >>= 1;
            var12 >>= 1;
            var13 >>= 1;
            var9++;
        }

        ((Buffer)var7).clear();
    }

    public static int blend4Alpha(int par0, int par1, int par2, int par3) {
        int var4 = par0 >>> 24 & 0xFF;
        int var5 = par1 >>> 24 & 0xFF;
        int var6 = par2 >>> 24 & 0xFF;
        int var7 = par3 >>> 24 & 0xFF;
        int var8 = var4 + var5 + var6 + var7;
        int var9 = (var8 + 2) / 4;
        int var10;
        if (var8 != 0) {
            var10 = var8;
        } else {
            var10 = 4;
            var4 = 1;
            var5 = 1;
            var6 = 1;
            var7 = 1;
        }

        int var11 = (var10 + 1) / 2;
        return var9 << 24
            | (
                        (par0 >>> 16 & 0xFF) * var4
                            + (par1 >>> 16 & 0xFF) * var5
                            + (par2 >>> 16 & 0xFF) * var6
                            + (par3 >>> 16 & 0xFF) * var7
                            + var11
                    )
                    / var10
                << 16
            | (
                        (par0 >>> 8 & 0xFF) * var4
                            + (par1 >>> 8 & 0xFF) * var5
                            + (par2 >>> 8 & 0xFF) * var6
                            + (par3 >>> 8 & 0xFF) * var7
                            + var11
                    )
                    / var10
                << 8
            | (
                        (par0 >>> 0 & 0xFF) * var4
                            + (par1 >>> 0 & 0xFF) * var5
                            + (par2 >>> 0 & 0xFF) * var6
                            + (par3 >>> 0 & 0xFF) * var7
                            + var11
                    )
                    / var10
                << 0;
    }

    public static int blend4Simple(int par0, int par1, int par2, int par3) {
        return ((par0 >>> 24 & 0xFF) + (par1 >>> 24 & 0xFF) + (par2 >>> 24 & 0xFF) + (par3 >>> 24 & 0xFF) + 2) / 4
                << 24
            | ((par0 >>> 16 & 0xFF) + (par1 >>> 16 & 0xFF) + (par2 >>> 16 & 0xFF) + (par3 >>> 16 & 0xFF) + 2) / 4 << 16
            | ((par0 >>> 8 & 0xFF) + (par1 >>> 8 & 0xFF) + (par2 >>> 8 & 0xFF) + (par3 >>> 8 & 0xFF) + 2) / 4 << 8
            | ((par0 >>> 0 & 0xFF) + (par1 >>> 0 & 0xFF) + (par2 >>> 0 & 0xFF) + (par3 >>> 0 & 0xFF) + 2) / 4 << 0;
    }

    public static void genMipmapAlpha(int[] par0, int par1, int par2, int par3) {
        Math.min(par2, par3);
        int var4 = par1;
        int var5 = par2;
        int var6 = par3;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;

        while (var5 > 1 && var6 > 1) {
            var7 = var4 + var5 * var6;
            var8 = var5 / 2;
            var9 = var6 / 2;

            for (int var11 = 0; var11 < var9; var11++) {
                int var12 = var7 + var11 * var8;
                int var13 = var4 + var11 * 2 * var5;

                for (int var14 = 0; var14 < var8; var14++) {
                    par0[var12 + var14] = blend4Alpha(
                        par0[var13 + var14 * 2],
                        par0[var13 + var14 * 2 + 1],
                        par0[var13 + var5 + var14 * 2],
                        par0[var13 + var5 + var14 * 2 + 1]
                    );
                }
            }

            var10++;
            var5 = var8;
            var6 = var9;
            var4 = var7;
        }

        while (var10 > 0) {
            var5 = par2 >> --var10;
            var6 = par3 >> var10;
            var4 = var7 - var5 * var6;
            int var19 = var4;

            for (int var20 = 0; var20 < var6; var20++) {
                for (int var21 = 0; var21 < var5; var21++) {
                    if (par0[var19] == 0) {
                        par0[var19] = par0[var7 + var20 / 2 * var8 + var21 / 2] & 16777215;
                    }

                    var19++;
                }
            }

            var7 = var4;
            var8 = var5;
        }
    }

    public static void genMipmapSimple(int[] par0, int par1, int par2, int par3) {
        Math.min(par2, par3);
        int var4 = par1;
        int var5 = par2;
        int var6 = par3;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;

        while (var5 > 1 && var6 > 1) {
            var7 = var4 + var5 * var6;
            var8 = var5 / 2;
            var9 = var6 / 2;

            for (int var11 = 0; var11 < var9; var11++) {
                int var12 = var7 + var11 * var8;
                int var13 = var4 + var11 * 2 * var5;

                for (int var14 = 0; var14 < var8; var14++) {
                    par0[var12 + var14] = blend4Simple(
                        par0[var13 + var14 * 2],
                        par0[var13 + var14 * 2 + 1],
                        par0[var13 + var5 + var14 * 2],
                        par0[var13 + var5 + var14 * 2 + 1]
                    );
                }
            }

            var10++;
            var5 = var8;
            var6 = var9;
            var4 = var7;
        }

        while (var10 > 0) {
            var5 = par2 >> --var10;
            var6 = par3 >> var10;
            var4 = var7 - var5 * var6;
            int var19 = var4;

            for (int var20 = 0; var20 < var6; var20++) {
                for (int var21 = 0; var21 < var5; var21++) {
                    if (par0[var19] == 0) {
                        par0[var19] = par0[var7 + var20 / 2 * var8 + var21 / 2] & 16777215;
                    }

                    var19++;
                }
            }

            var7 = var4;
            var8 = var5;
        }
    }

    public static boolean isSemiTransparent(int[] par0, int par1, int par2) {
        int var3 = par1 * par2;
        if (par0[0] >>> 24 == 255 && par0[var3 - 1] == 0) {
            return true;
        }

        for (int var4 = 0; var4 < var3; var4++) {
            int var5 = par0[var4] >>> 24;
            if (var5 != 0 && var5 != 255) {
                return true;
            }
        }

        return false;
    }

    public static void updateSubTex1(int[] par0, int par1, int par2, int par3, int par4) {
        int var5 = 0;
        int var6 = par1;
        int var7 = par2;
        int var8 = par3;

        for (int var9 = par4; var6 > 0 && var7 > 0; var9 /= 2) {
            GL11.glCopyTexSubImage2D(3553, var5, var8, var9, 0, 0, var6, var7);
            var5++;
            var6 /= 2;
            var7 /= 2;
            var8 /= 2;
        }
    }

    public static void setupTexture(MultiTexID par0, int[] par1, int par2, int par3, boolean par4, boolean par5) {
        int var6 = par4 ? 9729 : 9728;
        int var7 = par5 ? 33071 : 10497;
        int var8 = par2 * par3;
        IntBuffer var9 = getIntBuffer(var8);
        ((Buffer)var9).clear();
        ((Buffer)var9.put(par1, 0, var8)).position(0).limit(var8);
        GlStateManager.bindTexture(par0.base);
        GL11.glTexImage2D(3553, 0, 6408, par2, par3, 0, 32993, 33639, var9);
        GL11.glTexParameteri(3553, 10241, var6);
        GL11.glTexParameteri(3553, 10240, var6);
        GL11.glTexParameteri(3553, 10242, var7);
        GL11.glTexParameteri(3553, 10243, var7);
        ((Buffer)var9.put(par1, var8, var8)).position(0).limit(var8);
        GlStateManager.bindTexture(par0.norm);
        GL11.glTexImage2D(3553, 0, 6408, par2, par3, 0, 32993, 33639, var9);
        GL11.glTexParameteri(3553, 10241, var6);
        GL11.glTexParameteri(3553, 10240, var6);
        GL11.glTexParameteri(3553, 10242, var7);
        GL11.glTexParameteri(3553, 10243, var7);
        ((Buffer)var9.put(par1, var8 * 2, var8)).position(0).limit(var8);
        GlStateManager.bindTexture(par0.spec);
        GL11.glTexImage2D(3553, 0, 6408, par2, par3, 0, 32993, 33639, var9);
        GL11.glTexParameteri(3553, 10241, var6);
        GL11.glTexParameteri(3553, 10240, var6);
        GL11.glTexParameteri(3553, 10242, var7);
        GL11.glTexParameteri(3553, 10243, var7);
        GlStateManager.bindTexture(par0.base);
    }

    public static void updateSubImage(
        MultiTexID par0, int[] par1, int par2, int par3, int par4, int par5, boolean par6, boolean par7
    ) {
        int var8 = par2 * par3;
        IntBuffer var9 = getIntBuffer(var8);
        ((Buffer)var9).clear();
        var9.put(par1, 0, var8);
        ((Buffer)var9).position(0).limit(var8);
        GlStateManager.bindTexture(par0.base);
        GL11.glTexParameteri(3553, 10241, 9728);
        GL11.glTexParameteri(3553, 10240, 9728);
        GL11.glTexParameteri(3553, 10242, 10497);
        GL11.glTexParameteri(3553, 10243, 10497);
        GL11.glTexSubImage2D(3553, 0, par4, par5, par2, par3, 32993, 33639, var9);
        if (par1.length == var8 * 3) {
            ((Buffer)var9).clear();
            ((Buffer)var9.put(par1, var8, var8)).position(0);
            ((Buffer)var9).position(0).limit(var8);
        }

        GlStateManager.bindTexture(par0.norm);
        GL11.glTexParameteri(3553, 10241, 9728);
        GL11.glTexParameteri(3553, 10240, 9728);
        GL11.glTexParameteri(3553, 10242, 10497);
        GL11.glTexParameteri(3553, 10243, 10497);
        GL11.glTexSubImage2D(3553, 0, par4, par5, par2, par3, 32993, 33639, var9);
        if (par1.length == var8 * 3) {
            ((Buffer)var9).clear();
            var9.put(par1, var8 * 2, var8);
            ((Buffer)var9).position(0).limit(var8);
        }

        GlStateManager.bindTexture(par0.spec);
        GL11.glTexParameteri(3553, 10241, 9728);
        GL11.glTexParameteri(3553, 10240, 9728);
        GL11.glTexParameteri(3553, 10242, 10497);
        GL11.glTexParameteri(3553, 10243, 10497);
        GL11.glTexSubImage2D(3553, 0, par4, par5, par2, par3, 32993, 33639, var9);
        GlStateManager.setActiveTexture(33984);
    }

    public static ResourceLocation getNSMapLocation(ResourceLocation par0, String par1) {
        if (par0 == null) {
            return null;
        }

        String var2 = par0.getResourcePath();
        String[] var3 = var2.split(".png");
        String var4 = var3[0];
        return new ResourceLocation(par0.getResourceDomain(), var4 + "_" + par1 + ".png");
    }

    public static void loadNSMap(IResourceManager par0, ResourceLocation par1, int par2, int par3, int[] par4) {
        if (Shaders.configNormalMap) {
            loadNSMap1(par0, getNSMapLocation(par1, "n"), par2, par3, par4, par2 * par3, -8421377);
        }

        if (Shaders.configSpecularMap) {
            loadNSMap1(par0, getNSMapLocation(par1, "s"), par2, par3, par4, par2 * par3 * 2, 0);
        }
    }

    private static void loadNSMap1(
        IResourceManager par0, ResourceLocation par1, int par2, int par3, int[] par4, int par5, int par6
    ) {
        if (!loadNSMapFile(par0, par1, par2, par3, par4, par5)) {
            Arrays.fill(par4, par5, par5 + par2 * par3, par6);
        }
    }

    private static boolean loadNSMapFile(
        IResourceManager par0, ResourceLocation par1, int par2, int par3, int[] par4, int par5
    ) {
        if (par1 == null) {
            return false;
        }

        try {
            IResource var6 = par0.getResource(par1);
            BufferedImage var7 = ImageIO.read(var6.getInputStream());
            if (var7 == null) {
                return false;
            } else if (var7.getWidth() == par2 && var7.getHeight() == par3) {
                var7.getRGB(0, 0, par2, par3, par4, par5, par2);
                return true;
            } else {
                return false;
            }
        } catch (IOException var8) {
            return false;
        }
    }

    public static int loadSimpleTexture(
        int par0,
        BufferedImage par1,
        boolean par2,
        boolean par3,
        IResourceManager par4,
        ResourceLocation par5,
        MultiTexID par6
    ) {
        int var7 = par1.getWidth();
        int var8 = par1.getHeight();
        int var9 = var7 * var8;
        int[] var10 = getIntArray(var9 * 3);
        par1.getRGB(0, 0, var7, var8, var10, 0, var7);
        loadNSMap(par4, par5, var7, var8, var10);
        setupTexture(par6, var10, var7, var8, par2, par3);
        return par0;
    }

    public static void mergeImage(int[] par0, int par1, int par2, int par3) {
    }

    public static int blendColor(int par0, int par1, int par2) {
        int var3 = 255 - par2;
        return ((par0 >>> 24 & 0xFF) * par2 + (par1 >>> 24 & 0xFF) * var3) / 255 << 24
            | ((par0 >>> 16 & 0xFF) * par2 + (par1 >>> 16 & 0xFF) * var3) / 255 << 16
            | ((par0 >>> 8 & 0xFF) * par2 + (par1 >>> 8 & 0xFF) * var3) / 255 << 8
            | ((par0 >>> 0 & 0xFF) * par2 + (par1 >>> 0 & 0xFF) * var3) / 255 << 0;
    }

    public static void loadLayeredTexture(LayeredTexture par0, IResourceManager par1, List par2) {
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int[] var6 = null;

        for (Object var8 : par2) {
            if (var8 != null) {
                try {
                    ResourceLocation var9 = new ResourceLocation((String)var8);
                    InputStream var10 = par1.getResource(var9).getInputStream();
                    BufferedImage var11 = ImageIO.read(var10);
                    if (var5 == 0) {
                        var3 = var11.getWidth();
                        var4 = var11.getHeight();
                        var5 = var3 * var4;
                        var6 = createAIntImage(var5, 0);
                    }

                    int[] var12 = getIntArray(var5 * 3);
                    var11.getRGB(0, 0, var3, var4, var12, 0, var3);
                    loadNSMap(par1, var9, var3, var4, var12);

                    for (int var13 = 0; var13 < var5; var13++) {
                        int var14 = var12[var13] >>> 24 & 0xFF;
                        var6[var5 * 0 + var13] = blendColor(var12[var5 * 0 + var13], var6[var5 * 0 + var13], var14);
                        var6[var5 * 1 + var13] = blendColor(var12[var5 * 1 + var13], var6[var5 * 1 + var13], var14);
                        var6[var5 * 2 + var13] = blendColor(var12[var5 * 2 + var13], var6[var5 * 2 + var13], var14);
                    }
                } catch (IOException var15) {
                    var15.printStackTrace();
                }
            }
        }

        setupTexture(par0.getMultiTexID(), var6, var3, var4, false, false);
    }

    public static void updateTextureMinMagFilter() {
        TextureManager var0 = Minecraft.getMinecraft().getTextureManager();
        ITextureObject var1 = var0.getTexture(TextureMap.locationBlocksTexture);
        if (var1 != null) {
            MultiTexID var2 = var1.getMultiTexID();
            GlStateManager.bindTexture(var2.base);
            GL11.glTexParameteri(3553, 10241, Shaders.texMinFilValue[Shaders.configTexMinFilB]);
            GL11.glTexParameteri(3553, 10240, Shaders.texMagFilValue[Shaders.configTexMagFilB]);
            GlStateManager.bindTexture(var2.norm);
            GL11.glTexParameteri(3553, 10241, Shaders.texMinFilValue[Shaders.configTexMinFilN]);
            GL11.glTexParameteri(3553, 10240, Shaders.texMagFilValue[Shaders.configTexMagFilN]);
            GlStateManager.bindTexture(var2.spec);
            GL11.glTexParameteri(3553, 10241, Shaders.texMinFilValue[Shaders.configTexMinFilS]);
            GL11.glTexParameteri(3553, 10240, Shaders.texMagFilValue[Shaders.configTexMagFilS]);
            GlStateManager.bindTexture(0);
        }
    }

    public static int[][] getFrameTexData(int[][] par0, int par1, int par2, int par3) {
        int var4 = par0.length;
        int[][] var5 = new int[var4][];

        for (int var6 = 0; var6 < var4; var6++) {
            int[] var7 = par0[var6];
            if (var7 != null) {
                int var8 = (par1 >> var6) * (par2 >> var6);
                int[] var9 = new int[var8 * 3];
                var5[var6] = var9;
                int var10 = var7.length / 3;
                int var11 = var8 * par3;
                int var12 = 0;
                System.arraycopy(var7, var11, var9, var12, var8);
                var11 += var10;
                var12 += var8;
                System.arraycopy(var7, var11, var9, var12, var8);
                var11 += var10;
                var12 += var8;
                System.arraycopy(var7, var11, var9, var12, var8);
            }
        }

        return var5;
    }

    public static int[][] prepareAF(TextureAtlasSprite par0, int[][] par1, int par2, int par3) {
        boolean var4 = true;
        return par1;
    }

    public static void fixTransparentColor(TextureAtlasSprite par0, int[] par1) {
    }
}
