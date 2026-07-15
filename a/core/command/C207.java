package a.core.command;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C207 extends C256 {
   private static int f1205;
   private transient int f1206;
   private static byte[] f1207 = m1035();
   private static String[] f1208 = new String[15];

   public C207() {
      int var9 = 2140176977;
      String[] var6 = new String[0];
      super("unbind", "unbinds a module", ".unbind [module]", var6);

      label24:
      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
            case 120030188:
            case 274359387:
               var9 = 1120219847;
               this.f1206 = 659506671 ^ f1205;

               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
                     case 22958244:
                        var9 = 799422613;
                     case 1269099459:
                        break label24;
                     case 1683094021:
                        break;
                     case 2098412463:
                     default:
                        throw new IllegalAccessException();
                  }
               }
            case 828556766:
               break;
            case 855225809:
            default:
               throw new IllegalAccessException();
         }
      }

      int var10000 = 491052909 ^ var9;
   }

   @Override
   public void execute(String[] var1) {
      int var33 = 1622687658;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 96599379) {
         label203: {
            var33 = 1917951578;
            int var6 = var1.length;
            byte var3 = 1;
            if (var6 != var3) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1836256557) {
                  var33 = 1282526402;
                  this.usage();
                  label173:
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1670276626) {
                     label179:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33)) {
                           case 68956358:
                              var33 = 941734601;
                           case 336085391:
                              break label179;
                           case 863265622:
                              break;
                           case 975580810:
                           default:
                              break label173;
                        }
                     }

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33) != 214000068) {
                           throw null;
                        }

                        throw new IllegalAccessException();
                     } catch (IllegalAccessException var34) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var33)) {
                           case -1056057783:
                              var33 = m1038(var33, 1704611353);
                              break;
                           case -469000456:
                              var33 = 1094354703 ^ var33;
                              break;
                           default:
                              throw new RuntimeException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -304109950) {
                        m1038(var33, 2084997940);
                        return;
                     }
                     break label203;
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1670276626) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1517718545);

                  throw new RuntimeException("double");
               }
            } else {
               var33 = m1038(var33, 59583908);
               byte var18 = (byte)(1910289406 ^ var33);
               String var4 = var1[var18];
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1897553933) {
                  var33 = 919523935 ^ var33;

                  label198: {
                     label216: {
                        try {
                           C342 var10 = C359.INSTANCE.getModuleCollection();
                           C72 var5 = var10.getModuleByName(var4);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 949161226) {
                              break label216;
                           }

                           var33 ^= 1355345329;
                           C369 var13 = var5.getKeybind();
                           byte var20 = (byte)(400198672 ^ var33);
                           var13.setCode(var20);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1093377920) {
                              break label198;
                           }

                           var33 ^= 1744141824;
                           StringBuilder var21 = new StringBuilder();
                           String var26 = cpfdalayda(m1036(), var33);
                           StringBuilder var22 = var21.append(var26);
                           String var28 = var5.getName();
                           StringBuilder var23 = var22.append(var28);
                           String var29 = cpfdalayda(m1037(), var33);
                           String var25 = var23.append(var29).toString();
                           this.sendChatWithPrefix(var25);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -2122346365) {
                              break label198;
                           }
                        } catch (Exception var36) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var33)) {
                              case -2122346365:
                                 var33 = 92460946 ^ var33;
                                 break;
                              case -1093377920:
                                 var33 = m1038(var33, 1652009362);
                                 break;
                              case 949161226:
                                 var33 = 851395619 ^ var33;
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1385616365) {
                              break label203;
                           }

                           var33 = 728750073 ^ var33;
                           this.usage();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -166226982) {
                              int var43 = 2134871455 ^ var33;
                              return;
                           }
                           break label198;
                        }

                        var33 ^= 31779825;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1906782453) {
                           var33 = 282588946 ^ var33;

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33) != 203976682) {
                                 throw null;
                              }

                              throw new RuntimeException();
                           } catch (RuntimeException var35) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var33)) {
                                 case -318670799:
                                    var33 = m1038(var33, 709117182);
                                    break;
                                 case 149387163:
                                    var33 = 1995998475 ^ var33;
                                    break;
                                 default:
                                    throw new IOException("Error in hash");
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1088200768) {
                              m1038(var33, 907613212);
                              return;
                           }
                           break label203;
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1906782453) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1868530300 ^ var33)) {
                           int var53 = 411064708 ^ var33;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 949161226 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (2085883691 ^ var33)) {
                              var53 = 1257153725 ^ var33;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1093377920) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1349211391 ^ var33)) {
                        int var49 = 9082052 ^ var33;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -2122346365 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (2101893696 ^ var33)) {
                           var49 = 1703584407 ^ var33;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -166226982 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (79539622 ^ var33)) {
                              var49 = 458316121 ^ var33;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 149387163 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (324850411 ^ var33)) {
                                 var49 = 1345490024 ^ var33;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1897553933) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (322611229 ^ var33)) {
                  int var10000 = 1736597022 ^ var33;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1836256557 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (33193275 ^ var33)) {
                     var10000 = 806368716 ^ var33;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1088200768) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (268243023 ^ var33)) {
               int var44 = 258991445 ^ var33;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1056057783 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (592843543 ^ var33)) {
                  var44 = 840427971 ^ var33;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1385616365 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (672287254 ^ var33)) {
                     var44 = 1797612047 ^ var33;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -318670799 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (2070972336 ^ var33)) {
                        var44 = 1063903781 ^ var33;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -304109950 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (347748369 ^ var33)) {
                           var44 = 185596736 ^ var33;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 267124513) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1678190970
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 96599379
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1388144152
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -469000456
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 425375398
         );

         throw new IOException("double");
      }
   }

   static {
      f1208[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1208[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1208[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f1208[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f1208[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f1208[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f1208[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f1208[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1208[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1208[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1208[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f1208[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f1208[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f1208[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1208[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var3 = new Random(7691219867050391611L).nextInt();
      f1205 = -993505667 ^ var3;
   }

   public static String cpfdalayda(byte[] var0, int var1) {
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
         byte[] var28 = f1207;
         int var35 = f1207.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m1035() {
      return new byte[]{
         15,
         60,
         104,
         16,
         112,
         97,
         9,
         17,
         99,
         63,
         16,
         19,
         125,
         115,
         126,
         79,
         32,
         35,
         50,
         39,
         73,
         121,
         93,
         80,
         83,
         42,
         23,
         94,
         56,
         43,
         31,
         50,
         60,
         28,
         17,
         28,
         52,
         15,
         109,
         30,
         87,
         19,
         1,
         16,
         16,
         9
      };
   }

   private static byte[] m1036() {
      return new byte[]{
         -64, -5, 80, 113, 65, 61, 57, 86, 86, 45, 33, 64, 69, 36, 79, 15, 16, 114, 7, 124, 120, 47, 101, 6, 98, 51, 39, 11, 13, 118, 46, 120, 4, 14
      };
   }

   private static byte[] m1037() {
      return new byte[]{-64, -5, 80, 2, 65, 44, 57, 77, 86, 45, 33, 101, 69, 14, 79, 56, 16, 85};
   }

   private static int m1038(int var0, int var1) {
      return var1 ^ var0;
   }
}
