package dev.tenacity;

public class C44 extends C148 {
    private final float f242;

    public C44(int par0, double par1, float par2) {
        super(par0, par1);
        this.f242 = par2;
    }

    public C44(int par0, double par1, float par2, C155 par3) {
        super(par0, par1, par31);
        this.f242 = (float)par3;
    }

    @Override
    protected boolean correctOutput() {
        return true;
    }

    @Override
    protected double getEquation(double par0) {
        float var3 = this.f242 + 1.0F;
        return Math.max(0.0, 1.0 + var3 * Math.pow(par0 - 1.0, 3.0) + this.f242 * Math.pow(par0 - 1.0, 2.0));
    }
}
