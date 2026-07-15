package net.minecraft.client.audio;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.util.ResourceLocation;

public class SoundEventAccessorComposite implements ISoundEventAccessor<SoundPoolEntry> {
   private final List<ISoundEventAccessor<SoundPoolEntry>> soundPool = Lists.newArrayList();
   private final Random rnd = new Random();
   private final ResourceLocation soundLocation;
   private final SoundCategory category;
   private double eventPitch;
   private double eventVolume;

   public SoundEventAccessorComposite(ResourceLocation var1, double var2, double var4, SoundCategory var6) {
      this.soundLocation = var1;
      this.eventVolume = var4;
      this.eventPitch = var2;
      this.category = var6;
   }

   @Override
   public int getWeight() {
      int var1 = 0;

      for (ISoundEventAccessor var3 : this.soundPool) {
         var1 += var3.getWeight();
      }

      return var1;
   }

   public SoundPoolEntry cloneEntry() {
      int var1 = this.getWeight();
      if (!this.soundPool.isEmpty() && var1 != 0) {
         int var2 = this.rnd.nextInt(var1);

         for (ISoundEventAccessor var4 : this.soundPool) {
            var2 -= var4.getWeight();
            if (var2 < 0) {
               SoundPoolEntry var5 = (SoundPoolEntry)var4.cloneEntry();
               var5.setPitch(var5.getPitch() * this.eventPitch);
               var5.setVolume(var5.getVolume() * this.eventVolume);
               return var5;
            }
         }

         return SoundHandler.missing_sound;
      } else {
         return SoundHandler.missing_sound;
      }
   }

   public void addSoundToEventPool(ISoundEventAccessor<SoundPoolEntry> var1) {
      this.soundPool.add(var1);
   }

   public ResourceLocation getSoundEventLocation() {
      return this.soundLocation;
   }

   public SoundCategory getSoundCategory() {
      return this.category;
   }
}
