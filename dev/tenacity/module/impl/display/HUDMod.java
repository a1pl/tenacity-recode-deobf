package dev.tenacity.module.impl.display;


import dev.tenacity.utils.font.AbstractFontRenderer;
import dev.tenacity.event.impl.render.ShaderEvent;
import dev.tenacity.utils.tuples.Pair;
import dev.tenacity.utils.animations.impl.EaseOutExpo;
import dev.tenacity.utils.misc.RomanNumeralUtils;
import dev.tenacity.utils.render.LockedResolution;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.utils.animations.Animation;
import dev.tenacity.utils.animations.Direction;
import dev.tenacity.utils.font.CustomFont;
import dev.tenacity.utils.player.MovementUtils;
import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.utils.render.GLUtil;
import dev.tenacity.utils.render.GradientUtil;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.utils.render.RoundedUtil;
import dev.tenacity.utils.render.Theme;
import dev.tenacity.utils.server.PingerUtils;
import dev.tenacity.module.Module;
import dev.tenacity.module.impl.combat.KillAura;
import dev.tenacity.module.impl.player.ChestStealer;
import dev.tenacity.module.impl.player.InvManager;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ColorSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.MultipleBoolSetting;
import dev.tenacity.module.settings.impl.StringSetting;
import java.awt.Color;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class HUDMod extends Module {
    private final StringSetting f1805 = new StringSetting("Client Name");
    private final ModeSetting f1806 = new ModeSetting(
        "Watermark Mode", "Tenacity", "Tenacity", "Plain Text", "Neverlose", "Tenasense", "Tenabition", "Logo", "None"
    );
    public static final ColorSetting color1 = new ColorSetting("Color 1", new Color(-6281004));
    public static final ColorSetting color2 = new ColorSetting("Color 2", new Color(-16774913));
    public static final ModeSetting theme = Theme.getModeSetting("Theme Selection", "Tenacity");
    public static final ModeSetting language = new ModeSetting("Language", "EN_US", "EN_US", "RU_RU", "ZH_HK", "ZH_CN", "DE_DE", "FR_FR");
    public static final BooleanSetting customFont = new BooleanSetting("Custom Font", true);
    private static final MultipleBoolSetting f1807 = new MultipleBoolSetting(
        "Info Options",
        new BooleanSetting("Show Ping", false),
        new BooleanSetting("Semi-Bold Info", true),
        new BooleanSetting("White Info", false),
        new BooleanSetting("Info Shadow", true)
    );
    public static final MultipleBoolSetting hudCustomization = new MultipleBoolSetting(
        "HUD Options",
        new BooleanSetting("Radial Gradients", true),
        new BooleanSetting("Potion HUD", true),
        new BooleanSetting("Armor HUD", true),
        new BooleanSetting("Render Cape", true),
        new BooleanSetting("Lowercase", false)
    );
    private static final MultipleBoolSetting f1808 = new MultipleBoolSetting(
        "Disable Buttons",
        new BooleanSetting("Disable KillAura", true),
        new BooleanSetting("Disable InvManager", true),
        new BooleanSetting("Disable ChestStealer", true)
    );
    public static int offsetValue = 0;
    private final Animation f1809 = new EaseOutExpo(500, 1.0);
    private int f1810 = 0;
    private boolean f1811 = true;
    public static float xOffset = 0.0F;
    private final Map<String, String> f1812 = new LinkedHashMap<>();

    public HUDMod() {
        super("HUD", Category.RENDER, "customizes the client's appearance");
        color1.addParent(theme, par0 -> par0.is("Custom Theme"));
        color2.addParent(theme, par0 -> par0.is("Custom Theme") && !color1.isRainbow());
        this.addSettings(this.f1805, this.f1806, theme, color1, color2, customFont, f1807, hudCustomization, f1808);
        if (!this.enabled) {
            this.toggleSilent();
        }
    }

    @Override
    public void onShaderEvent(ShaderEvent par0) {
        Pair var2 = getClientColors();
        String var3 = "Tenacity";
        if (par0.isBloom()) {
            boolean var4 = par0.getBloomOptions().getSetting("Watermark").isEnabled();
            if (!var4) {
                var2 = Pair.of(Color.BLACK);
            }

            if (!this.f1805.getString().equals("")) {
                var3 = this.f1805.getString().replace("%time%", getCurrentTimeStamp());
            }

            String var5 = get(var3);
            String var6 = Client.INSTANCE.getIntentAccount().username;
            switch (this.f1806.getMode()) {
                case "Logo":
                    float var9 = 55.0F;
                    float var10 = tenacityBoldFont32.getStringWidth(var5);
                    GL11.glEnable(3089);
                    RenderUtil.scissor(10.0, 7.0, 13.0F + var9 + var10 + 5.0F, var9);
                    tenacityBoldFont32.drawString(
                        var5,
                        13.0F + var9 - var10 + var10 * this.f1809.getOutput().floatValue(),
                        8.0F + tenacityBoldFont32.getMiddleOfBox(var9),
                        ColorUtil.applyOpacity(var4 ? -1 : 0, this.f1809.getOutput().floatValue())
                    );
                    GL11.glDisable(3089);
                    GradientUtil.applyGradientCornerLR(
                        27.0F,
                        23.0F,
                        var9 - 28.0F,
                        var9 - 28.0F,
                        1.0F,
                        (Color)var2.getSecond(),
                        (Color)var2.getFirst(),
                        () -> {
                            mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/watermarkBack.png"));
                            Gui.drawModalRectWithCustomSizedTexture(7.0F, 7.0F, 0.0F, 0.0F, var9, var9, var9, var9);
                        }
                    );
                    break;
                case "Tenacity":
                    float var11 = 6.0F;
                    float var12 = 6.0F;
                    float var13 = tenacityFont16.getStringWidth(Client.INSTANCE.getVersion());
                    float var14 = var11 + tenacityBoldFont40.getStringWidth(var5);
                    float var15 = this.f1811 ? var14 + var13 - var11 : tenacityBoldFont40.getStringWidth(var5);
                    RenderUtil.resetColor();
                    GradientUtil.applyGradientHorizontal(
                        var11, var12, var15, 20.0F, 1.0F, (Color)var2.getFirst(), (Color)var2.getSecond(), () -> {
                            RenderUtil.setAlphaLimit(0.0F);
                            tenacityBoldFont40.drawString(var5, var11, var12, 0);
                            if (this.f1811) {
                                tenacityFont16.drawString(Client.INSTANCE.getVersion(), var14, var12, 0);
                            }
                        }
                    );
                    break;
                case "Plain Text":
                    AbstractFontRenderer var16 = mc.fontRendererObj;
                    if (customFont.isEnabled()) {
                        var16 = tenacityFont24;
                    }

                    AbstractFontRenderer var17 = var16;
                    GradientUtil.applyGradientHorizontal(
                        5.0F,
                        5.0F,
                        var17.getStringWidth(var5),
                        var17.getHeight(),
                        1.0F,
                        (Color)var2.getFirst(),
                        (Color)var2.getSecond(),
                        () -> {
                            RenderUtil.setAlphaLimit(0.0F);
                            var17.drawString(var5, 5.5F, 5.5F, new Color(0, 0, 0, 0).getRGB());
                        }
                    );
                    break;
                case "Neverlose":
                    CustomFont var18 = tenacityFont18;
                    String var19 = String.format(
                        " §8|§f %s fps §8|§f %s §8|§f %s",
                        Minecraft.getDebugFPS(),
                        var6,
                        !mc.isSingleplayer() && mc.getCurrentServerData() != null
                            ? mc.getCurrentServerData().serverIP
                            : "singleplayer"
                    );
                    var3 = var3.toUpperCase();
                    float var20 = neverloseFont.size(22).getStringWidth(var3);
                    RoundedUtil.drawRound(
                        4.0F,
                        4.5F,
                        var20 + var18.getStringWidth(var19) + 6.0F,
                        var18.getHeight() + 6,
                        2.0F,
                        Color.BLACK
                    );
                    break;
                case "Tenasense":
                    String var21 = "§ftena§rsense§f - "
                        + var6
                        + " - "
                        + (mc.isSingleplayer() ? "singleplayer" : mc.getCurrentServerData().serverIP)
                        + " - "
                        + PingerUtils.getPing()
                        + "ms ";
                    float var22 = 4.5F;
                    float var23 = 4.5F;
                    Gui.drawRect2(
                        var22,
                        var23,
                        tenacityFont16.getStringWidth(var21) + 7.0F,
                        18.5,
                        var4 ? new Color(59, 57, 57).getRGB() : Color.BLACK.getRGB()
                    );
            }
        }
    }

    @Override
    public void onRender2DEvent(LockedResolution par0) {
        ScaledResolution var2 = new ScaledResolution(mc);
        Pair var3 = getClientColors();
        String var4 = "Tenacity";
        PostProcessing var5 = Client.INSTANCE.getModuleCollection().getModule(PostProcessing.class);
        if (!var5.isEnabled()) {
            this.f1811 = false;
        }

        if (!this.f1805.getString().equals("")) {
            var4 = this.f1805.getString().replace("%time%", getCurrentTimeStamp());
        }

        this.f1811 = var4.equalsIgnoreCase("Tenacity");
        String var6 = get(var4);
        String var7 = Client.INSTANCE.getIntentAccount().username;
        switch (this.f1806.getMode()) {
            case "Logo":
                float var10 = 55.0F;
                if (MovementUtils.isMoving()) {
                    this.f1810 = 0;
                } else {
                    this.f1810 = Math.min(this.f1810 + 1, 301);
                }

                this.f1809.setDirection(this.f1810 < 300 ? Direction.BACKWARDS : Direction.FORWARDS);
                float var11 = tenacityBoldFont32.getStringWidth(var6);
                GL11.glEnable(3089);
                RenderUtil.scissor(10.0, 7.0, 13.0F + var10 + var11 + 5.0F, var10);
                tenacityBoldFont32.drawString(
                    var6,
                    13.0F + var10 - var11 + var11 * this.f1809.getOutput().floatValue(),
                    8.0F + tenacityBoldFont32.getMiddleOfBox(var10),
                    ColorUtil.applyOpacity(-1, 0.7F * this.f1809.getOutput().floatValue())
                );
                GL11.glDisable(3089);
                RenderUtil.color(Color.BLUE.getRGB());
                GradientUtil.applyGradientCornerLR(
                    27.0F,
                    23.0F,
                    var10 - 28.0F,
                    var10 - 28.0F,
                    1.0F,
                    (Color)var3.getSecond(),
                    (Color)var3.getFirst(),
                    () -> {
                        mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/watermarkBack.png"));
                        Gui.drawModalRectWithCustomSizedTexture(7.0F, 7.0F, 0.0F, 0.0F, var10, var10, var10, var10);
                    }
                );
                RenderUtil.color(-1);
                GLUtil.startBlend();
                mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/watermarkT.png"));
                Gui.drawModalRectWithCustomSizedTexture(7.0F, 7.0F, 0.0F, 0.0F, var10, var10, var10, var10);
                break;
            case "Tenacity":
                float var12 = 5.0F;
                float var13 = 5.0F;
                float var14 = 1.0F;
                float var15 = tenacityFont16.getStringWidth(Client.INSTANCE.getVersion());
                float var16 = var12 + tenacityBoldFont40.getStringWidth(var6);
                float var17 = this.f1811 ? var16 + var15 - var12 : tenacityBoldFont40.getStringWidth(var6);
                String var18 = var6;
                Pair var19 = var3.apply((par0x, par1) -> Pair.of(ColorUtil.darker(par0x, 0.6F), ColorUtil.darker(par1, 0.6F)));
                GradientUtil.applyGradientHorizontal(
                    var12 + var14,
                    var13 + var14,
                    var17 + var14,
                    20.0F,
                    1.0F,
                    (Color)var19.getFirst(),
                    (Color)var19.getSecond(),
                    () -> {
                        RenderUtil.setAlphaLimit(0.0F);
                        tenacityBoldFont40.drawString(var18, var12 + var14, var13 + var14, 0);
                        if (this.f1811) {
                            tenacityFont16.drawString(
                                Client.INSTANCE.getVersion(), var16 + var14 / 2.0F, var13 + var14 / 2.0F, 0
                            );
                        }
                    }
                );
                RenderUtil.resetColor();
                GradientUtil.applyGradientHorizontal(
                    var12, var13, var17, 20.0F, 1.0F, (Color)var3.getFirst(), (Color)var3.getSecond(), () -> {
                        RenderUtil.setAlphaLimit(0.0F);
                        tenacityBoldFont40.drawString(var18, var12, var13, 0);
                        if (this.f1811) {
                            tenacityFont16.drawString(Client.INSTANCE.getVersion(), var16, var13, 0);
                        }
                    }
                );
                break;
            case "Plain Text":
                AbstractFontRenderer var20 = mc.fontRendererObj;
                if (customFont.isEnabled()) {
                    var20 = tenacityBoldFont26;
                }

                AbstractFontRenderer var21 = var20;
                var6 = get(var4);
                var20.drawString(var6, 5.5F, 5.5F, Color.BLACK.getRGB());
                String var22 = var6;
                GradientUtil.applyGradientHorizontal(
                    5.0F,
                    5.0F,
                    var20.getStringWidth(var6),
                    var20.getHeight(),
                    1.0F,
                    (Color)var3.getFirst(),
                    (Color)var3.getSecond(),
                    () -> {
                        RenderUtil.setAlphaLimit(0.0F);
                        var21.drawString(var22, 5.0F, 5.0F, new Color(0, 0, 0, 0).getRGB());
                    }
                );
                break;
            case "Neverlose":
                CustomFont var23 = neverloseFont.size(22);
                CustomFont var24 = tenacityFont18;
                String var25 = String.format(
                    " §8|§f %s fps §8|§f %s §8|§f %s",
                    Minecraft.getDebugFPS(),
                    var7,
                    !mc.isSingleplayer() && mc.getCurrentServerData() != null
                        ? mc.getCurrentServerData().serverIP
                        : "singleplayer"
                );
                var4 = var4.toUpperCase();
                float var26 = var23.getStringWidth(var4);
                RoundedUtil.drawRound(
                    4.0F, 4.5F, var26 + var24.getStringWidth(var25) + 6.0F, var24.getHeight() + 6, 2.0F, Color.BLACK
                );
                var24.drawString(var25, 7.5F + var26, 7.5F, -1);
                var23.drawString(var4, 7.5F, 8.0F, new Color(0, 149, 200).getRGB());
                var23.drawString(var4, 7.0F, 7.5F, -1);
                break;
            case "Tenasense":
                String var27 = "§ftena§rsense§f - "
                    + var7
                    + " - "
                    + (mc.isSingleplayer() ? "singleplayer" : mc.getCurrentServerData().serverIP)
                    + " - "
                    + PingerUtils.getPing()
                    + "ms ";
                float var28 = 4.5F;
                float var29 = 4.5F;
                int var30 = new Color(59, 57, 57).darker().getRGB();
                Gui.drawRect2(
                    var28, var29, tenacityFont16.getStringWidth(var27) + 7.0F, 18.5, new Color(59, 57, 57).getRGB()
                );
                Gui.drawRect2(
                    var28 + 2.5,
                    var29 + 2.5,
                    tenacityFont16.getStringWidth(var27) + 2.0F,
                    13.0,
                    new Color(23, 23, 23).getRGB()
                );
                Gui.drawRect2(var28 + 1.0F, var29 + 1.0F, tenacityFont16.getStringWidth(var27) + 5.0F, 0.5, var30);
                Gui.drawRect2(var28 + 1.0F, var29 + 17.0F, tenacityFont16.getStringWidth(var27) + 5.0F, 0.5, var30);
                Gui.drawRect2(var28 + 1.0F, var29 + 1.5, 0.5, 16.0, var30);
                Gui.drawRect2(var28 + 1.5 + tenacityFont16.getStringWidth(var27) + 4.0, var29 + 1.5, 0.5, 16.0, var30);
                GradientUtil.drawGradientLR(
                    var28 + 2.5F,
                    var29 + 14.5F,
                    tenacityFont16.getStringWidth(var27) + 2.0F,
                    1.0F,
                    1.0F,
                    (Color)var3.getFirst(),
                    (Color)var3.getSecond()
                );
                Gui.drawRect2(var28 + 2.5, var29 + 16.0F, tenacityFont16.getStringWidth(var27) + 2.0F, 0.5, var30);
                tenacityFont16.drawString(var27, var28 + 4.5F, var29 + 5.5F, ((Color)var3.getSecond()).getRGB());
                break;
            case "Tenabition":
                StringBuilder var31 = new StringBuilder(var4.replace("tenacity", "Tenabition")).insert(1, "§7");
                var31.append(" [§fFPS: ").append(Minecraft.getDebugFPS()).append("§7]");
                RenderUtil.resetColor();
                mc.fontRendererObj
                    .drawStringWithShadow(var31.toString(), 4.0F, 4.0F, ((Color)var3.getFirst()).getRGB());
        }

        RenderUtil.resetColor();
        this.m1612();
        RenderUtil.resetColor();
        this.m1613(var3);
        this.m1615(var2);
    }

    private void m1612() {
        AbstractFontRenderer var1 = customFont.isEnabled() ? tenacityFont20 : mc.fontRendererObj;
        ScaledResolution var2 = new ScaledResolution(mc);
        float var3 = (float)(14.5 * GuiChat.openingAnimation.getOutput().floatValue());
        boolean var4 = f1807.isEnabled("Info Shadow");
        if (hudCustomization.getSetting("Potion HUD").isEnabled()) {
            ArrayList var5 = new ArrayList<>(mc.thePlayer.getActivePotionEffects());
            var5.sort(Comparator.comparingDouble(par1 -> -var1.getStringWidth(I18n.format(par1.getEffectName()))));
            int var6 = 0;

            for (PotionEffect var8 : var5) {
                Potion var9 = Potion.potionTypes[var8.getPotionID()];
                String var10 = I18n.format(var9.getName())
                    + (var8.getAmplifier() > 0 ? " " + RomanNumeralUtils.generate(var8.getAmplifier() + 1) : "");
                Color var11 = new Color(var9.getLiquidColor());
                String var12 = get(var10 + " §7[" + Potion.getDurationString(var8) + "]");
                var1.drawString(
                    var12,
                    var2.getScaledWidth() - var1.getStringWidth(var12) - 2.0F,
                    -10 + var2.getScaledHeight() - var1.getHeight() + (7 - 10 * (var6 + 1)) - var3,
                    new Color(var11.getRed(), var11.getGreen(), var11.getBlue(), 255).getRGB(),
                    var4
                );
                var6++;
            }

            offsetValue = var6 * var1.getHeight();
        }

        String var13 = "5.12.6 - " + (customFont.isEnabled() ? "" : "§l") + Client.RELEASE.getName() + "§r";
        var13 = var13 + " | " + Client.INSTANCE.getIntentAccount().username;
        var13 = var13 + " (" + Client.INSTANCE.getIntentAccount().client_uid + ")";
        var13 = get(var13);
        float var17 = var2.getScaledWidth() - (var1.getStringWidth(var13) + 3.0F);
        float var18 = var2.getScaledHeight() - (var1.getHeight() + 3) - var3;
        Pair var19 = getClientColors();
        String var20 = var13;
        float var21 = customFont.isEnabled() ? 0.5F : 1.0F;
        var1.drawString(var20, var17 + var21, var18 + var21, -16777216);
        GradientUtil.applyGradientHorizontal(
            var17,
            var18,
            var1.getStringWidth(var13),
            20.0F,
            1.0F,
            (Color)var19.getFirst(),
            (Color)var19.getSecond(),
            () -> {
                RenderUtil.setAlphaLimit(0.0F);
                var1.drawString(var20, var17, var18, -1);
            }
        );
    }

    private void m1613(Pair<Color, Color> par0) {
        boolean var2 = f1807.isEnabled("Info Shadow");
        boolean var3 = f1807.isEnabled("Semi-Bold Info");
        boolean var4 = f1807.isEnabled("White Info");
        String var5 = var3 ? "§l" : "";
        ScaledResolution var6 = new ScaledResolution(mc);
        this.f1812
            .put(
                "XYZ",
                Math.round(mc.thePlayer.posX)
                    + " "
                    + Math.round(mc.thePlayer.posY)
                    + " "
                    + Math.round(mc.thePlayer.posZ)
            );
        this.f1812.put("Speed", String.valueOf(this.m1614()));
        this.f1812.put("FPS", String.valueOf(Minecraft.getDebugFPS()));
        if (f1807.isEnabled("Show Ping")) {
            this.f1812.put("Ping", PingerUtils.getPing());
            GuiNewChat.chatPos = 10;
        } else {
            GuiNewChat.chatPos = 17;
            this.f1812.remove("Ping");
        }

        AbstractFontRenderer var7 = tenacityFont20;
        if (!customFont.isEnabled()) {
            var7 = mc.fontRendererObj;
        }

        if (var3) {
            xOffset = var7.getStringWidth("§lXYZ: " + this.f1812.get("XYZ"));
        } else {
            xOffset = var7.getStringWidth("XYZ: " + this.f1812.get("XYZ"));
        }

        float var8 = (float)(14.5 * GuiChat.openingAnimation.getOutput().floatValue());
        float var9 = customFont.isEnabled() ? 0.5F : 1.0F;
        float var10 = customFont.isEnabled() ? 1.0F : 0.5F;
        float var11 = !customFont.isEnabled() ? -1.0F : 0.0F;
        if (var4) {
            float var12 = var7.getHeight() + 2 + var8 + var11;

            for (Entry var14 : this.f1812.entrySet()) {
                var7.drawString(
                    get(var5 + (String)var14.getKey() + "§r: " + (String)var14.getValue()),
                    2.0F,
                    var6.getScaledHeight() - var12,
                    -1,
                    var2
                );
                var12 += var7.getHeight() + var10;
            }
        } else {
            float var19 = var7.getHeight() + 2 + var8 + var11;

            for (Entry var22 : this.f1812.entrySet()) {
                if (var2) {
                    var7.drawString(
                        get((String)var22.getValue()),
                        2.0F + var9 + var7.getStringWidth(var5 + (String)var22.getKey() + ":§r "),
                        var6.getScaledHeight() - var19 + var9,
                        -16777216
                    );
                }

                var7.drawString(
                    get((String)var22.getValue()),
                    2.0F + var7.getStringWidth(var5 + (String)var22.getKey() + ":§r "),
                    var6.getScaledHeight() - var19,
                    -1
                );
                var19 += var7.getHeight() + var10;
            }

            float var21 = (var7.getHeight() + 2) * this.f1812.size();
            float var23 = var7.getStringWidth(var5 + "Speed:");
            AbstractFontRenderer var15 = var7;
            if (var2) {
                float var16 = var15.getHeight() + 2 + var8 + var11;

                for (Entry var18 : this.f1812.entrySet()) {
                    var15.drawString(
                        get(var5 + (String)var18.getKey() + ": "),
                        2.0F + var9,
                        var6.getScaledHeight() - var16 + var9,
                        -16777216
                    );
                    var16 += var15.getHeight() + var10;
                }
            }

            GradientUtil.applyGradientVertical(
                2.0F,
                var6.getScaledHeight() - (var21 + var8 + var11),
                var23,
                var21,
                1.0F,
                (Color)par0.getFirst(),
                (Color)par0.getSecond(),
                () -> {
                    float var7x = var15.getHeight() + 2 + var8 + var11;

                    for (Entry var9x : this.f1812.entrySet()) {
                        var15.drawString(
                            get(var5 + (String)var9x.getKey() + ": "), 2.0F, var6.getScaledHeight() - var7x, -1
                        );
                        var7x += var15.getHeight() + var10;
                    }
                }
            );
        }
    }

    private double m1614() {
        double var1 = Math.hypot(mc.thePlayer.posX - mc.thePlayer.prevPosX, mc.thePlayer.posZ - mc.thePlayer.prevPosZ)
            * mc.timer.timerSpeed
            * 20.0;
        return Math.round(var1 * 100.0) / 100.0;
    }

    public static Pair<Color, Color> getClientColors() {
        return Theme.getThemeColors(theme.getMode());
    }

    public static String getCurrentTimeStamp() {
        return new SimpleDateFormat("h:mm a").format(new Date());
    }

    public static String get(String par0) {
        return hudCustomization.getSetting("Lowercase").isEnabled() ? par0.toLowerCase() : par0;
    }

    private void m1615(ScaledResolution par0) {
        if (hudCustomization.getSetting("Armor HUD").isEnabled()) {
            ArrayList var2 = new ArrayList();
            boolean var3 = mc.thePlayer.isEntityAlive() && mc.thePlayer.isInsideOfMaterial(Material.water);
            byte var4 = -94;

            for (int var6 = 3; var6 >= 0; var6--) {
                ItemStack var5;
                if ((var5 = mc.thePlayer.inventory.armorInventory[var6]) != null) {
                    var2.add(var5);
                }
            }

            Collections.reverse(var2);

            for (ItemStack var7 : var2) {
                ItemStack var9 = var7;
                RenderHelper.enableGUIStandardItemLighting();
                var4 += 15;
                GlStateManager.pushMatrix();
                GlStateManager.disableAlpha();
                GlStateManager.clear(256);
                mc.getRenderItem().zLevel = -150.0F;
                int var8 = mc.thePlayer.capabilities.isCreativeMode ? 15 : 0;
                mc.getRenderItem()
                    .renderItemAndEffectIntoGUI(
                        var9,
                        -var4 + par0.getScaledWidth() / 2 - 4,
                        (int)(
                            par0.getScaledHeight() - (var3 ? 65 : 55) + var8
                                - 16.0F * GuiChat.openingAnimation.getOutput().floatValue()
                        )
                    );
                mc.getRenderItem().zLevel = 0.0F;
                GlStateManager.disableBlend();
                GlStateManager.disableDepth();
                GlStateManager.disableLighting();
                GlStateManager.enableDepth();
                GlStateManager.enableAlpha();
                GlStateManager.popMatrix();
                var9.getEnchantmentTagList();
            }
        }
    }

    public static boolean isRainbowTheme() {
        return theme.is("Custom Theme") && color1.isRainbow();
    }

    public static boolean drawRadialGradients() {
        return hudCustomization.getSetting("Radial Gradients").isEnabled();
    }

    public static void addButtons(List<GuiButton> par0) {
        for (HUDMod.ModuleButton var4 : HUDMod.ModuleButton.values()) {
            if (var4.getSetting().isEnabled()) {
                par0.add(var4.getButton());
            }
        }
    }

    public static void updateButtonStatus() {
        for (HUDMod.ModuleButton var3 : HUDMod.ModuleButton.values()) {
            var3.getButton().enabled = Client.INSTANCE.getModuleCollection().getModule(var3.getModule()).isEnabled();
        }
    }

    public static void handleActionPerformed(GuiButton par0) {
        for (HUDMod.ModuleButton var4 : HUDMod.ModuleButton.values()) {
            if (var4.getButton() == par0) {
                Module var5 = Client.INSTANCE.getModuleCollection().getModule(var4.getModule());
                if (var5.isEnabled()) {
                    var5.toggle();
                }
                break;
            }
        }
    }

    public Color getColor(long par0) {
        float var3 = (float)(par0 % 3000L) / 3000.0F;
        return Color.getHSBColor(var3, 0.8F, 1.0F);
    }

    public enum ModuleButton {
        AURA(
            KillAura.class,
            HUDMod.f1808.getSetting("Disable KillAura"),
            new GuiButton(2461, 3, 4, 120, 20, "Disable KillAura")
        ),
        INVMANAGER(
            InvManager.class,
            HUDMod.f1808.getSetting("Disable InvManager"),
            new GuiButton(2462, 3, 26, 120, 20, "Disable InvManager")
        ),
        CHESTSTEALER(
            ChestStealer.class,
            HUDMod.f1808.getSetting("Disable ChestStealer"),
            new GuiButton(2463, 3, 48, 120, 20, "Disable ChestStealer")
        );

        private final Class<? extends Module> f2986;
        private final BooleanSetting f2987;
        private final GuiButton f2988;

        public Class<? extends Module> getModule() {
            return this.f2986;
        }

        public BooleanSetting getSetting() {
            return this.f2987;
        }

        public GuiButton getButton() {
            return this.f2988;
        }

        ModuleButton(Class<? extends Module> par2, BooleanSetting par3, GuiButton par4) {
            this.f2986 = par2;
            this.f2987 = par3;
            this.f2988 = par4;
        }
    }
}
