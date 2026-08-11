package dev.tenacity;

import java.awt.Color;

public class C252 extends C290 {
    private final C307 f1518 = new C307("Save");
    private final C62 f1519 = new C62(tenacityFont20);

    public C252() {
        super("Save Config");
        this.setWidth(300.0F);
        this.setHeight(120.0F);
    }

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
        this.f1519.keyTyped(par0, par1);
    }

    @Override
    public void drawScreen(int par0, int par1) {
        super.drawScreen(par0, par1);
        float var3 = this.getX() + tenacityBoldFont40.getStringWidth(this.getTitle()) + 20.0F;
        float var4 = this.getY() + 3.0F + tenacityFont16.getMiddleOfBox(tenacityBoldFont40.getHeight()) + 2.0F;
        tenacityFont16.drawString(
            "Enter a name for the local config", var3, var4, C132.applyOpacity(this.getTextColor(), 0.5F)
        );
        float var5 = this.getWidth() - this.getSpacing() * 2.0F;
        float var6 = this.getX() + this.getSpacing();
        float var7 = this.getY() + 30.0F;
        C441.drawRound(
            var6,
            var7,
            this.getWidth() - this.getSpacing() * 2.0F,
            this.getHeight() - (30.0F + this.getSpacing()),
            5.0F,
            C132.tripleColor(29, this.getAlpha())
        );
        Color var8 = C132.applyOpacity(Color.WHITE, 0.0F);
        Color var9 = C132.tripleColor(17, this.getAlpha());
        this.f1519.setBackgroundText("Type here...");
        this.f1519.setXPosition(var6 + this.getSpacing());
        this.f1519.setYPosition(var7 + 25.0F);
        this.f1519.setWidth(var5 - this.getSpacing() * 2.0F);
        this.f1519.setHeight(20.0F);
        this.f1519.setFont(tenacityFont18);
        this.f1519.setOutline(var8);
        this.f1519.setFill(var9);
        this.f1519.setTextAlpha(this.getAlpha());
        int var10 = tenacityBoldFont26.getStringWidth(this.f1519.getText()) >= 143.0F
            ? this.f1519.getText().length()
            : 30;
        this.f1519.setMaxStringLength(var10);
        this.f1519.drawTextBox();
        tenacityFont24.drawString(
            "Config name",
            this.f1519.getXPosition(),
            this.f1519.getYPosition() - (tenacityFont24.getHeight() + 5),
            this.getTextColor()
        );
        this.f1518.setWidth(70.0F);
        this.f1518.setHeight(15.0F);
        this.f1518.setX(this.getX() + this.getWidth() / 2.0F - this.f1518.getWidth() / 2.0F);
        this.f1518.setY(this.getY() + this.getHeight() - (this.f1518.getHeight() + this.getSpacing() * 2.0F));
        this.f1518.setAlpha(this.getAlpha());
        this.f1518.setBypass(true);
        this.f1518.setBold(true);
        this.f1518.setClickAction(() -> {
            this.getUploadAction().accept(this.f1519.getText(), null);
            C361.INSTANCE.getSideGui().displayForm(null);
        });
        this.f1518.drawScreen(par0, par1);
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        super.mouseClicked(par0, par1, par2);
        this.f1519.mouseClicked(par0, par1, par2);
        this.f1518.mouseClicked(par0, par1, par2);
    }

    @Override
    public void clear() {
        this.f1519.setText("");
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }
}
