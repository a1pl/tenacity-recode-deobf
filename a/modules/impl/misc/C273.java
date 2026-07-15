package a.modules.impl.misc;

import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.Random;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiScreenBook;
import net.minecraft.event.ClickEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.StringUtils;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C273 extends C72 {
   private final C295 f1594;
   private final C466 f1595;
   private final C295 f1596;
   private final C60 f1597;
   private final C52 f1598;
   private final C52 f1599;
   private final C52 f1600;
   private final C52 f1601;
   private final C295 f1602;
   private final C295 f1603;
   private static final String f1604 = "hypixelBookOverride";
   private static final String f1605 = "Please read and agree to our policies and rules to continue playing on the Hypixel Server.";
   private static final String f1606 = "/policies accept";
   private final C311 f1607;
   private String f1608;
   private final C311 f1609;
   private final C311 f1610;
   private GuiScreenBook f1611;
   private static int f1612;
   private transient int f1613;
   private static byte[] f1614 = m1408();
   private static String[] f1615 = new String[15];

   public C273() {
      int var159 = 532228070;
      C16 var3 = C16.MISC;
      super("AutoHypixel", var3, "stuff for hypixel");

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var159)) {
            case 225878772:
            case 554249911:
               this.f1613 = 1122781282 ^ f1612;
               C295 var41 = new C295("AutoGG", true);
               this.f1594 = var41;
               C466 var42 = new C466("AutoGG Message", "gg");
               this.f1595 = var42;
               C295 var43 = new C295("AutoPlay", true);
               this.f1596 = var43;
               C60 var44 = new C60("AutoPlay Delay", 2.5, 8.0, 1.0, 0.5);
               this.f1597 = var44;
               String[] var127 = new String[]{"Auto", "Skywars", "Bedwars"};
               C52 var45 = new C52("Game", "Auto", var127);
               this.f1598 = var45;
               String[] var129 = new String[]{"Solo", "Doubles"};
               C52 var46 = new C52("SW Mode", "Solo", var129);
               this.f1599 = var46;
               String[] var131 = new String[]{"Normal", "Insane", "Ranked"};
               C52 var47 = new C52("SW Type", "Insane", var131);
               this.f1600 = var47;
               String[] var133 = new String[]{"Solo", "Doubles", "Triples", "Quads"};
               C52 var48 = new C52("BW Mode", "Solo", var133);
               this.f1601 = var48;
               C295 var49 = new C295("Auto /l on ban", false);
               this.f1602 = var49;
               C295 var50 = new C295("Auto Agree TOS", false);
               this.f1603 = var50;
               C311 var51 = new C311();
               this.f1607 = var51;
               this.f1608 = null;
               C311 var53 = new C311();
               this.f1609 = var53;
               C311 var54 = new C311(0L);
               this.f1610 = var54;
               C466 var29 = this.f1595;
               C295 var56 = this.f1594;
               Predicate var69 = C381.BOOLEAN_CONDITION;
               var29.addParent(var56, var69);
               C60 var31 = this.f1597;
               C295 var58 = this.f1596;
               Predicate var70 = C381.BOOLEAN_CONDITION;
               var31.addParent(var58, var70);
               C52 var33 = this.f1598;
               C295 var60 = this.f1596;
               Predicate var71 = C381.BOOLEAN_CONDITION;
               var33.addParent(var60, var71);
               C52 var35 = this.f1599;
               C52 var62 = this.f1598;
               Predicate var72 = var0 -> {
                  int var6 = 377663115;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1273662376) {
                     var6 = 718392872;
                     String var2 = sqgmqnpmcw(m1411(), var6);
                     return var0.is(var2);
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1273662376) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 408551647
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1452175681
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 58511112
                     );

                     throw new IllegalAccessException();
                  }
               };
               var35.addParent(var62, var72);
               C52 var37 = this.f1600;
               C52 var64 = this.f1598;
               Predicate var73 = var0 -> {
                  int var6 = 582514017;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 365144841) {
                     var6 = 813550027;
                     String var2 = sqgmqnpmcw(m1410(), var6);
                     return var0.is(var2);
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -2081534375) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1688459455
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 365144841
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1533430960
                     );

                     throw new IOException();
                  }
               };
               var37.addParent(var64, var73);
               C52 var39 = this.f1601;
               C52 var66 = this.f1598;
               Predicate var74 = var0 -> {
                  int var6 = 281593834;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -2042216624) {
                     var6 = 1270005281;
                     String var2 = sqgmqnpmcw(m1409(), var6);
                     return var0.is(var2);
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -2042216624) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1103267877
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1570107658
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1222385192
                     );

                     throw new IllegalAccessException();
                  }
               };
               var39.addParent(var66, var74);
               C41[] var68 = new C41[10];
               C295 var108 = this.f1594;
               var68[0] = var108;
               C466 var110 = this.f1595;
               var68[1] = var110;
               C295 var112 = this.f1596;
               var68[2] = var112;
               C60 var114 = this.f1597;
               var68[3] = var114;
               C52 var116 = this.f1598;
               var68[4] = var116;
               C52 var118 = this.f1599;
               var68[5] = var118;
               C52 var120 = this.f1600;
               var68[6] = var120;
               C52 var122 = this.f1601;
               var68[7] = var122;
               C295 var124 = this.f1602;
               var68[8] = var124;
               C295 var126 = this.f1603;
               var68[9] = var126;
               this.addSettings(var68);
               return;
            case 2016822426:
            default:
               throw new IOException();
            case 2141767497:
         }
      }
   }

   @Override
   public void onEnable() {
      int var12 = 1573427512;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -297481790) {
         var12 = 1158403429;
         super.onEnable();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 677292842) {
            var12 = 1947315301;
            this.f1608 = null;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1601346773) {
               var12 = 746956661;
               this.f1607.reset();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1680685993) {
                  var12 = 1451760810;
                  this.f1609.reset();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1270815406) {
                     var12 = 2138686031;
                     this.f1611 = null;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -70380933) {
                        return;
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -70380933) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1119887162);

                     throw new IllegalAccessException("double");
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1270815406) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1151280373);

                  throw new IllegalAccessException("double");
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1310600003) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (246096103 ^ var12)) {
               int var10000 = 502519930 ^ var12;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 1680685993 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (1022149332 ^ var12)) {
                  var10000 = 1525666686 ^ var12;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 677292842 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (755343979 ^ var12)) {
                     var10000 = 401068304 ^ var12;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1601346773 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == (616619247 ^ var12)) {
                        var10000 = 1217884397 ^ var12;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -297481790) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1079102081);

         throw new IllegalAccessException("double");
      }
   }

   @Override
   public void onDisable() {
      int var8 = 461553872;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -602536320) {
         var8 = 167973431;
         super.onDisable();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1343787448) {
            var8 = 1805307613;
            this.f1608 = null;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1557559019) {
               var8 = 221861132;
               this.f1611 = null;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1774889056) {
                  return;
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1774889056) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1953782537);

               throw new IllegalAccessException("double");
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1557559019) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (182283011 ^ var8)) {
            int var10000 = 1027332986 ^ var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1343787448 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (17641514 ^ var8)) {
               var10000 = 1065643284 ^ var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -307104928 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1864246342 ^ var8)) {
                  var10000 = 1742501641 ^ var8;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -602536320 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1223001461 ^ var8)) {
                     var10000 = 287355663 ^ var8;
                     throw new IOException();
                  }
               }
            }
         }
      }
   }

   @Override
   public void onWorldEvent(C102 var1) {
      int var14 = 1211529218;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1102299154) {
         var14 = 881814091;
         if (var1 instanceof C102.Load) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1535421863) {
               var14 = 716283375;
               this.f1608 = null;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1435299705) {
                  var14 = 1835015193;
                  this.f1607.reset();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1795219659) {
                     var14 = 1488014638;
                     this.f1609.reset();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -980784782) {
                        var14 = 1183844823;
                        this.f1611 = null;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 880823994) {
                           return;
                        }
                     }
                  }
               }
            }
         } else {
            label58:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var14)) {
                  case 97905022:
                  case 2040757851:
                     return;
                  case 1474384777:
                  default:
                     break label58;
                  case 2131256106:
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1795219659) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1457745 ^ var14)) {
            int var10000 = 2084266018 ^ var14;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1102299154 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1709074808 ^ var14)) {
               var10000 = 983435460 ^ var14;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 880823994 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1188600854 ^ var14)) {
                  var10000 = 934184332 ^ var14;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -980784782 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1043504014 ^ var14)) {
                     var10000 = 325704039 ^ var14;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1535421863 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (500580034 ^ var14)) {
                        var10000 = 866764316 ^ var14;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1435299705 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (233377107 ^ var14)) {
                           var10000 = 84699583 ^ var14;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void onTickEvent(C320 var1) {
      int var32 = 909699979;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1312334759) {
         var32 = 1462174591;
         if (!this.f1603.isEnabled()) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1187505158) {
               var32 = 1153828795;
               this.f1611 = null;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 640695770) {
                  return;
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 640695770) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 785493792);

               throw new IllegalAccessException("double");
            }
         } else {
            var32 = m1461(var32, 1779811520);
            C311 var9 = this.f1610;
            if (var9.hasTimeElapsed(1000L) == (1026738111 ^ var32)) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -376029703) {
                  int var51 = 111531844 ^ var32;
                  return;
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -376029703) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != (416907179 ^ var32));

               int var50 = 9601424 ^ var32;
               throw new IOException("double");
            }

            var32 = m1461(var32, 415013997);
            if (mc.currentScreen instanceof GuiScreenBook == (630086610 ^ var32)) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 745725585) {
                  var32 = 246526012 ^ var32;
                  this.f1611 = null;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 1509908337) {
                     int var38 = 1634539908 ^ var32;
                     return;
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -591886375) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1152930462 ^ var32)) {
                        int var10000 = 1002162034 ^ var32;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 1509908337 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1377011265 ^ var32)) {
                           var10000 = 252673309 ^ var32;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            } else {
               var32 = m1461(var32, 574443659);
               GuiScreenBook var4 = (GuiScreenBook)mc.currentScreen;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1033394888) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1033394888) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != (344875954 ^ var32));

                  int var49 = 1355715718 ^ var32;
                  throw new IOException("double");
               }

               var32 = 1614638351 ^ var32;
               GuiScreenBook var27 = this.f1611;
               if (var4 == var27) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 1014182579) {
                     int var39 = 530437668 ^ var32;
                     return;
                  }
               } else {
                  var32 ^= 698319889;
                  if (this.m1402(var4) == (1309794887 ^ var32)) {
                     m1461(var32, 990429435);
                     return;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 1888424506) {
                     var32 ^= 315018921;
                     this.f1611 = var4;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -424056974) {
                        var32 ^= 1211880414;
                        this.m1403();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1486358144) {
                           int var48 = 1643502988 ^ var32;
                           return;
                        }
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1486358144) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1675561867 ^ var32)) {
            int var40 = 1192951324 ^ var32;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -424056974 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1305770720 ^ var32)) {
               var40 = 259658994 ^ var32;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -580889159 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (2108221145 ^ var32)) {
                  var40 = 168827636 ^ var32;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 1888424506 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1756705351 ^ var32)) {
                     var40 = 1660999683 ^ var32;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 745725585 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (410140561 ^ var32)) {
                        var40 = 566205786 ^ var32;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1187505158 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1543819908 ^ var32)) {
                           var40 = 1691575457 ^ var32;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1312334759 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (303126191 ^ var32)) {
                              var40 = 1927192536 ^ var32;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 1014182579 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (2090273617 ^ var32)) {
                                 var40 = 1477038809 ^ var32;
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

   @Override
   public void onMotionEvent(C108 var1) {
      int var33;
      label97: {
         label96: {
            var33 = 270508171;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -2130901928) {
               var33 = 2109845083;
               if (!var1.isPre()) {
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33)) {
                        case 61291537:
                        case 722500958:
                           return;
                        case 1103214381:
                        default:
                           break label96;
                        case 1916346387:
                     }
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -301108517) {
                  break label97;
               }

               var33 = 1978937967;
               if (this.f1608 == null) {
                  return;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1348365445) {
                  break label96;
               }

               var33 = 1256946581;
               double var15 = this.f1597.getValue();
               double var7 = var15 * 1000.0;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1465638058) {
                  break label96;
               }

               var33 = 631696490;
               C311 var20 = this.f1607;
               long var27 = (long)var7;
               if (!var20.hasTimeElapsed(var27)) {
                  m1461(var33, 1928748587);
                  return;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 758604625) {
                  break label97;
               }

               var33 = 991653343;
               C129.send(this.f1608);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -656707847) {
                  break label96;
               }

               var33 = 1353139510;
               this.f1608 = null;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -2059785806) {
                  break label96;
               }

               var33 = 251735759;
               this.f1607.reset();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 2013886072) {
                  return;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 2013886072) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (86386046 ^ var33)) {
                  int var10000 = 810111790 ^ var33;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -2130901928 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (232442478 ^ var33)) {
                     var10000 = 1119716119 ^ var33;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1348365445) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (976491762 ^ var33)) {
               int var37 = 403460737 ^ var33;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1465638058 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (525046798 ^ var33)) {
                  var37 = 1942226812 ^ var33;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -2059785806 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (292140886 ^ var33)) {
                     var37 = 696843612 ^ var33;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -656707847 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1768222819 ^ var33)) {
                        var37 = 1856113878 ^ var33;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -301108517) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (505781076 ^ var33)) {
            int var35 = 1390940129 ^ var33;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 758604625 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1637036793 ^ var33)) {
               var35 = 1384729663 ^ var33;
               throw new IOException("double");
            }
         }
      }
   }

   @Override
   public void onChatReceivedEvent(C236 var1) {
      int var69 = 1265775817;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 1536271946) {
         var69 = 1144714227;
         if (C337.isGeniuneHypixel()) {
            label324: {
               label366: {
                  label367: {
                     label321: {
                        label368: {
                           label319: {
                              label318:
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 567779226) {
                                 var69 = 1900282994;
                                 if (mc.thePlayer == null) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -1977605229) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -1977605229) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 1659516349);

                                       throw new IOException("double");
                                    }

                                    return;
                                 }

                                 label315:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var69)) {
                                       case 34616260:
                                       default:
                                          break label319;
                                       case 192133592:
                                          var69 = 142702791;
                                          break label315;
                                       case 523541127:
                                          break;
                                       case 1999980342:
                                          break label315;
                                    }
                                 }

                                 String var5 = StringUtils.stripControlCodes(var1.message.getUnformattedText());
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 1141622328) {
                                    break label368;
                                 }

                                 var69 = 701136275 ^ var69;
                                 if (this.f1602.isEnabled() != (558564692 ^ var69)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 173550241) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 173550241) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != (1673034125 ^ var69));

                                       int var79 = 277534644 ^ var69;
                                       throw new IOException("double");
                                    }

                                    var69 = 500664970 ^ var69;
                                    String var3 = sqgmqnpmcw(m1417(), var69);
                                    if (var5.equals(var3) != (1016893406 ^ var69)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -454787343) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -454787343) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != (1334479789 ^ var69));

                                          int var78 = 1820547090 ^ var69;
                                          throw new RuntimeException("double");
                                       }

                                       var69 = 775646324 ^ var69;
                                       C129.send(sqgmqnpmcw(m1414(), var69));
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -1791025840) {
                                          break label367;
                                       }

                                       var69 ^= 1022610662;
                                       C134 var20 = C134.WARNING;
                                       String var53 = sqgmqnpmcw(m1415(), var69);
                                       String var4 = sqgmqnpmcw(m1416(), var69);
                                       C432.post(var20, var53, var4);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 1923185249) {
                                          int var10000 = 721076389 ^ var69;
                                          return;
                                       }
                                       break label321;
                                    }

                                    var69 = 1772577952 ^ var69;
                                 } else {
                                    var69 = m1461(var69, 1953558058);
                                 }

                                 if (this.f1594.isEnabled() != (1429990270 ^ var69)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -1444979726) {
                                       break label319;
                                    }

                                    var69 = 1801657513 ^ var69;
                                    if (this.m1399(var5) != (1046018007 ^ var69)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -221790535) {
                                          break label318;
                                       }

                                       var69 = 1881956827 ^ var69;
                                       C311 var27 = this.f1609;
                                       if (var27.hasTimeElapsed(5000L) != (1316263436 ^ var69)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 1940172898) {
                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -13451493) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (2047179267 ^ var69)) {
                                                   int var80 = 1071080480 ^ var69;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 1940172898
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (1510332258 ^ var69)) {
                                                      var80 = 786310703 ^ var69;
                                                      throw new RuntimeException("double");
                                                   }
                                                }
                                             }
                                          }

                                          var69 = 2106963764 ^ var69;
                                          StringBuilder var29 = new StringBuilder();
                                          String var57 = sqgmqnpmcw(m1412(), var69);
                                          StringBuilder var30 = var29.append(var57);
                                          String var60 = this.f1595.getString();
                                          C129.send(var30.append(var60).toString());
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -1626797631) {
                                             break label318;
                                          }

                                          var69 ^= 795519326;
                                          this.f1609.reset();
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -463715536) {
                                             break label318;
                                          }

                                          var69 = 1817675029 ^ var69;
                                       } else {
                                          var69 = m1461(var69, 1051237247);
                                       }
                                    } else {
                                       var69 = 1317337764 ^ var69;
                                    }
                                 } else {
                                    label293:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var69)) {
                                          case 86265215:
                                             var69 ^= 635954701;
                                             break label293;
                                          case 987895053:
                                             break;
                                          case 1672200753:
                                          default:
                                             break label321;
                                          case 1947498169:
                                             break label293;
                                       }
                                    }
                                 }

                                 if (this.f1596.isEnabled() == (1893469555 ^ var69)) {
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var69)) {
                                          case 178924242:
                                             int var103 = 1795628730 ^ var69;
                                             return;
                                          case 321743838:
                                             return;
                                          case 813727047:
                                          default:
                                             break label367;
                                          case 1635674113:
                                       }
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -2032112741) {
                                    break label366;
                                 }

                                 var69 = 1064202172 ^ var69;
                                 if (this.f1608 != null) {
                                    m1461(var69, 1416196358);
                                    return;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 2106791546) {
                                    var69 = 1801252480 ^ var69;
                                    IChatComponent var62 = var1.message;
                                    String var6 = this.m1397(var62);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 661938809) {
                                       break label366;
                                    }

                                    var69 ^= 869936145;
                                    if (var6 != null) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -1180368144) {
                                          var69 = 1534040569 ^ var69;
                                          this.m1401(var6);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 1658441018) {
                                             int var99 = 2000455844 ^ var69;
                                             return;
                                          }
                                          break label324;
                                       }
                                       break label368;
                                    }

                                    var69 = 1534928240 ^ var69;
                                    C52 var44 = this.f1598;
                                    String var63 = sqgmqnpmcw(m1413(), var69);
                                    if (var44.is(var63) != (1279886638 ^ var69)) {
                                       int var95 = 1469224679 ^ var69;
                                       return;
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 1649158514) {
                                       var69 = 1595607606 ^ var69;
                                       if (this.m1399(var5) == (324177688 ^ var69)) {
                                          m1461(var69, 143236305);
                                          return;
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -1701545792) {
                                          var69 = 332033859 ^ var69;
                                          String var7 = this.m1400();
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 80151256) {
                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 80151256) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (471850681 ^ var69)) {
                                                   int var93 = 1154777152 ^ var69;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 628588360
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (1761596109 ^ var69)) {
                                                      var93 = 914124149 ^ var69;
                                                      throw new RuntimeException("double");
                                                   }
                                                }
                                             }
                                          }

                                          var69 = 181631184 ^ var69;
                                          if (var7 == null) {
                                             int var92 = 294685506 ^ var69;
                                             return;
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 1381811288) {
                                             var69 = 455055640 ^ var69;
                                             this.m1401(var7);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -1969222504) {
                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -1969222504) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (1416516640 ^ var69)) {
                                                      int var90 = 2142712061 ^ var69;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -556229048
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (1795649127 ^ var69)) {
                                                         var90 = 153400140 ^ var69;
                                                         throw new IllegalAccessException("double");
                                                      }
                                                   }
                                                }
                                             }

                                             int var89 = 177148506 ^ var69;
                                             return;
                                          }
                                       }
                                       break label324;
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 2106791546) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (415385620 ^ var69)) {
                                    int var83 = 1738308391 ^ var69;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 1649158514
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (644441583 ^ var69)) {
                                       var83 = 1610029260 ^ var69;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 567779226
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (852180148 ^ var69)) {
                                          var83 = 706276623 ^ var69;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -1626797631
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (587491004 ^ var69)) {
                                             var83 = 596876310 ^ var69;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -463715536
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (774007710 ^ var69)) {
                                                var83 = 316428197 ^ var69;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -221790535
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (489850789 ^ var69)) {
                                                   var83 = 896706647 ^ var69;
                                                   throw new IOException();
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -1444979726) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != (1594040703 ^ var69));

                           int var106 = 1896831089 ^ var69;
                           throw new RuntimeException("double");
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -1180368144) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (387582034 ^ var69)) {
                              int var104 = 429972749 ^ var69;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 1141622328 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (1072776035 ^ var69)) {
                                 var104 = 195554894 ^ var69;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 1923185249) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != (1867005874 ^ var69));

                     int var82 = 1754389711 ^ var69;
                     throw new RuntimeException("double");
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -1791025840) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != (1774854302 ^ var69));

                  int var102 = 882600512 ^ var69;
                  throw new IOException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != -2032112741) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (1532909962 ^ var69)) {
                     int var100 = 1390909181 ^ var69;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 661938809 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (945809260 ^ var69)) {
                        var100 = 1155695950 ^ var69;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 1658441018) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (932788676 ^ var69)) {
                  int var96 = 855265802 ^ var69;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == 1381811288 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (13134860 ^ var69)) {
                     var96 = 355245184 ^ var69;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == -1701545792 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) == (1409013014 ^ var69)) {
                        var96 = 1558749387 ^ var69;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 1536271946) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var69) != 1953977036);

         throw new IOException("double");
      }
   }

   private String m1397(IChatComponent var1) {
      int var29 = 2121712045;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -206172821) {
         label201: {
            label229: {
               label199: {
                  label230: {
                     var29 = 1164653762;
                     ClickEvent var4 = this.m1398(var1);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 727295506) {
                        var29 = 1034087783;
                        if (var4 != null) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -317232327) {
                              return var4.getValue();
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -317232327) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1517909403);

                           throw new IllegalAccessException("double");
                        }

                        label195:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                              case 124491349:
                                 var29 = 837385740;
                                 break label195;
                              case 233969017:
                                 break;
                              case 1355722573:
                              default:
                                 break label230;
                              case 1415298273:
                                 break label195;
                           }
                        }

                        Iterator var5 = var1.getSiblings().iterator();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1890848671) {
                           break label199;
                        }

                        var29 ^= 517830966;

                        label188:
                        while (true) {
                           if (var5.hasNext() == (791938874 ^ var29)) {
                              m1461(var29, 947327207);
                              return null;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 2040543697) {
                              break label229;
                           }

                           var29 ^= 930053834;
                           IChatComponent var6 = (IChatComponent)var5.next();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1025781888) {
                              break label201;
                           }

                           var29 ^= 1512233094;
                           ClickEvent var26 = this.m1398(var6);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 332204978) {
                              break label201;
                           }

                           var29 ^= 36275895;
                           if (var26 != null) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 42024458) {
                                 int var37 = 1639649664 ^ var29;
                                 return var26.getValue();
                              }
                              break label201;
                           }

                           label178:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                                 case 211488085:
                                    var29 ^= 194261117;
                                 case 2022450467:
                                    break label178;
                                 case 2106238626:
                                    break;
                                 case 2135135712:
                                 default:
                                    break label199;
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1579204066) {
                              break label229;
                           }

                           label171:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                                 case 46900792:
                                    var29 ^= 509691586;
                                    break label171;
                                 case 1209685394:
                                    break;
                                 case 1604540738:
                                    break label171;
                                 case 1833126874:
                                 default:
                                    break label188;
                              }
                           }

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29) != 99620929) {
                                 throw null;
                              }

                              throw new IOException();
                           } catch (IOException var30) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var29)) {
                                 case -1389720590:
                                    var29 ^= 635609136;
                                    break;
                                 case 1170422016:
                                    var29 ^= 2030016110;
                                    break;
                                 default:
                                    throw new RuntimeException("Error in hash");
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -2109765005) {
                                 break label230;
                              }

                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                                    case 144264605:
                                       break;
                                    case 160109504:
                                       var29 ^= 1601435252;
                                    case 884776211:
                                       continue label188;
                                    case 931193298:
                                    default:
                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1172783384) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (867323860 ^ var29)) {
                                             int var32 = 2103732802 ^ var29;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 257536521
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1364942177 ^ var29)) {
                                                var32 = 669567942 ^ var29;
                                                throw new IllegalAccessException("double");
                                             }
                                          }
                                       }
                                 }
                              }
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 727295506) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (1900967235 ^ var29));

                     int var10000 = 197132006 ^ var29;
                     throw new IOException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -2109765005) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (112132793 ^ var29)) {
                        int var34 = 1824493769 ^ var29;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1389720590 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (696128592 ^ var29)) {
                           var34 = 759969312 ^ var29;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1170422016 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (10430922 ^ var29)) {
                              var34 = 1771974486 ^ var29;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1890848671) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (1622811922 ^ var29));

               int var43 = 232427267 ^ var29;
               throw new RuntimeException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 2040543697) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (533286038 ^ var29)) {
                  int var41 = 1602201851 ^ var29;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1579204066 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (688581846 ^ var29)) {
                     var41 = 386246127 ^ var29;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1025781888) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (113701199 ^ var29)) {
               int var38 = 496558974 ^ var29;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 42024458 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1272749663 ^ var29)) {
                  var38 = 1467536581 ^ var29;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 332204978 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (522747697 ^ var29)) {
                     var38 = 944424778 ^ var29;
                     throw new RuntimeException();
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -206172821) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 2030150550);

         throw new IOException("double");
      }
   }

   private ClickEvent m1398(IChatComponent var1) {
      int var26;
      label214: {
         var26 = 1830035143;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1755379259) {
            var26 = 850924006;
            if (var1 == null) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -1782542543) {
                  return null;
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1782542543) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 247558106);

               throw new IllegalAccessException("double");
            }

            label188:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var26)) {
                  case 38047765:
                     var26 = 1863618265;
                  case 402474579:
                     break label214;
                  case 818224611:
                     break;
                  case 1352286530:
                  default:
                     break label188;
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1755379259) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != (745273041 ^ var26));

         int var10000 = 960114173 ^ var26;
         throw new IOException("double");
      }

      label170: {
         label200: {
            ChatStyle var4 = var1.getChatStyle();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 2024044235) {
               var26 = 1633111378 ^ var26;
               if (var4 == null) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1914575960) {
                     int var46 = 214115615 ^ var26;
                     return null;
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1914575960) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != (731199326 ^ var26));

                  int var45 = 1646913872 ^ var26;
                  throw new IOException("double");
               }

               label167:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var26)) {
                     case 178663305:
                        break;
                     case 195249310:
                        var26 ^= 1661908197;
                     case 1896712193:
                        ClickEvent var5 = var4.getChatClickEvent();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1785445235) {
                           break label170;
                        }

                        var26 ^= 1199882495;
                        if (var5 == null) {
                           m1461(var26, 1310294449);
                           return null;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1447935113) {
                           break label170;
                        }

                        var26 = 804853559 ^ var26;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 696583472) {
                           break label167;
                        }

                        var26 = 1730040733 ^ var26;
                        ClickEvent.Action var15 = var5.getAction();
                        ClickEvent.Action var3 = ClickEvent.Action.RUN_COMMAND;
                        if (var15 != var3) {
                           int var39 = 117359899 ^ var26;
                           return null;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 293050843) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 293050843) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != (1844560409 ^ var26));

                           int var38 = 1190905202 ^ var26;
                           throw new RuntimeException("double");
                        }

                        var26 = 1457793303 ^ var26;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1504259743) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1504259743) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != (1058448598 ^ var26));

                           int var37 = 835285136 ^ var26;
                           throw new IllegalAccessException("double");
                        }

                        var26 = 2018768175 ^ var26;
                        if (var5.getValue() == null) {
                           int var36 = 675879203 ^ var26;
                           return null;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1690925082) {
                           var26 ^= 1681618552;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1158859737) {
                              var26 ^= 336828190;
                              String var19 = var5.getValue();
                              String var23 = sqgmqnpmcw(m1418(), var26);
                              if (var19.startsWith(var23) == (1018285669 ^ var26)) {
                                 m1461(var26, 1482815557);
                                 return null;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -443649239) {
                                 int var35 = 2146839456 ^ var26;
                                 return var5;
                              }
                              break label170;
                           }
                        }
                     case 812017482:
                     default:
                        break label200;
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 2024044235) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (947832931 ^ var26)) {
                  int var30 = 352001916 ^ var26;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 696583472 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1131892508 ^ var26)) {
                     var30 = 432782598 ^ var26;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 336016544) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (2086356368 ^ var26)) {
               int var32 = 1769676541 ^ var26;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1690925082 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1181375201 ^ var26)) {
                  var32 = 900030021 ^ var26;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1158859737 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1672092230 ^ var26)) {
                     var32 = 1165433455 ^ var26;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 440348202) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1648485513 ^ var26)) {
            int var40 = 2092993709 ^ var26;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1447935113 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1592102497 ^ var26)) {
               var40 = 1522278761 ^ var26;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -443649239 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (156226508 ^ var26)) {
                  var40 = 77616640 ^ var26;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1906132411 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (2115944073 ^ var26)) {
                     var40 = 1045191146 ^ var26;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1785445235 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1646283879 ^ var26)) {
                        var40 = 1278914888 ^ var26;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      }
   }

   private boolean m1399(String var1) {
      int var46 = 730943029;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1552576937) {
         label377: {
            label376: {
               label403: {
                  var46 = 6609485;
                  if (var1 == null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 52875880) {
                        return false;
                     }
                  } else {
                     label401: {
                        label404: {
                           var46 = 824752673;
                           String var4 = var1.toLowerCase();
                           label370:
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1991913207) {
                              var46 = 925862243;
                              String var3 = sqgmqnpmcw(m1425(), var46);
                              if (!var4.contains(var3)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1183036647) {
                                    break label404;
                                 }

                                 var46 = 1791766198;
                                 String var33 = sqgmqnpmcw(m1428(), var46);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1449227699) {
                                    break label370;
                                 }

                                 var46 = 1223658754;
                                 if (!var4.contains(var33)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1199335442) {
                                       break label401;
                                    }

                                    var46 = 194134048;
                                    String var34 = sqgmqnpmcw(m1420(), var46);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1553072384) {
                                       break label401;
                                    }

                                    var46 = 39821425;
                                    if (!var4.contains(var34)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 318571400) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 318571400) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 656997419);

                                          throw new RuntimeException("double");
                                       }

                                       var46 = 1447355709;
                                       String var35 = sqgmqnpmcw(m1422(), var46);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1306056214) {
                                          break label370;
                                       }

                                       var46 = 1136333662;
                                       if (!var4.contains(var35)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 500734706) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 500734706) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1355362239);

                                             throw new RuntimeException("double");
                                          }

                                          var46 = 1955692784;
                                          String var36 = sqgmqnpmcw(m1423(), var46);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1534326909) {
                                             break label401;
                                          }

                                          var46 = 1653273776;
                                          if (!var4.contains(var36)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 341288323) {
                                                break label403;
                                             }

                                             var46 = 1414205033;
                                             String var37 = sqgmqnpmcw(m1429(), var46);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1571261622) {
                                                break label376;
                                             }

                                             var46 = 1646294434;
                                             if (!var4.contains(var37)) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 285453587) {
                                                   break label377;
                                                }

                                                var46 = 1018754058;
                                                String var38 = sqgmqnpmcw(m1427(), var46);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -439902127) {
                                                   break label370;
                                                }

                                                var46 = 702733893;
                                                if (!var4.contains(var38)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1326903849) {
                                                      break label370;
                                                   }

                                                   var46 = 1862908565;
                                                   String var39 = sqgmqnpmcw(m1419(), var46);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 2018366635) {
                                                      break label401;
                                                   }

                                                   var46 = 306802422;
                                                   if (!var4.contains(var39)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1840547920) {
                                                         break label401;
                                                      }

                                                      var46 = 574201645;
                                                      String var40 = sqgmqnpmcw(m1421(), var46);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 298645865) {
                                                         break label401;
                                                      }

                                                      var46 = 1784505765;
                                                      if (!var4.contains(var40)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1391144235) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1391144235) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 748825405);

                                                            throw new IllegalAccessException("double");
                                                         }

                                                         var46 = 217041415;
                                                         String var41 = sqgmqnpmcw(m1424(), var46);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1736331320) {
                                                            break label404;
                                                         }

                                                         var46 = 1922494949;
                                                         if (!var4.contains(var41)) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1799909589) {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1799909589) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 572493526);

                                                               throw new RuntimeException("double");
                                                            }

                                                            var46 = 1415479556;
                                                            String var42 = sqgmqnpmcw(m1426(), var46);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1561065438) {
                                                               break label377;
                                                            }

                                                            var46 = 160804035;
                                                            if (!var4.contains(var42)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1286432280) {
                                                                  break label401;
                                                               }

                                                               var46 = 1091864995;
                                                               String var43 = sqgmqnpmcw(m1430(), var46);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 144985370) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 144985370) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1864054920);

                                                                  throw new IOException("double");
                                                               }

                                                               var46 = 2100466364;
                                                               if (!var4.contains(var43)) {
                                                                  var46 = 1227027816;
                                                                  byte var32 = 0;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1226287938) {
                                                                     return (boolean)var32;
                                                                  }
                                                                  break label376;
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -376138269) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1097587603) {
                                                                     }
                                                                  } while (
                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1579796530
                                                                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -376138269
                                                                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 144313725
                                                                  );

                                                                  throw new RuntimeException("double");
                                                               }

                                                               var46 = 28151885;
                                                            } else {
                                                               var46 = m1461(var46, 137903246);
                                                            }
                                                         } else {
                                                            var46 = m1461(var46, 1933271464);
                                                         }
                                                      } else {
                                                         var46 = 28151885;
                                                      }
                                                   } else {
                                                      label337:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46)) {
                                                            case 57562293:
                                                               var46 = 28151885;
                                                               break label337;
                                                            case 154284596:
                                                            default:
                                                               break label401;
                                                            case 215712449:
                                                               break label337;
                                                            case 714367382:
                                                         }
                                                      }
                                                   }
                                                } else {
                                                   var46 = 28151885;
                                                }
                                             } else {
                                                var46 = 28151885;
                                             }
                                          } else {
                                             var46 = 28151885;
                                          }
                                       } else {
                                          label331:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46)) {
                                                case 54146621:
                                                   var46 = 28151885;
                                                case 601826116:
                                                   break label331;
                                                case 870128015:
                                                default:
                                                   break label403;
                                                case 1646475345:
                                             }
                                          }
                                       }
                                    } else {
                                       var46 = 28151885;
                                    }
                                 } else {
                                    var46 = m1461(var46, 1229069647);
                                 }
                              } else {
                                 var46 = 28151885;
                              }

                              byte var84 = (byte)(28151884 ^ var46);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 225215080) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 225215080) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != (1145003680 ^ var46));

                                 int var75 = 1257039736 ^ var46;
                                 throw new RuntimeException("double");
                              }

                              var46 = 817723869 ^ var46;

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var46) != 252769687) {
                                    throw null;
                                 }

                                 throw new IOException();
                              } catch (IOException var47) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var46)) {
                                    case -2004398975:
                                       var46 = 675673121 ^ var46;
                                       break;
                                    case -799715767:
                                       var46 = 593474680 ^ var46;
                                       break;
                                    default:
                                       throw new IOException("Error in hash");
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -894898808) {
                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 919808451) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (350326221 ^ var46)) {
                                          int var73 = 1075712528 ^ var46;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -894898808
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1964347736 ^ var46)) {
                                             var73 = 1906312461 ^ var46;
                                             throw new IOException("double");
                                          }
                                       }
                                    }
                                 }

                                 int var72 = 2140108937 ^ var46;
                                 return (boolean)var84;
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1449227699) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1083441036 ^ var46)) {
                                 int var65 = 1760020771 ^ var46;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -439902127 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (812582307 ^ var46)) {
                                    var65 = 1225814119 ^ var46;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1326903849
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (427278578 ^ var46)) {
                                       var65 = 2130121403 ^ var46;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1991913207
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1209500208 ^ var46)) {
                                          var65 = 83917883 ^ var46;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1306056214
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1959992898 ^ var46)) {
                                             var65 = 1943155302 ^ var46;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1183036647) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (442954047 ^ var46)) {
                              int var70 = 1668228775 ^ var46;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1736331320 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (166138497 ^ var46)) {
                                 var70 = 74029267 ^ var46;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1286432280) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (530302623 ^ var46)) {
                        int var76 = 1653102100 ^ var46;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1840547920 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (598062949 ^ var46)) {
                           var76 = 231294809 ^ var46;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1199335442 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (862420749 ^ var46)) {
                              var76 = 2143723251 ^ var46;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1534326909 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1861905336 ^ var46)) {
                                 var76 = 1893177806 ^ var46;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 52875880 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1494067373 ^ var46)) {
                                    var76 = 1403775257 ^ var46;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 298645865
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (895090961 ^ var46)) {
                                       var76 = 584158126 ^ var46;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1553072384
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (945312668 ^ var46)) {
                                          var76 = 951676556 ^ var46;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 2018366635
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1978369437 ^ var46)) {
                                             var76 = 1559735365 ^ var46;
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

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 341288323) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1872313655 ^ var46)) {
                     int var63 = 259518486 ^ var46;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -2004398975 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (697284239 ^ var46)) {
                        var63 = 569867330 ^ var46;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != -1571261622) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (112740856 ^ var46)) {
                  int var61 = 301780883 ^ var46;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == 1226287938 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (363421903 ^ var46)) {
                     var61 = 424602364 ^ var46;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 285453587) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (724817406 ^ var46)) {
               int var10000 = 1530530137 ^ var46;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == -1561065438 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) == (1318783161 ^ var46)) {
                  var10000 = 1757376384 ^ var46;
                  throw new IllegalAccessException("double");
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 1552576937) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var46) != 6516269);

         throw new RuntimeException("double");
      }
   }

   private String m1400() {
      String var5;
      int var89;
      label756: {
         label841: {
            label752: {
               label820: {
                  label821: {
                     label842: {
                        label843: {
                           label844: {
                              label845: {
                                 label825: {
                                    label738: {
                                       label737: {
                                          label777: {
                                             var89 = 1753037372;
                                             label711:
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == 1139397091) {
                                                byte var4;
                                                var89 = 1944031333;
                                                String var3 = this.f1598.getMode();
                                                var4 = -1;
                                                int var12 = var3.hashCode();
                                                label733:
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12 ^ var89)) {
                                                   case 101394712:
                                                      var89 = 322665982;
                                                      String var84 = sqgmqnpmcw(m1446(), var89);
                                                      if (var3.equals(var84)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != -1713639440) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != -1713639440) {
                                                               }
                                                            } while (
                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 1427750095
                                                                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 454125523
                                                                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 1280969443
                                                                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != -1184361704
                                                                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 1565713538
                                                            );

                                                            throw new RuntimeException("double");
                                                         }

                                                         var89 = 768928111;
                                                         var4 = 0;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 1856457593) {
                                                            break label842;
                                                         }

                                                         var89 = m1461(var89, 1797242109);

                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var89) != 153727745) {
                                                               throw null;
                                                            }

                                                            throw new IllegalAccessException();
                                                         } catch (IllegalAccessException var95) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var89)) {
                                                               case -2083445975:
                                                                  var89 = 817581369 ^ var89;
                                                                  break;
                                                               case 911912082:
                                                                  var89 = 1175076046 ^ var89;
                                                                  break;
                                                               default:
                                                                  throw new RuntimeException("Error in hash");
                                                            }
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 101403360) {
                                                            break label820;
                                                         }

                                                         var89 = 841589074 ^ var89;
                                                         break;
                                                      } else {
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var89)) {
                                                               case 88299303:
                                                                  var89 = 854116366;
                                                                  break label733;
                                                               case 205122684:
                                                                  break;
                                                               case 426807939:
                                                                  break label733;
                                                               case 1738656597:
                                                               default:
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 127695880) {
                                                                     }
                                                                  } while (
                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 1330139835
                                                                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 1866328704
                                                                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 293728121
                                                                  );

                                                                  throw new RuntimeException("double");
                                                            }
                                                         }
                                                      }
                                                   case 184191875:
                                                      label724:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var89)) {
                                                            case 8475676:
                                                               var89 = 1944401000;
                                                               break label724;
                                                            case 104585535:
                                                               break;
                                                            case 141823744:
                                                               break label724;
                                                            case 1596570779:
                                                            default:
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 698077339) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 1871969710);

                                                               throw new RuntimeException("double");
                                                         }
                                                      }

                                                      String var2 = sqgmqnpmcw(m1444(), var89);
                                                      if (var3.equals(var2) != (1944401000 ^ var89)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != -1624661181) {
                                                            break label711;
                                                         }

                                                         var89 ^= 214449886;
                                                         var4 = (byte)(2133658295 ^ var89);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != -110602829) {
                                                            break label845;
                                                         }

                                                         var89 ^= 1304806072;
                                                         break;
                                                      } else {
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var89)) {
                                                               case 9201260:
                                                                  var89 ^= 1091435622;
                                                               case 1883517260:
                                                                  break label733;
                                                               case 1884065890:
                                                                  break;
                                                               case 1891468489:
                                                               default:
                                                                  break label752;
                                                            }
                                                         }
                                                      }
                                                   default:
                                                      var89 = m1461(var89, 1094146155);
                                                }

                                                label707:
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4 ^ var89)) {
                                                   case 44249459:
                                                      var89 ^= 1289860478;
                                                      C52 var42 = this.f1600;
                                                      String var77 = sqgmqnpmcw(m1437(), var89);
                                                      if (var42.is(var77) != (2114551152 ^ var89)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == -263459965) {
                                                            var89 = 2035563885 ^ var89;
                                                            return sqgmqnpmcw(m1445(), var89);
                                                         }
                                                         break label737;
                                                      }

                                                      var89 = 729515376 ^ var89;
                                                      var5 = this.f1600.getMode().toLowerCase();
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != -1416118270) {
                                                         break label777;
                                                      }

                                                      byte var86;
                                                      var89 = 2107576193 ^ var89;
                                                      String var85 = this.f1599.getMode();
                                                      var86 = (byte)(-686684034 ^ var89);
                                                      int var53 = var85.hashCode();
                                                      label704:
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var53 ^ var89)) {
                                                         case 68949486:
                                                            var89 = 1010032793 ^ var89;
                                                            String var83 = sqgmqnpmcw(m1436(), var89);
                                                            if (var85.equals(var83) != (350099224 ^ var89)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != -1494173504) {
                                                                  break label777;
                                                               }

                                                               var89 = 1896695894 ^ var89;
                                                               var86 = (byte)(1708351311 ^ var89);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 781908595) {
                                                                  break label738;
                                                               }

                                                               var89 ^= 149664645;
                                                            } else {
                                                               var89 = m1461(var89, 2045180883);
                                                            }
                                                            break;
                                                         case 252231118:
                                                            var89 = m1461(var89, 1463705129);
                                                            String var78 = sqgmqnpmcw(m1432(), var89);
                                                            if (var85.equals(var78) != (2144577960 ^ var89)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != -23245501) {
                                                                  break label707;
                                                               }

                                                               var89 ^= 976310968;
                                                               var86 = (byte)(1172503312 ^ var89);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 790091906) {
                                                                  break label825;
                                                               }

                                                               var89 = 1389361523 ^ var89;

                                                               try {
                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var89) != 216474546) {
                                                                     throw null;
                                                                  }

                                                                  throw new IllegalAccessException();
                                                               } catch (IllegalAccessException var91) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var89)) {
                                                                     case -1184361704:
                                                                        var89 = m1461(var89, 542352120);
                                                                        break;
                                                                     case 1703912346:
                                                                        var89 = 2077185256 ^ var89;
                                                                        break;
                                                                     default:
                                                                        throw new RuntimeException("Error in hash");
                                                                  }
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != -1141570343) {
                                                                  break label752;
                                                               }

                                                               var89 ^= 1514556496;
                                                               break;
                                                            } else {
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var89)) {
                                                                     case 96081515:
                                                                        break;
                                                                     case 128608102:
                                                                        var89 ^= 317408611;
                                                                     case 1790169178:
                                                                        break label704;
                                                                     case 1792608692:
                                                                     default:
                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 1198504969) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != (1652281599 ^ var89));

                                                                        int var138 = 1553529871 ^ var89;
                                                                        throw new IOException("double");
                                                                  }
                                                               }
                                                            }
                                                         default:
                                                            var89 = m1461(var89, 1171594058);
                                                      }

                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var86 ^ var89)) {
                                                         case 60696561:
                                                            var89 = 493998634 ^ var89;
                                                            StringBuilder var58 = new StringBuilder();
                                                            String var79 = sqgmqnpmcw(m1434(), var89);
                                                            StringBuilder var59 = var58.append(var79);
                                                            return var59.append(var5).toString();
                                                         case 60696575:
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var89)) {
                                                                  case 60696561:
                                                                     var89 ^= 320093551;
                                                                     break label756;
                                                                  case 759674225:
                                                                     break;
                                                                  case 1813513264:
                                                                  default:
                                                                     break label738;
                                                                  case 1841234446:
                                                                     break label756;
                                                               }
                                                            }
                                                      }

                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var89)) {
                                                            case 60696561:
                                                               var89 ^= 694124593;
                                                            case 471048594:
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == 591095762) {
                                                                  var89 = m1461(var89, 2035348288);

                                                                  try {
                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var89) != 110884943) {
                                                                        throw null;
                                                                     }

                                                                     throw new IOException();
                                                                  } catch (IOException var90) {
                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var89)) {
                                                                        case -373490223:
                                                                           var89 = 1008019455 ^ var89;
                                                                           break;
                                                                        case 1866328704:
                                                                           var89 = 214238485 ^ var89;
                                                                           break;
                                                                        default:
                                                                           throw new IllegalAccessException("Error in hash");
                                                                     }
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == 152420904) {
                                                                     m1461(var89, 1648399551);
                                                                     return null;
                                                                  }
                                                                  break label841;
                                                               }
                                                               break label737;
                                                            case 120706689:
                                                            default:
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 1774675547) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != (1591511251 ^ var89));

                                                               int var139 = 1802541512 ^ var89;
                                                               throw new IOException("double");
                                                            case 809241495:
                                                         }
                                                      }
                                                   case 44249461:
                                                      byte var7;
                                                      var89 ^= 1066831477;
                                                      String var6 = this.f1601.getMode();
                                                      var7 = (byte)(-226379388 ^ var89);
                                                      int var22 = var6.hashCode();
                                                      label692:
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var22 ^ var89)) {
                                                         case 4560657:
                                                            var89 = 138619643 ^ var89;
                                                            String var76 = sqgmqnpmcw(m1441(), var89);
                                                            if (var6.equals(var76) != (87911552 ^ var89)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 703292416) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 703292416) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != (1582343070 ^ var89));

                                                                  int var122 = 212862886 ^ var89;
                                                                  throw new IOException("double");
                                                               }

                                                               var89 = 1509206806 ^ var89;
                                                               var7 = (byte)(1556727700 ^ var89);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != -431080270) {
                                                                  break label825;
                                                               }

                                                               label668:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var89)) {
                                                                     case 63352443:
                                                                        var89 ^= 2125074993;
                                                                        break label668;
                                                                     case 643055282:
                                                                        break;
                                                                     case 1009239360:
                                                                     default:
                                                                        break label844;
                                                                     case 1231168355:
                                                                        break label668;
                                                                  }
                                                               }

                                                               try {
                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var89) != 44126096) {
                                                                     throw null;
                                                                  }

                                                                  throw new RuntimeException();
                                                               } catch (RuntimeException var92) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var89)) {
                                                                     case 127695880:
                                                                        var89 ^= 1292722717;
                                                                        break;
                                                                     case 320777529:
                                                                        var89 = m1461(var89, 1872574523);
                                                                        break;
                                                                     default:
                                                                        throw new RuntimeException("Error in hash");
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 1878486242) {
                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 1878486242) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (1069325472 ^ var89)) {
                                                                           int var118 = 794355028 ^ var89;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == 559970730
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (1524458708 ^ var89)) {
                                                                              var118 = 1596941281 ^ var89;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == 920285794
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (1789936026 ^ var89)) {
                                                                                 var118 = 1484346119 ^ var89;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == -2109081845
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (291014347 ^ var89)) {
                                                                                    var118 = 2065280784 ^ var89;
                                                                                    throw new RuntimeException("double");
                                                                                 }
                                                                              }
                                                                           }
                                                                        }
                                                                     }
                                                                  }
                                                               }

                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var89)) {
                                                                     case 119382432:
                                                                        var89 ^= 1348102867;
                                                                        break label692;
                                                                     case 427722839:
                                                                     default:
                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 1703912346) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != (1636995124 ^ var89));

                                                                        int var117 = 1348959687 ^ var89;
                                                                        throw new IllegalAccessException("double");
                                                                     case 786055814:
                                                                        break;
                                                                     case 1337273018:
                                                                        break label692;
                                                                  }
                                                               }
                                                            } else {
                                                               var89 = m1461(var89, 412740559);
                                                               break;
                                                            }
                                                         case 50821062:
                                                            label654:
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var89)) {
                                                                  case 170173936:
                                                                     var89 ^= 893553039;
                                                                     break label654;
                                                                  case 1185510824:
                                                                     break;
                                                                  case 1501700141:
                                                                  default:
                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != -1757003663) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (1936928283 ^ var89)) {
                                                                           int var112 = 156559160 ^ var89;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == -332485016
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (1155937556 ^ var89)) {
                                                                              var112 = 1697789907 ^ var89;
                                                                              throw new RuntimeException("double");
                                                                           }
                                                                        }
                                                                     }
                                                                  case 1791593411:
                                                                     break label654;
                                                               }
                                                            }

                                                            String var73 = sqgmqnpmcw(m1442(), var89);
                                                            if (var6.equals(var73) != (943509492 ^ var89)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != -1041858655) {
                                                                  break label844;
                                                               }

                                                               var89 = 765000536 ^ var89;
                                                               var7 = (byte)(363082927 ^ var89);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != -1390303904) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != -1390303904) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != (2038397321 ^ var89));

                                                                  int var114 = 2045750326 ^ var89;
                                                                  throw new IllegalAccessException("double");
                                                               }

                                                               var89 = 134263779 ^ var89;
                                                               break;
                                                            } else {
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var89)) {
                                                                     case 217443028:
                                                                        var89 ^= 630737083;
                                                                     case 1190438016:
                                                                        break label692;
                                                                     case 1215098549:
                                                                        break;
                                                                     case 1782441155:
                                                                     default:
                                                                        break label843;
                                                                  }
                                                               }
                                                            }
                                                         case 165463878:
                                                            label684:
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var89)) {
                                                                  case 170173936:
                                                                     var89 ^= 1285554155;
                                                                     break label684;
                                                                  case 432677686:
                                                                     break;
                                                                  case 1907569083:
                                                                     break label684;
                                                                  case 2007326828:
                                                                  default:
                                                                     break label842;
                                                               }
                                                            }

                                                            String var75 = sqgmqnpmcw(m1439(), var89);
                                                            if (var6.equals(var75) != (1105312144 ^ var89)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 252562562) {
                                                                  break label843;
                                                               }

                                                               var89 ^= 534935090;
                                                               var7 = (byte)(1577308066 ^ var89);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != -266437358) {
                                                                  break label707;
                                                               }

                                                               label639:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var89)) {
                                                                     case 103234634:
                                                                        var89 ^= 439337111;
                                                                        break label639;
                                                                     case 607695022:
                                                                        break;
                                                                     case 673766285:
                                                                     default:
                                                                        break label821;
                                                                     case 1085285652:
                                                                        break label639;
                                                                  }
                                                               }

                                                               try {
                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var89) != 68491610) {
                                                                     throw null;
                                                                  }

                                                                  throw new IllegalAccessException();
                                                               } catch (IllegalAccessException var93) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var89)) {
                                                                     case 559970730:
                                                                        var89 = m1461(var89, 969099589);
                                                                        break;
                                                                     case 651488496:
                                                                        var89 = m1461(var89, 2033572846);
                                                                        break;
                                                                     default:
                                                                        throw new IOException("Error in hash");
                                                                  }
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != -277204093) {
                                                                  break label841;
                                                               }

                                                               var89 = 1615577407 ^ var89;
                                                               break;
                                                            } else {
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var89)) {
                                                                     case 163270019:
                                                                        break label692;
                                                                     case 262477414:
                                                                        var89 ^= 1548041951;
                                                                        break label692;
                                                                     case 322788703:
                                                                        break;
                                                                     case 818635606:
                                                                     default:
                                                                        break label737;
                                                                  }
                                                               }
                                                            }
                                                         case 181954794:
                                                            var89 ^= 914913845;
                                                            String var74 = sqgmqnpmcw(m1433(), var89);
                                                            if (var6.equals(var74) != (1005993038 ^ var89)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != -541990287) {
                                                                  break label821;
                                                               }

                                                               var89 = 1745466232 ^ var89;
                                                               var7 = (byte)(1409257271 ^ var89);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != -1610843726) {
                                                                  break label820;
                                                               }

                                                               var89 = 868794481 ^ var89;

                                                               try {
                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var89) != 174803374) {
                                                                     throw null;
                                                                  }

                                                                  throw new IOException();
                                                               } catch (IOException var94) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var89)) {
                                                                     case -116093831:
                                                                        var89 = 1294381119 ^ var89;
                                                                        break;
                                                                     case 28998203:
                                                                        var89 = 305360631 ^ var89;
                                                                        break;
                                                                     default:
                                                                        throw new IOException("Error in hash");
                                                                  }
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != -1876882045) {
                                                                  break label841;
                                                               }

                                                               var89 = m1461(var89, 1872799487);
                                                            } else {
                                                               var89 ^= 642956033;
                                                            }
                                                            break;
                                                         default:
                                                            label691:
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var89)) {
                                                                  case 170173936:
                                                                     var89 ^= 282771764;
                                                                     break label691;
                                                                  case 1450641016:
                                                                     break;
                                                                  case 1577891155:
                                                                  default:
                                                                     break label825;
                                                                  case 2069324347:
                                                                     break label691;
                                                               }
                                                            }
                                                      }

                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var7 ^ var89)) {
                                                         case 158260097:
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var89)) {
                                                                  case 158260109:
                                                                     var89 ^= 2023226716;
                                                                     return sqgmqnpmcw(m1443(), var89);
                                                                  case 234414966:
                                                                  default:
                                                                     break label845;
                                                                  case 1165098049:
                                                                     return sqgmqnpmcw(m1443(), var89);
                                                                  case 1848904968:
                                                               }
                                                            }
                                                         case 158260099:
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var89)) {
                                                                  case 158260109:
                                                                     var89 ^= 1253851759;
                                                                  case 1174730304:
                                                                     return sqgmqnpmcw(m1438(), var89);
                                                                  case 726588495:
                                                                  default:
                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 911912082) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (734304110 ^ var89)) {
                                                                           int var124 = 2092455566 ^ var89;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == -1627618517
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (473542744 ^ var89)) {
                                                                              var124 = 55489068 ^ var89;
                                                                              throw new IOException("double");
                                                                           }
                                                                        }
                                                                     }
                                                                  case 1045767762:
                                                               }
                                                            }
                                                         case 158260103:
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var89)) {
                                                                  case 158260109:
                                                                     var89 ^= 2183810;
                                                                     return sqgmqnpmcw(m1440(), var89);
                                                                  case 1661588784:
                                                                  default:
                                                                     break label707;
                                                                  case 1699368605:
                                                                     break;
                                                                  case 2108132036:
                                                                     return sqgmqnpmcw(m1440(), var89);
                                                               }
                                                            }
                                                         case 158260109:
                                                            var89 = 1535101187 ^ var89;
                                                            return sqgmqnpmcw(m1435(), var89);
                                                         default:
                                                            int var123 = 2126949301 ^ var89;
                                                            return null;
                                                      }
                                                   default:
                                                      m1461(var89, 1368057076);
                                                      return null;
                                                }
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != -1624661181) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (1448698890 ^ var89)) {
                                                   int var132 = 1516270787 ^ var89;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == -116093831
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (561257557 ^ var89)) {
                                                      var132 = 1366439001 ^ var89;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == -2083445975
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (1295280882 ^ var89)) {
                                                         var132 = 1871220337 ^ var89;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == 1139397091
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (567338749 ^ var89)) {
                                                            var132 = 302739610 ^ var89;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == -23245501
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (1926935920 ^ var89)) {
                                                               var132 = 1143476299 ^ var89;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == -266437358
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (1452132732 ^ var89)) {
                                                                  var132 = 1257904674 ^ var89;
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
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 28998203) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (1924001368 ^ var89)) {
                                                int var146 = 66146281 ^ var89;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == -1416118270
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (1094336324 ^ var89)) {
                                                   var146 = 1782088848 ^ var89;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == -1194972926
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (1864143418 ^ var89)) {
                                                      var146 = 79883139 ^ var89;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == -1494173504
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (1590570965 ^ var89)) {
                                                         var146 = 959169968 ^ var89;
                                                         throw new IOException("double");
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 591095762) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (703792458 ^ var89)) {
                                             int var150 = 1522820414 ^ var89;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == -263459965
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (791182021 ^ var89)) {
                                                var150 = 1300900155 ^ var89;
                                                throw new IllegalAccessException("double");
                                             }
                                          }
                                       }
                                    }

                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 781908595) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != (424710725 ^ var89));

                                    int var145 = 474227145 ^ var89;
                                    throw new IOException("double");
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != -431080270) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (1697490500 ^ var89)) {
                                       int var129 = 828531552 ^ var89;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == 790091906
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (1327489520 ^ var89)) {
                                          var129 = 1518054158 ^ var89;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == 1811035096
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (112161342 ^ var89)) {
                                             var129 = 363908515 ^ var89;
                                             throw new IOException("double");
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != -373490223) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (864931275 ^ var89)) {
                                    int var126 = 1369910513 ^ var89;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == -110602829
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (1166726348 ^ var89)) {
                                       var126 = 157319983 ^ var89;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != -1041858655) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != (1690405939 ^ var89));

                           int var116 = 1687371192 ^ var89;
                           throw new RuntimeException("double");
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 252562562) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != (411256183 ^ var89));

                        int var115 = 1107893720 ^ var89;
                        throw new RuntimeException("double");
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 1856457593) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != (270557865 ^ var89));

                     int var110 = 1017173927 ^ var89;
                     throw new RuntimeException("double");
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != -541990287) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != (2068531802 ^ var89));

                  int var111 = 1303245478 ^ var89;
                  throw new RuntimeException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 101403360) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (2003635451 ^ var89)) {
                     int var10000 = 738257170 ^ var89;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == -1610843726 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (309494786 ^ var89)) {
                        var10000 = 1310409732 ^ var89;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != -1141570343) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != (1012203101 ^ var89));

            int var128 = 2041358139 ^ var89;
            throw new IllegalAccessException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) != 152420904) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (563177902 ^ var89)) {
               int var140 = 488095155 ^ var89;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == 320777529 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (1579623624 ^ var89)) {
                  var140 = 632046187 ^ var89;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == -277204093 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (1574382107 ^ var89)) {
                     var140 = 104689087 ^ var89;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == -244937437 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (1190834426 ^ var89)) {
                        var140 = 643617681 ^ var89;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == -1876882045 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var89) == (391340730 ^ var89)) {
                           var140 = 1096877435 ^ var89;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }
         }
      }

      StringBuilder var62 = new StringBuilder();
      String var81 = sqgmqnpmcw(m1431(), var89);
      StringBuilder var63 = var62.append(var81);
      return var63.append(var5).toString();
   }

   private void m1401(String var1) {
      int var42;
      label173: {
         label172: {
            label171: {
               label182: {
                  var42 = 1205494477;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1054021226) {
                     var42 = 1961846431;
                     if (this.f1608 != null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1485097733) {
                           return;
                        }
                     } else {
                        label167:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                              case 42967611:
                                 var42 = 425030265;
                              case 1293615694:
                                 break label167;
                              case 1592091625:
                                 break;
                              case 2021066204:
                              default:
                                 break label182;
                           }
                        }

                        double var6 = this.f1597.getValue();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -894725176) {
                           break label171;
                        }

                        var42 ^= 960125458;
                        double var58;
                        if (((var58 = var6 - 0.0) == 0.0 ? 0 : (var58 < 0.0 ? -1 : 1)) > (544155755 ^ var42)) {
                           var42 = 1688366254 ^ var42;
                           this.f1608 = var1;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 644490794) {
                              break label172;
                           }

                           var42 ^= 285774171;
                           this.f1607.reset();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1372672782) {
                              break label173;
                           }

                           var42 = 739486031 ^ var42;
                           C134 var22 = C134.INFO;
                           String var24 = sqgmqnpmcw(m1449(), var42);
                           StringBuilder var26 = new StringBuilder();
                           String var31 = sqgmqnpmcw(m1450(), var42);
                           StringBuilder var27 = var26.append(var31);
                           StringBuilder var28 = var27.append(var6);
                           String var34 = sqgmqnpmcw(m1451(), var42);
                           String var30 = var28.append(var34).toString();
                           float var37 = (float)var6;
                           C432.post(var22, var24, var30, var37);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -827070837) {
                              int var45 = 976910213 ^ var42;
                              return;
                           }
                           break label182;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 58278745) {
                           var42 ^= 637170588;
                           C129.send(var1);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 749395896) {
                              break label171;
                           }

                           var42 ^= 412555278;
                           C134 var18 = C134.INFO;
                           String var3 = sqgmqnpmcw(m1447(), var42);
                           String var25 = sqgmqnpmcw(m1448(), var42);
                           C432.post(var18, var3, var25);
                           label146:
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -401465400) {
                              label159:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                                    case 137658032:
                                       var42 ^= 175034533;
                                    case 313781187:
                                       break label159;
                                    case 667429095:
                                    default:
                                       break label146;
                                    case 1662868881:
                                 }
                              }

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42) != 224545518) {
                                    throw null;
                                 }

                                 throw new IOException();
                              } catch (IOException var41) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var42)) {
                                    case -1151034656:
                                       var42 = m1461(var42, 1379860681);
                                       break;
                                    case -703608477:
                                       var42 = 1066560185 ^ var42;
                                       break;
                                    default:
                                       throw new RuntimeException("Error in hash");
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 714906794) {
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var42)) {
                                       case 106014883:
                                          int var10000 = 113219777 ^ var42;
                                          return;
                                       case 530669593:
                                          break;
                                       case 551885894:
                                       default:
                                          break label173;
                                       case 711829009:
                                          return;
                                    }
                                 }
                              }
                              break label172;
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1485097733) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1134176526 ^ var42)) {
                        int var52 = 1259721232 ^ var42;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 58278745 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (809635657 ^ var42)) {
                           var52 = 62392640 ^ var42;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 1054021226 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1828248157 ^ var42)) {
                              var52 = 1189003064 ^ var42;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -401465400 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1358678161 ^ var42)) {
                                 var52 = 1862369162 ^ var42;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -1551887592
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1354538383 ^ var42)) {
                                    var52 = 749949812 ^ var42;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -703608477
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1911534879 ^ var42)) {
                                       var52 = 507134181 ^ var42;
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
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1151034656) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1222736834 ^ var42)) {
                     int var43 = 1499304731 ^ var42;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == -827070837 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (936348051 ^ var42)) {
                        var43 = 259300375 ^ var42;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -894725176) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1963481975 ^ var42)) {
                  int var50 = 1107258155 ^ var42;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 749395896 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (588084543 ^ var42)) {
                     var50 = 1425799860 ^ var42;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != 644490794) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (194801932 ^ var42)) {
               int var47 = 1559632355 ^ var42;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 714906794 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1566405990 ^ var42)) {
                  var47 = 1666744537 ^ var42;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == 526408354 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) == (1731526466 ^ var42)) {
                     var47 = 1126921912 ^ var42;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != -1372672782) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var42) != (275201692 ^ var42));

      int var46 = 1614728087 ^ var42;
      throw new IllegalAccessException("double");
   }

   private boolean m1402(GuiScreenBook var1) {
      int var47;
      label240: {
         label239: {
            label238: {
               var47 = 1855948014;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1962682227) {
                  var47 = 1451433743;
                  ItemStack var5 = this.m1404(var1);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1273431942) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1273431942) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1053213143);

                     throw new IOException("double");
                  }

                  var47 = 35089895;
                  if (var5 == null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 280719160) {
                        return false;
                     }
                     break label238;
                  }

                  var47 = m1461(var47, 1108905629);
                  NBTTagCompound var6 = var5.getTagCompound();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 8330194) {
                     break label238;
                  }

                  var47 ^= 1400013121;
                  if (var6 == null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1679093288) {
                        var47 = 2029380735 ^ var47;
                        return (boolean)((byte)(1804109380 ^ var47));
                     }
                     break label238;
                  }

                  var47 = m1461(var47, 323425315);
                  String var32 = sqgmqnpmcw(m1452(), var47);
                  if (var6.hasKey(var32) == (3831320 ^ var47)) {
                     var47 = 608537710 ^ var47;
                     return (boolean)((byte)(612366966 ^ var47));
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 30650560) {
                     break label239;
                  }

                  var47 ^= 1214571406;
                  String var33 = sqgmqnpmcw(m1456(), var47);
                  if (var6.getBoolean(var33) == (1214158230 ^ var47)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1123331250) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1123331250) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (1807239173 ^ var47));

                        int var62 = 543481205 ^ var47;
                        throw new IOException("double");
                     }

                     var47 = 1814130656 ^ var47;
                     return (boolean)((byte)(612366966 ^ var47));
                  }

                  label226:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                        case 204933516:
                           var47 ^= 1655808084;
                           break label226;
                        case 300503632:
                        default:
                           break label239;
                        case 839202329:
                           break label226;
                        case 957808636:
                     }
                  }

                  String var34 = sqgmqnpmcw(m1454(), var47);
                  byte var4 = (byte)(720319947 ^ var47);
                  if (var6.hasKey(var34, var4) == (720319938 ^ var47)) {
                     var47 ^= 752184562;
                     return (boolean)((byte)(104487216 ^ var47));
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1467592209) {
                     break label240;
                  }

                  var47 = 952439750 ^ var47;
                  String var35 = sqgmqnpmcw(m1453(), var47);
                  byte var40 = (byte)(304752140 ^ var47);
                  NBTTagList var7 = var6.getTagList(var35, var40);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1856950240) {
                     var47 = 1426296002 ^ var47;
                     int var8 = (byte)(1193913030 ^ var47);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 961369650) {
                        break label240;
                     }

                     var47 ^= 1314139298;

                     while (true) {
                        int var37 = var7.tagCount();
                        if (var8 >= var37) {
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47)) {
                                 case 40058140:
                                    var47 ^= 256368468;
                                    return (boolean)((byte)(104487216 ^ var47));
                                 case 1445463051:
                                    break;
                                 case 1597476062:
                                    return (boolean)((byte)(104487216 ^ var47));
                                 case 2053233681:
                                 default:
                                    break label240;
                              }
                           }
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1273770784) {
                           break label239;
                        }

                        var47 = 1172463654 ^ var47;
                        String var26 = var7.getStringTagAt(var8);
                        String var39 = sqgmqnpmcw(m1455(), var47);
                        if (var26.contains(var39) != (1285547586 ^ var47)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1694446098) {
                              var47 = 1597262111 ^ var47;
                              return (boolean)((byte)(330018652 ^ var47));
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1694446098) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (933841882 ^ var47));

                           int var58 = 722282458 ^ var47;
                           throw new IOException("double");
                        }

                        var47 = m1461(var47, 1676268536);
                        var8 += 796276155 ^ var47;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 2075241937) {
                           break label239;
                        }

                        var47 = 217055003 ^ var47;

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var47) != 83483406) {
                              throw null;
                           }

                           throw new IOException();
                        } catch (IOException var44) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var47)) {
                              case -178399942:
                                 var47 = 1772436894 ^ var47;
                                 break;
                              case 483284233:
                                 var47 = m1461(var47, 345460120);
                                 break;
                              default:
                                 throw new RuntimeException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1200342583) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1200342583) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != (2144109439 ^ var47));

                              int var57 = 1178903841 ^ var47;
                              throw new IllegalAccessException("double");
                           }

                           var47 = m1461(var47, 1047724381);
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 1547973155) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (399956887 ^ var47)) {
                     int var10000 = 1848445416 ^ var47;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1856950240 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1185924837 ^ var47)) {
                        var10000 = 823462697 ^ var47;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1962682227 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (975888241 ^ var47)) {
                           var10000 = 1465712918 ^ var47;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -178399942 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (329940677 ^ var47)) {
                              var10000 = 1010980443 ^ var47;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 8330194) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (214645266 ^ var47)) {
                  int var69 = 270541624 ^ var47;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == -1679093288 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1947992934 ^ var47)) {
                     var69 = 2033964730 ^ var47;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 280719160 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (656684673 ^ var47)) {
                        var69 = 1442652362 ^ var47;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != -1654818072) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1397654321 ^ var47)) {
               int var63 = 1214230745 ^ var47;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 2075241937 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1410763703 ^ var47)) {
                  var63 = 685999648 ^ var47;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 483284233 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1495018371 ^ var47)) {
                     var63 = 885369416 ^ var47;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1273770784 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (1830746719 ^ var47)) {
                        var63 = 1216048981 ^ var47;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 835897728 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (817217482 ^ var47)) {
                           var63 = 429669704 ^ var47;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 30650560 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (688596664 ^ var47)) {
                              var63 = 1660412903 ^ var47;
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
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) != 2007978315) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (213550547 ^ var47)) {
            int var59 = 1267269140 ^ var47;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 1467592209 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (2024059374 ^ var47)) {
               var59 = 1354608004 ^ var47;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == 961369650 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var47) == (742754993 ^ var47)) {
                  var59 = 28506485 ^ var47;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   private void m1403() {
      int var16 = 616645215;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 638194425) {
         label103: {
            label92: {
               var16 = 1782542892;
               if (mc.thePlayer != null) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1375441251) {
                     break label103;
                  }

                  var16 = 998268583;
                  EntityPlayerSP var7 = mc.thePlayer;
                  String var2 = sqgmqnpmcw(m1457(), var16);
                  var7.sendChatMessage(var2);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -603785927) {
                     break label103;
                  }

                  var16 = 148267778;
                  this.f1610.reset();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1186142224) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1186142224) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1260627840);

                     throw new IOException("double");
                  }

                  var16 = 567310656;
               } else {
                  label80:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var16)) {
                        case 232425226:
                           var16 = 567310656;
                        case 843552057:
                           break label80;
                        case 896536380:
                           break;
                        case 1514269638:
                        default:
                           break label92;
                     }
                  }
               }

               Minecraft var10 = mc;
               var10.displayGuiScreen(null);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 243517953) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 243517953) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != (197747164 ^ var16));

                  int var23 = 1324944825 ^ var16;
                  throw new IOException("double");
               }

               var16 ^= 661695196;
               C134 var11 = C134.SUCCESS;
               String var13 = sqgmqnpmcw(m1458(), var16);
               String var3 = sqgmqnpmcw(m1459(), var16);
               C432.post(var11, var13, var3, 2.0F);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 889625824) {
                  int var22 = 103187550 ^ var16;
                  return;
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 889625824) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != (649900363 ^ var16));

            int var21 = 793762617 ^ var16;
            throw new IllegalAccessException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 70434320) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1695981799 ^ var16)) {
               int var10000 = 264301377 ^ var16;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -603785927 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (63004933 ^ var16)) {
                  var10000 = 644352455 ^ var16;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 1375441251 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (68280106 ^ var16)) {
                     var10000 = 803989512 ^ var16;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 638194425) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 469848104);

         throw new IOException("double");
      }
   }

   private ItemStack m1404(GuiScreenBook var1) {
      ItemStack var9;
      label111: {
         int var20;
         label102: {
            label101: {
               var20 = 187178450;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1497427600) {
                  var20 = 2049739582;

                  try {
                     String var3 = sqgmqnpmcw(m1460(), var20);
                     Field var4 = GuiScreenBook.class.getDeclaredField(var3);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -781952525) {
                        break label101;
                     }

                     var20 = 1380915666;
                     boolean var14 = true;
                     var4.setAccessible(var14);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1837576558) {
                        var20 = 1413534951;
                        var9 = (ItemStack)var4.get(var1);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1576622278) {
                           break label111;
                        }
                        break label102;
                     }
                  } catch (ReflectiveOperationException var21) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var20)) {
                        case -1837576558:
                           var20 = m1461(var20, 1558784161);
                           break;
                        case -1576622278:
                           var20 = m1461(var20, 1525081492);
                           break;
                        case -781952525:
                           var20 ^= 1955248717;
                           break;
                        default:
                           throw new IOException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1966181272) {
                        int var24 = 110823655 ^ var20;
                        return null;
                     }
                  } catch (Throwable var22) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var20)) {
                        case -1837576558:
                           var20 = m1461(var20, 333963796);
                           break;
                        case -1576622278:
                           var20 ^= 367537953;
                           break;
                        case -781952525:
                           var20 ^= 998535416;
                           break;
                        default:
                           throw new RuntimeException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 222813746) {
                        int var10000 = 1987565016 ^ var20;
                        return null;
                     }
                     break label101;
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1837576558) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (390595596 ^ var20)) {
                     int var25 = 1571360667 ^ var20;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1497427600 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1074263738 ^ var20)) {
                        var25 = 1259707772 ^ var20;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1966181272 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (368287541 ^ var20)) {
                           var25 = 1368005973 ^ var20;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1902816216 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1305351041 ^ var20)) {
                              var25 = 390611710 ^ var20;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1105841312 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (800347894 ^ var20)) {
                                 var25 = 965149064 ^ var20;
                                 throw new RuntimeException();
                              }
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 222813746) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1191796438 ^ var20)) {
                  int var30 = 731654301 ^ var20;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1090948879 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (713195859 ^ var20)) {
                     var30 = 564892222 ^ var20;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -781952525 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1998712906 ^ var20)) {
                        var30 = 1492524908 ^ var20;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1576622278) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1822100409);

         throw new IOException("double");
      }

      int var23 = 299018885;
      return var9;
   }

   static {
      f1615[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1615[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1615[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
      f1615[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
      f1615[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
      f1615[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
      f1615[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
      f1615[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1615[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1615[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
      f1615[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
      f1615[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
      f1615[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
      f1615[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f1615[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
      int var3 = new Random(-3768489588829861954L).nextInt();
      f1612 = 810667341 ^ var3;
   }

   public static String sqgmqnpmcw(byte[] var0, int var1) {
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
         byte[] var27 = f1614;
         int var35 = f1614.length;
         int var32 = var7 % var35;
         byte var28 = var27[var32];
         byte var23 = (byte)(var21 ^ var28);
         var0[var7] = var23;
         var7++;
      }
   }

   private static byte[] m1408() {
      return new byte[]{
         27,
         26,
         100,
         106,
         65,
         96,
         8,
         4,
         98,
         27,
         80,
         41,
         126,
         74,
         126,
         69,
         104,
         36,
         50,
         107,
         84,
         73,
         62,
         45,
         53,
         125,
         124,
         78,
         24,
         8,
         41,
         46,
         95,
         15,
         24,
         122,
         78,
         107,
         115,
         105,
         40,
         124,
         25,
         121,
         107,
         74,
         4,
         90,
         105,
         88,
         120
      };
   }

   private static byte[] m1409() {
      return new byte[]{-44, -41, 83, 24, 113, 53, 61, 82, 90, 93, 97, 122, 73, 8, 78, 6};
   }

   private static byte[] m1410() {
      return new byte[]{-35, -44, 87, 12, 116, 59, 56, 79, 85, 84, 97, 123, 75, 13, 78, 6};
   }

   private static byte[] m1411() {
      return new byte[]{-46, -44, 92, 10, 120, 57, 48, 74, 80, 91, 97, 112, 77, 1, 76, 14};
   }

   private static byte[] m1412() {
      return new byte[]{-35, -46, 84, 118, 120, 51, 57, 85, 82, 3};
   }

   private static byte[] m1413() {
      return new byte[]{-44, -41, 83, 18, 121, 45, 62, 70, 81, 76};
   }

   private static byte[] m1414() {
      return new byte[]{-42, -44, 86, 124, 120, 62, 62, 83, 80, 74, 97, 121, 71, 10};
   }

   private static byte[] m1415() {
      return new byte[]{-46, -46, 83, 25, 119, 44, 56, 70, 90, 67, 103, 86, 76, 5, 71, 5, 94, 117, 5, 36, 99, 30, 8, 120};
   }

   private static byte[] m1416() {
      return new byte[]{
         -46,
         -46,
         83,
         25,
         119,
         121,
         56,
         66,
         90,
         64,
         103,
         127,
         76,
         5,
         71,
         16,
         94,
         110,
         5,
         124,
         99,
         18,
         8,
         122,
         5,
         107,
         68,
         0,
         47,
         80,
         27,
         109,
         102,
         77,
         46,
         98,
         121,
         48,
         68,
         52,
         30,
         39,
         41,
         45,
         83,
         4,
         51,
         77,
         91,
         9,
         65,
         68,
         44,
         40,
         93,
         86,
         87,
         88,
         50,
         58,
         43,
         8,
         17,
         39,
         125,
         44,
         119,
         58,
         29,
         44
      };
   }

   private static byte[] m1417() {
      return new byte[]{
         -44,
         -43,
         85,
         29,
         121,
         121,
         59,
         64,
         82,
         65,
         97,
         120,
         79,
         5,
         70,
         25,
         91,
         98,
         2,
         125,
         101,
         17,
         15,
         122,
         13,
         55,
         79,
         90,
         40,
         92,
         24,
         123,
         110,
         92,
         32,
         45,
         125,
         127,
         67,
         45,
         25,
         41,
         40,
         34,
         83,
         28,
         55,
         24,
         89,
         11,
         73,
         79,
         43,
         114,
         82,
         30,
         83,
         78,
         52,
         59,
         42,
         13,
         24,
         104,
         114,
         62,
         118,
         51,
         20,
         113,
         90,
         22,
         120,
         40,
         21,
         107,
         78,
         41,
         126,
         67,
         57,
         124,
         31,
         71
      };
   }

   private static byte[] m1418() {
      return new byte[]{-44, -43, 85, 125, 115, 40, 61, 94, 84, 67, 97, 96, 79, 82};
   }

   private static byte[] m1419() {
      return new byte[]{-44, -35, 82, 105, 120, 35, 48, 69, 84, 14, 97, 97, 72, 20, 71, 20, 80, 114, 4, 59};
   }

   private static byte[] m1420() {
      return new byte[]{-44, -36, 80, 34, 114, 59, 56, 69, 90, 10, 105, 121, 79, 16, 74, 16, 92, 120, 3, 115};
   }

   private static byte[] m1421() {
      return new byte[]{-48, -46, 80, 106, 113, 63, 62, 84, 87, 14, 103, 109, 76, 22, 79, 18, 92, 114, 7, 57};
   }

   private static byte[] m1422() {
      return new byte[]{-44, -47, 80, 36, 114, 58, 61, 70, 82, 2, 97, 106, 74, 18, 77, 30, 93, 50};
   }

   private static byte[] m1423() {
      return new byte[]{-44, -36, 81, 110, 119, 42, 58, 71, 90, 15, 97, 123, 75, 22, 72, 16, 90, 127, 10, 58, 101, 2};
   }

   private static byte[] m1424() {
      return new byte[]{-41, -44, 83, 105, 117, 35, 60, 81, 87, 9, 97, 110, 78, 18, 79, 16, 89, 114, 0, 63};
   }

   private static byte[] m1425() {
      return new byte[]{
         -36,
         -41,
         81,
         37,
         119,
         51,
         58,
         94,
         81,
         86,
         98,
         60,
         70,
         8,
         76,
         24,
         92,
         55,
         11,
         41,
         97,
         29,
         8,
         126,
         7,
         48,
         79,
         87,
         42,
         92,
         17,
         127,
         109,
         92,
         44,
         32,
         119,
         55,
         70,
         110,
         30,
         110,
         43,
         46,
         88,
         31,
         54,
         6,
         81,
         13,
         74,
         66,
         46,
         119,
         83,
         27,
         85,
         85,
         50,
         34,
         41,
         1,
         26,
         102
      };
   }

   private static byte[] m1426() {
      return new byte[]{-44, -47, 85, 47, 117, 59, 49, 80, 87, 84, 97, 61, 79, 30, 74, 21, 81, 112, 7, 52, 101, 19};
   }

   private static byte[] m1427() {
      return new byte[]{-44, -43, 85, 97, 118, 39, 60, 80, 87, 3, 97, 114, 79, 27, 73, 28, 92, 120, 7, 54, 101, 11};
   }

   private static byte[] m1428() {
      return new byte[]{
         -44,
         -46,
         93,
         34,
         118,
         57,
         62,
         64,
         91,
         3,
         97,
         118,
         71,
         26,
         73,
         5,
         94,
         112,
         11,
         115,
         101,
         28,
         7,
         121,
         2,
         46,
         74,
         17,
         33,
         16,
         24,
         124,
         102,
         82,
         47,
         37,
         120,
         55,
         74,
         56,
         25,
         37,
         32,
         41,
         92,
         8,
         50,
         14,
         80,
         4,
         73,
         13
      };
   }

   private static byte[] m1429() {
      return new byte[]{-44, -47, 85, 108, 115, 62, 61, 80, 81, 8, 97, 118, 79, 23, 76, 25, 93, 120, 1, 61, 101, 15};
   }

   private static byte[] m1430() {
      return new byte[]{-44, -43, 93, 60, 121, 55, 60, 80, 91, 75, 97, 57, 71, 20, 70, 5, 92, 120, 11, 44, 101, 88};
   }

   private static byte[] m1431() {
      return new byte[]{-41, -44, 85, 115, 121, 38, 62, 92, 84, 66, 98, 97, 79, 92, 70, 7, 94, 117, 4, 50, 102, 21, 15, 104, 13, 20};
   }

   private static byte[] m1432() {
      return new byte[]{-41, -44, 80, 13, 116, 56, 63, 81, 84, 68};
   }

   private static byte[] m1433() {
      return new byte[]{-44, -43, 84, 27, 120, 54, 59, 65, 81, 65, 97, 117, 78, 26, 71, 15};
   }

   private static byte[] m1434() {
      return new byte[]{-44, -35, 92, 118, 121, 36, 48, 92, 83, 77, 97, 104, 70, 89, 70, 2, 80, 127, 3, 48, 101, 30, 6, 65};
   }

   private static byte[] m1435() {
      return new byte[]{
         -44,
         -44,
         92,
         125,
         118,
         39,
         63,
         93,
         86,
         66,
         97,
         97,
         70,
         82,
         73,
         16,
         95,
         116,
         6,
         55,
         101,
         15,
         6,
         116,
         2,
         56,
         75,
         8,
         44,
         111,
         24,
         122,
         103,
         94,
         47,
         42,
         121,
         54,
         71,
         37,
         25,
         18,
         33,
         46,
         92,
         19,
         51,
         10
      };
   }

   private static byte[] m1436() {
      return new byte[]{-42, -48, 84, 30, 120, 54, 58, 67, 86, 74, 101, 117, 78, 22, 71, 4};
   }

   private static byte[] m1437() {
      return new byte[]{-41, -44, 85, 12, 116, 52, 57, 91, 87, 66, 98, 125, 79, 26};
   }

   private static byte[] m1438() {
      return new byte[]{
         -44,
         -47,
         82,
         116,
         115,
         36,
         57,
         89,
         80,
         74,
         97,
         100,
         72,
         91,
         76,
         19,
         89,
         112,
         0,
         63,
         101,
         10,
         8,
         125,
         7,
         59,
         77,
         12,
         42,
         103,
         24,
         127,
         105,
         87,
         42,
         41,
         127,
         50,
         65,
         45,
         25,
         23,
         47,
         60,
         89,
         9,
         53,
         4
      };
   }

   private static byte[] m1439() {
      return new byte[]{-44, -44, 84, 12, 114, 62, 58, 89, 86, 64};
   }

   private static byte[] m1440() {
      return new byte[]{
         -47,
         -36,
         81,
         118,
         112,
         32,
         58,
         80,
         87,
         78,
         105,
         101,
         77,
         91,
         78,
         21,
         80,
         116,
         6,
         54,
         97,
         13,
         15,
         124,
         7,
         55,
         73,
         9,
         33,
         98,
         26,
         121,
         111,
         82,
         32,
         58,
         122,
         32,
         70,
         5,
         25,
         42,
         43,
         46,
         94,
         11,
         61,
         29
      };
   }

   private static byte[] m1441() {
      return new byte[]{-35, -46, 93, 15, 112, 39, 61, 95, 90, 92, 105, 116, 79, 26, 75, 4};
   }

   private static byte[] m1442() {
      return new byte[]{-36, -47, 87, 14, 113, 44, 60, 92, 80, 70, 100, 105};
   }

   private static byte[] m1443() {
      return new byte[]{
         -44,
         -45,
         93,
         114,
         121,
         39,
         58,
         92,
         82,
         73,
         97,
         102,
         71,
         93,
         70,
         16,
         90,
         117,
         2,
         60,
         101,
         8,
         7,
         123,
         13,
         56,
         78,
         9,
         40,
         100,
         24,
         126,
         102,
         87,
         32,
         56,
         124,
         45,
         67,
         5,
         25,
         62,
         32,
         38,
         83,
         15,
         54,
         11,
         89,
         14
      };
   }

   private static byte[] m1444() {
      return new byte[]{-44, -36, 80, 28, 117, 53, 57, 80, 82, 92, 97, 113, 74, 12, 74, 6};
   }

   private static byte[] m1445() {
      return new byte[]{
         -44,
         -41,
         87,
         112,
         116,
         33,
         63,
         95,
         81,
         75,
         98,
         99,
         75,
         95,
         79,
         0,
         95,
         118,
         3,
         55,
         103,
         23,
         11,
         121,
         2,
         46,
         79,
         32,
         42,
         85,
         28,
         116,
         110,
         74,
         47,
         36,
         127,
         56,
         64,
         48
      };
   }

   private static byte[] m1446() {
      return new byte[]{-42, -41, 86, 15, 119, 62, 49, 69, 80, 95, 98, 122, 72, 14, 75, 15};
   }

   private static byte[] m1447() {
      return new byte[]{-47, -35, 82, 29, 121, 34, 63, 67, 85, 64, 104, 79, 72, 30, 73, 19, 91, 106};
   }

   private static byte[] m1448() {
      return new byte[]{
         -47,
         -35,
         82,
         15,
         121,
         50,
         63,
         89,
         85,
         75,
         104,
         118,
         72,
         28,
         73,
         21,
         91,
         51,
         6,
         42,
         98,
         16,
         6,
         111,
         2,
         110,
         75,
         14,
         32,
         81,
         31,
         54,
         104,
         89,
         43,
         109,
         122,
         61,
         69,
         58,
         16,
         60,
         46,
         106,
         92,
         25,
         60,
         13,
         95,
         13,
         79,
         73,
         41,
         114
      };
   }

   private static byte[] m1449() {
      return new byte[]{-41, -43, 80, 31, 113, 44, 49, 71, 91, 71, 98, 73, 74, 18, 78, 29, 81, 106};
   }

   private static byte[] m1450() {
      return new byte[]{
         -41,
         -43,
         80,
         13,
         113,
         60,
         49,
         93,
         91,
         76,
         98,
         112,
         74,
         16,
         78,
         27,
         81,
         51,
         11,
         33,
         102,
         22,
         10,
         108,
         5,
         100,
         69,
         13,
         33,
         84,
         27,
         62,
         107,
         90,
         40,
         99,
         119,
         50,
         74,
         63,
         26,
         59,
         45,
         109,
         91,
         20,
         61,
         12,
         80,
         6,
         74,
         78,
         46,
         112,
         90,
         17,
         89,
         81,
         61,
         113
      };
   }

   private static byte[] m1451() {
      return new byte[]{-41, -43, 80, 45};
   }

   private static byte[] m1452() {
      return new byte[]{
         -42,
         -35,
         87,
         51,
         114,
         43,
         56,
         71,
         90,
         65,
         97,
         98,
         76,
         31,
         77,
         17,
         91,
         87,
         1,
         54,
         100,
         21,
         6,
         117,
         4,
         1,
         78,
         8,
         43,
         85,
         26,
         109,
         108,
         79,
         40,
         32,
         118,
         60,
         66,
         63
      };
   }

   private static byte[] m1453() {
      return new byte[]{-42, -43, 80, 45, 116, 51, 57, 80, 80, 77, 96, 110};
   }

   private static byte[] m1454() {
      return new byte[]{-46, -41, 84, 41, 112, 56, 49, 80, 90, 73, 98, 106};
   }

   private static byte[] m1455() {
      return new byte[]{
         -44,
         -41,
         92,
         15,
         116,
         56,
         63,
         84,
         90,
         76,
         97,
         104,
         70,
         26,
         75,
         81,
         95,
         99,
         10,
         56,
         101,
         26,
         6,
         124,
         0,
         105,
         75,
         26,
         32,
         80,
         24,
         120,
         103,
         26,
         45,
         47,
         121,
         57,
         75,
         45,
         25,
         43,
         33,
         41,
         94,
         94,
         51,
         27,
         81,
         1,
         73,
         9,
         34,
         62,
         95,
         0,
         87,
         79,
         60,
         116,
         42,
         18,
         17,
         36,
         127,
         38,
         114,
         52,
         28,
         103,
         90,
         15,
         113,
         110,
         24,
         114,
         74,
         105,
         118,
         79,
         57,
         117,
         22,
         14,
         58,
         12,
         77,
         9,
         83,
         48,
         88,
         118,
         68,
         73,
         76,
         44,
         125,
         17,
         98,
         43,
         105,
         37,
         35,
         15,
         81,
         61,
         118,
         58,
         48,
         92,
         83,
         93,
         104,
         117,
         75,
         16,
         73,
         5,
         80,
         119,
         3,
         121,
         108,
         12,
         11,
         117,
         2,
         41,
         68,
         1,
         41,
         83,
         17,
         117,
         106,
         92,
         47,
         111,
         118,
         50,
         66,
         53,
         16,
         105,
         44,
         57,
         92,
         23,
         60,
         9,
         88,
         74,
         64,
         102,
         47,
         41,
         93,
         4,
         88,
         87,
         53,
         40,
         35,
         0,
         28,
         38,
         125,
         107,
         125,
         13,
         21,
         101,
         83,
         19,
         124,
         124,
         26,
         101,
         69,
         56,
         127,
         4
      };
   }

   private static byte[] m1456() {
      return new byte[]{
         -44,
         -41,
         85,
         54,
         112,
         44,
         48,
         70,
         81,
         66,
         97,
         99,
         79,
         27,
         79,
         28,
         80,
         84,
         1,
         52,
         101,
         20,
         15,
         114,
         4,
         7,
         68,
         10,
         43,
         93,
         24,
         110,
         110,
         73,
         41,
         38,
         118,
         61,
         64,
         60
      };
   }

   private static byte[] m1457() {
      return new byte[]{
         -36, -36, 92, 119, 119, 40, 61, 83, 81, 78, 105, 120, 76, 31, 70, 25, 80, 114, 11, 33, 108, 91, 8, 116, 0, 38, 79, 20, 33, 85, 27, 104, 103, 78
      };
   }

   private static byte[] m1458() {
      return new byte[]{-44, -44, 85, 25, 113, 38, 58, 66, 90, 69, 97, 80, 76, 3, 77, 7, 90, 117, 3, 34, 101, 30, 14, 114};
   }

   private static byte[] m1459() {
      return new byte[]{
         -44,
         -44,
         85,
         25,
         113,
         48,
         58,
         85,
         90,
         79,
         97,
         104,
         76,
         14,
         77,
         18,
         90,
         120,
         3,
         122,
         101,
         51,
         14,
         103,
         7,
         63,
         68,
         22,
         41,
         65,
         27,
         123,
         108,
         81,
         42,
         98,
         127,
         42,
         66,
         52,
         24,
         35,
         43,
         34,
         83,
         24,
         53,
         2,
         91,
         13,
         75,
         90,
         40,
         124,
         91,
         17,
         81,
         84,
         52,
         53,
         41,
         66,
         17,
         61,
         123,
         58,
         119,
         52,
         23,
         101,
         89,
         31,
         120,
         33
      };
   }

   private static byte[] m1460() {
      return new byte[]{-41, -43, 80, 49, 118, 60, 49, 94, 90, 66, 98, 86, 74, 17, 73, 28};
   }

   private static int m1461(int var0, int var1) {
      return var1 ^ var0;
   }
}
