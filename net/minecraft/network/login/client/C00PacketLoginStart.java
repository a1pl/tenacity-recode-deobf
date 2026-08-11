package net.minecraft.network.login.client;

import com.mojang.authlib.GameProfile;
import java.io.IOException;
import java.util.UUID;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.login.INetHandlerLoginServer;

public class C00PacketLoginStart implements Packet<INetHandlerLoginServer> {
    private GameProfile profile;

    public C00PacketLoginStart() {
    }

    public C00PacketLoginStart(GameProfile par0) {
        this.profile = par0;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.profile = new GameProfile((UUID)null, par0.readStringFromBuffer(16));
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeString(this.profile.getName());
    }

    public void processPacket(INetHandlerLoginServer par0) {
        par0.processLoginStart(this);
    }

    public GameProfile getProfile() {
        return this.profile;
    }

    @Override
    public int getID() {
        return 1;
    }
}
