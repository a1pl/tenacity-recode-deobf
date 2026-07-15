package a.core.util;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.shader.Framebuffer;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C264 {
   private Framebuffer f1534;
   private static int f1535;
   private transient int f1536;
   private static String f1537 = ByteBuffer.wrap(m1319()).asCharBuffer().toString();
   private static String[] f1538 = new String[15];

   public C264() {
      int var9 = 270127317;
      this.f1536 = 1525299035 ^ f1535;
      var9 = m1320(var9, 1342589750);
      var9 = 2019717680 ^ var9;
      Framebuffer var2 = new Framebuffer(1, 1, true);
      this.f1534 = var2;
      int var10000 = 902774776 ^ var9;
   }

   public void resize() {
      int var8 = 1326324536;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 2020661698) {
         var8 = 598018577;
         Framebuffer var4 = this.f1534;
         boolean var3 = true;
         Framebuffer var5 = C333.createFrameBuffer(var4, var3);
         this.f1534 = var5;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 489181321) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 2020661698) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1727304072 ^ var8)) {
            int var10000 = 2085808744 ^ var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 489181321 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (453761211 ^ var8)) {
               var10000 = 2036550848 ^ var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -2128316368 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (373021311 ^ var8)) {
                  var10000 = 786848732 ^ var8;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public void bind() {
      int var6 = 1425198390;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1483314766) {
         var6 = 788212019;
         Framebuffer var3 = this.f1534;
         boolean var2 = false;
         var3.bindFramebuffer(var2);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 2010728857) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1662143703) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 346099974
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 2010728857
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1003389935
            );

            throw new IOException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1483314766) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 331878807);

         throw new IOException("double");
      }
   }

   public void clear() {
      int var5 = 1490929128;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -957468862) {
         var5 = 1921125051;
         this.f1534.framebufferClear();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1810868773) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1810868773) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (1140246348 ^ var5)) {
            int var10000 = 714790645 ^ var5;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -957468862 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (339578158 ^ var5)) {
               var10000 = 2057284430 ^ var5;
               throw new IOException();
            }
         }
      }
   }

   public void unbind() {
      int var5 = 496931357;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -319516440) {
         var5 = 1012802121;
         this.f1534.unbindFramebuffer();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -487517623) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1409371025) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2016006017
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -487517623
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1835622042
            );

            throw new IllegalAccessException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -319516440) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 598809840);

         throw new RuntimeException("double");
      }
   }

   public int getTextureID() {
      int var6 = 2046105973;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -811021397) {
         return this.f1534.framebufferTexture;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1807605198) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1749325299
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -811021397
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 846020375
         );

         throw new IllegalAccessException();
      }
   }

   public int getWidth() {
      int var6 = 1541500112;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -552900990) {
         return this.f1534.framebufferWidth;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -552900990) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 2025719428
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1369921381
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1713936041
         );

         throw new RuntimeException();
      }
   }

   public int getHeight() {
      int var6 = 1323361152;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1996954626) {
         return this.f1534.framebufferHeight;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1996954626) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 745218537
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -208663712
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 411918778
         );

         throw new IOException();
      }
   }

   static {
      f1538[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1538[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1538[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f1538[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f1538[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f1538[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f1538[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f1538[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1538[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1538[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1538[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f1538[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f1538[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f1538[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1538[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var3 = new Random(2444066104098742262L).nextInt();
      f1535 = -1339083500 ^ var3;
   }

   public static String eleemalpap(byte[] var0, int var1) {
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
      String var29 = f1537;
      int var84 = var10 + var9;
      String var30 = var29.substring(var10, var84);
      Charset var64 = StandardCharsets.UTF_16BE;
      byte[] var11 = var30.getBytes(var64);
      int var12 = 0;

      while (true) {
         int var66 = var11.length;
         if (var12 >= var66) {
            Charset var91 = StandardCharsets.UTF_16BE;
            return new String(var11, var91);
         }

         byte var85 = var11[var12];
         int var93 = var8.length;
         int var92 = var12 % var93;
         byte var90 = var8[var92];
         byte var87 = (byte)(var85 ^ var90);
         var11[var12] = var87;
         var12++;
      }
   }

   private static byte[] m1319() {
      return new byte[0];
   }

   private static int m1320(int var0, int var1) {
      return var0 ^ var1;
   }
}
