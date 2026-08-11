package net.minecraft.client.resources;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.common.collect.Maps;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.InsecureTextureException;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.IImageBuffer;
import net.minecraft.client.renderer.ImageBufferDownload;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;

public class SkinManager {
    private static final ExecutorService THREAD_POOL = new ThreadPoolExecutor(
        0, 2, 1L, TimeUnit.MINUTES, new LinkedBlockingQueue<>()
    );
    private final TextureManager textureManager;
    private final File skinCacheDir;
    private final MinecraftSessionService sessionService;
    private final LoadingCache<GameProfile, Map<Type, MinecraftProfileTexture>> skinCacheLoader;

    public SkinManager(TextureManager par0, File par1, MinecraftSessionService par2) {
        this.textureManager = par0;
        this.skinCacheDir = par1;
        this.sessionService = par2;
        this.skinCacheLoader = CacheBuilder.newBuilder()
            .expireAfterAccess(15L, TimeUnit.SECONDS)
            .build(new CacheLoader<GameProfile, Map<Type, MinecraftProfileTexture>>() {
                public Map<Type, MinecraftProfileTexture> load(GameProfile par0) throws Exception {
                    return Minecraft.getMinecraft().getSessionService().getTextures(par0, false);
                }
            });
    }

    public ResourceLocation loadSkin(MinecraftProfileTexture par0, Type par1) {
        return this.loadSkin(par0, par1, (SkinManager.SkinAvailableCallback)null);
    }

    public ResourceLocation loadSkin(MinecraftProfileTexture par0, Type par1, SkinManager.SkinAvailableCallback par2) {
        final ResourceLocation var4 = new ResourceLocation("skins/" + par0.getHash());
        ITextureObject var5 = this.textureManager.getTexture(var4);
        if (var5 != null) {
            if (par2 != null) {
                par2.skinAvailable(par1, var4, par0);
            }
        } else {
            File var6 = new File(this.skinCacheDir, par0.getHash().length() > 2 ? par0.getHash().substring(0, 2) : "xx");
            File var7 = new File(var6, par0.getHash());
            final ImageBufferDownload var8 = par1 == Type.SKIN ? new ImageBufferDownload() : null;
            ThreadDownloadImageData var9 = new ThreadDownloadImageData(
                var7, par0.getUrl(), DefaultPlayerSkin.getDefaultSkinLegacy(), new IImageBuffer() {
                    @Override
                    public BufferedImage parseUserSkin(BufferedImage par0) {
                        if (var8 != null) {
                            par0 = var8.parseUserSkin(par0);
                        }

                        return par0;
                    }

                    @Override
                    public void skinAvailable() {
                        if (var8 != null) {
                            var8.skinAvailable();
                        }

                        if (par2 != null) {
                            par2.skinAvailable(par1, var4, par0);
                        }
                    }
                }
            );
            this.textureManager.loadTexture(var4, var9);
        }

        return var4;
    }

    public void loadProfileTextures(GameProfile par0, SkinManager.SkinAvailableCallback par1, boolean par2) {
        THREAD_POOL.submit(new Runnable() {
            @Override
            public void run() {
                final HashMap var1 = Maps.newHashMap();

                try {
                    var1.putAll(SkinManager.this.sessionService.getTextures(par0, par2));
                } catch (InsecureTextureException var3) {
                }

                if (var1.isEmpty() && par0.getId().equals(Minecraft.getMinecraft().getSession().getProfile().getId())) {
                    par0.getProperties().clear();
                    par0.getProperties().putAll(Minecraft.getMinecraft().getProfileProperties());
                    var1.putAll(SkinManager.this.sessionService.getTextures(par0, false));
                }

                Minecraft.getMinecraft().addScheduledTask(new Runnable() {
                    @Override
                    public void run() {
                        if (var1.containsKey(Type.SKIN)) {
                            SkinManager.this.loadSkin((MinecraftProfileTexture)var1.get(Type.SKIN), Type.SKIN, par1);
                        }

                        if (var1.containsKey(Type.CAPE)) {
                            SkinManager.this.loadSkin((MinecraftProfileTexture)var1.get(Type.CAPE), Type.CAPE, par1);
                        }
                    }
                });
            }
        });
    }

    public Map<Type, MinecraftProfileTexture> loadSkinFromCache(GameProfile par0) {
        return (Map<Type, MinecraftProfileTexture>)this.skinCacheLoader.getUnchecked(par0);
    }

    public interface SkinAvailableCallback {
        void skinAvailable(Type par0, ResourceLocation par1, MinecraftProfileTexture par2);
    }
}
