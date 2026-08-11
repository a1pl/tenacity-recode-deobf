package net.minecraft.entity.item;

import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.stats.AchievementList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EntityItem extends Entity {
    private static final Logger logger = LogManager.getLogger();
    private int age;
    private int delayBeforeCanPickup;
    private int health = 5;
    private String thrower;
    private String owner;
    public float hoverStart = (float)(Math.random() * Math.PI * 2.0);

    public EntityItem(World par0, double par1, double par2, double par3) {
        super(par0);
        this.setSize(0.25F, 0.25F);
        this.setPosition(par1, par3, par3);
        this.rotationYaw = (float)(Math.random() * 360.0);
        this.motionX = (float)(Math.random() * 0.2F - 0.1F);
        this.motionY = 0.2F;
        this.motionZ = (float)(Math.random() * 0.2F - 0.1F);
    }

    public EntityItem(World par0, double par1, double par2, double par3, ItemStack par4) {
        this(par0, par1, par3, par3);
        this.setEntityItemStack(par4);
    }

    @Override
    protected boolean canTriggerWalking() {
        return false;
    }

    public EntityItem(World par0) {
        super(par0);
        this.setSize(0.25F, 0.25F);
        this.setEntityItemStack(new ItemStack(Blocks.air, 0));
    }

    @Override
    protected void entityInit() {
        this.getDataWatcher().addObjectByDataType(10, 5);
    }

    @Override
    public void onUpdate() {
        if (this.getEntityItem() == null) {
            this.setDead();
        } else {
            super.onUpdate();
            if (this.delayBeforeCanPickup > 0 && this.delayBeforeCanPickup != 32767) {
                this.delayBeforeCanPickup--;
            }

            this.prevPosX = this.posX;
            this.prevPosY = this.posY;
            this.prevPosZ = this.posZ;
            this.motionY -= 0.04F;
            this.noClip = this.pushOutOfBlocks(
                this.posX, (this.getEntityBoundingBox().minY + this.getEntityBoundingBox().maxY) / 2.0, this.posZ
            );
            this.moveEntity(this.motionX, this.motionY, this.motionZ);
            boolean var1 = (int)this.prevPosX != (int)this.posX
                || (int)this.prevPosY != (int)this.posY
                || (int)this.prevPosZ != (int)this.posZ;
            if (var1 || this.ticksExisted % 25 == 0) {
                if (this.worldObj.getBlockState(new BlockPos(this)).getBlock().getMaterial() == Material.lava) {
                    this.motionY = 0.2F;
                    this.motionX = (this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F;
                    this.motionZ = (this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F;
                    this.playSound("random.fizz", 0.4F, 2.0F + this.rand.nextFloat() * 0.4F);
                }

                if (!this.worldObj.isRemote) {
                    this.searchForOtherItemsNearby();
                }
            }

            float var2 = 0.98F;
            if (this.onGround) {
                var2 = this.worldObj
                        .getBlockState(
                            new BlockPos(
                                MathHelper.floor_double(this.posX),
                                MathHelper.floor_double(this.getEntityBoundingBox().minY) - 1,
                                MathHelper.floor_double(this.posZ)
                            )
                        )
                        .getBlock()
                        .slipperiness
                    * 0.98F;
            }

            this.motionX *= var2;
            this.motionY *= 0.98F;
            this.motionZ *= var2;
            if (this.onGround) {
                this.motionY *= -0.5;
            }

            if (this.age != -32768) {
                this.age++;
            }

            this.handleWaterMovement();
            if (!this.worldObj.isRemote && this.age >= 6000) {
                this.setDead();
            }
        }
    }

    private void searchForOtherItemsNearby() {
        for (EntityItem var2 : this.worldObj
            .getEntitiesWithinAABB(EntityItem.class, this.getEntityBoundingBox().expand(0.5, 0.0, 0.5))) {
            this.combineItems(var2);
        }
    }

    private boolean combineItems(EntityItem par0) {
        if (par0 == this) {
            return false;
        }

        if (par0.isEntityAlive() && this.isEntityAlive()) {
            ItemStack var2 = this.getEntityItem();
            ItemStack var3 = par0.getEntityItem();
            if (this.delayBeforeCanPickup == 32767 || par0.delayBeforeCanPickup == 32767) {
                return false;
            }

            if (this.age != -32768 && par0.age != -32768) {
                if (var3.getItem() != var2.getItem()) {
                    return false;
                }

                if (var3.hasTagCompound() ^ var2.hasTagCompound()) {
                    return false;
                }

                if (var3.hasTagCompound() && !var3.getTagCompound().equals(var2.getTagCompound())) {
                    return false;
                }

                if (var3.getItem() == null) {
                    return false;
                }

                if (var3.getItem().getHasSubtypes() && var3.getMetadata() != var2.getMetadata()) {
                    return false;
                }

                if (var3.stackSize < var2.stackSize) {
                    return par0.combineItems(this);
                }

                if (var3.stackSize + var2.stackSize > var3.getMaxStackSize()) {
                    return false;
                }

                var3.stackSize = var3.stackSize + var2.stackSize;
                par0.delayBeforeCanPickup = Math.max(par0.delayBeforeCanPickup, this.delayBeforeCanPickup);
                par0.age = Math.min(par0.age, this.age);
                par0.setEntityItemStack(var3);
                this.setDead();
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    public void setAgeToCreativeDespawnTime() {
        this.age = 4800;
    }

    @Override
    public boolean handleWaterMovement() {
        if (this.worldObj.handleMaterialAcceleration(this.getEntityBoundingBox(), Material.water, this)) {
            if (!this.inWater && !this.firstUpdate) {
                this.resetHeight();
            }

            this.inWater = true;
        } else {
            this.inWater = false;
        }

        return this.inWater;
    }

    @Override
    protected void dealFireDamage(int par0) {
        this.attackEntityFrom(DamageSource.inFire, par0);
    }

    @Override
    public boolean attackEntityFrom(DamageSource par0, float par1) {
        if (this.isEntityInvulnerable(par0)) {
            return false;
        }

        if (this.getEntityItem() != null && this.getEntityItem().getItem() == Items.nether_star && par0.isExplosion()) {
            return false;
        }

        this.setBeenAttacked();
        this.health = (int)(this.health - par1);
        if (this.health <= 0) {
            this.setDead();
        }

        return false;
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        par0.setShort("Health", (byte)this.health);
        par0.setShort("Age", (short)this.age);
        par0.setShort("PickupDelay", (short)this.delayBeforeCanPickup);
        if (this.getThrower() != null) {
            par0.setString("Thrower", this.thrower);
        }

        if (this.getOwner() != null) {
            par0.setString("Owner", this.owner);
        }

        if (this.getEntityItem() != null) {
            par0.setTag("Item", this.getEntityItem().writeToNBT(new NBTTagCompound()));
        }
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        this.health = par0.getShort("Health") & 255;
        this.age = par0.getShort("Age");
        if (par0.hasKey("PickupDelay")) {
            this.delayBeforeCanPickup = par0.getShort("PickupDelay");
        }

        if (par0.hasKey("Owner")) {
            this.owner = par0.getString("Owner");
        }

        if (par0.hasKey("Thrower")) {
            this.thrower = par0.getString("Thrower");
        }

        NBTTagCompound var2 = par0.getCompoundTag("Item");
        this.setEntityItemStack(ItemStack.loadItemStackFromNBT(var2));
        if (this.getEntityItem() == null) {
            this.setDead();
        }
    }

    @Override
    public void onCollideWithPlayer(EntityPlayer par0) {
        if (!this.worldObj.isRemote) {
            ItemStack var2 = this.getEntityItem();
            int var3 = var2.stackSize;
            if (this.delayBeforeCanPickup == 0
                && (this.owner == null || 6000 - this.age <= 200 || this.owner.equals(par0.getName()))
                && par0.inventory.addItemStackToInventory(var2)) {
                if (var2.getItem() == Item.getItemFromBlock(Blocks.log)) {
                    par0.triggerAchievement(AchievementList.mineWood);
                }

                if (var2.getItem() == Item.getItemFromBlock(Blocks.log2)) {
                    par0.triggerAchievement(AchievementList.mineWood);
                }

                if (var2.getItem() == Items.leather) {
                    par0.triggerAchievement(AchievementList.killCow);
                }

                if (var2.getItem() == Items.diamond) {
                    par0.triggerAchievement(AchievementList.diamonds);
                }

                if (var2.getItem() == Items.blaze_rod) {
                    par0.triggerAchievement(AchievementList.blazeRod);
                }

                if (var2.getItem() == Items.diamond && this.getThrower() != null) {
                    EntityPlayer var4 = this.worldObj.getPlayerEntityByName(this.getThrower());
                    if (var4 != null && var4 != par0) {
                        var4.triggerAchievement(AchievementList.diamondsToYou);
                    }
                }

                if (!this.isSilent()) {
                    this.worldObj
                        .playSoundAtEntity(
                            par0,
                            "random.pop",
                            0.2F,
                            ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.7F + 1.0F) * 2.0F
                        );
                }

                par0.onItemPickup(this, var3);
                if (var2.stackSize <= 0) {
                    this.setDead();
                }
            }
        }
    }

    @Override
    public String getName() {
        return this.hasCustomName()
            ? this.getCustomNameTag()
            : StatCollector.translateToLocal("item." + this.getEntityItem().getUnlocalizedName());
    }

    @Override
    public boolean canAttackWithItem() {
        return false;
    }

    @Override
    public void travelToDimension(int par0) {
        super.travelToDimension(par0);
        if (!this.worldObj.isRemote) {
            this.searchForOtherItemsNearby();
        }
    }

    public ItemStack getEntityItem() {
        ItemStack var1 = this.getDataWatcher().getWatchableObjectItemStack(10);
        if (var1 == null) {
            if (this.worldObj != null) {
                logger.error("Item entity " + this.getEntityId() + " has no item?!");
            }

            return new ItemStack(Blocks.stone);
        } else {
            return var1;
        }
    }

    public void setEntityItemStack(ItemStack par0) {
        this.getDataWatcher().updateObject(10, par0);
        this.getDataWatcher().setObjectWatched(10);
    }

    public String getOwner() {
        return this.owner;
    }

    public void setOwner(String par0) {
        this.owner = par0;
    }

    public String getThrower() {
        return this.thrower;
    }

    public void setThrower(String par0) {
        this.thrower = par0;
    }

    public int getAge() {
        return this.age;
    }

    public void setDefaultPickupDelay() {
        this.delayBeforeCanPickup = 10;
    }

    public void setNoPickupDelay() {
        this.delayBeforeCanPickup = 0;
    }

    public void setInfinitePickupDelay() {
        this.delayBeforeCanPickup = 32767;
    }

    public void setPickupDelay(int par0) {
        this.delayBeforeCanPickup = par0;
    }

    public boolean cannotPickup() {
        return this.delayBeforeCanPickup > 0;
    }

    public void setNoDespawn() {
        this.age = -6000;
    }

    public void func_174870_v() {
        this.setInfinitePickupDelay();
        this.age = 5999;
    }
}
