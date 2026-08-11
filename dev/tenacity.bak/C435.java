package dev.tenacity;

import java.util.concurrent.CopyOnWriteArrayList;

public class C435 {
    private static float f2692 = 2.0F;
    private static final CopyOnWriteArrayList<C245> f2693 = new CopyOnWriteArrayList<>();

    public static void post(C134 par0, String par1, String par2) {
        m2762(new C245(par0, par1, par2));
    }

    public static void post(C134 par0, String par1, String par2, float par3) {
        m2762(new C245(par0, par1, par2, par3));
    }

    private static void m2762(C245 par0) {
        if (C361.INSTANCE.isEnabled(C388.class)) {
            f2693.add(par0);
        }
    }

    public static float getToggleTime() {
        return f2692;
    }

    public static void setToggleTime(float par0) {
        f2692 = par0;
    }

    public static CopyOnWriteArrayList<C245> getNotifications() {
        return f2693;
    }
}
