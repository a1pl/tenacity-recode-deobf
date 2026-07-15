package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.entity.player.EntityPlayer;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C37 {
   private static int f194;
   private transient int f195;
   private static byte[] f196 = m157();
   private static String[] f197 = new String[17];

   public C37() {
      int var4 = 635031977;
      super();
      m158(var4, 1014234217);
      this.f195 = 1555289873 ^ f194;
   }

   public static boolean isMoving(EntityPlayer var0) {
      int var12 = 1415044271;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1564547718) {
         label104: {
            var12 = 68314766;
            float var3 = var0.moveForward;
            if (var3 == 0.0F) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 546518128) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 546518128) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 248198810);

                  throw new RuntimeException("double");
               }

               var12 = 399473860;
               float var6 = var0.moveStrafing;
               if (var6 == 0.0F) {
                  var12 = m158(var12, 420909310);
                  byte var8 = (byte)(249162810 ^ var12);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1993302480) {
                     int var10000 = 942530135 ^ var12;
                     return (boolean)var8;
                  }
                  break label104;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1099176416) {
                  break label104;
               }

               var12 = 252817102;
            } else {
               var12 = 252817102;
            }

            byte var23 = (byte)(252817103 ^ var12);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 2022536816) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 2022536816) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != (1317730245 ^ var12));

               int var22 = 1414233199 ^ var12;
               throw new IllegalAccessException("double");
            }

            var12 = m158(var12, 2012889137);

            try {
               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12) != 172582885) {
                  throw null;
               }

               throw new RuntimeException();
            } catch (RuntimeException var13) {
               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var12)) {
                  case -1202011904:
                     var12 = m158(var12, 1048911607);
                     break;
                  case -950044677:
                     var12 = 1365616680 ^ var12;
                     break;
                  default:
                     throw new IllegalAccessException("Error in hash");
               }
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1282553529) {
               m158(var12, 528118970);
               return (boolean)var23;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1993302480) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (600865181 ^ var12)) {
               int var18 = 1823741964 ^ var12;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1282553529 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (283910852 ^ var12)) {
                  var18 = 2041584613 ^ var12;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1214147735 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (116282825 ^ var12)) {
                     var18 = 33850709 ^ var12;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1099176416 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (856436832 ^ var12)) {
                        var18 = 897953019 ^ var12;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1564547718) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 2113293649);

         throw new IOException("double");
      }
   }

   public static boolean isFalseFlaggable(EntityPlayer var0) {
      int var16;
      label125: {
         var16 = 462086718;
         label124:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -598273552) {
            var16 = 1344595688;
            if (!var0.isInWater()) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -2128136382) {
                  break label124;
               }

               var16 = 249844447;
               if (!var0.isInLava()) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1998755576) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1998755576) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 2124736678);

                     throw new RuntimeException("double");
                  }

                  var16 = 1732702246;
                  if (!var0.isOnLadder()) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 976716083) {
                        break label124;
                     }

                     var16 = 883120578;
                     int var9 = var0.ticksExisted;
                     byte var2 = 10;
                     if (var9 >= var2) {
                        label110:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var16)) {
                              case 100419908:
                                 var16 = 414882713;
                              case 574741895:
                                 break label110;
                              case 702505038:
                                 break;
                              case 2118520672:
                              default:
                                 break label125;
                           }
                        }

                        byte var10 = (byte)(414882713 ^ var16);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -975905592) {
                           int var20 = 1502028020 ^ var16;
                           return (boolean)var10;
                        }
                        break label125;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -1524969967) {
                        break label125;
                     }

                     var16 = 806648920;
                  } else {
                     var16 = m158(var16, 1465027710);
                  }
               } else {
                  var16 = 806648920;
               }
            } else {
               var16 = m158(var16, 1613798064);
            }

            byte var26 = (byte)(806648921 ^ var16);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -2136743231) {
               var16 = 1810001900 ^ var16;

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var16) != 36478426) {
                     throw null;
                  }

                  throw new RuntimeException();
               } catch (RuntimeException var14) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var16)) {
                     case -542073438:
                        var16 = 763022680 ^ var16;
                        break;
                     case -464618621:
                        var16 = m158(var16, 168104348);
                        break;
                     default:
                        throw new IllegalAccessException("Error in hash");
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1268320413) {
                  m158(var16, 934372737);
                  return (boolean)var26;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -1268320413) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (633583448 ^ var16)) {
               int var21 = 573487086 ^ var16;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -598273552 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1896840312 ^ var16)) {
                  var21 = 467467643 ^ var16;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -2136743231 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (386613658 ^ var16)) {
                     var21 = 1854591007 ^ var16;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 976716083 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (2096549373 ^ var16)) {
                        var21 = 1965422589 ^ var16;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -2128136382 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (10765222 ^ var16)) {
                           var21 = 937921734 ^ var16;
                           throw new IOException();
                        }
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -1524969967) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1972141407 ^ var16)) {
            int var10000 = 1770896723 ^ var16;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 166583146 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (706417562 ^ var16)) {
               var10000 = 1452053295 ^ var16;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -975905592 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (793913115 ^ var16)) {
                  var10000 = 1544786047 ^ var16;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   static {
      f197[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
      f197[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
      f197[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
      f197[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
      f197[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
      f197[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
      f197[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
      f197[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
      f197[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
      f197[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
      f197[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
      f197[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
      f197[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
      f197[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
      f197[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
      f197[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
      f197[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
      int var3 = new Random(-2798708140004798730L).nextInt();
      f194 = -406335100 ^ var3;
   }

   public static String kwiykskwth(byte[] var0, int var1) {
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
         byte[] var27 = f196;
         int var35 = f196.length;
         int var32 = var7 % var35;
         byte var28 = var27[var32];
         byte var23 = (byte)(var21 ^ var28);
         var0[var7] = var23;
         var7++;
      }
   }

   private static byte[] m157() {
      return new byte[]{
         18,
         109,
         64,
         46,
         107,
         54,
         10,
         26,
         64,
         90,
         77,
         55,
         103,
         19,
         109,
         99,
         69,
         44,
         25,
         38,
         60,
         100,
         112,
         36,
         9,
         56,
         43,
         48,
         1,
         43,
         91,
         52,
         100,
         95,
         20,
         65,
         97,
         51,
         24,
         15,
         53,
         102,
         123,
         68,
         91,
         56,
         17,
         57,
         11,
         34,
         120,
         95,
         23,
         50,
         58,
         108,
         19,
         43,
         18,
         58,
         61,
         44,
         113,
         5,
         55,
         105,
         67,
         63,
         49,
         31,
         113,
         110
      };
   }

   private static int m158(int var0, int var1) {
      return var1 ^ var0;
   }
}
