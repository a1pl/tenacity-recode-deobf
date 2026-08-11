package net.optifine;

import java.util.Comparator;
import net.minecraft.src.Config;

public class CustomItemsComparator implements Comparator {
    @Override
    public int compare(Object par0, Object par1) {
        CustomItemProperties var3 = (CustomItemProperties)par0;
        CustomItemProperties var4 = (CustomItemProperties)par1;
        return var3.weight != var4.weight
            ? var4.weight - var3.weight
            : (
                !Config.equals(var3.basePath, var4.basePath)
                    ? var3.basePath.compareTo(var4.basePath)
                    : var3.name.compareTo(var4.name)
            );
    }
}
