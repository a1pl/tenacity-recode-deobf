package a.core.render.textures;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import javax.imageio.ImageIO;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.util.Session;

public class C417 implements C387 {
   private static List<C3> f2588 = new ArrayList<>();
   public static File altsFile = new File(C359.DIRECTORY, "Alts.json");
   private static final Gson f2589 = new GsonBuilder().setPrettyPrinting().excludeFieldsWithoutExposeAnnotation().create();

   public C417() {
      if (!altsFile.exists()) {
         try {
            if (altsFile.getParentFile().mkdirs()) {
               altsFile.createNewFile();
            }
         } catch (IOException var3) {
            var3.printStackTrace();
         }
      }

      try {
         byte[] var1 = Files.readAllBytes(altsFile.toPath());
         f2588 = new ArrayList<>(Arrays.asList((Object[])new Gson().fromJson(new String(var1), C3[].class)));
         f2588.forEach(this::getHead);
      } catch (IOException var2) {
         var2.printStackTrace();
      }
   }

   public static void removeAlt(C3 var0) {
      if (var0 != null) {
         f2588.remove(var0);
      }
   }

   public static void markAltsDirty() {
      C123.markAltsDirty();
   }

   public static synchronized boolean saveAlts() {
      try {
         altsFile.getParentFile().mkdirs();
         Files.write(altsFile.toPath(), f2589.toJson(f2588.toArray(new C3[0])).getBytes(StandardCharsets.UTF_8));
         return true;
      } catch (IOException var1) {
         var1.printStackTrace();
         return false;
      }
   }

   public static void saveAltsNow() {
      C123.saveAltsNow();
   }

   public void login(C61 var1, C61 var2) {
      String var3;
      String var4;
      if (var1.getText().contains(":")) {
         String[] var5 = var1.getText().split(":");
         var3 = var5[0];
         var4 = var5[1];
      } else {
         var3 = var1.getText();
         var4 = var2.getText();
      }

      if (C3.currentLoginMethod == C3.AltType.MICROSOFT) {
      }

      if (!var3.isEmpty() || !var4.isEmpty()) {
         this.loginWithString(var3, var4, false);
      }
   }

   public void microsoftLoginAsync(String var1, String var2) {
      this.microsoftLoginAsync(null, var1, var2);
   }

   public void microsoftLoginAsync(C3 var1, String var2, String var3) {
      C432.post(C134.INFO, "Alt Manager", "Opening browser to complete Microsoft authentication...", 12.0F);
      if (var1 == null) {
         var1 = new C3(var2, var3);
      }

      C3 var4 = var1;
      C92.runAsync(() -> {
         CompletableFuture var1x = new CompletableFuture();
         C19.getRefreshToken(var2xx -> {
            if (var2xx != null) {
               C19.LoginData var3x = C19.login(var2xx);
               if (var3x != null && var3x.isGood()) {
                  var4.refreshToken = var3x.newRefreshToken;
               }

               var1x.complete(new Session(var3x.username, var3x.uuid, var3x.mcToken, "microsoft"));
            } else {
               var1x.complete(null);
            }
         });
         Session var2x = (Session)var1x.join();
         if (var2x != null) {
            mc.session = var2x;
            var4.uuid = var2x.getPlayerID();
            var4.altType = C3.AltType.MICROSOFT;
            var4.username = var2x.getUsername();
            if (var2x.getUsername() == null) {
               C432.post(C134.WARNING, "Alt Manager", "Please set an username on your Minecraft account!", 12.0F);
            }

            C3.stage = 2;
            var4.altState = C3.AltState.LOGIN_SUCCESS;
            getAlts().add(var4);
            saveAltsNow();
            C359.INSTANCE.getAltManager().currentSessionAlt = var4;
            C359.INSTANCE.getAltManager().getAltPanel().refreshAlts();
         } else {
            C3.stage = 1;
            var4.altState = C3.AltState.LOGIN_FAIL;
         }
      });
   }

   public void loginWithString(String var1, String var2, boolean var3) {
      for (C3 var5 : f2588) {
         if (var5.email.equals(var1) && var5.password.equals(var2)) {
            C3.stage = 0;
            var5.loginAsync(var3);
            return;
         }
      }

      C3 var6 = new C3(var1, var2);
      f2588.add(var6);
      C3.stage = 0;
      var6.loginAsync(var3);
   }

   public void getHead(C3 var1) {
      if (var1.uuid != null && var1.head == null && !var1.headTexture && var1.headTries <= 5) {
         C92.runAsync(() -> {
            var1.headTries++;

            try {
               BufferedImage var1x = ImageIO.read(new URL("https://visage.surgeplay.com/bust/160/" + var1.uuid));
               var1.headTexture = true;
               mc.addScheduledTask(() -> {
                  DynamicTexture var2x = new DynamicTexture(var1x);
                  var1.head = mc.getTextureManager().getDynamicTextureLocation("HEAD-" + var1.uuid, var2x);
               });
            } catch (IOException var2) {
               var1.headTexture = false;
            }
         });
      }
   }

   public static List<C3> getAlts() {
      return f2588;
   }
}
