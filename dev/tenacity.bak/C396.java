package dev.tenacity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import me.xdrop.fuzzywuzzy.FuzzySearch;

public class C396 extends C224 {
    private String f2497 = "";
    private String f2498 = "";
    private String f2499 = "";
    private final C86 f2500 = new C86("Compact Mode");
    private final List<C332> f2501 = new ArrayList<>();
    private final List<C141> f2502 = new ArrayList<>();
    private final C434 f2503 = new C434();

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
    }

    @Override
    public void drawScreen(int par0, int par1) {
        tenacityFont18.drawString(
            "Press ESC to return to the menu",
            this.getX() + 8.0F,
            this.getY() + 8.0F + tenacityBoldFont40.getHeight() + 2.0F,
            C132.applyOpacity(this.getTextColor(), 0.3F)
        );
        tenacityBoldFont40.drawString("Search Results", this.getX() + 8.0F, this.getY() + 8.0F, this.getTextColor());
        float var3 = 8.0F;
        float var4 = this.getX() + var3;
        float var5 = this.getY() + (45.0F + var3);
        float var6 = this.getWidth() - var3 * 2.0F;
        float var7 = this.getHeight() - (45.0F + var3 * 2.0F);
        C441.drawRound(
            this.getX() + var3,
            this.getY() + (45.0F + var3),
            this.getWidth() - var3 * 2.0F,
            this.getHeight() - (45.0F + var3 * 2.0F),
            5.0F,
            C132.tripleColor(27, this.getAlpha())
        );
        this.f2500.setX(this.getX() + this.getWidth() - (this.f2500.getWH() + 15.0F));
        this.f2500.setY(this.getY() + 33.0F);
        this.f2500.setAlpha(this.getAlpha());
        this.f2500.drawScreen(par0, par1);
        String var8 = C361.INSTANCE.getSideGui().getHotbar().searchField.getText();
        if (!this.check(var8)) {
            if (this.f2497.equals("Configs")) {
                this.drawConfigs(var4, var5, var6, var7, var3, par0, par1, var8);
            } else {
                this.drawScripts(var4, var5, var6, var7, var3, par0, par1, var8);
            }
        }
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        this.f2500.mouseClicked(par0, par1, par2);
        if (this.f2497.equals("Configs")) {
            this.f2501.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
        } else {
            this.f2502.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }

    public boolean check(String par0) {
        if (!this.f2499.equals(par0)) {
            this.f2503.setRawScroll(0.0F);
            this.f2499 = par0;
        }

        if (!this.f2498.equals(this.f2497)) {
            switch (this.f2497) {
                case "Configs":
                    this.f2501.clear();
                    this.f2502.clear();
                    this.f2501.addAll(C361.INSTANCE.getSideGui().getConfigPanel().getCloudConfigRects());
                    break;
                case "Scripts":
                    this.f2501.clear();
                    this.f2502.clear();
                    this.f2502.addAll(C361.INSTANCE.getSideGui().getScriptPanel().getCloudScriptRects());
            }

            this.f2498 = this.f2497;
            return true;
        } else {
            return false;
        }
    }

    public void setSearchType(String par0) {
        this.f2497 = par0;
    }

    public void drawScripts(float par0, float par1, float par2, float par3, float par4, int par5, int par6, String par7) {
        if (!C361.INSTANCE.getCloudDataManager().isRefreshing()) {
            this.f2502.sort(Comparator.comparing(C141::getSearchScore).reversed());
            float var9 = (par2 - 36.0F) / 3.0F;
            float var10 = this.f2500.isEnabled() ? 38.0F : 90.0F;
            C417.initStencilToWrite();
            C441.drawRound(par0, par1, par2, par3, 5.0F, C132.tripleColor(27, this.getAlpha()));
            C417.readStencilBuffer(1);
            int var11 = 0;
            int var12 = 0;
            int var13 = 0;

            for (C141 var15 : this.f2502) {
                C119 var16 = var15.getScript();
                var15.setSearchScore(
                    FuzzySearch.extractOne(par7, Arrays.asList(var16.getName(), var16.getAuthor())).getScore()
                );
                var15.setAlpha(this.getAlpha());
                var15.setAccentColor(this.getAccentColor());
                if (var11 > 2) {
                    var12 = 0;
                    var13 = (int)(var13 + (var10 + 12.0F));
                    var11 = 0;
                }

                var15.setX(par0 + 6.0F + var12);
                var15.setY(par1 + 6.0F + var13 + this.f2503.getScroll());
                var15.setWidth(var9);
                var15.setHeight(var10);
                var15.setCompact(this.f2500.isEnabled());
                if (var15.getY() + var15.getHeight() > par1 && var15.getY() < par1 + par3) {
                    var15.setClickable(true);
                    var15.drawScreen(par5, par6);
                } else {
                    var15.setClickable(false);
                }

                var12 = (int)(var12 + (var15.getWidth() + 12.0F));
                var11++;
            }

            this.f2503.setMaxScroll(var13);
            C417.uninitStencilBuffer();
        }
    }

    public void drawConfigs(float par0, float par1, float par2, float par3, float par4, int par5, int par6, String par7) {
        if (!C361.INSTANCE.getCloudDataManager().isRefreshing()) {
            this.f2501.sort(Comparator.comparing(C332::getSearchScore).reversed());
            float var9 = (par2 - 36.0F) / 3.0F;
            float var10 = this.f2500.isEnabled() ? 38.0F : 90.0F;
            C417.initStencilToWrite();
            C441.drawRound(par0, par1, par2, par3, 5.0F, C132.tripleColor(27, this.getAlpha()));
            C417.readStencilBuffer(1);
            int var11 = 0;
            int var12 = 0;
            int var13 = 0;

            for (C332 var15 : this.f2501) {
                C463 var16 = var15.getConfig();
                var15.setSearchScore(
                    FuzzySearch.extractOne(par7, Arrays.asList(var16.getName(), var16.getServer(), var16.getAuthor()))
                        .getScore()
                );
                var15.setAlpha(this.getAlpha());
                var15.setAccentColor(this.getAccentColor());
                if (var11 > 2) {
                    var12 = 0;
                    var13 = (int)(var13 + (var10 + 12.0F));
                    var11 = 0;
                }

                var15.setX(par0 + 6.0F + var12);
                var15.setY(par1 + 6.0F + var13 + this.f2503.getScroll());
                var15.setWidth(var9);
                var15.setHeight(var10);
                var15.setCompact(this.f2500.isEnabled());
                if (var15.getY() + var15.getHeight() > par1 && var15.getY() < par1 + par3) {
                    var15.setClickable(true);
                    var15.drawScreen(par5, par6);
                } else {
                    var15.setClickable(false);
                }

                var12 = (int)(var12 + (var15.getWidth() + 12.0F));
                var11++;
            }

            this.f2503.setMaxScroll(var13);
            C417.uninitStencilBuffer();
        }
    }
}
