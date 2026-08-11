package net.minecraft.server.management;

import com.google.gson.JsonObject;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public abstract class BanEntry<T> extends UserListEntry<T> {
    public static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z");
    protected final Date banStartDate;
    protected final String bannedBy;
    protected final Date banEndDate;
    protected final String reason;

    public BanEntry(T par0, Date par1, String par2, Date par3, String par4) {
        super((T)par0);
        this.banStartDate = par1 == null ? new Date() : par1;
        this.bannedBy = par2 == null ? "(Unknown)" : par2;
        this.banEndDate = par3;
        this.reason = par4 == null ? "Banned by an operator." : par4;
    }

    protected BanEntry(T par0, JsonObject par1) {
        super((T)par0, par1);

        Date var3;
        try {
            var3 = par1.has("created") ? dateFormat.parse(par1.get("created").getAsString()) : new Date();
        } catch (ParseException var7) {
            var3 = new Date();
        }

        this.banStartDate = var3;
        this.bannedBy = par1.has("source") ? par1.get("source").getAsString() : "(Unknown)";

        Date var4;
        try {
            var4 = par1.has("expires") ? dateFormat.parse(par1.get("expires").getAsString()) : null;
        } catch (ParseException var6) {
            var4 = null;
        }

        this.banEndDate = var4;
        this.reason = par1.has("reason") ? par1.get("reason").getAsString() : "Banned by an operator.";
    }

    public Date getBanEndDate() {
        return this.banEndDate;
    }

    public String getBanReason() {
        return this.reason;
    }

    @Override
    boolean hasBanExpired() {
        return this.banEndDate == null ? false : this.banEndDate.before(new Date());
    }

    @Override
    protected void onSerialization(JsonObject par0) {
        par0.addProperty("created", dateFormat.format(this.banStartDate));
        par0.addProperty("source", this.bannedBy);
        par0.addProperty("expires", this.banEndDate == null ? "forever" : dateFormat.format(this.banEndDate));
        par0.addProperty("reason", this.reason);
    }
}
