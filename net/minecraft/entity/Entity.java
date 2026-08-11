package net.minecraft.entity;

import dev.tenacity.event.impl.player.SafeWalkEvent;
import dev.tenacity.utils.client.addons.rise.PlayerRotation;
import dev.tenacity.event.impl.player.StepConfirmEvent;
import dev.tenacity.Client;
import dev.tenacity.module.impl.movement.Flight;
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

    public void setEntityId(int par0) {
        this.entityId = par0;
    }

    public void onKillCommand() {
        this.setDead();
    }

    public Entity(World par0) {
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
        this.worldObj = par0;
        this.setPosition(0.0, 0.0, 0.0);
        if (par0 != null) {
            this.dimension = par0.provider.getDimensionId();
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
    public boolean equals(Object par0) {
        return par0 instanceof Entity && ((Entity)par0).entityId == this.entityId;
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

    protected void setSize(float par0, float par1) {
        if (par0 != this.width || par1 != this.height) {
            float var3 = this.width;
            this.width = par0;
            this.height = par1;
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

    protected void setRotation(float par0, float par1) {
        this.rotationYaw = par0 % 360.0F;
        this.rotationPitch = par1 % 360.0F;
    }

    public void setPosition(double par0, double par1, double par2) {
        this.posX = par0;
        this.posY = par2;
        this.posZ = par2;
        float var7 = this.width / 2.0F;
        float var8 = this.height;
        this.setEntityBoundingBox(
            new AxisAlignedBB(par0 - var7, par2, par2 - var7, par0 + var7, par2 + var8, par2 + var7)
        );
    }

    public void setAngles(float par0, float par1) {
        float var3 = this.rotationPitch;
        float var4 = this.rotationYaw;
        this.rotationYaw = (float)(this.rotationYaw + par0 * 0.15);
        this.rotationPitch = (float)(this.rotationPitch - par1 * 0.15);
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

    public void setFire(int par0) {
        int var2 = par0 * 20;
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

    public boolean isOffsetPositionInLiquid(double par0, double par1, double par2) {
        AxisAlignedBB var7 = this.getEntityBoundingBox().offset(par0, par2, par2);
        return this.isLiquidPresentInAABB(var7);
    }

    private boolean isLiquidPresentInAABB(AxisAlignedBB par0) {
        return this.worldObj.getCollidingBoundingBoxes(this, par0).isEmpty() && !this.worldObj.isAnyLiquid(par0);
    }

    public void moveEntity(double par0, double par1, double par2) {
        if (this.noClip) {
            this.setEntityBoundingBox(this.getEntityBoundingBox().offset(par0, par2, par2));
            this.resetPositionToBB();
        } else {
            this.worldObj.theProfiler.startSection("move");
            double var7 = this.posX;
            double var9 = this.posY;
            double var11 = this.posZ;
            if (this.isInWeb) {
                this.isInWeb = false;
                par0 *= 0.25;
                par2 *= 0.05F;
                par2 *= 0.25;
                this.motionX = 0.0;
                this.motionY = 0.0;
                this.motionZ = 0.0;
            }

            double var13 = par0;
            double var15 = par2;
            double var17 = par2;
            SafeWalkEvent var19 = new SafeWalkEvent();
            Client.INSTANCE.getEventProtocol().handleEvent(var19);
            boolean var20 = this.onGround && (this.isSneaking() || var19.isSafe()) && this instanceof EntityPlayer;
            if (var20) {
                double var21 = 0.05;

                while (
                    par0 != 0.0
                        && this.worldObj
                            .getCollidingBoundingBoxes(this, this.getEntityBoundingBox().offset(par0, -1.0, 0.0))
                            .isEmpty()
                ) {
                    if (par0 < var21 && par0 >= -var21) {
                        par0 = 0.0;
                    } else if (par0 > 0.0) {
                        par0 -= var21;
                    } else {
                        par0 += var21;
                    }

                    var13 = par0;
                }

                for (;
                    par2 != 0.0
                        && this.worldObj
                            .getCollidingBoundingBoxes(this, this.getEntityBoundingBox().offset(0.0, -1.0, par2))
                            .isEmpty();
                    var17 = par2
                ) {
                    if (par2 < var21 && par2 >= -var21) {
                        par2 = 0.0;
                    } else if (par2 > 0.0) {
                        par2 -= var21;
                    } else {
                        par2 += var21;
                    }
                }

                for (;
                    par0 != 0.0
                        && par2 != 0.0
                        && this.worldObj
                            .getCollidingBoundingBoxes(this, this.getEntityBoundingBox().offset(par0, -1.0, par2))
                            .isEmpty();
                    var17 = par2
                ) {
                    if (par0 < var21 && par0 >= -var21) {
                        par0 = 0.0;
                    } else if (par0 > 0.0) {
                        par0 -= var21;
                    } else {
                        par0 += var21;
                    }

                    var13 = par0;
                    if (par2 < var21 && par2 >= -var21) {
                        par2 = 0.0;
                    } else if (par2 > 0.0) {
                        par2 -= var21;
                    } else {
                        par2 += var21;
                    }
                }
            }

            List var55 = this.worldObj
                .getCollidingBoundingBoxes(this, this.getEntityBoundingBox().addCoord(par0, par2, par2));
            AxisAlignedBB var22 = this.getEntityBoundingBox();

            for (AxisAlignedBB var24 : var55) {
                par2 = var24.calculateYOffset(this.getEntityBoundingBox(), par2);
            }

            this.setEntityBoundingBox(this.getEntityBoundingBox().offset(0.0, par2, 0.0));
            boolean var56 = this.onGround || var15 != par2 && var15 < 0.0;

            for (AxisAlignedBB var25 : var55) {
                par0 = var25.calculateXOffset(this.getEntityBoundingBox(), par0);
            }

            this.setEntityBoundingBox(this.getEntityBoundingBox().offset(par0, 0.0, 0.0));

            for (AxisAlignedBB var61 : var55) {
                par2 = var61.calculateZOffset(this.getEntityBoundingBox(), par2);
            }

            this.setEntityBoundingBox(this.getEntityBoundingBox().offset(0.0, 0.0, par2));
            if (this.stepHeight > 0.0F && var56 && (var13 != par0 || var17 != par2)) {
                double var59 = par0;
                double var26 = par2;
                double var28 = par2;
                AxisAlignedBB var30 = this.getEntityBoundingBox();
                this.setEntityBoundingBox(var22);
                par2 = this.stepHeight;
                List var31 = this.worldObj
                    .getCollidingBoundingBoxes(this, this.getEntityBoundingBox().addCoord(var13, par2, var17));
                AxisAlignedBB var32 = this.getEntityBoundingBox();
                AxisAlignedBB var33 = var32.addCoord(var13, 0.0, var17);
                double var34 = par2;

                for (AxisAlignedBB var37 : var31) {
                    var34 = var37.calculateYOffset(var33, var34);
                }

                var32 = var32.offset(0.0, var34, 0.0);
                double var74 = var13;

                for (AxisAlignedBB var39 : var31) {
                    var74 = var39.calculateXOffset(var32, var74);
                }

                var32 = var32.offset(var74, 0.0, 0.0);
                double var75 = var17;

                for (AxisAlignedBB var41 : var31) {
                    var75 = var41.calculateZOffset(var32, var75);
                }

                var32 = var32.offset(0.0, 0.0, var75);
                AxisAlignedBB var76 = this.getEntityBoundingBox();
                double var80 = par2;

                for (AxisAlignedBB var44 : var31) {
                    var80 = var44.calculateYOffset(var76, var80);
                }

                var76 = var76.offset(0.0, var80, 0.0);
                double var81 = var13;

                for (AxisAlignedBB var46 : var31) {
                    var81 = var46.calculateXOffset(var76, var81);
                }

                var76 = var76.offset(var81, 0.0, 0.0);
                double var82 = var17;

                for (AxisAlignedBB var48 : var31) {
                    var82 = var48.calculateZOffset(var76, var82);
                }

                var76 = var76.offset(0.0, 0.0, var82);
                double var83 = var74 * var74 + var75 * var75;
                double var49 = var81 * var81 + var82 * var82;
                if (var83 > var49) {
                    par0 = var74;
                    par2 = var75;
                    par2 = -var34;
                    this.setEntityBoundingBox(var32);
                } else {
                    par0 = var81;
                    par2 = var82;
                    par2 = -var80;
                    this.setEntityBoundingBox(var76);
                }

                for (AxisAlignedBB var52 : var31) {
                    par2 = var52.calculateYOffset(this.getEntityBoundingBox(), par2);
                }

                this.setEntityBoundingBox(this.getEntityBoundingBox().offset(0.0, par2, 0.0));
                if (var59 * var59 + var28 * var28 >= par0 * par0 + par2 * par2) {
                    par0 = var59;
                    par2 = var26;
                    par2 = var28;
                    this.setEntityBoundingBox(var30);
                } else {
                    Client.INSTANCE.getEventProtocol().handleEvent(new StepConfirmEvent());
                }
            }

            this.worldObj.theProfiler.endSection();
            this.worldObj.theProfiler.startSection("rest");
            this.resetPositionToBB();
            this.isCollidedHorizontally = var13 != par0 || var17 != par2;
            this.isCollidedVertically = var15 != par2;
            this.onGround = this.isCollidedVertically && var15 < 0.0;
            this.isCollided = this.isCollidedHorizontally || this.isCollidedVertically;
            int var60 = MathHelper.floor_double(this.posX);
            int var62 = MathHelper.floor_double(this.posY - 0.2F);
            int var63 = MathHelper.floor_double(this.posZ);
            BlockPos var27 = new BlockPos(var60, var62, var63);
            Block var64 = this.worldObj.getBlockState(var27).getBlock();
            if (var64.getMaterial() == Material.air) {
                Block var29 = this.worldObj.getBlockState(var27.down()).getBlock();
                if (var29 instanceof BlockFence || var29 instanceof BlockWall || var29 instanceof BlockFenceGate) {
                    var64 = var29;
                    var27 = var27.down();
                }
            }

            this.updateFallState(par2, this.onGround, var64, var27);
            if (var13 != par0) {
                this.motionX = 0.0;
            }

            if (var17 != par2) {
                this.motionZ = 0.0;
            }

            if (var15 != par2) {
                var64.onLanded(this.worldObj, this);
            }

            if (this.canTriggerWalking() && !var20 && this.ridingEntity == null) {
                double var65 = this.posX - var7;
                double var68 = this.posY - var9;
                double var73 = this.posZ - var11;
                if (var64 != Blocks.ladder) {
                    var68 = 0.0;
                }

                if (this.onGround) {
                    var64.onEntityCollidedWithBlock(this.worldObj, var27, this);
                }

                if (this.onGround) {
                    this.offGroundTicks = 0;
                    this.onGroundTicks++;
                } else {
                    this.onGroundTicks = 0;
                    this.offGroundTicks++;
                }

                this.distanceWalkedModified = (float)(
                    this.distanceWalkedModified + MathHelper.sqrt_double(var65 * var65 + var73 * var73) * 0.6
                );
                this.distanceWalkedOnStepModified = (float)(
                    this.distanceWalkedOnStepModified
                        + MathHelper.sqrt_double(var65 * var65 + var68 * var68 + var73 * var73) * 0.6
                );
                if (this.distanceWalkedOnStepModified > this.nextStepDistance && var64.getMaterial() != Material.air) {
                    this.nextStepDistance = (int)this.distanceWalkedOnStepModified + 1;
                    if (this.isInWater()) {
                        float var35 = MathHelper.sqrt_double(
                                this.motionX * this.motionX * 0.2F
                                    + this.motionY * this.motionY
                                    + this.motionZ * this.motionZ * 0.2F
                            )
                            * 0.35F;
                        if (var35 > 1.0F) {
                            var35 = 1.0F;
                        }

                        this.playSound(
                            this.getSwimSound(), var35, 1.0F + (this.rand.nextFloat() - this.rand.nextFloat()) * 0.4F
                        );
                    }

                    this.playStepSound(var27, var64);
                }
            }

            try {
                this.doBlockCollisions();
            } catch (Throwable var53) {
                CrashReport var67 = CrashReport.makeCrashReport(var53, "Checking entity block collision");
                CrashReportCategory var69 = var67.makeCategory("Entity being checked for collision");
                this.addEntityCrashInfo(var69);
                throw new ReportedException(var67);
            }

            boolean var66 = this.isWet();
            if (this.worldObj.isFlammableWithin(this.getEntityBoundingBox().contract(0.001, 0.001, 0.001))) {
                this.dealFireDamage(1);
                if (!var66) {
                    this.fire++;
                    if (this.fire == 0) {
                        this.setFire(8);
                    }
                }
            } else if (this.fire <= 0) {
                this.fire = -this.fireResistance;
            }

            if (var66 && this.fire > 0) {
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
        BlockPos var1 = new BlockPos(
            this.getEntityBoundingBox().minX + 0.001,
            this.getEntityBoundingBox().minY + 0.001,
            this.getEntityBoundingBox().minZ + 0.001
        );
        BlockPos var2 = new BlockPos(
            this.getEntityBoundingBox().maxX - 0.001,
            this.getEntityBoundingBox().maxY - 0.001,
            this.getEntityBoundingBox().maxZ - 0.001
        );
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

    protected void playStepSound(BlockPos par0, Block par1) {
        if (!Flight.hiddenBlocks.contains(par0)) {
            Block.SoundType var3 = par1.stepSound;
            if (this.worldObj.getBlockState(par0.up()).getBlock() == Blocks.snow_layer) {
                var3 = Blocks.snow_layer.stepSound;
                this.playSound(var3.getStepSound(), var3.getVolume() * 0.15F, var3.getFrequency());
            } else if (!par1.getMaterial().isLiquid()) {
                this.playSound(var3.getStepSound(), var3.getVolume() * 0.15F, var3.getFrequency());
            }
        }
    }

    public void playSound(String par0, float par1, float par2) {
        if (!this.isSilent()) {
            this.worldObj.playSoundAtEntity(this, par0, par1, par2);
        }
    }

    public boolean isSilent() {
        return this.dataWatcher.getWatchableObjectByte(4) == 1;
    }

    public void setSilent(boolean par0) {
        this.dataWatcher.updateObject(4, (byte)(par0 ? 1 : 0));
    }

    protected boolean canTriggerWalking() {
        return true;
    }

    protected void updateFallState(double par0, boolean par1, Block par2, BlockPos par3) {
        if (par2) {
            if (this.fallDistance > 0.0F) {
                if (par3 != null) {
                    par3.onFallenUpon(this.worldObj, par3, this, this.fallDistance);
                } else {
                    this.fall(this.fallDistance, 1.0F);
                }

                this.fallDistance = 0.0F;
            }
        } else if (par0 < 0.0) {
            this.fallDistance = (float)(this.fallDistance - par0);
        }
    }

    public AxisAlignedBB getCollisionBoundingBox() {
        return null;
    }

    protected void dealFireDamage(int par0) {
        if (!this.isImmuneToFire) {
            this.attackEntityFrom(DamageSource.inFire, par0);
        }
    }

    public void setFallDistance(float par0) {
        this.fallDistance = par0;
    }

    public final boolean isImmuneToFire() {
        return this.isImmuneToFire;
    }

    public void fall(float par0, float par1) {
        if (this.riddenByEntity != null) {
            this.riddenByEntity.fall(par0, par1);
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
        if (this.worldObj
            .handleMaterialAcceleration(
                this.getEntityBoundingBox().expand(0.0, -0.4F, 0.0).contract(0.001, 0.001, 0.001), Material.water, this
            )) {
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
        float var1 = MathHelper.sqrt_double(
                this.motionX * this.motionX * 0.2F + this.motionY * this.motionY + this.motionZ * this.motionZ * 0.2F
            )
            * 0.2F;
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
            this.worldObj
                .spawnParticle(
                    EnumParticleTypes.WATER_SPLASH,
                    this.posX + var7,
                    var2 + 1.0F,
                    this.posZ + var8,
                    this.motionX,
                    this.motionY,
                    this.motionZ
                );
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

    public boolean isInsideOfMaterial(Material par0) {
        double var2 = this.posY + this.getEyeHeight();
        BlockPos var4 = new BlockPos(this.posX, var2, this.posZ);
        IBlockState var5 = this.worldObj.getBlockState(var4);
        Block var6 = var5.getBlock();
        if (var6.getMaterial() == par0) {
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

    public void moveFlying(float par0, float par1, float par2) {
        PlayerRotation var4 = new PlayerRotation(par0, par1, par2, this.rotationYaw, this.rotationPitch);
        if (this instanceof EntityPlayerSP) {
            Client.INSTANCE.getEventProtocol().handleEvent(var4);
        }

        if (!var4.isCancelled()) {
            par0 = var4.getStrafe();
            par1 = var4.getForward();
            par2 = var4.getFriction();
            float var5 = par0 * par0 + par1 * par1;
            if (var5 >= 1.0E-4F) {
                var5 = MathHelper.sqrt_float(var5);
                if (var5 < 1.0F) {
                    var5 = 1.0F;
                }

                var5 = par2 / var5;
                par0 *= var5;
                par1 *= var5;
                float var6 = MathHelper.sin(var4.getYaw() * (float) Math.PI / 180.0F);
                float var7 = MathHelper.cos(var4.getYaw() * (float) Math.PI / 180.0F);
                this.motionX += par0 * var7 - par1 * var6;
                this.motionZ += par1 * var7 + par0 * var6;
            }
        }
    }

    public int getBrightnessForRender(float par0) {
        BlockPos var2 = new BlockPos(this.posX, this.posY + this.getEyeHeight(), this.posZ);
        return this.worldObj.isBlockLoaded(var2) ? this.worldObj.getCombinedLight(var2, 0) : 0;
    }

    public float getBrightness(float par0) {
        BlockPos var2 = new BlockPos(this.posX, this.posY + this.getEyeHeight(), this.posZ);
        return this.worldObj.isBlockLoaded(var2) ? this.worldObj.getLightBrightness(var2) : 0.0F;
    }

    public void setWorld(World par0) {
        this.worldObj = par0;
    }

    public void setPositionAndRotation(double par0, double par1, double par2, float par3, float par4) {
        this.prevPosX = this.posX = par0;
        this.prevPosY = this.posY = par2;
        this.prevPosZ = this.posZ = (double)par4;
        this.prevRotationYaw = this.rotationYaw = par3;
        this.prevRotationPitch = this.rotationPitch = par4;
        double var9 = this.prevRotationYaw - par3;
        if (var9 < -180.0) {
            this.prevRotationYaw += 360.0F;
        }

        if (var9 >= 180.0) {
            this.prevRotationYaw -= 360.0F;
        }

        this.setPosition(this.posX, this.posY, this.posZ);
        this.setRotation(par3, par4);
    }

    public void moveToBlockPosAndAngles(BlockPos par0, float par1, float par2) {
        this.setLocationAndAngles(par0.getX() + 0.5, par0.getY(), par0.getZ() + 0.5, par1, par2);
    }

    public void setLocationAndAngles(double par0, double par1, double par2, float par3, float par4) {
        this.lastTickPosX = this.prevPosX = this.posX = par0;
        this.lastTickPosY = this.prevPosY = this.posY = par2;
        this.lastTickPosZ = this.prevPosZ = this.posZ = (double)par4;
        this.rotationYaw = par3;
        this.rotationPitch = par4;
        this.setPosition(this.posX, this.posY, this.posZ);
    }

    public float getDistanceToEntity(Entity par0) {
        float var2 = (float)(this.posX - par0.posX);
        float var3 = (float)(this.posY - par0.posY);
        float var4 = (float)(this.posZ - par0.posZ);
        return MathHelper.sqrt_float(var2 * var2 + var3 * var3 + var4 * var4);
    }

    public double getDistanceSq(double par0, double par1, double par2) {
        double var7 = this.posX - par0;
        double var9 = this.posY - par2;
        double var11 = this.posZ - par2;
        return var7 * var7 + var9 * var9 + var11 * var11;
    }

    public double getDistanceSq(BlockPos par0) {
        return par0.distanceSq(this.posX, this.posY, this.posZ);
    }

    public double getDistanceSqToCenter(BlockPos par0) {
        return par0.distanceSqToCenter(this.posX, this.posY, this.posZ);
    }

    public double getDistance(double par0, double par1, double par2) {
        double var7 = this.posX - par0;
        double var9 = this.posY - par2;
        double var11 = this.posZ - par2;
        return MathHelper.sqrt_double(var7 * var7 + var9 * var9 + var11 * var11);
    }

    public double getDistanceSqToEntity(Entity par0) {
        double var2 = this.posX - par0.posX;
        double var4 = this.posY - par0.posY;
        double var6 = this.posZ - par0.posZ;
        return var2 * var2 + var4 * var4 + var6 * var6;
    }

    public void onCollideWithPlayer(EntityPlayer par0) {
    }

    public void applyEntityCollision(Entity par0) {
        if (par0.riddenByEntity != this && par0.ridingEntity != this && !par0.noClip && !this.noClip) {
            double var2 = par0.posX - this.posX;
            double var4 = par0.posZ - this.posZ;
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

                if (par0.riddenByEntity == null) {
                    par0.addVelocity(var2, 0.0, var4);
                }
            }
        }
    }

    public void addVelocity(double par0, double par1, double par2) {
        this.motionX += par0;
        this.motionY += par2;
        this.motionZ += par2;
        this.isAirBorne = true;
    }

    protected void setBeenAttacked() {
        this.velocityChanged = true;
    }

    public boolean attackEntityFrom(DamageSource par0, float par1) {
        if (this.isEntityInvulnerable(par0)) {
            return false;
        }

        this.setBeenAttacked();
        return false;
    }

    public Vec3 getLook(float par0) {
        if (par0 == 1.0F) {
            return this.getVectorForRotation(this.rotationPitch, this.rotationYaw);
        }

        float var2 = this.prevRotationPitch + (this.rotationPitch - this.prevRotationPitch) * par0;
        float var3 = this.prevRotationYaw + (this.rotationYaw - this.prevRotationYaw) * par0;
        return this.getVectorForRotation(var2, var3);
    }

    public final Vec3 getVectorForRotation(float par0, float par1) {
        float var3 = MathHelper.cos(-par1 * (float) (Math.PI / 180.0) - (float) Math.PI);
        float var4 = MathHelper.sin(-par1 * (float) (Math.PI / 180.0) - (float) Math.PI);
        float var5 = -MathHelper.cos(-par0 * (float) (Math.PI / 180.0));
        float var6 = MathHelper.sin(-par0 * (float) (Math.PI / 180.0));
        return new Vec3(var4 * var5, var6, var3 * var5);
    }

    public Vec3 getPositionEyes(float par0) {
        if (par0 == 1.0F) {
            return new Vec3(this.posX, this.posY + this.getEyeHeight(), this.posZ);
        }

        double var2 = this.prevPosX + (this.posX - this.prevPosX) * par0;
        double var4 = this.prevPosY + (this.posY - this.prevPosY) * par0 + this.getEyeHeight();
        double var6 = this.prevPosZ + (this.posZ - this.prevPosZ) * par0;
        return new Vec3(var2, var4, var6);
    }

    public MovingObjectPosition rayTrace(double par0, float par1) {
        Vec3 var4 = this.getPositionEyes(par1);
        Vec3 var5 = this.getLook(par1);
        Vec3 var6 = var4.addVector(var5.xCoord * par0, var5.yCoord * par0, var5.zCoord * par0);
        return this.worldObj.rayTraceBlocks(var4, var6, false, false, true);
    }

    public MovingObjectPosition rayTraceScaffoldRotations(double par0, float par1, float par2, float par3) {
        Vec3 var6 = this.getPositionEyes(par2);
        Vec3 var7 = this.getVectorForRotation(par3, par3);
        Vec3 var8 = var6.addVector(var7.xCoord * par0, var7.yCoord * par0, var7.zCoord * par0);
        return this.worldObj.rayTraceBlocks(var6, var8, false, false, true);
    }

    public boolean canBeCollidedWith() {
        return false;
    }

    public boolean canBePushed() {
        return false;
    }

    public void addToPlayerScore(Entity par0, int par1) {
    }

    public boolean isInRangeToRender3d(double par0, double par1, double par2) {
        double var7 = this.posX - par0;
        double var9 = this.posY - par2;
        double var11 = this.posZ - par2;
        double var13 = var7 * var7 + var9 * var9 + var11 * var11;
        return this.isInRangeToRenderDist(var13);
    }

    public boolean isInRangeToRenderDist(double par0) {
        double var3 = this.getEntityBoundingBox().getAverageEdgeLength();
        if (Double.isNaN(var3)) {
            var3 = 1.0;
        }

        var3 = var3 * 64.0 * this.renderDistanceWeight;
        return par0 < var3 * var3;
    }

    public boolean writeMountToNBT(NBTTagCompound par0) {
        String var2 = this.getEntityString();
        if (!this.isDead && var2 != null) {
            par0.setString("id", var2);
            this.writeToNBT(par0);
            return true;
        } else {
            return false;
        }
    }

    public boolean writeToNBTOptional(NBTTagCompound par0) {
        String var2 = this.getEntityString();
        if (!this.isDead && var2 != null && this.riddenByEntity == null) {
            par0.setString("id", var2);
            this.writeToNBT(par0);
            return true;
        } else {
            return false;
        }
    }

    public void writeToNBT(NBTTagCompound par0) {
        try {
            par0.setTag("Pos", this.newDoubleNBTList(this.posX, this.posY, this.posZ));
            par0.setTag("Motion", this.newDoubleNBTList(this.motionX, this.motionY, this.motionZ));
            par0.setTag("Rotation", this.newFloatNBTList(this.rotationYaw, this.rotationPitch));
            par0.setFloat("FallDistance", this.fallDistance);
            par0.setShort("Fire", (short)this.fire);
            par0.setShort("Air", (short)this.getAir());
            par0.setBoolean("OnGround", this.onGround);
            par0.setInteger("Dimension", this.dimension);
            par0.setBoolean("Invulnerable", this.invulnerable);
            par0.setInteger("PortalCooldown", this.timeUntilPortal);
            par0.setLong("UUIDMost", this.getUniqueID().getMostSignificantBits());
            par0.setLong("UUIDLeast", this.getUniqueID().getLeastSignificantBits());
            if (this.getCustomNameTag() != null && this.getCustomNameTag().length() > 0) {
                par0.setString("CustomName", this.getCustomNameTag());
                par0.setBoolean("CustomNameVisible", this.getAlwaysRenderNameTag());
            }

            this.cmdResultStats.writeStatsToNBT(par0);
            if (this.isSilent()) {
                par0.setBoolean("Silent", this.isSilent());
            }

            this.writeEntityToNBT(par0);
            if (this.ridingEntity != null) {
                NBTTagCompound var2 = new NBTTagCompound();
                if (this.ridingEntity.writeMountToNBT(var2)) {
                    par0.setTag("Riding", var2);
                }
            }
        } catch (Throwable var5) {
            CrashReport var3 = CrashReport.makeCrashReport(var5, "Saving entity NBT");
            CrashReportCategory var4 = var3.makeCategory("Entity being saved");
            this.addEntityCrashInfo(var4);
            throw new ReportedException(var3);
        }
    }

    public void readFromNBT(NBTTagCompound par0) {
        try {
            NBTTagList var2 = par0.getTagList("Pos", 6);
            NBTTagList var6 = par0.getTagList("Motion", 6);
            NBTTagList var7 = par0.getTagList("Rotation", 5);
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
            this.fallDistance = par0.getFloat("FallDistance");
            this.fire = par0.getShort("Fire");
            this.setAir(par0.getShort("Air"));
            this.onGround = par0.getBoolean("OnGround");
            this.dimension = par0.getInteger("Dimension");
            this.invulnerable = par0.getBoolean("Invulnerable");
            this.timeUntilPortal = par0.getInteger("PortalCooldown");
            if (par0.hasKey("UUIDMost", 4) && par0.hasKey("UUIDLeast", 4)) {
                this.entityUniqueID = new UUID(par0.getLong("UUIDMost"), par0.getLong("UUIDLeast"));
            } else if (par0.hasKey("UUID", 8)) {
                this.entityUniqueID = UUID.fromString(par0.getString("UUID"));
            }

            this.setPosition(this.posX, this.posY, this.posZ);
            this.setRotation(this.rotationYaw, this.rotationPitch);
            if (par0.hasKey("CustomName", 8) && par0.getString("CustomName").length() > 0) {
                this.setCustomNameTag(par0.getString("CustomName"));
            }

            this.setAlwaysRenderNameTag(par0.getBoolean("CustomNameVisible"));
            this.cmdResultStats.readStatsFromNBT(par0);
            this.setSilent(par0.getBoolean("Silent"));
            this.readEntityFromNBT(par0);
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

    protected abstract void readEntityFromNBT(NBTTagCompound par0);

    protected abstract void writeEntityToNBT(NBTTagCompound par0);

    public void onChunkLoad() {
    }

    protected NBTTagList newDoubleNBTList(double... par0) {
        NBTTagList var2 = new NBTTagList();

        for (double var6 : par0) {
            var2.appendTag(new NBTTagDouble(var6));
        }

        return var2;
    }

    protected NBTTagList newFloatNBTList(float... par0) {
        NBTTagList var2 = new NBTTagList();

        for (float var6 : par0) {
            var2.appendTag(new NBTTagFloat(var6));
        }

        return var2;
    }

    public EntityItem dropItem(Item par0, int par1) {
        return this.dropItemWithOffset(par0, par1, 0.0F);
    }

    public EntityItem dropItemWithOffset(Item par0, int par1, float par2) {
        return this.entityDropItem(new ItemStack(par0, par1, 0), par2);
    }

    public EntityItem entityDropItem(ItemStack par0, float par1) {
        if (par0.stackSize != 0 && par0.getItem() != null) {
            EntityItem var3 = new EntityItem(this.worldObj, this.posX, this.posY + par1, this.posZ, par0);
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
        }

        BlockPos.MutableBlockPos var1 = new BlockPos.MutableBlockPos(
            Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE
        );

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

    public boolean interactFirst(EntityPlayer par0) {
        return false;
    }

    public AxisAlignedBB getCollisionBox(Entity par0) {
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
                this.entityRiderYawDelta = this.entityRiderYawDelta
                    + (this.ridingEntity.rotationYaw - this.ridingEntity.prevRotationYaw);
                this.entityRiderPitchDelta = this.entityRiderPitchDelta
                    + (this.ridingEntity.rotationPitch - this.ridingEntity.prevRotationPitch);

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
                float var5 = 10.0F;
                if (var1 > var5) {
                    var1 = var5;
                }

                if (var1 < -var5) {
                    var1 = -var5;
                }

                if (var3 > var5) {
                    var3 = var5;
                }

                if (var3 < -var5) {
                    var3 = -var5;
                }

                this.entityRiderYawDelta -= var1;
                this.entityRiderPitchDelta -= var3;
            }
        }
    }

    public void updateRiderPosition() {
        if (this.riddenByEntity != null) {
            this.riddenByEntity
                .setPosition(
                    this.posX, this.posY + this.getMountedYOffset() + this.riddenByEntity.getYOffset(), this.posZ
                );
        }
    }

    public double getYOffset() {
        return 0.0;
    }

    public double getMountedYOffset() {
        return this.height * 0.75;
    }

    public void mountEntity(Entity par0) {
        this.entityRiderPitchDelta = 0.0;
        this.entityRiderYawDelta = 0.0;
        if (par0 == null) {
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

            if (par0 != null) {
                for (Entity var2 = par0.ridingEntity; var2 != null; var2 = var2.ridingEntity) {
                    if (var2 == this) {
                        return;
                    }
                }
            }

            this.ridingEntity = par0;
            par0.riddenByEntity = this;
        }
    }

    public void setPositionAndRotation2(
        double par0, double par1, double par2, float par3, float par4, int par5, boolean par6
    ) {
        this.setPosition(par0, par2, (double)par4);
        this.setRotation((float)par6, par4);
        List var11 = this.worldObj
            .getCollidingBoundingBoxes(this, this.getEntityBoundingBox().contract(0.03125, 0.0, 0.03125));
        if (!var11.isEmpty()) {
            double var12 = 0.0;

            for (AxisAlignedBB var15 : var11) {
                if (var15.maxY > var12) {
                    var12 = var15.maxY;
                }
            }

            par2 += var12 - this.getEntityBoundingBox().minY;
            this.setPosition(par0, par2, (double)par4);
        }
    }

    public float getCollisionBorderSize() {
        return 0.1F;
    }

    public Vec3 getLookVec() {
        return null;
    }

    public void setPortal(BlockPos par0) {
        if (this.timeUntilPortal > 0) {
            this.timeUntilPortal = this.getPortalCooldown();
        } else {
            if (!this.worldObj.isRemote && !par0.equals(this.lastPortalPos)) {
                this.lastPortalPos = par0;
                BlockPattern.PatternHelper var2 = Blocks.portal.func_181089_f(this.worldObj, par0);
                double var3 = var2.getFinger().getAxis() == EnumFacing.Axis.X
                    ? var2.getPos().getZ()
                    : var2.getPos().getX();
                double var5 = var2.getFinger().getAxis() == EnumFacing.Axis.X ? this.posZ : this.posX;
                var5 = Math.abs(
                    MathHelper.func_181160_c(
                        var5
                            - (
                                var2.getFinger().rotateY().getAxisDirection() == EnumFacing.AxisDirection.NEGATIVE
                                    ? 1
                                    : 0
                            ),
                        var3,
                        var3 - var2.func_181118_d()
                    )
                );
                double var7 = MathHelper.func_181160_c(
                    this.posY - 1.0, var2.getPos().getY(), var2.getPos().getY() - var2.func_181119_e()
                );
                this.lastPortalVec = new Vec3(var5, var7, 0.0);
                this.teleportDirection = var2.getFinger();
            }

            this.inPortal = true;
        }
    }

    public int getPortalCooldown() {
        return 300;
    }

    public void setVelocity(double par0, double par1, double par2) {
        this.motionX = par0;
        this.motionY = par2;
        this.motionZ = par2;
    }

    public void handleStatusUpdate(byte par0) {
    }

    public void performHurtAnimation() {
    }

    public ItemStack[] getInventory() {
        return null;
    }

    public void setCurrentItemOrArmor(int par0, ItemStack par1) {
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

    public void setSneaking(boolean par0) {
        this.setFlag(1, par0);
    }

    public boolean isSprinting() {
        return this.getFlag(3);
    }

    public void setSprinting(boolean par0) {
        this.setFlag(3, par0);
    }

    public boolean isInvisible() {
        return this.getFlag(5);
    }

    public boolean isInvisibleToPlayer(EntityPlayer par0) {
        return par0.isSpectator() ? false : this.isInvisible();
    }

    public void setInvisible(boolean par0) {
        this.setFlag(5, par0);
    }

    public boolean isEating() {
        return this.getFlag(4);
    }

    public void setEating(boolean par0) {
        this.setFlag(4, par0);
    }

    protected boolean getFlag(int par0) {
        return (this.dataWatcher.getWatchableObjectByte(0) & 1 << par0) != 0;
    }

    protected void setFlag(int par0, boolean par1) {
        byte var3 = this.dataWatcher.getWatchableObjectByte(0);
        if (par1) {
            this.dataWatcher.updateObject(0, (byte)(var3 | 1 << par0));
        } else {
            this.dataWatcher.updateObject(0, (byte)(var3 & ~(1 << par0)));
        }
    }

    public int getAir() {
        return this.dataWatcher.getWatchableObjectShort(1);
    }

    public void setAir(int par0) {
        this.dataWatcher.updateObject(1, (short)par0);
    }

    public void onStruckByLightning(EntityLightningBolt par0) {
        this.attackEntityFrom(DamageSource.lightningBolt, 5.0F);
        this.fire++;
        if (this.fire == 0) {
            this.setFire(8);
        }
    }

    public void onKillEntity(EntityLivingBase par0) {
    }

    protected boolean pushOutOfBlocks(double par0, double par1, double par2) {
        BlockPos var7 = new BlockPos(par0, par2, par2);
        double var8 = par0 - var7.getX();
        double var10 = par2 - var7.getY();
        double var12 = par2 - var7.getZ();
        List var14 = this.worldObj.getCollisionBoxes(this.getEntityBoundingBox());
        if (var14.isEmpty() && !this.worldObj.isBlockFullCube(var7)) {
            return false;
        }

        byte var15 = 3;
        double var16 = 9999.0;
        if (!this.worldObj.isBlockFullCube(var7.west()) && var8 < var16) {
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
            var16 = 1.0 - var12;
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

    public void setInWeb() {
        this.isInWeb = true;
        this.fallDistance = 0.0F;
    }

    @Override
    public String getName() {
        if (this.hasCustomName()) {
            return this.getCustomNameTag();
        }

        String var1 = EntityList.getEntityString(this);
        if (var1 == null) {
            var1 = "generic";
        }

        return StatCollector.translateToLocal("entity." + var1 + ".name");
    }

    public Entity[] getParts() {
        return null;
    }

    public boolean isEntityEqual(Entity par0) {
        return this == par0;
    }

    public float getRotationYawHead() {
        return 0.0F;
    }

    public void setRotationYawHead(float par0) {
    }

    public void setRenderYawOffset(float par0) {
    }

    public boolean canAttackWithItem() {
        return true;
    }

    public boolean hitByEntity(Entity par0) {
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

    public boolean isEntityInvulnerable(DamageSource par0) {
        return this.invulnerable && par0 != DamageSource.outOfWorld && !par0.isCreativePlayer();
    }

    public void copyLocationAndAnglesFrom(Entity par0) {
        this.setLocationAndAngles(par0.posX, par0.posY, par0.posZ, par0.rotationYaw, par0.rotationPitch);
    }

    public void copyDataFromOld(Entity par0) {
        NBTTagCompound var2 = new NBTTagCompound();
        par0.writeToNBT(var2);
        this.readFromNBT(var2);
        this.timeUntilPortal = par0.timeUntilPortal;
        this.lastPortalPos = par0.lastPortalPos;
        this.lastPortalVec = par0.lastPortalVec;
        this.teleportDirection = par0.teleportDirection;
    }

    public void travelToDimension(int par0) {
        if (!this.worldObj.isRemote && !this.isDead) {
            this.worldObj.theProfiler.startSection("changeDimension");
            MinecraftServer var2 = MinecraftServer.getServer();
            int var3 = this.dimension;
            WorldServer var4 = var2.worldServerForDimension(var3);
            WorldServer var5 = var2.worldServerForDimension(par0);
            this.dimension = par0;
            if (var3 == 1 && par0 == 1) {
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
                if (var3 == 1 && par0 == 1) {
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

    public float getExplosionResistance(Explosion par0, World par1, BlockPos par2, IBlockState par3) {
        return par3.getBlock().getExplosionResistance(this);
    }

    public boolean verifyExplosion(Explosion par0, World par1, BlockPos par2, IBlockState par3, float par4) {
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

    public void addEntityCrashInfo(CrashReportCategory par0) {
        par0.addCrashSectionCallable(
            "Entity Type", () -> EntityList.getEntityString(this) + " (" + this.getClass().getCanonicalName() + ")"
        );
        par0.addCrashSection("Entity ID", this.entityId);
        par0.addCrashSectionCallable("Entity Name", this::getName);
        par0.addCrashSection(
            "Entity's Exact location", String.format("%.2f, %.2f, %.2f", this.posX, this.posY, this.posZ)
        );
        par0.addCrashSection(
            "Entity's Block location",
            CrashReportCategory.getCoordinateInfo(
                MathHelper.floor_double(this.posX),
                MathHelper.floor_double(this.posY),
                MathHelper.floor_double(this.posZ)
            )
        );
        par0.addCrashSection(
            "Entity's Momentum", String.format("%.2f, %.2f, %.2f", this.motionX, this.motionY, this.motionZ)
        );
        par0.addCrashSectionCallable("Entity's Rider", () -> this.riddenByEntity.toString());
        par0.addCrashSectionCallable("Entity's Vehicle", () -> this.ridingEntity.toString());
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

    public void setCustomNameTag(String par0) {
        this.dataWatcher.updateObject(2, par0);
        this.cachedDisplayName = null;
    }

    public String getCustomNameTag() {
        return this.dataWatcher.getWatchableObjectString(2);
    }

    public boolean hasCustomName() {
        return this.dataWatcher.getWatchableObjectString(2).length() > 0;
    }

    public void setAlwaysRenderNameTag(boolean par0) {
        this.dataWatcher.updateObject(3, (byte)(par0 ? 1 : 0));
    }

    public boolean getAlwaysRenderNameTag() {
        return this.dataWatcher.getWatchableObjectByte(3) == 1;
    }

    public void setPositionAndUpdate(double par0, double par1, double par2) {
        this.setLocationAndAngles(par0, par2, par2, this.rotationYaw, this.rotationPitch);
    }

    public boolean getAlwaysRenderNameTagForRender() {
        return this.getAlwaysRenderNameTag();
    }

    public void onDataWatcherUpdate(int par0) {
        if (par0 == 2) {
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

    public boolean isSpectatedByPlayer(EntityPlayerMP par0) {
        return true;
    }

    public AxisAlignedBB getEntityBoundingBox() {
        return this.boundingBox;
    }

    public void setEntityBoundingBox(AxisAlignedBB par0) {
        this.boundingBox = par0;
    }

    public float getEyeHeight() {
        return this.height * 0.85F;
    }

    public boolean isOutsideBorder() {
        return this.isOutsideBorder;
    }

    public void setOutsideBorder(boolean par0) {
        this.isOutsideBorder = par0;
    }

    public boolean replaceItemInInventory(int par0, ItemStack par1) {
        return false;
    }

    @Override
    public void addChatMessage(IChatComponent par0) {
    }

    @Override
    public boolean canCommandSenderUseCommand(int par0, String par1) {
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
    public void setCommandStat(CommandResultStats.Type par0, int par1) {
        this.cmdResultStats.setCommandStatScore(this, par0, par1);
    }

    public CommandResultStats getCommandStats() {
        return this.cmdResultStats;
    }

    public void setCommandStats(Entity par0) {
        this.cmdResultStats.addAllStats(par0.getCommandStats());
    }

    public NBTTagCompound getNBTTagCompound() {
        return null;
    }

    public void clientUpdateEntityNBT(NBTTagCompound par0) {
    }

    public boolean interactAt(EntityPlayer par0, Vec3 par1) {
        return false;
    }

    public boolean isImmuneToExplosions() {
        return false;
    }

    protected void applyEnchantments(EntityLivingBase par0, Entity par1) {
        if (par1 instanceof EntityLivingBase) {
            EnchantmentHelper.applyThornEnchantments((EntityLivingBase)par1, par0);
        }

        EnchantmentHelper.applyArthropodEnchantments(par0, par1);
    }
}
