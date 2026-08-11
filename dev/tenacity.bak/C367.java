package dev.tenacity;

import java.awt.Color;
import net.minecraft.client.gui.Gui;

public class C367 implements C294 {
    public float x;
    public float y;
    public float width;
    public float height;
    public float alpha;
    public final C62 searchField = new C62(tenacityFont20);
    private final C148 f2294 = new C326(250, 1.0).setDirection(C155.BACKWARDS);
    public final C46 searchType = new C46("Type", "Configs", "Scripts");
    private final C161 f2295 = new C161("Scripts", "Configs", "Info");
    private final C30 f2296 = new C30("D", "Refresh all of the cloud and local data");
    private String f2297;
    int ticks = 0;
    private final C313 f2298 = new C313();
    private final C148 f2299 = new C326(250, 1.0);

    @Override
    public void initGui() {
        this.f2297 = this.f2295.getCurrentButton();
    }

    @Override
    public void keyTyped(char par0, int par1) {
        if (par1 != 1) {
            this.searchField.keyTyped(par0, par1);
        }
    }

    @Override
    public void drawScreen(int par0, int par1) {
        if (C361.INSTANCE.getCloudDataManager().isRefreshing()) {
            this.f2298.reset();
        }

        boolean var3 = this.searchField.isFocused() || !this.searchField.getText().equals("");
        C441.drawRound(
            this.x + 0.625F,
            this.y + 0.625F,
            this.width - 1.25F,
            this.height - 1.25F,
            5.0F,
            C132.tripleColor(25, this.alpha)
        );
        Gui.drawRect2(
            this.x,
            this.y + this.height - 4.0F,
            this.width,
            4.0,
            C132.tripleColor(25, this.alpha * this.alpha * this.alpha).getRGB()
        );
        Color var4 = C132.applyOpacity(Color.WHITE, this.alpha);
        tenacityBoldFont32.drawString(
            "Tenacity", this.x + 9.5F, this.y + tenacityBoldFont32.getMiddleOfBox(this.height), var4
        );
        tenacityFont18.drawString(
            "5.12.6",
            this.x + 9.5F + tenacityBoldFont32.getStringWidth("Tenacity") - 2.0F,
            this.y + tenacityBoldFont32.getMiddleOfBox(this.height) - 2.5F,
            C132.applyOpacity(var4, 0.5F)
        );
        this.f2294
            .setDirection(
                !this.searchField.isFocused() && this.searchField.getText().equals("") ? C155.BACKWARDS : C155.FORWARDS
            );
        float var5 = this.f2294.getOutput().floatValue();
        float var6 = this.alpha * (1.0F - var5);
        this.f2295.setAlpha(var6);
        this.f2295.setRectWidth(75.0F);
        this.f2295.setRectHeight(20.5F);
        this.f2295.setX(this.x + this.width / 2.0F - this.f2295.getTotalWidth() / 2.0F);
        this.f2295.setY(this.y + this.height / 2.0F - this.f2295.getRectHeight() / 2.0F);
        this.f2295.drawScreen(par0, par1);
        if (!var3) {
            this.f2299.setDirection(this.f2298.getTime() > 12000L ? C155.BACKWARDS : C155.FORWARDS);
            tenacityFont14.drawString(
                String.valueOf(Math.round((float)this.f2298.getTime() / 1000.0F)),
                this.f2296.getX() - 15.0F,
                this.y + tenacityFont14.getMiddleOfBox(this.height),
                C132.applyOpacity(-1, this.f2299.getOutput().floatValue())
            );
            this.f2296.setAlpha(var6);
            this.f2296.setX(this.f2295.getX() - (this.f2296.getWidth() + 10.0F));
            this.f2296
                .setY(this.f2295.getY() + 1.0F + this.f2295.getRectHeight() / 2.0F - this.f2296.getHeight() / 2.0F);
            this.f2296.setAccentColor(Color.WHITE);
            this.f2296.setIconFont(iconFont20);
            this.f2296.setClickAction(() -> C93.runAsync(() -> C361.INSTANCE.getCloudDataManager().refreshData()));
            boolean var7 = C361.INSTANCE.getCloudDataManager().isRefreshing();
            if (var7) {
                float var8 = iconFont20.getStringWidth("D");
                C335.rotateStartReal(
                    this.f2296.getX() + var8 / 2.0F,
                    this.f2296.getY() + iconFont20.getHeight() / 2.0F - 1.0F,
                    var8,
                    iconFont20.getHeight(),
                    (float)(System.currentTimeMillis() % 1080L) / 3.0F
                );
            }

            this.f2296.drawScreen(par0, par1);
            if (var7) {
                C335.rotateEnd();
            }
        }

        this.searchField.setRadius(5.0F);
        this.searchField.setFill(C132.tripleColor(17, this.alpha));
        this.searchField.setOutline(C132.applyOpacity(Color.WHITE, 0.0F));
        this.searchField.setHeight(this.f2295.getRectHeight());
        this.searchField.setWidth(145.5F + 200.0F * var5);
        float var9 = this.x + this.width - (this.searchField.getRealWidth() + 11.0F);
        this.searchField
            .setXPosition(
                C42.interpolateFloat(var9, this.x + this.width / 2.0F - this.searchField.getRealWidth() / 2.0F, var5)
            );
        this.searchField.setYPosition(this.y + this.height / 2.0F - this.searchField.getHeight() / 2.0F);
        this.searchField.setBackgroundText("Search");
        this.searchField.drawTextBox();
        if (!this.f2294.isDone() || this.f2294.finished(C155.FORWARDS)) {
            this.searchType.setWidth(75.0F);
            this.searchType.setHeight(this.f2295.getRectHeight() - 5.5F);
            this.searchType.setX(this.x + this.width - (this.searchType.getWidth() + 11.0F));
            this.searchType.setY(this.y + this.height / 2.0F - this.searchType.getHeight() / 2.0F);
            this.searchType.setAlpha(this.alpha * var5);
            this.searchType
                .setAccentColor(C132.applyOpacity(C298.getClientColors().getFirst(), this.searchType.getAlpha()));
            this.searchType.drawScreen(par0, par1);
        }
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        this.searchField.mouseClicked(par0, par1, par2);
        if (!this.searchField.isFocused() && this.searchField.getText().equals("")) {
            if (!C361.INSTANCE.getCloudDataManager().isRefreshing() && this.f2298.hasTimeElapsed(12000L)) {
                this.f2296.mouseClicked(par0, par1, par2);
            }

            this.f2295.mouseClicked(par0, par1, par2);
            this.f2297 = this.f2295.getCurrentButton();
        } else {
            this.searchType.mouseClicked(par0, par1, par2);
            this.f2297 = "Search";
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }

    public C161 getCarouselButtons() {
        return this.f2295;
    }

    public String getCurrentPanel() {
        return this.f2297;
    }

    public void setCurrentPanel(String par0) {
        this.f2297 = par0;
    }
}
