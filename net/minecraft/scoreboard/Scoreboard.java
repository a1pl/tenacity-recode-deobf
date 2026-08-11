package net.minecraft.scoreboard;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumChatFormatting;

public class Scoreboard {
    private final Map<String, ScoreObjective> scoreObjectives = Maps.newHashMap();
    private final Map<IScoreObjectiveCriteria, List<ScoreObjective>> scoreObjectiveCriterias = Maps.newHashMap();
    private final Map<String, Map<ScoreObjective, Score>> entitiesScoreObjectives = Maps.newHashMap();
    private final ScoreObjective[] objectiveDisplaySlots = new ScoreObjective[19];
    private final Map<String, ScorePlayerTeam> teams = Maps.newHashMap();
    private final Map<String, ScorePlayerTeam> teamMemberships = Maps.newHashMap();
    private static String[] field_178823_g = null;

    public ScoreObjective getObjective(String par0) {
        return this.scoreObjectives.get(par0);
    }

    public ScoreObjective addScoreObjective(String par0, IScoreObjectiveCriteria par1) {
        if (par0.length() > 16) {
            throw new IllegalArgumentException("The objective name '" + par0 + "' is too long!");
        }

        ScoreObjective var3 = this.getObjective(par0);
        if (var3 != null) {
            throw new IllegalArgumentException("An objective with the name '" + par0 + "' already exists!");
        }

        var3 = new ScoreObjective(this, par0, par1);
        List var4 = this.scoreObjectiveCriterias.get(par1);
        if (var4 == null) {
            var4 = Lists.newArrayList();
            this.scoreObjectiveCriterias.put(par1, var4);
        }

        var4.add(var3);
        this.scoreObjectives.put(par0, var3);
        this.onScoreObjectiveAdded(var3);
        return var3;
    }

    public Collection<ScoreObjective> getObjectivesFromCriteria(IScoreObjectiveCriteria par0) {
        Collection var2 = this.scoreObjectiveCriterias.get(par0);
        return var2 == null ? Lists.newArrayList() : Lists.newArrayList(var2);
    }

    public boolean entityHasObjective(String par0, ScoreObjective par1) {
        Map var3 = this.entitiesScoreObjectives.get(par0);
        if (var3 == null) {
            return false;
        }

        Score var4 = (Score)var3.get(par1);
        return var4 != null;
    }

    public Score getValueFromObjective(String par0, ScoreObjective par1) {
        if (par0.length() > 40) {
            throw new IllegalArgumentException("The player name '" + par0 + "' is too long!");
        }

        Map var3 = this.entitiesScoreObjectives.get(par0);
        if (var3 == null) {
            var3 = Maps.newHashMap();
            this.entitiesScoreObjectives.put(par0, var3);
        }

        Score var4 = (Score)var3.get(par1);
        if (var4 == null) {
            var4 = new Score(this, par1, par0);
            var3.put(par1, var4);
        }

        return var4;
    }

    public Collection<Score> getSortedScores(ScoreObjective par0) {
        ArrayList var2 = Lists.newArrayList();

        for (Map var4 : this.entitiesScoreObjectives.values()) {
            Score var5 = (Score)var4.get(par0);
            if (var5 != null) {
                var2.add(var5);
            }
        }

        Collections.sort(var2, Score.scoreComparator);
        return var2;
    }

    public Collection<ScoreObjective> getScoreObjectives() {
        return this.scoreObjectives.values();
    }

    public Collection<String> getObjectiveNames() {
        return this.entitiesScoreObjectives.keySet();
    }

    public void removeObjectiveFromEntity(String par0, ScoreObjective par1) {
        if (par1 == null) {
            Map var3 = this.entitiesScoreObjectives.remove(par0);
            if (var3 != null) {
                this.func_96516_a(par0);
            }
        } else {
            Map var6 = this.entitiesScoreObjectives.get(par0);
            if (var6 != null) {
                Score var4 = (Score)var6.remove(par1);
                if (var6.size() < 1) {
                    Map var5 = this.entitiesScoreObjectives.remove(par0);
                    if (var5 != null) {
                        this.func_96516_a(par0);
                    }
                } else if (var4 != null) {
                    this.func_178820_a(par0, par1);
                }
            }
        }
    }

    public Collection<Score> getScores() {
        Collection var1 = this.entitiesScoreObjectives.values();
        ArrayList var2 = Lists.newArrayList();

        for (Map var4 : var1) {
            var2.addAll(var4.values());
        }

        return var2;
    }

    public Map<ScoreObjective, Score> getObjectivesForEntity(String par0) {
        Map var2 = this.entitiesScoreObjectives.get(par0);
        if (var2 == null) {
            var2 = Maps.newHashMap();
        }

        return var2;
    }

    public void removeObjective(ScoreObjective par0) {
        try {
            this.scoreObjectives.remove(par0.getName());
        } catch (Exception var5) {
        }

        for (int var2 = 0; var2 < 19; var2++) {
            if (this.getObjectiveInDisplaySlot(var2) == par0) {
                this.setObjectiveInDisplaySlot(var2, (ScoreObjective)null);
            }
        }

        List var6 = this.scoreObjectiveCriterias.get(par0.getCriteria());
        if (var6 != null) {
            var6.remove(par0);
        }

        for (Map var4 : this.entitiesScoreObjectives.values()) {
            var4.remove(par0);
        }

        this.onScoreObjectiveRemoved(par0);
    }

    public void setObjectiveInDisplaySlot(int par0, ScoreObjective par1) {
        this.objectiveDisplaySlots[par0] = par1;
    }

    public ScoreObjective getObjectiveInDisplaySlot(int par0) {
        return this.objectiveDisplaySlots[par0];
    }

    public ScorePlayerTeam getTeam(String par0) {
        return this.teams.get(par0);
    }

    public ScorePlayerTeam createTeam(String par0) {
        if (par0.length() > 16) {
            throw new IllegalArgumentException("The team name '" + par0 + "' is too long!");
        }

        ScorePlayerTeam var2 = this.getTeam(par0);
        if (var2 != null) {
            throw new IllegalArgumentException("A team with the name '" + par0 + "' already exists!");
        }

        var2 = new ScorePlayerTeam(this, par0);
        this.teams.put(par0, var2);
        this.broadcastTeamCreated(var2);
        return var2;
    }

    public void removeTeam(ScorePlayerTeam par0) {
        this.teams.remove(par0.getRegisteredName());

        for (String var3 : par0.getMembershipCollection()) {
            this.teamMemberships.remove(var3);
        }

        this.func_96513_c(par0);
    }

    public boolean addPlayerToTeam(String par0, String par1) {
        if (par0.length() > 40) {
            throw new IllegalArgumentException("The player name '" + par0 + "' is too long!");
        }

        if (!this.teams.containsKey(par1)) {
            return false;
        }

        ScorePlayerTeam var3 = this.getTeam(par1);
        if (this.getPlayersTeam(par0) != null) {
            this.removePlayerFromTeams(par0);
        }

        this.teamMemberships.put(par0, var3);
        var3.getMembershipCollection().add(par0);
        return true;
    }

    public boolean removePlayerFromTeams(String par0) {
        ScorePlayerTeam var2 = this.getPlayersTeam(par0);
        if (var2 != null) {
            this.removePlayerFromTeam(par0, var2);
            return true;
        } else {
            return false;
        }
    }

    public void removePlayerFromTeam(String par0, ScorePlayerTeam par1) {
        if (this.getPlayersTeam(par0) != par1) {
            throw new IllegalStateException(
                "Player is either on another team or not on any team. Cannot remove from team '"
                    + par1.getRegisteredName()
                    + "'."
            );
        }

        this.teamMemberships.remove(par0);
        par1.getMembershipCollection().remove(par0);
    }

    public Collection<String> getTeamNames() {
        return this.teams.keySet();
    }

    public Collection<ScorePlayerTeam> getTeams() {
        return this.teams.values();
    }

    public ScorePlayerTeam getPlayersTeam(String par0) {
        return this.teamMemberships.get(par0);
    }

    public void onScoreObjectiveAdded(ScoreObjective par0) {
    }

    public void onObjectiveDisplayNameChanged(ScoreObjective par0) {
    }

    public void onScoreObjectiveRemoved(ScoreObjective par0) {
    }

    public void func_96536_a(Score par0) {
    }

    public void func_96516_a(String par0) {
    }

    public void func_178820_a(String par0, ScoreObjective par1) {
    }

    public void broadcastTeamCreated(ScorePlayerTeam par0) {
    }

    public void sendTeamUpdate(ScorePlayerTeam par0) {
    }

    public void func_96513_c(ScorePlayerTeam par0) {
    }

    public static String getObjectiveDisplaySlot(int par0) {
        switch (par0) {
            case 0:
                return "list";
            case 1:
                return "sidebar";
            case 2:
                return "belowName";
            default:
                if (par0 >= 3 && par0 <= 18) {
                    EnumChatFormatting var1 = EnumChatFormatting.func_175744_a(par0 - 3);
                    if (var1 != null && var1 != EnumChatFormatting.RESET) {
                        return "sidebar.team." + var1.getFriendlyName();
                    }
                }

                return null;
        }
    }

    public static int getObjectiveDisplaySlotNumber(String par0) {
        if (par0.equalsIgnoreCase("list")) {
            return 0;
        }

        if (par0.equalsIgnoreCase("sidebar")) {
            return 1;
        }

        if (par0.equalsIgnoreCase("belowName")) {
            return 2;
        }

        if (par0.startsWith("sidebar.team.")) {
            String var1 = par0.substring("sidebar.team.".length());
            EnumChatFormatting var2 = EnumChatFormatting.getValueByName(var1);
            if (var2 != null && var2.getColorIndex() >= 0) {
                return var2.getColorIndex() + 3;
            }
        }

        return -1;
    }

    public static String[] getDisplaySlotStrings() {
        if (field_178823_g == null) {
            field_178823_g = new String[19];

            for (int var0 = 0; var0 < 19; var0++) {
                field_178823_g[var0] = getObjectiveDisplaySlot(var0);
            }
        }

        return field_178823_g;
    }

    public void func_181140_a(Entity par0) {
        if (par0 != null && !(par0 instanceof EntityPlayer) && !par0.isEntityAlive()) {
            String var2 = par0.getUniqueID().toString();
            this.removeObjectiveFromEntity(var2, (ScoreObjective)null);
            this.removePlayerFromTeams(var2);
        }
    }
}
