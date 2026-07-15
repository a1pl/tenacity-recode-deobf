package a.modules.impl.movement;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C344 extends C72 {
   private final C52 f2135;
   private boolean f2136;
   private boolean f2137;
   private static int f2138;
   private transient int f2139;
   private static String f2140 = ByteBuffer.wrap(m2160()).asCharBuffer().toString();
   private static String[] f2141 = new String[15];

   public C344() {
      C16 var3 = C16.MOVEMENT;
      super("Jesus", var3, "Walks on water, like jesus");
      int var25 = 1386889294;
      this.f2139 = 896437570 ^ f2138;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25)) {
            case 2723389:
               var25 = 1921373624;
            case 885275636:
               var25 = 38028703 ^ var25;
               String[] var18 = new String[]{"Vanilla", "Verus", "NCP"};
               C52 var11 = new C52("Mode", "Vanilla", var18);
               this.f2135 = var11;
               var25 = 839204213 ^ var25;
               C41[] var13 = new C41[1];
               C52 var17 = this.f2135;
               var13[0] = var17;
               this.addSettings(var13);
               int var10000 = 859500643 ^ var25;
               return;
            case 42483272:
               break;
            case 435539030:
            default:
               throw new IllegalAccessException();
         }
      }
   }

   @Override
   public void onBoundingBoxEvent(C193 var1) {
      int var102 = 1510480833;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -801055222) {
         label378: {
            label340: {
               label339: {
                  label338: {
                     label379: {
                        label336: {
                           label335: {
                              label380: {
                                 label353: {
                                    var102 = 577913647;
                                    if (var1.getBlock().getMaterial().isLiquid()) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 328341881) {
                                          break label338;
                                       }

                                       var102 = 187570273;
                                       C52 var25 = this.f2135;
                                       String var3 = zlhwwkbcll(m2156(), var102);
                                       if (var25.is(var3)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 1500562184) {
                                             break label335;
                                          }

                                          var102 = 1041669725;
                                          AxisAlignedBB var29 = AxisAlignedBB.fromBounds(-5.0, -1.0, -5.0, 5.0, 1.0, 5.0);
                                          double var58 = var1.getBlockPos().getX();
                                          double var71 = var1.getBlockPos().getY();
                                          double var79 = var1.getBlockPos().getZ();
                                          AxisAlignedBB var20 = var29.offset(var58, var71, var79);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -256576791) {
                                             break label378;
                                          }

                                          var102 = 1990101462;
                                          boolean var60 = true;
                                          this.f2136 = var60;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -1259057485) {
                                             break label340;
                                          }

                                          var102 = 2057792183;
                                          var1.setBoundingBox(var20);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -717531717) {
                                             break label378;
                                          }

                                          var102 = 933065423;
                                       } else {
                                          label323:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var102)) {
                                                case 94979093:
                                                   var102 = 933065423;
                                                   break label323;
                                                case 642268088:
                                                   break;
                                                case 1042984674:
                                                   break label323;
                                                case 1071456257:
                                                default:
                                                   break label336;
                                             }
                                          }
                                       }
                                    } else {
                                       label331:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var102)) {
                                             case 45957209:
                                                var102 = 933065423;
                                             case 201010778:
                                                break label331;
                                             case 1777789669:
                                                break;
                                             case 2094437200:
                                             default:
                                                break label353;
                                          }
                                       }
                                    }

                                    C52 var34 = this.f2135;
                                    String var62 = zlhwwkbcll(m2157(), var102);
                                    if (var34.is(var62) != (933065423 ^ var102)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -1125411207) {
                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 536472146) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (279113933 ^ var102)) {
                                                int var113 = 536046325 ^ var102;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -1125411207
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (513711347 ^ var102)) {
                                                   var113 = 200634692 ^ var102;
                                                   throw new IOException("double");
                                                }
                                             }
                                          }
                                       }

                                       var102 ^= 389364417;
                                       if (this.isEnabled() != (547899406 ^ var102)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 88227953) {
                                             break label379;
                                          }

                                          var102 ^= 1970894900;
                                          if (mc.thePlayer.isSneaking() != (1439772730 ^ var102)) {
                                             int var112 = 416788580 ^ var102;
                                             return;
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -1366720046) {
                                             break label339;
                                          }

                                          var102 ^= 1534945574;
                                          float var43 = mc.thePlayer.fallDistance;
                                          float var137;
                                          if (((var137 = var43 - 3.0F) == 0.0F ? 0 : (var137 < 0.0F ? -1 : 1)) > (246176028 ^ var102)) {
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var102)) {
                                                   case 208527882:
                                                      int var111 = 1135270210 ^ var102;
                                                      return;
                                                   case 473661320:
                                                      break;
                                                   case 758149628:
                                                   default:
                                                      break label339;
                                                   case 1380467314:
                                                      return;
                                                }
                                             }
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 1969408224) {
                                             break label353;
                                          }

                                          var102 ^= 1680123153;
                                          EntityPlayerSP var46 = mc.thePlayer;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 1413996651) {
                                             break label335;
                                          }

                                          var102 ^= 1229370674;
                                          if (var46.isBurning() != (600721727 ^ var102)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == 510806521) {
                                                int var109 = 1858652513 ^ var102;
                                                return;
                                             }
                                             break label335;
                                          }

                                          label300:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var102)) {
                                                case 90148388:
                                                   var102 ^= 795392223;
                                                   break label300;
                                                case 480337218:
                                                default:
                                                   break label340;
                                                case 1061299192:
                                                   break label300;
                                                case 1122440119:
                                             }
                                          }
                                       } else {
                                          label313:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var102)) {
                                                case 230186594:
                                                   break;
                                                case 256256819:
                                                   var102 ^= 739162606;
                                                   break label313;
                                                case 1135941750:
                                                default:
                                                   break label380;
                                                case 1325914553:
                                                   break label313;
                                             }
                                          }
                                       }
                                    } else {
                                       var102 ^= 993755951;
                                    }

                                    if (var1.getBlock() instanceof BlockLiquid == (212267488 ^ var102)) {
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var102)) {
                                             case 142833668:
                                                int var136 = 1331285162 ^ var102;
                                                return;
                                             case 1306937745:
                                             default:
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 1748239090) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != (700462902 ^ var102));

                                                int var135 = 244135302 ^ var102;
                                                throw new IOException("double");
                                             case 1436719634:
                                                return;
                                             case 1648772834:
                                          }
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == 1698139904) {
                                       var102 ^= 1447339194;
                                       if (C358.isOnLiquid() != (1524782426 ^ var102)) {
                                          int var134 = 421357584 ^ var102;
                                          return;
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -686642478) {
                                          break label335;
                                       }

                                       var102 ^= 261091551;
                                       BlockPos var99 = var1.getBlockPos();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -1418908630) {
                                          break label336;
                                       }

                                       var102 ^= 518882478;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 1543571802) {
                                          break label379;
                                       }

                                       var102 ^= 1456676652;
                                       double var66 = var99.getX();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -359010248) {
                                          break label335;
                                       }

                                       var102 = 1751586675 ^ var102;
                                       double var75 = var99.getY();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -1449047133) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -1449047133) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != (811193892 ^ var102));

                                          int var124 = 970525941 ^ var102;
                                          throw new RuntimeException("double");
                                       }

                                       var102 = 1057149542 ^ var102;
                                       double var83 = var99.getZ();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 1371003026) {
                                          break label335;
                                       }

                                       var102 = 807838455 ^ var102;
                                       int var85 = var99.getX();
                                       byte var89 = (byte)(2047891940 ^ var102);
                                       double var87 = var85 + var89;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -796733653) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -796733653) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != (1207575657 ^ var102));

                                          int var123 = 716835390 ^ var102;
                                          throw new IllegalAccessException("double");
                                       }

                                       var102 = 247929465 ^ var102;
                                       int var90 = var99.getY();
                                       byte var94 = (byte)(1960264605 ^ var102);
                                       double var92 = var90 + var94;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -1497752349) {
                                          break label338;
                                       }

                                       var102 ^= 1785169284;
                                       int var95 = var99.getZ();
                                       byte var19 = (byte)(514901529 ^ var102);
                                       double var97 = var95 + var19;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -175755072) {
                                          var102 ^= 348091057;
                                          AxisAlignedBB var68 = AxisAlignedBB.fromBounds(var66, var75, var83, var87, var92, var97);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 1350411592) {
                                             break label339;
                                          }

                                          var102 ^= 2036176317;
                                          var1.setBoundingBox(var68);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -1701771101) {
                                             int var118 = 816651358 ^ var102;
                                             return;
                                          }
                                       }
                                    }
                                    break label380;
                                 }

                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 1969408224) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != (2142034625 ^ var102));

                                 int var110 = 818011060 ^ var102;
                                 throw new RuntimeException("double");
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 1698139904) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (923441503 ^ var102)) {
                                    int var115 = 1230534728 ^ var102;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -1701771101
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (1769579315 ^ var102)) {
                                       var115 = 53390193 ^ var102;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -175755072
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (515936398 ^ var102)) {
                                          var115 = 607964382 ^ var102;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 1371003026) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (1150820367 ^ var102)) {
                                 int var128 = 2079325958 ^ var102;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -359010248
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (550940613 ^ var102)) {
                                    var128 = 1781279481 ^ var102;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -686642478
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (201430636 ^ var102)) {
                                       var128 = 1946271273 ^ var102;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == 510806521
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (2136103161 ^ var102)) {
                                          var128 = 1507306332 ^ var102;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == 1413996651
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (1447986810 ^ var102)) {
                                             var128 = 1804684821 ^ var102;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == 1500562184
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (236227132 ^ var102)) {
                                                var128 = 2039878784 ^ var102;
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
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -1418908630) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != (1575668456 ^ var102));

                        int var127 = 675595000 ^ var102;
                        throw new RuntimeException("double");
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 1543571802) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (487950288 ^ var102)) {
                           int var125 = 1986012491 ^ var102;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == 88227953 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (967493545 ^ var102)) {
                              var125 = 977947723 ^ var102;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 328341881) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (1703919523 ^ var102)) {
                        int var121 = 1667567631 ^ var102;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -1497752349 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (780894594 ^ var102)) {
                           var121 = 965305290 ^ var102;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -1366720046) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (1003062428 ^ var102)) {
                     int var119 = 2140752510 ^ var102;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == 1350411592 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (1099386003 ^ var102)) {
                        var119 = 98635217 ^ var102;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -1259057485) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != (2074673991 ^ var102));

            int var108 = 795978557 ^ var102;
            throw new IllegalAccessException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -717531717) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (949734116 ^ var102)) {
               int var10000 = 716244008 ^ var102;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -256576791 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (158530938 ^ var102)) {
                  var10000 = 522029843 ^ var102;
                  throw new RuntimeException("double");
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -801055222) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 1497967349);

         throw new RuntimeException("double");
      }
   }

   @Override
   public void onUpdateEvent(C403 var1) {
      int var18;
      label93: {
         var18 = 1183385862;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 877152306) {
            var18 = 1699831824;
            if (!C358.isOnLiquid()) {
               m2161(var18, 251295302);
               return;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 713752707) {
               break label93;
            }

            var18 = 229686054;
            if (!this.isEnabled()) {
               return;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 1837488432) {
               var18 = 315076876;
               C52 var7 = this.f2135;
               String var3 = zlhwwkbcll(m2158(), var18);
               if (!var7.is(var3)) {
                  m2161(var18, 2037163866);
                  return;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1774352288) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -1774352288) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1712434672);

                  throw new IllegalAccessException("double");
               }

               var18 = 484363696;
               KeyBinding var11 = mc.gameSettings.keyBindSneak;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -420057728) {
                  var18 = 1303937312;
                  if (var11.isKeyDown()) {
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var18)) {
                           case 110442390:
                           case 1830527545:
                              return;
                           case 263068206:
                              break;
                           case 598315458:
                           default:
                              break label93;
                        }
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 1841563906) {
                     var18 = 2092212420;
                     EntityPlayerSP var14 = mc.thePlayer;
                     var14.motionY = 0.08;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -442169821) {
                        return;
                     }
                     break label93;
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1566094003) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (423263404 ^ var18)) {
               int var10000 = 245357468 ^ var18;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 877152306 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (922638280 ^ var18)) {
                  var10000 = 616280433 ^ var18;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 1837488432 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1622784783 ^ var18)) {
                     var10000 = 1317138297 ^ var18;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 1841563906 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (263375693 ^ var18)) {
                        var10000 = 911484286 ^ var18;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -420057728 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (80335548 ^ var18)) {
                           var10000 = 479571080 ^ var18;
                           throw new IOException();
                        }
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -442169821) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1322175261 ^ var18)) {
            int var24 = 258584709 ^ var18;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 713752707 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (834493552 ^ var18)) {
               var24 = 1602960829 ^ var18;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   @Override
   public void onPacketSendEvent(C56 var1) {
      int var33 = 1816349901;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1645897323) {
         var33 = 1052329823;
         if (!(var1.getPacket() instanceof C03PacketPlayer)) {
            m2161(var33, 1038225233);
            return;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -171296007) {
            var33 = 295554372;
            C03PacketPlayer var4 = (C03PacketPlayer)var1.getPacket();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1930532320) {
               var33 = 1568602862;
               if (mc.gameSettings.keyBindSneak.isKeyDown()) {
                  return;
               }

               label299: {
                  label298: {
                     label297: {
                        label296: {
                           label327: {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -336078990) {
                                 var33 = 781041565;
                                 EntityPlayerSP var15 = mc.thePlayer;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1953365225) {
                                    break label327;
                                 }

                                 var33 = 1315877251;
                                 if (var15.isInWater()) {
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33)) {
                                          case 133577091:
                                          case 1181061488:
                                             return;
                                          case 1305944937:
                                             break;
                                          case 1684827218:
                                          default:
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1861040840) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 84429844);

                                             throw new IllegalAccessException("double");
                                       }
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1937083418) {
                                    break label296;
                                 }

                                 var33 = 2098346277;
                                 if (C358.isOnLiquid()) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -393098965) {
                                       break label296;
                                    }

                                    var33 = 1426104506;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1476065838) {
                                       var33 = 839716770;
                                       if (this.m2155()) {
                                          m2161(var33, 827738028);
                                          return;
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1872200431) {
                                          break label297;
                                       }

                                       var33 = 1261246640;
                                       double var22 = var4.y;
                                       double var30;
                                       if (this.f2137) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1500038530) {
                                             break label298;
                                          }

                                          var33 = 819120062;
                                          var30 = 0.001;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -2036974095) {
                                             break label297;
                                          }

                                          var33 = 942273150;

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33) != 215055869) {
                                                throw null;
                                             }

                                             throw new IllegalAccessException();
                                          } catch (IllegalAccessException var35) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var33)) {
                                                case -1051749391:
                                                   var33 = m2161(var33, 1357113446);
                                                   break;
                                                case 1843839721:
                                                   var33 = 2103390267;
                                                   break;
                                                default:
                                                   throw new IllegalAccessException("Error in hash");
                                             }
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1179701443) {
                                             break label298;
                                          }

                                          var33 ^= 810210285;
                                       } else {
                                          label281:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33)) {
                                                case 27727096:
                                                   var33 = 1135508650;
                                                case 412810362:
                                                   break label281;
                                                case 702306290:
                                                default:
                                                   break label298;
                                                case 1485873587:
                                             }
                                          }

                                          var30 = 0.0;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 494134610) {
                                             break label296;
                                          }

                                          var33 ^= 456045919;
                                       }

                                       double var24 = var22 - var30;
                                       var4.y = var24;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1006219350) {
                                          break label296;
                                       }

                                       var33 ^= 645274006;
                                       byte var28;
                                       if (this.f2137 == (2130104419 ^ var33)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -139033829) {
                                             break label296;
                                          }

                                          var33 ^= 1915987315;
                                          var28 = (byte)(214267153 ^ var33);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1714137216) {
                                             break label299;
                                          }

                                          var33 = m2161(var33, 1456928961);

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33) != 243644631) {
                                                throw null;
                                             }

                                             throw new IOException();
                                          } catch (IOException var34) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var33)) {
                                                case -1861040840:
                                                   var33 = 1803868364 ^ var33;
                                                   break;
                                                case -795054454:
                                                   var33 = 599068090 ^ var33;
                                                   break;
                                                default:
                                                   throw new IllegalAccessException("Error in hash");
                                             }
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -852229285) {
                                             break label298;
                                          }

                                          var33 ^= 1930733915;
                                       } else {
                                          label271:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33)) {
                                                case 100552009:
                                                   var33 ^= 1269958286;
                                                   break label271;
                                                case 1201150631:
                                                default:
                                                   break label299;
                                                case 1345677596:
                                                   break;
                                                case 1695707733:
                                                   break label271;
                                             }
                                          }

                                          var28 = (byte)(893703917 ^ var33);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1440303255) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1440303255) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != (73030414 ^ var33));

                                             int var51 = 433405406 ^ var33;
                                             throw new IOException("double");
                                          }

                                          var33 ^= 1073151965;
                                       }

                                       this.f2137 = (boolean)var28;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1435584896) {
                                          int var50 = 166289726 ^ var33;
                                          return;
                                       }
                                       break label298;
                                    }
                                    break label327;
                                 }

                                 label237:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33)) {
                                       case 39007141:
                                       case 1208819477:
                                          return;
                                       case 90291004:
                                       default:
                                          break label237;
                                       case 1300463369:
                                    }
                                 }
                              }

                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -336078990) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != (999676877 ^ var33));

                              int var43 = 1321806113 ^ var33;
                              throw new IOException("double");
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1953365225) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (749314427 ^ var33)) {
                                 int var60 = 419327649 ^ var33;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1476065838
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1208889378 ^ var33)) {
                                    var60 = 1806091808 ^ var33;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 494134610) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (966265205 ^ var33)) {
                              int var55 = 910408368 ^ var33;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -393098965 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (505847285 ^ var33)) {
                                 var55 = 256671754 ^ var33;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1937083418 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (549212861 ^ var33)) {
                                    var55 = 136967379 ^ var33;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -139033829
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1305108828 ^ var33)) {
                                       var55 = 10206862 ^ var33;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1006219350
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1090214255 ^ var33)) {
                                          var55 = 1793314609 ^ var33;
                                          throw new IllegalAccessException();
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1872200431) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (61951673 ^ var33)) {
                           int var52 = 874951317 ^ var33;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -2036974095 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1923942129 ^ var33)) {
                              var52 = 384421072 ^ var33;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1843839721 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (630533428 ^ var33)) {
                                 var52 = 1734795835 ^ var33;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -852229285) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (153403500 ^ var33)) {
                        int var46 = 881311368 ^ var33;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1179701443 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (2041208146 ^ var33)) {
                           var46 = 407872049 ^ var33;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1500038530 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1323315791 ^ var33)) {
                              var46 = 79160464 ^ var33;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1435584896 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (879730390 ^ var33)) {
                                 var46 = 2115891951 ^ var33;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1051749391) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1209608617 ^ var33)) {
                     int var44 = 211215882 ^ var33;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1714137216 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1647757539 ^ var33)) {
                        var44 = 426383799 ^ var33;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -171296007) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1471162223 ^ var33)) {
            int var10000 = 466314911 ^ var33;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1930532320 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1008181613 ^ var33)) {
               var10000 = 326272107 ^ var33;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1645897323 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (242423985 ^ var33)) {
                  var10000 = 1622153127 ^ var33;
                  throw new IOException("double");
               }
            }
         }
      }
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var51;
      label226: {
         label199: {
            label227: {
               label212: {
                  var51 = 852694703;
                  label157:
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1768376967) {
                     var51 = 1683719961;
                     String var31 = this.f2135.getMode();
                     this.setSuffix(var31);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 584857803) {
                        break label212;
                     }

                     var51 = 1522676522;
                     if (var1.isPre()) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -703489710) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -703489710) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 307864948);

                           throw new IOException("double");
                        }

                        var51 = 752998311;
                        if (this.f2136) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1729019193) {
                              break label199;
                           }

                           byte var8;
                           label207: {
                              var51 = 2104915826;
                              String var7 = this.f2135.getMode();
                              var8 = -1;
                              int var18 = var7.hashCode();
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var18 ^ var51)) {
                                 case 195192281:
                                    label176:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51)) {
                                          case 51771930:
                                             var51 = 2135824733;
                                             break label176;
                                          case 62674266:
                                          default:
                                             break label226;
                                          case 373028536:
                                             break label176;
                                          case 1518322954:
                                       }
                                    }

                                    String var32 = zlhwwkbcll(m2159(), var51);
                                    if (var7.equals(var32) != (2135824733 ^ var51)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -93271317) {
                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -93271317) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1662600898 ^ var51)) {
                                                int var56 = 1304131292 ^ var51;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1188105562
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1607448991 ^ var51)) {
                                                   var56 = 1033606173 ^ var51;
                                                   throw new RuntimeException("double");
                                                }
                                             }
                                          }
                                       }

                                       var51 = 46630875 ^ var51;
                                       var8 = (byte)(2106171014 ^ var51);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -330501069) {
                                          break label157;
                                       }

                                       var51 = 894680877 ^ var51;
                                       break label207;
                                    }

                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51)) {
                                          case 111619690:
                                             var51 ^= 932460790;
                                             break label207;
                                          case 182749884:
                                             break;
                                          case 1101939200:
                                             break label207;
                                          case 2056393889:
                                          default:
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 591633280) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != (911051850 ^ var51));

                                             int var10000 = 1366475814 ^ var51;
                                             throw new IllegalAccessException("double");
                                       }
                                    }
                              }

                              label186:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51)) {
                                    case 38245760:
                                       break label186;
                                    case 51771930:
                                       var51 = 1222255019;
                                       break label186;
                                    case 786317683:
                                    default:
                                       break label227;
                                    case 1656568016:
                                 }
                              }
                           }

                           label150:
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var8 ^ var51)) {
                              case 220654049:
                                 var51 ^= 1181296264;
                                 int var25 = mc.thePlayer.ticksExisted;
                                 byte var33 = (byte)(246613798 ^ var51);
                                 if (var25 % var33 == (246613795 ^ var51)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1972910360) {
                                       break label226;
                                    }

                                    var51 ^= 596665576;
                                    EntityPlayerSP var28 = mc.thePlayer;
                                    double var36 = mc.thePlayer.posX;
                                    double var40 = mc.thePlayer.posY;
                                    double var42 = var40 + 0.1;
                                    double var46 = mc.thePlayer.posZ;
                                    var28.setPosition(var36, var42, var46);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1763384921) {
                                       break label227;
                                    }

                                    var51 ^= 1468995035;
                                    break;
                                 } else {
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51)) {
                                          case 209376096:
                                             var51 ^= 1948217651;
                                          case 688677403:
                                             break label150;
                                          case 875530510:
                                          default:
                                             break label199;
                                          case 1536925218:
                                       }
                                    }
                                 }
                              default:
                                 var51 = m2161(var51, 846616507);
                           }
                        } else {
                           var51 = 2058122768;
                        }

                        byte var38 = (byte)(2058122768 ^ var51);
                        this.f2136 = (boolean)var38;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -714887037) {
                           int var61 = 2126775648 ^ var51;
                           return;
                        }
                        break label227;
                     }

                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51)) {
                           case 265820643:
                           case 1563755847:
                              return;
                           case 441964352:
                           default:
                              break label212;
                           case 1378929075:
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1768376967) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (35636213 ^ var51)) {
                        int var54 = 575482371 ^ var51;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -330501069 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1749351559 ^ var51)) {
                           var54 = 1828210258 ^ var51;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 584857803) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != (537506624 ^ var51));

               int var62 = 77264562 ^ var51;
               throw new IOException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -714887037) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1507161710 ^ var51)) {
                  int var59 = 1019225442 ^ var51;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1763384921 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1786278898 ^ var51)) {
                     var59 = 1458957236 ^ var51;
                     throw new IllegalAccessException();
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1729019193) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != (1181029473 ^ var51));

         int var58 = 863156212 ^ var51;
         throw new RuntimeException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -340542573) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (503351093 ^ var51)) {
            int var52 = 255272309 ^ var51;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1972910360 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1656157576 ^ var51)) {
               var52 = 721872652 ^ var51;
               throw new IOException("double");
            }
         }
      }
   }

   private boolean m2155() {
      int var58;
      label276: {
         label259: {
            var58 = 1220432636;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == 1173526498) {
               var58 = 865502777;
               AxisAlignedBB var15 = mc.thePlayer.getEntityBoundingBox();
               AxisAlignedBB var10 = var15.offset(0.0, -0.01, 0.0);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == -1665912375) {
                  var58 = 406220243;
                  int var11 = MathHelper.floor_double(var10.minX);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != -1045205352) {
                     break label259;
                  }

                  var58 = 1753252389;

                  label239:
                  while (true) {
                     int var40 = MathHelper.floor_double(var10.maxX);
                     byte var4 = (byte)(1753252388 ^ var58);
                     int var41 = var40 + var4;
                     if (var11 >= var41) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var58)) {
                              case 175674535:
                                 var58 ^= 1232349472;
                                 return (boolean)((byte)(569682693 ^ var58));
                              case 414728532:
                                 return (boolean)((byte)(569682693 ^ var58));
                              case 1861607385:
                              default:
                                 break label239;
                              case 2052101850:
                           }
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != 1141117227) {
                        break label259;
                     }

                     var58 ^= 1604753850;
                     int var12 = MathHelper.floor_double(var10.minZ);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != -1187980039) {
                        break label259;
                     }

                     var58 ^= 137044315;

                     while (true) {
                        int var45 = MathHelper.floor_double(var10.maxZ);
                        byte var48 = (byte)(1057831621 ^ var58);
                        int var46 = var45 + var48;
                        if (var12 >= var46) {
                           var58 = m2161(var58, 1641040301);
                           var11 += 1591571304 ^ var58;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != -152331446) {
                              break label259;
                           }

                           var58 = m2161(var58, 1009962177);

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var58) != 263250362) {
                                 throw null;
                              }

                              throw new IOException();
                           } catch (IOException var59) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var58)) {
                                 case -1167657037:
                                    var58 = 13940129 ^ var58;
                                    break;
                                 case 394132803:
                                    var58 = m2161(var58, 360174847);
                                    break;
                                 default:
                                    throw new IllegalAccessException("Error in hash");
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != -1128047941) {
                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != -19322224) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (737716915 ^ var58)) {
                                       int var68 = 1588828870 ^ var58;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == -1128047941
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (1472244228 ^ var58)) {
                                          var68 = 1554532876 ^ var58;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }

                              var58 = 521726322 ^ var58;
                              break;
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != -127281631) {
                           break label239;
                        }

                        var58 ^= 1835675248;
                        WorldClient var29 = mc.theWorld;
                        double var50 = var11;
                        double var53 = var10.minY;
                        double var55 = var12;
                        BlockPos var47 = new BlockPos(var50, var53, var55);
                        IBlockState var30 = var29.getBlockState(var47);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != -1825004126) {
                           break label259;
                        }

                        var58 = 869765018 ^ var58;
                        Block var13 = var30.getBlock();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != 226810227) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != 226810227) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != (558917782 ^ var58));

                           int var67 = 1803887841 ^ var58;
                           throw new IllegalAccessException("double");
                        }

                        var58 = 681290887 ^ var58;
                        if (var13 instanceof BlockLiquid != (1227569065 ^ var58)) {
                           var58 = m2161(var58, 579482898);
                        } else {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != 1230617930) {
                              break label276;
                           }

                           var58 ^= 1513627716;
                           if (var13 instanceof BlockAir == (320018413 ^ var58)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == -1734819992) {
                                 var58 = 1390807511 ^ var58;
                                 return (boolean)((byte)(1106583099 ^ var58));
                              }
                              break label259;
                           }

                           label199:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var58)) {
                                 case 11309262:
                                    break;
                                 case 83160392:
                                    var58 ^= 2024936790;
                                    break label199;
                                 case 1063191059:
                                 default:
                                    break label276;
                                 case 1252967311:
                                    break label199;
                              }
                           }
                        }

                        var12 += 1805714106 ^ var58;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != 1560810971) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != 1560810971) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != (89527994 ^ var58));

                           int var66 = 248783190 ^ var58;
                           throw new IOException("double");
                        }

                        var58 = 1954162665 ^ var58;

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var58) != 230197141) {
                              throw null;
                           }

                           throw new IOException();
                        } catch (IOException var60) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var58)) {
                              case -805915816:
                                 var58 = 1508228090 ^ var58;
                                 break;
                              case -19322224:
                                 var58 = 1606437059 ^ var58;
                                 break;
                              default:
                                 throw new RuntimeException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != 14380170) {
                              break label259;
                           }

                           var58 ^= 2132170581;
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != -1665912375) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (1381063472 ^ var58)) {
                  int var70 = 1125981658 ^ var58;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == -127281631 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (1392689573 ^ var58)) {
                     var70 = 1405306669 ^ var58;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == 1173526498 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (1018629659 ^ var58)) {
                        var70 = 1702684910 ^ var58;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != -1734819992) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (1238839588 ^ var58)) {
               int var73 = 1696244260 ^ var58;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == 262730194 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (1690579106 ^ var58)) {
                  var73 = 1173619015 ^ var58;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == 1141117227 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (1904378398 ^ var58)) {
                     var73 = 1044652341 ^ var58;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == -152331446 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (160663288 ^ var58)) {
                        var73 = 1414039737 ^ var58;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == -1825004126 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (1362692105 ^ var58)) {
                           var73 = 1606494985 ^ var58;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == -1045205352 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (689988803 ^ var58)) {
                              var73 = 22949520 ^ var58;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == 14380170 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (526959342 ^ var58)) {
                                 var73 = 1198477575 ^ var58;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == -1187980039 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (169249011 ^ var58)
                                    )
                                  {
                                    var73 = 367033025 ^ var58;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == -1167657037
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (274246099 ^ var58)) {
                                       var73 = 1697360867 ^ var58;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == -805915816
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) == (1316822329 ^ var58)) {
                                          var73 = 120705999 ^ var58;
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
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != 1230617930) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var58) != (1710783146 ^ var58));

      int var10000 = 1659936781 ^ var58;
      throw new IllegalAccessException("double");
   }

   static {
      f2141[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2141[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2141[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f2141[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f2141[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f2141[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f2141[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f2141[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f2141[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f2141[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f2141[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f2141[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f2141[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f2141[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2141[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var3 = new Random(-1484965488305392294L).nextInt();
      f2138 = -1794201770 ^ var3;
   }

   public static String zlhwwkbcll(byte[] var0, int var1) {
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
      String var29 = f2140;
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

   private static byte[] m2156() {
      return new byte[]{0, 0, 0, 5, 0, 0, 0, 0};
   }

   private static byte[] m2157() {
      return new byte[]{0, 0, 0, 3, 0, 0, 0, 5};
   }

   private static byte[] m2158() {
      return new byte[]{0, 0, 0, 3, 0, 0, 0, 8};
   }

   private static byte[] m2159() {
      return new byte[]{0, 0, 0, 5, 0, 0, 0, 11};
   }

   private static byte[] m2160() {
      return new byte[]{49, 110, 55, 80, 55, 66, 50, 66, 51, 66, 57, 125, 51, 115, 54, 101, 51, 127, 53, 115, 55, 102, 50, 103, 51, 80, 56, 64, 52, 66, 51, 64};
   }

   private static int m2161(int var0, int var1) {
      return var1 ^ var0;
   }
}
