package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MovingObjectPosition;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C443 {
   private static final ThreadLocal<Boolean> f2750;
   private static int f2751;
   private transient int f2752;
   private static String[] f2753 = new String[15];

   private C443() {
      int var4 = 1129728791;
      super();
      m2764(var4, 918661888);
      var4 = 1972887575;
      this.f2752 = 2062207928 ^ f2751;
      var4 = m2764(var4, 276689100);
      int var10000 = 145996420 ^ var4;
   }

   public static boolean runClick(MovingObjectPosition var0, Runnable var1) {
      int var27;
      label208: {
         label179: {
            label178: {
               var27 = 1097053589;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 186494122) {
                  var27 = 1974477751;
                  String var3 = stghfsfxfq(m2762(), m2761(), var27);
                  Objects.requireNonNull(var1, var3);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1384047173) {
                     break label178;
                  }

                  var27 = 411402093;
                  if (m2760()) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1003750552) {
                        var27 = 1217910971;
                        var1.run();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1153353178) {
                           return true;
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1153353178) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1095546740);

                        throw new RuntimeException("double");
                     }
                     break label178;
                  }

                  var27 = 1118558406;
                  boolean var4 = false;
                  C309 var8 = new C309(var4);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 358532658) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 358532658) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 957767713);

                     throw new IOException("double");
                  }

                  var27 = 1635139197;
                  C383 var10 = C359.INSTANCE.getEventProtocol();
                  var10.handleEvent(var8);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 196211691) {
                     var27 = 1729923084;
                     if (var8.isCancelled()) {
                        var27 = 1293350373;
                        break label179;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 954482787) {
                        var27 = 2064004229;
                        C232 var14 = C232.click(var0);
                        if (!m2759(var14, var1)) {
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27)) {
                                 case 240942791:
                                    var27 = 1293350373;
                                    break label179;
                                 case 679065041:
                                 default:
                                    break label208;
                                 case 837683129:
                                    break;
                                 case 985964147:
                                    break label179;
                              }
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -667835349) {
                           break label208;
                        }

                        var27 = 517352123;
                        byte var16 = 1;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -156150312) {
                           var27 = 108927642;

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27) != 102121102) {
                                 throw null;
                              }

                              throw new IOException();
                           } catch (IOException var24) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var27)) {
                                 case -837386789:
                                    var27 = m2764(var27, 1616871585);
                                    break;
                                 case 871421136:
                                    var27 = 429739802;
                                    break;
                                 default:
                                    throw new IllegalAccessException("Error in hash");
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -857048880) {
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27)) {
                                    case 27316447:
                                       int var37 = 1786753913 ^ var27;
                                       return (boolean)var16;
                                    case 110585184:
                                       break;
                                    case 437426213:
                                    default:
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -837386789) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != (28628483 ^ var27));

                                       int var36 = 1353830582 ^ var27;
                                       throw new IOException("double");
                                    case 1037290426:
                                       return (boolean)var16;
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 871421136) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1197761518 ^ var27)) {
                     int var10000 = 50356519 ^ var27;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 186494122 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1550272104 ^ var27)) {
                        var10000 = 323643079 ^ var27;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 954482787 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1645146855 ^ var27)) {
                           var10000 = 1470703476 ^ var27;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -857048880 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (622704159 ^ var27)) {
                              var10000 = 712542512 ^ var27;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -156150312 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1970742749 ^ var27)) {
                                 var10000 = 216118680 ^ var27;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1114360026 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (787910111 ^ var27)) {
                                    var10000 = 1856392962 ^ var27;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 196211691
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (249595746 ^ var27)) {
                                       var10000 = 123854748 ^ var27;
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

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1384047173) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1064916526 ^ var27)) {
                  int var40 = 321440980 ^ var27;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1003750552 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1598757782 ^ var27)) {
                     var40 = 1393365724 ^ var27;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1625824485 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (858707613 ^ var27)) {
                        var40 = 681538532 ^ var27;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }

         byte var43 = (byte)(1293350373 ^ var27);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1756868394) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1756868394) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != (1193741969 ^ var27));

            int var39 = 58469813 ^ var27;
            throw new IllegalAccessException("double");
         }

         int var38 = 1056180614 ^ var27;
         return (boolean)var43;
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -667835349) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1332010610);

      throw new IOException("double");
   }

   public static boolean runAttack(Entity var0, Runnable var1) {
      int var14;
      label61: {
         var14 = 95093399;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 760747192) {
            var14 = 169874189;
            String var3 = stghfsfxfq(m2763(), m2761(), var14);
            Objects.requireNonNull(var1, var3);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1358993512) {
               break label61;
            }

            var14 = 1100370654;
            if (!m2760()) {
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14)) {
                     case 252903704:
                     case 435789450:
                        C232 var9 = C232.direct(var0);
                        return m2759(var9, var1);
                     case 1620099813:
                     default:
                        break label61;
                     case 1961688836:
                  }
               }
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 213030642) {
               var14 = 1946558386;
               var1.run();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1607402093) {
                  return true;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 213030642) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1844834442 ^ var14)) {
               int var10000 = 311187945 ^ var14;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1607402093 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1993312388 ^ var14)) {
                  var10000 = 566474816 ^ var14;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 760747192 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1892444406 ^ var14)) {
                     var10000 = 13917689 ^ var14;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1577771824 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (417165584 ^ var14)) {
                        var10000 = 858454776 ^ var14;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 2004078513 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (892950577 ^ var14)) {
                           var10000 = 1420059068 ^ var14;
                           throw new IOException();
                        }
                     }
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1358993512) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != (1159859187 ^ var14));

      int var19 = 924783062 ^ var14;
      throw new RuntimeException("double");
   }

   private static boolean m2759(C232 var0, Runnable var1) {
      int var41;
      label236: {
         label235: {
            label234: {
               label243: {
                  var41 = 1036375726;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -298928783) {
                     var41 = 528733438;
                     C383 var7 = C359.INSTANCE.getEventProtocol();
                     var7.handleEvent(var0);
                     label219:
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -65099792) {
                        var41 = 1766745436;
                        if (var0.isCancelled()) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == 1249061603) {
                              return false;
                           }
                           break label236;
                        }

                        var41 = m2764(var41, 1568538489);
                        if (var0.getTargetEntity() instanceof EntityLivingBase != (875797029 ^ var41)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -1583558359) {
                              break label234;
                           }

                           var41 = 2013024761 ^ var41;
                           EntityLivingBase var35 = (EntityLivingBase)var0.getTargetEntity();
                           C286 var14 = new C286(var35);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 511598306) {
                              break label235;
                           }

                           var41 ^= 1146914250;
                           C383 var16 = C359.INSTANCE.getEventProtocol();
                           var16.handleEvent(var14);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 1016754352) {
                              break label235;
                           }

                           var41 = 670711566 ^ var41;
                           if (var14.isCancelled() != (543781144 ^ var41)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == 55281857) {
                                 var41 = 482755186 ^ var41;
                                 return (boolean)((byte)(1018114922 ^ var41));
                              }
                              break label234;
                           }

                           label228:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var41)) {
                                 case 248277879:
                                    var41 ^= 1516934063;
                                 case 1184343860:
                                    break label228;
                                 case 1806375030:
                                    break;
                                 case 1890176766:
                                 default:
                                    break label219;
                              }
                           }
                        } else {
                           label217:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var41)) {
                                 case 86232724:
                                    var41 ^= 1311799442;
                                    break label217;
                                 case 763868935:
                                 default:
                                    break label243;
                                 case 1220708351:
                                    break label217;
                                 case 1856667440:
                              }
                           }
                        }

                        ThreadLocal var20 = f2750;
                        Boolean var32 = Boolean.valueOf((boolean)((byte)(2047074998 ^ var41)));
                        var20.set(var32);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -803269189) {
                           var41 = 1668418316 ^ var41;

                           label198: {
                              try {
                                 var1.run();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -879800872) {
                                    break label198;
                                 }
                              } catch (Throwable var40) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var41)) {
                                    case -879800872:
                                       var41 = 1240671919 ^ var41;
                                       f2750.remove();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -2078902110) {
                                          int var57 = 521639847 ^ var41;
                                          throw var40;
                                       }

                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -2078902110) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != (1626989503 ^ var41));

                                       int var56 = 1916666726 ^ var41;
                                       throw new IllegalAccessException("double");
                                    default:
                                       throw new IOException("Error in hash");
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -445015215) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (1657564571 ^ var41)) {
                                    int var58 = 1104256780 ^ var41;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -879800872
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (415587828 ^ var41)) {
                                       var58 = 1393507537 ^ var41;
                                       throw new IllegalAccessException("double");
                                    }
                                 }
                              }
                           }

                           var41 = 1570853792 ^ var41;
                           f2750.remove();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 646303962) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 646303962) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != (107099031 ^ var41));

                              int var66 = 894511562 ^ var41;
                              throw new IllegalAccessException("double");
                           }

                           var41 = 894109156 ^ var41;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -1931608069) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -1931608069) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != (37295910 ^ var41));

                              int var65 = 1328322485 ^ var41;
                              throw new RuntimeException("double");
                           }

                           var41 = m2764(var41, 1274362853);

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var41) != 20325788) {
                                 throw null;
                              }

                              throw new RuntimeException();
                           } catch (RuntimeException var39) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var41)) {
                                 case -747364143:
                                    var41 = 548460046 ^ var41;
                                    break;
                                 case 308551931:
                                    var41 = 2022888971 ^ var41;
                                    break;
                                 default:
                                    throw new IOException("Error in hash");
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -688746336) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -688746336) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != (1050350450 ^ var41));

                                 int var64 = 1097466217 ^ var41;
                                 throw new RuntimeException("double");
                              }
                           }

                           var41 = m2764(var41, 2078169697);
                           var0.setPost();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 134235051) {
                              break label236;
                           }

                           var41 = 337444978 ^ var41;
                           C383 var25 = C359.INSTANCE.getEventProtocol();
                           var25.handleEvent(var0);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -1461174213) {
                              var41 = 1112945981 ^ var41;
                              return (boolean)((byte)(927677755 ^ var41));
                           }
                           break label234;
                        }
                        break label243;
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -65099792) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (1981311381 ^ var41)) {
                        int var10000 = 1997858030 ^ var41;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -298928783 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (1924464950 ^ var41)) {
                           var10000 = 1987045322 ^ var41;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -803269189) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (1086360686 ^ var41)) {
                     int var54 = 258953203 ^ var41;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == 308551931 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (825920719 ^ var41)) {
                        var54 = 374215937 ^ var41;
                        throw new IOException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -1461174213) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (620896047 ^ var41)) {
                  int var60 = 785127225 ^ var41;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -1721591614 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (686480157 ^ var41)) {
                     var60 = 739787882 ^ var41;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -1583558359 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (230271158 ^ var41)) {
                        var60 = 894911188 ^ var41;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == 55281857 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (160861477 ^ var41)) {
                           var60 = 1346008838 ^ var41;
                           throw new IOException();
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 511598306) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (640641381 ^ var41)) {
               int var52 = 1957092211 ^ var41;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == 1016754352 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (1632364893 ^ var41)) {
                  var52 = 1788901153 ^ var41;
                  throw new IOException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 134235051) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (1231066791 ^ var41)) {
            int var67 = 2062556648 ^ var41;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == 1249061603 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (1035533140 ^ var41)) {
               var67 = 934604256 ^ var41;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   private static boolean m2760() {
      Boolean var0 = Boolean.TRUE;
      Object var3 = f2750.get();
      return var0.equals(var3);
   }

   static {
      f2753[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
      f2753[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
      f2753[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
      f2753[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
      f2753[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
      f2753[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
      f2753[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
      f2753[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
      f2753[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
      f2753[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
      f2753[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
      f2753[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
      f2753[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
      f2753[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
      f2753[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
      int var6 = 341364920;
      int var3 = new Random(-7030405657772722164L).nextInt();
      f2751 = 1586632325 ^ var3;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1564047936) {
         ThreadLocal var0 = new ThreadLocal();
         f2750 = var0;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1968226600) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 878652113
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1564047936
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 522377831
         );

         throw new IOException();
      }
   }

   public static String stghfsfxfq(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m2761() {
      return new byte[]{
         111,
         98,
         38,
         94,
         23,
         105,
         79,
         8,
         1,
         38,
         119,
         93,
         63,
         25,
         33,
         86,
         120,
         94,
         116,
         30,
         34,
         81,
         37,
         5,
         80,
         123,
         126,
         91,
         2,
         25,
         50,
         95,
         77,
         40,
         10,
         87,
         46,
         32,
         110,
         35,
         115,
         105,
         3,
         36,
         43,
         27,
         17,
         3,
         86,
         52,
         60,
         58,
         30,
         72,
         65,
         45,
         121,
         84,
         112,
         62,
         90,
         64,
         123,
         106,
         110,
         111,
         12,
         100,
         51,
         83,
         56,
         124,
         7,
         74,
         114,
         91,
         16,
         121,
         127,
         12,
         103,
         35,
         5,
         54,
         120,
         44,
         84,
         102,
         23,
         57,
         5,
         127,
         39,
         107,
         81,
         78,
         99,
         117,
         79,
         33,
         23,
         98,
         115,
         33,
         7
      };
   }

   private static byte[] m2762() {
      return new byte[]{-96, -92, 17, 11, 35, 61, 120, 75, 52, 126, 70, 11, 8, 67};
   }

   private static byte[] m2763() {
      return new byte[]{-96, -85, 31, 7, 32, 62, 126, 68, 56, 126, 65, 11, 7, 64};
   }

   private static int m2764(int var0, int var1) {
      return var0 ^ var1;
   }
}
