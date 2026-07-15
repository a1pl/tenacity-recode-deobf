package a.core.util;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.entity.player.EntityPlayer;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public abstract class C355 {
   private String f2167;
   private C289 f2168;
   private long f2169;
   private static int f2170;
   private transient int f2171;
   private static String f2172 = ByteBuffer.wrap(m2194()).asCharBuffer().toString();
   private static String[] f2173 = new String[15];

   public C355(String var1, C289 var2) {
      this.f2171 = 599586592 ^ f2170;
      this.f2167 = var1;
      this.f2168 = var2;
   }

   public abstract boolean runCheck(EntityPlayer var1);

   public String getName() {
      int var5 = 470237932;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -533063840) {
         return this.f2167;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1736030285) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 787817725
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -533063840
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 735996095
         );

         throw new RuntimeException();
      }
   }

   public C289 getType() {
      int var5 = 1520038453;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -724594262) {
         return this.f2168;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1797271850) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 156740814
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -724594262
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1036017592
         );

         throw new IOException();
      }
   }

   public long getLastViolated() {
      int var5 = 1750506798;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1119152499) {
         return this.f2169;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1238187651) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 587840019
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1119152499
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 307518233
         );

         throw new RuntimeException();
      }
   }

   public void setName(String var1) {
      int var6 = 1908470781;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1912102933) {
         this.f2167 = var1;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1352514301) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 584184117
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1912102933
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 934643607
         );

         throw new IllegalAccessException();
      }
   }

   public void setType(C289 var1) {
      int var6 = 35927610;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 287420880) {
         this.f2168 = var1;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1546905399) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 428613933
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 287420880
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1013965490
         );

         throw new IllegalAccessException();
      }
   }

   public void setLastViolated(long var1) {
      int var7 = 1295627216;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1775083138) {
         this.f2169 = var1;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1775083138) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 942204546
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1040728559
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1514712241
         );

         throw new IOException();
      }
   }

   static {
      f2173[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2173[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2173[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f2173[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f2173[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f2173[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f2173[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f2173[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f2173[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f2173[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f2173[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f2173[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f2173[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f2173[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2173[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var3 = new Random(4614499245786768830L).nextInt();
      f2170 = 1421116559 ^ var3;
   }

   public static String lqqtfepqtm(byte[] var0, int var1) {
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
      String var29 = f2172;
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

   private static byte[] m2194() {
      return new byte[0];
   }
}
