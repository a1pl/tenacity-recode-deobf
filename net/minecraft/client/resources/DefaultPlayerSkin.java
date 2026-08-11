package net.minecraft.client.resources;

import java.util.UUID;
import net.minecraft.util.ResourceLocation;

public class DefaultPlayerSkin {
    private static final ResourceLocation TEXTURE_STEVE = new ResourceLocation("textures/entity/steve.png");
    private static final ResourceLocation TEXTURE_ALEX = new ResourceLocation("textures/entity/alex.png");

    public static ResourceLocation getDefaultSkinLegacy() {
        return TEXTURE_STEVE;
    }

    public static ResourceLocation getDefaultSkin(UUID par0) {
        return isSlimSkin(par0) ? TEXTURE_ALEX : TEXTURE_STEVE;
    }

    public static String getSkinType(UUID par0) {
        return isSlimSkin(par0) ? "slim" : "default";
    }

    private static boolean isSlimSkin(UUID par0) {
        return (par0.hashCode() & 1) == 1;
    }
}
