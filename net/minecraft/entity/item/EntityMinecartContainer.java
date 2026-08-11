package net.minecraft.entity.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.DamageSource;
import net.minecraft.world.ILockableContainer;
import net.minecraft.world.LockCode;
import net.minecraft.world.World;

public abstract class EntityMinecartContainer extends EntityMinecart implements ILockableContainer {
    private ItemStack[] minecartContainerItems = new ItemStack[36];
    private boolean dropContentsWhenDead = true;

    public EntityMinecartContainer(World par0) {
        super(par0);
    }

    public EntityMinecartContainer(World par0, double par1, double par2, double par3) {
        super(par0, par1, par3, par3);
    }

    @Override
    public void killMinecart(DamageSource par0) {
        super.killMinecart(par0);
        if (this.worldObj.getGameRules().getBoolean("doEntityDrops")) {
            InventoryHelper.dropInventoryItems(this.worldObj, this, this);
        }
    }

    @Override
    public ItemStack getStackInSlot(int par0) {
        return this.minecartContainerItems[par0];
    }

    @Override
    public ItemStack decrStackSize(int par0, int par1) {
        if (this.minecartContainerItems[par0] != null) {
            if (this.minecartContainerItems[par0].stackSize <= par1) {
                ItemStack var4 = this.minecartContainerItems[par0];
                this.minecartContainerItems[par0] = null;
                return var4;
            }

            ItemStack var3 = this.minecartContainerItems[par0].splitStack(par1);
            if (this.minecartContainerItems[par0].stackSize == 0) {
                this.minecartContainerItems[par0] = null;
            }

            return var3;
        } else {
            return null;
        }
    }

    @Override
    public ItemStack removeStackFromSlot(int par0) {
        if (this.minecartContainerItems[par0] != null) {
            ItemStack var2 = this.minecartContainerItems[par0];
            this.minecartContainerItems[par0] = null;
            return var2;
        } else {
            return null;
        }
    }

    @Override
    public void setInventorySlotContents(int par0, ItemStack par1) {
        this.minecartContainerItems[par0] = par1;
        if (par1 != null && par1.stackSize > this.getInventoryStackLimit()) {
            par1.stackSize = this.getInventoryStackLimit();
        }
    }

    @Override
    public void markDirty() {
    }

    @Override
    public boolean isUseableByPlayer(EntityPlayer par0) {
        return this.isDead ? false : par0.getDistanceSqToEntity(this) <= 64.0;
    }

    @Override
    public void openInventory(EntityPlayer par0) {
    }

    @Override
    public void closeInventory(EntityPlayer par0) {
    }

    @Override
    public boolean isItemValidForSlot(int par0, ItemStack par1) {
        return true;
    }

    @Override
    public String getName() {
        return this.hasCustomName() ? this.getCustomNameTag() : "container.minecart";
    }

    @Override
    public int getInventoryStackLimit() {
        return 64;
    }

    @Override
    public void travelToDimension(int par0) {
        this.dropContentsWhenDead = false;
        super.travelToDimension(par0);
    }

    @Override
    public void setDead() {
        if (this.dropContentsWhenDead) {
            InventoryHelper.dropInventoryItems(this.worldObj, this, this);
        }

        super.setDead();
    }

    @Override
    protected void writeEntityToNBT(NBTTagCompound par0) {
        super.writeEntityToNBT(par0);
        NBTTagList var2 = new NBTTagList();

        for (int var3 = 0; var3 < this.minecartContainerItems.length; var3++) {
            if (this.minecartContainerItems[var3] != null) {
                NBTTagCompound var4 = new NBTTagCompound();
                var4.setByte("Slot", (byte)var3);
                this.minecartContainerItems[var3].writeToNBT(var4);
                var2.appendTag(var4);
            }
        }

        par0.setTag("Items", var2);
    }

    @Override
    protected void readEntityFromNBT(NBTTagCompound par0) {
        super.readEntityFromNBT(par0);
        NBTTagList var2 = par0.getTagList("Items", 10);
        this.minecartContainerItems = new ItemStack[this.getSizeInventory()];

        for (int var3 = 0; var3 < var2.tagCount(); var3++) {
            NBTTagCompound var4 = var2.getCompoundTagAt(var3);
            int var5 = var4.getByte("Slot") & 255;
            if (var5 >= 0 && var5 < this.minecartContainerItems.length) {
                this.minecartContainerItems[var5] = ItemStack.loadItemStackFromNBT(var4);
            }
        }
    }

    @Override
    public boolean interactFirst(EntityPlayer par0) {
        if (!this.worldObj.isRemote) {
            par0.displayGUIChest(this);
        }

        return true;
    }

    @Override
    protected void applyDrag() {
        int var1 = 15 - Container.calcRedstoneFromInventory(this);
        float var2 = 0.98F + var1 * 0.001F;
        this.motionX *= var2;
        this.motionY *= 0.0;
        this.motionZ *= var2;
    }

    @Override
    public int getField(int par0) {
        return 0;
    }

    @Override
    public void setField(int par0, int par1) {
    }

    @Override
    public int getFieldCount() {
        return 0;
    }

    @Override
    public boolean isLocked() {
        return false;
    }

    @Override
    public void setLockCode(LockCode par0) {
    }

    @Override
    public LockCode getLockCode() {
        return LockCode.EMPTY_CODE;
    }

    @Override
    public void clear() {
        for (int var1 = 0; var1 < this.minecartContainerItems.length; var1++) {
            this.minecartContainerItems[var1] = null;
        }
    }
}
