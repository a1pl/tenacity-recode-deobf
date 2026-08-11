package net.minecraft.entity.item;

import net.minecraft.entity.Entity;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityEnderEye extends Entity {
    private double targetX;
    private double targetY;
    private double targetZ;
    private int despawnTimer;
    private boolean shatterOrDrop;

    public EntityEnderEye(World par0) {
        super(par0);
        this.setSize(0.25F, 0.25F);
    }

    @Override
    protected void entityInit() {
    }

    @Override
    public boolean isInRangeToRenderDist(double par0) {
        double var3 = this.getEntityBoundingBox().getAverageEdgeLength() * 4.0;
        if (Double.isNaN(var3)) {
            var3 = 4.0;
        }

        var3 *= 64.0;
        return par0 < var3 * var3;
    }

    public EntityEnderEye(World par0, double par1, double par2, double par3) {
        super(par0);
        this.despawnTimer = 0;
        this.setSize(0.25F, 0.25F);
        this.setPosition(par1, par3, par3);
    }

    public void moveTowards(BlockPos par0) {
        double var2 = par0.getX();
        int var4 = par0.getY();
        double var5 = par0.getZ();
        double var7 = var2 - this.posX;
        double var9 = var5 - this.posZ;
        float var11 = MathHelper.sqrt_double(var7 * var7 + var9 * var9);
        if (var11 > 12.0F) {
            this.targetX = this.posX + var7 / var11 * 12.0;
            this.targetZ = this.posZ + var9 / var11 * 12.0;
            this.targetY = this.posY + 8.0;
        } else {
            this.targetX = var2;
            this.targetY = var4;
            this.targetZ = var5;
        }

        this.despawnTimer = 0;
        this.shatterOrDrop = this.rand.nextInt(5) > 0;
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
        this.posX = this.posX + this.motionX;
        this.posY = this.posY + this.motionY;
        this.posZ = this.posZ + this.motionZ;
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
        if (!this.worldObj.isRemote) {
            double var2 = this.targetX - this.posX;
            double var4 = this.targetZ - this.posZ;
            float var6 = (float)Math.sqrt(var2 * var2 + var4 * var4);
            float var7 = (float)MathHelper.atan2(var4, var2);
            double var8 = var1 + (var6 - var1) * 0.0025;
            if (var6 < 1.0F) {
                var8 *= 0.8;
                this.motionY *= 0.8;
            }

            this.motionX = Math.cos(var7) * var8;
            this.motionZ = Math.sin(var7) * var8;
            if (this.posY < this.targetY) {
                this.motionY = this.motionY + (1.0 - this.motionY) * 0.015F;
            } else {
                this.motionY = this.motionY + (-1.0 - this.motionY) * 0.015F;
            }
        }

        float var10 = 0.25F;
        if (this.isInWater()) {
            for (int var3 = 0; var3 < 4; var3++) {
                this.worldObj
                    .spawnParticle(
                        EnumParticleTypes.WATER_BUBBLE,
                        this.posX - this.motionX * var10,
                        this.posY - this.motionY * var10,
                        this.posZ - this.motionZ * var10,
                        this.motionX,
                        this.motionY,
                        this.motionZ
                    );
            }
        } else {
            this.worldObj
                .spawnParticle(
                    EnumParticleTypes.PORTAL,
                    this.posX - this.motionX * var10 + this.rand.nextDouble() * 0.6 - 0.3,
                    this.posY - this.motionY * var10 - 0.5,
                    this.posZ - this.motionZ * var10 + this.rand.nextDouble() * 0.6 - 0.3,
                    this.motionX,
                    this.motionY,
                    this.motionZ
                );
        }

        if (!this.worldObj.isRemote) {
            this.setPosition(this.posX, this.posY, this.posZ);
            this.despawnTimer++;
            if (this.despawnTimer > 80 && !this.worldObj.isRemote) {
                this.setDead();
                if (this.shatterOrDrop) {
                    this.worldObj
                        .spawnEntityInWorld(
                            new EntityItem(
                                this.worldObj, this.posX, this.posY, this.posZ, new ItemStack(Items.ender_eye)
                            )
                        );
                } else {
                    this.worldObj.playAuxSFX(2003, new BlockPos(this), 0);
                }
            }
        }
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
    }

    @Override
    public float getBrightness(float par0) {
        return 1.0F;
    }

    @Override
    public int getBrightnessForRender(float par0) {
        return 15728880;
    }

    @Override
    public boolean canAttackWithItem() {
        return false;
    }
}
