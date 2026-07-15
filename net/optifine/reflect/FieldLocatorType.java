package net.optifine.reflect;

import java.lang.reflect.Field;
import net.optifine.Log;

public class FieldLocatorType implements IFieldLocator {
   private ReflectorClass reflectorClass = null;
   private Class targetFieldType = null;
   private int targetFieldIndex;

   public FieldLocatorType(ReflectorClass var1, Class var2) {
      this(var1, var2, 0);
   }

   public FieldLocatorType(ReflectorClass var1, Class var2, int var3) {
      this.reflectorClass = var1;
      this.targetFieldType = var2;
      this.targetFieldIndex = var3;
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public Field getField() {
      Class var1 = this.reflectorClass.getTargetClass();
      if (var1 == null) {
         return null;
      } else {
         Field[] var2;
         int var3;
         int var4;
         try {
            var2 = var1.getDeclaredFields();
            var3 = 0;
            var4 = 0;
         } catch (SecurityException var8) {
            var8.printStackTrace();
            return null;
         } catch (Throwable var9) {
            var9.printStackTrace();
            return null;
         }

         while (true) {
            label43: {
               label42: {
                  try {
                     if (var4 >= var2.length) {
                        break label42;
                     }

                     Field var5 = var2[var4];
                     if (var5.getType() != this.targetFieldType) {
                        break label43;
                     }

                     if (var3 == this.targetFieldIndex) {
                        var5.setAccessible(true);
                        return var5;
                     }
                  } catch (SecurityException var10) {
                     var10.printStackTrace();
                     return null;
                  } catch (Throwable var11) {
                     var11.printStackTrace();
                     return null;
                  }

                  var3++;
                  break label43;
               }

               try {
                  Log.log("(Reflector) Field not present: " + var1.getName() + ".(type: " + this.targetFieldType + ", index: " + this.targetFieldIndex + ")");
                  return null;
               } catch (SecurityException var6) {
                  var6.printStackTrace();
                  return null;
               } catch (Throwable var7) {
                  var7.printStackTrace();
                  return null;
               }
            }

            var4++;
         }
      }
   }
}
