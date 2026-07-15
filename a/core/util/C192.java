package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C192 implements C387 {
   private static int f1094;
   private transient int f1095;
   private static String[] f1096 = new String[15];

   public C192() {
      int var4 = 785734177;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 180187210:
            case 395973747:
               this.f1095 = 1025023712 ^ f1094;
               return;
            case 362252351:
            default:
               throw new IOException();
            case 805547812:
         }
      }
   }

   public static int getItemSlot(Item var0) {
      int var20 = 1837929237;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1818532011) {
         label147: {
            label163: {
               var20 = 1411845643;
               int var3 = 0;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1590136742) {
                  var20 = 1489008429;

                  while (true) {
                     byte var2 = (byte)(1489008420 ^ var20);
                     if (var3 >= var2) {
                        var20 = 63587263 ^ var20;
                        return (byte)(-1527395475 ^ var20);
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -972834454) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -972834454) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != (1120579371 ^ var20));

                        int var34 = 1816500007 ^ var20;
                        throw new IllegalAccessException("double");
                     }

                     var20 = 845168212 ^ var20;
                     ItemStack[] var10 = mc.thePlayer.inventory.mainInventory;
                     ItemStack var4 = var10[var3];
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1426213835) {
                        break label163;
                     }

                     var20 ^= 620391554;
                     if (var4 == null) {
                        label117:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20)) {
                              case 131000268:
                                 var20 ^= 1790359935;
                                 break label117;
                              case 786008976:
                                 break;
                              case 2104518907:
                                 break label117;
                              case 2145198066:
                              default:
                                 break label147;
                           }
                        }
                     } else {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1926311898) {
                           break;
                        }

                        var20 ^= 849879799;
                        Item var14 = var4.getItem();
                        if (var14 == var0) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -409978781) {
                              int var10000 = 1180649140 ^ var20;
                              return var3;
                           }
                           break label163;
                        }

                        label132:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20)) {
                              case 34902357:
                                 var20 ^= 1478400904;
                                 break label132;
                              case 98675655:
                              default:
                                 break label163;
                              case 741747286:
                                 break label132;
                              case 1375426187:
                           }
                        }
                     }

                     var3 += 619486341 ^ var20;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 660923425) {
                        break label163;
                     }

                     var20 = m951(var20, 235470190);

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20) != 52057937) {
                           throw null;
                        }

                        throw new IllegalAccessException();
                     } catch (IllegalAccessException var21) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var20)) {
                           case -773636943:
                              var20 = m951(var20, 1893182878);
                              break;
                           case 1461915473:
                              var20 = m951(var20, 1611639778);
                              break;
                           default:
                              throw new IOException("Error in hash");
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1465798722) {
                           break label147;
                        }

                        var20 = 304856357 ^ var20;
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1590136742) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (141519910 ^ var20)) {
                     int var26 = 2143040432 ^ var20;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1926311898 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (228345097 ^ var20)) {
                        var26 = 1076994612 ^ var20;
                        throw new IOException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -409978781) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (420001387 ^ var20)) {
                  int var29 = 527948397 ^ var20;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1426213835 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (689851071 ^ var20)) {
                     var29 = 1085586021 ^ var20;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1461915473 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (494819862 ^ var20)) {
                        var29 = 1555014522 ^ var20;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 660923425 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (177920009 ^ var20)) {
                           var29 = 1500678612 ^ var20;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -714469951 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (484458491 ^ var20)) {
                              var29 = 1384286150 ^ var20;
                              throw new IOException();
                           }
                        }
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1465798722) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != (374950298 ^ var20));

         int var28 = 262842673 ^ var20;
         throw new RuntimeException("double");
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1818532011) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 2098014274);

         throw new IllegalAccessException("double");
      }
   }

   public static int getBlockSlot(Block var0) {
      int var25 = 396423089;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -1123582584) {
         label161: {
            var25 = 888067689;
            int var3 = 0;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -1485393079) {
               var25 = 1530913521;

               label144:
               while (true) {
                  byte var2 = (byte)(1530913528 ^ var25);
                  if (var3 >= var2) {
                     var25 = m951(var25, 347879205);
                     return (byte)(-1334040021 ^ var25);
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -637593718) {
                     break label161;
                  }

                  var25 = 865014465 ^ var25;
                  ItemStack[] var10 = mc.thePlayer.inventory.mainInventory;
                  ItemStack var4 = var10[var3];
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1166508419) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1166508419) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != (239075080 ^ var25));

                     int var33 = 241091228 ^ var25;
                     throw new IOException("double");
                  }

                  var25 = 1592853313 ^ var25;
                  if (var4 != null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1307599991) {
                        break label161;
                     }

                     var25 ^= 244945924;
                     if (var4.getItem() instanceof ItemBlock != (953706357 ^ var25)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -960283735) {
                           break label161;
                        }

                        var25 ^= 1004077233;
                        Block var19 = ((ItemBlock)var4.getItem()).getBlock();
                        if (var19 == var0) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 403389984) {
                              int var10000 = 2025204485 ^ var25;
                              return var3;
                           }
                           break label161;
                        }

                        var25 ^= 1234370538;
                     } else {
                        var25 ^= 1917583195;
                     }
                  } else {
                     label133:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25)) {
                           case 153088491:
                              var25 ^= 2094164831;
                           case 270527972:
                              break label133;
                           case 858314526:
                           default:
                              break label144;
                           case 1898553547:
                        }
                     }
                  }

                  var3 += 1251186735 ^ var25;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1419559282) {
                     break label161;
                  }

                  var25 = m951(var25, 404600885);

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25) != 267586746) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var26) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var25)) {
                        case -1804533542:
                           var25 = m951(var25, 1219328372);
                           break;
                        case 347051129:
                           var25 = m951(var25, 951495648);
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -786773128) {
                        break;
                     }

                     var25 = m951(var25, 1092402078);
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1485393079) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1755057878 ^ var25)) {
                  int var31 = 200305644 ^ var25;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -786773128 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1381055265 ^ var25)) {
                     var31 = 984720637 ^ var25;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1804533542) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (731660295 ^ var25)) {
               int var34 = 1787571142 ^ var25;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 403389984 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (818259204 ^ var25)) {
                  var34 = 13710763 ^ var25;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -1307599991 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (526885465 ^ var25)) {
                     var34 = 375437993 ^ var25;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -960283735 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (86877720 ^ var25)) {
                        var34 = 1244109059 ^ var25;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 2082385570 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1473280714 ^ var25)) {
                           var34 = 739499435 ^ var25;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -637593718 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (2124983155 ^ var25)) {
                              var34 = 221220064 ^ var25;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 347051129 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1889021456 ^ var25)) {
                                 var34 = 854472796 ^ var25;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 1419559282 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1834044750 ^ var25)
                                    )
                                  {
                                    var34 = 572067896 ^ var25;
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
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -574986741) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1053489504
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -1123582584
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1289078955
         );

         throw new IOException("double");
      }
   }

   public static Item getHeldItem() {
      int var12 = 1040630415;
      if (mc.thePlayer != null) {
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -264891271) {
            var12 = 1377098263;
            if (mc.thePlayer.getCurrentEquippedItem() != null) {
               return mc.thePlayer.getCurrentEquippedItem().getItem();
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1868115782) {
               return null;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 53608498) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (323873748 ^ var12)) {
               int var10000 = 2072422711 ^ var12;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1868115782 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1951653297 ^ var12)) {
                  var10000 = 1142099709 ^ var12;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1387695395 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1308606532 ^ var12)) {
                     var10000 = 712766903 ^ var12;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -264891271 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1069545031 ^ var12)) {
                        var10000 = 1612244412 ^ var12;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      } else {
         m951(var12, 1414533931);
         return null;
      }
   }

   public static boolean isHoldingSword() {
      return getHeldItem() instanceof ItemSword;
   }

   public static void click(int var0, int var1, boolean var2) {
      int var18;
      var18 = 1829629953;
      label98:
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 1752137739) {
         var18 = 1878599830;
         PlayerControllerMP var9 = mc.playerController;
         int var13 = mc.thePlayer.inventoryContainer.windowId;
         byte var14;
         if (var2) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 2143896755) {
               break label98;
            }

            var18 = 1819861570;
            var14 = 1;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1673990675) {
               break label98;
            }

            var18 = m951(var18, 1023003044);

            try {
               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var18) != 200938892) {
                  throw null;
               }

               throw new IllegalAccessException();
            } catch (IllegalAccessException var19) {
               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var18)) {
                  case -2079760590:
                     var18 = m951(var18, 1018993840);
                     break;
                  case 173805873:
                     var18 = 1299592560 ^ var18;
                     break;
                  default:
                     throw new IOException("Error in hash");
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1642969779) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1642969779) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != (1009303214 ^ var18));

                  int var10000 = 1637667007 ^ var18;
                  throw new IllegalAccessException("double");
               }
            }

            label94:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var18)) {
                  case 28835595:
                     var18 ^= 2024965742;
                     break label94;
                  case 526950714:
                  default:
                     break label98;
                  case 1161946957:
                     break;
                  case 1980330668:
                     break label94;
               }
            }
         } else {
            var18 = 1574500325;
            var14 = 0;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -288899286) {
               break label98;
            }

            var18 = 344928568;
         }

         EntityPlayerSP var15 = mc.thePlayer;
         var9.windowClick(var13, var0, var1, var14, var15);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1535538752) {
            int var21 = 807540695 ^ var18;
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 173805873) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (730886027 ^ var18)) {
            int var22 = 1436949237 ^ var18;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 1752137739 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1024292393 ^ var18)) {
               var22 = 1480090812 ^ var18;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -2079760590 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (299672092 ^ var18)) {
                  var22 = 481772360 ^ var18;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 2143896755 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1598301407 ^ var18)) {
                     var22 = 1555617444 ^ var18;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 627652473 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1549295173 ^ var18)) {
                        var22 = 1725557596 ^ var18;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -288899286 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (687564932 ^ var18)) {
                           var22 = 2064362923 ^ var18;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -1535538752 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1272963735 ^ var18)) {
                              var22 = 2040775260 ^ var18;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 1673990675 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (174532690 ^ var18)) {
                                 var22 = 430388053 ^ var18;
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
   }

   public static void drop(int var0) {
      int var12 = 1374892421;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1885762518) {
         var12 = 2063724061;
         PlayerControllerMP var7 = mc.playerController;
         byte var2 = 0;
         byte var4 = 1;
         byte var5 = 4;
         EntityPlayerSP var9 = mc.thePlayer;
         var7.windowClick(var2, var0, var4, var5, var9);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -670076693) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -670076693) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1117983352);

            throw new IllegalAccessException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1885762518) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1538773883
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 814418722
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 835092688
         );

         throw new IOException();
      }
   }

   public static void swap(int var0, int var1) {
      int var16 = 39074225;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 312593800) {
         var16 = 2081942875;
         PlayerControllerMP var8 = mc.playerController;
         int var12 = mc.thePlayer.inventoryContainer.windowId;
         byte var6 = 2;
         EntityPlayerSP var13 = mc.thePlayer;
         var8.windowClick(var12, var0, var1, var6, var13);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -524326181) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -524326181) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 2104609745);

            throw new IOException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 312593800) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1775595711
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -404837999
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1802660455
         );

         throw new IOException();
      }
   }

   public static void robustSwap(int var0, int var1) {
      int var71;
      label351: {
         label352: {
            label323: {
               label322: {
                  label321: {
                     label320: {
                        label319: {
                           var71 = 357407569;
                           label318:
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == -1435706744) {
                              var71 = 2059096803;
                              int var8 = mc.thePlayer.inventoryContainer.windowId;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != -707094757) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != -707094757) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != 426810083);

                                 throw new IOException("double");
                              }

                              var71 = 1049408182;
                              int var9 = -1;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != -194669135) {
                                 break label319;
                              }

                              var71 = 1810945679;
                              int var10 = -1;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != 1602663547) {
                                 break label320;
                              }

                              label315: {
                                 var71 = 452419905;
                                 byte var3 = 36;
                                 if (var1 >= var3) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != -675608056) {
                                       break label322;
                                    }

                                    var71 = 1850580258;
                                    byte var39 = 44;
                                    if (var1 <= var39) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != 1919740179) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != 1919740179) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != 2050406089);

                                          throw new IOException("double");
                                       }

                                       var71 = 1965119479;
                                       byte var48 = 36;
                                       var9 = var1 - var48;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != -1458913349) {
                                          break label318;
                                       }

                                       var71 = 33272059;
                                       var10 = var0;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != 266176472) {
                                          break label321;
                                       }

                                       var71 = 1765084982;

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var71) != 198616141) {
                                             throw null;
                                          }

                                          throw new IllegalAccessException();
                                       } catch (IllegalAccessException var69) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var71)) {
                                             case 498503234:
                                                var71 = m951(var71, 1902386964);
                                                break;
                                             case 1235777971:
                                                var71 = 852676316;
                                                break;
                                             default:
                                                throw new IllegalAccessException("Error in hash");
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != -1768524063) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != -1768524063) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != (1473230436 ^ var71));

                                             int var10000 = 457024583 ^ var71;
                                             throw new RuntimeException("double");
                                          }
                                       }

                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var71)) {
                                             case 41435672:
                                                var71 ^= 1322868934;
                                                break label315;
                                             case 1500581289:
                                             default:
                                                break label319;
                                             case 1601780266:
                                                break label315;
                                             case 2059937316:
                                          }
                                       }
                                    }

                                    var71 = 1305469727;
                                 } else {
                                    var71 = 1305469727;
                                 }

                                 byte var40 = (byte)(1305469755 ^ var71);
                                 if (var0 >= var40) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != 1853823226) {
                                       break label320;
                                    }

                                    var71 ^= 1777422042;
                                    byte var41 = (byte)(608087529 ^ var71);
                                    if (var0 <= var41) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != 569732649) {
                                          break label351;
                                       }

                                       var71 ^= 755179467;
                                       byte var42 = (byte)(155038250 ^ var71);
                                       var9 = var0 - var42;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != 1240305776) {
                                          break label351;
                                       }

                                       var71 = 1645403702 ^ var71;
                                       var10 = var1;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != 1501258179) {
                                          break label352;
                                       }

                                       var71 = 388284962 ^ var71;
                                    } else {
                                       label293:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var71)) {
                                             case 104420499:
                                                var71 ^= 1479869407;
                                                break label293;
                                             case 643422626:
                                                break;
                                             case 1751582803:
                                             default:
                                                break label323;
                                             case 2074227159:
                                                break label293;
                                          }
                                       }
                                    }
                                 } else {
                                    label301:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var71)) {
                                          case 113411523:
                                             var71 ^= 834948357;
                                             break label301;
                                          case 646965206:
                                          default:
                                             break label321;
                                          case 787539073:
                                             break;
                                          case 1353088317:
                                             break label301;
                                       }
                                    }
                                 }
                              }

                              byte var43 = (byte)(-2081140251 ^ var71);
                              if (var9 != var43) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == -530747181) {
                                    var71 = 985629819 ^ var71;
                                    PlayerControllerMP var34 = mc.playerController;
                                    byte var57 = (byte)(1186212451 ^ var71);
                                    EntityPlayerSP var64 = mc.thePlayer;
                                    var34.windowClick(var8, var10, var9, var57, var64);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != 899765002) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != 899765002) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != (1878285038 ^ var71));

                                       int var86 = 967546112 ^ var71;
                                       throw new RuntimeException("double");
                                    }

                                    label257:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var71)) {
                                          case 150820015:
                                             var71 ^= 1991089973;
                                          case 762366082:
                                             break label257;
                                          case 1641752712:
                                          default:
                                             break label352;
                                          case 1646341921:
                                       }
                                    }

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var71) != 221380427) {
                                          throw null;
                                       }

                                       throw new RuntimeException();
                                    } catch (RuntimeException var68) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var71)) {
                                          case -2134005087:
                                             var71 = 540706267 ^ var71;
                                             break;
                                          case 1276362411:
                                             var71 = 2040612698 ^ var71;
                                             break;
                                          default:
                                             throw new IllegalAccessException("Error in hash");
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == -2129034120) {
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var71)) {
                                             case 256130614:
                                                int var85 = 1630322717 ^ var71;
                                                return;
                                             case 1176764407:
                                                break;
                                             case 1387261428:
                                             default:
                                                break label351;
                                             case 1725136373:
                                                return;
                                          }
                                       }
                                    }
                                    break label321;
                                 }
                              } else {
                                 label277:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var71)) {
                                       case 5692761:
                                          var71 ^= 1495779679;
                                       case 943889887:
                                          break label277;
                                       case 1321767844:
                                          break;
                                       case 2037043212:
                                       default:
                                          break label320;
                                    }
                                 }

                                 PlayerControllerMP var25 = mc.playerController;
                                 byte var5 = (byte)(623667013 ^ var71);
                                 byte var6 = (byte)(623667013 ^ var71);
                                 EntityPlayerSP var58 = mc.thePlayer;
                                 var25.windowClick(var8, var0, var5, var6, var58);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == 694368809) {
                                    var71 = 1283036516 ^ var71;
                                    PlayerControllerMP var28 = mc.playerController;
                                    byte var52 = (byte)(1767240225 ^ var71);
                                    byte var55 = (byte)(1767240225 ^ var71);
                                    EntityPlayerSP var60 = mc.thePlayer;
                                    var28.windowClick(var8, var1, var52, var55, var60);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == 1253019915) {
                                       var71 = 267995940 ^ var71;
                                       PlayerControllerMP var31 = mc.playerController;
                                       byte var53 = (byte)(1722595589 ^ var71);
                                       byte var56 = (byte)(1722595589 ^ var71);
                                       EntityPlayerSP var62 = mc.thePlayer;
                                       var31.windowClick(var8, var0, var53, var56, var62);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == 895862827) {
                                          int var90 = 396577175 ^ var71;
                                          return;
                                       }
                                       break label323;
                                    }
                                    break label322;
                                 }
                              }
                              break label319;
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != -1458913349) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == (1457513402 ^ var71)) {
                                 int var76 = 1756189668 ^ var71;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == -1435706744
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == (1260912007 ^ var71)) {
                                    var76 = 1187031688 ^ var71;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != -194669135) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == (381553185 ^ var71)) {
                              int var94 = 523431848 ^ var71;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == -530747181 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == (486894811 ^ var71)) {
                                 var94 = 1030612424 ^ var71;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == 694368809 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == (1403875266 ^ var71)) {
                                    var94 = 1231157865 ^ var71;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != 1235777971) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == (18920487 ^ var71)) {
                           int var91 = 1306320910 ^ var71;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == 1853823226 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == (1610414633 ^ var71)) {
                              var91 = 1423870322 ^ var71;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == 1602663547 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == (1157636227 ^ var71)) {
                                 var91 = 1358475843 ^ var71;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != -2129034120) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == (1276682296 ^ var71)) {
                        int var79 = 32253089 ^ var71;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == 266176472 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == (1629689608 ^ var71)) {
                           var79 = 118050930 ^ var71;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == 1276362411 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == (1512475892 ^ var71)) {
                              var79 = 680381362 ^ var71;
                              throw new RuntimeException();
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != 1253019915) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == (489407741 ^ var71)) {
                     int var87 = 74466714 ^ var71;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == -675608056 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == (1723715430 ^ var71)) {
                        var87 = 1371960954 ^ var71;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != 895862827) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != (1219642381 ^ var71));

            int var89 = 621175488 ^ var71;
            throw new IOException("double");
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != 1501258179) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != (2004827969 ^ var71));

         int var78 = 1136513210 ^ var71;
         throw new RuntimeException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) != 569732649) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == (1447300832 ^ var71)) {
            int var82 = 382528853 ^ var71;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == 1240305776 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == (683875888 ^ var71)) {
               var82 = 1260886058 ^ var71;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == -2134005087 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var71) == (536394382 ^ var71)) {
                  var82 = 1265341706 ^ var71;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   public static float getSwordStrength(ItemStack var0) {
      int var34;
      label66: {
         var34 = 32576495;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 260611960) {
            var34 = 1132058865;
            if (!(var0.getItem() instanceof ItemSword)) {
               return 0.0F;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 466536330) {
               break label66;
            }

            var34 = 216987281;
            ItemSword var3 = (ItemSword)var0.getItem();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1735898248) {
               break label66;
            }

            var34 = 453412653;
            int var12 = Enchantment.sharpness.effectId;
            float var14 = EnchantmentHelper.getEnchantmentLevel(var12, var0);
            float var4 = var14 * 1.25F;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -667666072) {
               var34 = 1670558752;
               int var17 = Enchantment.fireAspect.effectId;
               float var19 = EnchantmentHelper.getEnchantmentLevel(var17, var0);
               float var5 = var19 * 1.5F;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 479568131) {
                  float var22 = var3.getDamageVsEntity();
                  float var23 = var22 + var4;
                  return var23 + var5;
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1277695374) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 279941701
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 479568131
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1395847296
               );

               throw new RuntimeException("double");
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1668344472) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (231555055 ^ var34)) {
               int var10000 = 1532052475 ^ var34;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 260611960 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (783744651 ^ var34)) {
                  var10000 = 871097998 ^ var34;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -667666072 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (256449304 ^ var34)) {
                     var10000 = 493078755 ^ var34;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 466536330) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1986883040 ^ var34)) {
            int var38 = 939555168 ^ var34;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1735898248 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1247154934 ^ var34)) {
               var38 = 554158235 ^ var34;
               throw new RuntimeException("double");
            }
         }
      }
   }

   static {
      f1096[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
      f1096[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
      f1096[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
      f1096[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
      f1096[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
      f1096[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
      f1096[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
      f1096[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
      f1096[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
      f1096[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
      f1096[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
      f1096[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
      f1096[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
      f1096[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
      f1096[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
      int var3 = new Random(-7728581259004535403L).nextInt();
      f1094 = -864959247 ^ var3;
   }

   public static String gkjhgyjonm(byte[] var0, byte[] var1, int var2) {
      byte[] var7 = Integer.toString(var2).getBytes();
      int var8 = 0;

      while (true) {
         int var16 = var0.length;
         if (var8 >= var16) {
            Charset var30 = StandardCharsets.UTF_16;
            return new String(var0, var30);
         }

         byte var19 = var0[var8];
         int var34 = var7.length;
         int var31 = var8 % var34;
         byte var27 = var7[var31];
         byte var21 = (byte)(var19 ^ var27);
         var0[var8] = var21;
         byte var22 = var0[var8];
         int var36 = var1.length;
         int var33 = var8 % var36;
         byte var29 = var1[var33];
         byte var24 = (byte)(var22 ^ var29);
         var0[var8] = var24;
         var8++;
      }
   }

   private static byte[] m950() {
      return new byte[]{
         19,
         32,
         77,
         127,
         65,
         110,
         11,
         77,
         41,
         10,
         112,
         105,
         7,
         120,
         68,
         15,
         101,
         40,
         34,
         108,
         116,
         69,
         119,
         19,
         51,
         87,
         24,
         99,
         15,
         53,
         100,
         90,
         9,
         40,
         27,
         64,
         21,
         115,
         33,
         19,
         70,
         101,
         14,
         40,
         80,
         122,
         97,
         80,
         94,
         51,
         77,
         19,
         111,
         85,
         74,
         34,
         115,
         56,
         24,
         62,
         32,
         70,
         95,
         67,
         36,
         59,
         55,
         87,
         56,
         27,
         2,
         79,
         107,
         39,
         79,
         118,
         78,
         65,
         37,
         12,
         119,
         14,
         89,
         82,
         17,
         54,
         25,
         117,
         48,
         25,
         109,
         35,
         81,
         103,
         35,
         1,
         106,
         24,
         19,
         30,
         17,
         23,
         44,
         113,
         21,
         4,
         16,
         34,
         107,
         42,
         114,
         120,
         8,
         19,
         57,
         65
      };
   }

   private static int m951(int var0, int var1) {
      return var1 ^ var0;
   }
}
