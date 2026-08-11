package net.minecraft.world;

public class ColorizerFoliage {
    private static int[] foliageBuffer = new int[65536];

    public static void setFoliageBiomeColorizer(int[] par0) {
        foliageBuffer = par0;
    }

    public static int getFoliageColor(double par0, double par1) {
        par1 *= par0;
        int var4 = (int)((1.0 - par0) * 255.0);
        int var5 = (int)((1.0 - par1) * 255.0);
        return foliageBuffer[var5 << 8 | var4];
    }

    public static int getFoliageColorPine() {
        return 6396257;
    }

    public static int getFoliageColorBirch() {
        return 8431445;
    }

    public static int getFoliageColorBasic() {
        return 4764952;
    }
}
