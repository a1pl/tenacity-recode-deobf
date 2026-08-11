package net.minecraft.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.stats.StatList;
import net.minecraft.world.World;

public class ItemFood extends Item {
    public final int itemUseDuration = 32;
    private final int healAmount;
    private final float saturationModifier;
    private final boolean isWolfsFavoriteMeat;
    private boolean alwaysEdible;
    private int potionId;
    private int potionDuration;
    private int potionAmplifier;
    private float potionEffectProbability;

    public ItemFood(int par0, float par1, boolean par2) {
        this.healAmount = par0;
        this.isWolfsFavoriteMeat = par2;
        this.saturationModifier = par1;
        this.setCreativeTab(CreativeTabs.tabFood);
    }

    public ItemFood(int par0, boolean par1) {
        this(par0, 0.6F, par1);
    }

    @Override
    public ItemStack onItemUseFinish(ItemStack par0, World par1, EntityPlayer par2) {
        par0.stackSize--;
        par2.getFoodStats().addStats(this, par0);
        par1.playSoundAtEntity(par2, "random.burp", 0.5F, par1.rand.nextFloat() * 0.1F + 0.9F);
        this.onFoodEaten(par0, par1, par2);
        par2.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
        return par0;
    }

    protected void onFoodEaten(ItemStack par0, World par1, EntityPlayer par2) {
        if (!par1.isRemote && this.potionId > 0 && par1.rand.nextFloat() < this.potionEffectProbability) {
            par2.addPotionEffect(new PotionEffect(this.potionId, this.potionDuration * 20, this.potionAmplifier));
        }
    }

    @Override
    public int getMaxItemUseDuration(ItemStack par0) {
        return 32;
    }

    @Override
    public EnumAction getItemUseAction(ItemStack par0) {
        return EnumAction.EAT;
    }

    @Override
    public ItemStack onItemRightClick(ItemStack par0, World par1, EntityPlayer par2) {
        if (par2.canEat(this.alwaysEdible)) {
            par2.setItemInUse(par0, this.getMaxItemUseDuration(par0));
        }

        return par0;
    }

    public int getHealAmount(ItemStack par0) {
        return this.healAmount;
    }

    public float getSaturationModifier(ItemStack par0) {
        return this.saturationModifier;
    }

    public boolean isWolfsFavoriteMeat() {
        return this.isWolfsFavoriteMeat;
    }

    public ItemFood setPotionEffect(int par0, int par1, int par2, float par3) {
        this.potionId = par0;
        this.potionDuration = par1;
        this.potionAmplifier = par2;
        this.potionEffectProbability = par3;
        return this;
    }

    public ItemFood setAlwaysEdible() {
        this.alwaysEdible = true;
        return this;
    }
}
