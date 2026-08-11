package net.minecraft.util;

import net.minecraft.client.Minecraft;

public class Timer {
    float ticksPerSecond;
    private double lastHRTime;
    public int elapsedTicks;
    public float renderPartialTicks;
    public float timerSpeed = 1.0F;
    public float elapsedPartialTicks;
    private long lastSyncSysClock;
    private long lastSyncHRClock;
    private long counter;
    private double timeSyncAdjustment = 1.0;

    public Timer(float par0) {
        this.ticksPerSecond = par0;
        this.lastSyncSysClock = Minecraft.getSystemTime();
        this.lastSyncHRClock = System.nanoTime() / 1000000L;
    }

    public void updateTimer() {
        long var1 = Minecraft.getSystemTime();
        long var3 = var1 - this.lastSyncSysClock;
        long var5 = System.nanoTime() / 1000000L;
        double var7 = var5 / 1000.0;
        if (var3 <= 1000L && var3 >= 0L) {
            this.counter += var3;
            if (this.counter > 1000L) {
                long var9 = var5 - this.lastSyncHRClock;
                double var11 = (double)this.counter / var9;
                this.timeSyncAdjustment = this.timeSyncAdjustment + (var11 - this.timeSyncAdjustment) * 0.2F;
                this.lastSyncHRClock = var5;
                this.counter = 0L;
            }

            if (this.counter < 0L) {
                this.lastSyncHRClock = var5;
            }
        } else {
            this.lastHRTime = var7;
        }

        this.lastSyncSysClock = var1;
        double var13 = (var7 - this.lastHRTime) * this.timeSyncAdjustment;
        this.lastHRTime = var7;
        var13 = MathHelper.clamp_double(var13, 0.0, 1.0);
        this.elapsedPartialTicks = (float)(this.elapsedPartialTicks + var13 * this.timerSpeed * this.ticksPerSecond);
        this.elapsedTicks = (int)this.elapsedPartialTicks;
        this.elapsedPartialTicks = this.elapsedPartialTicks - this.elapsedTicks;
        if (this.elapsedTicks > 10) {
            this.elapsedTicks = 10;
        }

        this.renderPartialTicks = this.elapsedPartialTicks;
    }
}
