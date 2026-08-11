package net.optifine.player;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.awt.Dimension;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map.Entry;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.src.Config;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.optifine.entity.model.CustomEntityModelParser;
import net.optifine.util.Json;

public class PlayerItemParser {
    private static JsonParser jsonParser = new JsonParser();
    public static final String ITEM_TYPE = "type";
    public static final String ITEM_TEXTURE_SIZE = "textureSize";
    public static final String ITEM_USE_PLAYER_TEXTURE = "usePlayerTexture";
    public static final String ITEM_MODELS = "models";
    public static final String MODEL_ID = "id";
    public static final String MODEL_BASE_ID = "baseId";
    public static final String MODEL_TYPE = "type";
    public static final String MODEL_TEXTURE = "texture";
    public static final String MODEL_TEXTURE_SIZE = "textureSize";
    public static final String MODEL_ATTACH_TO = "attachTo";
    public static final String MODEL_INVERT_AXIS = "invertAxis";
    public static final String MODEL_MIRROR_TEXTURE = "mirrorTexture";
    public static final String MODEL_TRANSLATE = "translate";
    public static final String MODEL_ROTATE = "rotate";
    public static final String MODEL_SCALE = "scale";
    public static final String MODEL_BOXES = "boxes";
    public static final String MODEL_SPRITES = "sprites";
    public static final String MODEL_SUBMODEL = "submodel";
    public static final String MODEL_SUBMODELS = "submodels";
    public static final String BOX_TEXTURE_OFFSET = "textureOffset";
    public static final String BOX_COORDINATES = "coordinates";
    public static final String BOX_SIZE_ADD = "sizeAdd";
    public static final String BOX_UV_DOWN = "uvDown";
    public static final String BOX_UV_UP = "uvUp";
    public static final String BOX_UV_NORTH = "uvNorth";
    public static final String BOX_UV_SOUTH = "uvSouth";
    public static final String BOX_UV_WEST = "uvWest";
    public static final String BOX_UV_EAST = "uvEast";
    public static final String BOX_UV_FRONT = "uvFront";
    public static final String BOX_UV_BACK = "uvBack";
    public static final String BOX_UV_LEFT = "uvLeft";
    public static final String BOX_UV_RIGHT = "uvRight";
    public static final String ITEM_TYPE_MODEL = "PlayerItem";
    public static final String MODEL_TYPE_BOX = "ModelBox";

    public static PlayerItemModel parseItemModel(JsonObject par0) {
        String var1 = Json.getString(par0, "type");
        if (!Config.equals(var1, "PlayerItem")) {
            throw new JsonParseException("Unknown model type: " + var1);
        }

        int[] var2 = Json.parseIntArray(par0.get("textureSize"), 2);
        checkNull(var2, "Missing texture size");
        Dimension var3 = new Dimension(var2[0], var2[1]);
        boolean var4 = Json.getBoolean(par0, "usePlayerTexture", false);
        JsonArray var5 = (JsonArray)par0.get("models");
        checkNull(var5, "Missing elements");
        HashMap var6 = new HashMap();
        ArrayList var7 = new ArrayList();
        new ArrayList();

        for (int var8 = 0; var8 < var5.size(); var8++) {
            JsonObject var9 = (JsonObject)var5.get(var8);
            String var10 = Json.getString(var9, "baseId");
            if (var10 != null) {
                JsonObject var11 = (JsonObject)var6.get(var10);
                if (var11 == null) {
                    Config.warn("BaseID not found: " + var10);
                    continue;
                }

                for (Entry var13 : var11.entrySet()) {
                    if (!var9.has((String)var13.getKey())) {
                        var9.add((String)var13.getKey(), (JsonElement)var13.getValue());
                    }
                }
            }

            String var15 = Json.getString(var9, "id");
            if (var15 != null) {
                if (!var6.containsKey(var15)) {
                    var6.put(var15, var9);
                } else {
                    Config.warn("Duplicate model ID: " + var15);
                }
            }

            PlayerItemRenderer var16 = parseItemRenderer(var9, var3);
            if (var16 != null) {
                var7.add(var16);
            }
        }

        PlayerItemRenderer[] var14 = var7.toArray(new PlayerItemRenderer[var7.size()]);
        return new PlayerItemModel(var3, var4, var14);
    }

    private static void checkNull(Object par0, String par1) {
        if (par0 == null) {
            throw new JsonParseException(par1);
        }
    }

    private static ResourceLocation makeResourceLocation(String par0) {
        int var1 = par0.indexOf(58);
        if (var1 < 0) {
            return new ResourceLocation(par0);
        }

        String var2 = par0.substring(0, var1);
        String var3 = par0.substring(var1 + 1);
        return new ResourceLocation(var2, var3);
    }

    private static int parseAttachModel(String par0) {
        if (par0 == null) {
            return 0;
        }

        if (par0.equals("body")) {
            return 0;
        }

        if (par0.equals("head")) {
            return 1;
        }

        if (par0.equals("leftArm")) {
            return 2;
        }

        if (par0.equals("rightArm")) {
            return 3;
        }

        if (par0.equals("leftLeg")) {
            return 4;
        }

        if (par0.equals("rightLeg")) {
            return 5;
        }

        if (par0.equals("cape")) {
            return 6;
        }

        Config.warn("Unknown attachModel: " + par0);
        return 0;
    }

    public static PlayerItemRenderer parseItemRenderer(JsonObject par0, Dimension par1) {
        String var2 = Json.getString(par0, "type");
        if (!Config.equals(var2, "ModelBox")) {
            Config.warn("Unknown model type: " + var2);
            return null;
        } else {
            String var3 = Json.getString(par0, "attachTo");
            int var4 = parseAttachModel(var3);
            ModelPlayerItem var5 = new ModelPlayerItem();
            var5.textureWidth = par1.width;
            var5.textureHeight = par1.height;
            ModelRenderer var6 = parseModelRenderer(par0, var5, (int[])null, (String)null);
            return new PlayerItemRenderer(var4, var6);
        }
    }

    public static ModelRenderer parseModelRenderer(JsonObject par0, ModelBase par1, int[] par2, String par3) {
        ModelRenderer var4 = new ModelRenderer(par1);
        String var5 = Json.getString(par0, "id");
        var4.setId(var5);
        float var6 = Json.getFloat(par0, "scale", 1.0F);
        var4.scaleX = var6;
        var4.scaleY = var6;
        var4.scaleZ = var6;
        String var7 = Json.getString(par0, "texture");
        if (var7 != null) {
            var4.setTextureLocation(CustomEntityModelParser.getResourceLocation(par3, var7, ".png"));
        }

        int[] var8 = Json.parseIntArray(par0.get("textureSize"), 2);
        if (var8 == null) {
            var8 = par2;
        }

        if (var8 != null) {
            var4.setTextureSize(var8[0], var8[1]);
        }

        String var9 = Json.getString(par0, "invertAxis", "").toLowerCase();
        boolean var10 = var9.contains("x");
        boolean var11 = var9.contains("y");
        boolean var12 = var9.contains("z");
        float[] var13 = Json.parseFloatArray(par0.get("translate"), 3, new float[3]);
        if (var10) {
            var13[0] = -var13[0];
        }

        if (var11) {
            var13[1] = -var13[1];
        }

        if (var12) {
            var13[2] = -var13[2];
        }

        float[] var14 = Json.parseFloatArray(par0.get("rotate"), 3, new float[3]);

        for (int var15 = 0; var15 < var14.length; var15++) {
            var14[var15] = var14[var15] / 180.0F * MathHelper.PI;
        }

        if (var10) {
            var14[0] = -var14[0];
        }

        if (var11) {
            var14[1] = -var14[1];
        }

        if (var12) {
            var14[2] = -var14[2];
        }

        var4.setRotationPoint(var13[0], var13[1], var13[2]);
        var4.rotateAngleX = var14[0];
        var4.rotateAngleY = var14[1];
        var4.rotateAngleZ = var14[2];
        String var26 = Json.getString(par0, "mirrorTexture", "").toLowerCase();
        boolean var16 = var26.contains("u");
        boolean var17 = var26.contains("v");
        if (var16) {
            var4.mirror = true;
        }

        if (var17) {
            var4.mirrorV = true;
        }

        JsonArray var18 = par0.getAsJsonArray("boxes");
        if (var18 != null) {
            for (int var19 = 0; var19 < var18.size(); var19++) {
                JsonObject var20 = var18.get(var19).getAsJsonObject();
                int[] var21 = Json.parseIntArray(var20.get("textureOffset"), 2);
                int[][] var22 = parseFaceUvs(var20);
                if (var21 == null && var22 == null) {
                    throw new JsonParseException("Texture offset not specified");
                }

                float[] var23 = Json.parseFloatArray(var20.get("coordinates"), 6);
                if (var23 == null) {
                    throw new JsonParseException("Coordinates not specified");
                }

                if (var10) {
                    var23[0] = -var23[0] - var23[3];
                }

                if (var11) {
                    var23[1] = -var23[1] - var23[4];
                }

                if (var12) {
                    var23[2] = -var23[2] - var23[5];
                }

                float var24 = Json.getFloat(var20, "sizeAdd", 0.0F);
                if (var22 != null) {
                    var4.addBox(var22, var23[0], var23[1], var23[2], var23[3], var23[4], var23[5], var24);
                } else {
                    var4.setTextureOffset(var21[0], var21[1]);
                    var4.addBox(var23[0], var23[1], var23[2], (int)var23[3], (int)var23[4], (int)var23[5], var24);
                }
            }
        }

        JsonArray var27 = par0.getAsJsonArray("sprites");
        if (var27 != null) {
            for (int var28 = 0; var28 < var27.size(); var28++) {
                JsonObject var30 = var27.get(var28).getAsJsonObject();
                int[] var33 = Json.parseIntArray(var30.get("textureOffset"), 2);
                if (var33 == null) {
                    throw new JsonParseException("Texture offset not specified");
                }

                float[] var35 = Json.parseFloatArray(var30.get("coordinates"), 6);
                if (var35 == null) {
                    throw new JsonParseException("Coordinates not specified");
                }

                if (var10) {
                    var35[0] = -var35[0] - var35[3];
                }

                if (var11) {
                    var35[1] = -var35[1] - var35[4];
                }

                if (var12) {
                    var35[2] = -var35[2] - var35[5];
                }

                float var37 = Json.getFloat(var30, "sizeAdd", 0.0F);
                var4.setTextureOffset(var33[0], var33[1]);
                var4.addSprite(var35[0], var35[1], var35[2], (int)var35[3], (int)var35[4], (int)var35[5], var37);
            }
        }

        JsonObject var29 = (JsonObject)par0.get("submodel");
        if (var29 != null) {
            ModelRenderer var31 = parseModelRenderer(var29, par1, var8, par3);
            var4.addChild(var31);
        }

        JsonArray var32 = (JsonArray)par0.get("submodels");
        if (var32 != null) {
            for (int var34 = 0; var34 < var32.size(); var34++) {
                JsonObject var36 = (JsonObject)var32.get(var34);
                ModelRenderer var38 = parseModelRenderer(var36, par1, var8, par3);
                if (var38.getId() != null) {
                    ModelRenderer var25 = var4.getChild(var38.getId());
                    if (var25 != null) {
                        Config.warn("Duplicate model ID: " + var38.getId());
                    }
                }

                var4.addChild(var38);
            }
        }

        return var4;
    }

    private static int[][] parseFaceUvs(JsonObject par0) {
        int[][] var1 = new int[][]{
            Json.parseIntArray(par0.get("uvDown"), 4),
            Json.parseIntArray(par0.get("uvUp"), 4),
            Json.parseIntArray(par0.get("uvNorth"), 4),
            Json.parseIntArray(par0.get("uvSouth"), 4),
            Json.parseIntArray(par0.get("uvWest"), 4),
            Json.parseIntArray(par0.get("uvEast"), 4)
        };
        if (var1[2] == null) {
            var1[2] = Json.parseIntArray(par0.get("uvFront"), 4);
        }

        if (var1[3] == null) {
            var1[3] = Json.parseIntArray(par0.get("uvBack"), 4);
        }

        if (var1[4] == null) {
            var1[4] = Json.parseIntArray(par0.get("uvLeft"), 4);
        }

        if (var1[5] == null) {
            var1[5] = Json.parseIntArray(par0.get("uvRight"), 4);
        }

        boolean var2 = false;

        for (int var3 = 0; var3 < var1.length; var3++) {
            if (var1[var3] != null) {
                var2 = true;
            }
        }

        return !var2 ? (int[][])null : var1;
    }
}
