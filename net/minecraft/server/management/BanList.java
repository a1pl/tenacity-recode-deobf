package net.minecraft.server.management;

import com.google.gson.JsonObject;
import java.io.File;
import java.net.SocketAddress;

public class BanList extends UserList<String, IPBanEntry> {
    public BanList(File par0) {
        super(par0);
    }

    @Override
    protected UserListEntry<String> createEntry(JsonObject par0) {
        return new IPBanEntry(par0);
    }

    public boolean isBanned(SocketAddress par0) {
        String var2 = this.addressToString(par0);
        return this.hasEntry(var2);
    }

    public IPBanEntry getBanEntry(SocketAddress par0) {
        String var2 = this.addressToString(par0);
        return this.getEntry(var2);
    }

    private String addressToString(SocketAddress par0) {
        String var2 = par0.toString();
        if (var2.contains("/")) {
            var2 = var2.substring(var2.indexOf(47) + 1);
        }

        if (var2.contains(":")) {
            var2 = var2.substring(0, var2.indexOf(58));
        }

        return var2;
    }
}
