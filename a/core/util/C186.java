package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.FieldPosition;
import java.text.Format;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Random;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C186 extends Format {
   private static final long serialVersionUID = -4329119827877627683L;
   private final Format f1054;
   private final Format f1055;
   private static int f1056;
   private transient int f1057;
   private static byte[] f1058 = m939();
   private static String[] f1059 = new String[18];

   public C186(Format var1, Format var2) {
      int var10 = 2070474234;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
            case 253441660:
            case 1261750997:
               var10 = 626200265;
               this.f1057 = 1346412035 ^ f1056;

               label21:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                     case 139512310:
                        var10 = 99193288;
                        break label21;
                     case 1321584845:
                     default:
                        throw new IOException();
                     case 1519358784:
                        break label21;
                     case 1738740035:
                  }
               }

               var10 = 328675906 ^ var10;
               this.f1054 = var1;
               var10 = 2032072821 ^ var10;
               this.f1055 = var2;
               int var10000 = 274448720 ^ var10;
               return;
            case 858825622:
               break;
            case 1518970948:
            default:
               throw new IOException();
         }
      }
   }

   @Override
   public StringBuffer format(Object var1, StringBuffer var2, FieldPosition var3) {
      int var12 = 1232869820;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1273023970) {
         Format var8 = this.f1055;
         return var8.format(var1, var2, var3);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1333313442) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1123281772
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1273023970
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 45441212
         );

         throw new IllegalAccessException();
      }
   }

   @Override
   public Object parseObject(String var1, ParsePosition var2) {
      int var10 = 823846903;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1999159367) {
         Format var6 = this.f1054;
         return var6.parseObject(var1, var2);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1999159367) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1501727326
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -568342814
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 466011403
         );

         throw new RuntimeException();
      }
   }

   public Format getParser() {
      int var5 = 1278916704;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1641399042) {
         return this.f1054;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -895583128) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1807489099
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1641399042
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1355508718
         );

         throw new RuntimeException();
      }
   }

   public Format getFormatter() {
      int var5 = 1762030789;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1211344427) {
         return this.f1055;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1211344427) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 125303375
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -886842511
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 344642585
         );

         throw new RuntimeException();
      }
   }

   public String reformat(String var1) throws ParseException {
      int var9 = 160449420;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1283595360) {
         Object var6 = this.parseObject(var1);
         return this.format(var6);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1283595360) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 663072040
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1648642400
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1020392302
         );

         throw new IllegalAccessException();
      }
   }

   static {
      f1059[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1059[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1059[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1059[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1059[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1059[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1059[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1059[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1059[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1059[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1059[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1059[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1059[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1059[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1059[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1059[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1059[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1059[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(-7550132007718614401L).nextInt();
      f1056 = 947496717 ^ var3;
   }

   public static String gdjuqfdtma(byte[] var0, int var1) {
      byte[] var6 = Integer.toString(var1).getBytes();
      int var7 = 0;

      while (true) {
         int var15 = var0.length;
         if (var7 >= var15) {
            Charset var29 = StandardCharsets.UTF_16;
            return new String(var0, var29);
         }

         byte var18 = var0[var7];
         int var33 = var6.length;
         int var30 = var7 % var33;
         byte var26 = var6[var30];
         byte var20 = (byte)(var18 ^ var26);
         var0[var7] = var20;
         byte var21 = var0[var7];
         byte[] var27 = f1058;
         int var35 = f1058.length;
         int var32 = var7 % var35;
         byte var28 = var27[var32];
         byte var23 = (byte)(var21 ^ var28);
         var0[var7] = var23;
         var7++;
      }
   }

   private static byte[] m939() {
      return new byte[]{
         75,
         59,
         110,
         92,
         103,
         80,
         18,
         90,
         7,
         28,
         93,
         103,
         58,
         76,
         114,
         65,
         85,
         4,
         19,
         94,
         67,
         66,
         122,
         41,
         69,
         81,
         57,
         93,
         113,
         75,
         9,
         85,
         84,
         48,
         68,
         91,
         51,
         127,
         15,
         10,
         31,
         42,
         28,
         59,
         119
      };
   }
}
