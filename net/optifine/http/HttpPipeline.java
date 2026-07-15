package net.optifine.http;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.Proxy;
import java.net.URL;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.src.Config;

public class HttpPipeline {
   private static Map mapConnections = new HashMap();
   public static final String HEADER_USER_AGENT = "User-Agent";
   public static final String HEADER_HOST = "Host";
   public static final String HEADER_ACCEPT = "Accept";
   public static final String HEADER_LOCATION = "Location";
   public static final String HEADER_KEEP_ALIVE = "Keep-Alive";
   public static final String HEADER_CONNECTION = "Connection";
   public static final String HEADER_VALUE_KEEP_ALIVE = "keep-alive";
   public static final String HEADER_TRANSFER_ENCODING = "Transfer-Encoding";
   public static final String HEADER_VALUE_CHUNKED = "chunked";

   public static void addRequest(String var0, HttpListener var1) throws IOException {
      addRequest(var0, var1, Proxy.NO_PROXY);
   }

   public static void addRequest(String var0, HttpListener var1, Proxy var2) throws IOException {
      HttpRequest var3 = makeRequest(var0, var2);
      HttpPipelineRequest var4 = new HttpPipelineRequest(var3, var1);
      addRequest(var4);
   }

   public static HttpRequest makeRequest(String var0, Proxy var1) throws IOException {
      URL var2 = new URL(var0);
      if (!var2.getProtocol().equals("http")) {
         throw new IOException("Only protocol http is supported: " + var2);
      } else {
         String var3 = var2.getFile();
         String var4 = var2.getHost();
         int var5 = var2.getPort();
         if (var5 <= 0) {
            var5 = 80;
         }

         LinkedHashMap var8 = new LinkedHashMap();
         var8.put("User-Agent", "Java/" + System.getProperty("java.version"));
         var8.put("Host", var4);
         var8.put("Accept", "text/html, image/gif, image/png");
         var8.put("Connection", "keep-alive");
         byte[] var9 = new byte[0];
         return new HttpRequest(var4, var5, var1, "GET", var3, "HTTP/1.1", var8, var9);
      }
   }

   public static void addRequest(HttpPipelineRequest var0) {
      HttpRequest var1 = var0.getHttpRequest();

      for (HttpPipelineConnection var2 = getConnection(var1.getHost(), var1.getPort(), var1.getProxy());
         !var2.addRequest(var0);
         var2 = getConnection(var1.getHost(), var1.getPort(), var1.getProxy())
      ) {
         removeConnection(var1.getHost(), var1.getPort(), var1.getProxy(), var2);
      }
   }

   private static synchronized HttpPipelineConnection getConnection(String var0, int var1, Proxy var2) {
      String var3 = makeConnectionKey(var0, var1, var2);
      HttpPipelineConnection var4 = (HttpPipelineConnection)mapConnections.get(var3);
      if (var4 == null) {
         var4 = new HttpPipelineConnection(var0, var1, var2);
         mapConnections.put(var3, var4);
      }

      return var4;
   }

   private static synchronized void removeConnection(String var0, int var1, Proxy var2, HttpPipelineConnection var3) {
      String var4 = makeConnectionKey(var0, var1, var2);
      HttpPipelineConnection var5 = (HttpPipelineConnection)mapConnections.get(var4);
      if (var5 == var3) {
         mapConnections.remove(var4);
      }
   }

   private static String makeConnectionKey(String var0, int var1, Proxy var2) {
      return var0 + ":" + var1 + "-" + var2;
   }

   public static byte[] get(String var0) throws IOException {
      return get(var0, Proxy.NO_PROXY);
   }

   public static byte[] get(String var0, Proxy var1) throws IOException {
      if (var0.startsWith("file:")) {
         URL var5 = new URL(var0);
         InputStream var6 = var5.openStream();
         return Config.readAll(var6);
      } else {
         HttpRequest var2 = makeRequest(var0, var1);
         HttpResponse var3 = executeRequest(var2);
         if (var3.getStatus() / 100 != 2) {
            throw new IOException("HTTP response: " + var3.getStatus());
         } else {
            return var3.getBody();
         }
      }
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   // CFNOTE: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static HttpResponse executeRequest(HttpRequest var0) throws IOException {
      final HashMap var1 = new HashMap();
      HttpListener var4 = new HttpListener() {
         @Override
         public void finished(HttpRequest var1x, HttpResponse var2) {
            synchronized (var1) {
               var1.put("Response", var2);
               var1.notifyAll();
            }
         }

         @Override
         public void failed(HttpRequest var1x, Exception var2) {
            synchronized (var1) {
               var1.put("Exception", var2);
               var1.notifyAll();
            }
         }
      };
      Exception var7;
      synchronized (var1) {
         HttpPipelineRequest var6 = new HttpPipelineRequest(var0, var4);
         addRequest(var6);

         try {
            var1.wait();
         } catch (InterruptedException var28) {
            throw new InterruptedIOException("Interrupted");
         }

         var7 = (Exception)var1.get("Exception");
         if (var7 == null) {
            HttpResponse var8 = (HttpResponse)var1.get("Response");
            if (var8 == null) {
               throw new IOException("Response is null");
            }

            return var8;
         }
      }

      if (var7 instanceof IOException) {
         try {
            throw (IOException)var7;
         } finally {
            ;
         }
      } else if (var7 instanceof RuntimeException) {
         try {
            throw (RuntimeException)var7;
         } finally {
            // Corpseflower: monitorexit
         }
      } else {
         try {
            throw new RuntimeException(var7.getMessage(), var7);
         } finally {
            // Corpseflower: monitorexit
         }
      }
   }

   public static boolean hasActiveRequests() {
      for (Object var1 : mapConnections.values()) {
         HttpPipelineConnection var2 = (HttpPipelineConnection)var1;
         if (var2.hasActiveRequests()) {
            return true;
         }
      }

      return false;
   }
}
