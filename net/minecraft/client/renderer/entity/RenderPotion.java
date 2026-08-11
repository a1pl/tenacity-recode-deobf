package net.minecraft.client.renderer.entity;

import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public class RenderPotion extends RenderSnowball<EntityPotion> {
    public RenderPotion(RenderManager par0, RenderItem par1) {
        super(par0, Items.potionitem, par1);
    }

    public ItemStack func_177082_d(EntityPotion par0) {
        return new ItemStack(this.field_177084_a, 1, par0.getPotionDamage());
    }
}
