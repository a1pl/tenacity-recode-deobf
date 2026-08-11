package net.optifine;

import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.src.Config;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;

public class NaturalProperties {
    public int rotation = 1;
    public boolean flip = false;
    private Map[] quadMaps = new Map[8];

    public NaturalProperties(String par0) {
        if (par0.equals("4")) {
            this.rotation = 4;
        } else if (par0.equals("2")) {
            this.rotation = 2;
        } else if (par0.equals("F")) {
            this.flip = true;
        } else if (par0.equals("4F")) {
            this.rotation = 4;
            this.flip = true;
        } else if (par0.equals("2F")) {
            this.rotation = 2;
            this.flip = true;
        } else {
            Config.warn("NaturalTextures: Unknown type: " + par0);
        }
    }

    public boolean isValid() {
        return this.rotation != 2 && this.rotation != 4 ? this.flip : true;
    }

    public synchronized BakedQuad getQuad(BakedQuad par0, int par1, boolean par2) {
        int var4 = par1;
        if (par2) {
            var4 = par1 | 4;
        }

        if (var4 > 0 && var4 < this.quadMaps.length) {
            Map var5 = this.quadMaps[var4];
            if (var5 == null) {
                var5 = new IdentityHashMap(1);
                this.quadMaps[var4] = var5;
            }

            BakedQuad var6 = (BakedQuad)var5.get(par0);
            if (var6 == null) {
                var6 = this.makeQuad(par0, par1, par2);
                var5.put(par0, var6);
            }

            return var6;
        } else {
            return par0;
        }
    }

    private BakedQuad makeQuad(BakedQuad par0, int par1, boolean par2) {
        int[] var4 = par0.getVertexData();
        int var5 = par0.getTintIndex();
        EnumFacing var6 = par0.getFace();
        TextureAtlasSprite var7 = par0.getSprite();
        if (!this.isFullSprite(par0)) {
            par1 = 0;
        }

        var4 = this.transformVertexData(var4, par1, par2);
        return new BakedQuad(var4, var5, var6, var7);
    }

    private int[] transformVertexData(int[] par0, int par1, boolean par2) {
        int[] var4 = (int[])par0.clone();
        int var5 = 4 - par1;
        if (par2) {
            var5 += 3;
        }

        var5 %= 4;
        int var6 = var4.length / 4;

        for (int var7 = 0; var7 < 4; var7++) {
            int var8 = var7 * var6;
            int var9 = var5 * var6;
            var4[var9 + 4] = par0[var8 + 4];
            var4[var9 + 4 + 1] = par0[var8 + 4 + 1];
            if (par2) {
                if (--var5 < 0) {
                    var5 = 3;
                }
            } else if (++var5 > 3) {
                var5 = 0;
            }
        }

        return var4;
    }

    private boolean isFullSprite(BakedQuad par0) {
        TextureAtlasSprite var2 = par0.getSprite();
        float var3 = var2.getMinU();
        float var4 = var2.getMaxU();
        float var5 = var4 - var3;
        float var6 = var5 / 256.0F;
        float var7 = var2.getMinV();
        float var8 = var2.getMaxV();
        float var9 = var8 - var7;
        float var10 = var9 / 256.0F;
        int[] var11 = par0.getVertexData();
        int var12 = var11.length / 4;

        for (int var13 = 0; var13 < 4; var13++) {
            int var14 = var13 * var12;
            float var15 = Float.intBitsToFloat(var11[var14 + 4]);
            float var16 = Float.intBitsToFloat(var11[var14 + 4 + 1]);
            if (!this.equalsDelta(var15, var3, var6) && !this.equalsDelta(var15, var4, var6)) {
                return false;
            }

            if (!this.equalsDelta(var16, var7, var10) && !this.equalsDelta(var16, var8, var10)) {
                return false;
            }
        }

        return true;
    }

    private boolean equalsDelta(float par0, float par1, float par2) {
        float var4 = MathHelper.abs(par0 - par1);
        return var4 < par2;
    }
}
