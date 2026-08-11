package net.minecraft.scoreboard;

public class ScoreObjective {
    private final Scoreboard theScoreboard;
    private final String name;
    private final IScoreObjectiveCriteria objectiveCriteria;
    private IScoreObjectiveCriteria.EnumRenderType renderType;
    private String displayName;

    public ScoreObjective(Scoreboard par0, String par1, IScoreObjectiveCriteria par2) {
        this.theScoreboard = par0;
        this.name = par1;
        this.objectiveCriteria = par2;
        this.displayName = par1;
        this.renderType = par2.getRenderType();
    }

    public Scoreboard getScoreboard() {
        return this.theScoreboard;
    }

    public String getName() {
        return this.name;
    }

    public IScoreObjectiveCriteria getCriteria() {
        return this.objectiveCriteria;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public void setDisplayName(String par0) {
        this.displayName = par0;
        this.theScoreboard.onObjectiveDisplayNameChanged(this);
    }

    public IScoreObjectiveCriteria.EnumRenderType getRenderType() {
        return this.renderType;
    }

    public void setRenderType(IScoreObjectiveCriteria.EnumRenderType par0) {
        this.renderType = par0;
        this.theScoreboard.onObjectiveDisplayNameChanged(this);
    }
}
