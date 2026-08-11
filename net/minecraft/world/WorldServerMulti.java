package net.minecraft.world;

import net.minecraft.profiler.Profiler;
import net.minecraft.server.MinecraftServer;
import net.minecraft.village.VillageCollection;
import net.minecraft.world.border.IBorderListener;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.storage.DerivedWorldInfo;
import net.minecraft.world.storage.ISaveHandler;

public class WorldServerMulti extends WorldServer {
    private WorldServer delegate;

    public WorldServerMulti(MinecraftServer par0, ISaveHandler par1, int par2, WorldServer par3, Profiler par4) {
        super(par0, par1, new DerivedWorldInfo(par3.getWorldInfo()), par2, par4);
        this.delegate = par3;
        par3.getWorldBorder().addListener(new IBorderListener() {
            @Override
            public void onSizeChanged(WorldBorder par0, double par1x) {
                WorldServerMulti.this.getWorldBorder().setTransition(par1x);
            }

            @Override
            public void onTransitionStarted(WorldBorder par0, double par1x, double par3x, long par3) {
                WorldServerMulti.this.getWorldBorder().setTransition(par1x, (double)par3x, par3);
            }

            @Override
            public void onCenterChanged(WorldBorder par0, double par1x, double par2x) {
                WorldServerMulti.this.getWorldBorder().setCenter(par1x, par2x);
            }

            @Override
            public void onWarningTimeChanged(WorldBorder par0, int par1x) {
                WorldServerMulti.this.getWorldBorder().setWarningTime(par1x);
            }

            @Override
            public void onWarningDistanceChanged(WorldBorder par0, int par1x) {
                WorldServerMulti.this.getWorldBorder().setWarningDistance(par1x);
            }

            @Override
            public void onDamageAmountChanged(WorldBorder par0, double par1x) {
                WorldServerMulti.this.getWorldBorder().setDamageAmount(par1x);
            }

            @Override
            public void onDamageBufferChanged(WorldBorder par0, double par1x) {
                WorldServerMulti.this.getWorldBorder().setDamageBuffer(par1x);
            }
        });
    }

    @Override
    protected void saveLevel() throws MinecraftException {
    }

    @Override
    public World init() {
        this.mapStorage = this.delegate.getMapStorage();
        this.worldScoreboard = this.delegate.getScoreboard();
        String var1 = VillageCollection.fileNameForProvider(this.provider);
        VillageCollection var2 = (VillageCollection)this.mapStorage.loadData(VillageCollection.class, var1);
        if (var2 == null) {
            this.villageCollectionObj = new VillageCollection(this);
            this.mapStorage.setData(var1, this.villageCollectionObj);
        } else {
            this.villageCollectionObj = var2;
            this.villageCollectionObj.setWorldsForAll(this);
        }

        return this;
    }
}
