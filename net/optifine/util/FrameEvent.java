package net.optifine.util;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;

public class FrameEvent {
   private static Map<String, Integer> mapEventFrames = new HashMap<>();

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   // CFNOTE: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // CFNOTE: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean isActive(String var0, int var1) {
      Map var2 = mapEventFrames;
      synchronized (mapEventFrames){} // Corpseflower: monitorenter 
      boolean var19 = false /* VF: Semaphore variable */;

      int var3;
      label92: {
         int var5;
         try {
            var19 = true;
            var3 = Minecraft.getMinecraft().entityRenderer.frameCount;
            Integer var4 = mapEventFrames.get(var0);
            if (var4 == null) {
               var4 = new Integer(var3);
               mapEventFrames.put(var0, var4);
            }

            var5 = var4;
            if (var3 <= var5) {
               var19 = false;
               break label92;
            }

            var19 = false;
         } finally {
            if (var19) {
               // Corpseflower: monitorexit
            }
         }

         if (var3 < var5 + var1) {
            try {
               // Corpseflower: monitorexit
               return false;
            } finally {
               // Corpseflower: monitorexit
            }
         }
      }

      boolean var12 = false /* VF: Semaphore variable */;

      boolean var10000;
      try {
         var12 = true;
         mapEventFrames.put(var0, new Integer(var3));
         var10000 = true;
         // Corpseflower: monitorexit
         var12 = false;
      } finally {
         if (var12) {
            // Corpseflower: monitorexit
         }
      }

      return var10000;
   }
}
