package net.minecraft.client.audio;

import com.google.common.collect.Lists;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ITickable;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SoundHandler implements IResourceManagerReloadListener, ITickable {
    private static final Logger logger = LogManager.getLogger();
    private static final Gson GSON = new GsonBuilder()
        .registerTypeAdapter(SoundList.class, new SoundListSerializer())
        .create();
    private static final ParameterizedType TYPE = new ParameterizedType() {
        @Override
        public Type[] getActualTypeArguments() {
            return new Type[]{String.class, SoundList.class};
        }

        @Override
        public Type getRawType() {
            return Map.class;
        }

        @Override
        public Type getOwnerType() {
            return null;
        }
    };
    public static final SoundPoolEntry missing_sound = new SoundPoolEntry(
        new ResourceLocation("meta:missing_sound"), 0.0, 0.0, false
    );
    private final SoundRegistry sndRegistry = new SoundRegistry();
    private final SoundManager sndManager;
    private final IResourceManager mcResourceManager;

    public SoundHandler(IResourceManager par0, GameSettings par1) {
        this.mcResourceManager = par0;
        this.sndManager = new SoundManager(this, par1);
    }

    @Override
    public void onResourceManagerReload(IResourceManager par0) {
        this.sndManager.reloadSoundSystem();
        this.sndRegistry.clearMap();

        for (String var3 : par0.getResourceDomains()) {
            try {
                for (IResource var5 : par0.getAllResources(new ResourceLocation(var3, "sounds.json"))) {
                    try {
                        Map var6 = this.getSoundMap(var5.getInputStream());

                        for (Entry var8 : var6.entrySet()) {
                            this.loadSoundResource(
                                new ResourceLocation(var3, (String)var8.getKey()), (SoundList)var8.getValue()
                            );
                        }
                    } catch (RuntimeException var9) {
                        logger.warn("Invalid sounds.json", var9);
                    }
                }
            } catch (IOException var10) {
            }
        }
    }

    protected Map<String, SoundList> getSoundMap(InputStream par0) {
        Map var2;
        try {
            var2 = (Map)GSON.fromJson(new InputStreamReader(par0), TYPE);
        } finally {
            IOUtils.closeQuietly(par0);
        }

        return var2;
    }

    private void loadSoundResource(ResourceLocation par0, SoundList par1) {
        boolean var3 = !this.sndRegistry.containsKey(par0);
        SoundEventAccessorComposite var4;
        if (!var3 && !par1.canReplaceExisting()) {
            var4 = this.sndRegistry.getObject(par0);
        } else {
            if (!var3) {
                logger.debug("Replaced sound event location {}", new Object[]{par0});
            }

            var4 = new SoundEventAccessorComposite(par0, 1.0, 1.0, par1.getSoundCategory());
            this.sndRegistry.registerSound(var4);
        }

        for (final SoundList.SoundEntry var6 : par1.getSoundList()) {
            String var7 = var6.getSoundEntryName();
            ResourceLocation var8 = new ResourceLocation(var7);
            final String var9 = var7.contains(":") ? var8.getResourceDomain() : par0.getResourceDomain();
            ISoundEventAccessor var10;
            switch (var6.getSoundEntryType()) {
                case FILE:
                    ResourceLocation var11 = new ResourceLocation(var9, "sounds/" + var8.getResourcePath() + ".ogg");
                    InputStream var12 = null;

                    try {
                        var12 = this.mcResourceManager.getResource(var11).getInputStream();
                    } catch (FileNotFoundException var18) {
                        logger.warn("File {} does not exist, cannot add it to event {}", new Object[]{var11, par0});
                        continue;
                    } catch (IOException var19) {
                        logger.warn("Could not load sound file " + var11 + ", cannot add it to event " + par0, var19);
                        continue;
                    } finally {
                        IOUtils.closeQuietly(var12);
                    }

                    var10 = new SoundEventAccessor(
                        new SoundPoolEntry(
                            var11, var6.getSoundEntryPitch(), var6.getSoundEntryVolume(), var6.isStreaming()
                        ),
                        var6.getSoundEntryWeight()
                    );
                    break;
                case SOUND_EVENT:
                    var10 = new ISoundEventAccessor<SoundPoolEntry>() {
                        final ResourceLocation field_148726_a = new ResourceLocation(var9, var6.getSoundEntryName());

                        @Override
                        public int getWeight() {
                            SoundEventAccessorComposite var1 = SoundHandler.this.sndRegistry
                                .getObject(this.field_148726_a);
                            return var1 == null ? 0 : var1.getWeight();
                        }

                        public SoundPoolEntry cloneEntry() {
                            SoundEventAccessorComposite var1 = SoundHandler.this.sndRegistry
                                .getObject(this.field_148726_a);
                            return var1 == null ? SoundHandler.missing_sound : var1.cloneEntry();
                        }
                    };
                    break;
                default:
                    throw new IllegalStateException("IN YOU FACE");
            }

            var4.addSoundToEventPool(var10);
        }
    }

    public SoundEventAccessorComposite getSound(ResourceLocation par0) {
        return this.sndRegistry.getObject(par0);
    }

    public void playSound(ISound par0) {
        this.sndManager.playSound(par0);
    }

    public void playDelayedSound(ISound par0, int par1) {
        this.sndManager.playDelayedSound(par0, par1);
    }

    public void setListener(EntityPlayer par0, float par1) {
        this.sndManager.setListener(par0, par1);
    }

    public void pauseSounds() {
        this.sndManager.pauseAllSounds();
    }

    public void stopSounds() {
        this.sndManager.stopAllSounds();
    }

    public void unloadSounds() {
        this.sndManager.unloadSoundSystem();
    }

    @Override
    public void update() {
        this.sndManager.updateAllSounds();
    }

    public void resumeSounds() {
        this.sndManager.resumeAllSounds();
    }

    public void setSoundLevel(SoundCategory par0, float par1) {
        if (par0 == SoundCategory.MASTER && par1 <= 0.0F) {
            this.stopSounds();
        }

        this.sndManager.setSoundCategoryVolume(par0, par1);
    }

    public void stopSound(ISound par0) {
        this.sndManager.stopSound(par0);
    }

    public SoundEventAccessorComposite getRandomSoundFromCategories(SoundCategory... par0) {
        ArrayList var2 = Lists.newArrayList();

        for (ResourceLocation var4 : this.sndRegistry.getKeys()) {
            SoundEventAccessorComposite var5 = this.sndRegistry.getObject(var4);
            if (ArrayUtils.contains(par0, var5.getSoundCategory())) {
                var2.add(var5);
            }
        }

        return var2.isEmpty() ? null : (SoundEventAccessorComposite)var2.get(new Random().nextInt(var2.size()));
    }

    public boolean isSoundPlaying(ISound par0) {
        return this.sndManager.isSoundPlaying(par0);
    }
}
