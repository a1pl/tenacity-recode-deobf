package net.optifine.util;

import java.lang.reflect.Method;
import java.util.ArrayList;
import net.minecraft.src.Config;

public class NativeMemory {
    private static LongSupplier bufferAllocatedSupplier = makeLongSupplier(
        new String[][]{
            {"sun.misc.SharedSecrets", "getJavaNioAccess", "getDirectBufferPool", "getMemoryUsed"},
            {"jdk.internal.misc.SharedSecrets", "getJavaNioAccess", "getDirectBufferPool", "getMemoryUsed"}
        }
    );
    private static LongSupplier bufferMaximumSupplier = makeLongSupplier(
        new String[][]{{"sun.misc.VM", "maxDirectMemory"}, {"jdk.internal.misc.VM", "maxDirectMemory"}}
    );

    public static long getBufferAllocated() {
        return bufferAllocatedSupplier == null ? -1L : bufferAllocatedSupplier.getAsLong();
    }

    public static long getBufferMaximum() {
        return bufferMaximumSupplier == null ? -1L : bufferMaximumSupplier.getAsLong();
    }

    private static LongSupplier makeLongSupplier(String[][] par0) {
        ArrayList var1 = new ArrayList();

        for (int var2 = 0; var2 < par0.length; var2++) {
            String[] var3 = par0[var2];

            try {
                return makeLongSupplier(var3);
            } catch (Throwable var5) {
                var1.add(var5);
            }
        }

        for (Throwable var7 : var1) {
            Config.warn("" + var7.getClass().getName() + ": " + var7.getMessage());
        }

        return null;
    }

    private static LongSupplier makeLongSupplier(String[] par0) throws Exception {
        if (par0.length < 2) {
            return null;
        }

        Class var1 = Class.forName(par0[0]);
        Method var2 = var1.getMethod(par0[1]);
        var2.setAccessible(true);
        Object var3 = null;

        for (int var4 = 2; var4 < par0.length; var4++) {
            String var5 = par0[var4];
            var3 = var2.invoke(var3);
            var2 = var3.getClass().getMethod(var5);
            var2.setAccessible(true);
        }

        final Method var7 = var2;
        final Object var8 = var3;
        return new LongSupplier() {
            private boolean disabled = false;

            @Override
            public long getAsLong() {
                if (this.disabled) {
                    return -1L;
                }

                try {
                    return (Long)var7.invoke(var8);
                } catch (Throwable var2x) {
                    Config.warn("" + var2x.getClass().getName() + ": " + var2x.getMessage());
                    this.disabled = true;
                    return -1L;
                }
            }
        };
    }
}
