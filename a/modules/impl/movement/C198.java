package a.modules.impl.movement;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.play.client.C03PacketPlayer;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C198 extends C72 {
   private final C52 f1129;
   private final C60 f1130;
   private final C60 f1131;
   private boolean f1132;
   private final C311 f1133;
   public static boolean isStepping;
   private static int f1134;
   private transient int f1135;
   private static String[] f1136 = new String[15];

   public C198() {
      int var54 = 1825700389;
      C16 var3 = C16.MOVEMENT;
      super("Step", var3, "step up blocks");
      m1005(var54, 2080668074);
      this.f1135 = 1672050672 ^ f1134;
      String[] var38 = new String[]{"Vanilla", "NCP", "Full Jump Packets"};
      C52 var16 = new C52("Mode", "Vanilla", var38);
      this.f1129 = var16;
      C60 var17 = new C60("Height", 1.0, 10.0, 1.0, 0.5);
      this.f1130 = var17;
      C60 var18 = new C60("Timer", 1.0, 2.0, 0.1, 0.1);
      this.f1131 = var18;
      C311 var19 = new C311();
      this.f1133 = var19;
      C41[] var21 = new C41[3];
      C52 var33 = this.f1129;
      var21[0] = var33;
      C60 var35 = this.f1130;
      var21[1] = var35;
      C60 var37 = this.f1131;
      var21[2] = var37;
      this.addSettings(var21);
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var44 = 1557943592;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -421353150) {
         label245: {
            label246: {
               label226: {
                  var44 = 95766002;
                  String var28 = this.f1129.getMode();
                  this.setSuffix(var28);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 766128016) {
                     var44 = 292341863;
                     if (mc.thePlayer.onGround) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1956232392) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1956232392) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 424934844);

                           throw new RuntimeException("double");
                        }

                        var44 = 255053692;
                        float var9 = mc.thePlayer.stepHeight;
                        float var32 = this.f1130.getValue().floatValue();
                        if (var9 != var32) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 2040429536) {
                              break label245;
                           }

                           var44 = 527143453;
                           EntityPlayerSP var12 = mc.thePlayer;
                           float var36 = this.f1130.getValue().floatValue();
                           var12.stepHeight = var36;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -77819672) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -77819672) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1843916410);

                              throw new IllegalAccessException("double");
                           }

                           label201:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                                 case 216036467:
                                    var44 = 375172792;
                                 case 725805466:
                                    break label201;
                                 case 1297910541:
                                    break;
                                 case 1582912260:
                                 default:
                                    break label245;
                              }
                           }

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44) != 190022872) {
                                 throw null;
                              }

                              throw new IllegalAccessException();
                           } catch (IllegalAccessException var45) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var44)) {
                                 case -1293584960:
                                    var44 = 419741250 ^ var44;
                                    break;
                                 case 939228921:
                                    var44 = 698842917 ^ var44;
                                    break;
                                 default:
                                    throw new RuntimeException("Error in hash");
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 2059438032) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 2059438032) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (1883152269 ^ var44));

                                 int var10000 = 1867505429 ^ var44;
                                 throw new IllegalAccessException("double");
                              }

                              var44 = m1005(var44, 520491792);
                           }
                        } else {
                           var44 = m1005(var44, 527289494);
                        }
                     } else {
                        label194:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                              case 29545771:
                                 var44 = 182427383;
                                 break label194;
                              case 373813342:
                                 break;
                              case 878700601:
                              default:
                                 break label226;
                              case 1579404556:
                                 break label194;
                           }
                        }

                        float var23 = mc.thePlayer.stepHeight;
                        float var63;
                        if (((var63 = var23 - 0.625F) == 0.0F ? 0 : (var63 < 0.0F ? -1 : 1)) != (182427383 ^ var44)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1459419064) {
                              break label246;
                           }

                           var44 ^= 68510470;
                           EntityPlayerSP var26 = mc.thePlayer;
                           var26.stepHeight = 0.625F;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1985474440) {
                              break label226;
                           }

                           var44 = 513080859 ^ var44;
                        } else {
                           var44 = m1005(var44, 444701981);
                        }
                     }

                     C311 var14 = this.f1133;
                     if (var14.hasTimeElapsed(20L) == (274596842 ^ var44)) {
                        int var62 = 2054180914 ^ var44;
                        return;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -2098192560) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -2098192560) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (1176360281 ^ var44));

                        int var61 = 613798346 ^ var44;
                        throw new IOException("double");
                     }

                     var44 = 1868544851 ^ var44;
                     if (this.f1132 == (2130819257 ^ var44)) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                              case 78243981:
                                 return;
                              case 101919463:
                                 int var60 = 355461985 ^ var44;
                                 return;
                              case 263929978:
                                 break;
                              case 734894753:
                              default:
                                 break label246;
                           }
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -133315125) {
                        var44 ^= 1912391548;
                        C240.release(this);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 2011954728) {
                           var44 ^= 496840890;
                           byte var39 = (byte)(325078911 ^ var44);
                           this.f1132 = (boolean)var39;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1694336008) {
                              var44 ^= 1295191645;
                              isStepping = (boolean)((byte)(1582514466 ^ var44));
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -224786158) {
                                 int var58 = 880612090 ^ var44;
                                 return;
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -133315125) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1607726568 ^ var44)) {
                        int var52 = 2132888224 ^ var44;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 766128016 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (205468118 ^ var44)) {
                           var52 = 1791600684 ^ var44;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -224786158 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (833463589 ^ var44)) {
                              var52 = 1792794274 ^ var44;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1366466243 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1074606848 ^ var44)) {
                                 var52 = 1894200518 ^ var44;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 2011954728 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1576687820 ^ var44)
                                    )
                                  {
                                    var52 = 938239927 ^ var44;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1694336008
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (517842039 ^ var44)) {
                                       var52 = 1899464654 ^ var44;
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
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1985474440) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (688828283 ^ var44));

               int var51 = 2009629430 ^ var44;
               throw new RuntimeException("double");
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1459419064) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (1771869575 ^ var44));

            int var59 = 448254397 ^ var44;
            throw new RuntimeException("double");
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 2040429536) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (212219469 ^ var44));

         int var50 = 1803946892 ^ var44;
         throw new IOException("double");
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1293584960) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 2063820748
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -421353150
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 354068669
         );

         throw new IllegalAccessException("double");
      }
   }

   @Override
   public void onStepConfirmEvent(C347 var1) {
      int var166;
      label519: {
         label518: {
            label517: {
               label516: {
                  label567: {
                     label514: {
                        label513: {
                           label512: {
                              label538: {
                                 var166 = 1986894291;
                                 label463:
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == -1284714853) {
                                    var166 = 1067938544;
                                    double var22 = mc.thePlayer.getEntityBoundingBox().minY;
                                    double var90 = mc.thePlayer.posY;
                                    double var11 = var22 - var90;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -46426239) {
                                       break label538;
                                    }

                                    var166 = 438404963;
                                    if (!(var11 > 0.625)) {
                                       return;
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -787727592) {
                                       break label512;
                                    }

                                    var166 = 278754804;
                                    if (!(var11 <= 1.5)) {
                                       return;
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -2064928864) {
                                       break label513;
                                    }

                                    var166 = 1404134141;
                                    if (mc.thePlayer.onGround) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -1651828758) {
                                          break label567;
                                       }

                                       var166 = 277438278;
                                       float var79 = this.f1131.getValue().floatValue();
                                       byte var96 = 100;
                                       C240.request(this, var79, var96);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -2075461072) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -2075461072) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 951334570);

                                          throw new RuntimeException("double");
                                       }

                                       var166 = 610840963;
                                       this.f1133.reset();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 591760409) {
                                          break label516;
                                       }

                                       var166 = 2028239095;
                                       boolean var80 = true;
                                       this.f1132 = var80;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -953956421) {
                                          break label517;
                                       }

                                       var166 = 1135798559;
                                       isStepping = true;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 496453882) {
                                          break label538;
                                       }

                                       byte var14;
                                       var166 = 1789970332;
                                       String var13 = this.f1129.getMode();
                                       var14 = -1;
                                       int var45 = var13.hashCode();
                                       label505:
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45 ^ var166)) {
                                          case 122429054:
                                             label481:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var166)) {
                                                   case 246867982:
                                                      var166 = 1467605475;
                                                      break label481;
                                                   case 521153194:
                                                      break;
                                                   case 755877927:
                                                   default:
                                                      break label567;
                                                   case 1564647955:
                                                      break label481;
                                                }
                                             }

                                             String var81 = srqmzflxoy(m1003(), m1002(), var166);
                                             if (var13.equals(var81) != (1467605475 ^ var166)) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -1144058086) {
                                                   break label567;
                                                }

                                                var166 ^= 834663823;
                                                var14 = (byte)(1724257389 ^ var166);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 909157219) {
                                                   break label519;
                                                }

                                                var166 ^= 1383385208;
                                             } else {
                                                var166 = m1005(var166, 1674264055);
                                             }
                                             break;
                                          case 246995986:
                                             label503:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var166)) {
                                                   case 246867982:
                                                      var166 = 2074667857;
                                                      break label503;
                                                   case 879129771:
                                                      break;
                                                   case 1056387353:
                                                   default:
                                                      break label512;
                                                   case 1668672242:
                                                      break label503;
                                                }
                                             }

                                             String var88 = srqmzflxoy(m1004(), m1002(), var166);
                                             if (var13.equals(var88) != (2074667857 ^ var166)) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -582526325) {
                                                   break label513;
                                                }

                                                var166 ^= 1962776862;
                                                var14 = (byte)(257258063 ^ var166);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 2058064504) {
                                                   break label514;
                                                }

                                                label488:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var166)) {
                                                      case 229999148:
                                                         var166 ^= 537892915;
                                                      case 299338181:
                                                         break label488;
                                                      case 1564830941:
                                                      default:
                                                         break label519;
                                                      case 2005312590:
                                                   }
                                                }

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var166) != 197134602) {
                                                      throw null;
                                                   }

                                                   throw new RuntimeException();
                                                } catch (RuntimeException var163) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var166)) {
                                                      case -553316103:
                                                         var166 = m1005(var166, 2036909235);
                                                         break;
                                                      case 2060932065:
                                                         var166 = m1005(var166, 1842515152);
                                                         break;
                                                      default:
                                                         throw new IllegalAccessException("Error in hash");
                                                   }
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 339948898) {
                                                   break label516;
                                                }

                                                var166 = m1005(var166, 1983560376);
                                                break;
                                             } else {
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var166)) {
                                                      case 73880814:
                                                      default:
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -1445349640) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != (1772122892 ^ var166));

                                                         int var174 = 274081205 ^ var166;
                                                         throw new IllegalAccessException("double");
                                                      case 261569604:
                                                         var166 ^= 1327118149;
                                                      case 1227213942:
                                                         break label505;
                                                      case 1533292683:
                                                   }
                                                }
                                             }
                                          default:
                                             var166 = m1005(var166, 1577196424);
                                       }

                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14 ^ var166)) {
                                          case 102416084:
                                             var166 ^= 1074318780;
                                             double[] var51 = new double[(byte)(1958351274 ^ var166)];
                                             byte var97 = (byte)(1958351272 ^ var166);
                                             var51[var97] = 0.41999998688698;
                                             byte var98 = (byte)(1958351273 ^ var166);
                                             var51[var98] = 0.7531999805212;
                                             double[] var15 = var51;
                                             int var16 = var51.length;
                                             int var17 = (byte)(1958351272 ^ var166);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -1513059005) {
                                                break label567;
                                             }

                                             for (var166 = 1252945458 ^ var166; var17 < var16; var166 = 1760020325 ^ var166) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -257688367) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -257688367) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != (1970668767 ^ var166));

                                                   int var185 = 145874279 ^ var166;
                                                   throw new IOException("double");
                                                }

                                                var166 = 141881424 ^ var166;
                                                double var18 = var15[var17];
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -1291551151) {
                                                   break label518;
                                                }

                                                var166 = 1383581018 ^ var166;
                                                NetHandlerPlayClient var61 = mc.thePlayer.sendQueue;
                                                double var111 = mc.thePlayer.posX;
                                                double var134 = mc.thePlayer.posY;
                                                double var136 = var134 + var18;
                                                double var146 = mc.thePlayer.posZ;
                                                byte var10 = (byte)(1679248016 ^ var166);
                                                C03PacketPlayer.C04PacketPlayerPosition var84 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                   var111, var136, var146, (boolean)var10
                                                );
                                                var61.addToSendQueue(var84);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 549082243) {
                                                   break label463;
                                                }

                                                var166 = 97349098 ^ var166;
                                                var17 += 1641686907 ^ var166;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 248593363) {
                                                   break label538;
                                                }

                                                label432:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var166)) {
                                                      case 20173038:
                                                         break label432;
                                                      case 227986854:
                                                         var166 ^= 1553187735;
                                                         break label432;
                                                      case 828194820:
                                                         break;
                                                      case 1395226358:
                                                      default:
                                                         break label513;
                                                   }
                                                }

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var166) != 113186498) {
                                                      throw null;
                                                   }

                                                   throw new RuntimeException();
                                                } catch (RuntimeException var165) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var166)) {
                                                      case -469975440:
                                                         var166 = m1005(var166, 1250701105);
                                                         break;
                                                      case -363911319:
                                                         var166 = m1005(var166, 1807375378);
                                                         break;
                                                      default:
                                                         throw new IllegalAccessException("Error in hash");
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -1214396422) {
                                                      break label517;
                                                   }
                                                }
                                             }

                                             label410:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var166)) {
                                                   case 138905902:
                                                      var166 ^= 1728620703;
                                                      break label410;
                                                   case 251737159:
                                                   default:
                                                      break label516;
                                                   case 1184444739:
                                                      break label410;
                                                   case 1922148245:
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -924403670) {
                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -1516838751) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (1821844177 ^ var166)) {
                                                      int var186 = 2056522993 ^ var166;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == -924403670
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (1324122291 ^ var166)) {
                                                         var186 = 1427328777 ^ var166;
                                                         throw new RuntimeException("double");
                                                      }
                                                   }
                                                }
                                             }

                                             var166 = m1005(var166, 1346407094);

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var166) != 35847382) {
                                                   throw null;
                                                }

                                                throw new RuntimeException();
                                             } catch (RuntimeException var162) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var166)) {
                                                   case 1256385944:
                                                      var166 = 674759642 ^ var166;
                                                      break;
                                                   case 1673308984:
                                                      var166 = m1005(var166, 756271886);
                                                      break;
                                                   default:
                                                      throw new IOException("Error in hash");
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == 186839881) {
                                                m1005(var166, 761056659);
                                                return;
                                             }
                                             break label538;
                                          case 102416090:
                                             var166 = m1005(var166, 1800682802);
                                             double[] var63 = new double[(byte)(1608966446 ^ var166)];
                                             byte var99 = (byte)(1608966438 ^ var166);
                                             var63[var99] = 0.41999998688698;
                                             byte var100 = (byte)(1608966439 ^ var166);
                                             var63[var100] = 0.7531999805212;
                                             byte var101 = (byte)(1608966436 ^ var166);
                                             var63[var101] = 1.00133597911214;
                                             byte var102 = (byte)(1608966437 ^ var166);
                                             var63[var102] = 1.16610926093821;
                                             byte var103 = (byte)(1608966434 ^ var166);
                                             var63[var103] = 1.24918707874468;
                                             byte var104 = (byte)(1608966435 ^ var166);
                                             var63[var104] = 1.24918707874468;
                                             byte var105 = (byte)(1608966432 ^ var166);
                                             var63[var105] = 1.1707870772188;
                                             byte var106 = (byte)(1608966433 ^ var166);
                                             var63[var106] = 1.0155550727022;
                                             double[] var155 = var63;
                                             int var156 = var63.length;
                                             int var157 = (byte)(1608966438 ^ var166);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -13170382) {
                                                break label517;
                                             }

                                             for (var166 = 1747875823 ^ var166; var157 < var156; var166 = m1005(var166, 88265513)) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -1102793143) {
                                                   break label518;
                                                }

                                                var166 = 1509956565 ^ var166;
                                                double var158 = var155[var157];
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 1849977059) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 1849977059) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != (1626801992 ^ var166));

                                                   int var179 = 1565609367 ^ var166;
                                                   throw new IOException("double");
                                                }

                                                var166 = 1976223555 ^ var166;
                                                NetHandlerPlayClient var73 = mc.thePlayer.sendQueue;
                                                double var131 = mc.thePlayer.posX;
                                                double var140 = mc.thePlayer.posY;
                                                double var142 = var140 + var158;
                                                double var152 = mc.thePlayer.posZ;
                                                byte var154 = (byte)(402803295 ^ var166);
                                                C03PacketPlayer.C04PacketPlayerPosition var87 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                   var131, var142, var152, (boolean)var154
                                                );
                                                var73.addToSendQueue(var87);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -1072540936) {
                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 1256385944) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (1708411923 ^ var166)) {
                                                         int var177 = 281627519 ^ var166;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == -1072540936
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (1008877275 ^ var166)) {
                                                            var177 = 707037352 ^ var166;
                                                            throw new RuntimeException("double");
                                                         }
                                                      }
                                                   }
                                                }

                                                var166 = 752626828 ^ var166;
                                                var157 += 886990546 ^ var166;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -1494010215) {
                                                   break label538;
                                                }

                                                var166 = 568676364 ^ var166;

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var166) != 153268075) {
                                                      throw null;
                                                   }

                                                   throw new RuntimeException();
                                                } catch (RuntimeException var164) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var166)) {
                                                      case -1445349640:
                                                         var166 = m1005(var166, 665940799);
                                                         break;
                                                      case 1302859386:
                                                         var166 = 2067743791 ^ var166;
                                                         break;
                                                      default:
                                                         throw new IllegalAccessException("Error in hash");
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -1806553343) {
                                                      break label512;
                                                   }
                                                }
                                             }

                                             m1005(var166, 1005585715);
                                             return;
                                          default:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var166)) {
                                                   case 102416084:
                                                      int var176 = 948588526 ^ var166;
                                                      return;
                                                   case 526437346:
                                                   default:
                                                      break label517;
                                                   case 554335333:
                                                      break;
                                                   case 1720089055:
                                                      return;
                                                }
                                             }
                                       }
                                    }

                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var166)) {
                                          case 36174971:
                                          case 918550584:
                                             return;
                                          case 878088591:
                                             break;
                                          case 1696676911:
                                          default:
                                             break label514;
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 549082243) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (923758826 ^ var166)) {
                                       int var180 = 2007588814 ^ var166;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == 1640275920
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (1534018372 ^ var166)) {
                                          var180 = 2076363244 ^ var166;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == -1284714853
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (1974695825 ^ var166)) {
                                             var180 = 670175765 ^ var166;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -1494010215) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (537927890 ^ var166)) {
                                    int var204 = 952054679 ^ var166;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == 248593363
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (604911835 ^ var166)) {
                                       var204 = 1929272355 ^ var166;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == 186839881
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (936124020 ^ var166)) {
                                          var204 = 1811792279 ^ var166;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == -363911319
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (1351059174 ^ var166)) {
                                             var204 = 144322240 ^ var166;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == -46426239
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (1614326055 ^ var166)) {
                                                var204 = 2115331777 ^ var166;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == 496453882
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (1943460717 ^ var166)) {
                                                   var204 = 1174657891 ^ var166;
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
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -787727592) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (1168452743 ^ var166)) {
                                 int var202 = 438797128 ^ var166;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == -1806553343
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (1233409023 ^ var166)) {
                                    var202 = 828959336 ^ var166;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -582526325) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (477058471 ^ var166)) {
                              int var200 = 2123523273 ^ var166;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == -2064928864
                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (1849119636 ^ var166)) {
                                 var200 = 580304639 ^ var166;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 2058064504) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != (43301099 ^ var166));

                     int var10000 = 230380116 ^ var166;
                     throw new IOException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -1513059005) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (511402374 ^ var166)) {
                        int var196 = 340824963 ^ var166;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == -1651828758 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (1836788199 ^ var166)) {
                           var196 = 191952623 ^ var166;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == -469975440 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (1935798447 ^ var166)) {
                              var196 = 957497569 ^ var166;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == -1144058086
                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (1063112310 ^ var166)) {
                                 var196 = 269182717 ^ var166;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 591760409) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (82945998 ^ var166)) {
                     int var194 = 229407435 ^ var166;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == 339948898 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (946333721 ^ var166)) {
                        var194 = 1298983526 ^ var166;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -13170382) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (677197525 ^ var166)) {
                  int var188 = 1483280167 ^ var166;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == 1434860771 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (863163882 ^ var166)) {
                     var188 = 1074756778 ^ var166;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == -1214396422 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (446529388 ^ var166)) {
                        var188 = 1054285909 ^ var166;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == -953956421 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (1409980679 ^ var166)) {
                           var188 = 1335979369 ^ var166;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == -553316103 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (1716689596 ^ var166)) {
                              var188 = 776067637 ^ var166;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == 1673308984 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (33622323 ^ var166)) {
                                 var188 = 252350609 ^ var166;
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
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != -1102793143) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (1669922544 ^ var166)) {
               int var183 = 1858747457 ^ var166;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == -1291551151 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) == (1012413977 ^ var166)) {
                  var183 = 703735295 ^ var166;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != 909157219) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var166) != (389124512 ^ var166));

      int var175 = 2116643974 ^ var166;
      throw new IOException("double");
   }

   @Override
   public void onDisable() {
      int var7 = 1529919838;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -645543182) {
         var7 = 2135568696;
         EntityPlayerSP var3 = mc.thePlayer;
         var3.stepHeight = 0.625F;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -95319613) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -95319613) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 182972934);

            throw new IOException("double");
         }

         var7 = 749130917;
         super.onDisable();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1698080041) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1019449336) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (613772792 ^ var7)) {
            int var10000 = 390164919 ^ var7;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1698080041 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1573761468 ^ var7)) {
               var10000 = 233220645 ^ var7;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -645543182 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (649074088 ^ var7)) {
                  var10000 = 1745796202 ^ var7;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   static {
      f1136[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1136[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1136[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f1136[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f1136[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f1136[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f1136[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f1136[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1136[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1136[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1136[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f1136[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f1136[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f1136[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1136[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var3 = new Random(605469448100313129L).nextInt();
      f1134 = -1767026565 ^ var3;
   }

   public static String srqmzflxoy(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m1002() {
      return new byte[]{
         126,
         60,
         59,
         42,
         43,
         51,
         8,
         81,
         63,
         57,
         17,
         91,
         77,
         111,
         80,
         64,
         65,
         90,
         38,
         76,
         75,
         27,
         40,
         73,
         84,
         8,
         42,
         57,
         80,
         79,
         70,
         27,
         38,
         14,
         75,
         7,
         59,
         14,
         18,
         46,
         109,
         121,
         98,
         46,
         76,
         58,
         6,
         35,
         124,
         118,
         79,
         101,
         21,
         106,
         52,
         56,
         39,
         15,
         17,
         7,
         30,
         10,
         47,
         123,
         85,
         10,
         125,
         23,
         33,
         76,
         90,
         72,
         100,
         38,
         94,
         94,
         33,
         22,
         40,
         47,
         103,
         52,
         46,
         56,
         108,
         121,
         66,
         37,
         84,
         89,
         106,
         108,
         29
      };
   }

   private static byte[] m1003() {
      return new byte[]{
         -79, -9, 13, 91, 29, 118, 61, 9, 8, 96, 32, 79, 123, 18, 102, 5, 116, 3, 17, 9, 122, 15, 30, 46, 98, 89, 31, 110, 103, 17, 119, 74, 16, 77, 125, 68
      };
   }

   private static byte[] m1004() {
      return new byte[]{-78, -13, 12, 80, 29, 70, 63, 57};
   }

   private static int m1005(int var0, int var1) {
      return var1 ^ var0;
   }
}
