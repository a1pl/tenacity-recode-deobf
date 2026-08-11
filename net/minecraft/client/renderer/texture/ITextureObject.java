package net.minecraft.client.renderer.texture;

import java.io.IOException;
import net.minecraft.client.resources.IResourceManager;
import net.optifine.shaders.MultiTexID;

public interface ITextureObject {
    void setBlurMipmap(boolean par0, boolean par1);

    void restoreLastBlurMipmap();

    void loadTexture(IResourceManager par0) throws IOException;

    int getGlTextureId();

    MultiTexID getMultiTexID();
}
