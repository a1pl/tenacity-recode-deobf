package a.core.render.colors;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

public class C72 extends C425 implements C387 {
   @Expose
   @SerializedName("name")
   private final String name;
   private final String f365;
   private final C16 f366;
   private final CopyOnWriteArrayList<C41> f367 = new CopyOnWriteArrayList<>();
   private String f368;
   private String f369 = "";
   @Expose
   @SerializedName("toggled")
   protected boolean enabled;
   @Expose
   @SerializedName("settings")
   public C340[] cfgSettings;
   private boolean f370;
   private final C148 f371 = new C324(250, 1.0).setDirection(C155.BACKWARDS);
   public static int categoryCount;
   public static float allowedClickGuiHeight = 300.0F;
   private final C369 f372 = new C369(0);

   public C72(String var1, C16 var2, String var3) {
      this.name = var1;
      this.f366 = var2;
      this.f365 = var3;
      this.addSettings(this.f372);
   }

   public boolean isInGame() {
      return mc.theWorld != null && mc.thePlayer != null;
   }

   public void addSettings(C41... var1) {
      this.f367.addAll(Arrays.asList(var1));
   }

   public void setToggled(boolean var1) {
      this.enabled = var1;
      if (var1) {
         this.onEnable();
      } else {
         this.onDisable();
      }

      C430.notifyChange();
   }

   public void toggleSilent() {
      this.enabled = !this.enabled;
      if (this.enabled) {
         this.onEnable();
      } else {
         this.onDisable();
      }

      C430.notifyChange();
   }

   public void toggleSilent(boolean var1) {
      this.enabled = var1;
      if (this.enabled) {
         this.onEnable();
      } else {
         this.onDisable();
      }
   }

   public void toggle() {
      this.toggleSilent();
      if (C386.toggleNotifications.isEnabled()) {
         String var1 = "Module toggled";
         String var2 = this.getName() + " was §aenabled\r";
         String var3 = this.getName() + " was §cdisabled\r";
         String var4 = C386.mode.getMode();
         switch (var4) {
            case "Default":
               if (C386.onlyTitle.isEnabled()) {
                  var1 = this.getName() + " toggled";
               }
               break;
            case "SuicideX":
               if (this.isEnabled()) {
                  var1 = "Enabled Module " + this.getName() + ". PogO";
               } else {
                  var1 = "Disabled Module " + this.getName() + ". :/";
               }

               var3 = "";
               var2 = "";
         }

         if (this.enabled) {
            C432.post(C134.SUCCESS, var1, var2);
         } else {
            C432.post(C134.DISABLE, var1, var3);
         }
      }
   }

   public boolean hasMode() {
      return this.f368 != null;
   }

   public void setSuffix(String var1) {
      this.f368 = var1;
   }

   public String getSuffix() {
      return this.f368;
   }

   public void onEnable() {
      C359.INSTANCE.getEventProtocol().register(this);
   }

   public void onDisable() {
      if (this instanceof C203) {
         C203.fadeIn.setDirection(C155.BACKWARDS);
         C92.schedule(() -> C359.INSTANCE.getEventProtocol().unregister(this), 250L, TimeUnit.MILLISECONDS);
      } else {
         C359.INSTANCE.getEventProtocol().unregister(this);
      }
   }

   public void setKey(int var1) {
      this.f372.setCode(var1);
      C430.notifyChange();
   }

   public String getName() {
      return this.name;
   }

   public String getDescription() {
      return this.f365;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public int getKeybindCode() {
      return this.f372.getCode();
   }

   public C60 getNumberSetting(String var1) {
      for (C41 var3 : this.f367) {
         if (var3 instanceof C60 && var3.getName().equalsIgnoreCase(var1)) {
            return (C60)var3;
         }
      }

      return null;
   }

   public C295 getBooleanSetting(String var1) {
      for (C41 var3 : this.f367) {
         if (var3 instanceof C295 && var3.getName().equalsIgnoreCase(var1)) {
            return (C295)var3;
         }
      }

      return null;
   }

   public C52 getModeSetting(String var1) {
      for (C41 var3 : this.f367) {
         if (var3 instanceof C52 && var3.getName().equalsIgnoreCase(var1)) {
            return (C52)var3;
         }
      }

      return null;
   }

   public C466 getStringSetting(String var1) {
      for (C41 var3 : this.f367) {
         if (var3 instanceof C466 && var3.getName().equalsIgnoreCase(var1)) {
            return (C466)var3;
         }
      }

      return null;
   }

   public C214 getMultiBoolSetting(String var1) {
      for (C41 var3 : this.f367) {
         if (var3 instanceof C214 && var3.getName().equalsIgnoreCase(var1)) {
            return (C214)var3;
         }
      }

      return null;
   }

   public C96 getColorSetting(String var1) {
      for (C41 var3 : this.f367) {
         if (var3 instanceof C96 && var3.getName().equalsIgnoreCase(var1)) {
            return (C96)var3;
         }
      }

      return null;
   }

   public C16 getCategory() {
      return this.f366;
   }

   public CopyOnWriteArrayList<C41> getSettingsList() {
      return this.f367;
   }

   public String getAuthor() {
      return this.f369;
   }

   public C340[] getCfgSettings() {
      return this.cfgSettings;
   }

   public boolean isExpanded() {
      return this.f370;
   }

   public C148 getAnimation() {
      return this.f371;
   }

   public C369 getKeybind() {
      return this.f372;
   }

   public void setAuthor(String var1) {
      this.f369 = var1;
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public void setCfgSettings(C340[] var1) {
      this.cfgSettings = var1;
   }

   public void setExpanded(boolean var1) {
      this.f370 = var1;
   }
}
