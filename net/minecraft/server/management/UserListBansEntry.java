package net.minecraft.server.management;

import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.util.Date;
import java.util.UUID;

public class UserListBansEntry extends BanEntry<GameProfile> {
    public UserListBansEntry(GameProfile par0) {
        this(par0, (Date)null, (String)null, (Date)null, (String)null);
    }

    public UserListBansEntry(GameProfile par0, Date par1, String par2, Date par3, String par4) {
        super(par0, par3, par2, par3, par4);
    }

    public UserListBansEntry(JsonObject par0) {
        super(toGameProfile(par0), par0);
    }

    @Override
    protected void onSerialization(JsonObject par0) {
        if (this.getValue() != null) {
            par0.addProperty("uuid", this.getValue().getId() == null ? "" : this.getValue().getId().toString());
            par0.addProperty("name", this.getValue().getName());
            super.onSerialization(par0);
        }
    }

    private static GameProfile toGameProfile(JsonObject par0) {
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
