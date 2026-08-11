package net.minecraft.village;

import java.io.IOException;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.network.PacketBuffer;

public class MerchantRecipeList extends ArrayList<MerchantRecipe> {
    public MerchantRecipeList() {
    }

    public MerchantRecipeList(NBTTagCompound par0) {
        this.readRecipiesFromTags(par0);
    }

    public MerchantRecipe canRecipeBeUsed(ItemStack par0, ItemStack par1, int par2) {
        if (par2 > 0 && par2 < this.size()) {
            MerchantRecipe var6 = this.get(par2);
            return this.func_181078_a(par0, var6.getItemToBuy())
                    && (
                        par1 == null && !var6.hasSecondItemToBuy()
                            || var6.hasSecondItemToBuy() && this.func_181078_a(par1, var6.getSecondItemToBuy())
                    )
                    && par0.stackSize >= var6.getItemToBuy().stackSize
                    && (!var6.hasSecondItemToBuy() || par1.stackSize >= var6.getSecondItemToBuy().stackSize)
                ? var6
                : null;
        }

        for (int var4 = 0; var4 < this.size(); var4++) {
            MerchantRecipe var5 = this.get(var4);
            if (this.func_181078_a(par0, var5.getItemToBuy())
                && par0.stackSize >= var5.getItemToBuy().stackSize
                && (
                    !var5.hasSecondItemToBuy() && par1 == null
                        || var5.hasSecondItemToBuy()
                            && this.func_181078_a(par1, var5.getSecondItemToBuy())
                            && par1.stackSize >= var5.getSecondItemToBuy().stackSize
                )) {
                return var5;
            }
        }

        return null;
    }

    private boolean func_181078_a(ItemStack par0, ItemStack par1) {
        return ItemStack.areItemsEqual(par0, par1)
            && (
                !par1.hasTagCompound()
                    || par0.hasTagCompound()
                        && NBTUtil.func_181123_a(par1.getTagCompound(), par0.getTagCompound(), false)
            );
    }

    public void writeToBuf(PacketBuffer par0) {
        par0.writeByte((byte)(this.size() & 0xFF));

        for (int var2 = 0; var2 < this.size(); var2++) {
            MerchantRecipe var3 = this.get(var2);
            par0.writeItemStackToBuffer(var3.getItemToBuy());
            par0.writeItemStackToBuffer(var3.getItemToSell());
            ItemStack var4 = var3.getSecondItemToBuy();
            par0.writeBoolean(var4 != null);
            if (var4 != null) {
                par0.writeItemStackToBuffer(var4);
            }

            par0.writeBoolean(var3.isRecipeDisabled());
            par0.writeInt(var3.getToolUses());
            par0.writeInt(var3.getMaxTradeUses());
        }
    }

    public static MerchantRecipeList readFromBuf(PacketBuffer par0) throws IOException {
        MerchantRecipeList var1 = new MerchantRecipeList();
        int var2 = par0.readByte() & 255;

        for (int var3 = 0; var3 < var2; var3++) {
            ItemStack var4 = par0.readItemStackFromBuffer();
            ItemStack var5 = par0.readItemStackFromBuffer();
            ItemStack var6 = null;
            if (par0.readBoolean()) {
                var6 = par0.readItemStackFromBuffer();
            }

            boolean var7 = par0.readBoolean();
            int var8 = par0.readInt();
            int var9 = par0.readInt();
            MerchantRecipe var10 = new MerchantRecipe(var4, var6, var5, var8, var9);
            if (var7) {
                var10.compensateToolUses();
            }

            var1.add(var10);
        }

        return var1;
    }

    public void readRecipiesFromTags(NBTTagCompound par0) {
        NBTTagList var2 = par0.getTagList("Recipes", 10);

        for (int var3 = 0; var3 < var2.tagCount(); var3++) {
            NBTTagCompound var4 = var2.getCompoundTagAt(var3);
            this.add(new MerchantRecipe(var4));
        }
    }

    public NBTTagCompound getRecipiesAsTags() {
        NBTTagCompound var1 = new NBTTagCompound();
        NBTTagList var2 = new NBTTagList();

        for (int var3 = 0; var3 < this.size(); var3++) {
            MerchantRecipe var4 = this.get(var3);
            var2.appendTag(var4.writeToTags());
        }

        var1.setTag("Recipes", var2);
        return var1;
    }
}
