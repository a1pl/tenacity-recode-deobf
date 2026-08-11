package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.IChatComponent;

public class S45PacketTitle implements Packet<INetHandlerPlayClient> {
    private S45PacketTitle.Type type;
    private IChatComponent message;
    private int fadeInTime;
    private int displayTime;
    private int fadeOutTime;

    public S45PacketTitle() {
    }

    public S45PacketTitle(S45PacketTitle.Type par0, IChatComponent par1) {
        this(par0, par1, -1, -1, -1);
    }

    public S45PacketTitle(int par0, int par1, int par2) {
        this(S45PacketTitle.Type.TIMES, (IChatComponent)null, par0, par1, par2);
    }

    public S45PacketTitle(S45PacketTitle.Type par0, IChatComponent par1, int par2, int par3, int par4) {
        this.type = par0;
        this.message = par1;
        this.fadeInTime = par2;
        this.displayTime = par3;
        this.fadeOutTime = par4;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.type = par0.readEnumValue(S45PacketTitle.Type.class);
        if (this.type == S45PacketTitle.Type.TITLE || this.type == S45PacketTitle.Type.SUBTITLE) {
            this.message = par0.readChatComponent();
        }

        if (this.type == S45PacketTitle.Type.TIMES) {
            this.fadeInTime = par0.readInt();
            this.displayTime = par0.readInt();
            this.fadeOutTime = par0.readInt();
        }
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeEnumValue(this.type);
        if (this.type == S45PacketTitle.Type.TITLE || this.type == S45PacketTitle.Type.SUBTITLE) {
            par0.writeChatComponent(this.message);
        }

        if (this.type == S45PacketTitle.Type.TIMES) {
            par0.writeInt(this.fadeInTime);
            par0.writeInt(this.displayTime);
            par0.writeInt(this.fadeOutTime);
        }
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleTitle(this);
    }

    public S45PacketTitle.Type getType() {
        return this.type;
    }

    public IChatComponent getMessage() {
        return this.message;
    }

    public int getFadeInTime() {
        return this.fadeInTime;
    }

    public int getDisplayTime() {
        return this.displayTime;
    }

    public int getFadeOutTime() {
        return this.fadeOutTime;
    }

    public enum Type {
        TITLE,
        SUBTITLE,
        TIMES,
        CLEAR,
        RESET;

        public static S45PacketTitle.Type byName(String par0) {
            for (S45PacketTitle.Type var4 : values()) {
                if (var4.name().equalsIgnoreCase(par0)) {
                    return var4;
                }
            }

            return TITLE;
        }

        public static String[] getNames() {
            String[] var0 = new String[values().length];
            int var1 = 0;

            for (S45PacketTitle.Type var5 : values()) {
                var0[var1++] = var5.name().toLowerCase();
            }

            return var0;
        }
    }
}
