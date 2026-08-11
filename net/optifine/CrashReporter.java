package net.optifine;

import java.util.HashMap;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.src.Config;
import net.optifine.http.FileUploadThread;
import net.optifine.http.IFileUploadListener;
import net.optifine.shaders.Shaders;

public class CrashReporter {
    public static void onCrashReport(CrashReport par0, CrashReportCategory par1) {
        try {
            Throwable var2 = par0.getCrashCause();
            if (var2 == null) {
                return;
            }

            if (var2.getClass().getName().contains(".fml.client.SplashProgress")) {
                return;
            }

            if (var2.getClass() == Throwable.class) {
                return;
            }

            extendCrashReport(par1);
            GameSettings var3 = Config.getGameSettings();
            if (var3 == null) {
                return;
            }

            if (!var3.snooperEnabled) {
                return;
            }

            String var4 = "http://optifine.net/crashReport";
            String var5 = makeReport(par0);
            byte[] var6 = var5.getBytes("ASCII");
            IFileUploadListener var7 = new IFileUploadListener() {
                @Override
                public void fileUploadFinished(String par0, byte[] par1x, Throwable par2) {
                }
            };
            HashMap var8 = new HashMap();
            var8.put("OF-Version", Config.getVersion());
            var8.put("OF-Summary", makeSummary(par0));
            FileUploadThread var9 = new FileUploadThread(var4, var8, var6, var7);
            var9.setPriority(10);
            var9.start();
            Thread.sleep(1000L);
        } catch (Exception var10) {
            Config.dbg(var10.getClass().getName() + ": " + var10.getMessage());
        }
    }

    private static String makeReport(CrashReport par0) {
        StringBuffer var1 = new StringBuffer();
        var1.append("OptiFineVersion: " + Config.getVersion() + "\n");
        var1.append("Summary: " + makeSummary(par0) + "\n");
        var1.append("\n");
        var1.append(par0.getCompleteReport());
        var1.append("\n");
        return var1.toString();
    }

    private static String makeSummary(CrashReport par0) {
        Throwable var1 = par0.getCrashCause();
        if (var1 == null) {
            return "Unknown";
        }

        StackTraceElement[] var2 = var1.getStackTrace();
        String var3 = "unknown";
        if (var2.length > 0) {
            var3 = var2[0].toString().trim();
        }

        return var1.getClass().getName() + ": " + var1.getMessage() + " (" + par0.getDescription() + ") [" + var3 + "]";
    }

    public static void extendCrashReport(CrashReportCategory par0) {
        par0.addCrashSection("OptiFine Version", Config.getVersion());
        par0.addCrashSection("OptiFine Build", Config.getBuild());
        if (Config.getGameSettings() != null) {
            par0.addCrashSection("Render Distance Chunks", "" + Config.getChunkViewDistance());
            par0.addCrashSection("Mipmaps", "" + Config.getMipmapLevels());
            par0.addCrashSection("Anisotropic Filtering", "" + Config.getAnisotropicFilterLevel());
            par0.addCrashSection("Antialiasing", "" + Config.getAntialiasingLevel());
            par0.addCrashSection("Multitexture", "" + Config.isMultiTexture());
        }

        par0.addCrashSection("Shaders", "" + Shaders.getShaderPackName());
        par0.addCrashSection("OpenGlVersion", "" + Config.openGlVersion);
        par0.addCrashSection("OpenGlRenderer", "" + Config.openGlRenderer);
        par0.addCrashSection("OpenGlVendor", "" + Config.openGlVendor);
        par0.addCrashSection("CpuCount", "" + Config.getAvailableProcessors());
    }
}
