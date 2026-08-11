package net.minecraft.client.renderer.block.model;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.JsonUtils;

public class BlockPartFace {
    public static final EnumFacing FACING_DEFAULT = null;
    public final EnumFacing cullFace;
    public final int tintIndex;
    public final String texture;
    public final BlockFaceUV blockFaceUV;

    public BlockPartFace(EnumFacing par0, int par1, String par2, BlockFaceUV par3) {
        this.cullFace = par0;
        this.tintIndex = par1;
        this.texture = par2;
        this.blockFaceUV = par3;
    }

    static class Deserializer implements JsonDeserializer<BlockPartFace> {
        public BlockPartFace deserialize(JsonElement par0, Type par1, JsonDeserializationContext par2) throws JsonParseException {
            JsonObject var4 = par0.getAsJsonObject();
            EnumFacing var5 = this.parseCullFace(var4);
            int var6 = this.parseTintIndex(var4);
            String var7 = this.parseTexture(var4);
            BlockFaceUV var8 = (BlockFaceUV)par2.deserialize(var4, BlockFaceUV.class);
            return new BlockPartFace(var5, var6, var7, var8);
        }

        protected int parseTintIndex(JsonObject par0) {
            return JsonUtils.getInt(par0, "tintindex", -1);
        }

        private String parseTexture(JsonObject par0) {
            return JsonUtils.getString(par0, "texture");
        }

        private EnumFacing parseCullFace(JsonObject par0) {
            String var2 = JsonUtils.getString(par0, "cullface", "");
            return EnumFacing.byName(var2);
        }
    }
}
