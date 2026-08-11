package net.minecraft.client.resources;

import com.google.common.collect.ImmutableSet;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.data.IMetadataSection;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.util.ResourceLocation;
import net.optifine.reflect.ReflectorForge;

public class DefaultResourcePack implements IResourcePack {
    public static final Set<String> defaultResourceDomains = ImmutableSet.of("minecraft");
    private final Map<String, File> mapAssets;

    public DefaultResourcePack(Map<String, File> par0) {
        this.mapAssets = par0;
    }

    @Override
    public InputStream getInputStream(ResourceLocation par0) throws IOException {
        InputStream var2 = this.getResourceStream(par0);
        if (var2 != null) {
            return var2;
        } else {
            InputStream var3 = this.getInputStreamAssets(par0);
            if (var3 != null) {
                return var3;
            } else {
                throw new FileNotFoundException(par0.getResourcePath());
            }
        }
    }

    public InputStream getInputStreamAssets(ResourceLocation par0) throws IOException, FileNotFoundException {
        File var2 = this.mapAssets.get(par0.toString());
        return var2 != null && var2.isFile() ? new FileInputStream(var2) : null;
    }

    private InputStream getResourceStream(ResourceLocation par0) {
        String var2 = "/assets/" + par0.getResourceDomain() + "/" + par0.getResourcePath();
        InputStream var3 = ReflectorForge.getOptiFineResourceStream(var2);
        return var3 != null ? var3 : DefaultResourcePack.class.getResourceAsStream(var2);
    }

    @Override
    public boolean resourceExists(ResourceLocation par0) {
        return this.getResourceStream(par0) != null || this.mapAssets.containsKey(par0.toString());
    }

    @Override
    public Set<String> getResourceDomains() {
        return defaultResourceDomains;
    }

    @Override
    public <T extends IMetadataSection> T getPackMetadata(IMetadataSerializer par0, String par1) throws IOException {
        try {
            FileInputStream var3 = new FileInputStream(this.mapAssets.get("pack.mcmeta"));
            return AbstractResourcePack.readMetadata(par0, var3, par1);
        } catch (RuntimeException | FileNotFoundException var4) {
            return null;
        }
    }

    @Override
    public BufferedImage getPackImage() throws IOException {
        return TextureUtil.readBufferedImage(
            DefaultResourcePack.class.getResourceAsStream("/" + new ResourceLocation("pack.png").getResourcePath())
        );
    }

    @Override
    public String getPackName() {
        return "Default";
    }
}
