package net.minecraft.entity.projectile;

import java.util.List;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IProjectile;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

public abstract class EntityThrowable extends Entity implements IProjectile {
    private int xTile = -1;
    private int yTile = -1;
    private int zTile = -1;
    private Block inTile;
    protected boolean inGround;
    public int throwableShake;
    private EntityLivingBase thrower;
    private String throwerName;
    private int ticksInGround;
    private int ticksInAir;

    public EntityThrowable(World par0) {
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

    public EntityThrowable(World par0, EntityLivingBase par1) {
        super(par0);
        this.thrower = par1;
        this.setSize(0.25F, 0.25F);
        this.setLocationAndAngles(
            par1.posX, par1.posY + par1.getEyeHeight(), par1.posZ, par1.rotationYaw, par1.rotationPitch
        );
        this.posX = this.posX - MathHelper.cos(this.rotationYaw / 180.0F * (float) Math.PI) * 0.16F;
        this.posY -= 0.1F;
        this.posZ = this.posZ - MathHelper.sin(this.rotationYaw / 180.0F * (float) Math.PI) * 0.16F;
        this.setPosition(this.posX, this.posY, this.posZ);
        float var3 = 0.4F;
        this.motionX = -MathHelper.sin(this.rotationYaw / 180.0F * (float) Math.PI)
            * MathHelper.cos(this.rotationPitch / 180.0F * (float) Math.PI)
            * var3;
        this.motionZ = MathHelper.cos(this.rotationYaw / 180.0F * (float) Math.PI)
            * MathHelper.cos(this.rotationPitch / 180.0F * (float) Math.PI)
            * var3;
        this.motionY = -MathHelper.sin((this.rotationPitch + this.getInaccuracy()) / 180.0F * (float) Math.PI) * var3;
        this.setThrowableHeading(this.motionX, this.motionY, this.motionZ, this.getVelocity(), 1.0F);
    }

    public EntityThrowable(World par0, double par1, double par2, double par3) {
        super(par0);
        this.ticksInGround = 0;
        this.setSize(0.25F, 0.25F);
        this.setPosition(par1, par3, par3);
    }

    protected float getVelocity() {
        return 1.5F;
    }

    protected float getInaccuracy() {
        return 0.0F;
    }

    @Override
    public void setThrowableHeading(double par0, double par1, double par2, float par3, float par4) {
        float var9 = MathHelper.sqrt_double(par0 * par0 + par2 * par2 + par4 * par4);
        par0 /= var9;
        par2 /= var9;
        par4 /= var9;
        par0 += this.rand.nextGaussian() * 0.0075F * par4;
        par2 += this.rand.nextGaussian() * 0.0075F * par4;
        par4 += this.rand.nextGaussian() * 0.0075F * par4;
        par0 *= par3;
        par2 *= par3;
        par4 *= par3;
        this.motionX = par0;
        this.motionY = par2;
        this.motionZ = (double)par4;
        float var10 = MathHelper.sqrt_double(par0 * par0 + par4 * par4);
        this.prevRotationYaw = this.rotationYaw = (float)(MathHelper.atan2(par0, (double)par4) * 180.0 / Math.PI);
        this.prevRotationPitch = this.rotationPitch = (float)(MathHelper.atan2(par2, var10) * 180.0 / Math.PI);
        this.ticksInGround = 0;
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
        if (this.throwableShake > 0) {
            this.throwableShake--;
        }

        if (this.inGround) {
            if (this.worldObj.getBlockState(new BlockPos(this.xTile, this.yTile, this.zTile)).getBlock() == this.inTile
                )
             {
                this.ticksInGround++;
                if (this.ticksInGround == 1200) {
                    this.setDead();
                }

                return;
            }

            this.inGround = false;
            this.motionX = this.motionX * (this.rand.nextFloat() * 0.2F);
            this.motionY = this.motionY * (this.rand.nextFloat() * 0.2F);
            this.motionZ = this.motionZ * (this.rand.nextFloat() * 0.2F);
            this.ticksInGround = 0;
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

        if (!this.worldObj.isRemote) {
            Entity var4 = null;
            List var5 = this.worldObj
                .getEntitiesWithinAABBExcludingEntity(
                    this,
                    this.getEntityBoundingBox()
                        .addCoord(this.motionX, this.motionY, this.motionZ)
                        .expand(1.0, 1.0, 1.0)
                );
            double var6 = 0.0;
            EntityLivingBase var8 = this.getThrower();

            for (int var9 = 0; var9 < var5.size(); var9++) {
                Entity var10 = (Entity)var5.get(var9);
                if (var10.canBeCollidedWith() && (var10 != var8 || this.ticksInAir >= 5)) {
                    float var11 = 0.3F;
                    AxisAlignedBB var12 = var10.getEntityBoundingBox().expand(var11, var11, var11);
                    MovingObjectPosition var13 = var12.calculateIntercept(var1, var2);
                    if (var13 != null) {
                        double var14 = var1.squareDistanceTo(var13.hitVec);
                        if (var14 < var6 || var6 == 0.0) {
                            var4 = var10;
                            var6 = var14;
                        }
                    }
                }
            }

            if (var4 != null) {
                var3 = new MovingObjectPosition(var4);
            }
        }

        if (var3 != null) {
            if (var3.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK
                && this.worldObj.getBlockState(var3.getBlockPos()).getBlock() == Blocks.portal) {
                this.setPortal(var3.getBlockPos());
            } else {
                this.onImpact(var3);
            }
        }

        this.posX = this.posX + this.motionX;
        this.posY = this.posY + this.motionY;
        this.posZ = this.posZ + this.motionZ;
        float var18 = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ);
        this.rotationYaw = (float)(MathHelper.atan2(this.motionX, this.motionZ) * 180.0 / Math.PI);
        this.rotationPitch = (float)(MathHelper.atan2(this.motionY, var18) * 180.0 / Math.PI);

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
        float var19 = 0.99F;
        float var20 = this.getGravityVelocity();
        if (this.isInWater()) {
            for (int var7 = 0; var7 < 4; var7++) {
                float var21 = 0.25F;
                this.worldObj
                    .spawnParticle(
                        EnumParticleTypes.WATER_BUBBLE,
                        this.posX - this.motionX * var21,
                        this.posY - this.motionY * var21,
                        this.posZ - this.motionZ * var21,
                        this.motionX,
                        this.motionY,
                        this.motionZ
                    );
            }

            var19 = 0.8F;
        }

        this.motionX *= var19;
        this.motionY *= var19;
        this.motionZ *= var19;
        this.motionY -= var20;
        this.setPosition(this.posX, this.posY, this.posZ);
    }

    protected float getGravityVelocity() {
        return 0.03F;
    }

    protected abstract void onImpact(MovingObjectPosition par0);

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        par0.setShort("xTile", (short)this.xTile);
        par0.setShort("yTile", (short)this.yTile);
        par0.setShort("zTile", (short)this.zTile);
        ResourceLocation var2 = Block.blockRegistry.getNameForObject(this.inTile);
        par0.setString("inTile", var2 == null ? "" : var2.toString());
        par0.setByte("shake", (byte)this.throwableShake);
        par0.setByte("inGround", (byte)(this.inGround ? 1 : 0));
        if ((this.throwerName == null || this.throwerName.length() == 0) && this.thrower instanceof EntityPlayer) {
            this.throwerName = this.thrower.getName();
        }

        par0.setString("ownerName", this.throwerName == null ? "" : this.throwerName);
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

        this.throwableShake = par0.getByte("shake") & 255;
        this.inGround = par0.getByte("inGround") == 1;
        this.thrower = null;
        this.throwerName = par0.getString("ownerName");
        if (this.throwerName != null && this.throwerName.length() == 0) {
            this.throwerName = null;
        }

        this.thrower = this.getThrower();
    }

    public EntityLivingBase getThrower() {
        if (this.thrower == null && this.throwerName != null && this.throwerName.length() > 0) {
            this.thrower = this.worldObj.getPlayerEntityByName(this.throwerName);
            if (this.thrower == null && this.worldObj instanceof WorldServer) {
                try {
                    Entity var1 = ((WorldServer)this.worldObj).getEntityFromUuid(UUID.fromString(this.throwerName));
                    if (var1 instanceof EntityLivingBase) {
                        this.thrower = (EntityLivingBase)var1;
                    }
                } catch (Throwable var2) {
                    this.thrower = null;
                }
            }
        }

        return this.thrower;
    }
}
