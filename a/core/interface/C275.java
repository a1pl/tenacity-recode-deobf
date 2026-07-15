package a.core.interface;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import org.apache.commons.lang3.CharSequenceUtils;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public interface C275 {
   String eccfnghkgd = ByteBuffer.wrap(m1462()).asCharBuffer().toString();

   default C275 andThen(C275 var1) {
      int var12 = 445406650;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -731714096) {
         C436 var2 = C436.INSTANCE;
         C275[] var7 = new C275[2];
         byte var4 = 0;
         var7[var4] = this;
         byte var8 = 1;
         var7[var8] = var1;
         return var2.andMatcher(var7);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -708499656) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 106652991
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -731714096
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 825473795
         );

         throw new IllegalAccessException();
      }
   }

   default int isMatch(char[] var1, int var2) {
      int var12 = 1291248967;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1740057146) {
         byte var6 = 0;
         int var9 = var1.length;
         return this.isMatch(var1, var2, var6, var9);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1740057146) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1395971992
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1033912182
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 47590780
         );

         throw new RuntimeException();
      }
   }

   int isMatch(char[] var1, int var2, int var3, int var4);

   default int isMatch(CharSequence var1, int var2) {
      int var12 = 1617077623;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 51719099) {
         byte var6 = 0;
         int var9 = var1.length();
         return this.isMatch(var1, var2, var6, var9);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -173359847) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1716330888
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 51719099
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1634981091
         );

         throw new IllegalAccessException();
      }
   }

   default int isMatch(CharSequence var1, int var2, int var3, int var4) {
      int var14 = 848866924;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1798999199) {
         char[] var11 = CharSequenceUtils.toCharArray(var1);
         return this.isMatch(var11, var2, var4, var4);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 949950057) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 491114825
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1798999199
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1019774110
         );

         throw new RuntimeException();
      }
   }

   default int size() {
      int var4 = 664812979;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == 1023536537) {
         return 0;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1023536537) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1154277007
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 506921896
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 716869658
         );

         throw new IllegalAccessException();
      }
   }

   static String nwrbxcowtb(byte[] var0, int var1) {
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
      String var29 = eccfnghkgd;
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

   private static byte[] m1462() {
      return new byte[0];
   }
}
