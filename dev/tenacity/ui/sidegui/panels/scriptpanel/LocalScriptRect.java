package dev.tenacity.ui.sidegui.panels.scriptpanel;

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
import dev.tenacity.ui.sidegui.utils.ScriptCloudData;
import dev.tenacity.ui.sidegui.forms.impl.ManageForm;
import dev.tenacity.ui.sidegui.utils.CloudDataAPI;
import dev.tenacity.ui.sidegui.utils.VoteWidget;
import dev.tenacity.ui.Screen;
import com.google.gson.JsonObject;
import java.awt.Color;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import org.lwjglx.input.Keyboard;

public class LocalScriptRect implements Screen {
    private float f831;
    private float f832;
    private float f833;
    private float f834;
    private float f835;
    private Color f836;
    private boolean f837;
    private int f838;
    private boolean f839 = true;
    private final VoteWidget f840;
    private final List<IconButton> f841 = new ArrayList<>();
    private final TooltipObject f842 = new TooltipObject();
    private final ScriptCloudData f843;
    private final Animation f844 = new EaseOutQuadAnimation(250, 1.0);

    public LocalScriptRect(ScriptCloudData par0) {
        this.f843 = par0;
        this.f840 = new VoteWidget(par0);
        Client.INSTANCE.getSideGui().getTooltips().add(this.f842);
        this.f841.add(new IconButton("E", "Download and add this script to local scripts"));
        this.f841.add(new IconButton("A", "Edit this script"));
    }

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
    }

    @Override
    public void drawScreen(int par0, int par1) {
        Color var3 = ColorUtil.applyOpacity(Color.WHITE, this.f835);
        RoundedUtil.drawRound(this.f831, this.f832, this.f833, this.f834, 5.0F, ColorUtil.tripleColor(37, this.f835));
        tenacityBoldFont26.drawString(this.f843.getName(), this.f831 + 3.0F, this.f832 + 3.0F, var3);
        float var4 = this.f837 ? 2.5F : 2.0F;
        tenacityFont16.drawString(
            this.f843.getAuthor(), this.f831 + 3.0F, this.f832 + var4 + tenacityBoldFont32.getHeight(), this.f836
        );
        tenacityFont16.drawString(
            C113.getLastEditedTime(this.f843.getLastUpdated()),
            this.f831 + 5.0F + tenacityFont16.getStringWidth(this.f843.getAuthor()),
            this.f832 + var4 + tenacityBoldFont32.getHeight(),
            ColorUtil.applyOpacity(var3, 0.5F)
        );
        boolean var5 = C165.isHovering(this.f831, this.f832, this.f833, this.f834, par0, par1);
        this.f844.setDirection(var5 ? Direction.FORWARDS : Direction.BACKWARDS);
        this.f844.setDuration(var5 ? 150 : 300);
        if (!this.f837) {
            tenacityFont16.drawWrappedText(
                this.f843.getDescription(),
                this.f831 + 3.0F,
                this.f832 + 6.0F + tenacityBoldFont32.getHeight() + tenacityFont16.getHeight(),
                ColorUtil.applyOpacity(var3.getRGB(), 0.5F + 0.5F * this.f844.getOutput().floatValue()),
                this.f833 - 12.0F,
                3.0F
            );
        }

        this.f840.setAlpha(this.getAlpha());
        this.f840.setX(this.f831 + this.f833 - (this.f840.getWidth() + 4.0F));
        this.f840.setY(this.f832 + 4.0F);
        this.f840.setAccentColor(this.getAccentColor());
        this.f840.drawScreen(par0, par1);
        float var6 = this.f837 ? 20.0F : 4.0F;
        float var7 = this.f837 ? 3.0F : 4.0F;
        int var8 = 0;

        for (IconButton var10 : this.f841) {
            var10.setX(this.f831 + this.f833 - (var10.getWidth() + var6 + var8));
            var10.setY(this.f832 + this.getHeight() - (var10.getHeight() + var7));
            var10.setAlpha(this.getAlpha());
            var10.setIconFont(iconFont20);
            var10.setAccentColor(this.getAccentColor());
            var10.setClickAction(
                () -> {
                    switch (var10.getIcon()) {
                        case "E":
                            JsonObject var4x = CloudDataAPI.getData(this.f843.getShareCode());
                            if (var4x == null) {
                                NotificationManager.post(NotificationType.WARNING, "Error", "The online script was invalid!");
                                return;
                            }

                            String var5x = this.f843.getName();
                            String var6x = var4x.get("body").getAsString();
                            File var7x = new File(
                                Minecraft.getMinecraft().mcDataDir + "/Tenacity/Scripts/" + var5x + ".js"
                            );
                            TenacityViaPlatform.runAsync(() -> this.downloadScriptToFile(var7x, var6x));
                            Client.INSTANCE.getSideGui().getTooltips().clear();
                            Client.INSTANCE.getSideGui().getScriptPanel().setRefresh(true);
                            break;
                        case "A":
                            C290 var8x = Client.INSTANCE.getSideGui().displayForm("Edit Script");
                            ((ManageForm)var8x).setup(this.f843, true);
                            var8x.setUploadAction(
                                (par0xx, par1x) -> TenacityViaPlatform.runAsync(
                                    () -> {
                                        C56 var3x = Client.INSTANCE
                                            .getScriptManager()
                                            .getScripts()
                                            .stream()
                                            .filter(par1xxx -> par1xxx.getFile().getName().equals(par0xx))
                                            .findFirst()
                                            .orElse(null);
                                        if (var3x == null) {
                                            NotificationManager.post(
                                                NotificationType.WARNING,
                                                "Error",
                                                "The script you are trying to upload does not exist!"
                                            );
                                        } else {
                                            String var4xx = C413.readFile(var3x.getFile());
                                            if (CloudDataAPI.updateData(this.f843.getShareCode(), par1x, var4xx, true)) {
                                                NotificationManager.post(NotificationType.SUCCESS, "Success", "Script updated successfully!");
                                            } else {
                                                NotificationManager.post(NotificationType.DISABLE, "Error", "Error updating script!");
                                            }

                                            Client.INSTANCE.getCloudDataManager().refreshData();
                                        }
                                    }
                                )
                            );
                    }
                }
            );
            if (var10.getIcon().equals("A")) {
                if (this.f843.isOwnership()) {
                    var10.drawScreen(par0, par1);
                } else {
                    var10.setClickable(false);
                }
            } else {
                var10.drawScreen(par0, par1);
            }

            var8 = (int)(var8 + (var10.getWidth() + 8.0F));
        }

        String var13 = "§a";
        this.f842.setTip(var13 + "Share Code§r: " + this.f843.getShareCode() + "\n");
        this.f842.setAdditionalInformation(this.f837 ? var13 + "Description§r: " + this.f843.getDescription() : null);
        boolean var14 = C165.isHovering(
            this.getX() + 3.0F,
            this.getY() + this.getHeight() - (tenacityFont14.getHeight() + 3),
            iconFont20.getStringWidth("m") + 2.0F + tenacityFont14.getStringWidth("Hover for more information"),
            tenacityFont14.getHeight() + 3,
            par0,
            par1
        );
        this.f842.setHovering(var14);
        Animation var11 = this.f842.getFadeInAnimation();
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
        if (this.f839) {
            if (par2 == 0 && this.f842.isHovering() && Keyboard.isKeyDown(42)) {
                C253.copy(this.f843.getShareCode());
                NotificationManager.post(NotificationType.SUCCESS, "Success", "Script share-code copied to clipboard!");
                return;
            }

            this.f840.mouseClicked(par0, par1, par2);
            this.f841.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }

    public void downloadScriptToFile(File par0, String par1) {
        try {
            Files.write(par0.toPath(), par1.getBytes(StandardCharsets.UTF_8));
            NotificationManager.post(NotificationType.SUCCESS, "Success", "Script downloaded to " + par0.getPath(), 7.0F);
        } catch (IOException var4) {
            var4.printStackTrace();
            NotificationManager.post(NotificationType.DISABLE, "Error", "Could not download script to " + par0.getAbsolutePath(), 7.0F);
        }
    }

    public float getX() {
        return this.f831;
    }

    public float getY() {
        return this.f832;
    }

    public float getWidth() {
        return this.f833;
    }

    public float getHeight() {
        return this.f834;
    }

    public float getAlpha() {
        return this.f835;
    }

    public Color getAccentColor() {
        return this.f836;
    }

    public boolean isCompact() {
        return this.f837;
    }

    public int getSearchScore() {
        return this.f838;
    }

    public boolean isClickable() {
        return this.f839;
    }

    public VoteWidget getVoteRect() {
        return this.f840;
    }

    public List<IconButton> getIconButtons() {
        return this.f841;
    }

    public TooltipObject getHoverInformation() {
        return this.f842;
    }

    public ScriptCloudData getScript() {
        return this.f843;
    }

    public Animation getHoverAnimation() {
        return this.f844;
    }

    public void setX(float par0) {
        this.f831 = par0;
    }

    public void setY(float par0) {
        this.f832 = par0;
    }

    public void setWidth(float par0) {
        this.f833 = par0;
    }

    public void setHeight(float par0) {
        this.f834 = par0;
    }

    public void setAlpha(float par0) {
        this.f835 = par0;
    }

    public void setAccentColor(Color par0) {
        this.f836 = par0;
    }

    public void setCompact(boolean par0) {
        this.f837 = par0;
    }

    public void setSearchScore(int par0) {
        this.f838 = par0;
    }

    public void setClickable(boolean par0) {
        this.f839 = par0;
    }
}
