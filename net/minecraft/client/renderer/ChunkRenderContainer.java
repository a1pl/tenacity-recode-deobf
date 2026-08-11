package net.minecraft.client.renderer;

import com.google.common.collect.Lists;
import java.util.BitSet;
import java.util.List;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumWorldBlockLayer;
import net.optifine.SmartAnimations;

public abstract class ChunkRenderContainer {
    private double viewEntityX;
    private double viewEntityY;
    private double viewEntityZ;
    protected List<RenderChunk> renderChunks = Lists.newArrayListWithCapacity(17424);
    protected boolean initialized;
    private BitSet animatedSpritesRendered;
    private final BitSet animatedSpritesCached = new BitSet();

    public void initialize(double par0, double par1, double par2) {
        this.initialized = true;
        this.renderChunks.clear();
        this.viewEntityX = par0;
        this.viewEntityY = par2;
        this.viewEntityZ = par2;
        if (SmartAnimations.isActive()) {
            if (this.animatedSpritesRendered != null) {
                SmartAnimations.spritesRendered(this.animatedSpritesRendered);
            } else {
                this.animatedSpritesRendered = this.animatedSpritesCached;
            }

            this.animatedSpritesRendered.clear();
        } else if (this.animatedSpritesRendered != null) {
            SmartAnimations.spritesRendered(this.animatedSpritesRendered);
            this.animatedSpritesRendered = null;
        }
    }

    public void preRenderChunk(RenderChunk par0) {
        BlockPos var2 = par0.getPosition();
        GlStateManager.translate(
            (float)(var2.getX() - this.viewEntityX),
            (float)(var2.getY() - this.viewEntityY),
            (float)(var2.getZ() - this.viewEntityZ)
        );
    }

    public void addRenderChunk(RenderChunk par0, EnumWorldBlockLayer par1) {
        this.renderChunks.add(par0);
        if (this.animatedSpritesRendered != null) {
            BitSet var3 = par0.compiledChunk.getAnimatedSprites(par1);
            if (var3 != null) {
                this.animatedSpritesRendered.or(var3);
            }
        }
    }

    public abstract void renderChunkLayer(EnumWorldBlockLayer par0);
}
