package dev.tenacity;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;

public final class C36 {
    private static final Minecraft f1638 = Minecraft.getMinecraft();
    private static final List<C36.Entry> f1639 = new ArrayList<>();
    private static C36.Rotation f1640 = new C36.Rotation(0.0F, 0.0F);
    private static C36.Rotation f1641 = f1640;
    private static boolean f1642;

    private C36() {
    }

    public static C36.Request request(C36.Rotation par0) {
        return new C36.Request(par0);
    }

    public static C36.Request request(float par0, float par1) {
        return request(new C36.Rotation(par0, par1));
    }

    public static C36.Rotation lookAt(Vec3 par0, Vec3 par1) {
        double var2 = par1.xCoord - par0.xCoord;
        double var4 = par1.yCoord - par0.yCoord;
        double var6 = par1.zCoord - par0.zCoord;
        double var8 = Math.sqrt(var2 * var2 + var6 * var6);
        return new C36.Rotation(
            (float)Math.toDegrees(Math.atan2(var6, var2)) - 90.0F, (float)(-Math.toDegrees(Math.atan2(var4, var8)))
        );
    }

    public static C36.Rotation step(C36.Rotation par0, C36.Rotation par1, float par2) {
        float var3 = MathHelper.wrapAngleTo180_float(par1.f1903 - par0.f1903);
        float var4 = par1.f1904 - par0.f1904;
        float var5 = (float)Math.hypot(var3, var4);
        if (var5 <= 1.0E-4F || par2 >= var5) {
            return new C36.Rotation(par0.f1903 + var3, par1.f1904);
        }

        if (par2 <= 0.0F) {
            return par0;
        }

        float var6 = par2 / var5;
        return new C36.Rotation(par0.f1903 + var3 * var6, par0.f1904 + var4 * var6);
    }

    public static C36.Rotation snapToSensitivity(C36.Rotation par0, C36.Rotation par1, float par2) {
        float var3 = par2 * 0.6F + 0.2F;
        float var4 = var3 * var3 * var3 * 1.2F;
        if (var4 <= 0.0F) {
            return par1;
        }

        float var5 = MathHelper.wrapAngleTo180_float(par1.f1903 - par0.f1903);
        float var6 = par1.f1904 - par0.f1904;
        return new C36.Rotation(par0.f1903 + var5 - var5 % var4, par0.f1904 + var6 - var6 % var4);
    }

    public static C36.Rotation resolve(C36.Rotation par0, C36.Rotation par1, float par2, boolean par3) {
        C36.Rotation var4 = step(par0, par1, MathHelper.clamp_float(par2, 0.0F, 180.0F));
        return par3 ? snapToSensitivity(par0, var4, f1638.gameSettings.mouseSensitivity) : var4;
    }

    public static C36.Rotation calculate(C36.Request par0) {
        return resolve(f1640, par0.f2390, par0.f2395, par0.f2396);
    }

    public static C36.Rotation submit(C36.Request par0) {
        if (par0.f2393 == C36.ApplyMode.CALCULATE_ONLY) {
            return calculate(par0);
        }

        C36.Rotation var1 = calculate(par0);
        if (par0.f2391 != null) {
            for (int var2 = 0; var2 < f1639.size(); var2++) {
                if (f1639.get(var2).f1566.f2391 == par0.f2391) {
                    f1639.set(var2, new C36.Entry(par0, var1));
                    return var1;
                }
            }
        }

        f1639.add(new C36.Entry(par0, var1));
        return var1;
    }

    public static C36.Rotation getServerRotation() {
        return f1640;
    }

    public static void beginTick(float par0, float par1) {
        f1639.clear();
        f1641 = new C36.Rotation(par0, par1);
        if (!f1642) {
            f1640 = f1641;
        }
    }

    public static C36.Result resolve() {
        C36.Entry var0 = null;

        for (C36.Entry var2 : f1639) {
            if (var0 == null || var2.f1566.f2392 > var0.f1566.f2392) {
                var0 = var2;
            } else if (var2.f1566.f2392 == var0.f1566.f2392 && var2.f1566.f2391 != var0.f1566.f2391) {
                C361.LOGGER
                    .warn(
                        "Rotation priority conflict at {} between {} and {}",
                        var2.f1566.f2392,
                        m1440(var0.f1566),
                        m1440(var2.f1566)
                    );
            }
        }

        if (var0 == null) {
            f1642 = false;
            f1640 = f1641;
            return null;
        } else {
            f1642 = true;
            f1640 = var0.f1567;
            float var3 = var0.f1566.f2394 == C36.MovementMode.FOLLOW_ROTATION ? var0.f1567.f1903 : f1641.f1903;
            return new C36.Result(var0.f1567, var3, var0.f1566.f2392, var0.f1566.f2393);
        }
    }

    public static void reset() {
        f1639.clear();
        f1642 = false;
    }

    private static String m1440(C36.Request par0) {
        return par0.f2391 == null ? "anonymous" : par0.f2391.getClass().getSimpleName();
    }

    public enum ApplyMode {
        CALCULATE_ONLY,
        SILENT,
        VISIBLE;
    }

    private static final class Entry {
        private final C36.Request f1566;
        private final C36.Rotation f1567;

        private Entry(C36.Request par0, C36.Rotation par1) {
            this.f1566 = par0;
            this.f1567 = par1;
        }
    }

    public enum MovementMode {
        FOLLOW_ROTATION,
        KEEP_CLIENT;
    }

    public static final class Request {
        private final C36.Rotation f2390;
        private Object f2391;
        private int f2392;
        private C36.ApplyMode f2393 = C36.ApplyMode.SILENT;
        private C36.MovementMode f2394 = C36.MovementMode.FOLLOW_ROTATION;
        private float f2395 = 180.0F;
        private boolean f2396 = true;

        private Request(C36.Rotation par0) {
            if (par0 == null) {
                throw new IllegalArgumentException("target");
            }

            this.f2390 = par0;
        }

        public C36.Request owner(Object par0) {
            this.f2391 = par0;
            return this;
        }

        public C36.Request priority(int par0) {
            this.f2392 = par0;
            return this;
        }

        public C36.Request mode(C36.ApplyMode par0) {
            this.f2393 = par0;
            return this;
        }

        public C36.Request movement(C36.MovementMode par0) {
            this.f2394 = par0;
            return this;
        }

        public C36.Request speed(float par0) {
            this.f2395 = par0;
            return this;
        }

        public C36.Request sensitivityFix(boolean par0) {
            this.f2396 = par0;
            return this;
        }

        public C36.Rotation getTarget() {
            return this.f2390;
        }

        public Object getOwner() {
            return this.f2391;
        }

        public int getPriority() {
            return this.f2392;
        }

        public C36.ApplyMode getApplyMode() {
            return this.f2393;
        }

        public C36.MovementMode getMovementMode() {
            return this.f2394;
        }

        public float getSpeed() {
            return this.f2395;
        }

        public boolean isSensitivityFix() {
            return this.f2396;
        }
    }

    public static final class Result {
        private final C36.Rotation f2174;
        private final float f2175;
        private final int f2176;
        private final C36.ApplyMode f2177;

        private Result(C36.Rotation par0, float par1, int par2, C36.ApplyMode par3) {
            this.f2174 = par0;
            this.f2175 = par1;
            this.f2176 = par2;
            this.f2177 = par3;
        }

        public C36.Rotation getRotation() {
            return this.f2174;
        }

        public float getMovementYaw() {
            return this.f2175;
        }

        public int getPriority() {
            return this.f2176;
        }

        public C36.ApplyMode getApplyMode() {
            return this.f2177;
        }
    }

    public static final class Rotation {
        private final float f1903;
        private final float f1904;

        public Rotation(float par0, float par1) {
            this.f1903 = par0;
            this.f1904 = MathHelper.clamp_float(par1, -90.0F, 90.0F);
        }

        public float getYaw() {
            return this.f1903;
        }

        public float getPitch() {
            return this.f1904;
        }

        public C36.Rotation add(float par0, float par1) {
            return new C36.Rotation(this.f1903 + par0, this.f1904 + par1);
        }
    }
}
