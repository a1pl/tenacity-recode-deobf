package net.minecraft.client.resources;

import com.google.common.collect.Sets;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;
import org.apache.commons.io.filefilter.DirectoryFileFilter;

public class FolderResourcePack extends AbstractResourcePack {
    public FolderResourcePack(File par0) {
        super(par0);
    }

    @Override
    protected InputStream getInputStreamByName(String par0) throws IOException {
        return new BufferedInputStream(new FileInputStream(new File(this.resourcePackFile, par0)));
    }

    @Override
    protected boolean hasResourceName(String par0) {
        return new File(this.resourcePackFile, par0).isFile();
    }

    @Override
    public Set<String> getResourceDomains() {
        HashSet var1 = Sets.newHashSet();
        File var2 = new File(this.resourcePackFile, "assets/");
        if (var2.isDirectory()) {
            for (File var6 : var2.listFiles(DirectoryFileFilter.DIRECTORY)) {
                String var7 = getRelativeName(var2, var6);
                if (!var7.equals(var7.toLowerCase())) {
                    this.logNameNotLowercase(var7);
                } else {
                    var1.add(var7.substring(0, var7.length() - 1));
                }
            }
        }

        return var1;
    }
}
