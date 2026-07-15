package a.core.enum;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C115 {
   private static final SimpleDateFormat f2640;
   @Expose
   @SerializedName("reason")
   private final C115.Reason reason;
   @Expose
   @SerializedName("unbanDate")
   private final long unbanDate;
   private static int f2641;
   private transient int f2642;
   private static String f2643 = ByteBuffer.wrap(m2702()).asCharBuffer().toString();
   private static String[] f2644 = new String[17];

   public C115(C115.Reason var1, String var2) {
      int var121 = 1923838892;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var121)) {
            case 237781686:
            case 1285916213:
               this.f2642 = 1275742364 ^ f2641;
               this.reason = var1;
               var121 = 865321017;
               if (var2 == null) {
                  var121 = 1446356540;
                  this.unbanDate = 0L;
                  m2703(var121, 1177836532);
                  return;
               }

               var121 = m2703(var121, 56667526);
               long var11 = System.currentTimeMillis();
               var121 = 1704571363 ^ var121;
               long var13 = 0L;
               var121 = 322323749 ^ var121;
               Pattern var26 = Pattern.compile("(\\d+)\\s*([a-z]+)");
               String var63 = var2.toLowerCase();
               Matcher var15 = var26.matcher(var63);
               var121 = 1040404777 ^ var121;

               while (var15.find()) {
                  var121 = 601492294 ^ var121;
                  long var16 = Long.parseLong(var15.group(1));
                  var121 = 1349826167 ^ var121;
                  String var18 = var15.group(2);
                  var121 = 1196868443 ^ var121;
                  if (var18.startsWith("d")) {
                     var121 = 119677046 ^ var121;
                     long var76 = var16 * 24L;
                     long var78 = var76 * 60L;
                     long var80 = var78 * 60L;
                     long var82 = var80 * 1000L;
                     var13 += var82;
                     var121 = 1377759148 ^ var121;
                  } else {
                     var121 = 1538645436 ^ var121;
                     if (var18.startsWith("h")) {
                        var121 = 1171106359 ^ var121;
                        long var86 = var16 * 60L;
                        long var88 = var86 * 60L;
                        long var90 = var88 * 1000L;
                        var13 += var90;
                        var121 = m2703(var121, 1262794833);
                     } else {
                        var121 = m2703(var121, 208186837);
                        if (var18.startsWith("m")) {
                           var121 ^= 68289283;
                           long var98 = var16 * 60L;
                           long var100 = var98 * 1000L;
                           var13 += var100;

                           label44:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var121)) {
                                 case 68351396:
                                    break label44;
                                 case 215671075:
                                    var121 ^= 116636848;
                                    break label44;
                                 case 707051063:
                                 default:
                                    throw new IllegalAccessException();
                                 case 976355985:
                              }
                           }
                        } else {
                           label66:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var121)) {
                                 case 74474461:
                                    break label66;
                                 case 87948090:
                                    var121 ^= 1051213487;
                                    break label66;
                                 case 474913530:
                                    break;
                                 case 2044277422:
                                 default:
                                    throw new IllegalAccessException();
                              }
                           }

                           if (var18.startsWith("s")) {
                              var121 = 747695578 ^ var121;
                              long var94 = var16 * 1000L;
                              var13 += var94;
                              var121 = 282684614 ^ var121;
                           } else {
                              label58:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var121)) {
                                    case 155772858:
                                       var121 ^= 1011450140;
                                       break label58;
                                    case 597693750:
                                    default:
                                       throw new IllegalAccessException();
                                    case 1867215348:
                                       break;
                                    case 1932576005:
                                       break label58;
                                 }
                              }
                           }
                        }
                     }
                  }

                  var121 = m2703(var121, 1640280496);
               }

               var121 = m2703(var121, 2128133685);
               long var66 = var11 + var13;
               this.unbanDate = var66;
               int var10000 = 377916333 ^ var121;
               return;
            case 878934728:
            default:
               throw new IllegalAccessException();
            case 1325951673:
         }
      }
   }

   public C115.Reason getReason() {
      int var5 = 291484030;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1963095056) {
         return this.reason;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1963095056) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1828510781
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -572924608
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1681926355
         );

         throw new IOException();
      }
   }

   public long getUnbanDate() {
      int var5 = 432257878;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -836904272) {
         return this.unbanDate;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1454059697) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2146893652
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -836904272
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1521616656
         );

         throw new RuntimeException();
      }
   }

   @Override
   public String toString() {
      int var18 = 2018160678;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1034583757) {
         var18 = 91704287;
         StringBuilder var1 = new StringBuilder();
         String var8 = hksxcztdjy(m2699(), var18);
         StringBuilder var2 = var1.append(var8);
         C115.Reason var10 = this.getReason();
         StringBuilder var3 = var2.append(var10);
         String var11 = hksxcztdjy(m2700(), var18);
         StringBuilder var4 = var3.append(var11);
         long var13 = this.getUnbanDate();
         StringBuilder var5 = var4.append(var13);
         String var15 = hksxcztdjy(m2701(), var18);
         return var5.append(var15).toString();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 733634296) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 817951540
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1034583757
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1289482114
         );

         throw new IOException();
      }
   }

   static {
      f2644[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
      f2644[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
      f2644[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
      f2644[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
      f2644[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
      f2644[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
      f2644[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
      f2644[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
      f2644[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
      f2644[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
      f2644[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
      f2644[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
      f2644[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
      f2644[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
      f2644[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
      f2644[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
      f2644[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
      int var7 = 1626642339;
      int var4 = new Random(-5527486417509211354L).nextInt();
      f2641 = 328561407 ^ var4;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 128236827) {
         var7 = 1419468924;
         String var1 = hksxcztdjy(m2698(), var7);
         SimpleDateFormat var0 = new SimpleDateFormat(var1);
         f2640 = var0;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 128236827) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 651901309
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1529150494
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 792689217
         );

         throw new IOException();
      }
   }

   public static String hksxcztdjy(byte[] var0, int var1) {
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
      String var29 = f2643;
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

   private static byte[] m2698() {
      return new byte[]{0, 0, 0, 19, 0, 0, 0, 0};
   }

   private static byte[] m2699() {
      return new byte[]{0, 0, 0, 18, 0, 0, 0, 19};
   }

   private static byte[] m2700() {
      return new byte[]{0, 0, 0, 12, 0, 0, 0, 37};
   }

   private static byte[] m2701() {
      return new byte[]{0, 0, 0, 1, 0, 0, 0, 49};
   }

   private static byte[] m2702() {
      return new byte[]{
         49,
         112,
         49,
         30,
         52,
         82,
         56,
         30,
         50,
         20,
         49,
         124,
         49,
         30,
         52,
         94,
         56,
         30,
         50,
         20,
         49,
         89,
         49,
         30,
         52,
         91,
         56,
         30,
         50,
         20,
         49,
         71,
         49,
         30,
         52,
         69,
         56,
         30,
         57,
         121,
         55,
         73,
         52,
         66,
         56,
         94,
         57,
         73,
         55,
         85,
         52,
         94,
         56,
         117,
         57,
         80,
         55,
         94,
         52,
         26,
         56,
         69,
         57,
         84,
         55,
         81,
         52,
         65,
         56,
         88,
         57,
         95,
         55,
         13,
         57,
         29,
         55,
         16,
         52,
         71,
         56,
         89,
         57,
         83,
         55,
         81,
         52,
         92,
         56,
         115,
         57,
         80,
         55,
         68,
         52,
         87,
         56,
         10,
         57,
         24
      };
   }

   private static int m2703(int var0, int var1) {
      return var0 ^ var1;
   }

   public static enum Reason {
      @Expose
      @SerializedName("security_alert")
      SECURITY_ALERT,
      @Expose
      @SerializedName("security_alert_processed")
      SECURITY_ALERT_PROCCESSED,
      @Expose
      @SerializedName("cheating")
      CHEATING,
      @Expose
      @SerializedName("misc")
      MISC;

      private final String f644;
      private static String f646 = ByteBuffer.wrap(m479()).asCharBuffer().toString();

      public String getName() {
         int var5 = 2086389909;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -488749909) {
            return this.f644;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -488749909) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1559486377
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1073513536
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 876470094
            );

            throw new IllegalAccessException();
         }
      }

      private Reason(String var3) {
         int var11 = 486016644;
         super(var1, var2);

         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
               case 23317532:
               default:
                  throw new IOException();
               case 120207644:
                  break;
               case 136351847:
               case 393196193:
                  this.f644 = var3;
                  return;
            }
         }
      }

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         int var28 = 1650942737;
         String var1 = ddhdsbtbsz(m477(), var28);
         byte var2 = 0;
         String var3 = ddhdsbtbsz(m478(), var28);
         C115.Reason var0 = new C115.Reason(var3);
         SECURITY_ALERT = var0;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 322640011) {
            var28 = 49707556;
            String var9 = ddhdsbtbsz(m475(), var28);
            byte var16 = 1;
            String var23 = ddhdsbtbsz(m476(), var28);
            C115.Reason var4 = new C115.Reason(var23);
            SECURITY_ALERT_PROCCESSED = var4;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 397660448) {
               var28 = 1215363264;
               String var10 = ddhdsbtbsz(m473(), var28);
               byte var17 = 2;
               String var24 = ddhdsbtbsz(m474(), var28);
               C115.Reason var5 = new C115.Reason(var24);
               CHEATING = var5;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1132971522) {
                  var28 = 259765771;
                  String var11 = ddhdsbtbsz(m471(), var28);
                  byte var18 = 3;
                  String var25 = ddhdsbtbsz(m472(), var28);
                  C115.Reason var6 = new C115.Reason(var25);
                  MISC = var6;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 2078126168) {
                     C115.Reason[] var8 = new C115.Reason[4];
                     byte var12 = 0;
                     C115.Reason var19 = SECURITY_ALERT;
                     var8[var12] = var19;
                     byte var13 = 1;
                     C115.Reason var20 = SECURITY_ALERT_PROCCESSED;
                     var8[var13] = var20;
                     byte var14 = 2;
                     C115.Reason var21 = CHEATING;
                     var8[var14] = var21;
                     byte var15 = 3;
                     C115.Reason var22 = MISC;
                     var8[var15] = var22;
                     return;
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 322640011) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (175984116 ^ var28)) {
               int var10000 = 140059080 ^ var28;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 397660448 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (109311873 ^ var28)) {
                  var10000 = 2084198294 ^ var28;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1132971522 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1509137414 ^ var28)) {
                     var10000 = 2142022732 ^ var28;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1275483672 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (2068856033 ^ var28)) {
                        var10000 = 730804268 ^ var28;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 2078126168 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1516271092 ^ var28)) {
                           var10000 = 872326908 ^ var28;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         }
      }

      public static String ddhdsbtbsz(byte[] var0, int var1) {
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
         String var29 = f646;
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

      private static byte[] m471() {
         return new byte[]{0, 0, 0, 4, 0, 0, 0, 0};
      }

      private static byte[] m472() {
         return new byte[]{0, 0, 0, 13, 0, 0, 0, 4};
      }

      private static byte[] m473() {
         return new byte[]{0, 0, 0, 8, 0, 0, 0, 17};
      }

      private static byte[] m474() {
         return new byte[]{0, 0, 0, 8, 0, 0, 0, 25};
      }

      private static byte[] m475() {
         return new byte[]{0, 0, 0, 25, 0, 0, 0, 33};
      }

      private static byte[] m476() {
         return new byte[]{0, 0, 0, 26, 0, 0, 0, 58};
      }

      private static byte[] m477() {
         return new byte[]{0, 0, 0, 14, 0, 0, 0, 84};
      }

      private static byte[] m478() {
         return new byte[]{0, 0, 0, 14, 0, 0, 0, 98};
      }

      private static byte[] m479() {
         return new byte[]{
            50,
            120,
            57,
            126,
            54,
            102,
            55,
            116,
            50,
            120,
            57,
            94,
            54,
            70,
            55,
            84,
            49,
            87,
            53,
            85,
            55,
            90,
            53,
            86,
            55,
            95,
            50,
            80,
            57,
            88,
            54,
            64,
            55,
            68,
            49,
            113,
            49,
            125,
            51,
            115,
            51,
            115,
            54,
            96,
            49,
            123,
            49,
            123,
            51,
            113,
            49,
            113,
            49,
            93,
            51,
            83,
            51,
            83,
            54,
            64,
            49,
            91,
            49,
            91,
            51,
            81,
            52,
            106,
            55,
            117,
            55,
            118,
            53,
            99,
            52,
            107,
            55,
            121,
            55,
            97,
            53,
            111,
            52,
            102,
            55,
            113,
            55,
            121,
            53,
            115,
            52,
            107,
            55,
            100,
            55,
            106,
            53,
            102,
            52,
            107,
            55,
            127,
            55,
            118,
            53,
            117,
            52,
            124,
            55,
            99,
            55,
            102,
            53,
            115,
            52,
            125,
            52,
            106,
            55,
            85,
            55,
            86,
            53,
            67,
            52,
            75,
            55,
            89,
            55,
            65,
            53,
            79,
            52,
            25,
            55,
            81,
            55,
            89,
            53,
            83,
            52,
            75,
            55,
            68,
            55,
            21,
            53,
            30,
            52,
            73,
            55,
            66,
            55,
            90,
            53,
            85,
            52,
            92,
            55,
            67,
            55,
            70,
            53,
            83,
            52,
            93,
            55,
            25,
            49,
            101,
            53,
            117,
            57,
            119,
            50,
            98,
            51,
            101,
            49,
            127,
            53,
            100,
            57,
            109,
            50,
            104,
            51,
            118,
            49,
            122,
            53,
            117,
            57,
            102,
            50,
            99,
            49,
            101,
            53,
            85,
            57,
            87,
            50,
            66,
            51,
            69,
            49,
            95,
            53,
            68,
            57,
            77,
            50,
            23,
            51,
            86,
            49,
            90,
            53,
            85,
            57,
            70,
            50,
            67
         };
      }
   }
}
