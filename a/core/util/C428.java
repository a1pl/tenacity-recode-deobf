package a.core.util;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C428 {
   public static boolean keepShadersOnPerspectiveChange;
   public static boolean parallaxFix;
   public static boolean cullingFix;
   public static boolean resourceExploitFix;
   public static boolean layersInTab;
   public static boolean playerVoidRendering;
   public static boolean fixedAlexArms;
   public static boolean fixActionbarOverlap;
   public static boolean skipActionbarFadeInOnRefresh;
   private static int f2621;
   private transient int f2622;
   private static String f2623;
   private static String[] f2624;

   public C428() {
      int var4 = 60245606;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 56480360:
            case 1192745440:
               var4 = 1528293361;
               this.f2622 = 168720343 ^ f2621;

               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
                     case 8260213:
                     case 1242871604:
                        return;
                     case 97008799:
                        break;
                     case 930296323:
                     default:
                        throw new IllegalAccessException();
                  }
               }
            case 531553149:
               break;
            case 787989197:
            default:
               throw new IllegalAccessException();
         }
      }
   }

   static {
      int var17;
      label89: {
         label88: {
            label87: {
               f2624 = new String[18];
               f2624[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2624[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2624[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2624[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2624[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2624[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2624[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2624[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2624[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2624[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2624[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2624[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2624[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2624[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2624[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2624[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2624[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f2624[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               var17 = 1698969248;
               f2623 = ByteBuffer.wrap(m2682()).asCharBuffer().toString();
               int var11 = new Random(5011870570642846441L).nextInt();
               f2621 = 835711305 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 706852099) {
                  var17 = 2060065917;
                  keepShadersOnPerspectiveChange = true;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -699341845) {
                     var17 = 61892157;
                     parallaxFix = false;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 495137256) {
                        break label87;
                     }

                     var17 = 1492635568;
                     cullingFix = true;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -943817342) {
                        break label87;
                     }

                     var17 = 719620322;
                     resourceExploitFix = true;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1461995281) {
                        break label88;
                     }

                     var17 = 357830192;
                     layersInTab = true;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1432325760) {
                        break label89;
                     }

                     var17 = 564168383;
                     playerVoidRendering = true;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 218379769) {
                        break label89;
                     }

                     var17 = 1120631090;
                     fixedAlexArms = true;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 375114130) {
                        var17 = 337748993;
                        fixActionbarOverlap = true;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1592975352) {
                           skipActionbarFadeInOnRefresh = true;
                           return;
                        }
                        break label88;
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -699341845) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1065175857 ^ var17)) {
                     int var10000 = 1993525988 ^ var17;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 706852099 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1899501006 ^ var17)) {
                        var10000 = 1553037042 ^ var17;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 375114130 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (848574167 ^ var17)) {
                           var10000 = 1762261720 ^ var17;
                           throw new IOException();
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 495137256) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1167501570 ^ var17)) {
                  int var24 = 1346263480 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -943817342 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (89486855 ^ var17)) {
                     var24 = 1892383776 ^ var17;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1592975352) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (2038891670 ^ var17)) {
               int var22 = 961692035 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1461995281 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (524561845 ^ var17)) {
                  var22 = 2067042576 ^ var17;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1432325760) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (2038702077 ^ var17)) {
            int var20 = 2137255721 ^ var17;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 218379769 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1490174976 ^ var17)) {
               var20 = 244767801 ^ var17;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   public static String lnjxpovlwo(byte[] var0, int var1) {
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
      String var29 = f2623;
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

   private static byte[] m2682() {
      return new byte[0];
   }
}
