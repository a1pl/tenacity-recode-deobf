package net.optifine.reflect;

public class ReflectorClass implements IResolvable {
   private String targetClassName = null;
   private boolean checked = false;
   private Class targetClass = null;

   public ReflectorClass(String var1) {
      this.targetClassName = var1;
      ReflectorResolver.register(this);
   }

   public ReflectorClass(Class var1) {
      this.targetClass = var1;
      this.targetClassName = var1.getName();
      this.checked = true;
   }

   public Class getTargetClass() {
      if (this.checked) {
         return this.targetClass;
      } else {
         this.checked = true;

         try {
            this.targetClass = Class.forName(this.targetClassName);
         } catch (ClassNotFoundException var2) {
         } catch (Throwable var3) {
            var3.printStackTrace();
         }

         return this.targetClass;
      }
   }

   public boolean exists() {
      return this.getTargetClass() != null;
   }

   public String getTargetClassName() {
      return this.targetClassName;
   }

   public boolean isInstance(Object var1) {
      return this.getTargetClass() != null && this.getTargetClass().isInstance(var1);
   }

   public ReflectorField makeField(String var1) {
      return new ReflectorField(this, var1);
   }

   public ReflectorMethod makeMethod(String var1) {
      return new ReflectorMethod(this, var1);
   }

   public ReflectorMethod makeMethod(String var1, Class[] var2) {
      return new ReflectorMethod(this, var1, var2);
   }

   @Override
   public void resolve() {
      this.getTargetClass();
   }
}
