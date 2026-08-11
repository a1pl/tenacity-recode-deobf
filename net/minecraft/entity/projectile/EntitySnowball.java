package net.minecraft.entity.projectile;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class EntitySnowball extends EntityThrowable {
    public EntitySnowball(World par0) {
        super(par0);
    }

    public EntitySnowball(World par0, EntityLivingBase par1) {
        super(par0, par1);
    }

    public EntitySnowball(World par0, double par1, double par2, double par3) {
        super(par0, par1, par3, par3);
    }

    @Override
    protected void onImpact(MovingObjectPosition par0) {
        if (par0.entityHit != null) {
            byte var2 = 0;
            if (par0.entityHit instanceof EntityBlaze) {
                var2 = 3;
            }

            par0.entityHit.attackEntityFrom(DamageSource.causeThrownDamage(this, this.getThrower()), var2);
        }

        for (int var3 = 0; var3 < 8; var3++) {
            this.worldObj.spawnParticle(EnumParticleTypes.SNOWBALL, this.posX, this.posY, this.posZ, 0.0, 0.0, 0.0);
        }

        if (!this.worldObj.isRemote) {
            this.setDead();
        }
    }
}
