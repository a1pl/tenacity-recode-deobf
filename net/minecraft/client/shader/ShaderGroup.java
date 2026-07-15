package net.minecraft.client.shader;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.util.JsonException;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Matrix4f;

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

   public ShaderGroup(TextureManager var1, IResourceManager var2, Framebuffer var3, ResourceLocation var4) throws JsonException, IOException, JsonSyntaxException {
      this.resourceManager = var2;
      this.mainFramebuffer = var3;
      this.field_148036_j = 0.0F;
      this.field_148037_k = 0.0F;
      this.mainFramebufferWidth = var3.framebufferWidth;
      this.mainFramebufferHeight = var3.framebufferHeight;
      this.shaderGroupName = var4.toString();
      this.resetProjectionMatrix();
      this.parseGroup(var1, var4);
   }

   public void parseGroup(TextureManager param1, ResourceLocation param2) throws JsonException, IOException, JsonSyntaxException {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 0: new com/google/gson/JsonParser
         // Corpseflower: 3: dup
         // Corpseflower: 4: invokespecial com/google/gson/JsonParser.<init> ()V
         // Corpseflower: 7: astore 3
         // Corpseflower: 8: aconst_null
         // Corpseflower: 9: astore 4
         // Corpseflower: targets: block_2
      // Corpseflower: block_2:
         // Corpseflower: 0b: aload 0
         // Corpseflower: 0c: getfield net/minecraft/client/shader/ShaderGroup.resourceManager Lnet/minecraft/client/resources/IResourceManager;
         // Corpseflower: 0f: aload 2
         // Corpseflower: 10: invokeinterface net/minecraft/client/resources/IResourceManager.getResource (Lnet/minecraft/util/ResourceLocation;)Lnet/minecraft/client/resources/IResource; 2
         // Corpseflower: 15: astore 5
         // Corpseflower: 17: aload 5
         // Corpseflower: 19: invokeinterface net/minecraft/client/resources/IResource.getInputStream ()Ljava/io/InputStream; 1
         // Corpseflower: 1e: astore 4
         // Corpseflower: 20: aload 3
         // Corpseflower: 21: aload 4
         // Corpseflower: 23: getstatic com/google/common/base/Charsets.UTF_8 Ljava/nio/charset/Charset;
         // Corpseflower: 26: invokestatic org/apache/commons/io/IOUtils.toString (Ljava/io/InputStream;Ljava/nio/charset/Charset;)Ljava/lang/String;
         // Corpseflower: 29: invokevirtual com/google/gson/JsonParser.parse (Ljava/lang/String;)Lcom/google/gson/JsonElement;
         // Corpseflower: 2c: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
         // Corpseflower: 2f: astore 6
         // Corpseflower: 31: aload 6
         // Corpseflower: 33: ldc "targets"
         // Corpseflower: 35: invokestatic net/minecraft/util/JsonUtils.isJsonArray (Lcom/google/gson/JsonObject;Ljava/lang/String;)Z
         // Corpseflower: 38: ifeq 9d
         // Corpseflower: targets: block_10, block_3, exception -> block_26, exception -> block_28
      // Corpseflower: block_3:
         // Corpseflower: 3b: aload 6
         // Corpseflower: 3d: ldc "targets"
         // Corpseflower: 3f: invokevirtual com/google/gson/JsonObject.getAsJsonArray (Ljava/lang/String;)Lcom/google/gson/JsonArray;
         // Corpseflower: 42: astore 7
         // Corpseflower: 44: bipush 0
         // Corpseflower: 45: istore 8
         // Corpseflower: 47: aload 7
         // Corpseflower: 49: invokevirtual com/google/gson/JsonArray.iterator ()Ljava/util/Iterator;
         // Corpseflower: 4c: astore 9
         // Corpseflower: targets: block_4, exception -> block_26, exception -> block_28
      // Corpseflower: block_4:
         // Corpseflower: 4e: aload 9
         // Corpseflower: 50: invokeinterface java/util/Iterator.hasNext ()Z 1
         // Corpseflower: 55: ifeq 9d
         // Corpseflower: targets: block_10, block_5, exception -> block_33, exception -> block_30
      // Corpseflower: block_5:
         // Corpseflower: 58: aload 9
         // Corpseflower: 5a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
         // Corpseflower: 5f: checkcast com/google/gson/JsonElement
         // Corpseflower: 62: astore 10
         // Corpseflower: targets: block_6, exception -> block_33, exception -> block_30
      // Corpseflower: block_6:
         // Corpseflower: 64: aload 0
         // Corpseflower: 65: aload 10
         // Corpseflower: 67: invokespecial net/minecraft/client/shader/ShaderGroup.initTarget (Lcom/google/gson/JsonElement;)V
         // Corpseflower: targets: block_9, exception -> block_24, exception -> block_33, exception -> block_30
      // Corpseflower: block_9:
         // Corpseflower: 97: iinc 8 1
         // Corpseflower: targets: block_4
      // Corpseflower: block_10:
         // Corpseflower: 9d: aload 6
         // Corpseflower: 9f: ldc "passes"
         // Corpseflower: a1: invokestatic net/minecraft/util/JsonUtils.isJsonArray (Lcom/google/gson/JsonObject;Ljava/lang/String;)Z
         // Corpseflower: a4: ifeq 10a
         // Corpseflower: targets: block_18, block_11, exception -> block_34, exception -> block_31
      // Corpseflower: block_11:
         // Corpseflower: a7: aload 6
         // Corpseflower: a9: ldc "passes"
         // Corpseflower: ab: invokevirtual com/google/gson/JsonObject.getAsJsonArray (Ljava/lang/String;)Lcom/google/gson/JsonArray;
         // Corpseflower: ae: astore 7
         // Corpseflower: b0: bipush 0
         // Corpseflower: b1: istore 8
         // Corpseflower: b3: aload 7
         // Corpseflower: b5: invokevirtual com/google/gson/JsonArray.iterator ()Ljava/util/Iterator;
         // Corpseflower: b8: astore 9
         // Corpseflower: targets: block_12, exception -> block_34, exception -> block_31
      // Corpseflower: block_12:
         // Corpseflower: ba: aload 9
         // Corpseflower: bc: invokeinterface java/util/Iterator.hasNext ()Z 1
         // Corpseflower: c1: ifeq 10a
         // Corpseflower: targets: block_18, block_13, exception -> block_35, exception -> block_32
      // Corpseflower: block_13:
         // Corpseflower: c4: aload 9
         // Corpseflower: c6: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
         // Corpseflower: cb: checkcast com/google/gson/JsonElement
         // Corpseflower: ce: astore 10
         // Corpseflower: targets: block_14, exception -> block_35, exception -> block_32
      // Corpseflower: block_14:
         // Corpseflower: d0: aload 0
         // Corpseflower: d1: aload 1
         // Corpseflower: d2: aload 10
         // Corpseflower: d4: invokespecial net/minecraft/client/shader/ShaderGroup.parsePass (Lnet/minecraft/client/renderer/texture/TextureManager;Lcom/google/gson/JsonElement;)V
         // Corpseflower: targets: block_17, exception -> block_25, exception -> block_35, exception -> block_32
      // Corpseflower: block_17:
         // Corpseflower: 104: iinc 8 1
         // Corpseflower: targets: block_12
      // Corpseflower: block_18:
         // Corpseflower: 10a: aload 4
         // Corpseflower: 10c: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 10f: return
         // Corpseflower: targets: exit
      // Corpseflower: block_24:
         // Corpseflower: 6d: astore 11
         // Corpseflower: 6f: aload 11
         // Corpseflower: 71: invokestatic net/minecraft/client/util/JsonException.func_151379_a (Ljava/lang/Exception;)Lnet/minecraft/client/util/JsonException;
         // Corpseflower: 74: astore 12
         // Corpseflower: 76: aload 12
         // Corpseflower: 78: new java/lang/StringBuilder
         // Corpseflower: 7b: dup
         // Corpseflower: 7c: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 7f: ldc "targets["
         // Corpseflower: 81: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 84: iload 8
         // Corpseflower: 86: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
         // Corpseflower: 89: ldc "]"
         // Corpseflower: 8b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 8e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 91: invokevirtual net/minecraft/client/util/JsonException.func_151380_a (Ljava/lang/String;)V
         // Corpseflower: 94: aload 12
         // Corpseflower: 96: athrow
         // Corpseflower: targets: exit, exception -> block_33, exception -> block_30
      // Corpseflower: block_25:
         // Corpseflower: 0da: astore 11
         // Corpseflower: 0dc: aload 11
         // Corpseflower: 0de: invokestatic net/minecraft/client/util/JsonException.func_151379_a (Ljava/lang/Exception;)Lnet/minecraft/client/util/JsonException;
         // Corpseflower: 0e1: astore 12
         // Corpseflower: 0e3: aload 12
         // Corpseflower: 0e5: new java/lang/StringBuilder
         // Corpseflower: 0e8: dup
         // Corpseflower: 0e9: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 0ec: ldc "passes["
         // Corpseflower: 0ee: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0f1: iload 8
         // Corpseflower: 0f3: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
         // Corpseflower: 0f6: ldc "]"
         // Corpseflower: 0f8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0fb: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 0fe: invokevirtual net/minecraft/client/util/JsonException.func_151380_a (Ljava/lang/String;)V
         // Corpseflower: 101: aload 12
         // Corpseflower: 103: athrow
         // Corpseflower: targets: exit, exception -> block_35, exception -> block_32
      // Corpseflower: block_26:
         // Corpseflower: 112: astore 5
         // Corpseflower: 114: aload 5
         // Corpseflower: 116: invokestatic net/minecraft/client/util/JsonException.func_151379_a (Ljava/lang/Exception;)Lnet/minecraft/client/util/JsonException;
         // Corpseflower: 119: astore 6
         // Corpseflower: 11b: aload 6
         // Corpseflower: 11d: aload 2
         // Corpseflower: 11e: invokevirtual net/minecraft/util/ResourceLocation.getResourcePath ()Ljava/lang/String;
         // Corpseflower: 121: invokevirtual net/minecraft/client/util/JsonException.func_151381_b (Ljava/lang/String;)V
         // Corpseflower: 124: aload 6
         // Corpseflower: 126: athrow
         // Corpseflower: targets: exit, exception -> block_29
      // Corpseflower: block_28:
         // Corpseflower: 127: astore 13
         // Corpseflower: 129: aload 4
         // Corpseflower: 12b: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 12e: aload 13
         // Corpseflower: 130: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_29:
         // Corpseflower: 0: astore 13
         // Corpseflower: 0: aload 4
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_30:
         // Corpseflower: 0: astore 13
         // Corpseflower: 0: aload 4
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_31:
         // Corpseflower: 0: astore 13
         // Corpseflower: 0: aload 4
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_32:
         // Corpseflower: 0: astore 13
         // Corpseflower: 0: aload 4
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_33:
         // Corpseflower: 0: astore 5
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokestatic net/minecraft/client/util/JsonException.func_151379_a (Ljava/lang/Exception;)Lnet/minecraft/client/util/JsonException;
         // Corpseflower: 0: astore 6
         // Corpseflower: 0: aload 6
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokevirtual net/minecraft/util/ResourceLocation.getResourcePath ()Ljava/lang/String;
         // Corpseflower: 0: invokevirtual net/minecraft/client/util/JsonException.func_151381_b (Ljava/lang/String;)V
         // Corpseflower: 0: aload 6
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit, exception -> block_29
      // Corpseflower: block_34:
         // Corpseflower: 0: astore 5
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokestatic net/minecraft/client/util/JsonException.func_151379_a (Ljava/lang/Exception;)Lnet/minecraft/client/util/JsonException;
         // Corpseflower: 0: astore 6
         // Corpseflower: 0: aload 6
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokevirtual net/minecraft/util/ResourceLocation.getResourcePath ()Ljava/lang/String;
         // Corpseflower: 0: invokevirtual net/minecraft/client/util/JsonException.func_151381_b (Ljava/lang/String;)V
         // Corpseflower: 0: aload 6
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit, exception -> block_29
      // Corpseflower: block_35:
         // Corpseflower: 0: astore 5
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokestatic net/minecraft/client/util/JsonException.func_151379_a (Ljava/lang/Exception;)Lnet/minecraft/client/util/JsonException;
         // Corpseflower: 0: astore 6
         // Corpseflower: 0: aload 6
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokevirtual net/minecraft/util/ResourceLocation.getResourcePath ()Ljava/lang/String;
         // Corpseflower: 0: invokevirtual net/minecraft/client/util/JsonException.func_151381_b (Ljava/lang/String;)V
         // Corpseflower: 0: aload 6
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit, exception -> block_29
      throw new IllegalStateException("Corpseflower linearized fallback");
   }

   private void initTarget(JsonElement var1) throws JsonException {
      if (JsonUtils.isString(var1)) {
         this.addFramebuffer(var1.getAsString(), this.mainFramebufferWidth, this.mainFramebufferHeight);
      } else {
         JsonObject var2 = JsonUtils.getJsonObject(var1, "target");
         String var3 = JsonUtils.getString(var2, "name");
         int var4 = JsonUtils.getInt(var2, "width", this.mainFramebufferWidth);
         int var5 = JsonUtils.getInt(var2, "height", this.mainFramebufferHeight);
         if (this.mapFramebuffers.containsKey(var3)) {
            throw new JsonException(var3 + " is already defined");
         }

         this.addFramebuffer(var3, var4, var5);
      }
   }

   private void parsePass(TextureManager var1, JsonElement var2) throws JsonException, IOException {
      JsonObject var3 = JsonUtils.getJsonObject(var2, "pass");
      String var4 = JsonUtils.getString(var3, "name");
      String var5 = JsonUtils.getString(var3, "intarget");
      String var6 = JsonUtils.getString(var3, "outtarget");
      Framebuffer var7 = this.getFramebuffer(var5);
      Framebuffer var8 = this.getFramebuffer(var6);
      if (var7 == null) {
         throw new JsonException("Input target '" + var5 + "' does not exist");
      } else if (var8 == null) {
         throw new JsonException("Output target '" + var6 + "' does not exist");
      } else {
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

                     var1.bindTexture(var18);
                     ITextureObject var19 = var1.getTexture(var18);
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
                     var9.addAuxFramebuffer(var30, var17, var17.framebufferTextureWidth, var17.framebufferTextureHeight);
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
   }

   private void initUniform(JsonElement var1) throws JsonException {
      JsonObject var2 = JsonUtils.getJsonObject(var1, "uniform");
      String var3 = JsonUtils.getString(var2, "name");
      ShaderUniform var4 = this.listShaders.get(this.listShaders.size() - 1).getShaderManager().getShaderUniform(var3);
      if (var4 == null) {
         throw new JsonException("Uniform '" + var3 + "' does not exist");
      } else {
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
   }

   public Framebuffer getFramebufferRaw(String var1) {
      return this.mapFramebuffers.get(var1);
   }

   public void addFramebuffer(String var1, int var2, int var3) {
      Framebuffer var4 = new Framebuffer(var2, var3, true);
      var4.setFramebufferColor(0.0F, 0.0F, 0.0F, 0.0F);
      this.mapFramebuffers.put(var1, var4);
      if (var2 == this.mainFramebufferWidth && var3 == this.mainFramebufferHeight) {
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

   public Shader addShader(String var1, Framebuffer var2, Framebuffer var3) throws JsonException, IOException {
      Shader var4 = new Shader(this.resourceManager, var1, var2, var3);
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

   public void createBindFramebuffers(int var1, int var2) {
      this.mainFramebufferWidth = this.mainFramebuffer.framebufferTextureWidth;
      this.mainFramebufferHeight = this.mainFramebuffer.framebufferTextureHeight;
      this.resetProjectionMatrix();

      for (Shader var4 : this.listShaders) {
         var4.setProjectionMatrix(this.projectionMatrix);
      }

      for (Framebuffer var6 : this.listFramebuffers) {
         var6.createBindFramebuffer(var1, var2);
      }
   }

   public void loadShaderGroup(float var1) {
      if (var1 < this.field_148037_k) {
         this.field_148036_j = this.field_148036_j + (1.0F - this.field_148037_k);
         this.field_148036_j += var1;
      } else {
         this.field_148036_j = this.field_148036_j + (var1 - this.field_148037_k);
      }

      this.field_148037_k = var1;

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

   private Framebuffer getFramebuffer(String var1) {
      return var1 == null ? null : (var1.equals("minecraft:main") ? this.mainFramebuffer : this.mapFramebuffers.get(var1));
   }
}
