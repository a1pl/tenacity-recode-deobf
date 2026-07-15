package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Map;
import java.util.Random;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAnvil;
import net.minecraft.block.BlockBeacon;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockDispenser;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockEnchantmentTable;
import net.minecraft.block.BlockFurnace;
import net.minecraft.block.BlockHopper;
import net.minecraft.block.BlockWorkbench;
import net.minecraft.client.Minecraft;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemEnchantedBook;
import net.minecraft.item.ItemEnderPearl;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C87 {
   private static final Minecraft f490;
   private static final ArrayList<Integer> f491;
   private static int f492;
   private transient int f493;
   private static byte[] f494 = m350();
   private static String[] f495 = new String[15];

   public C87() {
      int var4 = 1735312814;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 140965999:
            case 1944429322:
               var4 = 2040478192;
               this.f493 = 1432585020 ^ f492;

               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
                     case 116370403:
                        break;
                     case 195361246:
                     case 771458573:
                        return;
                     case 758873994:
                     default:
                        throw new IllegalAccessException();
                  }
               }
            case 333981799:
            default:
               throw new IllegalAccessException();
            case 1178218632:
         }
      }
   }

   public static boolean isNotSpecialItem(ItemStack var0) {
      int var38;
      label316: {
         label346: {
            label314: {
               label313: {
                  label329: {
                     var38 = 909810753;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1311448567) {
                        var38 = 1982825112;
                        if (var0 == null) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1317268285) {
                              return false;
                           }
                           break label346;
                        }

                        var38 = 1044797261;
                        Item var3 = var0.getItem();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -231556503) {
                           break label329;
                        }

                        var38 = 90038305;
                        if (!(var3 instanceof ItemBlock)) {
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                 case 84412227:
                                    var38 = 466326082;
                                 case 2079412936:
                                    if (var3 instanceof ItemPotion != (466326082 ^ var38)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -564358640) {
                                          break label316;
                                       }

                                       var38 = 1081691905 ^ var38;
                                       ItemPotion var24 = (ItemPotion)var3;
                                       Stream var26 = var24.getEffects(var0).stream();
                                       Function var32 = PotionEffect::getPotionID;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -577312230) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -577312230) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != (1187461143 ^ var38));

                                          int var66 = 1476639398 ^ var38;
                                          throw new RuntimeException("double");
                                       }

                                       var38 = 897573615 ^ var38;
                                       Stream var27 = var26.map(var32);
                                       ArrayList var33 = f491;
                                       Predicate var34 = var33::contains;
                                       boolean var28 = var27.noneMatch(var34);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1986657635) {
                                          int var65 = 60705166 ^ var38;
                                          return var28;
                                       }
                                       break label313;
                                    }

                                    var38 = m356(var38, 335936801);
                                    if (var3 instanceof ItemEnderPearl != (265187171 ^ var38)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 2121497368) {
                                          var38 = 1812799001 ^ var38;
                                          return (boolean)((byte)(1673752954 ^ var38));
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 2121497368) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (118846931 ^ var38)) {
                                             int var61 = 401264184 ^ var38;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 224338947
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (600892506 ^ var38)) {
                                                var61 = 1440533443 ^ var38;
                                                throw new RuntimeException("double");
                                             }
                                          }
                                       }
                                    }

                                    var38 = 1677301689 ^ var38;
                                    if (var3 instanceof ItemFood != (1815607514 ^ var38)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1639958227) {
                                          break label346;
                                       }

                                       var38 = 1807514563 ^ var38;
                                       Item var2 = Items.spider_eye;
                                       if (var3 != var2) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1012668616) {
                                             var38 = 1982606942 ^ var38;
                                             return (boolean)((byte)(1906814279 ^ var38));
                                          }
                                          break label314;
                                       }

                                       var38 = 1364353421 ^ var38;
                                    } else {
                                       var38 = 988682830 ^ var38;
                                    }

                                    Item var30 = Items.nether_star;
                                    if (var3 == var30) {
                                       var38 = m356(var38, 406776777);
                                       byte var76 = (byte)(1323764061 ^ var38);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 2000177898) {
                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 2000177898) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (412246896 ^ var38)) {
                                                int var59 = 60296391 ^ var38;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1788588307
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (159011131 ^ var38)) {
                                                   var59 = 1117348492 ^ var38;
                                                   throw new IllegalAccessException("double");
                                                }
                                             }
                                          }
                                       }

                                       int var58 = 793570781 ^ var38;
                                       return (boolean)var76;
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1227942750) {
                                       var38 = 1833707141 ^ var38;
                                       byte var29 = (byte)(999670800 ^ var38);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -592568183) {
                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1753338936) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (306817679 ^ var38)) {
                                                int var56 = 1156592699 ^ var38;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -592568183
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1106076163 ^ var38)) {
                                                   var56 = 1057397050 ^ var38;
                                                   throw new IOException("double");
                                                }
                                             }
                                          }
                                       }

                                       label277:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                             case 57806965:
                                                var38 ^= 1230224766;
                                             case 694491515:
                                                break label277;
                                             case 724177028:
                                             default:
                                                break label314;
                                             case 2026783884:
                                          }
                                       }

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38) != 241236353) {
                                             throw null;
                                          }

                                          throw new RuntimeException();
                                       } catch (RuntimeException var40) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var38)) {
                                             case -1774990469:
                                                var38 = 1510671859 ^ var38;
                                                break;
                                             case -1753338936:
                                                var38 = 975354341 ^ var38;
                                                break;
                                             default:
                                                throw new IOException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1181476065) {
                                          m356(var38, 1231460380);
                                          return (boolean)var29;
                                       }
                                       break label316;
                                    }
                                    break label329;
                                 case 1494630300:
                                    break;
                                 case 1907852857:
                                 default:
                                    break label313;
                              }
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 720306440) {
                           var38 = 1320142760;
                           if (isContainerBlock((ItemBlock)var3)) {
                              var38 = 322882874;
                              boolean var75 = false;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1711904304) {
                                 return var75;
                              }
                              break label316;
                           }

                           label296:
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1971207490) {
                              var38 = 103336204;
                              boolean var12 = true;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 826689632) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 826689632) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1604903);

                                 throw new RuntimeException("double");
                              }

                              label309:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                    case 96877139:
                                       var38 = 841445050;
                                       break label309;
                                    case 713142042:
                                    default:
                                       break label296;
                                    case 1784993835:
                                       break;
                                    case 1806795384:
                                       break label309;
                                 }
                              }

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38) != 19682479) {
                                    throw null;
                                 }

                                 throw new RuntimeException();
                              } catch (RuntimeException var39) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var38)) {
                                    case -2049802096:
                                       var38 = 1431689954 ^ var38;
                                       break;
                                    case -1858374191:
                                       var38 = m356(var38, 2009654346);
                                       break;
                                    default:
                                       throw new IOException("Error in hash");
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 796678018) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 796678018) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != (127835964 ^ var38));

                                    int var54 = 1133958266 ^ var38;
                                    throw new IllegalAccessException("double");
                                 }

                                 int var53 = 1166920289 ^ var38;
                                 return var12;
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1971207490) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (43003761 ^ var38)) {
                           int var10000 = 814977183 ^ var38;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1311448567 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1185424890 ^ var38)) {
                              var10000 = 1034411116 ^ var38;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1774990469 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (755224791 ^ var38)) {
                                 var10000 = 996442912 ^ var38;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 720306440 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (513332961 ^ var38)) {
                                    var10000 = 2095188401 ^ var38;
                                    throw new IOException();
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1227942750) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1401812317 ^ var38)) {
                        int var70 = 2009015522 ^ var38;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -231556503 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (199084742 ^ var38)) {
                           var70 = 241270874 ^ var38;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1986657635) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (946299807 ^ var38)) {
                     int var63 = 25581080 ^ var38;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1925354949 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1819757997 ^ var38)) {
                        var63 = 659197579 ^ var38;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1012668616) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != (421009466 ^ var38));

            int var55 = 1063602901 ^ var38;
            throw new RuntimeException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1317268285) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (77078124 ^ var38)) {
               int var72 = 1015338278 ^ var38;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1639958227 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1354913492 ^ var38)) {
                  var72 = 209176387 ^ var38;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1858374191 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1512422347 ^ var38)) {
                     var72 = 1376064235 ^ var38;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1181476065) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1965194088 ^ var38)) {
            int var67 = 1941589773 ^ var38;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1711904304 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1510709860 ^ var38)) {
               var67 = 1992030032 ^ var38;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -564358640 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1228830945 ^ var38)) {
                  var67 = 1613579010 ^ var38;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   public static boolean isBlock(ItemStack var0) {
      int var17;
      label98: {
         label97: {
            var17 = 1139545597;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 526430186) {
               var17 = 1103329494;
               if (var0 == null) {
                  var17 = 114278943;
                  return (boolean)((byte)(114278943 ^ var17));
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 236701362) {
                  break label97;
               }

               var17 = 1319874401;
               int var5 = var0.stackSize;
               byte var2 = 1;
               if (var5 < var2) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1969060618) {
                     var17 = 114278943;
                     return (boolean)((byte)(114278943 ^ var17));
                  }
                  break label97;
               }

               label93:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                     case 141356384:
                        var17 = 139381538;
                        break label93;
                     case 995024249:
                        break;
                     case 1445686195:
                        break label93;
                     case 1958953763:
                     default:
                        break label98;
                  }
               }

               Item var3 = var0.getItem();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1115052304) {
                  var17 ^= 1089161269;
                  if (var3 instanceof ItemBlock != (1218806551 ^ var17)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1160517818) {
                        int var22 = 1416550838 ^ var17;
                        return isContainerBlock((ItemBlock)var3);
                     }
                     break label98;
                  }

                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                        case 213968217:
                           var17 ^= 2102432145;
                           return (boolean)((byte)(905253510 ^ var17));
                        case 539196953:
                           return (boolean)((byte)(905253510 ^ var17));
                        case 1785792009:
                           break;
                        case 1927172220:
                        default:
                           break label97;
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1115052304) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (320238890 ^ var17)) {
                  int var10000 = 310567189 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 526430186 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (717264591 ^ var17)) {
                     var10000 = 1611199377 ^ var17;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1969060618) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (441961080 ^ var17)) {
               int var23 = 2012859144 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1347906511 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (322914074 ^ var17)) {
                  var23 = 1908471519 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -430254840 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (684076834 ^ var17)) {
                     var23 = 2031869251 ^ var17;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 236701362 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (63965414 ^ var17)) {
                        var23 = 939259997 ^ var17;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 914231544) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1910919361 ^ var17)) {
            int var20 = 1253824169 ^ var17;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1160517818 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (186532743 ^ var17)) {
               var20 = 643075829 ^ var17;
               throw new RuntimeException("double");
            }
         }
      }
   }

   public static boolean isContainerBlock(ItemBlock var0) {
      int var6 = 900290997;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1387606615) {
         return C117.isBlockValid(var0.getBlock());
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1387606615) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 968127496
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -504217134
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1397576327
         );

         throw new RuntimeException();
      }
   }

   private static boolean m348(Block var0) {
      int var22 = 2028893434;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -948721709) {
         label239: {
            label271: {
               label272: {
                  label273: {
                     label235: {
                        var22 = 1167205858;
                        if (!(var0 instanceof BlockChest)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 747712274) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 747712274) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1939578481);

                              throw new IOException("double");
                           }

                           var22 = 1784860095;
                           if (!(var0 instanceof BlockWorkbench)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1393978875) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1393978875) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1737945962);

                                 throw new RuntimeException("double");
                              }

                              var22 = 1595362743;
                              if (!(var0 instanceof BlockEnchantmentTable)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -121999942) {
                                    break label273;
                                 }

                                 var22 = 1653341599;
                                 if (!(var0 instanceof BlockFurnace)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 341830907) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 341830907) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 177049655);

                                       throw new RuntimeException("double");
                                    }

                                    var22 = 200419670;
                                    if (!(var0 instanceof BlockAnvil)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1603357360) {
                                          break label239;
                                       }

                                       var22 = 1560174772;
                                       if (!(var0 instanceof BlockBeacon)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -403503710) {
                                             break label272;
                                          }

                                          var22 = 1712149458;
                                          if (!(var0 instanceof BlockDoor)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 812293779) {
                                                break label239;
                                             }

                                             var22 = 253825189;
                                             if (!(var0 instanceof BlockDispenser)) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 2030601512) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 2030601512) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 653585123);

                                                   throw new RuntimeException("double");
                                                }

                                                var22 = 1873842092;
                                                if (!(var0 instanceof BlockHopper)) {
                                                   var22 = m356(var22, 1625640810);
                                                   byte var19 = (byte)(257278150 ^ var22);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 2058225200) {
                                                      int var10000 = 1309994977 ^ var22;
                                                      return (boolean)var19;
                                                   }
                                                   break label271;
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 2105834851) {
                                                   break label271;
                                                }

                                                var22 = 255480738;
                                             } else {
                                                var22 = m356(var22, 1786631);
                                             }
                                          } else {
                                             var22 = m356(var22, 1765212272);
                                          }
                                       } else {
                                          var22 = 255480738;
                                       }
                                    } else {
                                       label199:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                                             case 119880676:
                                                var22 = 255480738;
                                                break label199;
                                             case 1293906869:
                                                break;
                                             case 1399321295:
                                             default:
                                                break label271;
                                             case 2046467339:
                                                break label199;
                                          }
                                       }
                                    }
                                 } else {
                                    label227:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                                          case 250567151:
                                             var22 = 255480738;
                                             break label227;
                                          case 279548855:
                                          default:
                                             break label235;
                                          case 1491605797:
                                             break;
                                          case 1679461538:
                                             break label227;
                                       }
                                    }
                                 }
                              } else {
                                 label221:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                                       case 138246533:
                                          var22 = 255480738;
                                          break label221;
                                       case 594116641:
                                       default:
                                          break label272;
                                       case 977831283:
                                          break label221;
                                       case 1187061797:
                                    }
                                 }
                              }
                           } else {
                              label215:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                                    case 12161549:
                                    default:
                                       break label273;
                                    case 236913856:
                                       var22 = 255480738;
                                       break label215;
                                    case 429531963:
                                       break;
                                    case 1915969988:
                                       break label215;
                                 }
                              }
                           }
                        } else {
                           var22 = 255480738;
                        }

                        byte var40 = (byte)(255480739 ^ var22);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 2043845904) {
                           var22 = m356(var22, 1378382853);

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22) != 72577473) {
                                 throw null;
                              }

                              throw new IOException();
                           } catch (IOException var23) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var22)) {
                                 case -923501048:
                                    var22 = 738273880 ^ var22;
                                    break;
                                 case -393134790:
                                    var22 = 1745715774 ^ var22;
                                    break;
                                 default:
                                    throw new RuntimeException("Error in hash");
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1459802935) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1459802935) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (320776700 ^ var22));

                                 int var39 = 1637978647 ^ var22;
                                 throw new IOException("double");
                              }

                              int var38 = 1952352958 ^ var22;
                              return (boolean)var40;
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 2043845904) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (1190723613 ^ var22));

                     int var37 = 338887020 ^ var22;
                     throw new RuntimeException("double");
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -121999942) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (1849753189 ^ var22));

                  int var36 = 1771944044 ^ var22;
                  throw new IOException("double");
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -403503710) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (899951774 ^ var22));

               int var35 = 1165684087 ^ var22;
               throw new RuntimeException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 2058225200) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1834907225 ^ var22)) {
                  int var31 = 989105317 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 2105834851 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (215851487 ^ var22)) {
                     var31 = 1356534645 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -923501048 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (2021995154 ^ var22)) {
                        var31 = 1980242628 ^ var22;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 168393018 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1016760304 ^ var22)) {
                           var31 = 1016484560 ^ var22;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1603357360) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1967080365 ^ var22)) {
               int var29 = 1496906107 ^ var22;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 812293779 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1175210984 ^ var22)) {
                  var29 = 1024058822 ^ var22;
                  throw new IllegalAccessException("double");
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -948721709) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 878021160);

         throw new IllegalAccessException("double");
      }
   }

   private static boolean m349(Block var0) {
      int var14;
      label122: {
         var14 = 1750037588;
         label112:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1115398819) {
            var14 = 1136253693;
            if (var0.getMaterial().blocksMovement()) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 500094954) {
                  break label112;
               }

               var14 = 1078881257;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 41115466) {
                  break label122;
               }

               var14 = 1458982046;
               if (var0.getMaterial().isOpaque()) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1213045518) {
                     break label112;
                  }

                  var14 = 1725702466;
                  Block var2 = Blocks.air;
                  if (var0 != var2) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 920717843) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 920717843) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1260428836);

                        throw new IllegalAccessException("double");
                     }

                     var14 = 1925084432;
                     byte var9 = 1;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1779193725) {
                        break label122;
                     }

                     var14 = m356(var14, 1130380037);

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14) != 10389142) {
                           throw null;
                        }

                        throw new IOException();
                     } catch (IOException var13) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var14)) {
                           case -1896714071:
                              var14 = 1254733171 ^ var14;
                              break;
                           case 110154483:
                              var14 = m356(var14, 465953080);
                              break;
                           default:
                              throw new IOException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -658515149) {
                        int var10000 = 1563602226 ^ var14;
                        return (boolean)var9;
                     }
                     break label112;
                  }

                  var14 = m356(var14, 857470512);
               } else {
                  var14 = m356(var14, 53582828);
               }
            } else {
               var14 = 1439160178;
            }

            byte var26 = (byte)(1439160178 ^ var14);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1371620462) {
               int var25 = 1944224038 ^ var14;
               return (boolean)var26;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1213045518) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (190529251 ^ var14)) {
               int var19 = 254928621 ^ var14;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1371620462 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (195543093 ^ var14)) {
                  var19 = 1836703923 ^ var14;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 110154483 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (14560063 ^ var14)) {
                     var19 = 1443603937 ^ var14;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 500094954 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (339257339 ^ var14)) {
                        var19 = 1349573510 ^ var14;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1115398819 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1169774413 ^ var14)) {
                           var19 = 1415831811 ^ var14;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -658515149 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (475371772 ^ var14)) {
                              var19 = 2131995778 ^ var14;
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
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 41115466) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1415307904 ^ var14)) {
            int var17 = 621963850 ^ var14;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1779193725 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1291773478 ^ var14)) {
               var17 = 947230511 ^ var14;
               throw new IOException("double");
            }
         }
      }
   }

   public static boolean hasRawUnbreakingEnchant() {
      int var64 = 376295068;
      ItemStack var4 = f490.thePlayer.getHeldItem();
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == -1284606752) {
         label258: {
            label257: {
               label256: {
                  label255: {
                     label277: {
                        var64 = 1205761258;
                        if (var4 == null) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == 1056155474) {
                              return false;
                           }
                        } else {
                           label274: {
                              var64 = 810624682;
                              if (var4.hasTagCompound()) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != -2104937135) {
                                    break label277;
                                 }

                                 var64 = 1509752732;
                                 NBTTagCompound var5 = var4.getTagCompound();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != -806880030) {
                                    break label255;
                                 }

                                 var64 = 1229916793;
                                 String var1 = upbjucfbdp(m352(), var64);
                                 if (!var5.hasKey(var1)) {
                                    var64 = m356(var64, 338117005);
                                 } else {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 1249399754) {
                                       break label257;
                                    }

                                    var64 = 1675893389;
                                    String var54 = upbjucfbdp(m355(), var64);
                                    NBTTagCompound var6 = var5.getCompoundTag(var54);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 522245227) {
                                       break label257;
                                    }

                                    var64 = 1310139060;
                                    String var55 = upbjucfbdp(m353(), var64);
                                    if (var6.hasKey(var55)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 1891177890) {
                                          break label258;
                                       }

                                       var64 = 1421246609;
                                       String var56 = upbjucfbdp(m351(), var64);
                                       long var7 = var6.getLong(var56);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != -1514929014) {
                                          break label274;
                                       }

                                       var64 = 1105474135;
                                       if (var7 == 50006L) {
                                          var64 = m356(var64, 1403681244);
                                          return (boolean)((byte)(307121034 ^ var64));
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 253858490) {
                                          break label258;
                                       }

                                       var64 = 2097904799;
                                       if (var7 == 50009L) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == -396630789) {
                                             var64 = 307121035;
                                             return (boolean)((byte)(307121034 ^ var64));
                                          }
                                          break label274;
                                       }

                                       label233:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var64)) {
                                             case 38157439:
                                                var64 = 1567116276;
                                             case 297117985:
                                                break label233;
                                             case 364564611:
                                             default:
                                                break label258;
                                             case 570836464:
                                          }
                                       }
                                    } else {
                                       label246:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var64)) {
                                             case 122461483:
                                                var64 = 1567116276;
                                             case 916693662:
                                                break label246;
                                             case 1047884074:
                                                break;
                                             case 2040064803:
                                             default:
                                                break label277;
                                          }
                                       }
                                    }
                                 }

                                 String var57 = upbjucfbdp(m354(), var64);
                                 if (var5.hasKey(var57) != (1567116276 ^ var64)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != -347971678) {
                                       break label256;
                                    }

                                    var64 ^= 1944568968;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 1954315233) {
                                       break label256;
                                    }

                                    var64 ^= 1458482105;
                                    if (var4.getItem() instanceof ItemSpade != (2019632325 ^ var64)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != -1022810581) {
                                          break label257;
                                       }

                                       var64 ^= 165854265;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != -1944270877) {
                                          break label256;
                                       }

                                       var64 ^= 884891572;
                                       Item.ToolMaterial var40 = ((ItemSpade)var4.getItem()).getToolMaterial();
                                       Item.ToolMaterial var58 = Item.ToolMaterial.EMERALD;
                                       if (var40 == var58) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == 703478338) {
                                             var64 = 720431207 ^ var64;
                                             return (boolean)((byte)(1875717934 ^ var64));
                                          }
                                          break label255;
                                       }

                                       label221:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var64)) {
                                             case 103282470:
                                                var64 ^= 1959338549;
                                                break label221;
                                             case 354011970:
                                                break;
                                             case 1323699595:
                                             default:
                                                break label257;
                                             case 1845767221:
                                                break label221;
                                          }
                                       }
                                    } else {
                                       var64 ^= 1234551224;
                                    }
                                 } else {
                                    var64 ^= 1822207625;
                                 }
                              } else {
                                 var64 = 838133117;
                              }

                              if (var4.getItem() instanceof ItemEnchantedBook != (838133117 ^ var64)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == -1884869655) {
                                    var64 = 1304059423 ^ var64;
                                    return (boolean)((byte)(2085534562 ^ var64));
                                 }
                              } else {
                                 label180:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var64)) {
                                       case 13258070:
                                          var64 ^= 596031120;
                                       case 591121914:
                                          Map var46 = EnchantmentHelper.getEnchantments(var4);
                                          Integer var60 = Integer.valueOf((byte)(309482494 ^ var64));
                                          if (var46.containsKey(var60) == (309482477 ^ var64)) {
                                             m356(var64, 572476680);
                                             return var4.getItem() instanceof ItemSword;
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == -1819107480) {
                                             var64 = 1666568026 ^ var64;
                                             return (boolean)((byte)(1898421430 ^ var64));
                                          }
                                       case 463845086:
                                       default:
                                          break label180;
                                       case 1376762837:
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != -396630789) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (239534955 ^ var64)) {
                              int var83 = 981414266 ^ var64;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == -1992497733 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (43005235 ^ var64)) {
                                 var83 = 1915952943 ^ var64;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == -1884869655
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (1950849452 ^ var64)) {
                                    var83 = 1335683119 ^ var64;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == 1056155474
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (669861732 ^ var64)) {
                                       var83 = 1316808987 ^ var64;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == -1837999016
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (1552592138 ^ var64)) {
                                          var83 = 2104618560 ^ var64;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == -1514929014
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (2090384453 ^ var64)) {
                                             var83 = 1716569798 ^ var64;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == -1819107480
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (1876190871 ^ var64)) {
                                                var83 = 1416022856 ^ var64;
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
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != -2104937135) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (668198391 ^ var64)) {
                           int var81 = 356331527 ^ var64;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == 2120841595 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (1002340962 ^ var64)) {
                              var81 = 553670831 ^ var64;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != -806880030) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (566977200 ^ var64)) {
                        int var79 = 658898616 ^ var64;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == 703478338 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (1001524309 ^ var64)) {
                           var79 = 1322338466 ^ var64;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != -347971678) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (1850694472 ^ var64)) {
                     int var74 = 2026802571 ^ var64;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == 1407141064 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (130159863 ^ var64)) {
                        var74 = 1825650630 ^ var64;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == -495592685 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (1038105403 ^ var64)) {
                           var74 = 1833037197 ^ var64;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == 1954315233 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (829069261 ^ var64)) {
                              var74 = 2090464596 ^ var64;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == -1944270877 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (1066366179 ^ var64)) {
                                 var74 = 1888009930 ^ var64;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 522245227) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (496117044 ^ var64)) {
                  int var71 = 1115624669 ^ var64;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == 1249399754 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (1614795070 ^ var64)) {
                     var71 = 1894454285 ^ var64;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == -1022810581 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (157696800 ^ var64)) {
                        var71 = 824703215 ^ var64;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 253858490) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (97528207 ^ var64)) {
               int var10000 = 1480265380 ^ var64;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == 1891177890 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (218098460 ^ var64)) {
                  var10000 = 1445464065 ^ var64;
                  throw new IOException("double");
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != -1284606752) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 89917947);

         throw new RuntimeException("double");
      }
   }

   public static boolean isHoldingSword() {
      int var11 = 37056865;
      ItemStack var1 = f490.thePlayer.getHeldItem();
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 296454920) {
         var11 = 24432647;
         if (var1 == null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 195461176) {
               return false;
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 195461176) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 900521101);

               throw new IOException("double");
            }
         } else {
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
                  case 22905458:
                  case 1189248842:
                     return var1.getItem() instanceof ItemSword;
                  case 798297623:
                  default:
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1777310675) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1517981350);

                     throw new IllegalAccessException("double");
                  case 1101817060:
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 296454920) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1391606394
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 129761296
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1346241055
         );

         throw new IllegalAccessException();
      }
   }

   public static boolean isHoldingTool() {
      int var11 = 85489696;
      ItemStack var1 = f490.thePlayer.getHeldItem();
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 683917568) {
         var11 = 1956599988;
         if (var1 == null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1527069277) {
               return false;
            }
         } else {
            label42:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
                  case 32821059:
                  case 742874500:
                     return var1.getItem() instanceof ItemTool;
                  case 466074225:
                     break;
                  case 1911994879:
                  default:
                     break label42;
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 60391314) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (869923458 ^ var11)) {
            int var10000 = 37714437 ^ var11;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1250311185 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (2059017703 ^ var11)) {
               var10000 = 1839396673 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1527069277 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (639682392 ^ var11)) {
                  var10000 = 1893915521 ^ var11;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 683917568 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (374751087 ^ var11)) {
                     var10000 = 1453214479 ^ var11;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   public static boolean isEating() {
      int var19 = 1498939423;
      ItemStack var2 = f490.thePlayer.getHeldItem();
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -893386502) {
         var19 = 484287646;
         if (var2 == null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -420666128) {
               return false;
            }
         } else {
            var19 = m356(var19, 1100648906);
            if (ItemPotion.isSplash(var2.getMetadata()) != (1564947796 ^ var19)) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -365319518) {
                  var19 = 1176072395 ^ var19;
                  return (boolean)((byte)(459163039 ^ var19));
               }
            } else {
               label180: {
                  label165: {
                     var19 = 599093480 ^ var19;
                     EnumAction var12 = var2.getItemUseAction();
                     EnumAction var1 = EnumAction.EAT;
                     if (var12 != var1) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -141414941) {
                           break label165;
                        }

                        var19 = 1851713042 ^ var19;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -2056970896) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -2056970896) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != (14394862 ^ var19));

                           int var27 = 1050606841 ^ var19;
                           throw new IOException("double");
                        }

                        var19 = 415689728 ^ var19;
                        EnumAction var14 = var2.getItemUseAction();
                        EnumAction var16 = EnumAction.DRINK;
                        if (var14 != var16) {
                           var19 = m356(var19, 2016485787);
                           byte var15 = (byte)(1885040181 ^ var19);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -2099547733) {
                              int var10000 = 475352426 ^ var19;
                              return (boolean)var15;
                           }
                           break label165;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1129479536) {
                           break label180;
                        }

                        var19 = 1436188334 ^ var19;
                     } else {
                        var19 = m356(var19, 587363516);
                     }

                     byte var39 = (byte)(1576022273 ^ var19);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -276723710) {
                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 970026122) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1244658642 ^ var19)) {
                              int var33 = 162042020 ^ var19;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -276723710 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (2125322183 ^ var19)) {
                                 var33 = 823693546 ^ var19;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 1618025211 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (106976634 ^ var19)) {
                                    var33 = 367900842 ^ var19;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }
                     }

                     var19 = m356(var19, 1472914916);

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19) != 64091715) {
                           throw null;
                        }

                        throw new IOException();
                     } catch (IOException var20) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var19)) {
                           case -1404624805:
                              var19 = 72988318 ^ var19;
                              break;
                           case 1373021984:
                              var19 = m356(var19, 2079032945);
                              break;
                           default:
                              throw new RuntimeException("Error in hash");
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1903520597) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1903520597) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != (1437965081 ^ var19));

                           int var32 = 1340678987 ^ var19;
                           throw new IOException("double");
                        }
                     }

                     label148:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19)) {
                           case 7656845:
                              return (boolean)var39;
                           case 210100689:
                              int var31 = 501182922 ^ var19;
                              return (boolean)var39;
                           case 713791352:
                              break;
                           case 1789027428:
                           default:
                              break label148;
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1404624805) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1359332213 ^ var19)) {
                        int var28 = 85271099 ^ var19;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -2099547733 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (732313230 ^ var19)) {
                           var28 = 1681902873 ^ var19;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -141414941 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1611209221 ^ var19)) {
                              var28 = 233469241 ^ var19;
                              throw new IOException();
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1129479536) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1388535744 ^ var19)) {
               int var36 = 1415808819 ^ var19;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -365319518 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (2056640436 ^ var19)) {
                  var36 = 838030343 ^ var19;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -420666128 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1763346745 ^ var19)) {
                     var36 = 1470987601 ^ var19;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -893386502) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1335147683);

         throw new IOException("double");
      }
   }

   public static boolean isUsingBow() {
      int var11 = 856739246;
      ItemStack var1 = f490.thePlayer.getHeldItem();
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1736020623) {
         var11 = 127422773;
         if (var1 != null) {
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
                  case 119458745:
                  case 2045672846:
                     return var1.getItem() instanceof ItemBow;
                  case 972002340:
                     break;
                  case 1746752031:
                  default:
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 672818001) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 200431987);

                     throw new IOException("double");
               }
            }
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1019382184) {
            return false;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1986931325) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (637651821 ^ var11)) {
            int var10000 = 2128750752 ^ var11;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1019382184 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1833707408 ^ var11)) {
               var10000 = 1456698434 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1736020623 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1214749949 ^ var11)) {
                  var10000 = 1520490665 ^ var11;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public static boolean isHoldingNonEmpty() {
      int var14 = 548490252;
      ItemStack var2 = f490.thePlayer.getHeldItem();
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 92954721) {
         var14 = 1826871864;
         if (var2 != null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1730073027) {
               var14 = 101617959;
               int var7 = var2.stackSize;
               byte var1 = 1;
               if (var7 >= var1) {
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14)) {
                        case 95268378:
                        case 498420548:
                           return var2.getItem() instanceof ItemBlock;
                        case 1100973797:
                        default:
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1049762815) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1767670386);

                           throw new IOException("double");
                        case 1825451025:
                     }
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 812943672) {
                  var14 = 942521472;
                  return (boolean)((byte)(942521472 ^ var14));
               }
            }
         } else {
            label59:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14)) {
                  case 49879599:
                     var14 = 942521472;
                     return (boolean)((byte)(942521472 ^ var14));
                  case 450325508:
                     break;
                  case 953115778:
                     return (boolean)((byte)(942521472 ^ var14));
                  case 1442163741:
                  default:
                     break label59;
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 812943672) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1215533113 ^ var14)) {
            int var10000 = 1590020411 ^ var14;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 92954721 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (881029677 ^ var14)) {
               var10000 = 1234156573 ^ var14;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1730073027 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1686829585 ^ var14)) {
                  var10000 = 677863650 ^ var14;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public static boolean isHoldingBlock() {
      return isBlock(f490.thePlayer.getHeldItem());
   }

   static {
      f495[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
      f495[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
      f495[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
      f495[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
      f495[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
      f495[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
      f495[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
      f495[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
      f495[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
      f495[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
      f495[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
      f495[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
      f495[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
      f495[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
      f495[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
      int var7 = 682524885;
      int var4 = new Random(-3530922210256864435L).nextInt();
      f492 = 1747560976 ^ var4;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1165231785) {
         var7 = 1435942690;
         f490 = Minecraft.getMinecraft();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1397360366) {
            C87.SpecialItems var1 = new C87.SpecialItems();
            f491 = var1;
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1165231785) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1497538362 ^ var7)) {
            int var10000 = 351618840 ^ var7;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1397360366 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (2080077903 ^ var7)) {
               var10000 = 1827679794 ^ var7;
               throw new RuntimeException();
            }
         }
      }
   }

   public static String upbjucfbdp(byte[] var0, int var1) {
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
         byte[] var28 = f494;
         int var35 = f494.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m350() {
      return new byte[]{
         38,
         100,
         110,
         74,
         56,
         76,
         48,
         91,
         76,
         21,
         40,
         7,
         125,
         116,
         69,
         116,
         64,
         6,
         28,
         94,
         14,
         123,
         106,
         105,
         73,
         127,
         41,
         68,
         19,
         114,
         78,
         12,
         96,
         20,
         18,
         22,
         40,
         25,
         12,
         45,
         77,
         123,
         90,
         87,
         101,
         85,
         51
      };
   }

   private static byte[] m351() {
      return new byte[]{-23, -81, 92, 46, 10, 48, 6, 46, 124, 69, 25, 87};
   }

   private static byte[] m352() {
      return new byte[]{-23, -87, 92, 54, 1, 5, 6, 24, 117, 84, 25, 84, 79, 12, 124, 49, 118, 69, 37, 31, 63, 32, 88, 50, 112, 59, 31, 7, 42, 36, 127, 77};
   }

   private static byte[] m353() {
      return new byte[]{-23, -88, 95, 47, 9, 55, 9, 40, 122, 76, 25, 80};
   }

   private static byte[] m354() {
      return new byte[]{-23, -82, 88, 53, 9, 20, 6, 13, 123, 70, 25, 116, 75, 47, 116, 36, 118, 83, 43, 27};
   }

   private static byte[] m355() {
      return new byte[]{-23, -83, 89, 58, 0, 13, 3, 28, 116, 94, 25, 80, 74, 0, 125, 57, 115, 65, 36, 21, 63, 36, 93, 62, 113, 51, 26, 3, 43, 46, 127, 73};
   }

   private static int m356(int var0, int var1) {
      return var1 ^ var0;
   }

   static final class SpecialItems extends ArrayList<Integer> {
      private static int f2847;
      private transient int f2848;
      private static String[] f2849 = new String[13];

      SpecialItems() {
         int var48 = 2078751252;
         super();

         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var48)) {
               case 1080161:
               case 537882590:
                  var48 = 2028089918;
                  this.f2848 = 922010235 ^ f2847;
                  var48 = m2964(var48, 891419625);
                  var48 = 976266474 ^ var48;
                  Integer var25 = 1;
                  this.add(var25);
                  Integer var27 = 3;
                  this.add(var27);
                  Integer var29 = 5;
                  this.add(var29);
                  Integer var31 = 6;
                  this.add(var31);
                  Integer var33 = 8;
                  this.add(var33);
                  var48 = 1016618627 ^ var48;
                  Integer var35 = 10;
                  this.add(var35);
                  Integer var37 = 11;
                  this.add(var37);
                  Integer var39 = 12;
                  this.add(var39);
                  Integer var41 = 14;
                  this.add(var41);
                  Integer var43 = 21;
                  this.add(var43);
                  Integer var45 = 22;
                  this.add(var45);
                  int var10000 = 1984458431 ^ var48;
                  return;
               case 1306831209:
                  break;
               case 1426967482:
               default:
                  throw new IllegalAccessException();
            }
         }
      }

      static {
         f2849[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
         f2849[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
         f2849[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
         f2849[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
         f2849[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
         f2849[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
         f2849[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
         f2849[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
         f2849[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
         f2849[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
         f2849[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
         f2849[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
         f2849[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
         int var3 = new Random(9221311011799780952L).nextInt();
         f2847 = -1539042128 ^ var3;
      }

      private static int m2964(int var0, int var1) {
         return var0 ^ var1;
      }
   }
}
