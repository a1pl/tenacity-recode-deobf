package net.minecraft.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;

public class JsonUtils {
    public static boolean isString(JsonObject par0, String par1) {
        return !isJsonPrimitive(par0, par1) ? false : par0.getAsJsonPrimitive(par1).isString();
    }

    public static boolean isString(JsonElement par0) {
        return !par0.isJsonPrimitive() ? false : par0.getAsJsonPrimitive().isString();
    }

    public static boolean isBoolean(JsonObject par0, String par1) {
        return !isJsonPrimitive(par0, par1) ? false : par0.getAsJsonPrimitive(par1).isBoolean();
    }

    public static boolean isJsonArray(JsonObject par0, String par1) {
        return !hasField(par0, par1) ? false : par0.get(par1).isJsonArray();
    }

    public static boolean isJsonPrimitive(JsonObject par0, String par1) {
        return !hasField(par0, par1) ? false : par0.get(par1).isJsonPrimitive();
    }

    public static boolean hasField(JsonObject par0, String par1) {
        return par0 == null ? false : par0.get(par1) != null;
    }

    public static String getString(JsonElement par0, String par1) {
        if (par0.isJsonPrimitive()) {
            return par0.getAsString();
        } else {
            throw new JsonSyntaxException("Expected " + par1 + " to be a string, was " + toString(par0));
        }
    }

    public static String getString(JsonObject par0, String par1) {
        if (par0.has(par1)) {
            return getString(par0.get(par1), par1);
        } else {
            throw new JsonSyntaxException("Missing " + par1 + ", expected to find a string");
        }
    }

    public static String getString(JsonObject par0, String par1, String par2) {
        return par0.has(par1) ? getString(par0.get(par1), par1) : par2;
    }

    public static boolean getBoolean(JsonElement par0, String par1) {
        if (par0.isJsonPrimitive()) {
            return par0.getAsBoolean();
        } else {
            throw new JsonSyntaxException("Expected " + par1 + " to be a Boolean, was " + toString(par0));
        }
    }

    public static boolean getBoolean(JsonObject par0, String par1) {
        if (par0.has(par1)) {
            return getBoolean(par0.get(par1), par1);
        } else {
            throw new JsonSyntaxException("Missing " + par1 + ", expected to find a Boolean");
        }
    }

    public static boolean getBoolean(JsonObject par0, String par1, boolean par2) {
        return par0.has(par1) ? getBoolean(par0.get(par1), par1) : par2;
    }

    public static float getFloat(JsonElement par0, String par1) {
        if (par0.isJsonPrimitive() && par0.getAsJsonPrimitive().isNumber()) {
            return par0.getAsFloat();
        } else {
            throw new JsonSyntaxException("Expected " + par1 + " to be a Float, was " + toString(par0));
        }
    }

    public static float getFloat(JsonObject par0, String par1) {
        if (par0.has(par1)) {
            return getFloat(par0.get(par1), par1);
        } else {
            throw new JsonSyntaxException("Missing " + par1 + ", expected to find a Float");
        }
    }

    public static float getFloat(JsonObject par0, String par1, float par2) {
        return par0.has(par1) ? getFloat(par0.get(par1), par1) : par2;
    }

    public static int getInt(JsonElement par0, String par1) {
        if (par0.isJsonPrimitive() && par0.getAsJsonPrimitive().isNumber()) {
            return par0.getAsInt();
        } else {
            throw new JsonSyntaxException("Expected " + par1 + " to be a Int, was " + toString(par0));
        }
    }

    public static int getInt(JsonObject par0, String par1) {
        if (par0.has(par1)) {
            return getInt(par0.get(par1), par1);
        } else {
            throw new JsonSyntaxException("Missing " + par1 + ", expected to find a Int");
        }
    }

    public static int getInt(JsonObject par0, String par1, int par2) {
        return par0.has(par1) ? getInt(par0.get(par1), par1) : par2;
    }

    public static JsonObject getJsonObject(JsonElement par0, String par1) {
        if (par0.isJsonObject()) {
            return par0.getAsJsonObject();
        } else {
            throw new JsonSyntaxException("Expected " + par1 + " to be a JsonObject, was " + toString(par0));
        }
    }

    public static JsonObject getJsonObject(JsonObject par0, String par1) {
        if (par0.has(par1)) {
            return getJsonObject(par0.get(par1), par1);
        } else {
            throw new JsonSyntaxException("Missing " + par1 + ", expected to find a JsonObject");
        }
    }

    public static JsonObject getJsonObject(JsonObject par0, String par1, JsonObject par2) {
        return par0.has(par1) ? getJsonObject(par0.get(par1), par1) : par2;
    }

    public static JsonArray getJsonArray(JsonElement par0, String par1) {
        if (par0.isJsonArray()) {
            return par0.getAsJsonArray();
        } else {
            throw new JsonSyntaxException("Expected " + par1 + " to be a JsonArray, was " + toString(par0));
        }
    }

    public static JsonArray getJsonArray(JsonObject par0, String par1) {
        if (par0.has(par1)) {
            return getJsonArray(par0.get(par1), par1);
        } else {
            throw new JsonSyntaxException("Missing " + par1 + ", expected to find a JsonArray");
        }
    }

    public static JsonArray getJsonArray(JsonObject par0, String par1, JsonArray par2) {
        return par0.has(par1) ? getJsonArray(par0.get(par1), par1) : par2;
    }

    public static String toString(JsonElement par0) {
        String var1 = org.apache.commons.lang3.StringUtils.abbreviateMiddle(String.valueOf(par0), "...", 10);
        if (par0 == null) {
            return "null (missing)";
        }

        if (par0.isJsonNull()) {
            return "null (json)";
        }

        if (par0.isJsonArray()) {
            return "an array (" + var1 + ")";
        }

        if (par0.isJsonObject()) {
            return "an object (" + var1 + ")";
        }

        if (par0.isJsonPrimitive()) {
            JsonPrimitive var2 = par0.getAsJsonPrimitive();
            if (var2.isNumber()) {
                return "a number (" + var1 + ")";
            }

            if (var2.isBoolean()) {
                return "a boolean (" + var1 + ")";
            }
        }

        return var1;
    }
}
