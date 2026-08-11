package net.minecraft.stats;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.play.server.S37PacketStatistics;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IJsonSerializable;
import net.minecraft.util.TupleIntJsonSerializable;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class StatisticsFile extends StatFileWriter {
    private static final Logger logger = LogManager.getLogger();
    private final MinecraftServer mcServer;
    private final File statsFile;
    private final Set<StatBase> field_150888_e = Sets.newHashSet();
    private int field_150885_f = -300;
    private boolean field_150886_g = false;

    public StatisticsFile(MinecraftServer par0, File par1) {
        this.mcServer = par0;
        this.statsFile = par1;
    }

    public void readStatFile() {
        if (this.statsFile.isFile()) {
            try {
                this.statsData.clear();
                this.statsData.putAll(this.parseJson(FileUtils.readFileToString(this.statsFile)));
            } catch (IOException var2) {
                logger.error("Couldn't read statistics file " + this.statsFile, var2);
            } catch (JsonParseException var3) {
                logger.error("Couldn't parse statistics file " + this.statsFile, var3);
            }
        }
    }

    public void saveStatFile() {
        try {
            FileUtils.writeStringToFile(this.statsFile, dumpJson(this.statsData));
        } catch (IOException var2) {
            logger.error("Couldn't save stats", var2);
        }
    }

    @Override
    public void unlockAchievement(EntityPlayer par0, StatBase par1, int par2) {
        int var4 = par1.isAchievement() ? this.readStat(par1) : 0;
        super.unlockAchievement(par0, par1, par2);
        this.field_150888_e.add(par1);
        if (par1.isAchievement() && var4 == 0 && par2 > 0) {
            this.field_150886_g = true;
            if (this.mcServer.isAnnouncingPlayerAchievements()) {
                this.mcServer
                    .getConfigurationManager()
                    .sendChatMsg(
                        new ChatComponentTranslation(
                            "chat.type.achievement", par0.getDisplayName(), par1.createChatComponent()
                        )
                    );
            }
        }

        if (par1.isAchievement() && var4 > 0 && par2 == 0) {
            this.field_150886_g = true;
            if (this.mcServer.isAnnouncingPlayerAchievements()) {
                this.mcServer
                    .getConfigurationManager()
                    .sendChatMsg(
                        new ChatComponentTranslation(
                            "chat.type.achievement.taken", par0.getDisplayName(), par1.createChatComponent()
                        )
                    );
            }
        }
    }

    public Set<StatBase> func_150878_c() {
        HashSet var1 = Sets.newHashSet(this.field_150888_e);
        this.field_150888_e.clear();
        this.field_150886_g = false;
        return var1;
    }

    public Map<StatBase, TupleIntJsonSerializable> parseJson(String par0) {
        JsonElement var2 = new JsonParser().parse(par0);
        if (!var2.isJsonObject()) {
            return Maps.newHashMap();
        }

        JsonObject var3 = var2.getAsJsonObject();
        HashMap var4 = Maps.newHashMap();

        for (Entry var6 : var3.entrySet()) {
            StatBase var7 = StatList.getOneShotStat((String)var6.getKey());
            if (var7 != null) {
                TupleIntJsonSerializable var8 = new TupleIntJsonSerializable();
                if (((JsonElement)var6.getValue()).isJsonPrimitive()
                    && ((JsonElement)var6.getValue()).getAsJsonPrimitive().isNumber()) {
                    var8.setIntegerValue(((JsonElement)var6.getValue()).getAsInt());
                } else if (((JsonElement)var6.getValue()).isJsonObject()) {
                    JsonObject var9 = ((JsonElement)var6.getValue()).getAsJsonObject();
                    if (var9.has("value")
                        && var9.get("value").isJsonPrimitive()
                        && var9.get("value").getAsJsonPrimitive().isNumber()) {
                        var8.setIntegerValue(var9.getAsJsonPrimitive("value").getAsInt());
                    }

                    if (var9.has("progress") && var7.func_150954_l() != null) {
                        try {
                            Constructor var10 = var7.func_150954_l().getConstructor();
                            IJsonSerializable var11 = (IJsonSerializable)var10.newInstance();
                            var11.fromJson(var9.get("progress"));
                            var8.setJsonSerializableValue(var11);
                        } catch (Throwable var12) {
                            logger.warn("Invalid statistic progress in " + this.statsFile, var12);
                        }
                    }
                }

                var4.put(var7, var8);
            } else {
                logger.warn(
                    "Invalid statistic in " + this.statsFile + ": Don't know what " + (String)var6.getKey() + " is"
                );
            }
        }

        return var4;
    }

    public static String dumpJson(Map<StatBase, TupleIntJsonSerializable> par0) {
        JsonObject var1 = new JsonObject();

        for (Entry var3 : par0.entrySet()) {
            if (((TupleIntJsonSerializable)var3.getValue()).getJsonSerializableValue() != null) {
                JsonObject var4 = new JsonObject();
                var4.addProperty("value", ((TupleIntJsonSerializable)var3.getValue()).getIntegerValue());

                try {
                    var4.add(
                        "progress",
                        ((TupleIntJsonSerializable)var3.getValue())
                            .<IJsonSerializable>getJsonSerializableValue()
                            .getSerializableElement()
                    );
                } catch (Throwable var6) {
                    logger.warn(
                        "Couldn't save statistic "
                            + ((StatBase)var3.getKey()).getStatName()
                            + ": error serializing progress",
                        var6
                    );
                }

                var1.add(((StatBase)var3.getKey()).statId, var4);
            } else {
                var1.addProperty(
                    ((StatBase)var3.getKey()).statId, ((TupleIntJsonSerializable)var3.getValue()).getIntegerValue()
                );
            }
        }

        return var1.toString();
    }

    public void func_150877_d() {
        for (StatBase var2 : this.statsData.keySet()) {
            this.field_150888_e.add(var2);
        }
    }

    public void func_150876_a(EntityPlayerMP par0) {
        int var2 = this.mcServer.getTickCounter();
        HashMap var3 = Maps.newHashMap();
        if (this.field_150886_g || var2 - this.field_150885_f > 300) {
            this.field_150885_f = var2;

            for (StatBase var5 : this.func_150878_c()) {
                var3.put(var5, this.readStat(var5));
            }
        }

        par0.playerNetServerHandler.sendPacket(new S37PacketStatistics(var3));
    }

    public void sendAchievements(EntityPlayerMP par0) {
        HashMap var2 = Maps.newHashMap();

        for (Achievement var4 : AchievementList.achievementList) {
            if (this.hasAchievementUnlocked(var4)) {
                var2.put(var4, this.readStat(var4));
                this.field_150888_e.remove(var4);
            }
        }

        par0.playerNetServerHandler.sendPacket(new S37PacketStatistics(var2));
    }

    public boolean func_150879_e() {
        return this.field_150886_g;
    }
}
