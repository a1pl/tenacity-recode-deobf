package net.minecraft.stats;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.IJsonSerializable;
import net.minecraft.util.TupleIntJsonSerializable;

public class StatFileWriter {
    protected final Map<StatBase, TupleIntJsonSerializable> statsData = Maps.newConcurrentMap();

    public boolean hasAchievementUnlocked(Achievement par0) {
        return this.readStat(par0) > 0;
    }

    public boolean canUnlockAchievement(Achievement par0) {
        return par0.parentAchievement == null || this.hasAchievementUnlocked(par0.parentAchievement);
    }

    public int func_150874_c(Achievement par0) {
        if (this.hasAchievementUnlocked(par0)) {
            return 0;
        }

        int var2 = 0;

        for (Achievement var3 = par0.parentAchievement; var3 != null && !this.hasAchievementUnlocked(var3); var2++) {
            var3 = var3.parentAchievement;
        }

        return var2;
    }

    public void increaseStat(EntityPlayer par0, StatBase par1, int par2) {
        if (!par1.isAchievement() || this.canUnlockAchievement((Achievement)par1)) {
            this.unlockAchievement(par0, par1, this.readStat(par1) + par2);
        }
    }

    public void unlockAchievement(EntityPlayer par0, StatBase par1, int par2) {
        TupleIntJsonSerializable var4 = this.statsData.get(par1);
        if (var4 == null) {
            var4 = new TupleIntJsonSerializable();
            this.statsData.put(par1, var4);
        }

        var4.setIntegerValue(par2);
    }

    public int readStat(StatBase par0) {
        TupleIntJsonSerializable var2 = this.statsData.get(par0);
        return var2 == null ? 0 : var2.getIntegerValue();
    }

    public <T extends IJsonSerializable> T func_150870_b(StatBase par0) {
        TupleIntJsonSerializable var2 = this.statsData.get(par0);
        return var2 != null ? var2.getJsonSerializableValue() : null;
    }

    public <T extends IJsonSerializable> T func_150872_a(StatBase par0, T par1) {
        TupleIntJsonSerializable var3 = this.statsData.get(par0);
        if (var3 == null) {
            var3 = new TupleIntJsonSerializable();
            this.statsData.put(par0, var3);
        }

        var3.setJsonSerializableValue(par1);
        return (T)par1;
    }
}
