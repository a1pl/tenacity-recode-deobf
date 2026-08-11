package net.minecraft.entity.monster;

import java.util.Calendar;
import java.util.List;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.ai.EntityAIBreakDoor;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMoveThroughVillage;
import net.minecraft.entity.ai.EntityAIMoveTowardsRestriction;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.ai.attributes.RangedAttribute;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.MathHelper;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;

public class EntityZombie extends EntityMob {
    protected static final IAttribute reinforcementChance = new RangedAttribute(
            (IAttribute)null, "zombie.spawnReinforcements", 0.0, 0.0, 1.0
        )
        .setDescription("Spawn Reinforcements Chance");
    private static final UUID babySpeedBoostUUID = UUID.fromString("B9766B59-9566-4402-BC1F-2EE2A276D836");
    private static final AttributeModifier babySpeedBoostModifier = new AttributeModifier(
        babySpeedBoostUUID, "Baby speed boost", 0.5, 1
    );
    private final EntityAIBreakDoor breakDoor = new EntityAIBreakDoor(this);
    private int conversionTime;
    private boolean isBreakDoorsTaskSet = false;
    private float zombieWidth = -1.0F;
    private float zombieHeight;

    public EntityZombie(World par0) {
        super(par0);
        ((PathNavigateGround)this.getNavigator()).setBreakDoors(true);
        this.tasks.addTask(0, new EntityAISwimming(this));
        this.tasks.addTask(2, new EntityAIAttackOnCollide(this, EntityPlayer.class, 1.0, false));
        this.tasks.addTask(5, new EntityAIMoveTowardsRestriction(this, 1.0));
        this.tasks.addTask(7, new EntityAIWander(this, 1.0));
        this.tasks.addTask(8, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
        this.tasks.addTask(8, new EntityAILookIdle(this));
        this.applyEntityAI();
        this.setSize(0.6F, 1.95F);
    }

    protected void applyEntityAI() {
        this.tasks.addTask(4, new EntityAIAttackOnCollide(this, EntityVillager.class, 1.0, true));
        this.tasks.addTask(4, new EntityAIAttackOnCollide(this, EntityIronGolem.class, 1.0, true));
        this.tasks.addTask(6, new EntityAIMoveThroughVillage(this, 1.0, false));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true, EntityPigZombie.class));
        this.targetTasks.addTask(2, new EntityAINearestAttackableTarget<>(this, EntityPlayer.class, true));
        this.targetTasks.addTask(2, new EntityAINearestAttackableTarget<>(this, EntityVillager.class, false));
        this.targetTasks.addTask(2, new EntityAINearestAttackableTarget<>(this, EntityIronGolem.class, true));
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(35.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.23F);
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(3.0);
        this.getAttributeMap().registerAttribute(reinforcementChance).setBaseValue(this.rand.nextDouble() * 0.1F);
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.getDataWatcher().addObject(12, (byte)0);
        this.getDataWatcher().addObject(13, (byte)0);
        this.getDataWatcher().addObject(14, (byte)0);
    }

    @Override
    public int getTotalArmorValue() {
        int var1 = super.getTotalArmorValue() + 2;
        if (var1 > 20) {
            var1 = 20;
        }

        return var1;
    }

    public boolean isBreakDoorsTaskSet() {
        return this.isBreakDoorsTaskSet;
    }

    public void setBreakDoorsAItask(boolean par0) {
        if (this.isBreakDoorsTaskSet != par0) {
            this.isBreakDoorsTaskSet = par0;
            if (par0) {
                this.tasks.addTask(1, this.breakDoor);
            } else {
                this.tasks.removeTask(this.breakDoor);
            }
        }
    }

    @Override
    public boolean isChild() {
        return this.getDataWatcher().getWatchableObjectByte(12) == 1;
    }

    @Override
    protected int getExperiencePoints(EntityPlayer par0) {
        if (this.isChild()) {
            this.experienceValue = (int)(this.experienceValue * 2.5F);
        }

        return super.getExperiencePoints(par0);
    }

    public void setChild(boolean par0) {
        this.getDataWatcher().updateObject(12, (byte)(par0 ? 1 : 0));
        if (this.worldObj != null && !this.worldObj.isRemote) {
            IAttributeInstance var2 = this.getEntityAttribute(SharedMonsterAttributes.movementSpeed);
            var2.removeModifier(babySpeedBoostModifier);
            if (par0) {
                var2.applyModifier(babySpeedBoostModifier);
            }
        }

        this.setChildSize(par0);
    }

    @Override
    public boolean isVillager() {
        return this.getDataWatcher().getWatchableObjectByte(13) == 1;
    }

    public void setVillager(boolean par0) {
        this.getDataWatcher().updateObject(13, (byte)(par0 ? 1 : 0));
    }

    @Override
    public void onLivingUpdate() {
        if (this.worldObj.isDaytime() && !this.worldObj.isRemote && !this.isChild()) {
            float var1 = this.getBrightness(1.0F);
            BlockPos var2 = new BlockPos(this.posX, Math.round(this.posY), this.posZ);
            if (var1 > 0.5F && this.rand.nextFloat() * 30.0F < (var1 - 0.4F) * 2.0F && this.worldObj.canSeeSky(var2)) {
                boolean var3 = true;
                ItemStack var4 = this.getEquipmentInSlot(4);
                if (var4 != null) {
                    if (var4.isItemStackDamageable()) {
                        var4.setItemDamage(var4.getItemDamage() + this.rand.nextInt(2));
                        if (var4.getItemDamage() >= var4.getMaxDamage()) {
                            this.renderBrokenItemStack(var4);
                            this.setCurrentItemOrArmor(4, (ItemStack)null);
                        }
                    }

                    var3 = false;
                }

                if (var3) {
                    this.setFire(8);
                }
            }
        }

        if (this.isRiding() && this.getAttackTarget() != null && this.ridingEntity instanceof EntityChicken) {
            ((EntityLiving)this.ridingEntity).getNavigator().setPath(this.getNavigator().getPath(), 1.5);
        }

        super.onLivingUpdate();
    }

    @Override
    public boolean attackEntityFrom(DamageSource par0, float par1) {
        if (super.attackEntityFrom(par0, par1)) {
            EntityLivingBase var3 = this.getAttackTarget();
            if (var3 == null && par0.getEntity() instanceof EntityLivingBase) {
                var3 = (EntityLivingBase)par0.getEntity();
            }

            if (var3 != null
                && this.worldObj.getDifficulty() == EnumDifficulty.HARD
                && this.rand.nextFloat() < this.getEntityAttribute(reinforcementChance).getAttributeValue()) {
                int var4 = MathHelper.floor_double(this.posX);
                int var5 = MathHelper.floor_double(this.posY);
                int var6 = MathHelper.floor_double(this.posZ);
                EntityZombie var7 = new EntityZombie(this.worldObj);

                for (int var8 = 0; var8 < 50; var8++) {
                    int var9 = var4
                        + MathHelper.getRandomIntegerInRange(this.rand, 7, 40)
                            * MathHelper.getRandomIntegerInRange(this.rand, -1, 1);
                    int var10 = var5
                        + MathHelper.getRandomIntegerInRange(this.rand, 7, 40)
                            * MathHelper.getRandomIntegerInRange(this.rand, -1, 1);
                    int var11 = var6
                        + MathHelper.getRandomIntegerInRange(this.rand, 7, 40)
                            * MathHelper.getRandomIntegerInRange(this.rand, -1, 1);
                    if (World.doesBlockHaveSolidTopSurface(this.worldObj, new BlockPos(var9, var10 - 1, var11))
                        && this.worldObj.getLightFromNeighbors(new BlockPos(var9, var10, var11)) < 10) {
                        var7.setPosition(var9, var10, var11);
                        if (!this.worldObj.isAnyPlayerWithinRangeAt(var9, var10, var11, 7.0)
                            && this.worldObj.checkNoEntityCollision(var7.getEntityBoundingBox(), var7)
                            && this.worldObj.getCollidingBoundingBoxes(var7, var7.getEntityBoundingBox()).isEmpty()
                            && !this.worldObj.isAnyLiquid(var7.getEntityBoundingBox())) {
                            this.worldObj.spawnEntityInWorld(var7);
                            var7.setAttackTarget(var3);
                            var7.onInitialSpawn(
                                this.worldObj.getDifficultyForLocation(new BlockPos(var7)), (IEntityLivingData)null
                            );
                            this.getEntityAttribute(reinforcementChance)
                                .applyModifier(new AttributeModifier("Zombie reinforcement caller charge", -0.05F, 0));
                            var7.getEntityAttribute(reinforcementChance)
                                .applyModifier(new AttributeModifier("Zombie reinforcement callee charge", -0.05F, 0));
                            break;
                        }
                    }
                }
            }

            return true;
        } else {
            return false;
        }
    }

    @Override
    public void onUpdate() {
        if (!this.worldObj.isRemote && this.isConverting()) {
            int var1 = this.getConversionTimeBoost();
            this.conversionTime -= var1;
            if (this.conversionTime <= 0) {
                this.convertToVillager();
            }
        }

        super.onUpdate();
    }

    @Override
    public boolean attackEntityAsMob(Entity par0) {
        boolean var2 = super.attackEntityAsMob(par0);
        if (var2) {
            int var3 = this.worldObj.getDifficulty().getDifficultyId();
            if (this.getHeldItem() == null && this.isBurning() && this.rand.nextFloat() < var3 * 0.3F) {
                par0.setFire(2 * var3);
            }
        }

        return var2;
    }

    @Override
    protected String getLivingSound() {
        return "mob.zombie.say";
    }

    @Override
    protected String getHurtSound() {
        return "mob.zombie.hurt";
    }

    @Override
    protected String getDeathSound() {
        return "mob.zombie.death";
    }

    @Override
    protected void playStepSound(BlockPos par0, Block par1) {
        this.playSound("mob.zombie.step", 0.15F, 1.0F);
    }

    @Override
    protected Item getDropItem() {
        return Items.rotten_flesh;
    }

    @Override
    public EnumCreatureAttribute getCreatureAttribute() {
        return EnumCreatureAttribute.UNDEAD;
    }

    @Override
    protected void addRandomDrop() {
        switch (this.rand.nextInt(3)) {
            case 0:
                this.dropItem(Items.iron_ingot, 1);
                break;
            case 1:
                this.dropItem(Items.carrot, 1);
                break;
            case 2:
                this.dropItem(Items.potato, 1);
        }
    }

    @Override
    protected void setEquipmentBasedOnDifficulty(DifficultyInstance par0) {
        super.setEquipmentBasedOnDifficulty(par0);
        if (this.rand.nextFloat() < (this.worldObj.getDifficulty() == EnumDifficulty.HARD ? 0.05F : 0.01F)) {
            int var2 = this.rand.nextInt(3);
            if (var2 == 0) {
                this.setCurrentItemOrArmor(0, new ItemStack(Items.iron_sword));
            } else {
                this.setCurrentItemOrArmor(0, new ItemStack(Items.iron_shovel));
            }
        }
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        super.writeEntityToNBT(par0);
        if (this.isChild()) {
            par0.setBoolean("IsBaby", true);
        }

        if (this.isVillager()) {
            par0.setBoolean("IsVillager", true);
        }

        par0.setInteger("ConversionTime", this.isConverting() ? this.conversionTime : -1);
        par0.setBoolean("CanBreakDoors", this.isBreakDoorsTaskSet());
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        super.readEntityFromNBT(par0);
        if (par0.getBoolean("IsBaby")) {
            this.setChild(true);
        }

        if (par0.getBoolean("IsVillager")) {
            this.setVillager(true);
        }

        if (par0.hasKey("ConversionTime", 99) && par0.getInteger("ConversionTime") > -1) {
            this.startConversion(par0.getInteger("ConversionTime"));
        }

        this.setBreakDoorsAItask(par0.getBoolean("CanBreakDoors"));
    }

    @Override
    public void onKillEntity(EntityLivingBase par0) {
        super.onKillEntity(par0);
        if ((
                this.worldObj.getDifficulty() == EnumDifficulty.NORMAL
                    || this.worldObj.getDifficulty() == EnumDifficulty.HARD
            )
            && par0 instanceof EntityVillager) {
            if (this.worldObj.getDifficulty() != EnumDifficulty.HARD && this.rand.nextBoolean()) {
                return;
            }

            EntityLiving var2 = (EntityLiving)par0;
            EntityZombie var3 = new EntityZombie(this.worldObj);
            var3.copyLocationAndAnglesFrom(par0);
            this.worldObj.removeEntity(par0);
            var3.onInitialSpawn(this.worldObj.getDifficultyForLocation(new BlockPos(var3)), (IEntityLivingData)null);
            var3.setVillager(true);
            if (par0.isChild()) {
                var3.setChild(true);
            }

            var3.setNoAI(var2.isAIDisabled());
            if (var2.hasCustomName()) {
                var3.setCustomNameTag(var2.getCustomNameTag());
                var3.setAlwaysRenderNameTag(var2.getAlwaysRenderNameTag());
            }

            this.worldObj.spawnEntityInWorld(var3);
            this.worldObj
                .playAuxSFXAtEntity(
                    (EntityPlayer)null, 1016, new BlockPos((int)this.posX, (int)this.posY, (int)this.posZ), 0
                );
        }
    }

    @Override
    public float getEyeHeight() {
        float var1 = 1.74F;
        if (this.isChild()) {
            var1 = (float)(var1 - 0.81);
        }

        return var1;
    }

    @Override
    protected boolean func_175448_a(ItemStack par0) {
        return par0.getItem() == Items.egg && this.isChild() && this.isRiding() ? false : super.func_175448_a(par0);
    }

    @Override
    public IEntityLivingData onInitialSpawn(DifficultyInstance par0, IEntityLivingData par1) {
        par1 = super.onInitialSpawn(par0, par1);
        float var3 = par0.getClampedAdditionalDifficulty();
        this.setCanPickUpLoot(this.rand.nextFloat() < 0.55F * var3);
        if (par1 == null) {
            par1 = new EntityZombie.GroupData(
                this.worldObj.rand.nextFloat() < 0.05F, this.worldObj.rand.nextFloat() < 0.05F
            );
        }

        if (par1 instanceof EntityZombie.GroupData) {
            EntityZombie.GroupData var4 = (EntityZombie.GroupData)par1;
            if (var4.isVillager) {
                this.setVillager(true);
            }

            if (var4.isChild) {
                this.setChild(true);
                if (this.worldObj.rand.nextFloat() < 0.05) {
                    List var5 = this.worldObj
                        .getEntitiesWithinAABB(
                            EntityChicken.class,
                            this.getEntityBoundingBox().expand(5.0, 3.0, 5.0),
                            EntitySelectors.IS_STANDALONE
                        );
                    if (!var5.isEmpty()) {
                        EntityChicken var6 = (EntityChicken)var5.get(0);
                        var6.setChickenJockey(true);
                        this.mountEntity(var6);
                    }
                } else if (this.worldObj.rand.nextFloat() < 0.05) {
                    EntityChicken var10 = new EntityChicken(this.worldObj);
                    var10.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0F);
                    var10.onInitialSpawn(par0, (IEntityLivingData)null);
                    var10.setChickenJockey(true);
                    this.worldObj.spawnEntityInWorld(var10);
                    this.mountEntity(var10);
                }
            }
        }

        this.setBreakDoorsAItask(this.rand.nextFloat() < var3 * 0.1F);
        this.setEquipmentBasedOnDifficulty(par0);
        this.setEnchantmentBasedOnDifficulty(par0);
        if (this.getEquipmentInSlot(4) == null) {
            Calendar var8 = this.worldObj.getCurrentDate();
            if (var8.get(2) + 1 == 10 && var8.get(5) == 31 && this.rand.nextFloat() < 0.25F) {
                this.setCurrentItemOrArmor(
                    4, new ItemStack(this.rand.nextFloat() < 0.1F ? Blocks.lit_pumpkin : Blocks.pumpkin)
                );
                this.equipmentDropChances[4] = 0.0F;
            }
        }

        this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance)
            .applyModifier(new AttributeModifier("Random spawn bonus", this.rand.nextDouble() * 0.05F, 0));
        double var9 = this.rand.nextDouble() * 1.5 * var3;
        if (var9 > 1.0) {
            this.getEntityAttribute(SharedMonsterAttributes.followRange)
                .applyModifier(new AttributeModifier("Random zombie-spawn bonus", var9, 2));
        }

        if (this.rand.nextFloat() < var3 * 0.05F) {
            this.getEntityAttribute(reinforcementChance)
                .applyModifier(new AttributeModifier("Leader zombie bonus", this.rand.nextDouble() * 0.25 + 0.5, 0));
            this.getEntityAttribute(SharedMonsterAttributes.maxHealth)
                .applyModifier(new AttributeModifier("Leader zombie bonus", this.rand.nextDouble() * 3.0 + 1.0, 2));
            this.setBreakDoorsAItask(true);
        }

        return par1;
    }

    @Override
    public boolean interact(EntityPlayer par0) {
        ItemStack var2 = par0.getCurrentEquippedItem();
        if (var2 != null
            && var2.getItem() == Items.golden_apple
            && var2.getMetadata() == 0
            && this.isVillager()
            && this.isPotionActive(Potion.weakness)) {
            if (!par0.capabilities.isCreativeMode) {
                var2.stackSize--;
            }

            if (var2.stackSize <= 0) {
                par0.inventory.setInventorySlotContents(par0.inventory.currentItem, (ItemStack)null);
            }

            if (!this.worldObj.isRemote) {
                this.startConversion(this.rand.nextInt(2401) + 3600);
            }

            return true;
        } else {
            return false;
        }
    }

    protected void startConversion(int par0) {
        this.conversionTime = par0;
        this.getDataWatcher().updateObject(14, (byte)1);
        this.removePotionEffect(Potion.weakness.id);
        this.addPotionEffect(
            new PotionEffect(
                Potion.damageBoost.id, par0, Math.min(this.worldObj.getDifficulty().getDifficultyId() - 1, 0)
            )
        );
        this.worldObj.setEntityState(this, (byte)16);
    }

    @Override
    public void handleStatusUpdate(byte par0) {
        if (par0 == 16) {
            if (!this.isSilent()) {
                this.worldObj
                    .playSound(
                        this.posX + 0.5,
                        this.posY + 0.5,
                        this.posZ + 0.5,
                        "mob.zombie.remedy",
                        1.0F + this.rand.nextFloat(),
                        this.rand.nextFloat() * 0.7F + 0.3F,
                        false
                    );
            }
        } else {
            super.handleStatusUpdate(par0);
        }
    }

    @Override
    protected boolean canDespawn() {
        return !this.isConverting();
    }

    public boolean isConverting() {
        return this.getDataWatcher().getWatchableObjectByte(14) == 1;
    }

    protected void convertToVillager() {
        EntityVillager var1 = new EntityVillager(this.worldObj);
        var1.copyLocationAndAnglesFrom(this);
        var1.onInitialSpawn(this.worldObj.getDifficultyForLocation(new BlockPos(var1)), (IEntityLivingData)null);
        var1.setLookingForHome();
        if (this.isChild()) {
            var1.setGrowingAge(-24000);
        }

        this.worldObj.removeEntity(this);
        var1.setNoAI(this.isAIDisabled());
        if (this.hasCustomName()) {
            var1.setCustomNameTag(this.getCustomNameTag());
            var1.setAlwaysRenderNameTag(this.getAlwaysRenderNameTag());
        }

        this.worldObj.spawnEntityInWorld(var1);
        var1.addPotionEffect(new PotionEffect(Potion.confusion.id, 200, 0));
        this.worldObj
            .playAuxSFXAtEntity(
                (EntityPlayer)null, 1017, new BlockPos((int)this.posX, (int)this.posY, (int)this.posZ), 0
            );
    }

    protected int getConversionTimeBoost() {
        int var1 = 1;
        if (this.rand.nextFloat() < 0.01F) {
            int var2 = 0;
            BlockPos.MutableBlockPos var3 = new BlockPos.MutableBlockPos();

            for (int var4 = (int)this.posX - 4; var4 < (int)this.posX + 4 && var2 < 14; var4++) {
                for (int var5 = (int)this.posY - 4; var5 < (int)this.posY + 4 && var2 < 14; var5++) {
                    for (int var6 = (int)this.posZ - 4; var6 < (int)this.posZ + 4 && var2 < 14; var6++) {
                        Block var7 = this.worldObj.getBlockState(var3.set(var4, var5, var6)).getBlock();
                        if (var7 == Blocks.iron_bars || var7 == Blocks.bed) {
                            if (this.rand.nextFloat() < 0.3F) {
                                var1++;
                            }

                            var2++;
                        }
                    }
                }
            }
        }

        return var1;
    }

    public void setChildSize(boolean par0) {
        this.multiplySize(par0 ? 0.5F : 1.0F);
    }

    @Override
    protected final void setSize(float par0, float par1) {
        boolean var3 = this.zombieWidth > 0.0F && this.zombieHeight > 0.0F;
        this.zombieWidth = par0;
        this.zombieHeight = par1;
        if (!var3) {
            this.multiplySize(1.0F);
        }
    }

    protected final void multiplySize(float par0) {
        super.setSize(this.zombieWidth * par0, this.zombieHeight * par0);
    }

    @Override
    public double getYOffset() {
        return this.isChild() ? 0.0 : -0.35;
    }

    @Override
    public void onDeath(DamageSource par0) {
        super.onDeath(par0);
        if (par0.getEntity() instanceof EntityCreeper
            && !(this instanceof EntityPigZombie)
            && ((EntityCreeper)par0.getEntity()).getPowered()
            && ((EntityCreeper)par0.getEntity()).isAIEnabled()) {
            ((EntityCreeper)par0.getEntity()).func_175493_co();
            this.entityDropItem(new ItemStack(Items.skull, 1, 2), 0.0F);
        }
    }

    class GroupData implements IEntityLivingData {
        public boolean isChild = false;
        public boolean isVillager = false;

        private GroupData(boolean par1, boolean par2) {
            this.isChild = par1;
            this.isVillager = par2;
        }
    }
}
