package net.minecraft.command.server;

import com.mojang.authlib.GameProfile;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;

public class CommandWhitelist extends CommandBase {
    @Override
    public String getCommandName() {
        return "whitelist";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 3;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.whitelist.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 1) {
            throw new WrongUsageException("commands.whitelist.usage");
        }

        MinecraftServer var3 = MinecraftServer.getServer();
        if (par1[0].equals("on")) {
            var3.getConfigurationManager().setWhiteListEnabled(true);
            notifyOperators(par0, this, "commands.whitelist.enabled");
        } else if (par1[0].equals("off")) {
            var3.getConfigurationManager().setWhiteListEnabled(false);
            notifyOperators(par0, this, "commands.whitelist.disabled");
        } else if (par1[0].equals("list")) {
            par0.addChatMessage(
                new ChatComponentTranslation(
                    "commands.whitelist.list",
                    var3.getConfigurationManager().getWhitelistedPlayerNames().length,
                    var3.getConfigurationManager().getAvailablePlayerDat().length
                )
            );
            String[] var4 = var3.getConfigurationManager().getWhitelistedPlayerNames();
            par0.addChatMessage(new ChatComponentText(joinNiceString(var4)));
        } else if (par1[0].equals("add")) {
            if (par1.length < 2) {
                throw new WrongUsageException("commands.whitelist.add.usage");
            }

            GameProfile var5 = var3.getPlayerProfileCache().getGameProfileForUsername(par1[1]);
            if (var5 == null) {
                throw new CommandException("commands.whitelist.add.failed", par1[1]);
            }

            var3.getConfigurationManager().addWhitelistedPlayer(var5);
            notifyOperators(par0, this, "commands.whitelist.add.success", par1[1]);
        } else if (par1[0].equals("remove")) {
            if (par1.length < 2) {
                throw new WrongUsageException("commands.whitelist.remove.usage");
            }

            GameProfile var6 = var3.getConfigurationManager().getWhitelistedPlayers().getBannedProfile(par1[1]);
            if (var6 == null) {
                throw new CommandException("commands.whitelist.remove.failed", par1[1]);
            }

            var3.getConfigurationManager().removePlayerFromWhitelist(var6);
            notifyOperators(par0, this, "commands.whitelist.remove.success", par1[1]);
        } else if (par1[0].equals("reload")) {
            var3.getConfigurationManager().loadWhiteList();
            notifyOperators(par0, this, "commands.whitelist.reloaded");
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        if (par1.length == 1) {
            return getListOfStringsMatchingLastWord(par1, "on", "off", "list", "add", "remove", "reload");
        }

        if (par1.length == 2) {
            if (par1[0].equals("remove")) {
                return getListOfStringsMatchingLastWord(
                    par1, MinecraftServer.getServer().getConfigurationManager().getWhitelistedPlayerNames()
                );
            }

            if (par1[0].equals("add")) {
                return getListOfStringsMatchingLastWord(
                    par1, MinecraftServer.getServer().getPlayerProfileCache().getUsernames()
                );
            }
        }

        return null;
    }
}
