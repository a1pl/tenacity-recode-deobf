package net.minecraft.client.shader;

import com.google.common.collect.Maps;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Map;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.util.JsonException;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.lwjgl.BufferUtils;

public class ShaderLoader {
    private final ShaderLoader.ShaderType shaderType;
    private final String shaderFilename;
    private int shader;
    private int shaderAttachCount = 0;

    private ShaderLoader(ShaderLoader.ShaderType par0, int par1, String par2) {
        this.shaderType = par0;
        this.shader = par1;
        this.shaderFilename = par2;
    }

    public void attachShader(ShaderManager par0) {
        this.shaderAttachCount++;
        OpenGlHelper.glAttachShader(par0.getProgram(), this.shader);
    }

    public void deleteShader(ShaderManager par0) {
        this.shaderAttachCount--;
        if (this.shaderAttachCount <= 0) {
            OpenGlHelper.glDeleteShader(this.shader);
            this.shaderType.getLoadedShaders().remove(this.shaderFilename);
        }
    }

    public String getShaderFilename() {
        return this.shaderFilename;
    }

    public static ShaderLoader loadShader(IResourceManager par0, ShaderLoader.ShaderType par1, String par2) throws IOException {
        ShaderLoader var3 = par1.getLoadedShaders().get(par2);
        if (var3 == null) {
            ResourceLocation var4 = new ResourceLocation("shaders/program/" + par2 + par1.getShaderExtension());
            BufferedInputStream var5 = new BufferedInputStream(par0.getResource(var4).getInputStream());
            byte[] var6 = toByteArray(var5);
            ByteBuffer var7 = BufferUtils.createByteBuffer(var6.length);
            var7.put(var6);
            ((Buffer)var7).position(0);
            int var8 = OpenGlHelper.glCreateShader(par1.getShaderMode());
            OpenGlHelper.glShaderSource(var8, var7);
            OpenGlHelper.glCompileShader(var8);
            if (OpenGlHelper.glGetShaderi(var8, OpenGlHelper.GL_COMPILE_STATUS) == 0) {
                String var9 = StringUtils.trim(OpenGlHelper.glGetShaderInfoLog(var8, 32768));
                JsonException var10 = new JsonException(
                    "Couldn't compile " + par1.getShaderName() + " program: " + var9
                );
                var10.func_151381_b(var4.getResourcePath());
                throw var10;
            }

            var3 = new ShaderLoader(par1, var8, par2);
            par1.getLoadedShaders().put(par2, var3);
        }

        return var3;
    }

    protected static byte[] toByteArray(BufferedInputStream par0) throws IOException {
        byte[] var1;
        try {
            var1 = IOUtils.toByteArray(par0);
        } finally {
            par0.close();
        }

        return var1;
    }

    public enum ShaderType {
        VERTEX("vertex", ".vsh", OpenGlHelper.GL_VERTEX_SHADER),
        FRAGMENT("fragment", ".fsh", OpenGlHelper.GL_FRAGMENT_SHADER);

        private final String shaderName;
        private final String shaderExtension;
        private final int shaderMode;
        private final Map<String, ShaderLoader> loadedShaders = Maps.newHashMap();

        ShaderType(String par2, String par3, int par4) {
            this.shaderName = par2;
            this.shaderExtension = par3;
            this.shaderMode = par4;
        }

        public String getShaderName() {
            return this.shaderName;
        }

        protected String getShaderExtension() {
            return this.shaderExtension;
        }

        protected int getShaderMode() {
            return this.shaderMode;
        }

        protected Map<String, ShaderLoader> getLoadedShaders() {
            return this.loadedShaders;
        }
    }
}
