package net.minecraft.client.renderer.nothirium.engine;

import java.nio.ByteBuffer;
import java.util.EnumMap;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraft.src.Config;
import net.minecraft.util.EnumWorldBlockLayer;
import net.optifine.SmartAnimations;
import net.optifine.shaders.ShadersRender;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;

class NothiriumGL15Backend implements NothiriumBackend {
    private final EnumMap<EnumWorldBlockLayer, NothiriumDynamicVbo> vbos = new EnumMap<>(EnumWorldBlockLayer.class);

    NothiriumGL15Backend() {
        int var1 = DefaultVertexFormats.BLOCK.getNextOffset();

        for (EnumWorldBlockLayer var5 : EnumWorldBlockLayer.values()) {
            this.vbos.put(var5, new NothiriumDynamicVbo(var1, 4194304));
        }
    }

    @Override
    public NothiriumBackendType getType() {
        return NothiriumBackendType.GL15;
    }

    @Override
    public NothiriumBufferPart upload(EnumWorldBlockLayer par0, ByteBuffer par1) {
        return this.vbos.get(par0).upload(par1);
    }

    @Override
    public void render(EnumWorldBlockLayer par0, List<NothiriumRenderChunk> par1, double par2, double par3, double par4) {
        if (!par1.isEmpty()) {
            Minecraft var9 = Minecraft.getMinecraft();
            var9.entityRenderer.enableLightmap();
            GL15.glBindBuffer(34962, this.vbos.get(par0).getVbo());
            this.enableClientState();
            if (Config.isShaders()) {
                ShadersRender.preRenderChunkLayer(par0);
                ShadersRender.setupArrayPointersVbo();
            } else {
                this.setupArrayPointers();
            }

            boolean var10 = par0 == EnumWorldBlockLayer.TRANSLUCENT;
            int var11 = var10 ? par1.size() - 1 : 0;
            int var12 = var10 ? -1 : par1.size();

            for (int var13 = var10 ? -1 : 1; var11 != var12; var11 += var13) {
                NothiriumRenderChunk var14 = (NothiriumRenderChunk)par1.get(var11);
                NothiriumBufferPart var15 = var14.getBuffer(par0);
                if (var15 != null && var15.isValid()) {
                    if (SmartAnimations.isActive() && var14.getAnimatedSprites(par0) != null) {
                        SmartAnimations.spritesRendered(var14.getAnimatedSprites(par0));
                    }

                    GlStateManager.pushMatrix();
                    GlStateManager.translate(
                        (float)(var14.getX() - par2), (float)(var14.getY() - par4), (float)(var14.getZ() - par4)
                    );
                    GL11.glDrawArrays(7, var15.getFirstVertex(), var15.getVertexCount());
                    GlStateManager.popMatrix();
                }
            }

            if (Config.isShaders()) {
                ShadersRender.postRenderChunkLayer(par0);
            }

            this.disableClientState();
            GL15.glBindBuffer(34962, 0);
            GlStateManager.resetColor();
            var9.entityRenderer.disableLightmap();
        }
    }

    private void enableClientState() {
        GL11.glEnableClientState(32884);
        OpenGlHelper.setClientActiveTexture(OpenGlHelper.defaultTexUnit);
        GL11.glEnableClientState(32888);
        OpenGlHelper.setClientActiveTexture(OpenGlHelper.lightmapTexUnit);
        GL11.glEnableClientState(32888);
        OpenGlHelper.setClientActiveTexture(OpenGlHelper.defaultTexUnit);
        GL11.glEnableClientState(32886);
    }

    private void setupArrayPointers() {
        GL11.glVertexPointer(3, 5126, 28, 0L);
        GL11.glColorPointer(4, 5121, 28, 12L);
        GL11.glTexCoordPointer(2, 5126, 28, 16L);
        OpenGlHelper.setClientActiveTexture(OpenGlHelper.lightmapTexUnit);
        GL11.glTexCoordPointer(2, 5122, 28, 24L);
        OpenGlHelper.setClientActiveTexture(OpenGlHelper.defaultTexUnit);
    }

    private void disableClientState() {
        for (VertexFormatElement var2 : DefaultVertexFormats.BLOCK.getElements()) {
            VertexFormatElement.EnumUsage var3 = var2.getUsage();
            int var4 = var2.getIndex();
            switch (var3) {
                case POSITION:
                    GL11.glDisableClientState(32884);
                    break;
                case UV:
                    OpenGlHelper.setClientActiveTexture(OpenGlHelper.defaultTexUnit + var4);
                    GL11.glDisableClientState(32888);
                    OpenGlHelper.setClientActiveTexture(OpenGlHelper.defaultTexUnit);
                    break;
                case COLOR:
                    GL11.glDisableClientState(32886);
                    GlStateManager.resetColor();
            }
        }
    }

    @Override
    public void dispose() {
        for (NothiriumDynamicVbo var2 : this.vbos.values()) {
            var2.dispose();
        }

        this.vbos.clear();
    }
}
