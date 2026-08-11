package net.minecraft.entity;

import java.util.UUID;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.entity.ai.EntityJumpHelper;
import net.minecraft.entity.ai.EntityLookHelper;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.ai.EntitySenses;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.play.server.S1BPacketEntityAttach;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.scoreboard.Team;
import net.minecraft.src.Config;
import net.minecraft.stats.AchievementList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

public abstract class EntityLiving extends EntityLivingBase {
    public int livingSoundTime;
    protected int experienceValue;
    private EntityLookHelper lookHelper;
    protected EntityMoveHelper moveHelper;
    protected EntityJumpHelper jumpHelper;
    private EntityBodyHelper bodyHelper;
    protected PathNavigate navigator;
    protected final EntityAITasks tasks;
    protected final EntityAITasks targetTasks;
    private EntityLivingBase attackTarget;
    private EntitySenses senses;
    private ItemStack[] equipment = new ItemStack[5];
    protected float[] equipmentDropChances = new float[5];
    private boolean canPickUpLoot;
    private boolean persistenceRequired;
    private boolean isLeashed;
    private Entity leashedToEntity;
    private NBTTagCompound leashNBTTag;
    private UUID teamUuid = null;
    private String teamUuidString = null;

    public EntityLiving(World par0) {
        super(par0);
        this.tasks = new EntityAITasks(par0 != null && par0.theProfiler != null ? par0.theProfiler : null);
        this.targetTasks = new EntityAITasks(par0 != null && par0.theProfiler != null ? par0.theProfiler : null);
        this.lookHelper = new EntityLookHelper(this);
        this.moveHelper = new EntityMoveHelper(this);
        this.jumpHelper = new EntityJumpHelper(this);
        this.bodyHelper = new EntityBodyHelper(this);
        this.navigator = this.getNewNavigator(par0);
        this.senses = new EntitySenses(this);

        for (int var2 = 0; var2 < this.equipmentDropChances.length; var2++) {
            this.equipmentDropChances[var2] = 0.085F;
        }
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getAttributeMap().registerAttribute(SharedMonsterAttributes.followRange).setBaseValue(16.0);
    }

    protected PathNavigate getNewNavigator(World par0) {
        return new PathNavigateGround(this, par0);
    }

    public EntityLookHelper getLookHelper() {
        return this.lookHelper;
    }

    public EntityMoveHelper getMoveHelper() {
        return this.moveHelper;
    }

    public EntityJumpHelper getJumpHelper() {
        return this.jumpHelper;
    }

    public PathNavigate getNavigator() {
        return this.navigator;
    }

    public EntitySenses getEntitySenses() {
        return this.senses;
    }

    public EntityLivingBase getAttackTarget() {
        return this.attackTarget;
    }

    public void setAttackTarget(EntityLivingBase par0) {
        this.attackTarget = par0;
    }

    public boolean canAttackClass(Class<? extends EntityLivingBase> par0) {
        return par0 != EntityGhast.class;
    }

    public void eatGrassBonus() {
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(15, (byte)0);
    }

    public int getTalkInterval() {
        return 80;
    }

    public void playLivingSound() {
        String var1 = this.getLivingSound();
        if (var1 != null) {
            this.playSound(var1, this.getSoundVolume(), this.getSoundPitch());
        }
    }

    @Override
    public void onEntityUpdate() {
        super.onEntityUpdate();
        this.worldObj.theProfiler.startSection("mobBaseTick");
        if (this.isEntityAlive() && this.rand.nextInt(1000) < this.livingSoundTime++) {
            this.livingSoundTime = -this.getTalkInterval();
            this.playLivingSound();
        }

        this.worldObj.theProfiler.endSection();
    }

    @Override
    protected int getExperiencePoints(EntityPlayer par0) {
        if (this.experienceValue > 0) {
            int var2 = this.experienceValue;
            ItemStack[] var3 = this.getInventory();

            for (int var4 = 0; var4 < var3.length; var4++) {
                if (var3[var4] != null && this.equipmentDropChances[var4] <= 1.0F) {
                    var2 += 1 + this.rand.nextInt(3);
                }
            }

            return var2;
        } else {
            return this.experienceValue;
        }
    }

    public void spawnExplosionParticle() {
        if (this.worldObj.isRemote) {
            for (int var1 = 0; var1 < 20; var1++) {
                double var2 = this.rand.nextGaussian() * 0.02;
                double var4 = this.rand.nextGaussian() * 0.02;
                double var6 = this.rand.nextGaussian() * 0.02;
                double var8 = 10.0;
                this.worldObj
                    .spawnParticle(
                        EnumParticleTypes.EXPLOSION_NORMAL,
                        this.posX + this.rand.nextFloat() * this.width * 2.0F - this.width - var2 * var8,
                        this.posY + this.rand.nextFloat() * this.height - var4 * var8,
                        this.posZ + this.rand.nextFloat() * this.width * 2.0F - this.width - var6 * var8,
                        var2,
                        var4,
                        var6
                    );
            }
        } else {
            this.worldObj.setEntityState(this, (byte)20);
        }
    }

    @Override
    public void handleStatusUpdate(byte par0) {
        if (par0 == 20) {
            this.spawnExplosionParticle();
        } else {
            super.handleStatusUpdate(par0);
        }
    }

    @Override
    public void onUpdate() {
        if (Config.isSmoothWorld() && this.canSkipUpdate()) {
            this.onUpdateMinimal();
        } else {
            super.onUpdate();
            if (!this.worldObj.isRemote) {
                this.updateLeashedState();
            }
        }
    }

    @Override
    protected float updateDistance(float par0, float par1) {
        this.bodyHelper.updateRenderAngles();
        return par1;
    }

    protected String getLivingSound() {
        return null;
    }

    protected Item getDropItem() {
        return null;
    }

    @Override
    protected void dropFewItems(boolean par0, int par1) {
        Item var3 = this.getDropItem();
        if (var3 != null) {
            int var4 = this.rand.nextInt(3);
            if (par1 > 0) {
                var4 += this.rand.nextInt(par1 + 1);
            }

            for (int var5 = 0; var5 < var4; var5++) {
                this.dropItem(var3, 1);
            }
        }
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        super.writeEntityToNBT(par0);
        par0.setBoolean("CanPickUpLoot", this.canPickUpLoot());
        par0.setBoolean("PersistenceRequired", this.persistenceRequired);
        NBTTagList var2 = new NBTTagList();

        for (int var3 = 0; var3 < this.equipment.length; var3++) {
            NBTTagCompound var4 = new NBTTagCompound();
            if (this.equipment[var3] != null) {
                this.equipment[var3].writeToNBT(var4);
            }

            var2.appendTag(var4);
        }

        par0.setTag("Equipment", var2);
        NBTTagList var6 = new NBTTagList();

        for (int var7 = 0; var7 < this.equipmentDropChances.length; var7++) {
            var6.appendTag(new NBTTagFloat(this.equipmentDropChances[var7]));
        }

        par0.setTag("DropChances", var6);
        par0.setBoolean("Leashed", this.isLeashed);
        if (this.leashedToEntity != null) {
            NBTTagCompound var8 = new NBTTagCompound();
            if (this.leashedToEntity instanceof EntityLivingBase) {
                var8.setLong("UUIDMost", this.leashedToEntity.getUniqueID().getMostSignificantBits());
                var8.setLong("UUIDLeast", this.leashedToEntity.getUniqueID().getLeastSignificantBits());
            } else if (this.leashedToEntity instanceof EntityHanging) {
                BlockPos var5 = ((EntityHanging)this.leashedToEntity).getHangingPosition();
                var8.setInteger("X", var5.getX());
                var8.setInteger("Y", var5.getY());
                var8.setInteger("Z", var5.getZ());
            }

            par0.setTag("Leash", var8);
        }

        if (this.isAIDisabled()) {
            par0.setBoolean("NoAI", this.isAIDisabled());
        }
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        super.readEntityFromNBT(par0);
        if (par0.hasKey("CanPickUpLoot", 1)) {
            this.setCanPickUpLoot(par0.getBoolean("CanPickUpLoot"));
        }

        this.persistenceRequired = par0.getBoolean("PersistenceRequired");
        if (par0.hasKey("Equipment", 9)) {
            NBTTagList var2 = par0.getTagList("Equipment", 10);

            for (int var3 = 0; var3 < this.equipment.length; var3++) {
                this.equipment[var3] = ItemStack.loadItemStackFromNBT(var2.getCompoundTagAt(var3));
            }
        }

        if (par0.hasKey("DropChances", 9)) {
            NBTTagList var4 = par0.getTagList("DropChances", 5);

            for (int var5 = 0; var5 < var4.tagCount(); var5++) {
                this.equipmentDropChances[var5] = var4.getFloatAt(var5);
            }
        }

        this.isLeashed = par0.getBoolean("Leashed");
        if (this.isLeashed && par0.hasKey("Leash", 10)) {
            this.leashNBTTag = par0.getCompoundTag("Leash");
        }

        this.setNoAI(par0.getBoolean("NoAI"));
    }

    public void setMoveForward(float par0) {
        this.moveForward = par0;
    }

    @Override
    public void setAIMoveSpeed(float par0) {
        super.setAIMoveSpeed(par0);
        this.setMoveForward(par0);
    }

    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        this.worldObj.theProfiler.startSection("looting");
        if (!this.worldObj.isRemote
            && this.canPickUpLoot()
            && !this.dead
            && this.worldObj.getGameRules().getBoolean("mobGriefing")) {
            for (EntityItem var2 : this.worldObj
                .getEntitiesWithinAABB(EntityItem.class, this.getEntityBoundingBox().expand(1.0, 0.0, 1.0))) {
                if (!var2.isDead && var2.getEntityItem() != null && !var2.cannotPickup()) {
                    this.updateEquipmentIfNeeded(var2);
                }
            }
        }

        this.worldObj.theProfiler.endSection();
    }

    protected void updateEquipmentIfNeeded(EntityItem par0) {
        ItemStack var2 = par0.getEntityItem();
        int var3 = getArmorPosition(var2);
        if (var3 > -1) {
            boolean var4 = true;
            ItemStack var5 = this.getEquipmentInSlot(var3);
            if (var5 != null) {
                if (var3 == 0) {
                    if (var2.getItem() instanceof ItemSword && !(var5.getItem() instanceof ItemSword)) {
                        var4 = true;
                    } else if (var2.getItem() instanceof ItemSword && var5.getItem() instanceof ItemSword) {
                        ItemSword var8 = (ItemSword)var2.getItem();
                        ItemSword var10 = (ItemSword)var5.getItem();
                        if (var8.getDamageVsEntity() != var10.getDamageVsEntity()) {
                            var4 = var8.getDamageVsEntity() > var10.getDamageVsEntity();
                        } else {
                            var4 = var2.getMetadata() > var5.getMetadata()
                                || var2.hasTagCompound() && !var5.hasTagCompound();
                        }
                    } else if (var2.getItem() instanceof ItemBow && var5.getItem() instanceof ItemBow) {
                        var4 = var2.hasTagCompound() && !var5.hasTagCompound();
                    } else {
                        var4 = false;
                    }
                } else if (var2.getItem() instanceof ItemArmor && !(var5.getItem() instanceof ItemArmor)) {
                    var4 = true;
                } else if (var2.getItem() instanceof ItemArmor && var5.getItem() instanceof ItemArmor) {
                    ItemArmor var6 = (ItemArmor)var2.getItem();
                    ItemArmor var7 = (ItemArmor)var5.getItem();
                    if (var6.damageReduceAmount != var7.damageReduceAmount) {
                        var4 = var6.damageReduceAmount > var7.damageReduceAmount;
                    } else {
                        var4 = var2.getMetadata() > var5.getMetadata()
                            || var2.hasTagCompound() && !var5.hasTagCompound();
                    }
                } else {
                    var4 = false;
                }
            }

            if (var4 && this.func_175448_a(var2)) {
                if (var5 != null && this.rand.nextFloat() - 0.1F < this.equipmentDropChances[var3]) {
                    this.entityDropItem(var5, 0.0F);
                }

                if (var2.getItem() == Items.diamond && par0.getThrower() != null) {
                    EntityPlayer var9 = this.worldObj.getPlayerEntityByName(par0.getThrower());
                    if (var9 != null) {
                        var9.triggerAchievement(AchievementList.diamondsToYou);
                    }
                }

                this.setCurrentItemOrArmor(var3, var2);
                this.equipmentDropChances[var3] = 2.0F;
                this.persistenceRequired = true;
                this.onItemPickup(par0, 1);
                par0.setDead();
            }
        }
    }

    protected boolean func_175448_a(ItemStack par0) {
        return true;
    }

    protected boolean canDespawn() {
        return true;
    }

    protected void despawnEntity() {
        Object var1 = null;
        if (this.persistenceRequired) {
            this.entityAge = 0;
        } else {
            EntityPlayer var2 = this.worldObj.getClosestPlayerToEntity(this, -1.0);
            if (var2 != null) {
                double var3 = var2.posX - this.posX;
                double var5 = var2.posY - this.posY;
                double var7 = var2.posZ - this.posZ;
                double var9 = var3 * var3 + var5 * var5 + var7 * var7;
                if (this.canDespawn() && var9 > 16384.0) {
                    this.setDead();
                }

                if (this.entityAge > 600 && this.rand.nextInt(800) == 0 && var9 > 1024.0 && this.canDespawn()) {
                    this.setDead();
                } else if (var9 < 1024.0) {
                    this.entityAge = 0;
                }
            }
        }
    }

    @Override
    protected final void updateEntityActionState() {
        this.entityAge++;
        this.worldObj.theProfiler.startSection("checkDespawn");
        this.despawnEntity();
        this.worldObj.theProfiler.endSection();
        this.worldObj.theProfiler.startSection("sensing");
        this.senses.clearSensingCache();
        this.worldObj.theProfiler.endSection();
        this.worldObj.theProfiler.startSection("targetSelector");
        this.targetTasks.onUpdateTasks();
        this.worldObj.theProfiler.endSection();
        this.worldObj.theProfiler.startSection("goalSelector");
        this.tasks.onUpdateTasks();
        this.worldObj.theProfiler.endSection();
        this.worldObj.theProfiler.startSection("navigation");
        this.navigator.onUpdateNavigation();
        this.worldObj.theProfiler.endSection();
        this.worldObj.theProfiler.startSection("mob tick");
        this.updateAITasks();
        this.worldObj.theProfiler.endSection();
        this.worldObj.theProfiler.startSection("controls");
        this.worldObj.theProfiler.startSection("move");
        this.moveHelper.onUpdateMoveHelper();
        this.worldObj.theProfiler.endStartSection("look");
        this.lookHelper.onUpdateLook();
        this.worldObj.theProfiler.endStartSection("jump");
        this.jumpHelper.doJump();
        this.worldObj.theProfiler.endSection();
        this.worldObj.theProfiler.endSection();
    }

    protected void updateAITasks() {
    }

    public int getVerticalFaceSpeed() {
        return 40;
    }

    public void faceEntity(Entity par0, float par1, float par2) {
        double var4 = par0.posX - this.posX;
        double var6 = par0.posZ - this.posZ;
        double var8;
        if (par0 instanceof EntityLivingBase) {
            EntityLivingBase var10 = (EntityLivingBase)par0;
            var8 = var10.posY + var10.getEyeHeight() - (this.posY + this.getEyeHeight());
        } else {
            var8 = (par0.getEntityBoundingBox().minY + par0.getEntityBoundingBox().maxY) / 2.0
                - (this.posY + this.getEyeHeight());
        }

        double var14 = MathHelper.sqrt_double(var4 * var4 + var6 * var6);
        float var12 = (float)(MathHelper.atan2(var6, var4) * 180.0 / Math.PI) - 90.0F;
        float var13 = (float)(-(MathHelper.atan2(var8, var14) * 180.0 / Math.PI));
        this.rotationPitch = this.updateRotation(this.rotationPitch, var13, par2);
        this.rotationYaw = this.updateRotation(this.rotationYaw, var12, par1);
    }

    private float updateRotation(float par0, float par1, float par2) {
        float var4 = MathHelper.wrapAngleTo180_float(par1 - par0);
        if (var4 > par2) {
            var4 = par2;
        }

        if (var4 < -par2) {
            var4 = -par2;
        }

        return par0 + var4;
    }

    public boolean getCanSpawnHere() {
        return true;
    }

    public boolean isNotColliding() {
        return this.worldObj.checkNoEntityCollision(this.getEntityBoundingBox(), this)
            && this.worldObj.getCollidingBoundingBoxes(this, this.getEntityBoundingBox()).isEmpty()
            && !this.worldObj.isAnyLiquid(this.getEntityBoundingBox());
    }

    public float getRenderSizeModifier() {
        return 1.0F;
    }

    public int getMaxSpawnedInChunk() {
        return 4;
    }

    @Override
    public int getMaxFallHeight() {
        if (this.getAttackTarget() == null) {
            return 3;
        }

        int var1 = (int)(this.getHealth() - this.getMaxHealth() * 0.33F);
        var1 -= (3 - this.worldObj.getDifficulty().getDifficultyId()) * 4;
        if (var1 < 0) {
            var1 = 0;
        }

        return var1 + 3;
    }

    @Override
    public ItemStack getHeldItem() {
        return this.equipment[0];
    }

    @Override
    public ItemStack getEquipmentInSlot(int par0) {
        return this.equipment[par0];
    }

    @Override
    public ItemStack getCurrentArmor(int par0) {
        return this.equipment[par0 + 1];
    }

    @Override
    public void setCurrentItemOrArmor(int par0, ItemStack par1) {
        this.equipment[par0] = par1;
    }

    @Override
    public ItemStack[] getInventory() {
        return this.equipment;
    }

    @Override
    protected void dropEquipment(boolean par0, int par1) {
        for (int var3 = 0; var3 < this.getInventory().length; var3++) {
            ItemStack var4 = this.getEquipmentInSlot(var3);
            boolean var5 = this.equipmentDropChances[var3] > 1.0F;
            if (var4 != null
                && (par0 || var5)
                && this.rand.nextFloat() - par1 * 0.01F < this.equipmentDropChances[var3]) {
                if (!var5 && var4.isItemStackDamageable()) {
                    int var6 = Math.max(var4.getMaxDamage() - 25, 1);
                    int var7 = var4.getMaxDamage() - this.rand.nextInt(this.rand.nextInt(var6) + 1);
                    if (var7 > var6) {
                        var7 = var6;
                    }

                    if (var7 < 1) {
                        var7 = 1;
                    }

                    var4.setItemDamage(var7);
                }

                this.entityDropItem(var4, 0.0F);
            }
        }
    }

    protected void setEquipmentBasedOnDifficulty(DifficultyInstance par0) {
        if (this.rand.nextFloat() < 0.15F * par0.getClampedAdditionalDifficulty()) {
            int var2 = this.rand.nextInt(2);
            float var3 = this.worldObj.getDifficulty() == EnumDifficulty.HARD ? 0.1F : 0.25F;
            if (this.rand.nextFloat() < 0.095F) {
                var2++;
            }

            if (this.rand.nextFloat() < 0.095F) {
                var2++;
            }

            if (this.rand.nextFloat() < 0.095F) {
                var2++;
            }

            for (int var4 = 3; var4 >= 0; var4--) {
                ItemStack var5 = this.getCurrentArmor(var4);
                if (var4 < 3 && this.rand.nextFloat() < var3) {
                    break;
                }

                if (var5 == null) {
                    Item var6 = getArmorItemForSlot(var4 + 1, var2);
                    if (var6 != null) {
                        this.setCurrentItemOrArmor(var4 + 1, new ItemStack(var6));
                    }
                }
            }
        }
    }

    public static int getArmorPosition(ItemStack par0) {
        if (par0.getItem() == Item.getItemFromBlock(Blocks.pumpkin) || par0.getItem() == Items.skull) {
            return 4;
        }

        if (par0.getItem() instanceof ItemArmor) {
            switch (((ItemArmor)par0.getItem()).armorType) {
                case 0:
                    return 4;
                case 1:
                    return 3;
                case 2:
                    return 2;
                case 3:
                    return 1;
            }
        }

        return 0;
    }

    public static Item getArmorItemForSlot(int par0, int par1) {
        switch (par0) {
            case 4:
                if (par1 == 0) {
                    return Items.leather_helmet;
                } else if (par1 == 1) {
                    return Items.golden_helmet;
                } else if (par1 == 2) {
                    return Items.chainmail_helmet;
                } else if (par1 == 3) {
                    return Items.iron_helmet;
                } else if (par1 == 4) {
                    return Items.diamond_helmet;
                }
            case 3:
                if (par1 == 0) {
                    return Items.leather_chestplate;
                } else if (par1 == 1) {
                    return Items.golden_chestplate;
                } else if (par1 == 2) {
                    return Items.chainmail_chestplate;
                } else if (par1 == 3) {
                    return Items.iron_chestplate;
                } else if (par1 == 4) {
                    return Items.diamond_chestplate;
                }
            case 2:
                if (par1 == 0) {
                    return Items.leather_leggings;
                } else if (par1 == 1) {
                    return Items.golden_leggings;
                } else if (par1 == 2) {
                    return Items.chainmail_leggings;
                } else if (par1 == 3) {
                    return Items.iron_leggings;
                } else if (par1 == 4) {
                    return Items.diamond_leggings;
                }
            case 1:
                if (par1 == 0) {
                    return Items.leather_boots;
                } else if (par1 == 1) {
                    return Items.golden_boots;
                } else if (par1 == 2) {
                    return Items.chainmail_boots;
                } else if (par1 == 3) {
                    return Items.iron_boots;
                } else if (par1 == 4) {
                    return Items.diamond_boots;
                }
            default:
                return null;
        }
    }

    protected void setEnchantmentBasedOnDifficulty(DifficultyInstance par0) {
        float var2 = par0.getClampedAdditionalDifficulty();
        if (this.getHeldItem() != null && this.rand.nextFloat() < 0.25F * var2) {
            EnchantmentHelper.addRandomEnchantment(
                this.rand, this.getHeldItem(), (int)(5.0F + var2 * this.rand.nextInt(18))
            );
        }

        for (int var3 = 0; var3 < 4; var3++) {
            ItemStack var4 = this.getCurrentArmor(var3);
            if (var4 != null && this.rand.nextFloat() < 0.5F * var2) {
                EnchantmentHelper.addRandomEnchantment(this.rand, var4, (int)(5.0F + var2 * this.rand.nextInt(18)));
            }
        }
    }

    public IEntityLivingData onInitialSpawn(DifficultyInstance par0, IEntityLivingData par1) {
        this.getEntityAttribute(SharedMonsterAttributes.followRange)
            .applyModifier(new AttributeModifier("Random spawn bonus", this.rand.nextGaussian() * 0.05, 1));
        return par1;
    }

    public boolean canBeSteered() {
        return false;
    }

    public void enablePersistence() {
        this.persistenceRequired = true;
    }

    public void setEquipmentDropChance(int par0, float par1) {
        this.equipmentDropChances[par0] = par1;
    }

    public boolean canPickUpLoot() {
        return this.canPickUpLoot;
    }

    public void setCanPickUpLoot(boolean par0) {
        this.canPickUpLoot = par0;
    }

    public boolean isNoDespawnRequired() {
        return this.persistenceRequired;
    }

    @Override
    public final boolean interactFirst(EntityPlayer par0) {
        if (this.getLeashed() && this.getLeashedToEntity() == par0) {
            this.clearLeashed(true, !par0.capabilities.isCreativeMode);
            return true;
        }

        ItemStack var2 = par0.inventory.getCurrentItem();
        if (var2 != null && var2.getItem() == Items.lead && this.allowLeashing()) {
            if (!(this instanceof EntityTameable) || !((EntityTameable)this).isTamed()) {
                this.setLeashedToEntity(par0, true);
                var2.stackSize--;
                return true;
            }

            if (((EntityTameable)this).isOwner(par0)) {
                this.setLeashedToEntity(par0, true);
                var2.stackSize--;
                return true;
            }
        }

        return this.interact(par0) ? true : super.interactFirst(par0);
    }

    protected boolean interact(EntityPlayer par0) {
        return false;
    }

    protected void updateLeashedState() {
        if (this.leashNBTTag != null) {
            this.recreateLeash();
        }

        if (this.isLeashed) {
            if (!this.isEntityAlive()) {
                this.clearLeashed(true, true);
            }

            if (this.leashedToEntity == null || this.leashedToEntity.isDead) {
                this.clearLeashed(true, true);
            }
        }
    }

    public void clearLeashed(boolean par0, boolean par1) {
        if (this.isLeashed) {
            this.isLeashed = false;
            this.leashedToEntity = null;
            if (!this.worldObj.isRemote && par1) {
                this.dropItem(Items.lead, 1);
            }

            if (!this.worldObj.isRemote && par0 && this.worldObj instanceof WorldServer) {
                ((WorldServer)this.worldObj)
                    .getEntityTracker()
                    .sendToAllTrackingEntity(this, new S1BPacketEntityAttach(1, this, (Entity)null));
            }
        }
    }

    public boolean allowLeashing() {
        return !this.getLeashed() && !(this instanceof IMob);
    }

    public boolean getLeashed() {
        return this.isLeashed;
    }

    public Entity getLeashedToEntity() {
        return this.leashedToEntity;
    }

    public void setLeashedToEntity(Entity par0, boolean par1) {
        this.isLeashed = true;
        this.leashedToEntity = par0;
        if (!this.worldObj.isRemote && par1 && this.worldObj instanceof WorldServer) {
            ((WorldServer)this.worldObj)
                .getEntityTracker()
                .sendToAllTrackingEntity(this, new S1BPacketEntityAttach(1, this, this.leashedToEntity));
        }
    }

    private void recreateLeash() {
        if (this.isLeashed && this.leashNBTTag != null) {
            if (this.leashNBTTag.hasKey("UUIDMost", 4) && this.leashNBTTag.hasKey("UUIDLeast", 4)) {
                UUID var4 = new UUID(this.leashNBTTag.getLong("UUIDMost"), this.leashNBTTag.getLong("UUIDLeast"));

                for (EntityLivingBase var3 : this.worldObj
                    .getEntitiesWithinAABB(EntityLivingBase.class, this.getEntityBoundingBox().expand(10.0, 10.0, 10.0))) {
                    if (var3.getUniqueID().equals(var4)) {
                        this.leashedToEntity = var3;
                        break;
                    }
                }
            } else if (this.leashNBTTag.hasKey("X", 99)
                && this.leashNBTTag.hasKey("Y", 99)
                && this.leashNBTTag.hasKey("Z", 99)) {
                BlockPos var1 = new BlockPos(
                    this.leashNBTTag.getInteger("X"),
                    this.leashNBTTag.getInteger("Y"),
                    this.leashNBTTag.getInteger("Z")
                );
                EntityLeashKnot var2 = EntityLeashKnot.getKnotForPosition(this.worldObj, var1);
                if (var2 == null) {
                    var2 = EntityLeashKnot.createKnot(this.worldObj, var1);
                }

                this.leashedToEntity = var2;
            } else {
                this.clearLeashed(false, true);
            }
        }

        this.leashNBTTag = null;
    }

    @Override
    public boolean replaceItemInInventory(int par0, ItemStack par1) {
        int var3;
        if (par0 == 99) {
            var3 = 0;
        } else {
            var3 = par0 - 100 + 1;
            if (var3 < 0 || var3 >= this.equipment.length) {
                return false;
            }
        }

        if (par1 != null && getArmorPosition(par1) != var3 && (var3 != 4 || !(par1.getItem() instanceof ItemBlock))) {
            return false;
        }

        this.setCurrentItemOrArmor(var3, par1);
        return true;
    }

    @Override
    public boolean isServerWorld() {
        return super.isServerWorld() && !this.isAIDisabled();
    }

    public void setNoAI(boolean par0) {
        this.dataWatcher.updateObject(15, (byte)(par0 ? 1 : 0));
    }

    public boolean isAIDisabled() {
        return this.dataWatcher.getWatchableObjectByte(15) != 0;
    }

    private boolean canSkipUpdate() {
        if (this.isChild()) {
            return false;
        }

        if (this.hurtTime > 0) {
            return false;
        }

        if (this.ticksExisted < 20) {
            return false;
        }

        World var1 = this.getEntityWorld();
        if (var1 == null) {
            return false;
        }

        if (var1.playerEntities.size() != 1) {
            return false;
        }

        Entity var2 = var1.playerEntities.get(0);
        double var3 = Math.max(Math.abs(this.posX - var2.posX) - 16.0, 0.0);
        double var5 = Math.max(Math.abs(this.posZ - var2.posZ) - 16.0, 0.0);
        double var7 = var3 * var3 + var5 * var5;
        return !this.isInRangeToRenderDist(var7);
    }

    private void onUpdateMinimal() {
        this.entityAge++;
        if (this instanceof EntityMob) {
            float var1 = this.getBrightness(1.0F);
            if (var1 > 0.5F) {
                this.entityAge += 2;
            }
        }

        this.despawnEntity();
    }

    @Override
    public Team getTeam() {
        UUID var1 = this.getUniqueID();
        if (this.teamUuid != var1) {
            this.teamUuid = var1;
            this.teamUuidString = var1.toString();
        }

        return this.worldObj.getScoreboard().getPlayersTeam(this.teamUuidString);
    }

    public enum SpawnPlacementType {
        ON_GROUND,
        IN_AIR,
        IN_WATER;
    }
}
