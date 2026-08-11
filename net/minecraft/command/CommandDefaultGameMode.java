package net.minecraft.command;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.world.WorldSettings;

public class CommandDefaultGameMode extends CommandGameMode {
    @Override
    public String getCommandName() {
        return "defaultgamemode";
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.defaultgamemode.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length <= 0) {
            throw new WrongUsageException("commands.defaultgamemode.usage");
        }

        WorldSettings.GameType var3 = this.getGameModeFromCommand(par0, par1[0]);
        this.setGameType(var3);
        notifyOperators(
            par0, this, "commands.defaultgamemode.success", new ChatComponentTranslation("gameMode." + var3.getName())
        );
    }

    protected void setGameType(WorldSettings.GameType par0) {
        MinecraftServer var2 = MinecraftServer.getServer();
        var2.setGameType(par0);
        if (var2.getForceGamemode()) {
            for (EntityPlayerMP var4 : MinecraftServer.getServer().getConfigurationManager().getPlayerList()) {
                var4.setGameType(par0);
                var4.fallDistance = 0.0F;
            }
        }
    }
}
