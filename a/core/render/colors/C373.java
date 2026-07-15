package a.core.render.colors;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.Gui;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityWaterMob;
import net.minecraft.entity.player.EntityPlayer;

public class C373 extends C72 {
   public final C60 size = new C60("Size", 90.0, 125.0, 75.0, 1.0);
   private final C96 f2269 = new C96("Player Color", Color.RED);
   private final C96 f2270 = new C96("Mob Color", Color.ORANGE);
   private final C96 f2271 = new C96("Animal Color", Color.BLUE);
   private final C96 f2272 = new C96("Item Color", Color.YELLOW);
   public final C214 targets = new C214("Entities", new C295("Players", true), new C295("Mobs", true), new C295("Animals", true), new C295("Items", true));
   public final C336 drag = C359.INSTANCE.createDrag(this, "radar", 5.0F, 40.0F);
   private final List<Entity> f2273 = new ArrayList<>();
   private final C411 f2274 = new C411();

   public C373() {
      super("Radar", C16.RENDER, "Shows entites on a gui");
      this.f2269.addParent(this.targets, var0 -> var0.getSetting("Players").isEnabled());
      this.f2270.addParent(this.targets, var0 -> var0.getSetting("Mobs").isEnabled());
      this.f2271.addParent(this.targets, var0 -> var0.getSetting("Animals").isEnabled());
      this.f2272.addParent(this.targets, var0 -> var0.getSetting("Items").isEnabled());
      this.addSettings(
         this.targets, this.f2274.createModeSetting("Color Mode"), this.f2274.getColorSetting(), this.size, this.f2269, this.f2270, this.f2271, this.f2272
      );
   }

   @Override
   public void onShaderEvent(C212 var1) {
      float var2 = this.drag.getX();
      float var3 = this.drag.getY();
      float var4 = this.size.getValue().floatValue();
      float var10000 = var2 + var4 / 2.0F;
      var10000 = var3 + var4 / 2.0F;
      if (var1.getBloomOptions().getSetting("Radar").isEnabled()) {
         C438.drawGradientRound(var2, var3, var4, var4, 6.0F, this.f2274.getColor1(), this.f2274.getColor4(), this.f2274.getColor2(), this.f2274.getColor3());
      } else {
         C438.drawRound(var2, var3, var4, var4, 6.0F, Color.BLACK);
      }
   }

   @Override
   public void onRender2DEvent(C435 var1) {
      this.getEntities();
      float var2 = this.drag.getX();
      float var3 = this.drag.getY();
      float var4 = this.size.getValue().floatValue();
      float var5 = var2 + var4 / 2.0F;
      float var6 = var3 + var4 / 2.0F;
      this.drag.setWidth(var4);
      this.drag.setHeight(var4);
      Color var7 = new Color(255, 255, 255, 180);
      this.f2274.setColors();
      C438.drawGradientRound(
         var2,
         var3,
         var4,
         var4,
         6.0F,
         C132.applyOpacity(this.f2274.getColor1(), 0.85F),
         C132.applyOpacity(this.f2274.getColor4(), 0.85F),
         C132.applyOpacity(this.f2274.getColor2(), 0.85F),
         C132.applyOpacity(this.f2274.getColor3(), 0.85F)
      );
      Gui.drawRect2(var2 - 1.0F, var3 + (var4 / 2.0F - 0.5), var4 + 2.0F, 1.0, var7.getRGB());
      Gui.drawRect2(var2 + (var4 / 2.0F - 0.5), var3 - 1.0F, 1.0, var4 + 2.0F, var7.getRGB());
      C414.initStencilToWrite();
      C333.renderRoundedRect(var2, var3, var4, var4, 6.0F, -1);
      C414.readStencilBuffer(1);
      C258.startRotate(var5, var6, mc.thePlayer.rotationYaw);

      for (Entity var10 : this.f2273) {
         double var11 = C42.interpolate(var10.prevPosX, var10.posX, mc.timer.renderPartialTicks)
            - C42.interpolate(mc.thePlayer.prevPosX, mc.thePlayer.posX, mc.timer.renderPartialTicks);
         double var13 = C42.interpolate(var10.prevPosZ, var10.posZ, mc.timer.renderPartialTicks)
            - C42.interpolate(mc.thePlayer.prevPosZ, mc.thePlayer.posZ, mc.timer.renderPartialTicks);
         if (var11 + var13 < var4 / 2.0F) {
            float var15 = (float)(var5 - var11);
            float var16 = (float)(var6 - var13);
            C438.drawRound(var15, var16, 3.0F, 3.0F, 1.0F, this.getColor(var10));
         }
      }

      C258.endRotate();
      C414.uninitStencilBuffer();
   }

   public Color getColor(Entity var1) {
      Color var2 = Color.WHITE;
      if (var1 instanceof EntityPlayer) {
         var2 = this.f2269.getColor();
      }

      if (var1 instanceof EntityMob || var1 instanceof EntityWaterMob) {
         var2 = this.f2270.getColor();
      }

      if (var1 instanceof EntityAnimal) {
         var2 = this.f2271.getColor();
      }

      if (var1 instanceof EntityItem) {
         var2 = this.f2272.getColor();
      }

      return var2;
   }

   public void getEntities() {
      this.f2273.clear();

      for (Entity var2 : mc.theWorld.loadedEntityList) {
         if (var2 instanceof EntityPlayer && this.targets.getSetting("Players").isEnabled() && var2 != mc.thePlayer && !var2.isInvisible()) {
            this.f2273.add(var2);
         }

         if ((var2 instanceof EntityMob || var2 instanceof EntityWaterMob) && this.targets.getSetting("Mobs").isEnabled()) {
            this.f2273.add(var2);
         }

         if (var2 instanceof EntityAnimal && this.targets.getSetting("Animals").isEnabled()) {
            this.f2273.add(var2);
         }

         if (var2 instanceof EntityItem && this.targets.getSetting("Items").isEnabled()) {
            this.f2273.add(var2);
         }
      }
   }
}
