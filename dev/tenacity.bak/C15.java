package dev.tenacity;

public class C15 extends C148 {
    public C15(int par0, double par1) {
        super(par0, par1);
    }

    public C15(int par0, double par1, C155 par2) {
        super(par0, par1, par2);
    }

    @Override
    protected boolean correctOutput() {
        return true;
    }

    @Override
    protected double getEquation(double par0) {
        return Math.sin(par0 * (Math.PI / 2));
    }
}
