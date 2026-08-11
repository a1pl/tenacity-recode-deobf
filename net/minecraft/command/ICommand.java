package net.minecraft.command;

import java.util.List;
import net.minecraft.util.BlockPos;

public interface ICommand extends Comparable<ICommand> {
    String getCommandName();

    String getCommandUsage(ICommandSender par0);

    List<String> getCommandAliases();

    void processCommand(ICommandSender par0, String[] par1) throws CommandException;

    boolean canCommandSenderUseCommand(ICommandSender par0);

    List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2);

    boolean isUsernameIndex(String[] par0, int par1);
}
