package a.modules.impl.combat;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.block.BlockGlass;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.BlockPos;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C251 extends C72 {
   private final C60 f1473;
   private final C60 f1474;
   private final C295 f1475;
   private final C311 f1476;
   public static boolean isPotting;
   private float f1477;
   private static int f1478;
   private transient int f1479;
   private static String[] f1480 = new String[19];

   public C251() {
      int var46 = 76315092;
      C16 var3 = C16.COMBAT;
      super("AutoPot", var3, "auto splashes potions");
      m1265(var46, 333784579);
      var46 = 392781783;
      this.f1479 = 105590818 ^ f1478;
      var46 = m1265(var46, 470168254);
      var46 = 577508633 ^ var46;
      C60 var18 = new C60("Delay", 750.0, 2000.0, 0.0, 50.0);
      this.f1473 = var18;
      var46 = 1306180303 ^ var46;
      C60 var19 = new C60("Heal HP", 12.0, 20.0, 1.0, 0.5);
      this.f1474 = var19;
      var46 = 367440819 ^ var46;
      C295 var20 = new C295("Frog potions", false);
      this.f1475 = var20;
      var46 = 923553153 ^ var46;
      C311 var21 = new C311();
      this.f1476 = var21;
      var46 = 399447834 ^ var46;
      C41[] var23 = new C41[3];
      C60 var34 = this.f1473;
      var23[0] = var34;
      C60 var36 = this.f1474;
      var23[1] = var36;
      C295 var38 = this.f1475;
      var23[2] = var38;
      this.addSettings(var23);
      int var10000 = 842978375 ^ var46;
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var215;
      label1360: {
         label1237: {
            label1236: {
               label1235: {
                  label1234: {
                     label1233: {
                        label1232: {
                           label1346: {
                              label1347: {
                                 label1348: {
                                    label1228: {
                                       label1227: {
                                          label1226: {
                                             label1225: {
                                                label1349: {
                                                   label1223: {
                                                      label1222: {
                                                         label1221: {
                                                            label1220: {
                                                               label1219: {
                                                                  label1218: {
                                                                     label1350: {
                                                                        label1277: {
                                                                           var215 = 1776242397;
                                                                           label1080:
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 1325037291) {
                                                                              var215 = 1484698727;
                                                                              C359 var2 = C359.INSTANCE;
                                                                              if (var2.isEnabled(C5.class)) {
                                                                                 while (true) {
                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var215)) {
                                                                                       case 192226809:
                                                                                       case 1284783594:
                                                                                          return;
                                                                                       case 393720505:
                                                                                       default:
                                                                                          break label1277;
                                                                                       case 1584463155:
                                                                                    }
                                                                                 }
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1007312070) {
                                                                                 do {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1007312070) {
                                                                                    }
                                                                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 1461321007);

                                                                                 throw new IOException("double");
                                                                              }

                                                                              var215 = 1701549161;
                                                                              if (mc.currentScreen instanceof GuiChest) {
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 727491403) {
                                                                                    do {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 727491403) {
                                                                                       }
                                                                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 1110598249);

                                                                                    throw new RuntimeException("double");
                                                                                 }

                                                                                 return;
                                                                              }

                                                                              label1213:
                                                                              while (true) {
                                                                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var215)) {
                                                                                    case 75500256:
                                                                                       var215 = 1639267310;
                                                                                       break label1213;
                                                                                    case 249042977:
                                                                                       break;
                                                                                    case 1288859935:
                                                                                    default:
                                                                                       break label1350;
                                                                                    case 1907373167:
                                                                                       break label1213;
                                                                                 }
                                                                              }

                                                                              int var8 = mc.thePlayer.inventory.currentItem;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 229236595) {
                                                                                 break label1218;
                                                                              }

                                                                              var215 = 1689950408 ^ var215;
                                                                              if (var1.isPre() != (84910886 ^ var215)) {
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 679287088) {
                                                                                    do {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 679287088) {
                                                                                       }
                                                                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != (1793480776 ^ var215));

                                                                                    int var319 = 11263711 ^ var215;
                                                                                    throw new IOException("double");
                                                                                 }

                                                                                 var215 = 2025491925 ^ var215;
                                                                                 if (C287.isOnGround(1.0E-5) == (2109026035 ^ var215)) {
                                                                                    var215 = 198249820 ^ var215;
                                                                                 } else {
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -307660901) {
                                                                                       break label1347;
                                                                                    }

                                                                                    var215 = 752046090 ^ var215;
                                                                                    WorldClient var27 = mc.theWorld;
                                                                                    BlockPos var107 = new BlockPos;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1959528502) {
                                                                                       break label1346;
                                                                                    }

                                                                                    var215 = 63227069 ^ var215;
                                                                                    double var185 = var1.getX();
                                                                                    double var187 = var1.getY();
                                                                                    double var189 = var187 - 1.0;
                                                                                    double var192 = var1.getZ();
                                                                                    var107.<init>(var185, var189, var192);
                                                                                    if (var27.getBlockState(var107).getBlock() instanceof BlockGlass
                                                                                       != (1386396228 ^ var215)) {
                                                                                       label1150:
                                                                                       while (true) {
                                                                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var215)) {
                                                                                             case 1776193:
                                                                                                var215 ^= 616995307;
                                                                                                break label1150;
                                                                                             case 434263212:
                                                                                                break;
                                                                                             case 1030227731:
                                                                                             default:
                                                                                                break label1234;
                                                                                             case 2130813229:
                                                                                                break label1150;
                                                                                          }
                                                                                       }
                                                                                    } else {
                                                                                       label1269: {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1793732062) {
                                                                                             break label1080;
                                                                                          }

                                                                                          var215 ^= 625786059;
                                                                                          EntityPlayerSP var32 = mc.thePlayer;
                                                                                          Potion var108 = Potion.moveSpeed;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1083165573) {
                                                                                             break label1080;
                                                                                          }

                                                                                          var215 = 1634120605 ^ var215;
                                                                                          if (var32.isPotionActive(var108) != (378058002 ^ var215)) {
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1270503280) {
                                                                                                do {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1270503280
                                                                                                   ) {
                                                                                                   }
                                                                                                } while (
                                                                                                   mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                      != (108908782 ^ var215)
                                                                                                );

                                                                                                int var240 = 1076922724 ^ var215;
                                                                                                throw new IllegalAccessException("double");
                                                                                             }

                                                                                             var215 = 741718214 ^ var215;
                                                                                             EntityPlayerSP var35 = mc.thePlayer;
                                                                                             Potion var109 = Potion.moveSpeed;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -706187615) {
                                                                                                break label1237;
                                                                                             }

                                                                                             var215 = 1047509138 ^ var215;
                                                                                             int var37 = var35.getActivePotionEffect(var109).getDuration();
                                                                                             byte var110 = (byte)(80917848 ^ var215);
                                                                                             if (var37 >= var110) {
                                                                                                var215 = 1924568809 ^ var215;
                                                                                                break label1269;
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 647342640) {
                                                                                                break label1236;
                                                                                             }

                                                                                             var215 ^= 207174328;
                                                                                          } else {
                                                                                             var215 = m1265(var215, 503528172);
                                                                                          }

                                                                                          C311 var39 = this.f1476;
                                                                                          C60 var112 = this.f1473;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 1146912752) {
                                                                                             break label1349;
                                                                                          }

                                                                                          var215 = 1131716917 ^ var215;
                                                                                          long var114 = var112.getValue().longValue();
                                                                                          if (var39.hasTimeElapsed(var114) == (1275014859 ^ var215)) {
                                                                                             label1144:
                                                                                             while (true) {
                                                                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var215)) {
                                                                                                   case 54403414:
                                                                                                      var215 ^= 1033571684;
                                                                                                      break label1144;
                                                                                                   case 302137359:
                                                                                                   default:
                                                                                                      break label1228;
                                                                                                   case 325295829:
                                                                                                      break;
                                                                                                   case 1264162940:
                                                                                                      break label1144;
                                                                                                }
                                                                                             }
                                                                                          } else {
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 1610184282) {
                                                                                                break label1235;
                                                                                             }

                                                                                             var215 = 1995784045 ^ var215;
                                                                                             if (mc.thePlayer.isUsingItem() != (1024070054 ^ var215)) {
                                                                                                var215 = 1265512969 ^ var215;
                                                                                             } else {
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -397374159) {
                                                                                                   break label1236;
                                                                                                }

                                                                                                var215 = 2055808161 ^ var215;
                                                                                                if (this.m1252() == (1199781127 ^ var215)) {
                                                                                                   var215 = m1265(var215, 1155975955);
                                                                                                   this.m1256();
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 456126624) {
                                                                                                      while (true) {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                               != 456126624
                                                                                                         ) {
                                                                                                         }

                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                            == (328370800 ^ var215)) {
                                                                                                            int var251 = 1265192380 ^ var215;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                                  == -1597136974
                                                                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                                  == (1233747764 ^ var215)) {
                                                                                                               var251 = 845022718 ^ var215;
                                                                                                               throw new IOException("double");
                                                                                                            }
                                                                                                         }
                                                                                                      }
                                                                                                   }

                                                                                                   var215 = 1963056571 ^ var215;
                                                                                                } else {
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 1008314426) {
                                                                                                      break label1218;
                                                                                                   }

                                                                                                   var215 = 683869453 ^ var215;
                                                                                                   int var9 = (byte)(1866477614 ^ var215);
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 2046918739) {
                                                                                                      break label1220;
                                                                                                   }

                                                                                                   var215 = 1678732324 ^ var215;

                                                                                                   label1201:
                                                                                                   while (true) {
                                                                                                      byte var116 = (byte)(189750275 ^ var215);
                                                                                                      if (var9 < var116) {
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                            != 1518002544) {
                                                                                                            break label1080;
                                                                                                         }

                                                                                                         var215 = 407108226 ^ var215;
                                                                                                         Container var119 = mc.thePlayer.inventoryContainer;
                                                                                                         ItemStack var121 = var119.getSlot(var9).getStack();
                                                                                                         if (this.m1259(var121) == (319596204 ^ var215)) {
                                                                                                            var215 = 1938987016 ^ var215;
                                                                                                            var9 += 1620983461 ^ var215;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                               != 82965795) {
                                                                                                               break label1350;
                                                                                                            }

                                                                                                            label1031:
                                                                                                            while (true) {
                                                                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var215)) {
                                                                                                                  case 187890115:
                                                                                                                     var215 ^= 1360968449;
                                                                                                                     break label1031;
                                                                                                                  case 1685235457:
                                                                                                                  default:
                                                                                                                     break label1219;
                                                                                                                  case 2053822227:
                                                                                                                     break;
                                                                                                                  case 2089189422:
                                                                                                                     break label1031;
                                                                                                               }
                                                                                                            }

                                                                                                            try {
                                                                                                               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var215)
                                                                                                                  != 266941295) {
                                                                                                                  throw null;
                                                                                                               }

                                                                                                               throw new RuntimeException();
                                                                                                            } catch (RuntimeException var208) {
                                                                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var215)) {
                                                                                                                  case -2123862374:
                                                                                                                     var215 = m1265(var215, 32491884);
                                                                                                                     break;
                                                                                                                  case -1945883351:
                                                                                                                     var215 = 1614954778 ^ var215;
                                                                                                                     break;
                                                                                                                  default:
                                                                                                                     throw new RuntimeException("Error in hash");
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                                  != -1911151110) {
                                                                                                                  break label1233;
                                                                                                               }

                                                                                                               while (true) {
                                                                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                     var215
                                                                                                                  )) {
                                                                                                                     case 191714240:
                                                                                                                     default:
                                                                                                                        break label1237;
                                                                                                                     case 241765616:
                                                                                                                        var215 ^= 1519229073;
                                                                                                                     case 271626778:
                                                                                                                        continue label1201;
                                                                                                                     case 801685136:
                                                                                                                  }
                                                                                                               }
                                                                                                            }
                                                                                                         }

                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                            != -1738197664) {
                                                                                                            while (true) {
                                                                                                               while (
                                                                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                                     != -990283622
                                                                                                               ) {
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                                  == (18298354 ^ var215)) {
                                                                                                                  int var244 = 425245207 ^ var215;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                                        == -1738197664
                                                                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var215
                                                                                                                        )
                                                                                                                        == (1329765600 ^ var215)) {
                                                                                                                     var244 = 746272751 ^ var215;
                                                                                                                     throw new IOException("double");
                                                                                                                  }
                                                                                                               }
                                                                                                            }
                                                                                                         }

                                                                                                         var215 = 846139006 ^ var215;
                                                                                                         isPotting = (boolean)((byte)(560179411 ^ var215));
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                            != 186467985) {
                                                                                                            break label1346;
                                                                                                         }

                                                                                                         var215 = 2023866583 ^ var215;
                                                                                                         float var124 = mc.thePlayer.rotationPitch;
                                                                                                         this.f1477 = var124;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                            != -837599190) {
                                                                                                            do {
                                                                                                               while (
                                                                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                                     != -837599190
                                                                                                               ) {
                                                                                                               }
                                                                                                            } while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                                  != (1998632162 ^ var215)
                                                                                                            );

                                                                                                            int var243 = 150051049 ^ var215;
                                                                                                            throw new IllegalAccessException("double");
                                                                                                         }

                                                                                                         var215 = 494017177 ^ var215;
                                                                                                         this.m1251(var8, var9);
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                            != 629380322) {
                                                                                                            break label1223;
                                                                                                         }

                                                                                                         var215 = 1613796410 ^ var215;
                                                                                                         float var166 = ThreadLocalRandom.current().nextFloat();
                                                                                                         float var127 = -90.0F + var166;
                                                                                                         var1.setPitch(var127);
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                            != 604452145) {
                                                                                                            break label1080;
                                                                                                         }

                                                                                                         var215 = 508975823 ^ var215;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                            != -692722871) {
                                                                                                            do {
                                                                                                               while (
                                                                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                                     != -692722871
                                                                                                               ) {
                                                                                                               }
                                                                                                            } while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                                  != (911739528 ^ var215)
                                                                                                            );

                                                                                                            int var242 = 952471534 ^ var215;
                                                                                                            throw new RuntimeException("double");
                                                                                                         }

                                                                                                         var215 = m1265(var215, 1551393993);

                                                                                                         try {
                                                                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var215)
                                                                                                               != 116565272) {
                                                                                                               throw null;
                                                                                                            }

                                                                                                            throw new IllegalAccessException();
                                                                                                         } catch (IllegalAccessException var205) {
                                                                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var215)) {
                                                                                                               case 896976131:
                                                                                                                  var215 = m1265(var215, 1327355800);
                                                                                                                  break;
                                                                                                               case 1720795041:
                                                                                                                  var215 = m1265(var215, 90253516);
                                                                                                                  break;
                                                                                                               default:
                                                                                                                  throw new RuntimeException("Error in hash");
                                                                                                            }
                                                                                                         }

                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                            != 1301838273) {
                                                                                                            break label1235;
                                                                                                         }

                                                                                                         label1197:
                                                                                                         while (true) {
                                                                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var215)) {
                                                                                                               case 13288655:
                                                                                                                  var215 ^= 1616198928;
                                                                                                                  break label1197;
                                                                                                               case 539415545:
                                                                                                               default:
                                                                                                                  do {
                                                                                                                     while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var215
                                                                                                                           )
                                                                                                                           != -1007862038
                                                                                                                     ) {
                                                                                                                     }
                                                                                                                  } while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                                        != (1176827015 ^ var215)
                                                                                                                  );

                                                                                                                  int var241 = 2050038569 ^ var215;
                                                                                                                  throw new RuntimeException("double");
                                                                                                               case 873386862:
                                                                                                                  break label1197;
                                                                                                               case 927214767:
                                                                                                            }
                                                                                                         }
                                                                                                      } else {
                                                                                                         var215 ^= 1118400006;
                                                                                                      }

                                                                                                      this.f1476.reset();
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                         != 1328648514) {
                                                                                                         break label1227;
                                                                                                      }

                                                                                                      var215 ^= 549459198;
                                                                                                      isPotting = (boolean)((byte)(1764107990 ^ var215));
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                         != 1227962035) {
                                                                                                         break label1234;
                                                                                                      }

                                                                                                      var215 = m1265(var215, 525423198);

                                                                                                      try {
                                                                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var215)
                                                                                                            != 92735408) {
                                                                                                            throw null;
                                                                                                         }

                                                                                                         throw new IllegalAccessException();
                                                                                                      } catch (IllegalAccessException var204) {
                                                                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var215)) {
                                                                                                            case -1279548349:
                                                                                                               var215 = 438813449 ^ var215;
                                                                                                               break;
                                                                                                            case 446663114:
                                                                                                               var215 = 788743864 ^ var215;
                                                                                                               break;
                                                                                                            default:
                                                                                                               throw new RuntimeException("Error in hash");
                                                                                                         }
                                                                                                      }

                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                         != 1652931595) {
                                                                                                         break label1360;
                                                                                                      }

                                                                                                      var215 = 439653422 ^ var215;
                                                                                                      break;
                                                                                                   }
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }

                                                                                 EntityPlayerSP var58 = mc.thePlayer;
                                                                                 Potion var128 = Potion.regeneration;
                                                                                 if (var58.isPotionActive(var128) != (1986274223 ^ var215)) {
                                                                                    var215 = m1265(var215, 394733082);
                                                                                 } else {
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1289675397) {
                                                                                       break label1228;
                                                                                    }

                                                                                    var215 = 1341600892 ^ var215;
                                                                                    double var63 = mc.thePlayer.getHealth();
                                                                                    double var170 = this.f1474.getValue();
                                                                                    double var326;
                                                                                    if (((var326 = var63 - var170) == 0.0 ? 0 : (var326 < 0.0 ? -1 : 1))
                                                                                       > (965941203 ^ var215)) {
                                                                                       var215 = 1483739750 ^ var215;
                                                                                    } else {
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -862404967) {
                                                                                          do {
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -862404967) {
                                                                                             }
                                                                                          } while (
                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != (994027945 ^ var215)
                                                                                          );

                                                                                          int var272 = 2119998474 ^ var215;
                                                                                          throw new RuntimeException("double");
                                                                                       }

                                                                                       var215 = 780235183 ^ var215;
                                                                                       C311 var67 = this.f1476;
                                                                                       C60 var130 = this.f1473;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1198312480) {
                                                                                          break label1218;
                                                                                       }

                                                                                       var215 = 1621821288 ^ var215;
                                                                                       long var132 = var130.getValue().longValue();
                                                                                       if (var67.hasTimeElapsed(var132) == (2008637716 ^ var215)) {
                                                                                          var215 = 375022753 ^ var215;
                                                                                       } else {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1110767453) {
                                                                                             do {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1110767453) {
                                                                                                }
                                                                                             } while (
                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                   != (1081461953 ^ var215)
                                                                                             );

                                                                                             int var271 = 2087757573 ^ var215;
                                                                                             throw new IllegalAccessException("double");
                                                                                          }

                                                                                          var215 = 1238075951 ^ var215;
                                                                                          if (this.m1254() == (1047718715 ^ var215)) {
                                                                                             var215 = m1265(var215, 138497602);
                                                                                             this.m1258();
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1315099703) {
                                                                                                break label1218;
                                                                                             }

                                                                                             var215 = 1473290444 ^ var215;
                                                                                          } else {
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -208184871) {
                                                                                                break label1348;
                                                                                             }

                                                                                             var215 ^= 1246639285;
                                                                                             int var195 = (byte)(1950146474 ^ var215);
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1578697613) {
                                                                                                break label1220;
                                                                                             }

                                                                                             var215 = 2078603086 ^ var215;

                                                                                             label1136:
                                                                                             while (true) {
                                                                                                byte var151 = (byte)(265824493 ^ var215);
                                                                                                if (var195 < var151) {
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 2126595584) {
                                                                                                      do {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                               != 2126595584
                                                                                                         ) {
                                                                                                         }
                                                                                                      } while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                            != (125093338 ^ var215)
                                                                                                      );

                                                                                                      int var266 = 1977709053 ^ var215;
                                                                                                      throw new RuntimeException("double");
                                                                                                   }

                                                                                                   var215 = 286180289 ^ var215;
                                                                                                   Container var154 = mc.thePlayer.inventoryContainer;
                                                                                                   ItemStack var156 = var154.getSlot(var195).getStack();
                                                                                                   if (this.m1261(var156) == (517401345 ^ var215)) {
                                                                                                      var215 = 1545217250 ^ var215;
                                                                                                      var195 += 1120718818 ^ var215;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                         != 375815962) {
                                                                                                         break label1227;
                                                                                                      }

                                                                                                      var215 = 1983567025 ^ var215;

                                                                                                      try {
                                                                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var215)
                                                                                                            != 110944280) {
                                                                                                            throw null;
                                                                                                         }

                                                                                                         throw new IllegalAccessException();
                                                                                                      } catch (IllegalAccessException var207) {
                                                                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var215)) {
                                                                                                            case -1481581935:
                                                                                                               var215 = m1265(var215, 651925324);
                                                                                                               break;
                                                                                                            case 1883621857:
                                                                                                               var215 = m1265(var215, 1009071394);
                                                                                                               break;
                                                                                                            default:
                                                                                                               throw new RuntimeException("Error in hash");
                                                                                                         }

                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                            != -1855168272) {
                                                                                                            do {
                                                                                                               while (
                                                                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                                     != -1855168272
                                                                                                               ) {
                                                                                                               }
                                                                                                            } while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                                  != (838404955 ^ var215)
                                                                                                            );

                                                                                                            int var265 = 1525145401 ^ var215;
                                                                                                            throw new IOException("double");
                                                                                                         }

                                                                                                         var215 = m1265(var215, 502637790);
                                                                                                         continue;
                                                                                                      }
                                                                                                   }

                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -155756536) {
                                                                                                      break label1346;
                                                                                                   }

                                                                                                   var215 = 450643319 ^ var215;
                                                                                                   isPotting = (boolean)((byte)(67808887 ^ var215));
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 542471088) {
                                                                                                      break label1222;
                                                                                                   }

                                                                                                   var215 = 1415131811 ^ var215;
                                                                                                   float var159 = mc.thePlayer.rotationPitch;
                                                                                                   this.f1477 = var159;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -2103646550
                                                                                                      )
                                                                                                    {
                                                                                                      break label1350;
                                                                                                   }

                                                                                                   var215 = 1772057408 ^ var215;
                                                                                                   this.m1251(var8, var195);
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -832078679) {
                                                                                                      break label1232;
                                                                                                   }

                                                                                                   var215 = 247424052 ^ var215;
                                                                                                   float var184 = ThreadLocalRandom.current().nextFloat();
                                                                                                   float var162 = -90.0F + var184;
                                                                                                   var1.setPitch(var162);
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1147380471
                                                                                                      )
                                                                                                    {
                                                                                                      break label1080;
                                                                                                   }

                                                                                                   var215 ^= 1447939206;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 166869307) {
                                                                                                      break label1233;
                                                                                                   }

                                                                                                   var215 = m1265(var215, 352516314);

                                                                                                   try {
                                                                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var215) != 20301766
                                                                                                         )
                                                                                                       {
                                                                                                         throw null;
                                                                                                      }

                                                                                                      throw new IllegalAccessException();
                                                                                                   } catch (IllegalAccessException var203) {
                                                                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var215)) {
                                                                                                         case -1578762261:
                                                                                                            var215 = m1265(var215, 1408553512);
                                                                                                            break;
                                                                                                         case -162765975:
                                                                                                            var215 = 419553720 ^ var215;
                                                                                                            break;
                                                                                                         default:
                                                                                                            throw new IllegalAccessException("Error in hash");
                                                                                                      }
                                                                                                   }

                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 1044606633) {
                                                                                                      break label1360;
                                                                                                   }

                                                                                                   label1056:
                                                                                                   while (true) {
                                                                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var215)) {
                                                                                                         case 219443972:
                                                                                                            var215 ^= 1195264017;
                                                                                                            break label1056;
                                                                                                         case 728777984:
                                                                                                            break;
                                                                                                         case 1218198810:
                                                                                                            break label1056;
                                                                                                         case 1278581408:
                                                                                                         default:
                                                                                                            break label1236;
                                                                                                      }
                                                                                                   }
                                                                                                } else {
                                                                                                   var215 = 1865288964 ^ var215;
                                                                                                }

                                                                                                this.f1476.reset();
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 129052195) {
                                                                                                   break label1349;
                                                                                                }

                                                                                                var215 = 1916295976 ^ var215;
                                                                                                isPotting = (boolean)((byte)(315522796 ^ var215));
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1770784928) {
                                                                                                   break label1277;
                                                                                                }

                                                                                                label1108:
                                                                                                while (true) {
                                                                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var215)) {
                                                                                                      case 74450727:
                                                                                                         var215 ^= 551587409;
                                                                                                         break label1108;
                                                                                                      case 640211164:
                                                                                                      default:
                                                                                                         break label1347;
                                                                                                      case 1797505686:
                                                                                                         break label1108;
                                                                                                      case 2050125129:
                                                                                                   }
                                                                                                }

                                                                                                try {
                                                                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var215) != 20627520) {
                                                                                                      throw null;
                                                                                                   }

                                                                                                   throw new IllegalAccessException();
                                                                                                } catch (IllegalAccessException var202) {
                                                                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var215)) {
                                                                                                      case -1854437911:
                                                                                                         var215 = m1265(var215, 834943635);
                                                                                                         break;
                                                                                                      case -1470011229:
                                                                                                         var215 = 1994843962 ^ var215;
                                                                                                         break;
                                                                                                      default:
                                                                                                         throw new IOException("Error in hash");
                                                                                                   }

                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 525750640) {
                                                                                                      do {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                               != 525750640
                                                                                                         ) {
                                                                                                         }
                                                                                                      } while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                            != (187050033 ^ var215)
                                                                                                      );

                                                                                                      int var270 = 1406662820 ^ var215;
                                                                                                      throw new IllegalAccessException("double");
                                                                                                   }
                                                                                                }

                                                                                                while (true) {
                                                                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var215)) {
                                                                                                      case 2654550:
                                                                                                         break label1136;
                                                                                                      case 61611617:
                                                                                                         var215 ^= 1644810139;
                                                                                                         break label1136;
                                                                                                      case 345428388:
                                                                                                      default:
                                                                                                         break label1233;
                                                                                                      case 2074861221:
                                                                                                   }
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }

                                                                                 double var75 = mc.thePlayer.getHealth();
                                                                                 double var175 = this.f1474.getValue();
                                                                                 double var327;
                                                                                 if (((var327 = var75 - var175) == 0.0 ? 0 : (var327 < 0.0 ? -1 : 1))
                                                                                    > (1642268085 ^ var215)) {
                                                                                    int var318 = 1586412829 ^ var215;
                                                                                    return;
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 253242795) {
                                                                                    break label1080;
                                                                                 }

                                                                                 var215 = 474492857 ^ var215;
                                                                                 C311 var79 = this.f1476;
                                                                                 long var137 = this.f1473.getValue().longValue();
                                                                                 if (var79.hasTimeElapsed(var137) == (2108369420 ^ var215)) {
                                                                                    m1265(var215, 1120309924);
                                                                                    return;
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -312913821) {
                                                                                    break label1221;
                                                                                 }

                                                                                 var215 = 2130459093 ^ var215;
                                                                                 if (this.m1253() == (56038361 ^ var215)) {
                                                                                    var215 = 1659652838 ^ var215;
                                                                                    this.m1257();
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 232442363) {
                                                                                       label997:
                                                                                       while (true) {
                                                                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var215)) {
                                                                                             case 224042321:
                                                                                                var215 ^= 958690860;
                                                                                                break label997;
                                                                                             case 372638085:
                                                                                             default:
                                                                                                break label1223;
                                                                                             case 1025738820:
                                                                                                break label997;
                                                                                             case 1829122615:
                                                                                          }
                                                                                       }

                                                                                       try {
                                                                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var215) != 196359083) {
                                                                                             throw null;
                                                                                          }

                                                                                          throw new IllegalAccessException();
                                                                                       } catch (IllegalAccessException var199) {
                                                                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var215)) {
                                                                                             case -990283622:
                                                                                                var215 = 299194455 ^ var215;
                                                                                                break;
                                                                                             case -259746501:
                                                                                                var215 = 928703971 ^ var215;
                                                                                                break;
                                                                                             default:
                                                                                                throw new IOException("Error in hash");
                                                                                          }
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 1247001122) {
                                                                                          while (true) {
                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var215)) {
                                                                                                case 234884697:
                                                                                                   int var305 = 1982320620 ^ var215;
                                                                                                   return;
                                                                                                case 375064918:
                                                                                                   return;
                                                                                                case 783181987:
                                                                                                default:
                                                                                                   break label1348;
                                                                                                case 963544344:
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                       break label1225;
                                                                                    }
                                                                                    break label1222;
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 448306888) {
                                                                                    break label1080;
                                                                                 }

                                                                                 var215 = 1205575219 ^ var215;
                                                                                 int var194 = (byte)(1150062030 ^ var215);
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 610561874) {
                                                                                    break label1221;
                                                                                 }

                                                                                 var215 = 2047125123 ^ var215;

                                                                                 while (true) {
                                                                                    byte var139 = (byte)(1049111364 ^ var215);
                                                                                    if (var194 < var139) {
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -197043383) {
                                                                                          do {
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -197043383) {
                                                                                             }
                                                                                          } while (
                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != (2065128676 ^ var215)
                                                                                          );

                                                                                          int var288 = 59713081 ^ var215;
                                                                                          throw new IOException("double");
                                                                                       }

                                                                                       var215 = 650228591 ^ var215;
                                                                                       Container var142 = mc.thePlayer.inventoryContainer;
                                                                                       ItemStack var144 = var142.getSlot(var194).getStack();
                                                                                       if (this.m1260(var144) == (407476230 ^ var215)) {
                                                                                          var215 = 598851171 ^ var215;
                                                                                          var194 += 1006118500 ^ var215;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -540986583) {
                                                                                             break label1225;
                                                                                          }

                                                                                          label1023:
                                                                                          while (true) {
                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var215)) {
                                                                                                case 70316443:
                                                                                                   var215 ^= 934014086;
                                                                                                case 848834611:
                                                                                                   break label1023;
                                                                                                case 1062627515:
                                                                                                default:
                                                                                                   break label1220;
                                                                                                case 1533286681:
                                                                                             }
                                                                                          }

                                                                                          try {
                                                                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var215) != 132273476) {
                                                                                                throw null;
                                                                                             }

                                                                                             throw new IllegalAccessException();
                                                                                          } catch (IllegalAccessException var206) {
                                                                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var215)) {
                                                                                                case 5228651:
                                                                                                   var215 = 1551330074 ^ var215;
                                                                                                   break;
                                                                                                case 1654544152:
                                                                                                   var215 = m1265(var215, 808278260);
                                                                                                   break;
                                                                                                default:
                                                                                                   throw new IOException("Error in hash");
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -470511431) {
                                                                                                break label1226;
                                                                                             }

                                                                                             var215 = 49723774 ^ var215;
                                                                                             continue;
                                                                                          }
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1035157456) {
                                                                                          do {
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1035157456) {
                                                                                             }
                                                                                          } while (
                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != (1907712080 ^ var215)
                                                                                          );

                                                                                          int var281 = 2084922985 ^ var215;
                                                                                          throw new IllegalAccessException("double");
                                                                                       }

                                                                                       var215 = 1021766614 ^ var215;
                                                                                       isPotting = (boolean)((byte)(615478225 ^ var215));
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 628858497) {
                                                                                          break label1226;
                                                                                       }

                                                                                       var215 = 927765395 ^ var215;
                                                                                       float var147 = mc.thePlayer.rotationPitch;
                                                                                       this.f1477 = var147;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1625357800) {
                                                                                          break label1080;
                                                                                       }

                                                                                       var215 ^= 516460590;
                                                                                       this.m1251(var8, var194);
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 1767605096) {
                                                                                          break label1080;
                                                                                       }

                                                                                       var215 ^= 476826980;
                                                                                       float var180 = ThreadLocalRandom.current().nextFloat();
                                                                                       float var150 = -90.0F + var180;
                                                                                       var1.setPitch(var150);
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1979324344) {
                                                                                          break label1227;
                                                                                       }

                                                                                       var215 = 1744683780 ^ var215;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1242828693) {
                                                                                          do {
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1242828693) {
                                                                                             }
                                                                                          } while (
                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != (1767369645 ^ var215)
                                                                                          );

                                                                                          int var276 = 501956014 ^ var215;
                                                                                          throw new RuntimeException("double");
                                                                                       }

                                                                                       var215 = 784390608 ^ var215;

                                                                                       try {
                                                                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var215) != 192097601) {
                                                                                             throw null;
                                                                                          }

                                                                                          throw new IllegalAccessException();
                                                                                       } catch (IllegalAccessException var201) {
                                                                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var215)) {
                                                                                             case -1007862038:
                                                                                                var215 = 1773381009 ^ var215;
                                                                                                break;
                                                                                             case 1819254090:
                                                                                                var215 = m1265(var215, 2084827621);
                                                                                                break;
                                                                                             default:
                                                                                                throw new RuntimeException("Error in hash");
                                                                                          }
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1905257887) {
                                                                                          break label1234;
                                                                                       }

                                                                                       var215 = 28935973 ^ var215;
                                                                                    } else {
                                                                                       var215 = m1265(var215, 251637248);
                                                                                    }

                                                                                    this.f1476.reset();
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -2084820151) {
                                                                                       do {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -2084820151) {
                                                                                          }
                                                                                       } while (
                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != (2126397619 ^ var215)
                                                                                       );

                                                                                       int var296 = 677644181 ^ var215;
                                                                                       throw new IOException("double");
                                                                                    }

                                                                                    var215 = 297816853 ^ var215;
                                                                                    isPotting = (boolean)((byte)(565696124 ^ var215));
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 230601697) {
                                                                                       var215 = 1035088575 ^ var215;

                                                                                       try {
                                                                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var215) != 105609020) {
                                                                                             throw null;
                                                                                          }

                                                                                          throw new IllegalAccessException();
                                                                                       } catch (IllegalAccessException var200) {
                                                                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var215)) {
                                                                                             case -533780968:
                                                                                                var215 = m1265(var215, 2097269753);
                                                                                                break;
                                                                                             case 1200456147:
                                                                                                var215 = m1265(var215, 167091968);
                                                                                                break;
                                                                                             default:
                                                                                                throw new IllegalAccessException("Error in hash");
                                                                                          }
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 136411603) {
                                                                                          int var295 = 1583978386 ^ var215;
                                                                                          return;
                                                                                       }
                                                                                       break label1232;
                                                                                    }
                                                                                    break label1349;
                                                                                 }
                                                                              }

                                                                              var215 = m1265(var215, 142855358);
                                                                              if (var1.isPost() == (227307416 ^ var215)) {
                                                                                 while (true) {
                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var215)) {
                                                                                       case 81186139:
                                                                                          break;
                                                                                       case 171972026:
                                                                                          int var239 = 853661488 ^ var215;
                                                                                          return;
                                                                                       case 565135900:
                                                                                       default:
                                                                                          do {
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 1720795041) {
                                                                                             }
                                                                                          } while (
                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != (1806996800 ^ var215)
                                                                                          );

                                                                                          int var238 = 512413014 ^ var215;
                                                                                          throw new IOException("double");
                                                                                       case 1373009004:
                                                                                          return;
                                                                                    }
                                                                                 }
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 1818459328) {
                                                                                 var215 = 1887070496 ^ var215;
                                                                                 isPotting = (boolean)((byte)(2113275576 ^ var215));
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == -273664573) {
                                                                                    int var10000 = 1117502992 ^ var215;
                                                                                    return;
                                                                                 }
                                                                                 break label1220;
                                                                              }
                                                                              break label1219;
                                                                           }

                                                                           while (true) {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 253242795) {
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (988898580 ^ var215)) {
                                                                                 int var308 = 131118243 ^ var215;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 604452145
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (891574550 ^ var215)) {
                                                                                    var308 = 596198383 ^ var215;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 1767605096
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (918978832 ^ var215)) {
                                                                                       var308 = 248070542 ^ var215;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 448306888
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (2082901953 ^ var215)
                                                                                          )
                                                                                        {
                                                                                          var308 = 368733102 ^ var215;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 1325037291
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                == (661728488 ^ var215)) {
                                                                                             var308 = 942047456 ^ var215;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == -1793732062
                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                   == (141397429 ^ var215)) {
                                                                                                var308 = 223282897 ^ var215;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == -1147380471
                                                                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                      == (1499748965 ^ var215)) {
                                                                                                   var308 = 346291334 ^ var215;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == -1083165573
                                                                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                         == (2021234465 ^ var215)) {
                                                                                                      var308 = 196995699 ^ var215;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                            == -1625357800
                                                                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                            == (1949548366 ^ var215)) {
                                                                                                         var308 = 763523740 ^ var215;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                               == 1518002544
                                                                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215)
                                                                                                               == (69797437 ^ var215)) {
                                                                                                            var308 = 1289164889 ^ var215;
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
                                                                           }
                                                                        }

                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1770784928) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != (1521233774 ^ var215));

                                                                        int var325 = 1684283832 ^ var215;
                                                                        throw new IllegalAccessException("double");
                                                                     }

                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -2103646550) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (1840181880 ^ var215)) {
                                                                           int var260 = 203165463 ^ var215;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 82965795
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (1875922073 ^ var215)) {
                                                                              var260 = 160872104 ^ var215;
                                                                              throw new RuntimeException("double");
                                                                           }
                                                                        }
                                                                     }
                                                                  }

                                                                  while (true) {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1315099703) {
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (2026422480 ^ var215)) {
                                                                        int var320 = 1563171975 ^ var215;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == -1198312480
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (660437275 ^ var215)) {
                                                                           var320 = 1760189042 ^ var215;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 446663114
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (519734634 ^ var215)) {
                                                                              var320 = 2041754783 ^ var215;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 229236595
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (1164948956 ^ var215)) {
                                                                                 var320 = 1460640470 ^ var215;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 1008314426
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (992438203 ^ var215)) {
                                                                                    var320 = 590199730 ^ var215;
                                                                                    throw new IllegalAccessException("double");
                                                                                 }
                                                                              }
                                                                           }
                                                                        }
                                                                     }
                                                                  }
                                                               }

                                                               while (true) {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 1818459328) {
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (403480772 ^ var215)) {
                                                                     int var246 = 2048273444 ^ var215;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 1200456147
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (156247762 ^ var215)) {
                                                                        var246 = 826730728 ^ var215;
                                                                        throw new IllegalAccessException("double");
                                                                     }
                                                                  }
                                                               }
                                                            }

                                                            while (true) {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -273664573) {
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (983824085 ^ var215)) {
                                                                  int var282 = 1051604997 ^ var215;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 1819254090
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (429519211 ^ var215)) {
                                                                     var282 = 726596218 ^ var215;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 2046918739
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (1281584711 ^ var215)) {
                                                                        var282 = 1253691126 ^ var215;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == -1578697613
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (405934443 ^ var215)) {
                                                                           var282 = 1636361742 ^ var215;
                                                                           throw new IOException("double");
                                                                        }
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }

                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -312913821) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (1764756970 ^ var215)) {
                                                               int var306 = 799881996 ^ var215;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 610561874
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (1000370999 ^ var215)) {
                                                                  var306 = 1994078078 ^ var215;
                                                                  throw new IOException("double");
                                                               }
                                                            }
                                                         }
                                                      }

                                                      while (true) {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 232442363) {
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (1834507526 ^ var215)) {
                                                            int var297 = 1859412085 ^ var215;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 542471088
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (1777483706 ^ var215)) {
                                                               var297 = 1643099414 ^ var215;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == -259746501
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (855028571 ^ var215)) {
                                                                  var297 = 512161368 ^ var215;
                                                                  throw new IOException("double");
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }

                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 629380322) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != (1160781051 ^ var215));

                                                   int var300 = 1545562556 ^ var215;
                                                   throw new IllegalAccessException("double");
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 129052195) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (1351650673 ^ var215)) {
                                                      int var289 = 1120756041 ^ var215;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 230601697
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (2013862423 ^ var215)) {
                                                         var289 = 2654041 ^ var215;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == -76692159
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (2018234507 ^ var215)) {
                                                            var289 = 708655178 ^ var215;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 1146912752
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (1514433630 ^ var215)) {
                                                               var289 = 252072850 ^ var215;
                                                               throw new RuntimeException("double");
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1470011229) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (1019302792 ^ var215)) {
                                                   int var301 = 766193625 ^ var215;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 1247001122
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (2122708684 ^ var215)) {
                                                      var301 = 1790586606 ^ var215;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == -540986583
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (1971166084 ^ var215)) {
                                                         var301 = 641810016 ^ var215;
                                                         throw new IOException("double");
                                                      }
                                                   }
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 628858497) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (1686365352 ^ var215)) {
                                                int var286 = 1709786971 ^ var215;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == -470511431
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (2067801503 ^ var215)) {
                                                   var286 = 539544699 ^ var215;
                                                   throw new IllegalAccessException("double");
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1854437911) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (893847108 ^ var215)) {
                                             int var277 = 747255397 ^ var215;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == -1979324344
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (358083537 ^ var215)) {
                                                var277 = 1053709668 ^ var215;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 1328648514
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (1510458222 ^ var215)) {
                                                   var277 = 1673183552 ^ var215;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 375815962
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (504132039 ^ var215)) {
                                                      var277 = 1725724839 ^ var215;
                                                      throw new IOException("double");
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }

                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1289675397) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != (548668739 ^ var215));

                                    int var273 = 1386091275 ^ var215;
                                    throw new IOException("double");
                                 }

                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -208184871) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != (1745215014 ^ var215));

                                 int var304 = 1148210987 ^ var215;
                                 throw new IllegalAccessException("double");
                              }

                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -307660901) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != (957770520 ^ var215));

                              int var267 = 411544918 ^ var215;
                              throw new IOException("double");
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 186467985) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (582032632 ^ var215)) {
                                 int var262 = 170756103 ^ var215;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == -155756536
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (391338749 ^ var215)) {
                                    var262 = 952355599 ^ var215;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == -1959528502
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (1585532333 ^ var215)) {
                                       var262 = 927888023 ^ var215;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 136411603) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (977654123 ^ var215)) {
                              int var293 = 540731696 ^ var215;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == -832078679 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (1854163975 ^ var215)
                                 )
                               {
                                 var293 = 776029746 ^ var215;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 166869307) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (1708494354 ^ var215)) {
                           int var268 = 1799743059 ^ var215;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == -1911151110 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (223535590 ^ var215)) {
                              var268 = 1754925850 ^ var215;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -1905257887) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (524212722 ^ var215)) {
                        int var274 = 383616016 ^ var215;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 1227962035 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (225287527 ^ var215)) {
                           var274 = 1112646286 ^ var215;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 1301838273) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (151474079 ^ var215)) {
                     int var253 = 2044686946 ^ var215;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 1610184282 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (1890248752 ^ var215)) {
                        var253 = 1982545344 ^ var215;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == -533780968 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (1632853659 ^ var215)) {
                           var253 = 252446816 ^ var215;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 647342640) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (1107893824 ^ var215)) {
                  int var256 = 854729166 ^ var215;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == -397374159 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (581583676 ^ var215)) {
                     var256 = 1318960466 ^ var215;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != -706187615) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (2070613030 ^ var215)) {
               int var248 = 1484110410 ^ var215;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 896976131 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (2129610360 ^ var215)) {
                  var248 = 1023329447 ^ var215;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 5228651 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (388491967 ^ var215)) {
                     var248 = 1693446996 ^ var215;
                     throw new IOException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) != 1652931595) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (54826930 ^ var215)) {
            int var258 = 1034357009 ^ var215;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == 1044606633 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var215) == (1903110062 ^ var215)) {
               var258 = 1506331765 ^ var215;
               throw new RuntimeException("double");
            }
         }
      }
   }

   private void m1251(int var1, int var2) {
      int var74;
      label146: {
         label145: {
            var74 = 8099476;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) == 64795808) {
               var74 = 1058124317;
               double var16 = mc.thePlayer.posX;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) != -124940055) {
                  break label145;
               }

               var74 = 807561709;
               double var18 = mc.thePlayer.posY;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) == -2129440919) {
                  var74 = 1000491461;
                  double var20 = mc.thePlayer.posZ;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) == -586002903) {
                     var74 = 1892696274;
                     float var22 = mc.thePlayer.rotationYaw;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) != -2038298989) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) != -2038298989) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) != 546611650);

                        throw new IOException("double");
                     }

                     var74 = 956663911;
                     C03PacketPlayer.C06PacketPlayerPosLook var37 = new C03PacketPlayer.C06PacketPlayerPosLook;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) != -936623303) {
                        break label146;
                     }

                     var74 = 852622484;
                     float var62 = ThreadLocalRandom.current().nextFloat();
                     float var59 = 88.8F + var62;
                     boolean var65 = mc.thePlayer.onGround;
                     var37.<init>(var16, var18, var20, var22, var59, var65);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) != -1768954719) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) != -1768954719) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) != 1604503508);

                        throw new IllegalAccessException("double");
                     }

                     var74 = 1832783640;
                     C73.sendPacketNoEvent(var37);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) != 1777367235) {
                        break label146;
                     }

                     var74 = 403004758;
                     byte var45 = 36;
                     int var44 = var2 - var45;
                     byte var46 = 100;
                     C327.selectSilent(this, var44, var46);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) == -1070929232) {
                        var74 = 527868116;
                        C08PacketPlayerBlockPlacement var40 = new C08PacketPlayerBlockPlacement;
                        BlockPos var47 = BlockPos.NEGATIVE;
                        short var6 = 255;
                        EntityPlayerSP var51 = mc.thePlayer;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) != -72022368) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) != -72022368) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) != 1474378890);

                           throw new RuntimeException("double");
                        }

                        var74 = 704739446;
                        ItemStack var52 = var51.getHeldItem();
                        var40.<init>(var47, var6, var52, 0.0F, 0.0F, 0.0F);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) == 1342948273) {
                           var74 = 1294746646;
                           C73.sendPacketNoEvent(var40);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) == 1768038578) {
                              var74 = 1624586256;
                              C327.release(this);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) == 111788163) {
                                 var74 = 1226539074;
                                 float var61 = this.f1477;
                                 boolean var68 = mc.thePlayer.onGround;
                                 C03PacketPlayer.C06PacketPlayerPosLook var42 = new C03PacketPlayer.C06PacketPlayerPosLook(
                                    var16, var18, var20, var22, var61, var68
                                 );
                                 C73.sendPacketNoEvent(var42);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) == 1222378002) {
                                    return;
                                 }

                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) != 1222378002) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) != 1401589738);

                                 throw new RuntimeException("double");
                              }

                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) != 111788163) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) != 1550865321);

                              throw new IllegalAccessException("double");
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) != 1768038578) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) != 1253685025);

                           throw new IOException("double");
                        }
                        break label145;
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) != -1070929232) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) == (967337501 ^ var74)) {
                  int var10000 = 276616784 ^ var74;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) == 64795808 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) == (161485149 ^ var74)) {
                     var10000 = 1617177024 ^ var74;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) == -586002903 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) == (1572273160 ^ var74)) {
                        var10000 = 1463910482 ^ var74;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) == -2129440919 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) == (900667612 ^ var74)) {
                           var10000 = 1143120010 ^ var74;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) != 1342948273) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) == (1449297713 ^ var74)) {
               int var85 = 11994670 ^ var74;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) == -124940055 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) == (223748735 ^ var74)) {
                  var85 = 137066451 ^ var74;
                  throw new IOException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) != -936623303) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) == (1600957788 ^ var74)) {
            int var83 = 2100877892 ^ var74;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) == 1777367235 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var74) == (709345884 ^ var74)) {
               var83 = 2066167214 ^ var74;
               throw new IOException("double");
            }
         }
      }
   }

   private boolean m1252() {
      int var17 = 108825373;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 870602984) {
         var17 = 37427119;
         int var4 = 36;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 299416952) {
            var17 = 905790640;

            label107:
            while (true) {
               byte var2 = (byte)(905790621 ^ var17);
               if (var4 >= var2) {
                  var17 = m1265(var17, 1176715336);
                  return (boolean)((byte)(1943930104 ^ var17));
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1343609471) {
                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1628428349) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1215094132 ^ var17)) {
                        int var29 = 1126929715 ^ var17;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1343609471 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (261557115 ^ var17)) {
                           var29 = 77145071 ^ var17;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               var17 = 656180340 ^ var17;
               Container var12 = mc.thePlayer.inventoryContainer;
               ItemStack var14 = var12.getSlot(var4).getStack();
               if (this.m1259(var14) != (316784836 ^ var17)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1760688608) {
                     var17 = 28337209 ^ var17;
                     return (boolean)((byte)(324117756 ^ var17));
                  }
                  break;
               }

               label97:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                     case 76904346:
                        var17 ^= 57590186;
                        break label97;
                     case 509551618:
                        break;
                     case 1184136340:
                        break label97;
                     case 1286700792:
                     default:
                        break label107;
                  }
               }

               var4 += 294584687 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1938289808) {
                  break;
               }

               var17 = 1726433170 ^ var17;

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17) != 123371232) {
                     throw null;
                  }

                  throw new RuntimeException();
               } catch (RuntimeException var18) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var17)) {
                     case -1153288221:
                        var17 = 1436318886 ^ var17;
                        break;
                     case -141258582:
                        var17 = m1265(var17, 2080811087);
                        break;
                     default:
                        throw new IOException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 396481233) {
                     break;
                  }

                  var17 = 386498282 ^ var17;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 396481233) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (825088516 ^ var17)) {
               int var10000 = 1590475000 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1938289808 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (33946962 ^ var17)) {
                  var10000 = 1114703113 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -141258582 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1159656292 ^ var17)) {
                     var10000 = 1380025679 ^ var17;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1153288221 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1369633429 ^ var17)) {
                        var10000 = 1255756762 ^ var17;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 299416952 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (728529889 ^ var17)) {
                           var10000 = 1998290786 ^ var17;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1760688608 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1144324766 ^ var17)) {
                              var10000 = 555329384 ^ var17;
                              throw new RuntimeException();
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 870602984) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1074099417);

         throw new RuntimeException("double");
      }
   }

   private boolean m1253() {
      int var17 = 487007557;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -398906840) {
         var17 = 1504972113;
         int var4 = 36;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -845124982) {
            var17 = 62723929;

            label112:
            while (true) {
               byte var2 = (byte)(62723956 ^ var17);
               if (var4 >= var2) {
                  var17 = m1265(var17, 1537296293);
                  return (boolean)((byte)(1478250748 ^ var17));
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 501791432) {
                  break;
               }

               var17 ^= 1280449444;
               Container var12 = mc.thePlayer.inventoryContainer;
               ItemStack var14 = var12.getSlot(var4).getStack();
               if (this.m1260(var14) != (1341066493 ^ var17)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 2138597354) {
                     var17 = 1928843086 ^ var17;
                     return (boolean)((byte)(1025033138 ^ var17));
                  }
                  break;
               }

               label102:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                     case 182412997:
                        var17 ^= 866776209;
                        break label102;
                     case 273638478:
                        break;
                     case 1838793559:
                     default:
                        break label112;
                     case 2005788492:
                        break label102;
                  }
               }

               var4 += 2085025901 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -499661981) {
                  break;
               }

               var17 = 109059506 ^ var17;

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17) != 232859544) {
                     throw null;
                  }

                  throw new RuntimeException();
               } catch (RuntimeException var18) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var17)) {
                     case -701026573:
                        var17 = 1924334913 ^ var17;
                        break;
                     case -221661048:
                        var17 = m1265(var17, 372037518);
                        break;
                     default:
                        throw new RuntimeException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1135543544) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1135543544) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != (534408382 ^ var17));

                     int var10000 = 923811257 ^ var17;
                     throw new IllegalAccessException("double");
                  }

                  var17 = 197720006 ^ var17;
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1058895902) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (983052417 ^ var17)) {
            int var23 = 335453851 ^ var17;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -499661981 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (736396236 ^ var17)) {
               var23 = 1022353691 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -845124982 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1602322589 ^ var17)) {
                  var23 = 1089496585 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -701026573 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1740902107 ^ var17)) {
                     var23 = 1378006502 ^ var17;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -389669479 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (511808794 ^ var17)) {
                        var23 = 1940449118 ^ var17;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 2138597354 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (2055588772 ^ var17)) {
                           var23 = 1643947740 ^ var17;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -398906840 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (2056686751 ^ var17)) {
                              var23 = 659586745 ^ var17;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -221661048 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1297530489 ^ var17)) {
                                 var23 = 887592214 ^ var17;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 501791432 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1036319434 ^ var17)) {
                                    var23 = 292230359 ^ var17;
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
   }

   private boolean m1254() {
      int var19;
      label114: {
         var19 = 2099042905;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -387525941) {
            var19 = 1643485934;
            int var4 = 36;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 262985587) {
               var19 = 2013814595;

               while (true) {
                  byte var2 = (byte)(2013814638 ^ var19);
                  if (var4 >= var2) {
                     var19 = 661375700 ^ var19;
                     return (boolean)((byte)(1600361879 ^ var19));
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1069352421) {
                     break;
                  }

                  var19 = 1508423596 ^ var19;
                  Container var12 = mc.thePlayer.inventoryContainer;
                  ItemStack var14 = var12.getSlot(var4).getStack();
                  if (this.m1261(var14) != (568387823 ^ var19)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 252135289) {
                        var19 = 53592854 ^ var19;
                        return (boolean)((byte)(584133624 ^ var19));
                     }
                     break label114;
                  }

                  var19 = 1217634713 ^ var19;
                  var4 += 1769163127 ^ var19;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1268403123) {
                     break;
                  }

                  var19 = m1265(var19, 1054389990);

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19) != 165505164) {
                        throw null;
                     }

                     throw new RuntimeException();
                  } catch (RuntimeException var18) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var19)) {
                        case -1117782910:
                           var19 = 129293820 ^ var19;
                           break;
                        case 944455698:
                           var19 = 387336814 ^ var19;
                           break;
                        default:
                           throw new IOException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -2131160222) {
                        break label114;
                     }

                     var19 = 672628015 ^ var19;
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1069352421) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (993837009 ^ var19)) {
               int var26 = 1033730632 ^ var19;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -82006854 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1178398385 ^ var19)) {
                  var26 = 1873984581 ^ var19;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 944455698 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1794366301 ^ var19)) {
                     var26 = 1222530524 ^ var19;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -387525941 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1900239156 ^ var19)) {
                        var26 = 843241368 ^ var19;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 1268403123 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (609367340 ^ var19)) {
                           var26 = 1287371639 ^ var19;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 262985587 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1502797709 ^ var19)) {
                              var26 = 1531969716 ^ var19;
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
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -2131160222) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (408987268 ^ var19)) {
            int var10000 = 557744416 ^ var19;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 378101705 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1484950115 ^ var19)) {
               var10000 = 309589690 ^ var19;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 252135289 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (191573380 ^ var19)) {
                  var10000 = 1686682133 ^ var19;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1117782910 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1487398708 ^ var19)) {
                     var10000 = 2111363404 ^ var19;
                     throw new IOException("double");
                  }
               }
            }
         }
      }
   }

   private int m1255() {
      int var26;
      label202: {
         label201: {
            label200: {
               label199: {
                  label211: {
                     var26 = 1068002841;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -45911863) {
                        var26 = 2094047911;
                        int var3 = 0;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -427485893) {
                           break label211;
                        }

                        var26 = 196643161;
                        int var4 = 0;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1573145288) {
                           break label199;
                        }

                        var26 = 1147874724;

                        label196:
                        while (true) {
                           byte var2 = (byte)(1147874697 ^ var26);
                           if (var4 >= var2) {
                              int var38 = 1344851208 ^ var26;
                              return var3;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 593063202) {
                              break label200;
                           }

                           var26 = 1897362256 ^ var26;
                           Container var10 = mc.thePlayer.inventoryContainer;
                           ItemStack var5 = var10.getSlot(var4).getStack();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1411188831) {
                              break label199;
                           }

                           label207: {
                              var26 = 1251088054 ^ var26;
                              if (this.m1260(var5) == (2146322498 ^ var26)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -9289197) {
                                    break label201;
                                 }

                                 var26 ^= 1111175362;
                                 if (this.m1260(var5) == (1037400192 ^ var26)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -290733055) {
                                       break label202;
                                    }

                                    var26 ^= 930624391;
                                    if (this.m1261(var5) == (179129095 ^ var26)) {
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var26)) {
                                             case 78629872:
                                                var26 ^= 928559120;
                                                break label207;
                                             case 210442719:
                                             default:
                                                break label202;
                                             case 685561590:
                                                break;
                                             case 1649228502:
                                                break label207;
                                          }
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1433032760) {
                                       break label200;
                                    }

                                    var26 ^= 156666124;
                                 } else {
                                    label146:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var26)) {
                                          case 54595216:
                                             break label146;
                                          case 130917549:
                                             var26 ^= 1043249803;
                                             break label146;
                                          case 674759434:
                                             break;
                                          case 882558085:
                                          default:
                                             break label201;
                                       }
                                    }
                                 }
                              } else {
                                 label184:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var26)) {
                                       case 40007124:
                                       default:
                                          break label211;
                                       case 131978257:
                                          var26 ^= 2081786441;
                                          break label184;
                                       case 1240486027:
                                          break;
                                       case 1516350847:
                                          break label184;
                                    }
                                 }
                              }

                              var3 += 66830858 ^ var26;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 534646872) {
                                 break label200;
                              }

                              var26 ^= 1041119516;
                           }

                           var4 += 1039530774 ^ var26;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -273688391) {
                              break;
                           }

                           var26 = m1265(var26, 375517711);

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var26) != 74381834) {
                                 throw null;
                              }

                              throw new RuntimeException();
                           } catch (RuntimeException var27) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var26)) {
                                 case -1636034224:
                                    var26 = 1010061324 ^ var26;
                                    break;
                                 case 1554008257:
                                    var26 = m1265(var26, 74439230);
                                    break;
                                 default:
                                    throw new IllegalAccessException("Error in hash");
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 2145294641) {
                                 break label200;
                              }

                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var26)) {
                                    case 6686723:
                                       break;
                                    case 185764665:
                                       continue label196;
                                    case 217564898:
                                       var26 ^= 1804664450;
                                       continue label196;
                                    case 1550677404:
                                    default:
                                       break label200;
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -273688391) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (831728893 ^ var26)) {
                           int var32 = 911695783 ^ var26;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -45911863 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (637394615 ^ var26)) {
                              var32 = 2138921459 ^ var26;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1575025312) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1986093478 ^ var26)) {
                        int var41 = 1785682269 ^ var26;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -427485893 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1709190901 ^ var26)) {
                           var41 = 1896633066 ^ var26;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1411188831) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (352255303 ^ var26)) {
                     int var39 = 640072626 ^ var26;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1573145288 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (220795016 ^ var26)) {
                        var39 = 2077629521 ^ var26;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 2145294641) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (649087305 ^ var26)) {
                  int var34 = 277299946 ^ var26;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1433032760 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (755753703 ^ var26)) {
                     var34 = 162333805 ^ var26;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 534646872 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1211957122 ^ var26)) {
                        var34 = 1231559608 ^ var26;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 593063202 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1305586924 ^ var26)) {
                           var34 = 1498388230 ^ var26;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1554008257) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1004693896 ^ var26)) {
               int var30 = 586414578 ^ var26;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -9289197 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1338904503 ^ var26)) {
                  var30 = 2085392993 ^ var26;
                  throw new IOException("double");
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -290733055) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != (949430695 ^ var26));

      int var10000 = 1866543767 ^ var26;
      throw new RuntimeException("double");
   }

   private void m1256() {
      int var42;
      label385: {
         label349: {
            label348: {
               label347: {
                  label346: {
                     var42 = 142114688;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1136917504) {
                        var42 = 2074473282;
                        if (mc.currentScreen instanceof GuiChest) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -584082925) {
                              return;
                           }
                           break label385;
                        }

                        var42 = m1265(var42, 1545220198);
                        int var7 = (byte)(666878765 ^ var42);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1040062753) {
                           break label346;
                        }

                        var42 ^= 1581873760;

                        label343:
                        while (true) {
                           byte var2 = (byte)(2046212448 ^ var42);
                           if (var7 >= var2) {
                              int var68 = 1358151068 ^ var42;
                              return;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -810169821) {
                              break label347;
                           }

                           var42 = 210258170 ^ var42;
                           Container var15 = mc.thePlayer.inventoryContainer;
                           ItemStack var8 = var15.getSlot(var7).getStack();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1409839629) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1409839629) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (628340726 ^ var42));

                              int var65 = 1030337596 ^ var42;
                              throw new IOException("double");
                           }

                           var42 = 773523950 ^ var42;
                           if (var8 == null) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -617627006) {
                                 break label385;
                              }

                              var42 ^= 1226091836;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1819628704) {
                                 break label385;
                              }

                              var42 = m1265(var42, 1381141649);

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42) != 205862521) {
                                    throw null;
                                 }

                                 throw new IllegalAccessException();
                              } catch (IllegalAccessException var39) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                                    case 18796522:
                                       var42 = 394066998 ^ var42;
                                       break;
                                    case 1376476569:
                                       var42 = 2099138168 ^ var42;
                                       break;
                                    default:
                                       throw new IOException("Error in hash");
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1158074790) {
                                 break label347;
                              }

                              label327:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                                    case 155717222:
                                       var42 ^= 888833264;
                                    case 797048348:
                                       break label327;
                                    case 868444213:
                                       break;
                                    case 1568820778:
                                    default:
                                       break label343;
                                 }
                              }
                           } else {
                              label363: {
                                 var42 = 1553173175 ^ var42;
                                 if (this.f1475.isEnabled() == (133591783 ^ var42)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1068734264) {
                                       break label348;
                                    }

                                    var42 ^= 636794318;
                                    String var23 = var8.getDisplayName();
                                    String var31 = uuwglzmasu(m1263(), m1262(), var42);
                                    if (var23.contains(var31) != (570607401 ^ var42)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 269891913) {
                                          break label348;
                                       }

                                       var42 = 617235202 ^ var42;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 910434648) {
                                          break label349;
                                       }

                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                                             case 106691872:
                                                var42 ^= 2136624698;
                                             case 923367522:
                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42) != 193732114) {
                                                      throw null;
                                                   }

                                                   throw new IOException();
                                                } catch (IOException var40) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                                                      case -862564213:
                                                         var42 = 2096691255 ^ var42;
                                                         break;
                                                      case 2145943257:
                                                         var42 = m1265(var42, 714554877);
                                                         break;
                                                      default:
                                                         throw new RuntimeException("Error in hash");
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 726765872) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 726765872) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (520890336 ^ var42));

                                                      int var10000 = 1097122185 ^ var42;
                                                      throw new RuntimeException("double");
                                                   }

                                                   var42 = m1265(var42, 1724879645);
                                                   break label363;
                                                }
                                             case 998383907:
                                             default:
                                                break label349;
                                             case 1906112434:
                                          }
                                       }
                                    }

                                    label337:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                                          case 31802333:
                                             var42 ^= 936465843;
                                          case 820856901:
                                             break label337;
                                          case 966062158:
                                          default:
                                             break label346;
                                          case 1420168019:
                                       }
                                    }
                                 } else {
                                    var42 ^= 304472189;
                                 }

                                 if (this.m1259(var8) != (366187162 ^ var42)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1365470000) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1365470000) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (1960608664 ^ var42));

                                       int var61 = 1229240919 ^ var42;
                                       throw new IOException("double");
                                    }

                                    var42 = 435376842 ^ var42;
                                    PlayerControllerMP var28 = mc.playerController;
                                    byte var33 = (byte)(203472976 ^ var42);
                                    byte var4 = (byte)(203472982 ^ var42);
                                    byte var5 = (byte)(203472978 ^ var42);
                                    EntityPlayerSP var34 = mc.thePlayer;
                                    var28.windowClick(var33, var7, var4, var5, var34);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1627783808) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1627783808) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (1817408102 ^ var42));

                                       int var60 = 1151723640 ^ var42;
                                       throw new IllegalAccessException("double");
                                    }

                                    var42 = 958081244 ^ var42;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1444985759) {
                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1210590913) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1337520954 ^ var42)) {
                                             int var58 = 768548901 ^ var42;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1444985759
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (120940420 ^ var42)) {
                                                var58 = 2071081162 ^ var42;
                                                throw new IllegalAccessException("double");
                                             }
                                          }
                                       }
                                    }

                                    var42 = 1015376032 ^ var42;

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42) != 48304619) {
                                          throw null;
                                       }

                                       throw new IOException();
                                    } catch (IOException var38) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                                          case -2063581583:
                                             var42 = 504766185 ^ var42;
                                             break;
                                          case 1307836768:
                                             var42 = 654874891 ^ var42;
                                             break;
                                          default:
                                             throw new IOException("Error in hash");
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1974520121) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1974520121) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (2106451251 ^ var42));

                                          int var57 = 1844940354 ^ var42;
                                          throw new IOException("double");
                                       }

                                       m1265(var42, 129179135);
                                       return;
                                    }
                                 }

                                 var42 = m1265(var42, 1987457953);
                              }
                           }

                           var7 += 1671799098 ^ var42;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 489490907) {
                              break label346;
                           }

                           var42 = m1265(var42, 1876064102);

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42) != 136848163) {
                                 throw null;
                              }

                              throw new RuntimeException();
                           } catch (RuntimeException var41) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                                 case -972588423:
                                    var42 = m1265(var42, 1393374060);
                                    break;
                                 case 1673442024:
                                    var42 = m1265(var42, 1740245630);
                                    break;
                                 default:
                                    throw new RuntimeException("Error in hash");
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1584324891) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1584324891) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (631331837 ^ var42));

                                 int var64 = 1427331671 ^ var42;
                                 throw new IllegalAccessException("double");
                              }

                              var42 = 305882471 ^ var42;
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1136917504) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1776144578 ^ var42)) {
                           int var62 = 1059397699 ^ var42;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -2063581583 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (542679674 ^ var42)) {
                              var62 = 1186493354 ^ var42;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 2145943257) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (129199360 ^ var42)) {
                        int var69 = 1936452900 ^ var42;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 489490907 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (478809573 ^ var42)) {
                           var69 = 2052918649 ^ var42;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1040062753 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1744680248 ^ var42)) {
                              var69 = 1744204311 ^ var42;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -810169821) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1929906201 ^ var42)) {
                     int var66 = 854771388 ^ var42;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1158074790 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1751013973 ^ var42)) {
                        var66 = 1733732038 ^ var42;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 269891913) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1212772367 ^ var42)) {
                  int var54 = 901054745 ^ var42;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1068734264 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (393861027 ^ var42)) {
                     var54 = 179402615 ^ var42;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 18796522 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (664030076 ^ var42)) {
                        var54 = 798149099 ^ var42;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 910434648) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (793795861 ^ var42));

         int var53 = 1991967998 ^ var42;
         throw new IllegalAccessException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -584082925) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1283422711 ^ var42)) {
            int var72 = 1803597233 ^ var42;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1819628704 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1564383103 ^ var42)) {
               var72 = 1233835208 ^ var42;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -617627006 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1384996008 ^ var42)) {
                  var72 = 1473505726 ^ var42;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   private void m1257() {
      int var29;
      label231: {
         var29 = 803448692;
         label175:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 2132622241) {
            var29 = 2136558318;
            if (mc.currentScreen instanceof GuiChest) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -87402637) {
                  return;
               }
               break label231;
            }

            label219:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                  case 113081972:
                     var29 = 244520046;
                     break label219;
                  case 400481492:
                     break;
                  case 1496869818:
                     break label219;
                  case 2035037210:
                  default:
                     break label175;
               }
            }

            int var7 = (byte)(244520039 ^ var29);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1956160368) {
               break label231;
            }

            var29 ^= 1701927386;

            label212:
            while (true) {
               byte var2 = (byte)(1809993104 ^ var29);
               if (var7 >= var2) {
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                        case 17177966:
                           int var36 = 1330365495 ^ var29;
                           return;
                        case 98561001:
                        default:
                           break label231;
                        case 855561740:
                           return;
                        case 1357631491:
                     }
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1595043235) {
                  break label231;
               }

               var29 ^= 1704684812;
               Container var15 = mc.thePlayer.inventoryContainer;
               ItemStack var8 = var15.getSlot(var7).getStack();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1942554048) {
                  break label231;
               }

               var29 ^= 1099890028;
               if (this.m1260(var8) != (1341644244 ^ var29)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 2143219362) {
                     break label231;
                  }

                  var29 ^= 2077789569;
                  PlayerControllerMP var21 = mc.playerController;
                  byte var25 = (byte)(875515989 ^ var29);
                  byte var4 = (byte)(875515987 ^ var29);
                  byte var5 = (byte)(875515991 ^ var29);
                  EntityPlayerSP var26 = mc.thePlayer;
                  var21.windowClick(var25, var7, var4, var5, var26);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1585806679) {
                     break label231;
                  }

                  var29 ^= 310260904;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 847980521) {
                     break label231;
                  }

                  label183:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                        case 171808251:
                           var29 ^= 1676667164;
                           break label183;
                        case 272577814:
                           break;
                        case 437805627:
                        default:
                           break label212;
                        case 1692950439:
                           break label183;
                     }
                  }

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29) != 119633757) {
                        throw null;
                     }

                     throw new RuntimeException();
                  } catch (RuntimeException var30) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var29)) {
                        case 770993930:
                           var29 ^= 1405103360;
                           break;
                        case 1252062601:
                           var29 = m1265(var29, 1059765840);
                           break;
                        default:
                           throw new RuntimeException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1275787512) {
                     break label231;
                  }

                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                        case 194331085:
                           int var35 = 852961634 ^ var29;
                           return;
                        case 274350649:
                           break;
                        case 491110881:
                           return;
                        case 942501256:
                        default:
                           break label231;
                     }
                  }
               }

               label202:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                     case 84919720:
                        break;
                     case 183530045:
                        var29 ^= 1821447028;
                        break label202;
                     case 276766176:
                     default:
                        break label231;
                     case 1843561837:
                        break label202;
                  }
               }

               var7 += 593940129 ^ var29;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 456553729) {
                  break;
               }

               label195:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                     case 77009712:
                        var29 ^= 228927248;
                        break label195;
                     case 318199498:
                        break;
                     case 1184883898:
                        break label195;
                     case 1430936612:
                     default:
                        break label212;
                  }
               }

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29) != 177977862) {
                     throw null;
                  }

                  throw new IOException();
               } catch (IOException var31) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var29)) {
                     case 511566763:
                        var29 = m1265(var29, 1285161450);
                        break;
                     case 1981762945:
                        var29 ^= 26629167;
                        break;
                     default:
                        throw new IllegalAccessException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 2058218745) {
                     break label231;
                  }

                  var29 = m1265(var29, 1152905259);
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 2132622241) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1645479511 ^ var29)) {
               int var10000 = 1807327035 ^ var29;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 456553729 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1970529832 ^ var29)) {
                  var10000 = 1859762175 ^ var29;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 770993930 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1453078286 ^ var29)) {
                     var10000 = 649023297 ^ var29;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 625757209 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (223549225 ^ var29)) {
                        var10000 = 279717180 ^ var29;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1595043235) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (249554790 ^ var29)) {
            int var37 = 531351829 ^ var29;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1585806679 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (469349298 ^ var29)) {
               var37 = 2003897493 ^ var29;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1252062601 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (822943835 ^ var29)) {
                  var37 = 1246956983 ^ var29;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 511566763 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (782404589 ^ var29)) {
                     var37 = 1978373491 ^ var29;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1942554048 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1959336905 ^ var29)) {
                        var37 = 692613949 ^ var29;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1308460203 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (787015158 ^ var29)) {
                           var37 = 273252054 ^ var29;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -87402637 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (632688326 ^ var29)) {
                              var37 = 241085385 ^ var29;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1956160368 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (607462194 ^ var29)) {
                                 var37 = 1582104344 ^ var29;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1981762945 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (396976463 ^ var29)) {
                                    var37 = 886852201 ^ var29;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1275787512
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (857319305 ^ var29)) {
                                       var37 = 479713609 ^ var29;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 847980521
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1737392269 ^ var29)) {
                                          var37 = 1229280837 ^ var29;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 2058218745
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (45416533 ^ var29)) {
                                             var37 = 1859728284 ^ var29;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 2143219362
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1224170035 ^ var29)) {
                                                var37 = 35563025 ^ var29;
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
               }
            }
         }
      }
   }

   private void m1258() {
      int var32;
      label236: {
         var32 = 453464460;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -667251616) {
            var32 = 1573303344;
            if (mc.currentScreen instanceof GuiChest) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -298475134) {
                  return;
               }
               break label236;
            }

            label221:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var32)) {
                  case 95461595:
                     var32 = 1693924084;
                     break label221;
                  case 222126122:
                     break;
                  case 378282672:
                     break label221;
                  case 1192479600:
                  default:
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1995040504) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 649912906);

                     throw new IOException("double");
               }
            }

            int var7 = (byte)(1693924093 ^ var32);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 666490787) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 666490787) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != (432440131 ^ var32));

               int var47 = 2050549104 ^ var32;
               throw new RuntimeException("double");
            }

            var32 ^= 635798780;

            while (true) {
               byte var2 = (byte)(1091747372 ^ var32);
               if (var7 >= var2) {
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var32)) {
                        case 236196157:
                           int var46 = 350256976 ^ var32;
                           return;
                        case 1287815539:
                           return;
                        case 1480330606:
                           break;
                        case 1841493040:
                        default:
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1349121342) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != (130001028 ^ var32));

                           int var45 = 116694553 ^ var32;
                           throw new RuntimeException("double");
                     }
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 144044098) {
                  break label236;
               }

               var32 ^= 1998755232;
               Container var15 = mc.thePlayer.inventoryContainer;
               ItemStack var8 = var15.getSlot(var7).getStack();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1316922047) {
                  break label236;
               }

               var32 = 1297922722 ^ var32;
               if (this.m1261(var8) != (2070712586 ^ var32)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -614168493) {
                     var32 = 1288369606 ^ var32;
                     PlayerControllerMP var21 = mc.playerController;
                     byte var25 = (byte)(933651660 ^ var32);
                     byte var4 = (byte)(933651658 ^ var32);
                     byte var5 = (byte)(933651662 ^ var32);
                     EntityPlayerSP var26 = mc.thePlayer;
                     var21.windowClick(var25, var7, var4, var5, var26);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1120721311) {
                        var32 = 1334986473 ^ var32;
                        label176:
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1046408917) {
                           label182:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var32)) {
                                 case 23343481:
                                    break;
                                 case 149256723:
                                    var32 ^= 1826128811;
                                 case 462070397:
                                    break label182;
                                 case 666714424:
                                 default:
                                    break label176;
                              }
                           }

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var32) != 143289839) {
                                 throw null;
                              }

                              throw new IOException();
                           } catch (IOException var30) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var32)) {
                                 case -1486549904:
                                    var32 = m1265(var32, 1160651449);
                                    break;
                                 case -723541549:
                                    var32 = 727283469 ^ var32;
                                    break;
                                 default:
                                    throw new IOException("Error in hash");
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1911285318) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1911285318) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != (354171084 ^ var32));

                                 int var44 = 1440364837 ^ var32;
                                 throw new IllegalAccessException("double");
                              }

                              int var43 = 70271599 ^ var32;
                              return;
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1046408917) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != (745949399 ^ var32));

                        int var42 = 1586064479 ^ var32;
                        throw new IllegalAccessException("double");
                     }
                     break label236;
                  }
                  break;
               }

               var32 = 122800411 ^ var32;
               var7 += 2084395024 ^ var32;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -504708981) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -504708981) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != (1222514608 ^ var32));

                  int var39 = 1394295549 ^ var32;
                  throw new IOException("double");
               }

               var32 = 1830787888 ^ var32;

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var32) != 20138797) {
                     throw null;
                  }

                  throw new RuntimeException();
               } catch (RuntimeException var31) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var32)) {
                     case -1995040504:
                        var32 = 1991680602 ^ var32;
                        break;
                     case 554176216:
                        var32 = m1265(var32, 1672831136);
                        break;
                     default:
                        throw new RuntimeException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1017318363) {
                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 554176216) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (572027781 ^ var32)) {
                           int var10000 = 371849404 ^ var32;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 1017318363 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (759223173 ^ var32)) {
                              var10000 = 394058647 ^ var32;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  var32 = m1265(var32, 646373235);
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -667251616) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (325127902 ^ var32)) {
               int var40 = 2126541942 ^ var32;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -614168493 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (223545217 ^ var32)) {
                  var40 = 976299552 ^ var32;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -298475134) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (581509 ^ var32)) {
            int var48 = 1592229309 ^ var32;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 144044098 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1941074975 ^ var32)) {
               var48 = 919960100 ^ var32;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1120721311 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (68990118 ^ var32)) {
                  var48 = 745370405 ^ var32;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1316922047 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (337310072 ^ var32)) {
                     var48 = 490988996 ^ var32;
                     throw new IOException();
                  }
               }
            }
         }
      }
   }

   private boolean m1259(ItemStack var1) {
      int var42 = 1769461279;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1270788347) {
         var42 = 1416673671;
         if (var1 != null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1551512518) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1551512518) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 2141081822);

               throw new IOException("double");
            }

            var42 = 1981044933;
            if (!(var1.getItem() instanceof ItemPotion)) {
               var42 = m1265(var42, 1243103974);
            } else {
               label192:
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1331509717) {
                  var42 = 1805167710;
                  if (!this.f1475.isEnabled()) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1556439795) {
                        break label192;
                     }

                     var42 = 1415817753;
                     String var13 = var1.getDisplayName();
                     String var3 = uuwglzmasu(m1264(), m1262(), var42);
                     if (var13.contains(var3)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1558359862) {
                           return false;
                        }
                        break label192;
                     }

                     var42 = 2140989966;
                  } else {
                     var42 = 2140989966;
                  }

                  if (ItemPotion.isSplash(var1.getItemDamage()) == (2140989966 ^ var42)) {
                     var42 = 1133572141 ^ var42;
                     return (boolean)((byte)(1007426083 ^ var42));
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -51949453) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -51949453) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (1990527657 ^ var42));

                     int var64 = 1899052404 ^ var42;
                     throw new RuntimeException("double");
                  }

                  var42 = 1652919776 ^ var42;
                  ItemPotion var21 = (ItemPotion)var1.getItem();
                  Iterator var4 = var21.getEffects(var1).iterator();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -389333136) {
                     var42 = 1146542822 ^ var42;

                     while (var4.hasNext() != (1498397960 ^ var42)) {
                        label176:
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -897718206) {
                           var42 = 1043425827 ^ var42;
                           PotionEffect var5 = (PotionEffect)var4.next();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1006025051) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1006025051) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (1328017423 ^ var42));

                              int var63 = 693702195 ^ var42;
                              throw new IllegalAccessException("double");
                           }

                           var42 = 1207489695 ^ var42;
                           int var30 = var5.getPotionID();
                           int var37 = Potion.moveSpeed.id;
                           if (var30 == var37) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 70262177) {
                                 break label176;
                              }

                              var42 = 1372028101 ^ var42;
                              int var32 = var5.getPotionID();
                              int var39 = Potion.jump.id;
                              if (var32 != var39) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1978926197) {
                                    var42 = 2080575160 ^ var42;
                                    return (boolean)((byte)(222458312 ^ var42));
                                 }

                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1978926197) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (1568418531 ^ var42));

                                 int var58 = 519557700 ^ var42;
                                 throw new IllegalAccessException("double");
                              }

                              var42 = 1575136674 ^ var42;
                           } else {
                              var42 = m1265(var42, 203805031);
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1696503449) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1696503449) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (1341138997 ^ var42));

                              int var62 = 450000711 ^ var42;
                              throw new IOException("double");
                           }

                           var42 = m1265(var42, 1367454508);

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42) != 41083132) {
                                 throw null;
                              }

                              throw new RuntimeException();
                           } catch (RuntimeException var43) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                                 case -773138608:
                                    var42 = 1778602209 ^ var42;
                                    break;
                                 case -384626693:
                                    var42 = m1265(var42, 219966452);
                                    break;
                                 default:
                                    throw new RuntimeException("Error in hash");
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -2114957221) {
                                 var42 ^= 695318275;
                                 continue;
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -2114957221) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1106318335 ^ var42)) {
                              int var59 = 1752541784 ^ var42;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 70262177 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (884684621 ^ var42)) {
                                 var59 = 298903000 ^ var42;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -897718206 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1112886224 ^ var42)
                                    )
                                  {
                                    var59 = 1714556597 ^ var42;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }
                     }

                     var42 = m1265(var42, 1698932523);
                     return (boolean)((byte)(1007426083 ^ var42));
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1556439795) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (764411112 ^ var42)) {
                     int var10000 = 67720171 ^ var42;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -389333136 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (710467402 ^ var42)) {
                        var10000 = 363701883 ^ var42;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1779666504 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (700996610 ^ var42)) {
                           var10000 = 191500264 ^ var42;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1558359862 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (666607893 ^ var42)) {
                              var10000 = 405791027 ^ var42;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1331509717 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1342744858 ^ var42)) {
                                 var10000 = 1169627510 ^ var42;
                                 throw new RuntimeException();
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            var42 = 1007426083;
         }

         return (boolean)((byte)(1007426083 ^ var42));
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1270788347) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 1490090444);

         throw new RuntimeException("double");
      }
   }

   private boolean m1260(ItemStack var1) {
      int var30 = 638238540;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 810941025) {
         var30 = 1506371905;
         if (var1 == null) {
            var30 = 868028743;
            return (boolean)((byte)(868028743 ^ var30));
         } else {
            label177: {
               label208: {
                  label175: {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -833926646) {
                        var30 = 1549830069;
                        if (!(var1.getItem() instanceof ItemPotion)) {
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30)) {
                                 case 50027150:
                                    var30 = 868028743;
                                    return (boolean)((byte)(868028743 ^ var30));
                                 case 363192489:
                                    return (boolean)((byte)(868028743 ^ var30));
                                 case 700465261:
                                    break;
                                 case 1340679843:
                                 default:
                                    break label175;
                              }
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -486261334) {
                           break label208;
                        }

                        var30 = 57136246;
                        if (!ItemPotion.isSplash(var1.getItemDamage())) {
                           var30 = m1265(var30, 819643697);
                           return (boolean)((byte)(868028743 ^ var30));
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 457089968) {
                           break label177;
                        }

                        var30 = 202301602;
                        ItemPotion var14 = (ItemPotion)var1.getItem();
                        Iterator var4 = var14.getEffects(var1).iterator();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1618412816) {
                           for (var30 = 739417754; var4.hasNext() != (739417754 ^ var30); var30 = m1265(var30, 1788871211)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1620374737) {
                                 break label208;
                              }

                              var30 = 760272528 ^ var30;
                              PotionEffect var5 = (PotionEffect)var4.next();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 168968272) {
                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 168968272) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (680476837 ^ var30)) {
                                       int var41 = 1403734548 ^ var30;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -1627536869
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (487593682 ^ var30)) {
                                          var41 = 1275585055 ^ var30;
                                          throw new IOException("double");
                                       }
                                    }
                                 }
                              }

                              var30 = 779111567 ^ var30;
                              int var23 = var5.getPotionID();
                              int var27 = Potion.heal.id;
                              if (var23 == var27) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 2039489577) {
                                    var30 = 808956125 ^ var30;
                                    return (boolean)((byte)(520467545 ^ var30));
                                 }

                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 2039489577) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != (750729070 ^ var30));

                                 int var40 = 1842383214 ^ var30;
                                 throw new IOException("double");
                              }

                              var30 = 1645267565 ^ var30;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1763080002) {
                                 break label175;
                              }

                              label135:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30)) {
                                    case 91438531:
                                       var30 ^= 186144501;
                                    case 712627510:
                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30) != 135381122) {
                                             throw null;
                                          }

                                          throw new RuntimeException();
                                       } catch (RuntimeException var31) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var30)) {
                                             case -1627536869:
                                                var30 = m1265(var30, 896345330);
                                                break label135;
                                             case 836026602:
                                                var30 = m1265(var30, 8914092);
                                                break label135;
                                             default:
                                                throw new RuntimeException("Error in hash");
                                          }
                                       }
                                    case 1335629716:
                                       break;
                                    case 1952270626:
                                    default:
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 836026602) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != (1577238256 ^ var30));

                                       int var39 = 749252843 ^ var30;
                                       throw new IllegalAccessException("double");
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 898950538) {
                                 break label177;
                              }
                           }

                           var30 ^= 531599325;
                           return (boolean)((byte)(868028743 ^ var30));
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1618412816) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1130214758 ^ var30)) {
                           int var10000 = 1560251403 ^ var30;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -833926646 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1719728181 ^ var30)) {
                              var10000 = 626916309 ^ var30;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1763080002) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != (183904815 ^ var30));

                  int var47 = 1810363324 ^ var30;
                  throw new IOException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -486261334) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1076196260 ^ var30)) {
                     int var45 = 912095765 ^ var30;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1620374737 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (460579535 ^ var30)) {
                        var45 = 123559172 ^ var30;
                        throw new IOException();
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 457089968) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (975205803 ^ var30)) {
                  int var43 = 1878620447 ^ var30;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 898950538 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (863802294 ^ var30)) {
                     var43 = 318896017 ^ var30;
                     throw new IOException("double");
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 810941025) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1637889291);

         throw new IOException("double");
      }
   }

   private boolean m1261(ItemStack var1) {
      int var30;
      label175: {
         label190: {
            var30 = 232230889;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1857847112) {
               var30 = 457918497;
               if (var1 == null) {
                  var30 = 385087513;
                  return (boolean)((byte)(385087513 ^ var30));
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -631619320) {
                  break label190;
               }

               var30 = 1183331466;
               if (!(var1.getItem() instanceof ItemPotion)) {
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30)) {
                        case 20793278:
                           break;
                        case 145204035:
                           var30 = 385087513;
                           return (boolean)((byte)(385087513 ^ var30));
                        case 728222122:
                           return (boolean)((byte)(385087513 ^ var30));
                        case 882969824:
                        default:
                           break label175;
                     }
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 876717138) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 876717138) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1609170499);

                  throw new RuntimeException("double");
               }

               var30 = 574937965;
               if (!ItemPotion.isSplash(var1.getItemDamage())) {
                  var30 = m1265(var30, 884417396);
                  return (boolean)((byte)(385087513 ^ var30));
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 304536425) {
                  break label190;
               }

               var30 = 1661186377;
               ItemPotion var14 = (ItemPotion)var1.getItem();
               Iterator var4 = var14.getEffects(var1).iterator();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 404589131) {
                  break label190;
               }

               var30 = 1676248881;

               label171:
               while (true) {
                  if (var4.hasNext() == (1676248881 ^ var30)) {
                     var30 = m1265(var30, 1964670760);
                     return (boolean)((byte)(385087513 ^ var30));
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 525089163) {
                     break label175;
                  }

                  var30 = 2042640135 ^ var30;
                  PotionEffect var5 = (PotionEffect)var4.next();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -783449680) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -783449680) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != (759932436 ^ var30));

                     int var35 = 847810041 ^ var30;
                     throw new IOException("double");
                  }

                  var30 = 896066072 ^ var30;
                  int var24 = var5.getPotionID();
                  int var27 = Potion.regeneration.id;
                  if (var24 == var27) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 2047512945) {
                        var30 = 413294442 ^ var30;
                        return (boolean)((byte)(937626949 ^ var30));
                     }
                     break label190;
                  }

                  label167:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30)) {
                        case 193896568:
                           var30 ^= 23561821;
                        case 252419763:
                           break label167;
                        case 671870678:
                        default:
                           break label171;
                        case 1060735274:
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1899406233) {
                     break label175;
                  }

                  var30 = 1440270166 ^ var30;

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30) != 3948265) {
                        throw null;
                     }

                     throw new IllegalAccessException();
                  } catch (IllegalAccessException var31) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var30)) {
                        case -585762686:
                           var30 = 170822881 ^ var30;
                           break;
                        case -537880277:
                           var30 = 712122580 ^ var30;
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1939759222) {
                        break label190;
                     }

                     var30 = m1265(var30, 845526208);
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1857847112) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != (1066013852 ^ var30));

            int var10000 = 2043907938 ^ var30;
            throw new IOException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 2047512945) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1319695527 ^ var30)) {
               int var38 = 471030881 ^ var30;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -1939759222 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (2121769977 ^ var30)) {
                  var38 = 1786816002 ^ var30;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -537880277 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1946984083 ^ var30)) {
                     var38 = 469406951 ^ var30;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -1088919007 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1524054366 ^ var30)) {
                        var38 = 735931294 ^ var30;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 404589131 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1678613030 ^ var30)) {
                           var38 = 1642240195 ^ var30;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 304536425 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (2142921404 ^ var30)) {
                              var38 = 2123148974 ^ var30;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -631619320 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1791464675 ^ var30)) {
                                 var38 = 2004941738 ^ var30;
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
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 525089163) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (87992304 ^ var30)) {
            int var36 = 1720713116 ^ var30;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1899406233 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (818891658 ^ var30)) {
               var36 = 940967555 ^ var30;
               throw new RuntimeException("double");
            }
         }
      }
   }

   static {
      f1480[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1480[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
      f1480[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
      f1480[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
      f1480[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
      f1480[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
      f1480[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
      f1480[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
      f1480[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
      f1480[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
      f1480[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f1480[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f1480[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
      f1480[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
      f1480[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
      f1480[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
      f1480[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
      f1480[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
      f1480[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(234977997532476137L).nextInt();
      f1478 = -818626321 ^ var3;
   }

   public static String uuwglzmasu(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m1262() {
      return new byte[]{64, 85};
   }

   private static byte[] m1263() {
      return new byte[]{-117, -99, 112, 37, 112, 16, 116, 10, 113, 7};
   }

   private static byte[] m1264() {
      return new byte[]{-113, -98, 113, 38, 120, 22, 119, 13, 117, 1};
   }

   private static int m1265(int var0, int var1) {
      return var1 ^ var0;
   }
}
