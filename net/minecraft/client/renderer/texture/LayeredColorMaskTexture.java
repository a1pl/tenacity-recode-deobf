package net.minecraft.client.renderer.texture;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import net.minecraft.block.material.MapColor;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.src.Config;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.optifine.shaders.ShadersTex;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LayeredColorMaskTexture extends AbstractTexture {
   private static final Logger LOG = LogManager.getLogger();
   private final ResourceLocation textureLocation;
   private final List<String> field_174949_h;
   private final List<EnumDyeColor> field_174950_i;

   public LayeredColorMaskTexture(ResourceLocation var1, List<String> var2, List<EnumDyeColor> var3) {
      this.textureLocation = var1;
      this.field_174949_h = var2;
      this.field_174950_i = var3;
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void loadTexture(IResourceManager var1) throws IOException {
      this.deleteGlTexture();

      BufferedImage var3;
      int var4;
      label85: {
         try {
            var3 = TextureUtil.readBufferedImage(var1.getResource(this.textureLocation).getInputStream());
            var4 = var3.getType();
            if (var4 != 0) {
               break label85;
            }
         } catch (IOException var21) {
            LOG.error("Couldn't load layered image", var21);
            return;
         }

         var4 = 6;
      }

      BufferedImage var2;
      int var6;
      try {
         var2 = new BufferedImage(var3.getWidth(), var3.getHeight(), var4);
         Graphics var5 = var2.getGraphics();
         var5.drawImage(var3, 0, 0, (ImageObserver)null);
         var6 = 0;
      } catch (IOException var17) {
         LOG.error("Couldn't load layered image", var17);
         return;
      }

      for (; var6 < 17; var6++) {
         MapColor var8;
         BufferedImage var10;
         try {
            if (var6 >= this.field_174949_h.size() || var6 >= this.field_174950_i.size()) {
               break;
            }

            String var7 = this.field_174949_h.get(var6);
            var8 = this.field_174950_i.get(var6).getMapColor();
            if (var7 == null) {
               continue;
            }

            InputStream var9 = var1.getResource(new ResourceLocation(var7)).getInputStream();
            var10 = TextureUtil.readBufferedImage(var9);
            if (var10.getWidth() != var2.getWidth() || var10.getHeight() != var2.getHeight() || var10.getType() != 6) {
               continue;
            }
         } catch (IOException var20) {
            LOG.error("Couldn't load layered image", var20);
            return;
         }

         int var11 = 0;

         while (true) {
            try {
               if (var11 >= var10.getHeight()) {
                  var2.getGraphics().drawImage(var10, 0, 0, (ImageObserver)null);
                  break;
               }
            } catch (IOException var19) {
               LOG.error("Couldn't load layered image", var19);
               return;
            }

            int var12 = 0;

            while (true) {
               label55: {
                  try {
                     if (var12 < var10.getWidth()) {
                        int var13 = var10.getRGB(var12, var11);
                        if ((var13 & 0xFF000000) != 0) {
                           int var14 = (var13 & 0xFF0000) << 8 & 0xFF000000;
                           int var15 = var3.getRGB(var12, var11);
                           int var16 = MathHelper.func_180188_d(var15, var8.colorValue) & 16777215;
                           var10.setRGB(var12, var11, var14 | var16);
                        }
                        break label55;
                     }
                  } catch (IOException var18) {
                     LOG.error("Couldn't load layered image", var18);
                     return;
                  }

                  var11++;
                  break;
               }

               var12++;
            }
         }
      }

      if (Config.isShaders()) {
         ShadersTex.loadSimpleTexture(this.getGlTextureId(), var2, false, false, var1, this.textureLocation, this.getMultiTexID());
      } else {
         TextureUtil.uploadTextureImage(this.getGlTextureId(), var2);
      }
   }
}
