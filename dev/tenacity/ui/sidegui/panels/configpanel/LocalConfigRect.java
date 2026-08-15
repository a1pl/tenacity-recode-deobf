package dev.tenacity.ui.sidegui.panels.configpanel;

import dev.tenacity.ui.sidegui.utils.TooltipObject;
import dev.tenacity.ui.notifications.NotificationManager;
import dev.tenacity.ui.notifications.NotificationType;
import dev.tenacity.ui.sidegui.utils.IconButton;
import dev.tenacity.Client;
import dev.tenacity.utils.animations.Animation;
import dev.tenacity.utils.animations.Direction;
import dev.tenacity.utils.animations.impl.EaseOutQuadAnimation;
import dev.tenacity.utils.client.TenacityViaPlatform;
import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.utils.render.RoundedUtil;
import dev.tenacity.ui.sidegui.utils.ConfigCloudData;
import dev.tenacity.ui.sidegui.forms.impl.ManageForm;
import dev.tenacity.ui.sidegui.utils.CloudDataAPI;
import dev.tenacity.ui.sidegui.utils.VoteWidget;
import dev.tenacity.ui.Screen;
import com.google.gson.JsonObject;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import org.lwjglx.input.Keyboard;

public class LocalConfigRect implements Screen {
    private float f2061;
    private float f2062;
    private float f2063;
    private float f2064;
    private float f2065;
    private Color f2066;
    private boolean f2067;
    private int f2068;
    private boolean f2069 = true;
    private final VoteWidget f2070;
    private final List<IconButton> f2071 = new ArrayList<>();
    private final TooltipObject f2072 = new TooltipObject();
    private final ConfigCloudData f2073;
    private final Animation f2074 = new EaseOutQuadAnimation(250, 1.0);

    public LocalConfigRect(ConfigCloudData par0) {
        this.f2073 = par0;
        this.f2070 = new VoteWidget(par0);
        Client.INSTANCE.getSideGui().getTooltips().add(this.f2072);
        this.f2071.add(new IconButton("t", "Load this config"));
        this.f2071.add(new IconButton("u", "Save this config to your local files"));
        this.f2071.add(new IconButton("A", "Edit this config"));
    }

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
    }

    @Override
    public void drawScreen(int par0, int par1) {
        Color var3 = ColorUtil.applyOpacity(Color.WHITE, this.f2065);
        RoundedUtil.drawRound(this.f2061, this.f2062, this.f2063, this.f2064, 5.0F, ColorUtil.tripleColor(37, this.f2065));
        tenacityBoldFont26.drawString(this.f2073.getName(), this.f2061 + 3.0F, this.f2062 + 3.0F, var3);
        float var4 = this.f2067 ? 2.5F : 2.0F;
        tenacityFont16.drawString(
            this.f2073.getAuthor(), this.f2061 + 3.0F, this.f2062 + var4 + tenacityBoldFont32.getHeight(), this.f2066
        );
        tenacityFont16.drawString(
            C113.getLastEditedTime(this.f2073.getLastUpdated()),
            this.f2061 + 5.0F + tenacityFont16.getStringWidth(this.f2073.getAuthor()),
            this.f2062 + var4 + tenacityBoldFont32.getHeight(),
            ColorUtil.applyOpacity(var3, 0.5F)
        );
        boolean var5 = C165.isHovering(this.f2061, this.f2062, this.f2063, this.f2064, par0, par1);
        this.f2074.setDirection(var5 ? Direction.FORWARDS : Direction.BACKWARDS);
        this.f2074.setDuration(var5 ? 150 : 300);
        if (!this.f2067) {
            tenacityFont16.drawWrappedText(
                this.f2073.getDescription(),
                this.f2061 + 3.0F,
                this.f2062 + 6.0F + tenacityBoldFont32.getHeight() + tenacityFont16.getHeight(),
                ColorUtil.applyOpacity(var3.getRGB(), 0.5F + 0.5F * this.f2074.getOutput().floatValue()),
                this.f2063 - 12.0F,
                3.0F
            );
        }

        this.f2070.setAlpha(this.getAlpha());
        this.f2070.setX(this.f2061 + this.f2063 - (this.f2070.getWidth() + 4.0F));
        this.f2070.setY(this.f2062 + 4.0F);
        this.f2070.setAccentColor(this.getAccentColor());
        this.f2070.drawScreen(par0, par1);
        float var6 = this.f2067 ? 20.0F : 4.0F;
        float var7 = this.f2067 ? 3.0F : 4.0F;
        int var8 = 0;

        for (IconButton var10 : this.f2071) {
            var10.setX(this.f2061 + this.f2063 - (var10.getWidth() + var6 + var8));
            var10.setY(this.f2062 + this.f2064 - (var10.getHeight() + var7));
            var10.setAlpha(this.getAlpha());
            var10.setAccentColor(this.getAccentColor());
            var10.setIconFont(iconFont20);
            var10.setClickAction(() -> {
                switch (var10.getIcon()) {
                    case "t":
                        TenacityViaPlatform.runAsync(() -> {
                            JsonObject var1 = CloudDataAPI.getData(this.f2073.getShareCode());
                            if (var1 == null) {
                                NotificationManager.post(NotificationType.WARNING, "Error", "The online config was invalid!");
                            } else {
                                String var2 = var1.get("body").getAsString();
                                if (Client.INSTANCE.getConfigManager().loadConfig(var2, false)) {
                                    NotificationManager.post(NotificationType.SUCCESS, "Success", "Config loaded successfully!");
                                } else {
                                    NotificationManager.post(NotificationType.WARNING, "Error", "The online config did not load successfully!");
                                }
                            }
                        });
                        break;
                    case "u":
                        TenacityViaPlatform.runAsync(() -> {
                            JsonObject var1 = CloudDataAPI.getData(this.f2073.getShareCode());
                            if (var1 == null) {
                                NotificationManager.post(NotificationType.WARNING, "Error", "The online config was invalid!");
                            } else {
                                String var2 = this.f2073.getName();
                                String var3x = var1.get("body").getAsString();
                                if (Client.INSTANCE.getConfigManager().saveConfig(var2, var3x)) {
                                    NotificationManager.post(NotificationType.SUCCESS, "Success", "Config saved successfully!");
                                } else {
                                    NotificationManager.post(NotificationType.WARNING, "Error", "The config did not save successfully!");
                                }

                                Client.INSTANCE.getSideGui().getTooltips().clear();
                                Client.INSTANCE.getSideGui().getConfigPanel().setRefresh(true);
                            }
                        });
                        break;
                    case "A":
                        C290 var4x = Client.INSTANCE.getSideGui().displayForm("Edit Config");
                        ((ManageForm)var4x).setup(this.f2073, false);
                        var4x.setUploadAction((par0xx, par1x) -> TenacityViaPlatform.runAsync(() -> {
                            String var2 = Client.INSTANCE.getConfigManager().serialize();
                            if (CloudDataAPI.updateData(this.f2073.getShareCode(), par1x, var2, false)) {
                                NotificationManager.post(NotificationType.SUCCESS, "Success", "Config updated successfully!");
                            } else {
                                NotificationManager.post(NotificationType.DISABLE, "Error", "Error updating config!");
                            }

                            Client.INSTANCE.getCloudDataManager().refreshData();
                        }));
                }
            });
            if (var10.getIcon().equals("A")) {
                if (this.f2073.isOwnership()) {
                    var10.drawScreen(par0, par1);
                } else {
                    var10.setClickable(false);
                }
            } else {
                var10.drawScreen(par0, par1);
            }

            var8 = (int)(var8 + (var10.getWidth() + 7.0F));
        }

        String var13 = "§a";
        this.f2072
            .setTip(
                var13
                    + "Server IP§r: "
                    + this.f2073.getServer()
                    + "\n"
                    + var13
                    + "Client Version§r: "
                    + this.f2073.getVersion()
                    + "\n"
                    + var13
                    + "Share Code§r: "
                    + this.f2073.getShareCode()
                    + "\n"
            );
        this.f2072
            .setAdditionalInformation(this.f2067 ? var13 + "Description§r: " + this.f2073.getDescription() : null);
        boolean var14 = C165.isHovering(
            this.getX() + 3.0F,
            this.getY() + this.getHeight() - (tenacityFont14.getHeight() + 3),
            iconFont20.getStringWidth("m") + 2.0F + tenacityFont14.getStringWidth("Hover for more information"),
            tenacityFont14.getHeight() + 3,
            par0,
            par1
        );
        this.f2072.setHovering(var14);
        Animation var11 = this.f2072.getFadeInAnimation();
        float var12 = 0.65F * var11.getOutput().floatValue();
        iconFont16.drawString(
            "m",
            this.getX() + 3.0F,
            this.getY() + this.getHeight() - (iconFont16.getHeight() + 3),
            ColorUtil.applyOpacity(var3, 0.35F + var12)
        );
        tenacityFont14.drawString(
            "Hover for more information",
            this.getX() + 5.0F + iconFont16.getStringWidth("m"),
            this.getY() + this.getHeight() - (tenacityFont14.getHeight() + 3),
            ColorUtil.applyOpacity(var3, 0.35F + var12)
        );
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        if (this.f2069) {
            if (par2 == 0 && this.f2072.isHovering() && Keyboard.isKeyDown(42)) {
                C253.copy(this.f2073.getShareCode());
                NotificationManager.post(NotificationType.SUCCESS, "Success", "Config share-code copied to clipboard!");
                return;
            }

            this.f2070.mouseClicked(par0, par1, par2);
            this.f2071.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }

    public float getX() {
        return this.f2061;
    }

    public float getY() {
        return this.f2062;
    }

    public float getWidth() {
        return this.f2063;
    }

    public float getHeight() {
        return this.f2064;
    }

    public float getAlpha() {
        return this.f2065;
    }

    public Color getAccentColor() {
        return this.f2066;
    }

    public boolean isCompact() {
        return this.f2067;
    }

    public int getSearchScore() {
        return this.f2068;
    }

    public boolean isClickable() {
        return this.f2069;
    }

    public VoteWidget getVoteRect() {
        return this.f2070;
    }

    public List<IconButton> getIconButtons() {
        return this.f2071;
    }

    public TooltipObject getHoverInformation() {
        return this.f2072;
    }

    public ConfigCloudData getConfig() {
        return this.f2073;
    }

    public Animation getHoverAnimation() {
        return this.f2074;
    }

    public void setX(float par0) {
        this.f2061 = par0;
    }

    public void setY(float par0) {
        this.f2062 = par0;
    }

    public void setWidth(float par0) {
        this.f2063 = par0;
    }

    public void setHeight(float par0) {
        this.f2064 = par0;
    }

    public void setAlpha(float par0) {
        this.f2065 = par0;
    }

    public void setAccentColor(Color par0) {
        this.f2066 = par0;
    }

    public void setCompact(boolean par0) {
        this.f2067 = par0;
    }

    public void setSearchScore(int par0) {
        this.f2068 = par0;
    }

    public void setClickable(boolean par0) {
        this.f2069 = par0;
    }
}
