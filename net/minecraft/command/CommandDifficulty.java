package net.minecraft.command;

import java.util.List;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.world.EnumDifficulty;

public class CommandDifficulty extends CommandBase {
    @Override
    public String getCommandName() {
        return "difficulty";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.difficulty.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length <= 0) {
            throw new WrongUsageException("commands.difficulty.usage");
        }

        EnumDifficulty var3 = this.getDifficultyFromCommand(par1[0]);
        MinecraftServer.getServer().setDifficultyForAllWorlds(var3);
        notifyOperators(
            par0, this, "commands.difficulty.success", new ChatComponentTranslation(var3.getDifficultyResourceKey())
        );
    }

    protected EnumDifficulty getDifficultyFromCommand(String par0) throws CommandException, NumberInvalidException {
        return par0.equalsIgnoreCase("peaceful") || par0.equalsIgnoreCase("p")
            ? EnumDifficulty.PEACEFUL
            : (
                par0.equalsIgnoreCase("easy") || par0.equalsIgnoreCase("e")
                    ? EnumDifficulty.EASY
                    : (
                        !par0.equalsIgnoreCase("normal") && !par0.equalsIgnoreCase("n")
                            ? (
                                !par0.equalsIgnoreCase("hard") && !par0.equalsIgnoreCase("h")
                                    ? EnumDifficulty.getDifficultyEnum(parseInt(par0, 0, 3))
                                    : EnumDifficulty.HARD
                            )
                            : EnumDifficulty.NORMAL
                    )
            );
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length == 1 ? getListOfStringsMatchingLastWord(par1, "peaceful", "easy", "normal", "hard") : null;
    }
}
