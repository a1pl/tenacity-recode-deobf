package net.minecraft.util;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class EntityDamageSource extends DamageSource {
    protected Entity damageSourceEntity;
    private boolean isThornsDamage = false;

    public EntityDamageSource(String par0, Entity par1) {
        super(par0);
        this.damageSourceEntity = par1;
    }

    public EntityDamageSource setIsThornsDamage() {
        this.isThornsDamage = true;
        return this;
    }

    public boolean getIsThornsDamage() {
        return this.isThornsDamage;
    }

    @Override
    public Entity getEntity() {
        return this.damageSourceEntity;
    }

    @Override
    public IChatComponent getDeathMessage(EntityLivingBase par0) {
        ItemStack var2 = this.damageSourceEntity instanceof EntityLivingBase
            ? ((EntityLivingBase)this.damageSourceEntity).getHeldItem()
            : null;
        String var3 = "death.attack." + this.damageType;
        String var4 = var3 + ".item";
        return var2 != null && var2.hasDisplayName() && StatCollector.canTranslate(var4)
            ? new ChatComponentTranslation(
                var4, par0.getDisplayName(), this.damageSourceEntity.getDisplayName(), var2.getChatComponent()
            )
            : new ChatComponentTranslation(var3, par0.getDisplayName(), this.damageSourceEntity.getDisplayName());
    }

    @Override
    public boolean isDifficultyScaled() {
        return this.damageSourceEntity != null
            && this.damageSourceEntity instanceof EntityLivingBase
            && !(this.damageSourceEntity instanceof EntityPlayer);
    }
}
