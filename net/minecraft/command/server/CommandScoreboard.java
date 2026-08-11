package net.minecraft.command.server;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandResultStats;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.SyntaxErrorException;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.Team;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;

public class CommandScoreboard extends CommandBase {
    @Override
    public String getCommandName() {
        return "scoreboard";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender par0) {
        return "commands.scoreboard.usage";
    }

    @Override
    public void processCommand(ICommandSender par0, String[] par1) throws CommandException {
        if (!this.func_175780_b(par0, par1)) {
            if (par1.length < 1) {
                throw new WrongUsageException("commands.scoreboard.usage");
            }

            if (par1[0].equalsIgnoreCase("objectives")) {
                if (par1.length == 1) {
                    throw new WrongUsageException("commands.scoreboard.objectives.usage");
                }

                if (par1[1].equalsIgnoreCase("list")) {
                    this.listObjectives(par0);
                } else if (par1[1].equalsIgnoreCase("add")) {
                    if (par1.length < 4) {
                        throw new WrongUsageException("commands.scoreboard.objectives.add.usage");
                    }

                    this.addObjective(par0, par1, 2);
                } else if (par1[1].equalsIgnoreCase("remove")) {
                    if (par1.length != 3) {
                        throw new WrongUsageException("commands.scoreboard.objectives.remove.usage");
                    }

                    this.removeObjective(par0, par1[2]);
                } else {
                    if (!par1[1].equalsIgnoreCase("setdisplay")) {
                        throw new WrongUsageException("commands.scoreboard.objectives.usage");
                    }

                    if (par1.length != 3 && par1.length != 4) {
                        throw new WrongUsageException("commands.scoreboard.objectives.setdisplay.usage");
                    }

                    this.setObjectiveDisplay(par0, par1, 2);
                }
            } else if (par1[0].equalsIgnoreCase("players")) {
                if (par1.length == 1) {
                    throw new WrongUsageException("commands.scoreboard.players.usage");
                }

                if (par1[1].equalsIgnoreCase("list")) {
                    if (par1.length > 3) {
                        throw new WrongUsageException("commands.scoreboard.players.list.usage");
                    }

                    this.listPlayers(par0, par1, 2);
                } else if (par1[1].equalsIgnoreCase("add")) {
                    if (par1.length < 5) {
                        throw new WrongUsageException("commands.scoreboard.players.add.usage");
                    }

                    this.setPlayer(par0, par1, 2);
                } else if (par1[1].equalsIgnoreCase("remove")) {
                    if (par1.length < 5) {
                        throw new WrongUsageException("commands.scoreboard.players.remove.usage");
                    }

                    this.setPlayer(par0, par1, 2);
                } else if (par1[1].equalsIgnoreCase("set")) {
                    if (par1.length < 5) {
                        throw new WrongUsageException("commands.scoreboard.players.set.usage");
                    }

                    this.setPlayer(par0, par1, 2);
                } else if (par1[1].equalsIgnoreCase("reset")) {
                    if (par1.length != 3 && par1.length != 4) {
                        throw new WrongUsageException("commands.scoreboard.players.reset.usage");
                    }

                    this.resetPlayers(par0, par1, 2);
                } else if (par1[1].equalsIgnoreCase("enable")) {
                    if (par1.length != 4) {
                        throw new WrongUsageException("commands.scoreboard.players.enable.usage");
                    }

                    this.func_175779_n(par0, par1, 2);
                } else if (par1[1].equalsIgnoreCase("test")) {
                    if (par1.length != 5 && par1.length != 6) {
                        throw new WrongUsageException("commands.scoreboard.players.test.usage");
                    }

                    this.func_175781_o(par0, par1, 2);
                } else {
                    if (!par1[1].equalsIgnoreCase("operation")) {
                        throw new WrongUsageException("commands.scoreboard.players.usage");
                    }

                    if (par1.length != 7) {
                        throw new WrongUsageException("commands.scoreboard.players.operation.usage");
                    }

                    this.func_175778_p(par0, par1, 2);
                }
            } else {
                if (!par1[0].equalsIgnoreCase("teams")) {
                    throw new WrongUsageException("commands.scoreboard.usage");
                }

                if (par1.length == 1) {
                    throw new WrongUsageException("commands.scoreboard.teams.usage");
                }

                if (par1[1].equalsIgnoreCase("list")) {
                    if (par1.length > 3) {
                        throw new WrongUsageException("commands.scoreboard.teams.list.usage");
                    }

                    this.listTeams(par0, par1, 2);
                } else if (par1[1].equalsIgnoreCase("add")) {
                    if (par1.length < 3) {
                        throw new WrongUsageException("commands.scoreboard.teams.add.usage");
                    }

                    this.addTeam(par0, par1, 2);
                } else if (par1[1].equalsIgnoreCase("remove")) {
                    if (par1.length != 3) {
                        throw new WrongUsageException("commands.scoreboard.teams.remove.usage");
                    }

                    this.removeTeam(par0, par1, 2);
                } else if (par1[1].equalsIgnoreCase("empty")) {
                    if (par1.length != 3) {
                        throw new WrongUsageException("commands.scoreboard.teams.empty.usage");
                    }

                    this.emptyTeam(par0, par1, 2);
                } else if (par1[1].equalsIgnoreCase("join")) {
                    if (par1.length < 4 && (par1.length != 3 || !(par0 instanceof EntityPlayer))) {
                        throw new WrongUsageException("commands.scoreboard.teams.join.usage");
                    }

                    this.joinTeam(par0, par1, 2);
                } else if (par1[1].equalsIgnoreCase("leave")) {
                    if (par1.length < 3 && !(par0 instanceof EntityPlayer)) {
                        throw new WrongUsageException("commands.scoreboard.teams.leave.usage");
                    }

                    this.leaveTeam(par0, par1, 2);
                } else {
                    if (!par1[1].equalsIgnoreCase("option")) {
                        throw new WrongUsageException("commands.scoreboard.teams.usage");
                    }

                    if (par1.length != 4 && par1.length != 5) {
                        throw new WrongUsageException("commands.scoreboard.teams.option.usage");
                    }

                    this.setTeamOption(par0, par1, 2);
                }
            }
        }
    }

    private boolean func_175780_b(ICommandSender par0, String[] par1) throws CommandException {
        int var3 = -1;

        for (int var4 = 0; var4 < par1.length; var4++) {
            if (this.isUsernameIndex(par1, var4) && "*".equals(par1[var4])) {
                if (var3 >= 0) {
                    throw new CommandException("commands.scoreboard.noMultiWildcard");
                }

                var3 = var4;
            }
        }

        if (var3 < 0) {
            return false;
        }

        ArrayList var12 = Lists.newArrayList(this.getScoreboard().getObjectiveNames());
        String var5 = par1[var3];
        ArrayList var6 = Lists.newArrayList();

        for (String var8 : var12) {
            par1[var3] = var8;

            try {
                this.processCommand(par0, par1);
                var6.add(var8);
            } catch (CommandException var11) {
                ChatComponentTranslation var10 = new ChatComponentTranslation(
                    var11.getMessage(), var11.getErrorObjects()
                );
                var10.getChatStyle().setColor(EnumChatFormatting.RED);
                par0.addChatMessage(var10);
            }
        }

        par1[var3] = var5;
        par0.setCommandStat(CommandResultStats.Type.AFFECTED_ENTITIES, var6.size());
        if (var6.size() == 0) {
            throw new WrongUsageException("commands.scoreboard.allMatchesFailed");
        } else {
            return true;
        }
    }

    protected Scoreboard getScoreboard() {
        return MinecraftServer.getServer().worldServerForDimension(0).getScoreboard();
    }

    protected ScoreObjective getObjective(String par0, boolean par1) throws CommandException {
        Scoreboard var3 = this.getScoreboard();
        ScoreObjective var4 = var3.getObjective(par0);
        if (var4 == null) {
            throw new CommandException("commands.scoreboard.objectiveNotFound", par0);
        } else if (par1 && var4.getCriteria().isReadOnly()) {
            throw new CommandException("commands.scoreboard.objectiveReadOnly", par0);
        } else {
            return var4;
        }
    }

    protected ScorePlayerTeam getTeam(String par0) throws CommandException {
        Scoreboard var2 = this.getScoreboard();
        ScorePlayerTeam var3 = var2.getTeam(par0);
        if (var3 == null) {
            throw new CommandException("commands.scoreboard.teamNotFound", par0);
        } else {
            return var3;
        }
    }

    protected void addObjective(ICommandSender par0, String[] par1, int par2) throws CommandException {
        String var4 = par1[par2++];
        String var5 = par1[par2++];
        Scoreboard var6 = this.getScoreboard();
        IScoreObjectiveCriteria var7 = IScoreObjectiveCriteria.INSTANCES.get(var5);
        if (var7 == null) {
            throw new WrongUsageException("commands.scoreboard.objectives.add.wrongType", var5);
        }

        if (var6.getObjective(var4) != null) {
            throw new CommandException("commands.scoreboard.objectives.add.alreadyExists", var4);
        }

        if (var4.length() > 16) {
            throw new SyntaxErrorException("commands.scoreboard.objectives.add.tooLong", var4, 16);
        }

        if (var4.length() == 0) {
            throw new WrongUsageException("commands.scoreboard.objectives.add.usage");
        }

        if (par1.length > par2) {
            String var8 = getChatComponentFromNthArg(par0, par1, par2).getUnformattedText();
            if (var8.length() > 32) {
                throw new SyntaxErrorException("commands.scoreboard.objectives.add.displayTooLong", var8, 32);
            }

            if (var8.length() > 0) {
                var6.addScoreObjective(var4, var7).setDisplayName(var8);
            } else {
                var6.addScoreObjective(var4, var7);
            }
        } else {
            var6.addScoreObjective(var4, var7);
        }

        notifyOperators(par0, this, "commands.scoreboard.objectives.add.success", var4);
    }

    protected void addTeam(ICommandSender par0, String[] par1, int par2) throws CommandException {
        String var4 = par1[par2++];
        Scoreboard var5 = this.getScoreboard();
        if (var5.getTeam(var4) != null) {
            throw new CommandException("commands.scoreboard.teams.add.alreadyExists", var4);
        }

        if (var4.length() > 16) {
            throw new SyntaxErrorException("commands.scoreboard.teams.add.tooLong", var4, 16);
        }

        if (var4.length() == 0) {
            throw new WrongUsageException("commands.scoreboard.teams.add.usage");
        }

        if (par1.length > par2) {
            String var6 = getChatComponentFromNthArg(par0, par1, par2).getUnformattedText();
            if (var6.length() > 32) {
                throw new SyntaxErrorException("commands.scoreboard.teams.add.displayTooLong", var6, 32);
            }

            if (var6.length() > 0) {
                var5.createTeam(var4).setTeamName(var6);
            } else {
                var5.createTeam(var4);
            }
        } else {
            var5.createTeam(var4);
        }

        notifyOperators(par0, this, "commands.scoreboard.teams.add.success", var4);
    }

    protected void setTeamOption(ICommandSender par0, String[] par1, int par2) throws CommandException {
        ScorePlayerTeam var4 = this.getTeam(par1[par2++]);
        if (var4 != null) {
            String var5 = par1[par2++].toLowerCase();
            if (!var5.equalsIgnoreCase("color")
                && !var5.equalsIgnoreCase("friendlyfire")
                && !var5.equalsIgnoreCase("seeFriendlyInvisibles")
                && !var5.equalsIgnoreCase("nametagVisibility")
                && !var5.equalsIgnoreCase("deathMessageVisibility")) {
                throw new WrongUsageException("commands.scoreboard.teams.option.usage");
            }

            if (par1.length == 4) {
                if (var5.equalsIgnoreCase("color")) {
                    throw new WrongUsageException(
                        "commands.scoreboard.teams.option.noValue",
                        var5,
                        joinNiceStringFromCollection(EnumChatFormatting.getValidValues(true, false))
                    );
                }

                if (!var5.equalsIgnoreCase("friendlyfire") && !var5.equalsIgnoreCase("seeFriendlyInvisibles")) {
                    if (!var5.equalsIgnoreCase("nametagVisibility") && !var5.equalsIgnoreCase("deathMessageVisibility")
                        )
                     {
                        throw new WrongUsageException("commands.scoreboard.teams.option.usage");
                    }

                    throw new WrongUsageException(
                        "commands.scoreboard.teams.option.noValue",
                        var5,
                        joinNiceString(Team.EnumVisible.func_178825_a())
                    );
                }

                throw new WrongUsageException(
                    "commands.scoreboard.teams.option.noValue",
                    var5,
                    joinNiceStringFromCollection(Arrays.asList("true", "false"))
                );
            }

            String var6 = par1[par2];
            if (var5.equalsIgnoreCase("color")) {
                EnumChatFormatting var7 = EnumChatFormatting.getValueByName(var6);
                if (var7 == null || var7.isFancyStyling()) {
                    throw new WrongUsageException(
                        "commands.scoreboard.teams.option.noValue",
                        var5,
                        joinNiceStringFromCollection(EnumChatFormatting.getValidValues(true, false))
                    );
                }

                var4.setChatFormat(var7);
                var4.setNamePrefix(var7.toString());
                var4.setNameSuffix(EnumChatFormatting.RESET.toString());
            } else if (var5.equalsIgnoreCase("friendlyfire")) {
                if (!var6.equalsIgnoreCase("true") && !var6.equalsIgnoreCase("false")) {
                    throw new WrongUsageException(
                        "commands.scoreboard.teams.option.noValue",
                        var5,
                        joinNiceStringFromCollection(Arrays.asList("true", "false"))
                    );
                }

                var4.setAllowFriendlyFire(var6.equalsIgnoreCase("true"));
            } else if (var5.equalsIgnoreCase("seeFriendlyInvisibles")) {
                if (!var6.equalsIgnoreCase("true") && !var6.equalsIgnoreCase("false")) {
                    throw new WrongUsageException(
                        "commands.scoreboard.teams.option.noValue",
                        var5,
                        joinNiceStringFromCollection(Arrays.asList("true", "false"))
                    );
                }

                var4.setSeeFriendlyInvisiblesEnabled(var6.equalsIgnoreCase("true"));
            } else if (var5.equalsIgnoreCase("nametagVisibility")) {
                Team.EnumVisible var10 = Team.EnumVisible.func_178824_a(var6);
                if (var10 == null) {
                    throw new WrongUsageException(
                        "commands.scoreboard.teams.option.noValue",
                        var5,
                        joinNiceString(Team.EnumVisible.func_178825_a())
                    );
                }

                var4.setNameTagVisibility(var10);
            } else if (var5.equalsIgnoreCase("deathMessageVisibility")) {
                Team.EnumVisible var11 = Team.EnumVisible.func_178824_a(var6);
                if (var11 == null) {
                    throw new WrongUsageException(
                        "commands.scoreboard.teams.option.noValue",
                        var5,
                        joinNiceString(Team.EnumVisible.func_178825_a())
                    );
                }

                var4.setDeathMessageVisibility(var11);
            }

            notifyOperators(
                par0, this, "commands.scoreboard.teams.option.success", var5, var4.getRegisteredName(), var6
            );
        }
    }

    protected void removeTeam(ICommandSender par0, String[] par1, int par2) throws CommandException {
        Scoreboard var4 = this.getScoreboard();
        ScorePlayerTeam var5 = this.getTeam(par1[par2]);
        if (var5 != null) {
            var4.removeTeam(var5);
            notifyOperators(par0, this, "commands.scoreboard.teams.remove.success", var5.getRegisteredName());
        }
    }

    protected void listTeams(ICommandSender par0, String[] par1, int par2) throws CommandException {
        Scoreboard var4 = this.getScoreboard();
        if (par1.length > par2) {
            ScorePlayerTeam var5 = this.getTeam(par1[par2]);
            if (var5 == null) {
                return;
            }

            Collection var6 = var5.getMembershipCollection();
            par0.setCommandStat(CommandResultStats.Type.QUERY_RESULT, var6.size());
            if (var6.size() <= 0) {
                throw new CommandException("commands.scoreboard.teams.list.player.empty", var5.getRegisteredName());
            }

            ChatComponentTranslation var7 = new ChatComponentTranslation(
                "commands.scoreboard.teams.list.player.count", var6.size(), var5.getRegisteredName()
            );
            var7.getChatStyle().setColor(EnumChatFormatting.DARK_GREEN);
            par0.addChatMessage(var7);
            par0.addChatMessage(new ChatComponentText(joinNiceString(var6.toArray())));
        } else {
            Collection var9 = var4.getTeams();
            par0.setCommandStat(CommandResultStats.Type.QUERY_RESULT, var9.size());
            if (var9.size() <= 0) {
                throw new CommandException("commands.scoreboard.teams.list.empty");
            }

            ChatComponentTranslation var10 = new ChatComponentTranslation(
                "commands.scoreboard.teams.list.count", var9.size()
            );
            var10.getChatStyle().setColor(EnumChatFormatting.DARK_GREEN);
            par0.addChatMessage(var10);

            for (ScorePlayerTeam var8 : var9) {
                par0.addChatMessage(
                    new ChatComponentTranslation(
                        "commands.scoreboard.teams.list.entry",
                        var8.getRegisteredName(),
                        var8.getTeamName(),
                        var8.getMembershipCollection().size()
                    )
                );
            }
        }
    }

    protected void joinTeam(ICommandSender par0, String[] par1, int par2) throws CommandException {
        Scoreboard var4 = this.getScoreboard();
        String var5 = par1[par2++];
        HashSet var6 = Sets.newHashSet();
        HashSet var7 = Sets.newHashSet();
        if (par0 instanceof EntityPlayer && par2 == par1.length) {
            String var13 = getCommandSenderAsPlayer(par0).getName();
            if (var4.addPlayerToTeam(var13, var5)) {
                var6.add(var13);
            } else {
                var7.add(var13);
            }
        } else {
            while (par2 < par1.length) {
                String var8 = par1[par2++];
                if (var8.startsWith("@")) {
                    for (Entity var10 : func_175763_c(par0, var8)) {
                        String var11 = getEntityName(par0, var10.getUniqueID().toString());
                        if (var4.addPlayerToTeam(var11, var5)) {
                            var6.add(var11);
                        } else {
                            var7.add(var11);
                        }
                    }
                } else {
                    String var9 = getEntityName(par0, var8);
                    if (var4.addPlayerToTeam(var9, var5)) {
                        var6.add(var9);
                    } else {
                        var7.add(var9);
                    }
                }
            }
        }

        if (!var6.isEmpty()) {
            par0.setCommandStat(CommandResultStats.Type.AFFECTED_ENTITIES, var6.size());
            notifyOperators(
                par0,
                this,
                "commands.scoreboard.teams.join.success",
                var6.size(),
                var5,
                joinNiceString(var6.toArray(new String[var6.size()]))
            );
        }

        if (!var7.isEmpty()) {
            throw new CommandException(
                "commands.scoreboard.teams.join.failure",
                var7.size(),
                var5,
                joinNiceString(var7.toArray(new String[var7.size()]))
            );
        }
    }

    protected void leaveTeam(ICommandSender par0, String[] par1, int par2) throws CommandException {
        Scoreboard var4 = this.getScoreboard();
        HashSet var5 = Sets.newHashSet();
        HashSet var6 = Sets.newHashSet();
        if (par0 instanceof EntityPlayer && par2 == par1.length) {
            String var11 = getCommandSenderAsPlayer(par0).getName();
            if (var4.removePlayerFromTeams(var11)) {
                var5.add(var11);
            } else {
                var6.add(var11);
            }
        } else {
            while (par2 < par1.length) {
                String var7 = par1[par2++];
                if (var7.startsWith("@")) {
                    for (Entity var9 : func_175763_c(par0, var7)) {
                        String var10 = getEntityName(par0, var9.getUniqueID().toString());
                        if (var4.removePlayerFromTeams(var10)) {
                            var5.add(var10);
                        } else {
                            var6.add(var10);
                        }
                    }
                } else {
                    String var8 = getEntityName(par0, var7);
                    if (var4.removePlayerFromTeams(var8)) {
                        var5.add(var8);
                    } else {
                        var6.add(var8);
                    }
                }
            }
        }

        if (!var5.isEmpty()) {
            par0.setCommandStat(CommandResultStats.Type.AFFECTED_ENTITIES, var5.size());
            notifyOperators(
                par0,
                this,
                "commands.scoreboard.teams.leave.success",
                var5.size(),
                joinNiceString(var5.toArray(new String[var5.size()]))
            );
        }

        if (!var6.isEmpty()) {
            throw new CommandException(
                "commands.scoreboard.teams.leave.failure",
                var6.size(),
                joinNiceString(var6.toArray(new String[var6.size()]))
            );
        }
    }

    protected void emptyTeam(ICommandSender par0, String[] par1, int par2) throws CommandException {
        Scoreboard var4 = this.getScoreboard();
        ScorePlayerTeam var5 = this.getTeam(par1[par2]);
        if (var5 != null) {
            ArrayList var6 = Lists.newArrayList(var5.getMembershipCollection());
            par0.setCommandStat(CommandResultStats.Type.AFFECTED_ENTITIES, var6.size());
            if (var6.isEmpty()) {
                throw new CommandException("commands.scoreboard.teams.empty.alreadyEmpty", var5.getRegisteredName());
            }

            for (String var8 : var6) {
                var4.removePlayerFromTeam(var8, var5);
            }

            notifyOperators(
                par0, this, "commands.scoreboard.teams.empty.success", var6.size(), var5.getRegisteredName()
            );
        }
    }

    protected void removeObjective(ICommandSender par0, String par1) throws CommandException {
        Scoreboard var3 = this.getScoreboard();
        ScoreObjective var4 = this.getObjective(par1, false);
        var3.removeObjective(var4);
        notifyOperators(par0, this, "commands.scoreboard.objectives.remove.success", par1);
    }

    protected void listObjectives(ICommandSender par0) throws CommandException {
        Scoreboard var2 = this.getScoreboard();
        Collection var3 = var2.getScoreObjectives();
        if (var3.size() <= 0) {
            throw new CommandException("commands.scoreboard.objectives.list.empty");
        }

        ChatComponentTranslation var4 = new ChatComponentTranslation(
            "commands.scoreboard.objectives.list.count", var3.size()
        );
        var4.getChatStyle().setColor(EnumChatFormatting.DARK_GREEN);
        par0.addChatMessage(var4);

        for (ScoreObjective var6 : var3) {
            par0.addChatMessage(
                new ChatComponentTranslation(
                    "commands.scoreboard.objectives.list.entry",
                    var6.getName(),
                    var6.getDisplayName(),
                    var6.getCriteria().getName()
                )
            );
        }
    }

    protected void setObjectiveDisplay(ICommandSender par0, String[] par1, int par2) throws CommandException {
        Scoreboard var4 = this.getScoreboard();
        String var5 = par1[par2++];
        int var6 = Scoreboard.getObjectiveDisplaySlotNumber(var5);
        ScoreObjective var7 = null;
        if (par1.length == 4) {
            var7 = this.getObjective(par1[par2], false);
        }

        if (var6 < 0) {
            throw new CommandException("commands.scoreboard.objectives.setdisplay.invalidSlot", var5);
        }

        var4.setObjectiveInDisplaySlot(var6, var7);
        if (var7 != null) {
            notifyOperators(
                par0,
                this,
                "commands.scoreboard.objectives.setdisplay.successSet",
                Scoreboard.getObjectiveDisplaySlot(var6),
                var7.getName()
            );
        } else {
            notifyOperators(
                par0,
                this,
                "commands.scoreboard.objectives.setdisplay.successCleared",
                Scoreboard.getObjectiveDisplaySlot(var6)
            );
        }
    }

    protected void listPlayers(ICommandSender par0, String[] par1, int par2) throws CommandException {
        Scoreboard var4 = this.getScoreboard();
        if (par1.length > par2) {
            String var5 = getEntityName(par0, par1[par2]);
            Map var6 = var4.getObjectivesForEntity(var5);
            par0.setCommandStat(CommandResultStats.Type.QUERY_RESULT, var6.size());
            if (var6.size() <= 0) {
                throw new CommandException("commands.scoreboard.players.list.player.empty", var5);
            }

            ChatComponentTranslation var7 = new ChatComponentTranslation(
                "commands.scoreboard.players.list.player.count", var6.size(), var5
            );
            var7.getChatStyle().setColor(EnumChatFormatting.DARK_GREEN);
            par0.addChatMessage(var7);

            for (Score var9 : var6.values()) {
                par0.addChatMessage(
                    new ChatComponentTranslation(
                        "commands.scoreboard.players.list.player.entry",
                        var9.getScorePoints(),
                        var9.getObjective().getDisplayName(),
                        var9.getObjective().getName()
                    )
                );
            }
        } else {
            Collection var10 = var4.getObjectiveNames();
            par0.setCommandStat(CommandResultStats.Type.QUERY_RESULT, var10.size());
            if (var10.size() <= 0) {
                throw new CommandException("commands.scoreboard.players.list.empty");
            }

            ChatComponentTranslation var11 = new ChatComponentTranslation(
                "commands.scoreboard.players.list.count", var10.size()
            );
            var11.getChatStyle().setColor(EnumChatFormatting.DARK_GREEN);
            par0.addChatMessage(var11);
            par0.addChatMessage(new ChatComponentText(joinNiceString(var10.toArray())));
        }
    }

    protected void setPlayer(ICommandSender par0, String[] par1, int par2) throws CommandException {
        String var4 = par1[par2 - 1];
        int var5 = par2;
        String var6 = getEntityName(par0, par1[par2++]);
        if (var6.length() > 40) {
            throw new SyntaxErrorException("commands.scoreboard.players.name.tooLong", var6, 40);
        }

        ScoreObjective var7 = this.getObjective(par1[par2++], true);
        int var8 = var4.equalsIgnoreCase("set") ? parseInt(par1[par2++]) : parseInt(par1[par2++], 0);
        if (par1.length > par2) {
            Entity var9 = getEntity(par0, par1[var5]);

            try {
                NBTTagCompound var10 = JsonToNBT.getTagFromJson(buildString(par1, par2));
                NBTTagCompound var11 = new NBTTagCompound();
                var9.writeToNBT(var11);
                if (!NBTUtil.func_181123_a(var10, var11, true)) {
                    throw new CommandException("commands.scoreboard.players.set.tagMismatch", var6);
                }
            } catch (NBTException var12) {
                throw new CommandException("commands.scoreboard.players.set.tagError", var12.getMessage());
            }
        }

        Scoreboard var16 = this.getScoreboard();
        Score var17 = var16.getValueFromObjective(var6, var7);
        if (var4.equalsIgnoreCase("set")) {
            var17.setScorePoints(var8);
        } else if (var4.equalsIgnoreCase("add")) {
            var17.increseScore(var8);
        } else {
            var17.decreaseScore(var8);
        }

        notifyOperators(
            par0, this, "commands.scoreboard.players.set.success", var7.getName(), var6, var17.getScorePoints()
        );
    }

    protected void resetPlayers(ICommandSender par0, String[] par1, int par2) throws CommandException {
        Scoreboard var4 = this.getScoreboard();
        String var5 = getEntityName(par0, par1[par2++]);
        if (par1.length > par2) {
            ScoreObjective var6 = this.getObjective(par1[par2++], false);
            var4.removeObjectiveFromEntity(var5, var6);
            notifyOperators(par0, this, "commands.scoreboard.players.resetscore.success", var6.getName(), var5);
        } else {
            var4.removeObjectiveFromEntity(var5, (ScoreObjective)null);
            notifyOperators(par0, this, "commands.scoreboard.players.reset.success", var5);
        }
    }

    protected void func_175779_n(ICommandSender par0, String[] par1, int par2) throws CommandException {
        Scoreboard var4 = this.getScoreboard();
        String var5 = getPlayerName(par0, par1[par2++]);
        if (var5.length() > 40) {
            throw new SyntaxErrorException("commands.scoreboard.players.name.tooLong", var5, 40);
        }

        ScoreObjective var6 = this.getObjective(par1[par2], false);
        if (var6.getCriteria() != IScoreObjectiveCriteria.TRIGGER) {
            throw new CommandException("commands.scoreboard.players.enable.noTrigger", var6.getName());
        }

        Score var7 = var4.getValueFromObjective(var5, var6);
        var7.setLocked(false);
        notifyOperators(par0, this, "commands.scoreboard.players.enable.success", var6.getName(), var5);
    }

    protected void func_175781_o(ICommandSender par0, String[] par1, int par2) throws CommandException {
        Scoreboard var4 = this.getScoreboard();
        String var5 = getEntityName(par0, par1[par2++]);
        if (var5.length() > 40) {
            throw new SyntaxErrorException("commands.scoreboard.players.name.tooLong", var5, 40);
        }

        ScoreObjective var6 = this.getObjective(par1[par2++], false);
        if (!var4.entityHasObjective(var5, var6)) {
            throw new CommandException("commands.scoreboard.players.test.notFound", var6.getName(), var5);
        }

        int var7 = par1[par2].equals("*") ? Integer.MIN_VALUE : parseInt(par1[par2]);
        par2++;
        int var8 = par2 < par1.length && !par1[par2].equals("*") ? parseInt(par1[par2], var7) : Integer.MAX_VALUE;
        Score var9 = var4.getValueFromObjective(var5, var6);
        if (var9.getScorePoints() >= var7 && var9.getScorePoints() <= var8) {
            notifyOperators(par0, this, "commands.scoreboard.players.test.success", var9.getScorePoints(), var7, var8);
        } else {
            throw new CommandException("commands.scoreboard.players.test.failed", var9.getScorePoints(), var7, var8);
        }
    }

    protected void func_175778_p(ICommandSender par0, String[] par1, int par2) throws CommandException {
        Scoreboard var4 = this.getScoreboard();
        String var5 = getEntityName(par0, par1[par2++]);
        ScoreObjective var6 = this.getObjective(par1[par2++], true);
        String var7 = par1[par2++];
        String var8 = getEntityName(par0, par1[par2++]);
        ScoreObjective var9 = this.getObjective(par1[par2], false);
        if (var5.length() > 40) {
            throw new SyntaxErrorException("commands.scoreboard.players.name.tooLong", var5, 40);
        }

        if (var8.length() > 40) {
            throw new SyntaxErrorException("commands.scoreboard.players.name.tooLong", var8, 40);
        }

        Score var10 = var4.getValueFromObjective(var5, var6);
        if (!var4.entityHasObjective(var8, var9)) {
            throw new CommandException("commands.scoreboard.players.operation.notFound", var9.getName(), var8);
        }

        Score var11 = var4.getValueFromObjective(var8, var9);
        if (var7.equals("+=")) {
            var10.setScorePoints(var10.getScorePoints() + var11.getScorePoints());
        } else if (var7.equals("-=")) {
            var10.setScorePoints(var10.getScorePoints() - var11.getScorePoints());
        } else if (var7.equals("*=")) {
            var10.setScorePoints(var10.getScorePoints() * var11.getScorePoints());
        } else if (var7.equals("/=")) {
            if (var11.getScorePoints() != 0) {
                var10.setScorePoints(var10.getScorePoints() / var11.getScorePoints());
            }
        } else if (var7.equals("%=")) {
            if (var11.getScorePoints() != 0) {
                var10.setScorePoints(var10.getScorePoints() % var11.getScorePoints());
            }
        } else if (var7.equals("=")) {
            var10.setScorePoints(var11.getScorePoints());
        } else if (var7.equals("<")) {
            var10.setScorePoints(Math.min(var10.getScorePoints(), var11.getScorePoints()));
        } else if (var7.equals(">")) {
            var10.setScorePoints(Math.max(var10.getScorePoints(), var11.getScorePoints()));
        } else {
            if (!var7.equals("><")) {
                throw new CommandException("commands.scoreboard.players.operation.invalidOperation", var7);
            }

            int var12 = var10.getScorePoints();
            var10.setScorePoints(var11.getScorePoints());
            var11.setScorePoints(var12);
        }

        notifyOperators(par0, this, "commands.scoreboard.players.operation.success");
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender par0, String[] par1, BlockPos par2) {
        if (par1.length == 1) {
            return getListOfStringsMatchingLastWord(par1, "objectives", "players", "teams");
        }

        if (par1[0].equalsIgnoreCase("objectives")) {
            if (par1.length == 2) {
                return getListOfStringsMatchingLastWord(par1, "list", "add", "remove", "setdisplay");
            }

            if (par1[1].equalsIgnoreCase("add")) {
                if (par1.length == 4) {
                    Set var4 = IScoreObjectiveCriteria.INSTANCES.keySet();
                    return getListOfStringsMatchingLastWord(par1, var4);
                }
            } else if (par1[1].equalsIgnoreCase("remove")) {
                if (par1.length == 3) {
                    return getListOfStringsMatchingLastWord(par1, this.func_147184_a(false));
                }
            } else if (par1[1].equalsIgnoreCase("setdisplay")) {
                if (par1.length == 3) {
                    return getListOfStringsMatchingLastWord(par1, Scoreboard.getDisplaySlotStrings());
                }

                if (par1.length == 4) {
                    return getListOfStringsMatchingLastWord(par1, this.func_147184_a(false));
                }
            }
        } else if (par1[0].equalsIgnoreCase("players")) {
            if (par1.length == 2) {
                return getListOfStringsMatchingLastWord(
                    par1, "set", "add", "remove", "reset", "list", "enable", "test", "operation"
                );
            }

            if (!par1[1].equalsIgnoreCase("set")
                && !par1[1].equalsIgnoreCase("add")
                && !par1[1].equalsIgnoreCase("remove")
                && !par1[1].equalsIgnoreCase("reset")) {
                if (par1[1].equalsIgnoreCase("enable")) {
                    if (par1.length == 3) {
                        return getListOfStringsMatchingLastWord(par1, MinecraftServer.getServer().getAllUsernames());
                    }

                    if (par1.length == 4) {
                        return getListOfStringsMatchingLastWord(par1, this.func_175782_e());
                    }
                } else if (!par1[1].equalsIgnoreCase("list") && !par1[1].equalsIgnoreCase("test")) {
                    if (par1[1].equalsIgnoreCase("operation")) {
                        if (par1.length == 3) {
                            return getListOfStringsMatchingLastWord(par1, this.getScoreboard().getObjectiveNames());
                        }

                        if (par1.length == 4) {
                            return getListOfStringsMatchingLastWord(par1, this.func_147184_a(true));
                        }

                        if (par1.length == 5) {
                            return getListOfStringsMatchingLastWord(
                                par1, "+=", "-=", "*=", "/=", "%=", "=", "<", ">", "><"
                            );
                        }

                        if (par1.length == 6) {
                            return getListOfStringsMatchingLastWord(par1, MinecraftServer.getServer().getAllUsernames());
                        }

                        if (par1.length == 7) {
                            return getListOfStringsMatchingLastWord(par1, this.func_147184_a(false));
                        }
                    }
                } else {
                    if (par1.length == 3) {
                        return getListOfStringsMatchingLastWord(par1, this.getScoreboard().getObjectiveNames());
                    }

                    if (par1.length == 4 && par1[1].equalsIgnoreCase("test")) {
                        return getListOfStringsMatchingLastWord(par1, this.func_147184_a(false));
                    }
                }
            } else {
                if (par1.length == 3) {
                    return getListOfStringsMatchingLastWord(par1, MinecraftServer.getServer().getAllUsernames());
                }

                if (par1.length == 4) {
                    return getListOfStringsMatchingLastWord(par1, this.func_147184_a(true));
                }
            }
        } else if (par1[0].equalsIgnoreCase("teams")) {
            if (par1.length == 2) {
                return getListOfStringsMatchingLastWord(
                    par1, "add", "remove", "join", "leave", "empty", "list", "option"
                );
            }

            if (par1[1].equalsIgnoreCase("join")) {
                if (par1.length == 3) {
                    return getListOfStringsMatchingLastWord(par1, this.getScoreboard().getTeamNames());
                }

                if (par1.length >= 4) {
                    return getListOfStringsMatchingLastWord(par1, MinecraftServer.getServer().getAllUsernames());
                }
            } else {
                if (par1[1].equalsIgnoreCase("leave")) {
                    return getListOfStringsMatchingLastWord(par1, MinecraftServer.getServer().getAllUsernames());
                }

                if (!par1[1].equalsIgnoreCase("empty")
                    && !par1[1].equalsIgnoreCase("list")
                    && !par1[1].equalsIgnoreCase("remove")) {
                    if (par1[1].equalsIgnoreCase("option")) {
                        if (par1.length == 3) {
                            return getListOfStringsMatchingLastWord(par1, this.getScoreboard().getTeamNames());
                        }

                        if (par1.length == 4) {
                            return getListOfStringsMatchingLastWord(
                                par1,
                                "color",
                                "friendlyfire",
                                "seeFriendlyInvisibles",
                                "nametagVisibility",
                                "deathMessageVisibility"
                            );
                        }

                        if (par1.length == 5) {
                            if (par1[3].equalsIgnoreCase("color")) {
                                return getListOfStringsMatchingLastWord(
                                    par1, EnumChatFormatting.getValidValues(true, false)
                                );
                            }

                            if (par1[3].equalsIgnoreCase("nametagVisibility")
                                || par1[3].equalsIgnoreCase("deathMessageVisibility")) {
                                return getListOfStringsMatchingLastWord(par1, Team.EnumVisible.func_178825_a());
                            }

                            if (par1[3].equalsIgnoreCase("friendlyfire")
                                || par1[3].equalsIgnoreCase("seeFriendlyInvisibles")) {
                                return getListOfStringsMatchingLastWord(par1, "true", "false");
                            }
                        }
                    }
                } else if (par1.length == 3) {
                    return getListOfStringsMatchingLastWord(par1, this.getScoreboard().getTeamNames());
                }
            }
        }

        return null;
    }

    protected List<String> func_147184_a(boolean par0) {
        Collection var2 = this.getScoreboard().getScoreObjectives();
        ArrayList var3 = Lists.newArrayList();

        for (ScoreObjective var5 : var2) {
            if (!par0 || !var5.getCriteria().isReadOnly()) {
                var3.add(var5.getName());
            }
        }

        return var3;
    }

    protected List<String> func_175782_e() {
        Collection var1 = this.getScoreboard().getScoreObjectives();
        ArrayList var2 = Lists.newArrayList();

        for (ScoreObjective var4 : var1) {
            if (var4.getCriteria() == IScoreObjectiveCriteria.TRIGGER) {
                var2.add(var4.getName());
            }
        }

        return var2;
    }

    @Override
    public boolean isUsernameIndex(String[] par0, int par1) {
        return !par0[0].equalsIgnoreCase("players")
            ? (par0[0].equalsIgnoreCase("teams") ? par1 == 2 : false)
            : (par0.length > 1 && par0[1].equalsIgnoreCase("operation") ? par1 == 2 || par1 == 5 : par1 == 2);
    }
}
