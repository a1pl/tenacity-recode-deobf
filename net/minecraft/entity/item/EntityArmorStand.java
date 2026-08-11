package net.minecraft.entity.item;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.Rotations;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

public class EntityArmorStand extends EntityLivingBase {
    private static final Rotations DEFAULT_HEAD_ROTATION = new Rotations(0.0F, 0.0F, 0.0F);
    private static final Rotations DEFAULT_BODY_ROTATION = new Rotations(0.0F, 0.0F, 0.0F);
    private static final Rotations DEFAULT_LEFTARM_ROTATION = new Rotations(-10.0F, 0.0F, -10.0F);
    private static final Rotations DEFAULT_RIGHTARM_ROTATION = new Rotations(-15.0F, 0.0F, 10.0F);
    private static final Rotations DEFAULT_LEFTLEG_ROTATION = new Rotations(-1.0F, 0.0F, -1.0F);
    private static final Rotations DEFAULT_RIGHTLEG_ROTATION = new Rotations(1.0F, 0.0F, 1.0F);
    private final ItemStack[] contents = new ItemStack[5];
    private boolean canInteract;
    private long punchCooldown;
    private int disabledSlots;
    private boolean field_181028_bj;
    private Rotations headRotation = DEFAULT_HEAD_ROTATION;
    private Rotations bodyRotation = DEFAULT_BODY_ROTATION;
    private Rotations leftArmRotation = DEFAULT_LEFTARM_ROTATION;
    private Rotations rightArmRotation = DEFAULT_RIGHTARM_ROTATION;
    private Rotations leftLegRotation = DEFAULT_LEFTLEG_ROTATION;
    private Rotations rightLegRotation = DEFAULT_RIGHTLEG_ROTATION;

    public EntityArmorStand(World par0) {
        super(par0);
        this.setSilent(true);
        this.noClip = this.hasNoGravity();
        this.setSize(0.5F, 1.975F);
    }

    public EntityArmorStand(World par0, double par1, double par2, double par3) {
        this(par0);
        this.setPosition(par1, par3, par3);
    }

    @Override
    public boolean isServerWorld() {
        return super.isServerWorld() && !this.hasNoGravity();
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(10, (byte)0);
        this.dataWatcher.addObject(11, DEFAULT_HEAD_ROTATION);
        this.dataWatcher.addObject(12, DEFAULT_BODY_ROTATION);
        this.dataWatcher.addObject(13, DEFAULT_LEFTARM_ROTATION);
        this.dataWatcher.addObject(14, DEFAULT_RIGHTARM_ROTATION);
        this.dataWatcher.addObject(15, DEFAULT_LEFTLEG_ROTATION);
        this.dataWatcher.addObject(16, DEFAULT_RIGHTLEG_ROTATION);
    }

    @Override
    public ItemStack getHeldItem() {
        return this.contents[0];
    }

    @Override
    public ItemStack getEquipmentInSlot(int par0) {
        return this.contents[par0];
    }

    @Override
    public ItemStack getCurrentArmor(int par0) {
        return this.contents[par0 + 1];
    }

    @Override
    public void setCurrentItemOrArmor(int par0, ItemStack par1) {
        this.contents[par0] = par1;
    }

    @Override
    public ItemStack[] getInventory() {
        return this.contents;
    }

    @Override
    public boolean replaceItemInInventory(int par0, ItemStack par1) {
        int var3;
        if (par0 == 99) {
            var3 = 0;
        } else {
            var3 = par0 - 100 + 1;
            if (var3 < 0 || var3 >= this.contents.length) {
                return false;
            }
        }

        if (par1 == null
            || EntityLiving.getArmorPosition(par1) == var3
            || var3 == 4 && par1.getItem() instanceof ItemBlock) {
            this.setCurrentItemOrArmor(var3, par1);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        super.writeEntityToNBT(par0);
        NBTTagList var2 = new NBTTagList();

        for (int var3 = 0; var3 < this.contents.length; var3++) {
            NBTTagCompound var4 = new NBTTagCompound();
            if (this.contents[var3] != null) {
                this.contents[var3].writeToNBT(var4);
            }

            var2.appendTag(var4);
        }

        par0.setTag("Equipment", var2);
        if (this.getAlwaysRenderNameTag() && (this.getCustomNameTag() == null || this.getCustomNameTag().length() == 0)
            )
         {
            par0.setBoolean("CustomNameVisible", this.getAlwaysRenderNameTag());
        }

        par0.setBoolean("Invisible", this.isInvisible());
        par0.setBoolean("Small", this.isSmall());
        par0.setBoolean("ShowArms", this.getShowArms());
        par0.setInteger("DisabledSlots", this.disabledSlots);
        par0.setBoolean("NoGravity", this.hasNoGravity());
        par0.setBoolean("NoBasePlate", this.hasNoBasePlate());
        if (this.hasMarker()) {
            par0.setBoolean("Marker", this.hasMarker());
        }

        par0.setTag("Pose", this.readPoseFromNBT());
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        super.readEntityFromNBT(par0);
        if (par0.hasKey("Equipment", 9)) {
            NBTTagList var2 = par0.getTagList("Equipment", 10);

            for (int var3 = 0; var3 < this.contents.length; var3++) {
                this.contents[var3] = ItemStack.loadItemStackFromNBT(var2.getCompoundTagAt(var3));
            }
        }

        this.setInvisible(par0.getBoolean("Invisible"));
        this.setSmall(par0.getBoolean("Small"));
        this.setShowArms(par0.getBoolean("ShowArms"));
        this.disabledSlots = par0.getInteger("DisabledSlots");
        this.setNoGravity(par0.getBoolean("NoGravity"));
        this.setNoBasePlate(par0.getBoolean("NoBasePlate"));
        this.setMarker(par0.getBoolean("Marker"));
        this.field_181028_bj = !this.hasMarker();
        this.noClip = this.hasNoGravity();
        NBTTagCompound var4 = par0.getCompoundTag("Pose");
        this.writePoseToNBT(var4);
    }

    private void writePoseToNBT(NBTTagCompound par0) {
        NBTTagList var2 = par0.getTagList("Head", 5);
        if (var2.tagCount() > 0) {
            this.setHeadRotation(new Rotations(var2));
        } else {
            this.setHeadRotation(DEFAULT_HEAD_ROTATION);
        }

        NBTTagList var3 = par0.getTagList("Body", 5);
        if (var3.tagCount() > 0) {
            this.setBodyRotation(new Rotations(var3));
        } else {
            this.setBodyRotation(DEFAULT_BODY_ROTATION);
        }

        NBTTagList var4 = par0.getTagList("LeftArm", 5);
        if (var4.tagCount() > 0) {
            this.setLeftArmRotation(new Rotations(var4));
        } else {
            this.setLeftArmRotation(DEFAULT_LEFTARM_ROTATION);
        }

        NBTTagList var5 = par0.getTagList("RightArm", 5);
        if (var5.tagCount() > 0) {
            this.setRightArmRotation(new Rotations(var5));
        } else {
            this.setRightArmRotation(DEFAULT_RIGHTARM_ROTATION);
        }

        NBTTagList var6 = par0.getTagList("LeftLeg", 5);
        if (var6.tagCount() > 0) {
            this.setLeftLegRotation(new Rotations(var6));
        } else {
            this.setLeftLegRotation(DEFAULT_LEFTLEG_ROTATION);
        }

        NBTTagList var7 = par0.getTagList("RightLeg", 5);
        if (var7.tagCount() > 0) {
            this.setRightLegRotation(new Rotations(var7));
        } else {
            this.setRightLegRotation(DEFAULT_RIGHTLEG_ROTATION);
        }
    }

    private NBTTagCompound readPoseFromNBT() {
        NBTTagCompound var1 = new NBTTagCompound();
        if (!DEFAULT_HEAD_ROTATION.equals(this.headRotation)) {
            var1.setTag("Head", this.headRotation.writeToNBT());
        }

        if (!DEFAULT_BODY_ROTATION.equals(this.bodyRotation)) {
            var1.setTag("Body", this.bodyRotation.writeToNBT());
        }

        if (!DEFAULT_LEFTARM_ROTATION.equals(this.leftArmRotation)) {
            var1.setTag("LeftArm", this.leftArmRotation.writeToNBT());
        }

        if (!DEFAULT_RIGHTARM_ROTATION.equals(this.rightArmRotation)) {
            var1.setTag("RightArm", this.rightArmRotation.writeToNBT());
        }

        if (!DEFAULT_LEFTLEG_ROTATION.equals(this.leftLegRotation)) {
            var1.setTag("LeftLeg", this.leftLegRotation.writeToNBT());
        }

        if (!DEFAULT_RIGHTLEG_ROTATION.equals(this.rightLegRotation)) {
            var1.setTag("RightLeg", this.rightLegRotation.writeToNBT());
        }

        return var1;
    }

    @Override
    public boolean canBePushed() {
        return false;
    }

    @Override
    protected void collideWithEntity(Entity par0) {
    }

    @Override
    protected void collideWithNearbyEntities() {
        List var1 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.getEntityBoundingBox());
        if (var1 != null && !var1.isEmpty()) {
            for (int var2 = 0; var2 < var1.size(); var2++) {
                Entity var3 = (Entity)var1.get(var2);
                if (var3 instanceof EntityMinecart
                    && ((EntityMinecart)var3).getMinecartType() == EntityMinecart.EnumMinecartType.RIDEABLE
                    && this.getDistanceSqToEntity(var3) <= 0.2) {
                    var3.applyEntityCollision(this);
                }
            }
        }
    }

    @Override
    public boolean interactAt(EntityPlayer par0, Vec3 par1) {
        if (this.hasMarker()) {
            return false;
        }

        if (!this.worldObj.isRemote && !par0.isSpectator()) {
            byte var3 = 0;
            ItemStack var4 = par0.getCurrentEquippedItem();
            boolean var5 = var4 != null;
            if (var5 && var4.getItem() instanceof ItemArmor) {
                ItemArmor var6 = (ItemArmor)var4.getItem();
                if (var6.armorType == 3) {
                    var3 = 1;
                } else if (var6.armorType == 2) {
                    var3 = 2;
                } else if (var6.armorType == 1) {
                    var3 = 3;
                } else if (var6.armorType == 0) {
                    var3 = 4;
                }
            }

            if (var5 && (var4.getItem() == Items.skull || var4.getItem() == Item.getItemFromBlock(Blocks.pumpkin))) {
                var3 = 4;
            }

            double var19 = 0.1;
            double var8 = 0.9;
            double var10 = 0.4;
            double var12 = 1.6;
            byte var14 = 0;
            boolean var15 = this.isSmall();
            double var16 = var15 ? par1.yCoord * 2.0 : par1.yCoord;
            if (var16 >= 0.1 && var16 < 0.1 + (var15 ? 0.8 : 0.45) && this.contents[1] != null) {
                var14 = 1;
            } else if (var16 >= 0.9 + (var15 ? 0.3 : 0.0)
                && var16 < 0.9 + (var15 ? 1.0 : 0.7)
                && this.contents[3] != null) {
                var14 = 3;
            } else if (var16 >= 0.4 && var16 < 0.4 + (var15 ? 1.0 : 0.8) && this.contents[2] != null) {
                var14 = 2;
            } else if (var16 >= 1.6 && this.contents[4] != null) {
                var14 = 4;
            }

            boolean var18 = this.contents[var14] != null;
            if ((this.disabledSlots & 1 << var14) != 0 || (this.disabledSlots & 1 << var3) != 0) {
                var14 = var3;
                if ((this.disabledSlots & 1 << var3) != 0) {
                    if ((this.disabledSlots & 1) != 0) {
                        return true;
                    }

                    var14 = 0;
                }
            }

            if (var5 && var3 == 0 && !this.getShowArms()) {
                return true;
            }

            if (var5) {
                this.func_175422_a(par0, var3);
            } else if (var18) {
                this.func_175422_a(par0, var14);
            }

            return true;
        } else {
            return true;
        }
    }

    private void func_175422_a(EntityPlayer par0, int par1) {
        ItemStack var3 = this.contents[par1];
        if ((var3 == null || (this.disabledSlots & 1 << par1 + 8) == 0)
            && (var3 != null || (this.disabledSlots & 1 << par1 + 16) == 0)) {
            int var4 = par0.inventory.currentItem;
            ItemStack var5 = par0.inventory.getStackInSlot(var4);
            if (par0.capabilities.isCreativeMode
                && (var3 == null || var3.getItem() == Item.getItemFromBlock(Blocks.air))
                && var5 != null) {
                ItemStack var7 = var5.copy();
                var7.stackSize = 1;
                this.setCurrentItemOrArmor(par1, var7);
            } else if (var5 == null || var5.stackSize <= 1) {
                this.setCurrentItemOrArmor(par1, var5);
                par0.inventory.setInventorySlotContents(var4, var3);
            } else if (var3 == null) {
                ItemStack var6 = var5.copy();
                var6.stackSize = 1;
                this.setCurrentItemOrArmor(par1, var6);
                var5.stackSize--;
            }
        }
    }

    @Override
    public boolean attackEntityFrom(DamageSource par0, float par1) {
        if (this.worldObj.isRemote) {
            return false;
        }

        if (DamageSource.outOfWorld.equals(par0)) {
            this.setDead();
            return false;
        }

        if (this.isEntityInvulnerable(par0) || this.canInteract || this.hasMarker()) {
            return false;
        }

        if (par0.isExplosion()) {
            this.dropContents();
            this.setDead();
            return false;
        }

        if (DamageSource.inFire.equals(par0)) {
            if (!this.isBurning()) {
                this.setFire(5);
            } else {
                this.damageArmorStand(0.15F);
            }

            return false;
        } else {
            if (DamageSource.onFire.equals(par0) && this.getHealth() > 0.5F) {
                this.damageArmorStand(4.0F);
                return false;
            }

            boolean var3 = "arrow".equals(par0.getDamageType());
            boolean var4 = "player".equals(par0.getDamageType());
            if (!var4 && !var3) {
                return false;
            }

            if (par0.getSourceOfDamage() instanceof EntityArrow) {
                par0.getSourceOfDamage().setDead();
            }

            if (par0.getEntity() instanceof EntityPlayer && !((EntityPlayer)par0.getEntity()).capabilities.allowEdit) {
                return false;
            }

            if (par0.isCreativePlayer()) {
                this.playParticles();
                this.setDead();
                return false;
            }

            long var5 = this.worldObj.getTotalWorldTime();
            if (var5 - this.punchCooldown > 5L && !var3) {
                this.punchCooldown = var5;
            } else {
                this.dropBlock();
                this.playParticles();
                this.setDead();
            }

            return false;
        }
    }

    @Override
    public boolean isInRangeToRenderDist(double par0) {
        double var3 = this.getEntityBoundingBox().getAverageEdgeLength() * 4.0;
        if (Double.isNaN(var3) || var3 == 0.0) {
            var3 = 4.0;
        }

        var3 *= 64.0;
        return par0 < var3 * var3;
    }

    private void playParticles() {
        if (this.worldObj instanceof WorldServer) {
            ((WorldServer)this.worldObj)
                .spawnParticle(
                    EnumParticleTypes.BLOCK_DUST,
                    this.posX,
                    this.posY + this.height / 1.5,
                    this.posZ,
                    10,
                    this.width / 4.0F,
                    this.height / 4.0F,
                    this.width / 4.0F,
                    0.05,
                    Block.getStateId(Blocks.planks.getDefaultState())
                );
        }
    }

    private void damageArmorStand(float par0) {
        float var2 = this.getHealth();
        var2 -= par0;
        if (var2 <= 0.5F) {
            this.dropContents();
            this.setDead();
        } else {
            this.setHealth(var2);
        }
    }

    private void dropBlock() {
        Block.spawnAsEntity(this.worldObj, new BlockPos(this), new ItemStack(Items.armor_stand));
        this.dropContents();
    }

    private void dropContents() {
        for (int var1 = 0; var1 < this.contents.length; var1++) {
            if (this.contents[var1] != null && this.contents[var1].stackSize > 0) {
                if (this.contents[var1] != null) {
                    Block.spawnAsEntity(this.worldObj, new BlockPos(this).up(), this.contents[var1]);
                }

                this.contents[var1] = null;
            }
        }
    }

    @Override
    protected float updateDistance(float par0, float par1) {
        this.prevRenderYawOffset = this.prevRotationYaw;
        this.renderYawOffset = this.rotationYaw;
        return 0.0F;
    }

    @Override
    public float getEyeHeight() {
        return this.isChild() ? this.height * 0.5F : this.height * 0.9F;
    }

    @Override
    public void moveEntityWithHeading(float par0, float par1) {
        if (!this.hasNoGravity()) {
            super.moveEntityWithHeading(par0, par1);
        }
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        Rotations var1 = this.dataWatcher.getWatchableObjectRotations(11);
        if (!this.headRotation.equals(var1)) {
            this.setHeadRotation(var1);
        }

        Rotations var2 = this.dataWatcher.getWatchableObjectRotations(12);
        if (!this.bodyRotation.equals(var2)) {
            this.setBodyRotation(var2);
        }

        Rotations var3 = this.dataWatcher.getWatchableObjectRotations(13);
        if (!this.leftArmRotation.equals(var3)) {
            this.setLeftArmRotation(var3);
        }

        Rotations var4 = this.dataWatcher.getWatchableObjectRotations(14);
        if (!this.rightArmRotation.equals(var4)) {
            this.setRightArmRotation(var4);
        }

        Rotations var5 = this.dataWatcher.getWatchableObjectRotations(15);
        if (!this.leftLegRotation.equals(var5)) {
            this.setLeftLegRotation(var5);
        }

        Rotations var6 = this.dataWatcher.getWatchableObjectRotations(16);
        if (!this.rightLegRotation.equals(var6)) {
            this.setRightLegRotation(var6);
        }

        boolean var7 = this.hasMarker();
        if (!this.field_181028_bj && var7) {
            this.func_181550_a(false);
        } else {
            if (!this.field_181028_bj || var7) {
                return;
            }

            this.func_181550_a(true);
        }

        this.field_181028_bj = var7;
    }

    private void func_181550_a(boolean par0) {
        double var2 = this.posX;
        double var4 = this.posY;
        double var6 = this.posZ;
        if (par0) {
            this.setSize(0.5F, 1.975F);
        } else {
            this.setSize(0.0F, 0.0F);
        }

        this.setPosition(var2, var4, var6);
    }

    @Override
    protected void updatePotionMetadata() {
        this.setInvisible(this.canInteract);
    }

    @Override
    public void setInvisible(boolean par0) {
        this.canInteract = par0;
        super.setInvisible(par0);
    }

    @Override
    public boolean isChild() {
        return this.isSmall();
    }

    @Override
    public void onKillCommand() {
        this.setDead();
    }

    @Override
    public boolean isImmuneToExplosions() {
        return this.isInvisible();
    }

    private void setSmall(boolean par0) {
        byte var2 = this.dataWatcher.getWatchableObjectByte(10);
        if (par0) {
            var2 = (byte)(var2 | 1);
        } else {
            var2 = (byte)(var2 & -2);
        }

        this.dataWatcher.updateObject(10, var2);
    }

    public boolean isSmall() {
        return (this.dataWatcher.getWatchableObjectByte(10) & 1) != 0;
    }

    private void setNoGravity(boolean par0) {
        byte var2 = this.dataWatcher.getWatchableObjectByte(10);
        if (par0) {
            var2 = (byte)(var2 | 2);
        } else {
            var2 = (byte)(var2 & -3);
        }

        this.dataWatcher.updateObject(10, var2);
    }

    public boolean hasNoGravity() {
        return (this.dataWatcher.getWatchableObjectByte(10) & 2) != 0;
    }

    private void setShowArms(boolean par0) {
        byte var2 = this.dataWatcher.getWatchableObjectByte(10);
        if (par0) {
            var2 = (byte)(var2 | 4);
        } else {
            var2 = (byte)(var2 & -5);
        }

        this.dataWatcher.updateObject(10, var2);
    }

    public boolean getShowArms() {
        return (this.dataWatcher.getWatchableObjectByte(10) & 4) != 0;
    }

    private void setNoBasePlate(boolean par0) {
        byte var2 = this.dataWatcher.getWatchableObjectByte(10);
        if (par0) {
            var2 = (byte)(var2 | 8);
        } else {
            var2 = (byte)(var2 & -9);
        }

        this.dataWatcher.updateObject(10, var2);
    }

    public boolean hasNoBasePlate() {
        return (this.dataWatcher.getWatchableObjectByte(10) & 8) != 0;
    }

    private void setMarker(boolean par0) {
        byte var2 = this.dataWatcher.getWatchableObjectByte(10);
        if (par0) {
            var2 = (byte)(var2 | 16);
        } else {
            var2 = (byte)(var2 & -17);
        }

        this.dataWatcher.updateObject(10, var2);
    }

    public boolean hasMarker() {
        return (this.dataWatcher.getWatchableObjectByte(10) & 16) != 0;
    }

    public void setHeadRotation(Rotations par0) {
        this.headRotation = par0;
        this.dataWatcher.updateObject(11, par0);
    }

    public void setBodyRotation(Rotations par0) {
        this.bodyRotation = par0;
        this.dataWatcher.updateObject(12, par0);
    }

    public void setLeftArmRotation(Rotations par0) {
        this.leftArmRotation = par0;
        this.dataWatcher.updateObject(13, par0);
    }

    public void setRightArmRotation(Rotations par0) {
        this.rightArmRotation = par0;
        this.dataWatcher.updateObject(14, par0);
    }

    public void setLeftLegRotation(Rotations par0) {
        this.leftLegRotation = par0;
        this.dataWatcher.updateObject(15, par0);
    }

    public void setRightLegRotation(Rotations par0) {
        this.rightLegRotation = par0;
        this.dataWatcher.updateObject(16, par0);
    }

    public Rotations getHeadRotation() {
        return this.headRotation;
    }

    public Rotations getBodyRotation() {
        return this.bodyRotation;
    }

    public Rotations getLeftArmRotation() {
        return this.leftArmRotation;
    }

    public Rotations getRightArmRotation() {
        return this.rightArmRotation;
    }

    public Rotations getLeftLegRotation() {
        return this.leftLegRotation;
    }

    public Rotations getRightLegRotation() {
        return this.rightLegRotation;
    }

    @Override
    public boolean canBeCollidedWith() {
        return super.canBeCollidedWith() && !this.hasMarker();
    }
}
