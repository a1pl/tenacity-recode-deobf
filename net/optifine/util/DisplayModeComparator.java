package net.optifine.util;

import java.util.Comparator;
import org.lwjglx.opengl.DisplayMode;

public class DisplayModeComparator implements Comparator {
    @Override
    public int compare(Object par0, Object par1) {
        DisplayMode var3 = (DisplayMode)par0;
        DisplayMode var4 = (DisplayMode)par1;
        return var3.getWidth() != var4.getWidth()
            ? var3.getWidth() - var4.getWidth()
            : (
                var3.getHeight() != var4.getHeight()
                    ? var3.getHeight() - var4.getHeight()
                    : (
                        var3.getBitsPerPixel() != var4.getBitsPerPixel()
                            ? var3.getBitsPerPixel() - var4.getBitsPerPixel()
                            : (
                                var3.getFrequency() != var4.getFrequency()
                                    ? var3.getFrequency() - var4.getFrequency()
                                    : 0
                            )
                    )
            );
    }
}
