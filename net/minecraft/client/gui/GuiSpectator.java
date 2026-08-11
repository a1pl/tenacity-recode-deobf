package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.spectator.ISpectatorMenuObject;
import net.minecraft.client.gui.spectator.ISpectatorMenuRecipient;
import net.minecraft.client.gui.spectator.SpectatorMenu;
import net.minecraft.client.gui.spectator.categories.SpectatorDetails;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class GuiSpectator extends Gui implements ISpectatorMenuRecipient {
    private static final ResourceLocation field_175267_f = new ResourceLocation("textures/gui/widgets.png");
    public static final ResourceLocation field_175269_a = new ResourceLocation("textures/gui/spectator_widgets.png");
    private final Minecraft field_175268_g;
    private long field_175270_h;
    private SpectatorMenu field_175271_i;

    public GuiSpectator(Minecraft par0) {
        this.field_175268_g = par0;
    }

    public void func_175260_a(int par0) {
        this.field_175270_h = Minecraft.getSystemTime();
        if (this.field_175271_i != null) {
            this.field_175271_i.func_178644_b(par0);
        } else {
            this.field_175271_i = new SpectatorMenu(this);
        }
    }

    private float func_175265_c() {
        long var1 = this.field_175270_h - Minecraft.getSystemTime() + 5000L;
        return MathHelper.clamp_float((float)var1 / 2000.0F, 0.0F, 1.0F);
    }

    public void renderTooltip(ScaledResolution par0, float par1) {
        if (this.field_175271_i != null) {
            float var3 = this.func_175265_c();
            if (var3 <= 0.0F) {
                this.field_175271_i.func_178641_d();
            } else {
                int var4 = par0.getScaledWidth() / 2;
                float var5 = zLevel;
                zLevel = -90.0F;
                float var6 = par0.getScaledHeight() - 22.0F * var3;
                SpectatorDetails var7 = this.field_175271_i.func_178646_f();
                this.func_175258_a(par0, var3, var4, var6, var7);
                zLevel = var5;
            }
        }
    }

    protected void func_175258_a(ScaledResolution par0, float par1, int par2, float par3, SpectatorDetails par4) {
        GlStateManager.enableRescaleNormal();
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.color(1.0F, 1.0F, 1.0F, par1);
        this.field_175268_g.getTextureManager().bindTexture(field_175267_f);
        drawTexturedModalRect(par2 - 91, par3, 0, 0, 182, 22);
        if (par4.func_178681_b() >= 0) {
            drawTexturedModalRect(par2 - 91 - 1 + par4.func_178681_b() * 20, par3 - 1.0F, 0, 22, 24, 22);
        }

        RenderHelper.enableGUIStandardItemLighting();

        for (int var6 = 0; var6 < 9; var6++) {
            this.func_175266_a(
                var6, par0.getScaledWidth() / 2 - 90 + var6 * 20 + 2, par3 + 3.0F, par1, par4.func_178680_a(var6)
            );
        }

        RenderHelper.disableStandardItemLighting();
        GlStateManager.disableRescaleNormal();
        GlStateManager.disableBlend();
    }

    private void func_175266_a(int par0, int par1, float par2, float par3, ISpectatorMenuObject par4) {
        this.field_175268_g.getTextureManager().bindTexture(field_175269_a);
        if (par4 != SpectatorMenu.field_178657_a) {
            int var6 = (int)(par3 * 255.0F);
            GlStateManager.pushMatrix();
            GlStateManager.translate(par1, par2, 0.0F);
            float var7 = par4.func_178662_A_() ? 1.0F : 0.25F;
            GlStateManager.color(var7, var7, var7, par3);
            par4.func_178663_a(var7, var6);
            GlStateManager.popMatrix();
            String var8 = String.valueOf(
                GameSettings.getKeyDisplayString(this.field_175268_g.gameSettings.keyBindsHotbar[par0].getKeyCode())
            );
            if (var6 > 3 && par4.func_178662_A_()) {
                this.field_175268_g
                    .fontRendererObj
                    .drawStringWithShadow(
                        var8,
                        par1 + 19 - 2 - this.field_175268_g.fontRendererObj.getStringWidth(var8),
                        par2 + 6.0F + 3.0F,
                        16777215 + (var6 << 24)
                    );
            }
        }
    }

    public void renderSelectedItem(ScaledResolution par0) {
        int var2 = (int)(this.func_175265_c() * 255.0F);
        if (var2 > 3 && this.field_175271_i != null) {
            ISpectatorMenuObject var3 = this.field_175271_i.func_178645_b();
            String var4 = var3 != SpectatorMenu.field_178657_a
                ? var3.getSpectatorName().getFormattedText()
                : this.field_175271_i.func_178650_c().func_178670_b().getFormattedText();
            if (var4 != null) {
                int var5 = (int)(
                    (par0.getScaledWidth() - this.field_175268_g.fontRendererObj.getStringWidth(var4)) / 2.0F
                );
                int var6 = par0.getScaledHeight() - 35;
                GlStateManager.pushMatrix();
                GlStateManager.enableBlend();
                GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                this.field_175268_g.fontRendererObj.drawStringWithShadow(var4, var5, var6, 16777215 + (var2 << 24));
                GlStateManager.disableBlend();
                GlStateManager.popMatrix();
            }
        }
    }

    @Override
    public void func_175257_a(SpectatorMenu par0) {
        this.field_175271_i = null;
        this.field_175270_h = 0L;
    }

    public boolean func_175262_a() {
        return this.field_175271_i != null;
    }

    public void func_175259_b(int par0) {
        int var2 = this.field_175271_i.func_178648_e() + par0;

        while (
            var2 >= 0
                && var2 <= 8
                && (
                    this.field_175271_i.func_178643_a(var2) == SpectatorMenu.field_178657_a
                        || !this.field_175271_i.func_178643_a(var2).func_178662_A_()
                )
        ) {
            var2 += par0;
        }

        if (var2 >= 0 && var2 <= 8) {
            this.field_175271_i.func_178644_b(var2);
            this.field_175270_h = Minecraft.getSystemTime();
        }
    }

    public void func_175261_b() {
        this.field_175270_h = Minecraft.getSystemTime();
        if (this.func_175262_a()) {
            int var1 = this.field_175271_i.func_178648_e();
            if (var1 != -1) {
                this.field_175271_i.func_178644_b(var1);
            }
        } else {
            this.field_175271_i = new SpectatorMenu(this);
        }
    }
}
