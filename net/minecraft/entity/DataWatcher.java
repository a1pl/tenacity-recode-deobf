package net.minecraft.entity;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketBuffer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ReportedException;
import net.minecraft.util.Rotations;
import net.minecraft.world.biome.BiomeGenBase;
import org.apache.commons.lang3.ObjectUtils;

public class DataWatcher {
    private final Entity owner;
    private boolean isBlank = true;
    private static final Map<Class<?>, Integer> dataTypes = Maps.newHashMap();
    private final Map<Integer, DataWatcher.WatchableObject> watchedObjects = Maps.newHashMap();
    private boolean objectChanged;
    private ReadWriteLock lock = new ReentrantReadWriteLock();
    public BiomeGenBase spawnBiome = BiomeGenBase.plains;
    public BlockPos spawnPosition = BlockPos.ORIGIN;

    public DataWatcher(Entity par0) {
        this.owner = par0;
    }

    public <T> void addObject(int par0, T par1) {
        Integer var3 = dataTypes.get(par1.getClass());
        if (var3 == null) {
            throw new IllegalArgumentException("Unknown data type: " + par1.getClass());
        }

        if (par0 > 31) {
            throw new IllegalArgumentException("Data value id is too big with " + par0 + "! (Max is " + 31 + ")");
        }

        if (this.watchedObjects.containsKey(par0)) {
            throw new IllegalArgumentException("Duplicate id value for " + par0 + "!");
        }

        DataWatcher.WatchableObject var4 = new DataWatcher.WatchableObject(var3, par0, par1);
        this.lock.writeLock().lock();
        this.watchedObjects.put(par0, var4);
        this.lock.writeLock().unlock();
        this.isBlank = false;
    }

    public void addObjectByDataType(int par0, int par1) {
        DataWatcher.WatchableObject var3 = new DataWatcher.WatchableObject(par1, par0, null);
        this.lock.writeLock().lock();
        this.watchedObjects.put(par0, var3);
        this.lock.writeLock().unlock();
        this.isBlank = false;
    }

    public byte getWatchableObjectByte(int par0) {
        return (Byte)this.getWatchedObject(par0).getObject();
    }

    public short getWatchableObjectShort(int par0) {
        return (Short)this.getWatchedObject(par0).getObject();
    }

    public int getWatchableObjectInt(int par0) {
        return (Integer)this.getWatchedObject(par0).getObject();
    }

    public float getWatchableObjectFloat(int par0) {
        return (Float)this.getWatchedObject(par0).getObject();
    }

    public String getWatchableObjectString(int par0) {
        return (String)this.getWatchedObject(par0).getObject();
    }

    public ItemStack getWatchableObjectItemStack(int par0) {
        return (ItemStack)this.getWatchedObject(par0).getObject();
    }

    private DataWatcher.WatchableObject getWatchedObject(int par0) {
        this.lock.readLock().lock();

        DataWatcher.WatchableObject var2;
        try {
            var2 = this.watchedObjects.get(par0);
        } catch (Throwable var6) {
            CrashReport var4 = CrashReport.makeCrashReport(var6, "Getting synched entity data");
            CrashReportCategory var5 = var4.makeCategory("Synched entity data");
            var5.addCrashSection("Data ID", par0);
            throw new ReportedException(var4);
        }

        this.lock.readLock().unlock();
        return var2;
    }

    public Rotations getWatchableObjectRotations(int par0) {
        return (Rotations)this.getWatchedObject(par0).getObject();
    }

    public <T> void updateObject(int par0, T par1) {
        DataWatcher.WatchableObject var3 = this.getWatchedObject(par0);
        if (ObjectUtils.notEqual(par1, var3.getObject())) {
            var3.setObject(par1);
            this.owner.onDataWatcherUpdate(par0);
            var3.setWatched(true);
            this.objectChanged = true;
        }
    }

    public void setObjectWatched(int par0) {
        this.getWatchedObject(par0).watched = true;
        this.objectChanged = true;
    }

    public boolean hasObjectChanged() {
        return this.objectChanged;
    }

    public static void writeWatchedListToPacketBuffer(List<DataWatcher.WatchableObject> par0, PacketBuffer par1) throws IOException {
        if (par0 != null) {
            for (DataWatcher.WatchableObject var3 : par0) {
                writeWatchableObjectToPacketBuffer(par1, var3);
            }
        }

        par1.writeByte(127);
    }

    public List<DataWatcher.WatchableObject> getChanged() {
        ArrayList var1 = null;
        if (this.objectChanged) {
            this.lock.readLock().lock();

            for (DataWatcher.WatchableObject var3 : this.watchedObjects.values()) {
                if (var3.isWatched()) {
                    var3.setWatched(false);
                    if (var1 == null) {
                        var1 = Lists.newArrayList();
                    }

                    var1.add(var3);
                }
            }

            this.lock.readLock().unlock();
        }

        this.objectChanged = false;
        return var1;
    }

    public void writeTo(PacketBuffer par0) throws IOException {
        this.lock.readLock().lock();

        for (DataWatcher.WatchableObject var3 : this.watchedObjects.values()) {
            writeWatchableObjectToPacketBuffer(par0, var3);
        }

        this.lock.readLock().unlock();
        par0.writeByte(127);
    }

    public List<DataWatcher.WatchableObject> getAllWatched() {
        ArrayList var1 = null;
        this.lock.readLock().lock();

        for (DataWatcher.WatchableObject var3 : this.watchedObjects.values()) {
            if (var1 == null) {
                var1 = Lists.newArrayList();
            }

            var1.add(var3);
        }

        this.lock.readLock().unlock();
        return var1;
    }

    private static void writeWatchableObjectToPacketBuffer(PacketBuffer par0, DataWatcher.WatchableObject par1) throws IOException {
        int var2 = (par1.getObjectType() << 5 | par1.getDataValueId() & 31) & 0xFF;
        par0.writeByte(var2);
        switch (par1.getObjectType()) {
            case 0:
                par0.writeByte((Byte)par1.getObject());
                break;
            case 1:
                par0.writeShort((Short)par1.getObject());
                break;
            case 2:
                par0.writeInt((Integer)par1.getObject());
                break;
            case 3:
                par0.writeFloat((Float)par1.getObject());
                break;
            case 4:
                par0.writeString((String)par1.getObject());
                break;
            case 5:
                ItemStack var3 = (ItemStack)par1.getObject();
                par0.writeItemStackToBuffer(var3);
                break;
            case 6:
                BlockPos var4 = (BlockPos)par1.getObject();
                par0.writeInt(var4.getX());
                par0.writeInt(var4.getY());
                par0.writeInt(var4.getZ());
                break;
            case 7:
                Rotations var5 = (Rotations)par1.getObject();
                par0.writeFloat(var5.getX());
                par0.writeFloat(var5.getY());
                par0.writeFloat(var5.getZ());
        }
    }

    public static List<DataWatcher.WatchableObject> readWatchedListFromPacketBuffer(PacketBuffer par0) throws IOException {
        ArrayList var1 = null;

        for (byte var2 = par0.readByte(); var2 != 127; var2 = par0.readByte()) {
            if (var1 == null) {
                var1 = Lists.newArrayList();
            }

            int var3 = (var2 & 224) >> 5;
            int var4 = var2 & 31;
            DataWatcher.WatchableObject var5 = null;
            switch (var3) {
                case 0:
                    var5 = new DataWatcher.WatchableObject(var3, var4, par0.readByte());
                    break;
                case 1:
                    var5 = new DataWatcher.WatchableObject(var3, var4, par0.readShort());
                    break;
                case 2:
                    var5 = new DataWatcher.WatchableObject(var3, var4, par0.readInt());
                    break;
                case 3:
                    var5 = new DataWatcher.WatchableObject(var3, var4, par0.readFloat());
                    break;
                case 4:
                    var5 = new DataWatcher.WatchableObject(var3, var4, par0.readStringFromBuffer(32767));
                    break;
                case 5:
                    var5 = new DataWatcher.WatchableObject(var3, var4, par0.readItemStackFromBuffer());
                    break;
                case 6:
                    int var6 = par0.readInt();
                    int var7 = par0.readInt();
                    int var8 = par0.readInt();
                    var5 = new DataWatcher.WatchableObject(var3, var4, new BlockPos(var6, var7, var8));
                    break;
                case 7:
                    float var9 = par0.readFloat();
                    float var10 = par0.readFloat();
                    float var11 = par0.readFloat();
                    var5 = new DataWatcher.WatchableObject(var3, var4, new Rotations(var9, var10, var11));
            }

            var1.add(var5);
        }

        return var1;
    }

    public void updateWatchedObjectsFromList(List<DataWatcher.WatchableObject> par0) {
        this.lock.writeLock().lock();

        for (DataWatcher.WatchableObject var3 : par0) {
            DataWatcher.WatchableObject var4 = this.watchedObjects.get(var3.getDataValueId());
            if (var4 != null) {
                var4.setObject(var3.getObject());
                this.owner.onDataWatcherUpdate(var3.getDataValueId());
            }
        }

        this.lock.writeLock().unlock();
        this.objectChanged = true;
    }

    public boolean getIsBlank() {
        return this.isBlank;
    }

    public void func_111144_e() {
        this.objectChanged = false;
    }

    static {
        dataTypes.put(Byte.class, 0);
        dataTypes.put(Short.class, 1);
        dataTypes.put(Integer.class, 2);
        dataTypes.put(Float.class, 3);
        dataTypes.put(String.class, 4);
        dataTypes.put(ItemStack.class, 5);
        dataTypes.put(BlockPos.class, 6);
        dataTypes.put(Rotations.class, 7);
    }

    public static class WatchableObject {
        private final int objectType;
        private final int dataValueId;
        private Object watchedObject;
        private boolean watched;

        public WatchableObject(int par0, int par1, Object par2) {
            this.dataValueId = par1;
            this.watchedObject = par2;
            this.objectType = par0;
            this.watched = true;
        }

        public int getDataValueId() {
            return this.dataValueId;
        }

        public void setObject(Object par0) {
            this.watchedObject = par0;
        }

        public Object getObject() {
            return this.watchedObject;
        }

        public int getObjectType() {
            return this.objectType;
        }

        public boolean isWatched() {
            return this.watched;
        }

        public void setWatched(boolean par0) {
            this.watched = par0;
        }
    }
}
