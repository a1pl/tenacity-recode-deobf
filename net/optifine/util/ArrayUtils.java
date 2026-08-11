package net.optifine.util;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

public class ArrayUtils {
    public static boolean contains(Object[] par0, Object par1) {
        if (par0 == null) {
            return false;
        }

        for (int var2 = 0; var2 < par0.length; var2++) {
            Object var3 = par0[var2];
            if (var3 == par1) {
                return true;
            }
        }

        return false;
    }

    public static int[] addIntsToArray(int[] par0, int[] par1) {
        if (par0 != null && par1 != null) {
            int var2 = par0.length;
            int var3 = var2 + par1.length;
            int[] var4 = new int[var3];
            System.arraycopy(par0, 0, var4, 0, var2);

            for (int var5 = 0; var5 < par1.length; var5++) {
                var4[var5 + var2] = par1[var5];
            }

            return var4;
        } else {
            throw new NullPointerException("The given array is NULL");
        }
    }

    public static int[] addIntToArray(int[] par0, int par1) {
        return addIntsToArray(par0, new int[]{par1});
    }

    public static Object[] addObjectsToArray(Object[] par0, Object[] par1) {
        if (par0 == null) {
            throw new NullPointerException("The given array is NULL");
        }

        if (par1.length == 0) {
            return par0;
        }

        int var2 = par0.length;
        int var3 = var2 + par1.length;
        Object[] var4 = (Object[])Array.newInstance(par0.getClass().getComponentType(), var3);
        System.arraycopy(par0, 0, var4, 0, var2);
        System.arraycopy(par1, 0, var4, var2, par1.length);
        return var4;
    }

    public static Object[] addObjectToArray(Object[] par0, Object par1) {
        if (par0 == null) {
            throw new NullPointerException("The given array is NULL");
        }

        int var2 = par0.length;
        int var3 = var2 + 1;
        Object[] var4 = (Object[])Array.newInstance(par0.getClass().getComponentType(), var3);
        System.arraycopy(par0, 0, var4, 0, var2);
        var4[var2] = par1;
        return var4;
    }

    public static Object[] addObjectToArray(Object[] par0, Object par1, int par2) {
        ArrayList var3 = new ArrayList<>(Arrays.asList(par0));
        var3.add(par2, par1);
        Object[] var4 = (Object[])Array.newInstance(par0.getClass().getComponentType(), var3.size());
        return var3.toArray(var4);
    }

    public static String arrayToString(boolean[] par0, String par1) {
        if (par0 == null) {
            return "";
        }

        StringBuffer var2 = new StringBuffer(par0.length * 5);

        for (int var3 = 0; var3 < par0.length; var3++) {
            boolean var4 = par0[var3];
            if (var3 > 0) {
                var2.append(par1);
            }

            var2.append(String.valueOf(var4));
        }

        return var2.toString();
    }

    public static String arrayToString(float[] par0) {
        return arrayToString(par0, ", ");
    }

    public static String arrayToString(float[] par0, String par1) {
        if (par0 == null) {
            return "";
        }

        StringBuffer var2 = new StringBuffer(par0.length * 5);

        for (int var3 = 0; var3 < par0.length; var3++) {
            float var4 = par0[var3];
            if (var3 > 0) {
                var2.append(par1);
            }

            var2.append(String.valueOf(var4));
        }

        return var2.toString();
    }

    public static String arrayToString(float[] par0, String par1, String par2) {
        if (par0 == null) {
            return "";
        }

        StringBuffer var3 = new StringBuffer(par0.length * 5);

        for (int var4 = 0; var4 < par0.length; var4++) {
            float var5 = par0[var4];
            if (var4 > 0) {
                var3.append(par1);
            }

            var3.append(String.format(par2, var5));
        }

        return var3.toString();
    }

    public static String arrayToString(int[] par0) {
        return arrayToString(par0, ", ");
    }

    public static String arrayToString(int[] par0, String par1) {
        if (par0 == null) {
            return "";
        }

        StringBuffer var2 = new StringBuffer(par0.length * 5);

        for (int var3 = 0; var3 < par0.length; var3++) {
            int var4 = par0[var3];
            if (var3 > 0) {
                var2.append(par1);
            }

            var2.append(String.valueOf(var4));
        }

        return var2.toString();
    }

    public static String arrayToHexString(int[] par0, String par1) {
        if (par0 == null) {
            return "";
        }

        StringBuffer var2 = new StringBuffer(par0.length * 5);

        for (int var3 = 0; var3 < par0.length; var3++) {
            int var4 = par0[var3];
            if (var3 > 0) {
                var2.append(par1);
            }

            var2.append("0x");
            var2.append(Integer.toHexString(var4));
        }

        return var2.toString();
    }

    public static String arrayToString(Object[] par0) {
        return arrayToString(par0, ", ");
    }

    public static String arrayToString(Object[] par0, String par1) {
        if (par0 == null) {
            return "";
        }

        StringBuffer var2 = new StringBuffer(par0.length * 5);

        for (int var3 = 0; var3 < par0.length; var3++) {
            Object var4 = par0[var3];
            if (var3 > 0) {
                var2.append(par1);
            }

            var2.append(String.valueOf(var4));
        }

        return var2.toString();
    }

    public static Object[] collectionToArray(Collection par0, Class par1) {
        if (par0 == null) {
            return null;
        }

        if (par1 == null) {
            return null;
        }

        if (par1.isPrimitive()) {
            throw new IllegalArgumentException(
                "Can not make arrays with primitive elements (int, double), element class: " + par1
            );
        }

        Object[] var2 = (Object[])Array.newInstance(par1, par0.size());
        return par0.toArray(var2);
    }

    public static boolean equalsOne(int par0, int[] par1) {
        for (int var2 = 0; var2 < par1.length; var2++) {
            if (par1[var2] == par0) {
                return true;
            }
        }

        return false;
    }

    public static boolean equalsOne(Object par0, Object[] par1) {
        if (par1 == null) {
            return false;
        }

        for (int var2 = 0; var2 < par1.length; var2++) {
            Object var3 = par1[var2];
            if (equals(par0, var3)) {
                return true;
            }
        }

        return false;
    }

    public static boolean equals(Object par0, Object par1) {
        return par0 == par1 ? true : (par0 == null ? false : par0.equals(par1));
    }

    public static boolean isSameOne(Object par0, Object[] par1) {
        if (par1 == null) {
            return false;
        }

        for (int var2 = 0; var2 < par1.length; var2++) {
            Object var3 = par1[var2];
            if (par0 == var3) {
                return true;
            }
        }

        return false;
    }

    public static Object[] removeObjectFromArray(Object[] par0, Object par1) {
        ArrayList var2 = new ArrayList<>(Arrays.asList(par0));
        var2.remove(par1);
        return collectionToArray(var2, par0.getClass().getComponentType());
    }

    public static int[] toPrimitive(Integer[] par0) {
        if (par0 == null) {
            return null;
        }

        if (par0.length == 0) {
            return new int[0];
        }

        int[] var1 = new int[par0.length];

        for (int var2 = 0; var2 < var1.length; var2++) {
            var1[var2] = par0[var2];
        }

        return var1;
    }
}
