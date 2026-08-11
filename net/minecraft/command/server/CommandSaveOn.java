package net.minecraft.command.server;

import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.WorldServer;

public class CommandSaveOn extends CommandBase {
    @Override
    public String getCommandName() {
        return "save-on";
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.save-on.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        MinecraftServer var3 = MinecraftServer.getServer();
        boolean var4 = false;

        for (int var5 = 0; var5 < var3.worldServers.length; var5++) {
            if (var3.worldServers[var5] != null) {
                WorldServer var6 = var3.worldServers[var5];
                if (var6.disableLevelSaving) {
                    var6.disableLevelSaving = false;
                    var4 = true;
                }
            }
        }

        if (var4) {
            notifyOperators(par0, this, "commands.save.enabled");
        } else {
            throw new CommandException("commands.save-on.alreadyOn");
        }
    }
}
