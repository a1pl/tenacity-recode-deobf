package net.minecraft.client.renderer;

import java.nio.Buffer;
import java.nio.IntBuffer;
import net.minecraft.client.renderer.chunk.ListedRenderChunk;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.src.Config;
import net.minecraft.util.EnumWorldBlockLayer;
import org.lwjgl.opengl.GL11;

public class RenderList extends ChunkRenderContainer {
    private double viewEntityX;
    private double viewEntityY;
    private double viewEntityZ;
    IntBuffer bufferLists = GLAllocation.createDirectIntBuffer(16);

    @Override
    public void renderChunkLayer(EnumWorldBlockLayer par0) {
        if (this.initialized) {
            if (!Config.isRenderRegions()) {
                for (RenderChunk var9 : this.renderChunks) {
                    ListedRenderChunk var10 = (ListedRenderChunk)var9;
                    GlStateManager.pushMatrix();
                    this.preRenderChunk(var9);
                    GL11.glCallList(var10.getDisplayList(par0, var10.getCompiledChunk()));
                    GlStateManager.popMatrix();
                }
            } else {
                int var2 = Integer.MIN_VALUE;
                int var3 = Integer.MIN_VALUE;

                for (RenderChunk var5 : this.renderChunks) {
                    ListedRenderChunk var6 = (ListedRenderChunk)var5;
                    if (var2 != var5.regionX || var3 != var5.regionZ) {
                        if (this.bufferLists.position() > 0) {
                            this.drawRegion(var2, var3, this.bufferLists);
                        }

                        var2 = var5.regionX;
                        var3 = var5.regionZ;
                    }

                    if (this.bufferLists.position() >= this.bufferLists.capacity()) {
                        IntBuffer var7 = GLAllocation.createDirectIntBuffer(this.bufferLists.capacity() * 2);
                        ((Buffer)this.bufferLists).flip();
                        var7.put(this.bufferLists);
                        this.bufferLists = var7;
                    }

                    this.bufferLists.put(var6.getDisplayList(par0, var6.getCompiledChunk()));
                }

                if (this.bufferLists.position() > 0) {
                    this.drawRegion(var2, var3, this.bufferLists);
                }
            }

            if (Config.isMultiTexture()) {
                GlStateManager.bindCurrentTexture();
            }

            GlStateManager.resetColor();
            this.renderChunks.clear();
        }
    }

    @Override
    public void initialize(double par0, double par1, double par2) {
        this.viewEntityX = par0;
        this.viewEntityY = par2;
        this.viewEntityZ = par2;
        super.initialize(par0, par2, par2);
    }

    private void drawRegion(int par0, int par1, IntBuffer par2) {
        GlStateManager.pushMatrix();
        this.preRenderRegion(par0, 0, par1);
        ((Buffer)par2).flip();
        GlStateManager.callLists(par2);
        ((Buffer)par2).clear();
        GlStateManager.popMatrix();
    }

    public void preRenderRegion(int par0, int par1, int par2) {
        GlStateManager.translate(
            (float)(par0 - this.viewEntityX), (float)(par1 - this.viewEntityY), (float)(par2 - this.viewEntityZ)
        );
    }
}
