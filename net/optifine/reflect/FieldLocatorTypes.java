package net.optifine.reflect;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import net.optifine.Log;

public class FieldLocatorTypes implements IFieldLocator {
    private Field field = null;

    public FieldLocatorTypes(Class par0, Class[] par1, Class par2, Class[] par3, String par4) {
        Field[] var6 = par0.getDeclaredFields();
        ArrayList var7 = new ArrayList();

        for (int var8 = 0; var8 < var6.length; var8++) {
            Field var9 = var6[var8];
            var7.add(var9.getType());
        }

        ArrayList var12 = new ArrayList();
        var12.addAll(Arrays.asList(par1));
        var12.add(par2);
        var12.addAll(Arrays.asList(par3));
        int var13 = Collections.indexOfSubList(var7, var12);
        if (var13 < 0) {
            Log.log("(Reflector) Field not found: " + par4);
        } else {
            int var10 = Collections.indexOfSubList(var7.subList(var13 + 1, var7.size()), var12);
            if (var10 >= 0) {
                Log.log("(Reflector) More than one match found for field: " + par4);
            } else {
                int var11 = var13 + par1.length;
                this.field = var6[var11];
            }
        }
    }

    @Override
    public Field getField() {
        return this.field;
    }
}
