package net.minecraft.entity;

import dev.tenacity.utils.player.FakeRotationUtil;
import dev.tenacity.event.impl.player.StrafeEvent;
import dev.tenacity.Client;
import dev.tenacity.event.impl.player.LivingDeathEvent;
import dev.tenacity.module.impl.render.Animations;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.BaseAttributeMap;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.ai.attributes.ServersideAttributeMap;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.network.play.server.S04PacketEntityEquipment;
import net.minecraft.network.play.server.S0BPacketAnimation;
import net.minecraft.network.play.server.S0DPacketCollectItem;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionHelper;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.CombatTracker;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

public abstract class EntityLivingBase extends Entity {
    private static final UUID sprintingSpeedBoostModifierUUID = UUID.fromString("662A6B8D-DA3E-4C1C-8813-96EA6097278D");
    private static final AttributeModifier sprintingSpeedBoostModifier = new AttributeModifier(
            sprintingSpeedBoostModifierUUID, "Sprinting speed boost", 0.3F, 2
        )
        .setSaved(false);
    private BaseAttributeMap attributeMap;
    private final CombatTracker _combatTracker = new CombatTracker(this);
    private final Map<Integer, PotionEffect> activePotionsMap = Maps.newHashMap();
    private final ItemStack[] previousEquipment = new ItemStack[5];
    public boolean isSwingInProgress;
    public int swingProgressInt;
    public int arrowHitTimer;
    public int hurtTime;
    public int maxHurtTime;
    public float attackedAtYaw;
    public int deathTime;
    public float prevSwingProgress;
    public float swingProgress;
    public float prevLimbSwingAmount;
    public float limbSwingAmount;
    public float limbSwing;
    public int maxHurtResistantTime = 20;
    public float prevCameraPitch;
    public float cameraPitch;
    public float randomUnused2;
    public float randomUnused1;
    public float renderYawOffset;
    public float prevRenderYawOffset;
    public float rotationYawHead;
    public float prevRotationYawHead;
    public float rotationPitchHead;
    public float prevRotationPitchHead;
    public float jumpMovementFactor = 0.02F;
    protected EntityPlayer attackingPlayer;
    protected int recentlyHit;
    protected boolean dead;
    protected int entityAge;
    protected float prevOnGroundSpeedFactor;
    protected float onGroundSpeedFactor;
    protected float movedDistance;
    protected float prevMovedDistance;
    protected float unused180;
    protected int scoreValue;
    protected float lastDamage;
    protected boolean isJumping;
    public float moveStrafing;
    public float moveForward;
    protected float randomYawVelocity;
    protected int newPosRotationIncrements;
    protected double newPosX;
    protected double newPosY;
    protected double newPosZ;
    protected double newRotationYaw;
    protected double newRotationPitch;
    private boolean potionsNeedUpdate = true;
    private EntityLivingBase entityLivingToAttack;
    private int revengeTimer;
    private EntityLivingBase lastAttacker;
    private int lastAttackerTime;
    private float landMovementFactor;
    private int jumpTicks;
    private float absorptionAmount;

    public int getHurtTime() {
        return this.hurtTime;
    }

    public float getRotationPitchHead() {
        return this.rotationPitchHead;
    }

    public boolean isThePlayer() {
        return this == Minecraft.getMinecraft().thePlayer;
    }

    public boolean isMob() {
        return this instanceof EntityMob;
    }

    public boolean isAnimal() {
        return this instanceof EntityAnimal;
    }

    public boolean isVillager() {
        return this instanceof EntityVillager;
    }

    @Override
    public void onKillCommand() {
        this.attackEntityFrom(DamageSource.outOfWorld, Float.MAX_VALUE);
    }

    public EntityLivingBase(World par0) {
        super(par0);
        this.applyEntityAttributes();
        this.setHealth(this.getMaxHealth());
        this.preventEntitySpawning = true;
        this.randomUnused1 = (float)((Math.random() + 1.0) * 0.01F);
        this.setPosition(this.posX, this.posY, this.posZ);
        this.randomUnused2 = (float)Math.random() * 12398.0F;
        this.rotationYaw = (float)(Math.random() * Math.PI * 2.0);
        this.rotationYawHead = this.rotationYaw;
        this.rotationPitchHead = this.rotationPitch;
        this.stepHeight = 0.6F;
    }

    @Override
    protected void entityInit() {
        this.dataWatcher.addObject(7, 0);
        this.dataWatcher.addObject(8, (byte)0);
        this.dataWatcher.addObject(9, (byte)0);
        this.dataWatcher.addObject(6, 1.0F);
    }

    protected void applyEntityAttributes() {
        this.getAttributeMap().registerAttribute(SharedMonsterAttributes.maxHealth);
        this.getAttributeMap().registerAttribute(SharedMonsterAttributes.knockbackResistance);
        this.getAttributeMap().registerAttribute(SharedMonsterAttributes.movementSpeed);
    }

    @Override
    protected void updateFallState(double par0, boolean par1, Block par2, BlockPos par3) {
        if (!this.isInWater()) {
            this.handleWaterMovement();
        }

        if (!this.worldObj.isRemote && this.fallDistance > 3.0F && par2) {
            IBlockState var6 = this.worldObj.getBlockState(par3);
            Block var7 = var6.getBlock();
            float var8 = MathHelper.ceiling_float_int(this.fallDistance - 3.0F);
            if (var7.getMaterial() != Material.air) {
                double var9 = Math.min(0.2F + var8 / 15.0F, 10.0F);
                if (var9 > 2.5) {
                    var9 = 2.5;
                }

                int var11 = (int)(150.0 * var9);
                ((WorldServer)this.worldObj)
                    .spawnParticle(
                        EnumParticleTypes.BLOCK_DUST,
                        this.posX,
                        this.posY,
                        this.posZ,
                        var11,
                        0.0,
                        0.0,
                        0.0,
                        0.15F,
                        Block.getStateId(var6)
                    );
            }
        }

        super.updateFallState(par0, (boolean)par2, par3, par3);
    }

    public boolean canBreatheUnderwater() {
        return false;
    }

    @Override
    public void onEntityUpdate() {
        this.prevSwingProgress = this.swingProgress;
        super.onEntityUpdate();
        this.worldObj.theProfiler.startSection("livingEntityBaseTick");
        boolean var1 = this instanceof EntityPlayer;
        if (this.isEntityAlive()) {
            if (this.isEntityInsideOpaqueBlock()) {
                this.attackEntityFrom(DamageSource.inWall, 1.0F);
            } else if (var1 && !this.worldObj.getWorldBorder().contains(this.getEntityBoundingBox())) {
                double var2 = this.worldObj.getWorldBorder().getClosestDistance(this)
                    + this.worldObj.getWorldBorder().getDamageBuffer();
                if (var2 < 0.0) {
                    this.attackEntityFrom(
                        DamageSource.inWall,
                        Math.max(1, MathHelper.floor_double(-var2 * this.worldObj.getWorldBorder().getDamageAmount()))
                    );
                }
            }
        }

        if (this.isImmuneToFire() || this.worldObj.isRemote) {
            this.extinguish();
        }

        boolean var7 = var1 && ((EntityPlayer)this).capabilities.disableDamage;
        if (this.isEntityAlive()) {
            if (this.isInsideOfMaterial(Material.water)) {
                if (!this.canBreatheUnderwater() && !this.isPotionActive(Potion.waterBreathing.id) && !var7) {
                    this.setAir(this.decreaseAirSupply(this.getAir()));
                    if (this.getAir() == -20) {
                        this.setAir(0);

                        for (int var3 = 0; var3 < 8; var3++) {
                            float var4 = this.rand.nextFloat() - this.rand.nextFloat();
                            float var5 = this.rand.nextFloat() - this.rand.nextFloat();
                            float var6 = this.rand.nextFloat() - this.rand.nextFloat();
                            this.worldObj
                                .spawnParticle(
                                    EnumParticleTypes.WATER_BUBBLE,
                                    this.posX + var4,
                                    this.posY + var5,
                                    this.posZ + var6,
                                    this.motionX,
                                    this.motionY,
                                    this.motionZ
                                );
                        }

                        this.attackEntityFrom(DamageSource.drown, 2.0F);
                    }
                }

                if (!this.worldObj.isRemote && this.isRiding() && this.ridingEntity instanceof EntityLivingBase) {
                    this.mountEntity((Entity)null);
                }
            } else {
                this.setAir(300);
            }
        }

        if (this.isEntityAlive() && this.isWet()) {
            this.extinguish();
        }

        this.prevCameraPitch = this.cameraPitch;
        if (this.hurtTime > 0) {
            this.hurtTime--;
        }

        if (this.hurtResistantTime > 0 && !(this instanceof EntityPlayerMP)) {
            this.hurtResistantTime--;
        }

        if (this.getHealth() <= 0.0F) {
            this.onDeathUpdate();
        }

        if (this.recentlyHit > 0) {
            this.recentlyHit--;
        } else {
            this.attackingPlayer = null;
        }

        if (this.lastAttacker != null && !this.lastAttacker.isEntityAlive()) {
            this.lastAttacker = null;
        }

        if (this.entityLivingToAttack != null) {
            if (!this.entityLivingToAttack.isEntityAlive()) {
                this.setRevengeTarget((EntityLivingBase)null);
            } else if (this.ticksExisted - this.revengeTimer > 100) {
                this.setRevengeTarget((EntityLivingBase)null);
            }
        }

        this.updatePotionEffects();
        this.prevMovedDistance = this.movedDistance;
        this.prevRenderYawOffset = this.renderYawOffset;
        this.prevRotationYawHead = this.rotationYawHead;
        this.prevRotationPitchHead = this.rotationPitchHead;
        this.prevRotationYaw = this.rotationYaw;
        this.prevRotationPitch = this.rotationPitch;
        this.worldObj.theProfiler.endSection();
    }

    public boolean isChild() {
        return false;
    }

    protected void onDeathUpdate() {
        this.deathTime++;
        if (this.deathTime == 20) {
            if (!this.worldObj.isRemote
                && (this.recentlyHit > 0 || this.isPlayer())
                && this.canDropLoot()
                && this.worldObj.getGameRules().getBoolean("doMobLoot")) {
                int var1 = this.getExperiencePoints(this.attackingPlayer);

                while (var1 > 0) {
                    int var2 = EntityXPOrb.getXPSplit(var1);
                    var1 -= var2;
                    this.worldObj
                        .spawnEntityInWorld(new EntityXPOrb(this.worldObj, this.posX, this.posY, this.posZ, var2));
                }
            }

            this.setDead();

            for (int var8 = 0; var8 < 20; var8++) {
                double var9 = this.rand.nextGaussian() * 0.02;
                double var4 = this.rand.nextGaussian() * 0.02;
                double var6 = this.rand.nextGaussian() * 0.02;
                this.worldObj
                    .spawnParticle(
                        EnumParticleTypes.EXPLOSION_NORMAL,
                        this.posX + this.rand.nextFloat() * this.width * 2.0F - this.width,
                        this.posY + this.rand.nextFloat() * this.height,
                        this.posZ + this.rand.nextFloat() * this.width * 2.0F - this.width,
                        var9,
                        var4,
                        var6
                    );
            }
        }
    }

    protected boolean canDropLoot() {
        return !this.isChild();
    }

    protected int decreaseAirSupply(int par0) {
        int var2 = EnchantmentHelper.getRespiration(this);
        return var2 > 0 && this.rand.nextInt(var2 + 1) > 0 ? par0 : par0 - 1;
    }

    protected int getExperiencePoints(EntityPlayer par0) {
        return 0;
    }

    public boolean isPlayer() {
        return false;
    }

    public Random getRNG() {
        return this.rand;
    }

    public EntityLivingBase getAITarget() {
        return this.entityLivingToAttack;
    }

    public int getRevengeTimer() {
        return this.revengeTimer;
    }

    public void setRevengeTarget(EntityLivingBase par0) {
        this.entityLivingToAttack = par0;
        this.revengeTimer = this.ticksExisted;
    }

    public EntityLivingBase getLastAttacker() {
        return this.lastAttacker;
    }

    public int getLastAttackerTime() {
        return this.lastAttackerTime;
    }

    public void setLastAttacker(Entity par0) {
        if (par0 instanceof EntityLivingBase) {
            this.lastAttacker = (EntityLivingBase)par0;
        } else {
            this.lastAttacker = null;
        }

        this.lastAttackerTime = this.ticksExisted;
    }

    public int getAge() {
        return this.entityAge;
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        par0.setFloat("HealF", this.getHealth());
        par0.setShort("Health", (short)Math.ceil(this.getHealth()));
        par0.setShort("HurtTime", (short)this.hurtTime);
        par0.setInteger("HurtByTimestamp", this.revengeTimer);
        par0.setShort("DeathTime", (short)this.deathTime);
        par0.setFloat("AbsorptionAmount", this.getAbsorptionAmount());

        for (ItemStack var5 : this.getInventory()) {
            if (var5 != null) {
                this.attributeMap.removeAttributeModifiers(var5.getAttributeModifiers());
            }
        }

        par0.setTag("Attributes", SharedMonsterAttributes.writeBaseAttributeMapToNBT(this.getAttributeMap()));

        for (ItemStack var12 : this.getInventory()) {
            if (var12 != null) {
                this.attributeMap.applyAttributeModifiers(var12.getAttributeModifiers());
            }
        }

        if (!this.activePotionsMap.isEmpty()) {
            NBTTagList var7 = new NBTTagList();

            for (PotionEffect var11 : this.activePotionsMap.values()) {
                var7.appendTag(var11.writeCustomPotionEffectToNBT(new NBTTagCompound()));
            }

            par0.setTag("ActiveEffects", var7);
        }
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        this.setAbsorptionAmount(par0.getFloat("AbsorptionAmount"));
        if (par0.hasKey("Attributes", 9) && this.worldObj != null && !this.worldObj.isRemote) {
            SharedMonsterAttributes.setAttributeModifiers(this.getAttributeMap(), par0.getTagList("Attributes", 10));
        }

        if (par0.hasKey("ActiveEffects", 9)) {
            NBTTagList var2 = par0.getTagList("ActiveEffects", 10);

            for (int var3 = 0; var3 < var2.tagCount(); var3++) {
                NBTTagCompound var4 = var2.getCompoundTagAt(var3);
                PotionEffect var5 = PotionEffect.readCustomPotionEffectFromNBT(var4);
                if (var5 != null) {
                    this.activePotionsMap.put(var5.getPotionID(), var5);
                }
            }
        }

        if (par0.hasKey("HealF", 99)) {
            this.setHealth(par0.getFloat("HealF"));
        } else {
            NBTBase var6 = par0.getTag("Health");
            if (var6 == null) {
                this.setHealth(this.getMaxHealth());
            } else if (var6.getId() == 5) {
                this.setHealth(((NBTTagFloat)var6).getFloat());
            } else if (var6.getId() == 2) {
                this.setHealth(((NBTTagShort)var6).getShort());
            }
        }

        this.hurtTime = par0.getShort("HurtTime");
        this.deathTime = par0.getShort("DeathTime");
        this.revengeTimer = par0.getInteger("HurtByTimestamp");
    }

    protected void updatePotionEffects() {
        Iterator var1 = this.activePotionsMap.keySet().iterator();

        while (var1.hasNext()) {
            Integer var2 = (Integer)var1.next();
            PotionEffect var3 = this.activePotionsMap.get(var2);
            if (!var3.onUpdate(this)) {
                if (!this.worldObj.isRemote) {
                    var1.remove();
                    this.onFinishedPotionEffect(var3);
                }
            } else if (var3.getDuration() % 600 == 0) {
                this.onChangedPotionEffect(var3, false);
            }
        }

        if (this.potionsNeedUpdate) {
            if (!this.worldObj.isRemote) {
                this.updatePotionMetadata();
            }

            this.potionsNeedUpdate = false;
        }

        int var11 = this.dataWatcher.getWatchableObjectInt(7);
        boolean var12 = this.dataWatcher.getWatchableObjectByte(8) > 0;
        if (var11 > 0) {
            boolean var4 = false;
            if (!this.isInvisible()) {
                var4 = this.rand.nextBoolean();
            } else {
                var4 = this.rand.nextInt(15) == 0;
            }

            if (var12) {
                var4 &= this.rand.nextInt(5) == 0;
            }

            if (var4 && var11 > 0) {
                double var5 = (var11 >> 16 & 0xFF) / 255.0;
                double var7 = (var11 >> 8 & 0xFF) / 255.0;
                double var9 = (var11 >> 0 & 0xFF) / 255.0;
                this.worldObj
                    .spawnParticle(
                        var12 ? EnumParticleTypes.SPELL_MOB_AMBIENT : EnumParticleTypes.SPELL_MOB,
                        this.posX + (this.rand.nextDouble() - 0.5) * this.width,
                        this.posY + this.rand.nextDouble() * this.height,
                        this.posZ + (this.rand.nextDouble() - 0.5) * this.width,
                        var5,
                        var7,
                        var9
                    );
            }
        }
    }

    protected void updatePotionMetadata() {
        if (this.activePotionsMap.isEmpty()) {
            this.resetPotionEffectMetadata();
            this.setInvisible(false);
        } else {
            int var1 = PotionHelper.calcPotionLiquidColor(this.activePotionsMap.values());
            this.dataWatcher
                .updateObject(8, (byte)(PotionHelper.getAreAmbient(this.activePotionsMap.values()) ? 1 : 0));
            this.dataWatcher.updateObject(7, var1);
            this.setInvisible(this.isPotionActive(Potion.invisibility.id));
        }
    }

    protected void resetPotionEffectMetadata() {
        this.dataWatcher.updateObject(8, (byte)0);
        this.dataWatcher.updateObject(7, 0);
    }

    public void clearActivePotions() {
        Iterator var1 = this.activePotionsMap.keySet().iterator();

        while (var1.hasNext()) {
            Integer var2 = (Integer)var1.next();
            PotionEffect var3 = this.activePotionsMap.get(var2);
            if (!this.worldObj.isRemote) {
                var1.remove();
                this.onFinishedPotionEffect(var3);
            }
        }
    }

    public Collection<PotionEffect> getActivePotionEffects() {
        return this.activePotionsMap.values();
    }

    public boolean isPotionActive(int par0) {
        return this.activePotionsMap.containsKey(par0);
    }

    public boolean isPotionActive(Potion par0) {
        return this.activePotionsMap.containsKey(par0.id);
    }

    public PotionEffect getActivePotionEffect(Potion par0) {
        return this.activePotionsMap.get(par0.id);
    }

    public void addPotionEffect(PotionEffect par0) {
        if (this.isPotionApplicable(par0)) {
            if (this.activePotionsMap.containsKey(par0.getPotionID())) {
                this.activePotionsMap.get(par0.getPotionID()).combine(par0);
                this.onChangedPotionEffect(this.activePotionsMap.get(par0.getPotionID()), true);
            } else {
                this.activePotionsMap.put(par0.getPotionID(), par0);
                this.onNewPotionEffect(par0);
            }
        }
    }

    public boolean isPotionApplicable(PotionEffect par0) {
        if (this.getCreatureAttribute() != EnumCreatureAttribute.UNDEAD) {
            return true;
        }

        int var2 = par0.getPotionID();
        return var2 != Potion.regeneration.id && var2 != Potion.poison.id;
    }

    public boolean isEntityUndead() {
        return this.getCreatureAttribute() == EnumCreatureAttribute.UNDEAD;
    }

    public void removePotionEffectClient(int par0) {
        this.activePotionsMap.remove(par0);
    }

    public void removePotionEffect(int par0) {
        PotionEffect var2 = this.activePotionsMap.remove(par0);
        if (var2 != null) {
            this.onFinishedPotionEffect(var2);
        }
    }

    protected void onNewPotionEffect(PotionEffect par0) {
        this.potionsNeedUpdate = true;
        if (!this.worldObj.isRemote) {
            Potion.potionTypes[par0.getPotionID()]
                .applyAttributesModifiersToEntity(this, this.getAttributeMap(), par0.getAmplifier());
        }
    }

    protected void onChangedPotionEffect(PotionEffect par0, boolean par1) {
        this.potionsNeedUpdate = true;
        if (par1 && !this.worldObj.isRemote) {
            Potion.potionTypes[par0.getPotionID()]
                .removeAttributesModifiersFromEntity(this, this.getAttributeMap(), par0.getAmplifier());
            Potion.potionTypes[par0.getPotionID()]
                .applyAttributesModifiersToEntity(this, this.getAttributeMap(), par0.getAmplifier());
        }
    }

    protected void onFinishedPotionEffect(PotionEffect par0) {
        this.potionsNeedUpdate = true;
        if (!this.worldObj.isRemote) {
            Potion.potionTypes[par0.getPotionID()]
                .removeAttributesModifiersFromEntity(this, this.getAttributeMap(), par0.getAmplifier());
        }
    }

    public void heal(float par0) {
        float var2 = this.getHealth();
        if (var2 > 0.0F) {
            this.setHealth(var2 + par0);
        }
    }

    public final float getHealth() {
        return this.dataWatcher.getWatchableObjectFloat(6);
    }

    public void setHealth(float par0) {
        this.dataWatcher.updateObject(6, MathHelper.clamp_float(par0, 0.0F, this.getMaxHealth()));
    }

    @Override
    public boolean attackEntityFrom(DamageSource par0, float par1) {
        if (this.isEntityInvulnerable(par0)) {
            return false;
        }

        if (this.worldObj.isRemote) {
            return false;
        }

        this.entityAge = 0;
        if (this.getHealth() <= 0.0F) {
            return false;
        }

        if (par0.isFireDamage() && this.isPotionActive(Potion.fireResistance)) {
            return false;
        }

        if ((par0 == DamageSource.anvil || par0 == DamageSource.fallingBlock) && this.getEquipmentInSlot(4) != null) {
            this.getEquipmentInSlot(4).damageItem((int)(par1 * 4.0F + this.rand.nextFloat() * par1 * 2.0F), this);
            par1 *= 0.75F;
        }

        this.limbSwingAmount = 1.5F;
        boolean var3 = true;
        if (this.hurtResistantTime > this.maxHurtResistantTime / 2.0F) {
            if (par1 <= this.lastDamage) {
                return false;
            }

            this.damageEntity(par0, par1 - this.lastDamage);
            this.lastDamage = par1;
            var3 = false;
        } else {
            this.lastDamage = par1;
            this.hurtResistantTime = this.maxHurtResistantTime;
            this.damageEntity(par0, par1);
            this.hurtTime = this.maxHurtTime = 10;
        }

        this.attackedAtYaw = 0.0F;
        Entity var4 = par0.getEntity();
        if (var4 != null) {
            if (var4 instanceof EntityLivingBase) {
                this.setRevengeTarget((EntityLivingBase)var4);
            }

            if (var4 instanceof EntityPlayer) {
                this.recentlyHit = 100;
                this.attackingPlayer = (EntityPlayer)var4;
            } else if (var4 instanceof EntityWolf) {
                EntityWolf var5 = (EntityWolf)var4;
                if (var5.isTamed()) {
                    this.recentlyHit = 100;
                    this.attackingPlayer = null;
                }
            }
        }

        if (var3) {
            this.worldObj.setEntityState(this, (byte)2);
            if (par0 != DamageSource.drown) {
                this.setBeenAttacked();
            }

            if (var4 != null) {
                double var9 = var4.posX - this.posX;

                double var7;
                for (var7 = var4.posZ - this.posZ;
                    var9 * var9 + var7 * var7 < 1.0E-4;
                    var7 = (Math.random() - Math.random()) * 0.01
                ) {
                    var9 = (Math.random() - Math.random()) * 0.01;
                }

                this.attackedAtYaw = (float)(MathHelper.atan2(var7, var9) * 180.0 / Math.PI - this.rotationYaw);
                this.knockBack(var4, par1, var9, var7);
            } else {
                this.attackedAtYaw = (int)(Math.random() * 2.0) * 180;
            }
        }

        if (this.getHealth() <= 0.0F) {
            String var10 = this.getDeathSound();
            if (var3 && var10 != null) {
                this.playSound(var10, this.getSoundVolume(), this.getSoundPitch());
            }

            this.onDeath(par0);
        } else {
            String var11 = this.getHurtSound();
            if (var3 && var11 != null) {
                this.playSound(var11, this.getSoundVolume(), this.getSoundPitch());
            }
        }

        return true;
    }

    public void renderBrokenItemStack(ItemStack par0) {
        this.playSound("random.break", 0.8F, 0.8F + this.worldObj.rand.nextFloat() * 0.4F);

        for (int var2 = 0; var2 < 5; var2++) {
            Vec3 var3 = new Vec3((this.rand.nextFloat() - 0.5) * 0.1, Math.random() * 0.1 + 0.1, 0.0);
            var3 = var3.rotatePitch(-this.rotationPitch * (float) Math.PI / 180.0F);
            var3 = var3.rotateYaw(-this.rotationYaw * (float) Math.PI / 180.0F);
            double var4 = -this.rand.nextFloat() * 0.6 - 0.3;
            Vec3 var6 = new Vec3((this.rand.nextFloat() - 0.5) * 0.3, var4, 0.6);
            var6 = var6.rotatePitch(-this.rotationPitch * (float) Math.PI / 180.0F);
            var6 = var6.rotateYaw(-this.rotationYaw * (float) Math.PI / 180.0F);
            var6 = var6.addVector(this.posX, this.posY + this.getEyeHeight(), this.posZ);
            this.worldObj
                .spawnParticle(
                    EnumParticleTypes.ITEM_CRACK,
                    var6.xCoord,
                    var6.yCoord,
                    var6.zCoord,
                    var3.xCoord,
                    var3.yCoord + 0.05,
                    var3.zCoord,
                    Item.getIdFromItem(par0.getItem())
                );
        }
    }

    public void onDeath(DamageSource par0) {
        Entity var2 = par0.getEntity();
        EntityLivingBase var3 = this.getAttackingEntity();
        if (this.scoreValue >= 0 && var3 != null) {
            var3.addToPlayerScore(this, this.scoreValue);
        }

        if (var2 != null) {
            if (var2 instanceof EntityLivingBase) {
                Client.INSTANCE.getEventProtocol().handleEvent(new LivingDeathEvent(this, par0));
            }

            var2.onKillEntity(this);
        }

        this.dead = true;
        this.getCombatTracker().reset();
        if (!this.worldObj.isRemote) {
            int var4 = 0;
            if (var2 instanceof EntityPlayer) {
                var4 = EnchantmentHelper.getLootingModifier((EntityLivingBase)var2);
            }

            if (this.canDropLoot() && this.worldObj.getGameRules().getBoolean("doMobLoot")) {
                this.dropFewItems(this.recentlyHit > 0, var4);
                this.dropEquipment(this.recentlyHit > 0, var4);
                if (this.recentlyHit > 0 && this.rand.nextFloat() < 0.025F + var4 * 0.01F) {
                    this.addRandomDrop();
                }
            }
        }

        this.worldObj.setEntityState(this, (byte)3);
    }

    protected void dropEquipment(boolean par0, int par1) {
    }

    public void knockBack(Entity par0, float par1, double par2, double par3) {
        if (this.rand.nextDouble()
            >= this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).getAttributeValue()) {
            this.isAirBorne = true;
            float var7 = MathHelper.sqrt_double(par2 * par2 + par3 * par3);
            float var8 = 0.4F;
            this.motionX /= 2.0;
            this.motionY /= 2.0;
            this.motionZ /= 2.0;
            this.motionX -= par2 / var7 * var8;
            this.motionY += var8;
            this.motionZ -= par3 / var7 * var8;
            if (this.motionY > 0.4F) {
                this.motionY = 0.4F;
            }
        }
    }

    protected String getHurtSound() {
        return "game.neutral.hurt";
    }

    protected String getDeathSound() {
        return "game.neutral.die";
    }

    protected void addRandomDrop() {
    }

    protected void dropFewItems(boolean par0, int par1) {
    }

    public boolean isOnLadder() {
        int var1 = MathHelper.floor_double(this.posX);
        int var2 = MathHelper.floor_double(this.getEntityBoundingBox().minY);
        int var3 = MathHelper.floor_double(this.posZ);
        Block var4 = this.worldObj.getBlockState(new BlockPos(var1, var2, var3)).getBlock();
        return (var4 == Blocks.ladder || var4 == Blocks.vine)
            && (!(this instanceof EntityPlayer) || !((EntityPlayer)this).isSpectator());
    }

    @Override
    public boolean isEntityAlive() {
        return !this.isDead && this.getHealth() > 0.0F;
    }

    @Override
    public void fall(float par0, float par1) {
        super.fall(par0, par1);
        PotionEffect var3 = this.getActivePotionEffect(Potion.jump);
        float var4 = var3 != null ? var3.getAmplifier() + 1 : 0.0F;
        int var5 = MathHelper.ceiling_float_int((par0 - 3.0F - var4) * par1);
        if (var5 > 0) {
            this.playSound(this.getFallSoundString(var5), 1.0F, 1.0F);
            this.attackEntityFrom(DamageSource.fall, var5);
            int var6 = MathHelper.floor_double(this.posX);
            int var7 = MathHelper.floor_double(this.posY - 0.2F);
            int var8 = MathHelper.floor_double(this.posZ);
            Block var9 = this.worldObj.getBlockState(new BlockPos(var6, var7, var8)).getBlock();
            if (var9.getMaterial() != Material.air) {
                Block.SoundType var10 = var9.stepSound;
                this.playSound(var10.getStepSound(), var10.getVolume() * 0.5F, var10.getFrequency() * 0.75F);
            }
        }
    }

    protected String getFallSoundString(int par0) {
        return par0 > 4 ? "game.neutral.hurt.fall.big" : "game.neutral.hurt.fall.small";
    }

    @Override
    public void performHurtAnimation() {
        this.hurtTime = this.maxHurtTime = 10;
        this.attackedAtYaw = 0.0F;
    }

    public int getTotalArmorValue() {
        int var1 = 0;

        for (ItemStack var5 : this.getInventory()) {
            if (var5 != null && var5.getItem() instanceof ItemArmor) {
                int var6 = ((ItemArmor)var5.getItem()).damageReduceAmount;
                var1 += var6;
            }
        }

        return var1;
    }

    protected void damageArmor(float par0) {
    }

    protected float applyArmorCalculations(DamageSource par0, float par1) {
        if (!par0.isUnblockable()) {
            int var3 = 25 - this.getTotalArmorValue();
            float var4 = par1 * var3;
            this.damageArmor(par1);
            par1 = var4 / 25.0F;
        }

        return par1;
    }

    protected float applyPotionDamageCalculations(DamageSource par0, float par1) {
        if (par0.isDamageAbsolute()) {
            return par1;
        }

        if (this.isPotionActive(Potion.resistance) && par0 != DamageSource.outOfWorld) {
            int var3 = (this.getActivePotionEffect(Potion.resistance).getAmplifier() + 1) * 5;
            int var4 = 25 - var3;
            float var5 = par1 * var4;
            par1 = var5 / 25.0F;
        }

        if (par1 <= 0.0F) {
            return 0.0F;
        }

        int var6 = EnchantmentHelper.getEnchantmentModifierDamage(this.getInventory(), par0);
        if (var6 > 20) {
            var6 = 20;
        }

        if (var6 > 0 && var6 <= 20) {
            int var7 = 25 - var6;
            float var8 = par1 * var7;
            par1 = var8 / 25.0F;
        }

        return par1;
    }

    protected void damageEntity(DamageSource par0, float par1) {
        if (!this.isEntityInvulnerable(par0)) {
            par1 = this.applyArmorCalculations(par0, par1);
            par1 = this.applyPotionDamageCalculations(par0, par1);
            float var3 = par1;
            par1 = Math.max(par1 - this.getAbsorptionAmount(), 0.0F);
            this.setAbsorptionAmount(this.getAbsorptionAmount() - (var3 - par1));
            if (par1 != 0.0F) {
                float var4 = this.getHealth();
                this.setHealth(var4 - par1);
                this.getCombatTracker().trackDamage(par0, var4, par1);
                this.setAbsorptionAmount(this.getAbsorptionAmount() - par1);
            }
        }
    }

    public CombatTracker getCombatTracker() {
        return this._combatTracker;
    }

    public EntityLivingBase getAttackingEntity() {
        return this._combatTracker.func_94550_c() != null
            ? this._combatTracker.func_94550_c()
            : (
                this.attackingPlayer != null
                    ? this.attackingPlayer
                    : (this.entityLivingToAttack != null ? this.entityLivingToAttack : null)
            );
    }

    public final float getMaxHealth() {
        return (float)this.getEntityAttribute(SharedMonsterAttributes.maxHealth).getAttributeValue();
    }

    public final int getArrowCountInEntity() {
        return this.dataWatcher.getWatchableObjectByte(9);
    }

    public final void setArrowCountInEntity(int par0) {
        this.dataWatcher.updateObject(9, (byte)par0);
    }

    private int getArmSwingAnimationEnd() {
        return (
                Client.INSTANCE.getModuleCollection().get(Animations.class).isEnabled()
                    ? Animations.slowdown.getValue().intValue()
                    : 1
            )
            * (
                this.isPotionActive(Potion.digSpeed)
                    ? 6 - (1 + this.getActivePotionEffect(Potion.digSpeed).getAmplifier())
                    : (
                        this.isPotionActive(Potion.digSlowdown)
                            ? 6 + (1 + this.getActivePotionEffect(Potion.digSlowdown).getAmplifier()) * 2
                            : 6
                    )
            );
    }

    public void swingItem() {
        if (!this.isSwingInProgress
            || this.swingProgressInt >= this.getArmSwingAnimationEnd() / 2
            || this.swingProgressInt < 0) {
            this.swingProgressInt = -1;
            this.isSwingInProgress = true;
            if (this.worldObj instanceof WorldServer) {
                ((WorldServer)this.worldObj)
                    .getEntityTracker()
                    .sendToAllTrackingEntity(this, new S0BPacketAnimation(this, 0));
            }
        }
    }

    @Override
    public void handleStatusUpdate(byte par0) {
        if (par0 == 2) {
            this.limbSwingAmount = 1.5F;
            this.hurtResistantTime = this.maxHurtResistantTime;
            this.hurtTime = this.maxHurtTime = 10;
            this.attackedAtYaw = 0.0F;
            String var2 = this.getHurtSound();
            if (var2 != null) {
                this.playSound(
                    this.getHurtSound(),
                    this.getSoundVolume(),
                    (this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F + 1.0F
                );
            }

            this.attackEntityFrom(DamageSource.generic, 0.0F);
        } else if (par0 == 3) {
            String var3 = this.getDeathSound();
            if (var3 != null) {
                this.playSound(
                    this.getDeathSound(),
                    this.getSoundVolume(),
                    (this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F + 1.0F
                );
            }

            this.setHealth(0.0F);
            this.onDeath(DamageSource.generic);
        } else {
            super.handleStatusUpdate(par0);
        }
    }

    @Override
    protected void kill() {
        this.attackEntityFrom(DamageSource.outOfWorld, 4.0F);
    }

    protected void updateArmSwingProgress() {
        int var1 = this.getArmSwingAnimationEnd();
        if (this.isSwingInProgress) {
            this.swingProgressInt++;
            if (this.swingProgressInt >= var1) {
                this.swingProgressInt = 0;
                this.isSwingInProgress = false;
            }
        } else {
            this.swingProgressInt = 0;
        }

        this.swingProgress = (float)this.swingProgressInt / var1;
    }

    public IAttributeInstance getEntityAttribute(IAttribute par0) {
        return this.getAttributeMap().getAttributeInstance(par0);
    }

    public BaseAttributeMap getAttributeMap() {
        if (this.attributeMap == null) {
            this.attributeMap = new ServersideAttributeMap();
        }

        return this.attributeMap;
    }

    public EnumCreatureAttribute getCreatureAttribute() {
        return EnumCreatureAttribute.UNDEFINED;
    }

    public abstract ItemStack getHeldItem();

    public abstract ItemStack getEquipmentInSlot(int par0);

    public abstract ItemStack getCurrentArmor(int par0);

    @Override
    public abstract void setCurrentItemOrArmor(int par0, ItemStack par1);

    @Override
    public void setSprinting(boolean par0) {
        super.setSprinting(par0);
        IAttributeInstance var2 = this.getEntityAttribute(SharedMonsterAttributes.movementSpeed);
        if (var2.getModifier(sprintingSpeedBoostModifierUUID) != null) {
            var2.removeModifier(sprintingSpeedBoostModifier);
        }

        if (par0) {
            var2.applyModifier(sprintingSpeedBoostModifier);
        }
    }

    @Override
    public abstract ItemStack[] getInventory();

    protected float getSoundVolume() {
        return 1.0F;
    }

    protected float getSoundPitch() {
        return this.isChild()
            ? (this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F + 1.5F
            : (this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F + 1.0F;
    }

    protected boolean isMovementBlocked() {
        return this.getHealth() <= 0.0F;
    }

    public void dismountEntity(Entity par0) {
        double var2 = par0.posX;
        double var4 = par0.getEntityBoundingBox().minY + par0.height;
        double var6 = par0.posZ;
        byte var8 = 1;

        for (int var9 = -var8; var9 <= var8; var9++) {
            for (int var10 = -var8; var10 < var8; var10++) {
                if (var9 != 0 || var10 != 0) {
                    int var11 = (int)(this.posX + var9);
                    int var12 = (int)(this.posZ + var10);
                    AxisAlignedBB var13 = this.getEntityBoundingBox().offset(var9, 1.0, var10);
                    if (this.worldObj.getCollisionBoxes(var13).isEmpty()) {
                        if (World.doesBlockHaveSolidTopSurface(
                            this.worldObj, new BlockPos(var11, (int)this.posY, var12)
                        )) {
                            this.setPositionAndUpdate(this.posX + var9, this.posY + 1.0, this.posZ + var10);
                            return;
                        }

                        if (World.doesBlockHaveSolidTopSurface(
                                this.worldObj, new BlockPos(var11, (int)this.posY - 1, var12)
                            )
                            || this.worldObj
                                    .getBlockState(new BlockPos(var11, (int)this.posY - 1, var12))
                                    .getBlock()
                                    .getMaterial()
                                == Material.water) {
                            var2 = this.posX + var9;
                            var4 = this.posY + 1.0;
                            var6 = this.posZ + var10;
                        }
                    }
                }
            }
        }

        this.setPositionAndUpdate(var2, var4, var6);
    }

    @Override
    public boolean getAlwaysRenderNameTagForRender() {
        return false;
    }

    protected float getJumpUpwardsMotion() {
        return 0.42F;
    }

    protected void jump() {
        this.motionY = this.getJumpUpwardsMotion();
        if (this.isPotionActive(Potion.jump)) {
            this.motionY = this.motionY + (this.getActivePotionEffect(Potion.jump).getAmplifier() + 1) * 0.1F;
        }

        if (this.isSprinting()) {
            float var1 = (
                    this instanceof EntityPlayerSP && FakeRotationUtil.isActived() && !FakeRotationUtil.isMovementBypassed()
                        ? FakeRotationUtil.getSmoothedYaw()
                        : this.rotationYaw
                )
                * (float) (Math.PI / 180.0);
            this.motionX = this.motionX - MathHelper.sin(var1) * 0.2F;
            this.motionZ = this.motionZ + MathHelper.cos(var1) * 0.2F;
        }

        this.isAirBorne = true;
    }

    protected void updateAITick() {
        this.motionY += 0.04F;
    }

    protected void handleJumpLava() {
        this.motionY += 0.04F;
    }

    public void moveEntityWithHeading(float par0, float par1) {
        if (this.isServerWorld()) {
            if (!this.isInWater() || this instanceof EntityPlayer && ((EntityPlayer)this).capabilities.isFlying) {
                if (!this.isInLava() || this instanceof EntityPlayer && ((EntityPlayer)this).capabilities.isFlying) {
                    float var18 = 0.91F;
                    if (this.onGround) {
                        var18 = this.worldObj
                                .getBlockState(
                                    new BlockPos(
                                        MathHelper.floor_double(this.posX),
                                        MathHelper.floor_double(this.getEntityBoundingBox().minY) - 1,
                                        MathHelper.floor_double(this.posZ)
                                    )
                                )
                                .getBlock()
                                .slipperiness
                            * 0.91F;
                    }

                    float var4 = 0.16277136F / (var18 * var18 * var18);
                    float var22;
                    if (this.onGround) {
                        var22 = this.getAIMoveSpeed() * var4;
                    } else {
                        var22 = this.jumpMovementFactor;
                    }

                    if (!(this instanceof EntityPlayerSP)) {
                        this.moveFlying(par0, par1, var22);
                    } else {
                        StrafeEvent var27 = new StrafeEvent(par0, par1, var22);
                        Client.INSTANCE.getEventProtocol().handleEvent(var27);
                        par0 = var27.getStrafe();
                        par1 = var27.getForward();
                        var22 = var27.getFriction();
                        boolean var30 = FakeRotationUtil.isActived() && !FakeRotationUtil.isMovementBypassed();
                        float var34 = this.rotationYaw;
                        if (var30) {
                            this.rotationYaw = FakeRotationUtil.getSmoothedYaw();
                        }

                        this.moveFlying(par0, par1, var22);
                        if (var30) {
                            this.rotationYaw = var34;
                        }
                    }

                    var18 = 0.91F;
                    if (this.onGround) {
                        var18 = this.worldObj
                                .getBlockState(
                                    new BlockPos(
                                        MathHelper.floor_double(this.posX),
                                        MathHelper.floor_double(this.getEntityBoundingBox().minY) - 1,
                                        MathHelper.floor_double(this.posZ)
                                    )
                                )
                                .getBlock()
                                .slipperiness
                            * 0.91F;
                    }

                    if (this.isOnLadder()) {
                        float var28 = 0.15F;
                        this.motionX = MathHelper.clamp_double(this.motionX, -var28, var28);
                        this.motionZ = MathHelper.clamp_double(this.motionZ, -var28, var28);
                        this.fallDistance = 0.0F;
                        if (this.motionY < -0.15) {
                            this.motionY = -0.15;
                        }

                        boolean var31 = this.isSneaking() && this instanceof EntityPlayer;
                        if (var31 && this.motionY < 0.0) {
                            this.motionY = 0.0;
                        }
                    }

                    this.moveEntity(this.motionX, this.motionY, this.motionZ);
                    if (this.isCollidedHorizontally && this.isOnLadder()) {
                        this.motionY = 0.2;
                    }

                    if (this.worldObj.isRemote
                        && (
                            !this.worldObj.isBlockLoaded(new BlockPos((int)this.posX, 0, (int)this.posZ))
                                || !this.worldObj
                                    .getChunkFromBlockCoords(new BlockPos((int)this.posX, 0, (int)this.posZ))
                                    .isLoaded()
                        )) {
                        if (this.posY > 0.0) {
                            this.motionY = -0.1;
                        } else {
                            this.motionY = 0.0;
                        }
                    } else {
                        this.motionY -= 0.08;
                    }

                    this.motionY *= 0.98F;
                    this.motionX *= var18;
                    this.motionZ *= var18;
                } else {
                    double var17 = this.posY;
                    if (!(this instanceof EntityPlayerSP)) {
                        this.moveFlying(par0, par1, 0.02F);
                    } else {
                        StrafeEvent var21 = new StrafeEvent(par0, par1, 0.02F);
                        Client.INSTANCE.getEventProtocol().handleEvent(var21);
                        par0 = var21.getStrafe();
                        par1 = var21.getForward();
                        float var26 = var21.getFriction();
                        boolean var29 = FakeRotationUtil.isActived() && !FakeRotationUtil.isMovementBypassed();
                        float var33 = this.rotationYaw;
                        if (var29) {
                            this.rotationYaw = FakeRotationUtil.getSmoothedYaw();
                        }

                        this.moveFlying(par0, par1, var26);
                        if (var29) {
                            this.rotationYaw = var33;
                        }
                    }

                    this.moveEntity(this.motionX, this.motionY, this.motionZ);
                    this.motionX *= 0.5;
                    this.motionY *= 0.5;
                    this.motionZ *= 0.5;
                    this.motionY -= 0.02;
                    if (this.isCollidedHorizontally
                        && this.isOffsetPositionInLiquid(
                            this.motionX, this.motionY + 0.6F - this.posY + var17, this.motionZ
                        )) {
                        this.motionY = 0.3F;
                    }
                }
            } else {
                double var3 = this.posY;
                float var5 = 0.8F;
                float var6 = 0.02F;
                float var7 = EnchantmentHelper.getDepthStriderModifier(this);
                if (var7 > 3.0F) {
                    var7 = 3.0F;
                }

                if (!this.onGround) {
                    var7 *= 0.5F;
                }

                if (var7 > 0.0F) {
                    var5 += (0.54600006F - var5) * var7 / 3.0F;
                    var6 += (this.getAIMoveSpeed() * 1.0F - var6) * var7 / 3.0F;
                }

                if (!(this instanceof EntityPlayerSP)) {
                    this.moveFlying(par0, par1, var6);
                } else {
                    StrafeEvent var8 = new StrafeEvent(par0, par1, var6);
                    Client.INSTANCE.getEventProtocol().handleEvent(var8);
                    par0 = var8.getStrafe();
                    par1 = var8.getForward();
                    var6 = var8.getFriction();
                    boolean var9 = FakeRotationUtil.isActived() && !FakeRotationUtil.isMovementBypassed();
                    float var10 = this.rotationYaw;
                    if (var9) {
                        this.rotationYaw = FakeRotationUtil.getSmoothedYaw();
                    }

                    this.moveFlying(par0, par1, var6);
                    if (var9) {
                        this.rotationYaw = var10;
                    }
                }

                this.moveEntity(this.motionX, this.motionY, this.motionZ);
                this.motionX *= var5;
                this.motionY *= 0.8F;
                this.motionZ *= var5;
                this.motionY -= 0.02;
                if (this.isCollidedHorizontally
                    && this.isOffsetPositionInLiquid(this.motionX, this.motionY + 0.6F - this.posY + var3, this.motionZ)
                    )
                 {
                    this.motionY = 0.3F;
                }
            }
        }

        this.prevLimbSwingAmount = this.limbSwingAmount;
        double var20 = this.posX - this.prevPosX;
        double var24 = this.posZ - this.prevPosZ;
        float var32 = MathHelper.sqrt_double(var20 * var20 + var24 * var24) * 4.0F;
        if (var32 > 1.0F) {
            var32 = 1.0F;
        }

        this.limbSwingAmount = this.limbSwingAmount + (var32 - this.limbSwingAmount) * 0.4F;
        this.limbSwing = this.limbSwing + this.limbSwingAmount;
    }

    public float getAIMoveSpeed() {
        return this.landMovementFactor;
    }

    public void setAIMoveSpeed(float par0) {
        this.landMovementFactor = par0;
    }

    public boolean attackEntityAsMob(Entity par0) {
        this.setLastAttacker(par0);
        return false;
    }

    public boolean isPlayerSleeping() {
        return false;
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.worldObj.isRemote) {
            int var1 = this.getArrowCountInEntity();
            if (var1 > 0) {
                if (this.arrowHitTimer <= 0) {
                    this.arrowHitTimer = 20 * (30 - var1);
                }

                this.arrowHitTimer--;
                if (this.arrowHitTimer <= 0) {
                    this.setArrowCountInEntity(var1 - 1);
                }
            }

            for (int var2 = 0; var2 < 5; var2++) {
                ItemStack var3 = this.previousEquipment[var2];
                ItemStack var4 = this.getEquipmentInSlot(var2);
                if (!ItemStack.areItemStacksEqual(var4, var3)) {
                    ((WorldServer)this.worldObj)
                        .getEntityTracker()
                        .sendToAllTrackingEntity(this, new S04PacketEntityEquipment(this.getEntityId(), var2, var4));
                    if (var3 != null) {
                        this.attributeMap.removeAttributeModifiers(var3.getAttributeModifiers());
                    }

                    if (var4 != null) {
                        this.attributeMap.applyAttributeModifiers(var4.getAttributeModifiers());
                    }

                    this.previousEquipment[var2] = var4 == null ? null : var4.copy();
                }
            }

            if (this.ticksExisted % 20 == 0) {
                this.getCombatTracker().reset();
            }
        }

        this.onLivingUpdate();
        double var9 = this.posX - this.prevPosX;
        double var10 = this.posZ - this.prevPosZ;
        float var5 = (float)(var9 * var9 + var10 * var10);
        float var6 = this.renderYawOffset;
        float var7 = 0.0F;
        this.prevOnGroundSpeedFactor = this.onGroundSpeedFactor;
        float var8 = 0.0F;
        if (var5 > 0.0025000002F) {
            var8 = 1.0F;
            var7 = (float)Math.sqrt(var5) * 3.0F;
            var6 = (float)MathHelper.atan2(var10, var9) * 180.0F / (float) Math.PI - 90.0F;
        }

        if (this.swingProgress > 0.0F) {
            var6 = this.rotationYaw;
        }

        if (!this.onGround) {
            var8 = 0.0F;
        }

        this.onGroundSpeedFactor = this.onGroundSpeedFactor + (var8 - this.onGroundSpeedFactor) * 0.3F;
        this.worldObj.theProfiler.startSection("headTurn");
        var7 = this.updateDistance(var6, var7);
        this.worldObj.theProfiler.endSection();
        this.worldObj.theProfiler.startSection("rangeChecks");

        while (this.rotationYaw - this.prevRotationYaw < -180.0F) {
            this.prevRotationYaw -= 360.0F;
        }

        while (this.rotationYaw - this.prevRotationYaw >= 180.0F) {
            this.prevRotationYaw += 360.0F;
        }

        while (this.renderYawOffset - this.prevRenderYawOffset < -180.0F) {
            this.prevRenderYawOffset -= 360.0F;
        }

        while (this.renderYawOffset - this.prevRenderYawOffset >= 180.0F) {
            this.prevRenderYawOffset += 360.0F;
        }

        while (this.rotationPitch - this.prevRotationPitch < -180.0F) {
            this.prevRotationPitch -= 360.0F;
        }

        while (this.rotationPitch - this.prevRotationPitch >= 180.0F) {
            this.prevRotationPitch += 360.0F;
        }

        while (this.rotationYawHead - this.prevRotationYawHead < -180.0F) {
            this.prevRotationYawHead -= 360.0F;
        }

        while (this.rotationYawHead - this.prevRotationYawHead >= 180.0F) {
            this.prevRotationYawHead += 360.0F;
        }

        this.worldObj.theProfiler.endSection();
        this.movedDistance += var7;
    }

    protected float updateDistance(float par0, float par1) {
        float var3 = MathHelper.wrapAngleTo180_float(par0 - this.renderYawOffset);
        this.renderYawOffset += var3 * 0.3F;
        float var4 = MathHelper.wrapAngleTo180_float(this.rotationYaw - this.renderYawOffset);
        boolean var5 = var4 < -90.0F || var4 >= 90.0F;
        if (var4 < -75.0F) {
            var4 = -75.0F;
        }

        if (var4 >= 75.0F) {
            var4 = 75.0F;
        }

        this.renderYawOffset = this.rotationYaw - var4;
        if (var4 * var4 > 2500.0F) {
            this.renderYawOffset += var4 * 0.2F;
        }

        if (var5) {
            par1 *= -1.0F;
        }

        return par1;
    }

    public void onLivingUpdate() {
        if (this.jumpTicks > 0) {
            this.jumpTicks--;
        }

        if (this.newPosRotationIncrements > 0) {
            double var1 = this.posX + (this.newPosX - this.posX) / this.newPosRotationIncrements;
            double var3 = this.posY + (this.newPosY - this.posY) / this.newPosRotationIncrements;
            double var5 = this.posZ + (this.newPosZ - this.posZ) / this.newPosRotationIncrements;
            double var7 = MathHelper.wrapAngleTo180_double(this.newRotationYaw - this.rotationYaw);
            this.rotationYaw = (float)(this.rotationYaw + var7 / this.newPosRotationIncrements);
            this.rotationPitch = (float)(
                this.rotationPitch + (this.newRotationPitch - this.rotationPitch) / this.newPosRotationIncrements
            );
            this.newPosRotationIncrements--;
            this.setPosition(var1, var3, var5);
            this.setRotation(this.rotationYaw, this.rotationPitch);
        } else if (!this.isServerWorld()) {
            this.motionX *= 0.98;
            this.motionY *= 0.98;
            this.motionZ *= 0.98;
        }

        if (Math.abs(this.motionX) < 0.005) {
            this.motionX = 0.0;
        }

        if (Math.abs(this.motionY) < 0.005) {
            this.motionY = 0.0;
        }

        if (Math.abs(this.motionZ) < 0.005) {
            this.motionZ = 0.0;
        }

        this.worldObj.theProfiler.startSection("ai");
        if (this.isMovementBlocked()) {
            this.isJumping = false;
            this.moveStrafing = 0.0F;
            this.moveForward = 0.0F;
            this.randomYawVelocity = 0.0F;
        } else if (this.isServerWorld()) {
            this.worldObj.theProfiler.startSection("newAi");
            this.updateEntityActionState();
            this.worldObj.theProfiler.endSection();
        }

        this.worldObj.theProfiler.endSection();
        this.worldObj.theProfiler.startSection("jump");
        if (this.isJumping) {
            if (this.isInWater()) {
                this.updateAITick();
            } else if (this.isInLava()) {
                this.handleJumpLava();
            } else if (this.onGround && this.jumpTicks == 0) {
                this.jump();
                this.jumpTicks = 10;
            }
        } else {
            this.jumpTicks = 0;
        }

        this.worldObj.theProfiler.endSection();
        this.worldObj.theProfiler.startSection("travel");
        this.moveStrafing *= 0.98F;
        this.moveForward *= 0.98F;
        this.randomYawVelocity *= 0.9F;
        this.moveEntityWithHeading(this.moveStrafing, this.moveForward);
        this.worldObj.theProfiler.endSection();
        this.worldObj.theProfiler.startSection("push");
        if (!this.worldObj.isRemote) {
            this.collideWithNearbyEntities();
        }

        this.worldObj.theProfiler.endSection();
    }

    protected void updateEntityActionState() {
    }

    protected void collideWithNearbyEntities() {
        List var1 = this.worldObj
            .getEntitiesInAABBexcluding(
                this,
                this.getEntityBoundingBox().expand(0.2F, 0.0, 0.2F),
                Predicates.and(EntitySelectors.NOT_SPECTATING, new Predicate<Entity>() {
                    public boolean apply(Entity par0) {
                        return par0.canBePushed();
                    }
                })
            );
        if (!var1.isEmpty()) {
            for (int var2 = 0; var2 < var1.size(); var2++) {
                Entity var3 = (Entity)var1.get(var2);
                this.collideWithEntity(var3);
            }
        }
    }

    protected void collideWithEntity(Entity par0) {
        par0.applyEntityCollision(this);
    }

    @Override
    public void mountEntity(Entity par0) {
        if (this.ridingEntity != null && par0 == null) {
            if (!this.worldObj.isRemote) {
                this.dismountEntity(this.ridingEntity);
            }

            if (this.ridingEntity != null) {
                this.ridingEntity.riddenByEntity = null;
            }

            this.ridingEntity = null;
        } else {
            super.mountEntity(par0);
        }
    }

    @Override
    public void updateRidden() {
        super.updateRidden();
        this.prevOnGroundSpeedFactor = this.onGroundSpeedFactor;
        this.onGroundSpeedFactor = 0.0F;
        this.fallDistance = 0.0F;
    }

    @Override
    public void setPositionAndRotation2(
        double par0, double par1, double par2, float par3, float par4, int par5, boolean par6
    ) {
        this.newPosX = par0;
        this.newPosY = par2;
        this.newPosZ = (double)par4;
        this.newRotationYaw = par6;
        this.newRotationPitch = par4;
        this.newPosRotationIncrements = par5;
    }

    public void setJumping(boolean par0) {
        this.isJumping = par0;
    }

    public void onItemPickup(Entity par0, int par1) {
        if (!par0.isDead && !this.worldObj.isRemote) {
            EntityTracker var3 = ((WorldServer)this.worldObj).getEntityTracker();
            if (par0 instanceof EntityItem) {
                var3.sendToAllTrackingEntity(par0, new S0DPacketCollectItem(par0.getEntityId(), this.getEntityId()));
            }

            if (par0 instanceof EntityArrow) {
                var3.sendToAllTrackingEntity(par0, new S0DPacketCollectItem(par0.getEntityId(), this.getEntityId()));
            }

            if (par0 instanceof EntityXPOrb) {
                var3.sendToAllTrackingEntity(par0, new S0DPacketCollectItem(par0.getEntityId(), this.getEntityId()));
            }
        }
    }

    public boolean canEntityBeSeen(Entity par0) {
        return this.worldObj
                .rayTraceBlocks(
                    new Vec3(this.posX, this.posY + this.getEyeHeight(), this.posZ),
                    new Vec3(par0.posX, par0.posY + par0.getEyeHeight(), par0.posZ)
                )
            == null;
    }

    @Override
    public Vec3 getLookVec() {
        return this.getLook(1.0F);
    }

    @Override
    public Vec3 getLook(float par0) {
        if (par0 == 1.0F) {
            return this.getVectorForRotation(this.rotationPitch, this.rotationYawHead);
        }

        float var2 = this.prevRotationPitch + (this.rotationPitch - this.prevRotationPitch) * par0;
        float var3 = this.prevRotationYawHead + (this.rotationYawHead - this.prevRotationYawHead) * par0;
        return this.getVectorForRotation(var2, var3);
    }

    public float getSwingProgress(float par0) {
        float var2 = this.swingProgress - this.prevSwingProgress;
        if (var2 < 0.0F) {
            var2++;
        }

        return this.prevSwingProgress + var2 * par0;
    }

    public boolean isServerWorld() {
        return !this.worldObj.isRemote;
    }

    @Override
    public boolean canBeCollidedWith() {
        return !this.isDead;
    }

    @Override
    public boolean canBePushed() {
        return !this.isDead;
    }

    @Override
    protected void setBeenAttacked() {
        this.velocityChanged = this.rand.nextDouble()
            >= this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).getAttributeValue();
    }

    @Override
    public float getRotationYawHead() {
        return this.rotationYawHead;
    }

    @Override
    public void setRotationYawHead(float par0) {
        this.rotationYawHead = par0;
    }

    @Override
    public void setRenderYawOffset(float par0) {
        this.renderYawOffset = par0;
    }

    public float getAbsorptionAmount() {
        return this.absorptionAmount;
    }

    public void setAbsorptionAmount(float par0) {
        if (par0 < 0.0F) {
            par0 = 0.0F;
        }

        this.absorptionAmount = par0;
    }

    public Team getTeam() {
        return this.worldObj.getScoreboard().getPlayersTeam(this.getUniqueID().toString());
    }

    public boolean isOnSameTeam(EntityLivingBase par0) {
        return this.isOnTeam(par0.getTeam());
    }

    public boolean isOnTeam(Team par0) {
        return this.getTeam() != null ? this.getTeam().isSameTeam(par0) : false;
    }

    public void sendEnterCombat() {
    }

    public void sendEndCombat() {
    }

    protected void markPotionsDirty() {
        this.potionsNeedUpdate = true;
    }
}
