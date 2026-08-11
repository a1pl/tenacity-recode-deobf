package net.minecraft.client.renderer;

import java.util.Collection;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.resources.I18n;
import net.minecraft.inventory.Container;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;

public abstract class InventoryEffectRenderer extends GuiContainer {
    private boolean hasActivePotionEffects;

    public InventoryEffectRenderer(Container par0) {
        super(par0);
    }

    @Override
    public void initGui() {
        super.initGui();
        this.updateActivePotionEffects();
    }

    protected void updateActivePotionEffects() {
        this.guiLeft = (this.width - this.xSize) / 2;
        if (!this.mc2.thePlayer.getActivePotionEffects().isEmpty()) {
            this.hasActivePotionEffects = true;
        } else {
            this.hasActivePotionEffects = false;
        }
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        super.drawScreen(par0, par1, par2);
        if (this.hasActivePotionEffects) {
            this.drawActivePotionEffects();
        }
    }

    private void drawActivePotionEffects() {
        int var1 = this.guiLeft - 124;
        int var2 = this.guiTop;
        short var3 = 166;
        Collection var4 = this.mc2.thePlayer.getActivePotionEffects();
        if (!var4.isEmpty()) {
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.disableLighting();
            int var5 = 33;
            if (var4.size() > 5) {
                var5 = 132 / (var4.size() - 1);
            }

            for (PotionEffect var7 : this.mc2.thePlayer.getActivePotionEffects()) {
                Potion var8 = Potion.potionTypes[var7.getPotionID()];
                GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                this.mc2.getTextureManager().bindTexture(inventoryBackground);
                this.drawTexturedModalRect(var1, var2, 0, 166, 140, 32);
                if (var8.hasStatusIcon()) {
                    int var9 = var8.getStatusIconIndex();
                    this.drawTexturedModalRect(var1 + 6, var2 + 7, 0 + var9 % 8 * 18, 198 + var9 / 8 * 18, 18, 18);
                }

                String var11 = I18n.format(var8.getName());
                if (var7.getAmplifier() == 1) {
                    var11 = var11 + " " + I18n.format("enchantment.level.2");
                } else if (var7.getAmplifier() == 2) {
                    var11 = var11 + " " + I18n.format("enchantment.level.3");
                } else if (var7.getAmplifier() == 3) {
                    var11 = var11 + " " + I18n.format("enchantment.level.4");
                }

                this.fontRendererObj.drawStringWithShadow(var11, var1 + 10 + 18, var2 + 6, 16777215);
                String var10 = Potion.getDurationString(var7);
                this.fontRendererObj.drawStringWithShadow(var10, var1 + 10 + 18, var2 + 6 + 10, 8355711);
                var2 += var5;
            }
        }
    }
}
