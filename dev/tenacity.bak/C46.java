package dev.tenacity;

import java.awt.Color;
import java.util.Arrays;
import java.util.List;

public class C46 implements C294 {
    private float f243;
    private float f244;
    private float f245;
    private float f246;
    private float f247;
    private Color f248;
    private final String f249;
    private String f250;
    private List<String> f251;
    private boolean f252 = false;
    private boolean f253 = false;
    private final C148 f254 = new C326(250, 1.0).setDirection(C155.BACKWARDS);
    private final C148 f255 = new C326(250, 1.0).setDirection(C155.BACKWARDS);
    private final C459 f256 = new C459();
    private final C148 f257 = new C326(250, 1.0).setDirection(C155.BACKWARDS);

    public C46(String par0, String... par1) {
        this.f249 = par0;
        this.f250 = par1[0];
        this.f251 = Arrays.asList(par1);
    }

    public C46(String par0) {
        this.f249 = par0;
    }

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
    }

    @Override
    public void drawScreen(int par0, int par1) {
        boolean var3 = C165.isHovering(this.f243, this.f244, this.f245, this.f246, par0, par1);
        if (this.f253) {
            var3 = C427.isHovering(this.f243, this.f244, this.f245, this.f246, par0, par1);
        }

        this.f255.setDirection(var3 ? C155.FORWARDS : C155.BACKWARDS);
        Color var4 = C132.applyOpacity(Color.WHITE, this.f247);
        this.f254.setDirection(this.f252 ? C155.FORWARDS : C155.BACKWARDS);
        float var5 = this.f254.getOutput().floatValue();
        if (!this.f254.isDone() || this.f252) {
            float var6 = this.getY() + (this.getHeight() + 4.0F) * var5;
            float var7 = this.f251.size() * this.getHeight();
            C441.drawRound(this.getX(), var6, this.getWidth(), var7, 3.0F, C132.tripleColor(17, this.getAlpha() * var5));
            boolean var8 = par1 < var6
                || par1 > var6 + var7
                || par0 < this.getX()
                || par0 > this.getX() + this.getWidth();
            this.f257.setDirection(var8 ? C155.BACKWARDS : C155.FORWARDS);
            this.f257.setDuration(var8 ? 200 : 350);
            C441.drawRound(
                this.getX(),
                this.f256.getOutput(),
                this.getWidth(),
                this.getHeight(),
                3.0F,
                C132.tripleColor(26, this.getAlpha() * this.f257.getOutput().floatValue() * var5)
            );
            int var9 = 0;

            for (String var11 : this.f251) {
                boolean var12 = C165.isHovering(this.getX(), var6 + var9, this.getWidth(), this.getHeight(), par0, par1);
                if (this.f253) {
                    var12 = C427.isHovering(this.getX(), var6 + var9, this.getWidth(), this.getHeight(), par0, par1);
                }

                if (var12) {
                    this.f256.animate(var6 + var9, 18);
                }

                Color var13 = this.f250.equals(var11) ? this.f248 : var4;
                tenacityFont18.drawString(
                    var11,
                    this.getX() + 5.0F,
                    var6 + var9 + tenacityFont18.getMiddleOfBox(this.getHeight()),
                    C132.applyOpacity(var13, var5)
                );
                var9 = (int)(var9 + this.getHeight());
            }
        }

        C441.drawRound(
            this.getX(),
            this.getY(),
            this.getWidth(),
            this.getHeight(),
            3.0F,
            C132.tripleColor(17 + (int)(3.0F * this.f255.getOutput().floatValue()), this.getAlpha())
        );
        tenacityFont18.drawString(
            "§l" + this.f249 + ":§r " + this.f250,
            this.getX() + 4.0F,
            this.getY() + tenacityFont18.getMiddleOfBox(this.getHeight()),
            var4
        );
        float var14 = this.getX() + this.getWidth() - 10.0F;
        float var15 = this.getY() + iconFont16.getMiddleOfBox(this.getHeight());
        C335.rotateStart(
            var14,
            var15,
            iconFont20.getStringWidth("z"),
            iconFont20.getHeight(),
            180.0F * this.f254.getOutput().floatValue()
        );
        iconFont20.drawString(
            "z",
            this.getX() + this.getWidth() - 10.0F,
            this.getY() + iconFont20.getMiddleOfBox(this.getHeight()) + 1.0F,
            var4
        );
        C335.rotateEnd();
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        boolean var4 = C165.isHovering(this.f243, this.f244, this.f245, this.f246, par0, par1);
        if (this.f253) {
            var4 = C427.isHovering(this.f243, this.f244, this.f245, this.f246, par0, par1);
        }

        if (var4 && par2 == 1) {
            this.f252 = !this.f252;
        }

        if (this.f252) {
            float var5 = this.getY() + (this.getHeight() + 4.0F);
            int var6 = 0;

            for (String var8 : this.f251) {
                boolean var9 = C165.isHovering(this.getX(), var5 + var6, this.getWidth(), this.getHeight(), par0, par1);
                if (this.f253) {
                    var9 = C427.isHovering(this.getX(), var5 + var6, this.getWidth(), this.getHeight(), par0, par1);
                }

                if (var9 && par2 == 0) {
                    this.f250 = var8;
                    this.f252 = false;
                }

                var6 = (int)(var6 + this.getHeight());
            }
        }
    }

    public boolean isClosed() {
        return this.f254.finished(C155.BACKWARDS);
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }

    public void setupOptions(String... par0) {
        this.f251 = Arrays.asList(par0);
        this.f250 = par0[0];
    }

    public float getX() {
        return this.f243;
    }

    public float getY() {
        return this.f244;
    }

    public float getWidth() {
        return this.f245;
    }

    public float getHeight() {
        return this.f246;
    }

    public float getAlpha() {
        return this.f247;
    }

    public void setX(float par0) {
        this.f243 = par0;
    }

    public void setY(float par0) {
        this.f244 = par0;
    }

    public void setWidth(float par0) {
        this.f245 = par0;
    }

    public void setHeight(float par0) {
        this.f246 = par0;
    }

    public void setAlpha(float par0) {
        this.f247 = par0;
    }

    public void setAccentColor(Color par0) {
        this.f248 = par0;
    }

    public String getSelection() {
        return this.f250;
    }

    public void setBypass(boolean par0) {
        this.f253 = par0;
    }
}
