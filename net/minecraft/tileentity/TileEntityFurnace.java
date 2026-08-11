package net.minecraft.tileentity;

import net.minecraft.block.Block;
import net.minecraft.block.BlockFurnace;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerFurnace;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.inventory.SlotFurnaceFuel;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import net.minecraft.util.MathHelper;

public class TileEntityFurnace extends TileEntityLockable implements ITickable, ISidedInventory {
    private static final int[] slotsTop = new int[]{0};
    private static final int[] slotsBottom = new int[]{2, 1};
    private static final int[] slotsSides = new int[]{1};
    private ItemStack[] furnaceItemStacks = new ItemStack[3];
    private int furnaceBurnTime;
    private int currentItemBurnTime;
    private int cookTime;
    private int totalCookTime;
    private String furnaceCustomName;

    @Override
    public int getSizeInventory() {
        return this.furnaceItemStacks.length;
    }

    @Override
    public ItemStack getStackInSlot(int par0) {
        return this.furnaceItemStacks[par0];
    }

    @Override
    public ItemStack decrStackSize(int par0, int par1) {
        if (this.furnaceItemStacks[par0] != null) {
            if (this.furnaceItemStacks[par0].stackSize <= par1) {
                ItemStack var4 = this.furnaceItemStacks[par0];
                this.furnaceItemStacks[par0] = null;
                return var4;
            }

            ItemStack var3 = this.furnaceItemStacks[par0].splitStack(par1);
            if (this.furnaceItemStacks[par0].stackSize == 0) {
                this.furnaceItemStacks[par0] = null;
            }

            return var3;
        } else {
            return null;
        }
    }

    @Override
    public ItemStack removeStackFromSlot(int par0) {
        if (this.furnaceItemStacks[par0] != null) {
            ItemStack var2 = this.furnaceItemStacks[par0];
            this.furnaceItemStacks[par0] = null;
            return var2;
        } else {
            return null;
        }
    }

    @Override
    public void setInventorySlotContents(int par0, ItemStack par1) {
        boolean var3 = par1 != null
            && par1.isItemEqual(this.furnaceItemStacks[par0])
            && ItemStack.areItemStackTagsEqual(par1, this.furnaceItemStacks[par0]);
        this.furnaceItemStacks[par0] = par1;
        if (par1 != null && par1.stackSize > this.getInventoryStackLimit()) {
            par1.stackSize = this.getInventoryStackLimit();
        }

        if (par0 == 0 && !var3) {
            this.totalCookTime = this.getCookTime(par1);
            this.cookTime = 0;
            this.markDirty();
        }
    }

    @Override
    public String getName() {
        return this.hasCustomName() ? this.furnaceCustomName : "container.furnace";
    }

    @Override
    public boolean hasCustomName() {
        return this.furnaceCustomName != null && this.furnaceCustomName.length() > 0;
    }

    public void setCustomInventoryName(String par0) {
        this.furnaceCustomName = par0;
    }

    @Override
    public void readFromNBT(NBTTagCompound par0) {
        super.readFromNBT(par0);
        NBTTagList var2 = par0.getTagList("Items", 10);
        this.furnaceItemStacks = new ItemStack[this.getSizeInventory()];

        for (int var3 = 0; var3 < var2.tagCount(); var3++) {
            NBTTagCompound var4 = var2.getCompoundTagAt(var3);
            byte var5 = var4.getByte("Slot");
            if (var5 >= 0 && var5 < this.furnaceItemStacks.length) {
                this.furnaceItemStacks[var5] = ItemStack.loadItemStackFromNBT(var4);
            }
        }

        this.furnaceBurnTime = par0.getShort("BurnTime");
        this.cookTime = par0.getShort("CookTime");
        this.totalCookTime = par0.getShort("CookTimeTotal");
        this.currentItemBurnTime = getItemBurnTime(this.furnaceItemStacks[1]);
        if (par0.hasKey("CustomName", 8)) {
            this.furnaceCustomName = par0.getString("CustomName");
        }
    }

    @Override
    public void writeToNBT(NBTTagCompound par0) {
        super.writeToNBT(par0);
        par0.setShort("BurnTime", (short)this.furnaceBurnTime);
        par0.setShort("CookTime", (short)this.cookTime);
        par0.setShort("CookTimeTotal", (short)this.totalCookTime);
        NBTTagList var2 = new NBTTagList();

        for (int var3 = 0; var3 < this.furnaceItemStacks.length; var3++) {
            if (this.furnaceItemStacks[var3] != null) {
                NBTTagCompound var4 = new NBTTagCompound();
                var4.setByte("Slot", (byte)var3);
                this.furnaceItemStacks[var3].writeToNBT(var4);
                var2.appendTag(var4);
            }
        }

        par0.setTag("Items", var2);
        if (this.hasCustomName()) {
            par0.setString("CustomName", this.furnaceCustomName);
        }
    }

    @Override
    public int getInventoryStackLimit() {
        return 64;
    }

    public boolean isBurning() {
        return this.furnaceBurnTime > 0;
    }

    public static boolean isBurning(IInventory par0) {
        return par0.getField(0) > 0;
    }

    @Override
    public void update() {
        boolean var1 = this.isBurning();
        boolean var2 = false;
        if (this.isBurning()) {
            this.furnaceBurnTime--;
        }

        if (!this.worldObj.isRemote) {
            if (this.isBurning() || this.furnaceItemStacks[1] != null && this.furnaceItemStacks[0] != null) {
                if (!this.isBurning() && this.canSmelt()) {
                    this.currentItemBurnTime = this.furnaceBurnTime = getItemBurnTime(this.furnaceItemStacks[1]);
                    if (this.isBurning()) {
                        var2 = true;
                        if (this.furnaceItemStacks[1] != null) {
                            this.furnaceItemStacks[1].stackSize--;
                            if (this.furnaceItemStacks[1].stackSize == 0) {
                                Item var3 = this.furnaceItemStacks[1].getItem().getContainerItem();
                                this.furnaceItemStacks[1] = var3 != null ? new ItemStack(var3) : null;
                            }
                        }
                    }
                }

                if (this.isBurning() && this.canSmelt()) {
                    this.cookTime++;
                    if (this.cookTime == this.totalCookTime) {
                        this.cookTime = 0;
                        this.totalCookTime = this.getCookTime(this.furnaceItemStacks[0]);
                        this.smeltItem();
                        var2 = true;
                    }
                } else {
                    this.cookTime = 0;
                }
            } else if (!this.isBurning() && this.cookTime > 0) {
                this.cookTime = MathHelper.clamp_int(this.cookTime - 2, 0, this.totalCookTime);
            }

            if (var1 != this.isBurning()) {
                var2 = true;
                BlockFurnace.setState(this.isBurning(), this.worldObj, this.pos);
            }
        }

        if (var2) {
            this.markDirty();
        }
    }

    public int getCookTime(ItemStack par0) {
        return 200;
    }

    private boolean canSmelt() {
        if (this.furnaceItemStacks[0] == null) {
            return false;
        }

        ItemStack var1 = FurnaceRecipes.instance().getSmeltingResult(this.furnaceItemStacks[0]);
        return var1 == null
            ? false
            : (
                this.furnaceItemStacks[2] == null
                    ? true
                    : (
                        !this.furnaceItemStacks[2].isItemEqual(var1)
                            ? false
                            : (
                                this.furnaceItemStacks[2].stackSize < this.getInventoryStackLimit()
                                        && this.furnaceItemStacks[2].stackSize
                                            < this.furnaceItemStacks[2].getMaxStackSize()
                                    ? true
                                    : this.furnaceItemStacks[2].stackSize < var1.getMaxStackSize()
                            )
                    )
            );
    }

    public void smeltItem() {
        if (this.canSmelt()) {
            ItemStack var1 = FurnaceRecipes.instance().getSmeltingResult(this.furnaceItemStacks[0]);
            if (this.furnaceItemStacks[2] == null) {
                this.furnaceItemStacks[2] = var1.copy();
            } else if (this.furnaceItemStacks[2].getItem() == var1.getItem()) {
                this.furnaceItemStacks[2].stackSize++;
            }

            if (this.furnaceItemStacks[0].getItem() == Item.getItemFromBlock(Blocks.sponge)
                && this.furnaceItemStacks[0].getMetadata() == 1
                && this.furnaceItemStacks[1] != null
                && this.furnaceItemStacks[1].getItem() == Items.bucket) {
                this.furnaceItemStacks[1] = new ItemStack(Items.water_bucket);
            }

            this.furnaceItemStacks[0].stackSize--;
            if (this.furnaceItemStacks[0].stackSize <= 0) {
                this.furnaceItemStacks[0] = null;
            }
        }
    }

    public static int getItemBurnTime(ItemStack par0) {
        if (par0 == null) {
            return 0;
        }

        Item var1 = par0.getItem();
        if (var1 instanceof ItemBlock && Block.getBlockFromItem(var1) != Blocks.air) {
            Block var2 = Block.getBlockFromItem(var1);
            if (var2 == Blocks.wooden_slab) {
                return 150;
            }

            if (var2.getMaterial() == Material.wood) {
                return 300;
            }

            if (var2 == Blocks.coal_block) {
                return 16000;
            }
        }

        return var1 instanceof ItemTool && ((ItemTool)var1).getToolMaterialName().equals("WOOD")
            ? 200
            : (
                var1 instanceof ItemSword && ((ItemSword)var1).getToolMaterialName().equals("WOOD")
                    ? 200
                    : (
                        var1 instanceof ItemHoe && ((ItemHoe)var1).getMaterialName().equals("WOOD")
                            ? 200
                            : (
                                var1 == Items.stick
                                    ? 100
                                    : (
                                        var1 == Items.coal
                                            ? 1600
                                            : (
                                                var1 == Items.lava_bucket
                                                    ? 20000
                                                    : (
                                                        var1 == Item.getItemFromBlock(Blocks.sapling)
                                                            ? 100
                                                            : (var1 == Items.blaze_rod ? 2400 : 0)
                                                    )
                                            )
                                    )
                            )
                    )
            );
    }

    public static boolean isItemFuel(ItemStack par0) {
        return getItemBurnTime(par0) > 0;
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
        return par0 == 2 ? false : (par0 != 1 ? true : isItemFuel(par1) || SlotFurnaceFuel.isBucket(par1));
    }

    @Override
    public int[] getSlotsForFace(EnumFacing par0) {
        return par0 == EnumFacing.DOWN ? slotsBottom : (par0 == EnumFacing.UP ? slotsTop : slotsSides);
    }

    @Override
    public boolean canInsertItem(int par0, ItemStack par1, EnumFacing par2) {
        return this.isItemValidForSlot(par0, par1);
    }

    @Override
    public boolean canExtractItem(int par0, ItemStack par1, EnumFacing par2) {
        if (par2 == EnumFacing.DOWN && par0 == 1) {
            Item var4 = par1.getItem();
            if (var4 != Items.water_bucket && var4 != Items.bucket) {
                return false;
            }
        }

        return true;
    }

    @Override
    public String getGuiID() {
        return "minecraft:furnace";
    }

    @Override
    public Container createContainer(InventoryPlayer par0, EntityPlayer par1) {
        return new ContainerFurnace(par0, this);
    }

    @Override
    public int getField(int par0) {
        switch (par0) {
            case 0:
                return this.furnaceBurnTime;
            case 1:
                return this.currentItemBurnTime;
            case 2:
                return this.cookTime;
            case 3:
                return this.totalCookTime;
            default:
                return 0;
        }
    }

    @Override
    public void setField(int par0, int par1) {
        switch (par0) {
            case 0:
                this.furnaceBurnTime = par1;
                break;
            case 1:
                this.currentItemBurnTime = par1;
                break;
            case 2:
                this.cookTime = par1;
                break;
            case 3:
                this.totalCookTime = par1;
        }
    }

    @Override
    public int getFieldCount() {
        return 4;
    }

    @Override
    public void clear() {
        for (int var1 = 0; var1 < this.furnaceItemStacks.length; var1++) {
            this.furnaceItemStacks[var1] = null;
        }
    }
}
