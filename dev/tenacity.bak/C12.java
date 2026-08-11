package dev.tenacity;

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

public class C12 extends C67 {
    private final List<C307> f58 = new ArrayList<>();
    public final List<C62> textFields = new ArrayList<>();
    C84 generator = new C84.Builder().withinRange(97, 122).build();
    public static boolean cracked = false;
    private boolean f59 = false;
    private final C148 f60 = new C326(250, 1.0);

    public C12() {
        this.setHeight(200.0F);
        this.f58.add(new C307("Login"));
        this.f58.add(new C307("Cookie"));
        this.f58.add(new C307("Gen Cracked"));
        this.textFields.add(new C62(tenacityFont20));
    }

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
        this.textFields.forEach(par2 -> par2.keyTyped(par0, par1));
    }

    @Override
    public void drawScreen(int par0, int par1) {
        super.drawScreen(par0, par1);
        this.setHeight(180.0F);
        tenacityBoldFont32.drawCenteredString(
            "Login", this.getX() + this.getWidth() / 2.0F, this.getY() + 3.0F, C132.applyOpacity(-1, 0.75F)
        );
        Color var3 = C132.applyOpacity(Color.WHITE, 0.0F);
        float var4 = 35.0F;
        C62 var5 = this.textFields.get(0);
        var5.setXPosition(this.getX() + var4 / 2.0F);
        var5.setYPosition(this.getY() + 34.0F);
        var5.setWidth(this.getWidth() - var4);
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
        float var7 = 90.0F;
        float var8 = 10.0F;
        float var9 = this.getX() + this.getWidth() / 2.0F - (this.f58.size() * var7 + 20.0F) / 2.0F;
        int var10 = 0;

        for (C307 var12 : this.f58) {
            var12.setBypass(true);
            var12.setColor(C132.tripleColor(55));
            var12.setAlpha(1.0F);
            var12.setX(var9 + var10);
            var12.setY(var6);
            var12.setWidth(var7);
            var12.setHeight(20.0F);
            var12.setFont(tenacityBoldFont22);
            var12.setClickAction(
                () -> {
                    switch (var12.getName()) {
                        case "Login":
                            String var4x = this.textFields.get(0).getText().trim();
                            if (var4x.isEmpty()) {
                                C435.post(C134.WARNING, "Token Login", "Please enter a token!", 3.0F);
                                return;
                            }

                            this.textFields.get(0).setText("");
                            C435.post(C134.INFO, "Token Login", "Logging in...", 3.0F);
                            C93.runAsync(() -> {
                                try {
                                    C19.LoginData var1 = C19.loginWithMinecraftToken(var4x);
                                    C3.AltType var2 = C3.AltType.TOKEN;
                                    String var3x = "mojang";
                                    if (var1 == null || !var1.isGood()) {
                                        var1 = C19.login(var4x);
                                        var2 = C3.AltType.MICROSOFT;
                                        var3x = "microsoft";
                                    }

                                    if (var1 == null || !var1.isGood()) {
                                        throw new IOException("Token is invalid or expired.");
                                    }

                                    mc.session = new Session(var1.username, var1.uuid, var1.mcToken, var3x);
                                    C3 var4xx = new C3(var1.username, "");
                                    var4xx.username = var1.username;
                                    var4xx.uuid = var1.uuid;
                                    var4xx.altState = C3.AltState.LOGIN_SUCCESS;
                                    var4xx.altType = var2;
                                    if (var2 == C3.AltType.TOKEN) {
                                        var4xx.mcToken = var1.mcToken;
                                    } else {
                                        var4xx.refreshToken = var1.newRefreshToken != null
                                            ? var1.newRefreshToken
                                            : var4x;
                                    }

                                    C420.getAlts().add(var4xx);
                                    C420.saveAltsNow();
                                    C361.INSTANCE.getAltManager().currentSessionAlt = var4xx;
                                    C361.INSTANCE.getAltManager().getAltPanel().refreshAlts();
                                    C3.stage = 2;
                                } catch (Exception var5x) {
                                    C3.stage = 1;
                                }
                            });
                            break;
                        case "Cookie":
                            C93.runAsync(
                                () -> {
                                    try {
                                        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                                    } catch (Exception var5x) {
                                    }

                                    JFileChooser var0 = new JFileChooser();
                                    var0.setDialogTitle("Select Microsoft Cookie File (.txt/.json)");
                                    var0.setFileFilter(new FileNameExtensionFilter("Cookie Files", "txt", "json"));
                                    int var1 = var0.showOpenDialog(null);
                                    if (var1 == 0) {
                                        File var2 = var0.getSelectedFile();
                                        C435.post(
                                            C134.INFO, "Cookie Login", "Logging in with selected cookies...", 3.0F
                                        );
                                        C19.LoginData var3x = C140.loginWithCookie(var2);
                                        if (var3x != null && var3x.isGood()) {
                                            mc.session = new Session(
                                                var3x.username, var3x.uuid, var3x.mcToken, "mojang"
                                            );
                                            C3 var4xx = new C3(var3x.username, "");
                                            var4xx.username = var3x.username;
                                            var4xx.uuid = var3x.uuid;
                                            var4xx.refreshToken = var3x.newRefreshToken;
                                            var4xx.altState = C3.AltState.LOGIN_SUCCESS;
                                            var4xx.altType = C3.AltType.COOKIE;
                                            C420.getAlts().add(var4xx);
                                            C420.saveAltsNow();
                                            C361.INSTANCE.getAltManager().currentSessionAlt = var4xx;
                                            C361.INSTANCE.getAltManager().getAltPanel().refreshAlts();
                                            C435.post(
                                                C134.SUCCESS, "Cookie Login", "Logged in as " + var3x.username, 3.0F
                                            );
                                        } else {
                                            C435.post(
                                                C134.DISABLE,
                                                "Cookie Login",
                                                "Failed to login. Cookies invalid or expired.",
                                                5.0F
                                            );
                                        }
                                    }
                                }
                            );
                            break;
                        case "Gen Cracked":
                            C361.INSTANCE
                                .getAltManager()
                                .getUtils()
                                .loginWithString(this.generator.generate(8), "", false);
                            C361.INSTANCE.getAltManager().getAltPanel().refreshAlts();
                    }
                }
            );
            var12.drawScreen(par0, par1);
            var10 = (int)(var10 + (var7 + var8));
        }

        float var16 = var6 + 35.0F;
        float var17 = 240.0F;
        float var13 = 35.0F;
        float var14 = this.getX() + this.getWidth() / 2.0F - var17 / 2.0F;
        this.f59 = C427.isHovering(var14 - 2.0F, var16 - 2.0F, var17 + 4.0F, var13 + 4.0F, par0, par1);
        this.f60.setDirection(this.f59 ? C155.FORWARDS : C155.BACKWARDS);
        mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/mc.png"));
        C441.drawRoundTextured(var14, var16, var17, var13, 5.0F, 1.0F);
        C441.drawRound(
            var14,
            var16,
            var17,
            var13,
            5.0F,
            C132.applyOpacity(Color.BLACK, 0.2F + 0.25F * this.f60.getOutput().floatValue())
        );
        tenacityBoldFont26.drawString("Microsoft Login", var14 + 10.0F, var16 + 4.0F, -1);
        tenacityFont16.drawString("Login to your migrated account", var14 + 10.0F, var16 + 23.0F, -1);
        float var15 = 22.0F;
        C335.drawMicrosoftLogo(var14 + var17 - (10.0F + var15), var16 + var13 / 2.0F - var15 / 2.0F, var15, 1.5F);
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        this.textFields.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
        this.f58.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
        if (this.f59 && par2 == 0) {
            C361.INSTANCE.getAltManager().getUtils().microsoftLoginAsync("", "");
            this.m57();
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }

    private void m57() {
        this.textFields.forEach(par0 -> par0.setText(""));
    }
}
