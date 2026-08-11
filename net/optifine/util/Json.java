package net.optifine.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;

public class Json {
    public static float getFloat(JsonObject par0, String par1, float par2) {
        JsonElement var3 = par0.get(par1);
        return var3 == null ? par2 : var3.getAsFloat();
    }

    public static boolean getBoolean(JsonObject par0, String par1, boolean par2) {
        JsonElement var3 = par0.get(par1);
        return var3 == null ? par2 : var3.getAsBoolean();
    }

    public static String getString(JsonObject par0, String par1) {
        return getString(par0, par1, (String)null);
    }

    public static String getString(JsonObject par0, String par1, String par2) {
        JsonElement var3 = par0.get(par1);
        return var3 == null ? par2 : var3.getAsString();
    }

    public static float[] parseFloatArray(JsonElement par0, int par1) {
        return parseFloatArray(par0, par1, (float[])null);
    }

    public static float[] parseFloatArray(JsonElement par0, int par1, float[] par2) {
        if (par0 == null) {
            return par2;
        }

        JsonArray var3 = par0.getAsJsonArray();
        if (var3.size() != par1) {
            throw new JsonParseException(
                "Wrong array length: " + var3.size() + ", should be: " + par1 + ", array: " + var3
            );
        }

        float[] var4 = new float[var3.size()];

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = var3.get(var5).getAsFloat();
        }

        return var4;
    }

    public static int[] parseIntArray(JsonElement par0, int par1) {
        return parseIntArray(par0, par1, (int[])null);
    }

    public static int[] parseIntArray(JsonElement par0, int par1, int[] par2) {
        if (par0 == null) {
            return par2;
        }

        JsonArray var3 = par0.getAsJsonArray();
        if (var3.size() != par1) {
            throw new JsonParseException(
                "Wrong array length: " + var3.size() + ", should be: " + par1 + ", array: " + var3
            );
        }

        int[] var4 = new int[var3.size()];

        for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = var3.get(var5).getAsInt();
        }

        return var4;
    }
}
