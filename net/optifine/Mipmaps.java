package net.optifine;

import java.awt.Dimension;
import java.nio.Buffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.src.Config;
import net.optifine.util.TextureUtils;
import org.lwjgl.opengl.GL11;

public class Mipmaps {
    private final String iconName;
    private final int width;
    private final int height;
    private final int[] data;
    private final boolean direct;
    private int[][] mipmapDatas;
    private IntBuffer[] mipmapBuffers;
    private Dimension[] mipmapDimensions;

    public Mipmaps(String par0, int par1, int par2, int[] par3, boolean par4) {
        this.iconName = par0;
        this.width = par1;
        this.height = par2;
        this.data = par3;
        this.direct = par4;
        this.mipmapDimensions = makeMipmapDimensions(par1, par2, par0);
        this.mipmapDatas = generateMipMapData(par3, par1, par2, this.mipmapDimensions);
        if (par4) {
            this.mipmapBuffers = makeMipmapBuffers(this.mipmapDimensions, this.mipmapDatas);
        }
    }

    public static Dimension[] makeMipmapDimensions(int par0, int par1, String par2) {
        int var3 = TextureUtils.ceilPowerOfTwo(par0);
        int var4 = TextureUtils.ceilPowerOfTwo(par1);
        if (var3 == par0 && var4 == par1) {
            ArrayList var5 = new ArrayList();
            int var6 = var3;
            int var7 = var4;

            while (true) {
                var6 /= 2;
                var7 /= 2;
                if (var6 <= 0 && var7 <= 0) {
                    return var5.toArray(new Dimension[var5.size()]);
                }

                if (var6 <= 0) {
                    var6 = 1;
                }

                if (var7 <= 0) {
                    var7 = 1;
                }

                int var8 = var6 * var7 * 4;
                Dimension var9 = new Dimension(var6, var7);
                var5.add(var9);
            }
        } else {
            Config.warn(
                "Mipmaps not possible (power of 2 dimensions needed), texture: " + par2 + ", dim: " + par0 + "x" + par1
            );
            return new Dimension[0];
        }
    }

    public static int[][] generateMipMapData(int[] par0, int par1, int par2, Dimension[] par3) {
        int[] var4 = par0;
        int var5 = par1;
        boolean var6 = true;
        int[][] var7 = new int[par3.length][];

        for (int var8 = 0; var8 < par3.length; var8++) {
            Dimension var9 = par3[var8];
            int var10 = var9.width;
            int var11 = var9.height;
            int[] var12 = new int[var10 * var11];
            var7[var8] = var12;
            int var13 = var8 + 1;
            if (var6) {
                for (int var14 = 0; var14 < var10; var14++) {
                    for (int var15 = 0; var15 < var11; var15++) {
                        int var16 = var4[var14 * 2 + 0 + (var15 * 2 + 0) * var5];
                        int var17 = var4[var14 * 2 + 1 + (var15 * 2 + 0) * var5];
                        int var18 = var4[var14 * 2 + 1 + (var15 * 2 + 1) * var5];
                        int var19 = var4[var14 * 2 + 0 + (var15 * 2 + 1) * var5];
                        int var20 = alphaBlend(var16, var17, var18, var19);
                        var12[var14 + var15 * var10] = var20;
                    }
                }
            }

            var4 = var12;
            var5 = var10;
            if (var10 <= 1 || var11 <= 1) {
                var6 = false;
            }
        }

        return var7;
    }

    public static int alphaBlend(int par0, int par1, int par2, int par3) {
        int var4 = alphaBlend(par0, par1);
        int var5 = alphaBlend(par2, par3);
        return alphaBlend(var4, var5);
    }

    private static int alphaBlend(int par0, int par1) {
        int var2 = (par0 & 0xFF000000) >> 24 & 0xFF;
        int var3 = (par1 & 0xFF000000) >> 24 & 0xFF;
        int var4 = (var2 + var3) / 2;
        if (var2 == 0 && var3 == 0) {
            var2 = 1;
            var3 = 1;
        } else {
            if (var2 == 0) {
                par0 = par1;
                var4 /= 2;
            }

            if (var3 == 0) {
                par1 = par0;
                var4 /= 2;
            }
        }

        int var5 = (par0 >> 16 & 0xFF) * var2;
        int var6 = (par0 >> 8 & 0xFF) * var2;
        int var7 = (par0 & 0xFF) * var2;
        int var8 = (par1 >> 16 & 0xFF) * var3;
        int var9 = (par1 >> 8 & 0xFF) * var3;
        int var10 = (par1 & 0xFF) * var3;
        int var11 = (var5 + var8) / (var2 + var3);
        int var12 = (var6 + var9) / (var2 + var3);
        int var13 = (var7 + var10) / (var2 + var3);
        return var4 << 24 | var11 << 16 | var12 << 8 | var13;
    }

    private int averageColor(int par0, int par1) {
        int var3 = (par0 & 0xFF000000) >> 24 & 0xFF;
        int var4 = (par1 & 0xFF000000) >> 24 & 0xFF;
        return (var3 + var4 >> 1 << 24) + ((par0 & 16711422) + (par1 & 16711422) >> 1);
    }

    public static IntBuffer[] makeMipmapBuffers(Dimension[] par0, int[][] par1) {
        if (par0 == null) {
            return null;
        }

        IntBuffer[] var2 = new IntBuffer[par0.length];

        for (int var3 = 0; var3 < par0.length; var3++) {
            Dimension var4 = par0[var3];
            int var5 = var4.width * var4.height;
            IntBuffer var6 = GLAllocation.createDirectIntBuffer(var5);
            int[] var7 = par1[var3];
            ((Buffer)var6).clear();
            var6.put(var7);
            ((Buffer)var6).clear();
            var2[var3] = var6;
        }

        return var2;
    }

    public static void allocateMipmapTextures(int par0, int par1, String par2) {
        Dimension[] var3 = makeMipmapDimensions(par0, par1, par2);

        for (int var4 = 0; var4 < var3.length; var4++) {
            Dimension var5 = var3[var4];
            int var6 = var5.width;
            int var7 = var5.height;
            int var8 = var4 + 1;
            GL11.glTexImage2D(3553, var8, 6408, var6, var7, 0, 32993, 33639, (IntBuffer)null);
        }
    }
}
