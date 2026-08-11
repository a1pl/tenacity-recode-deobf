package net.minecraft.stats;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;
import net.minecraft.event.HoverEvent;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.IJsonSerializable;

public class StatBase {
    public final String statId;
    private final IChatComponent statName;
    public boolean isIndependent;
    private final IStatType type;
    private final IScoreObjectiveCriteria objectiveCriteria;
    private Class<? extends IJsonSerializable> field_150956_d;
    private static NumberFormat numberFormat = NumberFormat.getIntegerInstance(Locale.US);
    public static IStatType simpleStatType = new IStatType() {
        @Override
        public String format(int par0) {
            return StatBase.numberFormat.format(par0);
        }
    };
    private static DecimalFormat decimalFormat = new DecimalFormat("########0.00");
    public static IStatType timeStatType = new IStatType() {
        @Override
        public String format(int par0) {
            double var2 = par0 / 20.0;
            double var4 = var2 / 60.0;
            double var6 = var4 / 60.0;
            double var8 = var6 / 24.0;
            double var10 = var8 / 365.0;
            return var10 > 0.5
                ? StatBase.decimalFormat.format(var10) + " y"
                : (
                    var8 > 0.5
                        ? StatBase.decimalFormat.format(var8) + " d"
                        : (
                            var6 > 0.5
                                ? StatBase.decimalFormat.format(var6) + " h"
                                : (var4 > 0.5 ? StatBase.decimalFormat.format(var4) + " m" : var2 + " s")
                        )
                );
        }
    };
    public static IStatType distanceStatType = new IStatType() {
        @Override
        public String format(int par0) {
            double var2 = par0 / 100.0;
            double var4 = var2 / 1000.0;
            return var4 > 0.5
                ? StatBase.decimalFormat.format(var4) + " km"
                : (var2 > 0.5 ? StatBase.decimalFormat.format(var2) + " m" : par0 + " cm");
        }
    };
    public static IStatType field_111202_k = new IStatType() {
        @Override
        public String format(int par0) {
            return StatBase.decimalFormat.format(par0 * 0.1);
        }
    };

    public StatBase(String par0, IChatComponent par1, IStatType par2) {
        this.statId = par0;
        this.statName = par1;
        this.type = par2;
        this.objectiveCriteria = new ObjectiveStat(this);
        IScoreObjectiveCriteria.INSTANCES.put(this.objectiveCriteria.getName(), this.objectiveCriteria);
    }

    public StatBase(String par0, IChatComponent par1) {
        this(par0, par1, simpleStatType);
    }

    public StatBase initIndependentStat() {
        this.isIndependent = true;
        return this;
    }

    public StatBase registerStat() {
        if (StatList.oneShotStats.containsKey(this.statId)) {
            throw new RuntimeException(
                "Duplicate stat id: \""
                    + StatList.oneShotStats.get(this.statId).statName
                    + "\" and \""
                    + this.statName
                    + "\" at id "
                    + this.statId
            );
        }

        StatList.allStats.add(this);
        StatList.oneShotStats.put(this.statId, this);
        return this;
    }

    public boolean isAchievement() {
        return false;
    }

    public String format(int par0) {
        return this.type.format(par0);
    }

    public IChatComponent getStatName() {
        IChatComponent var1 = this.statName.createCopy();
        var1.getChatStyle().setColor(EnumChatFormatting.GRAY);
        var1.getChatStyle()
            .setChatHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_ACHIEVEMENT, new ChatComponentText(this.statId)));
        return var1;
    }

    public IChatComponent createChatComponent() {
        IChatComponent var1 = this.getStatName();
        IChatComponent var2 = new ChatComponentText("[").appendSibling(var1).appendText("]");
        var2.setChatStyle(var1.getChatStyle());
        return var2;
    }

    @Override
    public boolean equals(Object par0) {
        if (this == par0) {
            return true;
        } else if (par0 != null && this.getClass() == par0.getClass()) {
            StatBase var2 = (StatBase)par0;
            return this.statId.equals(var2.statId);
        } else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        return this.statId.hashCode();
    }

    @Override
    public String toString() {
        return "Stat{id="
            + this.statId
            + ", nameId="
            + this.statName
            + ", awardLocallyOnly="
            + this.isIndependent
            + ", formatter="
            + this.type
            + ", objectiveCriteria="
            + this.objectiveCriteria
            + '}';
    }

    public IScoreObjectiveCriteria getCriteria() {
        return this.objectiveCriteria;
    }

    public Class<? extends IJsonSerializable> func_150954_l() {
        return this.field_150956_d;
    }

    public StatBase func_150953_b(Class<? extends IJsonSerializable> par0) {
        this.field_150956_d = par0;
        return this;
    }
}
