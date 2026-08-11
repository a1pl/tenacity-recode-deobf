package net.minecraft.network;

import com.google.common.base.Charsets;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBufInputStream;
import io.netty.buffer.ByteBufOutputStream;
import io.netty.buffer.ByteBufProcessor;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.EncoderException;
import io.netty.util.ByteProcessor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.charset.Charset;
import java.util.UUID;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTSizeTracker;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IChatComponent;

public class PacketBuffer extends ByteBuf {
    private final ByteBuf buf;

    public PacketBuffer(ByteBuf par0) {
        this.buf = par0;
    }

    public static int getVarIntSize(int par0) {
        for (int var1 = 1; var1 < 5; var1++) {
            if ((par0 & -1 << var1 * 7) == 0) {
                return var1;
            }
        }

        return 5;
    }

    public void writeByteArray(byte[] par0) {
        this.writeVarIntToBuffer(par0.length);
        this.writeBytes(par0);
    }

    public byte[] readByteArray() {
        byte[] var1 = new byte[this.readVarIntFromBuffer()];
        this.readBytes(var1);
        return var1;
    }

    public BlockPos readBlockPos() {
        return BlockPos.fromLong(this.readLong());
    }

    public void writeBlockPos(BlockPos par0) {
        this.writeLong(par0.toLong());
    }

    public IChatComponent readChatComponent() throws IOException {
        return IChatComponent.Serializer.jsonToComponent(this.readStringFromBuffer(32767));
    }

    public void writeChatComponent(IChatComponent par0) throws IOException {
        this.writeString(IChatComponent.Serializer.componentToJson(par0));
    }

    public <T extends Enum<T>> T readEnumValue(Class<T> par0) {
        return (T)par0.getEnumConstants()[this.readVarIntFromBuffer()];
    }

    public void writeEnumValue(Enum<?> par0) {
        this.writeVarIntToBuffer(par0.ordinal());
    }

    public int readVarIntFromBuffer() {
        int var1 = 0;
        int var2 = 0;

        byte var3;
        do {
            var3 = this.readByte();
            var1 |= (var3 & 127) << var2++ * 7;
            if (var2 > 5) {
                throw new RuntimeException("VarInt too big");
            }
        } while ((var3 & 128) == 128);

        return var1;
    }

    public long readVarLong() {
        long var1 = 0L;
        int var3 = 0;

        byte var4;
        do {
            var4 = this.readByte();
            var1 |= (long)(var4 & 127) << var3++ * 7;
            if (var3 > 10) {
                throw new RuntimeException("VarLong too big");
            }
        } while ((var4 & 128) == 128);

        return var1;
    }

    public void writeUuid(UUID par0) {
        this.writeLong(par0.getMostSignificantBits());
        this.writeLong(par0.getLeastSignificantBits());
    }

    public UUID readUuid() {
        return new UUID(this.readLong(), this.readLong());
    }

    public void writeVarIntToBuffer(int par0) {
        while ((par0 & -128) != 0) {
            this.writeByte(par0 & 127 | 128);
            par0 >>>= 7;
        }

        this.writeByte(par0);
    }

    public void writeVarLong(long par0) {
        while ((par0 & -128L) != 0L) {
            this.writeByte((int)(par0 & 127L) | 128);
            par0 >>>= 7;
        }

        this.writeByte((int)par0);
    }

    public void writeNBTTagCompoundToBuffer(NBTTagCompound par0) {
        if (par0 == null) {
            this.writeByte(0);
        } else {
            try {
                CompressedStreamTools.write(par0, new ByteBufOutputStream(this));
            } catch (IOException var3) {
                throw new EncoderException(var3);
            }
        }
    }

    public NBTTagCompound readNBTTagCompoundFromBuffer() throws IOException {
        int var1 = this.readerIndex();
        byte var2 = this.readByte();
        if (var2 == 0) {
            return null;
        }

        this.readerIndex(var1);
        return CompressedStreamTools.read(new ByteBufInputStream(this), new NBTSizeTracker(2097152L));
    }

    public void writeItemStackToBuffer(ItemStack par0) {
        if (par0 == null) {
            this.writeShort(-1);
        } else {
            this.writeShort(Item.getIdFromItem(par0.getItem()));
            this.writeByte(par0.stackSize);
            this.writeShort(par0.getMetadata());
            NBTTagCompound var2 = null;
            if (par0.getItem().isDamageable() || par0.getItem().getShareTag()) {
                var2 = par0.getTagCompound();
            }

            this.writeNBTTagCompoundToBuffer(var2);
        }
    }

    public ItemStack readItemStackFromBuffer() throws IOException {
        ItemStack var1 = null;
        short var2 = this.readShort();
        if (var2 >= 0) {
            byte var3 = this.readByte();
            short var4 = this.readShort();
            var1 = new ItemStack(Item.getItemById(var2), var3, var4);
            var1.setTagCompound(this.readNBTTagCompoundFromBuffer());
        }

        return var1;
    }

    public String readStringFromBuffer(int par0) {
        int var2 = this.readVarIntFromBuffer();
        if (var2 > par0 * 4) {
            throw new DecoderException(
                "The received encoded string buffer length is longer than maximum allowed ("
                    + var2
                    + " > "
                    + par0 * 4
                    + ")"
            );
        } else if (var2 < 0) {
            throw new DecoderException("The received encoded string buffer length is less than zero! Weird string!");
        } else {
            byte[] var3 = new byte[var2];
            this.readBytes(var3);
            String var4 = new String(var3, Charsets.UTF_8);
            if (var4.length() > par0) {
                throw new DecoderException(
                    "The received string length is longer than maximum allowed (" + var2 + " > " + par0 + ")"
                );
            } else {
                return var4;
            }
        }
    }

    public PacketBuffer writeString(String par0) {
        byte[] var2 = par0.getBytes(Charsets.UTF_8);
        if (var2.length > 32767) {
            throw new EncoderException("String too big (was " + par0.length() + " bytes encoded, max " + 32767 + ")");
        }

        this.writeVarIntToBuffer(var2.length);
        this.writeBytes(var2);
        return this;
    }

    public int capacity() {
        return this.buf.capacity();
    }

    public ByteBuf capacity(int par0) {
        return this.buf.capacity(par0);
    }

    public int maxCapacity() {
        return this.buf.maxCapacity();
    }

    public ByteBufAllocator alloc() {
        return this.buf.alloc();
    }

    public ByteOrder order() {
        return this.buf.order();
    }

    public ByteBuf order(ByteOrder par0) {
        return this.buf.order(par0);
    }

    public ByteBuf unwrap() {
        return this.buf.unwrap();
    }

    public boolean isDirect() {
        return this.buf.isDirect();
    }

    public boolean isReadOnly() {
        return this.buf.isReadOnly();
    }

    public ByteBuf asReadOnly() {
        return this.buf.asReadOnly();
    }

    public int readerIndex() {
        return this.buf.readerIndex();
    }

    public ByteBuf readerIndex(int par0) {
        return this.buf.readerIndex(par0);
    }

    public int writerIndex() {
        return this.buf.writerIndex();
    }

    public ByteBuf writerIndex(int par0) {
        return this.buf.writerIndex(par0);
    }

    public ByteBuf setIndex(int par0, int par1) {
        return this.buf.setIndex(par0, par1);
    }

    public int readableBytes() {
        return this.buf.readableBytes();
    }

    public int writableBytes() {
        return this.buf.writableBytes();
    }

    public int maxWritableBytes() {
        return this.buf.maxWritableBytes();
    }

    public boolean isReadable() {
        return this.buf.isReadable();
    }

    public boolean isReadable(int par0) {
        return this.buf.isReadable(par0);
    }

    public boolean isWritable() {
        return this.buf.isWritable();
    }

    public boolean isWritable(int par0) {
        return this.buf.isWritable(par0);
    }

    public ByteBuf clear() {
        return this.buf.clear();
    }

    public ByteBuf markReaderIndex() {
        return this.buf.markReaderIndex();
    }

    public ByteBuf resetReaderIndex() {
        return this.buf.resetReaderIndex();
    }

    public ByteBuf markWriterIndex() {
        return this.buf.markWriterIndex();
    }

    public ByteBuf resetWriterIndex() {
        return this.buf.resetWriterIndex();
    }

    public ByteBuf discardReadBytes() {
        return this.buf.discardReadBytes();
    }

    public ByteBuf discardSomeReadBytes() {
        return this.buf.discardSomeReadBytes();
    }

    public ByteBuf ensureWritable(int par0) {
        return this.buf.ensureWritable(par0);
    }

    public int ensureWritable(int par0, boolean par1) {
        return this.buf.ensureWritable(par0, par1);
    }

    public boolean getBoolean(int par0) {
        return this.buf.getBoolean(par0);
    }

    public byte getByte(int par0) {
        return this.buf.getByte(par0);
    }

    public short getUnsignedByte(int par0) {
        return this.buf.getUnsignedByte(par0);
    }

    public short getShort(int par0) {
        return this.buf.getShort(par0);
    }

    public short getShortLE(int par0) {
        return this.buf.getShortLE(par0);
    }

    public int getUnsignedShort(int par0) {
        return this.buf.getUnsignedShort(par0);
    }

    public int getUnsignedShortLE(int par0) {
        return this.buf.getUnsignedShortLE(par0);
    }

    public int getMedium(int par0) {
        return this.buf.getMedium(par0);
    }

    public int getMediumLE(int par0) {
        return this.buf.getMediumLE(par0);
    }

    public int getUnsignedMedium(int par0) {
        return this.buf.getUnsignedMedium(par0);
    }

    public int getUnsignedMediumLE(int par0) {
        return this.buf.getUnsignedMediumLE(par0);
    }

    public int getInt(int par0) {
        return this.buf.getInt(par0);
    }

    public int getIntLE(int par0) {
        return this.buf.getIntLE(par0);
    }

    public long getUnsignedInt(int par0) {
        return this.buf.getUnsignedInt(par0);
    }

    public long getUnsignedIntLE(int par0) {
        return this.buf.getUnsignedIntLE(par0);
    }

    public long getLong(int par0) {
        return this.buf.getLong(par0);
    }

    public long getLongLE(int par0) {
        return this.buf.getLongLE(par0);
    }

    public char getChar(int par0) {
        return this.buf.getChar(par0);
    }

    public float getFloat(int par0) {
        return this.buf.getFloat(par0);
    }

    public double getDouble(int par0) {
        return this.buf.getDouble(par0);
    }

    public ByteBuf getBytes(int par0, ByteBuf par1) {
        return this.buf.getBytes(par0, par1);
    }

    public ByteBuf getBytes(int par0, ByteBuf par1, int par2) {
        return this.buf.getBytes(par0, par1, par2);
    }

    public ByteBuf getBytes(int par0, ByteBuf par1, int par2, int par3) {
        return this.buf.getBytes(par0, par1, par2, par3);
    }

    public ByteBuf getBytes(int par0, byte[] par1) {
        return this.buf.getBytes(par0, par1);
    }

    public ByteBuf getBytes(int par0, byte[] par1, int par2, int par3) {
        return this.buf.getBytes(par0, par1, par2, par3);
    }

    public ByteBuf getBytes(int par0, ByteBuffer par1) {
        return this.buf.getBytes(par0, par1);
    }

    public ByteBuf getBytes(int par0, OutputStream par1, int par2) throws IOException {
        return this.buf.getBytes(par0, par1, par2);
    }

    public int getBytes(int par0, GatheringByteChannel par1, int par2) throws IOException {
        return this.buf.getBytes(par0, par1, par2);
    }

    public int getBytes(int par0, FileChannel par1, long par2, int par3) throws IOException {
        return this.buf.getBytes(par0, par1, par2, par3);
    }

    public CharSequence getCharSequence(int par0, int par1, Charset par2) {
        return this.buf.getCharSequence(par0, par1, par2);
    }

    public ByteBuf setBoolean(int par0, boolean par1) {
        return this.buf.setBoolean(par0, par1);
    }

    public ByteBuf setByte(int par0, int par1) {
        return this.buf.setByte(par0, par1);
    }

    public ByteBuf setShort(int par0, int par1) {
        return this.buf.setShort(par0, par1);
    }

    public ByteBuf setShortLE(int par0, int par1) {
        return this.buf.setShortLE(par0, par1);
    }

    public ByteBuf setMedium(int par0, int par1) {
        return this.buf.setMedium(par0, par1);
    }

    public ByteBuf setMediumLE(int par0, int par1) {
        return this.buf.setMediumLE(par0, par1);
    }

    public ByteBuf setInt(int par0, int par1) {
        return this.buf.setInt(par0, par1);
    }

    public ByteBuf setIntLE(int par0, int par1) {
        return this.buf.setIntLE(par0, par1);
    }

    public ByteBuf setLong(int par0, long par1) {
        return this.buf.setLong(par0, par1);
    }

    public ByteBuf setLongLE(int par0, long par1) {
        return this.buf.setLongLE(par0, par1);
    }

    public ByteBuf setChar(int par0, int par1) {
        return this.buf.setChar(par0, par1);
    }

    public ByteBuf setFloat(int par0, float par1) {
        return this.buf.setFloat(par0, par1);
    }

    public ByteBuf setDouble(int par0, double par1) {
        return this.buf.setDouble(par0, par1);
    }

    public ByteBuf setBytes(int par0, ByteBuf par1) {
        return this.buf.setBytes(par0, par1);
    }

    public ByteBuf setBytes(int par0, ByteBuf par1, int par2) {
        return this.buf.setBytes(par0, par1, par2);
    }

    public ByteBuf setBytes(int par0, ByteBuf par1, int par2, int par3) {
        return this.buf.setBytes(par0, par1, par2, par3);
    }

    public ByteBuf setBytes(int par0, byte[] par1) {
        return this.buf.setBytes(par0, par1);
    }

    public ByteBuf setBytes(int par0, byte[] par1, int par2, int par3) {
        return this.buf.setBytes(par0, par1, par2, par3);
    }

    public ByteBuf setBytes(int par0, ByteBuffer par1) {
        return this.buf.setBytes(par0, par1);
    }

    public int setBytes(int par0, InputStream par1, int par2) throws IOException {
        return this.buf.setBytes(par0, par1, par2);
    }

    public int setBytes(int par0, ScatteringByteChannel par1, int par2) throws IOException {
        return this.buf.setBytes(par0, par1, par2);
    }

    public int setBytes(int par0, FileChannel par1, long par2, int par3) throws IOException {
        return this.buf.setBytes(par0, par1, par2, par3);
    }

    public ByteBuf setZero(int par0, int par1) {
        return this.buf.setZero(par0, par1);
    }

    public int setCharSequence(int par0, CharSequence par1, Charset par2) {
        return this.buf.setCharSequence(par0, par1, par2);
    }

    public boolean readBoolean() {
        return this.buf.readBoolean();
    }

    public byte readByte() {
        return this.buf.readByte();
    }

    public short readUnsignedByte() {
        return this.buf.readUnsignedByte();
    }

    public short readShort() {
        return this.buf.readShort();
    }

    public short readShortLE() {
        return this.buf.readShortLE();
    }

    public int readUnsignedShort() {
        return this.buf.readUnsignedShort();
    }

    public int readUnsignedShortLE() {
        return this.buf.readUnsignedShortLE();
    }

    public int readMedium() {
        return this.buf.readMedium();
    }

    public int readMediumLE() {
        return this.buf.readMediumLE();
    }

    public int readUnsignedMedium() {
        return this.buf.readUnsignedMedium();
    }

    public int readUnsignedMediumLE() {
        return this.buf.readUnsignedMediumLE();
    }

    public int readInt() {
        return this.buf.readInt();
    }

    public int readIntLE() {
        return this.buf.readIntLE();
    }

    public long readUnsignedInt() {
        return this.buf.readUnsignedInt();
    }

    public long readUnsignedIntLE() {
        return this.buf.readUnsignedIntLE();
    }

    public long readLong() {
        return this.buf.readLong();
    }

    public long readLongLE() {
        return this.buf.readLongLE();
    }

    public char readChar() {
        return this.buf.readChar();
    }

    public float readFloat() {
        return this.buf.readFloat();
    }

    public double readDouble() {
        return this.buf.readDouble();
    }

    public ByteBuf readBytes(int par0) {
        return this.buf.readBytes(par0);
    }

    public ByteBuf readSlice(int par0) {
        return this.buf.readSlice(par0);
    }

    public ByteBuf readRetainedSlice(int par0) {
        return this.buf.readRetainedSlice(par0);
    }

    public ByteBuf readBytes(ByteBuf par0) {
        return this.buf.readBytes(par0);
    }

    public ByteBuf readBytes(ByteBuf par0, int par1) {
        return this.buf.readBytes(par0, par1);
    }

    public ByteBuf readBytes(ByteBuf par0, int par1, int par2) {
        return this.buf.readBytes(par0, par1, par2);
    }

    public ByteBuf readBytes(byte[] par0) {
        return this.buf.readBytes(par0);
    }

    public ByteBuf readBytes(byte[] par0, int par1, int par2) {
        return this.buf.readBytes(par0, par1, par2);
    }

    public ByteBuf readBytes(ByteBuffer par0) {
        return this.buf.readBytes(par0);
    }

    public ByteBuf readBytes(OutputStream par0, int par1) throws IOException {
        return this.buf.readBytes(par0, par1);
    }

    public int readBytes(GatheringByteChannel par0, int par1) throws IOException {
        return this.buf.readBytes(par0, par1);
    }

    public CharSequence readCharSequence(int par0, Charset par1) {
        return this.buf.readCharSequence(par0, par1);
    }

    public int readBytes(FileChannel par0, long par1, int par2) throws IOException {
        return this.buf.readBytes(par0, par1, par2);
    }

    public ByteBuf skipBytes(int par0) {
        return this.buf.skipBytes(par0);
    }

    public ByteBuf writeBoolean(boolean par0) {
        return this.buf.writeBoolean(par0);
    }

    public ByteBuf writeByte(int par0) {
        return this.buf.writeByte(par0);
    }

    public ByteBuf writeShort(int par0) {
        return this.buf.writeShort(par0);
    }

    public ByteBuf writeShortLE(int par0) {
        return this.buf.writeShortLE(par0);
    }

    public ByteBuf writeMedium(int par0) {
        return this.buf.writeMedium(par0);
    }

    public ByteBuf writeMediumLE(int par0) {
        return this.buf.writeMediumLE(par0);
    }

    public ByteBuf writeInt(int par0) {
        return this.buf.writeInt(par0);
    }

    public ByteBuf writeIntLE(int par0) {
        return this.buf.writeIntLE(par0);
    }

    public ByteBuf writeLong(long par0) {
        return this.buf.writeLong(par0);
    }

    public ByteBuf writeLongLE(long par0) {
        return this.buf.writeLongLE(par0);
    }

    public ByteBuf writeChar(int par0) {
        return this.buf.writeChar(par0);
    }

    public ByteBuf writeFloat(float par0) {
        return this.buf.writeFloat(par0);
    }

    public ByteBuf writeDouble(double par0) {
        return this.buf.writeDouble(par0);
    }

    public ByteBuf writeBytes(ByteBuf par0) {
        return this.buf.writeBytes(par0);
    }

    public ByteBuf writeBytes(ByteBuf par0, int par1) {
        return this.buf.writeBytes(par0, par1);
    }

    public ByteBuf writeBytes(ByteBuf par0, int par1, int par2) {
        return this.buf.writeBytes(par0, par1, par2);
    }

    public ByteBuf writeBytes(byte[] par0) {
        return this.buf.writeBytes(par0);
    }

    public ByteBuf writeBytes(byte[] par0, int par1, int par2) {
        return this.buf.writeBytes(par0, par1, par2);
    }

    public ByteBuf writeBytes(ByteBuffer par0) {
        return this.buf.writeBytes(par0);
    }

    public int writeBytes(InputStream par0, int par1) throws IOException {
        return this.buf.writeBytes(par0, par1);
    }

    public int writeBytes(ScatteringByteChannel par0, int par1) throws IOException {
        return this.buf.writeBytes(par0, par1);
    }

    public int writeBytes(FileChannel par0, long par1, int par2) throws IOException {
        return this.buf.writeBytes(par0, par1, par2);
    }

    public ByteBuf writeZero(int par0) {
        return this.buf.writeZero(par0);
    }

    public int writeCharSequence(CharSequence par0, Charset par1) {
        return this.buf.writeCharSequence(par0, par1);
    }

    public int indexOf(int par0, int par1, byte par2) {
        return this.buf.indexOf(par0, par1, par2);
    }

    public int bytesBefore(byte par0) {
        return this.buf.bytesBefore(par0);
    }

    public int bytesBefore(int par0, byte par1) {
        return this.buf.bytesBefore(par0, par1);
    }

    public int bytesBefore(int par0, int par1, byte par2) {
        return this.buf.bytesBefore(par0, par1, par2);
    }

    public int forEachByte(ByteProcessor par0) {
        return this.buf.forEachByte(par0);
    }

    public int forEachByte(int par0, int par1, ByteProcessor par2) {
        return this.buf.forEachByte(par0, par1, par2);
    }

    public int forEachByteDesc(ByteProcessor par0) {
        return this.buf.forEachByteDesc(par0);
    }

    public int forEachByteDesc(int par0, int par1, ByteProcessor par2) {
        return this.buf.forEachByteDesc(par0, par1, par2);
    }

    public int forEachByte(ByteBufProcessor par0) {
        return this.buf.forEachByte(par0);
    }

    public int forEachByte(int par0, int par1, ByteBufProcessor par2) {
        return this.buf.forEachByte(par0, par1, par2);
    }

    public int forEachByteDesc(ByteBufProcessor par0) {
        return this.buf.forEachByteDesc(par0);
    }

    public int forEachByteDesc(int par0, int par1, ByteBufProcessor par2) {
        return this.buf.forEachByteDesc(par0, par1, par2);
    }

    public ByteBuf copy() {
        return this.buf.copy();
    }

    public ByteBuf copy(int par0, int par1) {
        return this.buf.copy(par0, par1);
    }

    public ByteBuf slice() {
        return this.buf.slice();
    }

    public ByteBuf retainedSlice() {
        return this.buf.retainedSlice();
    }

    public ByteBuf slice(int par0, int par1) {
        return this.buf.slice(par0, par1);
    }

    public ByteBuf retainedSlice(int par0, int par1) {
        return this.buf.retainedSlice(par0, par1);
    }

    public ByteBuf duplicate() {
        return this.buf.duplicate();
    }

    public ByteBuf retainedDuplicate() {
        return this.buf.retainedDuplicate();
    }

    public int nioBufferCount() {
        return this.buf.nioBufferCount();
    }

    public ByteBuffer nioBuffer() {
        return this.buf.nioBuffer();
    }

    public ByteBuffer nioBuffer(int par0, int par1) {
        return this.buf.nioBuffer(par0, par1);
    }

    public ByteBuffer internalNioBuffer(int par0, int par1) {
        return this.buf.internalNioBuffer(par0, par1);
    }

    public ByteBuffer[] nioBuffers() {
        return this.buf.nioBuffers();
    }

    public ByteBuffer[] nioBuffers(int par0, int par1) {
        return this.buf.nioBuffers(par0, par1);
    }

    public boolean hasArray() {
        return this.buf.hasArray();
    }

    public byte[] array() {
        return this.buf.array();
    }

    public int arrayOffset() {
        return this.buf.arrayOffset();
    }

    public boolean hasMemoryAddress() {
        return this.buf.hasMemoryAddress();
    }

    public long memoryAddress() {
        return this.buf.memoryAddress();
    }

    public String toString(Charset par0) {
        return this.buf.toString(par0);
    }

    public String toString(int par0, int par1, Charset par2) {
        return this.buf.toString(par0, par1, par2);
    }

    public int hashCode() {
        return this.buf.hashCode();
    }

    public boolean equals(Object par0) {
        return this.buf.equals(par0);
    }

    public int compareTo(ByteBuf par0) {
        return this.buf.compareTo(par0);
    }

    public String toString() {
        return this.buf.toString();
    }

    public ByteBuf retain(int par0) {
        return this.buf.retain(par0);
    }

    public ByteBuf retain() {
        return this.buf.retain();
    }

    public ByteBuf touch() {
        return this.buf.touch();
    }

    public ByteBuf touch(Object par0) {
        return this.buf.touch(par0);
    }

    public int refCnt() {
        return this.buf.refCnt();
    }

    public boolean release() {
        return this.buf.release();
    }

    public boolean release(int par0) {
        return this.buf.release(par0);
    }
}
