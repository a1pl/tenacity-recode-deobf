package net.minecraft.potion;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.attributes.BaseAttributeMap;
import net.minecraft.util.ResourceLocation;

public class PotionHealthBoost extends Potion {
    public PotionHealthBoost(int par0, ResourceLocation par1, boolean par2, int par3) {
        super(par0, par1, par2, par3);
    }

    @Override
    public void removeAttributesModifiersFromEntity(EntityLivingBase par0, BaseAttributeMap par1, int par2) {
        super.removeAttributesModifiersFromEntity(par0, par1, par2);
        if (par0.getHealth() > par0.getMaxHealth()) {
            par0.setHealth(par0.getMaxHealth());
        }
    }
}
