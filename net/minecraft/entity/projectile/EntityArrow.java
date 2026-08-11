package net.minecraft.entity.projectile;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IProjectile;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class EntityArrow extends Entity implements IProjectile {
    private int xTile = -1;
    private int yTile = -1;
    private int zTile = -1;
    private Block inTile;
    private int inData;
    private boolean inGround;
    public int canBePickedUp;
    public int arrowShake;
    public Entity shootingEntity;
    private int ticksInGround;
    private int ticksInAir;
    private double damage = 2.0;
    private int knockbackStrength;

    public EntityArrow(World par0) {
        super(par0);
        this.renderDistanceWeight = 10.0;
        this.setSize(0.5F, 0.5F);
    }

    public EntityArrow(World par0, double par1, double par2, double par3) {
        super(par0);
        this.renderDistanceWeight = 10.0;
        this.setSize(0.5F, 0.5F);
        this.setPosition(par1, par3, par3);
    }

    public EntityArrow(World par0, EntityLivingBase par1, EntityLivingBase par2, float par3, float par4) {
        super(par0);
        this.renderDistanceWeight = 10.0;
        this.shootingEntity = par1;
        if (par1 instanceof EntityPlayer) {
            this.canBePickedUp = 1;
        }

        this.posY = par1.posY + par1.getEyeHeight() - 0.1F;
        double var6 = par2.posX - par1.posX;
        double var8 = par2.getEntityBoundingBox().minY + par2.height / 3.0F - this.posY;
        double var10 = par2.posZ - par1.posZ;
        double var12 = MathHelper.sqrt_double(var6 * var6 + var10 * var10);
        if (var12 >= 1.0E-7) {
            float var14 = (float)(MathHelper.atan2(var10, var6) * 180.0 / Math.PI) - 90.0F;
            float var15 = (float)(-(MathHelper.atan2(var8, var12) * 180.0 / Math.PI));
            double var16 = var6 / var12;
            double var18 = var10 / var12;
            this.setLocationAndAngles(par1.posX + var16, this.posY, par1.posZ + var18, var14, var15);
            float var20 = (float)(var12 * 0.2F);
            this.setThrowableHeading(var6, var8 + var20, var10, par3, par4);
        }
    }

    public EntityArrow(World par0, EntityLivingBase par1, float par2) {
        super(par0);
        this.renderDistanceWeight = 10.0;
        this.shootingEntity = par1;
        if (par1 instanceof EntityPlayer) {
            this.canBePickedUp = 1;
        }

        this.setSize(0.5F, 0.5F);
        this.setLocationAndAngles(
            par1.posX, par1.posY + par1.getEyeHeight(), par1.posZ, par1.rotationYaw, par1.rotationPitch
        );
        this.posX = this.posX - MathHelper.cos(this.rotationYaw / 180.0F * (float) Math.PI) * 0.16F;
        this.posY -= 0.1F;
        this.posZ = this.posZ - MathHelper.sin(this.rotationYaw / 180.0F * (float) Math.PI) * 0.16F;
        this.setPosition(this.posX, this.posY, this.posZ);
        this.motionX = -MathHelper.sin(this.rotationYaw / 180.0F * (float) Math.PI)
            * MathHelper.cos(this.rotationPitch / 180.0F * (float) Math.PI);
        this.motionZ = MathHelper.cos(this.rotationYaw / 180.0F * (float) Math.PI)
            * MathHelper.cos(this.rotationPitch / 180.0F * (float) Math.PI);
        this.motionY = -MathHelper.sin(this.rotationPitch / 180.0F * (float) Math.PI);
        this.setThrowableHeading(this.motionX, this.motionY, this.motionZ, par2 * 1.5F, 1.0F);
    }

    @Override
    protected void entityInit() {
        this.dataWatcher.addObject(16, (byte)0);
    }

    @Override
    public void setThrowableHeading(double par0, double par1, double par2, float par3, float par4) {
        float var9 = MathHelper.sqrt_double(par0 * par0 + par2 * par2 + par4 * par4);
        par0 /= var9;
        par2 /= var9;
        par4 /= var9;
        par0 += this.rand.nextGaussian() * (this.rand.nextBoolean() ? -1 : 1) * 0.0075F * par4;
        par2 += this.rand.nextGaussian() * (this.rand.nextBoolean() ? -1 : 1) * 0.0075F * par4;
        par4 += this.rand.nextGaussian() * (this.rand.nextBoolean() ? -1 : 1) * 0.0075F * par4;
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
    public void setPositionAndRotation2(
        double par0, double par1, double par2, float par3, float par4, int par5, boolean par6
    ) {
        this.setPosition(par0, par2, (double)par4);
        this.setRotation((float)par6, par4);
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
            this.prevRotationPitch = this.rotationPitch;
            this.prevRotationYaw = this.rotationYaw;
            this.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, this.rotationPitch);
            this.ticksInGround = 0;
        }
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.prevRotationPitch == 0.0F && this.prevRotationYaw == 0.0F) {
            float var1 = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ);
            this.prevRotationYaw = this.rotationYaw = (float)(
                MathHelper.atan2(this.motionX, this.motionZ) * 180.0 / Math.PI
            );
            this.prevRotationPitch = this.rotationPitch = (float)(
                MathHelper.atan2(this.motionY, var1) * 180.0 / Math.PI
            );
        }

        BlockPos var18 = new BlockPos(this.xTile, this.yTile, this.zTile);
        IBlockState var2 = this.worldObj.getBlockState(var18);
        Block var3 = var2.getBlock();
        if (var3.getMaterial() != Material.air) {
            var3.setBlockBoundsBasedOnState(this.worldObj, var18);
            AxisAlignedBB var4 = var3.getCollisionBoundingBox(this.worldObj, var18, var2);
            if (var4 != null && var4.isVecInside(new Vec3(this.posX, this.posY, this.posZ))) {
                this.inGround = true;
            }
        }

        if (this.arrowShake > 0) {
            this.arrowShake--;
        }

        if (this.inGround) {
            int var19 = var3.getMetaFromState(var2);
            if (var3 == this.inTile && var19 == this.inData) {
                this.ticksInGround++;
                if (this.ticksInGround >= 1200) {
                    this.setDead();
                }
            } else {
                this.inGround = false;
                this.motionX = this.motionX * (this.rand.nextFloat() * 0.2F);
                this.motionY = this.motionY * (this.rand.nextFloat() * 0.2F);
                this.motionZ = this.motionZ * (this.rand.nextFloat() * 0.2F);
                this.ticksInGround = 0;
                this.ticksInAir = 0;
            }
        } else {
            this.ticksInAir++;
            Vec3 var20 = new Vec3(this.posX, this.posY, this.posZ);
            Vec3 var5 = new Vec3(this.posX + this.motionX, this.posY + this.motionY, this.posZ + this.motionZ);
            MovingObjectPosition var6 = this.worldObj.rayTraceBlocks(var20, var5, false, true, false);
            var20 = new Vec3(this.posX, this.posY, this.posZ);
            var5 = new Vec3(this.posX + this.motionX, this.posY + this.motionY, this.posZ + this.motionZ);
            if (var6 != null) {
                var5 = new Vec3(var6.hitVec.xCoord, var6.hitVec.yCoord, var6.hitVec.zCoord);
            }

            Entity var7 = null;
            List var8 = this.worldObj
                .getEntitiesWithinAABBExcludingEntity(
                    this,
                    this.getEntityBoundingBox()
                        .addCoord(this.motionX, this.motionY, this.motionZ)
                        .expand(1.0, 1.0, 1.0)
                );
            double var9 = 0.0;

            for (int var11 = 0; var11 < var8.size(); var11++) {
                Entity var12 = (Entity)var8.get(var11);
                if (var12.canBeCollidedWith() && (var12 != this.shootingEntity || this.ticksInAir >= 5)) {
                    float var13 = 0.3F;
                    AxisAlignedBB var14 = var12.getEntityBoundingBox().expand(var13, var13, var13);
                    MovingObjectPosition var15 = var14.calculateIntercept(var20, var5);
                    if (var15 != null) {
                        double var16 = var20.squareDistanceTo(var15.hitVec);
                        if (var16 < var9 || var9 == 0.0) {
                            var7 = var12;
                            var9 = var16;
                        }
                    }
                }
            }

            if (var7 != null) {
                var6 = new MovingObjectPosition(var7);
            }

            if (var6 != null && var6.entityHit != null && var6.entityHit instanceof EntityPlayer) {
                EntityPlayer var23 = (EntityPlayer)var6.entityHit;
                if (var23.capabilities.disableDamage
                    || this.shootingEntity instanceof EntityPlayer
                        && !((EntityPlayer)this.shootingEntity).canAttackPlayer(var23)) {
                    var6 = null;
                }
            }

            if (var6 != null) {
                if (var6.entityHit != null) {
                    float var24 = MathHelper.sqrt_double(
                        this.motionX * this.motionX + this.motionY * this.motionY + this.motionZ * this.motionZ
                    );
                    int var28 = MathHelper.ceiling_double_int(var24 * this.damage);
                    if (this.getIsCritical()) {
                        var28 += this.rand.nextInt(var28 / 2 + 2);
                    }

                    DamageSource var31;
                    if (this.shootingEntity == null) {
                        var31 = DamageSource.causeArrowDamage(this, this);
                    } else {
                        var31 = DamageSource.causeArrowDamage(this, this.shootingEntity);
                    }

                    if (this.isBurning() && !(var6.entityHit instanceof EntityEnderman)) {
                        var6.entityHit.setFire(5);
                    }

                    if (var6.entityHit.attackEntityFrom(var31, var28)) {
                        if (var6.entityHit instanceof EntityLivingBase) {
                            EntityLivingBase var34 = (EntityLivingBase)var6.entityHit;
                            if (!this.worldObj.isRemote) {
                                var34.setArrowCountInEntity(var34.getArrowCountInEntity() + 1);
                            }

                            if (this.knockbackStrength > 0) {
                                float var36 = MathHelper.sqrt_double(
                                    this.motionX * this.motionX + this.motionZ * this.motionZ
                                );
                                if (var36 > 0.0F) {
                                    var6.entityHit
                                        .addVelocity(
                                            this.motionX * this.knockbackStrength * 0.6F / var36,
                                            0.1,
                                            this.motionZ * this.knockbackStrength * 0.6F / var36
                                        );
                                }
                            }

                            if (this.shootingEntity instanceof EntityLivingBase) {
                                EnchantmentHelper.applyThornEnchantments(var34, this.shootingEntity);
                                EnchantmentHelper.applyArthropodEnchantments(
                                    (EntityLivingBase)this.shootingEntity, var34
                                );
                            }

                            if (this.shootingEntity != null
                                && var6.entityHit != this.shootingEntity
                                && var6.entityHit instanceof EntityPlayer
                                && this.shootingEntity instanceof EntityPlayerMP) {
                                ((EntityPlayerMP)this.shootingEntity)
                                    .playerNetServerHandler
                                    .sendPacket(new S2BPacketChangeGameState(6, 0.0F));
                            }
                        }

                        this.playSound("random.bowhit", 1.0F, 1.2F / (this.rand.nextFloat() * 0.2F + 0.9F));
                        if (!(var6.entityHit instanceof EntityEnderman)) {
                            this.setDead();
                        }
                    } else {
                        this.motionX *= -0.1F;
                        this.motionY *= -0.1F;
                        this.motionZ *= -0.1F;
                        this.rotationYaw += 180.0F;
                        this.prevRotationYaw += 180.0F;
                        this.ticksInAir = 0;
                    }
                } else {
                    BlockPos var25 = var6.getBlockPos();
                    this.xTile = var25.getX();
                    this.yTile = var25.getY();
                    this.zTile = var25.getZ();
                    IBlockState var29 = this.worldObj.getBlockState(var25);
                    this.inTile = var29.getBlock();
                    this.inData = this.inTile.getMetaFromState(var29);
                    this.motionX = (float)(var6.hitVec.xCoord - this.posX);
                    this.motionY = (float)(var6.hitVec.yCoord - this.posY);
                    this.motionZ = (float)(var6.hitVec.zCoord - this.posZ);
                    float var32 = MathHelper.sqrt_double(
                        this.motionX * this.motionX + this.motionY * this.motionY + this.motionZ * this.motionZ
                    );
                    this.posX = this.posX - this.motionX / var32 * 0.05F;
                    this.posY = this.posY - this.motionY / var32 * 0.05F;
                    this.posZ = this.posZ - this.motionZ / var32 * 0.05F;
                    this.playSound("random.bowhit", 1.0F, 1.2F / (this.rand.nextFloat() * 0.2F + 0.9F));
                    this.inGround = true;
                    this.arrowShake = 7;
                    this.setIsCritical(false);
                    if (this.inTile.getMaterial() != Material.air) {
                        this.inTile.onEntityCollidedWithBlock(this.worldObj, var25, var29, this);
                    }
                }
            }

            if (this.getIsCritical()) {
                for (int var26 = 0; var26 < 4; var26++) {
                    this.worldObj
                        .spawnParticle(
                            EnumParticleTypes.CRIT,
                            this.posX + this.motionX * var26 / 4.0,
                            this.posY + this.motionY * var26 / 4.0,
                            this.posZ + this.motionZ * var26 / 4.0,
                            -this.motionX,
                            -this.motionY + 0.2,
                            -this.motionZ
                        );
                }
            }

            this.posX = this.posX + this.motionX;
            this.posY = this.posY + this.motionY;
            this.posZ = this.posZ + this.motionZ;
            float var27 = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ);
            this.rotationYaw = (float)(MathHelper.atan2(this.motionX, this.motionZ) * 180.0 / Math.PI);
            this.rotationPitch = (float)(MathHelper.atan2(this.motionY, var27) * 180.0 / Math.PI);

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
            float var30 = 0.99F;
            float var33 = 0.05F;
            if (this.isInWater()) {
                for (int var35 = 0; var35 < 4; var35++) {
                    float var37 = 0.25F;
                    this.worldObj
                        .spawnParticle(
                            EnumParticleTypes.WATER_BUBBLE,
                            this.posX - this.motionX * var37,
                            this.posY - this.motionY * var37,
                            this.posZ - this.motionZ * var37,
                            this.motionX,
                            this.motionY,
                            this.motionZ
                        );
                }

                var30 = 0.6F;
            }

            if (this.isWet()) {
                this.extinguish();
            }

            this.motionX *= var30;
            this.motionY *= var30;
            this.motionZ *= var30;
            this.motionY -= var33;
            this.setPosition(this.posX, this.posY, this.posZ);
            this.doBlockCollisions();
        }
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        par0.setShort("xTile", (short)this.xTile);
        par0.setShort("yTile", (short)this.yTile);
        par0.setShort("zTile", (short)this.zTile);
        par0.setShort("life", (short)this.ticksInGround);
        ResourceLocation var2 = Block.blockRegistry.getNameForObject(this.inTile);
        par0.setString("inTile", var2 == null ? "" : var2.toString());
        par0.setByte("inData", (byte)this.inData);
        par0.setByte("shake", (byte)this.arrowShake);
        par0.setByte("inGround", (byte)(this.inGround ? 1 : 0));
        par0.setByte("pickup", (byte)this.canBePickedUp);
        par0.setDouble("damage", this.damage);
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        this.xTile = par0.getShort("xTile");
        this.yTile = par0.getShort("yTile");
        this.zTile = par0.getShort("zTile");
        this.ticksInGround = par0.getShort("life");
        if (par0.hasKey("inTile", 8)) {
            this.inTile = Block.getBlockFromName(par0.getString("inTile"));
        } else {
            this.inTile = Block.getBlockById(par0.getByte("inTile") & 255);
        }

        this.inData = par0.getByte("inData") & 255;
        this.arrowShake = par0.getByte("shake") & 255;
        this.inGround = par0.getByte("inGround") == 1;
        if (par0.hasKey("damage", 99)) {
            this.damage = par0.getDouble("damage");
        }

        if (par0.hasKey("pickup", 99)) {
            this.canBePickedUp = par0.getByte("pickup");
        } else if (par0.hasKey("player", 99)) {
            this.canBePickedUp = par0.getBoolean("player") ? 1 : 0;
        }
    }

    @Override
    public void onCollideWithPlayer(EntityPlayer par0) {
        if (!this.worldObj.isRemote && this.inGround && this.arrowShake <= 0) {
            boolean var2 = this.canBePickedUp == 1 || this.canBePickedUp == 2 && par0.capabilities.isCreativeMode;
            if (this.canBePickedUp == 1 && !par0.inventory.addItemStackToInventory(new ItemStack(Items.arrow, 1))) {
                var2 = false;
            }

            if (var2) {
                this.playSound(
                    "random.pop", 0.2F, ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.7F + 1.0F) * 2.0F
                );
                par0.onItemPickup(this, 1);
                this.setDead();
            }
        }
    }

    @Override
    protected boolean canTriggerWalking() {
        return false;
    }

    public void setDamage(double par0) {
        this.damage = par0;
    }

    public double getDamage() {
        return this.damage;
    }

    public void setKnockbackStrength(int par0) {
        this.knockbackStrength = par0;
    }

    @Override
    public boolean canAttackWithItem() {
        return false;
    }

    @Override
    public float getEyeHeight() {
        return 0.0F;
    }

    public void setIsCritical(boolean par0) {
        byte var2 = this.dataWatcher.getWatchableObjectByte(16);
        if (par0) {
            this.dataWatcher.updateObject(16, (byte)(var2 | 1));
        } else {
            this.dataWatcher.updateObject(16, (byte)(var2 & -2));
        }
    }

    public boolean getIsCritical() {
        byte var1 = this.dataWatcher.getWatchableObjectByte(16);
        return (var1 & 1) != 0;
    }
}
