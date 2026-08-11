package net.minecraft.world.storage;

import java.util.concurrent.Callable;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.GameRules;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldType;

public class WorldInfo {
    public static final EnumDifficulty DEFAULT_DIFFICULTY = EnumDifficulty.NORMAL;
    private long randomSeed;
    private WorldType terrainType = WorldType.DEFAULT;
    private String generatorOptions = "";
    private int spawnX;
    private int spawnY;
    private int spawnZ;
    private long totalTime;
    private long worldTime;
    private long lastTimePlayed;
    private long sizeOnDisk;
    private NBTTagCompound playerTag;
    private int dimension;
    private String levelName;
    private int saveVersion;
    private int cleanWeatherTime;
    private boolean raining;
    private int rainTime;
    private boolean thundering;
    private int thunderTime;
    private WorldSettings.GameType theGameType;
    private boolean mapFeaturesEnabled;
    private boolean hardcore;
    private boolean allowCommands;
    private boolean initialized;
    private EnumDifficulty difficulty;
    private boolean difficultyLocked;
    private double borderCenterX = 0.0;
    private double borderCenterZ = 0.0;
    private double borderSize = 6.0E7;
    private long borderSizeLerpTime = 0L;
    private double borderSizeLerpTarget = 0.0;
    private double borderSafeZone = 5.0;
    private double borderDamagePerBlock = 0.2;
    private int borderWarningDistance = 5;
    private int borderWarningTime = 15;
    private GameRules theGameRules = new GameRules();

    protected WorldInfo() {
    }

    public WorldInfo(NBTTagCompound par0) {
        this.randomSeed = par0.getLong("RandomSeed");
        if (par0.hasKey("generatorName", 8)) {
            String var2 = par0.getString("generatorName");
            this.terrainType = WorldType.parseWorldType(var2);
            if (this.terrainType == null) {
                this.terrainType = WorldType.DEFAULT;
            } else if (this.terrainType.isVersioned()) {
                int var3 = 0;
                if (par0.hasKey("generatorVersion", 99)) {
                    var3 = par0.getInteger("generatorVersion");
                }

                this.terrainType = this.terrainType.getWorldTypeForGeneratorVersion(var3);
            }

            if (par0.hasKey("generatorOptions", 8)) {
                this.generatorOptions = par0.getString("generatorOptions");
            }
        }

        this.theGameType = WorldSettings.GameType.getByID(par0.getInteger("GameType"));
        if (par0.hasKey("MapFeatures", 99)) {
            this.mapFeaturesEnabled = par0.getBoolean("MapFeatures");
        } else {
            this.mapFeaturesEnabled = true;
        }

        this.spawnX = par0.getInteger("SpawnX");
        this.spawnY = par0.getInteger("SpawnY");
        this.spawnZ = par0.getInteger("SpawnZ");
        this.totalTime = par0.getLong("Time");
        if (par0.hasKey("DayTime", 99)) {
            this.worldTime = par0.getLong("DayTime");
        } else {
            this.worldTime = this.totalTime;
        }

        this.lastTimePlayed = par0.getLong("LastPlayed");
        this.sizeOnDisk = par0.getLong("SizeOnDisk");
        this.levelName = par0.getString("LevelName");
        this.saveVersion = par0.getInteger("version");
        this.cleanWeatherTime = par0.getInteger("clearWeatherTime");
        this.rainTime = par0.getInteger("rainTime");
        this.raining = par0.getBoolean("raining");
        this.thunderTime = par0.getInteger("thunderTime");
        this.thundering = par0.getBoolean("thundering");
        this.hardcore = par0.getBoolean("hardcore");
        if (par0.hasKey("initialized", 99)) {
            this.initialized = par0.getBoolean("initialized");
        } else {
            this.initialized = true;
        }

        if (par0.hasKey("allowCommands", 99)) {
            this.allowCommands = par0.getBoolean("allowCommands");
        } else {
            this.allowCommands = this.theGameType == WorldSettings.GameType.CREATIVE;
        }

        if (par0.hasKey("Player", 10)) {
            this.playerTag = par0.getCompoundTag("Player");
            this.dimension = this.playerTag.getInteger("Dimension");
        }

        if (par0.hasKey("GameRules", 10)) {
            this.theGameRules.readFromNBT(par0.getCompoundTag("GameRules"));
        }

        if (par0.hasKey("Difficulty", 99)) {
            this.difficulty = EnumDifficulty.getDifficultyEnum(par0.getByte("Difficulty"));
        }

        if (par0.hasKey("DifficultyLocked", 1)) {
            this.difficultyLocked = par0.getBoolean("DifficultyLocked");
        }

        if (par0.hasKey("BorderCenterX", 99)) {
            this.borderCenterX = par0.getDouble("BorderCenterX");
        }

        if (par0.hasKey("BorderCenterZ", 99)) {
            this.borderCenterZ = par0.getDouble("BorderCenterZ");
        }

        if (par0.hasKey("BorderSize", 99)) {
            this.borderSize = par0.getDouble("BorderSize");
        }

        if (par0.hasKey("BorderSizeLerpTime", 99)) {
            this.borderSizeLerpTime = par0.getLong("BorderSizeLerpTime");
        }

        if (par0.hasKey("BorderSizeLerpTarget", 99)) {
            this.borderSizeLerpTarget = par0.getDouble("BorderSizeLerpTarget");
        }

        if (par0.hasKey("BorderSafeZone", 99)) {
            this.borderSafeZone = par0.getDouble("BorderSafeZone");
        }

        if (par0.hasKey("BorderDamagePerBlock", 99)) {
            this.borderDamagePerBlock = par0.getDouble("BorderDamagePerBlock");
        }

        if (par0.hasKey("BorderWarningBlocks", 99)) {
            this.borderWarningDistance = par0.getInteger("BorderWarningBlocks");
        }

        if (par0.hasKey("BorderWarningTime", 99)) {
            this.borderWarningTime = par0.getInteger("BorderWarningTime");
        }
    }

    public WorldInfo(WorldSettings par0, String par1) {
        this.populateFromWorldSettings(par0);
        this.levelName = par1;
        this.difficulty = DEFAULT_DIFFICULTY;
        this.initialized = false;
    }

    public void populateFromWorldSettings(WorldSettings par0) {
        this.randomSeed = par0.getSeed();
        this.theGameType = par0.getGameType();
        this.mapFeaturesEnabled = par0.isMapFeaturesEnabled();
        this.hardcore = par0.getHardcoreEnabled();
        this.terrainType = par0.getTerrainType();
        this.generatorOptions = par0.getWorldName();
        this.allowCommands = par0.areCommandsAllowed();
    }

    public WorldInfo(WorldInfo par0) {
        this.randomSeed = par0.randomSeed;
        this.terrainType = par0.terrainType;
        this.generatorOptions = par0.generatorOptions;
        this.theGameType = par0.theGameType;
        this.mapFeaturesEnabled = par0.mapFeaturesEnabled;
        this.spawnX = par0.spawnX;
        this.spawnY = par0.spawnY;
        this.spawnZ = par0.spawnZ;
        this.totalTime = par0.totalTime;
        this.worldTime = par0.worldTime;
        this.lastTimePlayed = par0.lastTimePlayed;
        this.sizeOnDisk = par0.sizeOnDisk;
        this.playerTag = par0.playerTag;
        this.dimension = par0.dimension;
        this.levelName = par0.levelName;
        this.saveVersion = par0.saveVersion;
        this.rainTime = par0.rainTime;
        this.raining = par0.raining;
        this.thunderTime = par0.thunderTime;
        this.thundering = par0.thundering;
        this.hardcore = par0.hardcore;
        this.allowCommands = par0.allowCommands;
        this.initialized = par0.initialized;
        this.theGameRules = par0.theGameRules;
        this.difficulty = par0.difficulty;
        this.difficultyLocked = par0.difficultyLocked;
        this.borderCenterX = par0.borderCenterX;
        this.borderCenterZ = par0.borderCenterZ;
        this.borderSize = par0.borderSize;
        this.borderSizeLerpTime = par0.borderSizeLerpTime;
        this.borderSizeLerpTarget = par0.borderSizeLerpTarget;
        this.borderSafeZone = par0.borderSafeZone;
        this.borderDamagePerBlock = par0.borderDamagePerBlock;
        this.borderWarningTime = par0.borderWarningTime;
        this.borderWarningDistance = par0.borderWarningDistance;
    }

    public NBTTagCompound getNBTTagCompound() {
        NBTTagCompound var1 = new NBTTagCompound();
        this.updateTagCompound(var1, this.playerTag);
        return var1;
    }

    public NBTTagCompound cloneNBTCompound(NBTTagCompound par0) {
        NBTTagCompound var2 = new NBTTagCompound();
        this.updateTagCompound(var2, par0);
        return var2;
    }

    private void updateTagCompound(NBTTagCompound par0, NBTTagCompound par1) {
        par0.setLong("RandomSeed", this.randomSeed);
        par0.setString("generatorName", this.terrainType.getWorldTypeName());
        par0.setInteger("generatorVersion", this.terrainType.getGeneratorVersion());
        par0.setString("generatorOptions", this.generatorOptions);
        par0.setInteger("GameType", this.theGameType.getID());
        par0.setBoolean("MapFeatures", this.mapFeaturesEnabled);
        par0.setInteger("SpawnX", this.spawnX);
        par0.setInteger("SpawnY", this.spawnY);
        par0.setInteger("SpawnZ", this.spawnZ);
        par0.setLong("Time", this.totalTime);
        par0.setLong("DayTime", this.worldTime);
        par0.setLong("SizeOnDisk", this.sizeOnDisk);
        par0.setLong("LastPlayed", MinecraftServer.getCurrentTimeMillis());
        par0.setString("LevelName", this.levelName);
        par0.setInteger("version", this.saveVersion);
        par0.setInteger("clearWeatherTime", this.cleanWeatherTime);
        par0.setInteger("rainTime", this.rainTime);
        par0.setBoolean("raining", this.raining);
        par0.setInteger("thunderTime", this.thunderTime);
        par0.setBoolean("thundering", this.thundering);
        par0.setBoolean("hardcore", this.hardcore);
        par0.setBoolean("allowCommands", this.allowCommands);
        par0.setBoolean("initialized", this.initialized);
        par0.setDouble("BorderCenterX", this.borderCenterX);
        par0.setDouble("BorderCenterZ", this.borderCenterZ);
        par0.setDouble("BorderSize", this.borderSize);
        par0.setLong("BorderSizeLerpTime", this.borderSizeLerpTime);
        par0.setDouble("BorderSafeZone", this.borderSafeZone);
        par0.setDouble("BorderDamagePerBlock", this.borderDamagePerBlock);
        par0.setDouble("BorderSizeLerpTarget", this.borderSizeLerpTarget);
        par0.setDouble("BorderWarningBlocks", this.borderWarningDistance);
        par0.setDouble("BorderWarningTime", this.borderWarningTime);
        if (this.difficulty != null) {
            par0.setByte("Difficulty", (byte)this.difficulty.getDifficultyId());
        }

        par0.setBoolean("DifficultyLocked", this.difficultyLocked);
        par0.setTag("GameRules", this.theGameRules.writeToNBT());
        if (par1 != null) {
            par0.setTag("Player", par1);
        }
    }

    public long getSeed() {
        return this.randomSeed;
    }

    public int getSpawnX() {
        return this.spawnX;
    }

    public int getSpawnY() {
        return this.spawnY;
    }

    public int getSpawnZ() {
        return this.spawnZ;
    }

    public long getWorldTotalTime() {
        return this.totalTime;
    }

    public long getWorldTime() {
        return this.worldTime;
    }

    public long getSizeOnDisk() {
        return this.sizeOnDisk;
    }

    public NBTTagCompound getPlayerNBTTagCompound() {
        return this.playerTag;
    }

    public void setSpawnX(int par0) {
        this.spawnX = par0;
    }

    public void setSpawnY(int par0) {
        this.spawnY = par0;
    }

    public void setSpawnZ(int par0) {
        this.spawnZ = par0;
    }

    public void setWorldTotalTime(long par0) {
        this.totalTime = par0;
    }

    public void setWorldTime(long par0) {
        this.worldTime = par0;
    }

    public void setSpawn(BlockPos par0) {
        this.spawnX = par0.getX();
        this.spawnY = par0.getY();
        this.spawnZ = par0.getZ();
    }

    public String getWorldName() {
        return this.levelName;
    }

    public void setWorldName(String par0) {
        this.levelName = par0;
    }

    public int getSaveVersion() {
        return this.saveVersion;
    }

    public void setSaveVersion(int par0) {
        this.saveVersion = par0;
    }

    public long getLastTimePlayed() {
        return this.lastTimePlayed;
    }

    public int getCleanWeatherTime() {
        return this.cleanWeatherTime;
    }

    public void setCleanWeatherTime(int par0) {
        this.cleanWeatherTime = par0;
    }

    public boolean isThundering() {
        return this.thundering;
    }

    public void setThundering(boolean par0) {
        this.thundering = par0;
    }

    public int getThunderTime() {
        return this.thunderTime;
    }

    public void setThunderTime(int par0) {
        this.thunderTime = par0;
    }

    public boolean isRaining() {
        return this.raining;
    }

    public void setRaining(boolean par0) {
        this.raining = par0;
    }

    public int getRainTime() {
        return this.rainTime;
    }

    public void setRainTime(int par0) {
        this.rainTime = par0;
    }

    public WorldSettings.GameType getGameType() {
        return this.theGameType;
    }

    public boolean isMapFeaturesEnabled() {
        return this.mapFeaturesEnabled;
    }

    public void setMapFeaturesEnabled(boolean par0) {
        this.mapFeaturesEnabled = par0;
    }

    public void setGameType(WorldSettings.GameType par0) {
        this.theGameType = par0;
    }

    public boolean isHardcoreModeEnabled() {
        return this.hardcore;
    }

    public void setHardcore(boolean par0) {
        this.hardcore = par0;
    }

    public WorldType getTerrainType() {
        return this.terrainType;
    }

    public void setTerrainType(WorldType par0) {
        this.terrainType = par0;
    }

    public String getGeneratorOptions() {
        return this.generatorOptions;
    }

    public boolean areCommandsAllowed() {
        return this.allowCommands;
    }

    public void setAllowCommands(boolean par0) {
        this.allowCommands = par0;
    }

    public boolean isInitialized() {
        return this.initialized;
    }

    public void setServerInitialized(boolean par0) {
        this.initialized = par0;
    }

    public GameRules getGameRulesInstance() {
        return this.theGameRules;
    }

    public double getBorderCenterX() {
        return this.borderCenterX;
    }

    public double getBorderCenterZ() {
        return this.borderCenterZ;
    }

    public double getBorderSize() {
        return this.borderSize;
    }

    public void setBorderSize(double par0) {
        this.borderSize = par0;
    }

    public long getBorderLerpTime() {
        return this.borderSizeLerpTime;
    }

    public void setBorderLerpTime(long par0) {
        this.borderSizeLerpTime = par0;
    }

    public double getBorderLerpTarget() {
        return this.borderSizeLerpTarget;
    }

    public void setBorderLerpTarget(double par0) {
        this.borderSizeLerpTarget = par0;
    }

    public void getBorderCenterZ(double par0) {
        this.borderCenterZ = par0;
    }

    public void getBorderCenterX(double par0) {
        this.borderCenterX = par0;
    }

    public double getBorderSafeZone() {
        return this.borderSafeZone;
    }

    public void setBorderSafeZone(double par0) {
        this.borderSafeZone = par0;
    }

    public double getBorderDamagePerBlock() {
        return this.borderDamagePerBlock;
    }

    public void setBorderDamagePerBlock(double par0) {
        this.borderDamagePerBlock = par0;
    }

    public int getBorderWarningDistance() {
        return this.borderWarningDistance;
    }

    public int getBorderWarningTime() {
        return this.borderWarningTime;
    }

    public void setBorderWarningDistance(int par0) {
        this.borderWarningDistance = par0;
    }

    public void setBorderWarningTime(int par0) {
        this.borderWarningTime = par0;
    }

    public EnumDifficulty getDifficulty() {
        return this.difficulty;
    }

    public void setDifficulty(EnumDifficulty par0) {
        this.difficulty = par0;
    }

    public boolean isDifficultyLocked() {
        return this.difficultyLocked;
    }

    public void setDifficultyLocked(boolean par0) {
        this.difficultyLocked = par0;
    }

    public void addToCrashReport(CrashReportCategory par0) {
        par0.addCrashSectionCallable("Level seed", new Callable<String>() {
            public String call() throws Exception {
                return String.valueOf(WorldInfo.this.getSeed());
            }
        });
        par0.addCrashSectionCallable(
            "Level generator",
            new Callable<String>() {
                public String call() throws Exception {
                    return String.format(
                        "ID %02d - %s, ver %d. Features enabled: %b",
                        WorldInfo.this.terrainType.getWorldTypeID(),
                        WorldInfo.this.terrainType.getWorldTypeName(),
                        WorldInfo.this.terrainType.getGeneratorVersion(),
                        WorldInfo.this.mapFeaturesEnabled
                    );
                }
            }
        );
        par0.addCrashSectionCallable("Level generator options", new Callable<String>() {
            public String call() throws Exception {
                return WorldInfo.this.generatorOptions;
            }
        });
        par0.addCrashSectionCallable(
            "Level spawn location",
            new Callable<String>() {
                public String call() throws Exception {
                    return CrashReportCategory.getCoordinateInfo(
                        WorldInfo.this.spawnX, WorldInfo.this.spawnY, WorldInfo.this.spawnZ
                    );
                }
            }
        );
        par0.addCrashSectionCallable("Level time", new Callable<String>() {
            public String call() throws Exception {
                return String.format("%d game time, %d day time", WorldInfo.this.totalTime, WorldInfo.this.worldTime);
            }
        });
        par0.addCrashSectionCallable("Level dimension", new Callable<String>() {
            public String call() throws Exception {
                return String.valueOf(WorldInfo.this.dimension);
            }
        });
        par0.addCrashSectionCallable("Level storage version", new Callable<String>() {
            public String call() throws Exception {
                String var1 = "Unknown?";

                try {
                    switch (WorldInfo.this.saveVersion) {
                        case 19132:
                            var1 = "McRegion";
                            break;
                        case 19133:
                            var1 = "Anvil";
                    }
                } catch (Throwable var3) {
                }

                return String.format("0x%05X - %s", WorldInfo.this.saveVersion, var1);
            }
        });
        par0.addCrashSectionCallable(
            "Level weather",
            new Callable<String>() {
                public String call() throws Exception {
                    return String.format(
                        "Rain time: %d (now: %b), thunder time: %d (now: %b)",
                        WorldInfo.this.rainTime,
                        WorldInfo.this.raining,
                        WorldInfo.this.thunderTime,
                        WorldInfo.this.thundering
                    );
                }
            }
        );
        par0.addCrashSectionCallable(
            "Level game mode",
            new Callable<String>() {
                public String call() throws Exception {
                    return String.format(
                        "Game mode: %s (ID %d). Hardcore: %b. Cheats: %b",
                        WorldInfo.this.theGameType.getName(),
                        WorldInfo.this.theGameType.getID(),
                        WorldInfo.this.hardcore,
                        WorldInfo.this.allowCommands
                    );
                }
            }
        );
    }
}
