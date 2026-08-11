package net.optifine;

import com.google.common.collect.AbstractIterator;
import java.util.Iterator;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3i;

public class BlockPosM extends BlockPos {
    private int mx;
    private int my;
    private int mz;
    private int level;
    private BlockPosM[] facings;
    private boolean needsUpdate;

    public BlockPosM(int par0, int par1, int par2) {
        this(par0, par1, par2, 0);
    }

    public BlockPosM(double par0, double par1, double par2) {
        this(MathHelper.floor_double(par0), MathHelper.floor_double(par2), MathHelper.floor_double(par2));
    }

    public BlockPosM(int par0, int par1, int par2, int par3) {
        super(0, 0, 0);
        this.mx = par0;
        this.my = par1;
        this.mz = par2;
        this.level = par3;
    }

    @Override
    public int getX() {
        return this.mx;
    }

    @Override
    public int getY() {
        return this.my;
    }

    @Override
    public int getZ() {
        return this.mz;
    }

    public void setXyz(int par0, int par1, int par2) {
        this.mx = par0;
        this.my = par1;
        this.mz = par2;
        this.needsUpdate = true;
    }

    public void setXyz(double par0, double par1, double par2) {
        this.setXyz(MathHelper.floor_double(par0), MathHelper.floor_double(par2), MathHelper.floor_double(par2));
    }

    public BlockPosM set(Vec3i par0) {
        this.setXyz(par0.getX(), par0.getY(), par0.getZ());
        return this;
    }

    public BlockPosM set(int par0, int par1, int par2) {
        this.setXyz(par0, par1, par2);
        return this;
    }

    public BlockPos offsetMutable(EnumFacing par0) {
        return this.offset(par0);
    }

    @Override
    public BlockPos offset(EnumFacing par0) {
        if (this.level <= 0) {
            return super.offset(par0, 1);
        }

        if (this.facings == null) {
            this.facings = new BlockPosM[EnumFacing.VALUES.length];
        }

        if (this.needsUpdate) {
            this.update();
        }

        int var2 = par0.getIndex();
        BlockPosM var3 = this.facings[var2];
        if (var3 == null) {
            int var4 = this.mx + par0.getFrontOffsetX();
            int var5 = this.my + par0.getFrontOffsetY();
            int var6 = this.mz + par0.getFrontOffsetZ();
            var3 = new BlockPosM(var4, var5, var6, this.level - 1);
            this.facings[var2] = var3;
        }

        return var3;
    }

    @Override
    public BlockPos offset(EnumFacing par0, int par1) {
        return par1 == 1 ? this.offset(par0) : super.offset(par0, par1);
    }

    private void update() {
        for (int var1 = 0; var1 < 6; var1++) {
            BlockPosM var2 = this.facings[var1];
            if (var2 != null) {
                EnumFacing var3 = EnumFacing.VALUES[var1];
                int var4 = this.mx + var3.getFrontOffsetX();
                int var5 = this.my + var3.getFrontOffsetY();
                int var6 = this.mz + var3.getFrontOffsetZ();
                var2.setXyz(var4, var5, var6);
            }
        }

        this.needsUpdate = false;
    }

    public BlockPos toImmutable() {
        return new BlockPos(this.mx, this.my, this.mz);
    }

    public static Iterable getAllInBoxMutable(BlockPos par0, BlockPos par1) {
        final BlockPos var2 = new BlockPos(
            Math.min(par0.getX(), par1.getX()), Math.min(par0.getY(), par1.getY()), Math.min(par0.getZ(), par1.getZ())
        );
        final BlockPos var3 = new BlockPos(
            Math.max(par0.getX(), par1.getX()), Math.max(par0.getY(), par1.getY()), Math.max(par0.getZ(), par1.getZ())
        );
        return new Iterable() {
            @Override
            public Iterator iterator() {
                return new AbstractIterator() {
                    private BlockPosM theBlockPosM = null;

                    protected BlockPosM computeNext0() {
                        if (this.theBlockPosM == null) {
                            this.theBlockPosM = new BlockPosM(var2.getX(), var2.getY(), var2.getZ(), 3);
                            return this.theBlockPosM;
                        }

                        if (this.theBlockPosM.equals(var3)) {
                            return (BlockPosM)this.endOfData();
                        }

                        int var1 = this.theBlockPosM.getX();
                        int var2x = this.theBlockPosM.getY();
                        int var3x = this.theBlockPosM.getZ();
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

                        this.theBlockPosM.setXyz(var1, var2x, var3x);
                        return this.theBlockPosM;
                    }

                    protected Object computeNext() {
                        return this.computeNext0();
                    }
                };
            }
        };
    }
}
