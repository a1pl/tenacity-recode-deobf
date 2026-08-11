package net.minecraft.client.resources;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.Set;
import net.minecraft.client.resources.data.IMetadataSection;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.util.ResourceLocation;

public interface IResourcePack {
    InputStream getInputStream(ResourceLocation par0) throws IOException;

    boolean resourceExists(ResourceLocation par0);

    Set<String> getResourceDomains();

    <T extends IMetadataSection> T getPackMetadata(IMetadataSerializer par0, String par1) throws IOException;

    BufferedImage getPackImage() throws IOException;

    String getPackName();
}
