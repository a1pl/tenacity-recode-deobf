package net.optifine.shaders.uniform;

import java.nio.FloatBuffer;
import org.lwjgl.opengl.ARBShaderObjects;

public class ShaderUniformM4 extends ShaderUniformBase {
   private boolean transpose;
   private FloatBuffer matrix;

   public ShaderUniformM4(String var1) {
      super(var1);
   }

   public void setValue(boolean var1, FloatBuffer var2) {
      this.transpose = var1;
      this.matrix = var2;
      int var3 = this.getLocation();
      if (var3 >= 0) {
         ARBShaderObjects.glUniformMatrix4ARB(var3, var1, var2);
         this.checkGLError();
      }
   }

   public float getValue(int var1, int var2) {
      if (this.matrix == null) {
         return 0.0F;
      } else {
         int var3 = this.transpose ? var2 * 4 + var1 : var1 * 4 + var2;
         return this.matrix.get(var3);
      }
   }

   @Override
   protected void onProgramSet(int var1) {
   }

   @Override
   protected void resetValue() {
      this.matrix = null;
   }
}
