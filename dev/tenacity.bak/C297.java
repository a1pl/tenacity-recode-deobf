package dev.tenacity;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class C297 extends C41 {
    @Expose
    @SerializedName("name")
    private boolean state;

    public C297(String par0, boolean par1) {
        this.name = par0;
        this.state = par1;
    }

    public boolean isEnabled() {
        return this.state;
    }

    public void toggle() {
        this.setState(!this.isEnabled());
    }

    public void setState(boolean par0) {
        this.state = par0;
        C433.notifyChange();
    }

    public Boolean getConfigValue() {
        return this.isEnabled();
    }
}
