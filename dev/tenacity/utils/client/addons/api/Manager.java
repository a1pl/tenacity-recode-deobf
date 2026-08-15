package dev.tenacity.utils.client.addons.api;
import dev.tenacity.Client;

import java.awt.Desktop;
import java.io.IOException;

/**
 * Holds scripting-related settings and the "open scripts folder" action.
 *
 * Novoline exposed these through a dedicated settings-menu module with GUI buttons
 * (cc.novoline.gui.screen.setting.*), which has no Tenacity equivalent. Tenacity instead
 * reloads scripts via a chat command (see the unobf reference's ScriptCommand, which calls
 * Client.INSTANCE.getScriptManager().reloadScripts()), so this is trimmed down to just the
 * flag and helper that other scripting classes actually need.
 */
public final class Manager {

    public static boolean allowUnsafeScripts = false;

    private Manager() {
    }

    public static void openScriptsFolder() {
        try {
            Desktop.getDesktop().open(ScriptManager.getInstance().getDirectory());
        } catch (IOException ignored) {
        }
    }
}
