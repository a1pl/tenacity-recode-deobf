package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.util.List;
import java.util.Random;
import net.minecraft.client.audio.MusicTicker;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.Charsets;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GuiWinGame extends GuiScreen {
    private static final Logger logger = LogManager.getLogger();
    private static final ResourceLocation MINECRAFT_LOGO = new ResourceLocation("textures/gui/title/minecraft.png");
    private static final ResourceLocation VIGNETTE_TEXTURE = new ResourceLocation("textures/misc/vignette.png");
    private int field_146581_h;
    private List<String> field_146582_i;
    private int field_146579_r;
    private float field_146578_s = 0.5F;

    @Override
    public void updateScreen() {
        MusicTicker var1 = this.mc2.getMusicTicker();
        SoundHandler var2 = this.mc2.getSoundHandler();
        if (this.field_146581_h == 0) {
            var1.func_181557_a();
            var1.func_181558_a(MusicTicker.MusicType.CREDITS);
            var2.resumeSounds();
        }

        var2.update();
        this.field_146581_h++;
        float var3 = (this.field_146579_r + this.height + this.height + 24) / this.field_146578_s;
        if (this.field_146581_h > var3) {
            this.sendRespawnPacket();
        }
    }

    @Override
    protected void keyTyped(char par0, int par1) throws IOException {
        if (par1 == 1) {
            this.sendRespawnPacket();
        }
    }

    private void sendRespawnPacket() {
        this.mc2
            .thePlayer
            .sendQueue
            .addToSendQueue(new C16PacketClientStatus(C16PacketClientStatus.EnumState.PERFORM_RESPAWN));
        this.mc2.displayGuiScreen((GuiScreen)null);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return true;
    }

    @Override
    public void initGui() {
        if (this.field_146582_i == null) {
            this.field_146582_i = Lists.newArrayList();

            try {
                String var1 = "";
                String var2 = ""
                    + EnumChatFormatting.WHITE
                    + EnumChatFormatting.OBFUSCATED
                    + EnumChatFormatting.GREEN
                    + EnumChatFormatting.AQUA;
                short var3 = 274;
                InputStream var4 = this.mc2
                    .getResourceManager()
                    .getResource(new ResourceLocation("texts/end.txt"))
                    .getInputStream();
                BufferedReader var5 = new BufferedReader(new InputStreamReader(var4, Charsets.UTF_8));
                Random var6 = new Random(8124371L);

                while ((var1 = var5.readLine()) != null) {
                    var1 = var1.replaceAll("PLAYERNAME", this.mc2.getSession().getUsername());

                    while (var1.contains(var2)) {
                        int var9 = var1.indexOf(var2);
                        Serializable var7 = var1.substring(0, var9);
                        String var8 = var1.substring(var9 + var2.length());
                        var1 = var7
                            + EnumChatFormatting.WHITE
                            + EnumChatFormatting.OBFUSCATED
                            + "XXXXXXXX".substring(0, var6.nextInt(4) + 3)
                            + var8;
                    }

                    this.field_146582_i.addAll(this.mc2.fontRendererObj.listFormattedStringToWidth(var1, var3));
                    this.field_146582_i.add("");
                }

                var4.close();

                for (int var18 = 0; var18 < 8; var18++) {
                    this.field_146582_i.add("");
                }

                var4 = this.mc2
                    .getResourceManager()
                    .getResource(new ResourceLocation("texts/credits.txt"))
                    .getInputStream();
                var5 = new BufferedReader(new InputStreamReader(var4, Charsets.UTF_8));

                while ((var1 = var5.readLine()) != null) {
                    var1 = var1.replaceAll("PLAYERNAME", this.mc2.getSession().getUsername());
                    var1 = var1.replaceAll("\t", "    ");
                    this.field_146582_i.addAll(this.mc2.fontRendererObj.listFormattedStringToWidth(var1, var3));
                    this.field_146582_i.add("");
                }

                var4.close();
                this.field_146579_r = this.field_146582_i.size() * 12;
            } catch (Exception var10) {
                logger.error("Couldn't load credits", var10);
            }
        }
    }

    private void drawWinGameScreen(int par0, int par1, float par2) {
        Tessellator var4 = Tessellator.getInstance();
        WorldRenderer var5 = var4.getWorldRenderer();
        this.mc2.getTextureManager().bindTexture(Gui.optionsBackground);
        var5.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
        int var6 = this.width;
        float var7 = 0.0F - (this.field_146581_h + par2) * 0.5F * this.field_146578_s;
        float var8 = this.height - (this.field_146581_h + par2) * 0.5F * this.field_146578_s;
        float var9 = 0.015625F;
        float var10 = (this.field_146581_h + par2 - 0.0F) * 0.02F;
        float var11 = (this.field_146579_r + this.height + this.height + 24) / this.field_146578_s;
        float var12 = (var11 - 20.0F - (this.field_146581_h + par2)) * 0.005F;
        if (var12 < var10) {
            var10 = var12;
        }

        if (var10 > 1.0F) {
            var10 = 1.0F;
        }

        var10 *= var10;
        var10 = var10 * 96.0F / 255.0F;
        var5.pos(0.0, this.height, zLevel).tex(0.0, var7 * var9).color(var10, var10, var10, 1.0F).endVertex();
        var5.pos(var6, this.height, zLevel).tex(var6 * var9, var7 * var9).color(var10, var10, var10, 1.0F).endVertex();
        var5.pos(var6, 0.0, zLevel).tex(var6 * var9, var8 * var9).color(var10, var10, var10, 1.0F).endVertex();
        var5.pos(0.0, 0.0, zLevel).tex(0.0, var8 * var9).color(var10, var10, var10, 1.0F).endVertex();
        var4.draw();
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.drawWinGameScreen(par0, par1, par2);
        Tessellator var4 = Tessellator.getInstance();
        WorldRenderer var5 = var4.getWorldRenderer();
        short var6 = 274;
        int var7 = this.width / 2 - var6 / 2;
        int var8 = this.height + 50;
        float var9 = -(this.field_146581_h + par2) * this.field_146578_s;
        GlStateManager.pushMatrix();
        GlStateManager.translate(0.0F, var9, 0.0F);
        this.mc2.getTextureManager().bindTexture(MINECRAFT_LOGO);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        this.drawTexturedModalRect(var7, var8, 0, 0, 155, 44);
        this.drawTexturedModalRect(var7 + 155, var8, 0, 45, 155, 44);
        int var10 = var8 + 200;

        for (int var11 = 0; var11 < this.field_146582_i.size(); var11++) {
            if (var11 == this.field_146582_i.size() - 1) {
                float var12 = var10 + var9 - (this.height / 2 - 6);
                if (var12 < 0.0F) {
                    GlStateManager.translate(0.0F, -var12, 0.0F);
                }
            }

            if (var10 + var9 + 12.0F + 8.0F > 0.0F && var10 + var9 < this.height) {
                String var14 = this.field_146582_i.get(var11);
                if (var14.startsWith("[C]")) {
                    this.fontRendererObj
                        .drawStringWithShadow(
                            var14.substring(3),
                            var7 + (var6 - this.fontRendererObj.getStringWidth(var14.substring(3))) / 2.0F,
                            var10,
                            16777215
                        );
                } else {
                    this.fontRendererObj.fontRandom.setSeed(var11 * 4238972211L + this.field_146581_h / 4);
                    this.fontRendererObj.drawStringWithShadow(var14, var7, var10, 16777215);
                }
            }

            var10 += 12;
        }

        GlStateManager.popMatrix();
        this.mc2.getTextureManager().bindTexture(VIGNETTE_TEXTURE);
        GlStateManager.enableBlend();
        GlStateManager.blendFunc(0, 769);
        int var13 = this.width;
        int var15 = this.height;
        var5.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
        var5.pos(0.0, var15, zLevel).tex(0.0, 1.0).color(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
        var5.pos(var13, var15, zLevel).tex(1.0, 1.0).color(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
        var5.pos(var13, 0.0, zLevel).tex(1.0, 0.0).color(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
        var5.pos(0.0, 0.0, zLevel).tex(0.0, 0.0).color(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
        var4.draw();
        GlStateManager.disableBlend();
        super.drawScreen(par0, par1, par2);
    }
}
