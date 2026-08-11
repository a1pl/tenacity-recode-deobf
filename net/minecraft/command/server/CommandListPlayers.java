package net.minecraft.command.server;

import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandResultStats;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;

public class CommandListPlayers extends CommandBase {
    @Override
    public String getCommandName() {
        return "list";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.players.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        int var3 = MinecraftServer.getServer().getCurrentPlayerCount();
        par0.addChatMessage(
            new ChatComponentTranslation("commands.players.list", var3, MinecraftServer.getServer().getMaxPlayers())
        );
        par0.addChatMessage(
            new ChatComponentText(
                MinecraftServer.getServer()
                    .getConfigurationManager()
                    .func_181058_b(par1.length > 0 && "uuids".equalsIgnoreCase(par1[0]))
            )
        );
        par0.setCommandStat(CommandResultStats.Type.QUERY_RESULT, var3);
    }
}
