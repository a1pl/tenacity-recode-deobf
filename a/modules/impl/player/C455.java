package a.modules.impl.player;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemEgg;
import net.minecraft.item.ItemSnowball;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C455 extends C72 {
   private final C60 f2897;
   private final C295 f2898;
   private final C295 f2899;
   private static int f2900;
   private transient int f2901;
   private static String f2902 = ByteBuffer.wrap(m3057()).asCharBuffer().toString();
   private static String[] f2903 = new String[17];

   @Override
   public void onMotionEvent(C108 var1) {
      int var14 = 1451740034;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1270981614) {
         var14 = 119968814;
         if (!this.m3056()) {
            m3058(var14, 481914142);
            return;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 959750512) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 959750512) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 378465840);

            throw new IllegalAccessException("double");
         }

         var14 = 1984293301;
         Minecraft var6 = mc;
         int var7 = mc.rightClickDelayTimer;
         int var11 = this.f2897.getValue().intValue();
         int var8 = Math.min(var7, var11);
         var6.rightClickDelayTimer = var8;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1305522773) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1305522773) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (2069157381 ^ var14)) {
            int var10000 = 1146334054 ^ var14;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1270981614 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (762970760 ^ var14)) {
               var10000 = 1974295462 ^ var14;
               throw new IllegalAccessException();
            }
         }
      }
   }

   @Override
   public void onDisable() {
      int var6 = 931429744;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1138496639) {
         var6 = 1683844911;
         Minecraft var1 = mc;
         byte var2 = 4;
         var1.rightClickDelayTimer = var2;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 585857403) {
            var6 = 1577016905;
            super.onDisable();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -268766646) {
               return;
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -268766646) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1873268093);

            throw new IOException("double");
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1138496639) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (459773930 ^ var6)) {
            int var10000 = 1952538424 ^ var6;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 585857403 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (243413630 ^ var6)) {
               var10000 = 1327285943 ^ var6;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1779767439 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (131632926 ^ var6)) {
                  var10000 = 72959458 ^ var6;
                  throw new IOException();
               }
            }
         }
      }
   }

   private boolean m3056() {
      int var33;
      label261: {
         label233: {
            label246: {
               var33 = 1441938531;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1349393638) {
                  var33 = 1202275405;
                  if (mc.thePlayer == null) {
                     var33 = 983948169;
                     return (boolean)((byte)(983948169 ^ var33));
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1028268650) {
                     break label246;
                  }

                  var33 = 914149298;
                  if (mc.thePlayer.getCurrentEquippedItem() == null) {
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33)) {
                           case 26559586:
                           default:
                              break label233;
                           case 160556052:
                              var33 = 983948169;
                              return (boolean)((byte)(983948169 ^ var33));
                           case 755377891:
                              break;
                           case 1574363383:
                              return (boolean)((byte)(983948169 ^ var33));
                        }
                     }
                  }

                  label209:
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1276740207) {
                     var33 = 851685302;
                     if (mc.thePlayer.getCurrentEquippedItem().getItem() == null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1776452175) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1776452175) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1436853682);

                           throw new RuntimeException("double");
                        }

                        var33 = 983948169;
                        return (boolean)((byte)(983948169 ^ var33));
                     }

                     var33 = 1876691099;
                     Item var2 = mc.thePlayer.getCurrentEquippedItem().getItem();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 2128626907) {
                        break label233;
                     }

                     label240: {
                        label241: {
                           var33 = 1572459189;
                           if (this.f2898.isEnabled()) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -305228374) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -305228374) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1423372022);

                                 throw new IllegalAccessException("double");
                              }

                              var33 = 1729035706;
                              if (var2 instanceof ItemBlock) {
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33)) {
                                       case 128806038:
                                          var33 = 1410925387;
                                          break label241;
                                       case 917138320:
                                       default:
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -718349239) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 864702492);

                                          throw new IllegalAccessException("double");
                                       case 1810783569:
                                          break label241;
                                       case 2075240770:
                                    }
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 947383763) {
                                 break label261;
                              }

                              var33 = 997686162;
                           } else {
                              var33 = m3058(var33, 1724819751);
                           }

                           if (this.f2899.isEnabled() == (997686162 ^ var33)) {
                              var33 = m3058(var33, 2092164043);
                              break label240;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -608445295) {
                              break label261;
                           }

                           var33 ^= 972552603;
                           if (var2 instanceof ItemSnowball == (41976329 ^ var33)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 335810632) {
                                 break label261;
                              }

                              var33 = 1124465843 ^ var33;
                              if (var2 instanceof ItemEgg == (1099267770 ^ var33)) {
                                 var33 = m3058(var33, 104982243);
                                 break label240;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 204207570) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 204207570) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != (1554955809 ^ var33));

                                 int var10000 = 1449548039 ^ var33;
                                 throw new RuntimeException("double");
                              }

                              var33 = 362577393 ^ var33;
                           } else {
                              var33 = m3058(var33, 1452900674);
                           }
                        }

                        byte var28 = (byte)(1410925386 ^ var33);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1597498790) {
                           break label246;
                        }

                        var33 = m3058(var33, 567320781);

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33) != 70703386) {
                              throw null;
                           }

                           throw new RuntimeException();
                        } catch (RuntimeException var32) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var33)) {
                              case -1370678221:
                                 var33 = m3058(var33, 1231619264);
                                 break;
                              case 679229032:
                                 var33 = m3058(var33, 967778699);
                                 break;
                              default:
                                 throw new IOException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -452642255) {
                           m3058(var33, 628436245);
                           return (boolean)var28;
                        }
                        break label209;
                     }

                     byte var52 = (byte)(1204066393 ^ var33);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1042596554) {
                        int var46 = 1578177034 ^ var33;
                        return (boolean)var52;
                     }
                     break label261;
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -452642255) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1905037118 ^ var33)) {
                     int var38 = 1469398559 ^ var33;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1276740207 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1998674648 ^ var33)) {
                        var38 = 390405691 ^ var33;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1349393638 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (119932663 ^ var33)) {
                           var38 = 1318298055 ^ var33;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 679229032 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (110597826 ^ var33)) {
                              var38 = 1736059160 ^ var33;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1597498790) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (66267192 ^ var33)) {
                  int var48 = 1469100994 ^ var33;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -827567464 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1806414967 ^ var33)) {
                     var48 = 1834169530 ^ var33;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1370678221 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (759795253 ^ var33)) {
                        var48 = 158822531 ^ var33;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1028268650 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (867189260 ^ var33)) {
                           var48 = 1391921611 ^ var33;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 2128626907) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != (1636152218 ^ var33));

         int var47 = 1177326371 ^ var33;
         throw new IOException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 947383763) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1034004597 ^ var33)) {
            int var42 = 1722745591 ^ var33;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 335810632 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1962434438 ^ var33)) {
               var42 = 2007859304 ^ var33;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -608445295 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1564410468 ^ var33)) {
                  var42 = 500452676 ^ var33;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1042596554 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (867189543 ^ var33)) {
                     var42 = 923746431 ^ var33;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   public C455() {
      C16 var3 = C16.PLAYER;
      super("FastPlace", var3, "place blocks fast");
      int var38 = 113965228;
      this.f2901 = 1180392507 ^ f2900;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
            case 106844139:
               var38 = 2054351292;
            case 329272937:
               var38 = 1104065550 ^ var38;
               C60 var17 = new C60("Ticks", 0.0, 4.0, 0.0, 1.0);
               this.f2897 = var17;
               var38 = 350847544 ^ var38;
               C295 var18 = new C295("Blocks", true);
               this.f2898 = var18;
               var38 = 523783490 ^ var38;
               C295 var19 = new C295("Projectiles", true);
               this.f2899 = var19;
               var38 = 1979474723 ^ var38;
               C41[] var21 = new C41[3];
               C60 var31 = this.f2897;
               var21[0] = var31;
               C295 var33 = this.f2898;
               var21[1] = var33;
               C295 var35 = this.f2899;
               var21[2] = var35;
               this.addSettings(var21);
               int var10000 = 1685936835 ^ var38;
               return;
            case 109118742:
               break;
            case 1400497899:
            default:
               throw new IOException();
         }
      }
   }

   static {
      f2903[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
      f2903[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
      f2903[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
      f2903[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
      f2903[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
      f2903[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
      f2903[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
      f2903[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
      f2903[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
      f2903[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
      f2903[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
      f2903[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
      f2903[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
      f2903[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
      f2903[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
      f2903[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
      f2903[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
      int var3 = new Random(-320545385256502916L).nextInt();
      f2900 = 1413211697 ^ var3;
   }

   public static String mycowhgzyu(byte[] var0, int var1) {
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
      String var29 = f2902;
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

   private static byte[] m3057() {
      return new byte[0];
   }

   private static int m3058(int var0, int var1) {
      return var0 ^ var1;
   }
}
