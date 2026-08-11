package net.minecraft.command;

import java.util.List;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;

public class CommandXP extends CommandBase {
    @Override
    public String getCommandName() {
        return "xp";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.xp.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length <= 0) {
            throw new WrongUsageException("commands.xp.usage");
        }

        String var3 = par1[0];
        boolean var4 = var3.endsWith("l") || var3.endsWith("L");
        if (var4 && var3.length() > 1) {
            var3 = var3.substring(0, var3.length() - 1);
        }

        int var5 = parseInt(var3);
        boolean var6 = var5 < 0;
        if (var6) {
            var5 *= -1;
        }

        EntityPlayerMP var7 = par1.length > 1 ? getPlayer(par0, par1[1]) : getCommandSenderAsPlayer(par0);
        if (var4) {
            par0.setCommandStat(CommandResultStats.Type.QUERY_RESULT, var7.experienceLevel);
            if (var6) {
                var7.addExperienceLevel(-var5);
                notifyOperators(par0, this, "commands.xp.success.negative.levels", var5, var7.getName());
            } else {
                var7.addExperienceLevel(var5);
                notifyOperators(par0, this, "commands.xp.success.levels", var5, var7.getName());
            }
        } else {
            par0.setCommandStat(CommandResultStats.Type.QUERY_RESULT, var7.experienceTotal);
            if (var6) {
                throw new CommandException("commands.xp.failure.widthdrawXp");
            }

            var7.addExperience(var5);
            notifyOperators(par0, this, "commands.xp.success", var5, var7.getName());
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        return par1.length == 2 ? getListOfStringsMatchingLastWord(par1, this.getAllUsernames()) : null;
    }

    protected String[] getAllUsernames() {
        return MinecraftServer.getServer().getAllUsernames();
    }

    @Override
    public boolean isUsernameIndex(String[] par0, int par1) {
        return par1 == 1;
    }
}
