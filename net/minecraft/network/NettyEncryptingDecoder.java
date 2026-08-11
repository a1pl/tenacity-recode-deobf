package net.minecraft.network;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageDecoder;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.ShortBufferException;

public class NettyEncryptingDecoder extends MessageToMessageDecoder<ByteBuf> {
    private final NettyEncryptionTranslator decryptionCodec;

    public NettyEncryptingDecoder(Cipher par0) {
        this.decryptionCodec = new NettyEncryptionTranslator(par0);
    }

    protected void decode(ChannelHandlerContext par0, ByteBuf par1, List<Object> par2) throws ShortBufferException, Exception {
        par2.add(this.decryptionCodec.decipher(par0, par1));
    }
}
