package net.minecraft.server.network;

import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.handshake.INetHandlerHandshakeServer;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.login.server.S00PacketDisconnect;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;

public class NetHandlerHandshakeTCP implements INetHandlerHandshakeServer {
    private final MinecraftServer server;
    private final NetworkManager networkManager;

    public NetHandlerHandshakeTCP(MinecraftServer par0, NetworkManager par1) {
        this.server = par0;
        this.networkManager = par1;
    }

    @Override
    public void processHandshake(C00Handshake par0) {
        switch (par0.getRequestedState()) {
            case LOGIN:
                this.networkManager.setConnectionState(EnumConnectionState.LOGIN);
                if (par0.getProtocolVersion() > 47) {
                    ChatComponentText var2 = new ChatComponentText("Outdated server! I'm still on 1.8.9");
                    this.networkManager.sendPacket(new S00PacketDisconnect(var2));
                    this.networkManager.closeChannel(var2);
                } else if (par0.getProtocolVersion() < 47) {
                    ChatComponentText var3 = new ChatComponentText("Outdated client! Please use 1.8.9");
                    this.networkManager.sendPacket(new S00PacketDisconnect(var3));
                    this.networkManager.closeChannel(var3);
                } else {
                    this.networkManager.setNetHandler(new NetHandlerLoginServer(this.server, this.networkManager));
                }
                break;
            case STATUS:
                this.networkManager.setConnectionState(EnumConnectionState.STATUS);
                this.networkManager.setNetHandler(new NetHandlerStatusServer(this.server, this.networkManager));
                break;
            default:
                throw new UnsupportedOperationException("Invalid intention " + par0.getRequestedState());
        }
    }

    @Override
    public void onDisconnect(IChatComponent par0) {
    }
}
