package net.minecraft.entity.projectile;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class EntityEgg extends EntityThrowable {
    public EntityEgg(World par0) {
        super(par0);
    }

    public EntityEgg(World par0, EntityLivingBase par1) {
        super(par0, par1);
    }

    public EntityEgg(World par0, double par1, double par2, double par3) {
        super(par0, par1, par3, par3);
    }

    @Override
    protected void onImpact(MovingObjectPosition par0) {
        if (par0.entityHit != null) {
            par0.entityHit.attackEntityFrom(DamageSource.causeThrownDamage(this, this.getThrower()), 0.0F);
        }

        if (!this.worldObj.isRemote && this.rand.nextInt(8) == 0) {
            byte var2 = 1;
            if (this.rand.nextInt(32) == 0) {
                var2 = 4;
            }

            for (int var3 = 0; var3 < var2; var3++) {
                EntityChicken var4 = new EntityChicken(this.worldObj);
                var4.setGrowingAge(-24000);
                var4.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0F);
                this.worldObj.spawnEntityInWorld(var4);
            }
        }

        double var5 = 0.08;

        for (int var6 = 0; var6 < 8; var6++) {
            this.worldObj
                .spawnParticle(
                    EnumParticleTypes.ITEM_CRACK,
                    this.posX,
                    this.posY,
                    this.posZ,
                    (this.rand.nextFloat() - 0.5) * 0.08,
                    (this.rand.nextFloat() - 0.5) * 0.08,
                    (this.rand.nextFloat() - 0.5) * 0.08,
                    Item.getIdFromItem(Items.egg)
                );
        }

        if (!this.worldObj.isRemote) {
            this.setDead();
        }
    }
}
