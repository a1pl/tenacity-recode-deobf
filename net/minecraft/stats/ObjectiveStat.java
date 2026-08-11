package net.minecraft.stats;

import net.minecraft.scoreboard.ScoreDummyCriteria;

public class ObjectiveStat extends ScoreDummyCriteria {
    private final StatBase stat;

    public ObjectiveStat(StatBase par0) {
        super(par0.statId);
        this.stat = par0;
    }
}
