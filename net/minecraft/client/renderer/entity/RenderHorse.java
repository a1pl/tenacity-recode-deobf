package net.minecraft.client.renderer.entity;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelHorse;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.LayeredTexture;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.util.ResourceLocation;

public class RenderHorse extends RenderLiving<EntityHorse> {
    private static final Map<String, ResourceLocation> field_110852_a = Maps.newHashMap();
    private static final ResourceLocation whiteHorseTextures = new ResourceLocation(
        "textures/entity/horse/horse_white.png"
    );
    private static final ResourceLocation muleTextures = new ResourceLocation("textures/entity/horse/mule.png");
    private static final ResourceLocation donkeyTextures = new ResourceLocation("textures/entity/horse/donkey.png");
    private static final ResourceLocation zombieHorseTextures = new ResourceLocation(
        "textures/entity/horse/horse_zombie.png"
    );
    private static final ResourceLocation skeletonHorseTextures = new ResourceLocation(
        "textures/entity/horse/horse_skeleton.png"
    );

    public RenderHorse(RenderManager par0, ModelHorse par1, float par2) {
        super(par0, par1, par2);
    }

    protected void preRenderCallback(EntityHorse par0, float par1) {
        float var3 = 1.0F;
        int var4 = par0.getHorseType();
        if (var4 == 1) {
            var3 *= 0.87F;
        } else if (var4 == 2) {
            var3 *= 0.92F;
        }

        GlStateManager.scale(var3, var3, var3);
        super.preRenderCallback(par0, par1);
    }

    protected ResourceLocation getEntityTexture(EntityHorse par0) {
        if (!par0.func_110239_cn()) {
            switch (par0.getHorseType()) {
                case 0:
                default:
                    return whiteHorseTextures;
                case 1:
                    return donkeyTextures;
                case 2:
                    return muleTextures;
                case 3:
                    return zombieHorseTextures;
                case 4:
                    return skeletonHorseTextures;
            }
        } else {
            return this.func_110848_b(par0);
        }
    }

    private ResourceLocation func_110848_b(EntityHorse par0) {
        String var2 = par0.getHorseTexture();
        if (!par0.func_175507_cI()) {
            return null;
        }

        ResourceLocation var3 = field_110852_dev.tenacity.get(var2);
        if (var3 == null) {
            var3 = new ResourceLocation(var2);
            Minecraft.getMinecraft()
                .getTextureManager()
                .loadTexture(var3, new LayeredTexture(par0.getVariantTexturePaths()));
            field_110852_dev.tenacity.put(var2, var3);
        }

        return var3;
    }
}
