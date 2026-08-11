package net.minecraft.command;

import java.util.List;
import java.util.Map;
import net.minecraft.util.BlockPos;

public interface ICommandManager {
    int executeCommand(ICommandSender par0, String par1);

    List<String> getTabCompletionOptions(ICommandSender par0, String par1, BlockPos par2);

    List<ICommand> getPossibleCommands(ICommandSender par0);

    Map<String, ICommand> getCommands();
}
