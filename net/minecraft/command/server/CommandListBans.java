package net.minecraft.command.server;

import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;

public class CommandListBans extends CommandBase {
    @Override
    public String getCommandName() {
        return "banlist";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 3;
    }

    @Override
    public boolean canCommandSenderUseCommand(ICommandSender par0) {
        return (
                MinecraftServer.getServer().getConfigurationManager().getBannedIPs().isLanServer()
                    || MinecraftServer.getServer().getConfigurationManager().getBannedPlayers().isLanServer()
            )
            && super.canCommandSenderUseCommand(par0);
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.banlist.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length >= 1 && par1[0].equalsIgnoreCase("ips")) {
            par0.addChatMessage(
                new ChatComponentTranslation(
                    "commands.banlist.ips",
                    MinecraftServer.getServer().getConfigurationManager().getBannedIPs().getKeys().length
                )
            );
            par0.addChatMessage(
                new ChatComponentText(
                    joinNiceString(MinecraftServer.getServer().getConfigurationManager().getBannedIPs().getKeys())
                )
            );
        } else {
            par0.addChatMessage(
                new ChatComponentTranslation(
                    "commands.banlist.players",
                    MinecraftServer.getServer().getConfigurationManager().getBannedPlayers().getKeys().length
                )
            );
            par0.addChatMessage(
                new ChatComponentText(
                    joinNiceString(MinecraftServer.getServer().getConfigurationManager().getBannedPlayers().getKeys())
                )
            );
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length == 1 ? getListOfStringsMatchingLastWord(par1, "players", "ips") : null;
    }
}
