package net.minecraft.command.server;

import com.mojang.authlib.GameProfile;
import java.util.Date;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.UserListBansEntry;
import net.minecraft.util.BlockPos;

public class CommandBanPlayer extends CommandBase {
    @Override
    public String getCommandName() {
        return "ban";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 3;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.ban.usage";
    }

    @Override
    public boolean canCommandSenderUseCommand(ICommandSender par0) {
        return MinecraftServer.getServer().getConfigurationManager().getBannedPlayers().isLanServer()
            && super.canCommandSenderUseCommand(par0);
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length >= 1 && par1[0].length() > 0) {
            MinecraftServer var3 = MinecraftServer.getServer();
            GameProfile var4 = var3.getPlayerProfileCache().getGameProfileForUsername(par1[0]);
            if (var4 == null) {
                throw new CommandException("commands.ban.failed", par1[0]);
            }

            String var5 = null;
            if (par1.length >= 2) {
                var5 = getChatComponentFromNthArg(par0, par1, 1).getUnformattedText();
            }

            UserListBansEntry var6 = new UserListBansEntry(var4, (Date)null, par0.getName(), (Date)null, var5);
            var3.getConfigurationManager().getBannedPlayers().addEntry(var6);
            EntityPlayerMP var7 = var3.getConfigurationManager().getPlayerByUsername(par1[0]);
            if (var7 != null) {
                var7.playerNetServerHandler.kickPlayerFromServer("You are banned from this server.");
            }

            notifyOperators(par0, this, "commands.ban.success", par1[0]);
        } else {
            throw new WrongUsageException("commands.ban.usage");
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length >= 1
            ? getListOfStringsMatchingLastWord(par1, MinecraftServer.getServer().getAllUsernames())
            : null;
    }
}
