package a.core.util;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.StringUtils;

public class C79 extends C72 {
   public static final C52 killEffect = new C52("Kill Effect", "Blood Explosion", "Blood Explosion", "Lightning Bolt");
   private final Map<String, C79.Location> f3061 = new ConcurrentHashMap<>();
   private final C196 f3062 = new C196();

   public C79() {
      super("KillEffects", C16.RENDER, "Plays animation on killing another player");
      this.addSettings(killEffect);
   }

   @Override
   public void onLivingDeathEvent(C38 var1) {
      if (var1.getSource().getEntity() != null && var1.getSource().getEntity().equals(mc.thePlayer) && var1.getEntity() != mc.thePlayer) {
         String var2 = var1.getEntity().getName();
         C79.Location var3 = this.f3061.remove(var2);
         if (var3 != null) {
            this.f3062.playKillEffect(var3);
         } else {
            EntityLivingBase var4 = var1.getEntity();
            this.f3062.playKillEffect(new C79.Location(var4.posX, var4.posY, var4.posZ, var4.getEyeHeight()));
         }
      }
   }

   @Override
   public void onChatReceivedEvent(C236 var1) {
      String var2 = StringUtils.stripControlCodes(var1.message.getUnformattedText());
      if (mc.thePlayer != null && !var2.contains(":") && var2.contains("by " + mc.thePlayer.getName())) {
         String var3 = var2.trim().split(" ")[0];
         C79.Location var4 = this.f3061.remove(var3);
         if (var4 != null) {
            this.f3062.playKillEffect(var4);
         }
      }
   }

   @Override
   public void onRendererLivingEntityEvent(C374 var1) {
      if (var1.isPost() && var1.getEntity() instanceof EntityPlayer && var1.getEntity() != mc.thePlayer) {
         EntityLivingBase var2 = var1.getEntity();
         this.f3061.put(var2.getName(), new C79.Location(var2.posX, var2.posY, var2.posZ, var2.getEyeHeight()));
      }
   }

   @Override
   public void onWorldEvent(C102 var1) {
      this.f3061.clear();
   }

   public static class Location {
      public double x;
      public double y;
      public double z;
      public double eyeHeight;

      public Location(double var1, double var3, double var5, double var7) {
         this.x = var1;
         this.y = var3;
         this.z = var5;
         this.eyeHeight = var7;
      }
   }
}
