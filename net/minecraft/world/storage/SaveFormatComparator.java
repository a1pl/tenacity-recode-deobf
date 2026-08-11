package net.minecraft.world.storage;

import net.minecraft.world.WorldSettings;

public class SaveFormatComparator implements Comparable<SaveFormatComparator> {
    private final String fileName;
    private final String displayName;
    private final long lastTimePlayed;
    private final long sizeOnDisk;
    private final boolean requiresConversion;
    private final WorldSettings.GameType theEnumGameType;
    private final boolean hardcore;
    private final boolean cheatsEnabled;

    public SaveFormatComparator(
        String par0,
        String par1,
        long par2,
        long par3,
        WorldSettings.GameType par4,
        boolean par5,
        boolean par6,
        boolean par7
    ) {
        this.fileName = par0;
        this.displayName = par1;
        this.lastTimePlayed = par2;
        this.sizeOnDisk = (long)par4;
        this.theEnumGameType = par6;
        this.requiresConversion = par7;
        this.hardcore = par6;
        this.cheatsEnabled = par7;
    }

    public String getFileName() {
        return this.fileName;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public long getSizeOnDisk() {
        return this.sizeOnDisk;
    }

    public boolean requiresConversion() {
        return this.requiresConversion;
    }

    public long getLastTimePlayed() {
        return this.lastTimePlayed;
    }

    public int compareTo(SaveFormatComparator par0) {
        return this.lastTimePlayed < par0.lastTimePlayed
            ? 1
            : (this.lastTimePlayed > par0.lastTimePlayed ? -1 : this.fileName.compareTo(par0.fileName));
    }

    public WorldSettings.GameType getEnumGameType() {
        return this.theEnumGameType;
    }

    public boolean isHardcoreModeEnabled() {
        return this.hardcore;
    }

    public boolean getCheatsEnabled() {
        return this.cheatsEnabled;
    }
}
