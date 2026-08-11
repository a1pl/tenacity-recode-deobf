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

    public EntityMinecart(World par0) {
        super(par0);
        this.preventEntitySpawning = true;
        this.setSize(0.98F, 0.7F);
    }

    public static EntityMinecart getMinecart(
        World par0, double par1, double par2, double par3, EntityMinecart.EnumMinecartType par4
    ) {
        switch (par4) {
            case CHEST:
                return new EntityMinecartChest(par0, par1, par3, par3);
            case FURNACE:
                return new EntityMinecartFurnace(par0, par1, par3, par3);
            case TNT:
                return new EntityMinecartTNT(par0, par1, par3, par3);
            case SPAWNER:
                return new EntityMinecartMobSpawner(par0, par1, par3, par3);
            case HOPPER:
                return new EntityMinecartHopper(par0, par1, par3, par3);
            case COMMAND_BLOCK:
                return new EntityMinecartCommandBlock(par0, par1, par3, par3);
            default:
                return new EntityMinecartEmpty(par0, par1, par3, par3);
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
    public AxisAlignedBB getCollisionBox(Entity par0) {
        return par0.canBePushed() ? par0.getEntityBoundingBox() : null;
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox() {
        return null;
    }

    @Override
    public boolean canBePushed() {
        return true;
    }

    public EntityMinecart(World par0, double par1, double par2, double par3) {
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
        return 0.0;
    }

    @Override
    public boolean attackEntityFrom(DamageSource par0, float par1) {
        if (this.worldObj.isRemote || this.isDead) {
            return true;
        }

        if (this.isEntityInvulnerable(par0)) {
            return false;
        }

        this.setRollingDirection(-this.getRollingDirection());
        this.setRollingAmplitude(10);
        this.setBeenAttacked();
        this.setDamage(this.getDamage() + par1 * 10.0F);
        boolean var3 = par0.getEntity() instanceof EntityPlayer
            && ((EntityPlayer)par0.getEntity()).capabilities.isCreativeMode;
        if (var3 || this.getDamage() > 40.0F) {
            if (this.riddenByEntity != null) {
                this.riddenByEntity.mountEntity((Entity)null);
            }

            if (var3 && !this.hasCustomName()) {
                this.setDead();
            } else {
                this.killMinecart(par0);
            }
        }

        return true;
    }

    public void killMinecart(DamageSource par0) {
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
                this.rotationPitch = (float)(
                    this.rotationPitch + (this.minecartPitch - this.rotationPitch) / this.turnProgress
                );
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

            for (Entity var13 : this.worldObj
                .getEntitiesWithinAABBExcludingEntity(this, this.getEntityBoundingBox().expand(0.2F, 0.0, 0.2F))) {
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

    public void onActivatorRailPass(int par0, int par1, int par2, boolean par3) {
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

    protected void func_180460_a(BlockPos par0, IBlockState par1) {
        this.fallDistance = 0.0F;
        Vec3 var3 = this.func_70489_a(this.posX, this.posY, this.posZ);
        this.posY = par0.getY();
        boolean var4 = false;
        boolean var5 = false;
        BlockRailBase var6 = (BlockRailBase)par1.getBlock();
        if (var6 == Blocks.golden_rail) {
            var4 = par1.getValue(BlockRailPowered.POWERED);
            var5 = !var4;
        }

        double var7 = 0.0078125;
        BlockRailBase.EnumRailDirection var9 = par1.getValue(var6.getShapeProperty());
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
            double var48 = Math.sqrt(this.motionX * this.motionX + this.motionZ * this.motionZ);
            if (var48 < 0.03) {
                this.motionX *= 0.0;
                this.motionY *= 0.0;
                this.motionZ *= 0.0;
            } else {
                this.motionX *= 0.5;
                this.motionY *= 0.0;
                this.motionZ *= 0.5;
            }
        }

        double var49 = 0.0;
        double var51 = par0.getX() + 0.5 + var10[0][0] * 0.5;
        double var52 = par0.getZ() + 0.5 + var10[0][2] * 0.5;
        double var53 = par0.getX() + 0.5 + var10[1][0] * 0.5;
        double var29 = par0.getZ() + 0.5 + var10[1][2] * 0.5;
        var11 = var53 - var51;
        var13 = var29 - var52;
        if (var11 == 0.0) {
            this.posX = par0.getX() + 0.5;
            var49 = this.posZ - par0.getZ();
        } else if (var13 == 0.0) {
            this.posZ = par0.getZ() + 0.5;
            var49 = this.posX - par0.getX();
        } else {
            double var31 = this.posX - var51;
            double var33 = this.posZ - var52;
            var49 = (var31 * var11 + var33 * var13) * 2.0;
        }

        this.posX = var51 + var11 * var49;
        this.posZ = var52 + var13 * var49;
        this.setPosition(this.posX, this.posY, this.posZ);
        double var54 = this.motionX;
        double var56 = this.motionZ;
        if (this.riddenByEntity != null) {
            var54 *= 0.75;
            var56 *= 0.75;
        }

        double var35 = this.getMaximumSpeed();
        var54 = MathHelper.clamp_double(var54, -var35, var35);
        var56 = MathHelper.clamp_double(var56, -var35, var35);
        this.moveEntity(var54, 0.0, var56);
        if (var10[0][1] != 0
            && MathHelper.floor_double(this.posX) - par0.getX() == var10[0][0]
            && MathHelper.floor_double(this.posZ) - par0.getZ() == var10[0][2]) {
            this.setPosition(this.posX, this.posY + var10[0][1], this.posZ);
        } else if (var10[1][1] != 0
            && MathHelper.floor_double(this.posX) - par0.getX() == var10[1][0]
            && MathHelper.floor_double(this.posZ) - par0.getZ() == var10[1][2]) {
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

        int var58 = MathHelper.floor_double(this.posX);
        int var39 = MathHelper.floor_double(this.posZ);
        if (var58 != par0.getX() || var39 != par0.getZ()) {
            var19 = Math.sqrt(this.motionX * this.motionX + this.motionZ * this.motionZ);
            this.motionX = var19 * (var58 - par0.getX());
            this.motionZ = var19 * (var39 - par0.getZ());
        }

        if (var4) {
            double var40 = Math.sqrt(this.motionX * this.motionX + this.motionZ * this.motionZ);
            if (var40 > 0.01) {
                double var42 = 0.06;
                this.motionX = this.motionX + this.motionX / var40 * var42;
                this.motionZ = this.motionZ + this.motionZ / var40 * var42;
            } else if (var9 == BlockRailBase.EnumRailDirection.EAST_WEST) {
                if (this.worldObj.getBlockState(par0.west()).getBlock().isNormalCube()) {
                    this.motionX = 0.02;
                } else if (this.worldObj.getBlockState(par0.east()).getBlock().isNormalCube()) {
                    this.motionX = -0.02;
                }
            } else if (var9 == BlockRailBase.EnumRailDirection.NORTH_SOUTH) {
                if (this.worldObj.getBlockState(par0.north()).getBlock().isNormalCube()) {
                    this.motionZ = 0.02;
                } else if (this.worldObj.getBlockState(par0.south()).getBlock().isNormalCube()) {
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

    public Vec3 func_70495_a(double par0, double par1, double par2, double par3) {
        int var9 = MathHelper.floor_double(par0);
        int var10 = MathHelper.floor_double(par2);
        int var11 = MathHelper.floor_double(par2);
        if (BlockRailBase.isRailBlock(this.worldObj, new BlockPos(var9, var10 - 1, var11))) {
            var10--;
        }

        IBlockState var12 = this.worldObj.getBlockState(new BlockPos(var9, var10, var11));
        if (BlockRailBase.isRailBlock(var12)) {
            BlockRailBase.EnumRailDirection var13 = var12.getValue(((BlockRailBase)var12.getBlock()).getShapeProperty());
            par2 = var10;
            if (var13.isAscending()) {
                par2 = var10 + 1;
            }

            int[][] var14 = matrix[var13.getMetadata()];
            double var15 = var14[1][0] - var14[0][0];
            double var17 = var14[1][2] - var14[0][2];
            double var19 = Math.sqrt(var15 * var15 + var17 * var17);
            var15 /= var19;
            var17 /= var19;
            par0 += var15 * par3;
            par2 += var17 * par3;
            if (var14[0][1] != 0
                && MathHelper.floor_double(par0) - var9 == var14[0][0]
                && MathHelper.floor_double(par2) - var11 == var14[0][2]) {
                par2 += var14[0][1];
            } else if (var14[1][1] != 0
                && MathHelper.floor_double(par0) - var9 == var14[1][0]
                && MathHelper.floor_double(par2) - var11 == var14[1][2]) {
                par2 += var14[1][1];
            }

            return this.func_70489_a(par0, par2, par2);
        } else {
            return null;
        }
    }

    public Vec3 func_70489_a(double par0, double par1, double par2) {
        int var7 = MathHelper.floor_double(par0);
        int var8 = MathHelper.floor_double(par2);
        int var9 = MathHelper.floor_double(par2);
        if (BlockRailBase.isRailBlock(this.worldObj, new BlockPos(var7, var8 - 1, var9))) {
            var8--;
        }

        IBlockState var10 = this.worldObj.getBlockState(new BlockPos(var7, var8, var9));
        if (BlockRailBase.isRailBlock(var10)) {
            BlockRailBase.EnumRailDirection var11 = var10.getValue(((BlockRailBase)var10.getBlock()).getShapeProperty());
            int[][] var12 = matrix[var11.getMetadata()];
            double var13 = 0.0;
            double var15 = var7 + 0.5 + var12[0][0] * 0.5;
            double var17 = var8 + 0.0625 + var12[0][1] * 0.5;
            double var19 = var9 + 0.5 + var12[0][2] * 0.5;
            double var21 = var7 + 0.5 + var12[1][0] * 0.5;
            double var23 = var8 + 0.0625 + var12[1][1] * 0.5;
            double var25 = var9 + 0.5 + var12[1][2] * 0.5;
            double var27 = var21 - var15;
            double var29 = (var23 - var17) * 2.0;
            double var31 = var25 - var19;
            if (var27 == 0.0) {
                par0 = var7 + 0.5;
                var13 = par2 - var9;
            } else if (var31 == 0.0) {
                par2 = var9 + 0.5;
                var13 = par0 - var7;
            } else {
                double var33 = par0 - var15;
                double var35 = par2 - var19;
                var13 = (var33 * var27 + var35 * var31) * 2.0;
            }

            par0 = var15 + var27 * var13;
            par2 = var17 + var29 * var13;
            par2 = var19 + var31 * var13;
            if (var29 < 0.0) {
                par2++;
            }

            if (var29 > 0.0) {
                par2 += 0.5;
            }

            return new Vec3(par0, par2, par2);
        } else {
            return null;
        }
    }

    @Override
    protected void readEntityFromNBT(NBTTagCompound par0) {
        if (par0.getBoolean("CustomDisplayTile")) {
            int var2 = par0.getInteger("DisplayData");
            if (par0.hasKey("DisplayTile", 8)) {
                Block var3 = Block.getBlockFromName(par0.getString("DisplayTile"));
                if (var3 == null) {
                    this.func_174899_a(Blocks.air.getDefaultState());
                } else {
                    this.func_174899_a(var3.getStateFromMeta(var2));
                }
            } else {
                Block var4 = Block.getBlockById(par0.getInteger("DisplayTile"));
                if (var4 == null) {
                    this.func_174899_a(Blocks.air.getDefaultState());
                } else {
                    this.func_174899_a(var4.getStateFromMeta(var2));
                }
            }

            this.setDisplayTileOffset(par0.getInteger("DisplayOffset"));
        }

        if (par0.hasKey("CustomName", 8) && par0.getString("CustomName").length() > 0) {
            this.entityName = par0.getString("CustomName");
        }
    }

    @Override
    protected void writeEntityToNBT(NBTTagCompound par0) {
        if (this.hasDisplayTile()) {
            par0.setBoolean("CustomDisplayTile", true);
            IBlockState var2 = this.getDisplayTile();
            ResourceLocation var3 = Block.blockRegistry.getNameForObject(var2.getBlock());
            par0.setString("DisplayTile", var3 == null ? "" : var3.toString());
            par0.setInteger("DisplayData", var2.getBlock().getMetaFromState(var2));
            par0.setInteger("DisplayOffset", this.getDisplayTileOffset());
        }

        if (this.entityName != null && this.entityName.length() > 0) {
            par0.setString("CustomName", this.entityName);
        }
    }

    @Override
    public void applyEntityCollision(Entity par0) {
        if (!this.worldObj.isRemote && !par0.noClip && !this.noClip && par0 != this.riddenByEntity) {
            if (par0 instanceof EntityLivingBase
                && !(par0 instanceof EntityPlayer)
                && !(par0 instanceof EntityIronGolem)
                && this.getMinecartType() == EntityMinecart.EnumMinecartType.RIDEABLE
                && this.motionX * this.motionX + this.motionZ * this.motionZ > 0.01
                && this.riddenByEntity == null
                && par0.ridingEntity == null) {
                par0.mountEntity(this);
            }

            double var2 = par0.posX - this.posX;
            double var4 = par0.posZ - this.posZ;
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
                if (par0 instanceof EntityMinecart) {
                    double var10 = par0.posX - this.posX;
                    double var12 = par0.posZ - this.posZ;
                    Vec3 var14 = new Vec3(var10, 0.0, var12).normalize();
                    Vec3 var15 = new Vec3(
                            MathHelper.cos(this.rotationYaw * (float) Math.PI / 180.0F),
                            0.0,
                            MathHelper.sin(this.rotationYaw * (float) Math.PI / 180.0F)
                        )
                        .normalize();
                    double var16 = Math.abs(var14.dotProduct(var15));
                    if (var16 < 0.8F) {
                        return;
                    }

                    double var18 = par0.motionX + this.motionX;
                    double var20 = par0.motionZ + this.motionZ;
                    if (((EntityMinecart)par0).getMinecartType() == EntityMinecart.EnumMinecartType.FURNACE
                        && this.getMinecartType() != EntityMinecart.EnumMinecartType.FURNACE) {
                        this.motionX *= 0.2F;
                        this.motionZ *= 0.2F;
                        this.addVelocity(par0.motionX - var2, 0.0, par0.motionZ - var4);
                        par0.motionX *= 0.95F;
                        par0.motionZ *= 0.95F;
                    } else if (((EntityMinecart)par0).getMinecartType() != EntityMinecart.EnumMinecartType.FURNACE
                        && this.getMinecartType() == EntityMinecart.EnumMinecartType.FURNACE) {
                        par0.motionX *= 0.2F;
                        par0.motionZ *= 0.2F;
                        par0.addVelocity(this.motionX + var2, 0.0, this.motionZ + var4);
                        this.motionX *= 0.95F;
                        this.motionZ *= 0.95F;
                    } else {
                        var18 /= 2.0;
                        var20 /= 2.0;
                        this.motionX *= 0.2F;
                        this.motionZ *= 0.2F;
                        this.addVelocity(var18 - var2, 0.0, var20 - var4);
                        par0.motionX *= 0.2F;
                        par0.motionZ *= 0.2F;
                        par0.addVelocity(var18 + var2, 0.0, var20 + var4);
                    }
                } else {
                    this.addVelocity(-var2, 0.0, -var4);
                    par0.addVelocity(var2 / 4.0, 0.0, var4 / 4.0);
                }
            }
        }
    }

    @Override
    public void setPositionAndRotation2(
        double par0, double par1, double par2, float par3, float par4, int par5, boolean par6
    ) {
        this.minecartX = par0;
        this.minecartY = par2;
        this.minecartZ = (double)par4;
        this.minecartYaw = par6;
        this.minecartPitch = par4;
        this.turnProgress = par5 + 2;
        this.motionX = this.velocityX;
        this.motionY = this.velocityY;
        this.motionZ = this.velocityZ;
    }

    @Override
    public void setVelocity(double par0, double par1, double par2) {
        this.velocityX = this.motionX = par0;
        this.velocityY = this.motionY = par2;
        this.velocityZ = this.motionZ = par2;
    }

    public void setDamage(float par0) {
        this.dataWatcher.updateObject(19, par0);
    }

    public float getDamage() {
        return this.dataWatcher.getWatchableObjectFloat(19);
    }

    public void setRollingAmplitude(int par0) {
        this.dataWatcher.updateObject(17, par0);
    }

    public int getRollingAmplitude() {
        return this.dataWatcher.getWatchableObjectInt(17);
    }

    public void setRollingDirection(int par0) {
        this.dataWatcher.updateObject(18, par0);
    }

    public int getRollingDirection() {
        return this.dataWatcher.getWatchableObjectInt(18);
    }

    public abstract EntityMinecart.EnumMinecartType getMinecartType();

    public IBlockState getDisplayTile() {
        return !this.hasDisplayTile()
            ? this.getDefaultDisplayTile()
            : Block.getStateById(this.getDataWatcher().getWatchableObjectInt(20));
    }

    public IBlockState getDefaultDisplayTile() {
        return Blocks.air.getDefaultState();
    }

    public int getDisplayTileOffset() {
        return !this.hasDisplayTile()
            ? this.getDefaultDisplayTileOffset()
            : this.getDataWatcher().getWatchableObjectInt(21);
    }

    public int getDefaultDisplayTileOffset() {
        return 6;
    }

    public void func_174899_a(IBlockState par0) {
        this.getDataWatcher().updateObject(20, Block.getStateId(par0));
        this.setHasDisplayTile(true);
    }

    public void setDisplayTileOffset(int par0) {
        this.getDataWatcher().updateObject(21, par0);
        this.setHasDisplayTile(true);
    }

    public boolean hasDisplayTile() {
        return this.getDataWatcher().getWatchableObjectByte(22) == 1;
    }

    public void setHasDisplayTile(boolean par0) {
        this.getDataWatcher().updateObject(22, (byte)(par0 ? 1 : 0));
    }

    @Override
    public void setCustomNameTag(String par0) {
        this.entityName = par0;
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

    public enum EnumMinecartType {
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

        EnumMinecartType(int par2, String par3) {
            this.networkID = par2;
            this.name = par3;
        }

        public int getNetworkID() {
            return this.networkID;
        }

        public String getName() {
            return this.name;
        }

        public static EntityMinecart.EnumMinecartType byNetworkID(int par0) {
            EntityMinecart.EnumMinecartType var1 = ID_LOOKUP.get(par0);
            return var1 == null ? RIDEABLE : var1;
        }

        static {
            for (EntityMinecart.EnumMinecartType var3 : values()) {
                ID_LOOKUP.put(var3.getNetworkID(), var3);
            }
        }
    }
}
