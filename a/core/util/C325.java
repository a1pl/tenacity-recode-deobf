package a.core.util;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C325 {
   private static final Minecraft f1962;
   private static int f1963;
   private transient int f1964;
   private static String f1965 = ByteBuffer.wrap(m2017()).asCharBuffer().toString();
   private static String[] f1966 = new String[19];

   public C325() {
      int var4 = 1658113190;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 82189750:
               break;
            case 209722425:
            default:
               throw new IOException();
            case 259796565:
            case 1969350576:
               this.f1964 = 366474822 ^ f1963;
               return;
         }
      }
   }

   public static boolean destroyBlock(World var0, BlockPos var1, boolean var2) {
      int var33 = 1420485770;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1521015726) {
         var33 = 360890396;
         IBlockState var8 = var0.getBlockState(var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1407844128) {
            var33 = 1439193738;
            Block var9 = var8.getBlock();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1371351982) {
               var33 = 200494976;
               short var21 = 2001;
               int var28 = Block.getStateId(var8);
               var0.playAuxSFX(var21, var1, var28);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1603959808) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1603959808) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1822597335);

                  throw new IllegalAccessException("double");
               }

               var33 = 249146587;
               Material var15 = var9.getMaterial();
               Material var22 = Material.air;
               if (var15 != var22) {
                  var33 = 1646248562;
                  if (var2) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 285086611) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 285086611) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 39800245);

                        throw new IllegalAccessException("double");
                     }

                     var33 = 201518013;
                     byte var7 = 0;
                     var9.dropBlockAsItem(var0, var1, var8, var7);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1612144104) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1612144104) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 930369532);

                        throw new RuntimeException("double");
                     }

                     var33 = 1830970129;
                  } else {
                     var33 = m2018(var33, 255697251);
                  }

                  IBlockState var27 = Blocks.air.getDefaultState();
                  byte var30 = (byte)(1830970130 ^ var33);
                  return var0.setBlockState(var1, var27, var30);
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1993172696) {
                  return false;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1993172696) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (2022967411 ^ var33)) {
                  int var10000 = 1166649236 ^ var33;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1371351982 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1545696954 ^ var33)) {
                     var10000 = 1608254720 ^ var33;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1829763784 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (2018573493 ^ var33)) {
                        var10000 = 1963497270 ^ var33;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1407844128) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1346763598);

            throw new IOException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1521015726) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1493775602);

         throw new RuntimeException("double");
      }
   }

   public static boolean onItemUse(
      ItemBlock var0, ItemStack var1, EntityPlayer var2, World var3, BlockPos var4, EnumFacing var5, float var6, float var7, float var8
   ) {
      int var177;
      label316: {
         label350: {
            label314: {
               label313: {
                  label312: {
                     var177 = 1765483253;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 1238964139) {
                        var177 = 764725570;
                        IBlockState var20 = var3.getBlockState(var4);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1822837265) {
                           break label312;
                        }

                        var177 = 940752957;
                        Block var21 = var20.getBlock();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -1063910935) {
                           break label313;
                        }

                        var177 = 1971965660;
                        if (!var21.isReplaceable(var3, var4)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -1404143901) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -1404143901) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 166721332);

                              throw new IOException("double");
                           }

                           var177 = 409354784;
                           var4 = var4.offset(var5);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -1020129024) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -1020129024) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 957818334);

                              throw new RuntimeException("double");
                           }

                           var177 = 1615997760;
                        } else {
                           var177 = m2018(var177, 366732700);
                        }

                        if (var1.stackSize == (1615997760 ^ var177)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 43080195) {
                              var177 = 253538524 ^ var177;
                              return (boolean)((byte)(1867422620 ^ var177));
                           }
                           break label350;
                        }

                        label309:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var177)) {
                              case 178213790:
                                 var177 ^= 505635789;
                              case 1506922296:
                                 if (var2.canPlayerEdit(var4, var5, var1) == (2121353357 ^ var177)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == -209042325) {
                                       var177 = 2064162295 ^ var177;
                                       return (boolean)((byte)(91870586 ^ var177));
                                    }
                                    break label309;
                                 } else {
                                    var177 ^= 261968234;
                                    Block var68 = var0.getBlock();
                                    byte var104 = (byte)(1911298535 ^ var177);
                                    if (var3.canBlockBePlaced(var68, var4, (boolean)var104, var5, null, var1) == (1911298535 ^ var177)) {
                                       var177 = 1569211990 ^ var177;
                                       return (boolean)((byte)(744775601 ^ var177));
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -1889480901) {
                                       break label350;
                                    }

                                    var177 = 683748311 ^ var177;
                                    int var70 = var1.getMetadata();
                                    int var22 = var0.getMetadata(var70);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -915828350) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -915828350) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != (942390533 ^ var177));

                                       int var194 = 1756256990 ^ var177;
                                       throw new IOException("double");
                                    }

                                    var177 = 1992957366 ^ var177;
                                    Block var42 = var0.getBlock();
                                    IBlockState var23 = var42.onBlockPlaced(var3, var4, var5, var6, var7, var8, var22, var2);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 2134473777) {
                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1663237513) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (295215429 ^ var177)) {
                                             int var192 = 783764883 ^ var177;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 2134473777
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (1431445960 ^ var177)) {
                                                var192 = 1255774896 ^ var177;
                                                throw new RuntimeException("double");
                                             }
                                          }
                                       }
                                    }

                                    var177 = 665940001 ^ var177;
                                    byte var106 = (byte)(139878308 ^ var177);
                                    if (var3.setBlockState(var4, var23, var106) == (139878311 ^ var177)) {
                                       var177 = 1027343851 ^ var177;
                                       return (boolean)((byte)(896162381 ^ var177));
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1119026488) {
                                       break label313;
                                    }

                                    var177 = 1992874638 ^ var177;
                                    IBlockState var163 = var3.getBlockState(var4);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -185325237) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -185325237) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != (656255855 ^ var177));

                                       int var191 = 1995325656 ^ var177;
                                       throw new IllegalAccessException("double");
                                    }

                                    var177 = 1952260642 ^ var177;
                                    Block var49 = var163.getBlock();
                                    Block var75 = var0.getBlock();
                                    if (var49 == var75) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1444755544) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1444755544) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != (2044928804 ^ var177));

                                          int var10000 = 1086113857 ^ var177;
                                          throw new IOException("double");
                                       }

                                       var177 = 1762028362 ^ var177;
                                       ItemBlock.setTileEntityNBT(var3, var2, var4, var1);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 506356235) {
                                          break label312;
                                       }

                                       var177 = 896326673 ^ var177;
                                       Block var53 = var0.getBlock();
                                       var53.onBlockPlacedBy(var3, var4, var163, var2, var1);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -1253539198) {
                                          break label316;
                                       }

                                       var177 = 844449044 ^ var177;
                                    } else {
                                       var177 = m2018(var177, 1849684559);
                                    }

                                    Set var54 = C95.hiddenBlocks;
                                    if (var54.contains(var4) == (1694258500 ^ var177)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 669166115) {
                                          break label314;
                                       }

                                       var177 = 1334124576 ^ var177;
                                       int var57 = C28.getInstance().getVersion();
                                       byte var79 = (byte)(729380171 ^ var177);
                                       if (var57 != var79) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1540074273) {
                                             break label316;
                                          }

                                          var177 = 738250366 ^ var177;
                                          WorldClient var62 = f1962.theWorld;
                                          BlockPos var89 = var4.add(0.5, 0.5, 0.5);
                                          String var103 = var0.getBlock().stepSound.getPlaceSound();
                                          float var118 = var0.getBlock().stepSound.getVolume();
                                          float var119 = var118 + 1.0F;
                                          float var120 = var119 / 2.0F;
                                          float var131 = var0.getBlock().stepSound.getFrequency();
                                          float var132 = var131 * 0.8F;
                                          byte var142 = (byte)(125418266 ^ var177);
                                          var62.playSoundAtPos(var89, var103, var120, var132, (boolean)var142);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1003346128) {
                                             break label312;
                                          }

                                          var177 = 1637745175 ^ var177;

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var177) != 123768942) {
                                                throw null;
                                             }

                                             throw new IllegalAccessException();
                                          } catch (IllegalAccessException var167) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var177)) {
                                                case -652594896:
                                                   var177 = m2018(var177, 308056732);
                                                   break;
                                                case 926795883:
                                                   var177 = m2018(var177, 1872260535);
                                                   break;
                                                default:
                                                   throw new RuntimeException("Error in hash");
                                             }
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1274979792) {
                                             break label309;
                                          }

                                          label297:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var177)) {
                                                case 20058655:
                                                default:
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 926795883) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != (406976770 ^ var177));

                                                   int var182 = 1958426602 ^ var177;
                                                   throw new RuntimeException("double");
                                                case 40346967:
                                                   var177 ^= 1628844759;
                                                   break label297;
                                                case 436316205:
                                                   break;
                                                case 1421099097:
                                                   break label297;
                                             }
                                          }
                                       } else {
                                          var177 = m2018(var177, 534483595);
                                          float var82 = var4.getX();
                                          double var84 = var82 + 0.5F;
                                          float var111 = var4.getY();
                                          double var113 = var111 + 0.5F;
                                          float var137 = var4.getZ();
                                          double var139 = var137 + 0.5F;
                                          String var150 = var0.getBlock().stepSound.getPlaceSound();
                                          float var154 = var0.getBlock().stepSound.getVolume();
                                          float var155 = var154 + 1.0F;
                                          float var156 = var155 / 2.0F;
                                          float var161 = var0.getBlock().stepSound.getFrequency();
                                          float var162 = var161 * 0.8F;
                                          var3.playSoundEffect(var84, var113, var139, var150, var156, var162);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -1525203079) {
                                             break label312;
                                          }

                                          var177 = 1556808066 ^ var177;
                                       }
                                    } else {
                                       var177 = m2018(var177, 211137321);
                                    }

                                    int var86 = var1.stackSize;
                                    byte var97 = (byte)(1751770732 ^ var177);
                                    int var87 = var86 - var97;
                                    var1.stackSize = var87;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1129263979) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1129263979) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != (1393319225 ^ var177));

                                       int var190 = 1052433188 ^ var177;
                                       throw new RuntimeException("double");
                                    }

                                    var177 = 1560525857 ^ var177;
                                    return (boolean)((byte)(896162381 ^ var177));
                                 }
                              case 633499362:
                                 break;
                              case 976168638:
                              default:
                                 break label314;
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -209042325) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (1465038954 ^ var177)) {
                           int var183 = 272955286 ^ var177;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 1274979792 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (396038229 ^ var177)) {
                              var183 = 2096691385 ^ var177;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 1238964139 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (1810079536 ^ var177)
                                 )
                               {
                                 var183 = 611403192 ^ var177;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 2054479075) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (1626380316 ^ var177)) {
                        int var199 = 1119664414 ^ var177;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 506356235 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (1445233916 ^ var177)) {
                           var199 = 1727707541 ^ var177;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 1822837265 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (2122911288 ^ var177)) {
                              var199 = 1612548019 ^ var177;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == -1525203079
                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (1814715855 ^ var177)) {
                                 var199 = 1541275714 ^ var177;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 1003346128
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (785647899 ^ var177)) {
                                    var199 = 1552776703 ^ var177;
                                    throw new IllegalAccessException();
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -1063910935) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (1968599805 ^ var177)) {
                     int var197 = 548781164 ^ var177;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 1119026488 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (1313329884 ^ var177)) {
                        var197 = 1422539300 ^ var177;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 669166115) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != (1487679278 ^ var177));

            int var189 = 593719029 ^ var177;
            throw new IOException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -1889480901) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (1975167212 ^ var177)) {
               int var195 = 481383041 ^ var177;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 43080195 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (1577653066 ^ var177)) {
                  var195 = 1798146611 ^ var177;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -1420635551) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (152027324 ^ var177)) {
            int var186 = 190681691 ^ var177;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == -1253539198 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (809067077 ^ var177)) {
               var186 = 478888573 ^ var177;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 1540074273 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (883929127 ^ var177)) {
                  var186 = 1087563920 ^ var177;
                  throw new IOException("double");
               }
            }
         }
      }
   }

   static {
      f1966[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1966[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
      f1966[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
      f1966[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
      f1966[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
      f1966[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
      f1966[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
      f1966[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
      f1966[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
      f1966[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
      f1966[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f1966[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f1966[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
      f1966[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
      f1966[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
      f1966[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
      f1966[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
      f1966[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
      f1966[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var6 = 2072575845;
      int var3 = new Random(5261630277750123483L).nextInt();
      f1963 = 1703427887 ^ var3;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -599262421) {
         f1962 = Minecraft.getMinecraft();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -587025766) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 339651667
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -599262421
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 898141057
         );

         throw new IllegalAccessException();
      }
   }

   public static String qgxpaqnttr(byte[] var0, int var1) {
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
      String var29 = f1965;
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

   private static byte[] m2017() {
      return new byte[0];
   }

   private static int m2018(int var0, int var1) {
      return var0 ^ var1;
   }
}
