package a.core.util;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Timer;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C240 {
   private static final Minecraft f1396;
   private static final List<C240.Request> f1397;
   public static final int BASE = 0;
   public static final int MOVEMENT = 50;
   public static final int MODE_OWNED = 80;
   public static final int SAFETY = 100;
   private static int f1398;
   private transient int f1399;
   private static String f1400 = ByteBuffer.wrap(m1183()).asCharBuffer().toString();
   private static String[] f1401 = new String[18];

   private C240() {
      int var4 = 1214801119;
      super();
      m1184(var4, 2124777716);
      var4 = 919465003;
      this.f1399 = 1160042281 ^ f1398;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 3036202:
               break;
            case 170839902:
            case 997321758:
               return;
            case 507210475:
            default:
               throw new IOException();
         }
      }
   }

   public static void request(Object var0, float var1, int var2) {
      int var42;
      label212: {
         label211: {
            label231: {
               label221: {
                  var42 = 882255220;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1531892831) {
                     var42 = 2009827578;
                     if (Float.isNaN(var1)) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                              case 135933615:
                              case 1936334923:
                                 return;
                              case 418518139:
                              default:
                                 break label221;
                              case 705593742:
                           }
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1101248557) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1101248557) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1244384329);

                        throw new RuntimeException("double");
                     }

                     var42 = 481724667;
                     if (Float.isInfinite(var1)) {
                        return;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -441169960) {
                        break label231;
                     }

                     var42 = 1292561733;
                     if (var1 <= 0.0F) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1750559274) {
                           return;
                        }
                        break label211;
                     }

                     var42 = m1184(var42, 599657388);
                     int var10 = (byte)(1857349353 ^ var42);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1973892939) {
                        break label231;
                     }

                     var42 = 1616020056 ^ var42;

                     label207:
                     while (true) {
                        int var27 = f1397.size();
                        if (var10 >= var27) {
                           var42 = m1184(var42, 65284864);
                           List var18 = f1397;
                           C240.Request var28 = new C240.Request(var0, var1, var2);
                           var18.add(var28);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1746042248) {
                              var42 = 475872660 ^ var42;
                              m1181();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1963224792) {
                                 int var52 = 1748252932 ^ var42;
                                 return;
                              }
                              break label212;
                           }
                           break label211;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1999840648) {
                           break label212;
                        }

                        var42 = 616758788 ^ var42;
                        List var20 = f1397;
                        Object var23 = C240.Request.access$000((C240.Request)var20.get(var10));
                        if (var23 == var0) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1361368489) {
                              break label211;
                           }

                           var42 = 212436036 ^ var42;
                           List var24 = f1397;
                           C240.Request var32 = new C240.Request(var0, var1, var2);
                           var24.set(var10, var32);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 879294345) {
                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1196725479) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (785360127 ^ var42)) {
                                    int var47 = 2001650376 ^ var42;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 879294345
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1402484569 ^ var42)) {
                                       var47 = 772235931 ^ var42;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }

                           var42 = 1781354405 ^ var42;
                           m1181();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1694665378) {
                              int var46 = 1950105883 ^ var42;
                              return;
                           }
                           break label221;
                        }

                        label197:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                              case 27705754:
                                 var42 ^= 1454992809;
                              case 1232721419:
                                 break label197;
                              case 1324391446:
                              default:
                                 break label207;
                              case 2093557158:
                           }
                        }

                        var10 += 2090727197 ^ var42;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -454051613) {
                           break label211;
                        }

                        var42 = 297936401 ^ var42;

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42) != 65652822) {
                              throw null;
                           }

                           throw new RuntimeException();
                        } catch (RuntimeException var39) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                              case -1196725479:
                                 var42 = 476305051 ^ var42;
                                 break;
                              case 1795065963:
                                 var42 = 1177119477 ^ var42;
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1538645953) {
                              break label211;
                           }

                           var42 = 630251337 ^ var42;
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1531892831) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1714982328 ^ var42)) {
                        int var10000 = 2024194198 ^ var42;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -991919495 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (2091366429 ^ var42)) {
                           var10000 = 291127818 ^ var42;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1694665378) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (597358105 ^ var42));

               int var61 = 1539732325 ^ var42;
               throw new IllegalAccessException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1973892939) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1566043938 ^ var42)) {
                  int var59 = 1617304670 ^ var42;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -441169960 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (739858486 ^ var42)) {
                     var59 = 1532190253 ^ var42;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -454051613) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (819669004 ^ var42)) {
               int var53 = 418610951 ^ var42;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1361368489 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1239467845 ^ var42)) {
                  var53 = 1414651052 ^ var42;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1538645953 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (434605538 ^ var42)) {
                     var53 = 393567142 ^ var42;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1746042248 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (457095575 ^ var42)) {
                        var53 = 749551973 ^ var42;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1750559274 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1202705729 ^ var42)) {
                           var53 = 1025938833 ^ var42;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1795065963 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (2142606572 ^ var42)) {
                              var53 = 1080215368 ^ var42;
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
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -883271413) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (313972123 ^ var42)) {
            int var49 = 2036583809 ^ var42;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1999840648 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (777538322 ^ var42)) {
               var49 = 379203241 ^ var42;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1963224792 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (302671158 ^ var42)) {
                  var49 = 581101801 ^ var42;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   public static void release(Object var0) {
      int var20;
      label127: {
         var20 = 1875862829;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 2122000747) {
            var20 = 286672976;
            int var4 = f1397.size();
            byte var2 = 1;
            int var3 = var4 - var2;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -2001583488) {
               break label127;
            }

            var20 = 1112803189;

            while (true) {
               if (var3 < (1112803189 ^ var20)) {
                  var20 = 189207865 ^ var20;
                  m1181();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1217958498) {
                     int var28 = 775999284 ^ var20;
                     return;
                  }
                  break label127;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 312490922) {
                  break;
               }

               var20 ^= 2025975077;
               List var7 = f1397;
               Object var10 = C240.Request.access$000((C240.Request)var7.get(var3));
               if (var10 == var0) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -726707583) {
                     break;
                  }

                  var20 ^= 1668087154;
                  List var11 = f1397;
                  var11.remove(var3);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -808929006) {
                     break;
                  }

                  var20 ^= 1725133172;
               } else {
                  var20 = m1184(var20, 96439302);
               }

               var3 += -1059743319 ^ var20;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -111988047) {
                  break;
               }

               var20 = 1366285542 ^ var20;

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20) != 94861296) {
                     throw null;
                  }

                  throw new RuntimeException();
               } catch (RuntimeException var19) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var20)) {
                     case 1514568739:
                        var20 = m1184(var20, 1583114086);
                        break;
                     case 1915606403:
                        var20 = 1532039762 ^ var20;
                        break;
                     default:
                        throw new IllegalAccessException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1465563375) {
                     break;
                  }

                  var20 ^= 2000727959;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -808929006) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1244993821 ^ var20)) {
               int var10000 = 1426755528 ^ var20;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -111988047 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (329275373 ^ var20)) {
                  var10000 = 581101085 ^ var20;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 2122000747 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (170665270 ^ var20)) {
                     var10000 = 1803885651 ^ var20;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 312490922 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (838970874 ^ var20)) {
                        var10000 = 689631266 ^ var20;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1465563375 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (270493647 ^ var20)) {
                           var10000 = 1200218186 ^ var20;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -726707583 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (249801752 ^ var20)) {
                              var10000 = 1151284273 ^ var20;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1514568739 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (2090909737 ^ var20)) {
                                 var10000 = 1581916480 ^ var20;
                                 throw new IllegalAccessException();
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
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1915606403) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1765131252 ^ var20)) {
            int var29 = 1491033629 ^ var20;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1217958498 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (708449402 ^ var20)) {
               var29 = 282965968 ^ var20;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -2001583488 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1175140486 ^ var20)) {
                  var29 = 1380091237 ^ var20;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 983493571 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1128659525 ^ var20)) {
                     var29 = 1481673230 ^ var20;
                     throw new IOException("double");
                  }
               }
            }
         }
      }
   }

   public static void beginTick() {
      int var4 = 1167908487;
      f1397.clear();
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == 753333306) {
         var4 = 808867837;
         m1182(1.0F);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -2118991895) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 2064181906) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == (350454529 ^ var4)) {
            int var10000 = 862777484 ^ var4;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == 753333306 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == (1306107972 ^ var4)) {
               var10000 = 1511123507 ^ var4;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -2118991895 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == (1088759325 ^ var4)) {
                  var10000 = 1698387001 ^ var4;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public static void reset() {
      int var3 = 676479432;
      beginTick();
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 1116868161) {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 1116868161) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 1815746281
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != -168758373
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 1973340042
         );

         throw new IOException();
      }
   }

   private static void m1181() {
      int var22;
      label282: {
         label281: {
            label280: {
               label279: {
                  float var18;
                  label306: {
                     label277: {
                        label294: {
                           var22 = 1999139463;
                           C240.Request var2 = null;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1186753477) {
                              var22 = 1025926013;
                              Iterator var3 = f1397.iterator();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -382526487) {
                                 break label294;
                              }

                              var22 = 1229412379;

                              label274:
                              while (true) {
                                 if (var3.hasNext() == (1229412379 ^ var22)) {
                                    label240:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                                          case 123464130:
                                          default:
                                             break label277;
                                          case 234517491:
                                             var22 ^= 1755498528;
                                          case 1552447234:
                                             break label240;
                                          case 1738660432:
                                       }
                                    }

                                    if (var2 == null) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 254575065) {
                                          break label281;
                                       }

                                       var22 ^= 1300406517;
                                       var18 = 1.0F;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1664714355) {
                                          break label277;
                                       }

                                       label216:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                                             case 34046696:
                                                var22 ^= 653454129;
                                                break label216;
                                             case 101556406:
                                             default:
                                                break label294;
                                             case 147419580:
                                                break;
                                             case 1268629486:
                                                break label216;
                                          }
                                       }

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22) != 8523947) {
                                             throw null;
                                          }

                                          throw new IllegalAccessException();
                                       } catch (IllegalAccessException var23) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var22)) {
                                             case -1515153055:
                                                var22 ^= 768877551;
                                                break;
                                             case 1420746746:
                                                var22 ^= 1408756540;
                                                break;
                                             default:
                                                throw new RuntimeException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -888044008) {
                                          break label280;
                                       }

                                       var22 = m1184(var22, 1678697247);
                                       break label306;
                                    }

                                    label232:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                                          case 28108439:
                                             var22 ^= 33853394;
                                             break label232;
                                          case 313732660:
                                             break;
                                          case 1220110566:
                                          default:
                                             break label274;
                                          case 1892828339:
                                             break label232;
                                       }
                                    }

                                    var18 = C240.Request.access$300(var2);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 520683337) {
                                       break label279;
                                    }

                                    var22 ^= 1586351157;
                                    break label306;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1245364442) {
                                    break;
                                 }

                                 var22 ^= 18726685;
                                 C240.Request var4 = (C240.Request)var3.next();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1121400882) {
                                    break label279;
                                 }

                                 label288: {
                                    var22 ^= 1711720956;
                                    if (var2 != null) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1927378897) {
                                          break;
                                       }

                                       var22 ^= 32795155;
                                       int var14 = C240.Request.access$200(var4);
                                       int var19 = C240.Request.access$200(var2);
                                       if (var14 <= var19) {
                                          var22 = m1184(var22, 1296446988);
                                          break label288;
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 2101487433) {
                                          break label282;
                                       }

                                       var22 ^= 1690517191;
                                    } else {
                                       label267:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                                             case 164803928:
                                                var22 ^= 1698125012;
                                             case 324468222:
                                                break label267;
                                             case 994688112:
                                             default:
                                                break label281;
                                             case 1014765253:
                                          }
                                       }
                                    }

                                    var2 = var4;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1532744050) {
                                       break label280;
                                    }

                                    var22 ^= 696584395;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 393451307) {
                                    break label281;
                                 }

                                 label202:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                                       case 263036021:
                                          var22 ^= 333594827;
                                          break label202;
                                       case 415383296:
                                          break;
                                       case 998875073:
                                       default:
                                          break label279;
                                       case 1973593949:
                                          break label202;
                                    }
                                 }

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22) != 185061429) {
                                       throw null;
                                    }

                                    throw new RuntimeException();
                                 } catch (RuntimeException var24) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var22)) {
                                       case -2006871693:
                                          var22 = m1184(var22, 1147683985);
                                          break;
                                       case -567635222:
                                          var22 ^= 1856054498;
                                          break;
                                       default:
                                          throw new RuntimeException("Error in hash");
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1423723015) {
                                       break;
                                    }

                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                                          case 124949366:
                                             var22 ^= 2082680484;
                                             continue label274;
                                          case 874529214:
                                          default:
                                             break label282;
                                          case 1420988534:
                                             break;
                                          case 1580079060:
                                             continue label274;
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1423723015) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (2007006236 ^ var22)) {
                                 int var25 = 2016044504 ^ var22;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1245364442 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (238467930 ^ var22)) {
                                    var25 = 708945826 ^ var22;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -567635222
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1415518728 ^ var22)) {
                                       var25 = 847290011 ^ var22;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1186753477
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1414252110 ^ var22)) {
                                          var25 = 1923825423 ^ var22;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1927378897
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1479258940 ^ var22)) {
                                             var25 = 51537742 ^ var22;
                                             throw new IllegalAccessException();
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1420746746) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (59473415 ^ var22)) {
                              int var42 = 2127066984 ^ var22;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -382526487 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1149921404 ^ var22)) {
                                 var42 = 1160697266 ^ var22;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1664714355) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (1245938244 ^ var22));

                     int var41 = 1395792928 ^ var22;
                     throw new IOException("double");
                  }

                  m1182(var18);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -345596189) {
                     int var33 = 227520772 ^ var22;
                     return;
                  }
                  break label280;
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 520683337) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (910582082 ^ var22)) {
                     int var30 = 1107446806 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1515153055 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (512542030 ^ var22)) {
                        var30 = 744294307 ^ var22;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1121400882 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (732649781 ^ var22)) {
                           var30 = 2076300670 ^ var22;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -2006871693) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1664741443 ^ var22)) {
                  int var34 = 1767416253 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -2028267837 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (673001577 ^ var22)) {
                     var34 = 1891329671 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -345596189 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1022655158 ^ var22)) {
                        var34 = 1150013423 ^ var22;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -888044008 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (2019920843 ^ var22)) {
                           var34 = 919182713 ^ var22;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1532744050 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (626606591 ^ var22)) {
                              var34 = 677473644 ^ var22;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 254575065) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (470962135 ^ var22)) {
               int var39 = 1059758550 ^ var22;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 393451307 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1924583538 ^ var22)) {
                  var39 = 1695479350 ^ var22;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 2101487433) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (1962314411 ^ var22));

      int var10000 = 780091356 ^ var22;
      throw new RuntimeException("double");
   }

   private static void m1182(float var0) {
      int var8 = 1993233103;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1234004357) {
         var8 = 807342374;
         if (f1396.timer == null) {
            m1184(var8, 997839989);
            return;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -2131195599) {
            var8 = 819220068;
            Timer var5 = f1396.timer;
            var5.timerSpeed = var0;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -2036174047) {
               return;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1234004357) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (33743517 ^ var8)) {
            int var10000 = 70606487 ^ var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -2036174047 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (971449608 ^ var8)) {
               var10000 = 1113807050 ^ var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -2131195599 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1861247165 ^ var8)) {
                  var10000 = 1946909593 ^ var8;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1530276504 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1030876579 ^ var8)) {
                     var10000 = 1227529211 ^ var8;
                     throw new IOException();
                  }
               }
            }
         }
      }
   }

   static {
      f1401[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1401[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1401[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1401[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1401[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1401[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1401[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1401[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1401[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1401[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1401[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1401[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1401[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1401[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1401[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1401[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1401[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1401[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var7 = 2023407976;
      int var4 = new Random(2294183824177021413L).nextInt();
      f1398 = 462088041 ^ var4;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -992605373) {
         var7 = 1048149720;
         f1396 = Minecraft.getMinecraft();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -204736831) {
            ArrayList var1 = new ArrayList();
            f1397 = var1;
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -992605373) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1102367286 ^ var7)) {
            int var10000 = 238067718 ^ var7;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -204736831 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1535818481 ^ var7)) {
               var10000 = 1716130238 ^ var7;
               throw new RuntimeException();
            }
         }
      }
   }

   public static String neulorbnwc(byte[] var0, int var1) {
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
      String var29 = f1400;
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

   private static byte[] m1183() {
      return new byte[0];
   }

   private static int m1184(int var0, int var1) {
      return var0 ^ var1;
   }

   private static final class Request {
      private final Object f2408;
      private final float f2409;
      private final int f2410;
      private static int f2411;
      private transient int f2412;
      private static String f2413 = ByteBuffer.wrap(m2422()).asCharBuffer().toString();
      private static String[] f2414 = new String[15];

      private Request(Object var1, float var2, int var3) {
         int var13 = 882854996;
         super();
         m2423(var13, 597621345);
         var13 = 385988149;
         this.f2412 = 1373578042 ^ f2411;

         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
               case 210978311:
                  var13 = 1756402551;
               case 1106905789:
                  var13 = 1787336370 ^ var13;
                  this.f2408 = var1;
                  var13 = 1979966279 ^ var13;
                  this.f2409 = var2;
                  var13 = 1246392991 ^ var13;
                  this.f2410 = var3;
                  int var10000 = 1681165491 ^ var13;
                  return;
               case 1312475803:
                  break;
               case 1342136873:
               default:
                  throw new IllegalAccessException();
            }
         }
      }

      static {
         f2414[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
         f2414[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
         f2414[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
         f2414[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
         f2414[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
         f2414[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
         f2414[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
         f2414[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
         f2414[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
         f2414[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
         f2414[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
         f2414[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
         f2414[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
         f2414[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
         f2414[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
         int var3 = new Random(8839257245878878020L).nextInt();
         f2411 = -1486384774 ^ var3;
      }

      public static String azzvzxgxvm(byte[] var0, int var1) {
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
         String var29 = f2413;
         int var84 = var10 + var9;
         String var30 = var29.substring(var10, var84);
         Charset var64 = StandardCharsets.UTF_16BE;
         byte[] var11 = var30.getBytes(var64);
         int var12 = 0;

         while (true) {
            int var66 = var11.length;
            if (var12 >= var66) {
               Charset var91 = StandardCharsets.UTF_16BE;
               return new String(var11, var91);
            }

            byte var85 = var11[var12];
            int var93 = var8.length;
            int var92 = var12 % var93;
            byte var90 = var8[var92];
            byte var87 = (byte)(var85 ^ var90);
            var11[var12] = var87;
            var12++;
         }
      }

      private static byte[] m2422() {
         return new byte[0];
      }

      private static int m2423(int var0, int var1) {
         return var1 ^ var0;
      }
   }
}
