package net.minecraft.client.resources.data;

import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import net.minecraft.util.JsonUtils;

public class TextureMetadataSectionSerializer extends BaseMetadataSectionSerializer<TextureMetadataSection> {
   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   public TextureMetadataSection deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
      JsonObject var4 = var1.getAsJsonObject();
      boolean var5 = JsonUtils.getBoolean(var4, "blur", false);
      boolean var6 = JsonUtils.getBoolean(var4, "clamp", false);
      ArrayList var7 = Lists.newArrayList();
      if (var4.has("mipmaps")) {
         JsonArray var8;
         int var9;
         try {
            var8 = var4.getAsJsonArray("mipmaps");
            var9 = 0;
         } catch (ClassCastException var13) {
            throw new JsonParseException("Invalid texture->mipmaps: expected array, was " + var4.get("mipmaps"), var13);
         }

         while (true) {
            try {
               if (var9 >= var8.size()) {
                  break;
               }

               JsonElement var10 = var8.get(var9);
               if (var10.isJsonPrimitive()) {
                  try {
                     var7.add(var10.getAsInt());
                  } catch (NumberFormatException var12) {
                     throw new JsonParseException("Invalid texture->mipmap->" + var9 + ": expected number, was " + var10, var12);
                  }
               } else if (var10.isJsonObject()) {
                  throw new JsonParseException("Invalid texture->mipmap->" + var9 + ": expected number, was " + var10);
               }
            } catch (ClassCastException var14) {
               throw new JsonParseException("Invalid texture->mipmaps: expected array, was " + var4.get("mipmaps"), var14);
            }

            var9++;
         }
      }

      return new TextureMetadataSection(var5, var6, var7);
   }

   @Override
   public String getSectionName() {
      return "texture";
   }
}
