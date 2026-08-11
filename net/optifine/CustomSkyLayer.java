package net.optifine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.optifine.config.ConnectedParser;
import net.optifine.config.Matches;
import net.optifine.config.RangeListInt;
import net.optifine.render.Blender;
import net.optifine.util.NumUtils;
import net.optifine.util.SmoothFloat;
import net.optifine.util.TextureUtils;

public class CustomSkyLayer {
    public String source = null;
    private int startFadeIn = -1;
    private int endFadeIn = -1;
    private int startFadeOut = -1;
    private int endFadeOut = -1;
    private int blend = 1;
    private boolean rotate = false;
    private float speed = 1.0F;
    private float[] axis;
    private RangeListInt days;
    private int daysLoop;
    private boolean weatherClear;
    private boolean weatherRain;
    private boolean weatherThunder;
    public BiomeGenBase[] biomes;
    public RangeListInt heights;
    private float transition;
    private SmoothFloat smoothPositionBrightness;
    public int textureId;
    private World lastWorld;
    public static final float[] DEFAULT_AXIS = new float[]{1.0F, 0.0F, 0.0F};
    private static final String WEATHER_CLEAR = "clear";
    private static final String WEATHER_RAIN = "rain";
    private static final String WEATHER_THUNDER = "thunder";

    public CustomSkyLayer(Properties par0, String par1) {
        this.axis = DEFAULT_AXIS;
        this.days = null;
        this.daysLoop = 8;
        this.weatherClear = true;
        this.weatherRain = false;
        this.weatherThunder = false;
        this.biomes = null;
        this.heights = null;
        this.transition = 1.0F;
        this.smoothPositionBrightness = null;
        this.textureId = -1;
        this.lastWorld = null;
        ConnectedParser var3 = new ConnectedParser("CustomSky");
        this.source = par0.getProperty("source", par1);
        this.startFadeIn = this.parseTime(par0.getProperty("startFadeIn"));
        this.endFadeIn = this.parseTime(par0.getProperty("endFadeIn"));
        this.startFadeOut = this.parseTime(par0.getProperty("startFadeOut"));
        this.endFadeOut = this.parseTime(par0.getProperty("endFadeOut"));
        this.blend = Blender.parseBlend(par0.getProperty("blend"));
        this.rotate = this.parseBoolean(par0.getProperty("rotate"), true);
        this.speed = this.parseFloat(par0.getProperty("speed"), 1.0F);
        this.axis = this.parseAxis(par0.getProperty("axis"), DEFAULT_AXIS);
        this.days = var3.parseRangeListInt(par0.getProperty("days"));
        this.daysLoop = var3.parseInt(par0.getProperty("daysLoop"), 8);
        List var4 = this.parseWeatherList(par0.getProperty("weather", "clear"));
        this.weatherClear = var4.contains("clear");
        this.weatherRain = var4.contains("rain");
        this.weatherThunder = var4.contains("thunder");
        this.biomes = var3.parseBiomes(par0.getProperty("biomes"));
        this.heights = var3.parseRangeListInt(par0.getProperty("heights"));
        this.transition = this.parseFloat(par0.getProperty("transition"), 1.0F);
    }

    private List<String> parseWeatherList(String par0) {
        List var2 = Arrays.asList("clear", "rain", "thunder");
        ArrayList var3 = new ArrayList();
        String[] var4 = Config.tokenize(par0, " ");

        for (int var5 = 0; var5 < var4.length; var5++) {
            String var6 = var4[var5];
            if (!var2.contains(var6)) {
                Config.warn("Unknown weather: " + var6);
            } else {
                var3.add(var6);
            }
        }

        return var3;
    }

    private int parseTime(String par0) {
        if (par0 == null) {
            return -1;
        }

        String[] var2 = Config.tokenize(par0, ":");
        if (var2.length != 2) {
            Config.warn("Invalid time: " + par0);
            return -1;
        }

        String var3 = var2[0];
        String var4 = var2[1];
        int var5 = Config.parseInt(var3, -1);
        int var6 = Config.parseInt(var4, -1);
        if (var5 >= 0 && var5 <= 23 && var6 >= 0 && var6 <= 59) {
            var5 -= 6;
            if (var5 < 0) {
                var5 += 24;
            }

            return var5 * 1000 + (int)(var6 / 60.0 * 1000.0);
        } else {
            Config.warn("Invalid time: " + par0);
            return -1;
        }
    }

    private boolean parseBoolean(String par0, boolean par1) {
        if (par0 == null) {
            return par1;
        }

        if (par0.toLowerCase().equals("true")) {
            return true;
        }

        if (par0.toLowerCase().equals("false")) {
            return false;
        }

        Config.warn("Unknown boolean: " + par0);
        return par1;
    }

    private float parseFloat(String par0, float par1) {
        if (par0 == null) {
            return par1;
        } else {
            float var3 = Config.parseFloat(par0, Float.MIN_VALUE);
            if (var3 == Float.MIN_VALUE) {
                Config.warn("Invalid value: " + par0);
                return par1;
            } else {
                return var3;
            }
        }
    }

    private float[] parseAxis(String par0, float[] par1) {
        if (par0 == null) {
            return par1;
        }

        String[] var3 = Config.tokenize(par0, " ");
        if (var3.length != 3) {
            Config.warn("Invalid axis: " + par0);
            return par1;
        }

        float[] var4 = new float[3];

        for (int var5 = 0; var5 < var3.length; var5++) {
            var4[var5] = Config.parseFloat(var3[var5], Float.MIN_VALUE);
            if (var4[var5] == Float.MIN_VALUE) {
                Config.warn("Invalid axis: " + par0);
                return par1;
            }

            if (var4[var5] < -1.0F || var4[var5] > 1.0F) {
                Config.warn("Invalid axis values: " + par0);
                return par1;
            }
        }

        float var9 = var4[0];
        float var6 = var4[1];
        float var7 = var4[2];
        if (var9 * var9 + var6 * var6 + var7 * var7 < 1.0E-5F) {
            Config.warn("Invalid axis values: " + par0);
            return par1;
        } else {
            return new float[]{var7, var6, -var9};
        }
    }

    public boolean isValid(String par0) {
        if (this.source == null) {
            Config.warn("No source texture: " + par0);
            return false;
        }

        this.source = TextureUtils.fixResourcePath(this.source, TextureUtils.getBasePath(par0));
        if (this.startFadeIn >= 0 && this.endFadeIn >= 0 && this.endFadeOut >= 0) {
            int var2 = this.normalizeTime(this.endFadeIn - this.startFadeIn);
            if (this.startFadeOut < 0) {
                this.startFadeOut = this.normalizeTime(this.endFadeOut - var2);
                if (this.timeBetween(this.startFadeOut, this.startFadeIn, this.endFadeIn)) {
                    this.startFadeOut = this.endFadeIn;
                }
            }

            int var3 = this.normalizeTime(this.startFadeOut - this.endFadeIn);
            int var4 = this.normalizeTime(this.endFadeOut - this.startFadeOut);
            int var5 = this.normalizeTime(this.startFadeIn - this.endFadeOut);
            int var6 = var2 + var3 + var4 + var5;
            if (var6 != 24000) {
                Config.warn("Invalid fadeIn/fadeOut times, sum is not 24h: " + var6);
                return false;
            } else if (this.speed < 0.0F) {
                Config.warn("Invalid speed: " + this.speed);
                return false;
            } else if (this.daysLoop <= 0) {
                Config.warn("Invalid daysLoop: " + this.daysLoop);
                return false;
            } else {
                return true;
            }
        } else {
            Config.warn("Invalid times, required are: startFadeIn, endFadeIn and endFadeOut.");
            return false;
        }
    }

    private int normalizeTime(int par0) {
        while (par0 >= 24000) {
            par0 -= 24000;
        }

        while (par0 < 0) {
            par0 += 24000;
        }

        return par0;
    }

    public void render(World par0, int par1, float par2, float par3, float par4) {
        float var6 = this.getPositionBrightness(par0);
        float var7 = this.getWeatherBrightness(par3, par4);
        float var8 = this.getFadeBrightness(par1);
        float var9 = var6 * var7 * var8;
        var9 = Config.limit(var9, 0.0F, 1.0F);
        if (var9 >= 1.0E-4F) {
            GlStateManager.bindTexture(this.textureId);
            Blender.setupBlend(this.blend, var9);
            GlStateManager.pushMatrix();
            if (this.rotate) {
                float var10 = 0.0F;
                if (this.speed != Math.round(this.speed)) {
                    long var11 = (par0.getWorldTime() + 18000L) / 24000L;
                    double var13 = this.speed % 1.0F;
                    double var15 = var11 * var13;
                    var10 = (float)(var15 % 1.0);
                }

                GlStateManager.rotate(360.0F * (var10 + par2 * this.speed), this.axis[0], this.axis[1], this.axis[2]);
            }

            Tessellator var18 = Tessellator.getInstance();
            GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
            GlStateManager.rotate(-90.0F, 0.0F, 0.0F, 1.0F);
            this.renderSide(var18, 4);
            GlStateManager.pushMatrix();
            GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
            this.renderSide(var18, 1);
            GlStateManager.popMatrix();
            GlStateManager.pushMatrix();
            GlStateManager.rotate(-90.0F, 1.0F, 0.0F, 0.0F);
            this.renderSide(var18, 0);
            GlStateManager.popMatrix();
            GlStateManager.rotate(90.0F, 0.0F, 0.0F, 1.0F);
            this.renderSide(var18, 5);
            GlStateManager.rotate(90.0F, 0.0F, 0.0F, 1.0F);
            this.renderSide(var18, 2);
            GlStateManager.rotate(90.0F, 0.0F, 0.0F, 1.0F);
            this.renderSide(var18, 3);
            GlStateManager.popMatrix();
        }
    }

    private float getPositionBrightness(World par0) {
        if (this.biomes == null && this.heights == null) {
            return 1.0F;
        }

        float var2 = this.getPositionBrightnessRaw(par0);
        if (this.smoothPositionBrightness == null) {
            this.smoothPositionBrightness = new SmoothFloat(var2, this.transition);
        }

        return this.smoothPositionBrightness.getSmoothValue(var2);
    }

    private float getPositionBrightnessRaw(World par0) {
        Entity var2 = Minecraft.getMinecraft().getRenderViewEntity();
        if (var2 == null) {
            return 0.0F;
        }

        BlockPos var3 = var2.getPosition();
        if (this.biomes != null) {
            BiomeGenBase var4 = par0.getBiomeGenForCoords(var3);
            if (var4 == null) {
                return 0.0F;
            }

            if (!Matches.biome(var4, this.biomes)) {
                return 0.0F;
            }
        }

        return this.heights != null && !this.heights.isInRange(var3.getY()) ? 0.0F : 1.0F;
    }

    private float getWeatherBrightness(float par0, float par1) {
        float var3 = 1.0F - par0;
        float var4 = par0 - par1;
        float var5 = 0.0F;
        if (this.weatherClear) {
            var5 += var3;
        }

        if (this.weatherRain) {
            var5 += var4;
        }

        if (this.weatherThunder) {
            var5 += par1;
        }

        return NumUtils.limit(var5, 0.0F, 1.0F);
    }

    private float getFadeBrightness(int par0) {
        if (this.timeBetween(par0, this.startFadeIn, this.endFadeIn)) {
            int var4 = this.normalizeTime(this.endFadeIn - this.startFadeIn);
            int var5 = this.normalizeTime(par0 - this.startFadeIn);
            return (float)var5 / var4;
        } else if (this.timeBetween(par0, this.endFadeIn, this.startFadeOut)) {
            return 1.0F;
        } else if (this.timeBetween(par0, this.startFadeOut, this.endFadeOut)) {
            int var2 = this.normalizeTime(this.endFadeOut - this.startFadeOut);
            int var3 = this.normalizeTime(par0 - this.startFadeOut);
            return 1.0F - (float)var3 / var2;
        } else {
            return 0.0F;
        }
    }

    private void renderSide(Tessellator par0, int par1) {
        WorldRenderer var3 = par0.getWorldRenderer();
        double var4 = par1 % 3 / 3.0;
        double var6 = par1 / 3 / 2.0;
        var3.begin(7, DefaultVertexFormats.POSITION_TEX);
        var3.pos(-100.0, -100.0, -100.0).tex(var4, var6).endVertex();
        var3.pos(-100.0, -100.0, 100.0).tex(var4, var6 + 0.5).endVertex();
        var3.pos(100.0, -100.0, 100.0).tex(var4 + 0.3333333333333333, var6 + 0.5).endVertex();
        var3.pos(100.0, -100.0, -100.0).tex(var4 + 0.3333333333333333, var6).endVertex();
        par0.draw();
    }

    public boolean isActive(World par0, int par1) {
        if (par0 != this.lastWorld) {
            this.lastWorld = par0;
            this.smoothPositionBrightness = null;
        }

        if (this.timeBetween(par1, this.endFadeOut, this.startFadeIn)) {
            return false;
        }

        if (this.days != null) {
            long var3 = par0.getWorldTime();
            long var5 = var3 - this.startFadeIn;

            while (var5 < 0L) {
                var5 += 24000 * this.daysLoop;
            }

            int var7 = (int)(var5 / 24000L);
            int var8 = var7 % this.daysLoop;
            if (!this.days.isInRange(var8)) {
                return false;
            }
        }

        return true;
    }

    private boolean timeBetween(int par0, int par1, int par2) {
        return par1 <= par2 ? par0 >= par1 && par0 <= par2 : par0 >= par1 || par0 <= par2;
    }

    @Override
    public String toString() {
        return ""
            + this.source
            + ", "
            + this.startFadeIn
            + "-"
            + this.endFadeIn
            + " "
            + this.startFadeOut
            + "-"
            + this.endFadeOut;
    }
}
