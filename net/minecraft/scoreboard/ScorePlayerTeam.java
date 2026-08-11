package net.minecraft.scoreboard;

import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.Set;
import net.minecraft.util.EnumChatFormatting;

public class ScorePlayerTeam extends Team {
    private final Scoreboard theScoreboard;
    private final String registeredName;
    private final Set<String> membershipSet = Sets.newHashSet();
    private String teamNameSPT;
    private String namePrefixSPT = "";
    private String colorSuffix = "";
    private boolean allowFriendlyFire = true;
    private boolean canSeeFriendlyInvisibles = true;
    private Team.EnumVisible nameTagVisibility = Team.EnumVisible.ALWAYS;
    private Team.EnumVisible deathMessageVisibility = Team.EnumVisible.ALWAYS;
    private EnumChatFormatting chatFormat = EnumChatFormatting.RESET;

    public ScorePlayerTeam(Scoreboard par0, String par1) {
        this.theScoreboard = par0;
        this.registeredName = par1;
        this.teamNameSPT = par1;
    }

    @Override
    public String getRegisteredName() {
        return this.registeredName;
    }

    public String getTeamName() {
        return this.teamNameSPT;
    }

    public void setTeamName(String par0) {
        if (par0 == null) {
            throw new IllegalArgumentException("Name cannot be null");
        }

        this.teamNameSPT = par0;
        this.theScoreboard.sendTeamUpdate(this);
    }

    @Override
    public Collection<String> getMembershipCollection() {
        return this.membershipSet;
    }

    public String getColorPrefix() {
        return this.namePrefixSPT;
    }

    public void setNamePrefix(String par0) {
        if (par0 == null) {
            throw new IllegalArgumentException("Prefix cannot be null");
        }

        this.namePrefixSPT = par0;
        this.theScoreboard.sendTeamUpdate(this);
    }

    public String getColorSuffix() {
        return this.colorSuffix;
    }

    public void setNameSuffix(String par0) {
        this.colorSuffix = par0;
        this.theScoreboard.sendTeamUpdate(this);
    }

    @Override
    public String formatString(String par0) {
        return this.getColorPrefix() + par0 + this.getColorSuffix();
    }

    public static String formatPlayerName(Team par0, String par1) {
        return par0 == null ? par1 : par0.formatString(par1);
    }

    @Override
    public boolean getAllowFriendlyFire() {
        return this.allowFriendlyFire;
    }

    public void setAllowFriendlyFire(boolean par0) {
        this.allowFriendlyFire = par0;
        this.theScoreboard.sendTeamUpdate(this);
    }

    @Override
    public boolean getSeeFriendlyInvisiblesEnabled() {
        return this.canSeeFriendlyInvisibles;
    }

    public void setSeeFriendlyInvisiblesEnabled(boolean par0) {
        this.canSeeFriendlyInvisibles = par0;
        this.theScoreboard.sendTeamUpdate(this);
    }

    @Override
    public Team.EnumVisible getNameTagVisibility() {
        return this.nameTagVisibility;
    }

    @Override
    public Team.EnumVisible getDeathMessageVisibility() {
        return this.deathMessageVisibility;
    }

    public void setNameTagVisibility(Team.EnumVisible par0) {
        this.nameTagVisibility = par0;
        this.theScoreboard.sendTeamUpdate(this);
    }

    public void setDeathMessageVisibility(Team.EnumVisible par0) {
        this.deathMessageVisibility = par0;
        this.theScoreboard.sendTeamUpdate(this);
    }

    public int func_98299_i() {
        byte var1 = 0;
        if (this.getAllowFriendlyFire()) {
            var1 |= 1;
        }

        if (this.getSeeFriendlyInvisiblesEnabled()) {
            var1 |= 2;
        }

        return var1;
    }

    public void func_98298_a(int par0) {
        this.setAllowFriendlyFire((par0 & 1) > 0);
        this.setSeeFriendlyInvisiblesEnabled((par0 & 2) > 0);
    }

    public void setChatFormat(EnumChatFormatting par0) {
        this.chatFormat = par0;
    }

    public EnumChatFormatting getChatFormat() {
        return this.chatFormat;
    }
}
