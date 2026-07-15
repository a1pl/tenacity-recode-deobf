package a.core.render.fonts;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSelectWorld;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Util;
import org.lwjgl.opengl.GL11;

public class C57 extends GuiScreen {
   private C391 f2432;
   private final List<C97> f2433 = new ArrayList() {
      {
         this.add(new C97("Singleplayer"));
         this.add(new C97("Multiplayer"));
         this.add(new C97("Alt Manager"));
         this.add(new C97("Settings"));
         this.add(new C97("Exit"));
      }
   };
   private final List<C57.TextButton> f2434 = new ArrayList() {
      {
         this.add(new C57.TextButton("Scripting"));
         this.add(new C57.TextButton("Discord"));
      }
   };
   private final ResourceLocation f2435 = new ResourceLocation("Tenacity/MainMenu/funny.png");
   private final ResourceLocation f2436 = new ResourceLocation("Tenacity/MainMenu/rect-test.png");
   private final ResourceLocation f2437 = new ResourceLocation("Tenacity/MainMenu/hover-circle.png");
   private static boolean f2438 = false;

   @Override
   public void initGui() {
      if (!f2438) {
         if (Util.getOSType() == Util.EnumOS.WINDOWS) {
            C359.INSTANCE.setDiscordRPC(new C145());
         }

         f2438 = true;
      }

      if (this.f2432 == null) {
         this.f2432 = new C391();
      }

      if (mc.gameSettings.guiScale != 2) {
         C359.prevGuiScale = mc.gameSettings.guiScale;
         C359.updateGuiScale = true;
         mc.gameSettings.guiScale = 2;
         mc.resize(mc.displayWidth - 1, mc.displayHeight);
         mc.resize(mc.displayWidth + 1, mc.displayHeight);
      }

      this.f2433.forEach(C97::initGui);
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      ScaledResolution var4 = new ScaledResolution(mc);
      this.width = var4.getScaledWidth();
      this.height = var4.getScaledHeight();
      C333.resetColor();
      C333.drawImage(this.f2435, 0.0F, 0.0F, this.width, this.height);
      this.f2432.render();
      C317.startBlur();
      C438.drawRound(this.width / 2.0F - 138.5F, this.height / 2.0F - 137.75F, 277.0F, 275.5F, 10.0F, Color.WHITE);
      C317.endBlur(40.0F, 2.0F);
      C258.startBlend();
      C333.color(-1);
      C333.drawImage(this.f2436, this.width / 2.0F - 172.0F, this.height / 2.0F - 170.25F, 344.0F, 340.5F);
      GL11.glEnable(3042);
      C414.initStencilToWrite();
      C333.setAlphaLimit(13.0F);
      this.f2433.forEach(C97::drawOutline);
      C333.setAlphaLimit(0.0F);
      C414.readStencilBuffer(1);
      ResourceLocation var11 = new ResourceLocation("Tenacity/MainMenu/circle-funny.png");
      mc.getTextureManager().bindTexture(var11);
      C258.startBlend();
      C333.drawImage(var11, var1 - 43.5F, var2 - 35.0F, 87.0F, 70.0F);
      C414.uninitStencilBuffer();
      int var14 = 0;

      for (C97 var16 : this.f2433) {
         var16.x = this.width / 2.0F - 70.0F;
         var16.y = this.height / 2.0F - 12.5F - 25.0F + var14;
         var16.width = 140.0F;
         var16.height = 25.0F;
         var16.clickAction = () -> {
            String var2x = var16.text;
            switch (var2x) {
               case "Singleplayer":
                  mc.displayGuiScreen(new GuiSelectWorld(this));
                  break;
               case "Multiplayer":
                  mc.displayGuiScreen(new GuiMultiplayer(this));
                  break;
               case "Alt Manager":
                  mc.displayGuiScreen(C359.INSTANCE.getAltManager());
                  break;
               case "Settings":
                  mc.displayGuiScreen(new GuiOptions(this, mc.gameSettings));
                  break;
               case "Exit":
                  mc.shutdown();
            }
         };
         var16.drawScreen(var1, var2);
         var14 = (int)(var14 + 30.0F);
      }

      float var23 = 0.0F;
      float var24 = (float)this.f2434.stream().mapToDouble(C57.TextButton::getWidth).sum();
      int var17 = this.f2434.size();
      var24 += tenacityFont16.getStringWidth(" | ") * (var17 - 1);
      int var18 = 0;

      for (C57.TextButton var20 : this.f2434) {
         var20.x = this.width / 2.0F - var24 / 2.0F + var23;
         var20.y = this.height / 2.0F + 120.0F;
         String var21 = var20.f2555;
         switch (var21) {
            case "Scripting":
               var20.clickAction = () -> C250.openLink("https://scripting.tenacity.dev");
               break;
            case "Discord":
               var20.clickAction = () -> C250.openLink("https://discord.gg/BdgncPrMNU");
         }

         var20.addToEnd = var18 != var17 - 1;
         var20.drawScreen(var1, var2);
         var23 += var20.getWidth() + tenacityFont14.getStringWidth(" | ");
         var18++;
      }

      tenacityBoldFont80.drawCenteredString("Tenacity", this.width / 2.0F, this.height / 2.0F - 110.0F, Color.WHITE.getRGB());
      tenacityFont32.drawString(
         "5.12.4",
         this.width / 2.0F + tenacityBoldFont80.getStringWidth("Tenacity") / 2.0F - tenacityFont32.getStringWidth("5.12.4") / 2.0F,
         this.height / 2.0F - 113.0F,
         Color.WHITE.getRGB()
      );
      tenacityFont18.drawCenteredString("by xootw and dotory", this.width / 2.0F, this.height / 2.0F - 68.0F, Color.WHITE.getRGB());
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      C12.cracked = C379.getApiKey() == null;
      this.f2433.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
      this.f2434.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
   }

   @Override
   public void onGuiClosed() {
      if (C359.updateGuiScale) {
         mc.gameSettings.guiScale = C359.prevGuiScale;
         C359.updateGuiScale = false;
      }
   }

   private static class TextButton implements C292 {
      public float x;
      public float y;
      private final float f2553;
      private final float f2554;
      public Runnable clickAction;
      private final String f2555;
      private final C148 f2556 = new C324(150, 1.0);
      public boolean addToEnd;

      public TextButton(String var1) {
         this.f2555 = var1;
         this.f2553 = tenacityFont16.getStringWidth(var1);
         this.f2554 = tenacityFont16.getHeight();
      }

      @Override
      public void initGui() {
      }

      @Override
      public void keyTyped(char var1, int var2) {
      }

      @Override
      public void drawScreen(int var1, int var2) {
         boolean var3 = C424.isHovering(this.x, this.y, this.f2553, this.f2554, var1, var2);
         this.f2556.setDirection(var3 ? C155.FORWARDS : C155.BACKWARDS);
         tenacityFont16.drawString(this.f2555, this.x, this.y - this.f2554 / 2.0F * this.f2556.getOutput().floatValue(), Color.WHITE.getRGB());
         if (this.addToEnd) {
            tenacityFont16.drawString(" | ", this.x + this.f2553, this.y, Color.WHITE.getRGB());
         }
      }

      @Override
      public void mouseClicked(int var1, int var2, int var3) {
         boolean var4 = C424.isHovering(this.x, this.y, this.f2553, this.f2554, var1, var2);
         if (var4 && var3 == 0) {
            this.clickAction.run();
         }
      }

      @Override
      public void mouseReleased(int var1, int var2, int var3) {
      }

      public float getWidth() {
         return this.f2553;
      }

      public float getHeight() {
         return this.f2554;
      }
   }
}
