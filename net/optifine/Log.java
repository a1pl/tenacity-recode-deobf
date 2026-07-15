package net.optifine;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Log {
   private static final Logger LOGGER = LogManager.getLogger();
   public static final boolean logDetail = System.getProperty("log.detail", "false").equals("true");

   public static void detail(String var0) {
      if (logDetail) {
         LOGGER.info("[OptiFine] " + var0);
      }
   }

   public static void dbg(String var0) {
      LOGGER.info("[OptiFine] " + var0);
   }

   public static void warn(String var0) {
      LOGGER.warn("[OptiFine] " + var0);
   }

   public static void warn(String var0, Throwable var1) {
      LOGGER.warn("[OptiFine] " + var0, var1);
   }

   public static void error(String var0) {
      LOGGER.error("[OptiFine] " + var0);
   }

   public static void error(String var0, Throwable var1) {
      LOGGER.error("[OptiFine] " + var0, var1);
   }

   public static void log(String var0) {
      dbg(var0);
   }
}
