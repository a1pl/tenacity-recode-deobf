package dev.tenacity;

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

public class C420 implements C389 {
    private static List<C3> f2637 = new ArrayList<>();
    public static File altsFile = new File(C361.DIRECTORY, "Alts.json");
    private static final Gson f2638 = new GsonBuilder()
        .setPrettyPrinting()
        .excludeFieldsWithoutExposeAnnotation()
        .create();

    public C420() {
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
            f2637 = new ArrayList<>(Arrays.asList((Object[])new Gson().fromJson(new String(var1), C3[].class)));
            f2637.forEach(this::getHead);
        } catch (IOException var2) {
            var2.printStackTrace();
        }
    }

    public static void removeAlt(C3 par0) {
        if (par0 != null) {
            f2637.remove(par0);
        }
    }

    public static void markAltsDirty() {
        C123.markAltsDirty();
    }

    public static synchronized boolean saveAlts() {
        try {
            altsFile.getParentFile().mkdirs();
            Files.write(altsFile.toPath(), f2638.toJson(f2637.toArray(new C3[0])).getBytes(StandardCharsets.UTF_8));
            return true;
        } catch (IOException var1) {
            var1.printStackTrace();
            return false;
        }
    }

    public static void saveAltsNow() {
        C123.saveAltsNow();
    }

    public void login(C62 par0, C62 par1) {
        String var3;
        String var4;
        if (par0.getText().contains(":")) {
            String[] var5 = par0.getText().split(":");
            var3 = var5[0];
            var4 = var5[1];
        } else {
            var3 = par0.getText();
            var4 = par1.getText();
        }

        boolean var6 = C3.currentLoginMethod == C3.AltType.MICROSOFT;
        if (!var3.isEmpty() || !var4.isEmpty()) {
            this.loginWithString(var3, var4, false);
        }
    }

    public void microsoftLoginAsync(String par0, String par1) {
        this.microsoftLoginAsync(null, par0, par1);
    }

    public void microsoftLoginAsync(C3 par0, String par1, String par2) {
        C435.post(C134.INFO, "Alt Manager", "Opening browser to complete Microsoft authentication...", 12.0F);
        if (par0 == null) {
            par0 = new C3(par1, par2);
        }

        C3 var4 = par0;
        C93.runAsync(() -> {
            CompletableFuture var1 = new CompletableFuture();
            C19.getRefreshToken(par2x -> {
                if (par2x != null) {
                    C19.LoginData var3 = C19.login(par2x);
                    if (var3 != null && var3.isGood()) {
                        var4.refreshToken = var3.newRefreshToken;
                    }

                    var1.complete(new Session(var3.username, var3.uuid, var3.mcToken, "microsoft"));
                } else {
                    var1.complete(null);
                }
            });
            Session var2 = (Session)var1.join();
            if (var2 != null) {
                mc.session = var2;
                var4.uuid = var2.getPlayerID();
                var4.altType = C3.AltType.MICROSOFT;
                var4.username = var2.getUsername();
                if (var2.getUsername() == null) {
                    C435.post(C134.WARNING, "Alt Manager", "Please set an username on your Minecraft account!", 12.0F);
                }

                C3.stage = 2;
                var4.altState = C3.AltState.LOGIN_SUCCESS;
                getAlts().add(var4);
                saveAltsNow();
                C361.INSTANCE.getAltManager().currentSessionAlt = var4;
                C361.INSTANCE.getAltManager().getAltPanel().refreshAlts();
            } else {
                C3.stage = 1;
                var4.altState = C3.AltState.LOGIN_FAIL;
            }
        });
    }

    public void loginWithString(String par0, String par1, boolean par2) {
        for (C3 var5 : f2637) {
            if (var5.email.equals(par0) && var5.password.equals(par1)) {
                C3.stage = 0;
                var5.loginAsync(par2);
                return;
            }
        }

        C3 var6 = new C3(par0, par1);
        f2637.add(var6);
        C3.stage = 0;
        var6.loginAsync(par2);
    }

    public void getHead(C3 par0) {
        if (par0.uuid != null && par0.head == null && !par0.headTexture && par0.headTries <= 5) {
            C93.runAsync(() -> {
                par0.headTries++;

                try {
                    BufferedImage var1 = ImageIO.read(new URL("https://visage.surgeplay.com/bust/160/" + par0.uuid));
                    par0.headTexture = true;
                    mc.addScheduledTask(() -> {
                        DynamicTexture var2x = new DynamicTexture(var1);
                        par0.head = mc.getTextureManager().getDynamicTextureLocation("HEAD-" + par0.uuid, var2x);
                    });
                } catch (IOException var2) {
                    par0.headTexture = false;
                }
            });
        }
    }

    public static List<C3> getAlts() {
        return f2637;
    }
}
