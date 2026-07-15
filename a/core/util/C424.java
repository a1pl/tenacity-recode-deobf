package a.core.util;

public class C424 {
   public static boolean isHovering(float var0, float var1, float var2, float var3, int var4, int var5) {
      return var4 >= var0 && var5 >= var1 && var4 < var0 + var2 && var5 < var1 + var3;
   }
}
