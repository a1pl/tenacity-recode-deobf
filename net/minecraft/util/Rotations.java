package net.minecraft.util;

import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagList;

public class Rotations {
    protected final float x;
    protected final float y;
    protected final float z;

    public Rotations(float par0, float par1, float par2) {
        this.x = par0;
        this.y = par1;
        this.z = par2;
    }

    public Rotations(NBTTagList par0) {
        this.x = par0.getFloatAt(0);
        this.y = par0.getFloatAt(1);
        this.z = par0.getFloatAt(2);
    }

    public NBTTagList writeToNBT() {
        NBTTagList var1 = new NBTTagList();
        var1.appendTag(new NBTTagFloat(this.x));
        var1.appendTag(new NBTTagFloat(this.y));
        var1.appendTag(new NBTTagFloat(this.z));
        return var1;
    }

    @Override
    public boolean equals(Object par0) {
        if (!(par0 instanceof Rotations)) {
            return false;
        }

        Rotations var2 = (Rotations)par0;
        return this.x == var2.x && this.y == var2.y && this.z == var2.z;
    }

    public float getX() {
        return this.x;
    }

    public float getY() {
        return this.y;
    }

    public float getZ() {
        return this.z;
    }
}
