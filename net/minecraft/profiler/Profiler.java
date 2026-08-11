package net.minecraft.profiler;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.minecraft.src.Config;
import net.optifine.Lagometer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Profiler {
    private static final Logger logger = LogManager.getLogger();
    private final List<String> sectionList = Lists.newArrayList();
    private final List<Long> timestampList = Lists.newArrayList();
    public boolean profilingEnabled;
    private String profilingSection = "";
    private final Map<String, Long> profilingMap = Maps.newHashMap();
    public boolean profilerGlobalEnabled = true;
    private boolean profilerLocalEnabled = this.profilerGlobalEnabled;
    private static final String SCHEDULED_EXECUTABLES = "scheduledExecutables";
    private static final String TICK = "tick";
    private static final String PRE_RENDER_ERRORS = "preRenderErrors";
    private static final String RENDER = "render";
    private static final String DISPLAY = "display";
    private static final int HASH_SCHEDULED_EXECUTABLES = "scheduledExecutables".hashCode();
    private static final int HASH_TICK = "tick".hashCode();
    private static final int HASH_PRE_RENDER_ERRORS = "preRenderErrors".hashCode();
    private static final int HASH_RENDER = "render".hashCode();
    private static final int HASH_DISPLAY = "display".hashCode();

    public void clearProfiling() {
        this.profilingMap.clear();
        this.profilingSection = "";
        this.sectionList.clear();
        this.profilerLocalEnabled = this.profilerGlobalEnabled;
    }

    public void startSection(String par0) {
        if (Lagometer.isActive()) {
            int var2 = par0.hashCode();
            if (var2 == HASH_SCHEDULED_EXECUTABLES && par0.equals("scheduledExecutables")) {
                Lagometer.timerScheduledExecutables.start();
            } else if (var2 == HASH_TICK && par0.equals("tick") && Config.isMinecraftThread()) {
                Lagometer.timerScheduledExecutables.end();
                Lagometer.timerTick.start();
            } else if (var2 == HASH_PRE_RENDER_ERRORS && par0.equals("preRenderErrors")) {
                Lagometer.timerTick.end();
            }
        }

        if (this.profilerLocalEnabled && this.profilingEnabled) {
            if (this.profilingSection.length() > 0) {
                this.profilingSection = this.profilingSection + ".";
            }

            this.profilingSection = this.profilingSection + par0;
            this.sectionList.add(this.profilingSection);
            this.timestampList.add(System.nanoTime());
        }
    }

    public void endSection() {
        if (this.profilerLocalEnabled && this.profilingEnabled) {
            long var1 = System.nanoTime();
            long var3 = this.timestampList.remove(this.timestampList.size() - 1);
            this.sectionList.remove(this.sectionList.size() - 1);
            long var5 = var1 - var3;
            if (this.profilingMap.containsKey(this.profilingSection)) {
                this.profilingMap.put(this.profilingSection, this.profilingMap.get(this.profilingSection) + var5);
            } else {
                this.profilingMap.put(this.profilingSection, var5);
            }

            if (var5 > 100000000L) {
                logger.warn(
                    "Something's taking too long! '"
                        + this.profilingSection
                        + "' took aprox "
                        + var5 / 1000000.0
                        + " ms"
                );
            }

            this.profilingSection = !this.sectionList.isEmpty()
                ? this.sectionList.get(this.sectionList.size() - 1)
                : "";
        }
    }

    public List<Profiler.Result> getProfilingData(String par0) {
        if (!this.profilingEnabled) {
            return null;
        }

        long var2 = this.profilingMap.containsKey("root") ? this.profilingMap.get("root") : 0L;
        long var4 = this.profilingMap.containsKey(par0) ? this.profilingMap.get(par0) : -1L;
        ArrayList var6 = Lists.newArrayList();
        if (par0.length() > 0) {
            par0 = par0 + ".";
        }

        long var7 = 0L;

        for (String var10 : this.profilingMap.keySet()) {
            if (var10.length() > par0.length() && var10.startsWith(par0) && var10.indexOf(".", par0.length() + 1) < 0) {
                var7 += this.profilingMap.get(var10);
            }
        }

        float var19 = (float)var7;
        if (var7 < var4) {
            var7 = var4;
        }

        if (var2 < var7) {
            var2 = var7;
        }

        for (String var11 : this.profilingMap.keySet()) {
            if (var11.length() > par0.length() && var11.startsWith(par0) && var11.indexOf(".", par0.length() + 1) < 0) {
                long var12 = this.profilingMap.get(var11);
                double var14 = var12 * 100.0 / var7;
                double var16 = var12 * 100.0 / var2;
                String var18 = var11.substring(par0.length());
                var6.add(new Profiler.Result(var18, var14, var16));
            }
        }

        for (String var22 : this.profilingMap.keySet()) {
            this.profilingMap.put(var22, this.profilingMap.get(var22) * 950L / 1000L);
        }

        if ((float)var7 > var19) {
            var6.add(
                new Profiler.Result(
                    "unspecified", ((float)var7 - var19) * 100.0 / var7, ((float)var7 - var19) * 100.0 / var2
                )
            );
        }

        Collections.sort(var6);
        var6.add(0, new Profiler.Result(par0, 100.0, var7 * 100.0 / var2));
        return var6;
    }

    public void endStartSection(String par0) {
        if (this.profilerLocalEnabled) {
            this.endSection();
            this.startSection(par0);
        }
    }

    public String getNameOfLastSection() {
        return this.sectionList.size() == 0 ? "[UNKNOWN]" : this.sectionList.get(this.sectionList.size() - 1);
    }

    public void startSection(Class<?> par0) {
        if (this.profilingEnabled) {
            this.startSection(par0.getSimpleName());
        }
    }

    public static final class Result implements Comparable<Profiler.Result> {
        public double field_76332_a;
        public double field_76330_b;
        public String field_76331_c;

        public Result(String par0, double par1, double par2) {
            this.field_76331_c = par0;
            this.field_76332_a = par1;
            this.field_76330_b = par2;
        }

        public int compareTo(Profiler.Result par0) {
            return par0.field_76332_a < this.field_76332_a
                ? -1
                : (par0.field_76332_a > this.field_76332_a ? 1 : par0.field_76331_c.compareTo(this.field_76331_c));
        }

        public int getColor() {
            return (this.field_76331_c.hashCode() & 11184810) + 4473924;
        }
    }
}
