package net.minecraft.server.management;

import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.util.UUID;

public class UserListOpsEntry extends UserListEntry<GameProfile> {
    private final int permissionLevel;
    private final boolean bypassesPlayerLimit;

    public UserListOpsEntry(GameProfile par0, int par1, boolean par2) {
        super(par0);
        this.permissionLevel = par1;
        this.bypassesPlayerLimit = par2;
    }

    public UserListOpsEntry(JsonObject par0) {
        super(constructProfile(par0), par0);
        this.permissionLevel = par0.has("level") ? par0.get("level").getAsInt() : 0;
        this.bypassesPlayerLimit = par0.has("bypassesPlayerLimit") && par0.get("bypassesPlayerLimit").getAsBoolean();
    }

    public int getPermissionLevel() {
        return this.permissionLevel;
    }

    public boolean bypassesPlayerLimit() {
        return this.bypassesPlayerLimit;
    }

    @Override
    protected void onSerialization(JsonObject par0) {
        if (this.getValue() != null) {
            par0.addProperty("uuid", this.getValue().getId() == null ? "" : this.getValue().getId().toString());
            par0.addProperty("name", this.getValue().getName());
            super.onSerialization(par0);
            par0.addProperty("level", this.permissionLevel);
            par0.addProperty("bypassesPlayerLimit", this.bypassesPlayerLimit);
        }
    }

    private static GameProfile constructProfile(JsonObject par0) {
        if (par0.has("uuid") && par0.has("name")) {
            String var1 = par0.get("uuid").getAsString();

            UUID var2;
            try {
                var2 = UUID.fromString(var1);
            } catch (Throwable var4) {
                return null;
            }

            return new GameProfile(var2, par0.get("name").getAsString());
        } else {
            return null;
        }
    }
}
