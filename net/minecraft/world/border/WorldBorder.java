package net.minecraft.world.border;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.world.ChunkCoordIntPair;

public class WorldBorder {
    private final List<IBorderListener> listeners = Lists.newArrayList();
    private double centerX = 0.0;
    private double centerZ = 0.0;
    private double startDiameter = 6.0E7;
    private double endDiameter = this.startDiameter;
    private long endTime;
    private long startTime;
    private int worldSize = 29999984;
    private double damageAmount = 0.2;
    private double damageBuffer = 5.0;
    private int warningTime = 15;
    private int warningDistance = 5;

    public boolean contains(BlockPos par0) {
        return par0.getX() + 1 > this.minX()
            && par0.getX() < this.maxX()
            && par0.getZ() + 1 > this.minZ()
            && par0.getZ() < this.maxZ();
    }

    public boolean contains(ChunkCoordIntPair par0) {
        return par0.getXEnd() > this.minX()
            && par0.getXStart() < this.maxX()
            && par0.getZEnd() > this.minZ()
            && par0.getZStart() < this.maxZ();
    }

    public boolean contains(AxisAlignedBB par0) {
        return par0.maxX > this.minX() && par0.minX < this.maxX() && par0.maxZ > this.minZ() && par0.minZ < this.maxZ();
    }

    public double getClosestDistance(Entity par0) {
        return this.getClosestDistance(par0.posX, par0.posZ);
    }

    public double getClosestDistance(double par0, double par1) {
        double var5 = par1 - this.minZ();
        double var7 = this.maxZ() - par1;
        double var9 = par0 - this.minX();
        double var11 = this.maxX() - par0;
        double var13 = Math.min(var9, var11);
        var13 = Math.min(var13, var5);
        return Math.min(var13, var7);
    }

    public EnumBorderStatus getStatus() {
        return this.endDiameter < this.startDiameter
            ? EnumBorderStatus.SHRINKING
            : (this.endDiameter > this.startDiameter ? EnumBorderStatus.GROWING : EnumBorderStatus.STATIONARY);
    }

    public double minX() {
        double var1 = this.getCenterX() - this.getDiameter() / 2.0;
        if (var1 < -this.worldSize) {
            var1 = -this.worldSize;
        }

        return var1;
    }

    public double minZ() {
        double var1 = this.getCenterZ() - this.getDiameter() / 2.0;
        if (var1 < -this.worldSize) {
            var1 = -this.worldSize;
        }

        return var1;
    }

    public double maxX() {
        double var1 = this.getCenterX() + this.getDiameter() / 2.0;
        if (var1 > this.worldSize) {
            var1 = this.worldSize;
        }

        return var1;
    }

    public double maxZ() {
        double var1 = this.getCenterZ() + this.getDiameter() / 2.0;
        if (var1 > this.worldSize) {
            var1 = this.worldSize;
        }

        return var1;
    }

    public double getCenterX() {
        return this.centerX;
    }

    public double getCenterZ() {
        return this.centerZ;
    }

    public void setCenter(double par0, double par1) {
        this.centerX = par0;
        this.centerZ = par1;

        for (IBorderListener var6 : this.getListeners()) {
            var6.onCenterChanged(this, par0, par1);
        }
    }

    public double getDiameter() {
        if (this.getStatus() != EnumBorderStatus.STATIONARY) {
            double var1 = (float)(System.currentTimeMillis() - this.startTime) / (float)(this.endTime - this.startTime);
            if (var1 < 1.0) {
                return this.startDiameter + (this.endDiameter - this.startDiameter) * var1;
            }

            this.setTransition(this.endDiameter);
        }

        return this.startDiameter;
    }

    public long getTimeUntilTarget() {
        return this.getStatus() != EnumBorderStatus.STATIONARY ? this.endTime - System.currentTimeMillis() : 0L;
    }

    public double getTargetSize() {
        return this.endDiameter;
    }

    public void setTransition(double par0) {
        this.startDiameter = par0;
        this.endDiameter = par0;
        this.endTime = System.currentTimeMillis();
        this.startTime = this.endTime;

        for (IBorderListener var4 : this.getListeners()) {
            var4.onSizeChanged(this, par0);
        }
    }

    public void setTransition(double par0, double par1, long par2) {
        this.startDiameter = par0;
        this.endDiameter = (double)par2;
        this.startTime = System.currentTimeMillis();
        this.endTime = this.startTime + par2;

        for (IBorderListener var8 : this.getListeners()) {
            var8.onTransitionStarted(this, par0, (double)par2, par2);
        }
    }

    protected List<IBorderListener> getListeners() {
        return Lists.newArrayList(this.listeners);
    }

    public void addListener(IBorderListener par0) {
        this.listeners.add(par0);
    }

    public void setSize(int par0) {
        this.worldSize = par0;
    }

    public int getSize() {
        return this.worldSize;
    }

    public double getDamageBuffer() {
        return this.damageBuffer;
    }

    public void setDamageBuffer(double par0) {
        this.damageBuffer = par0;

        for (IBorderListener var4 : this.getListeners()) {
            var4.onDamageBufferChanged(this, par0);
        }
    }

    public double getDamageAmount() {
        return this.damageAmount;
    }

    public void setDamageAmount(double par0) {
        this.damageAmount = par0;

        for (IBorderListener var4 : this.getListeners()) {
            var4.onDamageAmountChanged(this, par0);
        }
    }

    public double getResizeSpeed() {
        return this.endTime == this.startTime
            ? 0.0
            : Math.abs(this.startDiameter - this.endDiameter) / (this.endTime - this.startTime);
    }

    public int getWarningTime() {
        return this.warningTime;
    }

    public void setWarningTime(int par0) {
        this.warningTime = par0;

        for (IBorderListener var3 : this.getListeners()) {
            var3.onWarningTimeChanged(this, par0);
        }
    }

    public int getWarningDistance() {
        return this.warningDistance;
    }

    public void setWarningDistance(int par0) {
        this.warningDistance = par0;

        for (IBorderListener var3 : this.getListeners()) {
            var3.onWarningDistanceChanged(this, par0);
        }
    }
}
