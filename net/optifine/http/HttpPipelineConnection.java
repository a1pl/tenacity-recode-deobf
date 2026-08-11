package net.optifine.http;

import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Proxy;
import java.net.Socket;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import net.minecraft.src.Config;

public class HttpPipelineConnection {
    private String host = null;
    private int port = 0;
    private Proxy proxy = Proxy.NO_PROXY;
    private List<HttpPipelineRequest> listRequests = new LinkedList<>();
    private List<HttpPipelineRequest> listRequestsSend = new LinkedList<>();
    private Socket socket = null;
    private InputStream inputStream = null;
    private OutputStream outputStream = null;
    private HttpPipelineSender httpPipelineSender = null;
    private HttpPipelineReceiver httpPipelineReceiver = null;
    private int countRequests = 0;
    private boolean responseReceived = false;
    private long keepaliveTimeoutMs = 5000L;
    private int keepaliveMaxCount = 1000;
    private long timeLastActivityMs = System.currentTimeMillis();
    private boolean terminated = false;
    private static final String LF = "\n";
    public static final int TIMEOUT_CONNECT_MS = 5000;
    public static final int TIMEOUT_READ_MS = 5000;
    private static final Pattern patternFullUrl = Pattern.compile("^[a-zA-Z]+://.*");

    public HttpPipelineConnection(String par0, int par1) {
        this(par0, par1, Proxy.NO_PROXY);
    }

    public HttpPipelineConnection(String par0, int par1, Proxy par2) {
        this.host = par0;
        this.port = par1;
        this.proxy = par2;
        this.httpPipelineSender = new HttpPipelineSender(this);
        this.httpPipelineSender.start();
        this.httpPipelineReceiver = new HttpPipelineReceiver(this);
        this.httpPipelineReceiver.start();
    }

    public synchronized boolean addRequest(HttpPipelineRequest par0) {
        if (this.isClosed()) {
            return false;
        }

        this.addRequest(par0, this.listRequests);
        this.addRequest(par0, this.listRequestsSend);
        this.countRequests++;
        return true;
    }

    private void addRequest(HttpPipelineRequest par0, List<HttpPipelineRequest> par1) {
        par1.add(par0);
        this.notifyAll();
    }

    public synchronized void setSocket(Socket par0) throws IOException {
        if (!this.terminated) {
            if (this.socket != null) {
                throw new IllegalArgumentException("Already connected");
            }

            this.socket = par0;
            this.socket.setTcpNoDelay(true);
            this.inputStream = this.socket.getInputStream();
            this.outputStream = new BufferedOutputStream(this.socket.getOutputStream());
            this.onActivity();
            this.notifyAll();
        }
    }

    public synchronized OutputStream getOutputStream() throws IOException, InterruptedException {
        while (this.outputStream == null) {
            this.checkTimeout();
            this.wait(1000L);
        }

        return this.outputStream;
    }

    public synchronized InputStream getInputStream() throws IOException, InterruptedException {
        while (this.inputStream == null) {
            this.checkTimeout();
            this.wait(1000L);
        }

        return this.inputStream;
    }

    public synchronized HttpPipelineRequest getNextRequestSend() throws InterruptedException, IOException {
        if (this.listRequestsSend.size() <= 0 && this.outputStream != null) {
            this.outputStream.flush();
        }

        return this.getNextRequest(this.listRequestsSend, true);
    }

    public synchronized HttpPipelineRequest getNextRequestReceive() throws InterruptedException {
        return this.getNextRequest(this.listRequests, false);
    }

    private HttpPipelineRequest getNextRequest(List<HttpPipelineRequest> par0, boolean par1) throws InterruptedException {
        while (par0.size() <= 0) {
            this.checkTimeout();
            this.wait(1000L);
        }

        this.onActivity();
        return par1 ? (HttpPipelineRequest)par0.remove(0) : (HttpPipelineRequest)par0.get(0);
    }

    private void checkTimeout() {
        if (this.socket != null) {
            long var1 = this.keepaliveTimeoutMs;
            if (this.listRequests.size() > 0) {
                var1 = 5000L;
            }

            long var3 = System.currentTimeMillis();
            if (var3 > this.timeLastActivityMs + var1) {
                this.terminate(new InterruptedException("Timeout " + var1));
            }
        }
    }

    private void onActivity() {
        this.timeLastActivityMs = System.currentTimeMillis();
    }

    public synchronized void onRequestSent(HttpPipelineRequest par0) {
        if (!this.terminated) {
            this.onActivity();
        }
    }

    public synchronized void onResponseReceived(HttpPipelineRequest par0, HttpResponse par1) {
        if (!this.terminated) {
            this.responseReceived = true;
            this.onActivity();
            if (this.listRequests.size() <= 0 || this.listRequests.get(0) != par0) {
                throw new IllegalArgumentException("Response out of order: " + par0);
            }

            this.listRequests.remove(0);
            par0.setClosed(true);
            String var3 = par1.getHeader("Location");
            if (par1.getStatus() / 100 == 3 && var3 != null && par0.getHttpRequest().getRedirects() < 5) {
                try {
                    var3 = this.normalizeUrl(var3, par0.getHttpRequest());
                    HttpRequest var8 = HttpPipeline.makeRequest(var3, par0.getHttpRequest().getProxy());
                    var8.setRedirects(par0.getHttpRequest().getRedirects() + 1);
                    HttpPipelineRequest var5 = new HttpPipelineRequest(var8, par0.getHttpListener());
                    HttpPipeline.addRequest(var5);
                } catch (IOException var6) {
                    par0.getHttpListener().failed(par0.getHttpRequest(), var6);
                }
            } else {
                HttpListener var4 = par0.getHttpListener();
                var4.finished(par0.getHttpRequest(), par1);
            }

            this.checkResponseHeader(par1);
        }
    }

    private String normalizeUrl(String par0, HttpRequest par1) {
        if (patternFullUrl.matcher(par0).matches()) {
            return par0;
        }

        if (par0.startsWith("//")) {
            return "http:" + par0;
        }

        String var3 = par1.getHost();
        if (par1.getPort() != 80) {
            var3 = var3 + ":" + par1.getPort();
        }

        if (par0.startsWith("/")) {
            return "http://" + var3 + par0;
        }

        String var4 = par1.getFile();
        int var5 = var4.lastIndexOf("/");
        return var5 >= 0 ? "http://" + var3 + var4.substring(0, var5 + 1) + par0 : "http://" + var3 + "/" + par0;
    }

    private void checkResponseHeader(HttpResponse par0) {
        String var2 = par0.getHeader("Connection");
        if (var2 != null && !var2.toLowerCase().equals("keep-alive")) {
            this.terminate(new EOFException("Connection not keep-alive"));
        }

        String var3 = par0.getHeader("Keep-Alive");
        if (var3 != null) {
            String[] var4 = Config.tokenize(var3, ",;");

            for (int var5 = 0; var5 < var4.length; var5++) {
                String var6 = var4[var5];
                String[] var7 = this.split(var6, '=');
                if (var7.length >= 2) {
                    if (var7[0].equals("timeout")) {
                        int var8 = Config.parseInt(var7[1], -1);
                        if (var8 > 0) {
                            this.keepaliveTimeoutMs = var8 * 1000;
                        }
                    }

                    if (var7[0].equals("max")) {
                        int var9 = Config.parseInt(var7[1], -1);
                        if (var9 > 0) {
                            this.keepaliveMaxCount = var9;
                        }
                    }
                }
            }
        }
    }

    private String[] split(String par0, char par1) {
        int var3 = par0.indexOf(par1);
        if (var3 < 0) {
            return new String[]{par0};
        }

        String var4 = par0.substring(0, var3);
        String var5 = par0.substring(var3 + 1);
        return new String[]{var4, var5};
    }

    public synchronized void onExceptionSend(HttpPipelineRequest par0, Exception par1) {
        this.terminate(par1);
    }

    public synchronized void onExceptionReceive(HttpPipelineRequest par0, Exception par1) {
        this.terminate(par1);
    }

    private synchronized void terminate(Exception par0) {
        if (!this.terminated) {
            this.terminated = true;
            this.terminateRequests(par0);
            if (this.httpPipelineSender != null) {
                this.httpPipelineSender.interrupt();
            }

            if (this.httpPipelineReceiver != null) {
                this.httpPipelineReceiver.interrupt();
            }

            try {
                if (this.socket != null) {
                    this.socket.close();
                }
            } catch (IOException var3) {
            }

            this.socket = null;
            this.inputStream = null;
            this.outputStream = null;
        }
    }

    private void terminateRequests(Exception par0) {
        if (this.listRequests.size() > 0) {
            if (!this.responseReceived) {
                HttpPipelineRequest var2 = this.listRequests.remove(0);
                var2.getHttpListener().failed(var2.getHttpRequest(), par0);
                var2.setClosed(true);
            }

            while (this.listRequests.size() > 0) {
                HttpPipelineRequest var3 = this.listRequests.remove(0);
                HttpPipeline.addRequest(var3);
            }
        }
    }

    public synchronized boolean isClosed() {
        return this.terminated ? true : this.countRequests >= this.keepaliveMaxCount;
    }

    public int getCountRequests() {
        return this.countRequests;
    }

    public synchronized boolean hasActiveRequests() {
        return this.listRequests.size() > 0;
    }

    public String getHost() {
        return this.host;
    }

    public int getPort() {
        return this.port;
    }

    public Proxy getProxy() {
        return this.proxy;
    }
}
