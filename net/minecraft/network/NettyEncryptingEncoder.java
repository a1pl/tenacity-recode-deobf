package net.minecraft.network;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import javax.crypto.Cipher;
import javax.crypto.ShortBufferException;

public class NettyEncryptingEncoder extends MessageToByteEncoder<ByteBuf> {
    private final NettyEncryptionTranslator encryptionCodec;

    public NettyEncryptingEncoder(Cipher par0) {
        this.encryptionCodec = new NettyEncryptionTranslator(par0);
    }

    protected void encode(ChannelHandlerContext par0, ByteBuf par1, ByteBuf par2) throws ShortBufferException, Exception {
        this.encryptionCodec.cipher(par1, par2);
    }
}
