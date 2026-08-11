package net.minecraft.client.renderer.block.model;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import net.minecraft.client.resources.model.ModelRotation;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;

public class ModelBlockDefinition$Variant$Deserializer implements JsonDeserializer<ModelBlockDefinition.Variant> {
    public ModelBlockDefinition.Variant deserialize(JsonElement par0, Type par1, JsonDeserializationContext par2) throws JsonParseException {
        JsonObject var4 = par0.getAsJsonObject();
        String var5 = this.parseModel(var4);
        ModelRotation var6 = this.parseRotation(var4);
        boolean var7 = this.parseUvLock(var4);
        int var8 = this.parseWeight(var4);
        return new ModelBlockDefinition.Variant(this.makeModelLocation(var5), var6, var7, var8);
    }

    private ResourceLocation makeModelLocation(String par0) {
        ResourceLocation var2 = new ResourceLocation(par0);
        return new ResourceLocation(var2.getResourceDomain(), "block/" + var2.getResourcePath());
    }

    private boolean parseUvLock(JsonObject par0) {
        return JsonUtils.getBoolean(par0, "uvlock", false);
    }

    protected ModelRotation parseRotation(JsonObject par0) {
        int var2 = JsonUtils.getInt(par0, "x", 0);
        int var3 = JsonUtils.getInt(par0, "y", 0);
        ModelRotation var4 = ModelRotation.getModelRotation(var2, var3);
        if (var4 == null) {
            throw new JsonParseException("Invalid BlockModelRotation x: " + var2 + ", y: " + var3);
        } else {
            return var4;
        }
    }

    protected String parseModel(JsonObject par0) {
        return JsonUtils.getString(par0, "model");
    }

    protected int parseWeight(JsonObject par0) {
        return JsonUtils.getInt(par0, "weight", 1);
    }
}
