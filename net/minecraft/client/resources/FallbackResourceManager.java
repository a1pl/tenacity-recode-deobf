package net.minecraft.client.resources;

import com.google.common.collect.Lists;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class FallbackResourceManager implements IResourceManager {
    private static final Logger logger = LogManager.getLogger();
    protected final List<IResourcePack> resourcePacks = Lists.newArrayList();
    private final IMetadataSerializer frmMetadataSerializer;

    public FallbackResourceManager(IMetadataSerializer par0) {
        this.frmMetadataSerializer = par0;
    }

    public void addResourcePack(IResourcePack par0) {
        this.resourcePacks.add(par0);
    }

    @Override
    public Set<String> getResourceDomains() {
        return null;
    }

    @Override
    public IResource getResource(ResourceLocation par0) throws IOException {
        IResourcePack var2 = null;
        ResourceLocation var3 = getLocationMcmeta(par0);

        for (int var4 = this.resourcePacks.size() - 1; var4 >= 0; var4--) {
            IResourcePack var5 = this.resourcePacks.get(var4);
            if (var2 == null && var5.resourceExists(var3)) {
                var2 = var5;
            }

            if (var5.resourceExists(par0)) {
                InputStream var6 = null;
                if (var2 != null) {
                    var6 = this.getInputStream(var3, var2);
                }

                return new SimpleResource(
                    var5.getPackName(), par0, this.getInputStream(par0, var5), var6, this.frmMetadataSerializer
                );
            }
        }

        throw new FileNotFoundException(par0.toString());
    }

    protected InputStream getInputStream(ResourceLocation par0, IResourcePack par1) throws IOException {
        return par1.getInputStream(par0);
    }

    @Override
    public List<IResource> getAllResources(ResourceLocation par0) throws IOException {
        ArrayList var2 = Lists.newArrayList();
        ResourceLocation var3 = getLocationMcmeta(par0);

        for (IResourcePack var5 : this.resourcePacks) {
            if (var5.resourceExists(par0)) {
                InputStream var6 = var5.resourceExists(var3) ? this.getInputStream(var3, var5) : null;
                var2.add(
                    new SimpleResource(
                        var5.getPackName(), par0, this.getInputStream(par0, var5), var6, this.frmMetadataSerializer
                    )
                );
            }
        }

        if (var2.isEmpty()) {
            throw new FileNotFoundException(par0.toString());
        } else {
            return var2;
        }
    }

    static ResourceLocation getLocationMcmeta(ResourceLocation par0) {
        return new ResourceLocation(par0.getResourceDomain(), par0.getResourcePath() + ".mcmeta");
    }

    static class InputStreamLeakedResourceLogger extends InputStream {
        private final InputStream inputStream;
        private final String message;
        private boolean isClosed = false;

        public InputStreamLeakedResourceLogger(InputStream par0, ResourceLocation par1, String par2) {
            this.inputStream = par0;
            ByteArrayOutputStream var4 = new ByteArrayOutputStream();
            new Exception().printStackTrace(new PrintStream(var4));
            this.message = "Leaked resource: '" + par1 + "' loaded from pack: '" + par2 + "'\n" + var4.toString();
        }

        @Override
        public void close() throws IOException {
            this.inputStream.close();
            this.isClosed = true;
        }

        @Override
        protected void finalize() throws Throwable {
            if (!this.isClosed) {
                FallbackResourceManager.logger.warn(this.message);
            }

            super.finalize();
        }

        @Override
        public int read() throws IOException {
            return this.inputStream.read();
        }
    }
}
