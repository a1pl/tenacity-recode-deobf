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
import java.net.ServerSocket;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.server.MinecraftServer;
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

    public static String buildPostString(Map<String, Object> par0) {
        StringBuilder var1 = new StringBuilder();

        for (Entry var3 : par0.entrySet()) {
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

    public static String postMap(URL par0, Map<String, Object> par1, boolean par2) {
        return post(par0, buildPostString(par1), par2);
    }

    private static String post(URL par0, String par1, boolean par2) {
        try {
            Proxy var3 = MinecraftServer.getServer() == null ? null : MinecraftServer.getServer().getServerProxy();
            if (var3 == null) {
                var3 = Proxy.NO_PROXY;
            }

            HttpURLConnection var4 = (HttpURLConnection)par0.openConnection(var3);
            var4.setRequestMethod("POST");
            var4.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            var4.setRequestProperty("Content-Length", "" + par1.getBytes().length);
            var4.setRequestProperty("Content-Language", "en-US");
            var4.setUseCaches(false);
            var4.setDoInput(true);
            var4.setDoOutput(true);
            DataOutputStream var5 = new DataOutputStream(var4.getOutputStream());
            var5.writeBytes(par1);
            var5.flush();
            var5.close();
            BufferedReader var6 = new BufferedReader(new InputStreamReader(var4.getInputStream()));
            StringBuffer var7 = new StringBuffer();

            String var8;
            while ((var8 = var6.readLine()) != null) {
                var7.append(var8);
                var7.append('\r');
            }

            var6.close();
            return var7.toString();
        } catch (Exception var9) {
            if (!par2) {
                logger.error("Could not post to " + par0, var9);
            }

            return "";
        }
    }

    public static ListenableFuture<Object> downloadResourcePack(
        File par0, String par1, Map<String, String> par2, int par3, IProgressUpdate par4, Proxy par5
    ) {
        return field_180193_dev.tenacity.submit(
            new Runnable() {
                @Override
                public void run() {
                    HttpURLConnection var1 = null;
                    InputStream var2 = null;
                    DataOutputStream var3 = null;
                    if (par4 != null) {
                        par4.resetProgressAndMessage("Downloading Resource Pack");
                        par4.displayLoadingString("Making Request...");
                    }

                    try {
                        byte[] var4 = new byte[4096];
                        URL var18 = new URL(par1);
                        var1 = (HttpURLConnection)var18.openConnection(par5);
                        float var6 = 0.0F;
                        float var7 = par2.entrySet().size();

                        for (Entry var9 : par2.entrySet()) {
                            var1.setRequestProperty((String)var9.getKey(), (String)var9.getValue());
                            if (par4 != null) {
                                par4.setLoadingProgress((int)(++var6 / var7 * 100.0F));
                            }
                        }

                        var2 = var1.getInputStream();
                        var7 = var1.getContentLength();
                        int var20 = var1.getContentLength();
                        if (par4 != null) {
                            par4.displayLoadingString(
                                String.format("Downloading file (%.2f MB)...", var7 / 1000.0F / 1000.0F)
                            );
                        }

                        if (par0.exists()) {
                            long var21 = par0.length();
                            if (var21 == var20) {
                                if (par4 != null) {
                                    par4.setDoneWorking();
                                }

                                return;
                            }

                            HttpUtil.logger
                                .warn(
                                    "Deleting "
                                        + par0
                                        + " as it does not match what we currently have ("
                                        + var20
                                        + " vs our "
                                        + var21
                                        + ")."
                                );
                            FileUtils.deleteQuietly(par0);
                        } else if (par0.getParentFile() != null) {
                            par0.getParentFile().mkdirs();
                        }

                        var3 = new DataOutputStream(new FileOutputStream(par0));
                        if (par3 > 0 && var7 > par3) {
                            if (par4 != null) {
                                par4.setDoneWorking();
                            }

                            throw new IOException(
                                "Filesize is bigger than maximum allowed (file is " + var6 + ", limit is " + par3 + ")"
                            );
                        }

                        int var22 = 0;

                        while (true) {
                            if ((var22 = var2.read(var4)) < 0) {
                                if (par4 == null) {
                                    return;
                                }

                                par4.setDoneWorking();
                                return;
                            }

                            var6 += var22;
                            if (par4 != null) {
                                par4.setLoadingProgress((int)(var6 / var7 * 100.0F));
                            }

                            if (par3 > 0 && var6 > par3) {
                                if (par4 != null) {
                                    par4.setDoneWorking();
                                }

                                throw new IOException(
                                    "Filesize was bigger than maximum allowed (got >= "
                                        + var6
                                        + ", limit was "
                                        + par3
                                        + ")"
                                );
                            }

                            if (Thread.interrupted()) {
                                HttpUtil.logger.error("INTERRUPTED");
                                if (par4 != null) {
                                    par4.setDoneWorking();
                                }
                                break;
                            }

                            var3.write(var4, 0, var22);
                        }
                    } catch (Throwable var16) {
                        var16.printStackTrace();
                        if (var1 != null) {
                            InputStream var5 = var1.getErrorStream();

                            try {
                                HttpUtil.logger.error(IOUtils.toString(var5));
                            } catch (IOException var15) {
                                var15.printStackTrace();
                            }
                        }

                        if (par4 != null) {
                            par4.setDoneWorking();
                            return;
                        }

                        return;
                    } finally {
                        IOUtils.closeQuietly(var2);
                        IOUtils.closeQuietly(var3);
                    }
                }
            }
        );
    }

    public static int getSuitableLanPort() throws IOException {
        ServerSocket var0 = null;
        int var1 = -1;

        try {
            var0 = new ServerSocket(0);
            var1 = var0.getLocalPort();
        } finally {
            try {
                if (var0 != null) {
                    var0.close();
                }
            } catch (IOException var8) {
            }
        }

        return var1;
    }

    public static String get(URL par0) throws IOException {
        HttpURLConnection var1 = (HttpURLConnection)par0.openConnection();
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
