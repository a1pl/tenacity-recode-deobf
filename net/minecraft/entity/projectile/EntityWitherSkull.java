package net.minecraft.entity.projectile;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;

public class EntityWitherSkull extends EntityFireball {
    public EntityWitherSkull(World par0) {
        super(par0);
        this.setSize(0.3125F, 0.3125F);
    }

    public EntityWitherSkull(World par0, EntityLivingBase par1, double par2, double par3, double par4) {
        super(par0, par1, par2, par4, par4);
        this.setSize(0.3125F, 0.3125F);
    }

    @Override
    protected float getMotionFactor() {
        return this.isInvulnerable() ? 0.73F : super.getMotionFactor();
    }

    public EntityWitherSkull(World par0, double par1, double par2, double par3, double par4, double par5, double par6) {
        super(par0, par1, par3, par5, par4, par5, par6);
        this.setSize(0.3125F, 0.3125F);
    }

    @Override
    public boolean isBurning() {
        return false;
    }

    @Override
    public float getExplosionResistance(Explosion par0, World par1, BlockPos par2, IBlockState par3) {
        float var5 = super.getExplosionResistance(par0, par1, par2, par3);
        Block var6 = par3.getBlock();
        if (this.isInvulnerable() && EntityWither.canDestroyBlock(var6)) {
            var5 = Math.min(0.8F, var5);
        }

        return var5;
    }

    @Override
    protected void onImpact(MovingObjectPosition par0) {
        if (!this.worldObj.isRemote) {
            if (par0.entityHit != null) {
                if (this.shootingEntity != null) {
                    if (par0.entityHit.attackEntityFrom(DamageSource.causeMobDamage(this.shootingEntity), 8.0F)) {
                        if (!par0.entityHit.isEntityAlive()) {
                            this.shootingEntity.heal(5.0F);
                        } else {
                            this.applyEnchantments(this.shootingEntity, par0.entityHit);
                        }
                    }
                } else {
                    par0.entityHit.attackEntityFrom(DamageSource.magic, 5.0F);
                }

                if (par0.entityHit instanceof EntityLivingBase) {
                    byte var2 = 0;
                    if (this.worldObj.getDifficulty() == EnumDifficulty.NORMAL) {
                        var2 = 10;
                    } else if (this.worldObj.getDifficulty() == EnumDifficulty.HARD) {
                        var2 = 40;
                    }

                    if (var2 > 0) {
                        ((EntityLivingBase)par0.entityHit)
                            .addPotionEffect(new PotionEffect(Potion.wither.id, 20 * var2, 1));
                    }
                }
            }

            this.worldObj
                .newExplosion(
                    this,
                    this.posX,
                    this.posY,
                    this.posZ,
                    1.0F,
                    false,
                    this.worldObj.getGameRules().getBoolean("mobGriefing")
                );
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

    @Override
    protected void entityInit() {
        this.dataWatcher.addObject(10, (byte)0);
    }

    public boolean isInvulnerable() {
        return this.dataWatcher.getWatchableObjectByte(10) == 1;
    }

    public void setInvulnerable(boolean par0) {
        this.dataWatcher.updateObject(10, (byte)(par0 ? 1 : 0));
    }
}
