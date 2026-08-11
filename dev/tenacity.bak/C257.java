package dev.tenacity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class C257<T extends C73> {
    protected final T parent;
    protected final String name;
    private final List<C41> f1554 = new ArrayList<>();

    public C257(String par0, T par1) {
        this.name = par0;
        this.parent = (T)par1;
    }

    public String getName() {
        return this.name;
    }

    public List<C41> getSettings() {
        return this.f1554;
    }

    protected void addSettings(C41... par0) {
        this.f1554.addAll(Arrays.asList(par0));
        this.parent.addSettings(par0);
    }

    public void onEnable() {
    }

    public void onDisable() {
    }

    public void onMotionEvent(C108 par0) {
    }

    public void onStrafeEvent(C356 par0) {
    }

    public void onMoveInputEvent(C467 par0) {
    }

    public void onSafeWalkEvent(C244 par0) {
    }
}
