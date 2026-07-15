package a.core.render.colors;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.FloatBuffer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public class C449 implements C387 {
   private final int f2787;
   private String f2788 = "#version 120\n\nuniform sampler2D inTexture, textureToCheck;\nuniform vec2 halfpixel, offset, iResolution;\nuniform bool check;\nuniform float lastPass;\nuniform float exposure;\n\nvoid main() {\n    if(check && texture2D(textureToCheck, gl_TexCoord[0].st).a != 0.0) discard;\n    vec2 uv = vec2(gl_FragCoord.xy / iResolution);\n\n    vec4 sum = texture2D(inTexture, uv + vec2(-halfpixel.x * 2.0, 0.0) * offset);\n    sum.rgb *= sum.a;\n    vec4 smpl1 =  texture2D(inTexture, uv + vec2(-halfpixel.x, halfpixel.y) * offset);\n    smpl1.rgb *= smpl1.a;\n    sum += smpl1 * 2.0;\n    vec4 smp2 = texture2D(inTexture, uv + vec2(0.0, halfpixel.y * 2.0) * offset);\n    smp2.rgb *= smp2.a;\n    sum += smp2;\n    vec4 smp3 = texture2D(inTexture, uv + vec2(halfpixel.x, halfpixel.y) * offset);\n    smp3.rgb *= smp3.a;\n    sum += smp3 * 2.0;\n    vec4 smp4 = texture2D(inTexture, uv + vec2(halfpixel.x * 2.0, 0.0) * offset);\n    smp4.rgb *= smp4.a;\n    sum += smp4;\n    vec4 smp5 = texture2D(inTexture, uv + vec2(halfpixel.x, -halfpixel.y) * offset);\n    smp5.rgb *= smp5.a;\n    sum += smp5 * 2.0;\n    vec4 smp6 = texture2D(inTexture, uv + vec2(0.0, -halfpixel.y * 2.0) * offset);\n    smp6.rgb *= smp6.a;\n    sum += smp6;\n    vec4 smp7 = texture2D(inTexture, uv + vec2(-halfpixel.x, -halfpixel.y) * offset);\n    smp7.rgb *= smp7.a;\n    sum += smp7 * 2.0;\n    vec4 result = sum / 12.0;\n    gl_FragColor = vec4(result.rgb / result.a, mix(result.a, 1.0 - exp(-result.a * exposure), step(0.0, lastPass)));\n}";
   private String f2789 = "#version 120\n\nuniform sampler2D textureIn, textureToCheck;\nuniform vec2 texelSize, direction;\nuniform vec3 color;\nuniform bool avoidTexture;\nuniform float exposure, radius;\nuniform float weights[256];\n\n#define offset direction * texelSize\n\nvoid main() {\n    if (direction.y == 1 && avoidTexture) {\n        if (texture2D(textureToCheck, gl_TexCoord[0].st).a != 0.0) discard;\n    }\n    vec4 innerColor = texture2D(textureIn, gl_TexCoord[0].st);\n    innerColor.rgb *= innerColor.a;\n    innerColor *= weights[0];\n    for (float r = 1.0; r <= radius; r++) {\n        vec4 colorCurrent1 = texture2D(textureIn, gl_TexCoord[0].st + offset * r);\n        vec4 colorCurrent2 = texture2D(textureIn, gl_TexCoord[0].st - offset * r);\n\n        colorCurrent1.rgb *= colorCurrent1.a;\n        colorCurrent2.rgb *= colorCurrent2.a;\n\n        innerColor += (colorCurrent1 + colorCurrent2) * weights[int(r)];\n    }\n\n    gl_FragColor = vec4(innerColor.rgb / innerColor.a, mix(innerColor.a, 1.0 - exp(-innerColor.a * exposure), step(0.0, direction.y)));\n}\n";
   private String f2790 = "#version 120\n\nuniform sampler2D textureIn;\nuniform vec4 color;\nvoid main() {\n    float alpha = texture2D(textureIn, gl_TexCoord[0].st).a;\n    gl_FragColor = vec4(color.rgb, color.a * mix(0.0, alpha, step(0.0, alpha)));\n}\n";
   private String f2791 = "#version 120\n\nuniform vec2 location, rectSize;\nuniform sampler2D textureIn;\nuniform float radius, alpha;\n\nfloat roundedBoxSDF(vec2 centerPos, vec2 size, float radius) {\n    return length(max(abs(centerPos) -size, 0.)) - radius;\n}\n\n\nvoid main() {\n    float distance = roundedBoxSDF((rectSize * .5) - (gl_TexCoord[0].st * rectSize), (rectSize * .5) - radius - 1., radius);\n    float smoothedAlpha =  (1.0-smoothstep(0.0, 2.0, distance)) * alpha;\n    gl_FragColor = vec4(texture2D(textureIn, gl_TexCoord[0].st).rgb, smoothedAlpha);\n}";
   private String f2792 = "#version 120\n\nuniform vec2 location, rectSize;\nuniform vec4 color, outlineColor;\nuniform float radius, outlineThickness;\n\nfloat roundedSDF(vec2 centerPos, vec2 size, float radius) {\n    return length(max(abs(centerPos) - size + radius, 0.0)) - radius;\n}\n\nvoid main() {\n    float distance = roundedSDF(gl_FragCoord.xy - location - (rectSize * .5), (rectSize * .5) + (outlineThickness *.5) - 1.0, radius);\n\n    float blendAmount = smoothstep(0., 2., abs(distance) - (outlineThickness * .5));\n\n    vec4 insideColor = (distance < 0.) ? color : vec4(outlineColor.rgb,  0.0);\n    gl_FragColor = mix(outlineColor, insideColor, blendAmount);\n\n}";
   private String f2793 = "#version 120\n\nuniform sampler2D inTexture, textureToCheck;\nuniform vec2 halfpixel, offset, iResolution;\nuniform int check;\n\nvoid main() {\n  //  if(check && texture2D(textureToCheck, gl_TexCoord[0].st).a > 0.0) discard;\n    vec2 uv = vec2(gl_FragCoord.xy / iResolution);\n\n    vec4 sum = texture2D(inTexture, uv + vec2(-halfpixel.x * 2.0, 0.0) * offset);\n    sum.rgb *= sum.a;\n    vec4 smpl1 =  texture2D(inTexture, uv + vec2(-halfpixel.x, halfpixel.y) * offset);\n    smpl1.rgb *= smpl1.a;\n    sum += smpl1 * 2.0;\n    vec4 smp2 = texture2D(inTexture, uv + vec2(0.0, halfpixel.y * 2.0) * offset);\n    smp2.rgb *= smp2.a;\n    sum += smp2;\n    vec4 smp3 = texture2D(inTexture, uv + vec2(halfpixel.x, halfpixel.y) * offset);\n    smp3.rgb *= smp3.a;\n    sum += smp3 * 2.0;\n    vec4 smp4 = texture2D(inTexture, uv + vec2(halfpixel.x * 2.0, 0.0) * offset);\n    smp4.rgb *= smp4.a;\n    sum += smp4;\n    vec4 smp5 = texture2D(inTexture, uv + vec2(halfpixel.x, -halfpixel.y) * offset);\n    smp5.rgb *= smp5.a;\n    sum += smp5 * 2.0;\n    vec4 smp6 = texture2D(inTexture, uv + vec2(0.0, -halfpixel.y * 2.0) * offset);\n    smp6.rgb *= smp6.a;\n    sum += smp6;\n    vec4 smp7 = texture2D(inTexture, uv + vec2(-halfpixel.x, -halfpixel.y) * offset);\n    smp7.rgb *= smp7.a;\n    sum += smp7 * 2.0;\n    vec4 result = sum / 12.0;\n    gl_FragColor = vec4(result.rgb / result.a, mix(result.a, result.a * (1.0 - texture2D(textureToCheck, gl_TexCoord[0].st).a),check));\n}";
   private String f2794 = "#version 120\n\nuniform sampler2D inTexture;\nuniform vec2 offset, halfpixel, iResolution;\n\nvoid main() {\n    vec2 uv = vec2(gl_FragCoord.xy / iResolution);\n    vec4 sum = texture2D(inTexture, gl_TexCoord[0].st);\n    sum.rgb *= sum.a;\n    sum *= 4.0;\n    vec4 smp1 = texture2D(inTexture, uv - halfpixel.xy * offset);\n    smp1.rgb *= smp1.a;\n    sum += smp1;\n    vec4 smp2 = texture2D(inTexture, uv + halfpixel.xy * offset);\n    smp2.rgb *= smp2.a;\n    sum += smp2;\n    vec4 smp3 = texture2D(inTexture, uv + vec2(halfpixel.x, -halfpixel.y) * offset);\n    smp3.rgb *= smp3.a;\n    sum += smp3;\n    vec4 smp4 = texture2D(inTexture, uv - vec2(halfpixel.x, -halfpixel.y) * offset);\n    smp4.rgb *= smp4.a;\n    sum += smp4;\n    vec4 result = sum / 8.0;\n    gl_FragColor = vec4(result.rgb / result.a, result.a);\n}";
   private String f2795 = "#version 120\n\nuniform sampler2D inTexture, textureToCheck;\nuniform vec2 halfpixel, offset, iResolution;\nuniform int check;\n\nvoid main() {\n    vec2 uv = vec2(gl_FragCoord.xy / iResolution);\n    vec4 sum = texture2D(inTexture, uv + vec2(-halfpixel.x * 2.0, 0.0) * offset);\n    sum += texture2D(inTexture, uv + vec2(-halfpixel.x, halfpixel.y) * offset) * 2.0;\n    sum += texture2D(inTexture, uv + vec2(0.0, halfpixel.y * 2.0) * offset);\n    sum += texture2D(inTexture, uv + vec2(halfpixel.x, halfpixel.y) * offset) * 2.0;\n    sum += texture2D(inTexture, uv + vec2(halfpixel.x * 2.0, 0.0) * offset);\n    sum += texture2D(inTexture, uv + vec2(halfpixel.x, -halfpixel.y) * offset) * 2.0;\n    sum += texture2D(inTexture, uv + vec2(0.0, -halfpixel.y * 2.0) * offset);\n    sum += texture2D(inTexture, uv + vec2(-halfpixel.x, -halfpixel.y) * offset) * 2.0;\n\n    gl_FragColor = vec4(sum.rgb /12.0, mix(1.0, texture2D(textureToCheck, gl_TexCoord[0].st).a, check));\n}\n";
   private String f2796 = "#version 120\n\nuniform sampler2D inTexture;\nuniform vec2 offset, halfpixel, iResolution;\n\nvoid main() {\n    vec2 uv = vec2(gl_FragCoord.xy / iResolution);\n    vec4 sum = texture2D(inTexture, gl_TexCoord[0].st) * 4.0;\n    sum += texture2D(inTexture, uv - halfpixel.xy * offset);\n    sum += texture2D(inTexture, uv + halfpixel.xy * offset);\n    sum += texture2D(inTexture, uv + vec2(halfpixel.x, -halfpixel.y) * offset);\n    sum += texture2D(inTexture, uv - vec2(halfpixel.x, -halfpixel.y) * offset);\n    gl_FragColor = vec4(sum.rgb * .125, 1.0);\n}\n";
   private String f2797 = "#version 120\n\nuniform vec2 location, rectSize;\nuniform sampler2D tex;\nuniform vec3 color1, color2, color3, color4;\nuniform float alpha;\n\n#define NOISE .5/255.0\n\nvec3 createGradient(vec2 coords, vec3 color1, vec3 color2, vec3 color3, vec3 color4){\n    vec3 color = mix(mix(color1.rgb, color2.rgb, coords.y), mix(color3.rgb, color4.rgb, coords.y), coords.x);\n    //Dithering the color from https://shader-tutorial.dev/advanced/color-banding-dithering/\n    color += mix(NOISE, -NOISE, fract(sin(dot(coords.xy, vec2(12.9898,78.233))) * 43758.5453));\n    return color;\n}\n\nvoid main() {\n    vec2 coords = (gl_FragCoord.xy - location) / rectSize;\n    float texColorAlpha = texture2D(tex, gl_TexCoord[0].st).a;\n    gl_FragColor = vec4(createGradient(coords, color1, color2, color3, color4), texColorAlpha * alpha);\n}";
   private String f2798 = "#version 120\n\nuniform vec2 location, rectSize;\nuniform sampler2D u_texture, u_texture2;\nvoid main() {\n    vec2 coords = (gl_FragCoord.xy - location) / rectSize;\n    float texColorAlpha = texture2D(u_texture, gl_TexCoord[0].st).a;\n    vec3 tex2Color = texture2D(u_texture2, gl_TexCoord[0].st).rgb;\n    gl_FragColor = vec4(tex2Color, texColorAlpha);\n}";
   private String f2799 = "#version 120\n\nuniform vec2 location, rectSize;\nuniform sampler2D tex;\nuniform vec4 color1, color2, color3, color4;\n#define NOISE .5/255.0\n\nvec4 createGradient(vec2 coords, vec4 color1, vec4 color2, vec4 color3, vec4 color4){\n    vec4 color = mix(mix(color1, color2, coords.y), mix(color3, color4, coords.y), coords.x);\n    //Dithering the color\n    // from https://shader-tutorial.dev/advanced/color-banding-dithering/\n    color += mix(NOISE, -NOISE, fract(sin(dot(coords.xy, vec2(12.9898, 78.233))) * 43758.5453));\n    return color;\n}\n\nvoid main() {\n    vec2 coords = (gl_FragCoord.xy - location) / rectSize;\n    gl_FragColor = createGradient(coords, color1, color2, color3, color4);\n}";
   private String f2800 = "#version 120\n\nuniform vec2 location, rectSize;\nuniform vec4 color1, color2, color3, color4;\nuniform float radius;\n\n#define NOISE .5/255.0\n\nfloat roundSDF(vec2 p, vec2 b, float r) {\n    return length(max(abs(p) - b , 0.0)) - r;\n}\n\nvec4 createGradient(vec2 coords, vec4 color1, vec4 color2, vec4 color3, vec4 color4){\n    vec4 color = mix(mix(color1, color2, coords.y), mix(color3, color4, coords.y), coords.x);\n    //Dithering the color\n    // from https://shader-tutorial.dev/advanced/color-banding-dithering/\n    color += mix(NOISE, -NOISE, fract(sin(dot(coords.xy, vec2(12.9898, 78.233))) * 43758.5453));\n    return color;\n}\n\nvoid main() {\n    vec2 st = gl_TexCoord[0].st;\n    vec2 halfSize = rectSize * .5;\n    \n   // use the bottom leftColor as the alpha\n    float smoothedAlpha =  (1.0-smoothstep(0.0, 2., roundSDF(halfSize - (gl_TexCoord[0].st * rectSize), halfSize - radius - 1., radius)));\n    vec4 gradient = createGradient(st, color1, color2, color3, color4);    gl_FragColor = vec4(gradient.rgb, gradient.a * smoothedAlpha);\n}";
   private String f2801 = "#version 120\n\nuniform vec2 location, rectSize;\nuniform vec4 color;\nuniform float radius;\nuniform bool blur;\n\nfloat roundSDF(vec2 p, vec2 b, float r) {\n    return length(max(abs(p) - b, 0.0)) - r;\n}\n\n\nvoid main() {\n    vec2 rectHalf = rectSize * .5;\n    // Smooth the result (free antialiasing).\n    float smoothedAlpha =  (1.0-smoothstep(0.0, 1.0, roundSDF(rectHalf - (gl_TexCoord[0].st * rectSize), rectHalf - radius - 1., radius))) * color.a;\n    gl_FragColor = vec4(color.rgb, smoothedAlpha);// mix(quadColor, shadowColor, 0.0);\n\n}";

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   public C449(String var1, String var2) {
      int var3 = GL20.glCreateProgram();

      label146: {
         byte var6;
         label141: {
            label140: {
               label139: {
                  label138: {
                     label137: {
                        label136: {
                           label135: {
                              label134: {
                                 label133: {
                                    label132: {
                                       label131: {
                                          label130: {
                                             label129: {
                                                label128: {
                                                   try {
                                                      var6 = -1;
                                                      switch (var1.hashCode()) {
                                                         case -1432945623:
                                                            if (!var1.equals("roundRectTexture")) {
                                                               break label141;
                                                            }
                                                            break label137;
                                                         case -1121374384:
                                                            if (!var1.equals("roundRectOutline")) {
                                                               break label141;
                                                            }
                                                            break label136;
                                                         case -493757311:
                                                            if (!var1.equals("roundedRectGradient")) {
                                                               break label141;
                                                            }
                                                            break;
                                                         case -200552017:
                                                            if (!var1.equals("kawaseDownBloom")) {
                                                               break label141;
                                                            }
                                                            break label134;
                                                         case -72859087:
                                                            if (!var1.equals("roundedRect")) {
                                                               break label141;
                                                            }
                                                            break label128;
                                                         case 3175821:
                                                            if (!var1.equals("glow")) {
                                                               break label141;
                                                            }
                                                            break label139;
                                                         case 3344108:
                                                            if (!var1.equals("mask")) {
                                                               break label141;
                                                            }
                                                            break label130;
                                                         case 89650992:
                                                            if (!var1.equals("gradient")) {
                                                               break label141;
                                                            }
                                                            break label129;
                                                         case 94623554:
                                                            if (!var1.equals("chams")) {
                                                               break label141;
                                                            }
                                                            break label138;
                                                         case 491608636:
                                                            if (!var1.equals("gradientMask")) {
                                                               break label141;
                                                            }
                                                            break label131;
                                                         case 1190632237:
                                                            if (!var1.equals("kawaseUp")) {
                                                               break label141;
                                                            }
                                                            break label133;
                                                         case 1261448918:
                                                            if (!var1.equals("kawaseUpBloom")) {
                                                               break label141;
                                                            }
                                                            break label135;
                                                         case 1735775412:
                                                            if (!var1.equals("kawaseDown")) {
                                                               break label141;
                                                            }
                                                            break label132;
                                                         case 2119050842:
                                                            if (!var1.equals("kawaseUpGlow")) {
                                                               break label141;
                                                            }
                                                            break label140;
                                                         default:
                                                            break label141;
                                                      }
                                                   } catch (IOException var23) {
                                                      var23.printStackTrace();
                                                      break label146;
                                                   }

                                                   var6 = 13;
                                                   break label141;
                                                }

                                                var6 = 12;
                                                break label141;
                                             }

                                             var6 = 11;
                                             break label141;
                                          }

                                          var6 = 10;
                                          break label141;
                                       }

                                       var6 = 9;
                                       break label141;
                                    }

                                    var6 = 8;
                                    break label141;
                                 }

                                 var6 = 7;
                                 break label141;
                              }

                              var6 = 6;
                              break label141;
                           }

                           var6 = 5;
                           break label141;
                        }

                        var6 = 4;
                        break label141;
                     }

                     var6 = 3;
                     break label141;
                  }

                  var6 = 2;
                  break label141;
               }

               var6 = 1;
               break label141;
            }

            var6 = 0;
         }

         int var4;
         switch (var6) {
            case 0:
               try {
                  var4 = this.m2944(new ByteArrayInputStream(this.f2788.getBytes()), 35632);
                  break;
               } catch (IOException var22) {
                  var22.printStackTrace();
                  break label146;
               }
            case 1:
               try {
                  var4 = this.m2944(new ByteArrayInputStream(this.f2789.getBytes()), 35632);
                  break;
               } catch (IOException var21) {
                  var21.printStackTrace();
                  break label146;
               }
            case 2:
               try {
                  var4 = this.m2944(new ByteArrayInputStream(this.f2790.getBytes()), 35632);
                  break;
               } catch (IOException var20) {
                  var20.printStackTrace();
                  break label146;
               }
            case 3:
               try {
                  var4 = this.m2944(new ByteArrayInputStream(this.f2791.getBytes()), 35632);
                  break;
               } catch (IOException var19) {
                  var19.printStackTrace();
                  break label146;
               }
            case 4:
               try {
                  var4 = this.m2944(new ByteArrayInputStream(this.f2792.getBytes()), 35632);
                  break;
               } catch (IOException var18) {
                  var18.printStackTrace();
                  break label146;
               }
            case 5:
               try {
                  var4 = this.m2944(new ByteArrayInputStream(this.f2793.getBytes()), 35632);
                  break;
               } catch (IOException var17) {
                  var17.printStackTrace();
                  break label146;
               }
            case 6:
               try {
                  var4 = this.m2944(new ByteArrayInputStream(this.f2794.getBytes()), 35632);
                  break;
               } catch (IOException var16) {
                  var16.printStackTrace();
                  break label146;
               }
            case 7:
               try {
                  var4 = this.m2944(new ByteArrayInputStream(this.f2795.getBytes()), 35632);
                  break;
               } catch (IOException var15) {
                  var15.printStackTrace();
                  break label146;
               }
            case 8:
               try {
                  var4 = this.m2944(new ByteArrayInputStream(this.f2796.getBytes()), 35632);
                  break;
               } catch (IOException var14) {
                  var14.printStackTrace();
                  break label146;
               }
            case 9:
               try {
                  var4 = this.m2944(new ByteArrayInputStream(this.f2797.getBytes()), 35632);
                  break;
               } catch (IOException var13) {
                  var13.printStackTrace();
                  break label146;
               }
            case 10:
               try {
                  var4 = this.m2944(new ByteArrayInputStream(this.f2798.getBytes()), 35632);
                  break;
               } catch (IOException var12) {
                  var12.printStackTrace();
                  break label146;
               }
            case 11:
               try {
                  var4 = this.m2944(new ByteArrayInputStream(this.f2799.getBytes()), 35632);
                  break;
               } catch (IOException var11) {
                  var11.printStackTrace();
                  break label146;
               }
            case 12:
               try {
                  var4 = this.m2944(new ByteArrayInputStream(this.f2801.getBytes()), 35632);
                  break;
               } catch (IOException var10) {
                  var10.printStackTrace();
                  break label146;
               }
            case 13:
               try {
                  var4 = this.m2944(new ByteArrayInputStream(this.f2800.getBytes()), 35632);
                  break;
               } catch (IOException var9) {
                  var9.printStackTrace();
                  break label146;
               }
            default:
               try {
                  var4 = this.m2944(mc.getResourceManager().getResource(new ResourceLocation(var1)).getInputStream(), 35632);
               } catch (IOException var8) {
                  var8.printStackTrace();
                  break label146;
               }
         }

         try {
            GL20.glAttachShader(var3, var4);
            int var5 = this.m2944(mc.getResourceManager().getResource(new ResourceLocation(var2)).getInputStream(), 35633);
            GL20.glAttachShader(var3, var5);
         } catch (IOException var7) {
            var7.printStackTrace();
         }
      }

      GL20.glLinkProgram(var3);
      int var24 = GL20.glGetProgrami(var3, 35714);
      if (var24 == 0) {
         throw new IllegalStateException("Shader failed to link!");
      } else {
         this.f2787 = var3;
      }
   }

   public C449(String var1, boolean var2) {
      int var3 = GL20.glCreateProgram();
      int var4 = this.m2944(new ByteArrayInputStream(var1.getBytes()), 35632);

      int var5;
      try {
         var5 = this.m2944(mc.getResourceManager().getResource(new ResourceLocation("Tenacity/Shaders/vertex.vsh")).getInputStream(), 35633);
      } catch (IOException var7) {
         throw new RuntimeException(var7);
      }

      GL20.glAttachShader(var3, var4);
      GL20.glAttachShader(var3, var5);
      GL20.glLinkProgram(var3);
      int var6 = GL20.glGetProgrami(var3, 35714);
      if (var6 == 0) {
         throw new IllegalStateException("Shader failed to link!");
      } else {
         this.f2787 = var3;
      }
   }

   public C449(String var1) {
      this(var1, "Tenacity/Shaders/vertex.vsh");
   }

   public void init() {
      GL20.glUseProgram(this.f2787);
   }

   public void unload() {
      GL20.glUseProgram(0);
   }

   public int getUniform(String var1) {
      return GL20.glGetUniformLocation(this.f2787, var1);
   }

   public void setUniformf(String var1, float... var2) {
      int var3 = GL20.glGetUniformLocation(this.f2787, var1);
      switch (var2.length) {
         case 1:
            GL20.glUniform1f(var3, var2[0]);
            break;
         case 2:
            GL20.glUniform2f(var3, var2[0], var2[1]);
            break;
         case 3:
            GL20.glUniform3f(var3, var2[0], var2[1], var2[2]);
            break;
         case 4:
            GL20.glUniform4f(var3, var2[0], var2[1], var2[2], var2[3]);
      }
   }

   public void setUniformi(String var1, int... var2) {
      int var3 = GL20.glGetUniformLocation(this.f2787, var1);
      if (var2.length > 1) {
         GL20.glUniform2i(var3, var2[0], var2[1]);
      } else {
         GL20.glUniform1i(var3, var2[0]);
      }
   }

   public void setUniformMatrix4(String var1, FloatBuffer var2) {
      GL20.glUniformMatrix4(this.getUniform(var1), false, var2);
   }

   public void delete() {
      GL20.glDeleteProgram(this.f2787);
   }

   public static void drawQuads(float var0, float var1, float var2, float var3) {
      GL11.glBegin(7);
      GL11.glTexCoord2f(0.0F, 0.0F);
      GL11.glVertex2f(var0, var1);
      GL11.glTexCoord2f(0.0F, 1.0F);
      GL11.glVertex2f(var0, var1 + var3);
      GL11.glTexCoord2f(1.0F, 1.0F);
      GL11.glVertex2f(var0 + var2, var1 + var3);
      GL11.glTexCoord2f(1.0F, 0.0F);
      GL11.glVertex2f(var0 + var2, var1);
      GL11.glEnd();
   }

   public static void drawQuads() {
      ScaledResolution var0 = C333.getScaledResolution();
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

   public static void drawQuads(float var0, float var1) {
      GL11.glBegin(7);
      GL11.glTexCoord2f(0.0F, 1.0F);
      GL11.glVertex2f(0.0F, 0.0F);
      GL11.glTexCoord2f(0.0F, 0.0F);
      GL11.glVertex2f(0.0F, var1);
      GL11.glTexCoord2f(1.0F, 0.0F);
      GL11.glVertex2f(var0, var1);
      GL11.glTexCoord2f(1.0F, 1.0F);
      GL11.glVertex2f(var0, 0.0F);
      GL11.glEnd();
   }

   private int m2944(InputStream var1, int var2) {
      int var3 = GL20.glCreateShader(var2);
      GL20.glShaderSource(var3, C410.readInputStream(var1));
      GL20.glCompileShader(var3);
      if (GL20.glGetShaderi(var3, 35713) == 0) {
         System.out.println(GL20.glGetShaderInfoLog(var3, 4096));
         throw new IllegalStateException(String.format("Shader (%s) failed to compile!", var2));
      } else {
         return var3;
      }
   }
}
