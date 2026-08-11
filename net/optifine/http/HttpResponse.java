package net.optifine.http;

import java.util.LinkedHashMap;
import java.util.Map;

public class HttpResponse {
    private int status = 0;
    private String statusLine = null;
    private Map<String, String> headers = new LinkedHashMap<>();
    private byte[] body = null;

    public HttpResponse(int par0, String par1, Map par2, byte[] par3) {
        this.status = par0;
        this.statusLine = par1;
        this.headers = par2;
        this.body = par3;
    }

    public int getStatus() {
        return this.status;
    }

    public String getStatusLine() {
        return this.statusLine;
    }

    public Map getHeaders() {
        return this.headers;
    }

    public String getHeader(String par0) {
        return this.headers.get(par0);
    }

    public byte[] getBody() {
        return this.body;
    }
}
