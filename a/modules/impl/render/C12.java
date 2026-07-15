package a.modules.impl.render;

import java.awt.Color;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.UIManager;
import javax.swing.filechooser.FileNameExtensionFilter;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Session;

public class C12 extends C66 {
   private final List<C305> f59 = new ArrayList<>();
   public final List<C61> textFields = new ArrayList<>();
   C83 generator = new C83.Builder().withinRange(97, 122).build();
   public static boolean cracked = false;
   private boolean f60 = false;
   private final C148 f61 = new C324(250, 1.0);

   public C12() {
      this.setHeight(200.0F);
      this.f59.add(new C305("Login"));
      this.f59.add(new C305("Cookie"));
      this.f59.add(new C305("Gen Cracked"));
      this.textFields.add(new C61(tenacityFont20));
   }

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
      this.textFields.forEach(var2x -> var2x.keyTyped(var1, var2));
   }

   @Override
   public void drawScreen(int var1, int var2) {
      super.drawScreen(var1, var2);
      this.setHeight(180.0F);
      tenacityBoldFont32.drawCenteredString("Login", this.getX() + this.getWidth() / 2.0F, this.getY() + 3.0F, C132.applyOpacity(-1, 0.75F));
      Color var3 = C132.applyOpacity(Color.WHITE, 0.0F);
      C61 var5 = this.textFields.get(0);
      var5.setXPosition(this.getX() + 17.5F);
      var5.setYPosition(this.getY() + 34.0F);
      var5.setWidth(this.getWidth() - 35.0F);
      var5.setHeight(55.0F);
      var5.setCenterText(false);
      var5.setMultiline(true);
      var5.setBackgroundText("Session Token");
      var5.setOutline(var3);
      var5.setFill(C132.tripleColor(17));
      var5.setTextAlpha(0.35F);
      var5.setMaxStringLength(32767);
      var5.drawTextBox();
      float var6 = this.getY() + 98.0F;
      float var9 = this.getX() + this.getWidth() / 2.0F - (this.f59.size() * 90.0F + 20.0F) / 2.0F;
      int var10 = 0;

      for (C305 var12 : this.f59) {
         var12.setBypass(true);
         var12.setColor(C132.tripleColor(55));
         var12.setAlpha(1.0F);
         var12.setX(var9 + var10);
         var12.setY(var6);
         var12.setWidth(90.0F);
         var12.setHeight(20.0F);
         var12.setFont(tenacityBoldFont22);
         var12.setClickAction(() -> {
            String var2x = var12.getName();
            switch (var2x) {
               case "Login":
                  String var4 = this.textFields.get(0).getText().trim();
                  if (var4.isEmpty()) {
                     C432.post(C134.WARNING, "Token Login", "Please enter a token!", 3.0F);
                     return;
                  }

                  this.textFields.get(0).setText("");
                  C432.post(C134.INFO, "Token Login", "Logging in...", 3.0F);
                  C92.runAsync(() -> {
                     label52: {
                        C19.LoginData var1xx = C19.loginWithMinecraftToken(var4);
                        C3.AltType var2xx = C3.AltType.TOKEN;
                        String var3x = "mojang";
                        if (var1xx != null)
                        if (!var1xx.isGood())
                        var1xx = C19.login(var4);
                        var2xx = C3.AltType.MICROSOFT;
                        var3x = "microsoft";
                        if (var1xx != null)
                        if (!var1xx.isGood())
                        throw new IOException("Token is invalid or expired.");
                        mc.session = new Session(var1xx.username, var1xx.uuid, var1xx.mcToken, var3x);
                        C3 var4x = new C3(var1xx.username, "");
                        var4x.username = var1xx.username;
                        var4x.uuid = var1xx.uuid;
                        var4x.altState = C3.AltState.LOGIN_SUCCESS;
                        var4x.altType = var2xx;
                        if (var2xx == C3.AltType.TOKEN)
                        var4x.mcToken = var1xx.mcToken;
                        if (var1xx.newRefreshToken != null)
                        var4x.refreshToken = var4;

                        label51:
                        try {
                           C417.getAlts().add(var4x);
                           C417.saveAltsNow();
                           C359.INSTANCE.getAltManager().currentSessionAlt = var4x;
                           C359.INSTANCE.getAltManager().getAltPanel().refreshAlts();
                           C3.stage = 2;
                        } catch (Exception var8) {
                           C3.stage = 1;
                        }

                        return;
                        boolean var10000_1 = (boolean)(C3.stage = true);
                        var10000_2 = (boolean)(C3.stage = true);
                        var10000_3 = (boolean)(C3.stage = true);
                     }
                  });
                  break;
               case "Cookie":
                  C92.runAsync(() -> {
                     try {
                        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                     } catch (Exception var5x) {
                     }

                     JFileChooser var0 = new JFileChooser();
                     var0.setDialogTitle("Select Microsoft Cookie File (.txt/.json)");
                     var0.setFileFilter(new FileNameExtensionFilter("Cookie Files", "txt", "json"));
                     int var1xx = var0.showOpenDialog(null);
                     if (var1xx == 0) {
                        File var2xx = var0.getSelectedFile();
                        C432.post(C134.INFO, "Cookie Login", "Logging in with selected cookies...", 3.0F);
                        C19.LoginData var3x = C140.loginWithCookie(var2xx);
                        if (var3x != null && var3x.isGood()) {
                           mc.session = new Session(var3x.username, var3x.uuid, var3x.mcToken, "mojang");
                           C3 var4x = new C3(var3x.username, "");
                           var4x.username = var3x.username;
                           var4x.uuid = var3x.uuid;
                           var4x.refreshToken = var3x.newRefreshToken;
                           var4x.altState = C3.AltState.LOGIN_SUCCESS;
                           var4x.altType = C3.AltType.COOKIE;
                           C417.getAlts().add(var4x);
                           C417.saveAltsNow();
                           C359.INSTANCE.getAltManager().currentSessionAlt = var4x;
                           C359.INSTANCE.getAltManager().getAltPanel().refreshAlts();
                           C432.post(C134.SUCCESS, "Cookie Login", "Logged in as " + var3x.username, 3.0F);
                        } else {
                           C432.post(C134.DISABLE, "Cookie Login", "Failed to login. Cookies invalid or expired.", 5.0F);
                        }
                     }
                  });
                  break;
               case "Gen Cracked":
                  C359.INSTANCE.getAltManager().getUtils().loginWithString(this.generator.generate(8), "", false);
                  C359.INSTANCE.getAltManager().getAltPanel().refreshAlts();
            }
         });
         var12.drawScreen(var1, var2);
         var10 = (int)(var10 + 100.0F);
      }

      float var15 = var6 + 35.0F;
      float var14 = this.getX() + this.getWidth() / 2.0F - 120.0F;
      this.f60 = C424.isHovering(var14 - 2.0F, var15 - 2.0F, 244.0F, 39.0F, var1, var2);
      this.f61.setDirection(this.f60 ? C155.FORWARDS : C155.BACKWARDS);
      mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/mc.png"));
      C438.drawRoundTextured(var14, var15, 240.0F, 35.0F, 5.0F, 1.0F);
      C438.drawRound(var14, var15, 240.0F, 35.0F, 5.0F, C132.applyOpacity(Color.BLACK, 0.2F + 0.25F * this.f61.getOutput().floatValue()));
      tenacityBoldFont26.drawString("Microsoft Login", var14 + 10.0F, var15 + 4.0F, -1);
      tenacityFont16.drawString("Login to your migrated account", var14 + 10.0F, var15 + 23.0F, -1);
      C333.drawMicrosoftLogo(var14 + 240.0F - 32.0F, var15 + 17.5F - 11.0F, 22.0F, 1.5F);
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      this.textFields.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
      this.f59.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
      if (this.f60 && var3 == 0) {
         C359.INSTANCE.getAltManager().getUtils().microsoftLoginAsync("", "");
         this.m58();
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }

   private void m58() {
      this.textFields.forEach(var0 -> var0.setText(""));
   }
}
