package net.minecraft.server.management;

import com.google.gson.JsonObject;

public class UserListEntry<T> {
    private final T value;

    public UserListEntry(T par0) {
        this.value = (T)par0;
    }

    protected UserListEntry(T par0, JsonObject par1) {
        this.value = (T)par0;
    }

    T getValue() {
        return this.value;
    }

    boolean hasBanExpired() {
        return false;
    }

    protected void onSerialization(JsonObject par0) {
    }
}
