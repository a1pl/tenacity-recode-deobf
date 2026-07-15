package a.core.enum;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public enum C469 {
   PUBLIC,
   BETA,
   DEV;

   private final String f3032;

   public String getName() {
      int var5 = 683192629;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1170573737) {
         return this.f3032;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1059672082) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1691045363
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1170573737
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1297896916
         );

         throw new IOException();
      }
   }

   private C469(String var3) {
      int var11 = 864741193;
      super(var1, var2);

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
            case 64820119:
            case 1704831234:
               m3199(512018582, 771224696);
               this.f3032 = var3;
               return;
            case 567072076:
               break;
            case 986544539:
            default:
               throw new IllegalAccessException();
         }
      }
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      int var22 = 405972512;
      String var1 = dxknjwpwsb(m3193(), m3192(), var22);
      byte var2 = 0;
      String var3 = dxknjwpwsb(m3194(), m3192(), var22);
      C469 var0 = new C469(var3);
      PUBLIC = var0;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1047187200) {
         var22 = 2001927962;
         String var8 = dxknjwpwsb(m3195(), m3192(), var22);
         byte var13 = 1;
         String var18 = dxknjwpwsb(m3196(), m3192(), var22);
         C469 var4 = new C469(var18);
         BETA = var4;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1164445485) {
            var22 = 551703668;
            String var9 = dxknjwpwsb(m3197(), m3192(), var22);
            byte var14 = 2;
            String var19 = dxknjwpwsb(m3198(), m3192(), var22);
            C469 var5 = new C469(var19);
            DEV = var5;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 118662049) {
               C469[] var7 = new C469[3];
               byte var10 = 0;
               C469 var15 = PUBLIC;
               var7[var10] = var15;
               byte var11 = 1;
               C469 var16 = BETA;
               var7[var11] = var16;
               byte var12 = 2;
               C469 var17 = DEV;
               var7[var12] = var17;
               return;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 118662049) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (235054302 ^ var22)) {
            int var10000 = 1541073221 ^ var22;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1164445485 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1499027303 ^ var22)) {
               var10000 = 190320626 ^ var22;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1047187200 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (71486218 ^ var22)) {
                  var10000 = 1584658743 ^ var22;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public static String dxknjwpwsb(byte[] var0, byte[] var1, int var2) {
      byte[] var7 = Integer.toString(var2).getBytes();
      int var8 = 0;

      while (true) {
         int var16 = var0.length;
         if (var8 >= var16) {
            Charset var30 = StandardCharsets.UTF_16;
            return new String(var0, var30);
         }

         byte var19 = var0[var8];
         int var34 = var7.length;
         int var31 = var8 % var34;
         byte var27 = var7[var31];
         byte var21 = (byte)(var19 ^ var27);
         var0[var8] = var21;
         byte var22 = var0[var8];
         int var36 = var1.length;
         int var33 = var8 % var36;
         byte var29 = var1[var33];
         byte var24 = (byte)(var22 ^ var29);
         var0[var8] = var24;
         var8++;
      }
   }

   private static byte[] m3192() {
      return new byte[]{
         3,
         69,
         74,
         95,
         108,
         45,
         121,
         35,
         3,
         37,
         75,
         64,
         62,
         23,
         66,
         112,
         56,
         79,
         18,
         101,
         87,
         21,
         83,
         45,
         13,
         4,
         71,
         88,
         52,
         4,
         78,
         32,
         61,
         17,
         63,
         60,
         79,
         15,
         94,
         35,
         103,
         82,
         16,
         99,
         79,
         27,
         117,
         9,
         113,
         104,
         95,
         32,
         34,
         85,
         76,
         37
      };
   }

   private static byte[] m3193() {
      return new byte[]{-55, -118, 127, 54, 91, 74, 76, 80, 49, 93, 123, 60, 7, 99};
   }

   private static byte[] m3194() {
      return new byte[]{-55, -118, 127, 54, 91, 106, 76, 112, 49, 125, 123, 28, 7, 67};
   }

   private static byte[] m3195() {
      return new byte[]{-49, -118, 122, 44, 85, 90, 78, 78, 53, 86};
   }

   private static byte[] m3196() {
      return new byte[]{-49, -118, 122, 44, 85, 122, 78, 110, 53, 118};
   }

   private static byte[] m3197() {
      return new byte[]{-56, -113, 123, 44, 92, 91, 79, 67};
   }

   private static byte[] m3198() {
      return new byte[]{-56, -113, 123, 44, 92, 123, 79, 99, 59, 117, 126, 29, 9, 72, 113, 54, 14, 18, 39, 34};
   }

   private static int m3199(int var0, int var1) {
      return var1 ^ var0;
   }
}
