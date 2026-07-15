package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Random;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C461 implements ListIterator<String>, Cloneable {
   private static final C461 f2969;
   private static final C461 f2970;
   private char[] f2971;
   private String[] f2972;
   private int f2973;
   private C275 f2974;
   private C275 f2975;
   private C275 f2976;
   private C275 f2977;
   private boolean f2978;
   private boolean f2979;
   private static int f2980;
   private transient int f2981;
   private static String[] f2982 = new String[17];

   private static C461 m3110() {
      return (C461)f2969.clone();
   }

   public static C461 getCSVInstance() {
      return m3110();
   }

   public static C461 getCSVInstance(String var0) {
      int var9 = 444460847;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -739280520) {
         var9 = 562850044;
         C461 var3 = m3110();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 207833057) {
            var9 = 1995640449;
            var3.reset(var0);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1214745589) {
               return var3;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 2053691520) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (746945364 ^ var9)) {
            int var10000 = 844380842 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 207833057 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (2018767407 ^ var9)) {
               var10000 = 754399029 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1214745589 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1577204470 ^ var9)) {
                  var10000 = 23198150 ^ var9;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -739280520 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (575765360 ^ var9)) {
                     var10000 = 472874887 ^ var9;
                     throw new IOException();
                  }
               }
            }
         }
      }
   }

   public static C461 getCSVInstance(char[] var0) {
      int var9 = 98129373;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 785034984) {
         var9 = 899109502;
         C461 var3 = m3110();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1397058575) {
            var9 = 683494545;
            var3.reset(var0);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1172989065) {
               return var3;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1397058575) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (82412490 ^ var9)) {
            int var10000 = 1558603996 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1172989065 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1487811653 ^ var9)) {
               var10000 = 108416753 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1985594483 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1832072069 ^ var9)) {
                  var10000 = 557105191 ^ var9;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 785034984 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (927795254 ^ var9)) {
                     var10000 = 185128368 ^ var9;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      }
   }

   private static C461 m3111() {
      return (C461)f2970.clone();
   }

   public static C461 getTSVInstance() {
      return m3111();
   }

   public static C461 getTSVInstance(String var0) {
      int var9 = 1949282378;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1585610157) {
         var9 = 1752109428;
         C461 var3 = m3111();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1131973539) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1131973539) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1573165670);

            throw new IllegalAccessException("double");
         }

         var9 = 2109942707;
         var3.reset(var0);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -300327525) {
            return var3;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 770542778) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (27496046 ^ var9)) {
            int var10000 = 2108538580 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1585610157 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (463766682 ^ var9)) {
               var10000 = 1276285122 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -300327525 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (138806809 ^ var9)) {
                  var10000 = 770965807 ^ var9;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public static C461 getTSVInstance(char[] var0) {
      int var9 = 1419338113;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1530196982) {
         var9 = 880401077;
         C461 var3 = m3111();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1546725975) {
            var9 = 1334580256;
            var3.reset(var0);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 2086707458) {
               return var3;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 2086707458) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1693875600 ^ var9)) {
            int var10000 = 1419791877 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1354463818 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (956236811 ^ var9)) {
               var10000 = 311554058 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1530196982 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1525445259 ^ var9)) {
                  var10000 = 676961236 ^ var9;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1546725975 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1647186356 ^ var9)) {
                     var10000 = 744844942 ^ var9;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   public C461() {
      int var22 = 1878993261;
      super();
      m3126(var22, 770938914);
      this.f2981 = 816106785 ^ f2980;
      C275 var10 = C436.INSTANCE.splitMatcher();
      this.f2974 = var10;
      C275 var12 = C436.INSTANCE.noneMatcher();
      this.f2975 = var12;
      C275 var14 = C436.INSTANCE.noneMatcher();
      this.f2976 = var14;
      C275 var16 = C436.INSTANCE.noneMatcher();
      this.f2977 = var16;
      this.f2978 = false;
      this.f2979 = true;
      this.f2971 = null;
   }

   public C461(String var1) {
      int var27 = 1068017858;
      super();
      m3126(var27, 1099068734);
      var27 = 2116738556;
      this.f2981 = 816106785 ^ f2980;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27)) {
            case 74674226:
               var27 = 1235733093;
            case 1688118918:
               var27 = 1244903491 ^ var27;
               C275 var13 = C436.INSTANCE.splitMatcher();
               this.f2974 = var13;
               var27 = 1041853856 ^ var27;
               C275 var15 = C436.INSTANCE.noneMatcher();
               this.f2975 = var15;
               var27 = 2138380087 ^ var27;
               C275 var17 = C436.INSTANCE.noneMatcher();
               this.f2976 = var17;
               var27 = 1001706873 ^ var27;
               C275 var19 = C436.INSTANCE.noneMatcher();
               this.f2977 = var19;
               var27 = 1599298367 ^ var27;
               this.f2978 = false;
               var27 = 251494747 ^ var27;
               this.f2979 = true;
               var27 = 572101849 ^ var27;
               if (var1 != null) {
                  var27 = 1934662589 ^ var27;
                  char[] var23 = var1.toCharArray();
                  this.f2971 = var23;
                  int var10000 = 93905984 ^ var27;
               } else {
                  var27 = m3126(var27, 326143414);
                  this.f2971 = null;
                  int var38 = 1706619467 ^ var27;
               }

               return;
            case 794742959:
            default:
               throw new IllegalAccessException();
            case 1919835183:
         }
      }
   }

   public C461(String var1, char var2) {
      this(var1);
      int var10 = 1309687046;
      this.f2981 = 816106785 ^ f2980;
      var10 = m3126(var10, 1734484333);
      var10 = 1169904536 ^ var10;
      this.setDelimiterChar(var2);
      int var10000 = 1301856173 ^ var10;
   }

   public C461(String var1, String var2) {
      this(var1);
      int var10 = 542179132;
      this.f2981 = 816106785 ^ f2980;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
            case 245157588:
               var10 = 56135002;
            case 259951998:
               var10 = 2101544089 ^ var10;
               this.setDelimiterString(var2);
               int var10000 = 661324631 ^ var10;
               return;
            case 519049349:
            default:
               throw new RuntimeException();
            case 1227318888:
         }
      }
   }

   public C461(String var1, C275 var2) {
      this(var1);
      int var10 = 1673374384;
      this.f2981 = 816106785 ^ f2980;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
            case 20912392:
               var10 = 1720196058;
            case 1778894557:
               var10 = 2082848320 ^ var10;
               this.setDelimiterMatcher(var2);
               int var10000 = 607633139 ^ var10;
               return;
            case 818688546:
            default:
               throw new IOException();
            case 878528370:
         }
      }
   }

   public C461(String var1, char var2, char var3) {
      int var12 = 460581548;
      this(var1, var2);

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12)) {
            case 87068126:
            case 1184482169:
               this.f2981 = 816106785 ^ f2980;
               this.setQuoteChar(var3);
               return;
            case 175598032:
               break;
            case 1141026253:
            default:
               throw new RuntimeException();
         }
      }
   }

   public C461(String var1, C275 var2, C275 var3) {
      int var12 = 1245582363;
      this(var1, var2);

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12)) {
            case 12172633:
            case 265817290:
               var12 = 773765977;
               this.f2981 = 816106785 ^ f2980;

               label21:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12)) {
                     case 64126427:
                        break;
                     case 157000930:
                        var12 = 893012099;
                     case 831558658:
                        break label21;
                     case 2077276633:
                     default:
                        throw new RuntimeException();
                  }
               }

               var12 = 638349019 ^ var12;
               this.setQuoteMatcher(var3);
               int var10000 = 1843260381 ^ var12;
               return;
            case 209285208:
            default:
               throw new RuntimeException();
            case 696821643:
         }
      }
   }

   public C461(char[] var1) {
      int var28 = 37546419;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28)) {
            case 35199275:
            case 1307302862:
               this.f2981 = 816106785 ^ f2980;
               C275 var13 = C436.INSTANCE.splitMatcher();
               this.f2974 = var13;
               C275 var15 = C436.INSTANCE.noneMatcher();
               this.f2975 = var15;
               C275 var17 = C436.INSTANCE.noneMatcher();
               this.f2976 = var17;
               C275 var19 = C436.INSTANCE.noneMatcher();
               this.f2977 = var19;
               this.f2978 = false;
               this.f2979 = true;
               if (var1 == null) {
                  this.f2971 = null;
               } else {
                  char[] var25 = (char[])var1.clone();
                  this.f2971 = var25;
               }

               return;
            case 1751438534:
            default:
               throw new IOException();
            case 1754875416:
         }
      }
   }

   public C461(char[] var1, char var2) {
      int var10 = 1459494737;
      this(var1);

      label24:
      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
            case 143395410:
            case 629791936:
               var10 = 1580285436;
               this.f2981 = 816106785 ^ f2980;

               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                     case 109000233:
                        var10 = 402651832;
                     case 157458380:
                        break label24;
                     case 2039468862:
                     default:
                        throw new IllegalAccessException();
                     case 2105108401:
                  }
               }
            case 152882343:
               break;
            case 1565580563:
            default:
               throw new IllegalAccessException();
         }
      }

      var10 = 989414187 ^ var10;
      this.setDelimiterChar(var2);
      int var10000 = 1502804611 ^ var10;
   }

   public C461(char[] var1, String var2) {
      int var10 = 565963401;
      this(var1);
      m3126(var10, 702756714);
      this.f2981 = 816106785 ^ f2980;
      this.setDelimiterString(var2);
   }

   public C461(char[] var1, C275 var2) {
      int var10 = 394442519;
      this(var1);

      label24:
      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
            case 196908785:
            default:
               throw new IllegalAccessException();
            case 227366206:
            case 1085865472:
               var10 = 1002354357;
               this.f2981 = 816106785 ^ f2980;

               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                     case 63027776:
                        var10 = 887213468;
                        break label24;
                     case 1530382776:
                     default:
                        throw new IllegalAccessException();
                     case 1576528997:
                        break label24;
                     case 1718372681:
                  }
               }
            case 2129617553:
         }
      }

      var10 = 954311206 ^ var10;
      this.setDelimiterMatcher(var2);
      int var10000 = 1364358937 ^ var10;
   }

   public C461(char[] var1, char var2, char var3) {
      this(var1, var2);
      this.f2981 = 816106785 ^ f2980;
      this.setQuoteChar(var3);
   }

   public C461(char[] var1, C275 var2, C275 var3) {
      int var12 = 195833433;
      this(var1, var2);
      m3126(var12, 312883027);
      this.f2981 = 816106785 ^ f2980;
      this.setQuoteMatcher(var3);
   }

   public int size() {
      int var7 = 757117660;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1761973985) {
         var7 = 1370439866;
         this.m3112();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1921382958) {
            return this.f2972.length;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 722798866) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (2134227419 ^ var7)) {
            int var10000 = 1656561886 ^ var7;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1761973985 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1099237590 ^ var7)) {
               var10000 = 268247918 ^ var7;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1921382958 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1581978901 ^ var7)) {
                  var10000 = 1074563268 ^ var7;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public String nextToken() {
      int var13 = 1094160384;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 163348482) {
         var13 = 1449933477;
         if (!this.hasNext()) {
            m3126(var13, 1206268051);
            return null;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1285434070) {
            String[] var6 = this.f2972;
            int var8 = this.f2973;
            byte var10 = 1;
            int var9 = var8 + var10;
            this.f2973 = var9;
            return var6[var8];
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 163348482) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (490309702 ^ var13)) {
            int var10000 = 836150494 ^ var13;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1285434070 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1977555485 ^ var13)) {
               var10000 = 67465047 ^ var13;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1940893264 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (82771281 ^ var13)) {
                  var10000 = 1388230486 ^ var13;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public String previousToken() {
      int var13 = 180804261;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1446434088) {
         var13 = 717941362;
         if (!this.hasPrevious()) {
            m3126(var13, 2069154616);
            return null;
         } else if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1448563601) {
            String[] var6 = this.f2972;
            int var9 = this.f2973;
            byte var3 = 1;
            int var10 = var9 - var3;
            this.f2973 = var10;
            return var6[var10];
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1448563601) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 809254048);

            throw new RuntimeException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 390346865) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1570565359
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1446434088
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1881991673
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1930360238
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1235242721
         );

         throw new IllegalAccessException();
      }
   }

   public String[] getTokenArray() {
      int var8 = 1800585986;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1519786003) {
         var8 = 1392086226;
         this.m3112();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1748212078) {
            return (String[])this.f2972.clone();
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1748212078) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1151015242 ^ var8)) {
            int var10000 = 1832493464 ^ var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1519786003 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (787229856 ^ var8)) {
               var10000 = 1875102057 ^ var8;
               throw new RuntimeException();
            }
         }
      }
   }

   public List<String> getTokenList() {
      int var14 = 1972828549;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1397240789) {
         var14 = 1964696951;
         this.m3112();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1462293573) {
            var14 = 1181002894;
            int var11 = this.f2972.length;
            ArrayList var4 = new ArrayList(var11);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 858088562) {
               var14 = 2146502600;
               String[] var9 = this.f2972;
               Collections.addAll(var4, var9);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -7848381) {
                  return var4;
               } else {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -7848381) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 244915698);

                  throw new RuntimeException("double");
               }
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 858088562) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1009239795
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -2019657142
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1720583831
               );

               throw new IllegalAccessException();
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1462293573) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1581223121);

            throw new IllegalAccessException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1397240789) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 737180565);

         throw new IOException("double");
      }
   }

   public C461 reset() {
      int var8 = 1795045398;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1475461299) {
         var8 = 1144529616;
         byte var2 = 0;
         this.f2973 = var2;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 566302338) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 566302338) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1640541196);

            throw new RuntimeException("double");
         }

         var8 = 1264237989;
         this.f2972 = null;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1523969322) {
            return this;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -179629624) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (835141884 ^ var8)) {
            int var10000 = 1566056613 ^ var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1475461299 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (158805137 ^ var8)) {
               var10000 = 1847778295 ^ var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1523969322 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (427340865 ^ var8)) {
                  var10000 = 575173713 ^ var8;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public C461 reset(String var1) {
      int var13 = 198372747;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1586981976) {
         var13 = 2118853159;
         this.reset();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -229043909) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -452573685) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 14516660
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -229043909
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 179367586
            );

            throw new RuntimeException("double");
         }

         var13 = 1494683757;
         if (var1 == null) {
            var13 = 1318613093;
            this.f2971 = null;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1958970154) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1958970154) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1680564534);

               throw new IOException("double");
            }

            return this;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -927431830) {
            var13 = 1698730331;
            char[] var9 = var1.toCharArray();
            this.f2971 = var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 704940763) {
               label106:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
                     case 70089952:
                        var13 = 1949260048;
                     case 1898756591:
                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13) != 18598048) {
                              throw null;
                           }

                           throw new RuntimeException();
                        } catch (RuntimeException var14) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var13)) {
                              case -1585788797:
                                 var13 = m3126(var13, 1801251696);
                                 break;
                              case 297925531:
                                 var13 ^= 2102103315;
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -73559296) {
                           int var21 = 1674803873 ^ var13;
                           return this;
                        }
                        break label106;
                     case 574925968:
                     default:
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 297925531) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 659222241);

                        throw new IllegalAccessException("double");
                     case 1425822117:
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1586981976) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (497610621 ^ var13)) {
            int var10000 = 63400047 ^ var13;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -73559296 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (820994694 ^ var13)) {
               var10000 = 1988097463 ^ var13;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1585788797 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (222592638 ^ var13)) {
                  var10000 = 1696175235 ^ var13;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 704940763 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1789625057 ^ var13)) {
                     var10000 = 641702027 ^ var13;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -927431830 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (575947915 ^ var13)) {
                        var10000 = 2005949194 ^ var13;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }
   }

   public C461 reset(char[] var1) {
      int var14 = 585096681;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 385806153) {
         var14 = 160922353;
         this.reset();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1287378824) {
            var14 = 1802459686;
            if (var1 != null) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1534775603) {
                  var14 = 1760553783;
                  char[] var10 = (char[])var1.clone();
                  this.f2971 = var10;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1199528379) {
                     var14 = m3126(var14, 501901869);

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14) != 45801255) {
                           throw null;
                        }

                        throw new IOException();
                     } catch (IOException var15) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var14)) {
                           case -1473509165:
                              var14 = 2008369587 ^ var14;
                              break;
                           case 1107908210:
                              var14 = 1257366119 ^ var14;
                              break;
                           default:
                              throw new IllegalAccessException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 361121096) {
                        label99:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14)) {
                              case 42319534:
                                 int var24 = 1486432973 ^ var14;
                                 return this;
                              case 117496965:
                              default:
                                 break label99;
                              case 1096342851:
                                 return this;
                              case 1551021234:
                           }
                        }
                     }
                  }
               }
            } else {
               label108:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14)) {
                     case 2610630:
                        var14 = 569553533;
                     case 455753911:
                        break label108;
                     case 1405115465:
                     default:
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1473509165) {
                           }
                        } while (
                           mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 126448956
                              || mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1107908210
                              || mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 614732995
                        );

                        throw new IOException("double");
                     case 1714600992:
                  }
               }

               this.f2971 = null;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 261460969) {
                  int var10000 = 2077970457 ^ var14;
                  return this;
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 361121096) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (748941086 ^ var14)) {
            int var17 = 49514123 ^ var14;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -783346910 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1350331036 ^ var14)) {
               var17 = 1511218563 ^ var14;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 261460969 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1219725804 ^ var14)) {
                  var17 = 1845598960 ^ var14;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1534775603 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (111979234 ^ var14)) {
                     var17 = 2061305828 ^ var14;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1287378824 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1777676506 ^ var14)) {
                        var17 = 920950362 ^ var14;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 385806153 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (318099214 ^ var14)) {
                           var17 = 2107757583 ^ var14;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1199528379 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (9440418 ^ var14)) {
                              var17 = 2129513079 ^ var14;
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

   @Override
   public boolean hasNext() {
      int var10;
      label134: {
         label141: {
            var10 = 1403230684;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1659056414) {
               var10 = 1872757419;
               this.m3112();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 2097157467) {
                  break label141;
               }

               var10 = 1858144180;
               int var4 = this.f2973;
               int var7 = this.f2972.length;
               if (var4 >= var7) {
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                        case 110465069:
                           var10 = 826764105;
                        case 1440193447:
                           byte var21 = (byte)(826764105 ^ var10);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1975821751) {
                              int var18 = 1925799985 ^ var10;
                              return (boolean)var21;
                           }
                           break label141;
                        case 1500073047:
                        default:
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 2058939458) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1198593569);

                           throw new RuntimeException("double");
                        case 1798844310:
                     }
                  }
               }

               label120:
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1980251555) {
                  var10 = 166042348;
                  byte var5 = 1;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1328338784) {
                     break label134;
                  }

                  label130:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                        case 53269964:
                           var10 = 1692556244;
                        case 200877249:
                           break label130;
                        case 1981411056:
                        default:
                           break label120;
                        case 2037738412:
                     }
                  }

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10) != 58127624) {
                        throw null;
                     }

                     throw new IllegalAccessException();
                  } catch (IllegalAccessException var11) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var10)) {
                        case 655548067:
                           var10 ^= 823104789;
                           break;
                        case 2058939458:
                           var10 ^= 448451401;
                           break;
                        default:
                           throw new IOException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1351715318) {
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                           case 108828024:
                              int var15 = 375637433 ^ var10;
                              return (boolean)var5;
                           case 136173699:
                              return (boolean)var5;
                           case 1223657255:
                           default:
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 477125570) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != (90404356 ^ var10));

                              int var14 = 884502221 ^ var10;
                              throw new RuntimeException("double");
                           case 1384957048:
                        }
                     }
                  }
                  break label134;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1659056414) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1650591178 ^ var10)) {
                  int var10000 = 1017365351 ^ var10;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 655548067 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1390680958 ^ var10)) {
                     var10000 = 830481507 ^ var10;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1980251555 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1233978687 ^ var10)) {
                        var10000 = 7036208 ^ var10;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1975821751) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1917681884 ^ var10)) {
               int var19 = 277535500 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 2097157467 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1346994130 ^ var10)) {
                  var19 = 1917286336 ^ var10;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1328338784) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1927636725 ^ var10)) {
            int var16 = 974626520 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1351715318 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1239854796 ^ var10)) {
               var16 = 1142883511 ^ var10;
               throw new RuntimeException("double");
            }
         }
      }
   }

   public String next() {
      int var13 = 422962333;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -911268632) {
         var13 = 549216921;
         if (!this.hasNext()) {
            NoSuchElementException var7 = new NoSuchElementException();
            throw var7;
         } else if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 98768073) {
            String[] var5 = this.f2972;
            int var8 = this.f2973;
            byte var10 = 1;
            int var9 = var8 + var10;
            this.f2973 = var9;
            return var5[var8];
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1017559647) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1749700948
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 98768073
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 2028755725
            );

            throw new IOException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -911268632) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1592149201);

         throw new IllegalAccessException("double");
      }
   }

   @Override
   public int nextIndex() {
      int var5 = 770578677;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1869662121) {
         return this.f2973;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1869662121) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1472120839
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 120172296
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1751915138
         );

         throw new IOException();
      }
   }

   @Override
   public boolean hasPrevious() {
      int var7 = 348154881;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1509728248) {
         var7 = 1458427701;
         this.m3112();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1217480278) {
            var7 = 1176327837;
            if (this.f2973 > 0) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 820688106) {
                  var7 = 1684413005;
                  byte var18 = 1;
                  label80:
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 590402155) {
                     label91:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var7)) {
                           case 42317459:
                              var7 = 721797888;
                           case 229934286:
                              break label91;
                           case 1024429626:
                           default:
                              break label80;
                           case 1502533673:
                        }
                     }

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var7) != 56296149) {
                           throw null;
                        }

                        throw new IllegalAccessException();
                     } catch (IllegalAccessException var8) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var7)) {
                           case -227272615:
                              var7 = m3126(var7, 456772337);
                              break;
                           case 1479415809:
                              var7 ^= 242387706;
                              break;
                           default:
                              throw new IOException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 733630417) {
                        m3126(var7, 400037075);
                        return (boolean)var18;
                     }
                  }
               }
            } else {
               label110: {
                  label101:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var7)) {
                        case 131633613:
                           var7 = 1813424449;
                           break label101;
                        case 1133997376:
                           break;
                        case 1134548976:
                           break label101;
                        case 2138695510:
                        default:
                           break label110;
                     }
                  }

                  byte var4 = (byte)(1813424449 ^ var7);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1622493707) {
                     int var10000 = 1589245032 ^ var7;
                     return (boolean)var4;
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 733630417) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1688791485 ^ var7)) {
            int var9 = 696122039 ^ var7;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1217480278 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (218534963 ^ var7)) {
               var9 = 1090141794 ^ var7;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1509728248 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1899021579 ^ var7)) {
                  var9 = 416206611 ^ var7;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 820688106 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (987111297 ^ var7)) {
                     var9 = 511516305 ^ var7;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -227272615 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1193005480 ^ var7)) {
                        var9 = 1485229935 ^ var7;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 590402155 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1087990744 ^ var7)) {
                           var9 = 1963059003 ^ var7;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1787106999 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (653614940 ^ var7)) {
                              var9 = 1397679726 ^ var7;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1479415809 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (535676395 ^ var7)) {
                                 var9 = 1609575776 ^ var7;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1622493707 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (418264295 ^ var7)) {
                                    var9 = 689488342 ^ var7;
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

   public String previous() {
      int var13 = 491835145;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -360286136) {
         var13 = 1740369381;
         if (!this.hasPrevious()) {
            m3126(var13, 1169289604);
            NoSuchElementException var8 = new NoSuchElementException();
            throw var8;
         } else if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1038053163) {
            String[] var6 = this.f2972;
            int var9 = this.f2973;
            byte var3 = 1;
            int var10 = var9 - var3;
            this.f2973 = var10;
            return var6[var10];
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 273736457) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 678252674
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -546078437
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 256422145
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1038053163
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1490757365
            );

            throw new IOException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -360286136) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1298390926);

         throw new IllegalAccessException("double");
      }
   }

   @Override
   public int previousIndex() {
      int var7 = 1208650244;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1079267362) {
         int var3 = this.f2973;
         byte var2 = 1;
         return var3 - var2;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1858850551) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1707626776
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1079267362
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1970409378
         );

         throw new IllegalAccessException();
      }
   }

   @Override
   public void remove() {
      int var5 = 975718095;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -784189831) {
         var5 = 569090690;
         String var2 = czzkqawxpt(m3118(), m3117(), var5);
         UnsupportedOperationException var1 = new UnsupportedOperationException(var2);
         throw var1;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 257758225) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 298418102
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -784189831
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 536202974
         );

         throw new IOException();
      }
   }

   public void set(String var1) {
      int var6 = 1907755674;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1917823789) {
         var6 = 2000388208;
         String var3 = czzkqawxpt(m3119(), m3117(), var6);
         UnsupportedOperationException var2 = new UnsupportedOperationException(var3);
         throw var2;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1917823789) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 755318872
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1176763517
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 225622792
         );

         throw new RuntimeException();
      }
   }

   public void add(String var1) {
      int var6 = 446781795;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -720712936) {
         var6 = 557035035;
         String var3 = czzkqawxpt(m3120(), m3117(), var6);
         UnsupportedOperationException var2 = new UnsupportedOperationException(var3);
         throw var2;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -720712936) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1972441337
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 161312985
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 2140171463
         );

         throw new IOException();
      }
   }

   private void m3112() {
      int var34;
      label147: {
         label154: {
            var34 = 2139400907;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -64661925) {
               var34 = 595713162;
               if (this.f2972 != null) {
                  m3126(var34, 1469438143);
                  return;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 470738001) {
                  break label154;
               }

               var34 = 1313138929;
               if (this.f2971 != null) {
                  label123:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34)) {
                        case 128306454:
                           var34 = 317853995;
                           break label123;
                        case 149574176:
                           break;
                        case 426983501:
                        default:
                           break label147;
                        case 1702366445:
                           break label123;
                     }
                  }

                  char[] var15 = this.f2971;
                  byte var3 = (byte)(317853995 ^ var34);
                  int var29 = this.f2971.length;
                  List var5 = this.tokenize(var15, var3, var29);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1752135336) {
                     var34 ^= 1135812414;
                     String[] var24 = new String[(byte)(1363217941 ^ var34)];
                     String[] var18 = var5.toArray(var24);
                     this.f2972 = var18;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1979158358) {
                        int var45 = 626330144 ^ var34;
                        return;
                     }
                  }
                  break label154;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1915176842) {
                  var34 = 1165523382;
                  byte var25 = 0;
                  byte var30 = 0;
                  List var31 = this.tokenize(null, var25, var30);
                  label131:
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 734252466) {
                     var34 = 2087719024;
                     String[] var27 = new String[0];
                     String[] var22 = var31.toArray(var27);
                     this.f2972 = var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -478116989) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -478116989) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1267808352);

                        throw new RuntimeException("double");
                     }

                     var34 = 2050649054;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -774676749) {
                        break label147;
                     }

                     label143:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34)) {
                           case 215042756:
                              var34 = 576892522;
                              break label143;
                           case 333640971:
                              break;
                           case 1028584003:
                           default:
                              break label131;
                           case 1713210475:
                              break label143;
                        }
                     }

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34) != 43979663) {
                           throw null;
                        }

                        throw new IOException();
                     } catch (IOException var35) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var34)) {
                           case 320172881:
                              var34 ^= 509542752;
                              break;
                           case 1344795512:
                              var34 ^= 909726053;
                              break;
                           default:
                              throw new RuntimeException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -504530863) {
                        int var42 = 1210690367 ^ var34;
                        return;
                     }
                     break label147;
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1344795512) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1977033300 ^ var34)) {
                  int var10000 = 942120172 ^ var34;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -64661925 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1400498358 ^ var34)) {
                     var10000 = 1572273991 ^ var34;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 320172881 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (958373959 ^ var34)) {
                        var10000 = 958588198 ^ var34;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1600118357 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (870535884 ^ var34)) {
                           var10000 = 1869327496 ^ var34;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1915176842 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1901629679 ^ var34)) {
                              var10000 = 1235372657 ^ var34;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 734252466 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1245584497 ^ var34)) {
                                 var10000 = 1372686198 ^ var34;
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
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 470738001) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (348393183 ^ var34)) {
               int var46 = 1047214574 ^ var34;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1979158358 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (231453447 ^ var34)) {
                  var46 = 1968027125 ^ var34;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1752135336 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (866390740 ^ var34)) {
                     var46 = 185348234 ^ var34;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -504530863) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1505482327 ^ var34)) {
            int var43 = 389272417 ^ var34;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -774676749 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (390027065 ^ var34)) {
               var43 = 995257693 ^ var34;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   protected List<String> tokenize(char[] var1, int var2, int var3) {
      int var33;
      label205: {
         label230: {
            label217: {
               var33 = 348711200;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1505277696) {
                  var33 = 1670133339;
                  if (var1 == null) {
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33)) {
                           case 14666460:
                           case 1763139612:
                              return Collections.emptyList();
                           case 866361924:
                           default:
                              break label217;
                           case 948623386:
                        }
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 476164827) {
                     break label230;
                  }

                  var33 = 1425305277;
                  if (var3 == 0) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1482459670) {
                        return Collections.emptyList();
                     }
                     break label217;
                  }

                  var33 = 622456486;
                  C13 var13 = new C13();
                  C13 var9 = var13;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 684684593) {
                     break label230;
                  }

                  var33 = 1036822752;
                  ArrayList var14 = new ArrayList();
                  ArrayList var10 = var14;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -295352575) {
                     break label205;
                  }

                  var33 = 1535747614;
                  int var11 = var2;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -598920974) {
                     var33 = 1453453791;

                     label201:
                     while (true) {
                        if (var11 < (1453453791 ^ var33)) {
                           int var44 = 415176863 ^ var33;
                           return var10;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1257271558) {
                           break label230;
                        }

                        var33 ^= 1450211370;
                        if (var11 >= var3) {
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33)) {
                                 case 12874116:
                                    int var43 = 1322213557 ^ var33;
                                    return var10;
                                 case 137532949:
                                    return var10;
                                 case 328444734:
                                 default:
                                    break label201;
                                 case 501971997:
                              }
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 109858728) {
                           break label230;
                        }

                        var33 = 1405971272 ^ var33;
                        var11 = this.m3114(var1, var11, var3, var9, var10);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1729686038) {
                           break label205;
                        }

                        var33 = 1964956924 ^ var33;
                        if (var11 >= var3) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 806482441) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 806482441) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != (40127656 ^ var33));

                              int var39 = 1470829560 ^ var33;
                              throw new RuntimeException("double");
                           }

                           var33 = 869059427 ^ var33;
                           String var28 = czzkqawxpt(m3121(), m3117(), var33);
                           this.m3113(var10, var28);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1367889648) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1367889648) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != (4500987 ^ var33));

                              int var38 = 1672746666 ^ var33;
                              throw new RuntimeException("double");
                           }

                           var33 = 1649024040 ^ var33;

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33) != 127005703) {
                                 throw null;
                              }

                              throw new RuntimeException();
                           } catch (RuntimeException var32) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var33)) {
                                 case -1138276269:
                                    var33 = 1748159617 ^ var33;
                                    break;
                                 case -153734878:
                                    var33 = 1097655215 ^ var33;
                                    break;
                                 default:
                                    throw new IllegalAccessException("Error in hash");
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -38720424) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -38720424) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != (237871025 ^ var33));

                                 int var10000 = 879293975 ^ var33;
                                 throw new IOException("double");
                              }

                              var33 = m3126(var33, 1226298452);
                           }
                        } else {
                           var33 = m3126(var33, 1889783710);
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1505277696) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (331889373 ^ var33)) {
                     int var40 = 594527766 ^ var33;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1138276269 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1769304860 ^ var33)) {
                        var40 = 502270536 ^ var33;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -598920974 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (2010072035 ^ var33)) {
                           var40 = 1986547388 ^ var33;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1482459670) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != (803812823 ^ var33));

            int var53 = 2087506148 ^ var33;
            throw new RuntimeException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 476164827) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1734687768 ^ var33)) {
               int var47 = 1724909856 ^ var33;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1257271558 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (25913348 ^ var33)) {
                  var47 = 1895104746 ^ var33;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1642167551 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (805069555 ^ var33)) {
                     var47 = 996615992 ^ var33;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1895254530 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1858031780 ^ var33)) {
                        var47 = 432196976 ^ var33;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 684684593 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1814096194 ^ var33)) {
                           var47 = 1833302107 ^ var33;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 109858728 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (478883185 ^ var33)) {
                              var47 = 2032655805 ^ var33;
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
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -295352575) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1818170310 ^ var33)) {
            int var45 = 1697579220 ^ var33;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1729686038 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1450714699 ^ var33)) {
               var45 = 1668991493 ^ var33;
               throw new IOException("double");
            }
         }
      }
   }

   private void m3113(List<String> var1, String var2) {
      int var16;
      label116: {
         label129: {
            label123: {
               var16 = 872393964;
               label92:
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1610782879) {
                  label119: {
                     var16 = 113841086;
                     if (var2 != null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 910728688) {
                           break label116;
                        }

                        var16 = 2118069300;
                        if (var2.length() != 0) {
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var16)) {
                                 case 77208475:
                                    var16 = 476334108;
                                    break label119;
                                 case 252726034:
                                    break;
                                 case 1011617068:
                                 default:
                                    break label92;
                                 case 1910166975:
                                    break label119;
                              }
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -235314781) {
                           break label129;
                        }

                        var16 = 634804457;
                     } else {
                        label109:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var16)) {
                              case 106726475:
                                 var16 = 634804457;
                              case 592750851:
                                 break label109;
                              case 776471383:
                                 break;
                              case 1511118630:
                              default:
                                 break label123;
                           }
                        }
                     }

                     if (this.isIgnoreEmptyTokens() != (634804457 ^ var16)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 783468361) {
                           int var25 = 877093481 ^ var16;
                           return;
                        }
                        break label129;
                     }

                     var16 = m3126(var16, 1766118260);
                     if (this.isEmptyTokenAsNull() != (1284672413 ^ var16)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1687444714) {
                           break label129;
                        }

                        var16 ^= 1712951364;
                        var2 = null;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1415110345) {
                           break label116;
                        }

                        var16 ^= 921654213;
                     } else {
                        var16 = m3126(var16, 1358349185);
                     }
                  }

                  var1.add(var2);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -484294432) {
                     int var21 = 1821358627 ^ var16;
                     return;
                  }
                  break label123;
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -2023779845) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (33717244 ^ var16)) {
                     int var10000 = 552585034 ^ var16;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1610782879 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (12883966 ^ var16)) {
                        var10000 = 554043129 ^ var16;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -484294432) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != (1146715832 ^ var16));

            int var20 = 1266356389 ^ var16;
            throw new RuntimeException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -235314781) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (605758112 ^ var16)) {
               int var22 = 1714411318 ^ var16;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 1687444714 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1402919857 ^ var16)) {
                  var22 = 1650236195 ^ var16;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 783468361 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1435222152 ^ var16)) {
                     var22 = 447112314 ^ var16;
                     throw new IOException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 910728688) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (2135137936 ^ var16)) {
            int var18 = 1344085213 ^ var16;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 1415110345 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (227175333 ^ var16)) {
               var18 = 1904310428 ^ var16;
               throw new RuntimeException();
            }
         }
      }
   }

   private int m3114(char[] var1, int var2, int var3, C13 var4, List<String> var5) {
      int var97;
      label349: {
         label383: {
            label384: {
               label360: {
                  var97 = 144198511;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == 1153588088) {
                     var97 = 809343355;

                     while (true) {
                        if (var2 < var3) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -2115187751) {
                              break label383;
                           }

                           var97 = 661712629 ^ var97;
                           C275 var17 = this.getIgnoredMatcher();
                           int var18 = var17.isMatch(var1, var2, var2, var3);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -1167344528) {
                              break;
                           }

                           var97 = 1537080439 ^ var97;
                           C275 var49 = this.getTrimmerMatcher();
                           int var50 = var49.isMatch(var1, var2, var2, var3);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 1719951306) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 1719951306) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != (1080403525 ^ var97));

                              int var111 = 1428518165 ^ var97;
                              throw new IOException("double");
                           }

                           var97 = 661522004 ^ var97;
                           int var14 = Math.max(var18, var50);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 1576299883) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 1576299883) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != (449049694 ^ var97));

                              int var110 = 365544749 ^ var97;
                              throw new IllegalAccessException("double");
                           }

                           var97 = 63262932 ^ var97;
                           if (var14 != (1752948089 ^ var97)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 1138682827) {
                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 1611764576) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (937518380 ^ var97)) {
                                       int var108 = 445642169 ^ var97;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == 1138682827
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (1268566428 ^ var97)) {
                                          var108 = 1627928062 ^ var97;
                                          throw new IOException("double");
                                       }
                                    }
                                 }
                              }

                              var97 = 458866268 ^ var97;
                              C275 var22 = this.getDelimiterMatcher();
                              if (var22.isMatch(var1, var2, var2, var3) <= (1931633445 ^ var97)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -1726801621) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -1726801621) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != (1766721078 ^ var97));

                                    int var107 = 617444044 ^ var97;
                                    throw new IOException("double");
                                 }

                                 var97 = 1846218142 ^ var97;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -380930600) {
                                    break;
                                 }

                                 var97 = 1832213039 ^ var97;
                                 C275 var25 = this.getQuoteMatcher();
                                 if (var25.isMatch(var1, var2, var2, var3) <= (1880896660 ^ var97)) {
                                    label307:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var97)) {
                                          case 154588610:
                                             var97 ^= 921471840;
                                             break label307;
                                          case 802586899:
                                          default:
                                             break label349;
                                          case 1782265924:
                                             break label307;
                                          case 1947040425:
                                       }
                                    }

                                    var2 += var14;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 931528610) {
                                       break label383;
                                    }

                                    var97 ^= 1251680399;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 1667038168) {
                                       break label383;
                                    }

                                    label300:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var97)) {
                                          case 135301269:
                                             var97 ^= 2004872779;
                                             break label300;
                                          case 233139680:
                                             break;
                                          case 478065439:
                                          default:
                                             break label384;
                                          case 2138192687:
                                             break label300;
                                       }
                                    }

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var97) != 242737241) {
                                          throw null;
                                       }

                                       throw new RuntimeException();
                                    } catch (RuntimeException var96) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var97)) {
                                          case -660371069:
                                             var97 ^= 170604481;
                                             break;
                                          case 1440441146:
                                             var97 ^= 998517398;
                                             break;
                                          default:
                                             throw new IllegalAccessException("Error in hash");
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -1980090485) {
                                          break label349;
                                       }

                                       var97 ^= 1090707338;
                                       continue;
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -2132695901) {
                                    break label360;
                                 }

                                 var97 = 1499492059 ^ var97;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 1273156217) {
                                    break;
                                 }

                                 var97 = 1554060248 ^ var97;

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var97) != 73190217) {
                                       throw null;
                                    }

                                    throw new RuntimeException();
                                 } catch (RuntimeException var95) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var97)) {
                                       case -1360376645:
                                          var97 = 2135352689 ^ var97;
                                          break;
                                       case 600981952:
                                          var97 = 249685214 ^ var97;
                                          break;
                                       default:
                                          throw new IOException("Error in hash");
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 1423796016) {
                                    break label383;
                                 }

                                 var97 = m3126(var97, 470830178);
                              } else {
                                 var97 = 1705608097 ^ var97;
                              }
                           } else {
                              var97 = 2129673725 ^ var97;
                           }
                        } else {
                           label341:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var97)) {
                                 case 225929571:
                                    var97 ^= 649492991;
                                    break label341;
                                 case 565413357:
                                    break;
                                 case 939781157:
                                    break label341;
                                 case 1045722393:
                                 default:
                                    break label360;
                              }
                           }
                        }

                        if (var2 < var3) {
                           var97 ^= 1664282945;
                           C275 var31 = this.getDelimiterMatcher();
                           int var91 = var31.isMatch(var1, var2, var2, var3);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == -1379365333) {
                              var97 ^= 1973891687;
                              if (var91 <= (1975202 ^ var97)) {
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var97)) {
                                       case 1851769:
                                          var97 ^= 1794259698;
                                       case 1517296948:
                                          C275 var35 = this.getQuoteMatcher();
                                          int var15 = var35.isMatch(var1, var2, var2, var3);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == 1465961091) {
                                             var97 ^= 54018695;
                                             if (var15 <= (1775524823 ^ var97)) {
                                                var97 = m3126(var97, 1708550587);
                                                byte var12 = (byte)(201470572 ^ var97);
                                                byte var13 = (byte)(201470572 ^ var97);
                                                return this.m3115(var1, var2, var3, var4, var5, var12, var13);
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == 1319296699) {
                                                int var134 = 451374461 ^ var97;
                                                int var69 = var2 + var15;
                                                return this.m3115(var1, var69, var3, var4, var5, var2, var15);
                                             }
                                             break label383;
                                          }
                                          break label384;
                                       case 853499442:
                                       default:
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -660371069) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != (2059486959 ^ var97));

                                          int var125 = 441534988 ^ var97;
                                          throw new IllegalAccessException("double");
                                       case 1742159973:
                                    }
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == 15801616) {
                                 var97 = 1984399689 ^ var97;
                                 String var70 = czzkqawxpt(m3123(), m3117(), var97);
                                 this.m3113(var5, var70);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == -1295165605) {
                                    int var124 = 630554689 ^ var97;
                                    return var2 + var91;
                                 }

                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -1295165605) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != (1811134502 ^ var97));

                                 int var123 = 1501340223 ^ var97;
                                 throw new RuntimeException("double");
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -1851201325) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (1406708107 ^ var97)) {
                                 int var119 = 1730847386 ^ var97;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == 15801616 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (792242027 ^ var97)) {
                                    var119 = 2054844251 ^ var97;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == -1379365333
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (2113381706 ^ var97)) {
                                       var119 = 813703697 ^ var97;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == -1360376645
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (872260122 ^ var97)) {
                                          var119 = 945903778 ^ var97;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -1268841440) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -1268841440) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != (78299538 ^ var97));

                           int var118 = 1594027268 ^ var97;
                           throw new RuntimeException("double");
                        }

                        var97 = 384555989 ^ var97;
                        String var71 = czzkqawxpt(m3122(), m3117(), var97);
                        this.m3113(var5, var71);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == 50453128) {
                           var97 = 1918182987 ^ var97;
                           return (byte)(-1916083483 ^ var97);
                        }
                        break;
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -1167344528) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (1774432833 ^ var97)) {
                        int var113 = 1422384438 ^ var97;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == -380930600 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (2063605213 ^ var97)) {
                           var113 = 1675484909 ^ var97;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == 50453128 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (1165191915 ^ var97)) {
                              var113 = 650896783 ^ var97;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == 1153588088 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (1837912791 ^ var97)) {
                                 var113 = 694418664 ^ var97;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == 1273156217 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (144852337 ^ var97)) {
                                    var113 = 1338836717 ^ var97;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -2132695901) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != (1026194739 ^ var97));

               int var112 = 733511688 ^ var97;
               throw new RuntimeException("double");
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 1465961091) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != (696966828 ^ var97));

            int var126 = 161378844 ^ var97;
            throw new RuntimeException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -2115187751) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (895770499 ^ var97)) {
               int var127 = 758305132 ^ var97;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == 1423796016 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (2093202473 ^ var97)) {
                  var127 = 1690297492 ^ var97;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == 1319296699 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (745635569 ^ var97)) {
                     var127 = 1272728091 ^ var97;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == 931528610 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (1047720231 ^ var97)) {
                        var127 = 2049943066 ^ var97;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == -1717979821 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (233058376 ^ var97)) {
                           var127 = 1716145945 ^ var97;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == -1637788334 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (1873445146 ^ var97)) {
                              var127 = 998740420 ^ var97;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == 1667038168 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (561332490 ^ var97)) {
                                 var127 = 2038869828 ^ var97;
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
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 600981952) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (1507214176 ^ var97)) {
            int var10000 = 1928039900 ^ var97;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == -1980090485 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (658366213 ^ var97)) {
               var10000 = 614512751 ^ var97;
               throw new RuntimeException("double");
            }
         }
      }
   }

   private int m3115(char[] var1, int var2, int var3, C13 var4, List<String> var5, int var6, int var7) {
      int var148;
      label755: {
         label754: {
            label753: {
               label752: {
                  label751: {
                     label830: {
                        label748: {
                           label747: {
                              label746: {
                                 label745: {
                                    label744: {
                                       label743: {
                                          var148 = 375708426;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == -1289299888) {
                                             var148 = 1671818475;
                                             var4.clear();
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 489645915) {
                                                break label743;
                                             }

                                             var148 = 985978706;
                                             int var14 = var2;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -702104943) {
                                                break label744;
                                             }

                                             var148 = 328553546;
                                             byte var72;
                                             if (var7 > 0) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -1666538928) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -1666538928) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 1396684894);

                                                   throw new RuntimeException("double");
                                                }

                                                var148 = 1524246268;
                                                var72 = 1;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -690931742) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -690931742) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 456807758);

                                                   throw new IllegalAccessException("double");
                                                }

                                                var148 = m3126(var148, 322876773);

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var148) != 254448668) {
                                                      throw null;
                                                   }

                                                   throw new IllegalAccessException();
                                                } catch (IllegalAccessException var128) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var148)) {
                                                      case -1311178893:
                                                         var148 = 659521372 ^ var148;
                                                         break;
                                                      case 1327799498:
                                                         var148 = m3126(var148, 412152619);
                                                         break;
                                                      default:
                                                         throw new IllegalAccessException("Error in hash");
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -1952250478) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -1952250478) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != (1630562689 ^ var148));

                                                      int var10000 = 247789411 ^ var148;
                                                      throw new IllegalAccessException("double");
                                                   }

                                                   var148 = 447873422 ^ var148;
                                                }
                                             } else {
                                                var148 = m3126(var148, 479477750);
                                                var72 = (byte)(251751356 ^ var148);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 2014010848) {
                                                   break label745;
                                                }

                                                var148 = 1153895040 ^ var148;
                                             }

                                             byte var15 = var72;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 1580403170) {
                                                break label746;
                                             }

                                             var148 = 1029240010 ^ var148;
                                             int var16 = (byte)(1990104566 ^ var148);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -1259032653) {
                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -1259032653) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (89502605 ^ var148)) {
                                                      int var203 = 959934012 ^ var148;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == 521206536
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (980353634 ^ var148)) {
                                                         var203 = 1065012317 ^ var148;
                                                         throw new RuntimeException("double");
                                                      }
                                                   }
                                                }
                                             }

                                             var148 = 2009591108 ^ var148;

                                             label740:
                                             while (true) {
                                                if (var14 >= var3) {
                                                   var148 = m3126(var148, 1302288823);
                                                   byte var11 = (byte)(1288052997 ^ var148);
                                                   String var92 = var4.substring(var11, var16);
                                                   this.m3113(var5, var92);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == 1714489386) {
                                                      var148 = 256692365 ^ var148;
                                                      return (byte)(-1133179273 ^ var148);
                                                   }
                                                   break label744;
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 181126544) {
                                                   break label747;
                                                }

                                                var148 ^= 167697235;
                                                if (var15 != (145204193 ^ var148)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 1161633544) {
                                                      break label747;
                                                   }

                                                   var148 = 437133439 ^ var148;
                                                   if (this.m3116(var1, var14, var3, var6, var7) != (313099166 ^ var148)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -1790173968) {
                                                         break label744;
                                                      }

                                                      var148 ^= 1247374197;
                                                      int var103 = var14 + var7;
                                                      if (this.m3116(var1, var103, var3, var6, var7) != (1492183275 ^ var148)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -947435686) {
                                                            break label744;
                                                         }

                                                         var148 = 293939842 ^ var148;
                                                         var4.append(var1, var14, var7);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 1269699402) {
                                                            while (true) {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 1269699402) {
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (473985583 ^ var148)) {
                                                                  int var159 = 367357524 ^ var148;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == -286536000
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1205593588 ^ var148)) {
                                                                     var159 = 1226159368 ^ var148;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == -498840656
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1222086418 ^ var148)) {
                                                                        var159 = 1638466912 ^ var148;
                                                                        throw new RuntimeException("double");
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }

                                                         var148 = 2079821650 ^ var148;
                                                         byte var105 = (byte)(847400249 ^ var148);
                                                         int var91 = var7 * var105;
                                                         var14 += var91;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -1810732583) {
                                                            break label755;
                                                         }

                                                         var148 = 1791041212 ^ var148;
                                                         var16 = var4.size();
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -1038443462) {
                                                            break;
                                                         }

                                                         var148 = 1142967632 ^ var148;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -484903240) {
                                                            break label747;
                                                         }

                                                         var148 = m3126(var148, 465518717);

                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var148) != 123641699) {
                                                               throw null;
                                                            }

                                                            throw new IOException();
                                                         } catch (IOException var131) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var148)) {
                                                               case 1055061328:
                                                                  var148 = 1617202745 ^ var148;
                                                                  break;
                                                               case 1783627834:
                                                                  var148 = 720556180 ^ var148;
                                                                  break;
                                                               default:
                                                                  throw new IOException("Error in hash");
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 1036420251) {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 1036420251) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != (1153097539 ^ var148));

                                                               int var158 = 1432492364 ^ var148;
                                                               throw new IllegalAccessException("double");
                                                            }

                                                            var148 = 1726064673 ^ var148;
                                                            continue;
                                                         }
                                                      }

                                                      var148 = m3126(var148, 468987185);
                                                      var15 = (byte)(1124386266 ^ var148);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 405155538) {
                                                         break;
                                                      }

                                                      var148 = 1172204651 ^ var148;
                                                      var14 += var7;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 919948680) {
                                                         break label754;
                                                      }

                                                      var148 = 1209504819 ^ var148;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 1986653202) {
                                                         break label830;
                                                      }

                                                      var148 = m3126(var148, 1232547003);

                                                      try {
                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var148) != 121534367) {
                                                            throw null;
                                                         }

                                                         throw new IOException();
                                                      } catch (IOException var132) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var148)) {
                                                            case 1037076936:
                                                               var148 = m3126(var148, 161407610);
                                                               break;
                                                            case 1483823235:
                                                               var148 = 1697306707 ^ var148;
                                                               break;
                                                            default:
                                                               throw new IllegalAccessException("Error in hash");
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 1898420760) {
                                                            break label751;
                                                         }

                                                         var148 = m3126(var148, 259886065);
                                                         continue;
                                                      }
                                                   }

                                                   var148 = 1585298730 ^ var148;
                                                } else {
                                                   var148 = 869350652 ^ var148;
                                                   C275 var29 = this.getDelimiterMatcher();
                                                   int var17 = var29.isMatch(var1, var14, var2, var3);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -608896791) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -608896791) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != (1201103879 ^ var148));

                                                      int var196 = 1847533694 ^ var148;
                                                      throw new IOException("double");
                                                   }

                                                   var148 = 1572413713 ^ var148;
                                                   if (var17 > (1724890636 ^ var148)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == 914223203) {
                                                         var148 ^= 1359149288;
                                                         byte var111 = (byte)(936199908 ^ var148);
                                                         String var100 = var4.substring(var111, var16);
                                                         this.m3113(var5, var100);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == -1100335327) {
                                                            int var195 = 730189714 ^ var148;
                                                            return var14 + var17;
                                                         }
                                                      }
                                                      break;
                                                   }

                                                   var148 = 149265679 ^ var148;
                                                   if (var7 > (1848255235 ^ var148)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 1901139995) {
                                                         break label830;
                                                      }

                                                      var148 = 1003588381 ^ var148;
                                                      if (this.m3116(var1, var14, var3, var6, var7) != (1442555934 ^ var148)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -1344454414) {
                                                            break;
                                                         }

                                                         var148 = 1196373931 ^ var148;
                                                         var15 = (byte)(313827252 ^ var148);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -1784349272) {
                                                            break label748;
                                                         }

                                                         var148 = 1417792454 ^ var148;
                                                         var14 += var7;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 833266586) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 833266586) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != (99208692 ^ var148));

                                                            int var178 = 1645776506 ^ var148;
                                                            throw new IOException("double");
                                                         }

                                                         var148 = 1857195352 ^ var148;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 1144965465) {
                                                            break label753;
                                                         }

                                                         label574:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var148)) {
                                                               case 58451027:
                                                                  break label574;
                                                               case 243735620:
                                                                  var148 ^= 1062096580;
                                                                  break label574;
                                                               case 910036604:
                                                               default:
                                                                  break label754;
                                                               case 1947896830:
                                                            }
                                                         }

                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var148) != 236355990) {
                                                               throw null;
                                                            }

                                                            throw new IOException();
                                                         } catch (IOException var133) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var148)) {
                                                               case -1258212501:
                                                                  var148 ^= 922830550;
                                                                  break;
                                                               case -1102266504:
                                                                  var148 ^= 1449719636;
                                                                  break;
                                                               default:
                                                                  throw new IOException("Error in hash");
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 218826202) {
                                                               break label743;
                                                            }

                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var148)) {
                                                                  case 254339787:
                                                                     var148 ^= 1090000905;
                                                                  case 598782505:
                                                                     continue label740;
                                                                  case 779976396:
                                                                  default:
                                                                     break label753;
                                                                  case 1046328090:
                                                               }
                                                            }
                                                         }
                                                      }

                                                      var148 = 2034916704 ^ var148;
                                                   } else {
                                                      label730:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var148)) {
                                                            case 91344383:
                                                               var148 ^= 1117509245;
                                                            case 1053635503:
                                                               break label730;
                                                            case 1927817912:
                                                               break;
                                                            case 2059467507:
                                                            default:
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 475499586) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != (2088365105 ^ var148));

                                                               int var162 = 1814992012 ^ var148;
                                                               throw new IllegalAccessException("double");
                                                         }
                                                      }
                                                   }

                                                   C275 var36 = this.getIgnoredMatcher();
                                                   int var18 = var36.isMatch(var1, var14, var2, var3);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 1703914481) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 1703914481) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != (1300706345 ^ var148));

                                                      int var172 = 857131621 ^ var148;
                                                      throw new IOException("double");
                                                   }

                                                   var148 = 618318485 ^ var148;
                                                   if (var18 > (141246443 ^ var148)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 1129971544) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 1129971544) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != (98596472 ^ var148));

                                                         int var171 = 1895221077 ^ var148;
                                                         throw new IOException("double");
                                                      }

                                                      var148 = 610996490 ^ var148;
                                                      var14 += var18;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 1610708745) {
                                                         break label752;
                                                      }

                                                      var148 = 1574554210 ^ var148;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -1899027429) {
                                                         break label748;
                                                      }

                                                      var148 = 1916533730 ^ var148;

                                                      try {
                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var148) != 61079176) {
                                                            throw null;
                                                         }

                                                         throw new IOException();
                                                      } catch (IOException var130) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var148)) {
                                                            case 247850090:
                                                               var148 = m3126(var148, 1362544287);
                                                               break;
                                                            case 521206536:
                                                               var148 = m3126(var148, 319579507);
                                                               break;
                                                            default:
                                                               throw new IOException("Error in hash");
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -2022453104) {
                                                            break label747;
                                                         }

                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var148)) {
                                                               case 13507692:
                                                                  var148 ^= 297206432;
                                                                  continue label740;
                                                               case 256638716:
                                                                  break;
                                                               case 1424154310:
                                                               default:
                                                                  break label747;
                                                               case 1783446499:
                                                                  continue label740;
                                                            }
                                                         }
                                                      }
                                                   }

                                                   var148 = 1595222333 ^ var148;
                                                   C275 var40 = this.getTrimmerMatcher();
                                                   int var19 = var40.isMatch(var1, var14, var2, var3);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -1141852494) {
                                                      break label746;
                                                   }

                                                   var148 = 1801881528 ^ var148;
                                                   if (var19 > (1008243054 ^ var148)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -523990159) {
                                                         break;
                                                      }

                                                      var148 = 1584492887 ^ var148;
                                                      var4.append(var1, var14, var19);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 323944907) {
                                                         break label751;
                                                      }

                                                      var148 = 1374268915 ^ var148;
                                                      var14 += var19;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -1677562287) {
                                                         break label743;
                                                      }

                                                      var148 = 902907557 ^ var148;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 847797112) {
                                                         break label752;
                                                      }

                                                      var148 = m3126(var148, 321953980);

                                                      try {
                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var148) != 158149001) {
                                                            throw null;
                                                         }

                                                         throw new IllegalAccessException();
                                                      } catch (IllegalAccessException var129) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var148)) {
                                                            case -1885276269:
                                                               var148 = 1727360328 ^ var148;
                                                               break;
                                                            case -1425187176:
                                                               var148 = 39901289 ^ var148;
                                                               break;
                                                            default:
                                                               throw new IOException("Error in hash");
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -1207198256) {
                                                            break label745;
                                                         }

                                                         var148 = 374868744 ^ var148;
                                                         continue;
                                                      }
                                                   }

                                                   var148 = m3126(var148, 1892462554);
                                                }

                                                int var98 = var14;
                                                var14 += 1288978101 ^ var148;
                                                char var81 = var1[var98];
                                                var4.append(var81);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 1721890210) {
                                                   break label748;
                                                }

                                                var148 = 1860421379 ^ var148;
                                                var16 = var4.size();
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 297782713) {
                                                   break label830;
                                                }

                                                label593:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var148)) {
                                                      case 38556133:
                                                         var148 ^= 228559297;
                                                      case 190157238:
                                                         break label593;
                                                      case 424995033:
                                                      default:
                                                         break label751;
                                                      case 697922281:
                                                   }
                                                }

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var148) != 206992972) {
                                                      throw null;
                                                   }

                                                   throw new IOException();
                                                } catch (IOException var134) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var148)) {
                                                      case -286536000:
                                                         var148 = m3126(var148, 21478962);
                                                         break;
                                                      case 2101576625:
                                                         var148 = 858961820 ^ var148;
                                                         break;
                                                      default:
                                                         throw new RuntimeException("Error in hash");
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -455721136) {
                                                      break label755;
                                                   }

                                                   var148 = m3126(var148, 499367768);
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 1483823235) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (2053767617 ^ var148)) {
                                                int var186 = 80639256 ^ var148;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == 2101576625
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1489232487 ^ var148)) {
                                                   var186 = 184644209 ^ var148;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == -1289299888
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1456601534 ^ var148)) {
                                                      var186 = 731501445 ^ var148;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == 405155538
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (2055558077 ^ var148)) {
                                                         var186 = 993140839 ^ var148;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == -1038443462
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1212628063 ^ var148)) {
                                                            var186 = 1587513687 ^ var148;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == -523990159
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1098700895 ^ var148)) {
                                                               var186 = 1659769249 ^ var148;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == -1344454414
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1596022260 ^ var148)) {
                                                                  var186 = 42836540 ^ var148;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == 914223203
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (78356124 ^ var148)) {
                                                                     var186 = 99633610 ^ var148;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == -1100335327
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1335654067 ^ var148)) {
                                                                        var186 = 2102432512 ^ var148;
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

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -1677562287) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1394918427 ^ var148)) {
                                             int var214 = 1216921421 ^ var148;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == 218826202
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1030234285 ^ var148)) {
                                                var214 = 1888070230 ^ var148;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == 489645915
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1186419470 ^ var148)) {
                                                   var214 = 1425781077 ^ var148;
                                                   throw new RuntimeException("double");
                                                }
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 1714489386) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (2064624927 ^ var148)) {
                                          int var210 = 1628413182 ^ var148;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == -1790173968
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (842241478 ^ var148)) {
                                             var210 = 913202965 ^ var148;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == -702104943
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1918362450 ^ var148)) {
                                                var210 = 673110060 ^ var148;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == -947435686
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1892240452 ^ var148)) {
                                                   var210 = 1985500116 ^ var148;
                                                   throw new IOException("double");
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 247850090) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (2053278353 ^ var148)) {
                                       int var207 = 942958727 ^ var148;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == -1207198256
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (326576148 ^ var148)) {
                                          var207 = 262437560 ^ var148;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == 2014010848
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1449781669 ^ var148)) {
                                             var207 = 297038400 ^ var148;
                                             throw new RuntimeException("double");
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 1580403170) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1656100926 ^ var148)) {
                                    int var205 = 681834484 ^ var148;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == -1141852494
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (380102170 ^ var148)) {
                                       var205 = 2005916464 ^ var148;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -484903240) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (712726568 ^ var148)) {
                                 int var197 = 1806743537 ^ var148;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == 181126544
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1903253825 ^ var148)) {
                                    var197 = 180028503 ^ var148;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == -2022453104
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (167384623 ^ var148)) {
                                       var197 = 2047292242 ^ var148;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == 1055061328
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1799249669 ^ var148)) {
                                          var197 = 1785685860 ^ var148;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == -1425187176
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1785414997 ^ var148)) {
                                             var197 = 818463999 ^ var148;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == 1161633544
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1059906497 ^ var148)) {
                                                var197 = 699581852 ^ var148;
                                                throw new RuntimeException("double");
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -1784349272) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (615850880 ^ var148)) {
                              int var179 = 955894667 ^ var148;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == 1721890210 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1249431847 ^ var148)
                                 )
                               {
                                 var179 = 1524350956 ^ var148;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == -1899027429
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1398232211 ^ var148)) {
                                    var179 = 949090261 ^ var148;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 1986653202) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1589389258 ^ var148)) {
                           int var182 = 1830046673 ^ var148;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == 1037076936 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1692448587 ^ var148)) {
                              var182 = 874694451 ^ var148;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == 1901139995 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1346862489 ^ var148)
                                 )
                               {
                                 var182 = 1448583478 ^ var148;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == 297782713
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (711559426 ^ var148)) {
                                    var182 = 1365483579 ^ var148;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 1898420760) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (513112038 ^ var148)) {
                        int var165 = 929197156 ^ var148;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == 1783627834 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1565808044 ^ var148)) {
                           var165 = 1739597972 ^ var148;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == 323944907 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (693056995 ^ var148)) {
                              var165 = 523804593 ^ var148;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == 1327799498 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (954585800 ^ var148)) {
                                 var165 = 1791631900 ^ var148;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != 847797112) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (765422573 ^ var148)) {
                     int var169 = 926601870 ^ var148;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == 1610708745 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (45922005 ^ var148)) {
                        var169 = 2085074902 ^ var148;
                        throw new IOException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -1258212501) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1806672981 ^ var148)) {
                  int var175 = 964218108 ^ var148;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == -1311178893 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (332375369 ^ var148)) {
                     var175 = 1212119443 ^ var148;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == 1144965465 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1607815798 ^ var148)) {
                        var175 = 430857264 ^ var148;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -1102266504) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1866679016 ^ var148)) {
               int var173 = 1309128411 ^ var148;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == 919948680 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (664561203 ^ var148)) {
                  var173 = 1014597873 ^ var148;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) != -1810732583) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (1943573293 ^ var148)) {
            int var163 = 272642783 ^ var148;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == -455721136 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var148) == (520031342 ^ var148)) {
               var163 = 249327562 ^ var148;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   private boolean m3116(char[] var1, int var2, int var3, int var4, int var5) {
      int var28;
      label190: {
         label185: {
            label178: {
               var28 = 1256249623;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1460062394) {
                  var28 = 25307292;
                  int var10 = 0;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 202458336) {
                     break label178;
                  }

                  var28 = 309890632;

                  label163:
                  while (true) {
                     if (var10 >= var5) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28)) {
                              case 63537619:
                                 var28 ^= 1703277125;
                                 return (boolean)((byte)(2013101068 ^ var28));
                              case 190148406:
                                 return (boolean)((byte)(2013101068 ^ var28));
                              case 814805367:
                              default:
                                 break label185;
                              case 1921039324:
                           }
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1815842240) {
                        break;
                     }

                     var28 ^= 351428291;
                     int var13 = var2 + var10;
                     if (var13 >= var3) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28)) {
                              case 102901000:
                                 var28 ^= 14075258;
                                 return (boolean)((byte)(106698225 ^ var28));
                              case 212379250:
                                 return (boolean)((byte)(106698225 ^ var28));
                              case 1288332117:
                              default:
                                 break label163;
                              case 1837470886:
                           }
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 878085208) {
                        break label190;
                     }

                     var28 ^= 1212282542;
                     int var21 = var2 + var10;
                     char var15 = var1[var21];
                     int var25 = var4 + var10;
                     char var23 = var1[var25];
                     if (var15 != var23) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1985556778) {
                           var28 ^= 1217868756;
                           return (boolean)((byte)(106698225 ^ var28));
                        }
                        break;
                     }

                     var28 ^= 1982072377;
                     var10 += 955195421 ^ var28;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -948371231) {
                        break;
                     }

                     label126:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28)) {
                           case 240088793:
                              var28 ^= 458573002;
                           case 1182026831:
                              break label126;
                           case 1391898516:
                              break;
                           case 1859680208:
                           default:
                              break label178;
                        }
                     }

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28) != 87621860) {
                           throw null;
                        }

                        throw new IOException();
                     } catch (IOException var29) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var28)) {
                           case -37037888:
                              var28 ^= 526742418;
                              break;
                           case 500377265:
                              var28 ^= 593906780;
                              break;
                           default:
                              throw new IllegalAccessException("Error in hash");
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 115426384) {
                           break label185;
                        }

                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28)) {
                              case 13526749:
                                 var28 ^= 312780482;
                                 continue label163;
                              case 474442495:
                                 break;
                              case 755429870:
                                 continue label163;
                              case 899080019:
                              default:
                                 break label190;
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -37037888) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1515387268 ^ var28)) {
                     int var31 = 1862551327 ^ var28;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 500377265 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (449213334 ^ var28)) {
                        var31 = 1124126242 ^ var28;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1985556778 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (2026823866 ^ var28)) {
                           var31 = 1298682766 ^ var28;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -948371231 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1929112613 ^ var28)) {
                              var31 = 429832882 ^ var28;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1460062394 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (519391738 ^ var28)) {
                                 var31 = 1243585033 ^ var28;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -1815842240
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1456393464 ^ var28)) {
                                    var31 = 359841279 ^ var28;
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
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 202458336) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != (1500982354 ^ var28));

            int var39 = 964466643 ^ var28;
            throw new IllegalAccessException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 115426384) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (2104113074 ^ var28)) {
               int var37 = 616940222 ^ var28;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 853585800 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1400116422 ^ var28)) {
                  var37 = 1670677713 ^ var28;
                  throw new IOException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1075060629) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (377439564 ^ var28)) {
            int var10000 = 1577001261 ^ var28;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 878085208 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (849439928 ^ var28)) {
               var10000 = 1877223586 ^ var28;
               throw new RuntimeException("double");
            }
         }
      }
   }

   public C275 getDelimiterMatcher() {
      int var5 = 1486638054;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -991797454) {
         return this.f2974;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -991797454) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 807781063
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1439184914
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 63579792
         );

         throw new IOException();
      }
   }

   public C461 setDelimiterMatcher(C275 var1) {
      int var11 = 1341132750;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 2139127410) {
         var11 = 626037658;
         if (var1 != null) {
            var11 = 571800013;
            this.f2974 = var1;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 279432809) {
               return this;
            }
         } else {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 713333969) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 713333969) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1316759842);

               throw new RuntimeException("double");
            }

            var11 = 1718015367;
            C275 var8 = C436.INSTANCE.noneMatcher();
            this.f2974 = var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 859221051) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 859221051) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 703906820);

               throw new IOException("double");
            }

            var11 = m3126(var11, 1139059909);

            try {
               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11) != 145551213) {
                  throw null;
               }

               throw new IOException();
            } catch (IOException var12) {
               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var11)) {
                  case 478767561:
                     var11 = 183596745 ^ var11;
                     break;
                  case 739494417:
                     var11 = 216146610 ^ var11;
                     break;
                  default:
                     throw new IOException("Error in hash");
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1258479489) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1258479489) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != (826459456 ^ var11));

                  int var17 = 893329711 ^ var11;
                  throw new IOException("double");
               }
            }

            label98:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
                  case 2792257:
                     int var10000 = 726884210 ^ var11;
                     return this;
                  case 77920140:
                  default:
                     break label98;
                  case 443129557:
                     break;
                  case 1700604162:
                     return this;
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 279432809) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != (153271430 ^ var11));

         int var18 = 681365993 ^ var11;
         throw new IOException("double");
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 295183376) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1059774545
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 2139127410
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 131073676
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 478767561
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 2041262932
         );

         throw new IllegalAccessException();
      }
   }

   public C461 setDelimiterChar(char var1) {
      int var9 = 1506991608;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -828969022) {
         C436 var3 = C436.INSTANCE;
         C275 var6 = var3.charMatcher(var1);
         return this.setDelimiterMatcher(var6);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -588230997) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1797400977
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -828969022
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1547383958
         );

         throw new RuntimeException();
      }
   }

   public C461 setDelimiterString(String var1) {
      int var9 = 135905276;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1087242208) {
         C436 var3 = C436.INSTANCE;
         C275 var6 = var3.stringMatcher(var1);
         return this.setDelimiterMatcher(var6);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1919996378) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 708750387
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1087242208
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1094042654
         );

         throw new RuntimeException();
      }
   }

   public C275 getQuoteMatcher() {
      int var5 = 920369586;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1226977903) {
         return this.f2975;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -418549110) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2055293585
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1226977903
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1882591162
         );

         throw new IllegalAccessException();
      }
   }

   public C461 setQuoteMatcher(C275 var1) {
      int var8 = 2108826180;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -309259741) {
         var8 = 1814990642;
         if (var1 != null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1635023251) {
               var8 = 1416119379;
               this.f2975 = var1;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1555946854) {
                  return this;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1635023251) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1494985352 ^ var8)) {
                  int var10000 = 1676136908 ^ var8;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1555946854 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (2105539439 ^ var8)) {
                     var10000 = 1558295335 ^ var8;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -90131830 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (997354588 ^ var8)) {
                        var10000 = 820374476 ^ var8;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         } else {
            return this;
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -309259741) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 78210680);

         throw new IOException("double");
      }
   }

   public C461 setQuoteChar(char var1) {
      int var9 = 824497554;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1993954159) {
         C436 var3 = C436.INSTANCE;
         C275 var6 = var3.charMatcher(var1);
         return this.setQuoteMatcher(var6);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1993954159) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 145661458
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1319164738
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1213818390
         );

         throw new RuntimeException();
      }
   }

   public C275 getIgnoredMatcher() {
      int var5 = 379172470;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1261587536) {
         return this.f2976;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1261587536) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 163066982
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 257768265
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1862919540
         );

         throw new IllegalAccessException();
      }
   }

   public C461 setIgnoredMatcher(C275 var1) {
      int var9;
      label47: {
         var9 = 1840043305;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1835444555) {
            var9 = 1250560689;
            if (var1 == null) {
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
                     case 7028284:
                     case 730661796:
                        return this;
                     case 1463259581:
                        break;
                     case 1669013761:
                     default:
                        break label47;
                  }
               }
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1414550922) {
               break label47;
            }

            var9 = 1894395981;
            this.f2976 = var1;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -2024701333) {
               return this;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -2024701333) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (2041447764 ^ var9)) {
               int var10000 = 1737398021 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1835444555 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1844190481 ^ var9)) {
                  var10000 = 2067947516 ^ var9;
                  throw new RuntimeException();
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1414550922) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1355630691);

      throw new RuntimeException("double");
   }

   public C461 setIgnoredChar(char var1) {
      int var9 = 1388117990;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1779957966) {
         C436 var3 = C436.INSTANCE;
         C275 var6 = var3.charMatcher(var1);
         return this.setIgnoredMatcher(var6);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1779957966) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 760901829
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1074478435
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 113624547
         );

         throw new RuntimeException();
      }
   }

   public C275 getTrimmerMatcher() {
      int var5 = 1237223369;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1307852362) {
         return this.f2977;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1819225288) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 820246893
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1307852362
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1484148038
         );

         throw new IOException();
      }
   }

   public C461 setTrimmerMatcher(C275 var1) {
      int var8 = 1847494684;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1895055587) {
         var8 = 1108063573;
         if (var1 == null) {
            m3126(var8, 1741544131);
            return this;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 274573994) {
            var8 = 1033516669;
            this.f2977 = var1;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -321801239) {
               return this;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -321801239) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1841852345 ^ var8)) {
            int var10000 = 1608441056 ^ var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1895055587 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1866753076 ^ var8)) {
               var10000 = 1407287232 ^ var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 274573994 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1597388234 ^ var8)) {
                  var10000 = 1087846814 ^ var8;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 775126193 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (55286515 ^ var8)) {
                     var10000 = 59022441 ^ var8;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   public boolean isEmptyTokenAsNull() {
      int var5 = 481693177;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -441421880) {
         return this.f2978;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -441421880) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2130815779
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 756075977
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1730564759
         );

         throw new RuntimeException();
      }
   }

   public C461 setEmptyTokenAsNull(boolean var1) {
      int var7 = 1145323245;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 572651370) {
         var7 = 1636816920;
         this.f2978 = var1;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 209633475) {
            return this;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 209633475) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 483629442);

            throw new RuntimeException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 572651370) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 935925840
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1376537862
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1051722727
         );

         throw new RuntimeException();
      }
   }

   public boolean isIgnoreEmptyTokens() {
      int var5 = 683341474;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1171764497) {
         return this.f2979;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1171764497) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 855278472
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -593490471
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1489886520
         );

         throw new RuntimeException();
      }
   }

   public C461 setIgnoreEmptyTokens(boolean var1) {
      int var7 = 2145824429;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -13273749) {
         var7 = 1515123985;
         this.f2979 = var1;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -763910006) {
            return this;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -118192038) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1195675404 ^ var7)) {
            int var10000 = 986524556 ^ var7;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -763910006 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1769931646 ^ var7)) {
               var10000 = 44108425 ^ var7;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -13273749 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (2038775735 ^ var7)) {
                  var10000 = 29305825 ^ var7;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public String getContent() {
      int var9 = 1346241929;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -2114966454) {
         var9 = 781382499;
         if (this.f2971 == null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1956092697) {
               return null;
            }
         } else {
            label42:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
                  case 171743517:
                  case 1195941576:
                     char[] var6 = this.f2971;
                     return new String(var6);
                  case 1261101884:
                  default:
                     break label42;
                  case 1384209294:
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1701105042) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1107643271 ^ var9)) {
            int var10000 = 1488318860 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -610168022 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1042110599 ^ var9)) {
               var10000 = 1128797542 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -2114966454 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (2146829501 ^ var9)) {
                  var10000 = 865495351 ^ var9;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1956092697 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1773716047 ^ var9)) {
                     var10000 = 1384065028 ^ var9;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   @Override
   public Object clone() {
      int var8;
      var8 = 1598421265;
      label53:
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -97531766) {
         var8 = 2094859913;

         Object var3;
         label59: {
            try {
               var3 = this.cloneReset();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -420989877) {
                  break label59;
               }
            } catch (CloneNotSupportedException var9) {
               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var8)) {
                  case -420989877:
                     var8 = 883053468 ^ var8;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1140500650) {
                        int var14 = 605160140 ^ var8;
                        return null;
                     }
                     break label53;
                  default:
                     throw new IllegalAccessException("Error in hash");
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -420989877) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1077048815);

            throw new IllegalAccessException("double");
         }

         var8 = 1073356622;
         return var3;
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -97531766) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (941689788 ^ var8)) {
            int var10000 = 1265274069 ^ var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1140500650 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1158191083 ^ var8)) {
               var10000 = 1055973327 ^ var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1667940043 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1722790909 ^ var8)) {
                  var10000 = 1644017445 ^ var8;
                  throw new IOException();
               }
            }
         }
      }
   }

   Object cloneReset() throws CloneNotSupportedException {
      C461 var3;
      int var18;
      label56: {
         var18 = 593270070;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 451193265) {
            var18 = 238714591;
            var3 = (C461)super.clone();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 1909716728) {
               var18 = 277035037;
               if (var3.f2971 == null) {
                  var18 = 1191013504;
                  break label56;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -2078687000) {
                  var18 = 1361762088;
                  char[] var14 = (char[])var3.f2971.clone();
                  var3.f2971 = var14;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1990805182) {
                     var18 = 1191013504;
                     break label56;
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1909716728) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1235973314 ^ var18)) {
               int var10000 = 245511965 ^ var18;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1990805182 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (997781809 ^ var18)) {
                  var10000 = 1217175000 ^ var18;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 451193265 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (181547074 ^ var18)) {
                     var10000 = 68864421 ^ var18;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -2078687000 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1206187654 ^ var18)) {
                        var10000 = 556102414 ^ var18;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      }

      var3.reset();
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 938173442) {
         int var24 = 195378115 ^ var18;
         return var3;
      } else {
         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1791146522) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (480491997 ^ var18)) {
               int var22 = 198172187 ^ var18;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 938173442 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1885627926 ^ var18)) {
                  var22 = 487383712 ^ var18;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   @Override
   public String toString() {
      int var13 = 404219839;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1061208584) {
         var13 = 1484942163;
         if (this.f2972 != null) {
            var13 = m3126(var13, 15881131);
            StringBuilder var4 = new StringBuilder();
            String var8 = czzkqawxpt(m3124(), m3117(), var13);
            StringBuilder var5 = var4.append(var8);
            List var10 = this.getTokenList();
            return var5.append(var10).toString();
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1005364582) {
            var13 = 2141460364;
            return czzkqawxpt(m3125(), m3117(), var13);
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1005364582) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (241788558 ^ var13)) {
            int var10000 = 1093674919 ^ var13;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1014904894 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (525564657 ^ var13)) {
               var10000 = 448103903 ^ var13;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1061208584 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (702204152 ^ var13)) {
                  var10000 = 418677162 ^ var13;
                  throw new IOException();
               }
            }
         }
      }
   }

   static {
      f2982[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
      f2982[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
      f2982[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
      f2982[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
      f2982[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
      f2982[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
      f2982[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
      f2982[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
      f2982[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
      f2982[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
      f2982[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
      f2982[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
      f2982[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
      f2982[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
      f2982[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
      f2982[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
      f2982[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
      int var51 = 795715211;
      int var48 = new Random(5940884152404953673L).nextInt();
      f2980 = -2086552415 ^ var48;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 2070754393) {
         label158: {
            var51 = 1515275698;
            C461 var0 = new C461();
            f2969 = var0;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -762696302) {
               var51 = 595978984;
               C461 var1 = f2969;
               C275 var27 = C436.INSTANCE.commaMatcher();
               var1.setDelimiterMatcher(var27);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 472864577) {
                  break label158;
               }

               var51 = 1844851424;
               C461 var3 = f2969;
               C275 var29 = C436.INSTANCE.doubleQuoteMatcher();
               var3.setQuoteMatcher(var29);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1873909507) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1873909507) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1608652080);

                  throw new IllegalAccessException("double");
               }

               var51 = 1752480644;
               C461 var5 = f2969;
               C275 var31 = C436.INSTANCE.noneMatcher();
               var5.setIgnoredMatcher(var31);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1134943267) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1134943267) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 395430321);

                  throw new IOException("double");
               }

               var51 = 1862188463;
               C461 var7 = f2969;
               C275 var33 = C436.INSTANCE.trimMatcher();
               var7.setTrimmerMatcher(var33);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 2012605819) {
                  var51 = 125831118;
                  C461 var9 = f2969;
                  boolean var34 = false;
                  var9.setEmptyTokenAsNull(var34);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1006648944) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1006648944) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1807321048);

                     throw new RuntimeException("double");
                  }

                  var51 = 336482970;
                  C461 var11 = f2969;
                  boolean var35 = false;
                  var11.setIgnoreEmptyTokens(var35);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1603103536) {
                     break label158;
                  }

                  var51 = 1436112700;
                  C461 var13 = new C461();
                  f2970 = var13;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1396000286) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1396000286) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 2135724813);

                     throw new RuntimeException("double");
                  }

                  var51 = 109053024;
                  C461 var14 = f2970;
                  C275 var37 = C436.INSTANCE.tabMatcher();
                  var14.setDelimiterMatcher(var37);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 872424192) {
                     break label158;
                  }

                  var51 = 1314058005;
                  C461 var16 = f2970;
                  C275 var39 = C436.INSTANCE.doubleQuoteMatcher();
                  var16.setQuoteMatcher(var39);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1922529450) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1922529450) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 848710684);

                     throw new IllegalAccessException("double");
                  }

                  var51 = 1266995379;
                  C461 var18 = f2970;
                  C275 var41 = C436.INSTANCE.noneMatcher();
                  var18.setIgnoredMatcher(var41);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1546028442) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1546028442) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1962757389);

                     throw new RuntimeException("double");
                  }

                  var51 = 229965935;
                  C461 var20 = f2970;
                  C275 var43 = C436.INSTANCE.trimMatcher();
                  var20.setTrimmerMatcher(var43);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1839727480) {
                     var51 = 1095612;
                     C461 var22 = f2970;
                     boolean var44 = false;
                     var22.setEmptyTokenAsNull(var44);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 8764896) {
                        var51 = 1731030565;
                        C461 var24 = f2970;
                        boolean var45 = false;
                        var24.setIgnoreEmptyTokens(var45);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 963342635) {
                           return;
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 963342635) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 737107427);

                        throw new RuntimeException("double");
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 8764896) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 864141302);

                     throw new IllegalAccessException("double");
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -762696302) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (8030807 ^ var51)) {
                  int var10000 = 632804552 ^ var51;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1839727480 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1232856302 ^ var51)) {
                     var10000 = 722201119 ^ var51;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 2012605819 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1498221021 ^ var51)) {
                        var10000 = 497532709 ^ var51;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1603103536) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (943454080 ^ var51)) {
               int var64 = 1071165522 ^ var51;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 872424192 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1796566165 ^ var51)) {
                  var64 = 2091498162 ^ var51;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 472864577 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (854569123 ^ var51)) {
                     var64 = 1306984640 ^ var51;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 2070754393) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1222491126);

         throw new IOException("double");
      }
   }

   public static String czzkqawxpt(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m3117() {
      return new byte[]{112, 35, 38, 94, 112, 43, 52, 58, 58, 111, 23, 63};
   }

   private static byte[] m3118() {
      return new byte[]{
         -69,
         -22,
         31,
         28,
         73,
         126,
         2,
         110,
         10,
         53,
         33,
         112,
         64,
         127,
         22,
         64,
         73,
         50,
         1,
         44,
         3,
         54,
         46,
         124,
         70,
         58,
         22,
         30,
         70,
         124,
         4,
         112,
         10,
         44,
         46,
         127,
         69,
         101,
         31,
         1,
         73,
         105,
         2,
         119,
         10,
         63,
         33,
         98
      };
   }

   private static byte[] m3119() {
      return new byte[]{
         -68,
         -20,
         22,
         29,
         67,
         118,
         12,
         124,
         10,
         127,
         37,
         38,
         64,
         51,
         21,
         15,
         72,
         106,
         4,
         34,
         8,
         42,
         39,
         97,
         67,
         104,
         30,
         25,
         64,
         99,
         6,
         122,
         10,
         48,
         36,
         117,
         72,
         101,
         22,
         3,
         66,
         127
      };
   }

   private static byte[] m3120() {
      return new byte[]{
         -69,
         -23,
         17,
         15,
         67,
         122,
         4,
         109,
         15,
         114,
         34,
         33,
         64,
         48,
         19,
         7,
         67,
         109,
         1,
         47,
         13,
         42,
         36,
         100,
         64,
         99,
         19,
         30,
         69,
         108,
         4,
         121,
         15,
         48,
         36,
         120,
         69,
         98,
         17,
         11,
         67,
         122
      };
   }

   private static byte[] m3121() {
      return new byte[0];
   }

   private static byte[] m3122() {
      return new byte[0];
   }

   private static byte[] m3123() {
      return new byte[0];
   }

   private static byte[] m3124() {
      return new byte[]{-65, -24, 30, 62, 71, 107, 13, 126, 8, 50, 38, 101, 72, 119, 17, 62, 73, 114, 6, 101, 11, 62, 47, 98, 71, 126, 31, 18, 66, 122, 5, 124};
   }

   private static byte[] m3125() {
      return new byte[]{
         -68,
         -19,
         18,
         60,
         68,
         105,
         4,
         123,
         12,
         50,
         37,
         96,
         68,
         117,
         18,
         60,
         64,
         119,
         2,
         101,
         8,
         59,
         35,
         96,
         68,
         124,
         22,
         23,
         70,
         122,
         6,
         121,
         14,
         5,
         35,
         103,
         64,
         127,
         16,
         30,
         66,
         58,
         0,
         127,
         14,
         54,
         39,
         103,
         70,
         114,
         20,
         1,
         68,
         115,
         0,
         118,
         10,
         57,
         33,
         111,
         66,
         50,
         18,
         22,
         68,
         120,
         4,
         125,
         12,
         6
      };
   }

   private static int m3126(int var0, int var1) {
      return var1 ^ var0;
   }
}
