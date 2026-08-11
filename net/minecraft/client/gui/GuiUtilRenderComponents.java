package net.minecraft.client.gui;

import dev.tenacity.utils.font.AbstractFontRenderer;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class GuiUtilRenderComponents {
    public static String func_178909_a(String par0, boolean par1) {
        return !par1 && !Minecraft.getMinecraft().gameSettings.chatColours
            ? EnumChatFormatting.getTextWithoutFormattingCodes(par0)
            : par0;
    }

    public static List<IChatComponent> splitText(IChatComponent par0, int par1, AbstractFontRenderer par2, boolean par3, boolean par4) {
        int var5 = 0;
        ChatComponentText var6 = new ChatComponentText("");
        ArrayList var7 = Lists.newArrayList();
        ArrayList var8 = Lists.newArrayList(par0);

        for (int var9 = 0; var9 < var8.size(); var9++) {
            IChatComponent var10 = (IChatComponent)var8.get(var9);
            String var11 = var10.getUnformattedTextForChat();
            boolean var12 = false;
            if (var11.contains("\n")) {
                int var13 = var11.indexOf(10);
                String var14 = var11.substring(var13 + 1);
                var11 = var11.substring(0, var13 + 1);
                ChatComponentText var15 = new ChatComponentText(var14);
                var15.setChatStyle(var10.getChatStyle().createShallowCopy());
                var8.add(var9 + 1, var15);
                var12 = true;
            }

            String var21 = func_178909_a(var10.getChatStyle().getFormattingCode() + var11, par4);
            String var22 = var21.endsWith("\n") ? var21.substring(0, var21.length() - 1) : var21;
            int var23 = (int)par2.getStringWidth(var22);
            ChatComponentText var16 = new ChatComponentText(var22);
            var16.setChatStyle(var10.getChatStyle().createShallowCopy());
            if (var5 + var23 > par1) {
                String var17 = par2.trimStringToWidth(var21, par1 - var5, false);
                String var18 = var17.length() < var21.length() ? var21.substring(var17.length()) : null;
                if (var18 != null) {
                    int var19 = var17.lastIndexOf(" ");
                    if (var19 >= 0 && par2.getStringWidth(var21.substring(0, var19)) > 0.0F) {
                        var17 = var21.substring(0, var19);
                        if (par3) {
                            var19++;
                        }

                        var18 = var21.substring(var19);
                    } else if (var5 > 0 && !var21.contains(" ")) {
                        var17 = "";
                        var18 = var21;
                    }

                    var18 = IFontRenderer.getFormatFromString(var17) + var18;
                    ChatComponentText var20 = new ChatComponentText(var18);
                    var20.setChatStyle(var10.getChatStyle().createShallowCopy());
                    var8.add(var9 + 1, var20);
                }

                var23 = (int)par2.getStringWidth(var17);
                var16 = new ChatComponentText(var17);
                var16.setChatStyle(var10.getChatStyle().createShallowCopy());
                var12 = true;
            }

            if (var5 + var23 <= par1) {
                var5 += var23;
                var6.appendSibling(var16);
            } else {
                var12 = true;
            }

            if (var12) {
                var7.add(var6);
                var5 = 0;
                var6 = new ChatComponentText("");
            }
        }

        var7.add(var6);
        return var7;
    }
}
