package net.minecraft.entity.passive;

import net.minecraft.block.Block;
import net.minecraft.block.BlockCarrot;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.ai.EntityAIAvoidEntity;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAIMate;
import net.minecraft.entity.ai.EntityAIMoveToBlock;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.EntityJumpHelper;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.pathfinding.PathEntity;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.util.StatCollector;
import net.minecraft.util.Vec3;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;

public class EntityRabbit extends EntityAnimal {
    private EntityRabbit.AIAvoidEntity<EntityWolf> aiAvoidWolves;
    private int field_175540_bm = 0;
    private int field_175535_bn = 0;
    private boolean field_175536_bo = false;
    private boolean field_175537_bp = false;
    private int currentMoveTypeDuration = 0;
    private EntityRabbit.EnumMoveType moveType = EntityRabbit.EnumMoveType.HOP;
    private int carrotTicks = 0;
    private EntityPlayer field_175543_bt = null;

    public EntityRabbit(World par0) {
        super(par0);
        this.setSize(0.6F, 0.7F);
        this.jumpHelper = new EntityRabbit.RabbitJumpHelper(this);
        this.moveHelper = new EntityRabbit.RabbitMoveHelper(this);
        ((PathNavigateGround)this.getNavigator()).setAvoidsWater(true);
        this.navigator.setHeightRequirement(2.5F);
        this.tasks.addTask(1, new EntityAISwimming(this));
        this.tasks.addTask(1, new EntityRabbit.AIPanic(this, 1.33));
        this.tasks.addTask(2, new EntityAITempt(this, 1.0, Items.carrot, false));
        this.tasks.addTask(2, new EntityAITempt(this, 1.0, Items.golden_carrot, false));
        this.tasks.addTask(2, new EntityAITempt(this, 1.0, Item.getItemFromBlock(Blocks.yellow_flower), false));
        this.tasks.addTask(3, new EntityAIMate(this, 0.8));
        this.tasks.addTask(5, new EntityRabbit.AIRaidFarm(this));
        this.tasks.addTask(5, new EntityAIWander(this, 0.6));
        this.tasks.addTask(11, new EntityAIWatchClosest(this, EntityPlayer.class, 10.0F));
        this.aiAvoidWolves = new EntityRabbit.AIAvoidEntity<>(this, EntityWolf.class, 16.0F, 1.33, 1.33);
        this.tasks.addTask(4, this.aiAvoidWolves);
        this.setMovementSpeed(0.0);
    }

    @Override
    protected float getJumpUpwardsMotion() {
        return this.moveHelper.isUpdating() && this.moveHelper.getY() > this.posY + 0.5
            ? 0.5F
            : this.moveType.func_180074_b();
    }

    public void setMoveType(EntityRabbit.EnumMoveType par0) {
        this.moveType = par0;
    }

    public float func_175521_o(float par0) {
        return this.field_175535_bn == 0 ? 0.0F : (this.field_175540_bm + par0) / this.field_175535_bn;
    }

    public void setMovementSpeed(double par0) {
        this.getNavigator().setSpeed(par0);
        this.moveHelper.setMoveTo(this.moveHelper.getX(), this.moveHelper.getY(), this.moveHelper.getZ(), par0);
    }

    public void setJumping(boolean par0, EntityRabbit.EnumMoveType par1) {
        super.setJumping(par0);
        if (!par0) {
            if (this.moveType == EntityRabbit.EnumMoveType.ATTACK) {
                this.moveType = EntityRabbit.EnumMoveType.HOP;
            }
        } else {
            this.setMovementSpeed(1.5 * par1.getSpeed());
            this.playSound(
                this.getJumpingSound(),
                this.getSoundVolume(),
                ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F + 1.0F) * 0.8F
            );
        }

        this.field_175536_bo = par0;
    }

    public void doMovementAction(EntityRabbit.EnumMoveType par0) {
        this.setJumping(true, par0);
        this.field_175535_bn = par0.func_180073_d();
        this.field_175540_bm = 0;
    }

    public boolean func_175523_cj() {
        return this.field_175536_bo;
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(18, (byte)0);
    }

    @Override
    public void updateAITasks() {
        if (this.moveHelper.getSpeed() > 0.8) {
            this.setMoveType(EntityRabbit.EnumMoveType.SPRINT);
        } else if (this.moveType != EntityRabbit.EnumMoveType.ATTACK) {
            this.setMoveType(EntityRabbit.EnumMoveType.HOP);
        }

        if (this.currentMoveTypeDuration > 0) {
            this.currentMoveTypeDuration--;
        }

        if (this.carrotTicks > 0) {
            this.carrotTicks = this.carrotTicks - this.rand.nextInt(3);
            if (this.carrotTicks < 0) {
                this.carrotTicks = 0;
            }
        }

        if (this.onGround) {
            if (!this.field_175537_bp) {
                this.setJumping(false, EntityRabbit.EnumMoveType.NONE);
                this.func_175517_cu();
            }

            if (this.getRabbitType() == 99 && this.currentMoveTypeDuration == 0) {
                EntityLivingBase var1 = this.getAttackTarget();
                if (var1 != null && this.getDistanceSqToEntity(var1) < 16.0) {
                    this.calculateRotationYaw(var1.posX, var1.posZ);
                    this.moveHelper.setMoveTo(var1.posX, var1.posY, var1.posZ, this.moveHelper.getSpeed());
                    this.doMovementAction(EntityRabbit.EnumMoveType.ATTACK);
                    this.field_175537_bp = true;
                }
            }

            EntityRabbit.RabbitJumpHelper var4 = (EntityRabbit.RabbitJumpHelper)this.jumpHelper;
            if (!var4.getIsJumping()) {
                if (this.moveHelper.isUpdating() && this.currentMoveTypeDuration == 0) {
                    PathEntity var2 = this.navigator.getPath();
                    Vec3 var3 = new Vec3(this.moveHelper.getX(), this.moveHelper.getY(), this.moveHelper.getZ());
                    if (var2 != null && var2.getCurrentPathIndex() < var2.getCurrentPathLength()) {
                        var3 = var2.getPosition(this);
                    }

                    this.calculateRotationYaw(var3.xCoord, var3.zCoord);
                    this.doMovementAction(this.moveType);
                }
            } else if (!var4.func_180065_d()) {
                this.func_175518_cr();
            }
        }

        this.field_175537_bp = this.onGround;
    }

    @Override
    public void spawnRunningParticles() {
    }

    private void calculateRotationYaw(double par0, double par1) {
        this.rotationYaw = (float)(MathHelper.atan2(par1 - this.posZ, par0 - this.posX) * 180.0 / Math.PI) - 90.0F;
    }

    private void func_175518_cr() {
        ((EntityRabbit.RabbitJumpHelper)this.jumpHelper).func_180066_a(true);
    }

    private void func_175520_cs() {
        ((EntityRabbit.RabbitJumpHelper)this.jumpHelper).func_180066_a(false);
    }

    private void updateMoveTypeDuration() {
        this.currentMoveTypeDuration = this.getMoveTypeDuration();
    }

    private void func_175517_cu() {
        this.updateMoveTypeDuration();
        this.func_175520_cs();
    }

    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.field_175540_bm != this.field_175535_bn) {
            if (this.field_175540_bm == 0 && !this.worldObj.isRemote) {
                this.worldObj.setEntityState(this, (byte)1);
            }

            this.field_175540_bm++;
        } else if (this.field_175535_bn != 0) {
            this.field_175540_bm = 0;
            this.field_175535_bn = 0;
        }
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(10.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.3F);
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        super.writeEntityToNBT(par0);
        par0.setInteger("RabbitType", this.getRabbitType());
        par0.setInteger("MoreCarrotTicks", this.carrotTicks);
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        super.readEntityFromNBT(par0);
        this.setRabbitType(par0.getInteger("RabbitType"));
        this.carrotTicks = par0.getInteger("MoreCarrotTicks");
    }

    protected String getJumpingSound() {
        return "mob.rabbit.hop";
    }

    @Override
    protected String getLivingSound() {
        return "mob.rabbit.idle";
    }

    @Override
    protected String getHurtSound() {
        return "mob.rabbit.hurt";
    }

    @Override
    protected String getDeathSound() {
        return "mob.rabbit.death";
    }

    @Override
    public boolean attackEntityAsMob(Entity par0) {
        if (this.getRabbitType() == 99) {
            this.playSound("mob.attack", 1.0F, (this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F + 1.0F);
            return par0.attackEntityFrom(DamageSource.causeMobDamage(this), 8.0F);
        } else {
            return par0.attackEntityFrom(DamageSource.causeMobDamage(this), 3.0F);
        }
    }

    @Override
    public int getTotalArmorValue() {
        return this.getRabbitType() == 99 ? 8 : super.getTotalArmorValue();
    }

    @Override
    public boolean attackEntityFrom(DamageSource par0, float par1) {
        return this.isEntityInvulnerable(par0) ? false : super.attackEntityFrom(par0, par1);
    }

    @Override
    protected void addRandomDrop() {
        this.entityDropItem(new ItemStack(Items.rabbit_foot, 1), 0.0F);
    }

    @Override
    protected void dropFewItems(boolean par0, int par1) {
        int var3 = this.rand.nextInt(2) + this.rand.nextInt(1 + par1);

        for (int var4 = 0; var4 < var3; var4++) {
            this.dropItem(Items.rabbit_hide, 1);
        }

        var3 = this.rand.nextInt(2);

        for (int var6 = 0; var6 < var3; var6++) {
            if (this.isBurning()) {
                this.dropItem(Items.cooked_rabbit, 1);
            } else {
                this.dropItem(Items.rabbit, 1);
            }
        }
    }

    private boolean isRabbitBreedingItem(Item par0) {
        return par0 == Items.carrot
            || par0 == Items.golden_carrot
            || par0 == Item.getItemFromBlock(Blocks.yellow_flower);
    }

    public EntityRabbit createChild(EntityAgeable par0) {
        EntityRabbit var2 = new EntityRabbit(this.worldObj);
        if (par0 instanceof EntityRabbit) {
            var2.setRabbitType(this.rand.nextBoolean() ? this.getRabbitType() : ((EntityRabbit)par0).getRabbitType());
        }

        return var2;
    }

    @Override
    public boolean isBreedingItem(ItemStack par0) {
        return par0 != null && this.isRabbitBreedingItem(par0.getItem());
    }

    public int getRabbitType() {
        return this.dataWatcher.getWatchableObjectByte(18);
    }

    public void setRabbitType(int par0) {
        if (par0 == 99) {
            this.tasks.removeTask(this.aiAvoidWolves);
            this.tasks.addTask(4, new EntityRabbit.AIEvilAttack(this));
            this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, false));
            this.targetTasks.addTask(2, new EntityAINearestAttackableTarget<>(this, EntityPlayer.class, true));
            this.targetTasks.addTask(2, new EntityAINearestAttackableTarget<>(this, EntityWolf.class, true));
            if (!this.hasCustomName()) {
                this.setCustomNameTag(StatCollector.translateToLocal("entity.KillerBunny.name"));
            }
        }

        this.dataWatcher.updateObject(18, (byte)par0);
    }

    @Override
    public IEntityLivingData onInitialSpawn(DifficultyInstance par0, IEntityLivingData par1) {
        par1 = super.onInitialSpawn(par0, par1);
        int var3 = this.rand.nextInt(6);
        boolean var4 = false;
        if (par1 instanceof EntityRabbit.RabbitTypeData) {
            var3 = ((EntityRabbit.RabbitTypeData)par1).typeData;
            var4 = true;
        } else {
            par1 = new EntityRabbit.RabbitTypeData(var3);
        }

        this.setRabbitType(var3);
        if (var4) {
            this.setGrowingAge(-24000);
        }

        return par1;
    }

    private boolean isCarrotEaten() {
        return this.carrotTicks == 0;
    }

    protected int getMoveTypeDuration() {
        return this.moveType.getDuration();
    }

    protected void createEatingParticles() {
        this.worldObj
            .spawnParticle(
                EnumParticleTypes.BLOCK_DUST,
                this.posX + this.rand.nextFloat() * this.width * 2.0F - this.width,
                this.posY + 0.5 + this.rand.nextFloat() * this.height,
                this.posZ + this.rand.nextFloat() * this.width * 2.0F - this.width,
                0.0,
                0.0,
                0.0,
                Block.getStateId(Blocks.carrots.getStateFromMeta(7))
            );
        this.carrotTicks = 100;
    }

    @Override
    public void handleStatusUpdate(byte par0) {
        if (par0 == 1) {
            this.createRunningParticles();
            this.field_175535_bn = 10;
            this.field_175540_bm = 0;
        } else {
            super.handleStatusUpdate(par0);
        }
    }

    static class AIAvoidEntity<T extends Entity> extends EntityAIAvoidEntity<T> {
        private EntityRabbit entityInstance;

        public AIAvoidEntity(EntityRabbit par0, Class<T> par1, float par2, double par3, double par4) {
            super(par0, par1, par2, par3, par4);
            this.entityInstance = par0;
        }

        @Override
        public void updateTask() {
            super.updateTask();
        }
    }

    static class AIEvilAttack extends EntityAIAttackOnCollide {
        public AIEvilAttack(EntityRabbit par0) {
            super(par0, EntityLivingBase.class, 1.4, true);
        }

        @Override
        protected double func_179512_a(EntityLivingBase par0) {
            return 4.0F + par0.width;
        }
    }

    static class AIPanic extends EntityAIPanic {
        private EntityRabbit theEntity;

        public AIPanic(EntityRabbit par0, double par1) {
            super(par0, par1);
            this.theEntity = par0;
        }

        @Override
        public void updateTask() {
            super.updateTask();
            this.theEntity.setMovementSpeed(this.speed);
        }
    }

    static class AIRaidFarm extends EntityAIMoveToBlock {
        private final EntityRabbit rabbit;
        private boolean field_179498_d;
        private boolean field_179499_e = false;

        public AIRaidFarm(EntityRabbit par0) {
            super(par0, 0.7F, 16);
            this.rabbit = par0;
        }

        @Override
        public boolean shouldExecute() {
            if (this.runDelay <= 0) {
                if (!this.rabbit.worldObj.getGameRules().getBoolean("mobGriefing")) {
                    return false;
                }

                this.field_179499_e = false;
                this.field_179498_d = this.rabbit.isCarrotEaten();
            }

            return super.shouldExecute();
        }

        @Override
        public boolean continueExecuting() {
            return this.field_179499_e && super.continueExecuting();
        }

        @Override
        public void startExecuting() {
            super.startExecuting();
        }

        @Override
        public void resetTask() {
            super.resetTask();
        }

        @Override
        public void updateTask() {
            super.updateTask();
            this.rabbit
                .getLookHelper()
                .setLookPosition(
                    this.destinationBlock.getX() + 0.5,
                    this.destinationBlock.getY() + 1,
                    this.destinationBlock.getZ() + 0.5,
                    10.0F,
                    this.rabbit.getVerticalFaceSpeed()
                );
            if (this.getIsAboveDestination()) {
                World var1 = this.rabbit.worldObj;
                BlockPos var2 = this.destinationBlock.up();
                IBlockState var3 = var1.getBlockState(var2);
                Block var4 = var3.getBlock();
                if (this.field_179499_e && var4 instanceof BlockCarrot && var3.getValue(BlockCarrot.AGE) == 7) {
                    var1.setBlockState(var2, Blocks.air.getDefaultState(), 2);
                    var1.destroyBlock(var2, true);
                    this.rabbit.createEatingParticles();
                }

                this.field_179499_e = false;
                this.runDelay = 10;
            }
        }

        @Override
        protected boolean shouldMoveTo(World par0, BlockPos par1) {
            Block var3 = par0.getBlockState(par1).getBlock();
            if (var3 == Blocks.farmland) {
                par1 = par1.up();
                IBlockState var4 = par0.getBlockState(par1);
                var3 = var4.getBlock();
                if (var3 instanceof BlockCarrot
                    && var4.getValue(BlockCarrot.AGE) == 7
                    && this.field_179498_d
                    && !this.field_179499_e) {
                    this.field_179499_e = true;
                    return true;
                }
            }

            return false;
        }
    }

    enum EnumMoveType {
        NONE(0.0F, 0.0F, 30, 1),
        HOP(0.8F, 0.2F, 20, 10),
        STEP(1.0F, 0.45F, 14, 14),
        SPRINT(1.75F, 0.4F, 1, 8),
        ATTACK(2.0F, 0.7F, 7, 8);

        private final float speed;
        private final float field_180077_g;
        private final int duration;
        private final int field_180085_i;

        EnumMoveType(float par2, float par3, int par4, int par5) {
            this.speed = par2;
            this.field_180077_g = par3;
            this.duration = par4;
            this.field_180085_i = par5;
        }

        public float getSpeed() {
            return this.speed;
        }

        public float func_180074_b() {
            return this.field_180077_g;
        }

        public int getDuration() {
            return this.duration;
        }

        public int func_180073_d() {
            return this.field_180085_i;
        }
    }

    public class RabbitJumpHelper extends EntityJumpHelper {
        private EntityRabbit theEntity;
        private boolean field_180068_d = false;

        public RabbitJumpHelper(EntityRabbit par1) {
            super(par1);
            this.theEntity = par1;
        }

        public boolean getIsJumping() {
            return this.isJumping;
        }

        public boolean func_180065_d() {
            return this.field_180068_d;
        }

        public void func_180066_a(boolean par0) {
            this.field_180068_d = par0;
        }

        @Override
        public void doJump() {
            if (this.isJumping) {
                this.theEntity.doMovementAction(EntityRabbit.EnumMoveType.STEP);
                this.isJumping = false;
            }
        }
    }

    static class RabbitMoveHelper extends EntityMoveHelper {
        private EntityRabbit theEntity;

        public RabbitMoveHelper(EntityRabbit par0) {
            super(par0);
            this.theEntity = par0;
        }

        @Override
        public void onUpdateMoveHelper() {
            if (this.theEntity.onGround && !this.theEntity.func_175523_cj()) {
                this.theEntity.setMovementSpeed(0.0);
            }

            super.onUpdateMoveHelper();
        }
    }

    public static class RabbitTypeData implements IEntityLivingData {
        public int typeData;

        public RabbitTypeData(int par0) {
            this.typeData = par0;
        }
    }
}
