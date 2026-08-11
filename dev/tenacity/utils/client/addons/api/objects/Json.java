package dev.tenacity.utils.client.addons.api.objects;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Json {

    private final JsonElement json;

    public Json(String jsonString) {
        this.json = new JsonParser().parse(jsonString);
    }

    private Json(JsonElement json) {
        this.json = json;
    }

    public boolean equals(final Json json) {
        return json != null && (this.json == json.json || (this.exists() && json.exists() && this.string().equals(json.string())));
    }

    public boolean exists() {
        return json != null;
    }

    public String string() {
        if (this.exists()) {
            if (!this.json.isJsonArray()) {
                try {
                    return this.json.getAsString();
                } catch (UnsupportedOperationException ignored) {
                }
            }
            return this.json.toString();
        }
        return "";
    }

    private static String getString(JsonObject object, String member) {
        try {
            return object.get(member).getAsString();
        } catch (Exception e) {
            return "";
        }
    }

    public String get(final String member) {
        return getString((JsonObject) this.json, member);
    }

    public String get(final String member, final String defaultValue) {
        final String value = this.get(member);
        return value.isEmpty() ? defaultValue : value;
    }

    public Json object() {
        return this.object(null);
    }

    public Json object(final String member) {
        return new Json(member == null ? this.json.getAsJsonObject() : ((JsonObject) this.json).getAsJsonObject(member));
    }

    public List<Json> array() {
        return this.array(null);
    }

    public List<Json> array(final String member) {
        final List<Json> jsonList = new ArrayList<>();
        for (final JsonElement element : member == null ? this.json.getAsJsonArray() : ((JsonObject) this.json).getAsJsonArray(member)) {
            jsonList.add(new Json(element));
        }
        return jsonList;
    }

    public Map<String, Json> map() {
        final HashMap<String, Json> map = new HashMap<>();
        for (final Map.Entry<String, JsonElement> entry : ((JsonObject) this.json).entrySet()) {
            map.put(entry.getKey(), new Json(entry.getValue()));
        }
        return map;
    }

    @Override
    public String toString() {
        return this.json.toString();
    }
}
