package a.core.render.colors;

import java.awt.Color;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C67 {
   private static int f350;
   private transient int f351;
   private static byte[] f352 = m244();
   private static String[] f353 = new String[13];

   public C67() {
      int var4 = 10168196;
      super();
      m247(var4, 2030958757);
      var4 = 2039930657;
      this.f351 = 547990454 ^ f350;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 194259417:
            case 1980822721:
               return;
            case 337826233:
            default:
               throw new IllegalAccessException();
            case 1575750435:
         }
      }
   }

   public String getClientVersion() {
      int var5 = 604326381;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 539643753) {
         return C359.INSTANCE.getVersion();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -2047667990) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1449443707
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 539643753
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2059946138
         );

         throw new RuntimeException();
      }
   }

   public C311 createTimer() {
      int var4 = 1465610681;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -1160016438) {
         return new C311();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1128485448) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 408282950
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1160016438
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1246953423
         );

         throw new IllegalAccessException();
      }
   }

   public void printClientMsg(String var1) {
      int var5 = 572858771;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 287902873) {
         var5 = 1769784703;
         C129.print(var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1273375739) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 287902873) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (845540626 ^ var5)) {
            int var10000 = 904550937 ^ var5;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1146636547 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (322587913 ^ var5)) {
               var10000 = 540557445 ^ var5;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1273375739 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (216817698 ^ var5)) {
                  var10000 = 600503537 ^ var5;
                  throw new IOException();
               }
            }
         }
      }
   }

   public float fps() {
      int var5 = 1509628854;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -807871054) {
         return Minecraft.getDebugFPS();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -807871054) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 769426104
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 13846691
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 426017618
         );

         throw new RuntimeException();
      }
   }

   public EntityLivingBase getAuraTarget() {
      int var10 = 836827475;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1895314791) {
         var10 = 659218499;
         C342 var4 = C359.INSTANCE.getModuleCollection();
         C86 var10000 = var4.getModule(C86.class);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 978780697) {
            return C86.target;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 978780697) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 978045343);

            throw new RuntimeException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1895314791) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 20331451
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -326223504
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 504458212
         );

         throw new RuntimeException();
      }
   }

   public C179<Color, Color> getClientColors() {
      int var4 = 222697776;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == 1781582208) {
         return C296.getClientColors();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1781582208) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1529289548
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1788017656
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 967551043
         );

         throw new IOException();
      }
   }

   public boolean leftMouseButtonDown() {
      int var5 = 463014917;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -590847960) {
         return Mouse.isButtonDown(0);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1255666514) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 749657400
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -590847960
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 387898055
         );

         throw new IOException();
      }
   }

   public boolean rightMouseButtonDown() {
      int var5 = 659407487;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 980292601) {
         return Mouse.isButtonDown(1);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 245539283) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1009724814
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 980292601
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1387573059
         );

         throw new RuntimeException();
      }
   }

   public boolean isKeyDown(int var1) {
      int var8 = 1474327923;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1090278502) {
         label98: {
            var8 = 694223633;
            if (Keyboard.isCreated()) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1258821769) {
                  break label98;
               }

               var8 = 1749625776;
               if (Keyboard.isKeyDown(var1)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1112104323) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1170205874) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 590485005
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1112104323
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 843587631
                     );

                     throw new RuntimeException("double");
                  }

                  var8 = 296025038;
                  byte var5 = 1;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1926766992) {
                     var8 = 1514934514;

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var8) != 250821272) {
                           throw null;
                        }

                        throw new RuntimeException();
                     } catch (RuntimeException var9) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var8)) {
                           case -765425774:
                              var8 = m247(var8, 973556499);
                              break;
                           case -47460352:
                              var8 = 631386387;
                              break;
                           default:
                              throw new IOException("Error in hash");
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 39509771) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 39509771) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != (88631565 ^ var8));

                           int var14 = 1339805683 ^ var8;
                           throw new RuntimeException("double");
                        }

                        int var10000 = 687646327 ^ var8;
                        return (boolean)var5;
                     }
                  }
                  break label98;
               }

               var8 = m247(var8, 570048334);
            } else {
               var8 = m247(var8, 1624381423);
            }

            byte var20 = (byte)(1236473086 ^ var8);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1301850098) {
               int var19 = 17099112 ^ var8;
               return (boolean)var20;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1926766992) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (2146961372 ^ var8)) {
               int var15 = 1848688602 ^ var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1301850098 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (35749684 ^ var8)) {
                  var15 = 519153817 ^ var8;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -765425774 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (365182536 ^ var8)) {
                     var15 = 60532279 ^ var8;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1258821769 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1916548593 ^ var8)) {
                        var15 = 621574056 ^ var8;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1090278502) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1910871476);

         throw new RuntimeException("double");
      }
   }

   public C72 getModule(String var1) {
      int var20 = 1984816029;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1301340949) {
         var20 = 274710029;
         C342 var6 = C359.INSTANCE.getModuleCollection();
         C72 var5 = var6.getModuleByName(var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -2097287064) {
            var20 = 460240575;
            if (var5 == null) {
               var20 = m247(var20, 1355537884);
               StringBuilder var4 = new StringBuilder();
               String var15 = evmuohhyxm(m245(), var20);
               StringBuilder var11 = var4.append(var15);
               StringBuilder var12 = var11.append(var1);
               String var17 = evmuohhyxm(m246(), var20);
               String var14 = var12.append(var17).toString();
               NullPointerException var10 = new NullPointerException(var14);
               throw var10;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -613042696) {
               return var5;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -2097287064) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1745398978 ^ var20)) {
            int var10000 = 687976157 ^ var20;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -613042696 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (227783137 ^ var20)) {
               var10000 = 41918324 ^ var20;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1301340949 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1554886784 ^ var20)) {
                  var10000 = 151232634 ^ var20;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -717742166 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (503410518 ^ var20)) {
                     var10000 = 1973594303 ^ var20;
                     throw new IOException();
                  }
               }
            }
         }
      }
   }

   static {
      f353[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f353[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
      f353[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
      f353[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
      f353[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
      f353[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
      f353[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
      f353[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
      f353[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f353[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
      f353[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
      f353[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
      f353[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
      int var3 = new Random(7534678551747574781L).nextInt();
      f350 = 930200091 ^ var3;
   }

   public static String evmuohhyxm(byte[] var0, int var1) {
      byte[] var8 = Integer.toString(var1).getBytes();
      int var9 = 0;

      while (true) {
         int var17 = var0.length;
         if (var9 >= var17) {
            Charset var5 = StandardCharsets.UTF_16;
            return new String(var0, var5);
         }

         byte var20 = var0[var9];
         int var33 = var8.length;
         int var30 = var9 % var33;
         byte var27 = var8[var30];
         byte var22 = (byte)(var20 ^ var27);
         var0[var9] = var22;
         byte var23 = var0[var9];
         byte[] var28 = f352;
         int var35 = f352.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m244() {
      return new byte[]{74, 110, 28, 36, 48, 11, 57, 6, 47, 124, 35, 22, 76, 100, 101, 67, 40, 116, 67, 9, 41, 96, 23, 33, 126, 73, 23, 52};
   }

   private static byte[] m245() {
      return new byte[]{-123, -93, 42, 80, 1, 87, 11, 83, 28, 56, 18, 72, 122, 56, 84, 80};
   }

   private static byte[] m246() {
      return new byte[]{
         -123, -93, 42, 61, 1, 92, 11, 88, 28, 40, 18, 87, 122, 125, 84, 30, 26, 42, 112, 76, 24, 114, 33, 125, 79, 2, 37, 108, 121, 44, 45, 98, 6, 28
      };
   }

   private static int m247(int var0, int var1) {
      return var0 ^ var1;
   }
}
