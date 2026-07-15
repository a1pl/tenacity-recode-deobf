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

   public SoundManager(SoundHandler var1, GameSettings var2) {
      this.sndHandler = var1;
      this.options = var2;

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
            new Thread(new Runnable() {
               @Override
               public void run() {
                  SoundSystemConfig.setLogger(new SoundSystemLogger() {
                     public void message(String var1, int var2x) {
                        if (!var1.isEmpty()) {
                           SoundManager.logger.info(var1);
                        }
                     }

                     public void importantMessage(String var1, int var2x) {
                        if (!var1.isEmpty()) {
                           SoundManager.logger.warn(var1);
                        }
                     }

                     public void errorMessage(String var1, String var2x, int var3) {
                        if (!var2x.isEmpty()) {
                           SoundManager.logger.error("Error in class '" + var1 + "'");
                           SoundManager.logger.error(var2x);
                        }
                     }
                  });
                  SoundManager.this.sndSystem = SoundManager.this.new SoundSystemStarterThread();
                  SoundManager.this.loaded = true;
                  SoundManager.this.sndSystem.setMasterVolume(SoundManager.this.options.getSoundLevel(SoundCategory.MASTER));
                  SoundManager.logger.info(SoundManager.LOG_MARKER, "Sound engine started");
               }
            }, "Sound Library Loader").start();
         } catch (RuntimeException var2) {
            logger.error(LOG_MARKER, "Error starting SoundSystem. Turning off sounds & music", var2);
            this.options.setSoundLevel(SoundCategory.MASTER, 0.0F);
            this.options.saveOptions();
         }
      }
   }

   private float getSoundCategoryVolume(SoundCategory var1) {
      return var1 != null && var1 != SoundCategory.MASTER ? this.options.getSoundLevel(var1) : 1.0F;
   }

   public void setSoundCategoryVolume(SoundCategory var1, float var2) {
      if (this.loaded) {
         if (var1 == SoundCategory.MASTER) {
            this.sndSystem.setMasterVolume(var2);
         } else {
            for (String var4 : this.categorySounds.get(var1)) {
               ISound var5 = this.playingSounds.get(var4);
               float var6 = this.getNormalizedVolume(var5, this.playingSoundPoolEntries.get(var5), var1);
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
                  this.getNormalizedVolume(var2, this.playingSoundPoolEntries.get(var2), this.sndHandler.getSound(var2.getSoundLocation()).getSoundCategory())
               );
            this.sndSystem.setPitch(var3, this.getNormalizedPitch(var2, this.playingSoundPoolEntries.get(var2)));
            this.sndSystem.setPosition(var3, var2.getXPosF(), var2.getYPosF(), var2.getZPosF());
         }
      }

      Iterator var8 = this.playingSounds.entrySet().iterator();

      while (var8.hasNext()) {
         Entry var9 = (Entry)var8.next();
         String var11 = (String)var9.getKey();
         ISound var4 = (ISound)var9.getValue();
         if (!this.sndSystem.playing(var11)) {
            int var5 = this.playingSoundsStopTime.get(var11);
            if (var5 <= this.playTime) {
               int var6 = var4.getRepeatDelay();
               if (var4.canRepeat() && var6 > 0) {
                  this.delayedSounds.put(var4, this.playTime + var6);
               }

               var8.remove();
               logger.debug(LOG_MARKER, "Removed channel {} because it's not playing anymore", new Object[]{var11});
               this.sndSystem.removeSource(var11);
               this.playingSoundsStopTime.remove(var11);
               this.playingSoundPoolEntries.remove(var4);

               try {
                  this.categorySounds.remove(this.sndHandler.getSound(var4.getSoundLocation()).getSoundCategory(), var11);
               } catch (RuntimeException var7) {
               }

               if (var4 instanceof ITickableSound) {
                  this.tickableSounds.remove(var4);
               }
            }
         }
      }

      Iterator var10 = this.delayedSounds.entrySet().iterator();

      while (var10.hasNext()) {
         Entry var12 = (Entry)var10.next();
         if (this.playTime >= (Integer)var12.getValue()) {
            ISound var13 = (ISound)var12.getKey();
            if (var13 instanceof ITickableSound) {
               ((ITickableSound)var13).update();
            }

            this.playSound(var13);
            var10.remove();
         }
      }
   }

   public boolean isSoundPlaying(ISound var1) {
      if (!this.loaded) {
         return false;
      } else {
         String var2 = this.invPlayingSounds.get(var1);
         return var2 == null
            ? false
            : this.sndSystem.playing(var2) || this.playingSoundsStopTime.containsKey(var2) && this.playingSoundsStopTime.get(var2) <= this.playTime;
      }
   }

   public void stopSound(ISound var1) {
      if (this.loaded) {
         String var2 = this.invPlayingSounds.get(var1);
         if (var2 != null) {
            this.sndSystem.stop(var2);
         }
      }
   }

   public void playSound(ISound var1) {
      if (this.loaded) {
         if (this.sndSystem.getMasterVolume() <= 0.0F) {
            logger.debug(LOG_MARKER, "Skipped playing soundEvent: {}, master volume was zero", new Object[]{var1.getSoundLocation()});
         } else {
            SoundEventAccessorComposite var2 = this.sndHandler.getSound(var1.getSoundLocation());
            if (var2 == null) {
               logger.warn(LOG_MARKER, "Unable to play unknown soundEvent: {}", new Object[]{var1.getSoundLocation()});
            } else {
               SoundPoolEntry var3 = var2.cloneEntry();
               if (var3 == SoundHandler.missing_sound) {
                  logger.warn(LOG_MARKER, "Unable to play empty soundEvent: {}", new Object[]{var2.getSoundEventLocation()});
               } else {
                  float var4 = var1.getVolume();
                  float var5 = 16.0F;
                  if (var4 > 1.0F) {
                     var5 = 16.0F * var4;
                  }

                  SoundCategory var6 = var2.getSoundCategory();
                  float var7 = this.getNormalizedVolume(var1, var3, var6);
                  double var8 = this.getNormalizedPitch(var1, var3);
                  ResourceLocation var10 = var3.getSoundPoolEntryLocation();
                  if (var7 == 0.0F) {
                     logger.debug(LOG_MARKER, "Skipped playing sound {}, volume was zero.", new Object[]{var10});
                  } else {
                     boolean var11 = var1.canRepeat() && var1.getRepeatDelay() == 0;
                     String var12 = MathHelper.getRandomUuid(ThreadLocalRandom.current()).toString();
                     if (var3.isStreamingSound()) {
                        this.sndSystem
                           .newStreamingSource(
                              false,
                              var12,
                              getURLForSoundResource(var10),
                              var10.toString(),
                              var11,
                              var1.getXPosF(),
                              var1.getYPosF(),
                              var1.getZPosF(),
                              var1.getAttenuationType().getTypeInt(),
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
                              var1.getXPosF(),
                              var1.getYPosF(),
                              var1.getZPosF(),
                              var1.getAttenuationType().getTypeInt(),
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
                     this.playingSounds.put(var12, var1);
                     this.playingSoundPoolEntries.put(var1, var3);
                     if (var6 != SoundCategory.MASTER) {
                        this.categorySounds.put(var6, var12);
                     }

                     if (var1 instanceof ITickableSound) {
                        this.tickableSounds.add((ITickableSound)var1);
                     }
                  }
               }
            }
         }
      }
   }

   private float getNormalizedPitch(ISound var1, SoundPoolEntry var2) {
      return (float)MathHelper.clamp_double(var1.getPitch() * var2.getPitch(), 0.5, 2.0);
   }

   private float getNormalizedVolume(ISound var1, SoundPoolEntry var2, SoundCategory var3) {
      return (float)MathHelper.clamp_double(var1.getVolume() * var2.getVolume(), 0.0, 1.0) * this.getSoundCategoryVolume(var3);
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

   public void playDelayedSound(ISound var1, int var2) {
      this.delayedSounds.put(var1, this.playTime + var2);
   }

   private static URL getURLForSoundResource(final ResourceLocation var0) {
      String var1 = String.format("%s:%s:%s", "mcsounddomain", var0.getResourceDomain(), var0.getResourcePath());
      URLStreamHandler var2 = new URLStreamHandler() {
         @Override
         protected URLConnection openConnection(URL var1) {
            return new URLConnection(var1) {
               @Override
               public void connect() throws IOException {
               }

               @Override
               public InputStream getInputStream() throws IOException {
                  return Minecraft.getMinecraft().getResourceManager().getResource(var0).getInputStream();
               }
            };
         }
      };

      try {
         return new URL((URL)null, var1, var2);
      } catch (MalformedURLException var3) {
         throw new Error("TODO: Sanely handle url exception! :D");
      }
   }

   public void setListener(EntityPlayer var1, float var2) {
      if (this.loaded && var1 != null) {
         float var3 = var1.prevRotationPitch + (var1.rotationPitch - var1.prevRotationPitch) * var2;
         float var4 = var1.prevRotationYaw + (var1.rotationYaw - var1.prevRotationYaw) * var2;
         double var5 = var1.prevPosX + (var1.posX - var1.prevPosX) * var2;
         double var7 = var1.prevPosY + (var1.posY - var1.prevPosY) * var2 + var1.getEyeHeight();
         double var9 = var1.prevPosZ + (var1.posZ - var1.prevPosZ) * var2;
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

      // CFNOTE: Handled exception range with multiple entry points by splitting it
      // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
      // CFNOTE: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
      // CFNOTE: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public boolean playing(String var1) {
         Object var2 = SoundSystemConfig.THREAD_SYNC;
         synchronized (SoundSystemConfig.THREAD_SYNC) {
            if (this.soundLibrary == null) {
               return false;
            }
         }

         boolean var11 = false /* VF: Semaphore variable */;

         boolean var10000;
         label93: {
            label92: {
               label91: {
                  try {
                     var11 = true;
                     Source var3 = (Source)this.soundLibrary.getSources().get(var1);
                     if (var3 == null) {
                        var11 = false;
                        break label92;
                     }

                     if (var3.playing()) {
                        var11 = false;
                        break label91;
                     }

                     if (var3.paused()) {
                        var11 = false;
                        break label91;
                     }

                     if (var3.preLoad) {
                        var11 = false;
                        break label91;
                     }

                     var11 = false;
                  } finally {
                     if (var11) {
                        // Corpseflower: monitorexit
                     }
                  }

                  var10000 = false;
                  break label93;
               }

               var10000 = true;
               break label93;
            }

            var10000 = false;
         }

         try {
            // Corpseflower: monitorexit
            return var10000;
         } finally {
            // Corpseflower: monitorexit
         }
      }
   }
}
