package net.minecraft.world.storage;

import net.minecraft.world.WorldSavedData;

public class SaveDataMemoryStorage extends MapStorage {
    public SaveDataMemoryStorage() {
        super((ISaveHandler)null);
    }

    @Override
    public WorldSavedData loadData(Class<? extends WorldSavedData> par0, String par1) {
        return this.loadedDataMap.get(par1);
    }

    @Override
    public void setData(String par0, WorldSavedData par1) {
        this.loadedDataMap.put(par0, par1);
    }

    @Override
    public void saveAllData() {
    }

    @Override
    public int getUniqueDataId(String par0) {
        return 0;
    }
}
