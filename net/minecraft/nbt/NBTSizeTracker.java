package net.minecraft.nbt;

public class NBTSizeTracker {
    public static final NBTSizeTracker INFINITE = new NBTSizeTracker(0L) {
        @Override
        public void read(long par0) {
        }
    };
    private final long max;
    private long read;

    public NBTSizeTracker(long par0) {
        this.max = par0;
    }

    public void read(long par0) {
        this.read += par0 / 8L;
        if (this.read > this.max) {
            throw new RuntimeException(
                "Tried to read NBT tag that was too big; tried to allocate: "
                    + this.read
                    + "bytes where max allowed: "
                    + this.max
            );
        }
    }
}
