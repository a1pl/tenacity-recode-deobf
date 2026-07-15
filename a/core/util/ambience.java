package a.core.util;

import java.util.Random;
import net.minecraft.network.play.server.S03PacketTimeUpdate;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.WorldInfo;

public class C216 extends C72 {
   private final C60 f1230 = new C60("Time", 12000.0, 24000.0, 0.0, 1000.0);
   private final C52 f1231 = new C52("Weather", "Clear", "Rain", "Thunder", "Clear", "Snow", "Don't Change");
   public static boolean overrideSnow = false;
   private final int f1232 = (300 + new Random().nextInt(600)) * 20;
   String mode = "";

   public C216() {
      super("Ambience", C16.RENDER, "world time");
      this.addSettings(this.f1230, this.f1231);
   }

   @Override
   public void onTickEvent(C320 var1) {
      if (mc.theWorld != null) {
         WorldInfo var2 = mc.theWorld.getWorldInfo();
         if (mc.isSingleplayer()) {
            WorldServer var3 = MinecraftServer.getServer().worldServers[0];
            var2 = var3.getWorldInfo();
         }

         mc.theWorld.setWorldTime(this.f1230.getValue().longValue());
         String var5 = this.f1231.getMode();
         switch (var5) {
            case "Clear":
               var2.setCleanWeatherTime(this.f1232);
               var2.setRainTime(0);
               var2.setThunderTime(0);
               var2.setRaining(false);
               var2.setThundering(false);
               break;
            case "Rain":
               var2.setRainTime(Integer.MAX_VALUE);
               var2.setThunderTime(Integer.MAX_VALUE);
               var2.setRaining(true);
               var2.setThundering(false);
               break;
            case "Thunder":
               var2.setCleanWeatherTime(0);
               var2.setRainTime(Integer.MAX_VALUE);
               var2.setThunderTime(Integer.MAX_VALUE);
               var2.setRaining(true);
               var2.setThundering(true);
               break;
            case "Don't Change":
               this.mode = "Don't Change";
               break;
            case "Snow":
               var2.setCleanWeatherTime(0);
               var2.setRainTime(Integer.MAX_VALUE);
               var2.setThunderTime(Integer.MAX_VALUE);
               var2.setRaining(true);
               var2.setThundering(false);
         }

         overrideSnow = this.f1231.is("Snow");
      }
   }

   @Override
   public void onPacketReceiveEvent(C39 var1) {
      if (var1.getPacket() instanceof S03PacketTimeUpdate) {
         var1.cancel();
      }
   }

   @Override
   public void onDisable() {
      overrideSnow = false;
      super.onDisable();
   }
}
