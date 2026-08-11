package net.minecraft.scoreboard;

import java.util.Comparator;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;

public class Score {
    public static final Comparator<Score> scoreComparator = new Comparator<Score>() {
        public int compare(Score par0, Score par1) {
            return par0.getScorePoints() > par1.getScorePoints()
                ? 1
                : (
                    par0.getScorePoints() < par1.getScorePoints()
                        ? -1
                        : par1.getPlayerName().compareToIgnoreCase(par0.getPlayerName())
                );
        }
    };
    private final Scoreboard theScoreboard;
    private final ScoreObjective theScoreObjective;
    private final String scorePlayerName;
    private int scorePoints;
    private boolean locked;
    private boolean forceUpdate;

    public Score(Scoreboard par0, ScoreObjective par1, String par2) {
        this.theScoreboard = par0;
        this.theScoreObjective = par1;
        this.scorePlayerName = par2;
        this.forceUpdate = true;
    }

    public void increseScore(int par0) {
        if (this.theScoreObjective.getCriteria().isReadOnly()) {
            throw new IllegalStateException("Cannot modify read-only score");
        }

        this.setScorePoints(this.getScorePoints() + par0);
    }

    public void decreaseScore(int par0) {
        if (this.theScoreObjective.getCriteria().isReadOnly()) {
            throw new IllegalStateException("Cannot modify read-only score");
        }

        this.setScorePoints(this.getScorePoints() - par0);
    }

    public void func_96648_a() {
        if (this.theScoreObjective.getCriteria().isReadOnly()) {
            throw new IllegalStateException("Cannot modify read-only score");
        }

        this.increseScore(1);
    }

    public int getScorePoints() {
        return this.scorePoints;
    }

    public void setScorePoints(int par0) {
        int var2 = this.scorePoints;
        this.scorePoints = par0;
        if (var2 != par0 || this.forceUpdate) {
            this.forceUpdate = false;
            this.getScoreScoreboard().func_96536_a(this);
        }
    }

    public ScoreObjective getObjective() {
        return this.theScoreObjective;
    }

    public String getPlayerName() {
        return this.scorePlayerName;
    }

    public Scoreboard getScoreScoreboard() {
        return this.theScoreboard;
    }

    public boolean isLocked() {
        return this.locked;
    }

    public void setLocked(boolean par0) {
        this.locked = par0;
    }

    public void func_96651_a(List<EntityPlayer> par0) {
        this.setScorePoints(this.theScoreObjective.getCriteria().setScore(par0));
    }
}
