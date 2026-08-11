package net.minecraft.util;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;

public class EntityDamageSourceIndirect extends EntityDamageSource {
    private Entity indirectEntity;

    public EntityDamageSourceIndirect(String par0, Entity par1, Entity par2) {
        super(par0, par1);
        this.indirectEntity = par2;
    }

    @Override
    public Entity getSourceOfDamage() {
        return this.damageSourceEntity;
    }

    @Override
    public Entity getEntity() {
        return this.indirectEntity;
    }

    @Override
    public IChatComponent getDeathMessage(EntityLivingBase par0) {
        IChatComponent var2 = this.indirectEntity == null
            ? this.damageSourceEntity.getDisplayName()
            : this.indirectEntity.getDisplayName();
        ItemStack var3 = this.indirectEntity instanceof EntityLivingBase
            ? ((EntityLivingBase)this.indirectEntity).getHeldItem()
            : null;
        String var4 = "death.attack." + this.damageType;
        String var5 = var4 + ".item";
        return var3 != null && var3.hasDisplayName() && StatCollector.canTranslate(var5)
            ? new ChatComponentTranslation(var5, par0.getDisplayName(), var2, var3.getChatComponent())
            : new ChatComponentTranslation(var4, par0.getDisplayName(), var2);
    }
}
