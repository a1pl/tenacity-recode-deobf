package net.minecraft.client.resources.data;

import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.ArrayList;
import net.minecraft.util.JsonUtils;
import org.apache.commons.lang3.Validate;

public class AnimationMetadataSectionSerializer
    extends BaseMetadataSectionSerializer<AnimationMetadataSection>
    implements JsonSerializer<AnimationMetadataSection> {
    public AnimationMetadataSection deserialize(JsonElement par0, Type par1, JsonDeserializationContext par2) throws JsonParseException {
        ArrayList var4 = Lists.newArrayList();
        JsonObject var5 = JsonUtils.getJsonObject(par0, "metadata section");
        int var6 = JsonUtils.getInt(var5, "frametime", 1);
        if (var6 != 1) {
            Validate.inclusiveBetween(1L, 2147483647L, var6, "Invalid default frame time");
        }

        if (var5.has("frames")) {
            try {
                JsonArray var7 = JsonUtils.getJsonArray(var5, "frames");

                for (int var8 = 0; var8 < var7.size(); var8++) {
                    JsonElement var9 = var7.get(var8);
                    AnimationFrame var10 = this.parseAnimationFrame(var8, var9);
                    if (var10 != null) {
                        var4.add(var10);
                    }
                }
            } catch (ClassCastException var11) {
                throw new JsonParseException(
                    "Invalid animation->frames: expected array, was " + var5.get("frames"), var11
                );
            }
        }

        int var12 = JsonUtils.getInt(var5, "width", -1);
        int var13 = JsonUtils.getInt(var5, "height", -1);
        if (var12 != -1) {
            Validate.inclusiveBetween(1L, 2147483647L, var12, "Invalid width");
        }

        if (var13 != -1) {
            Validate.inclusiveBetween(1L, 2147483647L, var13, "Invalid height");
        }

        boolean var14 = JsonUtils.getBoolean(var5, "interpolate", false);
        return new AnimationMetadataSection(var4, var12, var13, var6, var14);
    }

    private AnimationFrame parseAnimationFrame(int par0, JsonElement par1) {
        if (par1.isJsonPrimitive()) {
            return new AnimationFrame(JsonUtils.getInt(par1, "frames[" + par0 + "]"));
        }

        if (par1.isJsonObject()) {
            JsonObject var3 = JsonUtils.getJsonObject(par1, "frames[" + par0 + "]");
            int var4 = JsonUtils.getInt(var3, "time", -1);
            if (var3.has("time")) {
                Validate.inclusiveBetween(1L, 2147483647L, var4, "Invalid frame time");
            }

            int var5 = JsonUtils.getInt(var3, "index");
            Validate.inclusiveBetween(0L, 2147483647L, var5, "Invalid frame index");
            return new AnimationFrame(var5, var4);
        } else {
            return null;
        }
    }

    public JsonElement serialize(AnimationMetadataSection par0, Type par1, JsonSerializationContext par2) {
        JsonObject var4 = new JsonObject();
        var4.addProperty("frametime", par0.getFrameTime());
        if (par0.getFrameWidth() != -1) {
            var4.addProperty("width", par0.getFrameWidth());
        }

        if (par0.getFrameHeight() != -1) {
            var4.addProperty("height", par0.getFrameHeight());
        }

        if (par0.getFrameCount() > 0) {
            JsonArray var5 = new JsonArray();

            for (int var6 = 0; var6 < par0.getFrameCount(); var6++) {
                if (par0.frameHasTime(var6)) {
                    JsonObject var7 = new JsonObject();
                    var7.addProperty("index", par0.getFrameIndex(var6));
                    var7.addProperty("time", par0.getFrameTimeSingle(var6));
                    var5.add(var7);
                } else {
                    var5.add(new JsonPrimitive(par0.getFrameIndex(var6)));
                }
            }

            var4.add("frames", var5);
        }

        return var4;
    }

    @Override
    public String getSectionName() {
        return "animation";
    }
}
