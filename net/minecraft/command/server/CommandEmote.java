package net.minecraft.command.server;

import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;

public class CommandEmote extends CommandBase {
    @Override
    public String getCommandName() {
        return "me";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.me.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length <= 0) {
            throw new WrongUsageException("commands.me.usage");
        }

        IChatComponent var3 = getChatComponentFromNthArg(par0, par1, 0, !(par0 instanceof EntityPlayer));
        MinecraftServer.getServer()
            .getConfigurationManager()
            .sendChatMsg(new ChatComponentTranslation("chat.type.emote", par0.getDisplayName(), var3));
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return getListOfStringsMatchingLastWord(par1, MinecraftServer.getServer().getAllUsernames());
    }
}
