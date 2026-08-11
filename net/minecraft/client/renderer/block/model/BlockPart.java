package net.minecraft.client.renderer.block.model;

import com.google.common.collect.Maps;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.EnumMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.MathHelper;
import org.lwjglx.util.vector.Vector3f;

public class BlockPart {
    public final Vector3f positionFrom;
    public final Vector3f positionTo;
    public final Map<EnumFacing, BlockPartFace> mapFaces;
    public final BlockPartRotation partRotation;
    public final boolean shade;

    public BlockPart(
        Vector3f par0, Vector3f par1, Map<EnumFacing, BlockPartFace> par2, BlockPartRotation par3, boolean par4
    ) {
        this.positionFrom = par0;
        this.positionTo = par1;
        this.mapFaces = par2;
        this.partRotation = par3;
        this.shade = par4;
        this.setDefaultUvs();
    }

    private void setDefaultUvs() {
        for (Entry var2 : this.mapFaces.entrySet()) {
            float[] var3 = this.getFaceUvs((EnumFacing)var2.getKey());
            ((BlockPartFace)var2.getValue()).blockFaceUV.setUvs(var3);
        }
    }

    private float[] getFaceUvs(EnumFacing par0) {
        float[] var2;
        switch (par0) {
            case DOWN:
            case UP:
                var2 = new float[]{this.positionFrom.x, this.positionFrom.z, this.positionTo.x, this.positionTo.z};
                break;
            case NORTH:
            case SOUTH:
                var2 = new float[]{
                    this.positionFrom.x, 16.0F - this.positionTo.y, this.positionTo.x, 16.0F - this.positionFrom.y
                };
                break;
            case WEST:
            case EAST:
                var2 = new float[]{
                    this.positionFrom.z, 16.0F - this.positionTo.y, this.positionTo.z, 16.0F - this.positionFrom.y
                };
                break;
            default:
                throw new NullPointerException();
        }

        return var2;
    }

    static class Deserializer implements JsonDeserializer<BlockPart> {
        public BlockPart deserialize(JsonElement par0, Type par1, JsonDeserializationContext par2) throws JsonParseException {
            JsonObject var4 = par0.getAsJsonObject();
            Vector3f var5 = this.parsePositionFrom(var4);
            Vector3f var6 = this.parsePositionTo(var4);
            BlockPartRotation var7 = this.parseRotation(var4);
            Map var8 = this.parseFacesCheck(par2, var4);
            if (var4.has("shade") && !JsonUtils.isBoolean(var4, "shade")) {
                throw new JsonParseException("Expected shade to be a Boolean");
            }

            boolean var9 = JsonUtils.getBoolean(var4, "shade", true);
            return new BlockPart(var5, var6, var8, var7, var9);
        }

        private BlockPartRotation parseRotation(JsonObject par0) {
            BlockPartRotation var2 = null;
            if (par0.has("rotation")) {
                JsonObject var3 = JsonUtils.getJsonObject(par0, "rotation");
                Vector3f var4 = this.parsePosition(var3, "origin");
                var4.scale(0.0625F);
                EnumFacing.Axis var5 = this.parseAxis(var3);
                float var6 = this.parseAngle(var3);
                boolean var7 = JsonUtils.getBoolean(var3, "rescale", false);
                var2 = new BlockPartRotation(var4, var5, var6, var7);
            }

            return var2;
        }

        private float parseAngle(JsonObject par0) {
            float var2 = JsonUtils.getFloat(par0, "angle");
            if (var2 != 0.0F && MathHelper.abs(var2) != 22.5F && MathHelper.abs(var2) != 45.0F) {
                throw new JsonParseException("Invalid rotation " + var2 + " found, only -45/-22.5/0/22.5/45 allowed");
            } else {
                return var2;
            }
        }

        private EnumFacing.Axis parseAxis(JsonObject par0) {
            String var2 = JsonUtils.getString(par0, "axis");
            EnumFacing.Axis var3 = EnumFacing.Axis.byName(var2.toLowerCase());
            if (var3 == null) {
                throw new JsonParseException("Invalid rotation axis: " + var2);
            } else {
                return var3;
            }
        }

        private Map<EnumFacing, BlockPartFace> parseFacesCheck(JsonDeserializationContext par0, JsonObject par1) {
            Map var3 = this.parseFaces(par0, par1);
            if (var3.isEmpty()) {
                throw new JsonParseException("Expected between 1 and 6 unique faces, got 0");
            } else {
                return var3;
            }
        }

        private Map<EnumFacing, BlockPartFace> parseFaces(JsonDeserializationContext par0, JsonObject par1) {
            EnumMap var3 = Maps.newEnumMap(EnumFacing.class);
            JsonObject var4 = JsonUtils.getJsonObject(par1, "faces");

            for (Entry var6 : var4.entrySet()) {
                EnumFacing var7 = this.parseEnumFacing((String)var6.getKey());
                var3.put(var7, (BlockPartFace)par0.deserialize((JsonElement)var6.getValue(), BlockPartFace.class));
            }

            return var3;
        }

        private EnumFacing parseEnumFacing(String par0) {
            EnumFacing var2 = EnumFacing.byName(par0);
            if (var2 == null) {
                throw new JsonParseException("Unknown facing: " + par0);
            } else {
                return var2;
            }
        }

        private Vector3f parsePositionTo(JsonObject par0) {
            Vector3f var2 = this.parsePosition(par0, "to");
            if (var2.x >= -16.0F
                && var2.y >= -16.0F
                && var2.z >= -16.0F
                && var2.x <= 32.0F
                && var2.y <= 32.0F
                && var2.z <= 32.0F) {
                return var2;
            } else {
                throw new JsonParseException("'to' specifier exceeds the allowed boundaries: " + var2);
            }
        }

        private Vector3f parsePositionFrom(JsonObject par0) {
            Vector3f var2 = this.parsePosition(par0, "from");
            if (var2.x >= -16.0F
                && var2.y >= -16.0F
                && var2.z >= -16.0F
                && var2.x <= 32.0F
                && var2.y <= 32.0F
                && var2.z <= 32.0F) {
                return var2;
            } else {
                throw new JsonParseException("'from' specifier exceeds the allowed boundaries: " + var2);
            }
        }

        private Vector3f parsePosition(JsonObject par0, String par1) {
            JsonArray var3 = JsonUtils.getJsonArray(par0, par1);
            if (var3.size() != 3) {
                throw new JsonParseException("Expected 3 " + par1 + " values, found: " + var3.size());
            }

            float[] var4 = new float[3];

            for (int var5 = 0; var5 < var4.length; var5++) {
                var4[var5] = JsonUtils.getFloat(var3.get(var5), par1 + "[" + var5 + "]");
            }

            return new Vector3f(var4[0], var4[1], var4[2]);
        }
    }
}
