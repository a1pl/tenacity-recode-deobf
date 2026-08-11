package net.minecraft.command;

import net.minecraft.server.MinecraftServer;

public class CommandSetPlayerTimeout extends CommandBase {
    @Override
    public String getCommandName() {
        return "setidletimeout";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 3;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.setidletimeout.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length != 1) {
            throw new WrongUsageException("commands.setidletimeout.usage");
        }

        int var3 = parseInt(par1[0], 0);
        MinecraftServer.getServer().setPlayerIdleTimeout(var3);
        notifyOperators(par0, this, "commands.setidletimeout.success", var3);
    }
}
