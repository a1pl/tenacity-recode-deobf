package net.optifine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DynamicLightsMap {
    private Map<Integer, DynamicLight> map = new HashMap<>();
    private List<DynamicLight> list = new ArrayList<>();
    private boolean dirty = false;

    public DynamicLight put(int par0, DynamicLight par1) {
        DynamicLight var3 = this.map.put(par0, par1);
        this.setDirty();
        return var3;
    }

    public DynamicLight get(int par0) {
        return this.map.get(par0);
    }

    public int size() {
        return this.map.size();
    }

    public DynamicLight remove(int par0) {
        DynamicLight var2 = this.map.remove(par0);
        if (var2 != null) {
            this.setDirty();
        }

        return var2;
    }

    public void clear() {
        this.map.clear();
        this.list.clear();
        this.setDirty();
    }

    private void setDirty() {
        this.dirty = true;
    }

    public List<DynamicLight> valueList() {
        if (this.dirty) {
            this.list.clear();
            this.list.addAll(this.map.values());
            this.dirty = false;
        }

        return this.list;
    }
}
