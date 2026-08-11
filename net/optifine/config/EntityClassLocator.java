package net.optifine.config;

import net.minecraft.util.ResourceLocation;
import net.optifine.util.EntityUtils;

public class EntityClassLocator implements IObjectLocator {
    @Override
    public Object getObject(ResourceLocation par0) {
        return EntityUtils.getEntityClassByName(par0.getResourcePath());
    }
}
