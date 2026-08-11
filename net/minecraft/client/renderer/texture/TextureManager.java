package net.minecraft.client.renderer.texture;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.src.Config;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import net.optifine.CustomGuis;
import net.optifine.EmissiveTextures;
import net.optifine.RandomEntities;
import net.optifine.shaders.ShadersTex;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TextureManager implements ITickable, IResourceManagerReloadListener {
    private static final Logger logger = LogManager.getLogger();
    private final Map<ResourceLocation, ITextureObject> mapTextureObjects = Maps.newHashMap();
    private final List<ITickable> listTickables = Lists.newArrayList();
    private final Map<String, Integer> mapTextureCounters = Maps.newHashMap();
    private final IResourceManager theResourceManager;
    private ITextureObject boundTexture;
    private ResourceLocation boundTextureLocation;

    public TextureManager(IResourceManager par0) {
        this.theResourceManager = par0;
    }

    public void bindTexture(ResourceLocation par0) {
        if (Config.isRandomEntities()) {
            par0 = RandomEntities.getTextureLocation(par0);
        }

        if (Config.isCustomGuis()) {
            par0 = CustomGuis.getTextureLocation(par0);
        }

        ITextureObject var2 = this.mapTextureObjects.get(par0);
        if (EmissiveTextures.isActive()) {
            var2 = EmissiveTextures.getEmissiveTexture(var2, this.mapTextureObjects);
        }

        if (var2 == null) {
            var2 = new SimpleTexture(par0);
            this.loadTexture(par0, var2);
        }

        if (Config.isShaders()) {
            ShadersTex.bindTexture(var2);
        } else {
            TextureUtil.bindTexture(var2.getGlTextureId());
        }

        this.boundTexture = var2;
        this.boundTextureLocation = par0;
    }

    public void loadTickableTexture(ResourceLocation par0, ITickableTextureObject par1) {
        if (this.loadTexture(par0, par1)) {
            this.listTickables.add(par1);
        }
    }

    public boolean loadTexture(ResourceLocation par0, ITextureObject par1) {
        boolean var3 = true;

        try {
            par1.loadTexture(this.theResourceManager);
        } catch (IOException var8) {
            logger.warn("Failed to load texture: " + par0, var8);
            par1 = TextureUtil.missingTexture;
            this.mapTextureObjects.put(par0, par1);
            var3 = false;
        } catch (Throwable var9) {
            ITextureObject var5 = par1;
            CrashReport var6 = CrashReport.makeCrashReport(var9, "Registering texture");
            CrashReportCategory var7 = var6.makeCategory("Resource location being registered");
            var7.addCrashSection("Resource location", par0);
            var7.addCrashSectionCallable("Texture object class", () -> var5.getClass().getName());
            throw new ReportedException(var6);
        }

        this.mapTextureObjects.put(par0, par1);
        return var3;
    }

    public ITextureObject getTexture(ResourceLocation par0) {
        return this.mapTextureObjects.get(par0);
    }

    public ResourceLocation getDynamicTextureLocation(String par0, DynamicTexture par1) {
        if (par0.equals("logo")) {
            par1 = Config.getMojangLogoTexture(par1);
        }

        Integer var3 = this.mapTextureCounters.get(par0);
        if (var3 == null) {
            var3 = 1;
        } else {
            var3 = var3 + 1;
        }

        this.mapTextureCounters.put(par0, var3);
        ResourceLocation var4 = new ResourceLocation(String.format("dynamic/%s_%d", par0, var3));
        this.loadTexture(var4, par1);
        return var4;
    }

    @Override
    public void tick() {
        for (ITickable var2 : this.listTickables) {
            var2.tick();
        }
    }

    public void deleteTexture(ResourceLocation par0) {
        ITextureObject var2 = this.getTexture(par0);
        if (var2 != null) {
            this.mapTextureObjects.remove(par0);
            TextureUtil.deleteTexture(var2.getGlTextureId());
        }
    }

    @Override
    public void onResourceManagerReload(IResourceManager par0) {
        Config.dbg("*** Reloading textures ***");
        Config.log("Resource packs: " + Config.getResourcePackNames());
        Iterator var2 = this.mapTextureObjects.keySet().iterator();

        while (var2.hasNext()) {
            ResourceLocation var3 = (ResourceLocation)var2.next();
            String var4 = var3.getResourcePath();
            if (var4.startsWith("mcpatcher/") || var4.startsWith("optifine/") || EmissiveTextures.isEmissive(var3)) {
                ITextureObject var5 = this.mapTextureObjects.get(var3);
                if (var5 instanceof AbstractTexture) {
                    AbstractTexture var6 = (AbstractTexture)var5;
                    var6.deleteGlTexture();
                }

                var2.remove();
            }
        }

        EmissiveTextures.update();

        for (Object var8 : new HashSet<>(this.mapTextureObjects.entrySet())) {
            Entry var9 = (Entry)var8;
            this.loadTexture((ResourceLocation)var9.getKey(), (ITextureObject)var9.getValue());
        }
    }

    public void reloadBannerTextures() {
        for (Object var2 : new HashSet<>(this.mapTextureObjects.entrySet())) {
            Entry var3 = (Entry)var2;
            ResourceLocation var4 = (ResourceLocation)var3.getKey();
            ITextureObject var5 = (ITextureObject)var3.getValue();
            if (var5 instanceof LayeredColorMaskTexture) {
                this.loadTexture(var4, var5);
            }
        }
    }

    public ITextureObject getBoundTexture() {
        return this.boundTexture;
    }

    public ResourceLocation getBoundTextureLocation() {
        return this.boundTextureLocation;
    }
}
