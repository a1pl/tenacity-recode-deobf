package net.optifine.http;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.Map;

public class HttpPipelineSender extends Thread {
    private HttpPipelineConnection httpPipelineConnection = null;
    private static final String CRLF = "\r\n";
    private static Charset ASCII = Charset.forName("ASCII");

    public HttpPipelineSender(HttpPipelineConnection par0) {
        super("HttpPipelineSender");
        this.httpPipelineConnection = par0;
    }

    @Override
    public void run() {
        HttpPipelineRequest var1 = null;

        try {
            this.connect();

            while (!Thread.interrupted()) {
                var1 = this.httpPipelineConnection.getNextRequestSend();
                HttpRequest var2 = var1.getHttpRequest();
                OutputStream var3 = this.httpPipelineConnection.getOutputStream();
                this.writeRequest(var2, var3);
                this.httpPipelineConnection.onRequestSent(var1);
            }
        } catch (InterruptedException var4) {
            return;
        } catch (Exception var5) {
            this.httpPipelineConnection.onExceptionSend(var1, var5);
        }
    }

    private void connect() throws IOException {
        String var1 = this.httpPipelineConnection.getHost();
        int var2 = this.httpPipelineConnection.getPort();
        Proxy var3 = this.httpPipelineConnection.getProxy();
        Socket var4 = new Socket(var3);
        var4.connect(new InetSocketAddress(var1, var2), 5000);
        this.httpPipelineConnection.setSocket(var4);
    }

    private void writeRequest(HttpRequest par0, OutputStream par1) throws IOException {
        this.write(par1, par0.getMethod() + " " + par0.getFile() + " " + par0.getHttp() + "\r\n");
        Map var3 = par0.getHeaders();

        for (String var5 : var3.keySet()) {
            String var6 = par0.getHeaders().get(var5);
            this.write(par1, var5 + ": " + var6 + "\r\n");
        }

        this.write(par1, "\r\n");
    }

    private void write(OutputStream par0, String par1) throws IOException {
        byte[] var3 = par1.getBytes(ASCII);
        par0.write(var3);
    }
}
