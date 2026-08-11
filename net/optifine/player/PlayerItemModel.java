package net.optifine.player;

import java.awt.Dimension;
import java.awt.image.BufferedImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;

public class PlayerItemModel {
    private Dimension textureSize = null;
    private boolean usePlayerTexture = false;
    private PlayerItemRenderer[] modelRenderers = new PlayerItemRenderer[0];
    private ResourceLocation textureLocation = null;
    private BufferedImage textureImage = null;
    private DynamicTexture texture = null;
    private ResourceLocation locationMissing = new ResourceLocation("textures/blocks/wool_colored_red.png");
    public static final int ATTACH_BODY = 0;
    public static final int ATTACH_HEAD = 1;
    public static final int ATTACH_LEFT_ARM = 2;
    public static final int ATTACH_RIGHT_ARM = 3;
    public static final int ATTACH_LEFT_LEG = 4;
    public static final int ATTACH_RIGHT_LEG = 5;
    public static final int ATTACH_CAPE = 6;

    public PlayerItemModel(Dimension par0, boolean par1, PlayerItemRenderer[] par2) {
        this.textureSize = par0;
        this.usePlayerTexture = par1;
        this.modelRenderers = par2;
    }

    public void render(ModelBiped par0, AbstractClientPlayer par1, float par2, float par3) {
        TextureManager var5 = Config.getTextureManager();
        if (this.usePlayerTexture) {
            var5.bindTexture(par1.getLocationSkin());
        } else if (this.textureLocation != null) {
            if (this.texture == null && this.textureImage != null) {
                this.texture = new DynamicTexture(this.textureImage);
                Minecraft.getMinecraft().getTextureManager().loadTexture(this.textureLocation, this.texture);
            }

            var5.bindTexture(this.textureLocation);
        } else {
            var5.bindTexture(this.locationMissing);
        }

        for (int var6 = 0; var6 < this.modelRenderers.length; var6++) {
            PlayerItemRenderer var7 = this.modelRenderers[var6];
            GlStateManager.pushMatrix();
            if (par1.isSneaking()) {
                GlStateManager.translate(0.0F, 0.2F, 0.0F);
            }

            var7.render(par0, par2);
            GlStateManager.popMatrix();
        }
    }

    public static ModelRenderer getAttachModel(ModelBiped par0, int par1) {
        switch (par1) {
            case 0:
                return par0.bipedBody;
            case 1:
                return par0.bipedHead;
            case 2:
                return par0.bipedLeftArm;
            case 3:
                return par0.bipedRightArm;
            case 4:
                return par0.bipedLeftLeg;
            case 5:
                return par0.bipedRightLeg;
            default:
                return null;
        }
    }

    public BufferedImage getTextureImage() {
        return this.textureImage;
    }

    public void setTextureImage(BufferedImage par0) {
        this.textureImage = par0;
    }

    public DynamicTexture getTexture() {
        return this.texture;
    }

    public ResourceLocation getTextureLocation() {
        return this.textureLocation;
    }

    public void setTextureLocation(ResourceLocation par0) {
        this.textureLocation = par0;
    }

    public boolean isUsePlayerTexture() {
        return this.usePlayerTexture;
    }
}
