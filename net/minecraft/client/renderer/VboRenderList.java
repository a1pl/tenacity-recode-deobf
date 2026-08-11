package net.minecraft.client.renderer;

import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.src.Config;
import net.minecraft.util.EnumWorldBlockLayer;
import net.optifine.render.VboRegion;
import net.optifine.shaders.ShadersRender;
import org.lwjgl.opengl.GL11;

public class VboRenderList extends ChunkRenderContainer {
    private double viewEntityX;
    private double viewEntityY;
    private double viewEntityZ;

    @Override
    public void renderChunkLayer(EnumWorldBlockLayer par0) {
        if (this.initialized) {
            if (!Config.isRenderRegions()) {
                for (RenderChunk var10 : this.renderChunks) {
                    VertexBuffer var11 = var10.getVertexBufferByLayer(par0.ordinal());
                    GlStateManager.pushMatrix();
                    this.preRenderChunk(var10);
                    var10.multModelviewMatrix();
                    var11.bindBuffer();
                    this.setupArrayPointers();
                    var11.drawArrays(7);
                    GlStateManager.popMatrix();
                }
            } else {
                int var2 = Integer.MIN_VALUE;
                int var3 = Integer.MIN_VALUE;
                VboRegion var4 = null;

                for (RenderChunk var6 : this.renderChunks) {
                    VertexBuffer var7 = var6.getVertexBufferByLayer(par0.ordinal());
                    VboRegion var8 = var7.getVboRegion();
                    if (var8 != var4 || var2 != var6.regionX || var3 != var6.regionZ) {
                        if (var4 != null) {
                            this.drawRegion(var2, var3, var4);
                        }

                        var2 = var6.regionX;
                        var3 = var6.regionZ;
                        var4 = var8;
                    }

                    var7.drawArrays(7);
                }

                if (var4 != null) {
                    this.drawRegion(var2, var3, var4);
                }
            }

            OpenGlHelper.glBindBuffer(OpenGlHelper.GL_ARRAY_BUFFER, 0);
            GlStateManager.resetColor();
            this.renderChunks.clear();
        }
    }

    public void setupArrayPointers() {
        if (Config.isShaders()) {
            ShadersRender.setupArrayPointersVbo();
        } else {
            GL11.glVertexPointer(3, 5126, 28, 0L);
            GL11.glColorPointer(4, 5121, 28, 12L);
            GL11.glTexCoordPointer(2, 5126, 28, 16L);
            OpenGlHelper.setClientActiveTexture(OpenGlHelper.lightmapTexUnit);
            GL11.glTexCoordPointer(2, 5122, 28, 24L);
            OpenGlHelper.setClientActiveTexture(OpenGlHelper.defaultTexUnit);
        }
    }

    @Override
    public void initialize(double par0, double par1, double par2) {
        this.viewEntityX = par0;
        this.viewEntityY = par2;
        this.viewEntityZ = par2;
        super.initialize(par0, par2, par2);
    }

    private void drawRegion(int par0, int par1, VboRegion par2) {
        GlStateManager.pushMatrix();
        this.preRenderRegion(par0, 0, par1);
        par2.finishDraw(this);
        GlStateManager.popMatrix();
    }

    public void preRenderRegion(int par0, int par1, int par2) {
        GlStateManager.translate(
            (float)(par0 - this.viewEntityX), (float)(par1 - this.viewEntityY), (float)(par2 - this.viewEntityZ)
        );
    }
}
