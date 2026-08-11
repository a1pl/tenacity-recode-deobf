package net.minecraft.world.gen.structure;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.WorldSavedData;

public class MapGenStructureData extends WorldSavedData {
    private NBTTagCompound tagCompound = new NBTTagCompound();

    public MapGenStructureData(String par0) {
        super(par0);
    }

    @Override
    public void readFromNBT(NBTTagCompound par0) {
        this.tagCompound = par0.getCompoundTag("Features");
    }

    @Override
    public void writeToNBT(NBTTagCompound par0) {
        par0.setTag("Features", this.tagCompound);
    }

    public void writeInstance(NBTTagCompound par0, int par1, int par2) {
        this.tagCompound.setTag(formatChunkCoords(par1, par2), par0);
    }

    public static String formatChunkCoords(int par0, int par1) {
        return "[" + par0 + "," + par1 + "]";
    }

    public NBTTagCompound getTagCompound() {
        return this.tagCompound;
    }
}
