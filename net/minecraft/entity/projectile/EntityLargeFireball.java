package net.minecraft.entity.projectile;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class EntityLargeFireball extends EntityFireball {
    public int explosionPower = 1;

    public EntityLargeFireball(World par0) {
        super(par0);
    }

    public EntityLargeFireball(World par0, double par1, double par2, double par3, double par4, double par5, double par6) {
        super(par0, par1, par3, par5, par4, par5, par6);
    }

    public EntityLargeFireball(World par0, EntityLivingBase par1, double par2, double par3, double par4) {
        super(par0, par1, par2, par4, par4);
    }

    @Override
    protected void onImpact(MovingObjectPosition par0) {
        if (!this.worldObj.isRemote) {
            if (par0.entityHit != null) {
                par0.entityHit.attackEntityFrom(DamageSource.causeFireballDamage(this, this.shootingEntity), 6.0F);
                this.applyEnchantments(this.shootingEntity, par0.entityHit);
            }

            boolean var2 = this.worldObj.getGameRules().getBoolean("mobGriefing");
            this.worldObj.newExplosion((Entity)null, this.posX, this.posY, this.posZ, this.explosionPower, var2, var2);
            this.setDead();
        }
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        super.writeEntityToNBT(par0);
        par0.setInteger("ExplosionPower", this.explosionPower);
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        super.readEntityFromNBT(par0);
        if (par0.hasKey("ExplosionPower", 99)) {
            this.explosionPower = par0.getInteger("ExplosionPower");
        }
    }
}
