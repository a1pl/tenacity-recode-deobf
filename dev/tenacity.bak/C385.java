package dev.tenacity;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class C385 {
    private final List<C282> f2388 = new CopyOnWriteArrayList<>();
    private final Map<Class<? extends C121>, List<C282>> f2389 = new ConcurrentHashMap<>();

    public void register(Object par0) {
        if (!(par0 instanceof C282)) {
            throw new IllegalArgumentException("Listener must implement EventListener");
        }

        this.f2388.add((C282)par0);
        this.f2389.clear();
    }

    public void unregister(Object par0) {
        if (!(par0 instanceof C282)) {
            throw new IllegalArgumentException("Listener must implement EventListener");
        }

        this.f2388.remove((C282)par0);
        this.f2389.clear();
    }

    public void handleEvent(C121 par0) {
        Class var2 = par0.getClass();

        for (C282 var4 : this.m2415(var2)) {
            try {
                if (!par0.isCancelled() || var4.receivesCancelled(var2)) {
                    var4.onEvent(par0);
                }
            } catch (Exception var6) {
                var6.printStackTrace();
                System.err
                    .println(
                        "Error handling event "
                            + par0.getClass().getSimpleName()
                            + " for listener "
                            + var4.getClass().getSimpleName()
                    );
            }
        }
    }

    private List<C282> m2415(Class<? extends C121> par0) {
        List var2 = this.f2389.get(par0);
        if (var2 != null) {
            return var2;
        }

        ArrayList var3 = new ArrayList<>(this.f2388);
        var3.sort(Comparator.<C282>comparingInt(par1 -> par1.priorityFor(par0)).reversed());
        this.f2389.put(par0, var3);
        return var3;
    }
}
