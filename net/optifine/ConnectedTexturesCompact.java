package net.optifine;

import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.optifine.render.RenderEnv;

public class ConnectedTexturesCompact {
    private static final int COMPACT_NONE = 0;
    private static final int COMPACT_ALL = 1;
    private static final int COMPACT_V = 2;
    private static final int COMPACT_H = 3;
    private static final int COMPACT_HV = 4;

    public static BakedQuad[] getConnectedTextureCtmCompact(
        int par0, ConnectedProperties par1, int par2, BakedQuad par3, RenderEnv par4
    ) {
        if (par1.ctmTileIndexes != null && par0 >= 0 && par0 < par1.ctmTileIndexes.length) {
            int var5 = par1.ctmTileIndexes[par0];
            if (var5 >= 0 && var5 <= par1.tileIcons.length) {
                return getQuadsCompact(var5, par1.tileIcons, par3, par4);
            }
        }

        switch (par0) {
            case 1:
                return getQuadsCompactH(0, 3, par1.tileIcons, par2, par3, par4);
            case 2:
                return getQuadsCompact(3, par1.tileIcons, par3, par4);
            case 3:
                return getQuadsCompactH(3, 0, par1.tileIcons, par2, par3, par4);
            case 4:
                return getQuadsCompact4(0, 3, 2, 4, par1.tileIcons, par2, par3, par4);
            case 5:
                return getQuadsCompact4(3, 0, 4, 2, par1.tileIcons, par2, par3, par4);
            case 6:
                return getQuadsCompact4(2, 4, 2, 4, par1.tileIcons, par2, par3, par4);
            case 7:
                return getQuadsCompact4(3, 3, 4, 4, par1.tileIcons, par2, par3, par4);
            case 8:
                return getQuadsCompact4(4, 1, 4, 4, par1.tileIcons, par2, par3, par4);
            case 9:
                return getQuadsCompact4(4, 4, 4, 1, par1.tileIcons, par2, par3, par4);
            case 10:
                return getQuadsCompact4(1, 4, 1, 4, par1.tileIcons, par2, par3, par4);
            case 11:
                return getQuadsCompact4(1, 1, 4, 4, par1.tileIcons, par2, par3, par4);
            case 12:
                return getQuadsCompactV(0, 2, par1.tileIcons, par2, par3, par4);
            case 13:
                return getQuadsCompact4(0, 3, 2, 1, par1.tileIcons, par2, par3, par4);
            case 14:
                return getQuadsCompactV(3, 1, par1.tileIcons, par2, par3, par4);
            case 15:
                return getQuadsCompact4(3, 0, 1, 2, par1.tileIcons, par2, par3, par4);
            case 16:
                return getQuadsCompact4(2, 4, 0, 3, par1.tileIcons, par2, par3, par4);
            case 17:
                return getQuadsCompact4(4, 2, 3, 0, par1.tileIcons, par2, par3, par4);
            case 18:
                return getQuadsCompact4(4, 4, 3, 3, par1.tileIcons, par2, par3, par4);
            case 19:
                return getQuadsCompact4(4, 2, 4, 2, par1.tileIcons, par2, par3, par4);
            case 20:
                return getQuadsCompact4(1, 4, 4, 4, par1.tileIcons, par2, par3, par4);
            case 21:
                return getQuadsCompact4(4, 4, 1, 4, par1.tileIcons, par2, par3, par4);
            case 22:
                return getQuadsCompact4(4, 4, 1, 1, par1.tileIcons, par2, par3, par4);
            case 23:
                return getQuadsCompact4(4, 1, 4, 1, par1.tileIcons, par2, par3, par4);
            case 24:
                return getQuadsCompact(2, par1.tileIcons, par3, par4);
            case 25:
                return getQuadsCompactH(2, 1, par1.tileIcons, par2, par3, par4);
            case 26:
                return getQuadsCompact(1, par1.tileIcons, par3, par4);
            case 27:
                return getQuadsCompactH(1, 2, par1.tileIcons, par2, par3, par4);
            case 28:
                return getQuadsCompact4(2, 4, 2, 1, par1.tileIcons, par2, par3, par4);
            case 29:
                return getQuadsCompact4(3, 3, 1, 4, par1.tileIcons, par2, par3, par4);
            case 30:
                return getQuadsCompact4(2, 1, 2, 4, par1.tileIcons, par2, par3, par4);
            case 31:
                return getQuadsCompact4(3, 3, 4, 1, par1.tileIcons, par2, par3, par4);
            case 32:
                return getQuadsCompact4(1, 1, 1, 4, par1.tileIcons, par2, par3, par4);
            case 33:
                return getQuadsCompact4(1, 1, 4, 1, par1.tileIcons, par2, par3, par4);
            case 34:
                return getQuadsCompact4(4, 1, 1, 4, par1.tileIcons, par2, par3, par4);
            case 35:
                return getQuadsCompact4(1, 4, 4, 1, par1.tileIcons, par2, par3, par4);
            case 36:
                return getQuadsCompactV(2, 0, par1.tileIcons, par2, par3, par4);
            case 37:
                return getQuadsCompact4(2, 1, 0, 3, par1.tileIcons, par2, par3, par4);
            case 38:
                return getQuadsCompactV(1, 3, par1.tileIcons, par2, par3, par4);
            case 39:
                return getQuadsCompact4(1, 2, 3, 0, par1.tileIcons, par2, par3, par4);
            case 40:
                return getQuadsCompact4(4, 1, 3, 3, par1.tileIcons, par2, par3, par4);
            case 41:
                return getQuadsCompact4(1, 2, 4, 2, par1.tileIcons, par2, par3, par4);
            case 42:
                return getQuadsCompact4(1, 4, 3, 3, par1.tileIcons, par2, par3, par4);
            case 43:
                return getQuadsCompact4(4, 2, 1, 2, par1.tileIcons, par2, par3, par4);
            case 44:
                return getQuadsCompact4(1, 4, 1, 1, par1.tileIcons, par2, par3, par4);
            case 45:
                return getQuadsCompact4(4, 1, 1, 1, par1.tileIcons, par2, par3, par4);
            case 46:
                return getQuadsCompact(4, par1.tileIcons, par3, par4);
            default:
                return getQuadsCompact(0, par1.tileIcons, par3, par4);
        }
    }

    private static BakedQuad[] getQuadsCompactH(
        int par0, int par1, TextureAtlasSprite[] par2, int par3, BakedQuad par4, RenderEnv par5
    ) {
        return getQuadsCompact(
            ConnectedTexturesCompact.Dir.LEFT, par0, ConnectedTexturesCompact.Dir.RIGHT, par1, par2, par3, par4, par5
        );
    }

    private static BakedQuad[] getQuadsCompactV(
        int par0, int par1, TextureAtlasSprite[] par2, int par3, BakedQuad par4, RenderEnv par5
    ) {
        return getQuadsCompact(
            ConnectedTexturesCompact.Dir.UP, par0, ConnectedTexturesCompact.Dir.DOWN, par1, par2, par3, par4, par5
        );
    }

    private static BakedQuad[] getQuadsCompact4(
        int par0, int par1, int par2, int par3, TextureAtlasSprite[] par4, int par5, BakedQuad par6, RenderEnv par7
    ) {
        return par0 == par1
            ? (
                par2 == par3
                    ? getQuadsCompact(
                        ConnectedTexturesCompact.Dir.UP,
                        par0,
                        ConnectedTexturesCompact.Dir.DOWN,
                        par2,
                        par4,
                        par5,
                        par6,
                        par7
                    )
                    : getQuadsCompact(
                        ConnectedTexturesCompact.Dir.UP,
                        par0,
                        ConnectedTexturesCompact.Dir.DOWN_LEFT,
                        par2,
                        ConnectedTexturesCompact.Dir.DOWN_RIGHT,
                        par3,
                        par4,
                        par5,
                        par6,
                        par7
                    )
            )
            : (
                par2 == par3
                    ? getQuadsCompact(
                        ConnectedTexturesCompact.Dir.UP_LEFT,
                        par0,
                        ConnectedTexturesCompact.Dir.UP_RIGHT,
                        par1,
                        ConnectedTexturesCompact.Dir.DOWN,
                        par2,
                        par4,
                        par5,
                        par6,
                        par7
                    )
                    : (
                        par0 == par2
                            ? (
                                par1 == par3
                                    ? getQuadsCompact(
                                        ConnectedTexturesCompact.Dir.LEFT,
                                        par0,
                                        ConnectedTexturesCompact.Dir.RIGHT,
                                        par1,
                                        par4,
                                        par5,
                                        par6,
                                        par7
                                    )
                                    : getQuadsCompact(
                                        ConnectedTexturesCompact.Dir.LEFT,
                                        par0,
                                        ConnectedTexturesCompact.Dir.UP_RIGHT,
                                        par1,
                                        ConnectedTexturesCompact.Dir.DOWN_RIGHT,
                                        par3,
                                        par4,
                                        par5,
                                        par6,
                                        par7
                                    )
                            )
                            : (
                                par1 == par3
                                    ? getQuadsCompact(
                                        ConnectedTexturesCompact.Dir.UP_LEFT,
                                        par0,
                                        ConnectedTexturesCompact.Dir.DOWN_LEFT,
                                        par2,
                                        ConnectedTexturesCompact.Dir.RIGHT,
                                        par1,
                                        par4,
                                        par5,
                                        par6,
                                        par7
                                    )
                                    : getQuadsCompact(
                                        ConnectedTexturesCompact.Dir.UP_LEFT,
                                        par0,
                                        ConnectedTexturesCompact.Dir.UP_RIGHT,
                                        par1,
                                        ConnectedTexturesCompact.Dir.DOWN_LEFT,
                                        par2,
                                        ConnectedTexturesCompact.Dir.DOWN_RIGHT,
                                        par3,
                                        par4,
                                        par5,
                                        par6,
                                        par7
                                    )
                            )
                    )
            );
    }

    private static BakedQuad[] getQuadsCompact(int par0, TextureAtlasSprite[] par1, BakedQuad par2, RenderEnv par3) {
        TextureAtlasSprite var4 = par1[par0];
        return ConnectedTextures.getQuads(var4, par2, par3);
    }

    private static BakedQuad[] getQuadsCompact(
        ConnectedTexturesCompact.Dir par0,
        int par1,
        ConnectedTexturesCompact.Dir par2,
        int par3,
        TextureAtlasSprite[] par4,
        int par5,
        BakedQuad par6,
        RenderEnv par7
    ) {
        BakedQuad var8 = getQuadCompact(par4[par1], par0, par5, par6, par7);
        BakedQuad var9 = getQuadCompact(par4[par3], par2, par5, par6, par7);
        return par7.getArrayQuadsCtm(var8, var9);
    }

    private static BakedQuad[] getQuadsCompact(
        ConnectedTexturesCompact.Dir par0,
        int par1,
        ConnectedTexturesCompact.Dir par2,
        int par3,
        ConnectedTexturesCompact.Dir par4,
        int par5,
        TextureAtlasSprite[] par6,
        int par7,
        BakedQuad par8,
        RenderEnv par9
    ) {
        BakedQuad var10 = getQuadCompact(par6[par1], par0, par7, par8, par9);
        BakedQuad var11 = getQuadCompact(par6[par3], par2, par7, par8, par9);
        BakedQuad var12 = getQuadCompact(par6[par5], par4, par7, par8, par9);
        return par9.getArrayQuadsCtm(var10, var11, var12);
    }

    private static BakedQuad[] getQuadsCompact(
        ConnectedTexturesCompact.Dir par0,
        int par1,
        ConnectedTexturesCompact.Dir par2,
        int par3,
        ConnectedTexturesCompact.Dir par4,
        int par5,
        ConnectedTexturesCompact.Dir par6,
        int par7,
        TextureAtlasSprite[] par8,
        int par9,
        BakedQuad par10,
        RenderEnv par11
    ) {
        BakedQuad var12 = getQuadCompact(par8[par1], par0, par9, par10, par11);
        BakedQuad var13 = getQuadCompact(par8[par3], par2, par9, par10, par11);
        BakedQuad var14 = getQuadCompact(par8[par5], par4, par9, par10, par11);
        BakedQuad var15 = getQuadCompact(par8[par7], par6, par9, par10, par11);
        return par11.getArrayQuadsCtm(var12, var13, var14, var15);
    }

    private static BakedQuad getQuadCompact(
        TextureAtlasSprite par0, ConnectedTexturesCompact.Dir par1, int par2, BakedQuad par3, RenderEnv par4
    ) {
        switch (par1) {
            case UP:
                return getQuadCompact(par0, par1, 0, 0, 16, 8, par2, par3, par4);
            case UP_RIGHT:
                return getQuadCompact(par0, par1, 8, 0, 16, 8, par2, par3, par4);
            case RIGHT:
                return getQuadCompact(par0, par1, 8, 0, 16, 16, par2, par3, par4);
            case DOWN_RIGHT:
                return getQuadCompact(par0, par1, 8, 8, 16, 16, par2, par3, par4);
            case DOWN:
                return getQuadCompact(par0, par1, 0, 8, 16, 16, par2, par3, par4);
            case DOWN_LEFT:
                return getQuadCompact(par0, par1, 0, 8, 8, 16, par2, par3, par4);
            case LEFT:
                return getQuadCompact(par0, par1, 0, 0, 8, 16, par2, par3, par4);
            case UP_LEFT:
                return getQuadCompact(par0, par1, 0, 0, 8, 8, par2, par3, par4);
            default:
                return par3;
        }
    }

    private static BakedQuad getQuadCompact(
        TextureAtlasSprite par0,
        ConnectedTexturesCompact.Dir par1,
        int par2,
        int par3,
        int par4,
        int par5,
        int par6,
        BakedQuad par7,
        RenderEnv par8
    ) {
        Map[][] var9 = ConnectedTextures.getSpriteQuadCompactMaps();
        if (var9 == null) {
            return par7;
        }

        int var10 = par0.getIndexInMap();
        if (var10 >= 0 && var10 < var9.length) {
            Map[] var11 = var9[var10];
            if (var11 == null) {
                var11 = new Map[ConnectedTexturesCompact.Dir.VALUES.length];
                var9[var10] = var11;
            }

            Map var12 = var11[par1.ordinal()];
            if (var12 == null) {
                var12 = new IdentityHashMap(1);
                var11[par1.ordinal()] = var12;
            }

            BakedQuad var13 = (BakedQuad)var12.get(par7);
            if (var13 == null) {
                var13 = makeSpriteQuadCompact(par7, par0, par6, par2, par3, par4, par5);
                var12.put(par7, var13);
            }

            return var13;
        } else {
            return par7;
        }
    }

    private static BakedQuad makeSpriteQuadCompact(
        BakedQuad par0, TextureAtlasSprite par1, int par2, int par3, int par4, int par5, int par6
    ) {
        int[] var7 = (int[])par0.getVertexData().clone();
        TextureAtlasSprite var8 = par0.getSprite();

        for (int var9 = 0; var9 < 4; var9++) {
            fixVertexCompact(var7, var9, var8, par1, par2, par3, par4, par5, par6);
        }

        return new BakedQuad(var7, par0.getTintIndex(), par0.getFace(), par1);
    }

    private static void fixVertexCompact(
        int[] par0,
        int par1,
        TextureAtlasSprite par2,
        TextureAtlasSprite par3,
        int par4,
        int par5,
        int par6,
        int par7,
        int par8
    ) {
        int var9 = par0.length / 4;
        int var10 = var9 * par1;
        float var11 = Float.intBitsToFloat(par0[var10 + 4]);
        float var12 = Float.intBitsToFloat(par0[var10 + 4 + 1]);
        double var13 = par2.getSpriteU16(var11);
        double var15 = par2.getSpriteV16(var12);
        float var17 = Float.intBitsToFloat(par0[var10 + 0]);
        float var18 = Float.intBitsToFloat(par0[var10 + 1]);
        float var19 = Float.intBitsToFloat(par0[var10 + 2]);
        float var20;
        float var21;
        switch (par4) {
            case 0:
                var20 = var17;
                var21 = 1.0F - var19;
                break;
            case 1:
                var20 = var17;
                var21 = var19;
                break;
            case 2:
                var20 = 1.0F - var17;
                var21 = 1.0F - var18;
                break;
            case 3:
                var20 = var17;
                var21 = 1.0F - var18;
                break;
            case 4:
                var20 = var19;
                var21 = 1.0F - var18;
                break;
            case 5:
                var20 = 1.0F - var19;
                var21 = 1.0F - var18;
                break;
            default:
                return;
        }

        float var22 = 15.968F;
        float var23 = 15.968F;
        if (var13 < par5) {
            var20 = (float)(var20 + (par5 - var13) / var22);
            var13 = par5;
        }

        if (var13 > par7) {
            var20 = (float)(var20 - (var13 - par7) / var22);
            var13 = par7;
        }

        if (var15 < par6) {
            var21 = (float)(var21 + (par6 - var15) / var23);
            var15 = par6;
        }

        if (var15 > par8) {
            var21 = (float)(var21 - (var15 - par8) / var23);
            var15 = par8;
        }

        switch (par4) {
            case 0:
                var17 = var20;
                var19 = 1.0F - var21;
                break;
            case 1:
                var17 = var20;
                var19 = var21;
                break;
            case 2:
                var17 = 1.0F - var20;
                var18 = 1.0F - var21;
                break;
            case 3:
                var17 = var20;
                var18 = 1.0F - var21;
                break;
            case 4:
                var19 = var20;
                var18 = 1.0F - var21;
                break;
            case 5:
                var19 = 1.0F - var20;
                var18 = 1.0F - var21;
                break;
            default:
                return;
        }

        par0[var10 + 4] = Float.floatToRawIntBits(par3.getInterpolatedU(var13));
        par0[var10 + 4 + 1] = Float.floatToRawIntBits(par3.getInterpolatedV(var15));
        par0[var10 + 0] = Float.floatToRawIntBits(var17);
        par0[var10 + 1] = Float.floatToRawIntBits(var18);
        par0[var10 + 2] = Float.floatToRawIntBits(var19);
    }

    private enum Dir {
        UP,
        UP_RIGHT,
        RIGHT,
        DOWN_RIGHT,
        DOWN,
        DOWN_LEFT,
        LEFT,
        UP_LEFT;

        public static final ConnectedTexturesCompact.Dir[] VALUES = values();
    }
}
