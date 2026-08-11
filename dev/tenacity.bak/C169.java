package dev.tenacity;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.GLU;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector4f;

public class C169 implements C389 {
    private static final Frustum f1005 = new Frustum();
    private static final FloatBuffer f1006 = BufferUtils.createFloatBuffer(4);
    private static final IntBuffer f1007 = GLAllocation.createDirectIntBuffer(16);
    private static final FloatBuffer f1008 = GLAllocation.createDirectFloatBuffer(16);
    private static final FloatBuffer f1009 = GLAllocation.createDirectFloatBuffer(16);
    private static final Vector3f[] f1010 = new Vector3f[]{
        new Vector3f(),
        new Vector3f(),
        new Vector3f(),
        new Vector3f(),
        new Vector3f(),
        new Vector3f(),
        new Vector3f(),
        new Vector3f()
    };
    private static final Vector3f f1011 = new Vector3f();

    public static boolean isInView(Entity par0) {
        f1005.setPosition(mc.getRenderViewEntity().posX, mc.getRenderViewEntity().posY, mc.getRenderViewEntity().posZ);
        return f1005.isBoundingBoxInFrustum(par0.getEntityBoundingBox()) || par0.ignoreFrustumCheck;
    }

    public static Vector3f projectOn2D(float par0, float par1, float par2, int par3) {
        GL11.glGetFloat(2982, f1008);
        GL11.glGetFloat(2983, f1009);
        GL11.glGetInteger(2978, f1007);
        return GLU.gluProject(par0, par1, par2, f1008, f1009, f1007, f1006)
            ? new Vector3f(f1006.get(0) / par3, (mc.displayHeight - f1006.get(1)) / par3, f1006.get(2))
            : null;
    }

    private static boolean m902(float par0, float par1, float par2, int par3) {
        if (GLU.gluProject(par0, par1, par2, f1008, f1009, f1007, f1006)) {
            f1011.x = f1006.get(0) / par3;
            f1011.y = (mc.displayHeight - f1006.get(1)) / par3;
            f1011.z = f1006.get(2);
            return true;
        } else {
            return false;
        }
    }

    public static double[] getInterpolatedPos(Entity par0) {
        float var1 = mc.timer.renderPartialTicks;
        return new double[]{
            C42.interpolate(par0.lastTickPosX, par0.posX, var1) - mc.getRenderManager().viewerPosX,
            C42.interpolate(par0.lastTickPosY, par0.posY, var1) - mc.getRenderManager().viewerPosY,
            C42.interpolate(par0.lastTickPosZ, par0.posZ, var1) - mc.getRenderManager().viewerPosZ
        };
    }

    public static AxisAlignedBB getInterpolatedBoundingBox(Entity par0) {
        double[] var1 = getInterpolatedPos(par0);
        double var2 = par0.width / 1.5;
        return new AxisAlignedBB(
                var1[0] - var2,
                var1[1],
                var1[2] - var2,
                var1[0] + var2,
                var1[1] + par0.height + (par0.isSneaking() ? -0.3 : 0.18),
                var1[2] + var2
            )
            .expand(0.15, 0.15, 0.15);
    }

    public static Vector4f getEntityPositionsOn2D(Entity par0) {
        Vector4f var1 = new Vector4f();
        getEntityPositionsOn2D(par0, var1);
        return var1;
    }

    public static boolean getEntityPositionsOn2D(Entity par0, Vector4f par1) {
        AxisAlignedBB var2 = getInterpolatedBoundingBox(par0);
        float var3 = C368.enabled ? (float)C368.getYOffset() : 0.0F;
        float var4 = (float)var2.minX;
        float var5 = (float)var2.minY;
        float var6 = (float)var2.minZ;
        float var7 = (float)var2.maxX;
        float var8 = (float)var2.maxY - var3;
        float var9 = (float)var2.maxZ;
        f1010[0].set(var4, var5, var6);
        f1010[1].set(var4, var8, var6);
        f1010[2].set(var7, var5, var6);
        f1010[3].set(var7, var8, var6);
        f1010[4].set(var4, var5, var9);
        f1010[5].set(var4, var8, var9);
        f1010[6].set(var7, var5, var9);
        f1010[7].set(var7, var8, var9);
        GL11.glGetFloat(2982, f1008);
        GL11.glGetFloat(2983, f1009);
        GL11.glGetInteger(2978, f1007);
        int var10 = C335.getScaledResolution().getScaleFactor();
        par1.x = Float.MAX_VALUE;
        par1.y = Float.MAX_VALUE;
        par1.z = -1.0F;
        par1.w = -1.0F;
        boolean var11 = false;

        for (int var12 = 0; var12 < 8; var12++) {
            Vector3f var13 = f1010[var12];
            if (m902(var13.x, var13.y, var13.z, var10) && f1011.z >= 0.0F && f1011.z < 1.0F) {
                var11 = true;
                if (f1011.x < par1.x) {
                    par1.x = f1011.x;
                }

                if (f1011.y < par1.y) {
                    par1.y = f1011.y;
                }

                if (f1011.x > par1.z) {
                    par1.z = f1011.x;
                }

                if (f1011.y > par1.w) {
                    par1.w = f1011.y;
                }
            }
        }

        return var11;
    }
}
