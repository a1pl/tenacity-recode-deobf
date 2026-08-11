package net.minecraft.client.resources;

import java.util.List;

public interface IReloadableResourceManager extends IResourceManager {
    void reloadResources(List<IResourcePack> par0);

    void registerReloadListener(IResourceManagerReloadListener par0);
}
