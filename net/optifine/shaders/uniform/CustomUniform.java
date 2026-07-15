package net.optifine.shaders.uniform;

import net.optifine.expr.IExpression;
import net.optifine.shaders.SMCLog;

public class CustomUniform {
   private String name;
   private UniformType type;
   private IExpression expression;
   private ShaderUniformBase shaderUniform;

   public CustomUniform(String var1, UniformType var2, IExpression var3) {
      this.name = var1;
      this.type = var2;
      this.expression = var3;
      this.shaderUniform = var2.makeShaderUniform(var1);
   }

   public void setProgram(int var1) {
      this.shaderUniform.setProgram(var1);
   }

   public void update() {
      if (this.shaderUniform.isDefined()) {
         try {
            this.type.updateUniform(this.expression, this.shaderUniform);
         } catch (RuntimeException var2) {
            SMCLog.severe("Error updating custom uniform: " + this.shaderUniform.getName());
            SMCLog.severe(var2.getClass().getName() + ": " + var2.getMessage());
            this.shaderUniform.disable();
            SMCLog.severe("Custom uniform disabled: " + this.shaderUniform.getName());
         }
      }
   }

   public void reset() {
      this.shaderUniform.reset();
   }

   public String getName() {
      return this.name;
   }

   public UniformType getType() {
      return this.type;
   }

   public IExpression getExpression() {
      return this.expression;
   }

   public ShaderUniformBase getShaderUniform() {
      return this.shaderUniform;
   }

   @Override
   public String toString() {
      return this.type.name().toLowerCase() + " " + this.name;
   }
}
