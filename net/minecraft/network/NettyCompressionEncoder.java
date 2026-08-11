package net.minecraft.network;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import java.util.zip.Deflater;

public class NettyCompressionEncoder extends MessageToByteEncoder<ByteBuf> {
    private final byte[] buffer = new byte[8192];
    private final Deflater deflater;
    private int treshold;

    public NettyCompressionEncoder(int par0) {
        this.treshold = par0;
        this.deflater = new Deflater();
    }

    protected void encode(ChannelHandlerContext par0, ByteBuf par1, ByteBuf par2) throws Exception {
        int var4 = par1.readableBytes();
        PacketBuffer var5 = new PacketBuffer(par2);
        if (var4 < this.treshold) {
            var5.writeVarIntToBuffer(0);
            var5.writeBytes(par1);
        } else {
            byte[] var6 = new byte[var4];
            par1.readBytes(var6);
            var5.writeVarIntToBuffer(var6.length);
            this.deflater.setInput(var6, 0, var4);
            this.deflater.finish();

            while (!this.deflater.finished()) {
                int var7 = this.deflater.deflate(this.buffer);
                var5.writeBytes(this.buffer, 0, var7);
            }

            this.deflater.reset();
        }
    }

    public void setCompressionTreshold(int par0) {
        this.treshold = par0;
    }
}
