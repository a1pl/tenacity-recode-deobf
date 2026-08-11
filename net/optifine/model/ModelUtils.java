package net.optifine.model;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.src.Config;
import net.minecraft.util.EnumFacing;

public class ModelUtils {
    public static void dbgModel(IBakedModel par0) {
        if (par0 != null) {
            Config.dbg(
                "Model: "
                    + par0
                    + ", ao: "
                    + par0.isAmbientOcclusion()
                    + ", gui3d: "
                    + par0.isGui3d()
                    + ", builtIn: "
                    + par0.isBuiltInRenderer()
                    + ", particle: "
                    + par0.getParticleTexture()
            );
            EnumFacing[] var1 = EnumFacing.VALUES;

            for (int var2 = 0; var2 < var1.length; var2++) {
                EnumFacing var3 = var1[var2];
                List var4 = par0.getFaceQuads(var3);
                dbgQuads(var3.getName(), var4, "  ");
            }

            List var5 = par0.getGeneralQuads();
            dbgQuads("General", var5, "  ");
        }
    }

    private static void dbgQuads(String par0, List par1, String par2) {
        for (Object var4 : par1) {
            BakedQuad var5 = (BakedQuad)var4;
            dbgQuad(par0, var5, par2);
        }
    }

    public static void dbgQuad(String par0, BakedQuad par1, String par2) {
        Config.dbg(
            par2
                + "Quad: "
                + par1.getClass().getName()
                + ", type: "
                + par0
                + ", face: "
                + par1.getFace()
                + ", tint: "
                + par1.getTintIndex()
                + ", sprite: "
                + par1.getSprite()
        );
        dbgVertexData(par1.getVertexData(), "  " + par2);
    }

    public static void dbgVertexData(int[] par0, String par1) {
        int var2 = par0.length / 4;
        Config.dbg(par1 + "Length: " + par0.length + ", step: " + var2);

        for (int var3 = 0; var3 < 4; var3++) {
            int var4 = var3 * var2;
            float var5 = Float.intBitsToFloat(par0[var4 + 0]);
            float var6 = Float.intBitsToFloat(par0[var4 + 1]);
            float var7 = Float.intBitsToFloat(par0[var4 + 2]);
            int var8 = par0[var4 + 3];
            float var9 = Float.intBitsToFloat(par0[var4 + 4]);
            float var10 = Float.intBitsToFloat(par0[var4 + 5]);
            Config.dbg(
                par1
                    + var3
                    + " xyz: "
                    + var5
                    + ","
                    + var6
                    + ","
                    + var7
                    + " col: "
                    + var8
                    + " u,v: "
                    + var9
                    + ","
                    + var10
            );
        }
    }

    public static IBakedModel duplicateModel(IBakedModel par0) {
        List var1 = duplicateQuadList(par0.getGeneralQuads());
        EnumFacing[] var2 = EnumFacing.VALUES;
        ArrayList var3 = new ArrayList();

        for (int var4 = 0; var4 < var2.length; var4++) {
            EnumFacing var5 = var2[var4];
            List var6 = par0.getFaceQuads(var5);
            List var7 = duplicateQuadList(var6);
            var3.add(var7);
        }

        return new SimpleBakedModel(
            var1,
            var3,
            par0.isAmbientOcclusion(),
            par0.isGui3d(),
            par0.getParticleTexture(),
            par0.getItemCameraTransforms()
        );
    }

    public static List duplicateQuadList(List par0) {
        ArrayList var1 = new ArrayList();

        for (Object var3 : par0) {
            BakedQuad var4 = (BakedQuad)var3;
            BakedQuad var5 = duplicateQuad(var4);
            var1.add(var5);
        }

        return var1;
    }

    public static BakedQuad duplicateQuad(BakedQuad par0) {
        return new BakedQuad((int[])par0.getVertexData().clone(), par0.getTintIndex(), par0.getFace(), par0.getSprite());
    }
}
