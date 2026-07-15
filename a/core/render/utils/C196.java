package a.core.render.utils;

import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.util.BlockPos;

public class C196 implements C387 {
   public void playKillEffect(C79.Location var1) {
      String var2 = C79.killEffect.getMode();
      switch (var2) {
         case "Blood Explosion":
            this.m952(var1.x, var1.y, var1.z, var1.eyeHeight, 152);
            break;
         case "Lightning Bolt":
            mc.theWorld.addWeatherEffect(new EntityLightningBolt(mc.theWorld, var1.x, var1.y, var1.z));
            mc.theWorld.playSoundAtPos(new BlockPos(var1.x, var1.y, var1.z), "ambient.weather.thunder", 5.0F, 1.0F, false);
      }
   }

   private void m952(double var1, double var3, double var5, double var7, int var9) {
      mc.renderGlobal.playAuxSFX(mc.thePlayer, 2001, new BlockPos(var1, var3 + var7, var5), var9);
   }
}
