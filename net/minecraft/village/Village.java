package net.minecraft.village;

import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.PlayerProfileCache;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class Village {
    private World worldObj;
    private final List<VillageDoorInfo> villageDoorInfoList = Lists.newArrayList();
    private BlockPos centerHelper = BlockPos.ORIGIN;
    private BlockPos center = BlockPos.ORIGIN;
    private int villageRadius;
    private int lastAddDoorTimestamp;
    private int tickCounter;
    private int numVillagers;
    private int noBreedTicks;
    private TreeMap<String, Integer> playerReputation = new TreeMap<>();
    private List<Village.VillageAggressor> villageAgressors = Lists.newArrayList();
    private int numIronGolems;

    public Village() {
    }

    public Village(World par0) {
        this.worldObj = par0;
    }

    public void setWorld(World par0) {
        this.worldObj = par0;
    }

    public void tick(int par0) {
        this.tickCounter = par0;
        this.removeDeadAndOutOfRangeDoors();
        this.removeDeadAndOldAgressors();
        if (par0 % 20 == 0) {
            this.updateNumVillagers();
        }

        if (par0 % 30 == 0) {
            this.updateNumIronGolems();
        }

        int var2 = this.numVillagers / 10;
        if (this.numIronGolems < var2 && this.villageDoorInfoList.size() > 20 && this.worldObj.rand.nextInt(7000) == 0) {
            Vec3 var3 = this.func_179862_a(this.center, 2, 4, 2);
            if (var3 != null) {
                EntityIronGolem var4 = new EntityIronGolem(this.worldObj);
                var4.setPosition(var3.xCoord, var3.yCoord, var3.zCoord);
                this.worldObj.spawnEntityInWorld(var4);
                this.numIronGolems++;
            }
        }
    }

    private Vec3 func_179862_a(BlockPos par0, int par1, int par2, int par3) {
        for (int var5 = 0; var5 < 10; var5++) {
            BlockPos var6 = par0.add(
                this.worldObj.rand.nextInt(16) - 8,
                this.worldObj.rand.nextInt(6) - 3,
                this.worldObj.rand.nextInt(16) - 8
            );
            if (this.func_179866_a(var6) && this.func_179861_a(new BlockPos(par1, par2, par3), var6)) {
                return new Vec3(var6.getX(), var6.getY(), var6.getZ());
            }
        }

        return null;
    }

    private boolean func_179861_a(BlockPos par0, BlockPos par1) {
        if (!World.doesBlockHaveSolidTopSurface(this.worldObj, par1.down())) {
            return false;
        }

        int var3 = par1.getX() - par0.getX() / 2;
        int var4 = par1.getZ() - par0.getZ() / 2;

        for (int var5 = var3; var5 < var3 + par0.getX(); var5++) {
            for (int var6 = par1.getY(); var6 < par1.getY() + par0.getY(); var6++) {
                for (int var7 = var4; var7 < var4 + par0.getZ(); var7++) {
                    if (this.worldObj.getBlockState(new BlockPos(var5, var6, var7)).getBlock().isNormalCube()) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    private void updateNumIronGolems() {
        List var1 = this.worldObj
            .getEntitiesWithinAABB(
                EntityIronGolem.class,
                new AxisAlignedBB(
                    this.center.getX() - this.villageRadius,
                    this.center.getY() - 4,
                    this.center.getZ() - this.villageRadius,
                    this.center.getX() + this.villageRadius,
                    this.center.getY() + 4,
                    this.center.getZ() + this.villageRadius
                )
            );
        this.numIronGolems = var1.size();
    }

    private void updateNumVillagers() {
        List var1 = this.worldObj
            .getEntitiesWithinAABB(
                EntityVillager.class,
                new AxisAlignedBB(
                    this.center.getX() - this.villageRadius,
                    this.center.getY() - 4,
                    this.center.getZ() - this.villageRadius,
                    this.center.getX() + this.villageRadius,
                    this.center.getY() + 4,
                    this.center.getZ() + this.villageRadius
                )
            );
        this.numVillagers = var1.size();
        if (this.numVillagers == 0) {
            this.playerReputation.clear();
        }
    }

    public BlockPos getCenter() {
        return this.center;
    }

    public int getVillageRadius() {
        return this.villageRadius;
    }

    public int getNumVillageDoors() {
        return this.villageDoorInfoList.size();
    }

    public int getTicksSinceLastDoorAdding() {
        return this.tickCounter - this.lastAddDoorTimestamp;
    }

    public int getNumVillagers() {
        return this.numVillagers;
    }

    public boolean func_179866_a(BlockPos par0) {
        return this.center.distanceSq(par0) < this.villageRadius * this.villageRadius;
    }

    public List<VillageDoorInfo> getVillageDoorInfoList() {
        return this.villageDoorInfoList;
    }

    public VillageDoorInfo getNearestDoor(BlockPos par0) {
        VillageDoorInfo var2 = null;
        int var3 = Integer.MAX_VALUE;

        for (VillageDoorInfo var5 : this.villageDoorInfoList) {
            int var6 = var5.getDistanceToDoorBlockSq(par0);
            if (var6 < var3) {
                var2 = var5;
                var3 = var6;
            }
        }

        return var2;
    }

    public VillageDoorInfo getDoorInfo(BlockPos par0) {
        VillageDoorInfo var2 = null;
        int var3 = Integer.MAX_VALUE;

        for (VillageDoorInfo var5 : this.villageDoorInfoList) {
            int var6 = var5.getDistanceToDoorBlockSq(par0);
            if (var6 > 256) {
                var6 *= 1000;
            } else {
                var6 = var5.getDoorOpeningRestrictionCounter();
            }

            if (var6 < var3) {
                var2 = var5;
                var3 = var6;
            }
        }

        return var2;
    }

    public VillageDoorInfo getExistedDoor(BlockPos par0) {
        if (this.center.distanceSq(par0) > this.villageRadius * this.villageRadius) {
            return null;
        }

        for (VillageDoorInfo var3 : this.villageDoorInfoList) {
            if (var3.getDoorBlockPos().getX() == par0.getX()
                && var3.getDoorBlockPos().getZ() == par0.getZ()
                && Math.abs(var3.getDoorBlockPos().getY() - par0.getY()) <= 1) {
                return var3;
            }
        }

        return null;
    }

    public void addVillageDoorInfo(VillageDoorInfo par0) {
        this.villageDoorInfoList.add(par0);
        this.centerHelper = this.centerHelper.add(par0.getDoorBlockPos());
        this.updateVillageRadiusAndCenter();
        this.lastAddDoorTimestamp = par0.getInsidePosY();
    }

    public boolean isAnnihilated() {
        return this.villageDoorInfoList.isEmpty();
    }

    public void addOrRenewAgressor(EntityLivingBase par0) {
        for (Village.VillageAggressor var3 : this.villageAgressors) {
            if (var3.agressor == par0) {
                var3.agressionTime = this.tickCounter;
                return;
            }
        }

        this.villageAgressors.add(new Village.VillageAggressor(par0, this.tickCounter));
    }

    public EntityLivingBase findNearestVillageAggressor(EntityLivingBase par0) {
        double var2 = Double.MAX_VALUE;
        Village.VillageAggressor var4 = null;

        for (int var5 = 0; var5 < this.villageAgressors.size(); var5++) {
            Village.VillageAggressor var6 = this.villageAgressors.get(var5);
            double var7 = var6.agressor.getDistanceSqToEntity(par0);
            if (var7 <= var2) {
                var4 = var6;
                var2 = var7;
            }
        }

        return var4 != null ? var4.agressor : null;
    }

    public EntityPlayer getNearestTargetPlayer(EntityLivingBase par0) {
        double var2 = Double.MAX_VALUE;
        EntityPlayer var4 = null;

        for (String var6 : this.playerReputation.keySet()) {
            if (this.isPlayerReputationTooLow(var6)) {
                EntityPlayer var7 = this.worldObj.getPlayerEntityByName(var6);
                if (var7 != null) {
                    double var8 = var7.getDistanceSqToEntity(par0);
                    if (var8 <= var2) {
                        var4 = var7;
                        var2 = var8;
                    }
                }
            }
        }

        return var4;
    }

    private void removeDeadAndOldAgressors() {
        Iterator var1 = this.villageAgressors.iterator();

        while (var1.hasNext()) {
            Village.VillageAggressor var2 = (Village.VillageAggressor)var1.next();
            if (!var2.agressor.isEntityAlive() || Math.abs(this.tickCounter - var2.agressionTime) > 300) {
                var1.remove();
            }
        }
    }

    private void removeDeadAndOutOfRangeDoors() {
        boolean var1 = false;
        boolean var2 = this.worldObj.rand.nextInt(50) == 0;
        Iterator var3 = this.villageDoorInfoList.iterator();

        while (var3.hasNext()) {
            VillageDoorInfo var4 = (VillageDoorInfo)var3.next();
            if (var2) {
                var4.resetDoorOpeningRestrictionCounter();
            }

            if (!this.isWoodDoor(var4.getDoorBlockPos()) || Math.abs(this.tickCounter - var4.getInsidePosY()) > 1200) {
                this.centerHelper = this.centerHelper.subtract(var4.getDoorBlockPos());
                var1 = true;
                var4.setIsDetachedFromVillageFlag(true);
                var3.remove();
            }
        }

        if (var1) {
            this.updateVillageRadiusAndCenter();
        }
    }

    private boolean isWoodDoor(BlockPos par0) {
        Block var2 = this.worldObj.getBlockState(par0).getBlock();
        return var2 instanceof BlockDoor ? var2.getMaterial() == Material.wood : false;
    }

    private void updateVillageRadiusAndCenter() {
        int var1 = this.villageDoorInfoList.size();
        if (var1 == 0) {
            this.center = new BlockPos(0, 0, 0);
            this.villageRadius = 0;
        } else {
            this.center = new BlockPos(
                this.centerHelper.getX() / var1, this.centerHelper.getY() / var1, this.centerHelper.getZ() / var1
            );
            int var2 = 0;

            for (VillageDoorInfo var4 : this.villageDoorInfoList) {
                var2 = Math.max(var4.getDistanceToDoorBlockSq(this.center), var2);
            }

            this.villageRadius = Math.max(32, (int)Math.sqrt(var2) + 1);
        }
    }

    public int getReputationForPlayer(String par0) {
        Integer var2 = this.playerReputation.get(par0);
        return var2 != null ? var2 : 0;
    }

    public int setReputationForPlayer(String par0, int par1) {
        int var3 = this.getReputationForPlayer(par0);
        int var4 = MathHelper.clamp_int(var3 + par1, -30, 10);
        this.playerReputation.put(par0, var4);
        return var4;
    }

    public boolean isPlayerReputationTooLow(String par0) {
        return this.getReputationForPlayer(par0) <= -15;
    }

    public void readVillageDataFromNBT(NBTTagCompound par0) {
        this.numVillagers = par0.getInteger("PopSize");
        this.villageRadius = par0.getInteger("Radius");
        this.numIronGolems = par0.getInteger("Golems");
        this.lastAddDoorTimestamp = par0.getInteger("Stable");
        this.tickCounter = par0.getInteger("Tick");
        this.noBreedTicks = par0.getInteger("MTick");
        this.center = new BlockPos(par0.getInteger("CX"), par0.getInteger("CY"), par0.getInteger("CZ"));
        this.centerHelper = new BlockPos(par0.getInteger("ACX"), par0.getInteger("ACY"), par0.getInteger("ACZ"));
        NBTTagList var2 = par0.getTagList("Doors", 10);

        for (int var3 = 0; var3 < var2.tagCount(); var3++) {
            NBTTagCompound var4 = var2.getCompoundTagAt(var3);
            VillageDoorInfo var5 = new VillageDoorInfo(
                new BlockPos(var4.getInteger("X"), var4.getInteger("Y"), var4.getInteger("Z")),
                var4.getInteger("IDX"),
                var4.getInteger("IDZ"),
                var4.getInteger("TS")
            );
            this.villageDoorInfoList.add(var5);
        }

        NBTTagList var8 = par0.getTagList("Players", 10);

        for (int var9 = 0; var9 < var8.tagCount(); var9++) {
            NBTTagCompound var10 = var8.getCompoundTagAt(var9);
            if (var10.hasKey("UUID")) {
                PlayerProfileCache var6 = MinecraftServer.getServer().getPlayerProfileCache();
                GameProfile var7 = var6.getProfileByUUID(UUID.fromString(var10.getString("UUID")));
                if (var7 != null) {
                    this.playerReputation.put(var7.getName(), var10.getInteger("S"));
                }
            } else {
                this.playerReputation.put(var10.getString("Name"), var10.getInteger("S"));
            }
        }
    }

    public void writeVillageDataToNBT(NBTTagCompound par0) {
        par0.setInteger("PopSize", this.numVillagers);
        par0.setInteger("Radius", this.villageRadius);
        par0.setInteger("Golems", this.numIronGolems);
        par0.setInteger("Stable", this.lastAddDoorTimestamp);
        par0.setInteger("Tick", this.tickCounter);
        par0.setInteger("MTick", this.noBreedTicks);
        par0.setInteger("CX", this.center.getX());
        par0.setInteger("CY", this.center.getY());
        par0.setInteger("CZ", this.center.getZ());
        par0.setInteger("ACX", this.centerHelper.getX());
        par0.setInteger("ACY", this.centerHelper.getY());
        par0.setInteger("ACZ", this.centerHelper.getZ());
        NBTTagList var2 = new NBTTagList();

        for (VillageDoorInfo var4 : this.villageDoorInfoList) {
            NBTTagCompound var5 = new NBTTagCompound();
            var5.setInteger("X", var4.getDoorBlockPos().getX());
            var5.setInteger("Y", var4.getDoorBlockPos().getY());
            var5.setInteger("Z", var4.getDoorBlockPos().getZ());
            var5.setInteger("IDX", var4.getInsideOffsetX());
            var5.setInteger("IDZ", var4.getInsideOffsetZ());
            var5.setInteger("TS", var4.getInsidePosY());
            var2.appendTag(var5);
        }

        par0.setTag("Doors", var2);
        NBTTagList var9 = new NBTTagList();

        for (String var11 : this.playerReputation.keySet()) {
            NBTTagCompound var6 = new NBTTagCompound();
            PlayerProfileCache var7 = MinecraftServer.getServer().getPlayerProfileCache();
            GameProfile var8 = var7.getGameProfileForUsername(var11);
            if (var8 != null) {
                var6.setString("UUID", var8.getId().toString());
                var6.setInteger("S", this.playerReputation.get(var11));
                var9.appendTag(var6);
            }
        }

        par0.setTag("Players", var9);
    }

    public void endMatingSeason() {
        this.noBreedTicks = this.tickCounter;
    }

    public boolean isMatingSeason() {
        return this.noBreedTicks == 0 || this.tickCounter - this.noBreedTicks >= 3600;
    }

    public void setDefaultPlayerReputation(int par0) {
        for (String var3 : this.playerReputation.keySet()) {
            this.setReputationForPlayer(var3, par0);
        }
    }

    class VillageAggressor {
        public EntityLivingBase agressor;
        public int agressionTime;

        VillageAggressor(EntityLivingBase par1, int par2) {
            this.agressor = par1;
            this.agressionTime = par2;
        }
    }
}
