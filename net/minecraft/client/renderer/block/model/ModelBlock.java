package net.minecraft.client.renderer.block.model;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.io.Reader;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ModelBlock {
    private static final Logger LOGGER = LogManager.getLogger();
    static final Gson SERIALIZER = new GsonBuilder()
        .registerTypeAdapter(ModelBlock.class, new ModelBlock.Deserializer())
        .registerTypeAdapter(BlockPart.class, new BlockPart.Deserializer())
        .registerTypeAdapter(BlockPartFace.class, new BlockPartFace.Deserializer())
        .registerTypeAdapter(BlockFaceUV.class, new BlockFaceUV.Deserializer())
        .registerTypeAdapter(ItemTransformVec3f.class, new ItemTransformVec3f.Deserializer())
        .registerTypeAdapter(ItemCameraTransforms.class, new ItemCameraTransforms.Deserializer())
        .create();
    private final List<BlockPart> elements;
    private final boolean gui3d;
    private final boolean ambientOcclusion;
    private ItemCameraTransforms cameraTransforms;
    public String name = "";
    protected final Map<String, String> textures;
    protected ModelBlock parent;
    protected ResourceLocation parentLocation;

    public static ModelBlock deserialize(Reader par0) {
        return (ModelBlock)SERIALIZER.fromJson(par0, ModelBlock.class);
    }

    public static ModelBlock deserialize(String par0) {
        return deserialize(new StringReader(par0));
    }

    protected ModelBlock(
        List<BlockPart> par0, Map<String, String> par1, boolean par2, boolean par3, ItemCameraTransforms par4
    ) {
        this((ResourceLocation)null, par0, par1, par2, par3, par4);
    }

    protected ModelBlock(
        ResourceLocation par0, Map<String, String> par1, boolean par2, boolean par3, ItemCameraTransforms par4
    ) {
        this(par0, Collections.emptyList(), par1, par2, par3, par4);
    }

    private ModelBlock(
        ResourceLocation par0,
        List<BlockPart> par1,
        Map<String, String> par2,
        boolean par3,
        boolean par4,
        ItemCameraTransforms par5
    ) {
        this.elements = par1;
        this.ambientOcclusion = par3;
        this.gui3d = par4;
        this.textures = par2;
        this.parentLocation = par0;
        this.cameraTransforms = par5;
    }

    public List<BlockPart> getElements() {
        return this.hasParent() ? this.parent.getElements() : this.elements;
    }

    private boolean hasParent() {
        return this.parent != null;
    }

    public boolean isAmbientOcclusion() {
        return this.hasParent() ? this.parent.isAmbientOcclusion() : this.ambientOcclusion;
    }

    public boolean isGui3d() {
        return this.gui3d;
    }

    public boolean isResolved() {
        return this.parentLocation == null || this.parent != null && this.parent.isResolved();
    }

    public void getParentFromMap(Map<ResourceLocation, ModelBlock> par0) {
        if (this.parentLocation != null) {
            this.parent = (ModelBlock)par0.get(this.parentLocation);
        }
    }

    public boolean isTexturePresent(String par0) {
        return !"missingno".equals(this.resolveTextureName(par0));
    }

    public String resolveTextureName(String par0) {
        if (!this.startsWithHash(par0)) {
            par0 = '#' + par0;
        }

        return this.resolveTextureName(par0, new ModelBlock.Bookkeep(this));
    }

    private String resolveTextureName(String par0, ModelBlock.Bookkeep par1) {
        if (this.startsWithHash(par0)) {
            if (this == par1.modelExt) {
                LOGGER.warn("Unable to resolve texture due to upward reference: " + par0 + " in " + this.name);
                return "missingno";
            }

            String var3 = this.textures.get(par0.substring(1));
            if (var3 == null && this.hasParent()) {
                var3 = this.parent.resolveTextureName(par0, par1);
            }

            par1.modelExt = this;
            if (var3 != null && this.startsWithHash(var3)) {
                var3 = par1.model.resolveTextureName(var3, par1);
            }

            return var3 != null && !this.startsWithHash(var3) ? var3 : "missingno";
        } else {
            return par0;
        }
    }

    private boolean startsWithHash(String par0) {
        return par0.charAt(0) == '#';
    }

    public ResourceLocation getParentLocation() {
        return this.parentLocation;
    }

    public ModelBlock getRootModel() {
        return this.hasParent() ? this.parent.getRootModel() : this;
    }

    public ItemCameraTransforms getAllTransforms() {
        ItemTransformVec3f var1 = this.getTransform(ItemCameraTransforms.TransformType.THIRD_PERSON);
        ItemTransformVec3f var2 = this.getTransform(ItemCameraTransforms.TransformType.FIRST_PERSON);
        ItemTransformVec3f var3 = this.getTransform(ItemCameraTransforms.TransformType.HEAD);
        ItemTransformVec3f var4 = this.getTransform(ItemCameraTransforms.TransformType.GUI);
        ItemTransformVec3f var5 = this.getTransform(ItemCameraTransforms.TransformType.GROUND);
        ItemTransformVec3f var6 = this.getTransform(ItemCameraTransforms.TransformType.FIXED);
        return new ItemCameraTransforms(var1, var2, var3, var4, var5, var6);
    }

    private ItemTransformVec3f getTransform(ItemCameraTransforms.TransformType par0) {
        return this.parent != null && !this.cameraTransforms.func_181687_c(par0)
            ? this.parent.getTransform(par0)
            : this.cameraTransforms.getTransform(par0);
    }

    public static void checkModelHierarchy(Map<ResourceLocation, ModelBlock> par0) {
        for (ModelBlock var2 : par0.values()) {
            try {
                ModelBlock var3 = var2.parent;

                for (ModelBlock var4 = var3.parent; var3 != var4; var4 = var4.parent.parent) {
                    var3 = var3.parent;
                }

                throw new ModelBlock.LoopException();
            } catch (NullPointerException var5) {
            }
        }
    }

    static final class Bookkeep {
        public final ModelBlock model;
        public ModelBlock modelExt;

        private Bookkeep(ModelBlock par0) {
            this.model = par0;
        }
    }

    public static class Deserializer implements JsonDeserializer<ModelBlock> {
        public ModelBlock deserialize(JsonElement par0, Type par1, JsonDeserializationContext par2) throws JsonParseException {
            JsonObject var4 = par0.getAsJsonObject();
            List var5 = this.getModelElements(par2, var4);
            String var6 = this.getParent(var4);
            boolean var7 = StringUtils.isEmpty(var6);
            boolean var8 = var5.isEmpty();
            if (var8 && var7) {
                throw new JsonParseException("BlockModel requires either elements or parent, found neither");
            }

            if (!var7 && !var8) {
                throw new JsonParseException("BlockModel requires either elements or parent, found both");
            }

            Map var9 = this.getTextures(var4);
            boolean var10 = this.getAmbientOcclusionEnabled(var4);
            ItemCameraTransforms var11 = ItemCameraTransforms.DEFAULT;
            if (var4.has("display")) {
                JsonObject var12 = JsonUtils.getJsonObject(var4, "display");
                var11 = (ItemCameraTransforms)par2.deserialize(var12, ItemCameraTransforms.class);
            }

            return var8
                ? new ModelBlock(new ResourceLocation(var6), var9, var10, true, var11)
                : new ModelBlock(var5, var9, var10, true, var11);
        }

        private Map<String, String> getTextures(JsonObject par0) {
            HashMap var2 = Maps.newHashMap();
            if (par0.has("textures")) {
                JsonObject var3 = par0.getAsJsonObject("textures");

                for (Entry var5 : var3.entrySet()) {
                    var2.put(var5.getKey(), ((JsonElement)var5.getValue()).getAsString());
                }
            }

            return var2;
        }

        private String getParent(JsonObject par0) {
            return JsonUtils.getString(par0, "parent", "");
        }

        protected boolean getAmbientOcclusionEnabled(JsonObject par0) {
            return JsonUtils.getBoolean(par0, "ambientocclusion", true);
        }

        protected List<BlockPart> getModelElements(JsonDeserializationContext par0, JsonObject par1) {
            ArrayList var3 = Lists.newArrayList();
            if (par1.has("elements")) {
                for (JsonElement var5 : JsonUtils.getJsonArray(par1, "elements")) {
                    var3.add((BlockPart)par0.deserialize(var5, BlockPart.class));
                }
            }

            return var3;
        }
    }

    public static class LoopException extends RuntimeException {
    }
}
