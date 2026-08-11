package net.minecraft.entity.monster;

import java.util.List;
import java.util.UUID;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIArrowAttack;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityWitch extends EntityMob implements IRangedAttackMob {
    private static final UUID MODIFIER_UUID = UUID.fromString("5CD17E52-A79A-43D3-A529-90FDE04B181E");
    private static final AttributeModifier MODIFIER = new AttributeModifier(
            MODIFIER_UUID, "Drinking speed penalty", -0.25, 0
        )
        .setSaved(false);
    private static final Item[] witchDrops = new Item[]{
        Items.glowstone_dust,
        Items.sugar,
        Items.redstone,
        Items.spider_eye,
        Items.glass_bottle,
        Items.gunpowder,
        Items.stick,
        Items.stick
    };
    private int witchAttackTimer;

    public EntityWitch(World par0) {
        super(par0);
        this.setSize(0.6F, 1.95F);
        this.tasks.addTask(1, new EntityAISwimming(this));
        this.tasks.addTask(2, new EntityAIArrowAttack(this, 1.0, 60, 10.0F));
        this.tasks.addTask(2, new EntityAIWander(this, 1.0));
        this.tasks.addTask(3, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
        this.tasks.addTask(3, new EntityAILookIdle(this));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, false));
        this.targetTasks.addTask(2, new EntityAINearestAttackableTarget<>(this, EntityPlayer.class, true));
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.getDataWatcher().addObject(21, (byte)0);
    }

    @Override
    protected String getLivingSound() {
        return null;
    }

    @Override
    protected String getHurtSound() {
        return null;
    }

    @Override
    protected String getDeathSound() {
        return null;
    }

    public void setAggressive(boolean par0) {
        this.getDataWatcher().updateObject(21, (byte)(par0 ? 1 : 0));
    }

    public boolean getAggressive() {
        return this.getDataWatcher().getWatchableObjectByte(21) == 1;
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(26.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.25);
    }

    @Override
    public void onLivingUpdate() {
        if (!this.worldObj.isRemote) {
            if (this.getAggressive()) {
                if (this.witchAttackTimer-- <= 0) {
                    this.setAggressive(false);
                    ItemStack var5 = this.getHeldItem();
                    this.setCurrentItemOrArmor(0, (ItemStack)null);
                    if (var5 != null && var5.getItem() == Items.potionitem) {
                        List var6 = Items.potionitem.getEffects(var5);
                        if (var6 != null) {
                            for (PotionEffect var4 : var6) {
                                this.addPotionEffect(new PotionEffect(var4));
                            }
                        }
                    }

                    this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).removeModifier(MODIFIER);
                }
            } else {
                short var1 = -1;
                if (this.rand.nextFloat() < 0.15F
                    && this.isInsideOfMaterial(Material.water)
                    && !this.isPotionActive(Potion.waterBreathing)) {
                    var1 = 8237;
                } else if (this.rand.nextFloat() < 0.15F
                    && this.isBurning()
                    && !this.isPotionActive(Potion.fireResistance)) {
                    var1 = 16307;
                } else if (this.rand.nextFloat() < 0.05F && this.getHealth() < this.getMaxHealth()) {
                    var1 = 16341;
                } else if (this.rand.nextFloat() < 0.25F
                    && this.getAttackTarget() != null
                    && !this.isPotionActive(Potion.moveSpeed)
                    && this.getAttackTarget().getDistanceSqToEntity(this) > 121.0) {
                    var1 = 16274;
                } else if (this.rand.nextFloat() < 0.25F
                    && this.getAttackTarget() != null
                    && !this.isPotionActive(Potion.moveSpeed)
                    && this.getAttackTarget().getDistanceSqToEntity(this) > 121.0) {
                    var1 = 16274;
                }

                if (var1 > -1) {
                    this.setCurrentItemOrArmor(0, new ItemStack(Items.potionitem, 1, var1));
                    this.witchAttackTimer = this.getHeldItem().getMaxItemUseDuration();
                    this.setAggressive(true);
                    IAttributeInstance var2 = this.getEntityAttribute(SharedMonsterAttributes.movementSpeed);
                    var2.removeModifier(MODIFIER);
                    var2.applyModifier(MODIFIER);
                }
            }

            if (this.rand.nextFloat() < 7.5E-4F) {
                this.worldObj.setEntityState(this, (byte)15);
            }
        }

        super.onLivingUpdate();
    }

    @Override
    public void handleStatusUpdate(byte par0) {
        if (par0 == 15) {
            for (int var2 = 0; var2 < this.rand.nextInt(35) + 10; var2++) {
                this.worldObj
                    .spawnParticle(
                        EnumParticleTypes.SPELL_WITCH,
                        this.posX + this.rand.nextGaussian() * 0.13F,
                        this.getEntityBoundingBox().maxY + 0.5 + this.rand.nextGaussian() * 0.13F,
                        this.posZ + this.rand.nextGaussian() * 0.13F,
                        0.0,
                        0.0,
                        0.0
                    );
            }
        } else {
            super.handleStatusUpdate(par0);
        }
    }

    @Override
    protected float applyPotionDamageCalculations(DamageSource par0, float par1) {
        par1 = super.applyPotionDamageCalculations(par0, par1);
        if (par0.getEntity() == this) {
            par1 = 0.0F;
        }

        if (par0.isMagicDamage()) {
            par1 = (float)(par1 * 0.15);
        }

        return par1;
    }

    @Override
    protected void dropFewItems(boolean par0, int par1) {
        int var3 = this.rand.nextInt(3) + 1;

        for (int var4 = 0; var4 < var3; var4++) {
            int var5 = this.rand.nextInt(3);
            Item var6 = witchDrops[this.rand.nextInt(witchDrops.length)];
            if (par1 > 0) {
                var5 += this.rand.nextInt(par1 + 1);
            }

            for (int var7 = 0; var7 < var5; var7++) {
                this.dropItem(var6, 1);
            }
        }
    }

    @Override
    public void attackEntityWithRangedAttack(EntityLivingBase par0, float par1) {
        if (!this.getAggressive()) {
            EntityPotion var3 = new EntityPotion(this.worldObj, this, 32732);
            double var4 = par0.posY + par0.getEyeHeight() - 1.1F;
            var3.rotationPitch -= -20.0F;
            double var6 = par0.posX + par0.motionX - this.posX;
            double var8 = var4 - this.posY;
            double var10 = par0.posZ + par0.motionZ - this.posZ;
            float var12 = MathHelper.sqrt_double(var6 * var6 + var10 * var10);
            if (var12 >= 8.0F && !par0.isPotionActive(Potion.moveSlowdown)) {
                var3.setPotionDamage(32698);
            } else if (par0.getHealth() >= 8.0F && !par0.isPotionActive(Potion.poison)) {
                var3.setPotionDamage(32660);
            } else if (var12 <= 3.0F && !par0.isPotionActive(Potion.weakness) && this.rand.nextFloat() < 0.25F) {
                var3.setPotionDamage(32696);
            }

            var3.setThrowableHeading(var6, var8 + var12 * 0.2F, var10, 0.75F, 8.0F);
            this.worldObj.spawnEntityInWorld(var3);
        }
    }

    @Override
    public float getEyeHeight() {
        return 1.62F;
    }
}
