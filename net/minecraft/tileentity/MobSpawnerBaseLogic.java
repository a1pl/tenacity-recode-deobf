package net.minecraft.tileentity;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.StringUtils;
import net.minecraft.util.WeightedRandom;
import net.minecraft.world.World;

public abstract class MobSpawnerBaseLogic {
    private int spawnDelay = 20;
    private String mobID = "Pig";
    private final List<MobSpawnerBaseLogic.WeightedRandomMinecart> minecartToSpawn = Lists.newArrayList();
    private MobSpawnerBaseLogic.WeightedRandomMinecart randomEntity;
    private double mobRotation;
    private double prevMobRotation;
    private int minSpawnDelay = 200;
    private int maxSpawnDelay = 800;
    private int spawnCount = 4;
    private Entity cachedEntity;
    private int maxNearbyEntities = 6;
    private int activatingRangeFromPlayer = 16;
    private int spawnRange = 4;

    private String getEntityNameToSpawn() {
        if (this.getRandomEntity() == null) {
            if (this.mobID != null && this.mobID.equals("Minecart")) {
                this.mobID = "MinecartRideable";
            }

            return this.mobID;
        } else {
            return this.getRandomEntity().entityType;
        }
    }

    public void setEntityName(String par0) {
        this.mobID = par0;
    }

    private boolean isActivated() {
        BlockPos var1 = this.getSpawnerPosition();
        return this.getSpawnerWorld()
            .isAnyPlayerWithinRangeAt(
                var1.getX() + 0.5, var1.getY() + 0.5, var1.getZ() + 0.5, this.activatingRangeFromPlayer
            );
    }

    public void updateSpawner() {
        if (this.isActivated()) {
            BlockPos var1 = this.getSpawnerPosition();
            if (this.getSpawnerWorld().isRemote) {
                double var2 = var1.getX() + this.getSpawnerWorld().rand.nextFloat();
                double var4 = var1.getY() + this.getSpawnerWorld().rand.nextFloat();
                double var6 = var1.getZ() + this.getSpawnerWorld().rand.nextFloat();
                this.getSpawnerWorld().spawnParticle(EnumParticleTypes.SMOKE_NORMAL, var2, var4, var6, 0.0, 0.0, 0.0);
                this.getSpawnerWorld().spawnParticle(EnumParticleTypes.FLAME, var2, var4, var6, 0.0, 0.0, 0.0);
                if (this.spawnDelay > 0) {
                    this.spawnDelay--;
                }

                this.prevMobRotation = this.mobRotation;
                this.mobRotation = (this.mobRotation + 1000.0F / (this.spawnDelay + 200.0F)) % 360.0;
            } else {
                if (this.spawnDelay == -1) {
                    this.resetTimer();
                }

                if (this.spawnDelay > 0) {
                    this.spawnDelay--;
                    return;
                }

                boolean var13 = false;

                for (int var3 = 0; var3 < this.spawnCount; var3++) {
                    Entity var14 = EntityList.createEntityByName(this.getEntityNameToSpawn(), this.getSpawnerWorld());
                    if (var14 == null) {
                        return;
                    }

                    int var5 = this.getSpawnerWorld()
                        .getEntitiesWithinAABB(
                            var14.getClass(),
                            new AxisAlignedBB(
                                    var1.getX(),
                                    var1.getY(),
                                    var1.getZ(),
                                    var1.getX() + 1,
                                    var1.getY() + 1,
                                    var1.getZ() + 1
                                )
                                .expand(this.spawnRange, this.spawnRange, this.spawnRange)
                        )
                        .size();
                    if (var5 >= this.maxNearbyEntities) {
                        this.resetTimer();
                        return;
                    }

                    double var15 = var1.getX()
                        + (this.getSpawnerWorld().rand.nextDouble() - this.getSpawnerWorld().rand.nextDouble())
                            * this.spawnRange
                        + 0.5;
                    double var8 = var1.getY() + this.getSpawnerWorld().rand.nextInt(3) - 1;
                    double var10 = var1.getZ()
                        + (this.getSpawnerWorld().rand.nextDouble() - this.getSpawnerWorld().rand.nextDouble())
                            * this.spawnRange
                        + 0.5;
                    EntityLiving var12 = var14 instanceof EntityLiving ? (EntityLiving)var14 : null;
                    var14.setLocationAndAngles(
                        var15, var8, var10, this.getSpawnerWorld().rand.nextFloat() * 360.0F, 0.0F
                    );
                    if (var12 == null || var12.getCanSpawnHere() && var12.isNotColliding()) {
                        this.spawnNewEntity(var14, true);
                        this.getSpawnerWorld().playAuxSFX(2004, var1, 0);
                        if (var12 != null) {
                            var12.spawnExplosionParticle();
                        }

                        var13 = true;
                    }
                }

                if (var13) {
                    this.resetTimer();
                }
            }
        }
    }

    private Entity spawnNewEntity(Entity par0, boolean par1) {
        if (this.getRandomEntity() != null) {
            NBTTagCompound var3 = new NBTTagCompound();
            par0.writeToNBTOptional(var3);

            for (String var5 : this.getRandomEntity().nbtData.getKeySet()) {
                NBTBase var6 = this.getRandomEntity().nbtData.getTag(var5);
                var3.setTag(var5, var6.copy());
            }

            par0.readFromNBT(var3);
            if (par0.worldObj != null && par1) {
                par0.worldObj.spawnEntityInWorld(par0);
            }

            Entity var12 = par0;

            while (var3.hasKey("Riding", 10)) {
                NBTTagCompound var11 = var3.getCompoundTag("Riding");
                Entity var13 = EntityList.createEntityByName(var11.getString("id"), par0.worldObj);
                if (var13 != null) {
                    NBTTagCompound var7 = new NBTTagCompound();
                    var13.writeToNBTOptional(var7);

                    for (String var9 : var11.getKeySet()) {
                        NBTBase var10 = var11.getTag(var9);
                        var7.setTag(var9, var10.copy());
                    }

                    var13.readFromNBT(var7);
                    var13.setLocationAndAngles(
                        var12.posX, var12.posY, var12.posZ, var12.rotationYaw, var12.rotationPitch
                    );
                    if (par0.worldObj != null && par1) {
                        par0.worldObj.spawnEntityInWorld(var13);
                    }

                    var12.mountEntity(var13);
                }

                var12 = var13;
                var3 = var11;
            }
        } else if (par0 instanceof EntityLivingBase && par0.worldObj != null && par1) {
            if (par0 instanceof EntityLiving) {
                ((EntityLiving)par0)
                    .onInitialSpawn(par0.worldObj.getDifficultyForLocation(new BlockPos(par0)), (IEntityLivingData)null);
            }

            par0.worldObj.spawnEntityInWorld(par0);
        }

        return par0;
    }

    private void resetTimer() {
        if (this.maxSpawnDelay <= this.minSpawnDelay) {
            this.spawnDelay = this.minSpawnDelay;
        } else {
            int var1 = this.maxSpawnDelay - this.minSpawnDelay;
            this.spawnDelay = this.minSpawnDelay + this.getSpawnerWorld().rand.nextInt(var1);
        }

        if (this.minecartToSpawn.size() > 0) {
            this.setRandomEntity(WeightedRandom.getRandomItem(this.getSpawnerWorld().rand, this.minecartToSpawn));
        }

        this.func_98267_a(1);
    }

    public void readFromNBT(NBTTagCompound par0) {
        this.mobID = par0.getString("EntityId");
        this.spawnDelay = par0.getShort("Delay");
        this.minecartToSpawn.clear();
        if (par0.hasKey("SpawnPotentials", 9)) {
            NBTTagList var2 = par0.getTagList("SpawnPotentials", 10);

            for (int var3 = 0; var3 < var2.tagCount(); var3++) {
                this.minecartToSpawn.add(new MobSpawnerBaseLogic.WeightedRandomMinecart(var2.getCompoundTagAt(var3)));
            }
        }

        if (par0.hasKey("SpawnData", 10)) {
            this.setRandomEntity(
                new MobSpawnerBaseLogic.WeightedRandomMinecart(par0.getCompoundTag("SpawnData"), this.mobID)
            );
        } else {
            this.setRandomEntity((MobSpawnerBaseLogic.WeightedRandomMinecart)null);
        }

        if (par0.hasKey("MinSpawnDelay", 99)) {
            this.minSpawnDelay = par0.getShort("MinSpawnDelay");
            this.maxSpawnDelay = par0.getShort("MaxSpawnDelay");
            this.spawnCount = par0.getShort("SpawnCount");
        }

        if (par0.hasKey("MaxNearbyEntities", 99)) {
            this.maxNearbyEntities = par0.getShort("MaxNearbyEntities");
            this.activatingRangeFromPlayer = par0.getShort("RequiredPlayerRange");
        }

        if (par0.hasKey("SpawnRange", 99)) {
            this.spawnRange = par0.getShort("SpawnRange");
        }

        if (this.getSpawnerWorld() != null) {
            this.cachedEntity = null;
        }
    }

    public void writeToNBT(NBTTagCompound par0) {
        String var2 = this.getEntityNameToSpawn();
        if (!StringUtils.isNullOrEmpty(var2)) {
            par0.setString("EntityId", var2);
            par0.setShort("Delay", (short)this.spawnDelay);
            par0.setShort("MinSpawnDelay", (short)this.minSpawnDelay);
            par0.setShort("MaxSpawnDelay", (short)this.maxSpawnDelay);
            par0.setShort("SpawnCount", (short)this.spawnCount);
            par0.setShort("MaxNearbyEntities", (short)this.maxNearbyEntities);
            par0.setShort("RequiredPlayerRange", (short)this.activatingRangeFromPlayer);
            par0.setShort("SpawnRange", (short)this.spawnRange);
            if (this.getRandomEntity() != null) {
                par0.setTag("SpawnData", this.getRandomEntity().nbtData.copy());
            }

            if (this.getRandomEntity() != null || this.minecartToSpawn.size() > 0) {
                NBTTagList var3 = new NBTTagList();
                if (this.minecartToSpawn.size() > 0) {
                    for (MobSpawnerBaseLogic.WeightedRandomMinecart var5 : this.minecartToSpawn) {
                        var3.appendTag(var5.toNBT());
                    }
                } else {
                    var3.appendTag(this.getRandomEntity().toNBT());
                }

                par0.setTag("SpawnPotentials", var3);
            }
        }
    }

    public Entity func_180612_a(World par0) {
        if (this.cachedEntity == null) {
            Entity var2 = EntityList.createEntityByName(this.getEntityNameToSpawn(), par0);
            if (var2 != null) {
                var2 = this.spawnNewEntity(var2, false);
                this.cachedEntity = var2;
            }
        }

        return this.cachedEntity;
    }

    public boolean setDelayToMin(int par0) {
        if (par0 == 1 && this.getSpawnerWorld().isRemote) {
            this.spawnDelay = this.minSpawnDelay;
            return true;
        } else {
            return false;
        }
    }

    private MobSpawnerBaseLogic.WeightedRandomMinecart getRandomEntity() {
        return this.randomEntity;
    }

    public void setRandomEntity(MobSpawnerBaseLogic.WeightedRandomMinecart par0) {
        this.randomEntity = par0;
    }

    public abstract void func_98267_a(int par0);

    public abstract World getSpawnerWorld();

    public abstract BlockPos getSpawnerPosition();

    public double getMobRotation() {
        return this.mobRotation;
    }

    public double getPrevMobRotation() {
        return this.prevMobRotation;
    }

    public class WeightedRandomMinecart extends WeightedRandom.Item {
        private final NBTTagCompound nbtData;
        private final String entityType;

        public WeightedRandomMinecart(NBTTagCompound par1) {
            this(par1.getCompoundTag("Properties"), par1.getString("Type"), par1.getInteger("Weight"));
        }

        public WeightedRandomMinecart(NBTTagCompound par1, String par2) {
            this(par1, par2, 1);
        }

        private WeightedRandomMinecart(NBTTagCompound par1, String par2, int par3) {
            super(par3);
            if (par2.equals("Minecart")) {
                if (par1 != null) {
                    par2 = EntityMinecart.EnumMinecartType.byNetworkID(par1.getInteger("Type")).getName();
                } else {
                    par2 = "MinecartRideable";
                }
            }

            this.nbtData = par1;
            this.entityType = par2;
        }

        public NBTTagCompound toNBT() {
            NBTTagCompound var1 = new NBTTagCompound();
            var1.setTag("Properties", this.nbtData);
            var1.setString("Type", this.entityType);
            var1.setInteger("Weight", this.itemWeight);
            return var1;
        }
    }
}
