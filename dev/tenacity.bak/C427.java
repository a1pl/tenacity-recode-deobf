package dev.tenacity;

public class C427 {
    public static boolean isHovering(float par0, float par1, float par2, float par3, int par4, int par5) {
        return par4 >= par0 && par5 >= par1 && par4 < par0 + par2 && par5 < par1 + par3;
    }
}
