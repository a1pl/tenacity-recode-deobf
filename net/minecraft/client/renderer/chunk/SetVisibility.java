package net.minecraft.client.renderer.chunk;

import java.util.Set;
import net.minecraft.util.EnumFacing;

public class SetVisibility {
    private static final int COUNT_FACES = EnumFacing.values().length;
    private long bits;

    public void setManyVisible(Set<EnumFacing> par0) {
        for (EnumFacing var3 : par0) {
            for (EnumFacing var5 : par0) {
                this.setVisible(var3, var5, true);
            }
        }
    }

    public void setVisible(EnumFacing par0, EnumFacing par1, boolean par2) {
        this.setBit(par0.ordinal() + par1.ordinal() * COUNT_FACES, par2);
        this.setBit(par1.ordinal() + par0.ordinal() * COUNT_FACES, par2);
    }

    public void setAllVisible(boolean par0) {
        if (par0) {
            this.bits = -1L;
        } else {
            this.bits = 0L;
        }
    }

    public boolean isVisible(EnumFacing par0, EnumFacing par1) {
        return this.getBit(par0.ordinal() + par1.ordinal() * COUNT_FACES);
    }

    @Override
    public String toString() {
        StringBuilder var1 = new StringBuilder();
        var1.append(' ');

        for (EnumFacing var5 : EnumFacing.values()) {
            var1.append(' ').append(var5.toString().toUpperCase().charAt(0));
        }

        var1.append('\n');

        for (EnumFacing var14 : EnumFacing.values()) {
            var1.append(var14.toString().toUpperCase().charAt(0));

            for (EnumFacing var9 : EnumFacing.values()) {
                if (var14 == var9) {
                    var1.append("  ");
                } else {
                    boolean var10 = this.isVisible(var14, var9);
                    var1.append(' ').append((char)(var10 ? 'Y' : 'n'));
                }
            }

            var1.append('\n');
        }

        return var1.toString();
    }

    private boolean getBit(int par0) {
        return (this.bits & 1 << par0) != 0L;
    }

    private void setBit(int par0, boolean par1) {
        if (par1) {
            this.setBit(par0);
        } else {
            this.clearBit(par0);
        }
    }

    private void setBit(int par0) {
        this.bits |= 1 << par0;
    }

    private void clearBit(int par0) {
        this.bits &= ~(1 << par0);
    }
}
