package dev.tenacity.utils.client.addons.api.objects;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class Request {

    private static final String CHROME_USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36";

    public String method;
    public String url;
    public List<String[]> headers = new ArrayList<>();
    public String userAgent;
    public int connectionTimeout;
    public int readTimeout;
    public String content = "";

    public Request(String method, String url) {
        this.method = (!method.equals("POST") && !method.equals("GET")) ? "GET" : method;
        this.url = url;
        this.userAgent = "";
        this.readTimeout = 5000;
        this.connectionTimeout = 5000;
    }

    public void addHeader(final String header, final String value) {
        if (this.headers == null) {
            this.headers = new ArrayList<>();
        }
        this.headers.add(new String[]{header, value});
    }

    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }

    public void setConnectTimeout(int timeout) {
        this.connectionTimeout = timeout;
    }

    public void setReadTimeout(int timeout) {
        this.readTimeout = timeout;
    }

    public void setContent(String content) {
        this.content = content;
    }

    private static String readFully(InputStream inputStream) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
        }
        return sb.toString();
    }

    public Response fetch() {
        if (this.url.isEmpty()) {
            return null;
        }

        HttpURLConnection con = null;
        try {
            con = (HttpURLConnection) new URL(this.url).openConnection();
            con.setRequestMethod(this.method);
            con.setConnectTimeout(this.connectionTimeout);
            con.setReadTimeout(this.readTimeout);
            con.setRequestProperty("User-Agent", this.userAgent.isEmpty() ? CHROME_USER_AGENT : this.userAgent);

            if (this.headers != null) {
                for (final String[] header : this.headers) {
                    con.setRequestProperty(header[0], header[1]);
                }
            }

            if (this.method.equals("POST") && !this.content.isEmpty()) {
                con.setDoOutput(true);
                final byte[] out = this.content.getBytes(StandardCharsets.UTF_8);
                con.setFixedLengthStreamingMode(out.length);
                con.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                con.connect();
                try (OutputStream os = con.getOutputStream()) {
                    os.write(out);
                }
            }

            String contents;
            try {
                contents = readFully(con.getInputStream());
            } catch (IOException e) {
                InputStream errorStream = con.getErrorStream();
                contents = errorStream != null ? readFully(errorStream) : "";
            }

            return new Response(con.getResponseCode(), contents);
        } catch (IOException e) {
            return null;
        } finally {
            if (con != null) {
                con.disconnect();
            }
        }
    }

    @Override
    public String toString() {
        return "Request(" + this.method + "," + this.url + ")";
    }
}
