package net.minecraft.stats;

import net.minecraft.util.IChatComponent;

public class StatBasic extends StatBase {
    public StatBasic(String par0, IChatComponent par1, IStatType par2) {
        super(par0, par1, par2);
    }

    public StatBasic(String par0, IChatComponent par1) {
        super(par0, par1);
    }

    @Override
    public StatBase registerStat() {
        super.registerStat();
        StatList.generalStats.add(this);
        return this;
    }
}
