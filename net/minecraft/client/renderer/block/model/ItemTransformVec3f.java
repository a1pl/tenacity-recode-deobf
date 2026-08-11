package net.minecraft.client.renderer.block.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.MathHelper;
import org.lwjglx.util.vector.Vector3f;

public class ItemTransformVec3f {
    public static final ItemTransformVec3f DEFAULT = new ItemTransformVec3f(
        new Vector3f(), new Vector3f(), new Vector3f(1.0F, 1.0F, 1.0F)
    );
    public final Vector3f rotation;
    public final Vector3f translation;
    public final Vector3f scale;

    public ItemTransformVec3f(Vector3f par0, Vector3f par1, Vector3f par2) {
        this.rotation = new Vector3f(par0);
        this.translation = new Vector3f(par1);
        this.scale = new Vector3f(par2);
    }

    @Override
    public boolean equals(Object par0) {
        if (this == par0) {
            return true;
        }

        if (this.getClass() != par0.getClass()) {
            return false;
        }

        ItemTransformVec3f var2 = (ItemTransformVec3f)par0;
        return !this.rotation.equals(var2.rotation)
            ? false
            : (!this.scale.equals(var2.scale) ? false : this.translation.equals(var2.translation));
    }

    @Override
    public int hashCode() {
        int var1 = this.rotation.hashCode();
        var1 = 31 * var1 + this.translation.hashCode();
        return 31 * var1 + this.scale.hashCode();
    }

    static class Deserializer implements JsonDeserializer<ItemTransformVec3f> {
        private static final Vector3f ROTATION_DEFAULT = new Vector3f(0.0F, 0.0F, 0.0F);
        private static final Vector3f TRANSLATION_DEFAULT = new Vector3f(0.0F, 0.0F, 0.0F);
        private static final Vector3f SCALE_DEFAULT = new Vector3f(1.0F, 1.0F, 1.0F);

        public ItemTransformVec3f deserialize(JsonElement par0, Type par1, JsonDeserializationContext par2) throws JsonParseException {
            JsonObject var4 = par0.getAsJsonObject();
            Vector3f var5 = this.parseVector3f(var4, "rotation", ROTATION_DEFAULT);
            Vector3f var6 = this.parseVector3f(var4, "translation", TRANSLATION_DEFAULT);
            var6.scale(0.0625F);
            var6.x = MathHelper.clamp_float(var6.x, -1.5F, 1.5F);
            var6.y = MathHelper.clamp_float(var6.y, -1.5F, 1.5F);
            var6.z = MathHelper.clamp_float(var6.z, -1.5F, 1.5F);
            Vector3f var7 = this.parseVector3f(var4, "scale", SCALE_DEFAULT);
            var7.x = MathHelper.clamp_float(var7.x, -4.0F, 4.0F);
            var7.y = MathHelper.clamp_float(var7.y, -4.0F, 4.0F);
            var7.z = MathHelper.clamp_float(var7.z, -4.0F, 4.0F);
            return new ItemTransformVec3f(var5, var6, var7);
        }

        private Vector3f parseVector3f(JsonObject par0, String par1, Vector3f par2) {
            if (!par0.has(par1)) {
                return par2;
            }

            JsonArray var4 = JsonUtils.getJsonArray(par0, par1);
            if (var4.size() != 3) {
                throw new JsonParseException("Expected 3 " + par1 + " values, found: " + var4.size());
            }

            float[] var5 = new float[3];

            for (int var6 = 0; var6 < var5.length; var6++) {
                var5[var6] = JsonUtils.getFloat(var4.get(var6), par1 + "[" + var6 + "]");
            }

            return new Vector3f(var5[0], var5[1], var5[2]);
        }
    }
}
