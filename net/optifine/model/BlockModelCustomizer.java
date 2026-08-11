package net.optifine.model;

import com.google.common.collect.ImmutableList;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.IBlockAccess;
import net.optifine.BetterGrass;
import net.optifine.ConnectedTextures;
import net.optifine.NaturalTextures;
import net.optifine.SmartLeaves;
import net.optifine.render.RenderEnv;

public class BlockModelCustomizer {
    private static final List<BakedQuad> NO_QUADS = ImmutableList.of();

    public static IBakedModel getRenderModel(IBakedModel par0, IBlockState par1, RenderEnv par2) {
        if (par2.isSmartLeaves()) {
            par0 = SmartLeaves.getLeavesModel(par0, par1);
        }

        return par0;
    }

    public static List<BakedQuad> getRenderQuads(
        List<BakedQuad> par0,
        IBlockAccess par1,
        IBlockState par2,
        BlockPos par3,
        EnumFacing par4,
        EnumWorldBlockLayer par5,
        long par6,
        RenderEnv par7
    ) {
        if (par4 != null) {
            if (par7.isSmartLeaves() && SmartLeaves.isSameLeaves(par1.getBlockState(par3.offset(par4)), par2)) {
                return NO_QUADS;
            }

            if (!par7.isBreakingAnimation(par0) && Config.isBetterGrass()) {
                par0 = BetterGrass.getFaceQuads(par1, par2, par3, par4, par0);
            }
        }

        List var9 = par7.getListQuadsCustomizer();
        var9.clear();

        for (int var10 = 0; var10 < par0.size(); var10++) {
            BakedQuad var11 = (BakedQuad)par0.get(var10);
            BakedQuad[] var12 = getRenderQuads(var11, par1, par2, par3, par4, par6, par7);
            if (var10 == 0
                && par0.size() == 1
                && var12.length == 1
                && var12[0] == var11
                && var11.getQuadEmissive() == null) {
                return par0;
            }

            for (int var13 = 0; var13 < var12.length; var13++) {
                BakedQuad var14 = var12[var13];
                var9.add(var14);
                if (var14.getQuadEmissive() != null) {
                    par7.getListQuadsOverlay(getEmissiveLayer(par5)).addQuad(var14.getQuadEmissive(), par2);
                    par7.setOverlaysRendered(true);
                }
            }
        }

        return var9;
    }

    private static EnumWorldBlockLayer getEmissiveLayer(EnumWorldBlockLayer par0) {
        return par0 != null && par0 != EnumWorldBlockLayer.SOLID ? par0 : EnumWorldBlockLayer.CUTOUT_MIPPED;
    }

    private static BakedQuad[] getRenderQuads(
        BakedQuad par0, IBlockAccess par1, IBlockState par2, BlockPos par3, EnumFacing par4, long par5, RenderEnv par6
    ) {
        if (par6.isBreakingAnimation(par0)) {
            return par6.getArrayQuadsCtm(par0);
        }

        BakedQuad var8 = par0;
        if (Config.isConnectedTextures()) {
            BakedQuad[] var9 = ConnectedTextures.getConnectedTexture(par1, par2, par3, par0, par6);
            if (var9.length != 1 || var9[0] != par0) {
                return var9;
            }
        }

        if (Config.isNaturalTextures()) {
            par0 = NaturalTextures.getNaturalTexture(par3, par0);
            if (par0 != var8) {
                return par6.getArrayQuadsCtm(par0);
            }
        }

        return par6.getArrayQuadsCtm(par0);
    }
}
