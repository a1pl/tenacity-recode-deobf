package dev.tenacity.module.impl.render;


import dev.tenacity.event.impl.player.ChatReceivedEvent;
import dev.tenacity.module.Category;
import dev.tenacity.utils.server.ServerUtils;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.ParentAttribute;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.StringSetting;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.StringUtils;

public class Streamer extends Module {
    public static final BooleanSetting hideIP = new BooleanSetting("Hide scoreboard IP", true);
    public static final BooleanSetting hideServerId = new BooleanSetting("Hide server ID", true);
    public static final BooleanSetting hideUsername = new BooleanSetting("Hide username", true);
    public static final StringSetting customName = new StringSetting("Custom name", "You");
    public static boolean enabled;

    public Streamer() {
        super("Streamer", Category.RENDER, "features for content creators");
        customName.addParent(hideUsername, ParentAttribute.BOOLEAN_CONDITION);
        this.addSettings(hideIP, hideServerId, hideUsername, customName);
    }

    @Override
    public void onChatReceivedEvent(ChatReceivedEvent par0) {
        if (ServerUtils.isOnHypixel() && hideServerId.isEnabled()) {
            String var2 = StringUtils.stripControlCodes(par0.message.getUnformattedText());
            if (var2.startsWith("Sending you to")) {
                String var3 = var2.replace("Sending you to ", "").replace("!", "");
                par0.message = new ChatComponentText("§aSending you to §k" + var3 + "§r§a!");
            }
        }
    }

    public static String filter(String par0) {
        if (enabled) {
            if (hideUsername.isEnabled() && mc.getSession() != null) {
                String var1 = mc.getSession().getUsername();
                if (var1 != null && !var1.trim().isEmpty() && !var1.equals("Player") && par0.contains(var1)) {
                    par0 = par0.replace(var1, customName.getString().replace('&', '§'));
                    String var2 = StringUtils.stripControlCodes(par0);
                    if (var2.contains("You has ")) {
                        par0 = par0.replace(" has", " have");
                    }

                    if (var2.contains("You was ")) {
                        par0 = par0.replace("was ", "were ");
                    }

                    if (var2.contains("You's ")) {
                        par0 = par0.replace("'s ", "'re ");
                    }
                }
            }

            if (mc.theWorld != null) {
                if (hideIP.isEnabled() && ServerUtils.isOnHypixel() && par0.startsWith("§ewww.")) {
                    par0 = StringUtils.stripControlCodes(par0)
                        .replaceAll("[^A-Za-z0-9 .]", "")
                        .replace("www.hypixel.net", "§ewww.tenacity.dev");
                }

                if (hideServerId.isEnabled() && par0.startsWith("§7") && par0.contains("/") && par0.contains("  §8")) {
                    par0 = par0.replace("§8", "§8§k");
                }
            }
        }

        return par0;
    }

    @Override
    public void onEnable() {
        enabled = true;
        super.onEnable();
    }

    @Override
    public void onDisable() {
        enabled = false;
        super.onDisable();
    }
}
