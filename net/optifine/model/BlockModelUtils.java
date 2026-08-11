package net.optifine.model;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BlockFaceUV;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import net.minecraft.client.renderer.block.model.BlockPartRotation;
import net.minecraft.client.renderer.block.model.BreakingFour;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.client.resources.model.ModelRotation;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.src.Config;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import org.lwjglx.util.vector.Vector3f;

public class BlockModelUtils {
    private static final float VERTEX_COORD_ACCURACY = 1.0E-6F;

    public static IBakedModel makeModelCube(String par0, int par1) {
        TextureAtlasSprite var2 = Config.getMinecraft().getTextureMapBlocks().getAtlasSprite(par0);
        return makeModelCube(var2, par1);
    }

    public static IBakedModel makeModelCube(TextureAtlasSprite par0, int par1) {
        ArrayList var2 = new ArrayList();
        EnumFacing[] var3 = EnumFacing.VALUES;
        ArrayList var4 = new ArrayList();

        for (int var5 = 0; var5 < var3.length; var5++) {
            EnumFacing var6 = var3[var5];
            ArrayList var7 = new ArrayList();
            var7.add(makeBakedQuad(var6, par0, par1));
            var4.add(var7);
        }

        return new SimpleBakedModel(var2, var4, true, true, par0, ItemCameraTransforms.DEFAULT);
    }

    public static IBakedModel joinModelsCube(IBakedModel par0, IBakedModel par1) {
        ArrayList var2 = new ArrayList();
        var2.addAll(par0.getGeneralQuads());
        var2.addAll(par1.getGeneralQuads());
        EnumFacing[] var3 = EnumFacing.VALUES;
        ArrayList var4 = new ArrayList();

        for (int var5 = 0; var5 < var3.length; var5++) {
            EnumFacing var6 = var3[var5];
            ArrayList var7 = new ArrayList();
            var7.addAll(par0.getFaceQuads(var6));
            var7.addAll(par1.getFaceQuads(var6));
            var4.add(var7);
        }

        boolean var10 = par0.isAmbientOcclusion();
        boolean var11 = par0.isBuiltInRenderer();
        TextureAtlasSprite var12 = par0.getParticleTexture();
        ItemCameraTransforms var8 = par0.getItemCameraTransforms();
        return new SimpleBakedModel(var2, var4, var10, var11, var12, var8);
    }

    public static BakedQuad makeBakedQuad(EnumFacing par0, TextureAtlasSprite par1, int par2) {
        Vector3f var3 = new Vector3f(0.0F, 0.0F, 0.0F);
        Vector3f var4 = new Vector3f(16.0F, 16.0F, 16.0F);
        BlockFaceUV var5 = new BlockFaceUV(new float[]{0.0F, 0.0F, 16.0F, 16.0F}, 0);
        BlockPartFace var6 = new BlockPartFace(par0, par2, "#" + par0.getName(), var5);
        ModelRotation var7 = ModelRotation.X0_Y0;
        Object var8 = null;
        boolean var9 = false;
        boolean var10 = true;
        FaceBakery var11 = new FaceBakery();
        return var11.makeBakedQuad(var3, var4, var6, par1, par0, var7, (BlockPartRotation)var8, var9, var10);
    }

    public static IBakedModel makeModel(String par0, String par1, String par2) {
        TextureMap var3 = Config.getMinecraft().getTextureMapBlocks();
        TextureAtlasSprite var4 = var3.getSpriteSafe(par1);
        TextureAtlasSprite var5 = var3.getSpriteSafe(par2);
        return makeModel(par0, var4, var5);
    }

    public static IBakedModel makeModel(String par0, TextureAtlasSprite par1, TextureAtlasSprite par2) {
        if (par1 != null && par2 != null) {
            ModelManager var3 = Config.getModelManager();
            if (var3 == null) {
                return null;
            }

            ModelResourceLocation var4 = new ModelResourceLocation(par0, "normal");
            IBakedModel var5 = var3.getModel(var4);
            if (var5 != null && var5 != var3.getMissingModel()) {
                IBakedModel var6 = ModelUtils.duplicateModel(var5);
                EnumFacing[] var7 = EnumFacing.VALUES;

                for (int var8 = 0; var8 < var7.length; var8++) {
                    EnumFacing var9 = var7[var8];
                    List var10 = var6.getFaceQuads(var9);
                    replaceTexture(var10, par1, par2);
                }

                List var11 = var6.getGeneralQuads();
                replaceTexture(var11, par1, par2);
                return var6;
            } else {
                return null;
            }
        } else {
            return null;
        }
    }

    private static void replaceTexture(List<BakedQuad> par0, TextureAtlasSprite par1, TextureAtlasSprite par2) {
        ArrayList var3 = new ArrayList();

        for (BakedQuad var5 : par0) {
            if (var5.getSprite() == par1) {
                var5 = new BreakingFour(var5, par2);
            }

            var3.add(var5);
        }

        par0.clear();
        par0.addAll(var3);
    }

    public static void snapVertexPosition(Vector3f par0) {
        par0.setX(snapVertexCoord(par0.getX()));
        par0.setY(snapVertexCoord(par0.getY()));
        par0.setZ(snapVertexCoord(par0.getZ()));
    }

    private static float snapVertexCoord(float par0) {
        return par0 > -1.0E-6F && par0 < 1.0E-6F ? 0.0F : (par0 > 0.999999F && par0 < 1.000001F ? 1.0F : par0);
    }

    public static AxisAlignedBB getOffsetBoundingBox(AxisAlignedBB par0, Block.EnumOffsetType par1, BlockPos par2) {
        int var3 = par2.getX();
        int var4 = par2.getZ();
        long var5 = var3 * 3129871 ^ var4 * 116129781L;
        var5 = var5 * var5 * 42317861L + var5 * 11L;
        double var7 = ((float)(var5 >> 16 & 15L) / 15.0F - 0.5) * 0.5;
        double var9 = ((float)(var5 >> 24 & 15L) / 15.0F - 0.5) * 0.5;
        double var11 = 0.0;
        if (par1 == Block.EnumOffsetType.XYZ) {
            var11 = ((float)(var5 >> 20 & 15L) / 15.0F - 1.0) * 0.2;
        }

        return par0.offset(var7, var11, var9);
    }
}
