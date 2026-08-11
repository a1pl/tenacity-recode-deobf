package net.minecraft.world.storage;

import com.google.common.collect.Lists;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.AnvilConverterException;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.IProgressUpdate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SaveFormatOld implements ISaveFormat {
    private static final Logger logger = LogManager.getLogger();
    protected final File savesDirectory;

    public SaveFormatOld(File par0) {
        if (!par0.exists()) {
            par0.mkdirs();
        }

        this.savesDirectory = par0;
    }

    @Override
    public String getName() {
        return "Old Format";
    }

    @Override
    public List<SaveFormatComparator> getSaveList() throws AnvilConverterException {
        ArrayList var1 = Lists.newArrayList();

        for (int var2 = 0; var2 < 5; var2++) {
            String var3 = "World" + (var2 + 1);
            WorldInfo var4 = this.getWorldInfo(var3);
            if (var4 != null) {
                var1.add(
                    new SaveFormatComparator(
                        var3,
                        "",
                        var4.getLastTimePlayed(),
                        var4.getSizeOnDisk(),
                        var4.getGameType(),
                        false,
                        var4.isHardcoreModeEnabled(),
                        var4.areCommandsAllowed()
                    )
                );
            }
        }

        return var1;
    }

    @Override
    public void flushCache() {
    }

    @Override
    public WorldInfo getWorldInfo(String par0) {
        File var2 = new File(this.savesDirectory, par0);
        if (!var2.exists()) {
            return null;
        }

        File var3 = new File(var2, "level.dat");
        if (var3.exists()) {
            try {
                NBTTagCompound var9 = CompressedStreamTools.readCompressed(new FileInputStream(var3));
                NBTTagCompound var10 = var9.getCompoundTag("Data");
                return new WorldInfo(var10);
            } catch (Exception var7) {
                logger.error("Exception reading " + var3, var7);
            }
        }

        var3 = new File(var2, "level.dat_old");
        if (var3.exists()) {
            try {
                NBTTagCompound var4 = CompressedStreamTools.readCompressed(new FileInputStream(var3));
                NBTTagCompound var5 = var4.getCompoundTag("Data");
                return new WorldInfo(var5);
            } catch (Exception var6) {
                logger.error("Exception reading " + var3, var6);
            }
        }

        return null;
    }

    @Override
    public void renameWorld(String par0, String par1) {
        File var3 = new File(this.savesDirectory, par0);
        if (var3.exists()) {
            File var4 = new File(var3, "level.dat");
            if (var4.exists()) {
                try {
                    NBTTagCompound var5 = CompressedStreamTools.readCompressed(new FileInputStream(var4));
                    NBTTagCompound var6 = var5.getCompoundTag("Data");
                    var6.setString("LevelName", par1);
                    CompressedStreamTools.writeCompressed(var5, new FileOutputStream(var4));
                } catch (Exception var7) {
                    var7.printStackTrace();
                }
            }
        }
    }

    @Override
    public boolean isNewLevelIdAcceptable(String par0) {
        File var2 = new File(this.savesDirectory, par0);
        if (var2.exists()) {
            return false;
        }

        try {
            var2.mkdir();
            var2.delete();
            return true;
        } catch (Throwable var4) {
            logger.warn("Couldn't make new level", var4);
            return false;
        }
    }

    @Override
    public boolean deleteWorldDirectory(String par0) {
        File var2 = new File(this.savesDirectory, par0);
        if (!var2.exists()) {
            return true;
        }

        logger.info("Deleting level " + par0);

        for (int var3 = 1; var3 <= 5; var3++) {
            logger.info("Attempt " + var3 + "...");
            if (deleteFiles(var2.listFiles())) {
                break;
            }

            logger.warn("Unsuccessful in deleting contents.");
            if (var3 < 5) {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException var5) {
                }
            }
        }

        return var2.delete();
    }

    protected static boolean deleteFiles(File[] par0) {
        for (int var1 = 0; var1 < par0.length; var1++) {
            File var2 = par0[var1];
            logger.debug("Deleting " + var2);
            if (var2.isDirectory() && !deleteFiles(var2.listFiles())) {
                logger.warn("Couldn't delete directory " + var2);
                return false;
            }

            if (!var2.delete()) {
                logger.warn("Couldn't delete file " + var2);
                return false;
            }
        }

        return true;
    }

    @Override
    public ISaveHandler getSaveLoader(String par0, boolean par1) {
        return new SaveHandler(this.savesDirectory, par0, par1);
    }

    @Override
    public boolean isConvertible(String par0) {
        return false;
    }

    @Override
    public boolean isOldMapFormat(String par0) {
        return false;
    }

    @Override
    public boolean convertMapFormat(String par0, IProgressUpdate par1) {
        return false;
    }

    @Override
    public boolean canLoadWorld(String par0) {
        File var2 = new File(this.savesDirectory, par0);
        return var2.isDirectory();
    }
}
