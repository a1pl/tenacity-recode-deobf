package a.core.util;

import com.google.gson.JsonObject;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.function.Consumer;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C187 {
   private final Map<String, String> f1060;
   private final Map<String, String> f1061;
   private final String f1062;
   private static int f1063;
   private transient int f1064;
   private static byte[] f1065 = m940();
   private static String[] f1066 = new String[15];

   public C187(String var1) {
      int var11 = 2004616637;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
            case 125844578:
            case 544612393:
               this.f1064 = 649568550 ^ f1063;
               HashMap var3 = new HashMap();
               this.f1060 = var3;
               HashMap var7 = new HashMap();
               this.f1061 = var7;
               this.f1062 = var1;
               return;
            case 420264717:
            default:
               throw new IllegalAccessException();
            case 1572058900:
         }
      }
   }

   public C187 modifyGetMap(Consumer<Map<String, String>> var1) {
      int var8 = 78946822;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 631574576) {
         var8 = 912636701;
         Map var5 = this.f1060;
         var1.accept(var5);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1288840983) {
            return this;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1266531253) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1737611678 ^ var8)) {
            int var10000 = 437745807 ^ var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1288840983 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1007643362 ^ var8)) {
               var10000 = 401664560 ^ var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 631574576 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (974839069 ^ var8)) {
                  var10000 = 497287190 ^ var8;
                  throw new IOException();
               }
            }
         }
      }
   }

   public C187 modifyPostMap(Consumer<Map<String, String>> var1) {
      int var8 = 1083445342;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 77628146) {
         var8 = 1183160309;
         Map var5 = this.f1061;
         var1.accept(var5);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 875347882) {
            return this;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 875347882) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1119799770 ^ var8)) {
            int var10000 = 1532170391 ^ var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -2094063253 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (979332549 ^ var8)) {
               var10000 = 317268312 ^ var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 77628146 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1294323408 ^ var8)) {
                  var10000 = 1603181189 ^ var8;
                  throw new IOException();
               }
            }
         }
      }
   }

   public JsonObject post() {
      int var32 = 868525118;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1641733647) {
         var32 = 2085576222;
         String var4 = C379.getApiKey();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -495259405) {
            var32 = 1446137479;
            Map var7 = this.f1060;
            String var2 = sqdsubzepe(m943(), var32);
            var7.put(var2, var4);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1315802054) {
               label144: {
                  var32 = 552497249;
                  Map var10 = this.f1060;
                  String var23 = sqdsubzepe(m942(), var32);
                  String var27 = C379.getProductCode();
                  var10.put(var23, var27);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 125010697) {
                     var32 = 1249443790;
                     String var13 = this.f1062;
                     Map var25 = this.f1060;
                     Map var29 = this.f1061;
                     JsonObject var5 = C379.request(var13, var25, var29);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1405615730) {
                        break label144;
                     }

                     var32 = 176098615;
                     if (var5 == null) {
                        return null;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1408788920) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1408788920) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1286688789);

                        throw new RuntimeException("double");
                     }

                     var32 = 877820581;
                     String var26 = sqdsubzepe(m941(), var32);
                     if (!var5.has(var26)) {
                        m944(var32, 132674259);
                        return null;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1567369943) {
                        var32 = 584595494;
                        if (var5.isJsonObject()) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 381796657) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 381796657) {
                                 }
                              } while (
                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1400364120
                                    || mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1647295567
                                    || mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 92313991
                              );

                              throw new IOException("double");
                           }

                           var32 = 389339152;
                           JsonObject var21 = var5.getAsJsonObject();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1180254080) {
                              var32 = m944(var32, 345410480);

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var32) != 57159108) {
                                    throw null;
                                 }

                                 throw new IllegalAccessException();
                              } catch (IllegalAccessException var33) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var32)) {
                                    case 211463691:
                                       var32 = 669823238 ^ var32;
                                       break;
                                    case 487759104:
                                       var32 = 1172158311 ^ var32;
                                       break;
                                    default:
                                       throw new RuntimeException("Error in hash");
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 872359482) {
                                 m944(var32, 1496477386);
                                 return var21;
                              }
                           }
                           break label144;
                        }

                        var32 = 609340623;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 579757689) {
                           return var5;
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 125010697) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1959281732 ^ var32)) {
                        int var10000 = 1963674366 ^ var32;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1567369943 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (87367165 ^ var32)) {
                           var10000 = 386394374 ^ var32;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 487759104 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (172145489 ^ var32)) {
                              var10000 = 2105718104 ^ var32;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -93564824 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1374226793 ^ var32)) {
                                 var10000 = 1715070507 ^ var32;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 211463691 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1989437372 ^ var32)) {
                                    var10000 = 649198858 ^ var32;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 579757689
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (2077010636 ^ var32)) {
                                       var10000 = 1277183868 ^ var32;
                                       throw new IOException();
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1180254080) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1059970690 ^ var32)) {
                     int var46 = 1621153337 ^ var32;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 872359482 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (996970189 ^ var32)) {
                        var46 = 864025126 ^ var32;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 1405615730 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (150220188 ^ var32)) {
                           var46 = 1055176098 ^ var32;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1315802054) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 593998207);

               throw new IllegalAccessException("double");
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -495259405) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1623801873);

            throw new RuntimeException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1641733647) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1538421384);

         throw new IOException("double");
      }
   }

   static {
      f1066[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
      f1066[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
      f1066[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
      f1066[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
      f1066[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
      f1066[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
      f1066[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
      f1066[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
      f1066[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
      f1066[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
      f1066[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
      f1066[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
      f1066[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
      f1066[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
      f1066[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
      int var3 = new Random(8296131052649533156L).nextInt();
      f1063 = 1190471686 ^ var3;
   }

   public static String sqdsubzepe(byte[] var0, int var1) {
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
         byte[] var28 = f1065;
         int var35 = f1065.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m940() {
      return new byte[]{
         92,
         29,
         20,
         66,
         56,
         10,
         60,
         66,
         88,
         106,
         49,
         71,
         57,
         81,
         10,
         79,
         12,
         122,
         42,
         57,
         117,
         34,
         97,
         112,
         110,
         44,
         102,
         35,
         54,
         2,
         72,
         18,
         124,
         49,
         33,
         77,
         32,
         111,
         34,
         73,
         8,
         7,
         32,
         18,
         79,
         120,
         89,
         122,
         108,
         122,
         114,
         31,
         122,
         31,
         92,
         64,
         68,
         24,
         103,
         37,
         3,
         111,
         66,
         51,
         14,
         74,
         43,
         109,
         5,
         70,
         111,
         24,
         121,
         93,
         84,
         43,
         94,
         91,
         80,
         62,
         88,
         41,
         74,
         34,
         87,
         42,
         56,
         121,
         34,
         63,
         9,
         114,
         95,
         49,
         41,
         69,
         42,
         5,
         36,
         28,
         107,
         100,
         123,
         109,
         82,
         63,
         83,
         36,
         72
      };
   }

   private static byte[] m941() {
      return new byte[]{-102, -43, 35, 8, 10, 95, 9, 9, 105, 34, 6, 31, 1, 13, 58, 9, 52, 46};
   }

   private static byte[] m942() {
      return new byte[]{-105, -41, 38, 6, 1, 79, 14, 25, 97, 59, 4, 0, 13, 11, 61, 9, 56, 28, 31, 111, 71, 121, 88, 35, 92, 125};
   }

   private static byte[] m943() {
      return new byte[]{-109, -42, 32, 31, 9, 92, 11, 15};
   }

   private static int m944(int var0, int var1) {
      return var0 ^ var1;
   }
}
