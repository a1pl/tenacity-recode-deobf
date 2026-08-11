package dev.tenacity;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class C362 extends C224 {
    private final C46 f2268 = new C46("Sort by", "Relevance", "Alphabetical", "Top all time", "Recently updated");
    private final C161 f2269 = new C161("Cloud", "Local");
    private List<C86> f2270;
    private C86 f2271 = new C86("Compact Mode");
    private List<C307> f2272;
    private final List<C332> f2273 = new ArrayList<>();
    private final List<C79> f2274 = new ArrayList<>();
    private final C434 f2275 = new C434();
    private final C434 f2276 = new C434();
    private String f2277 = "Relevance";
    private boolean f2278 = false;
    private final C313 f2279 = new C313();

    public C362() {
        this.f2270 = new ArrayList<>();
        this.f2270.add(new C86("Load visuals"));
        this.f2270.add(new C86("Only show configs from current version"));
        this.f2270.add(new C86("Only show configs made by you"));
        this.f2272 = new ArrayList<>();
        this.f2272.add(new C307("Upload config"));
        this.f2272.add(new C307("Save current config"));
        this.refresh();
    }

    @Override
    public void initGui() {
        this.f2277 = this.f2268.getSelection();
        this.sortConfigs();
        this.f2275.setRawScroll(0.0F);
        this.f2276.setRawScroll(0.0F);
    }

    @Override
    public void keyTyped(char par0, int par1) {
    }

    @Override
    public void drawScreen(int par0, int par1) {
        if (this.f2279.hasTimeElapsed(30000L)) {
            C93.runAsync(() -> C361.INSTANCE.getCloudDataManager().refreshVotes());
            this.f2279.reset();
        }

        C361.INSTANCE.getCloudDataManager().applyVotes();
        tenacityBoldFont40.drawString("Configs", this.getX() + 8.0F, this.getY() + 8.0F, this.getTextColor());
        boolean var3 = this.f2270.get(1).isEnabled();
        boolean var4 = this.f2270.get(2).isEnabled();
        this.f2269.setAlpha(this.getAlpha());
        this.f2269.setRectWidth(50.0F);
        this.f2269.setRectHeight(18.0F);
        this.f2269.setBackgroundColor(C132.tripleColor(55));
        this.f2269.setY(this.getY() + 72.0F - this.f2269.getRectHeight());
        this.f2269.setX(this.getX() + this.getWidth() / 2.0F - this.f2269.getTotalWidth() / 2.0F);
        this.f2269.drawScreen(par0, par1);
        float var5 = 8.0F;
        int var6 = 0;

        for (C307 var8 : this.f2272) {
            var8.setX(this.getX() + 10.0F + var6);
            var8.setWidth(85.0F);
            var8.setHeight(15.0F);
            var8.setY(this.f2269.getY() + this.f2269.getRectHeight() / 2.0F - var8.getHeight() / 2.0F);
            var8.setAlpha(this.getAlpha());
            var8.setClickAction(() -> {
                switch (var8.getName()) {
                    case "Upload config":
                        C290 var4x = C361.INSTANCE.getSideGui().displayForm("Upload Config");
                        var4x.setTriUploadAction((par0xx, par1x, par2) -> C93.runAsync(() -> {
                            String var3x = C361.INSTANCE.getConfigManager().serialize();
                            C301.postOnlineConfig(par0xx, par1x, par2, var3x);
                            C361.INSTANCE.getCloudDataManager().refreshData();
                        }));
                        break;
                    case "Save current config":
                        C290 var5x = C361.INSTANCE.getSideGui().displayForm("Save Config");
                        var5x.setUploadAction((par0xx, par1x) -> C93.runAsync(() -> {
                            C361.INSTANCE.getConfigManager().saveConfig(par0xx);
                            this.setRefresh(true);
                        }));
                }
            });
            var8.drawScreen(par0, par1);
            var6 = (int)(var6 + (var8.getWidth() + var5));
        }

        float var28 = this.f2269.getY() + this.f2269.getRectHeight() + var5;
        float var29 = this.getX() + 8.0F;
        float var9 = this.getWidth() - var5 * 2.0F;
        float var10 = this.getHeight() - (var28 - this.getY() + 1.0F + var5);
        C441.drawRound(this.getX() + var5, var28, var9, var10, 5.0F, C132.tripleColor(27, this.getAlpha()));
        boolean var11 = C165.isHovering(this.getX() + var5, var28, var9, var10, par0, par1);
        if (var11) {
            if (this.f2269.getCurrentButton().equals("Cloud")) {
                this.f2275.onScroll(35);
            } else {
                this.f2276.onScroll(35);
            }
        }

        if (this.f2278) {
            this.refresh();
        } else {
            switch (this.f2269.getCurrentButton()) {
                case "Cloud":
                    int var14 = 0;

                    for (C86 var16 : this.f2270) {
                        var16.setX(this.getX() + this.getWidth() - (var16.getWH() + 12.0F));
                        var16.setY(this.getY() + 35.0F + var14);
                        var16.setAlpha(this.getAlpha());
                        var16.drawScreen(par0, par1);
                        var14 = (int)(var14 + (var16.getWH() + 4.0F));
                    }

                    this.f2271.setX(this.getX() + 69.0F);
                    this.f2271.setY(this.getY() + 33.0F);
                    this.f2271.setAlpha(this.getAlpha());
                    this.f2271.drawScreen(par0, par1);
                    if (!this.f2277.equals(this.f2268.getSelection())) {
                        C93.runAsync(() -> C361.INSTANCE.getCloudDataManager().refreshData());
                        this.f2277 = this.f2268.getSelection();
                    }

                    if (C361.INSTANCE.getCloudDataManager().isRefreshing()) {
                        return;
                    }

                    float var30 = (var9 - 36.0F) / 3.0F;
                    float var31 = this.f2271.isEnabled() ? 38.0F : 90.0F;
                    C417.initStencilToWrite();
                    C441.drawRound(this.getX() + var5, var28, var9, var10, 5.0F, C132.tripleColor(27, this.getAlpha()));
                    C417.readStencilBuffer(1);
                    int var17 = 0;
                    int var18 = 0;
                    int var19 = 0;

                    for (C332 var33 : this.f2273) {
                        if (var4) {
                            String var34 = var33.getConfig().getAuthor();
                            if (!C361.INSTANCE.getIntentAccount().username.equals(var34)) {
                                continue;
                            }
                        }

                        if (!var3 || var33.getConfig().getVersion().equals("5.12.6")) {
                            var33.setAlpha(this.getAlpha());
                            var33.setAccentColor(this.getAccentColor());
                            if (var17 > 2) {
                                var18 = 0;
                                var19 = (int)(var19 + (var31 + 12.0F));
                                var17 = 0;
                            }

                            var33.setX(var29 + 6.0F + var18);
                            var33.setY(var28 + 6.0F + var19 + this.f2275.getScroll());
                            var33.setWidth(var30);
                            var33.setHeight(var31);
                            var33.setCompact(this.f2271.isEnabled());
                            if (var33.getY() + var33.getHeight() > var28 && var33.getY() < var28 + var10) {
                                var33.setClickable(true);
                                var33.drawScreen(par0, par1);
                            } else {
                                var33.setClickable(false);
                            }

                            var18 = (int)(var18 + (var33.getWidth() + 12.0F));
                            var17++;
                        }
                    }

                    this.f2275.setMaxScroll(var19);
                    C417.uninitStencilBuffer();
                    this.f2268.setWidth(120.0F);
                    this.f2268.setHeight(15.0F);
                    this.f2268.setY(this.getY() + 5.0F);
                    this.f2268.setX(this.getX() + this.getWidth() - (this.f2268.getWidth() + 8.0F));
                    this.f2268.setAccentColor(C298.getClientColors().getFirst());
                    this.f2268.setAlpha(this.getAlpha());
                    this.f2268.drawScreen(par0, par1);
                    break;
                case "Local":
                    C86 var20 = this.f2270.get(0);
                    var20.setX(this.getX() + this.getWidth() - (var20.getWH() + 8.0F));
                    var20.setY(this.f2269.getY() + this.f2269.getRectHeight() / 2.0F - var20.getWH() / 2.0F);
                    var20.setAlpha(this.getAlpha());
                    var20.drawScreen(par0, par1);
                    if (C361.INSTANCE.getCloudDataManager().isRefreshing()) {
                        return;
                    }

                    float var21 = (var9 - 36.0F) / 3.0F;
                    float var22 = 38.0F;
                    C417.initStencilToWrite();
                    C441.drawRound(this.getX() + var5, var28, var9, var10, 5.0F, C132.tripleColor(27, this.getAlpha()));
                    C417.readStencilBuffer(1);
                    int var23 = 0;
                    int var24 = 0;
                    int var25 = 0;

                    for (C79 var27 : this.f2274) {
                        var27.setAlpha(this.getAlpha());
                        var27.setAccentColor(this.getAccentColor());
                        if (var23 > 2) {
                            var24 = 0;
                            var25 = (int)(var25 + (var22 + 12.0F));
                            var23 = 0;
                        }

                        var27.setX(var29 + 6.0F + var24);
                        var27.setY(var28 + 6.0F + var25 + this.f2276.getScroll());
                        var27.setWidth(var21);
                        var27.setHeight(var22);
                        if (var27.getY() + var27.getHeight() > var28 && var27.getY() < var28 + var10) {
                            var27.setClickable(true);
                            var27.drawScreen(par0, par1);
                        } else {
                            var27.setClickable(false);
                        }

                        var24 = (int)(var24 + (var27.getWidth() + 12.0F));
                        var23++;
                    }

                    this.f2276.setMaxScroll(var25);
                    C417.uninitStencilBuffer();
            }

            C433.loadVisuals = this.f2270.get(0).isEnabled();
        }
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        boolean var4 = this.f2269.getCurrentButton().equals("Cloud");
        if (var4) {
            this.f2268.mouseClicked(par0, par1, par2);
            if (this.f2268.isClosed()) {
                this.f2270.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
                this.f2271.mouseClicked(par0, par1, par2);
            }

            this.f2273.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
        } else {
            this.f2274.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
            this.f2270.get(0).mouseClicked(par0, par1, par2);
        }

        this.f2269.mouseClicked(par0, par1, par2);
        this.f2272.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }

    public void refresh() {
        this.f2273.clear();

        for (C463 var2 : C361.INSTANCE.getCloudDataManager().getCloudConfigs()) {
            this.f2273.add(new C332(var2));
        }

        C361.INSTANCE.getConfigManager().collectConfigs();
        this.f2274.clear();

        for (C474 var4 : C433.localConfigs) {
            this.f2274.add(new C79(var4));
        }

        this.f2274
            .sort(
                Comparator.<C79>comparingLong(
                        par0 -> par0.getBfa() == null ? 0L : par0.getBfa().lastModifiedTime().toMillis()
                    )
                    .reversed()
            );
        this.initGui();
        this.f2278 = false;
    }

    public void sortConfigs() {
        switch (this.f2268.getSelection()) {
            case "Relevance":
                this.f2273.sort(this.relevanceSorting());
                break;
            case "Alphabetical":
                this.f2273.sort(this.alphabeticalSorting());
                break;
            case "Top all time":
                this.f2273.sort(this.allTimeSorting().reversed());
                break;
            case "Recently updated":
                this.f2273.sort(this.recentlyUpdatedSorting());
        }
    }

    public Comparator<C332> recentlyUpdatedSorting() {
        return Comparator.comparingInt(par0 -> par0.getConfig().minutesSinceLastUpdate());
    }

    public Comparator<C332> allTimeSorting() {
        return Comparator.comparingInt(par0 -> par0.getConfig().getVotes().getTotalVotes());
    }

    public Comparator<C332> alphabeticalSorting() {
        return Comparator.comparing(par0 -> par0.getConfig().getName().toLowerCase());
    }

    public Comparator<C332> relevanceSorting() {
        return Comparator.<C332>comparingInt(
                par0 -> {
                    C463 var1 = par0.getConfig();
                    byte var2 = 10;
                    byte var3 = 20;
                    byte var4 = 35;
                    byte var5 = 35;
                    byte var6 = 0;
                    if (!mc.isSingleplayer()
                        && mc.getCurrentServerData() != null
                        && var1.getServer().equals(mc.getCurrentServerData().serverIP)) {
                        var6 = 100;
                    }

                    int var10 = var1.daysSinceLastUpdate();
                    int var7 = Math.max(0, 225 - var10 * var10);
                    int var8 = var1.getVersion().equals("5.12.6") ? 100 : 0;
                    C409 var11 = var1.getVotes();
                    int var9;
                    if (var11 != null) {
                        int var12 = var11.getUpvotes() + var11.getDownvotes();
                        var9 = var11.getUpvotes() / Math.max(1, var11.getUpvotes() + var11.getDownvotes()) * 100;
                        if (var12 < 15) {
                            var9 = (int)(var9 * 0.75);
                        }
                    } else {
                        var9 = 0;
                    }

                    int var14 = var2 + var3 + var4 + var5;
                    int var13 = var6 * var2 + var7 * var3 + var8 * var4 + var9 * var5;
                    return var13 / var14;
                }
            )
            .reversed();
    }

    public List<C332> getCloudConfigRects() {
        return this.f2273;
    }

    public void setRefresh(boolean par0) {
        this.f2278 = par0;
    }
}
