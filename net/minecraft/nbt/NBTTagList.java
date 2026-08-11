package net.minecraft.nbt;

import com.google.common.collect.Lists;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class NBTTagList extends NBTBase {
    private static final Logger LOGGER = LogManager.getLogger();
    private List<NBTBase> tagList = Lists.newArrayList();
    private byte tagType = 0;

    @Override
    void write(DataOutput par0) throws IOException {
        if (!this.tagList.isEmpty()) {
            this.tagType = this.tagList.get(0).getId();
        } else {
            this.tagType = 0;
        }

        par0.writeByte(this.tagType);
        par0.writeInt(this.tagList.size());

        for (int var2 = 0; var2 < this.tagList.size(); var2++) {
            this.tagList.get(var2).write(par0);
        }
    }

    @Override
    void read(DataInput par0, int par1, NBTSizeTracker par2) throws IOException {
        par2.read(296L);
        if (par1 > 512) {
            throw new RuntimeException("Tried to read NBT tag with too high complexity, depth > 512");
        }

        this.tagType = par0.readByte();
        int var4 = par0.readInt();
        if (this.tagType == 0 && var4 > 0) {
            throw new RuntimeException("Missing type on ListTag");
        }

        par2.read(32L * var4);
        this.tagList = Lists.newArrayListWithCapacity(var4);

        for (int var5 = 0; var5 < var4; var5++) {
            NBTBase var6 = NBTBase.createNewByType(this.tagType);
            var6.read(par0, par1 + 1, par2);
            this.tagList.add(var6);
        }
    }

    @Override
    public byte getId() {
        return 9;
    }

    @Override
    public String toString() {
        StringBuilder var1 = new StringBuilder("[");

        for (int var2 = 0; var2 < this.tagList.size(); var2++) {
            if (var2 != 0) {
                var1.append(',');
            }

            var1.append(var2).append(':').append(this.tagList.get(var2));
        }

        return var1.append(']').toString();
    }

    public void appendTag(NBTBase par0) {
        if (par0.getId() == 0) {
            LOGGER.warn("Invalid TagEnd added to ListTag");
        } else {
            if (this.tagType == 0) {
                this.tagType = par0.getId();
            } else if (this.tagType != par0.getId()) {
                LOGGER.warn("Adding mismatching tag types to tag list");
                return;
            }

            this.tagList.add(par0);
        }
    }

    public void set(int par0, NBTBase par1) {
        if (par1.getId() == 0) {
            LOGGER.warn("Invalid TagEnd added to ListTag");
        } else if (par0 >= 0 && par0 < this.tagList.size()) {
            if (this.tagType == 0) {
                this.tagType = par1.getId();
            } else if (this.tagType != par1.getId()) {
                LOGGER.warn("Adding mismatching tag types to tag list");
                return;
            }

            this.tagList.set(par0, par1);
        } else {
            LOGGER.warn("index out of bounds to set tag in tag list");
        }
    }

    public NBTBase removeTag(int par0) {
        return this.tagList.remove(par0);
    }

    @Override
    public boolean hasNoTags() {
        return this.tagList.isEmpty();
    }

    public NBTTagCompound getCompoundTagAt(int par0) {
        if (par0 >= 0 && par0 < this.tagList.size()) {
            NBTBase var2 = this.tagList.get(par0);
            return var2.getId() == 10 ? (NBTTagCompound)var2 : new NBTTagCompound();
        } else {
            return new NBTTagCompound();
        }
    }

    public int[] getIntArrayAt(int par0) {
        if (par0 >= 0 && par0 < this.tagList.size()) {
            NBTBase var2 = this.tagList.get(par0);
            return var2.getId() == 11 ? ((NBTTagIntArray)var2).getIntArray() : new int[0];
        } else {
            return new int[0];
        }
    }

    public double getDoubleAt(int par0) {
        if (par0 >= 0 && par0 < this.tagList.size()) {
            NBTBase var2 = this.tagList.get(par0);
            return var2.getId() == 6 ? ((NBTTagDouble)var2).getDouble() : 0.0;
        } else {
            return 0.0;
        }
    }

    public float getFloatAt(int par0) {
        if (par0 >= 0 && par0 < this.tagList.size()) {
            NBTBase var2 = this.tagList.get(par0);
            return var2.getId() == 5 ? ((NBTTagFloat)var2).getFloat() : 0.0F;
        } else {
            return 0.0F;
        }
    }

    public String getStringTagAt(int par0) {
        if (par0 >= 0 && par0 < this.tagList.size()) {
            NBTBase var2 = this.tagList.get(par0);
            return var2.getId() == 8 ? var2.getString() : var2.toString();
        } else {
            return "";
        }
    }

    public NBTBase get(int par0) {
        return par0 >= 0 && par0 < this.tagList.size() ? this.tagList.get(par0) : new NBTTagEnd();
    }

    public int tagCount() {
        return this.tagList.size();
    }

    @Override
    public NBTBase copy() {
        NBTTagList var1 = new NBTTagList();
        var1.tagType = this.tagType;

        for (NBTBase var3 : this.tagList) {
            NBTBase var4 = var3.copy();
            var1.tagList.add(var4);
        }

        return var1;
    }

    @Override
    public boolean equals(Object par0) {
        if (super.equals(par0)) {
            NBTTagList var2 = (NBTTagList)par0;
            if (this.tagType == var2.tagType) {
                return this.tagList.equals(var2.tagList);
            }
        }

        return false;
    }

    @Override
    public int hashCode() {
        return super.hashCode() ^ this.tagList.hashCode();
    }

    public int getTagType() {
        return this.tagType;
    }
}
