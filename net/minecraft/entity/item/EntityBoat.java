package net.minecraft.entity.item;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityBoat extends Entity {
    private boolean isBoatEmpty = true;
    private double speedMultiplier = 0.07;
    private int boatPosRotationIncrements;
    private double boatX;
    private double boatY;
    private double boatZ;
    private double boatYaw;
    private double boatPitch;
    private double velocityX;
    private double velocityY;
    private double velocityZ;

    public EntityBoat(World par0) {
        super(par0);
        this.preventEntitySpawning = true;
        this.setSize(1.5F, 0.6F);
    }

    @Override
    protected boolean canTriggerWalking() {
        return false;
    }

    @Override
    protected void entityInit() {
        this.dataWatcher.addObject(17, new Integer(0));
        this.dataWatcher.addObject(18, new Integer(1));
        this.dataWatcher.addObject(19, new Float(0.0F));
    }

    @Override
    public AxisAlignedBB getCollisionBox(Entity par0) {
        return par0.getEntityBoundingBox();
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox() {
        return this.getEntityBoundingBox();
    }

    @Override
    public boolean canBePushed() {
        return true;
    }

    public EntityBoat(World par0, double par1, double par2, double par3) {
        this(par0);
        this.setPosition(par1, par3, par3);
        this.motionX = 0.0;
        this.motionY = 0.0;
        this.motionZ = 0.0;
        this.prevPosX = par1;
        this.prevPosY = par3;
        this.prevPosZ = par3;
    }

    @Override
    public double getMountedYOffset() {
        return -0.3;
    }

    @Override
    public boolean attackEntityFrom(DamageSource par0, float par1) {
        if (this.isEntityInvulnerable(par0)) {
            return false;
        }

        if (!this.worldObj.isRemote && !this.isDead) {
            if (this.riddenByEntity != null
                && this.riddenByEntity == par0.getEntity()
                && par0 instanceof EntityDamageSourceIndirect) {
                return false;
            }

            this.setForwardDirection(-this.getForwardDirection());
            this.setTimeSinceHit(10);
            this.setDamageTaken(this.getDamageTaken() + par1 * 10.0F);
            this.setBeenAttacked();
            boolean var3 = par0.getEntity() instanceof EntityPlayer
                && ((EntityPlayer)par0.getEntity()).capabilities.isCreativeMode;
            if (var3 || this.getDamageTaken() > 40.0F) {
                if (this.riddenByEntity != null) {
                    this.riddenByEntity.mountEntity(this);
                }

                if (!var3 && this.worldObj.getGameRules().getBoolean("doEntityDrops")) {
                    this.dropItemWithOffset(Items.boat, 1, 0.0F);
                }

                this.setDead();
            }

            return true;
        } else {
            return true;
        }
    }

    @Override
    public void performHurtAnimation() {
        this.setForwardDirection(-this.getForwardDirection());
        this.setTimeSinceHit(10);
        this.setDamageTaken(this.getDamageTaken() * 11.0F);
    }

    @Override
    public boolean canBeCollidedWith() {
        return !this.isDead;
    }

    @Override
    public void setPositionAndRotation2(
        double par0, double par1, double par2, float par3, float par4, int par5, boolean par6
    ) {
        if (par6 && this.riddenByEntity != null) {
            this.prevPosX = this.posX = par0;
            this.prevPosY = this.posY = par2;
            this.prevPosZ = this.posZ = (double)par4;
            this.rotationYaw = (float)par6;
            this.rotationPitch = par4;
            this.boatPosRotationIncrements = 0;
            this.setPosition(par0, par2, (double)par4);
            this.motionX = this.velocityX = 0.0;
            this.motionY = this.velocityY = 0.0;
            this.motionZ = this.velocityZ = 0.0;
        } else {
            if (this.isBoatEmpty) {
                this.boatPosRotationIncrements = par5 + 5;
            } else {
                double var11 = par0 - this.posX;
                double var13 = par2 - this.posY;
                double var15 = par4 - this.posZ;
                double var17 = var11 * var11 + var13 * var13 + var15 * var15;
                if (var17 <= 1.0) {
                    return;
                }

                this.boatPosRotationIncrements = 3;
            }

            this.boatX = par0;
            this.boatY = par2;
            this.boatZ = (double)par4;
            this.boatYaw = par6;
            this.boatPitch = par4;
            this.motionX = this.velocityX;
            this.motionY = this.velocityY;
            this.motionZ = this.velocityZ;
        }
    }

    @Override
    public void setVelocity(double par0, double par1, double par2) {
        this.velocityX = this.motionX = par0;
        this.velocityY = this.motionY = par2;
        this.velocityZ = this.motionZ = par2;
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.getTimeSinceHit() > 0) {
            this.setTimeSinceHit(this.getTimeSinceHit() - 1);
        }

        if (this.getDamageTaken() > 0.0F) {
            this.setDamageTaken(this.getDamageTaken() - 1.0F);
        }

        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        byte var1 = 5;
        double var2 = 0.0;

        for (int var4 = 0; var4 < var1; var4++) {
            double var5 = this.getEntityBoundingBox().minY
                + (this.getEntityBoundingBox().maxY - this.getEntityBoundingBox().minY) * (var4 + 0) / var1
                - 0.125;
            double var7 = this.getEntityBoundingBox().minY
                + (this.getEntityBoundingBox().maxY - this.getEntityBoundingBox().minY) * (var4 + 1) / var1
                - 0.125;
            AxisAlignedBB var9 = new AxisAlignedBB(
                this.getEntityBoundingBox().minX,
                var5,
                this.getEntityBoundingBox().minZ,
                this.getEntityBoundingBox().maxX,
                var7,
                this.getEntityBoundingBox().maxZ
            );
            if (this.worldObj.isAABBInMaterial(var9, Material.water)) {
                var2 += 1.0 / var1;
            }
        }

        double var19 = Math.sqrt(this.motionX * this.motionX + this.motionZ * this.motionZ);
        if (var19 > 0.2975) {
            double var6 = Math.cos(this.rotationYaw * Math.PI / 180.0);
            double var8 = Math.sin(this.rotationYaw * Math.PI / 180.0);

            for (int var10 = 0; var10 < 1.0 + var19 * 60.0; var10++) {
                double var11 = this.rand.nextFloat() * 2.0F - 1.0F;
                double var13 = (this.rand.nextInt(2) * 2 - 1) * 0.7;
                if (this.rand.nextBoolean()) {
                    double var15 = this.posX - var6 * var11 * 0.8 + var8 * var13;
                    double var17 = this.posZ - var8 * var11 * 0.8 - var6 * var13;
                    this.worldObj
                        .spawnParticle(
                            EnumParticleTypes.WATER_SPLASH,
                            var15,
                            this.posY - 0.125,
                            var17,
                            this.motionX,
                            this.motionY,
                            this.motionZ
                        );
                } else {
                    double var43 = this.posX + var6 + var8 * var11 * 0.7;
                    double var44 = this.posZ + var8 - var6 * var11 * 0.7;
                    this.worldObj
                        .spawnParticle(
                            EnumParticleTypes.WATER_SPLASH,
                            var43,
                            this.posY - 0.125,
                            var44,
                            this.motionX,
                            this.motionY,
                            this.motionZ
                        );
                }
            }
        }

        if (this.worldObj.isRemote && this.isBoatEmpty) {
            if (this.boatPosRotationIncrements > 0) {
                double var23 = this.posX + (this.boatX - this.posX) / this.boatPosRotationIncrements;
                double var31 = this.posY + (this.boatY - this.posY) / this.boatPosRotationIncrements;
                double var36 = this.posZ + (this.boatZ - this.posZ) / this.boatPosRotationIncrements;
                double var40 = MathHelper.wrapAngleTo180_double(this.boatYaw - this.rotationYaw);
                this.rotationYaw = (float)(this.rotationYaw + var40 / this.boatPosRotationIncrements);
                this.rotationPitch = (float)(
                    this.rotationPitch + (this.boatPitch - this.rotationPitch) / this.boatPosRotationIncrements
                );
                this.boatPosRotationIncrements--;
                this.setPosition(var23, var31, var36);
                this.setRotation(this.rotationYaw, this.rotationPitch);
            } else {
                double var24 = this.posX + this.motionX;
                double var32 = this.posY + this.motionY;
                double var37 = this.posZ + this.motionZ;
                this.setPosition(var24, var32, var37);
                if (this.onGround) {
                    this.motionX *= 0.5;
                    this.motionY *= 0.5;
                    this.motionZ *= 0.5;
                }

                this.motionX *= 0.99F;
                this.motionY *= 0.95F;
                this.motionZ *= 0.99F;
            }
        } else {
            if (var2 < 1.0) {
                double var20 = var2 * 2.0 - 1.0;
                this.motionY += 0.04F * var20;
            } else {
                if (this.motionY < 0.0) {
                    this.motionY /= 2.0;
                }

                this.motionY += 0.007F;
            }

            if (this.riddenByEntity instanceof EntityLivingBase) {
                EntityLivingBase var21 = (EntityLivingBase)this.riddenByEntity;
                float var25 = this.riddenByEntity.rotationYaw + -var21.moveStrafing * 90.0F;
                this.motionX = this.motionX
                    + -Math.sin(var25 * (float) Math.PI / 180.0F) * this.speedMultiplier * var21.moveForward * 0.05F;
                this.motionZ = this.motionZ
                    + Math.cos(var25 * (float) Math.PI / 180.0F) * this.speedMultiplier * var21.moveForward * 0.05F;
            }

            double var22 = Math.sqrt(this.motionX * this.motionX + this.motionZ * this.motionZ);
            if (var22 > 0.35) {
                double var26 = 0.35 / var22;
                this.motionX *= var26;
                this.motionZ *= var26;
                var22 = 0.35;
            }

            if (var22 > var19 && this.speedMultiplier < 0.35) {
                this.speedMultiplier = this.speedMultiplier + (0.35 - this.speedMultiplier) / 35.0;
                if (this.speedMultiplier > 0.35) {
                    this.speedMultiplier = 0.35;
                }
            } else {
                this.speedMultiplier = this.speedMultiplier - (this.speedMultiplier - 0.07) / 35.0;
                if (this.speedMultiplier < 0.07) {
                    this.speedMultiplier = 0.07;
                }
            }

            for (int var27 = 0; var27 < 4; var27++) {
                int var33 = MathHelper.floor_double(this.posX + (var27 % 2 - 0.5) * 0.8);
                int var34 = MathHelper.floor_double(this.posZ + (var27 / 2 - 0.5) * 0.8);

                for (int var38 = 0; var38 < 2; var38++) {
                    int var12 = MathHelper.floor_double(this.posY) + var38;
                    BlockPos var41 = new BlockPos(var33, var12, var34);
                    Block var14 = this.worldObj.getBlockState(var41).getBlock();
                    if (var14 == Blocks.snow_layer) {
                        this.worldObj.setBlockToAir(var41);
                        this.isCollidedHorizontally = false;
                    } else if (var14 == Blocks.waterlily) {
                        this.worldObj.destroyBlock(var41, true);
                        this.isCollidedHorizontally = false;
                    }
                }
            }

            if (this.onGround) {
                this.motionX *= 0.5;
                this.motionY *= 0.5;
                this.motionZ *= 0.5;
            }

            this.moveEntity(this.motionX, this.motionY, this.motionZ);
            if (this.isCollidedHorizontally && var19 > 0.2975) {
                if (!this.worldObj.isRemote && !this.isDead) {
                    this.setDead();
                    if (this.worldObj.getGameRules().getBoolean("doEntityDrops")) {
                        for (int var28 = 0; var28 < 3; var28++) {
                            this.dropItemWithOffset(Item.getItemFromBlock(Blocks.planks), 1, 0.0F);
                        }

                        for (int var29 = 0; var29 < 2; var29++) {
                            this.dropItemWithOffset(Items.stick, 1, 0.0F);
                        }
                    }
                }
            } else {
                this.motionX *= 0.99F;
                this.motionY *= 0.95F;
                this.motionZ *= 0.99F;
            }

            this.rotationPitch = 0.0F;
            double var30 = this.rotationYaw;
            double var35 = this.prevPosX - this.posX;
            double var39 = this.prevPosZ - this.posZ;
            if (var35 * var35 + var39 * var39 > 0.001) {
                var30 = (float)(MathHelper.atan2(var39, var35) * 180.0 / Math.PI);
            }

            double var42 = MathHelper.wrapAngleTo180_double(var30 - this.rotationYaw);
            if (var42 > 20.0) {
                var42 = 20.0;
            }

            if (var42 < -20.0) {
                var42 = -20.0;
            }

            this.rotationYaw = (float)(this.rotationYaw + var42);
            this.setRotation(this.rotationYaw, this.rotationPitch);
            if (!this.worldObj.isRemote) {
                List var16 = this.worldObj
                    .getEntitiesWithinAABBExcludingEntity(this, this.getEntityBoundingBox().expand(0.2F, 0.0, 0.2F));
                if (var16 != null && !var16.isEmpty()) {
                    for (int var45 = 0; var45 < var16.size(); var45++) {
                        Entity var18 = (Entity)var16.get(var45);
                        if (var18 != this.riddenByEntity && var18.canBePushed() && var18 instanceof EntityBoat) {
                            var18.applyEntityCollision(this);
                        }
                    }
                }

                if (this.riddenByEntity != null && this.riddenByEntity.isDead) {
                    this.riddenByEntity = null;
                }
            }
        }
    }

    @Override
    public void updateRiderPosition() {
        if (this.riddenByEntity != null) {
            double var1 = Math.cos(this.rotationYaw * Math.PI / 180.0) * 0.4;
            double var3 = Math.sin(this.rotationYaw * Math.PI / 180.0) * 0.4;
            this.riddenByEntity
                .setPosition(
                    this.posX + var1,
                    this.posY + this.getMountedYOffset() + this.riddenByEntity.getYOffset(),
                    this.posZ + var3
                );
        }
    }

    @Override
    protected void writeEntityToNBT(NBTTagCompound par0) {
    }

    @Override
    protected void readEntityFromNBT(NBTTagCompound par0) {
    }

    @Override
    public boolean interactFirst(EntityPlayer par0) {
        if (this.riddenByEntity != null && this.riddenByEntity instanceof EntityPlayer && this.riddenByEntity != par0) {
            return true;
        }

        if (!this.worldObj.isRemote) {
            par0.mountEntity(this);
        }

        return true;
    }

    @Override
    protected void updateFallState(double par0, boolean par1, Block par2, BlockPos par3) {
        if (par2) {
            if (this.fallDistance > 3.0F) {
                this.fall(this.fallDistance, 1.0F);
                if (!this.worldObj.isRemote && !this.isDead) {
                    this.setDead();
                    if (this.worldObj.getGameRules().getBoolean("doEntityDrops")) {
                        for (int var6 = 0; var6 < 3; var6++) {
                            this.dropItemWithOffset(Item.getItemFromBlock(Blocks.planks), 1, 0.0F);
                        }

                        for (int var7 = 0; var7 < 2; var7++) {
                            this.dropItemWithOffset(Items.stick, 1, 0.0F);
                        }
                    }
                }

                this.fallDistance = 0.0F;
            }
        } else if (this.worldObj.getBlockState(new BlockPos(this).down()).getBlock().getMaterial() != Material.water
            && par0 < 0.0) {
            this.fallDistance = (float)(this.fallDistance - par0);
        }
    }

    public void setDamageTaken(float par0) {
        this.dataWatcher.updateObject(19, par0);
    }

    public float getDamageTaken() {
        return this.dataWatcher.getWatchableObjectFloat(19);
    }

    public void setTimeSinceHit(int par0) {
        this.dataWatcher.updateObject(17, par0);
    }

    public int getTimeSinceHit() {
        return this.dataWatcher.getWatchableObjectInt(17);
    }

    public void setForwardDirection(int par0) {
        this.dataWatcher.updateObject(18, par0);
    }

    public int getForwardDirection() {
        return this.dataWatcher.getWatchableObjectInt(18);
    }

    public void setIsBoatEmpty(boolean par0) {
        this.isBoatEmpty = par0;
    }
}
