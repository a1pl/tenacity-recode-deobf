package net.minecraft.command;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;

public class CommandTrigger extends CommandBase {
    @Override
    public String getCommandName() {
        return "trigger";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.trigger.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 3) {
            throw new WrongUsageException("commands.trigger.usage");
        }

        EntityPlayerMP var3;
        if (par0 instanceof EntityPlayerMP) {
            var3 = (EntityPlayerMP)par0;
        } else {
            Entity var4 = par0.getCommandSenderEntity();
            if (!(var4 instanceof EntityPlayerMP)) {
                throw new CommandException("commands.trigger.invalidPlayer");
            }

            var3 = (EntityPlayerMP)var4;
        }

        Scoreboard var8 = MinecraftServer.getServer().worldServerForDimension(0).getScoreboard();
        ScoreObjective var5 = var8.getObjective(par1[0]);
        if (var5 != null && var5.getCriteria() == IScoreObjectiveCriteria.TRIGGER) {
            int var6 = parseInt(par1[2]);
            if (!var8.entityHasObjective(var3.getName(), var5)) {
                throw new CommandException("commands.trigger.invalidObjective", par1[0]);
            }

            Score var7 = var8.getValueFromObjective(var3.getName(), var5);
            if (var7.isLocked()) {
                throw new CommandException("commands.trigger.disabled", par1[0]);
            }

            if ("set".equals(par1[1])) {
                var7.setScorePoints(var6);
            } else {
                if (!"add".equals(par1[1])) {
                    throw new CommandException("commands.trigger.invalidMode", par1[1]);
                }

                var7.increseScore(var6);
            }

            var7.setLocked(true);
            if (var3.theItemInWorldManager.isCreative()) {
                notifyOperators(par0, this, "commands.trigger.success", par1[0], par1[1], par1[2]);
            }
        } else {
            throw new CommandException("commands.trigger.invalidObjective", par1[0]);
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        if (par1.length == 1) {
            Scoreboard var4 = MinecraftServer.getServer().worldServerForDimension(0).getScoreboard();
            ArrayList var5 = Lists.newArrayList();

            for (ScoreObjective var7 : var4.getScoreObjectives()) {
                if (var7.getCriteria() == IScoreObjectiveCriteria.TRIGGER) {
                    var5.add(var7.getName());
                }
            }

            return getListOfStringsMatchingLastWord(par1, var5.toArray(new String[var5.size()]));
        } else {
            return par1.length == 2 ? getListOfStringsMatchingLastWord(par1, "add", "set") : null;
        }
    }
}
