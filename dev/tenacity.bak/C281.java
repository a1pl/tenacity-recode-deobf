package dev.tenacity;

public class C281 extends C148 {
    float easeAmount;
    float smooth;
    boolean reallyElastic;

    public C281(int par0, double par1, float par2, float par3, boolean par4) {
        super(par0, par1);
        this.easeAmount = par3;
        this.smooth = (float)par4;
        this.reallyElastic = par41;
    }

    public C281(int par0, double par1, float par2, float par3, boolean par4, C155 par5) {
        super(par0, par1, par51);
        this.easeAmount = par3;
        this.smooth = (float)par4;
        this.reallyElastic = (boolean)par5;
    }

    @Override
    protected double getEquation(double par0) {
        par0 = Math.pow(par0, this.smooth);
        double var3 = this.easeAmount * 0.1F;
        return Math.pow(2.0, -10.0 * (this.reallyElastic ? Math.sqrt(par0) : par0))
                * Math.sin((par0 - var3 / 4.0) * ((Math.PI * 2) / var3))
            + 1.0;
    }
}
