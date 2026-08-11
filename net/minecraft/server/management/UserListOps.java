package net.minecraft.server.management;

import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.io.File;

public class UserListOps extends UserList<GameProfile, UserListOpsEntry> {
    public UserListOps(File par0) {
        super(par0);
    }

    @Override
    protected UserListEntry<GameProfile> createEntry(JsonObject par0) {
        return new UserListOpsEntry(par0);
    }

    @Override
    public String[] getKeys() {
        String[] var1 = new String[this.getValues().size()];
        int var2 = 0;

        for (UserListOpsEntry var4 : this.getValues().values()) {
            var1[var2++] = var4.getValue().getName();
        }

        return var1;
    }

    public boolean bypassesPlayerLimit(GameProfile par0) {
        UserListOpsEntry var2 = this.getEntry(par0);
        return var2 != null ? var2.bypassesPlayerLimit() : false;
    }

    protected String getObjectKey(GameProfile par0) {
        return par0.getId().toString();
    }

    public GameProfile getGameProfileFromName(String par0) {
        for (UserListOpsEntry var3 : this.getValues().values()) {
            if (par0.equalsIgnoreCase(var3.getValue().getName())) {
                return var3.getValue();
            }
        }

        return null;
    }
}
