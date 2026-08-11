package dev.tenacity;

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

public class C58 extends GuiScreen {
    private C393 f2490;
    public static boolean animatedOpen = false;
    private final List<C98> f2491 = new ArrayList() {
        {
            this.add(new C98("Singleplayer"));
            this.add(new C98("Multiplayer"));
            this.add(new C98("Alt Manager"));
            this.add(new C98("Settings"));
            this.add(new C98("Exit"));
        }
    };
    private final List<C58.TextButton> f2492 = new ArrayList() {
        {
            this.add(new C58.TextButton("Scripting"));
            this.add(new C58.TextButton("Discord"));
        }
    };
    private final ResourceLocation f2493 = new ResourceLocation("Tenacity/MainMenu/funny.png");
    private final ResourceLocation f2494 = new ResourceLocation("Tenacity/MainMenu/rect-test.png");
    private final ResourceLocation f2495 = new ResourceLocation("Tenacity/MainMenu/hover-circle.png");
    private static boolean f2496 = false;

    @Override
    public void initGui() {
        if (!f2496) {
            if (Util.getOSType() == Util.EnumOS.WINDOWS) {
                C361.INSTANCE.setDiscordRPC(new C145());
            }

            f2496 = true;
        }

        if (this.f2490 == null) {
            this.f2490 = new C393();
        }

        if (mc.gameSettings.guiScale != 2) {
            C361.prevGuiScale = mc.gameSettings.guiScale;
            C361.updateGuiScale = true;
            mc.gameSettings.guiScale = 2;
            mc.resize(mc.displayWidth - 1, mc.displayHeight);
            mc.resize(mc.displayWidth + 1, mc.displayHeight);
        }

        this.f2491.forEach(C98::initGui);
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        ScaledResolution var4 = new ScaledResolution(mc);
        this.width = var4.getScaledWidth();
        this.height = var4.getScaledHeight();
        C335.resetColor();
        C335.drawImage(this.f2493, 0.0F, 0.0F, this.width, this.height);
        this.f2490.render();
        float var5 = 277.0F;
        float var6 = 275.5F;
        C319.startBlur();
        C441.drawRound(
            this.width / 2.0F - var5 / 2.0F, this.height / 2.0F - var6 / 2.0F, var5, var6, 10.0F, Color.WHITE
        );
        C319.endBlur(40.0F, 2.0F);
        float var7 = 344.0F;
        float var8 = 340.5F;
        C261.startBlend();
        C335.color(-1);
        C335.drawImage(this.f2494, this.width / 2.0F - var7 / 2.0F, this.height / 2.0F - var8 / 2.0F, var7, var8);
        if (animatedOpen) {
        }

        GL11.glEnable(3042);
        C417.initStencilToWrite();
        C335.setAlphaLimit(13.0F);
        this.f2491.forEach(C98::drawOutline);
        C335.setAlphaLimit(0.0F);
        C417.readStencilBuffer(1);
        float var9 = 87.0F;
        float var10 = 70.0F;
        ResourceLocation var11 = new ResourceLocation("Tenacity/MainMenu/circle-funny.png");
        mc.getTextureManager().bindTexture(var11);
        C261.startBlend();
        C335.drawImage(var11, par0 - var9 / 2.0F, par1 - var10 / 2.0F, var9, var10);
        C417.uninitStencilBuffer();
        float var12 = 140.0F;
        float var13 = 25.0F;
        int var14 = 0;

        for (C98 var16 : this.f2491) {
            var16.x = this.width / 2.0F - var12 / 2.0F;
            var16.y = this.height / 2.0F - var13 / 2.0F - 25.0F + var14;
            var16.width = var12;
            var16.height = var13;
            var16.clickAction = () -> {
                switch (var16.text) {
                    case "Singleplayer":
                        mc.displayGuiScreen(new GuiSelectWorld(this));
                        break;
                    case "Multiplayer":
                        mc.displayGuiScreen(new GuiMultiplayer(this));
                        break;
                    case "Alt Manager":
                        mc.displayGuiScreen(C361.INSTANCE.getAltManager());
                        break;
                    case "Settings":
                        mc.displayGuiScreen(new GuiOptions(this, mc.gameSettings));
                        break;
                    case "Exit":
                        mc.shutdown();
                }
            };
            var16.drawScreen(par0, par1);
            var14 = (int)(var14 + (var13 + 5.0F));
        }

        float var23 = 0.0F;
        float var24 = (float)this.f2492.stream().mapToDouble(C58.TextButton::getWidth).sum();
        int var17 = this.f2492.size();
        var24 += tenacityFont16.getStringWidth(" | ") * (var17 - 1);
        int var18 = 0;

        for (C58.TextButton var20 : this.f2492) {
            var20.x = this.width / 2.0F - var24 / 2.0F + var23;
            var20.y = this.height / 2.0F + 120.0F;
            switch (var20.f2604) {
                case "Scripting":
                    var20.clickAction = () -> C253.openLink("https://scripting.tenacity.dev");
                    break;
                case "Discord":
                    var20.clickAction = () -> C253.openLink("https://discord.gg/BdgncPrMNU");
            }

            var20.addToEnd = var18 != var17 - 1;
            var20.drawScreen(par0, par1);
            var23 += var20.getWidth() + tenacityFont14.getStringWidth(" | ");
            var18++;
        }

        tenacityBoldFont80.drawCenteredString(
            "Tenacity", this.width / 2.0F, this.height / 2.0F - 110.0F, Color.WHITE.getRGB()
        );
        tenacityFont32.drawString(
            "5.12.6",
            this.width / 2.0F
                + tenacityBoldFont80.getStringWidth("Tenacity") / 2.0F
                - tenacityFont32.getStringWidth("5.12.6") / 2.0F,
            this.height / 2.0F - 113.0F,
            Color.WHITE.getRGB()
        );
        tenacityFont18.drawCenteredString(
            "by xootw and dotory", this.width / 2.0F, this.height / 2.0F - 68.0F, Color.WHITE.getRGB()
        );
    }

    @Override
    protected void mouseClicked(int par0, int par1, int par2) {
        C12.cracked = C381.getApiKey() == null;
        this.f2491.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
        this.f2492.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
    }

    @Override
    public void onGuiClosed() {
        if (C361.updateGuiScale) {
            mc.gameSettings.guiScale = C361.prevGuiScale;
            C361.updateGuiScale = false;
        }
    }

    private static class TextButton implements C294 {
        public float x;
        public float y;
        private final float f2602;
        private final float f2603;
        public Runnable clickAction;
        private final String f2604;
        private final C148 f2605 = new C326(150, 1.0);
        public boolean addToEnd;

        public TextButton(String par0) {
            this.f2604 = par0;
            this.f2602 = tenacityFont16.getStringWidth(par0);
            this.f2603 = tenacityFont16.getHeight();
        }

        @Override
        public void initGui() {
        }

        @Override
        public void keyTyped(char par0, int par1) {
        }

        @Override
        public void drawScreen(int par0, int par1) {
            boolean var3 = C427.isHovering(this.x, this.y, this.f2602, this.f2603, par0, par1);
            this.f2605.setDirection(var3 ? C155.FORWARDS : C155.BACKWARDS);
            tenacityFont16.drawString(
                this.f2604,
                this.x,
                this.y - this.f2603 / 2.0F * this.f2605.getOutput().floatValue(),
                Color.WHITE.getRGB()
            );
            if (this.addToEnd) {
                tenacityFont16.drawString(" | ", this.x + this.f2602, this.y, Color.WHITE.getRGB());
            }
        }

        @Override
        public void mouseClicked(int par0, int par1, int par2) {
            boolean var4 = C427.isHovering(this.x, this.y, this.f2602, this.f2603, par0, par1);
            if (var4 && par2 == 0) {
                this.clickAction.run();
            }
        }

        @Override
        public void mouseReleased(int par0, int par1, int par2) {
        }

        public float getWidth() {
            return this.f2602;
        }

        public float getHeight() {
            return this.f2603;
        }
    }
}
