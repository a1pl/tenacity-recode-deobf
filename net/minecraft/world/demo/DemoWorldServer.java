package net.minecraft.world.demo;

import net.minecraft.profiler.Profiler;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldType;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.WorldInfo;

public class DemoWorldServer extends WorldServer {
    private static final long demoWorldSeed = "North Carolina".hashCode();
    public static final WorldSettings demoWorldSettings = new WorldSettings(
            demoWorldSeed, WorldSettings.GameType.SURVIVAL, true, false, WorldType.DEFAULT
        )
        .enableBonusChest();

    public DemoWorldServer(MinecraftServer par0, ISaveHandler par1, WorldInfo par2, int par3, Profiler par4) {
        super(par0, par1, par2, par3, par4);
        this.worldInfo.populateFromWorldSettings(demoWorldSettings);
    }
}
