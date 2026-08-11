package net.minecraft.entity.ai;

import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class EntityAIBeg extends EntityAIBase {
    private EntityWolf theWolf;
    private EntityPlayer thePlayer;
    private World worldObject;
    private float minPlayerDistance;
    private int timeoutCounter;

    public EntityAIBeg(EntityWolf par0, float par1) {
        this.theWolf = par0;
        this.worldObject = par0.worldObj;
        this.minPlayerDistance = par1;
        this.setMutexBits(2);
    }

    @Override
    public boolean shouldExecute() {
        this.thePlayer = this.worldObject.getClosestPlayerToEntity(this.theWolf, this.minPlayerDistance);
        return this.thePlayer == null ? false : this.hasPlayerGotBoneInHand(this.thePlayer);
    }

    @Override
    public boolean continueExecuting() {
        return !this.thePlayer.isEntityAlive()
            ? false
            : (
                this.theWolf.getDistanceSqToEntity(this.thePlayer) > this.minPlayerDistance * this.minPlayerDistance
                    ? false
                    : this.timeoutCounter > 0 && this.hasPlayerGotBoneInHand(this.thePlayer)
            );
    }

    @Override
    public void startExecuting() {
        this.theWolf.setBegging(true);
        this.timeoutCounter = 40 + this.theWolf.getRNG().nextInt(40);
    }

    @Override
    public void resetTask() {
        this.theWolf.setBegging(false);
        this.thePlayer = null;
    }

    @Override
    public void updateTask() {
        this.theWolf
            .getLookHelper()
            .setLookPosition(
                this.thePlayer.posX,
                this.thePlayer.posY + this.thePlayer.getEyeHeight(),
                this.thePlayer.posZ,
                10.0F,
                this.theWolf.getVerticalFaceSpeed()
            );
        this.timeoutCounter--;
    }

    private boolean hasPlayerGotBoneInHand(EntityPlayer par0) {
        ItemStack var2 = par0.inventory.getCurrentItem();
        return var2 == null
            ? false
            : (!this.theWolf.isTamed() && var2.getItem() == Items.bone ? true : this.theWolf.isBreedingItem(var2));
    }
}
