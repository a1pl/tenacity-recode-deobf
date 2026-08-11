package net.minecraft.world.border;

public interface IBorderListener {
    void onSizeChanged(WorldBorder par0, double par1);

    void onTransitionStarted(WorldBorder par0, double par1, double par2, long par3);

    void onCenterChanged(WorldBorder par0, double par1, double par2);

    void onWarningTimeChanged(WorldBorder par0, int par1);

    void onWarningDistanceChanged(WorldBorder par0, int par1);

    void onDamageAmountChanged(WorldBorder par0, double par1);

    void onDamageBufferChanged(WorldBorder par0, double par1);
}
