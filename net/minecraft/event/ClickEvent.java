package net.minecraft.event;

import com.google.common.collect.Maps;
import java.util.Map;

public class ClickEvent {
    private final ClickEvent.Action action;
    private final String value;

    public ClickEvent(ClickEvent.Action par0, String par1) {
        this.action = par0;
        this.value = par1;
    }

    public ClickEvent.Action getAction() {
        return this.action;
    }

    public String getValue() {
        return this.value;
    }

    @Override
    public boolean equals(Object par0) {
        if (this == par0) {
            return true;
        }

        if (par0 != null && this.getClass() == par0.getClass()) {
            ClickEvent var2 = (ClickEvent)par0;
            if (this.action != var2.action) {
                return false;
            } else {
                return this.value != null ? this.value.equals(var2.value) : var2.value == null;
            }
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        return "ClickEvent{action=" + this.action + ", value='" + this.value + '\'' + '}';
    }

    @Override
    public int hashCode() {
        int var1 = this.action.hashCode();
        return 31 * var1 + (this.value != null ? this.value.hashCode() : 0);
    }

    public enum Action {
        OPEN_URL("open_url", true),
        OPEN_FILE("open_file", false),
        RUN_COMMAND("run_command", true),
        TWITCH_USER_INFO("twitch_user_info", false),
        SUGGEST_COMMAND("suggest_command", true),
        CHANGE_PAGE("change_page", true);

        private static final Map<String, ClickEvent.Action> nameMapping = Maps.newHashMap();
        private final boolean allowedInChat;
        private final String canonicalName;

        Action(String par2, boolean par3) {
            this.canonicalName = par2;
            this.allowedInChat = par3;
        }

        public boolean shouldAllowInChat() {
            return this.allowedInChat;
        }

        public String getCanonicalName() {
            return this.canonicalName;
        }

        public static ClickEvent.Action getValueByCanonicalName(String par0) {
            return nameMapping.get(par0);
        }

        static {
            for (ClickEvent.Action var3 : values()) {
                nameMapping.put(var3.getCanonicalName(), var3);
            }
        }
    }
}
