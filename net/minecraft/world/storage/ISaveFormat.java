package net.minecraft.world.storage;

import java.util.List;
import net.minecraft.client.AnvilConverterException;
import net.minecraft.util.IProgressUpdate;

public interface ISaveFormat {
    String getName();

    ISaveHandler getSaveLoader(String par0, boolean par1);

    List<SaveFormatComparator> getSaveList() throws AnvilConverterException;

    void flushCache();

    WorldInfo getWorldInfo(String par0);

    boolean isNewLevelIdAcceptable(String par0);

    boolean deleteWorldDirectory(String par0);

    void renameWorld(String par0, String par1);

    boolean isConvertible(String par0);

    boolean isOldMapFormat(String par0);

    boolean convertMapFormat(String par0, IProgressUpdate par1);

    boolean canLoadWorld(String par0);
}
