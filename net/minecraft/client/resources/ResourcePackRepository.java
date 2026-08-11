package net.minecraft.client.resources;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.hash.Hashing;
import com.google.common.io.Files;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import java.awt.image.BufferedImage;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreenWorking;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.client.resources.data.PackMetadataSection;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.HttpUtil;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.comparator.LastModifiedFileComparator;
import org.apache.commons.io.filefilter.IOFileFilter;
import org.apache.commons.io.filefilter.TrueFileFilter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ResourcePackRepository {
    private static final Logger logger = LogManager.getLogger();
    private static final FileFilter resourcePackFilter = new FileFilter() {
        @Override
        public boolean accept(File par0) {
            boolean var2 = par0.isFile() && par0.getName().endsWith(".zip");
            boolean var3 = par0.isDirectory() && new File(par0, "pack.mcmeta").isFile();
            return var2 || var3;
        }
    };
    private final File dirResourcepacks;
    public final IResourcePack rprDefaultResourcePack;
    private final File dirServerResourcepacks;
    public final IMetadataSerializer rprMetadataSerializer;
    private IResourcePack resourcePackInstance;
    private final ReentrantLock lock = new ReentrantLock();
    private ListenableFuture<Object> downloadingPacks;
    private List<ResourcePackRepository.Entry> repositoryEntriesAll = Lists.newArrayList();
    public List<ResourcePackRepository.Entry> repositoryEntries = Lists.newArrayList();

    public ResourcePackRepository(File par0, File par1, IResourcePack par2, IMetadataSerializer par3, GameSettings par4) {
        this.dirResourcepacks = par0;
        this.dirServerResourcepacks = par1;
        this.rprDefaultResourcePack = par2;
        this.rprMetadataSerializer = par3;
        this.fixDirResourcepacks();
        this.updateRepositoryEntriesAll();
        Iterator var6 = par4.resourcePacks.iterator();

        while (var6.hasNext()) {
            String var7 = (String)var6.next();

            for (ResourcePackRepository.Entry var9 : this.repositoryEntriesAll) {
                if (var9.getResourcePackName().equals(var7)) {
                    if (var9.func_183027_f() == 1
                        || par4.incompatibleResourcePacks.contains(var9.getResourcePackName())) {
                        this.repositoryEntries.add(var9);
                        break;
                    }

                    var6.remove();
                    logger.warn(
                        "Removed selected resource pack {} because it's no longer compatible",
                        new Object[]{var9.getResourcePackName()}
                    );
                }
            }
        }
    }

    private void fixDirResourcepacks() {
        if (this.dirResourcepacks.exists()) {
            if (!this.dirResourcepacks.isDirectory()
                && (!this.dirResourcepacks.delete() || !this.dirResourcepacks.mkdirs())) {
                logger.warn(
                    "Unable to recreate resourcepack folder, it exists but is not a directory: "
                        + this.dirResourcepacks
                );
            }
        } else if (!this.dirResourcepacks.mkdirs()) {
            logger.warn("Unable to create resourcepack folder: " + this.dirResourcepacks);
        }
    }

    private List<File> getResourcePackFiles() {
        return this.dirResourcepacks.isDirectory()
            ? Arrays.asList(this.dirResourcepacks.listFiles(resourcePackFilter))
            : Collections.emptyList();
    }

    public void updateRepositoryEntriesAll() {
        ArrayList var1 = Lists.newArrayList();

        for (File var3 : this.getResourcePackFiles()) {
            ResourcePackRepository.Entry var4 = new ResourcePackRepository.Entry(var3);
            if (!this.repositoryEntriesAll.contains(var4)) {
                try {
                    var4.updateResourcePack();
                    var1.add(var4);
                } catch (Exception var6) {
                    var1.remove(var4);
                }
            } else {
                int var5 = this.repositoryEntriesAll.indexOf(var4);
                if (var5 > -1 && var5 < this.repositoryEntriesAll.size()) {
                    var1.add(this.repositoryEntriesAll.get(var5));
                }
            }
        }

        this.repositoryEntriesAll.removeAll(var1);

        for (ResourcePackRepository.Entry var8 : this.repositoryEntriesAll) {
            var8.closeResourcePack();
        }

        this.repositoryEntriesAll = var1;
    }

    public List<ResourcePackRepository.Entry> getRepositoryEntriesAll() {
        return ImmutableList.copyOf(this.repositoryEntriesAll);
    }

    public List<ResourcePackRepository.Entry> getRepositoryEntries() {
        return ImmutableList.copyOf(this.repositoryEntries);
    }

    public void setRepositories(List<ResourcePackRepository.Entry> par0) {
        this.repositoryEntries.clear();
        this.repositoryEntries.addAll(par0);
    }

    public File getDirResourcepacks() {
        return this.dirResourcepacks;
    }

    public ListenableFuture<Object> downloadResourcePack(String par0, String par1) {
        String var3;
        if (par1.matches("^[a-f0-9]{40}$")) {
            var3 = par1;
        } else {
            var3 = "legacy";
        }

        final File var4 = new File(this.dirServerResourcepacks, var3);
        this.lock.lock();

        try {
            this.clearResourcePack();
            if (var4.exists() && par1.length() == 40) {
                try {
                    String var5 = Hashing.sha1().hashBytes(Files.toByteArray(var4)).toString();
                    if (var5.equals(par1)) {
                        return this.setResourcePackInstance(var4);
                    }

                    logger.warn(
                        "File " + var4 + " had wrong hash (expected " + par1 + ", found " + var5 + "). Deleting it."
                    );
                    FileUtils.deleteQuietly(var4);
                } catch (IOException var14) {
                    logger.warn("File " + var4 + " couldn't be hashed. Deleting it.", var14);
                    FileUtils.deleteQuietly(var4);
                }
            }

            this.deleteOldServerResourcesPacks();
            final GuiScreenWorking var16 = new GuiScreenWorking();
            Map var6 = Minecraft.getSessionInfo();
            final Minecraft var7 = Minecraft.getMinecraft();
            Futures.getUnchecked(var7.addScheduledTask(new Runnable() {
                @Override
                public void run() {
                    var7.displayGuiScreen(var16);
                }
            }));
            final SettableFuture var8 = SettableFuture.create();
            this.downloadingPacks = HttpUtil.downloadResourcePack(var4, par0, var6, 52428800, var16, var7.getProxy());
            Futures.addCallback(this.downloadingPacks, new FutureCallback<Object>() {
                public void onSuccess(Object par0) {
                    ResourcePackRepository.this.setResourcePackInstance(var4);
                    var8.set(null);
                }

                public void onFailure(Throwable par0) {
                    var8.setException(par0);
                }
            }, MoreExecutors.directExecutor());
            return this.downloadingPacks;
        } finally {
            this.lock.unlock();
        }
    }

    private void deleteOldServerResourcesPacks() {
        ArrayList var1 = Lists.newArrayList(
            FileUtils.listFiles(this.dirServerResourcepacks, TrueFileFilter.TRUE, (IOFileFilter)null)
        );
        Collections.sort(var1, LastModifiedFileComparator.LASTMODIFIED_REVERSE);
        int var2 = 0;

        for (File var4 : var1) {
            if (var2++ >= 10) {
                logger.info("Deleting old server resource pack " + var4.getName());
                FileUtils.deleteQuietly(var4);
            }
        }
    }

    public ListenableFuture<Object> setResourcePackInstance(File par0) {
        this.resourcePackInstance = new FileResourcePack(par0);
        return Minecraft.getMinecraft().scheduleResourcesRefresh();
    }

    public IResourcePack getResourcePackInstance() {
        return this.resourcePackInstance;
    }

    public void clearResourcePack() {
        this.lock.lock();

        try {
            if (this.downloadingPacks != null) {
                this.downloadingPacks.cancel(true);
            }

            this.downloadingPacks = null;
            if (this.resourcePackInstance != null) {
                this.resourcePackInstance = null;
                Minecraft.getMinecraft().scheduleResourcesRefresh();
            }
        } finally {
            this.lock.unlock();
        }
    }

    public class Entry {
        private final File resourcePackFile;
        private IResourcePack reResourcePack;
        private PackMetadataSection rePackMetadataSection;
        private BufferedImage texturePackIcon;
        private ResourceLocation locationTexturePackIcon;

        private Entry(File par1) {
            this.resourcePackFile = par1;
        }

        public void updateResourcePack() throws IOException {
            this.reResourcePack = this.resourcePackFile.isDirectory()
                ? new FolderResourcePack(this.resourcePackFile)
                : new FileResourcePack(this.resourcePackFile);
            this.rePackMetadataSection = this.reResourcePack
                .getPackMetadata(ResourcePackRepository.this.rprMetadataSerializer, "pack");

            try {
                this.texturePackIcon = this.reResourcePack.getPackImage();
            } catch (IOException var2) {
            }

            if (this.texturePackIcon == null) {
                this.texturePackIcon = ResourcePackRepository.this.rprDefaultResourcePack.getPackImage();
            }

            this.closeResourcePack();
        }

        public void bindTexturePackIcon(TextureManager par0) {
            if (this.locationTexturePackIcon == null) {
                this.locationTexturePackIcon = par0.getDynamicTextureLocation(
                    "texturepackicon", new DynamicTexture(this.texturePackIcon)
                );
            }

            par0.bindTexture(this.locationTexturePackIcon);
        }

        public void closeResourcePack() {
            if (this.reResourcePack instanceof Closeable) {
                IOUtils.closeQuietly((Closeable)this.reResourcePack);
            }
        }

        public IResourcePack getResourcePack() {
            return this.reResourcePack;
        }

        public String getResourcePackName() {
            return this.reResourcePack.getPackName();
        }

        public String getTexturePackDescription() {
            return this.rePackMetadataSection == null
                ? EnumChatFormatting.RED + "Invalid pack.mcmeta (or missing 'pack' section)"
                : this.rePackMetadataSection.getPackDescription().getFormattedText();
        }

        public int func_183027_f() {
            return this.rePackMetadataSection.getPackFormat();
        }

        @Override
        public boolean equals(Object par0) {
            return this == par0
                ? true
                : (par0 instanceof ResourcePackRepository.Entry ? this.toString().equals(par0.toString()) : false);
        }

        @Override
        public int hashCode() {
            return this.toString().hashCode();
        }

        @Override
        public String toString() {
            return String.format(
                "%s:%s:%d",
                this.resourcePackFile.getName(),
                this.resourcePackFile.isDirectory() ? "folder" : "zip",
                this.resourcePackFile.lastModified()
            );
        }
    }
}
