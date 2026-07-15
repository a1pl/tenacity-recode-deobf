package a.modules.impl.movement;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Consumer;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C0EPacketClickWindow;
import net.minecraft.network.play.client.C16PacketClientStatus;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C230 extends C72 {
   private static final List<KeyBinding> f1315;
   private final C52 f1316;
   private final C295 f1317;
   private final Queue<C0EPacketClickWindow> f1318;
   private C16PacketClientStatus f1319;
   private boolean f1320;
   private int f1321;
   private static int f1322;
   private transient int f1323;
   private static String f1324 = ByteBuffer.wrap(m1129()).asCharBuffer().toString();
   private static String[] f1325 = new String[18];

   public C230() {
      int var34 = 1827532227;
      C16 var3 = C16.MOVEMENT;
      super("InventoryMove", var3, "lets you move in your inventory");

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34)) {
            case 51155012:
            case 2069290351:
               this.f1323 = 2131327280 ^ f1322;
               String[] var27 = new String[]{"Vanilla", "Legit", "Hypixel"};
               C52 var13 = new C52("Mode", "Vanilla", var27);
               this.f1316 = var13;
               C295 var14 = new C295("ClickGUI", true);
               this.f1317 = var14;
               ConcurrentLinkedQueue var15 = new ConcurrentLinkedQueue();
               this.f1318 = var15;
               C41[] var17 = new C41[2];
               C52 var24 = this.f1316;
               var17[0] = var24;
               C295 var26 = this.f1317;
               var17[1] = var26;
               this.addSettings(var17);
               return;
            case 1756703404:
               break;
            case 1982568905:
            default:
               throw new IOException();
         }
      }
   }

   public static void updateStates() {
      int var16 = 997475641;
      if (mc.currentScreen == null) {
         m1130(var16, 1336613049);
      } else {
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -610129463) {
            var16 = 1823213134;
            List var3 = f1315;
            Consumer var1 = var0 -> {
               int var7 = 1641262435;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 245197595) {
                  int var3x = var0.getKeyCode();
                  boolean var4 = GameSettings.isKeyDown(var0);
                  KeyBinding.setKeyBindState(var3x, var4);
               } else {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1888752872) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1230920114
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 245197595
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1833940283
                  );

                  throw new IllegalAccessException();
               }
            };
            var3.forEach(var1);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1700803187) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1700803187) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1982389799);

               throw new RuntimeException("double");
            }

            var16 = 1467456477;
            if (C359.INSTANCE.getModuleCollection() == null) {
               m1130(var16, 598263389);
               return;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1145250070) {
               var16 = 471060141;
               C359 var6 = C359.INSTANCE;
               if (!var6.isEnabled(C331.class)) {
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var16)) {
                        case 107379836:
                        case 1862572476:
                           return;
                        case 756663000:
                        default:
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -1493505021) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1882628402);

                           throw new IllegalAccessException("double");
                        case 1455516361:
                     }
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -526486168) {
                  var16 = 179752122;
                  int var11 = mc.gameSettings.keyBindSprint.getKeyCode();
                  boolean var13 = true;
                  KeyBinding.setKeyBindState(var11, var13);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1438016976) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1438016976) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 207699443);

                     throw new IOException("double");
                  }

                  return;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -1145250070) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1967716430 ^ var16)) {
               int var10000 = 597536507 ^ var16;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -610129463 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1109757022 ^ var16)) {
                  var10000 = 561153275 ^ var16;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -526486168 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (952666661 ^ var16)) {
                     var10000 = 1545775022 ^ var16;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   @Override
   public void onTickEvent(C320 var1) {
      int var5 = 2009451372;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1104258205) {
         var5 = 1619430451;
         this.m1122();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 70541723) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1104258205) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (2026046921 ^ var5)) {
            int var10000 = 11549478 ^ var5;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1202684578 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (256887358 ^ var5)) {
               var10000 = 972970011 ^ var5;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 70541723 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (1213583054 ^ var5)) {
                  var10000 = 615479925 ^ var5;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var29;
      label173: {
         label172: {
            label171: {
               var29 = 1223296158;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1196434674) {
                  var29 = 2084726924;
                  if (!var1.isPre()) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -502053789) {
                        return;
                     }
                     break label172;
                  }

                  var29 = 1551656767;
                  String var23 = this.f1316.getMode();
                  this.setSuffix(var23);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -471647750) {
                     break label171;
                  }

                  var29 = 592656869;
                  if (m1119()) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 446287657) {
                        break label171;
                     }

                     var29 = 1135111266;
                     if (this.f1317.isEnabled()) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 490955538) {
                           var29 = 1324375955;
                           this.m1116();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 2005073050) {
                              return;
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1888031133) {
                              }
                           } while (
                              mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1643388452
                                 || mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 2005073050
                                 || mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 580072409
                           );

                           throw new IOException("double");
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 490955538) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1301553144);

                        throw new IllegalAccessException("double");
                     }

                     var29 = m1130(var29, 1347491506);
                  } else {
                     var29 = 335117008;
                  }

                  if (this.m1118() != (335117008 ^ var29)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1614031232) {
                        break label173;
                     }

                     var29 ^= 1281973755;
                     if (this.f1321 == (1603282731 ^ var29)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -58640038) {
                           var29 ^= 996764038;
                           this.m1116();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 667579755) {
                              int var10000 = 353866593 ^ var29;
                              return;
                           }
                        }
                        break label173;
                     }

                     label165:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                           case 153556083:
                              var29 ^= 1748511701;
                           case 689150108:
                              break label165;
                           case 1101358364:
                              break;
                           case 1854395745:
                           default:
                              break label173;
                        }
                     }
                  } else {
                     var29 = m1130(var29, 609318446);
                  }

                  this.m1117();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1119852559) {
                     break label172;
                  }

                  var29 = 172136283 ^ var29;
                  this.m1121();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -279651031) {
                     var29 = 1885955843 ^ var29;
                     if (this.f1321 <= (1300495526 ^ var29)) {
                        int var41 = 70262413 ^ var29;
                        return;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1814029618) {
                        var29 = 1030219397 ^ var29;
                        int var24 = this.f1321;
                        byte var4 = (byte)(1893997090 ^ var29);
                        int var25 = var24 - var4;
                        this.f1321 = var25;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -2027892453) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -2027892453) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (935718136 ^ var29));

                           int var40 = 1109903653 ^ var29;
                           throw new IOException("double");
                        }

                        int var39 = 962066440 ^ var29;
                        return;
                     }
                     break label171;
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1196434674) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (636216620 ^ var29)) {
                     int var37 = 443505241 ^ var29;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -279651031 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1205668180 ^ var29)) {
                        var37 = 131929593 ^ var29;
                        throw new IOException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -471647750) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (527090409 ^ var29)) {
                  int var42 = 1667915140 ^ var29;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1814029618 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (257534910 ^ var29)) {
                     var42 = 164471943 ^ var29;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 446287657 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (2093131762 ^ var29)) {
                        var42 = 1940226210 ^ var29;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 663720425 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (839681123 ^ var29)) {
                           var42 = 1322627899 ^ var29;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -502053789) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1127714780 ^ var29)) {
               int var46 = 1802631494 ^ var29;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1119852559 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (769871266 ^ var29)) {
                  var46 = 1391408501 ^ var29;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -58640038) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1053196897 ^ var29)) {
            int var34 = 1128573402 ^ var29;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 667579755 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (662551185 ^ var29)) {
               var34 = 1423246824 ^ var29;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1614031232 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (912561176 ^ var29)) {
                  var34 = 1046141277 ^ var29;
                  throw new IOException("double");
               }
            }
         }
      }
   }

   @Override
   public void onPacketSendEvent(C56 var1) {
      int var76;
      label530: {
         label580: {
            label527: {
               label575: {
                  label525: {
                     label524: {
                        label523: {
                           label522: {
                              label521: {
                                 label520: {
                                    label544: {
                                       var76 = 1641779278;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 249332339) {
                                          var76 = 1686171243;
                                          if (var1.getPacket() instanceof C16PacketClientStatus) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 604468059) {
                                                break label530;
                                             }

                                             var76 = 1235212355;
                                             C16PacketClientStatus var4 = (C16PacketClientStatus)var1.getPacket();
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 1291764250) {
                                                var76 = 1420611092;
                                                C52 var11 = this.f1316;
                                                String var3 = qknhszkvcj(m1124(), var76);
                                                if (!var11.is(var3)) {
                                                   m1130(var76, 1230193774);
                                                   return;
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -1520013150) {
                                                   break label530;
                                                }

                                                var76 = 734155814;
                                                C16PacketClientStatus.EnumState var14 = var4.getStatus();
                                                C16PacketClientStatus.EnumState var61 = C16PacketClientStatus.EnumState.OPEN_INVENTORY_ACHIEVEMENT;
                                                if (var14 != var61) {
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var76)) {
                                                         case 80259275:
                                                         case 1279289411:
                                                            return;
                                                         case 628172571:
                                                         default:
                                                            break label521;
                                                         case 2021672398:
                                                      }
                                                   }
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 1578279217) {
                                                   var76 = 484722973;
                                                   var1.cancel();
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -417183512) {
                                                      break label530;
                                                   }

                                                   var76 = 1640550398;
                                                   this.f1319 = var4;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 239501299) {
                                                      return;
                                                   }
                                                   break label524;
                                                }
                                             }
                                          } else {
                                             label543: {
                                                var76 = 1075887981;
                                                if (var1.getPacket() instanceof C0DPacketCloseWindow) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 17169258) {
                                                      break label523;
                                                   }

                                                   var76 = 1246542087;
                                                   C0DPacketCloseWindow var69 = (C0DPacketCloseWindow)var1.getPacket();
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 1382402106) {
                                                      break label527;
                                                   }

                                                   var76 = 1535136682;
                                                   if (this.f1319 == null) {
                                                      m1130(var76, 1330457627);
                                                      return;
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -603808430) {
                                                      break label580;
                                                   }

                                                   var76 = 801119692;
                                                   if (var69.getWindowId() != 0) {
                                                      return;
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 2113990241) {
                                                      var76 = 475428172;
                                                      this.f1319 = null;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -491541920) {
                                                         break label580;
                                                      }

                                                      var76 = 554322536;
                                                      var1.cancel();
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 139612993) {
                                                         return;
                                                      }
                                                      break label525;
                                                   }
                                                   break label521;
                                                }

                                                var76 = m1130(var76, 1159850009);
                                                if (var1.getPacket() instanceof C0EPacketClickWindow == (83974004 ^ var76)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 671792032) {
                                                      int var106 = 398649238 ^ var76;
                                                      return;
                                                   }
                                                   break label575;
                                                }

                                                var76 = m1130(var76, 1131643927);
                                                C0EPacketClickWindow var70 = (C0EPacketClickWindow)var1.getPacket();
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 865508122) {
                                                   break label544;
                                                }

                                                var76 = 665572600 ^ var76;
                                                C52 var36 = this.f1316;
                                                String var64 = qknhszkvcj(m1126(), var76);
                                                if (var36.is(var64) != (1641613211 ^ var76)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 248003803) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 248003803) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != (1221434940 ^ var76));

                                                      int var90 = 1932879957 ^ var76;
                                                      throw new IOException("double");
                                                   }

                                                   var76 = 1836692375 ^ var76;
                                                   if (var70.getWindowId() == (211858444 ^ var76)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 1694867552) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 1694867552) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != (1680482605 ^ var76));

                                                         int var89 = 1967600346 ^ var76;
                                                         throw new IOException("double");
                                                      }

                                                      var76 = 467047131 ^ var76;
                                                      if (m1120(var70) != (393619159 ^ var76)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -1146014024) {
                                                            var76 = 1862154927 ^ var76;
                                                            var1.cancel();
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -868162621) {
                                                               int var88 = 1653792009 ^ var76;
                                                               return;
                                                            }

                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -868162621) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != (1422631978 ^ var76));

                                                            int var87 = 1456261886 ^ var76;
                                                            throw new RuntimeException("double");
                                                         }
                                                         break label522;
                                                      }

                                                      var76 = m1130(var76, 270006809);
                                                      if (this.f1319 != null) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 990832240) {
                                                            break label520;
                                                         }

                                                         var76 = 1995355616 ^ var76;
                                                         KeyBinding.unPressAllKeys();
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -1938077325) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -1938077325) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != (769350531 ^ var76));

                                                            int var86 = 185357087 ^ var76;
                                                            throw new IllegalAccessException("double");
                                                         }

                                                         var76 = 149400985 ^ var76;
                                                         var1.cancel();
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -884595269) {
                                                            break label575;
                                                         }

                                                         var76 = 1409853593 ^ var76;
                                                         Queue var59 = this.f1318;
                                                         var59.offer(var70);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 1795383665) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 1795383665) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != (1217743424 ^ var76));

                                                            int var85 = 1217003913 ^ var76;
                                                            throw new RuntimeException("double");
                                                         }

                                                         label488:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var76)) {
                                                               case 80754371:
                                                               default:
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -1502872184) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != (990630900 ^ var76));

                                                                  int var10000 = 1765092893 ^ var76;
                                                                  throw new IllegalAccessException("double");
                                                               case 132840697:
                                                                  var76 ^= 2035533094;
                                                                  break label488;
                                                               case 456841577:
                                                                  break;
                                                               case 1955629185:
                                                                  break label488;
                                                            }
                                                         }

                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var76) != 52708172) {
                                                               throw null;
                                                            }

                                                            throw new IOException();
                                                         } catch (IOException var74) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var76)) {
                                                               case -1583527870:
                                                                  var76 = 759535 ^ var76;
                                                                  break;
                                                               case 868925360:
                                                                  var76 = 1380018193 ^ var76;
                                                                  break;
                                                               default:
                                                                  throw new IOException("Error in hash");
                                                            }
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -1581121734) {
                                                            break label527;
                                                         }

                                                         label481:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var76)) {
                                                               case 20129040:
                                                               default:
                                                                  break label580;
                                                               case 53260279:
                                                                  var76 ^= 570694076;
                                                                  break label481;
                                                               case 77253784:
                                                                  break;
                                                               case 620490895:
                                                                  break label481;
                                                            }
                                                         }
                                                      } else {
                                                         label475:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var76)) {
                                                               case 86648137:
                                                                  break label475;
                                                               case 116111456:
                                                                  var76 ^= 1901984405;
                                                                  break label475;
                                                               case 956584834:
                                                                  break;
                                                               case 1889376819:
                                                               default:
                                                                  break label544;
                                                            }
                                                         }
                                                      }
                                                   } else {
                                                      label469:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var76)) {
                                                            case 142037111:
                                                               var76 ^= 2057081431;
                                                               break label469;
                                                            case 770738991:
                                                            default:
                                                               break label575;
                                                            case 1021949006:
                                                               break label469;
                                                            case 1964049824:
                                                         }
                                                      }
                                                   }
                                                } else {
                                                   var76 = 871817997 ^ var76;
                                                   C52 var39 = this.f1316;
                                                   String var65 = qknhszkvcj(m1125(), var76);
                                                   if (var39.is(var65) != (1378870422 ^ var76)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -1853938510) {
                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -657060984) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (622644093 ^ var76)) {
                                                               int var95 = 1902734533 ^ var76;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -1853938510
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1189761614 ^ var76)) {
                                                                  var95 = 850011427 ^ var76;
                                                                  throw new IllegalAccessException("double");
                                                               }
                                                            }
                                                         }
                                                      }

                                                      var76 = 726008085 ^ var76;
                                                      if (m1120(var70) != (2036983171 ^ var76)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -884003813) {
                                                            break label523;
                                                         }

                                                         var76 = 1864395680 ^ var76;
                                                         var1.cancel();
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -1303613160) {
                                                            break label524;
                                                         }

                                                         label507:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var76)) {
                                                               case 187602218:
                                                                  var76 ^= 1676942461;
                                                               case 394299391:
                                                                  break label507;
                                                               case 1722029784:
                                                                  break;
                                                               case 1887421708:
                                                               default:
                                                                  break label525;
                                                            }
                                                         }

                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var76) != 69156395) {
                                                               throw null;
                                                            }

                                                            throw new IllegalAccessException();
                                                         } catch (IllegalAccessException var75) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var76)) {
                                                               case -1377004813:
                                                                  var76 = 2006998289 ^ var76;
                                                                  break;
                                                               case -888766336:
                                                                  var76 = 461184863 ^ var76;
                                                                  break;
                                                               default:
                                                                  throw new IllegalAccessException("Error in hash");
                                                            }
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 284064376) {
                                                            break label521;
                                                         }

                                                         label500:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var76)) {
                                                               case 33288263:
                                                                  var76 ^= 1948379412;
                                                                  break label500;
                                                               case 1541267096:
                                                               default:
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -1377004813) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != (1522724215 ^ var76));

                                                                  int var91 = 703521144 ^ var76;
                                                                  throw new IllegalAccessException("double");
                                                               case 1737748102:
                                                                  break;
                                                               case 1827777576:
                                                                  break label500;
                                                            }
                                                         }
                                                      } else {
                                                         var76 = m1130(var76, 37385466);
                                                         KeyBinding.unPressAllKeys();
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -627274805) {
                                                            break label521;
                                                         }

                                                         var76 ^= 1651077215;
                                                         var1.cancel();
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -908654288) {
                                                            break label544;
                                                         }

                                                         var76 = 1259933166 ^ var76;
                                                         Queue var47 = this.f1318;
                                                         var47.offer(var70);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -1860213182) {
                                                            break label522;
                                                         }

                                                         var76 = 562006914 ^ var76;
                                                         byte var67 = (byte)(1935435586 ^ var76);
                                                         this.f1321 = var67;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -1696384429) {
                                                            break label543;
                                                         }

                                                         var76 ^= 90194193;
                                                      }
                                                   } else {
                                                      var76 = 605274829 ^ var76;
                                                   }
                                                }

                                                this.m1121();
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -1310641445) {
                                                   int var100 = 1636351720 ^ var76;
                                                   return;
                                                }
                                                break label520;
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 249332339) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (907654740 ^ var76)) {
                                             int var115 = 1607532825 ^ var76;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 1291764250
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (2003845131 ^ var76)) {
                                                var115 = 555476938 ^ var76;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -1696384429
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1008541625 ^ var76)) {
                                                   var115 = 918409297 ^ var76;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 1578279217
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (291912063 ^ var76)) {
                                                      var115 = 1432284398 ^ var76;
                                                      throw new RuntimeException("double");
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -268676144) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (2092905532 ^ var76)) {
                                          int var101 = 1293843459 ^ var76;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 865508122
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (16906414 ^ var76)) {
                                             var101 = 1653283975 ^ var76;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -908654288
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (339153890 ^ var76)) {
                                                var101 = 491207890 ^ var76;
                                                throw new IOException("double");
                                             }
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 990832240) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1002639463 ^ var76)) {
                                       int var97 = 1886003468 ^ var76;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -1310641445
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1652177540 ^ var76)) {
                                          var97 = 1073315293 ^ var76;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -888766336
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (331268822 ^ var76)) {
                                             var97 = 1679763888 ^ var76;
                                             throw new RuntimeException("double");
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 284064376) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (689780346 ^ var76)) {
                                    int var121 = 1049179812 ^ var76;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -1776449776
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (984090829 ^ var76)) {
                                       var121 = 1753125889 ^ var76;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 2113990241
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1691919603 ^ var76)) {
                                          var121 = 280311740 ^ var76;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -1583527870
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1823664393 ^ var76)) {
                                             var121 = 1729329824 ^ var76;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -627274805
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (405235348 ^ var76)) {
                                                var121 = 1424618017 ^ var76;
                                                throw new RuntimeException("double");
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 868925360) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (922655834 ^ var76)) {
                                 int var92 = 313265351 ^ var76;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -1860213182 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (810280589 ^ var76)
                                    )
                                  {
                                    var92 = 398326842 ^ var76;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -1146014024
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (940558590 ^ var76)) {
                                       var92 = 1811179533 ^ var76;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -884003813) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1352126188 ^ var76)) {
                              int var113 = 2010758249 ^ var76;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 17169258 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (648247047 ^ var76)) {
                                 var113 = 2085175969 ^ var76;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 239501299) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1455259135 ^ var76)) {
                           int var119 = 1165617480 ^ var76;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -1303613160 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (880013337 ^ var76)) {
                              var119 = 1754138433 ^ var76;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 139612993) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != (514376349 ^ var76));

                  int var107 = 117357156 ^ var76;
                  throw new RuntimeException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 671792032) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (440990826 ^ var76)) {
                     int var104 = 2047629239 ^ var76;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -884595269 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1670257008 ^ var76)) {
                        var104 = 1692610243 ^ var76;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 1382402106) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (2014872613 ^ var76)) {
                  int var110 = 1209817562 ^ var76;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -1581121734 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (354836919 ^ var76)) {
                     var110 = 1611342039 ^ var76;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -1113274984 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (388337626 ^ var76)) {
                        var110 = 1276094728 ^ var76;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -491541920) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1011839719 ^ var76)) {
               int var108 = 501019723 ^ var76;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -603808430 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1173738443 ^ var76)) {
                  var108 = 1630597950 ^ var76;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 604468059) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (823775514 ^ var76)) {
            int var126 = 162818337 ^ var76;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -417183512 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1751993107 ^ var76)) {
               var126 = 2013930017 ^ var76;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -1520013150 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (2100076434 ^ var76)) {
                  var126 = 306278745 ^ var76;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   @Override
   public void onDisable() {
      int var9 = 1768562007;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1263594171) {
         var9 = 1982003885;
         this.m1117();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1323838101) {
            var9 = 620579077;
            this.m1121();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 669665321) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 669665321) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 469442076);

               throw new IllegalAccessException("double");
            }

            var9 = 1321499883;
            this.m1122();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1982064474) {
               var9 = 1696449960;
               byte var2 = 0;
               this.f1321 = var2;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 686697795) {
                  var9 = 1076290971;
                  super.onDisable();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 20393178) {
                     return;
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 20393178) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1777225172);

                  throw new RuntimeException("double");
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 686697795) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 635871624);

               throw new IllegalAccessException("double");
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 560305232) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (281260106 ^ var9)) {
               int var10000 = 523228738 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1982064474 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (131490712 ^ var9)) {
                  var10000 = 34631886 ^ var9;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1323838101 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (825564773 ^ var9)) {
                     var10000 = 712646719 ^ var9;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1263594171) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 873119723);

         throw new IllegalAccessException("double");
      }
   }

   private void m1116() {
      int var5 = 1400703162;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1679276590) {
         var5 = 227795883;
         updateStates();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1822367064) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1822367064) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1179913742);

            throw new IOException("double");
         }

         var5 = 1817483076;
         boolean var2 = true;
         this.f1320 = var2;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1654962723) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1654962723) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (1156511227 ^ var5)) {
            int var10000 = 1495640686 ^ var5;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 626902299 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (2129848994 ^ var5)) {
               var10000 = 1195941638 ^ var5;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1679276590 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (1150650715 ^ var5)) {
                  var10000 = 1543819506 ^ var5;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   private void m1117() {
      int var9 = 1370926980;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1917486046) {
         var9 = 934456156;
         if (this.f1320) {
            label61:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1114285343) {
               var9 = 468084683;
               if (mc.currentScreen != null) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -550289832) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -550289832) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 24457263);

                     throw new RuntimeException("double");
                  }

                  var9 = 62614848;
                  KeyBinding.unPressAllKeys();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 500918784) {
                     break label61;
                  }

                  var9 = 1854311637;
               } else {
                  var9 = m1130(var9, 1969285918);
               }

               byte var2 = (byte)(1854311637 ^ var9);
               this.f1320 = (boolean)var2;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1949591211) {
                  int var15 = 2030202512 ^ var9;
                  return;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1138290136) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1838559770 ^ var9)) {
                  int var10000 = 1457620778 ^ var9;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1949591211 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (517795145 ^ var9)) {
                     var10000 = 1355787763 ^ var9;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1114285343 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (806591543 ^ var9)) {
                        var10000 = 1749083329 ^ var9;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 500918784 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1976940054 ^ var9)) {
                           var10000 = 1889781586 ^ var9;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1917486046) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1212637118);

         throw new IllegalAccessException("double");
      }
   }

   private boolean m1118() {
      int var32 = 2050620180;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -774907741) {
         var32 = 274145059;
         if (mc.currentScreen instanceof GuiContainer) {
            label220: {
               label198: {
                  label197:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var32)) {
                        case 245823138:
                           break;
                        case 262724612:
                           var32 = 301253248;
                        case 1103518380:
                           if (mc.currentScreen instanceof GuiContainerCreative != (301253248 ^ var32)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1884941312) {
                                 var32 = 81943171 ^ var32;
                                 return (boolean)((byte)(353802243 ^ var32));
                              }
                              break label197;
                           }

                           label192:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var32)) {
                                 case 3667388:
                                    break;
                                 case 46803244:
                                    var32 ^= 737863802;
                                    break label192;
                                 case 1769913838:
                                 default:
                                    break label197;
                                 case 2049793630:
                                    break label192;
                              }
                           }

                           C52 var10 = this.f1316;
                           String var2 = qknhszkvcj(m1127(), var32);
                           if (var10.is(var2) == (974007034 ^ var32)) {
                              var32 = m1130(var32, 2120209571);
                              C52 var21 = this.f1316;
                              String var29 = qknhszkvcj(m1128(), var32);
                              if (var21.is(var29) == (1146224217 ^ var32)) {
                                 var32 = 1640079319 ^ var32;
                                 return (boolean)((byte)(630219151 ^ var32));
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 579859146) {
                                 int var47 = 769080704 ^ var32;
                                 return this.f1318.isEmpty();
                              }
                              break label197;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -797878319) {
                              var32 ^= 1042263334;
                              if (mc.currentScreen instanceof GuiInventory != (68257756 ^ var32)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 546062048) {
                                    break label197;
                                 }

                                 var32 ^= 2039367520;
                                 if (this.f1319 != null) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -318896669) {
                                       break label198;
                                    }

                                    var32 ^= 1857981752;
                                    if (this.f1318.isEmpty() != (320949636 ^ var32)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1727370208) {
                                          var32 ^= 1014490853;
                                          byte var28 = (byte)(794209120 ^ var32);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 2058705673) {
                                             break label220;
                                          }

                                          var32 = 1118030906 ^ var32;

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var32) != 84612533) {
                                                throw null;
                                             }

                                             throw new IllegalAccessException();
                                          } catch (IllegalAccessException var33) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var32)) {
                                                case -282278566:
                                                   var32 = 1256365577 ^ var32;
                                                   break;
                                                case 1873492699:
                                                   var32 = m1130(var32, 2062705145);
                                                   break;
                                                default:
                                                   throw new IllegalAccessException("Error in hash");
                                             }
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1204275952) {
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var32)) {
                                                   case 211651550:
                                                      int var41 = 1180037417 ^ var32;
                                                      return (boolean)var28;
                                                   case 846407413:
                                                      return (boolean)var28;
                                                   case 1623007903:
                                                      break;
                                                   case 2068568281:
                                                   default:
                                                      break label220;
                                                }
                                             }
                                          }
                                       }
                                       break label197;
                                    }

                                    var32 = m1130(var32, 1937575017);
                                 } else {
                                    var32 ^= 499351889;
                                 }
                              } else {
                                 label182:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var32)) {
                                       case 63990607:
                                          var32 ^= 1682818609;
                                          break label182;
                                       case 1382253699:
                                          break;
                                       case 1668281460:
                                          break label182;
                                       case 1985548847:
                                       default:
                                          break label198;
                                    }
                                 }
                              }

                              byte var56 = (byte)(1616658925 ^ var32);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 48369515) {
                                 int var46 = 823047782 ^ var32;
                                 return (boolean)var56;
                              }
                              break label197;
                           }
                        case 822490442:
                        default:
                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 746785905) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1183488768 ^ var32)) {
                                 int var38 = 1695255732 ^ var32;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -282278566 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1154322511 ^ var32)
                                    )
                                  {
                                    var38 = 1573097067 ^ var32;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -797878319
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1840404112 ^ var32)) {
                                       var38 = 64020398 ^ var32;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 546062048) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (686145395 ^ var32)) {
                        int var48 = 45325545 ^ var32;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 579859146 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (945980348 ^ var32)) {
                           var48 = 87498181 ^ var32;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1969767334 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1145944769 ^ var32)) {
                              var48 = 1550332362 ^ var32;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 48369515 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1864494154 ^ var32)) {
                                 var48 = 1489258228 ^ var32;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1884941312 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (899814152 ^ var32)
                                    )
                                  {
                                    var48 = 656363433 ^ var32;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 1873492699
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1931242505 ^ var32)) {
                                       var48 = 201253289 ^ var32;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1727370208
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (804297383 ^ var32)) {
                                          var48 = 678937552 ^ var32;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1204275952
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (2017103452 ^ var32)) {
                                             var48 = 884306603 ^ var32;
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

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -318896669) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != (1660144660 ^ var32));

               int var45 = 260251267 ^ var32;
               throw new RuntimeException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1278615243) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1517997268 ^ var32)) {
                  int var42 = 1883669288 ^ var32;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 2058705673 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (106504404 ^ var32)) {
                     var42 = 822822743 ^ var32;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1773731341 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (545000146 ^ var32)) {
                        var42 = 1598046711 ^ var32;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -2101806824) {
            return false;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -774907741) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (184292955 ^ var32)) {
            int var10000 = 830574778 ^ var32;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -2101806824 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (183773 ^ var32)) {
               var10000 = 37714765 ^ var32;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   private static boolean m1119() {
      int var15;
      label140: {
         label139: {
            label138: {
               var15 = 1988789213;
               if (!(mc.currentScreen instanceof C224)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1269555477) {
                     break label139;
                  }

                  var15 = 855107353;
                  if (!(mc.currentScreen instanceof C139)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1749075767) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1749075767) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1997720459);

                        throw new IllegalAccessException("double");
                     }

                     var15 = 1532159709;
                     if (!(mc.currentScreen instanceof C174)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -627624214) {
                           break label139;
                        }

                        var15 = 951446758;
                        if (!(mc.currentScreen instanceof C6)) {
                           var15 = m1130(var15, 848592763);
                           byte var12 = (byte)(169972637 ^ var15);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1359781096) {
                              int var10000 = 1787172426 ^ var15;
                              return (boolean)var12;
                           }
                           break label140;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -978360527) {
                           break label138;
                        }

                        var15 = 1295093052;
                     } else {
                        label132:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15)) {
                              case 15778846:
                                 var15 = 1295093052;
                                 break label132;
                              case 813694154:
                                 break;
                              case 1283888527:
                                 break label132;
                              case 1482220325:
                              default:
                                 break label140;
                           }
                        }
                     }
                  } else {
                     var15 = 1295093052;
                  }
               } else {
                  var15 = m1130(var15, 1002114785);
               }

               byte var28 = (byte)(1295093053 ^ var15);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1770809826) {
                  label120:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15)) {
                        case 93342869:
                           var15 ^= 689169783;
                           break label120;
                        case 329351246:
                           break;
                        case 451680206:
                        default:
                           break label139;
                        case 1728950573:
                           break label120;
                     }
                  }

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15) != 33738291) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var16) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var15)) {
                        case 554910299:
                           var15 = 1801296526 ^ var15;
                           break;
                        case 1877668824:
                           var15 = 42118334 ^ var15;
                           break;
                        default:
                           throw new RuntimeException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 2080347688) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 2080347688) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != (2086892032 ^ var15));

                        int var27 = 98536874 ^ var15;
                        throw new IOException("double");
                     }

                     int var26 = 1876457234 ^ var15;
                     return (boolean)var28;
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 87830203) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1179280842 ^ var15)) {
                  int var21 = 435958705 ^ var15;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1770809826 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1653960130 ^ var15)) {
                     var21 = 307745128 ^ var15;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -978360527 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1917157548 ^ var15)) {
                        var21 = 1206120830 ^ var15;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -627624214) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1436711094 ^ var15)) {
               int var24 = 2117408738 ^ var15;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1269555477 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (155007852 ^ var15)) {
                  var24 = 1973832063 ^ var15;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1877668824) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1364768371 ^ var15)) {
            int var19 = 758083485 ^ var15;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1359781096 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (613069135 ^ var15)) {
               var19 = 2135387544 ^ var15;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   private static boolean m1120(C0EPacketClickWindow var0) {
      int var13;
      var13 = 61890766;
      label116:
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 495126128) {
         label134: {
            var13 = 1430399769;
            int var3 = var0.getMode();
            byte var2 = 3;
            if (var3 != var2) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1441703734) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1441703734) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1732841528);

                  throw new IOException("double");
               }

               var13 = 1288722938;
               int var5 = var0.getMode();
               byte var9 = 4;
               if (var5 != var9) {
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
                        case 80994948:
                           var13 = 212214685;
                           break label134;
                        case 668342675:
                           break;
                        case 769431541:
                           break label134;
                        case 1340004641:
                        default:
                           break label116;
                     }
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1719848914) {
                  break label116;
               }

               var13 = 873787981;
            } else {
               var13 = m1130(var13, 1633081684);
            }

            int var7 = var0.getSlotId();
            short var10 = (short)(-873787820 ^ var13);
            if (var7 == var10) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1599630743) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1599630743) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != (1326419880 ^ var13));

                  int var28 = 466612205 ^ var13;
                  throw new IOException("double");
               }

               var13 = 967746165 ^ var13;
               byte var29 = (byte)(230314041 ^ var13);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1842512320) {
                  var13 = m1130(var13, 1210809888);

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13) != 113839327) {
                        throw null;
                     }

                     throw new RuntimeException();
                  } catch (RuntimeException var14) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var13)) {
                        case -1366175781:
                           var13 = 1509615220 ^ var13;
                           break;
                        case 747204802:
                           var13 = 1773793687 ^ var13;
                           break;
                        default:
                           throw new IOException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1632042105) {
                     int var27 = 1395945658 ^ var13;
                     return (boolean)var29;
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1632042105) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (651206183 ^ var13)) {
                     int var24 = 179688541 ^ var13;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1842512320 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (49508090 ^ var13)) {
                        var24 = 174315406 ^ var13;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 747204802 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1212599587 ^ var13)) {
                           var24 = 857069395 ^ var13;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }

            var13 = 951243216 ^ var13;
         }

         byte var8 = (byte)(212214685 ^ var13);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1697717480) {
            int var23 = 1941605544 ^ var13;
            return (boolean)var8;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -119178837) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (315182520 ^ var13)) {
            int var10000 = 410005553 ^ var13;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1366175781 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (459847571 ^ var13)) {
               var10000 = 1560563487 ^ var13;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1719848914 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (190605723 ^ var13)) {
                  var10000 = 648287967 ^ var13;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 495126128 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1848552510 ^ var13)) {
                     var10000 = 797181444 ^ var13;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1697717480 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1954442922 ^ var13)) {
                        var10000 = 583825830 ^ var13;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }
   }

   private void m1121() {
      int var9 = 733324166;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1571626033) {
         var9 = 1937871510;
         if (this.f1319 != null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1676897101) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1459947290) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1405962652
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1676897101
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 631739815
               );

               throw new RuntimeException();
            }

            var9 = 244781312;
            C73.sendPacketNoEvent(this.f1319);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1958250496) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1958250496) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 647976413);

               throw new RuntimeException("double");
            }

            var9 = 30827755;
            this.f1319 = null;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 246622040) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 246622040) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 2030158602);

               throw new RuntimeException("double");
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1571626033) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 2112933754);

         throw new IllegalAccessException("double");
      }
   }

   private void m1122() {
      int var10 = 1388318360;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1778355006) {
         var10 = 134430896;

         label92:
         while (this.f1318.isEmpty() == (134430896 ^ var10)) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1075447168) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1075447168) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != (475955427 ^ var10));

               int var15 = 824904000 ^ var10;
               throw new IllegalAccessException("double");
            }

            var10 ^= 1810699319;
            C73.sendPacketNoEvent(this.f1318.poll());
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 527606843) {
               var10 = 49661814 ^ var10;

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10) != 203755449) {
                     throw null;
                  }

                  throw new IOException();
               } catch (IOException var11) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var10)) {
                     case -2100879222:
                        var10 = 1503191604 ^ var10;
                        break;
                     case 148676491:
                        var10 = 1759221204 ^ var10;
                        break;
                     default:
                        throw new IllegalAccessException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1308635432) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1308635432) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != (949009888 ^ var10));

                     int var14 = 265194609 ^ var10;
                     throw new IOException("double");
                  }
               }

               label87:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                     case 48497191:
                        var10 ^= 29574805;
                        continue label92;
                     case 911637424:
                        break;
                     case 1452660825:
                     default:
                        break label87;
                     case 1717784089:
                        continue label92;
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 527606843) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != (630220895 ^ var10));

            int var10000 = 2030689826 ^ var10;
            throw new IllegalAccessException("double");
         }

         int var16 = 1493982665 ^ var10;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 148676491) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1795020947
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1778355006
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 45159381
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -2005341238
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1960634539
         );

         throw new IllegalAccessException();
      }
   }

   static {
      f1325[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1325[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1325[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1325[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1325[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1325[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1325[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1325[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1325[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1325[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1325[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1325[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1325[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1325[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1325[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1325[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1325[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1325[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var32 = 869719083;
      int var29 = new Random(3411429990524813173L).nextInt();
      f1322 = 2015069894 ^ var29;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1632181927) {
         KeyBinding[] var3 = new KeyBinding[6];
         byte var1 = 0;
         KeyBinding var11 = mc.gameSettings.keyBindForward;
         var3[var1] = var11;
         byte var5 = 1;
         KeyBinding var14 = mc.gameSettings.keyBindBack;
         var3[var5] = var14;
         byte var6 = 2;
         KeyBinding var17 = mc.gameSettings.keyBindLeft;
         var3[var6] = var17;
         byte var7 = 3;
         KeyBinding var20 = mc.gameSettings.keyBindRight;
         var3[var7] = var20;
         byte var8 = 4;
         KeyBinding var23 = mc.gameSettings.keyBindJump;
         var3[var8] = var23;
         byte var9 = 5;
         KeyBinding var26 = mc.gameSettings.keyBindSprint;
         var3[var9] = var26;
         f1315 = Arrays.asList(var3);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1632181927) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1291097087
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1620467104
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 585714764
         );

         throw new IllegalAccessException();
      }
   }

   public static String qknhszkvcj(byte[] var0, int var1) {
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
      String var29 = f1324;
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

   private static byte[] m1124() {
      return new byte[]{0, 0, 0, 7, 0, 0, 0, 0};
   }

   private static byte[] m1125() {
      return new byte[]{0, 0, 0, 5, 0, 0, 0, 7};
   }

   private static byte[] m1126() {
      return new byte[]{0, 0, 0, 7, 0, 0, 0, 12};
   }

   private static byte[] m1127() {
      return new byte[]{0, 0, 0, 7, 0, 0, 0, 19};
   }

   private static byte[] m1128() {
      return new byte[]{0, 0, 0, 5, 0, 0, 0, 26};
   }

   private static byte[] m1129() {
      return new byte[]{
         49,
         98,
         50,
         81,
         54,
         95,
         49,
         89,
         57,
         94,
         49,
         88,
         50,
         81,
         49,
         127,
         55,
         93,
         56,
         80,
         48,
         93,
         50,
         70,
         49,
         96,
         52,
         80,
         54,
         95,
         51,
         91,
         49,
         93,
         49,
         90,
         52,
         80,
         57,
         97,
         52,
         81,
         48,
         89,
         48,
         90,
         52,
         85,
         55,
         88,
         48,
         81,
         49,
         125,
         52,
         83,
         50,
         85,
         52,
         91,
         49,
         67
      };
   }

   private static int m1130(int var0, int var1) {
      return var1 ^ var0;
   }
}
