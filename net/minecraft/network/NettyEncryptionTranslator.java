package net.minecraft.network;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import javax.crypto.Cipher;
import javax.crypto.ShortBufferException;

public class NettyEncryptionTranslator {
    private final Cipher cipher;
    private byte[] field_150505_b = new byte[0];
    private byte[] field_150506_c = new byte[0];

    protected NettyEncryptionTranslator(Cipher par0) {
        this.cipher = par0;
    }

    private byte[] func_150502_a(ByteBuf par0) {
        int var2 = par0.readableBytes();
        if (this.field_150505_b.length < var2) {
            this.field_150505_b = new byte[var2];
        }

        par0.readBytes(this.field_150505_b, 0, var2);
        return this.field_150505_b;
    }

    protected ByteBuf decipher(ChannelHandlerContext par0, ByteBuf par1) throws ShortBufferException {
        int var3 = par1.readableBytes();
        byte[] var4 = this.func_150502_a(par1);
        ByteBuf var5 = par0.alloc().heapBuffer(this.cipher.getOutputSize(var3));
        var5.writerIndex(this.cipher.update(var4, 0, var3, var5.array(), var5.arrayOffset()));
        return var5;
    }

    protected void cipher(ByteBuf par0, ByteBuf par1) throws ShortBufferException {
        int var3 = par0.readableBytes();
        byte[] var4 = this.func_150502_a(par0);
        int var5 = this.cipher.getOutputSize(var3);
        if (this.field_150506_c.length < var5) {
            this.field_150506_c = new byte[var5];
        }

        par1.writeBytes(this.field_150506_c, 0, this.cipher.update(var4, 0, var3, this.field_150506_c));
    }
}
