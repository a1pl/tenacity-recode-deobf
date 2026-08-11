package net.minecraft.village;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

public class MerchantRecipe {
    private ItemStack itemToBuy;
    private ItemStack secondItemToBuy;
    private ItemStack itemToSell;
    private int toolUses;
    private int maxTradeUses;
    private boolean rewardsExp;

    public MerchantRecipe(NBTTagCompound par0) {
        this.readFromTags(par0);
    }

    public MerchantRecipe(ItemStack par0, ItemStack par1, ItemStack par2) {
        this(par0, par1, par2, 0, 7);
    }

    public MerchantRecipe(ItemStack par0, ItemStack par1, ItemStack par2, int par3, int par4) {
        this.itemToBuy = par0;
        this.secondItemToBuy = par1;
        this.itemToSell = par2;
        this.toolUses = par3;
        this.maxTradeUses = par4;
        this.rewardsExp = true;
    }

    public MerchantRecipe(ItemStack par0, ItemStack par1) {
        this(par0, (ItemStack)null, par1);
    }

    public MerchantRecipe(ItemStack par0, Item par1) {
        this(par0, new ItemStack(par1));
    }

    public ItemStack getItemToBuy() {
        return this.itemToBuy;
    }

    public ItemStack getSecondItemToBuy() {
        return this.secondItemToBuy;
    }

    public boolean hasSecondItemToBuy() {
        return this.secondItemToBuy != null;
    }

    public ItemStack getItemToSell() {
        return this.itemToSell;
    }

    public int getToolUses() {
        return this.toolUses;
    }

    public int getMaxTradeUses() {
        return this.maxTradeUses;
    }

    public void incrementToolUses() {
        this.toolUses++;
    }

    public void increaseMaxTradeUses(int par0) {
        this.maxTradeUses += par0;
    }

    public boolean isRecipeDisabled() {
        return this.toolUses >= this.maxTradeUses;
    }

    public void compensateToolUses() {
        this.toolUses = this.maxTradeUses;
    }

    public boolean getRewardsExp() {
        return this.rewardsExp;
    }

    public void readFromTags(NBTTagCompound par0) {
        NBTTagCompound var2 = par0.getCompoundTag("buy");
        this.itemToBuy = ItemStack.loadItemStackFromNBT(var2);
        NBTTagCompound var3 = par0.getCompoundTag("sell");
        this.itemToSell = ItemStack.loadItemStackFromNBT(var3);
        if (par0.hasKey("buyB", 10)) {
            this.secondItemToBuy = ItemStack.loadItemStackFromNBT(par0.getCompoundTag("buyB"));
        }

        if (par0.hasKey("uses", 99)) {
            this.toolUses = par0.getInteger("uses");
        }

        if (par0.hasKey("maxUses", 99)) {
            this.maxTradeUses = par0.getInteger("maxUses");
        } else {
            this.maxTradeUses = 7;
        }

        if (par0.hasKey("rewardExp", 1)) {
            this.rewardsExp = par0.getBoolean("rewardExp");
        } else {
            this.rewardsExp = true;
        }
    }

    public NBTTagCompound writeToTags() {
        NBTTagCompound var1 = new NBTTagCompound();
        var1.setTag("buy", this.itemToBuy.writeToNBT(new NBTTagCompound()));
        var1.setTag("sell", this.itemToSell.writeToNBT(new NBTTagCompound()));
        if (this.secondItemToBuy != null) {
            var1.setTag("buyB", this.secondItemToBuy.writeToNBT(new NBTTagCompound()));
        }

        var1.setInteger("uses", this.toolUses);
        var1.setInteger("maxUses", this.maxTradeUses);
        var1.setBoolean("rewardExp", this.rewardsExp);
        return var1;
    }
}
