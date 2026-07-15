package a.core.util;

import java.io.File;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C471 {
   private final String f3042;
   private final File f3043;
   private static int f3044;
   private transient int f3045;
   private static String f3046 = ByteBuffer.wrap(m3209()).asCharBuffer().toString();
   private static String[] f3047 = new String[15];

   public C471(String var1) {
      int var20 = 2070895126;
      super();
      m3210(var20, 1814803024);
      var20 = 390391878;
      this.f3045 = 2071511779 ^ f3044;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20)) {
            case 219518275:
               var20 = 584857218;
            case 1678393450:
               var20 = 1645192236 ^ var20;
               this.f3042 = var1;
               var20 = 2077277602 ^ var20;
               StringBuilder var4 = new StringBuilder();
               File var14 = Minecraft.getMinecraft().mcDataDir;
               StringBuilder var8 = var4.append(var14);
               StringBuilder var9 = var8.append("/Tenacity/Configs/");
               StringBuilder var10 = var9.append(var1);
               String var12 = var10.append(".json").toString();
               File var7 = new File(var12);
               this.f3043 = var7;
               int var10000 = 458858844 ^ var20;
               return;
            case 440655586:
            default:
               throw new IllegalAccessException();
            case 840154451:
         }
      }
   }

   public String getName() {
      int var5 = 1408853569;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1614073334) {
         return this.f3042;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1614073334) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2080318719
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1836417469
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 840836810
         );

         throw new RuntimeException();
      }
   }

   public File getFile() {
      int var5 = 2000242541;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1177928853) {
         return this.f3043;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1177928853) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 930331787
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -732682165
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 115859497
         );

         throw new IllegalAccessException();
      }
   }

   static {
      f3047[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f3047[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f3047[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f3047[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f3047[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f3047[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f3047[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f3047[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f3047[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f3047[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f3047[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f3047[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f3047[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f3047[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f3047[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var3 = new Random(3197233584122544754L).nextInt();
      f3044 = 1527427321 ^ var3;
   }

   public static String txnwpuvpum(byte[] var0, int var1) {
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
      String var29 = f3046;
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

   private static byte[] m3209() {
      return new byte[0];
   }

   private static int m3210(int var0, int var1) {
      return var0 ^ var1;
   }
}
