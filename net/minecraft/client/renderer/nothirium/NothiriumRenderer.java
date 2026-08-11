package net.minecraft.client.renderer.nothirium;

import java.util.Collections;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.nothirium.engine.NothiriumEngine;
import net.minecraft.client.renderer.nothirium.engine.NothiriumVisibleSection;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.entity.Entity;
import net.minecraft.src.Config;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumWorldBlockLayer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjglx.opengl.ContextCapabilities;
import org.lwjglx.opengl.GLContext;

public final class NothiriumRenderer {
    private static final Logger LOGGER = LogManager.getLogger();
    public static final String RENDERER_NAME = "Nothirium";
    public static final String LEGACY_RENDERER_NAME = "legacy_optifine";
    public static final String BACKEND_AUTO = "auto";
    public static final String BACKEND_GL43 = "gl43";
    public static final String BACKEND_GL42 = "gl42";
    public static final String BACKEND_GL20 = "gl20";
    public static final String BACKEND_GL15 = "gl15";
    private static final int[] RENDERED_SECTIONS = new int[EnumWorldBlockLayer.values().length];
    private static int frame;
    private static double cameraX;
    private static double cameraY;
    private static double cameraZ;
    private static ICamera frustum;
    private static volatile TerrainRendererMode requestedMode = TerrainRendererMode.LEGACY_OPTIFINE;
    private static TerrainRendererMode activeMode = TerrainRendererMode.LEGACY_OPTIFINE;
    private static volatile boolean transitionPending;
    private static boolean transitioning;
    private static long rendererEpoch;
    private static NothiriumEngine engine;

    private NothiriumRenderer() {
    }

    public static boolean isEnabled(GameSettings par0) {
        return activeMode == TerrainRendererMode.NOTHIRIUM;
    }

    public static void requestMode(TerrainRendererMode par0) {
        if (par0 == null) {
            par0 = TerrainRendererMode.LEGACY_OPTIFINE;
        }

        requestedMode = par0;
        transitionPending = activeMode != requestedMode;
    }

    public static void applyPendingSwitch(Minecraft par0) {
        if (transitionPending && !transitioning && par0 != null && par0.renderGlobal != null) {
            TerrainRendererMode var1 = requestedMode;
            transitionPending = false;
            transitioning = true;

            try {
                rendererEpoch++;
                activeMode = var1;
                if (par0.gameSettings != null) {
                    par0.gameSettings.ofChunkRenderer = var1.getDisplayName();
                    par0.gameSettings.ofNothiriumBackend = "auto";
                }

                par0.renderGlobal.loadRenderers();
                LOGGER.info("Terrain renderer switched to {} (epoch {})", var1.getDisplayName(), rendererEpoch);
            } catch (Throwable var6) {
                LOGGER.error("Failed to switch terrain renderer to {}, falling back to legacy OptiFine", var1, var6);
                requestedMode = TerrainRendererMode.LEGACY_OPTIFINE;
                activeMode = TerrainRendererMode.LEGACY_OPTIFINE;
                rendererEpoch++;
                if (par0.gameSettings != null) {
                    par0.gameSettings.ofChunkRenderer = "legacy_optifine";
                }

                par0.renderGlobal.loadRenderers();
            } finally {
                transitioning = false;
            }
        }
    }

    public static TerrainRendererMode getRequestedMode() {
        return requestedMode;
    }

    public static TerrainRendererMode getActiveMode() {
        return activeMode;
    }

    public static boolean isTransitioning() {
        return transitioning;
    }

    public static long getRendererEpoch() {
        return rendererEpoch;
    }

    public static String getRendererName(GameSettings par0) {
        return isEnabled(par0) ? "Nothirium" : "legacy_optifine";
    }

    public static String getActiveBackend(GameSettings par0) {
        if (!isEnabled(par0)) {
            return "legacy_optifine";
        } else if (engine != null) {
            return engine.getBackendType().getDisplayName();
        } else {
            String var1 = par0 == null ? "auto" : normalizeBackend(par0.ofNothiriumBackend);
            if (Config.isShaders()) {
                return "gl15";
            } else if (!"auto".equals(var1) && isBackendSupported(var1)) {
                return var1;
            } else {
                ContextCapabilities var2 = GLContext.getCapabilities();
                if (var2.OpenGL43) {
                    return "gl43";
                } else if (var2.OpenGL42) {
                    return "gl42";
                } else {
                    return var2.OpenGL20 ? "gl20" : "gl15";
                }
            }
        }
    }

    public static String getDebugLine(Minecraft par0) {
        GameSettings var1 = par0 == null ? null : par0.gameSettings;
        String var2 = transitionPending ? ", requested " + requestedMode.getDisplayName() : "";
        return "Renderer: "
            + getRendererName(var1)
            + " ("
            + getActiveBackend(var1)
            + var2
            + ", epoch "
            + rendererEpoch
            + ")";
    }

    public static String getRenderedSectionsLine() {
        return "Nothirium sections: Solid "
            + RENDERED_SECTIONS[EnumWorldBlockLayer.SOLID.ordinal()]
            + ", Cutout "
            + RENDERED_SECTIONS[EnumWorldBlockLayer.CUTOUT.ordinal()]
            + ", Cutout Mipped "
            + RENDERED_SECTIONS[EnumWorldBlockLayer.CUTOUT_MIPPED.ordinal()]
            + ", Translucent "
            + RENDERED_SECTIONS[EnumWorldBlockLayer.TRANSLUCENT.ordinal()];
    }

    public static void recordRenderedSections(EnumWorldBlockLayer par0, int par1) {
        RENDERED_SECTIONS[par0.ordinal()] = par1;
    }

    public static void updateFrame(Entity par0, double par1, ICamera par2, int par3) {
        frame = par3;
        cameraX = par0.lastTickPosX + (par0.posX - par0.lastTickPosX) * par1;
        cameraY = par0.lastTickPosY + (par0.posY - par0.lastTickPosY) * par1;
        cameraZ = par0.lastTickPosZ + (par0.posZ - par0.lastTickPosZ) * par1;
        frustum = par3;
    }

    public static int getFrame() {
        return frame;
    }

    public static double getCameraX() {
        return cameraX;
    }

    public static double getCameraY() {
        return cameraY;
    }

    public static double getCameraZ() {
        return cameraZ;
    }

    public static ICamera getFrustum() {
        return frustum;
    }

    public static boolean useIndirectChunkDraw() {
        Minecraft var0 = Minecraft.getMinecraft();
        return var0 != null && "gl43".equals(getActiveBackend(var0.gameSettings));
    }

    public static void reload(RenderGlobal par0, WorldClient par1, int par2) {
        dispose();
        if (par1 != null) {
            engine = new NothiriumEngine(par0, par1, par2);
        }
    }

    public static void dispose() {
        if (engine != null) {
            engine.dispose();
            engine = null;
        }

        for (int var0 = 0; var0 < RENDERED_SECTIONS.length; var0++) {
            RENDERED_SECTIONS[var0] = 0;
        }
    }

    public static void setupTerrain(Entity par0, ICamera par1, int par2) {
        try {
            requireEngine().setup(par0, par1, par2);
        } catch (RuntimeException var4) {
            scheduleLegacyFallback("terrain setup", var4);
        }
    }

    public static int renderBlockLayer(EnumWorldBlockLayer par0) {
        try {
            int var1 = requireEngine().render(par0);
            recordRenderedSections(par0, var1);
            return var1;
        } catch (RuntimeException var2) {
            scheduleLegacyFallback("layer " + par0, var2);
            return 0;
        }
    }

    public static boolean updateChunks(long par0) {
        try {
            return requireEngine().update(par0);
        } catch (RuntimeException var3) {
            scheduleLegacyFallback("chunk upload", var3);
            return false;
        }
    }

    public static void markBlocksForUpdate(int par0, int par1, int par2, int par3, int par4, int par5) {
        if (engine != null) {
            engine.markDirty(par0, par1, par2, par3, par4, par5);
        }
    }

    public static List<NothiriumVisibleSection> getVisibleSections() {
        return engine == null ? Collections.emptyList() : engine.getVisibleSections();
    }

    public static List<TileEntity> getTileEntities(NothiriumVisibleSection par0) {
        return engine == null ? Collections.emptyList() : engine.getTileEntities(par0);
    }

    public static boolean hasNoChunkUpdates() {
        return engine == null || engine.isIdle();
    }

    public static int getManagedSectionCount() {
        return engine == null ? 0 : engine.getManagedSectionCount();
    }

    public static int getVisibleSectionCount() {
        return engine == null ? 0 : engine.getVisibleSectionCount();
    }

    public static String getEngineDebugInfo() {
        return engine == null ? "inactive" : engine.getDebugInfo();
    }

    private static NothiriumEngine requireEngine() {
        if (engine == null) {
            throw new IllegalStateException("Nothirium renderer is active without an engine");
        } else {
            return engine;
        }
    }

    private static void scheduleLegacyFallback(String par0, RuntimeException par1) {
        LOGGER.error("Nothirium failed during {}; scheduling Legacy OptiFine fallback", par0, par1);
        requestedMode = TerrainRendererMode.LEGACY_OPTIFINE;
        transitionPending = activeMode != requestedMode;
    }

    private static String normalizeBackend(String par0) {
        if (par0 == null) {
            return "auto";
        }

        String var1 = par0.trim().toLowerCase();
        return var1.length() == 0 ? "auto" : var1;
    }

    private static boolean isBackendSupported(String par0) {
        ContextCapabilities var1 = GLContext.getCapabilities();
        if ("gl43".equals(par0)) {
            return var1.OpenGL43;
        } else if ("gl42".equals(par0)) {
            return var1.OpenGL42;
        } else {
            return "gl20".equals(par0) ? var1.OpenGL20 : "gl15".equals(par0);
        }
    }
}
