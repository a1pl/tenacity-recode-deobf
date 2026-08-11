package net.minecraft.client.renderer;

import dev.tenacity.module.impl.misc.DelayRemover;
import dev.tenacity.utils.player.InventoryUtils;
import dev.tenacity.Client;
import dev.tenacity.module.impl.render.Animations;
import dev.tenacity.event.impl.render.ItemTransformEvent;
import dev.tenacity.module.impl.combat.KillAura;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.MapData;
import net.optifine.DynamicLights;
import net.optifine.shaders.Shaders;
import org.lwjgl.opengl.GL11;

public class ItemRenderer {
    private static final ResourceLocation RES_MAP_BACKGROUND = new ResourceLocation("textures/map/map_background.png");
    private static final ResourceLocation RES_UNDERWATER_OVERLAY = new ResourceLocation("textures/misc/underwater.png");
    private final Minecraft mc;
    private ItemStack itemToRender;
    private float equippedProgress;
    private float prevEquippedProgress;
    private final RenderManager renderManager;
    private final RenderItem itemRenderer;
    private int equippedItemSlot = -1;

    public ItemRenderer(Minecraft par0) {
        this.mc = par0;
        this.renderManager = par0.getRenderManager();
        this.itemRenderer = par0.getRenderItem();
    }

    public void renderItem(EntityLivingBase par0, ItemStack par1, ItemCameraTransforms.TransformType par2) {
        if (par1 != null) {
            Item var4 = par1.getItem();
            Block var5 = Block.getBlockFromItem(var4);
            GlStateManager.pushMatrix();
            if (this.itemRenderer.shouldRenderItemIn3D(par1)) {
                GlStateManager.scale(2.0F, 2.0F, 2.0F);
                if (this.isBlockTranslucent(var5) && (!Config.isShaders() || !Shaders.renderItemKeepDepthMask)) {
                    GlStateManager.depthMask(false);
                }
            }

            this.itemRenderer.renderItemModelForEntity(par1, par0, par2);
            if (this.isBlockTranslucent(var5)) {
                GlStateManager.depthMask(true);
            }

            GlStateManager.popMatrix();
        }
    }

    private boolean isBlockTranslucent(Block par0) {
        return par0 != null && par0.getBlockLayer() == EnumWorldBlockLayer.TRANSLUCENT;
    }

    private void rotateArroundXAndY(float par0, float par1) {
        GlStateManager.pushMatrix();
        GlStateManager.rotate(par0, 1.0F, 0.0F, 0.0F);
        GlStateManager.rotate(par1, 0.0F, 1.0F, 0.0F);
        RenderHelper.enableStandardItemLighting();
        GlStateManager.popMatrix();
    }

    private void setLightMapFromPlayer(AbstractClientPlayer par0) {
        int var2 = this.mc
            .theWorld
            .getCombinedLight(new BlockPos(par0.posX, par0.posY + par0.getEyeHeight(), par0.posZ), 0);
        if (Config.isDynamicLights()) {
            var2 = DynamicLights.getCombinedLight(this.mc.getRenderViewEntity(), var2);
        }

        float var3 = var2 & 65535;
        float var4 = var2 >> 16;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, var3, var4);
    }

    private void rotateWithPlayerRotations(EntityPlayerSP par0, float par1) {
        float var3 = par0.prevRenderArmPitch + (par0.renderArmPitch - par0.prevRenderArmPitch) * par1;
        float var4 = par0.prevRenderArmYaw + (par0.renderArmYaw - par0.prevRenderArmYaw) * par1;
        GlStateManager.rotate((par0.rotationPitch - var3) * 0.1F, 1.0F, 0.0F, 0.0F);
        GlStateManager.rotate((par0.rotationYaw - var4) * 0.1F, 0.0F, 1.0F, 0.0F);
    }

    private float getMapAngleFromPitch(float par0) {
        float var2 = 1.0F - par0 / 45.0F + 0.1F;
        var2 = MathHelper.clamp_float(var2, 0.0F, 1.0F);
        return -MathHelper.cos(var2 * (float) Math.PI) * 0.5F + 0.5F;
    }

    private void renderRightArm(RenderPlayer par0) {
        GlStateManager.pushMatrix();
        GlStateManager.rotate(54.0F, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(64.0F, 1.0F, 0.0F, 0.0F);
        GlStateManager.rotate(-62.0F, 0.0F, 0.0F, 1.0F);
        GlStateManager.translate(0.25F, -0.85F, 0.75F);
        par0.renderRightArm(this.mc.thePlayer);
        GlStateManager.popMatrix();
    }

    private void renderLeftArm(RenderPlayer par0) {
        GlStateManager.pushMatrix();
        GlStateManager.rotate(92.0F, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(45.0F, 1.0F, 0.0F, 0.0F);
        GlStateManager.rotate(41.0F, 0.0F, 0.0F, 1.0F);
        GlStateManager.translate(-0.3F, -1.1F, 0.45F);
        par0.renderLeftArm(this.mc.thePlayer);
        GlStateManager.popMatrix();
    }

    private void renderPlayerArms(AbstractClientPlayer par0) {
        this.mc.getTextureManager().bindTexture(par0.getLocationSkin());
        Render var2 = this.renderManager.getEntityRenderObject(this.mc.thePlayer);
        RenderPlayer var3 = (RenderPlayer)var2;
        if (!par0.isInvisible()) {
            GlStateManager.disableCull();
            this.renderRightArm(var3);
            this.renderLeftArm(var3);
            GlStateManager.enableCull();
        }
    }

    private void renderItemMap(AbstractClientPlayer par0, float par1, float par2, float par3) {
        float var5 = -0.4F * MathHelper.sin(MathHelper.sqrt_float(par3) * (float) Math.PI);
        float var6 = 0.2F * MathHelper.sin(MathHelper.sqrt_float(par3) * (float) Math.PI * 2.0F);
        float var7 = -0.2F * MathHelper.sin(par3 * (float) Math.PI);
        GlStateManager.translate(var5, var6, var7);
        float var8 = this.getMapAngleFromPitch(par1);
        GlStateManager.translate(0.0F, 0.04F, -0.72F);
        GlStateManager.translate(0.0F, par2 * -1.2F, 0.0F);
        GlStateManager.translate(0.0F, var8 * -0.5F, 0.0F);
        GlStateManager.rotate(90.0F, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(var8 * -85.0F, 0.0F, 0.0F, 1.0F);
        GlStateManager.rotate(0.0F, 1.0F, 0.0F, 0.0F);
        this.renderPlayerArms(par0);
        float var9 = MathHelper.sin(par3 * par3 * (float) Math.PI);
        float var10 = MathHelper.sin(MathHelper.sqrt_float(par3) * (float) Math.PI);
        GlStateManager.rotate(var9 * -20.0F, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(var10 * -20.0F, 0.0F, 0.0F, 1.0F);
        GlStateManager.rotate(var10 * -80.0F, 1.0F, 0.0F, 0.0F);
        GlStateManager.scale(0.38F, 0.38F, 0.38F);
        GlStateManager.rotate(90.0F, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(180.0F, 0.0F, 0.0F, 1.0F);
        GlStateManager.rotate(0.0F, 1.0F, 0.0F, 0.0F);
        GlStateManager.translate(-1.0F, -1.0F, 0.0F);
        GlStateManager.scale(0.015625F, 0.015625F, 0.015625F);
        this.mc.getTextureManager().bindTexture(RES_MAP_BACKGROUND);
        Tessellator var11 = Tessellator.getInstance();
        WorldRenderer var12 = var11.getWorldRenderer();
        GL11.glNormal3f(0.0F, 0.0F, -1.0F);
        var12.begin(7, DefaultVertexFormats.POSITION_TEX);
        var12.pos(-7.0, 135.0, 0.0).tex(0.0, 1.0).endVertex();
        var12.pos(135.0, 135.0, 0.0).tex(1.0, 1.0).endVertex();
        var12.pos(135.0, -7.0, 0.0).tex(1.0, 0.0).endVertex();
        var12.pos(-7.0, -7.0, 0.0).tex(0.0, 0.0).endVertex();
        var11.draw();
        MapData var13 = Items.filled_map.getMapData(this.itemToRender, this.mc.theWorld);
        if (var13 != null) {
            this.mc.entityRenderer.getMapItemRenderer().renderMap(var13, false);
        }
    }

    private void renderPlayerArm(AbstractClientPlayer par0, float par1, float par2) {
        float var4 = -0.3F * MathHelper.sin(MathHelper.sqrt_float(par2) * (float) Math.PI);
        float var5 = 0.4F * MathHelper.sin(MathHelper.sqrt_float(par2) * (float) Math.PI * 2.0F);
        float var6 = -0.4F * MathHelper.sin(par2 * (float) Math.PI);
        GlStateManager.translate(var4, var5, var6);
        GlStateManager.translate(0.64000005F, -0.6F, -0.71999997F);
        GlStateManager.translate(0.0F, par1 * -0.6F, 0.0F);
        GlStateManager.rotate(45.0F, 0.0F, 1.0F, 0.0F);
        float var7 = MathHelper.sin(par2 * par2 * (float) Math.PI);
        float var8 = MathHelper.sin(MathHelper.sqrt_float(par2) * (float) Math.PI);
        GlStateManager.rotate(var8 * 70.0F, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(var7 * -20.0F, 0.0F, 0.0F, 1.0F);
        this.mc.getTextureManager().bindTexture(par0.getLocationSkin());
        GlStateManager.translate(-1.0F, 3.6F, 3.5F);
        GlStateManager.rotate(120.0F, 0.0F, 0.0F, 1.0F);
        GlStateManager.rotate(200.0F, 1.0F, 0.0F, 0.0F);
        GlStateManager.rotate(-135.0F, 0.0F, 1.0F, 0.0F);
        GlStateManager.scale(1.0F, 1.0F, 1.0F);
        GlStateManager.translate(5.6F, 0.0F, 0.0F);
        Render var9 = this.renderManager.getEntityRenderObject(this.mc.thePlayer);
        GlStateManager.disableCull();
        RenderPlayer var10 = (RenderPlayer)var9;
        var10.renderRightArm(this.mc.thePlayer);
        GlStateManager.enableCull();
    }

    private void func_178103_d() {
        GlStateManager.translate(-0.5F, 0.2F, 0.0F);
        GlStateManager.rotate(30.0F, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(-80.0F, 1.0F, 0.0F, 0.0F);
        GlStateManager.rotate(60.0F, 0.0F, 1.0F, 0.0F);
    }

    private void func_178103_d(float par0) {
        GlStateManager.translate(-0.5F, par0, 0.0F);
        GlStateManager.rotate(30.0F, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(-80.0F, 1.0F, 0.0F, 0.0F);
        GlStateManager.rotate(60.0F, 0.0F, 1.0F, 0.0F);
    }

    private void doItemUsedTransformations(float par0) {
        float var2 = -0.4F * MathHelper.sin(MathHelper.sqrt_float(par0) * (float) Math.PI);
        float var3 = 0.2F * MathHelper.sin(MathHelper.sqrt_float(par0) * (float) Math.PI * 2.0F);
        float var4 = -0.2F * MathHelper.sin(par0 * (float) Math.PI);
        GlStateManager.translate(var2, var3, var4);
    }

    private void performDrinking(AbstractClientPlayer par0, float par1) {
        float var3 = par0.getItemInUseCount() - par1 + 1.0F;
        float var4 = var3 / this.itemToRender.getMaxItemUseDuration();
        float var5 = MathHelper.abs(MathHelper.cos(var3 / 4.0F * (float) Math.PI) * 0.1F);
        if (var4 >= 0.8F) {
            var5 = 0.0F;
        }

        GlStateManager.translate(0.0F, var5, 0.0F);
        float var6 = 1.0F - (float)Math.pow(var4, 27.0);
        GlStateManager.translate(var6 * 0.6F, var6 * -0.5F, var6 * 0.0F);
        GlStateManager.rotate(var6 * 90.0F, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(var6 * 10.0F, 1.0F, 0.0F, 0.0F);
        GlStateManager.rotate(var6 * 30.0F, 0.0F, 0.0F, 1.0F);
    }

    private void transformFirstPersonItem(float par0, float par1) {
        boolean var3 = Client.INSTANCE.isEnabled(Animations.class);
        double var4 = var3 ? 0.56 + Animations.x.getValue() * 0.01 : 0.56;
        double var6 = var3 ? 0.52 - Animations.y.getValue() * 0.01 : 0.52;
        double var8 = var3 ? 0.4 + Animations.size.getValue() * 0.01 : 0.4;
        GlStateManager.translate(var4, -var6, -0.71999997F);
        GlStateManager.translate(0.0F, par0 * -0.6F, 0.0F);
        GlStateManager.rotate(45.0F, 0.0F, 1.0F, 0.0F);
        float var10 = MathHelper.sin(par1 * par1 * (float) Math.PI);
        float var11 = MathHelper.sin(MathHelper.sqrt_float(par1) * (float) Math.PI);
        GlStateManager.rotate(var10 * -20.0F, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(var11 * -20.0F, 0.0F, 0.0F, 1.0F);
        GlStateManager.rotate(var11 * -80.0F, 1.0F, 0.0F, 0.0F);
        GlStateManager.scale(var8, var8, var8);
    }

    private void doBowTransformations(float par0, AbstractClientPlayer par1) {
        GlStateManager.rotate(-18.0F, 0.0F, 0.0F, 1.0F);
        GlStateManager.rotate(-12.0F, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(-8.0F, 1.0F, 0.0F, 0.0F);
        GlStateManager.translate(-0.9F, 0.2F, 0.0F);
        float var3 = this.itemToRender.getMaxItemUseDuration() - (par1.getItemInUseCount() - par0 + 1.0F);
        float var4 = var3 / 20.0F;
        var4 = (var4 * var4 + var4 * 2.0F) / 3.0F;
        if (var4 > 1.0F) {
            var4 = 1.0F;
        }

        if (var4 > 0.1F) {
            float var5 = MathHelper.sin((var3 - 0.1F) * 1.3F);
            float var6 = var4 - 0.1F;
            float var7 = var5 * var6;
            GlStateManager.translate(var7 * 0.0F, var7 * 0.01F, var7 * 0.0F);
        }

        GlStateManager.translate(var4 * 0.0F, var4 * 0.0F, var4 * 0.1F);
        GlStateManager.scale(1.0F, 1.0F, 1.0F + var4 * 0.2F);
    }

    private void doBlockTransformations() {
        GlStateManager.translate(-0.5F, 0.2F, 0.0F);
        GlStateManager.rotate(30.0F, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(-80.0F, 1.0F, 0.0F, 0.0F);
        GlStateManager.rotate(60.0F, 0.0F, 1.0F, 0.0F);
    }

    public void renderItemInFirstPerson(float par0) {
        if (!Config.isShaders() || !Shaders.isSkipRenderHand()) {
            float var2 = 1.0F
                - (this.prevEquippedProgress + (this.equippedProgress - this.prevEquippedProgress) * par0);
            EntityPlayerSP var3 = this.mc.thePlayer;
            float var4 = var3.getSwingProgress(par0);
            float var5 = var3.prevRotationPitch + (var3.rotationPitch - var3.prevRotationPitch) * par0;
            float var6 = var3.prevRotationYaw + (var3.rotationYaw - var3.prevRotationYaw) * par0;
            this.rotateArroundXAndY(var5, var6);
            this.setLightMapFromPlayer(var3);
            this.rotateWithPlayerRotations(var3, par0);
            GlStateManager.enableRescaleNormal();
            GlStateManager.pushMatrix();
            float var7 = 1.0F
                - (this.prevEquippedProgress + (this.equippedProgress - this.prevEquippedProgress) * par0);
            if (Animations.alwaysShow.isEnabled()) {
                var7 = 0.0F;
            }

            if (this.itemToRender == null) {
                if (!var3.isInvisible()) {
                    this.renderPlayerArm(var3, var2, var4);
                }
            } else {
                if (this.itemToRender.getItem() instanceof ItemMap) {
                    this.renderItemMap(var3, var5, var2, var4);
                } else if (var3.getItemInUseCount() > 0 || KillAura.blocking && InventoryUtils.getHeldItem() instanceof ItemSword) {
                    EnumAction var8 = this.itemToRender.getItemUseAction();
                    float var9 = MathHelper.sin(var4 * var4 * (float) Math.PI);
                    float var10 = MathHelper.sin(MathHelper.sqrt_float(var4) * (float) Math.PI);
                    label184:
                    switch (var8) {
                        case NONE:
                            this.transformFirstPersonItem(var2, 0.0F);
                            break;
                        case EAT:
                        case DRINK:
                            this.performDrinking(var3, par0);
                            this.transformFirstPersonItem(var2, var4);
                            break;
                        case BLOCK:
                            if (Client.INSTANCE.isEnabled(Animations.class)) {
                                switch (Animations.mode.getMode()) {
                                    case "Stella":
                                        this.transformFirstPersonItem(-0.1F, var4);
                                        GlStateManager.translate(-0.5F, 0.4F, -0.2F);
                                        GlStateManager.rotate(32.0F, 0.0F, 1.0F, 0.0F);
                                        GlStateManager.rotate(-70.0F, 1.0F, 0.0F, 0.0F);
                                        GlStateManager.rotate(40.0F, 0.0F, 1.0F, 0.0F);
                                        break label184;
                                    case "Middle":
                                        GlStateManager.popMatrix();
                                        GL11.glRotated(25.0, 0.0, 0.2, 0.0);
                                        this.transformFirstPersonItem(0.0F, var4);
                                        GlStateManager.scale(0.9F, 0.9F, 0.9F);
                                        this.doBlockTransformations();
                                        GlStateManager.pushMatrix();
                                        break label184;
                                    case "1.7":
                                        this.transformFirstPersonItem(var2, var4);
                                        GlStateManager.translate(0.0, 0.3, 0.0);
                                        this.doBlockTransformations();
                                        break label184;
                                    case "Smooth":
                                        this.transformFirstPersonItem(var4 / 5.0F, var4);
                                        GlStateManager.translate(0.0, 0.2, 0.0);
                                        GlStateManager.rotate(-var9, 4.0F, -0.8F, -1.0F);
                                        this.doBlockTransformations();
                                        break label184;
                                    case "Exhi":
                                        this.transformFirstPersonItem(var2 / 2.0F, 0.0F);
                                        GlStateManager.rotate(-var10 * 40.0F / 2.0F, var10 / 2.0F, -0.0F, 9.0F);
                                        GlStateManager.rotate(-var10 * 30.0F, 1.0F, var10 / 2.0F, -0.0F);
                                        this.doBlockTransformations();
                                        GL11.glTranslatef(-0.05F, this.mc.thePlayer.isSneaking() ? -0.2F : 0.0F, 0.1F);
                                        break label184;
                                    case "Exhi 2":
                                        this.transformFirstPersonItem(var2 / 2.0F, var4);
                                        GlStateManager.rotate(var10 * 30.0F, -var10, -0.0F, 9.0F);
                                        GlStateManager.rotate(var10 * 40.0F, 1.0F, -var10, -0.0F);
                                        GlStateManager.translate(0.0F, 0.3F, 0.0F);
                                        this.doBlockTransformations();
                                        GL11.glTranslatef(-0.05F, this.mc.thePlayer.isSneaking() ? -0.2F : 0.0F, 0.1F);
                                        break label184;
                                    case "Exhi 3":
                                        this.transformFirstPersonItem(var2 / 2.0F, var4);
                                        this.doBlockTransformations();
                                        GL11.glTranslatef(-0.05F, this.mc.thePlayer.isSneaking() ? -0.2F : 0.0F, 0.3F);
                                        break label184;
                                    case "Exhi 4":
                                        this.transformFirstPersonItem(var2 / 2.0F, 0.0F);
                                        GlStateManager.translate(0.0F, 0.3F, -0.0F);
                                        GlStateManager.rotate(-var10 * 30.0F, 1.0F, 0.0F, 2.0F);
                                        GlStateManager.rotate(-var10 * 44.0F, 1.5F, (float)(var10 / 1.2), 0.0F);
                                        this.doBlockTransformations();
                                        GL11.glTranslatef(-0.05F, this.mc.thePlayer.isSneaking() ? -0.2F : 0.0F, 0.3F);
                                        break label184;
                                    case "Exhi 5":
                                        this.transformFirstPersonItem(var2 / 2.0F, var4);
                                        GlStateManager.rotate(var10 * 30.0F, -var10, 0.0F, 9.0F);
                                        GlStateManager.rotate(var10 * 40.0F, 1.0F, -var10, -0.0F);
                                        this.doBlockTransformations();
                                        GL11.glTranslatef(-0.05F, this.mc.thePlayer.isSneaking() ? -0.2F : 0.0F, 0.3F);
                                        break label184;
                                    case "Exhi 6":
                                        float var18 = MathHelper.sin(MathHelper.sqrt_float(var4) * (float) Math.PI);
                                        this.transformFirstPersonItem(var7 / 2.0F, 0.0F);
                                        GlStateManager.translate(0.0F, 0.3F, -0.0F);
                                        GlStateManager.rotate(-var18 * 31.0F, 1.0F, 0.0F, 2.0F);
                                        GlStateManager.rotate(-var18 * 33.0F, 1.5F, var18 / 1.1F, 0.0F);
                                        this.func_178103_d();
                                        break label184;
                                    case "Exhi 7":
                                        float var17 = MathHelper.sin(MathHelper.sqrt_float(var4) * (float) Math.PI);
                                        this.transformFirstPersonItem(var7, var4);
                                        GlStateManager.translate(0.1F, 0.15F, 0.1F);
                                        GlStateManager.rotate(-var17 * 10.0F, 0.0F, 15.0F, 200.0F);
                                        GlStateManager.rotate(-var17 * 10.0F, 300.0F, var17 / 2.0F, 1.0F);
                                        this.func_178103_d();
                                        GL11.glTranslated(2.2, 0.25, 0.4);
                                        GL11.glTranslatef(-1.9F, -0.15F, 0.1F);
                                        GlStateManager.rotate(var17 * 12.0F, -10.0F, -1.2F, -10.0F);
                                        break label184;
                                    case "Fathum":
                                        float var13 = var3.getSwingProgress(par0);
                                        GlStateManager.popMatrix();
                                        GL11.glRotated(25.0, 0.0, 0.2, 0.0);
                                        this.transformFirstPersonItem(0.0F, var13);
                                        GlStateManager.scale(0.9F, 0.9F, 0.9F);
                                        this.doBlockTransformations();
                                        GlStateManager.pushMatrix();
                                        break label184;
                                    case "Shred":
                                        this.transformFirstPersonItem(var2 / 2.0F, var4);
                                        GlStateManager.rotate(var9 * 30.0F / 2.0F, -var9, -0.0F, 9.0F);
                                        GlStateManager.rotate(var9 * 40.0F, 1.0F, -var9 / 2.0F, -0.0F);
                                        this.doBlockTransformations();
                                        GL11.glTranslatef(-0.05F, this.mc.thePlayer.isSneaking() ? -0.2F : 0.0F, 0.1F);
                                        break label184;
                                    case "Sigma":
                                        this.transformFirstPersonItem(var2 * 0.5F, 0.0F);
                                        GlStateManager.rotate(-var9 * 55.0F / 2.0F, -8.0F, -0.0F, 9.0F);
                                        GlStateManager.rotate(-var9 * 45.0F, 1.0F, var9 / 2.0F, -0.0F);
                                        this.doBlockTransformations();
                                        GL11.glTranslated(1.2, 0.3, 0.5);
                                        GL11.glTranslatef(-1.0F, this.mc.thePlayer.isSneaking() ? -0.1F : -0.2F, 0.2F);
                                        break label184;
                                    case "Leaked":
                                        float var27 = MathHelper.sin(MathHelper.sqrt_float(var4) * (float) Math.PI);
                                        this.transformFirstPersonItem(var7, 0.0F);
                                        GlStateManager.scale(0.8F, 0.8F, 0.8F);
                                        GlStateManager.translate(0.0F, 0.1F, 0.0F);
                                        this.func_178103_d();
                                        GlStateManager.rotate(var27 * 35.0F / 2.0F, 0.0F, 1.0F, 1.5F);
                                        GlStateManager.rotate(-var27 * 135.0F / 4.0F, 1.0F, 1.0F, 0.0F);
                                        break label184;
                                    case "Smooth2":
                                        float var26 = (float)Math.sin(Math.sqrt(var4) * Math.PI);
                                        this.transformFirstPersonItem(var7, 0.0F);
                                        float var31 = -var26 * 2.0F;
                                        float var32 = -var26 * 2.0F;
                                        GL11.glTranslatef(0.0F, var32 / 10.0F + 0.1F, 0.0F);
                                        GL11.glRotatef(var32 * 10.0F, 0.0F, 1.0F, 0.0F);
                                        GL11.glRotatef(250.0F, 0.2F, 1.0F, -0.6F);
                                        GL11.glRotatef(-10.0F, 1.0F, 0.5F, 1.0F);
                                        GL11.glRotatef(-var31 * 20.0F, 1.0F, 0.5F, 1.0F);
                                        break label184;
                                    case "Butter":
                                        GlStateManager.translate(0.56F, -0.52F, -0.71999997F);
                                        GlStateManager.translate(0.0F, var7 * -0.6F, 0.0F);
                                        GlStateManager.rotate(45.0F, 0.0F, 1.0F, 0.0F);
                                        float var25 = MathHelper.sin(var4 * var4 * (float) Math.PI);
                                        float var30 = MathHelper.sin(MathHelper.sqrt_float(var4) * (float) Math.PI);
                                        GlStateManager.rotate(var25 * -20.0F, 0.0F, 1.0F, 0.0F);
                                        GlStateManager.rotate(var30 * -20.0F, 0.0F, 0.0F, 1.0F);
                                        GlStateManager.rotate(var30 * -20.0F, 1.0F, 0.0F, 0.0F);
                                        GlStateManager.scale(0.4F, 0.4F, 0.4F);
                                        this.func_178103_d();
                                        break label184;
                                    case "Dortware":
                                        float var24 = MathHelper.sin((float)(var4 * var4 * Math.PI - 3.0));
                                        float var29 = MathHelper.sin((float)(MathHelper.sqrt_float(var4) * Math.PI));
                                        this.transformFirstPersonItem(var7, 1.0F);
                                        GlStateManager.rotate(-var29 * 10.0F, 0.0F, 15.0F, 200.0F);
                                        GlStateManager.rotate(-var29 * 10.0F, 300.0F, var29 / 2.0F, 1.0F);
                                        this.func_178103_d();
                                        GL11.glTranslated(2.4, 0.3, 0.5);
                                        GL11.glTranslatef(-2.1F, -0.2F, 0.1F);
                                        GlStateManager.rotate(var24 * 13.0F, -10.0F, -1.4F, -10.0F);
                                        break label184;
                                    case "Stab":
                                        float var23 = MathHelper.sin(MathHelper.sqrt_float(var4) * (float) Math.PI);
                                        GlStateManager.translate(0.6F, 0.3F, -0.6F + -var23 * 0.7);
                                        GlStateManager.rotate(6090.0F, 0.0F, 0.0F, 0.1F);
                                        GlStateManager.rotate(6085.0F, 0.0F, 0.1F, 0.0F);
                                        GlStateManager.rotate(6110.0F, 0.1F, 0.0F, 0.0F);
                                        this.transformFirstPersonItem(0.0F, 0.0F);
                                        this.func_178103_d();
                                        break label184;
                                    case "Swang":
                                        float var22 = MathHelper.sin(MathHelper.sqrt_float(var4) * (float) Math.PI);
                                        this.transformFirstPersonItem(var7 / 2.0F, var4);
                                        GlStateManager.rotate(var22 * 30.0F / 2.0F, -var22, -0.0F, 9.0F);
                                        GlStateManager.rotate(var22 * 40.0F, 1.0F, -var22 / 2.0F, -0.0F);
                                        this.func_178103_d();
                                        break label184;
                                    case "Slide":
                                        float var21 = MathHelper.sin(MathHelper.sqrt_float(var4) * (float) Math.PI);
                                        GlStateManager.translate(0.56F, -0.46F + var21 / 10.0F, -0.71999997F);
                                        GlStateManager.translate(0.0F, var7 * -0.6F, 0.0F);
                                        GlStateManager.rotate(45.0F, 0.0F, 1.0F, 0.0F);
                                        float var28 = MathHelper.sin(var4 * var4 * (float) Math.PI);
                                        float var16 = MathHelper.sin(MathHelper.sqrt_float(var4) * (float) Math.PI);
                                        GlStateManager.rotate(var28 * -10.0F, 0.0F, 1.0F, 0.0F);
                                        GlStateManager.rotate(var16 * -10.0F, 0.0F, 0.0F, 1.0F);
                                        GlStateManager.rotate(var16 * -70.0F, 1.0F, 0.0F, 0.0F);
                                        GlStateManager.scale(0.4F, 0.4F, 0.4F);
                                        this.func_178103_d();
                                        break label184;
                                    case "Push":
                                        this.transformFirstPersonItem(var7, var4);
                                        GlStateManager.translate(0.0, -0.1, 0.5);
                                        this.func_178103_d();
                                        break label184;
                                    case "Swong":
                                        float var20 = MathHelper.sin(MathHelper.sqrt_float(var4) * (float) Math.PI);
                                        this.transformFirstPersonItem(var7 / 2.0F, var4);
                                        GlStateManager.rotate(var20 * 30.0F, -var20, -0.0F, 9.0F);
                                        GlStateManager.rotate(var20 * 40.0F, 1.0F, -var20, -0.0F);
                                        GlStateManager.translate(0.0F, 0.3F, 0.0F);
                                        this.func_178103_d();
                                        break label184;
                                    case "Swing":
                                        EntityPlayerSP var19 = this.mc.thePlayer;
                                        float var15 = var19.getSwingProgress(par0);
                                        this.transformFirstPersonItem(var2 / 2.0F, var15);
                                        this.func_178103_d(0.4F);
                                        break label184;
                                    case "Old":
                                        this.transformFirstPersonItem(var7, var4);
                                        this.func_178103_d();
                                        break label184;
                                    case "Forward":
                                        this.transformFirstPersonItem(var7, var4 - 1.0F);
                                        this.func_178103_d();
                                        break label184;
                                    case "Custom":
                                        ItemTransformEvent var14 = new ItemTransformEvent(
                                            (par1, par2) -> this.transformFirstPersonItem(par1, var4),
                                            this::doBlockTransformations,
                                            var4,
                                            var2
                                        );
                                        Client.INSTANCE.getEventProtocol().handleEvent(var14);
                                }
                            } else {
                                this.transformFirstPersonItem(var2, 0.0F);
                                this.doBlockTransformations();
                            }
                            break;
                        case BOW:
                            this.transformFirstPersonItem(var2, var4);
                            this.doBowTransformations(par0, var3);
                    }
                } else {
                    if (!Animations.smallSwing.isEnabled()) {
                        this.doItemUsedTransformations(var4);
                    }

                    this.transformFirstPersonItem(var2, var4);
                }

                this.renderItem(var3, this.itemToRender, ItemCameraTransforms.TransformType.FIRST_PERSON);
            }

            GlStateManager.popMatrix();
            GlStateManager.disableRescaleNormal();
            RenderHelper.disableStandardItemLighting();
        }
    }

    public void renderOverlays(float par0) {
        GlStateManager.disableAlpha();
        if (this.mc.thePlayer.isEntityInsideOpaqueBlock()) {
            IBlockState var2 = this.mc.theWorld.getBlockState(new BlockPos(this.mc.thePlayer));
            new BlockPos(this.mc.thePlayer);
            EntityPlayerSP var4 = this.mc.thePlayer;

            for (int var5 = 0; var5 < 8; var5++) {
                double var6 = var4.posX + ((var5 >> 0) % 2 - 0.5F) * var4.width * 0.8F;
                double var8 = var4.posY + ((var5 >> 1) % 2 - 0.5F) * 0.1F;
                double var10 = var4.posZ + ((var5 >> 2) % 2 - 0.5F) * var4.width * 0.8F;
                BlockPos var12 = new BlockPos(var6, var8 + var4.getEyeHeight(), var10);
                IBlockState var13 = this.mc.theWorld.getBlockState(var12);
                if (var13.getBlock().isVisuallyOpaque()) {
                    ;
                }
            }
        }

        if (!this.mc.thePlayer.isSpectator()) {
            if (this.mc.thePlayer.isInsideOfMaterial(Material.water)) {
                this.renderWaterOverlayTexture(par0);
            }

            if (this.mc.thePlayer.isBurning()) {
                this.renderFireInFirstPerson(par0);
            }
        }

        GlStateManager.enableAlpha();
    }

    private void renderBlockInHand(float par0, TextureAtlasSprite par1) {
        this.mc.getTextureManager().bindTexture(TextureMap.locationBlocksTexture);
        Tessellator var3 = Tessellator.getInstance();
        WorldRenderer var4 = var3.getWorldRenderer();
        float var5 = 0.1F;
        GlStateManager.color(0.1F, 0.1F, 0.1F, 0.5F);
        GlStateManager.pushMatrix();
        float var6 = -1.0F;
        float var7 = 1.0F;
        float var8 = -1.0F;
        float var9 = 1.0F;
        float var10 = -0.5F;
        float var11 = par1.getMinU();
        float var12 = par1.getMaxU();
        float var13 = par1.getMinV();
        float var14 = par1.getMaxV();
        var4.begin(7, DefaultVertexFormats.POSITION_TEX);
        var4.pos(-1.0, -1.0, -0.5).tex(var12, var14).endVertex();
        var4.pos(1.0, -1.0, -0.5).tex(var11, var14).endVertex();
        var4.pos(1.0, 1.0, -0.5).tex(var11, var13).endVertex();
        var4.pos(-1.0, 1.0, -0.5).tex(var12, var13).endVertex();
        var3.draw();
        GlStateManager.popMatrix();
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
    }

    private void renderWaterOverlayTexture(float par0) {
        if (!Config.isShaders() || Shaders.isUnderwaterOverlay()) {
            this.mc.getTextureManager().bindTexture(RES_UNDERWATER_OVERLAY);
            Tessellator var2 = Tessellator.getInstance();
            WorldRenderer var3 = var2.getWorldRenderer();
            float var4 = this.mc.thePlayer.getBrightness(par0);
            GlStateManager.color(var4, var4, var4, 0.5F);
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.pushMatrix();
            float var5 = 4.0F;
            float var6 = -1.0F;
            float var7 = 1.0F;
            float var8 = -1.0F;
            float var9 = 1.0F;
            float var10 = -0.5F;
            float var11 = -this.mc.thePlayer.rotationYaw / 64.0F;
            float var12 = this.mc.thePlayer.rotationPitch / 64.0F;
            var3.begin(7, DefaultVertexFormats.POSITION_TEX);
            var3.pos(-1.0, -1.0, -0.5).tex(4.0F + var11, 4.0F + var12).endVertex();
            var3.pos(1.0, -1.0, -0.5).tex(0.0F + var11, 4.0F + var12).endVertex();
            var3.pos(1.0, 1.0, -0.5).tex(0.0F + var11, 0.0F + var12).endVertex();
            var3.pos(-1.0, 1.0, -0.5).tex(4.0F + var11, 0.0F + var12).endVertex();
            var2.draw();
            GlStateManager.popMatrix();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.disableBlend();
        }
    }

    private void renderFireInFirstPerson(float par0) {
        Tessellator var2 = Tessellator.getInstance();
        WorldRenderer var3 = var2.getWorldRenderer();
        GlStateManager.color(1.0F, 1.0F, 1.0F, 0.9F);
        GlStateManager.depthFunc(519);
        GlStateManager.depthMask(false);
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        float var4 = 1.0F;

        for (int var5 = 0; var5 < 2; var5++) {
            GlStateManager.pushMatrix();
            TextureAtlasSprite var6 = this.mc.getTextureMapBlocks().getAtlasSprite("minecraft:blocks/fire_layer_1");
            this.mc.getTextureManager().bindTexture(TextureMap.locationBlocksTexture);
            float var7 = var6.getMinU();
            float var8 = var6.getMaxU();
            float var9 = var6.getMinV();
            float var10 = var6.getMaxV();
            float var11 = (0.0F - var4) / 2.0F;
            float var12 = var11 + var4;
            float var13 = 0.0F - var4 / 2.0F;
            float var14 = var13 + var4;
            float var15 = -0.5F;
            GlStateManager.translate(-(var5 * 2 - 1) * 0.24F, -0.3F, 0.0F);
            GlStateManager.rotate((var5 * 2 - 1) * 10.0F, 0.0F, 1.0F, 0.0F);
            var3.begin(7, DefaultVertexFormats.POSITION_TEX);
            var3.setSprite(var6);
            var3.pos(var11, var13, var15).tex(var8, var10).endVertex();
            var3.pos(var12, var13, var15).tex(var7, var10).endVertex();
            var3.pos(var12, var14, var15).tex(var7, var9).endVertex();
            var3.pos(var11, var14, var15).tex(var8, var9).endVertex();
            var2.draw();
            GlStateManager.popMatrix();
        }

        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.disableBlend();
        GlStateManager.depthMask(true);
        GlStateManager.depthFunc(515);
    }

    public void updateEquippedItem() {
        this.prevEquippedProgress = this.equippedProgress;
        EntityPlayerSP var1 = this.mc.thePlayer;
        ItemStack var2 = var1.inventory.getCurrentItem();
        boolean var3 = false;
        if (this.itemToRender != null && var2 != null) {
            if (!this.itemToRender.getIsItemStackEqual(var2)) {
                var3 = true;
            }
        } else if (this.itemToRender == null && var2 == null) {
            var3 = false;
        } else {
            var3 = true;
        }

        if (!DelayRemover.isDelayEnabled("FastHotbarSwitch") || !var3 && this.equippedItemSlot == var1.inventory.currentItem) {
            float var4 = 0.4F;
            float var5 = var3 ? 0.0F : 1.0F;
            float var6 = MathHelper.clamp_float(var5 - this.equippedProgress, -var4, var4);
            this.equippedProgress += var6;
            if (this.equippedProgress < 0.1F) {
                this.itemToRender = var2;
                this.equippedItemSlot = var1.inventory.currentItem;
                if (Config.isShaders()) {
                    Shaders.setItemToRenderMain(var2);
                }
            }
        } else {
            this.itemToRender = var2;
            this.equippedItemSlot = var1.inventory.currentItem;
            this.equippedProgress = 1.0F;
            this.prevEquippedProgress = 1.0F;
            if (Config.isShaders()) {
                Shaders.setItemToRenderMain(var2);
            }
        }
    }

    public void resetEquippedProgress() {
        this.equippedProgress = 0.0F;
    }

    public void resetEquippedProgress2() {
        this.equippedProgress = 0.0F;
    }
}
