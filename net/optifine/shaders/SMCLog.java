package net.optifine.shaders;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class SMCLog {
    private static final Logger LOGGER = LogManager.getLogger();
    private static final String PREFIX = "[Shaders] ";

    public static void severe(String par0) {
        LOGGER.error("[Shaders] " + par0);
    }

    public static void warning(String par0) {
        LOGGER.warn("[Shaders] " + par0);
    }

    public static void info(String par0) {
        LOGGER.info("[Shaders] " + par0);
    }

    public static void fine(String par0) {
        LOGGER.debug("[Shaders] " + par0);
    }

    public static void severe(String par0, Object... par1) {
        String var2 = String.format(par0, par1);
        LOGGER.error("[Shaders] " + var2);
    }

    public static void warning(String par0, Object... par1) {
        String var2 = String.format(par0, par1);
        LOGGER.warn("[Shaders] " + var2);
    }

    public static void info(String par0, Object... par1) {
        String var2 = String.format(par0, par1);
        LOGGER.info("[Shaders] " + var2);
    }

    public static void fine(String par0, Object... par1) {
        String var2 = String.format(par0, par1);
        LOGGER.debug("[Shaders] " + var2);
    }
}
