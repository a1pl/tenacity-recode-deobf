package net.minecraft.entity.passive;

import java.util.UUID;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityOwnable;
import net.minecraft.entity.ai.EntityAISit;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.scoreboard.Team;
import net.minecraft.server.management.PreYggdrasilConverter;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;

public abstract class EntityTameable extends EntityAnimal implements IEntityOwnable {
    protected EntityAISit aiSit = new EntityAISit(this);

    public EntityTameable(World par0) {
        super(par0);
        this.setupTamedAI();
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(16, (byte)0);
        this.dataWatcher.addObject(17, "");
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        super.writeEntityToNBT(par0);
        if (this.getOwnerId() == null) {
            par0.setString("OwnerUUID", "");
        } else {
            par0.setString("OwnerUUID", this.getOwnerId());
        }

        par0.setBoolean("Sitting", this.isSitting());
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        super.readEntityFromNBT(par0);
        String var2 = "";
        if (par0.hasKey("OwnerUUID", 8)) {
            var2 = par0.getString("OwnerUUID");
        } else {
            String var3 = par0.getString("Owner");
            var2 = PreYggdrasilConverter.getStringUUIDFromName(var3);
        }

        if (var2.length() > 0) {
            this.setOwnerId(var2);
            this.setTamed(true);
        }

        this.aiSit.setSitting(par0.getBoolean("Sitting"));
        this.setSitting(par0.getBoolean("Sitting"));
    }

    protected void playTameEffect(boolean par0) {
        EnumParticleTypes var2 = EnumParticleTypes.HEART;
        if (!par0) {
            var2 = EnumParticleTypes.SMOKE_NORMAL;
        }

        for (int var3 = 0; var3 < 7; var3++) {
            double var4 = this.rand.nextGaussian() * 0.02;
            double var6 = this.rand.nextGaussian() * 0.02;
            double var8 = this.rand.nextGaussian() * 0.02;
            this.worldObj
                .spawnParticle(
                    var2,
                    this.posX + this.rand.nextFloat() * this.width * 2.0F - this.width,
                    this.posY + 0.5 + this.rand.nextFloat() * this.height,
                    this.posZ + this.rand.nextFloat() * this.width * 2.0F - this.width,
                    var4,
                    var6,
                    var8
                );
        }
    }

    @Override
    public void handleStatusUpdate(byte par0) {
        if (par0 == 7) {
            this.playTameEffect(true);
        } else if (par0 == 6) {
            this.playTameEffect(false);
        } else {
            super.handleStatusUpdate(par0);
        }
    }

    public boolean isTamed() {
        return (this.dataWatcher.getWatchableObjectByte(16) & 4) != 0;
    }

    public void setTamed(boolean par0) {
        byte var2 = this.dataWatcher.getWatchableObjectByte(16);
        if (par0) {
            this.dataWatcher.updateObject(16, (byte)(var2 | 4));
        } else {
            this.dataWatcher.updateObject(16, (byte)(var2 & -5));
        }

        this.setupTamedAI();
    }

    protected void setupTamedAI() {
    }

    public boolean isSitting() {
        return (this.dataWatcher.getWatchableObjectByte(16) & 1) != 0;
    }

    public void setSitting(boolean par0) {
        byte var2 = this.dataWatcher.getWatchableObjectByte(16);
        if (par0) {
            this.dataWatcher.updateObject(16, (byte)(var2 | 1));
        } else {
            this.dataWatcher.updateObject(16, (byte)(var2 & -2));
        }
    }

    @Override
    public String getOwnerId() {
        return this.dataWatcher.getWatchableObjectString(17);
    }

    public void setOwnerId(String par0) {
        this.dataWatcher.updateObject(17, par0);
    }

    public EntityLivingBase getOwner() {
        try {
            UUID var1 = UUID.fromString(this.getOwnerId());
            return var1 == null ? null : this.worldObj.getPlayerEntityByUUID(var1);
        } catch (IllegalArgumentException var2) {
            return null;
        }
    }

    public boolean isOwner(EntityLivingBase par0) {
        return par0 == this.getOwner();
    }

    public EntityAISit getAISit() {
        return this.aiSit;
    }

    public boolean shouldAttackEntity(EntityLivingBase par0, EntityLivingBase par1) {
        return true;
    }

    @Override
    public Team getTeam() {
        if (this.isTamed()) {
            EntityLivingBase var1 = this.getOwner();
            if (var1 != null) {
                return var1.getTeam();
            }
        }

        return super.getTeam();
    }

    @Override
    public boolean isOnSameTeam(EntityLivingBase par0) {
        if (this.isTamed()) {
            EntityLivingBase var2 = this.getOwner();
            if (par0 == var2) {
                return true;
            }

            if (var2 != null) {
                return var2.isOnSameTeam(par0);
            }
        }

        return super.isOnSameTeam(par0);
    }

    @Override
    public void onDeath(DamageSource par0) {
        if (!this.worldObj.isRemote
            && this.worldObj.getGameRules().getBoolean("showDeathMessages")
            && this.hasCustomName()
            && this.getOwner() instanceof EntityPlayerMP) {
            ((EntityPlayerMP)this.getOwner()).addChatMessage(this.getCombatTracker().getDeathMessage());
        }

        super.onDeath(par0);
    }
}
