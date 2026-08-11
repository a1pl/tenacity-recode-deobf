package net.minecraft.inventory;

import java.util.Map;
import net.minecraft.block.BlockAnvil;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ContainerRepair extends Container {
    private static final Logger logger = LogManager.getLogger();
    private IInventory outputSlot = new InventoryCraftResult();
    private IInventory inputSlots = new InventoryBasic("Repair", true, 2) {
        @Override
        public void markDirty() {
            super.markDirty();
            ContainerRepair.this.onCraftMatrixChanged(this);
        }
    };
    private World theWorld;
    private BlockPos selfPosition;
    public int maximumCost;
    private int materialCost;
    private String repairedItemName;
    private final EntityPlayer thePlayer;

    public ContainerRepair(InventoryPlayer par0, World par1, EntityPlayer par2) {
        this(par0, par1, BlockPos.ORIGIN, par2);
    }

    public ContainerRepair(InventoryPlayer par0, World par1, BlockPos par2, EntityPlayer par3) {
        this.selfPosition = par2;
        this.theWorld = par1;
        this.thePlayer = par3;
        this.addSlotToContainer(new Slot(this.inputSlots, 0, 27, 47));
        this.addSlotToContainer(new Slot(this.inputSlots, 1, 76, 47));
        this.addSlotToContainer(
            new Slot(this.outputSlot, 2, 134, 47) {
                @Override
                public boolean isItemValid(ItemStack par0) {
                    return false;
                }

                @Override
                public boolean canTakeStack(EntityPlayer par0) {
                    return (
                            par0.capabilities.isCreativeMode
                                || par0.experienceLevel >= ContainerRepair.this.maximumCost
                        )
                        && ContainerRepair.this.maximumCost > 0
                        && this.getHasStack();
                }

                @Override
                public void onPickupFromSlot(EntityPlayer par0, ItemStack par1) {
                    if (!par0.capabilities.isCreativeMode) {
                        par0.addExperienceLevel(-ContainerRepair.this.maximumCost);
                    }

                    ContainerRepair.this.inputSlots.setInventorySlotContents(0, (ItemStack)null);
                    if (ContainerRepair.this.materialCost > 0) {
                        ItemStack var3 = ContainerRepair.this.inputSlots.getStackInSlot(1);
                        if (var3 != null && var3.stackSize > ContainerRepair.this.materialCost) {
                            var3.stackSize = var3.stackSize - ContainerRepair.this.materialCost;
                            ContainerRepair.this.inputSlots.setInventorySlotContents(1, var3);
                        } else {
                            ContainerRepair.this.inputSlots.setInventorySlotContents(1, (ItemStack)null);
                        }
                    } else {
                        ContainerRepair.this.inputSlots.setInventorySlotContents(1, (ItemStack)null);
                    }

                    ContainerRepair.this.maximumCost = 0;
                    IBlockState var5 = par1.getBlockState(par2);
                    if (!par0.capabilities.isCreativeMode
                        && !par1.isRemote
                        && var5.getBlock() == Blocks.anvil
                        && par0.getRNG().nextFloat() < 0.12F) {
                        int var4 = var5.getValue(BlockAnvil.DAMAGE);
                        if (++var4 > 2) {
                            par1.setBlockToAir(par2);
                            par1.playAuxSFX(1020, par2, 0);
                        } else {
                            par1.setBlockState(par2, var5.withProperty(BlockAnvil.DAMAGE, var4), 2);
                            par1.playAuxSFX(1021, par2, 0);
                        }
                    } else if (!par1.isRemote) {
                        par1.playAuxSFX(1021, par2, 0);
                    }
                }
            }
        );

        for (int var5 = 0; var5 < 3; var5++) {
            for (int var6 = 0; var6 < 9; var6++) {
                this.addSlotToContainer(new Slot(par0, var6 + var5 * 9 + 9, 8 + var6 * 18, 84 + var5 * 18));
            }
        }

        for (int var7 = 0; var7 < 9; var7++) {
            this.addSlotToContainer(new Slot(par0, var7, 8 + var7 * 18, 142));
        }
    }

    @Override
    public void onCraftMatrixChanged(IInventory par0) {
        super.onCraftMatrixChanged(par0);
        if (par0 == this.inputSlots) {
            this.updateRepairOutput();
        }
    }

    public void updateRepairOutput() {
        boolean var1 = false;
        boolean var2 = true;
        boolean var3 = true;
        boolean var4 = true;
        byte var5 = 2;
        boolean var6 = true;
        boolean var7 = true;
        ItemStack var8 = this.inputSlots.getStackInSlot(0);
        this.maximumCost = 1;
        int var9 = 0;
        int var10 = 0;
        byte var11 = 0;
        if (var8 == null) {
            this.outputSlot.setInventorySlotContents(0, (ItemStack)null);
            this.maximumCost = 0;
        } else {
            ItemStack var12 = var8.copy();
            ItemStack var13 = this.inputSlots.getStackInSlot(1);
            Map var14 = EnchantmentHelper.getEnchantments(var12);
            boolean var15 = false;
            var10 = var10 + var8.getRepairCost() + (var13 == null ? 0 : var13.getRepairCost());
            this.materialCost = 0;
            if (var13 != null) {
                var15 = var13.getItem() == Items.enchanted_book
                    && Items.enchanted_book.getEnchantments(var13).tagCount() > 0;
                if (var12.isItemStackDamageable() && var12.getItem().getIsRepairable(var8, var13)) {
                    int var29 = Math.min(var12.getItemDamage(), var12.getMaxDamage() / 4);
                    if (var29 <= 0) {
                        this.outputSlot.setInventorySlotContents(0, (ItemStack)null);
                        this.maximumCost = 0;
                        return;
                    }

                    int var33;
                    for (var33 = 0; var29 > 0 && var33 < var13.stackSize; var33++) {
                        int var35 = var12.getItemDamage() - var29;
                        var12.setItemDamage(var35);
                        var9++;
                        var29 = Math.min(var12.getItemDamage(), var12.getMaxDamage() / 4);
                    }

                    this.materialCost = var33;
                } else {
                    if (!var15 && (var12.getItem() != var13.getItem() || !var12.isItemStackDamageable())) {
                        this.outputSlot.setInventorySlotContents(0, (ItemStack)null);
                        this.maximumCost = 0;
                        return;
                    }

                    if (var12.isItemStackDamageable() && !var15) {
                        int var16 = var8.getMaxDamage() - var8.getItemDamage();
                        int var17 = var13.getMaxDamage() - var13.getItemDamage();
                        int var18 = var17 + var12.getMaxDamage() * 12 / 100;
                        int var19 = var16 + var18;
                        int var20 = var12.getMaxDamage() - var19;
                        if (var20 < 0) {
                            var20 = 0;
                        }

                        if (var20 < var12.getMetadata()) {
                            var12.setItemDamage(var20);
                            var9 += 2;
                        }
                    }

                    Map var28 = EnchantmentHelper.getEnchantments(var13);

                    for (int var34 : var28.keySet()) {
                        Enchantment var36 = Enchantment.getEnchantmentById(var34);
                        if (var36 != null) {
                            int var37 = var14.containsKey(var34) ? (Integer)var14.get(var34) : 0;
                            int var21 = (Integer)var28.get(var34);
                            int var22;
                            if (var37 == var21) {
                                var22 = ++var21;
                            } else {
                                var22 = Math.max(var21, var37);
                            }

                            var21 = var22;
                            boolean var23 = var36.canApply(var8);
                            if (this.thePlayer.capabilities.isCreativeMode || var8.getItem() == Items.enchanted_book) {
                                var23 = true;
                            }

                            for (int var25 : var14.keySet()) {
                                if (var25 != var34 && !var36.canApplyTogether(Enchantment.getEnchantmentById(var25))) {
                                    var23 = false;
                                    var9++;
                                }
                            }

                            if (var23) {
                                if (var21 > var36.getMaxLevel()) {
                                    var21 = var36.getMaxLevel();
                                }

                                var14.put(var34, var21);
                                int var40 = 0;
                                switch (var36.getWeight()) {
                                    case 1:
                                        var40 = 8;
                                        break;
                                    case 2:
                                        var40 = 4;
                                    case 3:
                                    case 4:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    default:
                                        break;
                                    case 5:
                                        var40 = 2;
                                        break;
                                    case 10:
                                        var40 = 1;
                                }

                                if (var15) {
                                    var40 = Math.max(1, var40 / 2);
                                }

                                var9 += var40 * var21;
                            }
                        }
                    }
                }
            }

            if (StringUtils.isBlank(this.repairedItemName)) {
                if (var8.hasDisplayName()) {
                    var11 = 1;
                    var9 += var11;
                    var12.clearCustomName();
                }
            } else if (!this.repairedItemName.equals(var8.getDisplayName())) {
                var11 = 1;
                var9 += var11;
                var12.setStackDisplayName(this.repairedItemName);
            }

            this.maximumCost = var10 + var9;
            if (var9 <= 0) {
                var12 = null;
            }

            if (var11 == var9 && var11 > 0 && this.maximumCost >= 40) {
                this.maximumCost = 39;
            }

            if (this.maximumCost >= 40 && !this.thePlayer.capabilities.isCreativeMode) {
                var12 = null;
            }

            if (var12 != null) {
                int var30 = var12.getRepairCost();
                if (var13 != null && var30 < var13.getRepairCost()) {
                    var30 = var13.getRepairCost();
                }

                var30 = var30 * 2 + 1;
                var12.setRepairCost(var30);
                EnchantmentHelper.setEnchantments(var14, var12);
            }

            this.outputSlot.setInventorySlotContents(0, var12);
            this.detectAndSendChanges();
        }
    }

    @Override
    public void onCraftGuiOpened(ICrafting par0) {
        super.onCraftGuiOpened(par0);
        par0.sendProgressBarUpdate(this, 0, this.maximumCost);
    }

    @Override
    public void updateProgressBar(int par0, int par1) {
        if (par0 == 0) {
            this.maximumCost = par1;
        }
    }

    @Override
    public void onContainerClosed(EntityPlayer par0) {
        super.onContainerClosed(par0);
        if (!this.theWorld.isRemote) {
            for (int var2 = 0; var2 < this.inputSlots.getSizeInventory(); var2++) {
                ItemStack var3 = this.inputSlots.removeStackFromSlot(var2);
                if (var3 != null) {
                    par0.dropPlayerItemWithRandomChoice(var3, false);
                }
            }
        }
    }

    @Override
    public boolean canInteractWith(EntityPlayer par0) {
        return this.theWorld.getBlockState(this.selfPosition).getBlock() != Blocks.anvil
            ? false
            : par0.getDistanceSq(
                    this.selfPosition.getX() + 0.5, this.selfPosition.getY() + 0.5, this.selfPosition.getZ() + 0.5
                )
                <= 64.0;
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer par0, int par1) {
        ItemStack var3 = null;
        Slot var4 = this.inventorySlots.get(par1);
        if (var4 != null && var4.getHasStack()) {
            ItemStack var5 = var4.getStack();
            var3 = var5.copy();
            if (par1 == 2) {
                if (!this.mergeItemStack(var5, 3, 39, true)) {
                    return null;
                }

                var4.onSlotChange(var5, var3);
            } else if (par1 != 0 && par1 != 1) {
                if (par1 >= 3 && par1 < 39 && !this.mergeItemStack(var5, 0, 2, false)) {
                    return null;
                }
            } else if (!this.mergeItemStack(var5, 3, 39, false)) {
                return null;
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

    public void updateItemName(String par0) {
        this.repairedItemName = par0;
        if (this.getSlot(2).getHasStack()) {
            ItemStack var2 = this.getSlot(2).getStack();
            if (StringUtils.isBlank(par0)) {
                var2.clearCustomName();
            } else {
                var2.setStackDisplayName(this.repairedItemName);
            }
        }

        this.updateRepairOutput();
    }
}
