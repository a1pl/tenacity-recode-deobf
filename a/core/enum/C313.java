package a.core.enum;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public enum C313 {
   R_1_19_1,
   R_1_19,
   R1_18_2,
   R1_18,
   R1_17_1,
   R1_17,
   R1_16_4,
   R1_16_3,
   R1_16_2,
   R1_16_1,
   R1_16,
   R1_15_2,
   R1_15_1,
   R1_15,
   R1_14_4,
   R1_14_3,
   R1_14_2,
   R1_14_1,
   R1_14,
   R1_13_2,
   R1_13_1,
   R1_13,
   R1_12_2,
   R1_12_1,
   R1_12,
   R1_11_1,
   R1_11,
   R1_10,
   R1_9_3,
   R1_9_2,
   R1_9_1,
   R1_9,
   R1_8,
   R1_7_6,
   R1_7;

   private final ProtocolVersion f1854;
   private final C164 f1855;

   private C313(ProtocolVersion var3, C164 var4) {
      int var14 = 1310768191;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14)) {
            case 123675290:
               var14 = 1973547108;
            case 1453618291:
               var14 = 946814437 ^ var14;
               this.f1854 = var3;
               var14 = 13242499 ^ var14;
               this.f1855 = var4;
               int var10000 = 1472037711 ^ var14;
               return;
            case 321128746:
            default:
               throw new RuntimeException();
            case 1390253040:
         }
      }
   }

   public ProtocolVersion getVersion() {
      int var5 = 1221905882;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1185312466) {
         return this.f1854;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1624453255) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1441981951
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1185312466
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1664797688
         );

         throw new IOException();
      }
   }

   public C164 getInfo() {
      int var5 = 513249556;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -188970848) {
         return this.f1855;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -188970848) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1420208927
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2111854664
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1206223142
         );

         throw new RuntimeException();
      }
   }

   public static C313 getProtocolCollectionById(int var0) {
      int var22 = 1673024756;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 499296163) {
         var22 = 723320904;
         C313[] var3 = values();
         int var4 = var3.length;
         int var5 = 0;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1491599937) {
            var22 = 1721012689;

            while (var5 < var4) {
               label148: {
                  label104:
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 883199627) {
                     var22 = 1930919759 ^ var22;
                     C313 var6 = var3[var5];
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1407224592) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1407224592) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (28620198 ^ var22));

                        int var33 = 976027774 ^ var22;
                        throw new RuntimeException("double");
                     }

                     var22 = 919213718 ^ var22;
                     int var16 = var6.getVersion().getVersion();
                     if (var16 == var0) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 441434177) {
                           int var32 = 582096581 ^ var22;
                           return var6;
                        }
                        break label148;
                     }

                     label111:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                           case 73364422:
                              var22 ^= 1242592262;
                              break label111;
                           case 289138440:
                           default:
                              break label104;
                           case 793542492:
                              break label111;
                           case 932767154:
                        }
                     }

                     var5 += 1767476239 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1254908019) {
                        var22 = 1611074516 ^ var22;

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22) != 36122216) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var23) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var22)) {
                              case -72180096:
                                 var22 = 291758273 ^ var22;
                                 break;
                              case 1257520848:
                                 var22 = m1828(var22, 122369227);
                                 break;
                              default:
                                 throw new IOException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1890424968) {
                              var22 = m1828(var22, 1753293504);
                              continue;
                           }
                        }
                     }
                     break label148;
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 883199627) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (1335697791 ^ var22));

                  int var10000 = 893282982 ^ var22;
                  throw new IOException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1890424968) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (497854634 ^ var22)) {
                     int var28 = 1652219901 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1254908019 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1403381923 ^ var22)) {
                        var28 = 2049156904 ^ var22;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 441434177 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (6382624 ^ var22)) {
                           var28 = 1591708119 ^ var22;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1672551223 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1396344386 ^ var22)) {
                              var28 = 1898997456 ^ var22;
                              throw new RuntimeException();
                           }
                        }
                     }
                  }
               }
            }

            int var34 = 1427983688 ^ var22;
            return null;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1257520848) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 601153582
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1491599937
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 235264845
            );

            throw new IOException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 499296163) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 216549148
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -72180096
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 99792526
         );

         throw new IllegalAccessException("double");
      }
   }

   public static ProtocolVersion getProtocolById(int var0) {
      int var26;
      label141: {
         var26 = 1713224890;
         label117:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 820897235) {
            var26 = 886389968;
            C313[] var3 = values();
            int var4 = var3.length;
            int var5 = 0;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1498814847) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1498814847) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 2019448952);

               throw new IOException("double");
            }

            for (var26 = 322079507; var5 < var4; var26 = 612406604 ^ var26) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1718331240) {
                  break label141;
               }

               var26 = 1756200987 ^ var26;
               C313 var6 = var3[var5];
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -587704253) {
                  break label117;
               }

               var26 ^= 1457736859;
               int var15 = var6.getVersion().getVersion();
               if (var15 == var0) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1809988761) {
                     int var27 = 1805408070 ^ var26;
                     return var6.getVersion();
                  }
                  break label117;
               }

               var26 ^= 1596096986;
               var5 += 1918813768 ^ var26;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1829359029) {
                  break label117;
               }

               label106:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var26)) {
                     case 228053619:
                        var26 ^= 1138389386;
                     case 992043977:
                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var26) != 267457933) {
                              throw null;
                           }

                           throw new IOException();
                        } catch (IOException var24) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var26)) {
                              case -1943683559:
                                 var26 ^= 104245660;
                                 break label106;
                              case 738299160:
                                 var26 ^= 842149884;
                                 break label106;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }
                        }
                     case 976378026:
                     default:
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -560944335) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != (2121302958 ^ var26));

                        int var10000 = 1889738455 ^ var26;
                        throw new IOException("double");
                     case 1938153416:
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1114574087) {
                  break label117;
               }
            }

            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var26)) {
                  case 87162438:
                     int var37 = 685809269 ^ var26;
                     return null;
                  case 891745895:
                  default:
                     break label141;
                  case 1415018495:
                     return null;
                  case 1537069472:
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1114574087) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (952634514 ^ var26)) {
               int var28 = 858535190 ^ var26;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 738299160 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (609570652 ^ var26)) {
                  var28 = 1889811222 ^ var26;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -1829359029 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1279130278 ^ var26)) {
                     var28 = 1047544848 ^ var26;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -587704253 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (697849877 ^ var26)) {
                        var28 = 998957597 ^ var26;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 820897235 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1868185755 ^ var26)) {
                           var28 = 1281250767 ^ var26;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1809988761 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1538267238 ^ var26)) {
                              var28 = 921043430 ^ var26;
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
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1943683559) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1577111872 ^ var26)) {
            int var34 = 247874074 ^ var26;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 922781354 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (480260116 ^ var26)) {
               var34 = 470494370 ^ var26;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -1718331240 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1730022684 ^ var26)) {
                  var34 = 71629825 ^ var26;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   public static C164 getProtocolInfoById(int var0) {
      int var23;
      label133: {
         var23 = 267631032;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 2141048256) {
            var23 = 1179367241;
            C313[] var3 = values();
            int var4 = var3.length;
            int var5 = 0;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 845003338) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 845003338) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 1923140473);

               throw new IOException("double");
            }

            var23 = 1859337187;

            label124:
            while (true) {
               if (var5 >= var4) {
                  m1828(var23, 515309);
                  return null;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 1989795611) {
                  break;
               }

               var23 ^= 2133233467;
               C313 var6 = var3[var5];
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -1884444992) {
                  break label133;
               }

               var23 ^= 215702895;
               int var15 = var6.getVersion().getVersion();
               if (var15 == var0) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -378057288) {
                     int var29 = 113079133 ^ var23;
                     return var6.getInfo();
                  }
                  break;
               }

               var23 = 1029970673 ^ var23;
               var5 += 541782855 ^ var23;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 39295537) {
                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 39295537) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1715049758 ^ var23)) {
                        int var10000 = 15089260 ^ var23;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -39918838 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1070807188 ^ var23)) {
                           var10000 = 41051829 ^ var23;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               var23 = m1828(var23, 2123699713);

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23) != 131175142) {
                     throw null;
                  }

                  throw new IOException();
               } catch (IOException var24) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var23)) {
                     case -151049670:
                        var23 = 181242797 ^ var23;
                        break;
                     case -39918838:
                        var23 = 195146379 ^ var23;
                        break;
                     default:
                        throw new IllegalAccessException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -1600948398) {
                     break;
                  }

                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23)) {
                        case 48489207:
                           var23 ^= 985748745;
                           continue label124;
                        case 284933872:
                        default:
                           break label133;
                        case 1543397682:
                           break;
                        case 1652582116:
                           continue label124;
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -378057288) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (2085292444 ^ var23)) {
               int var32 = 32989029 ^ var23;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 2141048256 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (579101330 ^ var23)) {
                  var32 = 281844761 ^ var23;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -1600948398 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1172859288 ^ var23)) {
                     var32 = 1482127482 ^ var23;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 1989795611 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (818335244 ^ var23)) {
                        var32 = 1143512990 ^ var23;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 1990670451) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (133275969 ^ var23)) {
            int var30 = 361349357 ^ var23;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -1884444992 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1642703905 ^ var23)) {
               var30 = 2075996556 ^ var23;
               throw new RuntimeException("double");
            }
         }
      }
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      int var259;
      label339: {
         label338: {
            label337: {
               label336: {
                  label335: {
                     label334: {
                        label333: {
                           label332: {
                              label331: {
                                 var259 = 509156515;
                                 String var1 = ncakueksib(m1805(), m1792(), var259);
                                 byte var2 = 0;
                                 ProtocolVersion var3 = ProtocolVersion.v1_19_1;
                                 C164 var4 = C398.R1_19_1;
                                 C313 var0 = new C313(var3, var4);
                                 R_1_19_1 = var0;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == -221715176) {
                                    var259 = 1346500440;
                                    String var41 = ncakueksib(m1821(), m1792(), var259);
                                    byte var110 = 1;
                                    ProtocolVersion var179 = ProtocolVersion.v1_19;
                                    C164 var213 = C398.R1_19;
                                    C313 var5 = new C313(var179, var213);
                                    R_1_19 = var5;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -2112898366) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -2112898366) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != 250991724);

                                       throw new IOException("double");
                                    }

                                    var259 = 1926782737;
                                    String var42 = ncakueksib(m1793(), m1792(), var259);
                                    byte var111 = 2;
                                    ProtocolVersion var180 = ProtocolVersion.v1_18_2;
                                    C164 var214 = C398.R1_18_2;
                                    C313 var6 = new C313(var180, var214);
                                    R1_18_2 = var6;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -1765607285) {
                                       break label331;
                                    }

                                    var259 = 1270371723;
                                    String var43 = ncakueksib(m1827(), m1792(), var259);
                                    byte var112 = 3;
                                    ProtocolVersion var181 = ProtocolVersion.v1_18;
                                    C164 var215 = C398.R1_18;
                                    C313 var7 = new C313(var181, var215);
                                    R1_18 = var7;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != 1573039194) {
                                       break label332;
                                    }

                                    var259 = 1354024015;
                                    String var44 = ncakueksib(m1815(), m1792(), var259);
                                    byte var113 = 4;
                                    ProtocolVersion var182 = ProtocolVersion.v1_17_1;
                                    C164 var216 = C398.R1_17_1;
                                    C313 var8 = new C313(var182, var216);
                                    R1_17_1 = var8;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -2052709766) {
                                       break label332;
                                    }

                                    var259 = 894403456;
                                    String var45 = ncakueksib(m1819(), m1792(), var259);
                                    byte var114 = 5;
                                    ProtocolVersion var183 = ProtocolVersion.v1_17;
                                    C164 var217 = C398.R1_17;
                                    C313 var9 = new C313(var183, var217);
                                    R1_17 = var9;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -1434706943) {
                                       break label333;
                                    }

                                    var259 = 1563852351;
                                    String var46 = ncakueksib(m1818(), m1792(), var259);
                                    byte var115 = 6;
                                    ProtocolVersion var184 = ProtocolVersion.v1_16_4;
                                    C164 var218 = C398.R1_16_4;
                                    C313 var10 = new C313(var184, var218);
                                    R1_16_4 = var10;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -374083078) {
                                       break label334;
                                    }

                                    var259 = 533751725;
                                    String var47 = ncakueksib(m1813(), m1792(), var259);
                                    byte var116 = 7;
                                    ProtocolVersion var185 = ProtocolVersion.v1_16_3;
                                    C164 var219 = C398.R1_16_3;
                                    C313 var11 = new C313(var185, var219);
                                    R1_16_3 = var11;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == -24953496) {
                                       var259 = 1456596873;
                                       String var48 = ncakueksib(m1823(), m1792(), var259);
                                       byte var117 = 8;
                                       ProtocolVersion var186 = ProtocolVersion.v1_16_2;
                                       C164 var220 = C398.R1_16_2;
                                       C313 var12 = new C313(var186, var220);
                                       R1_16_2 = var12;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -1232126902) {
                                          break label335;
                                       }

                                       var259 = 1135495204;
                                       String var49 = ncakueksib(m1809(), m1792(), var259);
                                       byte var118 = 9;
                                       ProtocolVersion var187 = ProtocolVersion.v1_16_1;
                                       C164 var221 = C398.R1_16_1;
                                       C313 var13 = new C313(var187, var221);
                                       R1_16_1 = var13;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != 494027042) {
                                          break label333;
                                       }

                                       var259 = 842944651;
                                       String var50 = ncakueksib(m1803(), m1792(), var259);
                                       byte var119 = 10;
                                       ProtocolVersion var188 = ProtocolVersion.v1_16;
                                       C164 var222 = C398.R1_16;
                                       C313 var14 = new C313(var188, var222);
                                       R1_16 = var14;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -1846377383) {
                                          break label336;
                                       }

                                       var259 = 1461083190;
                                       String var51 = ncakueksib(m1814(), m1792(), var259);
                                       byte var120 = 11;
                                       ProtocolVersion var189 = ProtocolVersion.v1_15_2;
                                       C164 var223 = C398.R1_15_2;
                                       C313 var15 = new C313(var189, var223);
                                       R1_15_2 = var15;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == -1196236366) {
                                          var259 = 873226015;
                                          String var52 = ncakueksib(m1794(), m1792(), var259);
                                          byte var121 = 12;
                                          ProtocolVersion var190 = ProtocolVersion.v1_15_1;
                                          C164 var224 = C398.R1_15_1;
                                          C313 var16 = new C313(var190, var224);
                                          R1_15_1 = var16;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == -1604126471) {
                                             var259 = 1530298583;
                                             String var53 = ncakueksib(m1822(), m1792(), var259);
                                             byte var122 = 13;
                                             ProtocolVersion var191 = ProtocolVersion.v1_15;
                                             C164 var225 = C398.R1_15;
                                             C313 var17 = new C313(var191, var225);
                                             R1_15 = var17;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -642513222) {
                                                break label337;
                                             }

                                             var259 = 395358587;
                                             String var54 = ncakueksib(m1799(), m1792(), var259);
                                             byte var123 = 14;
                                             ProtocolVersion var192 = ProtocolVersion.v1_14_4;
                                             C164 var226 = C398.R1_14_4;
                                             C313 var18 = new C313(var192, var226);
                                             R1_14_4 = var18;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -1132098600) {
                                                break label337;
                                             }

                                             var259 = 1439375975;
                                             String var55 = ncakueksib(m1820(), m1792(), var259);
                                             byte var124 = 15;
                                             ProtocolVersion var193 = ProtocolVersion.v1_14_3;
                                             C164 var227 = C398.R1_14_3;
                                             C313 var19 = new C313(var193, var227);
                                             R1_14_3 = var19;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -1369894086) {
                                                break label336;
                                             }

                                             var259 = 2110055766;
                                             String var56 = ncakueksib(m1806(), m1792(), var259);
                                             byte var125 = 16;
                                             ProtocolVersion var194 = ProtocolVersion.v1_14_2;
                                             C164 var228 = C398.R1_14_2;
                                             C313 var20 = new C313(var194, var228);
                                             R1_14_2 = var20;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == -299423053) {
                                                var259 = 833044468;
                                                String var57 = ncakueksib(m1807(), m1792(), var259);
                                                byte var126 = 17;
                                                ProtocolVersion var195 = ProtocolVersion.v1_14_1;
                                                C164 var229 = C398.R1_14_1;
                                                C313 var21 = new C313(var195, var229);
                                                R1_14_1 = var21;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -1925578847) {
                                                   break label338;
                                                }

                                                var259 = 86536138;
                                                String var58 = ncakueksib(m1800(), m1792(), var259);
                                                byte var127 = 18;
                                                ProtocolVersion var196 = ProtocolVersion.v1_14;
                                                C164 var230 = C398.R1_14;
                                                C313 var22 = new C313(var196, var230);
                                                R1_14 = var22;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != 692289104) {
                                                   break label339;
                                                }

                                                var259 = 949837214;
                                                String var59 = ncakueksib(m1810(), m1792(), var259);
                                                byte var128 = 19;
                                                ProtocolVersion var197 = ProtocolVersion.v1_13_2;
                                                C164 var231 = C398.R1_13_2;
                                                C313 var23 = new C313(var197, var231);
                                                R1_13_2 = var23;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -991236879) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -991236879) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != 1701134482);

                                                   throw new IOException("double");
                                                }

                                                var259 = 649670414;
                                                String var60 = ncakueksib(m1812(), m1792(), var259);
                                                byte var129 = 20;
                                                ProtocolVersion var198 = ProtocolVersion.v1_13_1;
                                                C164 var232 = C398.R1_13_1;
                                                C313 var24 = new C313(var198, var232);
                                                R1_13_1 = var24;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != 902396017) {
                                                   break label339;
                                                }

                                                var259 = 1721722069;
                                                String var61 = ncakueksib(m1811(), m1792(), var259);
                                                byte var130 = 21;
                                                ProtocolVersion var199 = ProtocolVersion.v1_13;
                                                C164 var233 = C398.R1_13;
                                                C313 var25 = new C313(var199, var233);
                                                R1_13 = var25;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != 888874667) {
                                                   break label335;
                                                }

                                                var259 = 442680883;
                                                String var62 = ncakueksib(m1824(), m1792(), var259);
                                                byte var131 = 22;
                                                ProtocolVersion var200 = ProtocolVersion.v1_12_2;
                                                C164 var234 = C398.R1_12_2;
                                                C313 var26 = new C313(var200, var234);
                                                R1_12_2 = var26;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -753520232) {
                                                   break label339;
                                                }

                                                var259 = 168553785;
                                                String var63 = ncakueksib(m1797(), m1792(), var259);
                                                byte var132 = 23;
                                                ProtocolVersion var201 = ProtocolVersion.v1_12_1;
                                                C164 var235 = C398.R1_12_1;
                                                C313 var27 = new C313(var201, var235);
                                                R1_12_1 = var27;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != 1348430280) {
                                                   break label336;
                                                }

                                                var259 = 1695920950;
                                                String var64 = ncakueksib(m1798(), m1792(), var259);
                                                byte var133 = 24;
                                                ProtocolVersion var202 = ProtocolVersion.v1_12;
                                                C164 var236 = C398.R1_12;
                                                C313 var28 = new C313(var202, var236);
                                                R1_12 = var28;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != 682465715) {
                                                   break label339;
                                                }

                                                var259 = 274108510;
                                                String var65 = ncakueksib(m1817(), m1792(), var259);
                                                byte var134 = 25;
                                                ProtocolVersion var203 = ProtocolVersion.v1_11_1;
                                                C164 var237 = C398.R1_11_1;
                                                C313 var29 = new C313(var203, var237);
                                                R1_11_1 = var29;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -2102099216) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -2102099216) {
                                                      }
                                                   } while (
                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != 266051769
                                                         || mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -2123844703
                                                         || mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != 1388204054
                                                   );

                                                   throw new IOException("double");
                                                }

                                                var259 = 1430030778;
                                                String var66 = ncakueksib(m1816(), m1792(), var259);
                                                byte var135 = 26;
                                                ProtocolVersion var204 = ProtocolVersion.v1_11;
                                                C164 var238 = C398.R1_11;
                                                C313 var30 = new C313(var204, var238);
                                                R1_11 = var30;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -1444655662) {
                                                   break label338;
                                                }

                                                var259 = 2140698174;
                                                String var67 = ncakueksib(m1802(), m1792(), var259);
                                                byte var136 = 27;
                                                ProtocolVersion var205 = ProtocolVersion.v1_10;
                                                C164 var239 = C398.R1_10;
                                                C313 var31 = new C313(var205, var239);
                                                R1_10 = var31;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -54283789) {
                                                   break label333;
                                                }

                                                var259 = 1214553506;
                                                String var68 = ncakueksib(m1795(), m1792(), var259);
                                                byte var137 = 28;
                                                ProtocolVersion var206 = ProtocolVersion.v1_9_3;
                                                C164 var240 = C398.R1_9_3;
                                                C313 var32 = new C313(var206, var240);
                                                R1_9_3 = var32;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == 1126493458) {
                                                   var259 = 134571330;
                                                   String var69 = ncakueksib(m1808(), m1792(), var259);
                                                   byte var138 = 29;
                                                   ProtocolVersion var207 = ProtocolVersion.v1_9_2;
                                                   C164 var241 = C398.R1_9_2;
                                                   C313 var33 = new C313(var207, var241);
                                                   R1_9_2 = var33;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != 1076570640) {
                                                      break label334;
                                                   }

                                                   var259 = 1932691935;
                                                   String var70 = ncakueksib(m1796(), m1792(), var259);
                                                   byte var139 = 30;
                                                   ProtocolVersion var208 = ProtocolVersion.v1_9_1;
                                                   C164 var242 = C398.R1_9_1;
                                                   C313 var34 = new C313(var208, var242);
                                                   R1_9_1 = var34;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -1718333701) {
                                                      break label339;
                                                   }

                                                   var259 = 663199542;
                                                   String var71 = ncakueksib(m1804(), m1792(), var259);
                                                   byte var140 = 31;
                                                   ProtocolVersion var209 = ProtocolVersion.v1_9;
                                                   C164 var243 = C398.R1_9;
                                                   C313 var35 = new C313(var209, var243);
                                                   R1_9 = var35;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != 1010629041) {
                                                      break label337;
                                                   }

                                                   var259 = 1058927033;
                                                   String var72 = ncakueksib(m1825(), m1792(), var259);
                                                   byte var141 = 32;
                                                   ProtocolVersion var210 = ProtocolVersion.v1_8;
                                                   C164 var244 = C398.R1_8;
                                                   C313 var36 = new C313(var210, var244);
                                                   R1_8 = var36;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -118518327) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -118518327) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != 1883301854);

                                                      throw new IOException("double");
                                                   }

                                                   var259 = 142864394;
                                                   String var73 = ncakueksib(m1801(), m1792(), var259);
                                                   byte var142 = 33;
                                                   ProtocolVersion var211 = ProtocolVersion.v1_7_6;
                                                   C164 var245 = C398.R1_7_6;
                                                   C313 var37 = new C313(var211, var245);
                                                   R1_7_6 = var37;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == 1142915152) {
                                                      var259 = 1017200928;
                                                      String var74 = ncakueksib(m1826(), m1792(), var259);
                                                      byte var143 = 34;
                                                      ProtocolVersion var212 = ProtocolVersion.v1_7_1;
                                                      C164 var246 = C398.R1_7;
                                                      C313 var38 = new C313(var212, var246);
                                                      R1_7 = var38;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == -452327167) {
                                                         C313[] var40 = new C313[35];
                                                         byte var75 = 0;
                                                         C313 var144 = R_1_19_1;
                                                         var40[var75] = var144;
                                                         byte var76 = 1;
                                                         C313 var145 = R_1_19;
                                                         var40[var76] = var145;
                                                         byte var77 = 2;
                                                         C313 var146 = R1_18_2;
                                                         var40[var77] = var146;
                                                         byte var78 = 3;
                                                         C313 var147 = R1_18;
                                                         var40[var78] = var147;
                                                         byte var79 = 4;
                                                         C313 var148 = R1_17_1;
                                                         var40[var79] = var148;
                                                         byte var80 = 5;
                                                         C313 var149 = R1_17;
                                                         var40[var80] = var149;
                                                         byte var81 = 6;
                                                         C313 var150 = R1_16_4;
                                                         var40[var81] = var150;
                                                         byte var82 = 7;
                                                         C313 var151 = R1_16_3;
                                                         var40[var82] = var151;
                                                         byte var83 = 8;
                                                         C313 var152 = R1_16_2;
                                                         var40[var83] = var152;
                                                         byte var84 = 9;
                                                         C313 var153 = R1_16_1;
                                                         var40[var84] = var153;
                                                         byte var85 = 10;
                                                         C313 var154 = R1_16;
                                                         var40[var85] = var154;
                                                         byte var86 = 11;
                                                         C313 var155 = R1_15_2;
                                                         var40[var86] = var155;
                                                         byte var87 = 12;
                                                         C313 var156 = R1_15_1;
                                                         var40[var87] = var156;
                                                         byte var88 = 13;
                                                         C313 var157 = R1_15;
                                                         var40[var88] = var157;
                                                         byte var89 = 14;
                                                         C313 var158 = R1_14_4;
                                                         var40[var89] = var158;
                                                         byte var90 = 15;
                                                         C313 var159 = R1_14_3;
                                                         var40[var90] = var159;
                                                         byte var91 = 16;
                                                         C313 var160 = R1_14_2;
                                                         var40[var91] = var160;
                                                         byte var92 = 17;
                                                         C313 var161 = R1_14_1;
                                                         var40[var92] = var161;
                                                         byte var93 = 18;
                                                         C313 var162 = R1_14;
                                                         var40[var93] = var162;
                                                         byte var94 = 19;
                                                         C313 var163 = R1_13_2;
                                                         var40[var94] = var163;
                                                         byte var95 = 20;
                                                         C313 var164 = R1_13_1;
                                                         var40[var95] = var164;
                                                         byte var96 = 21;
                                                         C313 var165 = R1_13;
                                                         var40[var96] = var165;
                                                         byte var97 = 22;
                                                         C313 var166 = R1_12_2;
                                                         var40[var97] = var166;
                                                         byte var98 = 23;
                                                         C313 var167 = R1_12_1;
                                                         var40[var98] = var167;
                                                         byte var99 = 24;
                                                         C313 var168 = R1_12;
                                                         var40[var99] = var168;
                                                         byte var100 = 25;
                                                         C313 var169 = R1_11_1;
                                                         var40[var100] = var169;
                                                         byte var101 = 26;
                                                         C313 var170 = R1_11;
                                                         var40[var101] = var170;
                                                         byte var102 = 27;
                                                         C313 var171 = R1_10;
                                                         var40[var102] = var171;
                                                         byte var103 = 28;
                                                         C313 var172 = R1_9_3;
                                                         var40[var103] = var172;
                                                         byte var104 = 29;
                                                         C313 var173 = R1_9_2;
                                                         var40[var104] = var173;
                                                         byte var105 = 30;
                                                         C313 var174 = R1_9_1;
                                                         var40[var105] = var174;
                                                         byte var106 = 31;
                                                         C313 var175 = R1_9;
                                                         var40[var106] = var175;
                                                         byte var107 = 32;
                                                         C313 var176 = R1_8;
                                                         var40[var107] = var176;
                                                         byte var108 = 33;
                                                         C313 var177 = R1_7_6;
                                                         var40[var108] = var177;
                                                         byte var109 = 34;
                                                         C313 var178 = R1_7;
                                                         var40[var109] = var178;
                                                         return;
                                                      }

                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -452327167) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != 228383152);

                                                      throw new RuntimeException("double");
                                                   }
                                                   break label332;
                                                }
                                             }
                                          }
                                       }
                                       break label331;
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -24953496) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (140593313 ^ var259)) {
                                       int var10000 = 948330279 ^ var259;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == -221715176
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (1768877499 ^ var259)) {
                                          var10000 = 1863078131 ^ var259;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -1196236366) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (777353919 ^ var259)) {
                                    int var288 = 1560182691 ^ var259;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == -299423053
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (1666529175 ^ var259)) {
                                       var288 = 1794782173 ^ var259;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == 1126493458
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (797130473 ^ var259)) {
                                          var288 = 634886852 ^ var259;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == -1604126471
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (1558174224 ^ var259)) {
                                             var288 = 1438746438 ^ var259;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == -1765607285
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (1415319742 ^ var259)) {
                                                var288 = 1816849074 ^ var259;
                                                throw new IOException();
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != 1573039194) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (1682624229 ^ var259)) {
                                 int var285 = 1135226749 ^ var259;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == -2052709766
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (1397303333 ^ var259)) {
                                    var285 = 1651671682 ^ var259;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == 1142915152
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (1332440271 ^ var259)) {
                                       var285 = 132004181 ^ var259;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -1434706943) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (1845888759 ^ var259)) {
                              int var282 = 94269635 ^ var259;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == 494027042 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (1920146117 ^ var259)) {
                                 var282 = 719969553 ^ var259;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == -54283789
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (1305268614 ^ var259)) {
                                    var282 = 898714370 ^ var259;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -374083078) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (941864464 ^ var259)) {
                           int var280 = 1935759229 ^ var259;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == 1076570640 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (1143152915 ^ var259)) {
                              var280 = 2027206697 ^ var259;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -1232126902) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (1942290948 ^ var259)) {
                        int var278 = 1477242877 ^ var259;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == 888874667 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (1559973697 ^ var259)) {
                           var278 = 2089345840 ^ var259;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -1369894086) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (1623771646 ^ var259)) {
                     int var275 = 1162625254 ^ var259;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == -1846377383 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (2052869932 ^ var259)) {
                        var275 = 1688024254 ^ var259;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == 1348430280 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (512419855 ^ var259)) {
                           var275 = 733505038 ^ var259;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -642513222) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (492464618 ^ var259)) {
                  int var272 = 627579722 ^ var259;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == 1010629041 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (1347384961 ^ var259)) {
                     var272 = 1963715149 ^ var259;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == -1132098600 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (421921904 ^ var259)) {
                        var272 = 510162428 ^ var259;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -1444655662) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (135820772 ^ var259)) {
               int var270 = 1095312936 ^ var259;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == -1925578847 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (787228792 ^ var259)) {
                  var270 = 1207721672 ^ var259;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) != -753520232) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (1596140026 ^ var259)) {
            int var265 = 1809299602 ^ var259;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == 902396017 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (1064368366 ^ var259)) {
               var265 = 305773745 ^ var259;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == 692289104 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (1683239023 ^ var259)) {
                  var265 = 1708535440 ^ var259;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == 682465715 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (816179111 ^ var259)) {
                     var265 = 1266113716 ^ var259;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == -1718333701 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var259) == (500604685 ^ var259)) {
                        var265 = 373791053 ^ var259;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }
      }
   }

   public static String ncakueksib(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m1792() {
      return new byte[]{
         7,
         55,
         125,
         99,
         119,
         115,
         111,
         9,
         71,
         47,
         1,
         107,
         90,
         38,
         24,
         75,
         74,
         23,
         117,
         71,
         8,
         34,
         70,
         53,
         87,
         33,
         19,
         84,
         111,
         84,
         64,
         56,
         47,
         124,
         90,
         65,
         31,
         20,
         16,
         126,
         11,
         22,
         35,
         92,
         32,
         88,
         125,
         79,
         79,
         19,
         41,
         84,
         83,
         104,
         84,
         30,
         19,
         50,
         108,
         63,
         49,
         57,
         107,
         118,
         91,
         16,
         102,
         116,
         76,
         123,
         24,
         40,
         68,
         39,
         60,
         100,
         9,
         105,
         109,
         108,
         27,
         121,
         17,
         71,
         103,
         100,
         119,
         114,
         70,
         121,
         49,
         91,
         8,
         97,
         81,
         55,
         12,
         115,
         46,
         18,
         42,
         66,
         87
      };
   }

   private static byte[] m1793() {
      return new byte[]{-56, -15, 79, 7, 64, 122, 93, 97, 116, 41, 48, 106, 104, 79, 47, 65};
   }

   private static byte[] m1794() {
      return new byte[]{-63, -1, 78, 3, 69, 116, 95, 103, 114, 38, 54, 109, 104, 75, 46, 74};
   }

   private static byte[] m1795() {
      return new byte[]{-56, -6, 76, 5, 66, 119, 92, 99, 119, 32, 48, 6, 107, 33};
   }

   private static byte[] m1796() {
      return new byte[]{-56, -15, 78, 3, 65, 123, 94, 111, 116, 35, 48, 13, 105, 37};
   }

   private static byte[] m1797() {
      return new byte[]{-56, -2, 69, 4, 66, 113, 88, 110, 114, 47, 55, 97, 111, 76, 43, 77};
   }

   private static byte[] m1798() {
      return new byte[]{-56, -2, 68, 4, 78, 112, 95, 111, 114, 46, 48, 111};
   }

   private static byte[] m1799() {
      return new byte[]{-54, -15, 72, 2, 66, 122, 90, 110, 112, 45, 56, 106, 105, 76, 32, 74};
   }

   private static byte[] m1800() {
      return new byte[]{-63, -2, 72, 2, 65, 115, 92, 110, 127, 40, 52, 108};
   }

   private static byte[] m1801() {
      return new byte[]{-56, -4, 79, 9, 65, 118, 92, 111, 115, 41, 53, 6, 98, 38};
   }

   private static byte[] m1802() {
      return new byte[]{-53, -7, 73, 1, 65, 123, 87, 103, 112, 42, 51, 106};
   }

   private static byte[] m1803() {
      return new byte[]{-63, -4, 79, 8, 67, 118, 89, 99, 118, 38, 53, 111};
   }

   private static byte[] m1804() {
      return new byte[]{-49, -2, 78, 0, 78, 123, 90, 98, 117, 32};
   }

   private static byte[] m1805() {
      return new byte[]{-52, -8, 68, 0, 66, 26, 90, 9, 114, 69, 49, 99, 107, 42, 46, 33, 123, 19};
   }

   private static byte[] m1806() {
      return new byte[]{-53, -7, 76, 1, 71, 119, 90, 97, 113, 40, 51, 110, 107, 73, 40, 76};
   }

   private static byte[] m1807() {
      return new byte[]{-63, -5, 78, 1, 67, 118, 91, 96, 127, 38, 50, 108, 106, 77, 44, 78};
   }

   private static byte[] m1808() {
      return new byte[]{-56, -5, 73, 4, 64, 115, 92, 101, 119, 39, 50, 0, 111, 35};
   }

   private static byte[] m1809() {
      return new byte[]{-56, -7, 78, 4, 67, 123, 90, 100, 119, 42, 48, 108, 105, 76, 44, 67};
   }

   private static byte[] m1810() {
      return new byte[]{-64, -4, 68, 9, 68, 117, 93, 103, 115, 39, 53, 97, 98, 74, 47, 75};
   }

   private static byte[] m1811() {
      return new byte[]{-56, -1, 79, 0, 64, 112, 93, 102, 113, 39, 48, 111};
   }

   private static byte[] m1812() {
      return new byte[]{-49, -4, 68, 7, 64, 114, 91, 103, 115, 40, 53, 97, 108, 78, 40, 78};
   }

   private static byte[] m1813() {
      return new byte[]{-52, -5, 78, 6, 66, 115, 88, 100, 114, 43, 50, 110, 109, 76, 41, 79};
   }

   private static byte[] m1814() {
      return new byte[]{-56, -4, 75, 0, 71, 122, 92, 103, 126, 46, 48, 106, 108, 72, 40, 65};
   }

   private static byte[] m1815() {
      return new byte[]{-56, -5, 72, 5, 71, 112, 91, 102, 118, 43, 48, 111, 111, 77, 40, 72};
   }

   private static byte[] m1816() {
      return new byte[]{-56, -4, 78, 1, 71, 113, 95, 97, 112, 38, 48, 110};
   }

   private static byte[] m1817() {
      return new byte[]{-53, -1, 73, 0, 71, 122, 90, 103, 119, 44, 54, 110, 107, 73, 32, 79};
   }

   private static byte[] m1818() {
      return new byte[]{-56, -3, 75, 2, 79, 119, 93, 101, 114, 47, 48, 104, 108, 74, 32, 74};
   }

   private static byte[] m1819() {
      return new byte[]{-63, -15, 73, 5, 71, 113, 91, 99, 113, 38, 56, 104};
   }

   private static byte[] m1820() {
      return new byte[]{-56, -4, 78, 8, 68, 117, 90, 111, 112, 43, 48, 107, 105, 64, 43, 79};
   }

   private static byte[] m1821() {
      return new byte[]{-56, -5, 73, 7, 66, 28, 95, 12, 115, 64, 48, 105, 110, 41};
   }

   private static byte[] m1822() {
      return new byte[]{-56, -3, 78, 1, 69, 123, 87, 99, 127, 45, 48, 107};
   }

   private static byte[] m1823() {
      return new byte[]{-56, -4, 72, 7, 66, 123, 89, 110, 112, 45, 48, 105, 111, 79, 45, 64};
   }

   private static byte[] m1824() {
      return new byte[]{-51, -4, 79, 7, 79, 114, 87, 110, 116, 42, 53, 107, 108, 65, 40, 65};
   }

   private static byte[] m1825() {
      return new byte[]{-56, -8, 72, 9, 78, 112, 88, 102, 116, 36};
   }

   private static byte[] m1826() {
      return new byte[]{-56, -8, 76, 6, 69, 114, 95, 111, 117, 32};
   }

   private static byte[] m1827() {
      return new byte[]{-56, -6, 74, 1, 68, 117, 94, 97, 117, 45, 48, 97};
   }

   private static int m1828(int var0, int var1) {
      return var0 ^ var1;
   }
}
