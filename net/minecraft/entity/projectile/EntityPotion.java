package net.minecraft.entity.projectile;

import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class EntityPotion extends EntityThrowable {
    private ItemStack potionDamage;

    public EntityPotion(World par0) {
        super(par0);
    }

    public EntityPotion(World par0, EntityLivingBase par1, int par2) {
        this(par0, par1, new ItemStack(Items.potionitem, 1, par2));
    }

    public EntityPotion(World par0, EntityLivingBase par1, ItemStack par2) {
        super(par0, par1);
        this.potionDamage = par2;
    }

    public EntityPotion(World par0, double par1, double par2, double par3, int par4) {
        this(par0, par1, par3, par3, new ItemStack(Items.potionitem, 1, par4));
    }

    public EntityPotion(World par0, double par1, double par2, double par3, ItemStack par4) {
        super(par0, par1, par3, par3);
        this.potionDamage = par4;
    }

    @Override
    protected float getGravityVelocity() {
        return 0.05F;
    }

    @Override
    protected float getVelocity() {
        return 0.5F;
    }

    @Override
    protected float getInaccuracy() {
        return -20.0F;
    }

    public void setPotionDamage(int par0) {
        if (this.potionDamage == null) {
            this.potionDamage = new ItemStack(Items.potionitem, 1, 0);
        }

        this.potionDamage.setItemDamage(par0);
    }

    public int getPotionDamage() {
        if (this.potionDamage == null) {
            this.potionDamage = new ItemStack(Items.potionitem, 1, 0);
        }

        return this.potionDamage.getMetadata();
    }

    @Override
    protected void onImpact(MovingObjectPosition par0) {
        if (!this.worldObj.isRemote) {
            List var2 = Items.potionitem.getEffects(this.potionDamage);
            if (var2 != null && !var2.isEmpty()) {
                AxisAlignedBB var3 = this.getEntityBoundingBox().expand(4.0, 2.0, 4.0);
                List var4 = this.worldObj.getEntitiesWithinAABB(EntityLivingBase.class, var3);
                if (!var4.isEmpty()) {
                    for (EntityLivingBase var6 : var4) {
                        double var7 = this.getDistanceSqToEntity(var6);
                        if (var7 < 16.0) {
                            double var9 = 1.0 - Math.sqrt(var7) / 4.0;
                            if (var6 == par0.entityHit) {
                                var9 = 1.0;
                            }

                            for (PotionEffect var12 : var2) {
                                int var13 = var12.getPotionID();
                                if (Potion.potionTypes[var13].isInstant()) {
                                    Potion.potionTypes[var13]
                                        .affectEntity(this, this.getThrower(), var6, var12.getAmplifier(), var9);
                                } else {
                                    int var14 = (int)(var9 * var12.getDuration() + 0.5);
                                    if (var14 > 20) {
                                        var6.addPotionEffect(new PotionEffect(var13, var14, var12.getAmplifier()));
                                    }
                                }
                            }
                        }
                    }
                }
            }

            this.worldObj.playAuxSFX(2002, new BlockPos(this), this.getPotionDamage());
            this.setDead();
        }
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        super.readEntityFromNBT(par0);
        if (par0.hasKey("Potion", 10)) {
            this.potionDamage = ItemStack.loadItemStackFromNBT(par0.getCompoundTag("Potion"));
        } else {
            this.setPotionDamage(par0.getInteger("potionValue"));
        }

        if (this.potionDamage == null) {
            this.setDead();
        }
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        super.writeEntityToNBT(par0);
        if (this.potionDamage != null) {
            par0.setTag("Potion", this.potionDamage.writeToNBT(new NBTTagCompound()));
        }
    }
}
