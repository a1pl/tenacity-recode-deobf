package dev.tenacity;

import java.awt.Color;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.BasicFileAttributes;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class C309 implements C294 {
    private float f1867;
    private float f1868;
    private float f1869;
    private float f1870;
    private float f1871;
    private Color f1872;
    private boolean f1873 = true;
    private boolean f1874 = false;
    private BasicFileAttributes f1875 = null;
    private final C24 f1876 = new C24();
    private final List<C30> f1877 = new ArrayList<>();
    private final C56 f1878;
    private final C148 f1879 = new C326(250, 1.0);

    public C309(C56 par0) {
        this.f1878 = par0;
        C361.INSTANCE.getSideGui().addTooltip(this.f1876);
        this.f1877.add(new C30("C", "Upload this script"));
        this.f1877.add(new C30("q", "Delete this script"));

        try {
            this.f1875 = Files.readAttributes(par0.getFile().toPath(), BasicFileAttributes.class);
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
        Color var3 = C132.applyOpacity(Color.WHITE, this.f1871);
        C441.drawRound(this.f1867, this.f1868, this.f1869, this.f1870, 5.0F, C132.tripleColor(37, this.f1871));
        tenacityBoldFont26.drawString(this.f1878.getName(), this.f1867 + 3.0F, this.f1868 + 3.0F, var3);
        float var4 = this.f1874 ? 2.5F : 2.0F;
        tenacityFont16.drawString(
            this.f1878.getAuthor(), this.f1867 + 3.0F, this.f1868 + var4 + tenacityBoldFont32.getHeight(), this.f1872
        );
        if (this.f1875 != null) {
            tenacityFont16.drawString(
                C113.getLastEditedTime(String.valueOf(this.f1875.lastModifiedTime().toMillis() / 1000L)),
                this.f1867 + 5.0F + tenacityFont16.getStringWidth(this.f1878.getAuthor()),
                this.f1868 + var4 + tenacityBoldFont32.getHeight(),
                C132.applyOpacity(var3, 0.5F)
            );
        }

        boolean var5 = C165.isHovering(this.f1867, this.f1868, this.f1869, this.f1870, par0, par1);
        this.f1879.setDirection(var5 ? C155.FORWARDS : C155.BACKWARDS);
        this.f1879.setDuration(var5 ? 150 : 300);
        if (!this.f1874) {
            tenacityFont16.drawWrappedText(
                this.f1878.getDescription(),
                this.f1867 + 3.0F,
                this.f1868 + 6.0F + tenacityBoldFont32.getHeight() + tenacityFont16.getHeight(),
                C132.applyOpacity(var3.getRGB(), 0.5F + 0.5F * this.f1879.getOutput().floatValue()),
                this.f1869 - 12.0F,
                3.0F
            );
        }

        int var6 = 0;

        for (C30 var8 : this.f1877) {
            var8.setX(this.f1867 + this.f1869 - (var8.getWidth() + 4.0F + var6));
            var8.setY(this.f1868 + this.f1870 - (var8.getHeight() + 4.0F));
            var8.setAlpha(this.f1871);
            var8.setIconFont(iconFont20);
            if ("q".equals(var8.getIcon())) {
                var8.setAccentColor(new Color(209, 56, 56));
            } else {
                var8.setAccentColor(this.f1872);
            }

            var8.setClickAction(() -> {
                switch (var8.getIcon()) {
                    case "C":
                        C290 var4x = C361.INSTANCE.getSideGui().displayForm("Upload Script");
                        var4x.setUploadAction((par0xx, par1x) -> C93.runAsync(() -> {
                            boolean var3x = C361.INSTANCE.getScriptManager().processScriptData(this.f1878.getFile());
                            if (var3x) {
                                String var4xx = C413.readFile(this.f1878.getFile());
                                System.out.println(var4xx);
                                C301.postOnlineScript(par0xx, par1x, var4xx);
                                C361.INSTANCE.getCloudDataManager().refreshData();
                            }
                        }));
                        break;
                    case "q":
                        C253.deleteFile(this.f1878.getFile());
                        C361.INSTANCE.getSideGui().getTooltips().clear();
                        C361.INSTANCE.getSideGui().getScriptPanel().setRefresh(true);
                }
            });
            var8.drawScreen(par0, par1);
            var6 = (int)(var6 + (8.0F + var8.getWidth()));
        }

        if (this.f1875 != null) {
            String var10 = "§a";
            this.f1876
                .setTip(
                    var10
                        + "Last Modified§r: "
                        + this.getCurrentTimeStamp(new Date(this.f1875.lastModifiedTime().toMillis()))
                        + "\n"
                );
            this.f1876
                .setAdditionalInformation(this.f1874 ? var10 + "Description§r: " + this.f1878.getDescription() : null);
        }

        boolean var11 = C165.isHovering(
            this.getX() + 3.0F,
            this.getY() + this.getHeight() - (tenacityFont14.getHeight() + 3),
            iconFont20.getStringWidth("m") + 2.0F + tenacityFont14.getStringWidth("Hover for more information"),
            tenacityFont14.getHeight() + 3,
            par0,
            par1
        );
        this.f1876.setHovering(var11);
        C148 var12 = this.f1876.getFadeInAnimation();
        float var9 = 0.65F * var12.getOutput().floatValue();
        iconFont16.drawString(
            "m",
            this.getX() + 3.0F,
            this.getY() + this.getHeight() - (iconFont16.getHeight() + 3),
            C132.applyOpacity(var3, 0.35F + var9)
        );
        tenacityFont14.drawString(
            "Hover for more information",
            this.getX() + 5.0F + iconFont16.getStringWidth("m"),
            this.getY() + this.getHeight() - (tenacityFont14.getHeight() + 3),
            C132.applyOpacity(var3, 0.35F + var9)
        );
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        if (this.f1873) {
            this.f1877.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }

    public String getCurrentTimeStamp(Date par0) {
        SimpleDateFormat var2 = new SimpleDateFormat("MM/dd/yyyy");
        return var2.format(par0);
    }

    public float getX() {
        return this.f1867;
    }

    public float getY() {
        return this.f1868;
    }

    public float getWidth() {
        return this.f1869;
    }

    public float getHeight() {
        return this.f1870;
    }

    public float getAlpha() {
        return this.f1871;
    }

    public Color getAccentColor() {
        return this.f1872;
    }

    public boolean isClickable() {
        return this.f1873;
    }

    public boolean isCompact() {
        return this.f1874;
    }

    public BasicFileAttributes getBfa() {
        return this.f1875;
    }

    public C24 getHoverInformation() {
        return this.f1876;
    }

    public List<C30> getButtons() {
        return this.f1877;
    }

    public C56 getScript() {
        return this.f1878;
    }

    public C148 getHoverAnimation() {
        return this.f1879;
    }

    public void setX(float par0) {
        this.f1867 = par0;
    }

    public void setY(float par0) {
        this.f1868 = par0;
    }

    public void setWidth(float par0) {
        this.f1869 = par0;
    }

    public void setHeight(float par0) {
        this.f1870 = par0;
    }

    public void setAlpha(float par0) {
        this.f1871 = par0;
    }

    public void setAccentColor(Color par0) {
        this.f1872 = par0;
    }

    public void setClickable(boolean par0) {
        this.f1873 = par0;
    }

    public void setCompact(boolean par0) {
        this.f1874 = par0;
    }

    public void setBfa(BasicFileAttributes par0) {
        this.f1875 = par0;
    }
}
