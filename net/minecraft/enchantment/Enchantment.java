package net.minecraft.enchantment;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;

public abstract class Enchantment {
    private static final Enchantment[] enchantmentsList = new Enchantment[256];
    public static final Enchantment[] enchantmentsBookList;
    private static final Map<ResourceLocation, Enchantment> locationEnchantments = Maps.newHashMap();
    public static final Enchantment protection = new EnchantmentProtection(0, new ResourceLocation("protection"), 10, 0);
    public static final Enchantment fireProtection = new EnchantmentProtection(
        1, new ResourceLocation("fire_protection"), 5, 1
    );
    public static final Enchantment featherFalling = new EnchantmentProtection(
        2, new ResourceLocation("feather_falling"), 5, 2
    );
    public static final Enchantment blastProtection = new EnchantmentProtection(
        3, new ResourceLocation("blast_protection"), 2, 3
    );
    public static final Enchantment projectileProtection = new EnchantmentProtection(
        4, new ResourceLocation("projectile_protection"), 5, 4
    );
    public static final Enchantment respiration = new EnchantmentOxygen(5, new ResourceLocation("respiration"), 2);
    public static final Enchantment aquaAffinity = new EnchantmentWaterWorker(
        6, new ResourceLocation("aqua_affinity"), 2
    );
    public static final Enchantment thorns = new EnchantmentThorns(7, new ResourceLocation("thorns"), 1);
    public static final Enchantment depthStrider = new EnchantmentWaterWalker(
        8, new ResourceLocation("depth_strider"), 2
    );
    public static final Enchantment sharpness = new EnchantmentDamage(16, new ResourceLocation("sharpness"), 10, 0);
    public static final Enchantment smite = new EnchantmentDamage(17, new ResourceLocation("smite"), 5, 1);
    public static final Enchantment baneOfArthropods = new EnchantmentDamage(
        18, new ResourceLocation("bane_of_arthropods"), 5, 2
    );
    public static final Enchantment knockback = new EnchantmentKnockback(19, new ResourceLocation("knockback"), 5);
    public static final Enchantment fireAspect = new EnchantmentFireAspect(20, new ResourceLocation("fire_aspect"), 2);
    public static final Enchantment looting = new EnchantmentLootBonus(
        21, new ResourceLocation("looting"), 2, EnumEnchantmentType.WEAPON
    );
    public static final Enchantment efficiency = new EnchantmentDigging(32, new ResourceLocation("efficiency"), 10);
    public static final Enchantment silkTouch = new EnchantmentUntouching(33, new ResourceLocation("silk_touch"), 1);
    public static final Enchantment unbreaking = new EnchantmentDurability(34, new ResourceLocation("unbreaking"), 5);
    public static final Enchantment fortune = new EnchantmentLootBonus(
        35, new ResourceLocation("fortune"), 2, EnumEnchantmentType.DIGGER
    );
    public static final Enchantment power = new EnchantmentArrowDamage(48, new ResourceLocation("power"), 10);
    public static final Enchantment punch = new EnchantmentArrowKnockback(49, new ResourceLocation("punch"), 2);
    public static final Enchantment flame = new EnchantmentArrowFire(50, new ResourceLocation("flame"), 2);
    public static final Enchantment infinity = new EnchantmentArrowInfinite(51, new ResourceLocation("infinity"), 1);
    public static final Enchantment luckOfTheSea = new EnchantmentLootBonus(
        61, new ResourceLocation("luck_of_the_sea"), 2, EnumEnchantmentType.FISHING_ROD
    );
    public static final Enchantment lure = new EnchantmentFishingSpeed(
        62, new ResourceLocation("lure"), 2, EnumEnchantmentType.FISHING_ROD
    );
    public final int effectId;
    private final int weight;
    public EnumEnchantmentType type;
    protected String name;

    public static Enchantment getEnchantmentById(int par0) {
        return par0 >= 0 && par0 < enchantmentsList.length ? enchantmentsList[par0] : null;
    }

    protected Enchantment(int par0, ResourceLocation par1, int par2, EnumEnchantmentType par3) {
        this.effectId = par0;
        this.weight = par2;
        this.type = par3;
        if (enchantmentsList[par0] != null) {
            throw new IllegalArgumentException("Duplicate enchantment id!");
        }

        enchantmentsList[par0] = this;
        locationEnchantments.put(par1, this);
    }

    public static Enchantment getEnchantmentByLocation(String par0) {
        return locationEnchantments.get(new ResourceLocation(par0));
    }

    public static Set<ResourceLocation> func_181077_c() {
        return locationEnchantments.keySet();
    }

    public int getWeight() {
        return this.weight;
    }

    public int getMinLevel() {
        return 1;
    }

    public int getMaxLevel() {
        return 1;
    }

    public int getMinEnchantability(int par0) {
        return 1 + par0 * 10;
    }

    public int getMaxEnchantability(int par0) {
        return this.getMinEnchantability(par0) + 5;
    }

    public int calcModifierDamage(int par0, DamageSource par1) {
        return 0;
    }

    public float calcDamageByCreature(int par0, EnumCreatureAttribute par1) {
        return 0.0F;
    }

    public boolean canApplyTogether(Enchantment par0) {
        return this != par0;
    }

    public Enchantment setName(String par0) {
        this.name = par0;
        return this;
    }

    public String getName() {
        return "enchantment." + this.name;
    }

    public String getTranslatedName(int par0) {
        String var2 = StatCollector.translateToLocal(this.getName());
        return var2 + " " + StatCollector.translateToLocal("enchantment.level." + par0);
    }

    public boolean canApply(ItemStack par0) {
        return this.type.canEnchantItem(par0.getItem());
    }

    public void onEntityDamaged(EntityLivingBase par0, Entity par1, int par2) {
    }

    public void onUserHurt(EntityLivingBase par0, Entity par1, int par2) {
    }

    static {
        ArrayList var0 = Lists.newArrayList();

        for (Enchantment var4 : enchantmentsList) {
            if (var4 != null) {
                var0.add(var4);
            }
        }

        enchantmentsBookList = var0.toArray(new Enchantment[var0.size()]);
    }
}
