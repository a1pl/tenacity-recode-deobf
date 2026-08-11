package net.minecraft.client.gui;

import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.utils.render.GLUtil;
import dev.tenacity.module.impl.display.HUDMod;
import dev.tenacity.utils.font.AbstractFontRenderer;
import com.google.common.collect.Lists;
import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GuiNewChat extends Gui {
    private static final Logger logger = LogManager.getLogger();
    private final Minecraft mc;
    private final List<String> sentMessages = Lists.newArrayList();
    private final List<ChatLine> chatLines = Lists.newArrayList();
    private final List<ChatLine> drawnChatLines = Lists.newArrayList();
    public static int chatPos = 17;
    private int scrollPos;
    private boolean isScrolled;
    private double n;
    private double o;
    private double h;

    public GuiNewChat(Minecraft par0) {
        this.mc = par0;
    }

    public void renderChatBox() {
        ScaledResolution var1 = new ScaledResolution(this.mc);
        int var2 = this.mc.ingameGUI.getUpdateCounter();
        if (this.drawnChatLines.size() > 0) {
            AbstractFontRenderer var3 = this.getFont();
            if (this.mc.gameSettings.chatVisibility != EntityPlayer.EnumChatVisibility.HIDDEN) {
                int var4 = this.getLineCount();
                boolean var5 = false;
                int var6 = 0;
                int var7 = this.drawnChatLines.size();
                float var8 = this.mc.gameSettings.chatOpacity * 0.9F + 0.1F;
                if (var7 > 0) {
                    if (this.getChatOpen()) {
                        var5 = true;
                    }

                    float var9 = this.getChatScale();
                    int var10 = MathHelper.ceiling_float_int(this.getChatWidth() / var9);
                    GlStateManager.pushMatrix();
                    GlStateManager.translate(
                        2.0F,
                        var1.getScaledHeight() - 48
                            + (chatPos - 16.0F * GuiChat.openingAnimation.getOutput().floatValue()),
                        0.0F
                    );
                    GlStateManager.scale(var9, var9, 1.0F);
                    double var11 = 0.0;
                    double var13 = 0.0;
                    double var15 = 0.0;

                    for (int var17 = 0; var17 + this.scrollPos < this.drawnChatLines.size() && var17 < var4; var17++) {
                        ChatLine var18 = this.drawnChatLines.get(var17 + this.scrollPos);
                        if (var18 != null && (var2 - var18.getUpdatedCounter() < 200 || var5)) {
                            double var19 = (var2 - var18.getUpdatedCounter()) / 200.0;
                            var19 = 1.0 - var19;
                            var19 *= 10.0;
                            var19 = MathHelper.clamp_double(var19, 0.0, 1.0);
                            var19 *= var19;
                            int var21 = (int)(255.0 * var19);
                            if (var5) {
                                var21 = 255;
                            }

                            var21 = (int)(var21 * var8);
                            var6++;
                            if (var21 > 3) {
                                boolean var22 = false;
                                int var23 = -var17 * 9;
                                var11 += 9.0;
                                var13 = var10 + 4;
                                var15 = var23 - 9.0;
                            }
                        }
                    }

                    ScaledResolution var28 = new ScaledResolution(this.mc);
                    this.o = var13;
                    this.n = var11 / var9;
                    this.h = var28.getScaledHeight() + var15 * var9 - 33.0;
                    var6 = 0;

                    for (int var29 = 0; var29 + this.scrollPos < this.drawnChatLines.size() && var29 < var4; var29++) {
                        ChatLine var35 = this.drawnChatLines.get(var29 + this.scrollPos);
                        if (var35 != null) {
                            int var20 = var2 - var35.getUpdatedCounter();
                            if (var20 < 200 || var5) {
                                double var39 = var20 / 200.0;
                                var39 = 1.0 - var39;
                                var39 *= 10.0;
                                var39 = MathHelper.clamp_double(var39, 0.0, 1.0);
                                var39 *= var39;
                                int var46 = (int)(255.0 * var39);
                                if (var5) {
                                    var46 = 255;
                                }

                                var46 = (int)(var46 * var8);
                                var6++;
                                if (var46 > 3) {
                                    byte var24 = 0;
                                    int var25 = -var29 * 9;
                                    drawRect(
                                        var24,
                                        var25 - 9,
                                        var24 + var10 + 4,
                                        var25,
                                        ColorUtil.applyOpacity(Color.BLACK, Math.max(1.0F, var46 / 127.5F) - 1.0F).getRGB()
                                    );
                                    String var26 = var35.getChatComponent().getFormattedText();
                                }
                            }
                        }
                    }

                    if (var5) {
                        int var30 = var3.getHeight();
                        GlStateManager.translate(-3.0F, 0.0F, 0.0F);
                        int var36 = var7 * var30 + var7;
                        int var37 = var6 * var30 + var6;
                        int var44 = this.scrollPos * var37 / var7;
                        int var45 = var37 * var37 / var36;
                        if (var36 != var37) {
                            int var48 = var44 > 0 ? 170 : 96;
                            int var49 = this.isScrolled ? 13382451 : 3355562;
                            drawRect(0.0, -var44, 2.0, -var44 - var45, var49 + (var48 << 24));
                            drawRect(2.0, -var44, 1.0, -var44 - var45, 13421772 + (var48 << 24));
                        }
                    }

                    GlStateManager.popMatrix();
                }
            }
        }
    }

    public void drawChat(int par0) {
        AbstractFontRenderer var2 = this.getFont();
        if (this.mc.gameSettings.chatVisibility != EntityPlayer.EnumChatVisibility.HIDDEN) {
            int var3 = this.getLineCount();
            boolean var4 = false;
            int var5 = 0;
            int var6 = this.drawnChatLines.size();
            float var7 = this.mc.gameSettings.chatOpacity * 0.9F + 0.1F;
            if (var6 > 0) {
                if (this.getChatOpen()) {
                    var4 = true;
                }

                float var8 = this.getChatScale();
                int var9 = MathHelper.ceiling_float_int(this.getChatWidth() / var8);
                GlStateManager.pushMatrix();
                GlStateManager.translate(
                    2.0F, chatPos - 16.0F * GuiChat.openingAnimation.getOutput().floatValue(), 0.0F
                );
                GlStateManager.scale(var8, var8, 1.0F);
                double var10 = 0.0;
                double var12 = 0.0;
                double var14 = 0.0;

                for (int var16 = 0; var16 + this.scrollPos < this.drawnChatLines.size() && var16 < var3; var16++) {
                    ChatLine var17 = this.drawnChatLines.get(var16 + this.scrollPos);
                    if (var17 != null && (par0 - var17.getUpdatedCounter() < 200 || var4)) {
                        double var18 = (par0 - var17.getUpdatedCounter()) / 200.0;
                        var18 = 1.0 - var18;
                        var18 *= 10.0;
                        var18 = MathHelper.clamp_double(var18, 0.0, 1.0);
                        var18 *= var18;
                        int var20 = (int)(255.0 * var18);
                        if (var4) {
                            var20 = 255;
                        }

                        var20 = (int)(var20 * var7);
                        var5++;
                        if (var20 > 3) {
                            boolean var21 = false;
                            int var22 = -var16 * 9;
                            var10 += 9.0;
                            var12 = var9 + 4;
                            var14 = var22 - 9.0;
                        }
                    }
                }

                ScaledResolution var27 = new ScaledResolution(this.mc);
                this.o = var12;
                this.n = var10 / var8;
                this.h = var27.getScaledHeight() + var14 * var8 - 33.0;
                var5 = 0;

                for (int var28 = 0; var28 + this.scrollPos < this.drawnChatLines.size() && var28 < var3; var28++) {
                    ChatLine var34 = this.drawnChatLines.get(var28 + this.scrollPos);
                    if (var34 != null) {
                        int var19 = par0 - var34.getUpdatedCounter();
                        if (var19 < 200 || var4) {
                            double var38 = var19 / 200.0;
                            var38 = 1.0 - var38;
                            var38 *= 10.0;
                            var38 = MathHelper.clamp_double(var38, 0.0, 1.0);
                            var38 *= var38;
                            int var45 = (int)(255.0 * var38);
                            if (var4) {
                                var45 = 255;
                            }

                            var45 = (int)(var45 * var7);
                            var5++;
                            if (var45 > 3) {
                                byte var23 = 0;
                                int var24 = -var28 * 9;
                                GLUtil.startBlend();
                                drawRect(var23, var24 - 9, var23 + var9 + 4, var24, var45 / 2 << 24);
                                String var25 = var34.getChatComponent().getFormattedText();
                                GLUtil.startBlend();
                                var2.drawStringWithShadow(
                                    var25,
                                    var23,
                                    var24 - (HUDMod.customFont.isEnabled() ? 8.5F : 8.0F),
                                    16777215 + (var45 << 24)
                                );
                                GLUtil.endBlend();
                            }
                        }
                    }
                }

                if (var4) {
                    int var29 = var2.getHeight();
                    GlStateManager.translate(-3.0F, 0.0F, 0.0F);
                    int var35 = var6 * var29 + var6;
                    int var36 = var5 * var29 + var5;
                    int var43 = this.scrollPos * var36 / var6;
                    int var44 = var36 * var36 / var35;
                    if (var35 != var36) {
                        int var47 = var43 > 0 ? 170 : 96;
                        int var48 = this.isScrolled ? 13382451 : 3355562;
                        drawRect(0.0, -var43, 2.0, -var43 - var44, var48 + (var47 << 24));
                        drawRect(2.0, -var43, 1.0, -var43 - var44, 13421772 + (var47 << 24));
                    }
                }

                GlStateManager.popMatrix();
            }
        }
    }

    public void clearChatMessages() {
        this.drawnChatLines.clear();
        this.chatLines.clear();
        this.sentMessages.clear();
    }

    public void printChatMessage(IChatComponent par0) {
        this.printChatMessageWithOptionalDeletion(par0, 0);
    }

    public void printChatMessageWithOptionalDeletion(IChatComponent par0, int par1) {
        this.setChatLine(par0, par1, this.mc.ingameGUI.getUpdateCounter(), false);
        logger.info("[CHAT] " + par0.getUnformattedText());
    }

    private void setChatLine(IChatComponent par0, int par1, int par2, boolean par3) {
        if (par1 != 0) {
            this.deleteChatLine(par1);
        }

        int var5 = MathHelper.floor_float(this.getChatWidth() / this.getChatScale());
        List var6 = GuiUtilRenderComponents.splitText(par0, var5, this.getFont(), false, false);
        boolean var7 = this.getChatOpen();

        for (IChatComponent var9 : var6) {
            if (var7 && this.scrollPos > 0) {
                this.isScrolled = true;
                this.scroll(1);
            }

            this.drawnChatLines.add(0, new ChatLine(par2, var9, par1));
        }

        while (this.drawnChatLines.size() > 100) {
            this.drawnChatLines.remove(this.drawnChatLines.size() - 1);
        }

        if (!par3) {
            this.chatLines.add(0, new ChatLine(par2, par0, par1));

            while (this.chatLines.size() > 100) {
                this.chatLines.remove(this.chatLines.size() - 1);
            }
        }
    }

    public void refreshChat() {
        this.drawnChatLines.clear();
        this.resetScroll();

        for (int var1 = this.chatLines.size() - 1; var1 >= 0; var1--) {
            ChatLine var2 = this.chatLines.get(var1);
            this.setChatLine(var2.getChatComponent(), var2.getChatLineID(), var2.getUpdatedCounter(), true);
        }
    }

    public List<String> getSentMessages() {
        return this.sentMessages;
    }

    public void addToSentMessages(String par0) {
        if (this.sentMessages.isEmpty() || !this.sentMessages.get(this.sentMessages.size() - 1).equals(par0)) {
            this.sentMessages.add(par0);
        }
    }

    public void resetScroll() {
        this.scrollPos = 0;
        this.isScrolled = false;
    }

    public void scroll(int par0) {
        this.scrollPos += par0;
        int var2 = this.drawnChatLines.size();
        if (this.scrollPos > var2 - this.getLineCount()) {
            this.scrollPos = var2 - this.getLineCount();
        }

        if (this.scrollPos <= 0) {
            this.scrollPos = 0;
            this.isScrolled = false;
        }
    }

    public IChatComponent getChatComponent(int par0, int par1) {
        AbstractFontRenderer var3 = this.getFont();
        if (this.getChatOpen()) {
            ScaledResolution var4 = new ScaledResolution(this.mc);
            int var5 = var4.getScaleFactor();
            float var6 = this.getChatScale();
            int var7 = par0 / var5 - 3;
            int var8 = par1 / var5 - 47;
            var7 = MathHelper.floor_float(var7 / var6);
            var8 = MathHelper.floor_float(var8 / var6);
            if (var7 >= 0 && var8 >= 0) {
                int var9 = Math.min(this.getLineCount(), this.drawnChatLines.size());
                if (var7 <= MathHelper.floor_float(this.getChatWidth() / this.getChatScale()) && var8 < 9 * var9 + var9
                    )
                 {
                    int var10 = var8 / 9 + this.scrollPos;
                    if (var10 >= 0 && var10 < this.drawnChatLines.size()) {
                        ChatLine var11 = this.drawnChatLines.get(var10);
                        int var12 = 0;

                        for (IChatComponent var14 : var11.getChatComponent()) {
                            if (var14 instanceof ChatComponentText) {
                                var12 = (int)(
                                    var12
                                        + var3.getStringWidth(
                                            GuiUtilRenderComponents.func_178909_a(
                                                ((ChatComponentText)var14).getChatComponentText_TextValue(), false
                                            )
                                        )
                                );
                                if (var12 > var7) {
                                    return var14;
                                }
                            }
                        }
                    }
                }
            }
        }

        return null;
    }

    public boolean getChatOpen() {
        return this.mc.currentScreen instanceof GuiChat;
    }

    public void deleteChatLine(int par0) {
        Iterator var2 = this.drawnChatLines.iterator();

        while (var2.hasNext()) {
            ChatLine var3 = (ChatLine)var2.next();
            if (var3.getChatLineID() == par0) {
                var2.remove();
            }
        }

        var2 = this.chatLines.iterator();

        while (var2.hasNext()) {
            ChatLine var5 = (ChatLine)var2.next();
            if (var5.getChatLineID() == par0) {
                var2.remove();
                break;
            }
        }
    }

    public int getChatWidth() {
        return calculateChatboxWidth(this.mc.gameSettings.chatWidth);
    }

    public int getChatHeight() {
        return calculateChatboxHeight(
            this.getChatOpen() ? this.mc.gameSettings.chatHeightFocused : this.mc.gameSettings.chatHeightUnfocused
        );
    }

    public float getChatScale() {
        return this.mc.gameSettings.chatScale;
    }

    public static int calculateChatboxWidth(float par0) {
        short var1 = 320;
        byte var2 = 40;
        return MathHelper.floor_float(par0 * (var1 - var2) + var2);
    }

    public static int calculateChatboxHeight(float par0) {
        short var1 = 180;
        byte var2 = 20;
        return MathHelper.floor_float(par0 * (var1 - var2) + var2);
    }

    public int getLineCount() {
        return this.getChatHeight() / 9;
    }
}
