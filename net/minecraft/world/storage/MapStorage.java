package net.minecraft.world.storage;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Map;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.world.WorldSavedData;

public class MapStorage {
    private ISaveHandler saveHandler;
    protected Map<String, WorldSavedData> loadedDataMap = Maps.newHashMap();
    private List<WorldSavedData> loadedDataList = Lists.newArrayList();
    private Map<String, Short> idCounts = Maps.newHashMap();

    public MapStorage(ISaveHandler par0) {
        this.saveHandler = par0;
        this.loadIdCounts();
    }

    public WorldSavedData loadData(Class<? extends WorldSavedData> par0, String par1) {
        WorldSavedData var3 = this.loadedDataMap.get(par1);
        if (var3 != null) {
            return var3;
        }

        if (this.saveHandler != null) {
            try {
                File var4 = this.saveHandler.getMapFileFromName(par1);
                if (var4 != null && var4.exists()) {
                    try {
                        var3 = (WorldSavedData)par0.getConstructor(String.class).newInstance(par1);
                    } catch (Exception var7) {
                        throw new RuntimeException("Failed to instantiate " + par0.toString(), var7);
                    }

                    FileInputStream var5 = new FileInputStream(var4);
                    NBTTagCompound var6 = CompressedStreamTools.readCompressed(var5);
                    var5.close();
                    var3.readFromNBT(var6.getCompoundTag("data"));
                }
            } catch (Exception var8) {
                var8.printStackTrace();
            }
        }

        if (var3 != null) {
            this.loadedDataMap.put(par1, var3);
            this.loadedDataList.add(var3);
        }

        return var3;
    }

    public void setData(String par0, WorldSavedData par1) {
        if (this.loadedDataMap.containsKey(par0)) {
            this.loadedDataList.remove(this.loadedDataMap.remove(par0));
        }

        this.loadedDataMap.put(par0, par1);
        this.loadedDataList.add(par1);
    }

    public void saveAllData() {
        for (int var1 = 0; var1 < this.loadedDataList.size(); var1++) {
            WorldSavedData var2 = this.loadedDataList.get(var1);
            if (var2.isDirty()) {
                this.saveData(var2);
                var2.setDirty(false);
            }
        }
    }

    private void saveData(WorldSavedData par0) {
        if (this.saveHandler != null) {
            try {
                File var2 = this.saveHandler.getMapFileFromName(par0.mapName);
                if (var2 != null) {
                    NBTTagCompound var3 = new NBTTagCompound();
                    par0.writeToNBT(var3);
                    NBTTagCompound var4 = new NBTTagCompound();
                    var4.setTag("data", var3);
                    FileOutputStream var5 = new FileOutputStream(var2);
                    CompressedStreamTools.writeCompressed(var4, var5);
                    var5.close();
                }
            } catch (Exception var6) {
                var6.printStackTrace();
            }
        }
    }

    private void loadIdCounts() {
        try {
            this.idCounts.clear();
            if (this.saveHandler == null) {
                return;
            }

            File var1 = this.saveHandler.getMapFileFromName("idcounts");
            if (var1 != null && var1.exists()) {
                DataInputStream var2 = new DataInputStream(new FileInputStream(var1));
                NBTTagCompound var3 = CompressedStreamTools.read(var2);
                var2.close();

                for (String var5 : var3.getKeySet()) {
                    NBTBase var6 = var3.getTag(var5);
                    if (var6 instanceof NBTTagShort) {
                        NBTTagShort var7 = (NBTTagShort)var6;
                        short var8 = var7.getShort();
                        this.idCounts.put(var5, var8);
                    }
                }
            }
        } catch (Exception var9) {
            var9.printStackTrace();
        }
    }

    public int getUniqueDataId(String par0) {
        Short var2 = this.idCounts.get(par0);
        if (var2 == null) {
            var2 = (short)0;
        } else {
            var2 = (short)(var2 + 1);
        }

        this.idCounts.put(par0, var2);
        if (this.saveHandler == null) {
            return var2;
        }

        try {
            File var3 = this.saveHandler.getMapFileFromName("idcounts");
            if (var3 != null) {
                NBTTagCompound var4 = new NBTTagCompound();

                for (String var6 : this.idCounts.keySet()) {
                    short var7 = this.idCounts.get(var6);
                    var4.setShort(var6, var7);
                }

                DataOutputStream var10 = new DataOutputStream(new FileOutputStream(var3));
                CompressedStreamTools.write(var4, var10);
                var10.close();
            }
        } catch (Exception var8) {
            var8.printStackTrace();
        }

        return var2;
    }
}
