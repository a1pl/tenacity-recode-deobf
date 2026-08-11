package net.minecraft.client.renderer.block.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import net.minecraft.util.JsonUtils;

public class BlockFaceUV {
    public float[] uvs;
    public final int rotation;

    public BlockFaceUV(float[] par0, int par1) {
        this.uvs = par0;
        this.rotation = par1;
    }

    public float func_178348_a(int par0) {
        if (this.uvs == null) {
            throw new NullPointerException("uvs");
        }

        int var2 = this.func_178347_d(par0);
        return var2 != 0 && var2 != 1 ? this.uvs[2] : this.uvs[0];
    }

    public float func_178346_b(int par0) {
        if (this.uvs == null) {
            throw new NullPointerException("uvs");
        }

        int var2 = this.func_178347_d(par0);
        return var2 != 0 && var2 != 3 ? this.uvs[3] : this.uvs[1];
    }

    private int func_178347_d(int par0) {
        return (par0 + this.rotation / 90) % 4;
    }

    public int func_178345_c(int par0) {
        return (par0 + (4 - this.rotation / 90)) % 4;
    }

    public void setUvs(float[] par0) {
        if (this.uvs == null) {
            this.uvs = par0;
        }
    }

    static class Deserializer implements JsonDeserializer<BlockFaceUV> {
        public BlockFaceUV deserialize(JsonElement par0, Type par1, JsonDeserializationContext par2) throws JsonParseException {
            JsonObject var4 = par0.getAsJsonObject();
            float[] var5 = this.parseUV(var4);
            int var6 = this.parseRotation(var4);
            return new BlockFaceUV(var5, var6);
        }

        protected int parseRotation(JsonObject par0) {
            int var2 = JsonUtils.getInt(par0, "rotation", 0);
            if (var2 >= 0 && var2 % 90 == 0 && var2 / 90 <= 3) {
                return var2;
            } else {
                throw new JsonParseException("Invalid rotation " + var2 + " found, only 0/90/180/270 allowed");
            }
        }

        private float[] parseUV(JsonObject par0) {
            if (!par0.has("uv")) {
                return null;
            }

            JsonArray var2 = JsonUtils.getJsonArray(par0, "uv");
            if (var2.size() != 4) {
                throw new JsonParseException("Expected 4 uv values, found: " + var2.size());
            }

            float[] var3 = new float[4];

            for (int var4 = 0; var4 < var3.length; var4++) {
                var3[var4] = JsonUtils.getFloat(var2.get(var4), "uv[" + var4 + "]");
            }

            return var3;
        }
    }
}
