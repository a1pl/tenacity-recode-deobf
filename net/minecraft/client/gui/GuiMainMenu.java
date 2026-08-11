package net.minecraft.client.gui;

import dev.tenacity.Client;
import dev.tenacity.ui.mainmenu.CustomMainMenu;
import com.google.common.collect.Lists;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.demo.DemoWorldServer;
import net.minecraft.world.storage.ISaveFormat;
import net.minecraft.world.storage.WorldInfo;
import net.optifine.CustomPanorama;
import net.optifine.CustomPanoramaProperties;
import org.apache.commons.io.Charsets;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjglx.opengl.GLContext;
import org.lwjglx.util.glu.Project;

public class GuiMainMenu extends GuiScreen implements GuiYesNoCallback {
    private static final AtomicInteger field_175373_f = new AtomicInteger(0);
    private static final Logger logger = LogManager.getLogger();
    private static final Random RANDOM = new Random();
    private float updateCounter;
    private String splashText;
    private GuiButton buttonResetDemo;
    private int panoramaTimer;
    private DynamicTexture viewportTexture;
    private boolean field_175375_v = true;
    private final Object threadLock = new Object();
    private String openGLWarning1;
    private String openGLWarning2;
    private String openGLWarningLink;
    private static final ResourceLocation splashTexts = new ResourceLocation("texts/splashes.txt");
    private static final ResourceLocation minecraftTitleTextures = new ResourceLocation(
        "textures/gui/title/minecraft.png"
    );
    private static final ResourceLocation[] titlePanoramaPaths = new ResourceLocation[]{
        new ResourceLocation("textures/gui/title/background/panorama_0.png"),
        new ResourceLocation("textures/gui/title/background/panorama_1.png"),
        new ResourceLocation("textures/gui/title/background/panorama_2.png"),
        new ResourceLocation("textures/gui/title/background/panorama_3.png"),
        new ResourceLocation("textures/gui/title/background/panorama_4.png"),
        new ResourceLocation("textures/gui/title/background/panorama_5.png")
    };
    public static final String field_96138_a = "Please click "
        + EnumChatFormatting.UNDERLINE
        + "here"
        + EnumChatFormatting.RESET
        + " for more information.";
    private int field_92024_r;
    private int field_92023_s;
    private int field_92022_t;
    private int field_92021_u;
    private int field_92020_v;
    private int field_92019_w;
    private ResourceLocation backgroundTexture;
    private GuiScreen M;
    private GuiButton modButton;
    private GuiScreen modUpdateNotification;

    public GuiMainMenu() {
        this.openGLWarning2 = field_96138_a;
        boolean var1 = false;
        this.splashText = "missingno";
        BufferedReader var2 = null;

        try {
            ArrayList var3 = Lists.newArrayList();
            var2 = new BufferedReader(
                new InputStreamReader(
                    Minecraft.getMinecraft().getResourceManager().getResource(splashTexts).getInputStream(),
                    Charsets.UTF_8
                )
            );

            String var4;
            while ((var4 = var2.readLine()) != null) {
                var4 = var4.trim();
                if (!var4.isEmpty()) {
                    var3.add(var4);
                }
            }

            if (!var3.isEmpty()) {
                do {
                    this.splashText = (String)var3.get(RANDOM.nextInt(var3.size()));
                } while (this.splashText.hashCode() == 125780783);
            }
        } catch (IOException var13) {
        } finally {
            if (var2 != null) {
                try {
                    var2.close();
                } catch (IOException var12) {
                }
            }
        }

        this.updateCounter = RANDOM.nextFloat();
        this.openGLWarning1 = "";
        if (!GLContext.getCapabilities().OpenGL20 && !OpenGlHelper.areShadersSupported()) {
            this.openGLWarning1 = I18n.format("title.oldgl1");
            this.openGLWarning2 = I18n.format("title.oldgl2");
            this.openGLWarningLink = "https://help.mojang.com/customer/portal/articles/325948?ref=game";
        }
    }

    private boolean a() {
        return false;
    }

    @Override
    public void updateScreen() {
        this.panoramaTimer++;
        if (this.a()) {
            this.M.updateScreen();
        }
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    @Override
    protected void keyTyped(char par0, int par1) throws IOException {
    }

    @Override
    public void initGui() {
        mc.displayGuiScreen(new CustomMainMenu());
        this.viewportTexture = new DynamicTexture(256, 256);
        this.backgroundTexture = mc.getTextureManager().getDynamicTextureLocation("background", this.viewportTexture);
        Calendar var1 = Calendar.getInstance();
        var1.setTime(new Date());
        if (var1.get(2) + 1 == 12 && var1.get(5) == 24) {
            this.splashText = "Merry X-mas!";
        } else if (var1.get(2) + 1 == 1 && var1.get(5) == 1) {
            this.splashText = "Happy new year!";
        } else if (var1.get(2) + 1 == 10 && var1.get(5) == 31) {
            this.splashText = "OOoooOOOoooo! Spooky!";
        }

        byte var2 = 24;
        int var3 = this.height / 4 + 48;
        if (mc.isDemo()) {
            this.addDemoButtons(var3, 24);
        } else {
            this.addSingleplayerMultiplayerButtons(var3, 24);
        }

        this.buttonList
            .add(new GuiButton(0, this.width / 2 - 100, var3 + 72 + 12, 98, 20, I18n.format("menu.options")));
        this.buttonList.add(new GuiButton(4, this.width / 2 + 2, var3 + 72 + 12, 98, 20, I18n.format("menu.quit")));
        this.buttonList.add(new GuiButtonLanguage(5, this.width / 2 - 124, var3 + 72 + 12));
        synchronized (this.threadLock) {
            this.field_92023_s = (int)this.fontRendererObj.getStringWidth(this.openGLWarning1);
            this.field_92024_r = (int)this.fontRendererObj.getStringWidth(this.openGLWarning2);
            int var5 = Math.max(this.field_92023_s, this.field_92024_r);
            this.field_92022_t = (this.width - var5) / 2;
            this.field_92021_u = this.buttonList.get(0).yPosition - 24;
            this.field_92020_v = this.field_92022_t + var5;
            this.field_92019_w = this.field_92021_u + 24;
        }

        if (this.a()) {
            this.M.a(this.width, this.height);
            this.M.initGui();
        }
    }

    private void addSingleplayerMultiplayerButtons(int par0, int par1) {
        this.buttonList.add(new GuiButton(1, this.width / 2 - 100, par0, I18n.format("menu.singleplayer")));
        this.buttonList.add(new GuiButton(2, this.width / 2 - 100, par0 + par1 * 1, I18n.format("menu.multiplayer")));
        this.buttonList.add(new GuiButton(3, this.width / 2 - 100, par0 + par1 * 2, "high quality alt manager"));
    }

    private void addDemoButtons(int par0, int par1) {
        this.buttonList.add(new GuiButton(11, this.width / 2 - 100, par0, I18n.format("menu.playdemo")));
        this.buttonList
            .add(
                this.buttonResetDemo = new GuiButton(
                    12, this.width / 2 - 100, par0 + par1 * 1, I18n.format("menu.resetdemo")
                )
            );
        ISaveFormat var3 = mc.getSaveLoader();
        WorldInfo var4 = var3.getWorldInfo("Demo_World");
        if (var4 == null) {
            this.buttonResetDemo.enabled = false;
        }
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        if (par0.id == 0) {
            mc.displayGuiScreen(new GuiOptions(this, mc.gameSettings));
        }

        if (par0.id == 5) {
            mc.displayGuiScreen(new GuiLanguage(this, mc.gameSettings, mc.getLanguageManager()));
        }

        if (par0.id == 1) {
            mc.displayGuiScreen(new GuiSelectWorld(this));
        }

        if (par0.id == 2) {
            mc.displayGuiScreen(new GuiMultiplayer(this));
        }

        if (par0.id == 3) {
            mc.displayGuiScreen(Client.INSTANCE.getAltManager());
        }

        if (par0.id == 4) {
            mc.shutdown();
        }

        if (par0.id == 11) {
            mc.launchIntegratedServer("Demo_World", "Demo_World", DemoWorldServer.demoWorldSettings);
        }

        if (par0.id == 12) {
            ISaveFormat var2 = mc.getSaveLoader();
            WorldInfo var3 = var2.getWorldInfo("Demo_World");
            if (var3 != null) {
                GuiYesNo var4 = GuiSelectWorld.makeDeleteWorldYesNo(this, var3.getWorldName(), 12);
                mc.displayGuiScreen(var4);
            }
        }
    }

    @Override
    public void confirmClicked(boolean par0, int par1) {
        if (par0 && par1 == 12) {
            ISaveFormat var6 = mc.getSaveLoader();
            var6.flushCache();
            var6.deleteWorldDirectory("Demo_World");
            mc.displayGuiScreen(this);
        } else if (par1 == 13) {
            if (par0) {
                try {
                    Class var3 = Class.forName("java.tenacity.awt.Desktop");
                    Object var4 = var3.getMethod("getDesktop").invoke(null);
                    var3.getMethod("browse", URI.class).invoke(var4, new URI(this.openGLWarningLink));
                } catch (Throwable var5) {
                    logger.error("Couldn't open link", var5);
                }
            }

            mc.displayGuiScreen(this);
        }
    }

    private void drawPanorama(int par0, int par1, float par2) {
        Tessellator var4 = Tessellator.getInstance();
        WorldRenderer var5 = var4.getWorldRenderer();
        GlStateManager.matrixMode(5889);
        GlStateManager.pushMatrix();
        GlStateManager.loadIdentity();
        Project.gluPerspective(120.0F, 1.0F, 0.05F, 10.0F);
        GlStateManager.matrixMode(5888);
        GlStateManager.pushMatrix();
        GlStateManager.loadIdentity();
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.rotate(180.0F, 1.0F, 0.0F, 0.0F);
        GlStateManager.rotate(90.0F, 0.0F, 0.0F, 1.0F);
        GlStateManager.enableBlend();
        GlStateManager.disableAlpha();
        GlStateManager.disableCull();
        GlStateManager.depthMask(false);
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        byte var6 = 8;
        int var7 = 64;
        CustomPanoramaProperties var8 = CustomPanorama.getCustomPanoramaProperties();
        if (var8 != null) {
            var7 = var8.getBlur1();
        }

        for (int var9 = 0; var9 < var7; var9++) {
            GlStateManager.pushMatrix();
            float var10 = ((float)(var9 % var6) / var6 - 0.5F) / 64.0F;
            float var11 = ((float)(var9 / var6) / var6 - 0.5F) / 64.0F;
            float var12 = 0.0F;
            GlStateManager.translate(var10, var11, var12);
            GlStateManager.rotate(
                MathHelper.sin((this.panoramaTimer + par2) / 400.0F) * 25.0F + 20.0F, 1.0F, 0.0F, 0.0F
            );
            GlStateManager.rotate(-(this.panoramaTimer + par2) * 0.1F, 0.0F, 1.0F, 0.0F);

            for (int var13 = 0; var13 < 6; var13++) {
                GlStateManager.pushMatrix();
                if (var13 == 1) {
                    GlStateManager.rotate(90.0F, 0.0F, 1.0F, 0.0F);
                }

                if (var13 == 2) {
                    GlStateManager.rotate(180.0F, 0.0F, 1.0F, 0.0F);
                }

                if (var13 == 3) {
                    GlStateManager.rotate(-90.0F, 0.0F, 1.0F, 0.0F);
                }

                if (var13 == 4) {
                    GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
                }

                if (var13 == 5) {
                    GlStateManager.rotate(-90.0F, 1.0F, 0.0F, 0.0F);
                }

                ResourceLocation[] var14 = titlePanoramaPaths;
                if (var8 != null) {
                    var14 = var8.getPanoramaLocations();
                }

                mc.getTextureManager().bindTexture(var14[var13]);
                var5.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
                int var15 = 255 / (var9 + 1);
                float var16 = 0.0F;
                var5.pos(-1.0, -1.0, 1.0).tex(0.0, 0.0).color(255, 255, 255, var15).endVertex();
                var5.pos(1.0, -1.0, 1.0).tex(1.0, 0.0).color(255, 255, 255, var15).endVertex();
                var5.pos(1.0, 1.0, 1.0).tex(1.0, 1.0).color(255, 255, 255, var15).endVertex();
                var5.pos(-1.0, 1.0, 1.0).tex(0.0, 1.0).color(255, 255, 255, var15).endVertex();
                var4.draw();
                GlStateManager.popMatrix();
            }

            GlStateManager.popMatrix();
            GlStateManager.colorMask(true, true, true, false);
        }

        var5.setTranslation(0.0, 0.0, 0.0);
        GlStateManager.colorMask(true, true, true, true);
        GlStateManager.matrixMode(5889);
        GlStateManager.popMatrix();
        GlStateManager.matrixMode(5888);
        GlStateManager.popMatrix();
        GlStateManager.depthMask(true);
        GlStateManager.enableCull();
        GlStateManager.enableDepth();
    }

    private void rotateAndBlurSkybox(float par0) {
        mc.getTextureManager().bindTexture(this.backgroundTexture);
        GL11.glTexParameteri(3553, 10241, 9729);
        GL11.glTexParameteri(3553, 10240, 9729);
        GL11.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, 256, 256);
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.colorMask(true, true, true, false);
        Tessellator var2 = Tessellator.getInstance();
        WorldRenderer var3 = var2.getWorldRenderer();
        var3.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
        GlStateManager.disableAlpha();
        byte var4 = 3;
        int var5 = 3;
        CustomPanoramaProperties var6 = CustomPanorama.getCustomPanoramaProperties();
        if (var6 != null) {
            var5 = var6.getBlur2();
        }

        for (int var7 = 0; var7 < var5; var7++) {
            float var8 = 1.0F / (var7 + 1);
            int var9 = this.width;
            int var10 = this.height;
            float var11 = (var7 - var4 / 2) / 256.0F;
            var3.pos(var9, var10, zLevel).tex(0.0F + var11, 1.0).color(1.0F, 1.0F, 1.0F, var8).endVertex();
            var3.pos(var9, 0.0, zLevel).tex(1.0F + var11, 1.0).color(1.0F, 1.0F, 1.0F, var8).endVertex();
            var3.pos(0.0, 0.0, zLevel).tex(1.0F + var11, 0.0).color(1.0F, 1.0F, 1.0F, var8).endVertex();
            var3.pos(0.0, var10, zLevel).tex(0.0F + var11, 0.0).color(1.0F, 1.0F, 1.0F, var8).endVertex();
        }

        var2.draw();
        GlStateManager.enableAlpha();
        GlStateManager.colorMask(true, true, true, true);
    }

    private void renderSkybox(int par0, int par1, float par2) {
        mc.getFramebuffer().unbindFramebuffer();
        GlStateManager.viewport(0, 0, 256, 256);
        this.drawPanorama(par0, par1, par2);
        this.rotateAndBlurSkybox(par2);
        int var4 = 3;
        CustomPanoramaProperties var5 = CustomPanorama.getCustomPanoramaProperties();
        if (var5 != null) {
            var4 = var5.getBlur3();
        }

        for (int var6 = 0; var6 < var4; var6++) {
            this.rotateAndBlurSkybox(par2);
            this.rotateAndBlurSkybox(par2);
        }

        mc.getFramebuffer().bindFramebuffer(true);
        GlStateManager.viewport(0, 0, mc.displayWidth, mc.displayHeight);
        float var13 = this.width > this.height ? 120.0F / this.width : 120.0F / this.height;
        float var7 = this.height * var13 / 256.0F;
        float var8 = this.width * var13 / 256.0F;
        int var9 = this.width;
        int var10 = this.height;
        Tessellator var11 = Tessellator.getInstance();
        WorldRenderer var12 = var11.getWorldRenderer();
        var12.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
        var12.pos(0.0, var10, zLevel).tex(0.5F - var7, 0.5F + var8).color(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
        var12.pos(var9, var10, zLevel).tex(0.5F - var7, 0.5F - var8).color(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
        var12.pos(var9, 0.0, zLevel).tex(0.5F + var7, 0.5F - var8).color(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
        var12.pos(0.0, 0.0, zLevel).tex(0.5F + var7, 0.5F + var8).color(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
        var11.draw();
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        GlStateManager.disableAlpha();
        this.renderSkybox(par0, par1, par2);
        GlStateManager.enableAlpha();
        Tessellator var4 = Tessellator.getInstance();
        WorldRenderer var5 = var4.getWorldRenderer();
        short var6 = 274;
        int var7 = this.width / 2 - var6 / 2;
        byte var8 = 30;
        int var9 = -2130706433;
        int var10 = 16777215;
        int var11 = 0;
        int var12 = Integer.MIN_VALUE;
        CustomPanoramaProperties var13 = CustomPanorama.getCustomPanoramaProperties();
        if (var13 != null) {
            var9 = var13.getOverlay1Top();
            var10 = var13.getOverlay1Bottom();
            var11 = var13.getOverlay2Top();
            var12 = var13.getOverlay2Bottom();
        }

        if (var9 != 0 || var10 != 0) {
            drawGradientRect(0.0, 0.0, this.width, this.height, var9, var10);
        }

        if (var11 != 0 || var12 != 0) {
            drawGradientRect(0.0, 0.0, this.width, this.height, var11, var12);
        }

        mc.getTextureManager().bindTexture(minecraftTitleTextures);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        if (this.updateCounter < 1.0E-4) {
            this.drawTexturedModalRect(var7 + 0, var8 + 0, 0, 0, 99, 44);
            this.drawTexturedModalRect(var7 + 99, var8 + 0, 129, 0, 27, 44);
            this.drawTexturedModalRect(var7 + 99 + 26, var8 + 0, 126, 0, 3, 44);
            this.drawTexturedModalRect(var7 + 99 + 26 + 3, var8 + 0, 99, 0, 26, 44);
            this.drawTexturedModalRect(var7 + 155, var8 + 0, 0, 45, 155, 44);
        } else {
            this.drawTexturedModalRect(var7 + 0, var8 + 0, 0, 0, 155, 44);
            this.drawTexturedModalRect(var7 + 155, var8 + 0, 0, 45, 155, 44);
        }

        GlStateManager.pushMatrix();
        GlStateManager.translate(this.width / 2 + 90, 70.0F, 0.0F);
        GlStateManager.rotate(-20.0F, 0.0F, 0.0F, 1.0F);
        float var14 = 1.8F
            - MathHelper.abs(
                MathHelper.sin((float)(Minecraft.getSystemTime() % 1000L) / 1000.0F * (float) Math.PI * 2.0F) * 0.1F
            );
        var14 = var14 * 100.0F / (this.fontRendererObj.getStringWidth(this.splashText) + 32.0F);
        GlStateManager.scale(var14, var14, var14);
        this.drawCenteredString(this.fontRendererObj, this.splashText, 0, -8, -256);
        GlStateManager.popMatrix();
        String var15 = "Minecraft 1.8.9";
        if (mc.isDemo()) {
            var15 = var15 + " Demo";
        }

        this.drawString(this.fontRendererObj, var15, 2, this.height - 10, -1);
        String var16 = "Copyright Mojang AB. Do not distribute!";
        this.drawString(
            this.fontRendererObj,
            var16,
            (int)(this.width - this.fontRendererObj.getStringWidth(var16) - 2.0F),
            this.height - 10,
            -1
        );
        if (this.openGLWarning1 != null && this.openGLWarning1.length() > 0) {
            drawRect(
                this.field_92022_t - 2,
                this.field_92021_u - 2,
                this.field_92020_v + 2,
                this.field_92019_w - 1,
                1428160512
            );
            this.drawString(this.fontRendererObj, this.openGLWarning1, this.field_92022_t, this.field_92021_u, -1);
            this.drawString(
                this.fontRendererObj,
                this.openGLWarning2,
                (this.width - this.field_92024_r) / 2,
                this.buttonList.get(0).yPosition - 12,
                -1
            );
        }

        super.drawScreen(par0, par1, par2);
        if (this.a()) {
            this.M.drawScreen(par0, par1, par2);
        }

        if (this.modUpdateNotification != null) {
            this.modUpdateNotification.drawScreen(par0, par1, par2);
        }
    }

    @Override
    protected void mouseClicked(int par0, int par1, int par2) throws IOException {
        super.mouseClicked(par0, par1, par2);
        synchronized (this.threadLock) {
            if (this.openGLWarning1.length() > 0
                && par0 >= this.field_92022_t
                && par0 <= this.field_92020_v
                && par1 >= this.field_92021_u
                && par1 <= this.field_92019_w) {
                GuiConfirmOpenLink var5 = new GuiConfirmOpenLink(this, this.openGLWarningLink, 13, true);
                var5.disableSecurityWarning();
                mc.displayGuiScreen(var5);
            }
        }

        if (this.a()) {
            this.M.mouseClicked(par0, par1, par2);
        }
    }

    @Override
    public void onGuiClosed() {
        if (this.M != null) {
            this.M.onGuiClosed();
        }
    }
}
