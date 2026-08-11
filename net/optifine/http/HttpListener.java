package net.optifine.http;

public interface HttpListener {
    void finished(HttpRequest par0, HttpResponse par1);

    void failed(HttpRequest par0, Exception par1);
}
