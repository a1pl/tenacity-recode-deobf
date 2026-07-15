package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAnvil;
import net.minecraft.block.BlockBasePressurePlate;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockButton;
import net.minecraft.block.BlockCactus;
import net.minecraft.block.BlockCarpet;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockEndPortal;
import net.minecraft.block.BlockEndPortalFrame;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockJukebox;
import net.minecraft.block.BlockLadder;
import net.minecraft.block.BlockLever;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockPane;
import net.minecraft.block.BlockPumpkin;
import net.minecraft.block.BlockRailBase;
import net.minecraft.block.BlockRedstoneDiode;
import net.minecraft.block.BlockRedstoneWire;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockSlime;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.BlockStainedGlassPane;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.BlockTNT;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.BlockTripWire;
import net.minecraft.block.BlockTripWireHook;
import net.minecraft.block.BlockVine;
import net.minecraft.block.BlockWall;
import net.minecraft.block.BlockWeb;
import net.minecraft.block.BlockWorkbench;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C46 {
   private static final Minecraft f818;
   private static final Class<?>[] f819;
   private static final Class<?>[] f820;
   private static int f821;
   private transient int f822;
   private static String[] f823 = new String[15];

   public C46() {
      int var4 = 2028557106;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 172255705:
            case 1013603678:
               var4 = 487358756;
               this.f822 = 1919401714 ^ f821;
               m709(var4, 36040046);
               return;
            case 217614301:
            default:
               throw new RuntimeException();
            case 909293205:
         }
      }
   }

   public static boolean isReplaceable(BlockPos var0) {
      int var9 = 1466992704;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1148960254) {
         WorldClient var3 = f818.theWorld;
         return isReplaceable(var3.getBlockState(var0).getBlock());
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1148960254) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 902618790
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1820437663
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 757247581
         );

         throw new RuntimeException();
      }
   }

   public static boolean isReplaceable(Block var0) {
      int var17;
      label140: {
         label133: {
            var17 = 1919300024;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1825468989) {
               var17 = 1803394907;
               if (!var0.getMaterial().isReplaceable()) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1542257371) {
                     return false;
                  }
               } else {
                  var17 = m709(var17, 53979969);
                  if (var0 instanceof BlockSnow == (1749693466 ^ var17)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1112645843) {
                        var17 = 860736116 ^ var17;
                        return (boolean)((byte)(1527250543 ^ var17));
                     }
                  } else {
                     label123:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                           case 110442376:
                              break;
                           case 168799416:
                              var17 ^= 1059142686;
                           case 390535232:
                              double var11 = var0.getBlockBoundsMaxY();
                              double var31;
                              if (((var31 = var11 - 0.125) == 0.0 ? 0 : (var31 < 0.0 ? -1 : 1)) <= (1466632196 ^ var17)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1151844318) {
                                    var17 ^= 1163219463;
                                    byte var32 = (byte)(306076162 ^ var17);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1846357992) {
                                       var17 = m709(var17, 2048113271);

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17) != 165186253) {
                                             throw null;
                                          }

                                          throw new RuntimeException();
                                       } catch (RuntimeException var18) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var17)) {
                                             case 925823459:
                                                var17 = 309893852 ^ var17;
                                                break;
                                             case 1097794467:
                                                var17 = 481338516 ^ var17;
                                                break;
                                             default:
                                                throw new RuntimeException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1528158461) {
                                          int var10000 = 509554425 ^ var17;
                                          return (boolean)var32;
                                       }
                                       break label140;
                                    }
                                 }
                                 break label123;
                              }

                              label108:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                                    case 157223148:
                                       var17 ^= 1516810745;
                                       break label108;
                                    case 602381696:
                                       break;
                                    case 1589658588:
                                       break label108;
                                    case 1927719054:
                                    default:
                                       break label140;
                                 }
                              }

                              byte var14 = (byte)(218348029 ^ var17);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1746784232) {
                                 int var23 = 1740755940 ^ var17;
                                 return (boolean)var14;
                              }
                           case 272120575:
                           default:
                              break label133;
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1825468989) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (863042676 ^ var17)) {
                  int var24 = 1153989845 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1112645843 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1903532787 ^ var17)) {
                     var24 = 757758896 ^ var17;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1097794467 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (530468235 ^ var17)) {
                        var24 = 2136415560 ^ var17;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -666897550 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (2114238097 ^ var17)) {
                           var24 = 163498064 ^ var17;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1846357992 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1616777361 ^ var17)) {
                              var24 = 1148154961 ^ var17;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1542257371 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (579826734 ^ var17)) {
                                 var24 = 1572288200 ^ var17;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1151844318
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1446773582 ^ var17)) {
                                    var24 = 626121035 ^ var17;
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

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1746784232) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != (1670221932 ^ var17));

         int var22 = 1866573257 ^ var17;
         throw new IOException("double");
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1528158461) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != (2081768392 ^ var17));

      int var21 = 1477617397 ^ var17;
      throw new RuntimeException("double");
   }

   public static boolean isInteractable(BlockPos var0) {
      int var9 = 1037373029;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -290950359) {
         WorldClient var3 = f818.theWorld;
         return isInteractable(var3.getBlockState(var0).getBlock());
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1782453440) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 714845321
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -290950359
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 764378731
         );

         throw new IOException();
      }
   }

   public static boolean isInteractable(Block var0) {
      int var27 = 1087987245;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 113963370) {
         label263: {
            label262: {
               label299: {
                  label279: {
                     var27 = 489091076;
                     if (var0 instanceof BlockDoor) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -382238688) {
                           break label262;
                        }

                        var27 = 1760721622;
                        Material var20 = var0.getMaterial();
                        Material var24 = Material.iron;
                        if (var20 != var24) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1200871091) {
                              var27 = 1983317544;
                              byte var50 = 1;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1313328829) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -505412159) {
                                    }
                                 } while (
                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 902795521
                                       || mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1313328829
                                       || mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1905060716
                                 );

                                 throw new IllegalAccessException("double");
                              }

                              var27 = m709(var27, 278063256);

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27) != 115415248) {
                                    throw null;
                                 }

                                 throw new IOException();
                              } catch (IOException var28) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var27)) {
                                    case 892302723:
                                       var27 = 1483964042 ^ var27;
                                       break;
                                    case 1321057648:
                                       var27 = 922822548 ^ var27;
                                       break;
                                    default:
                                       throw new IllegalAccessException("Error in hash");
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -155942447) {
                                 m709(var27, 1853568292);
                                 return (boolean)var50;
                              }
                              break label262;
                           }
                           break label299;
                        }

                        label220:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27)) {
                              case 190162188:
                                 var27 = 1996242173;
                                 break label220;
                              case 699739286:
                              default:
                                 break label263;
                              case 1170139049:
                                 break;
                              case 1749827130:
                                 break label220;
                           }
                        }

                        byte var21 = (byte)(1996242173 ^ var27);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1209931797) {
                           int var44 = 642882019 ^ var27;
                           return (boolean)var21;
                        }
                     } else {
                        var27 = m709(var27, 2100749509);
                        Class[] var3 = f820;
                        int var4 = var3.length;
                        int var5 = (byte)(1611666625 ^ var27);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 8431115) {
                           var27 ^= 884455788;

                           label258:
                           while (true) {
                              if (var5 >= var4) {
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27)) {
                                       case 55963355:
                                       default:
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 332900808) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != (746251841 ^ var27));

                                          int var39 = 146383410 ^ var27;
                                          throw new IllegalAccessException("double");
                                       case 67417304:
                                          var27 ^= 1457346708;
                                       case 1755372470:
                                          return (boolean)((byte)(41612601 ^ var27));
                                       case 993015599:
                                    }
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1522700950) {
                                 break;
                              }

                              var27 ^= 450209171;
                              Class var6 = var3[var5];
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1938833906) {
                                 break label279;
                              }

                              var27 ^= 73901888;
                              if (var6.isInstance(var0) != (1242935166 ^ var27)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1353546738) {
                                    var27 = 1933766067 ^ var27;
                                    return (boolean)((byte)(962020044 ^ var27));
                                 }

                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1353546738) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != (1049439833 ^ var27));

                                 int var37 = 1219637980 ^ var27;
                                 throw new IOException("double");
                              }

                              label254:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27)) {
                                    case 210889856:
                                       break;
                                    case 260722193:
                                       var27 ^= 1794663283;
                                       break label254;
                                    case 763513568:
                                    default:
                                       break label299;
                                    case 1011665605:
                                       break label254;
                                 }
                              }

                              var5 += 552455180 ^ var27;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 124674153) {
                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 892302723) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (833640270 ^ var27)) {
                                       int var35 = 2091983281 ^ var27;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 124674153
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1096316086 ^ var27)) {
                                          var35 = 1515743902 ^ var27;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }

                              label204:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27)) {
                                    case 265067444:
                                       var27 ^= 483511477;
                                    case 1931024426:
                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27) != 78937432) {
                                             throw null;
                                          }

                                          throw new RuntimeException();
                                       } catch (RuntimeException var29) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var27)) {
                                             case -1917028038:
                                                var27 = m709(var27, 1940273873);
                                                break label204;
                                             case -505412159:
                                                var27 ^= 506312014;
                                                break label204;
                                             default:
                                                throw new RuntimeException("Error in hash");
                                          }
                                       }
                                    case 1441463457:
                                    default:
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1917028038) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != (784935204 ^ var27));

                                       int var10000 = 377633228 ^ var27;
                                       throw new IllegalAccessException("double");
                                    case 1701846571:
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 277721009) {
                                 break label263;
                              }

                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27)) {
                                    case 33714845:
                                       var27 ^= 1991645275;
                                    case 1116991992:
                                       continue label258;
                                    case 1459590802:
                                       break;
                                    case 1679271881:
                                    default:
                                       break label279;
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1522700950) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (933184467 ^ var27)) {
                           int var41 = 1500339726 ^ var27;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 8431115 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1198432357 ^ var27)) {
                              var41 = 2002739091 ^ var27;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1209931797 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (696488015 ^ var27)) {
                                 var41 = 1044806317 ^ var27;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1938833906) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != (1733326753 ^ var27));

                  int var38 = 1122890858 ^ var27;
                  throw new IOException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1200871091) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1579861649 ^ var27)) {
                     int var45 = 1735588174 ^ var27;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1321057648 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (360470367 ^ var27)) {
                        var45 = 912862292 ^ var27;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -2056443662 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1433091680 ^ var27)) {
                           var45 = 526727369 ^ var27;
                           throw new IOException();
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -155942447) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1891890587 ^ var27)) {
                  int var48 = 1987968437 ^ var27;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -382238688 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1737424513 ^ var27)) {
                     var48 = 1203518177 ^ var27;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 277721009) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != (1995906357 ^ var27));

         int var40 = 1059130346 ^ var27;
         throw new RuntimeException("double");
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 113963370) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1353565714);

         throw new IOException("double");
      }
   }

   public static boolean isSolid(Block var0) {
      int var21 = 2109800850;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -301462381) {
         var21 = 1925168028;
         Class[] var3 = f819;
         int var4 = var3.length;
         int var5 = 0;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -1778524957) {
            var21 = 1442304694;

            label133:
            while (var5 < var4) {
               label128: {
                  label127: {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -1346464334) {
                        var21 = 146175315 ^ var21;
                        Class var6 = var3[var5];
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -368230614) {
                           break label127;
                        }

                        var21 ^= 983134588;
                        if (var6.isInstance(var0) != (1742263961 ^ var21)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1053209803) {
                              var21 = 291081511 ^ var21;
                              return (boolean)((byte)(1988189118 ^ var21));
                           }
                           break label127;
                        }

                        var21 = m709(var21, 693814184);
                        var5 += 1317147952 ^ var21;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1947249034) {
                           break label128;
                        }

                        label118:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21)) {
                              case 136071052:
                                 var21 ^= 180740721;
                              case 396057690:
                                 break label118;
                              case 532390360:
                                 break;
                              case 1898522032:
                              default:
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1898296434) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != (2041823332 ^ var21));

                                 int var10000 = 1149163293 ^ var21;
                                 throw new IllegalAccessException("double");
                           }
                        }

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21) != 72035147) {
                              throw null;
                           }

                           throw new IOException();
                        } catch (IOException var22) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var21)) {
                              case -1527710485:
                                 var21 ^= 762402443;
                                 break;
                              case 574601730:
                                 var21 ^= 497598038;
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -814069582) {
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21)) {
                                 case 239060085:
                                    var21 ^= 202939296;
                                    continue label133;
                                 case 911052629:
                                 default:
                                    break label128;
                                 case 1113437057:
                                    break;
                                 case 1468429031:
                                    continue label133;
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -814069582) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (2127814993 ^ var21)) {
                           int var28 = 59839683 ^ var21;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -1274356237 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1917328378 ^ var21)) {
                              var28 = 681225953 ^ var21;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -1346464334 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (857519827 ^ var21)) {
                                 var28 = 347111396 ^ var21;
                                 throw new IllegalAccessException();
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -368230614) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1994883814 ^ var21)) {
                        int var32 = 302273943 ^ var21;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1053209803 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (162528528 ^ var21)) {
                           var32 = 1417315975 ^ var21;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1947249034) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != (1406737393 ^ var21));

               int var31 = 2048899866 ^ var21;
               throw new IOException("double");
            }

            var21 = 466838584 ^ var21;
            return (boolean)((byte)(1311028879 ^ var21));
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -1527710485) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 285865622
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -1778524957
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1367481649
            );

            throw new IOException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -301462381) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1681703504);

         throw new IOException("double");
      }
   }

   public static Vec3 getHitVec(BlockPos var0, EnumFacing var1, float var2, float var3) {
      int var31 = 761940800;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1800559105) {
         label93: {
            var31 = 589531159;
            double var28 = f818.playerController.getBlockReachDistance();
            MovingObjectPosition var8 = C274.rayTrace(var2, var3, var28, 1.0F);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 421281977) {
               var31 = 1106092541;
               if (var8 == null) {
                  return getClickVec(var0, var1);
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 258805738) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 258805738) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1955486688);

                  throw new IOException("double");
               }

               var31 = 146910302;
               MovingObjectPosition.MovingObjectType var12 = var8.typeOfHit;
               MovingObjectPosition.MovingObjectType var22 = MovingObjectPosition.MovingObjectType.BLOCK;
               if (var12 != var22) {
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var31)) {
                        case 16201015:
                        case 726650139:
                           return getClickVec(var0, var1);
                        case 1669881021:
                        default:
                           break label93;
                        case 1933824264:
                     }
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1175282416) {
                  break label93;
               }

               var31 = 441553426;
               BlockPos var14 = var8.getBlockPos();
               if (!var14.equals(var0)) {
                  return getClickVec(var0, var1);
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -762539888) {
                  var31 = 872818448;
                  EnumFacing var17 = var8.sideHit;
                  if (var17 == var1) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1607387007) {
                        return var8.hitVec;
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -1607387007) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1528066092
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -1340291936
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 36201741
                     );

                     throw new IllegalAccessException();
                  }

                  return getClickVec(var0, var1);
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -762539888) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (300749984 ^ var31)) {
                  int var10000 = 993155956 ^ var31;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 421281977 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1384241121 ^ var31)) {
                     var10000 = 2062809495 ^ var31;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1175282416) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 528354613);

         throw new IllegalAccessException("double");
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1800559105) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1261109964);

         throw new RuntimeException("double");
      }
   }

   public static Vec3 getClickVec(BlockPos var0, EnumFacing var1) {
      int var177 = 1618612471;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 63997883) {
         label115: {
            var177 = 1432677833;
            WorldClient var15 = f818.theWorld;
            Block var13 = var15.getBlockState(var0).getBlock();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == -1423479222) {
               var177 = 1515500371;
               Vec3 var18 = new Vec3;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -760898918) {
                  break label115;
               }

               var177 = 1567638055;
               double var30 = var0.getX();
               double var58 = C415.nextDouble(0.0, 1.0);
               double var101 = var13.getBlockBoundsMinX();
               double var60 = Math.max(var58, var101);
               double var104 = var13.getBlockBoundsMaxX();
               double var62 = Math.min(var60, var104);
               double var32 = var30 + var62;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == -343797446) {
                  var177 = 418834898;
                  double var66 = var0.getY();
                  double var108 = C415.nextDouble(0.0, 1.0);
                  double var151 = var13.getBlockBoundsMinY();
                  double var110 = Math.max(var108, var151);
                  double var154 = var13.getBlockBoundsMaxY();
                  double var112 = Math.min(var110, var154);
                  double var68 = var66 + var112;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -944288112) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -944288112) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1027808361);

                     throw new IOException("double");
                  }

                  var177 = 355901700;
                  double var116 = var0.getZ();
                  double var158 = C415.nextDouble(0.0, 1.0);
                  double var171 = var13.getBlockBoundsMinZ();
                  double var160 = Math.max(var158, var171);
                  double var174 = var13.getBlockBoundsMaxZ();
                  double var162 = Math.min(var160, var174);
                  double var118 = var116 + var162;
                  var18.<init>(var32, var68, var118);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -1447753696) {
                     break label115;
                  }

                  var177 = 1305281906;
                  int[] var19 = <unrepresentable>.$SwitchMap$net$minecraft$util$EnumFacing;
                  int var28 = var1.ordinal();
                  int var20 = var19[var28];
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20 ^ var177)) {
                     case 113080131:
                        m709(var177, 1316886553);
                        double var38 = var18.xCoord;
                        double var78 = var0.getY();
                        double var127 = var13.getBlockBoundsMaxY();
                        double var80 = var78 + var127;
                        double var130 = var18.zCoord;
                        return new Vec3(var38, var80, var130);
                     case 113080132:
                        m709(var177, 1201139979);
                        double var53 = var18.xCoord;
                        double var95 = var18.yCoord;
                        double var140 = var0.getZ();
                        double var165 = var13.getBlockBoundsMinZ();
                        double var142 = var140 + var165;
                        return new Vec3(var53, var95, var142);
                     case 113080135:
                        m709(var177, 1290504309);
                        double var48 = var0.getX();
                        double var89 = var13.getBlockBoundsMaxX();
                        double var50 = var48 + var89;
                        double var92 = var18.yCoord;
                        double var136 = var18.zCoord;
                        return new Vec3(var50, var92, var136);
                     case 113080153:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var177)) {
                              case 113080129:
                              case 2043866423:
                                 double var56 = var18.xCoord;
                                 double var98 = var18.yCoord;
                                 double var146 = var0.getZ();
                                 double var168 = var13.getBlockBoundsMaxZ();
                                 double var148 = var146 + var168;
                                 return new Vec3(var56, var98, var148);
                              case 758883891:
                                 break;
                              case 1286756158:
                              default:
                                 break label115;
                           }
                        }
                     case 113080155:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var177)) {
                              case 113080129:
                              case 787048411:
                                 double var42 = var0.getX();
                                 double var83 = var13.getBlockBoundsMinX();
                                 double var44 = var42 + var83;
                                 double var86 = var18.yCoord;
                                 double var133 = var18.zCoord;
                                 return new Vec3(var44, var86, var133);
                              case 447942303:
                                 break;
                              case 1346820593:
                              default:
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -505016901) {
                                    }
                                 } while (
                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1382186956
                                       || mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1852320658
                                       || mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 276019775
                                 );

                                 throw new IllegalAccessException("double");
                           }
                        }
                     default:
                        m709(var177, 1759102960);
                        double var35 = var18.xCoord;
                        double var72 = var0.getY();
                        double var121 = var13.getBlockBoundsMinY();
                        double var74 = var72 + var121;
                        double var124 = var18.zCoord;
                        return new Vec3(var35, var74, var124);
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -343797446) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (1485085970 ^ var177)) {
                  int var10000 = 2091235736 ^ var177;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == -1423479222 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (1138103894 ^ var177)) {
                     var10000 = 1631212160 ^ var177;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -1447753696) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (1046197739 ^ var177)) {
               int var182 = 1119253151 ^ var177;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == -760898918 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (975232738 ^ var177)) {
                  var182 = 2134583016 ^ var177;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 1389863880 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (587055824 ^ var177)) {
                     var182 = 893233956 ^ var177;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 154429496 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (1845360831 ^ var177)) {
                        var182 = 154238409 ^ var177;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 496560984 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (733254478 ^ var177)) {
                           var182 = 362276312 ^ var177;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 491059105 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (99209405 ^ var177)) {
                              var182 = 660547722 ^ var177;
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
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 681972753) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 184008752
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 63997883
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 955884795
         );

         throw new IOException("double");
      }
   }

   public static boolean isValidBlock(BlockPos var0) {
      int var10 = 145988390;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1167907120) {
         WorldClient var3 = f818.theWorld;
         Block var5 = var3.getBlockState(var0).getBlock();
         boolean var7 = false;
         return isValidBlock(var5, var7);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -429472688) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 2001641706
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1167907120
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1539771641
         );

         throw new RuntimeException();
      }
   }

   public static Block getBlockAtPos(BlockPos var0) {
      int var10 = 885243060;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1507990111) {
         var10 = 1416939384;
         WorldClient var4 = f818.theWorld;
         IBlockState var3 = var4.getBlockState(var0);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1549386814) {
            return var3.getBlock();
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1549386814) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1293272698);

            throw new RuntimeException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 2028655761) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1309218961
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1507990111
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1556296863
         );

         throw new IOException();
      }
   }

   public static boolean isValidBlock(Block var0, boolean var1) {
      int var46;
      label440: {
         label399: {
            label435: {
               label397: {
                  label436: {
                     label395: {
                        label415: {
                           var46 = 704713123;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1342737689) {
                              var46 = 1108078145;
                              if (var0 instanceof BlockCarpet) {
                                 var46 = 2121531276;
                                 return (boolean)((byte)(2121531276 ^ var46));
                              }

                              label370:
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 274690570) {
                                 var46 = 2066630645;
                                 if (var0 instanceof BlockSnow) {
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46)) {
                                          case 246009924:
                                             var46 = 2121531276;
                                             return (boolean)((byte)(2121531276 ^ var46));
                                          case 351918414:
                                             return (boolean)((byte)(2121531276 ^ var46));
                                          case 1353582126:
                                          default:
                                             break label415;
                                          case 1786838972:
                                       }
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -646824021) {
                                    break label395;
                                 }

                                 var46 = 984938827;
                                 if (var0 instanceof BlockContainer) {
                                    var46 = 2121531276;
                                    return (boolean)((byte)(2121531276 ^ var46));
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -710423975) {
                                    break label415;
                                 }

                                 var46 = 24002378;
                                 if (var0 instanceof BlockBasePressurePlate) {
                                    var46 = m709(var46, 2132656326);
                                    return (boolean)((byte)(2121531276 ^ var46));
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 192019024) {
                                    break label415;
                                 }

                                 var46 = 1254884589;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1449142122) {
                                    break label436;
                                 }

                                 var46 = 1074542049;
                                 if (var0.getMaterial().isLiquid()) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 6401802) {
                                       var46 = 2121531276;
                                       return (boolean)((byte)(2121531276 ^ var46));
                                    }
                                    break label399;
                                 }

                                 var46 = m709(var46, 683379825);
                                 if (var1 != (1756871056 ^ var46)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1170066563) {
                                       break label435;
                                    }

                                    var46 = 1557050833 ^ var46;
                                    if (var0 instanceof BlockSlab != (880348225 ^ var46)) {
                                       var46 = m709(var46, 498409768);
                                       return (boolean)((byte)(701246825 ^ var46));
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1547148791) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1547148791) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (1507701065 ^ var46));

                                       int var49 = 1614569344 ^ var46;
                                       throw new IllegalAccessException("double");
                                    }

                                    var46 = 1550051806 ^ var46;
                                    if (var0 instanceof BlockStairs != (1746593183 ^ var46)) {
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46)) {
                                             case 162821374:
                                                var46 ^= 1104595190;
                                                return (boolean)((byte)(701246825 ^ var46));
                                             case 753167201:
                                                return (boolean)((byte)(701246825 ^ var46));
                                             case 1246139016:
                                             default:
                                                break label436;
                                             case 2023660287:
                                          }
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1087843579) {
                                       break label436;
                                    }

                                    var46 ^= 412996707;
                                    if (var0 instanceof BlockLadder != (1887908348 ^ var46)) {
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46)) {
                                             case 168132703:
                                                var46 ^= 1498094741;
                                                return (boolean)((byte)(701246825 ^ var46));
                                             case 1279182709:
                                                return (boolean)((byte)(701246825 ^ var46));
                                             case 1348794034:
                                                break;
                                             case 2025003529:
                                             default:
                                                break label399;
                                          }
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -2076602397) {
                                       break label415;
                                    }

                                    var46 ^= 779358679;
                                    if (var0 instanceof BlockStainedGlassPane != (1592991787 ^ var46)) {
                                       var46 ^= 2000620866;
                                       return (boolean)((byte)(701246825 ^ var46));
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -140967590) {
                                       break label397;
                                    }

                                    var46 ^= 131377300;
                                    if (var0 instanceof BlockWall != (1495763135 ^ var46)) {
                                       var46 ^= 1894491606;
                                       return (boolean)((byte)(701246825 ^ var46));
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -918796806) {
                                       break label440;
                                    }

                                    var46 ^= 344968376;
                                    if (var0 instanceof BlockWeb != (1302873095 ^ var46)) {
                                       var46 ^= 1684302190;
                                       return (boolean)((byte)(701246825 ^ var46));
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1833050170) {
                                       break label370;
                                    }

                                    var46 ^= 113987487;
                                    if (var0 instanceof BlockCactus != (1264782232 ^ var46)) {
                                       var46 = m709(var46, 1655645937);
                                       return (boolean)((byte)(701246825 ^ var46));
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1528323266) {
                                       break label415;
                                    }

                                    var46 ^= 1410978878;
                                    if (var0 instanceof BlockFalling != (528146342 ^ var46)) {
                                       var46 ^= 917959375;
                                       return (boolean)((byte)(701246825 ^ var46));
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -69796560) {
                                       break label370;
                                    }

                                    var46 ^= 300468023;
                                    Block var3 = Blocks.glass_pane;
                                    if (var0 == var3) {
                                       var46 ^= 660485624;
                                       return (boolean)((byte)(701246825 ^ var46));
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1955644552) {
                                       break label370;
                                    }

                                    var46 ^= 391344038;
                                    Block var43 = Blocks.iron_bars;
                                    if (var0 == var43) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -838092360) {
                                          var46 ^= 806181470;
                                          return (boolean)((byte)(701246825 ^ var46));
                                       }
                                       break label415;
                                    }

                                    label386:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46)) {
                                          case 31903547:
                                             var46 ^= 1571279766;
                                          case 40816028:
                                             break label386;
                                          case 660506835:
                                          default:
                                             break label440;
                                          case 1425613983:
                                       }
                                    }
                                 } else {
                                    label380:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46)) {
                                          case 182689584:
                                             var46 ^= 751902001;
                                             break label380;
                                          case 389311725:
                                          default:
                                             break label395;
                                          case 967064516:
                                             break label380;
                                          case 1594583242:
                                       }
                                    }
                                 }

                                 if (var0.getMaterial().isSolid() == (1147577505 ^ var46)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 590685450) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 590685450) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (1783261403 ^ var46));

                                       int var53 = 93378492 ^ var46;
                                       throw new RuntimeException("double");
                                    }

                                    var46 ^= 119456155;
                                    if (var0.isTranslucent() != (1131963706 ^ var46)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 465775058) {
                                          break label415;
                                       }

                                       var46 ^= 428530704;
                                       if (var0.isFullBlock() == (1525856554 ^ var46)) {
                                          label297:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46)) {
                                                case 3546163:
                                                   var46 ^= 1258620274;
                                                   break label297;
                                                case 1350136869:
                                                   break;
                                                case 1414992206:
                                                default:
                                                   break label435;
                                                case 1563750183:
                                                   break label297;
                                             }
                                          }

                                          byte var40 = (byte)(301448280 ^ var46);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1883381056) {
                                             int var52 = 1547992548 ^ var46;
                                             return (boolean)var40;
                                          }
                                          break label370;
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -678049454) {
                                          break label370;
                                       }

                                       var46 ^= 2131251644;
                                    } else {
                                       var46 ^= 1719831980;
                                    }
                                 } else {
                                    var46 = m709(var46, 1637633079);
                                 }

                                 byte var76 = (byte)(637200535 ^ var46);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 802636977) {
                                    label322:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46)) {
                                          case 160827224:
                                             var46 ^= 133080922;
                                          case 885468527:
                                             break label322;
                                          case 1622508640:
                                          default:
                                             break label397;
                                          case 2064423794:
                                       }
                                    }

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46) != 34044047) {
                                          throw null;
                                       }

                                       throw new IllegalAccessException();
                                    } catch (IllegalAccessException var47) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var46)) {
                                          case -1064078935:
                                             var46 ^= 1195848045;
                                             break;
                                          case 279084641:
                                             var46 ^= 1564545172;
                                             break;
                                          default:
                                             throw new RuntimeException("Error in hash");
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -89457981) {
                                       int var63 = 853974756 ^ var46;
                                       return (boolean)var76;
                                    }
                                    break label415;
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -69796560) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1030121788 ^ var46)) {
                                 int var54 = 226897406 ^ var46;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 274690570 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1399942170 ^ var46)) {
                                    var54 = 1672742557 ^ var46;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 802636977
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (952265147 ^ var46)) {
                                       var54 = 1818113397 ^ var46;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -678049454
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1971133465 ^ var46)) {
                                          var54 = 105009003 ^ var46;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1883381056
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1216616847 ^ var46)) {
                                             var54 = 500342280 ^ var46;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1833050170
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (468913927 ^ var46)) {
                                                var54 = 419776549 ^ var46;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1342737689
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (353850388 ^ var46)) {
                                                   var54 = 81216721 ^ var46;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1955644552
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (81619288 ^ var46)) {
                                                      var54 = 1651062179 ^ var46;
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
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 465775058) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1391185703 ^ var46)) {
                              int var69 = 388652895 ^ var46;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -710423975 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1216699759 ^ var46)) {
                                 var69 = 730058171 ^ var46;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1528323266 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1188475615 ^ var46)
                                    )
                                  {
                                    var69 = 273512188 ^ var46;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -838092360
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1623432655 ^ var46)) {
                                       var69 = 1512498647 ^ var46;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -89457981
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (643672457 ^ var46)) {
                                          var69 = 1626023638 ^ var46;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -2076602397
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1204716095 ^ var46)) {
                                             var69 = 178905375 ^ var46;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 192019024
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1528095528 ^ var46)) {
                                                var69 = 1031769662 ^ var46;
                                                throw new IOException("double");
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
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -646824021) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (830454433 ^ var46));

                     int var68 = 1895210316 ^ var46;
                     throw new RuntimeException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1839074786) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (602228177 ^ var46)) {
                        int var65 = 535954193 ^ var46;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1449142122 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (428472024 ^ var46)) {
                           var65 = 950999258 ^ var46;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1087843579 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (31806802 ^ var46)) {
                              var65 = 1638472828 ^ var46;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -140967590) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (1772722816 ^ var46));

               int var62 = 531474063 ^ var46;
               throw new IllegalAccessException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1315007305) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (348206163 ^ var46)) {
                  int var50 = 1517194734 ^ var46;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1170066563 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1548602074 ^ var46)) {
                     var50 = 681301121 ^ var46;
                     throw new IOException("double");
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 6401802) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (95989211 ^ var46));

         int var64 = 908797574 ^ var46;
         throw new IllegalAccessException("double");
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -918796806) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (351677548 ^ var46));

      int var10000 = 1830083096 ^ var46;
      throw new RuntimeException("double");
   }

   public static boolean isInLiquid() {
      int var61 = 933263481;
      if (f818.thePlayer != null) {
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1123826743) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1739623583) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1672452149
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1123826743
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1431666720
            );

            throw new IllegalAccessException("double");
         } else {
            label291: {
               label311: {
                  var61 = 2002157486;
                  if (f818.theWorld == null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1162609293) {
                        var61 = 1420076232;
                        return (boolean)((byte)(1420076232 ^ var61));
                     }
                  } else {
                     label307: {
                        var61 = 1990874125;
                        AxisAlignedBB var5 = f818.thePlayer.getEntityBoundingBox();
                        label287:
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1252876181) {
                           var61 = 936202728;
                           int var6 = MathHelper.floor_double(var5.minX);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1100312767) {
                              var61 = 96925090;
                              int var27 = MathHelper.floor_double(var5.maxX);
                              byte var1 = 1;
                              int var7 = var27 + var1;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 775400720) {
                                 break label307;
                              }

                              var61 = 1978810498;
                              int var8 = MathHelper.floor_double(var5.minZ);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1349385197) {
                                 break label311;
                              }

                              var61 = 578441214;
                              int var36 = MathHelper.floor_double(var5.maxZ);
                              byte var55 = 1;
                              int var9 = var36 + var55;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 332562417) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 332562417) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 55948618);

                                 throw new RuntimeException("double");
                              }

                              var61 = 1316855573;
                              int var10 = MathHelper.floor_double(var5.minY);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1944909994) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1944909994) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1375686753);

                                 throw new IllegalAccessException("double");
                              }

                              var61 = 1311974073;
                              int var11 = var6;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1905857994) {
                                 break label291;
                              }

                              var61 = 773604579;

                              label284:
                              while (true) {
                                 if (var11 >= var7) {
                                    var61 = 1548887555 ^ var61;
                                    return (boolean)((byte)(1917739744 ^ var61));
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1893869337) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1893869337) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (1178398694 ^ var61));

                                    int var80 = 250570638 ^ var61;
                                    throw new IllegalAccessException("double");
                                 }

                                 var61 ^= 775620363;
                                 int var12 = var8;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 20586304) {
                                    break;
                                 }

                                 var61 = 500134612 ^ var61;

                                 label258:
                                 while (true) {
                                    if (var12 >= var9) {
                                       var61 = 419512001 ^ var61;
                                       var11 += 82382844 ^ var61;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 659062760) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 659062760) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (257647104 ^ var61));

                                          int var77 = 1052456460 ^ var61;
                                          throw new RuntimeException("double");
                                       }

                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                                             case 77232660:
                                                var61 ^= 1968452313;
                                             case 150519326:
                                                break label258;
                                             case 995871799:
                                             default:
                                                break label311;
                                             case 1126052851:
                                          }
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -280917536) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -280917536) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (1484144460 ^ var61));

                                       int var10000 = 1429666607 ^ var61;
                                       throw new RuntimeException("double");
                                    }

                                    var61 = 1490234523 ^ var61;
                                    WorldClient var47 = f818.theWorld;
                                    BlockPos var58 = new BlockPos(var11, var10, var12);
                                    Block var13 = var47.getBlockState(var58).getBlock();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 702082362) {
                                       break label307;
                                    }

                                    var61 ^= 1611709535;
                                    if (var13 instanceof BlockLiquid != (623616504 ^ var61)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 693964737) {
                                          var61 = 1374308477 ^ var61;
                                          return (boolean)((byte)(1958865284 ^ var61));
                                       }
                                       break label307;
                                    }

                                    var61 = 502244074 ^ var61;
                                    var12 += 952369939 ^ var61;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -970975087) {
                                       break label311;
                                    }

                                    var61 = m709(var61, 768741727);

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61) != 148559459) {
                                          throw null;
                                       }

                                       throw new IOException();
                                    } catch (IOException var62) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var61)) {
                                          case -1464823192:
                                             var61 = 1832850054 ^ var61;
                                             break;
                                          case -213968173:
                                             var61 = m709(var61, 105833361);
                                             break;
                                          default:
                                             throw new RuntimeException("Error in hash");
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1052244389) {
                                          break label291;
                                       }

                                       var61 = 1707160055 ^ var61;
                                    }
                                 }

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61) != 207542216) {
                                       throw null;
                                    }

                                    throw new IllegalAccessException();
                                 } catch (IllegalAccessException var63) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var61)) {
                                       case -1914050269:
                                          var61 = 10538474 ^ var61;
                                          break;
                                       case -1739623583:
                                          var61 = 1108614818 ^ var61;
                                          break;
                                       default:
                                          throw new IllegalAccessException("Error in hash");
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1997568397) {
                                       break label287;
                                    }

                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                                          case 187331474:
                                             var61 ^= 1593947181;
                                             continue label284;
                                          case 1064520193:
                                          default:
                                             break label284;
                                          case 1446520905:
                                             continue label284;
                                          case 1557006917:
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 20586304) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (364703779 ^ var61)) {
                                 int var78 = 315407275 ^ var61;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1100312767
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (2017300318 ^ var61)) {
                                    var78 = 978535431 ^ var61;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1252876181) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (357726080 ^ var61)) {
                              int var75 = 1480668607 ^ var61;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1997568397 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (29500227 ^ var61)) {
                                 var75 = 585931701 ^ var61;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -213968173) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (429821418 ^ var61)) {
                        int var85 = 537389391 ^ var61;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 693964737 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (869812853 ^ var61)) {
                           var85 = 16671292 ^ var61;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 775400720 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (2051447153 ^ var61)) {
                              var85 = 544202712 ^ var61;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1508946901 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (122782809 ^ var61)) {
                                 var85 = 1047637866 ^ var61;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1162609293 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (638211975 ^ var61)
                                    )
                                  {
                                    var85 = 768714642 ^ var61;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1524292030
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (79707893 ^ var61)) {
                                       var85 = 358589011 ^ var61;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 702082362
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1217213788 ^ var61)) {
                                          var85 = 439741251 ^ var61;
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
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1349385197) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (83058212 ^ var61)) {
                     int var83 = 1869812909 ^ var61;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -970975087 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1139925906 ^ var61)) {
                        var83 = 1179570151 ^ var61;
                        throw new IOException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1905857994) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1027477331 ^ var61)) {
                  int var81 = 16320764 ^ var61;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1052244389 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (195221036 ^ var61)) {
                     var81 = 2073971436 ^ var61;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      } else {
         var61 = 1420076232;
         return (boolean)((byte)(1420076232 ^ var61));
      }
   }

   public static boolean isOnLiquid() {
      int var78 = 636300240;
      if (f818.thePlayer == null) {
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == 795434625) {
            return false;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 795434625) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 1580415100
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -265914664
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 2051133142
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 1220193504
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 566259444
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 1776369633
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 1122127290
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -1962276109
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 1292770525
            );

            throw new RuntimeException();
         }
      } else {
         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var78)) {
               case 159097102:
                  var78 = 679491831;
               case 545001090:
                  AxisAlignedBB var8 = f818.thePlayer.getEntityBoundingBox();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == 1140967353) {
                     var78 = 2106022519 ^ var78;
                     if (var8 == null) {
                        var78 = 1544566556 ^ var78;
                        return (boolean)((byte)(152524188 ^ var78));
                     }

                     label313: {
                        label312: {
                           label311: {
                              label310: {
                                 label345: {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == -1472523262) {
                                       var78 = 155394470 ^ var78;
                                       AxisAlignedBB var21 = var8.contract(0.01, 0.0, 0.01);
                                       AxisAlignedBB var75 = var21.offset(0.0, -0.01, 0.0);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -501081806) {
                                          break label345;
                                       }

                                       var78 = 500381424 ^ var78;
                                       byte var9 = (byte)(1100445142 ^ var78);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 213626546) {
                                          break label310;
                                       }

                                       var78 = 105064622 ^ var78;
                                       int var10 = (int)var75.minY;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 1050864578) {
                                          break label345;
                                       }

                                       var78 = 629640394 ^ var78;
                                       int var11 = MathHelper.floor_double(var75.minX);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 312380819) {
                                          break label310;
                                       }

                                       var78 = 1719531383 ^ var78;

                                       label307:
                                       while (true) {
                                          double var52 = var75.maxX;
                                          int var56 = MathHelper.floor_double(var52 + 1.0);
                                          if (var11 >= var56) {
                                             m709(var78, 1923227859);
                                             return (boolean)var9;
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 561067560) {
                                             break label311;
                                          }

                                          var78 ^= 1460522947;
                                          int var12 = MathHelper.floor_double(var75.minZ);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -1726003150) {
                                             break label311;
                                          }

                                          var78 = 1303412090 ^ var78;

                                          label305:
                                          while (true) {
                                             double var58 = var75.maxZ;
                                             int var62 = MathHelper.floor_double(var58 + 1.0);
                                             if (var12 >= var62) {
                                                var78 = m709(var78, 1024722195);
                                                var11 += 596087150 ^ var78;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 473729913) {
                                                   break label312;
                                                }

                                                label282:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var78)) {
                                                      case 81168960:
                                                         var78 ^= 72483570;
                                                         break label282;
                                                      case 368119753:
                                                         break;
                                                      case 465475797:
                                                      default:
                                                         break label307;
                                                      case 540241987:
                                                         break label282;
                                                   }
                                                }

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var78) != 221112789) {
                                                      throw null;
                                                   }

                                                   throw new IllegalAccessException();
                                                } catch (IllegalAccessException var79) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var78)) {
                                                      case -1442075485:
                                                         var78 = 886136028 ^ var78;
                                                         break;
                                                      case 1051499753:
                                                         var78 = 1715845845 ^ var78;
                                                         break;
                                                      default:
                                                         throw new IllegalAccessException("Error in hash");
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 209799746) {
                                                      break label313;
                                                   }

                                                   var78 = m709(var78, 1170083725);
                                                   break;
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -191061024) {
                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 1721451242) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (1960938043 ^ var78)) {
                                                      int var90 = 1587722040 ^ var78;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == -191061024
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (1535423755 ^ var78)) {
                                                         var90 = 1558181407 ^ var78;
                                                         throw new IllegalAccessException("double");
                                                      }
                                                   }
                                                }
                                             }

                                             var78 = 248704727 ^ var78;
                                             WorldClient var40 = f818.theWorld;
                                             BlockPos var63 = new BlockPos(var11, var10, var12);
                                             Block var13 = var40.getBlockState(var63).getBlock();
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -2113153704) {
                                                break label312;
                                             }

                                             var78 ^= 2099988596;
                                             Block var64 = Blocks.air;
                                             if (var13 != var64) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 1800509179) {
                                                   break label307;
                                                }

                                                var78 = 1753790926 ^ var78;
                                                if (var13 instanceof BlockLiquid == (98732817 ^ var78)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == 789862536) {
                                                      var78 = 685681901 ^ var78;
                                                      return (boolean)((byte)(758917116 ^ var78));
                                                   }
                                                   break label310;
                                                }

                                                var78 = m709(var78, 375833410);
                                                var9 = (byte)(327436370 ^ var78);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -1675476328) {
                                                   break label312;
                                                }

                                                var78 = 568035154 ^ var78;
                                             } else {
                                                var78 = 1597373918 ^ var78;
                                             }

                                             var12 += 845139712 ^ var78;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -1828816887) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -1828816887) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != (486030823 ^ var78));

                                                int var89 = 148068436 ^ var78;
                                                throw new IOException("double");
                                             }

                                             label267:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var78)) {
                                                   case 26841934:
                                                      var78 ^= 744161754;
                                                      break label267;
                                                   case 823291600:
                                                   default:
                                                      break label345;
                                                   case 1662387710:
                                                      break;
                                                   case 1830267330:
                                                      break label267;
                                                }
                                             }

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var78) != 170479308) {
                                                   throw null;
                                                }

                                                throw new IOException();
                                             } catch (IOException var80) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var78)) {
                                                   case -265914664:
                                                      var78 = 115099745 ^ var78;
                                                      break;
                                                   case 1721451242:
                                                      var78 = 1410068199 ^ var78;
                                                      break;
                                                   default:
                                                      throw new IOException("Error in hash");
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -960219696) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -960219696) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != (1863382517 ^ var78));

                                                   int var88 = 1691548008 ^ var78;
                                                   throw new IOException("double");
                                                }

                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var78)) {
                                                      case 2334160:
                                                         var78 ^= 105583302;
                                                      case 334274394:
                                                         continue label305;
                                                      case 426928104:
                                                         break;
                                                      case 616392630:
                                                      default:
                                                         break label313;
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 1800509179) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (1139250083 ^ var78)) {
                                          int var92 = 352297280 ^ var78;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == -1472523262
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (464697964 ^ var78)) {
                                             var92 = 925326446 ^ var78;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -1442075485) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (1316717634 ^ var78)) {
                                       int var103 = 1850355503 ^ var78;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == -501081806
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (1887505024 ^ var78)) {
                                          var103 = 134157370 ^ var78;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == 1050864578
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (1882937027 ^ var78)) {
                                             var103 = 332636294 ^ var78;
                                             throw new RuntimeException("double");
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 312380819) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (1412924425 ^ var78)) {
                                    int var100 = 1566390940 ^ var78;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == 789862536
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (920885346 ^ var78)) {
                                       var100 = 1969693542 ^ var78;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == 213626546
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (1700574588 ^ var78)) {
                                          var100 = 1728086937 ^ var78;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -1726003150) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (344816375 ^ var78)) {
                                 int var98 = 1523465018 ^ var78;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == 561067560 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (627786218 ^ var78)) {
                                    var98 = 468632131 ^ var78;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 473729913) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (502621884 ^ var78)) {
                              int var95 = 1564403703 ^ var78;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == -2113153704 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (1511779361 ^ var78)) {
                                 var95 = 734427298 ^ var78;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == -1675476328 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) == (950944996 ^ var78)
                                    )
                                  {
                                    var95 = 696330724 ^ var78;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 209799746) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != (719606844 ^ var78));

                     int var94 = 1812119988 ^ var78;
                     throw new IOException("double");
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 1140967353) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != (248701834 ^ var78));

                  int var10000 = 512722487 ^ var78;
                  throw new RuntimeException("double");
               case 264550943:
               default:
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != -1268764493) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var78) != 819745933);

                  throw new IOException("double");
               case 2001592674:
            }
         }
      }
   }

   public static boolean canPlaceBlockOnSide(ItemStack var0, BlockPos var1, EnumFacing var2) {
      int var21 = 425883457;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -887899640) {
         var21 = 610097075;
         if (var0 == null) {
            var21 = m709(var21, 975973003);
            return (boolean)((byte)(510754104 ^ var21));
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 585809305) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -208934464) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1825413810
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -987749312
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 381292943
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 585809305
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 917031930
            );

            throw new IllegalAccessException();
         }

         var21 = 1354157761;
         if (var0.getItem() instanceof ItemBlock) {
            ItemBlock var14 = (ItemBlock)var0.getItem();
            WorldClient var17 = f818.theWorld;
            EntityPlayerSP var18 = f818.thePlayer;
            return var14.canPlaceBlockOnSide(var17, var1, var2, var18, var0);
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -2051639798) {
            var21 = 510754104;
            return (boolean)((byte)(510754104 ^ var21));
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -2051639798) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (28022758 ^ var21)) {
            int var10000 = 1386019046 ^ var21;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -887899640 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1335803679 ^ var21)) {
               var10000 = 1286544555 ^ var21;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   public static float getFistBreakTicks(Block var0) {
      int var23;
      label164: {
         label170: {
            var23 = 2073970452;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -588105565) {
               var23 = 1646560222;
               float var3 = var0.getBlockHardness();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 287579891) {
                  break label170;
               }

               var23 = 1414329659;
               if (var3 < 0.0F) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -1570264614) {
                     return Float.MAX_VALUE;
                  }
               } else {
                  label169: {
                     var23 = m709(var23, 1714599970);
                     float var39;
                     if (((var39 = var3 - 0.0F) == 0.0F ? 0 : (var39 < 0.0F ? -1 : 1)) == (847138073 ^ var23)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -1812830007) {
                           int var30 = 1960033492 ^ var23;
                           return 0.0F;
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -1812830007) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != (2071707254 ^ var23));

                        int var29 = 941227309 ^ var23;
                        throw new IOException("double");
                     }

                     label160:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23)) {
                           case 30705438:
                              var23 ^= 2184786;
                           case 1019307837:
                              break label160;
                           case 1274625209:
                           default:
                              break label169;
                           case 1878892981:
                        }
                     }

                     if (var0.getMaterial().isToolNotRequired() == (845093707 ^ var23)) {
                        var23 = m709(var23, 782718754);
                        float var40 = 100.0F;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -406691000) {
                           int var28 = 1329626817 ^ var23;
                           return var3 * var40;
                        }
                        break label164;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -1829184935) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -1829184935) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != (1595143124 ^ var23));

                        int var24 = 1364153366 ^ var23;
                        throw new RuntimeException("double");
                     }

                     var23 = 199844281 ^ var23;
                     float var17 = 30.0F;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -843851887) {
                        break label170;
                     }

                     label146:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23)) {
                           case 148180167:
                           default:
                              break label170;
                           case 218138024:
                              break label146;
                           case 265402242:
                              var23 ^= 1902777413;
                              break label146;
                           case 854473926:
                        }
                     }

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23) != 220946014) {
                           throw null;
                        }

                        throw new RuntimeException();
                     } catch (RuntimeException var21) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var23)) {
                           case -1203235821:
                              var23 = 786699455 ^ var23;
                              break;
                           case 1189311930:
                              var23 = 288454794 ^ var23;
                              break;
                           default:
                              throw new IOException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -815222294) {
                        break label164;
                     }

                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23)) {
                           case 238748411:
                              int var10000 = 173352085 ^ var23;
                              return var3 * var17;
                           case 599865953:
                              return var3 * var17;
                           case 1090671016:
                           default:
                              break label164;
                           case 1232140870:
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -1570264614) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1690565154 ^ var23)) {
                  int var31 = 1799445014 ^ var23;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -588105565 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1198909702 ^ var23)) {
                     var31 = 1714764684 ^ var23;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 1189311930) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1934915891 ^ var23)) {
               int var33 = 747722353 ^ var23;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -843851887 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1461970994 ^ var23)) {
                  var33 = 342926552 ^ var23;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 896503402 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (523513847 ^ var23)) {
                     var33 = 1984364051 ^ var23;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -1648257726 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1897837058 ^ var23)) {
                        var33 = 1439324473 ^ var23;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -1203235821 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1535402599 ^ var23)) {
                           var33 = 1629072453 ^ var23;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 287579891 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (13770686 ^ var23)) {
                              var33 = 2041505625 ^ var23;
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
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -406691000) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (354793272 ^ var23)) {
            int var25 = 238518207 ^ var23;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -815222294 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (886904128 ^ var23)) {
               var25 = 1283354025 ^ var23;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -1035195808 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1085923504 ^ var23)) {
                  var25 = 1658246925 ^ var23;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   public static boolean hasAirNeighbor(BlockPos var0, BlockPos... var1) {
      int var49;
      label430: {
         label388: {
            label387: {
               label423: {
                  label385: {
                     label384: {
                        label383: {
                           label406: {
                              var49 = 1270174437;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1571460906) {
                                 var49 = 686412574;
                                 EnumFacing[] var4 = EnumFacing.values();
                                 int var5 = var4.length;
                                 int var6 = 0;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1196333297) {
                                    break label406;
                                 }

                                 var49 = 1343555414;

                                 label380:
                                 while (true) {
                                    if (var6 >= var5) {
                                       var49 = m709(var49, 72959693);
                                       return (boolean)((byte)(1414283675 ^ var49));
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -2136458574) {
                                       break;
                                    }

                                    var49 = 1869125521 ^ var49;
                                    EnumFacing var7 = var4[var6];
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -68385223) {
                                       break label406;
                                    }

                                    var49 = 1945263546 ^ var49;
                                    BlockPos var8 = var0.offset(var7);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1686006762) {
                                       break;
                                    }

                                    var49 = 83743426 ^ var49;
                                    WorldClient var24 = f818.theWorld;
                                    Block var26 = var24.getBlockState(var8).getBlock();
                                    Block var43 = Blocks.air;
                                    if (var26 != var43) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1133575674) {
                                          break label388;
                                       }

                                       var49 = 1630734758 ^ var49;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1242083529) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1242083529) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != (81438248 ^ var49));

                                          int var79 = 907599914 ^ var49;
                                          throw new IOException("double");
                                       }

                                       label333:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49)) {
                                             case 250068312:
                                                break;
                                             case 267269009:
                                                var49 ^= 2123432341;
                                             case 939443052:
                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49) != 170097231) {
                                                      throw null;
                                                   }

                                                   throw new IOException();
                                                } catch (IOException var50) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var49)) {
                                                      case -1597108552:
                                                         var49 = 354544474 ^ var49;
                                                         break;
                                                      case -1098859422:
                                                         var49 = m709(var49, 1458060545);
                                                         break;
                                                      default:
                                                         throw new IllegalAccessException("Error in hash");
                                                   }
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 163665000) {
                                                   break label388;
                                                }

                                                var49 = m709(var49, 620237443);
                                                break label333;
                                             case 2106688665:
                                             default:
                                                break label385;
                                          }
                                       }
                                    } else {
                                       var49 = m709(var49, 1199690501);
                                       byte var9 = (byte)(267635898 ^ var49);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 2141087184) {
                                          break label383;
                                       }

                                       var49 = 1916866141 ^ var49;
                                       BlockPos[] var10 = var1;
                                       int var11 = var1.length;
                                       int var12 = (byte)(2108867303 ^ var49);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -308930757) {
                                          break label384;
                                       }

                                       var49 = 1488834458 ^ var49;

                                       label376:
                                       while (true) {
                                          if (var12 < var11) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 678980585) {
                                                break label385;
                                             }

                                             var49 ^= 211362574;
                                             BlockPos var13 = var10[var12];
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1286697881) {
                                                break label423;
                                             }

                                             var49 = 295583252 ^ var49;
                                             if (var8.equals(var13) == (940052583 ^ var49)) {
                                                var49 = 594195887 ^ var49;
                                                var12 += 459449801 ^ var49;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -619368896) {
                                                   break label387;
                                                }

                                                var49 = 1579771730 ^ var49;

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49) != 105024577) {
                                                      throw null;
                                                   }

                                                   throw new RuntimeException();
                                                } catch (RuntimeException var53) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var49)) {
                                                      case 34238648:
                                                         var49 = 625667337 ^ var49;
                                                         break;
                                                      case 710808786:
                                                         var49 = m709(var49, 1614832004);
                                                         break;
                                                      default:
                                                         throw new IllegalAccessException("Error in hash");
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 677189873) {
                                                      break label383;
                                                   }

                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49)) {
                                                         case 130459905:
                                                            var49 ^= 306787;
                                                            continue label376;
                                                         case 379870814:
                                                         default:
                                                            break label423;
                                                         case 977387259:
                                                            break;
                                                         case 1087319152:
                                                            continue label376;
                                                      }
                                                   }
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -1069513927) {
                                                break label384;
                                             }

                                             var49 = 1394594137 ^ var49;
                                             var9 = (byte)(1796718911 ^ var49);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1488849395) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1488849395) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != (1011481532 ^ var49));

                                                int var10000 = 743324449 ^ var49;
                                                throw new IllegalAccessException("double");
                                             }

                                             var49 = m709(var49, 1738582566);

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49) != 144921545) {
                                                   throw null;
                                                }

                                                throw new IllegalAccessException();
                                             } catch (IllegalAccessException var51) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var49)) {
                                                   case -1175454782:
                                                      var49 = 550309421 ^ var49;
                                                      break;
                                                   case 1706776768:
                                                      var49 = 2068290125 ^ var49;
                                                      break;
                                                   default:
                                                      throw new IOException("Error in hash");
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -1081636181) {
                                                break label387;
                                             }

                                             label317:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49)) {
                                                   case 140682340:
                                                      var49 ^= 1921944981;
                                                      break label317;
                                                   case 524219510:
                                                   default:
                                                      break label387;
                                                   case 1067065778:
                                                      break label317;
                                                   case 1659274874:
                                                }
                                             }
                                          } else {
                                             var49 = m709(var49, 544305597);
                                          }

                                          if (var9 == (92175552 ^ var49)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 737404416) {
                                                var49 = 1334070919 ^ var49;
                                                return (boolean)((byte)(1257910854 ^ var49));
                                             }
                                             break label406;
                                          }

                                          var49 = m709(var49, 549340366);
                                          break;
                                       }
                                    }

                                    var6 += 633354255 ^ var49;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 771866737) {
                                       break;
                                    }

                                    var49 = m709(var49, 1402497917);

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49) != 88823798) {
                                          throw null;
                                       }

                                       throw new IllegalAccessException();
                                    } catch (IllegalAccessException var52) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var49)) {
                                          case -1295869029:
                                             var49 = 273079806 ^ var49;
                                             break;
                                          case -602904814:
                                             var49 = m709(var49, 1033667183);
                                             break;
                                          default:
                                             throw new RuntimeException("Error in hash");
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 821326955) {
                                          break label430;
                                       }

                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49)) {
                                             case 98259503:
                                                var49 ^= 906725851;
                                                continue label380;
                                             case 648163081:
                                             default:
                                                break label430;
                                             case 771043918:
                                                break;
                                             case 1577073293:
                                                continue label380;
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1571460906) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (239854358 ^ var49)) {
                                    int var82 = 2135329191 ^ var49;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -2136458574
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1396469932 ^ var49)) {
                                       var82 = 1817490666 ^ var49;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -602904814
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1010847184 ^ var49)) {
                                          var82 = 2108844525 ^ var49;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1175454782
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (2087440868 ^ var49)) {
                                             var82 = 806934947 ^ var49;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 771866737
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1322513389 ^ var49)) {
                                                var82 = 967580988 ^ var49;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1686006762
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (944481438 ^ var49)) {
                                                   var82 = 1300468900 ^ var49;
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
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -68385223) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1814825944 ^ var49)) {
                                 int var88 = 1623219371 ^ var49;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 737404416 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (280866391 ^ var49)) {
                                    var88 = 1485033942 ^ var49;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1196333297
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1045572367 ^ var49)) {
                                       var88 = 1791127838 ^ var49;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 710808786) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (60070495 ^ var49)) {
                              int var71 = 1032107261 ^ var49;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1597108552 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1038622737 ^ var49)) {
                                 var71 = 1884842642 ^ var49;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1295869029 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (200646599 ^ var49)
                                    )
                                  {
                                    var71 = 1053401458 ^ var49;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 677189873
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1548693541 ^ var49)) {
                                       var71 = 1336089855 ^ var49;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 2141087184
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (2022467500 ^ var49)) {
                                          var71 = 1462665681 ^ var49;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -1069513927) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1097064138 ^ var49)) {
                           int var69 = 1485145413 ^ var49;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -308930757 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (720766708 ^ var49)) {
                              var69 = 1278610463 ^ var49;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 678980585) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != (1641117204 ^ var49));

                  int var76 = 2060500098 ^ var49;
                  throw new IllegalAccessException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -1098859422) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (592066334 ^ var49)) {
                     int var67 = 1976891987 ^ var49;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1286697881 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1334194081 ^ var49)) {
                        var67 = 1636102048 ^ var49;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -619368896) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (861371768 ^ var49)) {
                  int var64 = 669058242 ^ var49;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1473352250 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (855187454 ^ var49)) {
                     var64 = 2109886663 ^ var49;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1081636181 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (281268604 ^ var49)) {
                        var64 = 317734368 ^ var49;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1133575674) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (466880932 ^ var49)) {
               int var80 = 872331636 ^ var49;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 163665000 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (2145753216 ^ var49)) {
                  var80 = 566204130 ^ var49;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 821326955) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1075596071 ^ var49)) {
            int var77 = 466670532 ^ var49;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 34238648 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (205880649 ^ var49)) {
               var77 = 1048622305 ^ var49;
               throw new RuntimeException("double");
            }
         }
      }
   }

   public static double dist2PointAABB(Vec3 var0, BlockPos var1) {
      int var109 = 1337284543;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 2108341754) {
         var109 = 777000003;
         double var19 = var1.getX();
         int var58 = var1.getX();
         byte var4 = 1;
         double var60 = var58 + var4;
         double var96 = var0.xCoord;
         double var62 = Math.min(var60, var96);
         double var6 = Math.max(var19, var62);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 1921032729) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 1921032729) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 336617569);

            throw new RuntimeException("double");
         }

         var109 = 1999318231;
         double var25 = var1.getY();
         int var65 = var1.getY();
         byte var94 = 1;
         double var67 = var65 + var94;
         double var99 = var0.yCoord;
         double var69 = Math.min(var67, var99);
         double var8 = Math.max(var25, var69);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != -1185323333) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != -1185323333) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 692918936);

            throw new IllegalAccessException("double");
         }

         var109 = 337329585;
         double var31 = var1.getZ();
         int var72 = var1.getZ();
         byte var95 = 1;
         double var74 = var72 + var95;
         double var102 = var0.zCoord;
         double var76 = Math.min(var74, var102);
         double var10 = Math.max(var31, var76);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == -1596330616) {
            var109 = 806469132;
            double var36 = var0.xCoord;
            double var12 = var36 - var6;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != -2138181535) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != -2138181535) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 236427400);

               throw new RuntimeException("double");
            }

            var109 = 586377122;
            double var41 = var0.yCoord;
            double var14 = var41 - var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 396049681) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 396049681) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != 1109005879);

               throw new IOException("double");
            }

            var109 = 761794919;
            double var46 = var0.zCoord;
            double var16 = var46 - var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 1799392057) {
               double var52 = var12 * var12;
               double var88 = var14 * var14;
               double var54 = var52 + var88;
               double var92 = var16 * var16;
               return var54 + var92;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) != -1596330616) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (2109913512 ^ var109)) {
            int var10000 = 1509608307 ^ var109;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 1799392057 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (1167932141 ^ var109)) {
               var10000 = 1264899100 ^ var109;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == 2108341754 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var109) == (1502297397 ^ var109)) {
                  var10000 = 933173624 ^ var109;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public static Vec3 getLookVec(float var0, float var1) {
      int var41 = 1536610152;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -592020670) {
         var41 = 955578264;
         float var13 = var0 * (float) (Math.PI / 180.0);
         float var9 = MathHelper.cos(var13 - (float) Math.PI);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -945308479) {
            var41 = 1574181968;
            float var17 = var0 * (float) (Math.PI / 180.0);
            float var10 = MathHelper.sin(var17 - (float) Math.PI);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -291446142) {
               var41 = 879122929;
               float var11 = MathHelper.cos(var1 * (float) (Math.PI / 180.0));
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -1556951159) {
                  var41 = 582845031;
                  float var12 = MathHelper.sin(var1 * (float) (Math.PI / 180.0));
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == 367792953) {
                     double var33 = var10 * var11;
                     double var35 = var12;
                     double var38 = var9 * var11;
                     return new Vec3(var33, var35, var38);
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -291446142) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (2061755190 ^ var41)) {
               int var10000 = 1316777247 ^ var41;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -1556951159 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (1920562109 ^ var41)) {
                  var10000 = 1406354701 ^ var41;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == 367792953 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (2037686151 ^ var41)) {
                     var10000 = 1801290249 ^ var41;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == -945308479 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) == (1293653136 ^ var41)) {
                        var10000 = 602487595 ^ var41;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -592020670) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 366021607
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != -1263862718
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var41) != 1006447075
         );

         throw new IllegalAccessException("double");
      }
   }

   public static MovingObjectPosition rayTraceBlock(float var0, float var1, double var2) {
      int var56;
      label82: {
         label81: {
            var56 = 1328515609;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 2038190282) {
               var56 = 945805697;
               EntityPlayerSP var18 = f818.thePlayer;
               Vec3 var14 = var18.getPositionEyes(1.0F);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -1023489015) {
                  var56 = 354141337;
                  Vec3 var15 = getLookVec(var0, var1);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -1461836600) {
                     break label81;
                  }

                  var56 = 882729495;
                  double var34 = var15.xCoord;
                  double var36 = var34 * var2;
                  double var41 = var15.yCoord;
                  double var43 = var41 * var2;
                  double var47 = var15.zCoord;
                  double var49 = var47 * var2;
                  Vec3 var16 = var14.addVector(var36, var43, var49);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -1528098631) {
                     break label82;
                  }

                  var56 = 814156474;
                  WorldClient var25 = f818.theWorld;
                  boolean var45 = false;
                  boolean var9 = true;
                  boolean var51 = false;
                  MovingObjectPosition var17 = var25.rayTraceBlocks(var14, var16, var45, var9, var51);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -2076682799) {
                     break label82;
                  }

                  var56 = 984222849;
                  if (var17 == null) {
                     m709(var56, 74292243);
                     return null;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -716151799) {
                     break label81;
                  }

                  var56 = 740403820;
                  MovingObjectPosition.MovingObjectType var29 = var17.typeOfHit;
                  MovingObjectPosition.MovingObjectType var39 = MovingObjectPosition.MovingObjectType.BLOCK;
                  if (var29 == var39) {
                     return var17;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 1628263265) {
                     return null;
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -1023489015) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (2126805571 ^ var56)) {
                  int var10000 = 1824343265 ^ var56;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 1628263265 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (776509771 ^ var56)) {
                     var10000 = 264994755 ^ var56;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -163806063 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1435338593 ^ var56)) {
                        var10000 = 645726391 ^ var56;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 2038190282 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (315225731 ^ var56)) {
                           var10000 = 958804474 ^ var56;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -716151799) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1777032753 ^ var56)) {
               int var62 = 1014246716 ^ var56;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -1461836600 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1946217175 ^ var56)) {
                  var62 = 118758564 ^ var56;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -1528098631) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (636833345 ^ var56)) {
            int var60 = 909159273 ^ var56;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -2076682799 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (702241804 ^ var56)) {
               var60 = 953211729 ^ var56;
               throw new IOException("double");
            }
         }
      }
   }

   static {
      f823[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f823[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f823[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f823[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f823[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f823[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f823[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f823[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f823[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f823[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f823[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f823[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f823[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f823[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f823[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var82 = 1951338782;
      int var79 = new Random(-5718648635719050786L).nextInt();
      f821 = -556125075 ^ var79;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -1569158925) {
         var82 = 333108868;
         f818 = Minecraft.getMinecraft();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -1630096352) {
            var82 = 1474369876;
            Class[] var4 = new Class[26];
            byte var1 = 0;
            var4[var1] = BlockStairs.class;
            byte var7 = 1;
            var4[var7] = BlockSlab.class;
            byte var8 = 2;
            var4[var8] = BlockEndPortalFrame.class;
            byte var9 = 3;
            var4[var9] = BlockEndPortal.class;
            byte var10 = 4;
            var4[var10] = BlockVine.class;
            byte var11 = 5;
            var4[var11] = BlockPumpkin.class;
            byte var12 = 6;
            var4[var12] = BlockCactus.class;
            byte var13 = 7;
            var4[var13] = BlockBush.class;
            byte var14 = 8;
            var4[var14] = BlockFalling.class;
            byte var15 = 9;
            var4[var15] = BlockWeb.class;
            byte var16 = 10;
            var4[var16] = BlockPane.class;
            byte var17 = 11;
            var4[var17] = BlockCarpet.class;
            byte var18 = 12;
            var4[var18] = BlockSnow.class;
            byte var19 = 13;
            var4[var19] = BlockFence.class;
            byte var20 = 14;
            var4[var20] = BlockFenceGate.class;
            byte var21 = 15;
            var4[var21] = BlockWall.class;
            byte var22 = 16;
            var4[var22] = BlockLadder.class;
            byte var23 = 17;
            var4[var23] = BlockTorch.class;
            byte var24 = 18;
            var4[var24] = BlockRedstoneWire.class;
            byte var25 = 19;
            var4[var25] = BlockRedstoneDiode.class;
            byte var26 = 20;
            var4[var26] = BlockBasePressurePlate.class;
            byte var27 = 21;
            var4[var27] = BlockTripWire.class;
            byte var28 = 22;
            var4[var28] = BlockTripWireHook.class;
            byte var29 = 23;
            var4[var29] = BlockRailBase.class;
            byte var30 = 24;
            var4[var30] = BlockSlime.class;
            byte var31 = 25;
            var4[var31] = BlockTNT.class;
            f819 = var4;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) == -1089942878) {
               Class[] var6 = new Class[10];
               byte var32 = 0;
               var6[var32] = BlockContainer.class;
               byte var33 = 1;
               var6[var33] = BlockWorkbench.class;
               byte var34 = 2;
               var6[var34] = BlockAnvil.class;
               byte var35 = 3;
               var6[var35] = BlockBed.class;
               byte var36 = 4;
               var6[var36] = BlockTrapDoor.class;
               byte var37 = 5;
               var6[var37] = BlockFenceGate.class;
               byte var38 = 6;
               var6[var38] = BlockFence.class;
               byte var39 = 7;
               var6[var39] = BlockButton.class;
               byte var40 = 8;
               var6[var40] = BlockLever.class;
               byte var41 = 9;
               var6[var41] = BlockJukebox.class;
               f820 = var6;
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1089942878) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 2096996761);

               throw new IOException("double");
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1630096352) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 715168618);

            throw new IllegalAccessException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -665767864) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 2021970868
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != -1569158925
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var82) != 1468702460
         );

         throw new IOException();
      }
   }

   public static String wrgpsbxtbs(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m708() {
      return new byte[]{84, 74, 70, 79, 23, 9, 102, 48, 78, 50, 4, 16, 83, 41, 9, 18, 103, 75, 59, 112, 105, 10, 10, 41, 7};
   }

   private static int m709(int var0, int var1) {
      return var1 ^ var0;
   }
}
