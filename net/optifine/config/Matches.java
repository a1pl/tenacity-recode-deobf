package net.optifine.config;

import net.minecraft.block.state.BlockStateBase;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.world.biome.BiomeGenBase;

public class Matches {
    public static boolean block(BlockStateBase par0, MatchBlock[] par1) {
        if (par1 == null) {
            return true;
        }

        for (int var2 = 0; var2 < par1.length; var2++) {
            MatchBlock var3 = par1[var2];
            if (var3.matches(par0)) {
                return true;
            }
        }

        return false;
    }

    public static boolean block(int par0, int par1, MatchBlock[] par2) {
        if (par2 == null) {
            return true;
        }

        for (int var3 = 0; var3 < par2.length; var3++) {
            MatchBlock var4 = par2[var3];
            if (var4.matches(par0, par1)) {
                return true;
            }
        }

        return false;
    }

    public static boolean blockId(int par0, MatchBlock[] par1) {
        if (par1 == null) {
            return true;
        }

        for (int var2 = 0; var2 < par1.length; var2++) {
            MatchBlock var3 = par1[var2];
            if (var3.getBlockId() == par0) {
                return true;
            }
        }

        return false;
    }

    public static boolean metadata(int par0, int[] par1) {
        if (par1 == null) {
            return true;
        }

        for (int var2 = 0; var2 < par1.length; var2++) {
            if (par1[var2] == par0) {
                return true;
            }
        }

        return false;
    }

    public static boolean sprite(TextureAtlasSprite par0, TextureAtlasSprite[] par1) {
        if (par1 == null) {
            return true;
        }

        for (int var2 = 0; var2 < par1.length; var2++) {
            if (par1[var2] == par0) {
                return true;
            }
        }

        return false;
    }

    public static boolean biome(BiomeGenBase par0, BiomeGenBase[] par1) {
        if (par1 == null) {
            return true;
        }

        for (int var2 = 0; var2 < par1.length; var2++) {
            if (par1[var2] == par0) {
                return true;
            }
        }

        return false;
    }
}
