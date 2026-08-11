package net.minecraft.nbt;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.ReportedException;

public class CompressedStreamTools {
    public static NBTTagCompound readCompressed(InputStream par0) throws IOException {
        DataInputStream var1 = new DataInputStream(new BufferedInputStream(new GZIPInputStream(par0)));

        NBTTagCompound var2;
        try {
            var2 = read(var1, NBTSizeTracker.INFINITE);
        } finally {
            var1.close();
        }

        return var2;
    }

    public static void writeCompressed(NBTTagCompound par0, OutputStream par1) throws IOException {
        DataOutputStream var2 = new DataOutputStream(new BufferedOutputStream(new GZIPOutputStream(par1)));

        try {
            write(par0, var2);
        } finally {
            var2.close();
        }
    }

    public static void safeWrite(NBTTagCompound par0, File par1) throws IOException {
        File var2 = new File(par1.getAbsolutePath() + "_tmp");
        if (var2.exists()) {
            var2.delete();
        }

        write(par0, var2);
        if (par1.exists()) {
            par1.delete();
        }

        if (par1.exists()) {
            throw new IOException("Failed to delete " + par1);
        }

        var2.renameTo(par1);
    }

    public static void write(NBTTagCompound par0, File par1) throws IOException {
        DataOutputStream var2 = new DataOutputStream(new FileOutputStream(par1));

        try {
            write(par0, var2);
        } finally {
            var2.close();
        }
    }

    public static NBTTagCompound read(File par0) throws IOException {
        if (!par0.exists()) {
            return null;
        }

        DataInputStream var1 = new DataInputStream(new FileInputStream(par0));

        NBTTagCompound var2;
        try {
            var2 = read(var1, NBTSizeTracker.INFINITE);
        } finally {
            var1.close();
        }

        return var2;
    }

    public static NBTTagCompound read(DataInputStream par0) throws IOException {
        return read(par0, NBTSizeTracker.INFINITE);
    }

    public static NBTTagCompound read(DataInput par0, NBTSizeTracker par1) throws IOException {
        NBTBase var2 = func_152455_a(par0, 0, par1);
        if (var2 instanceof NBTTagCompound) {
            return (NBTTagCompound)var2;
        } else {
            throw new IOException("Root tag must be a named compound tag");
        }
    }

    public static void write(NBTTagCompound par0, DataOutput par1) throws IOException {
        writeTag(par0, par1);
    }

    private static void writeTag(NBTBase par0, DataOutput par1) throws IOException {
        par1.writeByte(par0.getId());
        if (par0.getId() != 0) {
            par1.writeUTF("");
            par0.write(par1);
        }
    }

    private static NBTBase func_152455_a(DataInput par0, int par1, NBTSizeTracker par2) throws IOException {
        byte var3 = par0.readByte();
        if (var3 == 0) {
            return new NBTTagEnd();
        }

        par0.readUTF();
        NBTBase var4 = NBTBase.createNewByType(var3);

        try {
            var4.read(par0, par1, par2);
            return var4;
        } catch (IOException var8) {
            CrashReport var6 = CrashReport.makeCrashReport(var8, "Loading NBT data");
            CrashReportCategory var7 = var6.makeCategory("NBT Tag");
            var7.addCrashSection("Tag name", "[UNNAMED TAG]");
            var7.addCrashSection("Tag type", var3);
            throw new ReportedException(var6);
        }
    }
}
