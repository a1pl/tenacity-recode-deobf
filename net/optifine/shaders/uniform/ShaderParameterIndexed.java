package net.optifine.shaders.uniform;

import net.optifine.expr.ExpressionType;
import net.optifine.expr.IExpressionFloat;

public class ShaderParameterIndexed implements IExpressionFloat {
   private ShaderParameterFloat type;
   private int index1;
   private int index2;

   public ShaderParameterIndexed(ShaderParameterFloat var1) {
      this(var1, 0, 0);
   }

   public ShaderParameterIndexed(ShaderParameterFloat var1, int var2) {
      this(var1, var2, 0);
   }

   public ShaderParameterIndexed(ShaderParameterFloat var1, int var2, int var3) {
      this.type = var1;
      this.index1 = var2;
      this.index2 = var3;
   }

   @Override
   public float eval() {
      return this.type.eval(this.index1, this.index2);
   }

   @Override
   public ExpressionType getExpressionType() {
      return ExpressionType.FLOAT;
   }

   @Override
   public String toString() {
      return this.type.getIndexNames1() == null
         ? "" + this.type
         : (
            this.type.getIndexNames2() == null
               ? "" + this.type + "." + this.type.getIndexNames1()[this.index1]
               : "" + this.type + "." + this.type.getIndexNames1()[this.index1] + "." + this.type.getIndexNames2()[this.index2]
         );
   }
}
