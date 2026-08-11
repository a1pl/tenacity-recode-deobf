package net.minecraft.server.management;

import com.google.gson.JsonObject;
import java.util.Date;

public class IPBanEntry extends BanEntry<String> {
    public IPBanEntry(String par0) {
        this(par0, (Date)null, (String)null, (Date)null, (String)null);
    }

    public IPBanEntry(String par0, Date par1, String par2, Date par3, String par4) {
        super(par0, par1, par2, par3, par4);
    }

    public IPBanEntry(JsonObject par0) {
        super(getIPFromJson(par0), par0);
    }

    private static String getIPFromJson(JsonObject par0) {
        return par0.has("ip") ? par0.get("ip").getAsString() : null;
    }

    @Override
    protected void onSerialization(JsonObject par0) {
        if (this.getValue() != null) {
            par0.addProperty("ip", this.getValue());
            super.onSerialization(par0);
        }
    }
}
