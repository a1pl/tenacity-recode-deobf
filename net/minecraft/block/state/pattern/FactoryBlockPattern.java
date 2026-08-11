package net.minecraft.block.state.pattern;

import com.google.common.base.Joiner;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.block.state.BlockWorldState;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;

public class FactoryBlockPattern {
    private static final Joiner COMMA_JOIN = Joiner.on(",");
    private final List<String[]> depth = Lists.newArrayList();
    private final Map<Character, Predicate<BlockWorldState>> symbolMap = Maps.newHashMap();
    private int aisleHeight;
    private int rowWidth;

    private FactoryBlockPattern() {
        this.symbolMap.put(' ', Predicates.alwaysTrue());
    }

    public FactoryBlockPattern aisle(String... par0) {
        if (!ArrayUtils.isEmpty(par0) && !StringUtils.isEmpty(par0[0])) {
            if (this.depth.isEmpty()) {
                this.aisleHeight = par0.length;
                this.rowWidth = par0[0].length();
            }

            if (par0.length != this.aisleHeight) {
                throw new IllegalArgumentException(
                    "Expected aisle with height of "
                        + this.aisleHeight
                        + ", but was given one with a height of "
                        + par0.length
                        + ")"
                );
            }

            for (String var5 : par0) {
                if (var5.length() != this.rowWidth) {
                    throw new IllegalArgumentException(
                        "Not all rows in the given aisle are the correct width (expected "
                            + this.rowWidth
                            + ", found one with "
                            + var5.length()
                            + ")"
                    );
                }

                for (char var9 : var5.toCharArray()) {
                    if (!this.symbolMap.containsKey(var9)) {
                        this.symbolMap.put(var9, (Predicate<BlockWorldState>)null);
                    }
                }
            }

            this.depth.add(par0);
            return this;
        } else {
            throw new IllegalArgumentException("Empty pattern for aisle");
        }
    }

    public static FactoryBlockPattern start() {
        return new FactoryBlockPattern();
    }

    public FactoryBlockPattern where(char par0, Predicate<BlockWorldState> par1) {
        this.symbolMap.put(par0, par1);
        return this;
    }

    public BlockPattern build() {
        return new BlockPattern(this.makePredicateArray());
    }

    private Predicate<BlockWorldState>[][][] makePredicateArray() {
        this.checkMissingPredicates();
        Predicate[][][] var1 = (Predicate[][][])Array.newInstance(
            Predicate.class, this.depth.size(), this.aisleHeight, this.rowWidth
        );

        for (int var2 = 0; var2 < this.depth.size(); var2++) {
            for (int var3 = 0; var3 < this.aisleHeight; var3++) {
                for (int var4 = 0; var4 < this.rowWidth; var4++) {
                    var1[var2][var3][var4] = this.symbolMap.get(this.depth.get(var2)[var3].charAt(var4));
                }
            }
        }

        return var1;
    }

    private void checkMissingPredicates() {
        ArrayList var1 = Lists.newArrayList();

        for (Entry var3 : this.symbolMap.entrySet()) {
            if (var3.getValue() == null) {
                var1.add(var3.getKey());
            }
        }

        if (!var1.isEmpty()) {
            throw new IllegalStateException("Predicates for character(s) " + COMMA_JOIN.join(var1) + " are missing");
        }
    }
}
