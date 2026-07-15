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
   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   public AnimationMetadataSection deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
      ArrayList var4 = Lists.newArrayList();
      JsonObject var5 = JsonUtils.getJsonObject(var1, "metadata section");
      int var6 = JsonUtils.getInt(var5, "frametime", 1);
      if (var6 != 1) {
         Validate.inclusiveBetween(1L, 2147483647L, var6, "Invalid default frame time");
      }

      if (var5.has("frames")) {
         JsonArray var7;
         int var8;
         try {
            var7 = JsonUtils.getJsonArray(var5, "frames");
            var8 = 0;
         } catch (ClassCastException var11) {
            throw new JsonParseException("Invalid animation->frames: expected array, was " + var5.get("frames"), var11);
         }

         while (true) {
            try {
               if (var8 >= var7.size()) {
                  break;
               }

               JsonElement var9 = var7.get(var8);
               AnimationFrame var10 = this.parseAnimationFrame(var8, var9);
               if (var10 != null) {
                  var4.add(var10);
               }
            } catch (ClassCastException var12) {
               throw new JsonParseException("Invalid animation->frames: expected array, was " + var5.get("frames"), var12);
            }

            var8++;
         }
      }

      int var13 = JsonUtils.getInt(var5, "width", -1);
      int var14 = JsonUtils.getInt(var5, "height", -1);
      if (var13 != -1) {
         Validate.inclusiveBetween(1L, 2147483647L, var13, "Invalid width");
      }

      if (var14 != -1) {
         Validate.inclusiveBetween(1L, 2147483647L, var14, "Invalid height");
      }

      boolean var15 = JsonUtils.getBoolean(var5, "interpolate", false);
      return new AnimationMetadataSection(var4, var13, var14, var6, var15);
   }

   private AnimationFrame parseAnimationFrame(int var1, JsonElement var2) {
      if (var2.isJsonPrimitive()) {
         return new AnimationFrame(JsonUtils.getInt(var2, "frames[" + var1 + "]"));
      } else if (var2.isJsonObject()) {
         JsonObject var3 = JsonUtils.getJsonObject(var2, "frames[" + var1 + "]");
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

   public JsonElement serialize(AnimationMetadataSection var1, Type var2, JsonSerializationContext var3) {
      JsonObject var4 = new JsonObject();
      var4.addProperty("frametime", var1.getFrameTime());
      if (var1.getFrameWidth() != -1) {
         var4.addProperty("width", var1.getFrameWidth());
      }

      if (var1.getFrameHeight() != -1) {
         var4.addProperty("height", var1.getFrameHeight());
      }

      if (var1.getFrameCount() > 0) {
         JsonArray var5 = new JsonArray();

         for (int var6 = 0; var6 < var1.getFrameCount(); var6++) {
            if (var1.frameHasTime(var6)) {
               JsonObject var7 = new JsonObject();
               var7.addProperty("index", var1.getFrameIndex(var6));
               var7.addProperty("time", var1.getFrameTimeSingle(var6));
               var5.add(var7);
            } else {
               var5.add(new JsonPrimitive(var1.getFrameIndex(var6)));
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
