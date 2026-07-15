package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C436 {
   private static final C106.CharMatcher f2709;
   private static final C106.CharMatcher f2710;
   public static final C436 INSTANCE;
   private static final C106.NoneMatcher f2711;
   private static final C106.CharSetMatcher f2712;
   private static final C106.CharMatcher f2713;
   private static final C106.CharMatcher f2714;
   private static final C106.CharSetMatcher f2715;
   private static final C106.CharMatcher f2716;
   private static final C106.TrimMatcher f2717;
   private static int f2718;
   private transient int f2719;
   private static byte[] f2720 = m2733();
   private static String[] f2721 = new String[15];

   private C436() {
      int var4 = 73096655;
      super();
      m2736(var4, 348552667);
      var4 = 278732820;
      this.f2719 = 428228556 ^ f2718;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 3178171:
               var4 = 856053191;
            case 1204564114:
               int var10000 = 617966191 ^ var4;
               return;
            case 1687629898:
            default:
               throw new RuntimeException();
            case 2077196220:
         }
      }
   }

   public C275 andMatcher(C275... var1) {
      int var16 = 112658664;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 901269312) {
         var16 = 1847108430;
         int var5 = ArrayUtils.getLength(var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 1891965555) {
            var16 = 1443660344;
            if (var5 == 0) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1335619134) {
                  return f2711;
               }
            } else {
               var16 = 1455747833;
               byte var3 = 1;
               if (var5 == var3) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1238919222) {
                     byte var13 = 0;
                     return var1[var13];
                  }
               } else {
                  label58:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var16)) {
                        case 136167430:
                        case 1189806224:
                           return new C106.AndStringMatcher(var1);
                        case 323417116:
                        default:
                           break label58;
                        case 1286078892:
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1891965555) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (449748685 ^ var16)) {
               int var10000 = 2080263125 ^ var16;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1238919222 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1971726045 ^ var16)) {
                  var10000 = 1078888542 ^ var16;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1335619134 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1066836683 ^ var16)) {
                     var10000 = 2121962433 ^ var16;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -1221986702) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1802651960
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 193758378
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1264537783
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 901269312
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1863408861
         );

         throw new IOException("double");
      }
   }

   public C275 charMatcher(char var1) {
      int var6 = 443939488;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -743451392) {
         return new C106.CharMatcher(var1);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -743451392) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 389022476
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -495707335
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1695467305
         );

         throw new IllegalAccessException();
      }
   }

   public C275 charSetMatcher(char... var1) {
      int var17 = 1675410329;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 518380747) {
         var17 = 436171398;
         int var6 = ArrayUtils.getLength(var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -805596112) {
            var17 = 1595115874;
            if (var6 == 0) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -123974894) {
                  return f2711;
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -123974894) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1224482677);

               throw new IllegalAccessException("double");
            }

            var17 = m2736(var17, 690400029);
            byte var3 = (byte)(1983193726 ^ var17);
            if (var6 != var3) {
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                     case 84313315:
                        int var24 = 1702757056 ^ var17;
                     case 2000132217:
                        return new C106.CharSetMatcher(var1);
                     case 1104734085:
                     default:
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1405359899) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != (1057937706 ^ var17));

                        int var23 = 1892485447 ^ var17;
                        throw new IOException("double");
                     case 1647889430:
                  }
               }
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1314319365) {
               var17 = 1406069391 ^ var17;
               byte var5 = (byte)(637257968 ^ var17);
               char var13 = var1[var5];
               return new C106.CharMatcher(var13);
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1314319365) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (589982005 ^ var17)) {
            int var10000 = 1775185338 ^ var17;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 518380747 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1565957671 ^ var17)) {
               var10000 = 30397072 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1705441800 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1707745067 ^ var17)) {
                  var10000 = 1876913748 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -805596112 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1764800383 ^ var17)) {
                     var10000 = 185273731 ^ var17;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   public C275 charSetMatcher(String var1) {
      int var18 = 382649296;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1233772928) {
         var18 = 2141554116;
         int var6 = StringUtils.length(var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -47436253) {
            var18 = 1439569158;
            if (var6 == 0) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1368348622) {
                  return f2711;
               }
            } else {
               var18 = 183617111;
               byte var3 = 1;
               if (var6 != var3) {
                  char[] var15 = var1.toCharArray();
                  return new C106.CharSetMatcher(var15);
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 1468936888) {
                  byte var5 = 0;
                  char var13 = var1.charAt(var5);
                  return new C106.CharMatcher(var13);
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1368348622) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1560344551 ^ var18)) {
               int var10000 = 678355758 ^ var18;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -47436253 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1812700741 ^ var18)) {
                  var10000 = 684629139 ^ var18;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1163905343 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1506872096 ^ var18)) {
                     var10000 = 627166692 ^ var18;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 1468936888 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1064961439 ^ var18)) {
                        var10000 = 1585099965 ^ var18;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1233772928) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 971038475
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1543696210
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 2034820610
         );

         throw new IllegalAccessException("double");
      }
   }

   public C275 commaMatcher() {
      int var4 = 907215661;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -1332209303) {
         return f2709;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1332209303) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 12595045
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 656727819
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1379255567
         );

         throw new IllegalAccessException();
      }
   }

   public C275 doubleQuoteMatcher() {
      int var4 = 1828478184;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == 1742923587) {
         return f2710;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1017554479) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1567273012
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1742923587
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1708667294
         );

         throw new RuntimeException();
      }
   }

   public C275 noneMatcher() {
      int var4 = 480604806;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -450128848) {
         return f2711;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -450128848) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1933363350
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1338288792
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1172684389
         );

         throw new RuntimeException();
      }
   }

   public C275 quoteMatcher() {
      int var4 = 1863811447;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == 2025589691) {
         return f2712;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 809052946) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 785472985
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 2025589691
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1137294253
         );

         throw new RuntimeException();
      }
   }

   public C275 singleQuoteMatcher() {
      int var4 = 1477708168;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -1063236542) {
         return f2713;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1212087349) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1441474359
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1063236542
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1053030602
         );

         throw new IllegalAccessException();
      }
   }

   public C275 spaceMatcher() {
      int var4 = 130704245;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == 1045633960) {
         return f2714;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1387636705) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1250177595
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1045633960
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 276193530
         );

         throw new IOException();
      }
   }

   public C275 splitMatcher() {
      int var4 = 1282780190;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == 1672306930) {
         return f2715;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1680972296) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 841223119
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1672306930
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1200195597
         );

         throw new RuntimeException();
      }
   }

   public C275 stringMatcher(char... var1) {
      int var19;
      label164: {
         label152: {
            label151: {
               var19 = 1568358062;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -338037390) {
                  var19 = 829986186;
                  int var6 = ArrayUtils.getLength(var1);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1950045103) {
                     break label151;
                  }

                  var19 = 819766429;
                  if (var6 == 0) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -2031803159) {
                        var19 = 1871881816;
                        C106.NoneMatcher var35 = f2711;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 2090152643) {
                           var19 = m2736(var19, 393242380);

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19) != 171388528) {
                                 throw null;
                              }

                              throw new RuntimeException();
                           } catch (RuntimeException var16) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var19)) {
                                 case -954856797:
                                    var19 = m2736(var19, 1011697645);
                                    break;
                                 case -310201022:
                                    var19 = 421515281 ^ var19;
                                    break;
                                 default:
                                    throw new IOException("Error in hash");
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 628897226) {
                              m2736(var19, 595011455);
                              return var35;
                           }
                        }
                     }
                     break label164;
                  }

                  var19 = 894296988;
                  byte var3 = 1;
                  if (var6 == var3) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1435558687) {
                        break label152;
                     }

                     var19 = 1872856095;
                     byte var5 = 0;
                     char var11 = var1[var5];
                     C106.CharMatcher var34 = new C106.CharMatcher(var11);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 2097946875) {
                        var19 = m2736(var19, 2119216682);

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19) != 46354487) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var17) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var19)) {
                              case -1886826072:
                                 var19 = 2002535688 ^ var19;
                                 break;
                              case 1614404296:
                                 var19 = 1789547620 ^ var19;
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 896236011) {
                           break label164;
                        }

                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19)) {
                              case 116416811:
                                 int var25 = 24497915 ^ var19;
                                 return var34;
                              case 845856384:
                              default:
                                 break label152;
                              case 1368522524:
                                 break;
                              case 2026728422:
                                 return var34;
                           }
                        }
                     }
                     break label151;
                  }

                  var19 = m2736(var19, 1993968689);
                  C106.CharArrayMatcher var9 = new C106.CharArrayMatcher(var1);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 480476522) {
                     int var24 = 609013355 ^ var19;
                     return var9;
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1886826072) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1757346030 ^ var19)) {
                     int var10000 = 1755187822 ^ var19;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 480476522 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1085918680 ^ var19)) {
                        var10000 = 1676566485 ^ var19;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -338037390 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1688347927 ^ var19)) {
                           var10000 = 1824404415 ^ var19;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1950045103) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1757388689 ^ var19)) {
                  int var32 = 1269769324 ^ var19;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 2097946875 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (116642781 ^ var19)) {
                     var32 = 1832341533 ^ var19;
                     throw new IOException("double");
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1435558687) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != (804203947 ^ var19));

         int var26 = 1780335505 ^ var19;
         throw new IOException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 896236011) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (871714487 ^ var19)) {
            int var27 = 936441486 ^ var19;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 628897226 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1500158761 ^ var19)) {
               var27 = 1110296816 ^ var19;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -954856797 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (586837916 ^ var19)) {
                  var27 = 702444196 ^ var19;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 2090152643 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (820291943 ^ var19)) {
                     var27 = 1863403219 ^ var19;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -2031803159 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (97609320 ^ var19)) {
                        var27 = 890120697 ^ var19;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      }
   }

   public C275 stringMatcher(String var1) {
      int var10 = 641138853;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 834143529) {
         var10 = 1796798733;
         if (!StringUtils.isEmpty(var1)) {
            var10 = 709374678;
            char[] var7 = var1.toCharArray();
            C275 var17 = this.stringMatcher(var7);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1380030129) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1380030129) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 396561756);

               throw new IOException("double");
            }

            return var17;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1489487979) {
            var10 = 1867916122;
            C106.NoneMatcher var6 = f2711;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 2058427091) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 2058427091) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1403778640);

               throw new IllegalAccessException("double");
            }

            label85:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                  case 129403688:
                     var10 = 1910609498;
                  case 1211035:
                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10) != 212165295) {
                           throw null;
                        }

                        throw new IllegalAccessException();
                     } catch (IllegalAccessException var11) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var10)) {
                           case -1894993197:
                              var10 = m2736(var10, 1299607228);
                              break;
                           case 1826382843:
                              var10 ^= 1359770777;
                              break;
                           default:
                              throw new IllegalAccessException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -457193679) {
                        m2736(var10, 886470113);
                        return var6;
                     }
                  case 256815446:
                  default:
                     break label85;
                  case 730772661:
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -457193679) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != (1187880844 ^ var10));

            int var16 = 185510902 ^ var10;
            throw new IllegalAccessException("double");
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 834143529) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (794535456 ^ var10)) {
            int var10000 = 1774878121 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1894993197 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1823730931 ^ var10)) {
               var10000 = 2134863681 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1489487979 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1061213395 ^ var10)) {
                  var10000 = 74455902 ^ var10;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public C275 tabMatcher() {
      int var4 = 334229741;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -1621129368) {
         return f2716;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1621129368) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1964448431
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -580188008
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 368098708
         );

         throw new IllegalAccessException();
      }
   }

   public C275 trimMatcher() {
      int var4 = 1823149372;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == 1700293091) {
         return f2717;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1700293091) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 193543734
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1653982350
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 582025633
         );

         throw new IOException();
      }
   }

   static {
      f2721[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
      f2721[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
      f2721[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
      f2721[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
      f2721[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
      f2721[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
      f2721[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
      f2721[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
      f2721[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
      f2721[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
      f2721[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
      f2721[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
      f2721[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
      f2721[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
      f2721[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
      int var24 = 514145237;
      int var21 = new Random(5181915713910812572L).nextInt();
      f2718 = -1480870185 ^ var21;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -181805400) {
         var24 = 1915589569;
         C106.CharMatcher var0 = new C106.CharMatcher(',');
         f2709 = var0;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1855152629) {
            var24 = 1787825977;
            C106.CharMatcher var2 = new C106.CharMatcher('"');
            f2710 = var2;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1417705931) {
               label109: {
                  var24 = 1907400712;
                  C436 var3 = new C436();
                  INSTANCE = var3;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1920663485) {
                     var24 = 1094284816;
                     C106.NoneMatcher var4 = new C106.NoneMatcher();
                     f2711 = var4;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 164343938) {
                        break label109;
                     }

                     var24 = 935514996;
                     C106.CharSetMatcher var5 = new C106.CharSetMatcher;
                     String var12 = atkzkpqmlk(m2734(), var24);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1105814623) {
                        var24 = 808171237;
                        char[] var13 = var12.toCharArray();
                        var5.<init>(var13);
                        f2712 = var5;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -2124564695) {
                           var24 = 236902692;
                           C106.CharMatcher var6 = new C106.CharMatcher('\'');
                           f2713 = var6;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1895221536) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1895221536) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1846360811);

                              throw new RuntimeException("double");
                           }

                           var24 = 977408558;
                           C106.CharMatcher var7 = new C106.CharMatcher(' ');
                           f2714 = var7;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -770666127) {
                              var24 = 840474715;
                              C106.CharSetMatcher var8 = new C106.CharSetMatcher;
                              String var16 = atkzkpqmlk(m2735(), var24);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1866136871) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1866136871) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 918506789);

                                 throw new IOException("double");
                              }

                              var24 = 1173201067;
                              char[] var17 = var16.toCharArray();
                              var8.<init>(var17);
                              f2715 = var8;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 795673946) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 795673946) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 847951427);

                                 throw new IllegalAccessException("double");
                              }

                              var24 = 2067012419;
                              C106.CharMatcher var9 = new C106.CharMatcher('\t');
                              f2716 = var9;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -643769829) {
                                 C106.TrimMatcher var10 = new C106.TrimMatcher();
                                 f2717 = var10;
                                 return;
                              }
                           }
                        }
                        break label109;
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1920663485) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (894511807 ^ var24)) {
                        int var10000 = 411331962 ^ var24;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1105814623 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (984847886 ^ var24)) {
                           var10000 = 1289865399 ^ var24;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -770666127) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1770626059 ^ var24)) {
                     int var33 = 1814890295 ^ var24;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -2124564695 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1837733342 ^ var24)) {
                        var33 = 20326706 ^ var24;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 164343938 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1858118916 ^ var24)) {
                           var33 = 1110295544 ^ var24;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -643769829 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1102941102 ^ var24)) {
                              var33 = 570590925 ^ var24;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1148963464 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (474967755 ^ var24)) {
                                 var33 = 1236201954 ^ var24;
                                 throw new RuntimeException();
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1417705931) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 873176091);

               throw new IllegalAccessException("double");
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1855152629) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 320423512);

            throw new RuntimeException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -181805400) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1348893899);

         throw new IOException("double");
      }
   }

   public static String atkzkpqmlk(byte[] var0, int var1) {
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
         byte[] var27 = f2720;
         int var35 = f2720.length;
         int var32 = var7 % var35;
         byte var28 = var27[var32];
         byte var23 = (byte)(var21 ^ var28);
         var0[var7] = var23;
         var7++;
      }
   }

   private static byte[] m2733() {
      return new byte[]{
         108,
         12,
         69,
         41,
         27,
         42,
         64,
         23,
         96,
         96,
         39,
         30,
         25,
         59,
         39,
         38,
         102,
         83,
         51,
         109,
         33,
         32,
         116,
         37,
         81,
         68,
         34,
         61,
         26,
         40,
         22,
         117,
         57,
         13,
         29,
         46,
         76,
         96,
         65,
         109,
         23,
         103,
         122,
         21,
         14,
         10,
         76,
         57,
         67
      };
   }

   private static byte[] m2734() {
      return new byte[]{-85, -64, 112, 59, 42, 60};
   }

   private static byte[] m2735() {
      return new byte[]{-86, -57, 117, 61, 44, 23, 119, 44, 85, 85, 19, 34};
   }

   private static int m2736(int var0, int var1) {
      return var1 ^ var0;
   }
}
