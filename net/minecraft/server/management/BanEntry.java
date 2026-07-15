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

   public BanEntry(T var1, Date var2, String var3, Date var4, String var5) {
      super((T)var1);
      this.banStartDate = var2 == null ? new Date() : var2;
      this.bannedBy = var3 == null ? "(Unknown)" : var3;
      this.banEndDate = var4;
      this.reason = var5 == null ? "Banned by an operator." : var5;
   }

   protected BanEntry(T var1, JsonObject var2) {
      super((T)var1, var2);

      Date var3;
      label45: {
         Date var10000;
         try {
            var10000 = var2.has("created") ? dateFormat.parse(var2.get("created").getAsString()) : new Date();
         } catch (ParseException var6) {
            var3 = new Date();
            break label45;
         }

         var3 = var10000;
      }

      this.banStartDate = var3;
      this.bannedBy = var2.has("source") ? var2.get("source").getAsString() : "(Unknown)";

      Date var4;
      label40: {
         Date var7;
         label39: {
            try {
               if (var2.has("expires")) {
                  var7 = dateFormat.parse(var2.get("expires").getAsString());
                  break label39;
               }
            } catch (ParseException var5) {
               var4 = null;
               break label40;
            }

            var7 = null;
         }

         var4 = var7;
      }

      this.banEndDate = var4;
      this.reason = var2.has("reason") ? var2.get("reason").getAsString() : "Banned by an operator.";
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
   protected void onSerialization(JsonObject var1) {
      var1.addProperty("created", dateFormat.format(this.banStartDate));
      var1.addProperty("source", this.bannedBy);
      var1.addProperty("expires", this.banEndDate == null ? "forever" : dateFormat.format(this.banEndDate));
      var1.addProperty("reason", this.reason);
   }
}
