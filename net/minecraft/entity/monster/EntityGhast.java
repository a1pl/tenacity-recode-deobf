package net.minecraft.entity.monster;

import java.util.Random;
import net.minecraft.entity.EntityFlying;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIFindEntityNearestPlayer;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityLargeFireball;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.stats.AchievementList;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;

public class EntityGhast extends EntityFlying implements IMob {
    private int explosionStrength = 1;

    public EntityGhast(World par0) {
        super(par0);
        this.setSize(4.0F, 4.0F);
        this.isImmuneToFire = true;
        this.experienceValue = 5;
        this.moveHelper = new EntityGhast.GhastMoveHelper(this);
        this.tasks.addTask(5, new EntityGhast.AIRandomFly(this));
        this.tasks.addTask(7, new EntityGhast.AILookAround(this));
        this.tasks.addTask(7, new EntityGhast.AIFireballAttack(this));
        this.targetTasks.addTask(1, new EntityAIFindEntityNearestPlayer(this));
    }

    public boolean isAttacking() {
        return this.dataWatcher.getWatchableObjectByte(16) != 0;
    }

    public void setAttacking(boolean par0) {
        this.dataWatcher.updateObject(16, (byte)(par0 ? 1 : 0));
    }

    public int getFireballStrength() {
        return this.explosionStrength;
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.worldObj.isRemote && this.worldObj.getDifficulty() == EnumDifficulty.PEACEFUL) {
            this.setDead();
        }
    }

    @Override
    public boolean attackEntityFrom(DamageSource par0, float par1) {
        if (this.isEntityInvulnerable(par0)) {
            return false;
        } else if ("fireball".equals(par0.getDamageType()) && par0.getEntity() instanceof EntityPlayer) {
            super.attackEntityFrom(par0, 1000.0F);
            ((EntityPlayer)par0.getEntity()).triggerAchievement(AchievementList.ghast);
            return true;
        } else {
            return super.attackEntityFrom(par0, par1);
        }
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(16, (byte)0);
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(10.0);
        this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(100.0);
    }

    @Override
    protected String getLivingSound() {
        return "mob.ghast.moan";
    }

    @Override
    protected String getHurtSound() {
        return "mob.ghast.scream";
    }

    @Override
    protected String getDeathSound() {
        return "mob.ghast.death";
    }

    @Override
    protected Item getDropItem() {
        return Items.gunpowder;
    }

    @Override
    protected void dropFewItems(boolean par0, int par1) {
        int var3 = this.rand.nextInt(2) + this.rand.nextInt(1 + par1);

        for (int var4 = 0; var4 < var3; var4++) {
            this.dropItem(Items.ghast_tear, 1);
        }

        var3 = this.rand.nextInt(3) + this.rand.nextInt(1 + par1);

        for (int var6 = 0; var6 < var3; var6++) {
            this.dropItem(Items.gunpowder, 1);
        }
    }

    @Override
    protected float getSoundVolume() {
        return 10.0F;
    }

    @Override
    public boolean getCanSpawnHere() {
        return this.rand.nextInt(20) == 0
            && super.getCanSpawnHere()
            && this.worldObj.getDifficulty() != EnumDifficulty.PEACEFUL;
    }

    @Override
    public int getMaxSpawnedInChunk() {
        return 1;
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        super.writeEntityToNBT(par0);
        par0.setInteger("ExplosionPower", this.explosionStrength);
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        super.readEntityFromNBT(par0);
        if (par0.hasKey("ExplosionPower", 99)) {
            this.explosionStrength = par0.getInteger("ExplosionPower");
        }
    }

    @Override
    public float getEyeHeight() {
        return 2.6F;
    }

    static class AIFireballAttack extends EntityAIBase {
        private EntityGhast parentEntity;
        public int attackTimer;

        public AIFireballAttack(EntityGhast par0) {
            this.parentEntity = par0;
        }

        @Override
        public boolean shouldExecute() {
            return this.parentEntity.getAttackTarget() != null;
        }

        @Override
        public void startExecuting() {
            this.attackTimer = 0;
        }

        @Override
        public void resetTask() {
            this.parentEntity.setAttacking(false);
        }

        @Override
        public void updateTask() {
            EntityLivingBase var1 = this.parentEntity.getAttackTarget();
            double var2 = 64.0;
            if (var1.getDistanceSqToEntity(this.parentEntity) < var2 * var2 && this.parentEntity.canEntityBeSeen(var1)) {
                World var4 = this.parentEntity.worldObj;
                this.attackTimer++;
                if (this.attackTimer == 10) {
                    var4.playAuxSFXAtEntity((EntityPlayer)null, 1007, new BlockPos(this.parentEntity), 0);
                }

                if (this.attackTimer == 20) {
                    double var5 = 4.0;
                    Vec3 var7 = this.parentEntity.getLook(1.0F);
                    double var8 = var1.posX - (this.parentEntity.posX + var7.xCoord * var5);
                    double var10 = var1.getEntityBoundingBox().minY
                        + var1.height / 2.0F
                        - (0.5 + this.parentEntity.posY + this.parentEntity.height / 2.0F);
                    double var12 = var1.posZ - (this.parentEntity.posZ + var7.zCoord * var5);
                    var4.playAuxSFXAtEntity((EntityPlayer)null, 1008, new BlockPos(this.parentEntity), 0);
                    EntityLargeFireball var14 = new EntityLargeFireball(var4, this.parentEntity, var8, var10, var12);
                    var14.explosionPower = this.parentEntity.getFireballStrength();
                    var14.posX = this.parentEntity.posX + var7.xCoord * var5;
                    var14.posY = this.parentEntity.posY + this.parentEntity.height / 2.0F + 0.5;
                    var14.posZ = this.parentEntity.posZ + var7.zCoord * var5;
                    var4.spawnEntityInWorld(var14);
                    this.attackTimer = -40;
                }
            } else if (this.attackTimer > 0) {
                this.attackTimer--;
            }

            this.parentEntity.setAttacking(this.attackTimer > 10);
        }
    }

    static class AILookAround extends EntityAIBase {
        private EntityGhast parentEntity;

        public AILookAround(EntityGhast par0) {
            this.parentEntity = par0;
            this.setMutexBits(2);
        }

        @Override
        public boolean shouldExecute() {
            return true;
        }

        @Override
        public void updateTask() {
            if (this.parentEntity.getAttackTarget() == null) {
                this.parentEntity.renderYawOffset = this.parentEntity.rotationYaw = -(
                        (float)MathHelper.atan2(this.parentEntity.motionX, this.parentEntity.motionZ)
                    )
                    * 180.0F
                    / (float) Math.PI;
            } else {
                EntityLivingBase var1 = this.parentEntity.getAttackTarget();
                double var2 = 64.0;
                if (var1.getDistanceSqToEntity(this.parentEntity) < var2 * var2) {
                    double var4 = var1.posX - this.parentEntity.posX;
                    double var6 = var1.posZ - this.parentEntity.posZ;
                    this.parentEntity.renderYawOffset = this.parentEntity.rotationYaw = -(
                            (float)MathHelper.atan2(var4, var6)
                        )
                        * 180.0F
                        / (float) Math.PI;
                }
            }
        }
    }

    static class AIRandomFly extends EntityAIBase {
        private EntityGhast parentEntity;

        public AIRandomFly(EntityGhast par0) {
            this.parentEntity = par0;
            this.setMutexBits(1);
        }

        @Override
        public boolean shouldExecute() {
            EntityMoveHelper var1 = this.parentEntity.getMoveHelper();
            if (!var1.isUpdating()) {
                return true;
            }

            double var2 = var1.getX() - this.parentEntity.posX;
            double var4 = var1.getY() - this.parentEntity.posY;
            double var6 = var1.getZ() - this.parentEntity.posZ;
            double var8 = var2 * var2 + var4 * var4 + var6 * var6;
            return var8 < 1.0 || var8 > 3600.0;
        }

        @Override
        public boolean continueExecuting() {
            return false;
        }

        @Override
        public void startExecuting() {
            Random var1 = this.parentEntity.getRNG();
            double var2 = this.parentEntity.posX + (var1.nextFloat() * 2.0F - 1.0F) * 16.0F;
            double var4 = this.parentEntity.posY + (var1.nextFloat() * 2.0F - 1.0F) * 16.0F;
            double var6 = this.parentEntity.posZ + (var1.nextFloat() * 2.0F - 1.0F) * 16.0F;
            this.parentEntity.getMoveHelper().setMoveTo(var2, var4, var6, 1.0);
        }
    }

    static class GhastMoveHelper extends EntityMoveHelper {
        private EntityGhast parentEntity;
        private int courseChangeCooldown;

        public GhastMoveHelper(EntityGhast par0) {
            super(par0);
            this.parentEntity = par0;
        }

        @Override
        public void onUpdateMoveHelper() {
            if (this.update) {
                double var1 = this.posX - this.parentEntity.posX;
                double var3 = this.posY - this.parentEntity.posY;
                double var5 = this.posZ - this.parentEntity.posZ;
                double var7 = var1 * var1 + var3 * var3 + var5 * var5;
                if (this.courseChangeCooldown-- <= 0) {
                    this.courseChangeCooldown = this.courseChangeCooldown + this.parentEntity.getRNG().nextInt(5) + 2;
                    var7 = MathHelper.sqrt_double(var7);
                    if (this.isNotColliding(this.posX, this.posY, this.posZ, var7)) {
                        this.parentEntity.motionX += var1 / var7 * 0.1;
                        this.parentEntity.motionY += var3 / var7 * 0.1;
                        this.parentEntity.motionZ += var5 / var7 * 0.1;
                    } else {
                        this.update = false;
                    }
                }
            }
        }

        private boolean isNotColliding(double par0, double par1, double par2, double par3) {
            double var9 = (par0 - this.parentEntity.posX) / par3;
            double var11 = (par2 - this.parentEntity.posY) / par3;
            double var13 = (par2 - this.parentEntity.posZ) / par3;
            AxisAlignedBB var15 = this.parentEntity.getEntityBoundingBox();

            for (int var16 = 1; var16 < par3; var16++) {
                var15 = var15.offset(var9, var11, var13);
                if (!this.parentEntity.worldObj.getCollidingBoundingBoxes(this.parentEntity, var15).isEmpty()) {
                    return false;
                }
            }

            return true;
        }
    }
}
