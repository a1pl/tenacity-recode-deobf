package a.modules.impl.movement;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.play.client.C03PacketPlayer;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C138 extends C72 {
   private final C52 f776;
   private final C60 f777;
   private static int f778;
   private transient int f779;
   private static byte[] f780 = m590();
   private static String[] f781 = new String[13];

   public C138() {
      int var38 = 1735192835;
      C16 var3 = C16.MOVEMENT;
      super("FastLadder", var3, "Climbs up ladders faster than normal");

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
            case 140735897:
            case 1714291755:
               this.f779 = 1400422213 ^ f778;
               String[] var28 = new String[]{"Motion", "Timer", "Position"};
               C52 var14 = new C52("Mode", "Motion", var28);
               this.f776 = var14;
               C60 var15 = new C60("Speed", 1.5, 5.0, 0.1, 0.01);
               this.f777 = var15;
               C41[] var17 = new C41[2];
               C52 var25 = this.f776;
               var17[0] = var25;
               C60 var27 = this.f777;
               var17[1] = var27;
               this.addSettings(var17);
               return;
            case 705190771:
               break;
            case 1467801483:
            default:
               throw new RuntimeException();
         }
      }
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var97;
      label543: {
         label492: {
            label491: {
               label490: {
                  label539: {
                     label488: {
                        label487: {
                           label540: {
                              label541: {
                                 label507: {
                                    var97 = 1987319203;
                                    label413:
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == -1281315557) {
                                       var97 = 664122238;
                                       String var41 = this.f776.getMode();
                                       this.setSuffix(var41);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 1018010609) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 1018010609) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 1633742986);

                                          throw new IllegalAccessException("double");
                                       }

                                       var97 = 834091316;
                                       if (mc.thePlayer.isOnLadder()) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -1917204063) {
                                             break label541;
                                          }

                                          byte var11;
                                          var97 = 100814332;
                                          String var10 = this.f776.getMode();
                                          var11 = -1;
                                          int var21 = var10.hashCode();
                                          label478:
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21 ^ var97)) {
                                             case 44443640:
                                                label476:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var97)) {
                                                      case 94514974:
                                                         var97 = 503253290;
                                                         break label476;
                                                      case 295035358:
                                                      default:
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 806514656) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 1038447592);

                                                         throw new RuntimeException("double");
                                                      case 1936979866:
                                                         break;
                                                      case 1986334047:
                                                         break label476;
                                                   }
                                                }

                                                String var58 = yvwubrcyhb(m593(), var97);
                                                if (var10.equals(var58) != (503253290 ^ var97)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -268940976) {
                                                      break label492;
                                                   }

                                                   var97 ^= 896753208;
                                                   var11 = (byte)(680285970 ^ var97);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 1147320465) {
                                                      break label543;
                                                   }

                                                   label467:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var97)) {
                                                         case 244301886:
                                                            var97 ^= 211355348;
                                                            break label467;
                                                         case 696186698:
                                                         default:
                                                            break label492;
                                                         case 1244927378:
                                                            break;
                                                         case 1282262368:
                                                            break label467;
                                                      }
                                                   }

                                                   try {
                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var97) != 99183226) {
                                                         throw null;
                                                      }

                                                      throw new RuntimeException();
                                                   } catch (RuntimeException var102) {
                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var97)) {
                                                         case 115015234:
                                                            var97 ^= 1843215173;
                                                            break;
                                                         case 548048433:
                                                            var97 = m594(var97, 152253771);
                                                            break;
                                                         default:
                                                            throw new IllegalAccessException("Error in hash");
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 1748182121) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 1748182121) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != (855393576 ^ var97));

                                                         int var10000 = 1874099032 ^ var97;
                                                         throw new RuntimeException("double");
                                                      }
                                                   }

                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var97)) {
                                                         case 16825281:
                                                            break;
                                                         case 121393111:
                                                            var97 ^= 325232448;
                                                         case 1874695675:
                                                            break label478;
                                                         case 1911022567:
                                                         default:
                                                            break label490;
                                                      }
                                                   }
                                                } else {
                                                   var97 ^= 597412583;
                                                   break;
                                                }
                                             case 108061252:
                                                var97 = 1789475162;
                                                String var57 = yvwubrcyhb(m591(), var97);
                                                if (var10.equals(var57)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 1430899411) {
                                                      break label491;
                                                   }

                                                   var97 = 97227169;
                                                   var11 = 1;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 777817352) {
                                                      break label540;
                                                   }

                                                   label451:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var97)) {
                                                         case 91151693:
                                                            var97 = 986145730;
                                                         case 189693010:
                                                            break label451;
                                                         case 1076229627:
                                                         default:
                                                            break label488;
                                                         case 1736877504:
                                                      }
                                                   }

                                                   try {
                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var97) != 31615872) {
                                                         throw null;
                                                      }

                                                      throw new IOException();
                                                   } catch (IOException var101) {
                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var97)) {
                                                         case -700768751:
                                                            var97 = m594(var97, 575000733);
                                                            break;
                                                         case 2041433528:
                                                            var97 = m594(var97, 397871848);
                                                            break;
                                                         default:
                                                            throw new RuntimeException("Error in hash");
                                                      }
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -1005217032) {
                                                      break label539;
                                                   }

                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var97)) {
                                                         case 8428264:
                                                            break label478;
                                                         case 259859210:
                                                            var97 ^= 652636306;
                                                            break label478;
                                                         case 672614488:
                                                         default:
                                                            break label543;
                                                         case 829926162:
                                                      }
                                                   }
                                                } else {
                                                   var97 = m594(var97, 1422785175);
                                                   break;
                                                }
                                             case 158744624:
                                                var97 = 859697546;
                                                String var42 = yvwubrcyhb(m592(), var97);
                                                if (var10.equals(var42)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -1712354223) {
                                                      break label540;
                                                   }

                                                   var97 = 2131127428;
                                                   var11 = 2;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -130849757) {
                                                      break label487;
                                                   }

                                                   var97 = 1046791117;
                                                } else {
                                                   var97 = 1046791117;
                                                }
                                                break;
                                             default:
                                                label438:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var97)) {
                                                      case 94514974:
                                                         var97 = 1046791117;
                                                         break label438;
                                                      case 1653722069:
                                                         break;
                                                      case 1901902986:
                                                         break label438;
                                                      case 2084895962:
                                                      default:
                                                         break label413;
                                                   }
                                                }
                                          }

                                          label431:
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11 ^ var97)) {
                                             case 149095685:
                                                var97 = m594(var97, 415588101);
                                                NetHandlerPlayClient var28 = mc.thePlayer.sendQueue;
                                                C03PacketPlayer.C06PacketPlayerPosLook var43 = new C03PacketPlayer.C06PacketPlayerPosLook;
                                                double var61 = mc.thePlayer.posX;
                                                double var70 = mc.thePlayer.posY;
                                                C60 var83 = this.f777;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 890037825) {
                                                   break label487;
                                                }

                                                var97 ^= 673138972;
                                                double var85 = var83.getValue();
                                                double var72 = var70 + var85;
                                                double var89 = mc.thePlayer.posZ;
                                                float var92 = mc.thePlayer.rotationYaw;
                                                float var94 = mc.thePlayer.rotationPitch;
                                                byte var9 = (byte)(247387604 ^ var97);
                                                var43.<init>(var61, var72, var89, var92, var94, (boolean)var9);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 1979100832) {
                                                   break label487;
                                                }

                                                var97 = 1090239340 ^ var97;
                                                var28.addToSendQueue(var43);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 1915450818) {
                                                   break label413;
                                                }

                                                var97 = 1232314296 ^ var97;
                                                EntityPlayerSP var30 = mc.thePlayer;
                                                double var46 = mc.thePlayer.posX;
                                                double var65 = mc.thePlayer.posY;
                                                double var77 = this.f777.getValue();
                                                double var67 = var65 + var77;
                                                double var81 = mc.thePlayer.posZ;
                                                var30.setPosition(var46, var67, var81);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 968329216) {
                                                   break label488;
                                                }

                                                var97 ^= 324862063;
                                                break;
                                             case 149095737:
                                                var97 = 505731263 ^ var97;
                                                float var56 = this.f777.getValue().floatValue();
                                                byte var59 = (byte)(541072192 ^ var97);
                                                C240.request(this, var56, var59);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 33610641) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 33610641) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != (975764408 ^ var97));

                                                   int var121 = 1849561903 ^ var97;
                                                   throw new IOException("double");
                                                }

                                                var97 = 552575452 ^ var97;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 92132720) {
                                                   break label539;
                                                }

                                                label428:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var97)) {
                                                      case 10796972:
                                                         var97 ^= 1084132906;
                                                         break label428;
                                                      case 1082563044:
                                                         break;
                                                      case 1797343623:
                                                      default:
                                                         break label507;
                                                      case 1973812373:
                                                         break label428;
                                                   }
                                                }

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var97) != 207558030) {
                                                      throw null;
                                                   }

                                                   throw new IOException();
                                                } catch (IOException var100) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var97)) {
                                                      case -1141306272:
                                                         var97 = m594(var97, 968998955);
                                                         break;
                                                      case 25797666:
                                                         var97 = 1854919971 ^ var97;
                                                         break;
                                                      default:
                                                         throw new RuntimeException("Error in hash");
                                                   }
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 1979125049) {
                                                   break label540;
                                                }

                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var97)) {
                                                      case 177339277:
                                                         var97 ^= 987041992;
                                                         break label431;
                                                      case 336422725:
                                                         break;
                                                      case 671669908:
                                                      default:
                                                         break label541;
                                                      case 1622386638:
                                                         break label431;
                                                   }
                                                }
                                             case 149095743:
                                                var97 = m594(var97, 843453211);
                                                EntityPlayerSP var32 = mc.thePlayer;
                                                double var51 = this.f777.getValue();
                                                var32.motionY = var51;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 1628866224) {
                                                   break label490;
                                                }

                                                var97 = 1842356338 ^ var97;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 261588259) {
                                                   break label491;
                                                }

                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var97)) {
                                                      case 231134159:
                                                         var97 ^= 890832916;
                                                      case 90050638:
                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var97) != 76113214) {
                                                               throw null;
                                                            }

                                                            throw new RuntimeException();
                                                         } catch (RuntimeException var99) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var97)) {
                                                               case -1486895742:
                                                                  var97 = m594(var97, 1289352332);
                                                                  break;
                                                               case -852593031:
                                                                  var97 = m594(var97, 563593971);
                                                                  break;
                                                               default:
                                                                  throw new IllegalAccessException("Error in hash");
                                                            }
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == -1047502368) {
                                                            var97 = 207224147 ^ var97;
                                                            break label431;
                                                         }
                                                      case 534391127:
                                                      default:
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -1047502368) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != (2021381086 ^ var97));

                                                         int var112 = 1461077286 ^ var97;
                                                         throw new RuntimeException("double");
                                                      case 1460724018:
                                                   }
                                                }
                                             default:
                                                var97 = m594(var97, 705639074);
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == -1554019464) {
                                             var97 = 1240476919 ^ var97;

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var97) != 90022093) {
                                                   throw null;
                                                }

                                                throw new IllegalAccessException();
                                             } catch (IllegalAccessException var98) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var97)) {
                                                   case -320934718:
                                                      var97 = 584342992 ^ var97;
                                                      break;
                                                   case 506015218:
                                                      var97 = 1015719414 ^ var97;
                                                      break;
                                                   default:
                                                      throw new RuntimeException("Error in hash");
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -92536253) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -92536253) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != (202275932 ^ var97));

                                                   int var128 = 925652264 ^ var97;
                                                   throw new IOException("double");
                                                }

                                                m594(var97, 873333649);
                                                return;
                                             }
                                          }
                                          break label540;
                                       }

                                       var97 = 1451137320;
                                       C240.release(this);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == -1275803326) {
                                          return;
                                       }
                                       break label507;
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 1915450818) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (758473178 ^ var97)) {
                                          int var130 = 1965532846 ^ var97;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == -1281315557
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (979154625 ^ var97)) {
                                             var130 = 1289695621 ^ var97;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == 548048433
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (1277912407 ^ var97)) {
                                                var130 = 768614007 ^ var97;
                                                throw new IllegalAccessException("double");
                                             }
                                          }
                                       }
                                    }
                                 }

                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -1275803326) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != (153922531 ^ var97));

                                 int var117 = 210542831 ^ var97;
                                 throw new IOException("double");
                              }

                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -1917204063) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != (512969571 ^ var97));

                              int var138 = 1419585784 ^ var97;
                              throw new IllegalAccessException("double");
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 506015218) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (1557277289 ^ var97)) {
                                 int var122 = 1933710109 ^ var97;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == -1712354223
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (1257695381 ^ var97)) {
                                    var122 = 1947784376 ^ var97;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == -1554019464
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (404379129 ^ var97)) {
                                       var122 = 872398502 ^ var97;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == 777817352
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (1225869615 ^ var97)) {
                                          var122 = 27757467 ^ var97;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == 1979125049
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (1286529426 ^ var97)) {
                                             var122 = 814509095 ^ var97;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == -700768751
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (2099868514 ^ var97)) {
                                                var122 = 151799931 ^ var97;
                                                throw new IOException("double");
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 890037825) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (786152594 ^ var97)) {
                              int var133 = 464490527 ^ var97;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == 115015234 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (622570129 ^ var97)) {
                                 var133 = 1460808179 ^ var97;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == -852593031 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (369071952 ^ var97)) {
                                    var133 = 357494231 ^ var97;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == -130849757
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (1936531725 ^ var97)) {
                                       var133 = 70127386 ^ var97;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == 1979100832
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (2097769810 ^ var97)) {
                                          var133 = 661387532 ^ var97;
                                          throw new IOException();
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 968329216) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != (1806977479 ^ var97));

                     int var129 = 2093016532 ^ var97;
                     throw new RuntimeException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -1486895742) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (1193030668 ^ var97)) {
                        int var118 = 1546081457 ^ var97;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == -1005217032 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (1711830138 ^ var97)) {
                           var118 = 1900218703 ^ var97;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == 92132720 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (1220433963 ^ var97)) {
                              var118 = 188719742 ^ var97;
                              throw new IOException("double");
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -215605655) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (1712740444 ^ var97)) {
                     int var115 = 524317318 ^ var97;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == 1628866224 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (573988184 ^ var97)) {
                        var115 = 1808501450 ^ var97;
                        throw new IOException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 261588259) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (361659296 ^ var97)) {
                  int var113 = 1364635266 ^ var97;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == 1430899411 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) == (757362865 ^ var97)) {
                     var113 = 798224075 ^ var97;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != -268940976) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != (1918533877 ^ var97));

         int var111 = 533947061 ^ var97;
         throw new RuntimeException("double");
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != 1147320465) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var97) != (596422477 ^ var97));

      int var110 = 1710240429 ^ var97;
      throw new IOException("double");
   }

   @Override
   public void onDisable() {
      int var5 = 1941301888;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1649454077) {
         var5 = 2107737206;
         C240.release(this);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -317971533) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -317971533) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1035119430);

            throw new IllegalAccessException("double");
         }

         var5 = 1897284633;
         super.onDisable();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -2001592117) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1649454077) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (1281641003 ^ var5)) {
            int var10000 = 1950964771 ^ var5;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -2001592117 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (155685879 ^ var5)) {
               var10000 = 304863857 ^ var5;
               throw new RuntimeException();
            }
         }
      }
   }

   static {
      f781[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f781[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
      f781[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
      f781[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
      f781[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
      f781[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
      f781[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
      f781[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
      f781[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f781[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
      f781[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
      f781[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
      f781[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
      int var3 = new Random(377885741738740918L).nextInt();
      f778 = -641054505 ^ var3;
   }

   public static String yvwubrcyhb(byte[] var0, int var1) {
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
         byte[] var27 = f780;
         int var35 = f780.length;
         int var32 = var7 % var35;
         byte var28 = var27[var32];
         byte var23 = (byte)(var21 ^ var28);
         var0[var7] = var23;
         var7++;
      }
   }

   private static byte[] m590() {
      return new byte[]{
         86,
         124,
         20,
         109,
         55,
         53,
         6,
         1,
         117,
         26,
         115,
         121,
         38,
         4,
         118,
         99,
         35,
         20,
         99,
         105,
         28,
         85,
         12,
         47,
         28,
         66,
         27,
         95,
         65,
         61,
         16,
         101,
         56,
         69,
         43,
         43,
         91,
         106,
         8,
         22,
         95,
         90,
         28,
         62,
         9,
         51,
         122,
         37,
         23,
         112,
         31,
         39,
         40,
         54,
         19,
         4,
         55,
         36,
         42,
         79,
         80,
         105,
         125,
         99,
         70,
         1,
         18,
         15,
         121,
         73,
         119,
         124,
         84
      };
   }

   private static byte[] m591() {
      return new byte[]{-103, -76, 44, 25, 3, 109, 51, 68, 67, 65, 66, 33, 30, 83};
   }

   private static byte[] m592() {
      return new byte[]{-112, -74, 45, 11, 14, 109, 51, 70, 67, 75, 70, 52, 16, 84, 65, 57, 23, 76};
   }

   private static byte[] m593() {
      return new byte[]{-99, -77, 39, 11, 2, 111, 52, 85, 69, 74, 67, 56};
   }

   private static int m594(int var0, int var1) {
      return var0 ^ var1;
   }
}
