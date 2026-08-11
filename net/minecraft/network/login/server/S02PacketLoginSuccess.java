package net.minecraft.network.login.server;

import com.mojang.authlib.GameProfile;
import java.io.IOException;
import java.util.UUID;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.login.INetHandlerLoginClient;

public class S02PacketLoginSuccess implements Packet<INetHandlerLoginClient> {
    private GameProfile profile;

    public S02PacketLoginSuccess() {
    }

    public S02PacketLoginSuccess(GameProfile par0) {
        this.profile = par0;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        String var2 = par0.readStringFromBuffer(36);
        String var3 = par0.readStringFromBuffer(16);
        UUID var4 = UUID.fromString(var2);
        this.profile = new GameProfile(var4, var3);
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        UUID var2 = this.profile.getId();
        par0.writeString(var2 == null ? "" : var2.toString());
        par0.writeString(this.profile.getName());
    }

    public void processPacket(INetHandlerLoginClient par0) {
        par0.handleLoginSuccess(this);
    }

    public GameProfile getProfile() {
        return this.profile;
    }
}
