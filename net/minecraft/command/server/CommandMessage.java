package net.minecraft.command.server;

import java.util.Arrays;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.PlayerNotFoundException;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class CommandMessage extends CommandBase {
    @Override
    public List<String> getCommandAliases() {
        return Arrays.asList("w", "msg");
    }

    @Override
    public String getCommandName() {
        return "tell";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.message.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 2) {
            throw new WrongUsageException("commands.message.usage");
        }

        EntityPlayerMP var3 = getPlayer(par0, par1[0]);
        if (var3 == par0) {
            throw new PlayerNotFoundException("commands.message.sameTarget");
        }

        IChatComponent var4 = getChatComponentFromNthArg(par0, par1, 1, !(par0 instanceof EntityPlayer));
        ChatComponentTranslation var5 = new ChatComponentTranslation(
            "commands.message.display.incoming", par0.getDisplayName(), var4.createCopy()
        );
        ChatComponentTranslation var6 = new ChatComponentTranslation(
            "commands.message.display.outgoing", var3.getDisplayName(), var4.createCopy()
        );
        var5.getChatStyle().setColor(EnumChatFormatting.GRAY).setItalic(true);
        var6.getChatStyle().setColor(EnumChatFormatting.GRAY).setItalic(true);
        var3.addChatMessage(var5);
        par0.addChatMessage(var6);
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return getListOfStringsMatchingLastWord(par1, MinecraftServer.getServer().getAllUsernames());
    }

    @Override
    public boolean isUsernameIndex(String[] par0, int par1) {
        return par1 == 0;
    }
}
