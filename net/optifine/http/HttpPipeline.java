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

    public static void addRequest(String par0, HttpListener par1) throws IOException {
        addRequest(par0, par1, Proxy.NO_PROXY);
    }

    public static void addRequest(String par0, HttpListener par1, Proxy par2) throws IOException {
        HttpRequest var3 = makeRequest(par0, par2);
        HttpPipelineRequest var4 = new HttpPipelineRequest(var3, par1);
        addRequest(var4);
    }

    public static HttpRequest makeRequest(String par0, Proxy par1) throws IOException {
        URL var2 = new URL(par0);
        if (!var2.getProtocol().equals("http")) {
            throw new IOException("Only protocol http is supported: " + var2);
        }

        String var3 = var2.getFile();
        String var4 = var2.getHost();
        int var5 = var2.getPort();
        if (var5 <= 0) {
            var5 = 80;
        }

        String var6 = "GET";
        String var7 = "HTTP/1.1";
        LinkedHashMap var8 = new LinkedHashMap();
        var8.put("User-Agent", "Java/" + System.getProperty("java.tenacity.version"));
        var8.put("Host", var4);
        var8.put("Accept", "text/html, image/gif, image/png");
        var8.put("Connection", "keep-alive");
        byte[] var9 = new byte[0];
        return new HttpRequest(var4, var5, par1, var6, var3, var7, var8, var9);
    }

    public static void addRequest(HttpPipelineRequest par0) {
        HttpRequest var1 = par0.getHttpRequest();

        for (HttpPipelineConnection var2 = getConnection(var1.getHost(), var1.getPort(), var1.getProxy());
            !var2.addRequest(par0);
            var2 = getConnection(var1.getHost(), var1.getPort(), var1.getProxy())
        ) {
            removeConnection(var1.getHost(), var1.getPort(), var1.getProxy(), var2);
        }
    }

    private static synchronized HttpPipelineConnection getConnection(String par0, int par1, Proxy par2) {
        String var3 = makeConnectionKey(par0, par1, par2);
        HttpPipelineConnection var4 = (HttpPipelineConnection)mapConnections.get(var3);
        if (var4 == null) {
            var4 = new HttpPipelineConnection(par0, par1, par2);
            mapConnections.put(var3, var4);
        }

        return var4;
    }

    private static synchronized void removeConnection(String par0, int par1, Proxy par2, HttpPipelineConnection par3) {
        String var4 = makeConnectionKey(par0, par1, par2);
        HttpPipelineConnection var5 = (HttpPipelineConnection)mapConnections.get(var4);
        if (var5 == par3) {
            mapConnections.remove(var4);
        }
    }

    private static String makeConnectionKey(String par0, int par1, Proxy par2) {
        return par0 + ":" + par1 + "-" + par2;
    }

    public static byte[] get(String par0) throws IOException {
        return get(par0, Proxy.NO_PROXY);
    }

    public static byte[] get(String par0, Proxy par1) throws IOException {
        if (par0.startsWith("file:")) {
            URL var5 = new URL(par0);
            InputStream var6 = var5.openStream();
            return Config.readAll(var6);
        } else {
            HttpRequest var2 = makeRequest(par0, par1);
            HttpResponse var3 = executeRequest(var2);
            if (var3.getStatus() / 100 != 2) {
                throw new IOException("HTTP response: " + var3.getStatus());
            } else {
                return var3.getBody();
            }
        }
    }

    public static HttpResponse executeRequest(HttpRequest par0) throws IOException {
        final HashMap var1 = new HashMap();
        String var2 = "Response";
        String var3 = "Exception";
        HttpListener var4 = new HttpListener() {
            @Override
            public void finished(HttpRequest par0, HttpResponse par1) {
                synchronized (var1) {
                    var1.put("Response", par1);
                    var1.notifyAll();
                }
            }

            @Override
            public void failed(HttpRequest par0, Exception par1) {
                synchronized (var1) {
                    var1.put("Exception", par1);
                    var1.notifyAll();
                }
            }
        };
        synchronized (var1) {
            HttpPipelineRequest var6 = new HttpPipelineRequest(par0, var4);
            addRequest(var6);

            try {
                var1.wait();
            } catch (InterruptedException var10) {
                throw new InterruptedIOException("Interrupted");
            }

            Exception var7 = (Exception)var1.get("Exception");
            if (var7 != null) {
                if (var7 instanceof IOException) {
                    throw (IOException)var7;
                } else if (var7 instanceof RuntimeException) {
                    throw (RuntimeException)var7;
                } else {
                    throw new RuntimeException(var7.getMessage(), var7);
                }
            } else {
                HttpResponse var8 = (HttpResponse)var1.get("Response");
                if (var8 == null) {
                    throw new IOException("Response is null");
                } else {
                    return var8;
                }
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
