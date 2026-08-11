package net.minecraft.entity.boss;

public final class BossStatus {
    public static float healthScale;
    public static int statusBarTime;
    public static String bossName;
    public static boolean hasColorModifier;

    public static void setBossStatus(IBossDisplayData par0, boolean par1) {
        healthScale = par0.getHealth() / par0.getMaxHealth();
        statusBarTime = 100;
        bossName = par0.getDisplayName().getFormattedText();
        hasColorModifier = par1;
    }
}
