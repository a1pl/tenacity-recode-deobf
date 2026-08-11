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
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.resources.model.ModelRotation;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;

public class ModelBlockDefinition {
    static final Gson GSON = new GsonBuilder()
        .registerTypeAdapter(ModelBlockDefinition.class, new ModelBlockDefinition.Deserializer())
        .registerTypeAdapter(ModelBlockDefinition.Variant.class, new ModelBlockDefinition$Variant$Deserializer())
        .create();
    private final Map<String, ModelBlockDefinition.Variants> mapVariants = Maps.newHashMap();

    public static ModelBlockDefinition parseFromReader(Reader par0) {
        return (ModelBlockDefinition)GSON.fromJson(par0, ModelBlockDefinition.class);
    }

    public ModelBlockDefinition(Collection<ModelBlockDefinition.Variants> par0) {
        for (ModelBlockDefinition.Variants var3 : par0) {
            this.mapVariants.put(var3.name, var3);
        }
    }

    public ModelBlockDefinition(List<ModelBlockDefinition> par0) {
        for (ModelBlockDefinition var3 : par0) {
            this.mapVariants.putAll(var3.mapVariants);
        }
    }

    public ModelBlockDefinition.Variants getVariants(String par0) {
        ModelBlockDefinition.Variants var2 = this.mapVariants.get(par0);
        if (var2 == null) {
            throw new ModelBlockDefinition.MissingVariantException();
        } else {
            return var2;
        }
    }

    @Override
    public boolean equals(Object par0) {
        if (this == par0) {
            return true;
        } else if (par0 instanceof ModelBlockDefinition) {
            ModelBlockDefinition var2 = (ModelBlockDefinition)par0;
            return this.mapVariants.equals(var2.mapVariants);
        } else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        return this.mapVariants.hashCode();
    }

    public static class Deserializer implements JsonDeserializer<ModelBlockDefinition> {
        public ModelBlockDefinition deserialize(JsonElement par0, Type par1, JsonDeserializationContext par2) throws JsonParseException {
            JsonObject var4 = par0.getAsJsonObject();
            List var5 = this.parseVariantsList(par2, var4);
            return new ModelBlockDefinition((Collection<ModelBlockDefinition.Variants>)var5);
        }

        protected List<ModelBlockDefinition.Variants> parseVariantsList(
            JsonDeserializationContext par0, JsonObject par1
        ) {
            JsonObject var3 = JsonUtils.getJsonObject(par1, "variants");
            ArrayList var4 = Lists.newArrayList();

            for (Entry var6 : var3.entrySet()) {
                var4.add(this.parseVariants(par0, var6));
            }

            return var4;
        }

        protected ModelBlockDefinition.Variants parseVariants(
            JsonDeserializationContext par0, Entry<String, JsonElement> par1
        ) {
            String var3 = (String)par1.getKey();
            ArrayList var4 = Lists.newArrayList();
            JsonElement var5 = (JsonElement)par1.getValue();
            if (var5.isJsonArray()) {
                for (JsonElement var7 : var5.getAsJsonArray()) {
                    var4.add((ModelBlockDefinition.Variant)par0.deserialize(var7, ModelBlockDefinition.Variant.class));
                }
            } else {
                var4.add((ModelBlockDefinition.Variant)par0.deserialize(var5, ModelBlockDefinition.Variant.class));
            }

            return new ModelBlockDefinition.Variants(var3, var4);
        }
    }

    public class MissingVariantException extends RuntimeException {
    }

    public static class Variant {
        private final ResourceLocation modelLocation;
        private final ModelRotation modelRotation;
        private final boolean uvLock;
        private final int weight;

        public Variant(ResourceLocation par0, ModelRotation par1, boolean par2, int par3) {
            this.modelLocation = par0;
            this.modelRotation = par1;
            this.uvLock = par2;
            this.weight = par3;
        }

        public ResourceLocation getModelLocation() {
            return this.modelLocation;
        }

        public ModelRotation getRotation() {
            return this.modelRotation;
        }

        public boolean isUvLocked() {
            return this.uvLock;
        }

        public int getWeight() {
            return this.weight;
        }

        @Override
        public boolean equals(Object par0) {
            if (this == par0) {
                return true;
            }

            if (!(par0 instanceof ModelBlockDefinition.Variant)) {
                return false;
            }

            ModelBlockDefinition.Variant var2 = (ModelBlockDefinition.Variant)par0;
            return this.modelLocation.equals(var2.modelLocation)
                && this.modelRotation == var2.modelRotation
                && this.uvLock == var2.uvLock;
        }

        @Override
        public int hashCode() {
            int var1 = this.modelLocation.hashCode();
            var1 = 31 * var1 + (this.modelRotation != null ? this.modelRotation.hashCode() : 0);
            return 31 * var1 + (this.uvLock ? 1 : 0);
        }
    }

    public static class Variants {
        private final String name;
        private final List<ModelBlockDefinition.Variant> listVariants;

        public Variants(String par0, List<ModelBlockDefinition.Variant> par1) {
            this.name = par0;
            this.listVariants = par1;
        }

        public List<ModelBlockDefinition.Variant> getVariants() {
            return this.listVariants;
        }

        @Override
        public boolean equals(Object par0) {
            if (this == par0) {
                return true;
            }

            if (!(par0 instanceof ModelBlockDefinition.Variants)) {
                return false;
            }

            ModelBlockDefinition.Variants var2 = (ModelBlockDefinition.Variants)par0;
            return !this.name.equals(var2.name) ? false : this.listVariants.equals(var2.listVariants);
        }

        @Override
        public int hashCode() {
            int var1 = this.name.hashCode();
            return 31 * var1 + this.listVariants.hashCode();
        }
    }
}
