package dev.tenacity;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class C53 extends C41 {
    public final List<String> modes;
    private final HashMap<String, ArrayList<C41>> f278 = new HashMap<>();
    private String f279;
    private int f280;
    @Expose
    @SerializedName("value")
    private String currentMode;

    public C53(String par0, String par1, String... par2) {
        this.name = par0;
        this.modes = Arrays.asList(par2);
        this.f280 = this.modes.indexOf(par1);
        if (this.currentMode == null) {
            this.currentMode = par1;
        }
    }

    public String getMode() {
        return this.currentMode;
    }

    public boolean is(String par0) {
        return this.currentMode.equalsIgnoreCase(par0);
    }

    public void cycleForwards() {
        this.f280++;
        if (this.f280 > this.modes.size() - 1) {
            this.f280 = 0;
        }

        this.currentMode = this.modes.get(this.f280);
        C433.notifyChange();
    }

    public void cycleBackwards() {
        this.f280--;
        if (this.f280 < 0) {
            this.f280 = this.modes.size() - 1;
        }

        this.currentMode = this.modes.get(this.f280);
        C433.notifyChange();
    }

    public void setCurrentMode(String par0) {
        this.currentMode = par0;
        C433.notifyChange();
    }

    public String getConfigValue() {
        return this.currentMode;
    }
}
