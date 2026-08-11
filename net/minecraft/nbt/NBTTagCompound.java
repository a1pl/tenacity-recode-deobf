package net.minecraft.nbt;

import com.google.common.collect.Maps;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.Callable;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.ReportedException;

public class NBTTagCompound extends NBTBase {
    private Map<String, NBTBase> tagMap = Maps.newHashMap();

    @Override
    void write(DataOutput par0) throws IOException {
        for (String var3 : this.tagMap.keySet()) {
            NBTBase var4 = this.tagMap.get(var3);
            writeEntry(var3, var4, par0);
        }

        par0.writeByte(0);
    }

    @Override
    void read(DataInput par0, int par1, NBTSizeTracker par2) throws IOException {
        par2.read(384L);
        if (par1 > 512) {
            throw new RuntimeException("Tried to read NBT tag with too high complexity, depth > 512");
        }

        this.tagMap.clear();

        byte var4;
        while ((var4 = readType(par0, par2)) != 0) {
            String var5 = readKey(par0, par2);
            par2.read(224 + 16 * var5.length());
            NBTBase var6 = readNBT(var4, var5, par0, par1 + 1, par2);
            if (this.tagMap.put(var5, var6) != null) {
                par2.read(288L);
            }
        }
    }

    public Set<String> getKeySet() {
        return this.tagMap.keySet();
    }

    @Override
    public byte getId() {
        return 10;
    }

    public void setTag(String par0, NBTBase par1) {
        this.tagMap.put(par0, par1);
    }

    public void setByte(String par0, byte par1) {
        this.tagMap.put(par0, new NBTTagByte(par1));
    }

    public void setShort(String par0, short par1) {
        this.tagMap.put(par0, new NBTTagShort(par1));
    }

    public void setInteger(String par0, int par1) {
        this.tagMap.put(par0, new NBTTagInt(par1));
    }

    public void setLong(String par0, long par1) {
        this.tagMap.put(par0, new NBTTagLong(par1));
    }

    public void setFloat(String par0, float par1) {
        this.tagMap.put(par0, new NBTTagFloat(par1));
    }

    public void setDouble(String par0, double par1) {
        this.tagMap.put(par0, new NBTTagDouble(par1));
    }

    public void setString(String par0, String par1) {
        this.tagMap.put(par0, new NBTTagString(par1));
    }

    public void setByteArray(String par0, byte[] par1) {
        this.tagMap.put(par0, new NBTTagByteArray(par1));
    }

    public void setIntArray(String par0, int[] par1) {
        this.tagMap.put(par0, new NBTTagIntArray(par1));
    }

    public void setBoolean(String par0, boolean par1) {
        this.setByte(par0, (byte)(par1 ? 1 : 0));
    }

    public NBTBase getTag(String par0) {
        return this.tagMap.get(par0);
    }

    public byte getTagId(String par0) {
        NBTBase var2 = this.tagMap.get(par0);
        return var2 != null ? var2.getId() : 0;
    }

    public boolean hasKey(String par0) {
        return this.tagMap.containsKey(par0);
    }

    public boolean hasKey(String par0, int par1) {
        byte var3 = this.getTagId(par0);
        if (var3 == par1) {
            return true;
        }

        if (par1 != 99) {
            if (var3 > 0) {
            }

            return false;
        } else {
            return var3 == 1 || var3 == 2 || var3 == 3 || var3 == 4 || var3 == 5 || var3 == 6;
        }
    }

    public byte getByte(String par0) {
        try {
            return !this.hasKey(par0, 99) ? 0 : ((NBTBase.NBTPrimitive)this.tagMap.get(par0)).getByte();
        } catch (ClassCastException var3) {
            return 0;
        }
    }

    public short getShort(String par0) {
        try {
            return !this.hasKey(par0, 99) ? 0 : ((NBTBase.NBTPrimitive)this.tagMap.get(par0)).getShort();
        } catch (ClassCastException var3) {
            return 0;
        }
    }

    public int getInteger(String par0) {
        try {
            return !this.hasKey(par0, 99) ? 0 : ((NBTBase.NBTPrimitive)this.tagMap.get(par0)).getInt();
        } catch (ClassCastException var3) {
            return 0;
        }
    }

    public long getLong(String par0) {
        try {
            return !this.hasKey(par0, 99) ? 0L : ((NBTBase.NBTPrimitive)this.tagMap.get(par0)).getLong();
        } catch (ClassCastException var3) {
            return 0L;
        }
    }

    public float getFloat(String par0) {
        try {
            return !this.hasKey(par0, 99) ? 0.0F : ((NBTBase.NBTPrimitive)this.tagMap.get(par0)).getFloat();
        } catch (ClassCastException var3) {
            return 0.0F;
        }
    }

    public double getDouble(String par0) {
        try {
            return !this.hasKey(par0, 99) ? 0.0 : ((NBTBase.NBTPrimitive)this.tagMap.get(par0)).getDouble();
        } catch (ClassCastException var3) {
            return 0.0;
        }
    }

    public String getString(String par0) {
        try {
            return !this.hasKey(par0, 8) ? "" : this.tagMap.get(par0).getString();
        } catch (ClassCastException var3) {
            return "";
        }
    }

    public byte[] getByteArray(String par0) {
        try {
            return !this.hasKey(par0, 7) ? new byte[0] : ((NBTTagByteArray)this.tagMap.get(par0)).getByteArray();
        } catch (ClassCastException var3) {
            throw new ReportedException(this.createCrashReport(par0, 7, var3));
        }
    }

    public int[] getIntArray(String par0) {
        try {
            return !this.hasKey(par0, 11) ? new int[0] : ((NBTTagIntArray)this.tagMap.get(par0)).getIntArray();
        } catch (ClassCastException var3) {
            throw new ReportedException(this.createCrashReport(par0, 11, var3));
        }
    }

    public NBTTagCompound getCompoundTag(String par0) {
        try {
            return !this.hasKey(par0, 10) ? new NBTTagCompound() : (NBTTagCompound)this.tagMap.get(par0);
        } catch (ClassCastException var3) {
            throw new ReportedException(this.createCrashReport(par0, 10, var3));
        }
    }

    public NBTTagList getTagList(String par0, int par1) {
        try {
            if (this.getTagId(par0) != 9) {
                return new NBTTagList();
            }

            NBTTagList var3 = (NBTTagList)this.tagMap.get(par0);
            return var3.tagCount() > 0 && var3.getTagType() != par1 ? new NBTTagList() : var3;
        } catch (ClassCastException var4) {
            throw new ReportedException(this.createCrashReport(par0, 9, var4));
        }
    }

    public boolean getBoolean(String par0) {
        return this.getByte(par0) != 0;
    }

    public void removeTag(String par0) {
        this.tagMap.remove(par0);
    }

    @Override
    public String toString() {
        StringBuilder var1 = new StringBuilder("{");

        for (Entry var3 : this.tagMap.entrySet()) {
            if (var1.length() != 1) {
                var1.append(',');
            }

            var1.append((String)var3.getKey()).append(':').append(var3.getValue());
        }

        return var1.append('}').toString();
    }

    @Override
    public boolean hasNoTags() {
        return this.tagMap.isEmpty();
    }

    private CrashReport createCrashReport(String par0, int par1, ClassCastException par2) {
        CrashReport var4 = CrashReport.makeCrashReport(par2, "Reading NBT data");
        CrashReportCategory var5 = var4.makeCategoryDepth("Corrupt NBT tag", 1);
        var5.addCrashSectionCallable("Tag type found", new Callable<String>() {
            public String call() throws Exception {
                return NBTBase.NBT_TYPES[NBTTagCompound.this.tagMap.get(par0).getId()];
            }
        });
        var5.addCrashSectionCallable("Tag type expected", new Callable<String>() {
            public String call() throws Exception {
                return NBTBase.NBT_TYPES[par1];
            }
        });
        var5.addCrashSection("Tag name", par0);
        return var4;
    }

    @Override
    public NBTBase copy() {
        NBTTagCompound var1 = new NBTTagCompound();

        for (String var3 : this.tagMap.keySet()) {
            var1.setTag(var3, this.tagMap.get(var3).copy());
        }

        return var1;
    }

    @Override
    public boolean equals(Object par0) {
        if (super.equals(par0)) {
            NBTTagCompound var2 = (NBTTagCompound)par0;
            return this.tagMap.entrySet().equals(var2.tagMap.entrySet());
        } else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        return super.hashCode() ^ this.tagMap.hashCode();
    }

    private static void writeEntry(String par0, NBTBase par1, DataOutput par2) throws IOException {
        par2.writeByte(par1.getId());
        if (par1.getId() != 0) {
            par2.writeUTF(par0);
            par1.write(par2);
        }
    }

    private static byte readType(DataInput par0, NBTSizeTracker par1) throws IOException {
        return par0.readByte();
    }

    private static String readKey(DataInput par0, NBTSizeTracker par1) throws IOException {
        return par0.readUTF();
    }

    static NBTBase readNBT(byte par0, String par1, DataInput par2, int par3, NBTSizeTracker par4) throws IOException {
        NBTBase var5 = NBTBase.createNewByType(par0);

        try {
            var5.read(par2, par3, par4);
            return var5;
        } catch (IOException var9) {
            CrashReport var7 = CrashReport.makeCrashReport(var9, "Loading NBT data");
            CrashReportCategory var8 = var7.makeCategory("NBT Tag");
            var8.addCrashSection("Tag name", par1);
            var8.addCrashSection("Tag type", par0);
            throw new ReportedException(var7);
        }
    }

    public void merge(NBTTagCompound par0) {
        for (String var3 : par0.tagMap.keySet()) {
            NBTBase var4 = par0.tagMap.get(var3);
            if (var4.getId() == 10) {
                if (this.hasKey(var3, 10)) {
                    NBTTagCompound var5 = this.getCompoundTag(var3);
                    var5.merge((NBTTagCompound)var4);
                } else {
                    this.setTag(var3, var4.copy());
                }
            } else {
                this.setTag(var3, var4.copy());
            }
        }
    }
}
