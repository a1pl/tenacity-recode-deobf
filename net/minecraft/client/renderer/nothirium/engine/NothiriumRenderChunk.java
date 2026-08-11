package net.minecraft.client.renderer.nothirium.engine;

import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Future;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.nothirium.NothiriumRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;

final class NothiriumRenderChunk {
    private static final long ALL_VISIBLE = 68719476735L;
    private final int sectionX;
    private final int sectionY;
    private final int sectionZ;
    private final EnumMap<EnumWorldBlockLayer, NothiriumBufferPart> buffers = new EnumMap<>(EnumWorldBlockLayer.class);
    private final EnumMap<EnumWorldBlockLayer, BitSet> animatedSprites = new EnumMap<>(EnumWorldBlockLayer.class);
    private long visibilityBits = 68719476735L;
    private int visibleOrigins;
    private int lastVisitedFrame = Integer.MIN_VALUE;
    private int lastEnqueuedFrame = Integer.MIN_VALUE;
    private int generation;
    private boolean dirty = true;
    private Future<?> compileFuture;
    private WorldRenderer.State translucentState;
    private List<TileEntity> tileEntities = Collections.emptyList();
    private Set<TileEntity> forcedTileEntities = Collections.emptySet();

    NothiriumRenderChunk(int par0, int par1, int par2) {
        this.sectionX = par0;
        this.sectionY = par1;
        this.sectionZ = par2;
    }

    int getSectionX() {
        return this.sectionX;
    }

    int getSectionY() {
        return this.sectionY;
    }

    int getSectionZ() {
        return this.sectionZ;
    }

    int getX() {
        return this.sectionX << 4;
    }

    int getY() {
        return this.sectionY << 4;
    }

    int getZ() {
        return this.sectionZ << 4;
    }

    AxisAlignedBB getBoundingBox() {
        return new AxisAlignedBB(
            this.getX(), this.getY(), this.getZ(), this.getX() + 16, this.getY() + 16, this.getZ() + 16
        );
    }

    synchronized void markDirty() {
        this.dirty = true;
        this.generation++;
        if (this.compileFuture != null) {
            this.compileFuture.cancel(false);
            this.compileFuture = null;
        }
    }

    synchronized boolean claimCompile() {
        if (this.dirty && this.compileFuture == null) {
            this.dirty = false;
            return true;
        } else {
            return false;
        }
    }

    synchronized void setCompileFuture(Future<?> par0) {
        this.compileFuture = par0;
    }

    synchronized void finishCompile(int par0) {
        if (this.generation == par0) {
            this.compileFuture = null;
        }
    }

    synchronized int getGeneration() {
        return this.generation;
    }

    synchronized boolean accepts(NothiriumCompileResult par0) {
        return par0.epoch == NothiriumRenderer.getRendererEpoch()
            && par0.generation == this.generation
            && par0.sectionX == this.sectionX
            && par0.sectionY == this.sectionY
            && par0.sectionZ == this.sectionZ;
    }

    NothiriumBufferPart getBuffer(EnumWorldBlockLayer par0) {
        return this.buffers.get(par0);
    }

    void setBuffer(EnumWorldBlockLayer par0, NothiriumBufferPart par1) {
        NothiriumBufferPart var3 = this.buffers.put(par0, par1);
        if (var3 != null) {
            var3.free();
        }

        if (par1 == null) {
            this.buffers.remove(par0);
        }
    }

    boolean isEmpty() {
        return this.buffers.isEmpty();
    }

    void setVisibilityBits(long par0) {
        this.visibilityBits = par0;
    }

    boolean canSee(EnumFacing par0, EnumFacing par1) {
        int var3 = par0.ordinal() * 6 + par1.ordinal();
        return (this.visibilityBits & 1L << var3) != 0L;
    }

    void resetOrigins() {
        this.visibleOrigins = 0;
    }

    void makeRoot() {
        this.visibleOrigins = 63;
    }

    void enterFrom(EnumFacing par0) {
        int var2 = 0;

        for (EnumFacing var6 : EnumFacing.VALUES) {
            if (this.canSee(par0, var6)) {
                var2 |= 1 << var6.ordinal();
            }
        }

        this.visibleOrigins |= var2;
    }

    boolean isReachable(EnumFacing par0) {
        return (this.visibleOrigins & 1 << par0.ordinal()) != 0;
    }

    int getLastVisitedFrame() {
        return this.lastVisitedFrame;
    }

    void setLastVisitedFrame(int par0) {
        this.lastVisitedFrame = par0;
    }

    int getLastEnqueuedFrame() {
        return this.lastEnqueuedFrame;
    }

    void setLastEnqueuedFrame(int par0) {
        this.lastEnqueuedFrame = par0;
    }

    WorldRenderer.State getTranslucentState() {
        return this.translucentState;
    }

    void setTranslucentState(WorldRenderer.State par0) {
        this.translucentState = par0;
    }

    Set<TileEntity> getForcedTileEntities() {
        return this.forcedTileEntities;
    }

    List<TileEntity> getTileEntities() {
        return this.tileEntities;
    }

    void setTileEntities(List<TileEntity> par0) {
        this.tileEntities = par0;
    }

    void setForcedTileEntities(Set<TileEntity> par0) {
        this.forcedTileEntities = par0;
    }

    BitSet getAnimatedSprites(EnumWorldBlockLayer par0) {
        return this.animatedSprites.get(par0);
    }

    void setAnimatedSprites(EnumWorldBlockLayer par0, BitSet par1) {
        if (par1 == null) {
            this.animatedSprites.remove(par0);
        } else {
            this.animatedSprites.put(par0, par1);
        }
    }

    synchronized void dispose() {
        this.generation++;
        if (this.compileFuture != null) {
            this.compileFuture.cancel(false);
            this.compileFuture = null;
        }

        for (NothiriumBufferPart var2 : this.buffers.values()) {
            var2.free();
        }

        this.buffers.clear();
        this.animatedSprites.clear();
        this.translucentState = null;
        this.tileEntities = Collections.emptyList();
        this.forcedTileEntities = Collections.emptySet();
    }
}
