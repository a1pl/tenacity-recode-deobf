package a.core.util;

import java.io.IOException;
import java.io.Reader;
import java.io.Serializable;
import java.io.Writer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C13 implements CharSequence, Appendable, Serializable, C459<String> {
   private static final char f3048 = ' ';
   static final int CAPACITY = 32;
   private static final int f3049 = -1;
   private static final int f3050;
   private static final long serialVersionUID = 1L;
   private static final int f3051;
   private char[] f3052;
   private String f3053;
   private String f3054;
   private int f3055;
   private int f3056;
   private static int f3057;
   private transient int f3058;
   private static String f3059 = ByteBuffer.wrap(m3244()).asCharBuffer().toString();
   private static String[] f3060 = new String[15];

   public static C13 wrap(char[] var0) {
      int var10 = 1936793324;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1685522589) {
         var10 = 541000819;
         String var2 = blcficqakn(m3217(), var10);
         Objects.requireNonNull(var0, var2);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 33039257) {
            int var7 = var0.length;
            return new C13(var0, var7);
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 33039257) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (995682688 ^ var10)) {
            int var10000 = 232269359 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1685522589 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (300187349 ^ var10)) {
               var10000 = 1955746865 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 33325394 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (327238976 ^ var10)) {
                  var10000 = 853632422 ^ var10;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public static C13 wrap(char[] var0, int var1) {
      int var7 = 1716857437;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 849957611) {
         return new C13(var0, var1);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 849957611) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1035501271
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 2090463656
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 272820258
         );

         throw new IllegalAccessException();
      }
   }

   public C13() {
      int var5 = 919112283;
      this(32);
      m3245(var5, 347173856);
      this.f3058 = 78299928 ^ f3057;
   }

   private C13(char[] var1, int var2) {
      int var29 = 1543751207;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
            case 38212584:
            case 1840504348:
               var29 = 617757673;
               this.f3058 = 78299928 ^ f3057;

               label30:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                     case 123171009:
                        var29 = 551774815;
                        break label30;
                     case 715236411:
                        break;
                     case 1740067175:
                        break label30;
                     case 2094029320:
                     default:
                        throw new IOException();
                  }
               }

               var29 = 224724803 ^ var29;
               char[] var12 = Objects.requireNonNull(var1, "initialBuffer");
               this.f3052 = var12;
               var29 = 593619060 ^ var29;
               if (var2 >= 0) {
                  var29 = 1424652180 ^ var29;
                  int var14 = var1.length;
                  if (var2 <= var14) {
                     var29 = 543729207 ^ var29;
                     this.f3056 = var2;
                     int var35 = 794063633 ^ var29;
                     return;
                  }

                  int var10000 = 2023763121 ^ var29;
               } else {
                  int var36 = 743070501 ^ var29;
               }

               StringBuilder var16 = new StringBuilder();
               StringBuilder var17 = var16.append("initialBuffer.length=");
               int var24 = var1.length;
               StringBuilder var18 = var17.append(var24);
               StringBuilder var19 = var18.append(", length=");
               String var21 = var19.append(var2).toString();
               IllegalArgumentException var10 = new IllegalArgumentException(var21);
               throw var10;
            case 89261817:
            default:
               throw new IOException();
            case 1274192074:
         }
      }
   }

   public C13(CharSequence var1) {
      int var13 = 2038414819;
      int var8 = StringUtils.length(var1);
      int var9 = var8 + 32;
      this(var9);
      m3245(var13, 1542891551);
      var13 = 579409404;
      this.f3058 = 78299928 ^ f3057;
      var13 = m3245(var13, 437979184);
      var13 = 795515504 ^ var13;
      if (var1 != null) {
         var13 = 1539520069 ^ var13;
         this.append(var1);
         int var10000 = 1500777516 ^ var13;
      } else {
         m3245(var13, 45562473);
      }
   }

   public C13(int var1) {
      int var9 = 1674137336;
      super();

      int var6;
      label28:
      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
            case 22440649:
            case 908207880:
               this.f3058 = 78299928 ^ f3057;
               var9 = 1658094964;
               if (var1 > 0) {
                  var9 = m3245(var9, 1156312984);
                  var6 = var1;
                  var9 = 1571578274 ^ var9;
                  break label28;
               }

               var9 = 51244664;
               var6 = 32;

               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
                     case 48041117:
                        var9 = 2073234254;
                     case 82784645:
                        break label28;
                     case 1241094660:
                     default:
                        throw new RuntimeException();
                     case 1879366959:
                  }
               }
            case 592154090:
               break;
            case 1987122564:
            default:
               throw new RuntimeException();
         }
      }

      char[] var5 = new char[var6];
      this.f3052 = var5;
      int var10000 = 1574336018 ^ var9;
   }

   public C13(String var1) {
      int var13 = 596041950;
      int var8 = StringUtils.length(var1);
      int var9 = var8 + 32;
      this(var9);

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
            case 81096744:
            case 2137018572:
               this.f3058 = 78299928 ^ f3057;
               if (var1 != null) {
                  this.append(var1);
               }

               return;
            case 92535326:
            default:
               throw new IOException();
            case 799251221:
         }
      }
   }

   public C13 append(boolean var1) {
      int var24;
      label131: {
         var24 = 688687427;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1214532121) {
            var24 = 1402511591;
            if (var1) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1664809158) {
                  var24 = 1498547606;
                  int var17 = this.f3056;
                  int var21 = f3051;
                  int var18 = var17 + var21;
                  this.ensureCapacity(var18);
                  label99:
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -896521038) {
                     var24 = 1660067978;
                     int var20 = this.f3056;
                     this.m3212(var20);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 395641939) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 395641939) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1733984625);

                        throw new RuntimeException("double");
                     }

                     label109:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var24)) {
                           case 263615993:
                              var24 = 2066775322;
                              break label109;
                           case 369236575:
                              break;
                           case 1993784349:
                           default:
                              break label99;
                           case 2116621470:
                              break label109;
                        }
                     }

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var24) != 246253906) {
                           throw null;
                        }

                        throw new IOException();
                     } catch (IOException var25) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var24)) {
                           case -1145941416:
                              var24 = m3245(var24, 56679479);
                              break;
                           case -645666605:
                              var24 ^= 1864821606;
                              break;
                           default:
                              throw new IOException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1598770208) {
                        int var35 = 1851125859 ^ var24;
                        return this;
                     }
                  }
               }
            } else {
               label119:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var24)) {
                     case 33023015:
                        var24 = 2018902912;
                        break label119;
                     case 1359695282:
                     default:
                        break label131;
                     case 1585202141:
                        break;
                     case 1636351386:
                        break label119;
                  }
               }

               int var12 = this.f3056;
               int var4 = f3050;
               int var13 = var12 + var4;
               this.ensureCapacity(var13);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1028645885) {
                  var24 ^= 237066530;
                  int var15 = this.f3056;
                  this.m3211(var15);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1279601389) {
                     int var26 = 204750013 ^ var24;
                     return this;
                  }
                  break label131;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1028645885) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1297667470 ^ var24)) {
               int var27 = 594409471 ^ var24;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1145941416 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1834975827 ^ var24)) {
                  var27 = 1194112055 ^ var24;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1598770208 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (633549389 ^ var24)) {
                     var27 = 1640483449 ^ var24;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -645666605 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (2026287436 ^ var24)) {
                        var27 = 1651577001 ^ var24;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1664809158 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1654622749 ^ var24)) {
                           var27 = 519562510 ^ var24;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1214532121 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (27274439 ^ var24)) {
                              var27 = 2084577694 ^ var24;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -769969925 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (394247473 ^ var24)) {
                                 var27 = 462121637 ^ var24;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -896521038 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (2054441583 ^ var24)
                                    )
                                  {
                                    var27 = 87796813 ^ var24;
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
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1279601389) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != (1432393148 ^ var24));

      int var10000 = 868738963 ^ var24;
      throw new IllegalAccessException("double");
   }

   public C13 append(char var1) {
      int var20 = 1378614163;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1855988582) {
         var20 = 1370956272;
         int var5 = this.length();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1917251710) {
            var20 = 178222300;
            byte var4 = 1;
            int var12 = var5 + var4;
            this.ensureCapacity(var12);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1425778400) {
               var20 = 1416460440;
               char[] var10 = this.f3052;
               int var14 = this.f3056;
               byte var17 = 1;
               int var16 = var14 + var17;
               this.f3056 = var16;
               var10[var14] = var1;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1553218366) {
                  return this;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1553218366) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1053776531 ^ var20)) {
               int var10000 = 1617095248 ^ var20;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -2087640710 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1964066052 ^ var20)) {
                  var10000 = 2022824972 ^ var20;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1917251710 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1182101405 ^ var20)) {
                     var10000 = 1295901757 ^ var20;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1425778400 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1286067791 ^ var20)) {
                        var10000 = 952103843 ^ var20;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1855988582) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 616662197);

         throw new RuntimeException("double");
      }
   }

   public C13 append(char[] var1) {
      int var31;
      label116: {
         var31 = 1418966204;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1533172254) {
            var31 = 251333645;
            if (var1 == null) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 2010669160) {
                  return this.appendNull();
               }
               break label116;
            }

            label107:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var31)) {
                  case 174180171:
                  default:
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 526839000) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1465094507);

                     throw new RuntimeException("double");
                  case 218524066:
                     var31 = 1172360285;
                  case 1207603803:
                     int var7 = var1.length;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 788947690) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 788947690) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != (993464825 ^ var31));

                        int var38 = 1777148971 ^ var31;
                        throw new IOException("double");
                     }

                     var31 = 251318720 ^ var31;
                     if (var7 <= (1260002717 ^ var31)) {
                        int var37 = 1896123868 ^ var31;
                        return this;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1490087146) {
                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -789282295) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (350030683 ^ var31)) {
                              int var35 = 1026304482 ^ var31;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1490087146 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1623943023 ^ var31)) {
                                 var35 = 295976240 ^ var31;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }

                     var31 = 148390949 ^ var31;
                     int var8 = this.length();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 504548802) {
                        var31 = 1160722365 ^ var31;
                        int var21 = var8 + var7;
                        this.ensureCapacity(var21);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 929787944) {
                           var31 ^= 1676094143;
                           byte var22 = (byte)(1695171770 ^ var31);
                           char[] var26 = this.f3052;
                           System.arraycopy(var1, var22, var26, var8, var7);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 676472275) {
                              var31 ^= 1291389839;
                              int var23 = this.f3056;
                              int var24 = var23 + var7;
                              this.f3056 = var24;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1335523753) {
                                 int var34 = 334356340 ^ var31;
                                 return this;
                              }
                           }
                        }
                        break label116;
                     }
                     break label107;
                  case 736719773:
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -1533172254) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (802756478 ^ var31)) {
               int var10000 = 886792511 ^ var31;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 504548802 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1710952233 ^ var31)) {
                  var10000 = 1823439108 ^ var31;
                  throw new IOException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 2010669160) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (796361034 ^ var31)) {
            int var39 = 614058289 ^ var31;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 676472275 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (2068859541 ^ var31)) {
               var39 = 696960643 ^ var31;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1335523753 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (746143586 ^ var31)) {
                  var39 = 98612352 ^ var31;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 929787944 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (2092559571 ^ var31)) {
                     var39 = 907745684 ^ var31;
                     throw new IOException();
                  }
               }
            }
         }
      }
   }

   public C13 append(char[] var1, int var2, int var3) {
      int var53 = 733294176;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == 1571386113) {
         var53 = 767843882;
         if (var1 != null) {
            label165: {
               label139: {
                  label138: {
                     label154: {
                        var53 = m3245(var53, 1836168205);
                        if (var2 >= (1085663783 ^ var53)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == 95375674) {
                              var53 = 2086590607 ^ var53;
                              int var27 = var1.length;
                              if (var2 > var27) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == -413559487) {
                                    var53 = 1088580723 ^ var53;
                                    break label165;
                                 }
                                 break label154;
                              }

                              var53 = m3245(var53, 1081697541);
                              if (var3 < (2089965485 ^ var53)) {
                                 var53 = 518665687 ^ var53;
                                 break label139;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != -460145301) {
                                 break label154;
                              }

                              var53 = 1855663278 ^ var53;
                              int var16 = var2 + var3;
                              int var30 = var1.length;
                              if (var16 <= var30) {
                                 var53 = m3245(var53, 538608726);
                                 if (var3 <= (840171349 ^ var53)) {
                                    int var67 = 117536363 ^ var53;
                                    return this;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != -1868563799) {
                                    break label138;
                                 }

                                 var53 ^= 1460864324;
                                 int var9 = this.length();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != 671600779) {
                                    break label138;
                                 }

                                 var53 = 1763114095 ^ var53;
                                 int var32 = var9 + var3;
                                 this.ensureCapacity(var32);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == 1622160368) {
                                    var53 = 697859987 ^ var53;
                                    char[] var37 = this.f3052;
                                    System.arraycopy(var1, var2, var37, var9, var3);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != 745787241) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != 745787241) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != (158543804 ^ var53));

                                       int var64 = 1614412116 ^ var53;
                                       throw new RuntimeException("double");
                                    }

                                    var53 = 1354663993 ^ var53;
                                    int var34 = this.f3056;
                                    int var35 = var34 + var3;
                                    this.f3056 = var35;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == -1450733917) {
                                       int var63 = 1076001002 ^ var53;
                                       return this;
                                    }
                                 }
                                 break label154;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == -1874077672) {
                                 var53 = 1886460281 ^ var53;
                                 break label139;
                              }
                           }
                        } else {
                           label135:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var53)) {
                                 case 119251337:
                                    break;
                                 case 224408862:
                                    var53 ^= 1019000060;
                                    break label165;
                                 case 447158989:
                                 default:
                                    break label135;
                                 case 1037308137:
                                    break label165;
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != -1466676751) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (1386549386 ^ var53)) {
                              int var60 = 1810698637 ^ var53;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == 95375674 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (1189780879 ^ var53)) {
                                 var60 = 1410546392 ^ var53;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == -1874077672 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (755664067 ^ var53)
                                    )
                                  {
                                    var60 = 390316247 ^ var53;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != -413559487) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (641629833 ^ var53)) {
                           int var68 = 39972865 ^ var53;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == 1622160368 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (1031126420 ^ var53)) {
                              var68 = 2018179716 ^ var53;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == -1450733917 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (1423023590 ^ var53)) {
                                 var68 = 1977941569 ^ var53;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == -460145301 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (1740919884 ^ var53)
                                    )
                                  {
                                    var68 = 825422207 ^ var53;
                                    throw new IOException();
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != 671600779) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (797363900 ^ var53)) {
                        int var65 = 1673979278 ^ var53;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == -1868563799 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (1751769668 ^ var53)) {
                           var65 = 1462668423 ^ var53;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }

               StringBuilder var39 = new StringBuilder();
               String var47 = blcficqakn(m3218(), var53);
               StringBuilder var40 = var39.append(var47);
               String var42 = var40.append(var3).toString();
               StringIndexOutOfBoundsException var25 = new StringIndexOutOfBoundsException(var42);
               throw var25;
            }

            StringBuilder var43 = new StringBuilder();
            String var49 = blcficqakn(m3219(), var53);
            StringBuilder var44 = var43.append(var49);
            String var46 = var44.append(var3).toString();
            StringIndexOutOfBoundsException var26 = new StringIndexOutOfBoundsException(var46);
            throw var26;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == 1847783761) {
            return this.appendNull();
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) != 1847783761) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (1534872685 ^ var53)) {
            int var10000 = 832855702 ^ var53;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == 1571386113 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var53) == (1221989631 ^ var53)) {
               var10000 = 1335248462 ^ var53;
               throw new RuntimeException("double");
            }
         }
      }
   }

   public C13 append(CharBuffer var1) {
      int var10 = 846622924;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1816951199) {
         byte var4 = 0;
         int var7 = StringUtils.length(var1);
         return this.append(var1, var4, var7);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1816951199) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1992892429
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1598839179
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 641051211
         );

         throw new IllegalAccessException();
      }
   }

   public C13 append(CharBuffer var1, int var2, int var3) {
      int var61;
      label253: {
         label248: {
            label229: {
               label228: {
                  label246: {
                     label226: {
                        var61 = 376757622;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1280906320) {
                           var61 = 1792775662;
                           if (var1 == null) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1457303411) {
                                 return this.appendNull();
                              }
                              break label246;
                           }

                           var61 = 1716878779;
                           if (var1.hasArray()) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 850128347) {
                                 var61 = 1332765286;
                                 int var9 = var1.remaining();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 2072187698) {
                                    break label226;
                                 }

                                 var61 = 1255155769;
                                 if (var2 < 0) {
                                    var61 = 621890755;
                                    break label253;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1451311562) {
                                    break label246;
                                 }

                                 var61 = 175444524;
                                 if (var2 > var9) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1403556192) {
                                       var61 = 621890755;
                                       break label253;
                                    }
                                 } else {
                                    label218:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                                          case 71489856:
                                             var61 = 885124714;
                                             break label218;
                                          case 928919818:
                                          default:
                                             break label228;
                                          case 1444147605:
                                             break;
                                          case 1844489691:
                                             break label218;
                                       }
                                    }

                                    if (var3 < (885124714 ^ var61)) {
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                                             case 104302892:
                                                var61 ^= 2788200;
                                                break label248;
                                             case 339153685:
                                                break;
                                             case 1223673704:
                                             default:
                                                break label226;
                                             case 1586826777:
                                                break label248;
                                          }
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1508936879) {
                                       break label228;
                                    }

                                    var61 ^= 910839873;
                                    int var19 = var2 + var3;
                                    if (var19 > var9) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 341700952) {
                                          var61 ^= 912317225;
                                          break label248;
                                       }
                                    } else {
                                       var61 = m3245(var61, 1306845487);
                                       int var10 = this.length();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 2071656482) {
                                          var61 ^= 1259263320;
                                          int var37 = var10 + var3;
                                          this.ensureCapacity(var37);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 588010208) {
                                             var61 = 60803521 ^ var61;
                                             char[] var26 = var1.array();
                                             int var39 = var1.arrayOffset();
                                             int var48 = var1.position();
                                             int var40 = var39 + var48;
                                             int var41 = var40 + var2;
                                             char[] var51 = this.f3052;
                                             System.arraycopy(var26, var41, var51, var10, var3);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1072831720) {
                                                break label229;
                                             }

                                             var61 ^= 1124267096;
                                             int var42 = this.f3056;
                                             int var43 = var42 + var3;
                                             this.f3056 = var43;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 669367850) {
                                                break label229;
                                             }

                                             var61 = 849859936 ^ var61;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1294265045) {
                                                var61 = 621189492 ^ var61;

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61) != 25576633) {
                                                      throw null;
                                                   }

                                                   throw new IOException();
                                                } catch (IOException var59) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var61)) {
                                                      case -1695555958:
                                                         var61 = 788560262 ^ var61;
                                                         break;
                                                      case -1684757726:
                                                         var61 = 791615027 ^ var61;
                                                         break;
                                                      default:
                                                         throw new IOException("Error in hash");
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -487845189) {
                                                      while (true) {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1695555958) {
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1768655196 ^ var61)) {
                                                            int var64 = 563319306 ^ var61;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -487845189
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (861886143 ^ var61)) {
                                                               var64 = 415251090 ^ var61;
                                                               throw new IOException("double");
                                                            }
                                                         }
                                                      }
                                                   }
                                                }

                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                                                      case 16077013:
                                                         int var10000 = 440956492 ^ var61;
                                                         return this;
                                                      case 135231601:
                                                         return this;
                                                      case 272634379:
                                                         break;
                                                      case 709337033:
                                                      default:
                                                         break label229;
                                                   }
                                                }
                                             }
                                          }
                                          break label228;
                                       }
                                    }
                                 }
                              }
                           } else {
                              var61 = 2126636479;
                              String var45 = var1.toString();
                              this.append(var45, var2, var3);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -166777349) {
                                 return this;
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 2071656482) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1478013862 ^ var61)) {
                              int var74 = 175483319 ^ var61;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 850128347 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1080991310 ^ var61)) {
                                 var74 = 27091381 ^ var61;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 341700952 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1136040347 ^ var61)) {
                                    var74 = 855289370 ^ var61;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1487198191
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (188477065 ^ var61)) {
                                       var74 = 99315192 ^ var61;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -166777349
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1278952305 ^ var61)) {
                                          var74 = 483190000 ^ var61;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1280906320
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1228375009 ^ var61)) {
                                             var74 = 1092007376 ^ var61;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 816816347
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1297453478 ^ var61)) {
                                                var74 = 75826215 ^ var61;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1403556192
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (299313201 ^ var61)) {
                                                   var74 = 86475220 ^ var61;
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
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 2072187698) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (58259998 ^ var61));

                     int var73 = 1183339733 ^ var61;
                     throw new IOException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1451311562) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (598584608 ^ var61)) {
                        int var82 = 392634334 ^ var61;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1457303411 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1994794562 ^ var61)) {
                           var82 = 248011188 ^ var61;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 588010208) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (213374817 ^ var61)) {
                     int var70 = 1098352260 ^ var61;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1508936879 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1683078935 ^ var61)) {
                        var70 = 312259215 ^ var61;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1294265045 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1964801726 ^ var61)) {
                           var70 = 1258963075 ^ var61;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 669367850) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (2039098034 ^ var61)) {
                  int var66 = 1907833343 ^ var61;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1684757726 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1996130786 ^ var61)) {
                     var66 = 667239376 ^ var61;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1072831720 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (403677174 ^ var61)) {
                        var66 = 1174859765 ^ var61;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 680158745 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (156343703 ^ var61)) {
                           var66 = 1819887649 ^ var61;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }
         }

         String var6 = blcficqakn(m3221(), var61);
         StringIndexOutOfBoundsException var20 = new StringIndexOutOfBoundsException(var6);
         throw var20;
      }

      String var53 = blcficqakn(m3220(), var61);
      StringIndexOutOfBoundsException var29 = new StringIndexOutOfBoundsException(var53);
      throw var29;
   }

   public C13 append(CharSequence var1) {
      int var35 = 1969500342;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == -1423866445) {
         var35 = 659623802;
         if (var1 == null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == 982023121) {
               return this.appendNull();
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 982023121) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 1779583846);

            throw new RuntimeException("double");
         }

         var35 = 573414640;
         if (var1 instanceof C13) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == 292349825) {
               C13 var32 = (C13)var1;
               return this.append(var32);
            }
         } else {
            var35 = m3245(var35, 1614344164);
            if (var1 instanceof StringBuilder == (1108701972 ^ var35)) {
               label79:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var35)) {
                     case 642275:
                        var35 ^= 511793475;
                     case 233298921:
                        if (var1 instanceof StringBuffer != (1553214039 ^ var35)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == -459189574) {
                              int var41 = 942325612 ^ var35;
                              StringBuffer var30 = (StringBuffer)var1;
                              return this.append(var30);
                           }
                        } else {
                           var35 = m3245(var35, 683220292);
                           if (var1 instanceof CharBuffer == (1949120275 ^ var35)) {
                              m3245(var35, 591203750);
                              String var28 = var1.toString();
                              return this.append(var28);
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == -1586906981) {
                              int var45 = 1527541345 ^ var35;
                              CharBuffer var26 = (CharBuffer)var1;
                              return this.append(var26);
                           }
                        }
                     case 757126593:
                     default:
                        break label79;
                     case 2065268214:
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != -1586906981) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (1571382810 ^ var35)) {
                     int var42 = 485618599 ^ var35;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == -459189574 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (1631990945 ^ var35)) {
                        var42 = 1061287882 ^ var35;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == -77010270 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (1254059282 ^ var35)) {
                           var42 = 1171452169 ^ var35;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == 279681186) {
               int var40 = 1498253094 ^ var35;
               StringBuilder var24 = (StringBuilder)var1;
               return this.append(var24);
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != -1120645502) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (1755782876 ^ var35)) {
            int var10000 = 93608964 ^ var35;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == 279681186 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (290139075 ^ var35)) {
               var10000 = 1638192093 ^ var35;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == -1423866445 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (1715239459 ^ var35)) {
                  var10000 = 195543090 ^ var35;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == 292349825 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (932472952 ^ var35)) {
                     var10000 = 2132646200 ^ var35;
                     throw new IOException("double");
                  }
               }
            }
         }
      }
   }

   public C13 append(CharSequence var1, int var2, int var3) {
      int var24 = 832394856;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1930775743) {
         var24 = 717194783;
         if (var1 == null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1442590969) {
               return this.appendNull();
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1442590969) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 647685043);

               throw new IOException("double");
            }
         } else {
            label88:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var24)) {
                  case 47397219:
                     var24 = 1055121260;
                  case 226039440:
                     if (var3 <= (1055121260 ^ var24)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -148964511) {
                           var24 = 912807741 ^ var24;
                           String var20 = blcficqakn(m3223(), var24);
                           StringIndexOutOfBoundsException var16 = new StringIndexOutOfBoundsException(var20);
                           throw var16;
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -148964511) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != (1923214593 ^ var24));

                        int var32 = 570748961 ^ var24;
                        throw new IOException("double");
                     }

                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var24)) {
                           case 165264898:
                              var24 ^= 699506452;
                           case 654417835:
                              if (var2 < var3) {
                                 int var31 = 1741885462 ^ var24;
                                 String var18 = var1.toString();
                                 int var21 = var3 - var2;
                                 return this.append(var18, var2, var21);
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1164835904) {
                                 var24 = 1334792671 ^ var24;
                                 String var6 = blcficqakn(m3222(), var24);
                                 StringIndexOutOfBoundsException var13 = new StringIndexOutOfBoundsException(var6);
                                 throw var13;
                              }
                              break label88;
                           case 1638396421:
                              break;
                           case 1757286632:
                           default:
                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1146897032) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (908706368 ^ var24)) {
                                    int var10000 = 1084082199 ^ var24;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -2079685773
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1630734579 ^ var24)) {
                                       var10000 = 70418660 ^ var24;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -957838022
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1135974708 ^ var24)) {
                                          var10000 = 47500915 ^ var24;
                                          throw new IOException();
                                       }
                                    }
                                 }
                              }
                        }
                     }
                  case 1530328645:
                  default:
                     break label88;
                  case 1635022655:
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1164835904) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != (1836499770 ^ var24));

            int var30 = 430969548 ^ var24;
            throw new IllegalAccessException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1930775743) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 2060855377);

         throw new RuntimeException("double");
      }
   }

   public C13 append(double var1) {
      int var10 = 397089019;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1118255144) {
         String var7 = String.valueOf(var1);
         return this.append(var7);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1118255144) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 971959850
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1484713985
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 200333770
         );

         throw new RuntimeException();
      }
   }

   public C13 append(float var1) {
      int var8 = 1921415915;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1808541861) {
         String var5 = String.valueOf(var1);
         return this.append(var5);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1808541861) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1424249470
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1299916673
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 738057297
         );

         throw new IOException();
      }
   }

   public C13 append(int var1) {
      int var8 = 1142664691;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 551382938) {
         String var5 = String.valueOf(var1);
         return this.append(var5);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 551382938) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 634903401
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -677066558
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1075272688
         );

         throw new IOException();
      }
   }

   public C13 append(long var1) {
      int var10 = 739824901;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1623631913) {
         String var7 = String.valueOf(var1);
         return this.append(var7);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1623631913) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 389844802
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 327196962
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1332724915
         );

         throw new IllegalAccessException();
      }
   }

   public C13 append(Object var1) {
      int var17 = 1531656250;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -631651886) {
         var17 = 924011110;
         if (var1 == null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1197845711) {
               return this.appendNull();
            }
         } else {
            var17 = 1821111409;
            if (!(var1 instanceof CharSequence)) {
               String var12 = var1.toString();
               return this.append(var12);
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1683989387) {
               CharSequence var14 = (CharSequence)var1;
               return this.append(var14);
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -631651886) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (2066661822 ^ var17)) {
            int var10000 = 505820016 ^ var17;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 714076632 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1896196864 ^ var17)) {
               var10000 = 105631239 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1683989387 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (319019559 ^ var17)) {
                  var10000 = 1949805272 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1197845711 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (862777576 ^ var17)) {
                     var10000 = 1185944392 ^ var17;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   public C13 append(String var1) {
      int var10 = 1929353852;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1745038365) {
         byte var4 = 0;
         int var7 = StringUtils.length(var1);
         return this.append(var1, var4, var7);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1745038365) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 408162754
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 575970802
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 2100734930
         );

         throw new IOException();
      }
   }

   public C13 append(String var1, int var2, int var3) {
      int var47;
      label179: {
         label163: {
            label162: {
               label161: {
                  label170: {
                     var47 = 1686134962;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 604177811) {
                        var47 = 41775083;
                        if (var1 == null) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 334200664) {
                              return this.appendNull();
                           }
                           break label170;
                        }

                        var47 = m3245(var47, 399268379);
                        if (var2 < (363935216 ^ var47)) {
                           var47 = m3245(var47, 1819855768);
                           break label179;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1383485568) {
                           break label170;
                        }

                        var47 = 137946352 ^ var47;
                        int var27 = var1.length();
                        if (var2 > var27) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -330397696) {
                              var47 = 1681928040 ^ var47;
                              break label179;
                           }
                           break label162;
                        }

                        label157:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                              case 154868089:
                                 var47 ^= 1402396444;
                              case 685478260:
                                 break label157;
                              case 1047465566:
                              default:
                                 break label161;
                              case 2017004200:
                           }
                        }

                        if (var3 >= (1310658076 ^ var47)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1895330018) {
                              var47 ^= 867770179;
                              int var16 = var2 + var3;
                              int var30 = var1.length();
                              if (var16 > var30) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -315585797) {
                                    var47 ^= 1643908414;
                                    break label163;
                                 }
                              } else {
                                 var47 = m3245(var47, 1307513401);
                                 if (var3 <= (810091366 ^ var47)) {
                                    int var54 = 1032257146 ^ var47;
                                    return this;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -2109203663) {
                                    break label162;
                                 }

                                 var47 ^= 278509982;
                                 int var9 = this.length();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 109434817) {
                                    break label161;
                                 }

                                 var47 ^= 1216290275;
                                 int var32 = var9 + var3;
                                 this.ensureCapacity(var32);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1165834459) {
                                    var47 = 146058846 ^ var47;
                                    int var37 = var2 + var3;
                                    char[] var42 = this.f3052;
                                    var1.getChars(var2, var37, var42, var9);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 14174763) {
                                       var47 ^= 1195435967;
                                       int var34 = this.f3056;
                                       int var35 = var34 + var3;
                                       this.f3056 = var35;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 987723729) {
                                          int var51 = 714347494 ^ var47;
                                          return this;
                                       }
                                    }
                                    break label170;
                                 }
                              }
                           }
                        } else {
                           label150:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                                 case 123495753:
                                    var47 ^= 1380258429;
                                    break label163;
                                 case 1177976639:
                                 default:
                                    break label150;
                                 case 1452886170:
                                    break label163;
                                 case 1526486569:
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -315585797) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1464196665 ^ var47)) {
                           int var10000 = 370047418 ^ var47;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1895330018 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (341317754 ^ var47)) {
                              var10000 = 1714290308 ^ var47;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 604177811 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (922292239 ^ var47)) {
                                 var10000 = 241584647 ^ var47;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1165834459 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1832282629 ^ var47)
                                    )
                                  {
                                    var10000 = 616515043 ^ var47;
                                    throw new RuntimeException();
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 334200664) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1299666486 ^ var47)) {
                        int var59 = 40255435 ^ var47;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -833621181 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1246824200 ^ var47)) {
                           var59 = 400804112 ^ var47;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1383485568 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1159303481 ^ var47)) {
                              var59 = 1105778832 ^ var47;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 14174763 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (494634059 ^ var47)) {
                                 var59 = 1429782321 ^ var47;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 987723729 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1014302364 ^ var47)) {
                                    var59 = 1548081929 ^ var47;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1541138669) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1222177972 ^ var47)) {
                     int var52 = 281345396 ^ var47;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 109434817 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (518086039 ^ var47)) {
                        var52 = 696901529 ^ var47;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -330397696) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (226183074 ^ var47)) {
                  int var55 = 481898417 ^ var47;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -489626872 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (799950366 ^ var47)) {
                     var55 = 1286659417 ^ var47;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -2109203663 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (728191764 ^ var47)) {
                        var55 = 987334832 ^ var47;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1853876448 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (424241582 ^ var47)) {
                           var55 = 1676842216 ^ var47;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }
         }

         String var39 = blcficqakn(m3224(), var47);
         StringIndexOutOfBoundsException var25 = new StringIndexOutOfBoundsException(var39);
         throw var25;
      }

      String var40 = blcficqakn(m3225(), var47);
      StringIndexOutOfBoundsException var26 = new StringIndexOutOfBoundsException(var40);
      throw var26;
   }

   public C13 append(String var1, Object... var2) {
      int var10 = 900813901;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1383423383) {
         String var7 = String.format(var1, var2);
         return this.append(var7);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1383423383) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 741473357
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1219060114
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1606325420
         );

         throw new IOException();
      }
   }

   public C13 append(StringBuffer var1) {
      int var10 = 429676587;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -857554600) {
         byte var4 = 0;
         int var7 = StringUtils.length(var1);
         return this.append(var1, var4, var7);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -857554600) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1881766887
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1168479817
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1174857900
         );

         throw new IOException();
      }
   }

   public C13 append(StringBuffer var1, int var2, int var3) {
      int var47;
      label186: {
         label167: {
            label166: {
               label174: {
                  var47 = 458340816;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -628240768) {
                     var47 = 544114859;
                     if (var1 == null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 57951577) {
                           return this.appendNull();
                        }
                        break label166;
                     }

                     var47 = 1124231373;
                     if (var2 < 0) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                              case 9734616:
                                 break;
                              case 30730255:
                                 var47 = 1289516147;
                              case 1456255752:
                                 break label186;
                              case 1480488399:
                              default:
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 726991091) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1937313711);

                                 throw new IllegalAccessException("double");
                           }
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 403916394) {
                        break label174;
                     }

                     var47 = 2046776804;
                     int var27 = var1.length();
                     if (var2 > var27) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -805654749) {
                           var47 = 1289516147;
                           break label186;
                        }
                        break label166;
                     }

                     var47 = 1409732210;
                     if (var3 < 0) {
                        var47 = m3245(var47, 2007382257);
                        break label167;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1607044206) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1607044206) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1819273883);

                        throw new IllegalAccessException("double");
                     }

                     var47 = 1100052865;
                     int var14 = var2 + var3;
                     int var30 = var1.length();
                     if (var14 > var30) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 210488330) {
                           var47 = 597751427;
                           break label167;
                        }
                        break label166;
                     }

                     label163:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                           case 252287736:
                              var47 = 1926582457;
                           case 270247548:
                              if (var3 <= (1926582457 ^ var47)) {
                                 int var53 = 398454951 ^ var47;
                                 return this;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1767209525) {
                                 break label166;
                              }

                              var47 ^= 823788935;
                              int var9 = this.length();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 511355378) {
                                 break label166;
                              }

                              var47 ^= 2072771268;
                              int var32 = var9 + var3;
                              this.ensureCapacity(var32);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1037729839) {
                                 break label166;
                              }

                              var47 = 637353259 ^ var47;
                              int var37 = var2 + var3;
                              char[] var42 = this.f3052;
                              var1.getChars(var2, var37, var42, var9);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -305359224) {
                                 break label174;
                              }

                              var47 = 610827386 ^ var47;
                              int var34 = this.f3056;
                              int var35 = var34 + var3;
                              this.f3056 = var35;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -829459111) {
                                 int var52 = 1555779253 ^ var47;
                                 return this;
                              }
                              break label163;
                           case 1591762517:
                              break;
                           case 1804254720:
                           default:
                              break label166;
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -628240768) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (2064519976 ^ var47)) {
                        int var10000 = 817821570 ^ var47;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1060951824 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1133630164 ^ var47)) {
                           var10000 = 619194363 ^ var47;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -829459111 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1684181192 ^ var47)) {
                              var10000 = 36638453 ^ var47;
                              throw new IOException("double");
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 403916394) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (854820802 ^ var47)) {
                     int var54 = 2076443117 ^ var47;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -305359224 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (249917979 ^ var47)) {
                        var54 = 1251481857 ^ var47;
                        throw new IOException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 487044121) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1649856638 ^ var47)) {
                  int var56 = 2144651597 ^ var47;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 210488330 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1874954159 ^ var47)) {
                     var56 = 968416471 ^ var47;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1037729839 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (179621114 ^ var47)) {
                        var56 = 1892200885 ^ var47;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1726194586 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1573451134 ^ var47)) {
                           var56 = 1548841374 ^ var47;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 511355378 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1519251806 ^ var47)) {
                              var56 = 529409922 ^ var47;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -805654749 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1655016040 ^ var47)) {
                                 var56 = 156342230 ^ var47;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 57951577 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1749677936 ^ var47)) {
                                    var56 = 1558767126 ^ var47;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1767209525
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1856303475 ^ var47)) {
                                       var56 = 1362394283 ^ var47;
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

         String var39 = blcficqakn(m3227(), var47);
         StringIndexOutOfBoundsException var23 = new StringIndexOutOfBoundsException(var39);
         throw var23;
      }

      String var40 = blcficqakn(m3226(), var47);
      StringIndexOutOfBoundsException var24 = new StringIndexOutOfBoundsException(var40);
      throw var24;
   }

   public C13 append(StringBuilder var1) {
      int var10 = 1111284466;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 300341138) {
         byte var4 = 0;
         int var7 = StringUtils.length(var1);
         return this.append(var1, var4, var7);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 885754753) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1540484016
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 300341138
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 606864645
         );

         throw new IllegalAccessException();
      }
   }

   public C13 append(StringBuilder var1, int var2, int var3) {
      int var49;
      label206: {
         label197: {
            label200: {
               label176: {
                  label175: {
                     label174: {
                        var49 = 1356762651;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -2030800678) {
                           var49 = 1740182496;
                           if (var1 == null) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1036558083) {
                                 return this.appendNull();
                              }
                              break label200;
                           }

                           var49 = m3245(var49, 598421300);
                           if (var2 < (1142045908 ^ var49)) {
                              var49 = 279106911 ^ var49;
                              break label206;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 546432674) {
                              break label174;
                           }

                           var49 = 1550639317 ^ var49;
                           int var27 = var1.length();
                           if (var2 > var27) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1007230968) {
                                 var49 = 1288582538 ^ var49;
                                 break label206;
                              }
                              break label175;
                           }

                           label170:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49)) {
                                 case 259379775:
                                    var49 ^= 93377444;
                                    break label170;
                                 case 351665561:
                                 default:
                                    break label175;
                                 case 994670150:
                                    break;
                                 case 1950884889:
                                    break label170;
                              }
                           }

                           if (var3 < (502140837 ^ var49)) {
                              var49 = 1599242676 ^ var49;
                              break label197;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -277840600) {
                              break label176;
                           }

                           var49 ^= 1878287020;
                           int var14 = var2 + var3;
                           int var30 = var1.length();
                           if (var14 > var30) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1865193397) {
                                 var49 = 816243480 ^ var49;
                                 break label197;
                              }
                           } else {
                              label161:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49)) {
                                    case 44701882:
                                       break;
                                    case 166310039:
                                       break label161;
                                    case 219365723:
                                       var49 ^= 761275407;
                                       break label161;
                                    case 1492372477:
                                    default:
                                       break label200;
                                 }
                              }

                              if (var3 <= (1601849606 ^ var49)) {
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49)) {
                                       case 150778369:
                                          int var56 = 1533998682 ^ var49;
                                          return this;
                                       case 504219482:
                                          return this;
                                       case 617260724:
                                       default:
                                          break label176;
                                       case 1982657497:
                                    }
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -70105038) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -70105038) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != (1641500355 ^ var49));

                                 int var55 = 2111162677 ^ var49;
                                 throw new IllegalAccessException("double");
                              }

                              var49 ^= 62013759;
                              int var9 = this.length();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -431996470) {
                                 var49 = 222335283 ^ var49;
                                 int var32 = var9 + var3;
                                 this.ensureCapacity(var32);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -1941649326) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -1941649326) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != (618560741 ^ var49));

                                    int var54 = 1542173328 ^ var49;
                                    throw new IOException("double");
                                 }

                                 var49 = 762592334 ^ var49;
                                 int var37 = var2 + var3;
                                 char[] var42 = this.f3052;
                                 var1.getChars(var2, var37, var42, var9);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -404411869) {
                                    break label175;
                                 }

                                 var49 = 1741334596 ^ var49;
                                 int var34 = this.f3056;
                                 int var35 = var34 + var3;
                                 this.f3056 = var35;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -642750464) {
                                    int var53 = 522367580 ^ var49;
                                    return this;
                                 }
                                 break label174;
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -431996470) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (778402684 ^ var49)) {
                              int var10000 = 710252421 ^ var49;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -2030800678 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (382475988 ^ var49)) {
                                 var10000 = 1132296592 ^ var49;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 367292554 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (412620943 ^ var49)) {
                                    var10000 = 1491780515 ^ var49;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1865193397
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1726139003 ^ var49)) {
                                       var10000 = 775823921 ^ var49;
                                       throw new IllegalAccessException();
                                    }
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 546432674) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (133898780 ^ var49)) {
                           int var60 = 578725079 ^ var49;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -642750464 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (925762452 ^ var49)) {
                              var60 = 604101643 ^ var49;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -1007230968) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (142454806 ^ var49)) {
                        int var58 = 126967742 ^ var49;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -404411869 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (471053381 ^ var49)) {
                           var58 = 1648767796 ^ var49;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -277840600) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != (2097049410 ^ var49));

               int var57 = 903897080 ^ var49;
               throw new IOException("double");
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1036558083) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != (654535887 ^ var49));

            int var62 = 2035397720 ^ var49;
            throw new IllegalAccessException("double");
         }

         String var39 = blcficqakn(m3228(), var49);
         StringIndexOutOfBoundsException var23 = new StringIndexOutOfBoundsException(var39);
         throw var23;
      }

      String var40 = blcficqakn(m3229(), var49);
      StringIndexOutOfBoundsException var24 = new StringIndexOutOfBoundsException(var40);
      throw var24;
   }

   public C13 append(C13 var1) {
      int var10 = 1447578343;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1304275142) {
         byte var4 = 0;
         int var7 = StringUtils.length(var1);
         return this.append(var1, var4, var7);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -978100999) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1847669045
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1304275142
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 761691693
         );

         throw new RuntimeException();
      }
   }

   public C13 append(C13 var1, int var2, int var3) {
      int var47;
      label199: {
         label177: {
            label176: {
               label192: {
                  label185: {
                     var47 = 842753299;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1847908199) {
                        var47 = 1476171155;
                        if (var1 == null) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1075532646) {
                              return this.appendNull();
                           }
                           break label185;
                        }

                        var47 = m3245(var47, 2120120030);
                        if (var2 < (698540877 ^ var47)) {
                           var47 = m3245(var47, 1544613909);
                           break label199;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1293359721) {
                           break label185;
                        }

                        var47 = 1754596718 ^ var47;
                        int var27 = var1.length();
                        if (var2 > var27) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 163524890) {
                              var47 = 881194363 ^ var47;
                              break label199;
                           }
                           break label192;
                        }

                        label170:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                              case 240913620:
                                 var47 ^= 1653103889;
                                 break label170;
                              case 599093255:
                                 break;
                              case 1046905958:
                              default:
                                 break label192;
                              case 1883901209:
                                 break label170;
                           }
                        }

                        if (var3 >= (599767858 ^ var47)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 503175569) {
                              break label176;
                           }

                           var47 = 1407221570 ^ var47;
                           int var16 = var2 + var3;
                           int var30 = var1.length();
                           if (var16 > var30) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -2097273981) {
                                 var47 = 1935562288 ^ var47;
                                 break label177;
                              }
                              break label185;
                           }

                           var47 ^= 1469822008;
                           if (var3 <= (667185224 ^ var47)) {
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                                    case 80074920:
                                    default:
                                       break label185;
                                    case 218938959:
                                       int var53 = 1022164390 ^ var47;
                                       return this;
                                    case 567187301:
                                       break;
                                    case 1567135149:
                                       return this;
                                 }
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1042514497) {
                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -649826448) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1972727672 ^ var47)) {
                                    int var51 = 619988143 ^ var47;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1042514497
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1408042747 ^ var47)) {
                                       var51 = 1324020154 ^ var47;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }

                           var47 = 1863877210 ^ var47;
                           int var9 = this.length();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1189580946) {
                              var47 ^= 1469201794;
                              int var32 = var9 + var3;
                              this.ensureCapacity(var32);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -92898176) {
                                 break label192;
                              }

                              var47 ^= 1131508324;
                              int var38 = var2 + var3;
                              char[] var42 = this.f3052;
                              var1.getChars(var2, var38, var42, var9);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -503451742) {
                                 break label176;
                              }

                              var47 ^= 152643065;
                              int var34 = this.f3056;
                              int var35 = var34 + var3;
                              this.f3056 = var35;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1456160662) {
                                 int var50 = 1309545955 ^ var47;
                                 return this;
                              }
                           }
                        } else {
                           label163:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                                 case 88299791:
                                    var47 ^= 549333362;
                                    break label177;
                                 case 339434866:
                                 default:
                                    break label163;
                                 case 1408338247:
                                    break;
                                 case 1759539074:
                                    break label177;
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1847908199) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (181943305 ^ var47)) {
                           int var10000 = 1599811832 ^ var47;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1189580946 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (2090456587 ^ var47)) {
                              var10000 = 1091782248 ^ var47;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1456160662 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (866184152 ^ var47)) {
                                 var10000 = 1900770815 ^ var47;
                                 throw new IllegalAccessException();
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1075532646) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1501888221 ^ var47)) {
                        int var59 = 1175902626 ^ var47;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1293359721 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1438501982 ^ var47)) {
                           var59 = 1991668301 ^ var47;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -2097273981 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (271800492 ^ var47)) {
                              var59 = 603149941 ^ var47;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 180732945 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1303195650 ^ var47)) {
                                 var59 = 1179734728 ^ var47;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -92898176) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1166167277 ^ var47)) {
                     int var56 = 236320067 ^ var47;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1383032125 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (75300017 ^ var47)) {
                        var56 = 2118969971 ^ var47;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 163524890 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (370952374 ^ var47)) {
                           var56 = 789223889 ^ var47;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 503175569) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (2033099138 ^ var47)) {
                  int var54 = 1484381504 ^ var47;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -503451742 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1562461408 ^ var47)) {
                     var54 = 51853741 ^ var47;
                     throw new IOException("double");
                  }
               }
            }
         }

         String var6 = blcficqakn(m3231(), var47);
         StringIndexOutOfBoundsException var17 = new StringIndexOutOfBoundsException(var6);
         throw var17;
      }

      String var40 = blcficqakn(m3230(), var47);
      StringIndexOutOfBoundsException var26 = new StringIndexOutOfBoundsException(var40);
      throw var26;
   }

   public C13 appendAll(Iterable<?> var1) {
      int var17 = 1397226876;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1707086878) {
         var17 = 1312521930;
         if (var1 != null) {
            label170: {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1910240850) {
                  var17 = 1634404144;
                  Iterator var4 = var1.iterator();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 190331267) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 190331267) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1367244364
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -873173429
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1930403641
                     );

                     throw new RuntimeException("double");
                  }

                  var17 = 256288366;

                  label149:
                  while (true) {
                     if (var4.hasNext() == (256288366 ^ var17)) {
                        m3245(var17, 1647053903);
                        return this;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 2050306928) {
                        break;
                     }

                     var17 ^= 374472838;
                     Object var5 = var4.next();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -928696512) {
                        break label170;
                     }

                     var17 = 999482847 ^ var17;
                     this.append(var5);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 338827705) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 338827705) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != (2095607581 ^ var17));

                        int var25 = 926944635 ^ var17;
                        throw new IOException("double");
                     }

                     var17 = 1671828640 ^ var17;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 151174330) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 151174330) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != (233192101 ^ var17));

                        int var24 = 1020010916 ^ var17;
                        throw new IOException("double");
                     }

                     var17 = 1925773127 ^ var17;

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17) != 76711035) {
                           throw null;
                        }

                        throw new IllegalAccessException();
                     } catch (IllegalAccessException var18) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var17)) {
                           case -1622866303:
                              var17 = 700144162 ^ var17;
                              break;
                           case -873173429:
                              var17 = m3245(var17, 1663924027);
                              break;
                           default:
                              throw new IllegalAccessException("Error in hash");
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -761276528) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -761276528) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != (1213085678 ^ var17));

                           int var10000 = 1888634068 ^ var17;
                           throw new RuntimeException("double");
                        }

                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                              case 50506855:
                                 var17 ^= 353721500;
                                 continue label149;
                              case 214429934:
                                 break;
                              case 1072317668:
                              default:
                                 break label170;
                              case 1747662962:
                                 continue label149;
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1910240850) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (910067145 ^ var17)) {
                     int var27 = 802605334 ^ var17;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 2050306928 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (250176766 ^ var17)) {
                        var27 = 1913848692 ^ var17;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -928696512) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != (1185541106 ^ var17));

            int var26 = 2111246588 ^ var17;
            throw new RuntimeException("double");
         } else {
            return this;
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1800753419) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1689146110
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1622866303
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 855882741
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1707086878
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 875531717
         );

         throw new RuntimeException();
      }
   }

   public C13 appendAll(Iterator<?> var1) {
      int var12 = 820920653;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -2022569367) {
         var12 = 1958078675;
         if (var1 == null) {
            m3245(var12, 497241770);
            return this;
         }

         label99:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1515239781) {
            var12 = 1520457707;

            label96:
            while (var1.hasNext() != (1520457707 ^ var12)) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -721240230) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -721240230) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != (1429194735 ^ var12));

                  int var20 = 2147118862 ^ var12;
                  throw new RuntimeException("double");
               }

               var12 = 1634407740 ^ var12;
               Object var9 = var1.next();
               this.append(var9);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -564521287) {
                  break label99;
               }

               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12)) {
                     case 64612939:
                        var12 ^= 1916637297;
                     case 211887907:
                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12) != 256799191) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var13) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var12)) {
                              case -1271658471:
                                 var12 = 221064139 ^ var12;
                                 break;
                              case 1337365810:
                                 var12 = 1918728302 ^ var12;
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -581085631) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -581085631) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != (826662140 ^ var12));

                              int var16 = 1861966260 ^ var12;
                              throw new IllegalAccessException("double");
                           }

                           var12 = 1628175651 ^ var12;
                           continue label96;
                        }
                     case 1302247199:
                        break;
                     case 2141292004:
                     default:
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1219834827) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != (205438828 ^ var12));

                        int var10000 = 844251078 ^ var12;
                        throw new IllegalAccessException("double");
                  }
               }
            }

            m3245(var12, 867627410);
            return this;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1515239781) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1030908987 ^ var12)) {
            int var17 = 513060795 ^ var12;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -2022569367 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (267576074 ^ var12)) {
               var17 = 516595465 ^ var12;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -564521287 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (88825802 ^ var12)) {
                  var17 = 826838131 ^ var12;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public <T> C13 appendAll(T... var1) {
      int var24;
      label172: {
         label171: {
            label170: {
               var24 = 1077951111;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 33674298) {
                  var24 = 1488098265;
                  if (var1 == null) {
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var24)) {
                           case 198813382:
                           case 1463368441:
                              return this;
                           case 635161747:
                              break;
                           case 1847913377:
                           default:
                              break label170;
                        }
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -980115766) {
                     var24 = 1372317261;
                     if (var1.length <= 0) {
                        m3245(var24, 643054933);
                        return this;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1906363798) {
                        break label171;
                     }

                     var24 = 498485564;
                     Object[] var4 = var1;
                     int var5 = var1.length;
                     int var6 = 0;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -307082784) {
                        break label171;
                     }

                     var24 = 1120811743;

                     label165:
                     while (true) {
                        if (var6 >= var5) {
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var24)) {
                                 case 24105182:
                                    int var28 = 894558663 ^ var24;
                                    return this;
                                 case 533263675:
                                 default:
                                    break label172;
                                 case 1221594299:
                                    break;
                                 case 1998924509:
                                    return this;
                              }
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 376559354) {
                           break label171;
                        }

                        var24 ^= 547551447;
                        Object var7 = var4[var6];
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 325455939) {
                           break label170;
                        }

                        var24 ^= 1227915962;
                        this.append(var7);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1524762001) {
                           break label172;
                        }

                        var24 ^= 1614824261;
                        var6 += 1260127222 ^ var24;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1491083194) {
                           break label171;
                        }

                        label142:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var24)) {
                              case 25562290:
                                 var24 ^= 303070248;
                                 break label142;
                              case 762232055:
                                 break;
                              case 1501824761:
                                 break label142;
                              case 2079932418:
                              default:
                                 break label171;
                           }
                        }

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var24) != 210267852) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var25) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var24)) {
                              case -2087288646:
                                 var24 = m3245(var24, 1034392041);
                                 break;
                              case -932970758:
                                 var24 ^= 886652449;
                                 break;
                              default:
                                 throw new IOException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1856638963) {
                              break label171;
                           }

                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var24)) {
                                 case 80560649:
                                    var24 ^= 790330145;
                                    continue label165;
                                 case 904168966:
                                    break;
                                 case 1407348971:
                                 default:
                                    break label165;
                                 case 1679975825:
                                    continue label165;
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 33674298) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1993264451 ^ var24)) {
                     int var10000 = 544376145 ^ var24;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -980115766 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (758022846 ^ var24)) {
                        var10000 = 1512736318 ^ var24;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 325455939) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (920181918 ^ var24)) {
                  int var36 = 869839701 ^ var24;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1124149053 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (374781833 ^ var24)) {
                     var36 = 2028889618 ^ var24;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1491083194) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (2039703407 ^ var24)) {
               int var29 = 2025784128 ^ var24;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -932970758 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (2002828774 ^ var24)) {
                  var29 = 1579959324 ^ var24;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 376559354 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1678403463 ^ var24)) {
                     var29 = 455999286 ^ var24;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1856638963 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (913658782 ^ var24)) {
                        var29 = 1691013369 ^ var24;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1906363798 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (962429549 ^ var24)) {
                           var29 = 467052498 ^ var24;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -307082784 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1173500802 ^ var24)) {
                              var29 = 1018074198 ^ var24;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -2087288646 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1720777259 ^ var24)) {
                                 var29 = 1870286589 ^ var24;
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

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1524762001) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != (68967712 ^ var24));

      int var27 = 454857231 ^ var24;
      throw new IllegalAccessException("double");
   }

   private void m3211(int var1) {
      int var32 = 1426843645;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1470152726) {
         var32 = 390938607;
         char[] var5 = this.f3052;
         int var26 = var1 + 1;
         var5[var1] = 'f';
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1167458440) {
            var32 = 1276813697;
            char[] var7 = this.f3052;
            int var27 = var26 + 1;
            var7[var26] = 'a';
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 1624574986) {
               var32 = 428354016;
               char[] var9 = this.f3052;
               int var28 = var27 + 1;
               var9[var27] = 'l';
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -868135168) {
                  var32 = 963573792;
                  char[] var11 = this.f3052;
                  int var29 = var28 + 1;
                  var11[var28] = 's';
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -881344255) {
                     var32 = 73156677;
                     char[] var13 = this.f3052;
                     var13[var29] = 'e';
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 585253416) {
                        var32 = 1319310327;
                        int var19 = this.f3056;
                        int var25 = f3050;
                        int var20 = var19 + var25;
                        this.f3056 = var20;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 1964548026) {
                           return;
                        }
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -881344255) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (394976708 ^ var32)) {
            int var10000 = 377561407 ^ var32;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1470152726 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1780072671 ^ var32)) {
               var10000 = 1981291524 ^ var32;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -868135168 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (65297792 ^ var32)) {
                  var10000 = 651257347 ^ var32;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -398990862 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (57621446 ^ var32)) {
                     var10000 = 1936650712 ^ var32;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 585253416 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (71056 ^ var32)) {
                        var10000 = 1367657532 ^ var32;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1167458440 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1129904317 ^ var32)) {
                           var10000 = 1724623054 ^ var32;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 1624574986 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (606947846 ^ var32)) {
                              var10000 = 39515411 ^ var32;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 1964548026 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1852036828 ^ var32)) {
                                 var10000 = 363020184 ^ var32;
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

   public C13 appendFixedWidthPadLeft(int var1, int var2, char var3) {
      int var12 = 1971862577;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1404968565) {
         String var9 = String.valueOf(var1);
         return this.appendFixedWidthPadLeft(var9, var2, var3);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1404968565) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 861146129
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 507219001
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1999274328
         );

         throw new IllegalAccessException();
      }
   }

   public C13 appendFixedWidthPadLeft(Object var1, int var2, char var3) {
      int var63;
      label404: {
         label403: {
            label402: {
               label401: {
                  label400: {
                     label399: {
                        label398: {
                           var63 = 1539809114;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == -566428974) {
                              var63 = 1009464397;
                              if (var2 <= 0) {
                                 m3245(var63, 1096825781);
                                 return this;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -514219415) {
                                 break label398;
                              }

                              var63 = 1685396383;
                              int var35 = this.f3056;
                              int var36 = var35 + var2;
                              this.ensureCapacity(var36);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 598269179) {
                                 break label399;
                              }

                              var63 = 1481218975;
                              String var34;
                              if (var1 != null) {
                                 var63 = 945362282;
                                 var34 = var1.toString();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -1027036335) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -1027036335) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 728227673);

                                    throw new IllegalAccessException("double");
                                 }

                                 var63 = 1583524800;
                              } else {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -1035150086) {
                                    break label402;
                                 }

                                 var63 = 833964381;
                                 var34 = this.getNullText();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -1918219543) {
                                    break label401;
                                 }

                                 label392:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var63)) {
                                       case 5181329:
                                          var63 = 1253604252;
                                          break label392;
                                       case 505734999:
                                          break;
                                       case 1249468430:
                                       default:
                                          break label401;
                                       case 1474929185:
                                          break label392;
                                    }
                                 }

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var63) != 12920262) {
                                       throw null;
                                    }

                                    throw new IOException();
                                 } catch (IOException var65) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var63)) {
                                       case 619047763:
                                          var63 = m3245(var63, 230927780);
                                          break;
                                       case 1438899426:
                                          var63 ^= 602368850;
                                          break;
                                       default:
                                          throw new IllegalAccessException("Error in hash");
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 1257801331) {
                                    break label401;
                                 }

                                 label384:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var63)) {
                                       case 203971024:
                                          var63 ^= 926792462;
                                          break label384;
                                       case 338173421:
                                       default:
                                          break label404;
                                       case 1196373720:
                                          break;
                                       case 1485454241:
                                          break label384;
                                    }
                                 }
                              }

                              String var10 = var34;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == -216703486) {
                                 var63 ^= 669748438;
                                 if (var34 == null) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -867616589) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -867616589) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != (692485885 ^ var63));

                                       int var77 = 835521026 ^ var63;
                                       throw new IllegalAccessException("double");
                                    }

                                    var63 ^= 733490728;
                                    var10 = blcficqakn(m3232(), var63);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -1853339150) {
                                       break label401;
                                    }

                                    var63 ^= 755508919;
                                 } else {
                                    label371:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var63)) {
                                          case 192528947:
                                             var63 ^= 112199839;
                                             break label371;
                                          case 509092046:
                                          default:
                                             break label400;
                                          case 810883788:
                                             break;
                                          case 983669760:
                                             break label371;
                                       }
                                    }
                                 }

                                 int var11 = var10.length();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -104235957) {
                                    break label401;
                                 }

                                 var63 ^= 1163851668;
                                 if (var11 >= var2) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -750862103) {
                                       break label404;
                                    }

                                    var63 = 1137869784 ^ var63;
                                    int var39 = var11 - var2;
                                    char[] var54 = this.f3052;
                                    int var57 = this.f3056;
                                    var10.getChars(var39, var11, var54, var57);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -844440021) {
                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 1438899426) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (1891382648 ^ var63)) {
                                             int var89 = 1084101149 ^ var63;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == -844440021
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (1293670821 ^ var63)) {
                                                var89 = 1579999690 ^ var63;
                                                throw new IllegalAccessException("double");
                                             }
                                          }
                                       }
                                    }

                                    label346:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var63)) {
                                          case 198121592:
                                             var63 ^= 1361147478;
                                             break label346;
                                          case 596268675:
                                             break;
                                          case 670924528:
                                             break label346;
                                          case 2140428284:
                                          default:
                                             break label398;
                                       }
                                    }

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var63) != 245313752) {
                                          throw null;
                                       }

                                       throw new RuntimeException();
                                    } catch (RuntimeException var64) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var63)) {
                                          case 110044954:
                                             var63 = 166029034 ^ var63;
                                             break;
                                          case 1151429785:
                                             var63 = m3245(var63, 1637920666);
                                             break;
                                          default:
                                             throw new RuntimeException("Error in hash");
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 1235488842) {
                                       break label403;
                                    }

                                    var63 = 1838756017 ^ var63;
                                 } else {
                                    var63 = m3245(var63, 35731764);
                                    int var12 = var2 - var11;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -1036580535) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -1036580535) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != (1627714612 ^ var63));

                                       int var85 = 2009030725 ^ var63;
                                       throw new IllegalAccessException("double");
                                    }

                                    var63 = 1819241071 ^ var63;
                                    int var13 = (byte)(1412008774 ^ var63);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -1588831694) {
                                       break label400;
                                    }

                                    var63 = 102521389 ^ var63;

                                    while (var13 < var12) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -1850832038) {
                                          break label402;
                                       }

                                       var63 = 1669428259 ^ var63;
                                       char[] var32 = this.f3052;
                                       int var46 = this.f3056;
                                       int var47 = var46 + var13;
                                       var32[var47] = var3;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -1918555583) {
                                          break label403;
                                       }

                                       var63 = 551318134 ^ var63;
                                       var13 += 292083519 ^ var63;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -1958299152) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -1958299152) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != (470400983 ^ var63));

                                          int var79 = 1150364850 ^ var63;
                                          throw new RuntimeException("double");
                                       }

                                       var63 = 70607910 ^ var63;

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var63) != 157654947) {
                                             throw null;
                                          }

                                          throw new RuntimeException();
                                       } catch (RuntimeException var66) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var63)) {
                                             case -1427269440:
                                                var63 = m3245(var63, 941260657);
                                                break;
                                             case 1415916633:
                                                var63 = 130771426 ^ var63;
                                                break;
                                             default:
                                                throw new IOException("Error in hash");
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 1782473545) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 1782473545) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != (991117122 ^ var63));

                                             int var78 = 1522128806 ^ var63;
                                             throw new IllegalAccessException("double");
                                          }

                                          var63 = m3245(var63, 2138184962);
                                       }
                                    }

                                    label336:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var63)) {
                                          case 11852591:
                                             break;
                                          case 256382858:
                                             var63 ^= 1434275115;
                                          case 324696464:
                                             byte var44 = (byte)(122199104 ^ var63);
                                             char[] var56 = this.f3052;
                                             int var59 = this.f3056;
                                             int var60 = var59 + var12;
                                             var10.getChars(var44, var11, var56, var60);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 977592832) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 977592832) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != (2052745300 ^ var63));

                                                int var82 = 195657750 ^ var63;
                                                throw new IllegalAccessException("double");
                                             }

                                             var63 = 602222328 ^ var63;
                                             break label336;
                                          case 1119528670:
                                          default:
                                             break label399;
                                       }
                                    }
                                 }

                                 int var40 = this.f3056;
                                 int var41 = var40 + var2;
                                 this.f3056 = var41;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == 627938753) {
                                    int var86 = 1508293952 ^ var63;
                                    return this;
                                 }
                                 break label401;
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 1151429785) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (362569681 ^ var63)) {
                                 int var10000 = 142726017 ^ var63;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == -216703486 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (470154794 ^ var63)) {
                                    var10000 = 1588812020 ^ var63;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == -566428974
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (1752187404 ^ var63)) {
                                       var10000 = 892075408 ^ var63;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -514219415) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (536244183 ^ var63)) {
                              int var101 = 1208130621 ^ var63;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == 1415916633 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (507074232 ^ var63)) {
                                 var101 = 838782341 ^ var63;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 598269179) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (2055633502 ^ var63)) {
                           int var98 = 1729415559 ^ var63;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == -363298877 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (884730322 ^ var63)) {
                              var98 = 205103942 ^ var63;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == 110044954 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (1987674608 ^ var63)) {
                                 var98 = 1327841566 ^ var63;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -1427269440) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (364254946 ^ var63)) {
                        int var83 = 61298335 ^ var63;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == -1588831694 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (675799202 ^ var63)) {
                           var83 = 1064589384 ^ var63;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != 1257801331) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (888319454 ^ var63)) {
                     int var92 = 2020165996 ^ var63;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == -1853339150 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (2113559554 ^ var63)) {
                        var92 = 161880278 ^ var63;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == -104235957 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (2035393989 ^ var63)) {
                           var92 = 536098741 ^ var63;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == 619047763 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (48895819 ^ var63)) {
                              var92 = 1236545374 ^ var63;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == -1918219543 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (964192215 ^ var63)) {
                                 var92 = 1751133462 ^ var63;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == 627938753 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (1261282332 ^ var63)) {
                                    var92 = 892461864 ^ var63;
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
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -1035150086) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (1038766834 ^ var63)) {
                  int var80 = 672573718 ^ var63;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == -1850832038 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (1208705041 ^ var63)) {
                     var80 = 613605081 ^ var63;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -1918555583) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (140414011 ^ var63)) {
               int var87 = 387594422 ^ var63;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == 1235488842 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) == (1243103156 ^ var63)) {
                  var87 = 1442399512 ^ var63;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != -750862103) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var63) != (727291497 ^ var63));

      int var91 = 597810814 ^ var63;
      throw new IOException("double");
   }

   public C13 appendFixedWidthPadRight(int var1, int var2, char var3) {
      int var12 = 1728264744;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 941216067) {
         String var9 = String.valueOf(var1);
         return this.appendFixedWidthPadRight(var9, var2, var3);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 941216067) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 429344626
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1255144201
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1571050999
         );

         throw new IOException();
      }
   }

   public C13 appendFixedWidthPadRight(Object var1, int var2, char var3) {
      int var61 = 2000806908;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1173413917) {
         var61 = 1575237890;
         if (var2 > 0) {
            label387: {
               label386: {
                  label385: {
                     label432: {
                        label383: {
                           label382: {
                              label381: {
                                 label411: {
                                    label328:
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -282998766) {
                                       var61 = 1323916747;
                                       int var34 = this.f3056;
                                       int var35 = var34 + var2;
                                       this.ensureCapacity(var35);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 2001399386) {
                                          break label411;
                                       }

                                       var61 = 774076302;
                                       String var17;
                                       if (var1 == null) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1897643121) {
                                             break label381;
                                          }

                                          var61 = 1339359798;
                                          var17 = this.getNullText();
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 2124943794) {
                                             break label385;
                                          }

                                          label374:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                                                case 179108765:
                                                   var61 = 1435720507;
                                                   break label374;
                                                case 534790983:
                                                   break;
                                                case 914271313:
                                                   break label374;
                                                case 2107351490:
                                                default:
                                                   break label382;
                                             }
                                          }

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61) != 97375569) {
                                                throw null;
                                             }

                                             throw new IllegalAccessException();
                                          } catch (IllegalAccessException var63) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var61)) {
                                                case -1399137830:
                                                   var61 ^= 1695403448;
                                                   break;
                                                case -912652142:
                                                   var61 ^= 1773000593;
                                                   break;
                                                default:
                                                   throw new IllegalAccessException("Error in hash");
                                             }
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -2064337895) {
                                             break label432;
                                          }

                                          var61 ^= 1469593217;
                                       } else {
                                          var61 = 1058548716;
                                          var17 = var1.toString();
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -121544863) {
                                             break label381;
                                          }

                                          var61 = 1728487426;
                                       }

                                       String var9 = var17;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 942997523) {
                                          break label382;
                                       }

                                       var61 ^= 1116636315;
                                       if (var17 == null) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 742466761) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 742466761) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (851747488 ^ var61));

                                             int var10000 = 1380191054 ^ var61;
                                             throw new IOException("double");
                                          }

                                          var61 = 1112699341 ^ var61;
                                          var9 = blcficqakn(m3233(), var61);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1053993635) {
                                             break label387;
                                          }

                                          var61 = 802804332 ^ var61;
                                       } else {
                                          label365:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                                                case 146269024:
                                                   var61 ^= 1837867937;
                                                   break label365;
                                                case 1735969722:
                                                   break;
                                                case 1864041287:
                                                   break label365;
                                                case 2037816878:
                                                default:
                                                   break label383;
                                             }
                                          }
                                       }

                                       int var10 = var9.length();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1075591618) {
                                          break label432;
                                       }

                                       var61 ^= 1259609036;
                                       if (var10 >= var2) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 415033248) {
                                             break label381;
                                          }

                                          var61 ^= 240584821;
                                          byte var37 = (byte)(222336129 ^ var61);
                                          char[] var53 = this.f3052;
                                          int var56 = this.f3056;
                                          var9.getChars(var37, var2, var53, var56);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1778689032) {
                                             break label382;
                                          }

                                          var61 = 1976702369 ^ var61;

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61) != 161194684) {
                                                throw null;
                                             }

                                             throw new RuntimeException();
                                          } catch (RuntimeException var62) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var61)) {
                                                case -996931325:
                                                   var61 = m3245(var61, 2051177140);
                                                   break;
                                                case 708521723:
                                                   var61 = 1737989707 ^ var61;
                                                   break;
                                                default:
                                                   throw new IllegalAccessException("Error in hash");
                                             }
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 378002592) {
                                             break label383;
                                          }

                                          label322:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                                                case 44296458:
                                                   var61 ^= 1231961097;
                                                   break label322;
                                                case 727041179:
                                                   break;
                                                case 1874008595:
                                                default:
                                                   break label386;
                                                case 1879683426:
                                                   break label322;
                                             }
                                          }
                                       } else {
                                          label355:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                                                case 48635955:
                                                   var61 ^= 1336366557;
                                                   break label355;
                                                case 156935864:
                                                default:
                                                   break label385;
                                                case 522336941:
                                                   break label355;
                                                case 1102486895:
                                             }
                                          }

                                          int var11 = var2 - var10;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1703299402) {
                                             break label386;
                                          }

                                          var61 ^= 623070569;
                                          byte var41 = (byte)(1771275328 ^ var61);
                                          char[] var55 = this.f3052;
                                          int var58 = this.f3056;
                                          var9.getChars(var41, var10, var55, var58);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1285300739) {
                                             break label328;
                                          }

                                          var61 = 2070274761 ^ var61;
                                          int var12 = (byte)(318137993 ^ var61);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1749863352) {
                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1749863352) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (28775639 ^ var61)) {
                                                   int var75 = 1084436377 ^ var61;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -996931325
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1978117346 ^ var61)) {
                                                      var75 = 2034716696 ^ var61;
                                                      throw new RuntimeException("double");
                                                   }
                                                }
                                             }
                                          }

                                          for (var61 = 311681746 ^ var61; var12 < var11; var61 = m3245(var61, 715650896)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 53224152) {
                                                break label381;
                                             }

                                             var61 = 1598900292 ^ var61;
                                             char[] var32 = this.f3052;
                                             int var44 = this.f3056;
                                             int var45 = var44 + var10;
                                             int var46 = var45 + var12;
                                             var32[var46] = var3;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -112828166) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -112828166) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (1694175852 ^ var61));

                                                int var74 = 1747034927 ^ var61;
                                                throw new RuntimeException("double");
                                             }

                                             var61 = 1763849845 ^ var61;
                                             var12 += 906689131 ^ var61;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1336421551) {
                                                break label382;
                                             }

                                             label315:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                                                   case 146109223:
                                                      var61 ^= 952504513;
                                                      break label315;
                                                   case 1540241601:
                                                   default:
                                                      break label411;
                                                   case 2038055855:
                                                      break;
                                                   case 2071621133:
                                                      break label315;
                                                }
                                             }

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61) != 212666471) {
                                                   throw null;
                                                }

                                                throw new RuntimeException();
                                             } catch (RuntimeException var64) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var61)) {
                                                   case 987203586:
                                                      var61 = m3245(var61, 1838711307);
                                                      break;
                                                   case 1986483544:
                                                      var61 = 604936608 ^ var61;
                                                      break;
                                                   default:
                                                      throw new IOException("Error in hash");
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1444124761) {
                                                   break label387;
                                                }
                                             }
                                          }

                                          label335:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                                                case 6237296:
                                                   var61 ^= 1272660934;
                                                   break label335;
                                                case 253101115:
                                                default:
                                                   break label328;
                                                case 1453104853:
                                                   break label335;
                                                case 1467832800:
                                             }
                                          }
                                       }

                                       int var38 = this.f3056;
                                       int var39 = var38 + var2;
                                       this.f3056 = var39;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1576418538) {
                                          int var81 = 1553966302 ^ var61;
                                          return this;
                                       }
                                       break label381;
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1285300739) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1392383927 ^ var61)) {
                                          int var77 = 1169115953 ^ var61;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -282998766
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1000308681 ^ var61)) {
                                             var77 = 2055318410 ^ var61;
                                             throw new IOException("double");
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 987203586) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (5383924 ^ var61)) {
                                       int var94 = 865720886 ^ var61;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 2001399386
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1819902927 ^ var61)) {
                                          var94 = 1360632941 ^ var61;
                                          throw new IOException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 53224152) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1099462844 ^ var61)) {
                                    int var89 = 449729552 ^ var61;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1897643121
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1184851578 ^ var61)) {
                                       var89 = 165650601 ^ var61;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 415033248
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (788240786 ^ var61)) {
                                          var89 = 1285212440 ^ var61;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1576418538
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (381428580 ^ var61)) {
                                             var89 = 1626065741 ^ var61;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -121544863
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1042550488 ^ var61)) {
                                                var89 = 1718271453 ^ var61;
                                                throw new RuntimeException();
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 942997523) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1774911744 ^ var61)) {
                                 int var85 = 1826368407 ^ var61;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1190454760 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (850135082 ^ var61)
                                    )
                                  {
                                    var85 = 1543329105 ^ var61;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1778689032
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1440253033 ^ var61)) {
                                       var85 = 1018566677 ^ var61;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1336421551
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (235464127 ^ var61)) {
                                          var85 = 1323797319 ^ var61;
                                          throw new IOException("double");
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 378002592) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (1600500821 ^ var61));

                        int var82 = 1704161501 ^ var61;
                        throw new IllegalAccessException("double");
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1075591618) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (997644236 ^ var61)) {
                           int var83 = 1846792787 ^ var61;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -2064337895 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1310918542 ^ var61)) {
                              var83 = 1126813437 ^ var61;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 2124943794) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1238878624 ^ var61)) {
                        int var70 = 1471338114 ^ var61;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 708521723 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1161375403 ^ var61)) {
                           var70 = 1666316644 ^ var61;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1399137830) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1497475037 ^ var61)) {
                     int var79 = 226744802 ^ var61;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1703299402 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1511191090 ^ var61)) {
                        var79 = 1878506351 ^ var61;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1053993635) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (378282367 ^ var61)) {
                  int var72 = 1534307134 ^ var61;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1444124761 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (490162141 ^ var61)) {
                     var72 = 666294139 ^ var61;
                     throw new IOException("double");
                  }
               }
            }
         } else {
            return this;
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1173413917) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1063465455);

         throw new IllegalAccessException("double");
      }
   }

   public C13 appendln(boolean var1) {
      int var8 = 335924551;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1607570888) {
         return this.append(var1).appendNewLine();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1607570888) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1267295638
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -56314814
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 2007164686
         );

         throw new IllegalAccessException();
      }
   }

   public C13 appendln(char var1) {
      int var8 = 919089122;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1237221615) {
         return this.append(var1).appendNewLine();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1237221615) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 47106358
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -510211600
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 523457694
         );

         throw new IOException();
      }
   }

   public C13 appendln(char[] var1) {
      int var8 = 1511853990;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -790069966) {
         return this.append(var1).appendNewLine();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1705149710) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 312185327
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -790069966
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 826804351
         );

         throw new IOException();
      }
   }

   public C13 appendln(char[] var1, int var2, int var3) {
      int var12 = 1478697880;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1055318846) {
         return this.append(var1, var2, var3).appendNewLine();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 576931466) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 607636824
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1055318846
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 46994820
         );

         throw new IllegalAccessException();
      }
   }

   public C13 appendln(double var1) {
      int var10 = 1651510108;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 327178979) {
         return this.append(var1).appendNewLine();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 327178979) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1270889927
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1930598985
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1702991911
         );

         throw new RuntimeException();
      }
   }

   public C13 appendln(float var1) {
      int var8 = 336582322;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1602308720) {
         return this.append(var1).appendNewLine();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1602308720) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1359322260
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 558515602
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1024998204
         );

         throw new RuntimeException();
      }
   }

   public C13 appendln(int var1) {
      int var8 = 1758592244;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1183836067) {
         return this.append(var1).appendNewLine();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1183836067) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 685657242
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 804097185
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1115901918
         );

         throw new IOException();
      }
   }

   public C13 appendln(long var1) {
      int var10 = 850079705;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1789296951) {
         return this.append(var1).appendNewLine();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1489797320) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 710182855
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1789296951
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 701319663
         );

         throw new IOException();
      }
   }

   public C13 appendln(Object var1) {
      int var8 = 331831643;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1640314152) {
         return this.append(var1).appendNewLine();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1250770758) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 98550372
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1640314152
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1252857073
         );

         throw new IllegalAccessException();
      }
   }

   public C13 appendln(String var1) {
      int var8 = 1649464594;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 310814867) {
         return this.append(var1).appendNewLine();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -944514334) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 758803185
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 310814867
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 943526582
         );

         throw new IllegalAccessException();
      }
   }

   public C13 appendln(String var1, int var2, int var3) {
      int var12 = 1297647033;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1791241674) {
         return this.append(var1, var2, var3).appendNewLine();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1791241674) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1944224969
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1201925769
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 476877019
         );

         throw new IllegalAccessException();
      }
   }

   public C13 appendln(String var1, Object... var2) {
      int var10 = 1408220157;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1619140630) {
         return this.append(var1, var2).appendNewLine();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1918068569) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1415271448
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1619140630
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1969384034
         );

         throw new RuntimeException();
      }
   }

   public C13 appendln(StringBuffer var1) {
      int var8 = 369296874;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1340592304) {
         return this.append(var1).appendNewLine();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1340592304) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 2093606150
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1685341319
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1055415972
         );

         throw new IOException();
      }
   }

   public C13 appendln(StringBuffer var1, int var2, int var3) {
      int var12 = 1182386344;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 869156162) {
         return this.append(var1, var2, var3).appendNewLine();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -212631623) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1833234941
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 869156162
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 58976328
         );

         throw new IOException();
      }
   }

   public C13 appendln(StringBuilder var1) {
      int var8 = 1160988148;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 697970594) {
         return this.append(var1).appendNewLine();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -906529999) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1084130054
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 697970594
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 152364435
         );

         throw new RuntimeException();
      }
   }

   public C13 appendln(StringBuilder var1, int var2, int var3) {
      int var12 = 2097088851;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -403158373) {
         return this.append(var1, var2, var3).appendNewLine();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -403158373) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 2070204950
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 732525315
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 754849113
         );

         throw new IOException();
      }
   }

   public C13 appendln(C13 var1) {
      int var8 = 1953238759;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1553959109) {
         return this.append(var1).appendNewLine();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 785001442) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 23080792
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1553959109
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 454643248
         );

         throw new IOException();
      }
   }

   public C13 appendln(C13 var1, int var2, int var3) {
      int var12 = 1954576010;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1543261101) {
         return this.append(var1, var2, var3).appendNewLine();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1543261101) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1824623359
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -437420854
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 624102834
         );

         throw new IOException();
      }
   }

   public C13 appendNewLine() {
      int var13 = 1196990136;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 985986498) {
         var13 = 1721618117;
         if (this.f3053 != null) {
            String var9 = this.f3053;
            return this.append(var9);
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 888043051) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1958137001) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 283890602
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 888043051
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1080270051
            );

            throw new RuntimeException("double");
         }

         var13 = 175869623;
         String var10 = System.lineSeparator();
         this.append(var10);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1406956984) {
            return this;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1427361165) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (391652638 ^ var13)) {
            int var10000 = 837582530 ^ var13;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 985986498 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1410902266 ^ var13)) {
               var10000 = 1787608124 ^ var13;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1406956984 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1963423974 ^ var13)) {
                  var10000 = 260571301 ^ var13;
                  throw new IOException();
               }
            }
         }
      }
   }

   public C13 appendNull() {
      int var10 = 1482971529;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1021129654) {
         var10 = 1733300764;
         if (this.f3054 != null) {
            String var7 = this.f3054;
            return this.append(var7);
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 981504227) {
            return this;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1021129654) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (777143068 ^ var10)) {
            int var10000 = 314586067 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1415398888 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (727497946 ^ var10)) {
               var10000 = 1722203103 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 981504227 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1648738611 ^ var10)) {
                  var10000 = 1218507513 ^ var10;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -781956287 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (2038664299 ^ var10)) {
                     var10000 = 411945297 ^ var10;
                     throw new IOException();
                  }
               }
            }
         }
      }
   }

   public C13 appendPadding(int var1, char var2) {
      int var26;
      label144: {
         var26 = 464795945;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -576599736) {
            var26 = 2037470712;
            if (var1 < 0) {
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var26)) {
                     case 189525985:
                     case 1655030855:
                        return this;
                     case 385106460:
                        break;
                     case 1946188890:
                     default:
                        break label144;
                  }
               }
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -880103485) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -880103485) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 780281080);

               throw new IOException("double");
            }

            var26 = 2106372339;
            int var14 = this.f3056;
            int var15 = var14 + var1;
            this.ensureCapacity(var15);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -328890469) {
               break label144;
            }

            var26 = 1120221600;
            int var6 = 0;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 371838210) {
               var26 = 1089459777;

               label133:
               while (true) {
                  if (var6 >= var1) {
                     int var32 = 1372661706 ^ var26;
                     return this;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 125743626) {
                     break;
                  }

                  var26 ^= 2040724461;
                  char[] var12 = this.f3052;
                  int var18 = this.f3056;
                  byte var21 = (byte)(961359277 ^ var26);
                  int var20 = var18 + var21;
                  this.f3056 = var20;
                  var12[var18] = var2;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -899060383) {
                     break;
                  }

                  var26 ^= 138401023;
                  var6 += 829618514 ^ var26;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1952986471) {
                     break;
                  }

                  label124:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var26)) {
                        case 265220706:
                           var26 ^= 728841718;
                           break label124;
                        case 386457320:
                        default:
                           break label133;
                        case 986356760:
                           break;
                        case 1011855890:
                           break label124;
                     }
                  }

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var26) != 40326908) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var25) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var26)) {
                        case -803330776:
                           var26 = 859001147 ^ var26;
                           break;
                        case 1076437200:
                           var26 = m3245(var26, 557166980);
                           break;
                        default:
                           throw new IOException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1233431793) {
                        break label144;
                     }

                     var26 = m3245(var26, 1776239583);
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -899060383) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (498168251 ^ var26)) {
               int var10000 = 953956628 ^ var26;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -1952986471 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1899015259 ^ var26)) {
                  var10000 = 2044447131 ^ var26;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 371838210 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1814960128 ^ var26)) {
                     var10000 = 1634569360 ^ var26;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -1980265384 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1444282551 ^ var26)) {
                        var10000 = 289439900 ^ var26;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 125743626 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1560516598 ^ var26)) {
                           var10000 = 1084977973 ^ var26;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -576599736 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1786641365 ^ var26)) {
                              var10000 = 365112330 ^ var26;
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
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1076437200) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (254788680 ^ var26)) {
            int var33 = 668683498 ^ var26;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -328890469 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (262867019 ^ var26)) {
               var33 = 772921727 ^ var26;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1233431793 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (349639051 ^ var26)) {
                  var33 = 1155761125 ^ var26;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   public C13 appendSeparator(char var1) {
      int var10 = 2036170090;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -890508461) {
         var10 = 1398605813;
         if (!this.isNotEmpty()) {
            return this;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1696055382) {
            var10 = 65362047;
            this.append(var1);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 522896376) {
               return this;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -890508461) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1966740892 ^ var10)) {
            int var10000 = 343685972 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 522896376 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (554700717 ^ var10)) {
               var10000 = 1657351852 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 452994121 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (315494947 ^ var10)) {
                  var10000 = 1991445735 ^ var10;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1696055382 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1548899471 ^ var10)) {
                     var10000 = 15297826 ^ var10;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      }
   }

   public C13 appendSeparator(char var1, char var2) {
      int var14 = 1236970009;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1305825482) {
         var14 = 671763666;
         if (this.isEmpty()) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1079142033) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1079142033) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1939096316);

               throw new IllegalAccessException("double");
            }

            var14 = 587747113;
            this.append(var2);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 407009609) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 407009609) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1570249501);

               throw new RuntimeException("double");
            }

            var14 = 1717483356;

            try {
               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14) != 106423580) {
                  throw null;
               }

               throw new RuntimeException();
            } catch (RuntimeException var15) {
               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var14)) {
                  case 854964963:
                     var14 = m3245(var14, 1774542139);
                     break;
                  case 1969215097:
                     var14 = m3245(var14, 556798120);
                     break;
                  default:
                     throw new IOException("Error in hash");
               }
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 2095010616) {
               int var23 = 184278825 ^ var14;
               return this;
            }
         } else {
            label121: {
               label100:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14)) {
                     case 227794140:
                        var14 = 2069965182;
                        break label100;
                     case 855156736:
                        break;
                     case 895509541:
                        break label100;
                     case 2054385596:
                     default:
                        break label121;
                  }
               }

               this.append(var1);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -620147725) {
                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1969215097) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (863042494 ^ var14)) {
                        int var18 = 1259699047 ^ var14;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -620147725 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (250212429 ^ var14)) {
                           var18 = 1888518636 ^ var14;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               int var10000 = 2114001968 ^ var14;
               return this;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 2095010616) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1896146666 ^ var14)) {
            int var20 = 831378308 ^ var14;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 721529456 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (27718070 ^ var14)) {
               var20 = 400956709 ^ var14;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1305825482 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (693208592 ^ var14)) {
                  var20 = 282588914 ^ var14;
                  throw new IOException();
               }
            }
         }
      }
   }

   public C13 appendSeparator(char var1, int var2) {
      int var10 = 1696721300;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 688868515) {
         var10 = 499503012;
         if (var2 <= 0) {
            m3245(var10, 576853107);
            return this;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -298943200) {
            var10 = 2025583630;
            this.append(var1);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -975200141) {
               return this;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -46211399) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (142867922 ^ var10)) {
            int var10000 = 1750838851 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -298943200 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1144009948 ^ var10)) {
               var10000 = 1895625686 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 688868515 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1232315176 ^ var10)) {
                  var10000 = 1929432335 ^ var10;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -975200141 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (2129860744 ^ var10)) {
                     var10000 = 288745046 ^ var10;
                     throw new IOException();
                  }
               }
            }
         }
      }
   }

   public C13 appendSeparator(String var1) {
      int var8 = 192013265;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1536106120) {
         return this.appendSeparator(var1, null);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -630336941) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 90859597
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1536106120
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 2040420764
         );

         throw new IOException();
      }
   }

   public C13 appendSeparator(String var1, int var2) {
      int var11 = 248442618;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1987540944) {
         var11 = 1655837946;
         if (var1 != null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 361801683) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 361801683) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 775377282);

               throw new RuntimeException("double");
            }

            var11 = 53535228;
            if (var2 <= 0) {
               return this;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 428281824) {
               var11 = 575954439;
               this.append(var1);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 312668217) {
                  return this;
               }
            }
         } else {
            label54:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
                  case 255420950:
                  case 1369887924:
                     return this;
                  case 376019208:
                     break;
                  case 554835810:
                  default:
                     break label54;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 428281824) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (30289602 ^ var11)) {
               int var10000 = 1453610624 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 312668217 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (887600307 ^ var11)) {
                  var10000 = 2023145504 ^ var11;
                  throw new IOException();
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1987540944) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 138902605);

         throw new IOException("double");
      }
   }

   public C13 appendSeparator(String var1, String var2) {
      int var17;
      label152: {
         label145: {
            var17 = 1154500559;
            label118:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 646069882) {
               var17 = 354044263;
               String var11;
               if (this.isEmpty()) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1462613192) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1462613192) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 959100602);

                     throw new RuntimeException("double");
                  }

                  var17 = 1540190684;
                  var11 = var2;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -563376414) {
                     break label152;
                  }

                  var17 = 1500727996;

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17) != 223295935) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var15) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var17)) {
                        case -879077918:
                           var17 = 411310264;
                           break;
                        case -408191280:
                           var17 = m3245(var17, 74544994);
                           break;
                        default:
                           throw new IOException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1004485184) {
                     break label118;
                  }

                  label132:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                        case 260044640:
                           var17 ^= 546791115;
                           break label132;
                        case 638814723:
                           break;
                        case 891704074:
                        default:
                           break label118;
                        case 1573440537:
                           break label132;
                     }
                  }
               } else {
                  label125:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                        case 149093165:
                           var17 = 1014143895;
                        case 892370879:
                           break label125;
                        case 1250311987:
                           break;
                        case 1918308327:
                        default:
                           break label145;
                     }
                  }

                  var11 = var1;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -476783431) {
                     break label145;
                  }

                  var17 = 73522660 ^ var17;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1063636071) {
                  var17 ^= 145936811;
                  if (var11 == null) {
                     int var27 = 151933398 ^ var17;
                     return this;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -2062762303) {
                     var17 = 1536320961 ^ var17;
                     this.append(var11);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1503629515) {
                        int var26 = 1385968663 ^ var17;
                        return this;
                     }
                     break label152;
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1004485184) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1266740781 ^ var17)) {
                  int var10000 = 701983566 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 646069882 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (68791844 ^ var17)) {
                     var10000 = 1314071017 ^ var17;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -408191280 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (72669205 ^ var17)) {
                        var10000 = 493818370 ^ var17;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -2062762303 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (117612488 ^ var17)) {
                           var10000 = 579364630 ^ var17;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -847368079 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (2002743890 ^ var17)) {
                              var10000 = 723783737 ^ var17;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1063636071 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (880196563 ^ var17)) {
                                 var10000 = 1523572067 ^ var17;
                                 throw new RuntimeException();
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -476783431) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != (375731441 ^ var17));

         int var28 = 343279269 ^ var17;
         throw new RuntimeException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1503629515) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (464019213 ^ var17)) {
            int var24 = 1489623487 ^ var17;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -563376414 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1871665884 ^ var17)) {
               var24 = 674877783 ^ var17;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   public void appendTo(Appendable var1) throws IOException {
      int var51;
      label278: {
         label277: {
            label276: {
               var51 = 413570294;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -986404944) {
                  var51 = 490733071;
                  if (var1 instanceof Writer) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -369102728) {
                        var51 = 382254340;
                        Writer var8 = (Writer)var1;
                        char[] var26 = this.f3052;
                        byte var4 = 0;
                        int var37 = this.f3056;
                        var8.write(var26, var4, var37);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1236932576) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1236932576) {
                              }
                           } while (
                              mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1109016070
                                 || mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -46695528
                                 || mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 741282557
                           );

                           throw new IllegalAccessException("double");
                        }

                        var51 = 1364412598;

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51) != 227610035) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var48) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var51)) {
                              case -1969601102:
                                 var51 = m3245(var51, 1313636195);
                                 break;
                              case 659883865:
                                 var51 = 1789321096;
                                 break;
                              default:
                                 throw new RuntimeException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -117850456) {
                           m3245(var51, 354488237);
                           return;
                        }
                        break label278;
                     }
                     break label276;
                  }

                  var51 = m3245(var51, 1498588325);
                  if (var1 instanceof StringBuilder == (1148017322 ^ var51)) {
                     var51 = 1589355260 ^ var51;
                     if (var1 instanceof StringBuffer != (450295894 ^ var51)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -692600144) {
                           break label276;
                        }

                        var51 ^= 1870064570;
                        StringBuffer var21 = (StringBuffer)var1;
                        char[] var31 = this.f3052;
                        byte var35 = (byte)(1973425132 ^ var51);
                        int var41 = this.f3056;
                        var21.append(var31, var35, var41);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1392468125) {
                           label261:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51)) {
                                 case 20895171:
                                    break;
                                 case 65426233:
                                    var51 ^= 415445963;
                                 case 1496024104:
                                    break label261;
                                 case 1775298861:
                                 default:
                                    break label276;
                              }
                           }

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51) != 66085672) {
                                 throw null;
                              }

                              throw new IOException();
                           } catch (IOException var47) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var51)) {
                                 case 1303116361:
                                    var51 = 659117719 ^ var51;
                                    break;
                                 case 1796800827:
                                    var51 = m3245(var51, 1671367161);
                                    break;
                                 default:
                                    throw new IllegalAccessException("Error in hash");
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 2011254512) {
                              int var58 = 79827366 ^ var51;
                              return;
                           }
                           break label277;
                        }
                     } else {
                        label269:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51)) {
                              case 67148784:
                                 var51 ^= 1806944552;
                              case 616735505:
                                 if (var1 instanceof CharBuffer == (1902457214 ^ var51)) {
                                    var51 = m3245(var51, 87721830);
                                    var1.append(this);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1560432445) {
                                       int var67 = 2120322656 ^ var51;
                                       return;
                                    }
                                    break label276;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1960211469) {
                                    var51 = 941445380 ^ var51;
                                    CharBuffer var18 = (CharBuffer)var1;
                                    char[] var29 = this.f3052;
                                    byte var34 = (byte)(1232625786 ^ var51);
                                    int var39 = this.f3056;
                                    var18.put(var29, var34, var39);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1271071698) {
                                       break label277;
                                    }

                                    var51 = 324266153 ^ var51;

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51) != 246678323) {
                                          throw null;
                                       }

                                       throw new IOException();
                                    } catch (IOException var50) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var51)) {
                                          case -782481766:
                                             var51 = 479862437 ^ var51;
                                             break;
                                          case -46695528:
                                             var51 = m3245(var51, 1494710533);
                                             break;
                                          default:
                                             throw new IOException("Error in hash");
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 898413490) {
                                       m3245(var51, 1284484622);
                                       return;
                                    }
                                 }
                              case 846829915:
                              default:
                                 break label269;
                              case 2145464607:
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 898413490) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (2069053688 ^ var51)) {
                           int var59 = 970103205 ^ var51;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1303116361 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1636376913 ^ var51)) {
                              var59 = 2071665253 ^ var51;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1837347710 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (2013125480 ^ var51)) {
                                 var59 = 1798504240 ^ var51;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1969601102 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (933612502 ^ var51)
                                    )
                                  {
                                    var59 = 110165333 ^ var51;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1392468125
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (461001571 ^ var51)) {
                                       var59 = 935636834 ^ var51;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1960211469
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (822189086 ^ var51)) {
                                          var59 = 795397920 ^ var51;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 594203986) {
                     var51 = 375301352 ^ var51;
                     StringBuilder var24 = (StringBuilder)var1;
                     char[] var33 = this.f3052;
                     byte var36 = (byte)(1379139138 ^ var51);
                     int var43 = this.f3056;
                     var24.append(var33, var36, var43);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1851788782) {
                        label243:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51)) {
                              case 256175788:
                                 var51 ^= 8157138;
                              case 428159773:
                                 break label243;
                              case 1085312537:
                                 break;
                              case 1394087436:
                              default:
                                 break label278;
                           }
                        }

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51) != 259672264) {
                              throw null;
                           }

                           throw new RuntimeException();
                        } catch (RuntimeException var49) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var51)) {
                              case -1837347710:
                                 var51 ^= 842918838;
                                 break;
                              case -1157674270:
                                 var51 ^= 925731706;
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 59969843) {
                           m3245(var51, 1783388766);
                           return;
                        }
                     }
                     break label276;
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -986404944) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (745389287 ^ var51)) {
                     int var10000 = 1255611393 ^ var51;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1157674270 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (219134437 ^ var51)) {
                        var10000 = 1274177343 ^ var51;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 594203986 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (554478935 ^ var51)) {
                           var10000 = 783483896 ^ var51;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1851788782) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1940823888 ^ var51)) {
                  int var68 = 1643638535 ^ var51;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -782481766 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (81739914 ^ var51)) {
                     var68 = 921956194 ^ var51;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 59969843 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1758040353 ^ var51)) {
                        var68 = 1219135315 ^ var51;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 659883865 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (757748970 ^ var51)) {
                           var68 = 11860916 ^ var51;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1560432445 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (901183953 ^ var51)) {
                              var68 = 2133060331 ^ var51;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1796800827 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (174828285 ^ var51)) {
                                 var68 = 151585546 ^ var51;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -692600144 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (2140284229 ^ var51)
                                    )
                                  {
                                    var68 = 1081850196 ^ var51;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -369102728
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (130126598 ^ var51)) {
                                       var68 = 327248439 ^ var51;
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

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1271071698) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (785857255 ^ var51)) {
               int var65 = 914226209 ^ var51;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 2011254512 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1834988395 ^ var51)) {
                  var65 = 1944489760 ^ var51;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1374798784) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (527695044 ^ var51)) {
            int var76 = 373912778 ^ var51;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -117850456 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1981092167 ^ var51)) {
               var76 = 1294783478 ^ var51;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   private void m3212(int var1) {
      int var27 = 1314668632;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1927414466) {
         var27 = 1975566667;
         char[] var5 = this.f3052;
         int var22 = var1 + 1;
         var5[var1] = 't';
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1375335845) {
            var27 = 74038228;
            char[] var7 = this.f3052;
            int var23 = var22 + 1;
            var7[var22] = 'r';
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 592305824) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 592305824) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1491855677);

               throw new IllegalAccessException("double");
            }

            var27 = 1848771805;
            char[] var9 = this.f3052;
            int var24 = var23 + 1;
            var9[var23] = 'u';
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1905272555) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1905272555) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 2062268860);

               throw new IllegalAccessException("double");
            }

            var27 = 1215011327;
            char[] var11 = this.f3052;
            var11[var24] = 'e';
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1130156026) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1130156026) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1782322601);

               throw new IOException("double");
            }

            var27 = 1573351283;
            int var16 = this.f3056;
            int var21 = f3051;
            int var17 = var16 + var21;
            this.f3056 = var17;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -298091622) {
               return;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -298091622) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (953764482 ^ var27)) {
            int var10000 = 876191370 ^ var27;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1927414466 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1235074613 ^ var27)) {
               var10000 = 1443323869 ^ var27;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1375335845 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1757217883 ^ var27)) {
                  var10000 = 936208335 ^ var27;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public C13 appendWithSeparators(Iterable<?> var1, String var2) {
      int var25 = 493697866;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -345384368) {
         var25 = 1264759485;
         if (var1 == null) {
            m3245(var25, 458091501);
            return this;
         } else {
            label161: {
               label182: {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 1528141290) {
                     var25 = 979229519;
                     String var4 = blcficqakn(m3234(), var25);
                     String var5 = Objects.toString(var2, var4);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -756098439) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -756098439) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1584246060);

                        throw new IOException("double");
                     }

                     var25 = 1129428247;
                     Iterator var6 = var1.iterator();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 445491386) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -2122659198) {
                           }
                        } while (
                           mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1384436894
                              || mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 445491386
                              || mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 939862536
                        );

                        throw new IllegalAccessException("double");
                     }

                     var25 = 354460377;

                     label158:
                     while (true) {
                        if (var6.hasNext() == (354460377 ^ var25)) {
                           int var38 = 1158675337 ^ var25;
                           return this;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1459284280) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1459284280) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (424761824 ^ var25));

                           int var37 = 233968219 ^ var25;
                           throw new IllegalAccessException("double");
                        }

                        var25 ^= 1528625313;
                        Object var21 = var6.next();
                        this.append(var21);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1910690754) {
                           break label182;
                        }

                        var25 ^= 95476055;
                        if (var6.hasNext() != (1267499823 ^ var25)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1550063994) {
                              break label161;
                           }

                           var25 = 1752659294 ^ var25;
                           this.append(var5);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 534754185) {
                              break;
                           }

                           var25 = m3245(var25, 2131527743);

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25) != 69195840) {
                                 throw null;
                              }

                              throw new IOException();
                           } catch (IOException var26) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var25)) {
                                 case -1237317557:
                                    var25 = m3245(var25, 348318522);
                                    break;
                                 case -407113102:
                                    var25 = 1056806013 ^ var25;
                                    break;
                                 default:
                                    throw new IOException("Error in hash");
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 274157979) {
                                 break label182;
                              }

                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25)) {
                                    case 234178504:
                                       var25 ^= 1999259882;
                                       continue label158;
                                    case 293131826:
                                       break;
                                    case 330071172:
                                       continue label158;
                                    case 1689286249:
                                    default:
                                       break label161;
                                 }
                              }
                           }
                        } else {
                           var25 ^= 1588339190;
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 534754185) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (708154414 ^ var25)) {
                        int var10000 = 1856177378 ^ var25;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 1528141290 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (2142962728 ^ var25)) {
                           var10000 = 2091027034 ^ var25;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 274157979) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1408537306 ^ var25)) {
                     int var34 = 466269734 ^ var25;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 1910690754 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (945712568 ^ var25)) {
                        var34 = 1969388189 ^ var25;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -1237317557 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (145520104 ^ var25)) {
                           var34 = 1788879904 ^ var25;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1550063994) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (1317971632 ^ var25));

            int var33 = 919316279 ^ var25;
            throw new RuntimeException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -345384368) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1850593904);

         throw new IOException("double");
      }
   }

   public C13 appendWithSeparators(Iterator<?> var1, String var2) {
      int var22;
      label174: {
         label202: {
            var22 = 1139902568;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 529285954) {
               var22 = 1339313572;
               if (var1 == null) {
                  m3245(var22, 171590576);
                  return this;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 2124573986) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 2124573986) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1815326823);

                  throw new RuntimeException("double");
               }

               var22 = 868659368;
               String var4 = blcficqakn(m3235(), var22);
               String var5 = Objects.toString(var2, var4);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1640659647) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1640659647) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 912037217);

                  throw new IOException("double");
               }

               var22 = 1735879581;

               label171:
               while (var1.hasNext() != (1735879581 ^ var22)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1002134763) {
                     break label202;
                  }

                  var22 ^= 758047398;
                  Object var18 = var1.next();
                  this.append(var18);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1389119962) {
                     break label174;
                  }

                  var22 ^= 1608796574;
                  if (var1.hasNext() != (364757157 ^ var22)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1376910040) {
                        break label202;
                     }

                     var22 ^= 1434989795;
                     this.append(var5);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 28287538) {
                        break label202;
                     }

                     var22 = m3245(var22, 1066069257);

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22) != 125976246) {
                           throw null;
                        }

                        throw new IllegalAccessException();
                     } catch (IllegalAccessException var23) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var22)) {
                           case -1795172942:
                              var22 = m3245(var22, 1163127343);
                              break;
                           case -34026885:
                              var22 = m3245(var22, 1752369622);
                              break;
                           default:
                              throw new IllegalAccessException("Error in hash");
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1100970808) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1100970808) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (1438862418 ^ var22));

                           int var27 = 111765734 ^ var22;
                           throw new IllegalAccessException("double");
                        }

                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                              case 103200758:
                                 break;
                              case 236681188:
                                 var22 ^= 1891334916;
                                 continue label171;
                              case 585601982:
                              default:
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -34026885) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (2087531725 ^ var22));

                                 int var10000 = 1416041806 ^ var22;
                                 throw new IOException("double");
                              case 1481374355:
                                 continue label171;
                           }
                        }
                     }
                  } else {
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                           case 169848962:
                              var22 ^= 1925884728;
                           case 557100563:
                              continue label171;
                           case 862081076:
                           default:
                              break label174;
                           case 1227460140:
                        }
                     }
                  }
               }

               label141:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                     case 142018551:
                        int var34 = 580478345 ^ var22;
                        return this;
                     case 897065434:
                        break;
                     case 1357101423:
                        return this;
                     case 1514958725:
                     default:
                        break label141;
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 529285954) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (569928065 ^ var22));

            int var33 = 1505112379 ^ var22;
            throw new IOException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 795898018) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (630100310 ^ var22)) {
               int var29 = 840050097 ^ var22;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 28287538 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (557309936 ^ var22)) {
                  var29 = 886220301 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1376910040 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (78575791 ^ var22)) {
                     var29 = 1307290314 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1002134763 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (235682316 ^ var22)) {
                        var29 = 1931798143 ^ var22;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1389119962) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (665712997 ^ var22));

      int var28 = 1055542899 ^ var22;
      throw new IllegalAccessException("double");
   }

   public C13 appendWithSeparators(Object[] var1, String var2) {
      int var33;
      label201: {
         var33 = 1301344279;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1820819642) {
            var33 = 1446744997;
            if (var1 == null) {
               m3245(var33, 915714551);
               return this;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1310941910) {
               break label201;
            }

            var33 = 1708870866;
            if (var1.length <= 0) {
               return this;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 786065043) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 786065043) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1039445044);

               throw new IOException("double");
            }

            var33 = 1395205194;
            String var4 = blcficqakn(m3236(), var33);
            String var6 = Objects.toString(var2, var4);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1723260334) {
               break label201;
            }

            var33 = 1509915610;
            byte var5 = 0;
            Object var22 = var1[var5];
            this.append(var22);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -805577006) {
               break label201;
            }

            var33 = 1901033856;
            int var7 = 1;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1971598333) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1971598333) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 763028541);

               throw new IOException("double");
            }

            var33 = 228247679;

            label173:
            while (true) {
               int var24 = var1.length;
               if (var7 >= var24) {
                  m3245(var33, 1832249901);
                  return this;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1825981432) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1825981432) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != (699054483 ^ var33));

                  int var42 = 1072411294 ^ var33;
                  throw new IllegalAccessException("double");
               }

               var33 = 1513775918 ^ var33;
               this.append(var6);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1123722614) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1123722614) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != (1352667748 ^ var33));

                  int var41 = 1446342531 ^ var33;
                  throw new IllegalAccessException("double");
               }

               var33 = 1570875075 ^ var33;
               Object var27 = var1[var7];
               this.append(var27);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1342729360) {
                  break label201;
               }

               var33 = 1853190223 ^ var33;
               var7 += 1685355996 ^ var33;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 597946091) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 597946091) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != (1140144972 ^ var33));

                  int var40 = 560360082 ^ var33;
                  throw new RuntimeException("double");
               }

               label168:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33)) {
                     case 44160936:
                        var33 ^= 41914399;
                     case 586328148:
                        break label168;
                     case 1719914946:
                        break;
                     case 1757213304:
                     default:
                        break label173;
                  }
               }

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33) != 95910572) {
                     throw null;
                  }

                  throw new IOException();
               } catch (IOException var32) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var33)) {
                     case 811560467:
                        var33 = 159469527 ^ var33;
                        break;
                     case 1287423874:
                        var33 = 639447781 ^ var33;
                        break;
                     default:
                        throw new IllegalAccessException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 2085949611) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 2085949611) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != (1100934823 ^ var33));

                     int var39 = 386385966 ^ var33;
                     throw new IOException("double");
                  }

                  var33 = 1645242986 ^ var33;
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1820819642) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != (593713168 ^ var33));

         int var10000 = 1578787732 ^ var33;
         throw new IOException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1342729360) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1492913501 ^ var33)) {
            int var43 = 78822435 ^ var33;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1723260334 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (2088627227 ^ var33)) {
               var43 = 618982635 ^ var33;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -805577006 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (50483896 ^ var33)) {
                  var43 = 830315382 ^ var33;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1287423874 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1761268500 ^ var33)) {
                     var43 = 1961464583 ^ var33;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1310941910 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1249891051 ^ var33)) {
                        var43 = 1574960054 ^ var33;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      }
   }

   public Reader asReader() {
      int var5 = 421039263;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -926653192) {
         return new C13.TextStringBuilderReader();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1761064105) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1631055774
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -926653192
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 470920061
         );

         throw new IllegalAccessException();
      }
   }

   public C461 asTokenizer() {
      int var5 = 1095214382;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 171780466) {
         return new C13.TextStringBuilderTokenizer();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1828961513) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 570410050
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 171780466
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 916395881
         );

         throw new IllegalAccessException();
      }
   }

   public Writer asWriter() {
      int var5 = 976507351;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -777875783) {
         return new C13.TextStringBuilderWriter();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -777875783) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1522699187
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 884882059
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2072586267
         );

         throw new IllegalAccessException();
      }
   }

   public String build() {
      int var5 = 1415534414;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1560626574) {
         return this.toString();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1560626574) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1075630953
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1732382883
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 398524061
         );

         throw new IllegalAccessException();
      }
   }

   public int capacity() {
      int var6 = 324430217;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1699525560) {
         return this.f3052.length;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1699525560) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1288418351
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -84213288
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1895181476
         );

         throw new IllegalAccessException();
      }
   }

   @Override
   public char charAt(int var1) {
      int var10 = 1408502488;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1616881982) {
         var10 = 905522886;
         this.validateIndex(var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1345751503) {
            char[] var5 = this.f3052;
            return var5[var1];
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1345751503) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 189964077);

            throw new IllegalAccessException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1616881982) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 125961557
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -305997725
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 235496734
         );

         throw new IllegalAccessException();
      }
   }

   public C13 clear() {
      int var6 = 993594606;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -641177743) {
         var6 = 298782814;
         byte var2 = 0;
         this.f3056 = var2;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1904704784) {
            return this;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 202909913) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 523883368
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1904704784
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1415278814
            );

            throw new IllegalAccessException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -641177743) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 2000419768);

         throw new IOException("double");
      }
   }

   public boolean contains(char var1) {
      int var21;
      label108: {
         var21 = 1466306116;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -1154452958) {
            var21 = 1883781958;
            char[] var4 = this.f3052;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -2109613517) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -1354227272) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1705809087
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -2109613517
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 2098773610
               );

               throw new RuntimeException("double");
            }

            var21 = 1593803588;
            int var5 = 0;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -134473182) {
               var21 = 947785695;

               while (true) {
                  int var13 = this.f3056;
                  if (var5 >= var13) {
                     var21 = 243469358 ^ var21;
                     return (boolean)((byte)(922551281 ^ var21));
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -1007649031) {
                     break label108;
                  }

                  var21 ^= 898508446;
                  char var10 = var4[var5];
                  if (var10 == var1) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1870744072) {
                        var21 = 1837091340 ^ var21;
                        return (boolean)((byte)(1620042572 ^ var21));
                     }
                     break label108;
                  }

                  var21 = 633699354 ^ var21;
                  var5 += 674583898 ^ var21;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1101703897) {
                     break;
                  }

                  var21 = 1037848940 ^ var21;

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21) != 175336899) {
                        throw null;
                     }

                     throw new IllegalAccessException();
                  } catch (IllegalAccessException var19) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var21)) {
                        case -1354227272:
                           var21 = 1335407806 ^ var21;
                           break;
                        case 419829481:
                           var21 = 2035380820 ^ var21;
                           break;
                        default:
                           throw new IOException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -745700278) {
                        break label108;
                     }

                     var21 = m3245(var21, 1645199190);
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -1154452958) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1845211252 ^ var21)) {
               int var10000 = 1732663712 ^ var21;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1101703897 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (213186264 ^ var21)) {
                  var10000 = 2137771315 ^ var21;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -134473182 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1409277550 ^ var21)) {
                     var10000 = 1878001157 ^ var21;
                     throw new IOException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 419829481) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1927950528 ^ var21)) {
            int var27 = 1758529574 ^ var21;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -1007649031 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (434449564 ^ var21)) {
               var27 = 1664955049 ^ var21;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -745700278 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (893349601 ^ var21)) {
                  var27 = 613073926 ^ var21;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1870744072 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1278600751 ^ var21)) {
                     var27 = 1440150107 ^ var21;
                     throw new IOException();
                  }
               }
            }
         }
      }
   }

   public boolean contains(String var1) {
      int var9 = 1180768694;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 856214962) {
         var9 = 1163867600;
         byte var4 = 0;
         if (this.indexOf(var1, var4) < 0) {
            var9 = 1143267846;
            boolean var20 = false;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 556208178) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 44207530) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 417115453
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 556208178
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 2018672166
               );

               throw new IOException("double");
            }

            return var20;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 721006210) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 721006210) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1060114435);

            throw new IllegalAccessException("double");
         }

         var9 = 709103050;
         boolean var6 = true;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1377857105) {
            var9 = 1079267765;

            try {
               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9) != 212016666) {
                  throw null;
               }

               throw new IllegalAccessException();
            } catch (IllegalAccessException var10) {
               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var9)) {
                  case -447158102:
                     var9 = 1292050914;
                     break;
                  case 44207530:
                     var9 = 1375497538;
                     break;
                  default:
                     throw new RuntimeException("Error in hash");
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1880921582) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1880921582) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != (1001965725 ^ var9));

                  int var19 = 1946074850 ^ var9;
                  throw new IllegalAccessException("double");
               }

               int var18 = 1136940756 ^ var9;
               return var6;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -447158102) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1036757284 ^ var9)) {
            int var10000 = 922213233 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1849566032 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1687503456 ^ var9)) {
               var10000 = 403945655 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 856214962 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (751900431 ^ var9)) {
                  var10000 = 1134831721 ^ var9;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1377857105 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1420891996 ^ var9)) {
                     var10000 = 983740162 ^ var9;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   public boolean contains(C275 var1) {
      int var11;
      label117: {
         var11 = 35237314;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 281898512) {
            var11 = 268549207;
            byte var4 = 0;
            if (this.indexOf(var1, var4) < 0) {
               var11 = m3245(var11, 969644914);
               byte var19 = (byte)(701114149 ^ var11);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1313945897) {
                  int var18 = 1510700501 ^ var11;
                  return (boolean)var19;
               }
               break label117;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -2146573640) {
               break label117;
            }

            var11 = 1478531495;
            byte var6 = 1;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1056649926) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1056649926) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1128500676);

               throw new RuntimeException("double");
            }

            label108:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
                  case 180318611:
                     var11 = 181786720;
                  case 875145935:
                     break label108;
                  case 1327699289:
                     break;
                  case 1556225342:
                  default:
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1454293760) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1737567844);

                     throw new RuntimeException("double");
               }
            }

            try {
               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11) != 83778031) {
                  throw null;
               }

               throw new IllegalAccessException();
            } catch (IllegalAccessException var10) {
               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var11)) {
                  case 1329915216:
                     var11 = 1438356965 ^ var11;
                     break;
                  case 1454293760:
                     var11 = 1451675951 ^ var11;
                     break;
                  default:
                     throw new IOException("Error in hash");
               }
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -493335942) {
               label101:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
                     case 48283226:
                        int var14 = 798120895 ^ var11;
                        return (boolean)var6;
                     case 143445508:
                        return (boolean)var6;
                     case 571979674:
                     default:
                        break label101;
                     case 952516276:
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -493335942) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (896557279 ^ var11)) {
               int var10000 = 9429957 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 281898512 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1676405888 ^ var11)) {
                  var10000 = 852518908 ^ var11;
                  throw new IllegalAccessException();
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1643473021) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (298024648 ^ var11)) {
            int var15 = 1935271047 ^ var11;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -2146573640 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (498671780 ^ var11)) {
               var15 = 1126033439 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1313945897 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1964225871 ^ var11)) {
                  var15 = 1058131311 ^ var11;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   public C13 delete(int var1, int var2) {
      int var21;
      label53: {
         var21 = 1902868873;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -1956918197) {
            var21 = 360279875;
            int var7 = this.validateRange(var1, var2);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -1412728296) {
               break label53;
            }

            var21 = 867064907;
            int var8 = var7 - var1;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -1653415335) {
               var21 = 1382951335;
               if (var8 <= 0) {
                  m3245(var21, 1166283016);
                  return this;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -1821291206) {
                  break label53;
               }

               var21 = 982915682;
               this.m3213(var1, var7, var8);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -726609135) {
                  return this;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -1653415335) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (584452701 ^ var21)) {
               int var10000 = 1756028519 ^ var21;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -726609135 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1993813492 ^ var21)) {
                  var10000 = 626345548 ^ var21;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -1956918197 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (388421189 ^ var21)) {
                     var10000 = 1195812590 ^ var21;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -1412728296) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (666066780 ^ var21)) {
            int var24 = 1535523902 ^ var21;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -1821291206 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (758542576 ^ var21)) {
               var24 = 573716423 ^ var21;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   public C13 deleteAll(char var1) {
      int var36;
      var36 = 648384468;
      label261:
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 892108449) {
         label257: {
            label256: {
               label271: {
                  var36 = 400368767;
                  int var6 = 0;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -1092017160) {
                     var36 = 507703643;

                     label253:
                     while (true) {
                        int var24 = this.f3056;
                        if (var6 >= var24) {
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var36)) {
                                 case 48792783:
                                    break;
                                 case 178367970:
                                    int var63 = 1347828170 ^ var36;
                                    return this;
                                 case 1243354868:
                                    return this;
                                 case 1573659894:
                                 default:
                                    break label271;
                              }
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -233338152) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -233338152) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != (1099304756 ^ var36));

                           int var58 = 322201437 ^ var36;
                           throw new IllegalAccessException("double");
                        }

                        var36 = 158267666 ^ var36;
                        char[] var12 = this.f3052;
                        char var13 = var12[var6];
                        if (var13 == var1) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -1184873912) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -1184873912) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != (876100370 ^ var36));

                              int var51 = 171738516 ^ var36;
                              throw new IOException("double");
                           }

                           var36 = 587867863 ^ var36;
                           int var7 = var6;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -1590594319) {
                              break label256;
                           }

                           var36 = 955180813 ^ var36;

                           while (true) {
                              var6 += 214485394 ^ var36;
                              int var28 = this.f3056;
                              if (var6 >= var28) {
                                 var36 = m3245(var36, 1090676912);
                                 break;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1715883160) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1715883160) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != (1575342059 ^ var36));

                                 int var48 = 1164100752 ^ var36;
                                 throw new IOException("double");
                              }

                              var36 = 1590659065 ^ var36;
                              char[] var17 = this.f3052;
                              char var18 = var17[var6];
                              if (var18 != var1) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -1875217582) {
                                    break label256;
                                 }

                                 var36 = 1462859681 ^ var36;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 699518552) {
                                    break label253;
                                 }

                                 var36 = m3245(var36, 1019206674);

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var36) != 259724509) {
                                       throw null;
                                    }

                                    throw new IllegalAccessException();
                                 } catch (IllegalAccessException var37) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var36)) {
                                       case -867225911:
                                          var36 = 169997023 ^ var36;
                                          break;
                                       case -502626758:
                                          var36 = m3245(var36, 1877559233);
                                          break;
                                       default:
                                          throw new RuntimeException("Error in hash");
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -1656702927) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -1656702927) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != (279715253 ^ var36));

                                       int var10000 = 2052214168 ^ var36;
                                       throw new RuntimeException("double");
                                    }

                                    var36 = 2120398373 ^ var36;
                                    break;
                                 }
                              }

                              var36 = m3245(var36, 1590659065);
                           }

                           int var8 = var6 - var7;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1851066650) {
                              break label257;
                           }

                           var36 = 343506558 ^ var36;
                           this.m3213(var7, var6, var8);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -845219094) {
                              break label271;
                           }

                           var36 = 1735211693 ^ var36;
                           var6 -= var8;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -151572607) {
                              break label257;
                           }

                           var36 = 1716302886 ^ var36;
                        } else {
                           var36 = 1337874847 ^ var36;
                        }

                        var6 += 1485984215 ^ var36;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -997028174) {
                           break label271;
                        }

                        var36 = m3245(var36, 159368477);

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var36) != 247202212) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var38) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var36)) {
                              case -1888704934:
                                 var36 = 1387710024 ^ var36;
                                 break;
                              case -1219482191:
                                 var36 = 900814645 ^ var36;
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 450532376) {
                              break label261;
                           }

                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var36)) {
                                 case 52796929:
                                    var36 ^= 488219608;
                                 case 490354838:
                                    continue label253;
                                 case 1389264084:
                                 default:
                                    break label256;
                                 case 1550016157:
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -1092017160) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1050342858 ^ var36)) {
                        int var46 = 59907813 ^ var36;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 699518552 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1637351694 ^ var36)) {
                           var46 = 1792691878 ^ var36;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -1219482191) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (60277823 ^ var36)) {
                     int var59 = 1063734027 ^ var36;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -845219094 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (542187648 ^ var36)) {
                        var59 = 1940824520 ^ var36;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -1888704934 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (725991942 ^ var36)) {
                           var59 = 1126408308 ^ var36;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -997028174 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (352342122 ^ var36)) {
                              var59 = 1556615103 ^ var36;
                              throw new IllegalAccessException();
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -1590594319) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (855730145 ^ var36)) {
                  int var52 = 998174137 ^ var36;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 1889944714 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (888015155 ^ var36)) {
                     var52 = 1501730906 ^ var36;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -1875217582 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1116054968 ^ var36)) {
                        var52 = 2140250789 ^ var36;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -867225911 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1459005149 ^ var36)) {
                           var52 = 895071257 ^ var36;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -151572607) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (21731900 ^ var36)) {
               int var49 = 564634050 ^ var36;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 1851066650 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (548429069 ^ var36)) {
                  var49 = 889641135 ^ var36;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 892108449) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (405227565 ^ var36)) {
            int var56 = 629031251 ^ var36;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 450532376 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (385980149 ^ var36)) {
               var56 = 313370606 ^ var36;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   public C13 deleteAll(String var1) {
      int var29;
      label210: {
         label219: {
            var29 = 1151321511;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 620637498) {
               var29 = 37447130;
               int var8;
               if (var1 == null) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 299577040) {
                     break label210;
                  }

                  var29 = 2023441768;
                  var8 = 0;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -992335037) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -992335037) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 369532156
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1372219680
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1385671497
                     );

                     throw new IOException("double");
                  }

                  label203:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                        case 41037935:
                           break label203;
                        case 162311906:
                           var29 = 171527460;
                           break label203;
                        case 310639203:
                           break;
                        case 1598445445:
                        default:
                           break label210;
                     }
                  }

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29) != 63901516) {
                        throw null;
                     }

                     throw new RuntimeException();
                  } catch (RuntimeException var27) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var29)) {
                        case 1372219680:
                           var29 = 1870924286 ^ var29;
                           break;
                        case 1757514203:
                           var29 = 145061345 ^ var29;
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 770320083) {
                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -778802384) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1103268883 ^ var29)) {
                           int var10000 = 1506906531 ^ var29;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1779047849 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (134614503 ^ var29)) {
                              var10000 = 1511616146 ^ var29;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 770320083 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1117115705 ^ var29)) {
                                 var10000 = 1077076545 ^ var29;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }
                  }

                  var29 = 193969571 ^ var29;
               } else {
                  var29 = m3245(var29, 1459883073);
                  var8 = var1.length();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1443148582) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1443148582) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (805484249 ^ var29));

                     int var48 = 809248763 ^ var29;
                     throw new RuntimeException("double");
                  }

                  var29 = 990744802 ^ var29;
               }

               int var6 = var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1905773515) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1905773515) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (1467293907 ^ var29));

                  int var47 = 976151505 ^ var29;
                  throw new RuntimeException("double");
               }

               var29 = 1488269011 ^ var29;
               if (var8 <= (914872234 ^ var29)) {
                  int var46 = 750082764 ^ var29;
                  return this;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1270956719) {
                  break label219;
               }

               var29 = 270002598 ^ var29;
               byte var4 = (byte)(646987276 ^ var29);
               int var7 = this.indexOf(var1, var4);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 880930913) {
                  break label210;
               }

               var29 = 564172836 ^ var29;

               while (true) {
                  if (var7 < (120628776 ^ var29)) {
                     m3245(var29, 486681422);
                     return this;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 965030208) {
                     break;
                  }

                  var29 ^= 269876954;
                  int var21 = var7 + var6;
                  this.m3213(var7, var21, var6);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1188378736) {
                     break;
                  }

                  var29 ^= 1137392885;
                  var7 = this.indexOf(var1, var7);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1485627334) {
                     break;
                  }

                  var29 = m3245(var29, 1322255532);

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29) != 47759733) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var28) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var29)) {
                        case -772602536:
                           var29 = 1413092571 ^ var29;
                           break;
                        case 1779047849:
                           var29 = m3245(var29, 1665480645);
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1881383810) {
                        break label219;
                     }

                     var29 = m3245(var29, 1228198488);
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 965030208) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (111789160 ^ var29)) {
                  int var37 = 1752736110 ^ var29;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1188378736 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1730438863 ^ var29)) {
                     var37 = 1201124322 ^ var29;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1485627334 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (984712838 ^ var29)) {
                        var37 = 909966821 ^ var29;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 620637498 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1438080626 ^ var29)) {
                           var37 = 1620262731 ^ var29;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1757514203 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1135122121 ^ var29)) {
                              var37 = 1212954628 ^ var29;
                              throw new IOException();
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1270956719) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (555468002 ^ var29)) {
               int var44 = 275979412 ^ var29;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1881383810 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (2080817190 ^ var29)) {
                  var44 = 1979827657 ^ var29;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 880930913) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (377494773 ^ var29)) {
            int var42 = 695119487 ^ var29;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 299577040 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (2075887318 ^ var29)) {
               var42 = 1229208987 ^ var29;
               throw new IOException("double");
            }
         }
      }
   }

   public C13 deleteAll(C275 var1) {
      int var12 = 485624473;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -409971512) {
         byte var5 = 0;
         int var9 = this.f3056;
         byte var7 = -1;
         return this.replace(var1, null, var5, var9, var7);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -409971512) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1015743132
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1819494039
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 332785290
         );

         throw new IOException();
      }
   }

   public C13 deleteCharAt(int var1) {
      int var13 = 1445282371;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1322642918) {
         var13 = 903386848;
         this.validateIndex(var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1362839807) {
            var13 = 1796893525;
            byte var5 = 1;
            int var9 = var1 + var5;
            byte var10 = 1;
            this.m3213(var1, var9, var10);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1490246315) {
               return this;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1490246315) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1926037298 ^ var13)) {
               int var10000 = 1007058157 ^ var13;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -462341222 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (98299209 ^ var13)) {
                  var10000 = 578866223 ^ var13;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1362839807 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (510511559 ^ var13)) {
                     var10000 = 2142787882 ^ var13;
                     throw new RuntimeException();
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1322642918) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1800519563);

         throw new IllegalAccessException("double");
      }
   }

   public C13 deleteFirst(char var1) {
      int var25;
      label175: {
         label185: {
            var25 = 1465039487;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -1164585990) {
               var25 = 1378453728;
               int var6 = 0;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1857272062) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1857272062) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 68639590
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1617962928
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 2065626460
                  );

                  throw new IOException("double");
               }

               var25 = 523610203;

               label172:
               while (true) {
                  int var13 = this.f3056;
                  if (var6 >= var13) {
                     int var38 = 322677933 ^ var25;
                     return this;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -106085672) {
                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -106085672) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (539272637 ^ var25)) {
                           int var36 = 1591223139 ^ var25;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -1961944149 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (677553141 ^ var25)) {
                              var36 = 172050439 ^ var25;
                              throw new IllegalAccessException();
                           }
                        }
                     }
                  }

                  var25 = 1483890385 ^ var25;
                  char[] var9 = this.f3052;
                  char var10 = var9[var6];
                  if (var10 == var1) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 977253458) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 977253458) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (1916486980 ^ var25));

                        int var35 = 842910036 ^ var25;
                        throw new IOException("double");
                     }

                     var25 = 1400353124 ^ var25;
                     byte var5 = (byte)(338708463 ^ var25);
                     int var17 = var6 + var5;
                     byte var18 = (byte)(338708463 ^ var25);
                     this.m3213(var6, var17, var18);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1585299600) {
                        break label175;
                     }

                     var25 = 315057923 ^ var25;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 934872936) {
                        var25 = m3245(var25, 1579452638);

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25) != 203050289) {
                              throw null;
                           }

                           throw new IOException();
                        } catch (IOException var22) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var25)) {
                              case -962772582:
                                 var25 = 1767305200 ^ var25;
                                 break;
                              case -461532015:
                                 var25 = m3245(var25, 218821969);
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -1943388647) {
                           m3245(var25, 1032536885);
                           return this;
                        }
                        break label185;
                     }
                     break;
                  }

                  var25 = m3245(var25, 1725420349);
                  var6 += 563094966 ^ var25;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 209792441) {
                     break label185;
                  }

                  var25 = m3245(var25, 582828394);

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25) != 49974690) {
                        throw null;
                     }

                     throw new RuntimeException();
                  } catch (RuntimeException var23) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var25)) {
                        case -1961944149:
                           var25 = 803435142 ^ var25;
                           break;
                        case 426452712:
                           var25 = 1571812654 ^ var25;
                           break;
                        default:
                           throw new IOException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -199979110) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -199979110) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (1757878996 ^ var25));

                        int var10000 = 42601115 ^ var25;
                        throw new IOException("double");
                     }

                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25)) {
                           case 6376318:
                              break;
                           case 119317572:
                              var25 ^= 1102526888;
                           case 228486469:
                              continue label172;
                           case 1247248572:
                           default:
                              break label175;
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1164585990) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1045772700 ^ var25)) {
                  int var30 = 933119136 ^ var25;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 934872936 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1277137433 ^ var25)) {
                     var30 = 231890575 ^ var25;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 209792441) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (713627700 ^ var25)) {
               int var32 = 1763432882 ^ var25;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -1943388647 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1202249510 ^ var25)) {
                  var32 = 2144454804 ^ var25;
                  throw new IOException("double");
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1585299600) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (857930528 ^ var25));

      int var34 = 1372180292 ^ var25;
      throw new IllegalAccessException("double");
   }

   public C13 deleteFirst(String var1) {
      int var22 = 1994066207;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1227339525) {
         label148: {
            label176: {
               var22 = 709227986;
               int var15;
               if (var1 == null) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1378856593) {
                     break label148;
                  }

                  var22 = 602641888;
                  var15 = 0;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 526167809) {
                     break label148;
                  }

                  var22 = m3245(var22, 469251852);

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22) != 212218810) {
                        throw null;
                     }

                     throw new IllegalAccessException();
                  } catch (IllegalAccessException var23) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var22)) {
                        case -1539982727:
                           var22 = m3245(var22, 1653235665);
                           break;
                        case -1063446687:
                           var22 = 1847544434 ^ var22;
                           break;
                        default:
                           throw new RuntimeException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1335409422) {
                     break label176;
                  }

                  label144:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                        case 64793580:
                        default:
                           break label176;
                        case 112809150:
                           var22 ^= 427647173;
                           break label144;
                        case 819928728:
                           break;
                        case 1189473675:
                           break label144;
                     }
                  }
               } else {
                  var22 = m3245(var22, 1823864118);
                  var15 = var1.length();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 931137314) {
                     break label176;
                  }

                  var22 ^= 159484095;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 2072789722) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 2072789722) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (1438970309 ^ var22));

                  int var36 = 798635712 ^ var22;
                  throw new IOException("double");
               }

               var22 = 1001793031 ^ var22;
               if (var15 > (1959243356 ^ var22)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1505922333) {
                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1505922333) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (2074679341 ^ var22)) {
                           int var34 = 1783923975 ^ var22;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1646225859 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1447147379 ^ var22)) {
                              var34 = 394336922 ^ var22;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }

                  var22 = 705806964 ^ var22;
                  byte var4 = (byte)(1591110696 ^ var22);
                  int var7 = this.indexOf(var1, var4);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -156016318) {
                     var22 ^= 1245298348;
                     if (var7 < (351261316 ^ var22)) {
                        m3245(var22, 2024554428);
                        return this;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1484876768) {
                        var22 = 1752803703 ^ var22;
                        int var18 = var7 + var15;
                        this.m3213(var7, var18, var15);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -457973861) {
                           int var33 = 282433227 ^ var22;
                           return this;
                        }
                        break label148;
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1484876768) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (405867829 ^ var22)) {
                        int var10000 = 1182907427 ^ var22;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -156016318 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1562779071 ^ var22)) {
                           var10000 = 708861315 ^ var22;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               m3245(var22, 411321188);
               return this;
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 931137314) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1979505530 ^ var22)) {
                  int var37 = 1796479958 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1335409422 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (363709391 ^ var22)) {
                     var37 = 1352137940 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1539982727 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (2128006719 ^ var22)) {
                        var37 = 1881885693 ^ var22;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -457973861) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (834749893 ^ var22)) {
               int var30 = 845973199 ^ var22;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 526167809 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1271750219 ^ var22)) {
                  var30 = 1341002770 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1378856593 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1155318374 ^ var22)) {
                     var30 = 348341365 ^ var22;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1227339525) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1995340352);

         throw new RuntimeException("double");
      }
   }

   public C13 deleteFirst(C275 var1) {
      int var12 = 479947384;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -455388224) {
         byte var5 = 0;
         int var9 = this.f3056;
         byte var7 = 1;
         return this.replace(var1, null, var5, var9, var7);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -11286895) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1740884794
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -455388224
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 250762845
         );

         throw new IllegalAccessException();
      }
   }

   private void m3213(int var1, int var2, int var3) {
      int var20 = 1001924387;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -574539495) {
         var20 = 74268242;
         char[] var10 = this.f3052;
         char[] var14 = this.f3052;
         int var16 = this.f3056;
         int var17 = var16 - var2;
         System.arraycopy(var10, var2, var14, var1, var17);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 594145936) {
            var20 = 1655237663;
            int var12 = this.f3056;
            int var13 = var12 - var3;
            this.f3056 = var13;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 356999419) {
               return;
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 356999419) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1969174597);

            throw new RuntimeException("double");
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -574539495) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (942893630 ^ var20)) {
            int var10000 = 1876574088 ^ var20;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 594145936 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1556948109 ^ var20)) {
               var10000 = 950335816 ^ var20;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1585624637 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (81973175 ^ var20)) {
                  var10000 = 74441941 ^ var20;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public char drainChar(int var1) {
      int var15 = 1723811519;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 905590267) {
         var15 = 1797687480;
         this.validateIndex(var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1496597955) {
            var15 = 363391107;
            char[] var6 = this.f3052;
            char var4 = var6[var1];
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1387838440) {
               var15 = 306674266;
               this.deleteCharAt(var1);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1841573168) {
                  return var4;
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1841573168) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1180473395);

               throw new RuntimeException("double");
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1496597955) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1683176443 ^ var15)) {
               int var10000 = 306204633 ^ var15;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1387838440 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (2021127699 ^ var15)) {
                  var10000 = 591430781 ^ var15;
                  throw new RuntimeException();
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 905590267) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 442996368);

         throw new IOException("double");
      }
   }

   public int drainChars(int var1, int var2, char[] var3, int var4) {
      int var38;
      label115: {
         label114: {
            var38 = 596584196;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 477706273) {
               var38 = 896244612;
               int var10 = var2 - var1;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1419977695) {
                  break label114;
               }

               var38 = 1346939589;
               if (this.isEmpty()) {
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                        case 133001299:
                           break;
                        case 193763989:
                           var38 = 587248187;
                           return (byte)(587248187 ^ var38);
                        case 1127459495:
                        default:
                           break label115;
                        case 1388375418:
                           return (byte)(587248187 ^ var38);
                     }
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -2109385174) {
                  break label114;
               }

               var38 = 571806677;
               if (var10 == 0) {
                  var38 = m3245(var38, 18194926);
                  return (byte)(587248187 ^ var38);
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 279486121) {
                  var38 = 202625327;
                  if (var3.length == 0) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1621002616) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1621002616) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 2118626873);

                        throw new RuntimeException("double");
                     }

                     var38 = 587248187;
                     return (byte)(587248187 ^ var38);
                  }

                  var38 = m3245(var38, 1515704228);
                  int var19 = this.f3056;
                  int var20 = Math.min(var19, var10);
                  int var29 = var3.length;
                  int var30 = var29 - var4;
                  int var11 = Math.min(var20, var30);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1306463142) {
                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 403018201) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1403117255 ^ var38)) {
                           int var44 = 1520002073 ^ var38;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1306463142 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1839995402 ^ var38)) {
                              var44 = 1812964546 ^ var38;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }

                  var38 = 1333006844 ^ var38;
                  this.getChars(var1, var11, var3, var4);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -914326600) {
                     break label115;
                  }

                  var38 ^= 942845140;
                  this.delete(var1, var11);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 135601433) {
                     int var43 = 386987994 ^ var38;
                     return var11;
                  }
                  break label114;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 279486121) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1041540358 ^ var38)) {
                  int var10000 = 1187778146 ^ var38;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1332567095 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (522501763 ^ var38)) {
                     var10000 = 1793006213 ^ var38;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 477706273 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (728876920 ^ var38)) {
                        var10000 = 2112449636 ^ var38;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -2109385174) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1902423874 ^ var38)) {
               int var47 = 1800473062 ^ var38;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 135601433 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1359206108 ^ var38)) {
                  var47 = 1092987113 ^ var38;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1419977695 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (375255253 ^ var38)) {
                     var47 = 998191589 ^ var38;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -914326600) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != (2011182983 ^ var38));

      int var46 = 1873153683 ^ var38;
      throw new RuntimeException("double");
   }

   public boolean endsWith(String var1) {
      int var33 = 1614371455;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 30069755) {
         var33 = 151125384;
         if (var1 == null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1209003072) {
               return false;
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1209003072) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 2142237709
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 11437530
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1530009860
               );

               throw new IOException("double");
            }
         } else {
            label180: {
               label197: {
                  var33 = m3245(var33, 1681779840);
                  int var5 = var1.length();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1776322627) {
                     var33 = 681304783 ^ var33;
                     if (var5 == (1168634823 ^ var33)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 759143994) {
                           var33 = 789544678 ^ var33;
                           return (boolean)((byte)(1789431072 ^ var33));
                        }
                        break label180;
                     }

                     var33 = 573997736 ^ var33;
                     int var25 = this.f3056;
                     if (var5 > var25) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1015778171) {
                           var33 = 1241159539 ^ var33;
                           return (boolean)((byte)(778823196 ^ var33));
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1015778171) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1155171254 ^ var33)) {
                              int var52 = 112010020 ^ var33;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1935618273 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (846208073 ^ var33)) {
                                 var52 = 1281079651 ^ var33;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1062512743 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (110426630 ^ var33)
                                    )
                                  {
                                    var52 = 1215799650 ^ var33;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }
                     }

                     var33 = m3245(var33, 175157888);
                     int var14 = this.f3056;
                     int var6 = var14 - var5;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1863196539) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1863196539) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != (319776269 ^ var33));

                        int var51 = 1802395127 ^ var33;
                        throw new RuntimeException("double");
                     }

                     var33 = 1490105231 ^ var33;
                     int var7 = (byte)(892399712 ^ var33);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1450736895) {
                        break label197;
                     }

                     var33 = 1692150928 ^ var33;

                     while (true) {
                        if (var7 >= var5) {
                           var33 = 2114803603 ^ var33;
                           return (boolean)((byte)(803310434 ^ var33));
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1889081470) {
                           break;
                        }

                        var33 ^= 1132493190;
                        char[] var20 = this.f3052;
                        char var21 = var20[var6];
                        char var30 = var1.charAt(var7);
                        if (var21 != var30) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1822086224) {
                              var33 = 712626053 ^ var33;
                              return (boolean)((byte)(940927731 ^ var33));
                           }
                           break;
                        }

                        var33 = m3245(var33, 454932189);
                        var7 += 158405546 ^ var33;
                        var6 += 158405546 ^ var33;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1267244376) {
                           break label180;
                        }

                        var33 = 133338831 ^ var33;

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33) != 203349234) {
                              throw null;
                           }

                           throw new IOException();
                        } catch (IOException var34) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var33)) {
                              case 1948003104:
                                 var33 = 987637351 ^ var33;
                                 break;
                              case 1989914074:
                                 var33 = 2056181432 ^ var33;
                                 break;
                              default:
                                 throw new RuntimeException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1561520103) {
                              break label197;
                           }

                           var33 = m3245(var33, 1706131443);
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 2131516185) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (495101087 ^ var33)) {
                        int var10000 = 2064387456 ^ var33;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1889081470 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (393367960 ^ var33)) {
                           var10000 = 117125521 ^ var33;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1776322627 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1151221769 ^ var33)) {
                              var10000 = 1828549872 ^ var33;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1822086224 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1391488198 ^ var33)) {
                                 var10000 = 648592665 ^ var33;
                                 throw new IOException();
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1561520103) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1054097096 ^ var33)) {
                     int var49 = 418473265 ^ var33;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1450736895 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (663387850 ^ var33)) {
                        var49 = 702038535 ^ var33;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1267244376) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (275294598 ^ var33)) {
                  int var55 = 317452906 ^ var33;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 759143994 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1394387081 ^ var33)) {
                     var55 = 473820696 ^ var33;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1430546699 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (902491284 ^ var33)) {
                        var55 = 2129296353 ^ var33;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 30069755) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 248055747
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1948003104
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1292228545
         );

         throw new RuntimeException("double");
      }
   }

   public C13 ensureCapacity(int var1) {
      int var13 = 136601621;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1092812968) {
         var13 = 62255502;
         int var8 = this.f3052.length;
         if (var1 > var8) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 498044016) {
               var13 = 1635149321;
               byte var4 = 2;
               int var10 = var1 * var4;
               this.m3214(var10);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 196292683) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 196292683) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1967195890);

                  throw new IOException("double");
               }

               return this;
            }
         } else {
            label49:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
                  case 58364352:
                  case 1708223905:
                     return this;
                  case 1379694290:
                     break;
                  case 1716548962:
                  default:
                     break label49;
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1092812968) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1375886592 ^ var13)) {
            int var10000 = 1051855803 ^ var13;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 498044016 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (700112227 ^ var13)) {
               var10000 = 1991105023 ^ var13;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1172045104 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1479847884 ^ var13)) {
                  var10000 = 1197138818 ^ var13;
                  throw new IOException();
               }
            }
         }
      }
   }

   @Override
   public boolean equals(Object var1) {
      int var13;
      label142: {
         label136: {
            label120: {
               var13 = 1996647962;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1206685485) {
                  var13 = 447660606;
                  if (!(var1 instanceof C13)) {
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
                           case 62030582:
                              var13 = 734282240;
                              break label136;
                           case 406280878:
                           default:
                              break label120;
                           case 1821075649:
                              break label136;
                           case 2013383341:
                        }
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -713682448) {
                     break label142;
                  }

                  var13 = 1825600371;
                  C13 var8 = (C13)var1;
                  if (!this.equals(var8)) {
                     var13 = m3245(var13, 1192505715);
                     break label136;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1719901083) {
                     var13 = 201629780;
                     byte var7 = 1;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1613038240) {
                        break label120;
                     }

                     label101:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
                           case 122223270:
                              var13 = 958609166;
                           case 359589029:
                              break label101;
                           case 999489204:
                           default:
                              break label142;
                           case 1663697691:
                        }
                     }

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13) != 246678408) {
                           throw null;
                        }

                        throw new RuntimeException();
                     } catch (RuntimeException var12) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var13)) {
                           case -921061263:
                              var13 = m3245(var13, 1036090831);
                              break;
                           case -918524669:
                              var13 = 2110408545 ^ var13;
                              break;
                           default:
                              throw new IOException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 655513096) {
                        m3245(var13, 998834067);
                        return (boolean)var7;
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -78271855) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1158173494 ^ var13)) {
                     int var10000 = 753698110 ^ var13;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 655513096 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1664962350 ^ var13)) {
                        var10000 = 544176610 ^ var13;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -921061263 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (956306644 ^ var13)) {
                           var10000 = 2093454977 ^ var13;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1719901083 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1920277614 ^ var13)) {
                              var10000 = 2076683790 ^ var13;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1206685485 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1845693012 ^ var13)) {
                                 var10000 = 1430403671 ^ var13;
                                 throw new IllegalAccessException();
                              }
                           }
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1613038240) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != (1400442232 ^ var13));

            int var19 = 333178136 ^ var13;
            throw new IllegalAccessException("double");
         }

         byte var22 = (byte)(734282240 ^ var13);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1579290625) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1579290625) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != (1061296571 ^ var13));

            int var21 = 608538063 ^ var13;
            throw new RuntimeException("double");
         }

         int var20 = 347010898 ^ var13;
         return (boolean)var22;
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -713682448) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != (963986756 ^ var13));

      int var18 = 1739644931 ^ var13;
      throw new RuntimeException("double");
   }

   public boolean equals(C13 var1) {
      int var11;
      label117: {
         var11 = 2140365716;
         label116:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -56943453) {
            var11 = 652136685;
            if (var1 != null) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 922126185) {
                  break label117;
               }

               var11 = 1857794676;
               char[] var5 = this.f3052;
               char[] var8 = var1.f3052;
               if (Arrays.equals(var5, var8)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1977455523) {
                     var11 = 284093238;
                     byte var7 = 1;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -2022221392) {
                        var11 = 408776266;

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11) != 255139314) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var12) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var11)) {
                              case -2074903423:
                                 var11 = 500696738;
                                 break;
                              case -1024757168:
                                 var11 = 890177400;
                                 break;
                              default:
                                 throw new RuntimeException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1468515391) {
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
                                 case 109219111:
                                    break;
                                 case 114109303:
                                    int var10000 = 1552531344 ^ var11;
                                    return (boolean)var7;
                                 case 430001484:
                                    return (boolean)var7;
                                 case 1875305873:
                                 default:
                                    break label117;
                              }
                           }
                        }
                     }
                  }
                  break label116;
               }

               var11 = 1855384607;
            } else {
               label95:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
                     case 189764117:
                        var11 = 1855384607;
                        break label95;
                     case 1465803032:
                     default:
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -2074903423) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 833718401);

                        throw new IllegalAccessException("double");
                     case 1854510084:
                        break label95;
                     case 1955088046:
                  }
               }
            }

            byte var23 = (byte)(1855384607 ^ var11);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1958174971) {
               int var22 = 118510839 ^ var11;
               return (boolean)var23;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1468515391) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (663800377 ^ var11)) {
               int var15 = 207639867 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1278592835 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (2044680374 ^ var11)) {
                  var15 = 1129438926 ^ var11;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1977455523 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1939932248 ^ var11)) {
                     var15 = 323298651 ^ var11;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1024757168 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (212712265 ^ var11)) {
                        var15 = 1272732542 ^ var11;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1958174971 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (922775011 ^ var11)) {
                           var15 = 292448185 ^ var11;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -56943453 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1550306093 ^ var11)) {
                              var15 = 952044245 ^ var11;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -2022221392 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (252837320 ^ var11)) {
                                 var15 = 765838543 ^ var11;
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

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 922126185) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != (1036178940 ^ var11));

      int var14 = 1694690487 ^ var11;
      throw new IOException("double");
   }

   public boolean equalsIgnoreCase(C13 var1) {
      int var40 = 1525664932;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == -679582430) {
         var40 = 1404894938;
         if (this == var1) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == -1645742382) {
               return true;
            }
         } else {
            var40 = 1104092798;
            int var11 = this.f3056;
            int var31 = var1.f3056;
            if (var11 != var31) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == 242807794) {
                  return false;
               }
            } else {
               label269: {
                  label226: {
                     label225: {
                        label224: {
                           label264: {
                              label265: {
                                 var40 = 187732518;
                                 char[] var4 = this.f3052;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == 1501860144) {
                                    var40 = 1765535537;
                                    char[] var5 = var1.f3052;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1239382411) {
                                       break label265;
                                    }

                                    var40 = 1640688696;
                                    int var18 = this.f3056;
                                    byte var32 = 1;
                                    int var6 = var18 - var32;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 240607683) {
                                       break label264;
                                    }

                                    var40 = 1785003011;

                                    label220:
                                    while (true) {
                                       if (var6 < (1785003011 ^ var40)) {
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var40)) {
                                                case 237224481:
                                                   var40 ^= 366238992;
                                                   return (boolean)((byte)(2142282002 ^ var40));
                                                case 254777751:
                                                   break;
                                                case 1217139146:
                                                default:
                                                   break label224;
                                                case 1816435320:
                                                   return (boolean)((byte)(2142282002 ^ var40));
                                             }
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1395122203) {
                                          break label224;
                                       }

                                       var40 = 150152728 ^ var40;
                                       char var7 = var4[var6];
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 348049627) {
                                          break label225;
                                       }

                                       var40 = 179903774 ^ var40;
                                       char var8 = var5[var6];
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1098266667) {
                                          break label226;
                                       }

                                       var40 = 1635473334 ^ var40;
                                       if (var7 != var8) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1252820376) {
                                             break label264;
                                          }

                                          var40 = 1213115025 ^ var40;
                                          char var28 = Character.toUpperCase(var7);
                                          char var37 = Character.toUpperCase(var8);
                                          if (var28 != var37) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == 148492562) {
                                                var40 = 2102236549 ^ var40;
                                                return (boolean)((byte)(1012314023 ^ var40));
                                             }
                                             break label225;
                                          }

                                          var40 = m3245(var40, 506654645);
                                       } else {
                                          label214:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var40)) {
                                                case 34980111:
                                                   var40 ^= 1450984740;
                                                   break label214;
                                                case 1287200911:
                                                default:
                                                   break label220;
                                                case 2014675832:
                                                   break label214;
                                                case 2084465173:
                                             }
                                          }
                                       }

                                       var6 += -1596577176 ^ var40;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != -112284486) {
                                          break label269;
                                       }

                                       label197:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var40)) {
                                             case 78668682:
                                                break;
                                             case 140595965:
                                                var40 ^= 1640403804;
                                             case 619602296:
                                                break label197;
                                             case 1107279374:
                                             default:
                                                break label265;
                                          }
                                       }

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var40) != 166700998) {
                                             throw null;
                                          }

                                          throw new RuntimeException();
                                       } catch (RuntimeException var41) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var40)) {
                                             case -318244902:
                                                var40 = 1186311493 ^ var40;
                                                break;
                                             case -142985639:
                                                var40 = m3245(var40, 637146485);
                                                break;
                                             default:
                                                throw new RuntimeException("Error in hash");
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != -659907088) {
                                             break label226;
                                          }

                                          var40 = 1903275965 ^ var40;
                                       }
                                    }
                                 }

                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1501860144) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != (292251038 ^ var40));

                                 int var10000 = 976711009 ^ var40;
                                 throw new IllegalAccessException("double");
                              }

                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1239382411) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != (1946631194 ^ var40));

                              int var56 = 2057177045 ^ var40;
                              throw new IOException("double");
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != -41613157) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (38936520 ^ var40)) {
                                 int var53 = 756715515 ^ var40;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == 1252820376 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (1795687575 ^ var40)
                                    )
                                  {
                                    var53 = 288517519 ^ var40;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == 240607683
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (961940188 ^ var40)) {
                                       var53 = 374207217 ^ var40;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1395122203) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (1494560375 ^ var40)) {
                              int var51 = 107267604 ^ var40;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == -2047709902 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (1596271094 ^ var40)) {
                                 var51 = 160453075 ^ var40;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 348049627) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (1135708216 ^ var40)) {
                           int var49 = 1951320110 ^ var40;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == 148492562 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (1918396579 ^ var40)) {
                              var49 = 2144594149 ^ var40;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 1098266667) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (1182517435 ^ var40)) {
                        int var47 = 372186776 ^ var40;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == -659907088 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (1067060575 ^ var40)) {
                           var47 = 2076807105 ^ var40;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != -1645742382) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (753994116 ^ var40)) {
               int var57 = 1073512859 ^ var40;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == -142985639 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (1679870663 ^ var40)) {
                  var57 = 369980794 ^ var40;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == -491422407 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (2102407645 ^ var40)) {
                     var57 = 1545931676 ^ var40;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == -1715892342 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (380537656 ^ var40)) {
                        var57 = 1891532330 ^ var40;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == 242807794 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (879801031 ^ var40)) {
                           var57 = 931501999 ^ var40;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == -112284486 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) == (12163676 ^ var40)) {
                              var57 = 222895328 ^ var40;
                              throw new IOException();
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != -679582430) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var40) != 2024745787);

         throw new IllegalAccessException("double");
      }
   }

   char[] getBuffer() {
      int var5 = 270722440;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -2129187776) {
         return this.f3052;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -2129187776) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 933805134
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1700183567
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1124831219
         );

         throw new IllegalAccessException();
      }
   }

   public char[] getChars(char[] var1) {
      int var22;
      label82: {
         var22 = 1902188377;
         label65:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1962362165) {
            var22 = 1946830170;
            int var7 = this.length();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1605227821) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1605227821) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 948534057);

               throw new IllegalAccessException("double");
            }

            label79: {
               var22 = 1884831394;
               if (var1 != null) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -2101218029) {
                     break label82;
                  }

                  var22 = 43961672;
                  int var11 = var1.length;
                  if (var11 >= var7) {
                     var22 = 272041325;
                     break label79;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 351693376) {
                     break label65;
                  }

                  var22 = 624977192;
               } else {
                  var22 = 624977192;
               }

               var1 = new char[var7];
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 704850241) {
                  break label82;
               }

               var22 ^= 897015877;
            }

            char[] var15 = this.f3052;
            byte var17 = (byte)(272041325 ^ var22);
            byte var5 = (byte)(272041325 ^ var22);
            System.arraycopy(var15, var17, var1, var5, var7);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -2118636696) {
               int var24 = 140744750 ^ var22;
               return var1;
            }
            break label82;
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 351693376) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1074474617 ^ var22)) {
               int var10000 = 1302690215 ^ var22;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1962362165 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1895516855 ^ var22)) {
                  var10000 = 132483058 ^ var22;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 704850241) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (437135842 ^ var22)) {
            int var25 = 1977464129 ^ var22;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -2118636696 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1302816101 ^ var22)) {
               var25 = 1038282619 ^ var22;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -2101218029 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (533000664 ^ var22)) {
                  var25 = 1271069352 ^ var22;
                  throw new IOException();
               }
            }
         }
      }
   }

   @Override
   public void getChars(int var1, int var2, char[] var3, int var4) {
      int var28 = 2041209776;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -850190973) {
         var28 = 937761438;
         if (var1 < 0) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -1087843087) {
               StringIndexOutOfBoundsException var18 = new StringIndexOutOfBoundsException(var1);
               throw var18;
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1087843087) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1922734167);

               throw new RuntimeException("double");
            }
         } else {
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28)) {
                  case 206296183:
                     var28 = 650546218;
                  case 1478335044:
                     label91:
                     if (var2 >= (650546218 ^ var28)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 909402449) {
                           var28 ^= 1715831838;
                           int var19 = this.length();
                           if (var2 <= var19) {
                              var28 = 1076317751 ^ var28;
                              if (var1 > var2) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 86126616) {
                                    var28 = 1125044223 ^ var28;
                                    String var22 = blcficqakn(m3237(), var28);
                                    StringIndexOutOfBoundsException var15 = new StringIndexOutOfBoundsException(var22);
                                    throw var15;
                                 }
                              } else {
                                 var28 = m3245(var28, 33205390);
                                 char[] var17 = this.f3052;
                                 int var25 = var2 - var1;
                                 System.arraycopy(var17, var1, var3, var4, var25);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 183981160) {
                                    int var40 = 1446216481 ^ var28;
                                    return;
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1150595742) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (621598915 ^ var28)) {
                                    int var37 = 295668599 ^ var28;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 183981160
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1003021138 ^ var28)) {
                                       var37 = 2025311340 ^ var28;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 86126616
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1989226933 ^ var28)) {
                                          var37 = 775083616 ^ var28;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 68698530) {
                              int var36 = 1624969896 ^ var28;
                              break label91;
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 68698530) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1532596676 ^ var28)) {
                              int var32 = 1495344669 ^ var28;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 909402449 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (2096748926 ^ var28)) {
                                 var32 = 672363230 ^ var28;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 22609546 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1429253079 ^ var28)) {
                                    var32 = 503553024 ^ var28;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 492064738
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1146232982 ^ var28)) {
                                       var32 = 246822194 ^ var28;
                                       throw new IOException();
                                    }
                                 }
                              }
                           }
                        }
                     } else {
                        int var10000 = 111056566 ^ var28;
                     }

                     StringIndexOutOfBoundsException var13 = new StringIndexOutOfBoundsException(var2);
                     throw var13;
                  case 1944620735:
                     break;
                  case 1950146183:
                  default:
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 46191841) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1377297707);

                     throw new IllegalAccessException("double");
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -850190973) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 750139018);

         throw new IOException("double");
      }
   }

   public String getNewLineText() {
      int var5 = 1067382287;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -50876295) {
         return this.f3053;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -50876295) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1710701948
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1696377272
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1270815557
         );

         throw new IOException();
      }
   }

   public String getNullText() {
      int var5 = 383937246;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1223469328) {
         return this.f3054;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1223469328) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 596145364
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1733886961
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 494456466
         );

         throw new RuntimeException();
      }
   }

   @Override
   public int hashCode() {
      int var6 = 564729088;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 222865409) {
         return Arrays.hashCode(this.f3052);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1910657761) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 290651615
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 222865409
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1433601677
         );

         throw new IOException();
      }
   }

   public int indexOf(char var1) {
      int var8 = 420648320;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -929780736) {
         byte var4 = 0;
         return this.indexOf(var1, var4);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 2129228106) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 2006985562
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -929780736
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 2104662998
         );

         throw new IOException();
      }
   }

   public int indexOf(char var1, int var2) {
      int var27;
      label191: {
         label179: {
            var27 = 876661936;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1576639103) {
               var27 = 1115255930;
               byte var3 = 0;
               int var24 = Math.max(var3, var2);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 332112850) {
                  var27 = 1607217007;
                  int var19 = this.f3056;
                  if (var24 >= var19) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -27165830) {
                        return -1;
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1582495557) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 744413051
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -27165830
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 522799038
                     );

                     throw new IOException("double");
                  }

                  label165:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27)) {
                        case 161203243:
                           var27 = 408424891;
                        case 964381153:
                           break label165;
                        case 1002316181:
                        default:
                           break label179;
                        case 1462803340:
                     }
                  }

                  char[] var5 = this.f3052;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1027568168) {
                     break label191;
                  }

                  var27 ^= 998412216;
                  int var6 = var24;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 517271577) {
                     var27 ^= 683437766;

                     label158:
                     while (true) {
                        int var21 = this.f3056;
                        if (var6 >= var21) {
                           var27 = m3245(var27, 1942481364);
                           return (byte)(-2023823634 ^ var27);
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1530365480) {
                           break;
                        }

                        var27 = 146043760 ^ var27;
                        char var15 = var5[var6];
                        if (var15 == var1) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 513023400) {
                              int var34 = 2021970172 ^ var27;
                              return var6;
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 513023400) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != (1245197827 ^ var27));

                           int var33 = 1680866237 ^ var27;
                           throw new RuntimeException("double");
                        }

                        var27 = 1396610767 ^ var27;
                        var6 += 1357649275 ^ var27;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -2023707694) {
                           break label191;
                        }

                        var27 = m3245(var27, 677693810);

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27) != 159994567) {
                              throw null;
                           }

                           throw new IOException();
                        } catch (IOException var28) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var27)) {
                              case -1001988029:
                                 var27 = 2134890348 ^ var27;
                                 break;
                              case 1727871872:
                                 var27 = m3245(var27, 191409172);
                                 break;
                              default:
                                 throw new IOException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1035492128) {
                              break label179;
                           }

                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27)) {
                                 case 121347354:
                                    var27 ^= 215088033;
                                    continue label158;
                                 case 308819423:
                                    break;
                                 case 1116672338:
                                    continue label158;
                                 case 1786815179:
                                 default:
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1001988029) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != (1336487586 ^ var27));

                                    int var10000 = 1570455589 ^ var27;
                                    throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 332112850) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (78312477 ^ var27)) {
                  int var35 = 710324659 ^ var27;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -989280117 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1778467579 ^ var27)) {
                     var35 = 1746044786 ^ var27;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1576639103 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (349345158 ^ var27)) {
                        var35 = 1056001790 ^ var27;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1530365480 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (478201026 ^ var27)) {
                           var35 = 983820061 ^ var27;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 517271577 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (590209559 ^ var27)) {
                              var35 = 641655240 ^ var27;
                              throw new IllegalAccessException();
                           }
                        }
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1035492128) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != (1048923191 ^ var27));

         int var32 = 1104195527 ^ var27;
         throw new IllegalAccessException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1027568168) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1587182057 ^ var27)) {
            int var40 = 200654769 ^ var27;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -2023707694 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (597699407 ^ var27)) {
               var40 = 984466373 ^ var27;
               throw new RuntimeException("double");
            }
         }
      }
   }

   public int indexOf(String var1) {
      int var8 = 206787873;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1654302984) {
         byte var4 = 0;
         return this.indexOf(var1, var4);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1654302984) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1098796079
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1953419953
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 405605430
         );

         throw new IOException();
      }
   }

   public int indexOf(String var1, int var2) {
      int var59 = 1938871904;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == -1668893949) {
         label372: {
            label424: {
               label369: {
                  label368: {
                     var59 = 1274487553;
                     byte var3 = 0;
                     int var56 = Math.max(var3, var2);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == 1605965834) {
                        var59 = 126527035;
                        if (var1 == null) {
                           var59 = m3245(var59, 714021455);
                           return (byte)(-755350645 ^ var59);
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1012216280) {
                           break label368;
                        }

                        var59 = 784977062;
                        int var40 = this.f3056;
                        if (var56 >= var40) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1984849201) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1984849201) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1641738554);

                              throw new IOException("double");
                           }

                           var59 = 755350644;
                           return (byte)(-755350645 ^ var59);
                        }

                        label364:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var59)) {
                              case 81893236:
                                 break;
                              case 178704968:
                                 var59 = 218550553;
                              case 780045983:
                                 break label364;
                              case 961040060:
                              default:
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 403358971) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1124268779);

                                 throw new IllegalAccessException("double");
                           }
                        }

                        int var7 = var1.length();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1748404424) {
                           break label369;
                        }

                        var59 = 501723253 ^ var59;
                        byte var41 = (byte)(283205997 ^ var59);
                        if (var7 == var41) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == -2029319328) {
                              var59 = 1066622083 ^ var59;
                              byte var5 = (byte)(796016111 ^ var59);
                              char var43 = var1.charAt(var5);
                              return this.indexOf(var43, var56);
                           }
                           break label372;
                        }

                        var59 = m3245(var59, 1545914718);
                        if (var7 != (1288022066 ^ var59)) {
                           var59 = 1572692279 ^ var59;
                           int var45 = this.f3056;
                           if (var7 > var45) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == -1949939672) {
                                 var59 = 996461506 ^ var59;
                                 return (byte)(-706478792 ^ var59);
                              }
                              break label372;
                           }

                           var59 = m3245(var59, 1912487865);
                           char[] var8 = this.f3052;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 70759907) {
                              break label369;
                           }

                           var59 = 1692326784 ^ var59;
                           int var26 = this.f3056;
                           int var27 = var26 - var7;
                           byte var47 = (byte)(72887613 ^ var59);
                           int var9 = var27 + var47;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 583100896) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 583100896) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != (966656828 ^ var59));

                              int var85 = 1624361039 ^ var59;
                              throw new RuntimeException("double");
                           }

                           var59 = 1229221785 ^ var59;
                           int var10 = var56;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1759647018) {
                              break label368;
                           }

                           var59 ^= 377909309;

                           label354:
                           while (var10 < var9) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -590244670) {
                                 break label369;
                              }

                              var59 ^= 484790143;
                              int var11 = (byte)(1199537639 ^ var59);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1006366522) {
                                 break label369;
                              }

                              var59 = 1761408405 ^ var59;

                              while (var11 < var7) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 2082227089) {
                                    break label424;
                                 }

                                 var59 = 665606761 ^ var59;
                                 char var34 = var1.charAt(var11);
                                 int var55 = var10 + var11;
                                 char var52 = var8[var55];
                                 if (var34 != var52) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1098813656) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1098813656) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != (2104118226 ^ var59));

                                       int var81 = 216908200 ^ var59;
                                       throw new RuntimeException("double");
                                    }

                                    var59 = 305739349 ^ var59;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -793304464) {
                                       break label369;
                                    }

                                    label343:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var59)) {
                                          case 42745921:
                                             var59 ^= 94731089;
                                             break label343;
                                          case 1012590143:
                                             break;
                                          case 1099315923:
                                             break label343;
                                          case 1549120920:
                                          default:
                                             break label368;
                                       }
                                    }

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var59) != 225188863) {
                                          throw null;
                                       }

                                       throw new RuntimeException();
                                    } catch (RuntimeException var61) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var59)) {
                                          case -40044296:
                                             var59 = m3245(var59, 938563948);
                                             break;
                                          case 961975009:
                                             var59 = 258479151 ^ var59;
                                             break;
                                          default:
                                             throw new RuntimeException("Error in hash");
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1108751257) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1108751257) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != (56758187 ^ var59));

                                          int var80 = 673101548 ^ var59;
                                          throw new IllegalAccessException("double");
                                       }

                                       var59 = m3245(var59, 700465772);
                                       var10 += 25330718 ^ var59;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 202645752) {
                                          break label424;
                                       }

                                       label330:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var59)) {
                                             case 23747167:
                                                var59 ^= 1652808832;
                                                break label330;
                                             case 86867648:
                                                break;
                                             case 1301701713:
                                             default:
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -1790084702) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != (109352564 ^ var59));

                                                int var79 = 52523319 ^ var59;
                                                throw new RuntimeException("double");
                                             case 1446772784:
                                                break label330;
                                          }
                                       }

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var59) != 265484469) {
                                             throw null;
                                          }

                                          throw new RuntimeException();
                                       } catch (RuntimeException var60) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var59)) {
                                             case 403358971:
                                                var59 = 2063242619 ^ var59;
                                                break;
                                             case 1206191019:
                                                var59 = 1896312209 ^ var59;
                                                break;
                                             default:
                                                throw new IllegalAccessException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -807506144) {
                                          break label368;
                                       }

                                       var59 = m3245(var59, 1113718652);
                                       continue label354;
                                    }
                                 }

                                 var59 = 1711573875 ^ var59;
                                 var11 += 1848334697 ^ var59;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1901775683) {
                                    break label368;
                                 }

                                 var59 = m3245(var59, 150304960);

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var59) != 122554347) {
                                       throw null;
                                    }

                                    throw new IllegalAccessException();
                                 } catch (IllegalAccessException var62) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var59)) {
                                       case -1790084702:
                                          var59 = 330121562 ^ var59;
                                          break;
                                       case 921767235:
                                          var59 = m3245(var59, 668651462);
                                          break;
                                       default:
                                          throw new IllegalAccessException("Error in hash");
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 136803186) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 136803186) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != (106471072 ^ var59));

                                       int var78 = 118527775 ^ var59;
                                       throw new IOException("double");
                                    }

                                    var59 = 1854367260 ^ var59;
                                 }
                              }

                              int var84 = 1440336472 ^ var59;
                              return var10;
                           }

                           var59 = m3245(var59, 1569892858);
                           return (byte)(-101227363 ^ var59);
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == 1714241938) {
                           int var77 = 1396080531 ^ var59;
                           return var56;
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1605965834) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (137786644 ^ var59)) {
                           int var10000 = 309742255 ^ var59;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == 1714241938 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (1239328388 ^ var59)) {
                              var10000 = 2067668675 ^ var59;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1012216280) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (330492694 ^ var59)) {
                        int var98 = 1051153806 ^ var59;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == -807506144 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (1592998865 ^ var59)) {
                           var98 = 151925794 ^ var59;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == 1759647018 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (37862354 ^ var59)) {
                              var98 = 685242126 ^ var59;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == 1901775683 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (2096288431 ^ var59)) {
                                 var98 = 1604387956 ^ var59;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == -6374136 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (689371718 ^ var59)) {
                                    var98 = 411789811 ^ var59;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 1747837857) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (352090008 ^ var59)) {
                     int var88 = 1861839677 ^ var59;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == 809818896 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (934341807 ^ var59)) {
                        var88 = 897689598 ^ var59;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == -40044296 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (612709315 ^ var59)) {
                           var88 = 181965553 ^ var59;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == 70759907 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (1546873212 ^ var59)) {
                              var88 = 692253165 ^ var59;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == 961975009 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (273396553 ^ var59)) {
                                 var88 = 2027594650 ^ var59;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == 1748404424 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (813745057 ^ var59)) {
                                    var88 = 2101942524 ^ var59;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == -590244670
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (1191640606 ^ var59)) {
                                       var88 = 2093703515 ^ var59;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == 1006366522
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (273382558 ^ var59)) {
                                          var88 = 565051348 ^ var59;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == 1356863033
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (943628569 ^ var59)) {
                                             var88 = 1404261340 ^ var59;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == -793304464
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (1983934246 ^ var59)) {
                                                var88 = 1452632301 ^ var59;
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
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 202645752) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (146016789 ^ var59)) {
                  int var82 = 1107077727 ^ var59;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == 2082227089 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (1380954272 ^ var59)) {
                     var82 = 1397605286 ^ var59;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -2029319328) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (779350814 ^ var59)) {
               int var86 = 11801765 ^ var59;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == -1949939672 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) == (1862200539 ^ var59)) {
                  var86 = 480710450 ^ var59;
                  throw new RuntimeException("double");
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != -1668893949) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var59) != 559740083);

         throw new RuntimeException("double");
      }
   }

   public int indexOf(C275 var1) {
      int var8 = 506394003;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -243815272) {
         byte var4 = 0;
         return this.indexOf(var1, var4);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -243815272) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 2096410078
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1270822831
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1897810247
         );

         throw new IOException();
      }
   }

   public int indexOf(C275 var1, int var2) {
      int var34;
      label218: {
         var34 = 1378531119;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1856652934) {
            var34 = 317559997;
            byte var3 = 0;
            int var29 = Math.max(var3, var2);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1754487320) {
               break label218;
            }

            var34 = 22955525;
            if (var1 == null) {
               var34 = m3245(var34, 1438153457);
               return (byte)(-1424375029 ^ var34);
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 183644200) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 183644200) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1968404159);

               throw new IOException("double");
            }

            var34 = 197862603;
            int var26 = this.f3056;
            if (var29 >= var26) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1582900824) {
                  var34 = 1424375028;
                  return (byte)(-1424375029 ^ var34);
               }
               break label218;
            }

            var34 = m3245(var34, 99214269);
            int var8 = this.f3056;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1897282480) {
               var34 = 1176073949 ^ var34;
               char[] var9 = this.f3052;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1105038682) {
                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1595186339) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (839945703 ^ var34)) {
                        int var51 = 1645945878 ^ var34;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1105038682 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (609839119 ^ var34)) {
                           var51 = 1315401787 ^ var34;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               var34 = 1529843126 ^ var34;
               int var10 = var29;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1734221592) {
                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1229046886) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1796787096 ^ var34)) {
                        int var49 = 640675207 ^ var34;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1734221592 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (2033225087 ^ var34)) {
                           var49 = 1018210290 ^ var34;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }

               var34 = 444511882 ^ var34;

               while (var10 < var8) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1263817912) {
                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1263817912) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (2003108848 ^ var34)) {
                           int var43 = 1888910629 ^ var34;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1046794806 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (687367762 ^ var34)) {
                              var43 = 1276240454 ^ var34;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1489901662 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (100480702 ^ var34)) {
                                 var43 = 652819056 ^ var34;
                                 throw new IOException();
                              }
                           }
                        }
                     }
                  }

                  var34 = 1415838513 ^ var34;
                  if (var1.isMatch(var9, var10, var29, var8) > (1560900006 ^ var34)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -397701838) {
                        int var42 = 87692319 ^ var34;
                        return var10;
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -397701838) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != (915244677 ^ var34));

                     int var41 = 1929038794 ^ var34;
                     throw new RuntimeException("double");
                  }

                  label174:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34)) {
                        case 71438648:
                           var34 ^= 894743394;
                           break label174;
                        case 714729156:
                        default:
                           break label218;
                        case 1066241164:
                           break label174;
                        case 1091084664:
                     }
                  }

                  var10 += 1750975173 ^ var34;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1122899491) {
                     break label218;
                  }

                  var34 = m3245(var34, 1049232823);

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34) != 138560697) {
                        throw null;
                     }

                     throw new RuntimeException();
                  } catch (RuntimeException var33) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var34)) {
                        case -1229046886:
                           var34 = 1013237709 ^ var34;
                           break;
                        case 1595186339:
                           var34 = 22123306 ^ var34;
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1436026355) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1436026355) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != (2037004483 ^ var34));

                        int var10000 = 520916150 ^ var34;
                        throw new IOException("double");
                     }

                     var34 = m3245(var34, 1675201065);
                  }
               }

               label194:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34)) {
                     case 37643758:
                        var34 ^= 556214792;
                        return (byte)(-676176032 ^ var34);
                     case 273991900:
                        break;
                     case 506721950:
                        return (byte)(-676176032 ^ var34);
                     case 1587210003:
                     default:
                        break label194;
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1114440953) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (615085911 ^ var34)) {
               int var46 = 396801766 ^ var34;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1856652934 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (2038648530 ^ var34)) {
                  var46 = 1490261356 ^ var34;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1897282480 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (360999998 ^ var34)) {
                     var46 = 2001963129 ^ var34;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1122899491) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (899204998 ^ var34)) {
            int var53 = 502006528 ^ var34;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1754487320 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (470922185 ^ var34)) {
               var53 = 456542918 ^ var34;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1582900824 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1666707138 ^ var34)) {
                  var53 = 1868126953 ^ var34;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   public C13 insert(int var1, boolean var2) {
      int var54;
      label126: {
         label125: {
            var54 = 312294136;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -1796614208) {
               var54 = 993981751;
               this.validateIndex(var1);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -638080583) {
                  break label125;
               }

               var54 = 933349731;
               if (var2) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -1123136743) {
                     var54 = 617847696;
                     int var22 = this.f3056;
                     int var5 = f3051;
                     int var23 = var22 + var5;
                     this.ensureCapacity(var23);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 647814273) {
                        break label125;
                     }

                     var54 = 143756916;
                     char[] var13 = this.f3052;
                     char[] var32 = this.f3052;
                     int var7 = f3051;
                     int var36 = var1 + var7;
                     int var40 = this.f3056;
                     int var41 = var40 - var1;
                     System.arraycopy(var13, var1, var32, var36, var41);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 1150055328) {
                        var54 = 1467401377;
                        this.m3212(var1);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -1145690870) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -1145690870) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 178370974);

                           throw new RuntimeException("double");
                        }

                        var54 = 1375538933;

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var54) != 249175303) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var50) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var54)) {
                              case -1880590422:
                                 var54 = 806363363;
                                 break;
                              case -29802359:
                                 var54 = 1579812359;
                                 break;
                              default:
                                 throw new RuntimeException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -2139027687) {
                           m3245(var54, 834991968);
                           return this;
                        }
                     }
                  }
               } else {
                  var54 = m3245(var54, 138928902);
                  int var27 = this.f3056;
                  int var33 = f3050;
                  int var28 = var27 + var33;
                  this.ensureCapacity(var28);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -13544663) {
                     break label126;
                  }

                  var54 = 2005828898 ^ var54;
                  char[] var19 = this.f3052;
                  char[] var35 = this.f3052;
                  int var42 = f3050;
                  int var38 = var1 + var42;
                  int var44 = this.f3056;
                  int var45 = var44 - var1;
                  System.arraycopy(var19, var1, var35, var38, var45);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 1128626746) {
                     var54 = 1365378160 ^ var54;
                     this.m3211(var1);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -933930568) {
                        int var61 = 417234100 ^ var54;
                        return this;
                     }
                     break label126;
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -1880590422) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1238013319 ^ var54)) {
                  int var10000 = 498626495 ^ var54;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 245808152 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1418754086 ^ var54)) {
                     var10000 = 1724466399 ^ var54;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -2139027687 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (693474907 ^ var54)) {
                        var10000 = 1405803861 ^ var54;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 1128626746 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (196801896 ^ var54)) {
                           var10000 = 905836703 ^ var54;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -1123136743 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (929329600 ^ var54)) {
                              var10000 = 1331790566 ^ var54;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 1150055328 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (156588509 ^ var54)) {
                                 var10000 = 625727378 ^ var54;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -1796614208
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (2011615086 ^ var54)) {
                                    var10000 = 478636679 ^ var54;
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
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -638080583) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1266522409 ^ var54)) {
               int var64 = 1414145697 ^ var54;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 647814273 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (130402611 ^ var54)) {
                  var64 = 1975315035 ^ var54;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -13544663) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (290495377 ^ var54)) {
            int var62 = 1942793761 ^ var54;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -933930568 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (520364094 ^ var54)) {
               var62 = 604846222 ^ var54;
               throw new RuntimeException("double");
            }
         }
      }
   }

   public C13 insert(int var1, char var2) {
      int var34 = 44066348;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 352530784) {
         var34 = 2133405026;
         this.validateIndex(var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -112628973) {
            var34 = 167994372;
            int var18 = this.f3056;
            byte var5 = 1;
            int var19 = var18 + var5;
            this.ensureCapacity(var19);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1343954976) {
               var34 = 210251405;
               char[] var12 = this.f3052;
               char[] var25 = this.f3052;
               byte var7 = 1;
               int var28 = var1 + var7;
               int var30 = this.f3056;
               int var31 = var30 - var1;
               System.arraycopy(var12, var1, var25, var28, var31);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1682011240) {
                  var34 = 1291752431;
                  char[] var14 = this.f3052;
                  var14[var1] = var2;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1744084858) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1744084858) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1146755258
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 814770570
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1334075937
                     );

                     throw new RuntimeException("double");
                  }

                  var34 = 341463129;
                  int var22 = this.f3056;
                  byte var27 = 1;
                  int var23 = var22 + var27;
                  this.f3056 = var23;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1563262264) {
                     return this;
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1682011240) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1017994041 ^ var34)) {
               int var10000 = 1777682704 ^ var34;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1563262264 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (537866710 ^ var34)) {
                  var10000 = 910350143 ^ var34;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1343954976 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1226958482 ^ var34)) {
                     var10000 = 1021532364 ^ var34;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -112628973 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (855923668 ^ var34)) {
                        var10000 = 1804261410 ^ var34;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 352530784) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1528016661);

         throw new IOException("double");
      }
   }

   public C13 insert(int var1, char[] var2) {
      int var46 = 220445306;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1763562448) {
         var46 = 1204130520;
         this.validateIndex(var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1043109570) {
            var46 = 473816034;
            if (var2 != null) {
               var46 = m3245(var46, 652004471);
               int var9 = var2.length;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -687293271) {
                  var46 = 240139474 ^ var46;
                  if (var9 > (884026183 ^ var46)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1517725127) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1517725127) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (2053737205 ^ var46));

                        int var61 = 346354073 ^ var46;
                        throw new IllegalAccessException("double");
                     }

                     var46 = 363925855 ^ var46;
                     int var24 = this.f3056;
                     int var25 = var24 + var9;
                     this.ensureCapacity(var25);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 134336705) {
                        var46 = 552894298 ^ var46;
                        char[] var17 = this.f3052;
                        char[] var32 = this.f3052;
                        int var38 = var1 + var9;
                        int var41 = this.f3056;
                        int var42 = var41 - var1;
                        System.arraycopy(var17, var1, var32, var38, var42);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 262285840) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 262285840) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (1452779751 ^ var46));

                           int var60 = 1305432665 ^ var46;
                           throw new RuntimeException("double");
                        }

                        var46 = 548680846 ^ var46;
                        byte var27 = (byte)(557871564 ^ var46);
                        char[] var34 = this.f3052;
                        System.arraycopy(var2, var27, var34, var1, var9);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 168005217) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 168005217) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (775676149 ^ var46));

                           int var59 = 1200010890 ^ var46;
                           throw new IOException("double");
                        }

                        var46 = 1544018894 ^ var46;
                        int var28 = this.f3056;
                        int var29 = var28 + var9;
                        this.f3056 = var29;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -365080557) {
                           int var58 = 1401599117 ^ var46;
                           return this;
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -365080557) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1164031621 ^ var46)) {
                           int var56 = 185298032 ^ var46;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 134336705 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (415607716 ^ var46)) {
                              var56 = 944457182 ^ var46;
                              throw new IOException("double");
                           }
                        }
                     }
                  } else {
                     int var55 = 444347848 ^ var46;
                     return this;
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -687293271) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (1555333581 ^ var46));

               int var54 = 1299761051 ^ var46;
               throw new IllegalAccessException("double");
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -504439024) {
               String var37 = this.f3054;
               return this.insert(var1, var37);
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1763562448) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (367435473 ^ var46)) {
            int var10000 = 1793539219 ^ var46;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1043109570 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (872440909 ^ var46)) {
               var10000 = 1932921972 ^ var46;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -504439024 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (502172329 ^ var46)) {
                  var10000 = 166565398 ^ var46;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public C13 insert(int var1, char[] var2, int var3, int var4) {
      int var75;
      label202: {
         label195: {
            label176: {
               label175: {
                  var75 = 1593252773;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == -138879702) {
                     var75 = 1524048875;
                     this.validateIndex(var1);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -692510886) {
                        break label175;
                     }

                     var75 = 1542316589;
                     if (var2 == null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == -546369174) {
                           String var41 = this.f3054;
                           return this.insert(var1, var41);
                        }
                     } else {
                        var75 = m3245(var75, 513503908);
                        if (var3 < (1165398153 ^ var75)) {
                           var75 = 1742841157 ^ var75;
                           break label202;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == 733250634) {
                           var75 = 523573776 ^ var75;
                           int var30 = var2.length;
                           if (var3 > var30) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -769895222) {
                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -2059695581) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (1332188048 ^ var75)) {
                                       int var87 = 1178122544 ^ var75;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == -769895222
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (2063473312 ^ var75)) {
                                          var87 = 1781344859 ^ var75;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }

                              var75 = 2027208533 ^ var75;
                              break label202;
                           }

                           label167:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var75)) {
                                 case 249726667:
                                    var75 ^= 1875464479;
                                    break label167;
                                 case 397467023:
                                    break;
                                 case 474167993:
                                    break label167;
                                 case 789031992:
                                 default:
                                    break label175;
                              }
                           }

                           if (var4 < (898292614 ^ var75)) {
                              var75 = 1635040819 ^ var75;
                              break label195;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -1403593679) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -1403593679) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != (1316758862 ^ var75));

                              int var86 = 1548692056 ^ var75;
                              throw new RuntimeException("double");
                           }

                           var75 = 244131823 ^ var75;
                           int var18 = var3 + var4;
                           int var33 = var2.length;
                           if (var18 > var33) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -666901687) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -666901687) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != (725884420 ^ var75));

                                 int var85 = 633501501 ^ var75;
                                 throw new IllegalAccessException("double");
                              }

                              var75 = 1878628828 ^ var75;
                              break label195;
                           }

                           var75 = 1016758098 ^ var75;
                           if (var4 <= (127763259 ^ var75)) {
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var75)) {
                                    case 47569188:
                                       break;
                                    case 119778458:
                                       int var84 = 1016235059 ^ var75;
                                       return this;
                                    case 1589651144:
                                    default:
                                       break label176;
                                    case 2034169570:
                                       return this;
                                 }
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != 1022106072) {
                              break label176;
                           }

                           var75 = 163409981 ^ var75;
                           int var35 = this.f3056;
                           int var36 = var35 + var4;
                           this.ensureCapacity(var36);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == 1896323120) {
                              var75 = 1204864177 ^ var75;
                              char[] var23 = this.f3052;
                              char[] var48 = this.f3052;
                              int var59 = var1 + var4;
                              int var64 = this.f3056;
                              int var65 = var64 - var1;
                              System.arraycopy(var23, var1, var48, var59, var65);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != 1333902778) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != 1333902778) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != (143336780 ^ var75));

                                 int var81 = 1530743357 ^ var75;
                                 throw new IllegalAccessException("double");
                              }

                              var75 = 448857480 ^ var75;
                              char[] var50 = this.f3052;
                              System.arraycopy(var2, var3, var50, var1, var4);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -1719037446) {
                                 break label175;
                              }

                              var75 = 2060801282 ^ var75;
                              int var39 = this.f3056;
                              int var40 = var39 + var4;
                              this.f3056 = var40;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == 1327708649) {
                                 int var80 = 317415477 ^ var75;
                                 return this;
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != 733250634) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (1596429023 ^ var75)) {
                        int var10000 = 939306019 ^ var75;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == -546369174 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (1133172656 ^ var75)) {
                           var10000 = 1225048521 ^ var75;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == 1896323120 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (1803568208 ^ var75)) {
                              var10000 = 1948349158 ^ var75;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == 1327708649 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (2089558577 ^ var75)) {
                                 var10000 = 34976719 ^ var75;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == -138879702 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (906947420 ^ var75)) {
                                    var10000 = 1494677393 ^ var75;
                                    throw new IllegalAccessException();
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != -692510886) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (1576197585 ^ var75)) {
                     int var89 = 903163678 ^ var75;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == -1719037446 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (524008424 ^ var75)) {
                        var89 = 946229387 ^ var75;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) != 347713121) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (316953000 ^ var75)) {
                  int var82 = 765821147 ^ var75;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == 1022106072 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var75) == (293643961 ^ var75)) {
                     var82 = 2064984622 ^ var75;
                     throw new IOException("double");
                  }
               }
            }
         }

         StringBuilder var52 = new StringBuilder();
         String var61 = blcficqakn(m3238(), var75);
         StringBuilder var53 = var52.append(var61);
         String var55 = var53.append(var4).toString();
         StringIndexOutOfBoundsException var27 = new StringIndexOutOfBoundsException(var55);
         throw var27;
      }

      StringBuilder var42 = new StringBuilder();
      String var56 = blcficqakn(m3239(), var75);
      StringBuilder var43 = var42.append(var56);
      String var45 = var43.append(var3).toString();
      StringIndexOutOfBoundsException var15 = new StringIndexOutOfBoundsException(var45);
      throw var15;
   }

   public C13 insert(int var1, double var2) {
      int var12 = 1736718170;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1008843475) {
         String var9 = String.valueOf(var2);
         return this.insert(var1, var9);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 502756546) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1153326642
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1008843475
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 2064065062
         );

         throw new IOException();
      }
   }

   public C13 insert(int var1, float var2) {
      int var10 = 2026484392;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -967994045) {
         String var7 = String.valueOf(var2);
         return this.insert(var1, var7);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -967994045) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 75447620
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -10614167
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1844227016
         );

         throw new RuntimeException();
      }
   }

   public C13 insert(int var1, int var2) {
      int var10 = 513768446;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -184819728) {
         String var7 = String.valueOf(var2);
         return this.insert(var1, var7);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -184819728) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 821235042
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1008369262
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 515961000
         );

         throw new RuntimeException();
      }
   }

   public C13 insert(int var1, long var2) {
      int var12 = 1084952687;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 89686906) {
         String var9 = String.valueOf(var2);
         return this.insert(var1, var9);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 89686906) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1266197356
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -654793846
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 828765815
         );

         throw new IOException();
      }
   }

   public C13 insert(int var1, Object var2) {
      int var16 = 1901948192;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1964283645) {
         var16 = 1912629224;
         if (var2 != null) {
            m3245(var16, 118406829);
            String var13 = var2.toString();
            return this.insert(var1, var13);
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1878835389) {
            String var11 = this.f3054;
            return this.insert(var1, var11);
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -1964283645) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (910988073 ^ var16)) {
            int var10000 = 682439403 ^ var16;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1878835389 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (537508963 ^ var16)) {
               var10000 = 1850860141 ^ var16;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 634228394 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (101607169 ^ var16)) {
                  var10000 = 2109456051 ^ var16;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public C13 insert(int var1, String var2) {
      int var44 = 344493901;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1539016088) {
         label150: {
            label149: {
               label148: {
                  var44 = 973394367;
                  this.validateIndex(var1);
                  label147:
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -802779655) {
                     var44 = 1763275633;
                     if (var2 == null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1221303179) {
                           break label147;
                        }

                        var44 = 780902699;
                        var2 = this.f3054;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1952254297) {
                           break label148;
                        }

                        var44 = 40542214;
                     } else {
                        var44 = m3245(var44, 1802752887);
                     }

                     if (var2 == null) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                              case 38007919:
                                 int var61 = 1040403994 ^ var44;
                                 return this;
                              case 437619577:
                                 return this;
                              case 722290617:
                              default:
                                 break label148;
                              case 1474093365:
                           }
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 324337712) {
                        var44 = 615072319 ^ var44;
                        int var9 = var2.length();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 908005833) {
                           break label149;
                        }

                        var44 = 1020151579 ^ var44;
                        if (var9 <= (437101858 ^ var44)) {
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                                 case 41580028:
                                    int var56 = 644107070 ^ var44;
                                    return this;
                                 case 110259238:
                                 default:
                                    break label150;
                                 case 290630045:
                                    break;
                                 case 1745722569:
                                    return this;
                              }
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -798152432) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -798152432) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (993943225 ^ var44));

                           int var54 = 2073359756 ^ var44;
                           throw new IOException("double");
                        }

                        var44 ^= 1084897225;
                        int var19 = this.f3056;
                        int var10 = var19 + var9;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -717449382) {
                           break label150;
                        }

                        var44 = 1231741951 ^ var44;
                        this.ensureCapacity(var10);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1637119840) {
                           break label148;
                        }

                        var44 = 808966326 ^ var44;
                        char[] var24 = this.f3052;
                        char[] var33 = this.f3052;
                        int var35 = var1 + var9;
                        int var39 = this.f3056;
                        int var40 = var39 - var1;
                        System.arraycopy(var24, var1, var33, var35, var40);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 534072593) {
                           break label149;
                        }

                        var44 = 1268696932 ^ var44;
                        this.f3056 = var10;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1126397491) {
                           var44 ^= 1894562109;
                           byte var32 = (byte)(411621371 ^ var44);
                           char[] var37 = this.f3052;
                           var2.getChars(var32, var9, var37, var1);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1001996328) {
                              int var53 = 618740199 ^ var44;
                              return this;
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -802779655) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (36287432 ^ var44)) {
                        int var10000 = 685873378 ^ var44;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1221303179 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1426231565 ^ var44)) {
                           var10000 = 1124892357 ^ var44;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -481333023 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (4405981 ^ var44)) {
                              var10000 = 1280537558 ^ var44;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1126397491 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (668339609 ^ var44)) {
                                 var10000 = 1968789707 ^ var44;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1001996328
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1448471664 ^ var44)) {
                                    var10000 = 1064259623 ^ var44;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 324337712
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1458940286 ^ var44)) {
                                       var10000 = 1931777076 ^ var44;
                                       throw new RuntimeException();
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1952254297) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1090009145 ^ var44)) {
                     int var59 = 1563943659 ^ var44;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1637119840 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1155998393 ^ var44)) {
                        var59 = 913450678 ^ var44;
                        throw new IOException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 534072593) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (293034190 ^ var44)) {
                  int var57 = 1429081055 ^ var44;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 908005833 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1385159260 ^ var44)) {
                     var57 = 2072776513 ^ var44;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -717449382) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (1964439602 ^ var44));

         int var55 = 2066222420 ^ var44;
         throw new IOException("double");
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1539016088) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1370168762);

         throw new IllegalAccessException("double");
      }
   }

   @Override
   public boolean isEmpty() {
      int var6 = 870881567;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1622882055) {
         var6 = 2068067657;
         if (this.f3056 != 0) {
            var6 = 987916331;
            boolean var14 = false;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -686603943) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -686603943) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1059369870);

               throw new IllegalAccessException("double");
            }

            return var14;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -635327925) {
            var6 = 354105616;
            boolean var3 = true;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1462122368) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1462122368) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1568354117);

               throw new RuntimeException("double");
            }

            var6 = m3245(var6, 1340970888);

            try {
               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var6) != 4040880) {
                  throw null;
               }

               throw new IOException();
            } catch (IOException var7) {
               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var6)) {
                  case -1450889798:
                     var6 = m3245(var6, 146606532);
                     break;
                  case -675973950:
                     var6 = m3245(var6, 125502187);
                     break;
                  default:
                     throw new IllegalAccessException("Error in hash");
               }
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -328375398) {
               label86:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var6)) {
                     case 88220563:
                        int var13 = 1250636292 ^ var6;
                        return var3;
                     case 1026563063:
                        break;
                     case 1049316657:
                        return var3;
                     case 1877989198:
                     default:
                        break label86;
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1622882055) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1972642890 ^ var6)) {
            int var10000 = 102884189 ^ var6;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -328375398 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1242667389 ^ var6)) {
               var10000 = 1273158552 ^ var6;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -635327925 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1495460006 ^ var6)) {
                  var10000 = 1012824842 ^ var6;
                  throw new IOException();
               }
            }
         }
      }
   }

   public boolean isNotEmpty() {
      int var6 = 501963406;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -279260048) {
         var6 = 1449753332;
         if (this.f3056 != 0) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1286875230) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1286875230) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1811759228);

               throw new RuntimeException("double");
            }

            var6 = 1801677379;
            boolean var3 = true;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1528517147) {
               var6 = m3245(var6, 1036763893);

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var6) != 132550728) {
                     throw null;
                  }

                  throw new IllegalAccessException();
               } catch (IllegalAccessException var7) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var6)) {
                     case -1727178134:
                        var6 = 632136622 ^ var6;
                        break;
                     case -1253751374:
                        var6 = 539271253 ^ var6;
                        break;
                     default:
                        throw new RuntimeException("Error in hash");
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1268758757) {
                  m3245(var6, 1568052950);
                  return var3;
               }
            }
         } else {
            var6 = 1054337315;
            boolean var14 = false;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -155236071) {
               return var14;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1268758757) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1792212638 ^ var6)) {
               int var10000 = 615111619 ^ var6;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -155236071 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1737669264 ^ var6)) {
                  var10000 = 388334298 ^ var6;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1528517147 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1522188932 ^ var6)) {
                     var10000 = 598192467 ^ var6;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1727178134 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1689104714 ^ var6)) {
                        var10000 = 1840183749 ^ var6;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -279260048) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1415453909);

         throw new RuntimeException("double");
      }
   }

   public boolean isReallocated() {
      int var6 = 884277233;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1515716727) {
         var6 = 43371159;
         if (this.f3055 <= 0) {
            label84:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var6)) {
                  case 40660856:
                     var6 = 1919219669;
                  case 509720995:
                     byte var16 = (byte)(1919219669 ^ var6);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1826111829) {
                        int var15 = 1638554476 ^ var6;
                        return (boolean)var16;
                     }
                     break label84;
                  case 478027555:
                     break;
                  case 1484551491:
                  default:
                     break label84;
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1826111829) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != (291122773 ^ var6));

            int var14 = 461623759 ^ var6;
            throw new RuntimeException("double");
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 346969272) {
            var6 = 1678994789;
            byte var3 = 1;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 547056427) {
               label91:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var6)) {
                     case 31836128:
                        var6 = 1513091672;
                     case 143061950:
                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var6) != 247250853) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var7) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var6)) {
                              case -780168510:
                                 var6 = m3245(var6, 276925734);
                                 break;
                              case -624157549:
                                 var6 ^= 838335724;
                                 break;
                              default:
                                 throw new IOException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1433664498) {
                           m3245(var6, 1499517895);
                           return (boolean)var3;
                        }
                     case 567421600:
                     default:
                        break label91;
                     case 1894989073:
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -624157549) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1526039056 ^ var6)) {
            int var10000 = 1887386732 ^ var6;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 346969272 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (147527335 ^ var6)) {
               var10000 = 798184629 ^ var6;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1515716727 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (687372524 ^ var6)) {
                  var10000 = 1623770652 ^ var6;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -780168510 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1978216424 ^ var6)) {
                     var10000 = 2077834194 ^ var6;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1636473400 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1163557723 ^ var6)) {
                        var10000 = 1558192809 ^ var6;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 547056427 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1523343379 ^ var6)) {
                           var10000 = 1650746472 ^ var6;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1433664498 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1913149352 ^ var6)) {
                              var10000 = 828321574 ^ var6;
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

   public int lastIndexOf(char var1) {
      int var11 = 1497566561;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -904369398) {
         int var7 = this.f3056;
         byte var5 = 1;
         int var8 = var7 - var5;
         return this.lastIndexOf(var1, var8);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -410624096) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 2058996443
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -904369398
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1205974654
         );

         throw new IOException();
      }
   }

   public int lastIndexOf(char var1, int var2) {
      int var25 = 96690379;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 773523032) {
         label264: {
            label244: {
               var25 = 411894196;
               int var18 = this.f3056;
               int var17;
               if (var2 >= var18) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -999813728) {
                     break label264;
                  }

                  var25 = 50971857;
                  int var16 = this.f3056;
                  byte var21 = 1;
                  var17 = var16 - var21;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 407774856) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 407774856) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 280988407);

                     throw new IOException("double");
                  }

                  label222:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25)) {
                        case 47786890:
                           var25 = 1057673951;
                           break label222;
                        case 210833022:
                           break;
                        case 1290960281:
                           break label222;
                        case 2111387033:
                        default:
                           break label244;
                     }
                  }

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25) != 170182554) {
                        throw null;
                     }

                     throw new RuntimeException();
                  } catch (RuntimeException var26) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var25)) {
                        case -625589536:
                           var25 = 1612849916 ^ var25;
                           break;
                        case -128542983:
                           var25 = 1149122687 ^ var25;
                           break;
                        default:
                           throw new IOException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -609790717) {
                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1813927235) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (399617065 ^ var25)) {
                              int var37 = 1802583162 ^ var25;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -609790717 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (865247221 ^ var25)) {
                                 var37 = 1593015939 ^ var25;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                  }

                  label212:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25)) {
                        case 255000034:
                           var25 ^= 1789809366;
                           break label212;
                        case 357055257:
                           break;
                        case 1475918493:
                           break label212;
                        case 1489234208:
                        default:
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1208586899) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (695245227 ^ var25));

                           int var10000 = 258365961 ^ var25;
                           throw new IllegalAccessException("double");
                     }
                  }
               } else {
                  var25 = 95929834;
                  var17 = var2;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 767438672) {
                     break label244;
                  }

                  var25 = 299546742;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -1898593360) {
                  var25 = 560963912 ^ var25;
                  if (var17 < (817174846 ^ var25)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -2052535823) {
                        var25 = 1563874198 ^ var25;
                        return (byte)(-1837353641 ^ var25);
                     }
                     break label264;
                  }

                  var25 ^= 1681792897;
                  int var5 = var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1537722886) {
                     break label264;
                  }

                  var25 = 1736072049 ^ var25;

                  while (true) {
                     if (var5 < (871456206 ^ var25)) {
                        var25 = 1525706652 ^ var25;
                        return (byte)(-1761686099 ^ var25);
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1618284943) {
                        break;
                     }

                     var25 = 1246039551 ^ var25;
                     char[] var10 = this.f3052;
                     char var11 = var10[var5];
                     if (var11 == var1) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -844988021) {
                           int var42 = 910048248 ^ var25;
                           return var5;
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -844988021) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (318419816 ^ var25));

                        int var41 = 159391972 ^ var25;
                        throw new IllegalAccessException("double");
                     }

                     var25 = m3245(var25, 1234998972);
                     var5 += -807978638 ^ var25;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -2126105495) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -2126105495) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (578624576 ^ var25));

                        int var40 = 1753816489 ^ var25;
                        throw new IOException("double");
                     }

                     var25 = m3245(var25, 723144900);

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25) != 78780447) {
                           throw null;
                        }

                        throw new RuntimeException();
                     } catch (RuntimeException var27) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var25)) {
                           case -644566456:
                              var25 = m3245(var25, 714772387);
                              break;
                           case -100914904:
                              var25 = 781688015 ^ var25;
                              break;
                           default:
                              throw new RuntimeException("Error in hash");
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1925132463) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1925132463) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (1827536716 ^ var25));

                           int var39 = 451147820 ^ var25;
                           throw new RuntimeException("double");
                        }

                        var25 = m3245(var25, 39404580);
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1898593360) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (130688704 ^ var25)) {
                     int var43 = 937520403 ^ var25;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -1618284943 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1856634699 ^ var25)) {
                        var43 = 835060734 ^ var25;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 767438672) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (932445199 ^ var25));

            int var49 = 1265958608 ^ var25;
            throw new RuntimeException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1537722886) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (584701856 ^ var25)) {
               int var45 = 1586269868 ^ var25;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -999813728 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1060388617 ^ var25)) {
                  var45 = 1019741757 ^ var25;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -2052535823 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1154045454 ^ var25)) {
                     var45 = 211611679 ^ var25;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -128542983 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1560254587 ^ var25)) {
                        var45 = 141594321 ^ var25;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 773523032) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 333199899);

         throw new IOException("double");
      }
   }

   public int lastIndexOf(String var1) {
      int var11 = 1732227594;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 972918867) {
         int var7 = this.f3056;
         byte var5 = 1;
         int var8 = var7 - var5;
         return this.lastIndexOf(var1, var8);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 972918867) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 177496168
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 975948683
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 254828995
         );

         throw new IOException();
      }
   }

   public int lastIndexOf(String var1, int var2) {
      int var55 = 2111521584;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -287696509) {
         label543: {
            label609: {
               label540: {
                  label597: {
                     label610: {
                        label536: {
                           label558: {
                              var55 = 1199217340;
                              int var35 = this.f3056;
                              int var34;
                              if (var2 >= var35) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1003804130) {
                                    break label558;
                                 }

                                 var55 = 931795684;
                                 int var11 = this.f3056;
                                 byte var36 = 1;
                                 var34 = var11 - var36;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1135569119) {
                                    break label543;
                                 }

                                 var55 = 1298263318;

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var55) != 99481147) {
                                       throw null;
                                    }

                                    throw new IllegalAccessException();
                                 } catch (IllegalAccessException var58) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var55)) {
                                       case -1682183144:
                                          var55 = m3245(var55, 2046491411);
                                          break;
                                       case 1796171954:
                                          var55 = m3245(var55, 669805446);
                                          break;
                                       default:
                                          throw new IOException("Error in hash");
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1416377475) {
                                    break label610;
                                 }

                                 var55 = m3245(var55, 1349559299);
                              } else {
                                 var55 = m3245(var55, 941379190);
                                 var34 = var2;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -80304557) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -80304557) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != (1398121874 ^ var55));

                                    int var108 = 700551634 ^ var55;
                                    throw new IOException("double");
                                 }

                                 var55 = 1167849049 ^ var55;
                              }

                              label533: {
                                 label571: {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -672590695) {
                                       var55 ^= 1732084644;
                                       if (var1 == null) {
                                          var55 = 415620933 ^ var55;
                                          return (byte)(-1157987955 ^ var55);
                                       }

                                       label491:
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -301659718) {
                                          var55 = 1409023370 ^ var55;
                                          if (var34 < (238771389 ^ var55)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1910171112) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1910171112) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != (1687690773 ^ var55));

                                                int var107 = 1460808619 ^ var55;
                                                throw new IllegalAccessException("double");
                                             }

                                             var55 = 1262363343 ^ var55;
                                             return (byte)(-1157987955 ^ var55);
                                          }

                                          var55 = 73860980 ^ var55;
                                          int var7 = var1.length();
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1390599752) {
                                             break label571;
                                          }

                                          var55 ^= 2085263244;
                                          if (var7 > (1981205573 ^ var55)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1330224597) {
                                                break label533;
                                             }

                                             var55 ^= 1601158627;
                                             int var38 = this.f3056;
                                             if (var7 <= var38) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1271631153) {
                                                   break label558;
                                                }

                                                var55 ^= 899777516;
                                                byte var39 = (byte)(483979851 ^ var55);
                                                if (var7 == var39) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -423128496) {
                                                      var55 = 305645910 ^ var55;
                                                      byte var50 = (byte)(250559260 ^ var55);
                                                      char var48 = var1.charAt(var50);
                                                      return this.lastIndexOf(var48, var34);
                                                   }
                                                   break label536;
                                                }

                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var55)) {
                                                      case 132401591:
                                                         var55 ^= 815085882;
                                                      case 1591836016:
                                                         int var23 = var34 - var7;
                                                         byte var41 = (byte)(743295857 ^ var55);
                                                         int var8 = var23 + var41;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1651399553) {
                                                            break label536;
                                                         }

                                                         var55 ^= 573968876;

                                                         label524:
                                                         while (var8 >= (242997916 ^ var55)) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1943983328) {
                                                               break label540;
                                                            }

                                                            var55 ^= 1031566199;
                                                            int var9 = (byte)(856140267 ^ var55);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1740812455) {
                                                               break label571;
                                                            }

                                                            var55 ^= 1430257181;

                                                            label522:
                                                            while (var9 < var7) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 834846643) {
                                                                  break label571;
                                                               }

                                                               var55 = 578995505 ^ var55;
                                                               char var29 = var1.charAt(var9);
                                                               char[] var45 = this.f3052;
                                                               int var49 = var8 + var9;
                                                               char var46 = var45[var49];
                                                               if (var29 != var46) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 634689082) {
                                                                     do {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 634689082) {
                                                                        }
                                                                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != (1434655160 ^ var55));

                                                                     int var83 = 1191577846 ^ var55;
                                                                     throw new RuntimeException("double");
                                                                  }

                                                                  var55 = 868451226 ^ var55;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1144485141) {
                                                                     break label609;
                                                                  }

                                                                  var55 = m3245(var55, 548751481);

                                                                  try {
                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var55) != 169589625) {
                                                                        throw null;
                                                                     }

                                                                     throw new IOException();
                                                                  } catch (IOException var59) {
                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var55)) {
                                                                        case -1100822238:
                                                                           var55 = 1183951945 ^ var55;
                                                                           break;
                                                                        case 1303500560:
                                                                           var55 = 418107279 ^ var55;
                                                                           break;
                                                                        default:
                                                                           throw new IOException("Error in hash");
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1964004504) {
                                                                        break label571;
                                                                     }

                                                                     var55 ^= 951699372;
                                                                     var8 += -702821058 ^ var55;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1327601161) {
                                                                        break label558;
                                                                     }

                                                                     var55 = 794140990 ^ var55;

                                                                     try {
                                                                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var55) != 105282574) {
                                                                           throw null;
                                                                        }

                                                                        throw new IOException();
                                                                     } catch (IOException var57) {
                                                                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var55)) {
                                                                           case -166195989:
                                                                              var55 = 571806290 ^ var55;
                                                                              break;
                                                                           case 898408440:
                                                                              var55 = m3245(var55, 1516732464);
                                                                              break;
                                                                           default:
                                                                              throw new IOException("Error in hash");
                                                                        }
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -424632710) {
                                                                        break label609;
                                                                     }

                                                                     while (true) {
                                                                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var55)) {
                                                                           case 64920247:
                                                                              var55 ^= 1387120979;
                                                                              continue label524;
                                                                           case 925010584:
                                                                              break;
                                                                           case 1787181420:
                                                                           default:
                                                                              break label597;
                                                                           case 2002795639:
                                                                              continue label524;
                                                                        }
                                                                     }
                                                                  }
                                                               }

                                                               var55 = 207447406 ^ var55;
                                                               var9 += 1223161768 ^ var55;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1195359562) {
                                                                  break label491;
                                                               }

                                                               label449:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var55)) {
                                                                     case 222373680:
                                                                        var55 ^= 1456785471;
                                                                        break label449;
                                                                     case 626980824:
                                                                     default:
                                                                        break label536;
                                                                     case 1492321573:
                                                                        break;
                                                                     case 1700962349:
                                                                        break label449;
                                                                  }
                                                               }

                                                               try {
                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var55) != 176379137) {
                                                                     throw null;
                                                                  }

                                                                  throw new IOException();
                                                               } catch (IOException var60) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var55)) {
                                                                     case -495323031:
                                                                        var55 ^= 1425687989;
                                                                        break;
                                                                     case -241566544:
                                                                        var55 ^= 1988511022;
                                                                        break;
                                                                     default:
                                                                        throw new IOException("Error in hash");
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1168889283) {
                                                                     break label543;
                                                                  }

                                                                  while (true) {
                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var55)) {
                                                                        case 182449521:
                                                                           var55 ^= 244133198;
                                                                           continue label522;
                                                                        case 1056886295:
                                                                        default:
                                                                           break label609;
                                                                        case 1431802012:
                                                                           break;
                                                                        case 1999713954:
                                                                           continue label522;
                                                                     }
                                                                  }
                                                               }
                                                            }

                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var55)) {
                                                                  case 101534804:
                                                                     int var84 = 854038445 ^ var55;
                                                                     return var8;
                                                                  case 997387877:
                                                                     break;
                                                                  case 1341959138:
                                                                  default:
                                                                     break label533;
                                                                  case 1886375620:
                                                                     return var8;
                                                               }
                                                            }
                                                         }

                                                         label431:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var55)) {
                                                               case 202373621:
                                                                  var55 ^= 28256866;
                                                               case 303326444:
                                                                  break label431;
                                                               case 1209403063:
                                                                  break;
                                                               case 1662351157:
                                                               default:
                                                                  break label610;
                                                            }
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 2124908528) {
                                                            break label597;
                                                         }

                                                         var55 = 1348009649 ^ var55;

                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var55) != 153027637) {
                                                               throw null;
                                                            }

                                                            throw new RuntimeException();
                                                         } catch (RuntimeException var56) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var55)) {
                                                               case -60788102:
                                                                  var55 = 1002530246 ^ var55;
                                                                  break;
                                                               case 545903875:
                                                                  var55 = 6050089 ^ var55;
                                                                  break;
                                                               default:
                                                                  throw new RuntimeException("Error in hash");
                                                            }
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 577461323) {
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var55)) {
                                                                  case 39216148:
                                                                     var55 ^= 1015081679;
                                                                     return (byte)(-1489862983 ^ var55);
                                                                  case 350340928:
                                                                  default:
                                                                     break label540;
                                                                  case 1901558033:
                                                                     return (byte)(-1489862983 ^ var55);
                                                                  case 1934678361:
                                                               }
                                                            }
                                                         }
                                                         break label536;
                                                      case 244635783:
                                                      default:
                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -495323031) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1789933288 ^ var55)) {
                                                               int var72 = 133929074 ^ var55;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 545903875
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (284744117 ^ var55)) {
                                                                  var72 = 1381739832 ^ var55;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 2004474080
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1942222852 ^ var55)) {
                                                                     var72 = 1777468856 ^ var55;
                                                                     throw new IOException("double");
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      case 675536319:
                                                   }
                                                }
                                             }

                                             label392:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var55)) {
                                                   case 5989704:
                                                      var55 ^= 295426151;
                                                      break label392;
                                                   case 603308277:
                                                      break;
                                                   case 1234353840:
                                                   default:
                                                      while (true) {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1796171954) {
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (438518834 ^ var55)) {
                                                            int var10000 = 1498410337 ^ var55;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -1493302566
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1213015544 ^ var55)) {
                                                               var10000 = 1929195688 ^ var55;
                                                               throw new RuntimeException("double");
                                                            }
                                                         }
                                                      }
                                                   case 1974620575:
                                                      break label392;
                                                }
                                             }
                                          } else {
                                             var55 ^= 1324639620;
                                          }

                                          if (var7 != (954378689 ^ var55)) {
                                             var55 ^= 1613703303;
                                             return (byte)(-1489862983 ^ var55);
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -954905079) {
                                             int var101 = 818937802 ^ var55;
                                             return var34;
                                          }
                                          break label533;
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -301659718) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1394561590 ^ var55)) {
                                          int var77 = 1769375036 ^ var55;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -672590695
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1027050152 ^ var55)) {
                                             var77 = 1735750684 ^ var55;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 1195359562
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (22682117 ^ var55)) {
                                                var77 = 1783406047 ^ var55;
                                                throw new IllegalAccessException("double");
                                             }
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1390599752) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1387422760 ^ var55)) {
                                       int var102 = 1485977744 ^ var55;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -1740812455
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (513465738 ^ var55)) {
                                          var102 = 1068523867 ^ var55;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -1964004504
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (161221804 ^ var55)) {
                                             var102 = 870914538 ^ var55;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 898408440
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (2097860265 ^ var55)) {
                                                var102 = 2120197317 ^ var55;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 834846643
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (150687234 ^ var55)) {
                                                   var102 = 181680735 ^ var55;
                                                   throw new IOException("double");
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -241566544) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (23799645 ^ var55)) {
                                    int var97 = 991809477 ^ var55;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 673969042
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1334444967 ^ var55)) {
                                       var97 = 388815542 ^ var55;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -1330224597
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1299957792 ^ var55)) {
                                          var97 = 1634466104 ^ var55;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -954905079
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1145837501 ^ var55)) {
                                             var97 = 1964083395 ^ var55;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1271631153) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (2005094977 ^ var55)) {
                                 int var92 = 639119328 ^ var55;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -965998030 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (150629288 ^ var55)) {
                                    var92 = 937875740 ^ var55;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 1003804130
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (932618979 ^ var55)) {
                                       var92 = 2123667875 ^ var55;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 1303500560
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (198917548 ^ var55)) {
                                          var92 = 578207615 ^ var55;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 1327601161
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1803433428 ^ var55)) {
                                             var92 = 1885701217 ^ var55;
                                             throw new IOException();
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 577461323) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (457927096 ^ var55)) {
                              int var89 = 1041118861 ^ var55;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -423128496 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (5584610 ^ var55)) {
                                 var89 = 1072266720 ^ var55;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 1651399553 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1423368950 ^ var55)
                                    )
                                  {
                                    var89 = 1843528858 ^ var55;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1416377475) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != (1706333305 ^ var55));

                     int var85 = 1220477528 ^ var55;
                     throw new IllegalAccessException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1100822238) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1269986598 ^ var55)) {
                        int var87 = 2124765802 ^ var55;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 2124908528 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1104326868 ^ var55)) {
                           var87 = 549357422 ^ var55;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1943983328) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != (1676088247 ^ var55));

               int var86 = 2015770427 ^ var55;
               throw new RuntimeException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -424632710) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1383502477 ^ var55)) {
                  int var80 = 769444787 ^ var55;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -1144485141 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1483823207 ^ var55)) {
                     var80 = 2013872417 ^ var55;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 1097511000 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (881239418 ^ var55)) {
                        var80 = 1105486360 ^ var55;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1135569119) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1168223052 ^ var55)) {
               int var75 = 1580165168 ^ var55;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 1168889283 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (841714888 ^ var55)) {
                  var75 = 1614902913 ^ var55;
                  throw new IllegalAccessException("double");
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -287696509) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1727068554);

         throw new IOException("double");
      }
   }

   public int lastIndexOf(C275 var1) {
      int var9 = 235782968;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1886263744) {
         int var6 = this.f3056;
         return this.lastIndexOf(var1, var6);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1886263744) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1938859160
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1688819729
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1828643650
         );

         throw new IllegalAccessException();
      }
   }

   public int lastIndexOf(C275 var1, int var2) {
      int var37;
      label278: {
         label299: {
            label276: {
               label275: {
                  label300: {
                     label273: {
                        var37 = 325931882;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -1687512240) {
                           var37 = 1035233228;
                           int var27 = this.f3056;
                           int var26;
                           if (var2 >= var27) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -308068767) {
                                 break label278;
                              }

                              var37 = 622936657;
                              int var12 = this.f3056;
                              byte var28 = 1;
                              var26 = var12 - var28;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 688525961) {
                                 break label299;
                              }

                              var37 = m3245(var37, 1730307914);

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var37) != 266753511) {
                                    throw null;
                                 }

                                 throw new RuntimeException();
                              } catch (RuntimeException var35) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var37)) {
                                    case 270084314:
                                       var37 = 1441930788 ^ var37;
                                       break;
                                    case 1285889961:
                                       var37 = 1046845642 ^ var37;
                                       break;
                                    default:
                                       throw new RuntimeException("Error in hash");
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -1081484808) {
                                 break label300;
                              }

                              var37 = m3245(var37, 715163870);
                           } else {
                              var37 = 577929586;
                              var26 = var2;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 328469393) {
                                 break label273;
                              }

                              var37 = 1028764641;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -359817463) {
                              break label300;
                           }

                           var37 ^= 1836776368;
                           if (var1 == null) {
                              var37 = m3245(var37, 356954330);
                              return (byte)(-1164834956 ^ var37);
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -2124791158) {
                              break label275;
                           }

                           var37 = 485206878 ^ var37;
                           if (var26 < (1287709455 ^ var37)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == 1711741050) {
                                 var37 = 162339716 ^ var37;
                                 return (byte)(-1164834956 ^ var37);
                              }
                              break label278;
                           }

                           var37 = m3245(var37, 1609112599);
                           char[] var8 = this.f3052;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -1722812224) {
                              var37 = 254059991 ^ var37;
                              byte var29 = (byte)(470637262 ^ var37);
                              int var9 = var26 + var29;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -529869192) {
                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 1917184139) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1218079013 ^ var37)) {
                                       int var50 = 1497214813 ^ var37;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -529869192
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1063269412 ^ var37)) {
                                          var50 = 246611773 ^ var37;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }

                              var37 = 1042097777 ^ var37;
                              int var10 = var26;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 277079537) {
                                 break label276;
                              }

                              var37 ^= 2095170346;

                              label263:
                              while (var10 >= (1592901524 ^ var37)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -141689694) {
                                    break label300;
                                 }

                                 var37 ^= 1706264676;
                                 byte var6 = (byte)(994195440 ^ var37);
                                 if (var1.isMatch(var8, var10, var6, var9) > (994195440 ^ var37)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -636371071) {
                                       int var48 = 1511657572 ^ var37;
                                       return var10;
                                    }
                                    break label275;
                                 }

                                 label259:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var37)) {
                                       case 47216419:
                                          var37 ^= 1923550530;
                                          break label259;
                                       case 1130514314:
                                       default:
                                          break label273;
                                       case 1376923492:
                                          break;
                                       case 1560348433:
                                          break label259;
                                    }
                                 }

                                 var10 += -1239759539 ^ var37;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 1328141714) {
                                    break label299;
                                 }

                                 label219:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var37)) {
                                       case 85040242:
                                          break;
                                       case 254568541:
                                          var37 ^= 665683875;
                                          break label219;
                                       case 1127128762:
                                       default:
                                          break label276;
                                       case 1674223002:
                                          break label219;
                                    }
                                 }

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var37) != 95191064) {
                                       throw null;
                                    }

                                    throw new IllegalAccessException();
                                 } catch (IllegalAccessException var36) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var37)) {
                                       case -226874704:
                                          var37 = m3245(var37, 1088328103);
                                          break;
                                       case 1917184139:
                                          var37 ^= 819554784;
                                          break;
                                       default:
                                          throw new RuntimeException("Error in hash");
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -191977590) {
                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -191977590) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1018463138 ^ var37)) {
                                             int var44 = 1369766358 ^ var37;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == 180436131
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1666652350 ^ var37)) {
                                                var44 = 339266648 ^ var37;
                                                throw new RuntimeException("double");
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var37)) {
                                          case 121295363:
                                             var37 ^= 6318949;
                                          case 513041761:
                                             continue label263;
                                          case 1255568586:
                                             break;
                                          case 1582531811:
                                          default:
                                             break label275;
                                       }
                                    }
                                 }
                              }

                              var37 = m3245(var37, 446790559);
                              return (byte)(-1146143756 ^ var37);
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -1722812224) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1080781866 ^ var37)) {
                              int var10000 = 392541486 ^ var37;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -1687512240 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1480922180 ^ var37)) {
                                 var10000 = 114619324 ^ var37;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 328469393) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != (2014485633 ^ var37));

                     int var62 = 1138673793 ^ var37;
                     throw new IOException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -141689694) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (916775352 ^ var37)) {
                        int var59 = 603615045 ^ var37;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -1081484808 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (806992014 ^ var37)) {
                           var59 = 913988715 ^ var37;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -359817463 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (175896209 ^ var37)) {
                              var59 = 30130067 ^ var37;
                              throw new IOException("double");
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != -636371071) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (2138911216 ^ var37)) {
                     int var54 = 1933754880 ^ var37;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -2124791158 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (594640817 ^ var37)) {
                        var54 = 272772070 ^ var37;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == 728745050 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (706955471 ^ var37)) {
                           var54 = 122892498 ^ var37;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == 579215450 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (169205373 ^ var37)) {
                              var54 = 1441868101 ^ var37;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -226874704 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1640737134 ^ var37)) {
                                 var54 = 879980802 ^ var37;
                                 throw new IllegalAccessException();
                              }
                           }
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 277079537) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != (860529574 ^ var37));

            int var49 = 1086892318 ^ var37;
            throw new IOException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 1328141714) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (242362590 ^ var37)) {
               int var46 = 945703597 ^ var37;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == 688525961 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (2118581326 ^ var37)) {
                  var46 = 1834979750 ^ var37;
                  throw new IOException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) != 1711741050) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (274244257 ^ var37)) {
            int var52 = 1892917445 ^ var37;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == -308068767 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var37) == (1692669516 ^ var37)) {
               var52 = 640494987 ^ var37;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   public String leftString(int var1) {
      int var20;
      label71: {
         var20 = 935019222;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1109780815) {
            var20 = 2143634350;
            if (var1 <= 0) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -30794381) {
                  var20 = 1408033854;
                  return blcficqakn(m3240(), var20);
               }
            } else {
               label63:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20)) {
                     case 126766308:
                        var20 = 951426964;
                        break label71;
                     case 335656910:
                     default:
                        break label63;
                     case 696948923:
                        break;
                     case 1321647714:
                        break label71;
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1524772351) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (681489690 ^ var20)) {
               int var25 = 961078358 ^ var20;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1620631054 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (733420915 ^ var20)) {
                  var25 = 1066568793 ^ var20;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1109780815 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1688678769 ^ var20)) {
                     var25 = 569028979 ^ var20;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -30794381 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (742411719 ^ var20)) {
                        var25 = 2416350 ^ var20;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }

      int var11 = this.f3056;
      if (var1 < var11) {
         var20 = 202778068 ^ var20;
         char[] var14 = this.f3052;
         byte var15 = (byte)(883145280 ^ var20);
         return new String(var14, var15, var1);
      } else if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -978518879) {
         var20 = 1040662763 ^ var20;
         char[] var12 = this.f3052;
         byte var5 = (byte)(112385919 ^ var20);
         int var16 = this.f3056;
         return new String(var12, var5, var16);
      } else {
         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 899087352) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (783649289 ^ var20)) {
               int var10000 = 69404824 ^ var20;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -978518879 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (426263372 ^ var20)) {
                  var10000 = 631154746 ^ var20;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   @Override
   public int length() {
      int var5 = 424330761;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -900321208) {
         return this.f3056;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -900321208) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 622481269
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1101769077
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1933482516
         );

         throw new RuntimeException();
      }
   }

   public String midString(int var1, int var2) {
      int var30;
      label117: {
         label110: {
            var30 = 743909319;
            label92:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1656307257) {
               var30 = 1030836329;
               if (var1 < 0) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -343243959) {
                     break label92;
                  }

                  var30 = 1828186673;
                  var1 = 0;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1740591499) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1740591499) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 592003822);

                     throw new RuntimeException("double");
                  }

                  var30 = 1152819544;
               } else {
                  label99:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30)) {
                        case 118208186:
                           var30 = 1152819544;
                           break label99;
                        case 419671258:
                           break;
                        case 862696435:
                        default:
                           break label110;
                        case 1851951863:
                           break label99;
                     }
                  }
               }

               if (var2 <= (1152819544 ^ var30)) {
                  var30 = 1542519057 ^ var30;
                  return blcficqakn(m3241(), var30);
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 632621762) {
                  break label117;
               }

               var30 ^= 269860675;
               int var17 = this.f3056;
               if (var1 < var17) {
                  var30 ^= 619966559;
                  int var13 = this.f3056;
                  int var19 = var1 + var2;
                  if (var13 > var19) {
                     int var37 = 1050275691 ^ var30;
                     char[] var21 = this.f3052;
                     return new String(var21, var1, var2);
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -2105052637) {
                     int var36 = 400123129 ^ var30;
                     char[] var23 = this.f3052;
                     int var26 = this.f3056;
                     int var27 = var26 - var1;
                     return new String(var23, var1, var27);
                  }
                  break label117;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -1525092134) {
                  var30 = 1273316946 ^ var30;
                  return blcficqakn(m3241(), var30);
               }
               break label110;
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1656307257) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1401379098 ^ var30)) {
                  int var10000 = 2100409227 ^ var30;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -343243959 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1733984948 ^ var30)) {
                     var10000 = 2096801399 ^ var30;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1984432506 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (2134340766 ^ var30)) {
                        var10000 = 339878707 ^ var30;
                        throw new IOException();
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1525092134) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != (2087120498 ^ var30));

         int var35 = 1475545685 ^ var30;
         throw new RuntimeException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -2105052637) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (971585966 ^ var30)) {
            int var38 = 107510321 ^ var30;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 632621762 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (538850901 ^ var30)) {
               var38 = 847517143 ^ var30;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -97336760 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (503910452 ^ var30)) {
                  var38 = 485574167 ^ var30;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   public C13 minimizeCapacity() {
      int var12 = 983312422;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -723435215) {
         var12 = 981684304;
         int var4 = this.f3052.length;
         int var7 = this.f3056;
         if (var4 <= var7) {
            m3245(var12, 1604161671);
            return this;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -736460159) {
            var12 = 1751375160;
            int var9 = this.f3056;
            this.m3214(var9);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1126099395) {
               return this;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -736460159) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1547199237 ^ var12)) {
            int var10000 = 625427648 ^ var12;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -723435215 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1980680264 ^ var12)) {
               var10000 = 84331822 ^ var12;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1126099395 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1568954598 ^ var12)) {
                  var10000 = 965342609 ^ var12;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 687212219 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (152468080 ^ var12)) {
                     var10000 = 1988657809 ^ var12;
                     throw new IOException();
                  }
               }
            }
         }
      }
   }

   public int readFrom(CharBuffer var1) {
      int var31 = 363640828;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1385840672) {
         var31 = 2118168054;
         int var6 = this.f3056;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -234524749) {
            var31 = 508162809;
            int var7 = var1.remaining();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -229664824) {
               var31 = 1915328815;
               int var19 = this.f3056;
               int var20 = var19 + var7;
               this.ensureCapacity(var20);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1857238661) {
                  var31 = 689425072;
                  char[] var22 = this.f3052;
                  int var27 = this.f3056;
                  var1.get(var22, var27, var7);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1220433281) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -1079960191) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1477608535
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1220433281
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1236975657
                     );

                     throw new IllegalAccessException("double");
                  }

                  var31 = 557982768;
                  int var23 = this.f3056;
                  int var24 = var23 + var7;
                  this.f3056 = var24;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 168894849) {
                     int var17 = this.f3056;
                     return var17 - var6;
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -234524749) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1510447735 ^ var31)) {
            int var10000 = 932056839 ^ var31;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1857238661 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (320933760 ^ var31)) {
               var10000 = 673779932 ^ var31;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -229664824 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (422750980 ^ var31)) {
                  var10000 = 1659604721 ^ var31;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 168894849 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (996767999 ^ var31)) {
                     var10000 = 1215327634 ^ var31;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1385840672 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (698585833 ^ var31)) {
                        var10000 = 776053887 ^ var31;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }
   }

   public int readFrom(Readable var1) throws IOException {
      int var6;
      label221: {
         int var54;
         label220: {
            label240: {
               label217: {
                  label216: {
                     label229: {
                        var54 = 1666812674;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 449599507) {
                           var54 = 558330782;
                           if (var1 instanceof Reader) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 171678961) {
                                 Reader var42 = (Reader)var1;
                                 return this.readFrom(var42);
                              }
                              break label220;
                           }

                           var54 = 513514285;
                           if (var1 instanceof CharBuffer) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -186853016) {
                                 CharBuffer var30 = (CharBuffer)var1;
                                 return this.readFrom(var30);
                              }
                              break label220;
                           }

                           var54 = m3245(var54, 1829983251);
                           var6 = this.f3056;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -1673102861) {
                              break label229;
                           }

                           var54 = 1787995307 ^ var54;

                           label213:
                           while (true) {
                              int var32 = this.f3056;
                              byte var4 = (byte)(421161876 ^ var54);
                              int var33 = var32 + var4;
                              this.ensureCapacity(var33);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -925672280) {
                                 break label216;
                              }

                              var54 = 916345973 ^ var54;
                              char[] var19 = this.f3052;
                              int var35 = this.f3056;
                              int var45 = this.f3052.length;
                              int var48 = this.f3056;
                              int var46 = var45 - var48;
                              CharBuffer var7 = CharBuffer.wrap(var19, var35, var46);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 2082602753) {
                                 break label229;
                              }

                              var54 = 820382155 ^ var54;
                              int var8 = var1.read(var7);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -82726568) {
                                 break label217;
                              }

                              var54 = 1206915821 ^ var54;
                              byte var37 = (byte)(-1485972679 ^ var54);
                              if (var8 == var37) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -997120462) {
                                    var54 = 1344666452 ^ var54;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 1170144400) {
                                       break label240;
                                    }

                                    var54 = m3245(var54, 559411206);

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var54) != 19035598) {
                                          throw null;
                                       }

                                       throw new IllegalAccessException();
                                    } catch (IllegalAccessException var52) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var54)) {
                                          case -96592253:
                                             var54 = 1969788575 ^ var54;
                                             break;
                                          case 1325497505:
                                             var54 = 600799963 ^ var54;
                                             break;
                                          default:
                                             throw new RuntimeException("Error in hash");
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 1366993528) {
                                       break label240;
                                    }

                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var54)) {
                                          case 13793009:
                                             break label221;
                                          case 62635878:
                                             int var63 = 899379187 ^ var54;
                                             break label221;
                                          case 1689873116:
                                             break;
                                          case 1707718369:
                                          default:
                                             break label217;
                                       }
                                    }
                                 }
                                 break;
                              }

                              var54 ^= 955260943;
                              int var38 = this.f3056;
                              int var39 = var38 + var8;
                              this.f3056 = var39;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 51390027) {
                                 break label216;
                              }

                              var54 ^= 1746373733;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 1135363424) {
                                 break;
                              }

                              var54 = 483136274 ^ var54;

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var54) != 136808825) {
                                    throw null;
                                 }

                                 throw new IllegalAccessException();
                              } catch (IllegalAccessException var53) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var54)) {
                                    case -1513300496:
                                       var54 = m3245(var54, 54628411);
                                       break;
                                    case -454455919:
                                       var54 = 728054327 ^ var54;
                                       break;
                                    default:
                                       throw new IOException("Error in hash");
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -1077912536) {
                                    break;
                                 }

                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var54)) {
                                       case 242254249:
                                          var54 ^= 249716752;
                                          continue label213;
                                       case 552301875:
                                          break;
                                       case 1037061395:
                                          continue label213;
                                       case 1600897432:
                                       default:
                                          break label213;
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -1077912536) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1673204876 ^ var54)) {
                              int var10000 = 668310923 ^ var54;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 449599507 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1216308999 ^ var54)) {
                                 var10000 = 1493090020 ^ var54;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -454455919 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (356263168 ^ var54)) {
                                    var10000 = 2016986445 ^ var54;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 1135363424
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (589426426 ^ var54)) {
                                       var10000 = 862854068 ^ var54;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -997120462
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1155716507 ^ var54)) {
                                          var10000 = 1112792351 ^ var54;
                                          throw new RuntimeException();
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 2082602753) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1104280554 ^ var54)) {
                           int var71 = 1051360133 ^ var54;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -1673102861 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (512338471 ^ var54)) {
                              var71 = 1410743644 ^ var54;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -925672280) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (947816949 ^ var54)) {
                        int var68 = 1367760466 ^ var54;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 51390027 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1193487503 ^ var54)) {
                           var68 = 773660613 ^ var54;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 913210057 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (50328599 ^ var54)) {
                              var68 = 1144747793 ^ var54;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 1325497505) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1896693165 ^ var54)) {
                     int var66 = 1806372800 ^ var54;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -82726568 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (2036984076 ^ var54)) {
                        var66 = 1740301271 ^ var54;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 1366993528) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (518726011 ^ var54)) {
                  int var64 = 1695664737 ^ var54;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 1170144400 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (225893497 ^ var54)) {
                     var64 = 1304200627 ^ var54;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -186853016) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (340432374 ^ var54)) {
               int var73 = 1640894522 ^ var54;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 171678961 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1366557201 ^ var54)) {
                  var73 = 511870053 ^ var54;
                  throw new IOException("double");
               }
            }
         }
      }

      int var26 = this.f3056;
      return var26 - var6;
   }

   public int readFrom(Reader var1) throws IOException {
      int var57 = 1316289885;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 1940384490) {
         var57 = 1412299655;
         int var7 = this.f3056;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1586504646) {
            int var8;
            label136: {
               var57 = 221950836;
               int var25 = this.f3056;
               byte var4 = 1;
               int var26 = var25 + var4;
               this.ensureCapacity(var26);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 1775606688) {
                  var57 = 1315258211;
                  char[] var28 = this.f3052;
                  int var40 = this.f3056;
                  int var46 = this.f3052.length;
                  int var52 = this.f3056;
                  int var47 = var46 - var52;
                  var8 = var1.read(var28, var40, var47);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 1932131098) {
                     var57 = 1962963593;
                     byte var29 = -1;
                     if (var8 == var29) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1476160437) {
                           return -1;
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -1476160437) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 1454038476);

                        throw new IOException("double");
                     }

                     label113:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var57)) {
                           case 45132009:
                              var57 = 1629969088;
                           case 499489914:
                              break label136;
                           case 679772559:
                              break;
                           case 1621119961:
                           default:
                              break label113;
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 1932131098) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (770391381 ^ var57)) {
                     int var10000 = 2124754010 ^ var57;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1151097325 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1910055054 ^ var57)) {
                        var10000 = 208179624 ^ var57;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 1775606688 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (309915805 ^ var57)) {
                           var10000 = 897473750 ^ var57;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }

            while (true) {
               int var30 = this.f3056;
               int var31 = var30 + var8;
               this.f3056 = var31;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 154850819) {
                  break;
               }

               var57 = 1048775575 ^ var57;
               int var33 = this.f3056;
               byte var42 = (byte)(1604604246 ^ var57);
               int var34 = var33 + var42;
               this.ensureCapacity(var34);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -48067910) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -48067910) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != (222677270 ^ var57));

                  int var66 = 201813393 ^ var57;
                  throw new IOException("double");
               }

               var57 = 1213274081 ^ var57;
               char[] var36 = this.f3052;
               int var44 = this.f3056;
               int var50 = this.f3052.length;
               int var54 = this.f3056;
               int var51 = var50 - var54;
               var8 = var1.read(var36, var44, var51);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -1079364176) {
                  break;
               }

               var57 = 300334412 ^ var57;
               byte var37 = (byte)(-101972987 ^ var57);
               if (var8 == var37) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 815783888) {
                     int var65 = 1591421892 ^ var57;
                     int var23 = this.f3056;
                     return var23 - var7;
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 815783888) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != (5813937 ^ var57));

                  int var64 = 1967021455 ^ var57;
                  throw new IOException("double");
               }

               var57 = 1731502394 ^ var57;
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 154850819) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (951974748 ^ var57)) {
                  int var67 = 1706989720 ^ var57;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1079364176 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (749135905 ^ var57)) {
                     var67 = 1172599368 ^ var57;
                     throw new RuntimeException("double");
                  }
               }
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -1586504646) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 1791012948);

            throw new IllegalAccessException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 1940384490) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 1158981060);

         throw new IOException("double");
      }
   }

   public int readFrom(Reader var1, int var2) throws IOException {
      int var50 = 743667604;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 1654373537) {
         int var7;
         label208: {
            var50 = 2031637224;
            if (var2 <= 0) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -926771389) {
                  return 0;
               }
            } else {
               label188: {
                  var50 = 1873214545;
                  var7 = this.f3056;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 2100814475) {
                     var50 = 348248561;
                     int var30 = this.f3056;
                     int var31 = var30 + var2;
                     this.ensureCapacity(var31);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -1508978808) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -1508978808) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 1125741664);

                        throw new IllegalAccessException("double");
                     }

                     var50 = 1006931618;
                     int var8 = var2;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -534481647) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -534481647) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 234973702);

                        throw new IllegalAccessException("double");
                     }

                     var50 = 1125979468;
                     char[] var33 = this.f3052;
                     int var43 = this.f3056;
                     int var9 = var1.read(var33, var43, var2);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 417901154) {
                        var50 = 241154103;
                        byte var34 = -1;
                        if (var9 == var34) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 1929232824) {
                              return -1;
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 1929232824) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 285864723);

                           throw new RuntimeException("double");
                        }

                        var50 = m3245(var50, 194878514);

                        label165:
                        while (true) {
                           var8 -= var9;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 772874280) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 772874280) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != (1701561035 ^ var50));

                              int var67 = 1443467945 ^ var50;
                              throw new RuntimeException("double");
                           }

                           var50 ^= 641527180;
                           int var36 = this.f3056;
                           int var37 = var36 + var9;
                           this.f3056 = var37;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 536235081) {
                              var50 = 1937025595 ^ var50;
                              char[] var39 = this.f3052;
                              int var46 = this.f3056;
                              var9 = var1.read(var39, var46, var8);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -2074927726) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -2074927726) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != (1607838973 ^ var50));

                                 int var66 = 289095639 ^ var50;
                                 throw new RuntimeException("double");
                              }

                              var50 = 879012936 ^ var50;
                              if (var8 <= (1693372410 ^ var50)) {
                                 m3245(var50, 685579443);
                                 break label208;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 662077395) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 662077395) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != (882073711 ^ var50));

                                 int var65 = 1166765416 ^ var50;
                                 throw new IOException("double");
                              }

                              var50 = 1708575807 ^ var50;
                              byte var40 = (byte)(-20448198 ^ var50);
                              if (var9 != var40) {
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var50)) {
                                       case 19169968:
                                          var50 ^= 83503040;
                                       case 307335687:
                                          continue label165;
                                       case 690335789:
                                          break;
                                       case 1469885396:
                                       default:
                                          break label188;
                                    }
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 163585576) {
                                 int var64 = 1292619916 ^ var50;
                                 break label208;
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 163585576) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (1074088249 ^ var50)) {
                                 int var62 = 1332474570 ^ var50;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 536235081 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (935382507 ^ var50)) {
                                    var62 = 1314091593 ^ var50;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 1637784138) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (996489329 ^ var50)) {
                        int var10000 = 727885666 ^ var50;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 2100814475 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (215318190 ^ var50)) {
                           var10000 = 1805464445 ^ var50;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 417901154 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (251365093 ^ var50)) {
                              var10000 = 164279624 ^ var50;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -1946956160 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (5672883 ^ var50)) {
                                 var10000 = 1285110048 ^ var50;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 1751587411 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (1519688413 ^ var50)
                                    )
                                  {
                                    var10000 = 774487425 ^ var50;
                                    throw new IOException();
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -926771389) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != (525193005 ^ var50));

            int var68 = 29291161 ^ var50;
            throw new RuntimeException("double");
         }

         int var26 = this.f3056;
         return var26 - var7;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 1654373537) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 22056942);

         throw new RuntimeException("double");
      }
   }

   private void m3214(int var1) {
      int var13 = 865672605;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1664553751) {
         var13 = 1653696650;
         char[] var6 = this.f3052;
         char[] var7 = Arrays.copyOf(var6, var1);
         this.f3052 = var7;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 344671315) {
            var13 = 1874208707;
            int var8 = this.f3055;
            byte var10 = 1;
            int var9 = var8 + var10;
            this.f3055 = var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 2108767771) {
               return;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 2108767771) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1265190696 ^ var13)) {
            int var10000 = 1184888122 ^ var13;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 344671315 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1771224789 ^ var13)) {
               var10000 = 686706504 ^ var13;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1664553751 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (197992200 ^ var13)) {
                  var10000 = 2023977096 ^ var13;
                  throw new IOException();
               }
            }
         }
      }
   }

   public C13 replace(int var1, int var2, String var3) {
      int var24 = 1680841537;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 561830411) {
         label110: {
            var24 = 186132356;
            int var21 = this.validateRange(var1, var2);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1489058848) {
               var24 = 1351073892;
               int var16;
               if (var3 == null) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -2076310750) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -2076310750) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1333998019);

                     throw new IllegalAccessException("double");
                  }

                  var24 = 410096292;
                  var16 = 0;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1014196960) {
                     break label110;
                  }

                  var24 = 864247970;

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var24) != 63879354) {
                        throw null;
                     }

                     throw new IllegalAccessException();
                  } catch (IllegalAccessException var25) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var24)) {
                        case -1675950831:
                           var24 = 1318871340;
                           break;
                        case -1613154653:
                           var24 = m3245(var24, 1030178808);
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1961036130) {
                     break label110;
                  }

                  var24 = m3245(var24, 947989075);
               } else {
                  var24 = 1791817332;
                  var16 = var3.length();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1449636771) {
                     break label110;
                  }

                  var24 = 1981631359;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1326818309) {
                  break label110;
               }

               var24 = 247347134 ^ var24;
               int var19 = var21 - var1;
               this.m3215(var1, var21, var19, var3, var16);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -988027381) {
                  int var31 = 1764314555 ^ var24;
                  return this;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -988027381) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (717792353 ^ var24)) {
                  int var10000 = 95953728 ^ var24;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1489058848 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (346126085 ^ var24)) {
                     var10000 = 1754018228 ^ var24;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1675950831) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1123376266 ^ var24)) {
               int var32 = 1148360831 ^ var24;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1961036130 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1823410023 ^ var24)) {
                  var32 = 294431061 ^ var24;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1014196960 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1000777389 ^ var24)) {
                     var32 = 1365711313 ^ var24;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1613154653 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1426042311 ^ var24)) {
                        var32 = 595616237 ^ var24;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 1449636771 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (875342668 ^ var24)) {
                           var32 = 372525191 ^ var24;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1326818309 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1500424306 ^ var24)) {
                              var32 = 2057526001 ^ var24;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1940812848 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (511620374 ^ var24)) {
                                 var32 = 869416404 ^ var24;
                                 throw new RuntimeException();
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 561830411) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1343651033);

         throw new IOException("double");
      }
   }

   public C13 replace(C275 var1, String var2, int var3, int var4, int var5) {
      int var20 = 1320195925;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1971632810) {
         var20 = 2099245291;
         int var17 = this.validateRange(var3, var4);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -385906853) {
            return this.m3216(var1, var2, var3, var17, var5);
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -385906853) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1803213624 ^ var20)) {
            int var10000 = 1075360089 ^ var20;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1971632810 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1960047670 ^ var20)) {
               var10000 = 1984156146 ^ var20;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -292725373 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (184833145 ^ var20)) {
                  var10000 = 1045388048 ^ var20;
                  throw new IOException();
               }
            }
         }
      }
   }

   public C13 replaceAll(char var1, char var2) {
      int var22;
      label182: {
         label174: {
            var22 = 1641330061;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 245738603) {
               var22 = 268501757;
               if (var1 == var2) {
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                        case 251782603:
                        case 577087039:
                           return this;
                        case 1950517216:
                        default:
                           break label174;
                        case 1953959166:
                     }
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -2146953240) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -2146953240) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 873847519);

                  throw new RuntimeException("double");
               }

               var22 = 1060325305;
               int var6 = 0;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -107332151) {
                  break label174;
               }

               var22 = 1925430104;

               label160:
               while (true) {
                  int var16 = this.f3056;
                  if (var6 >= var16) {
                     m3245(var22, 112289606);
                     return this;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1776428349) {
                     break label182;
                  }

                  var22 ^= 43396569;
                  char[] var10 = this.f3052;
                  char var11 = var10[var6];
                  if (var11 == var1) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -2102610933) {
                        break label182;
                     }

                     var22 ^= 1334688931;
                     char[] var13 = this.f3052;
                     var13[var6] = var2;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -20885231) {
                        break label182;
                     }

                     var22 ^= 31738404;
                  } else {
                     label152:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                           case 135778877:
                           default:
                              break label182;
                           case 161850316:
                              var22 ^= 1315567239;
                           case 1734188995:
                              break label152;
                           case 2082945185:
                        }
                     }
                  }

                  var6 += 1044144135 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -236781519) {
                     break;
                  }

                  label142:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                        case 124218662:
                        default:
                           break label160;
                        case 143967287:
                           var22 ^= 355801855;
                           break label142;
                        case 1741643863:
                           break;
                        case 1765685881:
                           break label142;
                     }
                  }

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22) != 56784203) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var23) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var22)) {
                        case 1153568411:
                           var22 = m3245(var22, 2028814584);
                           break;
                        case 1481365449:
                           var22 ^= 998013906;
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -2086139560) {
                        break label182;
                     }

                     var22 = m3245(var22, 1656142451);
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -236781519) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1939416608 ^ var22)) {
                  int var10000 = 466655892 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 245738603 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (371228537 ^ var22)) {
                     var10000 = 1280219328 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1550393101 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (593792403 ^ var22)) {
                        var10000 = 1906238195 ^ var22;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -107332151) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (45152429 ^ var22));

         int var33 = 259397462 ^ var22;
         throw new IllegalAccessException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1481365449) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (108941757 ^ var22)) {
            int var27 = 878338971 ^ var22;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -2086139560 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1530617030 ^ var22)) {
               var27 = 856494385 ^ var22;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -2102610933 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1747997192 ^ var22)) {
                  var27 = 805011765 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1153568411 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (72078717 ^ var22)) {
                     var27 = 925308012 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1776428349 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (249800290 ^ var22)) {
                        var27 = 1440887720 ^ var22;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -20885231 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (73165205 ^ var22)) {
                           var27 = 643042085 ^ var22;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public C13 replaceAll(String var1, String var2) {
      int var35 = 940665433;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == -1064611127) {
         label310: {
            label346: {
               label308: {
                  label322: {
                     var35 = 1768164568;
                     int var24;
                     if (var1 == null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 1260414659) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 1260414659) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 1353196878);

                           throw new IllegalAccessException("double");
                        }

                        var35 = 1548475214;
                        var24 = 0;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != -497100174) {
                           break label310;
                        }

                        label303:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var35)) {
                              case 47359148:
                                 var35 = 692165261;
                                 break label303;
                              case 910949022:
                                 break;
                              case 966705365:
                                 break label303;
                              case 2093376676:
                              default:
                                 break label308;
                           }
                        }

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var35) != 267334192) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var37) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var35)) {
                              case 739810707:
                                 var35 = 589833126 ^ var35;
                                 break;
                              case 1242354793:
                                 var35 = 1877650073 ^ var35;
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 895058082) {
                           break label322;
                        }

                        label296:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var35)) {
                              case 149678989:
                                 var35 ^= 1667013170;
                                 break label296;
                              case 1280619188:
                              default:
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 739810707) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != (1334385159 ^ var35));

                                 int var10000 = 2082970588 ^ var35;
                                 throw new IllegalAccessException("double");
                              case 1466247858:
                                 break label296;
                              case 2075594331:
                           }
                        }
                     } else {
                        var35 = m3245(var35, 1488640705);
                        var24 = var1.length();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != -1896435511) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != -1896435511) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != (489202331 ^ var35));

                           int var63 = 127146777 ^ var35;
                           throw new RuntimeException("double");
                        }

                        var35 = 338263103 ^ var35;
                     }

                     label347: {
                        int var9 = var24;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == 800936241) {
                           var35 ^= 1828376926;
                           if (var24 <= (1225620344 ^ var35)) {
                              int var62 = 847801765 ^ var35;
                              return this;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 1215028162) {
                              break label347;
                           }

                           var35 ^= 949641822;
                           int var16;
                           if (var2 == null) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != -1934046925) {
                                 break label322;
                              }

                              var35 = 120255867 ^ var35;
                              var16 = (byte)(1992158301 ^ var35);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != -1242602773) {
                                 break label310;
                              }

                              var35 = m3245(var35, 1948609179);

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var35) != 40828097) {
                                    throw null;
                                 }

                                 throw new RuntimeException();
                              } catch (RuntimeException var36) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var35)) {
                                    case 348403248:
                                       var35 = 1168003572 ^ var35;
                                       break;
                                    case 2101781922:
                                       var35 = m3245(var35, 145621894);
                                       break;
                                    default:
                                       throw new IllegalAccessException("Error in hash");
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 943110546) {
                                 break label347;
                              }

                              label264:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var35)) {
                                    case 107647452:
                                       break label264;
                                    case 161286134:
                                       var35 ^= 574591757;
                                       break label264;
                                    case 691342628:
                                       break;
                                    case 1376708456:
                                    default:
                                       break label322;
                                 }
                              }
                           } else {
                              var35 ^= 1003170232;
                              var16 = var2.length();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 1390511346) {
                                 break label322;
                              }

                              var35 ^= 795178145;
                           }

                           int var10 = var16;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 701112827) {
                              break label322;
                           }

                           var35 ^= 102909780;
                           byte var5 = (byte)(1662714731 ^ var35);
                           int var11 = this.indexOf(var1, var5);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 416815963) {
                              break label322;
                           }

                           var35 = 90540807 ^ var35;

                           label286:
                           while (true) {
                              if (var11 < (1719568492 ^ var35)) {
                                 m3245(var35, 503029425);
                                 return this;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 871646051) {
                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 871646051) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (1306634576 ^ var35)) {
                                       int var51 = 2002096630 ^ var35;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == -601311509
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (1030908934 ^ var35)) {
                                          var51 = 1243672538 ^ var35;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == 348403248
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (360762263 ^ var35)) {
                                             var51 = 1549618915 ^ var35;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }
                              }

                              var35 = 1756433298 ^ var35;
                              int var28 = var11 + var9;
                              this.m3215(var11, var28, var9, var2, var10);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 1987846128) {
                                 break label308;
                              }

                              var35 = 1071480149 ^ var35;
                              int var30 = var11 + var10;
                              var11 = this.indexOf(var1, var30);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != -2003307175) {
                                 break label346;
                              }

                              label281:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var35)) {
                                    case 253033593:
                                       var35 ^= 426696733;
                                       break label281;
                                    case 477443927:
                                    default:
                                       break label286;
                                    case 1713169301:
                                       break label281;
                                    case 2015421248:
                                 }
                              }

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var35) != 242242556) {
                                    throw null;
                                 }

                                 throw new RuntimeException();
                              } catch (RuntimeException var38) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var35)) {
                                    case 932632552:
                                       var35 = m3245(var35, 1026314362);
                                       break;
                                    case 1138816433:
                                       var35 ^= 329421873;
                                       break;
                                    default:
                                       throw new IOException("Error in hash");
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != -554412999) {
                                    break label346;
                                 }

                                 var35 = 1570767595 ^ var35;
                              }
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 800936241) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != (525714428 ^ var35));

                        int var47 = 920655160 ^ var35;
                        throw new RuntimeException("double");
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 943110546) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (693151625 ^ var35)) {
                           int var60 = 2085270019 ^ var35;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == 1215028162 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (1437963597 ^ var35)) {
                              var60 = 1862162719 ^ var35;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 416815963) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (1364472558 ^ var35)) {
                        int var54 = 11007709 ^ var35;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == 932632552 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (1603289624 ^ var35)) {
                           var54 = 2146353821 ^ var35;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == 1390511346 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (935233389 ^ var35)) {
                              var54 = 1421315447 ^ var35;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == 895058082 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (1219677031 ^ var35)) {
                                 var54 = 98431458 ^ var35;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == -1934046925
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (2090600357 ^ var35)) {
                                    var54 = 256858114 ^ var35;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == 701112827
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (577616022 ^ var35)) {
                                       var54 = 1121450421 ^ var35;
                                       throw new IOException();
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 1987846128) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != (82238465 ^ var35));

               int var50 = 147438492 ^ var35;
               throw new RuntimeException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != -2003307175) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (1818000322 ^ var35)) {
                  int var48 = 1880717295 ^ var35;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == -554412999 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (122630779 ^ var35)) {
                     var48 = 776006847 ^ var35;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != -497100174) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (291464732 ^ var35)) {
               int var45 = 223307564 ^ var35;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == -1242602773 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (6271789 ^ var35)) {
                  var45 = 471158080 ^ var35;
                  throw new IOException("double");
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != -1064611127) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 1250161992);

         throw new IOException("double");
      }
   }

   public C13 replaceAll(C275 var1, String var2) {
      int var13 = 844666440;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1832603071) {
         byte var6 = 0;
         int var10 = this.f3056;
         byte var8 = -1;
         return this.replace(var1, var2, var6, var10, var8);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -906698981) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 558243001
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1832603071
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 77946040
         );

         throw new IllegalAccessException();
      }
   }

   public C13 replaceFirst(char var1, char var2) {
      int var22;
      label229: {
         label228: {
            label240: {
               var22 = 1854885240;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1954180035) {
                  var22 = 556582165;
                  if (var1 == var2) {
                     label170:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                           case 4627700:
                           case 1217852969:
                              return this;
                           case 1227393947:
                              break;
                           case 1447690048:
                           default:
                              break label170;
                        }
                     }
                  } else {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 157690025) {
                        break label240;
                     }

                     var22 = 1359325586;
                     int var6 = 0;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -2010297198) {
                        break label228;
                     }

                     var22 = 676897378;

                     while (true) {
                        int var16 = this.f3056;
                        if (var6 >= var16) {
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                                 case 237736645:
                                    int var30 = 1586416962 ^ var22;
                                    return this;
                                 case 1007544385:
                                    return this;
                                 case 1284572245:
                                 default:
                                    break label228;
                                 case 1527557731:
                              }
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1120211729) {
                           break;
                        }

                        var22 ^= 86907380;
                        char[] var10 = this.f3052;
                        char var11 = var10[var6];
                        if (var11 == var1) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1807080625) {
                              break label228;
                           }

                           var22 = 1613484035 ^ var22;
                           char[] var13 = this.f3052;
                           var13[var6] = var2;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1793809578) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1793809578) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (383476222 ^ var22));

                              int var29 = 1872492287 ^ var22;
                              throw new RuntimeException("double");
                           }

                           var22 = 1780271037 ^ var22;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 973955393) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 973955393) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (1438298809 ^ var22));

                              int var28 = 916646978 ^ var22;
                              throw new RuntimeException("double");
                           }

                           label202:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                                 case 202316492:
                                    var22 ^= 2009912050;
                                    break label202;
                                 case 203510634:
                                    break;
                                 case 351501749:
                                 default:
                                    break label240;
                                 case 2030665555:
                                    break label202;
                              }
                           }

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22) != 202536267) {
                                 throw null;
                              }

                              throw new IllegalAccessException();
                           } catch (IllegalAccessException var23) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var22)) {
                                 case -2073299246:
                                    var22 ^= 1647141602;
                                    break;
                                 case 1332766737:
                                    var22 ^= 458101050;
                                    break;
                                 default:
                                    throw new IllegalAccessException("Error in hash");
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1795104319) {
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                                    case 34997260:
                                       int var27 = 1148613400 ^ var22;
                                       return this;
                                    case 1078077485:
                                       return this;
                                    case 1404705040:
                                       break;
                                    case 1464561237:
                                    default:
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -2073299246) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (1828953571 ^ var22));

                                       int var26 = 1689352164 ^ var22;
                                       throw new IOException("double");
                                 }
                              }
                           }
                           break label229;
                        }

                        var22 ^= 810572685;
                        var6 += 489087002 ^ var22;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -382271272) {
                           break label240;
                        }

                        label178:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                              case 142298898:
                                 var22 ^= 1301945575;
                              case 157966757:
                                 break label178;
                              case 1094907067:
                              default:
                                 break label229;
                              case 2144120351:
                           }
                        }

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22) != 208566932) {
                              throw null;
                           }

                           throw new IOException();
                        } catch (IOException var24) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var22)) {
                              case -2048399390:
                                 var22 = m3245(var22, 1156322636);
                                 break;
                              case 963622914:
                                 var22 = m3245(var22, 1400708784);
                                 break;
                              default:
                                 throw new RuntimeException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1568191104) {
                              break;
                           }

                           var22 = m3245(var22, 1007176658);
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1954180035) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (856833347 ^ var22)) {
                     int var37 = 978557501 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1120211729 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1262592468 ^ var22)) {
                        var37 = 71383613 ^ var22;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1568191104 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1427388082 ^ var22)) {
                           var37 = 1769693797 ^ var22;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -2048399390 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (505797385 ^ var22)) {
                              var37 = 815614143 ^ var22;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 963622914 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1095781162 ^ var22)) {
                                 var37 = 178173393 ^ var22;
                                 throw new IOException();
                              }
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1332766737) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (2015053537 ^ var22)) {
                  int var34 = 1217953942 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 157690025 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1241684003 ^ var22)) {
                     var34 = 742219109 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -382271272 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1521741835 ^ var22)) {
                        var34 = 1062619283 ^ var22;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1229752061) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (572162978 ^ var22)) {
               int var31 = 297117221 ^ var22;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -2010297198 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1587773540 ^ var22)) {
                  var31 = 464166535 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1807080625 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (97606183 ^ var22)) {
                     var31 = 2023001725 ^ var22;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1795104319) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (656345771 ^ var22));

      int var10000 = 597625045 ^ var22;
      throw new RuntimeException("double");
   }

   public C13 replaceFirst(String var1, String var2) {
      int var22;
      int var29;
      label253: {
         var29 = 448173032;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -709583040) {
            var29 = 691547856;
            if (var1 != null) {
               var29 = m3245(var29, 162743290);
               var22 = var1.length();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 73099601) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 73099601) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (1398490307 ^ var29));

                  int var57 = 2018234567 ^ var29;
                  throw new IllegalAccessException("double");
               }

               var29 = 785198457 ^ var29;
               break label253;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1237415553) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1237415553) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1074375543);

               throw new IOException("double");
            }

            var29 = 1022344885;
            var22 = 0;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -411175511) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -411175511) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1430809153);

               throw new IOException("double");
            }

            var29 = 1581870228;

            try {
               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29) != 112073751) {
                  throw null;
               }

               throw new IllegalAccessException();
            } catch (IllegalAccessException var31) {
               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var29)) {
                  case -229940062:
                     var29 = 1890511953;
                     break;
                  case 548978312:
                     var29 = m3245(var29, 1958345600);
                     break;
                  default:
                     throw new IOException("Error in hash");
               }
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -2055773557) {
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                     case 173185394:
                        var29 ^= 2129177602;
                        break label253;
                     case 766029849:
                     default:
                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1646993341) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (61172202 ^ var29)) {
                              int var44 = 1456115629 ^ var29;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -2074313224 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (941310172 ^ var29)) {
                                 var44 = 176321057 ^ var29;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     case 1383023550:
                        break label253;
                     case 1474032589:
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -2055773557) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (206852258 ^ var29)) {
               int var10000 = 91890869 ^ var29;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -709583040 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1039792428 ^ var29)) {
                  var10000 = 1299989171 ^ var29;
                  throw new IOException("double");
               }
            }
         }
      }

      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1915880088) {
         var29 = 1540016776 ^ var29;
         if (var22 <= (1435273947 ^ var29)) {
            m3245(var29, 1158088036);
            return this;
         } else {
            label207: {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1402710310) {
                  var29 = 1184033608 ^ var29;
                  byte var5 = (byte)(320758163 ^ var29);
                  int var10 = this.indexOf(var1, var5);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1728901992) {
                     break label207;
                  }

                  var29 = 1100848314 ^ var29;
                  if (var10 < (1384381737 ^ var29)) {
                     m3245(var29, 1107849878);
                     return this;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1809847990) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1809847990) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (1466200779 ^ var29));

                     int var53 = 538618094 ^ var29;
                     throw new IllegalAccessException("double");
                  }

                  var29 = 512576338 ^ var29;
                  int var21;
                  if (var2 == null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1618326490) {
                        break label207;
                     }

                     var29 ^= 1410254511;
                     var21 = (byte)(402682068 ^ var29);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1073510752) {
                        break label207;
                     }

                     var29 = m3245(var29, 782849979);

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29) != 166169294) {
                           throw null;
                        }

                        throw new IllegalAccessException();
                     } catch (IllegalAccessException var30) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var29)) {
                           case -1646993341:
                              var29 = 878985956 ^ var29;
                              break;
                           case -1253491847:
                              var29 = m3245(var29, 1903688067);
                              break;
                           default:
                              throw new RuntimeException("Error in hash");
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1056372578) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1056372578) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (1930372973 ^ var29));

                           int var47 = 1883445152 ^ var29;
                           throw new IOException("double");
                        }

                        var29 = 128961861 ^ var29;
                     }
                  } else {
                     var29 = m3245(var29, 508590667);
                     var21 = var2.length();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1829346942) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1829346942) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (1919561293 ^ var29));

                        int var52 = 243223036 ^ var29;
                        throw new IOException("double");
                     }

                     var29 = 305127321 ^ var29;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 59284810) {
                     var29 = 546806193 ^ var29;
                     int var25 = var10 + var22;
                     this.m3215(var10, var25, var22, var2, var21);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 120869059) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 120869059) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (1616495490 ^ var29));

                        int var51 = 1468907943 ^ var29;
                        throw new IllegalAccessException("double");
                     }

                     int var50 = 1886193063 ^ var29;
                     return this;
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1402710310) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1819000642 ^ var29)) {
                     int var48 = 199966723 ^ var29;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 59284810 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1255927370 ^ var29)) {
                        var48 = 71291478 ^ var29;
                        throw new IOException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1618326490) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1644699656 ^ var29)) {
                  int var54 = 1258771404 ^ var29;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1073510752 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1027249319 ^ var29)) {
                     var54 = 1964527635 ^ var29;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1728901992 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (197640782 ^ var29)) {
                        var54 = 959484655 ^ var29;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1915880088) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (851939471 ^ var29));

         int var46 = 590868661 ^ var29;
         throw new RuntimeException("double");
      }
   }

   public C13 replaceFirst(C275 var1, String var2) {
      int var13 = 1542667454;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -543562254) {
         byte var6 = 0;
         int var10 = this.f3056;
         byte var8 = 1;
         return this.replace(var1, var2, var6, var10, var8);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1327267582) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1913890792
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -543562254
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 2017994842
         );

         throw new IOException();
      }
   }

   private void m3215(int var1, int var2, int var3, String var4, int var5) {
      int var43;
      label95: {
         var43 = 708559951;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 1373512313) {
            var43 = 261213667;
            int var13 = this.f3056;
            int var14 = var13 - var3;
            int var12 = var14 + var5;
            label84:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 2089709336) {
               var43 = 157247101;
               if (var5 != var3) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 1257976808) {
                     break label84;
                  }

                  var43 = 326736768;
                  this.ensureCapacity(var12);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != -1681073152) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != -1681073152) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 136767691);

                     throw new RuntimeException("double");
                  }

                  var43 = 342031121;
                  char[] var20 = this.f3052;
                  char[] var30 = this.f3052;
                  int var32 = var1 + var5;
                  int var36 = this.f3056;
                  int var37 = var36 - var2;
                  System.arraycopy(var20, var2, var30, var32, var37);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != -1558718328) {
                     break label95;
                  }

                  var43 = 474644760;
                  this.f3056 = var12;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != -497809216) {
                     break label95;
                  }

                  var43 = 1258497713;
               } else {
                  var43 = 1258497713;
               }

               if (var5 <= (1258497713 ^ var43)) {
                  m3245(var43, 658388096);
                  return;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 1478047114) {
                  break label95;
               }

               var43 = 1778045380 ^ var43;
               byte var29 = (byte)(586807157 ^ var43);
               char[] var34 = this.f3052;
               var4.getChars(var29, var5, var34, var1);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 399489961) {
                  int var47 = 1321526596 ^ var43;
                  return;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 2089709336) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (827106603 ^ var43)) {
               int var10000 = 1479166438 ^ var43;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 1373512313 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1885294359 ^ var43)) {
                  var10000 = 256181132 ^ var43;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 1257976808 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1843094027 ^ var43)) {
                     var10000 = 974807348 ^ var43;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 399489961 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1536524638 ^ var43)) {
                        var10000 = 150141400 ^ var43;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != -1558718328) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (444283444 ^ var43)) {
            int var48 = 541956024 ^ var43;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 1478047114 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1564235278 ^ var43)) {
               var48 = 1753624077 ^ var43;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == -497809216 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (774714365 ^ var43)) {
                  var48 = 1400501109 ^ var43;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   private C13 m3216(C275 var1, String var2, int var3, int var4, int var5) {
      int var56;
      label384: {
         label385: {
            label345: {
               label344: {
                  label343: {
                     label393: {
                        label361: {
                           var56 = 1485660671;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -999616518) {
                              var56 = 588765019;
                              if (var1 == null) {
                                 return this;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 415152857) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 415152857) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 114729109);

                                 throw new IOException("double");
                              }

                              var56 = 302326675;
                              if (this.f3056 == 0) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -1876353896) {
                                    return this;
                                 }
                                 break label385;
                              }

                              label338:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var56)) {
                                    case 48883433:
                                       var56 = 964845027;
                                    case 2091500955:
                                       int var38;
                                       if (var2 == null) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -871174375) {
                                             break label393;
                                          }

                                          var56 = 114613201 ^ var56;
                                          var38 = (byte)(1062635058 ^ var56);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -88854127) {
                                             break label338;
                                          }

                                          var56 = 434690364 ^ var56;

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var56) != 185663125) {
                                                throw null;
                                             }

                                             throw new IOException();
                                          } catch (IOException var53) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var56)) {
                                                case -245488127:
                                                   var56 = m3245(var56, 1193535059);
                                                   break;
                                                case 905115761:
                                                   var56 = 1605795229 ^ var56;
                                                   break;
                                                default:
                                                   throw new IOException("Error in hash");
                                             }
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -935258981) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -935258981) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != (1078045625 ^ var56));

                                             int var10000 = 1798405163 ^ var56;
                                             throw new IOException("double");
                                          }

                                          var56 = 967855134 ^ var56;
                                       } else {
                                          label326:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var56)) {
                                                case 258780261:
                                                   var56 ^= 229622565;
                                                   break label326;
                                                case 1168341990:
                                                default:
                                                   break label361;
                                                case 1706925311:
                                                   break;
                                                case 2043773120:
                                                   break label326;
                                             }
                                          }

                                          var38 = var2.length();
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -1586694607) {
                                             break label393;
                                          }

                                          var56 = 1955983435 ^ var56;
                                       }

                                       int var12 = var38;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 96695402) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 96695402) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != (753421558 ^ var56));

                                          int var78 = 93401528 ^ var56;
                                          throw new IOException("double");
                                       }

                                       var56 = 467360670 ^ var56;
                                       int var13 = var3;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -619075430) {
                                          var56 = 1797958741 ^ var56;

                                          label313:
                                          while (var13 < var4) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -2108896719) {
                                                break label343;
                                             }

                                             var56 ^= 308831559;
                                             if (var5 == (572652545 ^ var56)) {
                                                int var75 = 250851560 ^ var56;
                                                return this;
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 286253065) {
                                                break label344;
                                             }

                                             var56 = 1139902326 ^ var56;
                                             char[] var14 = this.f3052;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 243522491) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 243522491) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != (1891500349 ^ var56));

                                                int var70 = 1766476859 ^ var56;
                                                throw new IOException("double");
                                             }

                                             var56 = 2066507176 ^ var56;
                                             int var15 = var1.isMatch(var14, var13, var3, var4);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -673122568) {
                                                break label345;
                                             }

                                             var56 ^= 1960419865;
                                             if (var15 > (1847966918 ^ var56)) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 1898833459) {
                                                   break label344;
                                                }

                                                var56 ^= 1796271530;
                                                int var46 = var13 + var15;
                                                this.m3215(var13, var46, var15, var2, var12);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 699042656) {
                                                   break label393;
                                                }

                                                var56 ^= 284446653;
                                                int var30 = var4 - var15;
                                                var4 = var30 + var12;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -1375144312) {
                                                   break label343;
                                                }

                                                var56 ^= 189448110;
                                                int var33 = var13 + var12;
                                                byte var44 = (byte)(512467326 ^ var56);
                                                var13 = var33 - var44;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -195228680) {
                                                   break label361;
                                                }

                                                var56 ^= 646838705;
                                                if (var5 > (939940046 ^ var56)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -1070414223) {
                                                      break label344;
                                                   }

                                                   var56 ^= 1402297106;
                                                   var5 += -1804796893 ^ var56;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 1553473251) {
                                                      break label384;
                                                   }

                                                   var56 ^= 307184093;
                                                } else {
                                                   var56 ^= 1104812751;
                                                }
                                             } else {
                                                label265:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var56)) {
                                                      case 90796954:
                                                         var56 ^= 402259655;
                                                         break label265;
                                                      case 643718113:
                                                         break;
                                                      case 705532437:
                                                         break label265;
                                                      case 864696567:
                                                      default:
                                                         break label385;
                                                   }
                                                }
                                             }

                                             var13 += 2044477952 ^ var56;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -824045557) {
                                                break label384;
                                             }

                                             var56 = 1486437027 ^ var56;

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var56) != 7780604) {
                                                   throw null;
                                                }

                                                throw new RuntimeException();
                                             } catch (RuntimeException var54) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var56)) {
                                                   case -2067194326:
                                                      var56 = 1619536882 ^ var56;
                                                      break;
                                                   case 170640657:
                                                      var56 = 290746517 ^ var56;
                                                      break;
                                                   default:
                                                      throw new RuntimeException("Error in hash");
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -2138553927) {
                                                   break label344;
                                                }

                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var56)) {
                                                      case 220254203:
                                                         var56 ^= 5804401;
                                                         continue label313;
                                                      case 445385567:
                                                      default:
                                                         break label345;
                                                      case 905810090:
                                                         continue label313;
                                                      case 1588025013:
                                                   }
                                                }
                                             }
                                          }

                                          m3245(var56, 479974831);
                                          return this;
                                       }
                                       break label338;
                                    case 1111177286:
                                    default:
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -245488127) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 290973610);

                                       throw new IllegalAccessException("double");
                                    case 1582551237:
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -999616518) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1234458859 ^ var56)) {
                                 int var62 = 451278146 ^ var56;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -619075430 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (351154377 ^ var56)) {
                                    var62 = 1251909742 ^ var56;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -88854127
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (713405209 ^ var56)) {
                                       var62 = 1008615865 ^ var56;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -195228680) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != (798400939 ^ var56));

                        int var65 = 1916067615 ^ var56;
                        throw new IOException("double");
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -871174375) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1293707996 ^ var56)) {
                           int var79 = 1721513865 ^ var56;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 699042656 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1548293120 ^ var56)) {
                              var79 = 2118571229 ^ var56;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -1586694607 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1777644013 ^ var56)) {
                                 var79 = 117591348 ^ var56;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -1375144312) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (152897235 ^ var56)) {
                        int var76 = 232051081 ^ var56;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -2108896719 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1371285578 ^ var56)) {
                           var76 = 652271069 ^ var56;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -1070414223) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (30414878 ^ var56)) {
                     int var71 = 498296177 ^ var56;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 286253065 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1330713233 ^ var56)) {
                        var71 = 960164652 ^ var56;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -2138553927 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1990860633 ^ var56)) {
                           var71 = 337221199 ^ var56;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 1898833459 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (834684573 ^ var56)) {
                              var71 = 1715143347 ^ var56;
                              throw new IOException();
                           }
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -673122568) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != (1624286482 ^ var56));

            int var69 = 341696391 ^ var56;
            throw new IOException("double");
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -1876353896) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != (161960958 ^ var56));

         int var82 = 1431364469 ^ var56;
         throw new IllegalAccessException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 1553473251) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1482781445 ^ var56)) {
            int var66 = 1471952137 ^ var56;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -824045557 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1780486279 ^ var56)) {
               var66 = 358006573 ^ var56;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 1720870729 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1310148651 ^ var56)) {
                  var66 = 1269076114 ^ var56;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   public C13 reverse() {
      int var36 = 750672995;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 1710416665) {
         var36 = 456277884;
         if (this.f3056 == 0) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -644744224) {
               return this;
            }
         } else {
            var36 = m3245(var36, 1254635759);
            int var13 = this.f3056;
            byte var2 = (byte)(1375340433 ^ var36);
            int var5 = var13 / var2;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -1882178406) {
               var36 = 358563645 ^ var36;
               char[] var6 = this.f3052;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 623494514) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 623494514) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != (1363587272 ^ var36));

                  int var56 = 1611096103 ^ var36;
                  throw new IllegalAccessException("double");
               }

               var36 = 1133744414 ^ var36;
               int var7 = (byte)(121022896 ^ var36);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 968183168) {
                  label205: {
                     var36 = 1458970840 ^ var36;
                     int var19 = this.f3056;
                     byte var27 = (byte)(1371572585 ^ var36);
                     int var8 = var19 - var27;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -1912321214) {
                        var36 = 455796629 ^ var36;

                        while (true) {
                           if (var7 >= var5) {
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var36)) {
                                    case 19299808:
                                       int var55 = 1840965264 ^ var36;
                                    case 1050965745:
                                       return this;
                                    case 286403652:
                                    default:
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -706287287) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != (143944841 ^ var36));

                                       int var54 = 1476858002 ^ var36;
                                       throw new IllegalAccessException("double");
                                    case 545145899:
                                 }
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1465087978) {
                              break label205;
                           }

                           var36 = 1077781751 ^ var36;
                           char var9 = var6[var7];
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1455312976) {
                              break;
                           }

                           var36 = 1221823185 ^ var36;
                           char var32 = var6[var8];
                           var6[var7] = var32;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 270665434) {
                              break label205;
                           }

                           label220: {
                              var36 = 1396717204 ^ var36;
                              var6[var8] = var9;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -1977372040) {
                                 var36 ^= 1217367611;
                                 var7 += 1506539637 ^ var36;
                                 var8 += -1506539637 ^ var36;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -832584798) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -832584798) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != (732020064 ^ var36));

                                    int var46 = 746935029 ^ var36;
                                    throw new IOException("double");
                                 }

                                 label146:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var36)) {
                                       case 234580139:
                                          var36 ^= 1668752733;
                                          break label220;
                                       case 1147870143:
                                          break;
                                       case 1724260641:
                                       default:
                                          break label146;
                                       case 1762482743:
                                          break label220;
                                    }
                                 }
                              }

                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -1977372040) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != (2120648265 ^ var36));

                              int var45 = 1727407490 ^ var36;
                              throw new RuntimeException("double");
                           }

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var36) != 30267075) {
                                 throw null;
                              }

                              throw new IOException();
                           } catch (IOException var37) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var36)) {
                                 case -706287287:
                                    var36 = m3245(var36, 75666526);
                                    break;
                                 case 381105066:
                                    var36 = 2095623938 ^ var36;
                                    break;
                                 default:
                                    throw new IllegalAccessException("Error in hash");
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -235779143) {
                                 break;
                              }

                              var36 = 1960060810 ^ var36;
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1455312976) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (2055685927 ^ var36)) {
                           int var47 = 1298597867 ^ var36;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 2030476433 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (118480615 ^ var36)) {
                              var47 = 1385954444 ^ var36;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -235779143 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1088603779 ^ var36)) {
                                 var47 = 1870680908 ^ var36;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 981746537 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1033983050 ^ var36)) {
                                    var47 = 1900614934 ^ var36;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -1912321214
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1327359041 ^ var36)) {
                                       var47 = 785878780 ^ var36;
                                       throw new IOException();
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 270665434) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1625609790 ^ var36)) {
                        int var52 = 1418323280 ^ var36;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 1465087978 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1820001219 ^ var36)) {
                           var52 = 1655560382 ^ var36;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -1882178406) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (544040866 ^ var36)) {
               int var10000 = 568906273 ^ var36;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -644744224 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (562186535 ^ var36)) {
                  var10000 = 2020360927 ^ var36;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 968183168 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (2115669272 ^ var36)) {
                     var10000 = 292625594 ^ var36;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1710416665) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1154723862
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 381105066
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1003379738
         );

         throw new RuntimeException("double");
      }
   }

   public String rightString(int var1) {
      int var23 = 517744936;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -153007808) {
         var23 = 425992453;
         if (var1 <= 0) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -887027672) {
               var23 = 540160520;
               return blcficqakn(m3242(), var23);
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -1969924030) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 1972499258
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -887027672
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 149516455
               );

               throw new IllegalAccessException();
            }
         } else {
            var23 = 641632386;
            int var11 = this.f3056;
            if (var1 >= var11) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 838091793) {
                  char[] var14 = this.f3052;
                  byte var17 = 0;
                  int var20 = this.f3056;
                  return new String(var14, var17, var20);
               } else {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 838091793) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 521331701);

                  throw new IllegalAccessException("double");
               }
            } else {
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23)) {
                     case 169414213:
                     case 1421447113:
                        char[] var12 = this.f3052;
                        int var15 = this.f3056;
                        int var16 = var15 - var1;
                        return new String(var12, var16, var1);
                     case 365246836:
                        break;
                     case 1339690975:
                     default:
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 26316865) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 1309788247);

                        throw new RuntimeException("double");
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -153007808) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 355863413);

         throw new RuntimeException("double");
      }
   }

   public C13 set(CharSequence var1) {
      int var10 = 1928324172;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1753275805) {
         var10 = 846687552;
         this.clear();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1816434175) {
            var10 = 233351500;
            this.append(var1);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1866812000) {
               return this;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1866812000) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1313362163 ^ var10)) {
            int var10000 = 885211841 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1816434175 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1731423478 ^ var10)) {
               var10000 = 715498206 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1753275805 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (668663094 ^ var10)) {
                  var10000 = 2039243629 ^ var10;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 472304459 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1508058854 ^ var10)) {
                     var10000 = 1571984659 ^ var10;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   public C13 setCharAt(int var1, char var2) {
      int var12 = 542966968;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 48768449) {
         var12 = 55322530;
         this.validateIndex(var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 442580240) {
            var12 = 274611266;
            char[] var7 = this.f3052;
            var7[var1] = var2;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -2098077168) {
               return this;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 442580240) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (765855255 ^ var12)) {
            int var10000 = 1946200485 ^ var12;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -2098077168 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (994822397 ^ var12)) {
               var10000 = 243070386 ^ var12;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 48768449 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (411247440 ^ var12)) {
                  var10000 = 1880712022 ^ var12;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public C13 setLength(int var1) {
      int var29;
      label201: {
         label202: {
            label180: {
               var29 = 618098354;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 649819537) {
                  var29 = 1037763320;
                  if (var1 < 0) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -287828031) {
                        StringIndexOutOfBoundsException var6 = new StringIndexOutOfBoundsException(var1);
                        throw var6;
                     }
                     break label180;
                  }

                  label176:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                        case 131622939:
                           var29 = 288747712;
                           break label176;
                        case 684799944:
                        default:
                           break label180;
                        case 825399786:
                           break;
                        case 1628342870:
                           break label176;
                     }
                  }

                  int var19 = this.f3056;
                  if (var1 < var19) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1984985600) {
                        var29 ^= 1931807702;
                        this.f3056 = var1;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 277338291) {
                           label164:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                                 case 59007442:
                                 default:
                                    break label201;
                                 case 234914922:
                                    var29 ^= 1281974657;
                                    break label164;
                                 case 522808924:
                                    break;
                                 case 1543548564:
                                    break label164;
                              }
                           }

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29) != 168539645) {
                                 throw null;
                              }

                              throw new RuntimeException();
                           } catch (RuntimeException var30) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var29)) {
                                 case 1942803641:
                                    var29 = m3245(var29, 1583536226);
                                    break;
                                 case 2033774003:
                                    var29 = m3245(var29, 524050243);
                                    break;
                                 default:
                                    throw new RuntimeException("Error in hash");
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -2133190741) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -2133190741) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (14482760 ^ var29));

                                 int var34 = 761551633 ^ var29;
                                 throw new RuntimeException("double");
                              }
                           }

                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                                 case 64433761:
                                    break;
                                 case 154444193:
                                    int var10000 = 1992001049 ^ var29;
                                    return this;
                                 case 166042544:
                                 default:
                                    break label202;
                                 case 367374289:
                                    return this;
                              }
                           }
                        }
                     }
                  } else {
                     var29 = 646788738 ^ var29;
                     int var21 = this.f3056;
                     if (var1 <= var21) {
                        m3245(var29, 823657134);
                        return this;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1111084527) {
                        break label202;
                     }

                     var29 = 1901785552 ^ var29;
                     this.ensureCapacity(var1);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 923909266) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 923909266) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (1680354835 ^ var29));

                        int var46 = 547190393 ^ var29;
                        throw new IllegalAccessException("double");
                     }

                     var29 = 1583932793 ^ var29;
                     int var5 = this.f3056;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1000958120) {
                        break label201;
                     }

                     var29 = 743045308 ^ var29;
                     this.f3056 = var1;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1508289863) {
                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1508289863) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (2142399383 ^ var29)) {
                              int var43 = 1007399061 ^ var29;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1942803641 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (907982408 ^ var29)) {
                                 var43 = 895919510 ^ var29;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }

                     var29 = 1521550468 ^ var29;
                     char[] var15 = this.f3052;
                     byte var4 = (byte)(1852976851 ^ var29);
                     Arrays.fill(var15, var5, var1, (char)var4);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1938912923) {
                        int var42 = 1758652991 ^ var29;
                        return this;
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 2033774003) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (185832607 ^ var29)) {
                     int var35 = 1394113567 ^ var29;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 277338291 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (543332628 ^ var29)) {
                        var35 = 2097418258 ^ var29;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 649819537 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (306079066 ^ var29)) {
                           var35 = 169599641 ^ var29;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1938912923 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (487111053 ^ var29)) {
                              var35 = 280699201 ^ var29;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 912953651 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (2065767551 ^ var29)) {
                                 var35 = 1191057479 ^ var29;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1984985600 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (431999734 ^ var29)
                                    )
                                  {
                                    var35 = 588081245 ^ var29;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 889595744
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (531061661 ^ var29)) {
                                       var35 = 566255172 ^ var29;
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

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -287828031) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1460995607);

            throw new IllegalAccessException("double");
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1111084527) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (1123959198 ^ var29));

         int var47 = 1622064694 ^ var29;
         throw new RuntimeException("double");
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1000958120) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (1041641154 ^ var29));

      int var45 = 82188956 ^ var29;
      throw new IOException("double");
   }

   public C13 setNewLineText(String var1) {
      int var7 = 1201228876;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1019896418) {
         var7 = 2081810699;
         this.f3053 = var1;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -525383589) {
            return this;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -525383589) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1757889721
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1307423917
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 607260626
            );

            throw new IllegalAccessException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1019896418) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 257861874);

         throw new IllegalAccessException("double");
      }
   }

   public C13 setNullText(String var1) {
      int var12;
      label92: {
         label79: {
            var12 = 1925870482;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1772905325) {
               var12 = 360413376;
               if (var1 == null) {
                  var12 = m3245(var12, 1340245938);
                  break label79;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1411660288) {
                  var12 = 1211795444;
                  if (var1.isEmpty()) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1104428962) {
                        break label92;
                     }

                     var12 = 171936721;
                     var1 = null;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1375493768) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1375493768) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1027454476);

                        throw new IllegalAccessException("double");
                     }

                     var12 = 1520041842;
                     break label79;
                  } else {
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12)) {
                           case 200355666:
                              var12 = 1520041842;
                              break label79;
                           case 711791988:
                              break;
                           case 1034192661:
                           default:
                              break label92;
                           case 1310395865:
                              break label79;
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1772905325) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1125440225 ^ var12)) {
                  int var10000 = 620907422 ^ var12;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -2115491269 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (281282223 ^ var12)) {
                     var10000 = 1914824217 ^ var12;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1411660288 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1650169326 ^ var12)) {
                        var10000 = 176605722 ^ var12;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }

         this.f3054 = var1;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -724567150) {
            int var17 = 715455029 ^ var12;
            return this;
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -724567150) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != (1153485437 ^ var12));

         int var16 = 625938198 ^ var12;
         throw new RuntimeException("double");
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1104428962) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 632201544);

      throw new RuntimeException("double");
   }

   public int size() {
      int var5 = 1877039256;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 2131412163) {
         return this.f3056;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2131412163) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1019259604
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 829696769
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1889216788
         );

         throw new IOException();
      }
   }

   public boolean startsWith(String var1) {
      int var28;
      label228: {
         label215: {
            var28 = 997446622;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -610361615) {
               var28 = 1316202544;
               if (var1 == null) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1939685762) {
                     return false;
                  }
                  break label228;
               }

               label200:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28)) {
                     case 134241198:
                        var28 = 1178407585;
                     case 407609403:
                        break label200;
                     case 678665199:
                        break;
                     case 1715842798:
                     default:
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -624126678) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 768698407);

                        throw new IllegalAccessException("double");
                  }
               }

               int var5 = var1.length();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 837326090) {
                  var28 ^= 1132113144;
                  if (var5 == (88587865 ^ var28)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 708702920) {
                        var28 = 1738364098 ^ var28;
                        return (boolean)((byte)(1658514074 ^ var28));
                     }
                  } else {
                     label192:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28)) {
                           case 83052340:
                              var28 ^= 1767116653;
                              break label192;
                           case 1182984697:
                           default:
                              break label215;
                           case 1549212764:
                              break label192;
                           case 1558706829:
                        }
                     }

                     int var21 = this.f3056;
                     if (var5 > var21) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1620937123) {
                           var28 = 927605649 ^ var28;
                           return (boolean)((byte)(1532596901 ^ var28));
                        }
                        break label215;
                     }

                     label185:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28)) {
                           case 23481159:
                              var28 ^= 1572315243;
                           case 1756413422:
                              int var6 = (byte)(832835935 ^ var28);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1927247111) {
                                 break label215;
                              }

                              for (var28 ^= 1958687300; var6 < var5; var28 ^= 21991779) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 685316314) {
                                    break label185;
                                 }

                                 var28 ^= 1533486808;
                                 char[] var15 = this.f3052;
                                 char var16 = var15[var6];
                                 char var25 = var1.charAt(var6);
                                 if (var16 != var25) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -203411944) {
                                       var28 = 1475039368 ^ var28;
                                       return (boolean)((byte)(1234654539 ^ var28));
                                    }
                                    break label185;
                                 }

                                 label158:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28)) {
                                       case 185619797:
                                          var28 ^= 1659021326;
                                       case 1043692441:
                                          var6 += 2090773964 ^ var28;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -453677461) {
                                             break label228;
                                          }

                                          var28 = m3245(var28, 435873519);

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28) != 74593525) {
                                                throw null;
                                             }

                                             throw new IllegalAccessException();
                                          } catch (IllegalAccessException var29) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var28)) {
                                                case 723671315:
                                                   var28 = 556857690 ^ var28;
                                                   break label158;
                                                case 1108838131:
                                                   var28 = 739656358 ^ var28;
                                                   break label158;
                                                default:
                                                   throw new IOException("Error in hash");
                                             }
                                          }
                                       case 1658215322:
                                       default:
                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 750917483) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (460696620 ^ var28)) {
                                                int var10000 = 1859398339 ^ var28;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1108838131
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (2039145476 ^ var28)) {
                                                   var10000 = 2071583979 ^ var28;
                                                   throw new IOException("double");
                                                }
                                             }
                                          }
                                       case 2129851130:
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 581276610) {
                                    break label185;
                                 }
                              }

                              var28 = m3245(var28, 545481206);
                              return (boolean)((byte)(1704477420 ^ var28));
                           case 445302600:
                           default:
                              break label185;
                           case 754698289:
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 581276610) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1014125158 ^ var28)) {
                  int var38 = 1462419064 ^ var28;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 685316314 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1856323967 ^ var28)) {
                     var38 = 1091572376 ^ var28;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 708702920 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (358073993 ^ var28)) {
                        var38 = 568457279 ^ var28;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -203411944 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1950354508 ^ var28)) {
                           var38 = 131928296 ^ var28;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1287301722 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1761720977 ^ var28)) {
                              var38 = 1910831490 ^ var28;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -610361615 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (638800473 ^ var28)) {
                                 var38 = 1717156618 ^ var28;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 723671315 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (2021150717 ^ var28)) {
                                    var38 = 1824978850 ^ var28;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 383210715
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (2021917437 ^ var28)) {
                                       var38 = 1095692490 ^ var28;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1890222441
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (289785583 ^ var28)) {
                                          var38 = 1334265558 ^ var28;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 837326090
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1619772850 ^ var28)) {
                                             var38 = 1207054840 ^ var28;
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
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1927247111) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1452365824 ^ var28)) {
               int var36 = 1545871385 ^ var28;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1620937123 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (2032740711 ^ var28)) {
                  var36 = 985733811 ^ var28;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1939685762) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1488511493 ^ var28)) {
            int var48 = 592565052 ^ var28;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -453677461 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1629774514 ^ var28)) {
               var48 = 1791668582 ^ var28;
               throw new RuntimeException("double");
            }
         }
      }
   }

   @Override
   public CharSequence subSequence(int var1, int var2) {
      int var23 = 1575872257;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -277923830) {
         var23 = 2104443165;
         if (var1 < 0) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -344323861) {
               StringIndexOutOfBoundsException var6 = new StringIndexOutOfBoundsException(var1);
               throw var6;
            }
         } else {
            label88:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23)) {
                  case 50852679:
                     var23 = 332100966;
                  case 1962158565:
                     int var14 = this.f3056;
                     if (var2 <= var14) {
                        var23 = m3245(var23, 1062225407);
                        if (var1 > var2) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 1691976905) {
                              int var29 = 1445922531 ^ var23;
                              int var19 = var2 - var1;
                              StringIndexOutOfBoundsException var11 = new StringIndexOutOfBoundsException(var19);
                              throw var11;
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 1691976905) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1845140079 ^ var23)) {
                                 int var27 = 913331445 ^ var23;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -710822957 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (601022924 ^ var23)) {
                                    var27 = 603820672 ^ var23;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }

                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23)) {
                              case 107774643:
                                 int var26 = 726108578 ^ var23;
                              case 950236981:
                                 return this.substring(var1, var2);
                              case 1027733730:
                              default:
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 1055246808) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != (1964404885 ^ var23));

                                 int var25 = 1750571545 ^ var23;
                                 throw new IOException("double");
                              case 1198448706:
                           }
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -1638159568) {
                        int var10000 = 1810111568 ^ var23;
                        StringIndexOutOfBoundsException var12 = new StringIndexOutOfBoundsException(var2);
                        throw var12;
                     }
                     break label88;
                  case 145503879:
                  default:
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -1048884813) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 1595181503);

                     throw new IOException("double");
                  case 1653636099:
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -277923830) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (851168003 ^ var23)) {
            int var30 = 637238190 ^ var23;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -1638159568 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1473763702 ^ var23)) {
               var30 = 106285383 ^ var23;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -344323861 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (53272335 ^ var23)) {
                  var30 = 227544673 ^ var23;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public String substring(int var1) {
      int var9 = 1503395174;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -857740494) {
         int var6 = this.f3056;
         return this.substring(var1, var6);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1017853631) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1241083233
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -857740494
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1302803610
         );

         throw new IOException();
      }
   }

   public String substring(int var1, int var2) {
      int var17 = 1777414644;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1334415267) {
         var17 = 750652279;
         int var14 = this.validateRange(var1, var2);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1710250937) {
            char[] var12 = this.f3052;
            int var13 = var14 - var1;
            return new String(var12, var1, var13);
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1710250937) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1809448777 ^ var17)) {
            int var10000 = 1137771309 ^ var17;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 515811929 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1259742220 ^ var17)) {
               var10000 = 971414527 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1334415267 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1529023350 ^ var17)) {
                  var10000 = 491564040 ^ var17;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public char[] toCharArray() {
      int var10 = 369945594;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1335402544) {
         var10 = 142173856;
         if (this.f3056 == 0) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1137390848) {
               var10 = 1320934224;
               char[] var6 = ArrayUtils.EMPTY_CHAR_ARRAY;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1977539202) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1977539202) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1965528965
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1714820083
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 330195540
                  );

                  throw new IllegalAccessException("double");
               }

               var10 = m3245(var10, 1447684780);

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10) != 5593130) {
                     throw null;
                  }

                  throw new RuntimeException();
               } catch (RuntimeException var11) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var10)) {
                     case -946761760:
                        var10 = m3245(var10, 1456600430);
                        break;
                     case -524995464:
                        var10 = 1379230237 ^ var10;
                        break;
                     default:
                        throw new IllegalAccessException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1897800850) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1897800850) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != (1662970760 ^ var10));

                     int var10000 = 113674352 ^ var10;
                     throw new IOException("double");
                  }

                  m3245(var10, 585434860);
                  return var6;
               }
            }
         } else {
            var10 = 284780137;
            char[] var5 = this.f3052;
            int var7 = this.f3056;
            char[] var20 = Arrays.copyOf(var5, var7);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -2016726200) {
               return var20;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -524995464) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1761026815 ^ var10)) {
            int var15 = 1655714281 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1335402544 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (2493341 ^ var10)) {
               var15 = 1544649798 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -946761760 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (755725454 ^ var10)) {
                  var15 = 1654411685 ^ var10;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1137390848 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (909765477 ^ var10)) {
                     var15 = 1068495147 ^ var10;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -2016726200 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1042034735 ^ var10)) {
                        var15 = 722813667 ^ var10;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      }
   }

   public char[] toCharArray(int var1, int var2) {
      int var20 = 2117657205;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -238611541) {
         var20 = 105829728;
         int var17 = this.validateRange(var1, var2);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 846637824) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 846637824) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 686838597);

            throw new IOException("double");
         }

         var20 = 1588878639;
         int var6 = var17 - var1;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -173872774) {
            var20 = 878840187;
            if (var6 == 0) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1559213095) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1559213095) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1136166435);

                  throw new RuntimeException("double");
               }

               var20 = 1762997688;
               char[] var13 = ArrayUtils.EMPTY_CHAR_ARRAY;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1219079619) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1219079619) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1061839217);

                  throw new IOException("double");
               }

               var20 = 517113850;

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20) != 196606374) {
                     throw null;
                  }

                  throw new RuntimeException();
               } catch (RuntimeException var21) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var20)) {
                     case -1903706566:
                        var20 = 138716814;
                        break;
                     case -158056496:
                        var20 = m3245(var20, 1502892361);
                        break;
                     default:
                        throw new RuntimeException("Error in hash");
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 976663962) {
                  int var30 = 2075447312 ^ var20;
                  return var13;
               }
            } else {
               var20 = m3245(var20, 1948591685);
               char[] var12 = this.f3052;
               char[] var34 = Arrays.copyOfRange(var12, var1, var17);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 37321202) {
                  int var33 = 2092247453 ^ var20;
                  return var34;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 976663962) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (130687517 ^ var20)) {
                  int var31 = 1581746587 ^ var20;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 37321202 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (385005480 ^ var20)) {
                     var31 = 661734634 ^ var20;
                     throw new IOException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -158056496) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1640791733 ^ var20)) {
            int var10000 = 816538147 ^ var20;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -238611541 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (755872240 ^ var20)) {
               var10000 = 48678874 ^ var20;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -173872774 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (305327110 ^ var20)) {
                  var10000 = 766387685 ^ var20;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -409979623 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (2098187863 ^ var20)) {
                     var10000 = 196659355 ^ var20;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      }
   }

   @Override
   public String toString() {
      int var9 = 446078938;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -726335792) {
         char[] var5 = this.f3052;
         byte var3 = 0;
         int var6 = this.f3056;
         return new String(var5, var3, var6);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -965321320) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1681674966
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -726335792
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 832799875
         );

         throw new IllegalAccessException();
      }
   }

   public StringBuffer toStringBuffer() {
      int var12 = 1079148281;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 43251658) {
         int var7 = this.f3056;
         StringBuffer var1 = new StringBuffer(var7);
         char[] var6 = this.f3052;
         byte var8 = 0;
         int var9 = this.f3056;
         return var1.append(var6, var8, var9);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 43251658) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 27197339
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 169680970
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1712087469
         );

         throw new RuntimeException();
      }
   }

   public StringBuilder toStringBuilder() {
      int var12 = 301237376;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1885068288) {
         int var7 = this.f3056;
         StringBuilder var1 = new StringBuilder(var7);
         char[] var6 = this.f3052;
         byte var8 = 0;
         int var9 = this.f3056;
         return var1.append(var6, var8, var9);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1885068288) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 849833165
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 422395155
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1300229594
         );

         throw new IllegalAccessException();
      }
   }

   public C13 trim() {
      int var42;
      var42 = 1605131572;
      label306:
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -43849310) {
         label322: {
            var42 = 2109553779;
            if (this.f3056 == 0) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -303438949) {
                  return this;
               }
            } else {
               label319: {
                  label344: {
                     var42 = 448989577;
                     int var4 = this.f3056;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -703050680) {
                        var42 = 1454129375;
                        char[] var5 = this.f3052;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1251866886) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1251866886) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 893719238);

                           throw new IOException("double");
                        }

                        var42 = 21700390;
                        int var6 = 0;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 173603120) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 173603120) {
                              }
                           } while (
                              mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1020555803
                                 || mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 2077706771
                                 || mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 719370734
                           );

                           throw new IllegalAccessException("double");
                        }

                        var42 = 1308899546;

                        label296:
                        while (true) {
                           if (var6 < var4) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1881261778) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1881261778) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (948431135 ^ var42));

                                 int var54 = 341751517 ^ var42;
                                 throw new RuntimeException("double");
                              }

                              var42 = 41427972 ^ var42;
                              char var16 = var5[var6];
                              byte var28 = (byte)(1283202302 ^ var42);
                              if (var16 <= var28) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1675683570) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1675683570) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (448466370 ^ var42));

                                    int var53 = 1950965457 ^ var42;
                                    throw new RuntimeException("double");
                                 }

                                 var42 = 2143360442 ^ var42;
                                 var6 += 868026725 ^ var42;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1645720799) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1645720799) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (435662527 ^ var42));

                                    int var10000 = 92081022 ^ var42;
                                    throw new RuntimeException("double");
                                 }

                                 var42 = 1556602918 ^ var42;

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42) != 134106261) {
                                       throw null;
                                    }

                                    throw new RuntimeException();
                                 } catch (RuntimeException var44) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                                       case -832080381:
                                          var42 = m3245(var42, 1847625105);
                                          break;
                                       case 2077706771:
                                          var42 = 2023129619 ^ var42;
                                          break;
                                       default:
                                          throw new RuntimeException("Error in hash");
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1084007800) {
                                       break label322;
                                    }

                                    var42 = m3245(var42, 1508397963);
                                    continue;
                                 }
                              }

                              var42 = m3245(var42, 164614629);
                           } else {
                              var42 = 196605409 ^ var42;
                           }

                           label283:
                           while (true) {
                              if (var6 < var4) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 765356506) {
                                    break label344;
                                 }

                                 var42 = 1001669105 ^ var42;
                                 byte var3 = (byte)(2114424011 ^ var42);
                                 int var31 = var4 - var3;
                                 char var19 = var5[var31];
                                 byte var32 = (byte)(2114424042 ^ var42);
                                 if (var19 <= var32) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -264477101) {
                                       break label319;
                                    }

                                    var42 = 511817978 ^ var42;
                                    var4 += -1619407921 ^ var42;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 70361475) {
                                       break label344;
                                    }

                                    var42 = m3245(var42, 1590087844);

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42) != 144540830) {
                                          throw null;
                                       }

                                       throw new RuntimeException();
                                    } catch (RuntimeException var43) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                                          case -957979687:
                                             var42 = 449712840 ^ var42;
                                             break;
                                          case -234412895:
                                             var42 = 475150887 ^ var42;
                                             break;
                                          default:
                                             throw new IllegalAccessException("Error in hash");
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 278328729) {
                                          break label344;
                                       }

                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                                             case 33860968:
                                                var42 ^= 1738609544;
                                                continue label283;
                                             case 1199402657:
                                                break;
                                             case 1341028624:
                                                continue label283;
                                             case 2024531064:
                                             default:
                                                break label306;
                                          }
                                       }
                                    }
                                 }

                                 var42 = m3245(var42, 366864186);
                              } else {
                                 var42 = m3245(var42, 778675915);
                              }

                              int var34 = this.f3056;
                              if (var4 < var34) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1590910851) {
                                    break label322;
                                 }

                                 var42 = 1548299080 ^ var42;
                                 int var38 = this.f3056;
                                 this.delete(var4, var38);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1130756671) {
                                    break label319;
                                 }

                                 var42 = 1541976803 ^ var42;
                              } else {
                                 label258:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                                       case 16210683:
                                          var42 ^= 128031147;
                                          break label258;
                                       case 696981983:
                                       default:
                                          break label296;
                                       case 1003446012:
                                          break label258;
                                       case 1507000441:
                                    }
                                 }
                              }

                              if (var6 <= (1820062299 ^ var42)) {
                                 int var66 = 482425159 ^ var42;
                                 return this;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1675596507) {
                                 var42 = 932187048 ^ var42;
                                 byte var36 = (byte)(1542191603 ^ var42);
                                 this.delete(var36, var6);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -547369062) {
                                    int var65 = 726741743 ^ var42;
                                    return this;
                                 }
                                 break label319;
                              }
                              break label344;
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -703050680) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (1945076926 ^ var42));

                     int var56 = 2092722420 ^ var42;
                     throw new IllegalAccessException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -2049550109) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (906562735 ^ var42)) {
                        int var57 = 1843950328 ^ var42;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1675596507 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1476235980 ^ var42)) {
                           var57 = 901449746 ^ var42;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -832080381 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1433731757 ^ var42)) {
                              var57 = 1741474094 ^ var42;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -234412895 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (188567413 ^ var42)) {
                                 var57 = 1137576066 ^ var42;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -957979687 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1684370020 ^ var42)
                                    )
                                  {
                                    var57 = 741510816 ^ var42;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 278328729
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (555178986 ^ var42)) {
                                       var57 = 2111671941 ^ var42;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 70361475
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (508549342 ^ var42)) {
                                          var57 = 170456054 ^ var42;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 765356506
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (110026337 ^ var42)) {
                                             var57 = 1166146351 ^ var42;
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

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -303438949) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1123517157 ^ var42)) {
                  int var70 = 417983631 ^ var42;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1130756671 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (72464254 ^ var42)) {
                     var70 = 839525 ^ var42;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -547369062 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (454449041 ^ var42)) {
                        var70 = 483033266 ^ var42;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -264477101 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (682877575 ^ var42)) {
                           var70 = 1687335534 ^ var42;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1579282377) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1440096305 ^ var42)) {
               int var67 = 603312743 ^ var42;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1084007800 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (2142198339 ^ var42)) {
                  var67 = 32075891 ^ var42;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1590910851 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (734337506 ^ var42)) {
                     var67 = 1078342048 ^ var42;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -43849310) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (258973758 ^ var42));

      int var55 = 1415675299 ^ var42;
      throw new IOException("double");
   }

   protected void validateIndex(int var1) {
      label64: {
         int var10 = 179413722;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1435309776) {
            var10 = 784090670;
            if (var1 >= 0) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1977758065) {
                  var10 = 492650639;
                  int var7 = this.f3056;
                  if (var1 >= var7) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -353762184) {
                        break label64;
                     }
                  } else {
                     label51:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                           case 149205064:
                           case 1112713636:
                              return;
                           case 834933326:
                           default:
                              break label51;
                           case 1749684761:
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -353762184) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 666488906);

                  throw new IOException("double");
               }
            } else {
               label61:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                     case 177006917:
                     case 1800897969:
                        break label64;
                     case 383906793:
                        break;
                     case 763840409:
                     default:
                        break label61;
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1435309776) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1286933392 ^ var10)) {
               int var10000 = 445318248 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1977758065 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (805507770 ^ var10)) {
                  var10000 = 756754144 ^ var10;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -830667381 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (843562365 ^ var10)) {
                     var10000 = 1012260268 ^ var10;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      }

      StringIndexOutOfBoundsException var6 = new StringIndexOutOfBoundsException(var1);
      throw var6;
   }

   protected int validateRange(int var1, int var2) {
      int var18;
      label99: {
         var18 = 1613900806;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 26304563) {
            var18 = 2085079698;
            if (var1 < 0) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -499231597) {
                  StringIndexOutOfBoundsException var12 = new StringIndexOutOfBoundsException(var1);
                  throw var12;
               }
               break label99;
            }

            label96:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var18)) {
                  case 13329469:
                     var18 = 530577785;
                  case 1609254117:
                     int var13 = this.f3056;
                     if (var2 > var13) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -50345016) {
                           break label99;
                        }

                        var18 ^= 285117992;
                        var2 = this.f3056;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 2064366216) {
                           break label96;
                        }

                        var18 ^= 1935416759;
                     } else {
                        label89:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var18)) {
                              case 222686405:
                                 var18 ^= 1671599007;
                                 break label89;
                              case 237015405:
                              default:
                                 break label99;
                              case 1560917078:
                                 break;
                              case 1577093824:
                                 break label89;
                           }
                        }
                     }

                     if (var1 <= var2) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var18)) {
                              case 11961120:
                                 int var22 = 1406039104 ^ var18;
                              case 570664874:
                                 return var2;
                              case 288280192:
                                 break;
                              case 1295052782:
                              default:
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -459890816) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != (2089570182 ^ var18));

                                 int var21 = 2118564522 ^ var18;
                                 throw new IllegalAccessException("double");
                           }
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -504670413) {
                        var18 = 1622128918 ^ var18;
                        String var5 = blcficqakn(m3243(), var18);
                        StringIndexOutOfBoundsException var10 = new StringIndexOutOfBoundsException(var5);
                        throw var10;
                     }
                     break label99;
                  case 762071660:
                  default:
                     break label96;
                  case 1227588691:
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 26304563) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1052006053 ^ var18)) {
               int var10000 = 287452979 ^ var18;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 2064366216 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1579920306 ^ var18)) {
                  var10000 = 1845556591 ^ var18;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -504670413) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1360073313 ^ var18)) {
            int var23 = 881483314 ^ var18;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -499231597 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1735831728 ^ var18)) {
               var23 = 2124033314 ^ var18;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 650484008 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (2107343064 ^ var18)) {
                  var23 = 356594789 ^ var18;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 2140730673 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1515742955 ^ var18)) {
                     var23 = 764654301 ^ var18;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -50345016 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1952430900 ^ var18)) {
                        var23 = 1819132605 ^ var18;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      }
   }

   static {
      f3060[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
      f3060[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
      f3060[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
      f3060[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
      f3060[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
      f3060[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
      f3060[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
      f3060[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
      f3060[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
      f3060[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
      f3060[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
      f3060[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
      f3060[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
      f3060[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
      f3060[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
      int var11 = 1654360469;
      int var8 = new Random(-6253567779084309093L).nextInt();
      f3057 = -1472471261 ^ var8;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 349981867) {
         var11 = 1364137246;
         f3050 = Boolean.FALSE.toString().length();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1971803918) {
            f3051 = Boolean.TRUE.toString().length();
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 349981867) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1259516172 ^ var11)) {
            int var10000 = 140452321 ^ var11;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1971803918 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (350871263 ^ var11)) {
               var10000 = 63234698 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1647032581 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1338372601 ^ var11)) {
                  var10000 = 1605985242 ^ var11;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public static String blcficqakn(byte[] var0, int var1) {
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
      String var29 = f3059;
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

   private static byte[] m3217() {
      return new byte[]{0, 0, 0, 13, 0, 0, 0, 0};
   }

   private static byte[] m3218() {
      return new byte[]{0, 0, 0, 16, 0, 0, 0, 13};
   }

   private static byte[] m3219() {
      return new byte[]{0, 0, 0, 20, 0, 0, 0, 29};
   }

   private static byte[] m3220() {
      return new byte[]{0, 0, 0, 24, 0, 0, 0, 49};
   }

   private static byte[] m3221() {
      return new byte[]{0, 0, 0, 20, 0, 0, 0, 73};
   }

   private static byte[] m3222() {
      return new byte[]{0, 0, 0, 40, 0, 0, 0, 93};
   }

   private static byte[] m3223() {
      return new byte[]{0, 0, 0, 22, 0, 0, 0, -123};
   }

   private static byte[] m3224() {
      return new byte[]{0, 0, 0, 20, 0, 0, 0, -101};
   }

   private static byte[] m3225() {
      return new byte[]{0, 0, 0, 24, 0, 0, 0, -81};
   }

   private static byte[] m3226() {
      return new byte[]{0, 0, 0, 24, 0, 0, 0, -57};
   }

   private static byte[] m3227() {
      return new byte[]{0, 0, 0, 20, 0, 0, 0, -33};
   }

   private static byte[] m3228() {
      return new byte[]{0, 0, 0, 20, 0, 0, 0, -13};
   }

   private static byte[] m3229() {
      return new byte[]{0, 0, 0, 24, 0, 0, 1, 7};
   }

   private static byte[] m3230() {
      return new byte[]{0, 0, 0, 24, 0, 0, 1, 31};
   }

   private static byte[] m3231() {
      return new byte[]{0, 0, 0, 20, 0, 0, 1, 55};
   }

   private static byte[] m3232() {
      return new byte[]{0, 0, 0, 0, 0, 0, 1, 75};
   }

   private static byte[] m3233() {
      return new byte[]{0, 0, 0, 0, 0, 0, 1, 75};
   }

   private static byte[] m3234() {
      return new byte[]{0, 0, 0, 0, 0, 0, 1, 75};
   }

   private static byte[] m3235() {
      return new byte[]{0, 0, 0, 0, 0, 0, 1, 75};
   }

   private static byte[] m3236() {
      return new byte[]{0, 0, 0, 0, 0, 0, 1, 75};
   }

   private static byte[] m3237() {
      return new byte[]{0, 0, 0, 11, 0, 0, 1, 75};
   }

   private static byte[] m3238() {
      return new byte[]{0, 0, 0, 16, 0, 0, 1, 86};
   }

   private static byte[] m3239() {
      return new byte[]{0, 0, 0, 16, 0, 0, 1, 102};
   }

   private static byte[] m3240() {
      return new byte[]{0, 0, 0, 0, 0, 0, 1, 118};
   }

   private static byte[] m3241() {
      return new byte[]{0, 0, 0, 0, 0, 0, 1, 118};
   }

   private static byte[] m3242() {
      return new byte[]{0, 0, 0, 0, 0, 0, 1, 118};
   }

   private static byte[] m3243() {
      return new byte[]{0, 0, 0, 11, 0, 0, 1, 118};
   }

   private static byte[] m3244() {
      return new byte[]{
         53,
         93,
         49,
         94,
         48,
         89,
         56,
         69,
         57,
         92,
         52,
         80,
         48,
         92,
         48,
         122,
         49,
         76,
         53,
         82,
         49,
         86,
         48,
         85,
         56,
         67,
         49,
         127,
         53,
         92,
         48,
         67,
         54,
         87,
         57,
         84,
         49,
         95,
         53,
         86,
         48,
         21,
         54,
         90,
         57,
         93,
         49,
         88,
         53,
         85,
         48,
         65,
         54,
         94,
         57,
         2,
         49,
         22,
         50,
         121,
         56,
         94,
         57,
         78,
         56,
         89,
         57,
         93,
         50,
         89,
         56,
         84,
         57,
         24,
         56,
         75,
         57,
         69,
         50,
         81,
         56,
         66,
         57,
         76,
         56,
         113,
         57,
         95,
         50,
         84,
         56,
         85,
         57,
         64,
         56,
         2,
         57,
         17,
         54,
         65,
         49,
         76,
         57,
         81,
         55,
         71,
         53,
         66,
         50,
         120,
         56,
         87,
         48,
         83,
         53,
         80,
         54,
         74,
         49,
         24,
         57,
         93,
         55,
         64,
         53,
         69,
         50,
         69,
         56,
         25,
         48,
         85,
         53,
         80,
         54,
         18,
         49,
         78,
         57,
         81,
         55,
         89,
         53,
         95,
         50,
         85,
         56,
         84,
         55,
         93,
         52,
         92,
         48,
         82,
         48,
         76,
         56,
         95,
         56,
         20,
         50,
         93,
         53,
         69,
         56,
         75,
         55,
         76,
         52,
         18,
         48,
         87,
         48,
         93,
         56,
         23,
         56,
         66,
         50,
         81,
         53,
         92,
         56,
         81,
         55,
         92,
         49,
         81,
         57,
         94,
         56,
         92,
         50,
         112,
         56,
         93,
         49,
         80,
         57,
         85,
         56,
         64,
         50,
         25,
         56,
         94,
         49,
         65,
         57,
         67,
         56,
         76,
         50,
         25,
         56,
         81,
         49,
         81,
         57,
         16,
         56,
         95,
         50,
         75,
         56,
         86,
         49,
         85,
         57,
         68,
         56,
         93,
         50,
         75,
         56,
         19,
         49,
         64,
         57,
         88,
         56,
         89,
         50,
         87,
         56,
         19,
         49,
         71,
         57,
         68,
         56,
         89,
         50,
         75,
         56,
         71,
         49,
         125,
         57,
         94,
         56,
         92,
         50,
         92,
         56,
         75,
         49,
         81,
         51,
         93,
         54,
         86,
         49,
         123,
         57,
         95,
         52,
         87,
         51,
         83,
         50,
         73,
         50,
         25,
         49,
         89,
         51,
         70,
         54,
         65,
         49,
         70,
         57,
         17,
         52,
         81,
         51,
         83,
         50,
         17,
         50,
         79,
         49,
         85,
         51,
         95,
         54,
         91,
         49,
         86,
         52,
         91,
         53,
         83,
         54,
         89,
         53,
         82,
         51,
         64,
         55,
         93,
         54,
         22,
         55,
         88,
         53,
         70,
         52,
         68,
         53,
         66,
         54,
         23,
         53,
         87,
         51,
         81,
         55,
         21,
         54,
         64,
         55,
         84,
         53,
         95,
         52,
         94,
         53,
         82,
         50,
         67,
         52,
         71,
         50,
         89,
         49,
         66,
         48,
         68,
         50,
         121,
         52,
         93,
         50,
         92,
         49,
         85,
         48,
         72,
         50,
         16,
         52,
         94,
         50,
         77,
         49,
         67,
         48,
         68,
         50,
         16,
         52,
         81,
         50,
         93,
         49,
         16,
         48,
         70,
         50,
         81,
         52,
         95,
         50,
         81,
         49,
         84,
         49,
         65,
         56,
         77,
         53,
         80,
         54,
         67,
         52,
         67,
         49,
         123,
         56,
         87,
         53,
         85,
         54,
         84,
         52,
         79,
         49,
         18,
         56,
         84,
         53,
         68,
         54,
         66,
         52,
         67,
         49,
         18,
         56,
         91,
         53,
         84,
         54,
         17,
         52,
         65,
         49,
         83,
         56,
         85,
         53,
         88,
         54,
         85,
         53,
         85,
         55,
         82,
         53,
         95,
         52,
         85,
         55,
         65,
         57,
         95,
         55,
         21,
         49,
         89,
         50,
         66,
         53,
         74,
         55,
         67,
         53,
         17,
         52,
         80,
         55,
         80,
         57,
         23,
         55,
         67,
         49,
         85,
         50,
         91,
         53,
         80,
         55,
         83,
         49,
         93,
         49,
         92,
         54,
         91,
         51,
         84,
         57,
         71,
         49,
         89,
         49,
         25,
         54,
         88,
         51,
         70,
         57,
         64,
         49,
         69,
         49,
         25,
         54,
         87,
         51,
         86,
         57,
         19,
         49,
         71,
         49,
         88,
         54,
         89,
         51,
         90,
         57,
         87,
         49,
         71,
         50,
         68,
         56,
         89,
         48,
         64,
         54,
         67,
         49,
         125,
         50,
         94,
         56,
         92,
         48,
         87,
         54,
         79,
         49,
         20,
         50,
         93,
         56,
         77,
         48,
         65,
         54,
         67,
         49,
         20,
         50,
         82,
         56,
         93,
         48,
         18,
         54,
         65,
         49,
         85,
         50,
         92,
         56,
         81,
         48,
         86,
         49,
         74,
         55,
         64,
         54,
         81,
         52,
         68,
         51,
         70,
         49,
         112,
         55,
         90,
         54,
         84,
         52,
         83,
         51,
         74,
         49,
         25,
         55,
         89,
         54,
         69,
         52,
         69,
         51,
         70,
         49,
         25,
         55,
         86,
         54,
         85,
         52,
         22,
         51,
         68,
         49,
         88,
         55,
         88,
         54,
         89,
         52,
         82,
         53,
         92,
         52,
         86,
         52,
         88,
         50,
         83,
         53,
         68,
         52,
         91,
         52,
         22,
         50,
         89,
         53,
         69,
         52,
         64,
         52,
         66,
         50,
         20,
         53,
         82,
         52,
         86,
         52,
         22,
         50,
         66,
         53,
         81,
         52,
         95,
         52,
         95,
         50,
         80,
         49,
         84,
         51,
         91,
         50,
         80,
         57,
         25,
         49,
         10,
         49,
         17,
         51,
         70,
         50,
         64,
         57,
         88,
         49,
         68,
         49,
         69,
         49,
         125,
         50,
         91,
         57,
         67,
         56,
         82,
         50,
         89,
         49,
         93,
         50,
         81,
         57,
         21,
         56,
         95,
         50,
         80,
         49,
         90,
         50,
         82,
         57,
         65,
         56,
         91,
         50,
         15,
         49,
         20,
         53,
         113,
         48,
         93,
         51,
         67,
         48,
         84,
         50,
         89,
         56,
         89,
         51,
         87,
         53,
         16,
         53,
         93,
         53,
         94,
         48,
         85,
         51,
         70,
         48,
         80,
         50,
         65,
         56,
         10,
         51,
         19,
         52,
         82,
         57,
         93,
         56,
         80,
         53,
         22,
         48,
         8,
         55,
         25,
         51,
         75,
         52,
         65,
         54,
         81,
         52,
         69,
         57,
         71
      };
   }

   private static int m3245(int var0, int var1) {
      return var1 ^ var0;
   }

   class TextStringBuilderReader extends Reader {
      private int f2187;
      private int f2188;
      private static int f2189;
      private transient int f2190;
      private static String[] f2191 = new String[15];

      TextStringBuilderReader() {
         int var7 = 1265612849;
         this.f2190 = 560163245 ^ f2189;

         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var7)) {
               case 36192177:
                  var7 = 922753805;
               case 1546623795:
                  int var10000 = 542411610 ^ var7;
                  return;
               case 909760580:
               default:
                  throw new RuntimeException();
               case 1252343465:
            }
         }
      }

      @Override
      public void close() {
         int var3 = 1569162812;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != -331599390) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != -331599390) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 2009785285
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 737749034
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 1436641064
            );

            throw new IllegalAccessException();
         }
      }

      @Override
      public void mark(int var1) {
         int var7 = 1884825904;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -2101261949) {
            var7 = 868710249;
            int var4 = this.f2188;
            this.f2187 = var4;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1640252599) {
               return;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -44821558) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1957966803 ^ var7)) {
               int var10000 = 618281602 ^ var7;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1640252599 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (2134527375 ^ var7)) {
                  var10000 = 728454419 ^ var7;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -2101261949 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1226178405 ^ var7)) {
                     var10000 = 5921901 ^ var7;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      }

      @Override
      public boolean markSupported() {
         int var4 = 1684562264;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == 591596227) {
            return true;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 591596227) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 537472009
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 893829753
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 756205098
            );

            throw new IllegalAccessException();
         }
      }

      @Override
      public int read() {
         int var13 = 48935285;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 391482280) {
            var13 = 1175505737;
            if (!this.ready()) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 814111306) {
                  return -1;
               } else {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -970175519) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1983013270
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 814111306
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1235687351
                  );

                  throw new IOException();
               }
            } else {
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
                     case 48338094:
                     default:
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 351572923) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1136946116);

                        throw new IllegalAccessException("double");
                     case 130076621:
                        var13 = 1654559351;
                     case 969245704:
                        C13 var6 = C13.this;
                        int var8 = this.f2188;
                        byte var10 = (byte)(1654559350 ^ var13);
                        int var9 = var8 + var10;
                        this.f2188 = var9;
                        return var6.charAt(var8);
                     case 572961172:
                  }
               }
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 391482280) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 156711078);

            throw new RuntimeException("double");
         }
      }

      @Override
      public int read(char[] var1, int var2, int var3) {
         int var56 = 1132798822;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 472455986) {
            var56 = 1437716745;
            label141:
            if (var2 >= 0) {
               label203: {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -1383167926) {
                     var56 = 1682406821;
                     if (var3 < 0) {
                        m2198(var56, 712011096);
                        break label141;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 574352683) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 574352683) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 759505308);

                        throw new IllegalAccessException("double");
                     }

                     var56 = 2020434497;
                     int var32 = var1.length;
                     if (var2 > var32) {
                        m2198(var56, 911897276);
                        break label141;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -1016393205) {
                        var56 = 55585738;
                        int var12 = var2 + var3;
                        int var35 = var1.length;
                        if (var12 > var35) {
                           break label141;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 444685904) {
                           var56 = 321190629;
                           if (var2 + var3 < 0) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -1725442264) {
                                 break label141;
                              }
                           } else {
                              label177:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var56)) {
                                    case 85439807:
                                       var56 = 1341893162;
                                       break label177;
                                    case 1096318441:
                                    default:
                                       break label203;
                                    case 1518135135:
                                       break label177;
                                    case 2080653579:
                                 }
                              }

                              if (var3 == (1341893162 ^ var56)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 2145210706) {
                                    var56 = 758530366 ^ var56;
                                    return (byte)(1657662228 ^ var56);
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 2145210706) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (2092096369 ^ var56)) {
                                       int var65 = 1158424575 ^ var56;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 376395939
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (810746561 ^ var56)) {
                                          var65 = 55895667 ^ var56;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }

                              label170:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var56)) {
                                    case 184014410:
                                       var56 ^= 565222486;
                                    case 1722301995:
                                       int var18 = this.f2188;
                                       int var39 = C13.this.size();
                                       if (var18 >= var39) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 1918481379) {
                                             var56 = 586321502 ^ var56;
                                             return (byte)(-1287239715 ^ var56);
                                          }

                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 1918481379) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != (1276888745 ^ var56));

                                          int var64 = 1928697022 ^ var56;
                                          throw new IOException("double");
                                       }

                                       var56 = m2198(var56, 190692359);
                                       int var20 = this.f2188;
                                       int var21 = var20 + var3;
                                       int var43 = C13.this.size();
                                       if (var21 > var43) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 682906587) {
                                             break label170;
                                          }

                                          var56 ^= 1398154597;
                                          int var24 = C13.this.size();
                                          int var45 = this.f2188;
                                          var3 = var24 - var45;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -1308264207) {
                                             break label170;
                                          }

                                          var56 ^= 1260833323;
                                       } else {
                                          var56 = m2198(var56, 410054478);
                                       }

                                       C13 var27 = C13.this;
                                       int var47 = this.f2188;
                                       int var50 = this.f2188;
                                       int var51 = var50 + var3;
                                       var27.getChars(var47, var51, var1, var2);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -348968533) {
                                          var56 ^= 474731277;
                                          int var48 = this.f2188;
                                          int var49 = var48 + var3;
                                          this.f2188 = var49;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 158183875) {
                                             int var63 = 1222758694 ^ var56;
                                             return var3;
                                          }
                                          break label203;
                                       }
                                       break label170;
                                    case 497474765:
                                       break;
                                    case 1475730737:
                                    default:
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 1315125489) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != (1482735856 ^ var56));

                                       int var10000 = 1612809030 ^ var56;
                                       throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 682906587) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1756436016 ^ var56)) {
                        int var67 = 838935602 ^ var56;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 444685904 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1284730027 ^ var56)) {
                           var67 = 78330147 ^ var56;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -1308264207 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1893642207 ^ var56)) {
                              var67 = 2127935581 ^ var56;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -348968533 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1142775028 ^ var56)) {
                                 var67 = 543427458 ^ var56;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -1725442264
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1761017341 ^ var56)) {
                                    var67 = 1748299515 ^ var56;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -1016393205
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1788539643 ^ var56)) {
                                       var67 = 1042356033 ^ var56;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -1383167926
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (316490473 ^ var56)) {
                                          var67 = 1921930045 ^ var56;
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
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 158183875) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (753835078 ^ var56)) {
                     int var61 = 1009448886 ^ var56;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 1707983122 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1156476444 ^ var56)) {
                        var61 = 1343570976 ^ var56;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            IndexOutOfBoundsException var31 = new IndexOutOfBoundsException();
            throw var31;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 472455986) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 1155503225);

            throw new IllegalAccessException("double");
         }
      }

      @Override
      public boolean ready() {
         int var9;
         label129: {
            var9 = 1029728402;
            label104:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -352107375) {
               var9 = 433587982;
               int var3 = this.f2188;
               int var6 = C13.this.size();
               if (var3 < var6) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -826263440) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -826263440) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 2047375998);

                     throw new IOException("double");
                  }

                  var9 = 2002078501;
                  byte var19 = 1;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1163241173) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1163241173) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1648098552);

                     throw new IOException("double");
                  }

                  var9 = 2049089258;

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9) != 212036039) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var10) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var9)) {
                        case -787155117:
                           var9 = 1822896332;
                           break;
                        case -203488910:
                           var9 = m2198(var9, 853332194);
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1698268771) {
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
                           case 42172972:
                              int var18 = 1126896122 ^ var9;
                              return (boolean)var19;
                           case 371195347:
                              return (boolean)var19;
                           case 810102772:
                           default:
                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 2086734257) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (505605658 ^ var9)) {
                                    int var16 = 2071678928 ^ var9;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -203488910 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (884333725 ^ var9)) {
                                       var16 = 792761574 ^ var9;
                                       throw new RuntimeException();
                                    }
                                 }
                              }
                           case 1718704445:
                        }
                     }
                  }
                  break label129;
               }

               label111:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
                     case 34772083:
                        var9 = 642669225;
                     case 1296285850:
                        break label111;
                     case 1838420449:
                     default:
                        break label104;
                     case 1994173821:
                  }
               }

               byte var4 = (byte)(642669225 ^ var9);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 846386505) {
                  int var13 = 163740575 ^ var9;
                  return (boolean)var4;
               }
               break label129;
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -352107375) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != (357275364 ^ var9));

            int var10000 = 394746330 ^ var9;
            throw new IOException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 846386505) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1250011901 ^ var9)) {
               int var14 = 1307994348 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1698268771 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1760419144 ^ var9)) {
                  var14 = 927135134 ^ var9;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      @Override
      public void reset() {
         int var6 = 1387486757;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1785007830) {
            var6 = 987199926;
            int var3 = this.f2187;
            this.f2188 = var3;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -692335183) {
               return;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1975606326) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (368522474 ^ var6)) {
               int var10000 = 452418704 ^ var6;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -692335183 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (2057435936 ^ var6)) {
                  var10000 = 1116152572 ^ var6;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1785007830 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (953124743 ^ var6)) {
                     var10000 = 1056291873 ^ var6;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }

      @Override
      public long skip(long var1) {
         int var44 = 2131569909;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -127309909) {
            var44 = 1036889862;
            long var10 = this.f2188;
            long var12 = var10 + var1;
            long var39 = C13.this.size();
            if (var12 > var39) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -294815695) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -294815695) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1840200042);

                  throw new RuntimeException("double");
               }

               var44 = 1384078637;
               int var17 = C13.this.size();
               int var29 = this.f2188;
               var1 = var17 - var29;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1812272790) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1812272790) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 647966313);

                  throw new IllegalAccessException("double");
               }

               var44 = 865967733;
            } else {
               var44 = m2198(var44, 240136563);
            }

            long var54;
            if (((var54 = var1 - 0L) == 0L ? 0 : (var54 < 0L ? -1 : 1)) < (865967733 ^ var44)) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1662192727) {
                  int var53 = 1215523277 ^ var44;
                  return 0L;
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1662192727) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (1030456327 ^ var44));

               int var52 = 2004196414 ^ var44;
               throw new RuntimeException("double");
            }

            var44 = m2198(var44, 1253292597);
            long var31 = this.f2188;
            int var35 = (int)(var31 + var1);
            this.f2188 = var35;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -915332605) {
               int var51 = 2111001040 ^ var44;
               return var1;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -127309909) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1528712003 ^ var44)) {
               int var10000 = 1778336821 ^ var44;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -545800765 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (491628846 ^ var44)) {
                  var10000 = 191580462 ^ var44;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -915332605 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1440517047 ^ var44)) {
                     var10000 = 136249748 ^ var44;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 669756544 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (83061632 ^ var44)) {
                        var10000 = 1134794868 ^ var44;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }

      static {
         f2191[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
         f2191[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
         f2191[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
         f2191[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
         f2191[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
         f2191[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
         f2191[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
         f2191[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
         f2191[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
         f2191[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
         f2191[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
         f2191[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
         f2191[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
         f2191[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
         f2191[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
         int var3 = new Random(-8522105172262512704L).nextInt();
         f2189 = -579636671 ^ var3;
      }

      public static String ikdykctlku(byte[] var0, byte[] var1, int var2) {
         byte[] var7 = Integer.toString(var2).getBytes();
         int var8 = 0;

         while (true) {
            int var16 = var0.length;
            if (var8 >= var16) {
               Charset var30 = StandardCharsets.UTF_16;
               return new String(var0, var30);
            }

            byte var19 = var0[var8];
            int var34 = var7.length;
            int var31 = var8 % var34;
            byte var27 = var7[var31];
            byte var21 = (byte)(var19 ^ var27);
            var0[var8] = var21;
            byte var22 = var0[var8];
            int var36 = var1.length;
            int var33 = var8 % var36;
            byte var29 = var1[var33];
            byte var24 = (byte)(var22 ^ var29);
            var0[var8] = var24;
            var8++;
         }
      }

      private static byte[] m2197() {
         return new byte[]{
            65,
            113,
            109,
            4,
            25,
            104,
            107,
            127,
            31,
            74,
            27,
            49,
            96,
            64,
            77,
            63,
            23,
            8,
            13,
            33,
            65,
            71,
            45,
            56,
            22,
            113,
            99,
            116,
            71,
            65,
            43,
            34,
            71,
            56,
            21,
            123,
            25,
            120,
            83,
            59,
            117,
            23,
            9,
            121,
            2,
            53,
            90,
            73,
            60,
            27,
            29,
            78,
            21,
            107,
            65,
            44,
            123,
            63,
            1,
            15,
            93,
            102,
            106,
            114,
            125,
            40,
            19,
            57,
            57,
            106,
            119,
            92,
            47,
            62,
            76,
            127,
            116,
            78,
            44,
            82,
            63,
            65,
            23,
            69,
            116,
            44,
            116,
            122,
            29,
            84,
            76,
            78,
            17,
            12,
            101,
            41,
            14,
            101,
            39,
            77
         };
      }

      private static int m2198(int var0, int var1) {
         return var1 ^ var0;
      }
   }

   class TextStringBuilderTokenizer extends C461 {
      private static int f246;
      private transient int f247;
      private static String[] f248 = new String[19];

      TextStringBuilderTokenizer() {
         int var7 = 331322665;
         super();
         m176(var7, 1870434280);
         var7 = 2093161153;
         this.f247 = 1004505488 ^ f246;

         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var7)) {
               case 28999446:
                  var7 = 1923419901;
               case 1902960112:
                  int var10000 = 1688934932 ^ var7;
                  return;
               case 610481176:
                  break;
               case 1013718624:
               default:
                  throw new IOException();
            }
         }
      }

      @Override
      public String getContent() {
         int var11 = 585193381;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 386579753) {
            var11 = 1908287573;
            String var2 = super.getContent();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1913568597) {
               var11 = 967379524;
               if (var2 != null) {
                  m176(var11, 841326185);
                  return var2;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -850898399) {
                  return C13.this.toString();
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1550098792) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (45100272 ^ var11)) {
               int var10000 = 1575679894 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 386579753 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (29966819 ^ var11)) {
                  var10000 = 1233737415 ^ var11;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1913568597 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (518680063 ^ var11)) {
                     var10000 = 2118652158 ^ var11;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1209812007 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1640646447 ^ var11)) {
                        var10000 = 1875939943 ^ var11;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -850898399 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1152135201 ^ var11)) {
                           var10000 = 981690006 ^ var11;
                           throw new IOException();
                        }
                     }
                  }
               }
            }
         }
      }

      @Override
      protected List<String> tokenize(char[] var1, int var2, int var3) {
         int var21 = 1686977874;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 610921107) {
            var21 = 274918148;
            if (var1 != null) {
               m176(var21, 201212002);
               return super.tokenize(var1, var2, var3);
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -2095622112) {
               char[] var13 = C13.this.getBuffer();
               byte var6 = 0;
               int var17 = C13.this.size();
               return super.tokenize(var13, var6, var17);
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 446315384) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1198251708 ^ var21)) {
               int var10000 = 1543294743 ^ var21;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 610921107 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1410037210 ^ var21)) {
                  var10000 = 1726702869 ^ var21;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -2095622112 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1557501075 ^ var21)) {
                     var10000 = 1958096230 ^ var21;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }

      static {
         f248[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
         f248[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
         f248[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
         f248[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
         f248[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
         f248[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
         f248[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
         f248[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
         f248[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
         f248[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
         f248[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
         f248[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
         f248[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
         f248[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
         f248[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
         f248[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
         f248[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
         f248[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
         f248[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         int var3 = new Random(-6610092116111227547L).nextInt();
         f246 = 1635377352 ^ var3;
      }

      public static String aybtafbxbi(byte[] var0, byte[] var1, int var2) {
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

      private static byte[] m175() {
         return new byte[]{
            120,
            86,
            5,
            28,
            120,
            29,
            2,
            112,
            101,
            50,
            84,
            79,
            67,
            47,
            29,
            19,
            70,
            83,
            118,
            50,
            69,
            98,
            49,
            29,
            23,
            117,
            10,
            61,
            6,
            91,
            12,
            8,
            46,
            6,
            104,
            112,
            19,
            77,
            25,
            44,
            71,
            105,
            19,
            15,
            38,
            20,
            15,
            116,
            90,
            8,
            9,
            24,
            104,
            41,
            103,
            101,
            94
         };
      }

      private static int m176(int var0, int var1) {
         return var0 ^ var1;
      }
   }

   class TextStringBuilderWriter extends Writer {
      private static int f62;
      private transient int f63;
      private static byte[] f64 = m66();
      private static String[] f65 = new String[19];

      TextStringBuilderWriter() {
         int var7 = 1737094294;
         this.f63 = 1062626065 ^ f62;
         var7 = m67(var7, 608908219);
         int var10000 = 1915660118 ^ var7;
      }

      @Override
      public void close() {
         int var3 = 1441375070;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != -1353901326) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != -623286991) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 2132013210
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != -1353901326
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 1608582742
            );

            throw new RuntimeException();
         }
      }

      @Override
      public void flush() {
         int var3 = 911996654;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != -1293961359) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != -1293961359) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 1790082609
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != -1069219222
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var3) != 2023229077
            );

            throw new RuntimeException();
         }
      }

      @Override
      public void write(char[] var1) {
         int var8 = 1267709798;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1551743794) {
            var8 = 1850428765;
            C13 var4 = C13.this;
            var4.append(var1);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1918528235) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 278584648) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 155423878
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1918528235
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 577916184
               );

               throw new IOException();
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1551743794) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 447984782);

            throw new IOException("double");
         }
      }

      @Override
      public void write(char[] var1, int var2, int var3) {
         int var12 = 674587821;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1101735273) {
            var12 = 1802531214;
            C13 var8 = C13.this;
            var8.append(var1, var2, var3);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1535347827) {
               return;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1101735273) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (415896640 ^ var12)) {
               int var10000 = 1362175711 ^ var12;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1178520290 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (257587091 ^ var12)) {
                  var10000 = 1727524500 ^ var12;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1535347827 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (459422765 ^ var12)) {
                     var10000 = 2095141514 ^ var12;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }

      @Override
      public void write(int var1) {
         int var9 = 505877837;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -247944600) {
            var9 = 1271570888;
            C13 var4 = C13.this;
            char var6 = (char)var1;
            var4.append(var6);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1582632514) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1582632514) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 640486166
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -764043631
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 826815899
               );

               throw new RuntimeException();
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -247944600) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 333727961);

            throw new RuntimeException("double");
         }
      }

      @Override
      public void write(String var1) {
         int var8 = 848040142;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1805613455) {
            var8 = 1061390887;
            C13 var4 = C13.this;
            var4.append(var1);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -98807495) {
               return;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1805613455) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1599218282 ^ var8)) {
               int var10000 = 1060584624 ^ var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -98807495 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1684797922 ^ var8)) {
                  var10000 = 1606266093 ^ var8;
                  throw new IOException();
               }
            }
         }
      }

      @Override
      public void write(String var1, int var2, int var3) {
         int var12 = 1041373366;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -258947663) {
            var12 = 774988283;
            C13 var8 = C13.this;
            var8.append(var1, var2, var3);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1904938969) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1904938969) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 2552295);

               throw new IOException("double");
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 805097715) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 593692322
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -258947663
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 599150723
            );

            throw new IOException();
         }
      }

      static {
         f65[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
         f65[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
         f65[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
         f65[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
         f65[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
         f65[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
         f65[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
         f65[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
         f65[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
         f65[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
         f65[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
         f65[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
         f65[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
         f65[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
         f65[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
         f65[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
         f65[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
         f65[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
         f65[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         int var3 = new Random(7681064942340357045L).nextInt();
         f62 = 685717510 ^ var3;
      }

      public static String tudpjoglnd(byte[] var0, int var1) {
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
            byte[] var27 = f64;
            int var35 = f64.length;
            int var32 = var7 % var35;
            byte var28 = var27[var32];
            byte var23 = (byte)(var21 ^ var28);
            var0[var7] = var23;
            var7++;
         }
      }

      private static byte[] m66() {
         return new byte[]{
            98,
            79,
            38,
            116,
            126,
            51,
            56,
            98,
            120,
            11,
            36,
            123,
            109,
            85,
            111,
            97,
            29,
            112,
            36,
            72,
            74,
            1,
            107,
            82,
            34,
            2,
            104,
            43,
            89,
            119,
            42,
            81,
            122,
            53,
            65,
            100,
            80,
            10
         };
      }

      private static int m67(int var0, int var1) {
         return var1 ^ var0;
      }
   }
}
