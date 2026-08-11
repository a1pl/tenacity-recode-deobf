package net.minecraft.network;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import net.minecraft.util.JsonUtils;

public class ServerStatusResponse$MinecraftProtocolVersionIdentifier$Serializer
    implements JsonDeserializer<ServerStatusResponse.MinecraftProtocolVersionIdentifier>,
    JsonSerializer<ServerStatusResponse.MinecraftProtocolVersionIdentifier> {
    public ServerStatusResponse.MinecraftProtocolVersionIdentifier deserialize(
        JsonElement par0, Type par1, JsonDeserializationContext par2
    ) throws JsonParseException {
        JsonObject var4 = JsonUtils.getJsonObject(par0, "version");
        return new ServerStatusResponse.MinecraftProtocolVersionIdentifier(
            JsonUtils.getString(var4, "name"), JsonUtils.getInt(var4, "protocol")
        );
    }

    public JsonElement serialize(
        ServerStatusResponse.MinecraftProtocolVersionIdentifier par0, Type par1, JsonSerializationContext par2
    ) {
        JsonObject var4 = new JsonObject();
        var4.addProperty("name", par0.getName());
        var4.addProperty("protocol", par0.getProtocol());
        return var4;
    }
}
