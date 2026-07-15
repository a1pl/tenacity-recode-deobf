package net.minecraft.client.renderer;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.List;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraft.src.Config;
import net.optifine.shaders.SVertexBuilder;
import org.lwjgl.opengl.GL11;

public class WorldVertexBufferUploader {
   public void draw(WorldRenderer var1) {
      if (var1.getVertexCount() > 0) {
         if (var1.getDrawMode() == 7 && Config.isQuadsToTriangles()) {
            var1.quadsToTriangles();
         }

         VertexFormat var2 = var1.getVertexFormat();
         int var3 = var2.getNextOffset();
         ByteBuffer var4 = var1.getByteBuffer();
         List var5 = var2.getElements();

         for (int var6 = 0; var6 < var5.size(); var6++) {
            VertexFormatElement var7 = (VertexFormatElement)var5.get(var6);
            VertexFormatElement.EnumUsage var8 = var7.getUsage();
            int var9 = var7.getType().getGlConstant();
            int var10 = var7.getIndex();
            ((Buffer)var4).position(var2.getOffset(var6));
            switch (var8) {
               case POSITION:
                  GL11.glVertexPointer(var7.getElementCount(), var9, var3, var4);
                  GL11.glEnableClientState(32884);
                  break;
               case UV:
                  OpenGlHelper.setClientActiveTexture(OpenGlHelper.defaultTexUnit + var10);
                  GL11.glTexCoordPointer(var7.getElementCount(), var9, var3, var4);
                  GL11.glEnableClientState(32888);
                  OpenGlHelper.setClientActiveTexture(OpenGlHelper.defaultTexUnit);
                  break;
               case COLOR:
                  GL11.glColorPointer(var7.getElementCount(), var9, var3, var4);
                  GL11.glEnableClientState(32886);
                  break;
               case NORMAL:
                  GL11.glNormalPointer(var9, var3, var4);
                  GL11.glEnableClientState(32885);
            }
         }

         if (var1.isMultiTexture()) {
            var1.drawMultiTexture();
         } else if (Config.isShaders()) {
            SVertexBuilder.drawArrays(var1.getDrawMode(), 0, var1.getVertexCount(), var1);
         } else {
            GL11.glDrawArrays(var1.getDrawMode(), 0, var1.getVertexCount());
         }

         int var11 = 0;

         for (int var12 = var5.size(); var11 < var12; var11++) {
            VertexFormatElement var13 = (VertexFormatElement)var5.get(var11);
            VertexFormatElement.EnumUsage var14 = var13.getUsage();
            int var15 = var13.getIndex();
            switch (var14) {
               case POSITION:
                  GL11.glDisableClientState(32884);
                  break;
               case UV:
                  OpenGlHelper.setClientActiveTexture(OpenGlHelper.defaultTexUnit + var15);
                  GL11.glDisableClientState(32888);
                  OpenGlHelper.setClientActiveTexture(OpenGlHelper.defaultTexUnit);
                  break;
               case COLOR:
                  GL11.glDisableClientState(32886);
                  GlStateManager.resetColor();
                  break;
               case NORMAL:
                  GL11.glDisableClientState(32885);
            }
         }
      }

      var1.reset();
   }
}
