package net.minecraft.entity.projectile;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class EntitySmallFireball extends EntityFireball {
    public EntitySmallFireball(World par0) {
        super(par0);
        this.setSize(0.3125F, 0.3125F);
    }

    public EntitySmallFireball(World par0, EntityLivingBase par1, double par2, double par3, double par4) {
        super(par0, par1, par2, par4, par4);
        this.setSize(0.3125F, 0.3125F);
    }

    public EntitySmallFireball(World par0, double par1, double par2, double par3, double par4, double par5, double par6) {
        super(par0, par1, par3, par5, par4, par5, par6);
        this.setSize(0.3125F, 0.3125F);
    }

    @Override
    protected void onImpact(MovingObjectPosition par0) {
        if (!this.worldObj.isRemote) {
            if (par0.entityHit != null) {
                boolean var2 = par0.entityHit
                    .attackEntityFrom(DamageSource.causeFireballDamage(this, this.shootingEntity), 5.0F);
                if (var2) {
                    this.applyEnchantments(this.shootingEntity, par0.entityHit);
                    if (!par0.entityHit.isImmuneToFire()) {
                        par0.entityHit.setFire(5);
                    }
                }
            } else {
                boolean var4 = true;
                if (this.shootingEntity != null && this.shootingEntity instanceof EntityLiving) {
                    var4 = this.worldObj.getGameRules().getBoolean("mobGriefing");
                }

                if (var4) {
                    BlockPos var3 = par0.getBlockPos().offset(par0.sideHit);
                    if (this.worldObj.isAirBlock(var3)) {
                        this.worldObj.setBlockState(var3, Blocks.fire.getDefaultState());
                    }
                }
            }

            this.setDead();
        }
    }

    @Override
    public boolean canBeCollidedWith() {
        return false;
    }

    @Override
    public boolean attackEntityFrom(DamageSource par0, float par1) {
        return false;
    }
}
