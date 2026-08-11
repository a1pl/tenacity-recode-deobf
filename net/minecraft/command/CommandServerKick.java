package net.minecraft.command;

import java.util.List;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;

public class CommandServerKick extends CommandBase {
    @Override
    public String getCommandName() {
        return "kick";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 3;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.kick.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length > 0 && par1[0].length() > 1) {
            EntityPlayerMP var3 = MinecraftServer.getServer().getConfigurationManager().getPlayerByUsername(par1[0]);
            String var4 = "Kicked by an operator.";
            boolean var5 = false;
            if (var3 == null) {
                throw new PlayerNotFoundException();
            }

            if (par1.length >= 2) {
                var4 = getChatComponentFromNthArg(par0, par1, 1).getUnformattedText();
                var5 = true;
            }

            var3.playerNetServerHandler.kickPlayerFromServer(var4);
            if (var5) {
                notifyOperators(par0, this, "commands.kick.success.reason", var3.getName(), var4);
            } else {
                notifyOperators(par0, this, "commands.kick.success", var3.getName());
            }
        } else {
            throw new WrongUsageException("commands.kick.usage");
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length >= 1
            ? getListOfStringsMatchingLastWord(par1, MinecraftServer.getServer().getAllUsernames())
            : null;
    }
}
