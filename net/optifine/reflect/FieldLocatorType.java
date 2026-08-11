package net.optifine.reflect;

import java.lang.reflect.Field;
import net.optifine.Log;

public class FieldLocatorType implements IFieldLocator {
    private ReflectorClass reflectorClass = null;
    private Class targetFieldType = null;
    private int targetFieldIndex;

    public FieldLocatorType(ReflectorClass par0, Class par1) {
        this(par0, par1, 0);
    }

    public FieldLocatorType(ReflectorClass par0, Class par1, int par2) {
        this.reflectorClass = par0;
        this.targetFieldType = par1;
        this.targetFieldIndex = par2;
    }

    @Override
    public Field getField() {
        Class var1 = this.reflectorClass.getTargetClass();
        if (var1 == null) {
            return null;
        }

        try {
            Field[] var2 = var1.getDeclaredFields();
            int var3 = 0;

            for (int var4 = 0; var4 < var2.length; var4++) {
                Field var5 = var2[var4];
                if (var5.getType() == this.targetFieldType) {
                    if (var3 == this.targetFieldIndex) {
                        var5.setAccessible(true);
                        return var5;
                    }

                    var3++;
                }
            }

            Log.log(
                "(Reflector) Field not present: "
                    + var1.getName()
                    + ".(type: "
                    + this.targetFieldType
                    + ", index: "
                    + this.targetFieldIndex
                    + ")"
            );
            return null;
        } catch (SecurityException var6) {
            var6.printStackTrace();
            return null;
        } catch (Throwable var7) {
            var7.printStackTrace();
            return null;
        }
    }
}
