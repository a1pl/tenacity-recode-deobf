package net.minecraft.client.shader;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.util.JsonBlendingMode;
import net.minecraft.client.util.JsonException;
import net.minecraft.util.JsonUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ShaderManager {
   private static final Logger logger = LogManager.getLogger();
   private static final ShaderDefault defaultShaderUniform = new ShaderDefault();
   private static ShaderManager staticShaderManager = null;
   private static int currentProgram = -1;
   private static boolean field_148000_e = true;
   private final Map<String, Object> shaderSamplers;
   private final List<String> samplerNames;
   private final List<Integer> shaderSamplerLocations;
   private final List<ShaderUniform> shaderUniforms;
   private final List<Integer> shaderUniformLocations;
   private final Map<String, ShaderUniform> mappedShaderUniforms;
   private final int program;
   private final String programFilename;
   private final boolean useFaceCulling;
   private boolean isDirty;
   private final JsonBlendingMode field_148016_p;
   private final List<Integer> attribLocations;
   private final List<String> attributes;
   private final ShaderLoader vertexShaderLoader;
   private final ShaderLoader fragmentShaderLoader;

   public ShaderManager(IResourceManager param1, String param2) throws JsonException, IOException {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 00: aload 0
         // Corpseflower: 01: invokespecial java/lang/Object.<init> ()V
         // Corpseflower: 04: aload 0
         // Corpseflower: 05: invokestatic com/google/common/collect/Maps.newHashMap ()Ljava/util/HashMap;
         // Corpseflower: 08: putfield net/minecraft/client/shader/ShaderManager.shaderSamplers Ljava/util/Map;
         // Corpseflower: 0b: aload 0
         // Corpseflower: 0c: invokestatic com/google/common/collect/Lists.newArrayList ()Ljava/util/ArrayList;
         // Corpseflower: 0f: putfield net/minecraft/client/shader/ShaderManager.samplerNames Ljava/util/List;
         // Corpseflower: 12: aload 0
         // Corpseflower: 13: invokestatic com/google/common/collect/Lists.newArrayList ()Ljava/util/ArrayList;
         // Corpseflower: 16: putfield net/minecraft/client/shader/ShaderManager.shaderSamplerLocations Ljava/util/List;
         // Corpseflower: 19: aload 0
         // Corpseflower: 1a: invokestatic com/google/common/collect/Lists.newArrayList ()Ljava/util/ArrayList;
         // Corpseflower: 1d: putfield net/minecraft/client/shader/ShaderManager.shaderUniforms Ljava/util/List;
         // Corpseflower: 20: aload 0
         // Corpseflower: 21: invokestatic com/google/common/collect/Lists.newArrayList ()Ljava/util/ArrayList;
         // Corpseflower: 24: putfield net/minecraft/client/shader/ShaderManager.shaderUniformLocations Ljava/util/List;
         // Corpseflower: 27: aload 0
         // Corpseflower: 28: invokestatic com/google/common/collect/Maps.newHashMap ()Ljava/util/HashMap;
         // Corpseflower: 2b: putfield net/minecraft/client/shader/ShaderManager.mappedShaderUniforms Ljava/util/Map;
         // Corpseflower: 2e: new com/google/gson/JsonParser
         // Corpseflower: 31: dup
         // Corpseflower: 32: invokespecial com/google/gson/JsonParser.<init> ()V
         // Corpseflower: 35: astore 3
         // Corpseflower: 36: new net/minecraft/util/ResourceLocation
         // Corpseflower: 39: dup
         // Corpseflower: 3a: new java/lang/StringBuilder
         // Corpseflower: 3d: dup
         // Corpseflower: 3e: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 41: ldc "shaders/program/"
         // Corpseflower: 43: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 46: aload 2
         // Corpseflower: 47: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 4a: ldc ".json"
         // Corpseflower: 4c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 4f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 52: invokespecial net/minecraft/util/ResourceLocation.<init> (Ljava/lang/String;)V
         // Corpseflower: 55: astore 4
         // Corpseflower: 57: aload 0
         // Corpseflower: 58: aload 2
         // Corpseflower: 59: putfield net/minecraft/client/shader/ShaderManager.programFilename Ljava/lang/String;
         // Corpseflower: 5c: aconst_null
         // Corpseflower: 5d: astore 5
         // Corpseflower: targets: block_2
      // Corpseflower: block_2:
         // Corpseflower: 5f: aload 1
         // Corpseflower: 60: aload 4
         // Corpseflower: 62: invokeinterface net/minecraft/client/resources/IResourceManager.getResource (Lnet/minecraft/util/ResourceLocation;)Lnet/minecraft/client/resources/IResource; 2
         // Corpseflower: 67: invokeinterface net/minecraft/client/resources/IResource.getInputStream ()Ljava/io/InputStream; 1
         // Corpseflower: 6c: astore 5
         // Corpseflower: 6e: aload 3
         // Corpseflower: 6f: aload 5
         // Corpseflower: 71: getstatic com/google/common/base/Charsets.UTF_8 Ljava/nio/charset/Charset;
         // Corpseflower: 74: invokestatic org/apache/commons/io/IOUtils.toString (Ljava/io/InputStream;Ljava/nio/charset/Charset;)Ljava/lang/String;
         // Corpseflower: 77: invokevirtual com/google/gson/JsonParser.parse (Ljava/lang/String;)Lcom/google/gson/JsonElement;
         // Corpseflower: 7a: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
         // Corpseflower: 7d: astore 6
         // Corpseflower: 7f: aload 6
         // Corpseflower: 81: ldc "vertex"
         // Corpseflower: 83: invokestatic net/minecraft/util/JsonUtils.getString (Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/String;
         // Corpseflower: 86: astore 7
         // Corpseflower: 88: aload 6
         // Corpseflower: 8a: ldc "fragment"
         // Corpseflower: 8c: invokestatic net/minecraft/util/JsonUtils.getString (Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/String;
         // Corpseflower: 8f: astore 8
         // Corpseflower: 91: aload 6
         // Corpseflower: 93: ldc "samplers"
         // Corpseflower: 95: aconst_null
         // Corpseflower: 96: checkcast com/google/gson/JsonArray
         // Corpseflower: 99: invokestatic net/minecraft/util/JsonUtils.getJsonArray (Lcom/google/gson/JsonObject;Ljava/lang/String;Lcom/google/gson/JsonArray;)Lcom/google/gson/JsonArray;
         // Corpseflower: 9c: astore 9
         // Corpseflower: 9e: aload 9
         // Corpseflower: a0: ifnull fc
         // Corpseflower: targets: block_10, block_3, exception -> block_41, exception -> block_43
      // Corpseflower: block_3:
         // Corpseflower: a3: bipush 0
         // Corpseflower: a4: istore 10
         // Corpseflower: a6: aload 9
         // Corpseflower: a8: invokevirtual com/google/gson/JsonArray.iterator ()Ljava/util/Iterator;
         // Corpseflower: ab: astore 11
         // Corpseflower: targets: block_4, exception -> block_41, exception -> block_43
      // Corpseflower: block_4:
         // Corpseflower: ad: aload 11
         // Corpseflower: af: invokeinterface java/util/Iterator.hasNext ()Z 1
         // Corpseflower: b4: ifeq fc
         // Corpseflower: targets: block_10, block_5, exception -> block_46, exception -> block_53
      // Corpseflower: block_5:
         // Corpseflower: b7: aload 11
         // Corpseflower: b9: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
         // Corpseflower: be: checkcast com/google/gson/JsonElement
         // Corpseflower: c1: astore 12
         // Corpseflower: targets: block_6, exception -> block_46, exception -> block_53
      // Corpseflower: block_6:
         // Corpseflower: c3: aload 0
         // Corpseflower: c4: aload 12
         // Corpseflower: c6: invokespecial net/minecraft/client/shader/ShaderManager.parseSampler (Lcom/google/gson/JsonElement;)V
         // Corpseflower: targets: block_9, exception -> block_38, exception -> block_46, exception -> block_53
      // Corpseflower: block_9:
         // Corpseflower: f6: iinc 10 1
         // Corpseflower: targets: block_4
      // Corpseflower: block_10:
         // Corpseflower: 0fc: aload 6
         // Corpseflower: 0fe: ldc "attributes"
         // Corpseflower: 100: aconst_null
         // Corpseflower: 101: checkcast com/google/gson/JsonArray
         // Corpseflower: 104: invokestatic net/minecraft/util/JsonUtils.getJsonArray (Lcom/google/gson/JsonObject;Ljava/lang/String;Lcom/google/gson/JsonArray;)Lcom/google/gson/JsonArray;
         // Corpseflower: 107: astore 10
         // Corpseflower: 109: aload 10
         // Corpseflower: 10b: ifnull 18d
         // Corpseflower: targets: block_19, block_11, exception -> block_47, exception -> block_54
      // Corpseflower: block_11:
         // Corpseflower: 10e: bipush 0
         // Corpseflower: 10f: istore 11
         // Corpseflower: 111: aload 0
         // Corpseflower: 112: aload 10
         // Corpseflower: 114: invokevirtual com/google/gson/JsonArray.size ()I
         // Corpseflower: 117: invokestatic com/google/common/collect/Lists.newArrayListWithCapacity (I)Ljava/util/ArrayList;
         // Corpseflower: 11a: putfield net/minecraft/client/shader/ShaderManager.attribLocations Ljava/util/List;
         // Corpseflower: 11d: aload 0
         // Corpseflower: 11e: aload 10
         // Corpseflower: 120: invokevirtual com/google/gson/JsonArray.size ()I
         // Corpseflower: 123: invokestatic com/google/common/collect/Lists.newArrayListWithCapacity (I)Ljava/util/ArrayList;
         // Corpseflower: 126: putfield net/minecraft/client/shader/ShaderManager.attributes Ljava/util/List;
         // Corpseflower: 129: aload 10
         // Corpseflower: 12b: invokevirtual com/google/gson/JsonArray.iterator ()Ljava/util/Iterator;
         // Corpseflower: 12e: astore 12
         // Corpseflower: targets: block_12, exception -> block_47, exception -> block_54
      // Corpseflower: block_12:
         // Corpseflower: 130: aload 12
         // Corpseflower: 132: invokeinterface java/util/Iterator.hasNext ()Z 1
         // Corpseflower: 137: ifeq 18a
         // Corpseflower: targets: block_20, block_13, exception -> block_44, exception -> block_51
      // Corpseflower: block_13:
         // Corpseflower: 13a: aload 12
         // Corpseflower: 13c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
         // Corpseflower: 141: checkcast com/google/gson/JsonElement
         // Corpseflower: 144: astore 13
         // Corpseflower: targets: block_14, exception -> block_44, exception -> block_51
      // Corpseflower: block_14:
         // Corpseflower: 146: aload 0
         // Corpseflower: 147: getfield net/minecraft/client/shader/ShaderManager.attributes Ljava/util/List;
         // Corpseflower: 14a: aload 13
         // Corpseflower: 14c: ldc "attribute"
         // Corpseflower: 14e: invokestatic net/minecraft/util/JsonUtils.getString (Lcom/google/gson/JsonElement;Ljava/lang/String;)Ljava/lang/String;
         // Corpseflower: 151: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // Corpseflower: 156: pop
         // Corpseflower: targets: block_17, exception -> block_39, exception -> block_44, exception -> block_51
      // Corpseflower: block_17:
         // Corpseflower: 184: iinc 11 1
         // Corpseflower: targets: block_12
      // Corpseflower: block_19:
         // Corpseflower: 18d: aload 0
         // Corpseflower: 18e: aconst_null
         // Corpseflower: 18f: putfield net/minecraft/client/shader/ShaderManager.attribLocations Ljava/util/List;
         // Corpseflower: 192: aload 0
         // Corpseflower: 193: aconst_null
         // Corpseflower: 194: putfield net/minecraft/client/shader/ShaderManager.attributes Ljava/util/List;
         // Corpseflower: targets: block_20, exception -> block_47, exception -> block_54
      // Corpseflower: block_20:
         // Corpseflower: 197: aload 6
         // Corpseflower: 199: ldc "uniforms"
         // Corpseflower: 19b: aconst_null
         // Corpseflower: 19c: checkcast com/google/gson/JsonArray
         // Corpseflower: 19f: invokestatic net/minecraft/util/JsonUtils.getJsonArray (Lcom/google/gson/JsonObject;Ljava/lang/String;Lcom/google/gson/JsonArray;)Lcom/google/gson/JsonArray;
         // Corpseflower: 1a2: astore 11
         // Corpseflower: 1a4: aload 11
         // Corpseflower: 1a6: ifnull 202
         // Corpseflower: targets: block_28, block_21, exception -> block_45, exception -> block_52
      // Corpseflower: block_21:
         // Corpseflower: 1a9: bipush 0
         // Corpseflower: 1aa: istore 12
         // Corpseflower: 1ac: aload 11
         // Corpseflower: 1ae: invokevirtual com/google/gson/JsonArray.iterator ()Ljava/util/Iterator;
         // Corpseflower: 1b1: astore 13
         // Corpseflower: targets: block_22, exception -> block_45, exception -> block_52
      // Corpseflower: block_22:
         // Corpseflower: 1b3: aload 13
         // Corpseflower: 1b5: invokeinterface java/util/Iterator.hasNext ()Z 1
         // Corpseflower: 1ba: ifeq 202
         // Corpseflower: targets: block_28, block_23, exception -> block_48, exception -> block_55
      // Corpseflower: block_23:
         // Corpseflower: 1bd: aload 13
         // Corpseflower: 1bf: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
         // Corpseflower: 1c4: checkcast com/google/gson/JsonElement
         // Corpseflower: 1c7: astore 14
         // Corpseflower: targets: block_24, exception -> block_48, exception -> block_55
      // Corpseflower: block_24:
         // Corpseflower: 1c9: aload 0
         // Corpseflower: 1ca: aload 14
         // Corpseflower: 1cc: invokespecial net/minecraft/client/shader/ShaderManager.parseUniform (Lcom/google/gson/JsonElement;)V
         // Corpseflower: targets: block_27, exception -> block_40, exception -> block_48, exception -> block_55
      // Corpseflower: block_27:
         // Corpseflower: 1fc: iinc 12 1
         // Corpseflower: targets: block_22
      // Corpseflower: block_28:
         // Corpseflower: 202: aload 0
         // Corpseflower: 203: aload 6
         // Corpseflower: 205: ldc "blend"
         // Corpseflower: 207: aconst_null
         // Corpseflower: 208: checkcast com/google/gson/JsonObject
         // Corpseflower: 20b: invokestatic net/minecraft/util/JsonUtils.getJsonObject (Lcom/google/gson/JsonObject;Ljava/lang/String;Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;
         // Corpseflower: 20e: invokestatic net/minecraft/client/util/JsonBlendingMode.func_148110_a (Lcom/google/gson/JsonObject;)Lnet/minecraft/client/util/JsonBlendingMode;
         // Corpseflower: 211: putfield net/minecraft/client/shader/ShaderManager.field_148016_p Lnet/minecraft/client/util/JsonBlendingMode;
         // Corpseflower: 214: aload 0
         // Corpseflower: 215: aload 6
         // Corpseflower: 217: ldc "cull"
         // Corpseflower: 219: bipush 1
         // Corpseflower: 21a: invokestatic net/minecraft/util/JsonUtils.getBoolean (Lcom/google/gson/JsonObject;Ljava/lang/String;Z)Z
         // Corpseflower: 21d: putfield net/minecraft/client/shader/ShaderManager.useFaceCulling Z
         // Corpseflower: 220: aload 0
         // Corpseflower: 221: aload 1
         // Corpseflower: 222: getstatic net/minecraft/client/shader/ShaderLoader$ShaderType.VERTEX Lnet/minecraft/client/shader/ShaderLoader$ShaderType;
         // Corpseflower: 225: aload 7
         // Corpseflower: 227: invokestatic net/minecraft/client/shader/ShaderLoader.loadShader (Lnet/minecraft/client/resources/IResourceManager;Lnet/minecraft/client/shader/ShaderLoader$ShaderType;Ljava/lang/String;)Lnet/minecraft/client/shader/ShaderLoader;
         // Corpseflower: 22a: putfield net/minecraft/client/shader/ShaderManager.vertexShaderLoader Lnet/minecraft/client/shader/ShaderLoader;
         // Corpseflower: 22d: aload 0
         // Corpseflower: 22e: aload 1
         // Corpseflower: 22f: getstatic net/minecraft/client/shader/ShaderLoader$ShaderType.FRAGMENT Lnet/minecraft/client/shader/ShaderLoader$ShaderType;
         // Corpseflower: 232: aload 8
         // Corpseflower: 234: invokestatic net/minecraft/client/shader/ShaderLoader.loadShader (Lnet/minecraft/client/resources/IResourceManager;Lnet/minecraft/client/shader/ShaderLoader$ShaderType;Ljava/lang/String;)Lnet/minecraft/client/shader/ShaderLoader;
         // Corpseflower: 237: putfield net/minecraft/client/shader/ShaderManager.fragmentShaderLoader Lnet/minecraft/client/shader/ShaderLoader;
         // Corpseflower: 23a: aload 0
         // Corpseflower: 23b: invokestatic net/minecraft/client/shader/ShaderLinkHelper.getStaticShaderLinkHelper ()Lnet/minecraft/client/shader/ShaderLinkHelper;
         // Corpseflower: 23e: invokevirtual net/minecraft/client/shader/ShaderLinkHelper.createProgram ()I
         // Corpseflower: 241: putfield net/minecraft/client/shader/ShaderManager.program I
         // Corpseflower: 244: invokestatic net/minecraft/client/shader/ShaderLinkHelper.getStaticShaderLinkHelper ()Lnet/minecraft/client/shader/ShaderLinkHelper;
         // Corpseflower: 247: aload 0
         // Corpseflower: 248: invokevirtual net/minecraft/client/shader/ShaderLinkHelper.linkProgram (Lnet/minecraft/client/shader/ShaderManager;)V
         // Corpseflower: 24b: aload 0
         // Corpseflower: 24c: invokespecial net/minecraft/client/shader/ShaderManager.setupUniforms ()V
         // Corpseflower: 24f: aload 0
         // Corpseflower: 250: getfield net/minecraft/client/shader/ShaderManager.attributes Ljava/util/List;
         // Corpseflower: 253: ifnull 294
         // Corpseflower: targets: block_32, block_29, exception -> block_49, exception -> block_56
      // Corpseflower: block_29:
         // Corpseflower: 256: aload 0
         // Corpseflower: 257: getfield net/minecraft/client/shader/ShaderManager.attributes Ljava/util/List;
         // Corpseflower: 25a: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
         // Corpseflower: 25f: astore 12
         // Corpseflower: targets: block_30, exception -> block_49, exception -> block_56
      // Corpseflower: block_30:
         // Corpseflower: 261: aload 12
         // Corpseflower: 263: invokeinterface java/util/Iterator.hasNext ()Z 1
         // Corpseflower: 268: ifeq 294
         // Corpseflower: targets: block_32, block_31, exception -> block_49, exception -> block_56
      // Corpseflower: block_31:
         // Corpseflower: 26b: aload 12
         // Corpseflower: 26d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
         // Corpseflower: 272: checkcast java/lang/String
         // Corpseflower: 275: astore 13
         // Corpseflower: 277: aload 0
         // Corpseflower: 278: getfield net/minecraft/client/shader/ShaderManager.program I
         // Corpseflower: 27b: aload 13
         // Corpseflower: 27d: invokestatic net/minecraft/client/renderer/OpenGlHelper.glGetAttribLocation (ILjava/lang/CharSequence;)I
         // Corpseflower: 280: istore 14
         // Corpseflower: 282: aload 0
         // Corpseflower: 283: getfield net/minecraft/client/shader/ShaderManager.attribLocations Ljava/util/List;
         // Corpseflower: 286: iload 14
         // Corpseflower: 288: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // Corpseflower: 28b: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // Corpseflower: 290: pop
         // Corpseflower: targets: block_30, exception -> block_49, exception -> block_56
      // Corpseflower: block_32:
         // Corpseflower: 294: aload 5
         // Corpseflower: 296: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 299: aload 0
         // Corpseflower: 2bc: invokevirtual net/minecraft/client/shader/ShaderManager.markDirty ()V
         // Corpseflower: 2bd: return
         // Corpseflower: targets: exit
      // Corpseflower: block_38:
         // Corpseflower: cc: astore 13
         // Corpseflower: ce: aload 13
         // Corpseflower: d0: invokestatic net/minecraft/client/util/JsonException.func_151379_a (Ljava/lang/Exception;)Lnet/minecraft/client/util/JsonException;
         // Corpseflower: d3: astore 14
         // Corpseflower: d5: aload 14
         // Corpseflower: d7: new java/lang/StringBuilder
         // Corpseflower: da: dup
         // Corpseflower: db: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: de: ldc "samplers["
         // Corpseflower: e0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: e3: iload 10
         // Corpseflower: e5: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
         // Corpseflower: e8: ldc "]"
         // Corpseflower: ea: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: ed: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: f0: invokevirtual net/minecraft/client/util/JsonException.func_151380_a (Ljava/lang/String;)V
         // Corpseflower: f3: aload 14
         // Corpseflower: f5: athrow
         // Corpseflower: targets: exit, exception -> block_46, exception -> block_53
      // Corpseflower: block_39:
         // Corpseflower: 15a: astore 14
         // Corpseflower: 15c: aload 14
         // Corpseflower: 15e: invokestatic net/minecraft/client/util/JsonException.func_151379_a (Ljava/lang/Exception;)Lnet/minecraft/client/util/JsonException;
         // Corpseflower: 161: astore 15
         // Corpseflower: 163: aload 15
         // Corpseflower: 165: new java/lang/StringBuilder
         // Corpseflower: 168: dup
         // Corpseflower: 169: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 16c: ldc "attributes["
         // Corpseflower: 16e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 171: iload 11
         // Corpseflower: 173: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
         // Corpseflower: 176: ldc "]"
         // Corpseflower: 178: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 17b: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 17e: invokevirtual net/minecraft/client/util/JsonException.func_151380_a (Ljava/lang/String;)V
         // Corpseflower: 181: aload 15
         // Corpseflower: 183: athrow
         // Corpseflower: targets: exit, exception -> block_44, exception -> block_51
      // Corpseflower: block_40:
         // Corpseflower: 1d2: astore 15
         // Corpseflower: 1d4: aload 15
         // Corpseflower: 1d6: invokestatic net/minecraft/client/util/JsonException.func_151379_a (Ljava/lang/Exception;)Lnet/minecraft/client/util/JsonException;
         // Corpseflower: 1d9: astore 16
         // Corpseflower: 1db: aload 16
         // Corpseflower: 1dd: new java/lang/StringBuilder
         // Corpseflower: 1e0: dup
         // Corpseflower: 1e1: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 1e4: ldc "uniforms["
         // Corpseflower: 1e6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 1e9: iload 12
         // Corpseflower: 1eb: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
         // Corpseflower: 1ee: ldc "]"
         // Corpseflower: 1f0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 1f3: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 1f6: invokevirtual net/minecraft/client/util/JsonException.func_151380_a (Ljava/lang/String;)V
         // Corpseflower: 1f9: aload 16
         // Corpseflower: 1fb: athrow
         // Corpseflower: targets: exit, exception -> block_48, exception -> block_55
      // Corpseflower: block_41:
         // Corpseflower: 29c: astore 6
         // Corpseflower: 29e: aload 6
         // Corpseflower: 2a0: invokestatic net/minecraft/client/util/JsonException.func_151379_a (Ljava/lang/Exception;)Lnet/minecraft/client/util/JsonException;
         // Corpseflower: 2a3: astore 7
         // Corpseflower: 2a5: aload 7
         // Corpseflower: 2a7: aload 4
         // Corpseflower: 2a9: invokevirtual net/minecraft/util/ResourceLocation.getResourcePath ()Ljava/lang/String;
         // Corpseflower: 2ac: invokevirtual net/minecraft/client/util/JsonException.func_151381_b (Ljava/lang/String;)V
         // Corpseflower: 2af: aload 7
         // Corpseflower: 2b1: athrow
         // Corpseflower: targets: exit, exception -> block_50
      // Corpseflower: block_43:
         // Corpseflower: 2b2: astore 17
         // Corpseflower: 2b4: aload 5
         // Corpseflower: 2b6: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 2b9: aload 17
         // Corpseflower: 2bb: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_44:
         // Corpseflower: 0: astore 6
         // Corpseflower: 0: aload 6
         // Corpseflower: 0: invokestatic net/minecraft/client/util/JsonException.func_151379_a (Ljava/lang/Exception;)Lnet/minecraft/client/util/JsonException;
         // Corpseflower: 0: astore 7
         // Corpseflower: 0: aload 7
         // Corpseflower: 0: aload 4
         // Corpseflower: 0: invokevirtual net/minecraft/util/ResourceLocation.getResourcePath ()Ljava/lang/String;
         // Corpseflower: 0: invokevirtual net/minecraft/client/util/JsonException.func_151381_b (Ljava/lang/String;)V
         // Corpseflower: 0: aload 7
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit, exception -> block_43
      // Corpseflower: block_45:
         // Corpseflower: 0: astore 6
         // Corpseflower: 0: aload 6
         // Corpseflower: 0: invokestatic net/minecraft/client/util/JsonException.func_151379_a (Ljava/lang/Exception;)Lnet/minecraft/client/util/JsonException;
         // Corpseflower: 0: astore 7
         // Corpseflower: 0: aload 7
         // Corpseflower: 0: aload 4
         // Corpseflower: 0: invokevirtual net/minecraft/util/ResourceLocation.getResourcePath ()Ljava/lang/String;
         // Corpseflower: 0: invokevirtual net/minecraft/client/util/JsonException.func_151381_b (Ljava/lang/String;)V
         // Corpseflower: 0: aload 7
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit, exception -> block_43
      // Corpseflower: block_46:
         // Corpseflower: 0: astore 6
         // Corpseflower: 0: aload 6
         // Corpseflower: 0: invokestatic net/minecraft/client/util/JsonException.func_151379_a (Ljava/lang/Exception;)Lnet/minecraft/client/util/JsonException;
         // Corpseflower: 0: astore 7
         // Corpseflower: 0: aload 7
         // Corpseflower: 0: aload 4
         // Corpseflower: 0: invokevirtual net/minecraft/util/ResourceLocation.getResourcePath ()Ljava/lang/String;
         // Corpseflower: 0: invokevirtual net/minecraft/client/util/JsonException.func_151381_b (Ljava/lang/String;)V
         // Corpseflower: 0: aload 7
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit, exception -> block_43
      // Corpseflower: block_47:
         // Corpseflower: 0: astore 6
         // Corpseflower: 0: aload 6
         // Corpseflower: 0: invokestatic net/minecraft/client/util/JsonException.func_151379_a (Ljava/lang/Exception;)Lnet/minecraft/client/util/JsonException;
         // Corpseflower: 0: astore 7
         // Corpseflower: 0: aload 7
         // Corpseflower: 0: aload 4
         // Corpseflower: 0: invokevirtual net/minecraft/util/ResourceLocation.getResourcePath ()Ljava/lang/String;
         // Corpseflower: 0: invokevirtual net/minecraft/client/util/JsonException.func_151381_b (Ljava/lang/String;)V
         // Corpseflower: 0: aload 7
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit, exception -> block_43
      // Corpseflower: block_48:
         // Corpseflower: 0: astore 6
         // Corpseflower: 0: aload 6
         // Corpseflower: 0: invokestatic net/minecraft/client/util/JsonException.func_151379_a (Ljava/lang/Exception;)Lnet/minecraft/client/util/JsonException;
         // Corpseflower: 0: astore 7
         // Corpseflower: 0: aload 7
         // Corpseflower: 0: aload 4
         // Corpseflower: 0: invokevirtual net/minecraft/util/ResourceLocation.getResourcePath ()Ljava/lang/String;
         // Corpseflower: 0: invokevirtual net/minecraft/client/util/JsonException.func_151381_b (Ljava/lang/String;)V
         // Corpseflower: 0: aload 7
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit, exception -> block_43
      // Corpseflower: block_49:
         // Corpseflower: 0: astore 6
         // Corpseflower: 0: aload 6
         // Corpseflower: 0: invokestatic net/minecraft/client/util/JsonException.func_151379_a (Ljava/lang/Exception;)Lnet/minecraft/client/util/JsonException;
         // Corpseflower: 0: astore 7
         // Corpseflower: 0: aload 7
         // Corpseflower: 0: aload 4
         // Corpseflower: 0: invokevirtual net/minecraft/util/ResourceLocation.getResourcePath ()Ljava/lang/String;
         // Corpseflower: 0: invokevirtual net/minecraft/client/util/JsonException.func_151381_b (Ljava/lang/String;)V
         // Corpseflower: 0: aload 7
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit, exception -> block_43
      // Corpseflower: block_50:
         // Corpseflower: 0: astore 17
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 17
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_51:
         // Corpseflower: 0: astore 17
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 17
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_52:
         // Corpseflower: 0: astore 17
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 17
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_53:
         // Corpseflower: 0: astore 17
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 17
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_54:
         // Corpseflower: 0: astore 17
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 17
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_55:
         // Corpseflower: 0: astore 17
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 17
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_56:
         // Corpseflower: 0: astore 17
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokestatic org/apache/commons/io/IOUtils.closeQuietly (Ljava/io/InputStream;)V
         // Corpseflower: 0: aload 17
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      throw new IllegalStateException("Corpseflower linearized fallback");
   }

   public void deleteShader() {
      ShaderLinkHelper.getStaticShaderLinkHelper().deleteShader(this);
   }

   public void endShader() {
      OpenGlHelper.glUseProgram(0);
      currentProgram = -1;
      staticShaderManager = null;
      field_148000_e = true;

      for (int var1 = 0; var1 < this.shaderSamplerLocations.size(); var1++) {
         if (this.shaderSamplers.get(this.samplerNames.get(var1)) != null) {
            GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit + var1);
            GlStateManager.bindTexture(0);
         }
      }
   }

   public void useShader() {
      this.isDirty = false;
      staticShaderManager = this;
      this.field_148016_p.func_148109_a();
      if (this.program != currentProgram) {
         OpenGlHelper.glUseProgram(this.program);
         currentProgram = this.program;
      }

      if (this.useFaceCulling) {
         GlStateManager.enableCull();
      } else {
         GlStateManager.disableCull();
      }

      for (int var1 = 0; var1 < this.shaderSamplerLocations.size(); var1++) {
         if (this.shaderSamplers.get(this.samplerNames.get(var1)) != null) {
            GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit + var1);
            GlStateManager.enableTexture2D();
            Object var2 = this.shaderSamplers.get(this.samplerNames.get(var1));
            int var3 = -1;
            if (var2 instanceof Framebuffer) {
               var3 = ((Framebuffer)var2).framebufferTexture;
            } else if (var2 instanceof ITextureObject) {
               var3 = ((ITextureObject)var2).getGlTextureId();
            } else if (var2 instanceof Integer) {
               var3 = (Integer)var2;
            }

            if (var3 != -1) {
               GlStateManager.bindTexture(var3);
               OpenGlHelper.glUniform1i(OpenGlHelper.glGetUniformLocation(this.program, this.samplerNames.get(var1)), var1);
            }
         }
      }

      for (ShaderUniform var5 : this.shaderUniforms) {
         var5.upload();
      }
   }

   public void markDirty() {
      this.isDirty = true;
   }

   public ShaderUniform getShaderUniform(String var1) {
      return this.mappedShaderUniforms.containsKey(var1) ? this.mappedShaderUniforms.get(var1) : null;
   }

   public ShaderUniform getShaderUniformOrDefault(String var1) {
      return (ShaderUniform)(this.mappedShaderUniforms.containsKey(var1) ? this.mappedShaderUniforms.get(var1) : defaultShaderUniform);
   }

   private void setupUniforms() {
      int var1 = 0;

      for (int var2 = 0; var1 < this.samplerNames.size(); var2++) {
         String var3 = this.samplerNames.get(var1);
         int var4 = OpenGlHelper.glGetUniformLocation(this.program, var3);
         if (var4 == -1) {
            logger.warn("Shader " + this.programFilename + "could not find sampler named " + var3 + " in the specified shader program.");
            this.shaderSamplers.remove(var3);
            this.samplerNames.remove(var2);
            var2--;
         } else {
            this.shaderSamplerLocations.add(var4);
         }

         var1++;
      }

      for (ShaderUniform var7 : this.shaderUniforms) {
         String var8 = var7.getShaderName();
         int var5 = OpenGlHelper.glGetUniformLocation(this.program, var8);
         if (var5 == -1) {
            logger.warn("Could not find uniform named " + var8 + " in the specified shader program.");
         } else {
            this.shaderUniformLocations.add(var5);
            var7.setUniformLocation(var5);
            this.mappedShaderUniforms.put(var8, var7);
         }
      }
   }

   private void parseSampler(JsonElement var1) throws JsonException {
      JsonObject var2 = JsonUtils.getJsonObject(var1, "sampler");
      String var3 = JsonUtils.getString(var2, "name");
      if (!JsonUtils.isString(var2, "file")) {
         this.shaderSamplers.put(var3, null);
         this.samplerNames.add(var3);
      } else {
         this.samplerNames.add(var3);
      }
   }

   public void addSamplerTexture(String var1, Object var2) {
      if (this.shaderSamplers.containsKey(var1)) {
         this.shaderSamplers.remove(var1);
      }

      this.shaderSamplers.put(var1, var2);
      this.markDirty();
   }

   private void parseUniform(JsonElement var1) throws JsonException {
      JsonObject var2 = JsonUtils.getJsonObject(var1, "uniform");
      String var3 = JsonUtils.getString(var2, "name");
      int var4 = ShaderUniform.parseType(JsonUtils.getString(var2, "type"));
      int var5 = JsonUtils.getInt(var2, "count");
      float[] var6 = new float[Math.max(var5, 16)];
      JsonArray var7 = JsonUtils.getJsonArray(var2, "values");
      if (var7.size() != var5 && var7.size() > 1) {
         throw new JsonException("Invalid amount of values specified (expected " + var5 + ", found " + var7.size() + ")");
      } else {
         int var8 = 0;

         for (JsonElement var10 : var7) {
            try {
               var6[var8] = JsonUtils.getFloat(var10, "value");
            } catch (Exception var13) {
               JsonException var12 = JsonException.func_151379_a(var13);
               var12.func_151380_a("values[" + var8 + "]");
               throw var12;
            }

            var8++;
         }

         if (var5 > 1 && var7.size() == 1) {
            while (var8 < var5) {
               var6[var8] = var6[0];
               var8++;
            }
         }

         int var14 = var5 > 1 && var5 <= 4 && var4 < 8 ? var5 - 1 : 0;
         ShaderUniform var15 = new ShaderUniform(var3, var4 + var14, var5, this);
         if (var4 <= 3) {
            var15.set((int)var6[0], (int)var6[1], (int)var6[2], (int)var6[3]);
         } else if (var4 <= 7) {
            var15.func_148092_b(var6[0], var6[1], var6[2], var6[3]);
         } else {
            var15.set(var6);
         }

         this.shaderUniforms.add(var15);
      }
   }

   public ShaderLoader getVertexShaderLoader() {
      return this.vertexShaderLoader;
   }

   public ShaderLoader getFragmentShaderLoader() {
      return this.fragmentShaderLoader;
   }

   public int getProgram() {
      return this.program;
   }
}
