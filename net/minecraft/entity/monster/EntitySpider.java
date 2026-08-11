package net.minecraft.entity.monster;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILeapAtTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.pathfinding.PathNavigateClimber;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.BlockPos;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;

public class EntitySpider extends EntityMob {
    public EntitySpider(World par0) {
        super(par0);
        this.setSize(1.4F, 0.9F);
        this.tasks.addTask(1, new EntityAISwimming(this));
        this.tasks.addTask(3, new EntityAILeapAtTarget(this, 0.4F));
        this.tasks.addTask(4, new EntitySpider.AISpiderAttack(this, EntityPlayer.class));
        this.tasks.addTask(4, new EntitySpider.AISpiderAttack(this, EntityIronGolem.class));
        this.tasks.addTask(5, new EntityAIWander(this, 0.8));
        this.tasks.addTask(6, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
        this.tasks.addTask(6, new EntityAILookIdle(this));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, false));
        this.targetTasks.addTask(2, new EntitySpider.AISpiderTarget<>(this, EntityPlayer.class));
        this.targetTasks.addTask(3, new EntitySpider.AISpiderTarget<>(this, EntityIronGolem.class));
    }

    @Override
    public double getMountedYOffset() {
        return this.height * 0.5F;
    }

    @Override
    protected PathNavigate getNewNavigator(World par0) {
        return new PathNavigateClimber(this, par0);
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(16, new Byte((byte)0));
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.worldObj.isRemote) {
            this.setBesideClimbableBlock(this.isCollidedHorizontally);
        }
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(16.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.3F);
    }

    @Override
    protected String getLivingSound() {
        return "mob.spider.say";
    }

    @Override
    protected String getHurtSound() {
        return "mob.spider.say";
    }

    @Override
    protected String getDeathSound() {
        return "mob.spider.death";
    }

    @Override
    protected void playStepSound(BlockPos par0, Block par1) {
        this.playSound("mob.spider.step", 0.15F, 1.0F);
    }

    @Override
    protected Item getDropItem() {
        return Items.string;
    }

    @Override
    protected void dropFewItems(boolean par0, int par1) {
        super.dropFewItems(par0, par1);
        if (par0 && (this.rand.nextInt(3) == 0 || this.rand.nextInt(1 + par1) > 0)) {
            this.dropItem(Items.spider_eye, 1);
        }
    }

    @Override
    public boolean isOnLadder() {
        return this.isBesideClimbableBlock();
    }

    @Override
    public void setInWeb() {
    }

    @Override
    public EnumCreatureAttribute getCreatureAttribute() {
        return EnumCreatureAttribute.ARTHROPOD;
    }

    @Override
    public boolean isPotionApplicable(PotionEffect par0) {
        return par0.getPotionID() == Potion.poison.id ? false : super.isPotionApplicable(par0);
    }

    public boolean isBesideClimbableBlock() {
        return (this.dataWatcher.getWatchableObjectByte(16) & 1) != 0;
    }

    public void setBesideClimbableBlock(boolean par0) {
        byte var2 = this.dataWatcher.getWatchableObjectByte(16);
        if (par0) {
            var2 = (byte)(var2 | 1);
        } else {
            var2 = (byte)(var2 & -2);
        }

        this.dataWatcher.updateObject(16, var2);
    }

    @Override
    public IEntityLivingData onInitialSpawn(DifficultyInstance par0, IEntityLivingData par1) {
        par1 = super.onInitialSpawn(par0, par1);
        if (this.worldObj.rand.nextInt(100) == 0) {
            EntitySkeleton var3 = new EntitySkeleton(this.worldObj);
            var3.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0F);
            var3.onInitialSpawn(par0, (IEntityLivingData)null);
            this.worldObj.spawnEntityInWorld(var3);
            var3.mountEntity(this);
        }

        if (par1 == null) {
            par1 = new EntitySpider.GroupData();
            if (this.worldObj.getDifficulty() == EnumDifficulty.HARD
                && this.worldObj.rand.nextFloat() < 0.1F * par0.getClampedAdditionalDifficulty()) {
                ((EntitySpider.GroupData)par1).func_111104_a(this.worldObj.rand);
            }
        }

        if (par1 instanceof EntitySpider.GroupData) {
            int var5 = ((EntitySpider.GroupData)par1).potionEffectId;
            if (var5 > 0 && Potion.potionTypes[var5] != null) {
                this.addPotionEffect(new PotionEffect(var5, Integer.MAX_VALUE));
            }
        }

        return par1;
    }

    @Override
    public float getEyeHeight() {
        return 0.65F;
    }

    static class AISpiderAttack extends EntityAIAttackOnCollide {
        public AISpiderAttack(EntitySpider par0, Class<? extends Entity> par1) {
            super(par0, par1, 1.0, true);
        }

        @Override
        public boolean continueExecuting() {
            float var1 = this.attacker.getBrightness(1.0F);
            if (var1 >= 0.5F && this.attacker.getRNG().nextInt(100) == 0) {
                this.attacker.setAttackTarget((EntityLivingBase)null);
                return false;
            } else {
                return super.continueExecuting();
            }
        }

        @Override
        protected double func_179512_a(EntityLivingBase par0) {
            return 4.0F + par0.width;
        }
    }

    static class AISpiderTarget<T extends EntityLivingBase> extends EntityAINearestAttackableTarget {
        public AISpiderTarget(EntitySpider par0, Class<T> par1) {
            super(par0, par1, true);
        }

        @Override
        public boolean shouldExecute() {
            float var1 = this.taskOwner.getBrightness(1.0F);
            return var1 >= 0.5F ? false : super.shouldExecute();
        }
    }

    public static class GroupData implements IEntityLivingData {
        public int potionEffectId;

        public void func_111104_a(Random par0) {
            int var2 = par0.nextInt(5);
            if (var2 <= 1) {
                this.potionEffectId = Potion.moveSpeed.id;
            } else if (var2 <= 2) {
                this.potionEffectId = Potion.damageBoost.id;
            } else if (var2 <= 3) {
                this.potionEffectId = Potion.regeneration.id;
            } else if (var2 <= 4) {
                this.potionEffectId = Potion.invisibility.id;
            }
        }
    }
}
