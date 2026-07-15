package net.minecraft.client.gui;

import a.core.enum.C3;
import a.modules.impl.render.C337;
import a.modules.impl.render.C359;
import a.modules.impl.render.C370;
import a.modules.impl.render.C386;
import a.core.util.C454;
import a.modules.impl.render.C57;
import java.io.IOException;
import java.util.List;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.IChatComponent;

public class GuiDisconnected extends GuiScreen {
   private final String reason;
   private final IChatComponent message;
   private List<String> multilineMessage;
   private final GuiScreen parentScreen;
   private int field_175353_i;

   public GuiDisconnected(GuiScreen var1, String var2, IChatComponent var3) {
      this.parentScreen = var1;
      this.reason = I18n.format(var2);
      this.message = var3;
      C3 var4 = C359.INSTANCE.getAltManager().currentSessionAlt;
      if (var4 != null) {
         C454.processDisconnect(var4, var3);
      }
   }

   @Override
   protected void keyTyped(char var1, int var2) throws IOException {
   }

   @Override
   public void initGui() {
      this.buttonList.clear();
      this.multilineMessage = this.fontRendererObj.listFormattedStringToWidth(this.message.getFormattedText(), this.width - 50);
      this.field_175353_i = this.multilineMessage.size() * this.fontRendererObj.FONT_HEIGHT;
      this.buttonList
         .add(new GuiButton(0, this.width / 2 - 100, this.height / 2 + this.field_175353_i / 2 + this.fontRendererObj.FONT_HEIGHT, I18n.format("gui.toMenu")));
      this.buttonList
         .add(new GuiButton(1, this.width / 2 - 100, this.height / 2 + this.field_175353_i / 2 + this.fontRendererObj.FONT_HEIGHT + 25, 99, 20, "Alt Manager"));
      this.buttonList
         .add(new GuiButton(2, this.width / 2 + 1, this.height / 2 + this.field_175353_i / 2 + this.fontRendererObj.FONT_HEIGHT + 25, 99, 20, "Reconnect"));
   }

   @Override
   protected void actionPerformed(GuiButton var1) throws IOException {
      if (var1.id == 0) {
         this.mc2.displayGuiScreen(this.parentScreen);
      } else if (var1.id == 1) {
         this.mc2.displayGuiScreen(C359.INSTANCE.getAltManager());
      } else if (var1.id == 2 && C337.lastServer != null) {
         this.mc2.displayGuiScreen(new GuiConnecting(new GuiMultiplayer(new C57()), this.mc2, C337.lastServer));
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(
         this.fontRendererObj, this.reason, this.width / 2, this.height / 2 - this.field_175353_i / 2 - this.fontRendererObj.FONT_HEIGHT * 2, 11184810
      );
      int var4 = this.height / 2 - this.field_175353_i / 2;
      if (this.multilineMessage != null) {
         for (String var6 : this.multilineMessage) {
            this.drawCenteredString(this.fontRendererObj, var6, this.width / 2, var4, 16777215);
            var4 += this.fontRendererObj.FONT_HEIGHT;
         }
      }

      byte var9 = 60;
      if (this.mc2.getSession() != null && this.mc2.getSession().getUsername() != null) {
         this.drawCenteredString(this.fontRendererObj, "Username: §7" + this.mc2.getSession().getUsername(), this.width / 2, var4 + 60, -1842205);
         var9 += 10;
      }

      String var10 = C337.lastServer != null && C337.lastServer.serverIP != null ? C337.lastServer.serverIP : null;
      if (var10 != null) {
         this.drawCenteredString(this.fontRendererObj, "Server: §7" + var10, this.width / 2, var4 + var9, -1842205);
         var9 += 10;
      }

      if (C370.getTimeDiff() > 2000L) {
         int[] var7 = C370.getPlayTime();
         String var8 = var7[2] + "s";
         if (var7[1] > 0) {
            var8 = var7[1] + "m " + var8;
         }

         if (var7[0] > 0) {
            var8 = var7[0] + "h " + var8;
         }

         this.drawCenteredString(this.fontRendererObj, "Play time: §7" + var8, this.width / 2, var4 + var9, -1842205);
      }

      C359.INSTANCE.getModuleCollection().getModule(C386.class).render();
      super.drawScreen(var1, var2, var3);
   }
}
