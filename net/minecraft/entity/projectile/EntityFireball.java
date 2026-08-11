package net.minecraft.entity.projectile;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public abstract class EntityFireball extends Entity {
    private int xTile = -1;
    private int yTile = -1;
    private int zTile = -1;
    private Block inTile;
    private boolean inGround;
    public EntityLivingBase shootingEntity;
    private int ticksAlive;
    private int ticksInAir;
    public double accelerationX;
    public double accelerationY;
    public double accelerationZ;

    public EntityFireball(World par0) {
        super(par0);
        this.setSize(1.0F, 1.0F);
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

    public EntityFireball(World par0, double par1, double par2, double par3, double par4, double par5, double par6) {
        super(par0);
        this.setSize(1.0F, 1.0F);
        this.setLocationAndAngles(par1, par3, par5, this.rotationYaw, this.rotationPitch);
        this.setPosition(par1, par3, par5);
        double var14 = MathHelper.sqrt_double(par4 * par4 + par5 * par5 + par6 * par6);
        this.accelerationX = par4 / var14 * 0.1;
        this.accelerationY = par5 / var14 * 0.1;
        this.accelerationZ = par6 / var14 * 0.1;
    }

    public EntityFireball(World par0, EntityLivingBase par1, double par2, double par3, double par4) {
        super(par0);
        this.shootingEntity = par1;
        this.setSize(1.0F, 1.0F);
        this.setLocationAndAngles(par1.posX, par1.posY, par1.posZ, par1.rotationYaw, par1.rotationPitch);
        this.setPosition(this.posX, this.posY, this.posZ);
        this.motionX = this.motionY = this.motionZ = 0.0;
        par2 += this.rand.nextGaussian() * 0.4;
        par4 += this.rand.nextGaussian() * 0.4;
        par4 += this.rand.nextGaussian() * 0.4;
        double var9 = MathHelper.sqrt_double(par2 * par2 + par4 * par4 + par4 * par4);
        this.accelerationX = par2 / var9 * 0.1;
        this.accelerationY = par4 / var9 * 0.1;
        this.accelerationZ = par4 / var9 * 0.1;
    }

    @Override
    public void onUpdate() {
        if (this.worldObj.isRemote
            || (this.shootingEntity == null || !this.shootingEntity.isDead)
                && this.worldObj.isBlockLoaded(new BlockPos(this))) {
            super.onUpdate();
            this.setFire(1);
            if (this.inGround) {
                if (this.worldObj.getBlockState(new BlockPos(this.xTile, this.yTile, this.zTile)).getBlock()
                    == this.inTile) {
                    this.ticksAlive++;
                    if (this.ticksAlive == 600) {
                        this.setDead();
                    }

                    return;
                }

                this.inGround = false;
                this.motionX = this.motionX * (this.rand.nextFloat() * 0.2F);
                this.motionY = this.motionY * (this.rand.nextFloat() * 0.2F);
                this.motionZ = this.motionZ * (this.rand.nextFloat() * 0.2F);
                this.ticksAlive = 0;
                this.ticksInAir = 0;
            } else {
                this.ticksInAir++;
            }

            Vec3 var1 = new Vec3(this.posX, this.posY, this.posZ);
            Vec3 var2 = new Vec3(this.posX + this.motionX, this.posY + this.motionY, this.posZ + this.motionZ);
            MovingObjectPosition var3 = this.worldObj.rayTraceBlocks(var1, var2);
            var1 = new Vec3(this.posX, this.posY, this.posZ);
            var2 = new Vec3(this.posX + this.motionX, this.posY + this.motionY, this.posZ + this.motionZ);
            if (var3 != null) {
                var2 = new Vec3(var3.hitVec.xCoord, var3.hitVec.yCoord, var3.hitVec.zCoord);
            }

            Entity var4 = null;
            List var5 = this.worldObj
                .getEntitiesWithinAABBExcludingEntity(
                    this,
                    this.getEntityBoundingBox()
                        .addCoord(this.motionX, this.motionY, this.motionZ)
                        .expand(1.0, 1.0, 1.0)
                );
            double var6 = 0.0;

            for (int var8 = 0; var8 < var5.size(); var8++) {
                Entity var9 = (Entity)var5.get(var8);
                if (var9.canBeCollidedWith() && (!var9.isEntityEqual(this.shootingEntity) || this.ticksInAir >= 25)) {
                    float var10 = 0.3F;
                    AxisAlignedBB var11 = var9.getEntityBoundingBox().expand(var10, var10, var10);
                    MovingObjectPosition var12 = var11.calculateIntercept(var1, var2);
                    if (var12 != null) {
                        double var13 = var1.squareDistanceTo(var12.hitVec);
                        if (var13 < var6 || var6 == 0.0) {
                            var4 = var9;
                            var6 = var13;
                        }
                    }
                }
            }

            if (var4 != null) {
                var3 = new MovingObjectPosition(var4);
            }

            if (var3 != null) {
                this.onImpact(var3);
            }

            this.posX = this.posX + this.motionX;
            this.posY = this.posY + this.motionY;
            this.posZ = this.posZ + this.motionZ;
            float var17 = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ);
            this.rotationYaw = (float)(MathHelper.atan2(this.motionZ, this.motionX) * 180.0 / Math.PI) + 90.0F;
            this.rotationPitch = (float)(MathHelper.atan2(var17, this.motionY) * 180.0 / Math.PI) - 90.0F;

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
            float var18 = this.getMotionFactor();
            if (this.isInWater()) {
                for (int var19 = 0; var19 < 4; var19++) {
                    float var20 = 0.25F;
                    this.worldObj
                        .spawnParticle(
                            EnumParticleTypes.WATER_BUBBLE,
                            this.posX - this.motionX * var20,
                            this.posY - this.motionY * var20,
                            this.posZ - this.motionZ * var20,
                            this.motionX,
                            this.motionY,
                            this.motionZ
                        );
                }

                var18 = 0.8F;
            }

            this.motionX = this.motionX + this.accelerationX;
            this.motionY = this.motionY + this.accelerationY;
            this.motionZ = this.motionZ + this.accelerationZ;
            this.motionX *= var18;
            this.motionY *= var18;
            this.motionZ *= var18;
            this.worldObj
                .spawnParticle(EnumParticleTypes.SMOKE_NORMAL, this.posX, this.posY + 0.5, this.posZ, 0.0, 0.0, 0.0);
            this.setPosition(this.posX, this.posY, this.posZ);
        } else {
            this.setDead();
        }
    }

    protected float getMotionFactor() {
        return 0.95F;
    }

    protected abstract void onImpact(MovingObjectPosition par0);

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        par0.setShort("xTile", (short)this.xTile);
        par0.setShort("yTile", (short)this.yTile);
        par0.setShort("zTile", (short)this.zTile);
        ResourceLocation var2 = Block.blockRegistry.getNameForObject(this.inTile);
        par0.setString("inTile", var2 == null ? "" : var2.toString());
        par0.setByte("inGround", (byte)(this.inGround ? 1 : 0));
        par0.setTag("direction", this.newDoubleNBTList(this.motionX, this.motionY, this.motionZ));
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        this.xTile = par0.getShort("xTile");
        this.yTile = par0.getShort("yTile");
        this.zTile = par0.getShort("zTile");
        if (par0.hasKey("inTile", 8)) {
            this.inTile = Block.getBlockFromName(par0.getString("inTile"));
        } else {
            this.inTile = Block.getBlockById(par0.getByte("inTile") & 255);
        }

        this.inGround = par0.getByte("inGround") == 1;
        if (par0.hasKey("direction", 9)) {
            NBTTagList var2 = par0.getTagList("direction", 6);
            this.motionX = var2.getDoubleAt(0);
            this.motionY = var2.getDoubleAt(1);
            this.motionZ = var2.getDoubleAt(2);
        } else {
            this.setDead();
        }
    }

    @Override
    public boolean canBeCollidedWith() {
        return true;
    }

    @Override
    public float getCollisionBorderSize() {
        return 1.0F;
    }

    @Override
    public boolean attackEntityFrom(DamageSource par0, float par1) {
        if (this.isEntityInvulnerable(par0)) {
            return false;
        }

        this.setBeenAttacked();
        if (par0.getEntity() != null) {
            Vec3 var3 = par0.getEntity().getLookVec();
            if (var3 != null) {
                this.motionX = var3.xCoord;
                this.motionY = var3.yCoord;
                this.motionZ = var3.zCoord;
                this.accelerationX = this.motionX * 0.1;
                this.accelerationY = this.motionY * 0.1;
                this.accelerationZ = this.motionZ * 0.1;
            }

            if (par0.getEntity() instanceof EntityLivingBase) {
                this.shootingEntity = (EntityLivingBase)par0.getEntity();
            }

            return true;
        } else {
            return false;
        }
    }

    @Override
    public float getBrightness(float par0) {
        return 1.0F;
    }

    @Override
    public int getBrightnessForRender(float par0) {
        return 15728880;
    }
}
