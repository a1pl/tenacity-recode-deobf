package net.minecraft.server.management;

import com.google.common.base.Predicate;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import com.mojang.authlib.Agent;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.ProfileLookupCallback;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PreYggdrasilConverter {
    private static final Logger LOGGER = LogManager.getLogger();
    public static final File OLD_IPBAN_FILE = new File("banned-ips.txt");
    public static final File OLD_PLAYERBAN_FILE = new File("banned-players.txt");
    public static final File OLD_OPS_FILE = new File("ops.txt");
    public static final File OLD_WHITELIST_FILE = new File("white-list.txt");

    private static void lookupNames(MinecraftServer par0, Collection<String> par1, ProfileLookupCallback par2) {
        String[] var3 = (String[])Iterators.toArray(Iterators.filter(par1.iterator(), new Predicate<String>() {
            public boolean apply(String par0) {
                return !StringUtils.isNullOrEmpty(par0);
            }
        }), String.class);
        if (par0.isServerInOnlineMode()) {
            par0.getGameProfileRepository().findProfilesByNames(var3, Agent.MINECRAFT, par2);
        } else {
            for (String var7 : var3) {
                UUID var8 = EntityPlayer.getUUID(new GameProfile((UUID)null, var7));
                GameProfile var9 = new GameProfile(var8, var7);
                par2.onProfileLookupSucceeded(var9);
            }
        }
    }

    public static String getStringUUIDFromName(String par0) {
        if (!StringUtils.isNullOrEmpty(par0) && par0.length() <= 16) {
            final MinecraftServer var1 = MinecraftServer.getServer();
            GameProfile var2 = var1.getPlayerProfileCache().getGameProfileForUsername(par0);
            if (var2 != null && var2.getId() != null) {
                return var2.getId().toString();
            } else if (!var1.isSinglePlayer() && var1.isServerInOnlineMode()) {
                final ArrayList var3 = Lists.newArrayList();
                ProfileLookupCallback var4 = new ProfileLookupCallback() {
                    public void onProfileLookupSucceeded(GameProfile par0) {
                        var1.getPlayerProfileCache().addEntry(par0);
                        var3.add(par0);
                    }

                    public void onProfileLookupFailed(GameProfile par0, Exception par1) {
                        PreYggdrasilConverter.LOGGER
                            .warn("Could not lookup user whitelist entry for " + par0.getName(), par1);
                    }
                };
                lookupNames(var1, Lists.newArrayList(new String[]{par0}), var4);
                return var3.size() > 0 && ((GameProfile)var3.get(0)).getId() != null
                    ? ((GameProfile)var3.get(0)).getId().toString()
                    : "";
            } else {
                return EntityPlayer.getUUID(new GameProfile((UUID)null, par0)).toString();
            }
        } else {
            return par0;
        }
    }
}
