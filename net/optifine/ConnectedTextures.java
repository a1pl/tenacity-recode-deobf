package net.optifine;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.BlockGlass;
import net.minecraft.block.BlockPane;
import net.minecraft.block.BlockQuartz;
import net.minecraft.block.BlockRotatedPillar;
import net.minecraft.block.BlockStainedGlass;
import net.minecraft.block.BlockStainedGlassPane;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.init.Blocks;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.biome.BiomeGenBase;
import net.optifine.config.Matches;
import net.optifine.model.BlockModelUtils;
import net.optifine.model.ListQuadsOverlay;
import net.optifine.render.RenderEnv;
import net.optifine.util.PropertiesOrdered;
import net.optifine.util.ResUtils;
import net.optifine.util.TileEntityUtils;

public class ConnectedTextures {
    private static Map[] spriteQuadMaps = null;
    private static Map[] spriteQuadFullMaps = null;
    private static Map[][] spriteQuadCompactMaps = (Map[][])null;
    private static ConnectedProperties[][] blockProperties = (ConnectedProperties[][])null;
    private static ConnectedProperties[][] tileProperties = (ConnectedProperties[][])null;
    private static boolean multipass = false;
    protected static final int UNKNOWN = -1;
    protected static final int Y_NEG_DOWN = 0;
    protected static final int Y_POS_UP = 1;
    protected static final int Z_NEG_NORTH = 2;
    protected static final int Z_POS_SOUTH = 3;
    protected static final int X_NEG_WEST = 4;
    protected static final int X_POS_EAST = 5;
    private static final int Y_AXIS = 0;
    private static final int Z_AXIS = 1;
    private static final int X_AXIS = 2;
    public static final IBlockState AIR_DEFAULT_STATE = Blocks.air.getDefaultState();
    private static TextureAtlasSprite emptySprite = null;
    private static final BlockDir[] SIDES_Y_NEG_DOWN = new BlockDir[]{
        BlockDir.WEST, BlockDir.EAST, BlockDir.NORTH, BlockDir.SOUTH
    };
    private static final BlockDir[] SIDES_Y_POS_UP = new BlockDir[]{
        BlockDir.WEST, BlockDir.EAST, BlockDir.SOUTH, BlockDir.NORTH
    };
    private static final BlockDir[] SIDES_Z_NEG_NORTH = new BlockDir[]{
        BlockDir.EAST, BlockDir.WEST, BlockDir.DOWN, BlockDir.UP
    };
    private static final BlockDir[] SIDES_Z_POS_SOUTH = new BlockDir[]{
        BlockDir.WEST, BlockDir.EAST, BlockDir.DOWN, BlockDir.UP
    };
    private static final BlockDir[] SIDES_X_NEG_WEST = new BlockDir[]{
        BlockDir.NORTH, BlockDir.SOUTH, BlockDir.DOWN, BlockDir.UP
    };
    private static final BlockDir[] SIDES_X_POS_EAST = new BlockDir[]{
        BlockDir.SOUTH, BlockDir.NORTH, BlockDir.DOWN, BlockDir.UP
    };
    private static final BlockDir[] SIDES_Z_NEG_NORTH_Z_AXIS = new BlockDir[]{
        BlockDir.WEST, BlockDir.EAST, BlockDir.UP, BlockDir.DOWN
    };
    private static final BlockDir[] SIDES_X_POS_EAST_X_AXIS = new BlockDir[]{
        BlockDir.NORTH, BlockDir.SOUTH, BlockDir.UP, BlockDir.DOWN
    };
    private static final BlockDir[] EDGES_Y_NEG_DOWN = new BlockDir[]{
        BlockDir.NORTH_EAST, BlockDir.NORTH_WEST, BlockDir.SOUTH_EAST, BlockDir.SOUTH_WEST
    };
    private static final BlockDir[] EDGES_Y_POS_UP = new BlockDir[]{
        BlockDir.SOUTH_EAST, BlockDir.SOUTH_WEST, BlockDir.NORTH_EAST, BlockDir.NORTH_WEST
    };
    private static final BlockDir[] EDGES_Z_NEG_NORTH = new BlockDir[]{
        BlockDir.DOWN_WEST, BlockDir.DOWN_EAST, BlockDir.UP_WEST, BlockDir.UP_EAST
    };
    private static final BlockDir[] EDGES_Z_POS_SOUTH = new BlockDir[]{
        BlockDir.DOWN_EAST, BlockDir.DOWN_WEST, BlockDir.UP_EAST, BlockDir.UP_WEST
    };
    private static final BlockDir[] EDGES_X_NEG_WEST = new BlockDir[]{
        BlockDir.DOWN_SOUTH, BlockDir.DOWN_NORTH, BlockDir.UP_SOUTH, BlockDir.UP_NORTH
    };
    private static final BlockDir[] EDGES_X_POS_EAST = new BlockDir[]{
        BlockDir.DOWN_NORTH, BlockDir.DOWN_SOUTH, BlockDir.UP_NORTH, BlockDir.UP_SOUTH
    };
    private static final BlockDir[] EDGES_Z_NEG_NORTH_Z_AXIS = new BlockDir[]{
        BlockDir.UP_EAST, BlockDir.UP_WEST, BlockDir.DOWN_EAST, BlockDir.DOWN_WEST
    };
    private static final BlockDir[] EDGES_X_POS_EAST_X_AXIS = new BlockDir[]{
        BlockDir.UP_SOUTH, BlockDir.UP_NORTH, BlockDir.DOWN_SOUTH, BlockDir.DOWN_NORTH
    };
    public static final TextureAtlasSprite SPRITE_DEFAULT = new TextureAtlasSprite("<default>");

    public static BakedQuad[] getConnectedTexture(
        IBlockAccess par0, IBlockState par1, BlockPos par2, BakedQuad par3, RenderEnv par4
    ) {
        TextureAtlasSprite var5 = par3.getSprite();
        if (var5 == null) {
            return par4.getArrayQuadsCtm(par3);
        } else {
            Block var6 = par1.getBlock();
            if (skipConnectedTexture(par0, par1, par2, par3, par4)) {
                par3 = getQuad(emptySprite, par3);
                return par4.getArrayQuadsCtm(par3);
            } else {
                EnumFacing var7 = par3.getFace();
                return getConnectedTextureMultiPass(par0, par1, par2, var7, par3, par4);
            }
        }
    }

    private static boolean skipConnectedTexture(
        IBlockAccess par0, IBlockState par1, BlockPos par2, BakedQuad par3, RenderEnv par4
    ) {
        Block var5 = par1.getBlock();
        if (var5 instanceof BlockPane) {
            TextureAtlasSprite var6 = par3.getSprite();
            if (var6.getIconName().startsWith("minecraft:blocks/glass_pane_top")) {
                IBlockState var14 = par0.getBlockState(par2.offset(par3.getFace()));
                return var14 == par1;
            }
        }

        if (var5 instanceof BlockPane) {
            EnumFacing var13 = par3.getFace();
            if (var13 != EnumFacing.UP && var13 != EnumFacing.DOWN) {
                return false;
            }

            if (!par3.isFaceQuad()) {
                return false;
            }

            BlockPos var7 = par2.offset(par3.getFace());
            IBlockState var8 = par0.getBlockState(var7);
            if (var8.getBlock() != var5) {
                return false;
            }

            if (var5 == Blocks.stained_glass_pane
                && var8.getValue(BlockStainedGlassPane.COLOR) != par1.getValue(BlockStainedGlassPane.COLOR)) {
                return false;
            }

            var8 = var8.getBlock().getActualState(var8, par0, var7);
            double var9 = par3.getMidX();
            if (var9 < 0.4) {
                if (var8.getValue(BlockPane.WEST)) {
                    return true;
                }
            } else if (var9 > 0.6) {
                if (var8.getValue(BlockPane.EAST)) {
                    return true;
                }
            } else {
                double var11 = par3.getMidZ();
                if (var11 < 0.4) {
                    if (var8.getValue(BlockPane.NORTH)) {
                        return true;
                    }
                } else {
                    if (var11 <= 0.6) {
                        return true;
                    }

                    if (var8.getValue(BlockPane.SOUTH)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    protected static BakedQuad[] getQuads(TextureAtlasSprite par0, BakedQuad par1, RenderEnv par2) {
        if (par0 == null) {
            return null;
        }

        if (par0 == SPRITE_DEFAULT) {
            return par2.getArrayQuadsCtm(par1);
        }

        BakedQuad var3 = getQuad(par0, par1);
        return par2.getArrayQuadsCtm(var3);
    }

    private static synchronized BakedQuad getQuad(TextureAtlasSprite par0, BakedQuad par1) {
        if (spriteQuadMaps == null) {
            return par1;
        }

        int var2 = par0.getIndexInMap();
        if (var2 >= 0 && var2 < spriteQuadMaps.length) {
            Map var3 = spriteQuadMaps[var2];
            if (var3 == null) {
                var3 = new IdentityHashMap(1);
                spriteQuadMaps[var2] = var3;
            }

            BakedQuad var4 = (BakedQuad)var3.get(par1);
            if (var4 == null) {
                var4 = makeSpriteQuad(par1, par0);
                var3.put(par1, var4);
            }

            return var4;
        } else {
            return par1;
        }
    }

    private static synchronized BakedQuad getQuadFull(TextureAtlasSprite par0, BakedQuad par1, int par2) {
        if (spriteQuadFullMaps == null) {
            return null;
        }

        if (par0 == null) {
            return null;
        }

        int var3 = par0.getIndexInMap();
        if (var3 >= 0 && var3 < spriteQuadFullMaps.length) {
            Map var4 = spriteQuadFullMaps[var3];
            if (var4 == null) {
                var4 = new EnumMap<>(EnumFacing.class);
                spriteQuadFullMaps[var3] = var4;
            }

            EnumFacing var5 = par1.getFace();
            BakedQuad var6 = (BakedQuad)var4.get(var5);
            if (var6 == null) {
                var6 = BlockModelUtils.makeBakedQuad(var5, par0, par2);
                var4.put(var5, var6);
            }

            return var6;
        } else {
            return null;
        }
    }

    private static BakedQuad makeSpriteQuad(BakedQuad par0, TextureAtlasSprite par1) {
        int[] var2 = (int[])par0.getVertexData().clone();
        TextureAtlasSprite var3 = par0.getSprite();

        for (int var4 = 0; var4 < 4; var4++) {
            fixVertex(var2, var4, var3, par1);
        }

        return new BakedQuad(var2, par0.getTintIndex(), par0.getFace(), par1);
    }

    private static void fixVertex(int[] par0, int par1, TextureAtlasSprite par2, TextureAtlasSprite par3) {
        int var4 = par0.length / 4;
        int var5 = var4 * par1;
        float var6 = Float.intBitsToFloat(par0[var5 + 4]);
        float var7 = Float.intBitsToFloat(par0[var5 + 4 + 1]);
        double var8 = par2.getSpriteU16(var6);
        double var10 = par2.getSpriteV16(var7);
        par0[var5 + 4] = Float.floatToRawIntBits(par3.getInterpolatedU(var8));
        par0[var5 + 4 + 1] = Float.floatToRawIntBits(par3.getInterpolatedV(var10));
    }

    private static BakedQuad[] getConnectedTextureMultiPass(
        IBlockAccess par0, IBlockState par1, BlockPos par2, EnumFacing par3, BakedQuad par4, RenderEnv par5
    ) {
        BakedQuad[] var6 = getConnectedTextureSingle(par0, par1, par2, par3, par4, true, 0, par5);
        if (!multipass) {
            return var6;
        }

        if (var6.length == 1 && var6[0] == par4) {
            return var6;
        }

        List var7 = par5.getListQuadsCtmMultipass(var6);

        for (int var8 = 0; var8 < var7.size(); var8++) {
            BakedQuad var9 = (BakedQuad)var7.get(var8);
            BakedQuad var10 = var9;

            for (int var11 = 0; var11 < 3; var11++) {
                BakedQuad[] var12 = getConnectedTextureSingle(par0, par1, par2, par3, var10, false, var11 + 1, par5);
                if (var12.length != 1 || var12[0] == var10) {
                    break;
                }

                var10 = var12[0];
            }

            var7.set(var8, var10);
        }

        for (int var13 = 0; var13 < var6.length; var13++) {
            var6[var13] = (BakedQuad)var7.get(var13);
        }

        return var6;
    }

    public static BakedQuad[] getConnectedTextureSingle(
        IBlockAccess par0,
        IBlockState par1,
        BlockPos par2,
        EnumFacing par3,
        BakedQuad par4,
        boolean par5,
        int par6,
        RenderEnv par7
    ) {
        Block var8 = par1.getBlock();
        if (!(par1 instanceof BlockStateBase)) {
            return par7.getArrayQuadsCtm(par4);
        }

        BlockStateBase var9 = (BlockStateBase)par1;
        TextureAtlasSprite var10 = par4.getSprite();
        if (tileProperties != null) {
            int var11 = var10.getIndexInMap();
            if (var11 >= 0 && var11 < tileProperties.length) {
                ConnectedProperties[] var12 = tileProperties[var11];
                if (var12 != null) {
                    int var13 = getSide(par3);

                    for (int var14 = 0; var14 < var12.length; var14++) {
                        ConnectedProperties var15 = var12[var14];
                        if (var15 != null && var15.matchesBlockId(var9.getBlockId())) {
                            BakedQuad[] var16 = getConnectedTexture(var15, par0, var9, par2, var13, par4, par6, par7);
                            if (var16 != null) {
                                return var16;
                            }
                        }
                    }
                }
            }
        }

        if (blockProperties != null && par5) {
            int var17 = par7.getBlockId();
            if (var17 >= 0 && var17 < blockProperties.length) {
                ConnectedProperties[] var18 = blockProperties[var17];
                if (var18 != null) {
                    int var19 = getSide(par3);

                    for (int var20 = 0; var20 < var18.length; var20++) {
                        ConnectedProperties var21 = var18[var20];
                        if (var21 != null && var21.matchesIcon(var10)) {
                            BakedQuad[] var22 = getConnectedTexture(var21, par0, var9, par2, var19, par4, par6, par7);
                            if (var22 != null) {
                                return var22;
                            }
                        }
                    }
                }
            }
        }

        return par7.getArrayQuadsCtm(par4);
    }

    public static int getSide(EnumFacing par0) {
        if (par0 == null) {
            return -1;
        }

        switch (par0) {
            case DOWN:
                return 0;
            case UP:
                return 1;
            case EAST:
                return 5;
            case WEST:
                return 4;
            case NORTH:
                return 2;
            case SOUTH:
                return 3;
            default:
                return -1;
        }
    }

    private static EnumFacing getFacing(int par0) {
        switch (par0) {
            case 0:
                return EnumFacing.DOWN;
            case 1:
                return EnumFacing.UP;
            case 2:
                return EnumFacing.NORTH;
            case 3:
                return EnumFacing.SOUTH;
            case 4:
                return EnumFacing.WEST;
            case 5:
                return EnumFacing.EAST;
            default:
                return EnumFacing.UP;
        }
    }

    private static BakedQuad[] getConnectedTexture(
        ConnectedProperties par0,
        IBlockAccess par1,
        BlockStateBase par2,
        BlockPos par3,
        int par4,
        BakedQuad par5,
        int par6,
        RenderEnv par7
    ) {
        int var8 = 0;
        int var9 = par2.getMetadata();
        int var10 = var9;
        Block var11 = par2.getBlock();
        if (var11 instanceof BlockRotatedPillar) {
            var8 = getWoodAxis(par4, var9);
            if (par0.getMetadataMax() <= 3) {
                var10 = var9 & 3;
            }
        }

        if (var11 instanceof BlockQuartz) {
            var8 = getQuartzAxis(par4, var9);
            if (par0.getMetadataMax() <= 2 && var10 > 2) {
                var10 = 2;
            }
        }

        if (!par0.matchesBlock(par2.getBlockId(), var10)) {
            return null;
        }

        if (par4 >= 0 && par0.faces != 63) {
            int var12 = par4;
            if (var8 != 0) {
                var12 = fixSideByAxis(par4, var8);
            }

            if ((1 << var12 & par0.faces) == 0) {
                return null;
            }
        }

        int var14 = par3.getY();
        if (par0.heights != null && !par0.heights.isInRange(var14)) {
            return null;
        }

        if (par0.biomes != null) {
            BiomeGenBase var13 = par1.getBiomeGenForCoords(par3);
            if (!par0.matchesBiome(var13)) {
                return null;
            }
        }

        if (par0.nbtName != null) {
            String var15 = TileEntityUtils.getTileEntityName(par1, par3);
            if (!par0.nbtName.matchesValue(var15)) {
                return null;
            }
        }

        TextureAtlasSprite var16 = par5.getSprite();
        switch (par0.method) {
            case 1:
                return getQuads(
                    getConnectedTextureCtm(par0, par1, par2, par3, var8, par4, var16, var9, par7), par5, par7
                );
            case 2:
                return getQuads(
                    getConnectedTextureHorizontal(par0, par1, par2, par3, var8, par4, var16, var9), par5, par7
                );
            case 3:
                return getQuads(getConnectedTextureTop(par0, par1, par2, par3, var8, par4, var16, var9), par5, par7);
            case 4:
                return getQuads(getConnectedTextureRandom(par0, par1, par2, par3, par4), par5, par7);
            case 5:
                return getQuads(getConnectedTextureRepeat(par0, par3, par4), par5, par7);
            case 6:
                return getQuads(
                    getConnectedTextureVertical(par0, par1, par2, par3, var8, par4, var16, var9), par5, par7
                );
            case 7:
                return getQuads(getConnectedTextureFixed(par0), par5, par7);
            case 8:
                return getQuads(
                    getConnectedTextureHorizontalVertical(par0, par1, par2, par3, var8, par4, var16, var9), par5, par7
                );
            case 9:
                return getQuads(
                    getConnectedTextureVerticalHorizontal(par0, par1, par2, par3, var8, par4, var16, var9), par5, par7
                );
            case 10:
                if (par6 == 0) {
                    return getConnectedTextureCtmCompact(par0, par1, par2, par3, var8, par4, par5, var9, par7);
                }
            default:
                return null;
            case 11:
                return getConnectedTextureOverlay(par0, par1, par2, par3, var8, par4, par5, var9, par7);
            case 12:
                return getConnectedTextureOverlayFixed(par0, par5, par7);
            case 13:
                return getConnectedTextureOverlayRandom(par0, par1, par2, par3, par4, par5, par7);
            case 14:
                return getConnectedTextureOverlayRepeat(par0, par3, par4, par5, par7);
            case 15:
                return getConnectedTextureOverlayCtm(par0, par1, par2, par3, var8, par4, par5, var9, par7);
        }
    }

    private static int fixSideByAxis(int par0, int par1) {
        switch (par1) {
            case 0:
                return par0;
            case 1:
                switch (par0) {
                    case 0:
                        return 2;
                    case 1:
                        return 3;
                    case 2:
                        return 1;
                    case 3:
                        return 0;
                    default:
                        return par0;
                }
            case 2:
                switch (par0) {
                    case 0:
                        return 4;
                    case 1:
                        return 5;
                    case 2:
                    case 3:
                    default:
                        return par0;
                    case 4:
                        return 1;
                    case 5:
                        return 0;
                }
            default:
                return par0;
        }
    }

    private static int getWoodAxis(int par0, int par1) {
        int var2 = (par1 & 12) >> 2;
        switch (var2) {
            case 1:
                return 2;
            case 2:
                return 1;
            default:
                return 0;
        }
    }

    private static int getQuartzAxis(int par0, int par1) {
        switch (par1) {
            case 3:
                return 2;
            case 4:
                return 1;
            default:
                return 0;
        }
    }

    private static TextureAtlasSprite getConnectedTextureRandom(
        ConnectedProperties par0, IBlockAccess par1, BlockStateBase par2, BlockPos par3, int par4
    ) {
        if (par0.tileIcons.length == 1) {
            return par0.tileIcons[0];
        }

        int var5 = par4 / par0.symmetry * par0.symmetry;
        if (par0.linked) {
            BlockPos var6 = par3.down();

            for (IBlockState var7 = par1.getBlockState(var6);
                var7.getBlock() == par2.getBlock();
                var7 = par1.getBlockState(var6)
            ) {
                par3 = var6;
                var6 = var6.down();
                if (var6.getY() < 0) {
                    break;
                }
            }
        }

        int var11 = Config.getRandom(par3, var5) & 2147483647;

        for (int var12 = 0; var12 < par0.randomLoops; var12++) {
            var11 = Config.intHash(var11);
        }

        int var13 = 0;
        if (par0.weights == null) {
            var13 = var11 % par0.tileIcons.length;
        } else {
            int var8 = var11 % par0.sumAllWeights;
            int[] var9 = par0.sumWeights;

            for (int var10 = 0; var10 < var9.length; var10++) {
                if (var8 < var9[var10]) {
                    var13 = var10;
                    break;
                }
            }
        }

        return par0.tileIcons[var13];
    }

    private static TextureAtlasSprite getConnectedTextureFixed(ConnectedProperties par0) {
        return par0.tileIcons[0];
    }

    private static TextureAtlasSprite getConnectedTextureRepeat(ConnectedProperties par0, BlockPos par1, int par2) {
        if (par0.tileIcons.length == 1) {
            return par0.tileIcons[0];
        }

        int var3 = par1.getX();
        int var4 = par1.getY();
        int var5 = par1.getZ();
        int var6 = 0;
        int var7 = 0;
        switch (par2) {
            case 0:
                var6 = var3;
                var7 = -var5 - 1;
                break;
            case 1:
                var6 = var3;
                var7 = var5;
                break;
            case 2:
                var6 = -var3 - 1;
                var7 = -var4;
                break;
            case 3:
                var6 = var3;
                var7 = -var4;
                break;
            case 4:
                var6 = var5;
                var7 = -var4;
                break;
            case 5:
                var6 = -var5 - 1;
                var7 = -var4;
        }

        var6 %= par0.width;
        var7 %= par0.height;
        if (var6 < 0) {
            var6 += par0.width;
        }

        if (var7 < 0) {
            var7 += par0.height;
        }

        int var8 = var7 * par0.width + var6;
        return par0.tileIcons[var8];
    }

    private static TextureAtlasSprite getConnectedTextureCtm(
        ConnectedProperties par0,
        IBlockAccess par1,
        IBlockState par2,
        BlockPos par3,
        int par4,
        int par5,
        TextureAtlasSprite par6,
        int par7,
        RenderEnv par8
    ) {
        int var9 = getConnectedTextureCtmIndex(par0, par1, par2, par3, par4, par5, par6, par7, par8);
        return par0.tileIcons[var9];
    }

    private static synchronized BakedQuad[] getConnectedTextureCtmCompact(
        ConnectedProperties par0,
        IBlockAccess par1,
        IBlockState par2,
        BlockPos par3,
        int par4,
        int par5,
        BakedQuad par6,
        int par7,
        RenderEnv par8
    ) {
        TextureAtlasSprite var9 = par6.getSprite();
        int var10 = getConnectedTextureCtmIndex(par0, par1, par2, par3, par4, par5, var9, par7, par8);
        return ConnectedTexturesCompact.getConnectedTextureCtmCompact(var10, par0, par5, par6, par8);
    }

    private static BakedQuad[] getConnectedTextureOverlay(
        ConnectedProperties par0,
        IBlockAccess par1,
        IBlockState par2,
        BlockPos par3,
        int par4,
        int par5,
        BakedQuad par6,
        int par7,
        RenderEnv par8
    ) {
        if (!par6.isFullQuad()) {
            return null;
        }

        TextureAtlasSprite var9 = par6.getSprite();
        BlockDir[] var10 = getSideDirections(par5, par4);
        boolean[] var11 = par8.getBorderFlags();

        for (int var12 = 0; var12 < 4; var12++) {
            var11[var12] = isNeighbourOverlay(par0, par1, par2, var10[var12].offset(par3), par5, var9, par7);
        }

        ListQuadsOverlay var22 = par8.getListQuadsOverlay(par0.layer);

        Object var13;
        try {
            if (!var11[0] || !var11[1] || !var11[2] || !var11[3]) {
                if (var11[0] && var11[1] && var11[2]) {
                    var22.addQuad(getQuadFull(par0.tileIcons[5], par6, par0.tintIndex), par0.tintBlockState);
                    var13 = null;
                    return (BakedQuad[])var13;
                }

                if (var11[0] && var11[2] && var11[3]) {
                    var22.addQuad(getQuadFull(par0.tileIcons[6], par6, par0.tintIndex), par0.tintBlockState);
                    var13 = null;
                    return (BakedQuad[])var13;
                }

                if (var11[1] && var11[2] && var11[3]) {
                    var22.addQuad(getQuadFull(par0.tileIcons[12], par6, par0.tintIndex), par0.tintBlockState);
                    var13 = null;
                    return (BakedQuad[])var13;
                }

                if (var11[0] && var11[1] && var11[3]) {
                    var22.addQuad(getQuadFull(par0.tileIcons[13], par6, par0.tintIndex), par0.tintBlockState);
                    var13 = null;
                    return (BakedQuad[])var13;
                }

                BlockDir[] var14 = getEdgeDirections(par5, par4);
                boolean[] var15 = par8.getBorderFlags2();

                for (int var16 = 0; var16 < 4; var16++) {
                    var15[var16] = isNeighbourOverlay(par0, par1, par2, var14[var16].offset(par3), par5, var9, par7);
                }

                if (var11[1] && var11[2]) {
                    var22.addQuad(getQuadFull(par0.tileIcons[3], par6, par0.tintIndex), par0.tintBlockState);
                    if (var15[3]) {
                        var22.addQuad(getQuadFull(par0.tileIcons[16], par6, par0.tintIndex), par0.tintBlockState);
                    }

                    Object var31 = null;
                    return (BakedQuad[])var31;
                }

                if (var11[0] && var11[2]) {
                    var22.addQuad(getQuadFull(par0.tileIcons[4], par6, par0.tintIndex), par0.tintBlockState);
                    if (var15[2]) {
                        var22.addQuad(getQuadFull(par0.tileIcons[14], par6, par0.tintIndex), par0.tintBlockState);
                    }

                    Object var30 = null;
                    return (BakedQuad[])var30;
                }

                if (var11[1] && var11[3]) {
                    var22.addQuad(getQuadFull(par0.tileIcons[10], par6, par0.tintIndex), par0.tintBlockState);
                    if (var15[1]) {
                        var22.addQuad(getQuadFull(par0.tileIcons[2], par6, par0.tintIndex), par0.tintBlockState);
                    }

                    Object var29 = null;
                    return (BakedQuad[])var29;
                }

                if (var11[0] && var11[3]) {
                    var22.addQuad(getQuadFull(par0.tileIcons[11], par6, par0.tintIndex), par0.tintBlockState);
                    if (var15[0]) {
                        var22.addQuad(getQuadFull(par0.tileIcons[0], par6, par0.tintIndex), par0.tintBlockState);
                    }

                    Object var28 = null;
                    return (BakedQuad[])var28;
                }

                boolean[] var27 = par8.getBorderFlags3();

                for (int var17 = 0; var17 < 4; var17++) {
                    var27[var17] = isNeighbourMatching(par0, par1, par2, var10[var17].offset(par3), par5, var9, par7);
                }

                if (var11[0]) {
                    var22.addQuad(getQuadFull(par0.tileIcons[9], par6, par0.tintIndex), par0.tintBlockState);
                }

                if (var11[1]) {
                    var22.addQuad(getQuadFull(par0.tileIcons[7], par6, par0.tintIndex), par0.tintBlockState);
                }

                if (var11[2]) {
                    var22.addQuad(getQuadFull(par0.tileIcons[1], par6, par0.tintIndex), par0.tintBlockState);
                }

                if (var11[3]) {
                    var22.addQuad(getQuadFull(par0.tileIcons[15], par6, par0.tintIndex), par0.tintBlockState);
                }

                if (var15[0] && (var27[1] || var27[2]) && !var11[1] && !var11[2]) {
                    var22.addQuad(getQuadFull(par0.tileIcons[0], par6, par0.tintIndex), par0.tintBlockState);
                }

                if (var15[1] && (var27[0] || var27[2]) && !var11[0] && !var11[2]) {
                    var22.addQuad(getQuadFull(par0.tileIcons[2], par6, par0.tintIndex), par0.tintBlockState);
                }

                if (var15[2] && (var27[1] || var27[3]) && !var11[1] && !var11[3]) {
                    var22.addQuad(getQuadFull(par0.tileIcons[14], par6, par0.tintIndex), par0.tintBlockState);
                }

                if (var15[3] && (var27[0] || var27[3]) && !var11[0] && !var11[3]) {
                    var22.addQuad(getQuadFull(par0.tileIcons[16], par6, par0.tintIndex), par0.tintBlockState);
                }

                Object var32 = null;
                return (BakedQuad[])var32;
            }

            var22.addQuad(getQuadFull(par0.tileIcons[8], par6, par0.tintIndex), par0.tintBlockState);
            var13 = null;
        } finally {
            if (var22.size() > 0) {
                par8.setOverlaysRendered(true);
            }
        }

        return (BakedQuad[])var13;
    }

    private static BakedQuad[] getConnectedTextureOverlayFixed(ConnectedProperties par0, BakedQuad par1, RenderEnv par2) {
        if (!par1.isFullQuad()) {
            return null;
        }

        ListQuadsOverlay var3 = par2.getListQuadsOverlay(par0.layer);

        Object var4;
        try {
            TextureAtlasSprite var5 = getConnectedTextureFixed(par0);
            if (var5 != null) {
                var3.addQuad(getQuadFull(var5, par1, par0.tintIndex), par0.tintBlockState);
            }

            var4 = null;
        } finally {
            if (var3.size() > 0) {
                par2.setOverlaysRendered(true);
            }
        }

        return (BakedQuad[])var4;
    }

    private static BakedQuad[] getConnectedTextureOverlayRandom(
        ConnectedProperties par0,
        IBlockAccess par1,
        BlockStateBase par2,
        BlockPos par3,
        int par4,
        BakedQuad par5,
        RenderEnv par6
    ) {
        if (!par5.isFullQuad()) {
            return null;
        }

        ListQuadsOverlay var7 = par6.getListQuadsOverlay(par0.layer);

        Object var8;
        try {
            TextureAtlasSprite var9 = getConnectedTextureRandom(par0, par1, par2, par3, par4);
            if (var9 != null) {
                var7.addQuad(getQuadFull(var9, par5, par0.tintIndex), par0.tintBlockState);
            }

            var8 = null;
        } finally {
            if (var7.size() > 0) {
                par6.setOverlaysRendered(true);
            }
        }

        return (BakedQuad[])var8;
    }

    private static BakedQuad[] getConnectedTextureOverlayRepeat(
        ConnectedProperties par0, BlockPos par1, int par2, BakedQuad par3, RenderEnv par4
    ) {
        if (!par3.isFullQuad()) {
            return null;
        }

        ListQuadsOverlay var5 = par4.getListQuadsOverlay(par0.layer);

        Object var6;
        try {
            TextureAtlasSprite var7 = getConnectedTextureRepeat(par0, par1, par2);
            if (var7 != null) {
                var5.addQuad(getQuadFull(var7, par3, par0.tintIndex), par0.tintBlockState);
            }

            var6 = null;
        } finally {
            if (var5.size() > 0) {
                par4.setOverlaysRendered(true);
            }
        }

        return (BakedQuad[])var6;
    }

    private static BakedQuad[] getConnectedTextureOverlayCtm(
        ConnectedProperties par0,
        IBlockAccess par1,
        IBlockState par2,
        BlockPos par3,
        int par4,
        int par5,
        BakedQuad par6,
        int par7,
        RenderEnv par8
    ) {
        if (!par6.isFullQuad()) {
            return null;
        }

        ListQuadsOverlay var9 = par8.getListQuadsOverlay(par0.layer);

        Object var10;
        try {
            TextureAtlasSprite var11 = getConnectedTextureCtm(
                par0, par1, par2, par3, par4, par5, par6.getSprite(), par7, par8
            );
            if (var11 != null) {
                var9.addQuad(getQuadFull(var11, par6, par0.tintIndex), par0.tintBlockState);
            }

            var10 = null;
        } finally {
            if (var9.size() > 0) {
                par8.setOverlaysRendered(true);
            }
        }

        return (BakedQuad[])var10;
    }

    private static BlockDir[] getSideDirections(int par0, int par1) {
        switch (par0) {
            case 0:
                return SIDES_Y_NEG_DOWN;
            case 1:
                return SIDES_Y_POS_UP;
            case 2:
                if (par1 == 1) {
                    return SIDES_Z_NEG_NORTH_Z_AXIS;
                }

                return SIDES_Z_NEG_NORTH;
            case 3:
                return SIDES_Z_POS_SOUTH;
            case 4:
                return SIDES_X_NEG_WEST;
            case 5:
                if (par1 == 2) {
                    return SIDES_X_POS_EAST_X_AXIS;
                }

                return SIDES_X_POS_EAST;
            default:
                throw new IllegalArgumentException("Unknown side: " + par0);
        }
    }

    private static BlockDir[] getEdgeDirections(int par0, int par1) {
        switch (par0) {
            case 0:
                return EDGES_Y_NEG_DOWN;
            case 1:
                return EDGES_Y_POS_UP;
            case 2:
                if (par1 == 1) {
                    return EDGES_Z_NEG_NORTH_Z_AXIS;
                }

                return EDGES_Z_NEG_NORTH;
            case 3:
                return EDGES_Z_POS_SOUTH;
            case 4:
                return EDGES_X_NEG_WEST;
            case 5:
                if (par1 == 2) {
                    return EDGES_X_POS_EAST_X_AXIS;
                }

                return EDGES_X_POS_EAST;
            default:
                throw new IllegalArgumentException("Unknown side: " + par0);
        }
    }

    protected static Map[][] getSpriteQuadCompactMaps() {
        return spriteQuadCompactMaps;
    }

    private static int getConnectedTextureCtmIndex(
        ConnectedProperties par0,
        IBlockAccess par1,
        IBlockState par2,
        BlockPos par3,
        int par4,
        int par5,
        TextureAtlasSprite par6,
        int par7,
        RenderEnv par8
    ) {
        boolean[] var9 = par8.getBorderFlags();
        switch (par5) {
            case 0:
                var9[0] = isNeighbour(par0, par1, par2, par3.west(), par5, par6, par7);
                var9[1] = isNeighbour(par0, par1, par2, par3.east(), par5, par6, par7);
                var9[2] = isNeighbour(par0, par1, par2, par3.north(), par5, par6, par7);
                var9[3] = isNeighbour(par0, par1, par2, par3.south(), par5, par6, par7);
                if (par0.innerSeams) {
                    BlockPos var16 = par3.down();
                    var9[0] = var9[0] && !isNeighbour(par0, par1, par2, var16.west(), par5, par6, par7);
                    var9[1] = var9[1] && !isNeighbour(par0, par1, par2, var16.east(), par5, par6, par7);
                    var9[2] = var9[2] && !isNeighbour(par0, par1, par2, var16.north(), par5, par6, par7);
                    var9[3] = var9[3] && !isNeighbour(par0, par1, par2, var16.south(), par5, par6, par7);
                }
                break;
            case 1:
                var9[0] = isNeighbour(par0, par1, par2, par3.west(), par5, par6, par7);
                var9[1] = isNeighbour(par0, par1, par2, par3.east(), par5, par6, par7);
                var9[2] = isNeighbour(par0, par1, par2, par3.south(), par5, par6, par7);
                var9[3] = isNeighbour(par0, par1, par2, par3.north(), par5, par6, par7);
                if (par0.innerSeams) {
                    BlockPos var15 = par3.up();
                    var9[0] = var9[0] && !isNeighbour(par0, par1, par2, var15.west(), par5, par6, par7);
                    var9[1] = var9[1] && !isNeighbour(par0, par1, par2, var15.east(), par5, par6, par7);
                    var9[2] = var9[2] && !isNeighbour(par0, par1, par2, var15.south(), par5, par6, par7);
                    var9[3] = var9[3] && !isNeighbour(par0, par1, par2, var15.north(), par5, par6, par7);
                }
                break;
            case 2:
                var9[0] = isNeighbour(par0, par1, par2, par3.east(), par5, par6, par7);
                var9[1] = isNeighbour(par0, par1, par2, par3.west(), par5, par6, par7);
                var9[2] = isNeighbour(par0, par1, par2, par3.down(), par5, par6, par7);
                var9[3] = isNeighbour(par0, par1, par2, par3.up(), par5, par6, par7);
                if (par0.innerSeams) {
                    BlockPos var14 = par3.north();
                    var9[0] = var9[0] && !isNeighbour(par0, par1, par2, var14.east(), par5, par6, par7);
                    var9[1] = var9[1] && !isNeighbour(par0, par1, par2, var14.west(), par5, par6, par7);
                    var9[2] = var9[2] && !isNeighbour(par0, par1, par2, var14.down(), par5, par6, par7);
                    var9[3] = var9[3] && !isNeighbour(par0, par1, par2, var14.up(), par5, par6, par7);
                }

                if (par4 == 1) {
                    switchValues(0, 1, var9);
                    switchValues(2, 3, var9);
                }
                break;
            case 3:
                var9[0] = isNeighbour(par0, par1, par2, par3.west(), par5, par6, par7);
                var9[1] = isNeighbour(par0, par1, par2, par3.east(), par5, par6, par7);
                var9[2] = isNeighbour(par0, par1, par2, par3.down(), par5, par6, par7);
                var9[3] = isNeighbour(par0, par1, par2, par3.up(), par5, par6, par7);
                if (par0.innerSeams) {
                    BlockPos var13 = par3.south();
                    var9[0] = var9[0] && !isNeighbour(par0, par1, par2, var13.west(), par5, par6, par7);
                    var9[1] = var9[1] && !isNeighbour(par0, par1, par2, var13.east(), par5, par6, par7);
                    var9[2] = var9[2] && !isNeighbour(par0, par1, par2, var13.down(), par5, par6, par7);
                    var9[3] = var9[3] && !isNeighbour(par0, par1, par2, var13.up(), par5, par6, par7);
                }
                break;
            case 4:
                var9[0] = isNeighbour(par0, par1, par2, par3.north(), par5, par6, par7);
                var9[1] = isNeighbour(par0, par1, par2, par3.south(), par5, par6, par7);
                var9[2] = isNeighbour(par0, par1, par2, par3.down(), par5, par6, par7);
                var9[3] = isNeighbour(par0, par1, par2, par3.up(), par5, par6, par7);
                if (par0.innerSeams) {
                    BlockPos var12 = par3.west();
                    var9[0] = var9[0] && !isNeighbour(par0, par1, par2, var12.north(), par5, par6, par7);
                    var9[1] = var9[1] && !isNeighbour(par0, par1, par2, var12.south(), par5, par6, par7);
                    var9[2] = var9[2] && !isNeighbour(par0, par1, par2, var12.down(), par5, par6, par7);
                    var9[3] = var9[3] && !isNeighbour(par0, par1, par2, var12.up(), par5, par6, par7);
                }
                break;
            case 5:
                var9[0] = isNeighbour(par0, par1, par2, par3.south(), par5, par6, par7);
                var9[1] = isNeighbour(par0, par1, par2, par3.north(), par5, par6, par7);
                var9[2] = isNeighbour(par0, par1, par2, par3.down(), par5, par6, par7);
                var9[3] = isNeighbour(par0, par1, par2, par3.up(), par5, par6, par7);
                if (par0.innerSeams) {
                    BlockPos var10 = par3.east();
                    var9[0] = var9[0] && !isNeighbour(par0, par1, par2, var10.south(), par5, par6, par7);
                    var9[1] = var9[1] && !isNeighbour(par0, par1, par2, var10.north(), par5, par6, par7);
                    var9[2] = var9[2] && !isNeighbour(par0, par1, par2, var10.down(), par5, par6, par7);
                    var9[3] = var9[3] && !isNeighbour(par0, par1, par2, var10.up(), par5, par6, par7);
                }

                if (par4 == 2) {
                    switchValues(0, 1, var9);
                    switchValues(2, 3, var9);
                }
        }

        byte var17 = 0;
        if (var9[0] & !var9[1] & !var9[2] & !var9[3]) {
            var17 = 3;
        } else if (!var9[0] & var9[1] & !var9[2] & !var9[3]) {
            var17 = 1;
        } else if (!var9[0] & !var9[1] & var9[2] & !var9[3]) {
            var17 = 12;
        } else if (!var9[0] & !var9[1] & !var9[2] & var9[3]) {
            var17 = 36;
        } else if (var9[0] & var9[1] & !var9[2] & !var9[3]) {
            var17 = 2;
        } else if (!var9[0] & !var9[1] & var9[2] & var9[3]) {
            var17 = 24;
        } else if (var9[0] & !var9[1] & var9[2] & !var9[3]) {
            var17 = 15;
        } else if (var9[0] & !var9[1] & !var9[2] & var9[3]) {
            var17 = 39;
        } else if (!var9[0] & var9[1] & var9[2] & !var9[3]) {
            var17 = 13;
        } else if (!var9[0] & var9[1] & !var9[2] & var9[3]) {
            var17 = 37;
        } else if (!var9[0] & var9[1] & var9[2] & var9[3]) {
            var17 = 25;
        } else if (var9[0] & !var9[1] & var9[2] & var9[3]) {
            var17 = 27;
        } else if (var9[0] & var9[1] & !var9[2] & var9[3]) {
            var17 = 38;
        } else if (var9[0] & var9[1] & var9[2] & !var9[3]) {
            var17 = 14;
        } else if (var9[0] & var9[1] & var9[2] & var9[3]) {
            var17 = 26;
        }

        if (var17 == 0) {
            return var17;
        }

        if (!Config.isConnectedTexturesFancy()) {
            return var17;
        }

        switch (par5) {
            case 0:
                var9[0] = !isNeighbour(par0, par1, par2, par3.east().north(), par5, par6, par7);
                var9[1] = !isNeighbour(par0, par1, par2, par3.west().north(), par5, par6, par7);
                var9[2] = !isNeighbour(par0, par1, par2, par3.east().south(), par5, par6, par7);
                var9[3] = !isNeighbour(par0, par1, par2, par3.west().south(), par5, par6, par7);
                if (par0.innerSeams) {
                    BlockPos var22 = par3.down();
                    var9[0] = var9[0] || isNeighbour(par0, par1, par2, var22.east().north(), par5, par6, par7);
                    var9[1] = var9[1] || isNeighbour(par0, par1, par2, var22.west().north(), par5, par6, par7);
                    var9[2] = var9[2] || isNeighbour(par0, par1, par2, var22.east().south(), par5, par6, par7);
                    var9[3] = var9[3] || isNeighbour(par0, par1, par2, var22.west().south(), par5, par6, par7);
                }
                break;
            case 1:
                var9[0] = !isNeighbour(par0, par1, par2, par3.east().south(), par5, par6, par7);
                var9[1] = !isNeighbour(par0, par1, par2, par3.west().south(), par5, par6, par7);
                var9[2] = !isNeighbour(par0, par1, par2, par3.east().north(), par5, par6, par7);
                var9[3] = !isNeighbour(par0, par1, par2, par3.west().north(), par5, par6, par7);
                if (par0.innerSeams) {
                    BlockPos var21 = par3.up();
                    var9[0] = var9[0] || isNeighbour(par0, par1, par2, var21.east().south(), par5, par6, par7);
                    var9[1] = var9[1] || isNeighbour(par0, par1, par2, var21.west().south(), par5, par6, par7);
                    var9[2] = var9[2] || isNeighbour(par0, par1, par2, var21.east().north(), par5, par6, par7);
                    var9[3] = var9[3] || isNeighbour(par0, par1, par2, var21.west().north(), par5, par6, par7);
                }
                break;
            case 2:
                var9[0] = !isNeighbour(par0, par1, par2, par3.west().down(), par5, par6, par7);
                var9[1] = !isNeighbour(par0, par1, par2, par3.east().down(), par5, par6, par7);
                var9[2] = !isNeighbour(par0, par1, par2, par3.west().up(), par5, par6, par7);
                var9[3] = !isNeighbour(par0, par1, par2, par3.east().up(), par5, par6, par7);
                if (par0.innerSeams) {
                    BlockPos var20 = par3.north();
                    var9[0] = var9[0] || isNeighbour(par0, par1, par2, var20.west().down(), par5, par6, par7);
                    var9[1] = var9[1] || isNeighbour(par0, par1, par2, var20.east().down(), par5, par6, par7);
                    var9[2] = var9[2] || isNeighbour(par0, par1, par2, var20.west().up(), par5, par6, par7);
                    var9[3] = var9[3] || isNeighbour(par0, par1, par2, var20.east().up(), par5, par6, par7);
                }

                if (par4 == 1) {
                    switchValues(0, 3, var9);
                    switchValues(1, 2, var9);
                }
                break;
            case 3:
                var9[0] = !isNeighbour(par0, par1, par2, par3.east().down(), par5, par6, par7);
                var9[1] = !isNeighbour(par0, par1, par2, par3.west().down(), par5, par6, par7);
                var9[2] = !isNeighbour(par0, par1, par2, par3.east().up(), par5, par6, par7);
                var9[3] = !isNeighbour(par0, par1, par2, par3.west().up(), par5, par6, par7);
                if (par0.innerSeams) {
                    BlockPos var19 = par3.south();
                    var9[0] = var9[0] || isNeighbour(par0, par1, par2, var19.east().down(), par5, par6, par7);
                    var9[1] = var9[1] || isNeighbour(par0, par1, par2, var19.west().down(), par5, par6, par7);
                    var9[2] = var9[2] || isNeighbour(par0, par1, par2, var19.east().up(), par5, par6, par7);
                    var9[3] = var9[3] || isNeighbour(par0, par1, par2, var19.west().up(), par5, par6, par7);
                }
                break;
            case 4:
                var9[0] = !isNeighbour(par0, par1, par2, par3.down().south(), par5, par6, par7);
                var9[1] = !isNeighbour(par0, par1, par2, par3.down().north(), par5, par6, par7);
                var9[2] = !isNeighbour(par0, par1, par2, par3.up().south(), par5, par6, par7);
                var9[3] = !isNeighbour(par0, par1, par2, par3.up().north(), par5, par6, par7);
                if (par0.innerSeams) {
                    BlockPos var18 = par3.west();
                    var9[0] = var9[0] || isNeighbour(par0, par1, par2, var18.down().south(), par5, par6, par7);
                    var9[1] = var9[1] || isNeighbour(par0, par1, par2, var18.down().north(), par5, par6, par7);
                    var9[2] = var9[2] || isNeighbour(par0, par1, par2, var18.up().south(), par5, par6, par7);
                    var9[3] = var9[3] || isNeighbour(par0, par1, par2, var18.up().north(), par5, par6, par7);
                }
                break;
            case 5:
                var9[0] = !isNeighbour(par0, par1, par2, par3.down().north(), par5, par6, par7);
                var9[1] = !isNeighbour(par0, par1, par2, par3.down().south(), par5, par6, par7);
                var9[2] = !isNeighbour(par0, par1, par2, par3.up().north(), par5, par6, par7);
                var9[3] = !isNeighbour(par0, par1, par2, par3.up().south(), par5, par6, par7);
                if (par0.innerSeams) {
                    BlockPos var11 = par3.east();
                    var9[0] = var9[0] || isNeighbour(par0, par1, par2, var11.down().north(), par5, par6, par7);
                    var9[1] = var9[1] || isNeighbour(par0, par1, par2, var11.down().south(), par5, par6, par7);
                    var9[2] = var9[2] || isNeighbour(par0, par1, par2, var11.up().north(), par5, par6, par7);
                    var9[3] = var9[3] || isNeighbour(par0, par1, par2, var11.up().south(), par5, par6, par7);
                }

                if (par4 == 2) {
                    switchValues(0, 3, var9);
                    switchValues(1, 2, var9);
                }
        }

        if (var17 == 13 && var9[0]) {
            var17 = 4;
        } else if (var17 == 15 && var9[1]) {
            var17 = 5;
        } else if (var17 == 37 && var9[2]) {
            var17 = 16;
        } else if (var17 == 39 && var9[3]) {
            var17 = 17;
        } else if (var17 == 14 && var9[0] && var9[1]) {
            var17 = 7;
        } else if (var17 == 25 && var9[0] && var9[2]) {
            var17 = 6;
        } else if (var17 == 27 && var9[3] && var9[1]) {
            var17 = 19;
        } else if (var17 == 38 && var9[3] && var9[2]) {
            var17 = 18;
        } else if (var17 == 14 && !var9[0] && var9[1]) {
            var17 = 31;
        } else if (var17 == 25 && var9[0] && !var9[2]) {
            var17 = 30;
        } else if (var17 == 27 && !var9[3] && var9[1]) {
            var17 = 41;
        } else if (var17 == 38 && var9[3] && !var9[2]) {
            var17 = 40;
        } else if (var17 == 14 && var9[0] && !var9[1]) {
            var17 = 29;
        } else if (var17 == 25 && !var9[0] && var9[2]) {
            var17 = 28;
        } else if (var17 == 27 && var9[3] && !var9[1]) {
            var17 = 43;
        } else if (var17 == 38 && !var9[3] && var9[2]) {
            var17 = 42;
        } else if (var17 == 26 && var9[0] && var9[1] && var9[2] && var9[3]) {
            var17 = 46;
        } else if (var17 == 26 && !var9[0] && var9[1] && var9[2] && var9[3]) {
            var17 = 9;
        } else if (var17 == 26 && var9[0] && !var9[1] && var9[2] && var9[3]) {
            var17 = 21;
        } else if (var17 == 26 && var9[0] && var9[1] && !var9[2] && var9[3]) {
            var17 = 8;
        } else if (var17 == 26 && var9[0] && var9[1] && var9[2] && !var9[3]) {
            var17 = 20;
        } else if (var17 == 26 && var9[0] && var9[1] && !var9[2] && !var9[3]) {
            var17 = 11;
        } else if (var17 == 26 && !var9[0] && !var9[1] && var9[2] && var9[3]) {
            var17 = 22;
        } else if (var17 == 26 && !var9[0] && var9[1] && !var9[2] && var9[3]) {
            var17 = 23;
        } else if (var17 == 26 && var9[0] && !var9[1] && var9[2] && !var9[3]) {
            var17 = 10;
        } else if (var17 == 26 && var9[0] && !var9[1] && !var9[2] && var9[3]) {
            var17 = 34;
        } else if (var17 == 26 && !var9[0] && var9[1] && var9[2] && !var9[3]) {
            var17 = 35;
        } else if (var17 == 26 && var9[0] && !var9[1] && !var9[2] && !var9[3]) {
            var17 = 32;
        } else if (var17 == 26 && !var9[0] && var9[1] && !var9[2] && !var9[3]) {
            var17 = 33;
        } else if (var17 == 26 && !var9[0] && !var9[1] && var9[2] && !var9[3]) {
            var17 = 44;
        } else if (var17 == 26 && !var9[0] && !var9[1] && !var9[2] && var9[3]) {
            var17 = 45;
        }

        return var17;
    }

    private static void switchValues(int par0, int par1, boolean[] par2) {
        boolean var3 = par2[par0];
        par2[par0] = par2[par1];
        par2[par1] = var3;
    }

    private static boolean isNeighbourOverlay(
        ConnectedProperties par0,
        IBlockAccess par1,
        IBlockState par2,
        BlockPos par3,
        int par4,
        TextureAtlasSprite par5,
        int par6
    ) {
        IBlockState var7 = par1.getBlockState(par3);
        if (!isFullCubeModel(var7)) {
            return false;
        }

        if (par0.connectBlocks != null) {
            BlockStateBase var8 = (BlockStateBase)var7;
            if (!Matches.block(var8.getBlockId(), var8.getMetadata(), par0.connectBlocks)) {
                return false;
            }
        }

        if (par0.connectTileIcons != null) {
            TextureAtlasSprite var9 = getNeighbourIcon(par1, par2, par3, var7, par4);
            if (!Config.isSameOne(var9, par0.connectTileIcons)) {
                return false;
            }
        }

        IBlockState var10 = par1.getBlockState(par3.offset(getFacing(par4)));
        return var10.getBlock().isOpaqueCube()
            ? false
            : (
                par4 == 1 && var10.getBlock() == Blocks.snow_layer
                    ? false
                    : !isNeighbour(par0, par1, par2, par3, var7, par4, par5, par6)
            );
    }

    private static boolean isFullCubeModel(IBlockState par0) {
        if (par0.getBlock().isFullCube()) {
            return true;
        }

        Block var1 = par0.getBlock();
        return var1 instanceof BlockGlass ? true : var1 instanceof BlockStainedGlass;
    }

    private static boolean isNeighbourMatching(
        ConnectedProperties par0,
        IBlockAccess par1,
        IBlockState par2,
        BlockPos par3,
        int par4,
        TextureAtlasSprite par5,
        int par6
    ) {
        IBlockState var7 = par1.getBlockState(par3);
        if (var7 == AIR_DEFAULT_STATE) {
            return false;
        }

        if (par0.matchBlocks != null && var7 instanceof BlockStateBase) {
            BlockStateBase var8 = (BlockStateBase)var7;
            if (!par0.matchesBlock(var8.getBlockId(), var8.getMetadata())) {
                return false;
            }
        }

        if (par0.matchTileIcons != null) {
            TextureAtlasSprite var9 = getNeighbourIcon(par1, par2, par3, var7, par4);
            if (var9 != par5) {
                return false;
            }
        }

        IBlockState var10 = par1.getBlockState(par3.offset(getFacing(par4)));
        return var10.getBlock().isOpaqueCube() ? false : par4 != 1 || var10.getBlock() != Blocks.snow_layer;
    }

    private static boolean isNeighbour(
        ConnectedProperties par0,
        IBlockAccess par1,
        IBlockState par2,
        BlockPos par3,
        int par4,
        TextureAtlasSprite par5,
        int par6
    ) {
        IBlockState var7 = par1.getBlockState(par3);
        return isNeighbour(par0, par1, par2, par3, var7, par4, par5, par6);
    }

    private static boolean isNeighbour(
        ConnectedProperties par0,
        IBlockAccess par1,
        IBlockState par2,
        BlockPos par3,
        IBlockState par4,
        int par5,
        TextureAtlasSprite par6,
        int par7
    ) {
        if (par2 == par4) {
            return true;
        }

        if (par0.connect == 2) {
            if (par4 == null) {
                return false;
            }

            if (par4 == AIR_DEFAULT_STATE) {
                return false;
            }

            TextureAtlasSprite var11 = getNeighbourIcon(par1, par2, par3, par4, par5);
            return var11 == par6;
        } else {
            if (par0.connect == 3) {
                return par4 == null
                    ? false
                    : (
                        par4 == AIR_DEFAULT_STATE
                            ? false
                            : par4.getBlock().getMaterial() == par2.getBlock().getMaterial()
                    );
            }

            if (!(par4 instanceof BlockStateBase)) {
                return false;
            }

            BlockStateBase var8 = (BlockStateBase)par4;
            Block var9 = var8.getBlock();
            int var10 = var8.getMetadata();
            return var9 == par2.getBlock() && var10 == par7;
        }
    }

    private static TextureAtlasSprite getNeighbourIcon(
        IBlockAccess par0, IBlockState par1, BlockPos par2, IBlockState par3, int par4
    ) {
        par3 = par3.getBlock().getActualState(par3, par0, par2);
        IBakedModel var5 = Minecraft.getMinecraft()
            .getBlockRendererDispatcher()
            .getBlockModelShapes()
            .getModelForState(par3);
        if (var5 == null) {
            return null;
        }

        EnumFacing var6 = getFacing(par4);
        List var7 = var5.getFaceQuads(var6);
        if (var7 == null) {
            return null;
        }

        if (Config.isBetterGrass()) {
            var7 = BetterGrass.getFaceQuads(par0, par3, par2, var6, var7);
        }

        if (var7.size() > 0) {
            BakedQuad var12 = (BakedQuad)var7.get(0);
            return var12.getSprite();
        }

        List var8 = var5.getGeneralQuads();
        if (var8 == null) {
            return null;
        }

        for (int var9 = 0; var9 < var8.size(); var9++) {
            BakedQuad var10 = (BakedQuad)var8.get(var9);
            if (var10.getFace() == var6) {
                return var10.getSprite();
            }
        }

        return null;
    }

    private static TextureAtlasSprite getConnectedTextureHorizontal(
        ConnectedProperties par0,
        IBlockAccess par1,
        IBlockState par2,
        BlockPos par3,
        int par4,
        int par5,
        TextureAtlasSprite par6,
        int par7
    ) {
        boolean var8;
        boolean var9;
        var8 = false;
        var9 = false;
        label46:
        switch (par4) {
            case 0:
                switch (par5) {
                    case 0:
                        var8 = isNeighbour(par0, par1, par2, par3.west(), par5, par6, par7);
                        var9 = isNeighbour(par0, par1, par2, par3.east(), par5, par6, par7);
                        break label46;
                    case 1:
                        var8 = isNeighbour(par0, par1, par2, par3.west(), par5, par6, par7);
                        var9 = isNeighbour(par0, par1, par2, par3.east(), par5, par6, par7);
                        break label46;
                    case 2:
                        var8 = isNeighbour(par0, par1, par2, par3.east(), par5, par6, par7);
                        var9 = isNeighbour(par0, par1, par2, par3.west(), par5, par6, par7);
                        break label46;
                    case 3:
                        var8 = isNeighbour(par0, par1, par2, par3.west(), par5, par6, par7);
                        var9 = isNeighbour(par0, par1, par2, par3.east(), par5, par6, par7);
                        break label46;
                    case 4:
                        var8 = isNeighbour(par0, par1, par2, par3.north(), par5, par6, par7);
                        var9 = isNeighbour(par0, par1, par2, par3.south(), par5, par6, par7);
                        break label46;
                    case 5:
                        var8 = isNeighbour(par0, par1, par2, par3.south(), par5, par6, par7);
                        var9 = isNeighbour(par0, par1, par2, par3.north(), par5, par6, par7);
                    default:
                        break label46;
                }
            case 1:
                switch (par5) {
                    case 0:
                        var8 = isNeighbour(par0, par1, par2, par3.east(), par5, par6, par7);
                        var9 = isNeighbour(par0, par1, par2, par3.west(), par5, par6, par7);
                        break label46;
                    case 1:
                        var8 = isNeighbour(par0, par1, par2, par3.west(), par5, par6, par7);
                        var9 = isNeighbour(par0, par1, par2, par3.east(), par5, par6, par7);
                        break label46;
                    case 2:
                        var8 = isNeighbour(par0, par1, par2, par3.west(), par5, par6, par7);
                        var9 = isNeighbour(par0, par1, par2, par3.east(), par5, par6, par7);
                        break label46;
                    case 3:
                        var8 = isNeighbour(par0, par1, par2, par3.west(), par5, par6, par7);
                        var9 = isNeighbour(par0, par1, par2, par3.east(), par5, par6, par7);
                        break label46;
                    case 4:
                        var8 = isNeighbour(par0, par1, par2, par3.down(), par5, par6, par7);
                        var9 = isNeighbour(par0, par1, par2, par3.up(), par5, par6, par7);
                        break label46;
                    case 5:
                        var8 = isNeighbour(par0, par1, par2, par3.up(), par5, par6, par7);
                        var9 = isNeighbour(par0, par1, par2, par3.down(), par5, par6, par7);
                    default:
                        break label46;
                }
            case 2:
                switch (par5) {
                    case 0:
                        var8 = isNeighbour(par0, par1, par2, par3.south(), par5, par6, par7);
                        var9 = isNeighbour(par0, par1, par2, par3.north(), par5, par6, par7);
                        break;
                    case 1:
                        var8 = isNeighbour(par0, par1, par2, par3.north(), par5, par6, par7);
                        var9 = isNeighbour(par0, par1, par2, par3.south(), par5, par6, par7);
                        break;
                    case 2:
                        var8 = isNeighbour(par0, par1, par2, par3.down(), par5, par6, par7);
                        var9 = isNeighbour(par0, par1, par2, par3.up(), par5, par6, par7);
                        break;
                    case 3:
                        var8 = isNeighbour(par0, par1, par2, par3.up(), par5, par6, par7);
                        var9 = isNeighbour(par0, par1, par2, par3.down(), par5, par6, par7);
                        break;
                    case 4:
                        var8 = isNeighbour(par0, par1, par2, par3.north(), par5, par6, par7);
                        var9 = isNeighbour(par0, par1, par2, par3.south(), par5, par6, par7);
                        break;
                    case 5:
                        var8 = isNeighbour(par0, par1, par2, par3.north(), par5, par6, par7);
                        var9 = isNeighbour(par0, par1, par2, par3.south(), par5, par6, par7);
                }
        }

        byte var10 = 3;
        if (var8) {
            if (var9) {
                var10 = 1;
            } else {
                var10 = 2;
            }
        } else if (var9) {
            var10 = 0;
        } else {
            var10 = 3;
        }

        return par0.tileIcons[var10];
    }

    private static TextureAtlasSprite getConnectedTextureVertical(
        ConnectedProperties par0,
        IBlockAccess par1,
        IBlockState par2,
        BlockPos par3,
        int par4,
        int par5,
        TextureAtlasSprite par6,
        int par7
    ) {
        boolean var8 = false;
        boolean var9 = false;
        switch (par4) {
            case 0:
                if (par5 == 1) {
                    var8 = isNeighbour(par0, par1, par2, par3.south(), par5, par6, par7);
                    var9 = isNeighbour(par0, par1, par2, par3.north(), par5, par6, par7);
                } else if (par5 == 0) {
                    var8 = isNeighbour(par0, par1, par2, par3.north(), par5, par6, par7);
                    var9 = isNeighbour(par0, par1, par2, par3.south(), par5, par6, par7);
                } else {
                    var8 = isNeighbour(par0, par1, par2, par3.down(), par5, par6, par7);
                    var9 = isNeighbour(par0, par1, par2, par3.up(), par5, par6, par7);
                }
                break;
            case 1:
                if (par5 == 3) {
                    var8 = isNeighbour(par0, par1, par2, par3.down(), par5, par6, par7);
                    var9 = isNeighbour(par0, par1, par2, par3.up(), par5, par6, par7);
                } else if (par5 == 2) {
                    var8 = isNeighbour(par0, par1, par2, par3.up(), par5, par6, par7);
                    var9 = isNeighbour(par0, par1, par2, par3.down(), par5, par6, par7);
                } else {
                    var8 = isNeighbour(par0, par1, par2, par3.south(), par5, par6, par7);
                    var9 = isNeighbour(par0, par1, par2, par3.north(), par5, par6, par7);
                }
                break;
            case 2:
                if (par5 == 5) {
                    var8 = isNeighbour(par0, par1, par2, par3.up(), par5, par6, par7);
                    var9 = isNeighbour(par0, par1, par2, par3.down(), par5, par6, par7);
                } else if (par5 == 4) {
                    var8 = isNeighbour(par0, par1, par2, par3.down(), par5, par6, par7);
                    var9 = isNeighbour(par0, par1, par2, par3.up(), par5, par6, par7);
                } else {
                    var8 = isNeighbour(par0, par1, par2, par3.west(), par5, par6, par7);
                    var9 = isNeighbour(par0, par1, par2, par3.east(), par5, par6, par7);
                }
        }

        byte var10 = 3;
        if (var8) {
            if (var9) {
                var10 = 1;
            } else {
                var10 = 2;
            }
        } else if (var9) {
            var10 = 0;
        } else {
            var10 = 3;
        }

        return par0.tileIcons[var10];
    }

    private static TextureAtlasSprite getConnectedTextureHorizontalVertical(
        ConnectedProperties par0,
        IBlockAccess par1,
        IBlockState par2,
        BlockPos par3,
        int par4,
        int par5,
        TextureAtlasSprite par6,
        int par7
    ) {
        TextureAtlasSprite[] var8 = par0.tileIcons;
        TextureAtlasSprite var9 = getConnectedTextureHorizontal(par0, par1, par2, par3, par4, par5, par6, par7);
        if (var9 != null && var9 != par6 && var9 != var8[3]) {
            return var9;
        }

        TextureAtlasSprite var10 = getConnectedTextureVertical(par0, par1, par2, par3, par4, par5, par6, par7);
        return var10 == var8[0] ? var8[4] : (var10 == var8[1] ? var8[5] : (var10 == var8[2] ? var8[6] : var10));
    }

    private static TextureAtlasSprite getConnectedTextureVerticalHorizontal(
        ConnectedProperties par0,
        IBlockAccess par1,
        IBlockState par2,
        BlockPos par3,
        int par4,
        int par5,
        TextureAtlasSprite par6,
        int par7
    ) {
        TextureAtlasSprite[] var8 = par0.tileIcons;
        TextureAtlasSprite var9 = getConnectedTextureVertical(par0, par1, par2, par3, par4, par5, par6, par7);
        if (var9 != null && var9 != par6 && var9 != var8[3]) {
            return var9;
        }

        TextureAtlasSprite var10 = getConnectedTextureHorizontal(par0, par1, par2, par3, par4, par5, par6, par7);
        return var10 == var8[0] ? var8[4] : (var10 == var8[1] ? var8[5] : (var10 == var8[2] ? var8[6] : var10));
    }

    private static TextureAtlasSprite getConnectedTextureTop(
        ConnectedProperties par0,
        IBlockAccess par1,
        IBlockState par2,
        BlockPos par3,
        int par4,
        int par5,
        TextureAtlasSprite par6,
        int par7
    ) {
        boolean var8 = false;
        switch (par4) {
            case 0:
                if (par5 == 1 || par5 == 0) {
                    return null;
                }

                var8 = isNeighbour(par0, par1, par2, par3.up(), par5, par6, par7);
                break;
            case 1:
                if (par5 == 3 || par5 == 2) {
                    return null;
                }

                var8 = isNeighbour(par0, par1, par2, par3.south(), par5, par6, par7);
                break;
            case 2:
                if (par5 == 5 || par5 == 4) {
                    return null;
                }

                var8 = isNeighbour(par0, par1, par2, par3.east(), par5, par6, par7);
        }

        return var8 ? par0.tileIcons[0] : null;
    }

    public static void updateIcons(TextureMap par0) {
        blockProperties = (ConnectedProperties[][])null;
        tileProperties = (ConnectedProperties[][])null;
        spriteQuadMaps = null;
        spriteQuadCompactMaps = (Map[][])null;
        if (Config.isConnectedTextures()) {
            IResourcePack[] var1 = Config.getResourcePacks();

            for (int var2 = var1.length - 1; var2 >= 0; var2--) {
                IResourcePack var3 = var1[var2];
                updateIcons(par0, var3);
            }

            updateIcons(par0, Config.getDefaultResourcePack());
            ResourceLocation var4 = new ResourceLocation("mcpatcher/ctm/default/empty");
            emptySprite = par0.registerSprite(var4);
            spriteQuadMaps = new Map[par0.getCountRegisteredSprites() + 1];
            spriteQuadFullMaps = new Map[par0.getCountRegisteredSprites() + 1];
            spriteQuadCompactMaps = new Map[par0.getCountRegisteredSprites() + 1][];
            if (blockProperties.length <= 0) {
                blockProperties = (ConnectedProperties[][])null;
            }

            if (tileProperties.length <= 0) {
                tileProperties = (ConnectedProperties[][])null;
            }
        }
    }

    private static void updateIconEmpty(TextureMap par0) {
    }

    public static void updateIcons(TextureMap par0, IResourcePack par1) {
        String[] var2 = ResUtils.collectFiles(par1, "mcpatcher/ctm/", ".properties", getDefaultCtmPaths());
        Arrays.sort(var2);
        List var3 = makePropertyList(tileProperties);
        List var4 = makePropertyList(blockProperties);

        for (int var5 = 0; var5 < var2.length; var5++) {
            String var6 = var2[var5];
            Config.dbg("ConnectedTextures: " + var6);

            try {
                ResourceLocation var7 = new ResourceLocation(var6);
                InputStream var8 = par1.getInputStream(var7);
                if (var8 == null) {
                    Config.warn("ConnectedTextures file not found: " + var6);
                } else {
                    PropertiesOrdered var9 = new PropertiesOrdered();
                    var9.load(var8);
                    var8.close();
                    ConnectedProperties var10 = new ConnectedProperties(var9, var6);
                    if (var10.isValid(var6)) {
                        var10.updateIcons(par0);
                        addToTileList(var10, var3);
                        addToBlockList(var10, var4);
                    }
                }
            } catch (FileNotFoundException var11) {
                Config.warn("ConnectedTextures file not found: " + var6);
            } catch (Exception var12) {
                var12.printStackTrace();
            }
        }

        blockProperties = propertyListToArray(var4);
        tileProperties = propertyListToArray(var3);
        multipass = detectMultipass();
        Config.dbg("Multipass connected textures: " + multipass);
    }

    private static List makePropertyList(ConnectedProperties[][] par0) {
        ArrayList var1 = new ArrayList();
        if (par0 != null) {
            for (int var2 = 0; var2 < par0.length; var2++) {
                ConnectedProperties[] var3 = par0[var2];
                ArrayList var4 = null;
                if (var3 != null) {
                    var4 = new ArrayList<>(Arrays.asList(var3));
                }

                var1.add(var4);
            }
        }

        return var1;
    }

    private static boolean detectMultipass() {
        ArrayList var0 = new ArrayList();

        for (int var1 = 0; var1 < tileProperties.length; var1++) {
            ConnectedProperties[] var2 = tileProperties[var1];
            if (var2 != null) {
                var0.addAll(Arrays.asList(var2));
            }
        }

        for (int var6 = 0; var6 < blockProperties.length; var6++) {
            ConnectedProperties[] var8 = blockProperties[var6];
            if (var8 != null) {
                var0.addAll(Arrays.asList(var8));
            }
        }

        ConnectedProperties[] var7 = var0.toArray(new ConnectedProperties[var0.size()]);
        HashSet var9 = new HashSet();
        HashSet var3 = new HashSet();

        for (int var4 = 0; var4 < var7.length; var4++) {
            ConnectedProperties var5 = var7[var4];
            if (var5.matchTileIcons != null) {
                var9.addAll(Arrays.asList(var5.matchTileIcons));
            }

            if (var5.tileIcons != null) {
                var3.addAll(Arrays.asList(var5.tileIcons));
            }
        }

        var9.retainAll(var3);
        return !var9.isEmpty();
    }

    private static ConnectedProperties[][] propertyListToArray(List par0) {
        ConnectedProperties[][] var1 = new ConnectedProperties[par0.size()][];

        for (int var2 = 0; var2 < par0.size(); var2++) {
            List var3 = (List)par0.get(var2);
            if (var3 != null) {
                ConnectedProperties[] var4 = var3.toArray(new ConnectedProperties[var3.size()]);
                var1[var2] = var4;
            }
        }

        return var1;
    }

    private static void addToTileList(ConnectedProperties par0, List par1) {
        if (par0.matchTileIcons != null) {
            for (int var2 = 0; var2 < par0.matchTileIcons.length; var2++) {
                TextureAtlasSprite var3 = par0.matchTileIcons[var2];
                if (!(var3 instanceof TextureAtlasSprite)) {
                    Config.warn(
                        "TextureAtlasSprite is not TextureAtlasSprite: " + var3 + ", name: " + var3.getIconName()
                    );
                } else {
                    int var4 = var3.getIndexInMap();
                    if (var4 < 0) {
                        Config.warn("Invalid tile ID: " + var4 + ", icon: " + var3.getIconName());
                    } else {
                        addToList(par0, par1, var4);
                    }
                }
            }
        }
    }

    private static void addToBlockList(ConnectedProperties par0, List par1) {
        if (par0.matchBlocks != null) {
            for (int var2 = 0; var2 < par0.matchBlocks.length; var2++) {
                int var3 = par0.matchBlocks[var2].getBlockId();
                if (var3 < 0) {
                    Config.warn("Invalid block ID: " + var3);
                } else {
                    addToList(par0, par1, var3);
                }
            }
        }
    }

    private static void addToList(ConnectedProperties par0, List par1, int par2) {
        while (par2 >= par1.size()) {
            par1.add(null);
        }

        List var3 = (List)par1.get(par2);
        if (var3 == null) {
            var3 = new ArrayList();
            par1.set(par2, var3);
        }

        var3.add(par0);
    }

    private static String[] getDefaultCtmPaths() {
        ArrayList var0 = new ArrayList();
        String var1 = "mcpatcher/ctm/default/";
        if (Config.isFromDefaultResourcePack(new ResourceLocation("textures/blocks/glass.png"))) {
            var0.add(var1 + "glass.properties");
            var0.add(var1 + "glasspane.properties");
        }

        if (Config.isFromDefaultResourcePack(new ResourceLocation("textures/blocks/bookshelf.png"))) {
            var0.add(var1 + "bookshelf.properties");
        }

        if (Config.isFromDefaultResourcePack(new ResourceLocation("textures/blocks/sandstone_normal.png"))) {
            var0.add(var1 + "sandstone.properties");
        }

        String[] var2 = new String[]{
            "white",
            "orange",
            "magenta",
            "light_blue",
            "yellow",
            "lime",
            "pink",
            "gray",
            "silver",
            "cyan",
            "purple",
            "blue",
            "brown",
            "green",
            "red",
            "black"
        };

        for (int var3 = 0; var3 < var2.length; var3++) {
            String var4 = var2[var3];
            if (Config.isFromDefaultResourcePack(new ResourceLocation("textures/blocks/glass_" + var4 + ".png"))) {
                var0.add(var1 + var3 + "_glass_" + var4 + "/glass_" + var4 + ".properties");
                var0.add(var1 + var3 + "_glass_" + var4 + "/glass_pane_" + var4 + ".properties");
            }
        }

        return var0.toArray(new String[var0.size()]);
    }
}
