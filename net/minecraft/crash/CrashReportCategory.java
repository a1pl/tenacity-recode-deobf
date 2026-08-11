package net.minecraft.crash;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockPos;

public class CrashReportCategory {
    private final String name;
    private final List<CrashReportCategory.Entry> children = Lists.newArrayList();
    private StackTraceElement[] stackTrace = new StackTraceElement[0];

    public CrashReportCategory(CrashReport par0, String par1) {
        this.name = par1;
    }

    public static String getCoordinateInfo(double par0, double par1, double par2) {
        return String.format(
            "%.2f,%.2f,%.2f - %s", par0, par2, par2, getCoordinateInfo(new BlockPos(par0, par2, par2))
        );
    }

    public static String getCoordinateInfo(BlockPos par0) {
        int var1 = par0.getX();
        int var2 = par0.getY();
        int var3 = par0.getZ();
        StringBuilder var4 = new StringBuilder();

        try {
            var4.append(String.format("World: (%d,%d,%d)", var1, var2, var3));
        } catch (Throwable var17) {
            var4.append("(Error finding world loc)");
        }

        var4.append(", ");

        try {
            int var5 = var1 >> 4;
            int var6 = var3 >> 4;
            int var7 = var1 & 15;
            int var8 = var2 >> 4;
            int var9 = var3 & 15;
            int var10 = var5 << 4;
            int var11 = var6 << 4;
            int var12 = (var5 + 1 << 4) - 1;
            int var13 = (var6 + 1 << 4) - 1;
            var4.append(
                String.format(
                    "Chunk: (at %d,%d,%d in %d,%d; contains blocks %d,0,%d to %d,255,%d)",
                    var7,
                    var8,
                    var9,
                    var5,
                    var6,
                    var10,
                    var11,
                    var12,
                    var13
                )
            );
        } catch (Throwable var16) {
            var4.append("(Error finding chunk loc)");
        }

        var4.append(", ");

        try {
            int var18 = var1 >> 9;
            int var19 = var3 >> 9;
            int var20 = var18 << 5;
            int var21 = var19 << 5;
            int var22 = (var18 + 1 << 5) - 1;
            int var23 = (var19 + 1 << 5) - 1;
            int var24 = var18 << 9;
            int var25 = var19 << 9;
            int var26 = (var18 + 1 << 9) - 1;
            int var14 = (var19 + 1 << 9) - 1;
            var4.append(
                String.format(
                    "Region: (%d,%d; contains chunks %d,%d to %d,%d, blocks %d,0,%d to %d,255,%d)",
                    var18,
                    var19,
                    var20,
                    var21,
                    var22,
                    var23,
                    var24,
                    var25,
                    var26,
                    var14
                )
            );
        } catch (Throwable var15) {
            var4.append("(Error finding world loc)");
        }

        return var4.toString();
    }

    public void addCrashSectionCallable(String par0, Callable<String> par1) {
        try {
            this.addCrashSection(par0, par1.call());
        } catch (Throwable var4) {
            this.addCrashSectionThrowable(par0, var4);
        }
    }

    public void addCrashSection(String par0, Object par1) {
        this.children.add(new CrashReportCategory.Entry(par0, par1));
    }

    public void addCrashSectionThrowable(String par0, Throwable par1) {
        this.addCrashSection(par0, par1);
    }

    public int getPrunedStackTrace(int par0) {
        StackTraceElement[] var2 = Thread.currentThread().getStackTrace();
        if (var2.length <= 0) {
            return 0;
        }

        this.stackTrace = new StackTraceElement[var2.length - 3 - par0];
        System.arraycopy(var2, 3 + par0, this.stackTrace, 0, this.stackTrace.length);
        return this.stackTrace.length;
    }

    public boolean firstTwoElementsOfStackTraceMatch(StackTraceElement par0, StackTraceElement par1) {
        if (this.stackTrace.length != 0 && par0 != null) {
            StackTraceElement var3 = this.stackTrace[0];
            if (var3.isNativeMethod() == par0.isNativeMethod()
                && var3.getClassName().equals(par0.getClassName())
                && Objects.equals(var3.getFileName(), par0.getFileName())
                && var3.getMethodName().equals(par0.getMethodName())) {
                if (par1 == null == this.stackTrace.length > 1) {
                    return false;
                }

                if (par1 != null && !this.stackTrace[1].equals(par1)) {
                    return false;
                }

                this.stackTrace[0] = par0;
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    public void trimStackTraceEntriesFromBottom(int par0) {
        StackTraceElement[] var2 = new StackTraceElement[this.stackTrace.length - par0];
        System.arraycopy(this.stackTrace, 0, var2, 0, var2.length);
        this.stackTrace = var2;
    }

    public void appendToStringBuilder(StringBuilder par0) {
        par0.append("-- ").append(this.name).append(" --\n");
        par0.append("Details:");

        for (CrashReportCategory.Entry var3 : this.children) {
            par0.append("\n\t");
            par0.append(var3.getKey());
            par0.append(": ");
            par0.append(var3.getValue());
        }

        if (this.stackTrace != null && this.stackTrace.length > 0) {
            par0.append("\nStacktrace:");

            for (StackTraceElement var5 : this.stackTrace) {
                par0.append("\n\tat ");
                par0.append(var5.toString());
            }
        }
    }

    public StackTraceElement[] getStackTrace() {
        return this.stackTrace;
    }

    public static void addBlockInfo(CrashReportCategory par0, BlockPos par1, Block par2, int par3) {
        int var4 = Block.getIdFromBlock(par2);
        par0.addCrashSectionCallable(
            "Block type",
            () -> {
                try {
                    return String.format(
                        "ID #%d (%s // %s)", var4, par2.getUnlocalizedName(), par2.getClass().getCanonicalName()
                    );
                } catch (Throwable var3) {
                    return "ID #" + var4;
                }
            }
        );
        par0.addCrashSectionCallable("Block data value", () -> {
            if (par3 < 0) {
                return "Unknown? (Got " + par3 + ")";
            }

            String var1 = String.format("%4s", Integer.toBinaryString(par3)).replace(" ", "0");
            return String.format("%1$d / 0x%1$X / 0b%2$s", par3, var1);
        });
        par0.addCrashSectionCallable("Block location", () -> getCoordinateInfo(par1));
    }

    public static void addBlockInfo(CrashReportCategory par0, BlockPos par1, IBlockState par2) {
        par0.addCrashSectionCallable("Block", par2::toString);
        par0.addCrashSectionCallable("Block location", () -> getCoordinateInfo(par1));
    }

    static class Entry {
        private final String key;
        private final String value;

        public Entry(String par0, Object par1) {
            this.key = par0;
            if (par1 == null) {
                this.value = "~~NULL~~";
            } else if (par1 instanceof Throwable) {
                Throwable var3 = (Throwable)par1;
                this.value = "~~ERROR~~ " + var3.getClass().getSimpleName() + ": " + var3.getMessage();
            } else {
                this.value = par1.toString();
            }
        }

        public String getKey() {
            return this.key;
        }

        public String getValue() {
            return this.value;
        }
    }
}
