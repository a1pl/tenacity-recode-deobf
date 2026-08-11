package net.optifine;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Properties;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.init.Blocks;
import net.minecraft.src.Config;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.BiomeGenBase;
import net.optifine.config.ConnectedParser;
import net.optifine.config.MatchBlock;
import net.optifine.config.Matches;
import net.optifine.config.NbtTagValue;
import net.optifine.config.RangeInt;
import net.optifine.config.RangeListInt;
import net.optifine.util.MathUtils;
import net.optifine.util.TextureUtils;

public class ConnectedProperties {
    public String name = null;
    public String basePath = null;
    public MatchBlock[] matchBlocks = null;
    public int[] metadatas = null;
    public String[] matchTiles = null;
    public int method = 0;
    public String[] tiles = null;
    public int connect = 0;
    public int faces = 63;
    public BiomeGenBase[] biomes = null;
    public RangeListInt heights = null;
    public int renderPass = 0;
    public boolean innerSeams = false;
    public int[] ctmTileIndexes = null;
    public int width = 0;
    public int height = 0;
    public int[] weights = null;
    public int randomLoops = 0;
    public int symmetry = 1;
    public boolean linked = false;
    public NbtTagValue nbtName = null;
    public int[] sumWeights = null;
    public int sumAllWeights = 1;
    public TextureAtlasSprite[] matchTileIcons = null;
    public TextureAtlasSprite[] tileIcons = null;
    public MatchBlock[] connectBlocks = null;
    public String[] connectTiles = null;
    public TextureAtlasSprite[] connectTileIcons = null;
    public int tintIndex = -1;
    public IBlockState tintBlockState = Blocks.air.getDefaultState();
    public EnumWorldBlockLayer layer = null;
    public static final int METHOD_NONE = 0;
    public static final int METHOD_CTM = 1;
    public static final int METHOD_HORIZONTAL = 2;
    public static final int METHOD_TOP = 3;
    public static final int METHOD_RANDOM = 4;
    public static final int METHOD_REPEAT = 5;
    public static final int METHOD_VERTICAL = 6;
    public static final int METHOD_FIXED = 7;
    public static final int METHOD_HORIZONTAL_VERTICAL = 8;
    public static final int METHOD_VERTICAL_HORIZONTAL = 9;
    public static final int METHOD_CTM_COMPACT = 10;
    public static final int METHOD_OVERLAY = 11;
    public static final int METHOD_OVERLAY_FIXED = 12;
    public static final int METHOD_OVERLAY_RANDOM = 13;
    public static final int METHOD_OVERLAY_REPEAT = 14;
    public static final int METHOD_OVERLAY_CTM = 15;
    public static final int CONNECT_NONE = 0;
    public static final int CONNECT_BLOCK = 1;
    public static final int CONNECT_TILE = 2;
    public static final int CONNECT_MATERIAL = 3;
    public static final int CONNECT_UNKNOWN = 128;
    public static final int FACE_BOTTOM = 1;
    public static final int FACE_TOP = 2;
    public static final int FACE_NORTH = 4;
    public static final int FACE_SOUTH = 8;
    public static final int FACE_WEST = 16;
    public static final int FACE_EAST = 32;
    public static final int FACE_SIDES = 60;
    public static final int FACE_ALL = 63;
    public static final int FACE_UNKNOWN = 128;
    public static final int SYMMETRY_NONE = 1;
    public static final int SYMMETRY_OPPOSITE = 2;
    public static final int SYMMETRY_ALL = 6;
    public static final int SYMMETRY_UNKNOWN = 128;
    public static final String TILE_SKIP_PNG = "<skip>.png";
    public static final String TILE_DEFAULT_PNG = "<default>.png";

    public ConnectedProperties(Properties par0, String par1) {
        ConnectedParser var3 = new ConnectedParser("ConnectedTextures");
        this.name = var3.parseName(par1);
        this.basePath = var3.parseBasePath(par1);
        this.matchBlocks = var3.parseMatchBlocks(par0.getProperty("matchBlocks"));
        this.metadatas = var3.parseIntList(par0.getProperty("metadata"));
        this.matchTiles = this.parseMatchTiles(par0.getProperty("matchTiles"));
        this.method = parseMethod(par0.getProperty("method"));
        this.tiles = this.parseTileNames(par0.getProperty("tiles"));
        this.connect = parseConnect(par0.getProperty("connect"));
        this.faces = parseFaces(par0.getProperty("faces"));
        this.biomes = var3.parseBiomes(par0.getProperty("biomes"));
        this.heights = var3.parseRangeListInt(par0.getProperty("heights"));
        if (this.heights == null) {
            int var4 = var3.parseInt(par0.getProperty("minHeight"), -1);
            int var5 = var3.parseInt(par0.getProperty("maxHeight"), 1024);
            if (var4 != -1 || var5 != 1024) {
                this.heights = new RangeListInt(new RangeInt(var4, var5));
            }
        }

        this.renderPass = var3.parseInt(par0.getProperty("renderPass"), -1);
        this.innerSeams = var3.parseBoolean(par0.getProperty("innerSeams"), false);
        this.ctmTileIndexes = this.parseCtmTileIndexes(par0);
        this.width = var3.parseInt(par0.getProperty("width"), -1);
        this.height = var3.parseInt(par0.getProperty("height"), -1);
        this.weights = var3.parseIntList(par0.getProperty("weights"));
        this.randomLoops = var3.parseInt(par0.getProperty("randomLoops"), 0);
        this.symmetry = parseSymmetry(par0.getProperty("symmetry"));
        this.linked = var3.parseBoolean(par0.getProperty("linked"), false);
        this.nbtName = var3.parseNbtTagValue("name", par0.getProperty("name"));
        this.connectBlocks = var3.parseMatchBlocks(par0.getProperty("connectBlocks"));
        this.connectTiles = this.parseMatchTiles(par0.getProperty("connectTiles"));
        this.tintIndex = var3.parseInt(par0.getProperty("tintIndex"), -1);
        this.tintBlockState = var3.parseBlockState(par0.getProperty("tintBlock"), Blocks.air.getDefaultState());
        this.layer = var3.parseBlockRenderLayer(par0.getProperty("layer"), EnumWorldBlockLayer.CUTOUT_MIPPED);
    }

    private int[] parseCtmTileIndexes(Properties par0) {
        if (this.tiles == null) {
            return null;
        }

        HashMap var2 = new HashMap();

        for (Object var4 : par0.keySet()) {
            if (var4 instanceof String) {
                String var5 = (String)var4;
                String var6 = "ctm.";
                if (var5.startsWith(var6)) {
                    String var7 = var5.substring(var6.length());
                    String var8 = par0.getProperty(var5);
                    if (var8 != null) {
                        var8 = var8.trim();
                        int var9 = Config.parseInt(var7, -1);
                        if (var9 >= 0 && var9 <= 46) {
                            int var10 = Config.parseInt(var8, -1);
                            if (var10 >= 0 && var10 < this.tiles.length) {
                                var2.put(var9, var10);
                            } else {
                                Config.warn("Invalid CTM tile index: " + var8);
                            }
                        } else {
                            Config.warn("Invalid CTM index: " + var7);
                        }
                    }
                }
            }
        }

        if (var2.isEmpty()) {
            return null;
        }

        int[] var11 = new int[47];

        for (int var12 = 0; var12 < var11.length; var12++) {
            var11[var12] = -1;
            if (var2.containsKey(var12)) {
                var11[var12] = (Integer)var2.get(var12);
            }
        }

        return var11;
    }

    private String[] parseMatchTiles(String par0) {
        if (par0 == null) {
            return null;
        }

        String[] var2 = Config.tokenize(par0, " ");

        for (int var3 = 0; var3 < var2.length; var3++) {
            String var4 = var2[var3];
            if (var4.endsWith(".png")) {
                var4 = var4.substring(0, var4.length() - 4);
            }

            var4 = TextureUtils.fixResourcePath(var4, this.basePath);
            var2[var3] = var4;
        }

        return var2;
    }

    private static String parseName(String par0) {
        String var1 = par0;
        int var2 = par0.lastIndexOf(47);
        if (var2 >= 0) {
            var1 = par0.substring(var2 + 1);
        }

        int var3 = var1.lastIndexOf(46);
        if (var3 >= 0) {
            var1 = var1.substring(0, var3);
        }

        return var1;
    }

    private static String parseBasePath(String par0) {
        int var1 = par0.lastIndexOf(47);
        return var1 < 0 ? "" : par0.substring(0, var1);
    }

    private String[] parseTileNames(String par0) {
        if (par0 == null) {
            return null;
        }

        ArrayList var2 = new ArrayList();
        String[] var3 = Config.tokenize(par0, " ,");

        for (int var4 = 0; var4 < var3.length; var4++) {
            String var5 = var3[var4];
            if (var5.contains("-")) {
                String[] var6 = Config.tokenize(var5, "-");
                if (var6.length == 2) {
                    int var7 = Config.parseInt(var6[0], -1);
                    int var8 = Config.parseInt(var6[1], -1);
                    if (var7 >= 0 && var8 >= 0) {
                        if (var7 > var8) {
                            Config.warn("Invalid interval: " + var5 + ", when parsing: " + par0);
                            continue;
                        }

                        for (int var9 = var7; var9 <= var8; var9++) {
                            var2.add(String.valueOf(var9));
                        }
                        continue;
                    }
                }
            }

            var2.add(var5);
        }

        String[] var10 = var2.toArray(new String[var2.size()]);

        for (int var11 = 0; var11 < var10.length; var11++) {
            String var12 = var10[var11];
            var12 = TextureUtils.fixResourcePath(var12, this.basePath);
            if (!var12.startsWith(this.basePath) && !var12.startsWith("textures/") && !var12.startsWith("mcpatcher/")) {
                var12 = this.basePath + "/" + var12;
            }

            if (var12.endsWith(".png")) {
                var12 = var12.substring(0, var12.length() - 4);
            }

            if (var12.startsWith("/")) {
                var12 = var12.substring(1);
            }

            var10[var11] = var12;
        }

        return var10;
    }

    private static int parseSymmetry(String par0) {
        if (par0 == null) {
            return 1;
        }

        par0 = par0.trim();
        if (par0.equals("opposite")) {
            return 2;
        }

        if (par0.equals("all")) {
            return 6;
        }

        Config.warn("Unknown symmetry: " + par0);
        return 1;
    }

    private static int parseFaces(String par0) {
        if (par0 == null) {
            return 63;
        }

        String[] var1 = Config.tokenize(par0, " ,");
        int var2 = 0;

        for (int var3 = 0; var3 < var1.length; var3++) {
            String var4 = var1[var3];
            int var5 = parseFace(var4);
            var2 |= var5;
        }

        return var2;
    }

    private static int parseFace(String par0) {
        par0 = par0.toLowerCase();
        if (par0.equals("bottom") || par0.equals("down")) {
            return 1;
        }

        if (par0.equals("top") || par0.equals("up")) {
            return 2;
        }

        if (par0.equals("north")) {
            return 4;
        }

        if (par0.equals("south")) {
            return 8;
        }

        if (par0.equals("east")) {
            return 32;
        }

        if (par0.equals("west")) {
            return 16;
        }

        if (par0.equals("sides")) {
            return 60;
        }

        if (par0.equals("all")) {
            return 63;
        }

        Config.warn("Unknown face: " + par0);
        return 128;
    }

    private static int parseConnect(String par0) {
        if (par0 == null) {
            return 0;
        }

        par0 = par0.trim();
        if (par0.equals("block")) {
            return 1;
        }

        if (par0.equals("tile")) {
            return 2;
        }

        if (par0.equals("material")) {
            return 3;
        }

        Config.warn("Unknown connect: " + par0);
        return 128;
    }

    public static IProperty getProperty(String par0, Collection par1) {
        for (Object var3 : par1) {
            IProperty var4 = (IProperty)var3;
            if (par0.equals(var4.getName())) {
                return var4;
            }
        }

        return null;
    }

    private static int parseMethod(String par0) {
        if (par0 == null) {
            return 1;
        }

        par0 = par0.trim();
        if (par0.equals("ctm") || par0.equals("glass")) {
            return 1;
        }

        if (par0.equals("ctm_compact")) {
            return 10;
        }

        if (par0.equals("horizontal") || par0.equals("bookshelf")) {
            return 2;
        }

        if (par0.equals("vertical")) {
            return 6;
        }

        if (par0.equals("top")) {
            return 3;
        }

        if (par0.equals("random")) {
            return 4;
        }

        if (par0.equals("repeat")) {
            return 5;
        }

        if (par0.equals("fixed")) {
            return 7;
        }

        if (par0.equals("horizontal+vertical") || par0.equals("h+v")) {
            return 8;
        }

        if (par0.equals("vertical+horizontal") || par0.equals("v+h")) {
            return 9;
        }

        if (par0.equals("overlay")) {
            return 11;
        }

        if (par0.equals("overlay_fixed")) {
            return 12;
        }

        if (par0.equals("overlay_random")) {
            return 13;
        }

        if (par0.equals("overlay_repeat")) {
            return 14;
        }

        if (par0.equals("overlay_ctm")) {
            return 15;
        }

        Config.warn("Unknown method: " + par0);
        return 0;
    }

    public boolean isValid(String par0) {
        if (this.name == null || this.name.length() <= 0) {
            Config.warn("No name found: " + par0);
            return false;
        }

        if (this.basePath == null) {
            Config.warn("No base path found: " + par0);
            return false;
        }

        if (this.matchBlocks == null) {
            this.matchBlocks = this.detectMatchBlocks();
        }

        if (this.matchTiles == null && this.matchBlocks == null) {
            this.matchTiles = this.detectMatchTiles();
        }

        if (this.matchBlocks == null && this.matchTiles == null) {
            Config.warn("No matchBlocks or matchTiles specified: " + par0);
            return false;
        }

        if (this.method == 0) {
            Config.warn("No method: " + par0);
            return false;
        }

        if (this.tiles != null && this.tiles.length > 0) {
            if (this.connect == 0) {
                this.connect = this.detectConnect();
            }

            if (this.connect == 128) {
                Config.warn("Invalid connect in: " + par0);
                return false;
            }

            if (this.renderPass > 0) {
                Config.warn("Render pass not supported: " + this.renderPass);
                return false;
            }

            if ((this.faces & 128) != 0) {
                Config.warn("Invalid faces in: " + par0);
                return false;
            }

            if ((this.symmetry & 128) != 0) {
                Config.warn("Invalid symmetry in: " + par0);
                return false;
            }

            switch (this.method) {
                case 1:
                    return this.isValidCtm(par0);
                case 2:
                    return this.isValidHorizontal(par0);
                case 3:
                    return this.isValidTop(par0);
                case 4:
                    return this.isValidRandom(par0);
                case 5:
                    return this.isValidRepeat(par0);
                case 6:
                    return this.isValidVertical(par0);
                case 7:
                    return this.isValidFixed(par0);
                case 8:
                    return this.isValidHorizontalVertical(par0);
                case 9:
                    return this.isValidVerticalHorizontal(par0);
                case 10:
                    return this.isValidCtmCompact(par0);
                case 11:
                    return this.isValidOverlay(par0);
                case 12:
                    return this.isValidOverlayFixed(par0);
                case 13:
                    return this.isValidOverlayRandom(par0);
                case 14:
                    return this.isValidOverlayRepeat(par0);
                case 15:
                    return this.isValidOverlayCtm(par0);
                default:
                    Config.warn("Unknown method: " + par0);
                    return false;
            }
        } else {
            Config.warn("No tiles specified: " + par0);
            return false;
        }
    }

    private int detectConnect() {
        return this.matchBlocks != null ? 1 : (this.matchTiles != null ? 2 : 128);
    }

    private MatchBlock[] detectMatchBlocks() {
        int[] var1 = this.detectMatchBlockIds();
        if (var1 == null) {
            return null;
        }

        MatchBlock[] var2 = new MatchBlock[var1.length];

        for (int var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = new MatchBlock(var1[var3]);
        }

        return var2;
    }

    private int[] detectMatchBlockIds() {
        if (!this.name.startsWith("block")) {
            return null;
        }

        int var1 = "block".length();

        int var2;
        for (var2 = var1; var2 < this.name.length(); var2++) {
            char var3 = this.name.charAt(var2);
            if (var3 < '0' || var3 > '9') {
                break;
            }
        }

        if (var2 == var1) {
            return null;
        }

        String var5 = this.name.substring(var1, var2);
        int var4 = Config.parseInt(var5, -1);
        return var4 < 0 ? null : new int[]{var4};
    }

    private String[] detectMatchTiles() {
        TextureAtlasSprite var1 = getIcon(this.name);
        return var1 == null ? null : new String[]{this.name};
    }

    private static TextureAtlasSprite getIcon(String par0) {
        TextureMap var1 = Minecraft.getMinecraft().getTextureMapBlocks();
        TextureAtlasSprite var2 = var1.getSpriteSafe(par0);
        return var2 != null ? var2 : var1.getSpriteSafe("blocks/" + par0);
    }

    private boolean isValidCtm(String par0) {
        if (this.tiles == null) {
            this.tiles = this.parseTileNames("0-11 16-27 32-43 48-58");
        }

        if (this.tiles.length < 47) {
            Config.warn("Invalid tiles, must be at least 47: " + par0);
            return false;
        } else {
            return true;
        }
    }

    private boolean isValidCtmCompact(String par0) {
        if (this.tiles == null) {
            this.tiles = this.parseTileNames("0-4");
        }

        if (this.tiles.length < 5) {
            Config.warn("Invalid tiles, must be at least 5: " + par0);
            return false;
        } else {
            return true;
        }
    }

    private boolean isValidOverlay(String par0) {
        if (this.tiles == null) {
            this.tiles = this.parseTileNames("0-16");
        }

        if (this.tiles.length < 17) {
            Config.warn("Invalid tiles, must be at least 17: " + par0);
            return false;
        }

        if (this.layer != null && this.layer != EnumWorldBlockLayer.SOLID) {
            return true;
        }

        Config.warn("Invalid overlay layer: " + this.layer);
        return false;
    }

    private boolean isValidOverlayFixed(String par0) {
        if (!this.isValidFixed(par0)) {
            return false;
        }

        if (this.layer != null && this.layer != EnumWorldBlockLayer.SOLID) {
            return true;
        }

        Config.warn("Invalid overlay layer: " + this.layer);
        return false;
    }

    private boolean isValidOverlayRandom(String par0) {
        if (!this.isValidRandom(par0)) {
            return false;
        }

        if (this.layer != null && this.layer != EnumWorldBlockLayer.SOLID) {
            return true;
        }

        Config.warn("Invalid overlay layer: " + this.layer);
        return false;
    }

    private boolean isValidOverlayRepeat(String par0) {
        if (!this.isValidRepeat(par0)) {
            return false;
        }

        if (this.layer != null && this.layer != EnumWorldBlockLayer.SOLID) {
            return true;
        }

        Config.warn("Invalid overlay layer: " + this.layer);
        return false;
    }

    private boolean isValidOverlayCtm(String par0) {
        if (!this.isValidCtm(par0)) {
            return false;
        }

        if (this.layer != null && this.layer != EnumWorldBlockLayer.SOLID) {
            return true;
        }

        Config.warn("Invalid overlay layer: " + this.layer);
        return false;
    }

    private boolean isValidHorizontal(String par0) {
        if (this.tiles == null) {
            this.tiles = this.parseTileNames("12-15");
        }

        if (this.tiles.length != 4) {
            Config.warn("Invalid tiles, must be exactly 4: " + par0);
            return false;
        } else {
            return true;
        }
    }

    private boolean isValidVertical(String par0) {
        if (this.tiles == null) {
            Config.warn("No tiles defined for vertical: " + par0);
            return false;
        } else if (this.tiles.length != 4) {
            Config.warn("Invalid tiles, must be exactly 4: " + par0);
            return false;
        } else {
            return true;
        }
    }

    private boolean isValidHorizontalVertical(String par0) {
        if (this.tiles == null) {
            Config.warn("No tiles defined for horizontal+vertical: " + par0);
            return false;
        } else if (this.tiles.length != 7) {
            Config.warn("Invalid tiles, must be exactly 7: " + par0);
            return false;
        } else {
            return true;
        }
    }

    private boolean isValidVerticalHorizontal(String par0) {
        if (this.tiles == null) {
            Config.warn("No tiles defined for vertical+horizontal: " + par0);
            return false;
        } else if (this.tiles.length != 7) {
            Config.warn("Invalid tiles, must be exactly 7: " + par0);
            return false;
        } else {
            return true;
        }
    }

    private boolean isValidRandom(String par0) {
        if (this.tiles != null && this.tiles.length > 0) {
            if (this.weights != null) {
                if (this.weights.length > this.tiles.length) {
                    Config.warn("More weights defined than tiles, trimming weights: " + par0);
                    int[] var2 = new int[this.tiles.length];
                    System.arraycopy(this.weights, 0, var2, 0, var2.length);
                    this.weights = var2;
                }

                if (this.weights.length < this.tiles.length) {
                    Config.warn("Less weights defined than tiles, expanding weights: " + par0);
                    int[] var5 = new int[this.tiles.length];
                    System.arraycopy(this.weights, 0, var5, 0, this.weights.length);
                    int var3 = MathUtils.getAverage(this.weights);

                    for (int var4 = this.weights.length; var4 < var5.length; var4++) {
                        var5[var4] = var3;
                    }

                    this.weights = var5;
                }

                this.sumWeights = new int[this.weights.length];
                int var6 = 0;

                for (int var7 = 0; var7 < this.weights.length; var7++) {
                    var6 += this.weights[var7];
                    this.sumWeights[var7] = var6;
                }

                this.sumAllWeights = var6;
                if (this.sumAllWeights <= 0) {
                    Config.warn("Invalid sum of all weights: " + var6);
                    this.sumAllWeights = 1;
                }
            }

            if (this.randomLoops >= 0 && this.randomLoops <= 9) {
                return true;
            }

            Config.warn("Invalid randomLoops: " + this.randomLoops);
            return false;
        } else {
            Config.warn("Tiles not defined: " + par0);
            return false;
        }
    }

    private boolean isValidRepeat(String par0) {
        if (this.tiles == null) {
            Config.warn("Tiles not defined: " + par0);
            return false;
        } else if (this.width <= 0) {
            Config.warn("Invalid width: " + par0);
            return false;
        } else if (this.height <= 0) {
            Config.warn("Invalid height: " + par0);
            return false;
        } else if (this.tiles.length != this.width * this.height) {
            Config.warn("Number of tiles does not equal width x height: " + par0);
            return false;
        } else {
            return true;
        }
    }

    private boolean isValidFixed(String par0) {
        if (this.tiles == null) {
            Config.warn("Tiles not defined: " + par0);
            return false;
        } else if (this.tiles.length != 1) {
            Config.warn("Number of tiles should be 1 for method: fixed.");
            return false;
        } else {
            return true;
        }
    }

    private boolean isValidTop(String par0) {
        if (this.tiles == null) {
            this.tiles = this.parseTileNames("66");
        }

        if (this.tiles.length != 1) {
            Config.warn("Invalid tiles, must be exactly 1: " + par0);
            return false;
        } else {
            return true;
        }
    }

    public void updateIcons(TextureMap par0) {
        if (this.matchTiles != null) {
            this.matchTileIcons = registerIcons(this.matchTiles, par0, false, false);
        }

        if (this.connectTiles != null) {
            this.connectTileIcons = registerIcons(this.connectTiles, par0, false, false);
        }

        if (this.tiles != null) {
            this.tileIcons = registerIcons(this.tiles, par0, true, !isMethodOverlay(this.method));
        }
    }

    private static boolean isMethodOverlay(int par0) {
        switch (par0) {
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return true;
            default:
                return false;
        }
    }

    private static TextureAtlasSprite[] registerIcons(String[] par0, TextureMap par1, boolean par2, boolean par3) {
        if (par0 == null) {
            return null;
        }

        ArrayList var4 = new ArrayList();

        for (int var5 = 0; var5 < par0.length; var5++) {
            String var6 = par0[var5];
            ResourceLocation var7 = new ResourceLocation(var6);
            String var8 = var7.getResourceDomain();
            String var9 = var7.getResourcePath();
            if (!var9.contains("/")) {
                var9 = "textures/blocks/" + var9;
            }

            String var10 = var9 + ".png";
            if (par2 && var10.endsWith("<skip>.png")) {
                var4.add(null);
            } else if (par3 && var10.endsWith("<default>.png")) {
                var4.add(ConnectedTextures.SPRITE_DEFAULT);
            } else {
                ResourceLocation var11 = new ResourceLocation(var8, var10);
                boolean var12 = Config.hasResource(var11);
                if (!var12) {
                    Config.warn("File not found: " + var10);
                }

                String var13 = "textures/";
                String var14 = var9;
                if (var9.startsWith(var13)) {
                    var14 = var9.substring(var13.length());
                }

                ResourceLocation var15 = new ResourceLocation(var8, var14);
                TextureAtlasSprite var16 = par1.registerSprite(var15);
                var4.add(var16);
            }
        }

        return var4.toArray(new TextureAtlasSprite[var4.size()]);
    }

    public boolean matchesBlockId(int par0) {
        return Matches.blockId(par0, this.matchBlocks);
    }

    public boolean matchesBlock(int par0, int par1) {
        return !Matches.block(par0, par1, this.matchBlocks) ? false : Matches.metadata(par1, this.metadatas);
    }

    public boolean matchesIcon(TextureAtlasSprite par0) {
        return Matches.sprite(par0, this.matchTileIcons);
    }

    @Override
    public String toString() {
        return "CTM name: "
            + this.name
            + ", basePath: "
            + this.basePath
            + ", matchBlocks: "
            + Config.arrayToString(this.matchBlocks)
            + ", matchTiles: "
            + Config.arrayToString(this.matchTiles);
    }

    public boolean matchesBiome(BiomeGenBase par0) {
        return Matches.biome(par0, this.biomes);
    }

    public int getMetadataMax() {
        int var1 = -1;
        var1 = this.getMax(this.metadatas, var1);
        if (this.matchBlocks != null) {
            for (int var2 = 0; var2 < this.matchBlocks.length; var2++) {
                MatchBlock var3 = this.matchBlocks[var2];
                var1 = this.getMax(var3.getMetadatas(), var1);
            }
        }

        return var1;
    }

    private int getMax(int[] par0, int par1) {
        if (par0 == null) {
            return par1;
        }

        for (int var3 = 0; var3 < par0.length; var3++) {
            int var4 = par0[var3];
            if (var4 > par1) {
                par1 = var4;
            }
        }

        return par1;
    }
}
