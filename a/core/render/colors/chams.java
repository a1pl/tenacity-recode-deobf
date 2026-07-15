package a.core.render.colors;

import java.awt.Color;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.opengl.GL11;

public class C276 extends C72 {
   private final C214 f1620 = new C214("Entities", "Players", "Animals", "Mobs", "Chests");
   private final C295 f1621 = new C295("Lighting", true);
   private final C295 f1622 = new C295("Only behind walls", false);
   private final C52 f1623 = new C52("Not Visible", "Sync", "Sync", "Opposite", "Red", "Custom");
   private final C96 f1624 = new C96("Not Visible Color", Color.red);
   private final C52 f1625 = new C52("Visible", "Sync", "Sync", "Custom");
   private final C96 f1626 = new C96("Visible Color", Color.BLUE);

   public C276() {
      super("Chams", C16.RENDER, "See people through walls");
      this.f1624.addParent(this.f1623, var0 -> var0.is("Custom"));
      this.f1625.addParent(this.f1622, C381.BOOLEAN_CONDITION.negate());
      this.f1626.addParent(this.f1625, var0 -> var0.is("Custom"));
      this.addSettings(this.f1620, this.f1621, this.f1622, this.f1623, this.f1624, this.f1625, this.f1626);
   }

   @Override
   public void onRenderChestEvent(C33 var1) {
      if (this.f1620.isEnabled("Chests")) {
         Color var2 = Color.WHITE;
         C179 var3 = C296.getClientColors();
         String var4 = this.f1623.getMode();
         switch (var4) {
            case "Sync":
               var2 = (Color)var3.getSecond();
               break;
            case "Opposite":
               var2 = C132.getOppositeColor((Color)var3.getFirst());
               break;
            case "Red":
               var2 = new Color(-1104346);
               break;
            case "Custom":
               var2 = this.f1624.getColor();
         }

         Color var7 = Color.WHITE;
         String var8 = this.f1625.getMode();
         switch (var8) {
            case "Sync":
               var7 = (Color)var3.getFirst();
               break;
            case "Custom":
               var7 = this.f1626.getColor();
         }

         GL11.glPushMatrix();
         GL11.glDisable(2929);
         GL11.glDepthMask(false);
         GL11.glDisable(3553);
         C333.color(var2.getRGB());
         if (!this.f1621.isEnabled()) {
            GL11.glDisable(2896);
         }

         var1.drawChest();
         GL11.glDepthMask(true);
         GL11.glEnable(2929);
         C333.resetColor();
         if (!this.f1622.isEnabled()) {
            C333.color(var7.getRGB());
            var1.drawChest();
            var1.cancel();
         }

         GL11.glEnable(2896);
         GL11.glEnable(3553);
         GL11.glPolygonOffset(1.0F, -1000000.0F);
         GL11.glDisable(10754);
         GL11.glPopMatrix();
      }
   }

   @Override
   public void onRenderModelEvent(C162 var1) {
      if (this.m1463(var1.getEntity())) {
         C179 var2 = C296.getClientColors();
         if (var1.isPre()) {
            Color var3 = Color.WHITE;
            String var4 = this.f1623.getMode();
            switch (var4) {
               case "Sync":
                  var3 = (Color)var2.getSecond();
                  break;
               case "Opposite":
                  var3 = C132.getOppositeColor((Color)var2.getFirst());
                  break;
               case "Red":
                  var3 = new Color(-1104346);
                  break;
               case "Custom":
                  var3 = this.f1624.getColor();
            }

            GL11.glPushMatrix();
            GL11.glEnable(10754);
            GL11.glPolygonOffset(1.0F, 1000000.0F);
            GL11.glDisable(3553);
            if (!this.f1621.isEnabled()) {
               GL11.glDisable(2896);
            }

            C333.color(var3.getRGB());
            OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, 240.0F, 240.0F);
            GL11.glDisable(2929);
            GL11.glDepthMask(false);
         } else {
            GL11.glEnable(2929);
            GL11.glDepthMask(true);
            Color var6 = Color.WHITE;
            String var7 = this.f1625.getMode();
            switch (var7) {
               case "Sync":
                  var6 = (Color)var2.getFirst();
                  break;
               case "Custom":
                  var6 = this.f1626.getColor();
            }

            if (this.f1622.isEnabled()) {
               GL11.glDisable(3042);
               GL11.glEnable(3553);
               GL11.glEnable(2896);
               GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            } else {
               if (!this.f1621.isEnabled()) {
                  GL11.glDisable(2896);
               }

               C333.color(var6.getRGB());
            }

            var1.drawModel();
            GL11.glEnable(3553);
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            GL11.glDisable(3042);
            GL11.glEnable(2896);
            GL11.glPolygonOffset(1.0F, -1000000.0F);
            GL11.glDisable(10754);
            GL11.glPopMatrix();
         }
      }
   }

   private boolean m1463(Entity var1) {
      return this.f1620.isEnabled("Players") && var1 instanceof EntityPlayer
         || this.f1620.isEnabled("Animals") && var1 instanceof EntityAnimal
         || this.f1620.isEnabled("Mobs") && var1 instanceof EntityMob;
   }
}
