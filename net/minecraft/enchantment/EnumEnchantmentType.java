package net.minecraft.enchantment;

import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;

public enum EnumEnchantmentType {
    ALL,
    ARMOR,
    ARMOR_FEET,
    ARMOR_LEGS,
    ARMOR_TORSO,
    ARMOR_HEAD,
    WEAPON,
    DIGGER,
    FISHING_ROD,
    BREAKABLE,
    BOW;

    public boolean canEnchantItem(Item par0) {
        if (this == ALL) {
            return true;
        }

        if (this == BREAKABLE && par0.isDamageable()) {
            return true;
        }

        if (par0 instanceof ItemArmor) {
            if (this == ARMOR) {
                return true;
            }

            ItemArmor var2 = (ItemArmor)par0;
            return var2.armorType == 0
                ? this == ARMOR_HEAD
                : (
                    var2.armorType == 2
                        ? this == ARMOR_LEGS
                        : (
                            var2.armorType == 1
                                ? this == ARMOR_TORSO
                                : (var2.armorType == 3 ? this == ARMOR_FEET : false)
                        )
                );
        } else {
            return par0 instanceof ItemSword
                ? this == WEAPON
                : (
                    par0 instanceof ItemTool
                        ? this == DIGGER
                        : (
                            par0 instanceof ItemBow
                                ? this == BOW
                                : (par0 instanceof ItemFishingRod ? this == FISHING_ROD : false)
                        )
                );
        }
    }
}
