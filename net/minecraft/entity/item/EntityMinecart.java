package net.minecraft.entity.item;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRailBase;
import net.minecraft.block.BlockRailPowered;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EntityMinecartCommandBlock;
import net.minecraft.entity.ai.EntityMinecartMobSpawner;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.DamageSource;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.IWorldNameable;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

public abstract class EntityMinecart extends Entity implements IWorldNameable {
   private boolean isInReverse;
   private String entityName;
   private static final int[][][] matrix = new int[][][]{
      {{0, 0, -1}, {0, 0, 1}},
      {{-1, 0, 0}, {1, 0, 0}},
      {{-1, -1, 0}, {1, 0, 0}},
      {{-1, 0, 0}, {1, -1, 0}},
      {{0, 0, -1}, {0, -1, 1}},
      {{0, -1, -1}, {0, 0, 1}},
      {{0, 0, 1}, {1, 0, 0}},
      {{0, 0, 1}, {-1, 0, 0}},
      {{0, 0, -1}, {-1, 0, 0}},
      {{0, 0, -1}, {1, 0, 0}}
   };
   private int turnProgress;
   private double minecartX;
   private double minecartY;
   private double minecartZ;
   private double minecartYaw;
   private double minecartPitch;
   private double velocityX;
   private double velocityY;
   private double velocityZ;

   public EntityMinecart(World var1) {
      super(var1);
      this.preventEntitySpawning = true;
      this.setSize(0.98F, 0.7F);
   }

   public static EntityMinecart getMinecart(World var0, double var1, double var3, double var5, EntityMinecart.EnumMinecartType var7) {
      switch (var7) {
         case CHEST:
            return new EntityMinecartChest(var0, var1, var3, var5);
         case FURNACE:
            return new EntityMinecartFurnace(var0, var1, var3, var5);
         case TNT:
            return new EntityMinecartTNT(var0, var1, var3, var5);
         case SPAWNER:
            return new EntityMinecartMobSpawner(var0, var1, var3, var5);
         case HOPPER:
            return new EntityMinecartHopper(var0, var1, var3, var5);
         case COMMAND_BLOCK:
            return new EntityMinecartCommandBlock(var0, var1, var3, var5);
         default:
            return new EntityMinecartEmpty(var0, var1, var3, var5);
      }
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
      this.dataWatcher.addObject(20, new Integer(0));
      this.dataWatcher.addObject(21, new Integer(6));
      this.dataWatcher.addObject(22, (byte)0);
   }

   @Override
   public AxisAlignedBB getCollisionBox(Entity var1) {
      return var1.canBePushed() ? var1.getEntityBoundingBox() : null;
   }

   @Override
   public AxisAlignedBB getCollisionBoundingBox() {
      return null;
   }

   @Override
   public boolean canBePushed() {
      return true;
   }

   public EntityMinecart(World var1, double var2, double var4, double var6) {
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
      return 0.0;
   }

   @Override
   public boolean attackEntityFrom(DamageSource var1, float var2) {
      if (this.worldObj.isRemote || this.isDead) {
         return true;
      } else if (this.isEntityInvulnerable(var1)) {
         return false;
      } else {
         this.setRollingDirection(-this.getRollingDirection());
         this.setRollingAmplitude(10);
         this.setBeenAttacked();
         this.setDamage(this.getDamage() + var2 * 10.0F);
         boolean var3 = var1.getEntity() instanceof EntityPlayer && ((EntityPlayer)var1.getEntity()).capabilities.isCreativeMode;
         if (var3 || this.getDamage() > 40.0F) {
            if (this.riddenByEntity != null) {
               this.riddenByEntity.mountEntity((Entity)null);
            }

            if (var3 && !this.hasCustomName()) {
               this.setDead();
            } else {
               this.killMinecart(var1);
            }
         }

         return true;
      }
   }

   public void killMinecart(DamageSource var1) {
      this.setDead();
      if (this.worldObj.getGameRules().getBoolean("doEntityDrops")) {
         ItemStack var2 = new ItemStack(Items.minecart, 1);
         if (this.entityName != null) {
            var2.setStackDisplayName(this.entityName);
         }

         this.entityDropItem(var2, 0.0F);
      }
   }

   @Override
   public void performHurtAnimation() {
      this.setRollingDirection(-this.getRollingDirection());
      this.setRollingAmplitude(10);
      this.setDamage(this.getDamage() + this.getDamage() * 10.0F);
   }

   @Override
   public boolean canBeCollidedWith() {
      return !this.isDead;
   }

   @Override
   public void setDead() {
      super.setDead();
   }

   @Override
   public void onUpdate() {
      if (this.getRollingAmplitude() > 0) {
         this.setRollingAmplitude(this.getRollingAmplitude() - 1);
      }

      if (this.getDamage() > 0.0F) {
         this.setDamage(this.getDamage() - 1.0F);
      }

      if (this.posY < -64.0) {
         this.kill();
      }

      if (!this.worldObj.isRemote && this.worldObj instanceof WorldServer) {
         this.worldObj.theProfiler.startSection("portal");
         MinecraftServer var1 = ((WorldServer)this.worldObj).getMinecraftServer();
         int var2 = this.getMaxInPortalTime();
         if (this.inPortal) {
            if (var1.getAllowNether()) {
               if (this.ridingEntity == null && this.portalCounter++ >= var2) {
                  this.portalCounter = var2;
                  this.timeUntilPortal = this.getPortalCooldown();
                  byte var3;
                  if (this.worldObj.provider.getDimensionId() == -1) {
                     var3 = 0;
                  } else {
                     var3 = -1;
                  }

                  this.travelToDimension(var3);
               }

               this.inPortal = false;
            }
         } else {
            if (this.portalCounter > 0) {
               this.portalCounter -= 4;
            }

            if (this.portalCounter < 0) {
               this.portalCounter = 0;
            }
         }

         if (this.timeUntilPortal > 0) {
            this.timeUntilPortal--;
         }

         this.worldObj.theProfiler.endSection();
      }

      if (this.worldObj.isRemote) {
         if (this.turnProgress > 0) {
            double var14 = this.posX + (this.minecartX - this.posX) / this.turnProgress;
            double var17 = this.posY + (this.minecartY - this.posY) / this.turnProgress;
            double var5 = this.posZ + (this.minecartZ - this.posZ) / this.turnProgress;
            double var7 = MathHelper.wrapAngleTo180_double(this.minecartYaw - this.rotationYaw);
            this.rotationYaw = (float)(this.rotationYaw + var7 / this.turnProgress);
            this.rotationPitch = (float)(this.rotationPitch + (this.minecartPitch - this.rotationPitch) / this.turnProgress);
            this.turnProgress--;
            this.setPosition(var14, var17, var5);
            this.setRotation(this.rotationYaw, this.rotationPitch);
         } else {
            this.setPosition(this.posX, this.posY, this.posZ);
            this.setRotation(this.rotationYaw, this.rotationPitch);
         }
      } else {
         this.prevPosX = this.posX;
         this.prevPosY = this.posY;
         this.prevPosZ = this.posZ;
         this.motionY -= 0.04F;
         int var15 = MathHelper.floor_double(this.posX);
         int var16 = MathHelper.floor_double(this.posY);
         int var18 = MathHelper.floor_double(this.posZ);
         if (BlockRailBase.isRailBlock(this.worldObj, new BlockPos(var15, var16 - 1, var18))) {
            var16--;
         }

         BlockPos var4 = new BlockPos(var15, var16, var18);
         IBlockState var19 = this.worldObj.getBlockState(var4);
         if (BlockRailBase.isRailBlock(var19)) {
            this.func_180460_a(var4, var19);
            if (var19.getBlock() == Blocks.activator_rail) {
               this.onActivatorRailPass(var15, var16, var18, var19.getValue(BlockRailPowered.POWERED));
            }
         } else {
            this.moveDerailedMinecart();
         }

         this.doBlockCollisions();
         this.rotationPitch = 0.0F;
         double var6 = this.prevPosX - this.posX;
         double var8 = this.prevPosZ - this.posZ;
         if (var6 * var6 + var8 * var8 > 0.001) {
            this.rotationYaw = (float)(MathHelper.atan2(var8, var6) * 180.0 / Math.PI);
            if (this.isInReverse) {
               this.rotationYaw += 180.0F;
            }
         }

         double var10 = MathHelper.wrapAngleTo180_float(this.rotationYaw - this.prevRotationYaw);
         if (var10 < -170.0 || var10 >= 170.0) {
            this.rotationYaw += 180.0F;
            this.isInReverse = !this.isInReverse;
         }

         this.setRotation(this.rotationYaw, this.rotationPitch);

         for (Entity var13 : this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.getEntityBoundingBox().expand(0.2F, 0.0, 0.2F))) {
            if (var13 != this.riddenByEntity && var13.canBePushed() && var13 instanceof EntityMinecart) {
               var13.applyEntityCollision(this);
            }
         }

         if (this.riddenByEntity != null && this.riddenByEntity.isDead) {
            if (this.riddenByEntity.ridingEntity == this) {
               this.riddenByEntity.ridingEntity = null;
            }

            this.riddenByEntity = null;
         }

         this.handleWaterMovement();
      }
   }

   protected double getMaximumSpeed() {
      return 0.4;
   }

   public void onActivatorRailPass(int var1, int var2, int var3, boolean var4) {
   }

   protected void moveDerailedMinecart() {
      double var1 = this.getMaximumSpeed();
      this.motionX = MathHelper.clamp_double(this.motionX, -var1, var1);
      this.motionZ = MathHelper.clamp_double(this.motionZ, -var1, var1);
      if (this.onGround) {
         this.motionX *= 0.5;
         this.motionY *= 0.5;
         this.motionZ *= 0.5;
      }

      this.moveEntity(this.motionX, this.motionY, this.motionZ);
      if (!this.onGround) {
         this.motionX *= 0.95F;
         this.motionY *= 0.95F;
         this.motionZ *= 0.95F;
      }
   }

   protected void func_180460_a(BlockPos var1, IBlockState var2) {
      this.fallDistance = 0.0F;
      Vec3 var3 = this.func_70489_a(this.posX, this.posY, this.posZ);
      this.posY = var1.getY();
      boolean var4 = false;
      boolean var5 = false;
      BlockRailBase var6 = (BlockRailBase)var2.getBlock();
      if (var6 == Blocks.golden_rail) {
         var4 = var2.getValue(BlockRailPowered.POWERED);
         var5 = !var4;
      }

      BlockRailBase.EnumRailDirection var9 = var2.getValue(var6.getShapeProperty());
      switch (var9) {
         case ASCENDING_EAST:
            this.motionX -= 0.0078125;
            this.posY++;
            break;
         case ASCENDING_WEST:
            this.motionX += 0.0078125;
            this.posY++;
            break;
         case ASCENDING_NORTH:
            this.motionZ += 0.0078125;
            this.posY++;
            break;
         case ASCENDING_SOUTH:
            this.motionZ -= 0.0078125;
            this.posY++;
      }

      int[][] var10 = matrix[var9.getMetadata()];
      double var11 = var10[1][0] - var10[0][0];
      double var13 = var10[1][2] - var10[0][2];
      double var15 = Math.sqrt(var11 * var11 + var13 * var13);
      double var17 = this.motionX * var11 + this.motionZ * var13;
      if (var17 < 0.0) {
         var11 = -var11;
         var13 = -var13;
      }

      double var19 = Math.sqrt(this.motionX * this.motionX + this.motionZ * this.motionZ);
      if (var19 > 2.0) {
         var19 = 2.0;
      }

      this.motionX = var19 * var11 / var15;
      this.motionZ = var19 * var13 / var15;
      if (this.riddenByEntity instanceof EntityLivingBase) {
         double var21 = ((EntityLivingBase)this.riddenByEntity).moveForward;
         if (var21 > 0.0) {
            double var23 = -Math.sin(this.riddenByEntity.rotationYaw * (float) Math.PI / 180.0F);
            double var25 = Math.cos(this.riddenByEntity.rotationYaw * (float) Math.PI / 180.0F);
            double var27 = this.motionX * this.motionX + this.motionZ * this.motionZ;
            if (var27 < 0.01) {
               this.motionX += var23 * 0.1;
               this.motionZ += var25 * 0.1;
               var5 = false;
            }
         }
      }

      if (var5) {
         double var46 = Math.sqrt(this.motionX * this.motionX + this.motionZ * this.motionZ);
         if (var46 < 0.03) {
            this.motionX *= 0.0;
            this.motionY *= 0.0;
            this.motionZ *= 0.0;
         } else {
            this.motionX *= 0.5;
            this.motionY *= 0.0;
            this.motionZ *= 0.5;
         }
      }

      double var48 = var1.getX() + 0.5 + var10[0][0] * 0.5;
      double var49 = var1.getZ() + 0.5 + var10[0][2] * 0.5;
      double var50 = var1.getX() + 0.5 + var10[1][0] * 0.5;
      double var29 = var1.getZ() + 0.5 + var10[1][2] * 0.5;
      var11 = var50 - var48;
      var13 = var29 - var49;
      double var47;
      if (var11 == 0.0) {
         this.posX = var1.getX() + 0.5;
         var47 = this.posZ - var1.getZ();
      } else if (var13 == 0.0) {
         this.posZ = var1.getZ() + 0.5;
         var47 = this.posX - var1.getX();
      } else {
         double var31 = this.posX - var48;
         double var33 = this.posZ - var49;
         var47 = (var31 * var11 + var33 * var13) * 2.0;
      }

      this.posX = var48 + var11 * var47;
      this.posZ = var49 + var13 * var47;
      this.setPosition(this.posX, this.posY, this.posZ);
      double var51 = this.motionX;
      double var53 = this.motionZ;
      if (this.riddenByEntity != null) {
         var51 *= 0.75;
         var53 *= 0.75;
      }

      double var35 = this.getMaximumSpeed();
      var51 = MathHelper.clamp_double(var51, -var35, var35);
      var53 = MathHelper.clamp_double(var53, -var35, var35);
      this.moveEntity(var51, 0.0, var53);
      if (var10[0][1] != 0
         && MathHelper.floor_double(this.posX) - var1.getX() == var10[0][0]
         && MathHelper.floor_double(this.posZ) - var1.getZ() == var10[0][2]) {
         this.setPosition(this.posX, this.posY + var10[0][1], this.posZ);
      } else if (var10[1][1] != 0
         && MathHelper.floor_double(this.posX) - var1.getX() == var10[1][0]
         && MathHelper.floor_double(this.posZ) - var1.getZ() == var10[1][2]) {
         this.setPosition(this.posX, this.posY + var10[1][1], this.posZ);
      }

      this.applyDrag();
      Vec3 var37 = this.func_70489_a(this.posX, this.posY, this.posZ);
      if (var37 != null && var3 != null) {
         double var38 = (var3.yCoord - var37.yCoord) * 0.05;
         var19 = Math.sqrt(this.motionX * this.motionX + this.motionZ * this.motionZ);
         if (var19 > 0.0) {
            this.motionX = this.motionX / var19 * (var19 + var38);
            this.motionZ = this.motionZ / var19 * (var19 + var38);
         }

         this.setPosition(this.posX, var37.yCoord, this.posZ);
      }

      int var55 = MathHelper.floor_double(this.posX);
      int var39 = MathHelper.floor_double(this.posZ);
      if (var55 != var1.getX() || var39 != var1.getZ()) {
         var19 = Math.sqrt(this.motionX * this.motionX + this.motionZ * this.motionZ);
         this.motionX = var19 * (var55 - var1.getX());
         this.motionZ = var19 * (var39 - var1.getZ());
      }

      if (var4) {
         double var40 = Math.sqrt(this.motionX * this.motionX + this.motionZ * this.motionZ);
         if (var40 > 0.01) {
            this.motionX = this.motionX + this.motionX / var40 * 0.06;
            this.motionZ = this.motionZ + this.motionZ / var40 * 0.06;
         } else if (var9 == BlockRailBase.EnumRailDirection.EAST_WEST) {
            if (this.worldObj.getBlockState(var1.west()).getBlock().isNormalCube()) {
               this.motionX = 0.02;
            } else if (this.worldObj.getBlockState(var1.east()).getBlock().isNormalCube()) {
               this.motionX = -0.02;
            }
         } else if (var9 == BlockRailBase.EnumRailDirection.NORTH_SOUTH) {
            if (this.worldObj.getBlockState(var1.north()).getBlock().isNormalCube()) {
               this.motionZ = 0.02;
            } else if (this.worldObj.getBlockState(var1.south()).getBlock().isNormalCube()) {
               this.motionZ = -0.02;
            }
         }
      }
   }

   protected void applyDrag() {
      if (this.riddenByEntity != null) {
         this.motionX *= 0.997F;
         this.motionY *= 0.0;
         this.motionZ *= 0.997F;
      } else {
         this.motionX *= 0.96F;
         this.motionY *= 0.0;
         this.motionZ *= 0.96F;
      }
   }

   @Override
   public void setPosition(double var1, double var3, double var5) {
      this.posX = var1;
      this.posY = var3;
      this.posZ = var5;
      float var7 = this.width / 2.0F;
      float var8 = this.height;
      this.setEntityBoundingBox(new AxisAlignedBB(var1 - var7, var3, var5 - var7, var1 + var7, var3 + var8, var5 + var7));
   }

   public Vec3 func_70495_a(double var1, double var3, double var5, double var7) {
      int var9 = MathHelper.floor_double(var1);
      int var10 = MathHelper.floor_double(var3);
      int var11 = MathHelper.floor_double(var5);
      if (BlockRailBase.isRailBlock(this.worldObj, new BlockPos(var9, var10 - 1, var11))) {
         var10--;
      }

      IBlockState var12 = this.worldObj.getBlockState(new BlockPos(var9, var10, var11));
      if (BlockRailBase.isRailBlock(var12)) {
         BlockRailBase.EnumRailDirection var13 = var12.getValue(((BlockRailBase)var12.getBlock()).getShapeProperty());
         var3 = var10;
         if (var13.isAscending()) {
            var3 = var10 + 1;
         }

         int[][] var14 = matrix[var13.getMetadata()];
         double var15 = var14[1][0] - var14[0][0];
         double var17 = var14[1][2] - var14[0][2];
         double var19 = Math.sqrt(var15 * var15 + var17 * var17);
         var15 /= var19;
         var17 /= var19;
         var1 += var15 * var7;
         var5 += var17 * var7;
         if (var14[0][1] != 0 && MathHelper.floor_double(var1) - var9 == var14[0][0] && MathHelper.floor_double(var5) - var11 == var14[0][2]) {
            var3 += var14[0][1];
         } else if (var14[1][1] != 0 && MathHelper.floor_double(var1) - var9 == var14[1][0] && MathHelper.floor_double(var5) - var11 == var14[1][2]) {
            var3 += var14[1][1];
         }

         return this.func_70489_a(var1, var3, var5);
      } else {
         return null;
      }
   }

   public Vec3 func_70489_a(double var1, double var3, double var5) {
      int var7 = MathHelper.floor_double(var1);
      int var8 = MathHelper.floor_double(var3);
      int var9 = MathHelper.floor_double(var5);
      if (BlockRailBase.isRailBlock(this.worldObj, new BlockPos(var7, var8 - 1, var9))) {
         var8--;
      }

      IBlockState var10 = this.worldObj.getBlockState(new BlockPos(var7, var8, var9));
      if (BlockRailBase.isRailBlock(var10)) {
         BlockRailBase.EnumRailDirection var11 = var10.getValue(((BlockRailBase)var10.getBlock()).getShapeProperty());
         int[][] var12 = matrix[var11.getMetadata()];
         double var15 = var7 + 0.5 + var12[0][0] * 0.5;
         double var17 = var8 + 0.0625 + var12[0][1] * 0.5;
         double var19 = var9 + 0.5 + var12[0][2] * 0.5;
         double var21 = var7 + 0.5 + var12[1][0] * 0.5;
         double var23 = var8 + 0.0625 + var12[1][1] * 0.5;
         double var25 = var9 + 0.5 + var12[1][2] * 0.5;
         double var27 = var21 - var15;
         double var29 = (var23 - var17) * 2.0;
         double var31 = var25 - var19;
         double var13;
         if (var27 == 0.0) {
            double var10000 = var7 + 0.5;
            var13 = var5 - var9;
         } else if (var31 == 0.0) {
            double var40 = var9 + 0.5;
            var13 = var1 - var7;
         } else {
            double var33 = var1 - var15;
            double var35 = var5 - var19;
            var13 = (var33 * var27 + var35 * var31) * 2.0;
         }

         var1 = var15 + var27 * var13;
         var3 = var17 + var29 * var13;
         var5 = var19 + var31 * var13;
         if (var29 < 0.0) {
            var3++;
         }

         if (var29 > 0.0) {
            var3 += 0.5;
         }

         return new Vec3(var1, var3, var5);
      } else {
         return null;
      }
   }

   @Override
   protected void readEntityFromNBT(NBTTagCompound var1) {
      if (var1.getBoolean("CustomDisplayTile")) {
         int var2 = var1.getInteger("DisplayData");
         if (var1.hasKey("DisplayTile", 8)) {
            Block var3 = Block.getBlockFromName(var1.getString("DisplayTile"));
            if (var3 == null) {
               this.func_174899_a(Blocks.air.getDefaultState());
            } else {
               this.func_174899_a(var3.getStateFromMeta(var2));
            }
         } else {
            Block var4 = Block.getBlockById(var1.getInteger("DisplayTile"));
            if (var4 == null) {
               this.func_174899_a(Blocks.air.getDefaultState());
            } else {
               this.func_174899_a(var4.getStateFromMeta(var2));
            }
         }

         this.setDisplayTileOffset(var1.getInteger("DisplayOffset"));
      }

      if (var1.hasKey("CustomName", 8) && var1.getString("CustomName").length() > 0) {
         this.entityName = var1.getString("CustomName");
      }
   }

   @Override
   protected void writeEntityToNBT(NBTTagCompound var1) {
      if (this.hasDisplayTile()) {
         var1.setBoolean("CustomDisplayTile", true);
         IBlockState var2 = this.getDisplayTile();
         ResourceLocation var3 = Block.blockRegistry.getNameForObject(var2.getBlock());
         var1.setString("DisplayTile", var3 == null ? "" : var3.toString());
         var1.setInteger("DisplayData", var2.getBlock().getMetaFromState(var2));
         var1.setInteger("DisplayOffset", this.getDisplayTileOffset());
      }

      if (this.entityName != null && this.entityName.length() > 0) {
         var1.setString("CustomName", this.entityName);
      }
   }

   @Override
   public void applyEntityCollision(Entity var1) {
      if (!this.worldObj.isRemote && !var1.noClip && !this.noClip && var1 != this.riddenByEntity) {
         if (var1 instanceof EntityLivingBase
            && !(var1 instanceof EntityPlayer)
            && !(var1 instanceof EntityIronGolem)
            && this.getMinecartType() == EntityMinecart.EnumMinecartType.RIDEABLE
            && this.motionX * this.motionX + this.motionZ * this.motionZ > 0.01
            && this.riddenByEntity == null
            && var1.ridingEntity == null) {
            var1.mountEntity(this);
         }

         double var2 = var1.posX - this.posX;
         double var4 = var1.posZ - this.posZ;
         double var6 = var2 * var2 + var4 * var4;
         if (var6 >= 1.0E-4F) {
            var6 = MathHelper.sqrt_double(var6);
            var2 /= var6;
            var4 /= var6;
            double var8 = 1.0 / var6;
            if (var8 > 1.0) {
               var8 = 1.0;
            }

            var2 *= var8;
            var4 *= var8;
            var2 *= 0.1F;
            var4 *= 0.1F;
            var2 *= 1.0F - this.entityCollisionReduction;
            var4 *= 1.0F - this.entityCollisionReduction;
            var2 *= 0.5;
            var4 *= 0.5;
            if (var1 instanceof EntityMinecart) {
               double var10 = var1.posX - this.posX;
               double var12 = var1.posZ - this.posZ;
               Vec3 var14 = new Vec3(var10, 0.0, var12).normalize();
               Vec3 var15 = new Vec3(
                     MathHelper.cos(this.rotationYaw * (float) Math.PI / 180.0F), 0.0, MathHelper.sin(this.rotationYaw * (float) Math.PI / 180.0F)
                  )
                  .normalize();
               double var16 = Math.abs(var14.dotProduct(var15));
               if (var16 < 0.8F) {
                  return;
               }

               double var18 = var1.motionX + this.motionX;
               double var20 = var1.motionZ + this.motionZ;
               if (((EntityMinecart)var1).getMinecartType() == EntityMinecart.EnumMinecartType.FURNACE
                  && this.getMinecartType() != EntityMinecart.EnumMinecartType.FURNACE) {
                  this.motionX *= 0.2F;
                  this.motionZ *= 0.2F;
                  this.addVelocity(var1.motionX - var2, 0.0, var1.motionZ - var4);
                  var1.motionX *= 0.95F;
                  var1.motionZ *= 0.95F;
               } else if (((EntityMinecart)var1).getMinecartType() != EntityMinecart.EnumMinecartType.FURNACE
                  && this.getMinecartType() == EntityMinecart.EnumMinecartType.FURNACE) {
                  var1.motionX *= 0.2F;
                  var1.motionZ *= 0.2F;
                  var1.addVelocity(this.motionX + var2, 0.0, this.motionZ + var4);
                  this.motionX *= 0.95F;
                  this.motionZ *= 0.95F;
               } else {
                  var18 /= 2.0;
                  var20 /= 2.0;
                  this.motionX *= 0.2F;
                  this.motionZ *= 0.2F;
                  this.addVelocity(var18 - var2, 0.0, var20 - var4);
                  var1.motionX *= 0.2F;
                  var1.motionZ *= 0.2F;
                  var1.addVelocity(var18 + var2, 0.0, var20 + var4);
               }
            } else {
               this.addVelocity(-var2, 0.0, -var4);
               var1.addVelocity(var2 / 4.0, 0.0, var4 / 4.0);
            }
         }
      }
   }

   @Override
   public void setPositionAndRotation2(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      this.minecartX = var1;
      this.minecartY = var3;
      this.minecartZ = var5;
      this.minecartYaw = var7;
      this.minecartPitch = var8;
      this.turnProgress = var9 + 2;
      this.motionX = this.velocityX;
      this.motionY = this.velocityY;
      this.motionZ = this.velocityZ;
   }

   @Override
   public void setVelocity(double var1, double var3, double var5) {
      this.velocityX = this.motionX = var1;
      this.velocityY = this.motionY = var3;
      this.velocityZ = this.motionZ = var5;
   }

   public void setDamage(float var1) {
      this.dataWatcher.updateObject(19, var1);
   }

   public float getDamage() {
      return this.dataWatcher.getWatchableObjectFloat(19);
   }

   public void setRollingAmplitude(int var1) {
      this.dataWatcher.updateObject(17, var1);
   }

   public int getRollingAmplitude() {
      return this.dataWatcher.getWatchableObjectInt(17);
   }

   public void setRollingDirection(int var1) {
      this.dataWatcher.updateObject(18, var1);
   }

   public int getRollingDirection() {
      return this.dataWatcher.getWatchableObjectInt(18);
   }

   public abstract EntityMinecart.EnumMinecartType getMinecartType();

   public IBlockState getDisplayTile() {
      return !this.hasDisplayTile() ? this.getDefaultDisplayTile() : Block.getStateById(this.getDataWatcher().getWatchableObjectInt(20));
   }

   public IBlockState getDefaultDisplayTile() {
      return Blocks.air.getDefaultState();
   }

   public int getDisplayTileOffset() {
      return !this.hasDisplayTile() ? this.getDefaultDisplayTileOffset() : this.getDataWatcher().getWatchableObjectInt(21);
   }

   public int getDefaultDisplayTileOffset() {
      return 6;
   }

   public void func_174899_a(IBlockState var1) {
      this.getDataWatcher().updateObject(20, Block.getStateId(var1));
      this.setHasDisplayTile(true);
   }

   public void setDisplayTileOffset(int var1) {
      this.getDataWatcher().updateObject(21, var1);
      this.setHasDisplayTile(true);
   }

   public boolean hasDisplayTile() {
      return this.getDataWatcher().getWatchableObjectByte(22) == 1;
   }

   public void setHasDisplayTile(boolean var1) {
      this.getDataWatcher().updateObject(22, (byte)(var1 ? 1 : 0));
   }

   @Override
   public void setCustomNameTag(String var1) {
      this.entityName = var1;
   }

   @Override
   public String getName() {
      return this.entityName != null ? this.entityName : super.getName();
   }

   @Override
   public boolean hasCustomName() {
      return this.entityName != null;
   }

   @Override
   public String getCustomNameTag() {
      return this.entityName;
   }

   @Override
   public IChatComponent getDisplayName() {
      if (this.hasCustomName()) {
         ChatComponentText var2 = new ChatComponentText(this.entityName);
         var2.getChatStyle().setChatHoverEvent(this.getHoverEvent());
         var2.getChatStyle().setInsertion(this.getUniqueID().toString());
         return var2;
      } else {
         ChatComponentTranslation var1 = new ChatComponentTranslation(this.getName());
         var1.getChatStyle().setChatHoverEvent(this.getHoverEvent());
         var1.getChatStyle().setInsertion(this.getUniqueID().toString());
         return var1;
      }
   }

   public static enum EnumMinecartType {
      RIDEABLE(0, "MinecartRideable"),
      CHEST(1, "MinecartChest"),
      FURNACE(2, "MinecartFurnace"),
      TNT(3, "MinecartTNT"),
      SPAWNER(4, "MinecartSpawner"),
      HOPPER(5, "MinecartHopper"),
      COMMAND_BLOCK(6, "MinecartCommandBlock");

      private static final Map<Integer, EntityMinecart.EnumMinecartType> ID_LOOKUP = Maps.newHashMap();
      private final int networkID;
      private final String name;

      private EnumMinecartType(int var3, String var4) {
         this.networkID = var3;
         this.name = var4;
      }

      public int getNetworkID() {
         return this.networkID;
      }

      public String getName() {
         return this.name;
      }

      public static EntityMinecart.EnumMinecartType byNetworkID(int var0) {
         EntityMinecart.EnumMinecartType var1 = ID_LOOKUP.get(var0);
         return var1 == null ? RIDEABLE : var1;
      }

      static {
         for (EntityMinecart.EnumMinecartType var3 : values()) {
            ID_LOOKUP.put(var3.getNetworkID(), var3);
         }
      }
   }
}
