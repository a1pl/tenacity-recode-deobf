package net.minecraft.server.management;

import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.io.File;

public class UserListBans extends UserList<GameProfile, UserListBansEntry> {
    public UserListBans(File par0) {
        super(par0);
    }

    @Override
    protected UserListEntry<GameProfile> createEntry(JsonObject par0) {
        return new UserListBansEntry(par0);
    }

    public boolean isBanned(GameProfile par0) {
        return this.hasEntry(par0);
    }

    @Override
    public String[] getKeys() {
        String[] var1 = new String[this.getValues().size()];
        int var2 = 0;

        for (UserListBansEntry var4 : this.getValues().values()) {
            var1[var2++] = var4.getValue().getName();
        }

        return var1;
    }

    protected String getObjectKey(GameProfile par0) {
        return par0.getId().toString();
    }

    public GameProfile isUsernameBanned(String par0) {
        for (UserListBansEntry var3 : this.getValues().values()) {
            if (par0.equalsIgnoreCase(var3.getValue().getName())) {
                return var3.getValue();
            }
        }

        return null;
    }
}
