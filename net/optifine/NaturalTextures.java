package net.optifine;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.optifine.util.TextureUtils;

public class NaturalTextures {
   private static NaturalProperties[] propertiesByIndex = new NaturalProperties[0];

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   public static void update() {
      propertiesByIndex = new NaturalProperties[0];
      if (Config.isNaturalTextures()) {
         ResourceLocation var1;
         try {
            var1 = new ResourceLocation("optifine/natural.properties");
            if (!Config.hasResource(var1)) {
               Config.dbg("NaturalTextures: configuration \"" + "optifine/natural.properties" + "\" not found");
               return;
            }
         } catch (FileNotFoundException var26) {
            Config.warn("NaturalTextures: configuration \"" + "optifine/natural.properties" + "\" not found");
            return;
         } catch (Exception var27) {
            var27.printStackTrace();
            return;
         }

         boolean var2;
         ArrayList var4;
         String[] var6;
         TextureMap var7;
         int var8;
         try {
            var2 = Config.isFromDefaultResourcePack(var1);
            InputStream var3 = Config.getResourceStream(var1);
            var4 = new ArrayList(256);
            String var5 = Config.readInputStream(var3);
            var3.close();
            var6 = Config.tokenize(var5, "\n\r");
            if (var2) {
               Config.dbg("Natural Textures: Parsing default configuration \"" + "optifine/natural.properties" + "\"");
               Config.dbg("Natural Textures: Valid only for textures from default resource pack");
            } else {
               Config.dbg("Natural Textures: Parsing configuration \"" + "optifine/natural.properties" + "\"");
            }

            var7 = TextureUtils.getTextureMapBlocks();
            var8 = 0;
         } catch (FileNotFoundException var18) {
            Config.warn("NaturalTextures: configuration \"" + "optifine/natural.properties" + "\" not found");
            return;
         } catch (Exception var19) {
            var19.printStackTrace();
            return;
         }

         while (true) {
            label87: {
               label101: {
                  String var11;
                  String var12;
                  int var14;
                  try {
                     if (var8 >= var6.length) {
                        break label101;
                     }

                     String var9 = var6[var8].trim();
                     if (var9.startsWith("#")) {
                        break label87;
                     }

                     String[] var10 = Config.tokenize(var9, "=");
                     if (var10.length != 2) {
                        Config.warn("Natural Textures: Invalid \"" + "optifine/natural.properties" + "\" line: " + var9);
                        break label87;
                     }

                     var11 = var10[0].trim();
                     var12 = var10[1].trim();
                     TextureAtlasSprite var13 = var7.getSpriteSafe("minecraft:blocks/" + var11);
                     if (var13 == null) {
                        Config.warn("Natural Textures: Texture not found: \"" + "optifine/natural.properties" + "\" line: " + var9);
                        break label87;
                     }

                     var14 = var13.getIndexInMap();
                     if (var14 < 0) {
                        Config.warn("Natural Textures: Invalid \"" + "optifine/natural.properties" + "\" line: " + var9);
                        break label87;
                     }
                  } catch (FileNotFoundException var24) {
                     Config.warn("NaturalTextures: configuration \"" + "optifine/natural.properties" + "\" not found");
                     return;
                  } catch (Exception var25) {
                     var25.printStackTrace();
                     break;
                  }

                  if (var2) {
                     try {
                        if (!Config.isFromDefaultResourcePack(new ResourceLocation("textures/blocks/" + var11 + ".png"))) {
                           return;
                        }
                     } catch (FileNotFoundException var20) {
                        Config.warn("NaturalTextures: configuration \"" + "optifine/natural.properties" + "\" not found");
                        return;
                     } catch (Exception var21) {
                        var21.printStackTrace();
                        break;
                     }
                  }

                  try {
                     NaturalProperties var15 = new NaturalProperties(var12);
                     if (var15.isValid()) {
                        while (var4.size() <= var14) {
                           var4.add(null);
                        }

                        var4.set(var14, var15);
                        Config.dbg("NaturalTextures: " + var11 + " = " + var12);
                     }
                     break label87;
                  } catch (FileNotFoundException var22) {
                     Config.warn("NaturalTextures: configuration \"" + "optifine/natural.properties" + "\" not found");
                     return;
                  } catch (Exception var23) {
                     var23.printStackTrace();
                     break;
                  }
               }

               try {
                  propertiesByIndex = var4.toArray(new NaturalProperties[var4.size()]);
                  break;
               } catch (FileNotFoundException var16) {
                  Config.warn("NaturalTextures: configuration \"" + "optifine/natural.properties" + "\" not found");
                  return;
               } catch (Exception var17) {
                  var17.printStackTrace();
                  break;
               }
            }

            var8++;
         }
      }
   }

   public static BakedQuad getNaturalTexture(BlockPos var0, BakedQuad var1) {
      TextureAtlasSprite var2 = var1.getSprite();
      if (var2 == null) {
         return var1;
      } else {
         NaturalProperties var3 = getNaturalProperties(var2);
         if (var3 == null) {
            return var1;
         } else {
            int var4 = ConnectedTextures.getSide(var1.getFace());
            int var5 = Config.getRandom(var0, var4);
            int var6 = 0;
            boolean var7 = false;
            if (var3.rotation > 1) {
               var6 = var5 & 3;
            }

            if (var3.rotation == 2) {
               var6 = var6 / 2 * 2;
            }

            if (var3.flip) {
               var7 = (var5 & 4) != 0;
            }

            return var3.getQuad(var1, var6, var7);
         }
      }
   }

   public static NaturalProperties getNaturalProperties(TextureAtlasSprite var0) {
      if (!(var0 instanceof TextureAtlasSprite)) {
         return null;
      } else {
         int var1 = var0.getIndexInMap();
         return var1 >= 0 && var1 < propertiesByIndex.length ? propertiesByIndex[var1] : null;
      }
   }
}
