package net.minecraft.network.login.server;

import java.io.IOException;
import java.security.PublicKey;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.login.INetHandlerLoginClient;
import net.minecraft.util.CryptManager;

public class S01PacketEncryptionRequest implements Packet<INetHandlerLoginClient> {
    private String hashedServerId;
    private PublicKey publicKey;
    private byte[] verifyToken;

    public S01PacketEncryptionRequest() {
    }

    public S01PacketEncryptionRequest(String par0, PublicKey par1, byte[] par2) {
        this.hashedServerId = par0;
        this.publicKey = par1;
        this.verifyToken = par2;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.hashedServerId = par0.readStringFromBuffer(20);
        this.publicKey = CryptManager.decodePublicKey(par0.readByteArray());
        this.verifyToken = par0.readByteArray();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeString(this.hashedServerId);
        par0.writeByteArray(this.publicKey.getEncoded());
        par0.writeByteArray(this.verifyToken);
    }

    public void processPacket(INetHandlerLoginClient par0) {
        par0.handleEncryptionRequest(this);
    }

    public String getServerId() {
        return this.hashedServerId;
    }

    public PublicKey getPublicKey() {
        return this.publicKey;
    }

    public byte[] getVerifyToken() {
        return this.verifyToken;
    }
}
