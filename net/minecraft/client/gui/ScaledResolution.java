package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.util.MathHelper;

public class ScaledResolution {
    private final double scaledWidthD;
    private final double scaledHeightD;
    private int scaledWidth;
    private int scaledHeight;
    private int scaleFactor;

    public ScaledResolution(Minecraft par0) {
        this.scaledWidth = par0.displayWidth;
        this.scaledHeight = par0.displayHeight;
        this.scaleFactor = 1;
        boolean var2 = par0.isUnicode();
        int var3 = par0.gameSettings.guiScale;
        if (var3 == 0) {
            var3 = 1000;
        }

        while (
            this.scaleFactor < var3
                && this.scaledWidth / (this.scaleFactor + 1) >= 320
                && this.scaledHeight / (this.scaleFactor + 1) >= 240
        ) {
            this.scaleFactor++;
        }

        if (var2 && this.scaleFactor % 2 != 0 && this.scaleFactor != 1) {
            this.scaleFactor--;
        }

        this.scaledWidthD = (double)this.scaledWidth / this.scaleFactor;
        this.scaledHeightD = (double)this.scaledHeight / this.scaleFactor;
        this.scaledWidth = MathHelper.ceiling_double_int(this.scaledWidthD);
        this.scaledHeight = MathHelper.ceiling_double_int(this.scaledHeightD);
    }

    public int getScaledWidth() {
        return this.scaledWidth;
    }

    public int getScaledHeight() {
        return this.scaledHeight;
    }

    public double getScaledWidth_double() {
        return this.scaledWidthD;
    }

    public double getScaledHeight_double() {
        return this.scaledHeightD;
    }

    public int getScaleFactor() {
        return this.scaleFactor;
    }
}
