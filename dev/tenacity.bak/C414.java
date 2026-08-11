package dev.tenacity;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;

public class C414 {
    private Color f2606 = Color.BLACK;
    private Color f2607 = Color.BLACK;
    private Color f2608 = Color.BLACK;
    private Color f2609 = Color.BLACK;
    private C53 f2610;
    private C97 f2611;

    public C53 createModeSetting(String par0, String... par1) {
        ArrayList var3 = new ArrayList();
        var3.add("Sync");
        var3.add("Custom");
        var3.addAll(Arrays.asList(par1));
        this.f2610 = new C53(par0, "Sync", var3.toArray(new String[0]));
        this.f2611 = new C97("Custom Color", Color.PINK);
        this.f2611.addParent(this.f2610, par0x -> par0x.is("Custom"));
        return this.f2610;
    }

    public void setColorsForMode(String par0, Color par1) {
        this.setColorsForMode(par0, par1, par1, par1, par1);
    }

    public void setColorsForMode(String par0, Color par1, Color par2, Color par3, Color par4) {
        if (this.f2610.is(par0)) {
            this.f2606 = par1;
            this.f2607 = par2;
            this.f2608 = par3;
            this.f2609 = par4;
        }
    }

    public void setColors() {
        int var1 = C298.drawRadialGradients() ? 90 : 35;
        if (this.f2610.is("Sync")) {
            if (C298.isRainbowTheme()) {
                this.f2606 = C298.color1.getRainbow().getColor(0);
                this.f2607 = C298.color1.getRainbow().getColor(var1);
                this.f2608 = C298.color1.getRainbow().getColor(180);
                this.f2609 = C298.color1.getRainbow().getColor(270);
            } else {
                this.m2707(C298.getClientColors());
            }
        } else if (this.f2610.is("Custom")) {
            if (this.f2611.isRainbow()) {
                this.f2606 = this.f2611.getRainbow().getColor(0);
                this.f2607 = this.f2611.getRainbow().getColor(var1);
                this.f2608 = this.f2611.getRainbow().getColor(180);
                this.f2609 = this.f2611.getRainbow().getColor(270);
            } else {
                this.m2707(C179.of(this.f2611.getColor(), this.f2611.getAltColor()));
            }
        }

        if (!C298.drawRadialGradients()) {
            this.f2609 = this.f2606;
            this.f2608 = this.f2607;
        }
    }

    private void m2707(C179<Color, Color> par0) {
        int var2 = C298.drawRadialGradients() ? 90 : 35;
        this.f2606 = C132.interpolateColorsBackAndForth(15, 0, (Color)par0.getFirst(), (Color)par0.getSecond(), false);
        this.f2607 = C132.interpolateColorsBackAndForth(
            15, var2, (Color)par0.getFirst(), (Color)par0.getSecond(), false
        );
        this.f2608 = C132.interpolateColorsBackAndForth(15, 180, (Color)par0.getFirst(), (Color)par0.getSecond(), false);
        this.f2609 = C132.interpolateColorsBackAndForth(15, 270, (Color)par0.getFirst(), (Color)par0.getSecond(), false);
    }

    public Color getColor1() {
        return this.f2606;
    }

    public Color getColor2() {
        return this.f2607;
    }

    public Color getColor3() {
        return this.f2608;
    }

    public Color getColor4() {
        return this.f2609;
    }

    public C53 getColorMode() {
        return this.f2610;
    }

    public C97 getColorSetting() {
        return this.f2611;
    }
}
