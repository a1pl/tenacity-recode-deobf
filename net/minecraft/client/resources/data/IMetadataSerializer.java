package net.minecraft.client.resources.data;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.EnumTypeAdapterFactory;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.IRegistry;
import net.minecraft.util.RegistrySimple;

public class IMetadataSerializer {
    private final IRegistry<String, IMetadataSerializer.Registration<? extends IMetadataSection>> metadataSectionSerializerRegistry = new RegistrySimple<>();
    private final GsonBuilder gsonBuilder = new GsonBuilder();
    private Gson gson;

    public IMetadataSerializer() {
        this.gsonBuilder.registerTypeHierarchyAdapter(IChatComponent.class, new IChatComponent.Serializer());
        this.gsonBuilder.registerTypeHierarchyAdapter(ChatStyle.class, new ChatStyle.Serializer());
        this.gsonBuilder.registerTypeAdapterFactory(new EnumTypeAdapterFactory());
    }

    public <T extends IMetadataSection> void registerMetadataSectionType(
        IMetadataSectionSerializer<T> par0, Class<T> par1
    ) {
        this.metadataSectionSerializerRegistry
            .putObject(par0.getSectionName(), new IMetadataSerializer.Registration<>(par0, par1));
        this.gsonBuilder.registerTypeAdapter(par1, par0);
        this.gson = null;
    }

    public <T extends IMetadataSection> T parseMetadataSection(String par0, JsonObject par1) {
        if (par0 == null) {
            throw new IllegalArgumentException("Metadata section name cannot be null");
        } else if (!par1.has(par0)) {
            return null;
        } else if (!par1.get(par0).isJsonObject()) {
            throw new IllegalArgumentException(
                "Invalid metadata for '" + par0 + "' - expected object, found " + par1.get(par0)
            );
        } else {
            IMetadataSerializer.Registration var3 = this.metadataSectionSerializerRegistry.getObject(par0);
            if (var3 == null) {
                throw new IllegalArgumentException("Don't know how to handle metadata section '" + par0 + "'");
            } else {
                return (T)this.getGson().fromJson(par1.getAsJsonObject(par0), var3.clazz);
            }
        }
    }

    private Gson getGson() {
        if (this.gson == null) {
            this.gson = this.gsonBuilder.create();
        }

        return this.gson;
    }

    class Registration<T extends IMetadataSection> {
        final IMetadataSectionSerializer<T> section;
        final Class<T> clazz;

        private Registration(IMetadataSectionSerializer<T> par1, Class<T> par2) {
            this.section = par1;
            this.clazz = par2;
        }
    }
}
