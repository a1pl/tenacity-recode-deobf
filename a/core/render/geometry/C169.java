package a.core.render.geometry;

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

public class C169 implements C387 {
   private static final Frustum f971 = new Frustum();
   private static final FloatBuffer f972 = BufferUtils.createFloatBuffer(4);
   private static final IntBuffer f973 = GLAllocation.createDirectIntBuffer(16);
   private static final FloatBuffer f974 = GLAllocation.createDirectFloatBuffer(16);
   private static final FloatBuffer f975 = GLAllocation.createDirectFloatBuffer(16);
   private static final Vector3f[] f976 = new Vector3f[]{
      new Vector3f(), new Vector3f(), new Vector3f(), new Vector3f(), new Vector3f(), new Vector3f(), new Vector3f(), new Vector3f()
   };
   private static final Vector3f f977 = new Vector3f();

   public static boolean isInView(Entity var0) {
      f971.setPosition(mc.getRenderViewEntity().posX, mc.getRenderViewEntity().posY, mc.getRenderViewEntity().posZ);
      return f971.isBoundingBoxInFrustum(var0.getEntityBoundingBox()) || var0.ignoreFrustumCheck;
   }

   public static Vector3f projectOn2D(float var0, float var1, float var2, int var3) {
      GL11.glGetFloat(2982, f974);
      GL11.glGetFloat(2983, f975);
      GL11.glGetInteger(2978, f973);
      return GLU.gluProject(var0, var1, var2, f974, f975, f973, f972)
         ? new Vector3f(f972.get(0) / var3, (mc.displayHeight - f972.get(1)) / var3, f972.get(2))
         : null;
   }

   private static boolean m888(float var0, float var1, float var2, int var3) {
      if (GLU.gluProject(var0, var1, var2, f974, f975, f973, f972)) {
         f977.x = f972.get(0) / var3;
         f977.y = (mc.displayHeight - f972.get(1)) / var3;
         f977.z = f972.get(2);
         return true;
      } else {
         return false;
      }
   }

   public static double[] getInterpolatedPos(Entity var0) {
      float var1 = mc.timer.renderPartialTicks;
      return new double[]{
         C42.interpolate(var0.lastTickPosX, var0.posX, var1) - mc.getRenderManager().viewerPosX,
         C42.interpolate(var0.lastTickPosY, var0.posY, var1) - mc.getRenderManager().viewerPosY,
         C42.interpolate(var0.lastTickPosZ, var0.posZ, var1) - mc.getRenderManager().viewerPosZ
      };
   }

   public static AxisAlignedBB getInterpolatedBoundingBox(Entity var0) {
      double[] var1 = getInterpolatedPos(var0);
      double var2 = var0.width / 1.5;
      return new AxisAlignedBB(
            var1[0] - var2, var1[1], var1[2] - var2, var1[0] + var2, var1[1] + var0.height + (var0.isSneaking() ? -0.3 : 0.18), var1[2] + var2
         )
         .expand(0.15, 0.15, 0.15);
   }

   public static Vector4f getEntityPositionsOn2D(Entity var0) {
      Vector4f var1 = new Vector4f();
      getEntityPositionsOn2D(var0, var1);
      return var1;
   }

   public static boolean getEntityPositionsOn2D(Entity var0, Vector4f var1) {
      AxisAlignedBB var2 = getInterpolatedBoundingBox(var0);
      float var3 = C366.enabled ? (float)C366.getYOffset() : 0.0F;
      float var4 = (float)var2.minX;
      float var5 = (float)var2.minY;
      float var6 = (float)var2.minZ;
      float var7 = (float)var2.maxX;
      float var8 = (float)var2.maxY - var3;
      float var9 = (float)var2.maxZ;
      f976[0].set(var4, var5, var6);
      f976[1].set(var4, var8, var6);
      f976[2].set(var7, var5, var6);
      f976[3].set(var7, var8, var6);
      f976[4].set(var4, var5, var9);
      f976[5].set(var4, var8, var9);
      f976[6].set(var7, var5, var9);
      f976[7].set(var7, var8, var9);
      GL11.glGetFloat(2982, f974);
      GL11.glGetFloat(2983, f975);
      GL11.glGetInteger(2978, f973);
      int var10 = C333.getScaledResolution().getScaleFactor();
      var1.x = Float.MAX_VALUE;
      var1.y = Float.MAX_VALUE;
      var1.z = -1.0F;
      var1.w = -1.0F;
      boolean var11 = false;

      for (int var12 = 0; var12 < 8; var12++) {
         Vector3f var13 = f976[var12];
         if (m888(var13.x, var13.y, var13.z, var10) && f977.z >= 0.0F && f977.z < 1.0F) {
            var11 = true;
            if (f977.x < var1.x) {
               var1.x = f977.x;
            }

            if (f977.y < var1.y) {
               var1.y = f977.y;
            }

            if (f977.x > var1.z) {
               var1.z = f977.x;
            }

            if (f977.y > var1.w) {
               var1.w = f977.y;
            }
         }
      }

      return var11;
   }
}
