package net.optifine.util;

import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.layers.LayerMooshroomMushroom;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.ITickableTextureObject;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.src.Config;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.optifine.BetterGrass;
import net.optifine.BetterSnow;
import net.optifine.CustomBlockLayers;
import net.optifine.CustomColors;
import net.optifine.CustomGuis;
import net.optifine.CustomItems;
import net.optifine.CustomLoadingScreens;
import net.optifine.CustomPanorama;
import net.optifine.CustomSky;
import net.optifine.Lang;
import net.optifine.NaturalTextures;
import net.optifine.RandomEntities;
import net.optifine.SmartLeaves;
import net.optifine.TextureAnimations;
import net.optifine.entity.model.CustomEntityModels;
import net.optifine.shaders.MultiTexID;
import net.optifine.shaders.Shaders;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjglx.opengl.GLContext;

public class TextureUtils {
    public static final String texGrassTop = "grass_top";
    public static final String texStone = "stone";
    public static final String texDirt = "dirt";
    public static final String texCoarseDirt = "coarse_dirt";
    public static final String texGrassSide = "grass_side";
    public static final String texStoneslabSide = "stone_slab_side";
    public static final String texStoneslabTop = "stone_slab_top";
    public static final String texBedrock = "bedrock";
    public static final String texSand = "sand";
    public static final String texGravel = "gravel";
    public static final String texLogOak = "log_oak";
    public static final String texLogBigOak = "log_big_oak";
    public static final String texLogAcacia = "log_acacia";
    public static final String texLogSpruce = "log_spruce";
    public static final String texLogBirch = "log_birch";
    public static final String texLogJungle = "log_jungle";
    public static final String texLogOakTop = "log_oak_top";
    public static final String texLogBigOakTop = "log_big_oak_top";
    public static final String texLogAcaciaTop = "log_acacia_top";
    public static final String texLogSpruceTop = "log_spruce_top";
    public static final String texLogBirchTop = "log_birch_top";
    public static final String texLogJungleTop = "log_jungle_top";
    public static final String texLeavesOak = "leaves_oak";
    public static final String texLeavesBigOak = "leaves_big_oak";
    public static final String texLeavesAcacia = "leaves_acacia";
    public static final String texLeavesBirch = "leaves_birch";
    public static final String texLeavesSpuce = "leaves_spruce";
    public static final String texLeavesJungle = "leaves_jungle";
    public static final String texGoldOre = "gold_ore";
    public static final String texIronOre = "iron_ore";
    public static final String texCoalOre = "coal_ore";
    public static final String texObsidian = "obsidian";
    public static final String texGrassSideOverlay = "grass_side_overlay";
    public static final String texSnow = "snow";
    public static final String texGrassSideSnowed = "grass_side_snowed";
    public static final String texMyceliumSide = "mycelium_side";
    public static final String texMyceliumTop = "mycelium_top";
    public static final String texDiamondOre = "diamond_ore";
    public static final String texRedstoneOre = "redstone_ore";
    public static final String texLapisOre = "lapis_ore";
    public static final String texCactusSide = "cactus_side";
    public static final String texClay = "clay";
    public static final String texFarmlandWet = "farmland_wet";
    public static final String texFarmlandDry = "farmland_dry";
    public static final String texNetherrack = "netherrack";
    public static final String texSoulSand = "soul_sand";
    public static final String texGlowstone = "glowstone";
    public static final String texLeavesSpruce = "leaves_spruce";
    public static final String texLeavesSpruceOpaque = "leaves_spruce_opaque";
    public static final String texEndStone = "end_stone";
    public static final String texSandstoneTop = "sandstone_top";
    public static final String texSandstoneBottom = "sandstone_bottom";
    public static final String texRedstoneLampOff = "redstone_lamp_off";
    public static final String texRedstoneLampOn = "redstone_lamp_on";
    public static final String texWaterStill = "water_still";
    public static final String texWaterFlow = "water_flow";
    public static final String texLavaStill = "lava_still";
    public static final String texLavaFlow = "lava_flow";
    public static final String texFireLayer0 = "fire_layer_0";
    public static final String texFireLayer1 = "fire_layer_1";
    public static final String texPortal = "portal";
    public static final String texGlass = "glass";
    public static final String texGlassPaneTop = "glass_pane_top";
    public static final String texCompass = "compass";
    public static final String texClock = "clock";
    public static TextureAtlasSprite iconGrassTop;
    public static TextureAtlasSprite iconGrassSide;
    public static TextureAtlasSprite iconGrassSideOverlay;
    public static TextureAtlasSprite iconSnow;
    public static TextureAtlasSprite iconGrassSideSnowed;
    public static TextureAtlasSprite iconMyceliumSide;
    public static TextureAtlasSprite iconMyceliumTop;
    public static TextureAtlasSprite iconWaterStill;
    public static TextureAtlasSprite iconWaterFlow;
    public static TextureAtlasSprite iconLavaStill;
    public static TextureAtlasSprite iconLavaFlow;
    public static TextureAtlasSprite iconPortal;
    public static TextureAtlasSprite iconFireLayer0;
    public static TextureAtlasSprite iconFireLayer1;
    public static TextureAtlasSprite iconGlass;
    public static TextureAtlasSprite iconGlassPaneTop;
    public static TextureAtlasSprite iconCompass;
    public static TextureAtlasSprite iconClock;
    public static final String SPRITE_PREFIX_BLOCKS = "minecraft:blocks/";
    public static final String SPRITE_PREFIX_ITEMS = "minecraft:items/";
    private static IntBuffer staticBuffer = GLAllocation.createDirectIntBuffer(256);

    public static void update() {
        TextureMap var0 = getTextureMapBlocks();
        if (var0 != null) {
            String var1 = "minecraft:blocks/";
            iconGrassTop = var0.getSpriteSafe(var1 + "grass_top");
            iconGrassSide = var0.getSpriteSafe(var1 + "grass_side");
            iconGrassSideOverlay = var0.getSpriteSafe(var1 + "grass_side_overlay");
            iconSnow = var0.getSpriteSafe(var1 + "snow");
            iconGrassSideSnowed = var0.getSpriteSafe(var1 + "grass_side_snowed");
            iconMyceliumSide = var0.getSpriteSafe(var1 + "mycelium_side");
            iconMyceliumTop = var0.getSpriteSafe(var1 + "mycelium_top");
            iconWaterStill = var0.getSpriteSafe(var1 + "water_still");
            iconWaterFlow = var0.getSpriteSafe(var1 + "water_flow");
            iconLavaStill = var0.getSpriteSafe(var1 + "lava_still");
            iconLavaFlow = var0.getSpriteSafe(var1 + "lava_flow");
            iconFireLayer0 = var0.getSpriteSafe(var1 + "fire_layer_0");
            iconFireLayer1 = var0.getSpriteSafe(var1 + "fire_layer_1");
            iconPortal = var0.getSpriteSafe(var1 + "portal");
            iconGlass = var0.getSpriteSafe(var1 + "glass");
            iconGlassPaneTop = var0.getSpriteSafe(var1 + "glass_pane_top");
            String var2 = "minecraft:items/";
            iconCompass = var0.getSpriteSafe(var2 + "compass");
            iconClock = var0.getSpriteSafe(var2 + "clock");
        }
    }

    public static BufferedImage fixTextureDimensions(String par0, BufferedImage par1) {
        if (par0.startsWith("/mob/zombie") || par0.startsWith("/mob/pigzombie")) {
            int var2 = par1.getWidth();
            int var3 = par1.getHeight();
            if (var2 == var3 * 2) {
                BufferedImage var4 = new BufferedImage(var2, var3 * 2, 2);
                Graphics2D var5 = var4.createGraphics();
                var5.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                var5.drawImage(par1, 0, 0, var2, var3, (ImageObserver)null);
                return var4;
            }
        }

        return par1;
    }

    public static int ceilPowerOfTwo(int par0) {
        byte var1 = 1;

        while (var1 < par0) {
            var1 *= 2;
        }

        return var1;
    }

    public static int getPowerOfTwo(int par0) {
        byte var1 = 1;

        int var2;
        for (var2 = 0; var1 < par0; var2++) {
            var1 *= 2;
        }

        return var2;
    }

    public static int twoToPower(int par0) {
        byte var1 = 1;

        for (int var2 = 0; var2 < par0; var2++) {
            var1 *= 2;
        }

        return var1;
    }

    public static ITextureObject getTexture(ResourceLocation par0) {
        ITextureObject var1 = Config.getTextureManager().getTexture(par0);
        if (var1 != null) {
            return var1;
        }

        if (!Config.hasResource(par0)) {
            return null;
        }

        SimpleTexture var2 = new SimpleTexture(par0);
        Config.getTextureManager().loadTexture(par0, var2);
        return var2;
    }

    public static void resourcesReloaded(IResourceManager par0) {
        if (getTextureMapBlocks() != null) {
            Config.dbg("*** Reloading custom textures ***");
            CustomSky.reset();
            TextureAnimations.reset();
            update();
            NaturalTextures.update();
            BetterGrass.update();
            BetterSnow.update();
            TextureAnimations.update();
            CustomColors.update();
            CustomSky.update();
            RandomEntities.update();
            CustomItems.updateModels();
            CustomEntityModels.update();
            Shaders.resourcesReloaded();
            Lang.resourcesReloaded();
            Config.updateTexturePackClouds();
            SmartLeaves.updateLeavesModels();
            CustomPanorama.update();
            CustomGuis.update();
            LayerMooshroomMushroom.update();
            CustomLoadingScreens.update();
            CustomBlockLayers.update();
            Config.getTextureManager().tick();
        }
    }

    public static TextureMap getTextureMapBlocks() {
        return Minecraft.getMinecraft().getTextureMapBlocks();
    }

    public static void registerResourceListener() {
        IResourceManager var0 = Config.getResourceManager();
        if (var0 instanceof IReloadableResourceManager) {
            IReloadableResourceManager var1 = (IReloadableResourceManager)var0;
            IResourceManagerReloadListener var2 = new IResourceManagerReloadListener() {
                @Override
                public void onResourceManagerReload(IResourceManager par0) {
                    TextureUtils.resourcesReloaded(par0);
                }
            };
            var1.registerReloadListener(var2);
        }

        ITickableTextureObject var3 = new ITickableTextureObject() {
            @Override
            public void tick() {
                TextureAnimations.updateAnimations();
            }

            @Override
            public void loadTexture(IResourceManager par0) throws IOException {
            }

            @Override
            public int getGlTextureId() {
                return 0;
            }

            @Override
            public void setBlurMipmap(boolean par0, boolean par1) {
            }

            @Override
            public void restoreLastBlurMipmap() {
            }

            @Override
            public MultiTexID getMultiTexID() {
                return null;
            }
        };
        ResourceLocation var4 = new ResourceLocation("optifine/TickableTextures");
        Config.getTextureManager().loadTickableTexture(var4, var3);
    }

    public static ResourceLocation fixResourceLocation(ResourceLocation par0, String par1) {
        if (!par0.getResourceDomain().equals("minecraft")) {
            return par0;
        }

        String var2 = par0.getResourcePath();
        String var3 = fixResourcePath(var2, par1);
        if (var3 != var2) {
            par0 = new ResourceLocation(par0.getResourceDomain(), var3);
        }

        return par0;
    }

    public static String fixResourcePath(String par0, String par1) {
        String var2 = "assets/minecraft/";
        if (par0.startsWith(var2)) {
            return par0.substring(var2.length());
        }

        if (par0.startsWith("./")) {
            par0 = par0.substring(2);
            if (!par1.endsWith("/")) {
                par1 = par1 + "/";
            }

            return par1 + par0;
        } else {
            if (par0.startsWith("/~")) {
                par0 = par0.substring(1);
            }

            String var3 = "mcpatcher/";
            if (par0.startsWith("~/")) {
                par0 = par0.substring(2);
                return var3 + par0;
            } else {
                return par0.startsWith("/") ? var3 + par0.substring(1) : par0;
            }
        }
    }

    public static String getBasePath(String par0) {
        int var1 = par0.lastIndexOf(47);
        return var1 < 0 ? "" : par0.substring(0, var1);
    }

    public static void applyAnisotropicLevel() {
        if (GLContext.getCapabilities().GL_EXT_texture_filter_anisotropic) {
            float var0 = GL11.glGetFloat(34047);
            float var1 = Config.getAnisotropicFilterLevel();
            var1 = Math.min(var1, var0);
            GL11.glTexParameterf(3553, 34046, var1);
        }
    }

    public static void bindTexture(int par0) {
        GlStateManager.bindTexture(par0);
    }

    public static boolean isPowerOfTwo(int par0) {
        int var1 = MathHelper.roundUpToPowerOfTwo(par0);
        return var1 == par0;
    }

    public static BufferedImage scaleImage(BufferedImage par0, int par1) {
        int var2 = par0.getWidth();
        int var3 = par0.getHeight();
        int var4 = var3 * par1 / var2;
        BufferedImage var5 = new BufferedImage(par1, var4, 2);
        Graphics2D var6 = var5.createGraphics();
        Object var7 = RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR;
        if (par1 < var2 || par1 % var2 != 0) {
            var7 = RenderingHints.VALUE_INTERPOLATION_BILINEAR;
        }

        var6.setRenderingHint(RenderingHints.KEY_INTERPOLATION, var7);
        var6.drawImage(par0, 0, 0, par1, var4, (ImageObserver)null);
        return var5;
    }

    public static int scaleToGrid(int par0, int par1) {
        if (par0 == par1) {
            return par0;
        }

        int var2 = par0 / par1 * par1;

        while (var2 < par0) {
            var2 += par1;
        }

        return var2;
    }

    public static int scaleToMin(int par0, int par1) {
        if (par0 >= par1) {
            return par0;
        }

        int var2 = par1 / par0 * par0;

        while (var2 < par1) {
            var2 += par0;
        }

        return var2;
    }

    public static Dimension getImageSize(InputStream par0, String par1) {
        Iterator var2 = ImageIO.getImageReadersBySuffix(par1);

        while (var2.hasNext()) {
            ImageReader var3 = (ImageReader)var2.next();

            Dimension var4;
            try {
                ImageInputStream var5 = ImageIO.createImageInputStream(par0);
                var3.setInput(var5);
                int var6 = var3.getWidth(var3.getMinIndex());
                int var7 = var3.getHeight(var3.getMinIndex());
                var4 = new Dimension(var6, var7);
            } catch (IOException var11) {
                continue;
            } finally {
                var3.dispose();
            }

            return var4;
        }

        return null;
    }

    public static void dbgMipmaps(TextureAtlasSprite par0) {
        int[][] var1 = par0.getFrameTextureData(0);

        for (int var2 = 0; var2 < var1.length; var2++) {
            int[] var3 = var1[var2];
            if (var3 == null) {
                Config.dbg("" + var2 + ": " + var3);
            } else {
                Config.dbg("" + var2 + ": " + var3.length);
            }
        }
    }

    public static void saveGlTexture(String par0, int par1, int par2, int par3, int par4) {
        bindTexture(par1);
        GL11.glPixelStorei(3333, 1);
        GL11.glPixelStorei(3317, 1);
        File var5 = new File(par0);
        File var6 = var5.getParentFile();
        if (var6 != null) {
            var6.mkdirs();
        }

        for (int var7 = 0; var7 < 16; var7++) {
            File var8 = new File(par0 + "_" + var7 + ".png");
            var8.delete();
        }

        for (int var17 = 0; var17 <= par2; var17++) {
            File var18 = new File(par0 + "_" + var17 + ".png");
            int var9 = par3 >> var17;
            int var10 = par4 >> var17;
            int var11 = var9 * var10;
            IntBuffer var12 = BufferUtils.createIntBuffer(var11);
            int[] var13 = new int[var11];
            GL11.glGetTexImage(3553, var17, 32993, 33639, var12);
            var12.get(var13);
            BufferedImage var14 = new BufferedImage(var9, var10, 2);
            var14.setRGB(0, 0, var9, var10, var13, 0, var9);

            try {
                ImageIO.write(var14, "png", var18);
                Config.dbg("Exported: " + var18);
            } catch (Exception var16) {
                Config.warn("Error writing: " + var18);
                Config.warn("" + var16.getClass().getName() + ": " + var16.getMessage());
            }
        }
    }

    public static void generateCustomMipmaps(TextureAtlasSprite par0, int par1) {
        int var2 = par0.getIconWidth();
        int var3 = par0.getIconHeight();
        if (par0.getFrameCount() < 1) {
            ArrayList var4 = new ArrayList();
            int[][] var5 = new int[par1 + 1][];
            int[] var6 = new int[var2 * var3];
            var5[0] = var6;
            var4.add(var5);
            par0.setFramesTextureData(var4);
        }

        ArrayList var12 = new ArrayList();
        int var13 = par0.getFrameCount();

        for (int var14 = 0; var14 < var13; var14++) {
            int[] var7 = getFrameData(par0, var14, 0);
            if (var7 == null || var7.length < 1) {
                var7 = new int[var2 * var3];
            }

            if (var7.length != var2 * var3) {
                int var8 = (int)Math.round(Math.sqrt(var7.length));
                if (var8 * var8 != var7.length) {
                    var7 = new int[1];
                    var8 = 1;
                }

                BufferedImage var9 = new BufferedImage(var8, var8, 2);
                var9.setRGB(0, 0, var8, var8, var7, 0, var8);
                BufferedImage var10 = scaleImage(var9, var2);
                int[] var11 = new int[var2 * var3];
                var10.getRGB(0, 0, var2, var3, var11, 0, var2);
                var7 = var11;
            }

            int[][] var15 = new int[par1 + 1][];
            var15[0] = var7;
            var12.add(var15);
        }

        par0.setFramesTextureData(var12);
        par0.generateMipmaps(par1);
    }

    public static int[] getFrameData(TextureAtlasSprite par0, int par1, int par2) {
        List var3 = par0.getFramesTextureData();
        if (var3.size() <= par1) {
            return null;
        }

        int[][] var4 = (int[][])var3.get(par1);
        return var4 != null && var4.length > par2 ? var4[par2] : null;
    }

    public static int getGLMaximumTextureSize() {
        for (int var0 = 65536; var0 > 0; var0 >>= 1) {
            GlStateManager.glTexImage2D(32868, 0, 6408, var0, var0, 0, 6408, 5121, (IntBuffer)null);
            int var1 = GL11.glGetError();
            int var2 = GlStateManager.glGetTexLevelParameteri(32868, 0, 4096);
            if (var2 != 0) {
                return var0;
            }
        }

        return -1;
    }
}
