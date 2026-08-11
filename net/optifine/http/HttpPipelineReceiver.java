package net.optifine.http;

import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import net.minecraft.src.Config;

public class HttpPipelineReceiver extends Thread {
    private HttpPipelineConnection httpPipelineConnection = null;
    private static final Charset ASCII = Charset.forName("ASCII");
    private static final String HEADER_CONTENT_LENGTH = "Content-Length";
    private static final char CR = '\r';
    private static final char LF = '\n';

    public HttpPipelineReceiver(HttpPipelineConnection par0) {
        super("HttpPipelineReceiver");
        this.httpPipelineConnection = par0;
    }

    @Override
    public void run() {
        while (!Thread.interrupted()) {
            HttpPipelineRequest var1 = null;

            try {
                var1 = this.httpPipelineConnection.getNextRequestReceive();
                InputStream var2 = this.httpPipelineConnection.getInputStream();
                HttpResponse var3 = this.readResponse(var2);
                this.httpPipelineConnection.onResponseReceived(var1, var3);
            } catch (InterruptedException var4) {
                return;
            } catch (Exception var5) {
                this.httpPipelineConnection.onExceptionReceive(var1, var5);
            }
        }
    }

    private HttpResponse readResponse(InputStream par0) throws IOException {
        String var2 = this.readLine(par0);
        String[] var3 = Config.tokenize(var2, " ");
        if (var3.length < 3) {
            throw new IOException("Invalid status line: " + var2);
        }

        String var4 = var3[0];
        int var5 = Config.parseInt(var3[1], 0);
        String var6 = var3[2];
        LinkedHashMap var7 = new LinkedHashMap();

        while (true) {
            String var8 = this.readLine(par0);
            if (var8.length() <= 0) {
                byte[] var12 = null;
                String var13 = (String)var7.get("Content-Length");
                if (var13 != null) {
                    int var14 = Config.parseInt(var13, -1);
                    if (var14 > 0) {
                        var12 = new byte[var14];
                        this.readFull(var12, par0);
                    }
                } else {
                    String var15 = (String)var7.get("Transfer-Encoding");
                    if (Config.equals(var15, "chunked")) {
                        var12 = this.readContentChunked(par0);
                    }
                }

                return new HttpResponse(var5, var2, var7, var12);
            }

            int var9 = var8.indexOf(":");
            if (var9 > 0) {
                String var10 = var8.substring(0, var9).trim();
                String var11 = var8.substring(var9 + 1).trim();
                var7.put(var10, var11);
            }
        }
    }

    private byte[] readContentChunked(InputStream par0) throws IOException {
        ByteArrayOutputStream var2 = new ByteArrayOutputStream();

        int var5;
        do {
            String var3 = this.readLine(par0);
            String[] var4 = Config.tokenize(var3, "; ");
            var5 = Integer.parseInt(var4[0], 16);
            byte[] var6 = new byte[var5];
            this.readFull(var6, par0);
            var2.write(var6);
            this.readLine(par0);
        } while (var5 != 0);

        return var2.toByteArray();
    }

    private void readFull(byte[] par0, InputStream par1) throws IOException {
        int var4 = 0;

        while (var4 < par0.length) {
            int var3 = par1.read(par0, var4, par0.length - var4);
            if (var3 < 0) {
                throw new EOFException();
            }

            var4 += var3;
        }
    }

    private String readLine(InputStream par0) throws IOException {
        ByteArrayOutputStream var2 = new ByteArrayOutputStream();
        int var3 = -1;
        boolean var4 = false;

        while (true) {
            int var5 = par0.read();
            if (var5 < 0) {
                break;
            }

            var2.write(var5);
            if (var3 == 13 && var5 == 10) {
                var4 = true;
                break;
            }

            var3 = var5;
        }

        byte[] var7 = var2.toByteArray();
        String var6 = new String(var7, ASCII);
        if (var4) {
            var6 = var6.substring(0, var6.length() - 2);
        }

        return var6;
    }
}
