package dev.tenacity;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.FloatBuffer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public class C452 implements C389 {
    private final int f2835;
    private String f2836 = "#version 120\n\nuniform sampler2D inTexture, textureToCheck;\nuniform vec2 halfpixel, offset, iResolution;\nuniform bool check;\nuniform float lastPass;\nuniform float exposure;\n\nvoid main() {\n    if(check && texture2D(textureToCheck, gl_TexCoord[0].st).a != 0.0) discard;\n    vec2 uv = vec2(gl_FragCoord.xy / iResolution);\n\n    vec4 sum = texture2D(inTexture, uv + vec2(-halfpixel.x * 2.0, 0.0) * offset);\n    sum.rgb *= sum.a;\n    vec4 smpl1 =  texture2D(inTexture, uv + vec2(-halfpixel.x, halfpixel.y) * offset);\n    smpl1.rgb *= smpl1.a;\n    sum += smpl1 * 2.0;\n    vec4 smp2 = texture2D(inTexture, uv + vec2(0.0, halfpixel.y * 2.0) * offset);\n    smp2.rgb *= smp2.a;\n    sum += smp2;\n    vec4 smp3 = texture2D(inTexture, uv + vec2(halfpixel.x, halfpixel.y) * offset);\n    smp3.rgb *= smp3.a;\n    sum += smp3 * 2.0;\n    vec4 smp4 = texture2D(inTexture, uv + vec2(halfpixel.x * 2.0, 0.0) * offset);\n    smp4.rgb *= smp4.a;\n    sum += smp4;\n    vec4 smp5 = texture2D(inTexture, uv + vec2(halfpixel.x, -halfpixel.y) * offset);\n    smp5.rgb *= smp5.a;\n    sum += smp5 * 2.0;\n    vec4 smp6 = texture2D(inTexture, uv + vec2(0.0, -halfpixel.y * 2.0) * offset);\n    smp6.rgb *= smp6.a;\n    sum += smp6;\n    vec4 smp7 = texture2D(inTexture, uv + vec2(-halfpixel.x, -halfpixel.y) * offset);\n    smp7.rgb *= smp7.a;\n    sum += smp7 * 2.0;\n    vec4 result = sum / 12.0;\n    gl_FragColor = vec4(result.rgb / result.a, mix(result.a, 1.0 - exp(-result.a * exposure), step(0.0, lastPass)));\n}";
    private String f2837 = "#version 120\n\nuniform sampler2D textureIn, textureToCheck;\nuniform vec2 texelSize, direction;\nuniform vec3 color;\nuniform bool avoidTexture;\nuniform float exposure, radius;\nuniform float weights[256];\n\n#define offset direction * texelSize\n\nvoid main() {\n    if (direction.y == 1 && avoidTexture) {\n        if (texture2D(textureToCheck, gl_TexCoord[0].st).a != 0.0) discard;\n    }\n    vec4 innerColor = texture2D(textureIn, gl_TexCoord[0].st);\n    innerColor.rgb *= innerColor.a;\n    innerColor *= weights[0];\n    for (float r = 1.0; r <= radius; r++) {\n        vec4 colorCurrent1 = texture2D(textureIn, gl_TexCoord[0].st + offset * r);\n        vec4 colorCurrent2 = texture2D(textureIn, gl_TexCoord[0].st - offset * r);\n\n        colorCurrent1.rgb *= colorCurrent1.a;\n        colorCurrent2.rgb *= colorCurrent2.a;\n\n        innerColor += (colorCurrent1 + colorCurrent2) * weights[int(r)];\n    }\n\n    gl_FragColor = vec4(innerColor.rgb / innerColor.a, mix(innerColor.a, 1.0 - exp(-innerColor.a * exposure), step(0.0, direction.y)));\n}\n";
    private String f2838 = "#version 120\n\nuniform sampler2D textureIn;\nuniform vec4 color;\nvoid main() {\n    float alpha = texture2D(textureIn, gl_TexCoord[0].st).a;\n    gl_FragColor = vec4(color.rgb, color.a * mix(0.0, alpha, step(0.0, alpha)));\n}\n";
    private String f2839 = "#version 120\n\nuniform vec2 location, rectSize;\nuniform sampler2D textureIn;\nuniform float radius, alpha;\n\nfloat roundedBoxSDF(vec2 centerPos, vec2 size, float radius) {\n    return length(max(abs(centerPos) -size, 0.)) - radius;\n}\n\n\nvoid main() {\n    float distance = roundedBoxSDF((rectSize * .5) - (gl_TexCoord[0].st * rectSize), (rectSize * .5) - radius - 1., radius);\n    float smoothedAlpha =  (1.0-smoothstep(0.0, 2.0, distance)) * alpha;\n    gl_FragColor = vec4(texture2D(textureIn, gl_TexCoord[0].st).rgb, smoothedAlpha);\n}";
    private String f2840 = "#version 120\n\nuniform vec2 location, rectSize;\nuniform vec4 color, outlineColor;\nuniform float radius, outlineThickness;\n\nfloat roundedSDF(vec2 centerPos, vec2 size, float radius) {\n    return length(max(abs(centerPos) - size + radius, 0.0)) - radius;\n}\n\nvoid main() {\n    float distance = roundedSDF(gl_FragCoord.xy - location - (rectSize * .5), (rectSize * .5) + (outlineThickness *.5) - 1.0, radius);\n\n    float blendAmount = smoothstep(0., 2., abs(distance) - (outlineThickness * .5));\n\n    vec4 insideColor = (distance < 0.) ? color : vec4(outlineColor.rgb,  0.0);\n    gl_FragColor = mix(outlineColor, insideColor, blendAmount);\n\n}";
    private String f2841 = "#version 120\n\nuniform sampler2D inTexture, textureToCheck;\nuniform vec2 halfpixel, offset, iResolution;\nuniform int check;\n\nvoid main() {\n  //  if(check && texture2D(textureToCheck, gl_TexCoord[0].st).a > 0.0) discard;\n    vec2 uv = vec2(gl_FragCoord.xy / iResolution);\n\n    vec4 sum = texture2D(inTexture, uv + vec2(-halfpixel.x * 2.0, 0.0) * offset);\n    sum.rgb *= sum.a;\n    vec4 smpl1 =  texture2D(inTexture, uv + vec2(-halfpixel.x, halfpixel.y) * offset);\n    smpl1.rgb *= smpl1.a;\n    sum += smpl1 * 2.0;\n    vec4 smp2 = texture2D(inTexture, uv + vec2(0.0, halfpixel.y * 2.0) * offset);\n    smp2.rgb *= smp2.a;\n    sum += smp2;\n    vec4 smp3 = texture2D(inTexture, uv + vec2(halfpixel.x, halfpixel.y) * offset);\n    smp3.rgb *= smp3.a;\n    sum += smp3 * 2.0;\n    vec4 smp4 = texture2D(inTexture, uv + vec2(halfpixel.x * 2.0, 0.0) * offset);\n    smp4.rgb *= smp4.a;\n    sum += smp4;\n    vec4 smp5 = texture2D(inTexture, uv + vec2(halfpixel.x, -halfpixel.y) * offset);\n    smp5.rgb *= smp5.a;\n    sum += smp5 * 2.0;\n    vec4 smp6 = texture2D(inTexture, uv + vec2(0.0, -halfpixel.y * 2.0) * offset);\n    smp6.rgb *= smp6.a;\n    sum += smp6;\n    vec4 smp7 = texture2D(inTexture, uv + vec2(-halfpixel.x, -halfpixel.y) * offset);\n    smp7.rgb *= smp7.a;\n    sum += smp7 * 2.0;\n    vec4 result = sum / 12.0;\n    gl_FragColor = vec4(result.rgb / result.a, mix(result.a, result.a * (1.0 - texture2D(textureToCheck, gl_TexCoord[0].st).a),check));\n}";
    private String f2842 = "#version 120\n\nuniform sampler2D inTexture;\nuniform vec2 offset, halfpixel, iResolution;\n\nvoid main() {\n    vec2 uv = vec2(gl_FragCoord.xy / iResolution);\n    vec4 sum = texture2D(inTexture, gl_TexCoord[0].st);\n    sum.rgb *= sum.a;\n    sum *= 4.0;\n    vec4 smp1 = texture2D(inTexture, uv - halfpixel.xy * offset);\n    smp1.rgb *= smp1.a;\n    sum += smp1;\n    vec4 smp2 = texture2D(inTexture, uv + halfpixel.xy * offset);\n    smp2.rgb *= smp2.a;\n    sum += smp2;\n    vec4 smp3 = texture2D(inTexture, uv + vec2(halfpixel.x, -halfpixel.y) * offset);\n    smp3.rgb *= smp3.a;\n    sum += smp3;\n    vec4 smp4 = texture2D(inTexture, uv - vec2(halfpixel.x, -halfpixel.y) * offset);\n    smp4.rgb *= smp4.a;\n    sum += smp4;\n    vec4 result = sum / 8.0;\n    gl_FragColor = vec4(result.rgb / result.a, result.a);\n}";
    private String f2843 = "#version 120\n\nuniform sampler2D inTexture, textureToCheck;\nuniform vec2 halfpixel, offset, iResolution;\nuniform int check;\n\nvoid main() {\n    vec2 uv = vec2(gl_FragCoord.xy / iResolution);\n    vec4 sum = texture2D(inTexture, uv + vec2(-halfpixel.x * 2.0, 0.0) * offset);\n    sum += texture2D(inTexture, uv + vec2(-halfpixel.x, halfpixel.y) * offset) * 2.0;\n    sum += texture2D(inTexture, uv + vec2(0.0, halfpixel.y * 2.0) * offset);\n    sum += texture2D(inTexture, uv + vec2(halfpixel.x, halfpixel.y) * offset) * 2.0;\n    sum += texture2D(inTexture, uv + vec2(halfpixel.x * 2.0, 0.0) * offset);\n    sum += texture2D(inTexture, uv + vec2(halfpixel.x, -halfpixel.y) * offset) * 2.0;\n    sum += texture2D(inTexture, uv + vec2(0.0, -halfpixel.y * 2.0) * offset);\n    sum += texture2D(inTexture, uv + vec2(-halfpixel.x, -halfpixel.y) * offset) * 2.0;\n\n    gl_FragColor = vec4(sum.rgb /12.0, mix(1.0, texture2D(textureToCheck, gl_TexCoord[0].st).a, check));\n}\n";
    private String f2844 = "#version 120\n\nuniform sampler2D inTexture;\nuniform vec2 offset, halfpixel, iResolution;\n\nvoid main() {\n    vec2 uv = vec2(gl_FragCoord.xy / iResolution);\n    vec4 sum = texture2D(inTexture, gl_TexCoord[0].st) * 4.0;\n    sum += texture2D(inTexture, uv - halfpixel.xy * offset);\n    sum += texture2D(inTexture, uv + halfpixel.xy * offset);\n    sum += texture2D(inTexture, uv + vec2(halfpixel.x, -halfpixel.y) * offset);\n    sum += texture2D(inTexture, uv - vec2(halfpixel.x, -halfpixel.y) * offset);\n    gl_FragColor = vec4(sum.rgb * .125, 1.0);\n}\n";
    private String f2845 = "#version 120\n\nuniform vec2 location, rectSize;\nuniform sampler2D tex;\nuniform vec3 color1, color2, color3, color4;\nuniform float alpha;\n\n#define NOISE .5/255.0\n\nvec3 createGradient(vec2 coords, vec3 color1, vec3 color2, vec3 color3, vec3 color4){\n    vec3 color = mix(mix(color1.rgb, color2.rgb, coords.y), mix(color3.rgb, color4.rgb, coords.y), coords.x);\n    //Dithering the color from https://shader-tutorial.dev/advanced/color-banding-dithering/\n    color += mix(NOISE, -NOISE, fract(sin(dot(coords.xy, vec2(12.9898,78.233))) * 43758.5453));\n    return color;\n}\n\nvoid main() {\n    vec2 coords = (gl_FragCoord.xy - location) / rectSize;\n    float texColorAlpha = texture2D(tex, gl_TexCoord[0].st).a;\n    gl_FragColor = vec4(createGradient(coords, color1, color2, color3, color4), texColorAlpha * alpha);\n}";
    private String f2846 = "#version 120\n\nuniform vec2 location, rectSize;\nuniform sampler2D u_texture, u_texture2;\nvoid main() {\n    vec2 coords = (gl_FragCoord.xy - location) / rectSize;\n    float texColorAlpha = texture2D(u_texture, gl_TexCoord[0].st).a;\n    vec3 tex2Color = texture2D(u_texture2, gl_TexCoord[0].st).rgb;\n    gl_FragColor = vec4(tex2Color, texColorAlpha);\n}";
    private String f2847 = "#version 120\n\nuniform vec2 location, rectSize;\nuniform sampler2D tex;\nuniform vec4 color1, color2, color3, color4;\n#define NOISE .5/255.0\n\nvec4 createGradient(vec2 coords, vec4 color1, vec4 color2, vec4 color3, vec4 color4){\n    vec4 color = mix(mix(color1, color2, coords.y), mix(color3, color4, coords.y), coords.x);\n    //Dithering the color\n    // from https://shader-tutorial.dev/advanced/color-banding-dithering/\n    color += mix(NOISE, -NOISE, fract(sin(dot(coords.xy, vec2(12.9898, 78.233))) * 43758.5453));\n    return color;\n}\n\nvoid main() {\n    vec2 coords = (gl_FragCoord.xy - location) / rectSize;\n    gl_FragColor = createGradient(coords, color1, color2, color3, color4);\n}";
    private String f2848 = "#version 120\n\nuniform vec2 location, rectSize;\nuniform vec4 color1, color2, color3, color4;\nuniform float radius;\n\n#define NOISE .5/255.0\n\nfloat roundSDF(vec2 p, vec2 b, float r) {\n    return length(max(abs(p) - b , 0.0)) - r;\n}\n\nvec4 createGradient(vec2 coords, vec4 color1, vec4 color2, vec4 color3, vec4 color4){\n    vec4 color = mix(mix(color1, color2, coords.y), mix(color3, color4, coords.y), coords.x);\n    //Dithering the color\n    // from https://shader-tutorial.dev/advanced/color-banding-dithering/\n    color += mix(NOISE, -NOISE, fract(sin(dot(coords.xy, vec2(12.9898, 78.233))) * 43758.5453));\n    return color;\n}\n\nvoid main() {\n    vec2 st = gl_TexCoord[0].st;\n    vec2 halfSize = rectSize * .5;\n    \n   // use the bottom leftColor as the alpha\n    float smoothedAlpha =  (1.0-smoothstep(0.0, 2., roundSDF(halfSize - (gl_TexCoord[0].st * rectSize), halfSize - radius - 1., radius)));\n    vec4 gradient = createGradient(st, color1, color2, color3, color4);    gl_FragColor = vec4(gradient.rgb, gradient.a * smoothedAlpha);\n}";
    private String f2849 = "#version 120\n\nuniform vec2 location, rectSize;\nuniform vec4 color;\nuniform float radius;\nuniform bool blur;\n\nfloat roundSDF(vec2 p, vec2 b, float r) {\n    return length(max(abs(p) - b, 0.0)) - r;\n}\n\n\nvoid main() {\n    vec2 rectHalf = rectSize * .5;\n    // Smooth the result (free antialiasing).\n    float smoothedAlpha =  (1.0-smoothstep(0.0, 1.0, roundSDF(rectHalf - (gl_TexCoord[0].st * rectSize), rectHalf - radius - 1., radius))) * color.a;\n    gl_FragColor = vec4(color.rgb, smoothedAlpha);// mix(quadColor, shadowColor, 0.0);\n\n}";

    public C452(String par0, String par1) {
        int var3 = GL20.glCreateProgram();

        try {
            int var4;
            switch (par0) {
                case "kawaseUpGlow":
                    var4 = this.m3001(new ByteArrayInputStream(this.f2836.getBytes()), 35632);
                    break;
                case "glow":
                    var4 = this.m3001(new ByteArrayInputStream(this.f2837.getBytes()), 35632);
                    break;
                case "chams":
                    var4 = this.m3001(new ByteArrayInputStream(this.f2838.getBytes()), 35632);
                    break;
                case "roundRectTexture":
                    var4 = this.m3001(new ByteArrayInputStream(this.f2839.getBytes()), 35632);
                    break;
                case "roundRectOutline":
                    var4 = this.m3001(new ByteArrayInputStream(this.f2840.getBytes()), 35632);
                    break;
                case "kawaseUpBloom":
                    var4 = this.m3001(new ByteArrayInputStream(this.f2841.getBytes()), 35632);
                    break;
                case "kawaseDownBloom":
                    var4 = this.m3001(new ByteArrayInputStream(this.f2842.getBytes()), 35632);
                    break;
                case "kawaseUp":
                    var4 = this.m3001(new ByteArrayInputStream(this.f2843.getBytes()), 35632);
                    break;
                case "kawaseDown":
                    var4 = this.m3001(new ByteArrayInputStream(this.f2844.getBytes()), 35632);
                    break;
                case "gradientMask":
                    var4 = this.m3001(new ByteArrayInputStream(this.f2845.getBytes()), 35632);
                    break;
                case "mask":
                    var4 = this.m3001(new ByteArrayInputStream(this.f2846.getBytes()), 35632);
                    break;
                case "gradient":
                    var4 = this.m3001(new ByteArrayInputStream(this.f2847.getBytes()), 35632);
                    break;
                case "roundedRect":
                    var4 = this.m3001(new ByteArrayInputStream(this.f2849.getBytes()), 35632);
                    break;
                case "roundedRectGradient":
                    var4 = this.m3001(new ByteArrayInputStream(this.f2848.getBytes()), 35632);
                    break;
                default:
                    var4 = this.m3001(
                        mc.getResourceManager().getResource(new ResourceLocation(par0)).getInputStream(), 35632
                    );
            }

            GL20.glAttachShader(var3, var4);
            int var9 = this.m3001(
                mc.getResourceManager().getResource(new ResourceLocation(par1)).getInputStream(), 35633
            );
            GL20.glAttachShader(var3, var9);
        } catch (IOException var7) {
            var7.printStackTrace();
        }

        GL20.glLinkProgram(var3);
        int var8 = GL20.glGetProgrami(var3, 35714);
        if (var8 == 0) {
            throw new IllegalStateException("Shader failed to link!");
        }

        this.f2835 = var3;
    }

    public C452(String par0, boolean par1) {
        int var3 = GL20.glCreateProgram();
        int var4 = this.m3001(new ByteArrayInputStream(par0.getBytes()), 35632);
        int var5 = 0;

        try {
            var5 = this.m3001(
                mc.getResourceManager()
                    .getResource(new ResourceLocation("Tenacity/Shaders/vertex.vsh"))
                    .getInputStream(),
                35633
            );
        } catch (IOException var7) {
            throw new RuntimeException(var7);
        }

        GL20.glAttachShader(var3, var4);
        GL20.glAttachShader(var3, var5);
        GL20.glLinkProgram(var3);
        int var6 = GL20.glGetProgrami(var3, 35714);
        if (var6 == 0) {
            throw new IllegalStateException("Shader failed to link!");
        }

        this.f2835 = var3;
    }

    public C452(String par0) {
        this(par0, "Tenacity/Shaders/vertex.vsh");
    }

    public void init() {
        GL20.glUseProgram(this.f2835);
    }

    public void unload() {
        GL20.glUseProgram(0);
    }

    public int getUniform(String par0) {
        return GL20.glGetUniformLocation(this.f2835, par0);
    }

    public void setUniformf(String par0, float... par1) {
        int var3 = GL20.glGetUniformLocation(this.f2835, par0);
        switch (par1.length) {
            case 1:
                GL20.glUniform1f(var3, par1[0]);
                break;
            case 2:
                GL20.glUniform2f(var3, par1[0], par1[1]);
                break;
            case 3:
                GL20.glUniform3f(var3, par1[0], par1[1], par1[2]);
                break;
            case 4:
                GL20.glUniform4f(var3, par1[0], par1[1], par1[2], par1[3]);
        }
    }

    public void setUniformi(String par0, int... par1) {
        int var3 = GL20.glGetUniformLocation(this.f2835, par0);
        if (par1.length > 1) {
            GL20.glUniform2i(var3, par1[0], par1[1]);
        } else {
            GL20.glUniform1i(var3, par1[0]);
        }
    }

    public void setUniformMatrix4(String par0, FloatBuffer par1) {
        GL20.glUniformMatrix4(this.getUniform(par0), false, par1);
    }

    public void delete() {
        GL20.glDeleteProgram(this.f2835);
    }

    public static void drawQuads(float par0, float par1, float par2, float par3) {
        GL11.glBegin(7);
        GL11.glTexCoord2f(0.0F, 0.0F);
        GL11.glVertex2f(par0, par1);
        GL11.glTexCoord2f(0.0F, 1.0F);
        GL11.glVertex2f(par0, par1 + par3);
        GL11.glTexCoord2f(1.0F, 1.0F);
        GL11.glVertex2f(par0 + par2, par1 + par3);
        GL11.glTexCoord2f(1.0F, 0.0F);
        GL11.glVertex2f(par0 + par2, par1);
        GL11.glEnd();
    }

    public static void drawQuads() {
        ScaledResolution var0 = C335.getScaledResolution();
        float var1 = (float)var0.getScaledWidth_double();
        float var2 = (float)var0.getScaledHeight_double();
        GL11.glBegin(7);
        GL11.glTexCoord2f(0.0F, 1.0F);
        GL11.glVertex2f(0.0F, 0.0F);
        GL11.glTexCoord2f(0.0F, 0.0F);
        GL11.glVertex2f(0.0F, var2);
        GL11.glTexCoord2f(1.0F, 0.0F);
        GL11.glVertex2f(var1, var2);
        GL11.glTexCoord2f(1.0F, 1.0F);
        GL11.glVertex2f(var1, 0.0F);
        GL11.glEnd();
    }

    public static void drawQuads(float par0, float par1) {
        GL11.glBegin(7);
        GL11.glTexCoord2f(0.0F, 1.0F);
        GL11.glVertex2f(0.0F, 0.0F);
        GL11.glTexCoord2f(0.0F, 0.0F);
        GL11.glVertex2f(0.0F, par1);
        GL11.glTexCoord2f(1.0F, 0.0F);
        GL11.glVertex2f(par0, par1);
        GL11.glTexCoord2f(1.0F, 1.0F);
        GL11.glVertex2f(par0, 0.0F);
        GL11.glEnd();
    }

    private int m3001(InputStream par0, int par1) {
        int var3 = GL20.glCreateShader(par1);
        GL20.glShaderSource(var3, C413.readInputStream(par0));
        GL20.glCompileShader(var3);
        if (GL20.glGetShaderi(var3, 35713) == 0) {
            System.out.println(GL20.glGetShaderInfoLog(var3, 4096));
            throw new IllegalStateException(String.format("Shader (%s) failed to compile!", par1));
        } else {
            return var3;
        }
    }
}
