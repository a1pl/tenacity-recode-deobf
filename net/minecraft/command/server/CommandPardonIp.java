package net.minecraft.command.server;

import java.util.List;
import java.util.regex.Matcher;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.SyntaxErrorException;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;

public class CommandPardonIp extends CommandBase {
    @Override
    public String getCommandName() {
        return "pardon-ip";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 3;
    }

    @Override
    public boolean canCommandSenderUseCommand(ICommandSender par0) {
        return MinecraftServer.getServer().getConfigurationManager().getBannedIPs().isLanServer()
            && super.canCommandSenderUseCommand(par0);
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.unbanip.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length == 1 && par1[0].length() > 1) {
            Matcher var3 = CommandBanIp.field_147211_dev.tenacity.matcher(par1[0]);
            if (var3.matches()) {
                MinecraftServer.getServer().getConfigurationManager().getBannedIPs().removeEntry(par1[0]);
                notifyOperators(par0, this, "commands.unbanip.success", par1[0]);
            } else {
                throw new SyntaxErrorException("commands.unbanip.invalid");
            }
        } else {
            throw new WrongUsageException("commands.unbanip.usage");
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length == 1
            ? getListOfStringsMatchingLastWord(
                par1, MinecraftServer.getServer().getConfigurationManager().getBannedIPs().getKeys()
            )
            : null;
    }
}
