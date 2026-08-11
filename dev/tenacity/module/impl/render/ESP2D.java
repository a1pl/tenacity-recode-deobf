package dev.tenacity.module.impl.render;


import dev.tenacity.event.impl.render.NametagRenderEvent;
import dev.tenacity.utils.font.AbstractFontRenderer;
import dev.tenacity.event.impl.render.Render3DEvent;
import dev.tenacity.event.impl.render.ShaderEvent;
import dev.tenacity.utils.tuples.Pair;
import dev.tenacity.utils.misc.MathUtils;
import dev.tenacity.utils.render.LockedResolution;
import dev.tenacity.module.Category;
import dev.tenacity.commands.impl.FriendCommand;
import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.utils.render.ESPUtil;
import dev.tenacity.utils.render.GLUtil;
import dev.tenacity.utils.render.GradientUtil;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.utils.render.RoundedUtil;
import dev.tenacity.module.impl.display.HUDMod;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.ParentAttribute;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ColorSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.MultipleBoolSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.awt.Color;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.StringUtils;
import org.lwjgl.opengl.GL11;
import org.lwjglx.util.vector.Vector4f;

public class ESP2D extends Module {
    private final MultipleBoolSetting f2856 = new MultipleBoolSetting(
        "Valid Entities", new BooleanSetting("Players", true), new BooleanSetting("Animals", true), new BooleanSetting("Mobs", true)
    );
    private final BooleanSetting f2857 = new BooleanSetting("Minecraft Font", true);
    public final BooleanSetting boxEsp = new BooleanSetting("Box", true);
    private final ModeSetting f2858 = new ModeSetting("Box Mode", "Sync", "Sync", "Custom");
    private final ColorSetting f2859 = new ColorSetting("Box Color", Color.PINK);
    private final BooleanSetting f2860 = new BooleanSetting("Item Held Text", true);
    private final BooleanSetting f2861 = new BooleanSetting("Equipment", true);
    private final NumberSetting f2862 = new NumberSetting("Equipment Render Distance", 64.0, 64.0, 4.0, 1.0);
    private final BooleanSetting f2863 = new BooleanSetting("Health Bar", true);
    private final ModeSetting f2864 = new ModeSetting("Health Bar Mode", "Color", "Health", "Color");
    private final BooleanSetting f2865 = new BooleanSetting("Health Bar Text", true);
    private final BooleanSetting f2866 = new BooleanSetting("Nametags", true);
    private final NumberSetting f2867 = new NumberSetting("Tag Scale", 0.75, 1.0, 0.35, 0.05);
    private final BooleanSetting f2868 = new BooleanSetting("Red Tags", false);
    private final MultipleBoolSetting f2869 = new MultipleBoolSetting(
        "Nametag Settings",
        this.f2868,
        new BooleanSetting("Formatted Tags", false),
        new BooleanSetting("Add PostProcessing", false),
        new BooleanSetting("Health Text", true),
        new BooleanSetting("Background", true),
        new BooleanSetting("Red Background", false),
        new BooleanSetting("Round", true)
    );
    private final BooleanSetting f2870 = new BooleanSetting("Performance Mode", false);
    private final ArrayDeque<ESP2D.EntityRenderEntry> f2871 = new ArrayDeque<>(32);
    private final ArrayList<ESP2D.EntityRenderEntry> f2872 = new ArrayList<>(32);
    private static final int f2873 = new Color(66, 246, 123).getRGB();
    private static final int f2874 = new Color(228, 255, 105).getRGB();
    private static final int f2875 = new Color(236, 100, 64).getRGB();
    private static final int f2876 = new Color(255, 65, 68).getRGB();
    private static final int f2877 = new Color(0, 0, 0, 180).getRGB();
    private static final Color f2878 = new Color(10, 10, 10, 130);
    private static final double f2879 = 2304.0;
    private static final int f2880 = 24;
    private static final Comparator<ESP2D.EntityRenderEntry> f2881 = Comparator.comparingDouble(par0 -> par0.distSq);
    private final NumberFormat f2882 = new DecimalFormat("0.#");
    private Color f2883 = Color.BLACK;
    private Color f2884 = Color.BLACK;
    private Color f2885 = Color.BLACK;
    private Color f2886 = Color.BLACK;

    public ESP2D() {
        super("2D ESP", Category.RENDER, "Draws a box in 2D space around entitys");
        this.f2858.addParent(this.boxEsp, ParentAttribute.BOOLEAN_CONDITION);
        this.f2859.addParent(this.f2858, par0 -> par0.is("Custom"));
        this.f2867.addParent(this.f2866, ParentAttribute.BOOLEAN_CONDITION);
        this.f2869.addParent(this.f2866, ParentAttribute.BOOLEAN_CONDITION);
        this.f2864.addParent(this.f2863, ParentAttribute.BOOLEAN_CONDITION);
        this.f2865.addParent(this.f2863, ParentAttribute.BOOLEAN_CONDITION);
        this.f2862.addParent(this.f2861, ParentAttribute.BOOLEAN_CONDITION);
        this.addSettings(
            this.f2856,
            this.f2857,
            this.boxEsp,
            this.f2858,
            this.f2859,
            this.f2860,
            this.f2863,
            this.f2864,
            this.f2865,
            this.f2861,
            this.f2862,
            this.f2866,
            this.f2867,
            this.f2869,
            this.f2870
        );
    }

    private ESP2D.EntityRenderEntry m3004() {
        ESP2D.EntityRenderEntry var1 = this.f2871.pollFirst();
        return var1 != null ? var1 : new ESP2D.EntityRenderEntry();
    }

    private void m3005(ESP2D.EntityRenderEntry par0) {
        par0.entity = null;
        par0.living = null;
        par0.nametagText = null;
        this.f2871.offerFirst(par0);
    }

    private void m3006() {
        for (int var1 = 0; var1 < this.f2872.size(); var1++) {
            this.m3005(this.f2872.get(var1));
        }

        this.f2872.clear();
    }

    private static int m3007(float par0) {
        if (par0 > 0.75F) {
            return f2873;
        } else if (par0 > 0.5F) {
            return f2874;
        } else {
            return par0 > 0.35F ? f2875 : f2876;
        }
    }

    @Override
    public void onNametagRenderEvent(NametagRenderEvent par0) {
        if (this.f2866.isEnabled()) {
            par0.cancel();
        }
    }

    @Override
    public void onRender3DEvent(Render3DEvent par0) {
        this.m3006();
        if (mc.theWorld != null && mc.thePlayer != null) {
            boolean var2 = this.f2866.isEnabled();
            boolean var3 = this.f2857.isEnabled();
            boolean var4 = this.f2869.getSetting("Formatted Tags").isEnabled();
            boolean var5 = this.f2869.getSetting("Health Text").isEnabled();
            boolean var6 = this.f2868.isEnabled();
            boolean var7 = this.f2870.isEnabled();
            AbstractFontRenderer var8 = var3 ? mc.fontRendererObj : tenacityBoldFont20;
            double var9 = mc.thePlayer.posX;
            double var11 = mc.thePlayer.posY;
            double var13 = mc.thePlayer.posZ;
            StringBuilder var15 = new StringBuilder(48);

            for (Entity var17 : mc.theWorld.loadedEntityList) {
                if (this.m3009(var17)) {
                    double var18 = var17.posX - var9;
                    double var20 = var17.posY - var11;
                    double var22 = var17.posZ - var13;
                    double var24 = var18 * var18 + var20 * var20 + var22 * var22;
                    if ((!var7 || !(var24 > 2304.0)) && ESPUtil.isInView(var17)) {
                        ESP2D.EntityRenderEntry var26 = this.m3004();
                        if (ESPUtil.getEntityPositionsOn2D(var17, var26.pos) && var26.pos.x != Float.MAX_VALUE) {
                            var26.entity = var17;
                            var26.distSq = var24;
                            var26.living = var17 instanceof EntityLivingBase ? (EntityLivingBase)var17 : null;
                            if (var26.living != null) {
                                EntityLivingBase var27 = var26.living;
                                var26.healthFraction = var27.getHealth() / var27.getMaxHealth();
                                var26.healthColorRGB = m3007(var26.healthFraction);
                                if (var2) {
                                    String var28 = var4
                                        ? var27.getDisplayName().getFormattedText()
                                        : StringUtils.stripControlCodes(var27.getDisplayName().getUnformattedText());
                                    var15.setLength(0);
                                    var15.append(FriendCommand.isFriend(var27.getName()) ? "§d" : (var6 ? "§c" : "§f"));
                                    var15.append(var28);
                                    if (var5) {
                                        var15.append(" §7[§r")
                                            .append(this.f2882.format(var27.getHealth()))
                                            .append(" HP§7]");
                                    }

                                    var26.nametagText = var15.toString();
                                    var26.nametagTextWidth = var8.getStringWidth(var26.nametagText);
                                } else {
                                    var26.nametagText = null;
                                    var26.nametagTextWidth = 0.0F;
                                }
                            } else {
                                var26.nametagText = null;
                                var26.nametagTextWidth = 0.0F;
                                var26.healthFraction = 0.0F;
                                var26.healthColorRGB = f2873;
                            }

                            this.f2872.add(var26);
                        } else {
                            this.m3005(var26);
                        }
                    }
                }
            }

            if (var7 && this.f2872.size() > 24) {
                Collections.sort(this.f2872, f2881);

                for (int var29 = this.f2872.size() - 1; var29 >= 24; var29--) {
                    this.m3005(this.f2872.remove(var29));
                }
            }
        }
    }

    @Override
    public void onShaderEvent(ShaderEvent par0) {
        if (!this.f2872.isEmpty()) {
            if (this.f2866.isEnabled()) {
                if (this.f2869.getSetting("Add PostProcessing").isEnabled()) {
                    boolean var2 = this.f2857.isEnabled();
                    boolean var3 = this.f2869.getSetting("Round").isEnabled();
                    boolean var4 = this.f2869.getSetting("Red Background").isEnabled();
                    AbstractFontRenderer var5 = var2 ? mc.fontRendererObj : tenacityBoldFont20;
                    double var6 = this.f2867.getValue();
                    double var8 = var5.getHeight() * var6;
                    Color var10 = var4 ? Color.RED : Color.BLACK;
                    int var11 = var10.getRGB();
                    int var12 = 0;

                    for (int var13 = this.f2872.size(); var12 < var13; var12++) {
                        ESP2D.EntityRenderEntry var14 = this.f2872.get(var12);
                        if (var14.living != null && var14.nametagText != null) {
                            Vector4f var15 = var14.pos;
                            float var16 = var15.getX();
                            float var17 = var15.getY();
                            float var18 = var15.getZ();
                            float var19 = var14.nametagTextWidth;
                            float var20 = var16 + (var18 - var16) / 2.0F;
                            var20 = (float)(var20 - var19 * var6 / 2.0);
                            GL11.glPushMatrix();
                            GL11.glTranslated(var20, var17 - (var8 + 2.0), 0.0);
                            GL11.glScaled(var6, var6, 1.0);
                            GL11.glTranslated(-var20, -(var17 - (var8 + 2.0)), 0.0);
                            RenderUtil.resetColor();
                            GLUtil.startBlend();
                            if (var3) {
                                RoundedUtil.drawRound(
                                    var20 - 3.0F,
                                    (float)(var17 - (var8 + 7.0)),
                                    var19 + 6.0F,
                                    (float)(var8 / var6 + 4.0),
                                    4.0F,
                                    var10
                                );
                            } else {
                                Gui.drawRect2(
                                    var20 - 3.0F, (float)(var17 - (var8 + 7.0)), var19 + 6.0F, var8 / var6 + 4.0, var11
                                );
                            }

                            GL11.glPopMatrix();
                        }
                    }
                }
            }
        }
    }

    @Override
    public void onRender2DEvent(LockedResolution par0) {
        if (this.f2858.is("Custom")) {
            if (this.f2859.isRainbow()) {
                this.f2883 = this.f2859.getRainbow().getColor(0);
                this.f2884 = this.f2859.getRainbow().getColor(90);
                this.f2885 = this.f2859.getRainbow().getColor(180);
                this.f2886 = this.f2859.getRainbow().getColor(270);
            } else {
                this.m3008(Pair.of(this.f2859.getColor(), this.f2859.getAltColor()));
            }
        } else if (HUDMod.isRainbowTheme()) {
            this.f2883 = HUDMod.color1.getRainbow().getColor(0);
            this.f2884 = HUDMod.color1.getRainbow().getColor(90);
            this.f2885 = HUDMod.color1.getRainbow().getColor(180);
            this.f2886 = HUDMod.color1.getRainbow().getColor(270);
        } else {
            this.m3008(HUDMod.getClientColors());
        }

        if (!this.f2872.isEmpty()) {
            boolean var2 = this.f2866.isEnabled();
            boolean var3 = this.f2860.isEnabled();
            boolean var4 = this.f2861.isEnabled();
            boolean var5 = this.f2863.isEnabled();
            boolean var6 = this.f2864.is("Color");
            boolean var7 = this.f2865.isEnabled();
            boolean var8 = this.boxEsp.isEnabled();
            boolean var9 = this.f2857.isEnabled();
            boolean var10 = this.f2869.getSetting("Background").isEnabled();
            boolean var11 = this.f2869.getSetting("Red Background").isEnabled();
            boolean var12 = this.f2869.getSetting("Round").isEnabled();
            AbstractFontRenderer var13 = var9 ? mc.fontRendererObj : tenacityBoldFont20;
            double var14 = this.f2867.getValue();
            double var16 = var13.getHeight() * var14;
            float var18 = (float)var16;
            Color var19 = var11 ? ColorUtil.applyOpacity(Color.RED, 0.65F) : f2878;
            int var20 = var19.getRGB();
            double var21 = this.f2862.getValue();
            double var23 = var21 * var21;
            int var25 = 0;

            for (int var26 = this.f2872.size(); var25 < var26; var25++) {
                ESP2D.EntityRenderEntry var27 = this.f2872.get(var25);
                Vector4f var28 = var27.pos;
                float var29 = var28.getX();
                float var30 = var28.getY();
                float var31 = var28.getZ();
                float var32 = var28.getW();
                if (var27.living != null) {
                    EntityLivingBase var33 = var27.living;
                    if (var2 && var27.nametagText != null) {
                        String var34 = var27.nametagText;
                        float var35 = var27.nametagTextWidth;
                        int var36 = var27.healthColorRGB;
                        float var37 = var29 + (var31 - var29) / 2.0F;
                        var37 = (float)(var37 - var35 * var14 / 2.0);
                        GL11.glPushMatrix();
                        GL11.glTranslated(var37, var30 - (var16 + 2.0), 0.0);
                        GL11.glScaled(var14, var14, 1.0);
                        GL11.glTranslated(-var37, -(var30 - (var16 + 2.0)), 0.0);
                        if (var10) {
                            if (var12) {
                                RoundedUtil.drawRound(
                                    var37 - 3.0F,
                                    (float)(var30 - (var16 + 7.0)),
                                    var35 + 6.0F,
                                    (float)(var16 / var14 + 4.0),
                                    4.0F,
                                    var19
                                );
                            } else {
                                Gui.drawRect2(
                                    var37 - 3.0F,
                                    (float)(var30 - (var16 + 7.0)),
                                    var35 + 6.0F,
                                    var16 / var14 + 4.0,
                                    var20
                                );
                            }
                        }

                        RenderUtil.resetColor();
                        if (var9) {
                            RenderUtil.resetColor();
                            mc.fontRendererObj
                                .drawString(
                                    StringUtils.stripControlCodes(var34),
                                    var37 + 0.5F,
                                    (float)(var30 - (var16 + 4.0)) + 0.5F,
                                    Color.BLACK
                                );
                            RenderUtil.resetColor();
                            mc.fontRendererObj.drawString(var34, var37, (float)(var30 - (var16 + 4.0)), var36);
                        } else {
                            tenacityBoldFont20.drawSmoothStringWithShadow(
                                var34, var37, (float)(var30 - (var16 + 5.0)), var36
                            );
                        }

                        GL11.glPopMatrix();
                    }

                    boolean var47 = var27.distSq <= var23;
                    if (var3 && var47 && var33.getHeldItem() != null) {
                        float var48 = 0.5F;
                        String var52 = var33.getHeldItem().getDisplayName();
                        float var56 = var13.getStringWidth(var52);
                        float var38 = var29 + (var31 - var29) / 2.0F;
                        var38 -= var56 * 0.5F / 2.0F;
                        GL11.glPushMatrix();
                        GL11.glTranslated(var38, var32 + 4.0F, 0.0);
                        GL11.glScaled(0.5, 0.5, 1.0);
                        GL11.glTranslated(-var38, -(var32 + 4.0F), 0.0);
                        GlStateManager.bindTexture(0);
                        RenderUtil.resetColor();
                        Gui.drawRect2(var38 - 3.0F, var32 + 1.0F, var56 + 6.0F, var13.getHeight() + 5, f2878.getRGB());
                        if (var9) {
                            mc.fontRendererObj.drawStringWithShadow(var52, var38, var32 + 4.0F, -1);
                        } else {
                            tenacityBoldFont20.drawSmoothStringWithShadow(var52, var38, var32 + 4.0F, -1);
                        }

                        GL11.glPopMatrix();
                    }

                    if (var4 && var47) {
                        float var49 = 0.4F;
                        float var53 = var31 + 5.0F;
                        float var57 = var30 - 1.0F;
                        GL11.glPushMatrix();
                        GL11.glTranslated(var53, var57, 0.0);
                        GL11.glScaled(0.4F, 0.4F, 1.0);
                        GL11.glTranslated(-var53, -var30, 0.0);
                        RenderUtil.resetColor();
                        RenderHelper.enableGUIStandardItemLighting();
                        float var60 = 0.0F;
                        float var39 = var32 - var30 - 2.0F;

                        for (int var40 = 3; var40 >= 0; var40--) {
                            if (var33.getCurrentArmor(var40) == null) {
                                var60 += var39 / 3.0F / 0.4F;
                            } else {
                                mc.getRenderItem()
                                    .renderItemAndEffectIntoGUI(
                                        var33.getCurrentArmor(var40), (int)var53, (int)(var57 + var60)
                                    );
                                var60 += var39 / 3.0F / 0.4F;
                            }
                        }

                        RenderHelper.disableStandardItemLighting();
                        GL11.glPopMatrix();
                    }

                    if (var5) {
                        float var50 = var27.healthFraction;
                        int var54 = var27.healthColorRGB;
                        float var58 = var32 - var30 + 1.0F;
                        Gui.drawRect2(var29 - 3.5F, var30 - 0.5F, 2.0, var58 + 1.0F, f2877);
                        if (var6) {
                            GradientUtil.drawGradientTB(var29 - 3.0F, var30, 1.0F, var58, 0.3F, this.f2883, this.f2886);
                            GradientUtil.drawGradientTB(
                                var29 - 3.0F,
                                var30 + (var58 - var58 * var50),
                                1.0F,
                                var58 * var50,
                                1.0F,
                                this.f2883,
                                this.f2886
                            );
                        } else {
                            Gui.drawRect2(
                                var29 - 3.0F,
                                var30,
                                1.0,
                                var58,
                                ColorUtil.applyOpacity(new Color(var54, true), 0.3F).getRGB()
                            );
                            Gui.drawRect2(var29 - 3.0F, var30 + (var58 - var58 * var50), 1.0, var58 * var50, var54);
                        }

                        if (var7) {
                            var50 *= 100.0F;
                            String var61 = String.valueOf(MathUtils.round(var50, 1)).substring(0, var50 == 100.0F ? 3 : 2);
                            String var62 = var61 + "%";
                            double var63 = 0.5;
                            float var42 = var29 - (var13.getStringWidth(var62) / 2.0F + 2.0F);
                            float var43 = var9
                                ? (float)(mc.fontRendererObj.FONT_HEIGHT * 0.5)
                                : (float)(tenacityBoldFont20.getHeight() * 0.5);
                            float var44 = var58 - var43;
                            float var45 = var30 + (var44 - var44 * (var50 / 100.0F));
                            GL11.glPushMatrix();
                            GL11.glTranslated(var42 - 5.0F, var45, 1.0);
                            GL11.glScaled(0.5, 0.5, 1.0);
                            GL11.glTranslated(-(var42 - 5.0F), -var45, 1.0);
                            if (var9) {
                                mc.fontRendererObj.drawStringWithShadow(var62, var42, var45, -1);
                            } else {
                                tenacityBoldFont20.drawSmoothStringWithShadow(var62, var42, var45, -1);
                            }

                            GL11.glPopMatrix();
                        }
                    }
                }

                if (var8) {
                    float var46 = 0.5F;
                    RenderUtil.resetColor();
                    GradientUtil.drawGradientLR(var29, var30, var31 - var29, 1.0F, 1.0F, this.f2883, this.f2884);
                    GradientUtil.drawGradientTB(var29, var30, 1.0F, var32 - var30, 1.0F, this.f2883, this.f2886);
                    GradientUtil.drawGradientLR(var29, var32, var31 - var29, 1.0F, 1.0F, this.f2886, this.f2885);
                    GradientUtil.drawGradientTB(var31, var30, 1.0F, var32 - var30 + 1.0F, 1.0F, this.f2884, this.f2885);
                    Gui.drawRect2(var29 - 0.5F, var30 - var46, var31 - var29 + 2.0F, var46, Color.BLACK.getRGB());
                    Gui.drawRect2(var29 - var46, var30, var46, var32 - var30 + 1.0F, Color.BLACK.getRGB());
                    Gui.drawRect2(var29 - 0.5F, var32 + 1.0F, var31 - var29 + 2.0F, var46, Color.BLACK.getRGB());
                    Gui.drawRect2(var31 + 1.0F, var30, var46, var32 - var30 + 1.0F, Color.BLACK.getRGB());
                    Gui.drawRect2(var29 + 1.0F, var30 + 1.0F, var31 - var29 - 1.0F, var46, Color.BLACK.getRGB());
                    Gui.drawRect2(var29 + 1.0F, var30 + 1.0F, var46, var32 - var30 - 1.0F, Color.BLACK.getRGB());
                    Gui.drawRect2(var29 + 1.0F, var32 - var46, var31 - var29 - 1.0F, var46, Color.BLACK.getRGB());
                    Gui.drawRect2(var31 - var46, var30 + 1.0F, var46, var32 - var30 - 1.0F, Color.BLACK.getRGB());
                }
            }
        }
    }

    private void m3008(Pair<Color, Color> par0) {
        this.f2883 = ColorUtil.interpolateColorsBackAndForth(15, 0, (Color)par0.getFirst(), (Color)par0.getSecond(), false);
        this.f2884 = ColorUtil.interpolateColorsBackAndForth(15, 90, (Color)par0.getFirst(), (Color)par0.getSecond(), false);
        this.f2885 = ColorUtil.interpolateColorsBackAndForth(15, 180, (Color)par0.getFirst(), (Color)par0.getSecond(), false);
        this.f2886 = ColorUtil.interpolateColorsBackAndForth(15, 270, (Color)par0.getFirst(), (Color)par0.getSecond(), false);
    }

    private boolean m3009(Entity par0) {
        if (par0.isDead) {
            return false;
        } else if (par0.isInvisible() && !(par0 instanceof EntityPlayer)) {
            return false;
        } else if (this.f2856.getSetting("Players").isEnabled() && par0 instanceof EntityPlayer) {
            return par0 == mc.thePlayer
                ? mc.gameSettings.thirdPersonView != 0
                : !par0.getDisplayName().getUnformattedText().contains("[NPC");
        } else {
            return this.f2856.getSetting("Animals").isEnabled() && par0 instanceof EntityAnimal
                ? true
                : this.f2856.getSetting("mobs").isEnabled() && par0 instanceof EntityMob;
        }
    }

    private static final class EntityRenderEntry {
        Entity entity;
        EntityLivingBase living;
        final Vector4f pos = new Vector4f();
        String nametagText;
        float nametagTextWidth;
        int healthColorRGB;
        float healthFraction;
        double distSq;

        private EntityRenderEntry() {
        }
    }
}
