package dev.tenacity;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

public class C73 extends C428 implements C389 {
    @Expose
    @SerializedName("name")
    private final String name;
    private final String f400;
    private final C16 f401;
    private final CopyOnWriteArrayList<C41> f402 = new CopyOnWriteArrayList<>();
    private String f403;
    private String f404 = "";
    @Expose
    @SerializedName("toggled")
    protected boolean enabled;
    @Expose
    @SerializedName("settings")
    public C342[] cfgSettings;
    private boolean f405;
    private final C148 f406 = new C326(250, 1.0).setDirection(C155.BACKWARDS);
    public static int categoryCount;
    public static float allowedClickGuiHeight = 300.0F;
    private final C371 f407 = new C371(0);

    public C73(String par0, C16 par1, String par2) {
        this.name = par0;
        this.f401 = par1;
        this.f400 = par2;
        this.addSettings(this.f407);
    }

    public boolean isInGame() {
        return mc.theWorld != null && mc.thePlayer != null;
    }

    public void addSettings(C41... par0) {
        this.f402.addAll(Arrays.asList(par0));
    }

    public void setToggled(boolean par0) {
        this.enabled = par0;
        if (par0) {
            this.onEnable();
        } else {
            this.onDisable();
        }

        C433.notifyChange();
    }

    public void toggleSilent() {
        this.enabled = !this.enabled;
        if (this.enabled) {
            this.onEnable();
        } else {
            this.onDisable();
        }

        C433.notifyChange();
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
        if (C388.toggleNotifications.isEnabled()) {
            String var1 = "Module toggled";
            String var2 = this.getName() + " was §aenabled\r";
            String var3 = this.getName() + " was §cdisabled\r";
            switch (C388.mode.getMode()) {
                case "Default":
                    if (C388.onlyTitle.isEnabled()) {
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
                C435.post(C134.SUCCESS, var1, var2);
            } else {
                C435.post(C134.DISABLE, var1, var3);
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
        C361.INSTANCE.getEventProtocol().register(this);
    }

    public void onDisable() {
        if (this instanceof C205) {
            C205.fadeIn.setDirection(C155.BACKWARDS);
            C93.schedule(() -> C361.INSTANCE.getEventProtocol().unregister(this), 250L, TimeUnit.MILLISECONDS);
        } else {
            C361.INSTANCE.getEventProtocol().unregister(this);
        }
    }

    public void setKey(int par0) {
        this.f407.setCode(par0);
        C433.notifyChange();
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

    public C61 getNumberSetting(String par0) {
        for (C41 var3 : this.f402) {
            if (var3 instanceof C61 && var3.getName().equalsIgnoreCase(par0)) {
                return (C61)var3;
            }
        }

        return null;
    }

    public C297 getBooleanSetting(String par0) {
        for (C41 var3 : this.f402) {
            if (var3 instanceof C297 && var3.getName().equalsIgnoreCase(par0)) {
                return (C297)var3;
            }
        }

        return null;
    }

    public C53 getModeSetting(String par0) {
        for (C41 var3 : this.f402) {
            if (var3 instanceof C53 && var3.getName().equalsIgnoreCase(par0)) {
                return (C53)var3;
            }
        }

        return null;
    }

    public C469 getStringSetting(String par0) {
        for (C41 var3 : this.f402) {
            if (var3 instanceof C469 && var3.getName().equalsIgnoreCase(par0)) {
                return (C469)var3;
            }
        }

        return null;
    }

    public C216 getMultiBoolSetting(String par0) {
        for (C41 var3 : this.f402) {
            if (var3 instanceof C216 && var3.getName().equalsIgnoreCase(par0)) {
                return (C216)var3;
            }
        }

        return null;
    }

    public C97 getColorSetting(String par0) {
        for (C41 var3 : this.f402) {
            if (var3 instanceof C97 && var3.getName().equalsIgnoreCase(par0)) {
                return (C97)var3;
            }
        }

        return null;
    }

    public C16 getCategory() {
        return this.f401;
    }

    public CopyOnWriteArrayList<C41> getSettingsList() {
        return this.f402;
    }

    public String getAuthor() {
        return this.f404;
    }

    public C342[] getCfgSettings() {
        return this.cfgSettings;
    }

    public boolean isExpanded() {
        return this.f405;
    }

    public C148 getAnimation() {
        return this.f406;
    }

    public C371 getKeybind() {
        return this.f407;
    }

    public void setAuthor(String par0) {
        this.f404 = par0;
    }

    public void setEnabled(boolean par0) {
        this.enabled = par0;
    }

    public void setCfgSettings(C342[] par0) {
        this.cfgSettings = par0;
    }

    public void setExpanded(boolean par0) {
        this.f405 = par0;
    }
}
