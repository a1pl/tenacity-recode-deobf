package net.minecraft.util;

import java.util.Collection;
import java.util.Random;

public class WeightedRandom {
    public static int getTotalWeight(Collection<? extends WeightedRandom.Item> par0) {
        int var1 = 0;

        for (WeightedRandom.Item var3 : par0) {
            var1 += var3.itemWeight;
        }

        return var1;
    }

    public static <T extends WeightedRandom.Item> T getRandomItem(Random par0, Collection<T> par1, int par2) {
        if (par2 <= 0) {
            throw new IllegalArgumentException();
        }

        int var3 = par0.nextInt(par2);
        return getRandomItem(par1, var3);
    }

    public static <T extends WeightedRandom.Item> T getRandomItem(Collection<T> par0, int par1) {
        for (WeightedRandom.Item var3 : par0) {
            par1 -= var3.itemWeight;
            if (par1 < 0) {
                return (T)var3;
            }
        }

        return null;
    }

    public static <T extends WeightedRandom.Item> T getRandomItem(Random par0, Collection<T> par1) {
        return getRandomItem(par0, par1, getTotalWeight(par1));
    }

    public static class Item {
        protected int itemWeight;

        public Item(int par0) {
            this.itemWeight = par0;
        }
    }
}
