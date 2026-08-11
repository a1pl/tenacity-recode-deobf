package dev.tenacity;

public class C469 extends C41 {
    private String f3061 = "";

    public C469(String par0) {
        this.name = par0;
    }

    public C469(String par0, String par1) {
        this.name = par0;
        this.f3061 = par1;
    }

    public String getString() {
        return this.f3061;
    }

    public void setString(String par0) {
        this.f3061 = par0;
        C433.notifyChange();
    }

    public String getConfigValue() {
        return this.f3061;
    }
}
