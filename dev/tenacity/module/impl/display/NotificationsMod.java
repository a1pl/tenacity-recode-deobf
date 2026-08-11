package dev.tenacity.module.impl.display;


import dev.tenacity.ui.notifications.NotificationManager;
import dev.tenacity.module.Category;
import dev.tenacity.ui.notifications.Notification;
import dev.tenacity.utils.animations.Animation;
import dev.tenacity.utils.animations.Direction;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.ScaledResolution;

public class NotificationsMod extends Module {
    private final NumberSetting f2401 = new NumberSetting("Time on Screen", 2.0, 10.0, 1.0, 0.5);
    public static final ModeSetting mode = new ModeSetting("Mode", "Default", "Default", "SuicideX", "Exhibition");
    public static final BooleanSetting onlyTitle = new BooleanSetting("Only Title", false);
    public static final BooleanSetting toggleNotifications = new BooleanSetting("Show Toggle", true);

    public NotificationsMod() {
        super("Notifications", Category.RENDER, "Allows you to customize the client notifications");
        onlyTitle.addParent(mode, par0 -> par0.is("Default"));
        this.addSettings(this.f2401, mode, onlyTitle, toggleNotifications);
        if (!this.enabled) {
            this.toggleSilent();
        }
    }

    public void render() {
        float var1 = 0.0F;
        byte var2 = 0;
        byte var4 = 0;
        ScaledResolution var5 = new ScaledResolution(mc);
        NotificationManager.setToggleTime(this.f2401.getValue().floatValue());

        for (Notification var7 : NotificationManager.getNotifications()) {
            Animation var8 = var7.getAnimation();
            var8.setDirection(var7.getTimerUtil().hasTimeElapsed((long)var7.getTime()) ? Direction.BACKWARDS : Direction.FORWARDS);
            if (var8.finished(Direction.BACKWARDS)) {
                NotificationManager.getNotifications().remove(var7);
            } else {
                switch (mode.getMode()) {
                    case "Default":
                        var8.setDuration(250);
                        var4 = 8;
                        int var15;
                        if (onlyTitle.isEnabled()) {
                            var2 = 19;
                            var15 = (int)tenacityBoldFont22.getStringWidth(var7.getTitle()) + 35;
                        } else {
                            var2 = 28;
                            var15 = (int)Math.max(
                                    tenacityBoldFont22.getStringWidth(var7.getTitle()),
                                    tenacityFont18.getStringWidth(var7.getDescription())
                                )
                                + 35;
                        }

                        float var17 = var5.getScaledWidth() - (var15 + 5) * var8.getOutput().floatValue();
                        float var19 = var5.getScaledHeight()
                            - (
                                var1
                                    + 18.0F
                                    + HUDMod.offsetValue
                                    + var2
                                    + 15.0F * GuiChat.openingAnimation.getOutput().floatValue()
                            );
                        var7.drawDefault(
                            var17, var19, var15, var2, var8.getOutput().floatValue(), onlyTitle.isEnabled()
                        );
                        break;
                    case "SuicideX":
                        var8.setDuration(200);
                        var4 = 3;
                        var2 = 16;
                        String var13 = var7.getTitle()
                            + (!var7.getTitle().endsWith(".") && !var7.getTitle().endsWith("/") ? ". " : " ")
                            + var7.getDescription();
                        int var14 = (int)tenacityBoldFont22.getStringWidth(var13) + 5;
                        float var16 = var5.getScaledWidth() - (var14 + 5);
                        float var18 = var5.getScaledHeight()
                            - (
                                var1
                                    + 18.0F
                                    + HUDMod.offsetValue
                                    + var2
                                    + 15.0F * GuiChat.openingAnimation.getOutput().floatValue()
                            );
                        var7.drawSuicideX(var16, var18, var14, var2, var8.getOutput().floatValue());
                        break;
                    case "Exhibition":
                        var8.setDuration(125);
                        var4 = 3;
                        var2 = 25;
                        int var3 = (int)Math.max(
                                tahomaFont.size(18).getStringWidth(var7.getTitle()),
                                tahomaFont.size(14).getStringWidth(var7.getDescription())
                            )
                            + 30;
                        float var9 = var5.getScaledWidth()
                            - (var5.getScaledWidth() / 2.0F + var3 / 2.0F) * var8.getOutput().floatValue();
                        float var10 = var5.getScaledHeight() / 2.0F - var2 / 2.0F + 40.0F + var1;
                        var7.drawExhi(var9, var10, var3, var2);
                }

                var1 += (var2 + var4) * var8.getOutput().floatValue();
            }
        }
    }

    public void renderEffects(boolean par0) {
        float var2 = 0.0F;
        byte var3 = 0;
        byte var5 = 0;
        ScaledResolution var6 = new ScaledResolution(mc);

        for (Notification var8 : NotificationManager.getNotifications()) {
            Animation var9 = var8.getAnimation();
            var9.setDirection(var8.getTimerUtil().hasTimeElapsed((long)var8.getTime()) ? Direction.BACKWARDS : Direction.FORWARDS);
            if (var9.finished(Direction.BACKWARDS)) {
                NotificationManager.getNotifications().remove(var8);
            } else {
                switch (mode.getMode()) {
                    case "Default":
                        var5 = 8;
                        int var16;
                        if (onlyTitle.isEnabled()) {
                            var3 = 19;
                            var16 = (int)tenacityBoldFont22.getStringWidth(var8.getTitle()) + 35;
                        } else {
                            var3 = 28;
                            var16 = (int)Math.max(
                                    tenacityBoldFont22.getStringWidth(var8.getTitle()),
                                    tenacityFont18.getStringWidth(var8.getDescription())
                                )
                                + 35;
                        }

                        float var18 = var6.getScaledWidth() - (var16 + 5) * var9.getOutput().floatValue();
                        float var20 = var6.getScaledHeight()
                            - (
                                var2
                                    + 18.0F
                                    + HUDMod.offsetValue
                                    + var3
                                    + 15.0F * GuiChat.openingAnimation.getOutput().floatValue()
                            );
                        var8.blurDefault(var18, var20, var16, var3, var9.getOutput().floatValue(), par0);
                        break;
                    case "SuicideX":
                        var5 = 3;
                        var3 = 16;
                        String var14 = var8.getTitle()
                            + (!var8.getTitle().endsWith(".") && !var8.getTitle().endsWith("/") ? ". " : " ")
                            + var8.getDescription();
                        int var15 = (int)tenacityBoldFont22.getStringWidth(var14) + 5;
                        float var17 = var6.getScaledWidth() - (var15 + 5);
                        float var19 = var6.getScaledHeight()
                            - (
                                var2
                                    + 18.0F
                                    + HUDMod.offsetValue
                                    + var3
                                    + 15.0F * GuiChat.openingAnimation.getOutput().floatValue()
                            );
                        var8.blurSuicideX(var17, var19, var15, var3, var9.getOutput().floatValue());
                        break;
                    case "Exhibition":
                        var5 = 3;
                        var3 = 25;
                        int var4 = (int)Math.max(
                                tahomaFont.size(18).getStringWidth(var8.getTitle()),
                                tahomaFont.size(14).getStringWidth(var8.getDescription())
                            )
                            + 30;
                        float var10 = var6.getScaledWidth()
                            - (var6.getScaledWidth() / 2.0F + var4 / 2.0F) * var9.getOutput().floatValue();
                        float var11 = var6.getScaledHeight() / 2.0F - var3 / 2.0F + 40.0F + var2;
                        var8.blurExhi(var10, var11, var4, var3);
                }

                var2 += (var3 + var5) * var9.getOutput().floatValue();
            }
        }
    }
}
