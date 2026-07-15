package a.core.enum;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public enum C22 {
   UP,
   DOWN,
   UNVOTE;

   private final String f90;
   private static String f92 = ByteBuffer.wrap(m89()).asCharBuffer().toString();

   public String getActionName() {
      int var5 = 1013310983;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -483446727) {
         return this.f90;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -483446727) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1356310917
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1595533592
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 289330322
         );

         throw new IllegalAccessException();
      }
   }

   private C22(String var3) {
      int var11 = 520571908;
      super(var1, var2);

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
            case 107411170:
            default:
               throw new IllegalAccessException();
            case 203308096:
            case 536119464:
               this.f90 = var3;
               return;
            case 1215143125:
         }
      }
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      int var22 = 1288187152;
      String var1 = amoeutlfle(m85(), var22);
      byte var2 = 0;
      String var3 = amoeutlfle(m86(), var22);
      C22 var0 = new C22(var3);
      UP = var0;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1715562626) {
         var22 = 735738531;
         String var8 = amoeutlfle(m87(), var22);
         byte var13 = 1;
         String var18 = amoeutlfle(m88(), var22);
         C22 var4 = new C22(var18);
         DOWN = var4;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1590940953) {
            var22 = 812160438;
            String var9 = amoeutlfle(m83(), var22);
            byte var14 = 2;
            String var19 = amoeutlfle(m84(), var22);
            C22 var5 = new C22(var19);
            UNVOTE = var5;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -2092651087) {
               C22[] var7 = new C22[3];
               byte var10 = 0;
               C22 var15 = UP;
               var7[var10] = var15;
               byte var11 = 1;
               C22 var16 = DOWN;
               var7[var11] = var16;
               byte var12 = 2;
               C22 var17 = UNVOTE;
               var7[var12] = var17;
               return;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1590940953) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (198135902 ^ var22)) {
               int var10000 = 48009315 ^ var22;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -2092651087 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1534002598 ^ var22)) {
                  var10000 = 1627684802 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -977159390 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1833841135 ^ var22)) {
                     var10000 = 2004177337 ^ var22;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1715562626) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1453911534);

         throw new IOException("double");
      }
   }

   public static String amoeutlfle(byte[] var0, int var1) {
      byte[] var8 = Integer.toString(var1).getBytes();
      byte var16 = var0[0];
      int var17 = var16 & 255;
      int var18 = var17 << 24;
      byte var39 = var0[1];
      int var40 = var39 & 255;
      int var41 = var40 << 16;
      int var19 = var18 | var41;
      byte var43 = var0[2];
      int var44 = var43 & 255;
      int var45 = var44 << 8;
      int var20 = var19 | var45;
      byte var47 = var0[3];
      int var48 = var47 & 255;
      int var9 = var20 | var48;
      byte var23 = var0[4];
      int var24 = var23 & 255;
      int var25 = var24 << 24;
      byte var53 = var0[5];
      int var54 = var53 & 255;
      int var55 = var54 << 16;
      int var26 = var25 | var55;
      byte var57 = var0[6];
      int var58 = var57 & 255;
      int var59 = var58 << 8;
      int var27 = var26 | var59;
      byte var61 = var0[7];
      int var62 = var61 & 255;
      int var10 = var27 | var62;
      String var29 = f92;
      int var84 = var10 + var9;
      String var30 = var29.substring(var10, var84);
      Charset var64 = StandardCharsets.UTF_16BE;
      byte[] var11 = var30.getBytes(var64);
      int var12 = 0;

      while (true) {
         int var66 = var11.length;
         if (var12 >= var66) {
            Charset var89 = StandardCharsets.UTF_16BE;
            return new String(var11, var89);
         }

         byte var86 = var11[var12];
         int var93 = var8.length;
         int var92 = var12 % var93;
         byte var91 = var8[var92];
         byte var88 = (byte)(var86 ^ var91);
         var11[var12] = var88;
         var12++;
      }
   }

   private static byte[] m83() {
      return new byte[]{0, 0, 0, 6, 0, 0, 0, 0};
   }

   private static byte[] m84() {
      return new byte[]{0, 0, 0, 6, 0, 0, 0, 6};
   }

   private static byte[] m85() {
      return new byte[]{0, 0, 0, 2, 0, 0, 0, 12};
   }

   private static byte[] m86() {
      return new byte[]{0, 0, 0, 6, 0, 0, 0, 14};
   }

   private static byte[] m87() {
      return new byte[]{0, 0, 0, 4, 0, 0, 0, 20};
   }

   private static byte[] m88() {
      return new byte[]{0, 0, 0, 8, 0, 0, 0, 24};
   }

   private static byte[] m89() {
      return new byte[]{
         56,
         100,
         50,
         127,
         54,
         102,
         52,
         124,
         56,
         108,
         49,
         119,
         56,
         68,
         50,
         95,
         54,
         70,
         52,
         92,
         56,
         76,
         49,
         87,
         49,
         103,
         56,
         104,
         49,
         71,
         56,
         72,
         49,
         78,
         55,
         94,
         53,
         70,
         49,
         87,
         55,
         119,
         53,
         120,
         51,
         111,
         53,
         125,
         55,
         87,
         53,
         88,
         51,
         79,
         53,
         93,
         49,
         65,
         51,
         90,
         55,
         71,
         56,
         80
      };
   }
}
