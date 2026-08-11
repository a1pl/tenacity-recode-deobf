package net.minecraft.entity;

import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.entity.ai.attributes.ServersideAttributeMap;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.entity.item.EntityEnderEye;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.entity.item.EntityExpBottle;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.item.EntityFireworkRocket;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.passive.IAnimals;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityEgg;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.entity.projectile.EntityWitherSkull;
import net.minecraft.init.Items;
import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S04PacketEntityEquipment;
import net.minecraft.network.play.server.S0APacketUseBed;
import net.minecraft.network.play.server.S0CPacketSpawnPlayer;
import net.minecraft.network.play.server.S0EPacketSpawnObject;
import net.minecraft.network.play.server.S0FPacketSpawnMob;
import net.minecraft.network.play.server.S10PacketSpawnPainting;
import net.minecraft.network.play.server.S11PacketSpawnExperienceOrb;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S14PacketEntity;
import net.minecraft.network.play.server.S18PacketEntityTeleport;
import net.minecraft.network.play.server.S19PacketEntityHeadLook;
import net.minecraft.network.play.server.S1BPacketEntityAttach;
import net.minecraft.network.play.server.S1CPacketEntityMetadata;
import net.minecraft.network.play.server.S1DPacketEntityEffect;
import net.minecraft.network.play.server.S20PacketEntityProperties;
import net.minecraft.network.play.server.S49PacketUpdateEntityNBT;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.storage.MapData;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EntityTrackerEntry {
    private static final Logger logger = LogManager.getLogger();
    public Entity trackedEntity;
    public int trackingDistanceThreshold;
    public int updateFrequency;
    public int encodedPosX;
    public int encodedPosY;
    public int encodedPosZ;
    public int encodedRotationYaw;
    public int encodedRotationPitch;
    public int lastHeadMotion;
    public double lastTrackedEntityMotionX;
    public double lastTrackedEntityMotionY;
    public double motionZ;
    public int updateCounter;
    private double lastTrackedEntityPosX;
    private double lastTrackedEntityPosY;
    private double lastTrackedEntityPosZ;
    private boolean firstUpdateDone;
    private boolean sendVelocityUpdates;
    private int ticksSinceLastForcedTeleport;
    private Entity field_85178_v;
    private boolean ridingEntity;
    private boolean onGround;
    public boolean playerEntitiesUpdated;
    public Set<EntityPlayerMP> trackingPlayers = Sets.newHashSet();

    public EntityTrackerEntry(Entity par0, int par1, int par2, boolean par3) {
        this.trackedEntity = par0;
        this.trackingDistanceThreshold = par1;
        this.updateFrequency = par2;
        this.sendVelocityUpdates = par3;
        this.encodedPosX = MathHelper.floor_double(par0.posX * 32.0);
        this.encodedPosY = MathHelper.floor_double(par0.posY * 32.0);
        this.encodedPosZ = MathHelper.floor_double(par0.posZ * 32.0);
        this.encodedRotationYaw = MathHelper.floor_float(par0.rotationYaw * 256.0F / 360.0F);
        this.encodedRotationPitch = MathHelper.floor_float(par0.rotationPitch * 256.0F / 360.0F);
        this.lastHeadMotion = MathHelper.floor_float(par0.getRotationYawHead() * 256.0F / 360.0F);
        this.onGround = par0.onGround;
    }

    @Override
    public boolean equals(Object par0) {
        return par0 instanceof EntityTrackerEntry
            ? ((EntityTrackerEntry)par0).trackedEntity.getEntityId() == this.trackedEntity.getEntityId()
            : false;
    }

    @Override
    public int hashCode() {
        return this.trackedEntity.getEntityId();
    }

    public void updatePlayerList(List<EntityPlayer> par0) {
        this.playerEntitiesUpdated = false;
        if (!this.firstUpdateDone
            || this.trackedEntity
                    .getDistanceSq(this.lastTrackedEntityPosX, this.lastTrackedEntityPosY, this.lastTrackedEntityPosZ)
                > 16.0) {
            this.lastTrackedEntityPosX = this.trackedEntity.posX;
            this.lastTrackedEntityPosY = this.trackedEntity.posY;
            this.lastTrackedEntityPosZ = this.trackedEntity.posZ;
            this.firstUpdateDone = true;
            this.playerEntitiesUpdated = true;
            this.updatePlayerEntities(par0);
        }

        if (this.field_85178_v != this.trackedEntity.ridingEntity
            || this.trackedEntity.ridingEntity != null && this.updateCounter % 60 == 0) {
            this.field_85178_v = this.trackedEntity.ridingEntity;
            this.sendPacketToTrackedPlayers(
                new S1BPacketEntityAttach(0, this.trackedEntity, this.trackedEntity.ridingEntity)
            );
        }

        if (this.trackedEntity instanceof EntityItemFrame && this.updateCounter % 10 == 0) {
            EntityItemFrame var2 = (EntityItemFrame)this.trackedEntity;
            ItemStack var3 = var2.getDisplayedItem();
            if (var3 != null && var3.getItem() instanceof ItemMap) {
                MapData var4 = Items.filled_map.getMapData(var3, this.trackedEntity.worldObj);

                for (EntityPlayer var6 : par0) {
                    EntityPlayerMP var7 = (EntityPlayerMP)var6;
                    var4.updateVisiblePlayers(var7, var3);
                    Packet var8 = Items.filled_map.createMapDataPacket(var3, this.trackedEntity.worldObj, var7);
                    if (var8 != null) {
                        var7.playerNetServerHandler.sendPacket(var8);
                    }
                }
            }

            this.sendMetadataToAllAssociatedPlayers();
        }

        if (this.updateCounter % this.updateFrequency == 0
            || this.trackedEntity.isAirBorne
            || this.trackedEntity.getDataWatcher().hasObjectChanged()) {
            if (this.trackedEntity.ridingEntity == null) {
                this.ticksSinceLastForcedTeleport++;
                int var24 = MathHelper.floor_double(this.trackedEntity.posX * 32.0);
                int var27 = MathHelper.floor_double(this.trackedEntity.posY * 32.0);
                int var29 = MathHelper.floor_double(this.trackedEntity.posZ * 32.0);
                int var30 = MathHelper.floor_float(this.trackedEntity.rotationYaw * 256.0F / 360.0F);
                int var31 = MathHelper.floor_float(this.trackedEntity.rotationPitch * 256.0F / 360.0F);
                int var32 = var24 - this.encodedPosX;
                int var33 = var27 - this.encodedPosY;
                int var9 = var29 - this.encodedPosZ;
                Packet var10 = null;
                boolean var11 = Math.abs(var32) >= 4
                    || Math.abs(var33) >= 4
                    || Math.abs(var9) >= 4
                    || this.updateCounter % 60 == 0;
                boolean var12 = Math.abs(var30 - this.encodedRotationYaw) >= 4
                    || Math.abs(var31 - this.encodedRotationPitch) >= 4;
                if (this.updateCounter > 0 || this.trackedEntity instanceof EntityArrow) {
                    if (var32 >= -128
                        && var32 < 128
                        && var33 >= -128
                        && var33 < 128
                        && var9 >= -128
                        && var9 < 128
                        && this.ticksSinceLastForcedTeleport <= 400
                        && !this.ridingEntity
                        && this.onGround == this.trackedEntity.onGround) {
                        if ((!var11 || !var12) && !(this.trackedEntity instanceof EntityArrow)) {
                            if (var11) {
                                var10 = new S14PacketEntity.S15PacketEntityRelMove(
                                    this.trackedEntity.getEntityId(),
                                    (byte)var32,
                                    (byte)var33,
                                    (byte)var9,
                                    this.trackedEntity.onGround
                                );
                            } else if (var12) {
                                var10 = new S14PacketEntity.S16PacketEntityLook(
                                    this.trackedEntity.getEntityId(),
                                    (byte)var30,
                                    (byte)var31,
                                    this.trackedEntity.onGround
                                );
                            }
                        } else {
                            var10 = new S14PacketEntity.S17PacketEntityLookMove(
                                this.trackedEntity.getEntityId(),
                                (byte)var32,
                                (byte)var33,
                                (byte)var9,
                                (byte)var30,
                                (byte)var31,
                                this.trackedEntity.onGround
                            );
                        }
                    } else {
                        this.onGround = this.trackedEntity.onGround;
                        this.ticksSinceLastForcedTeleport = 0;
                        var10 = new S18PacketEntityTeleport(
                            this.trackedEntity.getEntityId(),
                            var24,
                            var27,
                            var29,
                            (byte)var30,
                            (byte)var31,
                            this.trackedEntity.onGround
                        );
                    }
                }

                if (this.sendVelocityUpdates) {
                    double var13 = this.trackedEntity.motionX - this.lastTrackedEntityMotionX;
                    double var15 = this.trackedEntity.motionY - this.lastTrackedEntityMotionY;
                    double var17 = this.trackedEntity.motionZ - this.motionZ;
                    double var19 = 0.02;
                    double var21 = var13 * var13 + var15 * var15 + var17 * var17;
                    if (var21 > var19 * var19
                        || var21 > 0.0
                            && this.trackedEntity.motionX == 0.0
                            && this.trackedEntity.motionY == 0.0
                            && this.trackedEntity.motionZ == 0.0) {
                        this.lastTrackedEntityMotionX = this.trackedEntity.motionX;
                        this.lastTrackedEntityMotionY = this.trackedEntity.motionY;
                        this.motionZ = this.trackedEntity.motionZ;
                        this.sendPacketToTrackedPlayers(
                            new S12PacketEntityVelocity(
                                this.trackedEntity.getEntityId(),
                                this.lastTrackedEntityMotionX,
                                this.lastTrackedEntityMotionY,
                                this.motionZ
                            )
                        );
                    }
                }

                if (var10 != null) {
                    this.sendPacketToTrackedPlayers(var10);
                }

                this.sendMetadataToAllAssociatedPlayers();
                if (var11) {
                    this.encodedPosX = var24;
                    this.encodedPosY = var27;
                    this.encodedPosZ = var29;
                }

                if (var12) {
                    this.encodedRotationYaw = var30;
                    this.encodedRotationPitch = var31;
                }

                this.ridingEntity = false;
            } else {
                int var23 = MathHelper.floor_float(this.trackedEntity.rotationYaw * 256.0F / 360.0F);
                int var26 = MathHelper.floor_float(this.trackedEntity.rotationPitch * 256.0F / 360.0F);
                boolean var28 = Math.abs(var23 - this.encodedRotationYaw) >= 4
                    || Math.abs(var26 - this.encodedRotationPitch) >= 4;
                if (var28) {
                    this.sendPacketToTrackedPlayers(
                        new S14PacketEntity.S16PacketEntityLook(
                            this.trackedEntity.getEntityId(), (byte)var23, (byte)var26, this.trackedEntity.onGround
                        )
                    );
                    this.encodedRotationYaw = var23;
                    this.encodedRotationPitch = var26;
                }

                this.encodedPosX = MathHelper.floor_double(this.trackedEntity.posX * 32.0);
                this.encodedPosY = MathHelper.floor_double(this.trackedEntity.posY * 32.0);
                this.encodedPosZ = MathHelper.floor_double(this.trackedEntity.posZ * 32.0);
                this.sendMetadataToAllAssociatedPlayers();
                this.ridingEntity = true;
            }

            int var25 = MathHelper.floor_float(this.trackedEntity.getRotationYawHead() * 256.0F / 360.0F);
            if (Math.abs(var25 - this.lastHeadMotion) >= 4) {
                this.sendPacketToTrackedPlayers(new S19PacketEntityHeadLook(this.trackedEntity, (byte)var25));
                this.lastHeadMotion = var25;
            }

            this.trackedEntity.isAirBorne = false;
        }

        this.updateCounter++;
        if (this.trackedEntity.velocityChanged) {
            this.func_151261_b(new S12PacketEntityVelocity(this.trackedEntity));
            this.trackedEntity.velocityChanged = false;
        }
    }

    private void sendMetadataToAllAssociatedPlayers() {
        DataWatcher var1 = this.trackedEntity.getDataWatcher();
        if (var1.hasObjectChanged()) {
            this.func_151261_b(new S1CPacketEntityMetadata(this.trackedEntity.getEntityId(), var1, false));
        }

        if (this.trackedEntity instanceof EntityLivingBase) {
            ServersideAttributeMap var2 = (ServersideAttributeMap)((EntityLivingBase)this.trackedEntity)
                .getAttributeMap();
            Set var3 = var2.getAttributeInstanceSet();
            if (!var3.isEmpty()) {
                this.func_151261_b(new S20PacketEntityProperties(this.trackedEntity.getEntityId(), var3));
            }

            var3.clear();
        }
    }

    public void sendPacketToTrackedPlayers(Packet par0) {
        for (EntityPlayerMP var3 : this.trackingPlayers) {
            var3.playerNetServerHandler.sendPacket(par0);
        }
    }

    public void func_151261_b(Packet par0) {
        this.sendPacketToTrackedPlayers(par0);
        if (this.trackedEntity instanceof EntityPlayerMP) {
            ((EntityPlayerMP)this.trackedEntity).playerNetServerHandler.sendPacket(par0);
        }
    }

    public void sendDestroyEntityPacketToTrackedPlayers() {
        for (EntityPlayerMP var2 : this.trackingPlayers) {
            var2.removeEntity(this.trackedEntity);
        }
    }

    public void removeFromTrackedPlayers(EntityPlayerMP par0) {
        if (this.trackingPlayers.contains(par0)) {
            par0.removeEntity(this.trackedEntity);
            this.trackingPlayers.remove(par0);
        }
    }

    public void updatePlayerEntity(EntityPlayerMP par0) {
        if (par0 != this.trackedEntity) {
            if (this.func_180233_c(par0)) {
                if (!this.trackingPlayers.contains(par0)
                    && (this.isPlayerWatchingThisChunk(par0) || this.trackedEntity.forceSpawn)) {
                    this.trackingPlayers.add(par0);
                    Packet var2 = this.createSpawnPacket();
                    par0.playerNetServerHandler.sendPacket(var2);
                    if (!this.trackedEntity.getDataWatcher().getIsBlank()) {
                        par0.playerNetServerHandler
                            .sendPacket(
                                new S1CPacketEntityMetadata(
                                    this.trackedEntity.getEntityId(), this.trackedEntity.getDataWatcher(), true
                                )
                            );
                    }

                    NBTTagCompound var3 = this.trackedEntity.getNBTTagCompound();
                    if (var3 != null) {
                        par0.playerNetServerHandler
                            .sendPacket(new S49PacketUpdateEntityNBT(this.trackedEntity.getEntityId(), var3));
                    }

                    if (this.trackedEntity instanceof EntityLivingBase) {
                        ServersideAttributeMap var4 = (ServersideAttributeMap)((EntityLivingBase)this.trackedEntity)
                            .getAttributeMap();
                        Collection var5 = var4.getWatchedAttributes();
                        if (!var5.isEmpty()) {
                            par0.playerNetServerHandler
                                .sendPacket(new S20PacketEntityProperties(this.trackedEntity.getEntityId(), var5));
                        }
                    }

                    this.lastTrackedEntityMotionX = this.trackedEntity.motionX;
                    this.lastTrackedEntityMotionY = this.trackedEntity.motionY;
                    this.motionZ = this.trackedEntity.motionZ;
                    if (this.sendVelocityUpdates && !(var2 instanceof S0FPacketSpawnMob)) {
                        par0.playerNetServerHandler
                            .sendPacket(
                                new S12PacketEntityVelocity(
                                    this.trackedEntity.getEntityId(),
                                    this.trackedEntity.motionX,
                                    this.trackedEntity.motionY,
                                    this.trackedEntity.motionZ
                                )
                            );
                    }

                    if (this.trackedEntity.ridingEntity != null) {
                        par0.playerNetServerHandler
                            .sendPacket(
                                new S1BPacketEntityAttach(0, this.trackedEntity, this.trackedEntity.ridingEntity)
                            );
                    }

                    if (this.trackedEntity instanceof EntityLiving
                        && ((EntityLiving)this.trackedEntity).getLeashedToEntity() != null) {
                        par0.playerNetServerHandler
                            .sendPacket(
                                new S1BPacketEntityAttach(
                                    1, this.trackedEntity, ((EntityLiving)this.trackedEntity).getLeashedToEntity()
                                )
                            );
                    }

                    if (this.trackedEntity instanceof EntityLivingBase) {
                        for (int var7 = 0; var7 < 5; var7++) {
                            ItemStack var10 = ((EntityLivingBase)this.trackedEntity).getEquipmentInSlot(var7);
                            if (var10 != null) {
                                par0.playerNetServerHandler
                                    .sendPacket(
                                        new S04PacketEntityEquipment(this.trackedEntity.getEntityId(), var7, var10)
                                    );
                            }
                        }
                    }

                    if (this.trackedEntity instanceof EntityPlayer) {
                        EntityPlayer var8 = (EntityPlayer)this.trackedEntity;
                        if (var8.isPlayerSleeping()) {
                            par0.playerNetServerHandler
                                .sendPacket(new S0APacketUseBed(var8, new BlockPos(this.trackedEntity)));
                        }
                    }

                    if (this.trackedEntity instanceof EntityLivingBase) {
                        EntityLivingBase var9 = (EntityLivingBase)this.trackedEntity;

                        for (PotionEffect var6 : var9.getActivePotionEffects()) {
                            par0.playerNetServerHandler
                                .sendPacket(new S1DPacketEntityEffect(this.trackedEntity.getEntityId(), var6));
                        }
                    }
                }
            } else if (this.trackingPlayers.contains(par0)) {
                this.trackingPlayers.remove(par0);
                par0.removeEntity(this.trackedEntity);
            }
        }
    }

    public boolean func_180233_c(EntityPlayerMP par0) {
        double var2 = par0.posX - this.encodedPosX / 32;
        double var4 = par0.posZ - this.encodedPosZ / 32;
        return var2 >= -this.trackingDistanceThreshold
            && var2 <= this.trackingDistanceThreshold
            && var4 >= -this.trackingDistanceThreshold
            && var4 <= this.trackingDistanceThreshold
            && this.trackedEntity.isSpectatedByPlayer(par0);
    }

    private boolean isPlayerWatchingThisChunk(EntityPlayerMP par0) {
        return par0.getServerForPlayer()
            .getPlayerManager()
            .isPlayerWatchingChunk(par0, this.trackedEntity.chunkCoordX, this.trackedEntity.chunkCoordZ);
    }

    public void updatePlayerEntities(List<EntityPlayer> par0) {
        for (int var2 = 0; var2 < par0.size(); var2++) {
            this.updatePlayerEntity((EntityPlayerMP)par0.get(var2));
        }
    }

    private Packet createSpawnPacket() {
        if (this.trackedEntity.isDead) {
            logger.warn("Fetching addPacket for removed entity");
        }

        if (this.trackedEntity instanceof EntityItem) {
            return new S0EPacketSpawnObject(this.trackedEntity, 2, 1);
        }

        if (this.trackedEntity instanceof EntityPlayerMP) {
            return new S0CPacketSpawnPlayer((EntityPlayer)this.trackedEntity);
        }

        if (this.trackedEntity instanceof EntityMinecart) {
            EntityMinecart var9 = (EntityMinecart)this.trackedEntity;
            return new S0EPacketSpawnObject(this.trackedEntity, 10, var9.getMinecartType().getNetworkID());
        }

        if (this.trackedEntity instanceof EntityBoat) {
            return new S0EPacketSpawnObject(this.trackedEntity, 1);
        }

        if (this.trackedEntity instanceof IAnimals) {
            this.lastHeadMotion = MathHelper.floor_float(this.trackedEntity.getRotationYawHead() * 256.0F / 360.0F);
            return new S0FPacketSpawnMob((EntityLivingBase)this.trackedEntity);
        }

        if (this.trackedEntity instanceof EntityFishHook) {
            EntityPlayer var8 = ((EntityFishHook)this.trackedEntity).angler;
            return new S0EPacketSpawnObject(
                this.trackedEntity, 90, var8 != null ? var8.getEntityId() : this.trackedEntity.getEntityId()
            );
        }

        if (this.trackedEntity instanceof EntityArrow) {
            Entity var7 = ((EntityArrow)this.trackedEntity).shootingEntity;
            return new S0EPacketSpawnObject(
                this.trackedEntity, 60, var7 != null ? var7.getEntityId() : this.trackedEntity.getEntityId()
            );
        }

        if (this.trackedEntity instanceof EntitySnowball) {
            return new S0EPacketSpawnObject(this.trackedEntity, 61);
        }

        if (this.trackedEntity instanceof EntityPotion) {
            return new S0EPacketSpawnObject(
                this.trackedEntity, 73, ((EntityPotion)this.trackedEntity).getPotionDamage()
            );
        }

        if (this.trackedEntity instanceof EntityExpBottle) {
            return new S0EPacketSpawnObject(this.trackedEntity, 75);
        }

        if (this.trackedEntity instanceof EntityEnderPearl) {
            return new S0EPacketSpawnObject(this.trackedEntity, 65);
        }

        if (this.trackedEntity instanceof EntityEnderEye) {
            return new S0EPacketSpawnObject(this.trackedEntity, 72);
        }

        if (this.trackedEntity instanceof EntityFireworkRocket) {
            return new S0EPacketSpawnObject(this.trackedEntity, 76);
        }

        if (this.trackedEntity instanceof EntityFireball) {
            EntityFireball var6 = (EntityFireball)this.trackedEntity;
            S0EPacketSpawnObject var11 = null;
            byte var14 = 63;
            if (this.trackedEntity instanceof EntitySmallFireball) {
                var14 = 64;
            } else if (this.trackedEntity instanceof EntityWitherSkull) {
                var14 = 66;
            }

            if (var6.shootingEntity != null) {
                var11 = new S0EPacketSpawnObject(
                    this.trackedEntity, var14, ((EntityFireball)this.trackedEntity).shootingEntity.getEntityId()
                );
            } else {
                var11 = new S0EPacketSpawnObject(this.trackedEntity, var14, 0);
            }

            var11.setSpeedX((int)(var6.accelerationX * 8000.0));
            var11.setSpeedY((int)(var6.accelerationY * 8000.0));
            var11.setSpeedZ((int)(var6.accelerationZ * 8000.0));
            return var11;
        } else if (this.trackedEntity instanceof EntityEgg) {
            return new S0EPacketSpawnObject(this.trackedEntity, 62);
        } else if (this.trackedEntity instanceof EntityTNTPrimed) {
            return new S0EPacketSpawnObject(this.trackedEntity, 50);
        } else if (this.trackedEntity instanceof EntityEnderCrystal) {
            return new S0EPacketSpawnObject(this.trackedEntity, 51);
        } else if (this.trackedEntity instanceof EntityFallingBlock) {
            EntityFallingBlock var5 = (EntityFallingBlock)this.trackedEntity;
            return new S0EPacketSpawnObject(this.trackedEntity, 70, Block.getStateId(var5.getBlock()));
        } else if (this.trackedEntity instanceof EntityArmorStand) {
            return new S0EPacketSpawnObject(this.trackedEntity, 78);
        } else if (this.trackedEntity instanceof EntityPainting) {
            return new S10PacketSpawnPainting((EntityPainting)this.trackedEntity);
        } else if (this.trackedEntity instanceof EntityItemFrame) {
            EntityItemFrame var4 = (EntityItemFrame)this.trackedEntity;
            S0EPacketSpawnObject var10 = new S0EPacketSpawnObject(
                this.trackedEntity, 71, var4.facingDirection.getHorizontalIndex()
            );
            BlockPos var13 = var4.getHangingPosition();
            var10.setX(MathHelper.floor_float(var13.getX() * 32));
            var10.setY(MathHelper.floor_float(var13.getY() * 32));
            var10.setZ(MathHelper.floor_float(var13.getZ() * 32));
            return var10;
        } else if (this.trackedEntity instanceof EntityLeashKnot) {
            EntityLeashKnot var1 = (EntityLeashKnot)this.trackedEntity;
            S0EPacketSpawnObject var2 = new S0EPacketSpawnObject(this.trackedEntity, 77);
            BlockPos var3 = var1.getHangingPosition();
            var2.setX(MathHelper.floor_float(var3.getX() * 32));
            var2.setY(MathHelper.floor_float(var3.getY() * 32));
            var2.setZ(MathHelper.floor_float(var3.getZ() * 32));
            return var2;
        } else if (this.trackedEntity instanceof EntityXPOrb) {
            return new S11PacketSpawnExperienceOrb((EntityXPOrb)this.trackedEntity);
        } else {
            throw new IllegalArgumentException("Don't know how to add " + this.trackedEntity.getClass() + "!");
        }
    }

    public void removeTrackedPlayerSymmetric(EntityPlayerMP par0) {
        if (this.trackingPlayers.contains(par0)) {
            this.trackingPlayers.remove(par0);
            par0.removeEntity(this.trackedEntity);
        }
    }
}
