package a.modules.impl.combat;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemSkull;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.potion.Potion;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C2 extends C72 {
   private final C60 f10;
   private final C60 f11;
   private final C311 f12;
   private static int f13;
   private transient int f14;
   private static byte[] f15 = m1();
   private static String[] f16 = new String[19];

   public C2() {
      C16 var3 = C16.COMBAT;
      super("AutoHead", var3, "auto consume heads");
      this.f14 = 860385812 ^ f13;
      C60 var17 = new C60("Delay", 750.0, 3000.0, 0.0, 50.0);
      this.f10 = var17;
      C60 var18 = new C60("Health %", 50.0, 99.0, 1.0, 1.0);
      this.f11 = var18;
      C311 var19 = new C311();
      this.f12 = var19;
      C41[] var21 = new C41[2];
      C60 var29 = this.f10;
      var21[0] = var29;
      C60 var31 = this.f11;
      var21[1] = var31;
      this.addSettings(var21);
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var104;
      label465: {
         label423: {
            label422: {
               label421: {
                  label420: {
                     label419: {
                        label418: {
                           var104 = 1444238948;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == -1330990302) {
                              var104 = 969297714;
                              if (mc.thePlayer == null) {
                                 m3(var104, 2033682152);
                                 return;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == -835552879) {
                                 var104 = 1779916997;
                                 if (mc.theWorld == null) {
                                    return;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 1354434091) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 1354434091) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 741691500);

                                    throw new IOException("double");
                                 }

                                 var104 = 325936536;
                                 if (!var1.isPre()) {
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var104)) {
                                          case 94627771:
                                          case 494542329:
                                             return;
                                          case 1056562127:
                                          default:
                                             break label418;
                                          case 1461980430:
                                       }
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1687475008) {
                                    break label419;
                                 }

                                 var104 = 527054240;
                                 EntityPlayerSP var15 = mc.thePlayer;
                                 Potion var3 = Potion.moveSpeed;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -78533376) {
                                    break label420;
                                 }

                                 var104 = 961592029;
                                 if (var15.isPotionActive(var3)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -897198359) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -897198359) {
                                          }
                                       } while (
                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 1983570694
                                             || mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -415020078
                                             || mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 448984025
                                       );

                                       throw new IllegalAccessException("double");
                                    }

                                    var104 = 1948336619;
                                    EntityPlayerSP var18 = mc.thePlayer;
                                    Potion var61 = Potion.regeneration;
                                    if (var18.isPotionActive(var61)) {
                                       m3(var104, 886081585);
                                       return;
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1593176229) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1593176229) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 1249038493);

                                       throw new IOException("double");
                                    }

                                    var104 = 1704709108;
                                 } else {
                                    var104 = 1704709108;
                                 }

                                 EntityPlayerSP var21 = mc.thePlayer;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 752770979) {
                                    break label418;
                                 }

                                 var104 ^= 1941892527;
                                 float var22 = var21.getHealth();
                                 float var64 = mc.thePlayer.getMaxHealth();
                                 float var23 = var22 / var64;
                                 double var25 = var23 * 100.0F;
                                 double var79 = this.f11.getValue();
                                 double var139;
                                 if (((var139 = var25 - var79) == 0.0 ? 0 : (var139 < 0.0 ? -1 : 1)) > (371533403 ^ var104)) {
                                    int var128 = 1456795521 ^ var104;
                                    return;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1322700072) {
                                    break label419;
                                 }

                                 var104 = 271023677 ^ var104;
                                 C311 var29 = this.f12;
                                 C60 var67 = this.f10;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 806535984) {
                                    break label421;
                                 }

                                 var104 = 1420196530 ^ var104;
                                 long var69 = var67.getValue().longValue();
                                 if (var29.hasTimeElapsed(var69) == (1386488532 ^ var104)) {
                                    int var125 = 307620622 ^ var104;
                                    return;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1792993630) {
                                    break label422;
                                 }

                                 var104 = 899789850 ^ var104;
                                 int var6 = (byte)(1728419534 ^ var104);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 942454387) {
                                    break label420;
                                 }

                                 var104 = 1701822683 ^ var104;

                                 while (true) {
                                    byte var71 = (byte)(40523320 ^ var104);
                                    if (var6 >= var71) {
                                       int var120 = 1117495247 ^ var104;
                                       return;
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 324186280) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 324186280) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != (918419598 ^ var104));

                                       int var119 = 755224737 ^ var104;
                                       throw new IllegalAccessException("double");
                                    }

                                    var104 = 1052868694 ^ var104;
                                    Container var35 = mc.thePlayer.inventoryContainer;
                                    ItemStack var7 = var35.getSlot(var6).getStack();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -446778855) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -446778855) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != (156053181 ^ var104));

                                       int var118 = 655654715 ^ var104;
                                       throw new IllegalAccessException("double");
                                    }

                                    var104 = 1812000097 ^ var104;
                                    if (var7 != null) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -2057709294) {
                                          break label419;
                                       }

                                       var104 = 923422181 ^ var104;
                                       if (var7.getItem() instanceof ItemSkull != (1738634951 ^ var104)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 1024177723) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 1024177723) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != (444518669 ^ var104));

                                             int var113 = 79559526 ^ var104;
                                             throw new RuntimeException("double");
                                          }

                                          var104 = 501654964 ^ var104;
                                          String var43 = var7.getDisplayName();
                                          String var73 = nshcbiawel(m2(), var104);
                                          if (var43.contains(var73) != (2051527539 ^ var104)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -767648869) {
                                                break label423;
                                             }

                                             var104 = 1401186670 ^ var104;
                                             int var8 = mc.thePlayer.inventory.currentItem;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 1310576873) {
                                                break label422;
                                             }

                                             var104 = 1178070405 ^ var104;
                                             byte var74 = (byte)(1878284220 ^ var104);
                                             if (var6 - var74 < (1878284184 ^ var104)) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 2141371587) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 2141371587) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != (1463898550 ^ var104));

                                                   int var10000 = 960071424 ^ var104;
                                                   throw new IOException("double");
                                                }

                                                var104 = 1017554496 ^ var104;
                                                byte var75 = (byte)(1397944784 ^ var104);
                                                C192.swap(var6, var75);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1701343550) {
                                                   break label423;
                                                }

                                                var104 = 1603091323 ^ var104;
                                                byte var81 = (byte)(215993003 ^ var104);
                                                C09PacketHeldItemChange var52 = new C09PacketHeldItemChange(var81);
                                                C73.sendPacketNoEvent(var52);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 1727943960) {
                                                   break label421;
                                                }

                                                var104 = m3(var104, 875737080);

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var104) != 239848589) {
                                                      throw null;
                                                   }

                                                   throw new RuntimeException();
                                                } catch (RuntimeException var89) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var104)) {
                                                      case -949277991:
                                                         var104 = 1878977328 ^ var104;
                                                         break;
                                                      case -415020078:
                                                         var104 = m3(var104, 201058065);
                                                         break;
                                                      default:
                                                         throw new IOException("Error in hash");
                                                   }
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1197706406) {
                                                   break label465;
                                                }

                                                var104 = 1763188161 ^ var104;
                                             } else {
                                                var104 = m3(var104, 2146125800);
                                                byte var5 = (byte)(270471252 ^ var104);
                                                int var85 = var6 - var5;
                                                C09PacketHeldItemChange var60 = new C09PacketHeldItemChange(var85);
                                                C73.sendPacketNoEvent(var60);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -2131197056) {
                                                   break label420;
                                                }

                                                var104 ^= 773096410;
                                             }

                                             C08PacketPlayerBlockPlacement var53 = new C08PacketPlayerBlockPlacement(var7);
                                             C73.sendPacketNoEvent(var53);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -262365871) {
                                                break label420;
                                             }

                                             var104 = 141340569 ^ var104;
                                             InventoryPlayer var56 = mc.thePlayer.inventory;
                                             var56.currentItem = var8;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1288052327) {
                                                break label422;
                                             }

                                             var104 = 1742747673 ^ var104;
                                             C09PacketHeldItemChange var57 = new C09PacketHeldItemChange(var8);
                                             C73.sendPacketNoEvent(var57);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1942478510) {
                                                break label465;
                                             }

                                             var104 = 80708877 ^ var104;
                                             this.f12.reset();
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1438381766) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1438381766) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != (546867621 ^ var104));

                                                int var108 = 1615214414 ^ var104;
                                                throw new IllegalAccessException("double");
                                             }

                                             var104 = 1589930642 ^ var104;
                                          } else {
                                             var104 = 1909143750 ^ var104;
                                          }
                                       } else {
                                          var104 = 1814928754 ^ var104;
                                       }
                                    } else {
                                       var104 = m3(var104, 1529335959);
                                    }

                                    var6 += 193784756 ^ var104;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 1550278056) {
                                       break;
                                    }

                                    var104 = m3(var104, 393578746);

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var104) != 136522896) {
                                          throw null;
                                       }

                                       throw new IllegalAccessException();
                                    } catch (IllegalAccessException var90) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var104)) {
                                          case -406119816:
                                             var104 = 1573109874 ^ var104;
                                             break;
                                          case 2136449771:
                                             var104 = 785405792 ^ var104;
                                             break;
                                          default:
                                             throw new IllegalAccessException("Error in hash");
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 164960746) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 164960746) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != (644015768 ^ var104));

                                          int var114 = 560541593 ^ var104;
                                          throw new IOException("double");
                                       }

                                       var104 = m3(var104, 1129379112);
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -835552879) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (1376512515 ^ var104)) {
                                 int var115 = 1721710272 ^ var104;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == -1330990302
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (350659052 ^ var104)) {
                                    var115 = 1583853505 ^ var104;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == 1550278056
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (2133597139 ^ var104)) {
                                       var115 = 1957556024 ^ var104;
                                       throw new IllegalAccessException("double");
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 126766802) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (730092455 ^ var104)) {
                              int var137 = 1954113961 ^ var104;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == 752770979 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (231687135 ^ var104)) {
                                 var137 = 91327406 ^ var104;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1687475008) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (826628738 ^ var104)) {
                           int var134 = 2040278062 ^ var104;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == -1322700072 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (939343356 ^ var104)) {
                              var134 = 1161995728 ^ var104;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == -2057709294 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (249910219 ^ var104)
                                 )
                               {
                                 var134 = 2075975265 ^ var104;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -262365871) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (796722845 ^ var104)) {
                        int var129 = 1508334981 ^ var104;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == 942454387 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (881469839 ^ var104)) {
                           var129 = 1099502356 ^ var104;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == -949277991 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (841636457 ^ var104)) {
                              var129 = 418597377 ^ var104;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == -2131197056 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (195780139 ^ var104)
                                 )
                               {
                                 var129 = 1858453042 ^ var104;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == -78533376
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (225457426 ^ var104)) {
                                    var129 = 1699560534 ^ var104;
                                    throw new IllegalAccessException();
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 806535984) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (994742338 ^ var104)) {
                     int var126 = 1104991837 ^ var104;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == 1727943960 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (188707326 ^ var104)) {
                        var126 = 918585254 ^ var104;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 1310576873) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (2089833595 ^ var104)) {
                  int var121 = 680315089 ^ var104;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == -1288052327 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (1162077364 ^ var104)) {
                     var121 = 276041429 ^ var104;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == -1792993630 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (65853621 ^ var104)) {
                        var121 = 462262981 ^ var104;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == -406119816 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (253070698 ^ var104)) {
                           var121 = 866695747 ^ var104;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -767648869) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (1257740853 ^ var104)) {
               int var111 = 1474182869 ^ var104;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == -1701343550 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (1443664804 ^ var104)) {
                  var111 = 1998808825 ^ var104;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1197706406) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (2007891225 ^ var104)) {
            int var109 = 1516532263 ^ var104;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == -1942478510 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (413244396 ^ var104)) {
               var109 = 1038716453 ^ var104;
               throw new RuntimeException("double");
            }
         }
      }
   }

   static {
      f16[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
      f16[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
      f16[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
      f16[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
      f16[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
      f16[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
      f16[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
      f16[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
      f16[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
      f16[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
      f16[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f16[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f16[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
      f16[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
      f16[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
      f16[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
      f16[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
      f16[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
      f16[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(832789219503377876L).nextInt();
      f13 = 2124071011 ^ var3;
   }

   public static String nshcbiawel(byte[] var0, int var1) {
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
         byte[] var27 = f15;
         int var35 = f15.length;
         int var32 = var7 % var35;
         byte var28 = var27[var32];
         byte var23 = (byte)(var21 ^ var28);
         var0[var7] = var23;
         var7++;
      }
   }

   private static byte[] m1() {
      return new byte[]{
         30,
         125,
         60,
         45,
         99,
         82,
         38,
         93,
         27,
         78,
         17,
         41,
         51,
         111,
         7,
         73,
         14,
         106,
         73,
         54,
         111,
         44,
         117,
         41,
         5,
         122,
         113,
         82,
         26,
         103,
         60,
         19,
         16,
         58,
         54,
         103,
         81,
         3,
         91,
         114,
         4,
         43,
         117,
         114,
         69,
         82,
         69,
         64,
         4,
         103,
         103,
         50,
         16,
         92,
         121,
         10,
         65,
         89,
         35,
         48,
         122,
         110,
         61,
         22,
         33,
         56,
         4,
         124,
         39,
         55,
         78,
         118,
         106,
         66,
         42,
         106,
         43,
         120,
         83,
         7,
         30,
         11,
         55,
         37,
         85
      };
   }

   private static byte[] m2() {
      return new byte[]{-46, -78, 9, 84, 86, 5, 17, 9, 40, 19};
   }

   private static int m3(int var0, int var1) {
      return var0 ^ var1;
   }
}
