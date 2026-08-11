package net.minecraft.world.chunk.storage;

import com.google.common.collect.Maps;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Map;

public class RegionFileCache {
    private static final Map<File, RegionFile> regionsByFilename = Maps.newHashMap();

    public static synchronized RegionFile createOrLoadRegionFile(File par0, int par1, int par2) {
        File var3 = new File(par0, "region");
        File var4 = new File(var3, "r." + (par1 >> 5) + "." + (par2 >> 5) + ".mca");
        RegionFile var5 = regionsByFilename.get(var4);
        if (var5 != null) {
            return var5;
        }

        if (!var3.exists()) {
            var3.mkdirs();
        }

        if (regionsByFilename.size() >= 256) {
            clearRegionFileReferences();
        }

        RegionFile var6 = new RegionFile(var4);
        regionsByFilename.put(var4, var6);
        return var6;
    }

    public static synchronized void clearRegionFileReferences() {
        for (RegionFile var1 : regionsByFilename.values()) {
            try {
                if (var1 != null) {
                    var1.close();
                }
            } catch (IOException var3) {
                var3.printStackTrace();
            }
        }

        regionsByFilename.clear();
    }

    public static DataInputStream getChunkInputStream(File par0, int par1, int par2) {
        RegionFile var3 = createOrLoadRegionFile(par0, par1, par2);
        return var3.getChunkDataInputStream(par1 & 31, par2 & 31);
    }

    public static DataOutputStream getChunkOutputStream(File par0, int par1, int par2) {
        RegionFile var3 = createOrLoadRegionFile(par0, par1, par2);
        return var3.getChunkDataOutputStream(par1 & 31, par2 & 31);
    }
}
