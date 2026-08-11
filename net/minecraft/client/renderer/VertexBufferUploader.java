package net.minecraft.client.renderer;

import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.src.Config;

public class VertexBufferUploader extends WorldVertexBufferUploader {
    private VertexBuffer vertexBuffer = null;

    @Override
    public void draw(WorldRenderer par0) {
        if (par0.getDrawMode() == 7 && Config.isQuadsToTriangles()) {
            par0.quadsToTriangles();
            this.vertexBuffer.setDrawMode(par0.getDrawMode());
        }

        this.vertexBuffer.bufferData(par0.getByteBuffer());
        par0.reset();
    }

    public void setVertexBuffer(VertexBuffer par0) {
        this.vertexBuffer = par0;
    }
}
