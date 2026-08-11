package net.optifine.http;

import java.util.Map;

public class FileUploadThread extends Thread {
    private String urlString;
    private Map headers;
    private byte[] content;
    private IFileUploadListener listener;

    public FileUploadThread(String par0, Map par1, byte[] par2, IFileUploadListener par3) {
        this.urlString = par0;
        this.headers = par1;
        this.content = par2;
        this.listener = par3;
    }

    @Override
    public void run() {
        try {
            HttpUtils.post(this.urlString, this.headers, this.content);
            this.listener.fileUploadFinished(this.urlString, this.content, (Throwable)null);
        } catch (Exception var2) {
            this.listener.fileUploadFinished(this.urlString, this.content, var2);
        }
    }

    public String getUrlString() {
        return this.urlString;
    }

    public byte[] getContent() {
        return this.content;
    }

    public IFileUploadListener getListener() {
        return this.listener;
    }
}
