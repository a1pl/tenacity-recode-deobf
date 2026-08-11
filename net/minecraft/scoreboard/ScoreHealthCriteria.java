package net.minecraft.scoreboard;

import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MathHelper;

public class ScoreHealthCriteria extends ScoreDummyCriteria {
    public ScoreHealthCriteria(String par0) {
        super(par0);
    }

    @Override
    public int setScore(List<EntityPlayer> par0) {
        float var2 = 0.0F;

        for (EntityPlayer var4 : par0) {
            var2 += var4.getHealth() + var4.getAbsorptionAmount();
        }

        if (par0.size() > 0) {
            var2 /= par0.size();
        }

        return MathHelper.ceiling_float_int(var2);
    }

    @Override
    public boolean isReadOnly() {
        return true;
    }

    @Override
    public IScoreObjectiveCriteria.EnumRenderType getRenderType() {
        return IScoreObjectiveCriteria.EnumRenderType.HEARTS;
    }
}
