package net.minecraft.network.login.client;

import java.io.IOException;
import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.SecretKey;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.login.INetHandlerLoginServer;
import net.minecraft.util.CryptManager;

public class C01PacketEncryptionResponse implements Packet<INetHandlerLoginServer> {
    private byte[] secretKeyEncrypted = new byte[0];
    private byte[] verifyTokenEncrypted = new byte[0];

    public C01PacketEncryptionResponse() {
    }

    public C01PacketEncryptionResponse(SecretKey par0, PublicKey par1, byte[] par2) {
        this.secretKeyEncrypted = CryptManager.encryptData(par1, par0.getEncoded());
        this.verifyTokenEncrypted = CryptManager.encryptData(par1, par2);
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.secretKeyEncrypted = par0.readByteArray();
        this.verifyTokenEncrypted = par0.readByteArray();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeByteArray(this.secretKeyEncrypted);
        par0.writeByteArray(this.verifyTokenEncrypted);
    }

    public void processPacket(INetHandlerLoginServer par0) {
        par0.processEncryptionResponse(this);
    }

    public SecretKey getSecretKey(PrivateKey par0) {
        return CryptManager.decryptSharedKey(par0, this.secretKeyEncrypted);
    }

    public byte[] getVerifyToken(PrivateKey par0) {
        return par0 == null ? this.verifyTokenEncrypted : CryptManager.decryptData(par0, this.verifyTokenEncrypted);
    }
}
