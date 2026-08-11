package net.optifine;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Log {
    private static final Logger LOGGER = LogManager.getLogger();
    public static final boolean logDetail = System.getProperty("log.detail", "false").equals("true");

    public static void detail(String par0) {
        if (logDetail) {
            LOGGER.info("[OptiFine] " + par0);
        }
    }

    public static void dbg(String par0) {
        LOGGER.info("[OptiFine] " + par0);
    }

    public static void warn(String par0) {
        LOGGER.warn("[OptiFine] " + par0);
    }

    public static void warn(String par0, Throwable par1) {
        LOGGER.warn("[OptiFine] " + par0, par1);
    }

    public static void error(String par0) {
        LOGGER.error("[OptiFine] " + par0);
    }

    public static void error(String par0, Throwable par1) {
        LOGGER.error("[OptiFine] " + par0, par1);
    }

    public static void log(String par0) {
        dbg(par0);
    }
}
