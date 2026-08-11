package dev.tenacity;

import java.awt.Color;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;

public class C4 implements C294 {
    private boolean f16;
    private boolean f17;
    private boolean f18;
    private final C148 f19 = new C326(175, 1.0).setDirection(C155.BACKWARDS);
    private final C148 f20 = new C326(175, 1.0).setDirection(C155.BACKWARDS);
    private final C148 f21 = new C326(250, 1.0).setDirection(C155.BACKWARDS);
    private final C62 f22 = new C62(tenacityFont18);
    private float f23;

    @Override
    public void initGui() {
        this.f21.setDirection(C155.FORWARDS);
        this.f22.setText("");
    }

    @Override
    public void keyTyped(char par0, int par1) {
        if (par1 == 1) {
            this.f22.setFocused(false);
        } else if (GuiScreen.isCtrlKeyDown() && par1 == 33) {
            this.f22.setFocused(true);
            C361.INSTANCE.getModuleCollection().getModules().forEach(par0x -> par0x.setExpanded(false));
        } else {
            this.f22.keyTyped(par0, par1);
        }
    }

    @Override
    public void drawScreen(int par0, int par1) {
        this.f16 = this.f22.isFocused() || !this.f22.getText().isEmpty();
        this.f17 = this.f22.isFocused();
        ScaledResolution var3 = new ScaledResolution(mc);
        float var4 = var3.getScaledWidth();
        float var5 = var3.getScaledHeight();
        this.f18 = C427.isHovering(var4 / 2.0F - 120.0F, var3.getScaledHeight() - 100, 240.0F, 100.0F, par0, par1);
        this.f20.setDirection(this.f18 && !this.f16 ? C155.FORWARDS : C155.BACKWARDS);
        this.f19.setDirection(this.f16 ? C155.FORWARDS : C155.BACKWARDS);
        float var6 = this.f19.getOutput().floatValue();
        float var7 = this.f20.getOutput().floatValue();
        float var8 = Math.min(1.0F, this.f23);
        float var9 = Math.min(1.0F, var7 + var6);
        tenacityFont26.drawCenteredString(
            "Do §lCTRL§r+§lF§r to open the search bar",
            var3.getScaledWidth() / 2.0F,
            var3.getScaledHeight() - 75,
            C132.applyOpacity(-1, 0.3F * (1.0F - var9) * var8)
        );
        this.f22.setWidth(200.0F);
        this.f22.setHeight(25.0F);
        this.f22.setFont(tenacityFont24);
        this.f22.setXPosition(var3.getScaledWidth() / 2.0F - 100.0F);
        this.f22.setYPosition(var3.getScaledHeight() - (70.0F + 25.0F * var7 + 60.0F * var6));
        this.f22.setRadius(5.0F);
        this.f22.setAlpha(Math.max(var7 * 0.85F, var6));
        this.f22.setTextAlpha(this.f22.getAlpha());
        this.f22.setFill(C132.tripleColor(17));
        this.f22.setOutline(null);
        this.f22.setBackgroundText("Search");
        this.f22.drawTextBox();
    }

    public void drawEffects() {
        ScaledResolution var1 = new ScaledResolution(mc);
        float var2 = this.f20.getOutput().floatValue();
        float var3 = this.f19.getOutput().floatValue();
        float var4 = Math.min(1.0F, this.f23);
        float var5 = Math.min(1.0F, var2 + var3);
        tenacityFont26.drawCenteredString(
            "Do §lCTRL§r+§lF§r to open the search bar",
            var1.getScaledWidth() / 2.0F,
            var1.getScaledHeight() - 75,
            C132.applyOpacity(Color.BLACK, 1.0F * (1.0F - var5) * var4)
        );
        C441.drawRound(
            this.f22.getXPosition(),
            this.f22.getYPosition(),
            200.0F,
            this.f22.getHeight(),
            5.0F,
            C132.applyOpacity(Color.BLACK, Math.max(var2, var3))
        );
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        boolean var4 = this.f22.isFocused();
        this.f22.mouseClicked(par0, par1, par2);
        if (!var4 && this.f22.isFocused()) {
            C361.INSTANCE.getModuleCollection().getModules().forEach(par0x -> par0x.setExpanded(false));
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }

    public boolean isFocused() {
        return this.f16;
    }

    public boolean isTyping() {
        return this.f17;
    }

    public boolean isHoveringBottomOfScreen() {
        return this.f18;
    }

    public C148 getFocusAnimation() {
        return this.f19;
    }

    public C148 getHoverAnimation() {
        return this.f20;
    }

    public C148 getOpenAnimation() {
        return this.f21;
    }

    public C62 getSearchField() {
        return this.f22;
    }

    public float getAlpha() {
        return this.f23;
    }

    public void setFocused(boolean par0) {
        this.f16 = par0;
    }

    public void setTyping(boolean par0) {
        this.f17 = par0;
    }

    public void setHoveringBottomOfScreen(boolean par0) {
        this.f18 = par0;
    }

    public void setAlpha(float par0) {
        this.f23 = par0;
    }
}
