package a.core.util;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.FloatControl.Type;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C47 implements C387 {
   private static int f227;
   private transient int f228;
   private static String[] f229 = new String[15];

   public C47() {
      int var4 = 474465958;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 113970342:
            case 235710512:
               this.f228 = 4034658 ^ f227;
               return;
            case 1420595394:
               break;
            case 1665933315:
            default:
               throw new RuntimeException();
         }
      }
   }

   public static void playSound(ResourceLocation var0, float var1) {
      int var7 = 976897520;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -774754431) {
         var7 = 400575465;
         C92.runAsync(
            () -> {
               int var42;
               label255: {
                  label256: {
                     label257: {
                        label258: {
                           label220: {
                              label233: {
                                 var42 = 19450554;
                                 label217:
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 155604432) {
                                    var42 = 976529260;

                                    try {
                                       IResourceManager var36 = mc.getResourceManager();
                                       InputStream var38 = var36.getResource(var0).getInputStream();
                                       BufferedInputStream var2 = new BufferedInputStream(var38);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -777700511) {
                                          break label233;
                                       }

                                       var42 = 1782791286;
                                       AudioInputStream var6 = AudioSystem.getAudioInputStream(var2);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1377428403) {
                                          break label220;
                                       }

                                       var42 = 2080210556;
                                       Clip var7x = AudioSystem.getClip();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -538184733) {
                                          break label258;
                                       }

                                       var42 = 1054494925;
                                       var7x.open(var6);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -153975191) {
                                          break label217;
                                       }

                                       var42 = 375624842;
                                       Type var29 = Type.MASTER_GAIN;
                                       FloatControl var8x = (FloatControl)var7x.getControl(var29);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1289968560) {
                                          break label257;
                                       }

                                       var42 = 1252816368;
                                       float var19 = var8x.getMaximum();
                                       float var31 = var8x.getMinimum();
                                       float var9 = var19 - var31;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1432596354) {
                                          break label256;
                                       }

                                       var42 = 678726314;
                                       float var22 = var9 * var1;
                                       float var34 = var8x.getMinimum();
                                       float var10 = var22 + var34;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1134843217) {
                                          break label233;
                                       }

                                       var42 = 268863423;
                                       var8x.setValue(var10);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -2144059912) {
                                          break label255;
                                       }

                                       var42 = 474593961;
                                       var7x.start();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -498215608) {
                                          break label217;
                                       }
                                    } catch (Exception var44) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                                          case -2144059912:
                                             var42 = m167(var42, 1419762510);
                                             break;
                                          case -1289968560:
                                             var42 = 1392167035 ^ var42;
                                             break;
                                          case -777700511:
                                             var42 = 2125331357 ^ var42;
                                             break;
                                          case -538184733:
                                             var42 = 1063527053 ^ var42;
                                             break;
                                          case -498215608:
                                             var42 = 1490085464 ^ var42;
                                             break;
                                          case -153975191:
                                             var42 = 2051214396 ^ var42;
                                             break;
                                          case 1134843217:
                                             var42 = m167(var42, 1827526235);
                                             break;
                                          case 1377428403:
                                             var42 = 786063495 ^ var42;
                                             break;
                                          case 1432596354:
                                             var42 = 238364929 ^ var42;
                                             break;
                                          default:
                                             throw new RuntimeException("Error in hash");
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 617277322) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 617277322) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (400992364 ^ var42));

                                          int var51 = 178744432 ^ var42;
                                          throw new IllegalAccessException("double");
                                       }

                                       var42 = 2075249575 ^ var42;
                                       var44.printStackTrace();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -112936271) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -112936271) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (802956433 ^ var42));

                                          int var50 = 528377826 ^ var42;
                                          throw new IOException("double");
                                       }

                                       int var10000 = 1948129371 ^ var42;
                                       return;
                                    }

                                    var42 = 450953228;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -687341472) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -687341472) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 404777680);

                                       throw new IllegalAccessException("double");
                                    }

                                    var42 = 660460328;

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42) != 205909568) {
                                          throw null;
                                       }

                                       throw new IllegalAccessException();
                                    } catch (IllegalAccessException var43) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                                          case -680798830:
                                             var42 = m167(var42, 1681224217);
                                             break;
                                          case 988715329:
                                             var42 = 1054345387;
                                             break;
                                          default:
                                             throw new RuntimeException("Error in hash");
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -155171495) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -155171495) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (1510653689 ^ var42));

                                          int var52 = 818298644 ^ var42;
                                          throw new IOException("double");
                                       }

                                       m167(var42, 1978566566);
                                       return;
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -153975191) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (453762577 ^ var42)) {
                                       int var53 = 1897505278 ^ var42;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 155604432
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (594185257 ^ var42)) {
                                          var53 = 1787008993 ^ var42;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -498215608
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (203556491 ^ var42)) {
                                             var53 = 1204747253 ^ var42;
                                             throw new IOException();
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1134843217) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1117813839 ^ var42)) {
                                    int var56 = 253958643 ^ var42;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -777700511
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (947644175 ^ var42)) {
                                       var56 = 1647806121 ^ var42;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1377428403) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 710371364);

                           throw new IllegalAccessException("double");
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 988715329) {
                           }
                        } while (
                           mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 130231907
                              || mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -538184733
                              || mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 2025967662
                        );

                        throw new IllegalAccessException("double");
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1289968560) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 490582969);

                     throw new RuntimeException("double");
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1432596354) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 444118426);

                  throw new IOException("double");
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -2144059912) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1306123785
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -680798830
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1229665085
               );

               throw new IOException("double");
            }
         );
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1090363576) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1090363576) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1582048962
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -26291864
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1117646953
            );

            throw new RuntimeException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -774754431) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1445577343);

         throw new RuntimeException("double");
      }
   }

   static {
      f229[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
      f229[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
      f229[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
      f229[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
      f229[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
      f229[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
      f229[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
      f229[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
      f229[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
      f229[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
      f229[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
      f229[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
      f229[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
      f229[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
      f229[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
      int var3 = new Random(-3513473100803026366L).nextInt();
      f227 = 836080655 ^ var3;
   }

   public static String caylnsfgyt(byte[] var0, byte[] var1, int var2) {
      byte[] var9 = Integer.toString(var2).getBytes();
      int var10 = 0;

      while (true) {
         int var18 = var0.length;
         if (var10 >= var18) {
            Charset var6 = StandardCharsets.UTF_16;
            return new String(var0, var6);
         }

         byte var21 = var0[var10];
         int var34 = var9.length;
         int var31 = var10 % var34;
         byte var28 = var9[var31];
         byte var23 = (byte)(var21 ^ var28);
         var0[var10] = var23;
         byte var24 = var0[var10];
         int var36 = var1.length;
         int var33 = var10 % var36;
         byte var30 = var1[var33];
         byte var26 = (byte)(var24 ^ var30);
         var0[var10] = var26;
         var10++;
      }
   }

   private static byte[] m166() {
      return new byte[]{
         54,
         16,
         14,
         75,
         66,
         97,
         102,
         103,
         55,
         108,
         120,
         15,
         62,
         82,
         107,
         77,
         82,
         38,
         30,
         109,
         9,
         111,
         4,
         46,
         65,
         67,
         95,
         47,
         77,
         43,
         101,
         61,
         94,
         110,
         40,
         2,
         34,
         104,
         32,
         21,
         11,
         3,
         27,
         81,
         35
      };
   }

   private static int m167(int var0, int var1) {
      return var1 ^ var0;
   }
}
