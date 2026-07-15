package a.modules.impl.movement;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.entity.EntityPlayerSP;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C263 extends C72 {
   private final C52 f1529;
   private static int f1530;
   private transient int f1531;
   private static String f1532 = ByteBuffer.wrap(m1317()).asCharBuffer().toString();
   private static String[] f1533 = new String[17];

   public C263() {
      int var23 = 1850088070;
      C16 var3 = C16.MOVEMENT;
      super("Spider", var3, "Climbs you up walls like a spider");
      m1318(var23, 2009615206);
      var23 = 428757472;
      this.f1531 = 997054703 ^ f1530;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23)) {
            case 25405228:
               var23 = 1279155153;
            case 1932293057:
               var23 = 1380368354 ^ var23;
               String[] var18 = new String[]{"Vanilla", "Verus"};
               C52 var11 = new C52("Mode", "Vanilla", var18);
               this.f1529 = var11;
               var23 = 197009939 ^ var23;
               C41[] var13 = new C41[1];
               C52 var17 = this.f1529;
               var13[0] = var17;
               this.addSettings(var13);
               int var10000 = 1788806473 ^ var23;
               return;
            case 1712598185:
               break;
            case 2091572840:
            default:
               throw new IllegalAccessException();
         }
      }
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var45;
      label347: {
         label357: {
            label317: {
               label316: {
                  label315: {
                     var45 = 193440507;
                     label314:
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1547524056) {
                        var45 = 1825614080;
                        String var37 = this.f1529.getMode();
                        this.setSuffix(var37);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1720010755) {
                           break label315;
                        }

                        var45 = 169294600;
                        if (!mc.thePlayer.isCollidedHorizontally) {
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                                 case 59574344:
                                 case 535452874:
                                    return;
                                 case 1031843584:
                                    break;
                                 case 2067940077:
                                 default:
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1617463823) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 995571629);

                                    throw new IOException("double");
                              }
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1354356800) {
                           break label316;
                        }

                        var45 = 1173287701;
                        if (!mc.thePlayer.onGround) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 796367018) {
                              break label347;
                           }

                           var45 = 565680510;
                           if (mc.thePlayer.isCollidedVertically) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 230476785) {
                                 return;
                              }
                              break label314;
                           }

                           label309:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                                 case 22255827:
                                    var45 = 2049626225;
                                    break label309;
                                 case 1392731213:
                                    break;
                                 case 1566049185:
                                 default:
                                    break label317;
                                 case 1586351615:
                                    break label309;
                              }
                           }
                        } else {
                           var45 = m1318(var45, 1069818724);
                        }

                        byte var5;
                        String var4 = this.f1529.getMode();
                        var5 = (byte)(-2049626226 ^ var45);
                        label299:
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4.hashCode() ^ var45)) {
                           case 93774414:
                              var45 ^= 512828196;
                              String var38 = lmrcdlmxkv(m1316(), var45);
                              if (var4.equals(var38) != (1690039125 ^ var45)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 635411115) {
                                    break label347;
                                 }

                                 var45 ^= 215354875;
                                 var5 = (byte)(1752039087 ^ var45);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1131410803) {
                                    break label314;
                                 }

                                 var45 ^= 967833894;
                                 break;
                              } else {
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                                       case 53232591:
                                          var45 ^= 897184989;
                                          break label299;
                                       case 642474985:
                                          break;
                                       case 1584144899:
                                          break label299;
                                       case 1998769187:
                                       default:
                                          break label357;
                                    }
                                 }
                              }
                           case 96192278:
                              var45 = m1318(var45, 1159219887);
                              String var42 = lmrcdlmxkv(m1315(), var45);
                              if (var4.equals(var42) != (1060281054 ^ var45)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -107686159) {
                                    break label314;
                                 }

                                 var45 ^= 1073667407;
                                 var5 = (byte)(13387665 ^ var45);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 107101320) {
                                    break label357;
                                 }

                                 label276:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                                       case 12551131:
                                          var45 ^= 859744559;
                                          break label276;
                                       case 188175882:
                                          break;
                                       case 640494840:
                                       default:
                                          break label315;
                                       case 1606651565:
                                          break label276;
                                    }
                                 }

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45) != 78028130) {
                                       throw null;
                                    }

                                    throw new IOException();
                                 } catch (IOException var47) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var45)) {
                                       case -1617463823:
                                          var45 ^= 935970250;
                                          break;
                                       case -593242336:
                                          var45 = m1318(var45, 531583376);
                                          break;
                                       default:
                                          throw new IOException("Error in hash");
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 567892896) {
                                    break label314;
                                 }

                                 var45 = m1318(var45, 1442393340);
                                 break;
                              } else {
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                                       case 175256380:
                                          var45 ^= 1861262678;
                                       case 245045759:
                                          break label299;
                                       case 819975633:
                                          break;
                                       case 1488176568:
                                       default:
                                          break label347;
                                    }
                                 }
                              }
                           default:
                              label291:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                                    case 213027312:
                                       var45 ^= 736679929;
                                       break label291;
                                    case 630092167:
                                       break;
                                    case 886641192:
                                       break label291;
                                    case 1071823109:
                                    default:
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1992489296) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (677214015 ^ var45));

                                       int var10000 = 1626873644 ^ var45;
                                       throw new RuntimeException("double");
                                 }
                              }
                        }

                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var5 ^ var45)) {
                           case 241680213:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                                    case 144636369:
                                    default:
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -782859381) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (968909152 ^ var45));

                                       int var67 = 815563134 ^ var45;
                                       throw new IOException("double");
                                    case 241680213:
                                       var45 ^= 190210968;
                                    case 915693186:
                                       mc.thePlayer.jump();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -727506814) {
                                          break label317;
                                       }

                                       var45 = 1789867128 ^ var45;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -2116385983) {
                                          var45 = m1318(var45, 120629517);

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45) != 178717752) {
                                                throw null;
                                             }

                                             throw new IOException();
                                          } catch (IOException var46) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var45)) {
                                                case -1201681623:
                                                   var45 = 949823687 ^ var45;
                                                   break;
                                                case 1992489296:
                                                   var45 = m1318(var45, 21925512);
                                                   break;
                                                default:
                                                   throw new IllegalAccessException("Error in hash");
                                             }
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 2092338448) {
                                             int var65 = 1462100531 ^ var45;
                                             return;
                                          }
                                          break label347;
                                       }
                                       break label316;
                                    case 519451179:
                                 }
                              }
                           case 241680219:
                              var45 = 127857459 ^ var45;
                              int var27 = mc.thePlayer.ticksExisted;
                              byte var39 = (byte)(1448932536 ^ var45);
                              if (var27 % var39 != (1448932539 ^ var45)) {
                                 int var61 = 250595114 ^ var45;
                                 return;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1293441574) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1293441574) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (1836922728 ^ var45));

                                 int var60 = 1518465706 ^ var45;
                                 throw new IOException("double");
                              }

                              var45 = 1998123932 ^ var45;
                              EntityPlayerSP var30 = mc.thePlayer;
                              var30.motionY = 0.42F;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 169883961) {
                                 int var59 = 2046244022 ^ var45;
                                 return;
                              }
                              break label315;
                           default:
                              m1318(var45, 158413849);
                              return;
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1547524056) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1587043077 ^ var45)) {
                           int var51 = 1225864166 ^ var45;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 230476785 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1882396492 ^ var45)) {
                              var51 = 109365314 ^ var45;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 567892896 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1234233937 ^ var45)) {
                                 var51 = 1950174147 ^ var45;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -107686159 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (101126922 ^ var45)) {
                                    var51 = 1446366896 ^ var45;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1131410803
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1847284372 ^ var45)) {
                                       var51 = 2051288960 ^ var45;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -593242336
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1972370745 ^ var45)) {
                                          var51 = 1248954740 ^ var45;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 285446393
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1991487769 ^ var45)) {
                                             var51 = 2084070071 ^ var45;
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

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 169883961) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1837813749 ^ var45)) {
                        int var71 = 2046097137 ^ var45;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1720010755 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (627748013 ^ var45)) {
                           var71 = 1963314312 ^ var45;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1354356800) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (817368452 ^ var45)) {
                     int var68 = 1401670378 ^ var45;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -2116385983 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1167136408 ^ var45)) {
                        var68 = 1066993584 ^ var45;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1911538622 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1296422691 ^ var45)) {
                           var68 = 2071761759 ^ var45;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -727506814) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (1074932284 ^ var45));

            int var66 = 36230719 ^ var45;
            throw new IOException("double");
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 107101320) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (220997888 ^ var45));

         int var58 = 1236383678 ^ var45;
         throw new IOException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 796367018) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (56465501 ^ var45)) {
            int var62 = 1367352166 ^ var45;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 635411115 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (457962238 ^ var45)) {
               var62 = 949866683 ^ var45;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 2092338448 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (677000701 ^ var45)) {
                  var62 = 529894941 ^ var45;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   static {
      f1533[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
      f1533[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
      f1533[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
      f1533[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
      f1533[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
      f1533[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
      f1533[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
      f1533[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
      f1533[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
      f1533[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
      f1533[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
      f1533[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
      f1533[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
      f1533[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
      f1533[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
      f1533[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
      f1533[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
      int var3 = new Random(4372907906951969269L).nextInt();
      f1530 = -339125959 ^ var3;
   }

   public static String lmrcdlmxkv(byte[] var0, int var1) {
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
      String var29 = f1532;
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

   private static byte[] m1315() {
      return new byte[]{0, 0, 0, 7, 0, 0, 0, 0};
   }

   private static byte[] m1316() {
      return new byte[]{0, 0, 0, 5, 0, 0, 0, 7};
   }

   private static byte[] m1317() {
      return new byte[]{49, 102, 54, 81, 50, 86, 49, 89, 53, 88, 49, 92, 54, 81, 49, 96, 57, 85, 48, 65, 57, 68, 50, 70};
   }

   private static int m1318(int var0, int var1) {
      return var0 ^ var1;
   }
}
