package net.minecraft.client.resources;

import com.google.common.collect.Maps;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;
import net.minecraft.client.resources.data.IMetadataSection;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;

public class SimpleResource implements IResource {
    private final Map<String, IMetadataSection> mapMetadataSections = Maps.newHashMap();
    private final String resourcePackName;
    private final ResourceLocation srResourceLocation;
    private final InputStream resourceInputStream;
    private final InputStream mcmetaInputStream;
    private final IMetadataSerializer srMetadataSerializer;
    private boolean mcmetaJsonChecked;
    private JsonObject mcmetaJson;

    public SimpleResource(
        String par0, ResourceLocation par1, InputStream par2, InputStream par3, IMetadataSerializer par4
    ) {
        this.resourcePackName = par0;
        this.srResourceLocation = par1;
        this.resourceInputStream = par2;
        this.mcmetaInputStream = par3;
        this.srMetadataSerializer = par4;
    }

    @Override
    public ResourceLocation getResourceLocation() {
        return this.srResourceLocation;
    }

    @Override
    public InputStream getInputStream() {
        return this.resourceInputStream;
    }

    @Override
    public boolean hasMetadata() {
        return this.mcmetaInputStream != null;
    }

    @Override
    public <T extends IMetadataSection> T getMetadata(String par0) {
        if (!this.hasMetadata()) {
            return null;
        }

        if (this.mcmetaJson == null && !this.mcmetaJsonChecked) {
            this.mcmetaJsonChecked = true;
            BufferedReader var2 = null;

            try {
                var2 = new BufferedReader(new InputStreamReader(this.mcmetaInputStream));
                this.mcmetaJson = new JsonParser().parse(var2).getAsJsonObject();
            } finally {
                IOUtils.closeQuietly(var2);
            }
        }

        IMetadataSection var6 = this.mapMetadataSections.get(par0);
        if (var6 == null) {
            var6 = this.srMetadataSerializer.parseMetadataSection(par0, this.mcmetaJson);
        }

        return (T)var6;
    }

    @Override
    public String getResourcePackName() {
        return this.resourcePackName;
    }

    @Override
    public boolean equals(Object par0) {
        if (this == par0) {
            return true;
        }

        if (!(par0 instanceof SimpleResource)) {
            return false;
        }

        SimpleResource var2 = (SimpleResource)par0;
        if (this.srResourceLocation != null) {
            if (!this.srResourceLocation.equals(var2.srResourceLocation)) {
                return false;
            }
        } else if (var2.srResourceLocation != null) {
            return false;
        }

        if (this.resourcePackName != null) {
            if (!this.resourcePackName.equals(var2.resourcePackName)) {
                return false;
            }
        } else if (var2.resourcePackName != null) {
            return false;
        }

        return true;
    }

    @Override
    public int hashCode() {
        int var1 = this.resourcePackName != null ? this.resourcePackName.hashCode() : 0;
        return 31 * var1 + (this.srResourceLocation != null ? this.srResourceLocation.hashCode() : 0);
    }
}
