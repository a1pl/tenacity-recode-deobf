package net.optifine;

import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.BlockPos;
import net.minecraft.world.biome.BiomeGenBase;

public class RandomEntity implements IRandomEntity {
    private Entity entity;

    @Override
    public int getId() {
        UUID var1 = this.entity.getUniqueID();
        long var2 = var1.getLeastSignificantBits();
        return (int)(var2 & 2147483647L);
    }

    @Override
    public BlockPos getSpawnPosition() {
        return this.entity.getDataWatcher().spawnPosition;
    }

    @Override
    public BiomeGenBase getSpawnBiome() {
        return this.entity.getDataWatcher().spawnBiome;
    }

    @Override
    public String getName() {
        return this.entity.hasCustomName() ? this.entity.getCustomNameTag() : null;
    }

    @Override
    public int getHealth() {
        if (!(this.entity instanceof EntityLiving)) {
            return 0;
        }

        EntityLiving var1 = (EntityLiving)this.entity;
        return (int)var1.getHealth();
    }

    @Override
    public int getMaxHealth() {
        if (!(this.entity instanceof EntityLiving)) {
            return 0;
        }

        EntityLiving var1 = (EntityLiving)this.entity;
        return (int)var1.getMaxHealth();
    }

    public Entity getEntity() {
        return this.entity;
    }

    public void setEntity(Entity par0) {
        this.entity = par0;
    }
}
