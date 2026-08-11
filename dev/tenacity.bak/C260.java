package dev.tenacity;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class C260 extends C224 {
    private final C46 f1568 = new C46("Sort by", "Relevance", "Alphabetical", "Top all time", "Recently updated");
    private final C161 f1569 = new C161("Cloud", "Local");
    private final C86 f1570 = new C86("Only show scripts made by you");
    private final C86 f1571 = new C86("Compact Mode");
    private final List<C141> f1572 = new ArrayList<>();
    private final List<C309> f1573 = new ArrayList<>();
    private final C434 f1574 = new C434();
    private final C434 f1575 = new C434();
    private final List<C307> f1576;
    private boolean f1577;
    private boolean f1578 = true;
    private String f1579 = "Relevance";
    private final C313 f1580 = new C313();

    public C260() {
        this.f1576 = new ArrayList<>();
        this.f1576.add(new C307("Open documentation"));
        this.f1576.add(new C307("Open folder"));
        C93.runAsync(() -> {
            this.refresh();
            this.f1578 = false;
        });
    }

    @Override
    public void initGui() {
        this.f1579 = this.f1568.getSelection();
        this.sortScripts();
        this.f1574.setRawScroll(0.0F);
        this.f1575.setRawScroll(0.0F);
    }

    @Override
    public void keyTyped(char par0, int par1) {
    }

    @Override
    public void drawScreen(int par0, int par1) {
        boolean var3 = this.f1569.getCurrentButton().equals("Cloud");
        if (var3 && this.f1580.hasTimeElapsed(30000L)) {
            C93.runAsync(() -> C361.INSTANCE.getCloudDataManager().refreshVotes());
            this.f1580.reset();
        }

        C361.INSTANCE.getCloudDataManager().applyVotes();
        tenacityBoldFont40.drawString("Scripts", this.getX() + 8.0F, this.getY() + 8.0F, this.getTextColor());
        this.f1569.setAlpha(this.getAlpha());
        this.f1569.setRectWidth(50.0F);
        this.f1569.setRectHeight(18.0F);
        this.f1569.setBackgroundColor(C132.tripleColor(55));
        this.f1569.setY(this.getY() + 72.0F - this.f1569.getRectHeight());
        this.f1569.setX(this.getX() + this.getWidth() / 2.0F - this.f1569.getTotalWidth() / 2.0F);
        this.f1569.drawScreen(par0, par1);
        float var4 = 8.0F;
        float var5 = this.f1569.getY() + this.f1569.getRectHeight() + var4;
        float var6 = this.getX() + var4;
        float var7 = this.getWidth() - var4 * 2.0F;
        float var8 = this.getHeight() - (var5 - this.getY() + 1.0F + var4);
        int var9 = 0;

        for (C307 var11 : this.f1576) {
            var11.setX(this.getX() + 10.0F + var9);
            var11.setWidth(var9 == 0 ? 90.0F : 70.0F);
            var11.setHeight(15.0F);
            var11.setY(this.f1569.getY() + this.f1569.getRectHeight() / 2.0F - var11.getHeight() / 2.0F);
            var11.setAlpha(this.getAlpha());
            var11.setClickAction(() -> {
                switch (var11.getName()) {
                    case "Open documentation":
                        C253.openLink("https://scripting.tenacity.dev");
                        break;
                    case "Open folder":
                        C253.openFolder(C361.INSTANCE.getScriptManager().getScriptDirectory());
                }
            });
            var11.drawScreen(par0, par1);
            var9 = (int)(var9 + (var11.getWidth() + var4));
        }

        boolean var20 = C165.isHovering(this.getX() + var4, var5, var7, var8, par0, par1);
        if (var20) {
            if (this.f1569.getCurrentButton().equals("Cloud")) {
                this.f1574.onScroll(35);
            } else {
                this.f1575.onScroll(35);
            }
        }

        if (var3) {
            this.f1570.setX(this.getX() + this.getWidth() - (this.f1570.getWH() + 12.0F));
            this.f1570.setY(var5 - (this.f1570.getWH() + var4));
            this.f1570.setAlpha(this.getAlpha());
            this.f1570.drawScreen(par0, par1);
        }

        this.f1571.setX(this.getX() + 69.0F);
        this.f1571.setY(this.getY() + 33.0F);
        this.f1571.setAlpha(this.getAlpha());
        this.f1571.drawScreen(par0, par1);
        C441.drawRound(var6, var5, var7, var8, 5.0F, C132.tripleColor(27, this.getAlpha()));
        if (!this.f1578) {
            if (this.f1577) {
                this.refresh();
            } else if (!C361.INSTANCE.getCloudDataManager().isRefreshing()) {
                if (var3) {
                    if (!this.f1579.equals(this.f1568.getSelection())) {
                        C93.runAsync(() -> C361.INSTANCE.getCloudDataManager().refreshData());
                        this.f1579 = this.f1568.getSelection();
                    }

                    boolean var21 = this.f1570.isEnabled();
                    float var12 = (var7 - 36.0F) / 3.0F;
                    float var13 = this.f1571.isEnabled() ? 38.0F : 90.0F;
                    C417.initStencilToWrite();
                    C441.drawRound(this.getX() + var4, var5, var7, var8, 5.0F, C132.tripleColor(27, this.getAlpha()));
                    C417.readStencilBuffer(1);
                    int var14 = 0;
                    int var15 = 0;
                    int var16 = 0;

                    for (C141 var18 : this.f1572) {
                        if (var21) {
                            String var19 = var18.getScript().getAuthor();
                            if (!C361.INSTANCE.getIntentAccount().username.equals(var19)) {
                                continue;
                            }
                        }

                        var18.setAlpha(this.getAlpha());
                        var18.setAccentColor(this.getAccentColor());
                        if (var14 > 2) {
                            var15 = 0;
                            var16 = (int)(var16 + (var13 + 12.0F));
                            var14 = 0;
                        }

                        var18.setX(var6 + 6.0F + var15);
                        var18.setY(var5 + 6.0F + var16 + this.f1574.getScroll());
                        var18.setWidth(var12);
                        var18.setHeight(var13);
                        var18.setCompact(this.f1571.isEnabled());
                        if (var18.getY() + var18.getHeight() > var5 && var18.getY() < var5 + var8) {
                            var18.setClickable(true);
                            var18.drawScreen(par0, par1);
                        } else {
                            var18.setClickable(false);
                        }

                        var15 = (int)(var15 + (var18.getWidth() + 12.0F));
                        var14++;
                    }

                    this.f1574.setMaxScroll(var16);
                    C417.uninitStencilBuffer();
                    this.f1568.setWidth(120.0F);
                    this.f1568.setHeight(15.0F);
                    this.f1568.setY(this.getY() + 5.0F);
                    this.f1568.setX(this.getX() + this.getWidth() - (this.f1568.getWidth() + 8.0F));
                    this.f1568.setAccentColor(C298.getClientColors().getFirst());
                    this.f1568.setAlpha(this.getAlpha());
                    this.f1568.drawScreen(par0, par1);
                } else {
                    float var22 = (var7 - 36.0F) / 3.0F;
                    float var23 = this.f1571.isEnabled() ? 38.0F : 90.0F;
                    C417.initStencilToWrite();
                    C441.drawRound(this.getX() + var4, var5, var7, var8, 5.0F, C132.tripleColor(27, this.getAlpha()));
                    C417.readStencilBuffer(1);
                    int var24 = 0;
                    int var25 = 0;
                    int var26 = 0;

                    for (C309 var28 : this.f1573) {
                        var28.setAlpha(this.getAlpha());
                        var28.setAccentColor(this.getAccentColor());
                        if (var24 > 2) {
                            var25 = 0;
                            var26 = (int)(var26 + (var23 + 12.0F));
                            var24 = 0;
                        }

                        var28.setX(var6 + 6.0F + var25);
                        var28.setY(var5 + 6.0F + var26 + this.f1575.getScroll());
                        var28.setWidth(var22);
                        var28.setHeight(var23);
                        var28.setCompact(this.f1571.isEnabled());
                        if (var28.getY() + var28.getHeight() > var5 && var28.getY() < var5 + var8) {
                            var28.setClickable(true);
                            var28.drawScreen(par0, par1);
                        } else {
                            var28.setClickable(false);
                        }

                        var25 = (int)(var25 + (var28.getWidth() + 12.0F));
                        var24++;
                    }

                    this.f1575.setMaxScroll(var26);
                    C417.uninitStencilBuffer();
                }
            }
        }
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        this.f1569.mouseClicked(par0, par1, par2);
        boolean var4 = this.f1569.getCurrentButton().equals("Cloud");
        if (var4) {
            this.f1568.mouseClicked(par0, par1, par2);
            if (this.f1568.isClosed()) {
                this.f1570.mouseClicked(par0, par1, par2);
            }

            this.f1572.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
        } else {
            this.f1573.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
        }

        this.f1571.mouseClicked(par0, par1, par2);
        this.f1576.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }

    public void refresh() {
        synchronized (this.f1572) {
            this.f1572.clear();

            for (C119 var3 : C361.INSTANCE.getCloudDataManager().getCloudScripts()) {
                this.f1572.add(new C141(var3));
            }
        }

        C361.INSTANCE.getScriptManager().reloadScripts();
        this.f1573.clear();

        for (C56 var7 : C361.INSTANCE.getScriptManager().getScripts()) {
            this.f1573.add(new C309(var7));
        }

        this.initGui();
        this.f1577 = false;
    }

    public void sortScripts() {
        synchronized (this.f1572) {
            switch (this.f1568.getSelection()) {
                case "Relevance":
                    this.f1572.sort(this.relevanceSorting());
                    break;
                case "Alphabetical":
                    this.f1572.sort(this.alphabeticalSorting());
                    break;
                case "Top all time":
                    this.f1572.sort(this.allTimeSorting().reversed());
                    break;
                case "Recently updated":
                    this.f1572.sort(this.recentlyUpdatedSorting());
            }
        }
    }

    public Comparator<C141> recentlyUpdatedSorting() {
        return Comparator.comparingInt(par0 -> par0.getScript().minutesSinceLastUpdate());
    }

    public Comparator<C141> allTimeSorting() {
        return Comparator.comparingInt(par0 -> par0.getScript().getVotes().getTotalVotes());
    }

    public Comparator<C141> alphabeticalSorting() {
        return Comparator.comparing(par0 -> par0.getScript().getName().toLowerCase());
    }

    public Comparator<C141> relevanceSorting() {
        return Comparator.<C141>comparingInt(par0 -> {
            C119 var1 = par0.getScript();
            byte var2 = 20;
            byte var3 = 80;
            int var6 = var1.daysSinceLastUpdate();
            int var4 = Math.max(0, 225 - var6 * var6);
            C409 var7 = var1.getVotes();
            int var5;
            if (var7 != null) {
                int var8 = var7.getUpvotes() + var7.getDownvotes();
                var5 = var7.getUpvotes() / Math.max(1, var8) * 100;
                if (var8 < 15) {
                    var5 = (int)(var5 * 0.75);
                }
            } else {
                var5 = 0;
            }

            int var10 = var2 + var3;
            int var9 = var4 * var2 + var5 * var3;
            return var9 / var10;
        }).reversed();
    }

    public List<C141> getCloudScriptRects() {
        return this.f1572;
    }

    public void setRefresh(boolean par0) {
        this.f1577 = par0;
    }
}
