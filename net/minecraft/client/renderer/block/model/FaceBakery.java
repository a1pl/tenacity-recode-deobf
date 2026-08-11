package net.minecraft.client.renderer.block.model;

import net.minecraft.client.renderer.EnumFaceDirection;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.ModelRotation;
import net.minecraft.src.Config;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3i;
import net.minecraftforge.client.model.ITransformation;
import net.optifine.model.BlockModelUtils;
import net.optifine.shaders.Shaders;
import org.lwjglx.util.vector.Matrix4f;
import org.lwjglx.util.vector.Vector3f;
import org.lwjglx.util.vector.Vector4f;

public class FaceBakery {
    private static final float SCALE_ROTATION_22_5 = 1.0F / (float)Math.cos((float) (Math.PI / 8)) - 1.0F;
    private static final float SCALE_ROTATION_GENERAL = 1.0F / (float)Math.cos(Math.PI / 4) - 1.0F;

    public BakedQuad makeBakedQuad(
        Vector3f par0,
        Vector3f par1,
        BlockPartFace par2,
        TextureAtlasSprite par3,
        EnumFacing par4,
        ModelRotation par5,
        BlockPartRotation par6,
        boolean par7,
        boolean par8
    ) {
        return this.makeBakedQuad(par0, par1, par2, par3, par4, (ITransformation)par5, par6, par7, par8);
    }

    public BakedQuad makeBakedQuad(
        Vector3f par0,
        Vector3f par1,
        BlockPartFace par2,
        TextureAtlasSprite par3,
        EnumFacing par4,
        ITransformation par5,
        BlockPartRotation par6,
        boolean par7,
        boolean par8
    ) {
        int[] var10 = this.makeQuadVertexData(
            par2, par3, par4, this.getPositionsDiv16(par0, par1), par5, par6, par7, par8
        );
        EnumFacing var11 = getFacingFromVertexData(var10);
        if (par7) {
            this.lockUv(var10, var11, par2.blockFaceUV, par3);
        }

        if (par6 == null) {
            this.applyFacing(var10, var11);
        }

        return new BakedQuad(var10, par2.tintIndex, var11);
    }

    private int[] makeQuadVertexData(
        BlockPartFace par0,
        TextureAtlasSprite par1,
        EnumFacing par2,
        float[] par3,
        ITransformation par4,
        BlockPartRotation par5,
        boolean par6,
        boolean par7
    ) {
        byte var9 = 28;
        if (Config.isShaders()) {
            var9 = 56;
        }

        int[] var10 = new int[var9];

        for (int var11 = 0; var11 < 4; var11++) {
            this.fillVertexData(var10, var11, par2, par0, par3, par1, par4, par5, par6, par7);
        }

        return var10;
    }

    private int getFaceShadeColor(EnumFacing par0) {
        float var2 = getFaceBrightness(par0);
        int var3 = MathHelper.clamp_int((int)(var2 * 255.0F), 0, 255);
        return 0xFF000000 | var3 << 16 | var3 << 8 | var3;
    }

    public static float getFaceBrightness(EnumFacing par0) {
        switch (par0) {
            case DOWN:
                if (Config.isShaders()) {
                    return Shaders.blockLightLevel05;
                }

                return 0.5F;
            case UP:
                return 1.0F;
            case NORTH:
            case SOUTH:
                if (Config.isShaders()) {
                    return Shaders.blockLightLevel08;
                }

                return 0.8F;
            case WEST:
            case EAST:
                if (Config.isShaders()) {
                    return Shaders.blockLightLevel06;
                }

                return 0.6F;
            default:
                return 1.0F;
        }
    }

    private float[] getPositionsDiv16(Vector3f par0, Vector3f par1) {
        float[] var3 = new float[EnumFacing.values().length];
        var3[EnumFaceDirection.Constants.WEST_INDEX] = par0.x / 16.0F;
        var3[EnumFaceDirection.Constants.DOWN_INDEX] = par0.y / 16.0F;
        var3[EnumFaceDirection.Constants.NORTH_INDEX] = par0.z / 16.0F;
        var3[EnumFaceDirection.Constants.EAST_INDEX] = par1.x / 16.0F;
        var3[EnumFaceDirection.Constants.UP_INDEX] = par1.y / 16.0F;
        var3[EnumFaceDirection.Constants.SOUTH_INDEX] = par1.z / 16.0F;
        return var3;
    }

    private void fillVertexData(
        int[] par0,
        int par1,
        EnumFacing par2,
        BlockPartFace par3,
        float[] par4,
        TextureAtlasSprite par5,
        ITransformation par6,
        BlockPartRotation par7,
        boolean par8,
        boolean par9
    ) {
        EnumFacing var11 = par6.rotate(par2);
        int var12 = par9 ? this.getFaceShadeColor(var11) : -1;
        EnumFaceDirection.VertexInformation var13 = EnumFaceDirection.getFacing(par2).getVertexInformation(par1);
        Vector3f var14 = new Vector3f(par4[var13.xIndex], par4[var13.yIndex], par4[var13.zIndex]);
        this.rotatePart(var14, par7);
        int var15 = this.rotateVertex(var14, par2, par1, par6, par8);
        BlockModelUtils.snapVertexPosition(var14);
        this.storeVertexData(par0, var15, par1, var14, var12, par5, par3.blockFaceUV);
    }

    private void storeVertexData(
        int[] par0, int par1, int par2, Vector3f par3, int par4, TextureAtlasSprite par5, BlockFaceUV par6
    ) {
        int var8 = par0.length / 4;
        int var9 = par1 * var8;
        par0[var9] = Float.floatToRawIntBits(par3.x);
        par0[var9 + 1] = Float.floatToRawIntBits(par3.y);
        par0[var9 + 2] = Float.floatToRawIntBits(par3.z);
        par0[var9 + 3] = par4;
        par0[var9 + 4] = Float.floatToRawIntBits(
            par5.getInterpolatedU(par6.func_178348_a(par2) * 0.999 + par6.func_178348_a((par2 + 2) % 4) * 0.001)
        );
        par0[var9 + 4 + 1] = Float.floatToRawIntBits(
            par5.getInterpolatedV(par6.func_178346_b(par2) * 0.999 + par6.func_178346_b((par2 + 2) % 4) * 0.001)
        );
    }

    private void rotatePart(Vector3f par0, BlockPartRotation par1) {
        if (par1 != null) {
            Matrix4f var3 = this.getMatrixIdentity();
            Vector3f var4 = new Vector3f(0.0F, 0.0F, 0.0F);
            switch (par1.axis) {
                case X:
                    Matrix4f.rotate(par1.angle * (float) (Math.PI / 180.0), new Vector3f(1.0F, 0.0F, 0.0F), var3, var3);
                    var4.set(0.0F, 1.0F, 1.0F);
                    break;
                case Y:
                    Matrix4f.rotate(par1.angle * (float) (Math.PI / 180.0), new Vector3f(0.0F, 1.0F, 0.0F), var3, var3);
                    var4.set(1.0F, 0.0F, 1.0F);
                    break;
                case Z:
                    Matrix4f.rotate(par1.angle * (float) (Math.PI / 180.0), new Vector3f(0.0F, 0.0F, 1.0F), var3, var3);
                    var4.set(1.0F, 1.0F, 0.0F);
            }

            if (par1.rescale) {
                if (Math.abs(par1.angle) == 22.5F) {
                    var4.scale(SCALE_ROTATION_22_5);
                } else {
                    var4.scale(SCALE_ROTATION_GENERAL);
                }

                Vector3f.add(var4, new Vector3f(1.0F, 1.0F, 1.0F), var4);
            } else {
                var4.set(1.0F, 1.0F, 1.0F);
            }

            this.rotateScale(par0, new Vector3f(par1.origin), var3, var4);
        }
    }

    public int rotateVertex(Vector3f par0, EnumFacing par1, int par2, ModelRotation par3, boolean par4) {
        return this.rotateVertex(par0, par1, par2, par3, par4);
    }

    public int rotateVertex(Vector3f par0, EnumFacing par1, int par2, ITransformation par3, boolean par4) {
        if (par3 == ModelRotation.X0_Y0) {
            return par2;
        }

        this.rotateScale(
            par0, new Vector3f(0.5F, 0.5F, 0.5F), ((ModelRotation)par3).getMatrix4d(), new Vector3f(1.0F, 1.0F, 1.0F)
        );
        return par3.rotate(par1, par2);
    }

    private void rotateScale(Vector3f par0, Vector3f par1, Matrix4f par2, Vector3f par3) {
        Vector4f var5 = new Vector4f(par0.x - par1.x, par0.y - par1.y, par0.z - par1.z, 1.0F);
        Matrix4f.transform(par2, var5, var5);
        var5.x = var5.x * par3.x;
        var5.y = var5.y * par3.y;
        var5.z = var5.z * par3.z;
        par0.set(var5.x + par1.x, var5.y + par1.y, var5.z + par1.z);
    }

    private Matrix4f getMatrixIdentity() {
        Matrix4f var1 = new Matrix4f();
        var1.setIdentity();
        return var1;
    }

    public static EnumFacing getFacingFromVertexData(int[] par0) {
        int var1 = par0.length / 4;
        int var2 = var1 * 2;
        int var3 = var1 * 3;
        Vector3f var4 = new Vector3f(
            Float.intBitsToFloat(par0[0]), Float.intBitsToFloat(par0[1]), Float.intBitsToFloat(par0[2])
        );
        Vector3f var5 = new Vector3f(
            Float.intBitsToFloat(par0[var1]),
            Float.intBitsToFloat(par0[var1 + 1]),
            Float.intBitsToFloat(par0[var1 + 2])
        );
        Vector3f var6 = new Vector3f(
            Float.intBitsToFloat(par0[var2]),
            Float.intBitsToFloat(par0[var2 + 1]),
            Float.intBitsToFloat(par0[var2 + 2])
        );
        Vector3f var7 = new Vector3f();
        Vector3f var8 = new Vector3f();
        Vector3f var9 = new Vector3f();
        Vector3f.sub(var4, var5, var7);
        Vector3f.sub(var6, var5, var8);
        Vector3f.cross(var8, var7, var9);
        float var10 = (float)Math.sqrt(var9.x * var9.x + var9.y * var9.y + var9.z * var9.z);
        var9.x /= var10;
        var9.y /= var10;
        var9.z /= var10;
        EnumFacing var11 = null;
        float var12 = 0.0F;

        for (EnumFacing var16 : EnumFacing.values()) {
            Vec3i var17 = var16.getDirectionVec();
            Vector3f var18 = new Vector3f(var17.getX(), var17.getY(), var17.getZ());
            float var19 = Vector3f.dot(var9, var18);
            if (var19 >= 0.0F && var19 > var12) {
                var12 = var19;
                var11 = var16;
            }
        }

        return var11 == null ? EnumFacing.UP : var11;
    }

    public void lockUv(int[] par0, EnumFacing par1, BlockFaceUV par2, TextureAtlasSprite par3) {
        for (int var5 = 0; var5 < 4; var5++) {
            this.lockVertexUv(var5, par0, par1, par2, par3);
        }
    }

    private void applyFacing(int[] par0, EnumFacing par1) {
        int[] var3 = new int[par0.length];
        System.arraycopy(par0, 0, var3, 0, par0.length);
        float[] var4 = new float[EnumFacing.values().length];
        var4[EnumFaceDirection.Constants.WEST_INDEX] = 999.0F;
        var4[EnumFaceDirection.Constants.DOWN_INDEX] = 999.0F;
        var4[EnumFaceDirection.Constants.NORTH_INDEX] = 999.0F;
        var4[EnumFaceDirection.Constants.EAST_INDEX] = -999.0F;
        var4[EnumFaceDirection.Constants.UP_INDEX] = -999.0F;
        var4[EnumFaceDirection.Constants.SOUTH_INDEX] = -999.0F;
        int var5 = par0.length / 4;

        for (int var6 = 0; var6 < 4; var6++) {
            int var7 = var5 * var6;
            float var8 = Float.intBitsToFloat(var3[var7]);
            float var9 = Float.intBitsToFloat(var3[var7 + 1]);
            float var10 = Float.intBitsToFloat(var3[var7 + 2]);
            if (var8 < var4[EnumFaceDirection.Constants.WEST_INDEX]) {
                var4[EnumFaceDirection.Constants.WEST_INDEX] = var8;
            }

            if (var9 < var4[EnumFaceDirection.Constants.DOWN_INDEX]) {
                var4[EnumFaceDirection.Constants.DOWN_INDEX] = var9;
            }

            if (var10 < var4[EnumFaceDirection.Constants.NORTH_INDEX]) {
                var4[EnumFaceDirection.Constants.NORTH_INDEX] = var10;
            }

            if (var8 > var4[EnumFaceDirection.Constants.EAST_INDEX]) {
                var4[EnumFaceDirection.Constants.EAST_INDEX] = var8;
            }

            if (var9 > var4[EnumFaceDirection.Constants.UP_INDEX]) {
                var4[EnumFaceDirection.Constants.UP_INDEX] = var9;
            }

            if (var10 > var4[EnumFaceDirection.Constants.SOUTH_INDEX]) {
                var4[EnumFaceDirection.Constants.SOUTH_INDEX] = var10;
            }
        }

        EnumFaceDirection var18 = EnumFaceDirection.getFacing(par1);

        for (int var19 = 0; var19 < 4; var19++) {
            int var20 = var5 * var19;
            EnumFaceDirection.VertexInformation var21 = var18.getVertexInformation(var19);
            float var22 = var4[var21.xIndex];
            float var11 = var4[var21.yIndex];
            float var12 = var4[var21.zIndex];
            par0[var20] = Float.floatToRawIntBits(var22);
            par0[var20 + 1] = Float.floatToRawIntBits(var11);
            par0[var20 + 2] = Float.floatToRawIntBits(var12);

            for (int var13 = 0; var13 < 4; var13++) {
                int var14 = var5 * var13;
                float var15 = Float.intBitsToFloat(var3[var14]);
                float var16 = Float.intBitsToFloat(var3[var14 + 1]);
                float var17 = Float.intBitsToFloat(var3[var14 + 2]);
                if (MathHelper.epsilonEquals(var22, var15)
                    && MathHelper.epsilonEquals(var11, var16)
                    && MathHelper.epsilonEquals(var12, var17)) {
                    par0[var20 + 4] = var3[var14 + 4];
                    par0[var20 + 4 + 1] = var3[var14 + 4 + 1];
                }
            }
        }
    }

    private void lockVertexUv(int par0, int[] par1, EnumFacing par2, BlockFaceUV par3, TextureAtlasSprite par4) {
        int var6 = par1.length / 4;
        int var7 = var6 * par0;
        float var8 = Float.intBitsToFloat(par1[var7]);
        float var9 = Float.intBitsToFloat(par1[var7 + 1]);
        float var10 = Float.intBitsToFloat(par1[var7 + 2]);
        if (var8 < -0.1F || var8 >= 1.1F) {
            var8 -= MathHelper.floor_float(var8);
        }

        if (var9 < -0.1F || var9 >= 1.1F) {
            var9 -= MathHelper.floor_float(var9);
        }

        if (var10 < -0.1F || var10 >= 1.1F) {
            var10 -= MathHelper.floor_float(var10);
        }

        float var11 = 0.0F;
        float var12 = 0.0F;
        switch (par2) {
            case DOWN:
                var11 = var8 * 16.0F;
                var12 = (1.0F - var10) * 16.0F;
                break;
            case UP:
                var11 = var8 * 16.0F;
                var12 = var10 * 16.0F;
                break;
            case NORTH:
                var11 = (1.0F - var8) * 16.0F;
                var12 = (1.0F - var9) * 16.0F;
                break;
            case SOUTH:
                var11 = var8 * 16.0F;
                var12 = (1.0F - var9) * 16.0F;
                break;
            case WEST:
                var11 = var10 * 16.0F;
                var12 = (1.0F - var9) * 16.0F;
                break;
            case EAST:
                var11 = (1.0F - var10) * 16.0F;
                var12 = (1.0F - var9) * 16.0F;
        }

        int var13 = par3.func_178345_c(par0) * var6;
        par1[var13 + 4] = Float.floatToRawIntBits(par4.getInterpolatedU(var11));
        par1[var13 + 4 + 1] = Float.floatToRawIntBits(par4.getInterpolatedV(var12));
    }
}
