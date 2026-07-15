package net.minecraft.client.renderer.texture;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.Map.Entry;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import net.minecraft.client.resources.data.TextureMetadataSection;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.src.Config;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import net.optifine.BetterGrass;
import net.optifine.ConnectedTextures;
import net.optifine.CustomItems;
import net.optifine.EmissiveTextures;
import net.optifine.SmartAnimations;
import net.optifine.shaders.ShadersTex;
import net.optifine.util.CounterInt;
import net.optifine.util.TextureUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TextureMap extends AbstractTexture implements ITickableTextureObject {
   private static final boolean ENABLE_SKIP = Boolean.parseBoolean(System.getProperty("fml.skipFirstTextureLoad", "true"));
   private static final Logger logger = LogManager.getLogger();
   public static final ResourceLocation LOCATION_MISSING_TEXTURE = new ResourceLocation("missingno");
   public static final ResourceLocation locationBlocksTexture = new ResourceLocation("textures/atlas/blocks.png");
   private final List<TextureAtlasSprite> listAnimatedSprites;
   private final Map<String, TextureAtlasSprite> mapRegisteredSprites;
   private final Map<String, TextureAtlasSprite> mapUploadedSprites;
   private final String basePath;
   private final IIconCreator iconCreator;
   private int mipmapLevels;
   private final TextureAtlasSprite missingImage;
   private boolean skipFirst = false;
   private TextureAtlasSprite[] iconGrid = null;
   private int iconGridSize = -1;
   private int iconGridCountX = -1;
   private int iconGridCountY = -1;
   private double iconGridSizeU = -1.0;
   private double iconGridSizeV = -1.0;
   private final CounterInt counterIndexInMap = new CounterInt(0);
   public int atlasWidth = 0;
   public int atlasHeight = 0;
   private int countAnimationsActive;
   private int frameCountAnimations;

   public TextureMap(String var1) {
      this(var1, null);
   }

   public TextureMap(String var1, boolean var2) {
      this(var1, null, var2);
   }

   public TextureMap(String var1, IIconCreator var2) {
      this(var1, var2, false);
   }

   public TextureMap(String var1, IIconCreator var2, boolean var3) {
      this.listAnimatedSprites = Lists.newArrayList();
      this.mapRegisteredSprites = Maps.newHashMap();
      this.mapUploadedSprites = Maps.newHashMap();
      this.missingImage = new TextureAtlasSprite("missingno");
      this.basePath = var1;
      this.iconCreator = var2;
      this.skipFirst = var3 && ENABLE_SKIP;
   }

   private void initMissingImage() {
      int var1 = this.getMinSpriteSize();
      int[] var2 = this.getMissingImageData(var1);
      this.missingImage.setIconWidth(var1);
      this.missingImage.setIconHeight(var1);
      int[][] var3 = new int[this.mipmapLevels + 1][];
      var3[0] = var2;
      this.missingImage.setFramesTextureData(Lists.newArrayList(new int[][][]{var3}));
      this.missingImage.setIndexInMap(this.counterIndexInMap.nextValue());
   }

   @Override
   public void loadTexture(IResourceManager var1) throws IOException {
      if (this.iconCreator != null) {
         this.loadSprites(var1, this.iconCreator);
      }
   }

   public void loadSprites(IResourceManager var1, IIconCreator var2) {
      this.mapRegisteredSprites.clear();
      this.counterIndexInMap.reset();
      var2.registerSprites(this);
      if (this.mipmapLevels >= 4) {
         this.mipmapLevels = this.detectMaxMipmapLevel(this.mapRegisteredSprites, var1);
         Config.log("Mipmap levels: " + this.mipmapLevels);
      }

      this.initMissingImage();
      this.deleteGlTexture();
      this.loadTextureAtlas(var1);
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   public void loadTextureAtlas(IResourceManager var1) {
      Config.dbg("Multitexture: " + Config.isMultiTexture());
      if (Config.isMultiTexture()) {
         for (TextureAtlasSprite var3 : this.mapUploadedSprites.values()) {
            var3.deleteSpriteTexture();
         }
      }

      ConnectedTextures.updateIcons(this);
      CustomItems.updateIcons(this);
      BetterGrass.updateIcons(this);
      int var41 = TextureUtils.getGLMaximumTextureSize();
      Stitcher var42 = new Stitcher(var41, var41, true, 0, this.mipmapLevels);
      this.mapUploadedSprites.clear();
      this.listAnimatedSprites.clear();
      int var4 = Integer.MAX_VALUE;
      int var5 = this.getMinSpriteSize();
      this.iconGridSize = var5;
      int var6 = 1 << this.mipmapLevels;
      int var7 = 0;
      int var8 = 0;

      for (Entry var10 : this.mapRegisteredSprites.entrySet()) {
         if (!this.skipFirst) {
            TextureAtlasSprite var44 = (TextureAtlasSprite)var10.getValue();
            ResourceLocation var46 = new ResourceLocation(var44.getIconName());
            ResourceLocation var50 = this.completeResourceLocation(var46, 0);
            var44.updateIndexInMap(this.counterIndexInMap);
            if (var44.hasCustomLoader(var1, var46)) {
               if (!var44.load(var1, var46)) {
                  var4 = Math.min(var4, Math.min(var44.getIconWidth(), var44.getIconHeight()));
                  var42.addSprite(var44);
                  Config.detail("Custom loader (skipped): " + var44);
                  var8++;
               }

               Config.detail("Custom loader: " + var44);
               var7++;
            } else {
               label217: {
                  IResource var53;
                  BufferedImage[] var57;
                  int var59;
                  int var61;
                  try {
                     var53 = var1.getResource(var50);
                     var57 = new BufferedImage[1 + this.mipmapLevels];
                     var57[0] = TextureUtil.readBufferedImage(var53.getInputStream());
                     var59 = var57[0].getWidth();
                     var61 = var57[0].getHeight();
                     if (var59 < 1) {
                        break label217;
                     }
                  } catch (RuntimeException var39) {
                     logger.error("Unable to parse metadata from " + var50, var39);
                     continue;
                  } catch (IOException var40) {
                     logger.error("Using missing texture, unable to load " + var50 + ", " + var40.getClass().getName());
                     continue;
                  }

                  if (var61 >= 1) {
                     label236: {
                        if (var59 >= var5) {
                           try {
                              if (this.mipmapLevels <= 0) {
                                 break label236;
                              }
                           } catch (RuntimeException var37) {
                              logger.error("Unable to parse metadata from " + var50, var37);
                              continue;
                           } catch (IOException var38) {
                              logger.error("Using missing texture, unable to load " + var50 + ", " + var38.getClass().getName());
                              continue;
                           }
                        }

                        int var10000;
                        try {
                           var10000 = this.mipmapLevels > 0 ? TextureUtils.scaleToGrid(var59, var5) : TextureUtils.scaleToMin(var59, var5);
                        } catch (RuntimeException var33) {
                           logger.error("Unable to parse metadata from " + var50, var33);
                           continue;
                        } catch (IOException var34) {
                           logger.error("Using missing texture, unable to load " + var50 + ", " + var34.getClass().getName());
                           continue;
                        }

                        int var63 = var10000;
                        if (var63 != var59) {
                           try {
                              if (!TextureUtils.isPowerOfTwo(var59)) {
                                 Config.log("Scaled non power of 2: " + var44.getIconName() + ", " + var59 + " -> " + var63);
                              } else {
                                 Config.log("Scaled too small texture: " + var44.getIconName() + ", " + var59 + " -> " + var63);
                              }

                              var57[0] = TextureUtils.scaleImage(var57[0], var63);
                           } catch (RuntimeException var31) {
                              logger.error("Unable to parse metadata from " + var50, var31);
                              continue;
                           } catch (IOException var32) {
                              logger.error("Using missing texture, unable to load " + var50 + ", " + var32.getClass().getName());
                              continue;
                           }
                        }
                     }

                     try {
                        TextureMetadataSection var64 = var53.getMetadata("texture");
                        if (var64 != null) {
                           List var19 = var64.getListMipmaps();
                           if (!var19.isEmpty()) {
                              int var20 = var57[0].getWidth();
                              int var21 = var57[0].getHeight();
                              if (MathHelper.roundUpToPowerOfTwo(var20) != var20 || MathHelper.roundUpToPowerOfTwo(var21) != var21) {
                                 throw new RuntimeException("Unable to load extra miplevels, source-texture is not power of two");
                              }
                           }

                           for (Integer var67 : var19) {
                              int var22 = var67;
                              if (var22 > 0 && var22 < var57.length - 1 && var57[var22] == null) {
                                 ResourceLocation var23 = this.completeResourceLocation(var46, var22);

                                 try {
                                    var57[var22] = TextureUtil.readBufferedImage(var1.getResource(var23).getInputStream());
                                 } catch (IOException var28) {
                                    logger.error("Unable to load miplevel {} from: {}", new Object[]{var22, var23, var28});
                                 }
                              }
                           }
                        }

                        AnimationMetadataSection var65 = var53.getMetadata("animation");
                        var44.loadSprite(var57, var65);
                     } catch (RuntimeException var35) {
                        logger.error("Unable to parse metadata from " + var50, var35);
                        continue;
                     } catch (IOException var36) {
                        logger.error("Using missing texture, unable to load " + var50 + ", " + var36.getClass().getName());
                        continue;
                     }

                     var4 = Math.min(var4, Math.min(var44.getIconWidth(), var44.getIconHeight()));
                     int var54 = Math.min(Integer.lowestOneBit(var44.getIconWidth()), Integer.lowestOneBit(var44.getIconHeight()));
                     if (var54 < var6) {
                        logger.warn(
                           "Texture {} with size {}x{} limits mip level from {} to {}",
                           new Object[]{
                              var50, var44.getIconWidth(), var44.getIconHeight(), MathHelper.calculateLogBaseTwo(var6), MathHelper.calculateLogBaseTwo(var54)
                           }
                        );
                        var6 = var54;
                     }

                     var42.addSprite(var44);
                     continue;
                  }
               }

               try {
                  Config.warn("Invalid sprite size: " + var44);
               } catch (RuntimeException var29) {
                  logger.error("Unable to parse metadata from " + var50, var29);
               } catch (IOException var30) {
                  logger.error("Using missing texture, unable to load " + var50 + ", " + var30.getClass().getName());
               }
            }
            continue;
         }
         break;
      }

      if (var7 > 0) {
         Config.dbg("Custom loader sprites: " + var7);
      }

      if (var8 > 0) {
         Config.dbg("Custom loader sprites (skipped): " + var8);
      }

      int var43 = Math.min(var4, var6);
      int var11 = MathHelper.calculateLogBaseTwo(var43);
      if (var11 < 0) {
         var11 = 0;
      }

      if (var11 < this.mipmapLevels) {
         logger.warn("{}: dropping miplevel from {} to {}, because of minimum power of two: {}", new Object[]{this.basePath, this.mipmapLevels, var11, var43});
         this.mipmapLevels = var11;
      }

      for (TextureAtlasSprite var13 : this.mapRegisteredSprites.values()) {
         if (this.skipFirst) {
            break;
         }

         try {
            var13.generateMipmaps(this.mipmapLevels);
         } catch (Throwable var27) {
            CrashReport var15 = CrashReport.makeCrashReport(var27, "Applying mipmap");
            CrashReportCategory var16 = var15.makeCategory("Sprite being mipmapped");
            var16.addCrashSectionCallable("Sprite name", var13::getIconName);
            var16.addCrashSectionCallable("Sprite size", () -> var13.getIconWidth() + " x " + var13.getIconHeight());
            var16.addCrashSectionCallable("Sprite frames", () -> var13.getFrameCount() + " frames");
            var16.addCrashSection("Mipmap levels", this.mipmapLevels);
            throw new ReportedException(var15);
         }
      }

      this.missingImage.generateMipmaps(this.mipmapLevels);
      var42.addSprite(this.missingImage);
      this.skipFirst = false;
      var42.doStitch();
      logger.info("Created: {}x{} {}-atlas", new Object[]{var42.getCurrentWidth(), var42.getCurrentHeight(), this.basePath});
      if (Config.isShaders()) {
         ShadersTex.allocateTextureMap(this.getGlTextureId(), this.mipmapLevels, var42.getCurrentWidth(), var42.getCurrentHeight(), var42, this);
      } else {
         TextureUtil.allocateTextureImpl(this.getGlTextureId(), this.mipmapLevels, var42.getCurrentWidth(), var42.getCurrentHeight());
      }

      HashMap var45 = Maps.newHashMap(this.mapRegisteredSprites);

      for (TextureAtlasSprite var14 : var42.getStichSlots()) {
         String var55 = var14.getIconName();
         var45.remove(var55);
         this.mapUploadedSprites.put(var55, var14);

         try {
            if (Config.isShaders()) {
               ShadersTex.uploadTexSubForLoadAtlas(
                  this,
                  var14.getIconName(),
                  var14.getFrameTextureData(0),
                  var14.getIconWidth(),
                  var14.getIconHeight(),
                  var14.getOriginX(),
                  var14.getOriginY(),
                  false,
                  false
               );
            } else {
               TextureUtil.uploadTextureMipmap(
                  var14.getFrameTextureData(0), var14.getIconWidth(), var14.getIconHeight(), var14.getOriginX(), var14.getOriginY(), false, false
               );
            }
         } catch (Throwable var26) {
            CrashReport var17 = CrashReport.makeCrashReport(var26, "Stitching texture atlas");
            CrashReportCategory var18 = var17.makeCategory("Texture being stitched together");
            var18.addCrashSection("Atlas path", this.basePath);
            var18.addCrashSection("Sprite", var14);
            throw new ReportedException(var17);
         }

         if (var14.hasAnimationMetadata()) {
            var14.setAnimationIndex(this.listAnimatedSprites.size());
            this.listAnimatedSprites.add(var14);
         }
      }

      for (TextureAtlasSprite var51 : var45.values()) {
         var51.copyFrom(this.missingImage);
      }

      Config.log("Animated sprites: " + this.listAnimatedSprites.size());
      if (Config.isMultiTexture()) {
         int var49 = var42.getCurrentWidth();
         int var52 = var42.getCurrentHeight();

         for (TextureAtlasSprite var58 : var42.getStichSlots()) {
            var58.sheetWidth = var49;
            var58.sheetHeight = var52;
            var58.mipmapLevels = this.mipmapLevels;
            TextureAtlasSprite var60 = var58.spriteSingle;
            if (var60 != null) {
               if (var60.getIconWidth() <= 0) {
                  var60.setIconWidth(var58.getIconWidth());
                  var60.setIconHeight(var58.getIconHeight());
                  var60.initSprite(var58.getIconWidth(), var58.getIconHeight(), 0, 0, false);
                  var60.clearFramesTextureData();
                  List var62 = var58.getFramesTextureData();
                  var60.setFramesTextureData(var62);
                  var60.setAnimationMetadata(var58.getAnimationMetadata());
               }

               var60.sheetWidth = var49;
               var60.sheetHeight = var52;
               var60.mipmapLevels = this.mipmapLevels;
               var60.setAnimationIndex(var58.getAnimationIndex());
               var58.bindSpriteTexture();

               try {
                  TextureUtil.uploadTextureMipmap(
                     var60.getFrameTextureData(0), var60.getIconWidth(), var60.getIconHeight(), var60.getOriginX(), var60.getOriginY(), false, true
                  );
               } catch (Exception var25) {
                  Config.dbg("Error uploading sprite single: " + var60 + ", parent: " + var58);
                  var25.printStackTrace();
               }
            }
         }

         Config.getMinecraft().getTextureManager().bindTexture(locationBlocksTexture);
      }

      this.updateIconGrid(var42.getCurrentWidth(), var42.getCurrentHeight());
      if (Config.equals(System.getProperty("saveTextureMap"), "true")) {
         Config.dbg("Exporting texture map: " + this.basePath);
         TextureUtils.saveGlTexture(
            "debug/" + this.basePath.replaceAll("/", "_"), this.getGlTextureId(), this.mipmapLevels, var42.getCurrentWidth(), var42.getCurrentHeight()
         );
      }
   }

   public ResourceLocation completeResourceLocation(ResourceLocation var1) {
      return this.completeResourceLocation(var1, 0);
   }

   public ResourceLocation completeResourceLocation(ResourceLocation var1, int var2) {
      return this.isAbsoluteLocation(var1)
         ? new ResourceLocation(var1.getResourceDomain(), var1.getResourcePath() + ".png")
         : (
            var2 == 0
               ? new ResourceLocation(var1.getResourceDomain(), String.format("%s/%s%s", this.basePath, var1.getResourcePath(), ".png"))
               : new ResourceLocation(var1.getResourceDomain(), String.format("%s/mipmaps/%s.%d%s", this.basePath, var1.getResourcePath(), var2, ".png"))
         );
   }

   public TextureAtlasSprite getAtlasSprite(String var1) {
      TextureAtlasSprite var2 = this.mapUploadedSprites.get(var1);
      if (var2 == null) {
         var2 = this.missingImage;
      }

      return var2;
   }

   public void updateAnimations() {
      boolean var1 = false;
      boolean var2 = false;
      TextureUtil.bindTexture(this.getGlTextureId());
      int var3 = 0;

      for (TextureAtlasSprite var5 : this.listAnimatedSprites) {
         if (this.isTerrainAnimationActive(var5)) {
            var5.updateAnimation();
            if (var5.isAnimationActive()) {
               var3++;
            }

            if (var5.spriteNormal != null) {
               var1 = true;
            }

            if (var5.spriteSpecular != null) {
               var2 = true;
            }
         }
      }

      if (Config.isMultiTexture()) {
         for (TextureAtlasSprite var11 : this.listAnimatedSprites) {
            if (this.isTerrainAnimationActive(var11)) {
               TextureAtlasSprite var6 = var11.spriteSingle;
               if (var6 != null) {
                  if (var11 == TextureUtils.iconClock || var11 == TextureUtils.iconCompass) {
                     var6.frameCounter = var11.frameCounter;
                  }

                  var11.bindSpriteTexture();
                  var6.updateAnimation();
                  if (var6.isAnimationActive()) {
                     var3++;
                  }
               }
            }
         }

         TextureUtil.bindTexture(this.getGlTextureId());
      }

      if (Config.isShaders()) {
         if (var1) {
            TextureUtil.bindTexture(this.getMultiTexID().norm);

            for (TextureAtlasSprite var12 : this.listAnimatedSprites) {
               if (var12.spriteNormal != null && this.isTerrainAnimationActive(var12)) {
                  if (var12 == TextureUtils.iconClock || var12 == TextureUtils.iconCompass) {
                     var12.spriteNormal.frameCounter = var12.frameCounter;
                  }

                  var12.spriteNormal.updateAnimation();
                  if (var12.spriteNormal.isAnimationActive()) {
                     var3++;
                  }
               }
            }
         }

         if (var2) {
            TextureUtil.bindTexture(this.getMultiTexID().spec);

            for (TextureAtlasSprite var13 : this.listAnimatedSprites) {
               if (var13.spriteSpecular != null && this.isTerrainAnimationActive(var13)) {
                  if (var13 == TextureUtils.iconClock || var13 == TextureUtils.iconCompass) {
                     var13.spriteNormal.frameCounter = var13.frameCounter;
                  }

                  var13.spriteSpecular.updateAnimation();
                  if (var13.spriteSpecular.isAnimationActive()) {
                     var3++;
                  }
               }
            }
         }

         if (var1 || var2) {
            TextureUtil.bindTexture(this.getGlTextureId());
         }
      }

      int var10 = Config.getMinecraft().entityRenderer.frameCount;
      if (var10 != this.frameCountAnimations) {
         this.countAnimationsActive = var3;
         this.frameCountAnimations = var10;
      }

      if (SmartAnimations.isActive()) {
         SmartAnimations.resetSpritesRendered();
      }
   }

   public TextureAtlasSprite registerSprite(ResourceLocation var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("Location cannot be null!");
      } else {
         TextureAtlasSprite var2 = this.mapRegisteredSprites.get(var1.toString());
         if (var2 == null) {
            var2 = TextureAtlasSprite.makeAtlasSprite(var1);
            this.mapRegisteredSprites.put(var1.toString(), var2);
            var2.updateIndexInMap(this.counterIndexInMap);
            if (Config.isEmissiveTextures()) {
               this.checkEmissive(var1, var2);
            }
         }

         return var2;
      }
   }

   @Override
   public void tick() {
      this.updateAnimations();
   }

   public void setMipmapLevels(int var1) {
      this.mipmapLevels = var1;
   }

   public TextureAtlasSprite getMissingSprite() {
      return this.missingImage;
   }

   public TextureAtlasSprite getTextureExtry(String var1) {
      return this.mapRegisteredSprites.get(var1);
   }

   public boolean setTextureEntry(String var1, TextureAtlasSprite var2) {
      if (!this.mapRegisteredSprites.containsKey(var1)) {
         this.mapRegisteredSprites.put(var1, var2);
         var2.updateIndexInMap(this.counterIndexInMap);
         return true;
      } else {
         return false;
      }
   }

   public boolean setTextureEntry(TextureAtlasSprite var1) {
      return this.setTextureEntry(var1.getIconName(), var1);
   }

   public String getBasePath() {
      return this.basePath;
   }

   public int getMipmapLevels() {
      return this.mipmapLevels;
   }

   private boolean isAbsoluteLocation(ResourceLocation var1) {
      String var2 = var1.getResourcePath();
      return this.isAbsoluteLocationPath(var2);
   }

   private boolean isAbsoluteLocationPath(String var1) {
      String var2 = var1.toLowerCase();
      return var2.startsWith("mcpatcher/") || var2.startsWith("optifine/");
   }

   public TextureAtlasSprite getSpriteSafe(String var1) {
      ResourceLocation var2 = new ResourceLocation(var1);
      return this.mapRegisteredSprites.get(var2.toString());
   }

   public TextureAtlasSprite getRegisteredSprite(ResourceLocation var1) {
      return this.mapRegisteredSprites.get(var1.toString());
   }

   private boolean isTerrainAnimationActive(TextureAtlasSprite var1) {
      return var1 == TextureUtils.iconWaterStill || var1 == TextureUtils.iconWaterFlow
         ? Config.isAnimatedWater()
         : (
            var1 == TextureUtils.iconLavaStill || var1 == TextureUtils.iconLavaFlow
               ? Config.isAnimatedLava()
               : (
                  var1 == TextureUtils.iconFireLayer0 || var1 == TextureUtils.iconFireLayer1
                     ? Config.isAnimatedFire()
                     : (
                        var1 == TextureUtils.iconPortal
                           ? Config.isAnimatedPortal()
                           : var1 == TextureUtils.iconClock || var1 == TextureUtils.iconCompass || Config.isAnimatedTerrain()
                     )
               )
         );
   }

   public int getCountRegisteredSprites() {
      return this.counterIndexInMap.getValue();
   }

   private int detectMaxMipmapLevel(Map var1, IResourceManager var2) {
      int var3 = this.detectMinimumSpriteSize(var1, var2);
      if (var3 < 16) {
         var3 = 16;
      }

      var3 = MathHelper.roundUpToPowerOfTwo(var3);
      if (var3 > 16) {
         Config.log("Sprite size: " + var3);
      }

      int var4 = MathHelper.calculateLogBaseTwo(var3);
      if (var4 < 4) {
         var4 = 4;
      }

      return var4;
   }

   private int detectMinimumSpriteSize(Map var1, IResourceManager var2) {
      HashMap var3 = new HashMap();

      for (Object var5 : var1.entrySet()) {
         Entry var6 = (Entry)var5;
         TextureAtlasSprite var7 = (TextureAtlasSprite)var6.getValue();
         ResourceLocation var8 = new ResourceLocation(var7.getIconName());
         ResourceLocation var9 = this.completeResourceLocation(var8);
         if (!var7.hasCustomLoader(var2, var8)) {
            try {
               IResource var10 = var2.getResource(var9);
               if (var10 != null) {
                  InputStream var11 = var10.getInputStream();
                  if (var11 != null) {
                     Dimension var12 = TextureUtils.getImageSize(var11, "png");
                     var11.close();
                     if (var12 != null) {
                        int var13 = var12.width;
                        int var14 = MathHelper.roundUpToPowerOfTwo(var13);
                        if (!var3.containsKey(var14)) {
                           var3.put(var14, 1);
                        } else {
                           int var15 = (Integer)var3.get(var14);
                           var3.put(var14, var15 + 1);
                        }
                     }
                  }
               }
            } catch (Exception var16) {
            }
         }
      }

      int var17 = 0;
      Set var18 = var3.keySet();
      TreeSet var19 = new TreeSet(var18);

      for (int var24 : var19) {
         int var20 = (Integer)var3.get(var24);
         var17 += var20;
      }

      int var23 = 16;
      int var25 = 0;
      int var21 = var17 * 20 / 100;

      for (Object var27 : var19) {
         int var28 = (Integer)var27;
         int var29 = (Integer)var3.get(var28);
         var25 += var29;
         if (var28 > var23) {
            var23 = var28;
         }

         if (var25 > var21) {
            return var23;
         }
      }

      return var23;
   }

   private int getMinSpriteSize() {
      int var1 = 1 << this.mipmapLevels;
      if (var1 < 8) {
         var1 = 8;
      }

      return var1;
   }

   private int[] getMissingImageData(int var1) {
      BufferedImage var2 = new BufferedImage(16, 16, 2);
      var2.setRGB(0, 0, 16, 16, TextureUtil.missingTextureData, 0, 16);
      BufferedImage var3 = TextureUtils.scaleImage(var2, var1);
      int[] var4 = new int[var1 * var1];
      var3.getRGB(0, 0, var1, var1, var4, 0, var1);
      return var4;
   }

   public boolean isTextureBound() {
      int var1 = GlStateManager.getBoundTexture();
      int var2 = this.getGlTextureId();
      return var1 == var2;
   }

   private void updateIconGrid(int var1, int var2) {
      this.iconGridCountX = -1;
      this.iconGridCountY = -1;
      this.iconGrid = null;
      if (this.iconGridSize > 0) {
         this.iconGridCountX = var1 / this.iconGridSize;
         this.iconGridCountY = var2 / this.iconGridSize;
         this.iconGrid = new TextureAtlasSprite[this.iconGridCountX * this.iconGridCountY];
         this.iconGridSizeU = 1.0 / this.iconGridCountX;
         this.iconGridSizeV = 1.0 / this.iconGridCountY;

         for (TextureAtlasSprite var4 : this.mapUploadedSprites.values()) {
            double var5 = 0.5 / var1;
            double var7 = 0.5 / var2;
            double var9 = Math.min(var4.getMinU(), var4.getMaxU()) + var5;
            double var11 = Math.min(var4.getMinV(), var4.getMaxV()) + var7;
            double var13 = Math.max(var4.getMinU(), var4.getMaxU()) - var5;
            double var15 = Math.max(var4.getMinV(), var4.getMaxV()) - var7;
            int var17 = (int)(var9 / this.iconGridSizeU);
            int var18 = (int)(var11 / this.iconGridSizeV);
            int var19 = (int)(var13 / this.iconGridSizeU);
            int var20 = (int)(var15 / this.iconGridSizeV);

            for (int var21 = var17; var21 <= var19; var21++) {
               if (var21 >= 0 && var21 < this.iconGridCountX) {
                  for (int var22 = var18; var22 <= var20; var22++) {
                     if (var22 >= 0 && var22 < this.iconGridCountX) {
                        int var23 = var22 * this.iconGridCountX + var21;
                        this.iconGrid[var23] = var4;
                     } else {
                        Config.warn("Invalid grid V: " + var22 + ", icon: " + var4.getIconName());
                     }
                  }
               } else {
                  Config.warn("Invalid grid U: " + var21 + ", icon: " + var4.getIconName());
               }
            }
         }
      }
   }

   public TextureAtlasSprite getIconByUV(double var1, double var3) {
      if (this.iconGrid == null) {
         return null;
      } else {
         int var5 = (int)(var1 / this.iconGridSizeU);
         int var6 = (int)(var3 / this.iconGridSizeV);
         int var7 = var6 * this.iconGridCountX + var5;
         return var7 >= 0 && var7 <= this.iconGrid.length ? this.iconGrid[var7] : null;
      }
   }

   private void checkEmissive(ResourceLocation var1, TextureAtlasSprite var2) {
      String var3 = EmissiveTextures.getSuffixEmissive();
      if (var3 != null && !var1.getResourcePath().endsWith(var3)) {
         ResourceLocation var4 = new ResourceLocation(var1.getResourceDomain(), var1.getResourcePath() + var3);
         ResourceLocation var5 = this.completeResourceLocation(var4);
         if (Config.hasResource(var5)) {
            TextureAtlasSprite var6 = this.registerSprite(var4);
            var6.isEmissive = true;
            var2.spriteEmissive = var6;
         }
      }
   }

   public int getCountAnimations() {
      return this.listAnimatedSprites.size();
   }

   public int getCountAnimationsActive() {
      return this.countAnimationsActive;
   }
}
