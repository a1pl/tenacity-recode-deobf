package net.minecraft.client.resources;

import com.google.common.base.Charsets;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.data.IMetadataSection;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class AbstractResourcePack implements IResourcePack {
    private static final Logger resourceLog = LogManager.getLogger();
    public final File resourcePackFile;

    public AbstractResourcePack(File par0) {
        this.resourcePackFile = par0;
    }

    private static String locationToName(ResourceLocation par0) {
        return String.format("%s/%s/%s", "assets", par0.getResourceDomain(), par0.getResourcePath());
    }

    protected static String getRelativeName(File par0, File par1) {
        return par0.toURI().relativize(par1.toURI()).getPath();
    }

    @Override
    public InputStream getInputStream(ResourceLocation par0) throws IOException {
        return this.getInputStreamByName(locationToName(par0));
    }

    @Override
    public boolean resourceExists(ResourceLocation par0) {
        return this.hasResourceName(locationToName(par0));
    }

    protected abstract InputStream getInputStreamByName(String par0) throws IOException;

    protected abstract boolean hasResourceName(String par0);

    protected void logNameNotLowercase(String par0) {
        resourceLog.warn(
            "ResourcePack: ignored non-lowercase namespace: {} in {}", new Object[]{par0, this.resourcePackFile}
        );
    }

    @Override
    public <T extends IMetadataSection> T getPackMetadata(IMetadataSerializer par0, String par1) throws IOException {
        return readMetadata(par0, this.getInputStreamByName("pack.mcmeta"), par1);
    }

    static <T extends IMetadataSection> T readMetadata(IMetadataSerializer par0, InputStream par1, String par2) {
        JsonObject var3 = null;
        BufferedReader var4 = null;

        try {
            var4 = new BufferedReader(new InputStreamReader(par1, Charsets.UTF_8));
            var3 = new JsonParser().parse(var4).getAsJsonObject();
        } catch (RuntimeException var9) {
            throw new JsonParseException(var9);
        } finally {
            IOUtils.closeQuietly(var4);
        }

        return par0.parseMetadataSection(par2, var3);
    }

    @Override
    public BufferedImage getPackImage() throws IOException {
        BufferedImage var1 = TextureUtil.readBufferedImage(this.getInputStreamByName("pack.png"));
        if (var1 == null) {
            return null;
        }

        if (var1.getWidth() <= 64 && var1.getHeight() <= 64) {
            return var1;
        }

        BufferedImage var2 = new BufferedImage(64, 64, 2);
        Graphics var3 = var2.getGraphics();
        var3.drawImage(var1, 0, 0, 64, 64, null);
        var3.dispose();
        return var2;
    }

    @Override
    public String getPackName() {
        return this.resourcePackFile.getName();
    }
}
