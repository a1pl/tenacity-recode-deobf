package a.modules.impl.player;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockEnderChest;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.StringUtils;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C346 extends C72 {
   private final C295 f2146;
   private final C295 f2147;
   private static int f2148;
   private transient int f2149;
   private static byte[] f2150 = m2187();
   private static String[] f2151 = new String[18];

   public C346() {
      int var24 = 1577243358;
      C16 var3 = C16.PLAYER;
      super("AutoTool", var3, "switches to the best tool");

      label24:
      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var24)) {
            case 103097996:
            case 473116835:
               var24 = 1927802432;
               this.f2149 = 572274361 ^ f2148;

               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var24)) {
                     case 88817909:
                     default:
                        throw new IOException();
                     case 175562210:
                        break;
                     case 245444475:
                        var24 = 1032118626;
                     case 544062022:
                        break label24;
                  }
               }
            case 248161354:
            default:
               throw new IOException();
            case 1034719191:
         }
      }

      var24 = 426740720 ^ var24;
      C295 var9 = new C295("AutoSword", true);
      this.f2146 = var9;
      var24 = 779091354 ^ var24;
      C295 var10 = new C295("Hypixel Mode", true);
      this.f2147 = var10;
      var24 = 1067958110 ^ var24;
      C41[] var12 = new C41[2];
      C295 var19 = this.f2146;
      var12[0] = var19;
      C295 var21 = this.f2147;
      var12[1] = var21;
      this.addSettings(var12);
      int var10000 = 1192840476 ^ var24;
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var38 = 336681955;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1601511656) {
         var38 = 1331698507;
         if (!var1.isPre()) {
            m2189(var38, 1849574998);
         } else {
            label406: {
               label460: {
                  label453: {
                     label454: {
                        label401: {
                           label400: {
                              label399: {
                                 label398: {
                                    label429: {
                                       label379:
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 2063653466) {
                                          var38 = 473886290;
                                          if (mc.objectMouseOver != null) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -503876976) {
                                                break label400;
                                             }

                                             var38 = 998944271;
                                             if (mc.gameSettings.keyBindAttack.isKeyDown()) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -598380423) {
                                                   break label454;
                                                }

                                                var38 = 2083937674;
                                                MovingObjectPosition var5 = mc.objectMouseOver;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -508367789) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -508367789) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1893984113);

                                                   throw new IOException("double");
                                                }

                                                var38 = 760128925;
                                                if (var5.entityHit != null) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1786064105) {
                                                      break label406;
                                                   }

                                                   var38 = 513452393;
                                                   this.m2186();
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -187348152) {
                                                      break label379;
                                                   }

                                                   label368:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                                         case 189511329:
                                                            var38 = 2020610608;
                                                            break label368;
                                                         case 1229189158:
                                                            break;
                                                         case 1620954663:
                                                            break label368;
                                                         case 1961151432:
                                                         default:
                                                            break label460;
                                                      }
                                                   }

                                                   try {
                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38) != 156851021) {
                                                         throw null;
                                                      }

                                                      throw new IOException();
                                                   } catch (IOException var41) {
                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var38)) {
                                                         case -1014984317:
                                                            var38 = 883712342 ^ var38;
                                                            break;
                                                         case 1445353122:
                                                            var38 = m2189(var38, 102283698);
                                                            break;
                                                         default:
                                                            throw new IllegalAccessException("Error in hash");
                                                      }
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1726192434) {
                                                      break label429;
                                                   }

                                                   label330:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                                         case 82531145:
                                                            var38 ^= 1509086074;
                                                         case 791462678:
                                                            break label330;
                                                         case 1679557136:
                                                            break;
                                                         case 1690838450:
                                                         default:
                                                            break label400;
                                                      }
                                                   }
                                                } else {
                                                   label361:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                                         case 130567598:
                                                            var38 = 1392826108;
                                                            break label361;
                                                         case 1166196397:
                                                         default:
                                                            break label454;
                                                         case 1384097241:
                                                            break label361;
                                                         case 1673743614:
                                                      }
                                                   }

                                                   if (var5.getBlockPos() != null) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1742293022) {
                                                         break label398;
                                                      }

                                                      var38 ^= 958480215;
                                                      BlockPos var6 = var5.getBlockPos();
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1362054491) {
                                                         break label453;
                                                      }

                                                      var38 = 902241635 ^ var38;
                                                      WorldClient var24 = mc.theWorld;
                                                      Block var7 = var24.getBlockState(var6).getBlock();
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -15227326) {
                                                         break label460;
                                                      }

                                                      var38 = 128403863 ^ var38;
                                                      if (this.m2184(var7, var6) != (1480965471 ^ var38)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1037178118) {
                                                            int var46 = 1129358125 ^ var38;
                                                            return;
                                                         }

                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1037178118) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != (13840538 ^ var38));

                                                         int var10000 = 1360374541 ^ var38;
                                                         throw new IllegalAccessException("double");
                                                      }

                                                      label352:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                                            case 30732351:
                                                            default:
                                                               break label399;
                                                            case 185026221:
                                                               var38 ^= 1451191380;
                                                               break label352;
                                                            case 1346513700:
                                                               break;
                                                            case 2127526371:
                                                               break label352;
                                                         }
                                                      }

                                                      this.m2185(var7);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1909885016) {
                                                         break label429;
                                                      }

                                                      var38 ^= 454324503;
                                                   } else {
                                                      var38 = m2189(var38, 1177188064);
                                                   }
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1451949856) {
                                                   break label401;
                                                }

                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                                      case 151667480:
                                                         var38 ^= 1608116678;
                                                      case 2085123552:
                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38) != 20927969) {
                                                               throw null;
                                                            }

                                                            throw new IllegalAccessException();
                                                         } catch (IllegalAccessException var40) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var38)) {
                                                               case -197606648:
                                                                  var38 = m2189(var38, 2099421420);
                                                                  break;
                                                               case 1471827666:
                                                                  var38 ^= 693301591;
                                                                  break;
                                                               default:
                                                                  throw new RuntimeException("Error in hash");
                                                            }
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 489538667) {
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                                                  case 17921588:
                                                                     int var52 = 1123804560 ^ var38;
                                                                     return;
                                                                  case 429865318:
                                                                  default:
                                                                     break label406;
                                                                  case 503367577:
                                                                     return;
                                                                  case 1840369791:
                                                               }
                                                            }
                                                         }
                                                         break label400;
                                                      case 1409247205:
                                                      default:
                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1461037327) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (2116267058 ^ var38)) {
                                                               int var49 = 790943720 ^ var38;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -197606648
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (175381942 ^ var38)) {
                                                                  var49 = 466578171 ^ var38;
                                                                  throw new IOException("double");
                                                               }
                                                            }
                                                         }
                                                      case 1815132352:
                                                   }
                                                }
                                             }

                                             label392:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                                   case 56396471:
                                                      var38 = 1899573790;
                                                      break label392;
                                                   case 249849396:
                                                   default:
                                                      break label401;
                                                   case 1101284055:
                                                      break;
                                                   case 1460192392:
                                                      break label392;
                                                }
                                             }
                                          } else {
                                             label386:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                                   case 112849280:
                                                      var38 = 1899573790;
                                                      break label386;
                                                   case 391134205:
                                                      break;
                                                   case 657588939:
                                                   default:
                                                      break label429;
                                                   case 1423722106:
                                                      break label386;
                                                }
                                             }
                                          }

                                          if (C86.target != null) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1983278861) {
                                                break label398;
                                             }

                                             var38 ^= 606619642;
                                             this.m2186();
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1467240670) {
                                                break label399;
                                             }

                                             var38 = 1493183781 ^ var38;

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38) != 123836388) {
                                                   throw null;
                                                }

                                                throw new IllegalAccessException();
                                             } catch (IllegalAccessException var39) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var38)) {
                                                   case -1461037327:
                                                      var38 = m2189(var38, 1761547345);
                                                      break;
                                                   case 1619707400:
                                                      var38 = m2189(var38, 1374881358);
                                                      break;
                                                   default:
                                                      throw new IOException("Error in hash");
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -283970438) {
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                                      case 99011287:
                                                         int var66 = 2092696466 ^ var38;
                                                         return;
                                                      case 1248683980:
                                                         break;
                                                      case 1535034659:
                                                         return;
                                                      case 1863029722:
                                                      default:
                                                         break label453;
                                                   }
                                                }
                                             }
                                             break label429;
                                          }

                                          var38 = 765175303 ^ var38;
                                          C327.release(this);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -451632950) {
                                             int var60 = 2113718532 ^ var38;
                                             return;
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -187348152) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (2136415227 ^ var38)) {
                                             int var57 = 1380492380 ^ var38;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -451632950
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (927226656 ^ var38)) {
                                                var57 = 1843466425 ^ var38;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 2063653466
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (830364396 ^ var38)) {
                                                   var57 = 1519680171 ^ var38;
                                                   throw new IllegalAccessException("double");
                                                }
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -283970438) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1213729014 ^ var38)) {
                                          int var61 = 1552271964 ^ var38;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1909885016
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (2037412252 ^ var38)) {
                                             var61 = 1100379893 ^ var38;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -660016240
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1766586478 ^ var38)) {
                                                var61 = 1708403842 ^ var38;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1726192434
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (246626098 ^ var38)) {
                                                   var61 = 147284171 ^ var38;
                                                   throw new IllegalAccessException();
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1014984317) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1025615554 ^ var38)) {
                                       int var69 = 658770089 ^ var38;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1742293022
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (659269205 ^ var38)) {
                                          var69 = 487653731 ^ var38;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1983278861
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1846627227 ^ var38)) {
                                             var69 = 1864024932 ^ var38;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 183691497
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1423402440 ^ var38)) {
                                                var69 = 27510134 ^ var38;
                                                throw new RuntimeException("double");
                                             }
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1467240670) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (2134253059 ^ var38)) {
                                    int var67 = 1796970734 ^ var38;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1471827666
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (495018923 ^ var38)) {
                                       var67 = 694627669 ^ var38;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 489538667) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1121225435 ^ var38)) {
                                 int var55 = 1382192254 ^ var38;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -503876976 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1054992994 ^ var38)
                                    )
                                  {
                                    var55 = 903178578 ^ var38;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1451949856) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != (1272555501 ^ var38));

                        int var53 = 1579640081 ^ var38;
                        throw new IllegalAccessException("double");
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -598380423) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != (293424195 ^ var38));

                     int var54 = 1443305112 ^ var38;
                     throw new IllegalAccessException("double");
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1362054491) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != (1883106053 ^ var38));

                  int var65 = 13529032 ^ var38;
                  throw new IOException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1445353122) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1993606703 ^ var38)) {
                     int var47 = 1997380435 ^ var38;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -15227326 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (2029109472 ^ var38)) {
                        var47 = 1655842995 ^ var38;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1786064105) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != (1729736884 ^ var38));

            int var51 = 58786666 ^ var38;
            throw new IllegalAccessException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1601511656) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 684368274);

         throw new IllegalAccessException("double");
      }
   }

   @Override
   public void onDisable() {
      int var4 = 325077653;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == -1694346072) {
         var4 = 1372376298;
         C327.release(this);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1905891502) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1230302174) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1800941790
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1905891502
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 144202967
            );

            throw new IllegalAccessException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1694346072) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 411930328);

         throw new IllegalAccessException("double");
      }
   }

   private boolean m2184(Block var1, BlockPos var2) {
      int var47;
      label195: {
         var47 = 66434874;
         label164:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 531478992) {
            var47 = 1946483006;
            if (!this.f2147.isEnabled()) {
               var47 = 1546967336;
               return (boolean)((byte)(1546967336 ^ var47));
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1608005133) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1608005133) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1380879440);

               throw new IllegalAccessException("double");
            }

            var47 = 824771366;
            if (!(var1 instanceof BlockChest)) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1991763663) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1991763663) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1563426844);

                  throw new RuntimeException("double");
               }

               var47 = 1986983130;
               if (!(var1 instanceof BlockEnderChest)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1284004141) {
                     var47 = 1546967336;
                     return (boolean)((byte)(1546967336 ^ var47));
                  }
                  break label195;
               }

               label180:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                     case 91655176:
                        var47 = 100288903;
                        break label180;
                     case 1890482497:
                        break;
                     case 2005079182:
                     default:
                        break label164;
                     case 2063986879:
                        break label180;
                  }
               }
            } else {
               var47 = m2189(var47, 886262433);
            }

            byte var6 = (byte)(100288902 ^ var47);
            byte var7 = (byte)(100288902 ^ var47);
            byte var8 = (byte)(100288902 ^ var47);
            BlockPos var41 = var2.add((int)var6, (int)var7, (int)var8);
            AxisAlignedBB var18 = new AxisAlignedBB(var2, var41);
            AxisAlignedBB var9 = var18.expand(2.0, 2.0, 2.0);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 802311224) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 802311224) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (156012166 ^ var47));

               int var67 = 1407344625 ^ var47;
               throw new IllegalAccessException("double");
            }

            var47 = 535764096 ^ var47;
            WorldClient var21 = mc.theWorld;
            Iterator var10 = var21.getEntitiesWithinAABB(Entity.class, var9).iterator();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -794122184) {
               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -203840471) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1676768187 ^ var47)) {
                     int var65 = 1753382794 ^ var47;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -794122184 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1923811702 ^ var47)) {
                        var65 = 1328666538 ^ var47;
                        throw new IOException("double");
                     }
                  }
               }
            }

            var47 = 338672494 ^ var47;

            while (true) {
               if (var10.hasNext() == (238743145 ^ var47)) {
                  var47 = 122020954 ^ var47;
                  return (boolean)((byte)(159320627 ^ var47));
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1909945160) {
                  break;
               }

               var47 = 763841196 ^ var47;
               Entity var11 = (Entity)var10.next();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 502081065) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 502081065) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (1621943124 ^ var47));

                  int var62 = 480116777 ^ var47;
                  throw new IOException("double");
               }

               var47 = 1469282306 ^ var47;
               String var31 = StringUtils.stripControlCodes(var11.getName());
               String var39 = dwnucecpsh(m2188(), var47);
               if (var31.contains(var39) != (1949228231 ^ var47)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1586043333) {
                     var47 = 1003982242 ^ var47;
                     return (boolean)((byte)(1341739364 ^ var47));
                  }
                  break label195;
               }

               var47 = m2189(var47, 1263721319);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -69190399) {
                  break label195;
               }

               var47 = 17249061 ^ var47;

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47) != 151948218) {
                     throw null;
                  }

                  throw new IOException();
               } catch (IOException var48) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var47)) {
                     case -711361496:
                        var47 = 85971736 ^ var47;
                        break;
                     case -203840471:
                        var47 = 567789592 ^ var47;
                        break;
                     default:
                        throw new IOException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -43522840) {
                     break label195;
                  }

                  var47 ^= 295047924;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1909945160) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1397171853 ^ var47)) {
               int var63 = 1231580254 ^ var47;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 531478992 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1419969842 ^ var47)) {
                  var63 = 1339606461 ^ var47;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -69190399) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1167008024 ^ var47)) {
            int var10000 = 966919852 ^ var47;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1284004141 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1231842790 ^ var47)) {
               var10000 = 832334714 ^ var47;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -43522840 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1192888520 ^ var47)) {
                  var10000 = 667020512 ^ var47;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1274565016 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (2107547007 ^ var47)) {
                     var10000 = 2092141485 ^ var47;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 2143980330 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (2025333432 ^ var47)) {
                        var10000 = 1116595683 ^ var47;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1586043333 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1571635457 ^ var47)) {
                           var10000 = 2077044503 ^ var47;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void m2185(Block var1) {
      int var38;
      label269: {
         label268: {
            label267: {
               label266: {
                  label282: {
                     var38 = 1614704193;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 32731659) {
                        var38 = 1680615977;
                        float var5 = 1.0F;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 560025931) {
                           break label282;
                        }

                        var38 = 1974136002;
                        int var6 = -1;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1386781165) {
                           break label266;
                        }

                        var38 = 129913844;
                        int var7 = 0;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1039310752) {
                           break label267;
                        }

                        var38 = 764656965;

                        while (true) {
                           byte var3 = (byte)(764656972 ^ var38);
                           if (var7 >= var3) {
                              var38 = m2189(var38, 935867227);
                              byte var28 = (byte)(-442207775 ^ var38);
                              if (var6 == var28) {
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                       case 51476737:
                                          int var55 = 822365456 ^ var38;
                                          return;
                                       case 184478982:
                                          return;
                                       case 529425355:
                                       default:
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -648025936) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != (1199224894 ^ var38));

                                          int var54 = 749605745 ^ var38;
                                          throw new IllegalAccessException("double");
                                       case 1149486893:
                                    }
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -757305104) {
                                 break label267;
                              }

                              var38 = 542290690 ^ var38;
                              byte var4 = (byte)(973683976 ^ var38);
                              C327.selectVisible(this, var6, var4);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -800462623) {
                                 int var53 = 290913810 ^ var38;
                                 return;
                              }
                              break label282;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1822288425) {
                              break label282;
                           }

                           var38 = 940614155 ^ var38;
                           ItemStack[] var19 = mc.thePlayer.inventory.mainInventory;
                           ItemStack var8 = var19[var7];
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1407649168) {
                              break label268;
                           }

                           var38 = 1124025749 ^ var38;
                           if (var8 == null) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1142761766) {
                                 break label282;
                              }

                              var38 = 1968536146 ^ var38;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 289997897) {
                                 break;
                              }

                              var38 = 635369139 ^ var38;

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38) != 125329185) {
                                    throw null;
                                 }

                                 throw new IOException();
                              } catch (IOException var36) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var38)) {
                                    case -809788104:
                                       var38 = m2189(var38, 1781877756);
                                       break;
                                    case 1069461968:
                                       var38 = m2189(var38, 1949691489);
                                       break;
                                    default:
                                       throw new RuntimeException("Error in hash");
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1643003173) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1643003173) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != (1623871309 ^ var38));

                                    int var10000 = 1150612377 ^ var38;
                                    throw new IOException("double");
                                 }

                                 var38 = 2120772169 ^ var38;
                              }
                           } else {
                              label244:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                    case 159426420:
                                       var38 ^= 915203330;
                                    case 8808662:
                                       float var9 = var8.getStrVsBlock(var1);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 260439755) {
                                          break label266;
                                       }

                                       var38 = 1294811226 ^ var38;
                                       float var67;
                                       if (((var67 = var9 - var5) == 0.0F ? 0 : (var67 < 0.0F ? -1 : 1)) > (752746371 ^ var38)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1727003673) {
                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1069461968) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (703845777 ^ var38)) {
                                                   int var49 = 28863290 ^ var38;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1727003673
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (787612264 ^ var38)) {
                                                      var49 = 295055760 ^ var38;
                                                      throw new RuntimeException("double");
                                                   }
                                                }
                                             }
                                          }

                                          var38 = 1955852396 ^ var38;
                                          var5 = var9;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1032814726) {
                                             var38 ^= 728260020;
                                             var6 = var7;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1724738853) {
                                                break label282;
                                             }

                                             var38 = 2123104329 ^ var38;
                                             break label244;
                                          }
                                       } else {
                                          var38 = 561491345 ^ var38;
                                          break label244;
                                       }
                                    case 230367141:
                                    default:
                                       break label269;
                                    case 278714876:
                                 }
                              }
                           }

                           var7 += 229265939 ^ var38;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1834127504) {
                              break label268;
                           }

                           var38 = 1558406459 ^ var38;

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38) != 226331542) {
                                 throw null;
                              }

                              throw new RuntimeException();
                           } catch (RuntimeException var37) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var38)) {
                                 case -1974879926:
                                    var38 = 236965646 ^ var38;
                                    break;
                                 case -648025936:
                                    var38 = 1149044017 ^ var38;
                                    break;
                                 default:
                                    throw new RuntimeException("Error in hash");
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -88620742) {
                                 break label266;
                              }

                              var38 ^= 1925530978;
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 32731659) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1555730625 ^ var38)) {
                           int var45 = 421814056 ^ var38;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1526601841 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (232584707 ^ var38)) {
                              var45 = 848922746 ^ var38;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 289997897 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1019698530 ^ var38)) {
                                 var45 = 653616514 ^ var38;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -809788104) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1145945140 ^ var38)) {
                        int var61 = 617413533 ^ var38;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1724738853 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (281770403 ^ var38)) {
                           var61 = 429325707 ^ var38;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 560025931 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (798742175 ^ var38)) {
                              var61 = 486746412 ^ var38;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1142761766 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (165529968 ^ var38)) {
                                 var61 = 1282235541 ^ var38;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1822288425 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (12109022 ^ var38)) {
                                    var61 = 832832242 ^ var38;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -800462623
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (904292865 ^ var38)) {
                                       var61 = 1340678488 ^ var38;
                                       throw new IllegalAccessException();
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 260439755) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (629333398 ^ var38)) {
                     int var58 = 1452530405 ^ var38;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -88620742 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (408640214 ^ var38)) {
                        var58 = 1071805921 ^ var38;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1386781165 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (716072751 ^ var38)) {
                           var58 = 653418308 ^ var38;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1039310752) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (874983773 ^ var38)) {
                  int var56 = 265254521 ^ var38;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -757305104 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1645493869 ^ var38)) {
                     var56 = 1674136086 ^ var38;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1407649168) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (140422538 ^ var38)) {
               int var51 = 588928180 ^ var38;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1834127504 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (412433403 ^ var38)) {
                  var51 = 45168954 ^ var38;
                  throw new IOException("double");
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1032814726) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != (1857476281 ^ var38));

      int var48 = 1547899506 ^ var38;
      throw new IOException("double");
   }

   private void m2186() {
      int var38;
      label299: {
         label269: {
            label268: {
               label267: {
                  label266: {
                     label300: {
                        var38 = 1265691469;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1535597162) {
                           var38 = 498125336;
                           if (!this.f2146.isEnabled()) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -309964608) {
                                 return;
                              }
                              break label268;
                           }

                           var38 = 1694457732;
                           float var4 = 1.0F;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 670759971) {
                              break label300;
                           }

                           var38 = 1395227678;
                           int var5 = -1;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1723080462) {
                              break label300;
                           }

                           var38 = 1649907421;
                           int var6 = 0;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 314357483) {
                              break label266;
                           }

                           var38 = 2067251440;

                           label263:
                           while (true) {
                              byte var2 = (byte)(2067251449 ^ var38);
                              if (var6 >= var2) {
                                 label243:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                       case 247234278:
                                          var38 ^= 1412359047;
                                          break label243;
                                       case 410317618:
                                          break;
                                       case 947871237:
                                          break label243;
                                       case 1263292283:
                                       default:
                                          break label263;
                                    }
                                 }

                                 byte var32 = (byte)(-790176632 ^ var38);
                                 if (var5 == var32) {
                                    int var48 = 1969281292 ^ var38;
                                    return;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 2026445753) {
                                    var38 ^= 1060137567;
                                    byte var3 = (byte)(271141180 ^ var38);
                                    C327.selectVisible(this, var5, var3);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -2125838016) {
                                       int var47 = 1246802771 ^ var38;
                                       return;
                                    }
                                 }
                                 break label267;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -641857661) {
                                 break label300;
                              }

                              var38 ^= 1650770344;
                              ItemStack[] var20 = mc.thePlayer.inventory.mainInventory;
                              ItemStack var7 = var20[var6];
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -896005440) {
                                 break label268;
                              }

                              var38 ^= 59984092;
                              if (var7 == null) {
                                 var38 = m2189(var38, 2136062928);
                              } else {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -704492512) {
                                    break label299;
                                 }

                                 var38 ^= 494368579;
                                 if (var7.getItem() instanceof ItemSword != (129449671 ^ var38)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1035597368) {
                                       break label267;
                                    }

                                    var38 ^= 208890849;
                                    float var27 = C192.getSwordStrength(var7);
                                    float var61;
                                    if (((var61 = var27 - var4) == 0.0F ? 0 : (var61 < 0.0F ? -1 : 1)) > (197416230 ^ var38)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1579329840) {
                                          break label267;
                                       }

                                       var38 = 936938325 ^ var38;
                                       var4 = C192.getSwordStrength(var7);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -521735271) {
                                          break label266;
                                       }

                                       var38 = 1114816153 ^ var38;
                                       var5 = var6;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -210565293) {
                                          break label300;
                                       }

                                       var38 ^= 469734078;
                                    } else {
                                       label217:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                             case 114061117:
                                                var38 ^= 1851107186;
                                                break label217;
                                             case 212726047:
                                             default:
                                                break label299;
                                             case 611383281:
                                                break;
                                             case 1653791334:
                                                break label217;
                                          }
                                       }
                                    }
                                 } else {
                                    label230:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                          case 121359725:
                                             var38 ^= 1646709907;
                                             break label230;
                                          case 898429074:
                                             break;
                                          case 1824301681:
                                          default:
                                             break label269;
                                          case 2050496550:
                                             break label230;
                                       }
                                    }
                                 }
                              }

                              var6 += 1704063573 ^ var38;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 747606691) {
                                 break label269;
                              }

                              label186:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                    case 80388115:
                                       var38 ^= 1974558424;
                                    case 609775327:
                                       break label186;
                                    case 1889883830:
                                       break;
                                    case 1989774955:
                                    default:
                                       break label268;
                                 }
                              }

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38) != 255811183) {
                                    throw null;
                                 }

                                 throw new IOException();
                              } catch (IOException var39) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var38)) {
                                    case -2130353056:
                                       var38 ^= 2064629992;
                                       break;
                                    case -276410374:
                                       var38 = m2189(var38, 920626587);
                                       break;
                                    default:
                                       throw new IllegalAccessException("Error in hash");
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1501258531) {
                                    break label300;
                                 }

                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                       case 262900014:
                                          var38 ^= 270052500;
                                          continue label263;
                                       case 556123070:
                                       default:
                                          break label300;
                                       case 1700388068:
                                          break;
                                       case 1920821539:
                                          continue label263;
                                    }
                                 }
                              }
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1535597162) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != (1573757334 ^ var38));

                        int var42 = 218584766 ^ var38;
                        throw new RuntimeException("double");
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1723080462) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (40244415 ^ var38)) {
                           int var51 = 395755690 ^ var38;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 670759971 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (168117406 ^ var38)) {
                              var51 = 1547288938 ^ var38;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 189150091 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (476636615 ^ var38)) {
                                 var51 = 1646253005 ^ var38;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -210565293 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (568593238 ^ var38)) {
                                    var51 = 5723440 ^ var38;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -2130353056
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1758949755 ^ var38)) {
                                       var51 = 1130733435 ^ var38;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -741354534
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (314567808 ^ var38)) {
                                          var51 = 1022010662 ^ var38;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -641857661
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (761519260 ^ var38)) {
                                             var51 = 2139334324 ^ var38;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1501258531
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (451574445 ^ var38)) {
                                                var51 = 322485837 ^ var38;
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

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 314357483) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (277595910 ^ var38)) {
                        int var49 = 52492175 ^ var38;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -521735271 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (639992430 ^ var38)) {
                           var49 = 1511436485 ^ var38;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1579329840) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1059919204 ^ var38)) {
                     int var43 = 1043622451 ^ var38;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1035597368 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (818325739 ^ var38)) {
                        var43 = 1400681824 ^ var38;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -2125838016 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (357336421 ^ var38)) {
                           var43 = 82437578 ^ var38;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 2026445753 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1999684186 ^ var38)) {
                              var43 = 1938538936 ^ var38;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -896005440) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1551607204 ^ var38)) {
                  int var59 = 1340990930 ^ var38;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -309964608 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1236244541 ^ var38)) {
                     var59 = 194575980 ^ var38;
                     throw new IOException("double");
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 747606691) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != (418667076 ^ var38));

         int var41 = 1311523757 ^ var38;
         throw new IOException("double");
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -704492512) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != (2090875434 ^ var38));

      int var10000 = 222386399 ^ var38;
      throw new IOException("double");
   }

   static {
      f2151[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2151[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2151[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2151[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2151[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2151[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2151[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2151[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2151[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2151[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2151[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2151[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2151[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2151[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2151[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2151[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2151[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2151[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(1778144616835387657L).nextInt();
      f2148 = -834946580 ^ var3;
   }

   public static String dwnucecpsh(byte[] var0, int var1) {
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
         byte[] var28 = f2150;
         int var35 = f2150.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m2187() {
      return new byte[]{
         5,
         68,
         41,
         74,
         47,
         52,
         26,
         23,
         118,
         50,
         26,
         69,
         70,
         47,
         70,
         118,
         4,
         101,
         101,
         121,
         102,
         57,
         114,
         74,
         52,
         36,
         55,
         2,
         67,
         7,
         9,
         76,
         118,
         110,
         71,
         48,
         64,
         14,
         118,
         106,
         74,
         24,
         119,
         109,
         74,
         8,
         35,
         18,
         12,
         105,
         22
      };
   }

   private static byte[] m2188() {
      return new byte[]{-54, -126, 29, 55, 29, 67, 34, 117, 69, 76, 43, 47, 114, 95, 116, 16};
   }

   private static int m2189(int var0, int var1) {
      return var1 ^ var0;
   }
}
