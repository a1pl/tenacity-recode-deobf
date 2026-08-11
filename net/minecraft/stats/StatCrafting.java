package net.minecraft.stats;

import net.minecraft.item.Item;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.util.IChatComponent;

public class StatCrafting extends StatBase {
    private final Item field_150960_a;

    public StatCrafting(String par0, String par1, IChatComponent par2, Item par3) {
        super(par0 + par1, par2);
        this.field_150960_a = par3;
        int var5 = Item.getIdFromItem(par3);
        if (var5 != 0) {
            IScoreObjectiveCriteria.INSTANCES.put(par0 + var5, this.getCriteria());
        }
    }

    public Item func_150959_a() {
        return this.field_150960_a;
    }
}
