package net.minecraft.server.management;

import com.google.common.base.Charsets;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.io.Files;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.mojang.authlib.Agent;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.ProfileLookupCallback;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.io.IOUtils;

public class PlayerProfileCache {
    public static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z");
    private final Map<String, PlayerProfileCache.ProfileEntry> usernameToProfileEntryMap = Maps.newHashMap();
    private final Map<UUID, PlayerProfileCache.ProfileEntry> uuidToProfileEntryMap = Maps.newHashMap();
    private final LinkedList<GameProfile> gameProfiles = Lists.newLinkedList();
    private final MinecraftServer mcServer;
    protected final Gson gson;
    private final File usercacheFile;
    private static final ParameterizedType TYPE = new ParameterizedType() {
        @Override
        public Type[] getActualTypeArguments() {
            return new Type[]{PlayerProfileCache.ProfileEntry.class};
        }

        @Override
        public Type getRawType() {
            return List.class;
        }

        @Override
        public Type getOwnerType() {
            return null;
        }
    };

    public PlayerProfileCache(MinecraftServer par0, File par1) {
        this.mcServer = par0;
        this.usercacheFile = par1;
        GsonBuilder var3 = new GsonBuilder();
        var3.registerTypeHierarchyAdapter(PlayerProfileCache.ProfileEntry.class, new PlayerProfileCache.Serializer());
        this.gson = var3.create();
        this.load();
    }

    private static GameProfile getGameProfile(MinecraftServer par0, String par1) {
        final GameProfile[] var2 = new GameProfile[1];
        ProfileLookupCallback var3 = new ProfileLookupCallback() {
            public void onProfileLookupSucceeded(GameProfile par0) {
                var2[0] = par0;
            }

            public void onProfileLookupFailed(GameProfile par0, Exception par1x) {
                var2[0] = null;
            }
        };
        par0.getGameProfileRepository().findProfilesByNames(new String[]{par1}, Agent.MINECRAFT, var3);
        if (!par0.isServerInOnlineMode() && var2[0] == null) {
            UUID var4 = EntityPlayer.getUUID(new GameProfile((UUID)null, par1));
            GameProfile var5 = new GameProfile(var4, par1);
            var3.onProfileLookupSucceeded(var5);
        }

        return var2[0];
    }

    public void addEntry(GameProfile par0) {
        this.addEntry(par0, (Date)null);
    }

    private void addEntry(GameProfile par0, Date par1) {
        UUID var3 = par0.getId();
        if (par1 == null) {
            Calendar var4 = Calendar.getInstance();
            var4.setTime(new Date());
            var4.add(2, 1);
            par1 = var4.getTime();
        }

        String var7 = par0.getName().toLowerCase(Locale.ROOT);
        PlayerProfileCache.ProfileEntry var5 = new PlayerProfileCache.ProfileEntry(par0, par1);
        if (this.uuidToProfileEntryMap.containsKey(var3)) {
            PlayerProfileCache.ProfileEntry var6 = this.uuidToProfileEntryMap.get(var3);
            this.usernameToProfileEntryMap.remove(var6.getGameProfile().getName().toLowerCase(Locale.ROOT));
            this.gameProfiles.remove(par0);
        }

        this.usernameToProfileEntryMap.put(par0.getName().toLowerCase(Locale.ROOT), var5);
        this.uuidToProfileEntryMap.put(var3, var5);
        this.gameProfiles.addFirst(par0);
        this.save();
    }

    public GameProfile getGameProfileForUsername(String par0) {
        String var2 = par0.toLowerCase(Locale.ROOT);
        PlayerProfileCache.ProfileEntry var3 = this.usernameToProfileEntryMap.get(var2);
        if (var3 != null && new Date().getTime() >= var3.expirationDate.getTime()) {
            this.uuidToProfileEntryMap.remove(var3.getGameProfile().getId());
            this.usernameToProfileEntryMap.remove(var3.getGameProfile().getName().toLowerCase(Locale.ROOT));
            this.gameProfiles.remove(var3.getGameProfile());
            var3 = null;
        }

        if (var3 != null) {
            GameProfile var4 = var3.getGameProfile();
            this.gameProfiles.remove(var4);
            this.gameProfiles.addFirst(var4);
        } else {
            GameProfile var5 = getGameProfile(this.mcServer, var2);
            if (var5 != null) {
                this.addEntry(var5);
                var3 = this.usernameToProfileEntryMap.get(var2);
            }
        }

        this.save();
        return var3 == null ? null : var3.getGameProfile();
    }

    public String[] getUsernames() {
        ArrayList var1 = Lists.newArrayList(this.usernameToProfileEntryMap.keySet());
        return var1.toArray(new String[var1.size()]);
    }

    public GameProfile getProfileByUUID(UUID par0) {
        PlayerProfileCache.ProfileEntry var2 = this.uuidToProfileEntryMap.get(par0);
        return var2 == null ? null : var2.getGameProfile();
    }

    private PlayerProfileCache.ProfileEntry getByUUID(UUID par0) {
        PlayerProfileCache.ProfileEntry var2 = this.uuidToProfileEntryMap.get(par0);
        if (var2 != null) {
            GameProfile var3 = var2.getGameProfile();
            this.gameProfiles.remove(var3);
            this.gameProfiles.addFirst(var3);
        }

        return var2;
    }

    public void load() {
        BufferedReader var1 = null;

        try {
            var1 = Files.newReader(this.usercacheFile, Charsets.UTF_8);
            List var2 = (List)this.gson.fromJson(var1, TYPE);
            this.usernameToProfileEntryMap.clear();
            this.uuidToProfileEntryMap.clear();
            this.gameProfiles.clear();

            for (PlayerProfileCache.ProfileEntry var4 : Lists.reverse(var2)) {
                if (var4 != null) {
                    this.addEntry(var4.getGameProfile(), var4.getExpirationDate());
                }
            }
        } catch (FileNotFoundException var9) {
        } catch (JsonParseException var10) {
        } finally {
            IOUtils.closeQuietly(var1);
        }
    }

    public void save() {
        String var1 = this.gson.toJson(this.getEntriesWithLimit(1000));
        BufferedWriter var2 = null;

        try {
            var2 = Files.newWriter(this.usercacheFile, Charsets.UTF_8);
            var2.write(var1);
            return;
        } catch (FileNotFoundException var8) {
            return;
        } catch (IOException var9) {
        } finally {
            IOUtils.closeQuietly(var2);
        }
    }

    private List<PlayerProfileCache.ProfileEntry> getEntriesWithLimit(int par0) {
        ArrayList var2 = Lists.newArrayList();

        for (GameProfile var4 : Lists.newArrayList(Iterators.limit(this.gameProfiles.iterator(), par0))) {
            PlayerProfileCache.ProfileEntry var5 = this.getByUUID(var4.getId());
            if (var5 != null) {
                var2.add(var5);
            }
        }

        return var2;
    }

    class ProfileEntry {
        private final GameProfile gameProfile;
        private final Date expirationDate;

        private ProfileEntry(GameProfile par1, Date par2) {
            this.gameProfile = par1;
            this.expirationDate = par2;
        }

        public GameProfile getGameProfile() {
            return this.gameProfile;
        }

        public Date getExpirationDate() {
            return this.expirationDate;
        }
    }

    class Serializer
        implements JsonDeserializer<PlayerProfileCache.ProfileEntry>,
        JsonSerializer<PlayerProfileCache.ProfileEntry> {
        private Serializer() {
        }

        public JsonElement serialize(PlayerProfileCache.ProfileEntry par0, Type par1, JsonSerializationContext par2) {
            JsonObject var4 = new JsonObject();
            var4.addProperty("name", par0.getGameProfile().getName());
            UUID var5 = par0.getGameProfile().getId();
            var4.addProperty("uuid", var5 == null ? "" : var5.toString());
            var4.addProperty("expiresOn", PlayerProfileCache.dateFormat.format(par0.getExpirationDate()));
            return var4;
        }

        public PlayerProfileCache.ProfileEntry deserialize(JsonElement par0, Type par1, JsonDeserializationContext par2) throws JsonParseException {
            if (par0.isJsonObject()) {
                JsonObject var4 = par0.getAsJsonObject();
                JsonElement var5 = var4.get("name");
                JsonElement var6 = var4.get("uuid");
                JsonElement var7 = var4.get("expiresOn");
                if (var5 != null && var6 != null) {
                    String var8 = var6.getAsString();
                    String var9 = var5.getAsString();
                    Date var10 = null;
                    if (var7 != null) {
                        try {
                            var10 = PlayerProfileCache.dateFormat.parse(var7.getAsString());
                        } catch (ParseException var14) {
                            var10 = null;
                        }
                    }

                    if (var9 != null && var8 != null) {
                        UUID var11;
                        try {
                            var11 = UUID.fromString(var8);
                        } catch (Throwable var13) {
                            return null;
                        }

                        return PlayerProfileCache.this.new ProfileEntry(new GameProfile(var11, var9), var10);
                    } else {
                        return null;
                    }
                } else {
                    return null;
                }
            } else {
                return null;
            }
        }
    }
}
