package net.minecraft.entity.boss;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIArrowAttack;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityWitherSkull;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.potion.PotionEffect;
import net.minecraft.stats.AchievementList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;

public class EntityWither extends EntityMob implements IBossDisplayData, IRangedAttackMob {
    private float[] field_82220_d = new float[2];
    private float[] field_82221_e = new float[2];
    private float[] field_82217_f = new float[2];
    private float[] field_82218_g = new float[2];
    private int[] field_82223_h = new int[2];
    private int[] field_82224_i = new int[2];
    private int blockBreakCounter;
    private static final Predicate<Entity> attackEntitySelector = new Predicate<Entity>() {
        public boolean apply(Entity par0) {
            return par0 instanceof EntityLivingBase
                && ((EntityLivingBase)par0).getCreatureAttribute() != EnumCreatureAttribute.UNDEAD;
        }
    };

    public EntityWither(World par0) {
        super(par0);
        this.setHealth(this.getMaxHealth());
        this.setSize(0.9F, 3.5F);
        this.isImmuneToFire = true;
        ((PathNavigateGround)this.getNavigator()).setCanSwim(true);
        this.tasks.addTask(0, new EntityAISwimming(this));
        this.tasks.addTask(2, new EntityAIArrowAttack(this, 1.0, 40, 20.0F));
        this.tasks.addTask(5, new EntityAIWander(this, 1.0));
        this.tasks.addTask(6, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
        this.tasks.addTask(7, new EntityAILookIdle(this));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, false));
        this.targetTasks
            .addTask(
                2,
                new EntityAINearestAttackableTarget<>(this, EntityLiving.class, 0, false, false, attackEntitySelector)
            );
        this.experienceValue = 50;
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(17, new Integer(0));
        this.dataWatcher.addObject(18, new Integer(0));
        this.dataWatcher.addObject(19, new Integer(0));
        this.dataWatcher.addObject(20, new Integer(0));
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        super.writeEntityToNBT(par0);
        par0.setInteger("Invul", this.getInvulTime());
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        super.readEntityFromNBT(par0);
        this.setInvulTime(par0.getInteger("Invul"));
    }

    @Override
    protected String getLivingSound() {
        return "mob.wither.idle";
    }

    @Override
    protected String getHurtSound() {
        return "mob.wither.hurt";
    }

    @Override
    protected String getDeathSound() {
        return "mob.wither.death";
    }

    @Override
    public void onLivingUpdate() {
        this.motionY *= 0.6F;
        if (!this.worldObj.isRemote && this.getWatchedTargetId(0) > 0) {
            Entity var1 = this.worldObj.getEntityByID(this.getWatchedTargetId(0));
            if (var1 != null) {
                if (this.posY < var1.posY || !this.isArmored() && this.posY < var1.posY + 5.0) {
                    if (this.motionY < 0.0) {
                        this.motionY = 0.0;
                    }

                    this.motionY = this.motionY + (0.5 - this.motionY) * 0.6F;
                }

                double var2 = var1.posX - this.posX;
                double var4 = var1.posZ - this.posZ;
                double var6 = var2 * var2 + var4 * var4;
                if (var6 > 9.0) {
                    double var8 = MathHelper.sqrt_double(var6);
                    this.motionX = this.motionX + (var2 / var8 * 0.5 - this.motionX) * 0.6F;
                    this.motionZ = this.motionZ + (var4 / var8 * 0.5 - this.motionZ) * 0.6F;
                }
            }
        }

        if (this.motionX * this.motionX + this.motionZ * this.motionZ > 0.05F) {
            this.rotationYaw = (float)MathHelper.atan2(this.motionZ, this.motionX) * (180.0F / (float)Math.PI) - 90.0F;
        }

        super.onLivingUpdate();

        for (int var20 = 0; var20 < 2; var20++) {
            this.field_82218_g[var20] = this.field_82221_e[var20];
            this.field_82217_f[var20] = this.field_82220_d[var20];
        }

        for (int var21 = 0; var21 < 2; var21++) {
            int var23 = this.getWatchedTargetId(var21 + 1);
            Entity var3 = null;
            if (var23 > 0) {
                var3 = this.worldObj.getEntityByID(var23);
            }

            if (var3 != null) {
                double var27 = this.func_82214_u(var21 + 1);
                double var28 = this.func_82208_v(var21 + 1);
                double var29 = this.func_82213_w(var21 + 1);
                double var10 = var3.posX - var27;
                double var12 = var3.posY + var3.getEyeHeight() - var28;
                double var14 = var3.posZ - var29;
                double var16 = MathHelper.sqrt_double(var10 * var10 + var14 * var14);
                float var18 = (float)(MathHelper.atan2(var14, var10) * 180.0 / Math.PI) - 90.0F;
                float var19 = (float)(-(MathHelper.atan2(var12, var16) * 180.0 / Math.PI));
                this.field_82220_d[var21] = this.func_82204_b(this.field_82220_d[var21], var19, 40.0F);
                this.field_82221_e[var21] = this.func_82204_b(this.field_82221_e[var21], var18, 10.0F);
            } else {
                this.field_82221_e[var21] = this.func_82204_b(this.field_82221_e[var21], this.renderYawOffset, 10.0F);
            }
        }

        boolean var22 = this.isArmored();

        for (int var24 = 0; var24 < 3; var24++) {
            double var26 = this.func_82214_u(var24);
            double var5 = this.func_82208_v(var24);
            double var7 = this.func_82213_w(var24);
            this.worldObj
                .spawnParticle(
                    EnumParticleTypes.SMOKE_NORMAL,
                    var26 + this.rand.nextGaussian() * 0.3F,
                    var5 + this.rand.nextGaussian() * 0.3F,
                    var7 + this.rand.nextGaussian() * 0.3F,
                    0.0,
                    0.0,
                    0.0
                );
            if (var22 && this.worldObj.rand.nextInt(4) == 0) {
                this.worldObj
                    .spawnParticle(
                        EnumParticleTypes.SPELL_MOB,
                        var26 + this.rand.nextGaussian() * 0.3F,
                        var5 + this.rand.nextGaussian() * 0.3F,
                        var7 + this.rand.nextGaussian() * 0.3F,
                        0.7F,
                        0.7F,
                        0.5
                    );
            }
        }

        if (this.getInvulTime() > 0) {
            for (int var25 = 0; var25 < 3; var25++) {
                this.worldObj
                    .spawnParticle(
                        EnumParticleTypes.SPELL_MOB,
                        this.posX + this.rand.nextGaussian() * 1.0,
                        this.posY + this.rand.nextFloat() * 3.3F,
                        this.posZ + this.rand.nextGaussian() * 1.0,
                        0.7F,
                        0.7F,
                        0.9F
                    );
            }
        }
    }

    @Override
    protected void updateAITasks() {
        if (this.getInvulTime() > 0) {
            int var1 = this.getInvulTime() - 1;
            if (var1 <= 0) {
                this.worldObj
                    .newExplosion(
                        this,
                        this.posX,
                        this.posY + this.getEyeHeight(),
                        this.posZ,
                        7.0F,
                        false,
                        this.worldObj.getGameRules().getBoolean("mobGriefing")
                    );
                this.worldObj.playBroadcastSound(1013, new BlockPos(this), 0);
            }

            this.setInvulTime(var1);
            if (this.ticksExisted % 10 == 0) {
                this.heal(10.0F);
            }
        } else {
            super.updateAITasks();

            for (int var13 = 1; var13 < 3; var13++) {
                if (this.ticksExisted >= this.field_82223_h[var13 - 1]) {
                    this.field_82223_h[var13 - 1] = this.ticksExisted + 10 + this.rand.nextInt(10);
                    if (this.worldObj.getDifficulty() == EnumDifficulty.NORMAL
                        || this.worldObj.getDifficulty() == EnumDifficulty.HARD) {
                        int var2 = var13 - 1;
                        int var3 = this.field_82224_i[var13 - 1];
                        this.field_82224_i[var2] = this.field_82224_i[var13 - 1] + 1;
                        if (var3 > 15) {
                            float var4 = 10.0F;
                            float var5 = 5.0F;
                            double var6 = MathHelper.getRandomDoubleInRange(
                                this.rand, this.posX - var4, this.posX + var4
                            );
                            double var8 = MathHelper.getRandomDoubleInRange(
                                this.rand, this.posY - var5, this.posY + var5
                            );
                            double var10 = MathHelper.getRandomDoubleInRange(
                                this.rand, this.posZ - var4, this.posZ + var4
                            );
                            this.launchWitherSkullToCoords(var13 + 1, var6, var8, var10, true);
                            this.field_82224_i[var13 - 1] = 0;
                        }
                    }

                    int var15 = this.getWatchedTargetId(var13);
                    if (var15 > 0) {
                        Entity var18 = this.worldObj.getEntityByID(var15);
                        if (var18 == null
                            || !var18.isEntityAlive()
                            || !(this.getDistanceSqToEntity(var18) <= 900.0)
                            || !this.canEntityBeSeen(var18)) {
                            this.updateWatchedTargetId(var13, 0);
                        } else if (var18 instanceof EntityPlayer && ((EntityPlayer)var18).capabilities.disableDamage) {
                            this.updateWatchedTargetId(var13, 0);
                        } else {
                            this.launchWitherSkullToEntity(var13 + 1, (EntityLivingBase)var18);
                            this.field_82223_h[var13 - 1] = this.ticksExisted + 40 + this.rand.nextInt(20);
                            this.field_82224_i[var13 - 1] = 0;
                        }
                    } else {
                        List var17 = this.worldObj
                            .getEntitiesWithinAABB(
                                EntityLivingBase.class,
                                this.getEntityBoundingBox().expand(20.0, 8.0, 20.0),
                                Predicates.and(attackEntitySelector, EntitySelectors.NOT_SPECTATING)
                            );

                        for (int var20 = 0; var20 < 10 && !var17.isEmpty(); var20++) {
                            EntityLivingBase var22 = (EntityLivingBase)var17.get(this.rand.nextInt(var17.size()));
                            if (var22 != this && var22.isEntityAlive() && this.canEntityBeSeen(var22)) {
                                if (var22 instanceof EntityPlayer) {
                                    if (!((EntityPlayer)var22).capabilities.disableDamage) {
                                        this.updateWatchedTargetId(var13, var22.getEntityId());
                                    }
                                } else {
                                    this.updateWatchedTargetId(var13, var22.getEntityId());
                                }
                                break;
                            }

                            var17.remove(var22);
                        }
                    }
                }
            }

            if (this.getAttackTarget() != null) {
                this.updateWatchedTargetId(0, this.getAttackTarget().getEntityId());
            } else {
                this.updateWatchedTargetId(0, 0);
            }

            if (this.blockBreakCounter > 0) {
                this.blockBreakCounter--;
                if (this.blockBreakCounter == 0 && this.worldObj.getGameRules().getBoolean("mobGriefing")) {
                    int var14 = MathHelper.floor_double(this.posY);
                    int var16 = MathHelper.floor_double(this.posX);
                    int var19 = MathHelper.floor_double(this.posZ);
                    boolean var21 = false;

                    for (int var23 = -1; var23 <= 1; var23++) {
                        for (int var24 = -1; var24 <= 1; var24++) {
                            for (int var7 = 0; var7 <= 3; var7++) {
                                int var25 = var16 + var23;
                                int var9 = var14 + var7;
                                int var26 = var19 + var24;
                                BlockPos var11 = new BlockPos(var25, var9, var26);
                                Block var12 = this.worldObj.getBlockState(var11).getBlock();
                                if (var12.getMaterial() != Material.air && canDestroyBlock(var12)) {
                                    var21 = this.worldObj.destroyBlock(var11, true) || var21;
                                }
                            }
                        }
                    }

                    if (var21) {
                        this.worldObj.playAuxSFXAtEntity((EntityPlayer)null, 1012, new BlockPos(this), 0);
                    }
                }
            }

            if (this.ticksExisted % 20 == 0) {
                this.heal(1.0F);
            }
        }
    }

    public static boolean canDestroyBlock(Block par0) {
        return par0 != Blocks.bedrock
            && par0 != Blocks.end_portal
            && par0 != Blocks.end_portal_frame
            && par0 != Blocks.command_block
            && par0 != Blocks.barrier;
    }

    public void func_82206_m() {
        this.setInvulTime(220);
        this.setHealth(this.getMaxHealth() / 3.0F);
    }

    @Override
    public void setInWeb() {
    }

    @Override
    public int getTotalArmorValue() {
        return 4;
    }

    private double func_82214_u(int par0) {
        if (par0 <= 0) {
            return this.posX;
        }

        float var2 = (this.renderYawOffset + 180 * (par0 - 1)) / 180.0F * (float) Math.PI;
        float var3 = MathHelper.cos(var2);
        return this.posX + var3 * 1.3;
    }

    private double func_82208_v(int par0) {
        return par0 <= 0 ? this.posY + 3.0 : this.posY + 2.2;
    }

    private double func_82213_w(int par0) {
        if (par0 <= 0) {
            return this.posZ;
        }

        float var2 = (this.renderYawOffset + 180 * (par0 - 1)) / 180.0F * (float) Math.PI;
        float var3 = MathHelper.sin(var2);
        return this.posZ + var3 * 1.3;
    }

    private float func_82204_b(float par0, float par1, float par2) {
        float var4 = MathHelper.wrapAngleTo180_float(par1 - par0);
        if (var4 > par2) {
            var4 = par2;
        }

        if (var4 < -par2) {
            var4 = -par2;
        }

        return par0 + var4;
    }

    private void launchWitherSkullToEntity(int par0, EntityLivingBase par1) {
        this.launchWitherSkullToCoords(
            par0,
            par1.posX,
            par1.posY + par1.getEyeHeight() * 0.5,
            par1.posZ,
            par0 == 0 && this.rand.nextFloat() < 0.001F
        );
    }

    private void launchWitherSkullToCoords(int par0, double par1, double par2, double par3, boolean par4) {
        this.worldObj.playAuxSFXAtEntity((EntityPlayer)null, 1014, new BlockPos(this), 0);
        double var9 = this.func_82214_u(par0);
        double var11 = this.func_82208_v(par0);
        double var13 = this.func_82213_w(par0);
        double var15 = par1 - var9;
        double var17 = par3 - var11;
        double var19 = par3 - var13;
        EntityWitherSkull var21 = new EntityWitherSkull(this.worldObj, this, var15, var17, var19);
        if (par4) {
            var21.setInvulnerable(true);
        }

        var21.posY = var11;
        var21.posX = var9;
        var21.posZ = var13;
        this.worldObj.spawnEntityInWorld(var21);
    }

    @Override
    public void attackEntityWithRangedAttack(EntityLivingBase par0, float par1) {
        this.launchWitherSkullToEntity(0, par0);
    }

    @Override
    public boolean attackEntityFrom(DamageSource par0, float par1) {
        if (this.isEntityInvulnerable(par0)) {
            return false;
        }

        if (par0 == DamageSource.drown || par0.getEntity() instanceof EntityWither) {
            return false;
        }

        if (this.getInvulTime() > 0 && par0 != DamageSource.outOfWorld) {
            return false;
        }

        if (this.isArmored()) {
            Entity var3 = par0.getSourceOfDamage();
            if (var3 instanceof EntityArrow) {
                return false;
            }
        }

        Entity var5 = par0.getEntity();
        if (var5 != null
            && !(var5 instanceof EntityPlayer)
            && var5 instanceof EntityLivingBase
            && ((EntityLivingBase)var5).getCreatureAttribute() == this.getCreatureAttribute()) {
            return false;
        }

        if (this.blockBreakCounter <= 0) {
            this.blockBreakCounter = 20;
        }

        for (int var4 = 0; var4 < this.field_82224_i.length; var4++) {
            this.field_82224_i[var4] = this.field_82224_i[var4] + 3;
        }

        return super.attackEntityFrom(par0, par1);
    }

    @Override
    protected void dropFewItems(boolean par0, int par1) {
        EntityItem var3 = this.dropItem(Items.nether_star, 1);
        if (var3 != null) {
            var3.setNoDespawn();
        }

        if (!this.worldObj.isRemote) {
            for (EntityPlayer var5 : this.worldObj
                .getEntitiesWithinAABB(EntityPlayer.class, this.getEntityBoundingBox().expand(50.0, 100.0, 50.0))) {
                var5.triggerAchievement(AchievementList.killWither);
            }
        }
    }

    @Override
    protected void despawnEntity() {
        this.entityAge = 0;
    }

    @Override
    public int getBrightnessForRender(float par0) {
        return 15728880;
    }

    @Override
    public void fall(float par0, float par1) {
    }

    @Override
    public void addPotionEffect(PotionEffect par0) {
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(300.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.6F);
        this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(40.0);
    }

    public float func_82207_a(int par0) {
        return this.field_82221_e[par0];
    }

    public float func_82210_r(int par0) {
        return this.field_82220_d[par0];
    }

    public int getInvulTime() {
        return this.dataWatcher.getWatchableObjectInt(20);
    }

    public void setInvulTime(int par0) {
        this.dataWatcher.updateObject(20, par0);
    }

    public int getWatchedTargetId(int par0) {
        return this.dataWatcher.getWatchableObjectInt(17 + par0);
    }

    public void updateWatchedTargetId(int par0, int par1) {
        this.dataWatcher.updateObject(17 + par0, par1);
    }

    public boolean isArmored() {
        return this.getHealth() <= this.getMaxHealth() / 2.0F;
    }

    @Override
    public EnumCreatureAttribute getCreatureAttribute() {
        return EnumCreatureAttribute.UNDEAD;
    }

    @Override
    public void mountEntity(Entity par0) {
        this.ridingEntity = null;
    }
}
