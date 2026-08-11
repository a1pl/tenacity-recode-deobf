package net.minecraft.util;

import java.util.List;
import net.minecraft.command.CommandException;
import net.minecraft.command.EntityNotFoundException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.PlayerSelector;
import net.minecraft.entity.Entity;

public class ChatComponentProcessor {
    public static IChatComponent processComponent(ICommandSender par0, IChatComponent par1, Entity par2) throws CommandException {
        ChatComponentScore var3 = null;
        if (par1 instanceof ChatComponentScore) {
            ChatComponentScore var4 = (ChatComponentScore)par1;
            String var5 = var4.getName();
            if (PlayerSelector.hasArguments(var5)) {
                List var6 = PlayerSelector.matchEntities(par0, var5, Entity.class);
                if (var6.size() != 1) {
                    throw new EntityNotFoundException();
                }

                var5 = ((Entity)var6.get(0)).getName();
            }

            var3 = par2 != null && var5.equals("*")
                ? new ChatComponentScore(par2.getName(), var4.getObjective())
                : new ChatComponentScore(var5, var4.getObjective());
            var3.setValue(var4.getUnformattedTextForChat());
        } else if (par1 instanceof ChatComponentSelector) {
            String var8 = ((ChatComponentSelector)par1).getSelector();
            var3 = PlayerSelector.matchEntitiesToChatComponent(par0, var8);
            if (var3 == null) {
                var3 = new ChatComponentText("");
            }
        } else if (par1 instanceof ChatComponentText) {
            var3 = new ChatComponentText(((ChatComponentText)par1).getChatComponentText_TextValue());
        } else {
            if (!(par1 instanceof ChatComponentTranslation)) {
                return par1;
            }

            Object[] var9 = ((ChatComponentTranslation)par1).getFormatArgs();

            for (int var11 = 0; var11 < var9.length; var11++) {
                Object var13 = var9[var11];
                if (var13 instanceof IChatComponent) {
                    var9[var11] = processComponent(par0, (IChatComponent)var13, par2);
                }
            }

            var3 = new ChatComponentTranslation(((ChatComponentTranslation)par1).getKey(), var9);
        }

        ChatStyle var10 = par1.getChatStyle();
        if (var10 != null) {
            var3.setChatStyle(var10.createShallowCopy());
        }

        for (IChatComponent var14 : par1.getSiblings()) {
            var3.appendSibling(processComponent(par0, var14, par2));
        }

        return var3;
    }
}
