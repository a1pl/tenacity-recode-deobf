package a.modules.impl.movement;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemFireball;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C239 extends C72 {
   private static final int f1374 = 4;
   private final C52 f1375;
   private final C52 f1376;
   private final C295 f1377;
   private int f1378;
   private double f1379;
   private float f1380;
   private int f1381;
   private int f1382;
   private boolean f1383;
   private final C311 f1384;
   private boolean f1385;
   private boolean f1386;
   private boolean f1387;
   private int f1388;
   private int f1389;
   private int f1390;
   private float f1391;
   private C73.BlockHandle f1392;
   private static int f1393;
   private transient int f1394;
   private static String[] f1395 = new String[19];

   @Override
   public void onMotionEvent(C108 var1) {
      int var189;
      label1069: {
         label1068: {
            label1141: {
               label1066: {
                  label1142: {
                     label1064: {
                        label1143: {
                           label1062: {
                              label1061: {
                                 label1060: {
                                    label1059: {
                                       label1058: {
                                          label1144: {
                                             label1145: {
                                                label1055: {
                                                   label1146: {
                                                      label1053: {
                                                         label1052: {
                                                            label1051: {
                                                               label1050: {
                                                                  label1095: {
                                                                     var189 = 255663307;
                                                                     label905:
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 2045306456) {
                                                                        var189 = 185525756;
                                                                        C52 var108 = this.f1375;
                                                                        String var4 = kqmhxpclmo(m1166(), m1162(), var189);
                                                                        String var145;
                                                                        if (var108.is(var4)) {
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1484206048) {
                                                                              break label1061;
                                                                           }

                                                                           var189 = 54672625;
                                                                           StringBuilder var142 = new StringBuilder();
                                                                           String var165 = kqmhxpclmo(m1169(), m1162(), var189);
                                                                           StringBuilder var143 = var142.append(var165);
                                                                           String var168 = this.f1376.getMode();
                                                                           var145 = var143.append(var168).toString();
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 437381000) {
                                                                              break label1061;
                                                                           }

                                                                           label1043:
                                                                           while (true) {
                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189)) {
                                                                                 case 51255907:
                                                                                    var189 = 690560898;
                                                                                    break label1043;
                                                                                 case 486197804:
                                                                                    break;
                                                                                 case 1726144743:
                                                                                 default:
                                                                                    break label1069;
                                                                                 case 1916322365:
                                                                                    break label1043;
                                                                              }
                                                                           }

                                                                           try {
                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189) != 264209442) {
                                                                                 throw null;
                                                                              }

                                                                              throw new IllegalAccessException();
                                                                           } catch (IllegalAccessException var198) {
                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var189)) {
                                                                                 case 1229519889:
                                                                                    var189 = m1180(var189, 93616585);
                                                                                    break;
                                                                                 case 1749895817:
                                                                                    var189 ^= 28626714;
                                                                                    break;
                                                                                 default:
                                                                                    throw new IllegalAccessException("Error in hash");
                                                                              }
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1709912665) {
                                                                              break label1060;
                                                                           }

                                                                           var189 ^= 473104450;
                                                                        } else {
                                                                           var189 = m1180(var189, 1113390197);
                                                                           var145 = this.f1375.getMode();
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1251003466) {
                                                                              break label1095;
                                                                           }

                                                                           var189 ^= 2044493696;
                                                                        }

                                                                        this.setSuffix(var145);
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -2072825783) {
                                                                           break label1050;
                                                                        }

                                                                        var189 ^= 114636998;
                                                                        C52 var17 = this.f1375;
                                                                        String var112 = kqmhxpclmo(m1170(), m1162(), var189);
                                                                        if (var17.is(var112) != (911957711 ^ var189)) {
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1294272903) {
                                                                              var189 = 135433595 ^ var189;
                                                                              this.m1154(var1);
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -229728863) {
                                                                                 int var281 = 1336656436 ^ var189;
                                                                                 return;
                                                                              }

                                                                              while (true) {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1308897895) {
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (967733638 ^ var189)) {
                                                                                    int var278 = 1001300858 ^ var189;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 527502611
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1195746827 ^ var189)) {
                                                                                       var278 = 1024892689 ^ var189;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -229728863
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1857333470 ^ var189)
                                                                                          )
                                                                                        {
                                                                                          var278 = 329275018 ^ var189;
                                                                                          throw new RuntimeException("double");
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }
                                                                           break label1142;
                                                                        }

                                                                        label1035:
                                                                        while (true) {
                                                                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189)) {
                                                                              case 156316138:
                                                                                 var189 ^= 338673046;
                                                                                 break label1035;
                                                                              case 394554523:
                                                                              default:
                                                                                 break label1051;
                                                                              case 1639392677:
                                                                                 break;
                                                                              case 2062455754:
                                                                                 break label1035;
                                                                           }
                                                                        }

                                                                        byte var14;
                                                                        String var13 = this.f1375.getMode();
                                                                        var14 = (byte)(-578085722 ^ var189);
                                                                        label1028:
                                                                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13.hashCode() ^ var189)) {
                                                                           case 27055210:
                                                                              var189 = m1180(var189, 440750921);
                                                                              String var114 = kqmhxpclmo(m1167(), m1162(), var189);
                                                                              if (var13.equals(var114) != (942780432 ^ var189)) {
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1047691135) {
                                                                                    break label1142;
                                                                                 }

                                                                                 var189 = 405415765 ^ var189;
                                                                                 var14 = (byte)(538679109 ^ var189);
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 14465577) {
                                                                                    do {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 14465577) {
                                                                                       }
                                                                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != (183301 ^ var189));

                                                                                    int var212 = 1330534726 ^ var189;
                                                                                    throw new RuntimeException("double");
                                                                                 }

                                                                                 var189 = 1271565552 ^ var189;

                                                                                 try {
                                                                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189) != 15027839) {
                                                                                       throw null;
                                                                                    }

                                                                                    throw new IllegalAccessException();
                                                                                 } catch (IllegalAccessException var196) {
                                                                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var189)) {
                                                                                       case -1308897895:
                                                                                          var189 = 1628881882 ^ var189;
                                                                                          break;
                                                                                       case 1586027947:
                                                                                          var189 = 1022927324 ^ var189;
                                                                                          break;
                                                                                       default:
                                                                                          throw new IllegalAccessException("Error in hash");
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1186081974) {
                                                                                       do {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1186081974) {
                                                                                          }
                                                                                       } while (
                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != (1087506249 ^ var189)
                                                                                       );

                                                                                       int var10000 = 1875498845 ^ var189;
                                                                                       throw new IllegalAccessException("double");
                                                                                    }

                                                                                    var189 = m1180(var189, 1668737641);
                                                                                 }
                                                                              } else {
                                                                                 var189 = 208592912 ^ var189;
                                                                              }
                                                                              break;
                                                                           case 46194555:
                                                                              var189 = 398159075 ^ var189;
                                                                              String var140 = kqmhxpclmo(m1168(), m1162(), var189);
                                                                              if (var13.equals(var140) != (902795194 ^ var189)) {
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1367573039) {
                                                                                    break label1141;
                                                                                 }

                                                                                 var189 = 708759510 ^ var189;
                                                                                 var14 = (byte)(535904366 ^ var189);
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -7732384) {
                                                                                    break label1146;
                                                                                 }

                                                                                 var189 = 732827756 ^ var189;
                                                                                 break;
                                                                              } else {
                                                                                 while (true) {
                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189)) {
                                                                                       case 138548151:
                                                                                          var189 ^= 26271674;
                                                                                       case 991214934:
                                                                                          break label1028;
                                                                                       case 1228479348:
                                                                                          break;
                                                                                       case 1777766595:
                                                                                       default:
                                                                                          break label1068;
                                                                                    }
                                                                                 }
                                                                              }
                                                                           case 46407080:
                                                                              label1019:
                                                                              while (true) {
                                                                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189)) {
                                                                                    case 46291464:
                                                                                       var189 ^= 1028228093;
                                                                                       break label1019;
                                                                                    case 248030546:
                                                                                    default:
                                                                                       break label1061;
                                                                                    case 288751716:
                                                                                       break;
                                                                                    case 1353552358:
                                                                                       break label1019;
                                                                                 }
                                                                              }

                                                                              String var141 = kqmhxpclmo(m1165(), m1162(), var189);
                                                                              if (var13.equals(var141) != (524116132 ^ var189)) {
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -102038240) {
                                                                                    break label1058;
                                                                                 }

                                                                                 var189 ^= 2007852368;
                                                                                 var14 = (byte)(1754269173 ^ var189);
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1149251491) {
                                                                                    break label1062;
                                                                                 }

                                                                                 var189 = 192816214 ^ var189;

                                                                                 try {
                                                                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189) != 27067079) {
                                                                                       throw null;
                                                                                    }

                                                                                    throw new IllegalAccessException();
                                                                                 } catch (IllegalAccessException var197) {
                                                                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var189)) {
                                                                                       case 143855297:
                                                                                          var189 = 76947041 ^ var189;
                                                                                          break;
                                                                                       case 527502611:
                                                                                          var189 = 1181376027 ^ var189;
                                                                                          break;
                                                                                       default:
                                                                                          throw new RuntimeException("Error in hash");
                                                                                    }
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 740556233) {
                                                                                    break label1146;
                                                                                 }

                                                                                 var189 = m1180(var189, 299577273);
                                                                              } else {
                                                                                 var189 = m1180(var189, 727855268);
                                                                              }
                                                                              break;
                                                                           default:
                                                                              var189 = 371962713 ^ var189;
                                                                        }

                                                                        label1012:
                                                                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14 ^ var189)) {
                                                                           case 91791196:
                                                                              var189 = 113507182 ^ var189;
                                                                              int var15 = this.getBowSlot();
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1796908175) {
                                                                                 break label1052;
                                                                              }

                                                                              var189 ^= 549947330;
                                                                              label1001:
                                                                              if (this.f1383 != (307965100 ^ var189)) {
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1831246496) {
                                                                                    break label1059;
                                                                                 }

                                                                                 var189 ^= 821822620;
                                                                                 if (mc.thePlayer.onGround != (581380144 ^ var189)) {
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 356073857) {
                                                                                       break label905;
                                                                                    }

                                                                                    var189 = 78820727 ^ var189;
                                                                                    C311 var38 = this.f1384;
                                                                                    if (var38.hasTimeElapsed(1000L) != (638950727 ^ var189)) {
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 816638521) {
                                                                                          break label1143;
                                                                                       }

                                                                                       var189 = 1263808464 ^ var189;
                                                                                       this.toggle();
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1779274939) {
                                                                                          break label1051;
                                                                                       }

                                                                                       var189 ^= 328265032;
                                                                                    } else {
                                                                                       var189 = m1180(var189, 1489289880);
                                                                                    }
                                                                                 } else {
                                                                                    label997:
                                                                                    while (true) {
                                                                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189)) {
                                                                                          case 52690810:
                                                                                             var189 ^= 1551267823;
                                                                                             break label997;
                                                                                          case 356606217:
                                                                                             break;
                                                                                          case 443163409:
                                                                                          default:
                                                                                             break label1095;
                                                                                          case 483969105:
                                                                                             break label997;
                                                                                       }
                                                                                    }
                                                                                 }

                                                                                 if (mc.thePlayer.onGround != (2127650783 ^ var189)) {
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -158662917) {
                                                                                       do {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -158662917) {
                                                                                          }
                                                                                       } while (
                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != (672909269 ^ var189)
                                                                                       );

                                                                                       int var232 = 518140662 ^ var189;
                                                                                       throw new RuntimeException("double");
                                                                                    }

                                                                                    var189 ^= 2090950429;
                                                                                    double var46 = mc.thePlayer.motionY;
                                                                                    double var289;
                                                                                    if (((var289 = var46 - 0.003) == 0.0 ? 0 : (var289 < 0.0 ? -1 : 1))
                                                                                       > (40894658 ^ var189)) {
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 327157264) {
                                                                                          break label1146;
                                                                                       }

                                                                                       var189 ^= 1696682769;
                                                                                       EntityPlayerSP var50 = mc.thePlayer;
                                                                                       var50.motionY = 0.575F;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 982163099) {
                                                                                          break label1052;
                                                                                       }

                                                                                       label984:
                                                                                       while (true) {
                                                                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189)) {
                                                                                             case 98394093:
                                                                                                break label984;
                                                                                             case 137229625:
                                                                                                var189 ^= 1901167838;
                                                                                                break label984;
                                                                                             case 799239227:
                                                                                             default:
                                                                                                break label1062;
                                                                                             case 1939565810:
                                                                                          }
                                                                                       }

                                                                                       try {
                                                                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189) != 178370217) {
                                                                                             throw null;
                                                                                          }

                                                                                          throw new IllegalAccessException();
                                                                                       } catch (IllegalAccessException var194) {
                                                                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var189)) {
                                                                                             case -1341736856:
                                                                                                var189 = 1915181315 ^ var189;
                                                                                                break;
                                                                                             case -330701150:
                                                                                                var189 = m1180(var189, 967750362);
                                                                                                break;
                                                                                             default:
                                                                                                throw new RuntimeException("Error in hash");
                                                                                          }
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 557609075) {
                                                                                          break label1143;
                                                                                       }

                                                                                       var189 = 60132475 ^ var189;
                                                                                       break label1001;
                                                                                    }

                                                                                    var189 ^= 919194298;
                                                                                 } else {
                                                                                    label818:
                                                                                    while (true) {
                                                                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189)) {
                                                                                          case 95803153:
                                                                                             var189 ^= 1248368039;
                                                                                             break label818;
                                                                                          case 594498746:
                                                                                          default:
                                                                                             break label1060;
                                                                                          case 1318961684:
                                                                                             break;
                                                                                          case 1843318860:
                                                                                             break label818;
                                                                                       }
                                                                                    }
                                                                                 }

                                                                                 double var71 = C287.getBaseMoveSpeed();
                                                                                 C287.setSpeed(var71 * 1.8);
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1513204799) {
                                                                                    break label1061;
                                                                                 }

                                                                                 var189 = 1393281037 ^ var189;
                                                                              } else {
                                                                                 var189 = 1978216153 ^ var189;
                                                                              }

                                                                              if (this.f1383 == (1739719285 ^ var189)) {
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1032852395) {
                                                                                    do {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1032852395) {
                                                                                       }
                                                                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != (1897396068 ^ var189));

                                                                                    int var264 = 1547240689 ^ var189;
                                                                                    throw new IllegalAccessException("double");
                                                                                 }

                                                                                 var189 = 862766166 ^ var189;
                                                                                 int var54 = this.f1382;
                                                                                 label965:
                                                                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var54 ^ var189)) {
                                                                                    case 74435328:
                                                                                       var189 = 706364914 ^ var189;
                                                                                       var1.setPitch(-89.93F);
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -165405045) {
                                                                                          break label1055;
                                                                                       }

                                                                                       var189 ^= 283977595;
                                                                                       double var149 = var1.getX();
                                                                                       double var176 = var1.getY();
                                                                                       double var181 = var1.getZ();
                                                                                       float var184 = var1.getYaw();
                                                                                       float var185 = this.f1380;
                                                                                       boolean var186 = var1.isOnGround();
                                                                                       C03PacketPlayer.C06PacketPlayerPosLook var56 = new C03PacketPlayer.C06PacketPlayerPosLook(
                                                                                          var149, var176, var181, var184, var185, var186
                                                                                       );
                                                                                       C73.sendPacketNoEvent(var56);
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1900881235) {
                                                                                          break label1051;
                                                                                       }

                                                                                       var189 ^= 1744955819;
                                                                                       C07PacketPlayerDigging.Action var151 = C07PacketPlayerDigging.Action.RELEASE_USE_ITEM;
                                                                                       byte var7 = (byte)(-103304450 ^ var189);
                                                                                       byte var183 = (byte)(-103304450 ^ var189);
                                                                                       byte var9 = (byte)(-103304450 ^ var189);
                                                                                       BlockPos var5 = new BlockPos((int)var7, (int)var183, (int)var9);
                                                                                       EnumFacing var178 = EnumFacing.DOWN;
                                                                                       C07PacketPlayerDigging var57 = new C07PacketPlayerDigging(
                                                                                          var151, var5, var178
                                                                                       );
                                                                                       C73.sendPacketNoEvent(var57);
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 826435592) {
                                                                                          break label1146;
                                                                                       }

                                                                                       var189 ^= 1600731003;
                                                                                       int var59 = this.f1381;
                                                                                       if (var59 != var15) {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -905194542) {
                                                                                             break label1144;
                                                                                          }

                                                                                          var189 ^= 1390100580;
                                                                                          C327.release(this);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1557254384) {
                                                                                             break label1146;
                                                                                          }

                                                                                          var189 ^= 519342761;
                                                                                          break;
                                                                                       } else {
                                                                                          while (true) {
                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189)) {
                                                                                                case 7435369:
                                                                                                   break label965;
                                                                                                case 143367612:
                                                                                                   break;
                                                                                                case 216957965:
                                                                                                   var189 ^= 1278200525;
                                                                                                   break label965;
                                                                                                case 1613565900:
                                                                                                default:
                                                                                                   break label1145;
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    case 74435389:
                                                                                       var189 = m1180(var189, 1268585753);
                                                                                       int var67 = this.f1381;
                                                                                       if (var67 != var15) {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -98657840) {
                                                                                             break label1058;
                                                                                          }

                                                                                          var189 ^= 1959071261;
                                                                                          byte var153 = (byte)(1804000539 ^ var189);
                                                                                          C327.selectSilent(this, var15, var153);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1547102523) {
                                                                                             break label905;
                                                                                          }

                                                                                          var189 ^= 1803094738;
                                                                                       } else {
                                                                                          label962:
                                                                                          while (true) {
                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189)) {
                                                                                                case 210990595:
                                                                                                   var189 ^= 532415695;
                                                                                                   break label962;
                                                                                                case 1469024193:
                                                                                                   break;
                                                                                                case 1477148822:
                                                                                                   break label962;
                                                                                                case 1480105344:
                                                                                                default:
                                                                                                   break label1146;
                                                                                             }
                                                                                          }
                                                                                       }

                                                                                       InventoryPlayer var156 = mc.thePlayer.inventory;
                                                                                       ItemStack var157 = var156.getStackInSlot(var15);
                                                                                       C08PacketPlayerBlockPlacement var70 = new C08PacketPlayerBlockPlacement(
                                                                                          var157
                                                                                       );
                                                                                       C73.sendPacketNoEvent(var70);
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 134135720) {
                                                                                          break label1053;
                                                                                       }

                                                                                       var189 ^= 1621019447;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 50914835) {
                                                                                          break label1058;
                                                                                       }

                                                                                       var189 = 1085179420 ^ var189;

                                                                                       try {
                                                                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189) != 261233857) {
                                                                                             throw null;
                                                                                          }

                                                                                          throw new RuntimeException();
                                                                                       } catch (RuntimeException var193) {
                                                                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var189)) {
                                                                                             case -676059679:
                                                                                                var189 = m1180(var189, 385674567);
                                                                                                break;
                                                                                             case 108844785:
                                                                                                var189 = m1180(var189, 214299429);
                                                                                                break;
                                                                                             default:
                                                                                                throw new IllegalAccessException("Error in hash");
                                                                                          }
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1616072665) {
                                                                                          break label1146;
                                                                                       }

                                                                                       while (true) {
                                                                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189)) {
                                                                                             case 89391452:
                                                                                                var189 ^= 962910540;
                                                                                                break label965;
                                                                                             case 299274939:
                                                                                                break;
                                                                                             case 1460695591:
                                                                                                break label965;
                                                                                             case 1968951678:
                                                                                             default:
                                                                                                break label1055;
                                                                                          }
                                                                                       }
                                                                                    default:
                                                                                       var189 = 1102083732 ^ var189;
                                                                                 }

                                                                                 if (mc.thePlayer.hurtTime != (359575735 ^ var189)) {
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1418361416) {
                                                                                       break label1050;
                                                                                    }

                                                                                    var189 ^= 975213126;
                                                                                    byte var121 = (byte)(793649904 ^ var189);
                                                                                    this.f1383 = (boolean)var121;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 2054231945) {
                                                                                       break label1146;
                                                                                    }

                                                                                    var189 ^= 1911323460;
                                                                                 } else {
                                                                                    while (true) {
                                                                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189)) {
                                                                                          case 159802124:
                                                                                             var189 ^= 1271720194;
                                                                                             break label1012;
                                                                                          case 717490827:
                                                                                             break;
                                                                                          case 801855849:
                                                                                             break label1012;
                                                                                          case 2064514108:
                                                                                          default:
                                                                                             break label1053;
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              } else {
                                                                                 var189 = 957373376 ^ var189;
                                                                              }
                                                                              break;
                                                                           case 91791198:
                                                                              var189 = 2053491063 ^ var189;
                                                                              if (C287.isMoving() != (1312463223 ^ var189)) {
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1909771194) {
                                                                                    while (true) {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 367261707) {
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1301113888 ^ var189)) {
                                                                                          int var221 = 878331596 ^ var189;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1909771194
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189)
                                                                                                == (1208710691 ^ var189)) {
                                                                                             var221 = 1592450855 ^ var189;
                                                                                             throw new RuntimeException("double");
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }

                                                                                 var189 ^= 1503122336;
                                                                                 if (C287.isOnGround(2.3E-4) != (397232855 ^ var189)) {
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1117104456) {
                                                                                       break label1050;
                                                                                    }

                                                                                    var189 ^= 1899300295;
                                                                                    EntityPlayerSP var90 = mc.thePlayer;
                                                                                    var90.motionY = 0.41;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 885160067) {
                                                                                       break label1095;
                                                                                    }

                                                                                    var189 ^= 956282525;
                                                                                 } else {
                                                                                    var189 = m1180(var189, 1238020954);
                                                                                 }

                                                                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(this.f1378 ^ var189)) {
                                                                                    case 115944728:
                                                                                       var189 ^= 1214342622;
                                                                                       double var138 = C287.getBaseMoveSpeed();
                                                                                       this.f1379 = var138;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1338711400) {
                                                                                          break label1064;
                                                                                       }

                                                                                       var189 ^= 397397472;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 222989720) {
                                                                                          break label1144;
                                                                                       }

                                                                                       var189 = 814198211 ^ var189;

                                                                                       try {
                                                                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189) != 256587831) {
                                                                                             throw null;
                                                                                          }

                                                                                          throw new IOException();
                                                                                       } catch (IOException var195) {
                                                                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var189)) {
                                                                                             case -1988631679:
                                                                                                var189 = 88213320 ^ var189;
                                                                                                break;
                                                                                             case 1113534026:
                                                                                                var189 = 2082938609 ^ var189;
                                                                                                break;
                                                                                             default:
                                                                                                throw new IOException("Error in hash");
                                                                                          }
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1553475135) {
                                                                                          break label905;
                                                                                       }

                                                                                       var189 = m1180(var189, 245402332);
                                                                                       break;
                                                                                    case 115944930:
                                                                                       label915:
                                                                                       while (true) {
                                                                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189)) {
                                                                                             case 115944934:
                                                                                                var189 ^= 1145128017;
                                                                                                break label915;
                                                                                             case 718913179:
                                                                                             default:
                                                                                                break label1059;
                                                                                             case 1954641015:
                                                                                                break;
                                                                                             case 2125820636:
                                                                                                break label915;
                                                                                          }
                                                                                       }

                                                                                       double var134 = C287.getBaseMoveSpeed();
                                                                                       double var179 = Math.random();
                                                                                       double var174 = 0.132535 * var179;
                                                                                       double var136 = var134 + var174;
                                                                                       this.f1379 = var136;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -784994592) {
                                                                                          break label1144;
                                                                                       }

                                                                                       var189 ^= 1913303408;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1096836451) {
                                                                                          break label1146;
                                                                                       }

                                                                                       var189 = m1180(var189, 1328241318);

                                                                                       try {
                                                                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189) != 194908596) {
                                                                                             throw null;
                                                                                          }

                                                                                          throw new RuntimeException();
                                                                                       } catch (RuntimeException var192) {
                                                                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var189)) {
                                                                                             case -1198041567:
                                                                                                var189 = 383520409 ^ var189;
                                                                                                break;
                                                                                             case 943370321:
                                                                                                var189 = m1180(var189, 113881687);
                                                                                                break;
                                                                                             default:
                                                                                                throw new IOException("Error in hash");
                                                                                          }
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 242688745) {
                                                                                          break label1145;
                                                                                       }

                                                                                       var189 = m1180(var189, 453154233);
                                                                                       break;
                                                                                    case 115944932:
                                                                                       var189 = m1180(var189, 209709649);
                                                                                       double var128 = C287.getBaseMoveSpeed();
                                                                                       double var130 = var128 / 2.0;
                                                                                       this.f1379 = var130;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1866424606) {
                                                                                          break label1142;
                                                                                       }

                                                                                       var189 ^= 1758749240;
                                                                                       break;
                                                                                    default:
                                                                                       label866:
                                                                                       while (true) {
                                                                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189)) {
                                                                                             case 115944934:
                                                                                                var189 ^= 1688963177;
                                                                                                break label866;
                                                                                             case 1039386191:
                                                                                             default:
                                                                                                break label1142;
                                                                                             case 1882703861:
                                                                                                break;
                                                                                             case 1883685010:
                                                                                                break label866;
                                                                                          }
                                                                                       }
                                                                                 }

                                                                                 double var95 = this.f1379;
                                                                                 double var162 = C287.getBaseMoveSpeed();
                                                                                 C287.setSpeed(Math.max(var95, var162));
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -698118367) {
                                                                                    do {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -698118367) {
                                                                                       }
                                                                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != (937708319 ^ var189));

                                                                                    int var220 = 1490622624 ^ var189;
                                                                                    throw new IOException("double");
                                                                                 }

                                                                                 var189 ^= 1061232981;
                                                                                 int var132 = this.f1378;
                                                                                 byte var164 = (byte)(93147312 ^ var189);
                                                                                 int var133 = var132 + var164;
                                                                                 this.f1378 = var133;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 745178504) {
                                                                                    break label1146;
                                                                                 }

                                                                                 label935:
                                                                                 while (true) {
                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189)) {
                                                                                       case 87326248:
                                                                                          var189 ^= 1312376843;
                                                                                          break label935;
                                                                                       case 427911766:
                                                                                       default:
                                                                                          break label1066;
                                                                                       case 1510696285:
                                                                                          break;
                                                                                       case 1654631672:
                                                                                          break label935;
                                                                                    }
                                                                                 }

                                                                                 try {
                                                                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189) != 44868700) {
                                                                                       throw null;
                                                                                    }

                                                                                    throw new RuntimeException();
                                                                                 } catch (RuntimeException var191) {
                                                                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var189)) {
                                                                                       case 367261707:
                                                                                          var189 ^= 181255604;
                                                                                          break;
                                                                                       case 1570817490:
                                                                                          var189 ^= 600168975;
                                                                                          break;
                                                                                       default:
                                                                                          throw new IllegalAccessException("Error in hash");
                                                                                    }
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1133385131) {
                                                                                    break label1069;
                                                                                 }

                                                                                 var189 = m1180(var189, 919837440);
                                                                                 break;
                                                                              } else {
                                                                                 while (true) {
                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189)) {
                                                                                       case 126994284:
                                                                                          var189 ^= 278446274;
                                                                                          break label1012;
                                                                                       case 854257958:
                                                                                       default:
                                                                                          break label1064;
                                                                                       case 1502855541:
                                                                                          break;
                                                                                       case 1900793711:
                                                                                          break label1012;
                                                                                    }
                                                                                 }
                                                                              }
                                                                           case 91791199:
                                                                              var189 ^= 1662245575;
                                                                              if (C287.isMoving() != (1464634055 ^ var189)) {
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1167829446) {
                                                                                    break label1141;
                                                                                 }

                                                                                 var189 = 782797367 ^ var189;
                                                                                 if (mc.thePlayer.onGround != (2044985584 ^ var189)) {
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -819984509) {
                                                                                       do {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -819984509) {
                                                                                          }
                                                                                       } while (
                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != (1951113392 ^ var189)
                                                                                       );

                                                                                       int var215 = 1732171533 ^ var189;
                                                                                       throw new IOException("double");
                                                                                    }

                                                                                    var189 = 237734211 ^ var189;
                                                                                    double var79 = C287.getBaseMoveSpeed();
                                                                                    C287.setSpeed(var79 * 2.0);
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1099149925) {
                                                                                       break label1068;
                                                                                    }

                                                                                    var189 = 2058772502 ^ var189;
                                                                                    mc.thePlayer.jump();
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1808747816) {
                                                                                       break label1066;
                                                                                    }

                                                                                    label924:
                                                                                    while (true) {
                                                                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189)) {
                                                                                          case 12596418:
                                                                                             break;
                                                                                          case 169621974:
                                                                                             var189 ^= 312719060;
                                                                                             break label924;
                                                                                          case 566489293:
                                                                                          default:
                                                                                             break label1052;
                                                                                          case 739855608:
                                                                                             break label924;
                                                                                       }
                                                                                    }

                                                                                    try {
                                                                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var189) != 230098736) {
                                                                                          throw null;
                                                                                       }

                                                                                       throw new RuntimeException();
                                                                                    } catch (RuntimeException var190) {
                                                                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var189)) {
                                                                                          case -1687661879:
                                                                                             var189 = 1922123653 ^ var189;
                                                                                             break;
                                                                                          case -19727480:
                                                                                             var189 = 1579553453 ^ var189;
                                                                                             break;
                                                                                          default:
                                                                                             throw new RuntimeException("Error in hash");
                                                                                       }
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 266497762) {
                                                                                       break label1143;
                                                                                    }

                                                                                    var189 = m1180(var189, 526259305);
                                                                                 } else {
                                                                                    var189 = 658921797 ^ var189;
                                                                                 }
                                                                              } else {
                                                                                 var189 = 166646642 ^ var189;
                                                                              }
                                                                              break;
                                                                           default:
                                                                              var189 = 1794967989 ^ var189;
                                                                        }

                                                                        int var122 = this.f1382;
                                                                        byte var152 = (byte)(1587698100 ^ var189);
                                                                        int var123 = var122 + var152;
                                                                        this.f1382 = var123;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -183317078) {
                                                                           int var265 = 259396527 ^ var189;
                                                                           return;
                                                                        }
                                                                        break label1052;
                                                                     }

                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1547102523) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1200479976 ^ var189)) {
                                                                           int var235 = 910621408 ^ var189;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 2045306456
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1486465965 ^ var189)) {
                                                                              var235 = 1329330688 ^ var189;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 356073857
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1302785851 ^ var189)) {
                                                                                 var235 = 185119084 ^ var189;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1553475135
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1735228657 ^ var189)) {
                                                                                    var235 = 2044316524 ^ var189;
                                                                                    throw new IllegalAccessException("double");
                                                                                 }
                                                                              }
                                                                           }
                                                                        }
                                                                     }
                                                                  }

                                                                  while (true) {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1251003466) {
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1756695221 ^ var189)) {
                                                                        int var287 = 110189223 ^ var189;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 885160067
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1855121721 ^ var189)) {
                                                                           var287 = 2054214740 ^ var189;
                                                                           throw new IllegalAccessException("double");
                                                                        }
                                                                     }
                                                                  }
                                                               }

                                                               while (true) {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1198041567) {
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1689626380 ^ var189)) {
                                                                     int var282 = 569029626 ^ var189;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -213922710
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (168986516 ^ var189)) {
                                                                        var282 = 1731826455 ^ var189;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1117104456
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1469081684 ^ var189)) {
                                                                           var282 = 1149899576 ^ var189;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1418361416
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1952505250 ^ var189)) {
                                                                              var282 = 1634095956 ^ var189;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -2072825783
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1202232591 ^ var189)) {
                                                                                 var282 = 1208578000 ^ var189;
                                                                                 throw new IllegalAccessException("double");
                                                                              }
                                                                           }
                                                                        }
                                                                     }
                                                                  }
                                                               }
                                                            }

                                                            while (true) {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1900881235) {
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (836869299 ^ var189)) {
                                                                  int var261 = 1552095843 ^ var189;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1779274939
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (115955983 ^ var189)) {
                                                                     var261 = 178668678 ^ var189;
                                                                     throw new IllegalAccessException("double");
                                                                  }
                                                               }
                                                            }
                                                         }

                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 982163099) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1494777216 ^ var189)) {
                                                               int var272 = 1632020015 ^ var189;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1796908175
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1003462911 ^ var189)) {
                                                                  var272 = 221819217 ^ var189;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -183317078
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (437103751 ^ var189)) {
                                                                     var272 = 1447604236 ^ var189;
                                                                     throw new RuntimeException("double");
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      }

                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 134135720) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != (802668239 ^ var189));

                                                      int var243 = 802651121 ^ var189;
                                                      throw new IOException("double");
                                                   }

                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 826435592) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (326468733 ^ var189)) {
                                                         int var250 = 905727755 ^ var189;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 2054231945
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (2122675531 ^ var189)) {
                                                            var250 = 590174378 ^ var189;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 745178504
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1865049245 ^ var189)) {
                                                               var250 = 1563357143 ^ var189;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1096836451
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (355337426 ^ var189)) {
                                                                  var250 = 151296455 ^ var189;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1687661879
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1828300350 ^ var189)) {
                                                                     var250 = 1474284589 ^ var189;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1616072665
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1758055738 ^ var189)) {
                                                                        var250 = 571820844 ^ var189;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 327157264
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1709383754 ^ var189)) {
                                                                           var250 = 1921660885 ^ var189;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -676059679
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1526032683 ^ var189)) {
                                                                              var250 = 878507644 ^ var189;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -7732384
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (770065967 ^ var189)) {
                                                                                 var250 = 59822479 ^ var189;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 740556233
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (2045193546 ^ var189)) {
                                                                                    var250 = 251275763 ^ var189;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1557254384
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (2112139312 ^ var189)) {
                                                                                       var250 = 1882233503 ^ var189;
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
                                                }

                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -165405045) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != (1345316981 ^ var189));

                                                int var263 = 1332998252 ^ var189;
                                                throw new RuntimeException("double");
                                             }

                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 242688745) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != (992296042 ^ var189));

                                             int var242 = 1991148330 ^ var189;
                                             throw new RuntimeException("double");
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -19727480) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (556805196 ^ var189)) {
                                                int var244 = 857922957 ^ var189;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -905194542
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1916730649 ^ var189)) {
                                                   var244 = 2012560989 ^ var189;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1560641535
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1241413032 ^ var189)) {
                                                      var244 = 2106335948 ^ var189;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 222989720
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1928235371 ^ var189)) {
                                                         var244 = 768676798 ^ var189;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -784994592
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (885876220 ^ var189)) {
                                                            var244 = 1866371861 ^ var189;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1901965102
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (176146458 ^ var189)) {
                                                               var244 = 252861111 ^ var189;
                                                               throw new IOException("double");
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -102038240) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (902924850 ^ var189)) {
                                             int var239 = 44525130 ^ var189;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 50914835
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (361236829 ^ var189)) {
                                                var239 = 1449447515 ^ var189;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -98657840
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (560443105 ^ var189)) {
                                                   var239 = 1260620691 ^ var189;
                                                   throw new IOException("double");
                                                }
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1229519889) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (829288200 ^ var189)) {
                                          int var269 = 295979034 ^ var189;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 108844785
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (431788887 ^ var189)) {
                                             var269 = 1774396822 ^ var189;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1831246496
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1111774959 ^ var189)) {
                                                var269 = 1458812628 ^ var189;
                                                throw new IOException("double");
                                             }
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1113534026) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (181543879 ^ var189)) {
                                       int var233 = 1085111018 ^ var189;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1709912665
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1507046221 ^ var189)) {
                                          var233 = 246217855 ^ var189;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 437381000) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (2021971000 ^ var189)) {
                                    int var266 = 262687746 ^ var189;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1484206048
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (17489973 ^ var189)) {
                                       var266 = 703748733 ^ var189;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1513204799
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (732558823 ^ var189)) {
                                          var266 = 202870928 ^ var189;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1149251491) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != (1725278578 ^ var189));

                           int var224 = 1073999135 ^ var189;
                           throw new IllegalAccessException("double");
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 816638521) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1964287045 ^ var189)) {
                              int var225 = 1116873976 ^ var189;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1894740989
                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1452571784 ^ var189)) {
                                 var225 = 10060687 ^ var189;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 557609075
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (852615381 ^ var189)) {
                                    var225 = 827703308 ^ var189;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1341736856
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1134306598 ^ var189)) {
                                       var225 = 280999783 ^ var189;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1988631679
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (396782883 ^ var189)) {
                                          var225 = 1502047465 ^ var189;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 266497762
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (790762239 ^ var189)) {
                                             var225 = 1050150192 ^ var189;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == 1749895817
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1505357079 ^ var189)) {
                                                var225 = 1998499674 ^ var189;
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
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1338711400) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != (1198991338 ^ var189));

                     int var223 = 270196090 ^ var189;
                     throw new RuntimeException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1294272903) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (871474557 ^ var189)) {
                        int var275 = 1261519145 ^ var189;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1047691135 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (485748481 ^ var189)) {
                           var275 = 937776104 ^ var189;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1866424606 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1358608013 ^ var189)) {
                              var275 = 1396698210 ^ var189;
                              throw new IOException("double");
                           }
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1808747816) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != (244541977 ^ var189));

               int var218 = 249174751 ^ var189;
               throw new IllegalAccessException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1167829446) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1927839992 ^ var189)) {
                  int var216 = 389429178 ^ var189;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1367573039 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (1329425328 ^ var189)) {
                     var216 = 1645034018 ^ var189;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != -1493815014) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (414837828 ^ var189)) {
               int var213 = 344780972 ^ var189;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == -1099149925 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) == (604563135 ^ var189)) {
                  var213 = 1113892558 ^ var189;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != 1133385131) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var189) != (914419676 ^ var189));

      int var219 = 554439537 ^ var189;
      throw new RuntimeException("double");
   }

   private void m1154(C108 var1) {
      int var129;
      label646: {
         label645: {
            label697: {
               label643: {
                  label642: {
                     label641: {
                        label640: {
                           label639: {
                              label638: {
                                 label637: {
                                    label636: {
                                       label698: {
                                          label634: {
                                             var129 = 1468257659;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == -1138840614) {
                                                var129 = 1672822292;
                                                if (var1.isPre()) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 497676451) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 497676451) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 1054035098);

                                                      throw new IOException("double");
                                                   }

                                                   label621: {
                                                      var129 = 2040195610;
                                                      double var16 = mc.thePlayer.posY;
                                                      double var107 = this.f1390;
                                                      if (!(var16 >= var107)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != -858304301) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != -858304301) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 242987661);

                                                            throw new IOException("double");
                                                         }

                                                         var129 = 613762065;
                                                         if (!this.f1387) {
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var129)) {
                                                                  case 115414901:
                                                                     var129 = 925084662;
                                                                  case 740158886:
                                                                     break label621;
                                                                  case 1320438519:
                                                                  default:
                                                                     break label640;
                                                                  case 2141781302:
                                                               }
                                                            }
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 615129225) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 615129225) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 2134572389);

                                                            throw new RuntimeException("double");
                                                         }

                                                         var129 = 265479627;
                                                      } else {
                                                         var129 = 265479627;
                                                      }

                                                      if (this.f1377.isEnabled() != (265479627 ^ var129)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 2123837016) {
                                                            break label643;
                                                         }

                                                         var129 ^= 685799867;
                                                         EntityPlayerSP var25 = mc.thePlayer;
                                                         double var78 = this.f1390;
                                                         var25.posY = var78;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 966058881) {
                                                            break label642;
                                                         }

                                                         var129 ^= 269563782;
                                                      } else {
                                                         label614:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var129)) {
                                                               case 245928683:
                                                                  var129 ^= 955338301;
                                                                  break label614;
                                                               case 290758833:
                                                                  break;
                                                               case 1559941247:
                                                               default:
                                                                  break label636;
                                                               case 1705773357:
                                                                  break label614;
                                                            }
                                                         }
                                                      }
                                                   }

                                                   int var80 = this.f1388;
                                                   byte var109 = (byte)(925084663 ^ var129);
                                                   int var81 = var80 + var109;
                                                   this.f1388 = var81;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != -1189257295) {
                                                      break label637;
                                                   }

                                                   var129 ^= 1303210624;
                                                   float var83 = this.m1156();
                                                   int var111 = this.f1388;
                                                   byte var5 = (byte)(2056175987 ^ var129);
                                                   short var117;
                                                   if (var111 == var5) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != -730461261) {
                                                         break label640;
                                                      }

                                                      var129 ^= 598446439;
                                                      var117 = (short)(1495617701 ^ var129);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != -919961462) {
                                                         break label636;
                                                      }

                                                      var129 = m1180(var129, 2092505205);

                                                      try {
                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var129) != 148826589) {
                                                            throw null;
                                                         }

                                                         throw new IOException();
                                                      } catch (IOException var122) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var129)) {
                                                            case 753025825:
                                                               var129 = m1180(var129, 918075648);
                                                               break;
                                                            case 805024011:
                                                               var129 = 1994098501 ^ var129;
                                                               break;
                                                            default:
                                                               throw new IOException("Error in hash");
                                                         }
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != -1725461728) {
                                                         break label697;
                                                      }

                                                      var129 = m1180(var129, 688320622);
                                                   } else {
                                                      var129 = 1049094239 ^ var129;
                                                      var117 = (short)(1141451182 ^ var129);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 541673802) {
                                                         break label638;
                                                      }

                                                      var129 = 2116757539 ^ var129;
                                                   }

                                                   float var112 = var117;
                                                   float var84 = var83 + var112;
                                                   this.f1391 = var84;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != -787478447) {
                                                      break label639;
                                                   }

                                                   var129 ^= 1450727015;
                                                   float var29 = this.f1391;
                                                   C36.Request var30 = C36.request(var29, 90.0F);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 1657977707) {
                                                      break label640;
                                                   }

                                                   var129 ^= 328464658;
                                                   C36.Request var31 = var30.owner(this);
                                                   byte var87 = (byte)(2143923835 ^ var129);
                                                   C36.Request var32 = var31.priority(var87);
                                                   C36.Request var33 = var32.speed(180.0F);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != -28478469) {
                                                      break label640;
                                                   }

                                                   var129 = 2019120224 ^ var129;
                                                   C36.submit(var33);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 1015533816) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 1015533816) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != (780186188 ^ var129));

                                                      int var167 = 274292243 ^ var129;
                                                      throw new IllegalAccessException("double");
                                                   }

                                                   var129 = 621825306 ^ var129;
                                                   int var6 = this.m1155();
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 335919145) {
                                                      break label641;
                                                   }

                                                   var129 = 926724655 ^ var129;
                                                   byte var89 = (byte)(-364643627 ^ var129);
                                                   if (var6 != var89) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != -1377818288) {
                                                         break label645;
                                                      }

                                                      var129 ^= 887776790;
                                                      if (mc.thePlayer.onGround != (559309628 ^ var129)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 179509729) {
                                                            break label642;
                                                         }

                                                         var129 = 665661812 ^ var129;
                                                         int var42 = this.f1388;
                                                         byte var90 = (byte)(117133901 ^ var129);
                                                         if (var42 <= var90) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 937071168) {
                                                               break label638;
                                                            }

                                                            var129 = 1288584686 ^ var129;
                                                            if (this.f1385 == (1245015974 ^ var129)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 1370193202) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 1370193202) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != (1544216370 ^ var129));

                                                                  int var145 = 1268396585 ^ var129;
                                                                  throw new RuntimeException("double");
                                                               }

                                                               var129 ^= 1661730605;
                                                               int var46 = this.f1388;
                                                               byte var91 = (byte)(691966090 ^ var129);
                                                               if (var46 == var91) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 1240761433) {
                                                                     break label637;
                                                                  }

                                                                  var129 ^= 2147211526;
                                                                  int var95 = mc.thePlayer.inventory.currentItem;
                                                                  this.f1389 = var95;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != -1238741910) {
                                                                     break label642;
                                                                  }

                                                                  var129 ^= 339979974;
                                                                  byte var113 = (byte)(1116137335 ^ var129);
                                                                  C327.selectVisible(this, var6, var113);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 339163738) {
                                                                     break label697;
                                                                  }

                                                                  var129 ^= 899665639;
                                                               } else {
                                                                  var129 ^= 1579661607;
                                                               }

                                                               int var51 = this.f1388;
                                                               byte var97 = (byte)(1998137774 ^ var129);
                                                               if (var51 == var97) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != -1194767005) {
                                                                     break label642;
                                                                  }

                                                                  var129 ^= 732222669;
                                                                  C52 var53 = this.f1376;
                                                                  String var98 = kqmhxpclmo(m1171(), m1162(), var129);
                                                                  if (var53.is(var98) == (1555955041 ^ var129)) {
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != -437261558) {
                                                                        break label640;
                                                                     }

                                                                     var129 = 1475970730 ^ var129;
                                                                     byte var99 = (byte)(189037514 ^ var129);
                                                                     this.f1387 = (boolean)var99;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 1512300120) {
                                                                        break label646;
                                                                     }

                                                                     var129 = 2102582129 ^ var129;
                                                                  } else {
                                                                     var129 = m1180(var129, 715873755);
                                                                  }

                                                                  C0APacketAnimation var56 = new C0APacketAnimation();
                                                                  C73.sendPacket(var56);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != -1330313773) {
                                                                     break label638;
                                                                  }

                                                                  var129 = 1650671875 ^ var129;
                                                                  ItemStack var116 = mc.thePlayer.getHeldItem();
                                                                  C08PacketPlayerBlockPlacement var57 = new C08PacketPlayerBlockPlacement(var116);
                                                                  C73.sendPacket(var57);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != -1548808760) {
                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != -780739440) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (1236822466 ^ var129)) {
                                                                           int var141 = 1521179164 ^ var129;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == 805024011
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (593763825 ^ var129)) {
                                                                              var141 = 322839823 ^ var129;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == -1548808760
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (1796100748 ^ var129)) {
                                                                                 var141 = 1866289750 ^ var129;
                                                                                 throw new RuntimeException("double");
                                                                              }
                                                                           }
                                                                        }
                                                                     }
                                                                  }

                                                                  var129 = 616012861 ^ var129;
                                                                  byte var100 = (byte)(818052485 ^ var129);
                                                                  this.f1386 = (boolean)var100;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != -2045514719) {
                                                                     break label646;
                                                                  }

                                                                  var129 = 1504391030 ^ var129;
                                                               } else {
                                                                  var129 = m1180(var129, 510688094);
                                                               }

                                                               int var60 = this.f1388;
                                                               byte var101 = (byte)(1768510199 ^ var129);
                                                               if (var60 == var101) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 1263179667) {
                                                                     break label697;
                                                                  }

                                                                  var129 ^= 712874467;
                                                                  int var62 = this.f1389;
                                                                  byte var102 = (byte)(-1125436178 ^ var129);
                                                                  if (var62 != var102) {
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 413554826) {
                                                                        break label645;
                                                                     }

                                                                     var129 = 12376490 ^ var129;
                                                                     C327.release(this);
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 490771930) {
                                                                        break label634;
                                                                     }

                                                                     var129 = 2016364193 ^ var129;
                                                                  } else {
                                                                     var129 = m1180(var129, 2022940427);
                                                                  }
                                                               } else {
                                                                  var129 ^= 1391331048;
                                                               }
                                                            } else {
                                                               label590:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var129)) {
                                                                     case 264749668:
                                                                        var129 ^= 1907506108;
                                                                     case 459889197:
                                                                        break label590;
                                                                     case 714085970:
                                                                        break;
                                                                     case 1026636247:
                                                                     default:
                                                                        break label697;
                                                                  }
                                                               }
                                                            }
                                                         } else {
                                                            var129 = 1031538258 ^ var129;
                                                         }

                                                         int var65 = this.f1388;
                                                         byte var103 = (byte)(998724624 ^ var129);
                                                         if (var65 == var103) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != -600137519) {
                                                               break label645;
                                                            }

                                                            var129 ^= 971839135;
                                                            if (this.f1385 == (40518277 ^ var129)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 324146216) {
                                                                  break label642;
                                                               }

                                                               var129 ^= 1621990554;
                                                               byte var68 = (byte)(1657265694 ^ var129);
                                                               String var104 = kqmhxpclmo(m1172(), m1162(), var129);
                                                               C129.print((boolean)var68, var104);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 373223675) {
                                                                  break label637;
                                                               }

                                                               var129 = 2061939316 ^ var129;
                                                               this.toggleSilent();
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != -1056218280) {
                                                                  break label641;
                                                               }

                                                               var129 = 58296231 ^ var129;
                                                            } else {
                                                               label563:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var129)) {
                                                                     case 37985334:
                                                                        var129 ^= 422750537;
                                                                        break label563;
                                                                     case 397564536:
                                                                        break;
                                                                     case 930332714:
                                                                        break label563;
                                                                     case 992284097:
                                                                     default:
                                                                        break label645;
                                                                  }
                                                               }
                                                            }
                                                         } else {
                                                            var129 ^= 551534550;
                                                         }
                                                      } else {
                                                         label575:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var129)) {
                                                               case 9912594:
                                                                  var129 ^= 974031088;
                                                                  break label575;
                                                               case 323389340:
                                                               default:
                                                                  break label698;
                                                               case 339707787:
                                                                  break;
                                                               case 1672381925:
                                                                  break label575;
                                                            }
                                                         }
                                                      }
                                                   } else {
                                                      var129 ^= 249884390;
                                                   }

                                                   int var71 = this.f1388;
                                                   byte var105 = (byte)(458812358 ^ var129);
                                                   if (var71 <= var105) {
                                                      var129 ^= 1638701149;
                                                   } else {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != -624468384) {
                                                         break label636;
                                                      }

                                                      var129 ^= 942195544;
                                                      if (mc.thePlayer.onGround != (594552980 ^ var129)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 461456545) {
                                                            break label697;
                                                         }

                                                         var129 ^= 686420025;
                                                         this.toggleSilent();
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 1557054824) {
                                                            break label642;
                                                         }

                                                         var129 ^= 1903012668;
                                                      } else {
                                                         label554:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var129)) {
                                                               case 78212590:
                                                                  var129 ^= 1501846277;
                                                               case 1166250675:
                                                                  break label554;
                                                               case 1413222233:
                                                                  break;
                                                               case 1518637982:
                                                               default:
                                                                  break label643;
                                                            }
                                                         }
                                                      }
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == -677143413) {
                                                      label496:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var129)) {
                                                            case 238675228:
                                                               var129 ^= 1901949645;
                                                               break label496;
                                                            case 983035958:
                                                            default:
                                                               break label642;
                                                            case 2027644293:
                                                               break label496;
                                                            case 2041651915:
                                                         }
                                                      }

                                                      try {
                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var129) != 110590219) {
                                                            throw null;
                                                         }

                                                         throw new IllegalAccessException();
                                                      } catch (IllegalAccessException var121) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var129)) {
                                                            case -2123376565:
                                                               var129 = 372294104 ^ var129;
                                                               break;
                                                            case 1565002464:
                                                               var129 = m1180(var129, 1840528269);
                                                               break;
                                                            default:
                                                               throw new IllegalAccessException("Error in hash");
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 820631179) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 820631179) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != (397487242 ^ var129));

                                                            int var155 = 543226890 ^ var129;
                                                            throw new IOException("double");
                                                         }

                                                         int var154 = 2083774787 ^ var129;
                                                         return;
                                                      }
                                                   }
                                                   break label639;
                                                }

                                                label630:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var129)) {
                                                      case 19876851:
                                                         var129 = 679928673;
                                                      case 882163443:
                                                         break label630;
                                                      case 1096206980:
                                                         break;
                                                      case 1636875336:
                                                      default:
                                                         break label634;
                                                   }
                                                }

                                                if (this.f1385 == (679928673 ^ var129)) {
                                                   int var135 = 849885427 ^ var129;
                                                   return;
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == 1144462089) {
                                                   var129 = 1222511441 ^ var129;
                                                   int var12 = mc.thePlayer.offGroundTicks;
                                                   byte var3 = (byte)(1616439355 ^ var129);
                                                   if (var12 < var3) {
                                                      int var134 = 2054566818 ^ var129;
                                                      return;
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == 46612867) {
                                                      var129 ^= 126535417;
                                                      this.m1157();
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == 1049720395) {
                                                         int var133 = 2113729883 ^ var129;
                                                         return;
                                                      }
                                                   }
                                                   break label698;
                                                }
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 1144462089) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (1885657154 ^ var129)) {
                                                   int var10000 = 934963992 ^ var129;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == -1138840614
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (2062562782 ^ var129)) {
                                                      var10000 = 222849168 ^ var129;
                                                      throw new RuntimeException("double");
                                                   }
                                                }
                                             }
                                          }

                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 490771930) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != (1669817532 ^ var129));

                                          int var144 = 1441734361 ^ var129;
                                          throw new IOException("double");
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 1049720395) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (556845304 ^ var129)) {
                                             int var136 = 240518429 ^ var129;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == 1565002464
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (1455286550 ^ var129)) {
                                                var136 = 1433098413 ^ var129;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == 46612867
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (797584117 ^ var129)) {
                                                   var136 = 1872531295 ^ var129;
                                                   throw new IllegalAccessException("double");
                                                }
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != -624468384) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (197794045 ^ var129)) {
                                          int var152 = 1276941679 ^ var129;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == -919961462
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (1041013771 ^ var129)) {
                                             var152 = 1607256273 ^ var129;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 373223675) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (870287874 ^ var129)) {
                                       int var177 = 1857759568 ^ var129;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == -1189257295
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (1229115310 ^ var129)) {
                                          var177 = 1432394868 ^ var129;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == 1240761433
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (534048266 ^ var129)) {
                                             var177 = 608359295 ^ var129;
                                             throw new RuntimeException("double");
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 541673802) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (1012055819 ^ var129)) {
                                    int var174 = 630468245 ^ var129;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == -1330313773
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (1222818163 ^ var129)) {
                                       var174 = 1777783077 ^ var129;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == 937071168
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (366677850 ^ var129)) {
                                          var174 = 355702432 ^ var129;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != -677143413) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (2026377292 ^ var129)) {
                                 int var172 = 630107680 ^ var129;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == -787478447
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (490736096 ^ var129)) {
                                    var172 = 2043586591 ^ var129;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != -28478469) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (2138614527 ^ var129)) {
                              int var168 = 1982892365 ^ var129;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == -437261558 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (574209248 ^ var129)) {
                                 var168 = 2087674838 ^ var129;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == -730461261
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (703118005 ^ var129)) {
                                    var168 = 825864658 ^ var129;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == 1657977707
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (1820852556 ^ var129)) {
                                       var168 = 1926534652 ^ var129;
                                       throw new IllegalAccessException("double");
                                    }
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != -1056218280) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (1394384705 ^ var129)) {
                           int var165 = 1970445925 ^ var129;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == 335919145 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (602460488 ^ var129)) {
                              var165 = 1732101436 ^ var129;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != -1194767005) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (2098345733 ^ var129)) {
                        int var156 = 1972948978 ^ var129;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == -1238741910 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (1899010917 ^ var129)) {
                           var156 = 2079229169 ^ var129;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == 1557054824 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (136090722 ^ var129)) {
                              var156 = 1892923817 ^ var129;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == 324146216 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (1456529268 ^ var129)) {
                                 var156 = 106280239 ^ var129;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == 179509729
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (1554761638 ^ var129)) {
                                    var156 = 1463786881 ^ var129;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == 966058881
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (1663639192 ^ var129)) {
                                       var156 = 1439776099 ^ var129;
                                       throw new IllegalAccessException();
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 2123837016) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != (1181986825 ^ var129));

               int var146 = 58485924 ^ var129;
               throw new IllegalAccessException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 753025825) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (1497933706 ^ var129)) {
                  int var147 = 960908306 ^ var129;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == -1725461728 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (2089788713 ^ var129)) {
                     var147 = 4180356 ^ var129;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == 339163738 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (536133698 ^ var129)) {
                        var147 = 118171835 ^ var129;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == 461456545 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (1713793294 ^ var129)) {
                           var147 = 1517996497 ^ var129;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == 1263179667 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (1988611531 ^ var129)) {
                              var147 = 1419860955 ^ var129;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != -1377818288) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (1242488434 ^ var129)) {
               int var162 = 1415796568 ^ var129;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == 413554826 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (63363242 ^ var129)) {
                  var162 = 1242350836 ^ var129;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == -600137519 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (665718365 ^ var129)) {
                     var162 = 1907116061 ^ var129;
                     throw new IOException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) != 1512300120) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (658010750 ^ var129)) {
            int var139 = 1977330712 ^ var129;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == -2045514719 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var129) == (2109583117 ^ var129)) {
               var139 = 1388565364 ^ var129;
               throw new IOException("double");
            }
         }
      }
   }

   @Override
   public void onMoveInputEvent(C464 var1) {
      int var18;
      label101: {
         label107: {
            var18 = 755719417;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 1750788041) {
               var18 = 1823293350;
               C52 var4 = this.f1375;
               String var3 = kqmhxpclmo(m1173(), m1162(), var18);
               if (!var4.is(var3)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 1701444915) {
                     return;
                  }
                  break label107;
               }

               var18 = 1610023978;
               if (C416.isForwardPressed()) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != -4710062) {
                     break label107;
                  }

                  var18 = 1253361638;
                  C416.fixStrafe(this.f1391);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1436958514) {
                     break label101;
                  }

                  var18 = 1092290428;
               } else {
                  label96:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var18)) {
                        case 166643686:
                           var18 = 1092290428;
                           break label96;
                        case 703635843:
                        default:
                           break label107;
                        case 1617862146:
                           break;
                        case 2135519368:
                           break label96;
                     }
                  }
               }

               int var10 = this.f1388;
               byte var14 = (byte)(1092290425 ^ var18);
               if (var10 == var14) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 148388834) {
                     break label101;
                  }

                  var18 ^= 1119373793;
                  MovementInput var13 = mc.thePlayer.movementInput;
                  byte var15 = (byte)(61034140 ^ var18);
                  var13.jump = (boolean)var15;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 488273128) {
                     int var21 = 448185497 ^ var18;
                     return;
                  }
               } else {
                  label89:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var18)) {
                        case 237248411:
                           int var10000 = 1477348728 ^ var18;
                           return;
                        case 568550804:
                        default:
                           break label89;
                        case 573371578:
                           return;
                        case 1590833428:
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1750788041) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (179273366 ^ var18)) {
                  int var19 = 1590923386 ^ var18;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 488273128 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (240875678 ^ var18)) {
                     var19 = 651890208 ^ var18;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1701444915) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1696182112 ^ var18)) {
               int var25 = 300305398 ^ var18;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -928231392 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1492121665 ^ var18)) {
                  var25 = 1550825754 ^ var18;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == -4710062 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (1916331922 ^ var18)) {
                     var25 = 1982066676 ^ var18;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) != 1436958514) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (41485529 ^ var18)) {
            int var22 = 1186110233 ^ var18;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 148388834 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (568090622 ^ var18)) {
               var22 = 1524919299 ^ var18;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == 397129649 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var18) == (271503229 ^ var18)) {
                  var22 = 1879779796 ^ var18;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   @Override
   public void onPacketReceiveEvent(C39 var1) {
      int var36;
      label220: {
         label219: {
            label231: {
               var36 = 1156278358;
               label197:
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 660292274) {
                  var36 = 556385730;
                  C52 var5 = this.f1375;
                  String var3 = kqmhxpclmo(m1175(), m1162(), var36);
                  if (var5.is(var3)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 156118545) {
                        break label219;
                     }

                     var36 = 1313121054;
                     if (var1.isCancelled()) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 1915033842) {
                           return;
                        }
                        break label197;
                     }

                     var36 = m1180(var36, 1096029495);
                     Packet var4 = var1.getPacket();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 2022027592) {
                        break label197;
                     }

                     var36 = 545655023 ^ var36;
                     if (var4 instanceof S12PacketEntityVelocity != (798408390 ^ var36)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 2092299825) {
                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 9162648) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (26745981 ^ var36)) {
                                 int var44 = 615221244 ^ var36;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 2092299825 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1154346361 ^ var36)
                                    )
                                  {
                                    var44 = 1752667552 ^ var36;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }

                        var36 = 1724467196 ^ var36;
                        if (this.f1386 != (1231026490 ^ var36)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1258277330) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1258277330) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != (192294944 ^ var36));

                              int var43 = 1276011952 ^ var36;
                              throw new IllegalAccessException("double");
                           }

                           var36 = 1646115233 ^ var36;
                           byte var26 = (byte)(725762202 ^ var36);
                           this.f1385 = (boolean)var26;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1511130329) {
                              break label231;
                           }

                           var36 = 410031710 ^ var36;
                           byte var27 = (byte)(858969797 ^ var36);
                           this.f1386 = (boolean)var27;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -1718176215) {
                              break label220;
                           }

                           var36 = 1282592254 ^ var36;
                           C52 var18 = this.f1376;
                           String var28 = kqmhxpclmo(m1174(), m1162(), var36);
                           if (var18.is(var28) == (2134907707 ^ var36)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -100607525) {
                                 break label219;
                              }

                              var36 = 1976408389 ^ var36;
                              byte var29 = (byte)(177046143 ^ var36);
                              this.f1387 = (boolean)var29;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1416369136) {
                                 break label220;
                              }

                              var36 = 1619623463 ^ var36;

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var36) != 225034984) {
                                    throw null;
                                 }

                                 throw new IllegalAccessException();
                              } catch (IllegalAccessException var33) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var36)) {
                                    case 9162648:
                                       var36 = 1179386236 ^ var36;
                                       break;
                                    case 1344791243:
                                       var36 = 744064214 ^ var36;
                                       break;
                                    default:
                                       throw new RuntimeException("Error in hash");
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 854312058) {
                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1344791243) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (586393447 ^ var36)) {
                                          int var10000 = 222984543 ^ var36;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 854312058
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (986423563 ^ var36)) {
                                             var10000 = 159393895 ^ var36;
                                             throw new RuntimeException("double");
                                          }
                                       }
                                    }
                                 }

                                 var36 = 1893532579 ^ var36;
                              }
                           } else {
                              label203:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var36)) {
                                    case 109857666:
                                       var36 ^= 1449427693;
                                       break label203;
                                    case 645490235:
                                       break;
                                    case 715414770:
                                       break label203;
                                    case 1163399095:
                                    default:
                                       break label197;
                                 }
                              }

                              C287.strafe(1.8);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1227148977) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1227148977) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != (174658425 ^ var36));

                                 int var40 = 1172489236 ^ var36;
                                 throw new IOException("double");
                              }

                              var36 = 530899706 ^ var36;
                           }
                        } else {
                           var36 = 2145354262 ^ var36;
                        }
                     } else {
                        var36 = 420922858 ^ var36;
                     }

                     if (this.f1387 == (914389804 ^ var36)) {
                        m1180(var36, 60699163);
                        return;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -1274816159) {
                        var36 ^= 2101655418;
                        this.m1158();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 1579573938) {
                           int var50 = 2128250209 ^ var36;
                           return;
                        }
                     }
                     break label220;
                  }

                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var36)) {
                        case 4247054:
                        case 2087394565:
                           return;
                        case 663463770:
                        default:
                           break label231;
                        case 928898398:
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 2022027592) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (95256819 ^ var36)) {
                     int var51 = 925846451 ^ var36;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 660292274 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1553376220 ^ var36)) {
                        var51 = 557274778 ^ var36;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 1915033842 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (188397429 ^ var36)) {
                           var51 = 673604386 ^ var36;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1511130329) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (614697842 ^ var36)) {
                  int var41 = 618714344 ^ var36;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 707896867 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1344379183 ^ var36)) {
                     var41 = 1012274395 ^ var36;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 156118545) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1838817272 ^ var36)) {
               int var54 = 95146118 ^ var36;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -100607525 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (949796758 ^ var36)) {
                  var54 = 1852144482 ^ var36;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -1274816159) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1312495587 ^ var36)) {
            int var46 = 1588380072 ^ var36;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 1416369136 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1617115955 ^ var36)) {
               var46 = 956753006 ^ var36;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -1718176215 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (104951739 ^ var36)) {
                  var46 = 366497507 ^ var36;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 1579573938 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1882109329 ^ var36)) {
                     var46 = 1904293088 ^ var36;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      }
   }

   @Override
   public void onMoveEvent(C194 var1) {
      int var15 = 2110514984;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -295749309) {
         var15 = 1924902195;
         if (!this.f1383) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1780651621) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1780651621) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 156003170);

               throw new IOException("double");
            }

            var15 = 1677780434;
            C52 var6 = this.f1375;
            String var3 = kqmhxpclmo(m1176(), m1162(), var15);
            if (!var6.is(var3)) {
               return;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 537341587) {
               var15 = 1356474021;
               var1.setX(0.0);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -2033109718) {
                  var15 = 1559275967;
                  var1.setZ(0.0);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -410694150) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -410694150) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 331123224);

                     throw new IOException("double");
                  }

                  return;
               }
            }
         } else {
            label70:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15)) {
                  case 239856937:
                  case 1186608540:
                     return;
                  case 1956712870:
                     break;
                  case 1961616350:
                  default:
                     break label70;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -2033109718) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (845868600 ^ var15)) {
               int var10000 = 876670090 ^ var15;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 537341587 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1586803931 ^ var15)) {
                  var10000 = 2096234145 ^ var15;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -992640456 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1485889790 ^ var15)) {
                     var10000 = 1992233659 ^ var15;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -295749309) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1055857851);

         throw new RuntimeException("double");
      }
   }

   public int getBowSlot() {
      int var19;
      label175: {
         label176: {
            label165: {
               var19 = 460999087;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -606974600) {
                  var19 = 1922769974;
                  int var3 = 0;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1797709389) {
                     break label165;
                  }

                  var19 = 1681598000;

                  while (true) {
                     byte var2 = (byte)(1681598009 ^ var19);
                     if (var3 >= var2) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19)) {
                              case 36896198:
                                 var19 ^= 1116814868;
                                 return (byte)(-648681509 ^ var19);
                              case 495244128:
                              default:
                                 break label176;
                              case 770774482:
                                 return (byte)(-648681509 ^ var19);
                              case 861689495:
                           }
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 567882115) {
                        break label175;
                     }

                     var19 ^= 1941025469;
                     InventoryPlayer var8 = mc.thePlayer.inventory;
                     ItemStack var4 = var8.getStackInSlot(var3);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1135303576) {
                        break;
                     }

                     var19 ^= 1434630250;
                     if (var4 != null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 272721722) {
                           break;
                        }

                        var19 ^= 104740626;
                        Item var12 = var4.getItem();
                        ItemBow var16 = Items.bow;
                        if (var12 == var16) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 565239722) {
                              int var10000 = 599357428 ^ var19;
                              return var3;
                           }
                           break;
                        }

                        label145:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19)) {
                              case 69767708:
                                 var19 ^= 1664681600;
                              case 878120624:
                                 break label145;
                              case 1393305950:
                                 break;
                              case 1840159646:
                              default:
                                 break label175;
                           }
                        }
                     } else {
                        var19 ^= 1694970258;
                     }

                     var3 += 655302004 ^ var19;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 947448745) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 947448745) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != (527287389 ^ var19));

                        int var21 = 271937673 ^ var19;
                        throw new IllegalAccessException("double");
                     }

                     label123:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19)) {
                           case 195915293:
                              var19 ^= 390224825;
                              break label123;
                           case 267642651:
                              break;
                           case 502517221:
                              break label123;
                           case 1090631206:
                           default:
                              break label165;
                        }
                     }

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19) != 227903846) {
                           throw null;
                        }

                        throw new IOException();
                     } catch (IOException var20) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var19)) {
                           case -2106968479:
                              var19 ^= 1315756527;
                              break;
                           case 488478848:
                              var19 ^= 2105682995;
                              break;
                           default:
                              throw new RuntimeException("Error in hash");
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -250808037) {
                           break label176;
                        }

                        var19 ^= 437958931;
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 565239722) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1716190542 ^ var19)) {
                     int var22 = 1767857429 ^ var19;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -606974600 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1079851864 ^ var19)) {
                        var22 = 190183566 ^ var19;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 272721722 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1149171076 ^ var19)) {
                           var22 = 285546156 ^ var19;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1135303576 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1836843411 ^ var19)) {
                              var22 = 1216369668 ^ var19;
                              throw new IOException();
                           }
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1797709389) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != (1726515671 ^ var19));

            int var29 = 1914578247 ^ var19;
            throw new IllegalAccessException("double");
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -250808037) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != (1107084610 ^ var19));

         int var28 = 1373661418 ^ var19;
         throw new IOException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1014718475) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (578271521 ^ var19)) {
            int var26 = 284879676 ^ var19;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 567882115 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (541778572 ^ var19)) {
               var26 = 693227777 ^ var19;
               throw new IOException("double");
            }
         }
      }
   }

   public int getItemCount(Item var1) {
      int var26;
      label169: {
         label178: {
            var26 = 71732691;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 573861528) {
               var26 = 31119390;
               int var4 = 0;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 248955120) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 248955120) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1492407491
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -746365101
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 2119160021
                  );

                  throw new IOException("double");
               }

               var26 = 1306175866;
               int var5 = 9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1859472338) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1859472338) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1459329620);

                  throw new IOException("double");
               }

               var26 = 1030036595;

               while (true) {
                  byte var3 = (byte)(1030036574 ^ var26);
                  if (var5 >= var3) {
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var26)) {
                           case 116644475:
                              int var40 = 1354275062 ^ var26;
                              return var4;
                           case 408586235:
                              return var4;
                           case 714315302:
                           default:
                              break label178;
                           case 1352816460:
                        }
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -349641831) {
                     break;
                  }

                  var26 ^= 1948949187;
                  Container var12 = mc.thePlayer.inventoryContainer;
                  ItemStack var6 = var12.getSlot(var5).getStack();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1249654146) {
                     break;
                  }

                  var26 ^= 1402511225;
                  if (var6 != null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -692531640) {
                        break label178;
                     }

                     var26 ^= 2006518124;
                     Item var17 = var6.getItem();
                     if (var17 == var1) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1785759019) {
                           break;
                        }

                        var26 ^= 1857410640;
                        int var23 = var6.stackSize;
                        var4 += var23;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 534656936) {
                           break label169;
                        }

                        var26 ^= 887905383;
                     } else {
                        var26 ^= 1515817527;
                     }
                  } else {
                     label155:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var26)) {
                           case 67164962:
                              var26 ^= 767591259;
                           case 213849973:
                              break label155;
                           case 832875395:
                           default:
                              break label169;
                           case 1228805963:
                        }
                     }
                  }

                  var5 += 924293779 ^ var26;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1195584367) {
                     break;
                  }

                  var26 = 1298657656 ^ var26;

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var26) != 221883237) {
                        throw null;
                     }

                     throw new RuntimeException();
                  } catch (RuntimeException var27) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var26)) {
                        case -746365101:
                           var26 = 619974398 ^ var26;
                           break;
                        case 398608752:
                           var26 = m1180(var26, 1551641658);
                           break;
                        default:
                           throw new RuntimeException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -199022430) {
                        break label169;
                     }

                     var26 = m1180(var26, 1675721063);
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1249654146) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1926965381 ^ var26)) {
                  int var32 = 184778625 ^ var26;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -349641831 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (590169150 ^ var26)) {
                     var32 = 1563083077 ^ var26;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1785759019 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1109063714 ^ var26)) {
                        var32 = 2024450414 ^ var26;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 573861528 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1746711663 ^ var26)) {
                           var32 = 557002142 ^ var26;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -1195584367 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1199661504 ^ var26)) {
                              var32 = 1362255676 ^ var26;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1860969515 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1254061585 ^ var26)) {
                                 var32 = 1204772959 ^ var26;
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
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 398608752) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1870769182 ^ var26)) {
               int var38 = 1070766964 ^ var26;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -692531640 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (656793335 ^ var26)) {
                  var38 = 377829318 ^ var26;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -199022430) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1143306142 ^ var26)) {
            int var10000 = 1937732562 ^ var26;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 534656936 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1001889230 ^ var26)) {
               var10000 = 1693307202 ^ var26;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   @Override
   public void onEnable() {
      int var67;
      label319: {
         label284: {
            label283: {
               label296: {
                  var67 = 8245010;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 65960080) {
                     var67 = 1840718055;
                     this.m1158();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 1840842555) {
                        break label296;
                     }

                     var67 = 1836560574;
                     byte var2 = 0;
                     this.f1382 = var2;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 1807582707) {
                        break label283;
                     }

                     var67 = 1728274034;
                     byte var36 = 0;
                     this.f1378 = var36;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 941290387) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 941290387) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 1020412176);

                        throw new IOException("double");
                     }

                     var67 = 1290354927;
                     boolean var37 = false;
                     this.f1383 = var37;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 1732904826) {
                        var67 = 1467700078;
                        this.f1384.reset();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == -1143301262) {
                           var67 = 1779974763;
                           this.f1379 = 1.4F;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 1354896219) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 1354896219) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 427347841);

                              throw new IllegalAccessException("double");
                           }

                           var67 = 744960713;
                           boolean var40 = false;
                           this.f1385 = var40;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 1664718409) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 1664718409) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 257802376);

                              throw new IOException("double");
                           }

                           var67 = 567284518;
                           boolean var41 = false;
                           this.f1386 = var41;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 243308849) {
                              break label283;
                           }

                           var67 = 1649857257;
                           boolean var42 = false;
                           this.f1387 = var42;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 313956171) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 313956171) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 1645306586);

                              throw new IllegalAccessException("double");
                           }

                           var67 = 76340493;
                           byte var43 = 0;
                           this.f1388 = var43;
                           label261:
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 610723944) {
                              var67 = 417307988;
                              byte var44 = -1;
                              this.f1389 = var44;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != -956503392) {
                                 break label296;
                              }

                              var67 = 76895678;
                              int var49 = (int)mc.thePlayer.posY;
                              this.f1390 = var49;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 615165424) {
                                 break label284;
                              }

                              var67 = 1167503314;
                              float var52 = mc.thePlayer.rotationYaw;
                              this.f1391 = var52;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 750091922) {
                                 break label284;
                              }

                              var67 = 560421739;
                              C52 var18 = this.f1375;
                              String var53 = kqmhxpclmo(m1178(), m1162(), var67);
                              if (var18.is(var53)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 188406617) {
                                    break label296;
                                 }

                                 var67 = 1958137196;
                                 int var21 = this.m1155();
                                 byte var54 = -1;
                                 if (var21 == var54) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != -1514771613) {
                                       break label319;
                                    }

                                    var67 = 971177450;
                                    boolean var34 = true;
                                    String var64 = kqmhxpclmo(m1177(), m1162(), var67);
                                    C129.print(var34, var64);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == -820514991) {
                                       var67 = 1936283723;
                                       this.toggleSilent();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == -1689599397) {
                                          return;
                                       }
                                       break label283;
                                    }
                                    break label261;
                                 }

                                 var67 = 1692981095;
                              } else {
                                 var67 = 1692981095;
                              }

                              C52 var23 = this.f1375;
                              String var55 = kqmhxpclmo(m1179(), m1162(), var67);
                              if (var23.is(var55) != (1692981095 ^ var67)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 658946875) {
                                    break label283;
                                 }

                                 var67 = 312855940 ^ var67;
                                 int var59 = mc.thePlayer.inventory.currentItem;
                                 this.f1381 = var59;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != -1301752037) {
                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != -1301752037) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (750679660 ^ var67)) {
                                          int var79 = 803399751 ^ var67;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 505547376
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (852051306 ^ var67)) {
                                             var79 = 1957085931 ^ var67;
                                             throw new RuntimeException("double");
                                          }
                                       }
                                    }
                                 }

                                 var67 = 223830946 ^ var67;
                                 float var61 = C42.getRandomFloat(-89.2F, -89.99F);
                                 this.f1380 = var61;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != -657208821) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != -657208821) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != (1865262254 ^ var67));

                                    int var78 = 701713871 ^ var67;
                                    throw new IllegalAccessException("double");
                                 }

                                 var67 = 584320597 ^ var67;
                                 int var28 = this.getBowSlot();
                                 byte var62 = (byte)(-1506705173 ^ var67);
                                 if (var28 == var62) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != -831260510) {
                                       break label283;
                                    }

                                    var67 ^= 1817562232;
                                    this.toggleSilent();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == -1394762911) {
                                       int var77 = 1163550732 ^ var67;
                                       return;
                                    }
                                    break label261;
                                 }

                                 label276:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var67)) {
                                       case 234901496:
                                          var67 ^= 1716821636;
                                       case 274491795:
                                          break label276;
                                       case 773298231:
                                       default:
                                          break label319;
                                       case 1419397454:
                                    }
                                 }

                                 Item var63 = Items.arrow;
                                 if (this.getItemCount(var63) == (1067114896 ^ var67)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == -53015423) {
                                       var67 = 1971453926 ^ var67;
                                       this.toggleSilent();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 1356395442) {
                                          int var76 = 692134319 ^ var67;
                                          return;
                                       }
                                       break label284;
                                    }
                                    break label261;
                                 }

                                 var67 ^= 1246993859;
                              } else {
                                 var67 ^= 287419188;
                              }

                              super.onEnable();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == -1370758501) {
                                 int var90 = 1980579101 ^ var67;
                                 return;
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != -53015423) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (2059247652 ^ var67)) {
                        int var81 = 1628881753 ^ var67;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 610723944 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (1452733775 ^ var67)) {
                           var81 = 2069209514 ^ var67;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 1732904826 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (1887391778 ^ var67)) {
                              var81 = 1477239765 ^ var67;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == -1143301262 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (1962717375 ^ var67)) {
                                 var81 = 221451447 ^ var67;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == -1370758501 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (555713746 ^ var67)
                                    )
                                  {
                                    var81 = 229764314 ^ var67;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == -1394762911
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (1133542107 ^ var67)) {
                                       var81 = 2133691556 ^ var67;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 65960080
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (1333621417 ^ var67)) {
                                          var81 = 1541473657 ^ var67;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == -820514991
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (702705419 ^ var67)) {
                                             var81 = 759805770 ^ var67;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == -2045863165
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (1195935100 ^ var67)) {
                                                var81 = 496351793 ^ var67;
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

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 1840842555) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (919098636 ^ var67)) {
                     int var99 = 320326231 ^ var67;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == -956503392 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (1911199437 ^ var67)) {
                        var99 = 2142739121 ^ var67;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 188406617 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (1345644085 ^ var67)) {
                           var99 = 1097023352 ^ var67;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 658946875) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (1938114948 ^ var67)) {
                  int var94 = 531545605 ^ var67;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 243308849 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (1693235848 ^ var67)) {
                     var94 = 586105453 ^ var67;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 1807582707 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (596545873 ^ var67)) {
                        var94 = 1999384325 ^ var67;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == -831260510 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (513520080 ^ var67)) {
                           var94 = 842070301 ^ var67;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == -1689599397 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (1722783653 ^ var67)) {
                              var94 = 470774570 ^ var67;
                              throw new IOException("double");
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != 1356395442) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (1152979224 ^ var67)) {
               int var91 = 550670957 ^ var67;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 615165424 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (887868613 ^ var67)) {
                  var91 = 1647119277 ^ var67;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == 750091922 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) == (262425592 ^ var67)) {
                     var91 = 1528548393 ^ var67;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != -1514771613) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var67) != (1696190143 ^ var67));

      int var10000 = 1503796958 ^ var67;
      throw new RuntimeException("double");
   }

   @Override
   public void onDisable() {
      int var29;
      label147: {
         label146: {
            var29 = 1397639475;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1703786086) {
               var29 = 398321458;
               C240.release(this);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1108395632) {
                  break label146;
               }

               var29 = 1216118721;
               C327.release(this);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1139015178) {
                  break label146;
               }

               var29 = 1270613188;
               this.m1157();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1574970914) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1574970914) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 892544883);

                  throw new IllegalAccessException("double");
               }

               var29 = 912584801;
               if (this.f1392 != null) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1289256183) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1289256183) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 112049976);

                     throw new RuntimeException("double");
                  }

                  var29 = 1299749503;
                  this.f1392.release();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1808061434) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1808061434) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 543167696);

                     throw new RuntimeException("double");
                  }

                  var29 = 1088502060;
               } else {
                  var29 = 1088502060;
               }

               this.f1392 = null;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 118081890) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 118081890) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (2000546919 ^ var29));

                  int var37 = 1530940133 ^ var29;
                  throw new RuntimeException("double");
               }

               var29 = 1709920403 ^ var29;
               byte var16 = (byte)(621439423 ^ var29);
               this.f1385 = (boolean)var16;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 676548089) {
                  break label146;
               }

               var29 ^= 1657820658;
               byte var17 = (byte)(1205484621 ^ var29);
               this.f1386 = (boolean)var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1053942378) {
                  break label146;
               }

               var29 = 176700283 ^ var29;
               byte var18 = (byte)(1297221430 ^ var29);
               this.f1387 = (boolean)var18;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1787836850) {
                  break label147;
               }

               var29 ^= 491876174;
               byte var19 = (byte)(1342400632 ^ var29);
               this.f1388 = var19;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -2145696830) {
                  break label147;
               }

               var29 = 1122787006 ^ var29;
               byte var20 = (byte)(-317667015 ^ var29);
               this.f1389 = var20;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1753631184) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1753631184) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (1504347066 ^ var29));

                  int var33 = 2022416834 ^ var29;
                  throw new IOException("double");
               }

               var29 = 2022642672 ^ var29;
               super.onDisable();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1392585139) {
                  int var32 = 1928909219 ^ var29;
                  return;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1703786086) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1109036912 ^ var29)) {
                  int var10000 = 1476153714 ^ var29;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1392585139 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1491797 ^ var29)) {
                     var10000 = 1874087856 ^ var29;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1139015178) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (827363188 ^ var29)) {
               int var38 = 445397877 ^ var29;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 676548089 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (781173763 ^ var29)) {
                  var38 = 999021285 ^ var29;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1053942378 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (640658803 ^ var29)) {
                     var38 = 1652205229 ^ var29;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1108395632 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1051874543 ^ var29)) {
                        var38 = 1808420539 ^ var29;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -2145696830) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1675144765 ^ var29)) {
            int var34 = 653274735 ^ var29;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -993549144 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1128241065 ^ var29)) {
               var34 = 1752313255 ^ var29;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1787836850 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (394355108 ^ var29)) {
                  var34 = 334050409 ^ var29;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   public C239() {
      int var65 = 1569987838;
      C16 var3 = C16.MOVEMENT;
      super("LongJump", var3, "jump further");

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var65)) {
            case 89040312:
            case 749745075:
               var65 = 591128923;
               this.f1394 = 1977016698 ^ f1393;
               var65 = m1180(var65, 1601775529);
               var65 = 1377736820 ^ var65;
               String[] var50 = new String[]{"Vanilla", "Watchdog", "NCP", "AGC"};
               C52 var21 = new C52("Mode", "Vanilla", var50);
               this.f1375 = var21;
               var65 = 1793581231 ^ var65;
               String[] var52 = new String[]{"Standard", "High"};
               C52 var22 = new C52("Watchdog Mode", "Standard", var52);
               this.f1376 = var22;
               var65 = 636759715 ^ var65;
               C295 var23 = new C295("Spoof Y", false);
               this.f1377 = var23;
               var65 = 1377585931 ^ var65;
               this.f1378 = 0;
               var65 = 1267914228 ^ var65;
               this.f1382 = 0;
               var65 = 1925167542 ^ var65;
               C311 var26 = new C311();
               this.f1384 = var26;
               var65 = 1029786595 ^ var65;
               this.f1389 = -1;
               var65 = 1722387468 ^ var65;
               C52 var17 = this.f1376;
               C52 var29 = this.f1375;
               Predicate var34 = var0 -> {
                  int var6 = 1293833566;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1760733938) {
                     var6 = 222854967;
                     String var2 = kqmhxpclmo(m1164(), m1162(), var6);
                     return var0.is(var2);
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1782839736) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1206581630
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1760733938
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 831523453
                     );

                     throw new IOException();
                  }
               };
               var17.addParent(var29, var34);
               var65 = 133165685 ^ var65;
               C295 var19 = this.f1377;
               C52 var31 = this.f1375;
               Predicate var35 = var0 -> {
                  int var6 = 2083203748;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -514239197) {
                     var6 = 2123621811;
                     String var2 = kqmhxpclmo(m1163(), m1162(), var6);
                     return var0.is(var2);
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -190894693) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 2137861453
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -514239197
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 52765186
                     );

                     throw new IllegalAccessException();
                  }
               };
               var19.addParent(var31, var35);
               var65 = 1421734745 ^ var65;
               C41[] var33 = new C41[3];
               C52 var45 = this.f1375;
               var33[0] = var45;
               C52 var47 = this.f1376;
               var33[1] = var47;
               C295 var49 = this.f1377;
               var33[2] = var49;
               this.addSettings(var33);
               int var10000 = 1494127416 ^ var65;
               return;
            case 358200813:
               break;
            case 1711578111:
            default:
               throw new RuntimeException();
         }
      }
   }

   private int m1155() {
      int var22;
      label183: {
         var22 = 1956232836;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1530006493) {
            var22 = 1110107930;
            int var3 = 0;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 290928850) {
               var22 = 1850830059;

               label170:
               while (true) {
                  byte var2 = (byte)(1850830050 ^ var22);
                  if (var3 >= var2) {
                     var22 = m1180(var22, 1810092319);
                     return (byte)(-95600117 ^ var22);
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1921738587) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1921738587) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (426359311 ^ var22));

                     int var40 = 1553201383 ^ var22;
                     throw new RuntimeException("double");
                  }

                  var22 = 306699180 ^ var22;
                  InventoryPlayer var8 = mc.thePlayer.inventory;
                  ItemStack var4 = var8.getStackInSlot(var3);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -524961221) {
                     break;
                  }

                  var22 ^= 1340019143;
                  if (var4 == null) {
                     label148:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                           case 72778065:
                              var22 ^= 327918555;
                              break label148;
                           case 385140599:
                              break;
                           case 1136307161:
                              break label148;
                           case 1847054478:
                           default:
                              break label183;
                        }
                     }
                  } else {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1639107583) {
                        break;
                     }

                     var22 ^= 2080456520;
                     Item var12 = var4.getItem();
                     Item var19 = Items.fire_charge;
                     if (var12 == var19) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                              case 177530427:
                                 int var28 = 2089693585 ^ var22;
                                 return var3;
                              case 604164726:
                                 break;
                              case 674493548:
                              default:
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 764800928) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != (37488413 ^ var22));

                                 int var27 = 1309555492 ^ var22;
                                 throw new RuntimeException("double");
                              case 1370980235:
                                 return var3;
                           }
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 2118438466) {
                        break label183;
                     }

                     var22 ^= 1333106388;
                     if (var4.getItem() instanceof ItemFireball != (12390172 ^ var22)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 99121376) {
                           int var10000 = 872130373 ^ var22;
                           return var3;
                        }
                        break label183;
                     }

                     label158:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                           case 11615895:
                              var22 ^= 553585223;
                              break label158;
                           case 234033709:
                              break;
                           case 899116929:
                           default:
                              break label170;
                           case 1353389642:
                              break label158;
                        }
                     }
                  }

                  var3 += 541197658 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 34613977) {
                     break;
                  }

                  var22 = m1180(var22, 227981035);

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22) != 147599857) {
                        throw null;
                     }

                     throw new IllegalAccessException();
                  } catch (IllegalAccessException var23) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var22)) {
                        case -403899622:
                           var22 = 1465475412 ^ var22;
                           break;
                        case 1856347521:
                           var22 = m1180(var22, 644894087);
                           break;
                        default:
                           throw new IOException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1562898872) {
                        break label183;
                     }

                     var22 = m1180(var22, 1710592732);
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1707785527) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (165917043 ^ var22)) {
               int var33 = 2086838914 ^ var22;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -524961221 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1094523767 ^ var22)) {
                  var33 = 622425293 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1530006493 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (926083573 ^ var22)) {
                     var33 = 1390154809 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1639107583 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1086612955 ^ var22)) {
                        var33 = 2001228915 ^ var22;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 34613977 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (998513612 ^ var22)) {
                           var33 = 644613697 ^ var22;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1856347521 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (303435442 ^ var22)) {
                              var33 = 1720902868 ^ var22;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 290928850 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1220159712 ^ var22)) {
                                 var33 = 324130502 ^ var22;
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

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -403899622) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1640208656 ^ var22)) {
            int var29 = 178169931 ^ var22;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1562898872 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (2000096157 ^ var22)) {
               var29 = 1215111804 ^ var22;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 2118438466 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1760101714 ^ var22)) {
                  var29 = 439547098 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 99121376 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (504961428 ^ var22)) {
                     var29 = 1300383122 ^ var22;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }
   }

   private float m1156() {
      float var4;
      label333: {
         int var76;
         label332: {
            label331: {
               label330: {
                  label329: {
                     label345: {
                        var76 = 1841482687;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 1846959611) {
                           var76 = 188700697;
                           var4 = 180.0F;
                           label316:
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 1509605576) {
                              var76 = 934106504;
                              if (mc.gameSettings.keyBindBack.isKeyDown()) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -1117082559) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 1974546802) {
                                       }
                                    } while (
                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 300158272
                                          || mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -1117082559
                                          || mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 468933149
                                    );

                                    throw new IllegalAccessException("double");
                                 }

                                 var76 = 878454710;
                                 var4 = 0.0F;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -1562296911) {
                                    break label331;
                                 }

                                 var76 = 343189958;
                                 if (mc.gameSettings.keyBindRight.isKeyDown()) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -1549447632) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -1549447632) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 810465015);

                                       throw new IOException("double");
                                    }

                                    var76 = 2141457777;
                                    var4 = -45.0F;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -48206965) {
                                       break label345;
                                    }

                                    var76 = 708521941;
                                 } else {
                                    var76 = m1180(var76, 1045399059);
                                 }

                                 if (mc.gameSettings.keyBindLeft.isKeyDown() == (708521941 ^ var76)) {
                                    int var105 = 1686964731 ^ var76;
                                    break label333;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 1373208233) {
                                    break label332;
                                 }

                                 var76 = 1715379854 ^ var76;
                                 var4 += 45.0F;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 1613597402) {
                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -2015339079) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (586628504 ^ var76)) {
                                          int var101 = 1061729555 ^ var76;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 1613597402
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (792604249 ^ var76)) {
                                             var101 = 1832858718 ^ var76;
                                             throw new RuntimeException("double");
                                          }
                                       }
                                    }
                                 }

                                 var76 = 390998156 ^ var76;

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var76) != 14819675) {
                                       throw null;
                                    }

                                    throw new IllegalAccessException();
                                 } catch (IllegalAccessException var72) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var76)) {
                                       case -2015339079:
                                          var76 = 1902425221 ^ var76;
                                          break;
                                       case -631451974:
                                          var76 = 450045669 ^ var76;
                                          break;
                                       default:
                                          throw new IOException("Error in hash");
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 214301074) {
                                    int var100 = 254712092 ^ var76;
                                    break label333;
                                 }
                                 break label330;
                              }

                              label325:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var76)) {
                                    case 199221786:
                                       var76 = 531630449;
                                       break label325;
                                    case 1343293050:
                                    default:
                                       break label345;
                                    case 1531247042:
                                       break;
                                    case 1991885465:
                                       break label325;
                                 }
                              }

                              if (mc.gameSettings.keyBindForward.isKeyDown() != (531630449 ^ var76)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -41923704) {
                                    break label331;
                                 }

                                 var76 = 882730003 ^ var76;
                                 if (mc.gameSettings.keyBindRight.isKeyDown() != (724397410 ^ var76)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 1500211985) {
                                       break label329;
                                    }

                                    var76 = 1741322942 ^ var76;
                                    var4 = 225.0F;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 1731772130) {
                                       break label332;
                                    }

                                    var76 = 1349902157 ^ var76;
                                 } else {
                                    var76 = 935306739 ^ var76;
                                 }

                                 if (mc.gameSettings.keyBindLeft.isKeyDown() == (479381649 ^ var76)) {
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var76)) {
                                          case 123500554:
                                             int var94 = 1378152127 ^ var76;
                                          case 689375339:
                                             break label333;
                                          case 1003791773:
                                             break;
                                          case 1866927179:
                                          default:
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -631451974) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != (917539450 ^ var76));

                                             int var93 = 1569907178 ^ var76;
                                             throw new IllegalAccessException("double");
                                       }
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -459914104) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -459914104) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != (483871199 ^ var76));

                                    int var92 = 1690104412 ^ var76;
                                    throw new RuntimeException("double");
                                 }

                                 var76 = 1544960038 ^ var76;
                                 var4 -= 45.0F;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 69699002) {
                                    var76 = m1180(var76, 989876433);

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var76) != 256937281) {
                                          throw null;
                                       }

                                       throw new IOException();
                                    } catch (IOException var71) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var76)) {
                                          case -1036177710:
                                             var76 = 2144048127 ^ var76;
                                             break;
                                          case -601554125:
                                             var76 = 1544066627 ^ var76;
                                             break;
                                          default:
                                             throw new IOException("Error in hash");
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 1013035305) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 1013035305) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != (612104975 ^ var76));

                                          int var91 = 766714856 ^ var76;
                                          throw new RuntimeException("double");
                                       }

                                       m1180(var76, 1765412875);
                                       break label333;
                                    }
                                 }
                                 break label345;
                              }

                              var76 = m1180(var76, 32300893);
                              if (mc.gameSettings.keyBindRight.isKeyDown() != (509400620 ^ var76)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -219762336) {
                                    break label316;
                                 }

                                 var76 = 1824477796 ^ var76;
                                 var4 = 270.0F;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -1759763901) {
                                    break label330;
                                 }

                                 var76 = 102086061 ^ var76;
                              } else {
                                 var76 = 1789585353 ^ var76;
                              }

                              if (mc.gameSettings.keyBindLeft.isKeyDown() != (1962291685 ^ var76)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -1481535701) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -1481535701) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != (224848245 ^ var76));

                                    int var88 = 814941369 ^ var76;
                                    throw new IOException("double");
                                 }

                                 var76 ^= 539452034;
                                 var4 -= 90.0F;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -1500865734) {
                                    int var87 = 442987849 ^ var76;
                                    break label333;
                                 }
                                 break label329;
                              }

                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var76)) {
                                    case 43873373:
                                       int var86 = 977278923 ^ var76;
                                    case 909107798:
                                       break label333;
                                    case 1326566932:
                                    default:
                                       break label329;
                                    case 1342120342:
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -219762336) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1093099551 ^ var76)) {
                              int var10000 = 2067733856 ^ var76;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 1509605576 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (601530161 ^ var76)) {
                                 var10000 = 693849771 ^ var76;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -1036177710
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (2085997510 ^ var76)) {
                                    var10000 = 177785711 ^ var76;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 1846959611
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1647367299 ^ var76)) {
                                       var10000 = 1802010164 ^ var76;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 69699002) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1505489908 ^ var76)) {
                           int var95 = 615478959 ^ var76;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -48206965 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (435253789 ^ var76)) {
                              var95 = 11717578 ^ var76;
                              throw new IllegalAccessException();
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 1500211985) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1227461160 ^ var76)) {
                        int var89 = 487359141 ^ var76;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -1500865734 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1722281099 ^ var76)) {
                           var89 = 763329839 ^ var76;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -1759763901) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (516452757 ^ var76)) {
                     int var97 = 373688195 ^ var76;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -601554125 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (548228831 ^ var76)) {
                        var97 = 604960200 ^ var76;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 214301074 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (116557663 ^ var76)) {
                           var97 = 1413698403 ^ var76;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != -41923704) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1447939848 ^ var76)) {
                  int var106 = 732143858 ^ var76;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == -1562296911 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (303836047 ^ var76)) {
                     var106 = 291806750 ^ var76;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) != 1731772130) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (1265791361 ^ var76)) {
               int var103 = 1684525254 ^ var76;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == 1373208233 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var76) == (465112224 ^ var76)) {
                  var103 = 1293637231 ^ var76;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      float var28 = MathHelper.wrapAngleTo180_float(mc.thePlayer.rotationYaw);
      float var60 = var4 % 360.0F;
      float var29 = var28 + var60;
      float var30 = var29 + 360.0F;
      return var30 % 360.0F;
   }

   private void m1157() {
      int var16 = 1927417871;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1760526213) {
         var16 = 1317756167;
         boolean var2 = false;
         this.f1387 = var2;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 1952114746) {
            var16 = 1960408961;
            if (!mc.isCallingFromMinecraftThread()) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -1496597493) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -1496597493) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 81835074);

                  throw new IOException("double");
               }

               var16 = 145774288;
               Minecraft var5 = mc;
               Runnable var13 = this::m1157;
               var5.addScheduledTask(var13);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 1166194304) {
                  return;
               }
            } else {
               var16 = m1180(var16, 1261851307);
               if (this.f1392 == null) {
                  m1180(var16, 313431656);
                  return;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -8836783) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -8836783) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != (1678223246 ^ var16));

                  int var24 = 797692247 ^ var16;
                  throw new IOException("double");
               }

               var16 = 1032217410 ^ var16;
               this.f1392.flushAll();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 323629888) {
                  int var23 = 791213354 ^ var16;
                  return;
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1952114746) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1022416830 ^ var16)) {
            int var10000 = 1599423831 ^ var16;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 1779276305 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (938269868 ^ var16)) {
               var10000 = 1453468057 ^ var16;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 323629888 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1783368718 ^ var16)) {
                  var10000 = 1627808242 ^ var16;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1760526213 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1796463011 ^ var16)) {
                     var10000 = 1861676948 ^ var16;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 1166194304 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1964085482 ^ var16)) {
                        var10000 = 952407494 ^ var16;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      }
   }

   private void m1158() {
      int var14;
      label72: {
         var14 = 1809884229;
         label64:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1594171947) {
            var14 = 929017428;
            if (this.f1392 != null) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1157795167) {
                  break label64;
               }

               var14 = 1188346812;
               if (this.f1392.isActive()) {
                  m1180(var14, 265656342);
                  return;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 916839906) {
                  break label64;
               }

               var14 = 1223387622;
            } else {
               label55:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14)) {
                     case 141082449:
                     default:
                        break label72;
                     case 189355677:
                        var14 = 1223387622;
                     case 1172441485:
                        break label55;
                     case 1561689449:
                  }
               }
            }

            byte var3 = (byte)(1223387640 ^ var14);
            Predicate var11 = var1 -> {
               int var6 = 1554702515;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -447281766) {
                  return this.f1387;
               } else {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -447281766) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 726106441
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1248755295
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 77846621
                  );

                  throw new IllegalAccessException();
               }
            };
            C73.BlockHandle var10 = C73.blockInbound(this, var3, var11);
            this.f1392 = var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1197166386) {
               int var18 = 32131660 ^ var14;
               return;
            }
            break label72;
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1208556882) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1559501970 ^ var14)) {
               int var10000 = 648009618 ^ var14;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 916839906 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (299318121 ^ var14)) {
                  var10000 = 1586996200 ^ var14;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1157795167 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (547925339 ^ var14)) {
                     var10000 = 276307483 ^ var14;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1594171947 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (456372173 ^ var14)) {
                        var10000 = 527287363 ^ var14;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1197166386) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != (687092588 ^ var14));

      int var19 = 1202889223 ^ var14;
      throw new IOException("double");
   }

   static {
      f1395[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1395[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
      f1395[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
      f1395[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
      f1395[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
      f1395[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
      f1395[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
      f1395[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
      f1395[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
      f1395[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
      f1395[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f1395[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f1395[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
      f1395[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
      f1395[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
      f1395[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
      f1395[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
      f1395[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
      f1395[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(-9117269910579312148L).nextInt();
      f1393 = 367383291 ^ var3;
   }

   public static String kqmhxpclmo(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m1162() {
      return new byte[]{
         41,
         33,
         4,
         83,
         24,
         18,
         8,
         38,
         26,
         91,
         20,
         91,
         9,
         47,
         107,
         117,
         101,
         13,
         80,
         107,
         52,
         80,
         36,
         3,
         121,
         114,
         3,
         10,
         11,
         1,
         43,
         109,
         16,
         69,
         123,
         91,
         79,
         50,
         113,
         73,
         52,
         32,
         25,
         121,
         26,
         102,
         25,
         75,
         55,
         3,
         64,
         125,
         115,
         105,
         21,
         127,
         20,
         81,
         87,
         86,
         10,
         75,
         51,
         100,
         50,
         109,
         99,
         80,
         62,
         20,
         100,
         74,
         19,
         70,
         39,
         121,
         98,
         20,
         32
      };
   }

   private static byte[] m1163() {
      return new byte[]{-27, -17, 54, 55, 46, 65, 57, 106, 43, 9, 38, 2, 59, 120, 93, 40, 84, 82};
   }

   private static byte[] m1164() {
      return new byte[]{-27, -20, 54, 60, 45, 71, 49, 100, 45, 10, 38, 1, 49, 126, 95, 35, 83, 93};
   }

   private static byte[] m1165() {
      return new byte[]{-30, -20, 48, 44, 41, 103, 57, 69};
   }

   private static byte[] m1166() {
      return new byte[]{-26, -26, 49, 49, 42, 70, 63, 103, 44, 9, 44, 6, 60, 121, 94, 45, 80, 92};
   }

   private static byte[] m1167() {
      return new byte[]{-18, -22, 54, 50, 32, 67, 60, 123, 40, 11, 32, 5, 62, 123, 91, 32};
   }

   private static byte[] m1168() {
      return new byte[]{-18, -18, 54, 37, 33, 96, 57, 92};
   }

   private static byte[] m1169() {
      return new byte[]{-30, -22, 50, 51, 42, 69, 58, 103, 47, 12, 34, 4, 59, 125, 89, 47, 80, 94, 102, 124};
   }

   private static byte[] m1170() {
      return new byte[]{-18, -17, 53, 61, 45, 68, 63, 99, 43, 1, 37, 2, 48, 126, 92, 45, 84, 91};
   }

   private static byte[] m1171() {
      return new byte[]{-26, -21, 49, 46, 33, 78, 61, 113, 46, 2};
   }

   private static byte[] m1172() {
      return new byte[]{
         -26,
         -24,
         49,
         34,
         42,
         77,
         61,
         98,
         35,
         11,
         37,
         15,
         60,
         121,
         89,
         47,
         80,
         87,
         105,
         126,
         5,
         18,
         17,
         93,
         75,
         41,
         54,
         89,
         50,
         80,
         26,
         123,
         37,
         29,
         73,
         24,
         122,
         112
      };
   }

   private static byte[] m1173() {
      return new byte[]{-26, -26, 54, 55, 42, 74, 59, 97, 47, 8, 37, 11, 59, 120, 89, 35, 86, 89};
   }

   private static byte[] m1174() {
      return new byte[]{-27, -17, 55, 47, 33, 75, 63, 118, 42, 4};
   }

   private static byte[] m1175() {
      return new byte[]{-30, -21, 50, 55, 32, 70, 63, 97, 42, 13, 33, 5, 58, 115, 94, 45, 86, 90};
   }

   private static byte[] m1176() {
      return new byte[]{-26, -24, 51, 37, 47, 109, 56, 81};
   }

   private static byte[] m1177() {
      return new byte[]{
         -18,
         -23,
         53,
         33,
         47,
         74,
         60,
         102,
         42,
         14,
         35,
         14,
         56,
         118,
         92,
         53,
         80,
         29,
         105,
         58,
         5,
         8,
         19,
         90,
         77,
         35,
         51,
         19,
         60,
         118,
         26,
         51,
         39,
         3,
         78,
         14,
         118,
         103,
         64,
         25,
         3,
         123,
         45,
         32
      };
   }

   private static byte[] m1178() {
      return new byte[]{-30, -24, 52, 48, 42, 66, 63, 97, 35, 13, 34, 3, 61, 121, 90, 45, 86, 83};
   }

   private static byte[] m1179() {
      return new byte[]{-26, -24, 61, 32, 33, 109, 57, 85};
   }

   private static int m1180(int var0, int var1) {
      return var0 ^ var1;
   }
}
