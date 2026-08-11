package net.minecraft.client.audio;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import io.netty.util.internal.ThreadLocalRandom;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;
import paulscode.sound.SoundSystem;
import paulscode.sound.SoundSystemConfig;
import paulscode.sound.SoundSystemException;
import paulscode.sound.SoundSystemLogger;
import paulscode.sound.Source;
import paulscode.sound.codecs.CodecJOrbis;
import paulscode.sound.libraries.LibraryLWJGLOpenAL;

public class SoundManager {
    private static final Marker LOG_MARKER = MarkerManager.getMarker("SOUNDS");
    private static final Logger logger = LogManager.getLogger();
    private final SoundHandler sndHandler;
    private final GameSettings options;
    private SoundManager.SoundSystemStarterThread sndSystem;
    private boolean loaded;
    private int playTime = 0;
    private final Map<String, ISound> playingSounds = HashBiMap.create();
    private final Map<ISound, String> invPlayingSounds = ((BiMap)this.playingSounds).inverse();
    private Map<ISound, SoundPoolEntry> playingSoundPoolEntries = Maps.newHashMap();
    private final Multimap<SoundCategory, String> categorySounds = HashMultimap.create();
    private final List<ITickableSound> tickableSounds = Lists.newArrayList();
    private final Map<ISound, Integer> delayedSounds = Maps.newHashMap();
    private final Map<String, Integer> playingSoundsStopTime = Maps.newHashMap();

    public SoundManager(SoundHandler par0, GameSettings par1) {
        this.sndHandler = par0;
        this.options = par1;

        try {
            SoundSystemConfig.addLibrary(LibraryLWJGLOpenAL.class);
            SoundSystemConfig.setCodec("ogg", CodecJOrbis.class);
        } catch (SoundSystemException var4) {
            logger.error(LOG_MARKER, "Error linking with the LibraryJavaSound plug-in", var4);
        }
    }

    public void reloadSoundSystem() {
        this.unloadSoundSystem();
        this.loadSoundSystem();
    }

    private synchronized void loadSoundSystem() {
        if (!this.loaded) {
            try {
                new Thread(
                        new Runnable() {
                            @Override
                            public void run() {
                                SoundSystemConfig.setLogger(new SoundSystemLogger() {
                                    public void message(String par0, int par1) {
                                        if (!par0.isEmpty()) {
                                            SoundManager.logger.info(par0);
                                        }
                                    }

                                    public void importantMessage(String par0, int par1) {
                                        if (!par0.isEmpty()) {
                                            SoundManager.logger.warn(par0);
                                        }
                                    }

                                    public void errorMessage(String par0, String par1, int par2) {
                                        if (!par1.isEmpty()) {
                                            SoundManager.logger.error("Error in class '" + par0 + "'");
                                            SoundManager.logger.error(par1);
                                        }
                                    }
                                });
                                SoundManager.this.sndSystem = SoundManager.this.new SoundSystemStarterThread();
                                SoundManager.this.loaded = true;
                                SoundManager.this.sndSystem
                                    .setMasterVolume(SoundManager.this.options.getSoundLevel(SoundCategory.MASTER));
                                SoundManager.logger.info(SoundManager.LOG_MARKER, "Sound engine started");
                            }
                        },
                        "Sound Library Loader"
                    )
                    .start();
            } catch (RuntimeException var2) {
                logger.error(LOG_MARKER, "Error starting SoundSystem. Turning off sounds & music", var2);
                this.options.setSoundLevel(SoundCategory.MASTER, 0.0F);
                this.options.saveOptions();
            }
        }
    }

    private float getSoundCategoryVolume(SoundCategory par0) {
        return par0 != null && par0 != SoundCategory.MASTER ? this.options.getSoundLevel(par0) : 1.0F;
    }

    public void setSoundCategoryVolume(SoundCategory par0, float par1) {
        if (this.loaded) {
            if (par0 == SoundCategory.MASTER) {
                this.sndSystem.setMasterVolume(par1);
            } else {
                for (String var4 : this.categorySounds.get(par0)) {
                    ISound var5 = this.playingSounds.get(var4);
                    float var6 = this.getNormalizedVolume(var5, this.playingSoundPoolEntries.get(var5), par0);
                    if (var6 <= 0.0F) {
                        this.stopSound(var5);
                    } else {
                        this.sndSystem.setVolume(var4, var6);
                    }
                }
            }
        }
    }

    public void unloadSoundSystem() {
        if (this.loaded) {
            this.stopAllSounds();
            this.sndSystem.cleanup();
            this.loaded = false;
        }
    }

    public void stopAllSounds() {
        if (this.loaded) {
            for (String var2 : this.playingSounds.keySet()) {
                this.sndSystem.stop(var2);
            }

            this.playingSounds.clear();
            this.delayedSounds.clear();
            this.tickableSounds.clear();
            this.categorySounds.clear();
            this.playingSoundPoolEntries.clear();
            this.playingSoundsStopTime.clear();
        }
    }

    public void updateAllSounds() {
        this.playTime++;

        for (ITickableSound var2 : this.tickableSounds) {
            var2.update();
            if (var2.isDonePlaying()) {
                this.stopSound(var2);
            } else {
                String var3 = this.invPlayingSounds.get(var2);
                this.sndSystem
                    .setVolume(
                        var3,
                        this.getNormalizedVolume(
                            var2,
                            this.playingSoundPoolEntries.get(var2),
                            this.sndHandler.getSound(var2.getSoundLocation()).getSoundCategory()
                        )
                    );
                this.sndSystem.setPitch(var3, this.getNormalizedPitch(var2, this.playingSoundPoolEntries.get(var2)));
                this.sndSystem.setPosition(var3, var2.getXPosF(), var2.getYPosF(), var2.getZPosF());
            }
        }

        Iterator var9 = this.playingSounds.entrySet().iterator();

        while (var9.hasNext()) {
            Entry var10 = (Entry)var9.next();
            String var12 = (String)var10.getKey();
            ISound var4 = (ISound)var10.getValue();
            if (!this.sndSystem.playing(var12)) {
                int var5 = this.playingSoundsStopTime.get(var12);
                if (var5 <= this.playTime) {
                    int var6 = var4.getRepeatDelay();
                    if (var4.canRepeat() && var6 > 0) {
                        this.delayedSounds.put(var4, this.playTime + var6);
                    }

                    var9.remove();
                    logger.debug(LOG_MARKER, "Removed channel {} because it's not playing anymore", new Object[]{var12});
                    this.sndSystem.removeSource(var12);
                    this.playingSoundsStopTime.remove(var12);
                    this.playingSoundPoolEntries.remove(var4);

                    try {
                        this.categorySounds
                            .remove(this.sndHandler.getSound(var4.getSoundLocation()).getSoundCategory(), var12);
                    } catch (RuntimeException var8) {
                    }

                    if (var4 instanceof ITickableSound) {
                        this.tickableSounds.remove(var4);
                    }
                }
            }
        }

        Iterator var11 = this.delayedSounds.entrySet().iterator();

        while (var11.hasNext()) {
            Entry var13 = (Entry)var11.next();
            if (this.playTime >= (Integer)var13.getValue()) {
                ISound var14 = (ISound)var13.getKey();
                if (var14 instanceof ITickableSound) {
                    ((ITickableSound)var14).update();
                }

                this.playSound(var14);
                var11.remove();
            }
        }
    }

    public boolean isSoundPlaying(ISound par0) {
        if (!this.loaded) {
            return false;
        }

        String var2 = this.invPlayingSounds.get(par0);
        return var2 == null
            ? false
            : this.sndSystem.playing(var2)
                || this.playingSoundsStopTime.containsKey(var2)
                    && this.playingSoundsStopTime.get(var2) <= this.playTime;
    }

    public void stopSound(ISound par0) {
        if (this.loaded) {
            String var2 = this.invPlayingSounds.get(par0);
            if (var2 != null) {
                this.sndSystem.stop(var2);
            }
        }
    }

    public void playSound(ISound par0) {
        if (this.loaded) {
            if (this.sndSystem.getMasterVolume() <= 0.0F) {
                logger.debug(
                    LOG_MARKER,
                    "Skipped playing soundEvent: {}, master volume was zero",
                    new Object[]{par0.getSoundLocation()}
                );
            } else {
                SoundEventAccessorComposite var2 = this.sndHandler.getSound(par0.getSoundLocation());
                if (var2 == null) {
                    logger.warn(
                        LOG_MARKER, "Unable to play unknown soundEvent: {}", new Object[]{par0.getSoundLocation()}
                    );
                } else {
                    SoundPoolEntry var3 = var2.cloneEntry();
                    if (var3 == SoundHandler.missing_sound) {
                        logger.warn(
                            LOG_MARKER,
                            "Unable to play empty soundEvent: {}",
                            new Object[]{var2.getSoundEventLocation()}
                        );
                    } else {
                        float var4 = par0.getVolume();
                        float var5 = 16.0F;
                        if (var4 > 1.0F) {
                            var5 *= var4;
                        }

                        SoundCategory var6 = var2.getSoundCategory();
                        float var7 = this.getNormalizedVolume(par0, var3, var6);
                        double var8 = this.getNormalizedPitch(par0, var3);
                        ResourceLocation var10 = var3.getSoundPoolEntryLocation();
                        if (var7 == 0.0F) {
                            logger.debug(LOG_MARKER, "Skipped playing sound {}, volume was zero.", new Object[]{var10});
                        } else {
                            boolean var11 = par0.canRepeat() && par0.getRepeatDelay() == 0;
                            String var12 = MathHelper.getRandomUuid(ThreadLocalRandom.current()).toString();
                            if (var3.isStreamingSound()) {
                                this.sndSystem
                                    .newStreamingSource(
                                        false,
                                        var12,
                                        getURLForSoundResource(var10),
                                        var10.toString(),
                                        var11,
                                        par0.getXPosF(),
                                        par0.getYPosF(),
                                        par0.getZPosF(),
                                        par0.getAttenuationType().getTypeInt(),
                                        var5
                                    );
                            } else {
                                this.sndSystem
                                    .newSource(
                                        false,
                                        var12,
                                        getURLForSoundResource(var10),
                                        var10.toString(),
                                        var11,
                                        par0.getXPosF(),
                                        par0.getYPosF(),
                                        par0.getZPosF(),
                                        par0.getAttenuationType().getTypeInt(),
                                        var5
                                    );
                            }

                            logger.debug(
                                LOG_MARKER,
                                "Playing sound {} for event {} as channel {}",
                                new Object[]{var3.getSoundPoolEntryLocation(), var2.getSoundEventLocation(), var12}
                            );
                            this.sndSystem.setPitch(var12, (float)var8);
                            this.sndSystem.setVolume(var12, var7);
                            this.sndSystem.play(var12);
                            this.playingSoundsStopTime.put(var12, this.playTime + 20);
                            this.playingSounds.put(var12, par0);
                            this.playingSoundPoolEntries.put(par0, var3);
                            if (var6 != SoundCategory.MASTER) {
                                this.categorySounds.put(var6, var12);
                            }

                            if (par0 instanceof ITickableSound) {
                                this.tickableSounds.add((ITickableSound)par0);
                            }
                        }
                    }
                }
            }
        }
    }

    private float getNormalizedPitch(ISound par0, SoundPoolEntry par1) {
        return (float)MathHelper.clamp_double(par0.getPitch() * par1.getPitch(), 0.5, 2.0);
    }

    private float getNormalizedVolume(ISound par0, SoundPoolEntry par1, SoundCategory par2) {
        return (float)MathHelper.clamp_double(par0.getVolume() * par1.getVolume(), 0.0, 1.0)
            * this.getSoundCategoryVolume(par2);
    }

    public void pauseAllSounds() {
        for (String var2 : this.playingSounds.keySet()) {
            logger.debug(LOG_MARKER, "Pausing channel {}", new Object[]{var2});
            this.sndSystem.pause(var2);
        }
    }

    public void resumeAllSounds() {
        for (String var2 : this.playingSounds.keySet()) {
            logger.debug(LOG_MARKER, "Resuming channel {}", new Object[]{var2});
            this.sndSystem.play(var2);
        }
    }

    public void playDelayedSound(ISound par0, int par1) {
        this.delayedSounds.put(par0, this.playTime + par1);
    }

    private static URL getURLForSoundResource(ResourceLocation par0) {
        String var1 = String.format("%s:%s:%s", "mcsounddomain", par0.getResourceDomain(), par0.getResourcePath());
        URLStreamHandler var2 = new URLStreamHandler() {
            @Override
            protected URLConnection openConnection(URL par0) {
                return new URLConnection(par0) {
                    @Override
                    public void connect() throws IOException {
                    }

                    @Override
                    public InputStream getInputStream() throws IOException {
                        return Minecraft.getMinecraft().getResourceManager().getResource(par0).getInputStream();
                    }
                };
            }
        };

        try {
            return new URL((URL)null, var1, var2);
        } catch (MalformedURLException var4) {
            throw new Error("TODO: Sanely handle url exception! :D");
        }
    }

    public void setListener(EntityPlayer par0, float par1) {
        if (this.loaded && par0 != null) {
            float var3 = par0.prevRotationPitch + (par0.rotationPitch - par0.prevRotationPitch) * par1;
            float var4 = par0.prevRotationYaw + (par0.rotationYaw - par0.prevRotationYaw) * par1;
            double var5 = par0.prevPosX + (par0.posX - par0.prevPosX) * par1;
            double var7 = par0.prevPosY + (par0.posY - par0.prevPosY) * par1 + par0.getEyeHeight();
            double var9 = par0.prevPosZ + (par0.posZ - par0.prevPosZ) * par1;
            float var11 = MathHelper.cos((var4 + 90.0F) * (float) (Math.PI / 180.0));
            float var12 = MathHelper.sin((var4 + 90.0F) * (float) (Math.PI / 180.0));
            float var13 = MathHelper.cos(-var3 * (float) (Math.PI / 180.0));
            float var14 = MathHelper.sin(-var3 * (float) (Math.PI / 180.0));
            float var15 = MathHelper.cos((-var3 + 90.0F) * (float) (Math.PI / 180.0));
            float var16 = MathHelper.sin((-var3 + 90.0F) * (float) (Math.PI / 180.0));
            float var17 = var11 * var13;
            float var18 = var12 * var13;
            float var19 = var11 * var15;
            float var20 = var12 * var15;
            this.sndSystem.setListenerPosition((float)var5, (float)var7, (float)var9);
            this.sndSystem.setListenerOrientation(var17, var14, var18, var19, var16, var20);
        }
    }

    class SoundSystemStarterThread extends SoundSystem {
        private SoundSystemStarterThread() {
        }

        public boolean playing(String par0) {
            synchronized (SoundSystemConfig.THREAD_SYNC) {
                if (this.soundLibrary == null) {
                    return false;
                }

                Source var3 = (Source)this.soundLibrary.getSources().get(par0);
                return var3 == null ? false : var3.playing() || var3.paused() || var3.preLoad;
            }
        }
    }
}
