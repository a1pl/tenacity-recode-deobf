package net.minecraft.inventory;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.MathHelper;

public abstract class Container {
    public List<ItemStack> inventoryItemStacks = Lists.newArrayList();
    public List<Slot> inventorySlots = Lists.newArrayList();
    public int windowId;
    private short transactionID;
    private int dragMode = -1;
    private int dragEvent;
    private final Set<Slot> dragSlots = Sets.newHashSet();
    protected List<ICrafting> crafters = Lists.newArrayList();
    private Set<EntityPlayer> playerList = Sets.newHashSet();

    protected Slot addSlotToContainer(Slot par0) {
        par0.slotNumber = this.inventorySlots.size();
        this.inventorySlots.add(par0);
        this.inventoryItemStacks.add((ItemStack)null);
        return par0;
    }

    public void onCraftGuiOpened(ICrafting par0) {
        if (this.crafters.contains(par0)) {
            throw new IllegalArgumentException("Listener already listening");
        }

        this.crafters.add(par0);
        par0.updateCraftingInventory(this, this.getInventory());
        this.detectAndSendChanges();
    }

    public void removeCraftingFromCrafters(ICrafting par0) {
        this.crafters.remove(par0);
    }

    public List<ItemStack> getInventory() {
        ArrayList var1 = Lists.newArrayList();

        for (int var2 = 0; var2 < this.inventorySlots.size(); var2++) {
            var1.add(this.inventorySlots.get(var2).getStack());
        }

        return var1;
    }

    public void detectAndSendChanges() {
        for (int var1 = 0; var1 < this.inventorySlots.size(); var1++) {
            ItemStack var2 = this.inventorySlots.get(var1).getStack();
            ItemStack var3 = this.inventoryItemStacks.get(var1);
            if (!ItemStack.areItemStacksEqual(var3, var2)) {
                var3 = var2 == null ? null : var2.copy();
                this.inventoryItemStacks.set(var1, var3);

                for (int var4 = 0; var4 < this.crafters.size(); var4++) {
                    this.crafters.get(var4).sendSlotContents(this, var1, var3);
                }
            }
        }
    }

    public boolean enchantItem(EntityPlayer par0, int par1) {
        return false;
    }

    public Slot getSlotFromInventory(IInventory par0, int par1) {
        for (int var3 = 0; var3 < this.inventorySlots.size(); var3++) {
            Slot var4 = this.inventorySlots.get(var3);
            if (var4.isHere(par0, par1)) {
                return var4;
            }
        }

        return null;
    }

    public Slot getSlot(int par0) {
        return this.inventorySlots.get(par0);
    }

    public ItemStack transferStackInSlot(EntityPlayer par0, int par1) {
        Slot var3 = this.inventorySlots.get(par1);
        return var3 != null ? var3.getStack() : null;
    }

    public ItemStack slotClick(int par0, int par1, int par2, EntityPlayer par3) {
        ItemStack var5 = null;
        InventoryPlayer var6 = par3.inventory;
        if (par2 == 5) {
            int var7 = this.dragEvent;
            this.dragEvent = getDragEvent(par1);
            if ((var7 != 1 || this.dragEvent != 2) && var7 != this.dragEvent) {
                this.resetDrag();
            } else if (var6.getItemStack() == null) {
                this.resetDrag();
            } else if (this.dragEvent == 0) {
                this.dragMode = extractDragMode(par1);
                if (isValidDragMode(this.dragMode, par3)) {
                    this.dragEvent = 1;
                    this.dragSlots.clear();
                } else {
                    this.resetDrag();
                }
            } else if (this.dragEvent == 1) {
                Slot var8 = this.inventorySlots.get(par0);
                if (var8 != null
                    && canAddItemToSlot(var8, var6.getItemStack(), true)
                    && var8.isItemValid(var6.getItemStack())
                    && var6.getItemStack().stackSize > this.dragSlots.size()
                    && this.canDragIntoSlot(var8)) {
                    this.dragSlots.add(var8);
                }
            } else if (this.dragEvent == 2) {
                if (!this.dragSlots.isEmpty()) {
                    ItemStack var22 = var6.getItemStack().copy();
                    int var9 = var6.getItemStack().stackSize;

                    for (Slot var11 : this.dragSlots) {
                        if (var11 != null
                            && canAddItemToSlot(var11, var6.getItemStack(), true)
                            && var11.isItemValid(var6.getItemStack())
                            && var6.getItemStack().stackSize >= this.dragSlots.size()
                            && this.canDragIntoSlot(var11)) {
                            ItemStack var12 = var22.copy();
                            int var13 = var11.getHasStack() ? var11.getStack().stackSize : 0;
                            computeStackSize(this.dragSlots, this.dragMode, var12, var13);
                            if (var12.stackSize > var12.getMaxStackSize()) {
                                var12.stackSize = var12.getMaxStackSize();
                            }

                            if (var12.stackSize > var11.getItemStackLimit(var12)) {
                                var12.stackSize = var11.getItemStackLimit(var12);
                            }

                            var9 -= var12.stackSize - var13;
                            var11.putStack(var12);
                        }
                    }

                    var22.stackSize = var9;
                    if (var22.stackSize <= 0) {
                        var22 = null;
                    }

                    var6.setItemStack(var22);
                }

                this.resetDrag();
            } else {
                this.resetDrag();
            }
        } else if (this.dragEvent != 0) {
            this.resetDrag();
        } else if ((par2 == 0 || par2 == 1) && (par1 == 0 || par1 == 1)) {
            if (par0 == -999) {
                if (var6.getItemStack() != null) {
                    if (par1 == 0) {
                        par3.dropPlayerItemWithRandomChoice(var6.getItemStack(), true);
                        var6.setItemStack((ItemStack)null);
                    }

                    if (par1 == 1) {
                        par3.dropPlayerItemWithRandomChoice(var6.getItemStack().splitStack(1), true);
                        if (var6.getItemStack().stackSize == 0) {
                            var6.setItemStack((ItemStack)null);
                        }
                    }
                }
            } else if (par2 == 1) {
                if (par0 < 0) {
                    return null;
                }

                Slot var20 = this.inventorySlots.get(par0);
                if (var20 != null && var20.canTakeStack(par3)) {
                    ItemStack var27 = this.transferStackInSlot(par3, par0);
                    if (var27 != null) {
                        Item var32 = var27.getItem();
                        var5 = var27.copy();
                        if (var20.getStack() != null && var20.getStack().getItem() == var32) {
                            this.retrySlotClick(par0, par1, true, par3);
                        }
                    }
                }
            } else {
                if (par0 < 0) {
                    return null;
                }

                Slot var21 = this.inventorySlots.get(par0);
                if (var21 != null) {
                    ItemStack var28 = var21.getStack();
                    ItemStack var33 = var6.getItemStack();
                    if (var28 != null) {
                        var5 = var28.copy();
                    }

                    if (var28 == null) {
                        if (var33 != null && var21.isItemValid(var33)) {
                            int var39 = par1 == 0 ? var33.stackSize : 1;
                            if (var39 > var21.getItemStackLimit(var33)) {
                                var39 = var21.getItemStackLimit(var33);
                            }

                            if (var33.stackSize >= var39) {
                                var21.putStack(var33.splitStack(var39));
                            }

                            if (var33.stackSize == 0) {
                                var6.setItemStack((ItemStack)null);
                            }
                        }
                    } else if (var21.canTakeStack(par3)) {
                        if (var33 == null) {
                            int var38 = par1 == 0 ? var28.stackSize : (var28.stackSize + 1) / 2;
                            ItemStack var42 = var21.decrStackSize(var38);
                            var6.setItemStack(var42);
                            if (var28.stackSize == 0) {
                                var21.putStack((ItemStack)null);
                            }

                            var21.onPickupFromSlot(par3, var6.getItemStack());
                        } else if (var21.isItemValid(var33)) {
                            if (var28.getItem() == var33.getItem()
                                && var28.getMetadata() == var33.getMetadata()
                                && ItemStack.areItemStackTagsEqual(var28, var33)) {
                                int var37 = par1 == 0 ? var33.stackSize : 1;
                                if (var37 > var21.getItemStackLimit(var33) - var28.stackSize) {
                                    var37 = var21.getItemStackLimit(var33) - var28.stackSize;
                                }

                                if (var37 > var33.getMaxStackSize() - var28.stackSize) {
                                    var37 = var33.getMaxStackSize() - var28.stackSize;
                                }

                                var33.splitStack(var37);
                                if (var33.stackSize == 0) {
                                    var6.setItemStack((ItemStack)null);
                                }

                                var28.stackSize += var37;
                            } else if (var33.stackSize <= var21.getItemStackLimit(var33)) {
                                var21.putStack(var33);
                                var6.setItemStack(var28);
                            }
                        } else if (var28.getItem() == var33.getItem()
                            && var33.getMaxStackSize() > 1
                            && (!var28.getHasSubtypes() || var28.getMetadata() == var33.getMetadata())
                            && ItemStack.areItemStackTagsEqual(var28, var33)) {
                            int var36 = var28.stackSize;
                            if (var36 > 0 && var36 + var33.stackSize <= var33.getMaxStackSize()) {
                                var33.stackSize += var36;
                                var28 = var21.decrStackSize(var36);
                                if (var28.stackSize == 0) {
                                    var21.putStack((ItemStack)null);
                                }

                                var21.onPickupFromSlot(par3, var6.getItemStack());
                            }
                        }
                    }

                    var21.onSlotChanged();
                }
            }
        } else if (par2 == 2 && par1 >= 0 && par1 < 9) {
            Slot var19 = this.inventorySlots.get(par0);
            if (var19.canTakeStack(par3)) {
                ItemStack var26 = var6.getStackInSlot(par1);
                boolean var31 = var26 == null || var19.inventory == var6 && var19.isItemValid(var26);
                int var35 = -1;
                if (!var31) {
                    var35 = var6.getFirstEmptyStack();
                    var31 |= var35 > -1;
                }

                if (var19.getHasStack() && var31) {
                    ItemStack var41 = var19.getStack();
                    var6.setInventorySlotContents(par1, var41.copy());
                    if ((var19.inventory != var6 || !var19.isItemValid(var26)) && var26 != null) {
                        if (var35 > -1) {
                            var6.addItemStackToInventory(var26);
                            var19.decrStackSize(var41.stackSize);
                            var19.putStack((ItemStack)null);
                            var19.onPickupFromSlot(par3, var41);
                        }
                    } else {
                        var19.decrStackSize(var41.stackSize);
                        var19.putStack(var26);
                        var19.onPickupFromSlot(par3, var41);
                    }
                } else if (!var19.getHasStack() && var26 != null && var19.isItemValid(var26)) {
                    var6.setInventorySlotContents(par1, (ItemStack)null);
                    var19.putStack(var26);
                }
            }
        } else if (par2 == 3 && par3.capabilities.isCreativeMode && var6.getItemStack() == null && par0 >= 0) {
            Slot var18 = this.inventorySlots.get(par0);
            if (var18 != null && var18.getHasStack()) {
                ItemStack var25 = var18.getStack().copy();
                var25.stackSize = var25.getMaxStackSize();
                var6.setItemStack(var25);
            }
        } else if (par2 == 4 && var6.getItemStack() == null && par0 >= 0) {
            Slot var17 = this.inventorySlots.get(par0);
            if (var17 != null && var17.getHasStack() && var17.canTakeStack(par3)) {
                ItemStack var24 = var17.decrStackSize(par1 == 0 ? 1 : var17.getStack().stackSize);
                var17.onPickupFromSlot(par3, var24);
                par3.dropPlayerItemWithRandomChoice(var24, true);
            }
        } else if (par2 == 6 && par0 >= 0) {
            Slot var16 = this.inventorySlots.get(par0);
            ItemStack var23 = var6.getItemStack();
            if (var23 != null && (var16 == null || !var16.getHasStack() || !var16.canTakeStack(par3))) {
                int var30 = par1 == 0 ? 0 : this.inventorySlots.size() - 1;
                int var34 = par1 == 0 ? 1 : -1;

                for (int var40 = 0; var40 < 2; var40++) {
                    for (int var43 = var30;
                        var43 >= 0 && var43 < this.inventorySlots.size() && var23.stackSize < var23.getMaxStackSize();
                        var43 += var34
                    ) {
                        Slot var44 = this.inventorySlots.get(var43);
                        if (var44.getHasStack()
                            && canAddItemToSlot(var44, var23, true)
                            && var44.canTakeStack(par3)
                            && this.canMergeSlot(var23, var44)
                            && (var40 != 0 || var44.getStack().stackSize != var44.getStack().getMaxStackSize())) {
                            int var14 = Math.min(var23.getMaxStackSize() - var23.stackSize, var44.getStack().stackSize);
                            ItemStack var15 = var44.decrStackSize(var14);
                            var23.stackSize += var14;
                            if (var15.stackSize <= 0) {
                                var44.putStack((ItemStack)null);
                            }

                            var44.onPickupFromSlot(par3, var15);
                        }
                    }
                }
            }

            this.detectAndSendChanges();
        }

        return var5;
    }

    public boolean canMergeSlot(ItemStack par0, Slot par1) {
        return true;
    }

    protected void retrySlotClick(int par0, int par1, boolean par2, EntityPlayer par3) {
        this.slotClick(par0, par1, 1, par3);
    }

    public void onContainerClosed(EntityPlayer par0) {
        InventoryPlayer var2 = par0.inventory;
        if (var2.getItemStack() != null) {
            par0.dropPlayerItemWithRandomChoice(var2.getItemStack(), false);
            var2.setItemStack((ItemStack)null);
        }
    }

    public void onCraftMatrixChanged(IInventory par0) {
        this.detectAndSendChanges();
    }

    public void putStackInSlot(int par0, ItemStack par1) {
        this.getSlot(par0).putStack(par1);
    }

    public void putStacksInSlots(ItemStack[] par0) {
        for (int var2 = 0; var2 < par0.length; var2++) {
            this.getSlot(var2).putStack(par0[var2]);
        }
    }

    public void updateProgressBar(int par0, int par1) {
    }

    public short getNextTransactionID(InventoryPlayer par0) {
        this.transactionID++;
        return this.transactionID;
    }

    public boolean getCanCraft(EntityPlayer par0) {
        return !this.playerList.contains(par0);
    }

    public void setCanCraft(EntityPlayer par0, boolean par1) {
        if (par1) {
            this.playerList.remove(par0);
        } else {
            this.playerList.add(par0);
        }
    }

    public abstract boolean canInteractWith(EntityPlayer par0);

    protected boolean mergeItemStack(ItemStack par0, int par1, int par2, boolean par3) {
        boolean var5 = false;
        int var6 = par1;
        if (par3) {
            var6 = par2 - 1;
        }

        if (par0.isStackable()) {
            while (par0.stackSize > 0 && (!par3 && var6 < par2 || par3 && var6 >= par1)) {
                Slot var7 = this.inventorySlots.get(var6);
                ItemStack var8 = var7.getStack();
                if (var8 != null
                    && var8.getItem() == par0.getItem()
                    && (!par0.getHasSubtypes() || par0.getMetadata() == var8.getMetadata())
                    && ItemStack.areItemStackTagsEqual(par0, var8)) {
                    int var9 = var8.stackSize + par0.stackSize;
                    if (var9 <= par0.getMaxStackSize()) {
                        par0.stackSize = 0;
                        var8.stackSize = var9;
                        var7.onSlotChanged();
                        var5 = true;
                    } else if (var8.stackSize < par0.getMaxStackSize()) {
                        par0.stackSize = par0.stackSize - (par0.getMaxStackSize() - var8.stackSize);
                        var8.stackSize = par0.getMaxStackSize();
                        var7.onSlotChanged();
                        var5 = true;
                    }
                }

                if (par3) {
                    var6--;
                } else {
                    var6++;
                }
            }
        }

        if (par0.stackSize > 0) {
            if (par3) {
                var6 = par2 - 1;
            } else {
                var6 = par1;
            }

            while (!par3 && var6 < par2 || par3 && var6 >= par1) {
                Slot var11 = this.inventorySlots.get(var6);
                ItemStack var12 = var11.getStack();
                if (var12 == null) {
                    var11.putStack(par0.copy());
                    var11.onSlotChanged();
                    par0.stackSize = 0;
                    var5 = true;
                    break;
                }

                if (par3) {
                    var6--;
                } else {
                    var6++;
                }
            }
        }

        return var5;
    }

    public static int extractDragMode(int par0) {
        return par0 >> 2 & 3;
    }

    public static int getDragEvent(int par0) {
        return par0 & 3;
    }

    public static int func_94534_d(int par0, int par1) {
        return par0 & 3 | (par1 & 3) << 2;
    }

    public static boolean isValidDragMode(int par0, EntityPlayer par1) {
        return par0 == 0 ? true : (par0 == 1 ? true : par0 == 2 && par1.capabilities.isCreativeMode);
    }

    protected void resetDrag() {
        this.dragEvent = 0;
        this.dragSlots.clear();
    }

    public static boolean canAddItemToSlot(Slot par0, ItemStack par1, boolean par2) {
        boolean var3 = par0 == null || !par0.getHasStack();
        if (par0 != null
            && par0.getHasStack()
            && par1 != null
            && par1.isItemEqual(par0.getStack())
            && ItemStack.areItemStackTagsEqual(par0.getStack(), par1)) {
            int var10002 = par2 ? 0 : par1.stackSize;
            var3 |= par0.getStack().stackSize + var10002 <= par1.getMaxStackSize();
        }

        return var3;
    }

    public static void computeStackSize(Set<Slot> par0, int par1, ItemStack par2, int par3) {
        switch (par1) {
            case 0:
                par2.stackSize = MathHelper.floor_float((float)par2.stackSize / par0.size());
                break;
            case 1:
                par2.stackSize = 1;
                break;
            case 2:
                par2.stackSize = par2.getItem().getItemStackLimit();
        }

        par2.stackSize += par3;
    }

    public boolean canDragIntoSlot(Slot par0) {
        return true;
    }

    public static int calcRedstone(TileEntity par0) {
        return par0 instanceof IInventory ? calcRedstoneFromInventory((IInventory)par0) : 0;
    }

    public static int calcRedstoneFromInventory(IInventory par0) {
        if (par0 == null) {
            return 0;
        }

        int var1 = 0;
        float var2 = 0.0F;

        for (int var3 = 0; var3 < par0.getSizeInventory(); var3++) {
            ItemStack var4 = par0.getStackInSlot(var3);
            if (var4 != null) {
                var2 += (float)var4.stackSize / Math.min(par0.getInventoryStackLimit(), var4.getMaxStackSize());
                var1++;
            }
        }

        var2 /= par0.getSizeInventory();
        return MathHelper.floor_float(var2 * 14.0F) + (var1 > 0 ? 1 : 0);
    }
}
