package net.minecraft.potion;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.attributes.BaseAttributeMap;
import net.minecraft.util.ResourceLocation;

public class PotionAbsorption extends Potion {
    protected PotionAbsorption(int par0, ResourceLocation par1, boolean par2, int par3) {
        super(par0, par1, par2, par3);
    }

    @Override
    public void removeAttributesModifiersFromEntity(EntityLivingBase par0, BaseAttributeMap par1, int par2) {
        par0.setAbsorptionAmount(par0.getAbsorptionAmount() - 4 * (par2 + 1));
        super.removeAttributesModifiersFromEntity(par0, par1, par2);
    }

    @Override
    public void applyAttributesModifiersToEntity(EntityLivingBase par0, BaseAttributeMap par1, int par2) {
        par0.setAbsorptionAmount(par0.getAbsorptionAmount() + 4 * (par2 + 1));
        super.applyAttributesModifiersToEntity(par0, par1, par2);
    }
}
