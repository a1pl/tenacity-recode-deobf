package net.minecraft.util;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.CorruptedFrameException;
import java.util.List;
import net.minecraft.network.PacketBuffer;

public class MessageDeserializer2 extends ByteToMessageDecoder {
    protected void decode(ChannelHandlerContext par0, ByteBuf par1, List<Object> par2) throws Exception {
        par1.markReaderIndex();
        byte[] var4 = new byte[3];

        for (int var5 = 0; var5 < var4.length; var5++) {
            if (!par1.isReadable()) {
                par1.resetReaderIndex();
                return;
            }

            var4[var5] = par1.readByte();
            if (var4[var5] >= 0) {
                PacketBuffer var6 = new PacketBuffer(Unpooled.wrappedBuffer(var4));

                try {
                    int var7 = var6.readVarIntFromBuffer();
                    if (par1.readableBytes() < var7) {
                        par1.resetReaderIndex();
                        return;
                    }

                    par2.add(par1.readBytes(var7));
                } finally {
                    var6.release();
                }

                return;
            }
        }

        throw new CorruptedFrameException("length wider than 21-bit");
    }
}
