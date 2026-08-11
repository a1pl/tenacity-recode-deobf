package net.minecraft.client.renderer.chunk;

import dev.tenacity.module.impl.render.XRay;
import java.util.ArrayDeque;
import java.util.BitSet;
import java.util.EnumSet;
import java.util.Set;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IntegerCache;

public class VisGraph {
    private static final int field_178616_a = (int)Math.pow(16.0, 0.0);
    private static final int field_178614_b = (int)Math.pow(16.0, 1.0);
    private static final int field_178615_c = (int)Math.pow(16.0, 2.0);
    private final BitSet field_178612_d = new BitSet(4096);
    private static final int[] field_178613_e = new int[1352];
    private int field_178611_f = 4096;

    public void func_178606_a(BlockPos par0) {
        if (!XRay.enabled) {
            this.field_178612_d.set(getIndex(par0), true);
            this.field_178611_f--;
        }
    }

    private static int getIndex(BlockPos par0) {
        return getIndex(par0.getX() & 15, par0.getY() & 15, par0.getZ() & 15);
    }

    private static int getIndex(int par0, int par1, int par2) {
        return par0 << 0 | par1 << 8 | par2 << 4;
    }

    public SetVisibility computeVisibility() {
        SetVisibility var1 = new SetVisibility();
        if (XRay.enabled) {
            var1.setAllVisible(true);
        } else if (4096 - this.field_178611_f < 256) {
            var1.setAllVisible(true);
        } else if (this.field_178611_f == 0) {
            var1.setAllVisible(false);
        } else {
            for (int var5 : field_178613_e) {
                if (!this.field_178612_d.get(var5)) {
                    var1.setManyVisible(this.func_178604_a(var5));
                }
            }
        }

        return var1;
    }

    public Set<EnumFacing> func_178609_b(BlockPos par0) {
        return this.func_178604_a(getIndex(par0));
    }

    private Set<EnumFacing> func_178604_a(int par0) {
        EnumSet var2 = EnumSet.noneOf(EnumFacing.class);
        ArrayDeque var3 = new ArrayDeque(384);
        var3.add(IntegerCache.getInteger(par0));
        this.field_178612_d.set(par0, true);

        while (!var3.isEmpty()) {
            int var4 = (Integer)var3.poll();
            this.func_178610_a(var4, var2);

            for (EnumFacing var8 : EnumFacing.VALUES) {
                int var9 = this.func_178603_a(var4, var8);
                if (var9 >= 0 && !this.field_178612_d.get(var9)) {
                    this.field_178612_d.set(var9, true);
                    var3.add(IntegerCache.getInteger(var9));
                }
            }
        }

        return var2;
    }

    private void func_178610_a(int par0, Set<EnumFacing> par1) {
        int var3 = par0 >> 0 & 15;
        if (var3 == 0) {
            par1.add(EnumFacing.WEST);
        } else if (var3 == 15) {
            par1.add(EnumFacing.EAST);
        }

        int var4 = par0 >> 8 & 15;
        if (var4 == 0) {
            par1.add(EnumFacing.DOWN);
        } else if (var4 == 15) {
            par1.add(EnumFacing.UP);
        }

        int var5 = par0 >> 4 & 15;
        if (var5 == 0) {
            par1.add(EnumFacing.NORTH);
        } else if (var5 == 15) {
            par1.add(EnumFacing.SOUTH);
        }
    }

    private int func_178603_a(int par0, EnumFacing par1) {
        switch (par1) {
            case DOWN:
                if ((par0 >> 8 & 15) == 0) {
                    return -1;
                }

                return par0 - field_178615_c;
            case UP:
                if ((par0 >> 8 & 15) == 15) {
                    return -1;
                }

                return par0 + field_178615_c;
            case NORTH:
                if ((par0 >> 4 & 15) == 0) {
                    return -1;
                }

                return par0 - field_178614_b;
            case SOUTH:
                if ((par0 >> 4 & 15) == 15) {
                    return -1;
                }

                return par0 + field_178614_b;
            case WEST:
                if ((par0 >> 0 & 15) == 0) {
                    return -1;
                }

                return par0 - field_178616_a;
            case EAST:
                if ((par0 >> 0 & 15) == 15) {
                    return -1;
                }

                return par0 + field_178616_a;
            default:
                return -1;
        }
    }

    static {
        int var0 = 0;

        for (int var1 = 0; var1 < 16; var1++) {
            for (int var2 = 0; var2 < 16; var2++) {
                for (int var3 = 0; var3 < 16; var3++) {
                    if (var1 == 0 || var1 == 15 || var2 == 0 || var2 == 15 || var3 == 0 || var3 == 15) {
                        field_178613_e[var0++] = getIndex(var1, var2, var3);
                    }
                }
            }
        }
    }
}
