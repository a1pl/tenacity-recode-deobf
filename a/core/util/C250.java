package a.core.util;

import java.awt.Desktop;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C250 {
   private static int f1469;
   private transient int f1470;
   private static String f1471 = ByteBuffer.wrap(m1249()).asCharBuffer().toString();
   private static String[] f1472 = new String[15];

   public C250() {
      int var4 = 1817316575;
      super();
      m1250(var4, 207481491);
      this.f1470 = 606652115 ^ f1469;
   }

   public static void copy(String var0) {
      int var8 = 904804199;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1351500999) {
         var8 = 1087676648;
         Clipboard var4 = Toolkit.getDefaultToolkit().getSystemClipboard();
         StringSelection var2 = new StringSelection(var0);
         var4.setContents(var2, null);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 111478594) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 2004430945) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1883941895 ^ var8)) {
            int var10000 = 2116422535 ^ var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1351500999 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (688455796 ^ var8)) {
               var10000 = 1549961348 ^ var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 111478594 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1590495725 ^ var8)) {
                  var10000 = 1332034552 ^ var8;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public static String getClipboardString() {
      String var14;
      int var22;
      label127: {
         var22 = 98552341;
         Clipboard var2 = Toolkit.getDefaultToolkit().getSystemClipboard();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 788418728) {
            var22 = 1753375462;
            Transferable var3 = var2.getContents(null);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1142101811) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1142101811) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 852750396
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1339120210
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 827289
               );

               throw new RuntimeException("double");
            }

            var22 = 819104210;
            if (var3 == null) {
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                     case 244833236:
                        var22 = 1363178790;
                        return kbxjznyjta(m1240(), var22);
                     case 560446594:
                        return kbxjznyjta(m1240(), var22);
                     case 1717763833:
                        break;
                     case 1982439040:
                     default:
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1979471566) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1767551621);

                        throw new IllegalAccessException("double");
                  }
               }
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -2037100911) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -2037100911) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 162237373);

               throw new IOException("double");
            }

            var22 = 434160036;
            DataFlavor var18 = DataFlavor.stringFlavor;
            if (!var3.isDataFlavorSupported(var18)) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -821687008) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -821687008) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1487506002);

                  throw new RuntimeException("double");
               }

               var22 = 1363178790;
               return kbxjznyjta(m1240(), var22);
            }

            var22 = m1250(var22, 1811828573);

            try {
               DataFlavor var19 = DataFlavor.stringFlavor;
               var14 = (String)var3.getTransferData(var19);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1863026741) {
                  break label127;
               }
            } catch (Exception var23) {
               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var22)) {
                  case -1863026741:
                     var22 = 1160251097 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1179369215) {
                        var22 = 1630128595 ^ var22;
                        var23.printStackTrace();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1325789286) {
                           var22 = 972359082 ^ var22;
                           return kbxjznyjta(m1239(), var22);
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1325789286) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (2021164809 ^ var22));

                        int var31 = 562277164 ^ var22;
                        throw new IOException("double");
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1179369215) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (1762122268 ^ var22));

                     int var10000 = 17838130 ^ var22;
                     throw new IllegalAccessException("double");
                  default:
                     throw new IOException("Error in hash");
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1863026741) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (752278433 ^ var22)) {
               int var32 = 1773429951 ^ var22;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 788418728 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1964377209 ^ var22)) {
                  var32 = 1694989424 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 2136089291 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (229543043 ^ var22)) {
                     var32 = 472648253 ^ var22;
                     throw new IOException();
                  }
               }
            }
         }
      }

      var22 = 1004840371 ^ var22;
      return var14;
   }

   public static void openLink(String var0) {
      int var9;
      var9 = 1063374745;
      label112:
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -82936631) {
         var9 = 1999055264;

         try {
            Desktop var1 = Desktop.getDesktop();
            URI var6 = URI.create(var0);
            var1.browse(var6);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1187427069) {
               break label112;
            }
         } catch (IOException var11) {
            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var9)) {
               case -1187427069:
                  var9 ^= 315985432;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 798309827) {
                     var9 ^= 732597425;
                     var11.printStackTrace();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1925273674) {
                        int var10000 = 1882082698 ^ var9;
                        return;
                     }
                  }
                  break label112;
               default:
                  throw new IllegalAccessException("Error in hash");
            }
         }

         var9 = 1342634242;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -2143827950) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -2143827950) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1358144901);

            throw new IllegalAccessException("double");
         }

         label126:
         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
               case 19257885:
                  break;
               case 185455221:
                  var9 = 1261552025;
                  break label126;
               case 552646303:
               default:
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1502481610) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 785760669);

                  throw new IllegalAccessException("double");
               case 643764136:
                  break label126;
            }
         }

         try {
            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9) != 28322857) {
               throw null;
            }

            throw new IllegalAccessException();
         } catch (IllegalAccessException var10) {
            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var9)) {
               case 1502481610:
                  var9 = 2039951393 ^ var9;
                  break;
               case 2038827274:
                  var9 = 2106994841 ^ var9;
                  break;
               default:
                  throw new RuntimeException("Error in hash");
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1791521343) {
               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1791521343) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (16585528 ^ var9)) {
                     int var14 = 579629704 ^ var9;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 2038827274 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (2012733124 ^ var9)) {
                        var14 = 1733422660 ^ var9;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }

         label119:
         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
               case 35866354:
                  int var13 = 214996795 ^ var9;
                  return;
               case 433168540:
                  break;
               case 479151512:
                  return;
               case 1810312967:
               default:
                  break label119;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1925273674) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (82120286 ^ var9)) {
            int var16 = 131832720 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -82936631 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1674464610 ^ var9)) {
               var16 = 1136281169 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -206359527 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1322677046 ^ var9)) {
                  var16 = 283566014 ^ var9;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 798309827 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1309256307 ^ var9)) {
                     var16 = 1523712526 ^ var9;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1187427069 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (946740214 ^ var9)) {
                        var16 = 580210563 ^ var9;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }
   }

   public static void openFolder(File var0) {
      int var16 = 2033965946;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -908141613) {
         var16 = 1268527955;
         label127:
         if (var0.exists()) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1558289050) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -1507630429) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 918130465
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1558289050
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 453813388
               );

               throw new IllegalAccessException("double");
            }

            var16 = 1484449673;

            try {
               Desktop var9 = Desktop.getDesktop();
               var9.open(var0);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -1009304502) {
                  break label127;
               }
            } catch (IOException var18) {
               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var16)) {
                  case -1009304502:
                     var16 ^= 1352810361;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 1187432320) {
                        int var23 = 2040620913 ^ var16;
                        RuntimeException var11 = new RuntimeException(var18);
                        throw var11;
                     }
                     break label127;
                  default:
                     throw new IllegalAccessException("Error in hash");
               }
            }

            var16 = 1831391848;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 1766232899) {
               var16 = m1250(var16, 434945596);

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var16) != 37545254) {
                     throw null;
                  }

                  throw new RuntimeException();
               } catch (RuntimeException var17) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var16)) {
                     case -1507630429:
                        var16 = m1250(var16, 931659880);
                        break;
                     case -610401632:
                        var16 = 1480567912 ^ var16;
                        break;
                     default:
                        throw new IllegalAccessException("Error in hash");
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 442720738) {
                  int var24 = 640815271 ^ var16;
                  return;
               }
            }
         } else {
            var16 = m1250(var16, 921654615);
            C134 var6 = C134.WARNING;
            String var2 = kbxjznyjta(m1241(), var16);
            String var3 = kbxjznyjta(m1242(), var16);
            C432.post(var6, var2, var3);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -342151133) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -342151133) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != (2054895927 ^ var16));

               int var22 = 2075439883 ^ var16;
               throw new IOException("double");
            }

            var16 = 1566443588 ^ var16;
            var0.mkdirs();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 23818753) {
               int var10000 = 1163072219 ^ var16;
               return;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 23818753) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (371952329 ^ var16)) {
            int var25 = 1652817188 ^ var16;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 1766232899 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1333229985 ^ var16)) {
               var25 = 632259168 ^ var16;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1009304502 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1290255201 ^ var16)) {
                  var25 = 429480682 ^ var16;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -908141613 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (167426311 ^ var16)) {
                     var25 = 1769578321 ^ var16;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 442720738 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (400938507 ^ var16)) {
                        var25 = 368529442 ^ var16;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 1187432320 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1679965424 ^ var16)) {
                           var25 = 1108580139 ^ var16;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 737404123 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (520958450 ^ var16)) {
                              var25 = 705308518 ^ var16;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -610401632 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1498282937 ^ var16)) {
                                 var25 = 49435448 ^ var16;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1949434869
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1937509611 ^ var16)) {
                                    var25 = 499833768 ^ var16;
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

   public static void deleteFile(File var0) {
      int var25 = 246556213;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 1972449704) {
         label370: {
            label323: {
               label322: {
                  label321: {
                     label344: {
                        var25 = 1299659395;
                        label318:
                        if (var0.exists()) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1807340570) {
                              break label344;
                           }

                           var25 = 502388884;
                           byte var5 = 0;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -275856224) {
                              break label321;
                           }

                           var25 = 1247649667;

                           label337: {
                              try {
                                 byte var10 = var0.delete();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1391262746) {
                                    break label322;
                                 }

                                 var25 = 1985627347;
                                 var5 = var10;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1294850405) {
                                    break label323;
                                 }
                              } catch (Exception var29) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var25)) {
                                    case -1294850405:
                                       var25 = 1332329133 ^ var25;
                                       break;
                                    case 1391262746:
                                       var25 = 1936613885 ^ var25;
                                       break;
                                    default:
                                       throw new IOException("Error in hash");
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -912264207) {
                                    break label321;
                                 }

                                 var25 = 387705314 ^ var25;
                                 var29.printStackTrace();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1900068065) {
                                    break label322;
                                 }

                                 var25 = 45538155 ^ var25;
                                 break label337;
                              }

                              var25 = 176285082;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1410280656) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1410280656) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 703904581);

                                 throw new IOException("double");
                              }

                              var25 = 666539685;

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25) != 217687141) {
                                    throw null;
                                 }

                                 throw new IOException();
                              } catch (IOException var28) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var25)) {
                                    case -1352163126:
                                       var25 = 2044174577;
                                       break;
                                    case 1037350185:
                                       var25 = m1250(var25, 742085864);
                                       break;
                                    default:
                                       throw new RuntimeException("Error in hash");
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1544426088) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1544426088) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (471661306 ^ var25));

                                    int var49 = 2060066396 ^ var25;
                                    throw new RuntimeException("double");
                                 }
                              }

                              label311:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25)) {
                                    case 86425478:
                                    default:
                                       break label321;
                                    case 105604084:
                                       var25 ^= 656346810;
                                       break label311;
                                    case 1500898094:
                                       break;
                                    case 1949887321:
                                       break label311;
                                 }
                              }
                           }

                           if (var5 != (748604663 ^ var25)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1693870009) {
                                 break label318;
                              }

                              var25 = 450075726 ^ var25;
                              C134 var13 = C134.SUCCESS;
                              String var17 = kbxjznyjta(m1245(), var25);
                              String var19 = kbxjznyjta(m1246(), var25);
                              C432.post(var13, var17, var19, 4.0F);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1301641783) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1301641783) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (84490905 ^ var25));

                                 int var43 = 1316710336 ^ var25;
                                 throw new IOException("double");
                              }

                              label268:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25)) {
                                    case 154532395:
                                       var25 ^= 970336463;
                                    case 1633630630:
                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25) != 238892799) {
                                             throw null;
                                          }

                                          throw new RuntimeException();
                                       } catch (RuntimeException var27) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var25)) {
                                             case 1801835579:
                                                var25 = m1250(var25, 735299289);
                                                break;
                                             case 2094777264:
                                                var25 = m1250(var25, 1227097128);
                                                break;
                                             default:
                                                throw new IllegalAccessException("Error in hash");
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 905700082) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 905700082) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (151668295 ^ var25));

                                             int var42 = 562854935 ^ var25;
                                             throw new IllegalAccessException("double");
                                          }

                                          var25 = 484470675 ^ var25;
                                          break label268;
                                       }
                                    case 755449171:
                                    default:
                                       break label370;
                                    case 1376014328:
                                 }
                              }
                           } else {
                              label298:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25)) {
                                    case 108233088:
                                       var25 ^= 853327320;
                                       break label298;
                                    case 343581344:
                                    default:
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1919690162) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (75425103 ^ var25));

                                       int var38 = 1354148088 ^ var25;
                                       throw new RuntimeException("double");
                                    case 346223012:
                                       break;
                                    case 1011384508:
                                       break label298;
                                 }
                              }

                              C134 var12 = C134.WARNING;
                              String var2 = kbxjznyjta(m1247(), var25);
                              String var3 = kbxjznyjta(m1248(), var25);
                              C432.post(var12, var2, var3, 4.0F);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -233600648) {
                                 break label344;
                              }

                              var25 = 1142776546 ^ var25;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -755458454) {
                              var25 = m1250(var25, 336762747);

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25) != 129400685) {
                                    throw null;
                                 }

                                 throw new RuntimeException();
                              } catch (RuntimeException var26) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var25)) {
                                    case -792989741:
                                       var25 = 788187213 ^ var25;
                                       break;
                                    case 1919690162:
                                       var25 = m1250(var25, 446705921);
                                       break;
                                    default:
                                       throw new IllegalAccessException("Error in hash");
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1485984326) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1485984326) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (1371394816 ^ var25));

                                    int var41 = 1357538095 ^ var25;
                                    throw new IllegalAccessException("double");
                                 }

                                 int var40 = 265374847 ^ var25;
                                 return;
                              }
                           }
                           break label370;
                        } else {
                           var25 = m1250(var25, 111695155);
                           C134 var16 = C134.WARNING;
                           String var18 = kbxjznyjta(m1243(), var25);
                           String var20 = kbxjznyjta(m1244(), var25);
                           C432.post(var16, var18, var20, 4.0F);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 1593539970) {
                              int var10000 = 283350648 ^ var25;
                              return;
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -792989741) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (977411996 ^ var25)) {
                              int var44 = 1658094961 ^ var25;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 1593539970 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (747672258 ^ var25)) {
                                 var44 = 1541934700 ^ var25;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -639119806 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (619201862 ^ var25)) {
                                    var44 = 21509360 ^ var25;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 1693870009
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (544104637 ^ var25)) {
                                       var44 = 682546076 ^ var25;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 1037350185
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (2127820446 ^ var25)) {
                                          var44 = 1323606968 ^ var25;
                                          throw new RuntimeException();
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1807340570) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1376646425 ^ var25)) {
                           int var56 = 527873918 ^ var25;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -233600648 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1989268072 ^ var25)) {
                              var56 = 1577314785 ^ var25;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 2094777264 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1019318469 ^ var25)) {
                                 var56 = 1366562699 ^ var25;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -912264207) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1119965268 ^ var25)) {
                        int var53 = 1242798074 ^ var25;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -1352163126 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1188704073 ^ var25)) {
                           var53 = 648827056 ^ var25;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -275856224 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1670211061 ^ var25)) {
                              var53 = 1230621833 ^ var25;
                              throw new IOException("double");
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1801835579) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (2074504499 ^ var25)) {
                     int var50 = 1929785091 ^ var25;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 1391262746 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (857138088 ^ var25)) {
                        var50 = 266892103 ^ var25;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 1900068065 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1664819833 ^ var25)) {
                           var50 = 661952399 ^ var25;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1294850405) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1048572708);

            throw new IOException("double");
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -755458454) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (1057492447 ^ var25));

         int var39 = 2044796366 ^ var25;
         throw new IOException("double");
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1972449704) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 442541506);

         throw new IllegalAccessException("double");
      }
   }

   static {
      f1472[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
      f1472[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
      f1472[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
      f1472[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
      f1472[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
      f1472[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
      f1472[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
      f1472[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
      f1472[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
      f1472[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
      f1472[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
      f1472[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
      f1472[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
      f1472[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
      f1472[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
      int var3 = new Random(552676222128664354L).nextInt();
      f1469 = -296668826 ^ var3;
   }

   public static String kbxjznyjta(byte[] var0, int var1) {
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
      String var29 = f1471;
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

   private static byte[] m1239() {
      return new byte[]{0, 0, 0, 0, 0, 0, 0, 0};
   }

   private static byte[] m1240() {
      return new byte[]{0, 0, 0, 0, 0, 0, 0, 0};
   }

   private static byte[] m1241() {
      return new byte[]{0, 0, 0, 5, 0, 0, 0, 0};
   }

   private static byte[] m1242() {
      return new byte[]{0, 0, 0, 34, 0, 0, 0, 5};
   }

   private static byte[] m1243() {
      return new byte[]{0, 0, 0, 5, 0, 0, 0, 39};
   }

   private static byte[] m1244() {
      return new byte[]{0, 0, 0, 19, 0, 0, 0, 44};
   }

   private static byte[] m1245() {
      return new byte[]{0, 0, 0, 7, 0, 0, 0, 63};
   }

   private static byte[] m1246() {
      return new byte[]{0, 0, 0, 12, 0, 0, 0, 70};
   }

   private static byte[] m1247() {
      return new byte[]{0, 0, 0, 5, 0, 0, 0, 82};
   }

   private static byte[] m1248() {
      return new byte[]{0, 0, 0, 25, 0, 0, 0, 87};
   }

   private static byte[] m1249() {
      return new byte[]{
         50,
         116,
         48,
         70,
         55,
         67,
         52,
         88,
         53,
         68,
         50,
         119,
         48,
         91,
         55,
         93,
         52,
         83,
         53,
         83,
         50,
         67,
         48,
         20,
         55,
         85,
         52,
         88,
         53,
         83,
         50,
         66,
         48,
         20,
         55,
         95,
         52,
         88,
         53,
         66,
         50,
         17,
         48,
         81,
         55,
         73,
         52,
         94,
         53,
         69,
         50,
         69,
         48,
         24,
         55,
         17,
         52,
         84,
         53,
         68,
         50,
         84,
         48,
         85,
         55,
         69,
         52,
         94,
         53,
         88,
         50,
         86,
         48,
         26,
         55,
         31,
         52,
         25,
         49,
         119,
         55,
         64,
         57,
         65,
         52,
         92,
         50,
         66,
         49,
         116,
         55,
         91,
         57,
         95,
         52,
         86,
         50,
         16,
         49,
         86,
         55,
         93,
         57,
         86,
         52,
         64,
         50,
         16,
         49,
         92,
         55,
         93,
         57,
         71,
         52,
         19,
         50,
         85,
         49,
         74,
         55,
         91,
         57,
         64,
         52,
         71,
         57,
         98,
         49,
         69,
         51,
         85,
         54,
         83,
         49,
         92,
         49,
         66,
         48,
         64,
         57,
         119,
         49,
         89,
         51,
         90,
         54,
         85,
         49,
         25,
         49,
         85,
         48,
         86,
         54,
         90,
         48,
         84,
         57,
         69,
         49,
         85,
         51,
         82,
         53,
         117,
         55,
         68,
         55,
         66,
         56,
         92,
         49,
         71,
         53,
         118,
         55,
         95,
         55,
         92,
         56,
         86,
         49,
         21,
         48,
         84,
         54,
         88,
         48,
         77,
         51,
         93,
         53,
         84,
         55,
         22,
         55,
         94,
         56,
         92,
         49,
         65,
         48,
         23,
         54,
         85,
         48,
         93,
         51,
         17,
         53,
         84,
         55,
         83,
         55,
         92,
         56,
         86,
         49,
         65,
         48,
         82,
         54,
         83
      };
   }

   private static int m1250(int var0, int var1) {
      return var1 ^ var0;
   }
}
