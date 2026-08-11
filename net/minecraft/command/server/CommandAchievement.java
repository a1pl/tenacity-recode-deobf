package net.minecraft.command.server;

import com.google.common.base.Predicate;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.stats.Achievement;
import net.minecraft.stats.AchievementList;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;
import net.minecraft.util.BlockPos;

public class CommandAchievement extends CommandBase {
    @Override
    public String getCommandName() {
        return "achievement";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.achievement.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (par1.length < 2) {
            throw new WrongUsageException("commands.achievement.usage");
        }

        final StatBase var3 = StatList.getOneShotStat(par1[1]);
        if (var3 == null && !par1[1].equals("*")) {
            throw new CommandException("commands.achievement.unknownAchievement", par1[1]);
        }

        final EntityPlayerMP var4 = par1.length >= 3 ? getPlayer(par0, par1[2]) : getCommandSenderAsPlayer(par0);
        boolean var5 = par1[0].equalsIgnoreCase("give");
        boolean var6 = par1[0].equalsIgnoreCase("take");
        if (var5 || var6) {
            if (var3 == null) {
                if (var5) {
                    for (Achievement var8 : AchievementList.achievementList) {
                        var4.triggerAchievement(var8);
                    }

                    notifyOperators(par0, this, "commands.achievement.give.success.all", var4.getName());
                } else if (var6) {
                    for (Achievement var16 : Lists.reverse(AchievementList.achievementList)) {
                        var4.func_175145_a(var16);
                    }

                    notifyOperators(par0, this, "commands.achievement.take.success.all", var4.getName());
                }
            } else {
                if (var3 instanceof Achievement) {
                    Achievement var15 = (Achievement)var3;
                    if (var5) {
                        if (var4.getStatFile().hasAchievementUnlocked(var15)) {
                            throw new CommandException(
                                "commands.achievement.alreadyHave", var4.getName(), var3.createChatComponent()
                            );
                        }

                        ArrayList var18 = Lists.newArrayList();

                        while (
                            var15.parentAchievement != null
                                && !var4.getStatFile().hasAchievementUnlocked(var15.parentAchievement)
                        ) {
                            var18.add(var15.parentAchievement);
                            var15 = var15.parentAchievement;
                        }

                        for (Achievement var21 : Lists.reverse(var18)) {
                            var4.triggerAchievement(var21);
                        }
                    } else if (var6) {
                        if (!var4.getStatFile().hasAchievementUnlocked(var15)) {
                            throw new CommandException(
                                "commands.achievement.dontHave", var4.getName(), var3.createChatComponent()
                            );
                        }

                        ArrayList var17 = Lists.newArrayList(
                            Iterators.filter(AchievementList.achievementList.iterator(), new Predicate<Achievement>() {
                                public boolean apply(Achievement par0) {
                                    return var4.getStatFile().hasAchievementUnlocked(par0) && par0 != var3;
                                }
                            })
                        );
                        ArrayList var9 = Lists.newArrayList(var17);

                        for (Achievement var11 : var17) {
                            Achievement var12 = var11;
                            boolean var13 = false;

                            while (var12 != null) {
                                if (var12 == var3) {
                                    var13 = true;
                                }

                                var12 = var12.parentAchievement;
                            }

                            if (!var13) {
                                for (Achievement var23 = var11; var23 != null; var23 = var23.parentAchievement) {
                                    var9.remove(var11);
                                }
                            }
                        }

                        for (Achievement var22 : var9) {
                            var4.func_175145_a(var22);
                        }
                    }
                }

                if (var5) {
                    var4.triggerAchievement(var3);
                    notifyOperators(
                        par0, this, "commands.achievement.give.success.one", var4.getName(), var3.createChatComponent()
                    );
                } else if (var6) {
                    var4.func_175145_a(var3);
                    notifyOperators(
                        par0, this, "commands.achievement.take.success.one", var3.createChatComponent(), var4.getName()
                    );
                }
            }
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        if (par1.length == 1) {
            return getListOfStringsMatchingLastWord(par1, "give", "take");
        }

        if (par1.length != 2) {
            return par1.length == 3
                ? getListOfStringsMatchingLastWord(par1, MinecraftServer.getServer().getAllUsernames())
                : null;
        }

        ArrayList var4 = Lists.newArrayList();

        for (StatBase var6 : StatList.allStats) {
            var4.add(var6.statId);
        }

        return getListOfStringsMatchingLastWord(par1, var4);
    }

    @Override
    public boolean isUsernameIndex(String[] par0, int par1) {
        return par1 == 2;
    }
}
