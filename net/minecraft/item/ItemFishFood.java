package net.minecraft.item;

import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

public class ItemFishFood extends ItemFood {
    private final boolean cooked;

    public ItemFishFood(boolean par0) {
        super(0, 0.0F, false);
        this.cooked = par0;
    }

    @Override
    public int getHealAmount(ItemStack par0) {
        ItemFishFood.FishType var2 = ItemFishFood.FishType.byItemStack(par0);
        return this.cooked && var2.canCook() ? var2.getCookedHealAmount() : var2.getUncookedHealAmount();
    }

    @Override
    public float getSaturationModifier(ItemStack par0) {
        ItemFishFood.FishType var2 = ItemFishFood.FishType.byItemStack(par0);
        return this.cooked && var2.canCook()
            ? var2.getCookedSaturationModifier()
            : var2.getUncookedSaturationModifier();
    }

    @Override
    public String getPotionEffect(ItemStack par0) {
        return ItemFishFood.FishType.byItemStack(par0) == ItemFishFood.FishType.PUFFERFISH ? "+0-1+2+3+13&4-4" : null;
    }

    @Override
    protected void onFoodEaten(ItemStack par0, World par1, EntityPlayer par2) {
        ItemFishFood.FishType var4 = ItemFishFood.FishType.byItemStack(par0);
        if (var4 == ItemFishFood.FishType.PUFFERFISH) {
            par2.addPotionEffect(new PotionEffect(Potion.poison.id, 1200, 3));
            par2.addPotionEffect(new PotionEffect(Potion.hunger.id, 300, 2));
            par2.addPotionEffect(new PotionEffect(Potion.confusion.id, 300, 1));
        }

        super.onFoodEaten(par0, par1, par2);
    }

    @Override
    public void getSubItems(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        for (ItemFishFood.FishType var7 : ItemFishFood.FishType.values()) {
            if (!this.cooked || var7.canCook()) {
                par2.add(new ItemStack(this, 1, var7.getMetadata()));
            }
        }
    }

    @Override
    public String getUnlocalizedName(ItemStack par0) {
        ItemFishFood.FishType var2 = ItemFishFood.FishType.byItemStack(par0);
        return this.getUnlocalizedName()
            + "."
            + var2.getUnlocalizedName()
            + "."
            + (this.cooked && var2.canCook() ? "cooked" : "raw");
    }

    public enum FishType {
        COD(0, "cod", 2, 0.1F, 5, 0.6F),
        SALMON(1, "salmon", 2, 0.1F, 6, 0.8F),
        CLOWNFISH(2, "clownfish", 1, 0.1F),
        PUFFERFISH(3, "pufferfish", 1, 0.1F);

        private static final Map<Integer, ItemFishFood.FishType> META_LOOKUP = Maps.newHashMap();
        private final int meta;
        private final String unlocalizedName;
        private final int uncookedHealAmount;
        private final float uncookedSaturationModifier;
        private final int cookedHealAmount;
        private final float cookedSaturationModifier;
        private boolean cookable = false;

        FishType(int par2, String par3, int par4, float par5, int par6, float par7) {
            this.meta = par2;
            this.unlocalizedName = par3;
            this.uncookedHealAmount = par4;
            this.uncookedSaturationModifier = par5;
            this.cookedHealAmount = par6;
            this.cookedSaturationModifier = par7;
            this.cookable = true;
        }

        FishType(int par2, String par3, int par4, float par5) {
            this.meta = par2;
            this.unlocalizedName = par3;
            this.uncookedHealAmount = par4;
            this.uncookedSaturationModifier = par5;
            this.cookedHealAmount = 0;
            this.cookedSaturationModifier = 0.0F;
            this.cookable = false;
        }

        public int getMetadata() {
            return this.meta;
        }

        public String getUnlocalizedName() {
            return this.unlocalizedName;
        }

        public int getUncookedHealAmount() {
            return this.uncookedHealAmount;
        }

        public float getUncookedSaturationModifier() {
            return this.uncookedSaturationModifier;
        }

        public int getCookedHealAmount() {
            return this.cookedHealAmount;
        }

        public float getCookedSaturationModifier() {
            return this.cookedSaturationModifier;
        }

        public boolean canCook() {
            return this.cookable;
        }

        public static ItemFishFood.FishType byMetadata(int par0) {
            ItemFishFood.FishType var1 = META_LOOKUP.get(par0);
            return var1 == null ? COD : var1;
        }

        public static ItemFishFood.FishType byItemStack(ItemStack par0) {
            return par0.getItem() instanceof ItemFishFood ? byMetadata(par0.getMetadata()) : COD;
        }

        static {
            for (ItemFishFood.FishType var3 : values()) {
                META_LOOKUP.put(var3.getMetadata(), var3);
            }
        }
    }
}
