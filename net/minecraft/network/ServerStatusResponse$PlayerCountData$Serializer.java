package net.minecraft.network;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.mojang.authlib.GameProfile;
import java.lang.reflect.Type;
import java.util.UUID;
import net.minecraft.util.JsonUtils;

public class ServerStatusResponse$PlayerCountData$Serializer
    implements JsonDeserializer<ServerStatusResponse.PlayerCountData>,
    JsonSerializer<ServerStatusResponse.PlayerCountData> {
    public ServerStatusResponse.PlayerCountData deserialize(
        JsonElement par0, Type par1, JsonDeserializationContext par2
    ) throws JsonParseException {
        JsonObject var4 = JsonUtils.getJsonObject(par0, "players");
        ServerStatusResponse.PlayerCountData var5 = new ServerStatusResponse.PlayerCountData(
            JsonUtils.getInt(var4, "max"), JsonUtils.getInt(var4, "online")
        );
        if (JsonUtils.isJsonArray(var4, "sample")) {
            JsonArray var6 = JsonUtils.getJsonArray(var4, "sample");
            if (var6.size() > 0) {
                GameProfile[] var7 = new GameProfile[var6.size()];

                for (int var8 = 0; var8 < var7.length; var8++) {
                    JsonObject var9 = JsonUtils.getJsonObject(var6.get(var8), "player[" + var8 + "]");
                    String var10 = JsonUtils.getString(var9, "id");
                    var7[var8] = new GameProfile(UUID.fromString(var10), JsonUtils.getString(var9, "name"));
                }

                var5.setPlayers(var7);
            }
        }

        return var5;
    }

    public JsonElement serialize(ServerStatusResponse.PlayerCountData par0, Type par1, JsonSerializationContext par2) {
        JsonObject var4 = new JsonObject();
        var4.addProperty("max", par0.getMaxPlayers());
        var4.addProperty("online", par0.getOnlinePlayerCount());
        if (par0.getPlayers() != null && par0.getPlayers().length > 0) {
            JsonArray var5 = new JsonArray();

            for (int var6 = 0; var6 < par0.getPlayers().length; var6++) {
                JsonObject var7 = new JsonObject();
                UUID var8 = par0.getPlayers()[var6].getId();
                var7.addProperty("id", var8 == null ? "" : var8.toString());
                var7.addProperty("name", par0.getPlayers()[var6].getName());
                var5.add(var7);
            }

            var4.add("sample", var5);
        }

        return var4;
    }
}
