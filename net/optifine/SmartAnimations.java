package net.optifine;

import java.util.BitSet;
import net.minecraft.src.Config;
import net.optifine.shaders.Shaders;

public class SmartAnimations {
    private static boolean active;
    private static BitSet spritesRendered = new BitSet();
    private static BitSet texturesRendered = new BitSet();

    public static boolean isActive() {
        return active && !Shaders.isShadowPass;
    }

    public static void update() {
        active = Config.getGameSettings().ofSmartAnimations;
    }

    public static void spriteRendered(int par0) {
        if (par0 >= 0) {
            spritesRendered.set(par0);
        }
    }

    public static void spritesRendered(BitSet par0) {
        if (par0 != null) {
            spritesRendered.or(par0);
        }
    }

    public static boolean isSpriteRendered(int par0) {
        return par0 < 0 ? false : spritesRendered.get(par0);
    }

    public static void resetSpritesRendered() {
        spritesRendered.clear();
    }

    public static void textureRendered(int par0) {
        if (par0 >= 0) {
            texturesRendered.set(par0);
        }
    }

    public static boolean isTextureRendered(int par0) {
        return par0 < 0 ? false : texturesRendered.get(par0);
    }

    public static void resetTexturesRendered() {
        texturesRendered.clear();
    }
}
