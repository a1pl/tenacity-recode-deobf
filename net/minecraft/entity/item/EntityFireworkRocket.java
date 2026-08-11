package net.minecraft.entity.item;

import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityFireworkRocket extends Entity {
    private int fireworkAge;
    private int lifetime;

    public EntityFireworkRocket(World par0) {
        super(par0);
        this.setSize(0.25F, 0.25F);
    }

    @Override
    protected void entityInit() {
        this.dataWatcher.addObjectByDataType(8, 5);
    }

    @Override
    public boolean isInRangeToRenderDist(double par0) {
        return par0 < 4096.0;
    }

    public EntityFireworkRocket(World par0, double par1, double par2, double par3, ItemStack par4) {
        super(par0);
        this.fireworkAge = 0;
        this.setSize(0.25F, 0.25F);
        this.setPosition(par1, par3, par3);
        byte var9 = 1;
        if (par4 != null && par4.hasTagCompound()) {
            this.dataWatcher.updateObject(8, par4);
            NBTTagCompound var10 = par4.getTagCompound();
            NBTTagCompound var11 = var10.getCompoundTag("Fireworks");
            if (var11 != null) {
                var9 += var11.getByte("Flight");
            }
        }

        this.motionX = this.rand.nextGaussian() * 0.001;
        this.motionZ = this.rand.nextGaussian() * 0.001;
        this.motionY = 0.05;
        this.lifetime = 10 * var9 + this.rand.nextInt(6) + this.rand.nextInt(7);
    }

    @Override
    public void setVelocity(double par0, double par1, double par2) {
        this.motionX = par0;
        this.motionY = par2;
        this.motionZ = par2;
        if (this.prevRotationPitch == 0.0F && this.prevRotationYaw == 0.0F) {
            float var7 = MathHelper.sqrt_double(par0 * par0 + par2 * par2);
            this.prevRotationYaw = this.rotationYaw = (float)(MathHelper.atan2(par0, par2) * 180.0 / Math.PI);
            this.prevRotationPitch = this.rotationPitch = (float)(MathHelper.atan2(par2, var7) * 180.0 / Math.PI);
        }
    }

    @Override
    public void onUpdate() {
        this.lastTickPosX = this.posX;
        this.lastTickPosY = this.posY;
        this.lastTickPosZ = this.posZ;
        super.onUpdate();
        this.motionX *= 1.15;
        this.motionZ *= 1.15;
        this.motionY += 0.04;
        this.moveEntity(this.motionX, this.motionY, this.motionZ);
        float var1 = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ);
        this.rotationYaw = (float)(MathHelper.atan2(this.motionX, this.motionZ) * 180.0 / Math.PI);
        this.rotationPitch = (float)(MathHelper.atan2(this.motionY, var1) * 180.0 / Math.PI);

        while (this.rotationPitch - this.prevRotationPitch < -180.0F) {
            this.prevRotationPitch -= 360.0F;
        }

        while (this.rotationPitch - this.prevRotationPitch >= 180.0F) {
            this.prevRotationPitch += 360.0F;
        }

        while (this.rotationYaw - this.prevRotationYaw < -180.0F) {
            this.prevRotationYaw -= 360.0F;
        }

        while (this.rotationYaw - this.prevRotationYaw >= 180.0F) {
            this.prevRotationYaw += 360.0F;
        }

        this.rotationPitch = this.prevRotationPitch + (this.rotationPitch - this.prevRotationPitch) * 0.2F;
        this.rotationYaw = this.prevRotationYaw + (this.rotationYaw - this.prevRotationYaw) * 0.2F;
        if (this.fireworkAge == 0 && !this.isSilent()) {
            this.worldObj.playSoundAtEntity(this, "fireworks.launch", 3.0F, 1.0F);
        }

        this.fireworkAge++;
        if (this.worldObj.isRemote && this.fireworkAge % 2 < 2) {
            this.worldObj
                .spawnParticle(
                    EnumParticleTypes.FIREWORKS_SPARK,
                    this.posX,
                    this.posY - 0.3,
                    this.posZ,
                    this.rand.nextGaussian() * 0.05,
                    -this.motionY * 0.5,
                    this.rand.nextGaussian() * 0.05
                );
        }

        if (!this.worldObj.isRemote && this.fireworkAge > this.lifetime) {
            this.worldObj.setEntityState(this, (byte)17);
            this.setDead();
        }
    }

    @Override
    public void handleStatusUpdate(byte par0) {
        if (par0 == 17 && this.worldObj.isRemote) {
            ItemStack var2 = this.dataWatcher.getWatchableObjectItemStack(8);
            NBTTagCompound var3 = null;
            if (var2 != null && var2.hasTagCompound()) {
                var3 = var2.getTagCompound().getCompoundTag("Fireworks");
            }

            this.worldObj
                .makeFireworks(this.posX, this.posY, this.posZ, this.motionX, this.motionY, this.motionZ, var3);
        }

        super.handleStatusUpdate(par0);
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        par0.setInteger("Life", this.fireworkAge);
        par0.setInteger("LifeTime", this.lifetime);
        ItemStack var2 = this.dataWatcher.getWatchableObjectItemStack(8);
        if (var2 != null) {
            NBTTagCompound var3 = new NBTTagCompound();
            var2.writeToNBT(var3);
            par0.setTag("FireworksItem", var3);
        }
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        this.fireworkAge = par0.getInteger("Life");
        this.lifetime = par0.getInteger("LifeTime");
        NBTTagCompound var2 = par0.getCompoundTag("FireworksItem");
        if (var2 != null) {
            ItemStack var3 = ItemStack.loadItemStackFromNBT(var2);
            if (var3 != null) {
                this.dataWatcher.updateObject(8, var3);
            }
        }
    }

    @Override
    public float getBrightness(float par0) {
        return super.getBrightness(par0);
    }

    @Override
    public int getBrightnessForRender(float par0) {
        return super.getBrightnessForRender(par0);
    }

    @Override
    public boolean canAttackWithItem() {
        return false;
    }
}
