package net.minecraft.entity.boss;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityMultiPart;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;

public class EntityDragon extends EntityLiving implements IBossDisplayData, IEntityMultiPart, IMob {
    public double targetX;
    public double targetY;
    public double targetZ;
    public double[][] ringBuffer = new double[64][3];
    public int ringBufferIndex = -1;
    public EntityDragonPart[] dragonPartArray;
    public EntityDragonPart dragonPartHead;
    public EntityDragonPart dragonPartBody;
    public EntityDragonPart dragonPartTail1;
    public EntityDragonPart dragonPartTail2;
    public EntityDragonPart dragonPartTail3;
    public EntityDragonPart dragonPartWing1;
    public EntityDragonPart dragonPartWing2;
    public float prevAnimTime;
    public float animTime;
    public boolean forceNewTarget;
    public boolean slowed;
    private Entity target;
    public int deathTicks;
    public EntityEnderCrystal healingEnderCrystal;

    public EntityDragon(World par0) {
        super(par0);
        this.dragonPartArray = new EntityDragonPart[]{
            this.dragonPartHead = new EntityDragonPart(this, "head", 6.0F, 6.0F),
            this.dragonPartBody = new EntityDragonPart(this, "body", 8.0F, 8.0F),
            this.dragonPartTail1 = new EntityDragonPart(this, "tail", 4.0F, 4.0F),
            this.dragonPartTail2 = new EntityDragonPart(this, "tail", 4.0F, 4.0F),
            this.dragonPartTail3 = new EntityDragonPart(this, "tail", 4.0F, 4.0F),
            this.dragonPartWing1 = new EntityDragonPart(this, "wing", 4.0F, 4.0F),
            this.dragonPartWing2 = new EntityDragonPart(this, "wing", 4.0F, 4.0F)
        };
        this.setHealth(this.getMaxHealth());
        this.setSize(16.0F, 8.0F);
        this.noClip = true;
        this.isImmuneToFire = true;
        this.targetY = 100.0;
        this.ignoreFrustumCheck = true;
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(200.0);
    }

    @Override
    protected void entityInit() {
        super.entityInit();
    }

    public double[] getMovementOffsets(int par0, float par1) {
        if (this.getHealth() <= 0.0F) {
            par1 = 0.0F;
        }

        par1 = 1.0F - par1;
        int var3 = this.ringBufferIndex - par0 * 1 & 63;
        int var4 = this.ringBufferIndex - par0 * 1 - 1 & 63;
        double[] var5 = new double[3];
        double var6 = this.ringBuffer[var3][0];
        double var8 = MathHelper.wrapAngleTo180_double(this.ringBuffer[var4][0] - var6);
        var5[0] = var6 + var8 * par1;
        var6 = this.ringBuffer[var3][1];
        var8 = this.ringBuffer[var4][1] - var6;
        var5[1] = var6 + var8 * par1;
        var5[2] = this.ringBuffer[var3][2] + (this.ringBuffer[var4][2] - this.ringBuffer[var3][2]) * par1;
        return var5;
    }

    @Override
    public void onLivingUpdate() {
        if (this.worldObj.isRemote) {
            float var1 = MathHelper.cos(this.animTime * (float) Math.PI * 2.0F);
            float var2 = MathHelper.cos(this.prevAnimTime * (float) Math.PI * 2.0F);
            if (var2 <= -0.3F && var1 >= -0.3F && !this.isSilent()) {
                this.worldObj
                    .playSound(
                        this.posX,
                        this.posY,
                        this.posZ,
                        "mob.enderdragon.wings",
                        5.0F,
                        0.8F + this.rand.nextFloat() * 0.3F,
                        false
                    );
            }
        }

        this.prevAnimTime = this.animTime;
        if (this.getHealth() <= 0.0F) {
            float var27 = (this.rand.nextFloat() - 0.5F) * 8.0F;
            float var30 = (this.rand.nextFloat() - 0.5F) * 4.0F;
            float var3 = (this.rand.nextFloat() - 0.5F) * 8.0F;
            this.worldObj
                .spawnParticle(
                    EnumParticleTypes.EXPLOSION_LARGE,
                    this.posX + var27,
                    this.posY + 2.0 + var30,
                    this.posZ + var3,
                    0.0,
                    0.0,
                    0.0
                );
        } else {
            this.updateDragonEnderCrystal();
            float var28 = 0.2F
                / (MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ) * 10.0F + 1.0F);
            var28 *= (float)Math.pow(2.0, this.motionY);
            if (this.slowed) {
                this.animTime += var28 * 0.5F;
            } else {
                this.animTime += var28;
            }

            this.rotationYaw = MathHelper.wrapAngleTo180_float(this.rotationYaw);
            if (this.isAIDisabled()) {
                this.animTime = 0.5F;
            } else {
                if (this.ringBufferIndex < 0) {
                    for (int var31 = 0; var31 < this.ringBuffer.length; var31++) {
                        this.ringBuffer[var31][0] = this.rotationYaw;
                        this.ringBuffer[var31][1] = this.posY;
                    }
                }

                if (++this.ringBufferIndex == this.ringBuffer.length) {
                    this.ringBufferIndex = 0;
                }

                this.ringBuffer[this.ringBufferIndex][0] = this.rotationYaw;
                this.ringBuffer[this.ringBufferIndex][1] = this.posY;
                if (this.worldObj.isRemote) {
                    if (this.newPosRotationIncrements > 0) {
                        double var33 = this.posX + (this.newPosX - this.posX) / this.newPosRotationIncrements;
                        double var38 = this.posY + (this.newPosY - this.posY) / this.newPosRotationIncrements;
                        double var40 = this.posZ + (this.newPosZ - this.posZ) / this.newPosRotationIncrements;
                        double var42 = MathHelper.wrapAngleTo180_double(this.newRotationYaw - this.rotationYaw);
                        this.rotationYaw = (float)(this.rotationYaw + var42 / this.newPosRotationIncrements);
                        this.rotationPitch = (float)(
                            this.rotationPitch
                                + (this.newRotationPitch - this.rotationPitch) / this.newPosRotationIncrements
                        );
                        this.newPosRotationIncrements--;
                        this.setPosition(var33, var38, var40);
                        this.setRotation(this.rotationYaw, this.rotationPitch);
                    }
                } else {
                    double var32 = this.targetX - this.posX;
                    double var4 = this.targetY - this.posY;
                    double var6 = this.targetZ - this.posZ;
                    double var8 = var32 * var32 + var4 * var4 + var6 * var6;
                    if (this.target != null) {
                        this.targetX = this.target.posX;
                        this.targetZ = this.target.posZ;
                        double var10 = this.targetX - this.posX;
                        double var12 = this.targetZ - this.posZ;
                        double var14 = Math.sqrt(var10 * var10 + var12 * var12);
                        double var16 = 0.4F + var14 / 80.0 - 1.0;
                        if (var16 > 10.0) {
                            var16 = 10.0;
                        }

                        this.targetY = this.target.getEntityBoundingBox().minY + var16;
                    } else {
                        this.targetX = this.targetX + this.rand.nextGaussian() * 2.0;
                        this.targetZ = this.targetZ + this.rand.nextGaussian() * 2.0;
                    }

                    if (this.forceNewTarget
                        || var8 < 100.0
                        || var8 > 22500.0
                        || this.isCollidedHorizontally
                        || this.isCollidedVertically) {
                        this.setNewTarget();
                    }

                    var4 /= MathHelper.sqrt_double(var32 * var32 + var6 * var6);
                    float var44 = 0.6F;
                    var4 = MathHelper.clamp_double(var4, -var44, var44);
                    this.motionY += var4 * 0.1F;
                    this.rotationYaw = MathHelper.wrapAngleTo180_float(this.rotationYaw);
                    double var11 = 180.0 - MathHelper.atan2(var32, var6) * 180.0 / Math.PI;
                    double var13 = MathHelper.wrapAngleTo180_double(var11 - this.rotationYaw);
                    if (var13 > 50.0) {
                        var13 = 50.0;
                    }

                    if (var13 < -50.0) {
                        var13 = -50.0;
                    }

                    Vec3 var15 = new Vec3(this.targetX - this.posX, this.targetY - this.posY, this.targetZ - this.posZ)
                        .normalize();
                    double var51 = -MathHelper.cos(this.rotationYaw * (float) Math.PI / 180.0F);
                    Vec3 var18 = new Vec3(
                            MathHelper.sin(this.rotationYaw * (float) Math.PI / 180.0F), this.motionY, var51
                        )
                        .normalize();
                    float var19 = ((float)var18.dotProduct(var15) + 0.5F) / 1.5F;
                    if (var19 < 0.0F) {
                        var19 = 0.0F;
                    }

                    this.randomYawVelocity *= 0.8F;
                    float var20 = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ)
                            * 1.0F
                        + 1.0F;
                    double var21 = Math.sqrt(this.motionX * this.motionX + this.motionZ * this.motionZ) * 1.0 + 1.0;
                    if (var21 > 40.0) {
                        var21 = 40.0;
                    }

                    this.randomYawVelocity = (float)(this.randomYawVelocity + var13 * (0.7F / var21 / var20));
                    this.rotationYaw = this.rotationYaw + this.randomYawVelocity * 0.1F;
                    float var23 = (float)(2.0 / (var21 + 1.0));
                    float var24 = 0.06F;
                    this.moveFlying(0.0F, -1.0F, var24 * (var19 * var23 + (1.0F - var23)));
                    if (this.slowed) {
                        this.moveEntity(this.motionX * 0.8F, this.motionY * 0.8F, this.motionZ * 0.8F);
                    } else {
                        this.moveEntity(this.motionX, this.motionY, this.motionZ);
                    }

                    Vec3 var25 = new Vec3(this.motionX, this.motionY, this.motionZ).normalize();
                    float var26 = ((float)var25.dotProduct(var18) + 1.0F) / 2.0F;
                    var26 = 0.8F + 0.15F * var26;
                    this.motionX *= var26;
                    this.motionZ *= var26;
                    this.motionY *= 0.91F;
                }

                this.renderYawOffset = this.rotationYaw;
                this.dragonPartHead.width = this.dragonPartHead.height = 3.0F;
                this.dragonPartTail1.width = this.dragonPartTail1.height = 2.0F;
                this.dragonPartTail2.width = this.dragonPartTail2.height = 2.0F;
                this.dragonPartTail3.width = this.dragonPartTail3.height = 2.0F;
                this.dragonPartBody.height = 3.0F;
                this.dragonPartBody.width = 5.0F;
                this.dragonPartWing1.height = 2.0F;
                this.dragonPartWing1.width = 4.0F;
                this.dragonPartWing2.height = 3.0F;
                this.dragonPartWing2.width = 4.0F;
                float var34 = (float)(this.getMovementOffsets(5, 1.0F)[1] - this.getMovementOffsets(10, 1.0F)[1])
                    * 10.0F
                    / 180.0F
                    * (float) Math.PI;
                float var35 = MathHelper.cos(var34);
                float var39 = -MathHelper.sin(var34);
                float var5 = this.rotationYaw * (float) Math.PI / 180.0F;
                float var41 = MathHelper.sin(var5);
                float var7 = MathHelper.cos(var5);
                this.dragonPartBody.onUpdate();
                this.dragonPartBody
                    .setLocationAndAngles(this.posX + var41 * 0.5F, this.posY, this.posZ - var7 * 0.5F, 0.0F, 0.0F);
                this.dragonPartWing1.onUpdate();
                this.dragonPartWing1
                    .setLocationAndAngles(
                        this.posX + var7 * 4.5F, this.posY + 2.0, this.posZ + var41 * 4.5F, 0.0F, 0.0F
                    );
                this.dragonPartWing2.onUpdate();
                this.dragonPartWing2
                    .setLocationAndAngles(
                        this.posX - var7 * 4.5F, this.posY + 2.0, this.posZ - var41 * 4.5F, 0.0F, 0.0F
                    );
                if (!this.worldObj.isRemote && this.hurtTime == 0) {
                    this.collideWithEntities(
                        this.worldObj
                            .getEntitiesWithinAABBExcludingEntity(
                                this,
                                this.dragonPartWing1
                                    .getEntityBoundingBox()
                                    .expand(4.0, 2.0, 4.0)
                                    .offset(0.0, -2.0, 0.0)
                            )
                    );
                    this.collideWithEntities(
                        this.worldObj
                            .getEntitiesWithinAABBExcludingEntity(
                                this,
                                this.dragonPartWing2
                                    .getEntityBoundingBox()
                                    .expand(4.0, 2.0, 4.0)
                                    .offset(0.0, -2.0, 0.0)
                            )
                    );
                    this.attackEntitiesInList(
                        this.worldObj
                            .getEntitiesWithinAABBExcludingEntity(
                                this, this.dragonPartHead.getEntityBoundingBox().expand(1.0, 1.0, 1.0)
                            )
                    );
                }

                double[] var43 = this.getMovementOffsets(5, 1.0F);
                double[] var9 = this.getMovementOffsets(0, 1.0F);
                float var45 = MathHelper.sin(
                    this.rotationYaw * (float) Math.PI / 180.0F - this.randomYawVelocity * 0.01F
                );
                float var46 = MathHelper.cos(
                    this.rotationYaw * (float) Math.PI / 180.0F - this.randomYawVelocity * 0.01F
                );
                this.dragonPartHead.onUpdate();
                this.dragonPartHead
                    .setLocationAndAngles(
                        this.posX + var45 * 5.5F * var35,
                        this.posY + (var9[1] - var43[1]) * 1.0 + var39 * 5.5F,
                        this.posZ - var46 * 5.5F * var35,
                        0.0F,
                        0.0F
                    );

                for (int var47 = 0; var47 < 3; var47++) {
                    EntityDragonPart var48 = null;
                    if (var47 == 0) {
                        var48 = this.dragonPartTail1;
                    }

                    if (var47 == 1) {
                        var48 = this.dragonPartTail2;
                    }

                    if (var47 == 2) {
                        var48 = this.dragonPartTail3;
                    }

                    double[] var49 = this.getMovementOffsets(12 + var47 * 2, 1.0F);
                    float var50 = this.rotationYaw * (float) Math.PI / 180.0F
                        + this.simplifyAngle(var49[0] - var43[0]) * (float) Math.PI / 180.0F * 1.0F;
                    float var52 = MathHelper.sin(var50);
                    float var17 = MathHelper.cos(var50);
                    float var53 = 1.5F;
                    float var54 = (var47 + 1) * 2.0F;
                    var48.onUpdate();
                    var48.setLocationAndAngles(
                        this.posX - (var41 * var53 + var52 * var54) * var35,
                        this.posY + (var49[1] - var43[1]) * 1.0 - (var54 + var53) * var39 + 1.5,
                        this.posZ + (var7 * var53 + var17 * var54) * var35,
                        0.0F,
                        0.0F
                    );
                }

                if (!this.worldObj.isRemote) {
                    this.slowed = this.destroyBlocksInAABB(this.dragonPartHead.getEntityBoundingBox())
                        | this.destroyBlocksInAABB(this.dragonPartBody.getEntityBoundingBox());
                }
            }
        }
    }

    private void updateDragonEnderCrystal() {
        if (this.healingEnderCrystal != null) {
            if (this.healingEnderCrystal.isDead) {
                if (!this.worldObj.isRemote) {
                    this.attackEntityFromPart(
                        this.dragonPartHead, DamageSource.setExplosionSource((Explosion)null), 10.0F
                    );
                }

                this.healingEnderCrystal = null;
            } else if (this.ticksExisted % 10 == 0 && this.getHealth() < this.getMaxHealth()) {
                this.setHealth(this.getHealth() + 1.0F);
            }
        }

        if (this.rand.nextInt(10) == 0) {
            float var1 = 32.0F;
            List var2 = this.worldObj
                .getEntitiesWithinAABB(EntityEnderCrystal.class, this.getEntityBoundingBox().expand(var1, var1, var1));
            EntityEnderCrystal var3 = null;
            double var4 = Double.MAX_VALUE;

            for (EntityEnderCrystal var7 : var2) {
                double var8 = var7.getDistanceSqToEntity(this);
                if (var8 < var4) {
                    var4 = var8;
                    var3 = var7;
                }
            }

            this.healingEnderCrystal = var3;
        }
    }

    private void collideWithEntities(List<Entity> par0) {
        double var2 = (
                this.dragonPartBody.getEntityBoundingBox().minX + this.dragonPartBody.getEntityBoundingBox().maxX
            )
            / 2.0;
        double var4 = (
                this.dragonPartBody.getEntityBoundingBox().minZ + this.dragonPartBody.getEntityBoundingBox().maxZ
            )
            / 2.0;

        for (Entity var7 : par0) {
            if (var7 instanceof EntityLivingBase) {
                double var8 = var7.posX - var2;
                double var10 = var7.posZ - var4;
                double var12 = var8 * var8 + var10 * var10;
                var7.addVelocity(var8 / var12 * 4.0, 0.2F, var10 / var12 * 4.0);
            }
        }
    }

    private void attackEntitiesInList(List<Entity> par0) {
        for (int var2 = 0; var2 < par0.size(); var2++) {
            Entity var3 = (Entity)par0.get(var2);
            if (var3 instanceof EntityLivingBase) {
                var3.attackEntityFrom(DamageSource.causeMobDamage(this), 10.0F);
                this.applyEnchantments(this, var3);
            }
        }
    }

    private void setNewTarget() {
        this.forceNewTarget = false;
        ArrayList var1 = Lists.newArrayList(this.worldObj.playerEntities);
        Iterator var2 = var1.iterator();

        while (var2.hasNext()) {
            if (((EntityPlayer)var2.next()).isSpectator()) {
                var2.remove();
            }
        }

        if (this.rand.nextInt(2) == 0 && !var1.isEmpty()) {
            this.target = (Entity)var1.get(this.rand.nextInt(var1.size()));
        } else {
            boolean var9;
            do {
                this.targetX = 0.0;
                this.targetY = 70.0F + this.rand.nextFloat() * 50.0F;
                this.targetZ = 0.0;
                this.targetX = this.targetX + (this.rand.nextFloat() * 120.0F - 60.0F);
                this.targetZ = this.targetZ + (this.rand.nextFloat() * 120.0F - 60.0F);
                double var3 = this.posX - this.targetX;
                double var5 = this.posY - this.targetY;
                double var7 = this.posZ - this.targetZ;
                var9 = var3 * var3 + var5 * var5 + var7 * var7 > 100.0;
            } while (!var9);

            this.target = null;
        }
    }

    private float simplifyAngle(double par0) {
        return (float)MathHelper.wrapAngleTo180_double(par0);
    }

    private boolean destroyBlocksInAABB(AxisAlignedBB par0) {
        int var2 = MathHelper.floor_double(par0.minX);
        int var3 = MathHelper.floor_double(par0.minY);
        int var4 = MathHelper.floor_double(par0.minZ);
        int var5 = MathHelper.floor_double(par0.maxX);
        int var6 = MathHelper.floor_double(par0.maxY);
        int var7 = MathHelper.floor_double(par0.maxZ);
        boolean var8 = false;
        boolean var9 = false;

        for (int var10 = var2; var10 <= var5; var10++) {
            for (int var11 = var3; var11 <= var6; var11++) {
                for (int var12 = var4; var12 <= var7; var12++) {
                    BlockPos var13 = new BlockPos(var10, var11, var12);
                    Block var14 = this.worldObj.getBlockState(var13).getBlock();
                    if (var14.getMaterial() != Material.air) {
                        if (var14 != Blocks.barrier
                            && var14 != Blocks.obsidian
                            && var14 != Blocks.end_stone
                            && var14 != Blocks.bedrock
                            && var14 != Blocks.command_block
                            && this.worldObj.getGameRules().getBoolean("mobGriefing")) {
                            var9 = this.worldObj.setBlockToAir(var13) || var9;
                        } else {
                            var8 = true;
                        }
                    }
                }
            }
        }

        if (var9) {
            double var16 = par0.minX + (par0.maxX - par0.minX) * this.rand.nextFloat();
            double var17 = par0.minY + (par0.maxY - par0.minY) * this.rand.nextFloat();
            double var18 = par0.minZ + (par0.maxZ - par0.minZ) * this.rand.nextFloat();
            this.worldObj.spawnParticle(EnumParticleTypes.EXPLOSION_LARGE, var16, var17, var18, 0.0, 0.0, 0.0);
        }

        return var8;
    }

    @Override
    public boolean attackEntityFromPart(EntityDragonPart par0, DamageSource par1, float par2) {
        if (par0 != this.dragonPartHead) {
            par2 = par2 / 4.0F + 1.0F;
        }

        float var4 = this.rotationYaw * (float) Math.PI / 180.0F;
        float var5 = MathHelper.sin(var4);
        float var6 = MathHelper.cos(var4);
        this.targetX = this.posX + var5 * 5.0F + (this.rand.nextFloat() - 0.5F) * 2.0F;
        this.targetY = this.posY + this.rand.nextFloat() * 3.0F + 1.0;
        this.targetZ = this.posZ - var6 * 5.0F + (this.rand.nextFloat() - 0.5F) * 2.0F;
        this.target = null;
        if (par1.getEntity() instanceof EntityPlayer || par1.isExplosion()) {
            this.attackDragonFrom(par1, par2);
        }

        return true;
    }

    @Override
    public boolean attackEntityFrom(DamageSource par0, float par1) {
        if (par0 instanceof EntityDamageSource && ((EntityDamageSource)par0).getIsThornsDamage()) {
            this.attackDragonFrom(par0, par1);
        }

        return false;
    }

    protected boolean attackDragonFrom(DamageSource par0, float par1) {
        return super.attackEntityFrom(par0, par1);
    }

    @Override
    public void onKillCommand() {
        this.setDead();
    }

    @Override
    protected void onDeathUpdate() {
        this.deathTicks++;
        if (this.deathTicks >= 180 && this.deathTicks <= 200) {
            float var1 = (this.rand.nextFloat() - 0.5F) * 8.0F;
            float var2 = (this.rand.nextFloat() - 0.5F) * 4.0F;
            float var3 = (this.rand.nextFloat() - 0.5F) * 8.0F;
            this.worldObj
                .spawnParticle(
                    EnumParticleTypes.EXPLOSION_HUGE,
                    this.posX + var1,
                    this.posY + 2.0 + var2,
                    this.posZ + var3,
                    0.0,
                    0.0,
                    0.0
                );
        }

        boolean var4 = this.worldObj.getGameRules().getBoolean("doMobLoot");
        if (!this.worldObj.isRemote) {
            if (this.deathTicks > 150 && this.deathTicks % 5 == 0 && var4) {
                int var5 = 1000;

                while (var5 > 0) {
                    int var7 = EntityXPOrb.getXPSplit(var5);
                    var5 -= var7;
                    this.worldObj
                        .spawnEntityInWorld(new EntityXPOrb(this.worldObj, this.posX, this.posY, this.posZ, var7));
                }
            }

            if (this.deathTicks == 1) {
                this.worldObj.playBroadcastSound(1018, new BlockPos(this), 0);
            }
        }

        this.moveEntity(0.0, 0.1F, 0.0);
        this.renderYawOffset = this.rotationYaw += 20.0F;
        if (this.deathTicks == 200 && !this.worldObj.isRemote) {
            if (var4) {
                int var6 = 2000;

                while (var6 > 0) {
                    int var8 = EntityXPOrb.getXPSplit(var6);
                    var6 -= var8;
                    this.worldObj
                        .spawnEntityInWorld(new EntityXPOrb(this.worldObj, this.posX, this.posY, this.posZ, var8));
                }
            }

            this.generatePortal(new BlockPos(this.posX, 64.0, this.posZ));
            this.setDead();
        }
    }

    private void generatePortal(BlockPos par0) {
        byte var2 = 4;
        double var3 = 12.25;
        double var5 = 6.25;

        for (int var7 = -1; var7 <= 32; var7++) {
            for (int var8 = -4; var8 <= 4; var8++) {
                for (int var9 = -4; var9 <= 4; var9++) {
                    double var10 = var8 * var8 + var9 * var9;
                    if (var10 <= 12.25) {
                        BlockPos var12 = par0.add(var8, var7, var9);
                        if (var7 < 0) {
                            if (var10 <= 6.25) {
                                this.worldObj.setBlockState(var12, Blocks.bedrock.getDefaultState());
                            }
                        } else if (var7 > 0) {
                            this.worldObj.setBlockState(var12, Blocks.air.getDefaultState());
                        } else if (var10 > 6.25) {
                            this.worldObj.setBlockState(var12, Blocks.bedrock.getDefaultState());
                        } else {
                            this.worldObj.setBlockState(var12, Blocks.end_portal.getDefaultState());
                        }
                    }
                }
            }
        }

        this.worldObj.setBlockState(par0, Blocks.bedrock.getDefaultState());
        this.worldObj.setBlockState(par0.up(), Blocks.bedrock.getDefaultState());
        BlockPos var13 = par0.up(2);
        this.worldObj.setBlockState(var13, Blocks.bedrock.getDefaultState());
        this.worldObj
            .setBlockState(
                var13.west(), Blocks.torch.getDefaultState().withProperty(BlockTorch.FACING, EnumFacing.EAST)
            );
        this.worldObj
            .setBlockState(
                var13.east(), Blocks.torch.getDefaultState().withProperty(BlockTorch.FACING, EnumFacing.WEST)
            );
        this.worldObj
            .setBlockState(
                var13.north(), Blocks.torch.getDefaultState().withProperty(BlockTorch.FACING, EnumFacing.SOUTH)
            );
        this.worldObj
            .setBlockState(
                var13.south(), Blocks.torch.getDefaultState().withProperty(BlockTorch.FACING, EnumFacing.NORTH)
            );
        this.worldObj.setBlockState(par0.up(3), Blocks.bedrock.getDefaultState());
        this.worldObj.setBlockState(par0.up(4), Blocks.dragon_egg.getDefaultState());
    }

    @Override
    protected void despawnEntity() {
    }

    @Override
    public Entity[] getParts() {
        return this.dragonPartArray;
    }

    @Override
    public boolean canBeCollidedWith() {
        return false;
    }

    @Override
    public World getWorld() {
        return this.worldObj;
    }

    @Override
    protected String getLivingSound() {
        return "mob.enderdragon.growl";
    }

    @Override
    protected String getHurtSound() {
        return "mob.enderdragon.hit";
    }

    @Override
    protected float getSoundVolume() {
        return 5.0F;
    }
}
