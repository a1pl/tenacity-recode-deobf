package net.minecraft.world;

import net.minecraft.entity.player.PlayerCapabilities;
import net.minecraft.world.storage.WorldInfo;

public final class WorldSettings {
    private final long seed;
    private final WorldSettings.GameType theGameType;
    private final boolean mapFeaturesEnabled;
    private final boolean hardcoreEnabled;
    private final WorldType terrainType;
    private boolean commandsAllowed;
    private boolean bonusChestEnabled;
    private String worldName = "";

    public WorldSettings(long par0, WorldSettings.GameType par1, boolean par2, boolean par3, WorldType par4) {
        this.seed = par0;
        this.theGameType = par2;
        this.mapFeaturesEnabled = par3;
        this.hardcoreEnabled = (boolean)par4;
        this.terrainType = par4;
    }

    public WorldSettings(WorldInfo par0) {
        this(
            par0.getSeed(),
            par0.getGameType(),
            par0.isMapFeaturesEnabled(),
            par0.isHardcoreModeEnabled(),
            par0.getTerrainType()
        );
    }

    public WorldSettings enableBonusChest() {
        this.bonusChestEnabled = true;
        return this;
    }

    public WorldSettings enableCommands() {
        this.commandsAllowed = true;
        return this;
    }

    public WorldSettings setWorldName(String par0) {
        this.worldName = par0;
        return this;
    }

    public boolean isBonusChestEnabled() {
        return this.bonusChestEnabled;
    }

    public long getSeed() {
        return this.seed;
    }

    public WorldSettings.GameType getGameType() {
        return this.theGameType;
    }

    public boolean getHardcoreEnabled() {
        return this.hardcoreEnabled;
    }

    public boolean isMapFeaturesEnabled() {
        return this.mapFeaturesEnabled;
    }

    public WorldType getTerrainType() {
        return this.terrainType;
    }

    public boolean areCommandsAllowed() {
        return this.commandsAllowed;
    }

    public static WorldSettings.GameType getGameTypeById(int par0) {
        return WorldSettings.GameType.getByID(par0);
    }

    public String getWorldName() {
        return this.worldName;
    }

    public enum GameType {
        NOT_SET(-1, ""),
        SURVIVAL(0, "survival"),
        CREATIVE(1, "creative"),
        ADVENTURE(2, "adventure"),
        SPECTATOR(3, "spectator");

        int id;
        String name;

        GameType(int par2, String par3) {
            this.id = par2;
            this.name = par3;
        }

        public int getID() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public void configurePlayerCapabilities(PlayerCapabilities par0) {
            if (this == CREATIVE) {
                par0.allowFlying = true;
                par0.isCreativeMode = true;
                par0.disableDamage = true;
            } else if (this == SPECTATOR) {
                par0.allowFlying = true;
                par0.isCreativeMode = false;
                par0.disableDamage = true;
                par0.isFlying = true;
            } else {
                par0.allowFlying = false;
                par0.isCreativeMode = false;
                par0.disableDamage = false;
                par0.isFlying = false;
            }

            par0.allowEdit = !this.isAdventure();
        }

        public boolean isAdventure() {
            return this == ADVENTURE || this == SPECTATOR;
        }

        public boolean isCreative() {
            return this == CREATIVE;
        }

        public boolean isSurvivalOrAdventure() {
            return this == SURVIVAL || this == ADVENTURE;
        }

        public static WorldSettings.GameType getByID(int par0) {
            for (WorldSettings.GameType var4 : values()) {
                if (var4.id == par0) {
                    return var4;
                }
            }

            return SURVIVAL;
        }

        public static WorldSettings.GameType getByName(String par0) {
            for (WorldSettings.GameType var4 : values()) {
                if (var4.name.equals(par0)) {
                    return var4;
                }
            }

            return SURVIVAL;
        }
    }
}
