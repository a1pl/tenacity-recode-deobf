package net.optifine.util;

import java.util.ArrayList;
import java.util.StringTokenizer;

public class StrUtils {
    public static boolean equalsMask(String par0, String par1, char par2, char par3) {
        if (par1 != null && par0 != null) {
            if (par1.indexOf(par2) < 0) {
                return par1.indexOf(par3) < 0 ? par1.equals(par0) : equalsMaskSingle(par0, par1, par3);
            }

            ArrayList var4 = new ArrayList();
            String var5 = "" + par2;
            if (par1.startsWith(var5)) {
                var4.add("");
            }

            StringTokenizer var6 = new StringTokenizer(par1, var5);

            while (var6.hasMoreElements()) {
                var4.add(var6.nextToken());
            }

            if (par1.endsWith(var5)) {
                var4.add("");
            }

            String var7 = (String)var4.get(0);
            if (!startsWithMaskSingle(par0, var7, par3)) {
                return false;
            }

            String var8 = (String)var4.get(var4.size() - 1);
            if (!endsWithMaskSingle(par0, var8, par3)) {
                return false;
            }

            int var9 = 0;

            for (int var10 = 0; var10 < var4.size(); var10++) {
                String var11 = (String)var4.get(var10);
                if (var11.length() > 0) {
                    int var12 = indexOfMaskSingle(par0, var11, var9, par3);
                    if (var12 < 0) {
                        return false;
                    }

                    var9 = var12 + var11.length();
                }
            }

            return true;
        } else {
            return par1 == par0;
        }
    }

    private static boolean equalsMaskSingle(String par0, String par1, char par2) {
        if (par0 != null && par1 != null) {
            if (par0.length() != par1.length()) {
                return false;
            }

            for (int var3 = 0; var3 < par1.length(); var3++) {
                char var4 = par1.charAt(var3);
                if (var4 != par2 && par0.charAt(var3) != var4) {
                    return false;
                }
            }

            return true;
        } else {
            return par0 == par1;
        }
    }

    private static int indexOfMaskSingle(String par0, String par1, int par2, char par3) {
        if (par0 != null && par1 != null) {
            if (par2 >= 0 && par2 <= par0.length()) {
                if (par0.length() < par2 + par1.length()) {
                    return -1;
                }

                for (int var4 = par2; var4 + par1.length() <= par0.length(); var4++) {
                    String var5 = par0.substring(var4, var4 + par1.length());
                    if (equalsMaskSingle(var5, par1, par3)) {
                        return var4;
                    }
                }

                return -1;
            } else {
                return -1;
            }
        } else {
            return -1;
        }
    }

    private static boolean endsWithMaskSingle(String par0, String par1, char par2) {
        if (par0 != null && par1 != null) {
            if (par0.length() < par1.length()) {
                return false;
            }

            String var3 = par0.substring(par0.length() - par1.length(), par0.length());
            return equalsMaskSingle(var3, par1, par2);
        } else {
            return par0 == par1;
        }
    }

    private static boolean startsWithMaskSingle(String par0, String par1, char par2) {
        if (par0 != null && par1 != null) {
            if (par0.length() < par1.length()) {
                return false;
            }

            String var3 = par0.substring(0, par1.length());
            return equalsMaskSingle(var3, par1, par2);
        } else {
            return par0 == par1;
        }
    }

    public static boolean equalsMask(String par0, String[] par1, char par2) {
        for (int var3 = 0; var3 < par1.length; var3++) {
            String var4 = par1[var3];
            if (equalsMask(par0, var4, par2)) {
                return true;
            }
        }

        return false;
    }

    public static boolean equalsMask(String par0, String par1, char par2) {
        if (par1 != null && par0 != null) {
            if (par1.indexOf(par2) < 0) {
                return par1.equals(par0);
            }

            ArrayList var3 = new ArrayList();
            String var4 = "" + par2;
            if (par1.startsWith(var4)) {
                var3.add("");
            }

            StringTokenizer var5 = new StringTokenizer(par1, var4);

            while (var5.hasMoreElements()) {
                var3.add(var5.nextToken());
            }

            if (par1.endsWith(var4)) {
                var3.add("");
            }

            String var6 = (String)var3.get(0);
            if (!par0.startsWith(var6)) {
                return false;
            }

            String var7 = (String)var3.get(var3.size() - 1);
            if (!par0.endsWith(var7)) {
                return false;
            }

            int var8 = 0;

            for (int var9 = 0; var9 < var3.size(); var9++) {
                String var10 = (String)var3.get(var9);
                if (var10.length() > 0) {
                    int var11 = par0.indexOf(var10, var8);
                    if (var11 < 0) {
                        return false;
                    }

                    var8 = var11 + var10.length();
                }
            }

            return true;
        } else {
            return par1 == par0;
        }
    }

    public static String[] split(String par0, String par1) {
        if (par0 != null && par0.length() > 0) {
            if (par1 == null) {
                return new String[]{par0};
            }

            ArrayList var2 = new ArrayList();
            int var3 = 0;

            for (int var4 = 0; var4 < par0.length(); var4++) {
                char var5 = par0.charAt(var4);
                if (equals(var5, par1)) {
                    var2.add(par0.substring(var3, var4));
                    var3 = var4 + 1;
                }
            }

            var2.add(par0.substring(var3, par0.length()));
            return var2.toArray(new String[var2.size()]);
        } else {
            return new String[0];
        }
    }

    private static boolean equals(char par0, String par1) {
        for (int var2 = 0; var2 < par1.length(); var2++) {
            if (par1.charAt(var2) == par0) {
                return true;
            }
        }

        return false;
    }

    public static boolean equalsTrim(String par0, String par1) {
        if (par0 != null) {
            par0 = par0.trim();
        }

        if (par1 != null) {
            par1 = par1.trim();
        }

        return equals(par0, par1);
    }

    public static boolean isEmpty(String par0) {
        return par0 == null ? true : par0.trim().length() <= 0;
    }

    public static String stringInc(String par0) {
        int var1 = parseInt(par0, -1);
        if (var1 == -1) {
            return "";
        }

        String var2 = "" + ++var1;
        return var2.length() > par0.length() ? "" : fillLeft("" + var1, par0.length(), '0');
    }

    public static int parseInt(String par0, int par1) {
        if (par0 == null) {
            return par1;
        }

        try {
            return Integer.parseInt(par0);
        } catch (NumberFormatException var3) {
            return par1;
        }
    }

    public static boolean isFilled(String par0) {
        return !isEmpty(par0);
    }

    public static String addIfNotContains(String par0, String par1) {
        for (int var2 = 0; var2 < par1.length(); var2++) {
            if (par0.indexOf(par1.charAt(var2)) < 0) {
                par0 = par0 + par1.charAt(var2);
            }
        }

        return par0;
    }

    public static String fillLeft(String par0, int par1, char par2) {
        if (par0 == null) {
            par0 = "";
        }

        if (par0.length() >= par1) {
            return par0;
        }

        StringBuffer var3 = new StringBuffer();
        int var4 = par1 - par0.length();

        while (var3.length() < var4) {
            var3.append(par2);
        }

        return var3.toString() + par0;
    }

    public static String fillRight(String par0, int par1, char par2) {
        if (par0 == null) {
            par0 = "";
        }

        if (par0.length() >= par1) {
            return par0;
        }

        StringBuffer var3 = new StringBuffer(par0);

        while (var3.length() < par1) {
            var3.append(par2);
        }

        return var3.toString();
    }

    public static boolean equals(Object par0, Object par1) {
        return par0 == par1 ? true : (par0 != null && par0.equals(par1) ? true : par1 != null && par1.equals(par0));
    }

    public static boolean startsWith(String par0, String[] par1) {
        if (par0 == null) {
            return false;
        }

        if (par1 == null) {
            return false;
        }

        for (int var2 = 0; var2 < par1.length; var2++) {
            String var3 = par1[var2];
            if (par0.startsWith(var3)) {
                return true;
            }
        }

        return false;
    }

    public static boolean endsWith(String par0, String[] par1) {
        if (par0 == null) {
            return false;
        }

        if (par1 == null) {
            return false;
        }

        for (int var2 = 0; var2 < par1.length; var2++) {
            String var3 = par1[var2];
            if (par0.endsWith(var3)) {
                return true;
            }
        }

        return false;
    }

    public static String removePrefix(String par0, String par1) {
        if (par0 != null && par1 != null) {
            if (par0.startsWith(par1)) {
                par0 = par0.substring(par1.length());
            }

            return par0;
        } else {
            return par0;
        }
    }

    public static String removeSuffix(String par0, String par1) {
        if (par0 != null && par1 != null) {
            if (par0.endsWith(par1)) {
                par0 = par0.substring(0, par0.length() - par1.length());
            }

            return par0;
        } else {
            return par0;
        }
    }

    public static String replaceSuffix(String par0, String par1, String par2) {
        if (par0 == null || par1 == null) {
            return par0;
        }

        if (!par0.endsWith(par1)) {
            return par0;
        }

        if (par2 == null) {
            par2 = "";
        }

        par0 = par0.substring(0, par0.length() - par1.length());
        return par0 + par2;
    }

    public static String replacePrefix(String par0, String par1, String par2) {
        if (par0 == null || par1 == null) {
            return par0;
        }

        if (!par0.startsWith(par1)) {
            return par0;
        }

        if (par2 == null) {
            par2 = "";
        }

        par0 = par0.substring(par1.length());
        return par2 + par0;
    }

    public static int findPrefix(String[] par0, String par1) {
        if (par0 != null && par1 != null) {
            for (int var2 = 0; var2 < par0.length; var2++) {
                String var3 = par0[var2];
                if (var3.startsWith(par1)) {
                    return var2;
                }
            }

            return -1;
        } else {
            return -1;
        }
    }

    public static int findSuffix(String[] par0, String par1) {
        if (par0 != null && par1 != null) {
            for (int var2 = 0; var2 < par0.length; var2++) {
                String var3 = par0[var2];
                if (var3.endsWith(par1)) {
                    return var2;
                }
            }

            return -1;
        } else {
            return -1;
        }
    }

    public static String[] remove(String[] par0, int par1, int par2) {
        if (par0 == null) {
            return par0;
        }

        if (par2 > 0 && par1 < par0.length) {
            if (par1 >= par2) {
                return par0;
            }

            ArrayList var3 = new ArrayList(par0.length);

            for (int var4 = 0; var4 < par0.length; var4++) {
                String var5 = par0[var4];
                if (var4 < par1 || var4 >= par2) {
                    var3.add(var5);
                }
            }

            return var3.toArray(new String[var3.size()]);
        } else {
            return par0;
        }
    }

    public static String removeSuffix(String par0, String[] par1) {
        if (par0 != null && par1 != null) {
            int var2 = par0.length();

            for (int var3 = 0; var3 < par1.length; var3++) {
                String var4 = par1[var3];
                par0 = removeSuffix(par0, var4);
                if (par0.length() != var2) {
                    break;
                }
            }

            return par0;
        } else {
            return par0;
        }
    }

    public static String removePrefix(String par0, String[] par1) {
        if (par0 != null && par1 != null) {
            int var2 = par0.length();

            for (int var3 = 0; var3 < par1.length; var3++) {
                String var4 = par1[var3];
                par0 = removePrefix(par0, var4);
                if (par0.length() != var2) {
                    break;
                }
            }

            return par0;
        } else {
            return par0;
        }
    }

    public static String removePrefixSuffix(String par0, String[] par1, String[] par2) {
        par0 = removePrefix(par0, par1);
        return removeSuffix(par0, par2);
    }

    public static String removePrefixSuffix(String par0, String par1, String par2) {
        return removePrefixSuffix(par0, new String[]{par1}, new String[]{par2});
    }

    public static String getSegment(String par0, String par1, String par2) {
        if (par0 != null && par1 != null && par2 != null) {
            int var3 = par0.indexOf(par1);
            if (var3 < 0) {
                return null;
            }

            int var4 = par0.indexOf(par2, var3);
            return var4 < 0 ? null : par0.substring(var3, var4 + par2.length());
        } else {
            return null;
        }
    }

    public static String addSuffixCheck(String par0, String par1) {
        return par0 == null || par1 == null ? par0 : (par0.endsWith(par1) ? par0 : par0 + par1);
    }

    public static String addPrefixCheck(String par0, String par1) {
        return par0 == null || par1 == null ? par0 : (par0.endsWith(par1) ? par0 : par1 + par0);
    }

    public static String trim(String par0, String par1) {
        if (par0 != null && par1 != null) {
            par0 = trimLeading(par0, par1);
            return trimTrailing(par0, par1);
        } else {
            return par0;
        }
    }

    public static String trimLeading(String par0, String par1) {
        if (par0 != null && par1 != null) {
            int var2 = par0.length();

            for (int var3 = 0; var3 < var2; var3++) {
                char var4 = par0.charAt(var3);
                if (par1.indexOf(var4) < 0) {
                    return par0.substring(var3);
                }
            }

            return "";
        } else {
            return par0;
        }
    }

    public static String trimTrailing(String par0, String par1) {
        if (par0 != null && par1 != null) {
            int var2 = par0.length();

            int var3;
            for (var3 = var2; var3 > 0; var3--) {
                char var4 = par0.charAt(var3 - 1);
                if (par1.indexOf(var4) < 0) {
                    break;
                }
            }

            return var3 == var2 ? par0 : par0.substring(0, var3);
        } else {
            return par0;
        }
    }
}
