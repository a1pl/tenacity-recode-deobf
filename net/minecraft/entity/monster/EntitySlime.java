package net.minecraft.entity.monster;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIFindEntityNearest;
import net.minecraft.entity.ai.EntityAIFindEntityNearestPlayer;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.Chunk;

public class EntitySlime extends EntityLiving implements IMob {
    public float squishAmount;
    public float squishFactor;
    public float prevSquishFactor;
    private boolean wasOnGround;

    public EntitySlime(World par0) {
        super(par0);
        this.moveHelper = new EntitySlime.SlimeMoveHelper(this);
        this.tasks.addTask(1, new EntitySlime.AISlimeFloat(this));
        this.tasks.addTask(2, new EntitySlime.AISlimeAttack(this));
        this.tasks.addTask(3, new EntitySlime.AISlimeFaceRandom(this));
        this.tasks.addTask(5, new EntitySlime.AISlimeHop(this));
        this.targetTasks.addTask(1, new EntityAIFindEntityNearestPlayer(this));
        this.targetTasks.addTask(3, new EntityAIFindEntityNearest(this, EntityIronGolem.class));
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(16, (byte)1);
    }

    protected void setSlimeSize(int par0) {
        this.dataWatcher.updateObject(16, (byte)par0);
        this.setSize(0.51000005F * par0, 0.51000005F * par0);
        this.setPosition(this.posX, this.posY, this.posZ);
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(par0 * par0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.2F + 0.1F * par0);
        this.setHealth(this.getMaxHealth());
        this.experienceValue = par0;
    }

    public int getSlimeSize() {
        return this.dataWatcher.getWatchableObjectByte(16);
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        super.writeEntityToNBT(par0);
        par0.setInteger("Size", this.getSlimeSize() - 1);
        par0.setBoolean("wasOnGround", this.wasOnGround);
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        super.readEntityFromNBT(par0);
        int var2 = par0.getInteger("Size");
        if (var2 < 0) {
            var2 = 0;
        }

        this.setSlimeSize(var2 + 1);
        this.wasOnGround = par0.getBoolean("wasOnGround");
    }

    protected EnumParticleTypes getParticleType() {
        return EnumParticleTypes.SLIME;
    }

    protected String getJumpSound() {
        return "mob.slime." + (this.getSlimeSize() > 1 ? "big" : "small");
    }

    @Override
    public void onUpdate() {
        if (!this.worldObj.isRemote
            && this.worldObj.getDifficulty() == EnumDifficulty.PEACEFUL
            && this.getSlimeSize() > 0) {
            this.isDead = true;
        }

        this.squishFactor = this.squishFactor + (this.squishAmount - this.squishFactor) * 0.5F;
        this.prevSquishFactor = this.squishFactor;
        super.onUpdate();
        if (this.onGround && !this.wasOnGround) {
            int var1 = this.getSlimeSize();

            for (int var2 = 0; var2 < var1 * 8; var2++) {
                float var3 = this.rand.nextFloat() * (float) Math.PI * 2.0F;
                float var4 = this.rand.nextFloat() * 0.5F + 0.5F;
                float var5 = MathHelper.sin(var3) * var1 * 0.5F * var4;
                float var6 = MathHelper.cos(var3) * var1 * 0.5F * var4;
                World var7 = this.worldObj;
                EnumParticleTypes var8 = this.getParticleType();
                double var9 = this.posX + var5;
                double var11 = this.posZ + var6;
                var7.spawnParticle(var8, var9, this.getEntityBoundingBox().minY, var11, 0.0, 0.0, 0.0);
            }

            if (this.makesSoundOnLand()) {
                this.playSound(
                    this.getJumpSound(),
                    this.getSoundVolume(),
                    ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F + 1.0F) / 0.8F
                );
            }

            this.squishAmount = -0.5F;
        } else if (!this.onGround && this.wasOnGround) {
            this.squishAmount = 1.0F;
        }

        this.wasOnGround = this.onGround;
        this.alterSquishAmount();
    }

    protected void alterSquishAmount() {
        this.squishAmount *= 0.6F;
    }

    protected int getJumpDelay() {
        return this.rand.nextInt(20) + 10;
    }

    protected EntitySlime createInstance() {
        return new EntitySlime(this.worldObj);
    }

    @Override
    public void onDataWatcherUpdate(int par0) {
        if (par0 == 16) {
            int var2 = this.getSlimeSize();
            this.setSize(0.51000005F * var2, 0.51000005F * var2);
            this.rotationYaw = this.rotationYawHead;
            this.renderYawOffset = this.rotationYawHead;
            if (this.isInWater() && this.rand.nextInt(20) == 0) {
                this.resetHeight();
            }
        }

        super.onDataWatcherUpdate(par0);
    }

    @Override
    public void setDead() {
        int var1 = this.getSlimeSize();
        if (!this.worldObj.isRemote && var1 > 1 && this.getHealth() <= 0.0F) {
            int var2 = 2 + this.rand.nextInt(3);

            for (int var3 = 0; var3 < var2; var3++) {
                float var4 = (var3 % 2 - 0.5F) * var1 / 4.0F;
                float var5 = (var3 / 2 - 0.5F) * var1 / 4.0F;
                EntitySlime var6 = this.createInstance();
                if (this.hasCustomName()) {
                    var6.setCustomNameTag(this.getCustomNameTag());
                }

                if (this.isNoDespawnRequired()) {
                    var6.enablePersistence();
                }

                var6.setSlimeSize(var1 / 2);
                var6.setLocationAndAngles(
                    this.posX + var4, this.posY + 0.5, this.posZ + var5, this.rand.nextFloat() * 360.0F, 0.0F
                );
                this.worldObj.spawnEntityInWorld(var6);
            }
        }

        super.setDead();
    }

    @Override
    public void applyEntityCollision(Entity par0) {
        super.applyEntityCollision(par0);
        if (par0 instanceof EntityIronGolem && this.canDamagePlayer()) {
            this.func_175451_e((EntityLivingBase)par0);
        }
    }

    @Override
    public void onCollideWithPlayer(EntityPlayer par0) {
        if (this.canDamagePlayer()) {
            this.func_175451_e(par0);
        }
    }

    protected void func_175451_e(EntityLivingBase par0) {
        int var2 = this.getSlimeSize();
        if (this.canEntityBeSeen(par0)
            && this.getDistanceSqToEntity(par0) < 0.6 * var2 * 0.6 * var2
            && par0.attackEntityFrom(DamageSource.causeMobDamage(this), this.getAttackStrength())) {
            this.playSound("mob.attack", 1.0F, (this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F + 1.0F);
            this.applyEnchantments(this, par0);
        }
    }

    @Override
    public float getEyeHeight() {
        return 0.625F * this.height;
    }

    protected boolean canDamagePlayer() {
        return this.getSlimeSize() > 1;
    }

    protected int getAttackStrength() {
        return this.getSlimeSize();
    }

    @Override
    protected String getHurtSound() {
        return "mob.slime." + (this.getSlimeSize() > 1 ? "big" : "small");
    }

    @Override
    protected String getDeathSound() {
        return "mob.slime." + (this.getSlimeSize() > 1 ? "big" : "small");
    }

    @Override
    protected Item getDropItem() {
        return this.getSlimeSize() == 1 ? Items.slime_ball : null;
    }

    @Override
    public boolean getCanSpawnHere() {
        BlockPos var1 = new BlockPos(MathHelper.floor_double(this.posX), 0, MathHelper.floor_double(this.posZ));
        Chunk var2 = this.worldObj.getChunkFromBlockCoords(var1);
        if (this.worldObj.getWorldInfo().getTerrainType() == WorldType.FLAT && this.rand.nextInt(4) != 1) {
            return false;
        }

        if (this.worldObj.getDifficulty() != EnumDifficulty.PEACEFUL) {
            BiomeGenBase var3 = this.worldObj.getBiomeGenForCoords(var1);
            if (var3 == BiomeGenBase.swampland
                && this.posY > 50.0
                && this.posY < 70.0
                && this.rand.nextFloat() < 0.5F
                && this.rand.nextFloat() < this.worldObj.getCurrentMoonPhaseFactor()
                && this.worldObj.getLightFromNeighbors(new BlockPos(this)) <= this.rand.nextInt(8)) {
                return super.getCanSpawnHere();
            }

            if (this.rand.nextInt(10) == 0 && var2.getRandomWithSeed(987234911L).nextInt(10) == 0 && this.posY < 40.0) {
                return super.getCanSpawnHere();
            }
        }

        return false;
    }

    @Override
    protected float getSoundVolume() {
        return 0.4F * this.getSlimeSize();
    }

    @Override
    public int getVerticalFaceSpeed() {
        return 0;
    }

    protected boolean makesSoundOnJump() {
        return this.getSlimeSize() > 0;
    }

    protected boolean makesSoundOnLand() {
        return this.getSlimeSize() > 2;
    }

    @Override
    protected void jump() {
        this.motionY = 0.42F;
        this.isAirBorne = true;
    }

    @Override
    public IEntityLivingData onInitialSpawn(DifficultyInstance par0, IEntityLivingData par1) {
        int var3 = this.rand.nextInt(3);
        if (var3 < 2 && this.rand.nextFloat() < 0.5F * par0.getClampedAdditionalDifficulty()) {
            var3++;
        }

        int var4 = 1 << var3;
        this.setSlimeSize(var4);
        return super.onInitialSpawn(par0, par1);
    }

    static class AISlimeAttack extends EntityAIBase {
        private EntitySlime slime;
        private int field_179465_b;

        public AISlimeAttack(EntitySlime par0) {
            this.slime = par0;
            this.setMutexBits(2);
        }

        @Override
        public boolean shouldExecute() {
            EntityLivingBase var1 = this.slime.getAttackTarget();
            return var1 == null
                ? false
                : (
                    !var1.isEntityAlive()
                        ? false
                        : !(var1 instanceof EntityPlayer) || !((EntityPlayer)var1).capabilities.disableDamage
                );
        }

        @Override
        public void startExecuting() {
            this.field_179465_b = 300;
            super.startExecuting();
        }

        @Override
        public boolean continueExecuting() {
            EntityLivingBase var1 = this.slime.getAttackTarget();
            return var1 == null
                ? false
                : (
                    !var1.isEntityAlive()
                        ? false
                        : (
                            var1 instanceof EntityPlayer && ((EntityPlayer)var1).capabilities.disableDamage
                                ? false
                                : --this.field_179465_b > 0
                        )
                );
        }

        @Override
        public void updateTask() {
            this.slime.faceEntity(this.slime.getAttackTarget(), 10.0F, 10.0F);
            ((EntitySlime.SlimeMoveHelper)this.slime.getMoveHelper())
                .func_179920_a(this.slime.rotationYaw, this.slime.canDamagePlayer());
        }
    }

    static class AISlimeFaceRandom extends EntityAIBase {
        private EntitySlime slime;
        private float field_179459_b;
        private int field_179460_c;

        public AISlimeFaceRandom(EntitySlime par0) {
            this.slime = par0;
            this.setMutexBits(2);
        }

        @Override
        public boolean shouldExecute() {
            return this.slime.getAttackTarget() == null
                && (this.slime.onGround || this.slime.isInWater() || this.slime.isInLava());
        }

        @Override
        public void updateTask() {
            if (--this.field_179460_c <= 0) {
                this.field_179460_c = 40 + this.slime.getRNG().nextInt(60);
                this.field_179459_b = this.slime.getRNG().nextInt(360);
            }

            ((EntitySlime.SlimeMoveHelper)this.slime.getMoveHelper()).func_179920_a(this.field_179459_b, false);
        }
    }

    static class AISlimeFloat extends EntityAIBase {
        private EntitySlime slime;

        public AISlimeFloat(EntitySlime par0) {
            this.slime = par0;
            this.setMutexBits(5);
            ((PathNavigateGround)par0.getNavigator()).setCanSwim(true);
        }

        @Override
        public boolean shouldExecute() {
            return this.slime.isInWater() || this.slime.isInLava();
        }

        @Override
        public void updateTask() {
            if (this.slime.getRNG().nextFloat() < 0.8F) {
                this.slime.getJumpHelper().setJumping();
            }

            ((EntitySlime.SlimeMoveHelper)this.slime.getMoveHelper()).setSpeed(1.2);
        }
    }

    static class AISlimeHop extends EntityAIBase {
        private EntitySlime slime;

        public AISlimeHop(EntitySlime par0) {
            this.slime = par0;
            this.setMutexBits(5);
        }

        @Override
        public boolean shouldExecute() {
            return true;
        }

        @Override
        public void updateTask() {
            ((EntitySlime.SlimeMoveHelper)this.slime.getMoveHelper()).setSpeed(1.0);
        }
    }

    static class SlimeMoveHelper extends EntityMoveHelper {
        private float field_179922_g;
        private int field_179924_h;
        private EntitySlime slime;
        private boolean field_179923_j;

        public SlimeMoveHelper(EntitySlime par0) {
            super(par0);
            this.slime = par0;
        }

        public void func_179920_a(float par0, boolean par1) {
            this.field_179922_g = par0;
            this.field_179923_j = par1;
        }

        public void setSpeed(double par0) {
            this.speed = par0;
            this.update = true;
        }

        @Override
        public void onUpdateMoveHelper() {
            this.entity.rotationYaw = this.limitAngle(this.entity.rotationYaw, this.field_179922_g, 30.0F);
            this.entity.rotationYawHead = this.entity.rotationYaw;
            this.entity.renderYawOffset = this.entity.rotationYaw;
            if (!this.update) {
                this.entity.setMoveForward(0.0F);
            } else {
                this.update = false;
                if (this.entity.onGround) {
                    this.entity
                        .setAIMoveSpeed(
                            (float)(
                                this.speed
                                    * this.entity
                                        .getEntityAttribute(SharedMonsterAttributes.movementSpeed)
                                        .getAttributeValue()
                            )
                        );
                    if (this.field_179924_h-- <= 0) {
                        this.field_179924_h = this.slime.getJumpDelay();
                        if (this.field_179923_j) {
                            this.field_179924_h /= 3;
                        }

                        this.slime.getJumpHelper().setJumping();
                        if (this.slime.makesSoundOnJump()) {
                            this.slime
                                .playSound(
                                    this.slime.getJumpSound(),
                                    this.slime.getSoundVolume(),
                                    ((this.slime.getRNG().nextFloat() - this.slime.getRNG().nextFloat()) * 0.2F + 1.0F)
                                        * 0.8F
                                );
                        }
                    } else {
                        this.slime.moveStrafing = this.slime.moveForward = 0.0F;
                        this.entity.setAIMoveSpeed(0.0F);
                    }
                } else {
                    this.entity
                        .setAIMoveSpeed(
                            (float)(
                                this.speed
                                    * this.entity
                                        .getEntityAttribute(SharedMonsterAttributes.movementSpeed)
                                        .getAttributeValue()
                            )
                        );
                }
            }
        }
    }
}
