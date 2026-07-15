package net.minecraft.item;

import a.core.util.C325;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class ItemBlock extends Item {
   protected final Block block;

   public ItemBlock(Block var1) {
      this.block = var1;
   }

   public ItemBlock setUnlocalizedName(String var1) {
      super.setUnlocalizedName(var1);
      return this;
   }

   @Override
   public boolean onItemUse(ItemStack var1, EntityPlayer var2, World var3, BlockPos var4, EnumFacing var5, float var6, float var7, float var8) {
      return C325.onItemUse(this, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static boolean setTileEntityNBT(World var0, EntityPlayer var1, BlockPos var2, ItemStack var3) {
      MinecraftServer var4 = MinecraftServer.getServer();
      if (var4 != null && var3.hasTagCompound() && var3.getTagCompound().hasKey("BlockEntityTag", 10)) {
         TileEntity var5 = var0.getTileEntity(var2);
         if (var5 != null) {
            if (!var0.isRemote && var5.func_183000_F() && !var4.getConfigurationManager().canSendCommands(var1.getGameProfile())) {
               return false;
            }

            NBTTagCompound var6 = new NBTTagCompound();
            NBTTagCompound var7 = (NBTTagCompound)var6.copy();
            var5.writeToNBT(var6);
            NBTTagCompound var8 = (NBTTagCompound)var3.getTagCompound().getTag("BlockEntityTag");
            var6.merge(var8);
            var6.setInteger("x", var2.getX());
            var6.setInteger("y", var2.getY());
            var6.setInteger("z", var2.getZ());
            if (!var6.equals(var7)) {
               var5.readFromNBT(var6);
               var5.markDirty();
               return true;
            }
         }
      }

      return false;
   }

   public boolean canPlaceBlockOnSide(World var1, BlockPos var2, EnumFacing var3, EntityPlayer var4, ItemStack var5) {
      Block var6 = var1.getBlockState(var2).getBlock();
      if (var6 == Blocks.snow_layer) {
         var3 = EnumFacing.UP;
      } else if (!var6.isReplaceable(var1, var2)) {
         var2 = var2.offset(var3);
      }

      return var1.canBlockBePlaced(this.block, var2, false, var3, (Entity)null, var5);
   }

   @Override
   public String getUnlocalizedName(ItemStack var1) {
      return this.block.getUnlocalizedName();
   }

   @Override
   public String getUnlocalizedName() {
      return this.block.getUnlocalizedName();
   }

   @Override
   public CreativeTabs getCreativeTab() {
      return this.block.getCreativeTabToDisplayOn();
   }

   @Override
   public void getSubItems(Item var1, CreativeTabs var2, List<ItemStack> var3) {
      this.block.getSubBlocks(var1, var2, var3);
   }

   public Block getBlock() {
      return this.block;
   }
}
