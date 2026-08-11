package net.minecraft.client.resources;

import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SimpleReloadableResourceManager implements IReloadableResourceManager {
    private static final Logger logger = LogManager.getLogger();
    private static final Joiner joinerResourcePacks = Joiner.on(", ");
    private final Map<String, FallbackResourceManager> domainResourceManagers = Maps.newHashMap();
    private final List<IResourceManagerReloadListener> reloadListeners = Lists.newArrayList();
    private final Set<String> setResourceDomains = Sets.newLinkedHashSet();
    private final IMetadataSerializer rmMetadataSerializer;

    public SimpleReloadableResourceManager(IMetadataSerializer par0) {
        this.rmMetadataSerializer = par0;
    }

    public void reloadResourcePack(IResourcePack par0) {
        for (String var3 : par0.getResourceDomains()) {
            this.setResourceDomains.add(var3);
            FallbackResourceManager var4 = this.domainResourceManagers.get(var3);
            if (var4 == null) {
                var4 = new FallbackResourceManager(this.rmMetadataSerializer);
                this.domainResourceManagers.put(var3, var4);
            }

            var4.addResourcePack(par0);
        }
    }

    @Override
    public Set<String> getResourceDomains() {
        return this.setResourceDomains;
    }

    @Override
    public IResource getResource(ResourceLocation par0) throws IOException {
        IResourceManager var2 = this.domainResourceManagers.get(par0.getResourceDomain());
        if (var2 != null) {
            return var2.getResource(par0);
        } else {
            throw new FileNotFoundException(par0.toString());
        }
    }

    @Override
    public List<IResource> getAllResources(ResourceLocation par0) throws IOException {
        IResourceManager var2 = this.domainResourceManagers.get(par0.getResourceDomain());
        if (var2 != null) {
            return var2.getAllResources(par0);
        } else {
            throw new FileNotFoundException(par0.toString());
        }
    }

    private void clearResources() {
        this.domainResourceManagers.clear();
        this.setResourceDomains.clear();
    }

    @Override
    public void reloadResources(List<IResourcePack> par0) {
        this.clearResources();
        logger.info(
            "Reloading ResourceManager: "
                + joinerResourcePacks.join(Iterables.transform(par0, new Function<IResourcePack, String>() {
                    public String apply(IResourcePack par0) {
                        return par0.getPackName();
                    }
                }))
        );

        for (IResourcePack var3 : par0) {
            this.reloadResourcePack(var3);
        }

        this.notifyReloadListeners();
    }

    @Override
    public void registerReloadListener(IResourceManagerReloadListener par0) {
        this.reloadListeners.add(par0);
        par0.onResourceManagerReload(this);
    }

    private void notifyReloadListeners() {
        for (IResourceManagerReloadListener var2 : this.reloadListeners) {
            var2.onResourceManagerReload(this);
        }
    }
}
