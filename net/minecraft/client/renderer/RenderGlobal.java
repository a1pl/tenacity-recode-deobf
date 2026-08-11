package net.minecraft.client.renderer;

import dev.tenacity.utils.misc.Fixes;
import dev.tenacity.module.impl.movement.Flight;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Callable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockEnderChest;
import net.minecraft.block.BlockSign;
import net.minecraft.block.BlockSkull;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.chunk.ChunkRenderDispatcher;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.chunk.IRenderChunkFactory;
import net.minecraft.client.renderer.chunk.ListChunkFactory;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.client.renderer.chunk.VboChunkFactory;
import net.minecraft.client.renderer.chunk.VisGraph;
import net.minecraft.client.renderer.culling.ClippingHelper;
import net.minecraft.client.renderer.culling.ClippingHelperImpl;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.nothirium.NothiriumRenderer;
import net.minecraft.client.renderer.nothirium.engine.NothiriumVisibleSection;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.tileentity.RenderItemFrame;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySignRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.client.shader.ShaderGroup;
import net.minecraft.client.shader.ShaderLinkHelper;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityWitherSkull;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemDye;
import net.minecraft.item.ItemRecord;
import net.minecraft.src.Config;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ClassInheritanceMultiMap;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.LongHashMap;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Matrix4f;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.util.Vector3d;
import net.minecraft.world.IWorldAccess;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IChunkProvider;
import net.optifine.CustomColors;
import net.optifine.CustomSky;
import net.optifine.DynamicLights;
import net.optifine.Lagometer;
import net.optifine.RandomEntities;
import net.optifine.SmartAnimations;
import net.optifine.model.BlockModelUtils;
import net.optifine.reflect.Reflector;
import net.optifine.render.ChunkVisibility;
import net.optifine.render.CloudRenderer;
import net.optifine.render.RenderEnv;
import net.optifine.shaders.Shaders;
import net.optifine.shaders.ShadersRender;
import net.optifine.shaders.ShadowUtils;
import net.optifine.shaders.gui.GuiShaderOptions;
import net.optifine.util.ChunkUtils;
import net.optifine.util.RenderChunkUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjglx.input.Keyboard;
import org.lwjgl.opengl.GL11;
import org.lwjglx.util.vector.Vector3f;
import org.lwjglx.util.vector.Vector4f;

public class RenderGlobal implements IWorldAccess, IResourceManagerReloadListener {
    private static final Logger logger = LogManager.getLogger();
    private static final ResourceLocation locationMoonPhasesPng = new ResourceLocation(
        "textures/environment/moon_phases.png"
    );
    private static final ResourceLocation locationSunPng = new ResourceLocation("textures/environment/sun.png");
    private static final ResourceLocation locationCloudsPng = new ResourceLocation("textures/environment/clouds.png");
    private static final ResourceLocation locationEndSkyPng = new ResourceLocation("textures/environment/end_sky.png");
    private static final ResourceLocation locationForcefieldPng = new ResourceLocation("textures/misc/forcefield.png");
    public final Minecraft mc;
    private final TextureManager renderEngine;
    private final RenderManager renderManager;
    private WorldClient theWorld;
    private Set<RenderChunk> chunksToUpdate = Sets.newLinkedHashSet();
    private List<RenderGlobal.ContainerLocalRenderInformation> renderInfos = Lists.newArrayListWithCapacity(69696);
    private final Set<TileEntity> setTileEntities = Sets.newHashSet();
    private ViewFrustum viewFrustum;
    private int starGLCallList = -1;
    private int glSkyList = -1;
    private int glSkyList2 = -1;
    private VertexFormat vertexBufferFormat;
    private VertexBuffer starVBO;
    private VertexBuffer skyVBO;
    private VertexBuffer sky2VBO;
    private int cloudTickCounter;
    public final Map<Integer, DestroyBlockProgress> damagedBlocks = Maps.newHashMap();
    private final Map<BlockPos, ISound> mapSoundPositions = Maps.newHashMap();
    private final TextureAtlasSprite[] destroyBlockIcons = new TextureAtlasSprite[10];
    private Framebuffer entityOutlineFramebuffer;
    private ShaderGroup entityOutlineShader;
    private double frustumUpdatePosX = Double.MIN_VALUE;
    private double frustumUpdatePosY = Double.MIN_VALUE;
    private double frustumUpdatePosZ = Double.MIN_VALUE;
    private int frustumUpdatePosChunkX = Integer.MIN_VALUE;
    private int frustumUpdatePosChunkY = Integer.MIN_VALUE;
    private int frustumUpdatePosChunkZ = Integer.MIN_VALUE;
    private double lastViewEntityX = Double.MIN_VALUE;
    private double lastViewEntityY = Double.MIN_VALUE;
    private double lastViewEntityZ = Double.MIN_VALUE;
    private double lastViewEntityPitch = Double.MIN_VALUE;
    private double lastViewEntityYaw = Double.MIN_VALUE;
    private ChunkRenderDispatcher renderDispatcher = new ChunkRenderDispatcher();
    private ChunkRenderContainer renderContainer;
    private int renderDistanceChunks = -1;
    private int renderEntitiesStartupCounter = 2;
    private int countEntitiesTotal;
    private int countEntitiesRendered;
    private int countEntitiesHidden;
    private boolean debugFixTerrainFrustum = false;
    private ClippingHelper debugFixedClippingHelper;
    private final Vector4f[] debugTerrainMatrix = new Vector4f[8];
    private final Vector3d debugTerrainFrustumPosition = new Vector3d();
    private boolean vboEnabled = false;
    IRenderChunkFactory renderChunkFactory;
    private double prevRenderSortX;
    private double prevRenderSortY;
    private double prevRenderSortZ;
    public boolean displayListEntitiesDirty = true;
    private CloudRenderer cloudRenderer;
    public Entity renderedEntity;
    public Set chunksToResortTransparency = new LinkedHashSet();
    public Set chunksToUpdateForced = new LinkedHashSet();
    private Deque visibilityDeque = new ArrayDeque();
    private List renderInfosEntities = new ArrayList(1024);
    private List renderInfosTileEntities = new ArrayList(1024);
    private List renderInfosNormal = new ArrayList(1024);
    private List renderInfosEntitiesNormal = new ArrayList(1024);
    private List renderInfosTileEntitiesNormal = new ArrayList(1024);
    private List renderInfosShadow = new ArrayList(1024);
    private List renderInfosEntitiesShadow = new ArrayList(1024);
    private List renderInfosTileEntitiesShadow = new ArrayList(1024);
    private int renderDistance = 0;
    private int renderDistanceSq = 0;
    private static final Set SET_ALL_FACINGS = Collections.unmodifiableSet(
        new HashSet<>(Arrays.asList(EnumFacing.VALUES))
    );
    private int countTileEntitiesRendered;
    private IChunkProvider worldChunkProvider = null;
    private LongHashMap worldChunkProviderMap = null;
    private int countLoadedChunksPrev = 0;
    private RenderEnv renderEnv = new RenderEnv(Blocks.air.getDefaultState(), new BlockPos(0, 0, 0));
    public boolean renderOverlayDamaged = false;
    public boolean renderOverlayEyes = false;
    private boolean firstWorldLoad = false;
    private static int renderEntitiesCounter = 0;

    public RenderGlobal(Minecraft par0) {
        this.cloudRenderer = new CloudRenderer(par0);
        this.mc = par0;
        this.renderManager = par0.getRenderManager();
        this.renderEngine = par0.getTextureManager();
        this.renderEngine.bindTexture(locationForcefieldPng);
        GL11.glTexParameteri(3553, 10242, 10497);
        GL11.glTexParameteri(3553, 10243, 10497);
        GlStateManager.bindTexture(0);
        this.updateDestroyBlockIcons();
        this.vboEnabled = OpenGlHelper.useVbo();
        if (this.vboEnabled) {
            this.renderContainer = new VboRenderList();
            this.renderChunkFactory = new VboChunkFactory();
        } else {
            this.renderContainer = new RenderList();
            this.renderChunkFactory = new ListChunkFactory();
        }

        this.vertexBufferFormat = new VertexFormat();
        this.vertexBufferFormat
            .addElement(
                new VertexFormatElement(
                    0, VertexFormatElement.EnumType.FLOAT, VertexFormatElement.EnumUsage.POSITION, 3
                )
            );
        this.generateStars();
        this.generateSky();
        this.generateSky2();
    }

    @Override
    public void onResourceManagerReload(IResourceManager par0) {
        this.updateDestroyBlockIcons();
    }

    private void updateDestroyBlockIcons() {
        TextureMap var1 = this.mc.getTextureMapBlocks();

        for (int var2 = 0; var2 < this.destroyBlockIcons.length; var2++) {
            this.destroyBlockIcons[var2] = var1.getAtlasSprite("minecraft:blocks/destroy_stage_" + var2);
        }
    }

    public void makeEntityOutlineShader() {
        if (OpenGlHelper.shadersSupported) {
            if (ShaderLinkHelper.getStaticShaderLinkHelper() == null) {
                ShaderLinkHelper.setNewStaticShaderLinkHelper();
            }

            ResourceLocation var1 = new ResourceLocation("shaders/post/entity_outline.json");

            try {
                this.entityOutlineShader = new ShaderGroup(
                    this.mc.getTextureManager(), this.mc.getResourceManager(), this.mc.getFramebuffer(), var1
                );
                this.entityOutlineShader.createBindFramebuffers(this.mc.displayWidth, this.mc.displayHeight);
                this.entityOutlineFramebuffer = this.entityOutlineShader.getFramebufferRaw("final");
            } catch (IOException var3) {
                logger.warn("Failed to load shader: " + var1, var3);
                this.entityOutlineShader = null;
                this.entityOutlineFramebuffer = null;
            } catch (JsonSyntaxException var4) {
                logger.warn("Failed to load shader: " + var1, var4);
                this.entityOutlineShader = null;
                this.entityOutlineFramebuffer = null;
            }
        } else {
            this.entityOutlineShader = null;
            this.entityOutlineFramebuffer = null;
        }
    }

    public void renderEntityOutlineFramebuffer() {
        if (this.isRenderEntityOutlines()) {
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 0, 1);
            this.entityOutlineFramebuffer.framebufferRenderExt(this.mc.displayWidth, this.mc.displayHeight, false);
            GlStateManager.disableBlend();
        }
    }

    protected boolean isRenderEntityOutlines() {
        return !Config.isShaders()
            && !Config.isAntialiasing()
            && this.entityOutlineFramebuffer != null
            && this.entityOutlineShader != null
            && this.mc.thePlayer != null
            && this.mc.thePlayer.isSpectator()
            && this.mc.gameSettings.keyBindSpectatorOutlines.isKeyDown();
    }

    private void generateSky2() {
        Tessellator var1 = Tessellator.getInstance();
        WorldRenderer var2 = var1.getWorldRenderer();
        if (this.sky2VBO != null) {
            this.sky2VBO.deleteGlBuffers();
        }

        if (this.glSkyList2 >= 0) {
            GLAllocation.deleteDisplayLists(this.glSkyList2);
            this.glSkyList2 = -1;
        }

        if (this.vboEnabled) {
            this.sky2VBO = new VertexBuffer(this.vertexBufferFormat);
            this.renderSky(var2, -16.0F, true);
            var2.finishDrawing();
            var2.reset();
            this.sky2VBO.bufferData(var2.getByteBuffer());
        } else {
            this.glSkyList2 = GLAllocation.generateDisplayLists(1);
            GL11.glNewList(this.glSkyList2, 4864);
            this.renderSky(var2, -16.0F, true);
            var1.draw();
            GL11.glEndList();
        }
    }

    private void generateSky() {
        Tessellator var1 = Tessellator.getInstance();
        WorldRenderer var2 = var1.getWorldRenderer();
        if (this.skyVBO != null) {
            this.skyVBO.deleteGlBuffers();
        }

        if (this.glSkyList >= 0) {
            GLAllocation.deleteDisplayLists(this.glSkyList);
            this.glSkyList = -1;
        }

        if (this.vboEnabled) {
            this.skyVBO = new VertexBuffer(this.vertexBufferFormat);
            this.renderSky(var2, 16.0F, false);
            var2.finishDrawing();
            var2.reset();
            this.skyVBO.bufferData(var2.getByteBuffer());
        } else {
            this.glSkyList = GLAllocation.generateDisplayLists(1);
            GL11.glNewList(this.glSkyList, 4864);
            this.renderSky(var2, 16.0F, false);
            var1.draw();
            GL11.glEndList();
        }
    }

    private void renderSky(WorldRenderer par0, float par1, boolean par2) {
        byte var4 = 64;
        byte var5 = 6;
        par0.begin(7, DefaultVertexFormats.POSITION);
        int var6 = (this.renderDistance / 64 + 1) * 64 + 64;

        for (int var7 = -var6; var7 <= var6; var7 += 64) {
            for (int var8 = -var6; var8 <= var6; var8 += 64) {
                float var9 = var7;
                float var10 = var7 + 64;
                if (par2) {
                    var10 = var7;
                    var9 = var7 + 64;
                }

                par0.pos(var9, par1, var8).endVertex();
                par0.pos(var10, par1, var8).endVertex();
                par0.pos(var10, par1, var8 + 64).endVertex();
                par0.pos(var9, par1, var8 + 64).endVertex();
            }
        }
    }

    private void generateStars() {
        Tessellator var1 = Tessellator.getInstance();
        WorldRenderer var2 = var1.getWorldRenderer();
        if (this.starVBO != null) {
            this.starVBO.deleteGlBuffers();
        }

        if (this.starGLCallList >= 0) {
            GLAllocation.deleteDisplayLists(this.starGLCallList);
            this.starGLCallList = -1;
        }

        if (this.vboEnabled) {
            this.starVBO = new VertexBuffer(this.vertexBufferFormat);
            this.renderStars(var2);
            var2.finishDrawing();
            var2.reset();
            this.starVBO.bufferData(var2.getByteBuffer());
        } else {
            this.starGLCallList = GLAllocation.generateDisplayLists(1);
            GlStateManager.pushMatrix();
            GL11.glNewList(this.starGLCallList, 4864);
            this.renderStars(var2);
            var1.draw();
            GL11.glEndList();
            GlStateManager.popMatrix();
        }
    }

    private void renderStars(WorldRenderer par0) {
        Random var2 = new Random(10842L);
        par0.begin(7, DefaultVertexFormats.POSITION);

        for (int var3 = 0; var3 < 1500; var3++) {
            double var4 = var2.nextFloat() * 2.0F - 1.0F;
            double var6 = var2.nextFloat() * 2.0F - 1.0F;
            double var8 = var2.nextFloat() * 2.0F - 1.0F;
            double var10 = 0.15F + var2.nextFloat() * 0.1F;
            double var12 = var4 * var4 + var6 * var6 + var8 * var8;
            if (var12 < 1.0 && var12 > 0.01) {
                var12 = 1.0 / Math.sqrt(var12);
                var4 *= var12;
                var6 *= var12;
                var8 *= var12;
                double var14 = var4 * 100.0;
                double var16 = var6 * 100.0;
                double var18 = var8 * 100.0;
                double var20 = Math.atan2(var4, var8);
                double var22 = Math.sin(var20);
                double var24 = Math.cos(var20);
                double var26 = Math.atan2(Math.sqrt(var4 * var4 + var8 * var8), var6);
                double var28 = Math.sin(var26);
                double var30 = Math.cos(var26);
                double var32 = var2.nextDouble() * Math.PI * 2.0;
                double var34 = Math.sin(var32);
                double var36 = Math.cos(var32);

                for (int var38 = 0; var38 < 4; var38++) {
                    double var39 = 0.0;
                    double var41 = ((var38 & 2) - 1) * var10;
                    double var43 = ((var38 + 1 & 2) - 1) * var10;
                    double var45 = 0.0;
                    double var47 = var41 * var36 - var43 * var34;
                    double var49 = var43 * var36 + var41 * var34;
                    double var51 = var47 * var28 + 0.0 * var30;
                    double var53 = 0.0 * var28 - var47 * var30;
                    double var55 = var53 * var22 - var49 * var24;
                    double var57 = var49 * var22 + var53 * var24;
                    par0.pos(var14 + var55, var16 + var51, var18 + var57).endVertex();
                }
            }
        }
    }

    public void setWorldAndLoadRenderers(WorldClient par0) {
        NothiriumRenderer.dispose();
        if (this.theWorld != null) {
            this.theWorld.removeWorldAccess(this);
        }

        this.frustumUpdatePosX = Double.MIN_VALUE;
        this.frustumUpdatePosY = Double.MIN_VALUE;
        this.frustumUpdatePosZ = Double.MIN_VALUE;
        this.frustumUpdatePosChunkX = Integer.MIN_VALUE;
        this.frustumUpdatePosChunkY = Integer.MIN_VALUE;
        this.frustumUpdatePosChunkZ = Integer.MIN_VALUE;
        this.renderManager.set(par0);
        this.theWorld = par0;
        if (Config.isDynamicLights()) {
            DynamicLights.clear();
        }

        ChunkVisibility.reset();
        this.worldChunkProvider = null;
        this.worldChunkProviderMap = null;
        this.renderEnv.reset((IBlockState)null, (BlockPos)null);
        Shaders.checkWorldChanged(this.theWorld);
        if (par0 != null) {
            par0.addWorldAccess(this);
            this.loadRenderers();
        } else {
            this.chunksToUpdate.clear();
            this.clearRenderInfos();
            if (this.viewFrustum != null) {
                this.viewFrustum.deleteGlResources();
            }

            this.viewFrustum = null;
        }
    }

    public void loadRenderers() {
        if (this.theWorld != null) {
            this.displayListEntitiesDirty = true;
            Blocks.leaves.setGraphicsLevel(Config.isTreesFancy());
            Blocks.leaves2.setGraphicsLevel(Config.isTreesFancy());
            BlockModelRenderer.updateAoLightValue();
            if (Config.isDynamicLights()) {
                DynamicLights.clear();
            }

            SmartAnimations.update();
            this.renderDistanceChunks = this.mc.gameSettings.renderDistanceChunks;
            this.renderDistance = this.renderDistanceChunks * 16;
            this.renderDistanceSq = this.renderDistance * this.renderDistance;
            boolean var1 = this.vboEnabled;
            this.vboEnabled = OpenGlHelper.useVbo();
            if (var1 && !this.vboEnabled) {
                this.renderContainer = new RenderList();
                this.renderChunkFactory = new ListChunkFactory();
            } else if (!var1 && this.vboEnabled) {
                this.renderContainer = new VboRenderList();
                this.renderChunkFactory = new VboChunkFactory();
            }

            this.generateStars();
            this.generateSky();
            this.generateSky2();
            if (this.viewFrustum != null) {
                this.viewFrustum.deleteGlResources();
            }

            this.stopChunkUpdates();
            synchronized (this.setTileEntities) {
                this.setTileEntities.clear();
            }

            if (NothiriumRenderer.isEnabled(this.mc.gameSettings)) {
                if (this.renderDispatcher != null) {
                    this.renderDispatcher.shutdown();
                    this.renderDispatcher = null;
                }

                this.viewFrustum = null;
                NothiriumRenderer.reload(this, this.theWorld, this.mc.gameSettings.renderDistanceChunks);
            } else {
                NothiriumRenderer.dispose();
                if (this.renderDispatcher == null) {
                    this.renderDispatcher = new ChunkRenderDispatcher();
                }

                this.viewFrustum = new ViewFrustum(
                    this.theWorld, this.mc.gameSettings.renderDistanceChunks, this, this.renderChunkFactory
                );
                Entity var5 = this.mc.getRenderViewEntity();
                if (var5 != null) {
                    this.viewFrustum.updateChunkPositions(var5.posX, var5.posZ);
                }
            }

            this.renderEntitiesStartupCounter = 2;
        }

        if (this.mc.thePlayer == null) {
            this.firstWorldLoad = true;
        }
    }

    protected void stopChunkUpdates() {
        this.chunksToUpdate.clear();
        if (this.renderDispatcher != null) {
            this.renderDispatcher.stopChunkUpdates();
        }
    }

    public void createBindEntityOutlineFbs(int par0, int par1) {
        if (OpenGlHelper.shadersSupported && this.entityOutlineShader != null) {
            this.entityOutlineShader.createBindFramebuffers(par0, par1);
        }
    }

    public void renderEntities(Entity par0, ICamera par1, float par2) {
        byte var4 = 0;
        if (this.renderEntitiesStartupCounter > 0) {
            if (var4 > 0) {
                return;
            }

            this.renderEntitiesStartupCounter--;
        } else {
            double var5 = par0.prevPosX + (par0.posX - par0.prevPosX) * par2;
            double var7 = par0.prevPosY + (par0.posY - par0.prevPosY) * par2;
            double var9 = par0.prevPosZ + (par0.posZ - par0.prevPosZ) * par2;
            this.theWorld.theProfiler.startSection("prepare");
            TileEntityRendererDispatcher.instance
                .cacheActiveRenderInfo(
                    this.theWorld,
                    this.mc.getTextureManager(),
                    this.mc.fontRendererObj,
                    this.mc.getRenderViewEntity(),
                    par2
                );
            this.renderManager
                .cacheActiveRenderInfo(
                    this.theWorld,
                    this.mc.fontRendererObj,
                    this.mc.getRenderViewEntity(),
                    this.mc.pointedEntity,
                    this.mc.gameSettings,
                    par2
                );
            renderEntitiesCounter++;
            if (var4 == 0) {
                this.countEntitiesTotal = 0;
                this.countEntitiesRendered = 0;
                this.countEntitiesHidden = 0;
                this.countTileEntitiesRendered = 0;
            }

            Entity var11 = this.mc.getRenderViewEntity();
            double var12 = var11.lastTickPosX + (var11.posX - var11.lastTickPosX) * par2;
            double var14 = var11.lastTickPosY + (var11.posY - var11.lastTickPosY) * par2;
            double var16 = var11.lastTickPosZ + (var11.posZ - var11.lastTickPosZ) * par2;
            TileEntityRendererDispatcher.staticPlayerX = var12;
            TileEntityRendererDispatcher.staticPlayerY = var14;
            TileEntityRendererDispatcher.staticPlayerZ = var16;
            this.renderManager.setRenderPosition(var12, var14, var16);
            this.mc.entityRenderer.enableLightmap();
            this.theWorld.theProfiler.endStartSection("global");
            List var18 = this.theWorld.getLoadedEntityList();
            if (var4 == 0) {
                this.countEntitiesTotal = var18.size();
            }

            if (Config.isFogOff() && this.mc.entityRenderer.fogStandard) {
                GlStateManager.disableFog();
            }

            for (int var19 = 0; var19 < this.theWorld.weatherEffects.size(); var19++) {
                Entity var20 = this.theWorld.weatherEffects.get(var19);
                this.countEntitiesRendered++;
                if (var20.isInRangeToRender3d(var5, var7, var9)) {
                    this.renderManager.renderEntitySimple(var20, par2);
                }
            }

            if (this.isRenderEntityOutlines()) {
                GlStateManager.depthFunc(519);
                GlStateManager.disableFog();
                this.entityOutlineFramebuffer.framebufferClear();
                this.entityOutlineFramebuffer.bindFramebuffer(false);
                this.theWorld.theProfiler.endStartSection("entityOutlines");
                RenderHelper.disableStandardItemLighting();
                this.renderManager.setRenderOutlines(true);

                for (int var33 = 0; var33 < var18.size(); var33++) {
                    Entity var35 = (Entity)var18.get(var33);
                    boolean var21 = this.mc.getRenderViewEntity() instanceof EntityLivingBase
                        && ((EntityLivingBase)this.mc.getRenderViewEntity()).isPlayerSleeping();
                    boolean var22 = var35.isInRangeToRender3d(var5, var7, var9)
                        && (
                            var35.ignoreFrustumCheck
                                || par1.isBoundingBoxInFrustum(var35.getEntityBoundingBox())
                                || var35.riddenByEntity == this.mc.thePlayer
                        )
                        && var35 instanceof EntityPlayer;
                    if ((var35 != this.mc.getRenderViewEntity() || this.mc.gameSettings.thirdPersonView != 0 || var21)
                        && var22) {
                        this.renderManager.renderEntitySimple(var35, par2);
                    }
                }

                this.renderManager.setRenderOutlines(false);
                RenderHelper.enableStandardItemLighting();
                GlStateManager.depthMask(false);
                this.entityOutlineShader.loadShaderGroup(par2);
                GlStateManager.enableLighting();
                GlStateManager.depthMask(true);
                this.mc.getFramebuffer().bindFramebuffer(false);
                GlStateManager.enableFog();
                GlStateManager.enableBlend();
                GlStateManager.enableColorMaterial();
                GlStateManager.depthFunc(515);
                GlStateManager.enableDepth();
                GlStateManager.enableAlpha();
            }

            this.theWorld.theProfiler.endStartSection("entities");
            boolean var34 = Config.isShaders();
            if (var34) {
                Shaders.beginEntities();
            }

            RenderItemFrame.updateItemRenderDistance();
            boolean var36 = this.mc.gameSettings.fancyGraphics;
            this.mc.gameSettings.fancyGraphics = Config.isDroppedItemsFancy();
            boolean var37 = Shaders.isShadowPass && !this.mc.thePlayer.isSpectator();

            for (Object var23 : this.renderInfosEntities) {
                Chunk var24;
                int var25;
                if (var23 instanceof NothiriumVisibleSection) {
                    NothiriumVisibleSection var26 = (NothiriumVisibleSection)var23;
                    var24 = this.theWorld.getChunkFromChunkCoords(var26.getSectionX(), var26.getSectionZ());
                    var25 = var26.getSectionY();
                } else {
                    RenderGlobal.ContainerLocalRenderInformation var51 = (RenderGlobal.ContainerLocalRenderInformation)var23;
                    var24 = var51.renderChunk.getChunk();
                    var25 = var51.renderChunk.getPosition().getY() / 16;
                }

                ClassInheritanceMultiMap var52 = var24.getEntityLists()[var25];
                if (!var52.isEmpty()) {
                    for (Entity var28 : var52) {
                        boolean var29 = this.renderManager.shouldRender(var28, par1, var5, var7, var9)
                            || var28.riddenByEntity == this.mc.thePlayer;
                        if (var29) {
                            boolean var30 = this.mc.getRenderViewEntity() instanceof EntityLivingBase
                                ? ((EntityLivingBase)this.mc.getRenderViewEntity()).isPlayerSleeping()
                                : false;
                            if (var28 == this.mc.getRenderViewEntity()
                                    && !var37
                                    && this.mc.gameSettings.thirdPersonView == 0
                                    && !var30
                                || !(var28.posY < 0.0)
                                    && !(var28.posY >= 256.0)
                                    && !this.theWorld.isBlockLoaded(new BlockPos(var28))) {
                                continue;
                            }

                            this.countEntitiesRendered++;
                            this.renderedEntity = var28;
                            if (var34) {
                                Shaders.nextEntity(var28);
                            }

                            this.renderManager.renderEntitySimple(var28, par2);
                            this.renderedEntity = null;
                        }

                        if (!var29 && var28 instanceof EntityWitherSkull) {
                            this.renderedEntity = var28;
                            if (var34) {
                                Shaders.nextEntity(var28);
                            }

                            this.mc.getRenderManager().renderWitherSkull(var28, par2);
                            this.renderedEntity = null;
                        }
                    }
                }
            }

            this.mc.gameSettings.fancyGraphics = var36;
            if (var34) {
                Shaders.endEntities();
                Shaders.beginBlockEntities();
            }

            this.theWorld.theProfiler.endStartSection("blockentities");
            RenderHelper.enableStandardItemLighting();
            TileEntitySignRenderer.updateTextRenderDistance();

            for (Object var42 : this.renderInfosTileEntities) {
                List var45;
                if (var42 instanceof NothiriumVisibleSection) {
                    var45 = NothiriumRenderer.getTileEntities((NothiriumVisibleSection)var42);
                } else {
                    RenderGlobal.ContainerLocalRenderInformation var48 = (RenderGlobal.ContainerLocalRenderInformation)var42;
                    var45 = var48.renderChunk.getCompiledChunk().getTileEntities();
                }

                if (!var45.isEmpty()) {
                    for (TileEntity var53 : var45) {
                        if (var34) {
                            Shaders.nextBlockEntity(var53);
                        }

                        TileEntityRendererDispatcher.instance.renderTileEntity(var53, par2, -1);
                        this.countTileEntitiesRendered++;
                    }
                }
            }

            synchronized (this.setTileEntities) {
                for (TileEntity var46 : this.setTileEntities) {
                    if (var34) {
                        Shaders.nextBlockEntity(var46);
                    }

                    TileEntityRendererDispatcher.instance.renderTileEntity(var46, par2, -1);
                }
            }

            this.renderOverlayDamaged = true;
            this.preRenderDamagedBlocks();

            for (DestroyBlockProgress var44 : this.damagedBlocks.values()) {
                BlockPos var47 = var44.getPosition();
                TileEntity var50 = this.theWorld.getTileEntity(var47);
                if (var50 instanceof TileEntityChest) {
                    TileEntityChest var54 = (TileEntityChest)var50;
                    if (var54.adjacentChestXNeg != null) {
                        var47 = var47.offset(EnumFacing.WEST);
                        var50 = this.theWorld.getTileEntity(var47);
                    } else if (var54.adjacentChestZNeg != null) {
                        var47 = var47.offset(EnumFacing.NORTH);
                        var50 = this.theWorld.getTileEntity(var47);
                    }
                }

                Block var55 = this.theWorld.getBlockState(var47).getBlock();
                boolean var56 = var50 != null
                    && (
                        var55 instanceof BlockChest
                            || var55 instanceof BlockEnderChest
                            || var55 instanceof BlockSign
                            || var55 instanceof BlockSkull
                    );
                if (var56) {
                    if (var34) {
                        Shaders.nextBlockEntity(var50);
                    }

                    TileEntityRendererDispatcher.instance.renderTileEntity(var50, par2, var44.getPartialBlockDamage());
                }
            }

            this.postRenderDamagedBlocks();
            this.renderOverlayDamaged = false;
            if (var34) {
                Shaders.endBlockEntities();
            }

            renderEntitiesCounter--;
            this.mc.entityRenderer.disableLightmap();
            this.mc.mcProfiler.endSection();
        }
    }

    public String getDebugInfoRenders() {
        if (NothiriumRenderer.isEnabled(this.mc.gameSettings)) {
            return "C: "
                + NothiriumRenderer.getVisibleSectionCount()
                + "/"
                + NothiriumRenderer.getManagedSectionCount()
                + " D: "
                + this.renderDistanceChunks
                + ", "
                + NothiriumRenderer.getEngineDebugInfo();
        }

        int var1 = this.viewFrustum.renderChunks.length;
        int var2 = 0;

        for (RenderGlobal.ContainerLocalRenderInformation var4 : this.renderInfos) {
            CompiledChunk var5 = var4.renderChunk.compiledChunk;
            if (var5 != CompiledChunk.DUMMY && !var5.isEmpty()) {
                var2++;
            }
        }

        return String.format(
            "C: %d/%d %sD: %d, %s",
            var2,
            var1,
            this.mc.renderChunksMany ? "(s) " : "",
            this.renderDistanceChunks,
            this.renderDispatcher.getDebugInfo()
        );
    }

    public String getDebugInfoEntities() {
        return "E: "
            + this.countEntitiesRendered
            + "/"
            + this.countEntitiesTotal
            + ", B: "
            + this.countEntitiesHidden
            + ", I: "
            + (this.countEntitiesTotal - this.countEntitiesHidden - this.countEntitiesRendered)
            + ", "
            + Config.getVersionDebug();
    }

    public void setupTerrain(Entity par0, double par1, ICamera par2, int par3, boolean par4) {
        NothiriumRenderer.updateFrame(par0, par1, par3, par4);
        if (this.mc.gameSettings.renderDistanceChunks != this.renderDistanceChunks) {
            this.loadRenderers();
        }

        if (NothiriumRenderer.isEnabled(this.mc.gameSettings)) {
            this.theWorld.theProfiler.startSection("camera");
            if (Config.isDynamicLights()) {
                DynamicLights.update(this);
            }

            this.theWorld.theProfiler.endStartSection("nothirium_cull");
            NothiriumRenderer.setupTerrain(par0, par3, par4);
            this.installNothiriumVisibility();
            this.displayListEntitiesDirty = false;
            this.theWorld.theProfiler.endSection();
        } else {
            this.theWorld.theProfiler.startSection("camera");
            double var7 = par0.posX - this.frustumUpdatePosX;
            double var9 = par0.posY - this.frustumUpdatePosY;
            double var11 = par0.posZ - this.frustumUpdatePosZ;
            if (this.frustumUpdatePosChunkX != par0.chunkCoordX
                || this.frustumUpdatePosChunkY != par0.chunkCoordY
                || this.frustumUpdatePosChunkZ != par0.chunkCoordZ
                || var7 * var7 + var9 * var9 + var11 * var11 > 16.0) {
                this.frustumUpdatePosX = par0.posX;
                this.frustumUpdatePosY = par0.posY;
                this.frustumUpdatePosZ = par0.posZ;
                this.frustumUpdatePosChunkX = par0.chunkCoordX;
                this.frustumUpdatePosChunkY = par0.chunkCoordY;
                this.frustumUpdatePosChunkZ = par0.chunkCoordZ;
                this.viewFrustum.updateChunkPositions(par0.posX, par0.posZ);
            }

            if (Config.isDynamicLights()) {
                DynamicLights.update(this);
            }

            this.theWorld.theProfiler.endStartSection("renderlistcamera");
            double var13 = par0.lastTickPosX + (par0.posX - par0.lastTickPosX) * par1;
            double var15 = par0.lastTickPosY + (par0.posY - par0.lastTickPosY) * par1;
            double var17 = par0.lastTickPosZ + (par0.posZ - par0.lastTickPosZ) * par1;
            this.renderContainer.initialize(var13, var15, var17);
            this.theWorld.theProfiler.endStartSection("cull");
            if (this.debugFixedClippingHelper != null) {
                Frustum var19 = new Frustum(this.debugFixedClippingHelper);
                var19.setPosition(
                    this.debugTerrainFrustumPosition.x,
                    this.debugTerrainFrustumPosition.y,
                    this.debugTerrainFrustumPosition.z
                );
                par3 = (int)var19;
            }

            this.mc.mcProfiler.endStartSection("culling");
            BlockPos var39 = new BlockPos(var13, var15 + par0.getEyeHeight(), var17);
            RenderChunk var20 = this.viewFrustum.getRenderChunk(var39);
            new BlockPos(
                MathHelper.floor_double(var13 / 16.0) * 16,
                MathHelper.floor_double(var15 / 16.0) * 16,
                MathHelper.floor_double(var17 / 16.0) * 16
            );
            this.displayListEntitiesDirty = this.displayListEntitiesDirty
                || !this.chunksToUpdate.isEmpty()
                || par0.posX != this.lastViewEntityX
                || par0.posY != this.lastViewEntityY
                || par0.posZ != this.lastViewEntityZ
                || par0.rotationPitch != this.lastViewEntityPitch
                || par0.rotationYaw != this.lastViewEntityYaw;
            this.lastViewEntityX = par0.posX;
            this.lastViewEntityY = par0.posY;
            this.lastViewEntityZ = par0.posZ;
            this.lastViewEntityPitch = par0.rotationPitch;
            this.lastViewEntityYaw = par0.rotationYaw;
            boolean var21 = this.debugFixedClippingHelper != null;
            this.mc.mcProfiler.endStartSection("update");
            Lagometer.timerVisibility.start();
            int var22 = this.getCountLoadedChunks();
            if (var22 != this.countLoadedChunksPrev) {
                this.countLoadedChunksPrev = var22;
                this.displayListEntitiesDirty = true;
            }

            int var23 = 256;
            if (!ChunkVisibility.isFinished()) {
                this.displayListEntitiesDirty = true;
            }

            if (!var21 && this.displayListEntitiesDirty && Config.isIntegratedServerRunning()) {
                var23 = ChunkVisibility.getMaxChunkY(this.theWorld, par0, this.renderDistanceChunks);
            }

            RenderChunk var24 = this.viewFrustum.getRenderChunk(new BlockPos(par0.posX, par0.posY, par0.posZ));
            if (Shaders.isShadowPass) {
                this.renderInfos = this.renderInfosShadow;
                this.renderInfosEntities = this.renderInfosEntitiesShadow;
                this.renderInfosTileEntities = this.renderInfosTileEntitiesShadow;
                if (!var21 && this.displayListEntitiesDirty) {
                    this.clearRenderInfos();
                    if (var24 != null && var24.getPosition().getY() > var23) {
                        this.renderInfosEntities.add(var24.getRenderInfo());
                    }

                    Iterator var25 = ShadowUtils.makeShadowChunkIterator(
                        this.theWorld, par1, par0, this.renderDistanceChunks, this.viewFrustum
                    );

                    while (var25.hasNext()) {
                        RenderChunk var26 = (RenderChunk)var25.next();
                        if (var26 != null && var26.getPosition().getY() <= var23) {
                            RenderGlobal.ContainerLocalRenderInformation var27 = var26.getRenderInfo();
                            if (!var26.compiledChunk.isEmpty() || var26.isNeedsUpdate()) {
                                this.renderInfos.add(var27);
                            }

                            if (ChunkUtils.hasEntities(var26.getChunk())) {
                                this.renderInfosEntities.add(var27);
                            }

                            if (var26.getCompiledChunk().getTileEntities().size() > 0) {
                                this.renderInfosTileEntities.add(var27);
                            }
                        }
                    }
                }
            } else {
                this.renderInfos = this.renderInfosNormal;
                this.renderInfosEntities = this.renderInfosEntitiesNormal;
                this.renderInfosTileEntities = this.renderInfosTileEntitiesNormal;
            }

            if (!var21 && this.displayListEntitiesDirty && !Shaders.isShadowPass) {
                this.displayListEntitiesDirty = false;
                this.clearRenderInfos();
                this.visibilityDeque.clear();
                Deque var40 = this.visibilityDeque;
                boolean var42 = this.mc.renderChunksMany;
                if (var20 != null && var20.getPosition().getY() <= var23) {
                    boolean var45 = false;
                    RenderGlobal.ContainerLocalRenderInformation var48 = new RenderGlobal.ContainerLocalRenderInformation(
                        var20, (EnumFacing)null, 0
                    );
                    Set var51 = SET_ALL_FACINGS;
                    if (var51.size() == 1) {
                        Vector3f var54 = this.getViewVector(par0, par1);
                        EnumFacing var57 = EnumFacing.getFacingFromVector(var54.x, var54.y, var54.z).getOpposite();
                        var51.remove(var57);
                    }

                    if (var51.isEmpty()) {
                        var45 = true;
                    }

                    if (var45 && !par4) {
                        this.renderInfos.add(var48);
                    } else {
                        if (par4 && this.theWorld.getBlockState(var39).getBlock().isOpaqueCube()) {
                            var42 = false;
                        }

                        var20.setFrameIndex(par4);
                        var40.add(var48);
                    }
                } else {
                    int var44 = var39.getY() > 0 ? Math.min(var23, 248) : 8;
                    if (var24 != null) {
                        this.renderInfosEntities.add(var24.getRenderInfo());
                    }

                    for (int var28 = -this.renderDistanceChunks; var28 <= this.renderDistanceChunks; var28++) {
                        for (int var29 = -this.renderDistanceChunks; var29 <= this.renderDistanceChunks; var29++) {
                            RenderChunk var30 = this.viewFrustum
                                .getRenderChunk(new BlockPos((var28 << 4) + 8, var44, (var29 << 4) + 8));
                            if (var30 != null && var30.isBoundingBoxInFrustum(par3, par4)) {
                                var30.setFrameIndex(par4);
                                RenderGlobal.ContainerLocalRenderInformation var31 = var30.getRenderInfo();
                                var31.initialize((EnumFacing)null, 0);
                                var40.add(var31);
                            }
                        }
                    }
                }

                this.mc.mcProfiler.startSection("iteration");
                boolean var46 = Config.isFogOn();

                while (!var40.isEmpty()) {
                    RenderGlobal.ContainerLocalRenderInformation var49 = (RenderGlobal.ContainerLocalRenderInformation)var40.poll();
                    RenderChunk var52 = var49.renderChunk;
                    EnumFacing var55 = var49.facing;
                    CompiledChunk var58 = var52.compiledChunk;
                    if (!var58.isEmpty() || var52.isNeedsUpdate()) {
                        this.renderInfos.add(var49);
                    }

                    if (ChunkUtils.hasEntities(var52.getChunk())) {
                        this.renderInfosEntities.add(var49);
                    }

                    if (var58.getTileEntities().size() > 0) {
                        this.renderInfosTileEntities.add(var49);
                    }

                    for (EnumFacing var35 : var42
                        ? ChunkVisibility.getFacingsNotOpposite(var49.setFacing)
                        : EnumFacing.VALUES) {
                        if (!var42 || var55 == null || var58.isVisible(var55.getOpposite(), var35)) {
                            RenderChunk var36 = this.getRenderChunkOffset(var39, var52, var35, var46, var23);
                            if (var36 != null && var36.setFrameIndex(par4) && var36.isBoundingBoxInFrustum(par3, par4)) {
                                int var37 = var49.setFacing | 1 << var35.ordinal();
                                RenderGlobal.ContainerLocalRenderInformation var38 = var36.getRenderInfo();
                                var38.initialize(var35, var37);
                                var40.add(var38);
                            }
                        }
                    }
                }

                this.mc.mcProfiler.endSection();
            }

            this.mc.mcProfiler.endStartSection("captureFrustum");
            if (this.debugFixTerrainFrustum) {
                this.fixTerrainFrustum(var13, var15, var17);
                this.debugFixTerrainFrustum = false;
            }

            Lagometer.timerVisibility.end();
            if (Shaders.isShadowPass) {
                Shaders.mcProfilerEndSection();
            } else {
                this.mc.mcProfiler.endStartSection("rebuildNear");
                this.renderDispatcher.clearChunkUpdates();
                Set var41 = this.chunksToUpdate;
                this.chunksToUpdate = Sets.newLinkedHashSet();
                Lagometer.timerChunkUpdate.start();

                for (RenderGlobal.ContainerLocalRenderInformation var47 : this.renderInfos) {
                    RenderChunk var50 = var47.renderChunk;
                    if (var50.isNeedsUpdate() || var41.contains(var50)) {
                        this.displayListEntitiesDirty = true;
                        BlockPos var53 = var50.getPosition();
                        boolean var56 = var39.distanceSq(var53.getX() + 8, var53.getY() + 8, var53.getZ() + 8) < 768.0;
                        if (!var56) {
                            this.chunksToUpdate.add(var50);
                        } else if (!var50.isPlayerUpdate()) {
                            this.chunksToUpdateForced.add(var50);
                        } else {
                            this.mc.mcProfiler.startSection("build near");
                            this.renderDispatcher.updateChunkNow(var50);
                            var50.setNeedsUpdate(false);
                            this.mc.mcProfiler.endSection();
                        }
                    }
                }

                Lagometer.timerChunkUpdate.end();
                this.chunksToUpdate.addAll(var41);
                this.mc.mcProfiler.endSection();
            }
        }
    }

    private boolean isPositionInRenderChunk(BlockPos par0, RenderChunk par1) {
        BlockPos var3 = par1.getPosition();
        return MathHelper.abs_int(par0.getX() - var3.getX()) > 16
            ? false
            : (
                MathHelper.abs_int(par0.getY() - var3.getY()) > 16
                    ? false
                    : MathHelper.abs_int(par0.getZ() - var3.getZ()) <= 16
            );
    }

    private Set<EnumFacing> getVisibleFacings(BlockPos par0) {
        VisGraph var2 = new VisGraph();
        BlockPos var3 = new BlockPos(par0.getX() >> 4 << 4, par0.getY() >> 4 << 4, par0.getZ() >> 4 << 4);
        Chunk var4 = this.theWorld.getChunkFromBlockCoords(var3);

        for (BlockPos.MutableBlockPos var6 : BlockPos.getAllInBoxMutable(var3, var3.add(15, 15, 15))) {
            if (var4.getBlock(var6).isOpaqueCube()) {
                var2.func_178606_a(var6);
            }
        }

        return var2.func_178609_b(par0);
    }

    private RenderChunk getRenderChunkOffset(BlockPos par0, RenderChunk par1, EnumFacing par2, boolean par3, int par4) {
        RenderChunk var6 = par1.getRenderChunkNeighbour(par2);
        if (var6 == null) {
            return null;
        }

        if (var6.getPosition().getY() > par4) {
            return null;
        }

        if (par3) {
            BlockPos var7 = var6.getPosition();
            int var8 = par0.getX() - var7.getX();
            int var9 = par0.getZ() - var7.getZ();
            int var10 = var8 * var8 + var9 * var9;
            if (var10 > this.renderDistanceSq) {
                return null;
            }
        }

        return var6;
    }

    private void fixTerrainFrustum(double par0, double par1, double par2) {
        this.debugFixedClippingHelper = new ClippingHelperImpl();
        ((ClippingHelperImpl)this.debugFixedClippingHelper).init();
        Matrix4f var7 = new Matrix4f(this.debugFixedClippingHelper.modelviewMatrix);
        var7.transpose();
        Matrix4f var8 = new Matrix4f(this.debugFixedClippingHelper.projectionMatrix);
        var8.transpose();
        Matrix4f var9 = new Matrix4f();
        Matrix4f.mul(var8, var7, var9);
        var9.invert();
        this.debugTerrainFrustumPosition.x = par0;
        this.debugTerrainFrustumPosition.y = par2;
        this.debugTerrainFrustumPosition.z = par2;
        this.debugTerrainMatrix[0] = new Vector4f(-1.0F, -1.0F, -1.0F, 1.0F);
        this.debugTerrainMatrix[1] = new Vector4f(1.0F, -1.0F, -1.0F, 1.0F);
        this.debugTerrainMatrix[2] = new Vector4f(1.0F, 1.0F, -1.0F, 1.0F);
        this.debugTerrainMatrix[3] = new Vector4f(-1.0F, 1.0F, -1.0F, 1.0F);
        this.debugTerrainMatrix[4] = new Vector4f(-1.0F, -1.0F, 1.0F, 1.0F);
        this.debugTerrainMatrix[5] = new Vector4f(1.0F, -1.0F, 1.0F, 1.0F);
        this.debugTerrainMatrix[6] = new Vector4f(1.0F, 1.0F, 1.0F, 1.0F);
        this.debugTerrainMatrix[7] = new Vector4f(-1.0F, 1.0F, 1.0F, 1.0F);

        for (int var10 = 0; var10 < 8; var10++) {
            Matrix4f.transform(var9, this.debugTerrainMatrix[var10], this.debugTerrainMatrix[var10]);
            this.debugTerrainMatrix[var10].x = this.debugTerrainMatrix[var10].x / this.debugTerrainMatrix[var10].w;
            this.debugTerrainMatrix[var10].y = this.debugTerrainMatrix[var10].y / this.debugTerrainMatrix[var10].w;
            this.debugTerrainMatrix[var10].z = this.debugTerrainMatrix[var10].z / this.debugTerrainMatrix[var10].w;
            this.debugTerrainMatrix[var10].w = 1.0F;
        }
    }

    protected Vector3f getViewVector(Entity par0, double par1) {
        float var4 = (float)(par0.prevRotationPitch + (par0.rotationPitch - par0.prevRotationPitch) * par1);
        float var5 = (float)(par0.prevRotationYaw + (par0.rotationYaw - par0.prevRotationYaw) * par1);
        if (Minecraft.getMinecraft().gameSettings.thirdPersonView == 2) {
            var4 += 180.0F;
        }

        float var6 = MathHelper.cos(-var5 * (float) (Math.PI / 180.0) - (float) Math.PI);
        float var7 = MathHelper.sin(-var5 * (float) (Math.PI / 180.0) - (float) Math.PI);
        float var8 = -MathHelper.cos(-var4 * (float) (Math.PI / 180.0));
        float var9 = MathHelper.sin(-var4 * (float) (Math.PI / 180.0));
        return new Vector3f(var7 * var8, var9, var6 * var8);
    }

    public int renderBlockLayer(EnumWorldBlockLayer par0, double par1, int par2, Entity par3) {
        RenderHelper.disableStandardItemLighting();
        if (NothiriumRenderer.isEnabled(this.mc.gameSettings)) {
            this.mc.mcProfiler.startSection("nothirium_" + par0);
            int var16 = NothiriumRenderer.renderBlockLayer(par0);
            this.mc.mcProfiler.endSection();
            return var16;
        }

        if (par0 == EnumWorldBlockLayer.TRANSLUCENT && !Shaders.isShadowPass) {
            this.mc.mcProfiler.startSection("translucent_sort");
            double var6 = par3.posX - this.prevRenderSortX;
            double var8 = par3.posY - this.prevRenderSortY;
            double var10 = par3.posZ - this.prevRenderSortZ;
            if (var6 * var6 + var8 * var8 + var10 * var10 > 1.0) {
                this.prevRenderSortX = par3.posX;
                this.prevRenderSortY = par3.posY;
                this.prevRenderSortZ = par3.posZ;
                int var12 = 0;
                this.chunksToResortTransparency.clear();

                for (RenderGlobal.ContainerLocalRenderInformation var14 : this.renderInfos) {
                    if (var14.renderChunk.compiledChunk.isLayerStarted(par0) && var12++ < 15) {
                        this.chunksToResortTransparency.add(var14.renderChunk);
                    }
                }
            }

            this.mc.mcProfiler.endSection();
        }

        this.mc.mcProfiler.startSection("filterempty");
        int var15 = 0;
        boolean var7 = par0 == EnumWorldBlockLayer.TRANSLUCENT;
        int var17 = var7 ? this.renderInfos.size() - 1 : 0;
        int var9 = var7 ? -1 : this.renderInfos.size();
        int var18 = var7 ? -1 : 1;

        for (int var11 = var17; var11 != var9; var11 += var18) {
            RenderChunk var19 = this.renderInfos.get(var11).renderChunk;
            if (!var19.getCompiledChunk().isLayerEmpty(par0)) {
                var15++;
                this.renderContainer.addRenderChunk(var19, par0);
            }
        }

        if (var15 == 0) {
            NothiriumRenderer.recordRenderedSections(par0, var15);
            this.mc.mcProfiler.endSection();
            return var15;
        }

        if (Config.isFogOff() && this.mc.entityRenderer.fogStandard) {
            GlStateManager.disableFog();
        }

        this.mc.mcProfiler.endStartSection("render_" + par0);
        this.renderBlockLayer(par0);
        NothiriumRenderer.recordRenderedSections(par0, var15);
        this.mc.mcProfiler.endSection();
        return var15;
    }

    private void renderBlockLayer(EnumWorldBlockLayer par0) {
        this.mc.entityRenderer.enableLightmap();
        if (OpenGlHelper.useVbo()) {
            GL11.glEnableClientState(32884);
            OpenGlHelper.setClientActiveTexture(OpenGlHelper.defaultTexUnit);
            GL11.glEnableClientState(32888);
            OpenGlHelper.setClientActiveTexture(OpenGlHelper.lightmapTexUnit);
            GL11.glEnableClientState(32888);
            OpenGlHelper.setClientActiveTexture(OpenGlHelper.defaultTexUnit);
            GL11.glEnableClientState(32886);
        }

        if (Config.isShaders()) {
            ShadersRender.preRenderChunkLayer(par0);
        }

        this.renderContainer.renderChunkLayer(par0);
        if (Config.isShaders()) {
            ShadersRender.postRenderChunkLayer(par0);
        }

        if (OpenGlHelper.useVbo()) {
            for (VertexFormatElement var3 : DefaultVertexFormats.BLOCK.getElements()) {
                VertexFormatElement.EnumUsage var4 = var3.getUsage();
                int var5 = var3.getIndex();
                switch (var4) {
                    case POSITION:
                        GL11.glDisableClientState(32884);
                        break;
                    case UV:
                        OpenGlHelper.setClientActiveTexture(OpenGlHelper.defaultTexUnit + var5);
                        GL11.glDisableClientState(32888);
                        OpenGlHelper.setClientActiveTexture(OpenGlHelper.defaultTexUnit);
                        break;
                    case COLOR:
                        GL11.glDisableClientState(32886);
                        GlStateManager.resetColor();
                }
            }
        }

        this.mc.entityRenderer.disableLightmap();
    }

    private void cleanupDamagedBlocks(Iterator<DestroyBlockProgress> par0) {
        while (par0.hasNext()) {
            DestroyBlockProgress var2 = (DestroyBlockProgress)par0.next();
            int var3 = var2.getCreationCloudUpdateTick();
            if (this.cloudTickCounter - var3 > 400) {
                par0.remove();
            }
        }
    }

    public void updateClouds() {
        if (Config.isShaders()) {
            if (Keyboard.isKeyDown(61) && Keyboard.isKeyDown(24)) {
                GuiShaderOptions var1 = new GuiShaderOptions((GuiScreen)null, Config.getGameSettings());
                Config.getMinecraft().displayGuiScreen(var1);
            }

            if (Keyboard.isKeyDown(61) && Keyboard.isKeyDown(19)) {
                Shaders.uninit();
                Shaders.loadShaderPack();
            }
        }

        this.cloudTickCounter++;
        if (this.cloudTickCounter % 20 == 0) {
            this.cleanupDamagedBlocks(this.damagedBlocks.values().iterator());
        }
    }

    private void renderSkyEnd() {
        if (Config.isSkyEnabled()) {
            GlStateManager.disableFog();
            GlStateManager.disableAlpha();
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            RenderHelper.disableStandardItemLighting();
            GlStateManager.depthMask(false);
            this.renderEngine.bindTexture(locationEndSkyPng);
            Tessellator var1 = Tessellator.getInstance();
            WorldRenderer var2 = var1.getWorldRenderer();

            for (int var3 = 0; var3 < 6; var3++) {
                GlStateManager.pushMatrix();
                if (var3 == 1) {
                    GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
                }

                if (var3 == 2) {
                    GlStateManager.rotate(-90.0F, 1.0F, 0.0F, 0.0F);
                }

                if (var3 == 3) {
                    GlStateManager.rotate(180.0F, 1.0F, 0.0F, 0.0F);
                }

                if (var3 == 4) {
                    GlStateManager.rotate(90.0F, 0.0F, 0.0F, 1.0F);
                }

                if (var3 == 5) {
                    GlStateManager.rotate(-90.0F, 0.0F, 0.0F, 1.0F);
                }

                var2.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
                int var4 = 40;
                int var5 = 40;
                int var6 = 40;
                if (Config.isCustomColors()) {
                    Vec3 var7 = new Vec3(var4 / 255.0, var5 / 255.0, var6 / 255.0);
                    var7 = CustomColors.getWorldSkyColor(var7, this.theWorld, this.mc.getRenderViewEntity(), 0.0F);
                    var4 = (int)(var7.xCoord * 255.0);
                    var5 = (int)(var7.yCoord * 255.0);
                    var6 = (int)(var7.zCoord * 255.0);
                }

                var2.pos(-100.0, -100.0, -100.0).tex(0.0, 0.0).color(var4, var5, var6, 255).endVertex();
                var2.pos(-100.0, -100.0, 100.0).tex(0.0, 16.0).color(var4, var5, var6, 255).endVertex();
                var2.pos(100.0, -100.0, 100.0).tex(16.0, 16.0).color(var4, var5, var6, 255).endVertex();
                var2.pos(100.0, -100.0, -100.0).tex(16.0, 0.0).color(var4, var5, var6, 255).endVertex();
                var1.draw();
                GlStateManager.popMatrix();
            }

            GlStateManager.depthMask(true);
            GlStateManager.enableTexture2D();
            GlStateManager.enableAlpha();
            GlStateManager.disableBlend();
        }
    }

    public void renderSky(float par0, int par1) {
        if (this.mc.theWorld.provider.getDimensionId() == 1) {
            this.renderSkyEnd();
        } else if (this.mc.theWorld.provider.isSurfaceWorld()) {
            GlStateManager.disableTexture2D();
            boolean var3 = Config.isShaders();
            if (var3) {
                Shaders.disableTexture2D();
            }

            Vec3 var4 = this.theWorld.getSkyColor(this.mc.getRenderViewEntity(), par0);
            var4 = CustomColors.getSkyColor(
                var4,
                this.mc.theWorld,
                this.mc.getRenderViewEntity().posX,
                this.mc.getRenderViewEntity().posY + 1.0,
                this.mc.getRenderViewEntity().posZ
            );
            if (var3) {
                Shaders.setSkyColor(var4);
            }

            float var5 = (float)var4.xCoord;
            float var6 = (float)var4.yCoord;
            float var7 = (float)var4.zCoord;
            if (par1 != 2) {
                float var8 = (var5 * 30.0F + var6 * 59.0F + var7 * 11.0F) / 100.0F;
                float var9 = (var5 * 30.0F + var6 * 70.0F) / 100.0F;
                float var10 = (var5 * 30.0F + var7 * 70.0F) / 100.0F;
                var5 = var8;
                var6 = var9;
                var7 = var10;
            }

            GlStateManager.color(var5, var6, var7);
            Tessellator var21 = Tessellator.getInstance();
            WorldRenderer var22 = var21.getWorldRenderer();
            GlStateManager.depthMask(false);
            GlStateManager.enableFog();
            if (var3) {
                Shaders.enableFog();
            }

            GlStateManager.color(var5, var6, var7);
            if (var3) {
                Shaders.preSkyList();
            }

            if (Config.isSkyEnabled()) {
                if (this.vboEnabled) {
                    this.skyVBO.bindBuffer();
                    GL11.glEnableClientState(32884);
                    GL11.glVertexPointer(3, 5126, 12, 0L);
                    this.skyVBO.drawArrays(7);
                    this.skyVBO.unbindBuffer();
                    GL11.glDisableClientState(32884);
                } else {
                    GlStateManager.callList(this.glSkyList);
                }
            }

            GlStateManager.disableFog();
            if (var3) {
                Shaders.disableFog();
            }

            GlStateManager.disableAlpha();
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            RenderHelper.disableStandardItemLighting();
            float[] var23 = this.theWorld.provider.calcSunriseSunsetColors(this.theWorld.getCelestialAngle(par0), par0);
            if (var23 != null && Config.isSunMoonEnabled()) {
                GlStateManager.disableTexture2D();
                if (var3) {
                    Shaders.disableTexture2D();
                }

                GlStateManager.shadeModel(7425);
                GlStateManager.pushMatrix();
                GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
                GlStateManager.rotate(
                    MathHelper.sin(this.theWorld.getCelestialAngleRadians(par0)) < 0.0F ? 180.0F : 0.0F,
                    0.0F,
                    0.0F,
                    1.0F
                );
                GlStateManager.rotate(90.0F, 0.0F, 0.0F, 1.0F);
                float var11 = var23[0];
                float var12 = var23[1];
                float var13 = var23[2];
                if (par1 != 2) {
                    float var14 = (var11 * 30.0F + var12 * 59.0F + var13 * 11.0F) / 100.0F;
                    float var15 = (var11 * 30.0F + var12 * 70.0F) / 100.0F;
                    float var16 = (var11 * 30.0F + var13 * 70.0F) / 100.0F;
                    var11 = var14;
                    var12 = var15;
                    var13 = var16;
                }

                var22.begin(6, DefaultVertexFormats.POSITION_COLOR);
                var22.pos(0.0, 100.0, 0.0).color(var11, var12, var13, var23[3]).endVertex();
                byte var29 = 16;

                for (int var32 = 0; var32 <= 16; var32++) {
                    float var34 = var32 * (float) Math.PI * 2.0F / 16.0F;
                    float var17 = MathHelper.sin(var34);
                    float var18 = MathHelper.cos(var34);
                    var22.pos(var17 * 120.0F, var18 * 120.0F, -var18 * 40.0F * var23[3])
                        .color(var23[0], var23[1], var23[2], 0.0F)
                        .endVertex();
                }

                var21.draw();
                GlStateManager.popMatrix();
                GlStateManager.shadeModel(7424);
            }

            GlStateManager.enableTexture2D();
            if (var3) {
                Shaders.enableTexture2D();
            }

            GlStateManager.tryBlendFuncSeparate(770, 1, 1, 0);
            GlStateManager.pushMatrix();
            float var24 = 1.0F - this.theWorld.getRainStrength(par0);
            GlStateManager.color(1.0F, 1.0F, 1.0F, var24);
            GlStateManager.rotate(-90.0F, 0.0F, 1.0F, 0.0F);
            CustomSky.renderSky(this.theWorld, this.renderEngine, par0);
            if (var3) {
                Shaders.preCelestialRotate();
            }

            GlStateManager.rotate(this.theWorld.getCelestialAngle(par0) * 360.0F, 1.0F, 0.0F, 0.0F);
            if (var3) {
                Shaders.postCelestialRotate();
            }

            float var25 = 30.0F;
            if (Config.isSunTexture()) {
                this.renderEngine.bindTexture(locationSunPng);
                var22.begin(7, DefaultVertexFormats.POSITION_TEX);
                var22.pos(-var25, 100.0, -var25).tex(0.0, 0.0).endVertex();
                var22.pos(var25, 100.0, -var25).tex(1.0, 0.0).endVertex();
                var22.pos(var25, 100.0, var25).tex(1.0, 1.0).endVertex();
                var22.pos(-var25, 100.0, var25).tex(0.0, 1.0).endVertex();
                var21.draw();
            }

            var25 = 20.0F;
            if (Config.isMoonTexture()) {
                this.renderEngine.bindTexture(locationMoonPhasesPng);
                int var27 = this.theWorld.getMoonPhase();
                int var30 = var27 % 4;
                int var33 = var27 / 4 % 2;
                float var35 = (var30 + 0) / 4.0F;
                float var37 = (var33 + 0) / 2.0F;
                float var39 = (var30 + 1) / 4.0F;
                float var19 = (var33 + 1) / 2.0F;
                var22.begin(7, DefaultVertexFormats.POSITION_TEX);
                var22.pos(-var25, -100.0, var25).tex(var39, var19).endVertex();
                var22.pos(var25, -100.0, var25).tex(var35, var19).endVertex();
                var22.pos(var25, -100.0, -var25).tex(var35, var37).endVertex();
                var22.pos(-var25, -100.0, -var25).tex(var39, var37).endVertex();
                var21.draw();
            }

            GlStateManager.disableTexture2D();
            if (var3) {
                Shaders.disableTexture2D();
            }

            float var28 = this.theWorld.getStarBrightness(par0) * var24;
            if (var28 > 0.0F && Config.isStarsEnabled() && !CustomSky.hasSkyLayers(this.theWorld)) {
                GlStateManager.color(var28, var28, var28, var28);
                if (this.vboEnabled) {
                    this.starVBO.bindBuffer();
                    GL11.glEnableClientState(32884);
                    GL11.glVertexPointer(3, 5126, 12, 0L);
                    this.starVBO.drawArrays(7);
                    this.starVBO.unbindBuffer();
                    GL11.glDisableClientState(32884);
                } else {
                    GlStateManager.callList(this.starGLCallList);
                }
            }

            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.disableBlend();
            GlStateManager.enableAlpha();
            GlStateManager.enableFog();
            if (var3) {
                Shaders.enableFog();
            }

            GlStateManager.popMatrix();
            GlStateManager.disableTexture2D();
            if (var3) {
                Shaders.disableTexture2D();
            }

            GlStateManager.color(0.0F, 0.0F, 0.0F);
            double var31 = this.mc.thePlayer.getPositionEyes(par0).yCoord - this.theWorld.getHorizon();
            if (var31 < 0.0 && !Fixes.playerVoidRendering) {
                GlStateManager.pushMatrix();
                GlStateManager.translate(0.0F, 12.0F, 0.0F);
                if (this.vboEnabled) {
                    this.sky2VBO.bindBuffer();
                    GL11.glEnableClientState(32884);
                    GL11.glVertexPointer(3, 5126, 12, 0L);
                    this.sky2VBO.drawArrays(7);
                    this.sky2VBO.unbindBuffer();
                    GL11.glDisableClientState(32884);
                } else {
                    GlStateManager.callList(this.glSkyList2);
                }

                GlStateManager.popMatrix();
                float var36 = 1.0F;
                float var38 = -((float)(var31 + 65.0));
                float var40 = -1.0F;
                var22.begin(7, DefaultVertexFormats.POSITION_COLOR);
                var22.pos(-1.0, var38, 1.0).color(0, 0, 0, 255).endVertex();
                var22.pos(1.0, var38, 1.0).color(0, 0, 0, 255).endVertex();
                var22.pos(1.0, -1.0, 1.0).color(0, 0, 0, 255).endVertex();
                var22.pos(-1.0, -1.0, 1.0).color(0, 0, 0, 255).endVertex();
                var22.pos(-1.0, -1.0, -1.0).color(0, 0, 0, 255).endVertex();
                var22.pos(1.0, -1.0, -1.0).color(0, 0, 0, 255).endVertex();
                var22.pos(1.0, var38, -1.0).color(0, 0, 0, 255).endVertex();
                var22.pos(-1.0, var38, -1.0).color(0, 0, 0, 255).endVertex();
                var22.pos(1.0, -1.0, -1.0).color(0, 0, 0, 255).endVertex();
                var22.pos(1.0, -1.0, 1.0).color(0, 0, 0, 255).endVertex();
                var22.pos(1.0, var38, 1.0).color(0, 0, 0, 255).endVertex();
                var22.pos(1.0, var38, -1.0).color(0, 0, 0, 255).endVertex();
                var22.pos(-1.0, var38, -1.0).color(0, 0, 0, 255).endVertex();
                var22.pos(-1.0, var38, 1.0).color(0, 0, 0, 255).endVertex();
                var22.pos(-1.0, -1.0, 1.0).color(0, 0, 0, 255).endVertex();
                var22.pos(-1.0, -1.0, -1.0).color(0, 0, 0, 255).endVertex();
                var22.pos(-1.0, -1.0, -1.0).color(0, 0, 0, 255).endVertex();
                var22.pos(-1.0, -1.0, 1.0).color(0, 0, 0, 255).endVertex();
                var22.pos(1.0, -1.0, 1.0).color(0, 0, 0, 255).endVertex();
                var22.pos(1.0, -1.0, -1.0).color(0, 0, 0, 255).endVertex();
                var21.draw();
            }

            if (this.theWorld.provider.isSkyColored()) {
                GlStateManager.color(var5 * 0.2F + 0.04F, var6 * 0.2F + 0.04F, var7 * 0.6F + 0.1F);
            } else {
                GlStateManager.color(var5, var6, var7);
            }

            if (this.mc.gameSettings.renderDistanceChunks <= 4) {
                GlStateManager.color(
                    this.mc.entityRenderer.fogColorRed,
                    this.mc.entityRenderer.fogColorGreen,
                    this.mc.entityRenderer.fogColorBlue
                );
            }

            GlStateManager.pushMatrix();
            GlStateManager.translate(0.0F, -((float)(var31 - 16.0)), 0.0F);
            if (Config.isSkyEnabled()) {
                if (this.vboEnabled) {
                    this.sky2VBO.bindBuffer();
                    GlStateManager.glEnableClientState(32884);
                    GlStateManager.glVertexPointer(3, 5126, 12, 0);
                    this.sky2VBO.drawArrays(7);
                    this.sky2VBO.unbindBuffer();
                    GlStateManager.glDisableClientState(32884);
                } else {
                    GlStateManager.callList(this.glSkyList2);
                }
            }

            GlStateManager.popMatrix();
            GlStateManager.enableTexture2D();
            if (var3) {
                Shaders.enableTexture2D();
            }

            GlStateManager.depthMask(true);
        }
    }

    public void renderClouds(float par0, int par1) {
        if (!Config.isCloudsOff() && this.mc.theWorld.provider.isSurfaceWorld()) {
            if (Config.isShaders()) {
                Shaders.beginClouds();
            }

            if (Config.isCloudsFancy()) {
                this.renderCloudsFancy(par0, par1);
            } else {
                float var3 = par0;
                par0 = 0.0F;
                GlStateManager.disableCull();
                float var4 = (float)(
                    this.mc.getRenderViewEntity().lastTickPosY
                        + (this.mc.getRenderViewEntity().posY - this.mc.getRenderViewEntity().lastTickPosY) * par0
                );
                byte var5 = 32;
                byte var6 = 8;
                Tessellator var7 = Tessellator.getInstance();
                WorldRenderer var8 = var7.getWorldRenderer();
                this.renderEngine.bindTexture(locationCloudsPng);
                GlStateManager.enableBlend();
                GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                Vec3 var9 = this.theWorld.getCloudColour(par0);
                float var10 = (float)var9.xCoord;
                float var11 = (float)var9.yCoord;
                float var12 = (float)var9.zCoord;
                this.cloudRenderer.prepareToRender(false, this.cloudTickCounter, var3, var9);
                if (this.cloudRenderer.shouldUpdateGlList()) {
                    this.cloudRenderer.startUpdateGlList();
                    if (par1 != 2) {
                        float var13 = (var10 * 30.0F + var11 * 59.0F + var12 * 11.0F) / 100.0F;
                        float var14 = (var10 * 30.0F + var11 * 70.0F) / 100.0F;
                        float var15 = (var10 * 30.0F + var12 * 70.0F) / 100.0F;
                        var10 = var13;
                        var11 = var14;
                        var12 = var15;
                    }

                    float var28 = 4.8828125E-4F;
                    double var29 = this.cloudTickCounter + par0;
                    double var16 = this.mc.getRenderViewEntity().prevPosX
                        + (this.mc.getRenderViewEntity().posX - this.mc.getRenderViewEntity().prevPosX) * par0
                        + var29 * 0.03F;
                    double var18 = this.mc.getRenderViewEntity().prevPosZ
                        + (this.mc.getRenderViewEntity().posZ - this.mc.getRenderViewEntity().prevPosZ) * par0;
                    int var20 = MathHelper.floor_double(var16 / 2048.0);
                    int var21 = MathHelper.floor_double(var18 / 2048.0);
                    var16 -= var20 * 2048;
                    var18 -= var21 * 2048;
                    float var22 = this.theWorld.provider.getCloudHeight() - var4 + 0.33F;
                    var22 += this.mc.gameSettings.ofCloudsHeight * 128.0F;
                    float var23 = (float)(var16 * 4.8828125E-4);
                    float var24 = (float)(var18 * 4.8828125E-4);
                    var8.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);

                    for (short var25 = -256; var25 < 256; var25 += 32) {
                        for (short var26 = -256; var26 < 256; var26 += 32) {
                            var8.pos(var25 + 0, var22, var26 + 32)
                                .tex((var25 + 0) * 4.8828125E-4F + var23, (var26 + 32) * 4.8828125E-4F + var24)
                                .color(var10, var11, var12, 0.8F)
                                .endVertex();
                            var8.pos(var25 + 32, var22, var26 + 32)
                                .tex((var25 + 32) * 4.8828125E-4F + var23, (var26 + 32) * 4.8828125E-4F + var24)
                                .color(var10, var11, var12, 0.8F)
                                .endVertex();
                            var8.pos(var25 + 32, var22, var26 + 0)
                                .tex((var25 + 32) * 4.8828125E-4F + var23, (var26 + 0) * 4.8828125E-4F + var24)
                                .color(var10, var11, var12, 0.8F)
                                .endVertex();
                            var8.pos(var25 + 0, var22, var26 + 0)
                                .tex((var25 + 0) * 4.8828125E-4F + var23, (var26 + 0) * 4.8828125E-4F + var24)
                                .color(var10, var11, var12, 0.8F)
                                .endVertex();
                        }
                    }

                    var7.draw();
                    this.cloudRenderer.endUpdateGlList();
                }

                this.cloudRenderer.renderGlList();
                GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                GlStateManager.disableBlend();
                GlStateManager.enableCull();
            }

            if (Config.isShaders()) {
                Shaders.endClouds();
            }
        }
    }

    public boolean hasCloudFog(double par0, double par1, double par2, float par3) {
        return false;
    }

    private void renderCloudsFancy(float par0, int par1) {
        par0 = 0.0F;
        GlStateManager.disableCull();
        float var3 = (float)(
            this.mc.getRenderViewEntity().lastTickPosY
                + (this.mc.getRenderViewEntity().posY - this.mc.getRenderViewEntity().lastTickPosY) * par0
        );
        Tessellator var4 = Tessellator.getInstance();
        WorldRenderer var5 = var4.getWorldRenderer();
        float var6 = 12.0F;
        float var7 = 4.0F;
        double var8 = this.cloudTickCounter + par0;
        double var10 = (
                this.mc.getRenderViewEntity().prevPosX
                    + (this.mc.getRenderViewEntity().posX - this.mc.getRenderViewEntity().prevPosX) * par0
                    + var8 * 0.03F
            )
            / 12.0;
        double var12 = (
                    this.mc.getRenderViewEntity().prevPosZ
                        + (this.mc.getRenderViewEntity().posZ - this.mc.getRenderViewEntity().prevPosZ) * par0
                )
                / 12.0
            + 0.33F;
        float var14 = this.theWorld.provider.getCloudHeight() - var3 + 0.33F;
        var14 += this.mc.gameSettings.ofCloudsHeight * 128.0F;
        int var15 = MathHelper.floor_double(var10 / 2048.0);
        int var16 = MathHelper.floor_double(var12 / 2048.0);
        var10 -= var15 * 2048;
        var12 -= var16 * 2048;
        this.renderEngine.bindTexture(locationCloudsPng);
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        Vec3 var17 = this.theWorld.getCloudColour(par0);
        float var18 = (float)var17.xCoord;
        float var19 = (float)var17.yCoord;
        float var20 = (float)var17.zCoord;
        this.cloudRenderer.prepareToRender(true, this.cloudTickCounter, par0, var17);
        if (par1 != 2) {
            float var21 = (var18 * 30.0F + var19 * 59.0F + var20 * 11.0F) / 100.0F;
            float var22 = (var18 * 30.0F + var19 * 70.0F) / 100.0F;
            float var23 = (var18 * 30.0F + var20 * 70.0F) / 100.0F;
            var18 = var21;
            var19 = var22;
            var20 = var23;
        }

        float var49 = var18 * 0.9F;
        float var50 = var19 * 0.9F;
        float var51 = var20 * 0.9F;
        float var24 = var18 * 0.7F;
        float var25 = var19 * 0.7F;
        float var26 = var20 * 0.7F;
        float var27 = var18 * 0.8F;
        float var28 = var19 * 0.8F;
        float var29 = var20 * 0.8F;
        float var30 = 0.00390625F;
        float var31 = MathHelper.floor_double(var10) * 0.00390625F;
        float var32 = MathHelper.floor_double(var12) * 0.00390625F;
        float var33 = (float)(var10 - MathHelper.floor_double(var10));
        float var34 = (float)(var12 - MathHelper.floor_double(var12));
        byte var35 = 8;
        byte var36 = 4;
        float var37 = 9.765625E-4F;
        GlStateManager.scale(12.0F, 1.0F, 12.0F);

        for (int var38 = 0; var38 < 2; var38++) {
            if (var38 == 0) {
                GlStateManager.colorMask(false, false, false, false);
            } else {
                switch (par1) {
                    case 0:
                        GlStateManager.colorMask(false, true, true, true);
                        break;
                    case 1:
                        GlStateManager.colorMask(true, false, false, true);
                        break;
                    case 2:
                        GlStateManager.colorMask(true, true, true, true);
                }
            }

            this.cloudRenderer.renderGlList();
        }

        if (this.cloudRenderer.shouldUpdateGlList()) {
            this.cloudRenderer.startUpdateGlList();

            for (int var52 = -3; var52 <= 4; var52++) {
                for (int var39 = -3; var39 <= 4; var39++) {
                    var5.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
                    float var40 = var52 * 8;
                    float var41 = var39 * 8;
                    float var42 = var40 - var33;
                    float var43 = var41 - var34;
                    if (var14 > -5.0F) {
                        var5.pos(var42 + 0.0F, var14 + 0.0F, var43 + 8.0F)
                            .tex((var40 + 0.0F) * 0.00390625F + var31, (var41 + 8.0F) * 0.00390625F + var32)
                            .color(var24, var25, var26, 0.8F)
                            .normal(0.0F, -1.0F, 0.0F)
                            .endVertex();
                        var5.pos(var42 + 8.0F, var14 + 0.0F, var43 + 8.0F)
                            .tex((var40 + 8.0F) * 0.00390625F + var31, (var41 + 8.0F) * 0.00390625F + var32)
                            .color(var24, var25, var26, 0.8F)
                            .normal(0.0F, -1.0F, 0.0F)
                            .endVertex();
                        var5.pos(var42 + 8.0F, var14 + 0.0F, var43 + 0.0F)
                            .tex((var40 + 8.0F) * 0.00390625F + var31, (var41 + 0.0F) * 0.00390625F + var32)
                            .color(var24, var25, var26, 0.8F)
                            .normal(0.0F, -1.0F, 0.0F)
                            .endVertex();
                        var5.pos(var42 + 0.0F, var14 + 0.0F, var43 + 0.0F)
                            .tex((var40 + 0.0F) * 0.00390625F + var31, (var41 + 0.0F) * 0.00390625F + var32)
                            .color(var24, var25, var26, 0.8F)
                            .normal(0.0F, -1.0F, 0.0F)
                            .endVertex();
                    }

                    if (var14 <= 5.0F) {
                        var5.pos(var42 + 0.0F, var14 + 4.0F - 9.765625E-4F, var43 + 8.0F)
                            .tex((var40 + 0.0F) * 0.00390625F + var31, (var41 + 8.0F) * 0.00390625F + var32)
                            .color(var18, var19, var20, 0.8F)
                            .normal(0.0F, 1.0F, 0.0F)
                            .endVertex();
                        var5.pos(var42 + 8.0F, var14 + 4.0F - 9.765625E-4F, var43 + 8.0F)
                            .tex((var40 + 8.0F) * 0.00390625F + var31, (var41 + 8.0F) * 0.00390625F + var32)
                            .color(var18, var19, var20, 0.8F)
                            .normal(0.0F, 1.0F, 0.0F)
                            .endVertex();
                        var5.pos(var42 + 8.0F, var14 + 4.0F - 9.765625E-4F, var43 + 0.0F)
                            .tex((var40 + 8.0F) * 0.00390625F + var31, (var41 + 0.0F) * 0.00390625F + var32)
                            .color(var18, var19, var20, 0.8F)
                            .normal(0.0F, 1.0F, 0.0F)
                            .endVertex();
                        var5.pos(var42 + 0.0F, var14 + 4.0F - 9.765625E-4F, var43 + 0.0F)
                            .tex((var40 + 0.0F) * 0.00390625F + var31, (var41 + 0.0F) * 0.00390625F + var32)
                            .color(var18, var19, var20, 0.8F)
                            .normal(0.0F, 1.0F, 0.0F)
                            .endVertex();
                    }

                    if (var52 > -1) {
                        for (int var44 = 0; var44 < 8; var44++) {
                            var5.pos(var42 + var44 + 0.0F, var14 + 0.0F, var43 + 8.0F)
                                .tex((var40 + var44 + 0.5F) * 0.00390625F + var31, (var41 + 8.0F) * 0.00390625F + var32)
                                .color(var49, var50, var51, 0.8F)
                                .normal(-1.0F, 0.0F, 0.0F)
                                .endVertex();
                            var5.pos(var42 + var44 + 0.0F, var14 + 4.0F, var43 + 8.0F)
                                .tex((var40 + var44 + 0.5F) * 0.00390625F + var31, (var41 + 8.0F) * 0.00390625F + var32)
                                .color(var49, var50, var51, 0.8F)
                                .normal(-1.0F, 0.0F, 0.0F)
                                .endVertex();
                            var5.pos(var42 + var44 + 0.0F, var14 + 4.0F, var43 + 0.0F)
                                .tex((var40 + var44 + 0.5F) * 0.00390625F + var31, (var41 + 0.0F) * 0.00390625F + var32)
                                .color(var49, var50, var51, 0.8F)
                                .normal(-1.0F, 0.0F, 0.0F)
                                .endVertex();
                            var5.pos(var42 + var44 + 0.0F, var14 + 0.0F, var43 + 0.0F)
                                .tex((var40 + var44 + 0.5F) * 0.00390625F + var31, (var41 + 0.0F) * 0.00390625F + var32)
                                .color(var49, var50, var51, 0.8F)
                                .normal(-1.0F, 0.0F, 0.0F)
                                .endVertex();
                        }
                    }

                    if (var52 <= 1) {
                        for (int var53 = 0; var53 < 8; var53++) {
                            var5.pos(var42 + var53 + 1.0F - 9.765625E-4F, var14 + 0.0F, var43 + 8.0F)
                                .tex((var40 + var53 + 0.5F) * 0.00390625F + var31, (var41 + 8.0F) * 0.00390625F + var32)
                                .color(var49, var50, var51, 0.8F)
                                .normal(1.0F, 0.0F, 0.0F)
                                .endVertex();
                            var5.pos(var42 + var53 + 1.0F - 9.765625E-4F, var14 + 4.0F, var43 + 8.0F)
                                .tex((var40 + var53 + 0.5F) * 0.00390625F + var31, (var41 + 8.0F) * 0.00390625F + var32)
                                .color(var49, var50, var51, 0.8F)
                                .normal(1.0F, 0.0F, 0.0F)
                                .endVertex();
                            var5.pos(var42 + var53 + 1.0F - 9.765625E-4F, var14 + 4.0F, var43 + 0.0F)
                                .tex((var40 + var53 + 0.5F) * 0.00390625F + var31, (var41 + 0.0F) * 0.00390625F + var32)
                                .color(var49, var50, var51, 0.8F)
                                .normal(1.0F, 0.0F, 0.0F)
                                .endVertex();
                            var5.pos(var42 + var53 + 1.0F - 9.765625E-4F, var14 + 0.0F, var43 + 0.0F)
                                .tex((var40 + var53 + 0.5F) * 0.00390625F + var31, (var41 + 0.0F) * 0.00390625F + var32)
                                .color(var49, var50, var51, 0.8F)
                                .normal(1.0F, 0.0F, 0.0F)
                                .endVertex();
                        }
                    }

                    if (var39 > -1) {
                        for (int var54 = 0; var54 < 8; var54++) {
                            var5.pos(var42 + 0.0F, var14 + 4.0F, var43 + var54 + 0.0F)
                                .tex((var40 + 0.0F) * 0.00390625F + var31, (var41 + var54 + 0.5F) * 0.00390625F + var32)
                                .color(var27, var28, var29, 0.8F)
                                .normal(0.0F, 0.0F, -1.0F)
                                .endVertex();
                            var5.pos(var42 + 8.0F, var14 + 4.0F, var43 + var54 + 0.0F)
                                .tex((var40 + 8.0F) * 0.00390625F + var31, (var41 + var54 + 0.5F) * 0.00390625F + var32)
                                .color(var27, var28, var29, 0.8F)
                                .normal(0.0F, 0.0F, -1.0F)
                                .endVertex();
                            var5.pos(var42 + 8.0F, var14 + 0.0F, var43 + var54 + 0.0F)
                                .tex((var40 + 8.0F) * 0.00390625F + var31, (var41 + var54 + 0.5F) * 0.00390625F + var32)
                                .color(var27, var28, var29, 0.8F)
                                .normal(0.0F, 0.0F, -1.0F)
                                .endVertex();
                            var5.pos(var42 + 0.0F, var14 + 0.0F, var43 + var54 + 0.0F)
                                .tex((var40 + 0.0F) * 0.00390625F + var31, (var41 + var54 + 0.5F) * 0.00390625F + var32)
                                .color(var27, var28, var29, 0.8F)
                                .normal(0.0F, 0.0F, -1.0F)
                                .endVertex();
                        }
                    }

                    if (var39 <= 1) {
                        for (int var55 = 0; var55 < 8; var55++) {
                            var5.pos(var42 + 0.0F, var14 + 4.0F, var43 + var55 + 1.0F - 9.765625E-4F)
                                .tex((var40 + 0.0F) * 0.00390625F + var31, (var41 + var55 + 0.5F) * 0.00390625F + var32)
                                .color(var27, var28, var29, 0.8F)
                                .normal(0.0F, 0.0F, 1.0F)
                                .endVertex();
                            var5.pos(var42 + 8.0F, var14 + 4.0F, var43 + var55 + 1.0F - 9.765625E-4F)
                                .tex((var40 + 8.0F) * 0.00390625F + var31, (var41 + var55 + 0.5F) * 0.00390625F + var32)
                                .color(var27, var28, var29, 0.8F)
                                .normal(0.0F, 0.0F, 1.0F)
                                .endVertex();
                            var5.pos(var42 + 8.0F, var14 + 0.0F, var43 + var55 + 1.0F - 9.765625E-4F)
                                .tex((var40 + 8.0F) * 0.00390625F + var31, (var41 + var55 + 0.5F) * 0.00390625F + var32)
                                .color(var27, var28, var29, 0.8F)
                                .normal(0.0F, 0.0F, 1.0F)
                                .endVertex();
                            var5.pos(var42 + 0.0F, var14 + 0.0F, var43 + var55 + 1.0F - 9.765625E-4F)
                                .tex((var40 + 0.0F) * 0.00390625F + var31, (var41 + var55 + 0.5F) * 0.00390625F + var32)
                                .color(var27, var28, var29, 0.8F)
                                .normal(0.0F, 0.0F, 1.0F)
                                .endVertex();
                        }
                    }

                    var4.draw();
                }
            }

            this.cloudRenderer.endUpdateGlList();
        }

        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.disableBlend();
        GlStateManager.enableCull();
    }

    public void updateChunks(long par0) {
        if (NothiriumRenderer.isEnabled(this.mc.gameSettings)) {
            this.displayListEntitiesDirty = this.displayListEntitiesDirty | NothiriumRenderer.updateChunks(par0);
        } else {
            this.displayListEntitiesDirty = this.displayListEntitiesDirty | this.renderDispatcher.runChunkUploads(par0);
            if (this.chunksToUpdateForced.size() > 0) {
                Iterator var3 = this.chunksToUpdateForced.iterator();

                while (var3.hasNext()) {
                    RenderChunk var4 = (RenderChunk)var3.next();
                    if (!this.renderDispatcher.updateChunkLater(var4)) {
                        break;
                    }

                    var4.setNeedsUpdate(false);
                    var3.remove();
                    this.chunksToUpdate.remove(var4);
                    this.chunksToResortTransparency.remove(var4);
                }
            }

            if (this.chunksToResortTransparency.size() > 0) {
                Iterator var12 = this.chunksToResortTransparency.iterator();
                if (var12.hasNext()) {
                    RenderChunk var14 = (RenderChunk)var12.next();
                    if (this.renderDispatcher.updateTransparencyLater(var14)) {
                        var12.remove();
                    }
                }
            }

            double var13 = 0.0;
            int var5 = Config.getUpdatesPerFrame();
            if (!this.chunksToUpdate.isEmpty()) {
                Iterator var6 = this.chunksToUpdate.iterator();

                while (var6.hasNext()) {
                    RenderChunk var7 = (RenderChunk)var6.next();
                    boolean var8 = var7.isChunkRegionEmpty();
                    boolean var9;
                    if (var8) {
                        var9 = this.renderDispatcher.updateChunkNow(var7);
                    } else {
                        var9 = this.renderDispatcher.updateChunkLater(var7);
                    }

                    if (!var9) {
                        break;
                    }

                    var7.setNeedsUpdate(false);
                    var6.remove();
                    if (!var8) {
                        double var10 = 2.0 * RenderChunkUtils.getRelativeBufferSize(var7);
                        var13 += var10;
                        if (var13 > var5) {
                            break;
                        }
                    }
                }
            }
        }
    }

    public void renderWorldBorder(Entity par0, float par1) {
        Tessellator var3 = Tessellator.getInstance();
        WorldRenderer var4 = var3.getWorldRenderer();
        WorldBorder var5 = this.theWorld.getWorldBorder();
        double var6 = this.mc.gameSettings.renderDistanceChunks * 16;
        if (par0.posX >= var5.maxX() - var6
            || par0.posX <= var5.minX() + var6
            || par0.posZ >= var5.maxZ() - var6
            || par0.posZ <= var5.minZ() + var6) {
            if (Config.isShaders()) {
                Shaders.pushProgram();
                Shaders.useProgram(Shaders.ProgramTexturedLit);
            }

            double var8 = 1.0 - var5.getClosestDistance(par0) / var6;
            var8 = Math.pow(var8, 4.0);
            double var10 = par0.lastTickPosX + (par0.posX - par0.lastTickPosX) * par1;
            double var12 = par0.lastTickPosY + (par0.posY - par0.lastTickPosY) * par1;
            double var14 = par0.lastTickPosZ + (par0.posZ - par0.lastTickPosZ) * par1;
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 1, 1, 0);
            this.renderEngine.bindTexture(locationForcefieldPng);
            GlStateManager.depthMask(false);
            GlStateManager.pushMatrix();
            int var16 = var5.getStatus().getID();
            float var17 = (var16 >> 16 & 0xFF) / 255.0F;
            float var18 = (var16 >> 8 & 0xFF) / 255.0F;
            float var19 = (var16 & 0xFF) / 255.0F;
            GlStateManager.color(var17, var18, var19, (float)var8);
            GlStateManager.doPolygonOffset(-3.0F, -3.0F);
            GlStateManager.enablePolygonOffset();
            GlStateManager.alphaFunc(516, 0.1F);
            GlStateManager.enableAlpha();
            GlStateManager.disableCull();
            float var20 = (float)(Minecraft.getSystemTime() % 3000L) / 3000.0F;
            float var21 = 0.0F;
            float var22 = 0.0F;
            float var23 = 128.0F;
            var4.begin(7, DefaultVertexFormats.POSITION_TEX);
            var4.setTranslation(-var10, -var12, -var14);
            double var24 = Math.max(MathHelper.floor_double(var14 - var6), var5.minZ());
            double var26 = Math.min(MathHelper.ceiling_double_int(var14 + var6), var5.maxZ());
            if (var10 > var5.maxX() - var6) {
                float var28 = 0.0F;

                for (double var29 = var24; var29 < var26; var28 += 0.5F) {
                    double var31 = Math.min(1.0, var26 - var29);
                    float var33 = (float)var31 * 0.5F;
                    var4.pos(var5.maxX(), 256.0, var29).tex(var20 + var28, var20 + 0.0F).endVertex();
                    var4.pos(var5.maxX(), 256.0, var29 + var31).tex(var20 + var33 + var28, var20 + 0.0F).endVertex();
                    var4.pos(var5.maxX(), 0.0, var29 + var31).tex(var20 + var33 + var28, var20 + 128.0F).endVertex();
                    var4.pos(var5.maxX(), 0.0, var29).tex(var20 + var28, var20 + 128.0F).endVertex();
                    var29++;
                }
            }

            if (var10 < var5.minX() + var6) {
                float var37 = 0.0F;

                for (double var40 = var24; var40 < var26; var37 += 0.5F) {
                    double var43 = Math.min(1.0, var26 - var40);
                    float var46 = (float)var43 * 0.5F;
                    var4.pos(var5.minX(), 256.0, var40).tex(var20 + var37, var20 + 0.0F).endVertex();
                    var4.pos(var5.minX(), 256.0, var40 + var43).tex(var20 + var46 + var37, var20 + 0.0F).endVertex();
                    var4.pos(var5.minX(), 0.0, var40 + var43).tex(var20 + var46 + var37, var20 + 128.0F).endVertex();
                    var4.pos(var5.minX(), 0.0, var40).tex(var20 + var37, var20 + 128.0F).endVertex();
                    var40++;
                }
            }

            var24 = Math.max(MathHelper.floor_double(var10 - var6), var5.minX());
            var26 = Math.min(MathHelper.ceiling_double_int(var10 + var6), var5.maxX());
            if (var14 > var5.maxZ() - var6) {
                float var38 = 0.0F;

                for (double var41 = var24; var41 < var26; var38 += 0.5F) {
                    double var44 = Math.min(1.0, var26 - var41);
                    float var47 = (float)var44 * 0.5F;
                    var4.pos(var41, 256.0, var5.maxZ()).tex(var20 + var38, var20 + 0.0F).endVertex();
                    var4.pos(var41 + var44, 256.0, var5.maxZ()).tex(var20 + var47 + var38, var20 + 0.0F).endVertex();
                    var4.pos(var41 + var44, 0.0, var5.maxZ()).tex(var20 + var47 + var38, var20 + 128.0F).endVertex();
                    var4.pos(var41, 0.0, var5.maxZ()).tex(var20 + var38, var20 + 128.0F).endVertex();
                    var41++;
                }
            }

            if (var14 < var5.minZ() + var6) {
                float var39 = 0.0F;

                for (double var42 = var24; var42 < var26; var39 += 0.5F) {
                    double var45 = Math.min(1.0, var26 - var42);
                    float var48 = (float)var45 * 0.5F;
                    var4.pos(var42, 256.0, var5.minZ()).tex(var20 + var39, var20 + 0.0F).endVertex();
                    var4.pos(var42 + var45, 256.0, var5.minZ()).tex(var20 + var48 + var39, var20 + 0.0F).endVertex();
                    var4.pos(var42 + var45, 0.0, var5.minZ()).tex(var20 + var48 + var39, var20 + 128.0F).endVertex();
                    var4.pos(var42, 0.0, var5.minZ()).tex(var20 + var39, var20 + 128.0F).endVertex();
                    var42++;
                }
            }

            var3.draw();
            var4.setTranslation(0.0, 0.0, 0.0);
            GlStateManager.enableCull();
            GlStateManager.disableAlpha();
            GlStateManager.doPolygonOffset(0.0F, 0.0F);
            GlStateManager.disablePolygonOffset();
            GlStateManager.enableAlpha();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.disableBlend();
            GlStateManager.popMatrix();
            GlStateManager.depthMask(true);
            if (Config.isShaders()) {
                Shaders.popProgram();
            }
        }
    }

    private void preRenderDamagedBlocks() {
        GlStateManager.tryBlendFuncSeparate(774, 768, 1, 0);
        GlStateManager.enableBlend();
        GlStateManager.color(1.0F, 1.0F, 1.0F, 0.5F);
        if (Fixes.cullingFix) {
            GlStateManager.doPolygonOffset(-1.0F, -10.0F);
        } else {
            GlStateManager.doPolygonOffset(-3.0F, -3.0F);
        }

        GlStateManager.enablePolygonOffset();
        GlStateManager.alphaFunc(516, 0.1F);
        GlStateManager.enableAlpha();
        GlStateManager.pushMatrix();
        if (Config.isShaders()) {
            ShadersRender.beginBlockDamage();
        }
    }

    private void postRenderDamagedBlocks() {
        GlStateManager.disableAlpha();
        GlStateManager.doPolygonOffset(0.0F, 0.0F);
        GlStateManager.disablePolygonOffset();
        GlStateManager.enableAlpha();
        GlStateManager.depthMask(true);
        GlStateManager.popMatrix();
        if (Config.isShaders()) {
            ShadersRender.endBlockDamage();
        }
    }

    public void drawBlockDamageTexture(Tessellator par0, WorldRenderer par1, Entity par2, float par3) {
        double var5 = par2.lastTickPosX + (par2.posX - par2.lastTickPosX) * par3;
        double var7 = par2.lastTickPosY + (par2.posY - par2.lastTickPosY) * par3;
        double var9 = par2.lastTickPosZ + (par2.posZ - par2.lastTickPosZ) * par3;
        if (!this.damagedBlocks.isEmpty()) {
            this.renderEngine.bindTexture(TextureMap.locationBlocksTexture);
            this.preRenderDamagedBlocks();
            par1.begin(7, DefaultVertexFormats.BLOCK);
            par1.setTranslation(-var5, -var7, -var9);
            par1.noColor();
            Iterator var11 = this.damagedBlocks.values().iterator();

            while (var11.hasNext()) {
                DestroyBlockProgress var12 = (DestroyBlockProgress)var11.next();
                BlockPos var13 = var12.getPosition();
                double var14 = var13.getX() - var5;
                double var16 = var13.getY() - var7;
                double var18 = var13.getZ() - var9;
                Block var20 = this.theWorld.getBlockState(var13).getBlock();
                boolean var21 = !(var20 instanceof BlockChest)
                    && !(var20 instanceof BlockEnderChest)
                    && !(var20 instanceof BlockSign)
                    && !(var20 instanceof BlockSkull);
                if (var21) {
                    if (var14 * var14 + var16 * var16 + var18 * var18 > 1024.0) {
                        var11.remove();
                    } else {
                        IBlockState var22 = this.theWorld.getBlockState(var13);
                        if (var22.getBlock().getMaterial() != Material.air) {
                            int var23 = var12.getPartialBlockDamage();
                            TextureAtlasSprite var24 = this.destroyBlockIcons[var23];
                            BlockRendererDispatcher var25 = this.mc.getBlockRendererDispatcher();
                            var25.renderBlockDamage(var22, var13, var24, this.theWorld);
                        }
                    }
                }
            }

            par0.draw();
            par1.setTranslation(0.0, 0.0, 0.0);
            this.postRenderDamagedBlocks();
        }
    }

    public void drawSelectionBox(EntityPlayer par0, MovingObjectPosition par1, int par2, float par3) {
        if (par2 == 0 && par1.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.color(0.0F, 0.0F, 0.0F, 0.4F);
            GL11.glLineWidth(2.0F);
            GlStateManager.disableTexture2D();
            if (Config.isShaders()) {
                Shaders.disableTexture2D();
            }

            GlStateManager.depthMask(false);
            float var5 = 0.002F;
            BlockPos var6 = par1.getBlockPos();
            if (!Flight.hiddenBlocks.contains(var6)) {
                Block var7 = this.theWorld.getBlockState(var6).getBlock();
                if (var7.getMaterial() != Material.air && this.theWorld.getWorldBorder().contains(var6)) {
                    var7.setBlockBoundsBasedOnState(this.theWorld, var6);
                    double var8 = par0.lastTickPosX + (par0.posX - par0.lastTickPosX) * par3;
                    double var10 = par0.lastTickPosY + (par0.posY - par0.lastTickPosY) * par3;
                    double var12 = par0.lastTickPosZ + (par0.posZ - par0.lastTickPosZ) * par3;
                    AxisAlignedBB var14 = var7.getSelectedBoundingBox(this.theWorld, var6);
                    Block.EnumOffsetType var15 = var7.getOffsetType();
                    if (var15 != Block.EnumOffsetType.NONE) {
                        var14 = BlockModelUtils.getOffsetBoundingBox(var14, var15, var6);
                    }

                    drawSelectionBoundingBox(var14.expand(0.002F, 0.002F, 0.002F).offset(-var8, -var10, -var12));
                }
            }

            GlStateManager.depthMask(true);
            GlStateManager.enableTexture2D();
            if (Config.isShaders()) {
                Shaders.enableTexture2D();
            }

            GlStateManager.disableBlend();
        }
    }

    public static void renderCustomBoundingBox(AxisAlignedBB par0, boolean par1, boolean par2) {
        if (par1) {
            GL11.glBegin(3);
            GL11.glVertex3d(par0.minX, par0.minY, par0.minZ);
            GL11.glVertex3d(par0.maxX, par0.minY, par0.minZ);
            GL11.glVertex3d(par0.maxX, par0.minY, par0.maxZ);
            GL11.glVertex3d(par0.minX, par0.minY, par0.maxZ);
            GL11.glVertex3d(par0.minX, par0.minY, par0.minZ);
            GL11.glEnd();
            GL11.glBegin(3);
            GL11.glVertex3d(par0.minX, par0.maxY, par0.minZ);
            GL11.glVertex3d(par0.maxX, par0.maxY, par0.minZ);
            GL11.glVertex3d(par0.maxX, par0.maxY, par0.maxZ);
            GL11.glVertex3d(par0.minX, par0.maxY, par0.maxZ);
            GL11.glVertex3d(par0.minX, par0.maxY, par0.minZ);
            GL11.glEnd();
            GL11.glBegin(1);
            GL11.glVertex3d(par0.minX, par0.minY, par0.minZ);
            GL11.glVertex3d(par0.minX, par0.maxY, par0.minZ);
            GL11.glVertex3d(par0.maxX, par0.minY, par0.minZ);
            GL11.glVertex3d(par0.maxX, par0.maxY, par0.minZ);
            GL11.glVertex3d(par0.maxX, par0.minY, par0.maxZ);
            GL11.glVertex3d(par0.maxX, par0.maxY, par0.maxZ);
            GL11.glVertex3d(par0.minX, par0.minY, par0.maxZ);
            GL11.glVertex3d(par0.minX, par0.maxY, par0.maxZ);
            GL11.glEnd();
        }

        if (par2) {
            GL11.glBegin(7);
            GL11.glVertex3d(par0.minX, par0.minY, par0.minZ);
            GL11.glVertex3d(par0.minX, par0.maxY, par0.minZ);
            GL11.glVertex3d(par0.maxX, par0.minY, par0.minZ);
            GL11.glVertex3d(par0.maxX, par0.maxY, par0.minZ);
            GL11.glVertex3d(par0.maxX, par0.minY, par0.maxZ);
            GL11.glVertex3d(par0.maxX, par0.maxY, par0.maxZ);
            GL11.glVertex3d(par0.minX, par0.minY, par0.maxZ);
            GL11.glVertex3d(par0.minX, par0.maxY, par0.maxZ);
            GL11.glEnd();
            GL11.glBegin(7);
            GL11.glVertex3d(par0.maxX, par0.maxY, par0.minZ);
            GL11.glVertex3d(par0.maxX, par0.minY, par0.minZ);
            GL11.glVertex3d(par0.minX, par0.maxY, par0.minZ);
            GL11.glVertex3d(par0.minX, par0.minY, par0.minZ);
            GL11.glVertex3d(par0.minX, par0.maxY, par0.maxZ);
            GL11.glVertex3d(par0.minX, par0.minY, par0.maxZ);
            GL11.glVertex3d(par0.maxX, par0.maxY, par0.maxZ);
            GL11.glVertex3d(par0.maxX, par0.minY, par0.maxZ);
            GL11.glEnd();
            GL11.glBegin(7);
            GL11.glVertex3d(par0.minX, par0.maxY, par0.minZ);
            GL11.glVertex3d(par0.maxX, par0.maxY, par0.minZ);
            GL11.glVertex3d(par0.maxX, par0.maxY, par0.maxZ);
            GL11.glVertex3d(par0.minX, par0.maxY, par0.maxZ);
            GL11.glVertex3d(par0.minX, par0.maxY, par0.minZ);
            GL11.glVertex3d(par0.minX, par0.maxY, par0.maxZ);
            GL11.glVertex3d(par0.maxX, par0.maxY, par0.maxZ);
            GL11.glVertex3d(par0.maxX, par0.maxY, par0.minZ);
            GL11.glEnd();
            GL11.glBegin(7);
            GL11.glVertex3d(par0.minX, par0.minY, par0.minZ);
            GL11.glVertex3d(par0.maxX, par0.minY, par0.minZ);
            GL11.glVertex3d(par0.maxX, par0.minY, par0.maxZ);
            GL11.glVertex3d(par0.minX, par0.minY, par0.maxZ);
            GL11.glVertex3d(par0.minX, par0.minY, par0.minZ);
            GL11.glVertex3d(par0.minX, par0.minY, par0.maxZ);
            GL11.glVertex3d(par0.maxX, par0.minY, par0.maxZ);
            GL11.glVertex3d(par0.maxX, par0.minY, par0.minZ);
            GL11.glEnd();
            GL11.glBegin(7);
            GL11.glVertex3d(par0.minX, par0.minY, par0.minZ);
            GL11.glVertex3d(par0.minX, par0.maxY, par0.minZ);
            GL11.glVertex3d(par0.minX, par0.minY, par0.maxZ);
            GL11.glVertex3d(par0.minX, par0.maxY, par0.maxZ);
            GL11.glVertex3d(par0.maxX, par0.minY, par0.maxZ);
            GL11.glVertex3d(par0.maxX, par0.maxY, par0.maxZ);
            GL11.glVertex3d(par0.maxX, par0.minY, par0.minZ);
            GL11.glVertex3d(par0.maxX, par0.maxY, par0.minZ);
            GL11.glEnd();
            GL11.glBegin(7);
            GL11.glVertex3d(par0.minX, par0.maxY, par0.maxZ);
            GL11.glVertex3d(par0.minX, par0.minY, par0.maxZ);
            GL11.glVertex3d(par0.minX, par0.maxY, par0.minZ);
            GL11.glVertex3d(par0.minX, par0.minY, par0.minZ);
            GL11.glVertex3d(par0.maxX, par0.maxY, par0.minZ);
            GL11.glVertex3d(par0.maxX, par0.minY, par0.minZ);
            GL11.glVertex3d(par0.maxX, par0.maxY, par0.maxZ);
            GL11.glVertex3d(par0.maxX, par0.minY, par0.maxZ);
            GL11.glEnd();
        }
    }

    public static void drawSelectionBoundingBox(AxisAlignedBB par0) {
        Tessellator var1 = Tessellator.getInstance();
        WorldRenderer var2 = var1.getWorldRenderer();
        var2.begin(3, DefaultVertexFormats.POSITION);
        var2.pos(par0.minX, par0.minY, par0.minZ).endVertex();
        var2.pos(par0.maxX, par0.minY, par0.minZ).endVertex();
        var2.pos(par0.maxX, par0.minY, par0.maxZ).endVertex();
        var2.pos(par0.minX, par0.minY, par0.maxZ).endVertex();
        var2.pos(par0.minX, par0.minY, par0.minZ).endVertex();
        var1.draw();
        var2.begin(3, DefaultVertexFormats.POSITION);
        var2.pos(par0.minX, par0.maxY, par0.minZ).endVertex();
        var2.pos(par0.maxX, par0.maxY, par0.minZ).endVertex();
        var2.pos(par0.maxX, par0.maxY, par0.maxZ).endVertex();
        var2.pos(par0.minX, par0.maxY, par0.maxZ).endVertex();
        var2.pos(par0.minX, par0.maxY, par0.minZ).endVertex();
        var1.draw();
        var2.begin(1, DefaultVertexFormats.POSITION);
        var2.pos(par0.minX, par0.minY, par0.minZ).endVertex();
        var2.pos(par0.minX, par0.maxY, par0.minZ).endVertex();
        var2.pos(par0.maxX, par0.minY, par0.minZ).endVertex();
        var2.pos(par0.maxX, par0.maxY, par0.minZ).endVertex();
        var2.pos(par0.maxX, par0.minY, par0.maxZ).endVertex();
        var2.pos(par0.maxX, par0.maxY, par0.maxZ).endVertex();
        var2.pos(par0.minX, par0.minY, par0.maxZ).endVertex();
        var2.pos(par0.minX, par0.maxY, par0.maxZ).endVertex();
        var1.draw();
    }

    public static void drawOutlinedBoundingBox(AxisAlignedBB par0, int par1, int par2, int par3, int par4) {
        Tessellator var5 = Tessellator.getInstance();
        WorldRenderer var6 = var5.getWorldRenderer();
        var6.begin(3, DefaultVertexFormats.POSITION_COLOR);
        var6.pos(par0.minX, par0.minY, par0.minZ).color(par1, par2, par3, par4).endVertex();
        var6.pos(par0.maxX, par0.minY, par0.minZ).color(par1, par2, par3, par4).endVertex();
        var6.pos(par0.maxX, par0.minY, par0.maxZ).color(par1, par2, par3, par4).endVertex();
        var6.pos(par0.minX, par0.minY, par0.maxZ).color(par1, par2, par3, par4).endVertex();
        var6.pos(par0.minX, par0.minY, par0.minZ).color(par1, par2, par3, par4).endVertex();
        var5.draw();
        var6.begin(3, DefaultVertexFormats.POSITION_COLOR);
        var6.pos(par0.minX, par0.maxY, par0.minZ).color(par1, par2, par3, par4).endVertex();
        var6.pos(par0.maxX, par0.maxY, par0.minZ).color(par1, par2, par3, par4).endVertex();
        var6.pos(par0.maxX, par0.maxY, par0.maxZ).color(par1, par2, par3, par4).endVertex();
        var6.pos(par0.minX, par0.maxY, par0.maxZ).color(par1, par2, par3, par4).endVertex();
        var6.pos(par0.minX, par0.maxY, par0.minZ).color(par1, par2, par3, par4).endVertex();
        var5.draw();
        var6.begin(1, DefaultVertexFormats.POSITION_COLOR);
        var6.pos(par0.minX, par0.minY, par0.minZ).color(par1, par2, par3, par4).endVertex();
        var6.pos(par0.minX, par0.maxY, par0.minZ).color(par1, par2, par3, par4).endVertex();
        var6.pos(par0.maxX, par0.minY, par0.minZ).color(par1, par2, par3, par4).endVertex();
        var6.pos(par0.maxX, par0.maxY, par0.minZ).color(par1, par2, par3, par4).endVertex();
        var6.pos(par0.maxX, par0.minY, par0.maxZ).color(par1, par2, par3, par4).endVertex();
        var6.pos(par0.maxX, par0.maxY, par0.maxZ).color(par1, par2, par3, par4).endVertex();
        var6.pos(par0.minX, par0.minY, par0.maxZ).color(par1, par2, par3, par4).endVertex();
        var6.pos(par0.minX, par0.maxY, par0.maxZ).color(par1, par2, par3, par4).endVertex();
        var5.draw();
    }

    private void markBlocksForUpdate(int par0, int par1, int par2, int par3, int par4, int par5) {
        if (NothiriumRenderer.isEnabled(this.mc.gameSettings)) {
            NothiriumRenderer.markBlocksForUpdate(par0, par1, par2, par3, par4, par5);
        } else if (this.viewFrustum != null) {
            this.viewFrustum.markBlocksForUpdate(par0, par1, par2, par3, par4, par5);
        }
    }

    @Override
    public void markBlockForUpdate(BlockPos par0) {
        int var2 = par0.getX();
        int var3 = par0.getY();
        int var4 = par0.getZ();
        this.markBlocksForUpdate(var2 - 1, var3 - 1, var4 - 1, var2 + 1, var3 + 1, var4 + 1);
    }

    @Override
    public void notifyLightSet(BlockPos par0) {
        int var2 = par0.getX();
        int var3 = par0.getY();
        int var4 = par0.getZ();
        this.markBlocksForUpdate(var2 - 1, var3 - 1, var4 - 1, var2 + 1, var3 + 1, var4 + 1);
    }

    @Override
    public void markBlockRangeForRenderUpdate(int par0, int par1, int par2, int par3, int par4, int par5) {
        this.markBlocksForUpdate(par0 - 1, par1 - 1, par2 - 1, par3 + 1, par4 + 1, par5 + 1);
    }

    @Override
    public void playRecord(String par0, BlockPos par1) {
        ISound var3 = this.mapSoundPositions.get(par1);
        if (var3 != null) {
            this.mc.getSoundHandler().stopSound(var3);
            this.mapSoundPositions.remove(par1);
        }

        if (par0 != null) {
            ItemRecord var4 = ItemRecord.getRecord(par0);
            if (var4 != null) {
                this.mc.ingameGUI.setRecordPlayingMessage(var4.getRecordNameLocal());
            }

            PositionedSoundRecord var5 = PositionedSoundRecord.create(
                new ResourceLocation(par0), par1.getX(), par1.getY(), par1.getZ()
            );
            this.mapSoundPositions.put(par1, var5);
            this.mc.getSoundHandler().playSound(var5);
        }
    }

    @Override
    public void playSound(String par0, double par1, double par2, double par3, float par4, float par5) {
    }

    @Override
    public void playSoundToNearExcept(
        EntityPlayer par0, String par1, double par2, double par3, double par4, float par5, float par6
    ) {
    }

    @Override
    public void spawnParticle(
        int par0,
        boolean par1,
        double par2,
        double par3,
        double par4,
        double par5,
        double par6,
        double par7,
        int... par8
    ) {
        try {
            this.spawnEntityFX(par0, par1, par2, par4, par6, (double)par8, par6, par7, par8);
        } catch (Throwable var19) {
            CrashReport var17 = CrashReport.makeCrashReport(var19, "Exception while adding particle");
            CrashReportCategory var18 = var17.makeCategory("Particle being added");
            var18.addCrashSection("ID", par0);
            if (par8 != null) {
                var18.addCrashSection("Parameters", par8);
            }

            var18.addCrashSectionCallable("Position", new Callable<String>() {
                public String call() throws Exception {
                    return CrashReportCategory.getCoordinateInfo(par2, par4, par6);
                }
            });
            throw new ReportedException(var17);
        }
    }

    private void spawnParticle(
        EnumParticleTypes par0,
        double par1,
        double par2,
        double par3,
        double par4,
        double par5,
        double par6,
        int... par7
    ) {
        this.spawnParticle(
            par0.getParticleID(), par0.getShouldIgnoreRange(), par1, par3, par5, (double)par7, par5, par6, par7
        );
    }

    private EntityFX spawnEntityFX(
        int par0,
        boolean par1,
        double par2,
        double par3,
        double par4,
        double par5,
        double par6,
        double par7,
        int... par8
    ) {
        if (this.mc != null && this.mc.getRenderViewEntity() != null && this.mc.effectRenderer != null) {
            int var16 = this.mc.gameSettings.particleSetting;
            if (var16 == 1 && this.theWorld.rand.nextInt(3) == 0) {
                var16 = 2;
            }

            double var17 = this.mc.getRenderViewEntity().posX - par2;
            double var19 = this.mc.getRenderViewEntity().posY - par4;
            double var21 = this.mc.getRenderViewEntity().posZ - par6;
            if (par0 == EnumParticleTypes.EXPLOSION_HUGE.getParticleID() && !Config.isAnimatedExplosion()) {
                return null;
            }

            if (par0 == EnumParticleTypes.EXPLOSION_LARGE.getParticleID() && !Config.isAnimatedExplosion()) {
                return null;
            }

            if (par0 == EnumParticleTypes.EXPLOSION_NORMAL.getParticleID() && !Config.isAnimatedExplosion()) {
                return null;
            }

            if (par0 == EnumParticleTypes.SUSPENDED.getParticleID() && !Config.isWaterParticles()) {
                return null;
            }

            if (par0 == EnumParticleTypes.SUSPENDED_DEPTH.getParticleID() && !Config.isVoidParticles()) {
                return null;
            }

            if (par0 == EnumParticleTypes.SMOKE_NORMAL.getParticleID() && !Config.isAnimatedSmoke()) {
                return null;
            }

            if (par0 == EnumParticleTypes.SMOKE_LARGE.getParticleID() && !Config.isAnimatedSmoke()) {
                return null;
            }

            if (par0 == EnumParticleTypes.SPELL_MOB.getParticleID() && !Config.isPotionParticles()) {
                return null;
            }

            if (par0 == EnumParticleTypes.SPELL_MOB_AMBIENT.getParticleID() && !Config.isPotionParticles()) {
                return null;
            }

            if (par0 == EnumParticleTypes.SPELL.getParticleID() && !Config.isPotionParticles()) {
                return null;
            }

            if (par0 == EnumParticleTypes.SPELL_INSTANT.getParticleID() && !Config.isPotionParticles()) {
                return null;
            }

            if (par0 == EnumParticleTypes.SPELL_WITCH.getParticleID() && !Config.isPotionParticles()) {
                return null;
            }

            if (par0 == EnumParticleTypes.PORTAL.getParticleID() && !Config.isPortalParticles()) {
                return null;
            }

            if (par0 == EnumParticleTypes.FLAME.getParticleID() && !Config.isAnimatedFlame()) {
                return null;
            }

            if (par0 == EnumParticleTypes.REDSTONE.getParticleID() && !Config.isAnimatedRedstone()) {
                return null;
            }

            if (par0 == EnumParticleTypes.DRIP_WATER.getParticleID() && !Config.isDrippingWaterLava()) {
                return null;
            }

            if (par0 == EnumParticleTypes.DRIP_LAVA.getParticleID() && !Config.isDrippingWaterLava()) {
                return null;
            }

            if (par0 == EnumParticleTypes.FIREWORKS_SPARK.getParticleID() && !Config.isFireworkParticles()) {
                return null;
            }

            if (!par1) {
                double var23 = 256.0;
                if (par0 == EnumParticleTypes.CRIT.getParticleID()) {
                    var23 = 38416.0;
                }

                if (var17 * var17 + var19 * var19 + var21 * var21 > var23) {
                    return null;
                }

                if (var16 > 1) {
                    return null;
                }
            }

            EntityFX var25 = this.mc
                .effectRenderer
                .spawnEffectParticle(par0, par2, par4, par6, (double)par8, par6, par7, par8);
            if (par0 == EnumParticleTypes.WATER_BUBBLE.getParticleID()) {
                CustomColors.updateWaterFX(var25, this.theWorld, par2, par4, par6, this.renderEnv);
            }

            if (par0 == EnumParticleTypes.WATER_SPLASH.getParticleID()) {
                CustomColors.updateWaterFX(var25, this.theWorld, par2, par4, par6, this.renderEnv);
            }

            if (par0 == EnumParticleTypes.WATER_DROP.getParticleID()) {
                CustomColors.updateWaterFX(var25, this.theWorld, par2, par4, par6, this.renderEnv);
            }

            if (par0 == EnumParticleTypes.TOWN_AURA.getParticleID()) {
                CustomColors.updateMyceliumFX(var25);
            }

            if (par0 == EnumParticleTypes.PORTAL.getParticleID()) {
                CustomColors.updatePortalFX(var25);
            }

            if (par0 == EnumParticleTypes.REDSTONE.getParticleID()) {
                CustomColors.updateReddustFX(var25, this.theWorld, par2, par4, par6);
            }

            return var25;
        } else {
            return null;
        }
    }

    @Override
    public void onEntityAdded(Entity par0) {
        RandomEntities.entityLoaded(par0, this.theWorld);
        if (Config.isDynamicLights()) {
            DynamicLights.entityAdded(par0, this);
        }
    }

    @Override
    public void onEntityRemoved(Entity par0) {
        RandomEntities.entityUnloaded(par0, this.theWorld);
        if (Config.isDynamicLights()) {
            DynamicLights.entityRemoved(par0, this);
        }
    }

    public void deleteAllDisplayLists() {
    }

    @Override
    public void broadcastSound(int par0, BlockPos par1, int par2) {
        switch (par0) {
            case 1013:
            case 1018:
                if (this.mc.getRenderViewEntity() != null) {
                    double var4 = par1.getX() - this.mc.getRenderViewEntity().posX;
                    double var6 = par1.getY() - this.mc.getRenderViewEntity().posY;
                    double var8 = par1.getZ() - this.mc.getRenderViewEntity().posZ;
                    double var10 = Math.sqrt(var4 * var4 + var6 * var6 + var8 * var8);
                    double var12 = this.mc.getRenderViewEntity().posX;
                    double var14 = this.mc.getRenderViewEntity().posY;
                    double var16 = this.mc.getRenderViewEntity().posZ;
                    if (var10 > 0.0) {
                        var12 += var4 / var10 * 2.0;
                        var14 += var6 / var10 * 2.0;
                        var16 += var8 / var10 * 2.0;
                    }

                    if (par0 == 1013) {
                        this.theWorld.playSound(var12, var14, var16, "mob.wither.spawn", 1.0F, 1.0F, false);
                    } else {
                        this.theWorld.playSound(var12, var14, var16, "mob.enderdragon.end", 5.0F, 1.0F, false);
                    }
                }
        }
    }

    @Override
    public void playAuxSFX(EntityPlayer par0, int par1, BlockPos par2, int par3) {
        Random var5 = this.theWorld.rand;
        switch (par1) {
            case 1000:
                this.theWorld.playSoundAtPos(par2, "random.click", 1.0F, 1.0F, false);
                break;
            case 1001:
                this.theWorld.playSoundAtPos(par2, "random.click", 1.0F, 1.2F, false);
                break;
            case 1002:
                this.theWorld.playSoundAtPos(par2, "random.bow", 1.0F, 1.2F, false);
                break;
            case 1003:
                this.theWorld
                    .playSoundAtPos(par2, "random.door_open", 1.0F, this.theWorld.rand.nextFloat() * 0.1F + 0.9F, false);
                break;
            case 1004:
                this.theWorld
                    .playSoundAtPos(
                        par2, "random.fizz", 0.5F, 2.6F + (var5.nextFloat() - var5.nextFloat()) * 0.8F, false
                    );
                break;
            case 1005:
                if (Item.getItemById(par3) instanceof ItemRecord) {
                    this.theWorld.playRecord(par2, "records." + ((ItemRecord)Item.getItemById(par3)).recordName);
                } else {
                    this.theWorld.playRecord(par2, (String)null);
                }
                break;
            case 1006:
                this.theWorld
                    .playSoundAtPos(
                        par2, "random.door_close", 1.0F, this.theWorld.rand.nextFloat() * 0.1F + 0.9F, false
                    );
                break;
            case 1007:
                this.theWorld
                    .playSoundAtPos(
                        par2, "mob.ghast.charge", 10.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false
                    );
                break;
            case 1008:
                this.theWorld
                    .playSoundAtPos(
                        par2, "mob.ghast.fireball", 10.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false
                    );
                break;
            case 1009:
                this.theWorld
                    .playSoundAtPos(
                        par2, "mob.ghast.fireball", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false
                    );
                break;
            case 1010:
                this.theWorld
                    .playSoundAtPos(
                        par2, "mob.zombie.wood", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false
                    );
                break;
            case 1011:
                this.theWorld
                    .playSoundAtPos(
                        par2, "mob.zombie.metal", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false
                    );
                break;
            case 1012:
                this.theWorld
                    .playSoundAtPos(
                        par2, "mob.zombie.woodbreak", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false
                    );
                break;
            case 1014:
                this.theWorld
                    .playSoundAtPos(
                        par2, "mob.wither.shoot", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false
                    );
                break;
            case 1015:
                this.theWorld
                    .playSoundAtPos(
                        par2, "mob.bat.takeoff", 0.05F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false
                    );
                break;
            case 1016:
                this.theWorld
                    .playSoundAtPos(
                        par2, "mob.zombie.infect", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false
                    );
                break;
            case 1017:
                this.theWorld
                    .playSoundAtPos(
                        par2, "mob.zombie.unfect", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false
                    );
                break;
            case 1020:
                this.theWorld
                    .playSoundAtPos(
                        par2, "random.anvil_break", 1.0F, this.theWorld.rand.nextFloat() * 0.1F + 0.9F, false
                    );
                break;
            case 1021:
                this.theWorld
                    .playSoundAtPos(par2, "random.anvil_use", 1.0F, this.theWorld.rand.nextFloat() * 0.1F + 0.9F, false);
                break;
            case 1022:
                this.theWorld
                    .playSoundAtPos(
                        par2, "random.anvil_land", 0.3F, this.theWorld.rand.nextFloat() * 0.1F + 0.9F, false
                    );
                break;
            case 2000:
                int var6 = par3 % 3 - 1;
                int var7 = par3 / 3 % 3 - 1;
                double var8 = par2.getX() + var6 * 0.6 + 0.5;
                double var10 = par2.getY() + 0.5;
                double var12 = par2.getZ() + var7 * 0.6 + 0.5;

                for (int var39 = 0; var39 < 10; var39++) {
                    double var40 = var5.nextDouble() * 0.2 + 0.01;
                    double var41 = var8 + var6 * 0.01 + (var5.nextDouble() - 0.5) * var7 * 0.5;
                    double var42 = var10 + (var5.nextDouble() - 0.5) * 0.5;
                    double var44 = var12 + var7 * 0.01 + (var5.nextDouble() - 0.5) * var6 * 0.5;
                    double var45 = var6 * var40 + var5.nextGaussian() * 0.01;
                    double var46 = -0.03 + var5.nextGaussian() * 0.01;
                    double var48 = var7 * var40 + var5.nextGaussian() * 0.01;
                    this.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, var41, var42, var44, var45, var46, var48);
                }

                return;
            case 2001:
                Block var14 = Block.getBlockById(par3 & 4095);
                if (var14.getMaterial() != Material.air) {
                    this.mc
                        .getSoundHandler()
                        .playSound(
                            new PositionedSoundRecord(
                                new ResourceLocation(var14.stepSound.getBreakSound()),
                                (var14.stepSound.getVolume() + 1.0F) / 2.0F,
                                var14.stepSound.getFrequency() * 0.8F,
                                par2.getX() + 0.5F,
                                par2.getY() + 0.5F,
                                par2.getZ() + 0.5F
                            )
                        );
                }

                this.mc.effectRenderer.addBlockDestroyEffects(par2, var14.getStateFromMeta(par3 >> 12 & 0xFF));
                break;
            case 2002:
                double var15 = par2.getX();
                double var17 = par2.getY();
                double var19 = par2.getZ();

                for (int var21 = 0; var21 < 8; var21++) {
                    this.spawnParticle(
                        EnumParticleTypes.ITEM_CRACK,
                        var15,
                        var17,
                        var19,
                        var5.nextGaussian() * 0.15,
                        var5.nextDouble() * 0.2,
                        var5.nextGaussian() * 0.15,
                        Item.getIdFromItem(Items.potionitem),
                        par3
                    );
                }

                int var43 = Items.potionitem.getColorFromDamage(par3);
                float var22 = (var43 >> 16 & 0xFF) / 255.0F;
                float var23 = (var43 >> 8 & 0xFF) / 255.0F;
                float var24 = (var43 >> 0 & 0xFF) / 255.0F;
                EnumParticleTypes var25 = EnumParticleTypes.SPELL;
                if (Items.potionitem.isEffectInstant(par3)) {
                    var25 = EnumParticleTypes.SPELL_INSTANT;
                }

                for (int var47 = 0; var47 < 100; var47++) {
                    double var27 = var5.nextDouble() * 4.0;
                    double var29 = var5.nextDouble() * Math.PI * 2.0;
                    double var31 = Math.cos(var29) * var27;
                    double var51 = 0.01 + var5.nextDouble() * 0.5;
                    double var52 = Math.sin(var29) * var27;
                    EntityFX var53 = this.spawnEntityFX(
                        var25.getParticleID(),
                        var25.getShouldIgnoreRange(),
                        var15 + var31 * 0.1,
                        var17 + 0.3,
                        var19 + var52 * 0.1,
                        var31,
                        var51,
                        var52
                    );
                    if (var53 != null) {
                        float var38 = 0.75F + var5.nextFloat() * 0.25F;
                        var53.setRBGColorF(var22 * var38, var23 * var38, var24 * var38);
                        var53.multiplyVelocity((float)var27);
                    }
                }

                this.theWorld
                    .playSoundAtPos(
                        par2, "game.potion.smash", 1.0F, this.theWorld.rand.nextFloat() * 0.1F + 0.9F, false
                    );
                break;
            case 2003:
                double var26 = par2.getX() + 0.5;
                double var28 = par2.getY();
                double var30 = par2.getZ() + 0.5;

                for (int var49 = 0; var49 < 8; var49++) {
                    this.spawnParticle(
                        EnumParticleTypes.ITEM_CRACK,
                        var26,
                        var28,
                        var30,
                        var5.nextGaussian() * 0.15,
                        var5.nextDouble() * 0.2,
                        var5.nextGaussian() * 0.15,
                        Item.getIdFromItem(Items.ender_eye)
                    );
                }

                for (double var50 = 0.0; var50 < Math.PI * 2; var50 += Math.PI / 20) {
                    this.spawnParticle(
                        EnumParticleTypes.PORTAL,
                        var26 + Math.cos(var50) * 5.0,
                        var28 - 0.4,
                        var30 + Math.sin(var50) * 5.0,
                        Math.cos(var50) * -5.0,
                        0.0,
                        Math.sin(var50) * -5.0
                    );
                    this.spawnParticle(
                        EnumParticleTypes.PORTAL,
                        var26 + Math.cos(var50) * 5.0,
                        var28 - 0.4,
                        var30 + Math.sin(var50) * 5.0,
                        Math.cos(var50) * -7.0,
                        0.0,
                        Math.sin(var50) * -7.0
                    );
                }

                return;
            case 2004:
                for (int var32 = 0; var32 < 20; var32++) {
                    double var33 = par2.getX() + 0.5 + (this.theWorld.rand.nextFloat() - 0.5) * 2.0;
                    double var35 = par2.getY() + 0.5 + (this.theWorld.rand.nextFloat() - 0.5) * 2.0;
                    double var37 = par2.getZ() + 0.5 + (this.theWorld.rand.nextFloat() - 0.5) * 2.0;
                    this.theWorld.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, var33, var35, var37, 0.0, 0.0, 0.0);
                    this.theWorld.spawnParticle(EnumParticleTypes.FLAME, var33, var35, var37, 0.0, 0.0, 0.0);
                }

                return;
            case 2005:
                ItemDye.spawnBonemealParticles(this.theWorld, par2, par3);
        }
    }

    @Override
    public void sendBlockBreakProgress(int par0, BlockPos par1, int par2) {
        if (par2 >= 0 && par2 < 10) {
            DestroyBlockProgress var4 = this.damagedBlocks.get(par0);
            if (var4 == null
                || var4.getPosition().getX() != par1.getX()
                || var4.getPosition().getY() != par1.getY()
                || var4.getPosition().getZ() != par1.getZ()) {
                var4 = new DestroyBlockProgress(par0, par1);
                this.damagedBlocks.put(par0, var4);
            }

            var4.setPartialBlockDamage(par2);
            var4.setCloudUpdateTick(this.cloudTickCounter);
        } else {
            this.damagedBlocks.remove(par0);
        }
    }

    public void setDisplayListEntitiesDirty() {
        this.displayListEntitiesDirty = true;
    }

    public boolean hasNoChunkUpdates() {
        return NothiriumRenderer.isEnabled(this.mc.gameSettings)
            ? NothiriumRenderer.hasNoChunkUpdates()
            : this.chunksToUpdate.isEmpty() && this.renderDispatcher.hasChunkUpdates();
    }

    public void resetClouds() {
        this.cloudRenderer.reset();
    }

    public int getCountRenderers() {
        return NothiriumRenderer.isEnabled(this.mc.gameSettings)
            ? NothiriumRenderer.getManagedSectionCount()
            : this.viewFrustum.renderChunks.length;
    }

    public int getCountActiveRenderers() {
        return NothiriumRenderer.isEnabled(this.mc.gameSettings)
            ? NothiriumRenderer.getVisibleSectionCount()
            : this.renderInfos.size();
    }

    public int getCountEntitiesRendered() {
        return this.countEntitiesRendered;
    }

    public int getCountTileEntitiesRendered() {
        return this.countTileEntitiesRendered;
    }

    public int getCountLoadedChunks() {
        if (this.theWorld == null) {
            return 0;
        }

        IChunkProvider var1 = this.theWorld.getChunkProvider();
        if (var1 == null) {
            return 0;
        }

        if (var1 != this.worldChunkProvider) {
            this.worldChunkProvider = var1;
            this.worldChunkProviderMap = (LongHashMap)Reflector.getFieldValue(
                var1, Reflector.ChunkProviderClient_chunkMapping
            );
        }

        return this.worldChunkProviderMap == null ? 0 : this.worldChunkProviderMap.getNumHashElements();
    }

    public int getCountChunksToUpdate() {
        return NothiriumRenderer.isEnabled(this.mc.gameSettings)
            ? (NothiriumRenderer.hasNoChunkUpdates() ? 0 : 1)
            : this.chunksToUpdate.size();
    }

    public RenderChunk getRenderChunk(BlockPos par0) {
        return this.viewFrustum == null ? null : this.viewFrustum.getRenderChunk(par0);
    }

    public WorldClient getWorld() {
        return this.theWorld;
    }

    private void clearRenderInfos() {
        if (renderEntitiesCounter > 0) {
            this.renderInfos = new ArrayList<>(this.renderInfos.size() + 16);
            this.renderInfosEntities = new ArrayList(this.renderInfosEntities.size() + 16);
            this.renderInfosTileEntities = new ArrayList(this.renderInfosTileEntities.size() + 16);
        } else {
            this.renderInfos.clear();
            this.renderInfosEntities.clear();
            this.renderInfosTileEntities.clear();
        }
    }

    public void onPlayerPositionSet() {
        if (this.firstWorldLoad) {
            this.loadRenderers();
            this.firstWorldLoad = false;
        }
    }

    public void pauseChunkUpdates() {
        if (!NothiriumRenderer.isEnabled(this.mc.gameSettings) && this.renderDispatcher != null) {
            this.renderDispatcher.pauseChunkUpdates();
        }
    }

    public void resumeChunkUpdates() {
        if (!NothiriumRenderer.isEnabled(this.mc.gameSettings) && this.renderDispatcher != null) {
            this.renderDispatcher.resumeChunkUpdates();
        }
    }

    public void updateTileEntities(Collection<TileEntity> par0, Collection<TileEntity> par1) {
        synchronized (this.setTileEntities) {
            this.setTileEntities.removeAll(par0);
            this.setTileEntities.addAll(par1);
        }
    }

    private void installNothiriumVisibility() {
        if (Shaders.isShadowPass) {
            this.renderInfos = this.renderInfosShadow;
            this.renderInfosEntities = this.renderInfosEntitiesShadow;
            this.renderInfosTileEntities = this.renderInfosTileEntitiesShadow;
        } else {
            this.renderInfos = this.renderInfosNormal;
            this.renderInfosEntities = this.renderInfosEntitiesNormal;
            this.renderInfosTileEntities = this.renderInfosTileEntitiesNormal;
        }

        this.clearRenderInfos();
        List var1 = NothiriumRenderer.getVisibleSections();
        this.renderInfosEntities.addAll(var1);
        this.renderInfosTileEntities.addAll(var1);
    }

    public static class ContainerLocalRenderInformation {
        final RenderChunk renderChunk;
        EnumFacing facing;
        int setFacing;

        public ContainerLocalRenderInformation(RenderChunk par0, EnumFacing par1, int par2) {
            this.renderChunk = par0;
            this.facing = par1;
            this.setFacing = par2;
        }

        public void setFacingBit(byte par0, EnumFacing par1) {
            this.setFacing = this.setFacing | par0 | 1 << par1.ordinal();
        }

        public boolean isFacingBit(EnumFacing par0) {
            return (this.setFacing & 1 << par0.ordinal()) > 0;
        }

        private void initialize(EnumFacing par0, int par1) {
            this.facing = par0;
            this.setFacing = par1;
        }
    }
}
