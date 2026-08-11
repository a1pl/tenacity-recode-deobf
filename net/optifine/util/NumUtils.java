package net.optifine.util;

public class NumUtils {
    public static float limit(float par0, float par1, float par2) {
        return par0 < par1 ? par1 : (par0 > par2 ? par2 : par0);
    }

    public static int mod(int par0, int par1) {
        int var2 = par0 % par1;
        if (var2 < 0) {
            var2 += par1;
        }

        return var2;
    }
}
