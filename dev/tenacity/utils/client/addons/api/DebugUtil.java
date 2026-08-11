package dev.tenacity.utils.client.addons.api;

/**
 * Minimal stand-in for Novoline's {@code cc.novoline.utils.DebugUtil}, kept local to the
 * scripting package so the ported scripting API doesn't depend on the rest of novoline/utils
 * being ported. Just logs to stdout; swap for Tenacity's real logging/notification pipeline
 * once one is wired up here.
 */
public final class DebugUtil {

    private DebugUtil() {
    }

    public static void log(String message) {
        System.out.println("[Script] " + message);
    }
}
