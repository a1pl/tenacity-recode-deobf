package net.minecraft.network.play.server;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.Collection;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Team;

public class S3EPacketTeams implements Packet<INetHandlerPlayClient> {
    private String name = "";
    private String displayName = "";
    private String prefix = "";
    private String suffix = "";
    private String nameTagVisibility = Team.EnumVisible.ALWAYS.internalName;
    private int color = -1;
    private Collection<String> players = Lists.newArrayList();
    private int action;
    private int friendlyFlags;

    public S3EPacketTeams() {
    }

    public S3EPacketTeams(ScorePlayerTeam par0, int par1) {
        this.name = par0.getRegisteredName();
        this.action = par1;
        if (par1 == 0 || par1 == 2) {
            this.displayName = par0.getTeamName();
            this.prefix = par0.getColorPrefix();
            this.suffix = par0.getColorSuffix();
            this.friendlyFlags = par0.func_98299_i();
            this.nameTagVisibility = par0.getNameTagVisibility().internalName;
            this.color = par0.getChatFormat().getColorIndex();
        }

        if (par1 == 0) {
            this.players.addAll(par0.getMembershipCollection());
        }
    }

    public S3EPacketTeams(ScorePlayerTeam par0, Collection<String> par1, int par2) {
        if (par2 != 3 && par2 != 4) {
            throw new IllegalArgumentException("Method must be join or leave for player constructor");
        }

        if (par1 != null && !par1.isEmpty()) {
            this.action = par2;
            this.name = par0.getRegisteredName();
            this.players.addAll(par1);
        } else {
            throw new IllegalArgumentException("Players cannot be null/empty");
        }
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.name = par0.readStringFromBuffer(16);
        this.action = par0.readByte();
        if (this.action == 0 || this.action == 2) {
            this.displayName = par0.readStringFromBuffer(32);
            this.prefix = par0.readStringFromBuffer(16);
            this.suffix = par0.readStringFromBuffer(16);
            this.friendlyFlags = par0.readByte();
            this.nameTagVisibility = par0.readStringFromBuffer(32);
            this.color = par0.readByte();
        }

        if (this.action == 0 || this.action == 3 || this.action == 4) {
            int var2 = par0.readVarIntFromBuffer();

            for (int var3 = 0; var3 < var2; var3++) {
                this.players.add(par0.readStringFromBuffer(40));
            }
        }
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeString(this.name);
        par0.writeByte(this.action);
        if (this.action == 0 || this.action == 2) {
            par0.writeString(this.displayName);
            par0.writeString(this.prefix);
            par0.writeString(this.suffix);
            par0.writeByte(this.friendlyFlags);
            par0.writeString(this.nameTagVisibility);
            par0.writeByte(this.color);
        }

        if (this.action == 0 || this.action == 3 || this.action == 4) {
            par0.writeVarIntToBuffer(this.players.size());

            for (String var3 : this.players) {
                par0.writeString(var3);
            }
        }
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleTeams(this);
    }

    public String getName() {
        return this.name;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public String getSuffix() {
        return this.suffix;
    }

    public Collection<String> getPlayers() {
        return this.players;
    }

    public int getAction() {
        return this.action;
    }

    public int getFriendlyFlags() {
        return this.friendlyFlags;
    }

    public int getColor() {
        return this.color;
    }

    public String getNameTagVisibility() {
        return this.nameTagVisibility;
    }
}
