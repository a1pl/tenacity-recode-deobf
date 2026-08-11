package net.minecraft.command;

import java.util.List;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.world.WorldSettings;

public class CommandGameMode extends CommandBase {
    @Override
    public String getCommandName() {
        return "gamemode";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.gamemode.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length <= 0) {
            throw new WrongUsageException("commands.gamemode.usage");
        }

        WorldSettings.GameType var3 = this.getGameModeFromCommand(par0, par1[0]);
        EntityPlayerMP var4 = par1.length >= 2 ? getPlayer(par0, par1[1]) : getCommandSenderAsPlayer(par0);
        var4.setGameType(var3);
        var4.fallDistance = 0.0F;
        if (par0.getEntityWorld().getGameRules().getBoolean("sendCommandFeedback")) {
            var4.addChatMessage(new ChatComponentTranslation("gameMode.changed"));
        }

        ChatComponentTranslation var5 = new ChatComponentTranslation("gameMode." + var3.getName());
        if (var4 != par0) {
            notifyOperators(par0, this, 1, "commands.gamemode.success.other", var4.getName(), var5);
        } else {
            notifyOperators(par0, this, 1, "commands.gamemode.success.self", var5);
        }
    }

    protected WorldSettings.GameType getGameModeFromCommand(ICommandSender par0, String par1) throws CommandException, NumberInvalidException {
        return par1.equalsIgnoreCase(WorldSettings.GameType.SURVIVAL.getName()) || par1.equalsIgnoreCase("s")
            ? WorldSettings.GameType.SURVIVAL
            : (
                par1.equalsIgnoreCase(WorldSettings.GameType.CREATIVE.getName()) || par1.equalsIgnoreCase("c")
                    ? WorldSettings.GameType.CREATIVE
                    : (
                        par1.equalsIgnoreCase(WorldSettings.GameType.ADVENTURE.getName()) || par1.equalsIgnoreCase("a")
                            ? WorldSettings.GameType.ADVENTURE
                            : (
                                !par1.equalsIgnoreCase(WorldSettings.GameType.SPECTATOR.getName())
                                        && !par1.equalsIgnoreCase("sp")
                                    ? WorldSettings.getGameTypeById(
                                        parseInt(par1, 0, WorldSettings.GameType.values().length - 2)
                                    )
                                    : WorldSettings.GameType.SPECTATOR
                            )
                    )
            );
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length == 1
            ? getListOfStringsMatchingLastWord(par1, "survival", "creative", "adventure", "spectator")
            : (par1.length == 2 ? getListOfStringsMatchingLastWord(par1, this.getListOfPlayerUsernames()) : null);
    }

    protected String[] getListOfPlayerUsernames() {
        return MinecraftServer.getServer().getAllUsernames();
    }

    @Override
    public boolean isUsernameIndex(String[] par0, int par1) {
        return par1 == 1;
    }
}
