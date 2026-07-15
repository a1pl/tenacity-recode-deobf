package a.core.render.geometry;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.passive.EntityAmbientCreature;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityWaterMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.AxisAlignedBB;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GLContext;

public class C10 extends C72 {
   private static final C60 f1458 = new C60("Culling Delay", 2.0, 3.0, 1.0, 1.0);
   private static final C52 f1459 = new C52("Culling Mode", "Grouped", "Grouped", "Custom");
   private static final C60 f1460 = new C60("Culling Distance", 45.0, 150.0, 10.0, 1.0);
   private static final C60 f1461 = new C60("Mob Cull Distance", 40.0, 150.0, 10.0, 1.0);
   private static final C60 f1462 = new C60("Player Cull Distance", 45.0, 150.0, 10.0, 1.0);
   private static final C60 f1463 = new C60("Passive Cull Distance", 30.0, 150.0, 10.0, 1.0);
   private static final RenderManager f1464 = mc.getRenderManager();
   private static final ConcurrentHashMap<UUID, C10.OcclusionQuery> f1465 = new ConcurrentHashMap<>();
   private static final boolean f1466 = GLContext.getCapabilities().OpenGL33;
   public static boolean shouldPerformCulling = false;
   private int f1467;

   public C10() {
      super("Entity Culling", C16.RENDER, "Culls entities that are out of range");
      f1460.addParent(f1459, var0 -> var0.is("Grouped"));
      f1462.addParent(f1459, var0 -> var0.is("Custom"));
      f1461.addParent(f1459, var0 -> var0.is("Custom"));
      f1463.addParent(f1459, var0 -> var0.is("Custom"));
      this.addSettings(f1458, f1459, f1460, f1462, f1461, f1463);
   }

   public static boolean renderItem(Entity var0) {
      return !C359.INSTANCE.isEnabled(C10.class) ? false : shouldPerformCulling && var0.worldObj == mc.thePlayer.worldObj && m1233(var0);
   }

   @Override
   public void onRendererLivingEntityEvent(C374 var1) {
      if (!var1.isPost() && shouldPerformCulling) {
         EntityLivingBase var2 = var1.getEntity();
         boolean var10000 = var2 instanceof EntityArmorStand;
         if (var2 != mc.thePlayer && var2.worldObj == mc.thePlayer.worldObj && !var2.isInvisibleToPlayer(mc.thePlayer)) {
            if (m1233(var2)) {
               var1.cancel();
               if (!canRenderName(var2)) {
                  return;
               }

               double var4 = var1.getX();
               double var6 = var1.getY();
               double var8 = var1.getZ();
               RendererLivingEntity var10 = var1.getRenderer();
               var10.renderName(var2, var4, var6, var8);
            }

            if (var2.isInvisible() && var2 instanceof EntityPlayer) {
               var1.cancel();
            }

            if (shouldPerformCulling) {
               float var11 = var2.getDistanceToEntity(mc.thePlayer);
               String var5 = f1459.getMode();
               switch (var5) {
                  case "Grouped":
                     if (var11 > f1460.getValue()) {
                        var1.cancel();
                     }
                     break;
                  case "Custom":
                     if (var2 instanceof IMob && var11 > f1461.getValue()) {
                        var1.cancel();
                     } else if ((var2 instanceof EntityAnimal || var2 instanceof EntityAmbientCreature || var2 instanceof EntityWaterMob)
                        && var11 > f1463.getValue()) {
                        var1.cancel();
                     } else if (var2 instanceof EntityPlayer && var11 > f1462.getValue()) {
                        var1.cancel();
                     }
               }
            }
         }
      }
   }

   @Override
   public void onRenderTickEvent(C90 var1) {
      if (var1.isPre()) {
         mc.addScheduledTask(this::m1232);
      }
   }

   public static boolean canRenderName(EntityLivingBase var0) {
      EntityPlayerSP var1 = mc.thePlayer;
      if (var0 instanceof EntityPlayer && var0 != var1) {
         Team var2 = var0.getTeam();
         Team var3 = var1.getTeam();
         if (var2 != null) {
            Team.EnumVisible var4 = var2.getNameTagVisibility();
            if (var4 == Team.EnumVisible.NEVER) {
               return false;
            }

            if (var4 == Team.EnumVisible.HIDE_FOR_OTHER_TEAMS) {
               return var3 == null || var2.isSameTeam(var3);
            }

            if (var4 != Team.EnumVisible.HIDE_FOR_OWN_TEAM) {
               return true;
            }

            return var3 == null || !var2.isSameTeam(var3);
         }
      }

      return Minecraft.isGuiEnabled()
         && var0 != mc.getRenderManager().livingPlayer
         && (var0 instanceof EntityArmorStand || !var0.isInvisibleToPlayer(var1))
         && var0.riddenByEntity == null;
   }

   @Override
   public void onTickEvent(C320 var1) {
      if (!var1.isPost() && this.f1467++ >= 120) {
         this.f1467 = 0;
         WorldClient var2 = mc.theWorld;
         if (var2 != null) {
            ArrayList var3 = new ArrayList();
            HashSet var4 = new HashSet();

            for (Entity var6 : var2.loadedEntityList) {
               var4.add(var6.getUniqueID());
            }

            for (C10.OcclusionQuery var9 : f1465.values()) {
               if (!var4.contains(var9.f54)) {
                  var3.add(var9.f54);
                  if (var9.f55 != 0) {
                     GL15.glDeleteQueries(var9.f55);
                  }
               }
            }

            for (UUID var10 : var3) {
               f1465.remove(var10);
            }
         }
      }
   }

   private void m1232() {
      long var1 = 0L;
      switch (f1458.getValue().intValue() - 1) {
         case 0:
            var1 = 10L;
            break;
         case 1:
            var1 = 25L;
            break;
         case 2:
            var1 = 50L;
      }

      long var3 = TimeUnit.NANOSECONDS.toMillis(System.nanoTime());

      for (C10.OcclusionQuery var6 : f1465.values()) {
         if (var6.f55 != 0) {
            long var7 = GL15.glGetQueryObjecti(var6.f55, 34919);
            if (var7 != 0L) {
               var6.f57 = GL15.glGetQueryObjecti(var6.f55, 34918) == 0;
               GL15.glDeleteQueries(var6.f55);
               var6.f55 = 0;
            }
         }

         if (var6.f55 == 0 && var3 - var6.f58 > var1) {
            var6.f58 = var3;
            var6.f56 = true;
         }
      }
   }

   private static boolean m1233(Entity var0) {
      C10.OcclusionQuery var1 = f1465.computeIfAbsent(var0.getUniqueID(), C10.OcclusionQuery::new);
      if (var1.f56) {
         var1.f55 = m1234();
         var1.f56 = false;
         int var2 = f1466 ? '谯' : '褔';
         GL15.glBeginQuery(var2, var1.f55);
         drawSelectionBoundingBox(var0.getEntityBoundingBox().expand(0.2, 0.2, 0.2).offset(-f1464.renderPosX, -f1464.renderPosY, -f1464.renderPosZ));
         GL15.glEndQuery(var2);
      }

      return var1.f57;
   }

   public static void drawSelectionBoundingBox(AxisAlignedBB var0) {
      GlStateManager.disableAlpha();
      GlStateManager.disableCull();
      GlStateManager.depthMask(false);
      GlStateManager.colorMask(false, false, false, false);
      Tessellator var1 = Tessellator.getInstance();
      WorldRenderer var2 = var1.getWorldRenderer();
      var2.begin(8, DefaultVertexFormats.POSITION);
      var2.pos(var0.maxX, var0.maxY, var0.maxZ).endVertex();
      var2.pos(var0.maxX, var0.maxY, var0.minZ).endVertex();
      var2.pos(var0.minX, var0.maxY, var0.maxZ).endVertex();
      var2.pos(var0.minX, var0.maxY, var0.minZ).endVertex();
      var2.pos(var0.minX, var0.minY, var0.maxZ).endVertex();
      var2.pos(var0.minX, var0.minY, var0.minZ).endVertex();
      var2.pos(var0.minX, var0.maxY, var0.minZ).endVertex();
      var2.pos(var0.minX, var0.minY, var0.minZ).endVertex();
      var2.pos(var0.maxX, var0.maxY, var0.minZ).endVertex();
      var2.pos(var0.maxX, var0.minY, var0.minZ).endVertex();
      var2.pos(var0.maxX, var0.maxY, var0.maxZ).endVertex();
      var2.pos(var0.maxX, var0.minY, var0.maxZ).endVertex();
      var2.pos(var0.minX, var0.maxY, var0.maxZ).endVertex();
      var2.pos(var0.minX, var0.minY, var0.maxZ).endVertex();
      var2.pos(var0.minX, var0.minY, var0.maxZ).endVertex();
      var2.pos(var0.maxX, var0.minY, var0.maxZ).endVertex();
      var2.pos(var0.minX, var0.minY, var0.minZ).endVertex();
      var2.pos(var0.maxX, var0.minY, var0.minZ).endVertex();
      var1.draw();
      GlStateManager.depthMask(true);
      GlStateManager.colorMask(true, true, true, true);
      GlStateManager.enableAlpha();
   }

   private static int m1234() {
      try {
         return GL15.glGenQueries();
      } catch (Throwable var0) {
         return 0;
      }
   }

   static class OcclusionQuery {
      private final UUID f54;
      private int f55;
      private boolean f56 = true;
      private boolean f57;
      private long f58 = 0L;

      public OcclusionQuery(UUID var1) {
         this.f54 = var1;
      }
   }
}
