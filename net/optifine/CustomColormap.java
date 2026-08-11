package net.optifine;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.biome.BiomeGenBase;
import net.optifine.config.ConnectedParser;
import net.optifine.config.MatchBlock;
import net.optifine.config.Matches;
import net.optifine.util.TextureUtils;

public class CustomColormap implements CustomColors.IColorizer {
    public String name = null;
    public String basePath = null;
    private int format = -1;
    private MatchBlock[] matchBlocks = null;
    private String source = null;
    private int color = -1;
    private int yVariance = 0;
    private int yOffset = 0;
    private int width = 0;
    private int height = 0;
    private int[] colors = null;
    private float[][] colorsRgb = (float[][])null;
    private static final int FORMAT_UNKNOWN = -1;
    private static final int FORMAT_VANILLA = 0;
    private static final int FORMAT_GRID = 1;
    private static final int FORMAT_FIXED = 2;
    public static final String FORMAT_VANILLA_STRING = "vanilla";
    public static final String FORMAT_GRID_STRING = "grid";
    public static final String FORMAT_FIXED_STRING = "fixed";
    public static final String[] FORMAT_STRINGS = new String[]{"vanilla", "grid", "fixed"};
    public static final String KEY_FORMAT = "format";
    public static final String KEY_BLOCKS = "blocks";
    public static final String KEY_SOURCE = "source";
    public static final String KEY_COLOR = "color";
    public static final String KEY_Y_VARIANCE = "yVariance";
    public static final String KEY_Y_OFFSET = "yOffset";

    public CustomColormap(Properties par0, String par1, int par2, int par3, String par4) {
        ConnectedParser var6 = new ConnectedParser("Colormap");
        this.name = var6.parseName(par1);
        this.basePath = var6.parseBasePath(par1);
        this.format = this.parseFormat(par0.getProperty("format", par4));
        this.matchBlocks = var6.parseMatchBlocks(par0.getProperty("blocks"));
        this.source = parseTexture(par0.getProperty("source"), par1, this.basePath);
        this.color = ConnectedParser.parseColor(par0.getProperty("color"), -1);
        this.yVariance = var6.parseInt(par0.getProperty("yVariance"), 0);
        this.yOffset = var6.parseInt(par0.getProperty("yOffset"), 0);
        this.width = par2;
        this.height = par3;
    }

    private int parseFormat(String par0) {
        if (par0 == null) {
            return 0;
        }

        par0 = par0.trim();
        if (par0.equals("vanilla")) {
            return 0;
        }

        if (par0.equals("grid")) {
            return 1;
        }

        if (par0.equals("fixed")) {
            return 2;
        }

        warn("Unknown format: " + par0);
        return -1;
    }

    public boolean isValid(String par0) {
        if (this.format != 0 && this.format != 1) {
            if (this.format != 2) {
                return false;
            }

            if (this.color < 0) {
                this.color = 16777215;
            }
        } else {
            if (this.source == null) {
                warn("Source not defined: " + par0);
                return false;
            }

            this.readColors();
            if (this.colors == null) {
                return false;
            }

            if (this.color < 0) {
                if (this.format == 0) {
                    this.color = this.getColor(127, 127);
                }

                if (this.format == 1) {
                    this.color = this.getColorGrid(BiomeGenBase.plains, new BlockPos(0, 64, 0));
                }
            }
        }

        return true;
    }

    public boolean isValidMatchBlocks(String par0) {
        if (this.matchBlocks == null) {
            this.matchBlocks = this.detectMatchBlocks();
            if (this.matchBlocks == null) {
                warn("Match blocks not defined: " + par0);
                return false;
            }
        }

        return true;
    }

    private MatchBlock[] detectMatchBlocks() {
        Block var1 = Block.getBlockFromName(this.name);
        if (var1 != null) {
            return new MatchBlock[]{new MatchBlock(Block.getIdFromBlock(var1))};
        }

        Pattern var2 = Pattern.compile("^block([0-9]+).*$");
        Matcher var3 = var2.matcher(this.name);
        if (var3.matches()) {
            String var4 = var3.group(1);
            int var5 = Config.parseInt(var4, -1);
            if (var5 >= 0) {
                return new MatchBlock[]{new MatchBlock(var5)};
            }
        }

        ConnectedParser var6 = new ConnectedParser("Colormap");
        MatchBlock[] var7 = var6.parseMatchBlock(this.name);
        return var7 != null ? var7 : null;
    }

    private void readColors() {
        try {
            this.colors = null;
            if (this.source == null) {
                return;
            }

            String var1 = this.source + ".png";
            ResourceLocation var2 = new ResourceLocation(var1);
            InputStream var3 = Config.getResourceStream(var2);
            if (var3 == null) {
                return;
            }

            BufferedImage var4 = TextureUtil.readBufferedImage(var3);
            if (var4 == null) {
                return;
            }

            int var5 = var4.getWidth();
            int var6 = var4.getHeight();
            boolean var7 = this.width < 0 || this.width == var5;
            boolean var8 = this.height < 0 || this.height == var6;
            if (!var7 || !var8) {
                dbg(
                    "Non-standard palette size: "
                        + var5
                        + "x"
                        + var6
                        + ", should be: "
                        + this.width
                        + "x"
                        + this.height
                        + ", path: "
                        + var1
                );
            }

            this.width = var5;
            this.height = var6;
            if (this.width <= 0 || this.height <= 0) {
                warn("Invalid palette size: " + var5 + "x" + var6 + ", path: " + var1);
                return;
            }

            this.colors = new int[var5 * var6];
            var4.getRGB(0, 0, var5, var6, this.colors, 0, var5);
        } catch (IOException var9) {
            var9.printStackTrace();
        }
    }

    private static void dbg(String par0) {
        Config.dbg("CustomColors: " + par0);
    }

    private static void warn(String par0) {
        Config.warn("CustomColors: " + par0);
    }

    private static String parseTexture(String par0, String par1, String par2) {
        if (par0 != null) {
            par0 = par0.trim();
            String var7 = ".png";
            if (par0.endsWith(var7)) {
                par0 = par0.substring(0, par0.length() - var7.length());
            }

            return fixTextureName(par0, par2);
        } else {
            String var3 = par1;
            int var4 = par1.lastIndexOf(47);
            if (var4 >= 0) {
                var3 = par1.substring(var4 + 1);
            }

            int var5 = var3.lastIndexOf(46);
            if (var5 >= 0) {
                var3 = var3.substring(0, var5);
            }

            return fixTextureName(var3, par2);
        }
    }

    private static String fixTextureName(String par0, String par1) {
        par0 = TextureUtils.fixResourcePath(par0, par1);
        if (!par0.startsWith(par1) && !par0.startsWith("textures/") && !par0.startsWith("mcpatcher/")) {
            par0 = par1 + "/" + par0;
        }

        if (par0.endsWith(".png")) {
            par0 = par0.substring(0, par0.length() - 4);
        }

        String var2 = "textures/blocks/";
        if (par0.startsWith(var2)) {
            par0 = par0.substring(var2.length());
        }

        if (par0.startsWith("/")) {
            par0 = par0.substring(1);
        }

        return par0;
    }

    public boolean matchesBlock(BlockStateBase par0) {
        return Matches.block(par0, this.matchBlocks);
    }

    public int getColorRandom() {
        if (this.format == 2) {
            return this.color;
        }

        int var1 = CustomColors.random.nextInt(this.colors.length);
        return this.colors[var1];
    }

    public int getColor(int par0) {
        par0 = Config.limit(par0, 0, this.colors.length - 1);
        return this.colors[par0] & 16777215;
    }

    public int getColor(int par0, int par1) {
        par0 = Config.limit(par0, 0, this.width - 1);
        par1 = Config.limit(par1, 0, this.height - 1);
        return this.colors[par1 * this.width + par0] & 16777215;
    }

    public float[][] getColorsRgb() {
        if (this.colorsRgb == null) {
            this.colorsRgb = toRgb(this.colors);
        }

        return this.colorsRgb;
    }

    @Override
    public int getColor(IBlockState par0, IBlockAccess par1, BlockPos par2) {
        return this.getColor(par1, par2);
    }

    public int getColor(IBlockAccess par0, BlockPos par1) {
        BiomeGenBase var3 = CustomColors.getColorBiome(par0, par1);
        return this.getColor(var3, par1);
    }

    @Override
    public boolean isColorConstant() {
        return this.format == 2;
    }

    public int getColor(BiomeGenBase par0, BlockPos par1) {
        return this.format == 0
            ? this.getColorVanilla(par0, par1)
            : (this.format == 1 ? this.getColorGrid(par0, par1) : this.color);
    }

    public int getColorSmooth(IBlockAccess par0, double par1, double par2, double par3, int par4) {
        if (this.format == 2) {
            return this.color;
        }

        int var9 = MathHelper.floor_double(par1);
        int var10 = MathHelper.floor_double(par3);
        int var11 = MathHelper.floor_double(par3);
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        BlockPosM var16 = new BlockPosM(0, 0, 0);

        for (int var17 = var9 - par4; var17 <= var9 + par4; var17++) {
            for (int var18 = var11 - par4; var18 <= var11 + par4; var18++) {
                var16.setXyz(var17, var10, var18);
                int var19 = this.getColor(par0, var16);
                var12 += var19 >> 16 & 0xFF;
                var13 += var19 >> 8 & 0xFF;
                var14 += var19 & 0xFF;
                var15++;
            }
        }

        int var20 = var12 / var15;
        int var21 = var13 / var15;
        int var22 = var14 / var15;
        return var20 << 16 | var21 << 8 | var22;
    }

    private int getColorVanilla(BiomeGenBase par0, BlockPos par1) {
        double var3 = MathHelper.clamp_float(par0.getFloatTemperature(par1), 0.0F, 1.0F);
        double var5 = MathHelper.clamp_float(par0.getFloatRainfall(), 0.0F, 1.0F);
        var5 *= var3;
        int var7 = (int)((1.0 - var3) * (this.width - 1));
        int var8 = (int)((1.0 - var5) * (this.height - 1));
        return this.getColor(var7, var8);
    }

    private int getColorGrid(BiomeGenBase par0, BlockPos par1) {
        int var3 = par0.biomeID;
        int var4 = par1.getY() - this.yOffset;
        if (this.yVariance > 0) {
            int var5 = par1.getX() << 16 + par1.getZ();
            int var6 = Config.intHash(var5);
            int var7 = this.yVariance * 2 + 1;
            int var8 = (var6 & 0xFF) % var7 - this.yVariance;
            var4 += var8;
        }

        return this.getColor(var3, var4);
    }

    public int getLength() {
        return this.format == 2 ? 1 : this.colors.length;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    private static float[][] toRgb(int[] par0) {
        float[][] var1 = new float[par0.length][3];

        for (int var2 = 0; var2 < par0.length; var2++) {
            int var3 = par0[var2];
            float var4 = (var3 >> 16 & 0xFF) / 255.0F;
            float var5 = (var3 >> 8 & 0xFF) / 255.0F;
            float var6 = (var3 & 0xFF) / 255.0F;
            float[] var7 = var1[var2];
            var7[0] = var4;
            var7[1] = var5;
            var7[2] = var6;
        }

        return var1;
    }

    public void addMatchBlock(MatchBlock par0) {
        if (this.matchBlocks == null) {
            this.matchBlocks = new MatchBlock[0];
        }

        this.matchBlocks = (MatchBlock[])Config.addObjectToArray(this.matchBlocks, par0);
    }

    public void addMatchBlock(int par0, int par1) {
        MatchBlock var3 = this.getMatchBlock(par0);
        if (var3 != null) {
            if (par1 >= 0) {
                var3.addMetadata(par1);
            }
        } else {
            this.addMatchBlock(new MatchBlock(par0, par1));
        }
    }

    private MatchBlock getMatchBlock(int par0) {
        if (this.matchBlocks == null) {
            return null;
        }

        for (int var2 = 0; var2 < this.matchBlocks.length; var2++) {
            MatchBlock var3 = this.matchBlocks[var2];
            if (var3.getBlockId() == par0) {
                return var3;
            }
        }

        return null;
    }

    public int[] getMatchBlockIds() {
        if (this.matchBlocks == null) {
            return null;
        }

        HashSet var1 = new HashSet();

        for (int var2 = 0; var2 < this.matchBlocks.length; var2++) {
            MatchBlock var3 = this.matchBlocks[var2];
            if (var3.getBlockId() >= 0) {
                var1.add(var3.getBlockId());
            }
        }

        Integer[] var5 = var1.toArray(new Integer[var1.size()]);
        int[] var6 = new int[var5.length];

        for (int var4 = 0; var4 < var5.length; var4++) {
            var6[var4] = var5[var4];
        }

        return var6;
    }

    @Override
    public String toString() {
        return ""
            + this.basePath
            + "/"
            + this.name
            + ", blocks: "
            + Config.arrayToString(this.matchBlocks)
            + ", source: "
            + this.source;
    }
}
