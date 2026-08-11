package net.minecraft.util;

import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;

public class EnumTypeAdapterFactory implements TypeAdapterFactory {
    public <T> TypeAdapter<T> create(Gson par0, TypeToken<T> par1) {
        Class var3 = par1.getRawType();
        if (!var3.isEnum()) {
            return null;
        }

        final HashMap var4 = Maps.newHashMap();

        for (Object var8 : var3.getEnumConstants()) {
            var4.put(this.func_151232_a(var8), var8);
        }

        return new TypeAdapter<T>() {
            public void write(JsonWriter par0, T par1x) throws IOException {
                if (par1x == null) {
                    par0.nullValue();
                } else {
                    par0.value(EnumTypeAdapterFactory.this.func_151232_a(par1x));
                }
            }

            public T read(JsonReader par0) throws IOException {
                if (par0.peek() == JsonToken.NULL) {
                    par0.nextNull();
                    return null;
                } else {
                    return (T)var4.get(par0.nextString());
                }
            }
        };
    }

    private String func_151232_a(Object par0) {
        return par0 instanceof Enum
            ? ((Enum)par0).name().toLowerCase(Locale.US)
            : par0.toString().toLowerCase(Locale.US);
    }
}
