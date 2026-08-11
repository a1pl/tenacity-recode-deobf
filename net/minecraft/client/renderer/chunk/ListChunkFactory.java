package net.minecraft.client.renderer.chunk;

import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class ListChunkFactory implements IRenderChunkFactory {
    @Override
    public RenderChunk makeRenderChunk(World par0, RenderGlobal par1, BlockPos par2, int par3) {
        return new ListedRenderChunk(par0, par1, par2, par3);
    }
}
