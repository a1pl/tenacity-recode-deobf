package net.optifine.shaders;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import net.minecraft.client.resources.data.AnimationMetadataSectionSerializer;
import net.minecraft.client.resources.data.FontMetadataSection;
import net.minecraft.client.resources.data.FontMetadataSectionSerializer;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.client.resources.data.LanguageMetadataSection;
import net.minecraft.client.resources.data.LanguageMetadataSectionSerializer;
import net.minecraft.client.resources.data.PackMetadataSection;
import net.minecraft.client.resources.data.PackMetadataSectionSerializer;
import net.minecraft.client.resources.data.TextureMetadataSection;
import net.minecraft.client.resources.data.TextureMetadataSectionSerializer;
import org.apache.commons.io.IOUtils;

public class SimpleShaderTexture extends AbstractTexture {
   private String texturePath;
   private static final IMetadataSerializer METADATA_SERIALIZER = makeMetadataSerializer();

   public SimpleShaderTexture(String var1) {
      this.texturePath = var1;
   }

   @Override
   public void loadTexture(IResourceManager var1) throws IOException {
      this.deleteGlTexture();
      InputStream var2 = Shaders.getShaderPackResourceStream(this.texturePath);
      if (var2 == null) {
         throw new FileNotFoundException("Shader texture not found: " + this.texturePath);
      } else {
         try {
            BufferedImage var3 = TextureUtil.readBufferedImage(var2);
            TextureMetadataSection var4 = loadTextureMetadataSection(this.texturePath, new TextureMetadataSection(false, false, new ArrayList<>()));
            TextureUtil.uploadTextureImageAllocate(this.getGlTextureId(), var3, var4.getTextureBlur(), var4.getTextureClamp());
         } finally {
            IOUtils.closeQuietly(var2);
         }
      }
   }

   // CFNOTE: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static TextureMetadataSection loadTextureMetadataSection(String var0, TextureMetadataSection var1) {
      String var2 = var0 + ".mcmeta";
      InputStream var4 = Shaders.getShaderPackResourceStream(var2);
      if (var4 != null) {
         IMetadataSerializer var5 = METADATA_SERIALIZER;
         BufferedReader var6 = new BufferedReader(new InputStreamReader(var4));
         boolean var14 = false /* VF: Semaphore variable */;

         label53: {
            TextureMetadataSection var17;
            label52: {
               try {
                  var14 = true;
                  JsonObject var8 = new JsonParser().parse(var6).getAsJsonObject();
                  var17 = var5.parseMetadataSection("texture", var8);
                  if (var17 == null) {
                     var14 = false;
                     break label53;
                  }

                  var14 = false;
                  break label52;
               } catch (RuntimeException var15) {
                  SMCLog.warning("Error reading metadata: " + var2);
                  SMCLog.warning("" + var15.getClass().getName() + ": " + var15.getMessage());
                  var17 = var1;
                  var14 = false;
               } finally {
                  if (var14) {
                     IOUtils.closeQuietly(var6);
                     IOUtils.closeQuietly(var4);
                  }
               }

               IOUtils.closeQuietly(var6);
               IOUtils.closeQuietly(var4);
               return var17;
            }

            IOUtils.closeQuietly(var6);
            IOUtils.closeQuietly(var4);
            return var17;
         }

         IOUtils.closeQuietly(var6);
         IOUtils.closeQuietly(var4);
         return var1;
      } else {
         return var1;
      }
   }

   private static IMetadataSerializer makeMetadataSerializer() {
      IMetadataSerializer var0 = new IMetadataSerializer();
      var0.registerMetadataSectionType(new TextureMetadataSectionSerializer(), TextureMetadataSection.class);
      var0.registerMetadataSectionType(new FontMetadataSectionSerializer(), FontMetadataSection.class);
      var0.registerMetadataSectionType(new AnimationMetadataSectionSerializer(), AnimationMetadataSection.class);
      var0.registerMetadataSectionType(new PackMetadataSectionSerializer(), PackMetadataSection.class);
      var0.registerMetadataSectionType(new LanguageMetadataSectionSerializer(), LanguageMetadataSection.class);
      return var0;
   }
}
