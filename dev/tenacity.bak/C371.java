package dev.tenacity;

public class C371 extends C41 {
    private int f2316;

    public C371(int par0) {
        this.name = "Keybind";
        this.f2316 = par0;
    }

    public int getCode() {
        return this.f2316 == -1 ? 0 : this.f2316;
    }

    public void setCode(int par0) {
        this.f2316 = par0;
        C433.notifyChange();
    }

    public Integer getConfigValue() {
        return this.getCode();
    }
}
