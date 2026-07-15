package a.core.render.fonts;

import java.awt.Color;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class C237 extends C66 {
   private final CopyOnWriteArrayList<C237.AltRect> f1348 = new CopyOnWriteArrayList<>();
   private final CopyOnWriteArrayList<C237.AltRect> f1349 = new CopyOnWriteArrayList<>();
   private final C431 f1350 = new C431();
   private static boolean f1351 = false;
   private boolean f1352 = false;
   private static boolean f1353 = false;
   private static C237.AltRect f1354;
   private static C237.AltRect f1355;
   public static C237.AltRect loadingAltRect;
   private static C179<C237.AltRect, C237.AltRect> f1356;
   private static final C311 f1357 = new C311();
   private boolean f1358 = false;
   private boolean f1359 = false;
   public static boolean refreshing = false;
   private boolean f1360 = false;
   private static C237.AltRect f1361;

   @Override
   public void initGui() {
      this.refreshAlts();
   }

   @Override
   public void keyTyped(char var1, int var2) {
      if (!C359.INSTANCE.getAltManager().isTyping()) {
         if (GuiScreen.isKeyComboCtrlA(var2)) {
            this.f1352 = !this.f1352;
            this.f1349.forEach(var1x -> var1x.setSelected(this.f1352));
         } else if (GuiScreen.isKeyComboCtrlV(var2)) {
            String[] var11 = C250.getClipboardString().split("\n");

            for (String var18 : var11) {
               String[] var8 = var18.split(":");
               if (var8.length == 2) {
                  C3 var9 = new C3(var8[0], var8[1]);
                  C417.getAlts().add(var9);
               }
            }

            C417.markAltsDirty();
            this.refreshAlts();
         } else if (this.f1352) {
            if (GuiScreen.isKeyComboCtrlC(var2)) {
               StringBuilder var10 = new StringBuilder();
               int var12 = 0;

               for (C237.AltRect var16 : this.f1349) {
                  if (var16.isSelected()) {
                     C3 var7 = var16.f1650;
                     if (var7.email != null) {
                        var10.append(var7.email).append(":").append(var7.password).append("\n");
                        var12++;
                     }
                  }
               }

               C432.post(C134.SUCCESS, "Success", "Copied " + var12 + " alts to clipboard");
               C250.copy(var10.toString());
            } else if (var2 == 211) {
               int var3 = 0;

               for (C237.AltRect var5 : this.f1349) {
                  if (var5.isSelected()) {
                     C3 var6 = var5.f1650;
                     C417.removeAlt(var6);
                     var3++;
                  }
               }

               C417.saveAltsNow();
               this.refreshAlts();
               C432.post(C134.SUCCESS, "Success", "Removed " + var3 + " alts");
            }
         }
      }
   }

   @Override
   public void drawScreen(int var1, int var2) {
      ScaledResolution var3 = new ScaledResolution(mc);
      this.setWidth(var3.getScaledWidth() - (this.getX() + 16.0F));
      this.setHeight(var3.getScaledHeight() - 91);
      this.setY(75.0F);
      super.drawScreen(var1, var2);
      this.m1137();
      C61 var4 = C359.INSTANCE.getAltManager().searchField;
      boolean var5 = C359.INSTANCE.getAltManager().filterBanned.isEnabled();
      boolean var6 = var4.isFocused() || !var4.getText().trim().isEmpty();
      String var7 = var4.getText().toLowerCase();
      this.f1349.clear();
      this.f1348
         .stream()
         .filter(
            var3x -> {
               C3 var4x = var3x.getAlt();
               if (var5 && var4x.hypixelBan != null && var4x.hypixelBan.getUnbanDate() > System.currentTimeMillis()) {
                  return false;
               } else {
                  return !var6
                     ? true
                     : var4x.username != null && var4x.username.toLowerCase().contains(var7)
                        || var4x.email != null && var4x.email.toLowerCase().contains(var7)
                        || var4x.uuid != null && var4x.uuid.toLowerCase().contains(var7);
               }
            }
         )
         .forEach(this.f1349::add);
      this.f1352 = this.f1349.stream().anyMatch(C237.AltRect::isSelected);
      if (!refreshing) {
         if (C424.isHovering(this.getX(), this.getY(), this.getWidth(), this.getHeight(), var1, var2)) {
            this.f1350.onScroll(35);
         }

         float var8 = this.getWidth() - 30.0F;
         int var11 = -1;

         for (short var12 = 10; var12 <= var8; var12 += 150) {
            var11++;
         }

         float var22 = var8 - var11 * 160;
         float var13 = 150.0F + var22 / var11;
         float var15 = this.getX() + 10.0F;
         float var16 = this.getY() + 10.0F;
         if (this.f1360) {
            float var17 = this.getHeight() - 10.0F;
            float var18 = this.getX() + this.getWidth() - 15.0F;
            C438.drawRound(var18, this.getY() + 5.0F, 7.0F, var17, 3.5F, C132.tripleColor(37));
            float var20 = this.f1350.getScroll() / this.f1350.getMaxScroll();
            this.f1358 = C424.isHovering(var18, this.getY() + 5.0F - (var17 - 60.0F) * var20, 7.0F, 60.0F, var1, var2);
            if (this.f1359) {
               float var21 = Math.min(1.0F, Math.max(0.0F, (var2 - (this.getY() + 5.0F)) / var17));
               this.f1350.setRawScroll(-this.f1350.getMaxScroll() * var21);
            }

            C438.drawRound(var18, this.getY() + 5.0F - (var17 - 60.0F) * var20, 7.0F, 60.0F, 3.5F, C132.tripleColor(this.f1358 ? 65 : 55));
         }

         C414.initStencilToWrite();
         C438.drawRound(this.getX(), this.getY(), this.getWidth(), this.getHeight(), 6.0F, Color.BLACK);
         C414.readStencilBuffer(1);

         for (C237.AltRect var24 : this.f1349) {
            var24.setWidth(var13);
            var24.setHeight(40.0F);
            if (var15 + var13 > this.getX() + (this.getWidth() - 10.0F)) {
               var15 = this.getX() + 10.0F;
               var16 += var24.getHeight() + 10.0F;
            }

            var24.setX(var15);
            var24.setY((float)(var16 + C42.roundToHalf(this.f1350.getScroll())));
            if (var24.getY() + var24.getHeight() > this.getY() && var24.getY() < this.getY() + this.getHeight()) {
               var24.setClickable(true);
               var24.drawScreen(var1, var2);
            } else {
               var24.setClickable(false);
            }

            var15 += var13 + 10.0F;
         }

         this.f1350.setMaxScroll(Math.max(0.0F, var16 - this.getY() - this.getHeight() + 40.0F + 10.0F));
         this.f1360 = var16 + 40.0F > this.getY() + this.getHeight();
         C414.uninitStencilBuffer();
      }
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      if (!C424.isHovering(this.getX(), this.getY(), this.getWidth(), this.getHeight(), var1, var2) && this.f1352) {
         this.f1349.forEach(var0 -> var0.setSelected(false));
         this.f1352 = false;
      } else {
         if (this.f1358) {
            this.f1359 = true;
         }

         this.f1349.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
      this.f1359 = false;
   }

   public void refreshAlts() {
      refreshing = true;
      this.f1348.clear();
      this.f1349.clear();

      for (C3 var2 : C417.getAlts()) {
         this.f1348.add(new C237.AltRect(var2));
      }

      Collections.reverse(this.f1348);
      this.f1348.sort(Comparator.<C237.AltRect, Boolean>comparing(var0 -> var0.getAlt().favorite).reversed());
      refreshing = false;
   }

   private static void m1136(C237.AltRect var0, boolean var1) {
      boolean var2 = Mouse.isButtonDown(0) && f1351;
      if (!Mouse.isButtonDown(0)) {
         f1351 = false;
      }

      if (var2 && f1361 != var0 && var1) {
         var0.f1645 = !var0.f1645;
         f1361 = var0;
      }
   }

   private void m1137() {
      if (f1356 != null) {
         C237.AltRect var1 = f1356.getFirst();
         C237.AltRect var2 = f1356.getSecond();
         int var3 = this.f1349.indexOf(var1);
         int var4 = this.f1349.indexOf(var2);

         for (int var5 = Math.min(var3, var4); var5 <= Math.max(var3, var4); var5++) {
            if (var5 != -1) {
               this.f1349.get(var5).setSelected(f1353);
            }
         }

         f1356 = null;
      }
   }

   public static class AltRect implements C292 {
      private float f1640;
      private float f1641;
      private float f1642;
      private float f1643;
      private Color f1644 = C132.tripleColor(37);
      private boolean f1645;
      private boolean f1646;
      private boolean f1647;
      private boolean f1648 = true;
      private boolean f1649;
      private C3 f1650;
      private final C442 f1651 = new C442("F", "G");
      private final C148 f1652 = new C324(250, 1.0);
      private final C148 f1653 = new C324(100, 1.0);
      private boolean f1654 = false;
      private boolean f1655 = false;
      private C148 f1656 = new C324(200, 1.0);

      public AltRect(C3 var1) {
         this.f1650 = var1;
         if (var1 != null) {
            this.f1651.setEnabled(var1.favorite);
         }
      }

      @Override
      public void initGui() {
      }

      @Override
      public void keyTyped(char var1, int var2) {
      }

      @Override
      public void drawScreen(int var1, int var2) {
         this.f1647 = C424.isHovering(this.f1640, this.f1641, this.f1642, this.f1643, var1, var2);
         this.f1652.setDirection(this.f1647 ? C155.FORWARDS : C155.BACKWARDS);
         this.f1652.setDuration(this.f1647 ? 200 : 350);
         C237.m1136(this, this.f1647);
         Color var3 = this.f1644;
         this.f1653.setDirection(this.f1645 ? C155.FORWARDS : C155.BACKWARDS);
         if (this.f1645 || !this.f1653.isDone()) {
            float var4 = this.f1653.getOutput().floatValue();
            Color var5 = C132.interpolateColorC(
               var3.brighter().brighter().brighter(), var3.brighter().brighter().brighter(), this.f1652.getOutput().floatValue()
            );
            C438.drawRound(this.f1640 - var4, this.f1641 - var4, this.f1642 + var4 * 2.0F, this.f1643 + var4 * 2.0F, 6.0F, var5);
         }

         C438.drawRound(
            this.f1640, this.f1641, this.f1642, this.f1643, 5.0F, C132.interpolateColorC(var3, var3.brighter(), this.f1652.getOutput().floatValue())
         );
         float var19 = this.f1656.getOutput().floatValue();
         float var20 = this.f1643 - 10.0F;
         this.drawAltHead(this.f1640 + 3.0F, this.f1641 + this.f1643 / 2.0F - var20 / 2.0F, var20);
         C333.scaleStart(this.f1640 + this.f1642 / 2.0F, this.f1641 + this.f1643 / 2.0F, 1.0F - 0.5F * var19);
         if (!this.f1649) {
            this.f1651.setX(this.f1640 + this.f1642 - (this.f1651.getWidth() + 5.0F));
            this.f1651.setY(this.f1641 + 6.0F);
            this.f1651.setAccentColor(new Color(255, 186, 0));
            float var6 = this.f1651.isEnabled() ? 1.0F : this.f1651.getHoverAnimation().getOutput().floatValue();
            this.f1651.setAlpha((1.0F - var19) * var6);
            this.f1651.drawScreen(var1, var2);
         }

         int var21 = C132.applyOpacity(-1, 1.0F - var19);
         String var7 = "No username";
         if (this.f1650.username != null) {
            var7 = tenacityBoldFont16.trimStringToWidth(this.f1650.username, (int)(this.f1642 - (var20 + 10.0F)));
         }

         float var8 = tenacityBoldFont16.getHeight() + 6 + tenacityFont14.getHeight();
         boolean var9 = false;
         if (this.f1650.hypixelBan != null) {
            C115 var10 = this.f1650.hypixelBan;
            long var11 = var10.getUnbanDate() - System.currentTimeMillis();
            if (var11 > 0L || var10.getUnbanDate() == 0L) {
               var9 = true;
               var8 += tenacityBoldFont14.getHeight() + 4;
            }
         }

         float var22 = this.f1641 + this.getHeight() / 2.0F - var8 / 2.0F;
         C333.resetColor();
         tenacityBoldFont16.drawString(var7, this.f1640 + 3.0F + var20 + 3.5F, var22, var21);
         float var23 = this.f1640 + 7.0F + var20 + tenacityBoldFont16.getStringWidth(var7);
         float var12 = tenacityBoldFont16.getHeight() + 2;
         String var13 = this.f1650.getType();
         switch (var13) {
            case "Microsoft":
               C333.drawMicrosoftLogo(var23 + 2.0F, var22 - 1.0F, var12, 1.0F, 1.0F - var19);
               break;
            case "Token":
            case "Mojang":
               C333.resetColor();
               C258.startBlend();
               C333.color(-1, 1.0F - var19);
               mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/mojang.png"));
               Gui.drawModalRectWithCustomSizedTexture(var23 + 2.0F, var22 - 1.0F, 0.0F, 0.0F, var12, var12, var12, var12);
               C333.resetColor();
               break;
            case "Cracked":
               Color var15 = C359.INSTANCE.getSideGui().getRedBadColor();
               tenacityBoldFont14.drawString(" Cracked", var23, var22 + 1.0F, C132.applyOpacity(var15, 1.0F - var19));
               break;
            case "Not logged in":
               tenacityBoldFont14.drawString("§bNot logged in", var23, var22 + 1.0F, C132.applyOpacity(-1, 1.0F - var19));
         }

         this.drawBan(this.f1640 + var20 + 6.5F, var22 + tenacityBoldFont16.getHeight() + 6.0F, 1.0F - var19);
         if (var9) {
            var22 += tenacityBoldFont14.getHeight() + 6;
         }

         C333.scaleEnd();
         var13 = (this.f1655 ? "Hide" : "Show") + " credentials";
         this.f1654 = C424.isHovering(
            this.f1640 + 3.0F + var20 + 1.5F,
            var22 + tenacityBoldFont16.getHeight() + 6.0F - 2.0F,
            tenacityFont14.getStringWidth("§n" + var13) + 4.0F,
            tenacityFont14.getHeight() + 4,
            var1,
            var2
         );
         float var25 = this.f1655 ? (this.f1654 ? 0.75F : 0.5F) : (this.f1654 ? 0.5F : 0.35F);
         tenacityFont14.drawString("§n" + var13, this.f1640 + 3.0F + var20 + 3.5F, var22 + tenacityBoldFont16.getHeight() + 6.0F, C132.applyOpacity(-1, var25));
         this.f1656.setDirection(this.f1655 ? C155.FORWARDS : C155.BACKWARDS);
         if (this.f1655 || !this.f1656.isDone()) {
            float var26 = this.f1641 + 6.0F;
            float var16 = this.f1640 + 6.0F + var20;
            C333.scaleStart(this.f1640 + this.f1642 / 2.0F, this.f1641 + this.f1643 / 2.0F, 1.3F - 0.3F * var19);
            if (this.f1650.email != null) {
               tenacityFont14.drawString("Email: " + this.f1650.email, var16, var26, C132.applyOpacity(-1, var19));
               var26 += tenacityFont14.getHeight() + 4;
            }

            tenacityFont14.drawString("Password: " + this.f1650.password, var16, var26, C132.applyOpacity(-1, var19));
            C333.scaleEnd();
         }

         if (!this.f1649) {
            if (C359.INSTANCE.getAltManager().currentSessionAlt == this.f1650) {
               Color var27 = C359.INSTANCE.getSideGui().getGreenEnabledColor();
               tenacityBoldFont14.drawString(
                  "Logged in",
                  this.f1640 + this.f1642 - (tenacityBoldFont14.getStringWidth("Logged in") + 5.0F),
                  this.f1641 + this.f1643 - (tenacityBoldFont14.getHeight() + 5),
                  var27
               );
            } else if (C237.loadingAltRect == this) {
               float var28 = iconFont16.getStringWidth("D");
               float var30 = iconFont16.getHeight();
               float var17 = this.f1640 + this.f1642 - (var28 + 5.0F);
               float var18 = this.f1641 + this.f1643 - (var30 + 5.0F);
               C333.rotateStartReal(var17 + var28 / 2.0F, var18 + var30 / 2.0F - 1.0F, var28, var30, (float)(System.currentTimeMillis() % 1080L) / 3.0F);
               iconFont16.drawString("D", var17, var18, C132.applyOpacity(-1, 0.5F));
               C333.rotateEnd();
            } else {
               C3.AltState var29 = this.f1650.altState;
               if (var29 == null) {
                  return;
               }

               String var31 = var29.getIcon();
               iconFont16.drawString(
                  var31,
                  this.f1640 + this.f1642 - (iconFont16.getStringWidth(var31) + 5.0F),
                  this.f1641 + this.f1643 - (iconFont16.getHeight() + 5),
                  C132.applyOpacity(-1, 0.5F)
               );
            }
         }
      }

      @Override
      public void mouseClicked(int var1, int var2, int var3) {
         if (this.f1648) {
            if (!this.f1655 && !this.f1649) {
               if (this.f1650 == null) {
                  return;
               }

               boolean var4 = this.f1650.favorite;
               this.f1651.mouseClicked(var1, var2, var3);
               this.f1650.favorite = this.f1651.isEnabled();
               if (this.f1650.favorite != var4) {
                  C417.markAltsDirty();
               }
            }

            if (this.f1654) {
               this.f1655 = !this.f1655;
               return;
            }

            if (!this.f1651.isHovering() && this.f1647 && var3 == 0) {
               if (!C237.f1357.hasTimeElapsed(400L) && C237.f1355 == this) {
                  C237.f1355.getAlt().loginAsync();
                  C237.loadingAltRect = this;
                  C237.f1355 = null;
                  return;
               }

               C237.f1355 = this;
               C237.f1357.reset();
               this.f1645 = !this.f1645;
               C237.f1351 = true;
               C237.f1361 = this;
               if (Keyboard.isKeyDown(42) && C237.f1354 != null) {
                  C237.f1356 = C179.of(C237.f1354, this);
               }

               C237.f1353 = this.f1645;
               C237.f1354 = C237.f1354 == this ? null : this;
            }
         }
      }

      @Override
      public void mouseReleased(int var1, int var2, int var3) {
      }

      public void drawAltHead(float var1, float var2, float var3) {
         C359.INSTANCE.getAltManager().getUtils().getHead(this.f1650);
         C258.startBlend();
         C333.setAlphaLimit(0.0F);
         mc.getTextureManager().bindTexture(this.f1650.head != null ? this.f1650.head : new ResourceLocation("Tenacity/X-Steve.png"));
         Gui.drawModalRectWithCustomSizedTexture(var1, var2, 0.0F, 0.0F, var3, var3, var3, var3);
         C258.endBlend();
      }

      public void drawBan(float var1, float var2, float var3) {
         if (this.f1650.hypixelBan != null) {
            C115 var4 = this.f1650.hypixelBan;
            long var5 = var4.getUnbanDate() - System.currentTimeMillis();
            if (var5 > 0L) {
               long var7 = var5 / 1000L % 60L;
               long var9 = var5 / 60000L % 60L;
               long var11 = var5 / 3600000L % 24L;
               long var13 = var5 / 86400000L;
               String var15 = var7 + "s";
               if (var9 > 0L) {
                  var15 = var9 + "m " + var15;
               }

               if (var11 > 0L) {
                  var15 = var11 + "h " + var15;
               }

               if (var13 > 0L) {
                  var15 = var13 + "d " + var15;
               }

               tenacityFont14.drawString("§lBanned §ron Hypixel for §l" + var15, var1, var2, C132.applyOpacity(-1, var3 * 0.5F));
            } else if (var4.getUnbanDate() == 0L) {
               tenacityFont14.drawString("§lBanned §ron Hypixel permanently", var1, var2, C132.applyOpacity(-1, var3 * 0.5F));
            }
         }
      }

      public float getX() {
         return this.f1640;
      }

      public float getY() {
         return this.f1641;
      }

      public float getWidth() {
         return this.f1642;
      }

      public float getHeight() {
         return this.f1643;
      }

      public Color getBackgroundColor() {
         return this.f1644;
      }

      public boolean isSelected() {
         return this.f1645;
      }

      public boolean isCurrentAccount() {
         return this.f1646;
      }

      public boolean isHovering() {
         return this.f1647;
      }

      public boolean isClickable() {
         return this.f1648;
      }

      public boolean isRemoveShit() {
         return this.f1649;
      }

      public C3 getAlt() {
         return this.f1650;
      }

      public C442 getFavoriteButton() {
         return this.f1651;
      }

      public C148 getHoverAnimation() {
         return this.f1652;
      }

      public C148 getSelectAnimation() {
         return this.f1653;
      }

      public boolean isHoveringCreds() {
         return this.f1654;
      }

      public boolean isShowCreds() {
         return this.f1655;
      }

      public C148 getCredsAnimation() {
         return this.f1656;
      }

      public void setX(float var1) {
         this.f1640 = var1;
      }

      public void setY(float var1) {
         this.f1641 = var1;
      }

      public void setWidth(float var1) {
         this.f1642 = var1;
      }

      public void setHeight(float var1) {
         this.f1643 = var1;
      }

      public void setBackgroundColor(Color var1) {
         this.f1644 = var1;
      }

      public void setSelected(boolean var1) {
         this.f1645 = var1;
      }

      public void setCurrentAccount(boolean var1) {
         this.f1646 = var1;
      }

      public void setHovering(boolean var1) {
         this.f1647 = var1;
      }

      public void setClickable(boolean var1) {
         this.f1648 = var1;
      }

      public void setRemoveShit(boolean var1) {
         this.f1649 = var1;
      }

      public void setAlt(C3 var1) {
         this.f1650 = var1;
      }

      public void setHoveringCreds(boolean var1) {
         this.f1654 = var1;
      }

      public void setShowCreds(boolean var1) {
         this.f1655 = var1;
      }

      public void setCredsAnimation(C148 var1) {
         this.f1656 = var1;
      }
   }
}
