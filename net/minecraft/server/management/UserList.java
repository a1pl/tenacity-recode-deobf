package net.minecraft.server.management;

import com.google.common.base.Charsets;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.io.Files;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class UserList<K, V extends UserListEntry<K>> {
    protected static final Logger logger = LogManager.getLogger();
    protected final Gson gson;
    private final File saveFile;
    private final Map<String, V> values = Maps.newHashMap();
    private boolean lanServer = true;
    private static final ParameterizedType saveFileFormat = new ParameterizedType() {
        @Override
        public Type[] getActualTypeArguments() {
            return new Type[]{UserListEntry.class};
        }

        @Override
        public Type getRawType() {
            return List.class;
        }

        @Override
        public Type getOwnerType() {
            return null;
        }
    };

    public UserList(File par0) {
        this.saveFile = par0;
        GsonBuilder var2 = new GsonBuilder().setPrettyPrinting();
        var2.registerTypeHierarchyAdapter(UserListEntry.class, new UserList.Serializer());
        this.gson = var2.create();
    }

    public boolean isLanServer() {
        return this.lanServer;
    }

    public void setLanServer(boolean par0) {
        this.lanServer = par0;
    }

    public void addEntry(V par0) {
        this.values.put(this.getObjectKey((K)par0.getValue()), (V)par0);

        try {
            this.writeChanges();
        } catch (IOException var3) {
            logger.warn("Could not save the list after adding a user.", var3);
        }
    }

    public V getEntry(K par0) {
        this.removeExpired();
        return this.values.get(this.getObjectKey((K)par0));
    }

    public void removeEntry(K par0) {
        this.values.remove(this.getObjectKey((K)par0));

        try {
            this.writeChanges();
        } catch (IOException var3) {
            logger.warn("Could not save the list after removing a user.", var3);
        }
    }

    public String[] getKeys() {
        return this.values.keySet().toArray(new String[this.values.size()]);
    }

    protected String getObjectKey(K par0) {
        return par0.toString();
    }

    protected boolean hasEntry(K par0) {
        return this.values.containsKey(this.getObjectKey((K)par0));
    }

    private void removeExpired() {
        ArrayList var1 = Lists.newArrayList();

        for (UserListEntry var3 : this.values.values()) {
            if (var3.hasBanExpired()) {
                var1.add(var3.getValue());
            }
        }

        for (Object var5 : var1) {
            this.values.remove(var5);
        }
    }

    protected UserListEntry<K> createEntry(JsonObject par0) {
        return new UserListEntry<>(null, par0);
    }

    protected Map<String, V> getValues() {
        return this.values;
    }

    public void writeChanges() throws IOException {
        Collection var1 = this.values.values();
        String var2 = this.gson.toJson(var1);
        BufferedWriter var3 = null;

        try {
            var3 = Files.newWriter(this.saveFile, Charsets.UTF_8);
            var3.write(var2);
        } finally {
            IOUtils.closeQuietly(var3);
        }
    }

    class Serializer implements JsonDeserializer<UserListEntry<K>>, JsonSerializer<UserListEntry<K>> {
        private Serializer() {
        }

        public JsonElement serialize(UserListEntry<K> par0, Type par1, JsonSerializationContext par2) {
            JsonObject var4 = new JsonObject();
            par0.onSerialization(var4);
            return var4;
        }

        public UserListEntry<K> deserialize(JsonElement par0, Type par1, JsonDeserializationContext par2) throws JsonParseException {
            if (par0.isJsonObject()) {
                JsonObject var4 = par0.getAsJsonObject();
                return UserList.this.createEntry(var4);
            } else {
                return null;
            }
        }
    }
}
