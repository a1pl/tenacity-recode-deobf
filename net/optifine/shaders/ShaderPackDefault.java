package net.optifine.shaders;

import java.io.InputStream;

public class ShaderPackDefault implements IShaderPack {
    @Override
    public void close() {
    }

    @Override
    public InputStream getResourceAsStream(String par0) {
        return ShaderPackDefault.class.getResourceAsStream(par0);
    }

    @Override
    public String getName() {
        return "(internal)";
    }

    @Override
    public boolean hasDirectory(String par0) {
        return false;
    }
}
