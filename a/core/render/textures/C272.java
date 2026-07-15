package a.core.render.textures;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HttpsURLConnection;
import net.minecraft.client.renderer.IImageBuffer;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C272 implements C387 {
   private static final String f1761 = "Tenacity";
   private static final AtomicInteger f1762;
   private static int f1763;
   private transient int f1764;
   private static String[] f1765 = new String[19];

   public C272() {
      int var4 = 1843134798;
      super();
      m1586(var4, 1126286643);
      var4 = 788382845;
      this.f1764 = 214842464 ^ f1763;
      m1586(var4, 228679595);
   }

   public static C272.HttpResponse httpsConnection(String var0) {
      C272.HttpResponse var9;
      label94: {
         int var22;
         label90: {
            var22 = 1096756100;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 184114210) {
               var22 = 1675898338;

               try {
                  URL var1 = new URL(var0);
                  HttpsURLConnection var4 = (HttpsURLConnection)var1.openConnection();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 522284819) {
                     break label90;
                  }

                  var22 = 838978479;
                  String var13 = oxjndllgut(m1581(), m1580(), var22);
                  String var14 = oxjndllgut(m1582(), m1580(), var22);
                  var4.setRequestProperty(var13, var14);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1878106759) {
                     var22 = 964740162;
                     var4.connect();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -872013295) {
                        var22 = 397149331;
                        String var17 = C410.readInputStream(var4.getInputStream());
                        int var18 = var4.getResponseCode();
                        var9 = new C272.HttpResponse(var17, var18);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1117772648) {
                           break label94;
                        }
                     }
                  }
               } catch (IOException var23) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var22)) {
                     case -1878106759:
                        var22 ^= 1677019005;
                        break;
                     case -1117772648:
                        var22 ^= 1180207169;
                        break;
                     case -872013295:
                        var22 = m1586(var22, 1752451216);
                        break;
                     case 522284819:
                        var22 ^= 839950640;
                        break;
                     default:
                        throw new IOException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1885051246) {
                     var22 ^= 1112172256;
                     var23.printStackTrace();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1644736112) {
                        int var10000 = 920906249 ^ var22;
                        return null;
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 184114210) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (935275051 ^ var22)) {
                  int var25 = 1627891098 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1644736112 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1528388226 ^ var22)) {
                     var25 = 617814028 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -872013295 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (201817180 ^ var22)) {
                        var25 = 1608529163 ^ var22;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1878106759 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (2028841387 ^ var22)) {
                           var25 = 1952296231 ^ var22;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1117772648 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1468364832 ^ var22)) {
                              var25 = 1476885556 ^ var22;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 719847897 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1773879964 ^ var22)) {
                                 var25 = 586782585 ^ var22;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1885051246 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (229600053 ^ var22)
                                    )
                                  {
                                    var25 = 589507274 ^ var22;
                                    throw new IOException();
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 522284819) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1168932970);

         throw new RuntimeException("double");
      }

      int var24 = 295258032;
      return var9;
   }

   public static C272.HttpResponse httpConnection(String var0) {
      int var22 = 553938735;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 136542585) {
         var22 = 388855344;

         C272.HttpResponse var9;
         label91: {
            label110: {
               label89: {
                  try {
                     URL var1 = new URL(var0);
                     HttpURLConnection var4 = (HttpURLConnection)var1.openConnection();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1184124544) {
                        var22 = 1411456896;
                        String var13 = oxjndllgut(m1583(), m1580(), var22);
                        String var14 = oxjndllgut(m1584(), m1580(), var22);
                        var4.setRequestProperty(var13, var14);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1593246718) {
                           break label89;
                        }

                        var22 = 2109419108;
                        var4.connect();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -304516317) {
                           var22 = 1985567774;
                           String var17 = C410.readInputStream(var4.getInputStream());
                           int var18 = var4.getResponseCode();
                           var9 = new C272.HttpResponse(var17, var18);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1295326989) {
                              break label91;
                           }
                        }
                        break label110;
                     }
                  } catch (IOException var23) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var22)) {
                        case -1593246718:
                           var22 ^= 2103166952;
                           break;
                        case -1295326989:
                           var22 ^= 1596163190;
                           break;
                        case -1184124544:
                           var22 ^= 1045933656;
                           break;
                        case -304516317:
                           var22 ^= 1421997580;
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1272365889) {
                        break label110;
                     }

                     var22 ^= 615520545;
                     var23.printStackTrace();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1851132488) {
                        int var10000 = 328744829 ^ var22;
                        return null;
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1184124544) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (2020007624 ^ var22)) {
                        int var26 = 2074733704 ^ var22;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1851132488 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (2137719049 ^ var22)) {
                           var26 = 1688598883 ^ var22;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1593246718) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 42738869
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -224923232
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1009423397
               );

               throw new IllegalAccessException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1295326989) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1024720629 ^ var22)) {
                  int var28 = 787219160 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -304516317 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (683783733 ^ var22)) {
                     var28 = 1811177578 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1272365889 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1445571751 ^ var22)) {
                        var28 = 95752554 ^ var22;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }

         var22 = 802854806;
         return var9;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 136542585) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 168547822);

         throw new RuntimeException("double");
      }
   }

   public static ResourceLocation downloadImage(String var0) {
      int var24 = 1402658685;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1663632406) {
         var24 = 1547515319;
         IImageBuffer var5 = new IImageBuffer() {
            private static int f3038;
            private transient int f3039;
            private static byte[] f3040 = m3207();
            private static String[] f3041 = new String[17];

            {
               int var4 = 663000581;
               m3208(var4, 546018768);
               this.f3039 = 177527111 ^ f3038;
            }

            @Override
            public BufferedImage parseUserSkin(BufferedImage var1) {
               int var5x = 1227004830;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) == 1226104050) {
                  return var1;
               } else {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != 1153922963) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != 101243166
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != 1226104050
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != 929175456
                  );

                  throw new RuntimeException();
               }
            }

            @Override
            public void skinAvailable() {
               int var3 = 786341959;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 1995768377) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 1285839146) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 1468298523
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 1995768377
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 648385987
                  );

                  throw new IllegalAccessException();
               }
            }

            static {
               f3041[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
               f3041[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
               f3041[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
               f3041[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
               f3041[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
               f3041[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
               f3041[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
               f3041[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
               f3041[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
               f3041[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
               f3041[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
               f3041[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
               f3041[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
               f3041[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
               f3041[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
               f3041[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
               f3041[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
               int var3 = new Random(-8971323047580545099L).nextInt();
               f3038 = 409451372 ^ var3;
            }

            public static String iyudtltujl(byte[] var0x, int var1) {
               byte[] var6 = Integer.toString(var1).getBytes();
               int var7 = 0;

               while (true) {
                  int var15 = var0x.length;
                  if (var7 >= var15) {
                     Charset var29 = StandardCharsets.UTF_16;
                     return new String(var0x, var29);
                  }

                  byte var18 = var0x[var7];
                  int var33 = var6.length;
                  int var30 = var7 % var33;
                  byte var26 = var6[var30];
                  byte var20 = (byte)(var18 ^ var26);
                  var0x[var7] = var20;
                  byte var21 = var0x[var7];
                  byte[] var27 = f3040;
                  int var35 = f3040.length;
                  int var32 = var7 % var35;
                  byte var28 = var27[var32];
                  byte var23 = (byte)(var21 ^ var28);
                  var0x[var7] = var23;
                  var7++;
               }
            }

            private static byte[] m3207() {
               return new byte[]{113, 47, 44, 13, 119, 58, 25, 71, 103, 54, 25, 39, 109, 111, 87, 51, 127};
            }

            private static int m3208(int var0x, int var1) {
               return var1 ^ var0x;
            }
         };
         ThreadDownloadImageData var1 = new ThreadDownloadImageData(null, var0, null, var5);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -504779334) {
            var24 = 1476403407;
            StringBuilder var14 = new StringBuilder();
            String var19 = oxjndllgut(m1585(), m1580(), var24);
            StringBuilder var15 = var14.append(var19);
            int var21 = f1762.getAndIncrement();
            String var17 = var15.append(var21).toString();
            ResourceLocation var8 = new ResourceLocation(var17);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1073674630) {
               var24 = 1817728581;
               TextureManager var10 = mc.getTextureManager();
               var10.loadTexture(var8, var1);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1656926763) {
                  return var8;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1073674630) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1720342969 ^ var24)) {
                  int var10000 = 149195884 ^ var24;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1656926763 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (192401010 ^ var24)) {
                     var10000 = 2029306897 ^ var24;
                     throw new IOException("double");
                  }
               }
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -602370142) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1178921675
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -504779334
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1441199407
            );

            throw new IOException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1663632406) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 64027469);

         throw new IOException("double");
      }
   }

   static {
      f1765[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1765[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
      f1765[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
      f1765[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
      f1765[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
      f1765[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
      f1765[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
      f1765[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
      f1765[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
      f1765[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
      f1765[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f1765[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f1765[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
      f1765[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
      f1765[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
      f1765[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
      f1765[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
      f1765[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
      f1765[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var6 = 2081843396;
      int var3 = new Random(1810823815176792667L).nextInt();
      f1763 = -225376693 ^ var3;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -525122013) {
         AtomicInteger var0 = new AtomicInteger();
         f1762 = var0;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -2117528904) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1414367036
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -525122013
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1578306038
         );

         throw new RuntimeException();
      }
   }

   public static String oxjndllgut(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m1580() {
      return new byte[]{
         104, 86, 97, 39, 78, 124, 49, 70, 75, 29, 38, 3, 64, 54, 102, 101, 109, 88, 92, 6, 96, 122, 103, 2, 9, 67, 85, 14, 101, 96, 121, 117, 62, 79
      };
   }

   private static byte[] m1581() {
      return new byte[]{-82, -102, 89, 75, 121, 55, 5, 20, 114, 87, 21, 22, 121, 64, 94, 54, 90, 4, 100, 91, 88, 55};
   }

   private static byte[] m1582() {
      return new byte[]{-82, -102, 89, 74, 121, 33, 5, 31, 114, 68, 21, 88, 121, 104, 94, 37, 90, 24};
   }

   private static byte[] m1583() {
      return new byte[]{-89, -99, 80, 67, 122, 58, 7, 27, 114, 89, 23, 26, 113, 70, 82, 55, 91, 5, 101, 94, 81, 58};
   }

   private static byte[] m1584() {
      return new byte[]{-89, -99, 80, 66, 122, 44, 7, 16, 114, 74, 23, 84, 113, 110, 82, 36, 91, 25};
   }

   private static byte[] m1585() {
      return new byte[]{-89, -99, 86, 126, 122, 34, 2, 30, 123, 67, 23, 89, 119, 101, 82, 20, 94, 31, 108, 66, 81, 43, 80, 64, 61, 92};
   }

   private static int m1586(int var0, int var1) {
      return var0 ^ var1;
   }

   public static class HttpResponse {
      private final String f1589;
      private final int f1590;
      private static int f1591;
      private transient int f1592;
      private static String[] f1593 = new String[19];

      public String getContent() {
         int var5 = 823239008;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -2004022527) {
            return this.f1589;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -2004022527) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 322389821
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1642564594
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 408175771
            );

            throw new RuntimeException();
         }
      }

      public int getResponse() {
         int var5 = 867946666;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1646361263) {
            return this.f1590;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -529960040) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 309568997
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1646361263
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1788264043
            );

            throw new IllegalAccessException();
         }
      }

      public HttpResponse(String var1, int var2) {
         int var10 = 1215303008;
         this.f1592 = 347320768 ^ f1591;
         m1396(var10, 793260446);
         this.f1589 = var1;
         this.f1590 = var2;
      }

      static {
         f1593[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
         f1593[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
         f1593[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
         f1593[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
         f1593[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
         f1593[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
         f1593[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
         f1593[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
         f1593[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
         f1593[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
         f1593[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
         f1593[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
         f1593[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
         f1593[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
         f1593[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
         f1593[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
         f1593[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
         f1593[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
         f1593[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         int var3 = new Random(8470182166487934411L).nextInt();
         f1591 = -2092230643 ^ var3;
      }

      public static String hhpljgydld(byte[] var0, byte[] var1, int var2) {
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

      private static byte[] m1395() {
         return new byte[]{
            66,
            81,
            101,
            119,
            88,
            66,
            24,
            127,
            30,
            7,
            30,
            68,
            15,
            52,
            62,
            9,
            48,
            54,
            61,
            72,
            76,
            84,
            16,
            69,
            101,
            67,
            28,
            22,
            44,
            98,
            53,
            71,
            44,
            127,
            65,
            48,
            103,
            60,
            71,
            30,
            127
         };
      }

      private static int m1396(int var0, int var1) {
         return var0 ^ var1;
      }
   }
}
