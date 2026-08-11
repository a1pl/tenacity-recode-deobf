package net.minecraft.client.renderer.chunk;

import com.google.common.collect.Lists;
import java.util.BitSet;
import java.util.List;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;

public class CompiledChunk {
    public static final CompiledChunk DUMMY = new CompiledChunk() {
        @Override
        protected void setLayerUsed(EnumWorldBlockLayer par0) {
            throw new UnsupportedOperationException();
        }

        @Override
        public void setLayerStarted(EnumWorldBlockLayer par0) {
            throw new UnsupportedOperationException();
        }

        @Override
        public boolean isVisible(EnumFacing par0, EnumFacing par1) {
            return false;
        }

        @Override
        public void setAnimatedSprites(EnumWorldBlockLayer par0, BitSet par1) {
            throw new UnsupportedOperationException();
        }
    };
    private final boolean[] layersUsed = new boolean[RenderChunk.ENUM_WORLD_BLOCK_LAYERS.length];
    private final boolean[] layersStarted = new boolean[RenderChunk.ENUM_WORLD_BLOCK_LAYERS.length];
    private boolean empty = true;
    private final List<TileEntity> tileEntities = Lists.newArrayList();
    private SetVisibility setVisibility = new SetVisibility();
    private WorldRenderer.State state;
    private BitSet[] animatedSprites = new BitSet[RenderChunk.ENUM_WORLD_BLOCK_LAYERS.length];

    public boolean isEmpty() {
        return this.empty;
    }

    protected void setLayerUsed(EnumWorldBlockLayer par0) {
        this.empty = false;
        this.layersUsed[par0.ordinal()] = true;
    }

    public boolean isLayerEmpty(EnumWorldBlockLayer par0) {
        return !this.layersUsed[par0.ordinal()];
    }

    public void setLayerStarted(EnumWorldBlockLayer par0) {
        this.layersStarted[par0.ordinal()] = true;
    }

    public boolean isLayerStarted(EnumWorldBlockLayer par0) {
        return this.layersStarted[par0.ordinal()];
    }

    public List<TileEntity> getTileEntities() {
        return this.tileEntities;
    }

    public void addTileEntity(TileEntity par0) {
        this.tileEntities.add(par0);
    }

    public boolean isVisible(EnumFacing par0, EnumFacing par1) {
        return this.setVisibility.isVisible(par0, par1);
    }

    public void setVisibility(SetVisibility par0) {
        this.setVisibility = par0;
    }

    public WorldRenderer.State getState() {
        return this.state;
    }

    public void setState(WorldRenderer.State par0) {
        this.state = par0;
    }

    public BitSet getAnimatedSprites(EnumWorldBlockLayer par0) {
        return this.animatedSprites[par0.ordinal()];
    }

    public void setAnimatedSprites(EnumWorldBlockLayer par0, BitSet par1) {
        this.animatedSprites[par0.ordinal()] = par1;
    }
}
