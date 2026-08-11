package net.optifine;

import net.minecraft.src.Config;
import net.minecraft.util.Vec3;

public class CustomColorFader {
    private Vec3 color = null;
    private long timeUpdate = System.currentTimeMillis();

    public Vec3 getColor(double par0, double par1, double par2) {
        if (this.color == null) {
            this.color = new Vec3(par0, par2, par2);
            return this.color;
        }

        long var7 = System.currentTimeMillis();
        long var9 = var7 - this.timeUpdate;
        if (var9 == 0L) {
            return this.color;
        }

        this.timeUpdate = var7;
        if (Math.abs(par0 - this.color.xCoord) < 0.004
            && Math.abs(par2 - this.color.yCoord) < 0.004
            && Math.abs(par2 - this.color.zCoord) < 0.004) {
            return this.color;
        }

        double var11 = var9 * 0.001;
        var11 = Config.limit(var11, 0.0, 1.0);
        double var13 = par0 - this.color.xCoord;
        double var15 = par2 - this.color.yCoord;
        double var17 = par2 - this.color.zCoord;
        double var19 = this.color.xCoord + var13 * var11;
        double var21 = this.color.yCoord + var15 * var11;
        double var23 = this.color.zCoord + var17 * var11;
        this.color = new Vec3(var19, var21, var23);
        return this.color;
    }
}
