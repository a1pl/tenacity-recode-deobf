package dev.tenacity;

public abstract class C148 {
    public C313 timerUtil = new C313();
    protected int duration;
    protected double endPoint;
    protected C155 direction;

    public C148(int par0, double par1) {
        this(par0, par1, C155.FORWARDS);
    }

    public C148(int par0, double par1, C155 par2) {
        this.duration = par0;
        this.endPoint = par1;
        this.direction = par2;
    }

    public boolean finished(C155 par0) {
        return this.isDone() && this.direction.equals(par0);
    }

    public double getLinearOutput() {
        return 1.0 - (double)this.timerUtil.getTime() / this.duration * this.endPoint;
    }

    public double getEndPoint() {
        return this.endPoint;
    }

    public void setEndPoint(double par0) {
        this.endPoint = par0;
    }

    public void reset() {
        this.timerUtil.reset();
    }

    public boolean isDone() {
        return this.timerUtil.hasTimeElapsed(this.duration);
    }

    public void changeDirection() {
        this.setDirection(this.direction.opposite());
    }

    public C155 getDirection() {
        return this.direction;
    }

    public C148 setDirection(C155 par0) {
        if (this.direction != par0) {
            this.direction = par0;
            this.timerUtil
                .setTime(
                    System.currentTimeMillis() - (this.duration - Math.min(this.duration, this.timerUtil.getTime()))
                );
        }

        return this;
    }

    public void setDuration(int par0) {
        this.duration = par0;
    }

    protected boolean correctOutput() {
        return false;
    }

    public Double getOutput() {
        if (this.direction.forwards()) {
            return this.isDone()
                ? this.endPoint
                : this.getEquation((double)this.timerUtil.getTime() / this.duration) * this.endPoint;
        } else if (this.isDone()) {
            return 0.0;
        } else if (this.correctOutput()) {
            double var1 = Math.min(this.duration, Math.max(0L, this.duration - this.timerUtil.getTime()));
            return this.getEquation(var1 / this.duration) * this.endPoint;
        } else {
            return (1.0 - this.getEquation((double)this.timerUtil.getTime() / this.duration)) * this.endPoint;
        }
    }

    protected abstract double getEquation(double par0);
}
