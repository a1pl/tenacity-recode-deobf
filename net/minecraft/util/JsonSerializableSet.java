package net.minecraft.util;

import com.google.common.collect.ForwardingSet;
import com.google.common.collect.Sets;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.Set;

public class JsonSerializableSet extends ForwardingSet<String> implements IJsonSerializable {
    private final Set<String> underlyingSet = Sets.newHashSet();

    @Override
    public void fromJson(JsonElement par0) {
        if (par0.isJsonArray()) {
            for (JsonElement var3 : par0.getAsJsonArray()) {
                this.add(var3.getAsString());
            }
        }
    }

    @Override
    public JsonElement getSerializableElement() {
        JsonArray var1 = new JsonArray();

        for (String var3 : this) {
            var1.add(new JsonPrimitive(var3));
        }

        return var1;
    }

    protected Set<String> delegate() {
        return this.underlyingSet;
    }
}
