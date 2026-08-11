package net.minecraft.tileentity;

import java.util.Random;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerDispenser;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;

public class TileEntityDispenser extends TileEntityLockable implements IInventory {
    private static final Random RNG = new Random();
    private ItemStack[] stacks = new ItemStack[9];
    protected String customName;

    @Override
    public int getSizeInventory() {
        return 9;
    }

    @Override
    public ItemStack getStackInSlot(int par0) {
        return this.stacks[par0];
    }

    @Override
    public ItemStack decrStackSize(int par0, int par1) {
        if (this.stacks[par0] != null) {
            if (this.stacks[par0].stackSize <= par1) {
                ItemStack var4 = this.stacks[par0];
                this.stacks[par0] = null;
                this.markDirty();
                return var4;
            }

            ItemStack var3 = this.stacks[par0].splitStack(par1);
            if (this.stacks[par0].stackSize == 0) {
                this.stacks[par0] = null;
            }

            this.markDirty();
            return var3;
        } else {
            return null;
        }
    }

    @Override
    public ItemStack removeStackFromSlot(int par0) {
        if (this.stacks[par0] != null) {
            ItemStack var2 = this.stacks[par0];
            this.stacks[par0] = null;
            return var2;
        } else {
            return null;
        }
    }

    public int getDispenseSlot() {
        int var1 = -1;
        int var2 = 1;

        for (int var3 = 0; var3 < this.stacks.length; var3++) {
            if (this.stacks[var3] != null && RNG.nextInt(var2++) == 0) {
                var1 = var3;
            }
        }

        return var1;
    }

    @Override
    public void setInventorySlotContents(int par0, ItemStack par1) {
        this.stacks[par0] = par1;
        if (par1 != null && par1.stackSize > this.getInventoryStackLimit()) {
            par1.stackSize = this.getInventoryStackLimit();
        }

        this.markDirty();
    }

    public int addItemStack(ItemStack par0) {
        for (int var2 = 0; var2 < this.stacks.length; var2++) {
            if (this.stacks[var2] == null || this.stacks[var2].getItem() == null) {
                this.setInventorySlotContents(var2, par0);
                return var2;
            }
        }

        return -1;
    }

    @Override
    public String getName() {
        return this.hasCustomName() ? this.customName : "container.dispenser";
    }

    public void setCustomName(String par0) {
        this.customName = par0;
    }

    @Override
    public boolean hasCustomName() {
        return this.customName != null;
    }

    @Override
    public void readFromNBT(NBTTagCompound par0) {
        super.readFromNBT(par0);
        NBTTagList var2 = par0.getTagList("Items", 10);
        this.stacks = new ItemStack[this.getSizeInventory()];

        for (int var3 = 0; var3 < var2.tagCount(); var3++) {
            NBTTagCompound var4 = var2.getCompoundTagAt(var3);
            int var5 = var4.getByte("Slot") & 255;
            if (var5 >= 0 && var5 < this.stacks.length) {
                this.stacks[var5] = ItemStack.loadItemStackFromNBT(var4);
            }
        }

        if (par0.hasKey("CustomName", 8)) {
            this.customName = par0.getString("CustomName");
        }
    }

    @Override
    public void writeToNBT(NBTTagCompound par0) {
        super.writeToNBT(par0);
        NBTTagList var2 = new NBTTagList();

        for (int var3 = 0; var3 < this.stacks.length; var3++) {
            if (this.stacks[var3] != null) {
                NBTTagCompound var4 = new NBTTagCompound();
                var4.setByte("Slot", (byte)var3);
                this.stacks[var3].writeToNBT(var4);
                var2.appendTag(var4);
            }
        }

        par0.setTag("Items", var2);
        if (this.hasCustomName()) {
            par0.setString("CustomName", this.customName);
        }
    }

    @Override
    public int getInventoryStackLimit() {
        return 64;
    }

    @Override
    public boolean isUseableByPlayer(EntityPlayer par0) {
        return this.worldObj.getTileEntity(this.pos) != this
            ? false
            : par0.getDistanceSq(this.pos.getX() + 0.5, this.pos.getY() + 0.5, this.pos.getZ() + 0.5) <= 64.0;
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
    public String getGuiID() {
        return "minecraft:dispenser";
    }

    @Override
    public Container createContainer(InventoryPlayer par0, EntityPlayer par1) {
        return new ContainerDispenser(par0, this);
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
    public void clear() {
        for (int var1 = 0; var1 < this.stacks.length; var1++) {
            this.stacks[var1] = null;
        }
    }
}
