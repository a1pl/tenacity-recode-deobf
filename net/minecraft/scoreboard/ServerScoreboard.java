package net.minecraft.scoreboard;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S3BPacketScoreboardObjective;
import net.minecraft.network.play.server.S3CPacketUpdateScore;
import net.minecraft.network.play.server.S3DPacketDisplayScoreboard;
import net.minecraft.network.play.server.S3EPacketTeams;
import net.minecraft.server.MinecraftServer;

public class ServerScoreboard extends Scoreboard {
    private final MinecraftServer scoreboardMCServer;
    private final Set<ScoreObjective> field_96553_b = Sets.newHashSet();
    private ScoreboardSaveData scoreboardSaveData;

    public ServerScoreboard(MinecraftServer par0) {
        this.scoreboardMCServer = par0;
    }

    @Override
    public void func_96536_a(Score par0) {
        super.func_96536_a(par0);
        if (this.field_96553_b.contains(par0.getObjective())) {
            this.scoreboardMCServer.getConfigurationManager().sendPacketToAllPlayers(new S3CPacketUpdateScore(par0));
        }

        this.markSaveDataDirty();
    }

    @Override
    public void func_96516_a(String par0) {
        super.func_96516_a(par0);
        this.scoreboardMCServer.getConfigurationManager().sendPacketToAllPlayers(new S3CPacketUpdateScore(par0));
        this.markSaveDataDirty();
    }

    @Override
    public void func_178820_a(String par0, ScoreObjective par1) {
        super.func_178820_a(par0, par1);
        this.scoreboardMCServer.getConfigurationManager().sendPacketToAllPlayers(new S3CPacketUpdateScore(par0, par1));
        this.markSaveDataDirty();
    }

    @Override
    public void setObjectiveInDisplaySlot(int par0, ScoreObjective par1) {
        ScoreObjective var3 = this.getObjectiveInDisplaySlot(par0);
        super.setObjectiveInDisplaySlot(par0, par1);
        if (var3 != par1 && var3 != null) {
            if (this.func_96552_h(var3) > 0) {
                this.scoreboardMCServer
                    .getConfigurationManager()
                    .sendPacketToAllPlayers(new S3DPacketDisplayScoreboard(par0, par1));
            } else {
                this.sendDisplaySlotRemovalPackets(var3);
            }
        }

        if (par1 != null) {
            if (this.field_96553_b.contains(par1)) {
                this.scoreboardMCServer
                    .getConfigurationManager()
                    .sendPacketToAllPlayers(new S3DPacketDisplayScoreboard(par0, par1));
            } else {
                this.func_96549_e(par1);
            }
        }

        this.markSaveDataDirty();
    }

    @Override
    public boolean addPlayerToTeam(String par0, String par1) {
        if (super.addPlayerToTeam(par0, par1)) {
            ScorePlayerTeam var3 = this.getTeam(par1);
            this.scoreboardMCServer
                .getConfigurationManager()
                .sendPacketToAllPlayers(new S3EPacketTeams(var3, Arrays.asList(par0), 3));
            this.markSaveDataDirty();
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void removePlayerFromTeam(String par0, ScorePlayerTeam par1) {
        super.removePlayerFromTeam(par0, par1);
        this.scoreboardMCServer
            .getConfigurationManager()
            .sendPacketToAllPlayers(new S3EPacketTeams(par1, Arrays.asList(par0), 4));
        this.markSaveDataDirty();
    }

    @Override
    public void onScoreObjectiveAdded(ScoreObjective par0) {
        super.onScoreObjectiveAdded(par0);
        this.markSaveDataDirty();
    }

    @Override
    public void onObjectiveDisplayNameChanged(ScoreObjective par0) {
        super.onObjectiveDisplayNameChanged(par0);
        if (this.field_96553_b.contains(par0)) {
            this.scoreboardMCServer
                .getConfigurationManager()
                .sendPacketToAllPlayers(new S3BPacketScoreboardObjective(par0, 2));
        }

        this.markSaveDataDirty();
    }

    @Override
    public void onScoreObjectiveRemoved(ScoreObjective par0) {
        super.onScoreObjectiveRemoved(par0);
        if (this.field_96553_b.contains(par0)) {
            this.sendDisplaySlotRemovalPackets(par0);
        }

        this.markSaveDataDirty();
    }

    @Override
    public void broadcastTeamCreated(ScorePlayerTeam par0) {
        super.broadcastTeamCreated(par0);
        this.scoreboardMCServer.getConfigurationManager().sendPacketToAllPlayers(new S3EPacketTeams(par0, 0));
        this.markSaveDataDirty();
    }

    @Override
    public void sendTeamUpdate(ScorePlayerTeam par0) {
        super.sendTeamUpdate(par0);
        this.scoreboardMCServer.getConfigurationManager().sendPacketToAllPlayers(new S3EPacketTeams(par0, 2));
        this.markSaveDataDirty();
    }

    @Override
    public void func_96513_c(ScorePlayerTeam par0) {
        super.func_96513_c(par0);
        this.scoreboardMCServer.getConfigurationManager().sendPacketToAllPlayers(new S3EPacketTeams(par0, 1));
        this.markSaveDataDirty();
    }

    public void func_96547_a(ScoreboardSaveData par0) {
        this.scoreboardSaveData = par0;
    }

    protected void markSaveDataDirty() {
        if (this.scoreboardSaveData != null) {
            this.scoreboardSaveData.markDirty();
        }
    }

    public List<Packet> func_96550_d(ScoreObjective par0) {
        ArrayList var2 = Lists.newArrayList();
        var2.add(new S3BPacketScoreboardObjective(par0, 0));

        for (int var3 = 0; var3 < 19; var3++) {
            if (this.getObjectiveInDisplaySlot(var3) == par0) {
                var2.add(new S3DPacketDisplayScoreboard(var3, par0));
            }
        }

        for (Score var4 : this.getSortedScores(par0)) {
            var2.add(new S3CPacketUpdateScore(var4));
        }

        return var2;
    }

    public void func_96549_e(ScoreObjective par0) {
        List var2 = this.func_96550_d(par0);

        for (EntityPlayerMP var4 : this.scoreboardMCServer.getConfigurationManager().getPlayerList()) {
            for (Packet var6 : var2) {
                var4.playerNetServerHandler.sendPacket(var6);
            }
        }

        this.field_96553_b.add(par0);
    }

    public List<Packet> func_96548_f(ScoreObjective par0) {
        ArrayList var2 = Lists.newArrayList();
        var2.add(new S3BPacketScoreboardObjective(par0, 1));

        for (int var3 = 0; var3 < 19; var3++) {
            if (this.getObjectiveInDisplaySlot(var3) == par0) {
                var2.add(new S3DPacketDisplayScoreboard(var3, par0));
            }
        }

        return var2;
    }

    public void sendDisplaySlotRemovalPackets(ScoreObjective par0) {
        List var2 = this.func_96548_f(par0);

        for (EntityPlayerMP var4 : this.scoreboardMCServer.getConfigurationManager().getPlayerList()) {
            for (Packet var6 : var2) {
                var4.playerNetServerHandler.sendPacket(var6);
            }
        }

        this.field_96553_b.remove(par0);
    }

    public int func_96552_h(ScoreObjective par0) {
        int var2 = 0;

        for (int var3 = 0; var3 < 19; var3++) {
            if (this.getObjectiveInDisplaySlot(var3) == par0) {
                var2++;
            }
        }

        return var2;
    }
}
