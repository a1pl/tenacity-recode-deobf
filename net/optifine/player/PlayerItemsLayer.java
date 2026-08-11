package net.optifine.player;

import java.util.Map;
import java.util.Set;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.model.ModelPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.src.Config;

public class PlayerItemsLayer implements LayerRenderer {
    private RenderPlayer renderPlayer = null;

    public PlayerItemsLayer(RenderPlayer par0) {
        this.renderPlayer = par0;
    }

    @Override
    public void doRenderLayer(
        EntityLivingBase par0, float par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        this.renderEquippedItems(par0, par7, par3);
    }

    protected void renderEquippedItems(EntityLivingBase par0, float par1, float par2) {
        if (Config.isShowCapes() && par0 instanceof AbstractClientPlayer) {
            AbstractClientPlayer var4 = (AbstractClientPlayer)par0;
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.disableRescaleNormal();
            GlStateManager.enableCull();
            ModelPlayer var5 = this.renderPlayer.getMainModel();
            PlayerConfigurations.renderPlayerItems(var5, var4, par1, par2);
            GlStateManager.disableCull();
        }
    }

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }

    public static void register(Map par0) {
        Set var1 = par0.keySet();
        boolean var2 = false;

        for (Object var4 : var1) {
            Object var5 = par0.get(var4);
            if (var5 instanceof RenderPlayer) {
                RenderPlayer var6 = (RenderPlayer)var5;
                var6.addLayer(new PlayerItemsLayer(var6));
                var2 = true;
            }
        }

        if (!var2) {
            Config.warn("PlayerItemsLayer not registered");
        }
    }
}
