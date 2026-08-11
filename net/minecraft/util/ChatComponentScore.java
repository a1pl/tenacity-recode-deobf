package net.minecraft.util;

import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.server.MinecraftServer;

public class ChatComponentScore extends ChatComponentStyle {
    private final String name;
    private final String objective;
    private String value = "";

    public ChatComponentScore(String par0, String par1) {
        this.name = par0;
        this.objective = par1;
    }

    public String getName() {
        return this.name;
    }

    public String getObjective() {
        return this.objective;
    }

    public void setValue(String par0) {
        this.value = par0;
    }

    @Override
    public String getUnformattedTextForChat() {
        MinecraftServer var1 = MinecraftServer.getServer();
        if (var1 != null && var1.isAnvilFileSet() && StringUtils.isNullOrEmpty(this.value)) {
            Scoreboard var2 = var1.worldServerForDimension(0).getScoreboard();
            ScoreObjective var3 = var2.getObjective(this.objective);
            if (var2.entityHasObjective(this.name, var3)) {
                Score var4 = var2.getValueFromObjective(this.name, var3);
                this.setValue(String.format("%d", var4.getScorePoints()));
            } else {
                this.value = "";
            }
        }

        return this.value;
    }

    public ChatComponentScore createCopy() {
        ChatComponentScore var1 = new ChatComponentScore(this.name, this.objective);
        var1.setValue(this.value);
        var1.setChatStyle(this.getChatStyle().createShallowCopy());

        for (IChatComponent var3 : this.getSiblings()) {
            var1.appendSibling(var3.createCopy());
        }

        return var1;
    }

    @Override
    public boolean equals(Object par0) {
        if (this == par0) {
            return true;
        }

        if (!(par0 instanceof ChatComponentScore)) {
            return false;
        }

        ChatComponentScore var2 = (ChatComponentScore)par0;
        return this.name.equals(var2.name) && this.objective.equals(var2.objective) && super.equals(par0);
    }

    @Override
    public String toString() {
        return "ScoreComponent{name='"
            + this.name
            + '\''
            + "objective='"
            + this.objective
            + '\''
            + ", siblings="
            + this.siblings
            + ", style="
            + this.getChatStyle()
            + '}';
    }
}
