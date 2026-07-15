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

   public ContainerRepair(InventoryPlayer var1, World var2, EntityPlayer var3) {
      this(var1, var2, BlockPos.ORIGIN, var3);
   }

   public ContainerRepair(InventoryPlayer var1, final World var2, final BlockPos var3, EntityPlayer var4) {
      this.selfPosition = var3;
      this.theWorld = var2;
      this.thePlayer = var4;
      this.addSlotToContainer(new Slot(this.inputSlots, 0, 27, 47));
      this.addSlotToContainer(new Slot(this.inputSlots, 1, 76, 47));
      this.addSlotToContainer(
         new Slot(this.outputSlot, 2, 134, 47) {
            @Override
            public boolean isItemValid(ItemStack var1) {
               return false;
            }

            @Override
            public boolean canTakeStack(EntityPlayer var1) {
               return (var1.capabilities.isCreativeMode || var1.experienceLevel >= ContainerRepair.this.maximumCost)
                  && ContainerRepair.this.maximumCost > 0
                  && this.getHasStack();
            }

            @Override
            public void onPickupFromSlot(EntityPlayer var1, ItemStack var2x) {
               if (!var1.capabilities.isCreativeMode) {
                  var1.addExperienceLevel(-ContainerRepair.this.maximumCost);
               }

               ContainerRepair.this.inputSlots.setInventorySlotContents(0, (ItemStack)null);
               if (ContainerRepair.this.materialCost > 0) {
                  ItemStack var3x = ContainerRepair.this.inputSlots.getStackInSlot(1);
                  if (var3x != null && var3x.stackSize > ContainerRepair.this.materialCost) {
                     var3x.stackSize = var3x.stackSize - ContainerRepair.this.materialCost;
                     ContainerRepair.this.inputSlots.setInventorySlotContents(1, var3x);
                  } else {
                     ContainerRepair.this.inputSlots.setInventorySlotContents(1, (ItemStack)null);
                  }
               } else {
                  ContainerRepair.this.inputSlots.setInventorySlotContents(1, (ItemStack)null);
               }

               ContainerRepair.this.maximumCost = 0;
               IBlockState var5 = var2.getBlockState(var3);
               if (!var1.capabilities.isCreativeMode && !var2.isRemote && var5.getBlock() == Blocks.anvil && var1.getRNG().nextFloat() < 0.12F) {
                  int var4x = var5.getValue(BlockAnvil.DAMAGE);
                  if (++var4x > 2) {
                     var2.setBlockToAir(var3);
                     var2.playAuxSFX(1020, var3, 0);
                  } else {
                     var2.setBlockState(var3, var5.withProperty(BlockAnvil.DAMAGE, var4x), 2);
                     var2.playAuxSFX(1021, var3, 0);
                  }
               } else if (!var2.isRemote) {
                  var2.playAuxSFX(1021, var3, 0);
               }
            }
         }
      );

      for (int var5 = 0; var5 < 3; var5++) {
         for (int var6 = 0; var6 < 9; var6++) {
            this.addSlotToContainer(new Slot(var1, var6 + var5 * 9 + 9, 8 + var6 * 18, 84 + var5 * 18));
         }
      }

      for (int var7 = 0; var7 < 9; var7++) {
         this.addSlotToContainer(new Slot(var1, var7, 8 + var7 * 18, 142));
      }
   }

   @Override
   public void onCraftMatrixChanged(IInventory var1) {
      super.onCraftMatrixChanged(var1);
      if (var1 == this.inputSlots) {
         this.updateRepairOutput();
      }
   }

   public void updateRepairOutput() {
      ItemStack var8 = this.inputSlots.getStackInSlot(0);
      this.maximumCost = 1;
      int var9 = 0;
      byte var11 = 0;
      if (var8 == null) {
         this.outputSlot.setInventorySlotContents(0, (ItemStack)null);
         this.maximumCost = 0;
      } else {
         ItemStack var12 = var8.copy();
         ItemStack var13 = this.inputSlots.getStackInSlot(1);
         Map var14 = EnchantmentHelper.getEnchantments(var12);
         int var10 = 0 + var8.getRepairCost() + (var13 == null ? 0 : var13.getRepairCost());
         this.materialCost = 0;
         if (var13 != null) {
            boolean var15 = var13.getItem() == Items.enchanted_book && Items.enchanted_book.getEnchantments(var13).tagCount() > 0;
            if (var12.isItemStackDamageable() && var12.getItem().getIsRepairable(var8, var13)) {
               int var27 = Math.min(var12.getItemDamage(), var12.getMaxDamage() / 4);
               if (var27 <= 0) {
                  this.outputSlot.setInventorySlotContents(0, (ItemStack)null);
                  this.maximumCost = 0;
                  return;
               }

               int var31;
               for (var31 = 0; var27 > 0 && var31 < var13.stackSize; var31++) {
                  int var33 = var12.getItemDamage() - var27;
                  var12.setItemDamage(var33);
                  var9++;
                  var27 = Math.min(var12.getItemDamage(), var12.getMaxDamage() / 4);
               }

               this.materialCost = var31;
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

               Map var26 = EnchantmentHelper.getEnchantments(var13);

               for (int var32 : var26.keySet()) {
                  Enchantment var34 = Enchantment.getEnchantmentById(var32);
                  if (var34 != null) {
                     int var35 = var14.containsKey(var32) ? (Integer)var14.get(var32) : 0;
                     int var21 = (Integer)var26.get(var32);
                     int var22;
                     if (var35 == var21) {
                        var22 = ++var21;
                     } else {
                        var22 = Math.max(var21, var35);
                     }

                     var21 = var22;
                     boolean var23 = var34.canApply(var8);
                     if (this.thePlayer.capabilities.isCreativeMode || var8.getItem() == Items.enchanted_book) {
                        var23 = true;
                     }

                     for (int var25 : var14.keySet()) {
                        if (var25 != var32 && !var34.canApplyTogether(Enchantment.getEnchantmentById(var25))) {
                           var23 = false;
                           var9++;
                        }
                     }

                     if (var23) {
                        if (var22 > var34.getMaxLevel()) {
                           var21 = var34.getMaxLevel();
                        }

                        var14.put(var32, var21);
                        int var38 = 0;
                        switch (var34.getWeight()) {
                           case 1:
                              var38 = 8;
                              break;
                           case 2:
                              var38 = 4;
                           case 3:
                           case 4:
                           case 6:
                           case 7:
                           case 8:
                           case 9:
                           default:
                              break;
                           case 5:
                              var38 = 2;
                              break;
                           case 10:
                              var38 = 1;
                        }

                        if (var15) {
                           var38 = Math.max(1, var38 / 2);
                        }

                        var9 += var38 * var21;
                     }
                  }
               }
            }
         }

         if (StringUtils.isBlank(this.repairedItemName)) {
            if (var8.hasDisplayName()) {
               var11 = 1;
               var9++;
               var12.clearCustomName();
            }
         } else if (!this.repairedItemName.equals(var8.getDisplayName())) {
            var11 = 1;
            var9++;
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
            int var28 = var12.getRepairCost();
            if (var13 != null && var28 < var13.getRepairCost()) {
               var28 = var13.getRepairCost();
            }

            var28 = var28 * 2 + 1;
            var12.setRepairCost(var28);
            EnchantmentHelper.setEnchantments(var14, var12);
         }

         this.outputSlot.setInventorySlotContents(0, var12);
         this.detectAndSendChanges();
      }
   }

   @Override
   public void onCraftGuiOpened(ICrafting var1) {
      super.onCraftGuiOpened(var1);
      var1.sendProgressBarUpdate(this, 0, this.maximumCost);
   }

   @Override
   public void updateProgressBar(int var1, int var2) {
      if (var1 == 0) {
         this.maximumCost = var2;
      }
   }

   @Override
   public void onContainerClosed(EntityPlayer var1) {
      super.onContainerClosed(var1);
      if (!this.theWorld.isRemote) {
         for (int var2 = 0; var2 < this.inputSlots.getSizeInventory(); var2++) {
            ItemStack var3 = this.inputSlots.removeStackFromSlot(var2);
            if (var3 != null) {
               var1.dropPlayerItemWithRandomChoice(var3, false);
            }
         }
      }
   }

   @Override
   public boolean canInteractWith(EntityPlayer var1) {
      return this.theWorld.getBlockState(this.selfPosition).getBlock() != Blocks.anvil
         ? false
         : var1.getDistanceSq(this.selfPosition.getX() + 0.5, this.selfPosition.getY() + 0.5, this.selfPosition.getZ() + 0.5) <= 64.0;
   }

   @Override
   public ItemStack transferStackInSlot(EntityPlayer var1, int var2) {
      ItemStack var3 = null;
      Slot var4 = this.inventorySlots.get(var2);
      if (var4 != null && var4.getHasStack()) {
         ItemStack var5 = var4.getStack();
         var3 = var5.copy();
         if (var2 == 2) {
            if (!this.mergeItemStack(var5, 3, 39, true)) {
               return null;
            }

            var4.onSlotChange(var5, var3);
         } else if (var2 != 0 && var2 != 1) {
            if (var2 >= 3 && var2 < 39 && !this.mergeItemStack(var5, 0, 2, false)) {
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

         var4.onPickupFromSlot(var1, var5);
      }

      return var3;
   }

   public void updateItemName(String var1) {
      this.repairedItemName = var1;
      if (this.getSlot(2).getHasStack()) {
         ItemStack var2 = this.getSlot(2).getStack();
         if (StringUtils.isBlank(var1)) {
            var2.clearCustomName();
         } else {
            var2.setStackDisplayName(this.repairedItemName);
         }
      }

      this.updateRepairOutput();
   }
}
