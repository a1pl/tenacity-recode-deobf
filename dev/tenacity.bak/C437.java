package dev.tenacity;

import java.awt.Color;

public class C437 extends C290 {
    private final C307 f2747 = new C307("Upload");
    private final String f2748;
    private final C62 f2749 = new C62(tenacityFont18);
    private final C62 f2750 = new C62(tenacityFont18);
    private final C62 f2751 = new C62(tenacityFont18);
    private boolean f2752 = false;

    public C437(String par0) {
        super("Upload " + par0);
        this.setWidth(375.0F);
        this.setHeight(175.0F);
        this.f2748 = par0;
    }

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
        this.f2749.keyTyped(par0, par1);
        this.f2750.keyTyped(par0, par1);
        if (this.f2748.equals("Config")) {
            this.f2751.keyTyped(par0, par1);
        }
    }

    @Override
    public void drawScreen(int par0, int par1) {
        super.drawScreen(par0, par1);
        float var3 = this.getX() + tenacityBoldFont40.getStringWidth(this.getTitle()) + 20.0F;
        float var4 = this.getY() + 7.5F;
        tenacityFont16.drawString(
            "To upload your " + this.f2748.toLowerCase() + " you must provide some information",
            var3,
            var4,
            C132.applyOpacity(this.getTextColor(), 0.5F)
        );
        var4 += tenacityFont16.getHeight() + 3;
        tenacityFont16.drawString("All fields are §lrequired", var3, var4, C132.applyOpacity(this.getTextColor(), 0.5F));
        float var5 = this.getWidth() - this.getSpacing() * 2.0F;
        C441.drawRound(
            this.getX() + this.getSpacing(),
            this.getY() + 40.0F,
            this.getWidth() - this.getSpacing() * 2.0F,
            this.getHeight() - (40.0F + this.getSpacing()),
            5.0F,
            C132.tripleColor(29, this.getAlpha())
        );
        float var6 = this.getX() + this.getSpacing();
        float var7 = this.getY() + 40.0F;
        Color var8 = C132.applyOpacity(Color.WHITE, 0.0F);
        Color var9 = C132.tripleColor(17, this.getAlpha());
        this.f2749.setBackgroundText("Type here...");
        this.f2749.setXPosition(var6 + this.getSpacing());
        this.f2749.setYPosition(var7 + 25.0F);
        this.f2749.setWidth(150.0F);
        this.f2749.setHeight(20.0F);
        this.f2749.setOutline(var8);
        this.f2749.setFill(var9);
        this.f2749.setTextAlpha(this.getAlpha());
        int var10 = tenacityBoldFont26.getStringWidth(this.f2749.getText()) >= 143.0F
            ? this.f2749.getText().length()
            : 30;
        this.f2749.setMaxStringLength(var10);
        this.f2749.drawTextBox();
        tenacityFont24.drawString(
            this.f2748 + " name",
            this.f2749.getXPosition(),
            this.f2749.getYPosition() - (tenacityFont24.getHeight() + 5),
            this.getTextColor()
        );
        if (this.f2748.equals("Config")) {
            this.f2751.setBackgroundText("Type here...");
            this.f2751.setYPosition(this.f2749.getYPosition());
            this.f2751.setWidth(150.0F);
            this.f2751.setXPosition(var6 + var5 - (this.f2751.getWidth() + this.getSpacing() * 2.0F));
            this.f2751.setHeight(20.0F);
            this.f2751.setOutline(var8);
            this.f2751.setFill(var9);
            this.f2751.setTextAlpha(this.getAlpha());
            this.f2751.drawTextBox();
            tenacityFont24.drawString(
                "Server IP",
                this.f2751.getXPosition(),
                this.f2751.getYPosition() - (tenacityFont24.getHeight() + 5),
                this.getTextColor()
            );
            tenacityFont14.drawCenteredString(
                "Input the IP of the server the config was made for",
                this.f2751.getXPosition() + this.f2751.getWidth() / 2.0F + 2.0F,
                this.f2751.getYPosition() + this.f2751.getHeight() + 5.0F,
                this.getTextColor()
            );
        }

        this.f2750.setBackgroundText("Type here...");
        this.f2750.setXPosition(var6 + this.getSpacing());
        this.f2750.setYPosition(this.f2749.getYPosition() + this.f2749.getHeight() + 25.0F);
        this.f2750.setWidth(var5 - this.getSpacing() * 2.0F);
        this.f2750.setHeight(20.0F);
        this.f2750.setOutline(var8);
        this.f2750.setFill(var9);
        this.f2750.setTextAlpha(this.getAlpha());
        this.f2750.setMaxStringLength(210);
        this.f2750.drawTextBox();
        tenacityFont24.drawString(
            "Description",
            this.f2750.getXPosition(),
            this.f2750.getYPosition() - (tenacityFont24.getHeight() + 5),
            this.getTextColor()
        );
        this.f2747.setWidth(70.0F);
        this.f2747.setHeight(15.0F);
        this.f2747.setX(this.getX() + this.getWidth() / 2.0F - this.f2747.getWidth() / 2.0F);
        this.f2747.setY(this.getY() + this.getHeight() - (this.f2747.getHeight() + this.getSpacing() * 2.0F));
        this.f2747.setAlpha(this.getAlpha());
        this.f2747.setBypass(true);
        this.f2747.setBold(true);
        this.f2747.setClickAction(() -> {
            if (this.f2748.equals("Config")) {
                this.getTriUploadAction().accept(this.f2749.getText(), this.f2750.getText(), this.f2751.getText());
            } else {
                this.getUploadAction().accept(this.f2749.getText(), this.f2750.getText());
            }

            C361.INSTANCE.getSideGui().displayForm(null);
        });
        this.f2747.drawScreen(par0, par1);
        if (this.f2752) {
            tenacityFont16.drawCenteredStringWithShadow(
                "Error please fill out the required fields",
                this.f2747.getX() + this.f2747.getWidth() / 2.0F,
                this.f2747.getY() - (tenacityFont16.getHeight() + 5),
                C361.INSTANCE.getSideGui().getRedBadColor().getRGB()
            );
        }
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        super.mouseClicked(par0, par1, par2);
        this.f2749.mouseClicked(par0, par1, par2);
        this.f2750.mouseClicked(par0, par1, par2);
        if (this.f2748.equals("Config")) {
            this.f2751.mouseClicked(par0, par1, par2);
        }

        if (C427.isHovering(
            this.f2747.getX(), this.f2747.getY(), this.f2747.getWidth(), this.f2747.getHeight(), par0, par1
        )) {
            String var4 = this.f2750.getText();
            String[] var5 = var4.split(" ");
            boolean var6 = var4.length() > 35 && var5.length <= 1;
            if ((!this.f2748.equals("Config") || !this.f2751.getText().isEmpty())
                && !this.f2749.getText().isEmpty()
                && !this.f2750.getText().isEmpty()
                && !var6) {
                this.f2752 = false;
                this.f2747.mouseClicked(par0, par1, par2);
            } else {
                this.f2752 = true;
            }
        }
    }

    @Override
    public void clear() {
        this.f2752 = false;
        this.f2749.setText("");
        this.f2750.setText("");
        this.f2751.setText("");
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }
}
