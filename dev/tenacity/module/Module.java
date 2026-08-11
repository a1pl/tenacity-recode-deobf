package dev.tenacity.module;


import dev.tenacity.utils.Utils;
import dev.tenacity.ui.notifications.NotificationManager;
import dev.tenacity.ui.notifications.NotificationType;
import dev.tenacity.utils.animations.impl.EaseOutExpo;
import dev.tenacity.Client;
import dev.tenacity.config.ConfigManager;
import dev.tenacity.config.ConfigSetting;
import dev.tenacity.utils.animations.Animation;
import dev.tenacity.utils.animations.Direction;
import dev.tenacity.utils.misc.Multithreading;
import dev.tenacity.module.impl.display.NotificationsMod;
import dev.tenacity.module.impl.render.GlowESP;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ColorSetting;
import dev.tenacity.module.settings.impl.KeybindSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.MultipleBoolSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import dev.tenacity.module.settings.impl.StringSetting;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

public class Module extends BackgroundProcess implements Utils {
    @Expose
    @SerializedName("name")
    private final String name;
    private final String f400;
    private final Category f401;
    private final CopyOnWriteArrayList<Setting> f402 = new CopyOnWriteArrayList<>();
    private String f403;
    private String f404 = "";
    @Expose
    @SerializedName("toggled")
    protected boolean enabled;
    @Expose
    @SerializedName("settings")
    public ConfigSetting[] cfgSettings;
    private boolean f405;
    private final Animation f406 = new EaseOutExpo(250, 1.0).setDirection(Direction.BACKWARDS);
    public static int categoryCount;
    public static float allowedClickGuiHeight = 300.0F;
    private final KeybindSetting f407 = new KeybindSetting(0);

    public Module(String par0, Category par1, String par2) {
        this.name = par0;
        this.f401 = par1;
        this.f400 = par2;
        this.addSettings(this.f407);
    }

    public boolean isInGame() {
        return mc.theWorld != null && mc.thePlayer != null;
    }

    public void addSettings(Setting... par0) {
        this.f402.addAll(Arrays.asList(par0));
    }

    public void setToggled(boolean par0) {
        this.enabled = par0;
        if (par0) {
            this.onEnable();
        } else {
            this.onDisable();
        }

        ConfigManager.notifyChange();
    }

    public void toggleSilent() {
        this.enabled = !this.enabled;
        if (this.enabled) {
            this.onEnable();
        } else {
            this.onDisable();
        }

        ConfigManager.notifyChange();
    }

    public void toggleSilent(boolean par0) {
        this.enabled = par0;
        if (this.enabled) {
            this.onEnable();
        } else {
            this.onDisable();
        }
    }

    public void toggle() {
        this.toggleSilent();
        if (NotificationsMod.toggleNotifications.isEnabled()) {
            String var1 = "Module toggled";
            String var2 = this.getName() + " was §aenabled\r";
            String var3 = this.getName() + " was §cdisabled\r";
            switch (NotificationsMod.mode.getMode()) {
                case "Default":
                    if (NotificationsMod.onlyTitle.isEnabled()) {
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
                NotificationManager.post(NotificationType.SUCCESS, var1, var2);
            } else {
                NotificationManager.post(NotificationType.DISABLE, var1, var3);
            }
        }
    }

    public boolean hasMode() {
        return this.f403 != null;
    }

    public void setSuffix(String par0) {
        this.f403 = par0;
    }

    public String getSuffix() {
        return this.f403;
    }

    public void onEnable() {
        Client.INSTANCE.getEventProtocol().register(this);
    }

    public void onDisable() {
        if (this instanceof GlowESP) {
            GlowESP.fadeIn.setDirection(Direction.BACKWARDS);
            Multithreading.schedule(() -> Client.INSTANCE.getEventProtocol().unregister(this), 250L, TimeUnit.MILLISECONDS);
        } else {
            Client.INSTANCE.getEventProtocol().unregister(this);
        }
    }

    public void setKey(int par0) {
        this.f407.setCode(par0);
        ConfigManager.notifyChange();
    }

    public String getName() {
        return this.name;
    }

    public String getDescription() {
        return this.f400;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public int getKeybindCode() {
        return this.f407.getCode();
    }

    public NumberSetting getNumberSetting(String par0) {
        for (Setting var3 : this.f402) {
            if (var3 instanceof NumberSetting && var3.getName().equalsIgnoreCase(par0)) {
                return (NumberSetting)var3;
            }
        }

        return null;
    }

    public BooleanSetting getBooleanSetting(String par0) {
        for (Setting var3 : this.f402) {
            if (var3 instanceof BooleanSetting && var3.getName().equalsIgnoreCase(par0)) {
                return (BooleanSetting)var3;
            }
        }

        return null;
    }

    public ModeSetting getModeSetting(String par0) {
        for (Setting var3 : this.f402) {
            if (var3 instanceof ModeSetting && var3.getName().equalsIgnoreCase(par0)) {
                return (ModeSetting)var3;
            }
        }

        return null;
    }

    public StringSetting getStringSetting(String par0) {
        for (Setting var3 : this.f402) {
            if (var3 instanceof StringSetting && var3.getName().equalsIgnoreCase(par0)) {
                return (StringSetting)var3;
            }
        }

        return null;
    }

    public MultipleBoolSetting getMultiBoolSetting(String par0) {
        for (Setting var3 : this.f402) {
            if (var3 instanceof MultipleBoolSetting && var3.getName().equalsIgnoreCase(par0)) {
                return (MultipleBoolSetting)var3;
            }
        }

        return null;
    }

    public ColorSetting getColorSetting(String par0) {
        for (Setting var3 : this.f402) {
            if (var3 instanceof ColorSetting && var3.getName().equalsIgnoreCase(par0)) {
                return (ColorSetting)var3;
            }
        }

        return null;
    }

    public Category getCategory() {
        return this.f401;
    }

    public CopyOnWriteArrayList<Setting> getSettingsList() {
        return this.f402;
    }

    public String getAuthor() {
        return this.f404;
    }

    public ConfigSetting[] getCfgSettings() {
        return this.cfgSettings;
    }

    public boolean isExpanded() {
        return this.f405;
    }

    public Animation getAnimation() {
        return this.f406;
    }

    public KeybindSetting getKeybind() {
        return this.f407;
    }

    public void setAuthor(String par0) {
        this.f404 = par0;
    }

    public void setEnabled(boolean par0) {
        this.enabled = par0;
    }

    public void setCfgSettings(ConfigSetting[] par0) {
        this.cfgSettings = par0;
    }

    public void setExpanded(boolean par0) {
        this.f405 = par0;
    }
}
