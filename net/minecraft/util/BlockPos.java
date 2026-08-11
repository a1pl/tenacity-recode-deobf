package net.minecraft.util;

import com.google.common.collect.AbstractIterator;
import java.util.Iterator;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;

public class BlockPos extends Vec3i {
    public static final BlockPos ORIGIN = new BlockPos(0, 0, 0);
    public static final BlockPos NEGATIVE = new BlockPos(-1, -1, -1);
    private static final int NUM_X_BITS = 1 + MathHelper.calculateLogBaseTwo(MathHelper.roundUpToPowerOfTwo(30000000));
    private static final int NUM_Z_BITS = NUM_X_BITS;
    private static final int NUM_Y_BITS = 64 - NUM_X_BITS - NUM_Z_BITS;
    private static final int Y_SHIFT = NUM_Z_BITS;
    private static final int X_SHIFT = Y_SHIFT + NUM_Y_BITS;
    private static final long X_MASK = (1L << NUM_X_BITS) - 1L;
    private static final long Y_MASK = (1L << NUM_Y_BITS) - 1L;
    private static final long Z_MASK = (1L << NUM_Z_BITS) - 1L;

    public BlockPos(int par0, int par1, int par2) {
        super(par0, par1, par2);
    }

    public BlockPos(double par0, double par1, double par2) {
        super(par0, par2, par2);
    }

    public BlockPos(Entity par0) {
        this(par0.posX, par0.posY, par0.posZ);
    }

    public BlockPos(Vec3 par0) {
        this(par0.xCoord, par0.yCoord, par0.zCoord);
    }

    public BlockPos(Vec3i par0) {
        this(par0.getX(), par0.getY(), par0.getZ());
    }

    public BlockPos add(double par0, double par1, double par2) {
        return par0 == 0.0 && par2 == 0.0 && par2 == 0.0
            ? this
            : new BlockPos(this.getX() + par0, this.getY() + par2, this.getZ() + par2);
    }

    public BlockPos add(int par0, int par1, int par2) {
        return par0 == 0 && par1 == 0 && par2 == 0
            ? this
            : new BlockPos(this.getX() + par0, this.getY() + par1, this.getZ() + par2);
    }

    public BlockPos add(Vec3i par0) {
        return par0.getX() == 0 && par0.getY() == 0 && par0.getZ() == 0
            ? this
            : new BlockPos(this.getX() + par0.getX(), this.getY() + par0.getY(), this.getZ() + par0.getZ());
    }

    public BlockPos subtract(Vec3i par0) {
        return par0.getX() == 0 && par0.getY() == 0 && par0.getZ() == 0
            ? this
            : new BlockPos(this.getX() - par0.getX(), this.getY() - par0.getY(), this.getZ() - par0.getZ());
    }

    public BlockPos up() {
        return new BlockPos(this.getX(), this.getY() + 1, this.getZ());
    }

    public BlockPos up(int par0) {
        return par0 == 0 ? this : new BlockPos(this.getX(), this.getY() + par0, this.getZ());
    }

    public BlockPos down() {
        return new BlockPos(this.getX(), this.getY() - 1, this.getZ());
    }

    public BlockPos down(int par0) {
        return par0 == 0 ? this : new BlockPos(this.getX(), this.getY() - par0, this.getZ());
    }

    public BlockPos north() {
        return new BlockPos(this.getX(), this.getY(), this.getZ() - 1);
    }

    public BlockPos north(int par0) {
        return par0 == 0 ? this : new BlockPos(this.getX(), this.getY(), this.getZ() - par0);
    }

    public BlockPos south() {
        return new BlockPos(this.getX(), this.getY(), this.getZ() + 1);
    }

    public BlockPos south(int par0) {
        return par0 == 0 ? this : new BlockPos(this.getX(), this.getY(), this.getZ() + par0);
    }

    public BlockPos west() {
        return new BlockPos(this.getX() - 1, this.getY(), this.getZ());
    }

    public BlockPos west(int par0) {
        return par0 == 0 ? this : new BlockPos(this.getX() - par0, this.getY(), this.getZ());
    }

    public BlockPos east() {
        return new BlockPos(this.getX() + 1, this.getY(), this.getZ());
    }

    public BlockPos east(int par0) {
        return par0 == 0 ? this : new BlockPos(this.getX() + par0, this.getY(), this.getZ());
    }

    public BlockPos offset(EnumFacing par0) {
        return new BlockPos(
            this.getX() + par0.getFrontOffsetX(),
            this.getY() + par0.getFrontOffsetY(),
            this.getZ() + par0.getFrontOffsetZ()
        );
    }

    public BlockPos offset(EnumFacing par0, int par1) {
        return par1 == 0
            ? this
            : new BlockPos(
                this.getX() + par0.getFrontOffsetX() * par1,
                this.getY() + par0.getFrontOffsetY() * par1,
                this.getZ() + par0.getFrontOffsetZ() * par1
            );
    }

    public BlockPos crossProduct(Vec3i par0) {
        return new BlockPos(
            this.getY() * par0.getZ() - this.getZ() * par0.getY(),
            this.getZ() * par0.getX() - this.getX() * par0.getZ(),
            this.getX() * par0.getY() - this.getY() * par0.getX()
        );
    }

    public long toLong() {
        return (this.getX() & X_MASK) << X_SHIFT | (this.getY() & Y_MASK) << Y_SHIFT | this.getZ() & Z_MASK;
    }

    public Block getBlock() {
        return Minecraft.getMinecraft().theWorld.getBlockState(this).getBlock();
    }

    public static BlockPos fromLong(long par0) {
        int var2 = (int)(par0 << 64 - X_SHIFT - NUM_X_BITS >> 64 - NUM_X_BITS);
        int var3 = (int)(par0 << 64 - Y_SHIFT - NUM_Y_BITS >> 64 - NUM_Y_BITS);
        int var4 = (int)(par0 << 64 - NUM_Z_BITS >> 64 - NUM_Z_BITS);
        return new BlockPos(var2, var3, var4);
    }

    public static Iterable<BlockPos> getAllInBox(BlockPos par0, BlockPos par1) {
        final BlockPos var2 = new BlockPos(
            Math.min(par0.getX(), par1.getX()), Math.min(par0.getY(), par1.getY()), Math.min(par0.getZ(), par1.getZ())
        );
        final BlockPos var3 = new BlockPos(
            Math.max(par0.getX(), par1.getX()), Math.max(par0.getY(), par1.getY()), Math.max(par0.getZ(), par1.getZ())
        );
        return new Iterable<BlockPos>() {
            @Override
            public Iterator<BlockPos> iterator() {
                return new AbstractIterator<BlockPos>() {
                    private BlockPos lastReturned = null;

                    protected BlockPos computeNext() {
                        if (this.lastReturned == null) {
                            this.lastReturned = var2;
                            return this.lastReturned;
                        }

                        if (this.lastReturned.equals(var3)) {
                            return (BlockPos)this.endOfData();
                        }

                        int var1 = this.lastReturned.getX();
                        int var2x = this.lastReturned.getY();
                        int var3x = this.lastReturned.getZ();
                        if (var1 < var3.getX()) {
                            var1++;
                        } else if (var2x < var3.getY()) {
                            var1 = var2.getX();
                            var2x++;
                        } else if (var3x < var3.getZ()) {
                            var1 = var2.getX();
                            var2x = var2.getY();
                            var3x++;
                        }

                        this.lastReturned = new BlockPos(var1, var2x, var3x);
                        return this.lastReturned;
                    }
                };
            }
        };
    }

    public static Iterable<BlockPos.MutableBlockPos> getAllInBoxMutable(BlockPos par0, BlockPos par1) {
        final BlockPos var2 = new BlockPos(
            Math.min(par0.getX(), par1.getX()), Math.min(par0.getY(), par1.getY()), Math.min(par0.getZ(), par1.getZ())
        );
        final BlockPos var3 = new BlockPos(
            Math.max(par0.getX(), par1.getX()), Math.max(par0.getY(), par1.getY()), Math.max(par0.getZ(), par1.getZ())
        );
        return new Iterable<BlockPos.MutableBlockPos>() {
            @Override
            public Iterator<BlockPos.MutableBlockPos> iterator() {
                return new AbstractIterator<BlockPos.MutableBlockPos>() {
                    private BlockPos.MutableBlockPos theBlockPos = null;

                    protected BlockPos.MutableBlockPos computeNext() {
                        if (this.theBlockPos == null) {
                            this.theBlockPos = new BlockPos.MutableBlockPos(var2.getX(), var2.getY(), var2.getZ());
                            return this.theBlockPos;
                        }

                        if (this.theBlockPos.equals(var3)) {
                            return (BlockPos.MutableBlockPos)this.endOfData();
                        }

                        int var1 = this.theBlockPos.getX();
                        int var2x = this.theBlockPos.getY();
                        int var3x = this.theBlockPos.getZ();
                        if (var1 < var3.getX()) {
                            var1++;
                        } else if (var2x < var3.getY()) {
                            var1 = var2.getX();
                            var2x++;
                        } else if (var3x < var3.getZ()) {
                            var1 = var2.getX();
                            var2x = var2.getY();
                            var3x++;
                        }

                        this.theBlockPos.x = var1;
                        this.theBlockPos.y = var2x;
                        this.theBlockPos.z = var3x;
                        return this.theBlockPos;
                    }
                };
            }
        };
    }

    public static final class MutableBlockPos extends BlockPos {
        private int x;
        private int y;
        private int z;

        public MutableBlockPos() {
            this(0, 0, 0);
        }

        public MutableBlockPos(int par0, int par1, int par2) {
            super(0, 0, 0);
            this.x = par0;
            this.y = par1;
            this.z = par2;
        }

        @Override
        public int getX() {
            return this.x;
        }

        @Override
        public int getY() {
            return this.y;
        }

        @Override
        public int getZ() {
            return this.z;
        }

        public BlockPos.MutableBlockPos set(int par0, int par1, int par2) {
            this.x = par0;
            this.y = par1;
            this.z = par2;
            return this;
        }
    }
}
