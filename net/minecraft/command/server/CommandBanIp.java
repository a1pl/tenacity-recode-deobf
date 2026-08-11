package net.minecraft.command.server;

import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.PlayerNotFoundException;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.IPBanEntry;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IChatComponent;

public class CommandBanIp extends CommandBase {
    public static final Pattern field_147211_a = Pattern.compile(
        "^([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])$"
    );

    @Override
    public String getCommandName() {
        return "ban-ip";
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
        return "commands.banip.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length >= 1 && par1[0].length() > 1) {
            IChatComponent var3 = par1.length >= 2 ? getChatComponentFromNthArg(par0, par1, 1) : null;
            Matcher var4 = field_147211_dev.tenacity.matcher(par1[0]);
            if (var4.matches()) {
                this.func_147210_a(par0, par1[0], var3 == null ? null : var3.getUnformattedText());
            } else {
                EntityPlayerMP var5 = MinecraftServer.getServer()
                    .getConfigurationManager()
                    .getPlayerByUsername(par1[0]);
                if (var5 == null) {
                    throw new PlayerNotFoundException("commands.banip.invalid");
                }

                this.func_147210_a(par0, var5.getPlayerIP(), var3 == null ? null : var3.getUnformattedText());
            }
        } else {
            throw new WrongUsageException("commands.banip.usage");
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length == 1
            ? getListOfStringsMatchingLastWord(par1, MinecraftServer.getServer().getAllUsernames())
            : null;
    }

    protected void func_147210_a(ICommandSender par0, String par1, String par2) {
        IPBanEntry var4 = new IPBanEntry(par1, (Date)null, par0.getName(), (Date)null, par2);
        MinecraftServer.getServer().getConfigurationManager().getBannedIPs().addEntry(var4);
        List var5 = MinecraftServer.getServer().getConfigurationManager().getPlayersMatchingAddress(par1);
        String[] var6 = new String[var5.size()];
        int var7 = 0;

        for (EntityPlayerMP var9 : var5) {
            var9.playerNetServerHandler.kickPlayerFromServer("You have been IP banned.");
            var6[var7++] = var9.getName();
        }

        if (var5.isEmpty()) {
            notifyOperators(par0, this, "commands.banip.success", par1);
        } else {
            notifyOperators(par0, this, "commands.banip.success.players", par1, joinNiceString(var6));
        }
    }
}
