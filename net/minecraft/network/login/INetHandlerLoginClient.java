package net.minecraft.network.login;

import net.minecraft.network.INetHandler;
import net.minecraft.network.login.server.S00PacketDisconnect;
import net.minecraft.network.login.server.S01PacketEncryptionRequest;
import net.minecraft.network.login.server.S02PacketLoginSuccess;
import net.minecraft.network.login.server.S03PacketEnableCompression;

public interface INetHandlerLoginClient extends INetHandler {
    void handleEncryptionRequest(S01PacketEncryptionRequest par0);

    void handleLoginSuccess(S02PacketLoginSuccess par0);

    void handleDisconnect(S00PacketDisconnect par0);

    void handleEnableCompression(S03PacketEnableCompression par0);
}
