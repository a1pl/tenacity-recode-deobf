package net.minecraft.entity.monster;

import com.google.common.base.Predicate;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMoveTowardsRestriction;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.EntityLookHelper;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemFishFood;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.pathfinding.PathNavigateSwimmer;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.util.WeightedRandom;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;

public class EntityGuardian extends EntityMob {
    private float field_175482_b;
    private float field_175484_c;
    private float field_175483_bk;
    private float field_175485_bl;
    private float field_175486_bm;
    private EntityLivingBase targetedEntity;
    private int field_175479_bo;
    private boolean field_175480_bp;
    private EntityAIWander wander;

    public EntityGuardian(World par0) {
        super(par0);
        this.experienceValue = 10;
        this.setSize(0.85F, 0.85F);
        this.tasks.addTask(4, new EntityGuardian.AIGuardianAttack(this));
        EntityAIMoveTowardsRestriction var2;
        this.tasks.addTask(5, var2 = new EntityAIMoveTowardsRestriction(this, 1.0));
        this.tasks.addTask(7, this.wander = new EntityAIWander(this, 1.0, 80));
        this.tasks.addTask(8, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
        this.tasks.addTask(8, new EntityAIWatchClosest(this, EntityGuardian.class, 12.0F, 0.01F));
        this.tasks.addTask(9, new EntityAILookIdle(this));
        this.wander.setMutexBits(3);
        var2.setMutexBits(3);
        this.targetTasks
            .addTask(
                1,
                new EntityAINearestAttackableTarget<>(
                    this, EntityLivingBase.class, 10, true, false, new EntityGuardian.GuardianTargetSelector(this)
                )
            );
        this.moveHelper = new EntityGuardian.GuardianMoveHelper(this);
        this.field_175484_c = this.field_175482_b = this.rand.nextFloat();
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(6.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.5);
        this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(16.0);
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(30.0);
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        super.readEntityFromNBT(par0);
        this.setElder(par0.getBoolean("Elder"));
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        super.writeEntityToNBT(par0);
        par0.setBoolean("Elder", this.isElder());
    }

    @Override
    protected PathNavigate getNewNavigator(World par0) {
        return new PathNavigateSwimmer(this, par0);
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(16, 0);
        this.dataWatcher.addObject(17, 0);
    }

    private boolean isSyncedFlagSet(int par0) {
        return (this.dataWatcher.getWatchableObjectInt(16) & par0) != 0;
    }

    private void setSyncedFlag(int par0, boolean par1) {
        int var3 = this.dataWatcher.getWatchableObjectInt(16);
        if (par1) {
            this.dataWatcher.updateObject(16, var3 | par0);
        } else {
            this.dataWatcher.updateObject(16, var3 & ~par0);
        }
    }

    public boolean func_175472_n() {
        return this.isSyncedFlagSet(2);
    }

    private void func_175476_l(boolean par0) {
        this.setSyncedFlag(2, par0);
    }

    public int func_175464_ck() {
        return this.isElder() ? 60 : 80;
    }

    public boolean isElder() {
        return this.isSyncedFlagSet(4);
    }

    public void setElder(boolean par0) {
        this.setSyncedFlag(4, par0);
        if (par0) {
            this.setSize(1.9975F, 1.9975F);
            this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.3F);
            this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(8.0);
            this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(80.0);
            this.enablePersistence();
            this.wander.setExecutionChance(400);
        }
    }

    public void setElder() {
        this.setElder(true);
        this.field_175486_bm = this.field_175485_bl = 1.0F;
    }

    private void setTargetedEntity(int par0) {
        this.dataWatcher.updateObject(17, par0);
    }

    public boolean hasTargetedEntity() {
        return this.dataWatcher.getWatchableObjectInt(17) != 0;
    }

    public EntityLivingBase getTargetedEntity() {
        if (!this.hasTargetedEntity()) {
            return null;
        }

        if (this.worldObj.isRemote) {
            if (this.targetedEntity != null) {
                return this.targetedEntity;
            } else {
                Entity var1 = this.worldObj.getEntityByID(this.dataWatcher.getWatchableObjectInt(17));
                if (var1 instanceof EntityLivingBase) {
                    this.targetedEntity = (EntityLivingBase)var1;
                    return this.targetedEntity;
                } else {
                    return null;
                }
            }
        } else {
            return this.getAttackTarget();
        }
    }

    @Override
    public void onDataWatcherUpdate(int par0) {
        super.onDataWatcherUpdate(par0);
        if (par0 == 16) {
            if (this.isElder() && this.width < 1.0F) {
                this.setSize(1.9975F, 1.9975F);
            }
        } else if (par0 == 17) {
            this.field_175479_bo = 0;
            this.targetedEntity = null;
        }
    }

    @Override
    public int getTalkInterval() {
        return 160;
    }

    @Override
    protected String getLivingSound() {
        return !this.isInWater()
            ? "mob.guardian.land.idle"
            : (this.isElder() ? "mob.guardian.elder.idle" : "mob.guardian.idle");
    }

    @Override
    protected String getHurtSound() {
        return !this.isInWater()
            ? "mob.guardian.land.hit"
            : (this.isElder() ? "mob.guardian.elder.hit" : "mob.guardian.hit");
    }

    @Override
    protected String getDeathSound() {
        return !this.isInWater()
            ? "mob.guardian.land.death"
            : (this.isElder() ? "mob.guardian.elder.death" : "mob.guardian.death");
    }

    @Override
    protected boolean canTriggerWalking() {
        return false;
    }

    @Override
    public float getEyeHeight() {
        return this.height * 0.5F;
    }

    @Override
    public float getBlockPathWeight(BlockPos par0) {
        return this.worldObj.getBlockState(par0).getBlock().getMaterial() == Material.water
            ? 10.0F + this.worldObj.getLightBrightness(par0) - 0.5F
            : super.getBlockPathWeight(par0);
    }

    @Override
    public void onLivingUpdate() {
        if (this.worldObj.isRemote) {
            this.field_175484_c = this.field_175482_b;
            if (!this.isInWater()) {
                this.field_175483_bk = 2.0F;
                if (this.motionY > 0.0 && this.field_175480_bp && !this.isSilent()) {
                    this.worldObj.playSound(this.posX, this.posY, this.posZ, "mob.guardian.flop", 1.0F, 1.0F, false);
                }

                this.field_175480_bp = this.motionY < 0.0
                    && this.worldObj.isBlockNormalCube(new BlockPos(this).down(), false);
            } else if (this.func_175472_n()) {
                if (this.field_175483_bk < 0.5F) {
                    this.field_175483_bk = 4.0F;
                } else {
                    this.field_175483_bk = this.field_175483_bk + (0.5F - this.field_175483_bk) * 0.1F;
                }
            } else {
                this.field_175483_bk = this.field_175483_bk + (0.125F - this.field_175483_bk) * 0.2F;
            }

            this.field_175482_b = this.field_175482_b + this.field_175483_bk;
            this.field_175486_bm = this.field_175485_bl;
            if (!this.isInWater()) {
                this.field_175485_bl = this.rand.nextFloat();
            } else if (this.func_175472_n()) {
                this.field_175485_bl = this.field_175485_bl + (0.0F - this.field_175485_bl) * 0.25F;
            } else {
                this.field_175485_bl = this.field_175485_bl + (1.0F - this.field_175485_bl) * 0.06F;
            }

            if (this.func_175472_n() && this.isInWater()) {
                Vec3 var1 = this.getLook(0.0F);

                for (int var2 = 0; var2 < 2; var2++) {
                    this.worldObj
                        .spawnParticle(
                            EnumParticleTypes.WATER_BUBBLE,
                            this.posX + (this.rand.nextDouble() - 0.5) * this.width - var1.xCoord * 1.5,
                            this.posY + this.rand.nextDouble() * this.height - var1.yCoord * 1.5,
                            this.posZ + (this.rand.nextDouble() - 0.5) * this.width - var1.zCoord * 1.5,
                            0.0,
                            0.0,
                            0.0
                        );
                }
            }

            if (this.hasTargetedEntity()) {
                if (this.field_175479_bo < this.func_175464_ck()) {
                    this.field_175479_bo++;
                }

                EntityLivingBase var14 = this.getTargetedEntity();
                if (var14 != null) {
                    this.getLookHelper().setLookPositionWithEntity(var14, 90.0F, 90.0F);
                    this.getLookHelper().onUpdateLook();
                    double var15 = this.func_175477_p(0.0F);
                    double var4 = var14.posX - this.posX;
                    double var6 = var14.posY + var14.height * 0.5F - (this.posY + this.getEyeHeight());
                    double var8 = var14.posZ - this.posZ;
                    double var10 = Math.sqrt(var4 * var4 + var6 * var6 + var8 * var8);
                    var4 /= var10;
                    var6 /= var10;
                    var8 /= var10;
                    double var12 = this.rand.nextDouble();

                    while (var12 < var10) {
                        var12 += 1.8 - var15 + this.rand.nextDouble() * (1.7 - var15);
                        this.worldObj
                            .spawnParticle(
                                EnumParticleTypes.WATER_BUBBLE,
                                this.posX + var4 * var12,
                                this.posY + var6 * var12 + this.getEyeHeight(),
                                this.posZ + var8 * var12,
                                0.0,
                                0.0,
                                0.0
                            );
                    }
                }
            }
        }

        if (this.inWater) {
            this.setAir(300);
        } else if (this.onGround) {
            this.motionY += 0.5;
            this.motionX = this.motionX + (this.rand.nextFloat() * 2.0F - 1.0F) * 0.4F;
            this.motionZ = this.motionZ + (this.rand.nextFloat() * 2.0F - 1.0F) * 0.4F;
            this.rotationYaw = this.rand.nextFloat() * 360.0F;
            this.onGround = false;
            this.isAirBorne = true;
        }

        if (this.hasTargetedEntity()) {
            this.rotationYaw = this.rotationYawHead;
        }

        super.onLivingUpdate();
    }

    public float func_175471_a(float par0) {
        return this.field_175484_c + (this.field_175482_b - this.field_175484_c) * par0;
    }

    public float func_175469_o(float par0) {
        return this.field_175486_bm + (this.field_175485_bl - this.field_175486_bm) * par0;
    }

    public float func_175477_p(float par0) {
        return (this.field_175479_bo + par0) / this.func_175464_ck();
    }

    @Override
    protected void updateAITasks() {
        super.updateAITasks();
        if (this.isElder()) {
            short var1 = 1200;
            short var2 = 1200;
            short var3 = 6000;
            byte var4 = 2;
            if ((this.ticksExisted + this.getEntityId()) % 1200 == 0) {
                Potion var5 = Potion.digSlowdown;

                for (EntityPlayerMP var7 : this.worldObj
                    .getPlayers(
                        EntityPlayerMP.class,
                        new Predicate<EntityPlayerMP>() {
                            public boolean apply(EntityPlayerMP par0) {
                                return EntityGuardian.this.getDistanceSqToEntity(par0) < 2500.0
                                    && par0.theItemInWorldManager.survivalOrAdventure();
                            }
                        }
                    )) {
                    if (!var7.isPotionActive(var5)
                        || var7.getActivePotionEffect(var5).getAmplifier() < 2
                        || var7.getActivePotionEffect(var5).getDuration() < 1200) {
                        var7.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(10, 0.0F));
                        var7.addPotionEffect(new PotionEffect(var5.id, 6000, 2));
                    }
                }
            }

            if (!this.hasHome()) {
                this.setHomePosAndDistance(new BlockPos(this), 16);
            }
        }
    }

    @Override
    protected void dropFewItems(boolean par0, int par1) {
        int var3 = this.rand.nextInt(3) + this.rand.nextInt(par1 + 1);
        if (var3 > 0) {
            this.entityDropItem(new ItemStack(Items.prismarine_shard, var3, 0), 1.0F);
        }

        if (this.rand.nextInt(3 + par1) > 1) {
            this.entityDropItem(new ItemStack(Items.fish, 1, ItemFishFood.FishType.COD.getMetadata()), 1.0F);
        } else if (this.rand.nextInt(3 + par1) > 1) {
            this.entityDropItem(new ItemStack(Items.prismarine_crystals, 1, 0), 1.0F);
        }

        if (par0 && this.isElder()) {
            this.entityDropItem(new ItemStack(Blocks.sponge, 1, 1), 1.0F);
        }
    }

    @Override
    protected void addRandomDrop() {
        ItemStack var1 = WeightedRandom.getRandomItem(this.rand, EntityFishHook.func_174855_j())
            .getItemStack(this.rand);
        this.entityDropItem(var1, 1.0F);
    }

    @Override
    protected boolean isValidLightLevel() {
        return true;
    }

    @Override
    public boolean isNotColliding() {
        return this.worldObj.checkNoEntityCollision(this.getEntityBoundingBox(), this)
            && this.worldObj.getCollidingBoundingBoxes(this, this.getEntityBoundingBox()).isEmpty();
    }

    @Override
    public boolean getCanSpawnHere() {
        return (this.rand.nextInt(20) == 0 || !this.worldObj.canBlockSeeSky(new BlockPos(this)))
            && super.getCanSpawnHere();
    }

    @Override
    public boolean attackEntityFrom(DamageSource par0, float par1) {
        if (!this.func_175472_n() && !par0.isMagicDamage() && par0.getSourceOfDamage() instanceof EntityLivingBase) {
            EntityLivingBase var3 = (EntityLivingBase)par0.getSourceOfDamage();
            if (!par0.isExplosion()) {
                var3.attackEntityFrom(DamageSource.causeThornsDamage(this), 2.0F);
                var3.playSound("damage.thorns", 0.5F, 1.0F);
            }
        }

        this.wander.makeUpdate();
        return super.attackEntityFrom(par0, par1);
    }

    @Override
    public int getVerticalFaceSpeed() {
        return 180;
    }

    @Override
    public void moveEntityWithHeading(float par0, float par1) {
        if (this.isServerWorld()) {
            if (this.isInWater()) {
                this.moveFlying(par0, par1, 0.1F);
                this.moveEntity(this.motionX, this.motionY, this.motionZ);
                this.motionX *= 0.9F;
                this.motionY *= 0.9F;
                this.motionZ *= 0.9F;
                if (!this.func_175472_n() && this.getAttackTarget() == null) {
                    this.motionY -= 0.005;
                }
            } else {
                super.moveEntityWithHeading(par0, par1);
            }
        } else {
            super.moveEntityWithHeading(par0, par1);
        }
    }

    static class AIGuardianAttack extends EntityAIBase {
        private EntityGuardian theEntity;
        private int tickCounter;

        public AIGuardianAttack(EntityGuardian par0) {
            this.theEntity = par0;
            this.setMutexBits(3);
        }

        @Override
        public boolean shouldExecute() {
            EntityLivingBase var1 = this.theEntity.getAttackTarget();
            return var1 != null && var1.isEntityAlive();
        }

        @Override
        public boolean continueExecuting() {
            return super.continueExecuting()
                && (
                    this.theEntity.isElder()
                        || this.theEntity.getDistanceSqToEntity(this.theEntity.getAttackTarget()) > 9.0
                );
        }

        @Override
        public void startExecuting() {
            this.tickCounter = -10;
            this.theEntity.getNavigator().clearPathEntity();
            this.theEntity.getLookHelper().setLookPositionWithEntity(this.theEntity.getAttackTarget(), 90.0F, 90.0F);
            this.theEntity.isAirBorne = true;
        }

        @Override
        public void resetTask() {
            this.theEntity.setTargetedEntity(0);
            this.theEntity.setAttackTarget((EntityLivingBase)null);
            this.theEntity.wander.makeUpdate();
        }

        @Override
        public void updateTask() {
            EntityLivingBase var1 = this.theEntity.getAttackTarget();
            this.theEntity.getNavigator().clearPathEntity();
            this.theEntity.getLookHelper().setLookPositionWithEntity(var1, 90.0F, 90.0F);
            if (!this.theEntity.canEntityBeSeen(var1)) {
                this.theEntity.setAttackTarget((EntityLivingBase)null);
            } else {
                this.tickCounter++;
                if (this.tickCounter == 0) {
                    this.theEntity.setTargetedEntity(this.theEntity.getAttackTarget().getEntityId());
                    this.theEntity.worldObj.setEntityState(this.theEntity, (byte)21);
                } else if (this.tickCounter >= this.theEntity.func_175464_ck()) {
                    float var2 = 1.0F;
                    if (this.theEntity.worldObj.getDifficulty() == EnumDifficulty.HARD) {
                        var2 += 2.0F;
                    }

                    if (this.theEntity.isElder()) {
                        var2 += 2.0F;
                    }

                    var1.attackEntityFrom(DamageSource.causeIndirectMagicDamage(this.theEntity, this.theEntity), var2);
                    var1.attackEntityFrom(
                        DamageSource.causeMobDamage(this.theEntity),
                        (float)this.theEntity
                            .getEntityAttribute(SharedMonsterAttributes.attackDamage)
                            .getAttributeValue()
                    );
                    this.theEntity.setAttackTarget((EntityLivingBase)null);
                } else if (this.tickCounter >= 60 && this.tickCounter % 20 == 0) {
                }

                super.updateTask();
            }
        }
    }

    static class GuardianMoveHelper extends EntityMoveHelper {
        private EntityGuardian entityGuardian;

        public GuardianMoveHelper(EntityGuardian par0) {
            super(par0);
            this.entityGuardian = par0;
        }

        @Override
        public void onUpdateMoveHelper() {
            if (this.update && !this.entityGuardian.getNavigator().noPath()) {
                double var1 = this.posX - this.entityGuardian.posX;
                double var3 = this.posY - this.entityGuardian.posY;
                double var5 = this.posZ - this.entityGuardian.posZ;
                double var7 = var1 * var1 + var3 * var3 + var5 * var5;
                var7 = MathHelper.sqrt_double(var7);
                var3 /= var7;
                float var9 = (float)(MathHelper.atan2(var5, var1) * 180.0 / Math.PI) - 90.0F;
                this.entityGuardian.rotationYaw = this.limitAngle(this.entityGuardian.rotationYaw, var9, 30.0F);
                this.entityGuardian.renderYawOffset = this.entityGuardian.rotationYaw;
                float var10 = (float)(
                    this.speed
                        * this.entityGuardian
                            .getEntityAttribute(SharedMonsterAttributes.movementSpeed)
                            .getAttributeValue()
                );
                this.entityGuardian
                    .setAIMoveSpeed(
                        this.entityGuardian.getAIMoveSpeed() + (var10 - this.entityGuardian.getAIMoveSpeed()) * 0.125F
                    );
                double var11 = Math.sin((this.entityGuardian.ticksExisted + this.entityGuardian.getEntityId()) * 0.5)
                    * 0.05;
                double var13 = Math.cos(this.entityGuardian.rotationYaw * (float) Math.PI / 180.0F);
                double var15 = Math.sin(this.entityGuardian.rotationYaw * (float) Math.PI / 180.0F);
                this.entityGuardian.motionX += var11 * var13;
                this.entityGuardian.motionZ += var11 * var15;
                var11 = Math.sin((this.entityGuardian.ticksExisted + this.entityGuardian.getEntityId()) * 0.75) * 0.05;
                this.entityGuardian.motionY += var11 * (var15 + var13) * 0.25;
                this.entityGuardian.motionY = this.entityGuardian.motionY
                    + this.entityGuardian.getAIMoveSpeed() * var3 * 0.1;
                EntityLookHelper var17 = this.entityGuardian.getLookHelper();
                double var18 = this.entityGuardian.posX + var1 / var7 * 2.0;
                double var20 = this.entityGuardian.getEyeHeight() + this.entityGuardian.posY + var3 / var7 * 1.0;
                double var22 = this.entityGuardian.posZ + var5 / var7 * 2.0;
                double var24 = var17.getLookPosX();
                double var26 = var17.getLookPosY();
                double var28 = var17.getLookPosZ();
                if (!var17.getIsLooking()) {
                    var24 = var18;
                    var26 = var20;
                    var28 = var22;
                }

                this.entityGuardian
                    .getLookHelper()
                    .setLookPosition(
                        var24 + (var18 - var24) * 0.125,
                        var26 + (var20 - var26) * 0.125,
                        var28 + (var22 - var28) * 0.125,
                        10.0F,
                        40.0F
                    );
                this.entityGuardian.func_175476_l(true);
            } else {
                this.entityGuardian.setAIMoveSpeed(0.0F);
                this.entityGuardian.func_175476_l(false);
            }
        }
    }

    static class GuardianTargetSelector implements Predicate<EntityLivingBase> {
        private EntityGuardian parentEntity;

        public GuardianTargetSelector(EntityGuardian par0) {
            this.parentEntity = par0;
        }

        public boolean apply(EntityLivingBase par0) {
            return (par0 instanceof EntityPlayer || par0 instanceof EntitySquid)
                && par0.getDistanceSqToEntity(this.parentEntity) > 9.0;
        }
    }
}
