package net.optifine.reflect;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ReflectorRaw {
    public static Field getField(Class par0, Class par1) {
        try {
            Field[] var2 = par0.getDeclaredFields();

            for (int var3 = 0; var3 < var2.length; var3++) {
                Field var4 = var2[var3];
                if (var4.getType() == par1) {
                    var4.setAccessible(true);
                    return var4;
                }
            }

            return null;
        } catch (Exception var5) {
            return null;
        }
    }

    public static Field[] getFields(Class par0, Class par1) {
        try {
            Field[] var2 = par0.getDeclaredFields();
            return getFields(var2, par1);
        } catch (Exception var3) {
            return null;
        }
    }

    public static Field[] getFields(Field[] par0, Class par1) {
        try {
            ArrayList var2 = new ArrayList();

            for (int var3 = 0; var3 < par0.length; var3++) {
                Field var4 = par0[var3];
                if (var4.getType() == par1) {
                    var4.setAccessible(true);
                    var2.add(var4);
                }
            }

            return var2.toArray(new Field[var2.size()]);
        } catch (Exception var5) {
            return null;
        }
    }

    public static Field[] getFieldsAfter(Class par0, Field par1, Class par2) {
        try {
            Field[] var3 = par0.getDeclaredFields();
            List var4 = Arrays.asList(var3);
            int var5 = var4.indexOf(par1);
            if (var5 < 0) {
                return new Field[0];
            }

            List var6 = var4.subList(var5 + 1, var4.size());
            Field[] var7 = var6.toArray(new Field[var6.size()]);
            return getFields(var7, par2);
        } catch (Exception var8) {
            return null;
        }
    }

    public static Field[] getFields(Object par0, Field[] par1, Class par2, Object par3) {
        try {
            ArrayList var4 = new ArrayList();

            for (int var5 = 0; var5 < par1.length; var5++) {
                Field var6 = par1[var5];
                if (var6.getType() == par2) {
                    boolean var7 = Modifier.isStatic(var6.getModifiers());
                    if ((par0 != null || var7) && (par0 == null || !var7)) {
                        var6.setAccessible(true);
                        Object var8 = var6.get(par0);
                        if (var8 == par3) {
                            var4.add(var6);
                        } else if (var8 != null && par3 != null && var8.equals(par3)) {
                            var4.add(var6);
                        }
                    }
                }
            }

            return var4.toArray(new Field[var4.size()]);
        } catch (Exception var9) {
            return null;
        }
    }

    public static Field getField(Class par0, Class par1, int par2) {
        Field[] var3 = getFields(par0, par1);
        return par2 >= 0 && par2 < var3.length ? var3[par2] : null;
    }

    public static Field getFieldAfter(Class par0, Field par1, Class par2, int par3) {
        Field[] var4 = getFieldsAfter(par0, par1, par2);
        return par3 >= 0 && par3 < var4.length ? var4[par3] : null;
    }

    public static Object getFieldValue(Object par0, Class par1, Class par2) {
        ReflectorField var3 = getReflectorField(par1, par2);
        return var3 == null ? null : (!var3.exists() ? null : Reflector.getFieldValue(par0, var3));
    }

    public static Object getFieldValue(Object par0, Class par1, Class par2, int par3) {
        ReflectorField var4 = getReflectorField(par1, par2, par3);
        return var4 == null ? null : (!var4.exists() ? null : Reflector.getFieldValue(par0, var4));
    }

    public static boolean setFieldValue(Object par0, Class par1, Class par2, Object par3) {
        ReflectorField var4 = getReflectorField(par1, par2);
        return var4 == null ? false : (!var4.exists() ? false : Reflector.setFieldValue(par0, var4, par3));
    }

    public static boolean setFieldValue(Object par0, Class par1, Class par2, int par3, Object par4) {
        ReflectorField var5 = getReflectorField(par1, par2, par3);
        return var5 == null ? false : (!var5.exists() ? false : Reflector.setFieldValue(par0, var5, par4));
    }

    public static ReflectorField getReflectorField(Class par0, Class par1) {
        Field var2 = getField(par0, par1);
        if (var2 == null) {
            return null;
        }

        ReflectorClass var3 = new ReflectorClass(par0);
        return new ReflectorField(var3, var2.getName());
    }

    public static ReflectorField getReflectorField(Class par0, Class par1, int par2) {
        Field var3 = getField(par0, par1, par2);
        if (var3 == null) {
            return null;
        }

        ReflectorClass var4 = new ReflectorClass(par0);
        return new ReflectorField(var4, var3.getName());
    }
}
