package a.modules.impl.player;

import com.mojang.authlib.GameProfile;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.util.MovementInput;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C445 extends C72 {
   private static final int f2766 = -8008;
   private final C60 f2767;
   private EntityOtherPlayerMP f2768;
   private static int f2769;
   private transient int f2770;
   private static byte[] f2771 = m2780();
   private static String[] f2772 = new String[18];

   public C445() {
      C16 var3 = C16.PLAYER;
      super("Freecam", var3, "allows you to look around freely");
      this.f2770 = 1714328658 ^ f2769;
      C60 var15 = new C60("Speed", 1.0, 9.5, 0.1, 0.1);
      this.f2767 = var15;
      C41[] var17 = new C41[1];
      C60 var21 = this.f2767;
      var17[0] = var21;
      this.addSettings(var17);
   }

   @Override
   public void onEnable() {
      int var51;
      label132: {
         var51 = 599803129;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 503457737) {
            var51 = 777494199;
            if (!this.isInGame()) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1924986297) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1924986297) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 2543801);

                  throw new RuntimeException("double");
               }

               var51 = 746736890;
               boolean var36 = false;
               this.toggleSilent(var36);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1678927825) {
                  return;
               }
               break label132;
            }

            var51 = m2781(var51, 205332857);
            WorldClient var39 = mc.theWorld;
            GameProfile var43 = mc.thePlayer.getGameProfile();
            EntityOtherPlayerMP var2 = new EntityOtherPlayerMP(var39, var43);
            this.f2768 = var2;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 324402801) {
               var51 = 504735778 ^ var51;
               EntityOtherPlayerMP var10 = this.f2768;
               EntityPlayerSP var25 = mc.thePlayer;
               var10.copyLocationAndAnglesFrom(var25);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -470237343) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -470237343) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != (1519915402 ^ var51));

                  int var63 = 433065483 ^ var51;
                  throw new RuntimeException("double");
               }

               var51 = 440521874 ^ var51;
               EntityOtherPlayerMP var12 = this.f2768;
               float var28 = mc.thePlayer.rotationYawHead;
               var12.rotationYawHead = var28;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 838212593) {
                  var51 ^= 291396845;
                  EntityOtherPlayerMP var14 = this.f2768;
                  var14.setVelocity(0.0, 0.0, 0.0);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1157301095) {
                     var51 = 457561377 ^ var51;
                     EntityOtherPlayerMP var16 = this.f2768;
                     byte var31 = (byte)(740641459 ^ var51);
                     var16.noClip = (boolean)var31;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1630164369) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1630164369) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != (1893719954 ^ var51));

                        int var62 = 1593267373 ^ var51;
                        throw new IOException("double");
                     }

                     var51 = 1493223433 ^ var51;
                     EntityOtherPlayerMP var18 = this.f2768;
                     byte var32 = (byte)(1965392570 ^ var51);
                     var18.setInvisible((boolean)var32);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1456728613) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1456728613) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != (1549279621 ^ var51));

                        int var61 = 1286529752 ^ var51;
                        throw new IOException("double");
                     }

                     var51 = 1343372980 ^ var51;
                     WorldClient var20 = mc.theWorld;
                     short var33 = (short)(-624403273 ^ var51);
                     EntityOtherPlayerMP var38 = this.f2768;
                     var20.addEntityToWorld(var33, var38);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 700309625) {
                        var51 = 1326412988 ^ var51;
                        Minecraft var21 = mc;
                        EntityOtherPlayerMP var35 = this.f2768;
                        var21.setRenderViewEntity(var35);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1371948443) {
                           var51 = 1401758805 ^ var51;
                           super.onEnable();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -844142799) {
                              int var60 = 629925302 ^ var51;
                              return;
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -844142799) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != (1210952403 ^ var51));

                           int var59 = 379551590 ^ var51;
                           throw new RuntimeException("double");
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1371948443) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != (799776767 ^ var51));

                        int var58 = 1412124115 ^ var51;
                        throw new IllegalAccessException("double");
                     }
                     break label132;
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 503457737) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (380143969 ^ var51)) {
               int var10000 = 289873835 ^ var51;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -504345984 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (84407684 ^ var51)) {
                  var10000 = 485653597 ^ var51;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 838212593 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1589958251 ^ var51)) {
                     var10000 = 1709098471 ^ var51;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 324402801 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (175665539 ^ var51)) {
                        var10000 = 1710281341 ^ var51;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1157301095 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (160499185 ^ var51)) {
                           var10000 = 1410632959 ^ var51;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 700309625) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (694579377 ^ var51)) {
            int var64 = 1971228228 ^ var51;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1678927825 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (304095831 ^ var51)) {
               var64 = 194925790 ^ var51;
               throw new IOException("double");
            }
         }
      }
   }

   @Override
   public void onDisable() {
      int var17 = 1961986956;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1483973533) {
         label98: {
            var17 = 1757597873;
            if (this.isInGame()) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1175881099) {
                  break label98;
               }

               var17 = 1637932713;
               if (this.f2768 != null) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 218559819) {
                     break label98;
                  }

                  var17 = 1565498847;
                  Minecraft var6 = mc;
                  EntityPlayerSP var11 = mc.thePlayer;
                  var6.setRenderViewEntity(var11);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -360911110) {
                     break label98;
                  }

                  var17 = 160798779;
                  WorldClient var8 = mc.theWorld;
                  EntityOtherPlayerMP var13 = this.f2768;
                  var8.removeEntity(var13);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1286390232) {
                     break label98;
                  }

                  var17 = 2071501140;
                  this.f2768 = null;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -607860061) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -607860061) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 52131693);

                     throw new IOException("double");
                  }

                  var17 = 1612112819;
               } else {
                  var17 = m2781(var17, 28720410);
               }
            } else {
               var17 = m2781(var17, 148124418);
            }

            super.onDisable();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 12000667) {
               int var26 = 2011310153 ^ var17;
               return;
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 12000667) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != (912795643 ^ var17));

            int var25 = 719321461 ^ var17;
            throw new IllegalAccessException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1286390232) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1288708484 ^ var17)) {
               int var10000 = 1287784174 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -360911110 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (982945780 ^ var17)) {
                  var10000 = 2131360461 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 218559819 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1142083522 ^ var17)) {
                     var10000 = 1718655028 ^ var17;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1175881099 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1575094604 ^ var17)) {
                        var10000 = 1769612075 ^ var17;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1079615536 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1891721055 ^ var17)) {
                           var10000 = 2072343286 ^ var17;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1483973533) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 468918524);

         throw new IllegalAccessException("double");
      }
   }

   @Override
   public void onUpdateEvent(C403 var1) {
      int var13 = 1101034581;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 218342058) {
         label136: {
            label137: {
               var13 = 715009755;
               if (this.isInGame()) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1425110745) {
                     break label136;
                  }

                  var13 = 1869941732;
                  if (this.f2768 == null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 2074631971) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 2074631971) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 749077652);

                        throw new RuntimeException("double");
                     }

                     var13 = 2006690972;
                     break label137;
                  }

                  label98:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
                        case 133343356:
                           var13 = 663789868;
                        case 545570450:
                           break label98;
                        case 661080439:
                           break;
                        case 1020552470:
                        default:
                           break label136;
                     }
                  }

                  this.m2776();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1015351649) {
                     break label136;
                  }

                  var13 ^= 743006374;
                  this.m2777();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1590561872) {
                     var13 = 830187907 ^ var13;
                     this.m2778();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -720158647) {
                        int var18 = 1535177309 ^ var13;
                        return;
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -720158647) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (2081971479 ^ var13)) {
                           int var16 = 2052184736 ^ var13;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1097026528 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1225456778 ^ var13)) {
                              var16 = 1005481809 ^ var13;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }
               } else {
                  label111:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
                        case 43143254:
                           var13 = 2006690972;
                           break label137;
                        case 550474243:
                        default:
                           break label111;
                        case 1418030673:
                           break label137;
                        case 1520633586:
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1590561872) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != (1450792268 ^ var13));

               int var10000 = 1231674196 ^ var13;
               throw new IOException("double");
            }

            byte var3 = (byte)(2006690972 ^ var13);
            this.toggleSilent((boolean)var3);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -1126341405) {
               int var20 = 1615346200 ^ var13;
               return;
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1126341405) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != (292276423 ^ var13));

            int var19 = 104171311 ^ var13;
            throw new IOException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1425110745) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1274135152 ^ var13)) {
               int var21 = 1553268140 ^ var13;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 1015351649 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1336839053 ^ var13)) {
                  var21 = 1144668566 ^ var13;
                  throw new IllegalAccessException();
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 152359587) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 421506153
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 218342058
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 994175079
         );

         throw new IllegalAccessException("double");
      }
   }

   @Override
   public void onMoveInputEvent(C464 var1) {
      int var5 = 2071300846;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -609462413) {
         var5 = 297684353;
         this.m2777();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1913492472) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1913492472) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (1319426319 ^ var5)) {
            int var10000 = 35066274 ^ var5;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -609462413 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (613830108 ^ var5)) {
               var10000 = 1628112157 ^ var5;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 522615936 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (1289731574 ^ var5)) {
                  var10000 = 130089025 ^ var5;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   @Override
   public void onPacketSendEvent(C56 var1) {
      int var17;
      label91: {
         var17 = 100484208;
         label83:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 803873664) {
            var17 = 1908973232;
            Packet var3 = var1.getPacket();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1908083325) {
               break label91;
            }

            var17 = 1841840484;
            if (!(var3 instanceof C0APacketAnimation)) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1849821987) {
                  break label83;
               }

               var17 = 355258138;
               if (!(var3 instanceof C02PacketUseEntity)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1452902192) {
                     break label83;
                  }

                  var17 = 900660623;
                  if (!(var3 instanceof C07PacketPlayerDigging)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1384649607) {
                        break label91;
                     }

                     var17 = 9345506;
                     if (!(var3 instanceof C08PacketPlayerBlockPlacement)) {
                        return;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 74764048) {
                        break label91;
                     }

                     var17 = 1194905766;
                  } else {
                     var17 = 1194905766;
                  }
               } else {
                  var17 = 1194905766;
               }
            } else {
               var17 = m2781(var17, 720409026);
            }

            var1.cancel();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 969311538) {
               int var20 = 1775672361 ^ var17;
               return;
            }
            break label91;
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1849821987) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (2048251513 ^ var17)) {
               int var10000 = 52833594 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 803873664 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (568226571 ^ var17)) {
                  var10000 = 1206538365 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1452902192 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1401586592 ^ var17)) {
                     var10000 = 1238898324 ^ var17;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1384649607) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (362859079 ^ var17)) {
            int var21 = 2119872878 ^ var17;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 2003985529 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1916227997 ^ var17)) {
               var21 = 297424709 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 74764048 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1213648375 ^ var17)) {
                  var21 = 1943332696 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 969311538 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1585213734 ^ var17)) {
                     var21 = 766209512 ^ var17;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1908083325 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (232923396 ^ var17)) {
                        var21 = 1822835944 ^ var17;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      }
   }

   private void m2776() {
      int var20 = 271723546;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -2121178928) {
         var20 = 65510688;
         C03PacketPlayer.C04PacketPlayerPosition var1 = new C03PacketPlayer.C04PacketPlayerPosition;
         double var7 = mc.thePlayer.posX;
         EntityPlayerSP var9 = mc.thePlayer;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 524085504) {
            var20 = 1075439587;
            double var11 = var9.getEntityBoundingBox().minY;
            double var14 = mc.thePlayer.posZ;
            boolean var17 = mc.thePlayer.onGround;
            var1.<init>(var7, var11, var14, var17);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 13582106) {
               var20 = 2130496163;
               C73.sendPacketNoEvent(var1);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -135899877) {
                  return;
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -135899877) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1314467107);

               throw new IOException("double");
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 13582106) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 946769704
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1638305855
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1293649554
            );

            throw new RuntimeException();
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -2121178928) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1290558300 ^ var20)) {
            int var10000 = 483764548 ^ var20;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 524085504 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (976604677 ^ var20)) {
               var10000 = 709834752 ^ var20;
               throw new IOException("double");
            }
         }
      }
   }

   private void m2777() {
      int var34;
      label114: {
         var34 = 762136405;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1802123945) {
            var34 = 623895405;
            if (mc.thePlayer == null) {
               m2781(var34, 1623123962);
               return;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 696195945) {
               break label114;
            }

            var34 = 130658150;
            if (mc.thePlayer.movementInput == null) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1045265200) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1045265200) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1058899733);

                  throw new IOException("double");
               }

               return;
            }

            var34 = m2781(var34, 1712637032);
            MovementInput var9 = mc.thePlayer.movementInput;
            var9.moveForward = 0.0F;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 250304627) {
               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 747119802) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1711511984 ^ var34)) {
                     int var43 = 1921854351 ^ var34;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 250304627 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (967848928 ^ var34)) {
                        var43 = 496159307 ^ var34;
                        throw new IOException("double");
                     }
                  }
               }
            }

            var34 = 968526017 ^ var34;
            MovementInput var12 = mc.thePlayer.movementInput;
            var12.moveStrafe = 0.0F;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1019273606) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1019273606) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != (848425738 ^ var34));

               int var42 = 1932070443 ^ var34;
               throw new IOException("double");
            }

            var34 = 326451256 ^ var34;
            MovementInput var15 = mc.thePlayer.movementInput;
            byte var26 = (byte)(1259512823 ^ var34);
            var15.jump = (boolean)var26;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1486167994) {
               var34 = 1249038127 ^ var34;
               MovementInput var18 = mc.thePlayer.movementInput;
               byte var27 = (byte)(23096536 ^ var34);
               var18.sneak = (boolean)var27;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 184772288) {
                  var34 ^= 957952009;
                  EntityPlayerSP var20 = mc.thePlayer;
                  var20.moveForward = 0.0F;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1010112887) {
                     var34 = 461925091 ^ var34;
                     EntityPlayerSP var22 = mc.thePlayer;
                     var22.moveStrafing = 0.0F;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 529117585) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 529117585) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != (1128798441 ^ var34));

                        int var41 = 1220447344 ^ var34;
                        throw new IOException("double");
                     }

                     var34 = 562149687 ^ var34;
                     EntityPlayerSP var24 = mc.thePlayer;
                     byte var30 = (byte)(40931077 ^ var34);
                     var24.setSprinting((boolean)var30);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 327448616) {
                        int var40 = 809913315 ^ var34;
                        return;
                     }
                  }
               }
               break label114;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1486167994) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (448571746 ^ var34)) {
               int var10000 = 811773 ^ var34;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1802123945 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (2029227845 ^ var34)) {
                  var10000 = 1761989726 ^ var34;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 696195945) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1970654006 ^ var34)) {
            int var45 = 1405887454 ^ var34;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 327448616 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1965314730 ^ var34)) {
               var45 = 832784492 ^ var34;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 184772288 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (56646218 ^ var34)) {
                  var45 = 719949268 ^ var34;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1010112887 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (679829650 ^ var34)) {
                     var45 = 996673056 ^ var34;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      }
   }

   private void m2778() {
      int var234 = 469408179;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == -539701864) {
         label332: {
            label331: {
               label330: {
                  label329: {
                     label328: {
                        var234 = 1775785837;
                        EntityOtherPlayerMP var17 = this.f2768;
                        double var118 = this.f2768.posX;
                        var17.prevPosX = var118;
                        label327:
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == 1321384811) {
                           var234 = 686814703;
                           EntityOtherPlayerMP var19 = this.f2768;
                           double var122 = this.f2768.posY;
                           var19.prevPosY = var122;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != 1199550329) {
                              break label328;
                           }

                           var234 = 1683550448;
                           EntityOtherPlayerMP var21 = this.f2768;
                           double var126 = this.f2768.posZ;
                           var21.prevPosZ = var126;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != 583501699) {
                              break label329;
                           }

                           var234 = 1811191180;
                           EntityOtherPlayerMP var23 = this.f2768;
                           double var130 = this.f2768.posX;
                           var23.lastTickPosX = var130;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != 1604627555) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != 1604627555) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != 83187637);

                              throw new IllegalAccessException("double");
                           }

                           var234 = 579042488;
                           EntityOtherPlayerMP var25 = this.f2768;
                           double var134 = this.f2768.posY;
                           var25.lastTickPosY = var134;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != 337372609) {
                              break label329;
                           }

                           var234 = 889626821;
                           EntityOtherPlayerMP var27 = this.f2768;
                           double var138 = this.f2768.posZ;
                           var27.lastTickPosZ = var138;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != -1472920023) {
                              break label330;
                           }

                           var234 = 1545673546;
                           EntityOtherPlayerMP var29 = this.f2768;
                           EntityOtherPlayerMP var141 = this.f2768;
                           float var166 = mc.thePlayer.rotationYaw;
                           var141.rotationYawHead = var166;
                           var29.rotationYaw = var166;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != -519513518) {
                              break label328;
                           }

                           var234 = 1588775159;
                           EntityOtherPlayerMP var31 = this.f2768;
                           float var144 = mc.thePlayer.rotationPitch;
                           var31.rotationPitch = var144;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != -174700614) {
                              break label328;
                           }

                           var234 = 1593867693;
                           double var8 = this.f2767.getValue();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != -133960342) {
                              break label329;
                           }

                           var234 = 2028780964;
                           double var10 = 0.0;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != -949621469) {
                              break label328;
                           }

                           var234 = 945544097;
                           double var12 = 0.0;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != -1025581815) {
                              break label328;
                           }

                           var234 = 100838907;
                           double var14 = 0.0;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != 806711256) {
                              break label331;
                           }

                           var234 = 1742244251;
                           if (mc.gameSettings.keyBindForward.isKeyDown()) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != 1053052123) {
                                 break label330;
                              }

                              var234 = 921149031;
                              float var147 = this.f2768.rotationYawHead;
                              double[] var16 = this.m2779(var147, var8);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != -1220742343) {
                                 break label327;
                              }

                              var234 = 814231382;
                              byte var207 = 0;
                              double var170 = var16[var207];
                              var10 = 0.0 + var170;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != -2076083535) {
                                 break label331;
                              }

                              var234 = 861346961;
                              byte var208 = 1;
                              double var173 = var16[var208];
                              var14 = 0.0 + var173;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != -1699158903) {
                                 break label329;
                              }

                              var234 = 688681870;
                           } else {
                              var234 = m2781(var234, 1322580501);
                           }

                           if (mc.gameSettings.keyBindBack.isKeyDown() != (688681870 ^ var234)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != 1214487665) {
                                 break label328;
                              }

                              var234 = 1845434755 ^ var234;
                              float var150 = this.f2768.rotationYawHead;
                              double var177 = -var8;
                              double[] var229 = this.m2779(var150, var177);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != 664490090) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != 664490090) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != (190084244 ^ var234));

                                 int var10000 = 1297176366 ^ var234;
                                 throw new IOException("double");
                              }

                              var234 = 513538362 ^ var234;
                              byte var209 = (byte)(1516802871 ^ var234);
                              double var180 = var229[var209];
                              var10 += var180;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != -750478918) {
                                 break label328;
                              }

                              var234 ^= 1499224829;
                              byte var210 = (byte)(53791179 ^ var234);
                              double var183 = var229[var210];
                              var14 += var183;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != 430329424) {
                                 break label328;
                              }

                              var234 = 1401256065 ^ var234;
                           } else {
                              var234 = m2781(var234, 2042479301);
                           }

                           if (mc.gameSettings.keyBindLeft.isKeyDown() != (1353822539 ^ var234)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != -2054321574) {
                                 break label327;
                              }

                              var234 ^= 883927458;
                              float var153 = this.f2768.rotationYawHead;
                              float var154 = var153 - 90.0F;
                              double[] var230 = this.m2779(var154, var8);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != 552650571) {
                                 break label327;
                              }

                              var234 ^= 1657354389;
                              byte var211 = (byte)(114761852 ^ var234);
                              double var189 = var230[var211];
                              var10 += var189;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != 918094816) {
                                 break label327;
                              }

                              var234 = 1408070819 ^ var234;
                              byte var212 = (byte)(1429886174 ^ var234);
                              double var192 = var230[var212];
                              var14 += var192;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != -1445812486) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != -1445812486) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != (761568887 ^ var234));

                                 int var245 = 1858849854 ^ var234;
                                 throw new IOException("double");
                              }

                              var234 = 453108722 ^ var234;
                           } else {
                              var234 = m2781(var234, 512362086);
                           }

                           if (mc.gameSettings.keyBindRight.isKeyDown() != (1312536365 ^ var234)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != 1910356330) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != 1910356330) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != (1093412848 ^ var234));

                                 int var246 = 870315443 ^ var234;
                                 throw new IllegalAccessException("double");
                              }

                              var234 = 339358433 ^ var234;
                              float var157 = this.f2768.rotationYawHead;
                              float var158 = var157 + 90.0F;
                              double[] var231 = this.m2779(var158, var8);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != -804508062) {
                                 break label328;
                              }

                              var234 = 457448794 ^ var234;
                              byte var213 = (byte)(1095080086 ^ var234);
                              double var198 = var231[var213];
                              var10 += var198;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != 170706098) {
                                 break label329;
                              }

                              var234 ^= 404044495;
                              byte var214 = (byte)(1498456664 ^ var234);
                              double var201 = var231[var214];
                              var14 += var201;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != -897248566) {
                                 break label329;
                              }

                              var234 = 1562180652 ^ var234;
                           } else {
                              var234 = m2781(var234, 1249372504);
                           }

                           if (mc.gameSettings.keyBindJump.isKeyDown() != (72113781 ^ var234)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != 576910248) {
                                 break label332;
                              }

                              var234 = 656402324 ^ var234;
                              var12 = 0.0 + var8;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != 446549769) {
                                 break label330;
                              }

                              var234 = 408991273 ^ var234;
                           } else {
                              var234 = 1065308605 ^ var234;
                           }

                           if (mc.gameSettings.keyBindSneak.isKeyDown() != (993202120 ^ var234)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != -644317631) {
                                 break label328;
                              }

                              var234 = 637756568 ^ var234;
                              var12 -= var8;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != -377267584) {
                                 break label327;
                              }

                              var234 = 1001263680 ^ var234;
                           } else {
                              var234 = m2781(var234, 497907416);
                           }

                           EntityOtherPlayerMP var116 = this.f2768;
                           double var161 = this.f2768.posX;
                           double var163 = var161 + var10;
                           double var219 = this.f2768.posY;
                           double var221 = var219 + var12;
                           double var225 = this.f2768.posZ;
                           double var227 = var225 + var14;
                           var116.setPosition(var163, var221, var227);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == 888391809) {
                              int var255 = 776575701 ^ var234;
                              return;
                           }
                           break label332;
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != 1321384811) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (760439383 ^ var234)) {
                              int var247 = 797111052 ^ var234;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == 552650571 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (1468997522 ^ var234)) {
                                 var247 = 14361466 ^ var234;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == -2054321574
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (1634041380 ^ var234)) {
                                    var247 = 811714885 ^ var234;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == -1220742343
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (330762844 ^ var234)) {
                                       var247 = 558801436 ^ var234;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == 918094816
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (1825780642 ^ var234)) {
                                          var247 = 738174812 ^ var234;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == -377267584
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (551412845 ^ var234)) {
                                             var247 = 146469839 ^ var234;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != -1025581815) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (388902634 ^ var234)) {
                           int var267 = 793914285 ^ var234;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == -519513518 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (73592191 ^ var234)) {
                              var267 = 1582157989 ^ var234;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == -804508062 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (1575347671 ^ var234)
                                 )
                               {
                                 var267 = 789826033 ^ var234;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == 1199550329
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (338000824 ^ var234)) {
                                    var267 = 87463316 ^ var234;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == -174700614
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (624623119 ^ var234)) {
                                       var267 = 177740232 ^ var234;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == -750478918
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (1845425750 ^ var234)) {
                                          var267 = 950878764 ^ var234;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == 1214487665
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (896335974 ^ var234)) {
                                             var267 = 852628022 ^ var234;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == 430329424
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (430620157 ^ var234)) {
                                                var267 = 876812155 ^ var234;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == -949621469
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (1816593984 ^ var234)) {
                                                   var267 = 1574422783 ^ var234;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == -644317631
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (1717702632 ^ var234)) {
                                                      var267 = 1809090272 ^ var234;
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

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != -897248566) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (1988045289 ^ var234)) {
                        int var261 = 160498745 ^ var234;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == -133960342 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (1554147580 ^ var234)) {
                           var261 = 1652792521 ^ var234;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == 337372609 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (1467273204 ^ var234)) {
                              var261 = 1385678205 ^ var234;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == -1699158903 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (507298012 ^ var234)
                                 )
                               {
                                 var261 = 1006027799 ^ var234;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == 170706098
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (761596168 ^ var234)) {
                                    var261 = 1504768403 ^ var234;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == 583501699
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (151006511 ^ var234)) {
                                       var261 = 685053996 ^ var234;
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
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != -1472920023) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (1663065825 ^ var234)) {
                     int var258 = 1327172747 ^ var234;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == 446549769 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (259233039 ^ var234)) {
                        var258 = 410552307 ^ var234;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == 1053052123 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (1267460344 ^ var234)) {
                           var258 = 53080430 ^ var234;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != 806711256) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (529915530 ^ var234)) {
                  int var256 = 1091969866 ^ var234;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == -2076083535 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (41957038 ^ var234)) {
                     var256 = 211349365 ^ var234;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != 888391809) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (1612265458 ^ var234)) {
               int var253 = 251309273 ^ var234;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == 576910248 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) == (1821282981 ^ var234)) {
                  var253 = 1915319641 ^ var234;
                  throw new IOException("double");
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != -539701864) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var234) != 236962405);

         throw new RuntimeException("double");
      }
   }

   private double[] m2779(float var1, double var2) {
      int var34 = 1679720549;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 552862507) {
         var34 = 1688517049;
         double var10 = Math.toRadians(var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 623234507) {
            double[] var17 = new double[2];
            byte var5 = 0;
            double var21 = -Math.sin(var10);
            double var23 = var21 * var2;
            var17[var5] = var23;
            byte var18 = 1;
            double var27 = Math.cos(var10);
            double var29 = var27 * var2;
            var17[var18] = var29;
            return var17;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 623234507) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (680655542 ^ var34)) {
            int var10000 = 70928061 ^ var34;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 552862507 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (694045535 ^ var34)) {
               var10000 = 1379805007 ^ var34;
               throw new IOException();
            }
         }
      }
   }

   static {
      f2772[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2772[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2772[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2772[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2772[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2772[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2772[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2772[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2772[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2772[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2772[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2772[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2772[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2772[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2772[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2772[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2772[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2772[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(-8417625790888793249L).nextInt();
      f2769 = -275024617 ^ var3;
   }

   public static String omawszgnlu(byte[] var0, int var1) {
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
         byte[] var28 = f2771;
         int var35 = f2771.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m2780() {
      return new byte[]{104, 75, 118, 33, 36, 8, 44, 11, 105, 119, 101, 48, 103, 35, 7, 112, 113, 64, 44, 59, 69};
   }

   private static int m2781(int var0, int var1) {
      return var1 ^ var0;
   }
}
