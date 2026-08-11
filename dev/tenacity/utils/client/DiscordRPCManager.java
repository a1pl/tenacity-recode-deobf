package dev.tenacity.utils.client;

import java.io.File;
import java.io.IOException;

/**
 * Stub - the real implementation used the external Discord Game SDK Java bindings
 * (de.jcm.discordgamesdk.*), which aren't available in this build's dependency set. Kept as a
 * disabled placeholder rather than removed, since nothing else in the tree currently references
 * it.
 */
public class DiscordRPCManager {

    public boolean running;
    public boolean canLoad;

    public static File downloadNativeLibrary() throws IOException {
        throw new UnsupportedOperationException("Discord RPC is not available in this build");
    }

    public void start() {
    }
}
