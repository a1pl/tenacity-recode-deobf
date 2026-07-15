package a.core.util;

import net.minecraft.util.ChatComponentText;
import net.minecraft.util.StringUtils;

public class C149 extends C72 {
   public static final C295 hideIP = new C295("Hide scoreboard IP", true);
   public static final C295 hideServerId = new C295("Hide server ID", true);
   public static final C295 hideUsername = new C295("Hide username", true);
   public static final C466 customName = new C466("Custom name", "You");
   public static boolean enabled;

   public C149() {
      super("Streamer", C16.RENDER, "features for content creators");
      customName.addParent(hideUsername, C381.BOOLEAN_CONDITION);
      this.addSettings(hideIP, hideServerId, hideUsername, customName);
   }

   @Override
   public void onChatReceivedEvent(C236 var1) {
      if (C337.isOnHypixel() && hideServerId.isEnabled()) {
         String var2 = StringUtils.stripControlCodes(var1.message.getUnformattedText());
         if (var2.startsWith("Sending you to")) {
            String var3 = var2.replace("Sending you to ", "").replace("!", "");
            var1.message = new ChatComponentText("§aSending you to §k" + var3 + "§r§a!");
         }
      }
   }

   public static String filter(String var0) {
      if (enabled) {
         if (hideUsername.isEnabled() && mc.getSession() != null) {
            String var1 = mc.getSession().getUsername();
            if (var1 != null && !var1.trim().isEmpty() && !var1.equals("Player") && var0.contains(var1)) {
               var0 = var0.replace(var1, customName.getString().replace('&', '§'));
               String var2 = StringUtils.stripControlCodes(var0);
               if (var2.contains("You has ")) {
                  var0 = var0.replace(" has", " have");
               }

               if (var2.contains("You was ")) {
                  var0 = var0.replace("was ", "were ");
               }

               if (var2.contains("You's ")) {
                  var0 = var0.replace("'s ", "'re ");
               }
            }
         }

         if (mc.theWorld != null) {
            if (hideIP.isEnabled() && C337.isOnHypixel() && var0.startsWith("§ewww.")) {
               var0 = StringUtils.stripControlCodes(var0).replaceAll("[^A-Za-z0-9 .]", "").replace("www.hypixel.net", "§ewww.tenacity.dev");
            }

            if (hideServerId.isEnabled() && var0.startsWith("§7") && var0.contains("/") && var0.contains("  §8")) {
               var0 = var0.replace("§8", "§8§k");
            }
         }
      }

      return var0;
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
