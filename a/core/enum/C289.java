package a.core.enum;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public enum C289 {
   COMBAT,
   MOVEMENT,
   PLAYER,
   MISC,
   EXPLOIT;

   private static String f1713 = ByteBuffer.wrap(m1512()).asCharBuffer().toString();

   private C289(String var3) {
      int var9 = m1513(200941107, 162032196);
      int var10000 = 1724847609 ^ var9;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      int var34 = 1135553396;
      String var1 = xebshmzsmh(m1510(), var34);
      byte var2 = 0;
      String var3 = xebshmzsmh(m1511(), var34);
      C289 var0 = new C289(var3);
      COMBAT = var0;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 494492578) {
         var34 = 1613541149;
         String var10 = xebshmzsmh(m1504(), var34);
         byte var19 = 1;
         String var28 = xebshmzsmh(m1505(), var34);
         C289 var4 = new C289(var28);
         MOVEMENT = var4;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 23427307) {
            var34 = 1841033429;
            String var11 = xebshmzsmh(m1508(), var34);
            byte var20 = 2;
            String var29 = xebshmzsmh(m1509(), var34);
            C289 var5 = new C289(var29);
            PLAYER = var5;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1843365547) {
               var34 = 1563706744;
               String var12 = xebshmzsmh(m1506(), var34);
               byte var21 = 3;
               String var30 = xebshmzsmh(m1507(), var34);
               C289 var6 = new C289(var30);
               MISC = var6;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -375247934) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -375247934) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1270181122);

                  throw new IllegalAccessException("double");
               }

               var34 = 471887509;
               String var13 = xebshmzsmh(m1502(), var34);
               byte var22 = 4;
               String var31 = xebshmzsmh(m1503(), var34);
               C289 var7 = new C289(var31);
               EXPLOIT = var7;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -519867224) {
                  C289[] var9 = new C289[5];
                  byte var14 = 0;
                  C289 var23 = COMBAT;
                  var9[var14] = var23;
                  byte var15 = 1;
                  C289 var24 = MOVEMENT;
                  var9[var15] = var24;
                  byte var16 = 2;
                  C289 var25 = PLAYER;
                  var9[var16] = var25;
                  byte var17 = 3;
                  C289 var26 = MISC;
                  var9[var17] = var26;
                  byte var18 = 4;
                  C289 var27 = EXPLOIT;
                  var9[var18] = var27;
                  return;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1843365547) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1944889018 ^ var34)) {
               int var10000 = 1007919971 ^ var34;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 23427307 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1024441392 ^ var34)) {
                  var10000 = 1328113282 ^ var34;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1072643159 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1125960394 ^ var34)) {
                     var10000 = 1060292985 ^ var34;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -519867224 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (41653399 ^ var34)) {
                        var10000 = 972361293 ^ var34;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 494492578) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 773148415);

         throw new RuntimeException("double");
      }
   }

   public static String xebshmzsmh(byte[] var0, int var1) {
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
      String var29 = f1713;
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

   private static byte[] m1502() {
      return new byte[]{0, 0, 0, 7, 0, 0, 0, 0};
   }

   private static byte[] m1503() {
      return new byte[]{0, 0, 0, 7, 0, 0, 0, 7};
   }

   private static byte[] m1504() {
      return new byte[]{0, 0, 0, 8, 0, 0, 0, 14};
   }

   private static byte[] m1505() {
      return new byte[]{0, 0, 0, 8, 0, 0, 0, 22};
   }

   private static byte[] m1506() {
      return new byte[]{0, 0, 0, 4, 0, 0, 0, 30};
   }

   private static byte[] m1507() {
      return new byte[]{0, 0, 0, 4, 0, 0, 0, 34};
   }

   private static byte[] m1508() {
      return new byte[]{0, 0, 0, 6, 0, 0, 0, 38};
   }

   private static byte[] m1509() {
      return new byte[]{0, 0, 0, 6, 0, 0, 0, 44};
   }

   private static byte[] m1510() {
      return new byte[]{0, 0, 0, 6, 0, 0, 0, 50};
   }

   private static byte[] m1511() {
      return new byte[]{0, 0, 0, 6, 0, 0, 0, 56};
   }

   private static byte[] m1512() {
      return new byte[]{
         52,
         114,
         49,
         96,
         56,
         103,
         53,
         124,
         57,
         123,
         55,
         120,
         56,
         108,
         52,
         114,
         49,
         64,
         56,
         71,
         53,
         92,
         57,
         91,
         55,
         88,
         56,
         76,
         49,
         123,
         49,
         124,
         53,
         98,
         49,
         116,
         52,
         116,
         49,
         115,
         49,
         125,
         53,
         96,
         49,
         123,
         49,
         92,
         53,
         66,
         49,
         84,
         52,
         84,
         49,
         83,
         49,
         93,
         53,
         64,
         49,
         120,
         54,
         122,
         55,
         99,
         54,
         116,
         49,
         120,
         54,
         90,
         55,
         67,
         54,
         84,
         49,
         104,
         52,
         125,
         48,
         114,
         51,
         109,
         50,
         124,
         49,
         106,
         49,
         104,
         52,
         93,
         48,
         82,
         51,
         77,
         50,
         92,
         49,
         74,
         49,
         114,
         51,
         122,
         53,
         120,
         51,
         113,
         57,
         119,
         49,
         101,
         49,
         114,
         51,
         90,
         53,
         88,
         51,
         81,
         57,
         87,
         49,
         69
      };
   }

   private static int m1513(int var0, int var1) {
      return var0 ^ var1;
   }
}
