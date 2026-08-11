package dev.tenacity.utils.client.addons.api.objects;

public class Response {

    private final int responseCode;
    private final String contents;

    public Response(int responseCode, String contents) {
        this.responseCode = responseCode;
        this.contents = contents;
    }

    public int code() {
        return this.responseCode;
    }

    public String string() {
        return this.contents;
    }

    public Json json() {
        return this.contents == null ? null : new Json(this.contents);
    }

    @Override
    public String toString() {
        return "Response(" + this.responseCode + ")";
    }
}
