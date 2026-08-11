package net.minecraft.entity.player;

import java.util.Arrays;
import net.minecraft.block.Block;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ReportedException;

public class InventoryPlayer implements IInventory {
    public ItemStack[] mainInventory = new ItemStack[36];
    public ItemStack[] armorInventory = new ItemStack[4];
    public int currentItem;
    public EntityPlayer player;
    private ItemStack itemStack;
    public boolean inventoryChanged;

    public InventoryPlayer(EntityPlayer par0) {
        this.player = par0;
    }

    public ItemStack getCurrentItem() {
        return this.currentItem < 9 && this.currentItem >= 0 ? this.mainInventory[this.currentItem] : null;
    }

    public static int getHotbarSize() {
        return 9;
    }

    private int getInventorySlotContainItem(Item par0) {
        for (int var2 = 0; var2 < this.mainInventory.length; var2++) {
            if (this.mainInventory[var2] != null && this.mainInventory[var2].getItem() == par0) {
                return var2;
            }
        }

        return -1;
    }

    private int getInventorySlotContainItemAndDamage(Item par0, int par1) {
        for (int var3 = 0; var3 < this.mainInventory.length; var3++) {
            if (this.mainInventory[var3] != null
                && this.mainInventory[var3].getItem() == par0
                && this.mainInventory[var3].getMetadata() == par1) {
                return var3;
            }
        }

        return -1;
    }

    private int storeItemStack(ItemStack par0) {
        for (int var2 = 0; var2 < this.mainInventory.length; var2++) {
            if (this.mainInventory[var2] != null
                && this.mainInventory[var2].getItem() == par0.getItem()
                && this.mainInventory[var2].isStackable()
                && this.mainInventory[var2].stackSize < this.mainInventory[var2].getMaxStackSize()
                && this.mainInventory[var2].stackSize < this.getInventoryStackLimit()
                && (
                    !this.mainInventory[var2].getHasSubtypes()
                        || this.mainInventory[var2].getMetadata() == par0.getMetadata()
                )
                && ItemStack.areItemStackTagsEqual(this.mainInventory[var2], par0)) {
                return var2;
            }
        }

        return -1;
    }

    public int getFirstEmptyStack() {
        for (int var1 = 0; var1 < this.mainInventory.length; var1++) {
            if (this.mainInventory[var1] == null) {
                return var1;
            }
        }

        return -1;
    }

    public void setCurrentItem(Item par0, int par1, boolean par2, boolean par3) {
        ItemStack var5 = this.getCurrentItem();
        int var6 = par2
            ? this.getInventorySlotContainItemAndDamage(par0, par1)
            : this.getInventorySlotContainItem(par0);
        if (var6 >= 0 && var6 < 9) {
            this.currentItem = var6;
        } else if (par3 && par0 != null) {
            int var7 = this.getFirstEmptyStack();
            if (var7 >= 0 && var7 < 9) {
                this.currentItem = var7;
            }

            if (var5 == null
                || !var5.isItemEnchantable()
                || this.getInventorySlotContainItemAndDamage(var5.getItem(), var5.getItemDamage()) != this.currentItem) {
                int var8 = this.getInventorySlotContainItemAndDamage(par0, par1);
                int var9;
                if (var8 >= 0) {
                    var9 = this.mainInventory[var8].stackSize;
                    this.mainInventory[var8] = this.mainInventory[this.currentItem];
                } else {
                    var9 = 1;
                }

                this.mainInventory[this.currentItem] = new ItemStack(par0, var9, par1);
            }
        }
    }

    public void changeCurrentItem(int par0) {
        if (par0 > 0) {
            par0 = 1;
        }

        if (par0 < 0) {
            par0 = -1;
        }

        this.currentItem -= par0;

        while (this.currentItem < 0) {
            this.currentItem += 9;
        }

        while (this.currentItem >= 9) {
            this.currentItem -= 9;
        }
    }

    public int clearMatchingItems(Item par0, int par1, int par2, NBTTagCompound par3) {
        int var5 = 0;

        for (int var6 = 0; var6 < this.mainInventory.length; var6++) {
            ItemStack var7 = this.mainInventory[var6];
            if (var7 != null
                && (par0 == null || var7.getItem() == par0)
                && (par1 <= -1 || var7.getMetadata() == par1)
                && (par3 == null || NBTUtil.func_181123_a(par3, var7.getTagCompound(), true))) {
                int var8 = par2 <= 0 ? var7.stackSize : Math.min(par2 - var5, var7.stackSize);
                var5 += var8;
                if (par2 != 0) {
                    this.mainInventory[var6].stackSize -= var8;
                    if (this.mainInventory[var6].stackSize == 0) {
                        this.mainInventory[var6] = null;
                    }

                    if (par2 > 0 && var5 >= par2) {
                        return var5;
                    }
                }
            }
        }

        for (int var9 = 0; var9 < this.armorInventory.length; var9++) {
            ItemStack var11 = this.armorInventory[var9];
            if (var11 != null
                && (par0 == null || var11.getItem() == par0)
                && (par1 <= -1 || var11.getMetadata() == par1)
                && (par3 == null || NBTUtil.func_181123_a(par3, var11.getTagCompound(), false))) {
                int var12 = par2 <= 0 ? var11.stackSize : Math.min(par2 - var5, var11.stackSize);
                var5 += var12;
                if (par2 != 0) {
                    this.armorInventory[var9].stackSize -= var12;
                    if (this.armorInventory[var9].stackSize == 0) {
                        this.armorInventory[var9] = null;
                    }

                    if (par2 > 0 && var5 >= par2) {
                        return var5;
                    }
                }
            }
        }

        if (this.itemStack != null) {
            if (par0 != null && this.itemStack.getItem() != par0) {
                return var5;
            }

            if (par1 > -1 && this.itemStack.getMetadata() != par1) {
                return var5;
            }

            if (par3 != null && !NBTUtil.func_181123_a(par3, this.itemStack.getTagCompound(), false)) {
                return var5;
            }

            int var10 = par2 <= 0 ? this.itemStack.stackSize : Math.min(par2 - var5, this.itemStack.stackSize);
            var5 += var10;
            if (par2 != 0) {
                this.itemStack.stackSize -= var10;
                if (this.itemStack.stackSize == 0) {
                    this.itemStack = null;
                }

                if (par2 > 0 && var5 >= par2) {
                    return var5;
                }
            }
        }

        return var5;
    }

    private int storePartialItemStack(ItemStack par0) {
        Item var2 = par0.getItem();
        int var3 = par0.stackSize;
        int var4 = this.storeItemStack(par0);
        if (var4 < 0) {
            var4 = this.getFirstEmptyStack();
        }

        if (var4 >= 0) {
            if (this.mainInventory[var4] == null) {
                this.mainInventory[var4] = new ItemStack(var2, 0, par0.getMetadata());
                if (par0.hasTagCompound()) {
                    this.mainInventory[var4].setTagCompound((NBTTagCompound)par0.getTagCompound().copy());
                }
            }

            int var5 = Math.min(var3, this.mainInventory[var4].getMaxStackSize() - this.mainInventory[var4].stackSize);
            if (var5 > this.getInventoryStackLimit() - this.mainInventory[var4].stackSize) {
                var5 = this.getInventoryStackLimit() - this.mainInventory[var4].stackSize;
            }

            if (var5 != 0) {
                var3 -= var5;
                this.mainInventory[var4].stackSize += var5;
                this.mainInventory[var4].animationsToGo = 5;
            }
        }

        return var3;
    }

    public void decrementAnimations() {
        for (int var1 = 0; var1 < this.mainInventory.length; var1++) {
            if (this.mainInventory[var1] != null) {
                this.mainInventory[var1]
                    .updateAnimation(this.player.worldObj, this.player, var1, this.currentItem == var1);
            }
        }
    }

    public void consumeInventoryItem(Item par0) {
        int var2 = this.getInventorySlotContainItem(par0);
        if (var2 >= 0 && --this.mainInventory[var2].stackSize <= 0) {
            this.mainInventory[var2] = null;
        }
    }

    public boolean hasItem(Item par0) {
        int var2 = this.getInventorySlotContainItem(par0);
        return var2 >= 0;
    }

    public boolean addItemStackToInventory(ItemStack par0) {
        if (par0 != null && par0.stackSize != 0 && par0.getItem() != null) {
            try {
                if (par0.isItemDamaged()) {
                    int var6 = this.getFirstEmptyStack();
                    if (var6 >= 0) {
                        this.mainInventory[var6] = ItemStack.copyItemStack(par0);
                        this.mainInventory[var6].animationsToGo = 5;
                        par0.stackSize = 0;
                        return true;
                    } else if (this.player.capabilities.isCreativeMode) {
                        par0.stackSize = 0;
                        return true;
                    } else {
                        return false;
                    }
                } else {
                    int var2;
                    do {
                        var2 = par0.stackSize;
                        par0.stackSize = this.storePartialItemStack(par0);
                    } while (par0.stackSize > 0 && par0.stackSize < var2);

                    if (par0.stackSize == var2 && this.player.capabilities.isCreativeMode) {
                        par0.stackSize = 0;
                        return true;
                    } else {
                        return par0.stackSize < var2;
                    }
                }
            } catch (Throwable var5) {
                CrashReport var3 = CrashReport.makeCrashReport(var5, "Adding item to inventory");
                CrashReportCategory var4 = var3.makeCategory("Item being added");
                var4.addCrashSection("Item ID", Item.getIdFromItem(par0.getItem()));
                var4.addCrashSection("Item data", par0.getMetadata());
                var4.addCrashSectionCallable("Item name", par0::getDisplayName);
                throw new ReportedException(var3);
            }
        } else {
            return false;
        }
    }

    @Override
    public ItemStack decrStackSize(int par0, int par1) {
        ItemStack[] var3 = this.mainInventory;
        if (par0 >= this.mainInventory.length) {
            var3 = this.armorInventory;
            par0 -= this.mainInventory.length;
        }

        if (var3[par0] != null) {
            if (var3[par0].stackSize <= par1) {
                ItemStack var5 = var3[par0];
                var3[par0] = null;
                return var5;
            }

            ItemStack var4 = var3[par0].splitStack(par1);
            if (var3[par0].stackSize == 0) {
                var3[par0] = null;
            }

            return var4;
        } else {
            return null;
        }
    }

    @Override
    public ItemStack removeStackFromSlot(int par0) {
        ItemStack[] var2 = this.mainInventory;
        if (par0 >= this.mainInventory.length) {
            var2 = this.armorInventory;
            par0 -= this.mainInventory.length;
        }

        if (var2[par0] != null) {
            ItemStack var3 = var2[par0];
            var2[par0] = null;
            return var3;
        } else {
            return null;
        }
    }

    @Override
    public void setInventorySlotContents(int par0, ItemStack par1) {
        ItemStack[] var3 = this.mainInventory;
        if (par0 >= var3.length) {
            par0 -= var3.length;
            var3 = this.armorInventory;
        }

        var3[par0] = par1;
    }

    public float getStrVsBlock(Block par0) {
        float var2 = 1.0F;
        if (this.mainInventory[this.currentItem] != null) {
            var2 *= this.mainInventory[this.currentItem].getStrVsBlock(par0);
        }

        return var2;
    }

    public NBTTagList writeToNBT(NBTTagList par0) {
        for (int var2 = 0; var2 < this.mainInventory.length; var2++) {
            if (this.mainInventory[var2] != null) {
                NBTTagCompound var3 = new NBTTagCompound();
                var3.setByte("Slot", (byte)var2);
                this.mainInventory[var2].writeToNBT(var3);
                par0.appendTag(var3);
            }
        }

        for (int var4 = 0; var4 < this.armorInventory.length; var4++) {
            if (this.armorInventory[var4] != null) {
                NBTTagCompound var5 = new NBTTagCompound();
                var5.setByte("Slot", (byte)(var4 + 100));
                this.armorInventory[var4].writeToNBT(var5);
                par0.appendTag(var5);
            }
        }

        return par0;
    }

    public void readFromNBT(NBTTagList par0) {
        this.mainInventory = new ItemStack[36];
        this.armorInventory = new ItemStack[4];

        for (int var2 = 0; var2 < par0.tagCount(); var2++) {
            NBTTagCompound var3 = par0.getCompoundTagAt(var2);
            int var4 = var3.getByte("Slot") & 255;
            ItemStack var5 = ItemStack.loadItemStackFromNBT(var3);
            if (var5 != null) {
                if (var4 < this.mainInventory.length) {
                    this.mainInventory[var4] = var5;
                }

                if (var4 >= 100 && var4 < this.armorInventory.length + 100) {
                    this.armorInventory[var4 - 100] = var5;
                }
            }
        }
    }

    @Override
    public int getSizeInventory() {
        return this.mainInventory.length + 4;
    }

    @Override
    public ItemStack getStackInSlot(int par0) {
        ItemStack[] var2 = this.mainInventory;
        if (par0 >= var2.length) {
            par0 -= var2.length;
            var2 = this.armorInventory;
        }

        return var2[par0];
    }

    @Override
    public String getName() {
        return "container.inventory";
    }

    @Override
    public boolean hasCustomName() {
        return false;
    }

    @Override
    public IChatComponent getDisplayName() {
        return this.hasCustomName()
            ? new ChatComponentText(this.getName())
            : new ChatComponentTranslation(this.getName());
    }

    @Override
    public int getInventoryStackLimit() {
        return 64;
    }

    public boolean canHeldItemHarvest(Block par0) {
        if (par0.getMaterial().isToolNotRequired()) {
            return true;
        }

        ItemStack var2 = this.getStackInSlot(this.currentItem);
        return var2 != null && var2.canHarvestBlock(par0);
    }

    public ItemStack armorItemInSlot(int par0) {
        return this.armorInventory[par0];
    }

    public int getTotalArmorValue() {
        int var1 = 0;

        for (ItemStack var5 : this.armorInventory) {
            if (var5 != null && var5.getItem() instanceof ItemArmor) {
                int var6 = ((ItemArmor)var5.getItem()).damageReduceAmount;
                var1 += var6;
            }
        }

        return var1;
    }

    public void damageArmor(float par0) {
        par0 /= 4.0F;
        if (par0 < 1.0F) {
            par0 = 1.0F;
        }

        for (int var2 = 0; var2 < this.armorInventory.length; var2++) {
            if (this.armorInventory[var2] != null && this.armorInventory[var2].getItem() instanceof ItemArmor) {
                this.armorInventory[var2].damageItem((int)par0, this.player);
                if (this.armorInventory[var2].stackSize == 0) {
                    this.armorInventory[var2] = null;
                }
            }
        }
    }

    public void dropAllItems() {
        for (int var1 = 0; var1 < this.mainInventory.length; var1++) {
            if (this.mainInventory[var1] != null) {
                this.player.dropItem(this.mainInventory[var1], true, false);
                this.mainInventory[var1] = null;
            }
        }

        for (int var2 = 0; var2 < this.armorInventory.length; var2++) {
            if (this.armorInventory[var2] != null) {
                this.player.dropItem(this.armorInventory[var2], true, false);
                this.armorInventory[var2] = null;
            }
        }
    }

    @Override
    public void markDirty() {
        this.inventoryChanged = true;
    }

    public void setItemStack(ItemStack par0) {
        this.itemStack = par0;
    }

    public ItemStack getItemStack() {
        return this.itemStack;
    }

    @Override
    public boolean isUseableByPlayer(EntityPlayer par0) {
        return !this.player.isDead && par0.getDistanceSqToEntity(this.player) <= 64.0;
    }

    public boolean hasItemStack(ItemStack par0) {
        for (ItemStack var5 : this.armorInventory) {
            if (var5 != null && var5.isItemEqual(par0)) {
                return true;
            }
        }

        for (ItemStack var9 : this.mainInventory) {
            if (var9 != null && var9.isItemEqual(par0)) {
                return true;
            }
        }

        return false;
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

    public void copyInventory(InventoryPlayer par0) {
        for (int var2 = 0; var2 < this.mainInventory.length; var2++) {
            this.mainInventory[var2] = ItemStack.copyItemStack(par0.mainInventory[var2]);
        }

        for (int var3 = 0; var3 < this.armorInventory.length; var3++) {
            this.armorInventory[var3] = ItemStack.copyItemStack(par0.armorInventory[var3]);
        }

        this.currentItem = par0.currentItem;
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
        Arrays.fill(this.mainInventory, null);
        Arrays.fill(this.armorInventory, null);
    }
}
