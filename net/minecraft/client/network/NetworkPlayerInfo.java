package net.minecraft.client.network;

import com.google.common.base.MoreObjects;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.client.resources.SkinManager;
import net.minecraft.network.play.server.S38PacketPlayerListItem;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.WorldSettings;

public class NetworkPlayerInfo {
    private final GameProfile gameProfile;
    private WorldSettings.GameType gameType;
    private int responseTime;
    private boolean playerTexturesLoaded = false;
    private ResourceLocation locationSkin;
    private ResourceLocation locationCape;
    private String skinType;
    private IChatComponent displayName;
    private int field_178873_i = 0;
    private int field_178870_j = 0;
    private long field_178871_k = 0L;
    private long field_178868_l = 0L;
    private long field_178869_m = 0L;

    public NetworkPlayerInfo(GameProfile par0) {
        this.gameProfile = par0;
    }

    public NetworkPlayerInfo(S38PacketPlayerListItem.AddPlayerData par0) {
        this.gameProfile = par0.getProfile();
        this.gameType = par0.getGameMode();
        this.responseTime = par0.getPing();
        this.displayName = par0.getDisplayName();
    }

    public GameProfile getGameProfile() {
        return this.gameProfile;
    }

    public WorldSettings.GameType getGameType() {
        return this.gameType;
    }

    public int getResponseTime() {
        return this.responseTime;
    }

    protected void setGameType(WorldSettings.GameType par0) {
        this.gameType = par0;
    }

    protected void setResponseTime(int par0) {
        this.responseTime = par0;
    }

    public boolean hasLocationSkin() {
        return this.locationSkin != null;
    }

    public String getSkinType() {
        return this.skinType == null ? DefaultPlayerSkin.getSkinType(this.gameProfile.getId()) : this.skinType;
    }

    public ResourceLocation getLocationSkin() {
        if (this.locationSkin == null) {
            this.loadPlayerTextures();
        }

        return (ResourceLocation)MoreObjects.firstNonNull(
            this.locationSkin, DefaultPlayerSkin.getDefaultSkin(this.gameProfile.getId())
        );
    }

    public ResourceLocation getLocationCape() {
        if (this.locationCape == null) {
            this.loadPlayerTextures();
        }

        return this.locationCape;
    }

    public ScorePlayerTeam getPlayerTeam() {
        return Minecraft.getMinecraft().theWorld.getScoreboard().getPlayersTeam(this.getGameProfile().getName());
    }

    protected void loadPlayerTextures() {
        synchronized (this) {
            if (!this.playerTexturesLoaded) {
                this.playerTexturesLoaded = true;
                Minecraft.getMinecraft()
                    .getSkinManager()
                    .loadProfileTextures(this.gameProfile, new SkinManager.SkinAvailableCallback() {
                        @Override
                        public void skinAvailable(Type par0, ResourceLocation par1, MinecraftProfileTexture par2) {
                            switch (par0) {
                                case SKIN:
                                    NetworkPlayerInfo.this.locationSkin = par1;
                                    NetworkPlayerInfo.this.skinType = par2.getMetadata("model");
                                    if (NetworkPlayerInfo.this.skinType == null) {
                                        NetworkPlayerInfo.this.skinType = "default";
                                    }
                                    break;
                                case CAPE:
                                    NetworkPlayerInfo.this.locationCape = par1;
                            }
                        }
                    }, true);
            }
        }
    }

    public void setDisplayName(IChatComponent par0) {
        this.displayName = par0;
    }

    public IChatComponent getDisplayName() {
        return this.displayName;
    }

    public int func_178835_l() {
        return this.field_178873_i;
    }

    public void func_178836_b(int par0) {
        this.field_178873_i = par0;
    }

    public int func_178860_m() {
        return this.field_178870_j;
    }

    public void func_178857_c(int par0) {
        this.field_178870_j = par0;
    }

    public long func_178847_n() {
        return this.field_178871_k;
    }

    public void func_178846_a(long par0) {
        this.field_178871_k = par0;
    }

    public long func_178858_o() {
        return this.field_178868_l;
    }

    public void func_178844_b(long par0) {
        this.field_178868_l = par0;
    }

    public long func_178855_p() {
        return this.field_178869_m;
    }

    public void func_178843_c(long par0) {
        this.field_178869_m = par0;
    }
}
