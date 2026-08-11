package net.minecraft.entity.ai;

import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;

public class EntityAITradePlayer extends EntityAIBase {
    private EntityVillager villager;

    public EntityAITradePlayer(EntityVillager par0) {
        this.villager = par0;
        this.setMutexBits(5);
    }

    @Override
    public boolean shouldExecute() {
        if (!this.villager.isEntityAlive()) {
            return false;
        }

        if (this.villager.isInWater()) {
            return false;
        }

        if (!this.villager.onGround) {
            return false;
        }

        if (this.villager.velocityChanged) {
            return false;
        }

        EntityPlayer var1 = this.villager.getCustomer();
        return var1 == null
            ? false
            : (this.villager.getDistanceSqToEntity(var1) > 16.0 ? false : var1.openContainer instanceof Container);
    }

    @Override
    public void startExecuting() {
        this.villager.getNavigator().clearPathEntity();
    }

    @Override
    public void resetTask() {
        this.villager.setCustomer((EntityPlayer)null);
    }
}
