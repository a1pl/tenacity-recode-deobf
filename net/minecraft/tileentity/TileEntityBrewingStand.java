package net.minecraft.tileentity;

import java.util.Arrays;
import java.util.List;
import net.minecraft.block.BlockBrewingStand;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerBrewingStand;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.potion.PotionHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;

public class TileEntityBrewingStand extends TileEntityLockable implements ITickable, ISidedInventory {
    private static final int[] inputSlots = new int[]{3};
    private static final int[] outputSlots = new int[]{0, 1, 2};
    private ItemStack[] brewingItemStacks = new ItemStack[4];
    private int brewTime;
    private boolean[] filledSlots;
    private Item ingredientID;
    private String customName;

    @Override
    public String getName() {
        return this.hasCustomName() ? this.customName : "container.brewing";
    }

    @Override
    public boolean hasCustomName() {
        return this.customName != null && this.customName.length() > 0;
    }

    public void setName(String par0) {
        this.customName = par0;
    }

    @Override
    public int getSizeInventory() {
        return this.brewingItemStacks.length;
    }

    @Override
    public void update() {
        if (this.brewTime > 0) {
            this.brewTime--;
            if (this.brewTime == 0) {
                this.brewPotions();
                this.markDirty();
            } else if (!this.canBrew()) {
                this.brewTime = 0;
                this.markDirty();
            } else if (this.ingredientID != this.brewingItemStacks[3].getItem()) {
                this.brewTime = 0;
                this.markDirty();
            }
        } else if (this.canBrew()) {
            this.brewTime = 400;
            this.ingredientID = this.brewingItemStacks[3].getItem();
        }

        if (!this.worldObj.isRemote) {
            boolean[] var1 = this.func_174902_m();
            if (!Arrays.equals(var1, this.filledSlots)) {
                this.filledSlots = var1;
                IBlockState var2 = this.worldObj.getBlockState(this.getPos());
                if (!(var2.getBlock() instanceof BlockBrewingStand)) {
                    return;
                }

                for (int var3 = 0; var3 < BlockBrewingStand.HAS_BOTTLE.length; var3++) {
                    var2 = var2.withProperty(BlockBrewingStand.HAS_BOTTLE[var3], var1[var3]);
                }

                this.worldObj.setBlockState(this.pos, var2, 2);
            }
        }
    }

    private boolean canBrew() {
        if (this.brewingItemStacks[3] != null && this.brewingItemStacks[3].stackSize > 0) {
            ItemStack var1 = this.brewingItemStacks[3];
            if (!var1.getItem().isPotionIngredient(var1)) {
                return false;
            }

            boolean var2 = false;

            for (int var3 = 0; var3 < 3; var3++) {
                if (this.brewingItemStacks[var3] != null && this.brewingItemStacks[var3].getItem() == Items.potionitem) {
                    int var4 = this.brewingItemStacks[var3].getMetadata();
                    int var5 = this.getPotionResult(var4, var1);
                    if (!ItemPotion.isSplash(var4) && ItemPotion.isSplash(var5)) {
                        var2 = true;
                        break;
                    }

                    List var6 = Items.potionitem.getEffects(var4);
                    List var7 = Items.potionitem.getEffects(var5);
                    if ((var4 <= 0 || var6 != var7)
                        && (var6 == null || !var6.equals(var7) && var7 != null)
                        && var4 != var5) {
                        var2 = true;
                        break;
                    }
                }
            }

            return var2;
        } else {
            return false;
        }
    }

    private void brewPotions() {
        if (this.canBrew()) {
            ItemStack var1 = this.brewingItemStacks[3];

            for (int var2 = 0; var2 < 3; var2++) {
                if (this.brewingItemStacks[var2] != null && this.brewingItemStacks[var2].getItem() == Items.potionitem) {
                    int var3 = this.brewingItemStacks[var2].getMetadata();
                    int var4 = this.getPotionResult(var3, var1);
                    List var5 = Items.potionitem.getEffects(var3);
                    List var6 = Items.potionitem.getEffects(var4);
                    if (var3 > 0 && var5 == var6 || var5 != null && (var5.equals(var6) || var6 == null)) {
                        if (!ItemPotion.isSplash(var3) && ItemPotion.isSplash(var4)) {
                            this.brewingItemStacks[var2].setItemDamage(var4);
                        }
                    } else if (var3 != var4) {
                        this.brewingItemStacks[var2].setItemDamage(var4);
                    }
                }
            }

            if (var1.getItem().hasContainerItem()) {
                this.brewingItemStacks[3] = new ItemStack(var1.getItem().getContainerItem());
            } else {
                this.brewingItemStacks[3].stackSize--;
                if (this.brewingItemStacks[3].stackSize <= 0) {
                    this.brewingItemStacks[3] = null;
                }
            }
        }
    }

    private int getPotionResult(int par0, ItemStack par1) {
        return par1 == null
            ? par0
            : (
                par1.getItem().isPotionIngredient(par1)
                    ? PotionHelper.applyIngredient(par0, par1.getItem().getPotionEffect(par1))
                    : par0
            );
    }

    @Override
    public void readFromNBT(NBTTagCompound par0) {
        super.readFromNBT(par0);
        NBTTagList var2 = par0.getTagList("Items", 10);
        this.brewingItemStacks = new ItemStack[this.getSizeInventory()];

        for (int var3 = 0; var3 < var2.tagCount(); var3++) {
            NBTTagCompound var4 = var2.getCompoundTagAt(var3);
            byte var5 = var4.getByte("Slot");
            if (var5 >= 0 && var5 < this.brewingItemStacks.length) {
                this.brewingItemStacks[var5] = ItemStack.loadItemStackFromNBT(var4);
            }
        }

        this.brewTime = par0.getShort("BrewTime");
        if (par0.hasKey("CustomName", 8)) {
            this.customName = par0.getString("CustomName");
        }
    }

    @Override
    public void writeToNBT(NBTTagCompound par0) {
        super.writeToNBT(par0);
        par0.setShort("BrewTime", (short)this.brewTime);
        NBTTagList var2 = new NBTTagList();

        for (int var3 = 0; var3 < this.brewingItemStacks.length; var3++) {
            if (this.brewingItemStacks[var3] != null) {
                NBTTagCompound var4 = new NBTTagCompound();
                var4.setByte("Slot", (byte)var3);
                this.brewingItemStacks[var3].writeToNBT(var4);
                var2.appendTag(var4);
            }
        }

        par0.setTag("Items", var2);
        if (this.hasCustomName()) {
            par0.setString("CustomName", this.customName);
        }
    }

    @Override
    public ItemStack getStackInSlot(int par0) {
        return par0 >= 0 && par0 < this.brewingItemStacks.length ? this.brewingItemStacks[par0] : null;
    }

    @Override
    public ItemStack decrStackSize(int par0, int par1) {
        if (par0 >= 0 && par0 < this.brewingItemStacks.length) {
            ItemStack var3 = this.brewingItemStacks[par0];
            this.brewingItemStacks[par0] = null;
            return var3;
        } else {
            return null;
        }
    }

    @Override
    public ItemStack removeStackFromSlot(int par0) {
        if (par0 >= 0 && par0 < this.brewingItemStacks.length) {
            ItemStack var2 = this.brewingItemStacks[par0];
            this.brewingItemStacks[par0] = null;
            return var2;
        } else {
            return null;
        }
    }

    @Override
    public void setInventorySlotContents(int par0, ItemStack par1) {
        if (par0 >= 0 && par0 < this.brewingItemStacks.length) {
            this.brewingItemStacks[par0] = par1;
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
        return par0 == 3
            ? par1.getItem().isPotionIngredient(par1)
            : par1.getItem() == Items.potionitem || par1.getItem() == Items.glass_bottle;
    }

    public boolean[] func_174902_m() {
        boolean[] var1 = new boolean[3];

        for (int var2 = 0; var2 < 3; var2++) {
            if (this.brewingItemStacks[var2] != null) {
                var1[var2] = true;
            }
        }

        return var1;
    }

    @Override
    public int[] getSlotsForFace(EnumFacing par0) {
        return par0 == EnumFacing.UP ? inputSlots : outputSlots;
    }

    @Override
    public boolean canInsertItem(int par0, ItemStack par1, EnumFacing par2) {
        return this.isItemValidForSlot(par0, par1);
    }

    @Override
    public boolean canExtractItem(int par0, ItemStack par1, EnumFacing par2) {
        return true;
    }

    @Override
    public String getGuiID() {
        return "minecraft:brewing_stand";
    }

    @Override
    public Container createContainer(InventoryPlayer par0, EntityPlayer par1) {
        return new ContainerBrewingStand(par0, this);
    }

    @Override
    public int getField(int par0) {
        switch (par0) {
            case 0:
                return this.brewTime;
            default:
                return 0;
        }
    }

    @Override
    public void setField(int par0, int par1) {
        switch (par0) {
            case 0:
                this.brewTime = par1;
        }
    }

    @Override
    public int getFieldCount() {
        return 1;
    }

    @Override
    public void clear() {
        for (int var1 = 0; var1 < this.brewingItemStacks.length; var1++) {
            this.brewingItemStacks[var1] = null;
        }
    }
}
