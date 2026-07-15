package a.modules.impl.combat;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C107 extends C72 {
   private EntityLivingBase f611;
   private final List<EntityLivingBase> f612;
   private final C214 f613;
   private final C60 f614;
   private final C60 f615;
   private final C60 f616;
   private final C311 f617;
   private static int f618;
   private transient int f619;
   private static String f620 = ByteBuffer.wrap(m443()).asCharBuffer().toString();
   private static String[] f621 = new String[17];

   public C107() {
      int var79 = 1530372631;
      C16 var3 = C16.COMBAT;
      super("IdleFighter", var3, "Automatically finds the nearest player and attempts to kill them");
      m444(var79, 1942235403);
      var79 = 687049500;
      this.f619 = 386618938 ^ f618;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var79)) {
            case 257422709:
               var79 = 765102091;
            case 1154517719:
               var79 = 327041853 ^ var79;
               ArrayList var17 = new ArrayList();
               this.f612 = var17;
               var79 = 1856423885 ^ var79;
               C295[] var33 = new C295[4];
               C295 var7 = new C295("Players", true);
               var33[0] = var7;
               C295 var57 = new C295("Animals", false);
               var33[1] = var57;
               C295 var58 = new C295("Mobs", false);
               var33[2] = var58;
               C295 var59 = new C295("Invisibles", false);
               var33[3] = var59;
               C214 var18 = new C214("Targets", var33);
               this.f613 = var18;
               var79 = 1361776504 ^ var79;
               C60 var19 = new C60("Min CPS", 10.0, 20.0, 1.0, 1.0);
               this.f614 = var19;
               var79 = 1547794857 ^ var79;
               C60 var20 = new C60("Max CPS", 10.0, 20.0, 1.0, 1.0);
               this.f615 = var20;
               var79 = 917696316 ^ var79;
               C60 var21 = new C60("Reach", 4.0, 6.0, 3.0, 0.1);
               this.f616 = var21;
               var79 = 1951817522 ^ var79;
               C311 var22 = new C311();
               this.f617 = var22;
               var79 = 399524577 ^ var79;
               C41[] var24 = new C41[4];
               C214 var41 = this.f613;
               var24[0] = var41;
               C60 var43 = this.f614;
               var24[1] = var43;
               C60 var45 = this.f615;
               var24[2] = var45;
               C60 var47 = this.f616;
               var24[3] = var47;
               this.addSettings(var24);
               int var10000 = 558252782 ^ var79;
               return;
            case 323615552:
               break;
            case 1913406848:
            default:
               throw new IllegalAccessException();
         }
      }
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var165;
      label582: {
         label583: {
            label529: {
               label528: {
                  label527: {
                     label591: {
                        label585: {
                           label523: {
                              label522: {
                                 var165 = 2082705975;
                                 label521:
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == -518221381) {
                                    var165 = 38241324;
                                    double var15 = this.f614.getValue();
                                    double var98 = this.f615.getValue();
                                    if (var15 > var98) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 305930592) {
                                          break label522;
                                       }

                                       var165 = 1924584445;
                                       C60 var19 = this.f614;
                                       double var59 = this.f614.getValue();
                                       double var61 = var59 - 1.0;
                                       var19.setValue(var61);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != -1783193621) {
                                          break label528;
                                       }

                                       var165 = 1840691198;
                                    } else {
                                       var165 = m444(var165, 1878078418);
                                    }

                                    label587: {
                                       label517: {
                                          label516: {
                                             label537: {
                                                KeyBinding var22;
                                                byte var95;
                                                label538: {
                                                   var22 = mc.gameSettings.keyBindForward;
                                                   if (this.f611 != null) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 1840627699) {
                                                         break label537;
                                                      }

                                                      var165 ^= 463402316;
                                                      EntityPlayerSP var66 = mc.thePlayer;
                                                      EntityLivingBase var101 = this.f611;
                                                      double var68 = var66.getDistanceToEntity(var101);
                                                      double var119 = this.f616.getValue();
                                                      double var202;
                                                      if (((var202 = var68 - var119) == 0.0 ? 0 : (var202 < 0.0 ? -1 : 1)) > (1982350002 ^ var165)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != -1321069165) {
                                                            break label523;
                                                         }

                                                         var165 = 2075628840 ^ var165;
                                                         var95 = (byte)(228579227 ^ var165);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 1828633808) {
                                                            break label585;
                                                         }

                                                         var165 = 1792073000 ^ var165;

                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var165) != 136922103) {
                                                               throw null;
                                                            }

                                                            throw new IOException();
                                                         } catch (IOException var152) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var165)) {
                                                               case 980964755:
                                                                  var165 = 1537087263 ^ var165;
                                                                  break;
                                                               case 1474975586:
                                                                  var165 = 1982617409 ^ var165;
                                                                  break;
                                                               default:
                                                                  throw new IOException("Error in hash");
                                                            }
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != -427233943) {
                                                            break label516;
                                                         }

                                                         var165 = 429480364 ^ var165;
                                                         break label538;
                                                      }

                                                      var165 = m444(var165, 473702647);
                                                   } else {
                                                      var165 = 128112059 ^ var165;
                                                   }

                                                   var95 = (byte)(1779720773 ^ var165);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 1352864299) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 1352864299) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != (451167416 ^ var165));

                                                      int var201 = 798899876 ^ var165;
                                                      throw new IllegalAccessException("double");
                                                   }

                                                   var165 = 1331439172 ^ var165;
                                                }

                                                var22.pressed = (boolean)var95;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 708976649) {
                                                   break label521;
                                                }

                                                KeyBinding var25;
                                                byte var94;
                                                label541: {
                                                   var165 = 2014892440 ^ var165;
                                                   var25 = mc.gameSettings.keyBindJump;
                                                   if (mc.thePlayer.isCollidedHorizontally == (1565562265 ^ var165)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != -360403766) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != -360403766) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != (1091337127 ^ var165));

                                                         int var166 = 1076335089 ^ var165;
                                                         throw new RuntimeException("double");
                                                      }

                                                      var165 = 1391668326 ^ var165;
                                                      if (mc.thePlayer.isInWater() == (262388223 ^ var165)) {
                                                         label497:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var165)) {
                                                               case 239941629:
                                                                  var165 ^= 641882095;
                                                                  break label497;
                                                               case 459905485:
                                                               default:
                                                                  break label517;
                                                               case 1156877812:
                                                                  break label497;
                                                               case 1911648700:
                                                            }
                                                         }

                                                         var94 = (byte)(702672400 ^ var165);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 1326411905) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 1326411905) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != (1769220078 ^ var165));

                                                            int var10000 = 723921605 ^ var165;
                                                            throw new IOException("double");
                                                         }

                                                         var165 = 2020342625 ^ var165;
                                                         break label541;
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 2099105784) {
                                                         break label529;
                                                      }

                                                      var165 = 1750134325 ^ var165;
                                                   } else {
                                                      var165 = 983810643 ^ var165;
                                                   }

                                                   var94 = (byte)(1744000971 ^ var165);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 1067105875) {
                                                      break label537;
                                                   }

                                                   label488:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var165)) {
                                                         case 157752804:
                                                            var165 ^= 1954774739;
                                                         case 1400871139:
                                                            try {
                                                               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var165) != 94985424) {
                                                                  throw null;
                                                               }

                                                               throw new IOException();
                                                            } catch (IOException var151) {
                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var165)) {
                                                                  case -1686026040:
                                                                     var165 = 1473848299 ^ var165;
                                                                     break;
                                                                  case -1117426142:
                                                                     var165 = 319137590 ^ var165;
                                                                     break;
                                                                  default:
                                                                     throw new IllegalAccessException("Error in hash");
                                                               }
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 625498002) {
                                                               break label583;
                                                            }

                                                            var165 = m444(var165, 354623363);
                                                            break label488;
                                                         case 1030180791:
                                                         default:
                                                            break label516;
                                                         case 1721666476:
                                                      }
                                                   }
                                                }

                                                var25.pressed = (boolean)var94;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != -1940870262) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != -1940870262) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != (1486481911 ^ var165));

                                                   int var193 = 597136429 ^ var165;
                                                   throw new RuntimeException("double");
                                                }

                                                var165 = 1775993041 ^ var165;
                                                if (var1.isPre() == (944870816 ^ var165)) {
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var165)) {
                                                         case 220080567:
                                                            int var192 = 912085307 ^ var165;
                                                            return;
                                                         case 675800589:
                                                            break;
                                                         case 1389294650:
                                                            return;
                                                         case 1529936448:
                                                         default:
                                                            break label587;
                                                      }
                                                   }
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != -1030968063) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != -1030968063) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != (1059229557 ^ var165));

                                                   int var190 = 1956191767 ^ var165;
                                                   throw new RuntimeException("double");
                                                }

                                                var165 = 1551461178 ^ var165;
                                                this.m435();
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 558363859) {
                                                   break label522;
                                                }

                                                var165 = 1827451202 ^ var165;
                                                if (this.f612.isEmpty() == (147083224 ^ var165)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 1176665792) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 1176665792) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != (146743898 ^ var165));

                                                      int var187 = 993567752 ^ var165;
                                                      throw new IllegalAccessException("double");
                                                   }

                                                   var165 = 2047588671 ^ var165;
                                                   List var79 = this.f612;
                                                   byte var102 = (byte)(1926231783 ^ var165);
                                                   EntityLivingBase var81 = (EntityLivingBase)var79.get(var102);
                                                   this.f611 = var81;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != -1770014917) {
                                                      while (true) {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != -1770014917) {
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == (951165744 ^ var165)) {
                                                            int var185 = 1403528639 ^ var165;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == 980964755
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == (1782526036 ^ var165)) {
                                                               var185 = 733338851 ^ var165;
                                                               throw new IllegalAccessException("double");
                                                            }
                                                         }
                                                      }
                                                   }

                                                   var165 = 1878261879 ^ var165;
                                                   double var36 = this.f611.posX;
                                                   double var105 = this.f611.posY;
                                                   EntityLivingBase var128 = this.f611;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != -371215232) {
                                                      break label585;
                                                   }

                                                   var165 = 1020619192 ^ var165;
                                                   double var130 = var128.getEyeHeight();
                                                   double var132 = var130 / 2.0;
                                                   double var107 = var105 + var132;
                                                   double var136 = this.f611.posZ;
                                                   float var144 = mc.thePlayer.rotationYaw;
                                                   float var146 = mc.thePlayer.rotationPitch;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 259324225) {
                                                      break label591;
                                                   }

                                                   var165 = 1703682578 ^ var165;
                                                   float[] var12 = C274.getRotationsTo(var36, var107, var136, var144, var146);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 588638674) {
                                                      break label527;
                                                   }

                                                   var165 = 27396604 ^ var165;
                                                   EntityPlayerSP var40 = mc.thePlayer;
                                                   byte var109 = (byte)(1170257094 ^ var165);
                                                   float var83 = var12[var109];
                                                   var40.rotationYaw = var83;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 772122162) {
                                                      break label587;
                                                   }

                                                   var165 = 1731619254 ^ var165;
                                                   EntityPlayerSP var42 = mc.thePlayer;
                                                   byte var110 = (byte)(586603889 ^ var165);
                                                   float var85 = var12[var110];
                                                   var42.rotationPitch = var85;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 397863809) {
                                                      break label528;
                                                   }

                                                   var165 = 247899244 ^ var165;
                                                   EntityPlayerSP var44 = mc.thePlayer;
                                                   EntityLivingBase var87 = this.f611;
                                                   double var46 = var44.getDistanceToEntity(var87);
                                                   double var114 = this.f616.getValue();
                                                   double var203;
                                                   if (((var203 = var46 - var114) == 0.0 ? 0 : (var203 < 0.0 ? -1 : 1)) <= (741374236 ^ var165)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 1636026593) {
                                                         break label591;
                                                      }

                                                      var165 = 1439074148 ^ var165;
                                                      C311 var50 = this.f617;
                                                      double var124 = this.f614.getValue();
                                                      double var140 = this.f615.getValue();
                                                      double var126 = C42.getRandomInRange(var124, var140);
                                                      double var90 = 1000.0 / var126;
                                                      if (var50.hasTimeElapsed(var90) != (2046230136 ^ var165)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != -810028093) {
                                                            break label527;
                                                         }

                                                         var165 = 872362240 ^ var165;
                                                         EntityLivingBase var53 = this.f611;
                                                         Runnable var93 = () -> {
                                                            int var7 = 973172844;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -804551839) {
                                                               EntityPlayerSP var3 = mc.thePlayer;
                                                               EntityLivingBase var4 = this.f611;
                                                               C157.sendFixedAttack(var3, var4);
                                                            } else {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -780040152) {
                                                                  }
                                                               } while (
                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 459833124
                                                                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -804551839
                                                                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1508933188
                                                               );

                                                               throw new IOException();
                                                            }
                                                         };
                                                         C443.runAttack(var53, var93);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 1347320770) {
                                                            break label582;
                                                         }

                                                         var165 = 1022919959 ^ var165;
                                                         this.f617.reset();
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != -1215671429) {
                                                            break label516;
                                                         }

                                                         var165 = 1555435787 ^ var165;
                                                      } else {
                                                         var165 = 1404151068 ^ var165;
                                                      }
                                                   } else {
                                                      label470:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var165)) {
                                                            case 94226070:
                                                               var165 ^= 108470904;
                                                               break label470;
                                                            case 836039075:
                                                            default:
                                                               break label529;
                                                            case 1810587933:
                                                               break label470;
                                                            case 2110302511:
                                                         }
                                                      }
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == 1379588897) {
                                                      label401:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var165)) {
                                                            case 32140118:
                                                               var165 ^= 1316842252;
                                                            case 1317814210:
                                                               break label401;
                                                            case 1961375393:
                                                               break;
                                                            case 2056642981:
                                                            default:
                                                               break label583;
                                                         }
                                                      }

                                                      try {
                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var165) != 36755955) {
                                                            throw null;
                                                         }

                                                         throw new IOException();
                                                      } catch (IOException var150) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var165)) {
                                                            case 567378755:
                                                               var165 = 578877466 ^ var165;
                                                               break;
                                                            case 919161938:
                                                               var165 = 6545912 ^ var165;
                                                               break;
                                                            default:
                                                               throw new IOException("Error in hash");
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 903234450) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 903234450) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != (28364543 ^ var165));

                                                            int var176 = 201986195 ^ var165;
                                                            throw new RuntimeException("double");
                                                         }
                                                      }

                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var165)) {
                                                            case 151626470:
                                                               int var175 = 1219890409 ^ var165;
                                                               return;
                                                            case 315801526:
                                                               return;
                                                            case 771693748:
                                                               break;
                                                            case 1371676375:
                                                            default:
                                                               break label582;
                                                         }
                                                      }
                                                   }
                                                   break label517;
                                                }

                                                label443:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var165)) {
                                                      case 16536182:
                                                         var165 ^= 1851663222;
                                                         break label443;
                                                      case 142538502:
                                                      default:
                                                         break label523;
                                                      case 784433892:
                                                         break;
                                                      case 1046539161:
                                                         break label443;
                                                   }
                                                }

                                                this.f611 = null;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == 886269299) {
                                                   int var168 = 1754703925 ^ var165;
                                                   return;
                                                }
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 919161938) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == (1891441696 ^ var165)) {
                                                   int var195 = 1890064155 ^ var165;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == 1840627699
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == (542851582 ^ var165)) {
                                                      var195 = 197056341 ^ var165;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == 886269299
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == (987627549 ^ var165)) {
                                                         var195 = 1949914451 ^ var165;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == 1067105875
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == (449279294 ^ var165)) {
                                                            var195 = 1204169598 ^ var165;
                                                            throw new IOException();
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != -1215671429) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == (546356828 ^ var165)) {
                                                int var169 = 2139738002 ^ var165;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == -427233943
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == (278190650 ^ var165)) {
                                                   var169 = 1893331168 ^ var165;
                                                   throw new RuntimeException("double");
                                                }
                                             }
                                          }
                                       }

                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 1379588897) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != (1344749674 ^ var165));

                                       int var172 = 237641349 ^ var165;
                                       throw new IllegalAccessException("double");
                                    }

                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 772122162) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != (1106710968 ^ var165));

                                    int var191 = 1168550402 ^ var165;
                                    throw new IOException("double");
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != -518221381) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == (1443693319 ^ var165)) {
                                       int var199 = 1377166307 ^ var165;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == 708976649
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == (587495303 ^ var165)) {
                                          var199 = 978146847 ^ var165;
                                          throw new IOException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 558363859) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == (1297463900 ^ var165)) {
                                    int var188 = 1465223025 ^ var165;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == 305930592
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == (343341184 ^ var165)) {
                                       var188 = 732274078 ^ var165;
                                       throw new IllegalAccessException("double");
                                    }
                                 }
                              }
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != -1321069165) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != (1557921902 ^ var165));

                           int var167 = 1877722640 ^ var165;
                           throw new RuntimeException("double");
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != -371215232) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == (342164588 ^ var165)) {
                              int var183 = 855660805 ^ var165;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == 1828633808 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == (1582312753 ^ var165)
                                 )
                               {
                                 var183 = 335979146 ^ var165;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 1636026593) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == (1797537636 ^ var165)) {
                           int var181 = 419897801 ^ var165;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == 259324225 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == (1001929387 ^ var165)) {
                              var181 = 1827191382 ^ var165;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 588638674) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == (776819783 ^ var165)) {
                        int var179 = 690667721 ^ var165;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == -810028093 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == (216777859 ^ var165)) {
                           var179 = 181679079 ^ var165;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != -1783193621) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == (1894564711 ^ var165)) {
                     int var177 = 2067671465 ^ var165;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == 397863809 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == (138217146 ^ var165)) {
                        var177 = 363722392 ^ var165;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 2099105784) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != (993060817 ^ var165));

            int var171 = 411345933 ^ var165;
            throw new IllegalAccessException("double");
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != 625498002) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != (1938228153 ^ var165));

         int var194 = 1774591194 ^ var165;
         throw new RuntimeException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) != -1117426142) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == (805334313 ^ var165)) {
            int var173 = 87782359 ^ var165;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == 1347320770 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var165) == (1175562418 ^ var165)) {
               var173 = 1545863660 ^ var165;
               throw new IOException("double");
            }
         }
      }
   }

   @Override
   public void onDisable() {
      int var12 = 501669853;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -281608472) {
         var12 = 1659490328;
         this.f611 = null;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 391020739) {
            var12 = 265936769;
            KeyBinding var5 = mc.gameSettings.keyBindForward;
            boolean var9 = false;
            var5.pressed = var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 2127494152) {
               var12 = 1286775861;
               this.f612.clear();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1704272298) {
                  var12 = 749266951;
                  super.onDisable();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1699168313) {
                     return;
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 2127494152) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1998757081 ^ var12)) {
               int var10000 = 1627142313 ^ var12;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1699168313 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (539087095 ^ var12)) {
                  var10000 = 706794399 ^ var12;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1704272298 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1033107921 ^ var12)) {
                     var10000 = 659344303 ^ var12;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 391020739 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (27700351 ^ var12)) {
                        var10000 = 1648510325 ^ var12;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1346873989) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1536110837
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -281608472
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 219514580
         );

         throw new RuntimeException("double");
      }
   }

   private void m435() {
      int var45;
      label221: {
         label247: {
            label231: {
               var45 = 491749975;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -360967496) {
                  var45 = 2098773640;
                  this.f612.clear();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -389680061) {
                     var45 = 1731230746;
                     Iterator var3 = mc.theWorld.getLoadedEntityList().iterator();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 964944083) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 964944083) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 414955641);

                        throw new IOException("double");
                     }

                     var45 = 626530057;

                     while (true) {
                        if (var3.hasNext() == (626530057 ^ var45)) {
                           label199:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                                 case 140151289:
                                    var45 ^= 919663086;
                                    break label199;
                                 case 194142573:
                                 default:
                                    break label231;
                                 case 432060684:
                                    break;
                                 case 818051820:
                                    break label199;
                              }
                           }

                           List var31 = this.f612;
                           EntityPlayerSP var35 = mc.thePlayer;
                           Comparator var37 = Comparator.comparingDouble(var35::getDistanceToEntity);
                           var31.sort(var37);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1673054408) {
                              int var63 = 419871681 ^ var45;
                              return;
                           }
                           break;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 717273161) {
                           break;
                        }

                        var45 = 2115783824 ^ var45;
                        Entity var4 = (Entity)var3.next();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -635249462) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -635249462) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (1902872137 ^ var45));

                           int var57 = 1127534020 ^ var45;
                           throw new IllegalAccessException("double");
                        }

                        var45 = 1342241120 ^ var45;
                        if (var4 instanceof EntityLivingBase != (189047545 ^ var45)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1512380360) {
                              break label221;
                           }

                           var45 = 739039595 ^ var45;
                           EntityLivingBase var5 = (EntityLivingBase)var4;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 977525905) {
                              break label247;
                           }

                           var45 = 170322369 ^ var45;
                           if (this.m436(var4) != (762221139 ^ var45)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1802801817) {
                                 break label221;
                              }

                              var45 = 170714798 ^ var45;
                              EntityPlayerSP var23 = mc.thePlayer;
                              if (var23 != var5) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 974366697) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 974366697) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (1109509467 ^ var45));

                                    int var49 = 48171953 ^ var45;
                                    throw new IllegalAccessException("double");
                                 }

                                 var45 = 218168327 ^ var45;
                                 if (C293.isFriend(var5.getName()) == (709003514 ^ var45)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1377060817) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1377060817) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (370197004 ^ var45));

                                       int var10000 = 2050708517 ^ var45;
                                       throw new IllegalAccessException("double");
                                    }

                                    var45 = 1649335669 ^ var45;
                                    List var28 = this.f612;
                                    var28.add(var5);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1080208506) {
                                       break label247;
                                    }

                                    var45 ^= 1634446165;
                                 } else {
                                    var45 = 52786720 ^ var45;
                                 }
                              } else {
                                 var45 = m444(var45, 237341223);
                              }
                           } else {
                              var45 = 67726473 ^ var45;
                           }
                        } else {
                           var45 = m444(var45, 572742691);
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1262483153) {
                           break label231;
                        }

                        label189:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45)) {
                              case 3757217:
                                 var45 ^= 583684553;
                                 break label189;
                              case 494423750:
                                 break;
                              case 1103370305:
                                 break label189;
                              case 1826320936:
                              default:
                                 break label247;
                           }
                        }

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var45) != 111184025) {
                              throw null;
                           }

                           throw new RuntimeException();
                        } catch (RuntimeException var42) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var45)) {
                              case 1567455384:
                                 var45 = 2055862727 ^ var45;
                                 break;
                              case 1964777898:
                                 var45 = 1065865953 ^ var45;
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1994213725) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != -1994213725) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (2076436773 ^ var45));

                              int var56 = 1421194808 ^ var45;
                              throw new RuntimeException("double");
                           }

                           var45 = 1417429469 ^ var45;
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 717273161) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1046491059 ^ var45)) {
                     int var59 = 363107201 ^ var45;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -389680061 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1314944728 ^ var45)) {
                        var59 = 1277524582 ^ var45;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -360967496 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1606911620 ^ var45)) {
                           var59 = 319169413 ^ var45;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == -1673054408 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (2112547676 ^ var45)) {
                              var59 = 1648430688 ^ var45;
                              throw new RuntimeException();
                           }
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1262483153) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != (1287411612 ^ var45));

            int var58 = 264817061 ^ var45;
            throw new IllegalAccessException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 977525905) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (450755657 ^ var45)) {
               int var54 = 939313097 ^ var45;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1080208506 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1722600373 ^ var45)) {
                  var54 = 1847716545 ^ var45;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) != 1512380360) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (439470310 ^ var45)) {
            int var50 = 175354730 ^ var45;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1802801817 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (1916958876 ^ var45)) {
               var50 = 509017354 ^ var45;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1567455384 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (524592139 ^ var45)) {
                  var50 = 745494728 ^ var45;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == 1416816944 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var45) == (261126449 ^ var45)) {
                     var50 = 129279352 ^ var45;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }
   }

   private boolean m436(Entity var1) {
      int var49 = 1354275955;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -2050694246) {
         label274: {
            label273: {
               label308: {
                  label271: {
                     label314: {
                        var49 = 1596570939;
                        if (var1 instanceof EntityPlayer) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -112334374) {
                              break label274;
                           }

                           var49 = 2113221024;
                           C214 var6 = this.f613;
                           String var3 = wagcoyakhp(m438(), var49);
                           if (var6.getSetting(var3).isEnabled()) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -274100989) {
                                 break label314;
                              }

                              var49 = 1949348255;
                              if (!var1.isInvisible()) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1585083141) {
                                    return true;
                                 }
                                 break label274;
                              }

                              label265:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49)) {
                                    case 18754580:
                                       var49 = 269363230;
                                    case 163654752:
                                       break label265;
                                    case 1084541157:
                                       break;
                                    case 1109700709:
                                    default:
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -1866705181) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1616274864);

                                       throw new IllegalAccessException("double");
                                 }
                              }
                           } else {
                              var49 = m444(var49, 1845172670);
                           }
                        } else {
                           var49 = m444(var49, 1327994149);
                        }

                        if (var1 instanceof EntityPlayer != (269363230 ^ var49)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -2140061456) {
                              break label273;
                           }

                           var49 ^= 332541549;
                           C214 var15 = this.f613;
                           String var43 = wagcoyakhp(m442(), var49);
                           if (var15.getSetting(var43).isEnabled() != (64751219 ^ var49)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 518009752) {
                                 break label271;
                              }

                              var49 ^= 1920660300;
                              if (var1.isInvisible() != (1906767167 ^ var49)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1925731845) {
                                    var49 = 1572707998 ^ var49;
                                    return (boolean)((byte)(739994528 ^ var49));
                                 }
                                 break label273;
                              }

                              label254:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49)) {
                                    case 204671628:
                                       var49 ^= 1256345164;
                                    case 532904196:
                                       break label254;
                                    case 645571567:
                                    default:
                                       break label273;
                                    case 2071018570:
                                 }
                              }
                           } else {
                              var49 ^= 949533952;
                           }
                        } else {
                           var49 ^= 726307693;
                        }

                        label246: {
                           label292: {
                              if (var1 instanceof EntityAnimal != (994360179 ^ var49)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -635053159) {
                                    break label246;
                                 }

                                 var49 ^= 481100973;
                                 C214 var24 = this.f613;
                                 String var44 = wagcoyakhp(m440(), var49);
                                 if (var24.getSetting(var44).isEnabled() != (669630430 ^ var49)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1062076145) {
                                       var49 = 1499808208 ^ var49;
                                       return (boolean)((byte)(2123169295 ^ var49));
                                    }
                                    break label292;
                                 }

                                 label236:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49)) {
                                       case 150888780:
                                       default:
                                          break label308;
                                       case 223659095:
                                          var49 ^= 839987929;
                                       case 1466416849:
                                          break label236;
                                       case 1486272985:
                                    }
                                 }
                              } else {
                                 label243:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49)) {
                                       case 47517802:
                                          var49 ^= 784086644;
                                          break label243;
                                       case 685228922:
                                       default:
                                          break label292;
                                       case 975975389:
                                          break label243;
                                       case 2100233312:
                                    }
                                 }
                              }

                              if (var1 instanceof EntityMob == (368610567 ^ var49)) {
                                 var49 ^= 1113098766;
                              } else {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -1346082760) {
                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -1346082760) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (20415572 ^ var49)) {
                                          int var61 = 2085541818 ^ var49;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1409351087
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1271064084 ^ var49)) {
                                             var61 = 190412983 ^ var49;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }

                                 var49 ^= 305971992;
                                 C214 var31 = this.f613;
                                 String var45 = wagcoyakhp(m439(), var49);
                                 if (var31.getSetting(var45).isEnabled() != (130305567 ^ var49)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1042444536) {
                                       var49 = 851160661 ^ var49;
                                       return (boolean)((byte)(897572939 ^ var49));
                                    }
                                    break label308;
                                 }

                                 label224:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49)) {
                                       case 122162937:
                                          var49 ^= 1348749590;
                                          break label224;
                                       case 1619944992:
                                       default:
                                          break label271;
                                       case 1851433011:
                                          break;
                                       case 2095383564:
                                          break label224;
                                    }
                                 }
                              }

                              if (var1.isInvisible() == (1470105353 ^ var49)) {
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var49)) {
                                       case 163994113:
                                          var49 ^= 632786389;
                                          return (boolean)((byte)(1914145500 ^ var49));
                                       case 296932514:
                                          break;
                                       case 1092401252:
                                          return (boolean)((byte)(1914145500 ^ var49));
                                       case 1989020600:
                                       default:
                                          break label246;
                                    }
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -1124059062) {
                                 break label314;
                              }

                              var49 ^= 176249475;
                              C214 var38 = this.f613;
                              String var46 = wagcoyakhp(m441(), var49);
                              if (var38.getSetting(var46).isEnabled() == (1562467722 ^ var49)) {
                                 var49 ^= 792123222;
                                 return (boolean)((byte)(1914145500 ^ var49));
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -385160110) {
                                 var49 = 964079256 ^ var49;
                                 return (boolean)((byte)(1683485459 ^ var49));
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -385160110) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (463713149 ^ var49)) {
                                 int var63 = 1566728304 ^ var49;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1062076145 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1439781259 ^ var49)
                                    )
                                  {
                                    var63 = 1047677187 ^ var49;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -635053159) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != (324703111 ^ var49));

                        int var69 = 368003937 ^ var49;
                        throw new RuntimeException("double");
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -194514829) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1111336290 ^ var49)) {
                           int var65 = 1007246058 ^ var49;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -1124059062 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1301972672 ^ var49)) {
                              var65 = 1257156848 ^ var49;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -274100989 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1142389350 ^ var49)) {
                                 var65 = 1024968511 ^ var49;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1624988937 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1298874586 ^ var49)
                                    )
                                  {
                                    var65 = 595728750 ^ var49;
                                    throw new IllegalAccessException();
                                 }
                              }
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 518009752) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != (335288581 ^ var49));

                  int var58 = 2125330149 ^ var49;
                  throw new IllegalAccessException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 582981779) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (932469530 ^ var49)) {
                     int var59 = 1707298439 ^ var49;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == 1042444536 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (785232312 ^ var49)) {
                        var59 = 1707642916 ^ var49;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -1925731845) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1309281279 ^ var49)) {
                  int var56 = 66128415 ^ var49;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -2140061456 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1349027801 ^ var49)) {
                     var56 = 1893339498 ^ var49;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -1585083141) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (1859534244 ^ var49)) {
               int var10000 = 733896262 ^ var49;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == -112334374 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) == (2026792538 ^ var49)) {
                  var10000 = 313517994 ^ var49;
                  throw new RuntimeException("double");
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -483468639) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 1281711015
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != -2050694246
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var49) != 543984049
         );

         throw new IllegalAccessException("double");
      }
   }

   static {
      f621[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
      f621[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
      f621[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
      f621[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
      f621[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
      f621[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
      f621[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
      f621[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
      f621[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
      f621[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
      f621[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
      f621[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
      f621[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
      f621[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
      f621[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
      f621[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
      f621[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
      int var3 = new Random(6583032862762571662L).nextInt();
      f618 = -1839079948 ^ var3;
   }

   public static String wagcoyakhp(byte[] var0, int var1) {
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
      String var29 = f620;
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

   private static byte[] m438() {
      return new byte[]{0, 0, 0, 7, 0, 0, 0, 0};
   }

   private static byte[] m439() {
      return new byte[]{0, 0, 0, 4, 0, 0, 0, 7};
   }

   private static byte[] m440() {
      return new byte[]{0, 0, 0, 7, 0, 0, 0, 11};
   }

   private static byte[] m441() {
      return new byte[]{0, 0, 0, 10, 0, 0, 0, 18};
   }

   private static byte[] m442() {
      return new byte[]{0, 0, 0, 10, 0, 0, 0, 28};
   }

   private static byte[] m443() {
      return new byte[]{
         50,
         97,
         49,
         95,
         50,
         83,
         49,
         73,
         50,
         81,
         50,
         67,
         49,
         64,
         49,
         126,
         48,
         92,
         48,
         87,
         53,
         69,
         54,
         119,
         57,
         88,
         51,
         89,
         52,
         94,
         48,
         87,
         54,
         85,
         54,
         64,
         49,
         124,
         54,
         92,
         52,
         64,
         55,
         94,
         50,
         65,
         49,
         92,
         54,
         80,
         52,
         90,
         55,
         82,
         50,
         65,
         54,
         125,
         55,
         91,
         49,
         68,
         49,
         80,
         54,
         71,
         55,
         92,
         49,
         80,
         49,
         85,
         54,
         81,
         55,
         70
      };
   }

   private static int m444(int var0, int var1) {
      return var1 ^ var0;
   }
}
