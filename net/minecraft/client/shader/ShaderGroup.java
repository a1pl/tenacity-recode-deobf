package net.minecraft.client.shader;

import com.google.common.base.Charsets;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.util.JsonException;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;
import org.lwjgl.opengl.GL11;
import org.lwjglx.util.vector.Matrix4f;

public class ShaderGroup {
    private Framebuffer mainFramebuffer;
    private IResourceManager resourceManager;
    private String shaderGroupName;
    private final List<Shader> listShaders = Lists.newArrayList();
    private final Map<String, Framebuffer> mapFramebuffers = Maps.newHashMap();
    private final List<Framebuffer> listFramebuffers = Lists.newArrayList();
    private Matrix4f projectionMatrix;
    private int mainFramebufferWidth;
    private int mainFramebufferHeight;
    private float field_148036_j;
    private float field_148037_k;

    public ShaderGroup(TextureManager par0, IResourceManager par1, Framebuffer par2, ResourceLocation par3) throws JsonException, IOException, JsonSyntaxException {
        this.resourceManager = par1;
        this.mainFramebuffer = par2;
        this.field_148036_j = 0.0F;
        this.field_148037_k = 0.0F;
        this.mainFramebufferWidth = par2.framebufferWidth;
        this.mainFramebufferHeight = par2.framebufferHeight;
        this.shaderGroupName = par3.toString();
        this.resetProjectionMatrix();
        this.parseGroup(par0, par3);
    }

    public void parseGroup(TextureManager par0, ResourceLocation par1) throws JsonException, IOException, JsonSyntaxException {
        JsonParser var3 = new JsonParser();
        InputStream var4 = null;

        try {
            IResource var5 = this.resourceManager.getResource(par1);
            var4 = var5.getInputStream();
            JsonObject var22 = var3.parse(IOUtils.toString(var4, Charsets.UTF_8)).getAsJsonObject();
            if (JsonUtils.isJsonArray(var22, "targets")) {
                JsonArray var7 = var22.getAsJsonArray("targets");
                int var8 = 0;

                for (JsonElement var10 : var7) {
                    try {
                        this.initTarget(var10);
                    } catch (Exception var19) {
                        JsonException var12 = JsonException.func_151379_a(var19);
                        var12.func_151380_a("targets[" + var8 + "]");
                        throw var12;
                    }

                    var8++;
                }
            }

            if (JsonUtils.isJsonArray(var22, "passes")) {
                JsonArray var23 = var22.getAsJsonArray("passes");
                int var24 = 0;

                for (JsonElement var26 : var23) {
                    try {
                        this.parsePass(par0, var26);
                    } catch (Exception var18) {
                        JsonException var27 = JsonException.func_151379_a(var18);
                        var27.func_151380_a("passes[" + var24 + "]");
                        throw var27;
                    }

                    var24++;
                }
            }
        } catch (Exception var20) {
            JsonException var6 = JsonException.func_151379_a(var20);
            var6.func_151381_b(par1.getResourcePath());
            throw var6;
        } finally {
            IOUtils.closeQuietly(var4);
        }
    }

    private void initTarget(JsonElement par0) throws JsonException {
        if (JsonUtils.isString(par0)) {
            this.addFramebuffer(par0.getAsString(), this.mainFramebufferWidth, this.mainFramebufferHeight);
        } else {
            JsonObject var2 = JsonUtils.getJsonObject(par0, "target");
            String var3 = JsonUtils.getString(var2, "name");
            int var4 = JsonUtils.getInt(var2, "width", this.mainFramebufferWidth);
            int var5 = JsonUtils.getInt(var2, "height", this.mainFramebufferHeight);
            if (this.mapFramebuffers.containsKey(var3)) {
                throw new JsonException(var3 + " is already defined");
            }

            this.addFramebuffer(var3, var4, var5);
        }
    }

    private void parsePass(TextureManager par0, JsonElement par1) throws JsonException, IOException {
        JsonObject var3 = JsonUtils.getJsonObject(par1, "pass");
        String var4 = JsonUtils.getString(var3, "name");
        String var5 = JsonUtils.getString(var3, "intarget");
        String var6 = JsonUtils.getString(var3, "outtarget");
        Framebuffer var7 = this.getFramebuffer(var5);
        Framebuffer var8 = this.getFramebuffer(var6);
        if (var7 == null) {
            throw new JsonException("Input target '" + var5 + "' does not exist");
        }

        if (var8 == null) {
            throw new JsonException("Output target '" + var6 + "' does not exist");
        }

        Shader var9 = this.addShader(var4, var7, var8);
        JsonArray var10 = JsonUtils.getJsonArray(var3, "auxtargets", (JsonArray)null);
        if (var10 != null) {
            int var11 = 0;

            for (JsonElement var13 : var10) {
                try {
                    JsonObject var14 = JsonUtils.getJsonObject(var13, "auxtarget");
                    String var30 = JsonUtils.getString(var14, "name");
                    String var16 = JsonUtils.getString(var14, "id");
                    Framebuffer var17 = this.getFramebuffer(var16);
                    if (var17 == null) {
                        ResourceLocation var18 = new ResourceLocation("textures/effect/" + var16 + ".png");

                        try {
                            this.resourceManager.getResource(var18);
                        } catch (FileNotFoundException var24) {
                            throw new JsonException("Render target or texture '" + var16 + "' does not exist");
                        }

                        par0.bindTexture(var18);
                        ITextureObject var19 = par0.getTexture(var18);
                        int var20 = JsonUtils.getInt(var14, "width");
                        int var21 = JsonUtils.getInt(var14, "height");
                        boolean var22 = JsonUtils.getBoolean(var14, "bilinear");
                        if (var22) {
                            GL11.glTexParameteri(3553, 10241, 9729);
                            GL11.glTexParameteri(3553, 10240, 9729);
                        } else {
                            GL11.glTexParameteri(3553, 10241, 9728);
                            GL11.glTexParameteri(3553, 10240, 9728);
                        }

                        var9.addAuxFramebuffer(var30, var19.getGlTextureId(), var20, var21);
                    } else {
                        var9.addAuxFramebuffer(
                            var30, var17, var17.framebufferTextureWidth, var17.framebufferTextureHeight
                        );
                    }
                } catch (Exception var25) {
                    JsonException var15 = JsonException.func_151379_a(var25);
                    var15.func_151380_a("auxtargets[" + var11 + "]");
                    throw var15;
                }

                var11++;
            }
        }

        JsonArray var26 = JsonUtils.getJsonArray(var3, "uniforms", (JsonArray)null);
        if (var26 != null) {
            int var27 = 0;

            for (JsonElement var29 : var26) {
                try {
                    this.initUniform(var29);
                } catch (Exception var23) {
                    JsonException var31 = JsonException.func_151379_a(var23);
                    var31.func_151380_a("uniforms[" + var27 + "]");
                    throw var31;
                }

                var27++;
            }
        }
    }

    private void initUniform(JsonElement par0) throws JsonException {
        JsonObject var2 = JsonUtils.getJsonObject(par0, "uniform");
        String var3 = JsonUtils.getString(var2, "name");
        ShaderUniform var4 = this.listShaders
            .get(this.listShaders.size() - 1)
            .getShaderManager()
            .getShaderUniform(var3);
        if (var4 == null) {
            throw new JsonException("Uniform '" + var3 + "' does not exist");
        }

        float[] var5 = new float[4];
        int var6 = 0;

        for (JsonElement var8 : JsonUtils.getJsonArray(var2, "values")) {
            try {
                var5[var6] = JsonUtils.getFloat(var8, "value");
            } catch (Exception var11) {
                JsonException var10 = JsonException.func_151379_a(var11);
                var10.func_151380_a("values[" + var6 + "]");
                throw var10;
            }

            var6++;
        }

        switch (var6) {
            case 0:
            default:
                break;
            case 1:
                var4.set(var5[0]);
                break;
            case 2:
                var4.set(var5[0], var5[1]);
                break;
            case 3:
                var4.set(var5[0], var5[1], var5[2]);
                break;
            case 4:
                var4.set(var5[0], var5[1], var5[2], var5[3]);
        }
    }

    public Framebuffer getFramebufferRaw(String par0) {
        return this.mapFramebuffers.get(par0);
    }

    public void addFramebuffer(String par0, int par1, int par2) {
        Framebuffer var4 = new Framebuffer(par1, par2, true);
        var4.setFramebufferColor(0.0F, 0.0F, 0.0F, 0.0F);
        this.mapFramebuffers.put(par0, var4);
        if (par1 == this.mainFramebufferWidth && par2 == this.mainFramebufferHeight) {
            this.listFramebuffers.add(var4);
        }
    }

    public void deleteShaderGroup() {
        for (Framebuffer var2 : this.mapFramebuffers.values()) {
            var2.deleteFramebuffer();
        }

        for (Shader var4 : this.listShaders) {
            var4.deleteShader();
        }

        this.listShaders.clear();
    }

    public Shader addShader(String par0, Framebuffer par1, Framebuffer par2) throws JsonException, IOException {
        Shader var4 = new Shader(this.resourceManager, par0, par1, par2);
        this.listShaders.add(this.listShaders.size(), var4);
        return var4;
    }

    private void resetProjectionMatrix() {
        this.projectionMatrix = new Matrix4f();
        this.projectionMatrix.setIdentity();
        this.projectionMatrix.m00 = 2.0F / this.mainFramebuffer.framebufferTextureWidth;
        this.projectionMatrix.m11 = 2.0F / -this.mainFramebuffer.framebufferTextureHeight;
        this.projectionMatrix.m22 = -0.0020001999F;
        this.projectionMatrix.m33 = 1.0F;
        this.projectionMatrix.m03 = -1.0F;
        this.projectionMatrix.m13 = 1.0F;
        this.projectionMatrix.m23 = -1.0001999F;
    }

    public void createBindFramebuffers(int par0, int par1) {
        this.mainFramebufferWidth = this.mainFramebuffer.framebufferTextureWidth;
        this.mainFramebufferHeight = this.mainFramebuffer.framebufferTextureHeight;
        this.resetProjectionMatrix();

        for (Shader var4 : this.listShaders) {
            var4.setProjectionMatrix(this.projectionMatrix);
        }

        for (Framebuffer var6 : this.listFramebuffers) {
            var6.createBindFramebuffer(par0, par1);
        }
    }

    public void loadShaderGroup(float par0) {
        if (par0 < this.field_148037_k) {
            this.field_148036_j = this.field_148036_j + (1.0F - this.field_148037_k);
            this.field_148036_j += par0;
        } else {
            this.field_148036_j = this.field_148036_j + (par0 - this.field_148037_k);
        }

        this.field_148037_k = par0;

        while (this.field_148036_j > 20.0F) {
            this.field_148036_j -= 20.0F;
        }

        for (Shader var3 : this.listShaders) {
            var3.loadShader(this.field_148036_j / 20.0F);
        }
    }

    public final String getShaderGroupName() {
        return this.shaderGroupName;
    }

    public List<Shader> getListShaders() {
        return this.listShaders;
    }

    private Framebuffer getFramebuffer(String par0) {
        return par0 == null
            ? null
            : (par0.equals("minecraft:main") ? this.mainFramebuffer : this.mapFramebuffers.get(par0));
    }
}
