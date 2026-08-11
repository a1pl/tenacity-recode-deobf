package net.minecraft.world.chunk.storage;

import java.io.File;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.WorldProviderEnd;
import net.minecraft.world.WorldProviderHell;
import net.minecraft.world.storage.SaveHandler;
import net.minecraft.world.storage.ThreadedFileIOBase;
import net.minecraft.world.storage.WorldInfo;

public class AnvilSaveHandler extends SaveHandler {
    public AnvilSaveHandler(File par0, String par1, boolean par2) {
        super(par0, par1, par2);
    }

    @Override
    public IChunkLoader getChunkLoader(WorldProvider par0) {
        File var2 = this.getWorldDirectory();
        if (par0 instanceof WorldProviderHell) {
            File var4 = new File(var2, "DIM-1");
            var4.mkdirs();
            return new AnvilChunkLoader(var4);
        } else if (par0 instanceof WorldProviderEnd) {
            File var3 = new File(var2, "DIM1");
            var3.mkdirs();
            return new AnvilChunkLoader(var3);
        } else {
            return new AnvilChunkLoader(var2);
        }
    }

    @Override
    public void saveWorldInfoWithPlayer(WorldInfo par0, NBTTagCompound par1) {
        par0.setSaveVersion(19133);
        super.saveWorldInfoWithPlayer(par0, par1);
    }

    @Override
    public void flush() {
        try {
            ThreadedFileIOBase.getThreadedIOInstance().waitForFinish();
        } catch (InterruptedException var2) {
            var2.printStackTrace();
        }

        RegionFileCache.clearRegionFileReferences();
    }
}
