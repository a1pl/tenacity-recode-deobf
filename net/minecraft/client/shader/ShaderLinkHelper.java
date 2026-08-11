package net.minecraft.client.shader;

import java.io.IOException;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.util.JsonException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ShaderLinkHelper {
    private static final Logger logger = LogManager.getLogger();
    private static ShaderLinkHelper staticShaderLinkHelper;

    public static void setNewStaticShaderLinkHelper() {
        staticShaderLinkHelper = new ShaderLinkHelper();
    }

    public static ShaderLinkHelper getStaticShaderLinkHelper() {
        return staticShaderLinkHelper;
    }

    public void deleteShader(ShaderManager par0) {
        par0.getFragmentShaderLoader().deleteShader(par0);
        par0.getVertexShaderLoader().deleteShader(par0);
        OpenGlHelper.glDeleteProgram(par0.getProgram());
    }

    public int createProgram() throws JsonException {
        int var1 = OpenGlHelper.glCreateProgram();
        if (var1 <= 0) {
            throw new JsonException("Could not create shader program (returned program ID " + var1 + ")");
        } else {
            return var1;
        }
    }

    public void linkProgram(ShaderManager par0) throws IOException {
        par0.getFragmentShaderLoader().attachShader(par0);
        par0.getVertexShaderLoader().attachShader(par0);
        OpenGlHelper.glLinkProgram(par0.getProgram());
        int var2 = OpenGlHelper.glGetProgrami(par0.getProgram(), OpenGlHelper.GL_LINK_STATUS);
        if (var2 == 0) {
            logger.warn(
                "Error encountered when linking program containing VS "
                    + par0.getVertexShaderLoader().getShaderFilename()
                    + " and FS "
                    + par0.getFragmentShaderLoader().getShaderFilename()
                    + ". Log output:"
            );
            logger.warn(OpenGlHelper.glGetProgramInfoLog(par0.getProgram(), 32768));
        }
    }
}
