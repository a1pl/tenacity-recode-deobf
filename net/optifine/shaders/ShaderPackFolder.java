package net.optifine.shaders;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import net.optifine.util.StrUtils;

public class ShaderPackFolder implements IShaderPack {
    protected File packFile;

    public ShaderPackFolder(String par0, File par1) {
        this.packFile = par1;
    }

    @Override
    public void close() {
    }

    @Override
    public InputStream getResourceAsStream(String par0) {
        try {
            String var2 = StrUtils.removePrefixSuffix(par0, "/", "/");
            File var3 = new File(this.packFile, var2);
            return !var3.exists() ? null : new BufferedInputStream(new FileInputStream(var3));
        } catch (Exception var4) {
            return null;
        }
    }

    @Override
    public boolean hasDirectory(String par0) {
        File var2 = new File(this.packFile, par0.substring(1));
        return !var2.exists() ? false : var2.isDirectory();
    }

    @Override
    public String getName() {
        return this.packFile.getName();
    }
}
