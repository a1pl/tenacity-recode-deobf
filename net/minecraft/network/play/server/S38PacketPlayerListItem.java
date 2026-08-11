package net.minecraft.network.play.server;

import com.google.common.base.MoreObjects;
import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import java.io.IOException;
import java.util.List;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.WorldSettings;

public class S38PacketPlayerListItem implements Packet<INetHandlerPlayClient> {
    private S38PacketPlayerListItem.Action action;
    private final List<S38PacketPlayerListItem.AddPlayerData> players = Lists.newArrayList();

    public S38PacketPlayerListItem() {
    }

    public S38PacketPlayerListItem(S38PacketPlayerListItem.Action par0, EntityPlayerMP... par1) {
        this.action = par0;

        for (EntityPlayerMP var6 : par1) {
            this.players
                .add(
                    new S38PacketPlayerListItem.AddPlayerData(
                        var6.getGameProfile(),
                        var6.ping,
                        var6.theItemInWorldManager.getGameType(),
                        var6.getTabListDisplayName()
                    )
                );
        }
    }

    public S38PacketPlayerListItem(S38PacketPlayerListItem.Action par0, Iterable<EntityPlayerMP> par1) {
        this.action = par0;

        for (EntityPlayerMP var4 : par1) {
            this.players
                .add(
                    new S38PacketPlayerListItem.AddPlayerData(
                        var4.getGameProfile(),
                        var4.ping,
                        var4.theItemInWorldManager.getGameType(),
                        var4.getTabListDisplayName()
                    )
                );
        }
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.action = par0.readEnumValue(S38PacketPlayerListItem.Action.class);
        int var2 = par0.readVarIntFromBuffer();

        for (int var3 = 0; var3 < var2; var3++) {
            GameProfile var4 = null;
            int var5 = 0;
            WorldSettings.GameType var6 = null;
            IChatComponent var7 = null;
            switch (this.action) {
                case ADD_PLAYER:
                    var4 = new GameProfile(par0.readUuid(), par0.readStringFromBuffer(16));
                    int var8 = par0.readVarIntFromBuffer();
                    int var9 = 0;

                    for (; var9 < var8; var9++) {
                        String var10 = par0.readStringFromBuffer(32767);
                        String var11 = par0.readStringFromBuffer(32767);
                        if (par0.readBoolean()) {
                            var4.getProperties()
                                .put(var10, new Property(var10, var11, par0.readStringFromBuffer(32767)));
                        } else {
                            var4.getProperties().put(var10, new Property(var10, var11));
                        }
                    }

                    var6 = WorldSettings.GameType.getByID(par0.readVarIntFromBuffer());
                    var5 = par0.readVarIntFromBuffer();
                    if (par0.readBoolean()) {
                        var7 = par0.readChatComponent();
                    }
                    break;
                case UPDATE_GAME_MODE:
                    var4 = new GameProfile(par0.readUuid(), (String)null);
                    var6 = WorldSettings.GameType.getByID(par0.readVarIntFromBuffer());
                    break;
                case UPDATE_LATENCY:
                    var4 = new GameProfile(par0.readUuid(), (String)null);
                    var5 = par0.readVarIntFromBuffer();
                    break;
                case UPDATE_DISPLAY_NAME:
                    var4 = new GameProfile(par0.readUuid(), (String)null);
                    if (par0.readBoolean()) {
                        var7 = par0.readChatComponent();
                    }
                    break;
                case REMOVE_PLAYER:
                    var4 = new GameProfile(par0.readUuid(), (String)null);
            }

            this.players.add(new S38PacketPlayerListItem.AddPlayerData(var4, var5, var6, var7));
        }
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeEnumValue(this.action);
        par0.writeVarIntToBuffer(this.players.size());

        for (S38PacketPlayerListItem.AddPlayerData var3 : this.players) {
            switch (this.action) {
                case ADD_PLAYER:
                    par0.writeUuid(var3.getProfile().getId());
                    par0.writeString(var3.getProfile().getName());
                    par0.writeVarIntToBuffer(var3.getProfile().getProperties().size());

                    for (Property var5 : var3.getProfile().getProperties().values()) {
                        par0.writeString(var5.getName());
                        par0.writeString(var5.getValue());
                        if (var5.hasSignature()) {
                            par0.writeBoolean(true);
                            par0.writeString(var5.getSignature());
                        } else {
                            par0.writeBoolean(false);
                        }
                    }

                    par0.writeVarIntToBuffer(var3.getGameMode().getID());
                    par0.writeVarIntToBuffer(var3.getPing());
                    if (var3.getDisplayName() == null) {
                        par0.writeBoolean(false);
                    } else {
                        par0.writeBoolean(true);
                        par0.writeChatComponent(var3.getDisplayName());
                    }
                    break;
                case UPDATE_GAME_MODE:
                    par0.writeUuid(var3.getProfile().getId());
                    par0.writeVarIntToBuffer(var3.getGameMode().getID());
                    break;
                case UPDATE_LATENCY:
                    par0.writeUuid(var3.getProfile().getId());
                    par0.writeVarIntToBuffer(var3.getPing());
                    break;
                case UPDATE_DISPLAY_NAME:
                    par0.writeUuid(var3.getProfile().getId());
                    if (var3.getDisplayName() == null) {
                        par0.writeBoolean(false);
                    } else {
                        par0.writeBoolean(true);
                        par0.writeChatComponent(var3.getDisplayName());
                    }
                    break;
                case REMOVE_PLAYER:
                    par0.writeUuid(var3.getProfile().getId());
            }
        }
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handlePlayerListItem(this);
    }

    public List<S38PacketPlayerListItem.AddPlayerData> getEntries() {
        return this.players;
    }

    public S38PacketPlayerListItem.Action getAction() {
        return this.action;
    }

    @Override
    public String toString() {
        return MoreObjects.toStringHelper(this).add("action", this.action).add("entries", this.players).toString();
    }

    public enum Action {
        ADD_PLAYER,
        UPDATE_GAME_MODE,
        UPDATE_LATENCY,
        UPDATE_DISPLAY_NAME,
        REMOVE_PLAYER;
    }

    public class AddPlayerData {
        private final int ping;
        private final WorldSettings.GameType gamemode;
        private final GameProfile profile;
        private final IChatComponent displayName;

        public AddPlayerData(GameProfile par1, int par2, WorldSettings.GameType par3, IChatComponent par4) {
            this.profile = par1;
            this.ping = par2;
            this.gamemode = par3;
            this.displayName = par4;
        }

        public GameProfile getProfile() {
            return this.profile;
        }

        public int getPing() {
            return this.ping;
        }

        public WorldSettings.GameType getGameMode() {
            return this.gamemode;
        }

        public IChatComponent getDisplayName() {
            return this.displayName;
        }

        @Override
        public String toString() {
            return MoreObjects.toStringHelper(this)
                .add("latency", this.ping)
                .add("gameMode", this.gamemode)
                .add("profile", this.profile)
                .add(
                    "displayName",
                    this.displayName == null ? null : IChatComponent.Serializer.componentToJson(this.displayName)
                )
                .toString();
        }
    }
}
