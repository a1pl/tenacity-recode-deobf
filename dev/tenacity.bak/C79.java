package dev.tenacity;

import java.awt.Color;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.BasicFileAttributes;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class C79 implements C294 {
    private float f432;
    private float f433;
    private float f434;
    private float f435;
    private float f436;
    private Color f437;
    private boolean f438 = true;
    private BasicFileAttributes f439 = null;
    private final List<C30> f440 = new ArrayList<>();
    private final C474 f441;

    public C79(C474 par0) {
        this.f441 = par0;
        this.f440.add(new C30("t", "Load this config"));
        this.f440.add(new C30("u", "Update this config"));
        this.f440.add(new C30("C", "Upload this config"));
        this.f440.add(new C30("q", "Delete this config"));

        try {
            this.f439 = Files.readAttributes(par0.getFile().toPath(), BasicFileAttributes.class);
        } catch (IOException var3) {
            var3.printStackTrace();
        }
    }

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
    }

    @Override
    public void drawScreen(int par0, int par1) {
        Color var3 = C132.applyOpacity(Color.WHITE, this.f436);
        C441.drawRound(this.f432, this.f433, this.f434, this.f435, 5.0F, C132.tripleColor(37, this.f436));
        tenacityBoldFont26.drawString(this.f441.getName(), this.f432 + 3.0F, this.f433 + 3.0F, var3);
        if (this.f439 != null) {
            tenacityFont16.drawString(
                C113.getLastEditedTime(String.valueOf(this.f439.lastModifiedTime().toMillis() / 1000L)),
                this.f432 + 4.0F,
                this.f433 + 2.5F + tenacityBoldFont32.getHeight(),
                C132.applyOpacity(var3, 0.5F)
            );
        }

        int var4 = 0;

        for (C30 var6 : this.f440) {
            var6.setX(this.f432 + this.f434 - (var6.getWidth() + 4.0F + var4));
            var6.setY(this.f433 + this.f435 - (var6.getHeight() + 4.0F));
            var6.setAlpha(this.f436);
            var6.setIconFont(iconFont20);
            if ("q".equals(var6.getIcon())) {
                var6.setAccentColor(new Color(209, 56, 56));
            } else {
                var6.setAccentColor(this.f437);
            }

            var6.setClickAction(() -> {
                switch (var6.getIcon()) {
                    case "q":
                        C253.deleteFile(this.f441.getFile());
                        C361.INSTANCE.getSideGui().getTooltips().clear();
                        C361.INSTANCE.getSideGui().getConfigPanel().setRefresh(true);
                        break;
                    case "t":
                        C93.runAsync(() -> {
                            String var1 = C413.readFile(this.f441.getFile());
                            if (C361.INSTANCE.getConfigManager().loadConfig(var1, false)) {
                                C435.post(C134.SUCCESS, "Success", "Config loaded successfully!");
                            } else {
                                C435.post(C134.WARNING, "Error", "The online config did not load successfully!");
                            }
                        });
                        break;
                    case "u":
                        C93.runAsync(() -> {
                            String var1 = C361.INSTANCE.getConfigManager().serialize();
                            if (C361.INSTANCE.getConfigManager().saveConfig(this.f441.getName(), var1)) {
                                C435.post(C134.SUCCESS, "Success", "Config update successfully!");
                            } else {
                                C435.post(C134.WARNING, "Error", "The config did not update successfully!");
                            }

                            C361.INSTANCE.getSideGui().getTooltips().clear();
                            C361.INSTANCE.getSideGui().getConfigPanel().setRefresh(true);
                        });
                        break;
                    case "C":
                        C290 var4x = C361.INSTANCE.getSideGui().displayForm("Upload Config");
                        var4x.setTriUploadAction((par0xx, par1x, par2) -> C93.runAsync(() -> {
                            String var4xx = C413.readFile(this.f441.getFile());
                            C301.postOnlineConfig(par0xx, par1x, par2, var4xx);
                            C361.INSTANCE.getCloudDataManager().refreshData();
                        }));
                }
            });
            var6.drawScreen(par0, par1);
            var4 = (int)(var4 + (8.0F + var6.getWidth()));
        }
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        if (this.f438) {
            this.f440.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }

    public String getCurrentTimeStamp(Date par0) {
        SimpleDateFormat var2 = new SimpleDateFormat("MM/dd/yyyy");
        return var2.format(par0);
    }

    public void setX(float par0) {
        this.f432 = par0;
    }

    public void setY(float par0) {
        this.f433 = par0;
    }

    public void setWidth(float par0) {
        this.f434 = par0;
    }

    public void setHeight(float par0) {
        this.f435 = par0;
    }

    public void setAlpha(float par0) {
        this.f436 = par0;
    }

    public void setAccentColor(Color par0) {
        this.f437 = par0;
    }

    public void setClickable(boolean par0) {
        this.f438 = par0;
    }

    public void setBfa(BasicFileAttributes par0) {
        this.f439 = par0;
    }

    public float getX() {
        return this.f432;
    }

    public float getY() {
        return this.f433;
    }

    public float getWidth() {
        return this.f434;
    }

    public float getHeight() {
        return this.f435;
    }

    public float getAlpha() {
        return this.f436;
    }

    public Color getAccentColor() {
        return this.f437;
    }

    public boolean isClickable() {
        return this.f438;
    }

    public List<C30> getButtons() {
        return this.f440;
    }

    public C474 getConfig() {
        return this.f441;
    }

    public BasicFileAttributes getBfa() {
        return this.f439;
    }
}
