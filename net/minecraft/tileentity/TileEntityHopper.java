package net.minecraft.tileentity;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockHopper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerHopper;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class TileEntityHopper extends TileEntityLockable implements IHopper, ITickable {
    private ItemStack[] inventory = new ItemStack[5];
    private String customName;
    private int transferCooldown = -1;

    @Override
    public void readFromNBT(NBTTagCompound par0) {
        super.readFromNBT(par0);
        NBTTagList var2 = par0.getTagList("Items", 10);
        this.inventory = new ItemStack[this.getSizeInventory()];
        if (par0.hasKey("CustomName", 8)) {
            this.customName = par0.getString("CustomName");
        }

        this.transferCooldown = par0.getInteger("TransferCooldown");

        for (int var3 = 0; var3 < var2.tagCount(); var3++) {
            NBTTagCompound var4 = var2.getCompoundTagAt(var3);
            byte var5 = var4.getByte("Slot");
            if (var5 >= 0 && var5 < this.inventory.length) {
                this.inventory[var5] = ItemStack.loadItemStackFromNBT(var4);
            }
        }
    }

    @Override
    public void writeToNBT(NBTTagCompound par0) {
        super.writeToNBT(par0);
        NBTTagList var2 = new NBTTagList();

        for (int var3 = 0; var3 < this.inventory.length; var3++) {
            if (this.inventory[var3] != null) {
                NBTTagCompound var4 = new NBTTagCompound();
                var4.setByte("Slot", (byte)var3);
                this.inventory[var3].writeToNBT(var4);
                var2.appendTag(var4);
            }
        }

        par0.setTag("Items", var2);
        par0.setInteger("TransferCooldown", this.transferCooldown);
        if (this.hasCustomName()) {
            par0.setString("CustomName", this.customName);
        }
    }

    @Override
    public void markDirty() {
        super.markDirty();
    }

    @Override
    public int getSizeInventory() {
        return this.inventory.length;
    }

    @Override
    public ItemStack getStackInSlot(int par0) {
        return this.inventory[par0];
    }

    @Override
    public ItemStack decrStackSize(int par0, int par1) {
        if (this.inventory[par0] != null) {
            if (this.inventory[par0].stackSize <= par1) {
                ItemStack var4 = this.inventory[par0];
                this.inventory[par0] = null;
                return var4;
            }

            ItemStack var3 = this.inventory[par0].splitStack(par1);
            if (this.inventory[par0].stackSize == 0) {
                this.inventory[par0] = null;
            }

            return var3;
        } else {
            return null;
        }
    }

    @Override
    public ItemStack removeStackFromSlot(int par0) {
        if (this.inventory[par0] != null) {
            ItemStack var2 = this.inventory[par0];
            this.inventory[par0] = null;
            return var2;
        } else {
            return null;
        }
    }

    @Override
    public void setInventorySlotContents(int par0, ItemStack par1) {
        this.inventory[par0] = par1;
        if (par1 != null && par1.stackSize > this.getInventoryStackLimit()) {
            par1.stackSize = this.getInventoryStackLimit();
        }
    }

    @Override
    public String getName() {
        return this.hasCustomName() ? this.customName : "container.hopper";
    }

    @Override
    public boolean hasCustomName() {
        return this.customName != null && this.customName.length() > 0;
    }

    public void setCustomName(String par0) {
        this.customName = par0;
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
    public void update() {
        if (this.worldObj != null && !this.worldObj.isRemote) {
            this.transferCooldown--;
            if (!this.isOnTransferCooldown()) {
                this.setTransferCooldown(0);
                this.updateHopper();
            }
        }
    }

    public boolean updateHopper() {
        if (this.worldObj != null && !this.worldObj.isRemote) {
            if (!this.isOnTransferCooldown() && BlockHopper.isEnabled(this.getBlockMetadata())) {
                boolean var1 = false;
                if (!this.isEmpty()) {
                    var1 = this.transferItemsOut();
                }

                if (!this.isFull()) {
                    var1 = captureDroppedItems(this) || var1;
                }

                if (var1) {
                    this.setTransferCooldown(8);
                    this.markDirty();
                    return true;
                }
            }

            return false;
        } else {
            return false;
        }
    }

    private boolean isEmpty() {
        for (ItemStack var4 : this.inventory) {
            if (var4 != null) {
                return false;
            }
        }

        return true;
    }

    private boolean isFull() {
        for (ItemStack var4 : this.inventory) {
            if (var4 == null || var4.stackSize != var4.getMaxStackSize()) {
                return false;
            }
        }

        return true;
    }

    private boolean transferItemsOut() {
        IInventory var1 = this.getInventoryForHopperTransfer();
        if (var1 == null) {
            return false;
        }

        EnumFacing var2 = BlockHopper.getFacing(this.getBlockMetadata()).getOpposite();
        if (this.isInventoryFull(var1, var2)) {
            return false;
        }

        for (int var3 = 0; var3 < this.getSizeInventory(); var3++) {
            if (this.getStackInSlot(var3) != null) {
                ItemStack var4 = this.getStackInSlot(var3).copy();
                ItemStack var5 = putStackInInventoryAllSlots(var1, this.decrStackSize(var3, 1), var2);
                if (var5 == null || var5.stackSize == 0) {
                    var1.markDirty();
                    return true;
                }

                this.setInventorySlotContents(var3, var4);
            }
        }

        return false;
    }

    private boolean isInventoryFull(IInventory par0, EnumFacing par1) {
        if (par0 instanceof ISidedInventory) {
            ISidedInventory var3 = (ISidedInventory)par0;
            int[] var4 = var3.getSlotsForFace(par1);

            for (int var5 = 0; var5 < var4.length; var5++) {
                ItemStack var6 = var3.getStackInSlot(var4[var5]);
                if (var6 == null || var6.stackSize != var6.getMaxStackSize()) {
                    return false;
                }
            }
        } else {
            int var7 = par0.getSizeInventory();

            for (int var8 = 0; var8 < var7; var8++) {
                ItemStack var9 = par0.getStackInSlot(var8);
                if (var9 == null || var9.stackSize != var9.getMaxStackSize()) {
                    return false;
                }
            }
        }

        return true;
    }

    private static boolean isInventoryEmpty(IInventory par0, EnumFacing par1) {
        if (par0 instanceof ISidedInventory) {
            ISidedInventory var2 = (ISidedInventory)par0;
            int[] var3 = var2.getSlotsForFace(par1);

            for (int var4 = 0; var4 < var3.length; var4++) {
                if (var2.getStackInSlot(var3[var4]) != null) {
                    return false;
                }
            }
        } else {
            int var5 = par0.getSizeInventory();

            for (int var6 = 0; var6 < var5; var6++) {
                if (par0.getStackInSlot(var6) != null) {
                    return false;
                }
            }
        }

        return true;
    }

    public static boolean captureDroppedItems(IHopper par0) {
        IInventory var1 = getHopperInventory(par0);
        if (var1 != null) {
            EnumFacing var2 = EnumFacing.DOWN;
            if (isInventoryEmpty(var1, var2)) {
                return false;
            }

            if (var1 instanceof ISidedInventory) {
                ISidedInventory var3 = (ISidedInventory)var1;
                int[] var4 = var3.getSlotsForFace(var2);

                for (int var5 = 0; var5 < var4.length; var5++) {
                    if (pullItemFromSlot(par0, var1, var4[var5], var2)) {
                        return true;
                    }
                }
            } else {
                int var7 = var1.getSizeInventory();

                for (int var9 = 0; var9 < var7; var9++) {
                    if (pullItemFromSlot(par0, var1, var9, var2)) {
                        return true;
                    }
                }
            }
        } else {
            for (EntityItem var8 : func_181556_a(par0.getWorld(), par0.getXPos(), par0.getYPos() + 1.0, par0.getZPos())) {
                if (putDropInInventoryAllSlots(par0, var8)) {
                    return true;
                }
            }
        }

        return false;
    }

    private static boolean pullItemFromSlot(IHopper par0, IInventory par1, int par2, EnumFacing par3) {
        ItemStack var4 = par1.getStackInSlot(par2);
        if (var4 != null && canExtractItemFromSlot(par1, var4, par2, par3)) {
            ItemStack var5 = var4.copy();
            ItemStack var6 = putStackInInventoryAllSlots(par0, par1.decrStackSize(par2, 1), (EnumFacing)null);
            if (var6 == null || var6.stackSize == 0) {
                par1.markDirty();
                return true;
            }

            par1.setInventorySlotContents(par2, var5);
        }

        return false;
    }

    public static boolean putDropInInventoryAllSlots(IInventory par0, EntityItem par1) {
        boolean var2 = false;
        if (par1 == null) {
            return false;
        }

        ItemStack var3 = par1.getEntityItem().copy();
        ItemStack var4 = putStackInInventoryAllSlots(par0, var3, (EnumFacing)null);
        if (var4 != null && var4.stackSize != 0) {
            par1.setEntityItemStack(var4);
        } else {
            var2 = true;
            par1.setDead();
        }

        return var2;
    }

    public static ItemStack putStackInInventoryAllSlots(IInventory par0, ItemStack par1, EnumFacing par2) {
        if (par0 instanceof ISidedInventory && par2 != null) {
            ISidedInventory var6 = (ISidedInventory)par0;
            int[] var7 = var6.getSlotsForFace(par2);

            for (int var5 = 0; var5 < var7.length && par1 != null && par1.stackSize > 0; var5++) {
                par1 = insertStack(par0, par1, var7[var5], par2);
            }
        } else {
            int var3 = par0.getSizeInventory();

            for (int var4 = 0; var4 < var3 && par1 != null && par1.stackSize > 0; var4++) {
                par1 = insertStack(par0, par1, var4, par2);
            }
        }

        if (par1 != null && par1.stackSize == 0) {
            par1 = null;
        }

        return par1;
    }

    private static boolean canInsertItemInSlot(IInventory par0, ItemStack par1, int par2, EnumFacing par3) {
        return !par0.isItemValidForSlot(par2, par1)
            ? false
            : !(par0 instanceof ISidedInventory) || ((ISidedInventory)par0).canInsertItem(par2, par1, par3);
    }

    private static boolean canExtractItemFromSlot(IInventory par0, ItemStack par1, int par2, EnumFacing par3) {
        return !(par0 instanceof ISidedInventory) || ((ISidedInventory)par0).canExtractItem(par2, par1, par3);
    }

    private static ItemStack insertStack(IInventory par0, ItemStack par1, int par2, EnumFacing par3) {
        ItemStack var4 = par0.getStackInSlot(par2);
        if (canInsertItemInSlot(par0, par1, par2, par3)) {
            boolean var5 = false;
            if (var4 == null) {
                par0.setInventorySlotContents(par2, par1);
                par1 = null;
                var5 = true;
            } else if (canCombine(var4, par1)) {
                int var6 = par1.getMaxStackSize() - var4.stackSize;
                int var7 = Math.min(par1.stackSize, var6);
                par1.stackSize -= var7;
                var4.stackSize += var7;
                var5 = var7 > 0;
            }

            if (var5) {
                if (par0 instanceof TileEntityHopper) {
                    TileEntityHopper var8 = (TileEntityHopper)par0;
                    if (var8.mayTransfer()) {
                        var8.setTransferCooldown(8);
                    }

                    par0.markDirty();
                }

                par0.markDirty();
            }
        }

        return par1;
    }

    private IInventory getInventoryForHopperTransfer() {
        EnumFacing var1 = BlockHopper.getFacing(this.getBlockMetadata());
        return getInventoryAtPosition(
            this.getWorld(),
            this.pos.getX() + var1.getFrontOffsetX(),
            this.pos.getY() + var1.getFrontOffsetY(),
            this.pos.getZ() + var1.getFrontOffsetZ()
        );
    }

    public static IInventory getHopperInventory(IHopper par0) {
        return getInventoryAtPosition(par0.getWorld(), par0.getXPos(), par0.getYPos() + 1.0, par0.getZPos());
    }

    public static List<EntityItem> func_181556_a(World par0, double par1, double par2, double par3) {
        return par0.getEntitiesWithinAABB(
            EntityItem.class,
            new AxisAlignedBB(par1 - 0.5, par3 - 0.5, par3 - 0.5, par1 + 0.5, par3 + 0.5, par3 + 0.5),
            EntitySelectors.selectAnything
        );
    }

    public static IInventory getInventoryAtPosition(World par0, double par1, double par2, double par3) {
        IInventory var7 = null;
        int var8 = MathHelper.floor_double(par1);
        int var9 = MathHelper.floor_double(par3);
        int var10 = MathHelper.floor_double(par3);
        BlockPos var11 = new BlockPos(var8, var9, var10);
        Block var12 = par0.getBlockState(var11).getBlock();
        if (var12.hasTileEntity()) {
            TileEntity var13 = par0.getTileEntity(var11);
            if (var13 instanceof IInventory) {
                var7 = (IInventory)var13;
                if (var7 instanceof TileEntityChest && var12 instanceof BlockChest) {
                    var7 = ((BlockChest)var12).getLockableContainer(par0, var11);
                }
            }
        }

        if (var7 == null) {
            List var14 = par0.getEntitiesInAABBexcluding(
                (Entity)null,
                new AxisAlignedBB(par1 - 0.5, par3 - 0.5, par3 - 0.5, par1 + 0.5, par3 + 0.5, par3 + 0.5),
                EntitySelectors.selectInventories
            );
            if (var14.size() > 0) {
                var7 = (IInventory)var14.get(par0.rand.nextInt(var14.size()));
            }
        }

        return var7;
    }

    private static boolean canCombine(ItemStack par0, ItemStack par1) {
        return par0.getItem() != par1.getItem()
            ? false
            : (
                par0.getMetadata() != par1.getMetadata()
                    ? false
                    : (par0.stackSize > par0.getMaxStackSize() ? false : ItemStack.areItemStackTagsEqual(par0, par1))
            );
    }

    @Override
    public double getXPos() {
        return this.pos.getX() + 0.5;
    }

    @Override
    public double getYPos() {
        return this.pos.getY() + 0.5;
    }

    @Override
    public double getZPos() {
        return this.pos.getZ() + 0.5;
    }

    public void setTransferCooldown(int par0) {
        this.transferCooldown = par0;
    }

    public boolean isOnTransferCooldown() {
        return this.transferCooldown > 0;
    }

    public boolean mayTransfer() {
        return this.transferCooldown <= 1;
    }

    @Override
    public String getGuiID() {
        return "minecraft:hopper";
    }

    @Override
    public Container createContainer(InventoryPlayer par0, EntityPlayer par1) {
        return new ContainerHopper(par0, this, par1);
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
        for (int var1 = 0; var1 < this.inventory.length; var1++) {
            this.inventory[var1] = null;
        }
    }
}
