package net.optifine.reflect;

import java.lang.reflect.Field;
import net.optifine.Log;

public class FieldLocatorName implements IFieldLocator {
    private ReflectorClass reflectorClass = null;
    private String targetFieldName = null;

    public FieldLocatorName(ReflectorClass par0, String par1) {
        this.reflectorClass = par0;
        this.targetFieldName = par1;
    }

    @Override
    public Field getField() {
        Class var1 = this.reflectorClass.getTargetClass();
        if (var1 == null) {
            return null;
        }

        try {
            Field var2 = this.getDeclaredField(var1, this.targetFieldName);
            var2.setAccessible(true);
            return var2;
        } catch (NoSuchFieldException var3) {
            Log.log("(Reflector) Field not present: " + var1.getName() + "." + this.targetFieldName);
            return null;
        } catch (SecurityException var4) {
            var4.printStackTrace();
            return null;
        } catch (Throwable var5) {
            var5.printStackTrace();
            return null;
        }
    }

    private Field getDeclaredField(Class par0, String par1) throws NoSuchFieldException {
        Field[] var3 = par0.getDeclaredFields();

        for (int var4 = 0; var4 < var3.length; var4++) {
            Field var5 = var3[var4];
            if (var5.getName().equals(par1)) {
                return var5;
            }
        }

        if (par0 == Object.class) {
            throw new NoSuchFieldException(par1);
        } else {
            return this.getDeclaredField(par0.getSuperclass(), par1);
        }
    }
}
