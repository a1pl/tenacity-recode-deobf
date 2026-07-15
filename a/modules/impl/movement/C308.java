package a.modules.impl.movement;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C308 extends C72 {
   private final C295 f1821;
   private final C295 f1822;
   private final C60 f1823;
   private final C311 f1824;
   private static int f1825;
   private transient int f1826;
   private static byte[] f1827 = m1729();
   private static String[] f1828 = new String[15];

   public C308() {
      C16 var3 = C16.MOVEMENT;
      super("AutoHeadHitter", var3, "Automatically jumps when there is a block above you");
      int var40 = 973944681;
      this.f1826 = 891675020 ^ f1825;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var40)) {
            case 7971158:
               var40 = 1346420488;
            case 1580505990:
               var40 = 705888931 ^ var40;
               C295 var17 = new C295("Only while jumping", true);
               this.f1821 = var17;
               C295 var18 = new C295("Ignore if sneaking", true);
               this.f1822 = var18;
               var40 = 1698993094 ^ var40;
               C60 var19 = new C60("Jumps per second", 10.0, 1.0, 20.0, 1.0);
               this.f1823 = var19;
               var40 = 1819322559 ^ var40;
               C311 var20 = new C311();
               this.f1824 = var20;
               var40 = 410008400 ^ var40;
               C41[] var22 = new C41[3];
               C295 var33 = this.f1821;
               var22[0] = var33;
               C295 var35 = this.f1822;
               var22[1] = var35;
               C60 var37 = this.f1823;
               var22[2] = var37;
               this.addSettings(var22);
               int var10000 = 611243472 ^ var40;
               return;
            case 1513520284:
            default:
               throw new RuntimeException();
            case 1776541901:
         }
      }
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var42;
      label188: {
         var42 = 1129979810;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 449903890) {
            var42 = 1442212258;
            if (var1.isPre()) {
               label185:
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1347203822) {
                  var42 = 11254918;
                  if (this.f1821.isEnabled()) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 90039344) {
                        break label188;
                     }

                     var42 = 404934475;
                     if (!mc.gameSettings.keyBindJump.isKeyDown()) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                              case 247687555:
                              case 1139390483:
                                 return;
                              case 601847615:
                                 break;
                              case 603812323:
                              default:
                                 break label185;
                           }
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1055491496) {
                        break label188;
                     }

                     var42 = 1368606852;
                  } else {
                     var42 = 1368606852;
                  }

                  C295 var15 = this.f1822;
                  label178:
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1936047070) {
                     var42 ^= 1302047178;
                     if (var15.isEnabled() != (470344014 ^ var42)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -532215184) {
                           break label188;
                        }

                        var42 ^= 207915996;
                        if (mc.thePlayer.isSneaking() != (275540626 ^ var42)) {
                           int var10000 = 1644681722 ^ var42;
                           return;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -2090642288) {
                           break label178;
                        }

                        var42 ^= 482376218;
                     } else {
                        var42 = m1730(var42, 279245254);
                     }

                     if (mc.currentScreen != null) {
                        m1730(var42, 2127012832);
                        return;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1700824128) {
                        break label188;
                     }

                     var42 ^= 817329533;
                     if (mc.thePlayer.onGround == (1008428533 ^ var42)) {
                        m1730(var42, 1316017821);
                        return;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -522506327) {
                        var42 ^= 1450293459;
                        if (C287.isMoving() == (1785388326 ^ var42)) {
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                                 case 173588647:
                                    return;
                                 case 237987347:
                                    int var45 = 402746958 ^ var42;
                                    return;
                                 case 1258844507:
                                    break;
                                 case 1977337084:
                                 default:
                                    break label188;
                              }
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1398204723) {
                           var42 ^= 954037237;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1782745446) {
                              var42 ^= 103049984;
                              if (this.m1728() != (1418970579 ^ var42)) {
                                 var42 ^= 956396178;
                                 C311 var29 = this.f1824;
                                 double var39 = this.f1823.getValue();
                                 double var35 = 1000.0 / var39;
                                 if (var29.hasTimeElapsed(var35) == (1838331713 ^ var42)) {
                                    m1730(var42, 328253195);
                                    return;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1821751819) {
                                    var42 ^= 1420318026;
                                    mc.thePlayer.jump();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -908652455) {
                                       var42 ^= 1878912283;
                                       this.f1824.reset();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1237813118) {
                                          int var44 = 684001114 ^ var42;
                                          return;
                                       }
                                    }
                                 }
                                 break label188;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1533137254) {
                                 int var43 = 653817531 ^ var42;
                                 return;
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               label165:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                     case 109918559:
                     case 1833036438:
                        return;
                     case 1299721344:
                     default:
                        break label165;
                     case 1833595991:
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1936047070) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (842984990 ^ var42)) {
               int var54 = 268920917 ^ var42;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1347203822 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1652097779 ^ var42)) {
                  var54 = 1107330901 ^ var42;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1782745446 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1408170508 ^ var42)) {
                     var54 = 231139764 ^ var42;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1398204723 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (2044176487 ^ var42)) {
                        var54 = 1118080822 ^ var42;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1533137254 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1627584952 ^ var42)) {
                           var54 = 867203761 ^ var42;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1822581949 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1547402358 ^ var42)) {
                              var54 = 933508775 ^ var42;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 449903890 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1552455450 ^ var42)) {
                                 var54 = 948877135 ^ var42;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -522506327 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (186067747 ^ var42)) {
                                    var54 = 2001741011 ^ var42;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -2090642288
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (308132962 ^ var42)) {
                                       var54 = 490212084 ^ var42;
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
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 90039344) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1879100626 ^ var42)) {
            int var46 = 2015451070 ^ var42;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -908652455 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (87831335 ^ var42)) {
               var46 = 1227356302 ^ var42;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1821751819 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (904185017 ^ var42)) {
                  var46 = 70051942 ^ var42;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1237813118 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1326448715 ^ var42)) {
                     var46 = 1034094458 ^ var42;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -267369901 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1001256631 ^ var42)) {
                        var46 = 1570356059 ^ var42;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -532215184 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1352063862 ^ var42)) {
                           var46 = 268602241 ^ var42;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1055491496 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1198961445 ^ var42)) {
                              var46 = 56706845 ^ var42;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1700824128 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1972939145 ^ var42)) {
                                 var46 = 2136579713 ^ var42;
                                 throw new IllegalAccessException("double");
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

   private boolean m1728() {
      int var45;
      label158: {
         var45 = 1418161443;
         label133:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1539610342) {
            var45 = 722669168;
            double var25 = Math.floor(mc.thePlayer.posX);
            int var31 = (int)mc.thePlayer.posY;
            byte var4 = 2;
            double var33 = var31 + var4;
            double var38 = Math.floor(mc.thePlayer.posZ);
            BlockPos var1 = new BlockPos(var25, var33, var38);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1486386049) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1486386049) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 87835310);

               throw new RuntimeException("double");
            }

            label154: {
               var45 = 457502929;
               WorldClient var8 = mc.theWorld;
               if (!var8.isBlockFullCube(var1)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -634943864) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -634943864) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 294076020);

                     throw new IllegalAccessException("double");
                  }

                  var45 = 375693113;
                  WorldClient var11 = mc.theWorld;
                  boolean var27 = false;
                  if (!var11.isBlockNormalCube(var1, var27)) {
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                           case 191029786:
                              var45 = 204614786;
                              break label154;
                           case 546606835:
                           default:
                              break label158;
                           case 609913477:
                              break label154;
                           case 1439693100:
                        }
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1289422392) {
                     break label158;
                  }

                  var45 = 517568039;
               } else {
                  var45 = 517568039;
               }

               WorldClient var14 = mc.theWorld;
               Block var16 = var14.getBlockState(var1).getBlock();
               Block var21 = Blocks.air;
               if (var16 != var21) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -154422984) {
                     break label158;
                  }

                  var45 = 81440963 ^ var45;
                  byte var55 = (byte)(436455141 ^ var45);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -803326176) {
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                           case 40323930:
                              var45 ^= 1886598197;
                           case 761427052:
                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45) != 238730244) {
                                    throw null;
                                 }

                                 throw new RuntimeException();
                              } catch (RuntimeException var42) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var45)) {
                                    case -1449600640:
                                       var45 = 940891779 ^ var45;
                                       break;
                                    case 1401394827:
                                       var45 = m1730(var45, 1196898146);
                                       break;
                                    default:
                                       throw new IOException("Error in hash");
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1765682585) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1765682585) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (1158879458 ^ var45));

                                    int var50 = 143830024 ^ var45;
                                    throw new RuntimeException("double");
                                 }

                                 m1730(var45, 1698186549);
                                 return (boolean)var55;
                              }
                           case 519773625:
                              break;
                           case 2050660433:
                           default:
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1090257970) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (515734654 ^ var45));

                              int var49 = 1666543862 ^ var45;
                              throw new RuntimeException("double");
                        }
                     }
                  }
                  break label133;
               }

               var45 ^= 317414053;
            }

            byte var17 = (byte)(204614786 ^ var45);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1636918288) {
               int var10000 = 1143843844 ^ var45;
               return (boolean)var17;
            }
            break label158;
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -803326176) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (192346649 ^ var45)) {
               int var47 = 2078914951 ^ var45;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1539610342 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (2124973057 ^ var45)) {
                  var47 = 1233750331 ^ var45;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1401394827) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (365425265 ^ var45)) {
            int var51 = 87122033 ^ var45;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -154422984 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (163019038 ^ var45)) {
               var51 = 282584036 ^ var45;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1636918288 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (634144021 ^ var45)) {
                  var51 = 1171722986 ^ var45;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1289422392 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (2144181557 ^ var45)) {
                     var51 = 523997719 ^ var45;
                     throw new IOException();
                  }
               }
            }
         }
      }
   }

   static {
      f1828[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
      f1828[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
      f1828[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
      f1828[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
      f1828[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
      f1828[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
      f1828[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
      f1828[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
      f1828[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
      f1828[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
      f1828[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
      f1828[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
      f1828[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
      f1828[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
      f1828[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
      int var3 = new Random(632605835454641250L).nextInt();
      f1825 = 1507550769 ^ var3;
   }

   public static String izuclwqtut(byte[] var0, int var1) {
      byte[] var8 = Integer.toString(var1).getBytes();
      int var9 = 0;

      while (true) {
         int var17 = var0.length;
         if (var9 >= var17) {
            Charset var5 = StandardCharsets.UTF_16;
            return new String(var0, var5);
         }

         byte var20 = var0[var9];
         int var33 = var8.length;
         int var30 = var9 % var33;
         byte var27 = var8[var30];
         byte var22 = (byte)(var20 ^ var27);
         var0[var9] = var22;
         byte var23 = var0[var9];
         byte[] var28 = f1827;
         int var35 = f1827.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m1729() {
      return new byte[]{
         10,
         19,
         119,
         54,
         64,
         107,
         33,
         53,
         105,
         87,
         41,
         1,
         115,
         2,
         63,
         97,
         126,
         100,
         46,
         29,
         106,
         114,
         111,
         90,
         60,
         26,
         94,
         51,
         109,
         14,
         42,
         53,
         78,
         15,
         54,
         27,
         104,
         54,
         1,
         105,
         45,
         59,
         30,
         36,
         48,
         74,
         20,
         112,
         36,
         37,
         80,
         21,
         108,
         127,
         45,
         72,
         117,
         23,
         13,
         79,
         34,
         97,
         30,
         97,
         123,
         99,
         61,
         109,
         88,
         10,
         49,
         87,
         76,
         107,
         68,
         122,
         24,
         110,
         94,
         33
      };
   }

   private static int m1730(int var0, int var1) {
      return var0 ^ var1;
   }
}
