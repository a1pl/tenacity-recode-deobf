package net.minecraft.entity.monster;

import com.google.common.base.Predicate;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.ai.EntityAIDefendVillage;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookAtVillager;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMoveThroughVillage;
import net.minecraft.entity.ai.EntityAIMoveTowardsRestriction;
import net.minecraft.entity.ai.EntityAIMoveTowardsTarget;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.village.Village;
import net.minecraft.world.World;

public class EntityIronGolem extends EntityGolem {
    private int homeCheckTimer;
    Village villageObj;
    private int attackTimer;
    private int holdRoseTick;

    public EntityIronGolem(World par0) {
        super(par0);
        this.setSize(1.4F, 2.9F);
        ((PathNavigateGround)this.getNavigator()).setAvoidsWater(true);
        this.tasks.addTask(1, new EntityAIAttackOnCollide(this, 1.0, true));
        this.tasks.addTask(2, new EntityAIMoveTowardsTarget(this, 0.9, 32.0F));
        this.tasks.addTask(3, new EntityAIMoveThroughVillage(this, 0.6, true));
        this.tasks.addTask(4, new EntityAIMoveTowardsRestriction(this, 1.0));
        this.tasks.addTask(5, new EntityAILookAtVillager(this));
        this.tasks.addTask(6, new EntityAIWander(this, 0.6));
        this.tasks.addTask(7, new EntityAIWatchClosest(this, EntityPlayer.class, 6.0F));
        this.tasks.addTask(8, new EntityAILookIdle(this));
        this.targetTasks.addTask(1, new EntityAIDefendVillage(this));
        this.targetTasks.addTask(2, new EntityAIHurtByTarget(this, false));
        this.targetTasks
            .addTask(
                3,
                new EntityIronGolem.AINearestAttackableTargetNonCreeper<>(
                    this, EntityLiving.class, 10, false, true, IMob.VISIBLE_MOB_SELECTOR
                )
            );
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(16, (byte)0);
    }

    @Override
    protected void updateAITasks() {
        if (--this.homeCheckTimer <= 0) {
            this.homeCheckTimer = 70 + this.rand.nextInt(50);
            this.villageObj = this.worldObj.getVillageCollection().getNearestVillage(new BlockPos(this), 32);
            if (this.villageObj == null) {
                this.detachHome();
            } else {
                BlockPos var1 = this.villageObj.getCenter();
                this.setHomePosAndDistance(var1, (int)(this.villageObj.getVillageRadius() * 0.6F));
            }
        }

        super.updateAITasks();
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(100.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.25);
    }

    @Override
    protected int decreaseAirSupply(int par0) {
        return par0;
    }

    @Override
    protected void collideWithEntity(Entity par0) {
        if (par0 instanceof IMob && !(par0 instanceof EntityCreeper) && this.getRNG().nextInt(20) == 0) {
            this.setAttackTarget((EntityLivingBase)par0);
        }

        super.collideWithEntity(par0);
    }

    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.attackTimer > 0) {
            this.attackTimer--;
        }

        if (this.holdRoseTick > 0) {
            this.holdRoseTick--;
        }

        if (this.motionX * this.motionX + this.motionZ * this.motionZ > 2.5000003E-7F && this.rand.nextInt(5) == 0) {
            int var1 = MathHelper.floor_double(this.posX);
            int var2 = MathHelper.floor_double(this.posY - 0.2F);
            int var3 = MathHelper.floor_double(this.posZ);
            IBlockState var4 = this.worldObj.getBlockState(new BlockPos(var1, var2, var3));
            Block var5 = var4.getBlock();
            if (var5.getMaterial() != Material.air) {
                this.worldObj
                    .spawnParticle(
                        EnumParticleTypes.BLOCK_CRACK,
                        this.posX + (this.rand.nextFloat() - 0.5) * this.width,
                        this.getEntityBoundingBox().minY + 0.1,
                        this.posZ + (this.rand.nextFloat() - 0.5) * this.width,
                        4.0 * (this.rand.nextFloat() - 0.5),
                        0.5,
                        (this.rand.nextFloat() - 0.5) * 4.0,
                        Block.getStateId(var4)
                    );
            }
        }
    }

    @Override
    public boolean canAttackClass(Class<? extends EntityLivingBase> par0) {
        return this.isPlayerCreated() && EntityPlayer.class.isAssignableFrom(par0)
            ? false
            : (par0 == EntityCreeper.class ? false : super.canAttackClass(par0));
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        super.writeEntityToNBT(par0);
        par0.setBoolean("PlayerCreated", this.isPlayerCreated());
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        super.readEntityFromNBT(par0);
        this.setPlayerCreated(par0.getBoolean("PlayerCreated"));
    }

    @Override
    public boolean attackEntityAsMob(Entity par0) {
        this.attackTimer = 10;
        this.worldObj.setEntityState(this, (byte)4);
        boolean var2 = par0.attackEntityFrom(DamageSource.causeMobDamage(this), 7 + this.rand.nextInt(15));
        if (var2) {
            par0.motionY += 0.4F;
            this.applyEnchantments(this, par0);
        }

        this.playSound("mob.irongolem.throw", 1.0F, 1.0F);
        return var2;
    }

    @Override
    public void handleStatusUpdate(byte par0) {
        if (par0 == 4) {
            this.attackTimer = 10;
            this.playSound("mob.irongolem.throw", 1.0F, 1.0F);
        } else if (par0 == 11) {
            this.holdRoseTick = 400;
        } else {
            super.handleStatusUpdate(par0);
        }
    }

    public Village getVillage() {
        return this.villageObj;
    }

    public int getAttackTimer() {
        return this.attackTimer;
    }

    public void setHoldingRose(boolean par0) {
        this.holdRoseTick = par0 ? 400 : 0;
        this.worldObj.setEntityState(this, (byte)11);
    }

    @Override
    protected String getHurtSound() {
        return "mob.irongolem.hit";
    }

    @Override
    protected String getDeathSound() {
        return "mob.irongolem.death";
    }

    @Override
    protected void playStepSound(BlockPos par0, Block par1) {
        this.playSound("mob.irongolem.walk", 1.0F, 1.0F);
    }

    @Override
    protected void dropFewItems(boolean par0, int par1) {
        int var3 = this.rand.nextInt(3);

        for (int var4 = 0; var4 < var3; var4++) {
            this.dropItemWithOffset(
                Item.getItemFromBlock(Blocks.red_flower), 1, BlockFlower.EnumFlowerType.POPPY.getMeta()
            );
        }

        int var6 = 3 + this.rand.nextInt(3);

        for (int var5 = 0; var5 < var6; var5++) {
            this.dropItem(Items.iron_ingot, 1);
        }
    }

    public int getHoldRoseTick() {
        return this.holdRoseTick;
    }

    public boolean isPlayerCreated() {
        return (this.dataWatcher.getWatchableObjectByte(16) & 1) != 0;
    }

    public void setPlayerCreated(boolean par0) {
        byte var2 = this.dataWatcher.getWatchableObjectByte(16);
        if (par0) {
            this.dataWatcher.updateObject(16, (byte)(var2 | 1));
        } else {
            this.dataWatcher.updateObject(16, (byte)(var2 & -2));
        }
    }

    @Override
    public void onDeath(DamageSource par0) {
        if (!this.isPlayerCreated() && this.attackingPlayer != null && this.villageObj != null) {
            this.villageObj.setReputationForPlayer(this.attackingPlayer.getName(), -5);
        }

        super.onDeath(par0);
    }

    static class AINearestAttackableTargetNonCreeper<T extends EntityLivingBase>
        extends EntityAINearestAttackableTarget<T> {
        public AINearestAttackableTargetNonCreeper(
            EntityCreature par0, Class<T> par1, int par2, boolean par3, boolean par4, Predicate<? super T> par5
        ) {
            super(par0, par1, par2, par3, par4, par5);
            this.targetEntitySelector = new Predicate<T>() {
                public boolean apply(T par0) {
                    if (par5 != null && !par5.apply(par0)) {
                        return false;
                    }

                    if (par0 instanceof EntityCreeper) {
                        return false;
                    }

                    if (par0 instanceof EntityPlayer) {
                        double var2 = AINearestAttackableTargetNonCreeper.this.getTargetDistance();
                        if (par0.isSneaking()) {
                            var2 *= 0.8F;
                        }

                        if (par0.isInvisible()) {
                            float var4 = ((EntityPlayer)par0).getArmorVisibility();
                            if (var4 < 0.1F) {
                                var4 = 0.1F;
                            }

                            var2 *= 0.7F * var4;
                        }

                        if (par0.getDistanceToEntity(par0) > var2) {
                            return false;
                        }
                    }

                    return AINearestAttackableTargetNonCreeper.this.isSuitableTarget(par0, false);
                }
            };
        }
    }
}
