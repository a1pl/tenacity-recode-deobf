package net.optifine.config;

import net.minecraft.enchantment.Enchantment;

public class ParserEnchantmentId implements IParserInt {
    @Override
    public int parse(String par0, int par1) {
        Enchantment var3 = Enchantment.getEnchantmentByLocation(par0);
        return var3 == null ? par1 : var3.effectId;
    }
}
