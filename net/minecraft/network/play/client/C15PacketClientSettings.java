package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C15PacketClientSettings implements Packet<INetHandlerPlayServer> {
    private String lang;
    private int view;
    private EntityPlayer.EnumChatVisibility chatVisibility;
    private boolean enableColors;
    private int modelPartFlags;

    public C15PacketClientSettings() {
    }

    public C15PacketClientSettings(String par0, int par1, EntityPlayer.EnumChatVisibility par2, boolean par3, int par4) {
        this.lang = par0;
        this.view = par1;
        this.chatVisibility = par2;
        this.enableColors = par3;
        this.modelPartFlags = par4;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.lang = par0.readStringFromBuffer(7);
        this.view = par0.readByte();
        this.chatVisibility = EntityPlayer.EnumChatVisibility.getEnumChatVisibility(par0.readByte());
        this.enableColors = par0.readBoolean();
        this.modelPartFlags = par0.readUnsignedByte();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeString(this.lang);
        par0.writeByte(this.view);
        par0.writeByte(this.chatVisibility.getChatVisibility());
        par0.writeBoolean(this.enableColors);
        par0.writeByte(this.modelPartFlags);
    }

    public void processPacket(INetHandlerPlayServer par0) {
        par0.processClientSettings(this);
    }

    public String getLang() {
        return this.lang;
    }

    public EntityPlayer.EnumChatVisibility getChatVisibility() {
        return this.chatVisibility;
    }

    public boolean isColorsEnabled() {
        return this.enableColors;
    }

    public int getModelPartFlags() {
        return this.modelPartFlags;
    }

    @Override
    public int getID() {
        return 21;
    }
}
