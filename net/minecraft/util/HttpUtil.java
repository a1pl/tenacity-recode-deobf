package net.minecraft.util;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class HttpUtil {
   public static final ListeningExecutorService field_180193_a = MoreExecutors.listeningDecorator(
      Executors.newCachedThreadPool(new ThreadFactoryBuilder().setDaemon(true).setNameFormat("Downloader %d").build())
   );
   private static final AtomicInteger downloadThreadsStarted = new AtomicInteger(0);
   private static final Logger logger = LogManager.getLogger();

   public static String buildPostString(Map<String, Object> var0) {
      StringBuilder var1 = new StringBuilder();

      for (Entry var3 : var0.entrySet()) {
         if (var1.length() > 0) {
            var1.append('&');
         }

         try {
            var1.append(URLEncoder.encode((String)var3.getKey(), "UTF-8"));
         } catch (UnsupportedEncodingException var6) {
            var6.printStackTrace();
         }

         if (var3.getValue() != null) {
            var1.append('=');

            try {
               var1.append(URLEncoder.encode(var3.getValue().toString(), "UTF-8"));
            } catch (UnsupportedEncodingException var5) {
               var5.printStackTrace();
            }
         }
      }

      return var1.toString();
   }

   public static String postMap(URL var0, Map<String, Object> var1, boolean var2) {
      return post(var0, buildPostString(var1), var2);
   }

   private static String post(URL param0, String param1, boolean param2) {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 0: invokestatic net/minecraft/server/MinecraftServer.getServer ()Lnet/minecraft/server/MinecraftServer;
         // Corpseflower: 3: ifnonnull a
         // Corpseflower: targets: block_3, block_2, exception -> block_15
      // Corpseflower: block_2:
         // Corpseflower: 6: aconst_null
         // Corpseflower: targets: block_4
      // Corpseflower: block_3:
         // Corpseflower: a: invokestatic net/minecraft/server/MinecraftServer.getServer ()Lnet/minecraft/server/MinecraftServer;
         // Corpseflower: d: invokevirtual net/minecraft/server/MinecraftServer.getServerProxy ()Ljava/net/Proxy;
         // Corpseflower: targets: block_4, exception -> block_15
      // Corpseflower: block_4:
         // Corpseflower: 10: astore 3
         // Corpseflower: 11: aload 3
         // Corpseflower: 12: ifnonnull 19
         // Corpseflower: targets: block_6, block_5
      // Corpseflower: block_5:
         // Corpseflower: 15: getstatic java/net/Proxy.NO_PROXY Ljava/net/Proxy;
         // Corpseflower: 18: astore 3
         // Corpseflower: targets: block_6
      // Corpseflower: block_6:
         // Corpseflower: 19: aload 0
         // Corpseflower: 1a: aload 3
         // Corpseflower: 1b: invokevirtual java/net/URL.openConnection (Ljava/net/Proxy;)Ljava/net/URLConnection;
         // Corpseflower: 1e: checkcast java/net/HttpURLConnection
         // Corpseflower: 21: astore 4
         // Corpseflower: 23: aload 4
         // Corpseflower: 25: ldc "POST"
         // Corpseflower: 27: invokevirtual java/net/HttpURLConnection.setRequestMethod (Ljava/lang/String;)V
         // Corpseflower: 2a: aload 4
         // Corpseflower: 2c: ldc "Content-Type"
         // Corpseflower: 2e: ldc "application/x-www-form-urlencoded"
         // Corpseflower: 30: invokevirtual java/net/HttpURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
         // Corpseflower: 33: aload 4
         // Corpseflower: 35: ldc "Content-Length"
         // Corpseflower: 37: new java/lang/StringBuilder
         // Corpseflower: 3a: dup
         // Corpseflower: 3b: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 3e: ldc ""
         // Corpseflower: 40: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 43: aload 1
         // Corpseflower: 44: invokevirtual java/lang/String.getBytes ()[B
         // Corpseflower: 47: arraylength
         // Corpseflower: 48: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
         // Corpseflower: 4b: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 4e: invokevirtual java/net/HttpURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
         // Corpseflower: 51: aload 4
         // Corpseflower: 53: ldc "Content-Language"
         // Corpseflower: 55: ldc "en-US"
         // Corpseflower: 57: invokevirtual java/net/HttpURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
         // Corpseflower: 5a: aload 4
         // Corpseflower: 5c: bipush 0
         // Corpseflower: 5d: invokevirtual java/net/HttpURLConnection.setUseCaches (Z)V
         // Corpseflower: 60: aload 4
         // Corpseflower: 62: bipush 1
         // Corpseflower: 63: invokevirtual java/net/HttpURLConnection.setDoInput (Z)V
         // Corpseflower: 66: aload 4
         // Corpseflower: 68: bipush 1
         // Corpseflower: 69: invokevirtual java/net/HttpURLConnection.setDoOutput (Z)V
         // Corpseflower: 6c: new java/io/DataOutputStream
         // Corpseflower: 6f: dup
         // Corpseflower: 70: aload 4
         // Corpseflower: 72: invokevirtual java/net/HttpURLConnection.getOutputStream ()Ljava/io/OutputStream;
         // Corpseflower: 75: invokespecial java/io/DataOutputStream.<init> (Ljava/io/OutputStream;)V
         // Corpseflower: 78: astore 5
         // Corpseflower: 7a: aload 5
         // Corpseflower: 7c: aload 1
         // Corpseflower: 7d: invokevirtual java/io/DataOutputStream.writeBytes (Ljava/lang/String;)V
         // Corpseflower: 80: aload 5
         // Corpseflower: 82: invokevirtual java/io/DataOutputStream.flush ()V
         // Corpseflower: 85: aload 5
         // Corpseflower: 87: invokevirtual java/io/DataOutputStream.close ()V
         // Corpseflower: 8a: new java/io/BufferedReader
         // Corpseflower: 8d: dup
         // Corpseflower: 8e: new java/io/InputStreamReader
         // Corpseflower: 91: dup
         // Corpseflower: 92: aload 4
         // Corpseflower: 94: invokevirtual java/net/HttpURLConnection.getInputStream ()Ljava/io/InputStream;
         // Corpseflower: 97: invokespecial java/io/InputStreamReader.<init> (Ljava/io/InputStream;)V
         // Corpseflower: 9a: invokespecial java/io/BufferedReader.<init> (Ljava/io/Reader;)V
         // Corpseflower: 9d: astore 6
         // Corpseflower: 9f: new java/lang/StringBuffer
         // Corpseflower: a2: dup
         // Corpseflower: a3: invokespecial java/lang/StringBuffer.<init> ()V
         // Corpseflower: a6: astore 7
         // Corpseflower: targets: block_7, exception -> block_15
      // Corpseflower: block_7:
         // Corpseflower: a8: aload 6
         // Corpseflower: aa: invokevirtual java/io/BufferedReader.readLine ()Ljava/lang/String;
         // Corpseflower: ad: dup
         // Corpseflower: ae: astore 8
         // Corpseflower: b0: ifnull c6
         // Corpseflower: targets: block_9, block_8, exception -> block_15
      // Corpseflower: block_8:
         // Corpseflower: b3: aload 7
         // Corpseflower: b5: aload 8
         // Corpseflower: b7: invokevirtual java/lang/StringBuffer.append (Ljava/lang/String;)Ljava/lang/StringBuffer;
         // Corpseflower: ba: pop
         // Corpseflower: bb: aload 7
         // Corpseflower: bd: bipush 13
         // Corpseflower: bf: invokevirtual java/lang/StringBuffer.append (C)Ljava/lang/StringBuffer;
         // Corpseflower: c2: pop
         // Corpseflower: targets: block_7, exception -> block_15
      // Corpseflower: block_9:
         // Corpseflower: c6: aload 6
         // Corpseflower: c8: invokevirtual java/io/BufferedReader.close ()V
         // Corpseflower: cb: aload 7
         // Corpseflower: cd: invokevirtual java/lang/StringBuffer.toString ()Ljava/lang/String;
         // Corpseflower: d0: areturn
         // Corpseflower: targets: exit, exception -> block_15
      // Corpseflower: block_12:
         // Corpseflower: d6: getstatic net/minecraft/util/HttpUtil.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: d9: new java/lang/StringBuilder
         // Corpseflower: dc: dup
         // Corpseflower: dd: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: e0: ldc "Could not post to "
         // Corpseflower: e2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: e5: aload 0
         // Corpseflower: e6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
         // Corpseflower: e9: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: ec: aload 3
         // Corpseflower: ed: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: targets: block_13
      // Corpseflower: block_13:
         // Corpseflower: f2: ldc ""
         // Corpseflower: f4: areturn
         // Corpseflower: targets: exit
      // Corpseflower: block_15:
         // Corpseflower: d1: astore 3
         // Corpseflower: d2: iload 2
         // Corpseflower: d3: ifne f2
         // Corpseflower: targets: block_13, block_12
      throw new IllegalStateException("Corpseflower linearized fallback");
   }

   public static ListenableFuture<Object> downloadResourcePack(
      final File var0, final String var1, final Map<String, String> var2, final int var3, final IProgressUpdate var4, final Proxy var5
   ) {
      return field_180193_a.submit(
         new Runnable() {
            // CFNOTE: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public void run() {
               HttpURLConnection var1x = null;
               InputStream var2x = null;
               DataOutputStream var3x = null;
               if (var4 != null) {
                  var4.resetProgressAndMessage("Downloading Resource Pack");
                  var4.displayLoadingString("Making Request...");
               }

               boolean var15 = false /* VF: Semaphore variable */;

               label190: {
                  label189: {
                     label188: {
                        label187: {
                           try {
                              var15 = true;
                              byte[] var4x = new byte[4096];
                              URL var19 = new URL(var1);
                              var1x = (HttpURLConnection)var19.openConnection(var5);
                              float var6 = 0.0F;
                              float var7 = var2.entrySet().size();

                              for (Entry var9 : var2.entrySet()) {
                                 var1x.setRequestProperty((String)var9.getKey(), (String)var9.getValue());
                                 if (var4 != null) {
                                    var4.setLoadingProgress((int)(++var6 / var7 * 100.0F));
                                 }
                              }

                              var2x = var1x.getInputStream();
                              var7 = var1x.getContentLength();
                              int var21 = var1x.getContentLength();
                              if (var4 != null) {
                                 var4.displayLoadingString(String.format("Downloading file (%.2f MB)...", var7 / 1000.0F / 1000.0F));
                              }

                              if (var0.exists()) {
                                 long var22 = var0.length();
                                 if (var22 == var21) {
                                    if (var4 != null) {
                                       var4.setDoneWorking();
                                       var15 = false;
                                    } else {
                                       var15 = false;
                                    }
                                    break label190;
                                 }

                                 HttpUtil.logger
                                    .warn("Deleting " + var0 + " as it does not match what we currently have (" + var21 + " vs our " + var22 + ").");
                                 FileUtils.deleteQuietly(var0);
                              } else if (var0.getParentFile() != null) {
                                 var0.getParentFile().mkdirs();
                              }

                              var3x = new DataOutputStream(new FileOutputStream(var0));
                              if (var3 > 0 && var7 > var3) {
                                 if (var4 != null) {
                                    var4.setDoneWorking();
                                 }

                                 throw new IOException("Filesize is bigger than maximum allowed (file is " + var6 + ", limit is " + var3 + ")");
                              }

                              int var23;
                              while ((var23 = var2x.read(var4x)) >= 0) {
                                 var6 += var23;
                                 if (var4 != null) {
                                    var4.setLoadingProgress((int)(var6 / var7 * 100.0F));
                                 }

                                 if (var3 > 0 && var6 > var3) {
                                    if (var4 != null) {
                                       var4.setDoneWorking();
                                    }

                                    throw new IOException("Filesize was bigger than maximum allowed (got >= " + var6 + ", limit was " + var3 + ")");
                                 }

                                 if (Thread.interrupted()) {
                                    HttpUtil.logger.error("INTERRUPTED");
                                    if (var4 != null) {
                                       var4.setDoneWorking();
                                       var15 = false;
                                    } else {
                                       var15 = false;
                                    }
                                    break label189;
                                 }

                                 var3x.write(var4x, 0, var23);
                              }

                              if (var4 != null) {
                                 var4.setDoneWorking();
                                 var15 = false;
                                 break label188;
                              }

                              var15 = false;
                              break label187;
                           } catch (Throwable var17) {
                              var17.printStackTrace();
                              if (var1x != null) {
                                 InputStream var5x = var1x.getErrorStream();

                                 try {
                                    HttpUtil.logger.error(IOUtils.toString(var5x));
                                 } catch (IOException var16) {
                                    var16.printStackTrace();
                                 }
                              }

                              if (var4 == null) {
                                 var15 = false;
                                 break label187;
                              }

                              var4.setDoneWorking();
                              var15 = false;
                           } finally {
                              if (var15) {
                                 IOUtils.closeQuietly(var2x);
                                 IOUtils.closeQuietly(var3x);
                              }
                           }

                           IOUtils.closeQuietly(var2x);
                           IOUtils.closeQuietly(var3x);
                           return;
                        }

                        IOUtils.closeQuietly(var2x);
                        IOUtils.closeQuietly(var3x);
                        return;
                     }

                     IOUtils.closeQuietly(var2x);
                     IOUtils.closeQuietly(var3x);
                     return;
                  }

                  IOUtils.closeQuietly(var2x);
                  IOUtils.closeQuietly(var3x);
                  return;
               }

               IOUtils.closeQuietly(var2x);
               IOUtils.closeQuietly(null);
            }
         }
      );
   }

   public static int getSuitableLanPort() throws IOException {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 0: aconst_null
         // Corpseflower: 1: astore 0
         // Corpseflower: targets: block_2
      // Corpseflower: block_2:
         // Corpseflower: 2: new java/net/ServerSocket
         // Corpseflower: 5: dup
         // Corpseflower: 6: bipush 0
         // Corpseflower: 7: invokespecial java/net/ServerSocket.<init> (I)V
         // Corpseflower: a: astore 0
         // Corpseflower: b: aload 0
         // Corpseflower: c: invokevirtual java/net/ServerSocket.getLocalPort ()I
         // Corpseflower: f: istore 1
         // Corpseflower: targets: block_3, exception -> block_16
      // Corpseflower: block_3:
         // Corpseflower: 10: aload 0
         // Corpseflower: 11: ifnull 18
         // Corpseflower: targets: block_22, block_20
      // Corpseflower: block_4:
         // Corpseflower: 14: aload 0
         // Corpseflower: 15: invokevirtual java/net/ServerSocket.close ()V
         // Corpseflower: targets: block_22
      // Corpseflower: block_9:
         // Corpseflower: 24: aload 0
         // Corpseflower: 25: invokevirtual java/net/ServerSocket.close ()V
         // Corpseflower: targets: block_21
      // Corpseflower: block_12:
         // Corpseflower: 2c: aload 3
         // Corpseflower: 2d: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_13:
         // Corpseflower: 2e: iload 1
         // Corpseflower: 2f: ireturn
         // Corpseflower: targets: exit
      // Corpseflower: block_15:
         // Corpseflower: 1b: pop
         // Corpseflower: targets: block_22
      // Corpseflower: block_16:
         // Corpseflower: 1f: astore 3
         // Corpseflower: 20: aload 0
         // Corpseflower: 21: ifnull 28
         // Corpseflower: targets: block_21, block_9
      // Corpseflower: block_17:
         // Corpseflower: 2b: pop
         // Corpseflower: targets: block_21
      // Corpseflower: block_18:
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: iload 4
         // Corpseflower: 0: lookupswitch -5 3 0 -4 1 -3 2 -2
         // Corpseflower: targets: block_19, block_4, block_12, block_13
      // Corpseflower: block_19:
         // Corpseflower: 0: nop
         // Corpseflower: targets: block_20
      // Corpseflower: block_20:
         // Corpseflower: 0: iconst_0
         // Corpseflower: 0: istore 4
         // Corpseflower: targets: block_18
      // Corpseflower: block_21:
         // Corpseflower: 0: iconst_1
         // Corpseflower: 0: istore 4
         // Corpseflower: targets: block_18
      // Corpseflower: block_22:
         // Corpseflower: 0: iconst_2
         // Corpseflower: 0: istore 4
         // Corpseflower: targets: block_18
      throw new IllegalStateException("Corpseflower linearized fallback");
   }

   public static String get(URL var0) throws IOException {
      HttpURLConnection var1 = (HttpURLConnection)var0.openConnection();
      var1.setRequestMethod("GET");
      BufferedReader var2 = new BufferedReader(new InputStreamReader(var1.getInputStream()));
      StringBuilder var3 = new StringBuilder();

      String var4;
      while ((var4 = var2.readLine()) != null) {
         var3.append(var4);
         var3.append('\r');
      }

      var2.close();
      return var3.toString();
   }
}
