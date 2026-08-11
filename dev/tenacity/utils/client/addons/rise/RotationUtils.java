package dev.tenacity.utils.client.addons.rise;

import dev.tenacity.Client;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;

public final class RotationUtils {
    private static final Minecraft f1638 = Minecraft.getMinecraft();
    private static final List<RotationUtils.Entry> f1639 = new ArrayList<>();
    private static RotationUtils.Rotation f1640 = new RotationUtils.Rotation(0.0F, 0.0F);
    private static RotationUtils.Rotation f1641 = f1640;
    private static boolean f1642;

    private RotationUtils() {
    }

    public static RotationUtils.Request request(RotationUtils.Rotation par0) {
        return new RotationUtils.Request(par0);
    }

    public static RotationUtils.Request request(float par0, float par1) {
        return request(new RotationUtils.Rotation(par0, par1));
    }

    public static RotationUtils.Rotation lookAt(Vec3 par0, Vec3 par1) {
        double var2 = par1.xCoord - par0.xCoord;
        double var4 = par1.yCoord - par0.yCoord;
        double var6 = par1.zCoord - par0.zCoord;
        double var8 = Math.sqrt(var2 * var2 + var6 * var6);
        return new RotationUtils.Rotation(
            (float)Math.toDegrees(Math.atan2(var6, var2)) - 90.0F, (float)(-Math.toDegrees(Math.atan2(var4, var8)))
        );
    }

    public static RotationUtils.Rotation step(RotationUtils.Rotation par0, RotationUtils.Rotation par1, float par2) {
        float var3 = MathHelper.wrapAngleTo180_float(par1.f1903 - par0.f1903);
        float var4 = par1.f1904 - par0.f1904;
        float var5 = (float)Math.hypot(var3, var4);
        if (var5 <= 1.0E-4F || par2 >= var5) {
            return new RotationUtils.Rotation(par0.f1903 + var3, par1.f1904);
        }

        if (par2 <= 0.0F) {
            return par0;
        }

        float var6 = par2 / var5;
        return new RotationUtils.Rotation(par0.f1903 + var3 * var6, par0.f1904 + var4 * var6);
    }

    public static RotationUtils.Rotation snapToSensitivity(RotationUtils.Rotation par0, RotationUtils.Rotation par1, float par2) {
        float var3 = par2 * 0.6F + 0.2F;
        float var4 = var3 * var3 * var3 * 1.2F;
        if (var4 <= 0.0F) {
            return par1;
        }

        float var5 = MathHelper.wrapAngleTo180_float(par1.f1903 - par0.f1903);
        float var6 = par1.f1904 - par0.f1904;
        return new RotationUtils.Rotation(par0.f1903 + var5 - var5 % var4, par0.f1904 + var6 - var6 % var4);
    }

    public static RotationUtils.Rotation resolve(RotationUtils.Rotation par0, RotationUtils.Rotation par1, float par2, boolean par3) {
        RotationUtils.Rotation var4 = step(par0, par1, MathHelper.clamp_float(par2, 0.0F, 180.0F));
        return par3 ? snapToSensitivity(par0, var4, f1638.gameSettings.mouseSensitivity) : var4;
    }

    public static RotationUtils.Rotation calculate(RotationUtils.Request par0) {
        return resolve(f1640, par0.f2390, par0.f2395, par0.f2396);
    }

    public static RotationUtils.Rotation submit(RotationUtils.Request par0) {
        if (par0.f2393 == RotationUtils.ApplyMode.CALCULATE_ONLY) {
            return calculate(par0);
        }

        RotationUtils.Rotation var1 = calculate(par0);
        if (par0.f2391 != null) {
            for (int var2 = 0; var2 < f1639.size(); var2++) {
                if (f1639.get(var2).f1566.f2391 == par0.f2391) {
                    f1639.set(var2, new RotationUtils.Entry(par0, var1));
                    return var1;
                }
            }
        }

        f1639.add(new RotationUtils.Entry(par0, var1));
        return var1;
    }

    public static RotationUtils.Rotation getServerRotation() {
        return f1640;
    }

    public static void beginTick(float par0, float par1) {
        f1639.clear();
        f1641 = new RotationUtils.Rotation(par0, par1);
        if (!f1642) {
            f1640 = f1641;
        }
    }

    public static RotationUtils.Result resolve() {
        RotationUtils.Entry var0 = null;

        for (RotationUtils.Entry var2 : f1639) {
            if (var0 == null || var2.f1566.f2392 > var0.f1566.f2392) {
                var0 = var2;
            } else if (var2.f1566.f2392 == var0.f1566.f2392 && var2.f1566.f2391 != var0.f1566.f2391) {
                Client.LOGGER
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
            float var3 = var0.f1566.f2394 == RotationUtils.MovementMode.FOLLOW_ROTATION ? var0.f1567.f1903 : f1641.f1903;
            return new RotationUtils.Result(var0.f1567, var3, var0.f1566.f2392, var0.f1566.f2393);
        }
    }

    public static void reset() {
        f1639.clear();
        f1642 = false;
    }

    private static String m1440(RotationUtils.Request par0) {
        return par0.f2391 == null ? "anonymous" : par0.f2391.getClass().getSimpleName();
    }

    public enum ApplyMode {
        CALCULATE_ONLY,
        SILENT,
        VISIBLE;
    }

    private static final class Entry {
        private final RotationUtils.Request f1566;
        private final RotationUtils.Rotation f1567;

        private Entry(RotationUtils.Request par0, RotationUtils.Rotation par1) {
            this.f1566 = par0;
            this.f1567 = par1;
        }
    }

    public enum MovementMode {
        FOLLOW_ROTATION,
        KEEP_CLIENT;
    }

    public static final class Request {
        private final RotationUtils.Rotation f2390;
        private Object f2391;
        private int f2392;
        private RotationUtils.ApplyMode f2393 = RotationUtils.ApplyMode.SILENT;
        private RotationUtils.MovementMode f2394 = RotationUtils.MovementMode.FOLLOW_ROTATION;
        private float f2395 = 180.0F;
        private boolean f2396 = true;

        private Request(RotationUtils.Rotation par0) {
            if (par0 == null) {
                throw new IllegalArgumentException("target");
            }

            this.f2390 = par0;
        }

        public RotationUtils.Request owner(Object par0) {
            this.f2391 = par0;
            return this;
        }

        public RotationUtils.Request priority(int par0) {
            this.f2392 = par0;
            return this;
        }

        public RotationUtils.Request mode(RotationUtils.ApplyMode par0) {
            this.f2393 = par0;
            return this;
        }

        public RotationUtils.Request movement(RotationUtils.MovementMode par0) {
            this.f2394 = par0;
            return this;
        }

        public RotationUtils.Request speed(float par0) {
            this.f2395 = par0;
            return this;
        }

        public RotationUtils.Request sensitivityFix(boolean par0) {
            this.f2396 = par0;
            return this;
        }

        public RotationUtils.Rotation getTarget() {
            return this.f2390;
        }

        public Object getOwner() {
            return this.f2391;
        }

        public int getPriority() {
            return this.f2392;
        }

        public RotationUtils.ApplyMode getApplyMode() {
            return this.f2393;
        }

        public RotationUtils.MovementMode getMovementMode() {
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
        private final RotationUtils.Rotation f2174;
        private final float f2175;
        private final int f2176;
        private final RotationUtils.ApplyMode f2177;

        private Result(RotationUtils.Rotation par0, float par1, int par2, RotationUtils.ApplyMode par3) {
            this.f2174 = par0;
            this.f2175 = par1;
            this.f2176 = par2;
            this.f2177 = par3;
        }

        public RotationUtils.Rotation getRotation() {
            return this.f2174;
        }

        public float getMovementYaw() {
            return this.f2175;
        }

        public int getPriority() {
            return this.f2176;
        }

        public RotationUtils.ApplyMode getApplyMode() {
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

        public RotationUtils.Rotation add(float par0, float par1) {
            return new RotationUtils.Rotation(this.f1903 + par0, this.f1904 + par1);
        }
    }
}
