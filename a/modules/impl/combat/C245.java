package a.modules.impl.combat;

import java.awt.Color;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockLiquid;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.potion.Potion;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C245 extends C72 {
   private static final C214 f1419;
   public static final C60 radius;
   private static final C60 f1420;
   public static final C295 space;
   public static final C295 auto3rdPerson;
   private final C295 f1421;
   private final C96 f1422;
   private static int f1423;
   private static int f1424;
   private final C324 f1425;
   private boolean f1426;
   private static int f1427;
   private transient int f1428;
   private static byte[] f1429 = m1195();
   private static String[] f1430 = new String[17];

   public C245() {
      int var48 = 1325197523;
      C16 var3 = C16.COMBAT;
      super("TargetStrafe", var3, "strafe around targets");
      m1210(var48, 1654645985);
      var48 = 744688690;
      this.f1428 = 2055294427 ^ f1427;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var48)) {
            case 100649923:
               var48 = 1696293633;
            case 1658407070:
               var48 = 1573810191 ^ var48;
               C295 var13 = new C295("Render", true);
               this.f1421 = var13;
               var48 = 1009465613 ^ var48;
               Color var31 = new Color(-16711712);
               C96 var14 = new C96("Color", var31);
               this.f1422 = var14;
               var48 = 398761028 ^ var48;
               double var34 = radius.getValue();
               C155 var45 = C155.FORWARDS;
               C324 var15 = new C324(250, var34, var45);
               this.f1425 = var15;
               var48 = 712609952 ^ var48;
               C41[] var17 = new C41[7];
               C214 var36 = f1419;
               var17[0] = var36;
               C60 var37 = radius;
               var17[1] = var37;
               C60 var38 = f1420;
               var17[2] = var38;
               C295 var39 = space;
               var17[3] = var39;
               C295 var40 = auto3rdPerson;
               var17[4] = var40;
               C295 var42 = this.f1421;
               var17[5] = var42;
               C96 var44 = this.f1422;
               var17[6] = var44;
               this.addSettings(var17);
               var48 = 1779073094 ^ var48;
               C96 var12 = this.f1422;
               C295 var19 = this.f1421;
               Predicate var20 = C381.BOOLEAN_CONDITION;
               var12.addParent(var19, var20);
               int var10000 = 1331972337 ^ var48;
               return;
            case 448413726:
            default:
               throw new IllegalAccessException();
            case 2118301432:
         }
      }
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var96;
      label756: {
         label755: {
            label754: {
               label821: {
                  label752: {
                     label751: {
                        label824: {
                           label748: {
                              label747: {
                                 label746: {
                                    label745: {
                                       label744: {
                                          label743: {
                                             label777: {
                                                var96 = 296373318;
                                                label690:
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -1923980752) {
                                                   var96 = 1878593745;
                                                   if (canStrafe()) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 2143848075) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 2143848075) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 82333473);

                                                         throw new IllegalAccessException("double");
                                                      }

                                                      var96 = 1760284900;
                                                      if (auto3rdPerson.isEnabled()) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 1197377315) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 1197377315) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 577585141);

                                                            throw new RuntimeException("double");
                                                         }

                                                         var96 = 64481600;
                                                         if (mc.gameSettings.thirdPersonView == 0) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 515852800) {
                                                               break label755;
                                                            }

                                                            var96 = 1125392905;
                                                            GameSettings var22 = mc.gameSettings;
                                                            byte var73 = 1;
                                                            var22.thirdPersonView = var73;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 413208650) {
                                                               break label755;
                                                            }

                                                            var96 = 7587966;
                                                            boolean var74 = true;
                                                            this.f1426 = var74;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 60703728) {
                                                               break label746;
                                                            }

                                                            var96 = 1508248723;
                                                         } else {
                                                            label733:
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var96)) {
                                                                  case 60451195:
                                                                     var96 = 1508248723;
                                                                     break label733;
                                                                  case 122126765:
                                                                  default:
                                                                     break label821;
                                                                  case 727213635:
                                                                     break label733;
                                                                  case 2145331387:
                                                               }
                                                            }
                                                         }
                                                      } else {
                                                         var96 = m1210(var96, 822991991);
                                                      }

                                                      byte var4 = (byte)(1508248723 ^ var96);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -818912102) {
                                                         break label746;
                                                      }

                                                      var96 = 777077632 ^ var96;
                                                      byte var5 = (byte)(2008502034 ^ var96);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1111852901) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1111852901) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != (142983550 ^ var96));

                                                         int var164 = 1269909357 ^ var96;
                                                         throw new IllegalAccessException("double");
                                                      }

                                                      var96 = 476344156 ^ var96;
                                                      if (mc.thePlayer.isCollidedHorizontally != (1808998479 ^ var96)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 1587085947) {
                                                            break label756;
                                                         }

                                                         var96 = 1434615429 ^ var96;
                                                         f1423 = -f1423;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -225773999) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -225773999) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != (219812970 ^ var96));

                                                            int var162 = 276943687 ^ var96;
                                                            throw new IOException("double");
                                                         }

                                                         var96 = 575463356 ^ var96;
                                                         var4 = (byte)(471695735 ^ var96);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -521401424) {
                                                            break label777;
                                                         }

                                                         var96 = 691806980 ^ var96;
                                                         int var32 = f1423;
                                                         byte var75 = (byte)(891396723 ^ var96);
                                                         byte var71;
                                                         if (var32 == var75) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1458760815) {
                                                               break label824;
                                                            }

                                                            var96 = 1492638320 ^ var96;
                                                            var71 = (byte)(1842771971 ^ var96);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 1857273875) {
                                                               break label743;
                                                            }

                                                            var96 = m1210(var96, 879216758);

                                                            try {
                                                               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var96) != 231218257) {
                                                                  throw null;
                                                               }

                                                               throw new RuntimeException();
                                                            } catch (RuntimeException var90) {
                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var96)) {
                                                                  case -846363742:
                                                                     var96 = m1210(var96, 484130718);
                                                                     break;
                                                                  case 1877486675:
                                                                     var96 = 681020000 ^ var96;
                                                                     break;
                                                                  default:
                                                                     throw new IllegalAccessException("Error in hash");
                                                               }
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 726957906) {
                                                               break label824;
                                                            }

                                                            label697:
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var96)) {
                                                                  case 108934079:
                                                                     var96 ^= 1408075321;
                                                                     break label697;
                                                                  case 732478748:
                                                                     break;
                                                                  case 861288184:
                                                                     break label697;
                                                                  case 946687207:
                                                                  default:
                                                                     break label756;
                                                               }
                                                            }
                                                         } else {
                                                            var96 ^= 1266989412;
                                                            var71 = (byte)(2124749590 ^ var96);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -181872461) {
                                                               break label746;
                                                            }

                                                            var96 ^= 1747063493;
                                                         }

                                                         var5 = var71;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1271378280) {
                                                            break label745;
                                                         }

                                                         var96 = m1210(var96, 1300927667);

                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var96) != 6962151) {
                                                               throw null;
                                                            }

                                                            throw new IOException();
                                                         } catch (IOException var89) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var96)) {
                                                               case -1401343792:
                                                                  var96 = 1304108033 ^ var96;
                                                                  break;
                                                               case -663950590:
                                                                  var96 = 54110075 ^ var96;
                                                                  break;
                                                               default:
                                                                  throw new RuntimeException("Error in hash");
                                                            }
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1046359846) {
                                                            break label824;
                                                         }

                                                         var96 = 1934656605 ^ var96;
                                                      } else {
                                                         label723:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var96)) {
                                                               case 2869484:
                                                                  break;
                                                               case 15295818:
                                                                  var96 ^= 1572734564;
                                                                  break label723;
                                                               case 1178528988:
                                                               default:
                                                                  break label747;
                                                               case 1655827284:
                                                                  break label723;
                                                            }
                                                         }

                                                         C214 var37 = f1419;
                                                         String var81 = nyepjmxgzo(m1207(), var96);
                                                         if (var37.getSetting(var81).isEnabled() != (913122859 ^ var96)) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1284951719) {
                                                               break label755;
                                                            }

                                                            var96 ^= 1878967122;
                                                            if (mc.gameSettings.keyBindLeft.isPressed() != (1502864761 ^ var96)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -861983798) {
                                                                  break label747;
                                                               }

                                                               var96 = 1114690839 ^ var96;
                                                               f1423 = (byte)(467873903 ^ var96);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -551976080) {
                                                                  break label754;
                                                               }

                                                               var96 = 59047594 ^ var96;
                                                               var4 = (byte)(409456325 ^ var96);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1019316704) {
                                                                  break label690;
                                                               }

                                                               var96 = 1758110300 ^ var96;
                                                            } else {
                                                               label711:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var96)) {
                                                                     case 227464457:
                                                                        var96 ^= 691964385;
                                                                        break label711;
                                                                     case 274482272:
                                                                        break;
                                                                     case 433670849:
                                                                     default:
                                                                        break label752;
                                                                     case 1120118881:
                                                                        break label711;
                                                                  }
                                                               }
                                                            }

                                                            if (mc.gameSettings.keyBindRight.isPressed() != (1890413720 ^ var96)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -2056559421) {
                                                                  break label755;
                                                               }

                                                               var96 = 10634187 ^ var96;
                                                               f1423 = (byte)(-1880043348 ^ var96);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -2139522405) {
                                                                  break label777;
                                                               }

                                                               var96 = 1467259097 ^ var96;
                                                               var4 = (byte)(662419339 ^ var96);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 1004387409) {
                                                                  break label744;
                                                               }

                                                               var96 = 756108726 ^ var96;
                                                               var5 = (byte)(174783036 ^ var96);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 1398264288) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 1398264288) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != (1337465959 ^ var96));

                                                                  int var114 = 1226885670 ^ var96;
                                                                  throw new IOException("double");
                                                               }

                                                               var96 = 322902314 ^ var96;
                                                            } else {
                                                               var96 = 1777897358 ^ var96;
                                                            }
                                                         } else {
                                                            var96 = 792249661 ^ var96;
                                                         }

                                                         C214 var53 = f1419;
                                                         String var82 = nyepjmxgzo(m1209(), var96);
                                                         if (var53.getSetting(var82).isEnabled() != (425059094 ^ var96)) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -894494544) {
                                                               break label754;
                                                            }

                                                            var96 = 1566854239 ^ var96;
                                                            if (this.m1190() != (1144106825 ^ var96)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 562920010) {
                                                                  break label777;
                                                               }

                                                               var96 = 1954303441 ^ var96;
                                                               f1423 = -f1423;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -2106649407) {
                                                                  break label751;
                                                               }

                                                               var96 = 1793935055 ^ var96;
                                                               var4 = (byte)(1520477270 ^ var96);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -721083718) {
                                                                  break label821;
                                                               }

                                                               var96 ^= 123427240;
                                                               var5 = (byte)(1576795647 ^ var96);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -270536710) {
                                                                  break label747;
                                                               }

                                                               var96 = 290975659 ^ var96;
                                                            } else {
                                                               var96 = m1210(var96, 144555293);
                                                            }
                                                         } else {
                                                            var96 = m1210(var96, 1442443586);
                                                         }

                                                         C214 var62 = f1419;
                                                         String var83 = nyepjmxgzo(m1208(), var96);
                                                         if (var62.getSetting(var83).isEnabled() != (1286345300 ^ var96)) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 1700827810) {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 1700827810) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != (1269279511 ^ var96));

                                                               int var135 = 768069410 ^ var96;
                                                               throw new IOException("double");
                                                            }

                                                            var96 = 478837763 ^ var96;
                                                            if (this.m1191() != (1344695895 ^ var96)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -2127334726) {
                                                                  break label821;
                                                               }

                                                               var96 ^= 1771460032;
                                                               f1423 = -f1423;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -847127367) {
                                                                  break label747;
                                                               }

                                                               var96 = 1328592820 ^ var96;
                                                               var4 = (byte)(1988135970 ^ var96);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1274781413) {
                                                                  break label690;
                                                               }

                                                               var96 = 1130159979 ^ var96;
                                                               var5 = (byte)(903631688 ^ var96);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1360881087) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1360881087) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != (1606811395 ^ var96));

                                                                  int var125 = 460711704 ^ var96;
                                                                  throw new IOException("double");
                                                               }

                                                               var96 = 515435790 ^ var96;
                                                            } else {
                                                               var96 = 2067976209 ^ var96;
                                                            }
                                                         } else {
                                                            var96 = m1210(var96, 1741204498);
                                                         }
                                                      }

                                                      if (var4 != (728022598 ^ var96)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 1529213489) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 1529213489) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != (1619604746 ^ var96));

                                                            int var149 = 476010076 ^ var96;
                                                            throw new RuntimeException("double");
                                                         }

                                                         var96 = 854957918 ^ var96;
                                                         int var34 = f1424;
                                                         byte var77;
                                                         if (var5 != (428941592 ^ var96)) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -863434560) {
                                                               while (true) {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -863434560) {
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (171599763 ^ var96)) {
                                                                     int var138 = 1148411542 ^ var96;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -1401343792
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1643321591 ^ var96)) {
                                                                        var138 = 671434957 ^ var96;
                                                                        throw new IllegalAccessException("double");
                                                                     }
                                                                  }
                                                               }
                                                            }

                                                            var96 = 2098244748 ^ var96;
                                                            var77 = (byte)(1686211989 ^ var96);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 604794019) {
                                                               break label745;
                                                            }

                                                            var96 = m1210(var96, 823626966);

                                                            try {
                                                               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var96) != 97712121) {
                                                                  throw null;
                                                               }

                                                               throw new IllegalAccessException();
                                                            } catch (IllegalAccessException var88) {
                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var96)) {
                                                                  case -1937876141:
                                                                     var96 = 1202999346 ^ var96;
                                                                     break;
                                                                  case -1397749230:
                                                                     var96 = m1210(var96, 1672321562);
                                                                     break;
                                                                  default:
                                                                     throw new IllegalAccessException("Error in hash");
                                                               }
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1310926143) {
                                                               break label748;
                                                            }

                                                            label641:
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var96)) {
                                                                  case 152259265:
                                                                     var96 ^= 1874407043;
                                                                     break label641;
                                                                  case 574365557:
                                                                  default:
                                                                     break label745;
                                                                  case 754936125:
                                                                     break label641;
                                                                  case 1693107985:
                                                               }
                                                            }
                                                         } else {
                                                            var96 = 2044877243 ^ var96;
                                                            var77 = (byte)(-1618180260 ^ var96);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 60540187) {
                                                               break label751;
                                                            }

                                                            var96 = 972148088 ^ var96;
                                                         }

                                                         int var35 = var34 + var77;
                                                         int var80 = f1420.getValue().intValue();
                                                         f1424 = var35 % var80;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -870994214) {
                                                            break label752;
                                                         }

                                                         var96 ^= 213179208;
                                                      } else {
                                                         var96 = 2119356629 ^ var96;
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1447856998) {
                                                         break label748;
                                                      }

                                                      label608:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var96)) {
                                                            case 85533450:
                                                               var96 ^= 1510732044;
                                                            case 1009804753:
                                                               break label608;
                                                            case 1034366761:
                                                            default:
                                                               break label824;
                                                            case 1493679188:
                                                         }
                                                      }

                                                      try {
                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var96) != 226978425) {
                                                            throw null;
                                                         }

                                                         throw new RuntimeException();
                                                      } catch (RuntimeException var87) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var96)) {
                                                            case 1041461210:
                                                               var96 ^= 670050001;
                                                               break;
                                                            case 2045574392:
                                                               var96 ^= 1863308469;
                                                               break;
                                                            default:
                                                               throw new RuntimeException("Error in hash");
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 26368339) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 26368339) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != (1862657892 ^ var96));

                                                            int var141 = 802460496 ^ var96;
                                                            throw new IOException("double");
                                                         }
                                                      }

                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var96)) {
                                                            case 174133651:
                                                               int var140 = 1750191759 ^ var96;
                                                               return;
                                                            case 1011517092:
                                                            default:
                                                               break label748;
                                                            case 1373166271:
                                                               break;
                                                            case 1387025862:
                                                               return;
                                                         }
                                                      }
                                                   }

                                                   var96 = m1210(var96, 1097374737);
                                                   if (auto3rdPerson.isEnabled() == (781290688 ^ var96)) {
                                                      m1210(var96, 653396325);
                                                      return;
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == 1955358209) {
                                                      var96 = 1941223860 ^ var96;
                                                      if (mc.gameSettings.thirdPersonView != (1562719604 ^ var96)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -383145054) {
                                                            var96 = 1760510017 ^ var96;
                                                            if (this.f1426 == (902460725 ^ var96)) {
                                                               int var113 = 1034547344 ^ var96;
                                                               return;
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1370248791) {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1370248791) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != (1254957896 ^ var96));

                                                               int var112 = 361238503 ^ var96;
                                                               throw new IllegalAccessException("double");
                                                            }

                                                            var96 = 223664673 ^ var96;
                                                            GameSettings var14 = mc.gameSettings;
                                                            byte var3 = (byte)(949923604 ^ var96);
                                                            var14.thirdPersonView = var3;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -990545759) {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -990545759) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != (1537988142 ^ var96));

                                                               int var111 = 619712024 ^ var96;
                                                               throw new RuntimeException("double");
                                                            }

                                                            var96 = 1025527175 ^ var96;
                                                            byte var72 = (byte)(96395923 ^ var96);
                                                            this.f1426 = (boolean)var72;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == 771167384) {
                                                               int var110 = 232613686 ^ var96;
                                                               return;
                                                            }
                                                            break label745;
                                                         }
                                                         break label744;
                                                      }

                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var96)) {
                                                            case 74992309:
                                                               int var10000 = 1430696145 ^ var96;
                                                               return;
                                                            case 810697994:
                                                               return;
                                                            case 1361644668:
                                                            default:
                                                               break label743;
                                                            case 1758087422:
                                                         }
                                                      }
                                                   }
                                                   break label777;
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1274781413) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1956170017 ^ var96)) {
                                                      int var126 = 73855382 ^ var96;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -1019316704
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1818984793 ^ var96)) {
                                                         var126 = 1956572846 ^ var96;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -1923980752
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1348660320 ^ var96)) {
                                                            var126 = 777829868 ^ var96;
                                                            throw new RuntimeException("double");
                                                         }
                                                      }
                                                   }
                                                }
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -521401424) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (602394933 ^ var96)) {
                                                   int var158 = 1347320635 ^ var96;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -2139522405
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (224964254 ^ var96)) {
                                                      var158 = 858593955 ^ var96;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == 562920010
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (238303842 ^ var96)) {
                                                         var158 = 1387726295 ^ var96;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == 1955358209
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (2024362975 ^ var96)) {
                                                            var158 = 175681568 ^ var96;
                                                            throw new IllegalAccessException("double");
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 1877486675) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (623447859 ^ var96)) {
                                                int var136 = 993216444 ^ var96;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == 1857273875
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (921138035 ^ var96)) {
                                                   var136 = 1841850345 ^ var96;
                                                   throw new IOException("double");
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -383145054) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1940763214 ^ var96)) {
                                             int var115 = 1446572310 ^ var96;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == 1004387409
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (891548811 ^ var96)) {
                                                var115 = 1915980713 ^ var96;
                                                throw new IOException("double");
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -846363742) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (503979274 ^ var96)) {
                                          int var153 = 902114153 ^ var96;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -663950590
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1589604291 ^ var96)) {
                                             var153 = 749193269 ^ var96;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == 771167384
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1783108292 ^ var96)) {
                                                var153 = 393426234 ^ var96;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -1271378280
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1129447221 ^ var96)) {
                                                   var153 = 1975505639 ^ var96;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == 604794019
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1188177151 ^ var96)) {
                                                      var153 = 85727013 ^ var96;
                                                      throw new RuntimeException("double");
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -818912102) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1368656204 ^ var96)) {
                                       int var165 = 1441251730 ^ var96;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -181872461
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (2075221115 ^ var96)) {
                                          var165 = 251300409 ^ var96;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == 60703728
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1674864501 ^ var96)) {
                                             var165 = 1106954849 ^ var96;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -847127367) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (911705951 ^ var96)) {
                                    int var129 = 940674972 ^ var96;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -270536710
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1034528860 ^ var96)) {
                                       var129 = 330029673 ^ var96;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -861983798
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1142867165 ^ var96)) {
                                          var129 = 87194920 ^ var96;
                                          throw new IOException("double");
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1397749230) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (432922496 ^ var96)) {
                                 int var142 = 809615350 ^ var96;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -1310926143 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (904628605 ^ var96)
                                    )
                                  {
                                    var142 = 1581517631 ^ var96;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -1447856998
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1491085659 ^ var96)) {
                                       var142 = 46871218 ^ var96;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1046359846) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (803978089 ^ var96)) {
                              int var150 = 2052118161 ^ var96;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -1458760815 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (517548525 ^ var96)) {
                                 var150 = 2072653983 ^ var96;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == 726957906 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (338837296 ^ var96)) {
                                    var150 = 1434456784 ^ var96;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -1937876141) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1228886181 ^ var96)) {
                           int var146 = 184135336 ^ var96;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == 60540187 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1309687465 ^ var96)) {
                              var146 = 598269667 ^ var96;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -2106649407 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1525844753 ^ var96)) {
                                 var146 = 1659279104 ^ var96;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -870994214) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != (1239646319 ^ var96));

                  int var145 = 1911664376 ^ var96;
                  throw new IllegalAccessException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 2045574392) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (203702921 ^ var96)) {
                     int var132 = 537830503 ^ var96;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -721083718 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1771256984 ^ var96)) {
                        var132 = 1347316356 ^ var96;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -2127334726 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (2129041010 ^ var96)) {
                           var132 = 1854023499 ^ var96;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != -894494544) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (2053539133 ^ var96)) {
                  int var121 = 1982263373 ^ var96;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == 1041461210 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (313144550 ^ var96)) {
                     var121 = 2115168958 ^ var96;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -551976080 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (863736292 ^ var96)) {
                        var121 = 730343936 ^ var96;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == 1125920040 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (2052337891 ^ var96)) {
                           var121 = 1832396477 ^ var96;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 515852800) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (304493156 ^ var96)) {
               int var117 = 1595197715 ^ var96;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -2056559421 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (697104779 ^ var96)) {
                  var117 = 1729487175 ^ var96;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == 413208650 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (451243862 ^ var96)) {
                     var117 = 1129313278 ^ var96;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == -1284951719 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) == (1159623217 ^ var96)) {
                        var117 = 1240171324 ^ var96;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != 1587085947) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var96) != (1451488215 ^ var96));

      int var163 = 1196115204 ^ var96;
      throw new RuntimeException("double");
   }

   @Override
   public void onRender3DEvent(C363 var1) {
      int var44;
      label210: {
         label209: {
            label208: {
               var44 = 621191616;
               label207:
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 674565633) {
                  var44 = 1543677446;
                  if (!this.f1421.isEnabled()) {
                     m1210(var44, 2913738);
                     return;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -535482318) {
                     break label208;
                  }

                  var44 = 1904274698;
                  double var10 = this.f1425.getEndPoint();
                  double var33 = radius.getValue();
                  if (var10 != var33) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1945671597) {
                        break label210;
                     }

                     var44 = 1246856030;
                     C324 var14 = this.f1425;
                     double var26 = radius.getValue();
                     var14.setEndPoint(var26);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1384913650) {
                        break label207;
                     }

                     var44 = 1710526632;
                  } else {
                     label203:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                           case 199867075:
                              var44 = 1710526632;
                              break label203;
                           case 748345390:
                           default:
                              break label209;
                           case 889950669:
                              break label203;
                           case 1431798960:
                        }
                     }
                  }

                  byte var5 = canStrafe();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 799311171) {
                     break label208;
                  }

                  var44 = 123774827 ^ var44;
                  C324 var17 = this.f1425;
                  C155 var29;
                  if (var5 != (1653880771 ^ var44)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 346144283) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 346144283) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (1202096508 ^ var44));

                        int var48 = 1857066900 ^ var44;
                        throw new IllegalAccessException("double");
                     }

                     var44 = 1080892925 ^ var44;
                     var29 = C155.FORWARDS;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 399069681) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 399069681) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (33527257 ^ var44));

                        int var47 = 1654747502 ^ var44;
                        throw new IOException("double");
                     }

                     label188:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                           case 32195562:
                              break label188;
                           case 63103777:
                              var44 ^= 1040044025;
                              break label188;
                           case 1417489329:
                           default:
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -512319902) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (1310986128 ^ var44));

                              int var10000 = 912419437 ^ var44;
                              throw new RuntimeException("double");
                           case 2014438813:
                        }
                     }

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44) != 202990133) {
                           throw null;
                        }

                        throw new IllegalAccessException();
                     } catch (IllegalAccessException var43) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var44)) {
                           case -131649992:
                              var44 = 1346490196 ^ var44;
                              break;
                           case 1174901305:
                              var44 = 1736825044 ^ var44;
                              break;
                           default:
                              throw new IOException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 2049528986) {
                        break label207;
                     }

                     var44 = 76786893 ^ var44;
                  } else {
                     var44 = 786954062 ^ var44;
                     var29 = C155.BACKWARDS;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1671300202) {
                        break label207;
                     }

                     var44 = 128272083 ^ var44;
                  }

                  var17.setDirection(var29);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1588867826) {
                     break label210;
                  }

                  var44 ^= 1495362790;
                  if (var5 == (318237368 ^ var44)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1749068352) {
                        break label209;
                     }

                     var44 = 1417218119 ^ var44;
                     if (this.f1425.isDone() != (1183769343 ^ var44)) {
                        int var49 = 446705971 ^ var44;
                        return;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 880220154) {
                        break label207;
                     }

                     var44 = 2138150052 ^ var44;
                  } else {
                     var44 ^= 721984739;
                  }

                  int var35 = -956336549 ^ var44;
                  this.m1189(5.0F, var35);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -805588263) {
                     var44 ^= 1872831661;
                     int var39 = this.f1422.getColor().getRGB();
                     this.m1189(3.0F, var39);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1292724302) {
                        int var53 = 175145274 ^ var44;
                        return;
                     }
                     break label209;
                  }
                  break label208;
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 880220154) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (80719005 ^ var44)) {
                     int var56 = 745513525 ^ var44;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 2049528986 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1862475965 ^ var44)) {
                        var56 = 1299184525 ^ var44;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 674565633 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1743452406 ^ var44)) {
                           var56 = 1708405053 ^ var44;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1671300202 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (191716825 ^ var44)) {
                              var56 = 789901325 ^ var44;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1384913650 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1562170800 ^ var44)) {
                                 var56 = 685535606 ^ var44;
                                 throw new IOException();
                              }
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 799311171) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (821403830 ^ var44)) {
                  int var61 = 1180016778 ^ var44;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -805588263 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (2106974511 ^ var44)) {
                     var61 = 260109561 ^ var44;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -535482318 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1640112707 ^ var44)) {
                        var61 = 1696090323 ^ var44;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -131649992) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1862274843 ^ var44)) {
               int var50 = 1641444180 ^ var44;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1749068352 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1561783954 ^ var44)) {
                  var50 = 1485897821 ^ var44;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1292724302 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (508660843 ^ var44)) {
                     var50 = 1269338242 ^ var44;
                     throw new IOException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1588867826) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (212422100 ^ var44)) {
            int var54 = 634447209 ^ var44;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1945671597 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1879414745 ^ var44)) {
               var54 = 1218551872 ^ var44;
               throw new RuntimeException("double");
            }
         }
      }
   }

   public static boolean strafe(C194 var0) {
      int var7 = 751602544;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1717853057) {
         double var4 = C287.getSpeed();
         return strafe(var0, var4);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1519593661) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 100776721
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1717853057
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 915475329
         );

         throw new IllegalAccessException();
      }
   }

   public static boolean strafe(C194 var0, double var1) {
      int var29;
      label165: {
         var29 = 1422400661;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1505696598) {
            var29 = 1074116860;
            if (!canStrafe()) {
               var29 = m1210(var29, 1065206790);
               return (boolean)((byte)(2138602746 ^ var29));
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 3000290) {
               break label165;
            }

            var29 = 1329964285;
            float var15 = C274.getYaw(C86.target.getPositionVector());
            double var16 = f1423;
            EntityPlayerSP var18 = mc.thePlayer;
            EntityLivingBase var9 = C86.target;
            label134:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 2049779690) {
               var29 = 847430263;
               double var20 = var18.getDistanceToEntity(var9);
               double var26 = radius.getValue();
               double var23;
               if (var20 <= var26) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1810492487) {
                     break label134;
                  }

                  var29 = 279716076;
                  var23 = 0.0;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -2057238688) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -2057238688) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1776778482);

                     throw new RuntimeException("double");
                  }

                  var29 = m1210(var29, 218026174);

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29) != 115387852) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var30) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var29)) {
                        case -493387120:
                           var29 = m1210(var29, 1114038918);
                           break;
                        case 1942578835:
                           var29 = 810368518 ^ var29;
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -241133918) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -241133918) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (1728989066 ^ var29));

                        int var36 = 86404636 ^ var29;
                        throw new IllegalAccessException("double");
                     }
                  }

                  label151:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                        case 109361742:
                           var29 ^= 1413726714;
                        case 1217861501:
                           break label151;
                        case 1570056522:
                           break;
                        case 1810810141:
                        default:
                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1064788837) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (2108266642 ^ var29)) {
                                 int var10000 = 1292900337 ^ var29;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -71047213 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (91153868 ^ var29)) {
                                    var10000 = 549416213 ^ var29;
                                    throw new IOException("double");
                                 }
                              }
                           }
                     }
                  }
               } else {
                  label144:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                        case 31287876:
                           var29 = 564812524;
                           break label144;
                        case 530563539:
                           break;
                        case 1382027867:
                        default:
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1942578835) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 921503501);

                           throw new IOException("double");
                        case 1856230334:
                           break label144;
                     }
                  }

                  var23 = 1.0;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 223532897) {
                     break label165;
                  }

                  var29 ^= 735939010;
               }

               setSpeed(var0, var1, var15, var16, var23);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1405000048) {
                  var29 = 1919336637 ^ var29;
                  return (boolean)((byte)(2014385042 ^ var29));
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 2049779690) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (89608487 ^ var29)) {
               int var37 = 1064943904 ^ var29;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1405000048 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1875448372 ^ var29)) {
                  var37 = 1604552999 ^ var29;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1810492487 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (552783077 ^ var29)) {
                     var37 = 1164562849 ^ var29;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1505696598 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (220647742 ^ var29)) {
                        var37 = 936297189 ^ var29;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -493387120 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (2012768642 ^ var29)) {
                           var37 = 1954794713 ^ var29;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 3000290) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (863848124 ^ var29)) {
            int var42 = 1692404729 ^ var29;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 223532897 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1644304139 ^ var29)) {
               var42 = 1337069645 ^ var29;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   public static boolean canStrafe() {
      int var31;
      label264: {
         label238: {
            label265: {
               var31 = 696257036;
               C342 var3 = C359.INSTANCE.getModuleCollection();
               C86 var2 = var3.getModule(C86.class);
               label217:
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1275088993) {
                  var31 = 1398261274;
                  C359 var6 = C359.INSTANCE;
                  if (!var6.isEnabled(C245.class)) {
                     var31 = m1210(var31, 34938861);
                     return (boolean)((byte)(1363335671 ^ var31));
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -1698811694) {
                     break label265;
                  }

                  var31 = 2077597030;
                  if (!var2.isEnabled()) {
                     var31 = m1210(var31, 714556561);
                     return (boolean)((byte)(1363335671 ^ var31));
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -559092941) {
                     break label265;
                  }

                  var31 = 250486876;
                  if (!C287.isMoving()) {
                     var31 = m1210(var31, 1605171627);
                     return (boolean)((byte)(1363335671 ^ var31));
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 2003895008) {
                     break label265;
                  }

                  var31 = 366851354;
                  if (space.isEnabled()) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -1360156464) {
                        break label238;
                     }

                     var31 = 2137900663;
                     if (!Keyboard.isKeyDown(57)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -76663877) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -76663877) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1503845324);

                           throw new IllegalAccessException("double");
                        }

                        var31 = 1363335671;
                        return (boolean)((byte)(1363335671 ^ var31));
                     }

                     var31 = m1210(var31, 411869992);
                  } else {
                     label233:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var31)) {
                           case 169538166:
                              break label233;
                           case 173906751:
                              var31 = 1742824799;
                              break label233;
                           case 776284019:
                           default:
                              break label238;
                           case 1444329206:
                        }
                     }
                  }

                  C359 var15 = C359.INSTANCE;
                  if (var15.isEnabled(C197.class) == (1742824799 ^ var31)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1057696507) {
                        break label265;
                     }

                     var31 = 908473377 ^ var31;
                     C359 var17 = C359.INSTANCE;
                     if (var17.isEnabled(C95.class) == (1372017022 ^ var31)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1908765710) {
                           var31 = 1665141814 ^ var31;
                           return (boolean)((byte)(847732040 ^ var31));
                        }
                        break label264;
                     }

                     label224:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var31)) {
                           case 242383907:
                              var31 ^= 1546038911;
                              break label224;
                           case 859998282:
                           default:
                              break label217;
                           case 1279521871:
                              break;
                           case 1939745245:
                              break label224;
                        }
                     }
                  } else {
                     var31 = m1210(var31, 1778424414);
                  }

                  if (C86.target != null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1863317512) {
                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1863317512) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (2020828258 ^ var31)) {
                              int var44 = 1222877415 ^ var31;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1978216518 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (2070882904 ^ var31)) {
                                 var44 = 231302856 ^ var31;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }

                     var31 = 412406419 ^ var31;
                     EntityLivingBase var28 = C86.target;
                     if (var2.isValid(var28) != (360000914 ^ var31)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -1414959984) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -1414959984) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != (1780454757 ^ var31));

                           int var43 = 1810635162 ^ var31;
                           throw new RuntimeException("double");
                        }

                        var31 = 1550292852 ^ var31;
                        byte var24 = (byte)(1225964263 ^ var31);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1217779506) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1217779506) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != (1566099101 ^ var31));

                           int var42 = 1501208338 ^ var31;
                           throw new IllegalAccessException("double");
                        }

                        var31 = m1210(var31, 743730840);

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var31) != 70868722) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var32) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var31)) {
                              case -373500429:
                                 var31 = 1062309501 ^ var31;
                                 break;
                              case 708223987:
                                 var31 = m1210(var31, 656457917);
                                 break;
                              default:
                                 throw new RuntimeException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 321955354) {
                           int var41 = 1319096854 ^ var31;
                           return (boolean)var24;
                        }
                        break label264;
                     }

                     label212:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var31)) {
                           case 51792059:
                              break label212;
                           case 160636223:
                              var31 ^= 151609832;
                              break label212;
                           case 1082236223:
                              break;
                           case 1268637548:
                           default:
                              break label265;
                        }
                     }
                  } else {
                     var31 = 295547771 ^ var31;
                  }

                  byte var53 = (byte)(477908090 ^ var31);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -471702576) {
                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -471702576) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1204647525 ^ var31)) {
                           int var47 = 677278592 ^ var31;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -373500429 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1887634855 ^ var31)) {
                              var47 = 1306745317 ^ var31;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }

                  int var46 = 277187247 ^ var31;
                  return (boolean)var53;
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 1275088993) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != (1198790283 ^ var31));

               int var10000 = 468198389 ^ var31;
               throw new RuntimeException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -559092941) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (1590488364 ^ var31)) {
                  int var49 = 77662346 ^ var31;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 1057696507 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (284293030 ^ var31)) {
                     var49 = 438721145 ^ var31;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 2003895008 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (658265901 ^ var31)) {
                        var49 = 1826473236 ^ var31;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == -1698811694 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (262910635 ^ var31)) {
                           var49 = 1622468105 ^ var31;
                           throw new IOException();
                        }
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -1360156464) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != 893862524);

         throw new RuntimeException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) != -1908765710) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (702042189 ^ var31)) {
            int var39 = 1110758433 ^ var31;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == 321955354 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var31) == (843662450 ^ var31)) {
               var39 = 1433665380 ^ var31;
               throw new RuntimeException("double");
            }
         }
      }
   }

   public static void setSpeed(C194 var0, double var1, float var3, double var4, double var6) {
      int var404;
      label709: {
         label641: {
            label710: {
               label639: {
                  label638: {
                     label637: {
                        label636: {
                           label635: {
                              label634: {
                                 label633: {
                                    label632: {
                                       label631: {
                                          label630: {
                                             label711: {
                                                var404 = 424563718;
                                                label586:
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == -898457552) {
                                                   var404 = 1076248684;
                                                   EntityLivingBase var22 = C86.target;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 20054882) {
                                                      break label711;
                                                   }

                                                   var404 = 116297681;
                                                   double var23 = radius.getValue();
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 930381448) {
                                                      break label630;
                                                   }

                                                   var404 = 1513840077;
                                                   int var25 = f1420.getValue().intValue();
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -774181270) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -774181270) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 2027686676);

                                                      throw new RuntimeException("double");
                                                   }

                                                   var404 = 1783965041;
                                                   double var196 = var25;
                                                   double var26 = (Math.PI * 2) / var196;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 1386818443) {
                                                      break label631;
                                                   }

                                                   var404 = 947706064;
                                                   double var199 = f1424;
                                                   double var58 = StrictMath.sin(var26 * var199);
                                                   double var60 = var58 * var23;
                                                   double var28 = var60 * var4;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -1008286079) {
                                                      break label632;
                                                   }

                                                   var404 = 283577446;
                                                   double var206 = f1424;
                                                   double var68 = StrictMath.cos(var26 * var206);
                                                   double var30 = var68 * var23;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -2026347728) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -2026347728) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 2083019095);

                                                      throw new IllegalAccessException("double");
                                                   }

                                                   label661: {
                                                      var404 = 553481052;
                                                      if (var6 == 0.0) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 132881121) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 132881121) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 421315220);

                                                            throw new RuntimeException("double");
                                                         }

                                                         var404 = 862627311;
                                                         if (var4 == 0.0) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -1688916103) {
                                                               break label710;
                                                            }

                                                            var404 = 363213930;
                                                            var0.setX(0.0);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -1389255856) {
                                                               break label641;
                                                            }

                                                            var404 = 1014224730;
                                                            var0.setZ(0.0);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -476136751) {
                                                               break label709;
                                                            }

                                                            var404 = m1210(var404, 1871421727);

                                                            try {
                                                               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var404) != 45168349) {
                                                                  throw null;
                                                               }

                                                               throw new IOException();
                                                            } catch (IOException var394) {
                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var404)) {
                                                                  case -1614564822:
                                                                     var404 = 1417619461 ^ var404;
                                                                     break;
                                                                  case 521554763:
                                                                     var404 = 1684379433 ^ var404;
                                                                     break;
                                                                  default:
                                                                     throw new RuntimeException("Error in hash");
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 1010496000) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 1010496000) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != (1772908850 ^ var404));

                                                                  int var10000 = 1126648568 ^ var404;
                                                                  throw new RuntimeException("double");
                                                               }

                                                               var404 = 1970711227 ^ var404;
                                                               break label661;
                                                            }
                                                         }

                                                         label623:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var404)) {
                                                               case 60723733:
                                                                  var404 = 1668661203;
                                                                  break label623;
                                                               case 432479981:
                                                               default:
                                                                  break label641;
                                                               case 859218513:
                                                                  break;
                                                               case 876792396:
                                                                  break label623;
                                                            }
                                                         }
                                                      } else {
                                                         var404 = 1668661203;
                                                      }

                                                      if (C337.isGeniuneHypixel() != (1668661203 ^ var404)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 464387739) {
                                                            break label636;
                                                         }

                                                         var404 = 1882277484 ^ var404;
                                                         var1 = Math.min(var1, 0.3375);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -1708667400) {
                                                            break label639;
                                                         }

                                                         var404 = 796759949 ^ var404;
                                                      } else {
                                                         var404 = 1598869985 ^ var404;
                                                      }

                                                      byte var386 = (byte)(1010396722 ^ var404);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -506760815) {
                                                         break label633;
                                                      }

                                                      var404 ^= 393403259;
                                                      C214 var123 = f1419;
                                                      String var178 = nyepjmxgzo(m1205(), var404);
                                                      if (var123.getSetting(var178).isEnabled() == (726381897 ^ var404)) {
                                                         var404 = 746107614 ^ var404;
                                                      } else {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 1516087881) {
                                                            break label633;
                                                         }

                                                         var404 = 1207853677 ^ var404;
                                                         double var240 = mc.thePlayer.posX;
                                                         double var303 = mc.thePlayer.posY;
                                                         double var343 = mc.thePlayer.getEyeHeight();
                                                         double var305 = var303 + var343;
                                                         double var347 = mc.thePlayer.posZ;
                                                         Vec3 var126 = new Vec3(var240, var305, var347);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 1705949475) {
                                                            break label638;
                                                         }

                                                         var404 ^= 2117993479;
                                                         Vec3 var389 = C274.yawPitchToVec(0.0F, 90.0F);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -1805739752) {
                                                            break label638;
                                                         }

                                                         var404 = 1789191417 ^ var404;
                                                         WorldClient var130 = mc.theWorld;
                                                         double var286 = var389.xCoord;
                                                         double var288 = var286 * 5.0;
                                                         double var336 = var389.yCoord;
                                                         double var338 = var336 * 5.0;
                                                         double var376 = var389.zCoord;
                                                         double var378 = var376 * 5.0;
                                                         Vec3 var243 = var126.addVector(var288, var338, var378);
                                                         byte var290 = (byte)(2016360410 ^ var404);
                                                         byte var307 = (byte)(2016360410 ^ var404);
                                                         byte var340 = (byte)(2016360410 ^ var404);
                                                         if (var130.rayTraceBlocks(var126, var243, (boolean)var290, (boolean)var307, (boolean)var340) == null) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -1048985901) {
                                                               break label635;
                                                            }

                                                            var404 = 1049155127 ^ var404;
                                                            var0.setX(0.0);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 893325162) {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 893325162) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != (2103682853 ^ var404));

                                                               int var426 = 1301497301 ^ var404;
                                                               throw new IllegalAccessException("double");
                                                            }

                                                            var404 = 928947550 ^ var404;
                                                            var0.setZ(0.0);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -1882462821) {
                                                               break label710;
                                                            }

                                                            var404 = 149164260 ^ var404;
                                                            var386 = (byte)(2031971414 ^ var404);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -924097861) {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -924097861) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != (334012005 ^ var404));

                                                               int var422 = 1943770700 ^ var404;
                                                               throw new IOException("double");
                                                            }

                                                            var404 = 2116971456 ^ var404;
                                                         } else {
                                                            label610:
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var404)) {
                                                                  case 102822726:
                                                                     break label610;
                                                                  case 148571161:
                                                                     var404 ^= 2132553805;
                                                                     break label610;
                                                                  case 782362142:
                                                                  default:
                                                                     break label639;
                                                                  case 1699382917:
                                                               }
                                                            }
                                                         }
                                                      }

                                                      if (var386 == (120784791 ^ var404)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 966278328) {
                                                            break label711;
                                                         }

                                                         var404 = 1673655455 ^ var404;
                                                         C214 var136 = f1419;
                                                         String var185 = nyepjmxgzo(m1206(), var404);
                                                         double var387;
                                                         if (var136.getSetting(var185).isEnabled() != (1693643528 ^ var404)) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 664246339) {
                                                               while (true) {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 1688921416) {
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (98145298 ^ var404)) {
                                                                     int var433 = 1738492195 ^ var404;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == 664246339
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (121268102 ^ var404)) {
                                                                        var433 = 3479527 ^ var404;
                                                                        throw new RuntimeException("double");
                                                                     }
                                                                  }
                                                               }
                                                            }

                                                            var404 = 450228590 ^ var404;
                                                            double var140 = var22.posX;
                                                            double var252 = -StrictMath.sin(StrictMath.toRadians(var22.rotationYaw));
                                                            double var254 = var252 * -2.0;
                                                            double var37 = var140 + var254;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -247983309) {
                                                               break label634;
                                                            }

                                                            var404 = 490836581 ^ var404;
                                                            double var145 = var22.posZ;
                                                            double var262 = StrictMath.cos(StrictMath.toRadians(var22.rotationYaw));
                                                            double var264 = var262 * -2.0;
                                                            double var41 = var145 + var264;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 456425499) {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 456425499) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != (2079972210 ^ var404));

                                                               int var432 = 550875180 ^ var404;
                                                               throw new RuntimeException("double");
                                                            }

                                                            var404 = 280017517 ^ var404;
                                                            double var268 = mc.thePlayer.posX;
                                                            double var151 = var37 - var268;
                                                            double var271 = var22.posY;
                                                            double var314 = mc.thePlayer.posY;
                                                            EntityPlayerSP var350 = mc.thePlayer;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -1632545933) {
                                                               break label636;
                                                            }

                                                            var404 = 869931209 ^ var404;
                                                            double var352 = var350.getEyeHeight();
                                                            double var316 = var314 + var352;
                                                            double var273 = var271 - var316;
                                                            double var356 = mc.thePlayer.posZ;
                                                            double var320 = var41 - var356;
                                                            float var360 = mc.thePlayer.rotationYaw;
                                                            float var382 = mc.thePlayer.rotationPitch;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 6395194) {
                                                               break label632;
                                                            }

                                                            var404 = 1623512723 ^ var404;
                                                            float[] var153 = C274.getRotationsTo(var151, var273, var320, var360, var382);
                                                            byte var186 = (byte)(550036532 ^ var404);
                                                            var387 = StrictMath.toRadians(var153[var186]);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 105324961) {
                                                               break label631;
                                                            }

                                                            var404 = 1828298962 ^ var404;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 1636443954) {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 1636443954) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != (278840664 ^ var404));

                                                               int var431 = 1668176211 ^ var404;
                                                               throw new IOException("double");
                                                            }

                                                            var404 = m1210(var404, 1474005177);

                                                            try {
                                                               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var404) != 102166546) {
                                                                  throw null;
                                                               }

                                                               throw new IOException();
                                                            } catch (IOException var395) {
                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var404)) {
                                                                  case -547986696:
                                                                     var404 = 2118579325 ^ var404;
                                                                     break;
                                                                  case 2012739651:
                                                                     var404 = 189974314 ^ var404;
                                                                     break;
                                                                  default:
                                                                     throw new IOException("Error in hash");
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 761381139) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 761381139) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != (1662019641 ^ var404));

                                                                  int var430 = 481538870 ^ var404;
                                                                  throw new IOException("double");
                                                               }
                                                            }

                                                            label593:
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var404)) {
                                                                  case 83741037:
                                                                     var404 ^= 415136963;
                                                                     break label593;
                                                                  case 111142593:
                                                                     break;
                                                                  case 473098061:
                                                                  default:
                                                                     break label586;
                                                                  case 1799264907:
                                                                     break label593;
                                                               }
                                                            }
                                                         } else {
                                                            var404 = 1234887226 ^ var404;
                                                            double var162 = var22.posX;
                                                            double var164 = var162 + var28;
                                                            double var279 = mc.thePlayer.posX;
                                                            double var166 = var164 - var279;
                                                            double var282 = var22.posY;
                                                            double var324 = mc.thePlayer.posY;
                                                            EntityPlayerSP var362 = mc.thePlayer;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 1799391633) {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 1799391633) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != (1713513138 ^ var404));

                                                               int var441 = 2024324984 ^ var404;
                                                               throw new IllegalAccessException("double");
                                                            }

                                                            var404 = 676929506 ^ var404;
                                                            double var364 = var362.getEyeHeight();
                                                            double var326 = var324 + var364;
                                                            double var284 = var282 - var326;
                                                            double var329 = var22.posZ;
                                                            double var331 = var329 + var30;
                                                            double var370 = mc.thePlayer.posZ;
                                                            double var333 = var331 - var370;
                                                            float var374 = mc.thePlayer.rotationYaw;
                                                            float var385 = mc.thePlayer.rotationPitch;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 696809088) {
                                                               break label632;
                                                            }

                                                            var404 = 1060251349 ^ var404;
                                                            float[] var168 = C274.getRotationsTo(var166, var284, var333, var374, var385);
                                                            byte var195 = (byte)(973285381 ^ var404);
                                                            var387 = StrictMath.toRadians(var168[var195]);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -803651543) {
                                                               break label636;
                                                            }

                                                            var404 = 1192324324 ^ var404;
                                                         }

                                                         double var295 = -StrictMath.sin(var387);
                                                         double var189 = var1 * var295;
                                                         var0.setX(var189);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -393074933) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -393074933) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != (2000128065 ^ var404));

                                                            int var435 = 1785741425 ^ var404;
                                                            throw new IOException("double");
                                                         }

                                                         var404 = 1683709136 ^ var404;
                                                         double var299 = StrictMath.cos(var387);
                                                         double var193 = var1 * var299;
                                                         var0.setZ(var193);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -901201528) {
                                                            break label637;
                                                         }

                                                         var404 = 1807281354 ^ var404;
                                                      } else {
                                                         var404 = 1975710572 ^ var404;
                                                      }
                                                   }

                                                   double var81 = var22.posX;
                                                   double var83 = var81 + var28;
                                                   double var218 = mc.thePlayer.posX;
                                                   double var32 = Math.abs(var83 - var218);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -1752193061) {
                                                      break label632;
                                                   }

                                                   var404 = 1397130136 ^ var404;
                                                   double var90 = var22.posZ;
                                                   double var92 = var90 + var30;
                                                   double var224 = mc.thePlayer.posZ;
                                                   double var35 = Math.abs(var92 - var224);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 230406937) {
                                                      break label634;
                                                   }

                                                   var404 = 1829696726 ^ var404;
                                                   double var100 = var32 * var32;
                                                   double var230 = var35 * var35;
                                                   double var39 = StrictMath.sqrt(var100 + var230);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 1707875754) {
                                                      break label635;
                                                   }

                                                   var404 = 1431599138 ^ var404;
                                                   double var469;
                                                   if (((var469 = var39 - 0.7) == 0.0 ? 0 : (var469 < 0.0 ? -1 : 1)) <= (435026839 ^ var404)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -814752584) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -814752584) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != (31903490 ^ var404));

                                                         int var449 = 796188402 ^ var404;
                                                         throw new RuntimeException("double");
                                                      }

                                                      var404 = 869610963 ^ var404;
                                                      int var109 = f1424;
                                                      int var176 = f1423;
                                                      int var110 = var109 + var176;
                                                      f1424 = var110 % var25;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == 1371959841) {
                                                         var404 = 1556789318 ^ var404;

                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var404) != 108376657) {
                                                               throw null;
                                                            }

                                                            throw new IOException();
                                                         } catch (IOException var393) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var404)) {
                                                               case -1215057901:
                                                                  var404 = 46623965 ^ var404;
                                                                  break;
                                                               case 1688921416:
                                                                  var404 = m1210(var404, 2023769718);
                                                                  break;
                                                               default:
                                                                  throw new IOException("Error in hash");
                                                            }
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == -1582770437) {
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var404)) {
                                                                  case 19304485:
                                                                     int var448 = 535517753 ^ var404;
                                                                     return;
                                                                  case 98206898:
                                                                     return;
                                                                  case 611956090:
                                                                     break;
                                                                  case 1870390683:
                                                                  default:
                                                                     break label709;
                                                               }
                                                            }
                                                         }
                                                         break label637;
                                                      }
                                                      break label630;
                                                   }

                                                   var404 = 1966174351 ^ var404;
                                                   double var470;
                                                   if (((var470 = var39 - 3.0) == 0.0 ? 0 : (var470 < 0.0 ? -1 : 1)) <= (1826392856 ^ var404)) {
                                                      int var444 = 117623806 ^ var404;
                                                      return;
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 1726240963) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 1726240963) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != (853119939 ^ var404));

                                                      int var443 = 1500198956 ^ var404;
                                                      throw new IOException("double");
                                                   }

                                                   var404 = 798875198 ^ var404;
                                                   f1424 = m1192(var22);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == 436906290) {
                                                      int var442 = 681514432 ^ var404;
                                                      return;
                                                   }
                                                   break label711;
                                                }

                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -898457552) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != (876711713 ^ var404));

                                                int var429 = 1404512673 ^ var404;
                                                throw new RuntimeException("double");
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 436906290) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (1066419675 ^ var404)) {
                                                   int var466 = 829178800 ^ var404;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == 20054882
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (419697707 ^ var404)) {
                                                      var466 = 1287344716 ^ var404;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == 966278328
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (1560258277 ^ var404)) {
                                                         var466 = 967247121 ^ var404;
                                                         throw new IOException("double");
                                                      }
                                                   }
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 521554763) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (202458782 ^ var404)) {
                                                int var463 = 1787959156 ^ var404;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == 930381448
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (310134899 ^ var404)) {
                                                   var463 = 2063045290 ^ var404;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == 1371959841
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (1151810678 ^ var404)) {
                                                      var463 = 969467438 ^ var404;
                                                      throw new RuntimeException("double");
                                                   }
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 1386818443) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (1447927244 ^ var404)) {
                                             int var461 = 1209684813 ^ var404;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == 105324961
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (1192304518 ^ var404)) {
                                                var461 = 1376025948 ^ var404;
                                                throw new IOException("double");
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -1008286079) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (103160157 ^ var404)) {
                                          int var457 = 1008240664 ^ var404;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == 6395194
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (338485752 ^ var404)) {
                                             var457 = 1250179759 ^ var404;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == 696809088
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (471017308 ^ var404)) {
                                                var457 = 262378293 ^ var404;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == -1752193061
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (1369156810 ^ var404)) {
                                                   var457 = 1835540443 ^ var404;
                                                   throw new IOException("double");
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -506760815) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (1130196334 ^ var404)) {
                                       int var455 = 950339721 ^ var404;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == 1516087881
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (132826874 ^ var404)) {
                                          var455 = 382262960 ^ var404;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 230406937) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (833519525 ^ var404)) {
                                    int var452 = 568921751 ^ var404;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == 1592919859
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (1758922231 ^ var404)) {
                                       var452 = 634073550 ^ var404;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == -247983309
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (1119548737 ^ var404)) {
                                          var452 = 1264235082 ^ var404;
                                          throw new IOException("double");
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 1707875754) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (1569001623 ^ var404)) {
                                 int var450 = 1360547882 ^ var404;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == -1048985901
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (1557916038 ^ var404)) {
                                    var450 = 539110291 ^ var404;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -1614564822) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (1375561038 ^ var404)) {
                              int var436 = 33592631 ^ var404;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == -803651543 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (1905245136 ^ var404)
                                 )
                               {
                                 var436 = 121403626 ^ var404;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == -1632545933
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (458270190 ^ var404)) {
                                    var436 = 402499954 ^ var404;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == 464387739
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (2060441368 ^ var404)) {
                                       var436 = 1349763077 ^ var404;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == -1215057901
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (671510496 ^ var404)) {
                                          var436 = 1108685775 ^ var404;
                                          throw new IOException();
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -1582770437) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (1842781851 ^ var404)) {
                           int var445 = 1285362319 ^ var404;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == -901201528 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (1554800370 ^ var404)) {
                              var445 = 1457988728 ^ var404;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != 1705949475) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (1828473650 ^ var404)) {
                        int var427 = 1418733768 ^ var404;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == -1805739752 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (1309400860 ^ var404)) {
                           var427 = 699320749 ^ var404;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -1708667400) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != (2000551604 ^ var404));

               int var421 = 988591048 ^ var404;
               throw new RuntimeException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -547986696) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (2141792493 ^ var404)) {
                  int var423 = 555948891 ^ var404;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == -1688916103 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (1154610324 ^ var404)) {
                     var423 = 1627228008 ^ var404;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == -1882462821 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) == (823683745 ^ var404)) {
                        var423 = 151068265 ^ var404;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -1389255856) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != (1131351919 ^ var404));

         int var420 = 852806736 ^ var404;
         throw new RuntimeException("double");
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != -476136751) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var404) != (43949462 ^ var404));

      int var447 = 882410960 ^ var404;
      throw new IOException("double");
   }

   private void m1189(float var1, int var2) {
      int var267 = 1114349529;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == 324861642) {
         label476: {
            label475: {
               label474: {
                  label473: {
                     label472: {
                        label471: {
                           label470: {
                              label469: {
                                 label468: {
                                    label495: {
                                       var267 = 1396899535;
                                       EntityLivingBase var9 = C86.target;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == -1709705606) {
                                          var267 = 1470196480;
                                          if (var9 == null) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == -1123330046) {
                                                return;
                                             }
                                             break label469;
                                          }

                                          label464:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var267)) {
                                                case 129278181:
                                                   break label464;
                                                case 154104367:
                                                default:
                                                   break label495;
                                                case 164161777:
                                                   var267 = 1996472357;
                                                   break label464;
                                                case 2117539954:
                                             }
                                          }

                                          GL11.glPushMatrix();
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == -1208090325) {
                                             var267 = 1075343506 ^ var267;
                                             double var151 = this.f1425.getOutput().floatValue();
                                             double var226 = radius.getValue();
                                             double var153 = var151 / var226;
                                             float var157 = (float)(var153 / 2.0);
                                             C333.color(var2, var157);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -1220704839) {
                                                break label468;
                                             }

                                             var267 = 141076244 ^ var267;
                                             GL11.glDisable((short)(1049565762 ^ var267));
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -193413863) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -193413863) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != (511497703 ^ var267));

                                                int var327 = 599659375 ^ var267;
                                                throw new IOException("double");
                                             }

                                             var267 = 1221690044 ^ var267;
                                             GL11.glDisable((short)(1985912430 ^ var267));
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -1292588805) {
                                                break label495;
                                             }

                                             var267 ^= 920884030;
                                             GL11.glDepthMask((boolean)((byte)(1086129697 ^ var267)));
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 99102986) {
                                                break label469;
                                             }

                                             var267 ^= 410041701;
                                             GL11.glLineWidth(var1);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == -965879262) {
                                                var267 = 802185738 ^ var267;
                                                GL11.glEnable((short)(1998443180 ^ var267));
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -1192310157) {
                                                   break label470;
                                                }

                                                var267 = 1206678660 ^ var267;
                                                GL11.glEnable((short)(821143274 ^ var267));
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -2020774319) {
                                                   break label471;
                                                }

                                                var267 = 871600942 ^ var267;
                                                GL11.glBegin((byte)(50478823 ^ var267));
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 403830560) {
                                                   break label469;
                                                }

                                                var267 = 238764451 ^ var267;
                                                EntityLivingBase var10 = C86.target;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 1774975544) {
                                                   break label472;
                                                }

                                                var267 = 1023242119 ^ var267;
                                                float var11 = mc.timer.elapsedPartialTicks;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -1910471167) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -1910471167) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != (26055941 ^ var267));

                                                   int var313 = 360724333 ^ var267;
                                                   throw new IllegalAccessException("double");
                                                }

                                                var267 = 1120992390 ^ var267;
                                                double var12 = radius.getValue();
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -1733860813) {
                                                   break label470;
                                                }

                                                var267 = 243754273 ^ var267;
                                                double var160 = f1420.getValue();
                                                double var14 = (Math.PI * 2) / var160;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -325301445) {
                                                   break label495;
                                                }

                                                var267 = 1881116443 ^ var267;
                                                double var16 = var10.posX;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 1818244064) {
                                                   break label473;
                                                }

                                                var267 ^= 802185626;
                                                double var18 = var10.posY;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 316882737) {
                                                   break label473;
                                                }

                                                var267 = 1297503134 ^ var267;
                                                double var20 = var10.posZ;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 2018616259) {
                                                   break label474;
                                                }

                                                var267 = 636065231 ^ var267;
                                                double var22 = var10.lastTickPosX;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 1461521850) {
                                                   break label495;
                                                }

                                                var267 = 466492926 ^ var267;
                                                double var24 = var10.lastTickPosY;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -1989287350) {
                                                   break label472;
                                                }

                                                var267 = 1583539017 ^ var267;
                                                double var26 = var10.lastTickPosZ;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 2054879232) {
                                                   break label475;
                                                }

                                                var267 ^= 581850740;
                                                double var28 = mc.getRenderManager().renderPosX;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 1862814625) {
                                                   break label475;
                                                }

                                                var267 = 926197311 ^ var267;
                                                double var30 = mc.getRenderManager().renderPosY;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -693274024) {
                                                   break label476;
                                                }

                                                var267 = 263549407 ^ var267;
                                                double var32 = mc.getRenderManager().renderPosZ;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == -1425607520) {
                                                   var267 = 193043933 ^ var267;
                                                   double var164 = var18 - var24;
                                                   double var232 = var11;
                                                   double var166 = var164 * var232;
                                                   double var95 = var24 + var166;
                                                   double var34 = var95 - var30;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -150332856) {
                                                      break label474;
                                                   }

                                                   var267 = 766289511 ^ var267;
                                                   double var36 = 0.0;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -1703990927) {
                                                      break label470;
                                                   }

                                                   double var333;
                                                   for (var267 = 1365324189 ^ var267;
                                                      ((var333 = var36 - (Math.PI * 2)) == 0.0 ? 0 : (var333 < 0.0 ? -1 : 1)) < (1647105203 ^ var267);
                                                      var267 = 1505580030 ^ var267
                                                   ) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 291939739) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 291939739) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != (487914497 ^ var267));

                                                         int var288 = 1181038694 ^ var267;
                                                         throw new IllegalAccessException("double");
                                                      }

                                                      var267 = 829061028 ^ var267;
                                                      double var174 = var16 - var22;
                                                      double var237 = var11;
                                                      double var176 = var174 * var237;
                                                      double var106 = var22 + var176;
                                                      double var180 = StrictMath.sin(var36);
                                                      double var182 = var180 * var12;
                                                      double var108 = var106 + var182;
                                                      double var38 = var108 - var28;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -1707796294) {
                                                         break label473;
                                                      }

                                                      var267 = 916186841 ^ var267;
                                                      double var188 = var20 - var26;
                                                      double var244 = var11;
                                                      double var190 = var188 * var244;
                                                      double var114 = var26 + var190;
                                                      double var194 = StrictMath.cos(var36);
                                                      double var196 = var194 * var12;
                                                      double var116 = var114 + var196;
                                                      double var40 = var116 - var32;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 787099251) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 787099251) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != (490395575 ^ var267));

                                                         int var287 = 2143983299 ^ var267;
                                                         throw new IOException("double");
                                                      }

                                                      var267 = 898041484 ^ var267;
                                                      GL11.glVertex3d(var38, var34, var40);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -2100159982) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -2100159982) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != (1105081030 ^ var267));

                                                         int var10000 = 2130895355 ^ var267;
                                                         throw new RuntimeException("double");
                                                      }

                                                      var267 = 1533722415 ^ var267;
                                                      var36 += var14;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 1502077800) {
                                                         break label475;
                                                      }

                                                      var267 = 43575699 ^ var267;

                                                      try {
                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var267) != 45458228) {
                                                            throw null;
                                                         }

                                                         throw new IllegalAccessException();
                                                      } catch (IllegalAccessException var268) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var267)) {
                                                            case 1040418370:
                                                               var267 = 2085746565 ^ var267;
                                                               break;
                                                            case 1296084976:
                                                               var267 = 842633907 ^ var267;
                                                               break;
                                                            default:
                                                               throw new IOException("Error in hash");
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -594789783) {
                                                            break label495;
                                                         }
                                                      }
                                                   }

                                                   var267 = m1210(var267, 447987901);
                                                   double var206 = var16 - var22;
                                                   double var253 = var11;
                                                   double var208 = var206 * var253;
                                                   double var128 = var22 + var208;
                                                   double var262 = var128 - var28;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == -990338957) {
                                                      var267 ^= 850553295;
                                                      double var214 = var20 - var26;
                                                      double var258 = var11;
                                                      double var216 = var214 * var258;
                                                      double var134 = var26 + var216;
                                                      double var136 = var134 + var12;
                                                      double var264 = var136 - var32;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 1366027786) {
                                                         break label495;
                                                      }

                                                      var267 ^= 1949303219;
                                                      GL11.glVertex3d(var262, var34, var264);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == -252976239) {
                                                         var267 ^= 127506921;
                                                         GL11.glEnd();
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == -869847847) {
                                                            var267 = 796344292 ^ var267;
                                                            GL11.glDisable((short)(385077661 ^ var267));
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -1214327816) {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -1214327816) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != (141452963 ^ var267));

                                                               int var299 = 878626205 ^ var267;
                                                               throw new IllegalAccessException("double");
                                                            }

                                                            var267 = 400659597 ^ var267;
                                                            GL11.glDisable((short)(17974738 ^ var267));
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 143816592) {
                                                               break label475;
                                                            }

                                                            var267 = 12080452 ^ var267;
                                                            GL11.glDepthMask((boolean)((byte)(27925431 ^ var267)));
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 223403440) {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 223403440) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != (1040035359 ^ var267));

                                                               int var298 = 1798749731 ^ var267;
                                                               throw new IllegalAccessException("double");
                                                            }

                                                            var267 = 1787548316 ^ var267;
                                                            GL11.glEnable((short)(1797374555 ^ var267));
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 1494108499) {
                                                               break label476;
                                                            }

                                                            var267 = 1300029947 ^ var267;
                                                            GL11.glEnable((short)(643638576 ^ var267));
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 854148745) {
                                                               break label471;
                                                            }

                                                            var267 = 1026089113 ^ var267;
                                                            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == -609336768) {
                                                               var267 = 1021980143 ^ var267;
                                                               GL11.glPopMatrix();
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == 1023356217) {
                                                                  int var297 = 1590494512 ^ var267;
                                                                  return;
                                                               }

                                                               while (true) {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -896072517) {
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (2145629584 ^ var267)) {
                                                                     int var295 = 1047942831 ^ var267;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == 1023356217
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (743307368 ^ var267)) {
                                                                        var295 = 2025107347 ^ var267;
                                                                        throw new IllegalAccessException("double");
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                            break label468;
                                                         }
                                                         break label495;
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -990338957) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (326277568 ^ var267)) {
                                             int var289 = 1926303741 ^ var267;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == -1425607520
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (1929833941 ^ var267)) {
                                                var289 = 1948771910 ^ var267;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == -252976239
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (2108037148 ^ var267)) {
                                                   var289 = 1388286893 ^ var267;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == -1208090325
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (2033420569 ^ var267)) {
                                                      var289 = 1180902786 ^ var267;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == -965879262
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (750440211 ^ var267)) {
                                                         var289 = 1509197618 ^ var267;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == -1709705606
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (1533890166 ^ var267)) {
                                                            var289 = 775576306 ^ var267;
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
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -869847847) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (379519615 ^ var267)) {
                                          int var321 = 815592632 ^ var267;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == 1366027786
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (502464431 ^ var267)) {
                                             var321 = 1311431272 ^ var267;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == 1461521850
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (2060400976 ^ var267)) {
                                                var321 = 1144310665 ^ var267;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == -594789783
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (1269632469 ^ var267)) {
                                                   var321 = 1554114628 ^ var267;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == -1292588805
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (1764869738 ^ var267)) {
                                                      var321 = 1079442292 ^ var267;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == -325301445
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (1175972810 ^ var267)) {
                                                         var321 = 516484778 ^ var267;
                                                         throw new RuntimeException("double");
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -609336768) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (1956734695 ^ var267)) {
                                       int var328 = 668640920 ^ var267;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == -1220704839
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (1289231549 ^ var267)) {
                                          var328 = 210264905 ^ var267;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -1123330046) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (1382150773 ^ var267)) {
                                    int var330 = 1705080062 ^ var267;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == 99102986
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (2139346559 ^ var267)) {
                                       var330 = 328595605 ^ var267;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == 403830560
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (708054072 ^ var267)) {
                                          var330 = 1786496380 ^ var267;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -1733860813) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (1337113787 ^ var267)) {
                                 int var318 = 1789822506 ^ var267;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == -1703990927
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (248973590 ^ var267)) {
                                    var318 = 100646500 ^ var267;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == -1192310157
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (1994412346 ^ var267)) {
                                       var318 = 1025076249 ^ var267;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 854148745) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (1564998367 ^ var267)) {
                              int var316 = 717499767 ^ var267;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == -2020774319 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (620524870 ^ var267)
                                 )
                               {
                                 var316 = 1786661037 ^ var267;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 1774975544) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (1252571454 ^ var267)) {
                           int var314 = 1993533103 ^ var267;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == -1989287350 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (56593603 ^ var267)) {
                              var314 = 1476872909 ^ var267;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 316882737) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (597865942 ^ var267)) {
                        int var310 = 922798044 ^ var267;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == 1818244064 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (771399060 ^ var267)) {
                           var310 = 887473028 ^ var267;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == -1707796294 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (691688851 ^ var267)) {
                              var310 = 1748599776 ^ var267;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 2018616259) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (1578440911 ^ var267)) {
                     int var308 = 1555818617 ^ var267;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == -150332856 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (109333985 ^ var267)) {
                        var308 = 393313018 ^ var267;
                        throw new IOException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 1502077800) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (1241041801 ^ var267)) {
                  int var302 = 2030675997 ^ var267;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == 1040418370 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (1560392956 ^ var267)) {
                     var302 = 1732828177 ^ var267;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == 1862814625 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (671582597 ^ var267)) {
                        var302 = 1452407479 ^ var267;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == 2054879232 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (231643230 ^ var267)) {
                           var302 = 681465704 ^ var267;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == 143816592 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (546879542 ^ var267)) {
                              var302 = 877823611 ^ var267;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == -751722135 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (1954961803 ^ var267)
                                 )
                               {
                                 var302 = 1571394793 ^ var267;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != -693274024) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (660203592 ^ var267)) {
               int var300 = 1447807721 ^ var267;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == 1494108499 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) == (405971591 ^ var267)) {
                  var300 = 1701203121 ^ var267;
                  throw new RuntimeException("double");
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 324861642) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var267) != 813986969);

         throw new IOException("double");
      }
   }

   private boolean m1190() {
      int var120;
      label437: {
         label438: {
            label394: {
               label439: {
                  label392: {
                     label391: {
                        label390: {
                           label414: {
                              var120 = 1295336134;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == 1772754482) {
                                 var120 = 107945180;
                                 double var10 = Math.toRadians(C274.getYaw(C86.target.getPositionVector()));
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == 863561440) {
                                    var120 = 2143260788;
                                    double var28 = -Math.sin(var10);
                                    double var12 = var28 * 2.0;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != -33782877) {
                                       break label414;
                                    }

                                    var120 = 1104266478;
                                    double var34 = Math.cos(var10);
                                    double var14 = var34 * 2.0;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != 244197234) {
                                       break label390;
                                    }

                                    var120 = 1351618511;
                                    int var16 = 0;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == -2071953798) {
                                       var120 = 1511864042;

                                       while (true) {
                                          short var2 = (short)(1511864298 ^ var120);
                                          if (var16 > var2) {
                                             var120 = 1894225299 ^ var120;
                                             if (mc.thePlayer.isCollidedVertically == (721068921 ^ var120)) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != 1473584073) {
                                                   break label392;
                                                }

                                                var120 = 1453476981 ^ var120;
                                                if (mc.thePlayer.onGround == (2086203148 ^ var120)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != -490243997) {
                                                      break label439;
                                                   }

                                                   var120 ^= 538260211;
                                                   float var48 = mc.thePlayer.fallDistance;
                                                   float var151;
                                                   if (((var151 = var48 - 0.0F) == 0.0F ? 0 : (var151 < 0.0F ? -1 : 1)) != (1548606975 ^ var120)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != -496046086) {
                                                         break label391;
                                                      }

                                                      var120 ^= 1929262473;
                                                      double var52 = mc.thePlayer.motionY;
                                                      double var152;
                                                      if (((var152 = var52 - 0.0) == 0.0 ? 0 : (var152 < 0.0 ? -1 : 1)) != (783542390 ^ var120)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != 1973371825) {
                                                            break label439;
                                                         }

                                                         var120 = 1853906220 ^ var120;
                                                         if (mc.thePlayer.isAirBorne != (1077130586 ^ var120)) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != 27110098) {
                                                               break label438;
                                                            }

                                                            var120 = 1091130299 ^ var120;
                                                            if (mc.thePlayer.capabilities.isFlying == (20637409 ^ var120)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != 165099272) {
                                                                  break label394;
                                                               }

                                                               var120 = 1279424806 ^ var120;
                                                               if (mc.thePlayer.isInWater() == (1299750855 ^ var120)) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != 1808072250) {
                                                                     break;
                                                                  }

                                                                  var120 = 386580656 ^ var120;
                                                                  if (mc.thePlayer.isOnLadder() == (1517444983 ^ var120)) {
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != -745342022) {
                                                                        break label390;
                                                                     }

                                                                     var120 = 1380399046 ^ var120;
                                                                     EntityPlayerSP var69 = mc.thePlayer;
                                                                     int var84 = Potion.invisibility.id;
                                                                     if (var69.isPotionActive(var84) == (137717937 ^ var120)) {
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != 1101743496) {
                                                                           break label439;
                                                                        }

                                                                        var120 ^= 429246988;
                                                                        byte var71 = (byte)(295740092 ^ var120);
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != -1929046552) {
                                                                           break label437;
                                                                        }

                                                                        var120 = 319773933 ^ var120;

                                                                        try {
                                                                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var120) != 42269892) {
                                                                              throw null;
                                                                           }

                                                                           throw new IllegalAccessException();
                                                                        } catch (IllegalAccessException var112) {
                                                                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var120)) {
                                                                              case 69849818:
                                                                                 var120 = 703592618 ^ var120;
                                                                                 break;
                                                                              case 360706688:
                                                                                 var120 = m1210(var120, 1808088225);
                                                                                 break;
                                                                              default:
                                                                                 throw new IOException("Error in hash");
                                                                           }
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != 1263933323) {
                                                                           break label439;
                                                                        }

                                                                        while (true) {
                                                                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var120)) {
                                                                              case 75043117:
                                                                                 return (boolean)var71;
                                                                              case 205435096:
                                                                                 int var127 = 1028337156 ^ var120;
                                                                                 return (boolean)var71;
                                                                              case 1571465236:
                                                                              default:
                                                                                 break label391;
                                                                              case 1649901498:
                                                                           }
                                                                        }
                                                                     }

                                                                     label288:
                                                                     while (true) {
                                                                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var120)) {
                                                                           case 129112592:
                                                                              var120 ^= 1400644420;
                                                                              break label288;
                                                                           case 819142855:
                                                                           default:
                                                                              break label437;
                                                                           case 891315553:
                                                                              break label288;
                                                                           case 1291896986:
                                                                        }
                                                                     }
                                                                  } else {
                                                                     var120 = m1210(var120, 20649090);
                                                                  }
                                                               } else {
                                                                  var120 = 372364338 ^ var120;
                                                               }
                                                            } else {
                                                               var120 ^= 1517530388;
                                                            }
                                                         } else {
                                                            var120 = 461045423 ^ var120;
                                                         }
                                                      } else {
                                                         label369:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var120)) {
                                                               case 82638215:
                                                                  break;
                                                               case 175946967:
                                                                  var120 ^= 1979360131;
                                                               case 745293716:
                                                                  break label369;
                                                               case 802983569:
                                                               default:
                                                                  break label394;
                                                            }
                                                         }
                                                      }
                                                   } else {
                                                      var120 ^= 117741066;
                                                   }
                                                } else {
                                                   var120 ^= 655467769;
                                                }
                                             } else {
                                                var120 = 1907615884 ^ var120;
                                             }

                                             byte var153 = (byte)(1531530229 ^ var120);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == -632660054) {
                                                int var145 = 258516736 ^ var120;
                                                return (boolean)var153;
                                             }
                                             break label391;
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != -789989550) {
                                             break label414;
                                          }

                                          var120 = 858994987 ^ var120;
                                          double var92 = mc.thePlayer.posX;
                                          double var94 = var92 + var12;
                                          double var98 = mc.thePlayer.posY;
                                          double var102 = var16;
                                          double var100 = var98 - var102;
                                          double var106 = mc.thePlayer.posZ;
                                          double var108 = var106 + var14;
                                          BlockPos var72 = new BlockPos(var94, var100, var108);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != 1232109067) {
                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != 1536286299) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == (774960572 ^ var120)) {
                                                   int var125 = 153023086 ^ var120;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == 1232109067
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == (1659538862 ^ var120)) {
                                                      var125 = 1641390123 ^ var120;
                                                      throw new RuntimeException("double");
                                                   }
                                                }
                                             }
                                          }

                                          var120 = 206463824 ^ var120;
                                          WorldClient var74 = mc.theWorld;
                                          if (var74.getBlockState(var72).getBlock() instanceof BlockAir == (1700818065 ^ var120)) {
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var120)) {
                                                   case 74102584:
                                                      var120 ^= 607081204;
                                                      return (boolean)((byte)(1095712357 ^ var120));
                                                   case 1272232776:
                                                   default:
                                                      break label392;
                                                   case 1630010614:
                                                      break;
                                                   case 2033775238:
                                                      return (boolean)((byte)(1095712357 ^ var120));
                                                }
                                             }
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != 721642635) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != 721642635) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != (1792616732 ^ var120));

                                             int var124 = 1418847339 ^ var120;
                                             throw new IOException("double");
                                          }

                                          var120 = 2052376809 ^ var120;
                                          if (var72.getY() == (523543672 ^ var120)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == -106617920) {
                                                var120 = 1147224401 ^ var120;
                                                return (boolean)((byte)(1532355880 ^ var120));
                                             }

                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != -106617920) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != (126119167 ^ var120));

                                             int var123 = 767700829 ^ var120;
                                             throw new RuntimeException("double");
                                          }

                                          label298:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var120)) {
                                                case 209052060:
                                                   var120 ^= 757253779;
                                                   break label298;
                                                case 706316345:
                                                   break;
                                                case 766781573:
                                                   break label298;
                                                case 2109970783:
                                                default:
                                                   break label438;
                                             }
                                          }

                                          var16 += 840327914 ^ var120;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != -1867311271) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != -1867311271) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != (1253668640 ^ var120));

                                             int var10000 = 198523640 ^ var120;
                                             throw new IllegalAccessException("double");
                                          }

                                          var120 = m1210(var120, 1910552343);

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var120) != 61767022) {
                                                throw null;
                                             }

                                             throw new RuntimeException();
                                          } catch (RuntimeException var113) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var120)) {
                                                case 532066274:
                                                   var120 = 314229930 ^ var120;
                                                   break;
                                                case 1536286299:
                                                   var120 = m1210(var120, 977152669);
                                                   break;
                                                default:
                                                   throw new RuntimeException("Error in hash");
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != -1973384526) {
                                                break label391;
                                             }

                                             var120 = m1210(var120, 189867964);
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != 863561440) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == (765550844 ^ var120)) {
                                    int var129 = 592977754 ^ var120;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == 1808072250
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == (343843912 ^ var120)) {
                                       var129 = 1639916936 ^ var120;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == -2071953798
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == (1427943540 ^ var120)) {
                                          var129 = 1404094127 ^ var120;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == 1772754482
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == (2069100969 ^ var120)) {
                                             var129 = 1440726749 ^ var120;
                                             throw new RuntimeException("double");
                                          }
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != -1592825942) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == (1644506928 ^ var120)) {
                                 int var148 = 2070454252 ^ var120;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == -33782877
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == (1864889893 ^ var120)) {
                                    var148 = 1122636493 ^ var120;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == -789989550
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == (1894633879 ^ var120)) {
                                       var148 = 108141586 ^ var120;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != -745342022) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == (1537603729 ^ var120)) {
                              int var146 = 1802248055 ^ var120;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == 244197234 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == (540212542 ^ var120)) {
                                 var146 = 1817399786 ^ var120;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != -1973384526) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == (1081479486 ^ var120)) {
                           int var142 = 2017851524 ^ var120;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == -496046086 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == (2036585352 ^ var120)) {
                              var142 = 1888430713 ^ var120;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == -632660054 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == (127171936 ^ var120)) {
                                 var142 = 1512415463 ^ var120;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != 1473584073) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != (1346794866 ^ var120));

                  int var141 = 1405887446 ^ var120;
                  throw new IllegalAccessException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != 1101743496) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == (1681966225 ^ var120)) {
                     int var135 = 458573189 ^ var120;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == 1263933323 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == (1072406144 ^ var120)) {
                        var135 = 1365566330 ^ var120;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == -490243997 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == (938846978 ^ var120)) {
                           var135 = 1264083190 ^ var120;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == 69849818 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == (769127714 ^ var120)) {
                              var135 = 1246585595 ^ var120;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == 175764266 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == (1756490180 ^ var120)) {
                                 var135 = 394010855 ^ var120;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == 1973371825
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) == (255976668 ^ var120)) {
                                    var135 = 1149214556 ^ var120;
                                    throw new RuntimeException();
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != 165099272) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != (1825416042 ^ var120));

            int var134 = 1178216749 ^ var120;
            throw new IllegalAccessException("double");
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != 27110098) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != (1471559165 ^ var120));

         int var133 = 756289996 ^ var120;
         throw new IOException("double");
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != -1929046552) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var120) != (1204924669 ^ var120));

      int var128 = 364164928 ^ var120;
      throw new IOException("double");
   }

   private boolean m1191() {
      int var61 = 1778910279;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1346380347) {
         var61 = 1633965330;
         double var9 = Math.toRadians(C274.getYaw(C86.target.getPositionVector()));
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 186820755) {
            var61 = 689170891;
            double var26 = -Math.sin(var9);
            double var11 = var26 * 2.0;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1218399833) {
               var61 = 1739700519;
               double var32 = Math.cos(var9);
               double var13 = var32 * 2.0;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1032702267) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1032702267) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1708719977);

                  throw new IOException("double");
               }

               var61 = 1593317156;
               double var47 = mc.thePlayer.posX;
               double var49 = var47 + var11;
               double var53 = mc.thePlayer.posY;
               double var56 = mc.thePlayer.posZ;
               double var58 = var56 + var13;
               BlockPos var36 = new BlockPos(var49, var53, var58);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -138364638) {
                  WorldClient var38 = mc.theWorld;
                  return var38.getBlockState(var36).getBlock() instanceof BlockLiquid;
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -138364638) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1675385264 ^ var61)) {
            int var10000 = 1247652684 ^ var61;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1346380347 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (677785230 ^ var61)) {
               var10000 = 658917995 ^ var61;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1218399833 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1863453763 ^ var61)) {
                  var10000 = 2142328767 ^ var61;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 186820755 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1371056916 ^ var61)) {
                     var10000 = 563384446 ^ var61;
                     throw new IOException();
                  }
               }
            }
         }
      }
   }

   private static int m1192(Entity var0) {
      int var28 = 1219366085;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1164994090) {
         var28 = 2094338390;
         double var6 = mc.thePlayer.posX;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -425162061) {
            var28 = 802487654;
            double var8 = mc.thePlayer.posZ;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 2124933937) {
               Stream var19 = m1193(var0).stream();
               Comparator var25 = Comparator.comparingDouble(
                  var4 -> {
                     int var13 = 1014152177;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -476717175) {
                        return C245.Point.access$100(var4, var6, var8);
                     } else {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -476717175) {
                           }
                        } while (
                           mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1753144975
                              || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 1827726338
                              || mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != 132657104
                        );

                        throw new IOException();
                     }
                  }
               );
               return C245.Point.access$000((C245.Point)var19.min(var25).get());
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 2124933937) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (252564915 ^ var28)) {
               int var10000 = 27664572 ^ var28;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -425162061 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1667921147 ^ var28)) {
                  var10000 = 1539382715 ^ var28;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1576327178 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1707841566 ^ var28)) {
                     var10000 = 575829921 ^ var28;
                     throw new RuntimeException();
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1164994090) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 2019085977);

         throw new IllegalAccessException("double");
      }
   }

   private static List<C245.Point> m1193(Entity var0) {
      int var85 = 1594376300;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == -129891486) {
         var85 = 1854228598;
         double var11 = radius.getValue();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == 1948926899) {
            label167: {
               label191: {
                  var85 = 1081568348;
                  ArrayList var29 = new ArrayList();
                  ArrayList var13 = var29;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == 62612194) {
                     var85 = 261634539;
                     int var14 = f1420.getValue().intValue();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == 2093076312) {
                        var85 = 320498890;
                        double var15 = var0.posX;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == -1730976176) {
                           var85 = 515481482;
                           double var17 = var0.posZ;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != -171115440) {
                              break label191;
                           }

                           var85 = 51464715;
                           double var58 = var14;
                           double var19 = (Math.PI * 2) / var58;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 411717720) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 411717720) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 541750757);

                              throw new IOException("double");
                           }

                           var85 = 1424929558;
                           int var21 = 0;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == -1485465422) {
                              var85 = 465517585;

                              while (true) {
                                 if (var21 > var14) {
                                    int var104 = 1880180608 ^ var85;
                                    return var13;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != -570826616) {
                                    break label191;
                                 }

                                 var85 = 1149040835 ^ var85;
                                 double var61 = var21;
                                 double var65 = StrictMath.cos(var61 * var19);
                                 double var22 = var11 * var65;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != -31578478) {
                                    break label167;
                                 }

                                 var85 = 1667124109 ^ var85;
                                 double var68 = var21;
                                 double var72 = StrictMath.sin(var68 * var19);
                                 double var24 = var11 * var72;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != -454264071) {
                                    break;
                                 }

                                 var85 = 49536769 ^ var85;
                                 double var74 = var15 + var22;
                                 double var80 = var17 + var24;
                                 C245.Point var57 = new C245.Point(var74, var80, var21);
                                 var13.add(var57);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != -210599183) {
                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != -210599183) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (1045732186 ^ var85)) {
                                          int var10000 = 1841887090 ^ var85;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == -1052907102
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (2033402535 ^ var85)) {
                                             var10000 = 851642645 ^ var85;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }

                                 var85 = 101295650 ^ var85;
                                 var21 += 946337405 ^ var85;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != -1019235359) {
                                    break;
                                 }

                                 var85 = 1614826312 ^ var85;

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var85) != 181184179) {
                                       throw null;
                                    }

                                    throw new RuntimeException();
                                 } catch (RuntimeException var86) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var85)) {
                                       case -1409003822:
                                          var85 = 2096799488 ^ var85;
                                          break;
                                       case -1052907102:
                                          var85 = 1901964270 ^ var85;
                                          break;
                                       default:
                                          throw new IllegalAccessException("Error in hash");
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 1271969489) {
                                       break label167;
                                    }

                                    var85 = m1210(var85, 851782347);
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != -454264071) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (1945045977 ^ var85)) {
                        int var95 = 1727939141 ^ var85;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == -1485465422 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (1062139588 ^ var85)) {
                           var95 = 186879441 ^ var85;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == -1730976176 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (592565291 ^ var85)) {
                              var95 = 1852485911 ^ var85;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == 62612194 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (71038756 ^ var85)) {
                                 var95 = 885112596 ^ var85;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == 1567874187 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (1612817469 ^ var85)
                                    )
                                  {
                                    var95 = 97040247 ^ var85;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == 2093076312
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (892795962 ^ var85)) {
                                       var95 = 29769091 ^ var85;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == -1019235359
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (198897288 ^ var85)) {
                                          var95 = 1016883300 ^ var85;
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
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != -570826616) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (651478668 ^ var85)) {
                     int var105 = 1831366939 ^ var85;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == -171115440 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (571272139 ^ var85)) {
                        var105 = 89607235 ^ var85;
                        throw new IOException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 1271969489) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (470618615 ^ var85)) {
                  int var102 = 1800734801 ^ var85;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == -31578478 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) == (956542514 ^ var85)) {
                     var102 = 1387279614 ^ var85;
                     throw new IOException("double");
                  }
               }
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 1948926899) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 131464730);

            throw new IOException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != -129891486) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var85) != 1290189584);

         throw new RuntimeException("double");
      }
   }

   public float getTargetYaw() {
      int var4 = 1620333036;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) == 77762403) {
         return Float.NaN;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 77762403) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1867752105
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != -1194655719
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var4) != 1165506461
         );

         throw new IllegalAccessException();
      }
   }

   static {
      f1430[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
      f1430[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
      f1430[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
      f1430[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
      f1430[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
      f1430[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
      f1430[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
      f1430[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
      f1430[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
      f1430[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
      f1430[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
      f1430[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
      f1430[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
      f1430[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
      f1430[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
      f1430[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
      f1430[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
      int var51 = 1917881985;
      int var48 = new Random(-2414624825885093827L).nextInt();
      f1427 = -1761999114 ^ var48;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1836813301) {
         var51 = 401067563;
         String var1 = nyepjmxgzo(m1200(), var51);
         C295[] var16 = new C295[4];
         byte var3 = 0;
         String var5 = nyepjmxgzo(m1201(), var51);
         boolean var6 = false;
         C295 var4 = new C295(var5, var6);
         var16[var3] = var4;
         byte var23 = 1;
         String var37 = nyepjmxgzo(m1202(), var51);
         boolean var40 = false;
         C295 var30 = new C295(var37, var40);
         var16[var23] = var30;
         byte var24 = 2;
         String var38 = nyepjmxgzo(m1203(), var51);
         boolean var41 = false;
         C295 var31 = new C295(var38, var41);
         var16[var24] = var31;
         byte var25 = 3;
         String var39 = nyepjmxgzo(m1204(), var51);
         boolean var42 = true;
         C295 var32 = new C295(var39, var42);
         var16[var25] = var32;
         C214 var0 = new C214(var1, var16);
         f1419 = var0;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -1086426792) {
            var51 = 1861045739;
            String var12 = nyepjmxgzo(m1199(), var51);
            C60 var7 = new C60(var12, 2.0, 8.0, 0.5, 0.5);
            radius = var7;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 2003464027) {
               var51 = 482720402;
               String var13 = nyepjmxgzo(m1198(), var51);
               C60 var8 = new C60(var13, 12.0, 16.0, 3.0, 1.0);
               f1420 = var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -433204080) {
                  var51 = 1249092712;
                  String var14 = nyepjmxgzo(m1197(), var51);
                  boolean var21 = true;
                  C295 var9 = new C295(var14, var21);
                  space = var9;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1402807106) {
                     var51 = 2062604113;
                     String var15 = nyepjmxgzo(m1196(), var51);
                     boolean var22 = false;
                     C295 var10 = new C295(var15, var22);
                     auto3rdPerson = var10;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -679036277) {
                        f1423 = 1;
                        return;
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 2003464027) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (197107866 ^ var51)) {
                  int var10000 = 1609146159 ^ var51;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -433204080 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (383890706 ^ var51)) {
                     var10000 = 694889876 ^ var51;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1402807106 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (881035177 ^ var51)) {
                        var10000 = 1055935187 ^ var51;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -679036277 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (294866819 ^ var51)) {
                           var10000 = 249192621 ^ var51;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1086426792) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1989217259);

            throw new IOException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1836813301) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 923300365);

         throw new IllegalAccessException("double");
      }
   }

   public static String nyepjmxgzo(byte[] var0, int var1) {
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
         byte[] var28 = f1429;
         int var35 = f1429.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m1195() {
      return new byte[]{
         109,
         54,
         91,
         122,
         109,
         21,
         60,
         98,
         122,
         40,
         127,
         92,
         127,
         67,
         126,
         71,
         67,
         88,
         41,
         65,
         4,
         59,
         42,
         76,
         10,
         39,
         12,
         121,
         103,
         71,
         19,
         13,
         99,
         67,
         44,
         38,
         35,
         31,
         4,
         109,
         64,
         106,
         24,
         111,
         32,
         107,
         44,
         44,
         40,
         95,
         33,
         114,
         1,
         13,
         127,
         5,
         122,
         10,
         59,
         17,
         19,
         99,
         68,
         126,
         10,
         99,
         18,
         59,
         107,
         120,
         44,
         6,
         11,
         35,
         52,
         24,
         1,
         44,
         5,
         37,
         40,
         101,
         22,
         45,
         7,
         46,
         62,
         71,
         54,
         99,
         34,
         11,
         126,
         46,
         113,
         90,
         32,
         65,
         89,
         60,
         51,
         100,
         110,
         11,
         56,
         92,
         119,
         75,
         52,
         33,
         66,
         62,
         92,
         107,
         59,
         31,
         53,
         48,
         46,
         64,
         62,
         119,
         29,
         122,
         58,
         38,
         91
      };
   }

   private static byte[] m1196() {
      return new byte[]{-95, -7, 109, 9, 91, 80, 8, 39, 75, 116, 77, 76, 73, 66, 72, 5, 119, 13, 24, 82, 54, 91, 28, 27, 60, 101, 56, 59, 86, 27, 33, 83};
   }

   private static byte[] m1197() {
      return new byte[]{
         -94, -5, 111, 17, 93, 73, 14, 36, 75, 111, 78, 7, 75, 8, 78, 27, 113, 79, 24, 0, 53, 121, 30, 20, 58, 125, 62, 43, 86, 85, 34, 84, 87, 31, 28, 102
      };
   }

   private static byte[] m1198() {
      return new byte[]{-89, -15, 105, 29, 95, 74, 8, 59, 72, 114, 71, 26, 72, 2};
   }

   private static byte[] m1199() {
      return new byte[]{-94, -15, 109, 25, 93, 64, 9, 49, 73, 120, 78, 17, 73, 1};
   }

   private static byte[] m1200() {
      return new byte[]{-89, -7, 106, 11, 91, 70, 9, 53, 73, 108, 79, 25, 79, 28, 73, 4, 117, 14};
   }

   private static byte[] m1201() {
      return new byte[]{-89, -7, 106, 15, 91, 70, 9, 51, 73, 121, 79, 30};
   }

   private static byte[] m1202() {
      return new byte[]{-89, -7, 106, 8, 91, 71, 9, 60, 73, 117, 79, 3, 79, 17};
   }

   private static byte[] m1203() {
      return new byte[]{-89, -7, 106, 6, 91, 75, 9, 37, 73, 105, 79, 4, 79, 17, 73, 1};
   }

   private static byte[] m1204() {
      return new byte[]{-89, -7, 106, 9, 91, 77, 9, 58, 73, 104, 79, 31, 79, 26, 73, 30, 117, 7, 29, 16, 53, 105, 28, 23, 63, 116};
   }

   private static byte[] m1205() {
      return new byte[]{-92, -5, 109, 12, 85, 64, 4, 60, 77, 122, 77, 25};
   }

   private static byte[] m1206() {
      return new byte[]{-94, -1, 98, 11, 91, 68, 15, 63, 72, 121, 78, 4, 70, 20};
   }

   private static byte[] m1207() {
      return new byte[]{-86, -8, 104, 8, 95, 72, 4, 57, 67, 101, 78, 29, 78, 30, 76, 19, 118, 13, 16, 17, 55, 104, 24, 18, 50, 119};
   }

   private static byte[] m1208() {
      return new byte[]{-94, -5, 99, 0, 94, 72, 9, 32, 74, 109, 78, 7, 71, 17, 77, 0};
   }

   private static byte[] m1209() {
      return new byte[]{-89, -5, 110, 15, 88, 72, 12, 60, 78, 121, 77, 26};
   }

   private static int m1210(int var0, int var1) {
      return var1 ^ var0;
   }

   private static class Point {
      private final double f2355;
      private final double f2356;
      private final int f2357;
      private static int f2358;
      private transient int f2359;
      private static byte[] f2360 = m2380();
      private static String[] f2361 = new String[15];

      private double m2379(double var1, double var3) {
         int var44 = 1032400007;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -330734535) {
            var44 = 553434379;
            double var32 = this.f2355;
            double var10 = Math.abs(var1 - var32);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 132507737) {
               var44 = 355447822;
               double var35 = this.f2356;
               double var12 = Math.abs(var3 - var35);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1451384720) {
                  double var26 = var10 * var10;
                  double var41 = var12 * var12;
                  return StrictMath.sqrt(var26 + var41);
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1451384720) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (706781877 ^ var44)) {
               int var10000 = 1870203440 ^ var44;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 929548985 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1906428416 ^ var44)) {
                  var10000 = 284789951 ^ var44;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -330734535 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1561689006 ^ var44)) {
                     var10000 = 1576508862 ^ var44;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 132507737 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (665062231 ^ var44)) {
                        var10000 = 17687138 ^ var44;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }

      public double getX() {
         int var5 = 1411825668;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1590296542) {
            return this.f2355;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1590296542) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1820316639
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1571476187
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2119888093
            );

            throw new RuntimeException();
         }
      }

      public double getZ() {
         int var5 = 748144400;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1690187905) {
            return this.f2356;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1348022376) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 720711315
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1690187905
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 449087989
            );

            throw new IllegalAccessException();
         }
      }

      public int getIteration() {
         int var5 = 752360327;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1723915321) {
            return this.f2357;
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1723915321) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 803736506
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -559716991
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1814426072
            );

            throw new IllegalAccessException();
         }
      }

      public Point(double var1, double var3, int var5) {
         this.f2359 = 318607174 ^ f2358;
         this.f2355 = var1;
         this.f2356 = var3;
         this.f2357 = var5;
      }

      static {
         f2361[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
         f2361[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
         f2361[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
         f2361[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
         f2361[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
         f2361[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
         f2361[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
         f2361[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
         f2361[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
         f2361[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
         f2361[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
         f2361[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
         f2361[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
         f2361[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
         f2361[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
         int var3 = new Random(567374651286470545L).nextInt();
         f2358 = 454394049 ^ var3;
      }

      public static String fcyggujpwr(byte[] var0, int var1) {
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
            byte[] var28 = f2360;
            int var35 = f2360.length;
            int var32 = var9 % var35;
            byte var29 = var28[var32];
            byte var25 = (byte)(var23 ^ var29);
            var0[var9] = var25;
            var9++;
         }
      }

      private static byte[] m2380() {
         return new byte[]{
            85,
            8,
            86,
            74,
            39,
            97,
            61,
            34,
            36,
            77,
            10,
            31,
            27,
            45,
            108,
            120,
            85,
            80,
            27,
            81,
            38,
            58,
            70,
            71,
            46,
            30,
            49,
            12,
            37,
            74,
            118,
            59,
            95,
            79,
            108,
            37,
            127,
            60,
            36,
            83,
            31,
            18,
            1,
            46,
            121,
            121,
            34,
            72,
            50,
            114,
            62,
            109,
            27,
            32,
            15
         };
      }
   }
}
