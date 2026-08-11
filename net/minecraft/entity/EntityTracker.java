package net.minecraft.entity;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Set;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.entity.item.EntityEnderEye;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.entity.item.EntityExpBottle;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.item.EntityFireworkRocket;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.IAnimals;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityEgg;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.network.Packet;
import net.minecraft.util.IntHashMap;
import net.minecraft.util.ReportedException;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EntityTracker {
    private static final Logger logger = LogManager.getLogger();
    private final WorldServer theWorld;
    private final Set<EntityTrackerEntry> trackedEntities = Sets.newHashSet();
    private final IntHashMap<EntityTrackerEntry> trackedEntityHashTable = new IntHashMap<>();
    private final int maxTrackingDistanceThreshold;

    public EntityTracker(WorldServer par0) {
        this.theWorld = par0;
        this.maxTrackingDistanceThreshold = par0.getMinecraftServer().getConfigurationManager().getEntityViewDistance();
    }

    public void trackEntity(Entity par0) {
        if (par0 instanceof EntityPlayerMP) {
            this.trackEntity(par0, 512, 2);
            EntityPlayerMP var2 = (EntityPlayerMP)par0;

            for (EntityTrackerEntry var4 : this.trackedEntities) {
                if (var4.trackedEntity != var2) {
                    var4.updatePlayerEntity(var2);
                }
            }
        } else if (par0 instanceof EntityFishHook) {
            this.addEntityToTracker(par0, 64, 5, true);
        } else if (par0 instanceof EntityArrow) {
            this.addEntityToTracker(par0, 64, 20, false);
        } else if (par0 instanceof EntitySmallFireball) {
            this.addEntityToTracker(par0, 64, 10, false);
        } else if (par0 instanceof EntityFireball) {
            this.addEntityToTracker(par0, 64, 10, false);
        } else if (par0 instanceof EntitySnowball) {
            this.addEntityToTracker(par0, 64, 10, true);
        } else if (par0 instanceof EntityEnderPearl) {
            this.addEntityToTracker(par0, 64, 10, true);
        } else if (par0 instanceof EntityEnderEye) {
            this.addEntityToTracker(par0, 64, 4, true);
        } else if (par0 instanceof EntityEgg) {
            this.addEntityToTracker(par0, 64, 10, true);
        } else if (par0 instanceof EntityPotion) {
            this.addEntityToTracker(par0, 64, 10, true);
        } else if (par0 instanceof EntityExpBottle) {
            this.addEntityToTracker(par0, 64, 10, true);
        } else if (par0 instanceof EntityFireworkRocket) {
            this.addEntityToTracker(par0, 64, 10, true);
        } else if (par0 instanceof EntityItem) {
            this.addEntityToTracker(par0, 64, 20, true);
        } else if (par0 instanceof EntityMinecart) {
            this.addEntityToTracker(par0, 80, 3, true);
        } else if (par0 instanceof EntityBoat) {
            this.addEntityToTracker(par0, 80, 3, true);
        } else if (par0 instanceof EntitySquid) {
            this.addEntityToTracker(par0, 64, 3, true);
        } else if (par0 instanceof EntityWither) {
            this.addEntityToTracker(par0, 80, 3, false);
        } else if (par0 instanceof EntityBat) {
            this.addEntityToTracker(par0, 80, 3, false);
        } else if (par0 instanceof EntityDragon) {
            this.addEntityToTracker(par0, 160, 3, true);
        } else if (par0 instanceof IAnimals) {
            this.addEntityToTracker(par0, 80, 3, true);
        } else if (par0 instanceof EntityTNTPrimed) {
            this.addEntityToTracker(par0, 160, 10, true);
        } else if (par0 instanceof EntityFallingBlock) {
            this.addEntityToTracker(par0, 160, 20, true);
        } else if (par0 instanceof EntityHanging) {
            this.addEntityToTracker(par0, 160, Integer.MAX_VALUE, false);
        } else if (par0 instanceof EntityArmorStand) {
            this.addEntityToTracker(par0, 160, 3, true);
        } else if (par0 instanceof EntityXPOrb) {
            this.addEntityToTracker(par0, 160, 20, true);
        } else if (par0 instanceof EntityEnderCrystal) {
            this.addEntityToTracker(par0, 256, Integer.MAX_VALUE, false);
        }
    }

    public void trackEntity(Entity par0, int par1, int par2) {
        this.addEntityToTracker(par0, par1, par2, false);
    }

    public void addEntityToTracker(Entity par0, int par1, int par2, boolean par3) {
        if (par1 > this.maxTrackingDistanceThreshold) {
            par1 = this.maxTrackingDistanceThreshold;
        }

        try {
            if (this.trackedEntityHashTable.containsItem(par0.getEntityId())) {
                throw new IllegalStateException("Entity is already tracked!");
            }

            EntityTrackerEntry var5 = new EntityTrackerEntry(par0, par1, par2, par3);
            this.trackedEntities.add(var5);
            this.trackedEntityHashTable.addKey(par0.getEntityId(), var5);
            var5.updatePlayerEntities(this.theWorld.playerEntities);
        } catch (Throwable var11) {
            CrashReport var6 = CrashReport.makeCrashReport(var11, "Adding entity to track");
            CrashReportCategory var7 = var6.makeCategory("Entity To Track");
            var7.addCrashSection("Tracking range", par1 + " blocks");
            var7.addCrashSectionCallable("Update interval", () -> {
                String var1 = "Once per " + par2 + " ticks";
                if (par2 == Integer.MAX_VALUE) {
                    var1 = "Maximum (" + var1 + ")";
                }

                return var1;
            });
            par0.addEntityCrashInfo(var7);
            CrashReportCategory var8 = var6.makeCategory("Entity That Is Already Tracked");
            this.trackedEntityHashTable.lookup(par0.getEntityId()).trackedEntity.addEntityCrashInfo(var8);

            try {
                throw new ReportedException(var6);
            } catch (ReportedException var10) {
                logger.error("\"Silently\" catching entity tracking error.", var10);
            }
        }
    }

    public void untrackEntity(Entity par0) {
        if (par0 instanceof EntityPlayerMP) {
            EntityPlayerMP var2 = (EntityPlayerMP)par0;

            for (EntityTrackerEntry var4 : this.trackedEntities) {
                var4.removeFromTrackedPlayers(var2);
            }
        }

        EntityTrackerEntry var5 = this.trackedEntityHashTable.removeObject(par0.getEntityId());
        if (var5 != null) {
            this.trackedEntities.remove(var5);
            var5.sendDestroyEntityPacketToTrackedPlayers();
        }
    }

    public void updateTrackedEntities() {
        ArrayList var1 = Lists.newArrayList();

        for (EntityTrackerEntry var3 : this.trackedEntities) {
            var3.updatePlayerList(this.theWorld.playerEntities);
            if (var3.playerEntitiesUpdated && var3.trackedEntity instanceof EntityPlayerMP) {
                var1.add((EntityPlayerMP)var3.trackedEntity);
            }
        }

        for (EntityPlayerMP var7 : var1) {
            for (EntityTrackerEntry var5 : this.trackedEntities) {
                if (var5.trackedEntity != var7) {
                    var5.updatePlayerEntity(var7);
                }
            }
        }
    }

    public void func_180245_a(EntityPlayerMP par0) {
        for (EntityTrackerEntry var3 : this.trackedEntities) {
            if (var3.trackedEntity == par0) {
                var3.updatePlayerEntities(this.theWorld.playerEntities);
            } else {
                var3.updatePlayerEntity(par0);
            }
        }
    }

    public void sendToAllTrackingEntity(Entity par0, Packet par1) {
        EntityTrackerEntry var3 = this.trackedEntityHashTable.lookup(par0.getEntityId());
        if (var3 != null) {
            var3.sendPacketToTrackedPlayers(par1);
        }
    }

    public void func_151248_b(Entity par0, Packet par1) {
        EntityTrackerEntry var3 = this.trackedEntityHashTable.lookup(par0.getEntityId());
        if (var3 != null) {
            var3.func_151261_b(par1);
        }
    }

    public void removePlayerFromTrackers(EntityPlayerMP par0) {
        for (EntityTrackerEntry var3 : this.trackedEntities) {
            var3.removeTrackedPlayerSymmetric(par0);
        }
    }

    public void func_85172_a(EntityPlayerMP par0, Chunk par1) {
        for (EntityTrackerEntry var4 : this.trackedEntities) {
            if (var4.trackedEntity != par0
                && var4.trackedEntity.chunkCoordX == par1.xPosition
                && var4.trackedEntity.chunkCoordZ == par1.zPosition) {
                var4.updatePlayerEntity(par0);
            }
        }
    }
}
