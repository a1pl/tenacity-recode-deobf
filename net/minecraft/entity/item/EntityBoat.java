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

   public EntityBoat(World var1) {
      super(var1);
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
   public AxisAlignedBB getCollisionBox(Entity var1) {
      return var1.getEntityBoundingBox();
   }

   @Override
   public AxisAlignedBB getCollisionBoundingBox() {
      return this.getEntityBoundingBox();
   }

   @Override
   public boolean canBePushed() {
      return true;
   }

   public EntityBoat(World var1, double var2, double var4, double var6) {
      this(var1);
      this.setPosition(var2, var4, var6);
      this.motionX = 0.0;
      this.motionY = 0.0;
      this.motionZ = 0.0;
      this.prevPosX = var2;
      this.prevPosY = var4;
      this.prevPosZ = var6;
   }

   @Override
   public double getMountedYOffset() {
      return -0.3;
   }

   @Override
   public boolean attackEntityFrom(DamageSource var1, float var2) {
      if (this.isEntityInvulnerable(var1)) {
         return false;
      } else if (!this.worldObj.isRemote && !this.isDead) {
         if (this.riddenByEntity != null && this.riddenByEntity == var1.getEntity() && var1 instanceof EntityDamageSourceIndirect) {
            return false;
         } else {
            this.setForwardDirection(-this.getForwardDirection());
            this.setTimeSinceHit(10);
            this.setDamageTaken(this.getDamageTaken() + var2 * 10.0F);
            this.setBeenAttacked();
            boolean var3 = var1.getEntity() instanceof EntityPlayer && ((EntityPlayer)var1.getEntity()).capabilities.isCreativeMode;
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
         }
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
   public void setPositionAndRotation2(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      if (var10 && this.riddenByEntity != null) {
         this.prevPosX = this.posX = var1;
         this.prevPosY = this.posY = var3;
         this.prevPosZ = this.posZ = var5;
         this.rotationYaw = var7;
         this.rotationPitch = var8;
         this.boatPosRotationIncrements = 0;
         this.setPosition(var1, var3, var5);
         this.motionX = this.velocityX = 0.0;
         this.motionY = this.velocityY = 0.0;
         this.motionZ = this.velocityZ = 0.0;
      } else {
         if (this.isBoatEmpty) {
            this.boatPosRotationIncrements = var9 + 5;
         } else {
            double var11 = var1 - this.posX;
            double var13 = var3 - this.posY;
            double var15 = var5 - this.posZ;
            double var17 = var11 * var11 + var13 * var13 + var15 * var15;
            if (var17 <= 1.0) {
               return;
            }

            this.boatPosRotationIncrements = 3;
         }

         this.boatX = var1;
         this.boatY = var3;
         this.boatZ = var5;
         this.boatYaw = var7;
         this.boatPitch = var8;
         this.motionX = this.velocityX;
         this.motionY = this.velocityY;
         this.motionZ = this.velocityZ;
      }
   }

   @Override
   public void setVelocity(double var1, double var3, double var5) {
      this.velocityX = this.motionX = var1;
      this.velocityY = this.motionY = var3;
      this.velocityZ = this.motionZ = var5;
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
      double var2 = 0.0;

      for (int var4 = 0; var4 < 5; var4++) {
         double var5 = this.getEntityBoundingBox().minY + (this.getEntityBoundingBox().maxY - this.getEntityBoundingBox().minY) * (var4 + 0) / 5.0 - 0.125;
         double var7 = this.getEntityBoundingBox().minY + (this.getEntityBoundingBox().maxY - this.getEntityBoundingBox().minY) * (var4 + 1) / 5.0 - 0.125;
         AxisAlignedBB var9 = new AxisAlignedBB(
            this.getEntityBoundingBox().minX, var5, this.getEntityBoundingBox().minZ, this.getEntityBoundingBox().maxX, var7, this.getEntityBoundingBox().maxZ
         );
         if (this.worldObj.isAABBInMaterial(var9, Material.water)) {
            var2 += 0.2;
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
               this.worldObj.spawnParticle(EnumParticleTypes.WATER_SPLASH, var15, this.posY - 0.125, var17, this.motionX, this.motionY, this.motionZ);
            } else {
               double var43 = this.posX + var6 + var8 * var11 * 0.7;
               double var44 = this.posZ + var8 - var6 * var11 * 0.7;
               this.worldObj.spawnParticle(EnumParticleTypes.WATER_SPLASH, var43, this.posY - 0.125, var44, this.motionX, this.motionY, this.motionZ);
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
            this.rotationPitch = (float)(this.rotationPitch + (this.boatPitch - this.rotationPitch) / this.boatPosRotationIncrements);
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
            this.motionX = this.motionX + -Math.sin(var25 * (float) Math.PI / 180.0F) * this.speedMultiplier * var21.moveForward * 0.05F;
            this.motionZ = this.motionZ + Math.cos(var25 * (float) Math.PI / 180.0F) * this.speedMultiplier * var21.moveForward * 0.05F;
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
            List var16 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.getEntityBoundingBox().expand(0.2F, 0.0, 0.2F));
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
         this.riddenByEntity.setPosition(this.posX + var1, this.posY + this.getMountedYOffset() + this.riddenByEntity.getYOffset(), this.posZ + var3);
      }
   }

   @Override
   protected void writeEntityToNBT(NBTTagCompound var1) {
   }

   @Override
   protected void readEntityFromNBT(NBTTagCompound var1) {
   }

   @Override
   public boolean interactFirst(EntityPlayer var1) {
      if (this.riddenByEntity != null && this.riddenByEntity instanceof EntityPlayer && this.riddenByEntity != var1) {
         return true;
      } else {
         if (!this.worldObj.isRemote) {
            var1.mountEntity(this);
         }

         return true;
      }
   }

   @Override
   protected void updateFallState(double var1, boolean var3, Block var4, BlockPos var5) {
      if (var3) {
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
      } else if (this.worldObj.getBlockState(new BlockPos(this).down()).getBlock().getMaterial() != Material.water && var1 < 0.0) {
         this.fallDistance = (float)(this.fallDistance - var1);
      }
   }

   public void setDamageTaken(float var1) {
      this.dataWatcher.updateObject(19, var1);
   }

   public float getDamageTaken() {
      return this.dataWatcher.getWatchableObjectFloat(19);
   }

   public void setTimeSinceHit(int var1) {
      this.dataWatcher.updateObject(17, var1);
   }

   public int getTimeSinceHit() {
      return this.dataWatcher.getWatchableObjectInt(17);
   }

   public void setForwardDirection(int var1) {
      this.dataWatcher.updateObject(18, var1);
   }

   public int getForwardDirection() {
      return this.dataWatcher.getWatchableObjectInt(18);
   }

   public void setIsBoatEmpty(boolean var1) {
      this.isBoatEmpty = var1;
   }
}
