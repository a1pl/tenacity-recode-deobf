package net.minecraft.profiler;

public interface IPlayerUsage {
    void addServerStatsToSnooper(PlayerUsageSnooper par0);

    void addServerTypeToSnooper(PlayerUsageSnooper par0);

    boolean isSnooperEnabled();
}
