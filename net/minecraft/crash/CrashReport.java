package net.minecraft.crash;

import com.google.common.collect.Lists;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.management.ManagementFactory;
import java.lang.management.RuntimeMXBean;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import net.minecraft.util.ReportedException;
import net.minecraft.world.gen.layer.IntCache;
import net.optifine.CrashReporter;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CrashReport {
    private static final Logger logger = LogManager.getLogger();
    private final String description;
    private final Throwable cause;
    private final CrashReportCategory theReportCategory = new CrashReportCategory(this, "System Details");
    private final List<CrashReportCategory> crashReportSections = Lists.newArrayList();
    private File crashReportFile;
    private boolean firstCategoryInCrashReport = true;
    private StackTraceElement[] stacktrace = new StackTraceElement[0];
    private boolean reported = false;

    public CrashReport(String par0, Throwable par1) {
        this.description = par0;
        this.cause = par1;
        this.populateEnvironment();
    }

    private void populateEnvironment() {
        this.theReportCategory.addCrashSectionCallable("Minecraft Version", () -> "1.8.9");
        this.theReportCategory
            .addCrashSectionCallable(
                "Operating System",
                () -> System.getProperty("os.name")
                    + " ("
                    + System.getProperty("os.arch")
                    + ") version "
                    + System.getProperty("os.version")
            );
        this.theReportCategory
            .addCrashSectionCallable(
                "Java Version", () -> System.getProperty("java.tenacity.version") + ", " + System.getProperty("java.tenacity.vendor")
            );
        this.theReportCategory
            .addCrashSectionCallable(
                "Java VM Version",
                () -> System.getProperty("java.tenacity.vm.name")
                    + " ("
                    + System.getProperty("java.tenacity.vm.info")
                    + "), "
                    + System.getProperty("java.tenacity.vm.vendor")
            );
        this.theReportCategory
            .addCrashSectionCallable(
                "Memory",
                () -> {
                    Runtime var0 = Runtime.getRuntime();
                    long var1 = var0.maxMemory();
                    long var3 = var0.totalMemory();
                    long var5 = var0.freeMemory();
                    long var7 = var1 / 1024L / 1024L;
                    long var9 = var3 / 1024L / 1024L;
                    long var11 = var5 / 1024L / 1024L;
                    return var5
                        + " bytes ("
                        + var11
                        + " MB) / "
                        + var3
                        + " bytes ("
                        + var9
                        + " MB) up to "
                        + var1
                        + " bytes ("
                        + var7
                        + " MB)";
                }
            );
        this.theReportCategory.addCrashSectionCallable("JVM Flags", () -> {
            RuntimeMXBean var0 = ManagementFactory.getRuntimeMXBean();
            List var1 = var0.getInputArguments();
            int var2 = 0;
            StringBuilder var3 = new StringBuilder();

            for (String var5 : var1) {
                if (var5.startsWith("-X")) {
                    if (var2++ > 0) {
                        var3.append(" ");
                    }

                    var3.append(var5);
                }
            }

            return String.format("%d total; %s", var2, var3);
        });
        this.theReportCategory.addCrashSectionCallable("IntCache", IntCache::getCacheSizes);
    }

    public String getDescription() {
        return this.description;
    }

    public Throwable getCrashCause() {
        return this.cause;
    }

    public void getSectionsInStringBuilder(StringBuilder par0) {
        if ((this.stacktrace == null || this.stacktrace.length <= 0) && this.crashReportSections.size() > 0) {
            this.stacktrace = (StackTraceElement[])ArrayUtils.subarray(
                this.crashReportSections.get(0).getStackTrace(), 0, 1
            );
        }

        if (this.stacktrace != null && this.stacktrace.length > 0) {
            par0.append("-- Head --\n");
            par0.append("Stacktrace:\n");

            for (StackTraceElement var5 : this.stacktrace) {
                par0.append("\t").append("at ").append(var5.toString());
                par0.append("\n");
            }

            par0.append("\n");
        }

        for (CrashReportCategory var7 : this.crashReportSections) {
            var7.appendToStringBuilder(par0);
            par0.append("\n\n");
        }

        this.theReportCategory.appendToStringBuilder(par0);
    }

    public String getCauseStackTraceOrString() {
        StringWriter var1 = null;
        PrintWriter var2 = null;
        Throwable var3 = this.cause;
        if (var3.getMessage() == null) {
            if (var3 instanceof NullPointerException) {
                var3 = new NullPointerException(this.description);
            } else if (var3 instanceof StackOverflowError) {
                var3 = new StackOverflowError(this.description);
            } else if (var3 instanceof OutOfMemoryError) {
                var3 = new OutOfMemoryError(this.description);
            }

            var3.setStackTrace(this.cause.getStackTrace());
        }

        String var4 = var3.toString();

        try {
            var1 = new StringWriter();
            var2 = new PrintWriter(var1);
            var3.printStackTrace(var2);
            var4 = var1.toString();
        } finally {
            IOUtils.closeQuietly(var1);
            IOUtils.closeQuietly(var2);
        }

        return var4;
    }

    public String getCompleteReport() {
        if (!this.reported) {
            this.reported = true;
            CrashReporter.onCrashReport(this, this.theReportCategory);
        }

        StringBuilder var1 = new StringBuilder();
        var1.append("---- Minecraft Crash Report ----\n");
        var1.append("// ");
        var1.append(getWittyComment());
        var1.append("\n\n");
        var1.append("Time: ");
        var1.append(new SimpleDateFormat().format(new Date()));
        var1.append("\n");
        var1.append("Description: ");
        var1.append(this.description);
        var1.append("\n\n");
        var1.append(this.getCauseStackTraceOrString());
        var1.append("\n\nA detailed walkthrough of the error, its code path and all known details is as follows:\n");

        for (int var2 = 0; var2 < 87; var2++) {
            var1.append("-");
        }

        var1.append("\n\n");
        this.getSectionsInStringBuilder(var1);
        return var1.toString();
    }

    public File getFile() {
        return this.crashReportFile;
    }

    public boolean saveToFile(File par0) {
        if (this.crashReportFile != null) {
            return false;
        }

        if (par0.getParentFile() != null) {
            par0.getParentFile().mkdirs();
        }

        try {
            FileWriter var2 = new FileWriter(par0);
            var2.write(this.getCompleteReport());
            var2.close();
            this.crashReportFile = par0;
            return true;
        } catch (Throwable var3) {
            logger.error("Could not save crash report to " + par0, var3);
            return false;
        }
    }

    public CrashReportCategory getCategory() {
        return this.theReportCategory;
    }

    public CrashReportCategory makeCategory(String par0) {
        return this.makeCategoryDepth(par0, 1);
    }

    public CrashReportCategory makeCategoryDepth(String par0, int par1) {
        CrashReportCategory var3 = new CrashReportCategory(this, par0);
        if (this.firstCategoryInCrashReport) {
            int var4 = var3.getPrunedStackTrace(par1);
            StackTraceElement[] var5 = this.cause.getStackTrace();
            StackTraceElement var6 = null;
            StackTraceElement var7 = null;
            int var8 = var5.length - var4;
            if (var8 < 0) {
                System.out.println("Negative index in crash report handler (" + var5.length + "/" + var4 + ")");
            }

            if (0 <= var8 && var8 < var5.length) {
                var6 = var5[var8];
                if (var5.length + 1 - var4 < var5.length) {
                    var7 = var5[var5.length + 1 - var4];
                }
            }

            this.firstCategoryInCrashReport = var3.firstTwoElementsOfStackTraceMatch(var6, var7);
            if (var4 > 0 && !this.crashReportSections.isEmpty()) {
                CrashReportCategory var9 = this.crashReportSections.get(this.crashReportSections.size() - 1);
                var9.trimStackTraceEntriesFromBottom(var4);
            } else if (var5.length >= var4 && 0 <= var8 && var8 < var5.length) {
                this.stacktrace = new StackTraceElement[var8];
                System.arraycopy(var5, 0, this.stacktrace, 0, this.stacktrace.length);
            } else {
                this.firstCategoryInCrashReport = false;
            }
        }

        this.crashReportSections.add(var3);
        return var3;
    }

    private static String getWittyComment() {
        String[] var0 = new String[]{
            "Who set us up the TNT?",
            "Everything's going to plan. No, really, that was supposed to happen.",
            "Uh... Did I do that?",
            "Oops.",
            "Why did you do that?",
            "I feel sad now :(",
            "My bad.",
            "I'm sorry, Dave.",
            "I let you down. Sorry :(",
            "On the bright side, I bought you a teddy bear!",
            "Daisy, daisy...",
            "Oh - I know what I did wrong!",
            "Hey, that tickles! Hehehe!",
            "I blame Dinnerbone.",
            "You should try our sister game, Minceraft!",
            "Don't be sad. I'll do better next time, I promise!",
            "Don't be sad, have a hug! <3",
            "I just don't know what went wrong :(",
            "Shall we play a game?",
            "Quite honestly, I wouldn't worry myself about that.",
            "I bet Cylons wouldn't have this problem.",
            "Sorry :(",
            "Surprise! Haha. Well, this is awkward.",
            "Would you like a cupcake?",
            "Hi. I'm Minecraft, and I'm a crashaholic.",
            "Ooh. Shiny.",
            "This doesn't make any sense!",
            "Why is it breaking :(",
            "Don't do that.",
            "Ouch. That hurt :(",
            "You're mean.",
            "This is a token for 1 free hug. Redeem at your nearest Mojangsta: [~~HUG~~]",
            "There are four lights!",
            "But it works on my machine."
        };

        try {
            return var0[(int)(System.nanoTime() % var0.length)];
        } catch (Throwable var2) {
            return "Witty comment unavailable :(";
        }
    }

    public static CrashReport makeCrashReport(Throwable par0, String par1) {
        CrashReport var2;
        if (par0 instanceof ReportedException) {
            var2 = ((ReportedException)par0).getCrashReport();
        } else {
            var2 = new CrashReport(par1, par0);
        }

        return var2;
    }
}
