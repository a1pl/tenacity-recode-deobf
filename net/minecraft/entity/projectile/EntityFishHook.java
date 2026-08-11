package net.minecraft.entity.projectile;

import java.util.Arrays;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemFishFood;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.stats.StatList;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.util.WeightedRandom;
import net.minecraft.util.WeightedRandomFishable;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

public class EntityFishHook extends Entity {
    private static final List<WeightedRandomFishable> JUNK = Arrays.asList(
        new WeightedRandomFishable(new ItemStack(Items.leather_boots), 10).setMaxDamagePercent(0.9F),
        new WeightedRandomFishable(new ItemStack(Items.leather), 10),
        new WeightedRandomFishable(new ItemStack(Items.bone), 10),
        new WeightedRandomFishable(new ItemStack(Items.potionitem), 10),
        new WeightedRandomFishable(new ItemStack(Items.string), 5),
        new WeightedRandomFishable(new ItemStack(Items.fishing_rod), 2).setMaxDamagePercent(0.9F),
        new WeightedRandomFishable(new ItemStack(Items.bowl), 10),
        new WeightedRandomFishable(new ItemStack(Items.stick), 5),
        new WeightedRandomFishable(new ItemStack(Items.dye, 10, EnumDyeColor.BLACK.getDyeDamage()), 1),
        new WeightedRandomFishable(new ItemStack(Blocks.tripwire_hook), 10),
        new WeightedRandomFishable(new ItemStack(Items.rotten_flesh), 10)
    );
    private static final List<WeightedRandomFishable> TREASURE = Arrays.asList(
        new WeightedRandomFishable(new ItemStack(Blocks.waterlily), 1),
        new WeightedRandomFishable(new ItemStack(Items.name_tag), 1),
        new WeightedRandomFishable(new ItemStack(Items.saddle), 1),
        new WeightedRandomFishable(new ItemStack(Items.bow), 1).setMaxDamagePercent(0.25F).setEnchantable(),
        new WeightedRandomFishable(new ItemStack(Items.fishing_rod), 1).setMaxDamagePercent(0.25F).setEnchantable(),
        new WeightedRandomFishable(new ItemStack(Items.book), 1).setEnchantable()
    );
    private static final List<WeightedRandomFishable> FISH = Arrays.asList(
        new WeightedRandomFishable(new ItemStack(Items.fish, 1, ItemFishFood.FishType.COD.getMetadata()), 60),
        new WeightedRandomFishable(new ItemStack(Items.fish, 1, ItemFishFood.FishType.SALMON.getMetadata()), 25),
        new WeightedRandomFishable(new ItemStack(Items.fish, 1, ItemFishFood.FishType.CLOWNFISH.getMetadata()), 2),
        new WeightedRandomFishable(new ItemStack(Items.fish, 1, ItemFishFood.FishType.PUFFERFISH.getMetadata()), 13)
    );
    private int xTile = -1;
    private int yTile = -1;
    private int zTile = -1;
    private Block inTile;
    private boolean inGround;
    public int shake;
    public EntityPlayer angler;
    private int ticksInGround;
    private int ticksInAir;
    private int ticksCatchable;
    private int ticksCaughtDelay;
    private int ticksCatchableDelay;
    private float fishApproachAngle;
    public Entity caughtEntity;
    private int fishPosRotationIncrements;
    private double fishX;
    private double fishY;
    private double fishZ;
    private double fishYaw;
    private double fishPitch;
    private double clientMotionX;
    private double clientMotionY;
    private double clientMotionZ;

    public static List<WeightedRandomFishable> func_174855_j() {
        return FISH;
    }

    public EntityFishHook(World par0) {
        super(par0);
        this.setSize(0.25F, 0.25F);
        this.ignoreFrustumCheck = true;
    }

    public EntityFishHook(World par0, double par1, double par2, double par3, EntityPlayer par4) {
        this(par0);
        this.setPosition(par1, par3, par3);
        this.ignoreFrustumCheck = true;
        this.angler = par4;
        par4.fishEntity = this;
    }

    public EntityFishHook(World par0, EntityPlayer par1) {
        super(par0);
        this.ignoreFrustumCheck = true;
        this.angler = par1;
        this.angler.fishEntity = this;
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
        this.motionY = -MathHelper.sin(this.rotationPitch / 180.0F * (float) Math.PI) * var3;
        this.handleHookCasting(this.motionX, this.motionY, this.motionZ, 1.5F, 1.0F);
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

    public void handleHookCasting(double par0, double par1, double par2, float par3, float par4) {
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
    public void setPositionAndRotation2(
        double par0, double par1, double par2, float par3, float par4, int par5, boolean par6
    ) {
        this.fishX = par0;
        this.fishY = par2;
        this.fishZ = (double)par4;
        this.fishYaw = par6;
        this.fishPitch = par4;
        this.fishPosRotationIncrements = par5;
        this.motionX = this.clientMotionX;
        this.motionY = this.clientMotionY;
        this.motionZ = this.clientMotionZ;
    }

    @Override
    public void setVelocity(double par0, double par1, double par2) {
        this.clientMotionX = this.motionX = par0;
        this.clientMotionY = this.motionY = par2;
        this.clientMotionZ = this.motionZ = par2;
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.fishPosRotationIncrements > 0) {
            double var1 = this.posX + (this.fishX - this.posX) / this.fishPosRotationIncrements;
            double var3 = this.posY + (this.fishY - this.posY) / this.fishPosRotationIncrements;
            double var5 = this.posZ + (this.fishZ - this.posZ) / this.fishPosRotationIncrements;
            double var7 = MathHelper.wrapAngleTo180_double(this.fishYaw - this.rotationYaw);
            this.rotationYaw = (float)(this.rotationYaw + var7 / this.fishPosRotationIncrements);
            this.rotationPitch = (float)(
                this.rotationPitch + (this.fishPitch - this.rotationPitch) / this.fishPosRotationIncrements
            );
            this.fishPosRotationIncrements--;
            this.setPosition(var1, var3, var5);
            this.setRotation(this.rotationYaw, this.rotationPitch);
        } else {
            if (!this.worldObj.isRemote) {
                ItemStack var28 = this.angler.getCurrentEquippedItem();
                if (this.angler.isDead
                    || !this.angler.isEntityAlive()
                    || var28 == null
                    || var28.getItem() != Items.fishing_rod
                    || this.getDistanceSqToEntity(this.angler) > 1024.0) {
                    this.setDead();
                    this.angler.fishEntity = null;
                    return;
                }

                if (this.caughtEntity != null) {
                    if (!this.caughtEntity.isDead) {
                        this.posX = this.caughtEntity.posX;
                        double var32 = this.caughtEntity.height;
                        this.posY = this.caughtEntity.getEntityBoundingBox().minY + var32 * 0.8;
                        this.posZ = this.caughtEntity.posZ;
                        return;
                    }

                    this.caughtEntity = null;
                }
            }

            if (this.shake > 0) {
                this.shake--;
            }

            if (this.inGround) {
                if (this.worldObj.getBlockState(new BlockPos(this.xTile, this.yTile, this.zTile)).getBlock()
                    == this.inTile) {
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

            Vec3 var29 = new Vec3(this.posX, this.posY, this.posZ);
            Vec3 var2 = new Vec3(this.posX + this.motionX, this.posY + this.motionY, this.posZ + this.motionZ);
            MovingObjectPosition var33 = this.worldObj.rayTraceBlocks(var29, var2);
            var29 = new Vec3(this.posX, this.posY, this.posZ);
            var2 = new Vec3(this.posX + this.motionX, this.posY + this.motionY, this.posZ + this.motionZ);
            if (var33 != null) {
                var2 = new Vec3(var33.hitVec.xCoord, var33.hitVec.yCoord, var33.hitVec.zCoord);
            }

            Entity var4 = null;
            List var34 = this.worldObj
                .getEntitiesWithinAABBExcludingEntity(
                    this,
                    this.getEntityBoundingBox()
                        .addCoord(this.motionX, this.motionY, this.motionZ)
                        .expand(1.0, 1.0, 1.0)
                );
            double var6 = 0.0;

            for (int var8 = 0; var8 < var34.size(); var8++) {
                Entity var9 = (Entity)var34.get(var8);
                if (var9.canBeCollidedWith() && (var9 != this.angler || this.ticksInAir >= 5)) {
                    float var10 = 0.3F;
                    AxisAlignedBB var11 = var9.getEntityBoundingBox().expand(var10, var10, var10);
                    MovingObjectPosition var12 = var11.calculateIntercept(var29, var2);
                    if (var12 != null) {
                        double var13 = var29.squareDistanceTo(var12.hitVec);
                        if (var13 < var6 || var6 == 0.0) {
                            var4 = var9;
                            var6 = var13;
                        }
                    }
                }
            }

            if (var4 != null) {
                var33 = new MovingObjectPosition(var4);
            }

            if (var33 != null) {
                if (var33.entityHit != null) {
                    if (var33.entityHit.attackEntityFrom(DamageSource.causeThrownDamage(this, this.angler), 0.0F)) {
                        this.caughtEntity = var33.entityHit;
                    }
                } else {
                    this.inGround = true;
                }
            }

            if (!this.inGround) {
                this.moveEntity(this.motionX, this.motionY, this.motionZ);
                float var35 = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ);
                this.rotationYaw = (float)(MathHelper.atan2(this.motionX, this.motionZ) * 180.0 / Math.PI);
                this.rotationPitch = (float)(MathHelper.atan2(this.motionY, var35) * 180.0 / Math.PI);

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
                float var36 = 0.92F;
                if (this.onGround || this.isCollidedHorizontally) {
                    var36 = 0.5F;
                }

                byte var37 = 5;
                double var38 = 0.0;

                for (int var39 = 0; var39 < var37; var39++) {
                    AxisAlignedBB var14 = this.getEntityBoundingBox();
                    double var15 = var14.maxY - var14.minY;
                    double var17 = var14.minY + var15 * var39 / var37;
                    double var19 = var14.minY + var15 * (var39 + 1) / var37;
                    AxisAlignedBB var21 = new AxisAlignedBB(
                        var14.minX, var17, var14.minZ, var14.maxX, var19, var14.maxZ
                    );
                    if (this.worldObj.isAABBInMaterial(var21, Material.water)) {
                        var38 += 1.0 / var37;
                    }
                }

                if (!this.worldObj.isRemote && var38 > 0.0) {
                    WorldServer var40 = (WorldServer)this.worldObj;
                    int var42 = 1;
                    BlockPos var43 = new BlockPos(this).up();
                    if (this.rand.nextFloat() < 0.25F && this.worldObj.isRainingAt(var43)) {
                        var42 = 2;
                    }

                    if (this.rand.nextFloat() < 0.5F && !this.worldObj.canSeeSky(var43)) {
                        var42--;
                    }

                    if (this.ticksCatchable > 0) {
                        this.ticksCatchable--;
                        if (this.ticksCatchable <= 0) {
                            this.ticksCaughtDelay = 0;
                            this.ticksCatchableDelay = 0;
                        }
                    } else if (this.ticksCatchableDelay > 0) {
                        this.ticksCatchableDelay -= var42;
                        if (this.ticksCatchableDelay <= 0) {
                            this.motionY -= 0.2F;
                            this.playSound(
                                "random.splash", 0.25F, 1.0F + (this.rand.nextFloat() - this.rand.nextFloat()) * 0.4F
                            );
                            float var16 = MathHelper.floor_double(this.getEntityBoundingBox().minY);
                            var40.spawnParticle(
                                EnumParticleTypes.WATER_BUBBLE,
                                this.posX,
                                var16 + 1.0F,
                                this.posZ,
                                (int)(1.0F + this.width * 20.0F),
                                this.width,
                                0.0,
                                this.width,
                                0.2F
                            );
                            var40.spawnParticle(
                                EnumParticleTypes.WATER_WAKE,
                                this.posX,
                                var16 + 1.0F,
                                this.posZ,
                                (int)(1.0F + this.width * 20.0F),
                                this.width,
                                0.0,
                                this.width,
                                0.2F
                            );
                            this.ticksCatchable = MathHelper.getRandomIntegerInRange(this.rand, 10, 30);
                        } else {
                            this.fishApproachAngle = (float)(this.fishApproachAngle + this.rand.nextGaussian() * 4.0);
                            float var44 = this.fishApproachAngle * (float) (Math.PI / 180.0);
                            float var46 = MathHelper.sin(var44);
                            float var18 = MathHelper.cos(var44);
                            double var49 = this.posX + var46 * this.ticksCatchableDelay * 0.1F;
                            double var51 = MathHelper.floor_double(this.getEntityBoundingBox().minY) + 1.0F;
                            double var23 = this.posZ + var18 * this.ticksCatchableDelay * 0.1F;
                            Block var25 = var40.getBlockState(new BlockPos((int)var49, (int)var51 - 1, (int)var23))
                                .getBlock();
                            if (var25 == Blocks.water || var25 == Blocks.flowing_water) {
                                if (this.rand.nextFloat() < 0.15F) {
                                    var40.spawnParticle(
                                        EnumParticleTypes.WATER_BUBBLE,
                                        var49,
                                        var51 - 0.1F,
                                        var23,
                                        1,
                                        var46,
                                        0.1,
                                        var18,
                                        0.0
                                    );
                                }

                                float var26 = var46 * 0.04F;
                                float var27 = var18 * 0.04F;
                                var40.spawnParticle(
                                    EnumParticleTypes.WATER_WAKE, var49, var51, var23, 0, var27, 0.01, -var26, 1.0
                                );
                                var40.spawnParticle(
                                    EnumParticleTypes.WATER_WAKE, var49, var51, var23, 0, -var27, 0.01, var26, 1.0
                                );
                            }
                        }
                    } else if (this.ticksCaughtDelay > 0) {
                        this.ticksCaughtDelay -= var42;
                        float var45 = 0.15F;
                        if (this.ticksCaughtDelay < 20) {
                            var45 = (float)(var45 + (20 - this.ticksCaughtDelay) * 0.05);
                        } else if (this.ticksCaughtDelay < 40) {
                            var45 = (float)(var45 + (40 - this.ticksCaughtDelay) * 0.02);
                        } else if (this.ticksCaughtDelay < 60) {
                            var45 = (float)(var45 + (60 - this.ticksCaughtDelay) * 0.01);
                        }

                        if (this.rand.nextFloat() < var45) {
                            float var47 = MathHelper.randomFloatClamp(this.rand, 0.0F, 360.0F)
                                * (float) (Math.PI / 180.0);
                            float var48 = MathHelper.randomFloatClamp(this.rand, 25.0F, 60.0F);
                            double var50 = this.posX + MathHelper.sin(var47) * var48 * 0.1F;
                            double var52 = MathHelper.floor_double(this.getEntityBoundingBox().minY) + 1.0F;
                            double var53 = this.posZ + MathHelper.cos(var47) * var48 * 0.1F;
                            Block var54 = var40.getBlockState(new BlockPos((int)var50, (int)var52 - 1, (int)var53))
                                .getBlock();
                            if (var54 == Blocks.water || var54 == Blocks.flowing_water) {
                                var40.spawnParticle(
                                    EnumParticleTypes.WATER_SPLASH,
                                    var50,
                                    var52,
                                    var53,
                                    2 + this.rand.nextInt(2),
                                    0.1F,
                                    0.0,
                                    0.1F,
                                    0.0
                                );
                            }
                        }

                        if (this.ticksCaughtDelay <= 0) {
                            this.fishApproachAngle = MathHelper.randomFloatClamp(this.rand, 0.0F, 360.0F);
                            this.ticksCatchableDelay = MathHelper.getRandomIntegerInRange(this.rand, 20, 80);
                        }
                    } else {
                        this.ticksCaughtDelay = MathHelper.getRandomIntegerInRange(this.rand, 100, 900);
                        this.ticksCaughtDelay = this.ticksCaughtDelay
                            - EnchantmentHelper.getLureModifier(this.angler) * 20 * 5;
                    }

                    if (this.ticksCatchable > 0) {
                        this.motionY = this.motionY
                            - this.rand.nextFloat() * this.rand.nextFloat() * this.rand.nextFloat() * 0.2;
                    }
                }

                double var41 = var38 * 2.0 - 1.0;
                this.motionY += 0.04F * var41;
                if (var38 > 0.0) {
                    var36 = (float)(var36 * 0.9);
                    this.motionY *= 0.8;
                }

                this.motionX *= var36;
                this.motionY *= var36;
                this.motionZ *= var36;
                this.setPosition(this.posX, this.posY, this.posZ);
            }
        }
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        par0.setShort("xTile", (short)this.xTile);
        par0.setShort("yTile", (short)this.yTile);
        par0.setShort("zTile", (short)this.zTile);
        ResourceLocation var2 = Block.blockRegistry.getNameForObject(this.inTile);
        par0.setString("inTile", var2 == null ? "" : var2.toString());
        par0.setByte("shake", (byte)this.shake);
        par0.setByte("inGround", (byte)(this.inGround ? 1 : 0));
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

        this.shake = par0.getByte("shake") & 255;
        this.inGround = par0.getByte("inGround") == 1;
    }

    public int handleHookRetraction() {
        if (this.worldObj.isRemote) {
            return 0;
        }

        byte var1 = 0;
        if (this.caughtEntity != null) {
            double var2 = this.angler.posX - this.posX;
            double var4 = this.angler.posY - this.posY;
            double var6 = this.angler.posZ - this.posZ;
            double var8 = MathHelper.sqrt_double(var2 * var2 + var4 * var4 + var6 * var6);
            double var10 = 0.1;
            this.caughtEntity.motionX += var2 * var10;
            this.caughtEntity.motionY = this.caughtEntity.motionY
                + (var4 * var10 + MathHelper.sqrt_double(var8) * 0.08);
            this.caughtEntity.motionZ += var6 * var10;
            var1 = 3;
        } else if (this.ticksCatchable > 0) {
            EntityItem var13 = new EntityItem(this.worldObj, this.posX, this.posY, this.posZ, this.getFishingResult());
            double var3 = this.angler.posX - this.posX;
            double var5 = this.angler.posY - this.posY;
            double var7 = this.angler.posZ - this.posZ;
            double var9 = MathHelper.sqrt_double(var3 * var3 + var5 * var5 + var7 * var7);
            double var11 = 0.1;
            var13.motionX = var3 * var11;
            var13.motionY = var5 * var11 + MathHelper.sqrt_double(var9) * 0.08;
            var13.motionZ = var7 * var11;
            this.worldObj.spawnEntityInWorld(var13);
            this.angler
                .worldObj
                .spawnEntityInWorld(
                    new EntityXPOrb(
                        this.angler.worldObj,
                        this.angler.posX,
                        this.angler.posY + 0.5,
                        this.angler.posZ + 0.5,
                        this.rand.nextInt(6) + 1
                    )
                );
            var1 = 1;
        }

        if (this.inGround) {
            var1 = 2;
        }

        this.setDead();
        this.angler.fishEntity = null;
        return var1;
    }

    private ItemStack getFishingResult() {
        float var1 = this.worldObj.rand.nextFloat();
        int var2 = EnchantmentHelper.getLuckOfSeaModifier(this.angler);
        int var3 = EnchantmentHelper.getLureModifier(this.angler);
        float var4 = 0.1F - var2 * 0.025F - var3 * 0.01F;
        float var5 = 0.05F + var2 * 0.01F - var3 * 0.01F;
        var4 = MathHelper.clamp_float(var4, 0.0F, 1.0F);
        var5 = MathHelper.clamp_float(var5, 0.0F, 1.0F);
        if (var1 < var4) {
            this.angler.triggerAchievement(StatList.junkFishedStat);
            return WeightedRandom.getRandomItem(this.rand, JUNK).getItemStack(this.rand);
        } else {
            var1 -= var4;
            if (var1 < var5) {
                this.angler.triggerAchievement(StatList.treasureFishedStat);
                return WeightedRandom.getRandomItem(this.rand, TREASURE).getItemStack(this.rand);
            } else {
                float var6 = var1 - var5;
                this.angler.triggerAchievement(StatList.fishCaughtStat);
                return WeightedRandom.getRandomItem(this.rand, FISH).getItemStack(this.rand);
            }
        }
    }

    @Override
    public void setDead() {
        super.setDead();
        if (this.angler != null) {
            this.angler.fishEntity = null;
        }
    }
}
