package net.minecraft.entity;

import a.core.event.C241;
import a.core.event.C303;
import a.core.event.C347;
import a.modules.impl.render.C359;
import a.modules.impl.movement.C95;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockWall;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.pattern.BlockPattern;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.command.CommandResultStats;
import net.minecraft.command.ICommandSender;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.EnchantmentProtection;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.event.HoverEvent;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ReportedException;
import net.minecraft.util.StatCollector;
import net.minecraft.util.Vec3;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

public abstract class Entity implements ICommandSender {
   private static final AxisAlignedBB ZERO_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
   private static int nextEntityID;
   private int entityId;
   public double renderDistanceWeight;
   public boolean preventEntitySpawning;
   public Entity riddenByEntity;
   public Entity ridingEntity;
   public boolean forceSpawn;
   public World worldObj;
   public double prevPosX;
   public double prevPosY;
   public int offGroundTicks;
   public int onGroundTicks;
   public double prevPosZ;
   public double posX;
   public double posY;
   public double posZ;
   public double motionX;
   public double motionY;
   public double motionZ;
   public float rotationYaw;
   public float rotationPitch;
   public float prevRotationYaw;
   public float prevRotationPitch;
   private AxisAlignedBB boundingBox;
   public boolean onGround;
   public boolean isCollidedHorizontally;
   public boolean isCollidedVertically;
   public boolean isCollided;
   public boolean velocityChanged;
   public boolean isInWeb;
   private boolean isOutsideBorder;
   public boolean isDead;
   public float width;
   public float height;
   public float prevDistanceWalkedModified;
   public float distanceWalkedModified;
   public float distanceWalkedOnStepModified;
   public float fallDistance;
   private int nextStepDistance;
   public double lastTickPosX;
   public double lastTickPosY;
   public double lastTickPosZ;
   public float stepHeight;
   public boolean noClip;
   public float entityCollisionReduction;
   protected Random rand;
   public int ticksExisted;
   public int fireResistance;
   private int fire;
   protected boolean inWater;
   public int hurtResistantTime;
   protected boolean firstUpdate;
   protected boolean isImmuneToFire;
   protected DataWatcher dataWatcher;
   private double entityRiderPitchDelta;
   private double entityRiderYawDelta;
   public boolean addedToChunk;
   public int chunkCoordX;
   public int chunkCoordY;
   public int chunkCoordZ;
   public int serverPosX;
   public int serverPosY;
   public int serverPosZ;
   public boolean ignoreFrustumCheck;
   public boolean isAirBorne;
   public int timeUntilPortal;
   public boolean inPortal;
   protected int portalCounter;
   public int dimension;
   protected BlockPos lastPortalPos;
   protected Vec3 lastPortalVec;
   protected EnumFacing teleportDirection;
   private boolean invulnerable;
   protected UUID entityUniqueID;
   private final CommandResultStats cmdResultStats;
   private IChatComponent cachedDisplayName;

   public double getPrevPosX() {
      return this.prevPosX;
   }

   public double getPrevPosY() {
      return this.prevPosY;
   }

   public double getPrevPosZ() {
      return this.prevPosZ;
   }

   public double getPosX() {
      return this.posX;
   }

   public double getPosY() {
      return this.posY;
   }

   public double getPosZ() {
      return this.posZ;
   }

   public double getMotionX() {
      return this.motionX;
   }

   public double getMotionY() {
      return this.motionY;
   }

   public double getMotionZ() {
      return this.motionZ;
   }

   public boolean isOnGround() {
      return this.onGround;
   }

   public boolean isCollidedHorizontally() {
      return this.isCollidedHorizontally;
   }

   public boolean isCollidedVertically() {
      return this.isCollidedVertically;
   }

   public boolean isCollided() {
      return this.isCollided;
   }

   public int getEntityId() {
      return this.entityId;
   }

   public void setEntityId(int var1) {
      this.entityId = var1;
   }

   public void onKillCommand() {
      this.setDead();
   }

   public Entity(World var1) {
      this.entityId = nextEntityID++;
      this.renderDistanceWeight = 1.0;
      this.boundingBox = ZERO_AABB;
      this.width = 0.6F;
      this.height = 1.8F;
      this.nextStepDistance = 1;
      this.rand = new Random();
      this.fireResistance = 1;
      this.firstUpdate = true;
      this.entityUniqueID = MathHelper.getRandomUuid(this.rand);
      this.cmdResultStats = new CommandResultStats();
      this.worldObj = var1;
      this.setPosition(0.0, 0.0, 0.0);
      if (var1 != null) {
         this.dimension = var1.provider.getDimensionId();
      }

      this.dataWatcher = new DataWatcher(this);
      this.dataWatcher.addObject(0, (byte)0);
      this.dataWatcher.addObject(1, (short)300);
      this.dataWatcher.addObject(3, (byte)0);
      this.dataWatcher.addObject(2, "");
      this.dataWatcher.addObject(4, (byte)0);
      this.entityInit();
   }

   protected abstract void entityInit();

   public DataWatcher getDataWatcher() {
      return this.dataWatcher;
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof Entity && ((Entity)var1).entityId == this.entityId;
   }

   @Override
   public int hashCode() {
      return this.entityId;
   }

   protected void preparePlayerToSpawn() {
      if (this.worldObj != null) {
         while (true) {
            if (this.posY > 0.0 && this.posY < 256.0) {
               this.setPosition(this.posX, this.posY, this.posZ);
               if (!this.worldObj.getCollidingBoundingBoxes(this, this.getEntityBoundingBox()).isEmpty()) {
                  this.posY++;
                  continue;
               }
            }

            this.motionX = this.motionY = this.motionZ = 0.0;
            this.rotationPitch = 0.0F;
            break;
         }
      }
   }

   public void setDead() {
      this.isDead = true;
   }

   protected void setSize(float var1, float var2) {
      if (var1 != this.width || var2 != this.height) {
         float var3 = this.width;
         this.width = var1;
         this.height = var2;
         this.setEntityBoundingBox(
            new AxisAlignedBB(
               this.getEntityBoundingBox().minX,
               this.getEntityBoundingBox().minY,
               this.getEntityBoundingBox().minZ,
               this.getEntityBoundingBox().minX + this.width,
               this.getEntityBoundingBox().minY + this.height,
               this.getEntityBoundingBox().minZ + this.width
            )
         );
         if (this.width > var3 && !this.firstUpdate && !this.worldObj.isRemote) {
            this.moveEntity(var3 - this.width, 0.0, var3 - this.width);
         }
      }
   }

   protected void setRotation(float var1, float var2) {
      this.rotationYaw = var1 % 360.0F;
      this.rotationPitch = var2 % 360.0F;
   }

   public void setPosition(double var1, double var3, double var5) {
      this.posX = var1;
      this.posY = var3;
      this.posZ = var5;
      float var7 = this.width / 2.0F;
      float var8 = this.height;
      this.setEntityBoundingBox(new AxisAlignedBB(var1 - var7, var3, var5 - var7, var1 + var7, var3 + var8, var5 + var7));
   }

   public void setAngles(float var1, float var2) {
      float var3 = this.rotationPitch;
      float var4 = this.rotationYaw;
      this.rotationYaw = (float)(this.rotationYaw + var1 * 0.15);
      this.rotationPitch = (float)(this.rotationPitch - var2 * 0.15);
      this.rotationPitch = MathHelper.clamp_float(this.rotationPitch, -90.0F, 90.0F);
      this.prevRotationPitch = this.prevRotationPitch + (this.rotationPitch - var3);
      this.prevRotationYaw = this.prevRotationYaw + (this.rotationYaw - var4);
   }

   public void onUpdate() {
      this.onEntityUpdate();
   }

   public void onEntityUpdate() {
      this.worldObj.theProfiler.startSection("entityBaseTick");
      if (this.ridingEntity != null && this.ridingEntity.isDead) {
         this.ridingEntity = null;
      }

      this.prevDistanceWalkedModified = this.distanceWalkedModified;
      this.prevPosX = this.posX;
      this.prevPosY = this.posY;
      this.prevPosZ = this.posZ;
      this.prevRotationPitch = this.rotationPitch;
      this.prevRotationYaw = this.rotationYaw;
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

      this.spawnRunningParticles();
      this.handleWaterMovement();
      if (this.worldObj.isRemote) {
         this.fire = 0;
      } else if (this.fire > 0) {
         if (this.isImmuneToFire) {
            this.fire -= 4;
            if (this.fire < 0) {
               this.fire = 0;
            }
         } else {
            if (this.fire % 20 == 0) {
               this.attackEntityFrom(DamageSource.onFire, 1.0F);
            }

            this.fire--;
         }
      }

      if (this.isInLava()) {
         this.setOnFireFromLava();
         this.fallDistance *= 0.5F;
      }

      if (this.posY < -64.0) {
         this.kill();
      }

      if (!this.worldObj.isRemote) {
         this.setFlag(0, this.fire > 0);
      }

      this.firstUpdate = false;
      this.worldObj.theProfiler.endSection();
   }

   public int getMaxInPortalTime() {
      return 0;
   }

   protected void setOnFireFromLava() {
      if (!this.isImmuneToFire) {
         this.attackEntityFrom(DamageSource.lava, 4.0F);
         this.setFire(15);
      }
   }

   public void setFire(int var1) {
      int var2 = var1 * 20;
      var2 = EnchantmentProtection.getFireTimeForEntity(this, var2);
      if (this.fire < var2) {
         this.fire = var2;
      }
   }

   public void extinguish() {
      this.fire = 0;
   }

   protected void kill() {
      this.setDead();
   }

   public boolean isOffsetPositionInLiquid(double var1, double var3, double var5) {
      AxisAlignedBB var7 = this.getEntityBoundingBox().offset(var1, var3, var5);
      return this.isLiquidPresentInAABB(var7);
   }

   private boolean isLiquidPresentInAABB(AxisAlignedBB var1) {
      return this.worldObj.getCollidingBoundingBoxes(this, var1).isEmpty() && !this.worldObj.isAnyLiquid(var1);
   }

   public void moveEntity(double var1, double var3, double var5) {
      if (this.noClip) {
         this.setEntityBoundingBox(this.getEntityBoundingBox().offset(var1, var3, var5));
         this.resetPositionToBB();
      } else {
         this.worldObj.theProfiler.startSection("move");
         double var7 = this.posX;
         double var9 = this.posY;
         double var11 = this.posZ;
         if (this.isInWeb) {
            this.isInWeb = false;
            var1 *= 0.25;
            var3 *= 0.05F;
            var5 *= 0.25;
            this.motionX = 0.0;
            this.motionY = 0.0;
            this.motionZ = 0.0;
         }

         double var13 = var1;
         double var15 = var3;
         double var17 = var5;
         C241 var19 = new C241();
         C359.INSTANCE.getEventProtocol().handleEvent(var19);
         boolean var20 = this.onGround && (this.isSneaking() || var19.isSafe()) && this instanceof EntityPlayer;
         if (var20) {
            for (; var1 != 0.0 && this.worldObj.getCollidingBoundingBoxes(this, this.getEntityBoundingBox().offset(var1, -1.0, 0.0)).isEmpty(); var13 = var1) {
               if (var1 < 0.05 && var1 >= -0.05) {
                  var1 = 0.0;
               } else if (var1 > 0.0) {
                  var1 -= 0.05;
               } else {
                  var1 += 0.05;
               }
            }

            for (; var5 != 0.0 && this.worldObj.getCollidingBoundingBoxes(this, this.getEntityBoundingBox().offset(0.0, -1.0, var5)).isEmpty(); var17 = var5) {
               if (var5 < 0.05 && var5 >= -0.05) {
                  var5 = 0.0;
               } else if (var5 > 0.0) {
                  var5 -= 0.05;
               } else {
                  var5 += 0.05;
               }
            }

            for (;
               var1 != 0.0 && var5 != 0.0 && this.worldObj.getCollidingBoundingBoxes(this, this.getEntityBoundingBox().offset(var1, -1.0, var5)).isEmpty();
               var17 = var5
            ) {
               if (var1 < 0.05 && var1 >= -0.05) {
                  var1 = 0.0;
               } else if (var1 > 0.0) {
                  var1 -= 0.05;
               } else {
                  var1 += 0.05;
               }

               var13 = var1;
               if (var5 < 0.05 && var5 >= -0.05) {
                  var5 = 0.0;
               } else if (var5 > 0.0) {
                  var5 -= 0.05;
               } else {
                  var5 += 0.05;
               }
            }
         }

         List var21 = this.worldObj.getCollidingBoundingBoxes(this, this.getEntityBoundingBox().addCoord(var1, var3, var5));
         AxisAlignedBB var22 = this.getEntityBoundingBox();

         for (AxisAlignedBB var24 : var21) {
            var3 = var24.calculateYOffset(this.getEntityBoundingBox(), var3);
         }

         this.setEntityBoundingBox(this.getEntityBoundingBox().offset(0.0, var3, 0.0));
         boolean var55 = this.onGround || var15 != var3 && var15 < 0.0;

         for (AxisAlignedBB var25 : var21) {
            var1 = var25.calculateXOffset(this.getEntityBoundingBox(), var1);
         }

         this.setEntityBoundingBox(this.getEntityBoundingBox().offset(var1, 0.0, 0.0));

         for (AxisAlignedBB var60 : var21) {
            var5 = var60.calculateZOffset(this.getEntityBoundingBox(), var5);
         }

         this.setEntityBoundingBox(this.getEntityBoundingBox().offset(0.0, 0.0, var5));
         if (this.stepHeight > 0.0F && var55 && (var13 != var1 || var17 != var5)) {
            double var58 = var1;
            double var26 = var3;
            double var28 = var5;
            AxisAlignedBB var30 = this.getEntityBoundingBox();
            this.setEntityBoundingBox(var22);
            var3 = this.stepHeight;
            List var31 = this.worldObj.getCollidingBoundingBoxes(this, this.getEntityBoundingBox().addCoord(var13, var3, var17));
            AxisAlignedBB var32 = this.getEntityBoundingBox();
            AxisAlignedBB var33 = var32.addCoord(var13, 0.0, var17);
            double var34 = var3;

            for (AxisAlignedBB var37 : var31) {
               var34 = var37.calculateYOffset(var33, var34);
            }

            var32 = var32.offset(0.0, var34, 0.0);
            double var73 = var13;

            for (AxisAlignedBB var39 : var31) {
               var73 = var39.calculateXOffset(var32, var73);
            }

            var32 = var32.offset(var73, 0.0, 0.0);
            double var74 = var17;

            for (AxisAlignedBB var41 : var31) {
               var74 = var41.calculateZOffset(var32, var74);
            }

            var32 = var32.offset(0.0, 0.0, var74);
            AxisAlignedBB var75 = this.getEntityBoundingBox();
            double var79 = var3;

            for (AxisAlignedBB var44 : var31) {
               var79 = var44.calculateYOffset(var75, var79);
            }

            var75 = var75.offset(0.0, var79, 0.0);
            double var80 = var13;

            for (AxisAlignedBB var46 : var31) {
               var80 = var46.calculateXOffset(var75, var80);
            }

            var75 = var75.offset(var80, 0.0, 0.0);
            double var81 = var17;

            for (AxisAlignedBB var48 : var31) {
               var81 = var48.calculateZOffset(var75, var81);
            }

            var75 = var75.offset(0.0, 0.0, var81);
            double var82 = var73 * var73 + var74 * var74;
            double var49 = var80 * var80 + var81 * var81;
            if (var82 > var49) {
               var1 = var73;
               var5 = var74;
               var3 = -var34;
               this.setEntityBoundingBox(var32);
            } else {
               var1 = var80;
               var5 = var81;
               var3 = -var79;
               this.setEntityBoundingBox(var75);
            }

            for (AxisAlignedBB var52 : var31) {
               var3 = var52.calculateYOffset(this.getEntityBoundingBox(), var3);
            }

            this.setEntityBoundingBox(this.getEntityBoundingBox().offset(0.0, var3, 0.0));
            if (var58 * var58 + var28 * var28 >= var1 * var1 + var5 * var5) {
               var1 = var58;
               var3 = var26;
               var5 = var28;
               this.setEntityBoundingBox(var30);
            } else {
               C359.INSTANCE.getEventProtocol().handleEvent(new C347());
            }
         }

         this.worldObj.theProfiler.endSection();
         this.worldObj.theProfiler.startSection("rest");
         this.resetPositionToBB();
         this.isCollidedHorizontally = var13 != var1 || var17 != var5;
         this.isCollidedVertically = var15 != var3;
         this.onGround = this.isCollidedVertically && var15 < 0.0;
         this.isCollided = this.isCollidedHorizontally || this.isCollidedVertically;
         int var59 = MathHelper.floor_double(this.posX);
         int var61 = MathHelper.floor_double(this.posY - 0.2F);
         int var62 = MathHelper.floor_double(this.posZ);
         BlockPos var27 = new BlockPos(var59, var61, var62);
         Block var63 = this.worldObj.getBlockState(var27).getBlock();
         if (var63.getMaterial() == Material.air) {
            Block var29 = this.worldObj.getBlockState(var27.down()).getBlock();
            if (var29 instanceof BlockFence || var29 instanceof BlockWall || var29 instanceof BlockFenceGate) {
               var63 = var29;
               var27 = var27.down();
            }
         }

         this.updateFallState(var3, this.onGround, var63, var27);
         if (var13 != var1) {
            this.motionX = 0.0;
         }

         if (var17 != var5) {
            this.motionZ = 0.0;
         }

         if (var15 != var3) {
            var63.onLanded(this.worldObj, this);
         }

         if (this.canTriggerWalking() && !var20 && this.ridingEntity == null) {
            double var64 = this.posX - var7;
            double var67 = this.posY - var9;
            double var72 = this.posZ - var11;
            if (var63 != Blocks.ladder) {
               var67 = 0.0;
            }

            if (this.onGround) {
               var63.onEntityCollidedWithBlock(this.worldObj, var27, this);
            }

            if (this.onGround) {
               this.offGroundTicks = 0;
               this.onGroundTicks++;
            } else {
               this.onGroundTicks = 0;
               this.offGroundTicks++;
            }

            this.distanceWalkedModified = (float)(this.distanceWalkedModified + MathHelper.sqrt_double(var64 * var64 + var72 * var72) * 0.6);
            this.distanceWalkedOnStepModified = (float)(
               this.distanceWalkedOnStepModified + MathHelper.sqrt_double(var64 * var64 + var67 * var67 + var72 * var72) * 0.6
            );
            if (this.distanceWalkedOnStepModified > this.nextStepDistance && var63.getMaterial() != Material.air) {
               this.nextStepDistance = (int)this.distanceWalkedOnStepModified + 1;
               if (this.isInWater()) {
                  float var35 = MathHelper.sqrt_double(this.motionX * this.motionX * 0.2F + this.motionY * this.motionY + this.motionZ * this.motionZ * 0.2F)
                     * 0.35F;
                  if (var35 > 1.0F) {
                     var35 = 1.0F;
                  }

                  this.playSound(this.getSwimSound(), var35, 1.0F + (this.rand.nextFloat() - this.rand.nextFloat()) * 0.4F);
               }

               this.playStepSound(var27, var63);
            }
         }

         try {
            this.doBlockCollisions();
         } catch (Throwable var53) {
            CrashReport var66 = CrashReport.makeCrashReport(var53, "Checking entity block collision");
            CrashReportCategory var68 = var66.makeCategory("Entity being checked for collision");
            this.addEntityCrashInfo(var68);
            throw new ReportedException(var66);
         }

         boolean var65 = this.isWet();
         if (this.worldObj.isFlammableWithin(this.getEntityBoundingBox().contract(0.001, 0.001, 0.001))) {
            this.dealFireDamage(1);
            if (!var65) {
               this.fire++;
               if (this.fire == 0) {
                  this.setFire(8);
               }
            }
         } else if (this.fire <= 0) {
            this.fire = -this.fireResistance;
         }

         if (var65 && this.fire > 0) {
            this.playSound("random.fizz", 0.7F, 1.6F + (this.rand.nextFloat() - this.rand.nextFloat()) * 0.4F);
            this.fire = -this.fireResistance;
         }

         this.worldObj.theProfiler.endSection();
      }
   }

   private void resetPositionToBB() {
      this.posX = (this.getEntityBoundingBox().minX + this.getEntityBoundingBox().maxX) / 2.0;
      this.posY = this.getEntityBoundingBox().minY;
      this.posZ = (this.getEntityBoundingBox().minZ + this.getEntityBoundingBox().maxZ) / 2.0;
   }

   protected String getSwimSound() {
      return "game.neutral.swim";
   }

   protected void doBlockCollisions() {
      BlockPos var1 = new BlockPos(this.getEntityBoundingBox().minX + 0.001, this.getEntityBoundingBox().minY + 0.001, this.getEntityBoundingBox().minZ + 0.001);
      BlockPos var2 = new BlockPos(this.getEntityBoundingBox().maxX - 0.001, this.getEntityBoundingBox().maxY - 0.001, this.getEntityBoundingBox().maxZ - 0.001);
      if (this.worldObj.isAreaLoaded(var1, var2)) {
         for (int var3 = var1.getX(); var3 <= var2.getX(); var3++) {
            for (int var4 = var1.getY(); var4 <= var2.getY(); var4++) {
               for (int var5 = var1.getZ(); var5 <= var2.getZ(); var5++) {
                  BlockPos var6 = new BlockPos(var3, var4, var5);
                  IBlockState var7 = this.worldObj.getBlockState(var6);

                  try {
                     var7.getBlock().onEntityCollidedWithBlock(this.worldObj, var6, var7, this);
                  } catch (Throwable var11) {
                     CrashReport var9 = CrashReport.makeCrashReport(var11, "Colliding entity with block");
                     CrashReportCategory var10 = var9.makeCategory("Block being collided with");
                     CrashReportCategory.addBlockInfo(var10, var6, var7);
                     throw new ReportedException(var9);
                  }
               }
            }
         }
      }
   }

   protected void playStepSound(BlockPos var1, Block var2) {
      if (!C95.hiddenBlocks.contains(var1)) {
         Block.SoundType var3 = var2.stepSound;
         if (this.worldObj.getBlockState(var1.up()).getBlock() == Blocks.snow_layer) {
            var3 = Blocks.snow_layer.stepSound;
            this.playSound(var3.getStepSound(), var3.getVolume() * 0.15F, var3.getFrequency());
         } else if (!var2.getMaterial().isLiquid()) {
            this.playSound(var3.getStepSound(), var3.getVolume() * 0.15F, var3.getFrequency());
         }
      }
   }

   public void playSound(String var1, float var2, float var3) {
      if (!this.isSilent()) {
         this.worldObj.playSoundAtEntity(this, var1, var2, var3);
      }
   }

   public boolean isSilent() {
      return this.dataWatcher.getWatchableObjectByte(4) == 1;
   }

   public void setSilent(boolean var1) {
      this.dataWatcher.updateObject(4, (byte)(var1 ? 1 : 0));
   }

   protected boolean canTriggerWalking() {
      return true;
   }

   protected void updateFallState(double var1, boolean var3, Block var4, BlockPos var5) {
      if (var3) {
         if (this.fallDistance > 0.0F) {
            if (var4 != null) {
               var4.onFallenUpon(this.worldObj, var5, this, this.fallDistance);
            } else {
               this.fall(this.fallDistance, 1.0F);
            }

            this.fallDistance = 0.0F;
         }
      } else if (var1 < 0.0) {
         this.fallDistance = (float)(this.fallDistance - var1);
      }
   }

   public AxisAlignedBB getCollisionBoundingBox() {
      return null;
   }

   protected void dealFireDamage(int var1) {
      if (!this.isImmuneToFire) {
         this.attackEntityFrom(DamageSource.inFire, var1);
      }
   }

   public void setFallDistance(float var1) {
      this.fallDistance = var1;
   }

   public final boolean isImmuneToFire() {
      return this.isImmuneToFire;
   }

   public void fall(float var1, float var2) {
      if (this.riddenByEntity != null) {
         this.riddenByEntity.fall(var1, var2);
      }
   }

   public boolean isWet() {
      return this.inWater
         || this.worldObj.isRainingAt(new BlockPos(this.posX, this.posY, this.posZ))
         || this.worldObj.isRainingAt(new BlockPos(this.posX, this.posY + this.height, this.posZ));
   }

   public boolean isInWater() {
      return this.inWater;
   }

   public boolean handleWaterMovement() {
      if (this.worldObj.handleMaterialAcceleration(this.getEntityBoundingBox().expand(0.0, -0.4F, 0.0).contract(0.001, 0.001, 0.001), Material.water, this)) {
         if (!this.inWater && !this.firstUpdate) {
            this.resetHeight();
         }

         this.fallDistance = 0.0F;
         this.inWater = true;
         this.fire = 0;
      } else {
         this.inWater = false;
      }

      return this.inWater;
   }

   protected void resetHeight() {
      float var1 = MathHelper.sqrt_double(this.motionX * this.motionX * 0.2F + this.motionY * this.motionY + this.motionZ * this.motionZ * 0.2F) * 0.2F;
      if (var1 > 1.0F) {
         var1 = 1.0F;
      }

      this.playSound(this.getSplashSound(), var1, 1.0F + (this.rand.nextFloat() - this.rand.nextFloat()) * 0.4F);
      float var2 = MathHelper.floor_double(this.getEntityBoundingBox().minY);

      for (int var3 = 0; var3 < 1.0F + this.width * 20.0F; var3++) {
         float var4 = (this.rand.nextFloat() * 2.0F - 1.0F) * this.width;
         float var5 = (this.rand.nextFloat() * 2.0F - 1.0F) * this.width;
         this.worldObj
            .spawnParticle(
               EnumParticleTypes.WATER_BUBBLE,
               this.posX + var4,
               var2 + 1.0F,
               this.posZ + var5,
               this.motionX,
               this.motionY - this.rand.nextFloat() * 0.2F,
               this.motionZ
            );
      }

      for (int var6 = 0; var6 < 1.0F + this.width * 20.0F; var6++) {
         float var7 = (this.rand.nextFloat() * 2.0F - 1.0F) * this.width;
         float var8 = (this.rand.nextFloat() * 2.0F - 1.0F) * this.width;
         this.worldObj.spawnParticle(EnumParticleTypes.WATER_SPLASH, this.posX + var7, var2 + 1.0F, this.posZ + var8, this.motionX, this.motionY, this.motionZ);
      }
   }

   public void spawnRunningParticles() {
      if (this.isSprinting() && !this.isInWater()) {
         this.createRunningParticles();
      }
   }

   protected void createRunningParticles() {
      int var1 = MathHelper.floor_double(this.posX);
      int var2 = MathHelper.floor_double(this.posY - 0.2F);
      int var3 = MathHelper.floor_double(this.posZ);
      BlockPos var4 = new BlockPos(var1, var2, var3);
      IBlockState var5 = this.worldObj.getBlockState(var4);
      Block var6 = var5.getBlock();
      if (var6.getRenderType() != -1) {
         this.worldObj
            .spawnParticle(
               EnumParticleTypes.BLOCK_CRACK,
               this.posX + (this.rand.nextFloat() - 0.5) * this.width,
               this.getEntityBoundingBox().minY + 0.1,
               this.posZ + (this.rand.nextFloat() - 0.5) * this.width,
               -this.motionX * 4.0,
               1.5,
               -this.motionZ * 4.0,
               Block.getStateId(var5)
            );
      }
   }

   protected String getSplashSound() {
      return "game.neutral.swim.splash";
   }

   public boolean isInsideOfMaterial(Material var1) {
      double var2 = this.posY + this.getEyeHeight();
      BlockPos var4 = new BlockPos(this.posX, var2, this.posZ);
      IBlockState var5 = this.worldObj.getBlockState(var4);
      Block var6 = var5.getBlock();
      if (var6.getMaterial() == var1) {
         float var7 = BlockLiquid.getLiquidHeightPercent(var5.getBlock().getMetaFromState(var5)) - 0.11111111F;
         float var8 = var4.getY() + 1 - var7;
         boolean var9 = var2 < var8;
         return !var9 && this instanceof EntityPlayer ? false : var9;
      } else {
         return false;
      }
   }

   public boolean isInLava() {
      return this.worldObj.isMaterialInBB(this.getEntityBoundingBox().expand(-0.1F, -0.4F, -0.1F), Material.lava);
   }

   public void moveFlying(float var1, float var2, float var3) {
      C303 var4 = new C303(var1, var2, var3, this.rotationYaw, this.rotationPitch);
      if (this instanceof EntityPlayerSP) {
         C359.INSTANCE.getEventProtocol().handleEvent(var4);
      }

      if (!var4.isCancelled()) {
         var1 = var4.getStrafe();
         var2 = var4.getForward();
         var3 = var4.getFriction();
         float var5 = var1 * var1 + var2 * var2;
         if (var5 >= 1.0E-4F) {
            var5 = MathHelper.sqrt_float(var5);
            if (var5 < 1.0F) {
               var5 = 1.0F;
            }

            var5 = var3 / var5;
            var1 *= var5;
            var2 *= var5;
            float var6 = MathHelper.sin(var4.getYaw() * (float) Math.PI / 180.0F);
            float var7 = MathHelper.cos(var4.getYaw() * (float) Math.PI / 180.0F);
            this.motionX += var1 * var7 - var2 * var6;
            this.motionZ += var2 * var7 + var1 * var6;
         }
      }
   }

   public int getBrightnessForRender(float var1) {
      BlockPos var2 = new BlockPos(this.posX, this.posY + this.getEyeHeight(), this.posZ);
      return this.worldObj.isBlockLoaded(var2) ? this.worldObj.getCombinedLight(var2, 0) : 0;
   }

   public float getBrightness(float var1) {
      BlockPos var2 = new BlockPos(this.posX, this.posY + this.getEyeHeight(), this.posZ);
      return this.worldObj.isBlockLoaded(var2) ? this.worldObj.getLightBrightness(var2) : 0.0F;
   }

   public void setWorld(World var1) {
      this.worldObj = var1;
   }

   public void setPositionAndRotation(double var1, double var3, double var5, float var7, float var8) {
      this.prevPosX = this.posX = var1;
      this.prevPosY = this.posY = var3;
      this.prevPosZ = this.posZ = var5;
      this.prevRotationYaw = this.rotationYaw = var7;
      this.prevRotationPitch = this.rotationPitch = var8;
      double var9 = this.prevRotationYaw - var7;
      if (var9 < -180.0) {
         this.prevRotationYaw += 360.0F;
      }

      if (var9 >= 180.0) {
         this.prevRotationYaw -= 360.0F;
      }

      this.setPosition(this.posX, this.posY, this.posZ);
      this.setRotation(var7, var8);
   }

   public void moveToBlockPosAndAngles(BlockPos var1, float var2, float var3) {
      this.setLocationAndAngles(var1.getX() + 0.5, var1.getY(), var1.getZ() + 0.5, var2, var3);
   }

   public void setLocationAndAngles(double var1, double var3, double var5, float var7, float var8) {
      this.lastTickPosX = this.prevPosX = this.posX = var1;
      this.lastTickPosY = this.prevPosY = this.posY = var3;
      this.lastTickPosZ = this.prevPosZ = this.posZ = var5;
      this.rotationYaw = var7;
      this.rotationPitch = var8;
      this.setPosition(this.posX, this.posY, this.posZ);
   }

   public float getDistanceToEntity(Entity var1) {
      float var2 = (float)(this.posX - var1.posX);
      float var3 = (float)(this.posY - var1.posY);
      float var4 = (float)(this.posZ - var1.posZ);
      return MathHelper.sqrt_float(var2 * var2 + var3 * var3 + var4 * var4);
   }

   public double getDistanceSq(double var1, double var3, double var5) {
      double var7 = this.posX - var1;
      double var9 = this.posY - var3;
      double var11 = this.posZ - var5;
      return var7 * var7 + var9 * var9 + var11 * var11;
   }

   public double getDistanceSq(BlockPos var1) {
      return var1.distanceSq(this.posX, this.posY, this.posZ);
   }

   public double getDistanceSqToCenter(BlockPos var1) {
      return var1.distanceSqToCenter(this.posX, this.posY, this.posZ);
   }

   public double getDistance(double var1, double var3, double var5) {
      double var7 = this.posX - var1;
      double var9 = this.posY - var3;
      double var11 = this.posZ - var5;
      return MathHelper.sqrt_double(var7 * var7 + var9 * var9 + var11 * var11);
   }

   public double getDistanceSqToEntity(Entity var1) {
      double var2 = this.posX - var1.posX;
      double var4 = this.posY - var1.posY;
      double var6 = this.posZ - var1.posZ;
      return var2 * var2 + var4 * var4 + var6 * var6;
   }

   public void onCollideWithPlayer(EntityPlayer var1) {
   }

   public void applyEntityCollision(Entity var1) {
      if (var1.riddenByEntity != this && var1.ridingEntity != this && !var1.noClip && !this.noClip) {
         double var2 = var1.posX - this.posX;
         double var4 = var1.posZ - this.posZ;
         double var6 = MathHelper.abs_max(var2, var4);
         if (var6 >= 0.01F) {
            var6 = MathHelper.sqrt_double(var6);
            var2 /= var6;
            var4 /= var6;
            double var8 = 1.0 / var6;
            if (var8 > 1.0) {
               var8 = 1.0;
            }

            var2 *= var8;
            var4 *= var8;
            var2 *= 0.05F;
            var4 *= 0.05F;
            var2 *= 1.0F - this.entityCollisionReduction;
            var4 *= 1.0F - this.entityCollisionReduction;
            if (this.riddenByEntity == null) {
               this.addVelocity(-var2, 0.0, -var4);
            }

            if (var1.riddenByEntity == null) {
               var1.addVelocity(var2, 0.0, var4);
            }
         }
      }
   }

   public void addVelocity(double var1, double var3, double var5) {
      this.motionX += var1;
      this.motionY += var3;
      this.motionZ += var5;
      this.isAirBorne = true;
   }

   protected void setBeenAttacked() {
      this.velocityChanged = true;
   }

   public boolean attackEntityFrom(DamageSource var1, float var2) {
      if (this.isEntityInvulnerable(var1)) {
         return false;
      } else {
         this.setBeenAttacked();
         return false;
      }
   }

   public Vec3 getLook(float var1) {
      if (var1 == 1.0F) {
         return this.getVectorForRotation(this.rotationPitch, this.rotationYaw);
      } else {
         float var2 = this.prevRotationPitch + (this.rotationPitch - this.prevRotationPitch) * var1;
         float var3 = this.prevRotationYaw + (this.rotationYaw - this.prevRotationYaw) * var1;
         return this.getVectorForRotation(var2, var3);
      }
   }

   public final Vec3 getVectorForRotation(float var1, float var2) {
      float var3 = MathHelper.cos(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var4 = MathHelper.sin(-var2 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var5 = -MathHelper.cos(-var1 * (float) (Math.PI / 180.0));
      float var6 = MathHelper.sin(-var1 * (float) (Math.PI / 180.0));
      return new Vec3(var4 * var5, var6, var3 * var5);
   }

   public Vec3 getPositionEyes(float var1) {
      if (var1 == 1.0F) {
         return new Vec3(this.posX, this.posY + this.getEyeHeight(), this.posZ);
      } else {
         double var2 = this.prevPosX + (this.posX - this.prevPosX) * var1;
         double var4 = this.prevPosY + (this.posY - this.prevPosY) * var1 + this.getEyeHeight();
         double var6 = this.prevPosZ + (this.posZ - this.prevPosZ) * var1;
         return new Vec3(var2, var4, var6);
      }
   }

   public MovingObjectPosition rayTrace(double var1, float var3) {
      Vec3 var4 = this.getPositionEyes(var3);
      Vec3 var5 = this.getLook(var3);
      Vec3 var6 = var4.addVector(var5.xCoord * var1, var5.yCoord * var1, var5.zCoord * var1);
      return this.worldObj.rayTraceBlocks(var4, var6, false, false, true);
   }

   public MovingObjectPosition rayTraceScaffoldRotations(double var1, float var3, float var4, float var5) {
      Vec3 var6 = this.getPositionEyes(var3);
      Vec3 var7 = this.getVectorForRotation(var5, var4);
      Vec3 var8 = var6.addVector(var7.xCoord * var1, var7.yCoord * var1, var7.zCoord * var1);
      return this.worldObj.rayTraceBlocks(var6, var8, false, false, true);
   }

   public boolean canBeCollidedWith() {
      return false;
   }

   public boolean canBePushed() {
      return false;
   }

   public void addToPlayerScore(Entity var1, int var2) {
   }

   public boolean isInRangeToRender3d(double var1, double var3, double var5) {
      double var7 = this.posX - var1;
      double var9 = this.posY - var3;
      double var11 = this.posZ - var5;
      double var13 = var7 * var7 + var9 * var9 + var11 * var11;
      return this.isInRangeToRenderDist(var13);
   }

   public boolean isInRangeToRenderDist(double var1) {
      double var3 = this.getEntityBoundingBox().getAverageEdgeLength();
      if (Double.isNaN(var3)) {
         var3 = 1.0;
      }

      var3 = var3 * 64.0 * this.renderDistanceWeight;
      return var1 < var3 * var3;
   }

   public boolean writeMountToNBT(NBTTagCompound var1) {
      String var2 = this.getEntityString();
      if (!this.isDead && var2 != null) {
         var1.setString("id", var2);
         this.writeToNBT(var1);
         return true;
      } else {
         return false;
      }
   }

   public boolean writeToNBTOptional(NBTTagCompound var1) {
      String var2 = this.getEntityString();
      if (!this.isDead && var2 != null && this.riddenByEntity == null) {
         var1.setString("id", var2);
         this.writeToNBT(var1);
         return true;
      } else {
         return false;
      }
   }

   public void writeToNBT(NBTTagCompound var1) {
      try {
         var1.setTag("Pos", this.newDoubleNBTList(this.posX, this.posY, this.posZ));
         var1.setTag("Motion", this.newDoubleNBTList(this.motionX, this.motionY, this.motionZ));
         var1.setTag("Rotation", this.newFloatNBTList(this.rotationYaw, this.rotationPitch));
         var1.setFloat("FallDistance", this.fallDistance);
         var1.setShort("Fire", (short)this.fire);
         var1.setShort("Air", (short)this.getAir());
         var1.setBoolean("OnGround", this.onGround);
         var1.setInteger("Dimension", this.dimension);
         var1.setBoolean("Invulnerable", this.invulnerable);
         var1.setInteger("PortalCooldown", this.timeUntilPortal);
         var1.setLong("UUIDMost", this.getUniqueID().getMostSignificantBits());
         var1.setLong("UUIDLeast", this.getUniqueID().getLeastSignificantBits());
         if (this.getCustomNameTag() != null && this.getCustomNameTag().length() > 0) {
            var1.setString("CustomName", this.getCustomNameTag());
            var1.setBoolean("CustomNameVisible", this.getAlwaysRenderNameTag());
         }

         this.cmdResultStats.writeStatsToNBT(var1);
         if (this.isSilent()) {
            var1.setBoolean("Silent", this.isSilent());
         }

         this.writeEntityToNBT(var1);
         if (this.ridingEntity != null) {
            NBTTagCompound var2 = new NBTTagCompound();
            if (this.ridingEntity.writeMountToNBT(var2)) {
               var1.setTag("Riding", var2);
            }
         }
      } catch (Throwable var5) {
         CrashReport var3 = CrashReport.makeCrashReport(var5, "Saving entity NBT");
         CrashReportCategory var4 = var3.makeCategory("Entity being saved");
         this.addEntityCrashInfo(var4);
         throw new ReportedException(var3);
      }
   }

   public void readFromNBT(NBTTagCompound var1) {
      try {
         NBTTagList var2 = var1.getTagList("Pos", 6);
         NBTTagList var6 = var1.getTagList("Motion", 6);
         NBTTagList var7 = var1.getTagList("Rotation", 5);
         this.motionX = var6.getDoubleAt(0);
         this.motionY = var6.getDoubleAt(1);
         this.motionZ = var6.getDoubleAt(2);
         if (Math.abs(this.motionX) > 10.0) {
            this.motionX = 0.0;
         }

         if (Math.abs(this.motionY) > 10.0) {
            this.motionY = 0.0;
         }

         if (Math.abs(this.motionZ) > 10.0) {
            this.motionZ = 0.0;
         }

         this.prevPosX = this.lastTickPosX = this.posX = var2.getDoubleAt(0);
         this.prevPosY = this.lastTickPosY = this.posY = var2.getDoubleAt(1);
         this.prevPosZ = this.lastTickPosZ = this.posZ = var2.getDoubleAt(2);
         this.prevRotationYaw = this.rotationYaw = var7.getFloatAt(0);
         this.prevRotationPitch = this.rotationPitch = var7.getFloatAt(1);
         this.setRotationYawHead(this.rotationYaw);
         this.setRenderYawOffset(this.rotationYaw);
         this.fallDistance = var1.getFloat("FallDistance");
         this.fire = var1.getShort("Fire");
         this.setAir(var1.getShort("Air"));
         this.onGround = var1.getBoolean("OnGround");
         this.dimension = var1.getInteger("Dimension");
         this.invulnerable = var1.getBoolean("Invulnerable");
         this.timeUntilPortal = var1.getInteger("PortalCooldown");
         if (var1.hasKey("UUIDMost", 4) && var1.hasKey("UUIDLeast", 4)) {
            this.entityUniqueID = new UUID(var1.getLong("UUIDMost"), var1.getLong("UUIDLeast"));
         } else if (var1.hasKey("UUID", 8)) {
            this.entityUniqueID = UUID.fromString(var1.getString("UUID"));
         }

         this.setPosition(this.posX, this.posY, this.posZ);
         this.setRotation(this.rotationYaw, this.rotationPitch);
         if (var1.hasKey("CustomName", 8) && var1.getString("CustomName").length() > 0) {
            this.setCustomNameTag(var1.getString("CustomName"));
         }

         this.setAlwaysRenderNameTag(var1.getBoolean("CustomNameVisible"));
         this.cmdResultStats.readStatsFromNBT(var1);
         this.setSilent(var1.getBoolean("Silent"));
         this.readEntityFromNBT(var1);
         if (this.shouldSetPosAfterLoading()) {
            this.setPosition(this.posX, this.posY, this.posZ);
         }
      } catch (Throwable var5) {
         CrashReport var3 = CrashReport.makeCrashReport(var5, "Loading entity NBT");
         CrashReportCategory var4 = var3.makeCategory("Entity being loaded");
         this.addEntityCrashInfo(var4);
         throw new ReportedException(var3);
      }
   }

   protected boolean shouldSetPosAfterLoading() {
      return true;
   }

   protected final String getEntityString() {
      return EntityList.getEntityString(this);
   }

   protected abstract void readEntityFromNBT(NBTTagCompound var1);

   protected abstract void writeEntityToNBT(NBTTagCompound var1);

   public void onChunkLoad() {
   }

   protected NBTTagList newDoubleNBTList(double... var1) {
      NBTTagList var2 = new NBTTagList();

      for (double var6 : var1) {
         var2.appendTag(new NBTTagDouble(var6));
      }

      return var2;
   }

   protected NBTTagList newFloatNBTList(float... var1) {
      NBTTagList var2 = new NBTTagList();

      for (float var6 : var1) {
         var2.appendTag(new NBTTagFloat(var6));
      }

      return var2;
   }

   public EntityItem dropItem(Item var1, int var2) {
      return this.dropItemWithOffset(var1, var2, 0.0F);
   }

   public EntityItem dropItemWithOffset(Item var1, int var2, float var3) {
      return this.entityDropItem(new ItemStack(var1, var2, 0), var3);
   }

   public EntityItem entityDropItem(ItemStack var1, float var2) {
      if (var1.stackSize != 0 && var1.getItem() != null) {
         EntityItem var3 = new EntityItem(this.worldObj, this.posX, this.posY + var2, this.posZ, var1);
         var3.setDefaultPickupDelay();
         this.worldObj.spawnEntityInWorld(var3);
         return var3;
      } else {
         return null;
      }
   }

   public boolean isEntityAlive() {
      return !this.isDead;
   }

   public boolean isEntityInsideOpaqueBlock() {
      if (this.noClip) {
         return false;
      } else {
         BlockPos.MutableBlockPos var1 = new BlockPos.MutableBlockPos(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

         for (int var2 = 0; var2 < 8; var2++) {
            int var3 = MathHelper.floor_double(this.posY + ((var2 >> 0) % 2 - 0.5F) * 0.1F + this.getEyeHeight());
            int var4 = MathHelper.floor_double(this.posX + ((var2 >> 1) % 2 - 0.5F) * this.width * 0.8F);
            int var5 = MathHelper.floor_double(this.posZ + ((var2 >> 2) % 2 - 0.5F) * this.width * 0.8F);
            if (var1.getX() != var4 || var1.getY() != var3 || var1.getZ() != var5) {
               var1.set(var4, var3, var5);
               if (this.worldObj.getBlockState(var1).getBlock().isVisuallyOpaque()) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   public boolean interactFirst(EntityPlayer var1) {
      return false;
   }

   public AxisAlignedBB getCollisionBox(Entity var1) {
      return null;
   }

   public void updateRidden() {
      if (this.ridingEntity.isDead) {
         this.ridingEntity = null;
      } else {
         this.motionX = 0.0;
         this.motionY = 0.0;
         this.motionZ = 0.0;
         this.onUpdate();
         if (this.ridingEntity != null) {
            this.ridingEntity.updateRiderPosition();
            this.entityRiderYawDelta = this.entityRiderYawDelta + (this.ridingEntity.rotationYaw - this.ridingEntity.prevRotationYaw);
            this.entityRiderPitchDelta = this.entityRiderPitchDelta + (this.ridingEntity.rotationPitch - this.ridingEntity.prevRotationPitch);

            while (this.entityRiderYawDelta >= 180.0) {
               this.entityRiderYawDelta -= 360.0;
            }

            while (this.entityRiderYawDelta < -180.0) {
               this.entityRiderYawDelta += 360.0;
            }

            while (this.entityRiderPitchDelta >= 180.0) {
               this.entityRiderPitchDelta -= 360.0;
            }

            while (this.entityRiderPitchDelta < -180.0) {
               this.entityRiderPitchDelta += 360.0;
            }

            double var1 = this.entityRiderYawDelta * 0.5;
            double var3 = this.entityRiderPitchDelta * 0.5;
            if (var1 > 10.0) {
               var1 = 10.0;
            }

            if (var1 < -10.0) {
               var1 = -10.0;
            }

            if (var3 > 10.0) {
               var3 = 10.0;
            }

            if (var3 < -10.0) {
               var3 = -10.0;
            }

            this.entityRiderYawDelta -= var1;
            this.entityRiderPitchDelta -= var3;
         }
      }
   }

   public void updateRiderPosition() {
      if (this.riddenByEntity != null) {
         this.riddenByEntity.setPosition(this.posX, this.posY + this.getMountedYOffset() + this.riddenByEntity.getYOffset(), this.posZ);
      }
   }

   public double getYOffset() {
      return 0.0;
   }

   public double getMountedYOffset() {
      return this.height * 0.75;
   }

   public void mountEntity(Entity var1) {
      this.entityRiderPitchDelta = 0.0;
      this.entityRiderYawDelta = 0.0;
      if (var1 == null) {
         if (this.ridingEntity != null) {
            this.setLocationAndAngles(
               this.ridingEntity.posX,
               this.ridingEntity.getEntityBoundingBox().minY + this.ridingEntity.height,
               this.ridingEntity.posZ,
               this.rotationYaw,
               this.rotationPitch
            );
            this.ridingEntity.riddenByEntity = null;
         }

         this.ridingEntity = null;
      } else {
         if (this.ridingEntity != null) {
            this.ridingEntity.riddenByEntity = null;
         }

         if (var1 != null) {
            for (Entity var2 = var1.ridingEntity; var2 != null; var2 = var2.ridingEntity) {
               if (var2 == this) {
                  return;
               }
            }
         }

         this.ridingEntity = var1;
         var1.riddenByEntity = this;
      }
   }

   public void setPositionAndRotation2(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      this.setPosition(var1, var3, var5);
      this.setRotation(var7, var8);
      List var11 = this.worldObj.getCollidingBoundingBoxes(this, this.getEntityBoundingBox().contract(0.03125, 0.0, 0.03125));
      if (!var11.isEmpty()) {
         double var12 = 0.0;

         for (AxisAlignedBB var15 : var11) {
            if (var15.maxY > var12) {
               var12 = var15.maxY;
            }
         }

         var3 += var12 - this.getEntityBoundingBox().minY;
         this.setPosition(var1, var3, var5);
      }
   }

   public float getCollisionBorderSize() {
      return 0.1F;
   }

   public Vec3 getLookVec() {
      return null;
   }

   public void setPortal(BlockPos var1) {
      if (this.timeUntilPortal > 0) {
         this.timeUntilPortal = this.getPortalCooldown();
      } else {
         if (!this.worldObj.isRemote && !var1.equals(this.lastPortalPos)) {
            this.lastPortalPos = var1;
            BlockPattern.PatternHelper var2 = Blocks.portal.func_181089_f(this.worldObj, var1);
            double var3 = var2.getFinger().getAxis() == EnumFacing.Axis.X ? var2.getPos().getZ() : var2.getPos().getX();
            double var5 = var2.getFinger().getAxis() == EnumFacing.Axis.X ? this.posZ : this.posX;
            var5 = Math.abs(
               MathHelper.func_181160_c(
                  var5 - (var2.getFinger().rotateY().getAxisDirection() == EnumFacing.AxisDirection.NEGATIVE ? 1 : 0), var3, var3 - var2.func_181118_d()
               )
            );
            double var7 = MathHelper.func_181160_c(this.posY - 1.0, var2.getPos().getY(), var2.getPos().getY() - var2.func_181119_e());
            this.lastPortalVec = new Vec3(var5, var7, 0.0);
            this.teleportDirection = var2.getFinger();
         }

         this.inPortal = true;
      }
   }

   public int getPortalCooldown() {
      return 300;
   }

   public void setVelocity(double var1, double var3, double var5) {
      this.motionX = var1;
      this.motionY = var3;
      this.motionZ = var5;
   }

   public void handleStatusUpdate(byte var1) {
   }

   public void performHurtAnimation() {
   }

   public ItemStack[] getInventory() {
      return null;
   }

   public void setCurrentItemOrArmor(int var1, ItemStack var2) {
   }

   public boolean isBurning() {
      boolean var1 = this.worldObj != null && this.worldObj.isRemote;
      return !this.isImmuneToFire && (this.fire > 0 || var1 && this.getFlag(0));
   }

   public boolean isRiding() {
      return this.ridingEntity != null;
   }

   public boolean isSneaking() {
      return this.getFlag(1);
   }

   public void setSneaking(boolean var1) {
      this.setFlag(1, var1);
   }

   public boolean isSprinting() {
      return this.getFlag(3);
   }

   public void setSprinting(boolean var1) {
      this.setFlag(3, var1);
   }

   public boolean isInvisible() {
      return this.getFlag(5);
   }

   public boolean isInvisibleToPlayer(EntityPlayer var1) {
      return var1.isSpectator() ? false : this.isInvisible();
   }

   public void setInvisible(boolean var1) {
      this.setFlag(5, var1);
   }

   public boolean isEating() {
      return this.getFlag(4);
   }

   public void setEating(boolean var1) {
      this.setFlag(4, var1);
   }

   protected boolean getFlag(int var1) {
      return (this.dataWatcher.getWatchableObjectByte(0) & 1 << var1) != 0;
   }

   protected void setFlag(int var1, boolean var2) {
      byte var3 = this.dataWatcher.getWatchableObjectByte(0);
      if (var2) {
         this.dataWatcher.updateObject(0, (byte)(var3 | 1 << var1));
      } else {
         this.dataWatcher.updateObject(0, (byte)(var3 & ~(1 << var1)));
      }
   }

   public int getAir() {
      return this.dataWatcher.getWatchableObjectShort(1);
   }

   public void setAir(int var1) {
      this.dataWatcher.updateObject(1, (short)var1);
   }

   public void onStruckByLightning(EntityLightningBolt var1) {
      this.attackEntityFrom(DamageSource.lightningBolt, 5.0F);
      this.fire++;
      if (this.fire == 0) {
         this.setFire(8);
      }
   }

   public void onKillEntity(EntityLivingBase var1) {
   }

   protected boolean pushOutOfBlocks(double var1, double var3, double var5) {
      BlockPos var7 = new BlockPos(var1, var3, var5);
      double var8 = var1 - var7.getX();
      double var10 = var3 - var7.getY();
      double var12 = var5 - var7.getZ();
      List var14 = this.worldObj.getCollisionBoxes(this.getEntityBoundingBox());
      if (var14.isEmpty() && !this.worldObj.isBlockFullCube(var7)) {
         return false;
      } else {
         byte var15 = 3;
         double var16 = 9999.0;
         if (!this.worldObj.isBlockFullCube(var7.west()) && var8 < 9999.0) {
            var16 = var8;
            var15 = 0;
         }

         if (!this.worldObj.isBlockFullCube(var7.east()) && 1.0 - var8 < var16) {
            var16 = 1.0 - var8;
            var15 = 1;
         }

         if (!this.worldObj.isBlockFullCube(var7.up()) && 1.0 - var10 < var16) {
            var16 = 1.0 - var10;
            var15 = 3;
         }

         if (!this.worldObj.isBlockFullCube(var7.north()) && var12 < var16) {
            var16 = var12;
            var15 = 4;
         }

         if (!this.worldObj.isBlockFullCube(var7.south()) && 1.0 - var12 < var16) {
            double var10000 = 1.0 - var12;
            var15 = 5;
         }

         float var18 = this.rand.nextFloat() * 0.2F + 0.1F;
         if (var15 == 0) {
            this.motionX = -var18;
         }

         if (var15 == 1) {
            this.motionX = var18;
         }

         if (var15 == 3) {
            this.motionY = var18;
         }

         if (var15 == 4) {
            this.motionZ = -var18;
         }

         if (var15 == 5) {
            this.motionZ = var18;
         }

         return true;
      }
   }

   public void setInWeb() {
      this.isInWeb = true;
      this.fallDistance = 0.0F;
   }

   @Override
   public String getName() {
      if (this.hasCustomName()) {
         return this.getCustomNameTag();
      } else {
         String var1 = EntityList.getEntityString(this);
         if (var1 == null) {
            var1 = "generic";
         }

         return StatCollector.translateToLocal("entity." + var1 + ".name");
      }
   }

   public Entity[] getParts() {
      return null;
   }

   public boolean isEntityEqual(Entity var1) {
      return this == var1;
   }

   public float getRotationYawHead() {
      return 0.0F;
   }

   public void setRotationYawHead(float var1) {
   }

   public void setRenderYawOffset(float var1) {
   }

   public boolean canAttackWithItem() {
      return true;
   }

   public boolean hitByEntity(Entity var1) {
      return false;
   }

   @Override
   public String toString() {
      return String.format(
         "%s['%s'/%d, l='%s', x=%.2f, y=%.2f, z=%.2f]",
         this.getClass().getSimpleName(),
         this.getName(),
         this.entityId,
         this.worldObj == null ? "~NULL~" : this.worldObj.getWorldInfo().getWorldName(),
         this.posX,
         this.posY,
         this.posZ
      );
   }

   public boolean isEntityInvulnerable(DamageSource var1) {
      return this.invulnerable && var1 != DamageSource.outOfWorld && !var1.isCreativePlayer();
   }

   public void copyLocationAndAnglesFrom(Entity var1) {
      this.setLocationAndAngles(var1.posX, var1.posY, var1.posZ, var1.rotationYaw, var1.rotationPitch);
   }

   public void copyDataFromOld(Entity var1) {
      NBTTagCompound var2 = new NBTTagCompound();
      var1.writeToNBT(var2);
      this.readFromNBT(var2);
      this.timeUntilPortal = var1.timeUntilPortal;
      this.lastPortalPos = var1.lastPortalPos;
      this.lastPortalVec = var1.lastPortalVec;
      this.teleportDirection = var1.teleportDirection;
   }

   public void travelToDimension(int var1) {
      if (!this.worldObj.isRemote && !this.isDead) {
         this.worldObj.theProfiler.startSection("changeDimension");
         MinecraftServer var2 = MinecraftServer.getServer();
         int var3 = this.dimension;
         WorldServer var4 = var2.worldServerForDimension(var3);
         WorldServer var5 = var2.worldServerForDimension(var1);
         this.dimension = var1;
         if (var3 == 1 && var1 == 1) {
            var5 = var2.worldServerForDimension(0);
            this.dimension = 0;
         }

         this.worldObj.removeEntity(this);
         this.isDead = false;
         this.worldObj.theProfiler.startSection("reposition");
         var2.getConfigurationManager().transferEntityToWorld(this, var3, var4, var5);
         this.worldObj.theProfiler.endStartSection("reloading");
         Entity var6 = EntityList.createEntityByName(EntityList.getEntityString(this), var5);
         if (var6 != null) {
            var6.copyDataFromOld(this);
            if (var3 == 1 && var1 == 1) {
               BlockPos var7 = this.worldObj.getTopSolidOrLiquidBlock(var5.getSpawnPoint());
               var6.moveToBlockPosAndAngles(var7, var6.rotationYaw, var6.rotationPitch);
            }

            var5.spawnEntityInWorld(var6);
         }

         this.isDead = true;
         this.worldObj.theProfiler.endSection();
         var4.resetUpdateEntityTick();
         var5.resetUpdateEntityTick();
         this.worldObj.theProfiler.endSection();
      }
   }

   public float getExplosionResistance(Explosion var1, World var2, BlockPos var3, IBlockState var4) {
      return var4.getBlock().getExplosionResistance(this);
   }

   public boolean verifyExplosion(Explosion var1, World var2, BlockPos var3, IBlockState var4, float var5) {
      return true;
   }

   public int getMaxFallHeight() {
      return 3;
   }

   public Vec3 func_181014_aG() {
      return this.lastPortalVec;
   }

   public EnumFacing getTeleportDirection() {
      return this.teleportDirection;
   }

   public boolean doesEntityNotTriggerPressurePlate() {
      return false;
   }

   public void addEntityCrashInfo(CrashReportCategory var1) {
      var1.addCrashSectionCallable("Entity Type", () -> EntityList.getEntityString(this) + " (" + this.getClass().getCanonicalName() + ")");
      var1.addCrashSection("Entity ID", this.entityId);
      var1.addCrashSectionCallable("Entity Name", this::getName);
      var1.addCrashSection("Entity's Exact location", String.format("%.2f, %.2f, %.2f", this.posX, this.posY, this.posZ));
      var1.addCrashSection(
         "Entity's Block location",
         CrashReportCategory.getCoordinateInfo(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.posY), MathHelper.floor_double(this.posZ))
      );
      var1.addCrashSection("Entity's Momentum", String.format("%.2f, %.2f, %.2f", this.motionX, this.motionY, this.motionZ));
      var1.addCrashSectionCallable("Entity's Rider", () -> this.riddenByEntity.toString());
      var1.addCrashSectionCallable("Entity's Vehicle", () -> this.ridingEntity.toString());
   }

   public boolean canRenderOnFire() {
      return this.isBurning();
   }

   public UUID getUniqueID() {
      return this.entityUniqueID;
   }

   public boolean isPushedByWater() {
      return true;
   }

   @Override
   public IChatComponent getDisplayName() {
      if (this.cachedDisplayName == null) {
         ChatComponentText var1 = new ChatComponentText(this.getName());
         var1.getChatStyle().setChatHoverEvent(this.getHoverEvent());
         var1.getChatStyle().setInsertion(this.getUniqueID().toString());
         this.cachedDisplayName = var1;
      }

      return this.cachedDisplayName;
   }

   public void setCustomNameTag(String var1) {
      this.dataWatcher.updateObject(2, var1);
      this.cachedDisplayName = null;
   }

   public String getCustomNameTag() {
      return this.dataWatcher.getWatchableObjectString(2);
   }

   public boolean hasCustomName() {
      return this.dataWatcher.getWatchableObjectString(2).length() > 0;
   }

   public void setAlwaysRenderNameTag(boolean var1) {
      this.dataWatcher.updateObject(3, (byte)(var1 ? 1 : 0));
   }

   public boolean getAlwaysRenderNameTag() {
      return this.dataWatcher.getWatchableObjectByte(3) == 1;
   }

   public void setPositionAndUpdate(double var1, double var3, double var5) {
      this.setLocationAndAngles(var1, var3, var5, this.rotationYaw, this.rotationPitch);
   }

   public boolean getAlwaysRenderNameTagForRender() {
      return this.getAlwaysRenderNameTag();
   }

   public void onDataWatcherUpdate(int var1) {
      if (var1 == 2) {
         this.cachedDisplayName = null;
      }
   }

   public EnumFacing getHorizontalFacing() {
      return EnumFacing.getHorizontal(MathHelper.floor_double(this.rotationYaw * 4.0F / 360.0F + 0.5) & 3);
   }

   protected HoverEvent getHoverEvent() {
      NBTTagCompound var1 = new NBTTagCompound();
      String var2 = EntityList.getEntityString(this);
      var1.setString("id", this.getUniqueID().toString());
      if (var2 != null) {
         var1.setString("type", var2);
      }

      var1.setString("name", this.getName());
      return new HoverEvent(HoverEvent.Action.SHOW_ENTITY, new ChatComponentText(var1.toString()));
   }

   public boolean isSpectatedByPlayer(EntityPlayerMP var1) {
      return true;
   }

   public AxisAlignedBB getEntityBoundingBox() {
      return this.boundingBox;
   }

   public void setEntityBoundingBox(AxisAlignedBB var1) {
      this.boundingBox = var1;
   }

   public float getEyeHeight() {
      return this.height * 0.85F;
   }

   public boolean isOutsideBorder() {
      return this.isOutsideBorder;
   }

   public void setOutsideBorder(boolean var1) {
      this.isOutsideBorder = var1;
   }

   public boolean replaceItemInInventory(int var1, ItemStack var2) {
      return false;
   }

   @Override
   public void addChatMessage(IChatComponent var1) {
   }

   @Override
   public boolean canCommandSenderUseCommand(int var1, String var2) {
      return true;
   }

   @Override
   public BlockPos getPosition() {
      return new BlockPos(this.posX, this.posY + 0.5, this.posZ);
   }

   @Override
   public Vec3 getPositionVector() {
      return new Vec3(this.posX, this.posY, this.posZ);
   }

   @Override
   public World getEntityWorld() {
      return this.worldObj;
   }

   @Override
   public Entity getCommandSenderEntity() {
      return this;
   }

   @Override
   public boolean sendCommandFeedback() {
      return false;
   }

   @Override
   public void setCommandStat(CommandResultStats.Type var1, int var2) {
      this.cmdResultStats.setCommandStatScore(this, var1, var2);
   }

   public CommandResultStats getCommandStats() {
      return this.cmdResultStats;
   }

   public void setCommandStats(Entity var1) {
      this.cmdResultStats.addAllStats(var1.getCommandStats());
   }

   public NBTTagCompound getNBTTagCompound() {
      return null;
   }

   public void clientUpdateEntityNBT(NBTTagCompound var1) {
   }

   public boolean interactAt(EntityPlayer var1, Vec3 var2) {
      return false;
   }

   public boolean isImmuneToExplosions() {
      return false;
   }

   protected void applyEnchantments(EntityLivingBase var1, Entity var2) {
      if (var2 instanceof EntityLivingBase) {
         EnchantmentHelper.applyThornEnchantments((EntityLivingBase)var2, var1);
      }

      EnchantmentHelper.applyArthropodEnchantments(var1, var2);
   }
}
