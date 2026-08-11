package net.minecraft.entity.item;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class EntityMinecartEmpty extends EntityMinecart {
    public EntityMinecartEmpty(World par0) {
        super(par0);
    }

    public EntityMinecartEmpty(World par0, double par1, double par2, double par3) {
        super(par0, par1, par3, par3);
    }

    @Override
    public boolean interactFirst(EntityPlayer par0) {
        if (this.riddenByEntity != null && this.riddenByEntity instanceof EntityPlayer && this.riddenByEntity != par0) {
            return true;
        }

        if (this.riddenByEntity != null && this.riddenByEntity != par0) {
            return false;
        }

        if (!this.worldObj.isRemote) {
            par0.mountEntity(this);
        }

        return true;
    }

    @Override
    public void onActivatorRailPass(int par0, int par1, int par2, boolean par3) {
        if (par3) {
            if (this.riddenByEntity != null) {
                this.riddenByEntity.mountEntity((Entity)null);
            }

            if (this.getRollingAmplitude() == 0) {
                this.setRollingDirection(-this.getRollingDirection());
                this.setRollingAmplitude(10);
                this.setDamage(50.0F);
                this.setBeenAttacked();
            }
        }
    }

    @Override
    public EntityMinecart.EnumMinecartType getMinecartType() {
        return EntityMinecart.EnumMinecartType.RIDEABLE;
    }
}
