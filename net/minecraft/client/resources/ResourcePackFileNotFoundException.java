package net.minecraft.client.resources;

import java.io.File;
import java.io.FileNotFoundException;

public class ResourcePackFileNotFoundException extends FileNotFoundException {
    public ResourcePackFileNotFoundException(File par0, String par1) {
        super(String.format("'%s' in ResourcePack '%s'", par1, par0));
    }
}
