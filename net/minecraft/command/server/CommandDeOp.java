package net.minecraft.command.server;

import com.mojang.authlib.GameProfile;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;

public class CommandDeOp extends CommandBase {
    @Override
    public String getCommandName() {
        return "deop";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 3;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.deop.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length == 1 && par1[0].length() > 0) {
            MinecraftServer var3 = MinecraftServer.getServer();
            GameProfile var4 = var3.getConfigurationManager().getOppedPlayers().getGameProfileFromName(par1[0]);
            if (var4 == null) {
                throw new CommandException("commands.deop.failed", par1[0]);
            }

            var3.getConfigurationManager().removeOp(var4);
            notifyOperators(par0, this, "commands.deop.success", par1[0]);
        } else {
            throw new WrongUsageException("commands.deop.usage");
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length == 1
            ? getListOfStringsMatchingLastWord(
                par1, MinecraftServer.getServer().getConfigurationManager().getOppedPlayerNames()
            )
            : null;
    }
}
