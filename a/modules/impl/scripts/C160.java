package a.modules.impl.scripts;

import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Random;
import jdk.nashorn.api.scripting.JSObject;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C160 extends C72 {
   private final HashMap<String, JSObject> f899;
   private final File f900;
   private boolean f901;
   private static int f902;
   private transient int f903;
   private static byte[] f904 = m749();
   private static String[] f905 = new String[15];

   public C160(String var1, String var2, HashMap<String, JSObject> var3, String var4, File var5) {
      int var20 = 2127154951;
      C16 var8 = C16.SCRIPTS;
      super(var1, var8, var2);
      m869(var20, 154500967);
      var20 = 2013048928;
      this.f903 = 450168522 ^ f902;
      var20 = m869(var20, 48062670);
      var20 = 2031568097 ^ var20;
      this.f901 = true;
      var20 = 171513276 ^ var20;
      this.f899 = var3;
      var20 = 580694487 ^ var20;
      this.f900 = var5;
      var20 = 2076485640 ^ var20;
      this.setAuthor(var4);
      int var10000 = 1889143472 ^ var20;
   }

   @Override
   public void onRender2DEvent(C435 var1) {
      int var45;
      label181: {
         label168: {
            var45 = 530947201;
            label149:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -47389688) {
               var45 = 1420738047;
               HashMap var8 = this.f899;
               String var3 = chrjrvlzum(m756(), var45);
               if (!var8.containsKey(var3)) {
                  return;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1518997510) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1518997510) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 381074708);

                  throw new IllegalAccessException("double");
               }

               var45 = 248868044;

               try {
                  HashMap var11 = this.f899;
                  String var22 = chrjrvlzum(m751(), var45);
                  JSObject var13 = (JSObject)var11.get(var22);
                  Object[] var31 = new Object[1];
                  byte var5 = 0;
                  var31[var5] = var1;
                  var13.call(null, var31);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1990944352) {
                     break label168;
                  }
               } catch (Exception var42) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var45)) {
                     case 1990944352:
                        var45 = m869(var45, 698021365);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 981256649) {
                           var45 ^= 1948121340;
                           String var24 = chrjrvlzum(m750(), var45);
                           C129.scriptError(this, var24);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1701638614) {
                              var45 = 1953331861 ^ var45;
                              var42.printStackTrace();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 972610177) {
                                 break label181;
                              }

                              var45 ^= 490934007;
                              HashMap var19 = this.f899;
                              String var25 = chrjrvlzum(m752(), var45);
                              var19.remove(var25);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -740250311) {
                                 break label181;
                              }

                              var45 = 356939005 ^ var45;
                              C134 var21 = C134.WARNING;
                              StringBuilder var26 = new StringBuilder();
                              String var32 = chrjrvlzum(m753(), var45);
                              StringBuilder var27 = var26.append(var32);
                              String var34 = this.getName();
                              StringBuilder var28 = var27.append(var34);
                              String var35 = chrjrvlzum(m754(), var45);
                              String var30 = var28.append(var35).toString();
                              String var36 = chrjrvlzum(m755(), var45);
                              C432.post(var21, var30, var36, 7.0F);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 2043874001) {
                                 int var10000 = 967206759 ^ var45;
                                 return;
                              }
                              break label168;
                           }
                        }
                        break label149;
                     default:
                        throw new IllegalAccessException("Error in hash");
                  }
               }

               var45 = 2146850056;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -5068733) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -5068733) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 326661431);

                  throw new IOException("double");
               }

               label156:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                     case 42484947:
                        break;
                     case 55074979:
                     default:
                        break label149;
                     case 132987721:
                        var45 = 1609635994;
                     case 1583464842:
                        break label156;
                  }
               }

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45) != 165888091) {
                     throw null;
                  }

                  throw new IllegalAccessException();
               } catch (IllegalAccessException var41) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var45)) {
                     case -653829045:
                        var45 = 1442912695 ^ var45;
                        break;
                     case -7813934:
                        var45 = 1926294180 ^ var45;
                        break;
                     default:
                        throw new IllegalAccessException("Error in hash");
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1762628081) {
                  int var51 = 1002304515 ^ var45;
                  return;
               }
               break label181;
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -7813934) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1879728204 ^ var45)) {
                  int var52 = 1088071576 ^ var45;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 981256649 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1172573508 ^ var45)) {
                     var52 = 452851718 ^ var45;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1701638614 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1033967767 ^ var45)) {
                        var52 = 2044133591 ^ var45;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -47389688 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1294374104 ^ var45)) {
                           var52 = 479267671 ^ var45;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 2043874001) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (519463148 ^ var45)) {
               int var56 = 1394557633 ^ var45;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1990944352 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (847938821 ^ var45)) {
                  var56 = 2114406163 ^ var45;
                  throw new IOException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -740250311) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (290812193 ^ var45)) {
            int var46 = 2040627982 ^ var45;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1762628081 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1125695103 ^ var45)) {
               var46 = 104897668 ^ var45;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 972610177 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (2089836619 ^ var45)) {
                  var46 = 137123702 ^ var45;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1260375576 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1088385634 ^ var45)) {
                     var46 = 742163111 ^ var45;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -653829045 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (371703448 ^ var45)) {
                        var46 = 1010100764 ^ var45;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void onShaderEvent(C212 var1) {
      int var42 = 1016815318;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -455412047) {
         var42 = 1083611515;
         HashMap var8 = this.f899;
         String var3 = chrjrvlzum(m763(), var42);
         label180:
         if (var8.containsKey(var3)) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 78957530) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 78957530) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 891907439);

               throw new IllegalAccessException("double");
            }

            var42 = 343659910;

            try {
               HashMap var11 = this.f899;
               String var22 = chrjrvlzum(m757(), var42);
               JSObject var13 = (JSObject)var11.get(var22);
               Object[] var33 = new Object[1];
               byte var5 = 0;
               var33[var5] = var1;
               var13.call(null, var33);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1545688016) {
                  break label180;
               }
            } catch (Exception var44) {
               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                  case -1545688016:
                     var42 = m869(var42, 2009113427);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 500938411) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 500938411) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (1162145229 ^ var42));

                        int var57 = 1912298116 ^ var42;
                        throw new IllegalAccessException("double");
                     }

                     var42 = 1085939859 ^ var42;
                     String var24 = chrjrvlzum(m762(), var42);
                     C129.scriptError(this, var24);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 403354161) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 403354161) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (1027119769 ^ var42));

                        int var56 = 1758873755 ^ var42;
                        throw new IllegalAccessException("double");
                     }

                     var42 = 983864072 ^ var42;
                     byte var17 = (byte)(430294350 ^ var42);
                     String var26 = var44.getMessage();
                     C129.print((boolean)var17, var26);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -852612496) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -852612496) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (1124998489 ^ var42));

                        int var55 = 1897422495 ^ var42;
                        throw new RuntimeException("double");
                     }

                     var42 = 1241721156 ^ var42;
                     HashMap var19 = this.f899;
                     String var27 = chrjrvlzum(m761(), var42);
                     var19.remove(var27);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1657315246) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1657315246) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (1384209628 ^ var42));

                        int var54 = 1582400016 ^ var42;
                        throw new RuntimeException("double");
                     }

                     var42 = 1921227493 ^ var42;
                     C134 var21 = C134.WARNING;
                     StringBuilder var28 = new StringBuilder();
                     String var34 = chrjrvlzum(m758(), var42);
                     StringBuilder var29 = var28.append(var34);
                     String var36 = this.getName();
                     StringBuilder var30 = var29.append(var36);
                     String var37 = chrjrvlzum(m759(), var42);
                     String var32 = var30.append(var37).toString();
                     String var38 = chrjrvlzum(m760(), var42);
                     C432.post(var21, var32, var38, 7.0F);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 153859961) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 153859961) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (364200509 ^ var42));

                        int var53 = 617812566 ^ var42;
                        throw new RuntimeException("double");
                     }

                     int var10000 = 1571917387 ^ var42;
                     return;
                  default:
                     throw new IOException("Error in hash");
               }
            }

            var42 = 1194060510;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 962549490) {
               var42 = 1177907954;

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42) != 134727809) {
                     throw null;
                  }

                  throw new IllegalAccessException();
               } catch (IllegalAccessException var43) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                     case 630297456:
                        var42 = 1006286785;
                        break;
                     case 833329042:
                        var42 = 2038298461;
                        break;
                     default:
                        throw new IllegalAccessException("Error in hash");
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -873481493) {
                  label160:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                        case 191133241:
                           int var59 = 99160057 ^ var42;
                           return;
                        case 613772026:
                        default:
                           break label160;
                        case 697365185:
                           break;
                        case 2082932299:
                           return;
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -873481493) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (1346846358 ^ var42));

               int var58 = 2130880561 ^ var42;
               throw new IllegalAccessException("double");
            }
         } else {
            label172:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                  case 116566528:
                     break;
                  case 220432840:
                  case 846336461:
                     return;
                  case 1728359018:
                  default:
                     break label172;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -458767069) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (165227394 ^ var42)) {
               int var60 = 579199476 ^ var42;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 962549490 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (80231559 ^ var42)) {
                  var60 = 1057959085 ^ var42;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1545688016 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1201783519 ^ var42)) {
                     var60 = 286603774 ^ var42;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -455412047) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1598235057
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 833329042
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1628557741
         );

         throw new IOException("double");
      }
   }

   @Override
   public void onChatReceivedEvent(C236 var1) {
      int var45;
      label168: {
         var45 = 1893689807;
         label150:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -2030350725) {
            var45 = 943414929;
            HashMap var8 = this.f899;
            String var3 = chrjrvlzum(m764(), var45);
            if (!var8.containsKey(var3)) {
               return;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1042615159) {
               break label168;
            }

            var45 = 1295136715;

            try {
               HashMap var11 = this.f899;
               String var22 = chrjrvlzum(m766(), var45);
               JSObject var13 = (JSObject)var11.get(var22);
               Object[] var33 = new Object[1];
               byte var5 = 0;
               var33[var5] = var1;
               var13.call(null, var33);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1771159130) {
                  break label150;
               }
            } catch (Exception var44) {
               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var45)) {
                  case 1771159130:
                     var45 ^= 223615442;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 53571786) {
                        var45 ^= 1799271458;
                        String var24 = chrjrvlzum(m765(), var45);
                        C129.scriptError(this, var24);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1522848217) {
                           var45 = 776665067 ^ var45;
                           byte var17 = (byte)(85093840 ^ var45);
                           String var26 = var44.getMessage();
                           C129.print((boolean)var17, var26);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 680750720) {
                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 381376801) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (81468410 ^ var45)) {
                                    int var50 = 1853279994 ^ var45;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 680750720
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (586245096 ^ var45)) {
                                       var50 = 1450146359 ^ var45;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }

                           var45 = 1156213592 ^ var45;
                           HashMap var19 = this.f899;
                           String var27 = chrjrvlzum(m767(), var45);
                           var19.remove(var27);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 264254530) {
                              var45 = 883307217 ^ var45;
                              C134 var21 = C134.WARNING;
                              StringBuilder var28 = new StringBuilder();
                              String var34 = chrjrvlzum(m768(), var45);
                              StringBuilder var29 = var28.append(var34);
                              String var36 = this.getName();
                              StringBuilder var30 = var29.append(var36);
                              String var37 = chrjrvlzum(m769(), var45);
                              String var32 = var30.append(var37).toString();
                              String var38 = chrjrvlzum(m770(), var45);
                              C432.post(var21, var32, var38, 7.0F);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1427004725) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1427004725) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (1247664452 ^ var45));

                                 int var49 = 2012286532 ^ var45;
                                 throw new IOException("double");
                              }

                              int var10000 = 66312490 ^ var45;
                              return;
                           }
                           break label168;
                        }
                     }
                     break label150;
                  default:
                     throw new IOException("Error in hash");
               }
            }

            var45 = 621282193;
            label144:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 675290249) {
               label157:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                     case 129999840:
                        var45 = 349935060;
                     case 1876532652:
                        break label157;
                     case 1953993862:
                        break;
                     case 1960148112:
                     default:
                        break label144;
                  }
               }

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45) != 141125265) {
                     throw null;
                  }

                  throw new IOException();
               } catch (IOException var43) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var45)) {
                     case -1495486816:
                        var45 = m869(var45, 1938467733);
                        break;
                     case 381376801:
                        var45 = 1166431589 ^ var45;
                        break;
                     default:
                        throw new RuntimeException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 982118923) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 982118923) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (413516928 ^ var45));

                     int var52 = 158906142 ^ var45;
                     throw new IOException("double");
                  }

                  m869(var45, 301781810);
                  return;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 53571786) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (247836480 ^ var45)) {
               int var53 = 1873533772 ^ var45;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1771159130 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1315747234 ^ var45)) {
                  var53 = 1224694305 ^ var45;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1522848217 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1781648141 ^ var45)) {
                     var53 = 311997557 ^ var45;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 675290249 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (497460820 ^ var45)) {
                        var53 = 136594898 ^ var45;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -2030350725 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1484441965 ^ var45)) {
                           var53 = 891248738 ^ var45;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1250989157 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1323080178 ^ var45)) {
                              var53 = 1597031329 ^ var45;
                              throw new IllegalAccessException();
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 264254530) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1437247090 ^ var45)) {
            int var59 = 1583446717 ^ var45;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1495486816 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1112248387 ^ var45)) {
               var59 = 1301915539 ^ var45;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1042615159 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1961425476 ^ var45)) {
                  var59 = 1099003013 ^ var45;
                  throw new IOException("double");
               }
            }
         }
      }
   }

   @Override
   public void onSafeWalkEvent(C241 var1) {
      int var50;
      label187: {
         label172: {
            var50 = 1069941714;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -30400879) {
               var50 = 1786049597;
               HashMap var8 = this.f899;
               String var3 = chrjrvlzum(m771(), var50);
               if (!var8.containsKey(var3)) {
                  return;
               }

               label158:
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 1403494891) {
                  var50 = 269539201;

                  try {
                     HashMap var11 = this.f899;
                     String var22 = chrjrvlzum(m772(), var50);
                     JSObject var13 = (JSObject)var11.get(var22);
                     Object[] var33 = new Object[1];
                     byte var5 = 0;
                     var33[var5] = var1;
                     var13.call(null, var33);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -2138653688) {
                        break label172;
                     }
                  } catch (Exception var44) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var50)) {
                        case -2138653688:
                           var50 = m869(var50, 142858189);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -996670880) {
                              var50 = 242014668 ^ var50;
                              String var24 = chrjrvlzum(m773(), var50);
                              C129.scriptError(this, var24);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -1208038400) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -1208038400) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != (291406433 ^ var50));

                                 int var54 = 2012075851 ^ var50;
                                 throw new IllegalAccessException("double");
                              }

                              var50 = 551073677 ^ var50;
                              byte var17 = (byte)(908553741 ^ var50);
                              String var26 = var44.getMessage();
                              C129.print((boolean)var17, var26);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -1321504663) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -1321504663) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != (450666255 ^ var50));

                                 int var53 = 1500991291 ^ var50;
                                 throw new IllegalAccessException("double");
                              }

                              var50 = 1768352377 ^ var50;
                              HashMap var19 = this.f899;
                              String var27 = chrjrvlzum(m774(), var50);
                              var19.remove(var27);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -99867742) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -99867742) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != (415602761 ^ var50));

                                 int var52 = 1967049338 ^ var50;
                                 throw new RuntimeException("double");
                              }

                              var50 = 1148710600 ^ var50;
                              C134 var21 = C134.WARNING;
                              StringBuilder var28 = new StringBuilder();
                              String var34 = chrjrvlzum(m775(), var50);
                              StringBuilder var29 = var28.append(var34);
                              String var36 = this.getName();
                              StringBuilder var30 = var29.append(var36);
                              String var37 = chrjrvlzum(m776(), var50);
                              String var32 = var30.append(var37).toString();
                              String var38 = chrjrvlzum(m777(), var50);
                              C432.post(var21, var32, var38, 7.0F);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -642558496) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -642558496) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != (1200218352 ^ var50));

                                 int var51 = 464629324 ^ var50;
                                 throw new IllegalAccessException("double");
                              }

                              int var10000 = 785800886 ^ var50;
                              return;
                           }
                           break label158;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }
                  }

                  var50 = 443322930;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -748383856) {
                     break label187;
                  }

                  label149:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var50)) {
                        case 53625132:
                           var50 = 751706445;
                           break label149;
                        case 1469605824:
                        default:
                           break label187;
                        case 1506927254:
                           break;
                        case 1762893977:
                           break label149;
                     }
                  }

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var50) != 114248779) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var43) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var50)) {
                        case -243462878:
                           var50 = 1280512660 ^ var50;
                           break;
                        case 1718684265:
                           var50 = m869(var50, 1051890301);
                           break;
                        default:
                           throw new RuntimeException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -1813669504) {
                     int var59 = 664569658 ^ var50;
                     return;
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -30400879) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (755299289 ^ var50)) {
                  int var55 = 1327828145 ^ var50;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 1403494891 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (826336506 ^ var50)) {
                     var55 = 634774811 ^ var50;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -1813669504 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (1474323516 ^ var50)) {
                        var55 = 425541536 ^ var50;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -996670880 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (196933786 ^ var50)) {
                           var55 = 285452200 ^ var50;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -2138653688) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 1176129211
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -1358847919
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 1852527192
         );

         throw new IllegalAccessException("double");
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -748383856) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 1415062917);

      throw new RuntimeException("double");
   }

   @Override
   public void onPlayerSendMessageEvent(C349 var1) {
      int var42;
      label176: {
         label161: {
            var42 = 1253379175;
            label150:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1437098810) {
               var42 = 1410371789;
               HashMap var8 = this.f899;
               String var3 = chrjrvlzum(m783(), var42);
               if (!var8.containsKey(var3)) {
                  return;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1601927574) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1601927574) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 142933740);

                  throw new IllegalAccessException("double");
               }

               var42 = 2044714325;

               try {
                  HashMap var11 = this.f899;
                  String var22 = chrjrvlzum(m782(), var42);
                  JSObject var13 = (JSObject)var11.get(var22);
                  Object[] var33 = new Object[1];
                  byte var5 = 0;
                  var33[var5] = var1;
                  var13.call(null, var33);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -822154581) {
                     break label150;
                  }
               } catch (Exception var44) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                     case -822154581:
                        var42 = m869(var42, 1847882359);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1076004592) {
                           break label161;
                        }

                        var42 ^= 1910417408;
                        String var24 = chrjrvlzum(m781(), var42);
                        C129.scriptError(this, var24);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 824719635) {
                           break label161;
                        }

                        var42 = 335705610 ^ var42;
                        byte var17 = (byte)(1915187496 ^ var42);
                        String var26 = var44.getMessage();
                        C129.print((boolean)var17, var26);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1858369213) {
                           break label176;
                        }

                        var42 ^= 1193113442;
                        HashMap var19 = this.f899;
                        String var27 = chrjrvlzum(m784(), var42);
                        var19.remove(var27);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1445973423) {
                           var42 ^= 934482520;
                           C134 var21 = C134.WARNING;
                           StringBuilder var28 = new StringBuilder();
                           String var34 = chrjrvlzum(m778(), var42);
                           StringBuilder var29 = var28.append(var34);
                           String var36 = this.getName();
                           StringBuilder var30 = var29.append(var36);
                           String var37 = chrjrvlzum(m779(), var42);
                           String var32 = var30.append(var37).toString();
                           String var38 = chrjrvlzum(m780(), var42);
                           C432.post(var21, var32, var38, 7.0F);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 340304016) {
                              int var10000 = 1363865582 ^ var42;
                              return;
                           }
                        }
                        break label150;
                     default:
                        throw new RuntimeException("Error in hash");
                  }
               }

               var42 = 725053098;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1505457489) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1505457489) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1441994832);

                  throw new IllegalAccessException("double");
               }

               var42 = m869(var42, 814131095);

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42) != 94924375) {
                     throw null;
                  }

                  throw new RuntimeException();
               } catch (RuntimeException var43) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                     case -1458872184:
                        var42 = 2073653106 ^ var42;
                        break;
                     case -577877528:
                        var42 = 1963575902 ^ var42;
                        break;
                     default:
                        throw new RuntimeException("Error in hash");
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1975524123) {
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                        case 109373495:
                           int var52 = 1031534751 ^ var42;
                           return;
                        case 1028727860:
                        default:
                           break label176;
                        case 1046390328:
                           return;
                        case 1510642666:
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1445973423) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1357779309 ^ var42)) {
                  int var53 = 1468276170 ^ var42;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -822154581 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (38374629 ^ var42)) {
                     var53 = 1382076893 ^ var42;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1437098810 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1212485455 ^ var42)) {
                        var53 = 919101367 ^ var42;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 340304016 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (526528775 ^ var42)) {
                           var53 = 410962154 ^ var42;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1975524123 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1164420440 ^ var42)) {
                              var53 = 1386129044 ^ var42;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1642078238 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1361279080 ^ var42)) {
                                 var53 = 1880295595 ^ var42;
                                 throw new IllegalAccessException();
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1076004592) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (338456465 ^ var42)) {
               int var49 = 1141114564 ^ var42;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 824719635 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (990267711 ^ var42)) {
                  var49 = 1987776741 ^ var42;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1858369213) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (291453149 ^ var42));

      int var51 = 1708797558 ^ var42;
      throw new IllegalAccessException("double");
   }

   @Override
   public void onWorldEvent(C102 var1) {
      int var44 = 1235608716;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1294935138) {
         var44 = 661492179;
         label219:
         if (var1 instanceof C102.Load) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 996970137) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 996970137) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 564684196
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 356680561
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 2134148397
               );

               throw new RuntimeException("double");
            }

            label233: {
               var44 = 1872743842;
               HashMap var10 = this.f899;
               String var3 = chrjrvlzum(m790(), var44);
               label206:
               if (var10.containsKey(var3)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 2097048851) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 2097048851) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1220284201);

                     throw new IOException("double");
                  }

                  var44 = 1340723620;

                  try {
                     HashMap var13 = this.f899;
                     String var24 = chrjrvlzum(m785(), var44);
                     JSObject var15 = (JSObject)var13.get(var24);
                     Object[] var35 = new Object[1];
                     byte var5 = 0;
                     var35[var5] = var1;
                     var15.call(null, var35);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 2135854370) {
                        break label206;
                     }
                  } catch (Exception var46) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var44)) {
                        case 2135854370:
                           var44 = 1161620004 ^ var44;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1453972480) {
                              break label233;
                           }

                           var44 = 384064601 ^ var44;
                           String var26 = chrjrvlzum(m791(), var44);
                           C129.scriptError(this, var26);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -510968120) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -510968120) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (169825008 ^ var44));

                              int var53 = 649829673 ^ var44;
                              throw new IOException("double");
                           }

                           var44 = 432531666 ^ var44;
                           byte var19 = (byte)(100044555 ^ var44);
                           String var28 = var46.getMessage();
                           C129.print((boolean)var19, var28);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 800356440) {
                              break label219;
                           }

                           var44 = 830005464 ^ var44;
                           HashMap var21 = this.f899;
                           String var29 = chrjrvlzum(m789(), var44);
                           var21.remove(var29);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1535934823) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1535934823) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (660528131 ^ var44));

                              int var52 = 1615736192 ^ var44;
                              throw new RuntimeException("double");
                           }

                           var44 = 1205076803 ^ var44;
                           C134 var23 = C134.WARNING;
                           StringBuilder var30 = new StringBuilder();
                           String var36 = chrjrvlzum(m786(), var44);
                           StringBuilder var31 = var30.append(var36);
                           String var38 = this.getName();
                           StringBuilder var32 = var31.append(var38);
                           String var39 = chrjrvlzum(m787(), var44);
                           String var34 = var32.append(var39).toString();
                           String var40 = chrjrvlzum(m788(), var44);
                           C432.post(var23, var34, var40, 7.0F);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1697422205) {
                              int var10000 = 557459902 ^ var44;
                              return;
                           }
                           break label206;
                        default:
                           throw new RuntimeException("Error in hash");
                     }
                  }

                  var44 = 1163731718;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 719919154) {
                     label193:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                           case 107230854:
                              var44 = 1524425209;
                           case 374975682:
                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44) != 765710) {
                                    throw null;
                                 }

                                 throw new RuntimeException();
                              } catch (RuntimeException var45) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var44)) {
                                    case -689500214:
                                       var44 = m869(var44, 597996404);
                                       break;
                                    case 356680561:
                                       var44 ^= 1540358883;
                                       break;
                                    default:
                                       throw new RuntimeException("Error in hash");
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -876440469) {
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                                       case 190408329:
                                          int var57 = 722999203 ^ var44;
                                          return;
                                       case 1133883218:
                                       default:
                                          break label233;
                                       case 1808545282:
                                          break;
                                       case 1849936135:
                                          return;
                                    }
                                 }
                              }
                              break label193;
                           case 416350526:
                              break;
                           case 539709961:
                           default:
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -689500214) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 920232207);

                              throw new RuntimeException("double");
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 719919154) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (563125635 ^ var44)) {
                        int var54 = 429511523 ^ var44;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -876440469 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1689913191 ^ var44)) {
                           var54 = 599607321 ^ var44;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               } else {
                  label170:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                        case 138801654:
                        case 693007652:
                           return;
                        case 533029149:
                        default:
                           break label170;
                        case 1501255569:
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1697422205) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (520879720 ^ var44)) {
                     int var58 = 1462906699 ^ var44;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 2135854370 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (718538419 ^ var44)) {
                        var58 = 1376246693 ^ var44;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1828574862 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1839649465 ^ var44)) {
                           var58 = 1366235386 ^ var44;
                           throw new IOException();
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1453972480) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (451137077 ^ var44));

            int var56 = 1348063290 ^ var44;
            throw new IllegalAccessException("double");
         } else {
            label218:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                  case 207908325:
                  case 902197927:
                     return;
                  case 344286362:
                     break;
                  case 1055272988:
                  default:
                     break label218;
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 800356440) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (766088602 ^ var44));

         int var61 = 1782314396 ^ var44;
         throw new IOException("double");
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1294935138) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1397092814);

         throw new IllegalAccessException("double");
      }
   }

   @Override
   public void onRender3DEvent(C363 var1) {
      int var42 = 198792070;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1590336560) {
         label176: {
            var42 = 844937523;
            HashMap var8 = this.f899;
            String var3 = chrjrvlzum(m797(), var42);
            if (var8.containsKey(var3)) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1830434407) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1830434407) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1510108623
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1455434451
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1641742797
                  );

                  throw new IOException("double");
               }

               var42 = 1788845295;

               try {
                  HashMap var11 = this.f899;
                  String var22 = chrjrvlzum(m793(), var42);
                  JSObject var13 = (JSObject)var11.get(var22);
                  Object[] var33 = new Object[1];
                  byte var5 = 0;
                  var33[var5] = var1;
                  var13.call(null, var33);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1425860475) {
                     break label176;
                  }
               } catch (Exception var44) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                     case 1425860475:
                        var42 ^= 1117284699;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1077915041) {
                           var42 ^= 537970943;
                           String var24 = chrjrvlzum(m792(), var42);
                           C129.scriptError(this, var24);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1085925976) {
                              var42 ^= 109436938;
                              byte var17 = (byte)(244505921 ^ var42);
                              String var26 = var44.getMessage();
                              C129.print((boolean)var17, var26);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1956047368) {
                                 var42 = 347182904 ^ var42;
                                 HashMap var19 = this.f899;
                                 String var27 = chrjrvlzum(m798(), var42);
                                 var19.remove(var27);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -786803768) {
                                    var42 ^= 1160957712;
                                    C134 var21 = C134.WARNING;
                                    StringBuilder var28 = new StringBuilder();
                                    String var34 = chrjrvlzum(m794(), var42);
                                    StringBuilder var29 = var28.append(var34);
                                    String var36 = this.getName();
                                    StringBuilder var30 = var29.append(var36);
                                    String var37 = chrjrvlzum(m795(), var42);
                                    String var32 = var30.append(var37).toString();
                                    String var38 = chrjrvlzum(m796(), var42);
                                    C432.post(var21, var32, var38, 7.0F);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -125031606) {
                                       int var50 = 638716877 ^ var42;
                                       return;
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -786803768) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1087684143 ^ var42)) {
                                       int var10000 = 1182739180 ^ var42;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -937659101
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (910476093 ^ var42)) {
                                          var10000 = 1939257615 ^ var42;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -125031606
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (2040603935 ^ var42)) {
                                             var10000 = 2138704547 ^ var42;
                                             throw new RuntimeException("double");
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                        break label176;
                     default:
                        throw new IOException("Error in hash");
                  }
               }

               var42 = 354194394;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1461412144) {
                  break label176;
               }

               var42 = 1813087136;

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42) != 23167767) {
                     throw null;
                  }

                  throw new IOException();
               } catch (IOException var43) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                     case 1455434451:
                        var42 = m869(var42, 582223405);
                        break;
                     case 1619795203:
                        var42 = 1215038327;
                        break;
                     default:
                        throw new IOException("Error in hash");
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1130372026) {
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                        case 134554114:
                           return;
                        case 206638810:
                           int var51 = 829394387 ^ var42;
                           return;
                        case 1154148961:
                           break;
                        case 2138774681:
                        default:
                           break label176;
                     }
                  }
               }
            } else {
               label154:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                     case 26449038:
                     case 352153867:
                        return;
                     case 343886075:
                        break;
                     case 1449588464:
                     default:
                        break label154;
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1130372026) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (207097298 ^ var42));

            int var57 = 1784273172 ^ var42;
            throw new IOException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1956047368) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (761260498 ^ var42)) {
               int var52 = 386964944 ^ var42;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1077915041 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (766226025 ^ var42)) {
                  var52 = 786768092 ^ var42;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1425860475 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (112039907 ^ var42)) {
                     var52 = 540097261 ^ var42;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1461412144 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1463290026 ^ var42)) {
                        var52 = 1841074179 ^ var42;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1085925976 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (250793778 ^ var42)) {
                           var52 = 69633760 ^ var42;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1590336560) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 563792650
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1619795203
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 381810095
         );

         throw new RuntimeException("double");
      }
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var48 = 1427740799;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == -1462975494) {
         var48 = 2030358876;
         String var24 = this.getAuthor();
         this.setSuffix(var24);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == -936998173) {
            var48 = 1512500895;
            HashMap var9 = this.f899;
            String var25 = chrjrvlzum(m799(), var48);
            if (!var9.containsKey(var25)) {
               m869(var48, 1646441326);
               return;
            } else {
               label189: {
                  label166:
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == -784894726) {
                     var48 = 1275454524;

                     try {
                        HashMap var12 = this.f899;
                        String var26 = chrjrvlzum(m800(), var48);
                        JSObject var14 = (JSObject)var12.get(var26);
                        Object[] var39 = new Object[1];
                        byte var5 = 0;
                        var39[var5] = var1;
                        var14.call(null, var39);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != 1613701602) {
                           break label189;
                        }
                     } catch (Exception var50) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var48)) {
                           case 1613701602:
                              var48 = m869(var48, 1029032913);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != -1971224725) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != -1971224725) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != (64864834 ^ var48));

                                 int var64 = 1417968189 ^ var48;
                                 throw new IOException("double");
                              }

                              var48 = 1877015414 ^ var48;
                              String var28 = chrjrvlzum(m801(), var48);
                              C129.scriptError(this, var28);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != -175725352) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != -175725352) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != (1435832158 ^ var48));

                                 int var63 = 1088825024 ^ var48;
                                 throw new RuntimeException("double");
                              }

                              var48 = 2125810365 ^ var48;
                              byte var18 = (byte)(1610980902 ^ var48);
                              String var30 = var50.getMessage();
                              C129.print((boolean)var18, var30);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == 2945331) {
                                 var48 = 448659731 ^ var48;
                                 PrintStream var19 = System.out;
                                 String var32 = var50.getMessage();
                                 var19.println(var32);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == -706938453) {
                                    var48 = 1524535768 ^ var48;
                                    C134 var20 = C134.WARNING;
                                    StringBuilder var33 = new StringBuilder();
                                    String var40 = chrjrvlzum(m803(), var48);
                                    StringBuilder var34 = var33.append(var40);
                                    String var42 = this.getName();
                                    StringBuilder var35 = var34.append(var42);
                                    String var43 = chrjrvlzum(m804(), var48);
                                    String var37 = var35.append(var43).toString();
                                    String var44 = chrjrvlzum(m805(), var48);
                                    C432.post(var20, var37, var44, 7.0F);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != 52983657) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != 52983657) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != (1070098506 ^ var48));

                                       int var62 = 922003667 ^ var48;
                                       throw new IOException("double");
                                    }

                                    var48 = 591638725 ^ var48;
                                    HashMap var22 = this.f899;
                                    String var38 = chrjrvlzum(m802(), var48);
                                    var22.remove(var38);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != 422965568) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != 422965568) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != (1207388894 ^ var48));

                                       int var61 = 65770339 ^ var48;
                                       throw new IllegalAccessException("double");
                                    }

                                    int var60 = 992142297 ^ var48;
                                    return;
                                 }
                                 break label189;
                              }
                              break label166;
                           default:
                              throw new IllegalAccessException("Error in hash");
                        }
                     }

                     var48 = 1056086513;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == -141242487) {
                        label151:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var48)) {
                              case 167130288:
                                 var48 = 449364346;
                              case 1195203178:
                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var48) != 65334292) {
                                       throw null;
                                    }

                                    throw new RuntimeException();
                                 } catch (RuntimeException var49) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var48)) {
                                       case -1571760757:
                                          var48 = m869(var48, 1953480363);
                                          break;
                                       case -700052528:
                                          var48 = m869(var48, 451765600);
                                          break;
                                       default:
                                          throw new IllegalAccessException("Error in hash");
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == 19734736) {
                                    m869(var48, 941750763);
                                    return;
                                 }
                                 break label151;
                              case 1302454579:
                                 break;
                              case 2054996783:
                              default:
                                 break label151;
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != 2945331) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == (475003292 ^ var48)) {
                        int var65 = 2042676163 ^ var48;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == -141242487 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == (395034623 ^ var48)) {
                           var65 = 119961786 ^ var48;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == 19734736 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == (108192288 ^ var48)) {
                              var65 = 1566191642 ^ var48;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == -784894726 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == (812717011 ^ var48)) {
                                 var65 = 894920140 ^ var48;
                                 throw new IOException();
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != -706938453) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == (1187380686 ^ var48)) {
                     int var69 = 1936550277 ^ var48;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == 1613701602 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == (2046915103 ^ var48)) {
                        var69 = 1977863035 ^ var48;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != -1462975494) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == (2041364071 ^ var48)) {
            int var10000 = 590400101 ^ var48;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == -1071452279 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == (266186203 ^ var48)) {
               var10000 = 600727424 ^ var48;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == -936998173 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == (2118287628 ^ var48)) {
                  var10000 = 219943320 ^ var48;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == -1571760757 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == (791475989 ^ var48)) {
                     var10000 = 64910379 ^ var48;
                     throw new IOException("double");
                  }
               }
            }
         }
      }
   }

   @Override
   public void onMoveEvent(C194 var1) {
      int var45;
      label176: {
         var45 = 1359271537;
         label158:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -2010729590) {
            var45 = 375751913;
            HashMap var8 = this.f899;
            String var3 = chrjrvlzum(m812(), var45);
            if (!var8.containsKey(var3)) {
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                     case 191145958:
                     case 889835193:
                        return;
                     case 240351119:
                     default:
                        break label176;
                     case 1405867788:
                  }
               }
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1288951992) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1288951992) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 231933702);

               throw new IOException("double");
            }

            var45 = 1679865264;

            try {
               HashMap var11 = this.f899;
               String var22 = chrjrvlzum(m806(), var45);
               JSObject var13 = (JSObject)var11.get(var22);
               Object[] var33 = new Object[1];
               byte var5 = 0;
               var33[var5] = var1;
               var13.call(null, var33);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 554020227) {
                  break label158;
               }
            } catch (Exception var44) {
               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var45)) {
                  case 554020227:
                     var45 = m869(var45, 239156960);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1393318531) {
                        var45 = 448573789 ^ var45;
                        String var24 = chrjrvlzum(m810(), var45);
                        C129.scriptError(this, var24);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -2031497109) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -2031497109) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (1221855670 ^ var45));

                           int var51 = 1501029478 ^ var45;
                           throw new IllegalAccessException("double");
                        }

                        var45 = 32249307 ^ var45;
                        byte var17 = (byte)(1899048918 ^ var45);
                        String var26 = var44.getMessage();
                        C129.print((boolean)var17, var26);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1987477837) {
                           var45 = 553450168 ^ var45;
                           HashMap var19 = this.f899;
                           String var27 = chrjrvlzum(m811(), var45);
                           var19.remove(var27);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1905349774) {
                              var45 = 1916222924 ^ var45;
                              C134 var21 = C134.WARNING;
                              StringBuilder var28 = new StringBuilder();
                              String var34 = chrjrvlzum(m807(), var45);
                              StringBuilder var29 = var28.append(var34);
                              String var36 = this.getName();
                              StringBuilder var30 = var29.append(var36);
                              String var37 = chrjrvlzum(m808(), var45);
                              String var32 = var30.append(var37).toString();
                              String var38 = chrjrvlzum(m809(), var45);
                              C432.post(var21, var32, var38, 7.0F);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 534201617) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 534201617) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (1929142045 ^ var45));

                                 int var50 = 229260037 ^ var45;
                                 throw new IOException("double");
                              }

                              int var10000 = 1335225242 ^ var45;
                              return;
                           }
                           break label176;
                        }
                     }
                     break label158;
                  default:
                     throw new IllegalAccessException("Error in hash");
               }
            }

            var45 = 596671294;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 478403057) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 478403057) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 2025394392);

               throw new RuntimeException("double");
            }

            var45 = 1442395559;

            try {
               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45) != 110264842) {
                  throw null;
               }

               throw new IOException();
            } catch (IOException var43) {
               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var45)) {
                  case -1844352855:
                     var45 = m869(var45, 746714432);
                     break;
                  case -1345737414:
                     var45 = 516151381;
                     break;
                  default:
                     throw new IllegalAccessException("Error in hash");
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -165756248) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -165756248) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (1521093996 ^ var45));

                  int var53 = 993393081 ^ var45;
                  throw new IllegalAccessException("double");
               }
            }

            label166:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                  case 194735591:
                     int var52 = 1923930989 ^ var45;
                     return;
                  case 648377983:
                     break;
                  case 1318041819:
                  default:
                     break label166;
                  case 1584804365:
                     return;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1987477837) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (2088221599 ^ var45)) {
               int var54 = 818155306 ^ var45;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1393318531 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (179734495 ^ var45)) {
                  var54 = 1473627751 ^ var45;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 554020227 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1551655260 ^ var45)) {
                     var54 = 1651536892 ^ var45;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -2010729590 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1991656339 ^ var45)) {
                        var54 = 1332925375 ^ var45;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1905349774) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (686808339 ^ var45));

      int var58 = 1441718575 ^ var45;
      throw new IOException("double");
   }

   @Override
   public void onTickEvent(C320 var1) {
      int var46;
      label159: {
         var46 = 2106768841;
         label149:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -325718453) {
            var46 = 291892239;
            HashMap var8 = this.f899;
            String var3 = chrjrvlzum(m818(), var46);
            if (!var8.containsKey(var3)) {
               m869(var46, 15757050);
               return;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1959829384) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1959829384) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1974723888
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 364638496
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 2125455954
               );

               throw new IOException("double");
            }

            var46 = 1610498772;

            try {
               HashMap var11 = this.f899;
               String var22 = chrjrvlzum(m814(), var46);
               JSObject var13 = (JSObject)var11.get(var22);
               Object[] var33 = new Object[1];
               byte var5 = 0;
               var33[var5] = var1;
               var13.call(null, var33);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -911710) {
                  break label159;
               }
            } catch (Exception var44) {
               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var46)) {
                  case -911710:
                     var46 = m869(var46, 488370366);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 388862802) {
                        var46 = 360048464 ^ var46;
                        String var24 = chrjrvlzum(m819(), var46);
                        C129.scriptError(this, var24);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1132287534) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1132287534) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (1260165038 ^ var46));

                           int var51 = 1725778194 ^ var46;
                           throw new IllegalAccessException("double");
                        }

                        var46 = 511470711 ^ var46;
                        byte var17 = (byte)(1240217933 ^ var46);
                        String var26 = var44.getMessage();
                        C129.print((boolean)var17, var26);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1331808874) {
                           var46 ^= 1576820841;
                           HashMap var19 = this.f899;
                           String var27 = chrjrvlzum(m813(), var46);
                           var19.remove(var27);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1602041568) {
                              var46 = 1637883190 ^ var46;
                              C134 var21 = C134.WARNING;
                              StringBuilder var28 = new StringBuilder();
                              String var34 = chrjrvlzum(m815(), var46);
                              StringBuilder var29 = var28.append(var34);
                              String var36 = this.getName();
                              StringBuilder var30 = var29.append(var36);
                              String var37 = chrjrvlzum(m816(), var46);
                              String var32 = var30.append(var37).toString();
                              String var38 = chrjrvlzum(m817(), var46);
                              C432.post(var21, var32, var38, 7.0F);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1383980909) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1383980909) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (1946100619 ^ var46));

                                 int var50 = 883487446 ^ var46;
                                 throw new RuntimeException("double");
                              }

                              int var10000 = 1680197351 ^ var46;
                              return;
                           }
                        }
                     }
                     break label149;
                  default:
                     throw new RuntimeException("Error in hash");
               }
            }

            var46 = 484580575;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -418322696) {
               var46 = 45579812;

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46) != 42730742) {
                     throw null;
                  }

                  throw new RuntimeException();
               } catch (RuntimeException var43) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var46)) {
                     case -1419082824:
                        var46 = 1771917285;
                        break;
                     case 364638496:
                        var46 = m869(var46, 2096111506);
                        break;
                     default:
                        throw new IllegalAccessException("Error in hash");
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -231010893) {
                  m869(var46, 1876091715);
                  return;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -325718453) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (153960908 ^ var46)) {
               int var52 = 1371205141 ^ var46;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 388862802 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (579837262 ^ var46)) {
                  var52 = 1486798611 ^ var46;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -418322696 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1793694634 ^ var46)) {
                     var52 = 1690622620 ^ var46;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -231010893 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1521797933 ^ var46)) {
                        var52 = 411381980 ^ var46;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1419082824 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1063649067 ^ var46)) {
                           var52 = 1283655178 ^ var46;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1934878808 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (789951664 ^ var46)) {
                              var52 = 2073172025 ^ var46;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1602041568 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (961684627 ^ var46)) {
                                 var52 = 1770882709 ^ var46;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1331808874 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1397141779 ^ var46)
                                    )
                                  {
                                    var52 = 330852310 ^ var46;
                                    throw new RuntimeException();
                                 }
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
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -911710) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1614980763);

      throw new IOException("double");
   }

   @Override
   public void onPacketSendEvent(C56 var1) {
      int var42 = 30949733;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 247597864) {
         var42 = 1876251883;
         HashMap var8 = this.f899;
         String var3 = chrjrvlzum(m824(), var42);
         if (!var8.containsKey(var3)) {
            m869(var42, 762290784);
            return;
         } else {
            label184: {
               label182: {
                  label172: {
                     label156:
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 2125113179) {
                        var42 = 1272151207;

                        try {
                           HashMap var11 = this.f899;
                           String var22 = chrjrvlzum(m825(), var42);
                           JSObject var13 = (JSObject)var11.get(var22);
                           Object[] var33 = new Object[1];
                           byte var5 = 0;
                           var33[var5] = var1;
                           var13.call(null, var33);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1587275066) {
                              break label172;
                           }
                        } catch (Exception var44) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                              case 1587275066:
                                 var42 = 1849798664 ^ var42;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 748053881) {
                                    break label184;
                                 }

                                 var42 = 1208316796 ^ var42;
                                 String var24 = chrjrvlzum(m826(), var42);
                                 C129.scriptError(this, var24);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1824390811) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1824390811) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (528522611 ^ var42));

                                    int var49 = 485922001 ^ var42;
                                    throw new IllegalAccessException("double");
                                 }

                                 var42 = 119671596 ^ var42;
                                 byte var17 = (byte)(1790293247 ^ var42);
                                 String var26 = var44.getMessage();
                                 C129.print((boolean)var17, var26);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1437444091) {
                                    break label184;
                                 }

                                 var42 = 808883858 ^ var42;
                                 HashMap var19 = this.f899;
                                 String var27 = chrjrvlzum(m820(), var42);
                                 var19.remove(var27);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -736554134) {
                                    var42 = 1309321527 ^ var42;
                                    C134 var21 = C134.WARNING;
                                    StringBuilder var28 = new StringBuilder();
                                    String var34 = chrjrvlzum(m821(), var42);
                                    StringBuilder var29 = var28.append(var34);
                                    String var36 = this.getName();
                                    StringBuilder var30 = var29.append(var36);
                                    String var37 = chrjrvlzum(m822(), var42);
                                    String var32 = var30.append(var37).toString();
                                    String var38 = chrjrvlzum(m823(), var42);
                                    C432.post(var21, var32, var38, 7.0F);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1538499888) {
                                       break label184;
                                    }

                                    int var10000 = 1446215121 ^ var42;
                                    return;
                                 }
                                 break label156;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }
                        }

                        var42 = 685085092;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1185713441) {
                           break label182;
                        }

                        label144:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                              case 253616888:
                                 var42 = 414888658;
                              case 976191981:
                                 break label144;
                              case 1211165237:
                              default:
                                 break label182;
                              case 1225278190:
                           }
                        }

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42) != 266969804) {
                              throw null;
                           }

                           throw new IOException();
                        } catch (IOException var43) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                              case -1729067398:
                                 var42 = m869(var42, 923565050);
                                 break;
                              case -975858032:
                                 var42 = 2091440615 ^ var42;
                                 break;
                              default:
                                 throw new RuntimeException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 546527659) {
                           int var58 = 648584638 ^ var42;
                           return;
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 2125113179) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1118451374 ^ var42)) {
                           int var55 = 735022972 ^ var42;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 546527659 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1363528703 ^ var42)) {
                              var55 = 551993467 ^ var42;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -736554134 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1270467123 ^ var42)) {
                                 var55 = 549689279 ^ var42;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1587275066) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1751779344);

                  throw new IOException("double");
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -975858032) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 2098991604
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 366457946
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 672952642
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1185713441
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1388254014
               );

               throw new IOException("double");
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1437444091) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (478236435 ^ var42)) {
            int var50 = 166698543 ^ var42;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1729067398 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1584190221 ^ var42)) {
               var50 = 2011775476 ^ var42;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1538499888 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (278129624 ^ var42)) {
                  var50 = 1981876676 ^ var42;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 748053881 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1788990576 ^ var42)) {
                     var50 = 80266204 ^ var42;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 247597864 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1609925675 ^ var42)) {
                        var50 = 2125611247 ^ var42;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void onPacketReceiveEvent(C39 var1) {
      int var42 = 1923221567;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1794096645) {
         var42 = 1009103870;
         HashMap var8 = this.f899;
         String var3 = chrjrvlzum(m829(), var42);
         label159:
         if (var8.containsKey(var3)) {
            label186: {
               label174: {
                  label148:
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -517103631) {
                     var42 = 1630634516;

                     try {
                        HashMap var11 = this.f899;
                        String var22 = chrjrvlzum(m833(), var42);
                        JSObject var13 = (JSObject)var11.get(var22);
                        Object[] var33 = new Object[1];
                        byte var5 = 0;
                        var33[var5] = var1;
                        var13.call(null, var33);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 160174243) {
                           break label174;
                        }
                     } catch (Exception var44) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                           case 160174243:
                              var42 = m869(var42, 1466529178);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1295532943) {
                                 break label186;
                              }

                              var42 ^= 1220710352;
                              String var24 = chrjrvlzum(m828(), var42);
                              C129.scriptError(this, var24);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -187448589) {
                                 var42 ^= 1368728465;
                                 byte var17 = (byte)(789535695 ^ var42);
                                 String var26 = var44.getMessage();
                                 C129.print((boolean)var17, var26);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 2021318265) {
                                    var42 ^= 1284346101;
                                    HashMap var19 = this.f899;
                                    String var27 = chrjrvlzum(m827(), var42);
                                    var19.remove(var27);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 471226835) {
                                       var42 ^= 228726382;
                                       C134 var21 = C134.WARNING;
                                       StringBuilder var28 = new StringBuilder();
                                       String var34 = chrjrvlzum(m830(), var42);
                                       StringBuilder var29 = var28.append(var34);
                                       String var36 = this.getName();
                                       StringBuilder var30 = var29.append(var36);
                                       String var37 = chrjrvlzum(m831(), var42);
                                       String var32 = var30.append(var37).toString();
                                       String var38 = chrjrvlzum(m832(), var42);
                                       C432.post(var21, var32, var38, 7.0F);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1896278691) {
                                          int var10000 = 2065653568 ^ var42;
                                          return;
                                       }
                                       break label159;
                                    }
                                 }
                              }
                              break label148;
                           default:
                              throw new IllegalAccessException("Error in hash");
                        }
                     }

                     var42 = 1318279464;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1956301122) {
                        label138:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                              case 138228270:
                                 var42 = 402172774;
                              case 1634784642:
                                 break label138;
                              case 2067932380:
                              default:
                                 break label186;
                              case 2119902409:
                           }
                        }

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42) != 242342893) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var43) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                              case -1077585104:
                                 var42 ^= 1890533514;
                                 break;
                              case 1856121881:
                                 var42 = m869(var42, 1250143855);
                                 break;
                              default:
                                 throw new IOException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 985620323) {
                           int var57 = 1919445496 ^ var42;
                           return;
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 2021318265) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1140179732 ^ var42)) {
                        int var48 = 1558707039 ^ var42;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1077585104 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1893684318 ^ var42)) {
                           var48 = 699819795 ^ var42;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -517103631 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (971755700 ^ var42)) {
                              var48 = 439491276 ^ var42;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1956301122 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (163509993 ^ var42)) {
                                 var48 = 604182961 ^ var42;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1443098464
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1896934043 ^ var42)) {
                                    var48 = 176018046 ^ var42;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -187448589
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1698243809 ^ var42)) {
                                       var48 = 2009270407 ^ var42;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 985620323
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1769353435 ^ var42)) {
                                          var48 = 907788528 ^ var42;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1856121881
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1454707251 ^ var42)) {
                                             var48 = 1314343813 ^ var42;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 471226835
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1943920424 ^ var42)) {
                                                var48 = 866388088 ^ var42;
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
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 160174243) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1318716820);

               throw new IllegalAccessException("double");
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1295532943) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (1324276952 ^ var42));

            int var47 = 605503852 ^ var42;
            throw new RuntimeException("double");
         } else {
            label158:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                  case 76099737:
                  case 1011775127:
                     return;
                  case 926845587:
                     break;
                  case 1857050683:
                  default:
                     break label158;
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1896278691) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (410699471 ^ var42));

         int var58 = 1662740005 ^ var42;
         throw new IllegalAccessException("double");
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1794096645) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1848856188);

         throw new RuntimeException("double");
      }
   }

   @Override
   public void onAttackEvent(C286 var1) {
      int var42 = 1312695939;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1911632922) {
         var42 = 53838661;
         HashMap var8 = this.f899;
         String var3 = chrjrvlzum(m838(), var42);
         if (!var8.containsKey(var3)) {
            m869(var42, 1275798669);
         } else {
            label151: {
               label177: {
                  label149: {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 430709288) {
                        var42 = 1261810639;

                        try {
                           HashMap var11 = this.f899;
                           String var22 = chrjrvlzum(m840(), var42);
                           JSObject var13 = (JSObject)var11.get(var22);
                           Object[] var33 = new Object[1];
                           byte var5 = 0;
                           var33[var5] = var1;
                           var13.call(null, var33);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1504550522) {
                              break label149;
                           }
                        } catch (Exception var44) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                              case 1504550522:
                                 var42 = m869(var42, 1970697574);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -232901303) {
                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1653849312) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (437076572 ^ var42)) {
                                          int var49 = 1324471207 ^ var42;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -232901303
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1593400859 ^ var42)) {
                                             var49 = 1052097387 ^ var42;
                                             throw new RuntimeException("double");
                                          }
                                       }
                                    }
                                 }

                                 var42 = 2104776239 ^ var42;
                                 String var24 = chrjrvlzum(m837(), var42);
                                 C129.scriptError(this, var24);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 431785010) {
                                    var42 ^= 1218830486;
                                    byte var17 = (byte)(194146320 ^ var42);
                                    String var26 = var44.getMessage();
                                    C129.print((boolean)var17, var26);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1553170560) {
                                       var42 ^= 1976239284;
                                       HashMap var19 = this.f899;
                                       String var27 = chrjrvlzum(m839(), var42);
                                       var19.remove(var27);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -221534941) {
                                          break label151;
                                       }

                                       var42 ^= 1286976794;
                                       C134 var21 = C134.WARNING;
                                       StringBuilder var28 = new StringBuilder();
                                       String var34 = chrjrvlzum(m834(), var42);
                                       StringBuilder var29 = var28.append(var34);
                                       String var36 = this.getName();
                                       StringBuilder var30 = var29.append(var36);
                                       String var37 = chrjrvlzum(m835(), var42);
                                       String var32 = var30.append(var37).toString();
                                       String var38 = chrjrvlzum(m836(), var42);
                                       C432.post(var21, var32, var38, 7.0F);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1754919439) {
                                          int var10000 = 2110940790 ^ var42;
                                          return;
                                       }
                                    }
                                 }
                                 break label177;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }
                        }

                        var42 = 1490780310;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -958659406) {
                           break label177;
                        }

                        label134:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                              case 204018169:
                                 var42 = 206731164;
                                 break label134;
                              case 207318354:
                                 break;
                              case 684440257:
                                 break label134;
                              case 1457426734:
                              default:
                                 break label151;
                           }
                        }

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42) != 132107244) {
                              throw null;
                           }

                           throw new IOException();
                        } catch (IOException var43) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                              case 1653849312:
                                 var42 = m869(var42, 427469849);
                                 break;
                              case 1973670890:
                                 var42 = 1536991736 ^ var42;
                                 break;
                              default:
                                 throw new RuntimeException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1454973912) {
                           int var54 = 1511423053 ^ var42;
                           return;
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1454973912) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (208985395 ^ var42)) {
                           int var52 = 411929194 ^ var42;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 430709288 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (656635799 ^ var42)) {
                              var52 = 800363694 ^ var42;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1504550522) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1600215087);

                  throw new IllegalAccessException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1553170560) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (669521619 ^ var42)) {
                     int var55 = 141765456 ^ var42;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -958659406 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1206743210 ^ var42)) {
                        var55 = 1403330694 ^ var42;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 431785010 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1869300546 ^ var42)) {
                           var55 = 589173773 ^ var42;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1754919439 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (489047202 ^ var42)) {
                              var55 = 943719245 ^ var42;
                              throw new IllegalAccessException();
                           }
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -221534941) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (2070821511 ^ var42));

            int var51 = 1753983478 ^ var42;
            throw new IOException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1911632922) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1290575126);

         throw new RuntimeException("double");
      }
   }

   @Override
   public void onRenderModelEvent(C162 var1) {
      int var45;
      label169: {
         label153: {
            var45 = 995993687;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -621985095) {
               var45 = 14524507;
               HashMap var8 = this.f899;
               String var3 = chrjrvlzum(m841(), var45);
               if (!var8.containsKey(var3)) {
                  return;
               }

               label150:
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 116196056) {
                  var45 = 1938975665;

                  try {
                     HashMap var11 = this.f899;
                     String var22 = chrjrvlzum(m843(), var45);
                     JSObject var13 = (JSObject)var11.get(var22);
                     Object[] var33 = new Object[1];
                     byte var5 = 0;
                     var33[var5] = var1;
                     var13.call(null, var33);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1668063861) {
                        break label150;
                     }
                  } catch (Exception var44) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var45)) {
                        case -1668063861:
                           var45 = 1664900521 ^ var45;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -2056146752) {
                              break label169;
                           }

                           var45 = 199749511 ^ var45;
                           String var24 = chrjrvlzum(m847(), var45);
                           C129.scriptError(this, var24);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -632369928) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -632369928) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (416686014 ^ var45));

                              int var49 = 393842825 ^ var45;
                              throw new IllegalAccessException("double");
                           }

                           var45 = 530660137 ^ var45;
                           byte var17 = (byte)(82371254 ^ var45);
                           String var26 = var44.getMessage();
                           C129.print((boolean)var17, var26);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 658970032) {
                              break label169;
                           }

                           var45 = 700090231 ^ var45;
                           HashMap var19 = this.f899;
                           String var27 = chrjrvlzum(m842(), var45);
                           var19.remove(var27);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1788030473) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1788030473) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (1919266307 ^ var45));

                              int var48 = 627964364 ^ var45;
                              throw new RuntimeException("double");
                           }

                           var45 = 1346131071 ^ var45;
                           C134 var21 = C134.WARNING;
                           StringBuilder var28 = new StringBuilder();
                           String var34 = chrjrvlzum(m844(), var45);
                           StringBuilder var29 = var28.append(var34);
                           String var36 = this.getName();
                           StringBuilder var30 = var29.append(var36);
                           String var37 = chrjrvlzum(m845(), var45);
                           String var32 = var30.append(var37).toString();
                           String var38 = chrjrvlzum(m846(), var45);
                           C432.post(var21, var32, var38, 7.0F);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -344879629) {
                              int var10000 = 1173402615 ^ var45;
                              return;
                           }
                           break label153;
                        default:
                           throw new IOException("Error in hash");
                     }
                  }

                  var45 = 1759795612;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1193463011) {
                     label141:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                           case 188351866:
                              var45 = 1761745419;
                           case 801148193:
                              break label141;
                           case 952076739:
                           default:
                              break label153;
                           case 1920294089:
                        }
                     }

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45) != 192183159) {
                           throw null;
                        }

                        throw new IOException();
                     } catch (IOException var43) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var45)) {
                           case -1188518808:
                              var45 ^= 123046057;
                              break;
                           case 1209061467:
                              var45 ^= 2037548591;
                              break;
                           default:
                              throw new RuntimeException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -2088443616) {
                        int var54 = 686693997 ^ var45;
                        return;
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1668063861) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (614843094 ^ var45)) {
                  int var55 = 799707293 ^ var45;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 116196056 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (105790255 ^ var45)) {
                     var55 = 699407341 ^ var45;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -621985095 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (21409235 ^ var45)) {
                        var55 = 1258579690 ^ var45;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1193463011 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (440102830 ^ var45)) {
                           var55 = 1769176233 ^ var45;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1188518808 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (864304201 ^ var45)) {
                              var55 = 1383158158 ^ var45;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -2088443616 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (2026520849 ^ var45)) {
                                 var55 = 366442723 ^ var45;
                                 throw new IllegalAccessException();
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -344879629) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (2008805404 ^ var45));

         int var53 = 847917963 ^ var45;
         throw new RuntimeException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1209061467) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1196739079 ^ var45)) {
            int var50 = 1841408224 ^ var45;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 658970032 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (403177023 ^ var45)) {
               var50 = 441066016 ^ var45;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -2056146752 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (514377955 ^ var45)) {
                  var50 = 1877367442 ^ var45;
                  throw new IOException("double");
               }
            }
         }
      }
   }

   @Override
   public void onCustomBlockRender(C409 var1) {
      int var42;
      label163: {
         label162: {
            label180: {
               var42 = 1389718569;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1767153334) {
                  var42 = 185142939;
                  HashMap var8 = this.f899;
                  String var3 = chrjrvlzum(m848(), var42);
                  if (!var8.containsKey(var3)) {
                     return;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1481143512) {
                     break label180;
                  }

                  var42 = 1986672473;

                  try {
                     HashMap var11 = this.f899;
                     String var22 = chrjrvlzum(m854(), var42);
                     JSObject var13 = (JSObject)var11.get(var22);
                     Object[] var33 = new Object[1];
                     byte var5 = 0;
                     var33[var5] = var1;
                     var13.call(null, var33);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1286489397) {
                        break label162;
                     }
                  } catch (Exception var44) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                        case -1286489397:
                           var42 = 1938554404 ^ var42;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 789466088) {
                              break label163;
                           }

                           var42 = 1590266390 ^ var42;
                           String var24 = chrjrvlzum(m849(), var42);
                           C129.scriptError(this, var24);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -649979046) {
                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1630419902) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (579631492 ^ var42)) {
                                    int var51 = 1018287981 ^ var42;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -649979046
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (15587192 ^ var42)) {
                                       var51 = 1280167933 ^ var42;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }

                           var42 = 282355423 ^ var42;
                           byte var17 = (byte)(1274815924 ^ var42);
                           String var26 = var44.getMessage();
                           C129.print((boolean)var17, var26);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1608592802) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1608592802) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (84969040 ^ var42));

                              int var50 = 154922938 ^ var42;
                              throw new RuntimeException("double");
                           }

                           var42 = 491879636 ^ var42;
                           HashMap var19 = this.f899;
                           String var27 = chrjrvlzum(m853(), var42);
                           var19.remove(var27);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1251292414) {
                              break label162;
                           }

                           var42 = 1811905484 ^ var42;
                           C134 var21 = C134.WARNING;
                           StringBuilder var28 = new StringBuilder();
                           String var34 = chrjrvlzum(m850(), var42);
                           StringBuilder var29 = var28.append(var34);
                           String var36 = this.getName();
                           StringBuilder var30 = var29.append(var36);
                           String var37 = chrjrvlzum(m851(), var42);
                           String var32 = var30.append(var37).toString();
                           String var38 = chrjrvlzum(m852(), var42);
                           C432.post(var21, var32, var38, 7.0F);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -359590559) {
                              int var10000 = 1854413348 ^ var42;
                              return;
                           }
                           break label180;
                        default:
                           throw new IOException("Error in hash");
                     }
                  }

                  var42 = 499757481;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -296907448) {
                     break label180;
                  }

                  var42 = 1033605947;

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42) != 123556057) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var43) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                        case -1208280263:
                           var42 = 693796728;
                           break;
                        case -321087015:
                           var42 = m869(var42, 530914335);
                           break;
                        default:
                           throw new IOException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 301234465) {
                     break label163;
                  }

                  label159:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                        case 39393131:
                           int var54 = 1910814636 ^ var42;
                           return;
                        case 403735817:
                           return;
                        case 1939754918:
                           break;
                        case 2094012232:
                        default:
                           break label159;
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1767153334) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (840790156 ^ var42));

               int var53 = 1013325208 ^ var42;
               throw new RuntimeException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -359590559) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (2123430121 ^ var42)) {
                  int var59 = 459084126 ^ var42;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -296907448 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (454515874 ^ var42)) {
                     var59 = 883206655 ^ var42;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1481143512 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (2121893390 ^ var42)) {
                        var59 = 1234764361 ^ var42;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1286489397) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (995424000 ^ var42)) {
               int var57 = 890740264 ^ var42;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1251292414 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1287673942 ^ var42)) {
                  var57 = 840187026 ^ var42;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 789466088) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1928655154 ^ var42)) {
            int var55 = 1418853809 ^ var42;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 301234465 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1749703850 ^ var42)) {
               var55 = 789394543 ^ var42;
               throw new RuntimeException("double");
            }
         }
      }
   }

   @Override
   public void onEnable() {
      int var40;
      label180: {
         label179: {
            label187: {
               var40 = 1249372794;
               label156:
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == 1405047762) {
                  var40 = 1699907828;
                  HashMap var6 = this.f899;
                  String var2 = chrjrvlzum(m861(), var40);
                  label175:
                  if (var6.containsKey(var2)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 714360739) {
                        break label156;
                     }

                     var40 = 156627691;

                     try {
                        HashMap var9 = this.f899;
                        String var21 = chrjrvlzum(m855(), var40);
                        JSObject var11 = (JSObject)var9.get(var21);
                        Object[] var32 = new Object[0];
                        var11.call(null, var32);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1253021528) {
                           break label180;
                        }
                     } catch (Exception var42) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var40)) {
                           case 1253021528:
                              var40 ^= 504437225;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != -1171826672) {
                                 break label180;
                              }

                              var40 = 136016468 ^ var40;
                              String var23 = chrjrvlzum(m860(), var40);
                              C129.scriptError(this, var23);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != -84096336) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != -84096336) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != (2008857298 ^ var40));

                                 int var10000 = 550370193 ^ var40;
                                 throw new IllegalAccessException("double");
                              }

                              var40 = 1850104369 ^ var40;
                              byte var16 = (byte)(1897513831 ^ var40);
                              String var25 = var42.getMessage();
                              C129.print((boolean)var16, var25);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != -1999758533) {
                                 break label180;
                              }

                              var40 ^= 459785906;
                              HashMap var18 = this.f899;
                              String var26 = chrjrvlzum(m859(), var40);
                              var18.remove(var26);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1408249515) {
                                 break label187;
                              }

                              var40 ^= 752420188;
                              C134 var20 = C134.WARNING;
                              StringBuilder var27 = new StringBuilder();
                              String var33 = chrjrvlzum(m856(), var40);
                              StringBuilder var28 = var27.append(var33);
                              String var35 = this.getName();
                              StringBuilder var29 = var28.append(var35);
                              String var36 = chrjrvlzum(m857(), var40);
                              String var31 = var29.append(var36).toString();
                              String var37 = chrjrvlzum(m858(), var40);
                              C432.post(var20, var31, var37, 7.0F);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 892863562) {
                                 break label180;
                              }

                              var40 ^= 1996919445;
                              break label175;
                           default:
                              throw new IllegalAccessException("Error in hash");
                        }
                     }

                     var40 = 1349034046;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != -2092629518) {
                        break label180;
                     }

                     var40 = m869(var40, 1503449682);

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var40) != 55153733) {
                           throw null;
                        }

                        throw new IOException();
                     } catch (IOException var41) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var40)) {
                           case 1254787755:
                              var40 = 1149029680 ^ var40;
                              break;
                           case 1336120160:
                              var40 = m869(var40, 617737737);
                              break;
                           default:
                              throw new IOException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1764549417) {
                        break label179;
                     }

                     label169:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var40)) {
                           case 125366822:
                              var40 ^= 478416505;
                              break label169;
                           case 546839163:
                              break;
                           case 672331822:
                              break label169;
                           case 2121490123:
                           default:
                              break label180;
                        }
                     }
                  } else {
                     label163:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var40)) {
                           case 72322058:
                              var40 = 832672284;
                           case 602187818:
                              break label163;
                           case 916575678:
                              break;
                           case 2099742979:
                           default:
                              break label187;
                        }
                     }
                  }

                  super.onEnable();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == -1928556319) {
                     int var58 = 1045301181 ^ var40;
                     return;
                  }
                  break label179;
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 714360739) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (1560607059 ^ var40)) {
                     int var51 = 479913970 ^ var40;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == 1405047762 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (1171333510 ^ var40)) {
                        var51 = 1529229828 ^ var40;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == 1254787755 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (1820406054 ^ var40)) {
                           var51 = 1724062097 ^ var40;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1408249515) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (1494524990 ^ var40)) {
                  int var54 = 623348037 ^ var40;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == 2138877192 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (1573913517 ^ var40)) {
                     var54 = 960153681 ^ var40;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1764549417) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (490414801 ^ var40)) {
               int var56 = 286717145 ^ var40;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == -1928556319 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (1399884591 ^ var40)) {
                  var56 = 360217650 ^ var40;
                  throw new IOException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1336120160) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (1767105934 ^ var40)) {
            int var45 = 1117021841 ^ var40;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == -2092629518 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (1235618932 ^ var40)) {
               var45 = 416411645 ^ var40;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == -1999758533 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (654305937 ^ var40)) {
                  var45 = 2110873425 ^ var40;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == -1171826672 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (2124072500 ^ var40)) {
                     var45 = 39425672 ^ var40;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == 892863562 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (628229421 ^ var40)) {
                        var45 = 1343626345 ^ var40;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == 1253021528 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (89735491 ^ var40)) {
                           var45 = 377916321 ^ var40;
                           throw new IOException();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void onDisable() {
      int var40 = 1838399796;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == 1822296483) {
         label207: {
            label201: {
               var40 = 1340754422;
               HashMap var6 = this.f899;
               String var2 = chrjrvlzum(m863(), var40);
               label164:
               if (var6.containsKey(var2)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 2136100786) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 2136100786) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 83171054);

                     throw new IOException("double");
                  }

                  var40 = 1827799581;

                  try {
                     HashMap var9 = this.f899;
                     String var21 = chrjrvlzum(m868(), var40);
                     JSObject var11 = (JSObject)var9.get(var21);
                     Object[] var32 = new Object[0];
                     var11.call(null, var32);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1737494763) {
                        break label201;
                     }
                  } catch (Exception var42) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var40)) {
                        case 1737494763:
                           var40 = m869(var40, 372518252);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != -701400181) {
                              break label207;
                           }

                           var40 ^= 1577802845;
                           String var23 = chrjrvlzum(m862(), var40);
                           C129.scriptError(this, var23);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 644585825) {
                              break label207;
                           }

                           var40 = 657468633 ^ var40;
                           byte var15 = (byte)(66936821 ^ var40);
                           String var25 = var42.getMessage();
                           C129.print((boolean)var15, var25);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 535494568) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 535494568) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != (1518936932 ^ var40));

                              int var51 = 309223931 ^ var40;
                              throw new IllegalAccessException("double");
                           }

                           var40 = 1515231669 ^ var40;
                           HashMap var17 = this.f899;
                           String var26 = chrjrvlzum(m867(), var40);
                           var17.remove(var26);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != -848416254) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != -848416254) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != (73822036 ^ var40));

                              int var10000 = 1503962213 ^ var40;
                              throw new RuntimeException("double");
                           }

                           var40 = 372799971 ^ var40;
                           C134 var19 = C134.WARNING;
                           StringBuilder var27 = new StringBuilder();
                           String var33 = chrjrvlzum(m864(), var40);
                           StringBuilder var28 = var27.append(var33);
                           String var35 = this.getName();
                           StringBuilder var29 = var28.append(var35);
                           String var36 = chrjrvlzum(m865(), var40);
                           String var31 = var29.append(var36).toString();
                           String var37 = chrjrvlzum(m866(), var40);
                           C432.post(var19, var31, var37, 7.0F);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 2091777306) {
                              break label207;
                           }

                           var40 = 962685657 ^ var40;
                           break label164;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }
                  }

                  var40 = 1196364788;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 980983714) {
                     break label207;
                  }

                  var40 = 1091107332;

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var40) != 234956143) {
                        throw null;
                     }

                     throw new IllegalAccessException();
                  } catch (IllegalAccessException var41) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var40)) {
                        case 138924066:
                           var40 = 1473699156;
                           break;
                        case 1478036489:
                           var40 = 1037895377;
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != -1095308638) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != -1095308638) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != (700478558 ^ var40));

                     int var54 = 581079789 ^ var40;
                     throw new RuntimeException("double");
                  }

                  var40 = 555878446 ^ var40;
               } else {
                  var40 = 1995756922;
               }

               super.onDisable();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == -1213813805) {
                  int var53 = 341133496 ^ var40;
                  return;
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != -1213813805) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != (197621032 ^ var40));

               int var52 = 447474973 ^ var40;
               throw new RuntimeException("double");
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1737494763) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 485089182
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 138924066
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 151386239
            );

            throw new IllegalAccessException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 2091777306) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (648119662 ^ var40)) {
               int var55 = 1767352806 ^ var40;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == 980983714 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (1076766521 ^ var40)) {
                  var55 = 501753092 ^ var40;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == 644585825 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (74787226 ^ var40)) {
                     var55 = 1342482001 ^ var40;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == -701400181 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (1334386400 ^ var40)) {
                        var55 = 510695938 ^ var40;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1822296483) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1143469638);

         throw new RuntimeException("double");
      }
   }

   public File getFile() {
      int var5 = 334037799;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1622664904) {
         return this.f900;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1622664904) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1992898729
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1646222000
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1532531174
         );

         throw new IOException();
      }
   }

   public boolean isReloadable() {
      int var5 = 1066477732;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -58112735) {
         return this.f901;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1705637603) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1086844604
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -58112735
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 489114942
         );

         throw new RuntimeException();
      }
   }

   public void setReloadable(boolean var1) {
      int var6 = 1951007389;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1571810069) {
         this.f901 = var1;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1778302729) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 91628391
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1571810069
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 234813032
         );

         throw new IllegalAccessException();
      }
   }

   static {
      f905[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f905[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f905[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f905[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f905[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f905[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f905[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f905[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f905[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f905[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f905[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f905[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f905[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f905[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f905[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var3 = new Random(3296094042075482331L).nextInt();
      f902 = 783633470 ^ var3;
   }

   public static String chrjrvlzum(byte[] var0, int var1) {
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
         byte[] var27 = f904;
         int var35 = f904.length;
         int var32 = var7 % var35;
         byte var28 = var27[var32];
         byte var23 = (byte)(var21 ^ var28);
         var0[var7] = var23;
         var7++;
      }
   }

   private static byte[] m749() {
      return new byte[]{13, 15, 57, 40, 43, 15, 28, 61, 112, 114, 109, 70, 77, 126, 24, 116, 59, 122, 21, 96, 52, 72, 88, 54, 75};
   }

   private static byte[] m750() {
      return new byte[]{
         -62, -61, 0, 118, 18, 81, 43, 36, 64, 57, 92, 16, 116, 39, 33, 32, 12, 38, 37, 43, 5, 73, 97, 69, 114, 29, 56, 101, 24, 100, 62, 74, 4, 41, 75, 41
      };
   }

   private static byte[] m751() {
      return new byte[]{-63, -60, 1, 98, 29, 82, 44, 103, 68, 36, 89, 27, 117, 58};
   }

   private static byte[] m752() {
      return new byte[]{-54, -56, 8, 104, 26, 90, 41, 96, 69, 47, 85, 18, 127, 61};
   }

   private static byte[] m753() {
      return new byte[]{-60, -55, 11, 57};
   }

   private static byte[] m754() {
      return new byte[]{-60, -55, 11, 57, 30, 26, 45, 88, 66, 38, 84, 6, 126, 34, 45, 53, 13, 60};
   }

   private static byte[] m755() {
      return new byte[]{
         -60,
         -55,
         11,
         73,
         30,
         95,
         45,
         101,
         66,
         33,
         84,
         17,
         126,
         57,
         45,
         119,
         13,
         12,
         34,
         121,
         6,
         30,
         109,
         117,
         122,
         94,
         61,
         96,
         17,
         109,
         60,
         9,
         8,
         52,
         68,
         49,
         113,
         24,
         76,
         68,
         65,
         111,
         75,
         71,
         82,
         102,
         113,
         14
      };
   }

   private static byte[] m756() {
      return new byte[]{-62, -60, 11, 106, 28, 89, 36, 99, 68, 33, 92, 23, 127, 60};
   }

   private static byte[] m757() {
      return new byte[]{-64, -60, 10, 109, 30, 94, 37, 109, 64, 37, 89, 16, 123, 57};
   }

   private static byte[] m758() {
      return new byte[]{-58, -59, 15, 59};
   }

   private static byte[] m759() {
      return new byte[]{-58, -59, 15, 59, 27, 28, 40, 94, 71, 36, 88, 2, 124, 39, 43, 48, 11, 57};
   }

   private static byte[] m760() {
      return new byte[]{
         -58,
         -59,
         15,
         74,
         27,
         84,
         40,
         108,
         71,
         35,
         88,
         21,
         124,
         60,
         43,
         96,
         11,
         40,
         32,
         35,
         2,
         28,
         104,
         107,
         127,
         73,
         56,
         44,
         29,
         104,
         62,
         66,
         14,
         40,
         66,
         53,
         115,
         25,
         72,
         77,
         68,
         109,
         78,
         65
      };
   }

   private static byte[] m761() {
      return new byte[]{-62, -60, 9, 104, 31, 83, 36, 111, 67, 38, 92, 23, 125, 63};
   }

   private static byte[] m762() {
      return new byte[]{-58, -56, 14, 115, 18, 81, 45, 37, 66, 52, 85, 25, 127, 38, 40, 33, 3, 45, 32, 42, 3, 90, 97, 99, 122, 67, 61, 105, 16, 114, 61, 81};
   }

   private static byte[] m763() {
      return new byte[]{-62, -64, 1, 104, 29, 86, 45, 105, 65, 35, 92, 19, 117, 63};
   }

   private static byte[] m764() {
      return new byte[]{-54, -60, 10, 127, 26, 83, 37, 110, 73, 63};
   }

   private static byte[] m765() {
      return new byte[]{-60, -62, 14, 115, 25, 87, 37, 46, 73, 38, 95, 25, 127, 45, 46, 57, 8, 99, 34, 55, 3, 12, 106, 101, 114, 80, 54, 122};
   }

   private static byte[] m766() {
      return new byte[]{-62, -62, 0, 126, 26, 84, 42, 107, 65, 51};
   }

   private static byte[] m767() {
      return new byte[]{-62, -63, 9, 125, 28, 80, 47, 106, 68, 54};
   }

   private static byte[] m768() {
      return new byte[]{-62, -55, 15, 51};
   }

   private static byte[] m769() {
      return new byte[]{-62, -55, 15, 51, 26, 31, 36, 94, 69, 38, 92, 13, 123, 46, 41, 52, 3, 62};
   }

   private static byte[] m770() {
      return new byte[]{
         -62,
         -55,
         15,
         82,
         26,
         87,
         36,
         108,
         69,
         49,
         92,
         95,
         123,
         34,
         41,
         50,
         3,
         47,
         32,
         57,
         5,
         5,
         110,
         47,
         122,
         72,
         55,
         103,
         29,
         112,
         62,
         74,
         11,
         40,
         67,
         57,
         126,
         24,
         75,
         75
      };
   }

   private static byte[] m771() {
      return new byte[]{-62, -57, 1, 109, 27, 90, 37, 110, 73, 32, 92, 6, 117, 41, 40, 44, 2, 36};
   }

   private static byte[] m772() {
      return new byte[]{-63, -58, 0, 110, 24, 87, 46, 107, 65, 37, 91, 8, 120, 44, 33, 42, 11, 32};
   }

   private static byte[] m773() {
      return new byte[]{
         -64, -56, 12, 121, 29, 87, 45, 44, 66, 50, 85, 18, 117, 46, 46, 32, 10, 63, 38, 57, 1, 28, 110, 107, 122, 28, 61, 111, 16, 104, 55, 79, 11, 47, 67, 43
      };
   }

   private static byte[] m774() {
      return new byte[]{-62, -59, 0, 99, 26, 92, 37, 105, 70, 47, 92, 4, 116, 39, 41, 42, 2, 35};
   }

   private static byte[] m775() {
      return new byte[]{-57, -59, 15, 63};
   }

   private static byte[] m776() {
      return new byte[]{-57, -59, 15, 63, 30, 30, 45, 94, 64, 37, 88, 2, 120, 34, 41, 53, 11, 62};
   }

   private static byte[] m777() {
      return new byte[]{
         -57,
         -59,
         15,
         78,
         30,
         95,
         45,
         107,
         64,
         35,
         88,
         39,
         120,
         42,
         41,
         41,
         11,
         33,
         33,
         117,
         2,
         24,
         109,
         113,
         122,
         88,
         63,
         99,
         29,
         105,
         58,
         9,
         12,
         52,
         66,
         51,
         114,
         20,
         72,
         66,
         65,
         107,
         75,
         65,
         80,
         101,
         125,
         10
      };
   }

   private static byte[] m778() {
      return new byte[]{-57, -62, 12, 57};
   }

   private static byte[] m779() {
      return new byte[]{-57, -62, 12, 57, 19, 31, 44, 92, 68, 35, 88, 7, 117, 39, 40, 54, 15, 60};
   }

   private static byte[] m780() {
      return new byte[]{
         -57,
         -62,
         12,
         75,
         19,
         83,
         44,
         110,
         68,
         57,
         88,
         16,
         117,
         60,
         40,
         21,
         15,
         45,
         32,
         61,
         12,
         28,
         104,
         73,
         127,
         90,
         58,
         121,
         16,
         104,
         63,
         79,
         9,
         37,
         71,
         59,
         126,
         93,
         78,
         79,
         64,
         127,
         79,
         67,
         88,
         106,
         120,
         30,
         2,
         89,
         56,
         73,
         1,
         118,
         27,
         81,
         40,
         96,
         69,
         32,
         85,
         18,
         125,
         41,
         44,
         34
      };
   }

   private static byte[] m781() {
      return new byte[]{
         -62,
         -57,
         8,
         114,
         28,
         81,
         46,
         43,
         73,
         50,
         92,
         29,
         124,
         44,
         47,
         61,
         9,
         41,
         44,
         34,
         5,
         50,
         105,
         96,
         124,
         78,
         61,
         124,
         17,
         122,
         62,
         76,
         12,
         38,
         69,
         125,
         116,
         30,
         71,
         94,
         69,
         105,
         75,
         72,
         87,
         112
      };
   }

   private static byte[] m782() {
      return new byte[]{-63, -64, 13, 108, 28, 82, 40, 111, 66, 62, 95, 19, 121, 56, 47, 8, 15, 44, 39, 38, 6, 11, 108, 99, 124, 91, 59, 111};
   }

   private static byte[] m783() {
      return new byte[]{-62, -60, 8, 104, 24, 84, 45, 107, 72, 50, 92, 23, 124, 60, 43, 14, 10, 40, 45, 42, 5, 15, 105, 103, 120, 93, 62, 107};
   }

   private static byte[] m784() {
      return new byte[]{-53, -55, 11, 97, 18, 86, 45, 104, 70, 51, 84, 17, 116, 53, 45, 8, 15, 41, 45, 42, 6, 2, 97, 98, 122, 94, 57, 100};
   }

   private static byte[] m785() {
      return new byte[]{-62, -61, 13, 111, 28, 82, 47, 121, 66, 46, 92, 17, 121, 2, 47, 41, 8, 45, 39, 52};
   }

   private static byte[] m786() {
      return new byte[]{-62, -55, 10, 63};
   }

   private static byte[] m787() {
      return new byte[]{-62, -55, 10, 63, 24, 31, 41, 86, 71, 35, 92, 13, 126, 34, 43, 52, 14, 54};
   }

   private static byte[] m788() {
      return new byte[]{
         -62,
         -55,
         10,
         74,
         24,
         80,
         41,
         119,
         71,
         44,
         92,
         27,
         126,
         7,
         43,
         43,
         14,
         35,
         34,
         54,
         5,
         81,
         107,
         102,
         120,
         75,
         58,
         100,
         31,
         119,
         62,
         81,
         14,
         101,
         65,
         40,
         115,
         27,
         73,
         70,
         69,
         109,
         73,
         65,
         83,
         96,
         125,
         5,
         1,
         29
      };
   }

   private static byte[] m789() {
      return new byte[]{-53, -56, 8, 104, 31, 89, 37, 120, 65, 38, 85, 19, 122, 6, 33, 34, 12, 42, 45, 60};
   }

   private static byte[] m790() {
      return new byte[]{-62, -56, 14, 109, 28, 84, 47, 119, 68, 44, 92, 26, 122, 0, 47, 47, 8, 35, 33, 54};
   }

   private static byte[] m791() {
      return new byte[]{
         -57,
         -57,
         11,
         120,
         18,
         88,
         36,
         36,
         71,
         49,
         90,
         27,
         116,
         53,
         33,
         32,
         2,
         41,
         33,
         27,
         6,
         30,
         97,
         110,
         115,
         80,
         56,
         45,
         31,
         124,
         54,
         83,
         4,
         45,
         75,
         52,
         114,
         14
      };
   }

   private static byte[] m792() {
      return new byte[]{
         -62, -61, 12, 118, 31, 81, 43, 41, 71, 49, 94, 22, 122, 36, 40, 39, 15, 40, 36, 33, 1, 76, 108, 66, 124, 25, 56, 109, 27, 104, 56, 77, 13, 41, 70, 46
      };
   }

   private static byte[] m793() {
      return new byte[]{-62, -57, 1, 98, 19, 94, 41, 97, 73, 35, 92, 20, 117, 52, 32, 115, 14, 12};
   }

   private static byte[] m794() {
      return new byte[]{-62, -59, 0, 62};
   }

   private static byte[] m795() {
      return new byte[]{-62, -59, 0, 62, 18, 23, 47, 89, 72, 36, 92, 1, 116, 35, 33, 60, 8, 57};
   }

   private static byte[] m796() {
      return new byte[]{
         -62,
         -59,
         0,
         78,
         18,
         82,
         47,
         100,
         72,
         35,
         92,
         22,
         116,
         56,
         33,
         127,
         8,
         9,
         45,
         117,
         5,
         24,
         97,
         116,
         114,
         80,
         60,
         96,
         16,
         106,
         62,
         9,
         4,
         49,
         75,
         59,
         117,
         22,
         70,
         66,
         69,
         111,
         67,
         69,
         89,
         105,
         123,
         11
      };
   }

   private static byte[] m797() {
      return new byte[]{-53, -60, 13, 99, 24, 93, 41, 97, 67, 46, 89, 23, 116, 63, 47, 114, 9, 13};
   }

   private static byte[] m798() {
      return new byte[]{-57, -61, 1, 111, 25, 90, 40, 103, 65, 34, 94, 27, 120, 62, 40, 115, 15, 15};
   }

   private static byte[] m799() {
      return new byte[]{-62, -59, 8, 119, 30, 80, 44, 113, 73, 46, 92, 28, 124, 34};
   }

   private static byte[] m800() {
      return new byte[]{-62, -62, 14, 112, 31, 85, 40, 124, 66, 47, 92, 27, 122, 37};
   }

   private static byte[] m801() {
      return new byte[]{-58, -63, 13, 120, 27, 84, 46, 41, 67, 42, 92, 29, 116, 58, 45, 47, 15, 38, 32, 63, 0, 81, 104, 102, 121, 79, 60, 105, 25, 113, 54, 88};
   }

   private static byte[] m802() {
      return new byte[]{-58, -62, 1, 114, 27, 86, 37, 127, 69, 41, 85, 30, 125, 38};
   }

   private static byte[] m803() {
      return new byte[]{-58, -60, 10, 62};
   }

   private static byte[] m804() {
      return new byte[]{-58, -60, 10, 62, 18, 28, 36, 88, 73, 36, 89, 7, 121, 46, 43, 60, 13, 55};
   }

   private static byte[] m805() {
      return new byte[]{
         -58,
         -60,
         10,
         81,
         18,
         83,
         36,
         127,
         73,
         46,
         89,
         26,
         121,
         41,
         43,
         108,
         13,
         38,
         32,
         34,
         7,
         25,
         97,
         107,
         115,
         79,
         54,
         44,
         28,
         109,
         59,
         75,
         14,
         36,
         68,
         59,
         115,
         24,
         77,
         72,
         77,
         109,
         66,
         71
      };
   }

   private static byte[] m806() {
      return new byte[]{-62, -58, 14, 124, 19, 86, 41, 121, 70, 35};
   }

   private static byte[] m807() {
      return new byte[]{-59, -64, 10, 60};
   }

   private static byte[] m808() {
      return new byte[]{-59, -64, 10, 60, 31, 25, 45, 95, 68, 39, 93, 7, 123, 35, 46, 53, 10, 58};
   }

   private static byte[] m809() {
      return new byte[]{
         -59,
         -64,
         10,
         83,
         31,
         86,
         45,
         122,
         68,
         33,
         93,
         85,
         123,
         47,
         46,
         51,
         10,
         43,
         35,
         62,
         7,
         10,
         108,
         32,
         122,
         73,
         59,
         97,
         24,
         116,
         57,
         71,
         11,
         32,
         67,
         61,
         112,
         24,
         77,
         74
      };
   }

   private static byte[] m810() {
      return new byte[]{-62, -56, 0, 114, 30, 85, 42, 40, 64, 38, 92, 17, 116, 59, 45, 37, 13, 111, 37, 60, 5, 6, 97, 96, 126, 87, 57, 120};
   }

   private static byte[] m811() {
      return new byte[]{-62, -61, 14, 119, 31, 84, 40, 123, 65, 35};
   }

   private static byte[] m812() {
      return new byte[]{-64, -57, 12, 114, 30, 81, 37, 122, 67, 36};
   }

   private static byte[] m813() {
      return new byte[]{-64, -61, 15, 106, 26, 83, 43, 111, 70, 42};
   }

   private static byte[] m814() {
      return new byte[]{-62, -58, 8, 108, 31, 95, 36, 105, 71, 43};
   }

   private static byte[] m815() {
      return new byte[]{-62, -55, 14, 62};
   }

   private static byte[] m816() {
      return new byte[]{-62, -55, 14, 62, 31, 23, 42, 94, 67, 37, 92, 13, 122, 35, 44, 60, 13, 62};
   }

   private static byte[] m817() {
      return new byte[]{
         -62,
         -55,
         14,
         72,
         31,
         94,
         42,
         110,
         67,
         45,
         92,
         95,
         122,
         47,
         44,
         58,
         13,
         47,
         38,
         58,
         5,
         5,
         111,
         34,
         127,
         64,
         57,
         103,
         27,
         115,
         62,
         74,
         10,
         37,
         70,
         49,
         112,
         24,
         77,
         72
      };
   }

   private static byte[] m818() {
      return new byte[]{-63, -55, 8, 100, 18, 84, 46, 109, 73, 43};
   }

   private static byte[] m819() {
      return new byte[]{-62, -60, 15, 120, 27, 86, 42, 42, 73, 50, 92, 27, 123, 36, 40, 40, 13, 109, 44, 49, 5, 10, 110, 106, 123, 84, 57, 122};
   }

   private static byte[] m820() {
      return new byte[]{-62, -59, 8, 96, 30, 90, 47, 106, 70, 32, 92, 22, 124, 50, 45, 19, 8, 43, 35, 55, 5, 25};
   }

   private static byte[] m821() {
      return new byte[]{-64, -60, 13, 63};
   }

   private static byte[] m822() {
      return new byte[]{-64, -60, 13, 63, 30, 23, 40, 92, 70, 34, 89, 0, 120, 34, 32, 48, 9, 56};
   }

   private static byte[] m823() {
      return new byte[]{
         -64,
         -60,
         13,
         77,
         30,
         86,
         40,
         108,
         70,
         42,
         89,
         23,
         120,
         63,
         32,
         19,
         9,
         41,
         38,
         58,
         0,
         25,
         109,
         46,
         127,
         90,
         57,
         124,
         28,
         122,
         58,
         71,
         5,
         48,
         64,
         123,
         117,
         12,
         74,
         67,
         65,
         111,
         78,
         72,
         86,
         102,
         124,
         8,
         3,
         27,
         53,
         95
      };
   }

   private static byte[] m824() {
      return new byte[]{-62, -56, 14, 110, 25, 91, 45, 102, 72, 42, 92, 27, 122, 60, 42, 18, 10, 39, 45, 61, 5, 20};
   }

   private static byte[] m825() {
      return new byte[]{-62, -62, 14, 106, 26, 91, 45, 108, 64, 46, 92, 17, 122, 56, 41, 18, 10, 45, 37, 57, 5, 30};
   }

   private static byte[] m826() {
      return new byte[]{
         -62,
         -56,
         10,
         121,
         29,
         87,
         45,
         40,
         72,
         53,
         92,
         31,
         126,
         37,
         46,
         41,
         10,
         42,
         45,
         35,
         5,
         35,
         107,
         107,
         125,
         85,
         62,
         104,
         16,
         60,
         62,
         65,
         14,
         62,
         68,
         62,
         119,
         22,
         70,
         91
      };
   }

   private static byte[] m827() {
      return new byte[]{-62, -58, 15, 97, 30, 95, 42, 110, 73, 41, 92, 21, 123, 51, 45, 23, 13, 47, 44, 51, 5, 27, 110, 102, 126, 74, 57, 108};
   }

   private static byte[] m828() {
      return new byte[]{
         -63,
         -63,
         11,
         117,
         27,
         84,
         46,
         40,
         71,
         54,
         95,
         22,
         127,
         41,
         40,
         42,
         9,
         42,
         34,
         32,
         6,
         43,
         106,
         103,
         123,
         91,
         61,
         105,
         31,
         118,
         61,
         91,
         15,
         33,
         66,
         120,
         116,
         29,
         73,
         90,
         70,
         111,
         72,
         79,
         80,
         117
      };
   }

   private static byte[] m829() {
      return new byte[]{-62, -64, 9, 97, 26, 94, 47, 102, 71, 41, 92, 19, 125, 51, 41, 22, 8, 39, 34, 51, 5, 29, 104, 102, 122, 75, 60, 100};
   }

   private static byte[] m830() {
      return new byte[]{-62, -56, 13, 61};
   }

   private static byte[] m831() {
      return new byte[]{-62, -56, 13, 61, 29, 27, 43, 91, 71, 35, 92, 12, 121, 32, 46, 48, 12, 59};
   }

   private static byte[] m832() {
      return new byte[]{
         -62,
         -56,
         13,
         79,
         29,
         90,
         43,
         107,
         71,
         43,
         92,
         27,
         121,
         61,
         46,
         18,
         12,
         42,
         34,
         49,
         5,
         21,
         108,
         104,
         125,
         79,
         56,
         105,
         31,
         57,
         62,
         65,
         9,
         49,
         68,
         60,
         113,
         22,
         73,
         94,
         69,
         35,
         78,
         87,
         86,
         110,
         127,
         1,
         1,
         22,
         60,
         86,
         13,
         123,
         29,
         94,
         43,
         108
      };
   }

   private static byte[] m833() {
      return new byte[]{-62, -58, 10, 104, 29, 93, 40, 107, 65, 47, 92, 21, 126, 58, 46, 21, 15, 42, 36, 53, 5, 27, 107, 111, 125, 72, 59, 105};
   }

   private static byte[] m834() {
      return new byte[]{-53, -59, 13, 57};
   }

   private static byte[] m835() {
      return new byte[]{-53, -59, 13, 57, 28, 25, 36, 87, 68, 41, 88, 0, 126, 32, 46, 60, 2, 58};
   }

   private static byte[] m836() {
      return new byte[]{
         -53,
         -59,
         13,
         90,
         28,
         77,
         36,
         112,
         68,
         43,
         88,
         17,
         126,
         34,
         46,
         108,
         2,
         43,
         45,
         35,
         0,
         30,
         111,
         110,
         115,
         64,
         59,
         33,
         29,
         106,
         60,
         69,
         11,
         36,
         75,
         54,
         126,
         25,
         74,
         79,
         67,
         104,
         66,
         72
      };
   }

   private static byte[] m837() {
      return new byte[]{-62, -63, 11, 118, 28, 80, 40, 36, 69, 35, 92, 3, 127, 61, 47, 36, 15, 32, 32, 59, 5, 89, 106, 100, 124, 74, 59, 101, 29, 117, 62, 89};
   }

   private static byte[] m838() {
      return new byte[]{-58, -61, 1, 122, 19, 77, 42, 120, 69, 32, 85, 22, 117, 35};
   }

   private static byte[] m839() {
      return new byte[]{-63, -63, 8, 112, 28, 66, 45, 126, 72, 35, 95, 20, 124, 44};
   }

   private static byte[] m840() {
      return new byte[]{-62, -62, 15, 120, 19, 74, 44, 127, 67, 42, 92, 23, 123, 36};
   }

   private static byte[] m841() {
      return new byte[]{-62, -60, 12, 104, 31, 95, 44, 100, 65, 34, 88, 17, 121, 57, 40, 14, 10, 33, 32, 54, 0, 24, 104, 109};
   }

   private static byte[] m842() {
      return new byte[]{-60, -58, 9, 105, 28, 94, 43, 97, 65, 33, 91, 19, 126, 59, 44, 14, 9, 36, 34, 50, 4, 30, 111, 110};
   }

   private static byte[] m843() {
      return new byte[]{-62, -55, 10, 98, 18, 93, 41, 101, 70, 35, 92, 26, 126, 52, 33, 14, 14, 35, 35, 49, 5, 20, 107, 98};
   }

   private static byte[] m844() {
      return new byte[]{-63, -63, 9, 62};
   }

   private static byte[] m845() {
      return new byte[]{-63, -63, 9, 62, 24, 24, 47, 88, 73, 37, 95, 5, 125, 35, 43, 51, 8, 56};
   }

   private static byte[] m846() {
      return new byte[]{
         -63,
         -63,
         9,
         78,
         24,
         93,
         47,
         101,
         73,
         34,
         95,
         18,
         125,
         56,
         43,
         99,
         8,
         33,
         44,
         59,
         6,
         29,
         104,
         103,
         120,
         86,
         60,
         47,
         17,
         122,
         61,
         91,
         13,
         33,
         65,
         52,
         117,
         15,
         71,
         12,
         70,
         127,
         74,
         79,
         83,
         111,
         123,
         1,
         15,
         30,
         63,
         90,
         9,
         121,
         24,
         92
      };
   }

   private static byte[] m847() {
      return new byte[]{
         -57,
         -59,
         14,
         121,
         25,
         85,
         42,
         42,
         65,
         52,
         88,
         20,
         117,
         34,
         44,
         38,
         12,
         46,
         33,
         39,
         3,
         61,
         106,
         109,
         125,
         94,
         62,
         104,
         29,
         112,
         55,
         14,
         9,
         35,
         69,
         42,
         114,
         29,
         73,
         78,
         70,
         123
      };
   }

   private static byte[] m848() {
      return new byte[]{
         -62,
         -56,
         12,
         122,
         31,
         72,
         37,
         125,
         73,
         55,
         85,
         28,
         124,
         39,
         42,
         15,
         8,
         47,
         36,
         55,
         1,
         26,
         108,
         111,
         114,
         108,
         54,
         109,
         16,
         112,
         62,
         76,
         15,
         44,
         65,
         38
      };
   }

   private static byte[] m849() {
      return new byte[]{
         -62,
         -59,
         11,
         120,
         24,
         87,
         41,
         46,
         69,
         36,
         92,
         6,
         127,
         52,
         43,
         54,
         14,
         38,
         32,
         56,
         5,
         63,
         106,
         99,
         120,
         84,
         58,
         105,
         29,
         117,
         62,
         123,
         15,
         44,
         65,
         53,
         115,
         26,
         75,
         72,
         69,
         124,
         72,
         12,
         83,
         103,
         125,
         29,
         3,
         27,
         60,
         84,
         11,
         101
      };
   }

   private static byte[] m850() {
      return new byte[]{-62, -64, 11, 50};
   }

   private static byte[] m851() {
      return new byte[]{-62, -64, 11, 50, 28, 22, 47, 94, 64, 37, 92, 4, 127, 47, 47, 61, 8, 62};
   }

   private static byte[] m852() {
      return new byte[]{
         -62,
         -64,
         11,
         83,
         28,
         67,
         47,
         126,
         64,
         50,
         92,
         25,
         127,
         43,
         47,
         109,
         8,
         8,
         37,
         56,
         5,
         23,
         106,
         109,
         124,
         95,
         60,
         41,
         24,
         77,
         62,
         73,
         15,
         38,
         69,
         48,
         117,
         24,
         78,
         94,
         69,
         43,
         72,
         72,
         87,
         123,
         123,
         13,
         6,
         17,
         60,
         75,
         11,
         48,
         28,
         67,
         47,
         99,
         64,
         42,
         92,
         25,
         127,
         39,
         47,
         41,
         8,
         47,
         37,
         48
      };
   }

   private static byte[] m853() {
      return new byte[]{
         -62, -60, 12, 127, 25, 74, 45, 127, 72, 50, 92, 29, 120, 39, 42, 6, 10, 39, 45, 59, 5, 31, 109, 105, 121, 111, 62, 109, 16, 113, 62, 76, 8, 33, 64, 47
      };
   }

   private static byte[] m854() {
      return new byte[]{
         -62, -55, 1, 125, 29, 77, 46, 122, 71, 53, 92, 16, 117, 37, 46, 1, 9, 34, 34, 60, 5, 18, 96, 107, 125, 104, 61, 104, 31, 118, 62, 65, 5, 35, 68, 40
      };
   }

   private static byte[] m855() {
      return new byte[]{-62, -59, 15, 123, 25, 86, 42, 101, 65, 33, 88, 28, 123, 41};
   }

   private static byte[] m856() {
      return new byte[]{-62, -63, 1, 63};
   }

   private static byte[] m857() {
      return new byte[]{-62, -63, 1, 63, 24, 27, 37, 89, 70, 40, 92, 5, 117, 34, 43, 48, 2, 57};
   }

   private static byte[] m858() {
      return new byte[]{
         -62,
         -63,
         1,
         88,
         24,
         85,
         37,
         107,
         70,
         41,
         92,
         27,
         117,
         46,
         43,
         96,
         2,
         40,
         35,
         47,
         5,
         28,
         96,
         109,
         120,
         77,
         54,
         46,
         30,
         103,
         62,
         67,
         5,
         41,
         65,
         54,
         127,
         27,
         72,
         69,
         69,
         111,
         66,
         68
      };
   }

   private static byte[] m859() {
      return new byte[]{-62, -57, 1, 123, 29, 85, 47, 101, 66, 37, 92, 29, 117, 45};
   }

   private static byte[] m860() {
      return new byte[]{-58, -62, 15, 114, 30, 89, 36, 42, 64, 34, 95, 30, 126, 42, 32, 46, 12, 38, 32, 55, 2, 91, 109, 107, 115, 76, 63, 105, 26, 115, 60, 93};
   }

   private static byte[] m861() {
      return new byte[]{-62, -58, 0, 116, 18, 81, 43, 100, 66, 40, 92, 28, 116, 34};
   }

   private static byte[] m862() {
      return new byte[]{
         -59, -63, 14, 117, 31, 85, 45, 41, 64, 32, 92, 24, 121, 57, 44, 36, 15, 40, 35, 61, 3, 25, 108, 34, 122, 92, 63, 121, 25, 121, 59, 70, 9, 53
      };
   }

   private static byte[] m863() {
      return new byte[]{-62, -61, 13, 124, 28, 83, 40, 122, 66, 33, 92, 23, 121, 34, 47, 36};
   }

   private static byte[] m864() {
      return new byte[]{-62, -61, 10, 63};
   }

   private static byte[] m865() {
      return new byte[]{-62, -61, 10, 63, 25, 30, 47, 87, 72, 38, 92, 7, 126, 34, 42, 53, 8, 55};
   }

   private static byte[] m866() {
      return new byte[]{
         -62,
         -61,
         10,
         89,
         25,
         87,
         47,
         119,
         72,
         36,
         92,
         23,
         126,
         39,
         42,
         32,
         8,
         99,
         45,
         50,
         5,
         13,
         107,
         102,
         121,
         82,
         60,
         116,
         16,
         60,
         62,
         90,
         14,
         43,
         64,
         48,
         117,
         27,
         70,
         78,
         69,
         108,
         73,
         69,
         82,
         97
      };
   }

   private static byte[] m867() {
      return new byte[]{-62, -59, 9, 120, 30, 80, 44, 121, 64, 39, 92, 17, 125, 38, 45, 39};
   }

   private static byte[] m868() {
      return new byte[]{-62, -56, 11, 123, 28, 95, 37, 123, 72, 34, 92, 28, 127, 37, 47, 40};
   }

   private static int m869(int var0, int var1) {
      return var1 ^ var0;
   }
}
