package dev.tenacity;

public class C326 extends C148 {
    public C326(int par0, double par1) {
        super(par0, par1);
    }

    public C326(int par0, double par1, C155 par2) {
        super(par0, par1, par2);
    }

    @Override
    protected double getEquation(double par0) {
        return 1.0 - (par0 - 1.0) * (par0 - 1.0);
    }
}
