package dev.tenacity.module.impl.mods;


import dev.tenacity.event.impl.game.RenderTickEvent;
import dev.tenacity.event.impl.game.TickEvent;
import dev.tenacity.utils.client.addons.vector.Vector3d;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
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
import org.lwjglx.opengl.GLContext;

public class EntityCulling extends Module {
    private static final NumberSetting f1520 = new NumberSetting("Culling Delay", 2.0, 3.0, 1.0, 1.0);
    private static final ModeSetting f1521 = new ModeSetting("Culling Mode", "Grouped", "Grouped", "Custom");
    private static final NumberSetting f1522 = new NumberSetting("Culling Distance", 45.0, 150.0, 10.0, 1.0);
    private static final NumberSetting f1523 = new NumberSetting("Mob Cull Distance", 40.0, 150.0, 10.0, 1.0);
    private static final NumberSetting f1524 = new NumberSetting("Player Cull Distance", 45.0, 150.0, 10.0, 1.0);
    private static final NumberSetting f1525 = new NumberSetting("Passive Cull Distance", 30.0, 150.0, 10.0, 1.0);
    private static final RenderManager f1526 = mc.getRenderManager();
    private static final ConcurrentHashMap<UUID, EntityCulling.OcclusionQuery> f1527 = new ConcurrentHashMap<>();
    private static final boolean f1528 = GLContext.getCapabilities().OpenGL33;
    public static boolean shouldPerformCulling = false;
    private int f1529;

    public EntityCulling() {
        super("Entity Culling", Category.RENDER, "Culls entities that are out of range");
        f1522.addParent(f1521, par0 -> par0.is("Grouped"));
        f1524.addParent(f1521, par0 -> par0.is("Custom"));
        f1523.addParent(f1521, par0 -> par0.is("Custom"));
        f1525.addParent(f1521, par0 -> par0.is("Custom"));
        this.addSettings(f1520, f1521, f1522, f1524, f1523, f1525);
    }

    public static boolean renderItem(Entity par0) {
        return !Client.INSTANCE.isEnabled(EntityCulling.class)
            ? false
            : shouldPerformCulling && par0.worldObj == mc.thePlayer.worldObj && m1300(par0);
    }

    @Override
    public void onRendererLivingEntityEvent(Vector3d par0) {
        if (!par0.isPost() && shouldPerformCulling) {
            EntityLivingBase var2 = par0.getEntity();
            boolean var3 = var2 instanceof EntityArmorStand;
            if (var2 != mc.thePlayer
                && var2.worldObj == mc.thePlayer.worldObj
                && !var2.isInvisibleToPlayer(mc.thePlayer)) {
                if (m1300(var2)) {
                    par0.cancel();
                    if (!canRenderName(var2)) {
                        return;
                    }

                    double var4 = par0.getX();
                    double var6 = par0.getY();
                    double var8 = par0.getZ();
                    RendererLivingEntity var10 = par0.getRenderer();
                    var10.renderName(var2, var4, var6, var8);
                }

                if (var2.isInvisible() && var2 instanceof EntityPlayer) {
                    par0.cancel();
                }

                if (shouldPerformCulling) {
                    float var11 = var2.getDistanceToEntity(mc.thePlayer);
                    switch (f1521.getMode()) {
                        case "Grouped":
                            if (var11 > f1522.getValue()) {
                                par0.cancel();
                            }
                            break;
                        case "Custom":
                            if (var2 instanceof IMob && var11 > f1523.getValue()) {
                                par0.cancel();
                            } else if ((
                                    var2 instanceof EntityAnimal
                                        || var2 instanceof EntityAmbientCreature
                                        || var2 instanceof EntityWaterMob
                                )
                                && var11 > f1525.getValue()) {
                                par0.cancel();
                            } else if (var2 instanceof EntityPlayer && var11 > f1524.getValue()) {
                                par0.cancel();
                            }
                    }
                }
            }
        }
    }

    @Override
    public void onRenderTickEvent(RenderTickEvent par0) {
        if (par0.isPre()) {
            mc.addScheduledTask(this::m1299);
        }
    }

    public static boolean canRenderName(EntityLivingBase par0) {
        EntityPlayerSP var1 = mc.thePlayer;
        if (par0 instanceof EntityPlayer && par0 != var1) {
            Team var2 = par0.getTeam();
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
            && par0 != mc.getRenderManager().livingPlayer
            && (par0 instanceof EntityArmorStand || !par0.isInvisibleToPlayer(var1))
            && par0.riddenByEntity == null;
    }

    @Override
    public void onTickEvent(TickEvent par0) {
        if (!par0.isPost() && this.f1529++ >= 120) {
            this.f1529 = 0;
            WorldClient var2 = mc.theWorld;
            if (var2 != null) {
                ArrayList var3 = new ArrayList();
                HashSet var4 = new HashSet();

                for (Entity var6 : var2.loadedEntityList) {
                    var4.add(var6.getUniqueID());
                }

                for (EntityCulling.OcclusionQuery var9 : f1527.values()) {
                    if (!var4.contains(var9.f53)) {
                        var3.add(var9.f53);
                        if (var9.f54 != 0) {
                            GL15.glDeleteQueries(var9.f54);
                        }
                    }
                }

                for (UUID var10 : var3) {
                    f1527.remove(var10);
                }
            }
        }
    }

    private void m1299() {
        long var1 = 0L;
        switch (f1520.getValue().intValue() - 1) {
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

        for (EntityCulling.OcclusionQuery var6 : f1527.values()) {
            if (var6.f54 != 0) {
                long var7 = GL15.glGetQueryObjecti(var6.f54, 34919);
                if (var7 != 0L) {
                    var6.f56 = GL15.glGetQueryObjecti(var6.f54, 34918) == 0;
                    GL15.glDeleteQueries(var6.f54);
                    var6.f54 = 0;
                }
            }

            if (var6.f54 == 0 && var3 - var6.f57 > var1) {
                var6.f57 = var3;
                var6.f55 = true;
            }
        }
    }

    private static boolean m1300(Entity par0) {
        EntityCulling.OcclusionQuery var1 = f1527.computeIfAbsent(par0.getUniqueID(), EntityCulling.OcclusionQuery::new);
        if (var1.f55) {
            var1.f54 = m1301();
            var1.f55 = false;
            int var2 = f1528 ? 35887 : 35092;
            GL15.glBeginQuery(var2, var1.f54);
            drawSelectionBoundingBox(
                par0.getEntityBoundingBox()
                    .expand(0.2, 0.2, 0.2)
                    .offset(-f1526.renderPosX, -f1526.renderPosY, -f1526.renderPosZ)
            );
            GL15.glEndQuery(var2);
        }

        return var1.f56;
    }

    public static void drawSelectionBoundingBox(AxisAlignedBB par0) {
        GlStateManager.disableAlpha();
        GlStateManager.disableCull();
        GlStateManager.depthMask(false);
        GlStateManager.colorMask(false, false, false, false);
        Tessellator var1 = Tessellator.getInstance();
        WorldRenderer var2 = var1.getWorldRenderer();
        var2.begin(8, DefaultVertexFormats.POSITION);
        var2.pos(par0.maxX, par0.maxY, par0.maxZ).endVertex();
        var2.pos(par0.maxX, par0.maxY, par0.minZ).endVertex();
        var2.pos(par0.minX, par0.maxY, par0.maxZ).endVertex();
        var2.pos(par0.minX, par0.maxY, par0.minZ).endVertex();
        var2.pos(par0.minX, par0.minY, par0.maxZ).endVertex();
        var2.pos(par0.minX, par0.minY, par0.minZ).endVertex();
        var2.pos(par0.minX, par0.maxY, par0.minZ).endVertex();
        var2.pos(par0.minX, par0.minY, par0.minZ).endVertex();
        var2.pos(par0.maxX, par0.maxY, par0.minZ).endVertex();
        var2.pos(par0.maxX, par0.minY, par0.minZ).endVertex();
        var2.pos(par0.maxX, par0.maxY, par0.maxZ).endVertex();
        var2.pos(par0.maxX, par0.minY, par0.maxZ).endVertex();
        var2.pos(par0.minX, par0.maxY, par0.maxZ).endVertex();
        var2.pos(par0.minX, par0.minY, par0.maxZ).endVertex();
        var2.pos(par0.minX, par0.minY, par0.maxZ).endVertex();
        var2.pos(par0.maxX, par0.minY, par0.maxZ).endVertex();
        var2.pos(par0.minX, par0.minY, par0.minZ).endVertex();
        var2.pos(par0.maxX, par0.minY, par0.minZ).endVertex();
        var1.draw();
        GlStateManager.depthMask(true);
        GlStateManager.colorMask(true, true, true, true);
        GlStateManager.enableAlpha();
    }

    private static int m1301() {
        try {
            return GL15.glGenQueries();
        } catch (Throwable var1) {
            return 0;
        }
    }

    static class OcclusionQuery {
        private final UUID f53;
        private int f54;
        private boolean f55 = true;
        private boolean f56;
        private long f57 = 0L;

        public OcclusionQuery(UUID par0) {
            this.f53 = par0;
        }
    }
}
