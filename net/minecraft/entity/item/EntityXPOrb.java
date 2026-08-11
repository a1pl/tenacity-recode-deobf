package net.minecraft.entity.item;

import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityXPOrb extends Entity {
    public int xpColor;
    public int xpOrbAge;
    public int delayBeforeCanPickup;
    private int xpOrbHealth = 5;
    private int xpValue;
    private EntityPlayer closestPlayer;
    private int xpTargetColor;

    public EntityXPOrb(World par0, double par1, double par2, double par3, int par4) {
        super(par0);
        this.setSize(0.5F, 0.5F);
        this.setPosition(par1, par3, par3);
        this.rotationYaw = (float)(Math.random() * 360.0);
        this.motionX = (float)(Math.random() * 0.2F - 0.1F) * 2.0F;
        this.motionY = (float)(Math.random() * 0.2) * 2.0F;
        this.motionZ = (float)(Math.random() * 0.2F - 0.1F) * 2.0F;
        this.xpValue = par4;
    }

    @Override
    protected boolean canTriggerWalking() {
        return false;
    }

    public EntityXPOrb(World par0) {
        super(par0);
        this.setSize(0.25F, 0.25F);
    }

    @Override
    protected void entityInit() {
    }

    @Override
    public int getBrightnessForRender(float par0) {
        float var2 = 0.5F;
        var2 = MathHelper.clamp_float(var2, 0.0F, 1.0F);
        int var3 = super.getBrightnessForRender(par0);
        int var4 = var3 & 0xFF;
        int var5 = var3 >> 16 & 0xFF;
        var4 += (int)(var2 * 15.0F * 16.0F);
        if (var4 > 240) {
            var4 = 240;
        }

        return var4 | var5 << 16;
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.delayBeforeCanPickup > 0) {
            this.delayBeforeCanPickup--;
        }

        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        this.motionY -= 0.03F;
        if (this.worldObj.getBlockState(new BlockPos(this)).getBlock().getMaterial() == Material.lava) {
            this.motionY = 0.2F;
            this.motionX = (this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F;
            this.motionZ = (this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F;
            this.playSound("random.fizz", 0.4F, 2.0F + this.rand.nextFloat() * 0.4F);
        }

        this.pushOutOfBlocks(
            this.posX, (this.getEntityBoundingBox().minY + this.getEntityBoundingBox().maxY) / 2.0, this.posZ
        );
        double var1 = 8.0;
        if (this.xpTargetColor < this.xpColor - 20 + this.getEntityId() % 100) {
            if (this.closestPlayer == null || this.closestPlayer.getDistanceSqToEntity(this) > var1 * var1) {
                this.closestPlayer = this.worldObj.getClosestPlayerToEntity(this, var1);
            }

            this.xpTargetColor = this.xpColor;
        }

        if (this.closestPlayer != null && this.closestPlayer.isSpectator()) {
            this.closestPlayer = null;
        }

        if (this.closestPlayer != null) {
            double var3 = (this.closestPlayer.posX - this.posX) / var1;
            double var5 = (this.closestPlayer.posY + this.closestPlayer.getEyeHeight() - this.posY) / var1;
            double var7 = (this.closestPlayer.posZ - this.posZ) / var1;
            double var9 = Math.sqrt(var3 * var3 + var5 * var5 + var7 * var7);
            double var11 = 1.0 - var9;
            if (var11 > 0.0) {
                var11 *= var11;
                this.motionX += var3 / var9 * var11 * 0.1;
                this.motionY += var5 / var9 * var11 * 0.1;
                this.motionZ += var7 / var9 * var11 * 0.1;
            }
        }

        this.moveEntity(this.motionX, this.motionY, this.motionZ);
        float var13 = 0.98F;
        if (this.onGround) {
            var13 = this.worldObj
                    .getBlockState(
                        new BlockPos(
                            MathHelper.floor_double(this.posX),
                            MathHelper.floor_double(this.getEntityBoundingBox().minY) - 1,
                            MathHelper.floor_double(this.posZ)
                        )
                    )
                    .getBlock()
                    .slipperiness
                * 0.98F;
        }

        this.motionX *= var13;
        this.motionY *= 0.98F;
        this.motionZ *= var13;
        if (this.onGround) {
            this.motionY *= -0.9F;
        }

        this.xpColor++;
        this.xpOrbAge++;
        if (this.xpOrbAge >= 6000) {
            this.setDead();
        }
    }

    @Override
    public boolean handleWaterMovement() {
        return this.worldObj.handleMaterialAcceleration(this.getEntityBoundingBox(), Material.water, this);
    }

    @Override
    protected void dealFireDamage(int par0) {
        this.attackEntityFrom(DamageSource.inFire, par0);
    }

    @Override
    public boolean attackEntityFrom(DamageSource par0, float par1) {
        if (this.isEntityInvulnerable(par0)) {
            return false;
        }

        this.setBeenAttacked();
        this.xpOrbHealth = (int)(this.xpOrbHealth - par1);
        if (this.xpOrbHealth <= 0) {
            this.setDead();
        }

        return false;
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        par0.setShort("Health", (byte)this.xpOrbHealth);
        par0.setShort("Age", (short)this.xpOrbAge);
        par0.setShort("Value", (short)this.xpValue);
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        this.xpOrbHealth = par0.getShort("Health") & 255;
        this.xpOrbAge = par0.getShort("Age");
        this.xpValue = par0.getShort("Value");
    }

    @Override
    public void onCollideWithPlayer(EntityPlayer par0) {
        if (!this.worldObj.isRemote && this.delayBeforeCanPickup == 0 && par0.xpCooldown == 0) {
            par0.xpCooldown = 2;
            this.worldObj
                .playSoundAtEntity(
                    par0, "random.orb", 0.1F, 0.5F * ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.7F + 1.8F)
                );
            par0.onItemPickup(this, 1);
            par0.addExperience(this.xpValue);
            this.setDead();
        }
    }

    public int getXpValue() {
        return this.xpValue;
    }

    public int getTextureByXP() {
        return this.xpValue >= 2477
            ? 10
            : (
                this.xpValue >= 1237
                    ? 9
                    : (
                        this.xpValue >= 617
                            ? 8
                            : (
                                this.xpValue >= 307
                                    ? 7
                                    : (
                                        this.xpValue >= 149
                                            ? 6
                                            : (
                                                this.xpValue >= 73
                                                    ? 5
                                                    : (
                                                        this.xpValue >= 37
                                                            ? 4
                                                            : (
                                                                this.xpValue >= 17
                                                                    ? 3
                                                                    : (
                                                                        this.xpValue >= 7
                                                                            ? 2
                                                                            : (this.xpValue >= 3 ? 1 : 0)
                                                                    )
                                                            )
                                                    )
                                            )
                                    )
                            )
                    )
            );
    }

    public static int getXPSplit(int par0) {
        return par0 >= 2477
            ? 2477
            : (
                par0 >= 1237
                    ? 1237
                    : (
                        par0 >= 617
                            ? 617
                            : (
                                par0 >= 307
                                    ? 307
                                    : (
                                        par0 >= 149
                                            ? 149
                                            : (
                                                par0 >= 73
                                                    ? 73
                                                    : (
                                                        par0 >= 37
                                                            ? 37
                                                            : (par0 >= 17 ? 17 : (par0 >= 7 ? 7 : (par0 >= 3 ? 3 : 1)))
                                                    )
                                            )
                                    )
                            )
                    )
            );
    }

    @Override
    public boolean canAttackWithItem() {
        return false;
    }
}
