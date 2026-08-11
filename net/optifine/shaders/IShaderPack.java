package net.optifine.shaders;

import java.io.InputStream;

public interface IShaderPack {
    String getName();

    InputStream getResourceAsStream(String par0);

    boolean hasDirectory(String par0);

    void close();
}
