package net.optifine;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Properties;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockGrass;
import net.minecraft.block.BlockMycelium;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.init.Blocks;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.optifine.model.BlockModelUtils;
import net.optifine.util.PropertiesOrdered;

public class BetterGrass {
    private static boolean betterGrass = true;
    private static boolean betterMycelium = true;
    private static boolean betterPodzol = true;
    private static boolean betterGrassSnow = true;
    private static boolean betterMyceliumSnow = true;
    private static boolean betterPodzolSnow = true;
    private static boolean grassMultilayer = false;
    private static TextureAtlasSprite spriteGrass = null;
    private static TextureAtlasSprite spriteGrassSide = null;
    private static TextureAtlasSprite spriteMycelium = null;
    private static TextureAtlasSprite spritePodzol = null;
    private static TextureAtlasSprite spriteSnow = null;
    private static boolean spritesLoaded = false;
    private static IBakedModel modelCubeGrass = null;
    private static IBakedModel modelCubeMycelium = null;
    private static IBakedModel modelCubePodzol = null;
    private static IBakedModel modelCubeSnow = null;
    private static boolean modelsLoaded = false;
    private static final String TEXTURE_GRASS_DEFAULT = "blocks/grass_top";
    private static final String TEXTURE_GRASS_SIDE_DEFAULT = "blocks/grass_side";
    private static final String TEXTURE_MYCELIUM_DEFAULT = "blocks/mycelium_top";
    private static final String TEXTURE_PODZOL_DEFAULT = "blocks/dirt_podzol_top";
    private static final String TEXTURE_SNOW_DEFAULT = "blocks/snow";

    public static void updateIcons(TextureMap par0) {
        spritesLoaded = false;
        modelsLoaded = false;
        loadProperties(par0);
    }

    public static void update() {
        if (spritesLoaded) {
            modelCubeGrass = BlockModelUtils.makeModelCube(spriteGrass, 0);
            if (grassMultilayer) {
                IBakedModel var0 = BlockModelUtils.makeModelCube(spriteGrassSide, -1);
                modelCubeGrass = BlockModelUtils.joinModelsCube(var0, modelCubeGrass);
            }

            modelCubeMycelium = BlockModelUtils.makeModelCube(spriteMycelium, -1);
            modelCubePodzol = BlockModelUtils.makeModelCube(spritePodzol, 0);
            modelCubeSnow = BlockModelUtils.makeModelCube(spriteSnow, -1);
            modelsLoaded = true;
        }
    }

    private static void loadProperties(TextureMap par0) {
        betterGrass = true;
        betterMycelium = true;
        betterPodzol = true;
        betterGrassSnow = true;
        betterMyceliumSnow = true;
        betterPodzolSnow = true;
        spriteGrass = par0.registerSprite(new ResourceLocation("blocks/grass_top"));
        spriteGrassSide = par0.registerSprite(new ResourceLocation("blocks/grass_side"));
        spriteMycelium = par0.registerSprite(new ResourceLocation("blocks/mycelium_top"));
        spritePodzol = par0.registerSprite(new ResourceLocation("blocks/dirt_podzol_top"));
        spriteSnow = par0.registerSprite(new ResourceLocation("blocks/snow"));
        spritesLoaded = true;
        String var1 = "optifine/bettergrass.properties";

        try {
            ResourceLocation var2 = new ResourceLocation(var1);
            if (!Config.hasResource(var2)) {
                return;
            }

            InputStream var3 = Config.getResourceStream(var2);
            if (var3 == null) {
                return;
            }

            boolean var4 = Config.isFromDefaultResourcePack(var2);
            if (var4) {
                Config.dbg("BetterGrass: Parsing default configuration " + var1);
            } else {
                Config.dbg("BetterGrass: Parsing configuration " + var1);
            }

            PropertiesOrdered var5 = new PropertiesOrdered();
            var5.load(var3);
            var3.close();
            betterGrass = getBoolean(var5, "grass", true);
            betterMycelium = getBoolean(var5, "mycelium", true);
            betterPodzol = getBoolean(var5, "podzol", true);
            betterGrassSnow = getBoolean(var5, "grass.snow", true);
            betterMyceliumSnow = getBoolean(var5, "mycelium.snow", true);
            betterPodzolSnow = getBoolean(var5, "podzol.snow", true);
            grassMultilayer = getBoolean(var5, "grass.multilayer", false);
            spriteGrass = registerSprite(var5, "texture.grass", "blocks/grass_top", par0);
            spriteGrassSide = registerSprite(var5, "texture.grass_side", "blocks/grass_side", par0);
            spriteMycelium = registerSprite(var5, "texture.mycelium", "blocks/mycelium_top", par0);
            spritePodzol = registerSprite(var5, "texture.podzol", "blocks/dirt_podzol_top", par0);
            spriteSnow = registerSprite(var5, "texture.snow", "blocks/snow", par0);
        } catch (IOException var6) {
            Config.warn("Error reading: " + var1 + ", " + var6.getClass().getName() + ": " + var6.getMessage());
        }
    }

    private static TextureAtlasSprite registerSprite(Properties par0, String par1, String par2, TextureMap par3) {
        String var4 = par0.getProperty(par1);
        if (var4 == null) {
            var4 = par2;
        }

        ResourceLocation var5 = new ResourceLocation("textures/" + var4 + ".png");
        if (!Config.hasResource(var5)) {
            Config.warn("BetterGrass texture not found: " + var5);
            var4 = par2;
        }

        ResourceLocation var6 = new ResourceLocation(var4);
        return par3.registerSprite(var6);
    }

    public static List getFaceQuads(IBlockAccess par0, IBlockState par1, BlockPos par2, EnumFacing par3, List par4) {
        if (par3 == EnumFacing.UP || par3 == EnumFacing.DOWN) {
            return par4;
        }

        if (!modelsLoaded) {
            return par4;
        }

        Block var5 = par1.getBlock();
        return var5 instanceof BlockMycelium
            ? getFaceQuadsMycelium(par0, par1, par2, par3, par4)
            : (
                var5 instanceof BlockDirt
                    ? getFaceQuadsDirt(par0, par1, par2, par3, par4)
                    : (var5 instanceof BlockGrass ? getFaceQuadsGrass(par0, par1, par2, par3, par4) : par4)
            );
    }

    private static List getFaceQuadsMycelium(
        IBlockAccess par0, IBlockState par1, BlockPos par2, EnumFacing par3, List par4
    ) {
        Block var5 = par0.getBlockState(par2.up()).getBlock();
        boolean var6 = var5 == Blocks.snow || var5 == Blocks.snow_layer;
        if (Config.isBetterGrassFancy()) {
            if (var6) {
                if (betterMyceliumSnow && getBlockAt(par2, par3, par0) == Blocks.snow_layer) {
                    return modelCubeSnow.getFaceQuads(par3);
                }
            } else if (betterMycelium && getBlockAt(par2.down(), par3, par0) == Blocks.mycelium) {
                return modelCubeMycelium.getFaceQuads(par3);
            }
        } else if (var6) {
            if (betterMyceliumSnow) {
                return modelCubeSnow.getFaceQuads(par3);
            }
        } else if (betterMycelium) {
            return modelCubeMycelium.getFaceQuads(par3);
        }

        return par4;
    }

    private static List getFaceQuadsDirt(IBlockAccess par0, IBlockState par1, BlockPos par2, EnumFacing par3, List par4) {
        Block var5 = getBlockAt(par2, EnumFacing.UP, par0);
        if (par1.getValue(BlockDirt.VARIANT) != BlockDirt.DirtType.PODZOL) {
            return par4;
        }

        boolean var6 = var5 == Blocks.snow || var5 == Blocks.snow_layer;
        if (Config.isBetterGrassFancy()) {
            if (var6) {
                if (betterPodzolSnow && getBlockAt(par2, par3, par0) == Blocks.snow_layer) {
                    return modelCubeSnow.getFaceQuads(par3);
                }
            } else if (betterPodzol) {
                BlockPos var7 = par2.down().offset(par3);
                IBlockState var8 = par0.getBlockState(var7);
                if (var8.getBlock() == Blocks.dirt && var8.getValue(BlockDirt.VARIANT) == BlockDirt.DirtType.PODZOL) {
                    return modelCubePodzol.getFaceQuads(par3);
                }
            }
        } else if (var6) {
            if (betterPodzolSnow) {
                return modelCubeSnow.getFaceQuads(par3);
            }
        } else if (betterPodzol) {
            return modelCubePodzol.getFaceQuads(par3);
        }

        return par4;
    }

    private static List getFaceQuadsGrass(
        IBlockAccess par0, IBlockState par1, BlockPos par2, EnumFacing par3, List par4
    ) {
        Block var5 = par0.getBlockState(par2.up()).getBlock();
        boolean var6 = var5 == Blocks.snow || var5 == Blocks.snow_layer;
        if (Config.isBetterGrassFancy()) {
            if (var6) {
                if (betterGrassSnow && getBlockAt(par2, par3, par0) == Blocks.snow_layer) {
                    return modelCubeSnow.getFaceQuads(par3);
                }
            } else if (betterGrass && getBlockAt(par2.down(), par3, par0) == Blocks.grass) {
                return modelCubeGrass.getFaceQuads(par3);
            }
        } else if (var6) {
            if (betterGrassSnow) {
                return modelCubeSnow.getFaceQuads(par3);
            }
        } else if (betterGrass) {
            return modelCubeGrass.getFaceQuads(par3);
        }

        return par4;
    }

    private static Block getBlockAt(BlockPos par0, EnumFacing par1, IBlockAccess par2) {
        BlockPos var3 = par0.offset(par1);
        return par2.getBlockState(var3).getBlock();
    }

    private static boolean getBoolean(Properties par0, String par1, boolean par2) {
        String var3 = par0.getProperty(par1);
        return var3 == null ? par2 : Boolean.parseBoolean(var3);
    }
}
