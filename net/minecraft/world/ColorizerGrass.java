package net.minecraft.world;

public class ColorizerGrass {
    private static int[] grassBuffer = new int[65536];

    public static void setGrassBiomeColorizer(int[] par0) {
        grassBuffer = par0;
    }

    public static int getGrassColor(double par0, double par1) {
        par1 *= par0;
        int var4 = (int)((1.0 - par0) * 255.0);
        int var5 = (int)((1.0 - par1) * 255.0);
        int var6 = var5 << 8 | var4;
        return var6 > grassBuffer.length ? -65281 : grassBuffer[var6];
    }
}
