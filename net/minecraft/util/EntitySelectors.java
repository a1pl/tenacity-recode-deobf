package net.minecraft.util;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;

public final class EntitySelectors {
    public static final Predicate<Entity> selectAnything = new Predicate<Entity>() {
        public boolean apply(Entity par0) {
            return par0.isEntityAlive();
        }
    };
    public static final Predicate<Entity> IS_STANDALONE = new Predicate<Entity>() {
        public boolean apply(Entity par0) {
            return par0.isEntityAlive() && par0.riddenByEntity == null && par0.ridingEntity == null;
        }
    };
    public static final Predicate<Entity> selectInventories = new Predicate<Entity>() {
        public boolean apply(Entity par0) {
            return par0 instanceof IInventory && par0.isEntityAlive();
        }
    };
    public static final Predicate<Entity> NOT_SPECTATING = new Predicate<Entity>() {
        public boolean apply(Entity par0) {
            return !(par0 instanceof EntityPlayer) || !((EntityPlayer)par0).isSpectator();
        }
    };

    public static class ArmoredMob implements Predicate<Entity> {
        private final ItemStack armor;

        public ArmoredMob(ItemStack par0) {
            this.armor = par0;
        }

        public boolean apply(Entity par0) {
            if (!par0.isEntityAlive()) {
                return false;
            }

            if (!(par0 instanceof EntityLivingBase)) {
                return false;
            }

            EntityLivingBase var2 = (EntityLivingBase)par0;
            return var2.getEquipmentInSlot(EntityLiving.getArmorPosition(this.armor)) != null
                ? false
                : (
                    var2 instanceof EntityLiving
                        ? ((EntityLiving)var2).canPickUpLoot()
                        : (var2 instanceof EntityArmorStand ? true : var2 instanceof EntityPlayer)
                );
        }
    }
}
