package net.minecraft.util;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.io.IOException;
import java.util.List;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.EnumPacketDirection;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;

public class MessageDeserializer extends ByteToMessageDecoder {
    private static final Logger logger = LogManager.getLogger();
    private static final Marker RECEIVED_PACKET_MARKER = MarkerManager.getMarker(
        "PACKET_RECEIVED", NetworkManager.logMarkerPackets
    );
    private final EnumPacketDirection direction;

    public MessageDeserializer(EnumPacketDirection par0) {
        this.direction = par0;
    }

    protected void decode(ChannelHandlerContext par0, ByteBuf par1, List<Object> par2) throws IOException, InstantiationException, IllegalAccessException, Exception {
        if (par1.readableBytes() != 0) {
            PacketBuffer var4 = new PacketBuffer(par1);
            int var5 = var4.readVarIntFromBuffer();
            Packet var6 = ((EnumConnectionState)par0.channel().attr(NetworkManager.attrKeyConnectionState).get())
                .getPacket(this.direction, var5);
            if (var6 == null) {
                throw new IOException("Bad packet id " + var5);
            }

            var6.readPacketData(var4);
            if (var4.readableBytes() > 0) {
                throw new IOException(
                    "Packet "
                        + ((EnumConnectionState)par0.channel().attr(NetworkManager.attrKeyConnectionState).get())
                            .getId()
                        + "/"
                        + var5
                        + " ("
                        + var6.getClass().getSimpleName()
                        + ") was larger than I expected, found "
                        + var4.readableBytes()
                        + " bytes extra whilst reading packet "
                        + var5
                );
            }

            par2.add(var6);
            if (logger.isDebugEnabled()) {
                logger.debug(
                    RECEIVED_PACKET_MARKER,
                    " IN: [{}:{}] {}",
                    new Object[]{
                        par0.channel().attr(NetworkManager.attrKeyConnectionState).get(),
                        var5,
                        var6.getClass().getName()
                    }
                );
            }
        }
    }
}
