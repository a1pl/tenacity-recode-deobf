package net.minecraft.scoreboard;

import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Map;

public abstract class Team {
    public boolean isSameTeam(Team par0) {
        return par0 == null ? false : this == par0;
    }

    public abstract String getRegisteredName();

    public abstract String formatString(String par0);

    public abstract boolean getSeeFriendlyInvisiblesEnabled();

    public abstract boolean getAllowFriendlyFire();

    public abstract Team.EnumVisible getNameTagVisibility();

    public abstract Collection<String> getMembershipCollection();

    public abstract Team.EnumVisible getDeathMessageVisibility();

    public enum EnumVisible {
        ALWAYS("always", 0),
        NEVER("never", 1),
        HIDE_FOR_OTHER_TEAMS("hideForOtherTeams", 2),
        HIDE_FOR_OWN_TEAM("hideForOwnTeam", 3);

        private static Map<String, Team.EnumVisible> field_178828_g = Maps.newHashMap();
        public final String internalName;
        public final int id;

        public static String[] func_178825_a() {
            return field_178828_g.keySet().toArray(new String[field_178828_g.size()]);
        }

        public static Team.EnumVisible func_178824_a(String par0) {
            return field_178828_g.get(par0);
        }

        EnumVisible(String par2, int par3) {
            this.internalName = par2;
            this.id = par3;
        }

        static {
            for (Team.EnumVisible var3 : values()) {
                field_178828_g.put(var3.internalName, var3);
            }
        }
    }
}
