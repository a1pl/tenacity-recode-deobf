package net.minecraft.server.management;

import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.util.UUID;

public class UserListWhitelistEntry extends UserListEntry<GameProfile> {
    public UserListWhitelistEntry(GameProfile par0) {
        super(par0);
    }

    public UserListWhitelistEntry(JsonObject par0) {
        super(gameProfileFromJsonObject(par0), par0);
    }

    @Override
    protected void onSerialization(JsonObject par0) {
        if (this.getValue() != null) {
            par0.addProperty("uuid", this.getValue().getId() == null ? "" : this.getValue().getId().toString());
            par0.addProperty("name", this.getValue().getName());
            super.onSerialization(par0);
        }
    }

    private static GameProfile gameProfileFromJsonObject(JsonObject par0) {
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
