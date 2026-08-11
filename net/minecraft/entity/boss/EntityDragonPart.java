package net.minecraft.entity.boss;

import net.minecraft.entity.Entity;
import net.minecraft.entity.IEntityMultiPart;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;

public class EntityDragonPart extends Entity {
    public final IEntityMultiPart entityDragonObj;
    public final String partName;

    public EntityDragonPart(IEntityMultiPart par0, String par1, float par2, float par3) {
        super(par0.getWorld());
        this.setSize(par2, par3);
        this.entityDragonObj = par0;
        this.partName = par1;
    }

    @Override
    protected void entityInit() {
    }

    @Override
    protected void readEntityFromNBT(NBTTagCompound par0) {
    }

    @Override
    protected void writeEntityToNBT(NBTTagCompound par0) {
    }

    @Override
    public boolean canBeCollidedWith() {
        return true;
    }

    @Override
    public boolean attackEntityFrom(DamageSource par0, float par1) {
        return this.isEntityInvulnerable(par0) ? false : this.entityDragonObj.attackEntityFromPart(this, par0, par1);
    }

    @Override
    public boolean isEntityEqual(Entity par0) {
        return this == par0 || this.entityDragonObj == par0;
    }
}
