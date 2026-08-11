package net.minecraft.client.renderer.nothirium.engine;

import net.minecraft.src.Config;
import org.lwjglx.opengl.ContextCapabilities;
import org.lwjglx.opengl.GLContext;

public enum NothiriumBackendType {
    GL43("gl43"),
    GL42("gl42"),
    GL20("gl20"),
    GL15("gl15");

    private final String displayName;

    NothiriumBackendType(String par2) {
        this.displayName = par2;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public static NothiriumBackendType select() {
        ContextCapabilities var0 = GLContext.getCapabilities();
        if (Config.isShaders()) {
            if (!var0.OpenGL15) {
                throw new UnsupportedOperationException("Nothirium shader fallback requires OpenGL 1.5");
            } else {
                return GL15;
            }
        } else if (var0.OpenGL43) {
            return GL43;
        } else if (var0.OpenGL42) {
            return GL42;
        } else if (var0.OpenGL20) {
            return GL20;
        } else if (var0.OpenGL15) {
            return GL15;
        } else {
            throw new UnsupportedOperationException("Nothirium requires OpenGL 1.5 or newer");
        }
    }
}
