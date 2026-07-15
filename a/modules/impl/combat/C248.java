package a.modules.impl.combat;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.Potion;
import net.minecraft.util.MovingObjectPosition;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C248 extends C72 {
   private static final double f1861 = 9.0;
   private static final int f1862 = 10;
   private static final int f1863 = 10;
   private static final int f1864 = 30;
   private static final int f1865 = 1;
   private static final int f1866 = 8;
   private static final int f1867 = 16;
   private static final int f1868 = 32;
   private final C60 f1869;
   private final C52 f1870;
   private final C60 f1871;
   private final C295 f1872;
   private final C295 f1873;
   private final C295 f1874;
   private final C295 f1875;
   private final C60 f1876;
   private final C60 f1877;
   private final Map<Integer, C248.TargetState> f1878;
   private EntityPlayer f1879;
   private int f1880;
   private boolean f1881;
   private boolean f1882;
   private int f1883;
   private boolean f1884;
   private int f1885;
   private C232 f1886;
   private EntityPlayer f1887;
   private static int f1888;
   private transient int f1889;
   private static byte[] f1890 = m1850();
   private static String[] f1891 = new String[15];

   public C248() {
      C16 var3 = C16.COMBAT;
      super("Hit Select", var3, "Filters unnecessary clicks.");
      int var92 = 1389659512;
      this.f1889 = 1362119577 ^ f1888;
      var92 = m1852(var92, 1246863923);
      var92 = 437239531 ^ var92;
      HashMap var21 = new HashMap();
      this.f1878 = var21;
      var92 = 554619526 ^ var92;
      this.f1883 = -1;
      var92 = 1613106338 ^ var92;
      C41[] var24 = new C41[9];
      C60 var6 = new C60("Pause duration", 500.0, 500.0, 0.0, 50.0);
      this.f1869 = var6;
      var24[0] = var6;
      String[] var69 = new String[]{"Burst", "Criticals"};
      C52 var42 = new C52("Mode", "Burst", var69);
      this.f1870 = var42;
      var24[1] = var42;
      C60 var43 = new C60("Wait for first hit", 0.0, 500.0, 0.0, 50.0);
      this.f1871 = var43;
      var24[2] = var43;
      C295 var44 = new C295("Disable during knockback", false);
      this.f1872 = var44;
      var24[3] = var44;
      C295 var45 = new C295("Only while damaged", false);
      this.f1873 = var45;
      var24[4] = var45;
      C295 var46 = new C295("Use server attack time", false);
      this.f1874 = var46;
      var24[5] = var46;
      C295 var47 = new C295("Fake swing", false);
      this.f1875 = var47;
      var24[6] = var47;
      C60 var48 = new C60("In combat", 100.0, 100.0, 0.0, 1.0);
      this.f1876 = var48;
      var24[7] = var48;
      C60 var49 = new C60("Missed swings", 0.0, 100.0, 0.0, 1.0);
      this.f1877 = var49;
      var24[8] = var49;
      this.addSettings(var24);
      int var10000 = 600183562 ^ var92;
   }

   @Override
   public String getSuffix() {
      int var6 = 452504182;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -674933840) {
         return this.f1870.getMode();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -674933840) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1644484829
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -317629944
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1312175726
         );

         throw new IllegalAccessException();
      }
   }

   @Override
   public void onEnable() {
      int var7 = 1384376913;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1809886582) {
         var7 = 1716925840;
         byte var2 = 0;
         this.f1885 = var2;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 850504835) {
            var7 = 2066316210;
            this.m1849();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -649339501) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -649339501) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 439770044);

               throw new RuntimeException("double");
            }

            var7 = 455344440;
            super.onEnable();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -652211776) {
               return;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 850504835) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (2027217573 ^ var7)) {
            int var10000 = 1316310689 ^ var7;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1809886582 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (671790322 ^ var7)) {
               var10000 = 1428701248 ^ var7;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -652211776 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (927171682 ^ var7)) {
                  var10000 = 1717716224 ^ var7;
                  throw new IOException();
               }
            }
         }
      }
   }

   @Override
   public void onDisable() {
      int var5 = 1363081656;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1980248638) {
         var5 = 2046377321;
         this.m1849();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -808850613) {
            var5 = 675018765;
            super.onDisable();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1105182825) {
               return;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1980248638) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (410501247 ^ var5)) {
            int var10000 = 1712305535 ^ var5;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -808850613 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (792410331 ^ var5)) {
               var10000 = 1217372118 ^ var5;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1105182825 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (811625412 ^ var5)) {
                  var10000 = 737285944 ^ var5;
                  throw new IOException();
               }
            }
         }
      }
   }

   @Override
   public void onTickEvent(C320 var1) {
      int var29;
      label114: {
         label113: {
            var29 = 1186670168;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 903426754) {
               var29 = 1270469254;
               if (!var1.isPre()) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1573819442) {
                     return;
                  }
                  break label114;
               }

               var29 = m1852(var29, 178534554);
               this.m1848();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 149901538) {
                  break label113;
               }

               var29 = 883363214 ^ var29;
               if (this.m1829() == (1975183250 ^ var29)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1378403181) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1378403181) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (1911327235 ^ var29));

                     int var33 = 1962994090 ^ var29;
                     throw new IOException("double");
                  }

                  var29 = 2118846749 ^ var29;
                  this.m1849();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1603236984) {
                     int var10000 = 678259532 ^ var29;
                     return;
                  }
               } else {
                  var29 = 198383991 ^ var29;
                  int var15 = this.f1885;
                  byte var3 = (byte)(2120875748 ^ var29);
                  int var16 = var15 + var3;
                  this.f1885 = var16;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -212863189) {
                     break label114;
                  }

                  var29 = 1684486270 ^ var29;
                  this.m1847();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -797559592) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -797559592) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (1064662413 ^ var29));

                     int var39 = 2091700871 ^ var29;
                     throw new IllegalAccessException("double");
                  }

                  var29 = 1709175249 ^ var29;
                  byte var4 = (byte)(2144417611 ^ var29);
                  EntityPlayer var19 = C400.findTarget(9.0, (boolean)var4);
                  int var25 = this.f1885;
                  this.m1833(var19, var25);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -24528301) {
                     break label114;
                  }

                  var29 = 2075180541 ^ var29;
                  int var21 = this.f1885;
                  this.m1834(var21);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 588010936) {
                     break label113;
                  }

                  var29 = 2045650732 ^ var29;
                  int var23 = this.f1885;
                  this.m1835(var23);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -327324453) {
                     int var38 = 498973961 ^ var29;
                     return;
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -327324453) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (928156137 ^ var29)) {
                  int var34 = 1880922669 ^ var29;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1603236984 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1200467457 ^ var29)) {
                     var34 = 1343812601 ^ var29;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 903426754 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (520741115 ^ var29)) {
                        var34 = 1005043464 ^ var29;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1976448712 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (108217088 ^ var29)) {
                           var34 = 1870855231 ^ var29;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 588010936) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1126006855 ^ var29)) {
               int var40 = 884846132 ^ var29;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 149901538 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1946458376 ^ var29)) {
                  var40 = 584774180 ^ var29;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -24528301) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1462419532 ^ var29)) {
            int var42 = 1302479687 ^ var29;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -212863189 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (774836042 ^ var29)) {
               var42 = 750353982 ^ var29;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 484716057 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (97521691 ^ var29)) {
                  var42 = 1062290154 ^ var29;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1573819442 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (270198106 ^ var29)) {
                     var42 = 1712065043 ^ var29;
                     throw new IOException();
                  }
               }
            }
         }
      }
   }

   @Override
   public void onAttackAttemptEvent(C232 var1) {
      int var100 = 319251945;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -1740951736) {
         label479: {
            label478: {
               label477: {
                  label528: {
                     label475: {
                        label474: {
                           label473: {
                              label472: {
                                 label471: {
                                    label532: {
                                       label499: {
                                          var100 = 1501663814;
                                          label426:
                                          if (var1.isPost()) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -871591374) {
                                                break label477;
                                             }

                                             var100 = 1869364773;
                                             C232 var74 = this.f1886;
                                             if (var1 == var74) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 2070016299) {
                                                   break label478;
                                                }

                                                var100 = 1691362001;
                                                if (this.f1887 != null) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 645994123) {
                                                      break label472;
                                                   }

                                                   var100 = 1483634707;
                                                   EntityPlayer var76 = this.f1887;
                                                   int var93 = this.f1885;
                                                   this.m1843(var76, var93);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1015824230) {
                                                      break label426;
                                                   }

                                                   var100 = 1601645230;
                                                } else {
                                                   var100 = 1601645230;
                                                }
                                             } else {
                                                var100 = m1852(var100, 807081099);
                                             }

                                             this.m1848();
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -71740046) {
                                                int var148 = 2060633562 ^ var100;
                                                return;
                                             }
                                          } else {
                                             label500: {
                                                var100 = 537473433;
                                                this.m1848();
                                                label438:
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 4820169) {
                                                   var100 = 397359235;
                                                   if (!this.m1829()) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -1116093416) {
                                                         return;
                                                      }
                                                      break label500;
                                                   }

                                                   var100 = 1627024732;
                                                   C248.ClickType var8 = this.m1830(var1);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 131295971) {
                                                      break label500;
                                                   }

                                                   var100 = 617818748;
                                                   C248.ClickType var59 = C248.ClickType.BLOCK_INTERACTION;
                                                   if (var8 == var59) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 647582689) {
                                                         return;
                                                      }
                                                      break label474;
                                                   }

                                                   label463:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var100)) {
                                                         case 123274883:
                                                            var100 = 1127745386;
                                                            break label463;
                                                         case 195551563:
                                                         default:
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1228859926) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 217117494);

                                                            throw new RuntimeException("double");
                                                         case 262012331:
                                                            break;
                                                         case 2097293669:
                                                            break label463;
                                                      }
                                                   }

                                                   C248.ClickType var60 = C248.ClickType.MISSED_SWING;
                                                   if (var8 == var60) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 432028498) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 432028498) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != (608433642 ^ var100));

                                                         int var134 = 306351969 ^ var100;
                                                         throw new IllegalAccessException("double");
                                                      }

                                                      var100 ^= 1755791421;
                                                      double var50 = this.f1877.getValue();
                                                      double var88 = Math.random();
                                                      double var90 = var88 * 100.0;
                                                      if (shouldCancel(var50, var90) == (731858775 ^ var100)) {
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var100)) {
                                                               case 75805095:
                                                                  int var133 = 564725029 ^ var100;
                                                                  return;
                                                               case 136162519:
                                                               default:
                                                                  break label479;
                                                               case 715406353:
                                                                  return;
                                                               case 1934687543:
                                                            }
                                                         }
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1559902905) {
                                                         var100 = 846406689 ^ var100;
                                                         this.m1831(var1);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -815588432) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -815588432) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != (1336790351 ^ var100));

                                                            int var131 = 182697324 ^ var100;
                                                            throw new IOException("double");
                                                         }

                                                         int var130 = 333062404 ^ var100;
                                                         return;
                                                      }
                                                      break label473;
                                                   }

                                                   var100 = m1852(var100, 519498141);
                                                   Entity var22 = var1.getTargetEntity();
                                                   byte var5 = (byte)(1573842678 ^ var100);
                                                   EntityPlayer var9 = C400.asValidPlayer(var22, 9.0, (boolean)var5);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -294160454) {
                                                      break label499;
                                                   }

                                                   var100 ^= 1808623210;
                                                   if (var9 == null) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -1340324631) {
                                                         int var125 = 1625008672 ^ var100;
                                                         return;
                                                      }
                                                      break label475;
                                                   }

                                                   label455:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var100)) {
                                                         case 145157811:
                                                            var100 ^= 867597999;
                                                         case 499440706:
                                                            break label455;
                                                         case 1060043992:
                                                         default:
                                                            break label499;
                                                         case 1790104449:
                                                      }
                                                   }

                                                   int var77 = this.f1885;
                                                   this.m1833(var9, var77);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 766488976) {
                                                      break label532;
                                                   }

                                                   var100 ^= 291429715;
                                                   int var79 = this.f1885;
                                                   C248.TargetState var10 = this.m1846(var9, var79);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1487316216) {
                                                      break label471;
                                                   }

                                                   var100 = 1207503351 ^ var100;
                                                   int var81 = this.f1885;
                                                   int var11 = this.m1836(var10, var81);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1735322446) {
                                                      break label472;
                                                   }

                                                   byte var46;
                                                   label494: {
                                                      var100 = 1238062974 ^ var100;
                                                      byte var66 = (byte)(450459113 ^ var100);
                                                      if ((var11 & var66) == (450459112 ^ var100)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -691294400) {
                                                            break label473;
                                                         }

                                                         var100 ^= 1101883097;
                                                         byte var67 = (byte)(1534333729 ^ var100);
                                                         if ((var11 & var67) == (1534333745 ^ var100)) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -610231926) {
                                                               break label474;
                                                            }

                                                            var100 ^= 460077326;
                                                            byte var94 = (byte)(-1075325488 ^ var100);
                                                            int var83 = var11 & var94;
                                                            int var96 = this.f1885;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 12669434) {
                                                               break label532;
                                                            }

                                                            var100 ^= 1435274094;
                                                            if (this.m1842(var10, var83, var96) == (362062161 ^ var100)) {
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var100)) {
                                                                     case 164621592:
                                                                        var100 ^= 1256066415;
                                                                     case 1280398762:
                                                                        var46 = (byte)(1598729278 ^ var100);
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -95067662) {
                                                                           break label528;
                                                                        }

                                                                        var100 ^= 80701188;
                                                                        break label494;
                                                                     case 1165682685:
                                                                        break;
                                                                     case 1358766212:
                                                                     default:
                                                                        break label475;
                                                                  }
                                                               }
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1398470008) {
                                                               break label478;
                                                            }

                                                            var100 = 38608990 ^ var100;
                                                         } else {
                                                            var100 = 1286443582 ^ var100;
                                                         }
                                                      } else {
                                                         var100 = 218166503 ^ var100;
                                                      }

                                                      var46 = (byte)(400130318 ^ var100);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1093924744) {
                                                         break label438;
                                                      }

                                                      var100 = m1852(var100, 1967790360);

                                                      try {
                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var100) != 251499583) {
                                                            throw null;
                                                         }

                                                         throw new IllegalAccessException();
                                                      } catch (IllegalAccessException var101) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var100)) {
                                                            case 345817275:
                                                               var100 = m1852(var100, 1486934957);
                                                               break;
                                                            case 368852464:
                                                               var100 = m1852(var100, 948751364);
                                                               break;
                                                            default:
                                                               throw new IllegalAccessException("Error in hash");
                                                         }
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -778412591) {
                                                         break label479;
                                                      }

                                                      label433:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var100)) {
                                                            case 12802187:
                                                               var100 ^= 1639350400;
                                                            case 380264962:
                                                               break label433;
                                                            case 1194679316:
                                                            default:
                                                               break label474;
                                                            case 1674573364:
                                                         }
                                                      }
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -600942126) {
                                                      var100 = 811798305 ^ var100;
                                                      if (var46 != (1810285595 ^ var100)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 1597382875) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 1597382875) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != (1811018609 ^ var100));

                                                            int var114 = 1667959811 ^ var100;
                                                            throw new RuntimeException("double");
                                                         }

                                                         var100 = 567782682 ^ var100;
                                                         double var40 = this.f1876.getValue();
                                                         double var84 = Math.random();
                                                         double var86 = var84 * 100.0;
                                                         if (shouldCancel(var40, var86) != (1244752129 ^ var100)) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1368082442) {
                                                               var100 ^= 658849304;
                                                               this.m1831(var1);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1805826251) {
                                                                  int var113 = 2014568557 ^ var100;
                                                                  return;
                                                               }
                                                            }
                                                            break label528;
                                                         }

                                                         label379:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var100)) {
                                                               case 264237376:
                                                                  var100 ^= 1861316751;
                                                                  break label379;
                                                               case 615206564:
                                                                  break;
                                                               case 717774108:
                                                               default:
                                                                  break label528;
                                                               case 1196097912:
                                                                  break label379;
                                                            }
                                                         }
                                                      } else {
                                                         var100 = m1852(var100, 1327947157);
                                                      }

                                                      this.f1886 = var1;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 637586545) {
                                                         var100 = 1762507049 ^ var100;
                                                         this.f1887 = var9;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1852638522) {
                                                            int var115 = 151014839 ^ var100;
                                                            return;
                                                         }
                                                         break label477;
                                                      }
                                                      break label473;
                                                   }
                                                   break label471;
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 4820169) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1109425027 ^ var100)) {
                                                      int var116 = 1984805370 ^ var100;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -1093924744
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (569602315 ^ var100)) {
                                                         var116 = 913599802 ^ var100;
                                                         throw new RuntimeException("double");
                                                      }
                                                   }
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1015824230) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (31274293 ^ var100)) {
                                                int var143 = 210000554 ^ var100;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -1116093416
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (381492635 ^ var100)) {
                                                   var143 = 1420275130 ^ var100;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 368852464
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1924298437 ^ var100)) {
                                                      var143 = 172534244 ^ var100;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 131295971
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (151130984 ^ var100)) {
                                                         var143 = 844486914 ^ var100;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -71740046
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1811613417 ^ var100)) {
                                                            var143 = 1228236163 ^ var100;
                                                            throw new IOException("double");
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }

                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -294160454) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != (728179527 ^ var100));

                                       int var126 = 687276616 ^ var100;
                                       throw new IOException("double");
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 766488976) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (337844971 ^ var100)) {
                                          int var121 = 2054262193 ^ var100;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 345817275
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1991997229 ^ var100)) {
                                             var121 = 181814331 ^ var100;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 12669434
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1113358859 ^ var100)) {
                                                var121 = 1250293348 ^ var100;
                                                throw new RuntimeException("double");
                                             }
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1487316216) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1044710429 ^ var100)) {
                                       int var118 = 1142275894 ^ var100;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -600942126
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (793513971 ^ var100)) {
                                          var118 = 46948682 ^ var100;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -1422017632
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (312078473 ^ var100)) {
                                             var118 = 1146895510 ^ var100;
                                             throw new RuntimeException("double");
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1735322446) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (251038625 ^ var100)) {
                                    int var137 = 1046575943 ^ var100;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 645994123
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (820437266 ^ var100)) {
                                       var137 = 1128695781 ^ var100;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 758086561
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (486727933 ^ var100)) {
                                          var137 = 605721184 ^ var100;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -691294400) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (145255071 ^ var100)) {
                                 int var127 = 1576712229 ^ var100;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 637586545
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (2068886294 ^ var100)) {
                                    var127 = 1155526721 ^ var100;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1559902905
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1775110016 ^ var100)) {
                                       var127 = 174994031 ^ var100;
                                       throw new IllegalAccessException("double");
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -610231926) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (141774753 ^ var100)) {
                              int var135 = 1548457558 ^ var100;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 647582689 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1165983755 ^ var100)) {
                                 var135 = 779615837 ^ var100;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1340324631) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != (1043597156 ^ var100));

                     int var124 = 1828357231 ^ var100;
                     throw new RuntimeException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 1805826251) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1033896429 ^ var100)) {
                        int var10000 = 1122549168 ^ var100;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -95067662 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (763037479 ^ var100)) {
                           var10000 = 474396949 ^ var100;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1370624912 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (864032034 ^ var100)) {
                              var10000 = 1429260829 ^ var100;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1368082442 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1798183676 ^ var100)
                                 )
                               {
                                 var10000 = 1875043415 ^ var100;
                                 throw new RuntimeException();
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -871591374) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (101339254 ^ var100)) {
                     int var149 = 1923119614 ^ var100;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1852638522 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1343399872 ^ var100)) {
                        var149 = 1219707878 ^ var100;
                        throw new IOException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -492693445) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1251266632 ^ var100)) {
                  int var140 = 449134213 ^ var100;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -1398470008 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1107381905 ^ var100)) {
                     var140 = 919963703 ^ var100;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 2070016299 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (255729857 ^ var100)) {
                        var140 = 496284564 ^ var100;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -778412591) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != (508124101 ^ var100));

         int var132 = 343010496 ^ var100;
         throw new IllegalAccessException("double");
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 644835458) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 1777926685
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1740951736
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 1921854952
         );

         throw new IllegalAccessException("double");
      }
   }

   static int msToTicks(double var0) {
      int var17;
      label133: {
         label126: {
            var17 = 104198677;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 833589416) {
               var17 = 230518240;
               if (!(var0 <= 0.0)) {
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                        case 178194783:
                           var17 = 2028538053;
                        case 1007020045:
                           int var26 = (int)Math.ceil(var0 / 50.0);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -951564757) {
                              int var25 = 1293586613 ^ var17;
                              return var26;
                           }
                           break label126;
                        case 764340560:
                        default:
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1537647282) {
                              }
                           } while (
                              mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1149694889
                                 || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1348680831
                                 || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 585403810
                           );

                           throw new IOException("double");
                        case 1730640578:
                     }
                  }
               }

               label106:
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1844145920) {
                  var17 = 1292274602;
                  byte var13 = 0;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1748262226) {
                     break label133;
                  }

                  label116:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                        case 87876511:
                           var17 = 356671902;
                        case 269122221:
                           break label116;
                        case 1403215781:
                        default:
                           break label106;
                        case 2071189598:
                     }
                  }

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17) != 154175584) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var18) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var17)) {
                        case -1441592080:
                           var17 ^= 1673669248;
                           break;
                        case 1537647282:
                           var17 ^= 1039441736;
                           break;
                        default:
                           throw new IOException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1274914573) {
                     break label133;
                  }

                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                        case 93906698:
                           int var20 = 1131664238 ^ var17;
                           return var13;
                        case 352407529:
                           return var13;
                        case 774918923:
                        default:
                           break label126;
                        case 1066662545:
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1844145920) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1988081036 ^ var17)) {
                  int var10000 = 1894707212 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 833589416 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (518911114 ^ var17)) {
                     var10000 = 1002024330 ^ var17;
                     throw new RuntimeException();
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -951564757) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != (1746175915 ^ var17));

         int var24 = 498919547 ^ var17;
         throw new RuntimeException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1274914573) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1843889059 ^ var17)) {
            int var21 = 1243891216 ^ var17;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1441592080 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (2814929 ^ var17)) {
               var21 = 1000195691 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1748262226 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (2145216556 ^ var17)) {
                  var21 = 1526627546 ^ var17;
                  throw new IOException("double");
               }
            }
         }
      }
   }

   static boolean shouldCancel(double var0, double var2) {
      int var23 = 1034510714;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -313848879) {
         var23 = 45220249;
         if (var0 <= 0.0) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 361761992) {
               return false;
            }
         } else {
            var23 = m1852(var23, 1848260874);
            double var37;
            if (((var37 = var0 - 100.0) == 0.0 ? 0 : (var37 < 0.0 ? -1 : 1)) >= (1821915283 ^ var23)) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 1690420379) {
                  var23 = 900275752 ^ var23;
                  return (boolean)((byte)(1496393402 ^ var23));
               }
            } else {
               label130: {
                  label114:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23)) {
                        case 40272132:
                           var23 ^= 1969824598;
                        case 502491236:
                           double var38;
                           if (((var38 = var2 - var0) == 0.0 ? 0 : (var38 < 0.0 ? -1 : 1)) >= (435231685 ^ var23)) {
                              var23 = m1852(var23, 1713704094);
                              byte var39 = (byte)(2144606043 ^ var23);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -23020837) {
                                 int var31 = 583543743 ^ var23;
                                 return (boolean)var39;
                              }
                              break label114;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -813113816) {
                              break label130;
                           }

                           var23 ^= 1870710019;
                           byte var15 = (byte)(1987174087 ^ var23);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -1282476493) {
                              var23 = m1852(var23, 766244143);

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var23) != 32960201) {
                                    throw null;
                                 }

                                 throw new IllegalAccessException();
                              } catch (IllegalAccessException var24) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var23)) {
                                    case -1905244213:
                                       var23 = 1035834294 ^ var23;
                                       break;
                                    case -556703926:
                                       var23 = 396996774 ^ var23;
                                       break;
                                    default:
                                       throw new IllegalAccessException("Error in hash");
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 1671223930) {
                                 m1852(var23, 292530091);
                                 return (boolean)var15;
                              }
                              break label114;
                           }
                        case 42012752:
                        default:
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -1282476493) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != (180866147 ^ var23));

                           int var10000 = 970502187 ^ var23;
                           throw new IOException("double");
                        case 663646171:
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -23020837) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (2101416173 ^ var23)) {
                        int var29 = 2113084607 ^ var23;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 1671223930 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (2102239964 ^ var23)) {
                           var29 = 1379167983 ^ var23;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 361761992) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (403125307 ^ var23)) {
               int var32 = 2031835086 ^ var23;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == 1690420379 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1745395340 ^ var23)) {
                  var32 = 1112043428 ^ var23;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -813113816 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (245860145 ^ var23)) {
                     var32 = 1770936326 ^ var23;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -913754662 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (1267878120 ^ var23)) {
                        var32 = 1894326874 ^ var23;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == -387848414 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) == (2090884 ^ var23)) {
                           var32 = 1797047976 ^ var23;
                           throw new IOException();
                        }
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -556703926) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 607816502
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != -313848879
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var23) != 251457566
         );

         throw new IllegalAccessException("double");
      }
   }

   static boolean isWindowActive(int var0, int var1) {
      int var8;
      var8 = 1473113495;
      label91:
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1099993926) {
         var8 = 1108140931;
         if (var0 >= 0) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 275192858) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 275192858) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 571754773
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 519896497
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 509433782
               );

               throw new RuntimeException("double");
            }

            var8 = 724833314;
            if (var1 < var0) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1503699217) {
                  break label91;
               }

               var8 = 1855499554;
               byte var5 = 1;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1959094547) {
                  break label91;
               }

               var8 = 601857974;

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var8) != 92366511) {
                     throw null;
                  }

                  throw new RuntimeException();
               } catch (RuntimeException var9) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var8)) {
                     case -1653411957:
                        var8 = 1103792547;
                        break;
                     case 519896497:
                        var8 = 297487332;
                        break;
                     default:
                        throw new RuntimeException("Error in hash");
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1915068640) {
                  break label91;
               }

               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var8)) {
                     case 39514802:
                        int var10000 = 843922654 ^ var8;
                        return (boolean)var5;
                     case 590122221:
                        return (boolean)var5;
                     case 1104291114:
                     default:
                        break label91;
                     case 1313755742:
                  }
               }
            }

            var8 = 1052535425;
         } else {
            var8 = 1052535425;
         }

         byte var19 = (byte)(1052535425 ^ var8);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -169651191) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -169651191) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != (1560762118 ^ var8));

            int var18 = 1103109167 ^ var8;
            throw new RuntimeException("double");
         }

         int var17 = 491396539 ^ var8;
         return (boolean)var19;
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1915068640) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1397321896 ^ var8)) {
            int var13 = 1391883917 ^ var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1503699217 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1172191122 ^ var8)) {
               var13 = 1373171417 ^ var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1099993926 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (109609472 ^ var8)) {
                  var13 = 64837556 ^ var8;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1959094547 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (604304702 ^ var8)) {
                     var13 = 109542264 ^ var8;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   static boolean isCooldownActive(int var0, int var1, int var2) {
      int var11 = 1885423042;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -2096484845) {
         label138: {
            label144: {
               var11 = 933888638;
               if (var0 >= 0) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1118825487) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1118825487) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1586218690
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1248695930
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 508602927
                     );

                     throw new IllegalAccessException("double");
                  }

                  var11 = 87491346;
                  int var6 = var1 - var0;
                  if (var6 < var2) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 699930768) {
                        break label138;
                     }

                     var11 = 976556191;
                     byte var7 = 1;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -777485063) {
                        break label138;
                     }

                     label101:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
                           case 13036033:
                              var11 = 1229828815;
                              break label101;
                           case 311042789:
                              break;
                           case 1126899367:
                           default:
                              break label138;
                           case 1266313145:
                              break label101;
                        }
                     }

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11) != 235324220) {
                           throw null;
                        }

                        throw new IllegalAccessException();
                     } catch (IllegalAccessException var12) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var11)) {
                           case -1491321454:
                              var11 ^= 358949743;
                              break;
                           case 1248695930:
                              var11 = m1852(var11, 147527186);
                              break;
                           default:
                              throw new IllegalAccessException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 204809962) {
                        int var15 = 1542994076 ^ var11;
                        return (boolean)var7;
                     }
                     break label144;
                  }

                  label112:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
                        case 82024407:
                           var11 = 1497612424;
                        case 218083816:
                           break label112;
                        case 393966479:
                           break;
                        case 811244877:
                        default:
                           break label144;
                     }
                  }
               } else {
                  var11 = 1497612424;
               }

               byte var20 = (byte)(1497612424 ^ var11);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -904002494) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -904002494) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != (1423933867 ^ var11));

                  int var19 = 340135312 ^ var11;
                  throw new IOException("double");
               }

               int var18 = 1128094921 ^ var11;
               return (boolean)var20;
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 204809962) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != (672629294 ^ var11));

            int var10000 = 1036137555 ^ var11;
            throw new IOException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 699930768) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (390274280 ^ var11)) {
               int var16 = 1264205073 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -777485063 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (412272813 ^ var11)) {
                  var16 = 1311302100 ^ var11;
                  throw new RuntimeException();
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -2096484845) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1901855708);

         throw new IllegalAccessException("double");
      }
   }

   private boolean m1829() {
      int var11;
      label121: {
         label128: {
            var11 = 943191753;
            label118:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1044400567) {
               var11 = 1495184748;
               if (mc.theWorld != null) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -923423902) {
                     break label121;
                  }

                  var11 = 766535139;
                  if (mc.thePlayer != null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1837313817) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1837313817) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 2084847654);

                        throw new IOException("double");
                     }

                     var11 = 1161298973;
                     if (!mc.thePlayer.isDead) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 700457194) {
                           break label128;
                        }

                        var11 = 1709168322;
                        byte var8 = 1;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 788444691) {
                           label104:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
                                 case 90297800:
                                    var11 = 1318441254;
                                    break label104;
                                 case 849307207:
                                    break;
                                 case 1602621708:
                                    break label104;
                                 case 1884121327:
                                 default:
                                    break label121;
                              }
                           }

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11) != 138546092) {
                                 throw null;
                              }

                              throw new IllegalAccessException();
                           } catch (IllegalAccessException var12) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var11)) {
                                 case -1840398992:
                                    var11 ^= 1920786750;
                                    break;
                                 case 1957595442:
                                    var11 = m1852(var11, 782272438);
                                    break;
                                 default:
                                    throw new IllegalAccessException("Error in hash");
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 27964547) {
                              int var17 = 237093441 ^ var11;
                              return (boolean)var8;
                           }
                        }
                        break label118;
                     }

                     var11 = m1852(var11, 2002038481);
                  } else {
                     var11 = 845982412;
                  }
               } else {
                  var11 = 845982412;
               }

               byte var23 = (byte)(845982412 ^ var11);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1822075295) {
                  int var22 = 1551384093 ^ var11;
                  return (boolean)var23;
               }
               break label128;
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1044400567) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1429361220 ^ var11)) {
                  int var10000 = 737304953 ^ var11;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 788444691 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1796713922 ^ var11)) {
                     var10000 = 1482062318 ^ var11;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 27964547 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (256791894 ^ var11)) {
                        var10000 = 607869700 ^ var11;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1822075295) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1845929407 ^ var11)) {
               int var19 = 168668658 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 700457194 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1740329929 ^ var11)) {
                  var19 = 1352772256 ^ var11;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1840398992 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1986070113 ^ var11)) {
                     var19 = 342793058 ^ var11;
                     throw new IOException();
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -923423902) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != (2047839700 ^ var11));

      int var18 = 1497442359 ^ var11;
      throw new IllegalAccessException("double");
   }

   private C248.ClickType m1830(C232 var1) {
      int var21 = 592515168;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 445154049) {
         var21 = 1436338428;
         MovingObjectPosition var5 = var1.getHitResult();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -1394194462) {
            label163: {
               label185: {
                  label174: {
                     var21 = 1818267349;
                     C232.Source var8 = var1.getSource();
                     C232.Source var3 = C232.Source.CLICK;
                     if (var8 == var3) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1661236907) {
                           break label185;
                        }

                        var21 = 57207292;
                        if (var5 != null) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 457658336) {
                              break label163;
                           }

                           var21 = 103486890;
                           MovingObjectPosition.MovingObjectType var11 = var5.typeOfHit;
                           MovingObjectPosition.MovingObjectType var17 = MovingObjectPosition.MovingObjectType.BLOCK;
                           if (var11 == var17) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 827895120) {
                                 return C248.ClickType.BLOCK_INTERACTION;
                              }

                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 827895120) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1235059617);

                              throw new IOException("double");
                           }

                           label156:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21)) {
                                 case 97018468:
                                    var21 = 2052728912;
                                 case 283826874:
                                    break label156;
                                 case 2062328217:
                                    break;
                                 case 2069072476:
                                 default:
                                    break label174;
                              }
                           }
                        } else {
                           var21 = m1852(var21, 2033369516);
                        }
                     } else {
                        var21 = 2052728912;
                     }

                     Entity var14 = var1.getTargetEntity();
                     byte var4 = (byte)(2052728913 ^ var21);
                     if (C400.asValidPlayer(var14, 9.0, (boolean)var4) != null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -758037885) {
                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -758037885) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1316305362 ^ var21)) {
                                 int var36 = 36135443 ^ var21;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -290288887 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (459555739 ^ var21)) {
                                    var36 = 628751923 ^ var21;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -548556392
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (864473660 ^ var21)) {
                                       var36 = 1023446710 ^ var21;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }
                        }

                        var21 = 826817111 ^ var21;
                        C248.ClickType var39 = C248.ClickType.VALID_HIT;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1485869114) {
                           break label185;
                        }

                        var21 = 1992573798 ^ var21;

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21) != 131006589) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var22) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var21)) {
                              case -290288887:
                                 var21 = 814473709 ^ var21;
                                 break;
                              case -206791071:
                                 var21 = 858268480 ^ var21;
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1793950816) {
                           break label163;
                        }

                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21)) {
                              case 166038354:
                                 int var29 = 1160626881 ^ var21;
                                 return var39;
                              case 1585641719:
                              default:
                                 break label185;
                              case 1808141839:
                                 return var39;
                              case 1859548481:
                           }
                        }
                     }

                     var21 = m1852(var21, 1561182328);
                     C248.ClickType var16 = C248.ClickType.MISSED_SWING;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 985612609) {
                        int var28 = 1864866405 ^ var21;
                        return var16;
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 985612609) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != (224416716 ^ var21));

                  int var27 = 1268235647 ^ var21;
                  throw new IOException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1132696170) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1568515895 ^ var21)) {
                     int var32 = 967843039 ^ var21;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1661236907 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1738439079 ^ var21)) {
                        var32 = 1828195573 ^ var21;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1485869114 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1761826046 ^ var21)) {
                           var32 = 1445888602 ^ var21;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -206791071 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (948505578 ^ var21)) {
                              var32 = 1808502147 ^ var21;
                              throw new IOException();
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 457658336) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (2128105446 ^ var21)) {
                  int var30 = 46641986 ^ var21;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1793950816 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1146851151 ^ var21)) {
                     var30 = 1898131756 ^ var21;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -1394194462) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1811071730 ^ var21)) {
            int var10000 = 1902739504 ^ var21;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 445154049 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1360590547 ^ var21)) {
               var10000 = 517386010 ^ var21;
               throw new IOException("double");
            }
         }
      }
   }

   private void m1831(C232 var1) {
      int var11;
      label81: {
         var11 = 164279936;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1314239488) {
            var11 = 2029224202;
            if (this.f1875.isEnabled()) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -946075565) {
                  break label81;
               }

               var11 = 2011117788;
               if (this.m1829()) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1090926877) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1090926877) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 793042450);

                     throw new IllegalAccessException("double");
                  }

                  var11 = 28526519;
                  this.m1832();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 228212152) {
                     break label81;
                  }

                  var11 = 1868257149;
               } else {
                  label70:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
                        case 138414581:
                           var11 = 1868257149;
                           break label70;
                        case 197938505:
                           break;
                        case 459494461:
                        default:
                           break label81;
                        case 587390730:
                           break label70;
                     }
                  }
               }
            } else {
               var11 = m1852(var11, 396940919);
            }

            var1.cancel();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 2061155307) {
               int var16 = 1892539497 ^ var11;
               return;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 2061155307) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (41547884 ^ var11)) {
               int var13 = 1491546728 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -55289696 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (956530181 ^ var11)) {
                  var13 = 559759527 ^ var11;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1314239488 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1431871994 ^ var11)) {
                     var13 = 233383029 ^ var11;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -946075565) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (817377574 ^ var11)) {
            int var10000 = 714478929 ^ var11;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 228212152 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1264962176 ^ var11)) {
               var10000 = 708330640 ^ var11;
               throw new IOException("double");
            }
         }
      }
   }

   private void m1832() {
      int var56;
      label266: {
         label265: {
            label264: {
               label263: {
                  label275: {
                     var56 = 953266916;
                     label240:
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -963799263) {
                        var56 = 281760552;
                        EntityPlayerSP var6 = mc.thePlayer;
                        Potion var2 = Potion.digSpeed;
                        int var9;
                        if (var6.isPotionActive(var2)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -2040882880) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -584269229) {
                                 }
                              } while (
                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 1635187575
                                    || mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -2040882880
                                    || mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 1702926404
                              );

                              throw new IllegalAccessException("double");
                           }

                           var56 = 643650935;
                           byte var8 = 6;
                           byte var27 = 1;
                           EntityPlayerSP var37 = mc.thePlayer;
                           Potion var4 = Potion.digSpeed;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 854240185) {
                              break label265;
                           }

                           var56 = 144892022;
                           int var39 = var37.getActivePotionEffect(var4).getAmplifier();
                           int var28 = var27 + var39;
                           var9 = var8 - var28;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 1159136176) {
                              break label275;
                           }

                           label247:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var56)) {
                                 case 12294726:
                                    var56 = 783762902;
                                 case 397140738:
                                    break label247;
                                 case 1154734527:
                                    break;
                                 case 1815833369:
                                 default:
                                    break label263;
                              }
                           }

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var56) != 176372217) {
                                 throw null;
                              }

                              throw new IOException();
                           } catch (IOException var50) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var56)) {
                                 case -1944174360:
                                    var56 ^= 937574071;
                                    break;
                                 case 1975135921:
                                    var56 ^= 148288380;
                                    break;
                                 default:
                                    throw new IllegalAccessException("Error in hash");
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 856667473) {
                              break label275;
                           }

                           var56 = 605065883 ^ var56;
                        } else {
                           var56 = m1852(var56, 625037305);
                           EntityPlayerSP var24 = mc.thePlayer;
                           Potion var33 = Potion.digSlowdown;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -1403984247) {
                              break label240;
                           }

                           var56 = 2135737493 ^ var56;
                           if (var24.isPotionActive(var33) != (1254545476 ^ var56)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 1446429218) {
                                 break label264;
                              }

                              var56 ^= 1230733861;
                              byte var26 = (byte)(60643943 ^ var56);
                              byte var34 = (byte)(60643936 ^ var56);
                              EntityPlayerSP var42 = mc.thePlayer;
                              Potion var46 = Potion.digSlowdown;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 485151496) {
                                 break label275;
                              }

                              var56 = 386339058 ^ var56;
                              int var44 = var42.getActivePotionEffect(var46).getAmplifier();
                              int var35 = var34 + var44;
                              byte var45 = (byte)(345655953 ^ var56);
                              int var36 = var35 * var45;
                              var9 = var26 + var36;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -1529719656) {
                                 break label266;
                              }

                              var56 = 635317800 ^ var56;

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var56) != 259306094) {
                                    throw null;
                                 }

                                 throw new RuntimeException();
                              } catch (RuntimeException var51) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var56)) {
                                    case -1977408039:
                                       var56 = 636725707 ^ var56;
                                       break;
                                    case 62526633:
                                       var56 = 885034981 ^ var56;
                                       break;
                                    default:
                                       throw new IOException("Error in hash");
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -1514247296) {
                                 break label275;
                              }

                              var56 = m1852(var56, 382118209);
                           } else {
                              label255:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var56)) {
                                    case 14748101:
                                       var56 ^= 672379941;
                                    case 439615108:
                                       break label255;
                                    case 574954045:
                                       break;
                                    case 777951206:
                                    default:
                                       break label275;
                                 }
                              }

                              var9 = (byte)(1658154087 ^ var56);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 380330763) {
                                 break label263;
                              }

                              var56 = 1621362768 ^ var56;
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 327885192) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 327885192) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != (438687430 ^ var56));

                           int var73 = 1029412086 ^ var56;
                           throw new IOException("double");
                        }

                        var56 = 1113205731 ^ var56;
                        if (mc.thePlayer.isSwingInProgress != (1076580306 ^ var56)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 22707858) {
                              break label266;
                           }

                           var56 ^= 1885472831;
                           int var15 = mc.thePlayer.swingProgressInt;
                           byte var40 = (byte)(810108911 ^ var56);
                           int var30 = var9 / var40;
                           if (var15 < var30) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -2109063319) {
                                 break label266;
                              }

                              var56 = 118105195 ^ var56;
                              if (mc.thePlayer.swingProgressInt >= (927163270 ^ var56)) {
                                 int var63 = 1290206156 ^ var56;
                                 return;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -1172628431) {
                                 break label263;
                              }

                              var56 ^= 1901046891;
                           } else {
                              var56 = m1852(var56, 1984268288);
                           }
                        } else {
                           var56 = 103252031 ^ var56;
                        }

                        EntityPlayerSP var20 = mc.thePlayer;
                        byte var31 = (byte)(-1175244782 ^ var56);
                        var20.swingProgressInt = var31;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 812023658) {
                           var56 = 1448780812 ^ var56;
                           EntityPlayerSP var22 = mc.thePlayer;
                           byte var32 = (byte)(274099168 ^ var56);
                           var22.isSwingInProgress = (boolean)var32;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -2102173944) {
                              int var72 = 1811149739 ^ var56;
                              return;
                           }
                           break label265;
                        }
                        break label264;
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -963799263) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (2094348504 ^ var56)) {
                           int var76 = 1525710898 ^ var56;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -1403984247 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (494974113 ^ var56)) {
                              var76 = 784962879 ^ var56;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 485151496) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1483581568 ^ var56)) {
                        int var10000 = 1915183172 ^ var56;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 1975135921 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (862586944 ^ var56)) {
                           var10000 = 747027077 ^ var56;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -1514247296 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1992050307 ^ var56)) {
                              var10000 = 363275049 ^ var56;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 856667473 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (2026724767 ^ var56)) {
                                 var10000 = 1891255973 ^ var56;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 62526633 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1178675848 ^ var56)) {
                                    var10000 = 496492561 ^ var56;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 1159136176
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (15113338 ^ var56)) {
                                       var10000 = 1073696405 ^ var56;
                                       throw new IllegalAccessException();
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -1172628431) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (374405394 ^ var56)) {
                     int var74 = 1901168904 ^ var56;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 380330763 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (20818337 ^ var56)) {
                        var74 = 780593134 ^ var56;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 812023658) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1611888535 ^ var56)) {
                  int var67 = 562385253 ^ var56;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -1977408039 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1913984225 ^ var56)) {
                     var67 = 1000922214 ^ var56;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 1446429218 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (2146127153 ^ var56)) {
                        var67 = 1771674189 ^ var56;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 854240185) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (362471317 ^ var56)) {
               int var70 = 1842810342 ^ var56;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -2102173944 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (989443185 ^ var56)) {
                  var70 = 606645607 ^ var56;
                  throw new IOException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -1529719656) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1855416435 ^ var56)) {
            int var64 = 504471992 ^ var56;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -2109063319 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1135422887 ^ var56)) {
               var64 = 1972735665 ^ var56;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 22707858 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (829882315 ^ var56)) {
                  var64 = 756744393 ^ var56;
                  throw new IOException("double");
               }
            }
         }
      }
   }

   private void m1833(EntityPlayer var1, int var2) {
      int var32;
      label234: {
         label233: {
            label244: {
               var32 = 1625602034;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 119914387) {
                  var32 = 56918158;
                  if (this.m1844(var1)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 455345264) {
                        var32 = 1732299758;
                        if (var1 == null) {
                           return;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 973496179) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 973496179) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 422301620);

                           throw new IOException("double");
                        }

                        var32 = 1428397137;
                        this.f1879 = var1;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1457724790) {
                           var32 = 222618195;
                           this.m1846(var1, var2);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1780945560) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 117226025) {
                                 }
                              } while (
                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 536960801
                                    || mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1780945560
                                    || mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 162112781
                              );

                              throw new IOException("double");
                           }

                           return;
                        }
                        break label234;
                     }
                  } else {
                     label243: {
                        var32 = 990802289;
                        this.f1879 = var1;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -663516279) {
                           break label244;
                        }

                        var32 = 1821670870;
                        if (var1 == null) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1688465075) {
                              break label243;
                           }

                           var32 = 1743649026;
                           this.m1845();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1064290323) {
                              break label243;
                           }

                           label223:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var32)) {
                                 case 157119902:
                                    var32 = 1048254283;
                                    break label223;
                                 case 1060298857:
                                 default:
                                    break label234;
                                 case 1801027538:
                                    break;
                                 case 1856008475:
                                    break label223;
                              }
                           }

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var32) != 151929690) {
                                 throw null;
                              }

                              throw new IllegalAccessException();
                           } catch (IllegalAccessException var33) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var32)) {
                                 case -203900327:
                                    var32 ^= 1533452569;
                                    break;
                                 case 117226025:
                                    var32 = m1852(var32, 1170350359);
                                    break;
                                 default:
                                    throw new RuntimeException("Error in hash");
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 686666387) {
                              break label243;
                           }

                           var32 = m1852(var32, 358122787);
                        } else {
                           label208:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var32)) {
                                 case 39837530:
                                    var32 = 1381426768;
                                    break label208;
                                 case 1364382473:
                                    break;
                                 case 1453566531:
                                 default:
                                    break label233;
                                 case 2131365291:
                                    break label208;
                              }
                           }

                           if (this.f1882 == (1381426768 ^ var32)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1833487742) {
                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1983214865) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1178262015 ^ var32)) {
                                       int var38 = 1803947891 ^ var32;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1833487742
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1117190444 ^ var32)) {
                                          var38 = 2007583048 ^ var32;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }

                              var32 ^= 1040224530;
                              byte var25 = (byte)(1817605955 ^ var32);
                              this.f1882 = (boolean)var25;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1655945747) {
                                 break label233;
                              }

                              var32 ^= 459745853;
                              this.f1883 = var2;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1182077957) {
                                 break label244;
                              }

                              var32 = 1893298665 ^ var32;
                              byte var27 = (byte)(132656278 ^ var32);
                              this.f1884 = (boolean)var27;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1061250224) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1061250224) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != (2125489658 ^ var32));

                                 int var10000 = 1941431156 ^ var32;
                                 throw new IOException("double");
                              }

                              var32 = 2007834599 ^ var32;
                           } else {
                              var32 ^= 571725089;
                           }
                        }

                        if (var1 != null) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -2111202421) {
                              var32 = 1242945828 ^ var32;
                              this.m1846(var1, var2);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -762883415) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -762883415) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != (371369797 ^ var32));

                                 int var44 = 2124225304 ^ var32;
                                 throw new IOException("double");
                              }

                              int var43 = 1678778153 ^ var32;
                              return;
                           }
                           break label233;
                        }

                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var32)) {
                              case 159802351:
                                 int var40 = 772130317 ^ var32;
                                 return;
                              case 372801348:
                                 break;
                              case 764966501:
                                 return;
                              case 1873467383:
                              default:
                                 break label244;
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 686666387) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (835729521 ^ var32)) {
                     int var47 = 1354116880 ^ var32;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 1688465075 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (195452575 ^ var32)) {
                        var47 = 1793046320 ^ var32;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -234378270 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1239575182 ^ var32)) {
                           var47 = 1219988376 ^ var32;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 1064290323 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (320787908 ^ var32)) {
                              var47 = 1186007082 ^ var32;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 455345264 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1010166903 ^ var32)) {
                                 var47 = 506527871 ^ var32;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 119914387 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (756325841 ^ var32)) {
                                    var47 = 2116719148 ^ var32;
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
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -663516279) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1016021702 ^ var32)) {
                  int var45 = 444070918 ^ var32;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1182077957 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (58486210 ^ var32)) {
                     var45 = 1808746238 ^ var32;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -2111202421) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (639983477 ^ var32)) {
               int var41 = 981655825 ^ var32;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 1655945747 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (340466972 ^ var32)) {
                  var41 = 827489597 ^ var32;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1457724790) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != (1981811090 ^ var32));

      int var53 = 1645062449 ^ var32;
      throw new IOException("double");
   }

   private void m1834(int var1) {
      int var44;
      label271: {
         label270: {
            label269: {
               label268: {
                  label267: {
                     label283: {
                        var44 = 1859056521;
                        label253:
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1987550283) {
                           var44 = 890529181;
                           int var5 = mc.thePlayer.hurtTime;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1465701143) {
                              break label283;
                           }

                           var44 = 1591621063;
                           int var31 = this.f1880;
                           byte var30;
                           if (var5 > var31) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -151933382) {
                                 break label283;
                              }

                              var44 = 274161118;
                              var30 = 1;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -2101678352) {
                                 break label269;
                              }

                              label260:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                                    case 262755721:
                                       var44 = 1379314340;
                                    case 310796730:
                                       break label260;
                                    case 436566428:
                                       break;
                                    case 1662598545:
                                    default:
                                       break label268;
                                 }
                              }

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44) != 256489643) {
                                    throw null;
                                 }

                                 throw new RuntimeException();
                              } catch (RuntimeException var42) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var44)) {
                                    case -1850387166:
                                       var44 = 974813419 ^ var44;
                                       break;
                                    case 1233986104:
                                       var44 = 1629320712 ^ var44;
                                       break;
                                    default:
                                       throw new IllegalAccessException("Error in hash");
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1097241211) {
                                 break label253;
                              }

                              var44 = m1852(var44, 347927043);
                           } else {
                              var44 = m1852(var44, 740799181);
                              var30 = (byte)(1928955658 ^ var44);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1748223917) {
                                 break label267;
                              }

                              var44 ^= 241805126;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -461307293) {
                              break label268;
                           }

                           var44 ^= 1387448616;
                           if (var30 != (774039908 ^ var44)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1897351969) {
                                 break label270;
                              }

                              var44 ^= 225171564;
                              if (this.f1882 == (591999240 ^ var44)) {
                                 var44 ^= 1509895114;
                              } else {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 441026625) {
                                    break label270;
                                 }

                                 var44 ^= 663946496;
                                 if (this.f1884 == (81409032 ^ var44)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 651272256) {
                                       break label269;
                                    }

                                    var44 ^= 1266679490;
                                    byte var32 = (byte)(1336265419 ^ var44);
                                    this.f1884 = (boolean)var32;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 2100188754) {
                                       break label271;
                                    }

                                    var44 ^= 890490888;
                                 } else {
                                    label231:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                                          case 76321821:
                                             var44 ^= 2121019082;
                                             break label231;
                                          case 235369549:
                                             break;
                                          case 245234861:
                                             break label231;
                                          case 1463831990:
                                          default:
                                             break label271;
                                       }
                                    }
                                 }
                              }

                              byte var33 = (byte)(2058754755 ^ var44);
                              this.f1881 = (boolean)var33;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -709831149) {
                                 break label270;
                              }

                              var44 ^= 406239572;
                              if (this.f1879 != null) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 335879347) {
                                    break label270;
                                 }

                                 var44 ^= 718241970;
                                 EntityPlayer var35 = this.f1879;
                                 C248.TargetState var20 = this.m1846(var35, var1);
                                 byte var36 = (byte)(1213145893 ^ var44);
                                 C248.TargetState.access$002(var20, (boolean)var36);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1115232546) {
                                    break label270;
                                 }

                                 var44 ^= 509838128;
                              } else {
                                 var44 = m1852(var44, 883688322);
                              }
                           } else {
                              label241:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                                    case 157518355:
                                       var44 ^= 2014202224;
                                    case 944339666:
                                       break label241;
                                    case 1268282206:
                                    default:
                                       break label267;
                                    case 1860811508:
                                 }
                              }
                           }

                           if (this.f1881 != (1445765140 ^ var44)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1318780766) {
                                 break label267;
                              }

                              var44 ^= 1227155218;
                              if (mc.thePlayer.onGround != (520636166 ^ var44)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -129877968) {
                                    break label269;
                                 }

                                 var44 ^= 284874021;
                                 if (var30 == (267555363 ^ var44)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 2140442904) {
                                       break label268;
                                    }

                                    var44 ^= 1582044336;
                                    byte var37 = (byte)(1371440787 ^ var44);
                                    this.f1881 = (boolean)var37;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1913375590) {
                                       break label268;
                                    }

                                    var44 ^= 523080740;
                                 } else {
                                    var44 ^= 1096908948;
                                 }
                              } else {
                                 var44 ^= 1369134513;
                              }
                           } else {
                              var44 ^= 415216291;
                           }

                           this.f1880 = var5;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1956156858) {
                              int var57 = 583469202 ^ var44;
                              return;
                           }
                           break label268;
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1987550283) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (2105438809 ^ var44)) {
                              int var10000 = 1563159775 ^ var44;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1097241211 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (215508853 ^ var44)) {
                                 var10000 = 663721295 ^ var44;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -151933382) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (877942177 ^ var44)) {
                           int var64 = 181515310 ^ var44;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1465701143 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (284307397 ^ var44)) {
                              var64 = 108720020 ^ var44;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1748223917) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1908857735 ^ var44)) {
                        int var62 = 186993372 ^ var44;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1318780766 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (2112194311 ^ var44)) {
                           var62 = 44118064 ^ var44;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1956156858) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (504384563 ^ var44)) {
                     int var58 = 1866374941 ^ var44;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1913375590 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1632934814 ^ var44)) {
                        var58 = 2090348599 ^ var44;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 2140442904 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (226875372 ^ var44)) {
                           var58 = 305545680 ^ var44;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -461307293 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (402799789 ^ var44)) {
                              var58 = 860788859 ^ var44;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1233986104) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1446739048 ^ var44)) {
                  int var53 = 1101911944 ^ var44;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -2101678352 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (200627839 ^ var44)) {
                     var53 = 962498810 ^ var44;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -129877968 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1729079959 ^ var44)) {
                        var53 = 1333520591 ^ var44;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 651272256 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (654185100 ^ var44)) {
                           var53 = 117835519 ^ var44;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 335879347) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1059166378 ^ var44)) {
               int var47 = 1937233554 ^ var44;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1115232546 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (908593422 ^ var44)) {
                  var47 = 1589951459 ^ var44;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1897351969 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (102577989 ^ var44)) {
                     var47 = 782066250 ^ var44;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1850387166 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (326625327 ^ var44)) {
                        var47 = 1802711088 ^ var44;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 441026625 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1844452366 ^ var44)) {
                           var47 = 85222239 ^ var44;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -709831149 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (619386080 ^ var44)) {
                              var47 = 1677274469 ^ var44;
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
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 2100188754) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != (76704810 ^ var44));

      int var46 = 2045611525 ^ var44;
      throw new IOException("double");
   }

   private void m1835(int var1) {
      int var51;
      label199: {
         label198: {
            label197: {
               label209: {
                  var51 = 999206456;
                  label194:
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -596282943) {
                     var51 = 811260932;
                     if (this.f1879 == null) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var51)) {
                              case 229653021:
                              case 435985094:
                                 return;
                              case 458921942:
                                 break;
                              case 1226468177:
                              default:
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1991328171) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 383510711);

                                 throw new RuntimeException("double");
                           }
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -2099847135) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -2099847135) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1768566168);

                        throw new RuntimeException("double");
                     }

                     var51 = 49440195;
                     if (!this.f1874.isEnabled()) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 395521560) {
                           return;
                        }
                        break label199;
                     }

                     var51 = 2052591352;
                     EntityPlayer var35 = this.f1879;
                     C248.TargetState var5 = this.m1846(var35, var1);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -759138365) {
                        break label209;
                     }

                     var51 = 677316272;
                     int var6 = this.f1879.hurtTime;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1123562881) {
                        break label197;
                     }

                     var51 = 388047501;
                     if (C248.TargetState.access$100(var5) >= 0) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1190587288) {
                           break label198;
                        }

                        var51 = 681029936;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1153272193) {
                           break label194;
                        }

                        var51 = 1516609971;
                        int var37 = C248.TargetState.access$100(var5);
                        int var19 = var1 - var37;
                        byte var38 = 30;
                        if (var19 > var38) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -752022118) {
                              break label194;
                           }

                           var51 = 891187174;
                           byte var39 = -1;
                           C248.TargetState.access$102(var5, var39);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1460437199) {
                              break label197;
                           }

                           var51 = 182615717;
                        } else {
                           var51 = m1852(var51, 1351081750);
                        }
                     } else {
                        var51 = 182615717;
                     }

                     if (C248.TargetState.access$100(var5) >= (182615717 ^ var51)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1460925736) {
                           break label194;
                        }

                        var51 = 1738913735 ^ var51;
                        int var41 = C248.TargetState.access$200(var5);
                        if (var6 > var41) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1782467347) {
                              break label198;
                           }

                           var51 = 1741294263 ^ var51;
                           byte var42 = (byte)(-177062870 ^ var51);
                           C248.TargetState.access$102(var5, var42);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1416502952) {
                              break label199;
                           }

                           var51 = 24010830 ^ var51;
                           C248.TargetState.access$302(var5, var1);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1595743448) {
                              break label194;
                           }

                           var51 = 1841781505 ^ var51;
                           byte var44 = (byte)(1713698962 ^ var51);
                           C248.TargetState.access$402(var5, var44);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 824689875) {
                              break label209;
                           }

                           var51 = 1113235142 ^ var51;
                           C248.TargetState.access$502(var5, var1);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 603140833) {
                              break label199;
                           }

                           var51 = 116354838 ^ var51;
                        } else {
                           var51 = m1852(var51, 1339473960);
                        }
                     } else {
                        var51 = m1852(var51, 678655983);
                     }

                     C248.TargetState.access$202(var5, var6);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 344476241) {
                        int var63 = 1586133152 ^ var51;
                        return;
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 1153272193) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1736451 ^ var51)) {
                        int var56 = 1050528141 ^ var51;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -752022118 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (176188177 ^ var51)) {
                           var56 = 1772307428 ^ var51;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 344476241 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1182269426 ^ var51)) {
                              var56 = 40052653 ^ var51;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -522481837 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1277668478 ^ var51)) {
                                 var56 = 2030659506 ^ var51;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1595743448 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (114884162 ^ var51)) {
                                    var56 = 132610525 ^ var51;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1460925736
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (474446104 ^ var51)) {
                                       var56 = 68123421 ^ var51;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -596282943
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (861300711 ^ var51)) {
                                          var56 = 526431120 ^ var51;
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

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 824689875) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1382269069 ^ var51)) {
                     int var66 = 1410272938 ^ var51;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == -759138365 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1209427597 ^ var51)) {
                        var66 = 712163727 ^ var51;
                        throw new IOException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1460437199) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (3618725 ^ var51)) {
                  int var64 = 1303671056 ^ var51;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1123562881 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1484017676 ^ var51)) {
                     var64 = 708357570 ^ var51;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != -1190587288) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1017302465 ^ var51)) {
               int var10000 = 11989099 ^ var51;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1782467347 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1807976179 ^ var51)) {
                  var10000 = 1205130575 ^ var51;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) != 395521560) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1017046404 ^ var51)) {
            int var68 = 892941327 ^ var51;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 603140833 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1806364278 ^ var51)) {
               var68 = 1168899116 ^ var51;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == 1416502952 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var51) == (1379496571 ^ var51)) {
                  var68 = 118150554 ^ var51;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   private int m1836(C248.TargetState var1, int var2) {
      int var36;
      label213: {
         var36 = 1104042640;
         label201:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 242406530) {
            var36 = 1480681352;
            if (this.f1879 == null) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -1039451070) {
                  return 0;
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -1039451070) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 735878926);

               throw new IOException("double");
            }

            var36 = m1852(var36, 1477025350);
            if (this.f1872.isEnabled() != (4782542 ^ var36)) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 38260336) {
                  break label201;
               }

               var36 = 1420409555 ^ var36;
               if (this.m1841() != (1424048925 ^ var36)) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -1492510486) {
                     var36 = 885328392 ^ var36;
                     return (byte)(1612990741 ^ var36);
                  }
                  break label213;
               }

               var36 ^= 1688921480;
            } else {
               var36 = 805527387 ^ var36;
            }

            label227: {
               label208: {
                  byte var25;
                  if (this.m1839(var2) != (810264213 ^ var36)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -2107820887) {
                        break label213;
                     }

                     var36 = 998606904 ^ var36;
                     var25 = (byte)(198061740 ^ var36);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1584493928) {
                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 19024043) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (296112470 ^ var36)) {
                              int var41 = 1473758360 ^ var36;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 1584493928 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1017444358 ^ var36)) {
                                 var41 = 1463592518 ^ var36;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }

                     label181:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var36)) {
                           case 115306913:
                              var36 ^= 1714187354;
                           case 809449612:
                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var36) != 82185308) {
                                    throw null;
                                 }

                                 throw new IOException();
                              } catch (IOException var34) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var36)) {
                                    case 1690281890:
                                       var36 = m1852(var36, 1632692121);
                                       break;
                                    case 1863456699:
                                       var36 = m1852(var36, 1076187546);
                                       break;
                                    default:
                                       throw new RuntimeException("Error in hash");
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1849203561) {
                                 break label213;
                              }

                              var36 = m1852(var36, 1245713744);
                              break label181;
                           case 1318309646:
                              break;
                           case 1798967983:
                           default:
                              break label227;
                        }
                     }
                  } else {
                     label189:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var36)) {
                           case 227713675:
                              var36 ^= 708432341;
                              break label189;
                           case 248126050:
                           default:
                              break label208;
                           case 1487875218:
                              break label189;
                           case 1617183185:
                        }
                     }

                     var25 = (byte)(443709248 ^ var36);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -745293312) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -745293312) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != (524676951 ^ var36));

                        int var53 = 369865639 ^ var36;
                        throw new IllegalAccessException("double");
                     }

                     var36 = 2113237373 ^ var36;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1010315755) {
                     break label227;
                  }

                  var36 = 875182335 ^ var36;
                  int var27 = this.m1837(var1, var2);
                  int var30 = var25 | var27;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -1654000110) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -1654000110) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != (1055870539 ^ var36));

                     int var50 = 264577996 ^ var36;
                     throw new RuntimeException("double");
                  }

                  var36 = 1091536202 ^ var36;
                  if (this.m1838(var1) == (312654728 ^ var36)) {
                     m1852(var36, 260522101);
                     return var30;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -1793729472) {
                     break label227;
                  }

                  var36 = 209731387 ^ var36;
                  byte var29 = (byte)(505578643 ^ var36);
                  var30 |= var29;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -250337896) {
                     int var49 = 50822990 ^ var36;
                     return var30;
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -250337896) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != (1606117897 ^ var36));

               int var48 = 1351602501 ^ var36;
               throw new RuntimeException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != -1793729472) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1994995922 ^ var36)) {
                  int var51 = 126342501 ^ var36;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 1010315755 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (85932948 ^ var36)) {
                     var51 = 514219527 ^ var36;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 38260336) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1015273208 ^ var36)) {
               int var10000 = 1973130329 ^ var36;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == 242406530 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (626542083 ^ var36)) {
                  var10000 = 147702901 ^ var36;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) != 1849203561) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (447599978 ^ var36)) {
            int var43 = 1225671046 ^ var36;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -960556960 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (844932485 ^ var36)) {
               var43 = 1763420402 ^ var36;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -2107820887 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (151382925 ^ var36)) {
                  var43 = 1962573893 ^ var36;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -1492510486 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (1696210501 ^ var36)) {
                     var43 = 757333730 ^ var36;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == -382738456 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var36) == (833661836 ^ var36)) {
                        var43 = 1293967883 ^ var36;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      }
   }

   private int m1837(C248.TargetState var1, int var2) {
      int var33;
      label266: {
         label252: {
            var33 = 1730857063;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 961954619) {
               var33 = 2115687427;
               if (this.f1874.isEnabled()) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -254369765) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -254369765) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 873045321);

                     throw new RuntimeException("double");
                  }

                  var33 = 132956893;
                  int var10 = C248.TargetState.access$300(var1);
                  byte var5 = 10;
                  if (isCooldownActive(var10, var2, var5)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1063655144) {
                        break label266;
                     }

                     var33 = 937149682;
                     byte var61 = 8;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1092737135) {
                        break label266;
                     }

                     var33 = m1852(var33, 138435300);

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33) != 188595665) {
                           throw null;
                        }

                        throw new RuntimeException();
                     } catch (RuntimeException var35) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var33)) {
                           case -52629327:
                              var33 = 955709885 ^ var33;
                              break;
                           case 188107448:
                              var33 = m1852(var33, 101428988);
                              break;
                           default:
                              throw new IllegalAccessException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 996883800) {
                        int var52 = 1183914003 ^ var33;
                        return var61;
                     }
                  } else {
                     label250: {
                        label223:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33)) {
                              case 124645699:
                                 var33 = 739203642;
                              case 610590588:
                                 break label223;
                              case 886422543:
                              default:
                                 break label250;
                              case 1182089830:
                           }
                        }

                        byte var12 = (byte)(739203642 ^ var33);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1618661841) {
                           int var47 = 1844651394 ^ var33;
                           return var12;
                        }
                        break label266;
                     }
                  }
               } else {
                  var33 = m1852(var33, 924190218);
                  int var14 = C248.TargetState.access$600(var1);
                  if (isWindowActive(var14, var2) == (1225576969 ^ var33)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1214681162) {
                        var33 = 2051249594 ^ var33;
                        return (byte)(860833715 ^ var33);
                     }
                  } else {
                     label251: {
                        label234:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33)) {
                              case 156314254:
                              default:
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1423212862) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != (1911969453 ^ var33));

                                 int var46 = 494857761 ^ var33;
                                 throw new IOException("double");
                              case 227057661:
                                 var33 ^= 582718549;
                              case 1409825866:
                                 break label234;
                              case 1976010625:
                           }
                        }

                        int var6 = msToTicks(this.f1869.getValue());
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1572483811) {
                           break label252;
                        }

                        var33 ^= 2113697623;
                        if (var6 > (374026507 ^ var33)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1302755240) {
                              break label251;
                           }

                           var33 ^= 237603865;
                           int var29 = C248.TargetState.access$700(var1);
                           int var24 = var2 - var29;
                           if (var24 < var6) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1021974384) {
                                 var33 ^= 1207839676;
                                 byte var26 = (byte)(1604097726 ^ var33);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -52120206) {
                                    var33 = 184154486 ^ var33;

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33) != 91545047) {
                                          throw null;
                                       }

                                       throw new RuntimeException();
                                    } catch (RuntimeException var34) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var33)) {
                                          case -1423212862:
                                             var33 = m1852(var33, 1376078876);
                                             break;
                                          case 1527870379:
                                             var33 = 1812073905 ^ var33;
                                             break;
                                          default:
                                             throw new IOException("Error in hash");
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 989928992) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 989928992) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != (1481814093 ^ var33));

                                          int var42 = 1139003074 ^ var33;
                                          throw new RuntimeException("double");
                                       }

                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33)) {
                                             case 116008679:
                                                int var41 = 544412094 ^ var33;
                                                return var26;
                                             case 417280572:
                                                break;
                                             case 853929353:
                                             default:
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1527870379) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != (801360998 ^ var33));

                                                int var10000 = 2090747894 ^ var33;
                                                throw new IllegalAccessException("double");
                                             case 895322157:
                                                return var26;
                                          }
                                       }
                                    }
                                 }
                              }
                              break label266;
                           }

                           var33 ^= 935069423;
                        } else {
                           var33 ^= 966101750;
                        }

                        byte var62 = (byte)(803126269 ^ var33);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 2130042857) {
                           int var43 = 147687815 ^ var33;
                           return var62;
                        }
                        break label252;
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 996883800) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (386533736 ^ var33)) {
                  int var48 = 1618061559 ^ var33;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1302755240 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1161481256 ^ var33)) {
                     var48 = 291982239 ^ var33;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 961954619 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1016578885 ^ var33)) {
                        var48 = 1817877916 ^ var33;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1214681162 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1693050594 ^ var33)) {
                           var48 = 1492729290 ^ var33;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 2130042857) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (308327020 ^ var33)) {
               int var44 = 1973692570 ^ var33;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1572483811 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (409860119 ^ var33)) {
                  var44 = 1159167321 ^ var33;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1021974384) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (780732141 ^ var33)) {
            int var53 = 2036651220 ^ var33;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -52120206 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1850583652 ^ var33)) {
               var53 = 985563603 ^ var33;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1063655144 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1505830623 ^ var33)) {
                  var53 = 1377531476 ^ var33;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 188107448 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1773715871 ^ var33)) {
                     var53 = 1097420041 ^ var33;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1618661841 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (751033087 ^ var33)) {
                        var53 = 986392168 ^ var33;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1703264871 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1322796589 ^ var33)) {
                           var53 = 988716031 ^ var33;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -52629327 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (25559431 ^ var33)) {
                              var53 = 2131862883 ^ var33;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1092737135 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (931086359 ^ var33)) {
                                 var53 = 2112247043 ^ var33;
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

   private boolean m1838(C248.TargetState var1) {
      int var27;
      label210: {
         label209: {
            label208: {
               var27 = 324720756;
               label207:
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1697201248) {
                  var27 = 1309177358;
                  C52 var4 = this.f1870;
                  String var3 = tbthcvuhru(m1851(), var27);
                  if (!var4.is(var3)) {
                     var27 = 2053393673;
                     return (boolean)((byte)(2053393673 ^ var27));
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1883484274) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1883484274) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 792537746
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1783907895
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 248251010
                     );

                     throw new IOException("double");
                  }

                  var27 = 790010729;
                  if (mc.thePlayer.onGround) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 2025118537) {
                        var27 = 2053393673;
                        return (boolean)((byte)(2053393673 ^ var27));
                     }
                     break label209;
                  }

                  var27 = 1362985724;
                  if (this.f1873.isEnabled()) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1981016094) {
                        break label210;
                     }

                     var27 = 1086332636;
                     if (!C248.TargetState.access$000(var1)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 100726498) {
                           return false;
                        }
                        break label207;
                     }

                     var27 = 1386410852;
                  } else {
                     label203:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27)) {
                           case 66247826:
                              break label203;
                           case 224886005:
                              var27 = 1386410852;
                              break label203;
                           case 909483147:
                              break;
                           case 1065187445:
                           default:
                              break label207;
                        }
                     }
                  }

                  if (this.f1872.isEnabled() != (1386410852 ^ var27)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1793615070) {
                        break label207;
                     }

                     var27 ^= 206704935;
                     if (this.m1841() != (1592844867 ^ var27)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -142142950) {
                           var27 = 519868458 ^ var27;
                           return (boolean)((byte)(1074557545 ^ var27));
                        }
                        break label210;
                     }

                     label187:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27)) {
                           case 133359761:
                              var27 ^= 1535956831;
                              break label187;
                           case 438674679:
                           default:
                              break label208;
                           case 450241885:
                              break;
                           case 576217871:
                              break label187;
                        }
                     }
                  } else {
                     var27 ^= 1474217592;
                  }

                  if (this.m1840() != (92026140 ^ var27)) {
                     var27 = m1852(var27, 1855378647);
                     byte var49 = (byte)(1810555339 ^ var27);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1599540827) {
                        int var44 = 1499436786 ^ var27;
                        return (boolean)var49;
                     }
                     break label208;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 736209120) {
                     break label209;
                  }

                  var27 ^= 1422724735;
                  byte var23 = (byte)(1370569570 ^ var27);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1920345318) {
                     var27 = 1305582066 ^ var27;

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27) != 117122712) {
                           throw null;
                        }

                        throw new RuntimeException();
                     } catch (RuntimeException var28) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var27)) {
                           case -1973516110:
                              var27 = 692349004 ^ var27;
                              break;
                           case -486206328:
                              var27 = m1852(var27, 1685003211);
                              break;
                           default:
                              throw new IOException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1065497901) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27)) {
                              case 144576273:
                                 int var41 = 1253756515 ^ var27;
                                 return (boolean)var23;
                              case 311640522:
                                 break;
                              case 509004137:
                                 return (boolean)var23;
                              case 1311095544:
                              default:
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 6525770) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != (1576866151 ^ var27));

                                 int var40 = 1294893900 ^ var27;
                                 throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1920345318) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (430075048 ^ var27)) {
                     int var34 = 1827144924 ^ var27;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1793615070 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (284907263 ^ var27)) {
                        var34 = 1333923775 ^ var27;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 100726498 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (187206297 ^ var27)) {
                           var34 = 1746485281 ^ var27;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1697201248 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1901787721 ^ var27)) {
                              var34 = 396674844 ^ var27;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1065497901 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1647982406 ^ var27)) {
                                 var34 = 1977515171 ^ var27;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -752719797 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (2092462859 ^ var27)
                                    )
                                  {
                                    var34 = 1268075693 ^ var27;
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
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1973516110) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (54765152 ^ var27)) {
                  int var42 = 1721168345 ^ var27;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1599540827 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1825449955 ^ var27)) {
                     var42 = 1587426925 ^ var27;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 736209120) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (272752536 ^ var27)) {
               int var45 = 1253007866 ^ var27;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -299002807 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (909310708 ^ var27)) {
                  var45 = 1676162890 ^ var27;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -486206328 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (2143451075 ^ var27)) {
                     var45 = 1584129501 ^ var27;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 2025118537 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1794137593 ^ var27)) {
                        var45 = 1530430742 ^ var27;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1981016094) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1749921131 ^ var27)) {
            int var10000 = 264501339 ^ var27;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -142142950 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (438690196 ^ var27)) {
               var10000 = 420068280 ^ var27;
               throw new IOException("double");
            }
         }
      }
   }

   private boolean m1839(int var1) {
      int var35;
      label212: {
         label225: {
            var35 = 1819829667;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == 1673735451) {
               var35 = 1811746916;
               double var9 = this.f1871.getValue();
               if (var9 <= 0.0) {
                  var35 = m1852(var35, 119455975);
                  return (boolean)((byte)(1826869379 ^ var35));
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 1609073443) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 1609073443) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 1571983613);

                  throw new IOException("double");
               }

               var35 = 1031229712;
               if (this.f1879 == null) {
                  var35 = 1826869379;
                  return (boolean)((byte)(1826869379 ^ var35));
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == -340096895) {
                  var35 = 1186616652;
                  if (!this.f1882) {
                     var35 = 1826869379;
                     return (boolean)((byte)(1826869379 ^ var35));
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 902998626) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 902998626) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 871729413);

                     throw new IOException("double");
                  }

                  var35 = 739452773;
                  if (this.f1884) {
                     var35 = m1852(var35, 1089533926);
                     return (boolean)((byte)(1826869379 ^ var35));
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 1620654889) {
                     break label225;
                  }

                  var35 = 1987533572;
                  if (this.f1883 < 0) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == -1279600605) {
                        var35 = 1826869379;
                        return (boolean)((byte)(1826869379 ^ var35));
                     }
                  } else {
                     label224: {
                        var35 = m1852(var35, 1693958108);
                        int var6 = msToTicks(this.f1871.getValue());
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != -1811470656) {
                           break label212;
                        }

                        var35 = 1549647007 ^ var35;
                        if (var6 > (1323128903 ^ var35)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 1995096634) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 1995096634) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != (697987380 ^ var35));

                              int var45 = 1366446685 ^ var35;
                              throw new RuntimeException("double");
                           }

                           var35 = 1991512079 ^ var35;
                           int var31 = this.f1883;
                           int var28 = var1 - var31;
                           if (var28 < var6) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != -1018543551) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != -1018543551) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != (239088420 ^ var35));

                                 int var44 = 586186336 ^ var35;
                                 throw new RuntimeException("double");
                              }

                              var35 = 2100909146 ^ var35;
                              byte var29 = (byte)(1162877971 ^ var35);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 713089170) {
                                 break label225;
                              }

                              label182:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var35)) {
                                    case 105607986:
                                       var35 ^= 818303818;
                                    case 268730646:
                                       break label182;
                                    case 800901030:
                                    default:
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != -1397589309) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != (376490032 ^ var35));

                                       int var10000 = 847412311 ^ var35;
                                       throw new RuntimeException("double");
                                    case 1221558769:
                                 }
                              }

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var35) != 64179244) {
                                    throw null;
                                 }

                                 throw new IllegalAccessException();
                              } catch (IllegalAccessException var36) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var35)) {
                                    case -1397589309:
                                       var35 = 1755519551 ^ var35;
                                       break;
                                    case -609102015:
                                       var35 = 641953679 ^ var35;
                                       break;
                                    default:
                                       throw new RuntimeException("Error in hash");
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == -374691016) {
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var35)) {
                                       case 48030669:
                                          return (boolean)var29;
                                       case 144132162:
                                          int var43 = 954899738 ^ var35;
                                          return (boolean)var29;
                                       case 816632163:
                                       default:
                                          break label212;
                                       case 1670247694:
                                    }
                                 }
                              }
                              break label224;
                           }

                           var35 = 35024352 ^ var35;
                        } else {
                           var35 = 1956806127 ^ var35;
                        }

                        byte var57 = (byte)(981411240 ^ var35);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == -738644671) {
                           int var46 = 530640341 ^ var35;
                           return (boolean)var57;
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 1673735451) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (1637984885 ^ var35)) {
                  int var48 = 473869098 ^ var35;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == -1279600605 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (83214667 ^ var35)) {
                     var48 = 233463981 ^ var35;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == -374691016 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (1067174793 ^ var35)) {
                        var48 = 65523430 ^ var35;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == 788415465 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (2040628837 ^ var35)) {
                           var48 = 13389613 ^ var35;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == -738644671 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (1997357481 ^ var35)) {
                              var48 = 1827342821 ^ var35;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == -340096895 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (1358307881 ^ var35)) {
                                 var48 = 1034248440 ^ var35;
                                 throw new IllegalAccessException();
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 713089170) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (54915122 ^ var35)) {
               int var54 = 182418060 ^ var35;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == -609102015 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (2072749918 ^ var35)) {
                  var54 = 293091762 ^ var35;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == 1620654889 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == (1810607894 ^ var35)) {
                     var54 = 1495734105 ^ var35;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != -1811470656) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != (1023137295 ^ var35));

      int var47 = 1432614272 ^ var35;
      throw new RuntimeException("double");
   }

   private boolean m1840() {
      int var28;
      label226: {
         label252: {
            label224: {
               label223: {
                  label236: {
                     var28 = 1880095170;
                     label207:
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -2139107821) {
                        var28 = 720441561;
                        float var4 = mc.thePlayer.fallDistance;
                        if (var4 > 0.0F) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1468565193) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1468565193) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 139435136);

                              throw new RuntimeException("double");
                           }

                           var28 = 1079872790;
                           if (!mc.thePlayer.onGround) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 49047730) {
                                 break label223;
                              }

                              var28 = 50625551;
                              EntityPlayerSP var10 = mc.thePlayer;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 405004408) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 405004408) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 727804597);

                                 throw new IOException("double");
                              }

                              var28 = 1460676441;
                              if (!var10.isOnLadder()) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1199490358) {
                                    break label252;
                                 }

                                 var28 = 1326830446;
                                 EntityPlayerSP var13 = mc.thePlayer;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 2024708978) {
                                    break label207;
                                 }

                                 var28 = 2069508352;
                                 if (!var13.isInWater()) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -623802365) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -623802365) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 933238059);

                                       throw new IllegalAccessException("double");
                                    }

                                    var28 = 1016412060;
                                    EntityPlayerSP var16 = mc.thePlayer;
                                    Potion var22 = Potion.blindness;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -458638111) {
                                       break label207;
                                    }

                                    var28 = 693708794;
                                    if (!var16.isPotionActive(var22)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1254703057) {
                                          break label224;
                                       }

                                       var28 = 745171059;
                                       if (mc.thePlayer.ridingEntity == null) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1666401177) {
                                             var28 = 386452235;
                                             byte var21 = 1;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1203349416) {
                                                break label252;
                                             }

                                             label190:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28)) {
                                                   case 211885677:
                                                      var28 = 2125119005;
                                                      break label190;
                                                   case 499470151:
                                                   default:
                                                      break label223;
                                                   case 1359432543:
                                                      break label190;
                                                   case 2003005656:
                                                }
                                             }

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28) != 90877682) {
                                                   throw null;
                                                }

                                                throw new IOException();
                                             } catch (IOException var26) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var28)) {
                                                   case -178917141:
                                                      var28 = m1852(var28, 802045484);
                                                      break;
                                                   case 1230752409:
                                                      var28 ^= 2018507106;
                                                      break;
                                                   default:
                                                      throw new IOException("Error in hash");
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -1960574582) {
                                                m1852(var28, 243106725);
                                                return (boolean)var21;
                                             }
                                             break label226;
                                          }
                                          break label236;
                                       }

                                       var28 = 976668589;
                                    } else {
                                       var28 = 976668589;
                                    }
                                 } else {
                                    label176:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28)) {
                                          case 251577770:
                                             var28 = 976668589;
                                             break label176;
                                          case 951199937:
                                          default:
                                             break label226;
                                          case 1126660139:
                                             break;
                                          case 1465695424:
                                             break label176;
                                       }
                                    }
                                 }
                              } else {
                                 label214:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28)) {
                                       case 145693484:
                                          var28 = 976668589;
                                          break label214;
                                       case 984944444:
                                       default:
                                          break label224;
                                       case 1215543709:
                                          break;
                                       case 1770038732:
                                          break label214;
                                    }
                                 }
                              }
                           } else {
                              var28 = 976668589;
                           }
                        } else {
                           var28 = m1852(var28, 281532276);
                        }

                        byte var43 = (byte)(976668589 ^ var28);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -776585879) {
                           int var42 = 1697629241 ^ var28;
                           return (boolean)var43;
                        }
                        break label236;
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -2139107821) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1594958604 ^ var28)) {
                           int var30 = 692843308 ^ var28;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -458638111 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1499734425 ^ var28)) {
                              var30 = 1299460081 ^ var28;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 2024708978 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (127646449 ^ var28)) {
                                 var30 = 2126723801 ^ var28;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -776585879) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1640213825 ^ var28)) {
                        int var40 = 1505702347 ^ var28;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1666401177 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1227635863 ^ var28)) {
                           var40 = 836360890 ^ var28;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 49047730) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (2010637084 ^ var28)) {
                     int var38 = 2053260753 ^ var28;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -121103198 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (99639062 ^ var28)) {
                        var38 = 21997608 ^ var28;
                        throw new IOException("double");
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1254703057) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != (288654958 ^ var28));

            int var37 = 197768335 ^ var28;
            throw new RuntimeException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1203349416) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (666654263 ^ var28)) {
               int var33 = 2022883198 ^ var28;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1230752409 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (117074332 ^ var28)) {
                  var33 = 311858777 ^ var28;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -178917141 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (686964685 ^ var28)) {
                     var33 = 2010278636 ^ var28;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -1199490358 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (249259560 ^ var28)) {
                        var33 = 487425025 ^ var28;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1960574582) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != (283823270 ^ var28));

      int var10000 = 1470984277 ^ var28;
      throw new IllegalAccessException("double");
   }

   private boolean m1841() {
      int var9;
      var9 = 1888607680;
      label112:
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -2071007741) {
         var9 = 1764024050;
         if (!this.f1881) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1227290515) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1227290515) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1816410576
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -2122265750
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 243214168
               );

               throw new RuntimeException("double");
            }

            var9 = 580491083;
            if (mc.thePlayer.hurtTime <= 0) {
               var9 = m1852(var9, 1811749295);
               byte var6 = (byte)(1231326948 ^ var9);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1260680994) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1260680994) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != (599963818 ^ var9));

                  int var19 = 160264986 ^ var9;
                  throw new IOException("double");
               }

               int var18 = 1238677348 ^ var9;
               return (boolean)var6;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 348961369) {
               break label112;
            }

            var9 = 1420384152;
         } else {
            var9 = m1852(var9, 1032685930);
         }

         byte var22 = (byte)(1420384153 ^ var9);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1521828670) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1521828670) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != (98109993 ^ var9));

            int var21 = 1517421937 ^ var9;
            throw new IllegalAccessException("double");
         }

         var9 = 77156085 ^ var9;

         try {
            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9) != 190669171) {
               throw null;
            }

            throw new IOException();
         } catch (IOException var10) {
            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var9)) {
               case -2122265750:
                  var9 = 1613323933 ^ var9;
                  break;
               case -906407406:
                  var9 = 1764126130 ^ var9;
                  break;
               default:
                  throw new IOException("Error in hash");
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -2134229119) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -2134229119) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != (1983558559 ^ var9));

               int var20 = 1511460292 ^ var9;
               throw new RuntimeException("double");
            }

            m1852(var9, 816414320);
            return (boolean)var22;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -906407406) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (119263031 ^ var9)) {
            int var10000 = 131346770 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 348961369 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (676708675 ^ var9)) {
               var10000 = 2141319080 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -2071007741 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1342967109 ^ var9)) {
                  var10000 = 537477565 ^ var9;
                  throw new IOException();
               }
            }
         }
      }
   }

   private boolean m1842(C248.TargetState var1, int var2, int var3) {
      int var57;
      label307: {
         label286: {
            label285: {
               label298: {
                  var57 = 1414129204;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1571868254) {
                     var57 = 1593922305;
                     if (var2 == 0) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -133523446) {
                           break label285;
                        }

                        var57 = 43948050;
                        byte var5 = 0;
                        C248.TargetState.access$402(var1, var5);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 351584400) {
                           var57 = 1840465686;
                           byte var44 = -1;
                           C248.TargetState.access$502(var1, var44);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 1838823603) {
                              return false;
                           }
                           break label298;
                        }
                     } else {
                        label297: {
                           var57 = 1456281487;
                           double var17 = this.f1869.getValue();
                           if (var17 <= 0.0) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1234649990) {
                                 var57 = 947694269;
                                 C248.TargetState.access$402(var1, var2);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1008380439) {
                                    var57 = 821337304;
                                    C248.TargetState.access$502(var1, var3);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -2019236159) {
                                       return false;
                                    }
                                 }
                              }
                              break label285;
                           }

                           var57 = 1464416644;
                           int var46 = C248.TargetState.access$400(var1);
                           if (var2 != var46) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -1169568734) {
                                 break label285;
                              }

                              var57 = 197877838;
                              C248.TargetState.access$402(var1, var2);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 1583022704) {
                                 break label285;
                              }

                              var57 = 789168140;
                              C248.TargetState.access$502(var1, var3);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 2018377825) {
                                 break label307;
                              }

                              label275:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var57)) {
                                    case 162532905:
                                    default:
                                       break label297;
                                    case 186829598:
                                       var57 = 1907004573;
                                    case 826260435:
                                       break label275;
                                    case 912302010:
                                 }
                              }

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var57) != 205131354) {
                                    throw null;
                                 }

                                 throw new RuntimeException();
                              } catch (RuntimeException var59) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var57)) {
                                    case -1923832597:
                                       var57 ^= 292012052;
                                       break;
                                    case -1832888870:
                                       var57 ^= 848649778;
                                       break;
                                    default:
                                       throw new RuntimeException("Error in hash");
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 107652171) {
                                 break label285;
                              }

                              var57 = m1852(var57, 1157178006);
                           } else {
                              label269:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var57)) {
                                    case 152930342:
                                       var57 = 1445248457;
                                    case 9251362:
                                       if (C248.TargetState.access$500(var1) < (1445248457 ^ var57)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -1322914230) {
                                             break label286;
                                          }

                                          var57 ^= 2070307273;
                                          C248.TargetState.access$502(var1, var3);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 1779884033) {
                                             break label297;
                                          }

                                          var57 ^= 158771743;
                                       } else {
                                          var57 ^= 1913703382;
                                       }
                                       break label269;
                                    case 1592047580:
                                       break;
                                    case 2054980673:
                                    default:
                                       break label298;
                                 }
                              }
                           }

                           int var8 = msToTicks(this.f1869.getValue());
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 564375801) {
                              break label285;
                           }

                           var57 ^= 399948388;
                           if (var8 > (870501499 ^ var57)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -1625922599) {
                                 break label297;
                              }

                              var57 ^= 1816270419;
                              int var50 = C248.TargetState.access$500(var1);
                              int var33 = var3 - var50;
                              if (var33 < var8) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -49884862) {
                                    break label285;
                                 }

                                 var57 ^= 776177866;
                                 byte var34 = (byte)(1910723299 ^ var57);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1894082797) {
                                    var57 = 1520485792 ^ var57;

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var57) != 64151116) {
                                          throw null;
                                       }

                                       throw new IllegalAccessException();
                                    } catch (IllegalAccessException var58) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var57)) {
                                          case -1455379278:
                                             var57 = 1544048433 ^ var57;
                                             break;
                                          case 1511832081:
                                             var57 = 576966117 ^ var57;
                                             break;
                                          default:
                                             throw new RuntimeException("Error in hash");
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 1224922424) {
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var57)) {
                                             case 28223107:
                                                int var10000 = 510935018 ^ var57;
                                                return (boolean)var34;
                                             case 307637144:
                                                break;
                                             case 1548897459:
                                                return (boolean)var34;
                                             case 1822506772:
                                             default:
                                                break label285;
                                          }
                                       }
                                    }
                                    break label298;
                                 }
                                 break label297;
                              }

                              var57 ^= 1815205611;
                           } else {
                              label224:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var57)) {
                                    case 36108993:
                                       break;
                                    case 75980748:
                                       var57 ^= 7585976;
                                    case 1174687068:
                                       break label224;
                                    case 1721042592:
                                    default:
                                       break label286;
                                 }
                              }
                           }

                           byte var88 = (byte)(865144003 ^ var57);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1668782567) {
                              int var64 = 616917390 ^ var57;
                              return (boolean)var88;
                           }
                           break label307;
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 1511832081) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1816213274 ^ var57)) {
                        int var65 = 455019703 ^ var57;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1894082797 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1941626498 ^ var57)) {
                           var65 = 1938109581 ^ var57;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1028677424 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (296710686 ^ var57)) {
                              var65 = 1496654883 ^ var57;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 351584400 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1824629831 ^ var57)) {
                                 var65 = 119011236 ^ var57;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1571868254 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (42361816 ^ var57)) {
                                    var65 = 234144024 ^ var57;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 1779884033
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1430907018 ^ var57)) {
                                       var65 = 1592677091 ^ var57;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1625922599
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (2083717141 ^ var57)) {
                                          var65 = 674399831 ^ var57;
                                          throw new RuntimeException("double");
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
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != 1838823603) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1278375938 ^ var57)) {
                     int var72 = 902162982 ^ var57;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1832888870 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (196757259 ^ var57)) {
                        var72 = 471270812 ^ var57;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 1224922424 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1472899312 ^ var57)) {
                           var72 = 1917607265 ^ var57;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -1169568734) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1199631911 ^ var57)) {
                  int var75 = 382157070 ^ var57;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 107652171 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1191352788 ^ var57)) {
                     var75 = 1300538183 ^ var57;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -133523446 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (740985007 ^ var57)) {
                        var75 = 1859491335 ^ var57;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1008380439 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1164265275 ^ var57)) {
                           var75 = 1545429028 ^ var57;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1923832597 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (2115701851 ^ var57)) {
                              var75 = 2141672857 ^ var57;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1234649990 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1684100525 ^ var57)) {
                                 var75 = 782167520 ^ var57;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -49884862 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1935684596 ^ var57)) {
                                    var75 = 366119080 ^ var57;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1929464079
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1659280409 ^ var57)) {
                                       var75 = 1321506282 ^ var57;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 1583022704
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1053393104 ^ var57)) {
                                          var75 = 470146238 ^ var57;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1163711896
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1656185649 ^ var57)) {
                                             var75 = 519841361 ^ var57;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -2019236159
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (324887609 ^ var57)) {
                                                var75 = 1640124575 ^ var57;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 564375801
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1013014521 ^ var57)) {
                                                   var75 = 2044780312 ^ var57;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == -1455379278
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (496705943 ^ var57)) {
                                                      var75 = 136948829 ^ var57;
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

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -1322914230) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != (789278727 ^ var57));

         int var61 = 1058889314 ^ var57;
         throw new IOException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) != -1668782567) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1458161999 ^ var57)) {
            int var62 = 1416644970 ^ var57;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == 2018377825 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var57) == (1855994441 ^ var57)) {
               var62 = 821765847 ^ var57;
               throw new IOException("double");
            }
         }
      }
   }

   private void m1843(EntityPlayer var1, int var2) {
      int var34;
      label158: {
         label142: {
            var34 = 1506335047;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -834221510) {
               var34 = 360947316;
               this.m1833(var1, var2);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1407388768) {
                  break label142;
               }

               var34 = 386049536;
               C248.TargetState var6 = this.m1846(var1, var2);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1206571008) {
                  var34 = 1491367685;
                  if (this.f1874.isEnabled()) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -953960406) {
                        var34 = 217615407;
                        C248.TargetState.access$102(var6, var2);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1740923256) {
                           var34 = 573372062;
                           byte var29 = -1;
                           C248.TargetState.access$302(var6, var29);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 292009201) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 292009201) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1848856170);

                              throw new IOException("double");
                           }

                           var34 = 1805674663;

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34) != 8823139) {
                                 throw null;
                              }

                              throw new IllegalAccessException();
                           } catch (IllegalAccessException var35) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var34)) {
                                 case 817355699:
                                    var34 = m1852(var34, 1767419502);
                                    break;
                                 case 1560495419:
                                    var34 = 256791832;
                                    break;
                                 default:
                                    throw new IllegalAccessException("Error in hash");
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 2054334656) {
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34)) {
                                    case 229100432:
                                       int var10000 = 1739847259 ^ var34;
                                       return;
                                    case 793165676:
                                    default:
                                       break label142;
                                    case 931065495:
                                       return;
                                    case 1068237784:
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     var34 = 1928528338;
                     int var13 = C248.TargetState.access$600(var6);
                     if (isWindowActive(var13, var2)) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34)) {
                              case 9252948:
                                 break;
                              case 246849909:
                              case 1489027510:
                                 return;
                              case 1690513497:
                              default:
                                 break label158;
                           }
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1751642477) {
                        var34 = 1323009527;
                        C248.TargetState.access$702(var6, var2);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1994141626) {
                           break label158;
                        }

                        var34 = 746355159;
                        byte var31 = 10;
                        int var27 = var2 + var31;
                        C248.TargetState.access$602(var6, var27);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1675873977) {
                           return;
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1675873977) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1766307146 ^ var34)) {
                  int var38 = 1564939281 ^ var34;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 817355699 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1828624402 ^ var34)) {
                     var38 = 1734916577 ^ var34;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1206571008 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (429191150 ^ var34)) {
                        var38 = 1069403248 ^ var34;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -953960406 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1661081121 ^ var34)) {
                           var38 = 2076361867 ^ var34;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -834221510 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1988246293 ^ var34)) {
                              var38 = 530023454 ^ var34;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1560495419 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (146618330 ^ var34)) {
                                 var38 = 360234782 ^ var34;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1751642477 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (752259024 ^ var34)
                                    )
                                  {
                                    var38 = 864222775 ^ var34;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 2054334656
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (549292082 ^ var34)) {
                                       var38 = 1180380857 ^ var34;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1740923256
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1105393223 ^ var34)) {
                                          var38 = 2063072180 ^ var34;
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
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1407388768) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != (253022333 ^ var34));

         int var48 = 776642341 ^ var34;
         throw new IOException("double");
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1994141626) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != (880301230 ^ var34));

      int var47 = 196946223 ^ var34;
      throw new RuntimeException("double");
   }

   private boolean m1844(EntityPlayer var1) {
      int var17 = 15422534;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 123380272) {
         label209: {
            label221: {
               var17 = 1290851848;
               if (this.f1879 != null) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1736880194) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1736880194) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 591815556
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 327941058
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1288142029
                     );

                     throw new IOException("double");
                  }

                  var17 = 1608474850;
                  if (var1 != null) {
                     var17 = 321497000;
                     int var8 = this.f1879.getEntityId();
                     int var13 = var1.getEntityId();
                     if (var8 != var13) {
                        var17 = m1852(var17, 1283583496);
                        byte var43 = (byte)(1604864416 ^ var17);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -45986558) {
                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1219155957) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (235046209 ^ var17)) {
                                 int var30 = 544566651 ^ var17;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -45986558 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (2054668021 ^ var17)) {
                                    var30 = 136553724 ^ var17;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }

                        int var29 = 692251809 ^ var17;
                        return (boolean)var43;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1722991296) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1722991296) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1636436560);

                        throw new IllegalAccessException("double");
                     }

                     var17 = 718972330;
                     byte var9 = 1;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1456811345) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1456811345) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 198977907);

                        throw new RuntimeException("double");
                     }

                     var17 = m1852(var17, 2057165744);

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17) != 193647637) {
                           throw null;
                        }

                        throw new IOException();
                     } catch (IOException var18) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var17)) {
                           case -2110000942:
                              var17 = 70266583 ^ var17;
                              break;
                           case 1066837826:
                              var17 = 327517221 ^ var17;
                              break;
                           default:
                              throw new IOException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1548056982) {
                        break label221;
                     }

                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                           case 61307130:
                              int var10000 = 580777420 ^ var17;
                              return (boolean)var9;
                           case 1491045966:
                           default:
                              break label221;
                           case 1874276990:
                              break;
                           case 1946956189:
                              return (boolean)var9;
                        }
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -17103086) {
                     break label209;
                  }

                  var17 = 351247089;
               } else {
                  var17 = 351247089;
               }

               EntityPlayer var11 = this.f1879;
               if (var11 != var1) {
                  var17 = m1852(var17, 773628313);
                  byte var44 = (byte)(989018984 ^ var17);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -677782719) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -677782719) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != (1986732116 ^ var17));

                     int var42 = 261544270 ^ var17;
                     throw new IOException("double");
                  }

                  int var41 = 284184773 ^ var17;
                  return (boolean)var44;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1484990584) {
                  var17 = 698244997 ^ var17;
                  byte var12 = (byte)(1030866293 ^ var17);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -343004255) {
                     break label209;
                  }

                  var17 = m1852(var17, 2130754060);

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17) != 12297353) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var19) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var17)) {
                        case 327941058:
                           var17 = m1852(var17, 1177755974);
                           break;
                        case 1919853617:
                           var17 = m1852(var17, 705661624);
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 571666928) {
                     m1852(var17, 776025491);
                     return (boolean)var12;
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1343970665) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (2073547619 ^ var17)) {
                  int var32 = 918095745 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1484990584 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (334591468 ^ var17)) {
                     var32 = 732147435 ^ var17;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -2110000942 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1256439545 ^ var17)) {
                        var32 = 471869803 ^ var17;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1066837826 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1829179656 ^ var17)) {
                           var32 = 1763658604 ^ var17;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1548056982 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1127068106 ^ var17)) {
                              var32 = 549958463 ^ var17;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 571666928 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1698001061 ^ var17)) {
                                 var32 = 1891941830 ^ var17;
                                 throw new IllegalAccessException();
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -343004255) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (104495031 ^ var17)) {
               int var38 = 2054225749 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -17103086 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1352234638 ^ var17)) {
                  var38 = 1824384246 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1919853617 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (440736323 ^ var17)) {
                     var38 = 968840306 ^ var17;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 123380272) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1485186403);

         throw new IllegalAccessException("double");
      }
   }

   private void m1845() {
      int var9 = 1854713934;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1952809587) {
         var9 = 1104227180;
         boolean var2 = false;
         this.f1882 = var2;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 243882850) {
            var9 = 671293102;
            byte var5 = -1;
            this.f1883 = var5;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1075377521) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -467384592) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 2127131426
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1075377521
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 2012690274
               );

               throw new RuntimeException("double");
            }

            var9 = 1639769573;
            boolean var6 = false;
            this.f1884 = var6;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 233254699) {
               return;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1952809587) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1309714575 ^ var9)) {
            int var10000 = 1932107636 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 243882850 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1564387897 ^ var9)) {
               var10000 = 1721333858 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 233254699 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (78101490 ^ var9)) {
                  var10000 = 668240943 ^ var9;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   private C248.TargetState m1846(EntityPlayer var1, int var2) {
      int var32;
      label88: {
         var32 = 771335639;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 1875717817) {
            var32 = 1129617381;
            Map var7 = this.f1878;
            Integer var22 = var1.getEntityId();
            C248.TargetState var6 = (C248.TargetState)var7.get(var22);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 447004458) {
               break label88;
            }

            var32 = 1407126659;
            if (var6 != null) {
               m1852(var32, 737203733);
               return var6;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1627888614) {
               var32 = 2038598000;
               C248.TargetState var11 = new C248.TargetState();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -871085181) {
                  var32 = 1071505120;
                  if (this.f1874.isEnabled()) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -17893631) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -17893631) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 617253580);

                        throw new IllegalAccessException("double");
                     }

                     var32 = 2038780385;
                     int var24 = var1.hurtTime;
                     C248.TargetState.access$202(var11, var24);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -869626101) {
                        break label88;
                     }

                     var32 = 1077931963;
                  } else {
                     var32 = 1077931963;
                  }

                  Map var18 = this.f1878;
                  Integer var27 = var1.getEntityId();
                  var18.put(var27, var11);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 33521114) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 33521114) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != (486371068 ^ var32));

                     int var37 = 1258715714 ^ var32;
                     throw new IOException("double");
                  }

                  int var36 = 940586285 ^ var32;
                  return var11;
               }
               break label88;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1875717817) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1800962586 ^ var32)) {
               int var10000 = 778910398 ^ var32;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1627888614 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (755499364 ^ var32)) {
                  var10000 = 1196573248 ^ var32;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1048652621) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1748487705 ^ var32)) {
            int var38 = 1369824204 ^ var32;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -869626101 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1870559028 ^ var32)) {
               var38 = 1961182476 ^ var32;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -871085181 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1484076418 ^ var32)) {
                  var38 = 137229658 ^ var32;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 447004458 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1336689865 ^ var32)) {
                     var38 = 1920042960 ^ var32;
                     throw new IOException();
                  }
               }
            }
         }
      }
   }

   private void m1847() {
      int var30;
      label179: {
         label178: {
            label190: {
               var30 = 897916581;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -1406601943) {
                  var30 = 1699098215;
                  Iterator var3 = this.f1878.entrySet().iterator();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 707883835) {
                     var30 = 487169887;

                     label175:
                     while (true) {
                        if (var3.hasNext() == (487169887 ^ var30)) {
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30)) {
                                 case 138590657:
                                    int var46 = 70085412 ^ var30;
                                    return;
                                 case 834430585:
                                 default:
                                    break label190;
                                 case 1694665914:
                                    return;
                                 case 1876856272:
                              }
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -397608200) {
                           break label178;
                        }

                        var30 ^= 923109701;
                        Entry var4 = (Entry)var3.next();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1348514001) {
                           break label178;
                        }

                        var30 ^= 1042996196;
                        WorldClient var15 = mc.theWorld;
                        int var27 = (Integer)var4.getKey();
                        Entity var5 = var15.getEntityByID(var27);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1590267920) {
                           break label178;
                        }

                        label185: {
                           var30 ^= 14253607;
                           if (var5 instanceof EntityPlayer != (352302041 ^ var30)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1476550968) {
                                 break label178;
                              }

                              var30 ^= 863837719;
                              if (var5.isDead == (662875598 ^ var30)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1008037489) {
                                    break;
                                 }

                                 var30 ^= 1036352957;
                                 if (((EntityPlayer)var5).deathTime == (440914035 ^ var30)) {
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30)) {
                                          case 48970137:
                                             var30 ^= 827048911;
                                             break label185;
                                          case 1349293140:
                                          default:
                                             break label175;
                                          case 1557269832:
                                             break;
                                          case 1787183403:
                                             break label185;
                                       }
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -767655016) {
                                    break label178;
                                 }

                                 var30 ^= 1136896802;
                              } else {
                                 var30 = m1852(var30, 2114377375);
                              }
                           } else {
                              var30 ^= 1299957896;
                           }

                           var3.remove();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -870065526) {
                              break label190;
                           }

                           var30 ^= 1921542381;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1482726881) {
                           break label179;
                        }

                        var30 = 1881282461 ^ var30;

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30) != 11107537) {
                              throw null;
                           }

                           throw new IllegalAccessException();
                        } catch (IllegalAccessException var31) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var30)) {
                              case -646962934:
                                 var30 = 1799568232 ^ var30;
                                 break;
                              case 1273207377:
                                 var30 = m1852(var30, 420563971);
                                 break;
                              default:
                                 throw new IOException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -2090206647) {
                              break label179;
                           }

                           var30 ^= 761569302;
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1406601943) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (303595102 ^ var30)) {
                     int var10000 = 1880169709 ^ var30;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 707883835 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1261664891 ^ var30)) {
                        var10000 = 172530422 ^ var30;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1008037489 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (748879580 ^ var30)) {
                           var10000 = 1881612467 ^ var30;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -870065526) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1989924783 ^ var30)) {
                  int var43 = 1268995171 ^ var30;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -646962934 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (304740977 ^ var30)) {
                     var43 = 603475831 ^ var30;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1273207377 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (557544410 ^ var30)) {
                        var43 = 112765351 ^ var30;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1590267920) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1921097276 ^ var30)) {
               int var37 = 1133255019 ^ var30;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1348514001 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (2033287437 ^ var30)) {
                  var37 = 826736346 ^ var30;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -1476550968 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (240253753 ^ var30)) {
                     var37 = 1736075098 ^ var30;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -397608200 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (247801551 ^ var30)) {
                        var37 = 604060087 ^ var30;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -767655016 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1080989947 ^ var30)) {
                           var37 = 352934101 ^ var30;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -920149032 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1621519948 ^ var30)) {
                              var37 = 349196425 ^ var30;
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
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -2090206647) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1483488553 ^ var30)) {
            int var35 = 1729582423 ^ var30;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1482726881 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1861257440 ^ var30)) {
               var35 = 1474025463 ^ var30;
               throw new RuntimeException("double");
            }
         }
      }
   }

   private void m1848() {
      int var7 = 475998478;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -486979472) {
         var7 = 452117553;
         this.f1886 = null;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -678026872) {
            var7 = 1963963347;
            this.f1887 = null;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1468162405) {
               return;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -486979472) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (616281122 ^ var7)) {
            int var10000 = 275331924 ^ var7;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -678026872 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1178436369 ^ var7)) {
               var10000 = 1752229255 ^ var7;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1468162405 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1081907857 ^ var7)) {
                  var10000 = 1248893297 ^ var7;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 596539627 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (2081491886 ^ var7)) {
                     var10000 = 978301370 ^ var7;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   private void m1849() {
      int var15;
      label66: {
         var15 = 852561132;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1769445535) {
            var15 = 1439116583;
            this.f1879 = null;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1371969222) {
               var15 = 1202296041;
               this.f1878.clear();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1028433738) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1028433738) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 453237708);

                  throw new IllegalAccessException("double");
               }

               var15 = 1151294841;
               byte var9 = 0;
               this.f1880 = var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 620424138) {
                  break label66;
               }

               var15 = 773211358;
               boolean var10 = false;
               this.f1881 = var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1890723569) {
                  var15 = 1074558918;
                  this.m1845();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 6536754) {
                     break label66;
                  }

                  var15 = 988825056;
                  this.m1848();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -679334143) {
                     return;
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1890723569) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1894675312 ^ var15)) {
               int var10000 = 12738489 ^ var15;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -679334143 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1854150029 ^ var15)) {
                  var10000 = 219717913 ^ var15;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1769445535 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (511011927 ^ var15)) {
                     var10000 = 586129416 ^ var15;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1371969222 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (841657129 ^ var15)) {
                        var10000 = 2024093992 ^ var15;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 6536754) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1237309435 ^ var15)) {
            int var19 = 617460050 ^ var15;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 620424138 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1113060992 ^ var15)) {
               var19 = 33752773 ^ var15;
               throw new RuntimeException("double");
            }
         }
      }
   }

   static {
      f1891[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1891[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1891[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f1891[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f1891[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f1891[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f1891[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f1891[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1891[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1891[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1891[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f1891[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f1891[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f1891[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1891[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var3 = new Random(4897663698942852843L).nextInt();
      f1888 = -1968337900 ^ var3;
   }

   public static String tbthcvuhru(byte[] var0, int var1) {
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
         byte[] var28 = f1890;
         int var35 = f1890.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m1850() {
      return new byte[]{
         37,
         9,
         81,
         113,
         38,
         101,
         19,
         19,
         58,
         83,
         123,
         68,
         22,
         92,
         9,
         18,
         38,
         78,
         50,
         53,
         67,
         3,
         62,
         96,
         20,
         108,
         111,
         31,
         116,
         97,
         48,
         105,
         106,
         31,
         14,
         80,
         104,
         109,
         19,
         70
      };
   }

   private static byte[] m1851() {
      return new byte[]{-22, -59, 97, 11, 23, 32, 36, 73, 15, 31, 74, 30, 38, 6, 56, 68, 17, 17, 7, 126};
   }

   private static int m1852(int var0, int var1) {
      return var0 ^ var1;
   }

   private static enum ClickType {
      VALID_HIT,
      BLOCK_INTERACTION,
      MISSED_SWING;

      private static String f1446 = ByteBuffer.wrap(m1228()).asCharBuffer().toString();

      private ClickType() {
         int var8 = 1464624580;
         super(var1, var2);

         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var8)) {
               case 94141881:
               default:
                  throw new IllegalAccessException();
               case 153375335:
               case 1797055615:
                  return;
               case 357111554:
            }
         }
      }

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         int var19 = 1967214449;
         String var1 = rksapaakfv(m1227(), var19);
         byte var2 = 0;
         C248.ClickType var0 = new C248.ClickType();
         VALID_HIT = var0;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1442153589) {
            var19 = 563091369;
            String var7 = rksapaakfv(m1225(), var19);
            byte var12 = 1;
            C248.ClickType var3 = new C248.ClickType();
            BLOCK_INTERACTION = var3;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 209763657) {
               var19 = 1431586883;
               String var8 = rksapaakfv(m1226(), var19);
               byte var13 = 2;
               C248.ClickType var4 = new C248.ClickType();
               MISSED_SWING = var4;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1432206822) {
                  C248.ClickType[] var6 = new C248.ClickType[3];
                  byte var9 = 0;
                  C248.ClickType var14 = VALID_HIT;
                  var6[var9] = var14;
                  byte var10 = 1;
                  C248.ClickType var15 = BLOCK_INTERACTION;
                  var6[var10] = var15;
                  byte var11 = 2;
                  C248.ClickType var16 = MISSED_SWING;
                  var6[var11] = var16;
                  return;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 2109935625) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1138671740 ^ var19)) {
                  int var10000 = 1439850773 ^ var19;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1432206822 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (458718042 ^ var19)) {
                     var10000 = 68210287 ^ var19;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 209763657 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (523011503 ^ var19)) {
                        var10000 = 712968647 ^ var19;
                        throw new IOException();
                     }
                  }
               }
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1442153589) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 833893084);

            throw new IOException("double");
         }
      }

      public static String rksapaakfv(byte[] var0, int var1) {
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
         String var29 = f1446;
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

      private static byte[] m1225() {
         return new byte[]{0, 0, 0, 17, 0, 0, 0, 0};
      }

      private static byte[] m1226() {
         return new byte[]{0, 0, 0, 12, 0, 0, 0, 17};
      }

      private static byte[] m1227() {
         return new byte[]{0, 0, 0, 9, 0, 0, 0, 29};
      }

      private static byte[] m1228() {
         return new byte[]{
            53,
            116,
            51,
            124,
            57,
            126,
            51,
            117,
            57,
            126,
            54,
            108,
            48,
            112,
            49,
            125,
            54,
            109,
            53,
            115,
            51,
            98,
            57,
            112,
            51,
            117,
            57,
            97,
            54,
            122,
            48,
            118,
            49,
            125,
            49,
            121,
            51,
            120,
            53,
            107,
            54,
            107,
            56,
            118,
            49,
            112,
            51,
            110,
            53,
            107,
            54,
            111,
            56,
            122,
            49,
            122,
            51,
            118,
            49,
            111,
            54,
            118,
            50,
            125,
            52,
            125,
            52,
            125,
            49,
            102,
            54,
            127,
            50,
            120,
            52,
            96
         };
      }
   }

   private static final class TargetState {
      private boolean f2486;
      private int f2487;
      private int f2488;
      private int f2489;
      private int f2490;
      private int f2491;
      private int f2492;
      private int f2493;
      private static int f2494;
      private transient int f2495;
      private static String f2496 = ByteBuffer.wrap(m2572()).asCharBuffer().toString();
      private static String[] f2497 = new String[15];

      private TargetState() {
         int var14 = 87373320;
         super();
         m2573(var14, 2072565364);
         var14 = 2126372988;
         this.f2495 = 583193708 ^ f2494;

         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14)) {
               case 93297741:
                  var14 = 388687651;
               case 1171039431:
                  var14 = 738093700 ^ var14;
                  this.f2487 = -1;
                  var14 = 1848407973 ^ var14;
                  this.f2488 = -1;
                  var14 = 877815296 ^ var14;
                  this.f2489 = -1;
                  var14 = 110460082 ^ var14;
                  this.f2490 = -1;
                  int var10000 = 2145324569 ^ var14;
                  this.f2492 = -1;
                  return;
               case 1009099806:
                  break;
               case 1177165837:
               default:
                  throw new IllegalAccessException();
            }
         }
      }

      static {
         f2497[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
         f2497[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
         f2497[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
         f2497[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
         f2497[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
         f2497[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
         f2497[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
         f2497[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
         f2497[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
         f2497[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
         f2497[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
         f2497[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
         f2497[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
         f2497[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
         f2497[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
         int var3 = new Random(-6124341799102852236L).nextInt();
         f2494 = -1844585320 ^ var3;
      }

      public static String zlvzdneyrb(byte[] var0, int var1) {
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
         String var29 = f2496;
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

      private static byte[] m2572() {
         return new byte[0];
      }

      private static int m2573(int var0, int var1) {
         return var0 ^ var1;
      }
   }
}
