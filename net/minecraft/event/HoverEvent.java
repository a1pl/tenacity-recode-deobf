package net.minecraft.event;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.util.IChatComponent;

public class HoverEvent {
    private final HoverEvent.Action action;
    private final IChatComponent value;

    public HoverEvent(HoverEvent.Action par0, IChatComponent par1) {
        this.action = par0;
        this.value = par1;
    }

    public HoverEvent.Action getAction() {
        return this.action;
    }

    public IChatComponent getValue() {
        return this.value;
    }

    @Override
    public boolean equals(Object par0) {
        if (this == par0) {
            return true;
        }

        if (par0 != null && this.getClass() == par0.getClass()) {
            HoverEvent var2 = (HoverEvent)par0;
            if (this.action != var2.action) {
                return false;
            }

            if (this.value != null) {
                if (!this.value.equals(var2.value)) {
                    return false;
                }
            } else if (var2.value != null) {
                return false;
            }

            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        return "HoverEvent{action=" + this.action + ", value='" + this.value + '\'' + '}';
    }

    @Override
    public int hashCode() {
        int var1 = this.action.hashCode();
        return 31 * var1 + (this.value != null ? this.value.hashCode() : 0);
    }

    public enum Action {
        SHOW_TEXT("show_text", true),
        SHOW_ACHIEVEMENT("show_achievement", true),
        SHOW_ITEM("show_item", true),
        SHOW_ENTITY("show_entity", true);

        private static final Map<String, HoverEvent.Action> nameMapping = Maps.newHashMap();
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

        public static HoverEvent.Action getValueByCanonicalName(String par0) {
            return nameMapping.get(par0);
        }

        static {
            for (HoverEvent.Action var3 : values()) {
                nameMapping.put(var3.getCanonicalName(), var3);
            }
        }
    }
}
