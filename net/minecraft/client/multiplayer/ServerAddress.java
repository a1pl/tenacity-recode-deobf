package net.minecraft.client.multiplayer;

import java.net.IDN;
import java.util.Hashtable;
import javax.naming.directory.Attributes;
import javax.naming.directory.InitialDirContext;

public class ServerAddress {
    private final String ipAddress;
    private final int serverPort;

    private ServerAddress(String par0, int par1) {
        this.ipAddress = par0;
        this.serverPort = par1;
    }

    public String getIP() {
        return IDN.toASCII(this.ipAddress);
    }

    public int getPort() {
        return this.serverPort;
    }

    public static ServerAddress fromString(String par0) {
        if (par0 == null) {
            return null;
        }

        String[] var1 = par0.split(":");
        if (par0.startsWith("[")) {
            int var2 = par0.indexOf("]");
            if (var2 > 0) {
                String var3 = par0.substring(1, var2);
                String var4 = par0.substring(var2 + 1).trim();
                if (var4.startsWith(":") && var4.length() > 0) {
                    var4 = var4.substring(1);
                    var1 = new String[]{var3, var4};
                } else {
                    var1 = new String[]{var3};
                }
            }
        }

        if (var1.length > 2) {
            var1 = new String[]{par0};
        }

        String var5 = var1[0];
        int var6 = var1.length > 1 ? parseIntWithDefault(var1[1], 25565) : 25565;
        if (var6 == 25565) {
            String[] var8 = getServerAddress(var5);
            var5 = var8[0];
            var6 = parseIntWithDefault(var8[1], 25565);
        }

        return new ServerAddress(var5, var6);
    }

    private static String[] getServerAddress(String par0) {
        try {
            String var1 = "com.sun.jndi.dns.DnsContextFactory";
            Class.forName("com.sun.jndi.dns.DnsContextFactory");
            Hashtable var2 = new Hashtable();
            var2.put("java.tenacity.naming.factory.initial", "com.sun.jndi.dns.DnsContextFactory");
            var2.put("java.tenacity.naming.provider.url", "dns:");
            var2.put("com.sun.jndi.dns.timeout.retries", "1");
            InitialDirContext var3 = new InitialDirContext(var2);
            Attributes var4 = var3.getAttributes("_minecraft._tcp." + par0, new String[]{"SRV"});
            String[] var5 = var4.get("srv").get().toString().split(" ", 4);
            return new String[]{var5[3], var5[2]};
        } catch (Throwable var6) {
            return new String[]{par0, Integer.toString(25565)};
        }
    }

    private static int parseIntWithDefault(String par0, int par1) {
        try {
            return Integer.parseInt(par0.trim());
        } catch (Exception var3) {
            return par1;
        }
    }
}
