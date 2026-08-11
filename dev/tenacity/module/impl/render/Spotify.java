package dev.tenacity.module.impl.render;

import dev.tenacity.module.Category;
import dev.tenacity.module.Module;

/**
 * Stub - the real implementation used the external spotify-web-api-java library
 * (com.wrapper.spotify.*), which isn't available in this build's dependency set, and its
 * SpotifyAPI companion class (originally obfuscated token C370) was never recoverable - Vineflower
 * failed to decompile it at all (bytecode too complex, no source survived). Kept as a disabled
 * placeholder module rather than removing the feature slot entirely.
 */
public class Spotify extends Module {

    public Spotify() {
        super("Spotify", Category.RENDER, "UI for spotify");
    }
}
