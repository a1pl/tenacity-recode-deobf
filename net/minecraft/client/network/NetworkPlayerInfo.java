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

   public NetworkPlayerInfo(GameProfile var1) {
      this.gameProfile = var1;
   }

   public NetworkPlayerInfo(S38PacketPlayerListItem.AddPlayerData var1) {
      this.gameProfile = var1.getProfile();
      this.gameType = var1.getGameMode();
      this.responseTime = var1.getPing();
      this.displayName = var1.getDisplayName();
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

   protected void setGameType(WorldSettings.GameType var1) {
      this.gameType = var1;
   }

   protected void setResponseTime(int var1) {
      this.responseTime = var1;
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

      return (ResourceLocation)MoreObjects.firstNonNull(this.locationSkin, DefaultPlayerSkin.getDefaultSkin(this.gameProfile.getId()));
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
            Minecraft.getMinecraft().getSkinManager().loadProfileTextures(this.gameProfile, new SkinManager.SkinAvailableCallback() {
               @Override
               public void skinAvailable(Type var1, ResourceLocation var2, MinecraftProfileTexture var3) {
                  switch (var1) {
                     case SKIN:
                        NetworkPlayerInfo.this.locationSkin = var2;
                        NetworkPlayerInfo.this.skinType = var3.getMetadata("model");
                        if (NetworkPlayerInfo.this.skinType == null) {
                           NetworkPlayerInfo.this.skinType = "default";
                        }
                        break;
                     case CAPE:
                        NetworkPlayerInfo.this.locationCape = var2;
                  }
               }
            }, true);
         }
      }
   }

   public void setDisplayName(IChatComponent var1) {
      this.displayName = var1;
   }

   public IChatComponent getDisplayName() {
      return this.displayName;
   }

   public int func_178835_l() {
      return this.field_178873_i;
   }

   public void func_178836_b(int var1) {
      this.field_178873_i = var1;
   }

   public int func_178860_m() {
      return this.field_178870_j;
   }

   public void func_178857_c(int var1) {
      this.field_178870_j = var1;
   }

   public long func_178847_n() {
      return this.field_178871_k;
   }

   public void func_178846_a(long var1) {
      this.field_178871_k = var1;
   }

   public long func_178858_o() {
      return this.field_178868_l;
   }

   public void func_178844_b(long var1) {
      this.field_178868_l = var1;
   }

   public long func_178855_p() {
      return this.field_178869_m;
   }

   public void func_178843_c(long var1) {
      this.field_178869_m = var1;
   }
}
