package net.minecraft.entity;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public abstract class EntityAgeable extends EntityCreature {
    protected int growingAge;
    protected int field_175502_b;
    protected int field_175503_c;
    private float ageWidth = -1.0F;
    private float ageHeight;

    public EntityAgeable(World par0) {
        super(par0);
    }

    public abstract EntityAgeable createChild(EntityAgeable par0);

    @Override
    public boolean interact(EntityPlayer par0) {
        ItemStack var2 = par0.inventory.getCurrentItem();
        if (var2 != null && var2.getItem() == Items.spawn_egg) {
            if (!this.worldObj.isRemote) {
                Class var3 = EntityList.getClassFromID(var2.getMetadata());
                if (var3 != null && this.getClass() == var3) {
                    EntityAgeable var4 = this.createChild(this);
                    if (var4 != null) {
                        var4.setGrowingAge(-24000);
                        var4.setLocationAndAngles(this.posX, this.posY, this.posZ, 0.0F, 0.0F);
                        this.worldObj.spawnEntityInWorld(var4);
                        if (var2.hasDisplayName()) {
                            var4.setCustomNameTag(var2.getDisplayName());
                        }

                        if (!par0.capabilities.isCreativeMode) {
                            var2.stackSize--;
                            if (var2.stackSize <= 0) {
                                par0.inventory.setInventorySlotContents(par0.inventory.currentItem, (ItemStack)null);
                            }
                        }
                    }
                }
            }

            return true;
        } else {
            return false;
        }
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(12, (byte)0);
    }

    public int getGrowingAge() {
        return this.worldObj.isRemote ? this.dataWatcher.getWatchableObjectByte(12) : this.growingAge;
    }

    public void func_175501_a(int par0, boolean par1) {
        int var3 = this.getGrowingAge();
        int var4 = var3;
        var3 += par0 * 20;
        if (var3 > 0) {
            var3 = 0;
            if (var4 < 0) {
                this.onGrowingAdult();
            }
        }

        int var5 = var3 - var4;
        this.setGrowingAge(var3);
        if (par1) {
            this.field_175502_b += var5;
            if (this.field_175503_c == 0) {
                this.field_175503_c = 40;
            }
        }

        if (this.getGrowingAge() == 0) {
            this.setGrowingAge(this.field_175502_b);
        }
    }

    public void addGrowth(int par0) {
        this.func_175501_a(par0, false);
    }

    public void setGrowingAge(int par0) {
        this.dataWatcher.updateObject(12, (byte)MathHelper.clamp_int(par0, -1, 1));
        this.growingAge = par0;
        this.setScaleForAge(this.isChild());
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        super.writeEntityToNBT(par0);
        par0.setInteger("Age", this.getGrowingAge());
        par0.setInteger("ForcedAge", this.field_175502_b);
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        super.readEntityFromNBT(par0);
        this.setGrowingAge(par0.getInteger("Age"));
        this.field_175502_b = par0.getInteger("ForcedAge");
    }

    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.worldObj.isRemote) {
            if (this.field_175503_c > 0) {
                if (this.field_175503_c % 4 == 0) {
                    this.worldObj
                        .spawnParticle(
                            EnumParticleTypes.VILLAGER_HAPPY,
                            this.posX + this.rand.nextFloat() * this.width * 2.0F - this.width,
                            this.posY + 0.5 + this.rand.nextFloat() * this.height,
                            this.posZ + this.rand.nextFloat() * this.width * 2.0F - this.width,
                            0.0,
                            0.0,
                            0.0
                        );
                }

                this.field_175503_c--;
            }

            this.setScaleForAge(this.isChild());
        } else {
            int var1 = this.getGrowingAge();
            if (var1 < 0) {
                this.setGrowingAge(++var1);
                if (var1 == 0) {
                    this.onGrowingAdult();
                }
            } else if (var1 > 0) {
                this.setGrowingAge(--var1);
            }
        }
    }

    protected void onGrowingAdult() {
    }

    @Override
    public boolean isChild() {
        return this.getGrowingAge() < 0;
    }

    public void setScaleForAge(boolean par0) {
        this.setScale(par0 ? 0.5F : 1.0F);
    }

    @Override
    protected final void setSize(float par0, float par1) {
        boolean var3 = this.ageWidth > 0.0F;
        this.ageWidth = par0;
        this.ageHeight = par1;
        if (!var3) {
            this.setScale(1.0F);
        }
    }

    protected final void setScale(float par0) {
        super.setSize(this.ageWidth * par0, this.ageHeight * par0);
    }
}
