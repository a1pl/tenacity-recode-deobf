package net.minecraft.world.chunk.storage;

import com.google.common.collect.Lists;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.AnvilConverterException;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManager;
import net.minecraft.world.biome.WorldChunkManagerHell;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.SaveFormatComparator;
import net.minecraft.world.storage.SaveFormatOld;
import net.minecraft.world.storage.WorldInfo;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AnvilSaveConverter extends SaveFormatOld {
    private static final Logger logger = LogManager.getLogger();

    public AnvilSaveConverter(File par0) {
        super(par0);
    }

    @Override
    public String getName() {
        return "Anvil";
    }

    @Override
    public List<SaveFormatComparator> getSaveList() throws AnvilConverterException {
        if (this.savesDirectory != null && this.savesDirectory.exists() && this.savesDirectory.isDirectory()) {
            ArrayList var1 = Lists.newArrayList();
            File[] var2 = this.savesDirectory.listFiles();

            for (File var6 : var2) {
                if (var6.isDirectory()) {
                    String var7 = var6.getName();
                    WorldInfo var8 = this.getWorldInfo(var7);
                    if (var8 != null && (var8.getSaveVersion() == 19132 || var8.getSaveVersion() == 19133)) {
                        boolean var9 = var8.getSaveVersion() != this.getSaveVersion();
                        String var10 = var8.getWorldName();
                        if (StringUtils.isEmpty(var10)) {
                            var10 = var7;
                        }

                        long var11 = 0L;
                        var1.add(
                            new SaveFormatComparator(
                                var7,
                                var10,
                                var8.getLastTimePlayed(),
                                var11,
                                var8.getGameType(),
                                var9,
                                var8.isHardcoreModeEnabled(),
                                var8.areCommandsAllowed()
                            )
                        );
                    }
                }
            }

            return var1;
        } else {
            throw new AnvilConverterException("Unable to read or access folder where game worlds are saved!");
        }
    }

    protected int getSaveVersion() {
        return 19133;
    }

    @Override
    public void flushCache() {
        RegionFileCache.clearRegionFileReferences();
    }

    @Override
    public ISaveHandler getSaveLoader(String par0, boolean par1) {
        return new AnvilSaveHandler(this.savesDirectory, par0, par1);
    }

    @Override
    public boolean isConvertible(String par0) {
        WorldInfo var2 = this.getWorldInfo(par0);
        return var2 != null && var2.getSaveVersion() == 19132;
    }

    @Override
    public boolean isOldMapFormat(String par0) {
        WorldInfo var2 = this.getWorldInfo(par0);
        return var2 != null && var2.getSaveVersion() != this.getSaveVersion();
    }

    @Override
    public boolean convertMapFormat(String par0, IProgressUpdate par1) {
        par1.setLoadingProgress(0);
        ArrayList var3 = Lists.newArrayList();
        ArrayList var4 = Lists.newArrayList();
        ArrayList var5 = Lists.newArrayList();
        File var6 = new File(this.savesDirectory, par0);
        File var7 = new File(var6, "DIM-1");
        File var8 = new File(var6, "DIM1");
        logger.info("Scanning folders...");
        this.addRegionFilesToCollection(var6, var3);
        if (var7.exists()) {
            this.addRegionFilesToCollection(var7, var4);
        }

        if (var8.exists()) {
            this.addRegionFilesToCollection(var8, var5);
        }

        int var9 = var3.size() + var4.size() + var5.size();
        logger.info("Total conversion count is " + var9);
        WorldInfo var10 = this.getWorldInfo(par0);
        WorldChunkManager var11 = null;
        if (var10.getTerrainType() == WorldType.FLAT) {
            var11 = new WorldChunkManagerHell(BiomeGenBase.plains, 0.5F);
        } else {
            var11 = new WorldChunkManager(var10.getSeed(), var10.getTerrainType(), var10.getGeneratorOptions());
        }

        this.convertFile(new File(var6, "region"), var3, var11, 0, var9, par1);
        this.convertFile(
            new File(var7, "region"), var4, new WorldChunkManagerHell(BiomeGenBase.hell, 0.0F), var3.size(), var9, par1
        );
        this.convertFile(
            new File(var8, "region"),
            var5,
            new WorldChunkManagerHell(BiomeGenBase.sky, 0.0F),
            var3.size() + var4.size(),
            var9,
            par1
        );
        var10.setSaveVersion(19133);
        if (var10.getTerrainType() == WorldType.DEFAULT_1_1) {
            var10.setTerrainType(WorldType.DEFAULT);
        }

        this.createFile(par0);
        ISaveHandler var12 = this.getSaveLoader(par0, false);
        var12.saveWorldInfo(var10);
        return true;
    }

    private void createFile(String par0) {
        File var2 = new File(this.savesDirectory, par0);
        if (!var2.exists()) {
            logger.warn("Unable to create level.dat_mcr backup");
        } else {
            File var3 = new File(var2, "level.dat");
            if (!var3.exists()) {
                logger.warn("Unable to create level.dat_mcr backup");
            } else {
                File var4 = new File(var2, "level.dat_mcr");
                if (!var3.renameTo(var4)) {
                    logger.warn("Unable to create level.dat_mcr backup");
                }
            }
        }
    }

    private void convertFile(
        File par0, Iterable<File> par1, WorldChunkManager par2, int par3, int par4, IProgressUpdate par5
    ) {
        for (File var8 : par1) {
            this.convertChunks(par0, var8, par2, par3, par4, par5);
            par3++;
            int var9 = (int)Math.round(100.0 * par3 / par4);
            par5.setLoadingProgress(var9);
        }
    }

    private void convertChunks(File par0, File par1, WorldChunkManager par2, int par3, int par4, IProgressUpdate par5) {
        try {
            String var7 = par1.getName();
            RegionFile var8 = new RegionFile(par1);
            RegionFile var9 = new RegionFile(
                new File(par0, var7.substring(0, var7.length() - ".mcr".length()) + ".mca")
            );

            for (int var10 = 0; var10 < 32; var10++) {
                for (int var11 = 0; var11 < 32; var11++) {
                    if (var8.isChunkSaved(var10, var11) && !var9.isChunkSaved(var10, var11)) {
                        DataInputStream var12 = var8.getChunkDataInputStream(var10, var11);
                        if (var12 == null) {
                            logger.warn("Failed to fetch input stream");
                        } else {
                            NBTTagCompound var13 = CompressedStreamTools.read(var12);
                            var12.close();
                            NBTTagCompound var14 = var13.getCompoundTag("Level");
                            ChunkLoader.AnvilConverterData var15 = ChunkLoader.load(var14);
                            NBTTagCompound var16 = new NBTTagCompound();
                            NBTTagCompound var17 = new NBTTagCompound();
                            var16.setTag("Level", var17);
                            ChunkLoader.convertToAnvilFormat(var15, var17, par2);
                            DataOutputStream var18 = var9.getChunkDataOutputStream(var10, var11);
                            CompressedStreamTools.write(var16, var18);
                            var18.close();
                        }
                    }
                }

                int var20 = (int)Math.round(100.0 * (par3 * 1024) / (par4 * 1024));
                int var21 = (int)Math.round(100.0 * ((var10 + 1) * 32 + par3 * 1024) / (par4 * 1024));
                if (var21 > var20) {
                    par5.setLoadingProgress(var21);
                }
            }

            var8.close();
            var9.close();
        } catch (IOException var19) {
            var19.printStackTrace();
        }
    }

    private void addRegionFilesToCollection(File par0, Collection<File> par1) {
        File var3 = new File(par0, "region");
        File[] var4 = var3.listFiles(new FilenameFilter() {
            @Override
            public boolean accept(File par0, String par1x) {
                return par1x.endsWith(".mcr");
            }
        });
        if (var4 != null) {
            Collections.addAll(par1, var4);
        }
    }
}
