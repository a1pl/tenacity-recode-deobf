package dev.tenacity;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;

public class C50 extends GuiScreen {
    private final C420 f274 = new C420();
    public C3 currentSessionAlt;
    private List<C67> f275;
    public final C62 searchField = new C62(tenacityFont20);
    public final C86 filterBanned = new C86("Filter banned accounts");
    private final C240.AltRect f276 = new C240.AltRect(null);

    public C50() {
        if (this.f275 == null) {
            this.f275 = new ArrayList<>();
            this.f275.add(new C122());
            this.f275.add(new C12());
            this.f275.add(new C182());
            this.f275.add(new C240());
        }
    }

    @Override
    protected void keyTyped(char par0, int par1) {
        if (par1 == 1) {
            mc.displayGuiScreen(new C58());
            this.searchField.setFocused(false);
        }

        this.searchField.keyTyped(par0, par1);
        this.f275.forEach(par2 -> par2.keyTyped(par0, par1));
    }

    @Override
    public void initGui() {
        if (mc.gameSettings.guiScale != 2) {
            C361.prevGuiScale = mc.gameSettings.guiScale;
            C361.updateGuiScale = true;
            mc.gameSettings.guiScale = 2;
            mc.resize(mc.displayWidth - 1, mc.displayHeight);
            mc.resize(mc.displayWidth + 1, mc.displayHeight);
        }

        this.f275.forEach(C294::initGui);
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        C261.startBlend();
        ScaledResolution var4 = new ScaledResolution(mc);
        Gui.drawRect2(0.0, 0.0, var4.getScaledWidth(), var4.getScaledHeight(), C132.tripleColor(35).getRGB());
        C240 var5 = (C240)this.f275.get(3);
        int var6 = 0;
        int var7 = 0;

        for (C67 var9 : this.f275) {
            boolean var10 = !(var9 instanceof C240);
            if (var10) {
                var9.setX(16.0F);
                var9.setY(20 + var7);
                var9.setWidth(325.0F);
            } else {
                var9.setX(361.0F);
            }

            var9.drawScreen(par0, par1);
            if (var10) {
                var7 = (int)(var7 + (var9.getHeight() + (var6 >= 1 ? 10 : 25)));
            }

            var6++;
        }

        if (this.currentSessionAlt != null) {
            this.f276.setAlt(this.currentSessionAlt);
            this.f276.setHeight(40.0F);
            this.f276.setX(var5.getX() + 10.0F);
            this.f276.setY(var5.getY() - (this.f276.getHeight() + 10.0F));
            this.f276.setWidth(Math.min(160.0F, this.searchField.getXPosition() - 10.0F - var5.getX()));
            this.f276.setClickable(true);
            this.f276.setSelected(false);
            this.f276.setBackgroundColor(C132.tripleColor(27));
            this.f276.setRemoveShit(true);
            this.f276.drawScreen(par0, par1);
            tenacityBoldFont22.drawCenteredString(
                "Current Account",
                this.f276.getX() + this.f276.getWidth() / 2.0F,
                this.f276.getY() - (tenacityBoldFont22.getHeight() + 5),
                -1
            );
        }

        this.searchField.setRadius(5.0F);
        this.searchField.setFill(C132.tripleColor(17, 1.0F));
        this.searchField.setOutline(C132.applyOpacity(Color.WHITE, 0.0F));
        this.searchField.setHeight(20.5F);
        this.searchField.setWidth(145.5F);
        this.searchField.setXPosition(this.width - this.searchField.getRealWidth() - 20.0F);
        this.searchField.setYPosition(45.0F);
        this.searchField.setBackgroundText("Search");
        this.searchField.drawTextBox();
        this.filterBanned.setX(this.searchField.getXPosition() + 85.0F);
        this.filterBanned.setBypass(true);
        this.filterBanned.setAlpha(1.0F);
        this.filterBanned.setY(this.searchField.getYPosition() - (this.filterBanned.getWH() + 10.0F));
        this.filterBanned.drawScreen(par0, par1);
        C361.INSTANCE.getModuleCollection().getModule(C388.class).render();
        if (C3.stage != 0) {
            C240.loadingAltRect = null;
        }

        switch (C3.stage) {
            case 1:
                C435.post(C134.INFO, "Alt Manager", "Invalid credentials!", 3.0F);
                C3.stage = 0;
                break;
            case 2:
                C435.post(C134.SUCCESS, "Alt Manager", "Logged in successfully!", 3.0F);
                C3.stage = 0;
        }
    }

    @Override
    protected void mouseClicked(int par0, int par1, int par2) {
        this.searchField.mouseClicked(par0, par1, par2);
        this.filterBanned.mouseClicked(par0, par1, par2);
        this.f275.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
        if (this.currentSessionAlt != null) {
            this.f276.mouseClicked(par0, par1, par2);
        }
    }

    @Override
    protected void mouseReleased(int par0, int par1, int par2) {
        this.f275.forEach(par3 -> par3.mouseReleased(par0, par1, par2));
    }

    @Override
    public void onGuiClosed() {
        if (C361.updateGuiScale) {
            mc.gameSettings.guiScale = C361.prevGuiScale;
            C361.updateGuiScale = false;
        }
    }

    public C420 getUtils() {
        return this.f274;
    }

    public C240 getAltPanel() {
        return (C240)this.f275.get(3);
    }

    public boolean isTyping() {
        return this.searchField.isFocused() || ((C12)this.f275.get(1)).textFields.stream().anyMatch(C62::isFocused);
    }
}
