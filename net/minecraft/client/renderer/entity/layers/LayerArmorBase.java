package net.minecraft.client.renderer.entity.layers;

import dev.tenacity.module.impl.render.GlowESP;
import dev.tenacity.module.impl.render.Glint;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.Client;
import dev.tenacity.module.impl.mods.CustomModel;
import dev.tenacity.module.impl.render.Animations;
import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import net.optifine.CustomItems;
import net.optifine.shaders.Shaders;
import net.optifine.shaders.ShadersRender;

public abstract class LayerArmorBase<T extends ModelBase> implements LayerRenderer<EntityLivingBase> {
    protected static final ResourceLocation ENCHANTED_ITEM_GLINT_RES = new ResourceLocation(
        "textures/misc/enchanted_item_glint.png"
    );
    protected T modelLeggings;
    protected T modelArmor;
    private final RendererLivingEntity<?> renderer;
    private float alpha = 1.0F;
    private float colorR = 1.0F;
    private float colorG = 1.0F;
    private float colorB = 1.0F;
    private boolean skipRenderGlint;
    private static final Map<String, ResourceLocation> ARMOR_TEXTURE_RES_MAP = Maps.newHashMap();

    public LayerArmorBase(RendererLivingEntity<?> par0) {
        this.renderer = par0;
        this.initArmor();
    }

    @Override
    public void doRenderLayer(
        EntityLivingBase par0, float par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        this.renderLayer(par0, par1, par2, par3, par4, par5, par6, par7, 4);
        this.renderLayer(par0, par1, par2, par3, par4, par5, par6, par7, 3);
        this.renderLayer(par0, par1, par2, par3, par4, par5, par6, par7, 2);
        this.renderLayer(par0, par1, par2, par3, par4, par5, par6, par7, 1);
    }

    @Override
    public boolean shouldCombineTextures() {
        return Client.INSTANCE.isEnabled(Animations.class) && Animations.oldDamage.isEnabled();
    }

    private void renderLayer(
        EntityLivingBase par0,
        float par1,
        float par2,
        float par3,
        float par4,
        float par5,
        float par6,
        float par7,
        int par8
    ) {
        if (!CustomModel.enabled) {
            ItemStack var10 = this.getCurrentArmor(par0, par8);
            if (var10 != null && var10.getItem() instanceof ItemArmor) {
                ItemArmor var11 = (ItemArmor)var10.getItem();
                ModelBase var12 = this.getArmorModel(par8);
                var12.setModelAttributes(this.renderer.getMainModel());
                var12.setLivingAnimations(par0, par1, par2, par3);
                this.setModelPartVisible((T)var12, par8);
                boolean var13 = this.isSlotForLeggings(par8);
                if (!Config.isCustomItems() || !CustomItems.bindCustomArmorTexture(var10, var13 ? 2 : 1, (String)null)) {
                    this.renderer.bindTexture(this.getArmorResource(var11, var13));
                }

                switch (var11.getArmorMaterial()) {
                    case LEATHER:
                        int var14 = var11.getColor(var10);
                        float var15 = (var14 >> 16 & 0xFF) / 255.0F;
                        float var16 = (var14 >> 8 & 0xFF) / 255.0F;
                        float var17 = (var14 & 0xFF) / 255.0F;
                        GlStateManager.color(this.colorR * var15, this.colorG * var16, this.colorB * var17, this.alpha);
                        var12.render(par0, par1, par2, par4, par5, par6, par7);
                        if (!Config.isCustomItems()
                            || !CustomItems.bindCustomArmorTexture(var10, var13 ? 2 : 1, "overlay")) {
                            this.renderer.bindTexture(this.getArmorResource(var11, var13, "overlay"));
                        }
                    case CHAIN:
                    case IRON:
                    case GOLD:
                    case DIAMOND:
                        GlStateManager.color(this.colorR, this.colorG, this.colorB, this.alpha);
                        var12.render(par0, par1, par2, par4, par5, par6, par7);
                }

                if (GlowESP.renderGlint
                    && !this.skipRenderGlint
                    && var10.isItemEnchanted()
                    && (
                        !Config.isCustomItems()
                            || !CustomItems.renderCustomArmorEffect(
                                par0, var10, var12, par1, par2, par3, par4, par5, par6, par7
                            )
                    )) {
                    this.renderGlint(par0, (T)var12, par1, par2, par3, par4, par5, par6, par7);
                }
            }
        }
    }

    public ItemStack getCurrentArmor(EntityLivingBase par0, int par1) {
        return par0.getCurrentArmor(par1 - 1);
    }

    public T getArmorModel(int par0) {
        return this.isSlotForLeggings(par0) ? this.modelLeggings : this.modelArmor;
    }

    private boolean isSlotForLeggings(int par0) {
        return par0 == 2;
    }

    private void renderGlint(
        EntityLivingBase par0,
        T par1,
        float par2,
        float par3,
        float par4,
        float par5,
        float par6,
        float par7,
        float par8
    ) {
        if (!Config.isShaders() || !Shaders.isShadowPass) {
            float var10 = par0.ticksExisted + par4;
            this.renderer.bindTexture(ENCHANTED_ITEM_GLINT_RES);
            if (Config.isShaders()) {
                ShadersRender.renderEnchantedGlintBegin();
            }

            GlStateManager.enableBlend();
            GlStateManager.depthFunc(514);
            GlStateManager.depthMask(false);
            float var11 = 0.5F;
            GlStateManager.color(var11, var11, var11, 1.0F);

            for (int var12 = 0; var12 < 2; var12++) {
                GlStateManager.disableLighting();
                GlStateManager.blendFunc(768, 1);
                float var13 = 0.76F;
                Glint var14 = (Glint)Client.INSTANCE.getModuleCollection().get(Glint.class);
                if (var14.isEnabled()) {
                    int var15 = var14.getColor().getRGB();
                    RenderUtil.color(var15, 1.0F);
                } else {
                    GlStateManager.color(0.5F * var13, 0.25F * var13, 0.8F * var13, 1.0F);
                }

                GlStateManager.matrixMode(5890);
                GlStateManager.loadIdentity();
                float var16 = 0.33333334F;
                GlStateManager.scale(var16, var16, var16);
                GlStateManager.rotate(30.0F - var12 * 60.0F, 0.0F, 0.0F, 1.0F);
                GlStateManager.translate(0.0F, var10 * (0.001F + var12 * 0.003F) * 20.0F, 0.0F);
                GlStateManager.matrixMode(5888);
                par1.render(par0, par2, par3, par5, par6, par7, par8);
            }

            GlStateManager.matrixMode(5890);
            GlStateManager.loadIdentity();
            GlStateManager.matrixMode(5888);
            GlStateManager.enableLighting();
            GlStateManager.depthMask(true);
            GlStateManager.depthFunc(515);
            GlStateManager.disableBlend();
            if (Config.isShaders()) {
                ShadersRender.renderEnchantedGlintEnd();
            }
        }
    }

    private ResourceLocation getArmorResource(ItemArmor par0, boolean par1) {
        return this.getArmorResource(par0, par1, (String)null);
    }

    private ResourceLocation getArmorResource(ItemArmor par0, boolean par1, String par2) {
        String var4 = String.format(
            "textures/models/armor/%s_layer_%d%s.png",
            par0.getArmorMaterial().getName(),
            par1 ? 2 : 1,
            par2 == null ? "" : String.format("_%s", par2)
        );
        ResourceLocation var5 = ARMOR_TEXTURE_RES_MAP.get(var4);
        if (var5 == null) {
            var5 = new ResourceLocation(var4);
            ARMOR_TEXTURE_RES_MAP.put(var4, var5);
        }

        return var5;
    }

    protected abstract void initArmor();

    protected abstract void setModelPartVisible(T par0, int par1);

    protected T getArmorModelHook(EntityLivingBase par0, ItemStack par1, int par2, T par3) {
        return (T)par3;
    }

    public ResourceLocation getArmorResource(Entity par0, ItemStack par1, int par2, String par3) {
        ItemArmor var5 = (ItemArmor)par1.getItem();
        String var6 = var5.getArmorMaterial().getName();
        String var7 = "minecraft";
        int var8 = var6.indexOf(58);
        if (var8 != -1) {
            var7 = var6.substring(0, var8);
            var6 = var6.substring(var8 + 1);
        }

        String var9 = String.format(
            "%s:textures/models/armor/%s_layer_%d%s.png",
            var7,
            var6,
            this.isSlotForLeggings(par2) ? 2 : 1,
            par3 == null ? "" : String.format("_%s", par3)
        );
        ResourceLocation var10 = ARMOR_TEXTURE_RES_MAP.get(var9);
        if (var10 == null) {
            var10 = new ResourceLocation(var9);
            ARMOR_TEXTURE_RES_MAP.put(var9, var10);
        }

        return var10;
    }
}
