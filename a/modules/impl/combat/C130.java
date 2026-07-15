package a.modules.impl.combat;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.function.Predicate;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import org.lwjgl.input.Mouse;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C130 extends C72 {
   private final C60 f727;
   private final C60 f728;
   private final C60 f729;
   private final C295 f730;
   private final C295 f731;
   private final C295 f732;
   private C73.BlockHandle f733;
   private boolean f734;
   private static int f735;
   private transient int f736;
   private static String f737 = ByteBuffer.wrap(m544()).asCharBuffer().toString();
   private static String[] f738 = new String[15];

   public C130() {
      C16 var3 = C16.COMBAT;
      super("Knockback Delay", var3, "Holds inbound knockback packets briefly (Raven BS port).");
      int var60 = 1631289185;
      this.f736 = 878739094 ^ f735;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var60)) {
            case 207824880:
               var60 = 144107250;
            case 2135264478:
               var60 = 1692712219 ^ var60;
               C41[] var18 = new C41[6];
               C60 var6 = new C60("Distance to target", 6.0, 12.0, 3.0, 0.1);
               this.f727 = var6;
               var18[0] = var6;
               C60 var30 = new C60("Chance", 100.0, 100.0, 0.0, 1.0);
               this.f728 = var30;
               var18[1] = var30;
               C60 var31 = new C60("Maximum delay", 200.0, 1000.0, 50.0, 10.0);
               this.f729 = var31;
               var18[2] = var31;
               C295 var32 = new C295("In air", true);
               this.f730 = var32;
               var18[3] = var32;
               C295 var33 = new C295("Looking at player", false);
               this.f731 = var33;
               var18[4] = var33;
               C295 var34 = new C295("Require Left mouse", false);
               this.f732 = var34;
               var18[5] = var34;
               this.addSettings(var18);
               int var10000 = 1001606576 ^ var60;
               return;
            case 542056726:
            default:
               throw new RuntimeException();
            case 944473897:
         }
      }
   }

   @Override
   public String getSuffix() {
      int var14 = 1831767799;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1769240507) {
         var14 = 803032992;
         StringBuilder var1 = new StringBuilder();
         int var10 = (int)this.f729.getValue().doubleValue();
         StringBuilder var2 = var1.append(var10);
         String var11 = mbanopljep(m539(), var14);
         return var2.append(var11).toString();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1769240507) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1811635059
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 2129296641
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1557487703
         );

         throw new RuntimeException();
      }
   }

   @Override
   public void onEnable() {
      int var7 = 1709429767;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 790536251) {
         var7 = 1152831736;
         this.m537();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 632719298) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 632719298) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 213489981
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1269900083
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 71887811
            );

            throw new RuntimeException("double");
         }

         var7 = 770591428;
         boolean var2 = false;
         this.f734 = var2;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1869764129) {
            var7 = 121496088;
            super.onEnable();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 971968704) {
               return;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1869764129) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (960060113 ^ var7)) {
            int var10000 = 327717102 ^ var7;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 971968704 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1509722208 ^ var7)) {
               var10000 = 503054185 ^ var7;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 790536251 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1590701286 ^ var7)) {
                  var10000 = 505389587 ^ var7;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   @Override
   public void onDisable() {
      int var11;
      label82: {
         label87: {
            var11 = 856497629;
            label79:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1737953559) {
               var11 = 359363310;
               this.m536();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1420060816) {
                  break label87;
               }

               var11 = 1001765603;
               if (this.f733 != null) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -575809767) {
                     break label79;
                  }

                  var11 = 2144848805;
                  this.f733.release();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -21078741) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -21078741) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1598911842);

                     throw new IOException("double");
                  }

                  var11 = 584948574;
               } else {
                  label70:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
                        case 47486579:
                        default:
                           break label82;
                        case 61874594:
                           var11 = 584948574;
                        case 952338353:
                           break label70;
                        case 2089079958:
                     }
                  }
               }

               this.f733 = null;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 384621297) {
                  break label82;
               }

               var11 = 1904801145 ^ var11;
               super.onDisable();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1700040390) {
                  int var15 = 1043239083 ^ var11;
                  return;
               }
               break label87;
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -575809767) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (137096499 ^ var11)) {
                  int var10000 = 715482278 ^ var11;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1737953559 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (800016859 ^ var11)) {
                     var10000 = 1461380314 ^ var11;
                     throw new IllegalAccessException();
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1700040390) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1062824974 ^ var11)) {
               int var17 = 516527632 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1420060816 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (2077981711 ^ var11)) {
                  var17 = 163417696 ^ var11;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 384621297) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != (383789994 ^ var11));

      int var16 = 979871611 ^ var11;
      throw new RuntimeException("double");
   }

   @Override
   public void onPacketReceiveEvent(C39 var1) {
      int var50 = 2093342865;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -433126261) {
         var50 = 1648858398;
         if (this.isEnabled()) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 305965299) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 305965299) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 850184076);

               throw new IllegalAccessException("double");
            } else {
               label282: {
                  label262: {
                     var50 = 1106904177;
                     if (var1.isCancelled()) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 265298826) {
                           return;
                        }
                     } else {
                        label263: {
                           var50 = m545(var50, 1740443697);
                           Packet var6 = var1.getPacket();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 842572289) {
                              var50 = 596242900 ^ var50;
                              if (var6 instanceof S08PacketPlayerPosLook != (97445268 ^ var50)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 779562144) {
                                    break label262;
                                 }

                                 var50 ^= 2049378428;
                                 this.m536();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -11571389) {
                                    int var74 = 1946564378 ^ var50;
                                    return;
                                 }
                                 break label263;
                              }

                              label230:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var50)) {
                                    case 91353844:
                                       var50 ^= 354375303;
                                    case 126985382:
                                       break label230;
                                    case 1020911433:
                                       break;
                                    case 2092314142:
                                    default:
                                       break label263;
                                 }
                              }

                              if (var6 instanceof S12PacketEntityVelocity == (282178323 ^ var50)) {
                                 int var73 = 799767602 ^ var50;
                                 return;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -2037540712) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -2037540712) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != (1189817825 ^ var50));

                                 int var72 = 1569699270 ^ var50;
                                 throw new IOException("double");
                              }

                              var50 ^= 171862417;
                              if (this.isInGame() == (451926658 ^ var50)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -679554032) {
                                    int var71 = 630527395 ^ var50;
                                    return;
                                 }
                                 break label282;
                              }

                              var50 = m545(var50, 706908395);
                              S12PacketEntityVelocity var7 = (S12PacketEntityVelocity)var6;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -2039852215) {
                                 var50 ^= 1471213930;
                                 int var23 = var7.getEntityID();
                                 int var40 = mc.thePlayer.getEntityId();
                                 label211:
                                 if (var23 == var40) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 1005443099) {
                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 1688995307) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (2123864981 ^ var50)) {
                                             int var62 = 870798765 ^ var50;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 1005443099
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (1114691624 ^ var50)) {
                                                var62 = 406316416 ^ var50;
                                                throw new RuntimeException("double");
                                             }
                                          }
                                       }
                                    }

                                    var50 = 567679143 ^ var50;
                                    if (this.m535() != null) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 895294754) {
                                          int var61 = 249516455 ^ var50;
                                          return;
                                       }
                                       break label282;
                                    }

                                    var50 = m545(var50, 540256856);
                                    double var29 = this.f728.getValue();
                                    double var78;
                                    if (((var78 = var29 - 100.0) == 0.0 ? 0 : (var78 < 0.0 ? -1 : 1)) < (1721240060 ^ var50)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 885018595) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 885018595) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != (1694428591 ^ var50));

                                          int var59 = 1501823166 ^ var50;
                                          throw new IOException("double");
                                       }

                                       var50 = 1383487544 ^ var50;
                                       double var32 = Math.random();
                                       double var34 = var32 * 100.0;
                                       double var47 = this.f728.getValue();
                                       double var79;
                                       if (((var79 = var34 - var47) == 0.0 ? 0 : (var79 < 0.0 ? -1 : 1)) >= (888033732 ^ var50)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -1485664735) {
                                             int var58 = 124421616 ^ var50;
                                             return;
                                          }
                                          break label211;
                                       }

                                       var50 = m545(var50, 739286871);
                                    } else {
                                       label198:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var50)) {
                                             case 113702336:
                                                var50 ^= 2120664943;
                                             case 287726222:
                                                break label198;
                                             case 731175242:
                                                break;
                                             case 976107964:
                                             default:
                                                break label262;
                                          }
                                       }
                                    }

                                    byte var41 = (byte)(419352210 ^ var50);
                                    this.f734 = (boolean)var41;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -940149608) {
                                       var50 ^= 249522553;
                                       this.m537();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -1324531888) {
                                          int var60 = 2133468283 ^ var50;
                                          return;
                                       }
                                    }
                                    break label282;
                                 } else {
                                    label223:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var50)) {
                                          case 25914966:
                                             break;
                                          case 142867752:
                                             int var10000 = 789137664 ^ var50;
                                             return;
                                          case 627539263:
                                          default:
                                             break label223;
                                          case 1370980894:
                                             return;
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 842572289) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (590816779 ^ var50)) {
                                 int var54 = 1850435789 ^ var50;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -2039852215 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (855864571 ^ var50)
                                    )
                                  {
                                    var54 = 189328678 ^ var50;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -1485664735
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (902772767 ^ var50)) {
                                       var54 = 977381940 ^ var50;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 1602148240
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (360452572 ^ var50)) {
                                          var54 = 10301409 ^ var50;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -11571389) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (87371480 ^ var50)) {
                           int var76 = 1366693848 ^ var50;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 265298826 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (1891089089 ^ var50)) {
                              var76 = 1883772552 ^ var50;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 779562144) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != (2123991306 ^ var50));

                  int var75 = 1034750567 ^ var50;
                  throw new IllegalAccessException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -940149608) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (1069619428 ^ var50)) {
                     int var64 = 1521648791 ^ var50;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -69830391 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (714154177 ^ var50)) {
                        var64 = 1794325025 ^ var50;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 1213996171 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (1489643060 ^ var50)) {
                           var64 = 332827036 ^ var50;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -1324531888 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (1631493463 ^ var50)) {
                              var64 = 553009709 ^ var50;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 895294754 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (740630146 ^ var50)) {
                                 var64 = 2040672777 ^ var50;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == 1135054874 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (312894991 ^ var50)) {
                                    var64 = 185289296 ^ var50;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == -679554032
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) == (2085706894 ^ var50)) {
                                       var64 = 1551936004 ^ var50;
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
         } else {
            m545(var50, 248649123);
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != -433126261) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var50) != 725430744);

         throw new RuntimeException("double");
      }
   }

   @Override
   public void onTickEvent(C320 var1) {
      int var39;
      label255: {
         label225: {
            label252: {
               label253: {
                  label237: {
                     var39 = 688370817;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 1211999241) {
                        var39 = 50835439;
                        if (!var1.isPre()) {
                           return;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 406683512) {
                           var39 = 885565921;
                           if (!this.isEnabled()) {
                              return;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1505407223) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1505407223) {
                                 }
                              } while (
                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1208069146
                                    || mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1905334743
                                    || mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1063168184
                                    || mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1503550056
                                    || mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 669887827
                              );

                              throw new IllegalAccessException("double");
                           }

                           var39 = 1590887661;
                           if (!this.f734) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -157800598) {
                                 return;
                              }
                              break label237;
                           }

                           label220:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39)) {
                                 case 129533784:
                                    var39 = 33027134;
                                 case 110145071:
                                    if (mc.thePlayer == null) {
                                       var39 = m545(var39, 1899597213);
                                       break label253;
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 264217072) {
                                       var39 ^= 268660328;
                                       if (mc.theWorld == null) {
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39)) {
                                                case 46791410:
                                                   var39 ^= 1631249397;
                                                case 299533090:
                                                   break label253;
                                                case 581726323:
                                                default:
                                                   break label252;
                                                case 2084463376:
                                             }
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1885023568) {
                                          break label225;
                                       }

                                       var39 ^= 38242277;
                                       if (mc.thePlayer.isDead != (330505651 ^ var39)) {
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39)) {
                                                case 103488057:
                                                   var39 ^= 1669162000;
                                                case 542678913:
                                                   break label253;
                                                case 914083396:
                                                   break;
                                                case 1864217807:
                                                default:
                                                   break label225;
                                             }
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -1650922088) {
                                          var39 = 1121501168 ^ var39;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1956834790) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1956834790) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != (1864632757 ^ var39));

                                             int var48 = 774217419 ^ var39;
                                             throw new IOException("double");
                                          }

                                          var39 = 747501415 ^ var39;
                                          if (this.m535() != null) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -281892573) {
                                                break label252;
                                             }

                                             var39 ^= 220736647;
                                             break label253;
                                          }

                                          var39 = m545(var39, 88931469);
                                          this.m537();
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -984265397) {
                                             break label255;
                                          }

                                          var39 ^= 549614148;
                                          C73.BlockHandle var20 = this.f733;
                                          long var31 = (long)this.f729.getValue().doubleValue();
                                          var20.flushOlderThan(var31);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1018765462) {
                                             break label255;
                                          }

                                          var39 = 136204849 ^ var39;
                                          if (this.f733.hasQueuedPackets() == (1349945820 ^ var39)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -2085335326) {
                                                break label252;
                                             }

                                             var39 ^= 832111612;
                                             byte var33 = (byte)(1643088416 ^ var39);
                                             this.f734 = (boolean)var33;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 259805443) {
                                                int var10000 = 1965276819 ^ var39;
                                                return;
                                             }
                                          } else {
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var39)) {
                                                   case 199621484:
                                                      int var45 = 1153088879 ^ var39;
                                                      return;
                                                   case 293019024:
                                                      return;
                                                   case 932556330:
                                                      break;
                                                   case 1746892461:
                                                   default:
                                                      break label220;
                                                }
                                             }
                                          }
                                       }
                                    }
                                    break label220;
                                 case 1099991697:
                                 default:
                                    break label237;
                                 case 1382876948:
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 264217072) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1211309730 ^ var39)) {
                           int var40 = 636450135 ^ var39;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -1650922088 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (873698911 ^ var39)) {
                              var40 = 979174723 ^ var39;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 1211999241 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1543236645 ^ var39)) {
                                 var40 = 1884360351 ^ var39;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 406683512 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1629461597 ^ var39)) {
                                    var40 = 1604325536 ^ var39;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == 259805443
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1586841597 ^ var39)) {
                                       var40 = 619164529 ^ var39;
                                       throw new IOException();
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -157800598) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 1249887223
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1659237376
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != 563116882
                  );

                  throw new RuntimeException("double");
               }

               this.m536();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -2039231205) {
                  int var53 = 1668102179 ^ var39;
                  return;
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -2039231205) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != (834147599 ^ var39));

               int var52 = 335315939 ^ var39;
               throw new IOException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -281892573) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1650919877 ^ var39)) {
                  int var50 = 528627695 ^ var39;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -2085335326 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1219086395 ^ var39)) {
                     var50 = 754226978 ^ var39;
                     throw new IOException("double");
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1885023568) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != (95750246 ^ var39));

         int var49 = 753357 ^ var39;
         throw new IllegalAccessException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) != -1018765462) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1185201570 ^ var39)) {
            int var46 = 788171504 ^ var39;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == -984265397 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var39) == (1842170296 ^ var39)) {
               var46 = 2021962027 ^ var39;
               throw new IOException("double");
            }
         }
      }
   }

   private String m535() {
      int var43;
      label163: {
         label162: {
            var43 = 1763461554;
            label161:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 1222790547) {
               var43 = 404349081;
               double var7 = this.f727.getValue();
               double var38 = this.f727.getValue();
               double var3 = var7 * var38;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != -1060174648) {
                  break label162;
               }

               var43 = 1381272037;
               boolean var40 = true;
               if (C400.findTarget(var3, var40) == null) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == -1834725590) {
                     var43 = 1098614513;
                     return mbanopljep(m540(), var43);
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != -1834725590) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 1720555906);

                  throw new IOException("double");
               }

               var43 = 316176787;
               if (!this.f730.isEnabled()) {
                  var43 = 911905087;
               } else {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != -1765553000) {
                     break label163;
                  }

                  var43 = 1460245322;
                  if (mc.thePlayer.onGround) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == -1202939310) {
                        var43 = 364401257;
                        return mbanopljep(m541(), var43);
                     }
                     break label162;
                  }

                  label156:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var43)) {
                        case 144890454:
                           var43 = 911905087;
                           break label156;
                        case 592111567:
                           break;
                        case 967550736:
                           break label156;
                        case 1784323769:
                        default:
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != -1978196399) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != 173392410);

                           throw new IOException("double");
                     }
                  }
               }

               if (this.f731.isEnabled() != (911905087 ^ var43)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != -1294693895) {
                     break label163;
                  }

                  var43 ^= 2010895083;
                  if (C400.getMouseOverTarget(var3) == null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 201989794) {
                        var43 = 1891868702 ^ var43;
                        return mbanopljep(m542(), var43);
                     }
                     break label161;
                  }

                  var43 ^= 1729369055;
               } else {
                  var43 = m545(var43, 282050868);
               }

               if (this.f732.isEnabled() == (647319563 ^ var43)) {
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var43)) {
                        case 114602493:
                           return null;
                        case 180448640:
                           int var59 = 786887711 ^ var43;
                           return null;
                        case 618744768:
                        default:
                           break label162;
                        case 1131036290:
                     }
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 883589209) {
                  var43 ^= 1266124395;
                  if (Mouse.isButtonDown((byte)(1843582560 ^ var43)) != (1843582560 ^ var43)) {
                     int var58 = 1704030836 ^ var43;
                     return null;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 1863758595) {
                     var43 = 2003048887 ^ var43;
                     return mbanopljep(m543(), var43);
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != -734626120) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (272668901 ^ var43)) {
                  int var53 = 1271564799 ^ var43;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 201989794 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1729674033 ^ var43)) {
                     var53 = 1795045267 ^ var43;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 1863758595 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1126252951 ^ var43)) {
                        var53 = 1478551924 ^ var43;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 883589209 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (2042389352 ^ var43)) {
                           var53 = 1954560428 ^ var43;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 1222790547 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (359898903 ^ var43)) {
                              var53 = 1170693358 ^ var43;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != -1060174648) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1755999742 ^ var43)) {
               int var60 = 1541813276 ^ var43;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == -1202939310 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (2043370856 ^ var43)) {
                  var60 = 463898371 ^ var43;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) != -1765553000) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1735301021 ^ var43)) {
            int var10000 = 2100948951 ^ var43;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == -1379757240 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (74173504 ^ var43)) {
               var10000 = 519374800 ^ var43;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 1134370976 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1647086751 ^ var43)) {
                  var10000 = 949210260 ^ var43;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == -1294693895 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (1526227794 ^ var43)) {
                     var10000 = 936394777 ^ var43;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == 198981514 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var43) == (808176507 ^ var43)) {
                        var10000 = 1513246888 ^ var43;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }
   }

   private void m536() {
      int var10;
      label66: {
         var10 = 242508625;
         label50:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1940069000) {
            var10 = 1773144669;
            if (this.f733 != null) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1300255467) {
                  break label50;
               }

               var10 = 1215745712;
               this.f733.flushAll();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1136031106) {
                  break label66;
               }

               var10 = 1315868451;
            } else {
               label57:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                     case 61835644:
                        break;
                     case 214269348:
                        var10 = 1315868451;
                        break label57;
                     case 469718423:
                     default:
                        break label66;
                     case 611105594:
                        break label57;
                  }
               }
            }

            byte var2 = (byte)(1315868451 ^ var10);
            this.f734 = (boolean)var2;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1937013018) {
               int var15 = 1215113371 ^ var10;
               return;
            }
            break label66;
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1940069000) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (530150015 ^ var10)) {
               int var10000 = 2027370959 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1300255467 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (175294458 ^ var10)) {
                  var10000 = 120345615 ^ var10;
                  throw new IOException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1937013018) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1367530213 ^ var10)) {
            int var12 = 196327180 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1136031106 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (783768005 ^ var10)) {
               var12 = 1500786371 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 807222720 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1262618478 ^ var10)) {
                  var12 = 623428223 ^ var10;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   private void m537() {
      int var14;
      var14 = 1712583874;
      label50:
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 815769107) {
         var14 = 147647000;
         if (this.f733 != null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1181176000) {
               break label50;
            }

            var14 = 793173993;
            if (this.f733.isActive()) {
               return;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 2050424649) {
               break label50;
            }

            var14 = 315771320;
         } else {
            var14 = m545(var14, 438215584);
         }

         byte var3 = (byte)(315771308 ^ var14);
         Predicate var11 = var1 -> {
            int var6 = 1806661351;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1568388923) {
               return this.f734;
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1568388923) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 391277920
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1408995385
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1215549499
               );

               throw new IOException();
            }
         };
         C73.BlockHandle var10 = C73.blockInbound(this, var3, var11);
         this.f733 = var10;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1768796736) {
            int var19 = 815134631 ^ var14;
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 306049273) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1384477955 ^ var14)) {
            int var10000 = 1417381468 ^ var14;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1768796736 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (61213588 ^ var14)) {
               var10000 = 843255516 ^ var14;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 2050424649 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1361960151 ^ var14)) {
                  var10000 = 626106199 ^ var14;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1181176000 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1269588642 ^ var14)) {
                     var10000 = 1318446937 ^ var14;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 815769107 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1418174721 ^ var14)) {
                        var10000 = 874077259 ^ var14;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      }
   }

   static {
      f738[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f738[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f738[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f738[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f738[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f738[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f738[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f738[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f738[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f738[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f738[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f738[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f738[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f738[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f738[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var3 = new Random(-2624440598418590438L).nextInt();
      f735 = -1179439127 ^ var3;
   }

   public static String mbanopljep(byte[] var0, int var1) {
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
      String var29 = f737;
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

   private static byte[] m539() {
      return new byte[]{0, 0, 0, 2, 0, 0, 0, 0};
   }

   private static byte[] m540() {
      return new byte[]{0, 0, 0, 18, 0, 0, 0, 2};
   }

   private static byte[] m541() {
      return new byte[]{0, 0, 0, 10, 0, 0, 0, 20};
   }

   private static byte[] m542() {
      return new byte[]{0, 0, 0, 21, 0, 0, 0, 30};
   }

   private static byte[] m543() {
      return new byte[]{0, 0, 0, 12, 0, 0, 0, 51};
   }

   private static byte[] m544() {
      return new byte[]{
         56,
         93,
         51,
         67,
         49,
         94,
         57,
         87,
         54,
         17,
         52,
         65,
         49,
         82,
         49,
         66,
         57,
         95,
         54,
         84,
         52,
         65,
         49,
         19,
         49,
         89,
         57,
         86,
         54,
         17,
         52,
         71,
         49,
         82,
         49,
         94,
         57,
         95,
         54,
         84,
         51,
         88,
         52,
         91,
         48,
         69,
         50,
         21,
         55,
         90,
         54,
         90,
         52,
         16,
         49,
         83,
         53,
         94,
         51,
         68,
         56,
         92,
         54,
         91,
         54,
         67,
         50,
         23,
         52,
         84,
         50,
         89,
         52,
         89,
         55,
         89,
         55,
         93,
         56,
         92,
         54,
         83,
         54,
         23,
         50,
         86,
         52,
         76,
         50,
         22,
         52,
         70,
         55,
         94,
         55,
         85,
         56,
         75,
         54,
         81,
         54,
         69,
         52,
         120,
         53,
         125,
         52,
         112,
         54,
         20,
         55,
         90,
         52,
         90,
         48,
         64,
         50,
         22,
         52,
         95,
         52,
         81,
         53,
         92,
         52,
         86
      };
   }

   private static int m545(int var0, int var1) {
      return var1 ^ var0;
   }
}
