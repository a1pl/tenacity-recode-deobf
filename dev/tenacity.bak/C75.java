package dev.tenacity;

public class C75 extends C148 {
    public C75(int par0, double par1) {
        super(par0, par1);
    }

    public C75(int par0, double par1, C155 par2) {
        super(par0, par1, par2);
    }

    @Override
    protected double getEquation(double par0) {
        return par0 < 0.5 ? 2.0 * Math.pow(par0, 2.0) : 1.0 - Math.pow(-2.0 * par0 + 2.0, 2.0) / 2.0;
    }
}
