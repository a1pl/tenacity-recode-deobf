package net.minecraft.client.resources.data;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.JsonUtils;

public class PackMetadataSectionSerializer
    extends BaseMetadataSectionSerializer<PackMetadataSection>
    implements JsonSerializer<PackMetadataSection> {
    public PackMetadataSection deserialize(JsonElement par0, Type par1, JsonDeserializationContext par2) throws JsonParseException {
        JsonObject var4 = par0.getAsJsonObject();
        IChatComponent var5 = (IChatComponent)par2.deserialize(var4.get("description"), IChatComponent.class);
        if (var5 == null) {
            throw new JsonParseException("Invalid/missing description!");
        }

        int var6 = JsonUtils.getInt(var4, "pack_format");
        return new PackMetadataSection(var5, var6);
    }

    public JsonElement serialize(PackMetadataSection par0, Type par1, JsonSerializationContext par2) {
        JsonObject var4 = new JsonObject();
        var4.addProperty("pack_format", par0.getPackFormat());
        var4.add("description", par2.serialize(par0.getPackDescription()));
        return var4;
    }

    @Override
    public String getSectionName() {
        return "pack";
    }
}
