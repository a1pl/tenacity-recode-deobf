package net.minecraft.world;

import net.minecraft.nbt.NBTTagCompound;

public abstract class WorldSavedData {
    public final String mapName;
    private boolean dirty;

    public WorldSavedData(String par0) {
        this.mapName = par0;
    }

    public abstract void readFromNBT(NBTTagCompound par0);

    public abstract void writeToNBT(NBTTagCompound par0);

    public void markDirty() {
        this.setDirty(true);
    }

    public void setDirty(boolean par0) {
        this.dirty = par0;
    }

    public boolean isDirty() {
        return this.dirty;
    }
}
