package net.minecraft.network;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.mojang.authlib.GameProfile;
import java.lang.reflect.Type;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.JsonUtils;

public class ServerStatusResponse {
    private IChatComponent serverMotd;
    private ServerStatusResponse.PlayerCountData playerCount;
    private ServerStatusResponse.MinecraftProtocolVersionIdentifier protocolVersion;
    private String favicon;

    public IChatComponent getServerDescription() {
        return this.serverMotd;
    }

    public void setServerDescription(IChatComponent par0) {
        this.serverMotd = par0;
    }

    public ServerStatusResponse.PlayerCountData getPlayerCountData() {
        return this.playerCount;
    }

    public void setPlayerCountData(ServerStatusResponse.PlayerCountData par0) {
        this.playerCount = par0;
    }

    public ServerStatusResponse.MinecraftProtocolVersionIdentifier getProtocolVersionInfo() {
        return this.protocolVersion;
    }

    public void setProtocolVersionInfo(ServerStatusResponse.MinecraftProtocolVersionIdentifier par0) {
        this.protocolVersion = par0;
    }

    public void setFavicon(String par0) {
        this.favicon = par0;
    }

    public String getFavicon() {
        return this.favicon;
    }

    public static class MinecraftProtocolVersionIdentifier {
        private final String name;
        private final int protocol;

        public MinecraftProtocolVersionIdentifier(String par0, int par1) {
            this.name = par0;
            this.protocol = par1;
        }

        public String getName() {
            return this.name;
        }

        public int getProtocol() {
            return this.protocol;
        }
    }

    public static class PlayerCountData {
        private final int maxPlayers;
        private final int onlinePlayerCount;
        private GameProfile[] players;

        public PlayerCountData(int par0, int par1) {
            this.maxPlayers = par0;
            this.onlinePlayerCount = par1;
        }

        public int getMaxPlayers() {
            return this.maxPlayers;
        }

        public int getOnlinePlayerCount() {
            return this.onlinePlayerCount;
        }

        public GameProfile[] getPlayers() {
            return this.players;
        }

        public void setPlayers(GameProfile[] par0) {
            this.players = par0;
        }
    }

    public static class Serializer
        implements JsonDeserializer<ServerStatusResponse>,
        JsonSerializer<ServerStatusResponse> {
        public ServerStatusResponse deserialize(JsonElement par0, Type par1, JsonDeserializationContext par2) throws JsonParseException {
            JsonObject var4 = JsonUtils.getJsonObject(par0, "status");
            ServerStatusResponse var5 = new ServerStatusResponse();
            if (var4.has("description")) {
                var5.setServerDescription(
                    (IChatComponent)par2.deserialize(var4.get("description"), IChatComponent.class)
                );
            }

            if (var4.has("players")) {
                var5.setPlayerCountData(
                    (ServerStatusResponse.PlayerCountData)par2.deserialize(
                        var4.get("players"), ServerStatusResponse.PlayerCountData.class
                    )
                );
            }

            if (var4.has("version")) {
                var5.setProtocolVersionInfo(
                    (ServerStatusResponse.MinecraftProtocolVersionIdentifier)par2.deserialize(
                        var4.get("version"), ServerStatusResponse.MinecraftProtocolVersionIdentifier.class
                    )
                );
            }

            if (var4.has("favicon")) {
                var5.setFavicon(JsonUtils.getString(var4, "favicon"));
            }

            return var5;
        }

        public JsonElement serialize(ServerStatusResponse par0, Type par1, JsonSerializationContext par2) {
            JsonObject var4 = new JsonObject();
            if (par0.getServerDescription() != null) {
                var4.add("description", par2.serialize(par0.getServerDescription()));
            }

            if (par0.getPlayerCountData() != null) {
                var4.add("players", par2.serialize(par0.getPlayerCountData()));
            }

            if (par0.getProtocolVersionInfo() != null) {
                var4.add("version", par2.serialize(par0.getProtocolVersionInfo()));
            }

            if (par0.getFavicon() != null) {
                var4.addProperty("favicon", par0.getFavicon());
            }

            return var4;
        }
    }
}
