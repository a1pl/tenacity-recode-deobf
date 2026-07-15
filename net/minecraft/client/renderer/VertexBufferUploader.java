package net.minecraft.client.renderer;

import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.src.Config;

public class VertexBufferUploader extends WorldVertexBufferUploader {
   private VertexBuffer vertexBuffer = null;

   @Override
   public void draw(WorldRenderer var1) {
      if (var1.getDrawMode() == 7 && Config.isQuadsToTriangles()) {
         var1.quadsToTriangles();
         this.vertexBuffer.setDrawMode(var1.getDrawMode());
      }

      this.vertexBuffer.bufferData(var1.getByteBuffer());
      var1.reset();
   }

   public void setVertexBuffer(VertexBuffer var1) {
      this.vertexBuffer = var1;
   }
}
