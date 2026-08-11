package net.optifine.shaders;

import java.util.Iterator;
import net.minecraft.client.renderer.ViewFrustum;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.util.BlockPos;
import net.optifine.BlockPosM;

public class IteratorRenderChunks implements Iterator<RenderChunk> {
    private ViewFrustum viewFrustum;
    private Iterator3d Iterator3d;
    private BlockPosM posBlock = new BlockPosM(0, 0, 0);

    public IteratorRenderChunks(ViewFrustum par0, BlockPos par1, BlockPos par2, int par3, int par4) {
        this.viewFrustum = par0;
        this.Iterator3d = new Iterator3d(par1, par2, par3, par4);
    }

    @Override
    public boolean hasNext() {
        return this.Iterator3d.hasNext();
    }

    public RenderChunk next() {
        BlockPos var1 = this.Iterator3d.next();
        this.posBlock.setXyz(var1.getX() << 4, var1.getY() << 4, var1.getZ() << 4);
        return this.viewFrustum.getRenderChunk(this.posBlock);
    }

    @Override
    public void remove() {
        throw new RuntimeException("Not implemented");
    }
}
