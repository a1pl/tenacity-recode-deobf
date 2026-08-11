package net.minecraft.inventory;

import java.util.List;
import java.util.Random;
import net.minecraft.enchantment.EnchantmentData;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class ContainerEnchantment extends Container {
    public IInventory tableInventory = new InventoryBasic("Enchant", true, 2) {
        @Override
        public int getInventoryStackLimit() {
            return 64;
        }

        @Override
        public void markDirty() {
            super.markDirty();
            ContainerEnchantment.this.onCraftMatrixChanged(this);
        }
    };
    private World worldPointer;
    private BlockPos position;
    private Random rand = new Random();
    public int xpSeed;
    public int[] enchantLevels = new int[3];
    public int[] enchantmentIds = new int[]{-1, -1, -1};

    public ContainerEnchantment(InventoryPlayer par0, World par1) {
        this(par0, par1, BlockPos.ORIGIN);
    }

    public ContainerEnchantment(InventoryPlayer par0, World par1, BlockPos par2) {
        this.worldPointer = par1;
        this.position = par2;
        this.xpSeed = par0.player.getXPSeed();
        this.addSlotToContainer(new Slot(this.tableInventory, 0, 15, 47) {
            @Override
            public boolean isItemValid(ItemStack par0) {
                return true;
            }

            @Override
            public int getSlotStackLimit() {
                return 1;
            }
        });
        this.addSlotToContainer(new Slot(this.tableInventory, 1, 35, 47) {
            @Override
            public boolean isItemValid(ItemStack par0) {
                return par0.getItem() == Items.dye && EnumDyeColor.byDyeDamage(par0.getMetadata()) == EnumDyeColor.BLUE;
            }
        });

        for (int var4 = 0; var4 < 3; var4++) {
            for (int var5 = 0; var5 < 9; var5++) {
                this.addSlotToContainer(new Slot(par0, var5 + var4 * 9 + 9, 8 + var5 * 18, 84 + var4 * 18));
            }
        }

        for (int var6 = 0; var6 < 9; var6++) {
            this.addSlotToContainer(new Slot(par0, var6, 8 + var6 * 18, 142));
        }
    }

    @Override
    public void onCraftGuiOpened(ICrafting par0) {
        super.onCraftGuiOpened(par0);
        par0.sendProgressBarUpdate(this, 0, this.enchantLevels[0]);
        par0.sendProgressBarUpdate(this, 1, this.enchantLevels[1]);
        par0.sendProgressBarUpdate(this, 2, this.enchantLevels[2]);
        par0.sendProgressBarUpdate(this, 3, this.xpSeed & -16);
        par0.sendProgressBarUpdate(this, 4, this.enchantmentIds[0]);
        par0.sendProgressBarUpdate(this, 5, this.enchantmentIds[1]);
        par0.sendProgressBarUpdate(this, 6, this.enchantmentIds[2]);
    }

    @Override
    public void detectAndSendChanges() {
        super.detectAndSendChanges();

        for (int var1 = 0; var1 < this.crafters.size(); var1++) {
            ICrafting var2 = this.crafters.get(var1);
            var2.sendProgressBarUpdate(this, 0, this.enchantLevels[0]);
            var2.sendProgressBarUpdate(this, 1, this.enchantLevels[1]);
            var2.sendProgressBarUpdate(this, 2, this.enchantLevels[2]);
            var2.sendProgressBarUpdate(this, 3, this.xpSeed & -16);
            var2.sendProgressBarUpdate(this, 4, this.enchantmentIds[0]);
            var2.sendProgressBarUpdate(this, 5, this.enchantmentIds[1]);
            var2.sendProgressBarUpdate(this, 6, this.enchantmentIds[2]);
        }
    }

    @Override
    public void updateProgressBar(int par0, int par1) {
        if (par0 >= 0 && par0 <= 2) {
            this.enchantLevels[par0] = par1;
        } else if (par0 == 3) {
            this.xpSeed = par1;
        } else if (par0 >= 4 && par0 <= 6) {
            this.enchantmentIds[par0 - 4] = par1;
        } else {
            super.updateProgressBar(par0, par1);
        }
    }

    @Override
    public void onCraftMatrixChanged(IInventory par0) {
        if (par0 == this.tableInventory) {
            ItemStack var2 = par0.getStackInSlot(0);
            if (var2 != null && var2.isItemEnchantable()) {
                if (!this.worldPointer.isRemote) {
                    int var7 = 0;

                    for (int var4 = -1; var4 <= 1; var4++) {
                        for (int var5 = -1; var5 <= 1; var5++) {
                            if ((var4 != 0 || var5 != 0)
                                && this.worldPointer.isAirBlock(this.position.add(var5, 0, var4))
                                && this.worldPointer.isAirBlock(this.position.add(var5, 1, var4))) {
                                if (this.worldPointer
                                        .getBlockState(this.position.add(var5 * 2, 0, var4 * 2))
                                        .getBlock()
                                    == Blocks.bookshelf) {
                                    var7++;
                                }

                                if (this.worldPointer
                                        .getBlockState(this.position.add(var5 * 2, 1, var4 * 2))
                                        .getBlock()
                                    == Blocks.bookshelf) {
                                    var7++;
                                }

                                if (var5 != 0 && var4 != 0) {
                                    if (this.worldPointer
                                            .getBlockState(this.position.add(var5 * 2, 0, var4))
                                            .getBlock()
                                        == Blocks.bookshelf) {
                                        var7++;
                                    }

                                    if (this.worldPointer
                                            .getBlockState(this.position.add(var5 * 2, 1, var4))
                                            .getBlock()
                                        == Blocks.bookshelf) {
                                        var7++;
                                    }

                                    if (this.worldPointer
                                            .getBlockState(this.position.add(var5, 0, var4 * 2))
                                            .getBlock()
                                        == Blocks.bookshelf) {
                                        var7++;
                                    }

                                    if (this.worldPointer
                                            .getBlockState(this.position.add(var5, 1, var4 * 2))
                                            .getBlock()
                                        == Blocks.bookshelf) {
                                        var7++;
                                    }
                                }
                            }
                        }
                    }

                    this.rand.setSeed(this.xpSeed);

                    for (int var8 = 0; var8 < 3; var8++) {
                        this.enchantLevels[var8] = EnchantmentHelper.calcItemStackEnchantability(
                            this.rand, var8, var7, var2
                        );
                        this.enchantmentIds[var8] = -1;
                        if (this.enchantLevels[var8] < var8 + 1) {
                            this.enchantLevels[var8] = 0;
                        }
                    }

                    for (int var9 = 0; var9 < 3; var9++) {
                        if (this.enchantLevels[var9] > 0) {
                            List var10 = this.func_178148_a(var2, var9, this.enchantLevels[var9]);
                            if (var10 != null && !var10.isEmpty()) {
                                EnchantmentData var6 = (EnchantmentData)var10.get(this.rand.nextInt(var10.size()));
                                this.enchantmentIds[var9] = var6.enchantmentobj.effectId | var6.enchantmentLevel << 8;
                            }
                        }
                    }

                    this.detectAndSendChanges();
                }
            } else {
                for (int var3 = 0; var3 < 3; var3++) {
                    this.enchantLevels[var3] = 0;
                    this.enchantmentIds[var3] = -1;
                }
            }
        }
    }

    @Override
    public boolean enchantItem(EntityPlayer par0, int par1) {
        ItemStack var3 = this.tableInventory.getStackInSlot(0);
        ItemStack var4 = this.tableInventory.getStackInSlot(1);
        int var5 = par1 + 1;
        if ((var4 == null || var4.stackSize < var5) && !par0.capabilities.isCreativeMode) {
            return false;
        }

        if (this.enchantLevels[par1] > 0
            && var3 != null
            && (
                par0.experienceLevel >= var5 && par0.experienceLevel >= this.enchantLevels[par1]
                    || par0.capabilities.isCreativeMode
            )) {
            if (!this.worldPointer.isRemote) {
                List var6 = this.func_178148_a(var3, par1, this.enchantLevels[par1]);
                boolean var7 = var3.getItem() == Items.book;
                if (var6 != null) {
                    par0.removeExperienceLevel(var5);
                    if (var7) {
                        var3.setItem(Items.enchanted_book);
                    }

                    for (int var8 = 0; var8 < var6.size(); var8++) {
                        EnchantmentData var9 = (EnchantmentData)var6.get(var8);
                        if (var7) {
                            Items.enchanted_book.addEnchantment(var3, var9);
                        } else {
                            var3.addEnchantment(var9.enchantmentobj, var9.enchantmentLevel);
                        }
                    }

                    if (!par0.capabilities.isCreativeMode) {
                        var4.stackSize -= var5;
                        if (var4.stackSize <= 0) {
                            this.tableInventory.setInventorySlotContents(1, (ItemStack)null);
                        }
                    }

                    par0.triggerAchievement(StatList.field_181739_W);
                    this.tableInventory.markDirty();
                    this.xpSeed = par0.getXPSeed();
                    this.onCraftMatrixChanged(this.tableInventory);
                }
            }

            return true;
        } else {
            return false;
        }
    }

    private List<EnchantmentData> func_178148_a(ItemStack par0, int par1, int par2) {
        this.rand.setSeed(this.xpSeed + par1);
        List var4 = EnchantmentHelper.buildEnchantmentList(this.rand, par0, par2);
        if (par0.getItem() == Items.book && var4 != null && var4.size() > 1) {
            var4.remove(this.rand.nextInt(var4.size()));
        }

        return var4;
    }

    public int getLapisAmount() {
        ItemStack var1 = this.tableInventory.getStackInSlot(1);
        return var1 == null ? 0 : var1.stackSize;
    }

    @Override
    public void onContainerClosed(EntityPlayer par0) {
        super.onContainerClosed(par0);
        if (!this.worldPointer.isRemote) {
            for (int var2 = 0; var2 < this.tableInventory.getSizeInventory(); var2++) {
                ItemStack var3 = this.tableInventory.removeStackFromSlot(var2);
                if (var3 != null) {
                    par0.dropPlayerItemWithRandomChoice(var3, false);
                }
            }
        }
    }

    @Override
    public boolean canInteractWith(EntityPlayer par0) {
        return this.worldPointer.getBlockState(this.position).getBlock() != Blocks.enchanting_table
            ? false
            : par0.getDistanceSq(this.position.getX() + 0.5, this.position.getY() + 0.5, this.position.getZ() + 0.5)
                <= 64.0;
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer par0, int par1) {
        ItemStack var3 = null;
        Slot var4 = this.inventorySlots.get(par1);
        if (var4 != null && var4.getHasStack()) {
            ItemStack var5 = var4.getStack();
            var3 = var5.copy();
            if (par1 == 0) {
                if (!this.mergeItemStack(var5, 2, 38, true)) {
                    return null;
                }
            } else if (par1 == 1) {
                if (!this.mergeItemStack(var5, 2, 38, true)) {
                    return null;
                }
            } else if (var5.getItem() == Items.dye && EnumDyeColor.byDyeDamage(var5.getMetadata()) == EnumDyeColor.BLUE
                )
             {
                if (!this.mergeItemStack(var5, 1, 2, true)) {
                    return null;
                }
            } else {
                if (this.inventorySlots.get(0).getHasStack() || !this.inventorySlots.get(0).isItemValid(var5)) {
                    return null;
                }

                if (var5.hasTagCompound() && var5.stackSize == 1) {
                    this.inventorySlots.get(0).putStack(var5.copy());
                    var5.stackSize = 0;
                } else if (var5.stackSize >= 1) {
                    this.inventorySlots.get(0).putStack(new ItemStack(var5.getItem(), 1, var5.getMetadata()));
                    var5.stackSize--;
                }
            }

            if (var5.stackSize == 0) {
                var4.putStack((ItemStack)null);
            } else {
                var4.onSlotChanged();
            }

            if (var5.stackSize == var3.stackSize) {
                return null;
            }

            var4.onPickupFromSlot(par0, var5);
        }

        return var3;
    }
}
