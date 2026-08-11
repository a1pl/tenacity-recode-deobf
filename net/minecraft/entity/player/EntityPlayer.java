package net.minecraft.entity.player;

import dev.tenacity.utils.player.FakeRotationUtil;
import dev.tenacity.Client;
import dev.tenacity.event.impl.player.KeepSprintEvent;
import com.google.common.base.Charsets;
import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockDirectional;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.command.server.CommandBlockLogic;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.IEntityMultiPart;
import net.minecraft.entity.IMerchant;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.boss.EntityDragonPart;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.event.ClickEvent;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryEnderChest;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.potion.Potion;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.Team;
import net.minecraft.server.MinecraftServer;
import net.minecraft.stats.AchievementList;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.FoodStats;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.IInteractionObject;
import net.minecraft.world.LockCode;
import net.minecraft.world.World;
import net.minecraft.world.WorldSettings;

public abstract class EntityPlayer extends EntityLivingBase {
    public InventoryPlayer inventory = new InventoryPlayer(this);
    private InventoryEnderChest theInventoryEnderChest = new InventoryEnderChest();
    public Container inventoryContainer;
    public Container openContainer;
    protected FoodStats foodStats = new FoodStats();
    protected int flyToggleTimer;
    public float prevCameraYaw;
    public float cameraYaw;
    public int xpCooldown;
    public double prevChasingPosX;
    public double prevChasingPosY;
    public double prevChasingPosZ;
    public double chasingPosX;
    public double chasingPosY;
    public double chasingPosZ;
    protected boolean sleeping;
    public BlockPos playerLocation;
    private int sleepTimer;
    public float renderOffsetX;
    public float renderOffsetY;
    public float renderOffsetZ;
    private BlockPos spawnChunk;
    private boolean spawnForced;
    private BlockPos startMinecartRidingCoordinate;
    public PlayerCapabilities capabilities = new PlayerCapabilities();
    public int experienceLevel;
    public int experienceTotal;
    public float experience;
    private int xpSeed;
    private ItemStack itemInUse;
    private int itemInUseCount;
    protected float speedOnGround = 0.1F;
    protected float speedInAir = 0.02F;
    private int lastXPSound;
    private final GameProfile gameProfile;
    private boolean hasReducedDebug = false;
    public int VL;
    public int airTicks;
    public EntityFishHook fishEntity;
    private String lastFormattedName;
    private IChatComponent playerDisplayName;

    public EntityPlayer(World par0, GameProfile par1) {
        super(par0);
        this.entityUniqueID = getUUID(par1);
        this.gameProfile = par1;
        this.inventoryContainer = new ContainerPlayer(this.inventory, !par0.isRemote, this);
        this.openContainer = this.inventoryContainer;
        BlockPos var3 = par0.getSpawnPoint();
        this.setLocationAndAngles(var3.getX() + 0.5, var3.getY() + 1, var3.getZ() + 0.5, 0.0F, 0.0F);
        this.unused180 = 180.0F;
        this.fireResistance = 20;
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getAttributeMap().registerAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(1.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.1F);
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(16, (byte)0);
        this.dataWatcher.addObject(17, 0.0F);
        this.dataWatcher.addObject(18, 0);
        this.dataWatcher.addObject(10, (byte)0);
    }

    public ItemStack getItemInUse() {
        return this.itemInUse;
    }

    public int getItemInUseCount() {
        return this.itemInUseCount;
    }

    public boolean isUsingItem() {
        return this.itemInUse != null;
    }

    public int getItemInUseDuration() {
        return this.isUsingItem() ? this.itemInUse.getMaxItemUseDuration() - this.itemInUseCount : 0;
    }

    public void stopUsingItem() {
        if (this.itemInUse != null) {
            this.itemInUse.onPlayerStoppedUsing(this.worldObj, this, this.itemInUseCount);
        }

        this.clearItemInUse();
    }

    public void clearItemInUse() {
        this.itemInUse = null;
        this.itemInUseCount = 0;
        if (!this.worldObj.isRemote) {
            this.setEating(false);
        }
    }

    public boolean isBlocking() {
        return this.isUsingItem() && this.itemInUse.getItem().getItemUseAction(this.itemInUse) == EnumAction.BLOCK;
    }

    @Override
    public void onUpdate() {
        if (Minecraft.getMinecraft()
                .theWorld
                .getBlockState(new BlockPos(this.posX, this.posY - 1.0, this.posZ))
                .getBlock()
            == Blocks.air) {
            this.airTicks++;
        } else {
            this.airTicks = 0;
        }

        this.noClip = this.isSpectator();
        if (this.isSpectator()) {
            this.onGround = false;
        }

        if (this.itemInUse != null) {
            ItemStack var1 = this.inventory.getCurrentItem();
            if (var1 == this.itemInUse) {
                if (this.itemInUseCount <= 25 && this.itemInUseCount % 4 == 0) {
                    this.updateItemUse(var1, 5);
                }

                if (--this.itemInUseCount == 0 && !this.worldObj.isRemote) {
                    this.onItemUseFinish();
                }
            } else {
                this.clearItemInUse();
            }
        }

        if (this.xpCooldown > 0) {
            this.xpCooldown--;
        }

        if (this.isPlayerSleeping()) {
            this.sleepTimer++;
            if (this.sleepTimer > 100) {
                this.sleepTimer = 100;
            }

            if (!this.worldObj.isRemote) {
                if (!this.isInBed()) {
                    this.wakeUpPlayer(true, true, false);
                } else if (this.worldObj.isDaytime()) {
                    this.wakeUpPlayer(false, true, true);
                }
            }
        } else if (this.sleepTimer > 0) {
            this.sleepTimer++;
            if (this.sleepTimer >= 110) {
                this.sleepTimer = 0;
            }
        }

        super.onUpdate();
        if (!this.worldObj.isRemote && this.openContainer != null && !this.openContainer.canInteractWith(this)) {
            this.closeScreen();
            this.openContainer = this.inventoryContainer;
        }

        if (this.isBurning() && this.capabilities.disableDamage) {
            this.extinguish();
        }

        this.prevChasingPosX = this.chasingPosX;
        this.prevChasingPosY = this.chasingPosY;
        this.prevChasingPosZ = this.chasingPosZ;
        double var14 = this.posX - this.chasingPosX;
        double var3 = this.posY - this.chasingPosY;
        double var5 = this.posZ - this.chasingPosZ;
        double var7 = 10.0;
        if (var14 > var7) {
            this.prevChasingPosX = this.chasingPosX = this.posX;
        }

        if (var5 > var7) {
            this.prevChasingPosZ = this.chasingPosZ = this.posZ;
        }

        if (var3 > var7) {
            this.prevChasingPosY = this.chasingPosY = this.posY;
        }

        if (var14 < -var7) {
            this.prevChasingPosX = this.chasingPosX = this.posX;
        }

        if (var5 < -var7) {
            this.prevChasingPosZ = this.chasingPosZ = this.posZ;
        }

        if (var3 < -var7) {
            this.prevChasingPosY = this.chasingPosY = this.posY;
        }

        this.chasingPosX += var14 * 0.25;
        this.chasingPosZ += var5 * 0.25;
        this.chasingPosY += var3 * 0.25;
        if (this.ridingEntity == null) {
            this.startMinecartRidingCoordinate = null;
        }

        if (!this.worldObj.isRemote) {
            this.foodStats.onUpdate(this);
            this.triggerAchievement(StatList.minutesPlayedStat);
            if (this.isEntityAlive()) {
                this.triggerAchievement(StatList.timeSinceDeathStat);
            }
        }

        int var9 = 29999999;
        double var10 = MathHelper.clamp_double(this.posX, -2.9999999E7, 2.9999999E7);
        double var12 = MathHelper.clamp_double(this.posZ, -2.9999999E7, 2.9999999E7);
        if (var10 != this.posX || var12 != this.posZ) {
            this.setPosition(var10, this.posY, var12);
        }
    }

    @Override
    public int getMaxInPortalTime() {
        return this.capabilities.disableDamage ? 0 : 80;
    }

    @Override
    protected String getSwimSound() {
        return "game.player.swim";
    }

    @Override
    protected String getSplashSound() {
        return "game.player.swim.splash";
    }

    @Override
    public int getPortalCooldown() {
        return 10;
    }

    @Override
    public void playSound(String par0, float par1, float par2) {
        this.worldObj.playSoundToNearExcept(this, par0, par1, par2);
    }

    protected void updateItemUse(ItemStack par0, int par1) {
        if (par0.getItemUseAction() == EnumAction.DRINK) {
            this.playSound("random.drink", 0.5F, this.worldObj.rand.nextFloat() * 0.1F + 0.9F);
        }

        if (par0.getItemUseAction() == EnumAction.EAT) {
            for (int var3 = 0; var3 < par1; var3++) {
                Vec3 var4 = new Vec3((this.rand.nextFloat() - 0.5) * 0.1, Math.random() * 0.1 + 0.1, 0.0);
                var4 = var4.rotatePitch(-this.rotationPitch * (float) Math.PI / 180.0F);
                var4 = var4.rotateYaw(-this.rotationYaw * (float) Math.PI / 180.0F);
                double var5 = -this.rand.nextFloat() * 0.6 - 0.3;
                Vec3 var7 = new Vec3((this.rand.nextFloat() - 0.5) * 0.3, var5, 0.6);
                var7 = var7.rotatePitch(-this.rotationPitch * (float) Math.PI / 180.0F);
                var7 = var7.rotateYaw(-this.rotationYaw * (float) Math.PI / 180.0F);
                var7 = var7.addVector(this.posX, this.posY + this.getEyeHeight(), this.posZ);
                if (par0.getHasSubtypes()) {
                    this.worldObj
                        .spawnParticle(
                            EnumParticleTypes.ITEM_CRACK,
                            var7.xCoord,
                            var7.yCoord,
                            var7.zCoord,
                            var4.xCoord,
                            var4.yCoord + 0.05,
                            var4.zCoord,
                            Item.getIdFromItem(par0.getItem()),
                            par0.getMetadata()
                        );
                } else {
                    this.worldObj
                        .spawnParticle(
                            EnumParticleTypes.ITEM_CRACK,
                            var7.xCoord,
                            var7.yCoord,
                            var7.zCoord,
                            var4.xCoord,
                            var4.yCoord + 0.05,
                            var4.zCoord,
                            Item.getIdFromItem(par0.getItem())
                        );
                }
            }

            this.playSound(
                "random.eat",
                0.5F + 0.5F * this.rand.nextInt(2),
                (this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F + 1.0F
            );
        }
    }

    protected void onItemUseFinish() {
        if (this.itemInUse != null) {
            this.updateItemUse(this.itemInUse, 16);
            int var1 = this.itemInUse.stackSize;
            ItemStack var2 = this.itemInUse.onItemUseFinish(this.worldObj, this);
            if (var2 != this.itemInUse || var2 != null && var2.stackSize != var1) {
                this.inventory.mainInventory[this.inventory.currentItem] = var2;
                if (var2.stackSize == 0) {
                    this.inventory.mainInventory[this.inventory.currentItem] = null;
                }
            }

            this.clearItemInUse();
        }
    }

    @Override
    public void handleStatusUpdate(byte par0) {
        if (par0 == 9) {
            this.onItemUseFinish();
        } else if (par0 == 23) {
            this.hasReducedDebug = false;
        } else if (par0 == 22) {
            this.hasReducedDebug = true;
        } else {
            super.handleStatusUpdate(par0);
        }
    }

    @Override
    protected boolean isMovementBlocked() {
        return this.getHealth() <= 0.0F || this.isPlayerSleeping();
    }

    protected void closeScreen() {
        this.openContainer = this.inventoryContainer;
    }

    @Override
    public void updateRidden() {
        if (!this.worldObj.isRemote && this.isSneaking()) {
            this.mountEntity(null);
            this.setSneaking(false);
        } else {
            double var1 = this.posX;
            double var3 = this.posY;
            double var5 = this.posZ;
            float var7 = this.rotationYaw;
            float var8 = this.rotationPitch;
            super.updateRidden();
            this.prevCameraYaw = this.cameraYaw;
            this.cameraYaw = 0.0F;
            this.addMountedMovementStat(this.posX - var1, this.posY - var3, this.posZ - var5);
            if (this.ridingEntity instanceof EntityPig) {
                this.rotationPitch = var8;
                this.rotationYaw = var7;
                this.renderYawOffset = ((EntityPig)this.ridingEntity).renderYawOffset;
            }
        }
    }

    @Override
    public void preparePlayerToSpawn() {
        this.setSize(0.6F, 1.8F);
        super.preparePlayerToSpawn();
        this.setHealth(this.getMaxHealth());
        this.deathTime = 0;
    }

    @Override
    protected void updateEntityActionState() {
        super.updateEntityActionState();
        this.updateArmSwingProgress();
        this.rotationYawHead = this instanceof EntityPlayerSP && FakeRotationUtil.isActived()
            ? FakeRotationUtil.getSmoothedYaw()
            : this.rotationYaw;
        this.rotationPitchHead = this.rotationPitch;
    }

    @Override
    public void onLivingUpdate() {
        if (this.flyToggleTimer > 0) {
            this.flyToggleTimer--;
        }

        if (this.worldObj.getDifficulty() == EnumDifficulty.PEACEFUL
            && this.worldObj.getGameRules().getBoolean("naturalRegeneration")) {
            if (this.getHealth() < this.getMaxHealth() && this.ticksExisted % 20 == 0) {
                this.heal(1.0F);
            }

            if (this.foodStats.needFood() && this.ticksExisted % 10 == 0) {
                this.foodStats.setFoodLevel(this.foodStats.getFoodLevel() + 1);
            }
        }

        this.inventory.decrementAnimations();
        this.prevCameraYaw = this.cameraYaw;
        super.onLivingUpdate();
        IAttributeInstance var1 = this.getEntityAttribute(SharedMonsterAttributes.movementSpeed);
        if (!this.worldObj.isRemote) {
            var1.setBaseValue(this.capabilities.getWalkSpeed());
        }

        this.jumpMovementFactor = this.speedInAir;
        if (this.isSprinting()) {
            this.jumpMovementFactor = (float)(this.jumpMovementFactor + this.speedInAir * 0.3);
        }

        this.setAIMoveSpeed((float)var1.getAttributeValue());
        float var2 = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ);
        float var3 = (float)(Math.atan(-this.motionY * 0.2F) * 15.0);
        if (var2 > 0.1F) {
            var2 = 0.1F;
        }

        if (!this.onGround || this.getHealth() <= 0.0F) {
            var2 = 0.0F;
        }

        if (this.onGround || this.getHealth() <= 0.0F) {
            var3 = 0.0F;
        }

        this.cameraYaw = this.cameraYaw + (var2 - this.cameraYaw) * 0.4F;
        this.cameraPitch = this.cameraPitch + (var3 - this.cameraPitch) * 0.8F;
        if (this.getHealth() > 0.0F && !this.isSpectator()) {
            AxisAlignedBB var4 = null;
            if (this.ridingEntity != null && !this.ridingEntity.isDead) {
                var4 = this.getEntityBoundingBox()
                    .union(this.ridingEntity.getEntityBoundingBox())
                    .expand(1.0, 0.0, 1.0);
            } else {
                var4 = this.getEntityBoundingBox().expand(1.0, 0.5, 1.0);
            }

            List var5 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, var4);

            for (int var6 = 0; var6 < var5.size(); var6++) {
                Entity var7 = (Entity)var5.get(var6);
                if (!var7.isDead) {
                    this.collideWithPlayer(var7);
                }
            }
        }
    }

    private void collideWithPlayer(Entity par0) {
        par0.onCollideWithPlayer(this);
    }

    public int getScore() {
        return this.dataWatcher.getWatchableObjectInt(18);
    }

    public void setScore(int par0) {
        this.dataWatcher.updateObject(18, par0);
    }

    public void addScore(int par0) {
        int var2 = this.getScore();
        this.dataWatcher.updateObject(18, var2 + par0);
    }

    @Override
    public void onDeath(DamageSource par0) {
        super.onDeath(par0);
        this.setSize(0.2F, 0.2F);
        this.setPosition(this.posX, this.posY, this.posZ);
        this.motionY = 0.1F;
        if (this.getName().equals("Notch")) {
            this.dropItem(new ItemStack(Items.apple, 1), true, false);
        }

        if (!this.worldObj.getGameRules().getBoolean("keepInventory")) {
            this.inventory.dropAllItems();
        }

        if (par0 != null) {
            this.motionX = -MathHelper.cos((this.attackedAtYaw + this.rotationYaw) * (float) Math.PI / 180.0F) * 0.1F;
            this.motionZ = -MathHelper.sin((this.attackedAtYaw + this.rotationYaw) * (float) Math.PI / 180.0F) * 0.1F;
        } else {
            this.motionX = this.motionZ = 0.0;
        }

        this.triggerAchievement(StatList.deathsStat);
        this.func_175145_a(StatList.timeSinceDeathStat);
    }

    @Override
    protected String getHurtSound() {
        return "game.player.hurt";
    }

    @Override
    protected String getDeathSound() {
        return "game.player.die";
    }

    @Override
    public void addToPlayerScore(Entity par0, int par1) {
        this.addScore(par1);
        Collection var3 = this.getWorldScoreboard().getObjectivesFromCriteria(IScoreObjectiveCriteria.totalKillCount);
        if (par0 instanceof EntityPlayer) {
            this.triggerAchievement(StatList.playerKillsStat);
            var3.addAll(this.getWorldScoreboard().getObjectivesFromCriteria(IScoreObjectiveCriteria.playerKillCount));
            var3.addAll(this.func_175137_e(par0));
        } else {
            this.triggerAchievement(StatList.mobKillsStat);
        }

        for (ScoreObjective var5 : var3) {
            Score var6 = this.getWorldScoreboard().getValueFromObjective(this.getName(), var5);
            var6.func_96648_a();
        }
    }

    private Collection<ScoreObjective> func_175137_e(Entity par0) {
        ScorePlayerTeam var2 = this.getWorldScoreboard().getPlayersTeam(this.getName());
        if (var2 != null) {
            int var3 = var2.getChatFormat().getColorIndex();
            if (var3 >= 0 && var3 < IScoreObjectiveCriteria.field_178793_i.length) {
                for (ScoreObjective var5 : this.getWorldScoreboard()
                    .getObjectivesFromCriteria(IScoreObjectiveCriteria.field_178793_i[var3])) {
                    Score var6 = this.getWorldScoreboard().getValueFromObjective(par0.getName(), var5);
                    var6.func_96648_a();
                }
            }
        }

        ScorePlayerTeam var7 = this.getWorldScoreboard().getPlayersTeam(par0.getName());
        if (var7 != null) {
            int var8 = var7.getChatFormat().getColorIndex();
            if (var8 >= 0 && var8 < IScoreObjectiveCriteria.field_178792_h.length) {
                return this.getWorldScoreboard()
                    .getObjectivesFromCriteria(IScoreObjectiveCriteria.field_178792_h[var8]);
            }
        }

        return Lists.newArrayList();
    }

    public EntityItem dropOneItem(boolean par0) {
        return this.dropItem(
            this.inventory
                .decrStackSize(
                    this.inventory.currentItem,
                    par0 && this.inventory.getCurrentItem() != null ? this.inventory.getCurrentItem().stackSize : 1
                ),
            false,
            true
        );
    }

    public EntityItem dropPlayerItemWithRandomChoice(ItemStack par0, boolean par1) {
        return this.dropItem(par0, false, false);
    }

    public EntityItem dropItem(ItemStack par0, boolean par1, boolean par2) {
        if (par0 == null) {
            return null;
        }

        if (par0.stackSize == 0) {
            return null;
        }

        double var4 = this.posY - 0.3F + this.getEyeHeight();
        EntityItem var6 = new EntityItem(this.worldObj, this.posX, var4, this.posZ, par0);
        var6.setPickupDelay(40);
        if (par2) {
            var6.setThrower(this.getName());
        }

        if (par1) {
            float var7 = this.rand.nextFloat() * 0.5F;
            float var8 = this.rand.nextFloat() * (float) Math.PI * 2.0F;
            var6.motionX = -MathHelper.sin(var8) * var7;
            var6.motionZ = MathHelper.cos(var8) * var7;
            var6.motionY = 0.2F;
        } else {
            float var9 = 0.3F;
            var6.motionX = -MathHelper.sin(this.rotationYaw / 180.0F * (float) Math.PI)
                * MathHelper.cos(this.rotationPitch / 180.0F * (float) Math.PI)
                * var9;
            var6.motionZ = MathHelper.cos(this.rotationYaw / 180.0F * (float) Math.PI)
                * MathHelper.cos(this.rotationPitch / 180.0F * (float) Math.PI)
                * var9;
            var6.motionY = -MathHelper.sin(this.rotationPitch / 180.0F * (float) Math.PI) * var9 + 0.1F;
            float var11 = this.rand.nextFloat() * (float) Math.PI * 2.0F;
            var9 = 0.02F * this.rand.nextFloat();
            var6.motionX = var6.motionX + Math.cos(var11) * var9;
            var6.motionY = var6.motionY + (this.rand.nextFloat() - this.rand.nextFloat()) * 0.1F;
            var6.motionZ = var6.motionZ + Math.sin(var11) * var9;
        }

        this.joinEntityItemWithWorld(var6);
        if (par2) {
            this.triggerAchievement(StatList.dropStat);
        }

        return var6;
    }

    protected void joinEntityItemWithWorld(EntityItem par0) {
        this.worldObj.spawnEntityInWorld(par0);
    }

    public float getToolDigEfficiency(Block par0) {
        float var2 = this.inventory.getStrVsBlock(par0);
        if (var2 > 1.0F) {
            int var3 = EnchantmentHelper.getEfficiencyModifier(this);
            ItemStack var4 = this.inventory.getCurrentItem();
            if (var3 > 0 && var4 != null) {
                var2 += var3 * var3 + 1;
            }
        }

        if (this.isPotionActive(Potion.digSpeed)) {
            var2 *= 1.0F + (this.getActivePotionEffect(Potion.digSpeed).getAmplifier() + 1) * 0.2F;
        }

        if (this.isPotionActive(Potion.digSlowdown)) {
            float var5;
            switch (this.getActivePotionEffect(Potion.digSlowdown).getAmplifier()) {
                case 0:
                    var5 = 0.3F;
                    break;
                case 1:
                    var5 = 0.09F;
                    break;
                case 2:
                    var5 = 0.0027F;
                    break;
                case 3:
                default:
                    var5 = 8.1E-4F;
            }

            var2 *= var5;
        }

        if (this.isInsideOfMaterial(Material.water) && !EnchantmentHelper.getAquaAffinityModifier(this)) {
            var2 /= 5.0F;
        }

        if (!this.onGround) {
            var2 /= 5.0F;
        }

        return var2;
    }

    public boolean canHarvestBlock(Block par0) {
        return this.inventory.canHeldItemHarvest(par0);
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        super.readEntityFromNBT(par0);
        this.entityUniqueID = getUUID(this.gameProfile);
        NBTTagList var2 = par0.getTagList("Inventory", 10);
        this.inventory.readFromNBT(var2);
        this.inventory.currentItem = par0.getInteger("SelectedItemSlot");
        this.sleeping = par0.getBoolean("Sleeping");
        this.sleepTimer = par0.getShort("SleepTimer");
        this.experience = par0.getFloat("XpP");
        this.experienceLevel = par0.getInteger("XpLevel");
        this.experienceTotal = par0.getInteger("XpTotal");
        this.xpSeed = par0.getInteger("XpSeed");
        if (this.xpSeed == 0) {
            this.xpSeed = this.rand.nextInt();
        }

        this.setScore(par0.getInteger("Score"));
        if (this.sleeping) {
            this.playerLocation = new BlockPos(this);
            this.wakeUpPlayer(true, true, false);
        }

        if (par0.hasKey("SpawnX", 99) && par0.hasKey("SpawnY", 99) && par0.hasKey("SpawnZ", 99)) {
            this.spawnChunk = new BlockPos(
                par0.getInteger("SpawnX"), par0.getInteger("SpawnY"), par0.getInteger("SpawnZ")
            );
            this.spawnForced = par0.getBoolean("SpawnForced");
        }

        this.foodStats.readNBT(par0);
        this.capabilities.readCapabilitiesFromNBT(par0);
        if (par0.hasKey("EnderItems", 9)) {
            NBTTagList var3 = par0.getTagList("EnderItems", 10);
            this.theInventoryEnderChest.loadInventoryFromNBT(var3);
        }
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        super.writeEntityToNBT(par0);
        par0.setTag("Inventory", this.inventory.writeToNBT(new NBTTagList()));
        par0.setInteger("SelectedItemSlot", this.inventory.currentItem);
        par0.setBoolean("Sleeping", this.sleeping);
        par0.setShort("SleepTimer", (short)this.sleepTimer);
        par0.setFloat("XpP", this.experience);
        par0.setInteger("XpLevel", this.experienceLevel);
        par0.setInteger("XpTotal", this.experienceTotal);
        par0.setInteger("XpSeed", this.xpSeed);
        par0.setInteger("Score", this.getScore());
        if (this.spawnChunk != null) {
            par0.setInteger("SpawnX", this.spawnChunk.getX());
            par0.setInteger("SpawnY", this.spawnChunk.getY());
            par0.setInteger("SpawnZ", this.spawnChunk.getZ());
            par0.setBoolean("SpawnForced", this.spawnForced);
        }

        this.foodStats.writeNBT(par0);
        this.capabilities.writeCapabilitiesToNBT(par0);
        par0.setTag("EnderItems", this.theInventoryEnderChest.saveInventoryToNBT());
        ItemStack var2 = this.inventory.getCurrentItem();
        if (var2 != null && var2.getItem() != null) {
            par0.setTag("SelectedItem", var2.writeToNBT(new NBTTagCompound()));
        }
    }

    @Override
    public boolean attackEntityFrom(DamageSource par0, float par1) {
        if (this.isEntityInvulnerable(par0)) {
            return false;
        }

        if (this.capabilities.disableDamage && !par0.canHarmInCreative()) {
            return false;
        }

        this.entityAge = 0;
        if (this.getHealth() <= 0.0F) {
            return false;
        }

        if (this.isPlayerSleeping() && !this.worldObj.isRemote) {
            this.wakeUpPlayer(true, true, false);
        }

        if (par0.isDifficultyScaled()) {
            if (this.worldObj.getDifficulty() == EnumDifficulty.PEACEFUL) {
                par1 = 0.0F;
            }

            if (this.worldObj.getDifficulty() == EnumDifficulty.EASY) {
                par1 = par1 / 2.0F + 1.0F;
            }

            if (this.worldObj.getDifficulty() == EnumDifficulty.HARD) {
                par1 = par1 * 3.0F / 2.0F;
            }
        }

        return par1 == 0.0F ? false : super.attackEntityFrom(par0, par1);
    }

    public boolean canAttackPlayer(EntityPlayer par0) {
        Team var2 = this.getTeam();
        Team var3 = par0.getTeam();
        return var2 == null || !var2.isSameTeam(var3) || var2.getAllowFriendlyFire();
    }

    @Override
    protected void damageArmor(float par0) {
        this.inventory.damageArmor(par0);
    }

    @Override
    public int getTotalArmorValue() {
        return this.inventory.getTotalArmorValue();
    }

    public float getArmorVisibility() {
        int var1 = 0;

        for (ItemStack var5 : this.inventory.armorInventory) {
            if (var5 != null) {
                var1++;
            }
        }

        return (float)var1 / this.inventory.armorInventory.length;
    }

    @Override
    protected void damageEntity(DamageSource par0, float par1) {
        if (!this.isEntityInvulnerable(par0)) {
            if (!par0.isUnblockable() && this.isBlocking() && par1 > 0.0F) {
                par1 = (1.0F + par1) * 0.5F;
            }

            par1 = this.applyArmorCalculations(par0, par1);
            par1 = this.applyPotionDamageCalculations(par0, par1);
            float var3 = par1;
            par1 = Math.max(par1 - this.getAbsorptionAmount(), 0.0F);
            this.setAbsorptionAmount(this.getAbsorptionAmount() - (var3 - par1));
            if (par1 != 0.0F) {
                this.addExhaustion(par0.getHungerDamage());
                float var4 = this.getHealth();
                this.setHealth(this.getHealth() - par1);
                this.getCombatTracker().trackDamage(par0, var4, par1);
                if (par1 < 3.4028235E37F) {
                    this.addStat(StatList.damageTakenStat, Math.round(par1 * 10.0F));
                }
            }
        }
    }

    public void openEditSign(TileEntitySign par0) {
    }

    public void openEditCommandBlock(CommandBlockLogic par0) {
    }

    public void displayVillagerTradeGui(IMerchant par0) {
    }

    public void displayGUIChest(IInventory par0) {
    }

    public void displayGUIHorse(EntityHorse par0, IInventory par1) {
    }

    public void displayGui(IInteractionObject par0) {
    }

    public void displayGUIBook(ItemStack par0) {
    }

    public boolean interactWith(Entity par0) {
        if (this.isSpectator()) {
            if (par0 instanceof IInventory) {
                this.displayGUIChest((IInventory)par0);
            }

            return false;
        } else {
            ItemStack var2 = this.getCurrentEquippedItem();
            ItemStack var3 = var2 != null ? var2.copy() : null;
            if (!par0.interactFirst(this)) {
                if (var2 != null && par0 instanceof EntityLivingBase) {
                    if (this.capabilities.isCreativeMode) {
                        var2 = var3;
                    }

                    if (var2.interactWithEntity(this, (EntityLivingBase)par0)) {
                        if (var2.stackSize <= 0 && !this.capabilities.isCreativeMode) {
                            this.destroyCurrentEquippedItem();
                        }

                        return true;
                    }
                }

                return false;
            } else {
                if (var2 != null && var2 == this.getCurrentEquippedItem()) {
                    if (var2.stackSize <= 0 && !this.capabilities.isCreativeMode) {
                        this.destroyCurrentEquippedItem();
                    } else if (var2.stackSize < var3.stackSize && this.capabilities.isCreativeMode) {
                        var2.stackSize = var3.stackSize;
                    }
                }

                return true;
            }
        }
    }

    public ItemStack getCurrentEquippedItem() {
        return this.inventory.getCurrentItem();
    }

    public void destroyCurrentEquippedItem() {
        this.inventory.setInventorySlotContents(this.inventory.currentItem, null);
    }

    @Override
    public double getYOffset() {
        return -0.35;
    }

    public void attackTargetEntityWithCurrentItem(Entity par0) {
        if (par0.canAttackWithItem() && !par0.hitByEntity(this)) {
            float var2 = (float)this.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue();
            int var3 = 0;
            float var4 = 0.0F;
            if (par0 instanceof EntityLivingBase) {
                var4 = EnchantmentHelper.getModifierForCreature(
                    this.getHeldItem(), ((EntityLivingBase)par0).getCreatureAttribute()
                );
            } else {
                var4 = EnchantmentHelper.getModifierForCreature(this.getHeldItem(), EnumCreatureAttribute.UNDEFINED);
            }

            var3 += EnchantmentHelper.getKnockbackModifier(this);
            if (this.isSprinting()) {
                var3++;
            }

            if (var2 > 0.0F || var4 > 0.0F) {
                boolean var5 = this.fallDistance > 0.0F
                    && !this.onGround
                    && !this.isOnLadder()
                    && !this.isInWater()
                    && !this.isPotionActive(Potion.blindness)
                    && this.ridingEntity == null
                    && par0 instanceof EntityLivingBase;
                if (var5 && var2 > 0.0F) {
                    var2 *= 1.5F;
                }

                var2 += var4;
                boolean var6 = false;
                int var7 = EnchantmentHelper.getFireAspectModifier(this);
                if (par0 instanceof EntityLivingBase && var7 > 0 && !par0.isBurning()) {
                    var6 = true;
                    par0.setFire(1);
                }

                double var8 = par0.motionX;
                double var10 = par0.motionY;
                double var12 = par0.motionZ;
                boolean var14 = par0.attackEntityFrom(DamageSource.causePlayerDamage(this), var2);
                if (var14) {
                    if (var3 > 0) {
                        par0.addVelocity(
                            -MathHelper.sin(this.rotationYaw * (float) Math.PI / 180.0F) * var3 * 0.5F,
                            0.1,
                            MathHelper.cos(this.rotationYaw * (float) Math.PI / 180.0F) * var3 * 0.5F
                        );
                        KeepSprintEvent var15 = new KeepSprintEvent();
                        Client.INSTANCE.getEventProtocol().handleEvent(var15);
                        if (!var15.isCancelled()) {
                            this.motionX *= 0.6;
                            this.motionZ *= 0.6;
                            this.setSprinting(false);
                        }
                    }

                    if (par0 instanceof EntityPlayerMP && par0.velocityChanged) {
                        ((EntityPlayerMP)par0).playerNetServerHandler.sendPacket(new S12PacketEntityVelocity(par0));
                        par0.velocityChanged = false;
                        par0.motionX = var8;
                        par0.motionY = var10;
                        par0.motionZ = var12;
                    }

                    if (var5) {
                        this.onCriticalHit(par0);
                    }

                    if (var4 > 0.0F) {
                        this.onEnchantmentCritical(par0);
                    }

                    if (var2 >= 18.0F) {
                        this.triggerAchievement(AchievementList.overkill);
                    }

                    this.setLastAttacker(par0);
                    if (par0 instanceof EntityLivingBase) {
                        EnchantmentHelper.applyThornEnchantments((EntityLivingBase)par0, this);
                    }

                    EnchantmentHelper.applyArthropodEnchantments(this, par0);
                    ItemStack var21 = this.getCurrentEquippedItem();
                    Entity var16 = par0;
                    if (par0 instanceof EntityDragonPart) {
                        IEntityMultiPart var17 = ((EntityDragonPart)par0).entityDragonObj;
                        if (var17 instanceof EntityLivingBase) {
                            var16 = (EntityLivingBase)var17;
                        }
                    }

                    if (var21 != null && var16 instanceof EntityLivingBase) {
                        var21.hitEntity((EntityLivingBase)var16, this);
                        if (var21.stackSize <= 0) {
                            this.destroyCurrentEquippedItem();
                        }
                    }

                    if (par0 instanceof EntityLivingBase) {
                        this.addStat(StatList.damageDealtStat, Math.round(var2 * 10.0F));
                        if (var7 > 0) {
                            par0.setFire(var7 * 4);
                        }
                    }

                    this.addExhaustion(0.3F);
                } else if (var6) {
                    par0.extinguish();
                }
            }
        }
    }

    public void onCriticalHit(Entity par0) {
    }

    public void onEnchantmentCritical(Entity par0) {
    }

    public void respawnPlayer() {
    }

    @Override
    public void setDead() {
        super.setDead();
        this.inventoryContainer.onContainerClosed(this);
        if (this.openContainer != null) {
            this.openContainer.onContainerClosed(this);
        }
    }

    @Override
    public boolean isEntityInsideOpaqueBlock() {
        return !this.sleeping && super.isEntityInsideOpaqueBlock();
    }

    public boolean isUser() {
        return false;
    }

    public UUID getUUID() {
        return this.getGameProfile().getId();
    }

    public GameProfile getGameProfile() {
        return this.gameProfile;
    }

    public EntityPlayer.EnumStatus trySleep(BlockPos par0) {
        if (!this.worldObj.isRemote) {
            if (this.isPlayerSleeping() || !this.isEntityAlive()) {
                return EntityPlayer.EnumStatus.OTHER_PROBLEM;
            }

            if (!this.worldObj.provider.isSurfaceWorld()) {
                return EntityPlayer.EnumStatus.NOT_POSSIBLE_HERE;
            }

            if (this.worldObj.isDaytime()) {
                return EntityPlayer.EnumStatus.NOT_POSSIBLE_NOW;
            }

            if (Math.abs(this.posX - par0.getX()) > 3.0
                || Math.abs(this.posY - par0.getY()) > 2.0
                || Math.abs(this.posZ - par0.getZ()) > 3.0) {
                return EntityPlayer.EnumStatus.TOO_FAR_AWAY;
            }

            double var2 = 8.0;
            double var4 = 5.0;
            List var6 = this.worldObj
                .getEntitiesWithinAABB(
                    EntityMob.class,
                    new AxisAlignedBB(
                        par0.getX() - var2,
                        par0.getY() - var4,
                        par0.getZ() - var2,
                        par0.getX() + var2,
                        par0.getY() + var4,
                        par0.getZ() + var2
                    )
                );
            if (!var6.isEmpty()) {
                return EntityPlayer.EnumStatus.NOT_SAFE;
            }
        }

        if (this.isRiding()) {
            this.mountEntity(null);
        }

        this.setSize(0.2F, 0.2F);
        if (this.worldObj.isBlockLoaded(par0)) {
            EnumFacing var7 = this.worldObj.getBlockState(par0).getValue(BlockDirectional.FACING);
            float var3 = 0.5F;
            float var8 = 0.5F;
            switch (var7) {
                case SOUTH:
                    var8 = 0.9F;
                    break;
                case NORTH:
                    var8 = 0.1F;
                    break;
                case WEST:
                    var3 = 0.1F;
                    break;
                case EAST:
                    var3 = 0.9F;
            }

            this.func_175139_a(var7);
            this.setPosition(par0.getX() + var3, par0.getY() + 0.6875F, par0.getZ() + var8);
        } else {
            this.setPosition(par0.getX() + 0.5F, par0.getY() + 0.6875F, par0.getZ() + 0.5F);
        }

        this.sleeping = true;
        this.sleepTimer = 0;
        this.playerLocation = par0;
        this.motionX = this.motionZ = this.motionY = 0.0;
        if (!this.worldObj.isRemote) {
            this.worldObj.updateAllPlayersSleepingFlag();
        }

        return EntityPlayer.EnumStatus.OK;
    }

    private void func_175139_a(EnumFacing par0) {
        this.renderOffsetX = 0.0F;
        this.renderOffsetZ = 0.0F;
        switch (par0) {
            case SOUTH:
                this.renderOffsetZ = -1.8F;
                break;
            case NORTH:
                this.renderOffsetZ = 1.8F;
                break;
            case WEST:
                this.renderOffsetX = 1.8F;
                break;
            case EAST:
                this.renderOffsetX = -1.8F;
        }
    }

    public void wakeUpPlayer(boolean par0, boolean par1, boolean par2) {
        this.setSize(0.6F, 1.8F);
        IBlockState var4 = this.worldObj.getBlockState(this.playerLocation);
        if (this.playerLocation != null && var4.getBlock() == Blocks.bed) {
            this.worldObj.setBlockState(this.playerLocation, var4.withProperty(BlockBed.OCCUPIED, Boolean.FALSE), 4);
            BlockPos var5 = BlockBed.getSafeExitLocation(this.worldObj, this.playerLocation, 0);
            if (var5 == null) {
                var5 = this.playerLocation.up();
            }

            this.setPosition(var5.getX() + 0.5F, var5.getY() + 0.1F, var5.getZ() + 0.5F);
        }

        this.sleeping = false;
        if (!this.worldObj.isRemote && par1) {
            this.worldObj.updateAllPlayersSleepingFlag();
        }

        this.sleepTimer = par0 ? 0 : 100;
        if (par2) {
            this.setSpawnPoint(this.playerLocation, false);
        }
    }

    private boolean isInBed() {
        return this.worldObj.getBlockState(this.playerLocation).getBlock() == Blocks.bed;
    }

    public static BlockPos getBedSpawnLocation(World par0, BlockPos par1, boolean par2) {
        Block var3 = par0.getBlockState(par1).getBlock();
        if (var3 != Blocks.bed) {
            if (!par2) {
                return null;
            }

            boolean var4 = var3.canSpawnInBlock();
            boolean var5 = par0.getBlockState(par1.up()).getBlock().canSpawnInBlock();
            return var4 && var5 ? par1 : null;
        } else {
            return BlockBed.getSafeExitLocation(par0, par1, 0);
        }
    }

    public float getBedOrientationInDegrees() {
        if (this.playerLocation != null) {
            EnumFacing var1 = this.worldObj.getBlockState(this.playerLocation).getValue(BlockDirectional.FACING);
            switch (var1) {
                case SOUTH:
                    return 90.0F;
                case NORTH:
                    return 270.0F;
                case WEST:
                    return 0.0F;
                case EAST:
                    return 180.0F;
            }
        }

        return 0.0F;
    }

    @Override
    public boolean isPlayerSleeping() {
        return this.sleeping;
    }

    public boolean isPlayerFullyAsleep() {
        return this.sleeping && this.sleepTimer >= 100;
    }

    public int getSleepTimer() {
        return this.sleepTimer;
    }

    public void addChatComponentMessage(IChatComponent par0) {
    }

    public BlockPos getBedLocation() {
        return this.spawnChunk;
    }

    public boolean isSpawnForced() {
        return this.spawnForced;
    }

    public void setSpawnPoint(BlockPos par0, boolean par1) {
        if (par0 != null) {
            this.spawnChunk = par0;
            this.spawnForced = par1;
        } else {
            this.spawnChunk = null;
            this.spawnForced = false;
        }
    }

    public void triggerAchievement(StatBase par0) {
        this.addStat(par0, 1);
    }

    public void addStat(StatBase par0, int par1) {
    }

    public void func_175145_a(StatBase par0) {
    }

    @Override
    public void jump() {
        super.jump();
        this.triggerAchievement(StatList.jumpStat);
        if (this.isSprinting()) {
            this.addExhaustion(0.8F);
        } else {
            this.addExhaustion(0.2F);
        }
    }

    @Override
    public void moveEntityWithHeading(float par0, float par1) {
        double var3 = this.posX;
        double var5 = this.posY;
        double var7 = this.posZ;
        if (this.capabilities.isFlying && this.ridingEntity == null) {
            double var9 = this.motionY;
            float var11 = this.jumpMovementFactor;
            this.jumpMovementFactor = this.capabilities.getFlySpeed() * (this.isSprinting() ? 2 : 1);
            super.moveEntityWithHeading(par0, par1);
            this.motionY = var9 * 0.6;
            this.jumpMovementFactor = var11;
        } else {
            super.moveEntityWithHeading(par0, par1);
        }

        this.addMovementStat(this.posX - var3, this.posY - var5, this.posZ - var7);
    }

    @Override
    public float getAIMoveSpeed() {
        return (float)this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).getAttributeValue();
    }

    public void addMovementStat(double par0, double par1, double par2) {
        if (this.ridingEntity == null) {
            if (this.isInsideOfMaterial(Material.water)) {
                int var7 = Math.round(MathHelper.sqrt_double(par0 * par0 + par2 * par2 + par2 * par2) * 100.0F);
                if (var7 > 0) {
                    this.addStat(StatList.distanceDoveStat, var7);
                    this.addExhaustion(0.015F * var7 * 0.01F);
                }
            } else if (this.isInWater()) {
                int var8 = Math.round(MathHelper.sqrt_double(par0 * par0 + par2 * par2) * 100.0F);
                if (var8 > 0) {
                    this.addStat(StatList.distanceSwumStat, var8);
                    this.addExhaustion(0.015F * var8 * 0.01F);
                }
            } else if (this.isOnLadder()) {
                if (par2 > 0.0) {
                    this.addStat(StatList.distanceClimbedStat, (int)Math.round(par2 * 100.0));
                }
            } else if (this.onGround) {
                int var9 = Math.round(MathHelper.sqrt_double(par0 * par0 + par2 * par2) * 100.0F);
                if (var9 > 0) {
                    this.addStat(StatList.distanceWalkedStat, var9);
                    if (this.isSprinting()) {
                        this.addStat(StatList.distanceSprintedStat, var9);
                        this.addExhaustion(0.099999994F * var9 * 0.01F);
                    } else {
                        if (this.isSneaking()) {
                            this.addStat(StatList.distanceCrouchedStat, var9);
                        }

                        this.addExhaustion(0.01F * var9 * 0.01F);
                    }
                }
            } else {
                int var10 = Math.round(MathHelper.sqrt_double(par0 * par0 + par2 * par2) * 100.0F);
                if (var10 > 25) {
                    this.addStat(StatList.distanceFlownStat, var10);
                }
            }
        }
    }

    private void addMountedMovementStat(double par0, double par1, double par2) {
        if (this.ridingEntity != null) {
            int var7 = Math.round(MathHelper.sqrt_double(par0 * par0 + par2 * par2 + par2 * par2) * 100.0F);
            if (var7 > 0) {
                if (this.ridingEntity instanceof EntityMinecart) {
                    this.addStat(StatList.distanceByMinecartStat, var7);
                    if (this.startMinecartRidingCoordinate == null) {
                        this.startMinecartRidingCoordinate = new BlockPos(this);
                    } else if (this.startMinecartRidingCoordinate
                            .distanceSq(
                                MathHelper.floor_double(this.posX),
                                MathHelper.floor_double(this.posY),
                                MathHelper.floor_double(this.posZ)
                            )
                        >= 1000000.0) {
                        this.triggerAchievement(AchievementList.onARail);
                    }
                } else if (this.ridingEntity instanceof EntityBoat) {
                    this.addStat(StatList.distanceByBoatStat, var7);
                } else if (this.ridingEntity instanceof EntityPig) {
                    this.addStat(StatList.distanceByPigStat, var7);
                } else if (this.ridingEntity instanceof EntityHorse) {
                    this.addStat(StatList.distanceByHorseStat, var7);
                }
            }
        }
    }

    @Override
    public void fall(float par0, float par1) {
        if (!this.capabilities.allowFlying) {
            if (par0 >= 2.0F) {
                this.addStat(StatList.distanceFallenStat, (int)Math.round(par0 * 100.0));
            }

            super.fall(par0, par1);
        }
    }

    @Override
    protected void resetHeight() {
        if (!this.isSpectator()) {
            super.resetHeight();
        }
    }

    @Override
    protected String getFallSoundString(int par0) {
        return par0 > 4 ? "game.player.hurt.fall.big" : "game.player.hurt.fall.small";
    }

    @Override
    public void onKillEntity(EntityLivingBase par0) {
        if (par0 instanceof IMob) {
            this.triggerAchievement(AchievementList.killEnemy);
        }

        EntityList.EntityEggInfo var2 = EntityList.entityEggs.get(EntityList.getEntityID(par0));
        if (var2 != null) {
            this.triggerAchievement(var2.field_151512_d);
        }
    }

    @Override
    public void setInWeb() {
        if (!this.capabilities.isFlying) {
            super.setInWeb();
        }
    }

    @Override
    public ItemStack getCurrentArmor(int par0) {
        return this.inventory.armorItemInSlot(par0);
    }

    public void addExperience(int par0) {
        this.addScore(par0);
        int var2 = Integer.MAX_VALUE - this.experienceTotal;
        if (par0 > var2) {
            par0 = var2;
        }

        this.experience = this.experience + (float)par0 / this.xpBarCap();

        for (this.experienceTotal += par0; this.experience >= 1.0F; this.experience = this.experience / this.xpBarCap()) {
            this.experience = (this.experience - 1.0F) * this.xpBarCap();
            this.addExperienceLevel(1);
        }
    }

    public int getXPSeed() {
        return this.xpSeed;
    }

    public void removeExperienceLevel(int par0) {
        this.experienceLevel -= par0;
        if (this.experienceLevel < 0) {
            this.experienceLevel = 0;
            this.experience = 0.0F;
            this.experienceTotal = 0;
        }

        this.xpSeed = this.rand.nextInt();
    }

    public void addExperienceLevel(int par0) {
        this.experienceLevel += par0;
        if (this.experienceLevel < 0) {
            this.experienceLevel = 0;
            this.experience = 0.0F;
            this.experienceTotal = 0;
        }

        if (par0 > 0 && this.experienceLevel % 5 == 0 && this.lastXPSound < this.ticksExisted - 100.0F) {
            float var2 = this.experienceLevel > 30 ? 1.0F : this.experienceLevel / 30.0F;
            this.worldObj.playSoundAtEntity(this, "random.levelup", var2 * 0.75F, 1.0F);
            this.lastXPSound = this.ticksExisted;
        }
    }

    public int xpBarCap() {
        return this.experienceLevel >= 30
            ? 112 + (this.experienceLevel - 30) * 9
            : (this.experienceLevel >= 15 ? 37 + (this.experienceLevel - 15) * 5 : 7 + this.experienceLevel * 2);
    }

    public void addExhaustion(float par0) {
        if (!this.capabilities.disableDamage && !this.worldObj.isRemote) {
            this.foodStats.addExhaustion(par0);
        }
    }

    public FoodStats getFoodStats() {
        return this.foodStats;
    }

    public boolean canEat(boolean par0) {
        return (par0 || this.foodStats.needFood()) && !this.capabilities.disableDamage;
    }

    public boolean shouldHeal() {
        return this.getHealth() > 0.0F && this.getHealth() < this.getMaxHealth();
    }

    public void setItemInUse(ItemStack par0, int par1) {
        if (par0 != this.itemInUse) {
            this.itemInUse = par0;
            this.itemInUseCount = par1;
            if (!this.worldObj.isRemote) {
                this.setEating(true);
            }
        }
    }

    public boolean isAllowEdit() {
        return this.capabilities.allowEdit;
    }

    public boolean canPlayerEdit(BlockPos par0, EnumFacing par1, ItemStack par2) {
        if (this.capabilities.allowEdit) {
            return true;
        }

        if (par2 == null) {
            return false;
        }

        BlockPos var4 = par0.offset(par1.getOpposite());
        Block var5 = this.worldObj.getBlockState(var4).getBlock();
        return par2.canPlaceOn(var5) || par2.canEditBlocks();
    }

    @Override
    protected int getExperiencePoints(EntityPlayer par0) {
        if (this.worldObj.getGameRules().getBoolean("keepInventory")) {
            return 0;
        }

        int var2 = this.experienceLevel * 7;
        return Math.min(var2, 100);
    }

    @Override
    public boolean isPlayer() {
        return true;
    }

    @Override
    public boolean getAlwaysRenderNameTagForRender() {
        return true;
    }

    public void clonePlayer(EntityPlayer par0, boolean par1) {
        if (par1) {
            this.inventory.copyInventory(par0.inventory);
            this.setHealth(par0.getHealth());
            this.foodStats = par0.foodStats;
            this.experienceLevel = par0.experienceLevel;
            this.experienceTotal = par0.experienceTotal;
            this.experience = par0.experience;
            this.setScore(par0.getScore());
            this.lastPortalPos = par0.lastPortalPos;
            this.lastPortalVec = par0.lastPortalVec;
            this.teleportDirection = par0.teleportDirection;
        } else if (this.worldObj.getGameRules().getBoolean("keepInventory")) {
            this.inventory.copyInventory(par0.inventory);
            this.experienceLevel = par0.experienceLevel;
            this.experienceTotal = par0.experienceTotal;
            this.experience = par0.experience;
            this.setScore(par0.getScore());
        }

        this.xpSeed = par0.xpSeed;
        this.theInventoryEnderChest = par0.theInventoryEnderChest;
        this.getDataWatcher().updateObject(10, par0.getDataWatcher().getWatchableObjectByte(10));
    }

    @Override
    protected boolean canTriggerWalking() {
        return !this.capabilities.isFlying;
    }

    public void sendPlayerAbilities() {
    }

    public void setGameType(WorldSettings.GameType par0) {
    }

    @Override
    public String getName() {
        return this.gameProfile.getName();
    }

    public InventoryEnderChest getInventoryEnderChest() {
        return this.theInventoryEnderChest;
    }

    @Override
    public ItemStack getEquipmentInSlot(int par0) {
        return par0 == 0 ? this.inventory.getCurrentItem() : this.inventory.armorInventory[par0 - 1];
    }

    @Override
    public ItemStack getHeldItem() {
        return this.inventory.getCurrentItem();
    }

    @Override
    public void setCurrentItemOrArmor(int par0, ItemStack par1) {
        this.inventory.armorInventory[par0] = par1;
    }

    @Override
    public boolean isInvisibleToPlayer(EntityPlayer par0) {
        if (!this.isInvisible()) {
            return false;
        }

        if (par0.isSpectator()) {
            return false;
        }

        Team var2 = this.getTeam();
        return var2 == null || par0 == null || par0.getTeam() != var2 || !var2.getSeeFriendlyInvisiblesEnabled();
    }

    public abstract boolean isSpectator();

    @Override
    public ItemStack[] getInventory() {
        return this.inventory.armorInventory;
    }

    @Override
    public boolean isPushedByWater() {
        return !this.capabilities.isFlying;
    }

    public Scoreboard getWorldScoreboard() {
        return this.worldObj.getScoreboard();
    }

    @Override
    public Team getTeam() {
        return this.getWorldScoreboard().getPlayersTeam(this.getName());
    }

    @Override
    public IChatComponent getDisplayName() {
        String var1 = ScorePlayerTeam.formatPlayerName(this.getTeam(), this.getName());
        if (this.playerDisplayName == null || !var1.equals(this.lastFormattedName)) {
            ChatComponentText var2 = new ChatComponentText(var1);
            var2.getChatStyle()
                .setChatClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/msg " + this.getName() + " "));
            var2.getChatStyle().setChatHoverEvent(this.getHoverEvent());
            var2.getChatStyle().setInsertion(this.getName());
            this.playerDisplayName = var2;
            this.lastFormattedName = var1;
        }

        return this.playerDisplayName;
    }

    @Override
    public float getEyeHeight() {
        float var1 = 1.62F;
        if (this.isPlayerSleeping()) {
            var1 = 0.2F;
        }

        if (this.isSneaking()) {
            var1 -= 0.08F;
        }

        return var1;
    }

    @Override
    public void setAbsorptionAmount(float par0) {
        if (par0 < 0.0F) {
            par0 = 0.0F;
        }

        this.getDataWatcher().updateObject(17, par0);
    }

    @Override
    public float getAbsorptionAmount() {
        return this.getDataWatcher().getWatchableObjectFloat(17);
    }

    public static UUID getUUID(GameProfile par0) {
        UUID var1 = par0.getId();
        if (var1 == null) {
            var1 = getOfflineUUID(par0.getName());
        }

        return var1;
    }

    public static UUID getOfflineUUID(String par0) {
        return UUID.nameUUIDFromBytes(("OfflinePlayer:" + par0).getBytes(Charsets.UTF_8));
    }

    public boolean canOpen(LockCode par0) {
        if (par0.isEmpty()) {
            return true;
        }

        ItemStack var2 = this.getCurrentEquippedItem();
        return var2 != null && var2.hasDisplayName() && var2.getDisplayName().equals(par0.getLock());
    }

    public boolean isWearing(EnumPlayerModelParts par0) {
        return (this.getDataWatcher().getWatchableObjectByte(10) & par0.getPartMask()) == par0.getPartMask();
    }

    @Override
    public boolean sendCommandFeedback() {
        return MinecraftServer.getServer().worldServers[0].getGameRules().getBoolean("sendCommandFeedback");
    }

    @Override
    public boolean replaceItemInInventory(int par0, ItemStack par1) {
        if (par0 >= 0 && par0 < this.inventory.mainInventory.length) {
            this.inventory.setInventorySlotContents(par0, par1);
            return true;
        }

        int var3 = par0 - 100;
        if (var3 >= 0 && var3 < this.inventory.armorInventory.length) {
            int var5 = var3 + 1;
            if (par1 != null && par1.getItem() != null) {
                if (par1.getItem() instanceof ItemArmor) {
                    if (EntityLiving.getArmorPosition(par1) != var5) {
                        return false;
                    }
                } else if (var5 != 4 || par1.getItem() != Items.skull && !(par1.getItem() instanceof ItemBlock)) {
                    return false;
                }
            }

            this.inventory.setInventorySlotContents(var3 + this.inventory.mainInventory.length, par1);
            return true;
        } else {
            int var4 = par0 - 200;
            if (var4 >= 0 && var4 < this.theInventoryEnderChest.getSizeInventory()) {
                this.theInventoryEnderChest.setInventorySlotContents(var4, par1);
                return true;
            } else {
                return false;
            }
        }
    }

    public boolean hasReducedDebug() {
        return this.hasReducedDebug;
    }

    public void setReducedDebug(boolean par0) {
        this.hasReducedDebug = par0;
    }

    public enum EnumChatVisibility {
        FULL(0, "options.chat.visibility.full"),
        SYSTEM(1, "options.chat.visibility.system"),
        HIDDEN(2, "options.chat.visibility.hidden");

        private static final EntityPlayer.EnumChatVisibility[] ID_LOOKUP = new EntityPlayer.EnumChatVisibility[values().length];
        private final int chatVisibility;
        private final String resourceKey;

        EnumChatVisibility(int par2, String par3) {
            this.chatVisibility = par2;
            this.resourceKey = par3;
        }

        public int getChatVisibility() {
            return this.chatVisibility;
        }

        public static EntityPlayer.EnumChatVisibility getEnumChatVisibility(int par0) {
            return ID_LOOKUP[par0 % ID_LOOKUP.length];
        }

        public String getResourceKey() {
            return this.resourceKey;
        }

        static {
            for (EntityPlayer.EnumChatVisibility var3 : values()) {
                ID_LOOKUP[var3.chatVisibility] = var3;
            }
        }
    }

    public enum EnumStatus {
        OK,
        NOT_POSSIBLE_HERE,
        NOT_POSSIBLE_NOW,
        TOO_FAR_AWAY,
        OTHER_PROBLEM,
        NOT_SAFE;
    }
}
