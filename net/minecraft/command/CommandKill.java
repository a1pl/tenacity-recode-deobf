package net.minecraft.command;

import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;

public class CommandKill extends CommandBase {
    @Override
    public String getCommandName() {
        return "kill";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.kill.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length == 0) {
            EntityPlayerMP var3 = getCommandSenderAsPlayer(par0);
            var3.onKillCommand();
            notifyOperators(par0, this, "commands.kill.successful", var3.getDisplayName());
        } else {
            Entity var4 = getEntity(par0, par1[0]);
            var4.onKillCommand();
            notifyOperators(par0, this, "commands.kill.successful", var4.getDisplayName());
        }
    }

    @Override
    public boolean isUsernameIndex(String[] par0, int par1) {
        return par1 == 0;
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length == 1
            ? getListOfStringsMatchingLastWord(par1, MinecraftServer.getServer().getAllUsernames())
            : null;
    }
}
