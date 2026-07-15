package a.core.util;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockBeacon;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockSand;
import net.minecraft.block.material.Material;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C117 implements C387 {
   private static int f671;
   private transient int f672;
   private static String f673 = ByteBuffer.wrap(m486()).asCharBuffer().toString();
   private static String[] f674 = new String[18];

   public C117() {
      int var4 = 1894822964;
      super();
      m487(var4, 994354082);
      var4 = 1270093718;
      this.f672 = 1519221178 ^ f671;
      m487(var4, 240290323);
   }

   public static double getYLevel() {
      double var4 = mc.thePlayer.posY;
      return var4 - 1.0;
   }

   public static C117.BlockCache getBlockInfo() {
      int var80 = 1706242475;
      double var67 = mc.thePlayer.posX;
      double var3 = getYLevel();
      double var77 = mc.thePlayer.posZ;
      BlockPos var0 = new BlockPos(var67, var3, var77);
      BlockPos var6 = var0;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == 765037915) {
         var80 = 1294742461;
         WorldClient var18 = mc.theWorld;
         if (!(var18.getBlockState(var0).getBlock() instanceof BlockAir)) {
            m487(var80, 210986149);
            return null;
         } else {
            label481: {
               label551: {
                  label479: {
                     label478: {
                        label477: {
                           label476: {
                              label517: {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == 1768005098) {
                                    var80 = 1156417816;
                                    int var7 = 0;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 661407938) {
                                       break label517;
                                    }

                                    var80 = 1321247253;

                                    label473:
                                    while (true) {
                                       byte var56 = (byte)(1321247249 ^ var80);
                                       if (var7 >= var56) {
                                          m487(var80, 260044045);
                                          return null;
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 1980043434) {
                                          break;
                                       }

                                       var80 = 827478300 ^ var80;
                                       int var8 = (byte)(2140336905 ^ var80);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != -57173941) {
                                          break label476;
                                       }

                                       var80 = 697362277 ^ var80;

                                       while (true) {
                                          byte var57 = (byte)(1442976872 ^ var80);
                                          if (var8 >= var57) {
                                             label340:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var80)) {
                                                   case 111432083:
                                                      var80 ^= 1057797569;
                                                   case 575438749:
                                                      var7 += 1762566572 ^ var80;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 1215630699) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 1215630699) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != (795422786 ^ var80));

                                                         int var118 = 2044102881 ^ var80;
                                                         throw new IllegalAccessException("double");
                                                      }

                                                      var80 = m487(var80, 2087528709);

                                                      try {
                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var80) != 158387622) {
                                                            throw null;
                                                         }

                                                         throw new RuntimeException();
                                                      } catch (RuntimeException var81) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var80)) {
                                                            case -1424210624:
                                                               var80 = 1560062675 ^ var80;
                                                               break label340;
                                                            case 2052620139:
                                                               var80 = 651439510 ^ var80;
                                                               break label340;
                                                            default:
                                                               throw new IOException("Error in hash");
                                                         }
                                                      }
                                                   case 732367213:
                                                      break;
                                                   case 1362031428:
                                                   default:
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != -1910411509) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != (1871419219 ^ var80));

                                                      int var113 = 998307545 ^ var80;
                                                      throw new IllegalAccessException("double");
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 1291391962) {
                                                break label478;
                                             }

                                             var80 = 123699310 ^ var80;
                                             break;
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != -1341086878) {
                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != -1341086878) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (1294473573 ^ var80)) {
                                                   int var111 = 1119095029 ^ var80;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == 436521971
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (955235979 ^ var80)) {
                                                      var111 = 483406609 ^ var80;
                                                      throw new IllegalAccessException("double");
                                                   }
                                                }
                                             }
                                          }

                                          var80 = 186327337 ^ var80;
                                          int var9 = (byte)(1561933124 ^ var80);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != -389436886) {
                                             break label477;
                                          }

                                          var80 = 173654045 ^ var80;

                                          while (true) {
                                             byte var58 = (byte)(-1463874907 ^ var80);
                                             if (var9 <= var58) {
                                                var80 = 330263637 ^ var80;
                                                var8 += 1156552972 ^ var80;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 662489194) {
                                                   break label478;
                                                }

                                                label371:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var80)) {
                                                      case 93355110:
                                                         var80 ^= 1444323592;
                                                      case 719982142:
                                                         break label371;
                                                      case 1954370382:
                                                      default:
                                                         break label479;
                                                      case 1996582416:
                                                   }
                                                }

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var80) != 79875696) {
                                                      throw null;
                                                   }

                                                   throw new RuntimeException();
                                                } catch (RuntimeException var82) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var80)) {
                                                      case -1748385752:
                                                         var80 ^= 2061291876;
                                                         break;
                                                      case 436521971:
                                                         var80 = m487(var80, 191197215);
                                                         break;
                                                      default:
                                                         throw new RuntimeException("Error in hash");
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 1093618443) {
                                                      break label481;
                                                   }

                                                   var80 = 1042808077 ^ var80;
                                                   break;
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != -1173902654) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != -1173902654) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != (2027778112 ^ var80));

                                                int var103 = 1874933578 ^ var80;
                                                throw new RuntimeException("double");
                                             }

                                             var80 = 1787602993 ^ var80;
                                             int var60 = var7 * var9;
                                             byte var70 = (byte)(1036803433 ^ var80);
                                             int var72 = var8 * var9;
                                             BlockPos var10 = var6.add(var60, var70, var72);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != -295507127) {
                                                break label551;
                                             }

                                             var80 = 298523024 ^ var80;
                                             WorldClient var32 = mc.theWorld;
                                             if (var32.getBlockState(var10).getBlock() instanceof BlockAir == (738673913 ^ var80)) {
                                                var80 = 119432420 ^ var80;
                                             } else {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 1614424009) {
                                                   break label476;
                                                }

                                                var80 = 8772305 ^ var80;
                                                EnumFacing[] var11 = EnumFacing.values();
                                                int var12 = var11.length;
                                                int var13 = (byte)(746757672 ^ var80);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 1679094081) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 1679094081) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != (644816870 ^ var80));

                                                   int var100 = 822162274 ^ var80;
                                                   throw new IllegalAccessException("double");
                                                }

                                                var80 = 1578180399 ^ var80;

                                                label463:
                                                while (var13 < var12) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != -1801713605) {
                                                      break label479;
                                                   }

                                                   var80 = 1797538305 ^ var80;
                                                   EnumFacing var14 = var11[var13];
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != -843179984) {
                                                      break label551;
                                                   }

                                                   var80 = 69002455 ^ var80;
                                                   BlockPos var15 = var10.offset(var14);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != -312918392) {
                                                      break label517;
                                                   }

                                                   var80 = 1155082762 ^ var80;
                                                   WorldClient var46 = mc.theWorld;
                                                   Material var16 = var46.getBlockState(var15).getBlock().getMaterial();
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != -879726886) {
                                                      break label478;
                                                   }

                                                   var80 = 240309190 ^ var80;
                                                   if (var16.isSolid() != (1461771805 ^ var80)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != -1190727446) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != -1190727446) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != (392977920 ^ var80));

                                                         int var99 = 1081612 ^ var80;
                                                         throw new IOException("double");
                                                      }

                                                      var80 ^= 625137333;
                                                      if (var16.isLiquid() == (1919027368 ^ var80)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == -1827650237) {
                                                            int var98 = 703113944 ^ var80;
                                                            EnumFacing var74 = var14.getOpposite();
                                                            return new C117.BlockCache(var15, var74);
                                                         }

                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != -1827650237) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != (26592338 ^ var80));

                                                         int var97 = 1117092892 ^ var80;
                                                         throw new IOException("double");
                                                      }

                                                      label426:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var80)) {
                                                            case 110461842:
                                                               break label426;
                                                            case 228426407:
                                                               var80 ^= 1685058711;
                                                               break label426;
                                                            case 1469331943:
                                                            default:
                                                               break label473;
                                                            case 1863091383:
                                                         }
                                                      }
                                                   } else {
                                                      label436:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var80)) {
                                                            case 16053515:
                                                               break;
                                                            case 17227352:
                                                               break label436;
                                                            case 147847544:
                                                               var80 ^= 1093476898;
                                                               break label436;
                                                            case 741891012:
                                                            default:
                                                               break label517;
                                                         }
                                                      }
                                                   }

                                                   var13 += 370015294 ^ var80;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != -1334844936) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != -1334844936) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != (304442025 ^ var80));

                                                      int var96 = 699389377 ^ var80;
                                                      throw new IOException("double");
                                                   }

                                                   var80 = 1203803739 ^ var80;

                                                   try {
                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var80) != 243118060) {
                                                         throw null;
                                                      }

                                                      throw new IOException();
                                                   } catch (IOException var84) {
                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var80)) {
                                                         case -1905568990:
                                                            var80 = 1663353118 ^ var80;
                                                            break;
                                                         case -1539686870:
                                                            var80 = 1718545599 ^ var80;
                                                            break;
                                                         default:
                                                            throw new IllegalAccessException("Error in hash");
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != -1756537903) {
                                                         break label481;
                                                      }

                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var80)) {
                                                            case 44338901:
                                                               var80 ^= 1081748093;
                                                               continue label463;
                                                            case 979273524:
                                                            default:
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != -1539686870) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != (332989471 ^ var80));

                                                               int var10000 = 1258285619 ^ var80;
                                                               throw new RuntimeException("double");
                                                            case 1791063727:
                                                               continue label463;
                                                            case 2074923479:
                                                         }
                                                      }
                                                   }
                                                }

                                                var80 = 1502257434 ^ var80;
                                             }

                                             var9 += -723066909 ^ var80;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 1489567977) {
                                                break label477;
                                             }

                                             var80 = 62321001 ^ var80;

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var80) != 248810879) {
                                                   throw null;
                                                }

                                                throw new IllegalAccessException();
                                             } catch (IllegalAccessException var83) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var80)) {
                                                   case -1910411509:
                                                      var80 = 269743600 ^ var80;
                                                      break;
                                                   case 1165921185:
                                                      var80 = 1232603493 ^ var80;
                                                      break;
                                                   default:
                                                      throw new RuntimeException("Error in hash");
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 247382155) {
                                                   break label481;
                                                }

                                                var80 = 915877193 ^ var80;
                                             }
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 1768005098) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (1161864156 ^ var80)) {
                                       int var122 = 996632158 ^ var80;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == 1980043434
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (1484055070 ^ var80)) {
                                          var122 = 733357403 ^ var80;
                                          throw new IOException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != -312918392) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (1991258960 ^ var80)) {
                                    int var124 = 1686878893 ^ var80;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == 661407938
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (828661810 ^ var80)) {
                                       var124 = 544795663 ^ var80;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 1614424009) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (1856699784 ^ var80)) {
                                 int var119 = 555006321 ^ var80;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == 234535106 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (1035280021 ^ var80)) {
                                    var119 = 618413004 ^ var80;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == -57173941
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (1273632219 ^ var80)) {
                                       var119 = 2009262281 ^ var80;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 1489567977) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (1152300150 ^ var80)) {
                              int var108 = 512723424 ^ var80;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == -389436886 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (1811605184 ^ var80)) {
                                 var108 = 824020229 ^ var80;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == -1905568990 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (601180632 ^ var80)
                                    )
                                  {
                                    var108 = 226194852 ^ var80;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 662489194) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (1108489134 ^ var80)) {
                           int var114 = 91150507 ^ var80;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == 1291391962 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (1116506821 ^ var80)) {
                              var114 = 1981731926 ^ var80;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == 1165921185 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (1765326258 ^ var80)) {
                                 var114 = 1190276636 ^ var80;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == -879726886 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (775353017 ^ var80)) {
                                    var114 = 2096014933 ^ var80;
                                    throw new IllegalAccessException();
                                 }
                              }
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != -1801713605) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != (2090184469 ^ var80));

                  int var104 = 341503692 ^ var80;
                  throw new IllegalAccessException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != -843179984) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (1196323520 ^ var80)) {
                     int var101 = 2117241125 ^ var80;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == -295507127 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (438377193 ^ var80)) {
                        var101 = 2057942886 ^ var80;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 247382155) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (986252946 ^ var80)) {
                  int var105 = 364641333 ^ var80;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == -1756537903 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (1853284229 ^ var80)) {
                     var105 = 1068776677 ^ var80;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == 1093618443 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) == (1849456117 ^ var80)) {
                        var105 = 583807317 ^ var80;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 765037915) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var80) != 548852356);

         throw new RuntimeException("double");
      }
   }

   public static int getBlockSlot() {
      int var17 = 50691195;
      int var2 = 0;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 405529560) {
         var17 = 1088404599;

         label111:
         while (true) {
            byte var1 = (byte)(1088404606 ^ var17);
            if (var2 >= var1) {
               var17 = 1619849579 ^ var17;
               return (byte)(-542330141 ^ var17);
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 117302202) {
               var17 ^= 1687648174;
               ItemStack[] var9 = mc.thePlayer.inventory.mainInventory;
               ItemStack var3 = var9[var2];
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 575037129) {
                  var17 ^= 1724759495;
                  if (isValidItemStack(var3) != (1116042782 ^ var17)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 338407666) {
                        int var28 = 21036353 ^ var17;
                        return var2;
                     }
                  } else {
                     var17 = m487(var17, 2031283662);
                     var2 += 999791569 ^ var17;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -591602047) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -591602047) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != (369427574 ^ var17));

                        int var22 = 1163523522 ^ var17;
                        throw new IllegalAccessException("double");
                     }

                     label106:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                           case 58033780:
                              var17 ^= 1474309042;
                           case 490283043:
                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17) != 36145610) {
                                    throw null;
                                 }

                                 throw new IllegalAccessException();
                              } catch (IllegalAccessException var18) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var17)) {
                                    case 939646274:
                                       var17 = 1776170460 ^ var17;
                                       break;
                                    case 1673364243:
                                       var17 = m487(var17, 1118420502);
                                       break;
                                    default:
                                       throw new IOException("Error in hash");
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1995469729) {
                                    var17 ^= 1845604867;
                                    continue label111;
                                 }
                                 break label106;
                              }
                           case 870603394:
                              break;
                           case 987515823:
                           default:
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 506223354) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != (755700921 ^ var17));

                              int var10000 = 2120264831 ^ var17;
                              throw new IOException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 575037129) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (2157775 ^ var17)) {
                  int var23 = 1039120761 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 939646274 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (749398634 ^ var17)) {
                     var23 = 25910131 ^ var17;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1995469729 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (2046952282 ^ var17)) {
                        var23 = 1351281277 ^ var17;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 117302202 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1174669384 ^ var17)) {
                           var23 = 1238330110 ^ var17;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 338407666 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1929511141 ^ var17)) {
                              var23 = 1685904397 ^ var17;
                              throw new IllegalAccessException();
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 405529560) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 598469171
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 43673825
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 222584195
         );

         throw new IllegalAccessException("double");
      }
   }

   public static int getBlockCount() {
      int var22;
      label143: {
         label151: {
            var22 = 813452362;
            int var2 = 0;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -2082315695) {
               var22 = 1798708003;
               int var3 = 0;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1504762139) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1504762139) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 45381092);

                  throw new IOException("double");
               }

               var22 = 755082386;

               label140:
               while (true) {
                  byte var1 = (byte)(755082395 ^ var22);
                  if (var3 >= var1) {
                     int var33 = 1927636842 ^ var22;
                     return var2;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1745691793) {
                     break;
                  }

                  var22 ^= 162628290;
                  ItemStack[] var11 = mc.thePlayer.inventory.mainInventory;
                  ItemStack var4 = var11[var3];
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 629224065) {
                     break;
                  }

                  var22 ^= 1159961591;
                  if (isValidItemStack(var4) != (1637072295 ^ var22)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 211676475) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 211676475) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (1723529033 ^ var22));

                        int var10000 = 1134939678 ^ var22;
                        throw new RuntimeException("double");
                     }

                     var22 ^= 1236922211;
                     int var19 = var4.stackSize;
                     var2 += var19;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1095931425) {
                        break label151;
                     }

                     var22 ^= 1953637074;
                  } else {
                     label120:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                           case 219045600:
                              var22 ^= 1036766641;
                              break label120;
                           case 455217341:
                              break;
                           case 1677466060:
                           default:
                              break label140;
                           case 1936157752:
                              break label120;
                        }
                     }
                  }

                  var3 += 1549299735 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -490504014) {
                     break label151;
                  }

                  var22 = m487(var22, 875149502);

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22) != 173808820) {
                        throw null;
                     }

                     throw new RuntimeException();
                  } catch (RuntimeException var23) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var22)) {
                        case 1133397315:
                           var22 = m487(var22, 1415232977);
                           break;
                        case 1795918473:
                           var22 = m487(var22, 290063400);
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -514085943) {
                        break label143;
                     }

                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                           case 76812209:
                              var22 ^= 288018923;
                              continue label140;
                           case 1030164359:
                              break;
                           case 1697111377:
                           default:
                              break label143;
                           case 1832586829:
                              continue label140;
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1795918473) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (557454717 ^ var22)) {
                  int var29 = 1390695413 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 629224065 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (178991843 ^ var22)) {
                     var29 = 6603666 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -2082315695 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1821016718 ^ var22)) {
                        var29 = 1462984416 ^ var22;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1745691793 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1648676370 ^ var22)) {
                           var29 = 829314954 ^ var22;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -490504014) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (15787537 ^ var22)) {
               int var27 = 1721089990 ^ var22;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1095931425 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1674570141 ^ var22)) {
                  var27 = 1960862623 ^ var22;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -514085943) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (1243441064 ^ var22));

      int var26 = 1634344752 ^ var22;
      throw new RuntimeException("double");
   }

   public static boolean isValidItemStack(ItemStack var0) {
      int var15 = 1983798545;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1309480821) {
         var15 = 6530882;
         if (var0 != null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 52247056) {
               var15 = 1981518793;
               if (!(var0.getItem() instanceof ItemBlock)) {
                  var15 = 327064056;
                  return (boolean)((byte)(327064056 ^ var15));
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1327718837) {
                  var15 = 1693026939;
                  if (var0.stackSize > 0) {
                     return isBlockValid(((ItemBlock)var0.getItem()).getBlock());
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 659313627) {
                     var15 = 327064056;
                     return (boolean)((byte)(327064056 ^ var15));
                  }
               }
            }
         } else {
            label62:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15)) {
                  case 6122670:
                     var15 = 327064056;
                     return (boolean)((byte)(327064056 ^ var15));
                  case 379064997:
                     break;
                  case 409415598:
                     return (boolean)((byte)(327064056 ^ var15));
                  case 601388840:
                  default:
                     break label62;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 52247056) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (16191572 ^ var15)) {
               int var10000 = 1134712743 ^ var15;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 659313627 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (397337497 ^ var15)) {
                  var10000 = 1989644796 ^ var15;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1678454848 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1643152620 ^ var15)) {
                     var10000 = 472948294 ^ var15;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1327718837 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (185117892 ^ var15)) {
                        var10000 = 1146251066 ^ var15;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -897406431) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1662430033
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1309480821
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 716842581
         );

         throw new IllegalAccessException("double");
      }
   }

   public static boolean isBlockValid(Block var0) {
      int var42;
      label337: {
         label336: {
            label335: {
               label334: {
                  label345: {
                     var42 = 1241751791;
                     label288:
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1344079738) {
                        label330: {
                           var42 = 783849677;
                           if (!var0.isFullBlock()) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1975830121) {
                                 break label288;
                              }

                              var42 = 1592699203;
                              Block var2 = Blocks.glass;
                              if (var0 != var2) {
                                 var42 = m487(var42, 1972654988);
                                 break label330;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -143308262) {
                                 break label337;
                              }

                              var42 = 663037769;
                           } else {
                              var42 = m487(var42, 155041668);
                           }

                           BlockSand var22 = Blocks.sand;
                           if (var0 != var22) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1009334857) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1009334857) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (316764457 ^ var42));

                                 int var70 = 697458560 ^ var42;
                                 throw new RuntimeException("double");
                              }

                              var42 = 1429785385 ^ var42;
                              Block var23 = Blocks.gravel;
                              if (var0 != var23) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1779473661) {
                                    break label334;
                                 }

                                 var42 ^= 1402479552;
                                 Block var24 = Blocks.dispenser;
                                 if (var0 != var24) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 154041601) {
                                       break label288;
                                    }

                                    var42 ^= 456555017;
                                    Block var25 = Blocks.command_block;
                                    if (var0 != var25) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -794972855) {
                                          break label288;
                                       }

                                       var42 ^= 1821882598;
                                       Block var26 = Blocks.noteblock;
                                       if (var0 != var26) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1272944006) {
                                             break label288;
                                          }

                                          var42 ^= 1993277492;
                                          Block var27 = Blocks.furnace;
                                          if (var0 != var27) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 39349209) {
                                                break label335;
                                             }

                                             var42 = 299131766 ^ var42;
                                             Block var28 = Blocks.crafting_table;
                                             if (var0 != var28) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1929678743) {
                                                   break label336;
                                                }

                                                var42 = 499463608 ^ var42;
                                                Block var29 = Blocks.tnt;
                                                if (var0 != var29) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1657986473) {
                                                      break label334;
                                                   }

                                                   var42 = 1020691754 ^ var42;
                                                   Block var30 = Blocks.dropper;
                                                   if (var0 != var30) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -2073627400) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -2073627400) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (1770606668 ^ var42));

                                                         int var56 = 1949430988 ^ var42;
                                                         throw new IOException("double");
                                                      }

                                                      var42 = 939652797 ^ var42;
                                                      BlockBeacon var31 = Blocks.beacon;
                                                      if (var0 != var31) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1147748625) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1147748625) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (1316277128 ^ var42));

                                                            int var55 = 123299892 ^ var42;
                                                            throw new IOException("double");
                                                         }

                                                         var42 = 66271739 ^ var42;
                                                         Block var32 = Blocks.obsidian;
                                                         if (var0 != var32) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1542491849) {
                                                               break label337;
                                                            }

                                                            var42 = 1181787570 ^ var42;
                                                            Block var33 = Blocks.ladder;
                                                            if (var0 != var33) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1752539995) {
                                                                  break label288;
                                                               }

                                                               var42 = 399388213 ^ var42;
                                                               Block var34 = Blocks.slime_block;
                                                               if (var0 != var34) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -704326925) {
                                                                     do {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -704326925) {
                                                                        }
                                                                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (1916528518 ^ var42));

                                                                     int var51 = 994741995 ^ var42;
                                                                     throw new RuntimeException("double");
                                                                  }

                                                                  var42 = 594180221 ^ var42;
                                                                  BlockChest var35 = Blocks.chest;
                                                                  if (var0 != var35) {
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -849932006) {
                                                                        break label337;
                                                                     }

                                                                     var42 = 103620404 ^ var42;
                                                                     Block var36 = Blocks.trapped_chest;
                                                                     if (var0 != var36) {
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -62920518) {
                                                                           break label336;
                                                                        }

                                                                        var42 = 1334827917 ^ var42;
                                                                        Block var37 = Blocks.ender_chest;
                                                                        if (var0 != var37) {
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -2143210288) {
                                                                              var42 ^= 1934038025;
                                                                              byte var21 = (byte)(1666134674 ^ var42);
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 444175515) {
                                                                                 while (true) {
                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                                                                                       case 6886067:
                                                                                          var42 ^= 765282693;
                                                                                       case 1428339622:
                                                                                          try {
                                                                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42) != 146243752) {
                                                                                                throw null;
                                                                                             }

                                                                                             throw new RuntimeException();
                                                                                          } catch (RuntimeException var41) {
                                                                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                                                                                                case 1467422681:
                                                                                                   var42 = 604019825 ^ var42;
                                                                                                   break;
                                                                                                case 1989400754:
                                                                                                   var42 = 1077675420 ^ var42;
                                                                                                   break;
                                                                                                default:
                                                                                                   throw new RuntimeException("Error in hash");
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 2004087888) {
                                                                                                do {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 2004087888
                                                                                                   ) {
                                                                                                   }
                                                                                                } while (
                                                                                                   mpmpknulvboktiny.uzjqoqcmafkctsnf(var42)
                                                                                                      != (803702968 ^ var42)
                                                                                                );

                                                                                                int var50 = 871573416 ^ var42;
                                                                                                throw new RuntimeException("double");
                                                                                             }

                                                                                             int var49 = 1970713812 ^ var42;
                                                                                             return (boolean)var21;
                                                                                          }
                                                                                       case 485353026:
                                                                                       default:
                                                                                          do {
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1989400754) {
                                                                                             }
                                                                                          } while (
                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (1206509185 ^ var42)
                                                                                          );

                                                                                          int var10000 = 274813929 ^ var42;
                                                                                          throw new IOException("double");
                                                                                       case 957972849:
                                                                                    }
                                                                                 }
                                                                              }
                                                                              break label335;
                                                                           }
                                                                           break label345;
                                                                        }

                                                                        var42 ^= 997383253;
                                                                     } else {
                                                                        var42 = 1962739672 ^ var42;
                                                                     }
                                                                  } else {
                                                                     var42 = m487(var42, 1926240492);
                                                                  }
                                                               } else {
                                                                  var42 = m487(var42, 1371168913);
                                                               }
                                                            } else {
                                                               label301:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                                                                     case 55316609:
                                                                        var42 ^= 1182027428;
                                                                     case 418226242:
                                                                        break label301;
                                                                     case 783380909:
                                                                     default:
                                                                        break label334;
                                                                     case 1486001965:
                                                                  }
                                                               }
                                                            }
                                                         } else {
                                                            var42 = 322326 ^ var42;
                                                         }
                                                      } else {
                                                         var42 = 66573037 ^ var42;
                                                      }
                                                   } else {
                                                      var42 = 1005986896 ^ var42;
                                                   }
                                                } else {
                                                   label295:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                                                         case 99565044:
                                                            var42 ^= 119579002;
                                                         case 210080828:
                                                            break label295;
                                                         case 728863787:
                                                            break;
                                                         case 1692577682:
                                                         default:
                                                            break label335;
                                                      }
                                                   }
                                                }
                                             } else {
                                                var42 = 451253442 ^ var42;
                                             }
                                          } else {
                                             var42 = m487(var42, 187824052);
                                          }
                                       } else {
                                          var42 = m487(var42, 2113861504);
                                       }
                                    } else {
                                       var42 = m487(var42, 292114278);
                                    }
                                 } else {
                                    var42 ^= 174011759;
                                 }
                              } else {
                                 var42 ^= 1506219695;
                              }
                           } else {
                              var42 = m487(var42, 218094982);
                           }
                        }

                        byte var74 = (byte)(729479887 ^ var42);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1540871801) {
                           int var73 = 1357000849 ^ var42;
                           return (boolean)var74;
                        }
                        break label345;
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1467422681) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1967902218 ^ var42)) {
                           int var61 = 1167991673 ^ var42;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1752539995 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (417463429 ^ var42)) {
                              var61 = 1768659133 ^ var42;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1975830121 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1074454067 ^ var42)) {
                                 var61 = 1908923538 ^ var42;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 154041601 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1063566963 ^ var42)) {
                                    var61 = 960406559 ^ var42;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1272944006
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (588780944 ^ var42)) {
                                       var61 = 1670840446 ^ var42;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1344079738
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1498249031 ^ var42)) {
                                          var61 = 2060493318 ^ var42;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -794972855
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1591696197 ^ var42)) {
                                             var61 = 1064091149 ^ var42;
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

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1540871801) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1574392450 ^ var42)) {
                        int var71 = 442589074 ^ var42;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -2143210288 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (760017178 ^ var42)) {
                           var71 = 1761062359 ^ var42;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1779473661) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1374867297 ^ var42)) {
                     int var68 = 483128496 ^ var42;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1657986473 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (434869725 ^ var42)) {
                        var68 = 2107465820 ^ var42;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 39349209) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1791145358 ^ var42)) {
                  int var59 = 223623576 ^ var42;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 444175515 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (686894390 ^ var42)) {
                     var59 = 804946035 ^ var42;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -62920518) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1449011208 ^ var42)) {
               int var57 = 768112069 ^ var42;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1929678743 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (14361495 ^ var42)) {
                  var57 = 662261802 ^ var42;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -849932006) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (554651355 ^ var42)) {
            int var52 = 1004572710 ^ var42;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1542491849 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (796648579 ^ var42)) {
               var52 = 634568742 ^ var42;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -143308262 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (595487314 ^ var42)) {
                  var52 = 21077102 ^ var42;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   public static Vec3 getHypixelVec3(C117.BlockCache var0) {
      int var87;
      label269: {
         label268: {
            label267: {
               label281: {
                  var87 = 219451986;
                  label250:
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == 1755615888) {
                     var87 = 1148433520;
                     BlockPos var9 = C117.BlockCache.access$000(var0);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) != 597533570) {
                        break label281;
                     }

                     var87 = 1953366218;
                     EnumFacing var10 = C117.BlockCache.access$100(var0);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) != -1552939437) {
                        break label267;
                     }

                     var87 = 829096709;
                     double var22 = var9.getX();
                     double var11 = var22 + 0.5;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) != -1957160919) {
                        break label267;
                     }

                     var87 = 145924123;
                     double var28 = var9.getY();
                     double var13 = var28 + 0.5;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) != 1167392984) {
                        break label267;
                     }

                     var87 = 2025864216;
                     double var34 = var9.getZ();
                     double var15 = var34 + 0.5;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) != -972955453) {
                        break label268;
                     }

                     label274: {
                        var87 = 1550887070;
                        EnumFacing var2 = EnumFacing.UP;
                        if (var10 != var2) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) != -477805326) {
                              break label250;
                           }

                           var87 = 907554240;
                           EnumFacing var65 = EnumFacing.DOWN;
                           if (var10 != var65) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) != -1329500671) {
                                 break label268;
                              }

                              var87 = 167375283;
                              var13 += 0.5;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) != 1339002264) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) != 1339002264) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) != 1504061791);

                                 throw new RuntimeException("double");
                              }

                              var87 = m487(var87, 343963198);

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var87) != 152792024) {
                                    throw null;
                                 }

                                 throw new RuntimeException();
                              } catch (RuntimeException var88) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var87)) {
                                    case -338936728:
                                       var87 = 716951551 ^ var87;
                                       break;
                                    case -252285669:
                                       var87 = m487(var87, 1239188945);
                                       break;
                                    default:
                                       throw new RuntimeException("Error in hash");
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) != -1106099311) {
                                 break label268;
                              }

                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var87)) {
                                    case 33612773:
                                    default:
                                       break label269;
                                    case 201874334:
                                       var87 ^= 2089855135;
                                    case 556411640:
                                       break label274;
                                    case 2120741724:
                                 }
                              }
                           }

                           label257:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var87)) {
                                 case 147779260:
                                    var87 = 1484939509;
                                    break label257;
                                 case 415324773:
                                 default:
                                    break label250;
                                 case 1376399757:
                                    break;
                                 case 1685250721:
                                    break label257;
                              }
                           }
                        } else {
                           var87 = m487(var87, 83019883);
                        }

                        var11 += 0.3;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) != -1005385814) {
                           break label281;
                        }

                        var87 ^= 1759885639;
                        var15 += 0.3;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) != -2093036143) {
                           break label281;
                        }

                        var87 ^= 2067085663;
                     }

                     label277: {
                        EnumFacing var66 = EnumFacing.WEST;
                        if (var10 != var66) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) != 1519847274) {
                              break label268;
                           }

                           var87 ^= 1417520718;
                           EnumFacing var67 = EnumFacing.EAST;
                           if (var10 != var67) {
                              var87 = m487(var87, 784052069);
                              break label277;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) != -109431528) {
                              break label267;
                           }

                           var87 ^= 1040749966;
                        } else {
                           label230:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var87)) {
                                 case 32561305:
                                    var87 ^= 1786065856;
                                    break label230;
                                 case 1932322408:
                                 default:
                                    break label268;
                                 case 2083170441:
                                    break;
                                 case 2100368169:
                                    break label230;
                              }
                           }
                        }

                        var15 += 0.15;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) != 155097449) {
                           break label269;
                        }

                        var87 ^= 280181483;
                     }

                     EnumFacing var68 = EnumFacing.SOUTH;
                     if (var10 != var68) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) != -1935192527) {
                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) != -1935192527) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == (435901646 ^ var87)) {
                                 int var93 = 968741636 ^ var87;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == -338936728 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == (1708844156 ^ var87)
                                    )
                                  {
                                    var93 = 34951915 ^ var87;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }

                        var87 ^= 1577078041;
                        EnumFacing var69 = EnumFacing.NORTH;
                        if (var10 != var69) {
                           m487(var87, 328222687);
                           return new Vec3(var11, var13, var15);
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) != 2091198203) {
                           break label268;
                        }

                        var87 ^= 1550570287;
                     } else {
                        label218:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var87)) {
                              case 1095035:
                                 var87 ^= 40607286;
                                 break label218;
                              case 41340929:
                              default:
                                 break label267;
                              case 514462422:
                                 break label218;
                              case 1724553794:
                           }
                        }
                     }

                     var11 += 0.15;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == -1610891391) {
                        int var95 = 1341887728 ^ var87;
                        return new Vec3(var11, var13, var15);
                     }
                     break label268;
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) != 1755615888) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == (1366632470 ^ var87)) {
                        int var10000 = 114731065 ^ var87;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == -477805326 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == (1230008239 ^ var87)) {
                           var10000 = 2053335500 ^ var87;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == -534308861 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == (427880743 ^ var87)) {
                              var10000 = 169367277 ^ var87;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) != 597533570) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == (1768578373 ^ var87)) {
                     int var108 = 1876179337 ^ var87;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == -2093036143 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == (1330674962 ^ var87)) {
                        var108 = 1653360507 ^ var87;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == -1005385814 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == (37424492 ^ var87)) {
                           var108 = 1011403856 ^ var87;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) != 1167392984) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == (485877757 ^ var87)) {
                  int var103 = 1106576420 ^ var87;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == -1957160919 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == (6925489 ^ var87)) {
                     var103 = 482054518 ^ var87;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == -109431528 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == (1821947752 ^ var87)) {
                        var103 = 1107954714 ^ var87;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == -1552939437 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == (756201025 ^ var87)) {
                           var103 = 1109800798 ^ var87;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == -252285669 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == (398600480 ^ var87)) {
                              var103 = 2067226721 ^ var87;
                              throw new IOException("double");
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) != -1610891391) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == (220964305 ^ var87)) {
               int var97 = 127085722 ^ var87;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == -1329500671 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == (1445996102 ^ var87)) {
                  var97 = 491248427 ^ var87;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == -1106099311 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == (54042233 ^ var87)) {
                     var97 = 1005512396 ^ var87;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == -972955453 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == (499628729 ^ var87)) {
                        var97 = 1957254152 ^ var87;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == 2091198203 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == (1988202166 ^ var87)) {
                           var97 = 621970898 ^ var87;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == 1519847274 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) == (190002369 ^ var87)) {
                              var97 = 2021983924 ^ var87;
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
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) != 155097449) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var87) != (1254554921 ^ var87));

      int var96 = 151632922 ^ var87;
      throw new RuntimeException("double");
   }

   static {
      f674[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f674[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f674[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f674[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f674[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f674[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f674[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f674[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f674[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f674[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f674[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f674[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f674[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f674[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f674[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f674[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f674[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f674[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(-1623826056298929846L).nextInt();
      f671 = -597949044 ^ var3;
   }

   public static String hnpwvzfxfm(byte[] var0, int var1) {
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
      String var29 = f673;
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

   private static byte[] m486() {
      return new byte[0];
   }

   private static int m487(int var0, int var1) {
      return var0 ^ var1;
   }

   public static class BlockCache {
      private final BlockPos f1719;
      private final EnumFacing f1720;
      private static int f1721;
      private transient int f1722;
      private static byte[] f1723 = m1515();
      private static String[] f1724 = new String[15];

      public BlockCache(BlockPos var1, EnumFacing var2) {
         int var10 = 1967390097;
         super();
         m1516(var10, 1826586190);
         this.f1722 = 1671403430 ^ f1721;
         this.f1719 = var1;
         this.f1720 = var2;
      }

      public BlockPos getPosition() {
         int var5 = 518623524;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -145979104) {
            return this.f1719;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -145979104) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1509897305
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -963924255
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2037643947
            );

            throw new IllegalAccessException();
         }
      }

      public EnumFacing getFacing() {
         int var5 = 1364169936;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1971542398) {
            return this.f1720;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1971542398) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 219239974
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 298987425
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1385828562
            );

            throw new IllegalAccessException();
         }
      }

      static {
         f1724[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f1724[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f1724[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
         f1724[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
         f1724[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
         f1724[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
         f1724[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
         f1724[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
         f1724[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
         f1724[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
         f1724[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
         f1724[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
         f1724[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
         f1724[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f1724[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
         int var3 = new Random(-3116064960116596191L).nextInt();
         f1721 = -507171307 ^ var3;
      }

      public static String vbnkbihoad(byte[] var0, int var1) {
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
            byte[] var27 = f1723;
            int var35 = f1723.length;
            int var32 = var7 % var35;
            byte var28 = var27[var32];
            byte var23 = (byte)(var21 ^ var28);
            var0[var7] = var23;
            var7++;
         }
      }

      private static byte[] m1515() {
         return new byte[]{
            99,
            104,
            37,
            54,
            79,
            13,
            73,
            7,
            111,
            8,
            37,
            94,
            70,
            102,
            42,
            111,
            104,
            22,
            77,
            109,
            4,
            51,
            20,
            117,
            10,
            46,
            58,
            110,
            108,
            80,
            72,
            83,
            65,
            86,
            35,
            19,
            90,
            21,
            25,
            73,
            52,
            88,
            9,
            117,
            14,
            27,
            120,
            46,
            87,
            65,
            62,
            90,
            42,
            109,
            19,
            22,
            103,
            82,
            33,
            89,
            51,
            8,
            63,
            58
         };
      }

      private static int m1516(int var0, int var1) {
         return var0 ^ var1;
      }
   }
}
