package a.modules.impl.combat;

import java.awt.Color;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.ThreadQuickExitException;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S06PacketUpdateHealth;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S0BPacketAnimation;
import net.minecraft.network.play.server.S13PacketDestroyEntities;
import net.minecraft.network.play.server.S14PacketEntity;
import net.minecraft.network.play.server.S18PacketEntityTeleport;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.network.play.server.S40PacketDisconnect;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C282 extends C72 {
   private static final Vec3 f1660;
   private final C60 f1661;
   private final C60 f1662;
   private final C60 f1663;
   private final C60 f1664;
   private final C60 f1665;
   private final C60 f1666;
   private final C295 f1667;
   private final Queue<C282.TimedPacket> f1668;
   private final Object f1669;
   private final C163 f1670;
   private volatile EntityPlayer f1671;
   private volatile long f1672;
   private static int f1673;
   private transient int f1674;
   private static String[] f1675 = new String[18];

   public C282() {
      int var106 = 363120871;
      C16 var3 = C16.COMBAT;
      super("BackTrack", var3, "Delays inbound packets while tracking the last attacked player.");
      m1488(var106, 1485933576);
      var106 = 1295336687;
      this.f1674 = 714766814 ^ f1673;
      var106 = m1488(var106, 1668118505);
      var106 = 1722483737 ^ var106;
      C60 var24 = new C60("Min latency", 50.0, 1000.0, 10.0, 10.0);
      this.f1661 = var24;
      var106 = 1119424595 ^ var106;
      C60 var25 = new C60("Max latency", 100.0, 1000.0, 10.0, 10.0);
      this.f1662 = var25;
      var106 = 2075023954 ^ var106;
      C60 var26 = new C60("Min distance", 0.0, 3.0, 0.0, 0.1);
      this.f1663 = var26;
      var106 = 976114512 ^ var106;
      C60 var27 = new C60("Max distance", 6.0, 10.0, 0.0, 0.1);
      this.f1664 = var27;
      var106 = 1226488726 ^ var106;
      C60 var28 = new C60("Stop on target HurtTime", -1.0, 10.0, -1.0, 1.0);
      this.f1665 = var28;
      var106 = 1815909767 ^ var106;
      C60 var29 = new C60("Stop on self HurtTime", -1.0, 10.0, -1.0, 1.0);
      this.f1666 = var29;
      var106 = 2036736665 ^ var106;
      C295 var30 = new C295("Draw real position", true);
      this.f1667 = var30;
      var106 = 1407762542 ^ var106;
      ConcurrentLinkedQueue var31 = new ConcurrentLinkedQueue();
      this.f1668 = var31;
      var106 = 156295311 ^ var106;
      Object var32 = new Object();
      this.f1669 = var32;
      var106 = 598598663 ^ var106;
      C163 var33 = new C163();
      this.f1670 = var33;
      var106 = 2141863409 ^ var106;
      C41[] var35 = new C41[7];
      C60 var62 = this.f1661;
      var35[0] = var62;
      C60 var64 = this.f1662;
      var35[1] = var64;
      C60 var66 = this.f1663;
      var35[2] = var66;
      C60 var68 = this.f1664;
      var35[3] = var68;
      C60 var70 = this.f1665;
      var35[4] = var70;
      C60 var72 = this.f1666;
      var35[5] = var72;
      C295 var74 = this.f1667;
      var35[6] = var74;
      this.addSettings(var35);
      int var10000 = 1417341599 ^ var106;
   }

   @Override
   public void onEnable() {
      int var6 = 1170300996;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 772473378) {
         var6 = 1367714336;
         this.m1484();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1943187198) {
            var6 = 2059008447;
            this.m1485();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -707801605) {
               var6 = 214252434;
               super.onEnable();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1714019472) {
                  return;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -707801605) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1865770006 ^ var6)) {
               int var10000 = 913117662 ^ var6;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1714019472 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1753331829 ^ var6)) {
                  var10000 = 300216992 ^ var6;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1943187198 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (221667699 ^ var6)) {
                     var10000 = 1918382612 ^ var6;
                     throw new RuntimeException();
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 772473378) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1177994150);

         throw new RuntimeException("double");
      }
   }

   @Override
   public void onDisable() {
      int var6 = 1443028558;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1340673422) {
         var6 = 1431292303;
         this.m1481();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1434563462) {
            var6 = 1713482198;
            this.m1485();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 822955699) {
               var6 = 1722022848;
               super.onDisable();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 891280899) {
                  return;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 891280899) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (921107010 ^ var6)) {
               int var10000 = 923794805 ^ var6;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1434563462 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1340545469 ^ var6)) {
                  var10000 = 799905077 ^ var6;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 822955699 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1126149202 ^ var6)) {
                     var10000 = 1505041522 ^ var6;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -90490750 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (454377671 ^ var6)) {
                        var10000 = 1147977874 ^ var6;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1340673422) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1175058032);

         throw new IOException("double");
      }
   }

   @Override
   public void onAttackEvent(C286 var1) {
      int var54;
      label210: {
         label186: {
            label195: {
               var54 = 577221384;
               label183:
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 322803777) {
                  var54 = 118617119;
                  if (!this.isEnabled()) {
                     m1488(var54, 966370148);
                     return;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 948936952) {
                     break label195;
                  }

                  var54 = 1829658948;
                  if (!this.isInGame()) {
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var54)) {
                           case 55292285:
                           case 2084543015:
                              return;
                           case 1754999656:
                              break;
                           case 1929397000:
                           default:
                              break label186;
                        }
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 1752369699) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 1752369699) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 1698905559);

                     throw new IOException("double");
                  }

                  var54 = 1704246237;
                  if (!(var1.getTargetEntity() instanceof EntityPlayer)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 749068011) {
                        return;
                     }
                     break label210;
                  }

                  var54 = m1488(var54, 1035984585);
                  this.m1475();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -1050990430) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -1050990430) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != (1527661405 ^ var54));

                     int var67 = 2100441524 ^ var54;
                     throw new RuntimeException("double");
                  }

                  var54 = 1023357953 ^ var54;
                  EntityPlayer var5 = (EntityPlayer)var1.getTargetEntity();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 648186027) {
                     break label210;
                  }

                  var54 = 1882104345 ^ var54;
                  EntityPlayer var34 = this.f1671;
                  if (var5 != var34) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -1479042976) {
                        break label186;
                     }

                     var54 = 176826191 ^ var54;
                     C163 var20 = this.f1670;
                     var20.setBaseFrom(var5);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -209280488) {
                        break label183;
                     }

                     var54 = 487582215 ^ var54;
                  } else {
                     var54 = m1488(var54, 394644808);
                  }

                  this.f1671 = var5;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 469365280) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 469365280) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != (2120248558 ^ var54));

                     int var66 = 1651389473 ^ var54;
                     throw new IOException("double");
                  }

                  var54 = 2005677162 ^ var54;
                  EntityPlayerSP var23 = mc.thePlayer;
                  double var6 = var23.getDistanceToEntity(var5);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -1483189901) {
                     break label195;
                  }

                  var54 = 739388469 ^ var54;
                  double var43 = this.f1663.getValue();
                  double var74;
                  if (((var74 = var6 - var43) == 0.0 ? 0 : (var74 < 0.0 ? -1 : 1)) < (1491150363 ^ var54)) {
                     m1488(var54, 751209074);
                     return;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -955698982) {
                     break label210;
                  }

                  var54 = 399572484 ^ var54;
                  double var48 = this.f1664.getValue();
                  double var75;
                  if (((var75 = var6 - var48) == 0.0 ? 0 : (var75 < 0.0 ? -1 : 1)) <= (1328666655 ^ var54)) {
                     var54 = 1703413503 ^ var54;
                     long var39 = this.m1477();
                     this.f1672 = var39;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 1439627009) {
                        int var65 = 1433910175 ^ var54;
                        return;
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 1439627009) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != (1656575763 ^ var54));

                     int var64 = 1586457157 ^ var54;
                     throw new RuntimeException("double");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 2039398650) {
                     int var63 = 991327350 ^ var54;
                     return;
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -196953127) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1974682142 ^ var54)) {
                     int var10000 = 808508182 ^ var54;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 322803777 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1713254785 ^ var54)) {
                        var10000 = 396630356 ^ var54;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 2039398650 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1129411573 ^ var54)) {
                           var10000 = 1360727228 ^ var54;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -209280488 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1312468064 ^ var54)) {
                              var10000 = 380249871 ^ var54;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -26006533 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (273715372 ^ var54)) {
                                 var10000 = 1561660888 ^ var54;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -1589812405
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1433200324 ^ var54)) {
                                    var10000 = 1656524086 ^ var54;
                                    throw new RuntimeException();
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -1483189901) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (691425356 ^ var54)) {
                  int var72 = 1228188967 ^ var54;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 948936952 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (914522433 ^ var54)) {
                     var72 = 1187253134 ^ var54;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -1479042976) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != (1147028589 ^ var54));

         int var71 = 2066733176 ^ var54;
         throw new RuntimeException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 749068011) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1530324447 ^ var54)) {
            int var68 = 816686986 ^ var54;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -955698982 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1780558686 ^ var54)) {
               var68 = 439289690 ^ var54;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 648186027 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (2023968264 ^ var54)) {
                  var68 = 2072642131 ^ var54;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   @Override
   public void onUpdateEvent(C403 var1) {
      int var54 = 1317663472;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 1951373186) {
         var54 = 389568036;
         this.m1475();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -1178423008) {
            var54 = 38869971;
            EntityPlayer var7 = this.f1671;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 310959768) {
               label177: {
                  label152: {
                     label178: {
                        label150: {
                           var54 = 659066157;
                           if (this.isInGame()) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 977561961) {
                                 break label178;
                              }

                              var54 = 1396435883;
                              if (var7 != null) {
                                 var54 = m1488(var54, 897796421);
                                 Vec3 var8 = this.f1670.getBase();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 902109043) {
                                    break label178;
                                 }

                                 var54 ^= 2120593963;
                                 EntityPlayerSP var21 = mc.thePlayer;
                                 double var34 = var8.xCoord;
                                 double var49 = var8.yCoord;
                                 double var51 = var8.zCoord;
                                 double var9 = var21.getDistance(var34, var49, var51);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -957839832) {
                                    break label152;
                                 }

                                 label166: {
                                    var54 ^= 1333943830;
                                    double var42 = this.f1663.getValue();
                                    double var70;
                                    if (((var70 = var9 - var42) == 0.0 ? 0 : (var70 < 0.0 ? -1 : 1)) >= (1465863891 ^ var54)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -1157990758) {
                                          break label177;
                                       }

                                       var54 ^= 1913653369;
                                       double var47 = this.f1664.getValue();
                                       double var71;
                                       if (((var71 = var9 - var47) == 0.0 ? 0 : (var71 < 0.0 ? -1 : 1)) <= (625952426 ^ var54)) {
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var54)) {
                                                case 70965026:
                                                   break;
                                                case 139050406:
                                                   var54 ^= 1428266990;
                                                   break label166;
                                                case 1572032101:
                                                default:
                                                   break label152;
                                                case 1632983739:
                                                   break label166;
                                             }
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 712652113) {
                                          break label178;
                                       }

                                       var54 ^= 1986717298;
                                    } else {
                                       label141:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var54)) {
                                             case 155779047:
                                                var54 ^= 75165195;
                                             case 1483786778:
                                                break label141;
                                             case 1812986505:
                                             default:
                                                break label150;
                                             case 2103415008:
                                          }
                                       }
                                    }

                                    this.f1672 = 0L;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -1725102398) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -1725102398) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != (867761813 ^ var54));

                                       int var62 = 210987267 ^ var54;
                                       throw new IOException("double");
                                    }

                                    var54 ^= 592148892;
                                 }

                                 String var39 = this.m1478();
                                 this.setSuffix(var39);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -2089367005) {
                                    int var61 = 595233065 ^ var54;
                                    return;
                                 }
                                 break label177;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -1713414822) {
                                 break label178;
                              }

                              var54 = 750545504;
                           } else {
                              var54 = m1488(var54, 200599373);
                           }

                           String var32 = this.m1478();
                           this.setSuffix(var32);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 1709396737) {
                              int var69 = 353598964 ^ var54;
                              return;
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 1709396737) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != (830782432 ^ var54));

                        int var68 = 1874337549 ^ var54;
                        throw new IOException("double");
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != 902109043) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1115214167 ^ var54)) {
                           int var64 = 292068282 ^ var54;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 977561961 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (679846104 ^ var54)) {
                              var64 = 1235738827 ^ var54;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 712652113 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1576804383 ^ var54)) {
                                 var64 = 623783864 ^ var54;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -1713414822 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (85164859 ^ var54)) {
                                    var64 = 1858545078 ^ var54;
                                    throw new RuntimeException();
                                 }
                              }
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -957839832) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != (727922018 ^ var54));

                  int var63 = 342673090 ^ var54;
                  throw new IOException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -1734179990) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (879577708 ^ var54)) {
                     int var58 = 1512972570 ^ var54;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -1157990758 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1135339926 ^ var54)) {
                        var58 = 685260118 ^ var54;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == -2089367005 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (792829639 ^ var54)) {
                           var58 = 1431832498 ^ var54;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) != -1178423008) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (481751452 ^ var54)) {
            int var10000 = 462113681 ^ var54;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 310959768 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1989617568 ^ var54)) {
               var10000 = 286424920 ^ var54;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == 1951373186 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var54) == (1778329898 ^ var54)) {
                  var10000 = 530810738 ^ var54;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   @Override
   public void onTickEvent(C320 var1) {
      int var16;
      label118: {
         label110: {
            var16 = 863657827;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1680671975) {
               var16 = 1015435664;
               if (!var1.isPre()) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -466449279) {
                     return;
                  }
               } else {
                  label101:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var16)) {
                        case 88343169:
                           var16 = 1456395930;
                        case 339865010:
                           this.m1480();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1233734446) {
                              var16 = 363801590 ^ var16;
                              if (this.m1483() == (1130495340 ^ var16)) {
                                 m1488(var16, 1196344840);
                                 return;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 454028130) {
                                 break label118;
                              }

                              var16 ^= 1574539988;
                              if (this.f1671 == null) {
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var16)) {
                                       case 193283788:
                                          int var20 = 446125276 ^ var16;
                                          return;
                                       case 891896772:
                                          return;
                                       case 1016526991:
                                          break;
                                       case 1967804892:
                                       default:
                                          break label118;
                                    }
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -171737664) {
                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -171737664) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (2072564974 ^ var16)) {
                                       int var18 = 1805799309 ^ var16;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 561634080
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (19661144 ^ var16)) {
                                          var18 = 1005636569 ^ var16;
                                          throw new IOException("double");
                                       }
                                    }
                                 }
                              }

                              var16 = 1224502236 ^ var16;
                              C163 var11 = this.f1670;
                              EntityPlayer var12 = this.f1671;
                              var11.setBaseFrom(var12);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1306516702) {
                                 int var17 = 1382760192 ^ var16;
                                 return;
                              }
                              break label110;
                           }
                           break label101;
                        case 192747186:
                           break;
                        case 202005777:
                        default:
                           break label110;
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -1363259357) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (2055800935 ^ var16)) {
                  int var22 = 142707845 ^ var16;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -466449279 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (649357375 ^ var16)) {
                     var22 = 1482368794 ^ var16;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1680671975 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (741023158 ^ var16)) {
                        var22 = 870408034 ^ var16;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1233734446 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (828979568 ^ var16)) {
                           var22 = 1825143414 ^ var16;
                           throw new IOException();
                        }
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -1306516702) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != (1064295277 ^ var16));

         int var10000 = 728388879 ^ var16;
         throw new IllegalAccessException("double");
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 454028130) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != (903556469 ^ var16));

      int var21 = 1514377347 ^ var16;
      throw new IllegalAccessException("double");
   }

   @Override
   public void onPacketReceiveEvent(C39 var1) {
      int var61;
      label413: {
         label451: {
            label452: {
               label410: {
                  label409: {
                     label408: {
                        label426: {
                           var61 = 1865687471;
                           label389:
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 2040597883) {
                              var61 = 780325380;
                              if (!this.isEnabled()) {
                                 m1488(var61, 1332480884);
                                 return;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1947635745) {
                                 break label426;
                              }

                              var61 = 122658184;
                              if (!this.isInGame()) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 981265472) {
                                    return;
                                 }
                                 break label408;
                              }

                              label404:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                                    case 114992352:
                                       var61 = 1697554588;
                                    case 944625690:
                                       break label404;
                                    case 1686692693:
                                    default:
                                       break label408;
                                    case 2102244677:
                                 }
                              }

                              Packet var6 = var1.getPacket();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 695534819) {
                                 break label409;
                              }

                              var61 ^= 1164668409;
                              if (var6 == null) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 36596521) {
                                    int var94 = 17137901 ^ var61;
                                    return;
                                 }

                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 36596521) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (2025671213 ^ var61));

                                 int var93 = 310794146 ^ var61;
                                 throw new RuntimeException("double");
                              }

                              label396:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                                    case 164857741:
                                    default:
                                       break label426;
                                    case 243735990:
                                       var61 ^= 1775059014;
                                    case 1124956244:
                                       break label396;
                                    case 1896796298:
                                 }
                              }

                              EntityPlayer var7 = this.f1671;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1279551770) {
                                 break label410;
                              }

                              var61 ^= 1105767216;
                              if (var7 != null) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1124151448) {
                                    break label451;
                                 }

                                 var61 ^= 1990660466;
                                 if (this.m1472(var7) != (2126985057 ^ var61)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -163988725) {
                                       var61 ^= 802510493;
                                       this.m1481();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -2003628062) {
                                          int var10000 = 1899482491 ^ var61;
                                          return;
                                       }
                                       break label413;
                                    }
                                    break label451;
                                 }

                                 var61 = 1104314862 ^ var61;
                              } else {
                                 var61 = m1488(var61, 930451612);
                              }

                              int var22 = mc.thePlayer.ticksExisted;
                              byte var51 = (byte)(1058387611 ^ var61);
                              if (var22 < var51) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -122833799) {
                                    var61 = 1959315188 ^ var61;
                                    this.m1484();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1592493018) {
                                       int var91 = 1052250549 ^ var61;
                                       return;
                                    }

                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1592493018) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (1078429002 ^ var61));

                                    int var90 = 1450059811 ^ var61;
                                    throw new IllegalAccessException("double");
                                 }

                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -122833799) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (2103714632 ^ var61));

                                 int var89 = 30862287 ^ var61;
                                 throw new RuntimeException("double");
                              }

                              var61 = m1488(var61, 1174326694);
                              if (var7 == null) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -681846453) {
                                    var61 ^= 619522483;
                                    this.m1481();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -265120558) {
                                       int var88 = 2017638534 ^ var61;
                                       return;
                                    }
                                    break label413;
                                 }
                                 break label451;
                              }

                              var61 = m1488(var61, 812848870);
                              if (var6 instanceof S08PacketPlayerPosLook == (1251503567 ^ var61)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1422093946) {
                                    break label408;
                                 }

                                 var61 ^= 1731403123;
                                 if (var6 instanceof S40PacketDisconnect == (766210236 ^ var61)) {
                                    label372:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                                          case 142346183:
                                             var61 ^= 699300387;
                                             break label372;
                                          case 337545883:
                                             break;
                                          case 941389139:
                                          default:
                                             break label452;
                                          case 1054867597:
                                             break label372;
                                       }
                                    }

                                    if (var6 instanceof S13PacketDestroyEntities != (67439263 ^ var61)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 539514104) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 539514104) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (616110227 ^ var61));

                                          int var71 = 48278289 ^ var61;
                                          throw new IOException("double");
                                       }

                                       var61 ^= 2032754901;
                                       S13PacketDestroyEntities var53 = (S13PacketDestroyEntities)var6;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -379366829) {
                                          break label451;
                                       }

                                       var61 ^= 1751484104;
                                       if (this.m1473(var53, var7) != (357166210 ^ var61)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1437637616) {
                                             break label413;
                                          }

                                          var61 = 422445186 ^ var61;
                                          this.m1481();
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1665097728) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1665097728) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (620951559 ^ var61));

                                             int var70 = 568762194 ^ var61;
                                             throw new RuntimeException("double");
                                          }

                                          var61 = 1031697925 ^ var61;
                                          this.m1485();
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1999843287) {
                                             int var69 = 958023357 ^ var61;
                                             return;
                                          }
                                          break label451;
                                       }

                                       label363:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                                             case 155135858:
                                                var61 ^= 1196951609;
                                             case 895593725:
                                                break label363;
                                             case 1574202586:
                                             default:
                                                break label410;
                                             case 1589662578:
                                          }
                                       }
                                    } else {
                                       var61 ^= 1444212260;
                                    }

                                    label423: {
                                       if (var6 instanceof S14PacketEntity == (1376904379 ^ var61)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1869666854) {
                                             break label451;
                                          }

                                          var61 = 2070941825 ^ var61;
                                          if (var6 instanceof S18PacketEntityTeleport == (694285370 ^ var61)) {
                                             var61 = 1059532133 ^ var61;
                                             break label423;
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1259315665) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1259315665) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (1891246916 ^ var61));

                                             int var72 = 1684583648 ^ var61;
                                             throw new RuntimeException("double");
                                          }

                                          var61 = 267791768 ^ var61;
                                       } else {
                                          var61 = m1488(var61, 1954954521);
                                       }

                                       C163 var39 = this.f1670;
                                       WorldClient var58 = mc.theWorld;
                                       var39.handlePacket(var6, var58, var7);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 884919569) {
                                          break label426;
                                       }

                                       var61 ^= 819003645;
                                    }

                                    if (var1.isCancelled() != (373741919 ^ var61)) {
                                       m1488(var61, 2127551658);
                                       return;
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1305031944) {
                                       break label409;
                                    }

                                    var61 ^= 1529301378;
                                    if (this.m1474(var6) == (1298239709 ^ var61)) {
                                       label325:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                                             case 99435981:
                                                var61 ^= 364232370;
                                                break label325;
                                             case 510847338:
                                                break;
                                             case 999632989:
                                             default:
                                                break label451;
                                             case 1878903923:
                                                break label325;
                                          }
                                       }

                                       this.m1479(var6);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -962497670) {
                                          var61 = 616506550 ^ var61;
                                          var1.cancel();
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -480749877) {
                                             int var75 = 644296530 ^ var61;
                                             return;
                                          }

                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -480749877) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (1253723744 ^ var61));

                                          int var74 = 678895031 ^ var61;
                                          throw new IOException("double");
                                       }
                                       break label409;
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1795983082) {
                                       int var73 = 635999528 ^ var61;
                                       return;
                                    }
                                    break label426;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1834714593) {
                                    break label389;
                                 }

                                 var61 ^= 2003699908;
                              } else {
                                 label381:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                                       case 8855129:
                                          var61 ^= 274535863;
                                       case 10831821:
                                          break label381;
                                       case 271618820:
                                       default:
                                          break label409;
                                       case 1013865973:
                                    }
                                 }
                              }

                              this.m1481();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -701774910) {
                                 break label452;
                              }

                              var61 ^= 969366366;
                              this.m1485();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 403773747) {
                                 int var76 = 1838474901 ^ var61;
                                 return;
                              }
                              break label409;
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 2040597883) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (2106087804 ^ var61)) {
                                 int var67 = 1245717144 ^ var61;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1834714593 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (725466321 ^ var61)) {
                                    var67 = 711072810 ^ var61;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1947635745) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (519046316 ^ var61)) {
                              int var101 = 1377581910 ^ var61;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 884919569 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1098361721 ^ var61)) {
                                 var101 = 2104269749 ^ var61;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1795983082 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (117898939 ^ var61)) {
                                    var101 = 714423515 ^ var61;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1422093946) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (599204440 ^ var61)) {
                           int var99 = 587742909 ^ var61;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 981265472 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (13634279 ^ var61)) {
                              var99 = 193477468 ^ var61;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -962497670) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1536211942 ^ var61)) {
                        int var95 = 1909068897 ^ var61;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 695534819 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (196137520 ^ var61)) {
                           var95 = 1058721965 ^ var61;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1305031944 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (514468395 ^ var61)) {
                              var95 = 601336735 ^ var61;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 403773747 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1303002748 ^ var61)) {
                                 var95 = 1116620122 ^ var61;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1279551770) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (458992545 ^ var61));

               int var92 = 46747630 ^ var61;
               throw new IllegalAccessException("double");
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -701774910) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (947866157 ^ var61));

            int var77 = 876190149 ^ var61;
            throw new RuntimeException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -681846453) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (382813360 ^ var61)) {
               int var78 = 719881557 ^ var61;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1869666854 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (789837601 ^ var61)) {
                  var78 = 755479439 ^ var61;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -379366829 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1594148458 ^ var61)) {
                     var78 = 179225353 ^ var61;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1999843287 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (523193043 ^ var61)) {
                        var78 = 769282175 ^ var61;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -163988725 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (533202891 ^ var61)) {
                           var78 = 386774070 ^ var61;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1124151448 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (48445253 ^ var61)) {
                              var78 = 1132461149 ^ var61;
                              throw new RuntimeException();
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1145581483) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1463373355 ^ var61)) {
            int var84 = 431991117 ^ var61;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -265120558 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1948690405 ^ var61)) {
               var84 = 606828387 ^ var61;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1437637616 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (140081581 ^ var61)) {
                  var84 = 1755952845 ^ var61;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -2003628062 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1699939817 ^ var61)) {
                     var84 = 1319399469 ^ var61;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      }
   }

   @Override
   public void onWorldEvent(C102 var1) {
      int var8 = 903972411;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1358155303) {
         var8 = 2030560263;
         if (var1 instanceof C102.Unload) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -935387077) {
               var8 = 490715691;
               this.m1481();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -369241768) {
                  var8 = 1519128198;
                  this.m1485();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -731876302) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -731876302) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1652295699);

                     throw new RuntimeException("double");
                  }

                  return;
               }
            }
         } else {
            label54:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var8)) {
                  case 134203156:
                     break;
                  case 176107722:
                  case 1378670261:
                     return;
                  case 531313517:
                  default:
                     break label54;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -935387077) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (2035763748 ^ var8)) {
               int var10000 = 1645762508 ^ var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -369241768 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1837725485 ^ var8)) {
                  var10000 = 1959959110 ^ var8;
                  throw new IOException();
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1358155303) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 194243068
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1293564528
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1143247653
         );

         throw new IOException("double");
      }
   }

   @Override
   public void onRender3DEvent(C363 var1) {
      int var130;
      label266: {
         label297: {
            label264: {
               label275: {
                  var130 = 560919584;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == 192389377) {
                     var130 = 1040991194;
                     if (!this.f1667.isEnabled()) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == -262005039) {
                           return;
                        }
                        break label266;
                     }

                     var130 = 222868596;
                     EntityPlayer var17 = this.f1671;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != 1782948768) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != 1782948768) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != 296759752);

                        throw new IOException("double");
                     }

                     var130 = 1985290740;
                     if (var17 == null) {
                        m1488(var130, 1818991291);
                        return;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != -1297543261) {
                        break label275;
                     }

                     var130 = 975964536;
                     if (var17.isDead) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == -782218303) {
                           return;
                        }
                        break label266;
                     }

                     label261:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var130)) {
                           case 11888756:
                              var130 = 609828954;
                           case 467471602:
                              long var34 = this.f1672;
                              Vec3 var39;
                              long var164;
                              if (((var164 = var34 - 0L) == 0L ? 0 : (var164 < 0L ? -1 : 1)) > (609828954 ^ var130)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != 583664337) {
                                    break label264;
                                 }

                                 var130 = 1225198834 ^ var130;
                                 var39 = this.f1670.getBase();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != 1794270531) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != 1794270531) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != (74734978 ^ var130));

                                    int var10000 = 2105822892 ^ var130;
                                    throw new RuntimeException("double");
                                 }

                                 var130 = 1426632851 ^ var130;

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var130) != 220770532) {
                                       throw null;
                                    }

                                    throw new IOException();
                                 } catch (IOException var129) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var130)) {
                                       case -1028136487:
                                          var130 = 1689685386 ^ var130;
                                          break;
                                       case -573382910:
                                          var130 = m1488(var130, 123349585);
                                          break;
                                       default:
                                          throw new IllegalAccessException("Error in hash");
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != -419197558) {
                                    break label297;
                                 }

                                 var130 = m1488(var130, 144337115);
                              } else {
                                 var130 = 1918065202 ^ var130;
                                 double var80 = var17.posX;
                                 double var92 = var17.posY;
                                 double var98 = var17.posZ;
                                 var39 = new Vec3(var80, var92, var98);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != -1336880318) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != -1336880318) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != (88980345 ^ var130));

                                    int var157 = 1388340765 ^ var130;
                                    throw new IOException("double");
                                 }

                                 var130 = 40895234 ^ var130;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != -1546597550) {
                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != -1546597550) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == (1903310778 ^ var130)) {
                                       int var153 = 1173622777 ^ var130;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == -772416904
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == (22167189 ^ var130)) {
                                          var153 = 1499237552 ^ var130;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == -1394863733
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == (1161320242 ^ var130)) {
                                             var153 = 275949283 ^ var130;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == -1028136487
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == (797224491 ^ var130)) {
                                                var153 = 79346592 ^ var130;
                                                throw new IllegalAccessException("double");
                                             }
                                          }
                                       }
                                    }
                                 }
                              }

                              var130 = 1681497308 ^ var130;
                              double var41 = var39.xCoord;
                              double var63 = mc.getRenderManager().viewerPosX;
                              double var19 = var41 - var63;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == -2112082511) {
                                 var130 = 829289022 ^ var130;
                                 double var46 = var39.yCoord;
                                 double var67 = mc.getRenderManager().viewerPosY;
                                 double var21 = var46 - var67;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == 158579776) {
                                    var130 = 1733939805 ^ var130;
                                    double var51 = var39.zCoord;
                                    double var71 = mc.getRenderManager().viewerPosZ;
                                    double var23 = var51 - var71;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != 868036267) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != 868036267) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != (1411972869 ^ var130));

                                       int var152 = 1917549047 ^ var130;
                                       throw new IllegalAccessException("double");
                                    }

                                    var130 = 2086831488 ^ var130;
                                    float var83 = var17.width;
                                    double var85 = var83 / 2.0F;
                                    double var75 = var19 - var85;
                                    float var100 = var17.width;
                                    double var102 = var100 / 2.0F;
                                    double var95 = var23 - var102;
                                    float var108 = var17.width;
                                    double var110 = var108 / 2.0F;
                                    double var106 = var19 + var110;
                                    double var117 = var17.height;
                                    double var114 = var21 + var117;
                                    float var123 = var17.width;
                                    double var125 = var123 / 2.0F;
                                    double var121 = var23 + var125;
                                    AxisAlignedBB var55 = new AxisAlignedBB(var75, var21, var95, var106, var114, var121);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != -794230104) {
                                       break label297;
                                    }

                                    var130 = 342194814 ^ var130;
                                    C333.enableRenderState();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == 1937953112) {
                                       var130 = 2000281250 ^ var130;
                                       short var77 = (short)(2034861174 ^ var130);
                                       byte var5 = (byte)(2034861193 ^ var130);
                                       byte var89 = (byte)(2034861193 ^ var130);
                                       byte var94 = (byte)(2034861295 ^ var130);
                                       Color var56 = new Color((int)var77, (int)var5, (int)var89, (int)var94);
                                       int var57 = var56.getRGB();
                                       C333.color(var57, 0.4F);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == -900979637) {
                                          var130 = 715698034 ^ var130;
                                          short var60 = (short)(1407265540 ^ var130);
                                          byte var78 = (byte)(1407265787 ^ var130);
                                          byte var82 = (byte)(1407265787 ^ var130);
                                          short var90 = (short)(1407265634 ^ var130);
                                          RenderGlobal.drawOutlinedBoundingBox(var55, var60, var78, var82, var90);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == -1626775590) {
                                             var130 = 9816537 ^ var130;
                                             C333.disableRenderState();
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == -1683549934) {
                                                int var149 = 1127521247 ^ var130;
                                                return;
                                             }

                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != -1683549934) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != (84674773 ^ var130));

                                             int var148 = 1843567900 ^ var130;
                                             throw new IOException("double");
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != -1626775590) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == (1406093828 ^ var130)) {
                                                int var146 = 1345231654 ^ var130;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == -573382910
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == (1105995169 ^ var130)) {
                                                   var146 = 1838197665 ^ var130;
                                                   throw new RuntimeException("double");
                                                }
                                             }
                                          }
                                       }

                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != -900979637) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != (24858419 ^ var130));

                                       int var145 = 1348203205 ^ var130;
                                       throw new IllegalAccessException("double");
                                    }
                                 }
                                 break label275;
                              }
                              break label261;
                           case 1554793101:
                              break;
                           case 2113482090:
                           default:
                              break label264;
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != 192389377) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == (294454933 ^ var130)) {
                        int var143 = 994535493 ^ var130;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == -2112082511 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == (1177388071 ^ var130)) {
                           var143 = 1236739058 ^ var130;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != 158579776) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == (1483484946 ^ var130)) {
                     int var158 = 1676412419 ^ var130;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == -1297543261 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == (372273729 ^ var130)) {
                        var158 = 126551823 ^ var130;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == 1937953112 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == (1726961849 ^ var130)) {
                           var158 = 528343951 ^ var130;
                           throw new IOException();
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != 583664337) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != (548680750 ^ var130));

            int var142 = 146317108 ^ var130;
            throw new IOException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != -419197558) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == (1349451560 ^ var130)) {
               int var150 = 1562230678 ^ var130;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == -794230104 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == (2139264516 ^ var130)) {
                  var150 = 1756624088 ^ var130;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) != -262005039) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == (957938368 ^ var130)) {
            int var161 = 294239412 ^ var130;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == -782218303 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == (1170486604 ^ var130)) {
               var161 = 1221204327 ^ var130;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == -2113679384 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var130) == (1327739306 ^ var130)) {
                  var161 = 1813619255 ^ var130;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   static boolean isExpired(long var0, long var2, long var4) {
      int var17 = 1030575936;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -345327103) {
         var17 = 1606466874;
         long var10 = var2 - var0;
         if (var10 < var4) {
            var17 = m1488(var17, 1499754808);
            byte var28 = (byte)(111463426 ^ var17);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 891707408) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 891707408) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != (1995547526 ^ var17));

               int var27 = 386628352 ^ var17;
               throw new RuntimeException("double");
            }

            int var26 = 1529693638 ^ var17;
            return (boolean)var28;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -33166894) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -33166894) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 141449635);

            throw new RuntimeException("double");
         }

         var17 = 625580576;
         byte var13 = 1;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 709677313) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 709677313) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1386565713
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -581592575
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 338970948
            );

            throw new RuntimeException("double");
         }

         var17 = 1001042752;

         try {
            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17) != 60457190) {
               throw null;
            }

            throw new RuntimeException();
         } catch (RuntimeException var18) {
            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var17)) {
               case -581592575:
                  var17 = 2101370316;
                  break;
               case 107558441:
                  var17 = m1488(var17, 1569553161);
                  break;
               default:
                  throw new IllegalAccessException("Error in hash");
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -368906653) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -368906653) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != (612623535 ^ var17));

               int var25 = 738955672 ^ var17;
               throw new IllegalAccessException("double");
            }
         }

         label105:
         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
               case 44878075:
                  int var24 = 550097928 ^ var17;
                  return (boolean)var13;
               case 589643395:
                  return (boolean)var13;
               case 936959890:
               default:
                  break label105;
               case 2136627163:
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -345327103) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1914100656 ^ var17)) {
            int var10000 = 913543458 ^ var17;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -330543582 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (152454296 ^ var17)) {
               var10000 = 908121021 ^ var17;
               throw new IOException();
            }
         }
      }
   }

   private boolean m1472(EntityPlayer var1) {
      int var29;
      label162: {
         label161: {
            var29 = 2132305612;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -121424285) {
               var29 = 1987674746;
               int var4 = this.f1665.getValue().intValue();
               label159:
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1278471213) {
                  var29 = 1994914381;
                  int var5 = this.f1666.getValue().intValue();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1220554133) {
                     break label161;
                  }

                  label166: {
                     var29 = 258733255;
                     byte var3 = -1;
                     if (var4 != var3) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 2069866040) {
                           break label159;
                        }

                        var29 = 1292325194;
                        int var15 = var1.hurtTime;
                        if (var15 == var4) {
                           var29 = m1488(var29, 745562075);
                           break label166;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1748666962) {
                           break label161;
                        }

                        var29 = 459999655;
                     } else {
                        var29 = 459999655;
                     }

                     byte var22 = (byte)(-459999656 ^ var29);
                     if (var5 != var22) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -614970056) {
                           break label162;
                        }

                        var29 = 1458702111 ^ var29;
                        int var19 = mc.thePlayer.hurtTime;
                        if (var19 == var5) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1825076674) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1825076674) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (1025144331 ^ var29));

                              int var38 = 1870488203 ^ var29;
                              throw new IOException("double");
                           }

                           var29 = 753795113 ^ var29;
                           break label166;
                        }

                        var29 = 1883314516 ^ var29;
                     } else {
                        var29 ^= 649272907;
                     }

                     byte var46 = (byte)(1037572076 ^ var29);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -289357983) {
                        int var42 = 1990184305 ^ var29;
                        return (boolean)var46;
                     }
                     break label162;
                  }

                  byte var20 = (byte)(1635192464 ^ var29);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 196637835) {
                     break label161;
                  }

                  var29 = m1488(var29, 684545693);

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29) != 249119533) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var27) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var29)) {
                        case -778735927:
                           var29 = m1488(var29, 1948833226);
                           break;
                        case 1305657442:
                           var29 = m1488(var29, 127934495);
                           break;
                        default:
                           throw new IOException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1892925594) {
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                           case 122881726:
                              int var37 = 90022542 ^ var29;
                              return (boolean)var20;
                           case 1405830220:
                           default:
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1305657442) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (1044742599 ^ var29));

                              int var36 = 1658812042 ^ var29;
                              throw new IllegalAccessException("double");
                           case 1663131544:
                              return (boolean)var20;
                           case 1795944732:
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -778735927) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1489874943 ^ var29)) {
                  int var10000 = 2117595404 ^ var29;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 2069866040 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (975344468 ^ var29)) {
                     var10000 = 2130895843 ^ var29;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1892925594 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1472976687 ^ var29)) {
                        var10000 = 1143441752 ^ var29;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -121424285 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (59956330 ^ var29)) {
                           var10000 = 2134940381 ^ var29;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1278471213 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (77616704 ^ var29)) {
                              var10000 = 996930315 ^ var29;
                              throw new IOException();
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1220554133) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (19459071 ^ var29)) {
               int var43 = 727477507 ^ var29;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 196637835 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1019211203 ^ var29)) {
                  var43 = 1260897725 ^ var29;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1748666962 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (935269737 ^ var29)) {
                     var43 = 728430423 ^ var29;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1514067178) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (710431896 ^ var29)) {
            int var39 = 1952746835 ^ var29;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -289357983 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (609004443 ^ var29)) {
               var39 = 1935772314 ^ var29;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -614970056 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (101920637 ^ var29)) {
                  var39 = 1212567767 ^ var29;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   private boolean m1473(S13PacketDestroyEntities var1, EntityPlayer var2) {
      int var26;
      label140: {
         label148: {
            var26 = 894498665;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -1433945271) {
               var26 = 1758769910;
               int[] var5 = var1.getEntityIDs();
               int var6 = var5.length;
               int var7 = 0;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1185257395) {
                  break label148;
               }

               var26 = 46903109;

               while (true) {
                  if (var7 >= var6) {
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var26)) {
                           case 43972251:
                              var26 ^= 720645964;
                              return (boolean)((byte)(675250185 ^ var26));
                           case 1421228644:
                              return (boolean)((byte)(675250185 ^ var26));
                           case 1601495900:
                              break;
                           case 2133980499:
                           default:
                              break label140;
                        }
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 375224872) {
                     break label148;
                  }

                  var26 = 366419092 ^ var26;
                  int var8 = var5[var7];
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1192911224) {
                     break;
                  }

                  var26 = 995252542 ^ var26;
                  int var21 = var2.getEntityId();
                  if (var8 == var21) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1651988345) {
                        var26 = 31408607 ^ var26;
                        return (boolean)((byte)(764521265 ^ var26));
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1651988345) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (959313158 ^ var26)) {
                           int var31 = 1811666707 ^ var26;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 810758362 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (728366380 ^ var26)) {
                              var31 = 897433822 ^ var26;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  var26 = 1051682617 ^ var26;
                  var7 += 316771799 ^ var26;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1760792912) {
                     break label140;
                  }

                  var26 = 2020769680 ^ var26;

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var26) != 243191796) {
                        throw null;
                     }

                     throw new IllegalAccessException();
                  } catch (IllegalAccessException var25) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var26)) {
                        case 810758362:
                           var26 = 576450378 ^ var26;
                           break;
                        case 1419743795:
                           var26 = m1488(var26, 247626519);
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 579619467) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 579619467) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != (1566492954 ^ var26));

                        int var10000 = 1873255519 ^ var26;
                        throw new RuntimeException("double");
                     }

                     var26 = 1721378324 ^ var26;
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1192911224) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1267868484 ^ var26)) {
                  int var33 = 1019759964 ^ var26;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -1433945271 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1234414378 ^ var26)) {
                     var33 = 1433011092 ^ var26;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1419743795) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (887499244 ^ var26)) {
               int var37 = 1642865327 ^ var26;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 375224872 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1667226347 ^ var26)) {
                  var37 = 27990510 ^ var26;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1821202817 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1920904729 ^ var26)) {
                     var37 = 27827435 ^ var26;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1185257395 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (537478985 ^ var26)) {
                        var37 = 743902097 ^ var26;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1107034185) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (2083690990 ^ var26)) {
            int var35 = 1214940383 ^ var26;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -1760792912 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (28475439 ^ var26)) {
               var35 = 1294266795 ^ var26;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   private boolean m1474(Packet<?> var1) {
      int var13 = 472690249;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -513445304) {
         label141: {
            label140: {
               var13 = 927215627;
               if (!(var1 instanceof S19PacketEntityStatus)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1172209575) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1172209575) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 626409206);

                     throw new RuntimeException("double");
                  }

                  var13 = 921999261;
                  if (!(var1 instanceof S02PacketChat)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1213940503) {
                        break label140;
                     }

                     var13 = 1440649987;
                     if (!(var1 instanceof S0BPacketAnimation)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1359701990) {
                           break label140;
                        }

                        var13 = 996108099;
                        if (!(var1 instanceof S06PacketUpdateHealth)) {
                           var13 = m1488(var13, 1675585643);
                           byte var10 = (byte)(1484787496 ^ var13);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1006601918) {
                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1832986502) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (661664171 ^ var13)) {
                                    int var19 = 1243525428 ^ var13;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1006601918
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1785525221 ^ var13)) {
                                       var19 = 1567269336 ^ var13;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }

                           int var10000 = 1431591049 ^ var13;
                           return (boolean)var10;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -621069799) {
                           break label141;
                        }

                        var13 = 1559517103;
                     } else {
                        var13 = m1488(var13, 153797804);
                     }
                  } else {
                     label136:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
                           case 175756084:
                              var13 = 1559517103;
                              break label136;
                           case 261779311:
                           default:
                              break label140;
                           case 661719665:
                              break;
                           case 879312239:
                              break label136;
                        }
                     }
                  }
               } else {
                  var13 = 1559517103;
               }

               byte var27 = (byte)(1559517102 ^ var13);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -408765062) {
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
                        case 68760855:
                           var13 ^= 245599392;
                        case 1342041832:
                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13) != 260729402) {
                                 throw null;
                              }

                              throw new RuntimeException();
                           } catch (RuntimeException var14) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var13)) {
                                 case -1832986502:
                                    var13 = m1488(var13, 1321641781);
                                    break;
                                 case 1768736712:
                                    var13 = 297592003 ^ var13;
                                    break;
                                 default:
                                    throw new IOException("Error in hash");
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -460594736) {
                              m1488(var13, 289745819);
                              return (boolean)var27;
                           }
                           break label141;
                        case 526943671:
                        default:
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1856158984) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != (858691612 ^ var13));

                           int var24 = 629045074 ^ var13;
                           throw new IllegalAccessException("double");
                        case 1541089738:
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -408765062) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1683495810 ^ var13)) {
                  int var21 = 1675026111 ^ var13;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1213940503 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (371834268 ^ var13)) {
                     var21 = 2065107968 ^ var13;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1359701990 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (690385662 ^ var13)) {
                        var21 = 275870428 ^ var13;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -460594736) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (342136048 ^ var13)) {
               int var25 = 1574197824 ^ var13;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -621069799 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (475820156 ^ var13)) {
                  var25 = 1869856308 ^ var13;
                  throw new IOException();
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -513445304) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1401751313);

         throw new IOException("double");
      }
   }

   private void m1475() {
      int var13 = 1139816024;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 528593602) {
         var13 = 1866015235;
         C60 var5 = this.f1661;
         C60 var8 = this.f1662;
         this.m1476(var5, var8);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 2043219995) {
            var13 = 439583468;
            C60 var7 = this.f1663;
            C60 var10 = this.f1664;
            this.m1476(var7, var10);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -778299552) {
               return;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 528593602) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (21544653 ^ var13)) {
            int var10000 = 585962266 ^ var13;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -778299552 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1019169393 ^ var13)) {
               var10000 = 1102424902 ^ var13;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 2043219995 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1272839701 ^ var13)) {
                  var10000 = 1078304733 ^ var13;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 2109844250 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (841671148 ^ var13)) {
                     var10000 = 130681440 ^ var13;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   private void m1476(C60 var1, C60 var2) {
      int var27 = 785647422;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1990212081) {
         var27 = 440044072;
         double var9 = var1.getValue();
         double var24 = var2.getValue();
         if (!(var9 > var24)) {
            return;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -774614720) {
            var27 = 331837188;
            double var6 = var1.getValue();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1640269792) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1640269792) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1612783312);

               throw new IllegalAccessException("double");
            }

            var27 = 1369528607;
            double var19 = var2.getValue();
            var1.setValue(var19);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1928673030) {
               var27 = 1238208525;
               var2.setValue(var6);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1315733610) {
                  return;
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1216244225) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1874581843 ^ var27)) {
            int var10000 = 406466703 ^ var27;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -774614720 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1925029309 ^ var27)) {
               var10000 = 695099041 ^ var27;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1928673030 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1264766225 ^ var27)) {
                  var10000 = 1104261427 ^ var27;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1990212081 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1003357061 ^ var27)) {
                     var10000 = 1371200033 ^ var27;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1315733610 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1393513548 ^ var27)) {
                        var10000 = 1862862184 ^ var27;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      }
   }

   private long m1477() {
      int var22 = 993379685;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -642897111) {
         label117: {
            var22 = 895853302;
            int var4 = this.f1661.getValue().intValue();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1423108175) {
               var22 = 1363707673;
               int var5 = this.f1662.getValue().intValue();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1975240502) {
                  var22 = 1777500826;
                  if (var4 == var5) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1335104723) {
                        var22 = 1834798315;
                        long var15 = var4;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1793484635) {
                           break label117;
                        }

                        label110:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                              case 58658431:
                              default:
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1203143723) {
                                    }
                                 } while (
                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 18592780
                                       || mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 2020543673
                                       || mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 914113162
                                 );

                                 throw new RuntimeException("double");
                              case 65249371:
                                 var22 = 789438871;
                              case 779646473:
                                 break label110;
                              case 883897420:
                           }
                        }

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22) != 187353625) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var23) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var22)) {
                              case -712982941:
                                 var22 ^= 758639829;
                                 break;
                              case 2020543673:
                                 var22 ^= 2022316686;
                                 break;
                              default:
                                 throw new IOException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1136666422) {
                           m1488(var22, 1064381340);
                           return var15;
                        }
                     }
                  } else {
                     label103:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22)) {
                           case 222672120:
                              var22 = 154567425;
                              break label103;
                           case 444381398:
                              break;
                           case 959268939:
                           default:
                              break label117;
                           case 1726869002:
                              break label103;
                        }
                     }

                     ThreadLocalRandom var17 = ThreadLocalRandom.current();
                     long var32 = var17.nextInt(var4, var5);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1236539400) {
                        int var31 = 1639994244 ^ var22;
                        return var32;
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -1975240502) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (317304046 ^ var22)) {
                  int var26 = 1452425031 ^ var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1423108175 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1083591846 ^ var22)) {
                     var26 = 1840336134 ^ var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1236539400 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (206570453 ^ var22)) {
                        var26 = 436157650 ^ var22;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -1136666422 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1958765308 ^ var22)) {
                           var26 = 977015625 ^ var22;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == 1335104723 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (865914769 ^ var22)) {
                              var26 = 389679933 ^ var22;
                              throw new IllegalAccessException();
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1793484635) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (1432289783 ^ var22)) {
               int var10000 = 489594483 ^ var22;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == -712982941 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) == (2005422614 ^ var22)) {
                  var10000 = 1827372238 ^ var22;
                  throw new IllegalAccessException("double");
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != -642897111) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var22) != 1016317841);

         throw new RuntimeException("double");
      }
   }

   private String m1478() {
      StringBuilder var1;
      long var17;
      int var25;
      label78: {
         label77: {
            var25 = 441101399;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -766156104) {
               var25 = 2038973672;
               var1 = new StringBuilder();
               long var8 = this.f1672;
               if (var8 != 0L) {
                  var25 = m1488(var25, 982087588);
                  var17 = this.f1672;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == 403282530) {
                     var25 = 1781009025 ^ var25;
                     break label78;
                  }
                  break label77;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -868079805) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -868079805) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 1844272386);

                  throw new IOException("double");
               }

               var25 = 2122566755;
               var17 = this.f1662.getValue().intValue();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -199335141) {
                  var25 = m1488(var25, 1779981993);

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var25) != 133003516) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var21) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var25)) {
                        case -1529047472:
                           var25 = 566886426 ^ var25;
                           break;
                        case 941538537:
                           var25 = m1488(var25, 307381581);
                           break;
                        default:
                           throw new RuntimeException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -1433627007) {
                     var25 = 477670173 ^ var25;
                     break label78;
                  }
                  break label77;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != -199335141) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1747135446 ^ var25)) {
                  int var10000 = 473475717 ^ var25;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -766156104 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (231909190 ^ var25)) {
                     var10000 = 1923160912 ^ var25;
                     throw new IllegalAccessException();
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) != 403282530) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (1218406121 ^ var25)) {
               int var27 = 1366812282 ^ var25;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == -1433627007 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var25) == (740573973 ^ var25)) {
                  var27 = 1116884870 ^ var25;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      StringBuilder var4 = var1.append(var17);
      String var12 = awcdpunnto(m1487(), m1486(), var25);
      return var4.append(var12).toString();
   }

   // CFNOTE: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void m1479(Packet<?> var1) {
      int var20 = 919432903;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1234471367) {
         Throwable var8;
         label139: {
            label158: {
               label137: {
                  var20 = 8378913;
                  Object var9 = this.f1669;
                  Object var7 = var9;
                  synchronized (var9){} // Corpseflower: monitorenter 
                  label136:
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 67031304) {
                     var20 = 619557748;

                     try {
                        Queue var11 = this.f1668;
                        long var4 = System.currentTimeMillis();
                        C282.TimedPacket var17 = new C282.TimedPacket(var1, var4);
                        var11.add(var17);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 661494689) {
                           break label136;
                        }

                        var20 = 1391157823;
                        // Corpseflower: monitorexit
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1755639302) {
                           break label137;
                        }
                     } catch (Throwable var23) {
                        Throwable var10000 = var23;
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var20)) {
                           case -1755639302:
                              var20 = m1488(var20, 308547888);
                              break;
                           case 661494689:
                              var20 = m1488(var20, 1684193403);
                              break;
                           default:
                              throw new RuntimeException("Error in hash");
                        }

                        while (true) {
                           try {
                              var8 = var10000;
                              // Corpseflower: monitorexit
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 75208826) {
                                 break label139;
                              }
                              break label158;
                           } catch (Throwable var22) {
                              var10000 = var22;
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var20)) {
                                 case 75208826:
                                    var20 ^= 0;
                                    break;
                                 default:
                                    throw new IOException("Error in hash");
                              }
                           }
                        }
                     }

                     var20 = 1913334069;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1873196629) {
                        break label158;
                     }

                     label127:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20)) {
                           case 217443805:
                              var20 = 1062728608;
                              break label127;
                           case 523485009:
                           default:
                              break label137;
                           case 842612691:
                              break label127;
                           case 2110694050:
                        }
                     }

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20) != 179984209) {
                           throw null;
                        }

                        throw new RuntimeException();
                     } catch (RuntimeException var21) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var20)) {
                           case -88105727:
                              var20 ^= 103062894;
                              break;
                           case 1568393393:
                              var20 ^= 316413912;
                              break;
                           default:
                              throw new IOException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -879004047) {
                        m1488(var20, 892840033);
                        return;
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -879004047) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (341200475 ^ var20)) {
                        int var29 = 1947786161 ^ var20;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 661494689 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (822671669 ^ var20)) {
                           var29 = 2134318536 ^ var20;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 67031304 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (564046803 ^ var20)) {
                              var29 = 182291777 ^ var20;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -88105727 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1268870504 ^ var20)) {
                                 var29 = 2053845072 ^ var20;
                                 throw new RuntimeException();
                              }
                           }
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1755639302) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != (1863089381 ^ var20));

               int var28 = 1659493322 ^ var20;
               throw new IOException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1873196629) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1082299880 ^ var20)) {
                  int var26 = 1562428594 ^ var20;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 75208826 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1807754057 ^ var20)) {
                     var26 = 1824369499 ^ var20;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         var20 = 664200568 ^ var20;
         throw var8;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1568393393) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 15017181
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1234471367
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 629784508
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1646671224
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1993766297
         );

         throw new IllegalAccessException("double");
      }
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   // CFNOTE: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void m1480() {
      int var34;
      var34 = 1653304328;
      label365:
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 341532739) {
         var34 = 753532158;
         Object var10 = this.f1669;
         Object var5 = var10;
         synchronized (var10){} // Corpseflower: monitorenter 
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1733289969) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1733289969) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1900251633);

            throw new IOException("double");
         }

         var34 = 905266551;

         Throwable var9;
         label389: {
            label354: {
               label353: {
                  label352: {
                     label351: {
                        label350: {
                           label349: {
                              Throwable var10000;
                              label348: {
                                 label347: {
                                    label346: {
                                       label345: {
                                          label344: {
                                             label343: {
                                                label342: {
                                                   label369: {
                                                      long var6;
                                                      try {
                                                         var6 = System.currentTimeMillis();
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1347802183) {
                                                            break label349;
                                                         }
                                                      } catch (Throwable var40) {
                                                         var10000 = var40;
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var34)) {
                                                            case -2080071597:
                                                               break label343;
                                                            case -1347802183:
                                                               break label345;
                                                            case -607614464:
                                                               break label342;
                                                            case -295791949:
                                                               break label347;
                                                            case 457649928:
                                                               break label344;
                                                            case 1106160672:
                                                               break label369;
                                                            case 1730184275:
                                                               break label346;
                                                            default:
                                                               throw new IOException("Error in hash");
                                                         }
                                                      }

                                                      var34 = 57206241;

                                                      label340:
                                                      while (true) {
                                                         C282.TimedPacket var8;
                                                         C282.TimedPacket var16;
                                                         try {
                                                            var16 = this.f1668.peek();
                                                            var8 = var16;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 457649928) {
                                                               break label350;
                                                            }
                                                         } catch (Throwable var39) {
                                                            var10000 = var39;
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var34)) {
                                                               case -2080071597:
                                                                  break label343;
                                                               case -1347802183:
                                                                  break label345;
                                                               case -607614464:
                                                                  break label342;
                                                               case -295791949:
                                                                  break label347;
                                                               case 457649928:
                                                                  break label344;
                                                               case 1106160672:
                                                                  break label340;
                                                               case 1730184275:
                                                                  break label346;
                                                               default:
                                                                  throw new IOException("Error in hash");
                                                            }
                                                         }

                                                         var34 ^= 1871508843;
                                                         if (var16 != null) {
                                                            label371: {
                                                               try {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1730184275) {
                                                                     break label352;
                                                                  }

                                                                  var34 ^= 1691993358;
                                                                  long var18 = C282.TimedPacket.access$100(var8);
                                                                  long var31 = this.f1672;
                                                                  if (isExpired(var18, var6, var31) == (138270084 ^ var34)) {
                                                                     break label371;
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1106160672) {
                                                                     break label350;
                                                                  }

                                                                  var34 ^= 2025669006;
                                                                  this.f1668.poll();
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -2080071597) {
                                                                     break label353;
                                                                  }

                                                                  var34 ^= 223037020;
                                                                  Packet var30 = C282.TimedPacket.access$200(var8);
                                                                  this.m1482(var30);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -295791949) {
                                                                     break label351;
                                                                  }
                                                               } catch (Throwable var43) {
                                                                  var10000 = var43;
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var34)) {
                                                                     case -2080071597:
                                                                        break label343;
                                                                     case -1347802183:
                                                                        break label345;
                                                                     case -607614464:
                                                                        break label342;
                                                                     case -295791949:
                                                                        break label347;
                                                                     case 457649928:
                                                                        break label344;
                                                                     case 1106160672:
                                                                        break label340;
                                                                     case 1730184275:
                                                                        break label346;
                                                                     default:
                                                                        throw new IOException("Error in hash");
                                                                  }
                                                               }

                                                               var34 = 1278573763 ^ var34;

                                                               label323: {
                                                                  label322: {
                                                                     label321: {
                                                                        try {
                                                                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34) != 14500798) {
                                                                              throw null;
                                                                           }
                                                                        } catch (IllegalAccessException var42) {
                                                                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var34)) {
                                                                              case -1879739223:
                                                                                 break label322;
                                                                              case 1742794681:
                                                                                 break label321;
                                                                              default:
                                                                                 throw new IOException("Error in hash");
                                                                           }
                                                                        }

                                                                        try {
                                                                           throw new IllegalAccessException();
                                                                        } catch (IllegalAccessException var41) {
                                                                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var34)) {
                                                                              case -1879739223:
                                                                                 break label322;
                                                                              case 1742794681:
                                                                                 break;
                                                                              default:
                                                                                 throw new IOException("Error in hash");
                                                                           }
                                                                        }
                                                                     }

                                                                     var34 = m1488(var34, 1001753356);
                                                                     break label323;
                                                                  }

                                                                  var34 = 649541742 ^ var34;
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1169377320) {
                                                                  break label354;
                                                               }

                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34)) {
                                                                     case 114179864:
                                                                        break;
                                                                     case 220103631:
                                                                        var34 ^= 337736474;
                                                                        continue label340;
                                                                     case 1510688074:
                                                                     default:
                                                                        break label365;
                                                                     case 2065899083:
                                                                        continue label340;
                                                                  }
                                                               }
                                                            }

                                                            var34 = m1488(var34, 323273924);
                                                         } else {
                                                            var34 ^= 2006778314;
                                                         }

                                                         try {
                                                            // Corpseflower: monitorexit
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -607614464) {
                                                               break label351;
                                                            }
                                                         } catch (Throwable var38) {
                                                            var10000 = var38;
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var34)) {
                                                               case -2080071597:
                                                                  break label343;
                                                               case -1347802183:
                                                                  break label345;
                                                               case -607614464:
                                                                  break label342;
                                                               case -295791949:
                                                                  break label347;
                                                               case 457649928:
                                                                  break label344;
                                                               case 1106160672:
                                                                  break label340;
                                                               case 1730184275:
                                                                  break label346;
                                                               default:
                                                                  throw new IOException("Error in hash");
                                                            }
                                                         }

                                                         var34 ^= 1429612508;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1920578786) {
                                                            break label350;
                                                         }

                                                         var34 = m1488(var34, 1814867273);

                                                         label199: {
                                                            label198: {
                                                               label409: {
                                                                  try {
                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34) != 44097423) {
                                                                        throw null;
                                                                     }
                                                                  } catch (RuntimeException var36) {
                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var34)) {
                                                                        case 320659113:
                                                                           break label198;
                                                                        case 526309128:
                                                                           break label409;
                                                                        default:
                                                                           throw new IOException("Error in hash");
                                                                     }
                                                                  }

                                                                  try {
                                                                     throw new RuntimeException();
                                                                  } catch (RuntimeException var35) {
                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var34)) {
                                                                        case 320659113:
                                                                           break label198;
                                                                        case 526309128:
                                                                           break;
                                                                        default:
                                                                           throw new IOException("Error in hash");
                                                                     }
                                                                  }
                                                               }

                                                               var34 = 2012433384 ^ var34;
                                                               break label199;
                                                            }

                                                            var34 = 1450904284 ^ var34;
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1597732789) {
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34)) {
                                                                  case 15723801:
                                                                     int var54 = 1121199532 ^ var34;
                                                                     return;
                                                                  case 296837116:
                                                                     break;
                                                                  case 626272429:
                                                                  default:
                                                                     break label353;
                                                                  case 1457822861:
                                                                     return;
                                                               }
                                                            }
                                                         }
                                                         break label349;
                                                      }
                                                   }

                                                   var34 = m1488(var34, 790744465);
                                                   break label348;
                                                }

                                                var34 = m1488(var34, 1013254485);
                                                break label348;
                                             }

                                             var34 ^= 1469877279;
                                             break label348;
                                          }

                                          var34 = m1488(var34, 611646964);
                                          break label348;
                                       }

                                       var34 ^= 317283682;
                                       break label348;
                                    }

                                    var34 = m1488(var34, 1274546335);
                                    break label348;
                                 }

                                 var34 ^= 1524091459;
                              }

                              while (true) {
                                 try {
                                    var9 = var10000;
                                    // Corpseflower: monitorexit
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 954253481) {
                                       break label389;
                                    }
                                    break label354;
                                 } catch (Throwable var37) {
                                    var10000 = var37;
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var34)) {
                                       case 954253481:
                                          var34 ^= 0;
                                          break;
                                       default:
                                          throw new IOException("Error in hash");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1347802183) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (324095397 ^ var34)) {
                                 int var62 = 282710045 ^ var34;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1597732789
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1297725779 ^ var34)) {
                                    var62 = 2056169454 ^ var34;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1920578786) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (179019543 ^ var34)) {
                              int var59 = 1158544701 ^ var34;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1106160672 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (142557235 ^ var34)) {
                                 var59 = 1926705418 ^ var34;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 457649928 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1095417166 ^ var34)) {
                                    var59 = 2112880762 ^ var34;
                                    throw new IllegalAccessException();
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -607614464) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1329684555 ^ var34)) {
                           int var55 = 1499758408 ^ var34;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -295791949 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (878817112 ^ var34)) {
                              var55 = 1032215758 ^ var34;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1730184275) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (320879088 ^ var34)) {
                        int var57 = 264498090 ^ var34;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 526309128 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (703407196 ^ var34)) {
                           var57 = 1036193221 ^ var34;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1157134795) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (420212009 ^ var34)) {
                     int var52 = 2087614424 ^ var34;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -2080071597 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1138694910 ^ var34)) {
                        var52 = 1341368751 ^ var34;
                        throw new IOException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1879739223) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (2076841998 ^ var34)) {
                  int var49 = 427822111 ^ var34;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1169377320 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (641768968 ^ var34)) {
                     var49 = 340474237 ^ var34;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 954253481 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (428960611 ^ var34)) {
                        var49 = 870071338 ^ var34;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }

         var34 = 1333991212 ^ var34;
         throw var9;
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 341532739) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != (790460567 ^ var34));

      int var48 = 1940845448 ^ var34;
      throw new IOException("double");
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   // CFNOTE: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void m1481() {
      Throwable var4;
      int var19;
      label310: {
         label291: {
            label290: {
               label289: {
                  label301: {
                     var19 = 1408293900;
                     label209:
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1618550686) {
                        var19 = 989935678;
                        Object var5 = this.f1669;
                        Object var2 = var5;
                        synchronized (var5){} // Corpseflower: monitorenter 
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -670449167) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -670449167) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 883204933);

                           throw new IllegalAccessException("double");
                        }

                        var19 = 1436145163;

                        label285: {
                           Throwable var10000;
                           label284: {
                              label283: {
                                 label282: {
                                    label281: {
                                       label280:
                                       while (true) {
                                          C282.TimedPacket var3;
                                          C282.TimedPacket var9;
                                          try {
                                             var9 = this.f1668.poll();
                                             var3 = var9;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1395740582) {
                                                break label209;
                                             }
                                          } catch (Throwable var27) {
                                             var10000 = var27;
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var19)) {
                                                case -1395740582:
                                                   break label283;
                                                case -122626901:
                                                   break label281;
                                                case 427377897:
                                                   break label280;
                                                case 1186513744:
                                                   break label282;
                                                default:
                                                   throw new RuntimeException("Error in hash");
                                             }
                                          }

                                          var19 ^= 1991704214;
                                          if (var9 != null) {
                                             try {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 427377897) {
                                                   break label290;
                                                }

                                                var19 ^= 737685751;
                                                Packet var16 = C282.TimedPacket.access$200(var3);
                                                this.m1482(var16);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1186513744) {
                                                   break label291;
                                                }
                                             } catch (Throwable var25) {
                                                var10000 = var25;
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var19)) {
                                                   case -1395740582:
                                                      break label283;
                                                   case -122626901:
                                                      break label281;
                                                   case 427377897:
                                                      break label280;
                                                   case 1186513744:
                                                      break label282;
                                                   default:
                                                      throw new RuntimeException("Error in hash");
                                                }
                                             }

                                             var19 = m1488(var19, 23543333);

                                             label244: {
                                                label243: {
                                                   label242: {
                                                      try {
                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19) != 46482313) {
                                                            throw null;
                                                         }
                                                      } catch (RuntimeException var24) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var19)) {
                                                            case -1487925741:
                                                               break label242;
                                                            case 1300312696:
                                                               break label243;
                                                            default:
                                                               throw new IOException("Error in hash");
                                                         }
                                                      }

                                                      try {
                                                         throw new RuntimeException();
                                                      } catch (RuntimeException var23) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var19)) {
                                                            case -1487925741:
                                                               break;
                                                            case 1300312696:
                                                               break label243;
                                                            default:
                                                               throw new IOException("Error in hash");
                                                         }
                                                      }
                                                   }

                                                   var19 = 1591228905 ^ var19;
                                                   break label244;
                                                }

                                                var19 = 595730020 ^ var19;
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1368506713) {
                                                break label289;
                                             }

                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19)) {
                                                   case 29452001:
                                                      var19 ^= 2141974048;
                                                      continue label280;
                                                   case 1091319580:
                                                   default:
                                                      break label209;
                                                   case 1212006146:
                                                      break;
                                                   case 1696434125:
                                                      continue label280;
                                                }
                                             }
                                          } else {
                                             var19 = m1488(var19, 1547252488);

                                             try {
                                                // Corpseflower: monitorexit
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -122626901) {
                                                   break label301;
                                                }
                                                break label285;
                                             } catch (Throwable var26) {
                                                var10000 = var26;
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var19)) {
                                                   case -1395740582:
                                                      break label283;
                                                   case -122626901:
                                                      break label281;
                                                   case 427377897:
                                                      break label280;
                                                   case 1186513744:
                                                      break label282;
                                                   default:
                                                      throw new RuntimeException("Error in hash");
                                                }
                                             }
                                          }
                                       }

                                       var19 ^= 188898483;
                                       break label284;
                                    }

                                    var19 ^= 1467707323;
                                    break label284;
                                 }

                                 var19 ^= 549088324;
                                 break label284;
                              }

                              var19 ^= 2113184293;
                           }

                           while (true) {
                              try {
                                 var4 = var10000;
                                 // Corpseflower: monitorexit
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 1131127153) {
                                    break label310;
                                 }
                                 break label209;
                              } catch (Throwable var22) {
                                 var10000 = var22;
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var19)) {
                                    case 1131127153:
                                       var19 ^= 0;
                                       break;
                                    default:
                                       throw new IllegalAccessException("Error in hash");
                                 }
                              }
                           }
                        }

                        var19 ^= 72769043;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -637391821) {
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19)) {
                                 case 248315379:
                                    var19 ^= 1697418600;
                                 case 970038464:
                                    label329: {
                                       label179: {
                                          label178: {
                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19) != 183687969) {
                                                   throw null;
                                                }
                                             } catch (IOException var21) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var19)) {
                                                   case -211400848:
                                                      break label179;
                                                   case -190202447:
                                                      break label178;
                                                   default:
                                                      throw new RuntimeException("Error in hash");
                                                }
                                             }

                                             try {
                                                throw new IOException();
                                             } catch (IOException var20) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var19)) {
                                                   case -211400848:
                                                      break label179;
                                                   case -190202447:
                                                      break;
                                                   default:
                                                      throw new RuntimeException("Error in hash");
                                                }
                                             }
                                          }

                                          var19 = m1488(var19, 869262564);
                                          break label329;
                                       }

                                       var19 ^= 322313148;
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 1792449168) {
                                       m1488(var19, 93248159);
                                       return;
                                    }
                                    break label289;
                                 case 771900104:
                                    break;
                                 case 1111666398:
                                 default:
                                    break label289;
                              }
                           }
                        }
                        break label301;
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1131127153) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (28503761 ^ var19)) {
                           int var42 = 2077899350 ^ var19;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1395740582 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (792357804 ^ var19)) {
                              var42 = 857137061 ^ var19;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -211400848 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (968341372 ^ var19)) {
                                 var42 = 1325975566 ^ var19;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1618550686
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1062191423 ^ var19)) {
                                    var42 = 1086439696 ^ var19;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1300312696) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (845905062 ^ var19)) {
                        int var36 = 1457295633 ^ var19;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1487925741 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (2008853878 ^ var19)) {
                           var36 = 1615274849 ^ var19;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -190202447 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (483510728 ^ var19)) {
                              var36 = 230461697 ^ var19;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 1184910952 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1936175707 ^ var19)) {
                                 var36 = 1015243508 ^ var19;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -122626901 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1700996074 ^ var19)
                                    )
                                  {
                                    var36 = 445621043 ^ var19;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -637391821
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1927638918 ^ var19)) {
                                       var36 = 1319295140 ^ var19;
                                       throw new RuntimeException();
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1368506713) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1463971551 ^ var19)) {
                     int var34 = 1106227150 ^ var19;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 1792449168 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (888005788 ^ var19)) {
                        var34 = 603634264 ^ var19;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 427377897) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (755459486 ^ var19)) {
                  int var32 = 1259753193 ^ var19;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -326068477 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (580824769 ^ var19)) {
                     var32 = 1464926348 ^ var19;
                     throw new IOException("double");
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1186513744) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != (1561765497 ^ var19));

         int var31 = 506963196 ^ var19;
         throw new IllegalAccessException("double");
      }

      var19 = 1442801358 ^ var19;
      throw var4;
   }

   private void m1482(Packet<?> var1) {
      int var17;
      label147: {
         label139: {
            var17 = 1437795443;
            label121:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1382538342) {
               var17 = 684472876;
               if (mc.getNetHandler() == null) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1180815713) {
                     return;
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -150921693) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 190912241
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 353121818
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 384474742
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1180815713
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 850235054
                  );

                  throw new IllegalAccessException("double");
               }

               var17 = m1488(var17, 1492563925);

               try {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -2116784181) {
                     break label139;
                  }

                  var17 ^= 333163635;
                  NetHandlerPlayClient var9 = mc.getNetHandler();
                  var1.processPacket(var9);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 520686675) {
                     break label147;
                  }
               } catch (ThreadQuickExitException var15) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var17)) {
                     case -2116784181:
                        var17 = 574967727 ^ var17;
                        break;
                     case 520686675:
                        var17 = 832496604 ^ var17;
                        break;
                     default:
                        throw new RuntimeException("Error in hash");
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1812065614) {
                     int var10000 = 877566304 ^ var17;
                     return;
                  }
                  break label121;
               }

               var17 ^= 757985322;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1986432258) {
                  break label147;
               }

               var17 = m1488(var17, 808252004);

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17) != 97663915) {
                     throw null;
                  }

                  throw new IllegalAccessException();
               } catch (IllegalAccessException var14) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var17)) {
                     case -150921693:
                        var17 = 1051933749 ^ var17;
                        break;
                     case 353121818:
                        var17 = 49453362 ^ var17;
                        break;
                     default:
                        throw new IOException("Error in hash");
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 43581322) {
                  int var23 = 643974343 ^ var17;
                  return;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1812065614) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (572063821 ^ var17)) {
                  int var19 = 2117177208 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 831183283 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (43584381 ^ var17)) {
                     var19 = 1105894545 ^ var17;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 43581322 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (87392349 ^ var17)) {
                        var19 = 1174771362 ^ var17;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1382538342 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1468171744 ^ var17)) {
                           var19 = 53090427 ^ var17;
                           throw new IOException();
                        }
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -2116784181) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != (303415308 ^ var17));

         int var26 = 865341848 ^ var17;
         throw new IOException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1986432258) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (104976753 ^ var17)) {
            int var24 = 1675861958 ^ var17;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 520686675 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1057382304 ^ var17)) {
               var24 = 1785811725 ^ var17;
               throw new RuntimeException("double");
            }
         }
      }
   }

   // CFNOTE: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean m1483() {
      boolean var7;
      label77: {
         int var14 = 1424876387;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1485890790) {
            var14 = 954477997;
            Object var4 = this.f1669;
            Object var2 = var4;
            synchronized (var4){} // Corpseflower: monitorenter 
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -954110615) {
               var14 = 1468655696;

               try {
                  var7 = this.f1668.isEmpty();
                  // Corpseflower: monitorexit
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1135656318) {
                     break label77;
                  }
               } catch (Throwable var16) {
                  Throwable var10000 = var16;
                  label68:
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var14)) {
                     case -1135656318:
                        var14 = m1488(var14, 1372201863);

                        Throwable var3;
                        while (true) {
                           try {
                              var3 = var10000;
                              // Corpseflower: monitorexit
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 840851128) {
                                 break label68;
                              }
                              break;
                           } catch (Throwable var15) {
                              var10000 = var15;
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var14)) {
                                 case 840851128:
                                    var14 = m1488(var14, 0);
                                    break;
                                 default:
                                    throw new IOException("Error in hash");
                              }
                           }
                        }

                        var14 = 174713361 ^ var14;
                        throw var3;
                     default:
                        throw new IOException("Error in hash");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 840851128) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (708725050 ^ var14)) {
               int var19 = 1976836650 ^ var14;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -472065550 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (954638303 ^ var14)) {
                  var19 = 396342972 ^ var14;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -954110615 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (2002591085 ^ var14)) {
                     var19 = 161871367 ^ var14;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1632702000 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (596248694 ^ var14)) {
                        var19 = 1008191884 ^ var14;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1135656318 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (709759986 ^ var14)) {
                           var19 = 2027116276 ^ var14;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1485890790 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (774969863 ^ var14)) {
                              var19 = 1040546330 ^ var14;
                              throw new IOException();
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      int var18 = 1551604542;
      return var7;
   }

   // CFNOTE: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void m1484() {
      Throwable var3;
      int var17;
      label145: {
         label144: {
            label143: {
               label142: {
                  var17 = 345395361;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1531804408) {
                     var17 = 224015921;
                     Object var4 = this.f1669;
                     Object var2 = var4;
                     synchronized (var4){} // Corpseflower: monitorenter 
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1792127368) {
                        break label142;
                     }

                     var17 = 996399584;

                     try {
                        this.f1668.clear();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -618737919) {
                           break label142;
                        }

                        var17 = 4956666;
                        // Corpseflower: monitorexit
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 39653328) {
                           break label143;
                        }
                     } catch (Throwable var16) {
                        Throwable var10000 = var16;
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var17)) {
                           case -618737919:
                              var17 = m1488(var17, 732604136);
                              break;
                           case 39653328:
                              var17 ^= 277012210;
                              break;
                           default:
                              throw new RuntimeException("Error in hash");
                        }

                        while (true) {
                           try {
                              var3 = var10000;
                              // Corpseflower: monitorexit
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -2041841600) {
                                 break label145;
                              }
                              break label144;
                           } catch (Throwable var15) {
                              var10000 = var15;
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var17)) {
                                 case -2041841600:
                                    var17 ^= 0;
                                    break;
                                 default:
                                    throw new RuntimeException("Error in hash");
                              }
                           }
                        }
                     }

                     var17 = 466030288;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -566724992) {
                        break label143;
                     }

                     label126:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                           case 97630068:
                              var17 = 1369865632;
                              break label126;
                           case 372262118:
                           default:
                              break label144;
                           case 838415150:
                              break;
                           case 1500299702:
                              break label126;
                        }
                     }

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17) != 238207680) {
                           throw null;
                        }

                        throw new RuntimeException();
                     } catch (RuntimeException var14) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var17)) {
                           case -1925976830:
                              var17 = m1488(var17, 827257031);
                              break;
                           case 1109950824:
                              var17 = 1756208458 ^ var17;
                              break;
                           default:
                              throw new IllegalAccessException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 121924411) {
                        int var23 = 958217750 ^ var17;
                        return;
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 121924411) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (343280466 ^ var17)) {
                        int var21 = 1163105095 ^ var17;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1531804408 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1731458030 ^ var17)) {
                           var21 = 1627784955 ^ var17;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -810706038) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1663319426 ^ var17)) {
                     int var27 = 1523339533 ^ var17;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -618737919 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1122847149 ^ var17)) {
                        var27 = 1015483179 ^ var17;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1792127368 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (43759129 ^ var17)) {
                           var27 = 2061321997 ^ var17;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 39653328) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (198988930 ^ var17)) {
                  int var24 = 908540192 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -566724992 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (928501911 ^ var17)) {
                     var24 = 624769510 ^ var17;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 642109098 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (84987674 ^ var17)) {
                        var24 = 1206085707 ^ var17;
                        throw new IOException();
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1925976830) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (419655640 ^ var17)) {
               int var19 = 373282411 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -2041841600 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1717423792 ^ var17)) {
                  var19 = 9092452 ^ var17;
                  throw new IOException("double");
               }
            }
         }
      }

      var17 = 1409402589 ^ var17;
      throw var3;
   }

   private void m1485() {
      int var15;
      label58: {
         var15 = 590913371;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 432339673) {
            var15 = 794203261;
            this.f1671 = null;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 2058658793) {
               break label58;
            }

            var15 = 515785215;
            this.f1672 = 0L;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -168685576) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -168685576) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 190480855);

               throw new RuntimeException("double");
            }

            var15 = 1012824157;
            C163 var5 = this.f1670;
            Vec3 var9 = f1660;
            var5.setBase(var9);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -487341335) {
               break label58;
            }

            var15 = 1982081194;
            String var11 = this.m1478();
            this.setSuffix(var11);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1323219629) {
               return;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1323219629) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (599049535 ^ var15)) {
               int var10000 = 640215867 ^ var15;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 432339673 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (184994349 ^ var15)) {
                  var10000 = 503427072 ^ var15;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1620036813) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1930721654 ^ var15)) {
            int var18 = 238189746 ^ var15;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 2058658793 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (620008394 ^ var15)) {
               var18 = 894737211 ^ var15;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -487341335 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1653173930 ^ var15)) {
                  var18 = 1407859489 ^ var15;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   static {
      f1675[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1675[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1675[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1675[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1675[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1675[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1675[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1675[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1675[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1675[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1675[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1675[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1675[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1675[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1675[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1675[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1675[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1675[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var11 = 865866198;
      int var8 = new Random(6957142892510734325L).nextInt();
      f1673 = 339515352 ^ var8;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1663005007) {
         Vec3 var0 = new Vec3(0.0, 0.0, 0.0);
         f1660 = var0;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1663005007) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1748111240
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -666306910
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1504612734
         );

         throw new IllegalAccessException();
      }
   }

   public static String awcdpunnto(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m1486() {
      return new byte[]{
         51,
         127,
         115,
         122,
         96,
         33,
         67,
         3,
         17,
         96,
         95,
         115,
         31,
         107,
         65,
         16,
         105,
         4,
         102,
         115,
         99,
         64,
         125,
         107,
         41,
         43,
         111,
         87,
         40,
         8,
         53,
         108,
         113,
         21,
         97,
         124,
         121,
         67,
         112,
         54,
         15,
         83,
         38,
         63,
         12,
         23,
         82,
         103,
         50,
         21,
         122,
         37,
         70,
         10,
         28,
         65,
         81,
         109,
         55,
         80,
         45,
         99,
         68,
         65,
         97,
         81,
         77,
         12,
         4,
         82,
         39,
         72,
         7,
         70,
         8,
         67,
         7,
         87,
         42,
         31,
         93,
         90,
         49,
         5
      };
   }

   private static byte[] m1487() {
      return new byte[]{-5, -71, 67, 34, 86, 101};
   }

   private static int m1488(int var0, int var1) {
      return var0 ^ var1;
   }

   private static final class TimedPacket {
      private final Packet<?> f2802;
      private final long f2803;
      private static int f2804;
      private transient int f2805;
      private static String f2806 = ByteBuffer.wrap(m2945()).asCharBuffer().toString();
      private static String[] f2807 = new String[15];

      private TimedPacket(Packet<?> var1, long var2) {
         int var11 = 1307549893;
         this.f2805 = 620864078 ^ f2804;

         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
               case 117443218:
                  var11 = 1355218185;
               case 1453553444:
                  var11 = 1120898861 ^ var11;
                  this.f2802 = var1;
                  var11 = 1261235300 ^ var11;
                  this.f2803 = var2;
                  int var10000 = 642325247 ^ var11;
                  return;
               case 308605884:
               default:
                  throw new RuntimeException();
               case 1743338227:
            }
         }
      }

      static {
         f2807[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f2807[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f2807[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
         f2807[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
         f2807[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
         f2807[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
         f2807[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
         f2807[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
         f2807[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
         f2807[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
         f2807[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
         f2807[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
         f2807[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
         f2807[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
         f2807[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
         int var3 = new Random(-4093659239361535055L).nextInt();
         f2804 = 1725857690 ^ var3;
      }

      public static String pmaqusvprd(byte[] var0, int var1) {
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
         String var29 = f2806;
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

      private static byte[] m2945() {
         return new byte[0];
      }
   }
}
