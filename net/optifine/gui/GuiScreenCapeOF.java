package net.optifine.gui;

import com.mojang.authlib.exceptions.InvalidCredentialsException;
import java.math.BigInteger;
import java.net.URI;
import java.util.Random;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.resources.I18n;
import net.minecraft.src.Config;
import net.optifine.Lang;

public class GuiScreenCapeOF extends GuiScreenOF {
    private final GuiScreen parentScreen;
    private String title;
    private String message;
    private long messageHideTimeMs;
    private String linkUrl;
    private GuiButtonOF buttonCopyLink;
    private IFontRenderer fontRenderer = Config.getMinecraft().fontRendererObj;

    public GuiScreenCapeOF(GuiScreen par0) {
        this.parentScreen = par0;
    }

    @Override
    public void initGui() {
        int var1 = 0;
        this.title = I18n.format("of.options.capeOF.title");
        var1 += 2;
        this.buttonList
            .add(
                new GuiButtonOF(
                    210,
                    this.width / 2 - 155,
                    this.height / 6 + 24 * (var1 >> 1),
                    150,
                    20,
                    I18n.format("of.options.capeOF.openEditor")
                )
            );
        this.buttonList
            .add(
                new GuiButtonOF(
                    220,
                    this.width / 2 - 155 + 160,
                    this.height / 6 + 24 * (var1 >> 1),
                    150,
                    20,
                    I18n.format("of.options.capeOF.reloadCape")
                )
            );
        var1 += 6;
        this.buttonCopyLink = new GuiButtonOF(
            230,
            this.width / 2 - 100,
            this.height / 6 + 24 * (var1 >> 1),
            200,
            20,
            I18n.format("of.options.capeOF.copyEditorLink")
        );
        this.buttonCopyLink.visible = this.linkUrl != null;
        this.buttonList.add(this.buttonCopyLink);
        var1 += 4;
        this.buttonList
            .add(
                new GuiButtonOF(200, this.width / 2 - 100, this.height / 6 + 24 * (var1 >> 1), I18n.format("gui.done"))
            );
    }

    @Override
    protected void actionPerformed(GuiButton par0) {
        if (par0.enabled) {
            if (par0.id == 200) {
                this.mc2.displayGuiScreen(this.parentScreen);
            }

            if (par0.id == 210) {
                try {
                    String var2 = this.mc2.getSession().getProfile().getName();
                    String var3 = this.mc2.getSession().getProfile().getId().toString().replace("-", "");
                    String var4 = this.mc2.getSession().getToken();
                    Random var5 = new Random();
                    Random var6 = new Random(System.identityHashCode(new Object()));
                    BigInteger var7 = new BigInteger(128, var5);
                    BigInteger var8 = new BigInteger(128, var6);
                    BigInteger var9 = var7.xor(var8);
                    String var10 = var9.toString(16);
                    this.mc2.getSessionService().joinServer(this.mc2.getSession().getProfile(), var4, var10);
                    String var11 = "https://optifine.net/capeChange?u=" + var3 + "&n=" + var2 + "&s=" + var10;
                    boolean var12 = Config.openWebLink(new URI(var11));
                    if (var12) {
                        this.showMessage(Lang.get("of.message.capeOF.openEditor"), 10000L);
                    } else {
                        this.showMessage(Lang.get("of.message.capeOF.openEditorError"), 10000L);
                        this.setLinkUrl(var11);
                    }
                } catch (InvalidCredentialsException var13) {
                    Config.showGuiMessage(
                        I18n.format("of.message.capeOF.error1"),
                        I18n.format("of.message.capeOF.error2", var13.getMessage())
                    );
                    Config.warn("Mojang authentication failed");
                    Config.warn(var13.getClass().getName() + ": " + var13.getMessage());
                } catch (Exception var14) {
                    Config.warn("Error opening OptiFine cape link");
                    Config.warn(var14.getClass().getName() + ": " + var14.getMessage());
                }
            }

            if (par0.id == 220) {
                this.showMessage(Lang.get("of.message.capeOF.reloadCape"), 15000L);
                if (this.mc2.thePlayer != null) {
                    long var15 = 15000L;
                    long var16 = System.currentTimeMillis() + var15;
                    this.mc2.thePlayer.setReloadCapeTimeMs(var16);
                }
            }

            if (par0.id == 230 && this.linkUrl != null) {
                setClipboardString(this.linkUrl);
            }
        }
    }

    private void showMessage(String par0, long par1) {
        this.message = par0;
        this.messageHideTimeMs = System.currentTimeMillis() + par1;
        this.setLinkUrl((String)null);
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRenderer, this.title, this.width / 2, 20, 16777215);
        if (this.message != null) {
            this.drawCenteredString(this.fontRenderer, this.message, this.width / 2, this.height / 6 + 60, 16777215);
            if (System.currentTimeMillis() > this.messageHideTimeMs) {
                this.message = null;
                this.setLinkUrl((String)null);
            }
        }

        super.drawScreen(par0, par1, par2);
    }

    public void setLinkUrl(String par0) {
        this.linkUrl = par0;
        this.buttonCopyLink.visible = par0 != null;
    }
}
