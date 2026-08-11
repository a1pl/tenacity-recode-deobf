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
    private static final boolean ENABLE_SKIP = Boolean.parseBoolean(
        System.getProperty("fml.skipFirstTextureLoad", "true")
    );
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

    public TextureMap(String par0) {
        this(par0, null);
    }

    public TextureMap(String par0, boolean par1) {
        this(par0, null, par1);
    }

    public TextureMap(String par0, IIconCreator par1) {
        this(par0, par1, false);
    }

    public TextureMap(String par0, IIconCreator par1, boolean par2) {
        this.listAnimatedSprites = Lists.newArrayList();
        this.mapRegisteredSprites = Maps.newHashMap();
        this.mapUploadedSprites = Maps.newHashMap();
        this.missingImage = new TextureAtlasSprite("missingno");
        this.basePath = par0;
        this.iconCreator = par1;
        this.skipFirst = par2 && ENABLE_SKIP;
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
    public void loadTexture(IResourceManager par0) throws IOException {
        if (this.iconCreator != null) {
            this.loadSprites(par0, this.iconCreator);
        }
    }

    public void loadSprites(IResourceManager par0, IIconCreator par1) {
        this.mapRegisteredSprites.clear();
        this.counterIndexInMap.reset();
        par1.registerSprites(this);
        if (this.mipmapLevels >= 4) {
            this.mipmapLevels = this.detectMaxMipmapLevel(this.mapRegisteredSprites, par0);
            Config.log("Mipmap levels: " + this.mipmapLevels);
        }

        this.initMissingImage();
        this.deleteGlTexture();
        this.loadTextureAtlas(par0);
    }

    public void loadTextureAtlas(IResourceManager par0) {
        Config.dbg("Multitexture: " + Config.isMultiTexture());
        if (Config.isMultiTexture()) {
            for (TextureAtlasSprite var3 : this.mapUploadedSprites.values()) {
                var3.deleteSpriteTexture();
            }
        }

        ConnectedTextures.updateIcons(this);
        CustomItems.updateIcons(this);
        BetterGrass.updateIcons(this);
        int var31 = TextureUtils.getGLMaximumTextureSize();
        Stitcher var32 = new Stitcher(var31, var31, true, 0, this.mipmapLevels);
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
                TextureAtlasSprite var34 = (TextureAtlasSprite)var10.getValue();
                ResourceLocation var36 = new ResourceLocation(var34.getIconName());
                ResourceLocation var40 = this.completeResourceLocation(var36, 0);
                var34.updateIndexInMap(this.counterIndexInMap);
                if (var34.hasCustomLoader(par0, var36)) {
                    if (!var34.load(par0, var36)) {
                        var4 = Math.min(var4, Math.min(var34.getIconWidth(), var34.getIconHeight()));
                        var32.addSprite(var34);
                        Config.detail("Custom loader (skipped): " + var34);
                        var8++;
                    }

                    Config.detail("Custom loader: " + var34);
                    var7++;
                } else {
                    try {
                        IResource var43 = par0.getResource(var40);
                        BufferedImage[] var47 = new BufferedImage[1 + this.mipmapLevels];
                        var47[0] = TextureUtil.readBufferedImage(var43.getInputStream());
                        int var49 = var47[0].getWidth();
                        int var51 = var47[0].getHeight();
                        if (var49 < 1 || var51 < 1) {
                            Config.warn("Invalid sprite size: " + var34);
                            continue;
                        }

                        if (var49 < var5 || this.mipmapLevels > 0) {
                            int var54 = this.mipmapLevels > 0
                                ? TextureUtils.scaleToGrid(var49, var5)
                                : TextureUtils.scaleToMin(var49, var5);
                            if (var54 != var49) {
                                if (!TextureUtils.isPowerOfTwo(var49)) {
                                    Config.log(
                                        "Scaled non power of 2: " + var34.getIconName() + ", " + var49 + " -> " + var54
                                    );
                                } else {
                                    Config.log(
                                        "Scaled too small texture: "
                                            + var34.getIconName()
                                            + ", "
                                            + var49
                                            + " -> "
                                            + var54
                                    );
                                }

                                var47[0] = TextureUtils.scaleImage(var47[0], var54);
                            }
                        }

                        TextureMetadataSection var55 = var43.getMetadata("texture");
                        if (var55 != null) {
                            List var56 = var55.getListMipmaps();
                            if (!var56.isEmpty()) {
                                int var20 = var47[0].getWidth();
                                int var21 = var47[0].getHeight();
                                if (MathHelper.roundUpToPowerOfTwo(var20) != var20
                                    || MathHelper.roundUpToPowerOfTwo(var21) != var21) {
                                    throw new RuntimeException(
                                        "Unable to load extra miplevels, source-texture is not power of two"
                                    );
                                }
                            }

                            for (Integer var59 : var56) {
                                int var22 = var59;
                                if (var22 > 0 && var22 < var47.length - 1 && var47[var22] == null) {
                                    ResourceLocation var23 = this.completeResourceLocation(var36, var22);

                                    try {
                                        var47[var22] = TextureUtil.readBufferedImage(
                                            par0.getResource(var23).getInputStream()
                                        );
                                    } catch (IOException var28) {
                                        logger.error(
                                            "Unable to load miplevel {} from: {}", new Object[]{var22, var23, var28}
                                        );
                                    }
                                }
                            }
                        }

                        AnimationMetadataSection var57 = var43.getMetadata("animation");
                        var34.loadSprite(var47, var57);
                    } catch (RuntimeException var29) {
                        logger.error("Unable to parse metadata from " + var40, var29);
                        continue;
                    } catch (IOException var30) {
                        logger.error(
                            "Using missing texture, unable to load " + var40 + ", " + var30.getClass().getName()
                        );
                        continue;
                    }

                    var4 = Math.min(var4, Math.min(var34.getIconWidth(), var34.getIconHeight()));
                    int var44 = Math.min(
                        Integer.lowestOneBit(var34.getIconWidth()), Integer.lowestOneBit(var34.getIconHeight())
                    );
                    if (var44 < var6) {
                        logger.warn(
                            "Texture {} with size {}x{} limits mip level from {} to {}",
                            new Object[]{
                                var40,
                                var34.getIconWidth(),
                                var34.getIconHeight(),
                                MathHelper.calculateLogBaseTwo(var6),
                                MathHelper.calculateLogBaseTwo(var44)
                            }
                        );
                        var6 = var44;
                    }

                    var32.addSprite(var34);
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

        int var33 = Math.min(var4, var6);
        int var11 = MathHelper.calculateLogBaseTwo(var33);
        if (var11 < 0) {
            var11 = 0;
        }

        if (var11 < this.mipmapLevels) {
            logger.warn(
                "{}: dropping miplevel from {} to {}, because of minimum power of two: {}",
                new Object[]{this.basePath, this.mipmapLevels, var11, var33}
            );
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
        var32.addSprite(this.missingImage);
        this.skipFirst = false;
        var32.doStitch();
        logger.info(
            "Created: {}x{} {}-atlas", new Object[]{var32.getCurrentWidth(), var32.getCurrentHeight(), this.basePath}
        );
        if (Config.isShaders()) {
            ShadersTex.allocateTextureMap(
                this.getGlTextureId(),
                this.mipmapLevels,
                var32.getCurrentWidth(),
                var32.getCurrentHeight(),
                var32,
                this
            );
        } else {
            TextureUtil.allocateTextureImpl(
                this.getGlTextureId(), this.mipmapLevels, var32.getCurrentWidth(), var32.getCurrentHeight()
            );
        }

        HashMap var35 = Maps.newHashMap(this.mapRegisteredSprites);

        for (TextureAtlasSprite var14 : var32.getStichSlots()) {
            String var45 = var14.getIconName();
            var35.remove(var45);
            this.mapUploadedSprites.put(var45, var14);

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
                        var14.getFrameTextureData(0),
                        var14.getIconWidth(),
                        var14.getIconHeight(),
                        var14.getOriginX(),
                        var14.getOriginY(),
                        false,
                        false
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

        for (TextureAtlasSprite var41 : var35.values()) {
            var41.copyFrom(this.missingImage);
        }

        Config.log("Animated sprites: " + this.listAnimatedSprites.size());
        if (Config.isMultiTexture()) {
            int var39 = var32.getCurrentWidth();
            int var42 = var32.getCurrentHeight();

            for (TextureAtlasSprite var48 : var32.getStichSlots()) {
                var48.sheetWidth = var39;
                var48.sheetHeight = var42;
                var48.mipmapLevels = this.mipmapLevels;
                TextureAtlasSprite var50 = var48.spriteSingle;
                if (var50 != null) {
                    if (var50.getIconWidth() <= 0) {
                        var50.setIconWidth(var48.getIconWidth());
                        var50.setIconHeight(var48.getIconHeight());
                        var50.initSprite(var48.getIconWidth(), var48.getIconHeight(), 0, 0, false);
                        var50.clearFramesTextureData();
                        List var52 = var48.getFramesTextureData();
                        var50.setFramesTextureData(var52);
                        var50.setAnimationMetadata(var48.getAnimationMetadata());
                    }

                    var50.sheetWidth = var39;
                    var50.sheetHeight = var42;
                    var50.mipmapLevels = this.mipmapLevels;
                    var50.setAnimationIndex(var48.getAnimationIndex());
                    var48.bindSpriteTexture();
                    boolean var53 = false;
                    boolean var19 = true;

                    try {
                        TextureUtil.uploadTextureMipmap(
                            var50.getFrameTextureData(0),
                            var50.getIconWidth(),
                            var50.getIconHeight(),
                            var50.getOriginX(),
                            var50.getOriginY(),
                            var53,
                            var19
                        );
                    } catch (Exception var25) {
                        Config.dbg("Error uploading sprite single: " + var50 + ", parent: " + var48);
                        var25.printStackTrace();
                    }
                }
            }

            Config.getMinecraft().getTextureManager().bindTexture(locationBlocksTexture);
        }

        this.updateIconGrid(var32.getCurrentWidth(), var32.getCurrentHeight());
        if (Config.equals(System.getProperty("saveTextureMap"), "true")) {
            Config.dbg("Exporting texture map: " + this.basePath);
            TextureUtils.saveGlTexture(
                "debug/" + this.basePath.replaceAll("/", "_"),
                this.getGlTextureId(),
                this.mipmapLevels,
                var32.getCurrentWidth(),
                var32.getCurrentHeight()
            );
        }
    }

    public ResourceLocation completeResourceLocation(ResourceLocation par0) {
        return this.completeResourceLocation(par0, 0);
    }

    public ResourceLocation completeResourceLocation(ResourceLocation par0, int par1) {
        return this.isAbsoluteLocation(par0)
            ? new ResourceLocation(par0.getResourceDomain(), par0.getResourcePath() + ".png")
            : (
                par1 == 0
                    ? new ResourceLocation(
                        par0.getResourceDomain(),
                        String.format("%s/%s%s", this.basePath, par0.getResourcePath(), ".png")
                    )
                    : new ResourceLocation(
                        par0.getResourceDomain(),
                        String.format("%s/mipmaps/%s.%d%s", this.basePath, par0.getResourcePath(), par1, ".png")
                    )
            );
    }

    public TextureAtlasSprite getAtlasSprite(String par0) {
        TextureAtlasSprite var2 = this.mapUploadedSprites.get(par0);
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

    public TextureAtlasSprite registerSprite(ResourceLocation par0) {
        if (par0 == null) {
            throw new IllegalArgumentException("Location cannot be null!");
        }

        TextureAtlasSprite var2 = this.mapRegisteredSprites.get(par0.toString());
        if (var2 == null) {
            var2 = TextureAtlasSprite.makeAtlasSprite(par0);
            this.mapRegisteredSprites.put(par0.toString(), var2);
            var2.updateIndexInMap(this.counterIndexInMap);
            if (Config.isEmissiveTextures()) {
                this.checkEmissive(par0, var2);
            }
        }

        return var2;
    }

    @Override
    public void tick() {
        this.updateAnimations();
    }

    public void setMipmapLevels(int par0) {
        this.mipmapLevels = par0;
    }

    public TextureAtlasSprite getMissingSprite() {
        return this.missingImage;
    }

    public TextureAtlasSprite getTextureExtry(String par0) {
        return this.mapRegisteredSprites.get(par0);
    }

    public boolean setTextureEntry(String par0, TextureAtlasSprite par1) {
        if (!this.mapRegisteredSprites.containsKey(par0)) {
            this.mapRegisteredSprites.put(par0, par1);
            par1.updateIndexInMap(this.counterIndexInMap);
            return true;
        } else {
            return false;
        }
    }

    public boolean setTextureEntry(TextureAtlasSprite par0) {
        return this.setTextureEntry(par0.getIconName(), par0);
    }

    public String getBasePath() {
        return this.basePath;
    }

    public int getMipmapLevels() {
        return this.mipmapLevels;
    }

    private boolean isAbsoluteLocation(ResourceLocation par0) {
        String var2 = par0.getResourcePath();
        return this.isAbsoluteLocationPath(var2);
    }

    private boolean isAbsoluteLocationPath(String par0) {
        String var2 = par0.toLowerCase();
        return var2.startsWith("mcpatcher/") || var2.startsWith("optifine/");
    }

    public TextureAtlasSprite getSpriteSafe(String par0) {
        ResourceLocation var2 = new ResourceLocation(par0);
        return this.mapRegisteredSprites.get(var2.toString());
    }

    public TextureAtlasSprite getRegisteredSprite(ResourceLocation par0) {
        return this.mapRegisteredSprites.get(par0.toString());
    }

    private boolean isTerrainAnimationActive(TextureAtlasSprite par0) {
        return par0 == TextureUtils.iconWaterStill || par0 == TextureUtils.iconWaterFlow
            ? Config.isAnimatedWater()
            : (
                par0 == TextureUtils.iconLavaStill || par0 == TextureUtils.iconLavaFlow
                    ? Config.isAnimatedLava()
                    : (
                        par0 == TextureUtils.iconFireLayer0 || par0 == TextureUtils.iconFireLayer1
                            ? Config.isAnimatedFire()
                            : (
                                par0 == TextureUtils.iconPortal
                                    ? Config.isAnimatedPortal()
                                    : par0 == TextureUtils.iconClock
                                        || par0 == TextureUtils.iconCompass
                                        || Config.isAnimatedTerrain()
                            )
                    )
            );
    }

    public int getCountRegisteredSprites() {
        return this.counterIndexInMap.getValue();
    }

    private int detectMaxMipmapLevel(Map par0, IResourceManager par1) {
        int var3 = this.detectMinimumSpriteSize(par0, par1);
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

    private int detectMinimumSpriteSize(Map par0, IResourceManager par1) {
        HashMap var3 = new HashMap();

        for (Object var5 : par0.entrySet()) {
            Entry var6 = (Entry)var5;
            TextureAtlasSprite var7 = (TextureAtlasSprite)var6.getValue();
            ResourceLocation var8 = new ResourceLocation(var7.getIconName());
            ResourceLocation var9 = this.completeResourceLocation(var8);
            if (!var7.hasCustomLoader(par1, var8)) {
                try {
                    IResource var10 = par1.getResource(var9);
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

    private int[] getMissingImageData(int par0) {
        BufferedImage var2 = new BufferedImage(16, 16, 2);
        var2.setRGB(0, 0, 16, 16, TextureUtil.missingTextureData, 0, 16);
        BufferedImage var3 = TextureUtils.scaleImage(var2, par0);
        int[] var4 = new int[par0 * par0];
        var3.getRGB(0, 0, par0, par0, var4, 0, par0);
        return var4;
    }

    public boolean isTextureBound() {
        int var1 = GlStateManager.getBoundTexture();
        int var2 = this.getGlTextureId();
        return var1 == var2;
    }

    private void updateIconGrid(int par0, int par1) {
        this.iconGridCountX = -1;
        this.iconGridCountY = -1;
        this.iconGrid = null;
        if (this.iconGridSize > 0) {
            this.iconGridCountX = par0 / this.iconGridSize;
            this.iconGridCountY = par1 / this.iconGridSize;
            this.iconGrid = new TextureAtlasSprite[this.iconGridCountX * this.iconGridCountY];
            this.iconGridSizeU = 1.0 / this.iconGridCountX;
            this.iconGridSizeV = 1.0 / this.iconGridCountY;

            for (TextureAtlasSprite var4 : this.mapUploadedSprites.values()) {
                double var5 = 0.5 / par0;
                double var7 = 0.5 / par1;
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

    public TextureAtlasSprite getIconByUV(double par0, double par1) {
        if (this.iconGrid == null) {
            return null;
        }

        int var5 = (int)(par0 / this.iconGridSizeU);
        int var6 = (int)(par1 / this.iconGridSizeV);
        int var7 = var6 * this.iconGridCountX + var5;
        return var7 >= 0 && var7 <= this.iconGrid.length ? this.iconGrid[var7] : null;
    }

    private void checkEmissive(ResourceLocation par0, TextureAtlasSprite par1) {
        String var3 = EmissiveTextures.getSuffixEmissive();
        if (var3 != null && !par0.getResourcePath().endsWith(var3)) {
            ResourceLocation var4 = new ResourceLocation(par0.getResourceDomain(), par0.getResourcePath() + var3);
            ResourceLocation var5 = this.completeResourceLocation(var4);
            if (Config.hasResource(var5)) {
                TextureAtlasSprite var6 = this.registerSprite(var4);
                var6.isEmissive = true;
                par1.spriteEmissive = var6;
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
