package net.minecraft.util;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import java.io.IOException;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.EnumPacketDirection;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;

public class MessageSerializer extends MessageToByteEncoder<Packet> {
    private static final Logger logger = LogManager.getLogger();
    private static final Marker RECEIVED_PACKET_MARKER = MarkerManager.getMarker(
        "PACKET_SENT", NetworkManager.logMarkerPackets
    );
    private final EnumPacketDirection direction;

    public MessageSerializer(EnumPacketDirection par0) {
        this.direction = par0;
    }

    protected void encode(ChannelHandlerContext par0, Packet par1, ByteBuf par2) throws IOException, Exception {
        Integer var4 = ((EnumConnectionState)par0.channel().attr(NetworkManager.attrKeyConnectionState).get())
            .getPacketId(this.direction, par1);
        if (logger.isDebugEnabled()) {
            logger.debug(
                RECEIVED_PACKET_MARKER,
                "OUT: [{}:{}] {}",
                new Object[]{
                    par0.channel().attr(NetworkManager.attrKeyConnectionState).get(), var4, par1.getClass().getName()
                }
            );
        }

        if (var4 == null) {
            throw new IOException("Can't serialize unregistered packet");
        }

        PacketBuffer var5 = new PacketBuffer(par2);
        var5.writeVarIntToBuffer(var4);

        try {
            par1.writePacketData(var5);
        } catch (Throwable var7) {
            logger.error(var7);
        }
    }
}
