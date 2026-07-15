package a.core.render.colors;

import java.awt.Color;

public class C462 extends C72 {
   private final C60 f2983 = new C60("Scale", 1.0, 1.25, 0.75, 0.25);
   private final C96 f2984 = new C96("Color", Color.WHITE);
   private final C17 f2985 = new C17();

   public C462() {
      super("DragonWings", C16.RENDER, "gives you dragon wings");
      this.addSettings(this.f2983, this.f2984);
   }

   @Override
   public void onRendererLivingEntityEvent(C374 var1) {
      if (var1.isPost() && var1.getEntity() == mc.thePlayer && !mc.thePlayer.isInvisible()) {
         this.f2985.renderWings(mc.thePlayer, var1.getPartialTicks(), this.f2983.getValue(), this.f2984.getColor());
      }
   }
}
