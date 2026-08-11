package net.minecraft.village;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.material.Material;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.WorldSavedData;

public class VillageCollection extends WorldSavedData {
    private World worldObj;
    private final List<BlockPos> villagerPositionsList = Lists.newArrayList();
    private final List<VillageDoorInfo> newDoors = Lists.newArrayList();
    private final List<Village> villageList = Lists.newArrayList();
    private int tickCounter;

    public VillageCollection(String par0) {
        super(par0);
    }

    public VillageCollection(World par0) {
        super(fileNameForProvider(par0.provider));
        this.worldObj = par0;
        this.markDirty();
    }

    public void setWorldsForAll(World par0) {
        this.worldObj = par0;

        for (Village var3 : this.villageList) {
            var3.setWorld(par0);
        }
    }

    public void addToVillagerPositionList(BlockPos par0) {
        if (this.villagerPositionsList.size() <= 64 && !this.positionInList(par0)) {
            this.villagerPositionsList.add(par0);
        }
    }

    public void tick() {
        this.tickCounter++;

        for (Village var2 : this.villageList) {
            var2.tick(this.tickCounter);
        }

        this.removeAnnihilatedVillages();
        this.dropOldestVillagerPosition();
        this.addNewDoorsToVillageOrCreateVillage();
        if (this.tickCounter % 400 == 0) {
            this.markDirty();
        }
    }

    private void removeAnnihilatedVillages() {
        Iterator var1 = this.villageList.iterator();

        while (var1.hasNext()) {
            Village var2 = (Village)var1.next();
            if (var2.isAnnihilated()) {
                var1.remove();
                this.markDirty();
            }
        }
    }

    public List<Village> getVillageList() {
        return this.villageList;
    }

    public Village getNearestVillage(BlockPos par0, int par1) {
        Village var3 = null;
        double var4 = Float.MAX_VALUE;

        for (Village var7 : this.villageList) {
            double var8 = var7.getCenter().distanceSq(par0);
            if (var8 < var4) {
                float var10 = par1 + var7.getVillageRadius();
                if (var8 <= var10 * var10) {
                    var3 = var7;
                    var4 = var8;
                }
            }
        }

        return var3;
    }

    private void dropOldestVillagerPosition() {
        if (!this.villagerPositionsList.isEmpty()) {
            this.addDoorsAround(this.villagerPositionsList.remove(0));
        }
    }

    private void addNewDoorsToVillageOrCreateVillage() {
        for (int var1 = 0; var1 < this.newDoors.size(); var1++) {
            VillageDoorInfo var2 = this.newDoors.get(var1);
            Village var3 = this.getNearestVillage(var2.getDoorBlockPos(), 32);
            if (var3 == null) {
                var3 = new Village(this.worldObj);
                this.villageList.add(var3);
                this.markDirty();
            }

            var3.addVillageDoorInfo(var2);
        }

        this.newDoors.clear();
    }

    private void addDoorsAround(BlockPos par0) {
        byte var2 = 16;
        byte var3 = 4;
        byte var4 = 16;

        for (int var5 = -var2; var5 < var2; var5++) {
            for (int var6 = -var3; var6 < var3; var6++) {
                for (int var7 = -var4; var7 < var4; var7++) {
                    BlockPos var8 = par0.add(var5, var6, var7);
                    if (this.isWoodDoor(var8)) {
                        VillageDoorInfo var9 = this.checkDoorExistence(var8);
                        if (var9 == null) {
                            this.addToNewDoorsList(var8);
                        } else {
                            var9.func_179849_a(this.tickCounter);
                        }
                    }
                }
            }
        }
    }

    private VillageDoorInfo checkDoorExistence(BlockPos par0) {
        for (VillageDoorInfo var3 : this.newDoors) {
            if (var3.getDoorBlockPos().getX() == par0.getX()
                && var3.getDoorBlockPos().getZ() == par0.getZ()
                && Math.abs(var3.getDoorBlockPos().getY() - par0.getY()) <= 1) {
                return var3;
            }
        }

        for (Village var6 : this.villageList) {
            VillageDoorInfo var4 = var6.getExistedDoor(par0);
            if (var4 != null) {
                return var4;
            }
        }

        return null;
    }

    private void addToNewDoorsList(BlockPos par0) {
        EnumFacing var2 = BlockDoor.getFacing(this.worldObj, par0);
        EnumFacing var3 = var2.getOpposite();
        int var4 = this.countBlocksCanSeeSky(par0, var2, 5);
        int var5 = this.countBlocksCanSeeSky(par0, var3, var4 + 1);
        if (var4 != var5) {
            this.newDoors.add(new VillageDoorInfo(par0, var4 < var5 ? var2 : var3, this.tickCounter));
        }
    }

    private int countBlocksCanSeeSky(BlockPos par0, EnumFacing par1, int par2) {
        int var4 = 0;

        for (int var5 = 1; var5 <= 5; var5++) {
            if (this.worldObj.canSeeSky(par0.offset(par1, var5))) {
                if (++var4 >= par2) {
                    return var4;
                }
            }
        }

        return var4;
    }

    private boolean positionInList(BlockPos par0) {
        for (BlockPos var3 : this.villagerPositionsList) {
            if (var3.equals(par0)) {
                return true;
            }
        }

        return false;
    }

    private boolean isWoodDoor(BlockPos par0) {
        Block var2 = this.worldObj.getBlockState(par0).getBlock();
        return var2 instanceof BlockDoor ? var2.getMaterial() == Material.wood : false;
    }

    @Override
    public void readFromNBT(NBTTagCompound par0) {
        this.tickCounter = par0.getInteger("Tick");
        NBTTagList var2 = par0.getTagList("Villages", 10);

        for (int var3 = 0; var3 < var2.tagCount(); var3++) {
            NBTTagCompound var4 = var2.getCompoundTagAt(var3);
            Village var5 = new Village();
            var5.readVillageDataFromNBT(var4);
            this.villageList.add(var5);
        }
    }

    @Override
    public void writeToNBT(NBTTagCompound par0) {
        par0.setInteger("Tick", this.tickCounter);
        NBTTagList var2 = new NBTTagList();

        for (Village var4 : this.villageList) {
            NBTTagCompound var5 = new NBTTagCompound();
            var4.writeVillageDataToNBT(var5);
            var2.appendTag(var5);
        }

        par0.setTag("Villages", var2);
    }

    public static String fileNameForProvider(WorldProvider par0) {
        return "villages" + par0.getInternalNameSuffix();
    }
}
