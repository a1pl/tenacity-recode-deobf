package net.minecraft.util;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import net.minecraft.network.PacketBuffer;

public class MessageSerializer2 extends MessageToByteEncoder<ByteBuf> {
    protected void encode(ChannelHandlerContext par0, ByteBuf par1, ByteBuf par2) throws Exception {
        int var4 = par1.readableBytes();
        int var5 = PacketBuffer.getVarIntSize(var4);
        if (var5 > 3) {
            throw new IllegalArgumentException("unable to fit " + var4 + " into " + 3);
        }

        PacketBuffer var6 = new PacketBuffer(par2);
        var6.ensureWritable(var5 + var4);
        var6.writeVarIntToBuffer(var4);
        var6.writeBytes(par1, par1.readerIndex(), var4);
    }
}
