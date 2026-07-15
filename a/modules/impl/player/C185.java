package a.modules.impl.player;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFire;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.RegistryNamespacedDefaultedByKey;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import org.lwjgl.input.Mouse;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C185 extends C72 {
   private static final Map<String, Integer> f2023;
   private static final double f2024 = 0.3;
   private static final double[][] f2025;
   private static final int f2026 = 4;
   private final C60 f2027;
   private final C60 f2028;
   private final C60 f2029;
   private final C60 f2030;
   private final C60 f2031;
   private final C295 f2032;
   private final C60 f2033;
   private BlockPos f2034;
   private EnumFacing f2035;
   private Vec3 f2036;
   private boolean f2037;
   private boolean f2038;
   private boolean f2039;
   private int f2040;
   private int f2041;
   private float f2042;
   private float f2043;
   private BlockPos f2044;
   private EnumFacing f2045;
   private boolean f2046;
   private boolean f2047;
   private BlockPos f2048;
   private int f2049;
   private boolean f2050;
   private int f2051;
   private boolean f2052;
   private int f2053;
   private static int f2054;
   private transient int f2055;
   private static byte[] f2056;
   private static String[] f2057;

   public C185() {
      C16 var3 = C16.PLAYER;
      super("Clutch", var3, "Auto-places blocks under you when falling (Raven BS port).");
      int var90 = 849689964;
      this.f2055 = 1409930435 ^ f2054;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90)) {
            case 35657124:
               var90 = 1334849427;
            case 52534659:
               var90 = 123361673 ^ var90;
               this.f2040 = -1;
               var90 = 368314654 ^ var90;
               this.f2041 = -1;
               var90 = 941401163 ^ var90;
               C41[] var22 = new C41[7];
               C60 var6 = new C60("Reach", 4.5, 4.5, 0.5, 0.1);
               this.f2027 = var6;
               var22[0] = var6;
               C60 var36 = new C60("Speed", 8.0, 100.0, 0.0, 1.0);
               this.f2028 = var36;
               var22[1] = var36;
               C60 var37 = new C60("Snapback Speed", 12.0, 100.0, 0.0, 1.0);
               this.f2029 = var37;
               var22[2] = var37;
               C60 var38 = new C60("Max distance", 10.0, 20.0, 0.0, 1.0);
               this.f2030 = var38;
               var22[3] = var38;
               C60 var39 = new C60("Rotation Tolerance", 25.0, 100.0, 20.0, 1.0);
               this.f2031 = var39;
               var22[4] = var39;
               C295 var40 = new C295("Simulate future position", true);
               this.f2032 = var40;
               var22[5] = var40;
               C60 var41 = new C60("Minimum fall distance", 10.0, 20.0, 3.0, 1.0);
               this.f2033 = var41;
               var22[6] = var41;
               this.addSettings(var22);
               int var10000 = 890120541 ^ var90;
               return;
            case 628122682:
               break;
            case 1601324765:
            default:
               throw new IllegalAccessException();
         }
      }
   }

   @Override
   public void onEnable() {
      int var20;
      label94: {
         var20 = 1354719399;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -2047146694) {
            var20 = 1624221441;
            super.onEnable();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 108869643) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 108869643) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 619401452);

               throw new IOException("double");
            }

            var20 = 407419430;
            boolean var2 = false;
            this.f2046 = var2;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1035611856) {
               var20 = 650602857;
               boolean var10 = false;
               this.f2047 = var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 909855561) {
                  break label94;
               }

               var20 = 626784214;
               byte var11 = 0;
               this.f2049 = var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 719306417) {
                  break label94;
               }

               var20 = 1315391850;
               boolean var12 = false;
               this.f2050 = var12;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1933200210) {
                  var20 = 271622351;
                  byte var13 = 0;
                  this.f2051 = var13;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -2121988488) {
                     var20 = 369951644;
                     boolean var14 = false;
                     this.f2052 = var14;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1335354144) {
                        var20 = 1895037683;
                        byte var15 = 0;
                        this.f2053 = var15;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -2019567717) {
                           return;
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -2019567717) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 193465903);

                        throw new RuntimeException("double");
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -2121988488) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (958975626 ^ var20)) {
                        int var26 = 531609873 ^ var20;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1335354144 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1405071981 ^ var20)) {
                           var26 = 714238578 ^ var20;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -768691358) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (952913276 ^ var20)) {
               int var10000 = 1162113663 ^ var20;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1933200210 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1414022243 ^ var20)) {
                  var10000 = 974170692 ^ var20;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1035611856 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (429564129 ^ var20)) {
                     var10000 = 2038290149 ^ var20;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -2047146694 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (275683808 ^ var20)) {
                        var10000 = 1365370931 ^ var20;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 719306417) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1410804822 ^ var20)) {
            int var28 = 224529008 ^ var20;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 909855561 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1053376237 ^ var20)) {
               var28 = 1900868941 ^ var20;
               throw new IOException("double");
            }
         }
      }
   }

   @Override
   public void onDisable() {
      int var16;
      label75: {
         var16 = 768909252;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 1856306721) {
            var16 = 289660684;
            super.onDisable();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -1977681824) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 475937802) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1564523551
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -1977681824
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1799073661
               );

               throw new RuntimeException("double");
            }

            var16 = 2002765794;
            boolean var2 = false;
            this.m2053(var2);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1157742829) {
               var16 = 1296872489;
               boolean var8 = true;
               this.m2052(var8);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1785045322) {
                  break label75;
               }

               var16 = 1783995554;
               boolean var9 = false;
               this.f2037 = var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1387062547) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1387062547) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 901186775);

                  throw new RuntimeException("double");
               }

               var16 = 353816362;
               boolean var10 = false;
               this.f2050 = var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1464436400) {
                  var16 = 1386577466;
                  boolean var11 = false;
                  this.f2052 = var11;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1792282158) {
                     return;
                  }
                  break label75;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1856306721) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (435567812 ^ var16)) {
               int var10000 = 697908477 ^ var16;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1157742829 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1271484858 ^ var16)) {
                  var10000 = 1841618459 ^ var16;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == -1464436400 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (1498625800 ^ var16)) {
                     var10000 = 2025745476 ^ var16;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -1792282158) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (321382765 ^ var16)) {
            int var20 = 1600582725 ^ var16;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 1785045322 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == (116324187 ^ var16)) {
               var20 = 404172106 ^ var16;
               throw new IOException("double");
            }
         }
      }
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var224;
      label914: {
         label913: {
            label912: {
               label911: {
                  label910: {
                     label909: {
                        label999: {
                           label906: {
                              label905: {
                                 label904: {
                                    label903: {
                                       label902: {
                                          label901: {
                                             label900: {
                                                label899: {
                                                   label994: {
                                                      label897: {
                                                         label995: {
                                                            var224 = 1162334786;
                                                            label809:
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == 708743698) {
                                                               var224 = 545882348;
                                                               if (!this.isInGame()) {
                                                                  m2086(var224, 1737602877);
                                                                  return;
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 72091489) {
                                                                  break label995;
                                                               }

                                                               var224 = 940424394;
                                                               if (!var1.isPre()) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -1066539439) {
                                                                     do {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -1066539439) {
                                                                        }
                                                                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 95863276);

                                                                     throw new IllegalAccessException("double");
                                                                  }

                                                                  return;
                                                               }

                                                               label893:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var224)) {
                                                                     case 211461578:
                                                                        var224 = 1810593663;
                                                                        break label893;
                                                                     case 1105485779:
                                                                        break;
                                                                     case 1589543687:
                                                                     default:
                                                                        break label897;
                                                                     case 1700037291:
                                                                        break label893;
                                                                  }
                                                               }

                                                               this.m2049();
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1599847419) {
                                                                  break label994;
                                                               }

                                                               var224 = 103456013 ^ var224;
                                                               if (mc.currentScreen != null) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1846498195) {
                                                                     break label902;
                                                                  }

                                                                  var224 = 1286785198 ^ var224;
                                                                  byte var3 = (byte)(561193692 ^ var224);
                                                                  this.m2052((boolean)var3);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 194582241) {
                                                                     do {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 194582241) {
                                                                        }
                                                                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != (970202246 ^ var224));

                                                                     int var10000 = 1101723677 ^ var224;
                                                                     throw new RuntimeException("double");
                                                                  }

                                                                  var224 = 1874178677 ^ var224;
                                                               } else {
                                                                  label884:
                                                                  while (true) {
                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var224)) {
                                                                        case 78109693:
                                                                           var224 ^= 587692763;
                                                                           break label884;
                                                                        case 149718004:
                                                                        default:
                                                                           break label899;
                                                                        case 807199567:
                                                                           break;
                                                                        case 1232606098:
                                                                           break label884;
                                                                     }
                                                                  }
                                                               }

                                                               float var122;
                                                               if (C31.isActived() != (1321636009 ^ var224)) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1983153482) {
                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -806790712) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (933239855 ^ var224)) {
                                                                           int var227 = 1901322329 ^ var224;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == 1983153482
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (2048859408 ^ var224)) {
                                                                              var227 = 1950400230 ^ var224;
                                                                              throw new RuntimeException("double");
                                                                           }
                                                                        }
                                                                     }
                                                                  }

                                                                  var224 ^= 1802027204;
                                                                  var122 = C31.getSmoothedYaw();
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 762479465) {
                                                                     do {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 762479465) {
                                                                        }
                                                                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != (1631681034 ^ var224));

                                                                     int var226 = 972309226 ^ var224;
                                                                     throw new IllegalAccessException("double");
                                                                  }

                                                                  label874:
                                                                  while (true) {
                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var224)) {
                                                                        case 151101053:
                                                                           var224 ^= 112576248;
                                                                           break label874;
                                                                        case 1349305660:
                                                                           break;
                                                                        case 1731960411:
                                                                        default:
                                                                           break label912;
                                                                        case 1813003320:
                                                                           break label874;
                                                                     }
                                                                  }

                                                                  try {
                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var224) != 67457243) {
                                                                        throw null;
                                                                     }

                                                                     throw new IllegalAccessException();
                                                                  } catch (IllegalAccessException var198) {
                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var224)) {
                                                                        case 417117353:
                                                                           var224 = 1595076401 ^ var224;
                                                                           break;
                                                                        case 2117794776:
                                                                           var224 = 1942890207 ^ var224;
                                                                           break;
                                                                        default:
                                                                           throw new IllegalAccessException("Error in hash");
                                                                     }
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -531903197) {
                                                                     break label901;
                                                                  }

                                                                  var224 = m2086(var224, 668756342);
                                                               } else {
                                                                  var224 = m2086(var224, 1554323624);
                                                                  var122 = mc.thePlayer.rotationYaw;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -1826865144) {
                                                                     break label900;
                                                                  }

                                                                  var224 = 1236703443 ^ var224;
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -559380846) {
                                                                  break label901;
                                                               }

                                                               var224 = 1871379539 ^ var224;
                                                               float var117;
                                                               if (C31.isActived() != (878701697 ^ var224)) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -1560321015) {
                                                                     break label912;
                                                                  }

                                                                  var224 = 2035167012 ^ var224;
                                                                  var117 = C31.getRotationPitch();
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1754144042) {
                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1754144042) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (1816080971 ^ var224)) {
                                                                           int var230 = 1734864876 ^ var224;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == -1067761150
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (332045007 ^ var224)) {
                                                                              var230 = 1152934270 ^ var224;
                                                                              throw new IOException("double");
                                                                           }
                                                                        }
                                                                     }
                                                                  }

                                                                  var224 = m2086(var224, 422984586);

                                                                  try {
                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var224) != 51193084) {
                                                                        throw null;
                                                                     }

                                                                     throw new IllegalAccessException();
                                                                  } catch (IllegalAccessException var197) {
                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var224)) {
                                                                        case -1589657222:
                                                                           var224 = 1657357761 ^ var224;
                                                                           break;
                                                                        case 1761485072:
                                                                           var224 = m2086(var224, 1005681100);
                                                                           break;
                                                                        default:
                                                                           throw new IOException("Error in hash");
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -1217007759) {
                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -1217007759) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != (500559268 ^ var224));

                                                                        int var229 = 732573072 ^ var224;
                                                                        throw new IOException("double");
                                                                     }

                                                                     var224 = m2086(var224, 1854311823);
                                                                  }
                                                               } else {
                                                                  label864:
                                                                  while (true) {
                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var224)) {
                                                                        case 91876966:
                                                                           var224 ^= 819303558;
                                                                           break label864;
                                                                        case 918134060:
                                                                        default:
                                                                           break label902;
                                                                        case 1010291509:
                                                                           break;
                                                                        case 1515168132:
                                                                           break label864;
                                                                     }
                                                                  }

                                                                  var117 = mc.thePlayer.rotationPitch;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 609468472) {
                                                                     break label899;
                                                                  }

                                                                  var224 = 1558333542 ^ var224;
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -1019116790) {
                                                                  break label903;
                                                               }

                                                               var224 ^= 1176912710;
                                                               if (this.f2047 != (508457767 ^ var224)) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -227305160) {
                                                                     break label913;
                                                                  }

                                                                  var224 = 374671959 ^ var224;
                                                                  float var151 = mc.thePlayer.rotationYaw;
                                                                  this.f2042 = var151;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == 1088146304) {
                                                                     var224 = 111635376 ^ var224;
                                                                     float var154 = mc.thePlayer.rotationPitch;
                                                                     this.f2043 = var154;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1977652736) {
                                                                        break label910;
                                                                     }

                                                                     var224 = 198462507 ^ var224;
                                                                     float var186 = this.f2042;
                                                                     float var189 = this.f2043;
                                                                     byte var190 = (byte)(90726122 ^ var224);
                                                                     float[] var191 = this.m2063(var122, var117, var186, var189, (boolean)var190);
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 725808984) {
                                                                        break label909;
                                                                     }

                                                                     var224 = 1469108783 ^ var224;
                                                                     byte var156 = (byte)(1392020676 ^ var224);
                                                                     float var98 = var191[var156];
                                                                     float var158 = this.f2042;
                                                                     float var101 = Math.abs(MathHelper.wrapAngleTo180_float(var98 - var158));
                                                                     float var298;
                                                                     if (((var298 = var101 - 0.5F) == 0.0F ? 0 : (var298 < 0.0F ? -1 : 1))
                                                                        < (1392020676 ^ var224)) {
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -1748736478) {
                                                                           break label900;
                                                                        }

                                                                        var224 = 48205870 ^ var224;
                                                                        byte var160 = (byte)(1344740587 ^ var224);
                                                                        float var104 = var191[var160];
                                                                        float var162 = this.f2043;
                                                                        float var105 = var104 - var162;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -2126977198) {
                                                                           break label911;
                                                                        }

                                                                        var224 = 1891712016 ^ var224;
                                                                        float var106 = Math.abs(var105);
                                                                        float var299;
                                                                        if (((var299 = var106 - 0.5F) == 0.0F ? 0 : (var299 < 0.0F ? -1 : 1))
                                                                           < (551952634 ^ var224)) {
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 120653777) {
                                                                              break label914;
                                                                           }

                                                                           var224 ^= 1069919401;
                                                                           byte var170 = (byte)(522423379 ^ var224);
                                                                           this.f2047 = (boolean)var170;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -115580264) {
                                                                              break label914;
                                                                           }

                                                                           var224 = 65287837 ^ var224;
                                                                           this.m2054();
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == -432155024) {
                                                                              int var269 = 392862640 ^ var224;
                                                                              return;
                                                                           }
                                                                           break label906;
                                                                        }

                                                                        var224 = 144229869 ^ var224;
                                                                     } else {
                                                                        var224 = m2086(var224, 2055629267);
                                                                     }

                                                                     byte var164 = (byte)(679404823 ^ var224);
                                                                     float var109 = var191[var164];
                                                                     byte var183 = (byte)(679404822 ^ var224);
                                                                     float var166 = var191[var183];
                                                                     C36.Request var110 = C36.request(var109, var166);
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1140271289) {
                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1140271289) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != (1529389668 ^ var224));

                                                                        int var275 = 2082395926 ^ var224;
                                                                        throw new IllegalAccessException("double");
                                                                     }

                                                                     var224 = 1876894835 ^ var224;
                                                                     C36.Request var111 = var110.owner(this);
                                                                     byte var168 = (byte)(1201783136 ^ var224);
                                                                     C36.Request var112 = var111.priority(var168);
                                                                     C36.Request var113 = var112.speed(180.0F);
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == 1024330530) {
                                                                        var224 ^= 1637605892;
                                                                        C36.submit(var113);
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == 835787521) {
                                                                           int var274 = 1070008409 ^ var224;
                                                                           return;
                                                                        }
                                                                        break label913;
                                                                     }
                                                                     break label903;
                                                                  }
                                                                  break label994;
                                                               }

                                                               label856:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var224)) {
                                                                     case 52157471:
                                                                        break;
                                                                     case 179822933:
                                                                        var224 ^= 944679765;
                                                                     case 789361083:
                                                                        break label856;
                                                                     case 1186976784:
                                                                     default:
                                                                        break label904;
                                                                  }
                                                               }

                                                               if (this.f2046 == (637589618 ^ var224)) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == 805749649) {
                                                                     int var265 = 1535343485 ^ var224;
                                                                     return;
                                                                  }
                                                                  break label903;
                                                               }

                                                               var224 = m2086(var224, 1242979469);
                                                               float var184 = this.f2042;
                                                               float var187 = this.f2043;
                                                               byte var7 = (byte)(1813415167 ^ var224);
                                                               float[] var10 = this.m2063(var122, var117, var184, var187, (boolean)var7);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1622419451) {
                                                                  break label905;
                                                               }

                                                               var224 = 1843683232 ^ var224;
                                                               if (this.f2038 != (32693087 ^ var224)) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 261544696) {
                                                                     break label995;
                                                                  }

                                                                  var224 = 674853121 ^ var224;
                                                                  if (this.f2044 != null) {
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1314738929) {
                                                                        break label901;
                                                                     }

                                                                     var224 = 1658157299 ^ var224;
                                                                     byte var124 = (byte)(1260311213 ^ var224);
                                                                     float var39 = var10[var124];
                                                                     byte var171 = (byte)(1260311212 ^ var224);
                                                                     float var126 = var10[var171];
                                                                     double var175 = this.f2027.getValue();
                                                                     MovingObjectPosition var11 = C46.rayTraceBlock(var39, var126, var175);
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1492555114) {
                                                                        break label904;
                                                                     }

                                                                     var224 = 1233305018 ^ var224;
                                                                     if (var11 != null) {
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 350451896) {
                                                                           while (true) {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 572971946) {
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (1573371557 ^ var224)) {
                                                                                 int var254 = 145460359 ^ var224;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == 1761485072
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (342277843 ^ var224)) {
                                                                                    var254 = 1546097243 ^ var224;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == 350451896
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (1686630219 ^ var224)) {
                                                                                       var254 = 145081920 ^ var224;
                                                                                       throw new RuntimeException("double");
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }
                                                                        }

                                                                        var224 = 1942975363 ^ var224;
                                                                        BlockPos var43 = this.f2044;
                                                                        BlockPos var128 = var11.getBlockPos();
                                                                        if (var43.equals(var128) != (1901272212 ^ var224)) {
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -1969691485) {
                                                                              do {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -1969691485) {
                                                                                 }
                                                                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != (301985115 ^ var224));

                                                                              int var253 = 1550728708 ^ var224;
                                                                              throw new RuntimeException("double");
                                                                           }

                                                                           var224 = 640081257 ^ var224;
                                                                           EnumFacing var46 = this.f2045;
                                                                           EnumFacing var130 = var11.sideHit;
                                                                           label832:
                                                                           if (var46 == var130) {
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -1146220566) {
                                                                                 break label999;
                                                                              }

                                                                              var224 = 960639781 ^ var224;
                                                                              int var12 = (int)this.f2030.getValue().doubleValue();
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1908381379) {
                                                                                 while (true) {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1908381379) {
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (863131996 ^ var224)) {
                                                                                       int var246 = 1951637612 ^ var224;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == -1589657222
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (736287906 ^ var224)) {
                                                                                          var246 = 1823411151 ^ var224;
                                                                                          throw new IllegalAccessException("double");
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }

                                                                              var224 = 253401326 ^ var224;
                                                                              if (var12 != (1630366262 ^ var224)) {
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 158028211) {
                                                                                    break label897;
                                                                                 }

                                                                                 var224 = 877764707 ^ var224;
                                                                                 int var55 = this.f2049;
                                                                                 if (var55 >= var12) {
                                                                                    var224 = 2047839049 ^ var224;
                                                                                    break label832;
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -1410968918) {
                                                                                    do {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -1410968918) {
                                                                                       }
                                                                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != (916035467 ^ var224));

                                                                                    int var234 = 891032513 ^ var224;
                                                                                    throw new RuntimeException("double");
                                                                                 }

                                                                                 var224 = 50044501 ^ var224;
                                                                              } else {
                                                                                 var224 ^= 917126710;
                                                                              }

                                                                              double var13 = this.f2031.getValue();
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -1137008638) {
                                                                                 break label995;
                                                                              }

                                                                              var224 = 1162208837 ^ var224;
                                                                              float var120;
                                                                              if (C31.isActived() != (314749509 ^ var224)) {
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -1776971224) {
                                                                                    break label900;
                                                                                 }

                                                                                 var224 = 407777847 ^ var224;
                                                                                 var120 = C31.getSmoothedYaw();
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1415840656) {
                                                                                    break label999;
                                                                                 }

                                                                                 var224 = m2086(var224, 150658913);

                                                                                 try {
                                                                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var224) != 38730583) {
                                                                                       throw null;
                                                                                    }

                                                                                    throw new RuntimeException();
                                                                                 } catch (RuntimeException var196) {
                                                                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var224)) {
                                                                                       case -1067761150:
                                                                                          var224 = m2086(var224, 679363543);
                                                                                          break;
                                                                                       case 330496152:
                                                                                          var224 = 1912829060 ^ var224;
                                                                                          break;
                                                                                       default:
                                                                                          throw new IllegalAccessException("Error in hash");
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -2086052677) {
                                                                                       do {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -2086052677) {
                                                                                          }
                                                                                       } while (
                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != (188024323 ^ var224)
                                                                                       );

                                                                                       int var236 = 1926507983 ^ var224;
                                                                                       throw new IOException("double");
                                                                                    }

                                                                                    var224 = 1885840094 ^ var224;
                                                                                 }
                                                                              } else {
                                                                                 var224 = m2086(var224, 1349910606);
                                                                                 var120 = mc.thePlayer.rotationYaw;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 363171930) {
                                                                                    do {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 363171930) {
                                                                                       }
                                                                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != (58197594 ^ var224));

                                                                                    int var245 = 311066994 ^ var224;
                                                                                    throw new IllegalAccessException("double");
                                                                                 }

                                                                                 var224 = 1118190402 ^ var224;
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 9718344) {
                                                                                 break label905;
                                                                              }

                                                                              var224 = 1919407663 ^ var224;
                                                                              float var121;
                                                                              if (C31.isActived() != (1920294758 ^ var224)) {
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -1817511117) {
                                                                                    do {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -1817511117) {
                                                                                       }
                                                                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != (759789048 ^ var224));

                                                                                    int var240 = 1679511605 ^ var224;
                                                                                    throw new IllegalAccessException("double");
                                                                                 }

                                                                                 var224 = 1184901276 ^ var224;
                                                                                 var121 = C31.getRotationPitch();
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -1498693679) {
                                                                                    break label912;
                                                                                 }

                                                                                 var224 = m2086(var224, 750350296);

                                                                                 try {
                                                                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var224) != 256997037) {
                                                                                       throw null;
                                                                                    }

                                                                                    throw new IllegalAccessException();
                                                                                 } catch (IllegalAccessException var195) {
                                                                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var224)) {
                                                                                       case -1017069296:
                                                                                          var224 = 1466799895 ^ var224;
                                                                                          break;
                                                                                       case 1456251811:
                                                                                          var224 = m2086(var224, 634919745);
                                                                                          break;
                                                                                       default:
                                                                                          throw new RuntimeException("Error in hash");
                                                                                    }
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 2014083498) {
                                                                                    break label999;
                                                                                 }

                                                                                 var224 = m2086(var224, 1385152877);
                                                                              } else {
                                                                                 label815:
                                                                                 while (true) {
                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var224)) {
                                                                                       case 230890144:
                                                                                          var224 ^= 155440745;
                                                                                       case 1921006583:
                                                                                          var121 = mc.thePlayer.rotationPitch;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -642496389) {
                                                                                             do {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -642496389) {
                                                                                                }
                                                                                             } while (
                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(var224)
                                                                                                   != (1283912295 ^ var224)
                                                                                             );

                                                                                             int var244 = 2118689099 ^ var224;
                                                                                             throw new IOException("double");
                                                                                          }

                                                                                          var224 = 1723385687 ^ var224;
                                                                                          break label815;
                                                                                       case 509776438:
                                                                                          break;
                                                                                       case 1961269488:
                                                                                       default:
                                                                                          break label809;
                                                                                    }
                                                                                 }
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -328043840) {
                                                                                 break label899;
                                                                              }

                                                                              var224 = 1512716100 ^ var224;
                                                                              byte var132 = (byte)(1201961244 ^ var224);
                                                                              float var68 = var10[var132];
                                                                              double var72 = Math.abs(MathHelper.wrapAngleTo180_float(var68 - var120));
                                                                              double var300;
                                                                              if (((var300 = var72 - var13) == 0.0 ? 0 : (var300 < 0.0 ? -1 : 1))
                                                                                 <= (1201961244 ^ var224)) {
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1025755362) {
                                                                                    break label999;
                                                                                 }

                                                                                 var224 = 145546542 ^ var224;
                                                                                 byte var134 = (byte)(1325966387 ^ var224);
                                                                                 float var76 = var10[var134];
                                                                                 float var77 = var76 - var121;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 2017796498) {
                                                                                    do {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 2017796498) {
                                                                                       }
                                                                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != (866630688 ^ var224));

                                                                                    int var243 = 126408036 ^ var224;
                                                                                    throw new IllegalAccessException("double");
                                                                                 }

                                                                                 var224 = 1828032575 ^ var224;
                                                                                 double var79 = Math.abs(var77);
                                                                                 double var301;
                                                                                 if (((var301 = var79 - var13) == 0.0 ? 0 : (var301 < 0.0 ? -1 : 1))
                                                                                    <= (603796493 ^ var224)) {
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 535404649) {
                                                                                       do {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 535404649) {
                                                                                          }
                                                                                       } while (
                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != (135470715 ^ var224)
                                                                                       );

                                                                                       int var242 = 223576824 ^ var224;
                                                                                       throw new IllegalAccessException("double");
                                                                                    }

                                                                                    var224 = 2051283720 ^ var224;
                                                                                    BlockPos var137 = var11.getBlockPos();
                                                                                    this.f2034 = var137;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -842434518) {
                                                                                       break label999;
                                                                                    }

                                                                                    var224 = 511909101 ^ var224;
                                                                                    EnumFacing var139 = var11.sideHit;
                                                                                    this.f2035 = var139;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 970039106) {
                                                                                       break label909;
                                                                                    }

                                                                                    var224 = 246868304 ^ var224;
                                                                                    Vec3 var141 = var11.hitVec;
                                                                                    this.f2036 = var141;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1281807810) {
                                                                                       break label910;
                                                                                    }

                                                                                    var224 = 122709148 ^ var224;
                                                                                    byte var142 = (byte)(1323089445 ^ var224);
                                                                                    this.f2037 = (boolean)var142;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1994780962) {
                                                                                       break label911;
                                                                                    }

                                                                                    var224 = 1638924088 ^ var224;
                                                                                 } else {
                                                                                    var224 = 210662673 ^ var224;
                                                                                 }
                                                                              } else {
                                                                                 var224 ^= 1758935040;
                                                                              }
                                                                           } else {
                                                                              label831:
                                                                              while (true) {
                                                                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var224)) {
                                                                                    case 107147641:
                                                                                       break label831;
                                                                                    case 158625967:
                                                                                       var224 ^= 2013692129;
                                                                                       break label831;
                                                                                    case 320367856:
                                                                                       break;
                                                                                    case 1348393593:
                                                                                    default:
                                                                                       break label994;
                                                                                 }
                                                                              }
                                                                           }
                                                                        } else {
                                                                           var224 = m2086(var224, 1579179400);
                                                                        }
                                                                     } else {
                                                                        var224 = 770649611 ^ var224;
                                                                     }
                                                                  } else {
                                                                     var224 = m2086(var224, 112782146);
                                                                  }
                                                               } else {
                                                                  label845:
                                                                  while (true) {
                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var224)) {
                                                                        case 16749211:
                                                                        default:
                                                                           do {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1456251811) {
                                                                              }
                                                                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != (1747571726 ^ var224));

                                                                           int var262 = 591053291 ^ var224;
                                                                           throw new IllegalAccessException("double");
                                                                        case 30649435:
                                                                           var224 ^= 780245571;
                                                                           break label845;
                                                                        case 384136070:
                                                                           break;
                                                                        case 2079883639:
                                                                           break label845;
                                                                     }
                                                                  }
                                                               }

                                                               byte var143 = (byte)(796082460 ^ var224);
                                                               float var87 = var10[var143];
                                                               byte var181 = (byte)(796082461 ^ var224);
                                                               float var145 = var10[var181];
                                                               C36.Request var88 = C36.request(var87, var145);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == 2073692385) {
                                                                  var224 = 1473312315 ^ var224;
                                                                  C36.Request var89 = var88.owner(this);
                                                                  byte var147 = (byte)(2023995171 ^ var224);
                                                                  C36.Request var90 = var89.priority(var147);
                                                                  C36.Request var91 = var90.speed(180.0F);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == -987907781) {
                                                                     var224 = 1179092189 ^ var224;
                                                                     C36.submit(var91);
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == -148791343) {
                                                                        int var261 = 2057365647 ^ var224;
                                                                        return;
                                                                     }

                                                                     do {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -148791343) {
                                                                        }
                                                                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != (990398902 ^ var224));

                                                                     int var260 = 947297501 ^ var224;
                                                                     throw new IOException("double");
                                                                  }

                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -987907781) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != (708282014 ^ var224));

                                                                  int var259 = 1151064961 ^ var224;
                                                                  throw new IOException("double");
                                                               }
                                                               break label906;
                                                            }

                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 708743698) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != (1960979842 ^ var224));

                                                            int var241 = 1173116487 ^ var224;
                                                            throw new RuntimeException("double");
                                                         }

                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -1137008638) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (699619495 ^ var224)) {
                                                               int var295 = 1621321249 ^ var224;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == 72091489
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (1198756160 ^ var224)) {
                                                                  var295 = 1513150298 ^ var224;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == 261544696
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (514669705 ^ var224)) {
                                                                     var295 = 306374399 ^ var224;
                                                                     throw new IOException("double");
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      }

                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 158028211) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != (699807154 ^ var224));

                                                      int var235 = 87000802 ^ var224;
                                                      throw new RuntimeException("double");
                                                   }

                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1599847419) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (127183618 ^ var224)) {
                                                         int var293 = 782814482 ^ var224;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == 1088146304
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (1402610306 ^ var224)) {
                                                            var293 = 704614535 ^ var224;
                                                            throw new RuntimeException("double");
                                                         }
                                                      }
                                                   }
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -328043840) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (2063645503 ^ var224)) {
                                                      int var285 = 2074059299 ^ var224;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == 609468472
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (1455333002 ^ var224)) {
                                                         var285 = 886768923 ^ var224;
                                                         throw new RuntimeException("double");
                                                      }
                                                   }
                                                }
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -1776971224) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (1981422216 ^ var224)) {
                                                   int var290 = 1681532956 ^ var224;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == -1748736478
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (297067777 ^ var224)) {
                                                      var290 = 50774643 ^ var224;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == -1826865144
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (714283696 ^ var224)) {
                                                         var290 = 1080499161 ^ var224;
                                                         throw new IOException("double");
                                                      }
                                                   }
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -559380846) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (1304213764 ^ var224)) {
                                                int var287 = 142926013 ^ var224;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == 1314738929
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (160583944 ^ var224)) {
                                                   var287 = 1350460292 ^ var224;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == -531903197
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (678631270 ^ var224)) {
                                                      var287 = 591245162 ^ var224;
                                                      throw new IllegalAccessException("double");
                                                   }
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1846498195) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (528309417 ^ var224)) {
                                             int var232 = 988465341 ^ var224;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == -1017069296
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (1853660182 ^ var224)) {
                                                var232 = 617065346 ^ var224;
                                                throw new RuntimeException("double");
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1024330530) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (396489061 ^ var224)) {
                                          int var282 = 1956896597 ^ var224;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == -1019116790
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (1658095292 ^ var224)) {
                                             var282 = 1321306421 ^ var224;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == 805749649
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (1410693028 ^ var224)) {
                                                var282 = 538739334 ^ var224;
                                                throw new RuntimeException("double");
                                             }
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1492555114) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (623729735 ^ var224)) {
                                       int var257 = 1649422257 ^ var224;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == 417117353
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (686529730 ^ var224)) {
                                          var257 = 628932355 ^ var224;
                                          throw new IOException();
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 9718344) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (1496163908 ^ var224)) {
                                    int var263 = 746513731 ^ var224;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == 1622419451
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (831586761 ^ var224)) {
                                       var263 = 498239704 ^ var224;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1567165424) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (311115929 ^ var224)) {
                                 int var266 = 551641125 ^ var224;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == 2073692385
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (383279114 ^ var224)) {
                                    var266 = 897075528 ^ var224;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == -432155024
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (74698732 ^ var224)) {
                                       var266 = 1176893745 ^ var224;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1415840656) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (1958745759 ^ var224)) {
                              int var248 = 193421641 ^ var224;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == -1146220566 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (393053458 ^ var224)
                                 )
                               {
                                 var248 = 1964146613 ^ var224;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == 1025755362
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (125640380 ^ var224)) {
                                    var248 = 1113382348 ^ var224;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == -842434518
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (313659301 ^ var224)) {
                                       var248 = 1661870967 ^ var224;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == 2014083498
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (312985267 ^ var224)) {
                                          var248 = 91966290 ^ var224;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 970039106) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (737897452 ^ var224)) {
                           int var276 = 1511151859 ^ var224;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == 725808984 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (1219324884 ^ var224)) {
                              var276 = 2078198895 ^ var224;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1281807810) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (1776603847 ^ var224)) {
                        int var278 = 1735619685 ^ var224;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == 1977652736 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (518067451 ^ var224)) {
                           var278 = 1859064650 ^ var224;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 1994780962) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (2093928037 ^ var224)) {
                     int var272 = 269522008 ^ var224;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == -2126977198 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (954991164 ^ var224)) {
                        var272 = 2098956119 ^ var224;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 2117794776) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (2011029489 ^ var224)) {
                  int var237 = 416961126 ^ var224;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == -1560321015 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (1709420110 ^ var224)) {
                     var237 = 632092256 ^ var224;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == -1498693679 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (796091557 ^ var224)) {
                        var237 = 1528025742 ^ var224;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != -227305160) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (606527484 ^ var224)) {
               int var280 = 202130164 ^ var224;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == 835787521 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (1875749616 ^ var224)) {
                  var280 = 2046768500 ^ var224;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) != 120653777) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (830352250 ^ var224)) {
            int var270 = 544544662 ^ var224;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == -115580264 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var224) == (228989862 ^ var224)) {
               var270 = 462492358 ^ var224;
               throw new RuntimeException("double");
            }
         }
      }
   }

   @Override
   public void onMoveEvent(C194 var1) {
      int var13;
      label109: {
         label104: {
            var13 = 1023427366;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -402515663) {
               var13 = 521650339;
               if (!this.f2038) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -121764584) {
                     break label109;
                  }

                  var13 = 458803181;
                  if (!this.f2047) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -624541848) {
                        break label109;
                     }

                     var13 = 1025277878;
                     if (!this.f2046) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -387711567) {
                           return;
                        }
                        break label104;
                     }

                     var13 = 1470729823;
                  } else {
                     var13 = 1470729823;
                  }
               } else {
                  label93:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
                        case 58454395:
                           break;
                        case 205396524:
                           var13 = 1470729823;
                           break label93;
                        case 1015541561:
                        default:
                           break label104;
                        case 1557700236:
                           break label93;
                     }
                  }
               }

               if (C31.isActived() == (1470729823 ^ var13)) {
                  m2086(var13, 1775305327);
                  return;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1119063302) {
                  break label109;
               }

               var13 = 335733471 ^ var13;
               C416.fixStrafe(C31.getSmoothedYaw());
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 492528642) {
                  int var17 = 2111037616 ^ var13;
                  return;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -205233791) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (100724294 ^ var13)) {
                  int var14 = 2021732063 ^ var13;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -402515663 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (550952757 ^ var13)) {
                     var14 = 2039932703 ^ var13;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == 492528642 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (108688805 ^ var13)) {
                        var14 = 1795803052 ^ var13;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -387711567) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != (1850940677 ^ var13));

         int var10000 = 1122404194 ^ var13;
         throw new IOException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) != -1119063302) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1234256315 ^ var13)) {
            int var18 = 1487432531 ^ var13;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -121764584 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1088700440 ^ var13)) {
               var18 = 2086436019 ^ var13;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -214852966 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (1196370127 ^ var13)) {
                  var18 = 391717178 ^ var13;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == -624541848 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var13) == (592842114 ^ var13)) {
                     var18 = 513226434 ^ var13;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      }
   }

   @Override
   public void onUpdateEvent(C403 var1) {
      int var44;
      label227: {
         label209: {
            label208: {
               label207: {
                  var44 = 546943712;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 80582401) {
                     var44 = 1813135510;
                     if (!this.isInGame()) {
                        m2086(var44, 1036400217);
                        return;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1620182195) {
                        break label207;
                     }

                     var44 = 302947237;
                     if (!this.f2037) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1871389400) {
                           return;
                        }
                        break label207;
                     }

                     label203:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                           case 50093953:
                              var44 = 1046105774;
                           case 218339672:
                              break label203;
                           case 407154221:
                           default:
                              break label208;
                           case 2144628951:
                        }
                     }

                     byte var3 = (byte)(1046105774 ^ var44);
                     this.f2037 = (boolean)var3;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -221088399) {
                        break label209;
                     }

                     var44 ^= 1107839636;
                     if (this.f2034 == null) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                              case 14586978:
                                 int var54 = 1325823960 ^ var44;
                                 return;
                              case 201266385:
                              default:
                                 break label207;
                              case 404664961:
                                 break;
                              case 918276088:
                                 return;
                           }
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -493870637) {
                        break label227;
                     }

                     var44 ^= 1599792319;
                     if (this.f2035 != null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 407307305) {
                           break label208;
                        }

                        var44 ^= 1942561412;
                        if (this.f2036 == null) {
                           m2086(var44, 1670754787);
                           return;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -2045898742) {
                           break label207;
                        }

                        var44 ^= 1277229220;
                        PlayerControllerMP var20 = mc.playerController;
                        EntityPlayerSP var29 = mc.thePlayer;
                        WorldClient var35 = mc.theWorld;
                        EntityPlayerSP var37 = mc.thePlayer;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -418786008) {
                           break label209;
                        }

                        var44 ^= 64496340;
                        ItemStack var38 = var37.getHeldItem();
                        BlockPos var39 = this.f2034;
                        EnumFacing var40 = this.f2035;
                        Vec3 var41 = this.f2036;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -104283256) {
                           break label208;
                        }

                        var44 ^= 802466840;
                        if (var20.onPlayerRightClick(var29, var35, var38, var39, var40, var41) == (820884585 ^ var44)) {
                           m2086(var44, 62506891);
                           return;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -2022857911) {
                           break label209;
                        }

                        var44 ^= 2097936580;
                        EnumFacing var23 = this.f2035;
                        EnumFacing var30 = EnumFacing.UP;
                        if (var23 != var30) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1865573738) {
                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 1865573738) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1682122311 ^ var44)) {
                                    int var10000 = 1249984708 ^ var44;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1700552943
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (908156600 ^ var44)) {
                                       var10000 = 1117480404 ^ var44;
                                       throw new IllegalAccessException("double");
                                    }
                                 }
                              }
                           }

                           var44 ^= 1912803782;
                           int var31 = this.f2049;
                           byte var36 = (byte)(1071996266 ^ var44);
                           int var32 = var31 + var36;
                           this.f2049 = var32;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -13964455) {
                              break label227;
                           }

                           var44 ^= 509100019;
                        } else {
                           label159:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                                 case 116291945:
                                    var44 ^= 1817914933;
                                    break label159;
                                 case 287815614:
                                    break;
                                 case 758808999:
                                 default:
                                    break label209;
                                 case 1733364902:
                                    break label159;
                              }
                           }
                        }

                        BlockPos var34 = this.f2034;
                        this.f2048 = var34;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 233510081) {
                           break label209;
                        }

                        var44 ^= 269241818;
                        mc.thePlayer.swingItem();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1920370159) {
                           int var46 = 48585888 ^ var44;
                           return;
                        }
                     } else {
                        label192:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var44)) {
                              case 65081353:
                                 int var51 = 274502503 ^ var44;
                                 return;
                              case 774743916:
                              default:
                                 break label192;
                              case 1213151895:
                                 break;
                              case 1977608152:
                                 return;
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1920370159) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (114575587 ^ var44)) {
                        int var49 = 422428077 ^ var44;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 80582401 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1424808765 ^ var44)) {
                           var49 = 896344817 ^ var44;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -1901873542) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (5617969 ^ var44)) {
                     int var59 = 1471180411 ^ var44;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -1871389400 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1833695430 ^ var44)) {
                        var59 = 1586810557 ^ var44;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 1620182195 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (786384925 ^ var44)) {
                           var59 = 302651473 ^ var44;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -2045898742 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1495299320 ^ var44)) {
                              var59 = 1971892789 ^ var44;
                              throw new IOException("double");
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != 407307305) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (330729685 ^ var44)) {
                  int var47 = 611428113 ^ var44;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -104283256 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (650188082 ^ var44)) {
                     var47 = 57483919 ^ var44;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -221088399) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (2038268474 ^ var44)) {
               int var55 = 2052455375 ^ var44;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == 233510081 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (833127919 ^ var44)) {
                  var55 = 582644542 ^ var44;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -418786008 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (283606412 ^ var44)) {
                     var55 = 1325415463 ^ var44;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -2022857911 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1948607660 ^ var44)) {
                        var55 = 1932458029 ^ var44;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) != -493870637) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (1291341490 ^ var44)) {
            int var52 = 194253016 ^ var44;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == -13964455 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var44) == (528642543 ^ var44)) {
               var52 = 1498681224 ^ var44;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   @Override
   public void onClickEvent(C309 var1) {
      int var11;
      label96: {
         var11 = 1002111255;
         label74:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -573044551) {
            var11 = 1533348770;
            if (!this.f2038) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -618111726) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -618111726) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1263280874);

                  throw new RuntimeException("double");
               }

               var11 = 1205959056;
               if (!this.f2047) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1057737858) {
                     break label96;
                  }

                  var11 = 837764999;
                  if (!this.f2046) {
                     m2086(var11, 1720075468);
                     return;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1887814599) {
                     break label96;
                  }

                  var11 = 1731833612;
               } else {
                  label70:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
                        case 189045862:
                           var11 = 1731833612;
                           break label70;
                        case 683238905:
                        default:
                           break label96;
                        case 903356617:
                           break label70;
                        case 1716618956:
                     }
                  }
               }
            } else {
               label80:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
                     case 18062828:
                        var11 = 1731833612;
                     case 242107605:
                        break label80;
                     case 441920354:
                     default:
                        break label74;
                     case 878644159:
                  }
               }
            }

            var1.cancel();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 969767011) {
               int var15 = 810593351 ^ var11;
               return;
            }
            break label96;
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -573044551) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != (1431793422 ^ var11));

         int var10000 = 1015228182 ^ var11;
         throw new IOException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 969767011) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (245781764 ^ var11)) {
            int var12 = 357621695 ^ var11;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1057737858 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1178506880 ^ var11)) {
               var12 = 282613444 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1887814599 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (700334157 ^ var11)) {
                  var12 = 274969971 ^ var11;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   @Override
   public void onClickEventRight(C353 var1) {
      int var11;
      label91: {
         label97: {
            var11 = 1570345180;
            label79:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -322140446) {
               var11 = 577863250;
               if (!this.f2038) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 327938705) {
                     break label91;
                  }

                  var11 = 1630289223;
                  if (!this.f2047) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 157411899) {
                        break label79;
                     }

                     var11 = 1396804289;
                     if (!this.f2046) {
                        return;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1710467574) {
                        break label97;
                     }

                     var11 = 1514530098;
                  } else {
                     label69:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
                           case 110981305:
                              break;
                           case 205903765:
                              var11 = 1514530098;
                              break label69;
                           case 660059727:
                           default:
                              break label91;
                           case 1403470113:
                              break label69;
                        }
                     }
                  }
               } else {
                  label86:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
                        case 41269329:
                           break label86;
                        case 45860559:
                           var11 = 1514530098;
                           break label86;
                        case 569907171:
                           break;
                        case 1432501508:
                        default:
                           break label97;
                     }
                  }
               }

               var1.cancel();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -768661102) {
                  int var17 = 1157217529 ^ var11;
                  return;
               }
               break label97;
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -169685416) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (399179355 ^ var11)) {
                  int var10000 = 1774182252 ^ var11;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 157411899 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (17246105 ^ var11)) {
                     var10000 = 414282399 ^ var11;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -322140446 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (2027766602 ^ var11)) {
                        var10000 = 432573369 ^ var11;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -768661102) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1110015502 ^ var11)) {
               int var15 = 1167880624 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1710467574 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (964872931 ^ var11)) {
                  var15 = 293812967 ^ var11;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 327938705) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != (688333172 ^ var11));

      int var14 = 1118045826 ^ var11;
      throw new IOException("double");
   }

   private void m2049() {
      int var100;
      label444: {
         label443: {
            label481: {
               label441: {
                  label482: {
                     label439: {
                        label438: {
                           label437: {
                              label436: {
                                 var100 = 991473335;
                                 label435:
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -658147911) {
                                    var100 = 1525304995;
                                    if (mc.thePlayer.onGround) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -682461926) {
                                          break label444;
                                       }

                                       var100 = 1575740894;
                                       byte var2 = 0;
                                       this.f2049 = var2;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -278974734) {
                                          break label436;
                                       }

                                       var100 = 2128170994;
                                    } else {
                                       var100 = m2086(var100, 607322449);
                                    }

                                    label432: {
                                       label431: {
                                          int var6 = mc.thePlayer.ticksExisted;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -154501229) {
                                             var100 = 273845679 ^ var100;
                                             this.m2050(var6);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 1952322283) {
                                                break label431;
                                             }

                                             var100 ^= 425944019;
                                             if (mc.currentScreen != null) {
                                                var100 = 1920601668 ^ var100;
                                                break label432;
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1085993869) {
                                                break label437;
                                             }

                                             var100 = 2028015360 ^ var100;
                                             if (this.f2050 == (252292750 ^ var100)) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 2018342000) {
                                                   break label444;
                                                }

                                                var100 = 177930564 ^ var100;
                                                break label432;
                                             }

                                             var100 = m2086(var100, 38957168);
                                             BlockPos var21 = new BlockPos;
                                             double var84 = mc.thePlayer.posX;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 1792997360) {
                                                break label437;
                                             }

                                             var100 = 1572439526 ^ var100;
                                             int var86 = MathHelper.floor_double(var84);
                                             double var88 = mc.thePlayer.posY;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -2028807998) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -2028807998) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != (705388656 ^ var100));

                                                int var131 = 2093291378 ^ var100;
                                                throw new IllegalAccessException("double");
                                             }

                                             var100 = 132383912 ^ var100;
                                             int var90 = MathHelper.floor_double(var88);
                                             byte var5 = (byte)(1460035505 ^ var100);
                                             int var91 = var90 - var5;
                                             double var94 = mc.thePlayer.posZ;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1204617854) {
                                                break label438;
                                             }

                                             var100 = 1748445043 ^ var100;
                                             int var96 = MathHelper.floor_double(var94);
                                             var21.<init>(var86, var91, var96);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -108280295) {
                                                var100 = 45245109 ^ var100;
                                                if (this.m2064(var21) == (1032002166 ^ var100)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -333917263) {
                                                      var100 = 1147648411 ^ var100;
                                                      byte var63 = (byte)(2045027309 ^ var100);
                                                      this.m2052((boolean)var63);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -819650709) {
                                                         int var128 = 1217684214 ^ var100;
                                                         return;
                                                      }
                                                      break label443;
                                                   }
                                                   break label436;
                                                }

                                                var100 = m2086(var100, 283060015);
                                                int var8 = this.m2060();
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 1793190601) {
                                                   break label437;
                                                }

                                                var100 = 429753889 ^ var100;
                                                byte var64 = (byte)(-885111673 ^ var100);
                                                if (var8 == var64) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -1509041215) {
                                                      var100 = 1191073615 ^ var100;
                                                      byte var65 = (byte)(1916791863 ^ var100);
                                                      this.m2052((boolean)var65);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -1845534277) {
                                                         int var125 = 1137154382 ^ var100;
                                                         return;
                                                      }

                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1845534277) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != (1529029524 ^ var100));

                                                      int var124 = 1150542502 ^ var100;
                                                      throw new IOException("double");
                                                   }
                                                   break label481;
                                                }

                                                label419:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var100)) {
                                                      case 104296441:
                                                         var100 ^= 1963438908;
                                                      case 301081746:
                                                         break label419;
                                                      case 1417265279:
                                                      default:
                                                         break label439;
                                                      case 1588643361:
                                                   }
                                                }

                                                this.f2041 = var8;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 238043682) {
                                                   break label438;
                                                }

                                                var100 = 141644769 ^ var100;
                                                C185.AimResult var9 = this.m2057();
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 1304091946) {
                                                   break label482;
                                                }

                                                var100 ^= 844842142;
                                                if (var9 != null) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -547292709) {
                                                      break label437;
                                                   }

                                                   var100 ^= 1142877877;
                                                   BlockPos var69 = var9.ray.getBlockPos();
                                                   this.f2044 = var69;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -6845327) {
                                                      break label441;
                                                   }

                                                   var100 = 66562042 ^ var100;
                                                   EnumFacing var72 = var9.ray.sideHit;
                                                   this.f2045 = var72;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -534072415) {
                                                      break label439;
                                                   }

                                                   var100 = 964137382 ^ var100;
                                                   float var74 = var9.yaw;
                                                   this.f2042 = var74;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 731266704) {
                                                      break label431;
                                                   }

                                                   var100 ^= 1268184665;
                                                   float var76 = var9.pitch;
                                                   this.f2043 = var76;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 1998687322) {
                                                      break label437;
                                                   }

                                                   var100 = 721658102 ^ var100;
                                                   byte var77 = (byte)(1709674876 ^ var100);
                                                   this.f2046 = (boolean)var77;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 792497131) {
                                                      break label436;
                                                   }

                                                   var100 ^= 1645233950;
                                                   byte var78 = (byte)(133682787 ^ var100);
                                                   this.f2047 = (boolean)var78;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 1069462296) {
                                                      break label436;
                                                   }

                                                   var100 = 2078796721 ^ var100;
                                                } else {
                                                   label409:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var100)) {
                                                         case 1640302:
                                                            var100 ^= 133964521;
                                                         case 162853026:
                                                            break label409;
                                                         case 728878878:
                                                         default:
                                                            break label441;
                                                         case 1227428909:
                                                      }
                                                   }
                                                }

                                                if (this.f2046 != (2081439186 ^ var100)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -528355693) {
                                                      break label443;
                                                   }

                                                   var100 ^= 1832931684;
                                                   if (this.f2038 == (290483382 ^ var100)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1971100240) {
                                                         break label437;
                                                      }

                                                      var100 = 1557205847 ^ var100;
                                                      this.m2051();
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 1812725514) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 1812725514) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != (488141031 ^ var100));

                                                         int var10000 = 1971547115 ^ var100;
                                                         throw new IOException("double");
                                                      }

                                                      var100 = 205042904 ^ var100;
                                                   } else {
                                                      var100 ^= 1357490063;
                                                   }
                                                } else {
                                                   label398:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var100)) {
                                                         case 6228950:
                                                            var100 ^= 1034548971;
                                                         case 792977988:
                                                            break label398;
                                                         case 1254565645:
                                                            break;
                                                         case 1390348288:
                                                         default:
                                                            break label482;
                                                      }
                                                   }
                                                }

                                                if (this.f2038 == (1102695225 ^ var100)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 231627210) {
                                                      break label431;
                                                   }

                                                   var100 = 1820244790 ^ var100;
                                                   if (this.f2047 == (768045071 ^ var100)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 1849393273) {
                                                         break label481;
                                                      }

                                                      var100 = 1250669257 ^ var100;
                                                      if (this.f2046 == (1733083846 ^ var100)) {
                                                         m2086(var100, 2053499690);
                                                         return;
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 979768883) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 979768883) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != (1228098893 ^ var100));

                                                         int var110 = 1304776629 ^ var100;
                                                         throw new IllegalAccessException("double");
                                                      }

                                                      var100 = 792350941 ^ var100;
                                                   } else {
                                                      var100 = m2086(var100, 1706156564);
                                                   }
                                                } else {
                                                   var100 = m2086(var100, 164583714);
                                                }

                                                int var53 = mc.gameSettings.keyBindAttack.getKeyCode();
                                                byte var79 = (byte)(1215730203 ^ var100);
                                                KeyBinding.setKeyBindState(var53, (boolean)var79);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1135907034) {
                                                   var100 = 1166852658 ^ var100;
                                                   int var57 = mc.gameSettings.keyBindUseItem.getKeyCode();
                                                   byte var80 = (byte)(234508329 ^ var100);
                                                   KeyBinding.setKeyBindState(var57, (boolean)var80);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1876066632) {
                                                      var100 ^= 789420603;
                                                      this.m2062();
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 398348433) {
                                                         int var117 = 1071571966 ^ var100;
                                                         return;
                                                      }
                                                   }
                                                   break label435;
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -108280295) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1526574126 ^ var100)) {
                                                int var111 = 1941209818 ^ var100;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1135907034
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (159830070 ^ var100)) {
                                                   var111 = 756694209 ^ var100;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -154501229
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (685354011 ^ var100)) {
                                                      var111 = 1393254497 ^ var100;
                                                      throw new IOException("double");
                                                   }
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 731266704) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1123466006 ^ var100)) {
                                             int var149 = 1230921014 ^ var100;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1952322283
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (705062051 ^ var100)) {
                                                var149 = 1233231235 ^ var100;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 231627210
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (783600670 ^ var100)) {
                                                   var149 = 698097190 ^ var100;
                                                   throw new IllegalAccessException("double");
                                                }
                                             }
                                          }
                                       }
                                    }

                                    byte var81 = (byte)(93499339 ^ var100);
                                    this.m2053((boolean)var81);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 747994704) {
                                       var100 = 155853676 ^ var100;
                                       byte var82 = (byte)(215518374 ^ var100);
                                       this.m2052((boolean)var82);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1724146992) {
                                          int var148 = 1625852714 ^ var100;
                                          return;
                                       }

                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 1724146992) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != (471507072 ^ var100));

                                       int var147 = 1716766278 ^ var100;
                                       throw new IllegalAccessException("double");
                                    }
                                    break label436;
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 398348433) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (898972719 ^ var100)) {
                                       int var114 = 121503248 ^ var100;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -658147911
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (401657734 ^ var100)) {
                                          var114 = 1873149260 ^ var100;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1876066632
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (2018757211 ^ var100)) {
                                             var114 = 2128743487 ^ var100;
                                             throw new IOException("double");
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1954150183) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1634735265 ^ var100)) {
                                    int var140 = 1468834518 ^ var100;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 747994704
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1744856488 ^ var100)) {
                                       var140 = 2110318917 ^ var100;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1069462296
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (804774592 ^ var100)) {
                                          var140 = 1681423083 ^ var100;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 792497131
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1543712547 ^ var100)) {
                                             var140 = 30871988 ^ var100;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -278974734
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (384079136 ^ var100)) {
                                                var140 = 840429237 ^ var100;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -333917263
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (932038546 ^ var100)) {
                                                   var140 = 266983133 ^ var100;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -1883001911
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (466228580 ^ var100)) {
                                                      var140 = 293735314 ^ var100;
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
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1971100240) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1889769672 ^ var100)) {
                                 int var134 = 1753525972 ^ var100;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1998687322
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (255385337 ^ var100)) {
                                    var134 = 1662203304 ^ var100;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1792997360
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1900352073 ^ var100)) {
                                       var134 = 11458643 ^ var100;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -547292709
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (291895676 ^ var100)) {
                                          var134 = 1468807357 ^ var100;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1793190601
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (485514489 ^ var100)) {
                                             var134 = 247810525 ^ var100;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -1085993869
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (674225256 ^ var100)) {
                                                var134 = 27703868 ^ var100;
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
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 238043682) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1323471768 ^ var100)) {
                              int var129 = 543904538 ^ var100;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -1204617854 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (54946438 ^ var100)) {
                                 var129 = 1457696200 ^ var100;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -534072415) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != (317815826 ^ var100));

                     int var118 = 472030964 ^ var100;
                     throw new IllegalAccessException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 1304091946) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1467696777 ^ var100)) {
                        int var120 = 329684530 ^ var100;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -381071520 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1957931692 ^ var100)) {
                           var120 = 1847933131 ^ var100;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -6845327) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != (2087225517 ^ var100));

               int var119 = 926428591 ^ var100;
               throw new IOException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1509041215) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1285468379 ^ var100)) {
                  int var122 = 1169488050 ^ var100;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1849393273 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1444378849 ^ var100)) {
                     var122 = 52161477 ^ var100;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -819650709) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (968109509 ^ var100)) {
               int var126 = 936403821 ^ var100;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -528355693 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (381926933 ^ var100)) {
                  var126 = 1095570956 ^ var100;
                  throw new IOException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 2018342000) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (744800625 ^ var100)) {
            int var132 = 1249394379 ^ var100;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -682461926 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1246337592 ^ var100)) {
               var132 = 104885883 ^ var100;
               throw new IOException("double");
            }
         }
      }
   }

   private void m2050(int var1) {
      int var104;
      label655: {
         label603: {
            label602: {
               label656: {
                  label657: {
                     label599: {
                        label598: {
                           label597: {
                              label596: {
                                 label595: {
                                    label658: {
                                       label593: {
                                          label592: {
                                             label621: {
                                                var104 = 1698732805;
                                                label519:
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == 704960555) {
                                                   var104 = 1468779007;
                                                   boolean var8 = this.f2050;
                                                   boolean var65 = this.f2052;
                                                   int var88 = this.f2051;
                                                   if (shouldRunFallPrediction(var8, var65, var88)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1134669830) {
                                                         break label603;
                                                      }

                                                      var104 = 1328372804;
                                                      C60 var67 = this.f2033;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 2037047842) {
                                                         break label598;
                                                      }

                                                      var104 = 441023902;
                                                      double var69 = var67.getValue();
                                                      if (this.m2055(var69)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -766776080) {
                                                            break label621;
                                                         }

                                                         var104 = 1349743885;
                                                         boolean var71 = true;
                                                         this.f2050 = var71;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -2086950806) {
                                                            break label656;
                                                         }

                                                         var104 = 1154863014;
                                                      } else {
                                                         var104 = m2086(var104, 1587327544);
                                                      }
                                                   } else {
                                                      label587:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var104)) {
                                                            case 161382613:
                                                               var104 = 1154863014;
                                                               break label587;
                                                            case 597422469:
                                                               break;
                                                            case 673608765:
                                                            default:
                                                               break label621;
                                                            case 808392672:
                                                               break label587;
                                                         }
                                                      }
                                                   }

                                                   if (this.f2050 == (1154863014 ^ var104)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 648969522) {
                                                         break label602;
                                                      }

                                                      var104 = 670767731 ^ var104;
                                                      if (this.f2052 == (1664013781 ^ var104)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 427208363) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 427208363) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != (656607925 ^ var104));

                                                            int var109 = 568943344 ^ var104;
                                                            throw new IllegalAccessException("double");
                                                         }

                                                         var104 = 1908360319 ^ var104;
                                                         int var72 = this.f2051;
                                                         byte var89 = (byte)(311529899 ^ var104);
                                                         int var73 = var72 + var89;
                                                         this.f2051 = var73;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1802728112) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1802728112) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != (1985859306 ^ var104));

                                                            int var10000 = 1941529179 ^ var104;
                                                            throw new IllegalAccessException("double");
                                                         }

                                                         var104 = 1246361080 ^ var104;
                                                      } else {
                                                         var104 = m2086(var104, 1006023047);
                                                      }
                                                   } else {
                                                      var104 = 470658036 ^ var104;
                                                   }

                                                   label579:
                                                   if (this.f2052 != (1490576466 ^ var104)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -960290158) {
                                                         break label598;
                                                      }

                                                      var104 = 1834734491 ^ var104;
                                                      int var75 = this.f2053;
                                                      int var21 = var1 - var75;
                                                      byte var76 = (byte)(897824707 ^ var104);
                                                      byte var64;
                                                      if (var21 < var76) {
                                                         var104 = 1100636509 ^ var104;
                                                         var64 = (byte)(1947850388 ^ var104);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1597066077) {
                                                            break label519;
                                                         }

                                                         var104 = 417096959 ^ var104;
                                                      } else {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1407336887) {
                                                            break label593;
                                                         }

                                                         var104 = 1658495671 ^ var104;
                                                         var64 = (byte)(1465455999 ^ var104);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1161253902) {
                                                            break label657;
                                                         }

                                                         label574:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var104)) {
                                                               case 154980093:
                                                                  var104 ^= 289448847;
                                                               case 1550004923:
                                                                  break label574;
                                                               case 1643013116:
                                                                  break;
                                                               case 2050674657:
                                                               default:
                                                                  break label599;
                                                            }
                                                         }

                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var104) != 131175531) {
                                                               throw null;
                                                            }

                                                            throw new IllegalAccessException();
                                                         } catch (IllegalAccessException var97) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var104)) {
                                                               case -598165048:
                                                                  var104 = 138886758 ^ var104;
                                                                  break;
                                                               case 818788234:
                                                                  var104 = m2086(var104, 1440063406);
                                                                  break;
                                                               default:
                                                                  throw new RuntimeException("Error in hash");
                                                            }
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1637790984) {
                                                            break label655;
                                                         }

                                                         label566:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var104)) {
                                                               case 106660836:
                                                                  var104 ^= 2131335988;
                                                                  break label566;
                                                               case 323613835:
                                                               default:
                                                                  break label596;
                                                               case 1248447517:
                                                                  break;
                                                               case 2102445358:
                                                                  break label566;
                                                            }
                                                         }
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 1714262875) {
                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 1965166691) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (816979013 ^ var104)) {
                                                               int var120 = 732564497 ^ var104;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == 1714262875
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (1763583075 ^ var104)) {
                                                                  var120 = 1634863181 ^ var104;
                                                                  throw new IOException("double");
                                                               }
                                                            }
                                                         }
                                                      }

                                                      var104 = 1246982142 ^ var104;
                                                      byte var6 = mc.gameSettings.keyBindJump.isKeyDown();
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 884403369) {
                                                         break label519;
                                                      }

                                                      byte var34;
                                                      label613: {
                                                         var104 = 431720384 ^ var104;
                                                         if (mc.thePlayer.onGround == (1059936853 ^ var104)) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -110439767) {
                                                               break label656;
                                                            }

                                                            var104 = 1755961141 ^ var104;
                                                            double var31 = mc.thePlayer.motionY;
                                                            double var153;
                                                            if (((var153 = var31 - 0.0) == 0.0 ? 0 : (var153 < 0.0 ? -1 : 1)) > (1468304736 ^ var104)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1138463998) {
                                                                  break label602;
                                                               }

                                                               var104 ^= 1666300241;
                                                               var34 = (byte)(886387760 ^ var104);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1498832503) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1498832503) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != (147121709 ^ var104));

                                                                  int var113 = 1727548593 ^ var104;
                                                                  throw new RuntimeException("double");
                                                               }

                                                               label547:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var104)) {
                                                                     case 106766795:
                                                                        var104 ^= 156649308;
                                                                     case 994681271:
                                                                        break label547;
                                                                     case 1957630752:
                                                                        break;
                                                                     case 1992815948:
                                                                     default:
                                                                        break label603;
                                                                  }
                                                               }

                                                               try {
                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var104) != 120492576) {
                                                                     throw null;
                                                                  }

                                                                  throw new RuntimeException();
                                                               } catch (RuntimeException var96) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var104)) {
                                                                     case -697669198:
                                                                        var104 = 933944597 ^ var104;
                                                                        break;
                                                                     case -333735063:
                                                                        var104 = 1357177678 ^ var104;
                                                                        break;
                                                                     default:
                                                                        throw new RuntimeException("Error in hash");
                                                                  }
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 1799127323) {
                                                                  break label655;
                                                               }

                                                               var104 = 725939942 ^ var104;
                                                               break label613;
                                                            }

                                                            var104 = m2086(var104, 522844527);
                                                         } else {
                                                            var104 = 2004889178 ^ var104;
                                                         }

                                                         var34 = (byte)(1219326991 ^ var104);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 1164681338) {
                                                            break label519;
                                                         }

                                                         var104 ^= 244191946;
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 823866922) {
                                                         break label599;
                                                      }

                                                      var104 ^= 1485227677;
                                                      if (var64 == (514170968 ^ var104)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -181599552) {
                                                            break label592;
                                                         }

                                                         var104 ^= 1526167690;
                                                         if (var6 == (1146280146 ^ var104)) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 580306578) {
                                                               break label597;
                                                            }

                                                            var104 = 124367551 ^ var104;
                                                            if (var34 == (1127967341 ^ var104)) {
                                                               var104 = 41972545 ^ var104;
                                                               break label579;
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 433804138) {
                                                               break label598;
                                                            }

                                                            var104 = 1332947881 ^ var104;
                                                         } else {
                                                            label525:
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var104)) {
                                                                  case 73449540:
                                                                     var104 ^= 1209702678;
                                                                     break label525;
                                                                  case 482033379:
                                                                  default:
                                                                     break label597;
                                                                  case 1121619812:
                                                                     break;
                                                                  case 1226362782:
                                                                     break label525;
                                                               }
                                                            }
                                                         }
                                                      } else {
                                                         label537:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var104)) {
                                                               case 73820723:
                                                               default:
                                                                  break label657;
                                                               case 190904335:
                                                                  var104 ^= 317579676;
                                                               case 491959891:
                                                                  break label537;
                                                               case 1511157847:
                                                            }
                                                         }
                                                      }

                                                      byte var77 = (byte)(206062020 ^ var104);
                                                      this.f2050 = (boolean)var77;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 1648496160) {
                                                         break label519;
                                                      }

                                                      var104 = 1408465610 ^ var104;
                                                      byte var78 = (byte)(1606105870 ^ var104);
                                                      this.f2052 = (boolean)var78;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -36054926) {
                                                         break label621;
                                                      }

                                                      var104 ^= 503325218;
                                                   } else {
                                                      var104 = m2086(var104, 425950590);
                                                   }

                                                   if (this.f2050 != (1102780716 ^ var104)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 232311138) {
                                                         break label621;
                                                      }

                                                      var104 = 175379 ^ var104;
                                                      if (mc.thePlayer.onGround != (1102689343 ^ var104)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 231580154) {
                                                            break label595;
                                                         }

                                                         var104 = 1006767543 ^ var104;
                                                         int var47 = mc.thePlayer.hurtTime;
                                                         int var81 = mc.thePlayer.maxHurtTime;
                                                         byte var92 = (byte)(2109454730 ^ var104);
                                                         int var82 = var81 - var92;
                                                         if (var47 < var82) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -304231357) {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -304231357) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != (1742848605 ^ var104));

                                                               int var135 = 1412170811 ^ var104;
                                                               throw new RuntimeException("double");
                                                            }

                                                            var104 = 1687939499 ^ var104;
                                                            if (this.f2052 == (421548067 ^ var104)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -922582760) {
                                                                  break label596;
                                                               }

                                                               var104 = 462316539 ^ var104;
                                                               byte var83 = (byte)(44970969 ^ var104);
                                                               this.f2052 = (boolean)var83;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 359767744) {
                                                                  break label595;
                                                               }

                                                               var104 = 35834106 ^ var104;
                                                               this.f2053 = var1;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 73914640) {
                                                                  break label658;
                                                               }

                                                               var104 = 1606826905 ^ var104;
                                                               if (this.m2056() == (1598734523 ^ var104)) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -95025702) {
                                                                     do {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -95025702) {
                                                                        }
                                                                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != (1356611137 ^ var104));

                                                                     int var132 = 1906293975 ^ var104;
                                                                     throw new IllegalAccessException("double");
                                                                  }

                                                                  var104 = 201752109 ^ var104;
                                                                  byte var85 = (byte)(1397538454 ^ var104);
                                                                  this.f2050 = (boolean)var85;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1704594254) {
                                                                     break label597;
                                                                  }

                                                                  var104 = 713337981 ^ var104;
                                                                  byte var86 = (byte)(2043155179 ^ var104);
                                                                  this.f2052 = (boolean)var86;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -834627749) {
                                                                     break label621;
                                                                  }

                                                                  var104 ^= 2026584130;
                                                               } else {
                                                                  var104 = m2086(var104, 1581902354);
                                                               }
                                                            } else {
                                                               var104 = m2086(var104, 404978314);
                                                            }
                                                         } else {
                                                            var104 = 2092471073 ^ var104;
                                                         }
                                                      } else {
                                                         var104 = 1085972118 ^ var104;
                                                      }
                                                   } else {
                                                      var104 = m2086(var104, 1085813637);
                                                   }

                                                   if (this.f2050 != (16984745 ^ var104)) {
                                                      m2086(var104, 1873242277);
                                                      return;
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == 135877960) {
                                                      var104 = 1799685124 ^ var104;
                                                      if (this.f2052 != (1782984365 ^ var104)) {
                                                         m2086(var104, 81947809);
                                                         return;
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == 1378973035) {
                                                         var104 = 137404291 ^ var104;
                                                         if (mc.thePlayer.onGround != (1651945774 ^ var104)) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == 330664307) {
                                                               var104 = 206327538 ^ var104;
                                                               byte var87 = (byte)(1849360348 ^ var104);
                                                               this.f2051 = var87;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 1909980899) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 1909980899) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != (158629937 ^ var104));

                                                                  int var152 = 996161267 ^ var104;
                                                                  throw new IllegalAccessException("double");
                                                               }

                                                               int var151 = 10403280 ^ var104;
                                                               return;
                                                            }
                                                            break label658;
                                                         }

                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var104)) {
                                                               case 247829823:
                                                                  int var147 = 215151394 ^ var104;
                                                                  return;
                                                               case 458917856:
                                                                  break;
                                                               case 903585489:
                                                                  return;
                                                               case 1774450325:
                                                               default:
                                                                  break label593;
                                                            }
                                                         }
                                                      }
                                                      break label592;
                                                   }
                                                   break label621;
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 1648496160) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (619193524 ^ var104)) {
                                                      int var122 = 386560381 ^ var104;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == 704960555
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (83406289 ^ var104)) {
                                                         var122 = 1052270274 ^ var104;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == 1164681338
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (259140887 ^ var104)) {
                                                            var122 = 1621393266 ^ var104;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == 884403369
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (1621307297 ^ var104)) {
                                                               var122 = 1143558611 ^ var104;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == -1597066077
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (51249059 ^ var104)) {
                                                                  var122 = 2101966233 ^ var104;
                                                                  throw new IOException("double");
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 232311138) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (1839920778 ^ var104)) {
                                                   int var138 = 1375554318 ^ var104;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == -36054926
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (920033758 ^ var104)) {
                                                      var138 = 907047050 ^ var104;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == -333735063
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (1600745565 ^ var104)) {
                                                         var138 = 980228985 ^ var104;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == 135877960
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (1177153513 ^ var104)) {
                                                            var138 = 1819794764 ^ var104;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == -766776080
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (1572828464 ^ var104)) {
                                                               var138 = 435521853 ^ var104;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == -834627749
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (495947066 ^ var104)) {
                                                                  var138 = 948890144 ^ var104;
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
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -181599552) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (757676349 ^ var104)) {
                                                int var144 = 1104063071 ^ var104;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == 1378973035
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (639952356 ^ var104)) {
                                                   var144 = 1835667840 ^ var104;
                                                   throw new IOException("double");
                                                }
                                             }
                                          }
                                       }

                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1407336887) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != (206246373 ^ var104));

                                       int var146 = 124515646 ^ var104;
                                       throw new IOException("double");
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 73914640) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (1460024814 ^ var104)) {
                                          int var148 = 460235563 ^ var104;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == 330664307
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (1703590512 ^ var104)) {
                                             var148 = 1400914715 ^ var104;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == 818788234
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (959342874 ^ var104)) {
                                                var148 = 615628411 ^ var104;
                                                throw new IOException("double");
                                             }
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 359767744) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (467229919 ^ var104)) {
                                       int var136 = 2146130634 ^ var104;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == 231580154
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (2002646109 ^ var104)) {
                                          var136 = 48220276 ^ var104;
                                          throw new IOException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -922582760) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (1634140596 ^ var104)) {
                                    int var133 = 1044251774 ^ var104;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == -697669198
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (2019730394 ^ var104)) {
                                       var133 = 374091055 ^ var104;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1704594254) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (877312803 ^ var104)) {
                                 int var130 = 1835510065 ^ var104;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == 580306578
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (679481537 ^ var104)) {
                                    var130 = 1661633663 ^ var104;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 2037047842) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (1337382001 ^ var104)) {
                              int var127 = 1444210181 ^ var104;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == 433804138 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (1150685067 ^ var104)) {
                                 var127 = 1334414583 ^ var104;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == -960290158
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (1251156138 ^ var104)) {
                                    var127 = 1474221502 ^ var104;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != 823866922) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != (535597493 ^ var104));

                     int var119 = 1811036072 ^ var104;
                     throw new RuntimeException("double");
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1161253902) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != (1269987309 ^ var104));

                  int var118 = 1594571545 ^ var104;
                  throw new IOException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -2086950806) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (1475023722 ^ var104)) {
                     int var116 = 1584469185 ^ var104;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == -110439767 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (2075299214 ^ var104)) {
                        var116 = 571832318 ^ var104;
                        throw new IOException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1138463998) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (2008723599 ^ var104)) {
                  int var114 = 116864904 ^ var104;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == 648969522 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (1336241402 ^ var104)) {
                     var114 = 1538927530 ^ var104;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1134669830) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != (906104683 ^ var104));

         int var110 = 1348237022 ^ var104;
         throw new IOException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) != -1637790984) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (547587880 ^ var104)) {
            int var111 = 1024232339 ^ var104;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == 1799127323 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var104) == (2006720546 ^ var104)) {
               var111 = 406140451 ^ var104;
               throw new RuntimeException("double");
            }
         }
      }
   }

   static boolean shouldRunFallPrediction(boolean var0, boolean var1, int var2) {
      int var11;
      label142: {
         label149: {
            var11 = 1983370745;
            label139:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1312903221) {
               var11 = 1957908611;
               if (!var0) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1516600293) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -1516600293) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1987908264);

                     throw new IllegalAccessException("double");
                  }

                  var11 = 1178873605;
                  if (!var1) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 841054250) {
                        break label142;
                     }

                     var11 = 761740367;
                     byte var4 = 3;
                     if (var2 % var4 == 0) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1798955641) {
                           break label142;
                        }

                        var11 = 743075149;
                        byte var8 = 1;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1649633897) {
                           label127:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
                                 case 97525647:
                                    var11 = 1015386484;
                                 case 1522926916:
                                    break label127;
                                 case 1926843931:
                                 default:
                                    break label149;
                                 case 1988135723:
                              }
                           }

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11) != 88274261) {
                                 throw null;
                              }

                              throw new IOException();
                           } catch (IOException var12) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var11)) {
                                 case -1196507688:
                                    var11 = 1280019635 ^ var11;
                                    break;
                                 case -466842719:
                                    var11 = m2086(var11, 1742457468);
                                    break;
                                 default:
                                    throw new IOException("Error in hash");
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -621619134) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -621619134) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != (630365134 ^ var11));

                                 int var17 = 2055031423 ^ var11;
                                 throw new IOException("double");
                              }

                              m2086(var11, 1010635652);
                              return (boolean)var8;
                           }
                        }
                        break label139;
                     }

                     var11 = 1888498954;
                  } else {
                     label120:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var11)) {
                           case 136600925:
                              var11 = 1888498954;
                              break label120;
                           case 217831391:
                              break;
                           case 361563413:
                              break label120;
                           case 1596820007:
                           default:
                              break label142;
                        }
                     }
                  }
               } else {
                  var11 = 1888498954;
               }

               byte var24 = (byte)(1888498954 ^ var11);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -2071877549) {
                  int var23 = 401833350 ^ var11;
                  return (boolean)var24;
               }
               break label149;
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1649633897) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (2046237274 ^ var11)) {
                  int var10000 = 139279495 ^ var11;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 991577187 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (940173606 ^ var11)) {
                     var10000 = 938869328 ^ var11;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1312903221 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (159899632 ^ var11)) {
                        var10000 = 1245104287 ^ var11;
                        throw new IOException();
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -466842719) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1998975922 ^ var11)) {
               int var21 = 1807652937 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -2071877549 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (891287227 ^ var11)) {
                  var21 = 1632373508 ^ var11;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1798955641) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1573749546 ^ var11)) {
            int var18 = 173503563 ^ var11;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1196507688 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1635524622 ^ var11)) {
               var18 = 1358798800 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 841054250 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (2112471008 ^ var11)) {
                  var18 = 1192880340 ^ var11;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   private void m2051() {
      int var14 = 873975996;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1598126623) {
         var14 = 352707263;
         if (this.f2038) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1473309192) {
               return;
            }
         } else {
            var14 = 1038956034;
            boolean var2 = true;
            this.f2038 = var2;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -278286319) {
               var14 = 1247797803;
               if (this.f2039) {
                  return;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1392447834) {
                  var14 = 1049672531;
                  int var11 = mc.thePlayer.inventory.currentItem;
                  this.f2040 = var11;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -192554343) {
                     return;
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1473309192) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (963685319 ^ var14)) {
               int var10000 = 1748472538 ^ var14;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -192554343 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (15040161 ^ var14)) {
                  var10000 = 2062764890 ^ var14;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 457787971 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (945721695 ^ var14)) {
                     var10000 = 1048734218 ^ var14;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1392447834 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (852608892 ^ var14)) {
                        var10000 = 1366548045 ^ var14;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -278286319 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1697452823 ^ var14)) {
                           var10000 = 2011853510 ^ var14;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1598126623) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 2048420411);

         throw new IllegalAccessException("double");
      }
   }

   private void m2052(boolean var1) {
      int var29;
      label186: {
         label185: {
            label210: {
               var29 = 849076587;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1797321895) {
                  var29 = 1455351498;
                  if (!this.f2038) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1242089902) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1242089902) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 174018058);

                        throw new RuntimeException("double");
                     }

                     var29 = 1475182494;
                     if (var1 == 0) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1083441934) {
                           return;
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1083441934) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 753320557);

                        throw new RuntimeException("double");
                     }

                     var29 = m2086(var29, 1080151338);
                  } else {
                     var29 = 395096756;
                  }

                  byte var3 = (byte)(395096756 ^ var29);
                  this.f2038 = (boolean)var3;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1134193248) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1134193248) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (1651999766 ^ var29));

                     int var43 = 1014392091 ^ var29;
                     throw new IllegalAccessException("double");
                  }

                  var29 = 105695240 ^ var29;
                  byte var18 = (byte)(-297827005 ^ var29);
                  this.f2041 = var18;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1912351264) {
                     break label210;
                  }

                  label181: {
                     var29 = 1776356880 ^ var29;
                     if (var1 == (2015458476 ^ var29)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1056201373) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1056201373) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (471127553 ^ var29));

                           int var10000 = 1445585012 ^ var29;
                           throw new IllegalAccessException("double");
                        }

                        var29 = 1049188651 ^ var29;
                        if (this.f2046 != (1185426823 ^ var29)) {
                           var29 = m2086(var29, 76778840);
                           break label181;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 893479994) {
                           break label186;
                        }

                        var29 = 450835311 ^ var29;
                     } else {
                        var29 = 609643076 ^ var29;
                     }

                     if (this.f2039 != (1551310568 ^ var29)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -474417342) {
                           break label185;
                        }

                        var29 = 1424297435 ^ var29;
                        C327.release(this);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1150327192) {
                           break label186;
                        }

                        var29 = 265384313 ^ var29;
                        byte var19 = (byte)(121856586 ^ var29);
                        this.f2039 = (boolean)var19;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 974852688) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 974852688) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (1304209167 ^ var29));

                           int var31 = 207694320 ^ var29;
                           throw new IOException("double");
                        }

                        var29 = 1165542037 ^ var29;
                     } else {
                        var29 = m2086(var29, 508345911);
                     }
                  }

                  if (var1 != (1111204063 ^ var29)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 299697914) {
                        break label185;
                     }

                     var29 = 472326186 ^ var29;
                     byte var20 = (byte)(-1578926326 ^ var29);
                     this.f2040 = var20;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -253491286) {
                        var29 = 997798757 ^ var29;
                        this.m2054();
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 724409475) {
                           int var36 = 1972001802 ^ var29;
                           return;
                        }
                        break label185;
                     }
                     break label210;
                  }

                  label174:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                        case 5490059:
                           int var35 = 1389645637 ^ var29;
                           return;
                        case 394875992:
                        default:
                           break label174;
                        case 644807468:
                           return;
                        case 1973714403:
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1797321895) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (1835720660 ^ var29));

               int var34 = 1772349803 ^ var29;
               throw new RuntimeException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -253491286) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1264831360 ^ var29)) {
                  int var41 = 617534208 ^ var29;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -1912351264 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1704714490 ^ var29)) {
                     var41 = 115275727 ^ var29;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 299697914) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (737804058 ^ var29)) {
               int var37 = 1929747858 ^ var29;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 724409475 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (497745743 ^ var29)) {
                  var37 = 2099691251 ^ var29;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -340082502 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (86577148 ^ var29)) {
                     var37 = 99695511 ^ var29;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -474417342 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1733432177 ^ var29)) {
                        var37 = 1750943256 ^ var29;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1150327192) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1416839661 ^ var29)) {
            int var32 = 463053883 ^ var29;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 893479994 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1281862513 ^ var29)) {
               var32 = 427872398 ^ var29;
               throw new IOException("double");
            }
         }
      }
   }

   private void m2053(boolean var1) {
      int var26 = 460062730;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -614465456) {
         label158: {
            label157: {
               var26 = 239325589;
               if (this.f2039) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1914604712) {
                     break label158;
                  }

                  var26 = 230344119;
                  C327.release(this);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1842752952) {
                     break label157;
                  }

                  var26 = 533512150;
                  boolean var3 = false;
                  this.f2039 = var3;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -26870096) {
                     break label157;
                  }

                  var26 = 1441151221;
               } else {
                  var26 = 1441151221;
               }

               this.f2044 = null;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -1355692118) {
                  label174: {
                     var26 = 1738726231 ^ var26;
                     this.f2045 = null;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -1842930415) {
                        var26 = 1770954479 ^ var26;
                        this.f2048 = null;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -564925846) {
                           break label174;
                        }

                        var26 = 1890284408 ^ var26;
                        byte var20 = (byte)(727780917 ^ var26);
                        this.f2049 = var20;
                        label130:
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1527280041) {
                           var26 ^= 1195738604;
                           if (var1 != (1814334425 ^ var26)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1629773515) {
                                 break label158;
                              }

                              var26 = 511350760 ^ var26;
                              if (this.f2046 != (1918770225 ^ var26)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1829707381) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1829707381) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != (986890731 ^ var26));

                                    int var37 = 1875310793 ^ var26;
                                    throw new IllegalAccessException("double");
                                 }

                                 var26 = 2058669096 ^ var26;
                                 byte var21 = (byte)(149606424 ^ var26);
                                 this.f2047 = (boolean)var21;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1196851400) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1196851400) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != (767225091 ^ var26));

                                    int var36 = 1026763288 ^ var26;
                                    throw new IOException("double");
                                 }

                                 var26 = 1405230357 ^ var26;
                              } else {
                                 var26 = m2086(var26, 695652669);
                              }
                           } else {
                              label142:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var26)) {
                                    case 25600720:
                                       var26 ^= 923551445;
                                    case 209798901:
                                       break label142;
                                    case 544703313:
                                    default:
                                       break label130;
                                    case 1550827422:
                                 }
                              }
                           }

                           byte var22 = (byte)(1529400588 ^ var26);
                           this.f2046 = (boolean)var22;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -649697182) {
                              break label158;
                           }

                           var26 = 1013058300 ^ var26;
                           byte var23 = (byte)(-1732954097 ^ var26);
                           this.f2040 = var23;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 978730883) {
                              int var38 = 308221918 ^ var26;
                              return;
                           }
                           break label174;
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1842930415) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1414687653 ^ var26)) {
                           int var34 = 101272994 ^ var26;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1527280041 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1188186349 ^ var26)) {
                              var34 = 2012724970 ^ var26;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 978730883) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1346995576 ^ var26)) {
                        int var42 = 2115547415 ^ var26;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -564925846 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1427389464 ^ var26)) {
                           var42 = 586402219 ^ var26;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -1464958605 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1689045941 ^ var26)) {
                              var42 = 419729267 ^ var26;
                              throw new IOException();
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -1355692118) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (877733124 ^ var26)) {
                  int var10000 = 1469665936 ^ var26;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1842752952 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1539710642 ^ var26)) {
                     var10000 = 2081064849 ^ var26;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -26870096 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (1024261399 ^ var26)) {
                        var10000 = 811462836 ^ var26;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1914604712) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (698210278 ^ var26)) {
               int var39 = 2044243963 ^ var26;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == 1629773515 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (327399489 ^ var26)) {
                  var39 = 913304980 ^ var26;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == -649697182 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) == (432285135 ^ var26)) {
                     var39 = 1557264756 ^ var26;
                     throw new IOException("double");
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != -614465456) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var26) != 1327076594);

         throw new IOException("double");
      }
   }

   private void m2054() {
      int var17 = 745444603;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1668589529) {
         var17 = 1206322970;
         if (mc.currentScreen == null) {
            var17 = 1150167270;
            int var7 = mc.gameSettings.keyBindAttack.getKeyCode();
            boolean var12 = Mouse.isButtonDown(0);
            KeyBinding.setKeyBindState(var7, var12);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 611403570) {
               var17 = 1935517575;
               int var11 = mc.gameSettings.keyBindUseItem.getKeyCode();
               boolean var14 = Mouse.isButtonDown(1);
               KeyBinding.setKeyBindState(var11, var14);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1695728581) {
                  return;
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 611403570) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (456072489 ^ var17)) {
                  int var20 = 1494891755 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1695728581 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1860894698 ^ var17)) {
                     var20 = 1662825556 ^ var17;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1371860121 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (2099863260 ^ var17)) {
                        var20 = 120950181 ^ var17;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1060649170) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1668589529) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1741978209 ^ var17)) {
            int var10000 = 457301814 ^ var17;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1060649170 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1410116678 ^ var17)) {
               var10000 = 1367238214 ^ var17;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   private boolean m2055(double var1) {
      int var33 = 98307933;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 786463464) {
         label145: {
            label144: {
               var33 = 491501375;
               double var6 = mc.thePlayer.posY;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -362956296) {
                  var33 = 604194797;
                  C185.PredictionState var8 = C185.PredictionState.fromPlayer();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 538591081) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1630518008) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 106969998
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 538591081
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1736411584
                     );

                     throw new RuntimeException("double");
                  }

                  var33 = 453640603;
                  int var9 = 0;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -665842472) {
                     break label144;
                  }

                  var33 = 860037590;

                  while (true) {
                     byte var4 = (byte)(860037610 ^ var33);
                     if (var9 >= var4) {
                        var33 = m2086(var33, 346589629);
                        return (boolean)((byte)(669755499 ^ var33));
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1709633871) {
                        break label145;
                     }

                     var33 ^= 712046137;
                     byte var27 = (byte)(422828015 ^ var33);
                     var8.tick((boolean)var27);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -912343176) {
                        break label145;
                     }

                     var33 ^= 897852356;
                     if (C185.PredictionState.access$000(var8) != (750253099 ^ var33)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1707057497) {
                           var33 = 1989863919 ^ var33;
                           return (boolean)((byte)(1512906180 ^ var33));
                        }
                        break label145;
                     }

                     var33 = 1175990332 ^ var33;
                     double var28 = C185.PredictionState.access$100(var8);
                     double var23 = var6 - var28;
                     double var52;
                     if (((var52 = var23 - var1) == 0.0 ? 0 : (var52 < 0.0 ? -1 : 1)) > (1789903895 ^ var33)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1434329275) {
                           var33 = 1671368068 ^ var33;
                           return (boolean)((byte)(154192274 ^ var33));
                        }
                        break;
                     }

                     var33 = 12812715 ^ var33;
                     var9 += 1785480637 ^ var33;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1398943203) {
                        break label144;
                     }

                     var33 = 1239704951 ^ var33;

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var33) != 81239041) {
                           throw null;
                        }

                        throw new RuntimeException();
                     } catch (RuntimeException var34) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var33)) {
                           case 474023513:
                              var33 = 1670642270 ^ var33;
                              break;
                           case 1630518008:
                              var33 = m2086(var33, 1279143370);
                              break;
                           default:
                              throw new RuntimeException("Error in hash");
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 14603434) {
                           break label145;
                        }

                        var33 ^= 1935211331;
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1434329275) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (496325634 ^ var33)) {
                     int var10000 = 728147605 ^ var33;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1233538200 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (196027229 ^ var33)) {
                        var10000 = 1488645881 ^ var33;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1063076697 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (283069049 ^ var33)) {
                           var10000 = 755165378 ^ var33;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -362956296 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (293495762 ^ var33)) {
                              var10000 = 2007570774 ^ var33;
                              throw new IOException();
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -665842472) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1244287287 ^ var33)) {
                  int var50 = 1592747847 ^ var33;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1398943203 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (157091937 ^ var33)) {
                     var50 = 1930577515 ^ var33;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -912343176) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1099302885 ^ var33)) {
               int var46 = 1614387278 ^ var33;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -1709633871 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1644852925 ^ var33)) {
                  var46 = 74046381 ^ var33;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1707057497 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1747788419 ^ var33)) {
                     var46 = 605974623 ^ var33;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 14603434 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (851742313 ^ var33)) {
                        var46 = 1220118363 ^ var33;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 786463464) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 648230087);

         throw new RuntimeException("double");
      }
   }

   private boolean m2056() {
      int var24;
      label179: {
         label178: {
            label177: {
               var24 = 1022247084;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -411957919) {
                  var24 = 184203665;
                  C185.PredictionState var5 = C185.PredictionState.fromPlayer();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1473629320) {
                     break label177;
                  }

                  var24 = 1960454758;
                  int var6 = 0;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1496231117) {
                     var24 = 271391009;

                     label172:
                     while (true) {
                        byte var2 = (byte)(271391019 ^ var24);
                        if (var6 >= var2) {
                           var24 = m2086(var24, 155975189);
                           return (boolean)((byte)(426174260 ^ var24));
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -2123839224) {
                           break label178;
                        }

                        var24 ^= 798081241;
                        byte var18 = (byte)(1069341177 ^ var24);
                        var5.tick((boolean)var18);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -35205183) {
                           break label179;
                        }

                        var24 = 417589468 ^ var24;
                        if (C185.PredictionState.access$000(var5) != (660549924 ^ var24)) {
                           var24 = m2086(var24, 1762834540);
                        } else {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 989432097) {
                              break label177;
                           }

                           var24 = 1724054034 ^ var24;
                           double var14 = C185.PredictionState.access$200(var5);
                           double var40;
                           if (((var40 = var14 - 0.0) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1)) < (1100860214 ^ var24)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 216947122) {
                                 var24 = 1986478886 ^ var24;
                                 return (boolean)((byte)(939165713 ^ var24));
                              }

                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 216947122) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != (769685665 ^ var24));

                              int var32 = 86849636 ^ var24;
                              throw new IOException("double");
                           }

                           label151:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var24)) {
                                 case 253884453:
                                    var24 ^= 265306750;
                                    break label151;
                                 case 441050241:
                                 default:
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -753309934) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != (630583070 ^ var24));

                                    int var31 = 686257514 ^ var24;
                                    throw new IOException("double");
                                 case 959882759:
                                    break;
                                 case 1515626417:
                                    break label151;
                              }
                           }
                        }

                        var6 += 1313704265 ^ var24;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1919699522) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1919699522) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != (934126918 ^ var24));

                           int var33 = 963720612 ^ var24;
                           throw new IOException("double");
                        }

                        var24 = m2086(var24, 338601386);

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var24) != 253787286) {
                              throw null;
                           }

                           throw new IOException();
                        } catch (IOException var22) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var24)) {
                              case -753309934:
                                 var24 = 1106850325 ^ var24;
                                 break;
                              case 376883386:
                                 var24 = 1498728416 ^ var24;
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -590284872) {
                              break label178;
                           }

                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var24)) {
                                 case 91914340:
                                    var24 ^= 196544470;
                                 case 794409024:
                                    continue label172;
                                 case 1719758207:
                                 default:
                                    break label179;
                                 case 2013031206:
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -1076608895) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (60645353 ^ var24)) {
                     int var10000 = 305226111 ^ var24;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -1496231117 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (100933693 ^ var24)) {
                        var10000 = 1141023237 ^ var24;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -411957919 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1895364997 ^ var24)) {
                           var10000 = 569994304 ^ var24;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 1473629320) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (879472749 ^ var24)) {
                  int var38 = 1149673836 ^ var24;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == 989432097 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (100107768 ^ var24)) {
                     var38 = 44918412 ^ var24;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != 376883386) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (1167155893 ^ var24)) {
               int var35 = 705749454 ^ var24;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -2123839224 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (444094640 ^ var24)) {
                  var35 = 1652858960 ^ var24;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == -590284872 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) == (576783237 ^ var24)) {
                     var35 = 1362343190 ^ var24;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != -35205183) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var24) != (1964593907 ^ var24));

      int var34 = 189161516 ^ var24;
      throw new RuntimeException("double");
   }

   private C185.AimResult m2057() {
      int var204;
      label1118: {
         label1117: {
            label1116: {
               label1115: {
                  label1114: {
                     label1113: {
                        label1213: {
                           label1111: {
                              label1110: {
                                 label1109: {
                                    label1108: {
                                       label1107: {
                                          label1106: {
                                             label1232: {
                                                label1103: {
                                                   label1102: {
                                                      label1101: {
                                                         label1100: {
                                                            label1215: {
                                                               label1098: {
                                                                  label1097: {
                                                                     var204 = 789637588;
                                                                     label1096:
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == 2022133409) {
                                                                        var204 = 650361441;
                                                                        double var156 = mc.thePlayer.posX;
                                                                        double var179 = mc.thePlayer.posY;
                                                                        double var192 = mc.thePlayer.posZ;
                                                                        Vec3 var1 = new Vec3(var156, var179, var192);
                                                                        Vec3 var7 = var1;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 907924233) {
                                                                           break label1097;
                                                                        }

                                                                        var204 = 837574069;
                                                                        EntityPlayerSP var31 = mc.thePlayer;
                                                                        Vec3 var8 = var31.getPositionEyes(1.0F);
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1889342039) {
                                                                           break label1098;
                                                                        }

                                                                        var204 = 860297138;
                                                                        Vec3 var9 = var1;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1707557487) {
                                                                           break label1215;
                                                                        }

                                                                        var204 = 375959072;
                                                                        if (this.f2032.isEnabled()) {
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1287294720) {
                                                                              do {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1287294720) {
                                                                                 }
                                                                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 1736712545);

                                                                              throw new IOException("double");
                                                                           }

                                                                           var204 = 718040697;
                                                                           C185.PredictionState var10 = C185.PredictionState.fromPlayer();
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 1449358281) {
                                                                              break label1215;
                                                                           }

                                                                           var204 = 1009571514;
                                                                           int var11 = 0;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -513362479) {
                                                                              break label1111;
                                                                           }

                                                                           var204 = 305679276;

                                                                           label1083:
                                                                           while (true) {
                                                                              byte var131 = (byte)(305679288 ^ var204);
                                                                              if (var11 >= var131) {
                                                                                 while (true) {
                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var204)) {
                                                                                       case 55378085:
                                                                                          var204 ^= 86967257;
                                                                                          break label1083;
                                                                                       case 991335825:
                                                                                       default:
                                                                                          break label1118;
                                                                                       case 1142455568:
                                                                                          break;
                                                                                       case 1484789650:
                                                                                          break label1083;
                                                                                    }
                                                                                 }
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1849533088) {
                                                                                 do {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1849533088) {
                                                                                    }
                                                                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != (1150508128 ^ var204));

                                                                                 int var238 = 172655943 ^ var204;
                                                                                 throw new RuntimeException("double");
                                                                              }

                                                                              var204 = 2044640470 ^ var204;
                                                                              byte var132 = (byte)(1810298746 ^ var204);
                                                                              var10.tick((boolean)var132);
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 1597488083) {
                                                                                 break label1102;
                                                                              }

                                                                              var204 = 636622815 ^ var204;
                                                                              double var42 = C185.PredictionState.access$100(var10);
                                                                              double var159 = var7.yCoord;
                                                                              double var161 = var159 - 2.0;
                                                                              double var319;
                                                                              if (((var319 = var42 - var161) == 0.0 ? 0 : (var319 < 0.0 ? -1 : 1))
                                                                                 < (1309991077 ^ var204)) {
                                                                                 while (true) {
                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var204)) {
                                                                                       case 122174763:
                                                                                          var204 ^= 1493412048;
                                                                                          break label1083;
                                                                                       case 459117543:
                                                                                          break;
                                                                                       case 945591351:
                                                                                       default:
                                                                                          break label1096;
                                                                                       case 1535916920:
                                                                                          break label1083;
                                                                                    }
                                                                                 }
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 1889994026) {
                                                                                 break label1114;
                                                                              }

                                                                              var204 ^= 1669663979;
                                                                              if (C185.PredictionState.access$000(var10) != (764537934 ^ var204)) {
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 1821336177) {
                                                                                    break label1117;
                                                                                 }

                                                                                 var204 = 1914787869 ^ var204;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -41573734) {
                                                                                    do {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -41573734) {
                                                                                       }
                                                                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != (1251071246 ^ var204));

                                                                                    int var237 = 1329585528 ^ var204;
                                                                                    throw new IllegalAccessException("double");
                                                                                 }

                                                                                 var204 = m2086(var204, 45664039);

                                                                                 try {
                                                                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var204) != 71303864) {
                                                                                       throw null;
                                                                                    }

                                                                                    throw new RuntimeException();
                                                                                 } catch (RuntimeException var208) {
                                                                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var204)) {
                                                                                       case -398222430:
                                                                                          var204 = m2086(var204, 780090758);
                                                                                          break;
                                                                                       case 172504944:
                                                                                          var204 = m2086(var204, 1916684316);
                                                                                          break;
                                                                                       default:
                                                                                          throw new RuntimeException("Error in hash");
                                                                                    }
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1682278509) {
                                                                                    break label1107;
                                                                                 }

                                                                                 while (true) {
                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var204)) {
                                                                                       case 263674755:
                                                                                          var204 ^= 1684014727;
                                                                                          break label1083;
                                                                                       case 935178141:
                                                                                       default:
                                                                                          break label1116;
                                                                                       case 1108778326:
                                                                                          break label1083;
                                                                                       case 1544306915:
                                                                                    }
                                                                                 }
                                                                              }

                                                                              var204 = m2086(var204, 1370237669);
                                                                              var11 += 2084423338 ^ var204;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -504482469) {
                                                                                 break label1102;
                                                                              }

                                                                              label797:
                                                                              while (true) {
                                                                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var204)) {
                                                                                    case 12045526:
                                                                                       var204 ^= 389446391;
                                                                                    case 1922864561:
                                                                                       try {
                                                                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var204) != 258398201) {
                                                                                             throw null;
                                                                                          }

                                                                                          throw new IOException();
                                                                                       } catch (IOException var209) {
                                                                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var204)) {
                                                                                             case -1016540709:
                                                                                                var204 = 1696849580 ^ var204;
                                                                                                break label797;
                                                                                             case 1482547939:
                                                                                                var204 = 1984264395 ^ var204;
                                                                                                break label797;
                                                                                             default:
                                                                                                throw new IOException("Error in hash");
                                                                                          }
                                                                                       }
                                                                                    case 1303134112:
                                                                                    default:
                                                                                       do {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -398267760) {
                                                                                          }
                                                                                       } while (
                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != (690482902 ^ var204)
                                                                                       );

                                                                                       int var10000 = 2093564374 ^ var204;
                                                                                       throw new IOException("double");
                                                                                    case 1589293630:
                                                                                 }
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -361356104) {
                                                                                 break label1118;
                                                                              }

                                                                              var204 ^= 259428155;
                                                                           }

                                                                           var9 = var10.getPos();
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1195752536) {
                                                                              break label1213;
                                                                           }

                                                                           var204 = 1800187805 ^ var204;
                                                                        } else {
                                                                           label1092:
                                                                           while (true) {
                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var204)) {
                                                                                 case 191547190:
                                                                                    var204 = 2086397928;
                                                                                 case 759017520:
                                                                                    break label1092;
                                                                                 case 1050685200:
                                                                                    break;
                                                                                 case 1305182253:
                                                                                 default:
                                                                                    break label1100;
                                                                              }
                                                                           }
                                                                        }

                                                                        int var195 = MathHelper.floor_double(var7.xCoord);
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -488685757) {
                                                                           break label1101;
                                                                        }

                                                                        var204 = 2056745509 ^ var204;
                                                                        int var196 = MathHelper.floor_double(var7.zCoord);
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 912567912) {
                                                                           break label1102;
                                                                        }

                                                                        var204 = 213326169 ^ var204;
                                                                        int var12 = MathHelper.floor_double(var7.yCoord);
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 1406952608) {
                                                                           do {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 1406952608) {
                                                                              }
                                                                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != (1782802173 ^ var204));

                                                                           int var296 = 677234795 ^ var204;
                                                                           throw new IOException("double");
                                                                        }

                                                                        var204 = 1086653826 ^ var204;
                                                                        byte var133 = (byte)(1254000915 ^ var204);
                                                                        int var13 = var195 - var133;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 1442072754) {
                                                                           do {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 1442072754) {
                                                                              }
                                                                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != (1802531978 ^ var204));

                                                                           int var295 = 1855250195 ^ var204;
                                                                           throw new IOException("double");
                                                                        }

                                                                        var204 = 813812923 ^ var204;
                                                                        byte var134 = (byte)(2050966953 ^ var204);
                                                                        int var14 = var195 + var134;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -772133525) {
                                                                           break label1101;
                                                                        }

                                                                        var204 = 567361710 ^ var204;
                                                                        byte var135 = (byte)(1542325510 ^ var204);
                                                                        int var15 = var196 - var135;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -546297830) {
                                                                           break label1103;
                                                                        }

                                                                        var204 ^= 860277415;
                                                                        byte var136 = (byte)(1755893664 ^ var204);
                                                                        int var16 = var196 + var136;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 1162247459) {
                                                                           break label1103;
                                                                        }

                                                                        var204 = 1955033205 ^ var204;
                                                                        byte var137 = (byte)(472891344 ^ var204);
                                                                        int var17 = var12 - var137;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -511836536) {
                                                                           do {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -511836536) {
                                                                              }
                                                                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != (1634151010 ^ var204));

                                                                           int var292 = 847985316 ^ var204;
                                                                           throw new IllegalAccessException("double");
                                                                        }

                                                                        var204 = 1823962784 ^ var204;
                                                                        byte var138 = (byte)(1889061237 ^ var204);
                                                                        int var18 = var12 - var138;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -2067379317) {
                                                                           break label1097;
                                                                        }

                                                                        var204 = 479176594 ^ var204;
                                                                        ArrayList var73 = new ArrayList();
                                                                        ArrayList var19 = var73;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == 1622898459) {
                                                                           var204 ^= 571362111;
                                                                           int var20 = var17;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == 1892232930) {
                                                                              for (var204 ^= 1436227313; var20 >= var18; var204 ^= 142088015) {
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -602826392) {
                                                                                    break label1215;
                                                                                 }

                                                                                 var204 ^= 496585391;
                                                                                 int var21 = var13;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 819710992) {
                                                                                    break label1215;
                                                                                 }

                                                                                 var204 ^= 2084173916;

                                                                                 label1040:
                                                                                 while (var21 <= var14) {
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -787214605) {
                                                                                       break label1215;
                                                                                    }

                                                                                    var204 = 567433938 ^ var204;
                                                                                    int var22 = var15;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -544810910) {
                                                                                       do {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -544810910) {
                                                                                          }
                                                                                       } while (
                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != (957292949 ^ var204)
                                                                                       );

                                                                                       int var260 = 926221373 ^ var204;
                                                                                       throw new IOException("double");
                                                                                    }

                                                                                    for (var204 = 1123202696 ^ var204;
                                                                                       var22 <= var16;
                                                                                       var204 = m2086(var204, 1122574305)
                                                                                    ) {
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -938251232) {
                                                                                          break label1215;
                                                                                       }

                                                                                       var204 = 1021577341 ^ var204;
                                                                                       BlockPos var80 = new BlockPos(var21, var20, var22);
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 791883721) {
                                                                                          while (true) {
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 791883721) {
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204)
                                                                                                == (1385075380 ^ var204)) {
                                                                                                int var253 = 385773867 ^ var204;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == 2006389258
                                                                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204)
                                                                                                      == (1856837745 ^ var204)) {
                                                                                                   var253 = 872610476 ^ var204;
                                                                                                   throw new RuntimeException("double");
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                       }

                                                                                       var204 = 650795959 ^ var204;
                                                                                       if (this.m2064(var80) != (53231182 ^ var204)) {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 425849456) {
                                                                                             break label1116;
                                                                                          }

                                                                                          var204 ^= 1140349426;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 111361506) {
                                                                                             do {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 111361506) {
                                                                                                }
                                                                                             } while (
                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(var204)
                                                                                                   != (2121002804 ^ var204)
                                                                                             );

                                                                                             int var244 = 152114687 ^ var204;
                                                                                             throw new IllegalAccessException("double");
                                                                                          }

                                                                                          label848:
                                                                                          while (true) {
                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var204)) {
                                                                                                case 228313128:
                                                                                                   var204 ^= 785479998;
                                                                                                case 729825748:
                                                                                                   try {
                                                                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var204) != 86607134
                                                                                                         )
                                                                                                       {
                                                                                                         throw null;
                                                                                                      }

                                                                                                      throw new IllegalAccessException();
                                                                                                   } catch (IllegalAccessException var207) {
                                                                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var204)) {
                                                                                                         case -1706918112:
                                                                                                            var204 ^= 132020187;
                                                                                                            break;
                                                                                                         case 1881732115:
                                                                                                            var204 ^= 2056464061;
                                                                                                            break;
                                                                                                         default:
                                                                                                            throw new IOException("Error in hash");
                                                                                                      }
                                                                                                   }

                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1531854344
                                                                                                      )
                                                                                                    {
                                                                                                      break label1117;
                                                                                                   }

                                                                                                   var204 = m2086(var204, 634129521);
                                                                                                   break label848;
                                                                                                case 239917102:
                                                                                                   break;
                                                                                                case 1486587424:
                                                                                                default:
                                                                                                   break label1117;
                                                                                             }
                                                                                          }
                                                                                       } else {
                                                                                          label1031:
                                                                                          while (true) {
                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var204)) {
                                                                                                case 49903941:
                                                                                                   var204 ^= 1498512068;
                                                                                                case 730248347:
                                                                                                   break label1031;
                                                                                                case 1037298518:
                                                                                                default:
                                                                                                   break label1110;
                                                                                                case 1883991628:
                                                                                             }
                                                                                          }

                                                                                          double var24 = C46.dist2PointAABB(var7, var80);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -739629998) {
                                                                                             break label1106;
                                                                                          }

                                                                                          var204 = 1049970675 ^ var204;
                                                                                          double var26 = C46.dist2PointAABB(var9, var80);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 658512843) {
                                                                                             do {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 658512843) {
                                                                                                }
                                                                                             } while (
                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(var204)
                                                                                                   != (493319980 ^ var204)
                                                                                             );

                                                                                             int var252 = 28940355 ^ var204;
                                                                                             throw new RuntimeException("double");
                                                                                          }

                                                                                          var204 = 206226332 ^ var204;
                                                                                          double var92;
                                                                                          if (this.f2032.isEnabled() != (1755496677 ^ var204)) {
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 1159071531) {
                                                                                                break label1215;
                                                                                             }

                                                                                             var204 = 1422754112 ^ var204;
                                                                                             double var104 = var24 * 0.3;
                                                                                             double var170 = var26 * 0.7;
                                                                                             var92 = var104 + var170;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -478540503) {
                                                                                                break label1100;
                                                                                             }

                                                                                             var204 = 1085340342 ^ var204;

                                                                                             try {
                                                                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var204) != 32573099) {
                                                                                                   throw null;
                                                                                                }

                                                                                                throw new IllegalAccessException();
                                                                                             } catch (IllegalAccessException var206) {
                                                                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var204)) {
                                                                                                   case -419571557:
                                                                                                      var204 = 411788741 ^ var204;
                                                                                                      break;
                                                                                                   case -340158663:
                                                                                                      var204 = 1495526449 ^ var204;
                                                                                                      break;
                                                                                                   default:
                                                                                                      throw new RuntimeException("Error in hash");
                                                                                                }
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 581367475) {
                                                                                                break label1102;
                                                                                             }

                                                                                             var204 = m2086(var204, 1299347855);
                                                                                          } else {
                                                                                             var204 = m2086(var204, 2067407266);
                                                                                             var92 = var24;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1664677320) {
                                                                                                break label1115;
                                                                                             }

                                                                                             var204 = 985548318 ^ var204;
                                                                                          }

                                                                                          double var28 = var92;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 1228225225) {
                                                                                             do {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 1228225225) {
                                                                                                }
                                                                                             } while (
                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(var204)
                                                                                                   != (104503483 ^ var204)
                                                                                             );

                                                                                             int var251 = 657071359 ^ var204;
                                                                                             throw new IllegalAccessException("double");
                                                                                          }

                                                                                          var204 = 1763305954 ^ var204;
                                                                                          BlockPos var146 = this.f2048;
                                                                                          if (var80.equals(var146) != (1077890747 ^ var204)) {
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 33191386) {
                                                                                                break label1097;
                                                                                             }

                                                                                             var204 = 180213924 ^ var204;
                                                                                             var28 = var92 * 0.95;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 1410642170) {
                                                                                                while (true) {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 340750553
                                                                                                   ) {
                                                                                                   }

                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204)
                                                                                                      == (1576648694 ^ var204)) {
                                                                                                      int var249 = 821740412 ^ var204;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204)
                                                                                                            == 1410642170
                                                                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204)
                                                                                                            == (1390330328 ^ var204)) {
                                                                                                         var249 = 586532900 ^ var204;
                                                                                                         throw new IllegalAccessException("double");
                                                                                                      }
                                                                                                   }
                                                                                                }
                                                                                             }

                                                                                             var204 = 469533953 ^ var204;
                                                                                          } else {
                                                                                             label1021:
                                                                                             while (true) {
                                                                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var204)) {
                                                                                                   case 209381557:
                                                                                                      var204 ^= 289496485;
                                                                                                      break label1021;
                                                                                                   case 303354108:
                                                                                                   default:
                                                                                                      break label1101;
                                                                                                   case 514052029:
                                                                                                      break label1021;
                                                                                                   case 1113175832:
                                                                                                }
                                                                                             }
                                                                                          }

                                                                                          C185.BlockCandidate var147 = new C185.BlockCandidate(var28, var80);
                                                                                          var19.add(var147);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1947166478) {
                                                                                             break label1113;
                                                                                          }

                                                                                          var204 ^= 1612982096;
                                                                                       }

                                                                                       var22 += 827995215 ^ var204;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1965972879) {
                                                                                          break label1113;
                                                                                       }

                                                                                       var204 = 1918421698 ^ var204;

                                                                                       try {
                                                                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var204) != 30772781) {
                                                                                             throw null;
                                                                                          }

                                                                                          throw new IOException();
                                                                                       } catch (IOException var213) {
                                                                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var204)) {
                                                                                             case -398267760:
                                                                                                var204 = 1189293879 ^ var204;
                                                                                                break;
                                                                                             case 404223074:
                                                                                                var204 = m2086(var204, 417959145);
                                                                                                break;
                                                                                             default:
                                                                                                throw new RuntimeException("Error in hash");
                                                                                          }

                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -547646678) {
                                                                                             break label1117;
                                                                                          }
                                                                                       }
                                                                                    }

                                                                                    var204 ^= 1467522820;
                                                                                    var21 += 1316680321 ^ var204;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 1943507970) {
                                                                                       break label1114;
                                                                                    }

                                                                                    label833:
                                                                                    while (true) {
                                                                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var204)) {
                                                                                          case 135166882:
                                                                                             var204 ^= 469023573;
                                                                                          case 603151254:
                                                                                             break label833;
                                                                                          case 1022464827:
                                                                                             break;
                                                                                          case 1177255906:
                                                                                          default:
                                                                                             break label1115;
                                                                                       }
                                                                                    }

                                                                                    try {
                                                                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var204) != 96729730) {
                                                                                          throw null;
                                                                                       }

                                                                                       throw new IllegalAccessException();
                                                                                    } catch (IllegalAccessException var212) {
                                                                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var204)) {
                                                                                          case -1401794902:
                                                                                             var204 ^= 34305158;
                                                                                             break;
                                                                                          case 1070397378:
                                                                                             var204 = m2086(var204, 276603819);
                                                                                             break;
                                                                                          default:
                                                                                             throw new IllegalAccessException("Error in hash");
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1138103654) {
                                                                                          break label1107;
                                                                                       }

                                                                                       while (true) {
                                                                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var204)) {
                                                                                             case 160592213:
                                                                                                var204 ^= 765967501;
                                                                                             case 340412883:
                                                                                                continue label1040;
                                                                                             case 794621798:
                                                                                                break;
                                                                                             case 1588869822:
                                                                                             default:
                                                                                                break label1106;
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }

                                                                                 var204 = m2086(var204, 1296362193);
                                                                                 var20 += -929458960 ^ var204;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1154262919) {
                                                                                    break label1232;
                                                                                 }

                                                                                 var204 = m2086(var204, 2006845056);

                                                                                 try {
                                                                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var204) != 232854717) {
                                                                                       throw null;
                                                                                    }

                                                                                    throw new RuntimeException();
                                                                                 } catch (RuntimeException var211) {
                                                                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var204)) {
                                                                                       case -1607742703:
                                                                                          var204 = m2086(var204, 671046912);
                                                                                          break;
                                                                                       case 130247802:
                                                                                          var204 = m2086(var204, 1392658925);
                                                                                          break;
                                                                                       default:
                                                                                          throw new IllegalAccessException("Error in hash");
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1613683952) {
                                                                                       break label1107;
                                                                                    }
                                                                                 }
                                                                              }

                                                                              var204 = 218895887 ^ var204;
                                                                              Comparator var148 = (var0, var1x) -> {
                                                                                 int var10x = 1123164886;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10x) == 395384498) {
                                                                                    double var4 = var0.score;
                                                                                    double var7x = var1x.score;
                                                                                    return Double.compare(var4, var7x);
                                                                                 } else {
                                                                                    do {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10x) != -281014040) {
                                                                                       }
                                                                                    } while (
                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(var10x) != 1740227688
                                                                                          || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10x) != 395384498
                                                                                          || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10x) != 1158102405
                                                                                    );

                                                                                    throw new IOException();
                                                                                 }
                                                                              };
                                                                              var19.sort(var148);
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1267652336) {
                                                                                 break label1232;
                                                                              }

                                                                              ItemStack var129;
                                                                              label1132: {
                                                                                 var204 = 703033931 ^ var204;
                                                                                 if (this.f2041 >= (1063868265 ^ var204)) {
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -78988471) {
                                                                                       break label1113;
                                                                                    }

                                                                                    var204 = 1368669510 ^ var204;
                                                                                    int var110 = this.f2041;
                                                                                    byte var149 = (byte)(1862101543 ^ var204);
                                                                                    if (var110 <= var149) {
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 2011910523) {
                                                                                          do {
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 2011910523) {
                                                                                             }
                                                                                          } while (
                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != (455486315 ^ var204)
                                                                                          );

                                                                                          int var267 = 23565906 ^ var204;
                                                                                          throw new IllegalAccessException("double");
                                                                                       }

                                                                                       var204 = 420955990 ^ var204;
                                                                                       ItemStack[] var114 = mc.thePlayer.inventory.mainInventory;
                                                                                       int var151 = this.f2041;
                                                                                       var129 = var114[var151];
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1085183029) {
                                                                                          do {
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1085183029) {
                                                                                             }
                                                                                          } while (
                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != (1021182610 ^ var204)
                                                                                          );

                                                                                          int var266 = 1194331851 ^ var204;
                                                                                          throw new IllegalAccessException("double");
                                                                                       }

                                                                                       var204 = 148959289 ^ var204;

                                                                                       try {
                                                                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var204) != 103117734) {
                                                                                             throw null;
                                                                                          }

                                                                                          throw new IllegalAccessException();
                                                                                       } catch (IllegalAccessException var205) {
                                                                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var204)) {
                                                                                             case -1889706784:
                                                                                                var204 = 897483952 ^ var204;
                                                                                                break;
                                                                                             case -128521725:
                                                                                                var204 = 1537208940 ^ var204;
                                                                                                break;
                                                                                             default:
                                                                                                throw new RuntimeException("Error in hash");
                                                                                          }
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 615086433) {
                                                                                          break label1117;
                                                                                       }

                                                                                       while (true) {
                                                                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var204)) {
                                                                                             case 115421168:
                                                                                                var204 ^= 1461035962;
                                                                                                break label1132;
                                                                                             case 573288699:
                                                                                             default:
                                                                                                break label1098;
                                                                                             case 1155873130:
                                                                                                break label1132;
                                                                                             case 1937496891:
                                                                                          }
                                                                                       }
                                                                                    }

                                                                                    var204 = 2017983596 ^ var204;
                                                                                 } else {
                                                                                    var204 = 701743402 ^ var204;
                                                                                 }

                                                                                 var129 = null;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1244351976) {
                                                                                    break label1106;
                                                                                 }

                                                                                 var204 ^= 1698306773;
                                                                              }

                                                                              ItemStack var197 = var129;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1677433677) {
                                                                                 break label1107;
                                                                              }

                                                                              var204 = 1484775826 ^ var204;
                                                                              Iterator var198 = var19.iterator();
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 1610311713) {
                                                                                 break label1108;
                                                                              }

                                                                              for (var204 = 292527156 ^ var204;
                                                                                 var198.hasNext() != (982577456 ^ var204);
                                                                                 var204 = m2086(var204, 1961748390)
                                                                              ) {
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -729314943) {
                                                                                    break label1109;
                                                                                 }

                                                                                 var204 ^= 1751204530;
                                                                                 C185.BlockCandidate var199 = (C185.BlockCandidate)var198.next();
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1752327150) {
                                                                                    break label1109;
                                                                                 }

                                                                                 var204 = 1932132569 ^ var204;
                                                                                 BlockPos var153 = var199.pos;
                                                                                 boolean var200 = this.m2058(var153, var7);
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 249404121) {
                                                                                    break label1110;
                                                                                 }

                                                                                 var204 ^= 2008130751;
                                                                                 BlockPos var174 = var199.pos;
                                                                                 double var189 = this.f2027.getValue();
                                                                                 C185.AimResult var201 = this.m2059(var197, var174, var8, var189, var200);
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1286553822) {
                                                                                    break label1215;
                                                                                 }

                                                                                 var204 ^= 41329739;
                                                                                 if (var201 != null) {
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -1595564678) {
                                                                                       int var274 = 617268670 ^ var204;
                                                                                       return var201;
                                                                                    }
                                                                                    break label1215;
                                                                                 }

                                                                                 label863:
                                                                                 while (true) {
                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var204)) {
                                                                                       case 7631953:
                                                                                       default:
                                                                                          break label1111;
                                                                                       case 49793087:
                                                                                          var204 ^= 705129078;
                                                                                       case 217341832:
                                                                                          break label863;
                                                                                       case 700432483:
                                                                                    }
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -253833525) {
                                                                                    break label1213;
                                                                                 }

                                                                                 var204 = m2086(var204, 1553086402);

                                                                                 try {
                                                                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var204) != 48963549) {
                                                                                       throw null;
                                                                                    }

                                                                                    throw new IllegalAccessException();
                                                                                 } catch (IllegalAccessException var210) {
                                                                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var204)) {
                                                                                       case -173110909:
                                                                                          var204 = 818464678 ^ var204;
                                                                                          break;
                                                                                       case 340750553:
                                                                                          var204 = 1827993741 ^ var204;
                                                                                          break;
                                                                                       default:
                                                                                          throw new RuntimeException("Error in hash");
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 1944630450) {
                                                                                       break label1108;
                                                                                    }
                                                                                 }
                                                                              }

                                                                              m2086(var204, 1952584561);
                                                                              return null;
                                                                           }
                                                                        }
                                                                     }

                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -128521725) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1872078749 ^ var204)) {
                                                                           int var240 = 300429336 ^ var204;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == 2022133409
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (372645026 ^ var204)) {
                                                                              var240 = 440319769 ^ var204;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == 1892232930
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1109616197 ^ var204)) {
                                                                                 var240 = 1156469763 ^ var204;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == 1622898459
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1881594278 ^ var204)) {
                                                                                    var240 = 1070148184 ^ var204;
                                                                                    throw new IllegalAccessException("double");
                                                                                 }
                                                                              }
                                                                           }
                                                                        }
                                                                     }
                                                                  }

                                                                  while (true) {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1889706784) {
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1673822227 ^ var204)) {
                                                                        int var315 = 1470811820 ^ var204;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == 33191386
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1134696691 ^ var204)) {
                                                                           var315 = 645887704 ^ var204;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == 907924233
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1025134739 ^ var204)) {
                                                                              var315 = 813528676 ^ var204;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -2067379317
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (618106471 ^ var204)) {
                                                                                 var315 = 1241703916 ^ var204;
                                                                                 throw new RuntimeException("double");
                                                                              }
                                                                           }
                                                                        }
                                                                     }
                                                                  }
                                                               }

                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1889342039) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != (1353137315 ^ var204));

                                                               int var314 = 1717300579 ^ var204;
                                                               throw new IOException("double");
                                                            }

                                                            while (true) {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -419571557) {
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (573138487 ^ var204)) {
                                                                  int var303 = 127866738 ^ var204;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == 1159071531
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (2046697603 ^ var204)) {
                                                                     var303 = 1676390641 ^ var204;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -938251232
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1216811206 ^ var204)) {
                                                                        var303 = 252806758 ^ var204;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -602826392
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1241347445 ^ var204)) {
                                                                           var303 = 211055506 ^ var204;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == 130247802
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1834320678 ^ var204)) {
                                                                              var303 = 1406402514 ^ var204;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -787214605
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (533717243 ^ var204)) {
                                                                                 var303 = 131649133 ^ var204;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -1595564678
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1979272541 ^ var204)) {
                                                                                    var303 = 246674544 ^ var204;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == 1449358281
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1035376142 ^ var204)) {
                                                                                       var303 = 1917677147 ^ var204;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == 819710992
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1662680687 ^ var204)
                                                                                          )
                                                                                        {
                                                                                          var303 = 1143155798 ^ var204;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -1707557487
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204)
                                                                                                == (214579650 ^ var204)) {
                                                                                             var303 = 1387816035 ^ var204;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -1286553822
                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204)
                                                                                                   == (2021511069 ^ var204)) {
                                                                                                var303 = 1965207190 ^ var204;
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

                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -478540503) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (600622035 ^ var204)) {
                                                               int var247 = 1002185472 ^ var204;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -340158663
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1071166091 ^ var204)) {
                                                                  var247 = 804400108 ^ var204;
                                                                  throw new IllegalAccessException("double");
                                                               }
                                                            }
                                                         }
                                                      }

                                                      while (true) {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -488685757) {
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1087639018 ^ var204)) {
                                                            int var301 = 1440043209 ^ var204;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -772133525
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1470891801 ^ var204)) {
                                                               var301 = 1637259503 ^ var204;
                                                               throw new IOException("double");
                                                            }
                                                         }
                                                      }
                                                   }

                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 1597488083) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1379427958 ^ var204)) {
                                                         int var297 = 1339502843 ^ var204;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == 912567912
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1313921145 ^ var204)) {
                                                            var297 = 2110915185 ^ var204;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -504482469
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (965676051 ^ var204)) {
                                                               var297 = 999058706 ^ var204;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == 581367475
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1000557626 ^ var204)) {
                                                                  var297 = 128528022 ^ var204;
                                                                  throw new IOException("double");
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 1162247459) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (182977736 ^ var204)) {
                                                      int var293 = 648422828 ^ var204;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -546297830
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (241380427 ^ var204)) {
                                                         var293 = 447056272 ^ var204;
                                                         throw new IOException("double");
                                                      }
                                                   }
                                                }
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1154262919) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (882010956 ^ var204)) {
                                                   int var290 = 745320818 ^ var204;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -1267652336
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (364173217 ^ var204)) {
                                                      var290 = 1494454169 ^ var204;
                                                      throw new IOException("double");
                                                   }
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1244351976) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (2075484930 ^ var204)) {
                                                int var288 = 1688826705 ^ var204;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -739629998
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (337427874 ^ var204)) {
                                                   var288 = 891347859 ^ var204;
                                                   throw new IOException("double");
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -1677433677) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1934923777 ^ var204)) {
                                             int var284 = 988293558 ^ var204;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -1682278509
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1464735842 ^ var204)) {
                                                var284 = 805715139 ^ var204;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -1613683952
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (905785141 ^ var204)) {
                                                   var284 = 1039468114 ^ var204;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -1138103654
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1933755538 ^ var204)) {
                                                      var284 = 578696906 ^ var204;
                                                      throw new RuntimeException("double");
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 1944630450) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1508485514 ^ var204)) {
                                          int var281 = 273822169 ^ var204;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == 1070397378
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1909182690 ^ var204)) {
                                             var281 = 1318173875 ^ var204;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == 1610311713
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1363489630 ^ var204)) {
                                                var281 = 1705451249 ^ var204;
                                                throw new IllegalAccessException("double");
                                             }
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 172504944) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (958852885 ^ var204)) {
                                       int var277 = 2048371150 ^ var204;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -1752327150
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (880921331 ^ var204)) {
                                          var277 = 1873089091 ^ var204;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -729314943
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1772692219 ^ var204)) {
                                             var277 = 181311206 ^ var204;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -1706918112
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (765777255 ^ var204)) {
                                                var277 = 246082067 ^ var204;
                                                throw new IOException("double");
                                             }
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 249404121) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (432220209 ^ var204)) {
                                    int var275 = 1564993841 ^ var204;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -1016540709
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (816155927 ^ var204)) {
                                       var275 = 764341813 ^ var204;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -513362479) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != (821176898 ^ var204));

                           int var273 = 604441815 ^ var204;
                           throw new IllegalAccessException("double");
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -253833525) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1825913770 ^ var204)) {
                              int var271 = 746902722 ^ var204;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -1195752536
                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1476161372 ^ var204)) {
                                 var271 = 1559362020 ^ var204;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -78988471) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1385856506 ^ var204)) {
                           int var268 = 1566469717 ^ var204;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -1965972879 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1878275455 ^ var204)) {
                              var268 = 6199481 ^ var204;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -1947166478 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (644621492 ^ var204)
                                 )
                               {
                                 var268 = 901064086 ^ var204;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 1889994026) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (664151168 ^ var204)) {
                        int var258 = 161565592 ^ var204;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == 1943507970 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (641858264 ^ var204)) {
                           var258 = 746070045 ^ var204;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 404223074) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1839184209 ^ var204)) {
                     int var255 = 771474559 ^ var204;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -1664677320 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (577684884 ^ var204)) {
                        var255 = 145661099 ^ var204;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -398222430 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (8662925 ^ var204)) {
                           var255 = 1317824345 ^ var204;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != 1482547939) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (984603652 ^ var204)) {
                  int var245 = 1575101463 ^ var204;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == 425849456 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (53446850 ^ var204)) {
                     var245 = 160151747 ^ var204;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -547646678) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (165244925 ^ var204)) {
               int var261 = 815514885 ^ var204;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == 615086433 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (739313575 ^ var204)) {
                  var261 = 605810981 ^ var204;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -2035044213 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1992585859 ^ var204)) {
                     var261 = 20950931 ^ var204;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == 1821336177 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1816792029 ^ var204)) {
                        var261 = 552753635 ^ var204;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == -1531854344 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) == (1895840547 ^ var204)) {
                           var261 = 166205892 ^ var204;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != -361356104) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var204) != (678359839 ^ var204));

      int var239 = 954680778 ^ var204;
      throw new IOException("double");
   }

   private boolean m2058(BlockPos var1, Vec3 var2) {
      int var55 = 577023110;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 321217585) {
         var55 = 1911237206;
         int var13 = var1.getY();
         int var42 = MathHelper.floor_double(var2.yCoord);
         if (var13 >= var42) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -1889971533) {
               return false;
            }
         } else {
            label170: {
               var55 = 633938722;
               double[][] var7 = f2025;
               int var8 = var7.length;
               int var9 = 0;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 776542481) {
                  var55 = 498402615;

                  while (true) {
                     if (var9 >= var8) {
                        var55 = m2086(var55, 2103695188);
                        return (boolean)((byte)(1624691299 ^ var55));
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -307746376) {
                        break label170;
                     }

                     var55 = 210284110 ^ var55;
                     double[] var10 = var7[var9];
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1980933176) {
                        break;
                     }

                     var55 ^= 151236621;
                     double var22 = var2.xCoord;
                     byte var6 = (byte)(406723444 ^ var55);
                     double var47 = var10[var6];
                     int var11 = MathHelper.floor_double(var22 + var47);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1041179744) {
                        break;
                     }

                     var55 = 528587375 ^ var55;
                     double var28 = var2.zCoord;
                     byte var52 = (byte)(129990938 ^ var55);
                     double var50 = var10[var52];
                     int var12 = MathHelper.floor_double(var28 + var50);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1039927512) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1039927512) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != (1444324666 ^ var55));

                        int var62 = 1634455910 ^ var55;
                        throw new IllegalAccessException("double");
                     }

                     var55 = 766286784 ^ var55;
                     int var34 = var1.getX();
                     if (var34 == var11) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1352193753) {
                           break;
                        }

                        var55 = 623829123 ^ var55;
                        int var36 = var1.getZ();
                        if (var36 == var12) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 2045760192) {
                              var55 = 175674103 ^ var55;
                              return (boolean)((byte)(88434862 ^ var55));
                           }
                           break label170;
                        }

                        var55 = m2086(var55, 621870059);
                     } else {
                        var55 = m2086(var55, 4070248);
                     }

                     var9 += 707592626 ^ var55;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 1365773721) {
                        break;
                     }

                     label131:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var55)) {
                           case 28776807:
                              var55 ^= 1904570214;
                           case 1175746408:
                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var55) != 26610964) {
                                    throw null;
                                 }

                                 throw new IllegalAccessException();
                              } catch (IllegalAccessException var56) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var55)) {
                                    case -582781270:
                                       var55 ^= 2098587657;
                                       break label131;
                                    case 830580106:
                                       var55 ^= 1619898989;
                                       break label131;
                                    default:
                                       throw new IOException("Error in hash");
                                 }
                              }
                           case 1049027453:
                           default:
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 830580106) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != (300980024 ^ var55));

                              int var10000 = 988235469 ^ var55;
                              throw new RuntimeException("double");
                           case 1421487714:
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 904672993) {
                        break;
                     }

                     var55 = 990413803 ^ var55;
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 112628507) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (759621018 ^ var55)) {
                     int var63 = 1423187020 ^ var55;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 1909527920 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1973929486 ^ var55)) {
                        var63 = 1940612845 ^ var55;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -1041179744 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (599548063 ^ var55)) {
                           var63 = 2017364882 ^ var55;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 776542481 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (488769365 ^ var55)) {
                              var63 = 1062123777 ^ var55;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 1352193753 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (354698332 ^ var55)) {
                                 var63 = 1485028355 ^ var55;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 904672993 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1240218482 ^ var55)) {
                                    var63 = 1706651805 ^ var55;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -582781270
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (2132581880 ^ var55)) {
                                       var63 = 601901915 ^ var55;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 1365773721
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1452868867 ^ var55)) {
                                          var63 = 226634274 ^ var55;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -1980933176
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (530191452 ^ var55)) {
                                             var63 = 673629223 ^ var55;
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
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != -1889971533) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (500349007 ^ var55)) {
               int var72 = 777657212 ^ var55;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == 2045760192 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (266514802 ^ var55)) {
                  var72 = 326062008 ^ var55;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == -307746376 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) == (1431200727 ^ var55)) {
                     var72 = 564332972 ^ var55;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 321217585) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var55) != 738166185);

         throw new RuntimeException("double");
      }
   }

   private C185.AimResult m2059(ItemStack var1, BlockPos var2, Vec3 var3, double var4, boolean var6) {
      int var395 = 1964244353;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == -1465914357) {
         label1404: {
            label1560: {
               label1540: {
                  label1561: {
                     label1398: {
                        label1541: {
                           label1542: {
                              label1395: {
                                 label1394: {
                                    label1562: {
                                       label1391: {
                                          label1390: {
                                             label1389: {
                                                label1388: {
                                                   label1387: {
                                                      label1386: {
                                                         label1544: {
                                                            label1384: {
                                                               label1383: {
                                                                  label1382: {
                                                                     label1381: {
                                                                        label1380: {
                                                                           label1379: {
                                                                              label1378: {
                                                                                 label1377: {
                                                                                    label1454: {
                                                                                       var395 = 401006545;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == -1086914936) {
                                                                                          var395 = 347066760;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -1518433216) {
                                                                                             break label1454;
                                                                                          }

                                                                                          var395 = 951947883;
                                                                                          double var21 = 0.020000000000000004;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -974351527) {
                                                                                             break label1377;
                                                                                          }

                                                                                          var395 = 576034514;
                                                                                          double var51 = var3.zCoord;
                                                                                          int var226 = var2.getZ();
                                                                                          byte var11 = 1;
                                                                                          double var228 = var226 + var11;
                                                                                          double var55 = Math.abs(var51 - var228);
                                                                                          double var231 = var3.zCoord;
                                                                                          double var319 = var2.getZ();
                                                                                          double var235 = Math.abs(var231 - var319);
                                                                                          byte var166;
                                                                                          if (var55 < var235) {
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 313308817) {
                                                                                                break label1386;
                                                                                             }

                                                                                             var395 = 1459652112;
                                                                                             var166 = 1;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -1207684990) {
                                                                                                break label1560;
                                                                                             }

                                                                                             label1370:
                                                                                             while (true) {
                                                                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var395)) {
                                                                                                   case 92927472:
                                                                                                   default:
                                                                                                      break label1384;
                                                                                                   case 143742143:
                                                                                                      var395 = 222267426;
                                                                                                   case 330158833:
                                                                                                      break label1370;
                                                                                                   case 1863459764:
                                                                                                }
                                                                                             }

                                                                                             try {
                                                                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var395) != 162208510) {
                                                                                                   throw null;
                                                                                                }

                                                                                                throw new RuntimeException();
                                                                                             } catch (RuntimeException var401) {
                                                                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var395)) {
                                                                                                   case 1552888627:
                                                                                                      var395 = 1386229269 ^ var395;
                                                                                                      break;
                                                                                                   case 1778139408:
                                                                                                      var395 = m2086(var395, 873349201);
                                                                                                      break;
                                                                                                   default:
                                                                                                      throw new IOException("Error in hash");
                                                                                                }

                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -913423463) {
                                                                                                   do {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                            != -913423463
                                                                                                      ) {
                                                                                                      }
                                                                                                   } while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                         != (1087968389 ^ var395)
                                                                                                   );

                                                                                                   int var10000 = 1567026945 ^ var395;
                                                                                                   throw new IOException("double");
                                                                                                }

                                                                                                var395 = 531199474 ^ var395;
                                                                                             }
                                                                                          } else {
                                                                                             var395 = m2086(var395, 468072750);
                                                                                             var166 = (byte)(968077308 ^ var395);
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -845316127) {
                                                                                                break label1378;
                                                                                             }

                                                                                             var395 = 522916477 ^ var395;
                                                                                          }

                                                                                          byte var23 = var166;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 885386249) {
                                                                                             break label1379;
                                                                                          }

                                                                                          var395 = 1121790595 ^ var395;
                                                                                          double var59 = var3.xCoord;
                                                                                          int var238 = var2.getX();
                                                                                          byte var281 = (byte)(1682282243 ^ var395);
                                                                                          double var240 = var238 + var281;
                                                                                          double var63 = Math.abs(var59 - var240);
                                                                                          double var243 = var3.xCoord;
                                                                                          double var323 = var2.getX();
                                                                                          double var247 = Math.abs(var243 - var323);
                                                                                          byte var66;
                                                                                          double var563;
                                                                                          if (((var563 = var63 - var247) == 0.0 ? 0 : (var563 < 0.0 ? -1 : 1))
                                                                                             < (1682282242 ^ var395)) {
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 573356051) {
                                                                                                break label1383;
                                                                                             }

                                                                                             var395 = 1087166794 ^ var395;
                                                                                             var66 = (byte)(612978249 ^ var395);
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 608858689) {
                                                                                                do {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 608858689
                                                                                                   ) {
                                                                                                   }
                                                                                                } while (
                                                                                                   mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                      != (445247293 ^ var395)
                                                                                                );

                                                                                                int var461 = 2076618595 ^ var395;
                                                                                                throw new IOException("double");
                                                                                             }

                                                                                             var395 = 549880363 ^ var395;

                                                                                             try {
                                                                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var395) != 67816403) {
                                                                                                   throw null;
                                                                                                }

                                                                                                throw new IllegalAccessException();
                                                                                             } catch (IllegalAccessException var400) {
                                                                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var395)) {
                                                                                                   case -260403725:
                                                                                                      var395 = 724213791 ^ var395;
                                                                                                      break;
                                                                                                   case 578708248:
                                                                                                      var395 = 1365917122 ^ var395;
                                                                                                      break;
                                                                                                   default:
                                                                                                      throw new IOException("Error in hash");
                                                                                                }

                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -1456501494) {
                                                                                                   do {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                            != -1456501494
                                                                                                      ) {
                                                                                                      }
                                                                                                   } while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                         != (395802942 ^ var395)
                                                                                                   );

                                                                                                   int var460 = 1504801727 ^ var395;
                                                                                                   throw new IllegalAccessException("double");
                                                                                                }
                                                                                             }

                                                                                             label1327:
                                                                                             while (true) {
                                                                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var395)) {
                                                                                                   case 83480834:
                                                                                                      var395 ^= 1059109133;
                                                                                                      break label1327;
                                                                                                   case 429807763:
                                                                                                      break;
                                                                                                   case 761066474:
                                                                                                   default:
                                                                                                      break label1395;
                                                                                                   case 1333132220:
                                                                                                      break label1327;
                                                                                                }
                                                                                             }
                                                                                          } else {
                                                                                             var395 = m2086(var395, 1145640728);
                                                                                             var66 = (byte)(537690138 ^ var395);
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 6553809) {
                                                                                                break label1380;
                                                                                             }

                                                                                             var395 = 1242155190 ^ var395;
                                                                                          }

                                                                                          byte var24 = var66;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 1344947555) {
                                                                                             do {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 1344947555) {
                                                                                                }
                                                                                             } while (
                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                   != (1682961452 ^ var395)
                                                                                             );

                                                                                             int var546 = 134621838 ^ var395;
                                                                                             throw new RuntimeException("double");
                                                                                          }

                                                                                          var395 = 1814626958 ^ var395;
                                                                                          float var165;
                                                                                          if (C31.isActived() != (103565858 ^ var395)) {
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 828526864) {
                                                                                                break label1454;
                                                                                             }

                                                                                             var395 = 1415450583 ^ var395;
                                                                                             var165 = C31.getSmoothedYaw();
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -1819136086) {
                                                                                                break label1541;
                                                                                             }

                                                                                             var395 = 881427481 ^ var395;

                                                                                             try {
                                                                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var395) != 126329154) {
                                                                                                   throw null;
                                                                                                }

                                                                                                throw new RuntimeException();
                                                                                             } catch (RuntimeException var399) {
                                                                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var395)) {
                                                                                                   case -235048478:
                                                                                                      var395 = 1539121933 ^ var395;
                                                                                                      break;
                                                                                                   case 937299811:
                                                                                                      var395 = m2086(var395, 1668893917);
                                                                                                      break;
                                                                                                   default:
                                                                                                      throw new RuntimeException("Error in hash");
                                                                                                }

                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 739535240) {
                                                                                                   do {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 739535240
                                                                                                      ) {
                                                                                                      }
                                                                                                   } while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                         != (1647736438 ^ var395)
                                                                                                   );

                                                                                                   int var462 = 1666928382 ^ var395;
                                                                                                   throw new IllegalAccessException("double");
                                                                                                }

                                                                                                var395 = 1619468 ^ var395;
                                                                                             }
                                                                                          } else {
                                                                                             var395 = 1040167691 ^ var395;
                                                                                             var165 = mc.thePlayer.rotationYaw;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -559953591) {
                                                                                                break label1381;
                                                                                             }

                                                                                             var395 = 1045021204 ^ var395;
                                                                                          }

                                                                                          float var25 = var165;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 751950312) {
                                                                                             break label1382;
                                                                                          }

                                                                                          var395 = 416857493 ^ var395;
                                                                                          float var69;
                                                                                          if (C31.isActived() != (490899112 ^ var395)) {
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -367774400) {
                                                                                                do {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -367774400
                                                                                                   ) {
                                                                                                   }
                                                                                                } while (
                                                                                                   mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                      != (1665860589 ^ var395)
                                                                                                );

                                                                                                int var463 = 1516754615 ^ var395;
                                                                                                throw new IOException("double");
                                                                                             }

                                                                                             var395 = 1312286366 ^ var395;
                                                                                             var69 = C31.getRotationPitch();
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -1683291726) {
                                                                                                break label1540;
                                                                                             }

                                                                                             var395 = m2086(var395, 103456961);

                                                                                             try {
                                                                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var395) != 90820737) {
                                                                                                   throw null;
                                                                                                }

                                                                                                throw new IllegalAccessException();
                                                                                             } catch (IllegalAccessException var398) {
                                                                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var395)) {
                                                                                                   case -1426192454:
                                                                                                      var395 = m2086(var395, 128438934);
                                                                                                      break;
                                                                                                   case -677056047:
                                                                                                      var395 = 1745652827 ^ var395;
                                                                                                      break;
                                                                                                   default:
                                                                                                      throw new IllegalAccessException("Error in hash");
                                                                                                }
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -1748987126) {
                                                                                                break label1562;
                                                                                             }

                                                                                             var395 = m2086(var395, 1036144647);
                                                                                          } else {
                                                                                             var395 = 944098789 ^ var395;
                                                                                             var69 = mc.thePlayer.rotationPitch;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 674912873) {
                                                                                                break label1454;
                                                                                             }

                                                                                             var395 = 1245514027 ^ var395;
                                                                                          }

                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 2043810611) {
                                                                                             break label1383;
                                                                                          }

                                                                                          var395 = 831355972 ^ var395;
                                                                                          float var27 = m2068(var165);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -172363502) {
                                                                                             do {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -172363502) {
                                                                                                }
                                                                                             } while (
                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                   != (1683425877 ^ var395)
                                                                                             );

                                                                                             int var534 = 385542178 ^ var395;
                                                                                             throw new IOException("double");
                                                                                          }

                                                                                          var395 = 939683195 ^ var395;
                                                                                          float var28 = var69;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 900373195) {
                                                                                             break label1382;
                                                                                          }

                                                                                          var395 = 321414346 ^ var395;
                                                                                          int var29 = (int)Math.round(5.0);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -1393967973) {
                                                                                             break label1383;
                                                                                          }

                                                                                          var395 = 241802179 ^ var395;
                                                                                          ArrayList var80 = new ArrayList();
                                                                                          ArrayList var30 = var80;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -542809469) {
                                                                                             break label1384;
                                                                                          }

                                                                                          var395 = 687490723 ^ var395;
                                                                                          C185.RotationCandidate var167 = new C185.RotationCandidate(
                                                                                             0.0, var27, var69
                                                                                          );
                                                                                          var80.add(var167);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -1737009254) {
                                                                                             break label1378;
                                                                                          }

                                                                                          var395 = 673752317 ^ var395;
                                                                                          int var31 = (byte)(2066107918 ^ var395);
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -651005837) {
                                                                                             break label1544;
                                                                                          }

                                                                                          var395 = 1797370553 ^ var395;

                                                                                          label1363:
                                                                                          while (true) {
                                                                                             if (var31 > var29) {
                                                                                                var395 = m2086(var395, 1168620092);
                                                                                                Comparator var215 = (var0, var1x) -> {
                                                                                                   int var10 = 899686440;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1392443071) {
                                                                                                      double var4x = var0.cost;
                                                                                                      double var7 = var1x.cost;
                                                                                                      return Double.compare(var4x, var7);
                                                                                                   } else {
                                                                                                      do {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10)
                                                                                                               != -420368064
                                                                                                         ) {
                                                                                                         }
                                                                                                      } while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1051175502
                                                                                                            || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10)
                                                                                                               != -1392443071
                                                                                                            || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10)
                                                                                                               != 1883660782
                                                                                                      );

                                                                                                      throw new RuntimeException();
                                                                                                   }
                                                                                                };
                                                                                                var30.sort(var215);
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -1392364454) {
                                                                                                   break label1386;
                                                                                                }

                                                                                                var395 = 1305613554 ^ var395;
                                                                                                Iterator var387 = var30.iterator();
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == -1013804088) {
                                                                                                   var395 = 473489377 ^ var395;

                                                                                                   label1268:
                                                                                                   while (var387.hasNext() != (71994776 ^ var395)) {
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                         != 575958208) {
                                                                                                         break label1383;
                                                                                                      }

                                                                                                      var395 = 1461496915 ^ var395;
                                                                                                      C185.RotationCandidate var388 = (C185.RotationCandidate)var387.next();
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                         != -1699672486) {
                                                                                                         break label1388;
                                                                                                      }

                                                                                                      var395 = 406161790 ^ var395;
                                                                                                      float var146 = var388.yaw;
                                                                                                      float var34 = m2070(var146, var25);
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                         != 1528645034) {
                                                                                                         break label1389;
                                                                                                      }

                                                                                                      var395 = 1312090767 ^ var395;
                                                                                                      float var218 = var388.pitch;
                                                                                                      MovingObjectPosition var389 = C46.rayTraceBlock(
                                                                                                         var34, var218, var4
                                                                                                      );
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                         != 716837328) {
                                                                                                         break label1381;
                                                                                                      }

                                                                                                      var395 = 1449089659 ^ var395;
                                                                                                      if (var389 == null) {
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                            != -1740586486) {
                                                                                                            break label1544;
                                                                                                         }

                                                                                                         var395 ^= 1678088886;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                            != -1200875591) {
                                                                                                            break label1390;
                                                                                                         }

                                                                                                         var395 = m2086(var395, 1481715820);

                                                                                                         try {
                                                                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var395)
                                                                                                               != 130282832) {
                                                                                                               throw null;
                                                                                                            }

                                                                                                            throw new IOException();
                                                                                                         } catch (IOException var406) {
                                                                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var395)) {
                                                                                                               case -158830351:
                                                                                                                  var395 = 78081610 ^ var395;
                                                                                                                  break;
                                                                                                               case 2061866203:
                                                                                                                  var395 = 1428869839 ^ var395;
                                                                                                                  break;
                                                                                                               default:
                                                                                                                  throw new IOException("Error in hash");
                                                                                                            }

                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                               != -743243103) {
                                                                                                               break label1404;
                                                                                                            }

                                                                                                            var395 = m2086(var395, 1044180428);
                                                                                                         }
                                                                                                      } else {
                                                                                                         label1265:
                                                                                                         while (true) {
                                                                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var395)) {
                                                                                                               case 14679541:
                                                                                                                  var395 ^= 1436971535;
                                                                                                                  break label1265;
                                                                                                               case 212786177:
                                                                                                                  break;
                                                                                                               case 564182206:
                                                                                                                  break label1265;
                                                                                                               case 759873297:
                                                                                                               default:
                                                                                                                  break label1390;
                                                                                                            }
                                                                                                         }

                                                                                                         EnumFacing var390 = var389.sideHit;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                            != 896750192) {
                                                                                                            break label1544;
                                                                                                         }

                                                                                                         var395 = 857645190 ^ var395;
                                                                                                         EnumFacing var219 = EnumFacing.DOWN;
                                                                                                         if (var390 == var219) {
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                               != -1383705023) {
                                                                                                               break label1387;
                                                                                                            }

                                                                                                            var395 = 1995929799 ^ var395;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                               != 440242298) {
                                                                                                               break label1388;
                                                                                                            }

                                                                                                            var395 = m2086(var395, 351312084);

                                                                                                            try {
                                                                                                               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var395)
                                                                                                                  != 166900927) {
                                                                                                                  throw null;
                                                                                                               }

                                                                                                               throw new IllegalAccessException();
                                                                                                            } catch (IllegalAccessException var402) {
                                                                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var395)) {
                                                                                                                  case -1111927078:
                                                                                                                     var395 = 893712263 ^ var395;
                                                                                                                     break;
                                                                                                                  case -285907341:
                                                                                                                     var395 = 523071890 ^ var395;
                                                                                                                     break;
                                                                                                                  default:
                                                                                                                     throw new IOException("Error in hash");
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                                  != 396290787) {
                                                                                                                  break label1560;
                                                                                                               }

                                                                                                               var395 = m2086(var395, 1723420868);
                                                                                                            }
                                                                                                         } else {
                                                                                                            label1257:
                                                                                                            while (true) {
                                                                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var395)) {
                                                                                                                  case 134659411:
                                                                                                                     var395 ^= 811181749;
                                                                                                                     break label1257;
                                                                                                                  case 879902204:
                                                                                                                     break;
                                                                                                                  case 924234999:
                                                                                                                  default:
                                                                                                                     do {
                                                                                                                        while (
                                                                                                                           mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var395
                                                                                                                              )
                                                                                                                              != -1795999181
                                                                                                                        ) {
                                                                                                                        }
                                                                                                                     } while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var395
                                                                                                                           )
                                                                                                                           != (702495182 ^ var395)
                                                                                                                     );

                                                                                                                     int var499 = 1892698545 ^ var395;
                                                                                                                     throw new IOException("double");
                                                                                                                  case 1106020042:
                                                                                                                     break label1257;
                                                                                                               }
                                                                                                            }

                                                                                                            EnumFacing var220 = EnumFacing.UP;
                                                                                                            if (var390 == var220) {
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                                  != 793469928) {
                                                                                                                  break label1387;
                                                                                                               }

                                                                                                               var395 = 1788091039 ^ var395;
                                                                                                               if (var6 == (1870493410 ^ var395)) {
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                                     != 2079045395) {
                                                                                                                     do {
                                                                                                                        while (
                                                                                                                           mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var395
                                                                                                                              )
                                                                                                                              != 2079045395
                                                                                                                        ) {
                                                                                                                        }
                                                                                                                     } while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var395
                                                                                                                           )
                                                                                                                           != (1068621771 ^ var395)
                                                                                                                     );

                                                                                                                     int var503 = 276643547 ^ var395;
                                                                                                                     throw new IllegalAccessException("double");
                                                                                                                  }

                                                                                                                  var395 = 829381275 ^ var395;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                                     != -258907190) {
                                                                                                                     break label1562;
                                                                                                                  }

                                                                                                                  var395 = 2142111077 ^ var395;

                                                                                                                  try {
                                                                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                           var395
                                                                                                                        )
                                                                                                                        != 22851098) {
                                                                                                                        throw null;
                                                                                                                     }

                                                                                                                     throw new IOException();
                                                                                                                  } catch (IOException var403) {
                                                                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                        var395
                                                                                                                     )) {
                                                                                                                        case 232868065:
                                                                                                                           var395 = m2086(var395, 1996610088);
                                                                                                                           break;
                                                                                                                        case 467428001:
                                                                                                                           var395 = 1975943008 ^ var395;
                                                                                                                           break;
                                                                                                                        default:
                                                                                                                           throw new IOException(
                                                                                                                              "Error in hash"
                                                                                                                           );
                                                                                                                     }

                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var395
                                                                                                                        )
                                                                                                                        != -1242588766) {
                                                                                                                        do {
                                                                                                                           while (
                                                                                                                              mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var395
                                                                                                                                 )
                                                                                                                                 != -1242588766
                                                                                                                           ) {
                                                                                                                           }
                                                                                                                        } while (
                                                                                                                           mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var395
                                                                                                                              )
                                                                                                                              != (2078295110 ^ var395)
                                                                                                                        );

                                                                                                                        int var500 = 1097487188 ^ var395;
                                                                                                                        throw new RuntimeException("double");
                                                                                                                     }

                                                                                                                     var395 = 1391951532 ^ var395;
                                                                                                                     continue;
                                                                                                                  }
                                                                                                               }

                                                                                                               var395 = m2086(var395, 743352959);
                                                                                                            } else {
                                                                                                               var395 = 1188737248 ^ var395;
                                                                                                            }

                                                                                                            BlockPos var222 = var389.getBlockPos();
                                                                                                            if (var2.equals(var222) == (1127472285 ^ var395)) {
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                                  != 429843690) {
                                                                                                                  break label1380;
                                                                                                               }

                                                                                                               var395 = 1262439853 ^ var395;
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                                  != 1080330624) {
                                                                                                                  do {
                                                                                                                     while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var395
                                                                                                                           )
                                                                                                                           != 1080330624
                                                                                                                     ) {
                                                                                                                     }
                                                                                                                  } while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                                        != (872354001 ^ var395)
                                                                                                                  );

                                                                                                                  int var510 = 251753138 ^ var395;
                                                                                                                  throw new IllegalAccessException("double");
                                                                                                               }

                                                                                                               var395 = 356630504 ^ var395;

                                                                                                               try {
                                                                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var395)
                                                                                                                     != 147167119) {
                                                                                                                     throw null;
                                                                                                                  }

                                                                                                                  throw new IOException();
                                                                                                               } catch (IOException var404) {
                                                                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                     var395
                                                                                                                  )) {
                                                                                                                     case -362187072:
                                                                                                                        var395 = m2086(var395, 1058039737);
                                                                                                                        break;
                                                                                                                     case 389551369:
                                                                                                                        var395 = 12209088 ^ var395;
                                                                                                                        break;
                                                                                                                     default:
                                                                                                                        throw new IOException("Error in hash");
                                                                                                                  }

                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                                     != 317344521) {
                                                                                                                     break label1383;
                                                                                                                  }

                                                                                                                  while (true) {
                                                                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                        var395
                                                                                                                     )) {
                                                                                                                        case 43293814:
                                                                                                                           var395 ^= 639091961;
                                                                                                                           continue label1268;
                                                                                                                        case 663889835:
                                                                                                                           break;
                                                                                                                        case 968272585:
                                                                                                                           continue label1268;
                                                                                                                        case 1252953995:
                                                                                                                        default:
                                                                                                                           break label1561;
                                                                                                                     }
                                                                                                                  }
                                                                                                               }
                                                                                                            } else {
                                                                                                               var395 = m2086(var395, 1359979573);
                                                                                                               BlockPos var224 = var389.getBlockPos();
                                                                                                               if (C46.canPlaceBlockOnSide(var1, var224, var390)
                                                                                                                  != (305952936 ^ var395)) {
                                                                                                                  int var508 = 469407767 ^ var395;
                                                                                                                  float var331 = var388.pitch;
                                                                                                                  return new C185.AimResult(
                                                                                                                     var389, var34, var331
                                                                                                                  );
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                                  != -1847343808) {
                                                                                                                  break label1391;
                                                                                                               }

                                                                                                               var395 = 1431272012 ^ var395;
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                                  != 999823138) {
                                                                                                                  do {
                                                                                                                     while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var395
                                                                                                                           )
                                                                                                                           != 999823138
                                                                                                                     ) {
                                                                                                                     }
                                                                                                                  } while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                                        != (1460630650 ^ var395)
                                                                                                                  );

                                                                                                                  int var505 = 571580571 ^ var395;
                                                                                                                  throw new IOException("double");
                                                                                                               }

                                                                                                               var395 = m2086(var395, 904750498);

                                                                                                               try {
                                                                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var395)
                                                                                                                     != 236100233) {
                                                                                                                     throw null;
                                                                                                                  }

                                                                                                                  throw new IOException();
                                                                                                               } catch (IOException var405) {
                                                                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                     var395
                                                                                                                  )) {
                                                                                                                     case -1830058823:
                                                                                                                        var395 = 524738137 ^ var395;
                                                                                                                        break;
                                                                                                                     case -1795999181:
                                                                                                                        var395 = 1602603400 ^ var395;
                                                                                                                        break;
                                                                                                                     default:
                                                                                                                        throw new IOException("Error in hash");
                                                                                                                  }

                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                                     != 1759344241) {
                                                                                                                     do {
                                                                                                                        while (
                                                                                                                           mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var395
                                                                                                                              )
                                                                                                                              != 1759344241
                                                                                                                        ) {
                                                                                                                        }
                                                                                                                     } while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var395
                                                                                                                           )
                                                                                                                           != (1311793249 ^ var395)
                                                                                                                     );

                                                                                                                     int var504 = 1536682082 ^ var395;
                                                                                                                     throw new IllegalAccessException("double");
                                                                                                                  }

                                                                                                                  var395 = m2086(var395, 693183318);
                                                                                                               }
                                                                                                            }
                                                                                                         }
                                                                                                      }
                                                                                                   }

                                                                                                   while (true) {
                                                                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var395)) {
                                                                                                         case 6389570:
                                                                                                         default:
                                                                                                            break label1387;
                                                                                                         case 67494132:
                                                                                                            int var524 = 290515345 ^ var395;
                                                                                                            return null;
                                                                                                         case 1785394605:
                                                                                                            break;
                                                                                                         case 2122344591:
                                                                                                            return null;
                                                                                                      }
                                                                                                   }
                                                                                                }
                                                                                                break label1379;
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -2143296072) {
                                                                                                do {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -2143296072
                                                                                                   ) {
                                                                                                   }
                                                                                                } while (
                                                                                                   mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                      != (1718491996 ^ var395)
                                                                                                );

                                                                                                int var498 = 1594074392 ^ var395;
                                                                                                throw new IOException("double");
                                                                                             }

                                                                                             var395 = 1536142962 ^ var395;
                                                                                             double var86 = var31;
                                                                                             double var88 = var86 * 0.2;
                                                                                             double var255 = -0.020000000000000004;
                                                                                             double var257 = m2066(var255, var21);
                                                                                             double var32 = m2065(var88 + var257);
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 1547867690) {
                                                                                                break label1394;
                                                                                             }

                                                                                             var395 = 1936332408 ^ var395;
                                                                                             int var35 = (byte)(954352829 ^ var395);
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -955111959) {
                                                                                                break label1378;
                                                                                             }

                                                                                             var395 = 1429316046 ^ var395;

                                                                                             label1361:
                                                                                             while (var35 <= var29) {
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 1855925147) {
                                                                                                   break label1377;
                                                                                                }

                                                                                                var395 = 216382709 ^ var395;
                                                                                                double var97 = var35;
                                                                                                double var99 = var97 * 0.2;
                                                                                                double var263 = -0.020000000000000004;
                                                                                                double var265 = m2066(var263, var21);
                                                                                                double var36 = m2065(var99 + var265);
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 162712627) {
                                                                                                   do {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 162712627
                                                                                                      ) {
                                                                                                      }
                                                                                                   } while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                         != (1708137349 ^ var395)
                                                                                                   );

                                                                                                   int var490 = 1749156573 ^ var395;
                                                                                                   throw new IOException("double");
                                                                                                }

                                                                                                var395 = 1748748924 ^ var395;
                                                                                                if (var6 != (151884794 ^ var395)) {
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 1215078352) {
                                                                                                      do {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                               != 1215078352
                                                                                                         ) {
                                                                                                         }
                                                                                                      } while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                            != (807175026 ^ var395)
                                                                                                      );

                                                                                                      int var466 = 356027734 ^ var395;
                                                                                                      throw new RuntimeException("double");
                                                                                                   }

                                                                                                   var395 = 2088497534 ^ var395;
                                                                                                   double var172 = var2.getX();
                                                                                                   double var174 = var172 + var36;
                                                                                                   int var287 = var2.getY();
                                                                                                   byte var329 = (byte)(1970692741 ^ var395);
                                                                                                   double var289 = var287 + var329;
                                                                                                   double var291 = var289 - 0.05;
                                                                                                   double var336 = var2.getZ();
                                                                                                   double var338 = var336 + var32;
                                                                                                   float[] var38 = m2071(var3, var174, var291, var338);
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -1414327261
                                                                                                      )
                                                                                                    {
                                                                                                      do {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                               != -1414327261
                                                                                                         ) {
                                                                                                         }
                                                                                                      } while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                            != (143521672 ^ var395)
                                                                                                      );

                                                                                                      int var465 = 1054466237 ^ var395;
                                                                                                      throw new RuntimeException("double");
                                                                                                   }

                                                                                                   var395 = 515652649 ^ var395;
                                                                                                   byte var267 = (byte)(1808424621 ^ var395);
                                                                                                   float var177 = var38[var267];
                                                                                                   float var110 = Math.abs(m2069(var27, var177));
                                                                                                   byte var268 = (byte)(1808424620 ^ var395);
                                                                                                   float var179 = var38[var268];
                                                                                                   float var181 = Math.abs(var179 - var28);
                                                                                                   double var39 = var110 + var181;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 1582495083) {
                                                                                                      do {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                               != 1582495083
                                                                                                         ) {
                                                                                                         }
                                                                                                      } while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                            != (247243079 ^ var395)
                                                                                                      );

                                                                                                      int var464 = 360189120 ^ var395;
                                                                                                      throw new IllegalAccessException("double");
                                                                                                   }

                                                                                                   var395 = 1409452348 ^ var395;
                                                                                                   byte var368 = (byte)(1070126993 ^ var395);
                                                                                                   float var341 = var38[var368];
                                                                                                   byte var378 = (byte)(1070126992 ^ var395);
                                                                                                   float var370 = var38[var378];
                                                                                                   C185.RotationCandidate var182 = new C185.RotationCandidate(
                                                                                                      var39, var341, var370
                                                                                                   );
                                                                                                   var30.add(var182);
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -28918647) {
                                                                                                      break label1394;
                                                                                                   }

                                                                                                   var395 = 2141541210 ^ var395;
                                                                                                } else {
                                                                                                   var395 = 1231034161 ^ var395;
                                                                                                }

                                                                                                double var185 = var2.getX();
                                                                                                double var187 = var185 + var36;
                                                                                                double var299 = var2.getY();
                                                                                                double var301 = var299 + var32;
                                                                                                double var349;
                                                                                                if (var23 != (1080919243 ^ var395)) {
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 57419354) {
                                                                                                      break label1391;
                                                                                                   }

                                                                                                   var395 = 115286467 ^ var395;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 898967618) {
                                                                                                      break label1398;
                                                                                                   }

                                                                                                   var395 = 680317068 ^ var395;
                                                                                                   int var364 = var2.getZ();
                                                                                                   byte var377 = (byte)(1849587077 ^ var395);
                                                                                                   double var366 = var364 + var377;
                                                                                                   var349 = var366 - 0.05;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 1911794723) {
                                                                                                      break label1390;
                                                                                                   }

                                                                                                   var395 = m2086(var395, 1279499881);

                                                                                                   try {
                                                                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var395) != 47438694
                                                                                                         )
                                                                                                       {
                                                                                                         throw null;
                                                                                                      }

                                                                                                      throw new IllegalAccessException();
                                                                                                   } catch (IllegalAccessException var396) {
                                                                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var395)) {
                                                                                                         case -157413294:
                                                                                                            var395 = 971415788 ^ var395;
                                                                                                            break;
                                                                                                         case 334454633:
                                                                                                            var395 = m2086(var395, 1162381579);
                                                                                                            break;
                                                                                                         default:
                                                                                                            throw new IllegalAccessException("Error in hash");
                                                                                                      }
                                                                                                   }

                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 967513907) {
                                                                                                      break label1404;
                                                                                                   }

                                                                                                   label1282:
                                                                                                   while (true) {
                                                                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var395)) {
                                                                                                         case 133630120:
                                                                                                            var395 ^= 588169813;
                                                                                                            break label1282;
                                                                                                         case 225365724:
                                                                                                            break;
                                                                                                         case 248810925:
                                                                                                         default:
                                                                                                            break label1560;
                                                                                                         case 1917968197:
                                                                                                            break label1282;
                                                                                                      }
                                                                                                   }
                                                                                                } else {
                                                                                                   var395 = m2086(var395, 530198541);
                                                                                                   double var347 = var2.getZ();
                                                                                                   var349 = var347 + 0.05;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -4348366) {
                                                                                                      break label1387;
                                                                                                   }

                                                                                                   var395 = 466359413 ^ var395;
                                                                                                }

                                                                                                float[] var391 = m2071(var3, var187, var301, var349);
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 568133018) {
                                                                                                   break label1542;
                                                                                                }

                                                                                                var395 = 1031394734 ^ var395;
                                                                                                byte var270 = (byte)(2034398493 ^ var395);
                                                                                                float var190 = var391[var270];
                                                                                                float var120 = Math.abs(m2069(var27, var190));
                                                                                                byte var271 = (byte)(2034398492 ^ var395);
                                                                                                float var192 = var391[var271];
                                                                                                float var194 = Math.abs(var192 - var28);
                                                                                                double var392 = var120 + var194;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -904681237) {
                                                                                                   break label1379;
                                                                                                }

                                                                                                var395 = 1921912861 ^ var395;
                                                                                                byte var371 = (byte)(197944576 ^ var395);
                                                                                                float var352 = var391[var371];
                                                                                                byte var381 = (byte)(197944577 ^ var395);
                                                                                                float var373 = var391[var381];
                                                                                                C185.RotationCandidate var195 = new C185.RotationCandidate(
                                                                                                   var392, var352, var373
                                                                                                );
                                                                                                var30.add(var195);
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 1583556608) {
                                                                                                   break label1541;
                                                                                                }

                                                                                                var395 = 954731657 ^ var395;
                                                                                                double var201;
                                                                                                if (var24 != (858024329 ^ var395)) {
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -1725739959
                                                                                                      )
                                                                                                    {
                                                                                                      break label1363;
                                                                                                   }

                                                                                                   var395 = 313555364 ^ var395;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 211845481) {
                                                                                                      break label1561;
                                                                                                   }

                                                                                                   var395 = 1568804842 ^ var395;
                                                                                                   int var211 = var2.getX();
                                                                                                   byte var276 = (byte)(2081824710 ^ var395);
                                                                                                   double var213 = var211 + var276;
                                                                                                   var201 = var213 - 0.05;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -525271493) {
                                                                                                      break label1377;
                                                                                                   }

                                                                                                   var395 = 70234961 ^ var395;

                                                                                                   try {
                                                                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var395)
                                                                                                         != 149931611) {
                                                                                                         throw null;
                                                                                                      }

                                                                                                      throw new RuntimeException();
                                                                                                   } catch (RuntimeException var397) {
                                                                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var395)) {
                                                                                                         case -1043503949:
                                                                                                            var395 = m2086(var395, 381607167);
                                                                                                            break;
                                                                                                         case 768344530:
                                                                                                            var395 = 725545043 ^ var395;
                                                                                                            break;
                                                                                                         default:
                                                                                                            throw new RuntimeException("Error in hash");
                                                                                                      }
                                                                                                   }

                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 1950057291) {
                                                                                                      break label1389;
                                                                                                   }

                                                                                                   var395 = m2086(var395, 419885170);
                                                                                                } else {
                                                                                                   var395 = m2086(var395, 278140316);
                                                                                                   double var199 = var2.getX();
                                                                                                   var201 = var199 + 0.05;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 495181993) {
                                                                                                      do {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                               != 495181993
                                                                                                         ) {
                                                                                                         }
                                                                                                      } while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                            != (496692557 ^ var395)
                                                                                                      );

                                                                                                      int var485 = 1991068281 ^ var395;
                                                                                                      throw new RuntimeException("double");
                                                                                                   }

                                                                                                   var395 = 1412561934 ^ var395;
                                                                                                }

                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -1140064037) {
                                                                                                   do {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                            != -1140064037
                                                                                                      ) {
                                                                                                      }
                                                                                                   } while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                         != (1466445738 ^ var395)
                                                                                                   );

                                                                                                   int var484 = 1030050325 ^ var395;
                                                                                                   throw new IllegalAccessException("double");
                                                                                                }

                                                                                                var395 = 1206969655 ^ var395;
                                                                                                double var309 = var2.getY();
                                                                                                double var311 = var309 + var32;
                                                                                                double var357 = var2.getZ();
                                                                                                double var359 = var357 + var36;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -2088031903) {
                                                                                                   while (true) {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                            != 1312228856
                                                                                                      ) {
                                                                                                      }

                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                         == (1755826736 ^ var395)) {
                                                                                                         int var482 = 227945017 ^ var395;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                               == -2088031903
                                                                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                               == (1268049946 ^ var395)) {
                                                                                                            var482 = 1037349694 ^ var395;
                                                                                                            throw new RuntimeException("double");
                                                                                                         }
                                                                                                      }
                                                                                                   }
                                                                                                }

                                                                                                var395 = 53787117 ^ var395;
                                                                                                float[] var41 = m2071(var3, var201, var311, var359);
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -1708202487) {
                                                                                                   while (true) {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                            != -1708202487
                                                                                                      ) {
                                                                                                      }

                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                         == (1809000702 ^ var395)) {
                                                                                                         int var480 = 1141890189 ^ var395;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                               == -1111927078
                                                                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                               == (1437770225 ^ var395)) {
                                                                                                            var480 = 733620500 ^ var395;
                                                                                                            throw new IOException("double");
                                                                                                         }
                                                                                                      }
                                                                                                   }
                                                                                                }

                                                                                                var395 = 107160024 ^ var395;
                                                                                                byte var273 = (byte)(891747609 ^ var395);
                                                                                                float var204 = var41[var273];
                                                                                                float var130 = Math.abs(m2069(var27, var204));
                                                                                                byte var274 = (byte)(891747608 ^ var395);
                                                                                                float var206 = var41[var274];
                                                                                                float var208 = Math.abs(var206 - var28);
                                                                                                double var42 = var130 + var208;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -1455953719) {
                                                                                                   while (true) {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                            != -1830058823
                                                                                                      ) {
                                                                                                      }

                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                         == (1497229891 ^ var395)) {
                                                                                                         int var478 = 517918929 ^ var395;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                               == -1455953719
                                                                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                               == (318548657 ^ var395)) {
                                                                                                            var478 = 1961055756 ^ var395;
                                                                                                            throw new RuntimeException("double");
                                                                                                         }
                                                                                                      }
                                                                                                   }
                                                                                                }

                                                                                                var395 = 743249694 ^ var395;
                                                                                                byte var374 = (byte)(426502663 ^ var395);
                                                                                                float var362 = var41[var374];
                                                                                                byte var384 = (byte)(426502662 ^ var395);
                                                                                                float var376 = var41[var384];
                                                                                                C185.RotationCandidate var209 = new C185.RotationCandidate(
                                                                                                   var42, var362, var376
                                                                                                );
                                                                                                var30.add(var209);
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -882945992) {
                                                                                                   break label1398;
                                                                                                }

                                                                                                var395 = 462452560 ^ var395;
                                                                                                var35 += 50044246 ^ var395;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 400353976) {
                                                                                                   do {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 400353976
                                                                                                      ) {
                                                                                                      }
                                                                                                   } while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                         != (1325554059 ^ var395)
                                                                                                   );

                                                                                                   int var474 = 422300452 ^ var395;
                                                                                                   throw new RuntimeException("double");
                                                                                                }

                                                                                                var395 = 1577655552 ^ var395;

                                                                                                try {
                                                                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var395) != 68519002) {
                                                                                                      throw null;
                                                                                                   }

                                                                                                   throw new IllegalAccessException();
                                                                                                } catch (IllegalAccessException var408) {
                                                                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var395)) {
                                                                                                      case -409730374:
                                                                                                         var395 = 310670865 ^ var395;
                                                                                                         break;
                                                                                                      case 1518128330:
                                                                                                         var395 = m2086(var395, 87650271);
                                                                                                         break;
                                                                                                      default:
                                                                                                         throw new IllegalAccessException("Error in hash");
                                                                                                   }

                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 1941418546) {
                                                                                                      break label1540;
                                                                                                   }

                                                                                                   while (true) {
                                                                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var395)) {
                                                                                                         case 134624081:
                                                                                                            var395 ^= 598020917;
                                                                                                         case 856710621:
                                                                                                            continue label1361;
                                                                                                         case 1246075450:
                                                                                                         default:
                                                                                                            break label1542;
                                                                                                         case 1471722080:
                                                                                                      }
                                                                                                   }
                                                                                                }
                                                                                             }

                                                                                             label1123:
                                                                                             while (true) {
                                                                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var395)) {
                                                                                                   case 80404829:
                                                                                                      var395 ^= 1116548599;
                                                                                                      break label1123;
                                                                                                   case 272296615:
                                                                                                   default:
                                                                                                      break label1562;
                                                                                                   case 470530524:
                                                                                                      break;
                                                                                                   case 961190411:
                                                                                                      break label1123;
                                                                                                }
                                                                                             }

                                                                                             var31 += 794740869 ^ var395;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 2062959649) {
                                                                                                break label1395;
                                                                                             }

                                                                                             var395 = m2086(var395, 872084249);

                                                                                             try {
                                                                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var395) != 125710116) {
                                                                                                   throw null;
                                                                                                }

                                                                                                throw new IOException();
                                                                                             } catch (IOException var407) {
                                                                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var395)) {
                                                                                                   case -450765592:
                                                                                                      var395 = m2086(var395, 1222786174);
                                                                                                      break;
                                                                                                   case 201605232:
                                                                                                      var395 = m2086(var395, 1439076333);
                                                                                                      break;
                                                                                                   default:
                                                                                                      throw new RuntimeException("Error in hash");
                                                                                                }

                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -1573896422) {
                                                                                                   while (true) {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                            != -260403725
                                                                                                      ) {
                                                                                                      }

                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                         == (413816608 ^ var395)) {
                                                                                                         int var491 = 1328239725 ^ var395;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                               == -1573896422
                                                                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                               == (1457953488 ^ var395)) {
                                                                                                            var491 = 1379482517 ^ var395;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                                  == 232868065
                                                                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                                  == (1387246140 ^ var395)) {
                                                                                                               var491 = 63688181 ^ var395;
                                                                                                               throw new RuntimeException("double");
                                                                                                            }
                                                                                                         }
                                                                                                      }
                                                                                                   }
                                                                                                }

                                                                                                var395 = 1145174868 ^ var395;
                                                                                             }
                                                                                          }
                                                                                       }

                                                                                       while (true) {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -1086914936) {
                                                                                          }

                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (736789496 ^ var395)
                                                                                             )
                                                                                           {
                                                                                             int var467 = 555208584 ^ var395;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == -1725739959
                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                   == (726298684 ^ var395)) {
                                                                                                var467 = 508768330 ^ var395;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == -450765592
                                                                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                      == (1484346199 ^ var395)) {
                                                                                                   var467 = 2046998001 ^ var395;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 201605232
                                                                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                         == (1879005190 ^ var395)) {
                                                                                                      var467 = 1427679504 ^ var395;
                                                                                                      throw new IOException("double");
                                                                                                   }
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    }

                                                                                    while (true) {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -1518433216) {
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1224783881 ^ var395)) {
                                                                                          int var560 = 1268947575 ^ var395;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 674912873
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                == (1932386606 ^ var395)) {
                                                                                             var560 = 1349224224 ^ var395;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 828526864
                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                   == (1552589033 ^ var395)) {
                                                                                                var560 = 970883600 ^ var395;
                                                                                                throw new RuntimeException("double");
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }

                                                                                 while (true) {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -525271493) {
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (2054424087 ^ var395)) {
                                                                                       int var557 = 1825434233 ^ var395;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == -974351527
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1211682899 ^ var395)
                                                                                          )
                                                                                        {
                                                                                          var557 = 120653045 ^ var395;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 1855925147
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395)
                                                                                                == (1904784508 ^ var395)) {
                                                                                             var557 = 83227758 ^ var395;
                                                                                             throw new RuntimeException("double");
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }

                                                                              while (true) {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -1737009254) {
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1212771598 ^ var395)) {
                                                                                    int var554 = 668930849 ^ var395;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == -845316127
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1923454011 ^ var395)) {
                                                                                       var554 = 949278304 ^ var395;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == -955111959
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (142474560 ^ var395)) {
                                                                                          var554 = 1707700358 ^ var395;
                                                                                          throw new IllegalAccessException("double");
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }

                                                                           while (true) {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -904681237) {
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (985497799 ^ var395)) {
                                                                                 int var550 = 613061647 ^ var395;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == -1013804088
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (680623228 ^ var395)) {
                                                                                    var550 = 64499630 ^ var395;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 885386249
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (282758000 ^ var395)) {
                                                                                       var550 = 1558931309 ^ var395;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 334454633
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (658933101 ^ var395)) {
                                                                                          var550 = 1700170099 ^ var395;
                                                                                          throw new RuntimeException("double");
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }
                                                                        }

                                                                        while (true) {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 937299811) {
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (124195939 ^ var395)) {
                                                                              int var547 = 887449008 ^ var395;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 429843690
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1152998556 ^ var395)) {
                                                                                 var547 = 1161489528 ^ var395;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 6553809
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (740806969 ^ var395)) {
                                                                                    var547 = 1005749956 ^ var395;
                                                                                    throw new IllegalAccessException("double");
                                                                                 }
                                                                              }
                                                                           }
                                                                        }
                                                                     }

                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -559953591) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1486204722 ^ var395)) {
                                                                           int var544 = 812319848 ^ var395;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 716837328
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1946947699 ^ var395)) {
                                                                              var544 = 1169381570 ^ var395;
                                                                              throw new RuntimeException("double");
                                                                           }
                                                                        }
                                                                     }
                                                                  }

                                                                  while (true) {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 751950312) {
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1036406761 ^ var395)) {
                                                                        int var541 = 1026843097 ^ var395;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == -1426192454
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (2050802187 ^ var395)) {
                                                                           var541 = 1266252684 ^ var395;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 900373195
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (643897550 ^ var395)) {
                                                                              var541 = 2044666949 ^ var395;
                                                                              throw new IllegalAccessException("double");
                                                                           }
                                                                        }
                                                                     }
                                                                  }
                                                               }

                                                               while (true) {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 2043810611) {
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1597437902 ^ var395)) {
                                                                     int var535 = 1081753940 ^ var395;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == -1393967973
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1591117386 ^ var395)) {
                                                                        var535 = 1730137731 ^ var395;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 2061866203
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (269674604 ^ var395)) {
                                                                           var535 = 577980429 ^ var395;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 573356051
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1113905085 ^ var395)) {
                                                                              var535 = 528104500 ^ var395;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 575958208
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (676256194 ^ var395)) {
                                                                                 var535 = 100880100 ^ var395;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 317344521
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (276243915 ^ var395)) {
                                                                                    var535 = 1012988830 ^ var395;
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
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -542809469) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != (985352081 ^ var395));

                                                            int var533 = 1472649419 ^ var395;
                                                            throw new IllegalAccessException("double");
                                                         }

                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -1740586486) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (680205912 ^ var395)) {
                                                               int var530 = 1133685360 ^ var395;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == -651005837
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1202704859 ^ var395)) {
                                                                  var530 = 678444367 ^ var395;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 896750192
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (935280967 ^ var395)) {
                                                                     var530 = 2133778810 ^ var395;
                                                                     throw new IOException("double");
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      }

                                                      while (true) {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 313308817) {
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1558068786 ^ var395)) {
                                                            int var528 = 68327893 ^ var395;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == -1392364454
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1771047524 ^ var395)) {
                                                               var528 = 1487530589 ^ var395;
                                                               throw new IOException("double");
                                                            }
                                                         }
                                                      }
                                                   }

                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -4348366) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1289883557 ^ var395)) {
                                                         int var525 = 635564104 ^ var395;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 793469928
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1854068615 ^ var395)) {
                                                            var525 = 584006711 ^ var395;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == -1383705023
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (686072649 ^ var395)) {
                                                               var525 = 484280762 ^ var395;
                                                               throw new RuntimeException("double");
                                                            }
                                                         }
                                                      }
                                                   }
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -1699672486) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1912391860 ^ var395)) {
                                                      int var522 = 717151217 ^ var395;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 440242298
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (945261753 ^ var395)) {
                                                         var522 = 538805937 ^ var395;
                                                         throw new IllegalAccessException("double");
                                                      }
                                                   }
                                                }
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 1528645034) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1682688388 ^ var395)) {
                                                   int var520 = 1016783300 ^ var395;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 1950057291
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (2012982043 ^ var395)) {
                                                      var520 = 5591676 ^ var395;
                                                      throw new IOException("double");
                                                   }
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 1911794723) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (2000636645 ^ var395)) {
                                                int var516 = 315024747 ^ var395;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == -362187072
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (88302003 ^ var395)) {
                                                   var516 = 248488570 ^ var395;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == -1200875591
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1443782813 ^ var395)) {
                                                      var516 = 523461197 ^ var395;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 768344530
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1867329680 ^ var395)) {
                                                         var516 = 1208938671 ^ var395;
                                                         throw new IOException("double");
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -1847343808) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (2063464189 ^ var395)) {
                                             int var506 = 1609921432 ^ var395;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 57419354
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (448246588 ^ var395)) {
                                                var506 = 1321993156 ^ var395;
                                                throw new IllegalAccessException("double");
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -258907190) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (589051445 ^ var395)) {
                                          int var501 = 606492292 ^ var395;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == -1748987126
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1404513908 ^ var395)) {
                                             var501 = 465975651 ^ var395;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -157413294) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (2054835758 ^ var395)) {
                                       int var495 = 85439641 ^ var395;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == -28918647
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1073298704 ^ var395)) {
                                          var495 = 1792496359 ^ var395;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 1547867690
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1587384657 ^ var395)) {
                                             var495 = 1018339657 ^ var395;
                                             throw new IOException("double");
                                          }
                                       }
                                    }
                                 }
                              }

                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 2062959649) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != (1776617816 ^ var395));

                              int var494 = 2098301233 ^ var395;
                              throw new IOException("double");
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 568133018) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != (1494017571 ^ var395));

                           int var489 = 2136836060 ^ var395;
                           throw new IllegalAccessException("double");
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 1583556608) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1381271682 ^ var395)) {
                              int var486 = 1731774147 ^ var395;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == -1043503949
                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1285414763 ^ var395)) {
                                 var486 = 1405402604 ^ var395;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == -1819136086
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1807115169 ^ var395)) {
                                    var486 = 200531688 ^ var395;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -882945992) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1028700566 ^ var395)) {
                           int var475 = 1483131956 ^ var395;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 898967618 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1338185616 ^ var395)) {
                              var475 = 1188538737 ^ var395;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 1778139408 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1979958209 ^ var395)
                                 )
                               {
                                 var475 = 856839534 ^ var395;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 211845481) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != (976949788 ^ var395));

                  int var509 = 63178208 ^ var395;
                  throw new RuntimeException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -1683291726) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1918549525 ^ var395)) {
                     int var471 = 915539422 ^ var395;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 1941418546 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (508351942 ^ var395)) {
                        var471 = 2118608756 ^ var395;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 578708248 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (91808420 ^ var395)) {
                           var471 = 1120713518 ^ var395;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 396290787) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (933375755 ^ var395)) {
                  int var511 = 569720514 ^ var395;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == 1518128330 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (252148628 ^ var395)) {
                     var511 = 1559187223 ^ var395;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == -1207684990 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (877622734 ^ var395)) {
                        var511 = 185361693 ^ var395;
                        throw new IOException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 967513907) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (493491951 ^ var395)) {
               int var514 = 1795183849 ^ var395;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == -743243103 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) == (1139584640 ^ var395)) {
                  var514 = 296014042 ^ var395;
                  throw new IOException("double");
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != -1465914357) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var395) != 689996546);

         throw new RuntimeException("double");
      }
   }

   private int m2060() {
      int var72;
      label604: {
         label603: {
            label602: {
               label653: {
                  label600: {
                     label599: {
                        label598: {
                           label597: {
                              label596: {
                                 label626: {
                                    var72 = 573572446;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 293612273) {
                                       var72 = 1064645195;
                                       if (C337.isBedwars()) {
                                          var72 = 396140214;
                                          int var3 = -1;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -1125845584) {
                                             var72 = 665701985;
                                             int var4 = Integer.MIN_VALUE;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 1030648585) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 1030648585) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 816127517);

                                                throw new RuntimeException("double");
                                             }

                                             var72 = 1125608911;
                                             int var5 = 8;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 414936698) {
                                                break label626;
                                             }

                                             var72 = 166616805;

                                             label575:
                                             while (true) {
                                                if (var5 < (166616805 ^ var72)) {
                                                   m2086(var72, 1317050041);
                                                   return var3;
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 1332934440) {
                                                   break label596;
                                                }

                                                var72 ^= 1891222580;
                                                ItemStack[] var17 = mc.thePlayer.inventory.mainInventory;
                                                ItemStack var6 = var17[var5];
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -893593973) {
                                                   break label597;
                                                }

                                                var72 = 1333137161 ^ var72;
                                                if (var6 == null) {
                                                   var72 = m2086(var72, 1706786119);
                                                } else {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1324568895) {
                                                      break label626;
                                                   }

                                                   var72 = 1835816916 ^ var72;
                                                   if (var6.stackSize == (1531822604 ^ var72)) {
                                                      var72 ^= 148318867;
                                                   } else {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -630321054) {
                                                         break label597;
                                                      }

                                                      var72 ^= 2048617547;
                                                      if (var6.getItem() instanceof ItemBlock == (559328839 ^ var72)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 179663417) {
                                                            break label653;
                                                         }

                                                         var72 = 321191236 ^ var72;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1819109351) {
                                                            break label604;
                                                         }

                                                         var72 = 1180846516 ^ var72;

                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var72) != 14632914) {
                                                               throw null;
                                                            }

                                                            throw new IOException();
                                                         } catch (IOException var69) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var72)) {
                                                               case -1602169413:
                                                                  var72 = m2086(var72, 113300174);
                                                                  break;
                                                               case -1431765223:
                                                                  var72 = m2086(var72, 1199953818);
                                                                  break;
                                                               default:
                                                                  throw new RuntimeException("Error in hash");
                                                            }
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1769585717) {
                                                            break label597;
                                                         }

                                                         var72 ^= 558506214;
                                                      } else {
                                                         var72 ^= 363575815;
                                                         Block var7 = ((ItemBlock)var6.getItem()).getBlock();
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1477926399) {
                                                            break label599;
                                                         }

                                                         var72 ^= 404038672;
                                                         RegistryNamespacedDefaultedByKey var29 = Block.blockRegistry;
                                                         ResourceLocation var8 = (ResourceLocation)var29.getNameForObject(var7);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 1732346497) {
                                                            break label600;
                                                         }

                                                         var72 = 1363463342 ^ var72;
                                                         if (var8 == null) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -311957517) {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -311957517) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != (495659746 ^ var72));

                                                               int var93 = 785574451 ^ var72;
                                                               throw new IOException("double");
                                                            }

                                                            var72 = 1168502522 ^ var72;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1068986335) {
                                                               break label602;
                                                            }

                                                            label534:
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var72)) {
                                                                  case 210873070:
                                                                     var72 ^= 822683605;
                                                                     break label534;
                                                                  case 563081632:
                                                                  default:
                                                                     break label653;
                                                                  case 787359577:
                                                                     break label534;
                                                                  case 1613827361:
                                                               }
                                                            }

                                                            try {
                                                               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var72) != 24142148) {
                                                                  throw null;
                                                               }

                                                               throw new RuntimeException();
                                                            } catch (RuntimeException var68) {
                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var72)) {
                                                                  case 229449888:
                                                                     var72 = m2086(var72, 1186676867);
                                                                     break;
                                                                  case 1208069768:
                                                                     var72 = m2086(var72, 1309593926);
                                                                     break;
                                                                  default:
                                                                     throw new RuntimeException("Error in hash");
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 947332282) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 947332282) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != (925876321 ^ var72));

                                                                  int var90 = 1235950130 ^ var72;
                                                                  throw new IOException("double");
                                                               }
                                                            }

                                                            label526:
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var72)) {
                                                                  case 162307562:
                                                                     var72 ^= 345246728;
                                                                  case 270561148:
                                                                     break label526;
                                                                  case 1223002721:
                                                                  default:
                                                                     break label600;
                                                                  case 1240171131:
                                                               }
                                                            }
                                                         } else {
                                                            var72 = 1991034954 ^ var72;
                                                            Map var33 = f2023;
                                                            String var58 = var8.getResourcePath();
                                                            Integer var9 = (Integer)var33.get(var58);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 1476502944) {
                                                               break label653;
                                                            }

                                                            var72 ^= 1800661660;
                                                            if (var9 == null) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 43970883) {
                                                                  break label597;
                                                               }

                                                               var72 ^= 208370680;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 1640312451) {
                                                                  break label597;
                                                               }

                                                               label542:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var72)) {
                                                                     case 28159355:
                                                                        var72 ^= 910540886;
                                                                     case 175834458:
                                                                        break label542;
                                                                     case 1770964087:
                                                                        break;
                                                                     case 2088806318:
                                                                     default:
                                                                        break label575;
                                                                  }
                                                               }

                                                               try {
                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var72) != 257076942) {
                                                                     throw null;
                                                                  }

                                                                  throw new RuntimeException();
                                                               } catch (RuntimeException var67) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var72)) {
                                                                     case -1884118414:
                                                                        var72 = m2086(var72, 269910845);
                                                                        break;
                                                                     case -739562446:
                                                                        var72 ^= 463319797;
                                                                        break;
                                                                     default:
                                                                        throw new RuntimeException("Error in hash");
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 252099482) {
                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1602169413) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (407189738 ^ var72)) {
                                                                           int var88 = 683887568 ^ var72;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 252099482
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (44091917 ^ var72)) {
                                                                              var88 = 202845558 ^ var72;
                                                                              throw new IOException("double");
                                                                           }
                                                                        }
                                                                     }
                                                                  }
                                                               }

                                                               label473:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var72)) {
                                                                     case 223350851:
                                                                     default:
                                                                        break label599;
                                                                     case 262398094:
                                                                        var72 ^= 310001644;
                                                                     case 742675112:
                                                                        break label473;
                                                                     case 1653125684:
                                                                  }
                                                               }
                                                            } else {
                                                               label563:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var72)) {
                                                                     case 8690732:
                                                                        break label563;
                                                                     case 178396734:
                                                                        var72 ^= 1248575080;
                                                                        break label563;
                                                                     case 925766313:
                                                                     default:
                                                                        break label602;
                                                                     case 1054834167:
                                                                  }
                                                               }

                                                               int var38 = var9;
                                                               if (var38 > var4) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 1371734529) {
                                                                     break label596;
                                                                  }

                                                                  var72 = 2086038915 ^ var72;
                                                                  var4 = var9;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1284477414) {
                                                                     break label603;
                                                                  }

                                                                  var72 = 1684151687 ^ var72;
                                                                  var3 = var5;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1872723423) {
                                                                     break label599;
                                                                  }

                                                                  var72 ^= 1637284059;
                                                               } else {
                                                                  var72 = m2086(var72, 2040695007);
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                }

                                                var5 += -1402661024 ^ var72;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1663613702) {
                                                   break label598;
                                                }

                                                var72 = m2086(var72, 2079909047);

                                                try {
                                                   if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var72) != 238936047) {
                                                      throw null;
                                                   }

                                                   throw new IOException();
                                                } catch (IOException var70) {
                                                   switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var72)) {
                                                      case 883504770:
                                                         var72 = 151781636 ^ var72;
                                                         break;
                                                      case 1125146945:
                                                         var72 = m2086(var72, 1744514044);
                                                         break;
                                                      default:
                                                         throw new RuntimeException("Error in hash");
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 2093563554) {
                                                      break label599;
                                                   }

                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var72)) {
                                                         case 171504307:
                                                            var72 ^= 1182234929;
                                                            continue label575;
                                                         case 308510587:
                                                            break;
                                                         case 1152335813:
                                                            continue label575;
                                                         case 1237396749:
                                                         default:
                                                            break label598;
                                                      }
                                                   }
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1125845584) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (560417378 ^ var72)) {
                                                int var86 = 1675975584 ^ var72;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -591045496
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1351292627 ^ var72)) {
                                                   var86 = 449996401 ^ var72;
                                                   throw new IllegalAccessException("double");
                                                }
                                             }
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -72773031) {
                                          break label597;
                                       }

                                       var72 = 1375540799;
                                       int var62 = mc.thePlayer.inventory.currentItem;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1880575494) {
                                          break label604;
                                       }

                                       var72 = 2043530612;
                                       if (this.m2061(var62)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -831624285) {
                                             return var62;
                                          }

                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -831624285) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 1797800334);

                                          throw new IOException("double");
                                       }

                                       var72 = m2086(var72, 718968870);
                                       int var63 = (byte)(1394038106 ^ var72);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1732597102) {
                                          break label626;
                                       }

                                       var72 = 130483183 ^ var72;

                                       label593:
                                       while (true) {
                                          if (var63 < (1422939837 ^ var72)) {
                                             var72 = 1330183468 ^ var72;
                                             return (byte)(-462990226 ^ var72);
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1501383190) {
                                             break label603;
                                          }

                                          var72 = 362284238 ^ var72;
                                          if (this.m2061(var63) != (1095258739 ^ var72)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 172135322) {
                                                int var82 = 1711222395 ^ var72;
                                                return var63;
                                             }
                                             break label597;
                                          }

                                          var72 ^= 1236740655;
                                          var63 += -150960221 ^ var72;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 1207681760) {
                                             break label598;
                                          }

                                          label588:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var72)) {
                                                case 24048077:
                                                   var72 ^= 410739297;
                                                   break label588;
                                                case 137187403:
                                                   break;
                                                case 614543835:
                                                default:
                                                   break label593;
                                                case 1238701711:
                                                   break label588;
                                             }
                                          }

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var72) != 268427858) {
                                                throw null;
                                             }

                                             throw new IllegalAccessException();
                                          } catch (IllegalAccessException var71) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var72)) {
                                                case -2078223896:
                                                   var72 = m2086(var72, 819974777);
                                                   break;
                                                case 412173570:
                                                   var72 = 1665786084 ^ var72;
                                                   break;
                                                default:
                                                   throw new IOException("Error in hash");
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 48120353) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 48120353) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != (1078017932 ^ var72));

                                                int var81 = 1061199765 ^ var72;
                                                throw new IllegalAccessException("double");
                                             }

                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var72)) {
                                                   case 246543448:
                                                      var72 ^= 1955307257;
                                                      continue label593;
                                                   case 824215865:
                                                   default:
                                                      break label604;
                                                   case 1239069857:
                                                      continue label593;
                                                   case 2116214689:
                                                }
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 293612273) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (873971955 ^ var72)) {
                                          int var10000 = 172277098 ^ var72;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 633069633
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (813229533 ^ var72)) {
                                             var10000 = 2142302994 ^ var72;
                                             throw new IOException("double");
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 414936698) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (334044586 ^ var72)) {
                                       int var118 = 1961202498 ^ var72;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -69158327
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (401915733 ^ var72)) {
                                          var118 = 697334269 ^ var72;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 412173570
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1466349082 ^ var72)) {
                                             var118 = 585718815 ^ var72;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -1324568895
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (8758175 ^ var72)) {
                                                var118 = 1207632819 ^ var72;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -1732597102
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1488072234 ^ var72)) {
                                                   var118 = 1441467803 ^ var72;
                                                   throw new IllegalAccessException("double");
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 1332934440) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1078253329 ^ var72)) {
                                    int var116 = 1406332198 ^ var72;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 1371734529
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1409291486 ^ var72)) {
                                       var116 = 1803664897 ^ var72;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 43970883) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (2071269583 ^ var72)) {
                                 int var106 = 1696582436 ^ var72;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 172135322 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (2004462546 ^ var72)) {
                                    var106 = 1085716111 ^ var72;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 229449888
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1736629489 ^ var72)) {
                                       var106 = 1637972406 ^ var72;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 1125146945
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1258446200 ^ var72)) {
                                          var106 = 1979278018 ^ var72;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -72773031
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1333117961 ^ var72)) {
                                             var106 = 607918080 ^ var72;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 1640312451
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1245496575 ^ var72)) {
                                                var106 = 27048193 ^ var72;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -2078223896
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1404584080 ^ var72)) {
                                                   var106 = 1949345248 ^ var72;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -1769585717
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1877402645 ^ var72)) {
                                                      var106 = 204579667 ^ var72;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -893593973
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (52503655 ^ var72)) {
                                                         var106 = 1413160924 ^ var72;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -630321054
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1377759892 ^ var72)) {
                                                            var106 = 979021133 ^ var72;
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
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1663613702) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1984068068 ^ var72)) {
                              int var103 = 1975242656 ^ var72;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 1207681760 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1843321275 ^ var72)) {
                                 var103 = 1642072894 ^ var72;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 1208069768 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1045119038 ^ var72)
                                    )
                                  {
                                    var103 = 80314038 ^ var72;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1477926399) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1526608695 ^ var72)) {
                           int var100 = 1819044274 ^ var72;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 2093563554 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1240116182 ^ var72)) {
                              var100 = 1891225086 ^ var72;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -1872723423 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (794374033 ^ var72)) {
                                 var100 = 1173338681 ^ var72;
                                 throw new IOException("double");
                              }
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 1732346497) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != (1909515602 ^ var72));

                  int var94 = 1639894494 ^ var72;
                  throw new RuntimeException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 1476502944) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (633164786 ^ var72)) {
                     int var97 = 1813777752 ^ var72;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -1884118414 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1835983570 ^ var72)) {
                        var97 = 1955562012 ^ var72;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == 179663417 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (2111816727 ^ var72)) {
                           var97 = 24078727 ^ var72;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != 997606114) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1576435162 ^ var72)) {
                  int var91 = 1805448190 ^ var72;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -1068986335 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (864292406 ^ var72)) {
                     var91 = 1778082492 ^ var72;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1501383190) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (427485256 ^ var72)) {
               int var83 = 1551258656 ^ var72;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -1284477414 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1445642740 ^ var72)) {
                  var83 = 1616624629 ^ var72;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -739562446 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (148905815 ^ var72)) {
                     var83 = 1562591741 ^ var72;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) != -1880575494) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1359246726 ^ var72)) {
            int var95 = 1323001278 ^ var72;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == -1819109351 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var72) == (1200404531 ^ var72)) {
               var95 = 1339310317 ^ var72;
               throw new IOException("double");
            }
         }
      }
   }

   private boolean m2061(int var1) {
      int var28;
      label156: {
         label165: {
            var28 = 135188328;
            label153:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1081506624) {
               var28 = 1937112073;
               if (var1 >= 0) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1682972597) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1682972597) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 669866353);

                     throw new IOException("double");
                  }

                  var28 = 756609433;
                  byte var3 = 8;
                  if (var1 > var3) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1757908169) {
                        var28 = 2099608615;
                        return (boolean)((byte)(2099608615 ^ var28));
                     }
                     break label153;
                  }

                  var28 = m2086(var28, 667729835);
                  ItemStack[] var9 = mc.thePlayer.inventory.mainInventory;
                  ItemStack var4 = var9[var1];
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1453486480) {
                     break label165;
                  }

                  var28 ^= 768083111;
                  if (var4 != null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 954356905) {
                        break label165;
                     }

                     var28 = 687241085 ^ var28;
                     if (var4.stackSize > (267009512 ^ var28)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 2136076096) {
                           break label153;
                        }

                        var28 = 518614497 ^ var28;
                        if (var4.getItem() instanceof ItemBlock != (285429769 ^ var28)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -2011529144) {
                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -2011529144) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1070422185 ^ var28)) {
                                    int var10000 = 2116293116 ^ var28;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -383000261
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (162485974 ^ var28)) {
                                       var10000 = 64256018 ^ var28;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }

                           var28 = 547212745 ^ var28;
                           byte var17 = (byte)(832478657 ^ var28);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1930105343) {
                              break label156;
                           }

                           var28 = m2086(var28, 131952764);

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var28) != 153332447) {
                                 throw null;
                              }

                              throw new IOException();
                           } catch (IOException var23) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var28)) {
                                 case -1306563103:
                                    var28 = 1992072423 ^ var28;
                                    break;
                                 case 265821305:
                                    var28 = m2086(var28, 1627681492);
                                    break;
                                 default:
                                    throw new IllegalAccessException("Error in hash");
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 133925594) {
                              m2086(var28, 1931621133);
                              return (boolean)var17;
                           }
                           break label153;
                        }

                        var28 = m2086(var28, 1063278507);
                     } else {
                        var28 = 562641482 ^ var28;
                     }
                  } else {
                     var28 = m2086(var28, 159337783);
                  }

                  byte var42 = (byte)(778241954 ^ var28);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1930968337) {
                     int var33 = 499009012 ^ var28;
                     return (boolean)var42;
                  }
                  break label156;
               }

               var28 = 2099608615;
               return (boolean)((byte)(2099608615 ^ var28));
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1628826959) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (2099461687 ^ var28)) {
                  int var36 = 1146483329 ^ var28;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 2136076096 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1385999158 ^ var28)) {
                     var36 = 80992915 ^ var28;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 133925594 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (12443711 ^ var28)) {
                        var36 = 1049569056 ^ var28;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -1306563103 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1977882130 ^ var28)) {
                           var36 = 908263767 ^ var28;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1757908169 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (363746866 ^ var28)) {
                              var36 = 1481244268 ^ var28;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1081506624 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (804313205 ^ var28)) {
                                 var36 = 1705938028 ^ var28;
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
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1453486480) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (224709464 ^ var28)) {
               int var34 = 2139867707 ^ var28;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 954356905 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1721143271 ^ var28)) {
                  var34 = 1665883564 ^ var28;
                  throw new IOException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -1930105343) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (146889686 ^ var28)) {
            int var31 = 1436948374 ^ var28;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1930968337 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (119683504 ^ var28)) {
               var31 = 2070799639 ^ var28;
               throw new RuntimeException("double");
            }
         }
      }
   }

   private void m2062() {
      int var21 = 1024854980;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -391094751) {
         var21 = 1603241436;
         int var4 = mc.thePlayer.inventory.currentItem;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -58970398) {
            var21 = 2102774187;
            int var9 = this.f2041;
            byte var2 = -1;
            if (var9 != var2) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -357675685) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -357675685) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1092000520);

                  throw new IOException("double");
               }

               var21 = 691356951;
               int var11 = this.f2041;
               if (var11 != var4) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1235888313) {
                     var21 = 2128636032;
                     int var17 = this.f2041;
                     byte var3 = 80;
                     C327.selectVisible(this, var17, var3);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -150780925) {
                        var21 = 768374427;
                        boolean var18 = true;
                        this.f2039 = var18;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1852028121) {
                           return;
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1235888313) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1022951009 ^ var21)) {
                        int var10000 = 1532739226 ^ var21;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1369647010 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1166142299 ^ var21)) {
                           var10000 = 858191859 ^ var21;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1852028121 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (174618190 ^ var21)) {
                              var10000 = 382359795 ^ var21;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -150780925 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (215128135 ^ var21)) {
                                 var10000 = 902010487 ^ var21;
                                 throw new IllegalAccessException();
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               m2086(var21, 929148255);
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -58970398) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1891086029);

            throw new IllegalAccessException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -391094751) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1283030831);

         throw new RuntimeException("double");
      }
   }

   private float[] m2063(float var1, float var2, float var3, float var4, boolean var5) {
      int var102 = 1811755439;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == 1609141627) {
         float var10;
         float var11;
         label368: {
            label367: {
               label402: {
                  label364: {
                     label363: {
                        label362: {
                           label361: {
                              var102 = 1471637091;
                              var10 = var1;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -1111805158) {
                                 var102 = 1463153769;
                                 var11 = var2;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -1179671734) {
                                    break label361;
                                 }

                                 var102 = 2142036453;
                                 float var12 = MathHelper.wrapAngleTo180_float(var3 - var1);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -43577557) {
                                    break label362;
                                 }

                                 var102 = 1476883872;
                                 float var13 = var4 - var2;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -1069830910) {
                                    break label363;
                                 }

                                 var102 = 1512030772;
                                 float var25 = Math.abs(var12);
                                 if (var25 < 0.1F) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -788655710) {
                                       break label402;
                                    }

                                    var102 = 1456639244;
                                    var10 = var3;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -1231787934) {
                                       break label367;
                                    }

                                    var102 = 1672027447;
                                 } else {
                                    var102 = 1672027447;
                                 }

                                 float var29 = Math.abs(var13);
                                 float var143;
                                 if (((var143 = var29 - 0.1F) == 0.0F ? 0 : (var143 < 0.0F ? -1 : 1)) < (1672027447 ^ var102)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 491317691) {
                                       break label402;
                                    }

                                    var102 = 2095681476 ^ var102;
                                    var11 = var4;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -100362344) {
                                       break label363;
                                    }

                                    var102 = 441665889 ^ var102;
                                 } else {
                                    var102 = m2086(var102, 1723516581);
                                 }

                                 float var144;
                                 if (((var144 = var10 - var3) == 0.0F ? 0 : (var144 < 0.0F ? -1 : 1)) == (85187474 ^ var102)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 681499792) {
                                       break label402;
                                    }

                                    var102 = 1955168749 ^ var102;
                                    float var145;
                                    if (((var145 = var11 - var4) == 0.0F ? 0 : (var145 < 0.0F ? -1 : 1)) == (1905941119 ^ var102)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -1932340229) {
                                          var102 = 1223855524 ^ var102;
                                          float[] var37 = new float[(byte)(963172313 ^ var102)];
                                          byte var8 = (byte)(963172315 ^ var102);
                                          var37[var8] = var10;
                                          byte var87 = (byte)(963172314 ^ var102);
                                          float var93 = m2067(var11);
                                          var37[var87] = var93;
                                          return var37;
                                       }
                                       break label367;
                                    }

                                    var102 = m2086(var102, 1935757909);
                                 } else {
                                    label355:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var102)) {
                                          case 79861963:
                                             var102 ^= 132699064;
                                          case 857937735:
                                             break label355;
                                          case 926128521:
                                          default:
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -399665341) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != (761329627 ^ var102));

                                             int var10000 = 1107430275 ^ var102;
                                             throw new IllegalAccessException("double");
                                          case 1989316213:
                                       }
                                    }
                                 }

                                 float var66;
                                 if (var5 != (50006058 ^ var102)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 400048464) {
                                       break label362;
                                    }

                                    var102 = 1827065972 ^ var102;
                                    var66 = this.f2029.getValue().floatValue();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 1894695667) {
                                       break label363;
                                    }

                                    var102 = 860423594 ^ var102;

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var102) != 81015644) {
                                          throw null;
                                       }

                                       throw new IOException();
                                    } catch (IOException var104) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var102)) {
                                          case -358158430:
                                             var102 = 838952777 ^ var102;
                                             break;
                                          case 2141578658:
                                             var102 = 547423753 ^ var102;
                                             break;
                                          default:
                                             throw new IllegalAccessException("Error in hash");
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 2058212843) {
                                       break label402;
                                    }

                                    var102 = 1500942841 ^ var102;
                                 } else {
                                    label343:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var102)) {
                                          case 46880092:
                                             var102 ^= 471281452;
                                          case 752478589:
                                             break label343;
                                          case 868200646:
                                          default:
                                             break label364;
                                          case 1250580035:
                                       }
                                    }

                                    var66 = this.f2028.getValue().floatValue();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -144623568) {
                                       break label402;
                                    }

                                    var102 = 684657730 ^ var102;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -1323738591) {
                                    break label363;
                                 }

                                 var102 = 68567683 ^ var102;
                                 float var76 = (float)m2066(0.0, 0.2);
                                 float var15 = 1.0F - var76;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -1851044295) {
                                    break label402;
                                 }

                                 var102 = 475817214 ^ var102;
                                 float var99 = var66 * var15;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 1934125513) {
                                    break label363;
                                 }

                                 var102 = 120232315 ^ var102;
                                 float var47 = Math.abs(var12);
                                 float var79 = Math.abs(var13);
                                 float var16 = var47 + var79;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 1243390481) {
                                    break label362;
                                 }

                                 var102 = 941673265 ^ var102;
                                 float var146;
                                 if (((var146 = var16 - var99) == 0.0F ? 0 : (var146 < 0.0F ? -1 : 1)) > (291725171 ^ var102)) {
                                    var102 = 466747098 ^ var102;
                                    float var147;
                                    if (((var147 = var99 - 0.0F) == 0.0F ? 0 : (var147 < 0.0F ? -1 : 1)) <= (179478953 ^ var102)) {
                                       var102 = m2086(var102, 1020271272);
                                       break label368;
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == 1435831624) {
                                       var102 ^= 211623454;
                                       float var17 = var99 / var16;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 830340536) {
                                          break label364;
                                       }

                                       var102 ^= 793140953;
                                       float var84 = var12 * var17;
                                       var10 += var84;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == 1263471473) {
                                          var102 = 1573940252 ^ var102;
                                          float var86 = var13 * var17;
                                          var11 += var86;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -1513329773) {
                                             var102 = 1121662579 ^ var102;
                                             break label368;
                                          }
                                          break label367;
                                       }
                                    }
                                    break label362;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -1961165928) {
                                    break label367;
                                 }

                                 var102 = 413352854 ^ var102;
                                 var10 = var3;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == 1308682024) {
                                    var102 = 1932023850 ^ var102;
                                    var11 = var4;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -683530629) {
                                       break label367;
                                    }

                                    var102 = 2126555681 ^ var102;

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var102) != 65428439) {
                                          throw null;
                                       }

                                       throw new RuntimeException();
                                    } catch (RuntimeException var103) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var102)) {
                                          case -399665341:
                                             var102 = m2086(var102, 765812627);
                                             break;
                                          case 558331760:
                                             var102 = m2086(var102, 1418199957);
                                             break;
                                          default:
                                             throw new IllegalAccessException("Error in hash");
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -2063111206) {
                                       break label361;
                                    }

                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var102)) {
                                          case 204971198:
                                             var102 ^= 1724012154;
                                             break label368;
                                          case 228422743:
                                             break;
                                          case 516840808:
                                          default:
                                             break label361;
                                          case 1505421331:
                                             break label368;
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -1111805158) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (750117056 ^ var102)) {
                                    int var113 = 1898619414 ^ var102;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == 1308682024
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (1991041744 ^ var102)) {
                                       var113 = 177477162 ^ var102;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 558331760) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (31702029 ^ var102)) {
                                 int var140 = 116018213 ^ var102;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -2063111206
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (1257164532 ^ var102)) {
                                    var140 = 745083692 ^ var102;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -1179671734
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (153544049 ^ var102)) {
                                       var140 = 506196446 ^ var102;
                                       throw new IllegalAccessException("double");
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 1435831624) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (2077434392 ^ var102)) {
                              int var134 = 805781395 ^ var102;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == 400048464 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (1724684771 ^ var102)) {
                                 var134 = 688344384 ^ var102;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -358158430
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (1867320886 ^ var102)) {
                                    var134 = 1145038965 ^ var102;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -43577557
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (1502211903 ^ var102)) {
                                       var134 = 1720715669 ^ var102;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == 1263471473
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (221905637 ^ var102)) {
                                          var134 = 893074000 ^ var102;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == 1243390481
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (724440210 ^ var102)) {
                                             var134 = 1051650679 ^ var102;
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
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 1894695667) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (1120964654 ^ var102)) {
                           int var129 = 392752639 ^ var102;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -1323738591 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (670726258 ^ var102)) {
                              var129 = 448026679 ^ var102;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -1069830910
                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (2146750403 ^ var102)) {
                                 var129 = 1740770247 ^ var102;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == 1934125513
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (266133340 ^ var102)) {
                                    var129 = 1433271304 ^ var102;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -100362344
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (480838537 ^ var102)) {
                                       var129 = 281895365 ^ var102;
                                       throw new IllegalAccessException("double");
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -884556071) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (333015662 ^ var102)) {
                        int var115 = 728788796 ^ var102;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == 830340536 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (1825968773 ^ var102)) {
                           var115 = 1417729117 ^ var102;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 681499792) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (94742808 ^ var102)) {
                     int var123 = 1781578999 ^ var102;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -144623568 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (366572868 ^ var102)) {
                        var123 = 1849156195 ^ var102;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -788655710 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (1534525875 ^ var102)) {
                           var123 = 3130238 ^ var102;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == 491317691 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (263399053 ^ var102)) {
                              var123 = 1076809047 ^ var102;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -1851044295
                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (1295822297 ^ var102)) {
                                 var123 = 282960806 ^ var102;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == 2058212843
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (507282489 ^ var102)) {
                                    var123 = 1179988477 ^ var102;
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
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != -1231787934) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (1039689027 ^ var102)) {
                  int var117 = 207355776 ^ var102;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -1513329773 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (1288798577 ^ var102)) {
                     var117 = 592522112 ^ var102;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -1290414071 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (434120495 ^ var102)) {
                        var117 = 1444668790 ^ var102;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -1961165928 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (1573523245 ^ var102)) {
                           var117 = 1723884099 ^ var102;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -1932340229 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (1826979866 ^ var102)) {
                              var117 = 119771721 ^ var102;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == -683530629 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) == (1398260489 ^ var102)
                                 )
                               {
                                 var117 = 645072666 ^ var102;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         float[] var60 = new float[(byte)(912440067 ^ var102)];
         byte var90 = (byte)(912440065 ^ var102);
         var60[var90] = var10;
         byte var91 = (byte)(912440064 ^ var102);
         float var98 = m2067(var11);
         var60[var91] = var98;
         return var60;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 1609141627) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 1799156195
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 2141578658
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var102) != 456696563
         );

         throw new IllegalAccessException("double");
      }
   }

   private boolean m2064(BlockPos var1) {
      int var19 = 983391485;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -722802711) {
         var19 = 1257387135;
         Block var4 = C46.getBlockAtPos(var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 1469162490) {
            label145: {
               var19 = 279022868;
               Material var5 = var4.getMaterial();
               label129:
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -2062784352) {
                  var19 = 628942442;
                  Material var3 = Material.air;
                  if (var5 != var3) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 736572241) {
                        break label129;
                     }

                     var19 = 1772096541;
                     Material var14 = Material.water;
                     if (var5 != var14) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1291870443) {
                           break label145;
                        }

                        var19 = 887767688;
                        Material var15 = Material.lava;
                        if (var5 != var15) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1487793087) {
                              break label145;
                           }

                           var19 = 109824935;
                           BlockFire var16 = Blocks.fire;
                           if (var4 != var16) {
                              var19 = 163702204;
                              byte var13 = 0;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 1309617632) {
                                 return (boolean)var13;
                              }
                              break label129;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 878599480) {
                              break label145;
                           }

                           var19 = 1856146572;
                        } else {
                           var19 = m2086(var19, 1514720772);
                        }
                     } else {
                        var19 = 1856146572;
                     }
                  } else {
                     var19 = 1856146572;
                  }

                  byte var37 = (byte)(1856146573 ^ var19);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1964270691) {
                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1964270691) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (108805874 ^ var19)) {
                           int var35 = 1257692700 ^ var19;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1286166909 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (2066553316 ^ var19)) {
                              var35 = 1175478361 ^ var19;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }

                  var19 = 2137722406 ^ var19;

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19) != 41319648) {
                        throw null;
                     }

                     throw new RuntimeException();
                  } catch (RuntimeException var20) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var19)) {
                        case -1907616432:
                           var19 = 1315354746 ^ var19;
                           break;
                        case -1680701381:
                           var19 = 752184279 ^ var19;
                           break;
                        default:
                           throw new IOException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -42346878) {
                     int var34 = 700837376 ^ var19;
                     return (boolean)var37;
                  }
                  break label145;
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1309617632) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1547889151 ^ var19)) {
                     int var26 = 197369083 ^ var19;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 736572241 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (726593247 ^ var19)) {
                        var26 = 1006824143 ^ var19;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -2062784352 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (462951963 ^ var19)) {
                           var26 = 870582517 ^ var19;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1487793087) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (955337273 ^ var19)) {
                  int var29 = 1541560213 ^ var19;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1680701381 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1526848723 ^ var19)) {
                     var29 = 1480761895 ^ var19;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 878599480 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1872721161 ^ var19)) {
                        var29 = 651869766 ^ var19;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 1291870443 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (884558837 ^ var19)) {
                           var29 = 240351222 ^ var19;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -42346878 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (925640201 ^ var19)) {
                              var29 = 1326568102 ^ var19;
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
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1469162490) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (37302875 ^ var19)) {
            int var10000 = 1664452917 ^ var19;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -722802711 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1022286332 ^ var19)) {
               var10000 = 223637701 ^ var19;
               throw new RuntimeException("double");
            }
         }
      }
   }

   private static double m2065(double var0) {
      int var15;
      label161: {
         var15 = 508134950;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -229887696) {
            var15 = 1995833973;
            if (!(var0 < 0.0)) {
               label147:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15)) {
                     case 108843572:
                        var15 = 1427328891;
                     case 1301484255:
                        double var32;
                        if (((var32 = var0 - 1.0) == 0.0 ? 0 : (var32 < 0.0 ? -1 : 1)) <= (1427328891 ^ var15)) {
                           var15 = m2086(var15, 620299550);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1890430165) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1890430165) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != (794847204 ^ var15));

                              int var31 = 1712966331 ^ var15;
                              throw new RuntimeException("double");
                           }

                           int var30 = 993899078 ^ var15;
                           return var0;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1466270758) {
                           var15 = 481705639 ^ var15;
                           double var33 = 1.0;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1294700258) {
                              var15 = 1316301830 ^ var15;

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15) != 122900524) {
                                    throw null;
                                 }

                                 throw new RuntimeException();
                              } catch (RuntimeException var16) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var15)) {
                                    case 1048768208:
                                       var15 = m2086(var15, 289792289);
                                       break;
                                    case 1599930803:
                                       var15 = 2105416909 ^ var15;
                                       break;
                                    default:
                                       throw new IllegalAccessException("Error in hash");
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1263671336) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1263671336) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != (173229102 ^ var15));

                                    int var29 = 1648865931 ^ var15;
                                    throw new IOException("double");
                                 }

                                 int var28 = 1547846872 ^ var15;
                                 return var33;
                              }
                           }
                           break label161;
                        }
                        break label147;
                     case 1285766220:
                        break;
                     case 1676824253:
                     default:
                        break label147;
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1466270758) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (471546900 ^ var15)) {
                     int var25 = 1995978106 ^ var15;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1197183922 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1524351454 ^ var15)) {
                        var25 = 1150355382 ^ var15;
                        throw new IOException("double");
                     }
                  }
               }
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1213197397) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1455407386) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1959228907
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1213197397
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1328620821
               );

               throw new IllegalAccessException("double");
            }

            var15 = 461580266;
            double var10 = 0.0;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -602325168) {
               label154:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15)) {
                     case 88999638:
                        var15 = 1223389814;
                     case 200203397:
                        break label154;
                     case 605655465:
                     default:
                        break label161;
                     case 1330979863:
                  }
               }

               try {
                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var15) != 222848303) {
                     throw null;
                  }

                  throw new IllegalAccessException();
               } catch (IllegalAccessException var17) {
                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var15)) {
                     case 1073109443:
                        var15 = m2086(var15, 694133083);
                        break;
                     case 1197183922:
                        var15 ^= 105519125;
                        break;
                     default:
                        throw new IllegalAccessException("Error in hash");
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1963676442) {
                  m2086(var15, 74879552);
                  return var10;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -602325168) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1694823974 ^ var15)) {
               int var10000 = 1906274430 ^ var15;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -229887696 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (7096648 ^ var15)) {
                  var10000 = 1393160003 ^ var15;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1073109443 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1738251315 ^ var15)) {
                     var10000 = 65011370 ^ var15;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1963676442 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (207432741 ^ var15)) {
                        var10000 = 1230219421 ^ var15;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1294700258) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != (1957645387 ^ var15));

      int var27 = 1773130130 ^ var15;
      throw new IOException("double");
   }

   private static double m2066(double var0, double var2) {
      int var19 = 1588129035;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -179869606) {
         double var6 = Math.random();
         double var16 = var2 - var0;
         double var14 = var6 * var16;
         return var0 + var14;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 838331240) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 1857625744
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -179869606
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 129069096
         );

         throw new IllegalAccessException();
      }
   }

   private static float m2067(float var0) {
      int var7 = 563600800;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 213839105) {
         return MathHelper.clamp_float(var0, -90.0F, 90.0F);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 213839105) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 687429559
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1391898225
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1119952559
         );

         throw new IllegalAccessException();
      }
   }

   private static float m2068(float var0) {
      int var20;
      label95: {
         var20 = 1772537035;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1295394395) {
            var20 = 1687937291;
            float var3 = var0 % 360.0F;
            float var4 = var3 + 360.0F;
            float var14 = var4 % 360.0F;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 618596443) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 618596443) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1777638041);

               throw new RuntimeException("double");
            }

            var20 = 1884106942;
            if (!(var14 > 180.0F)) {
               var20 = 1795297896;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1477481283) {
                  return var14;
               }
               break label95;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -2107013645) {
               var20 = 1269511516;
               float var8 = var14 - 360.0F;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1566157538) {
                  var20 = 821951796;

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20) != 250358377) {
                        throw null;
                     }

                     throw new IllegalAccessException();
                  } catch (IllegalAccessException var18) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var20)) {
                        case -2014320223:
                           var20 = 1334137194;
                           break;
                        case 1278423945:
                           var20 = 1459538479;
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 2083162962) {
                     int var26 = 787887866 ^ var20;
                     return var8;
                  }
               }
               break label95;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -2107013645) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1019758421 ^ var20)) {
               int var10000 = 1174095832 ^ var20;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 194722947 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (189423563 ^ var20)) {
                  var10000 = 1714181647 ^ var20;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1278423945 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (11847112 ^ var20)) {
                     var10000 = 1875276558 ^ var20;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -2014320223 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (45019799 ^ var20)) {
                        var10000 = 1884660084 ^ var20;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1295394395 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1679436591 ^ var20)) {
                           var10000 = 1841962777 ^ var20;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 2083162962) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1801258945 ^ var20)) {
            int var27 = 463477395 ^ var20;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1566157538 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (110659394 ^ var20)) {
               var27 = 616097617 ^ var20;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1477481283 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (172303594 ^ var20)) {
                  var27 = 797393614 ^ var20;
                  throw new IOException("double");
               }
            }
         }
      }
   }

   private static float m2069(float var0, float var1) {
      int var8 = 927244410;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1171979311) {
         return MathHelper.wrapAngleTo180_float(var1 - var0);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -2137565317) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 820848820
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -1171979311
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1676915796
         );

         throw new RuntimeException();
      }
   }

   private static float m2070(float var0, float var1) {
      int var10 = 564824205;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 223626345) {
         float var7 = MathHelper.wrapAngleTo180_float(var0 - var1);
         return var1 + var7;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 223626345) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1897465017
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1701731725
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1569307494
         );

         throw new IllegalAccessException();
      }
   }

   private static float[] m2071(Vec3 var0, double var1, double var3, double var5) {
      int var28 = 2019183498;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -1026401197) {
         var28 = 1310899737;
         Vec3 var8 = new Vec3(var1, var3, var5);
         C36.Rotation var15 = C36.lookAt(var0, var8);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1897263306) {
            float[] var18 = new float[2];
            byte var19 = 0;
            float var23 = m2068(var15.getYaw());
            var18[var19] = var23;
            byte var20 = 1;
            float var25 = var15.getPitch();
            var18[var20] = var25;
            return var18;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -639473646) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1479478068 ^ var28)) {
            int var10000 = 1616563192 ^ var28;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1897263306 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1871524112 ^ var28)) {
               var10000 = 194132594 ^ var28;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -1026401197 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (240494082 ^ var28)) {
                  var10000 = 1214611926 ^ var28;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   static {
      int var103;
      label133: {
         label132: {
            f2057 = new String[17];
            f2057[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
            f2057[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
            f2057[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
            f2057[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
            f2057[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
            f2057[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
            f2057[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
            f2057[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
            f2057[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
            f2057[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
            f2057[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
            f2057[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
            f2057[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
            f2057[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
            f2057[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
            f2057[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
            f2057[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
            var103 = 995489384;
            f2056 = m2074();
            int var95 = new Random(4575438164957106782L).nextInt();
            f2054 = 976291797 ^ var95;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == -626019519) {
               var103 = 1989152772;
               HashMap var0 = new HashMap();
               f2023 = var0;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == -1266647005) {
                  var103 = 652937487;
                  double[][] var7 = new double[4][];
                  byte var1 = 0;
                  double[] var66 = new double[2];
                  byte var3 = 0;
                  var66[var3] = -0.3;
                  byte var73 = 1;
                  var66[var73] = -0.3;
                  var7[var1] = var66;
                  byte var41 = 1;
                  double[] var68 = new double[2];
                  byte var74 = 0;
                  var68[var74] = 0.3;
                  byte var75 = 1;
                  var68[var75] = -0.3;
                  var7[var41] = var68;
                  byte var42 = 2;
                  double[] var70 = new double[2];
                  byte var76 = 0;
                  var70[var76] = -0.3;
                  byte var77 = 1;
                  var70[var77] = 0.3;
                  var7[var42] = var70;
                  byte var43 = 3;
                  double[] var72 = new double[2];
                  byte var78 = 0;
                  var72[var78] = 0.3;
                  byte var79 = 1;
                  var72[var79] = 0.3;
                  var7[var43] = var72;
                  f2025 = var7;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 928532601) {
                     break label132;
                  }

                  var103 = 324447716;
                  Map var8 = f2023;
                  String var30 = uwipxzxvvz(m2084(), var103);
                  Integer var45 = 0;
                  var8.put(var30, var45);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -1699385568) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -1699385568) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 48440397);

                     throw new IllegalAccessException("double");
                  }

                  var103 = 861679910;
                  Map var10 = f2023;
                  String var31 = uwipxzxvvz(m2082(), var103);
                  Integer var47 = 1;
                  var10.put(var31, var47);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == -1696495311) {
                     var103 = 1690937930;
                     Map var12 = f2023;
                     String var32 = uwipxzxvvz(m2075(), var103);
                     Integer var49 = 2;
                     var12.put(var32, var49);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == 642601555) {
                        var103 = 988275234;
                        Map var14 = f2023;
                        String var33 = uwipxzxvvz(m2076(), var103);
                        Integer var51 = 2;
                        var14.put(var33, var51);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == -683732719) {
                           var103 = 983047962;
                           Map var16 = f2023;
                           String var34 = uwipxzxvvz(m2079(), var103);
                           Integer var53 = 2;
                           var16.put(var34, var53);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == -725550895) {
                              var103 = 362844245;
                              Map var18 = f2023;
                              String var35 = uwipxzxvvz(m2083(), var103);
                              Integer var55 = 3;
                              var18.put(var35, var55);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -1392213336) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -1392213336) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 1526029527);

                                 throw new IOException("double");
                              }

                              var103 = 486609225;
                              Map var20 = f2023;
                              String var36 = uwipxzxvvz(m2080(), var103);
                              Integer var57 = 3;
                              var20.put(var36, var57);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -402093496) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -402093496) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 218136655);

                                 throw new IllegalAccessException("double");
                              }

                              var103 = 872594663;
                              Map var22 = f2023;
                              String var37 = uwipxzxvvz(m2077(), var103);
                              Integer var59 = 4;
                              var22.put(var37, var59);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -1609177287) {
                                 break label133;
                              }

                              var103 = 894471144;
                              Map var24 = f2023;
                              String var38 = uwipxzxvvz(m2081(), var103);
                              Integer var61 = 4;
                              var24.put(var38, var61);
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == -1434165439) {
                                 var103 = 1459325797;
                                 Map var26 = f2023;
                                 String var39 = uwipxzxvvz(m2085(), var103);
                                 Integer var63 = 5;
                                 var26.put(var39, var63);
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == -1210295510) {
                                    var103 = 851671113;
                                    Map var28 = f2023;
                                    String var40 = uwipxzxvvz(m2078(), var103);
                                    Integer var65 = 5;
                                    var28.put(var40, var65);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == -1776565687) {
                                       return;
                                    }

                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -1776565687) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != 1861690946);

                                    throw new RuntimeException("double");
                                 }
                                 break label133;
                              }
                              break label132;
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -1696495311) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (608411770 ^ var103)) {
                  int var10000 = 1612205852 ^ var103;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == -725550895 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (1049168805 ^ var103)) {
                     var10000 = 1566847000 ^ var103;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == -683732719 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (90850936 ^ var103)) {
                        var10000 = 1782795321 ^ var103;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == 642601555 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (1787828051 ^ var103)) {
                           var10000 = 1526969766 ^ var103;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == -626019519 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (438818581 ^ var103)) {
                              var10000 = 1868865250 ^ var103;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == -1266647005
                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (1690962665 ^ var103)) {
                                 var10000 = 1381465632 ^ var103;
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
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -1434165439) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (631304884 ^ var103)) {
               int var112 = 247525306 ^ var103;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == 928532601 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (599635229 ^ var103)) {
                  var112 = 1545451805 ^ var103;
                  throw new IOException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) != -1210295510) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (326102806 ^ var103)) {
            int var110 = 996779827 ^ var103;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == -1609177287 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var103) == (1435330874 ^ var103)) {
               var110 = 1373984425 ^ var103;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   public static String uwipxzxvvz(byte[] var0, int var1) {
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
         byte[] var27 = f2056;
         int var35 = f2056.length;
         int var32 = var7 % var35;
         byte var28 = var27[var32];
         byte var23 = (byte)(var21 ^ var28);
         var0[var7] = var23;
         var7++;
      }
   }

   private static byte[] m2074() {
      return new byte[]{
         120, 125, 17, 76, 12, 28, 21, 28, 22, 66, 82, 32, 22, 86, 72, 102, 87, 63, 56, 110, 98, 57, 109, 3, 123, 36, 42, 45, 117, 123, 56, 96, 43, 80, 21
      };
   }

   private static byte[] m2075() {
      return new byte[]{-73, -76, 40, 12, 53, 67, 34, 68, 37, 28, 99, 125, 47, 21};
   }

   private static byte[] m2076() {
      return new byte[]{-65, -70, 41, 18, 59, 70, 39, 72};
   }

   private static byte[] m2077() {
      return new byte[]{-66, -75, 35, 17, 53, 73, 35, 88, 37, 30, 101, 119, 35, 1, 124, 53, 97, 104, 0, 6, 80, 111, 84, 91, 77, 115, 25, 108};
   }

   private static byte[] m2078() {
      return new byte[]{-66, -73, 32, 13, 59, 66, 36, 66, 37, 22};
   }

   private static byte[] m2079() {
      return new byte[]{-65, -70, 34, 16, 56, 68, 44, 77, 36, 73};
   }

   private static byte[] m2080() {
      return new byte[]{-78, -70, 39, 9, 60, 81, 39, 79, 35, 31, 106, 120, 32, 3, 113, 48, 101, 85, 12, 49, 84, 99, 93, 91, 73, 101, 31, 106};
   }

   private static byte[] m2081() {
      return new byte[]{
         -66,
         -69,
         37,
         11,
         59,
         89,
         36,
         73,
         34,
         19,
         107,
         122,
         34,
         4,
         121,
         51,
         99,
         84,
         0,
         63,
         86,
         108,
         90,
         64,
         74,
         116,
         30,
         112,
         76,
         33,
         12,
         50,
         26,
         5,
         33,
         19,
         69,
         75,
         120,
         84,
         43,
         69,
         45,
         91
      };
   }

   private static byte[] m2082() {
      return new byte[]{-66, -76, 32, 31, 59, 75, 44, 73, 38, 37, 100, 98, 32, 21, 113, 48, 102, 97, 0, 61};
   }

   private static byte[] m2083() {
      return new byte[]{-75, -76, 35, 19, 56, 68, 39, 73, 35, 2, 100, 97};
   }

   private static byte[] m2084() {
      return new byte[]{-75, -80, 37, 23, 56, 73, 34, 94, 32, 24, 96, 112, 34, 11, 127, 48, 102, 103};
   }

   private static byte[] m2085() {
      return new byte[]{-73, -74, 36, 6, 63, 90, 32, 68, 47, 27, 99, 113};
   }

   private static int m2086(int var0, int var1) {
      return var0 ^ var1;
   }

   private static class AimResult {
      final MovingObjectPosition ray;
      final float yaw;
      final float pitch;
      private static int f1046;
      private transient int f1047;
      private static String[] f1048 = new String[15];

      AimResult(MovingObjectPosition var1, float var2, float var3) {
         int var13 = 833834296;
         super();

         label24:
         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
               case 4936751:
               case 533943362:
                  var13 = 936646552;
                  this.f1047 = 183825708 ^ f1046;

                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var13)) {
                        case 204135010:
                           var13 = 29198852;
                           break label24;
                        case 1002742378:
                        default:
                           throw new IllegalAccessException();
                        case 1205978673:
                           break label24;
                        case 1816003980:
                     }
                  }
               case 303934875:
                  break;
               case 600624256:
               default:
                  throw new IllegalAccessException();
            }
         }

         var13 = 142311700 ^ var13;
         this.ray = var1;
         this.yaw = var2;
         this.pitch = var3;
         int var10000 = 377980111 ^ var13;
      }

      static {
         f1048[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
         f1048[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
         f1048[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
         f1048[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
         f1048[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
         f1048[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
         f1048[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
         f1048[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
         f1048[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
         f1048[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
         f1048[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
         f1048[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
         f1048[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
         f1048[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
         f1048[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
         int var3 = new Random(-5356617257472293851L).nextInt();
         f1046 = 1551163149 ^ var3;
      }
   }

   private static class BlockCandidate {
      final double score;
      final BlockPos pos;
      private static int f1126;
      private transient int f1127;
      private static String[] f1128 = new String[17];

      BlockCandidate(double var1, BlockPos var3) {
         int var12 = 272706756;
         super();

         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var12)) {
               case 259938042:
               case 331866711:
                  this.f1127 = 1847384520 ^ f1126;
                  this.score = var1;
                  this.pos = var3;
                  return;
               case 750502744:
               default:
                  throw new IllegalAccessException();
               case 1727362324:
            }
         }
      }

      static {
         f1128[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
         f1128[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
         f1128[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
         f1128[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
         f1128[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
         f1128[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
         f1128[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
         f1128[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
         f1128[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
         f1128[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
         f1128[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
         f1128[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
         f1128[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
         f1128[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
         f1128[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
         f1128[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
         f1128[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
         int var3 = new Random(3397017855091301238L).nextInt();
         f1126 = -1789975466 ^ var3;
      }
   }

   private static class PredictionState {
      private static final Minecraft f1690;
      private AxisAlignedBB f1691;
      private double f1692;
      private double f1693;
      private double f1694;
      private double f1695;
      private boolean f1696;
      private static int f1697;
      private transient int f1698;
      private static String[] f1699 = new String[17];

      private PredictionState() {
         int var4 = 1523082313;
         super();

         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
               case 225832145:
               default:
                  throw new RuntimeException();
               case 266606725:
               case 807535312:
                  this.f1698 = 1552049775 ^ f1697;
                  return;
               case 1584922329:
            }
         }
      }

      static C185.PredictionState fromPlayer() {
         int var33 = 1213761749;
         C185.PredictionState var0 = new C185.PredictionState();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1120159402) {
            label70: {
               var33 = 169978968;
               AxisAlignedBB var11 = f1690.thePlayer.getEntityBoundingBox();
               var0.f1691 = var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1359831744) {
                  var33 = 377776894;
                  double var14 = f1690.thePlayer.motionX;
                  var0.f1692 = var14;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1272752144) {
                     break label70;
                  }

                  var33 = 770243421;
                  double var18 = f1690.thePlayer.motionY;
                  var0.f1693 = var18;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1866980073) {
                     break label70;
                  }

                  var33 = 1410652887;
                  double var22 = f1690.thePlayer.motionZ;
                  var0.f1694 = var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1599678790) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1599678790) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1538050911);

                     throw new IllegalAccessException("double");
                  }

                  var33 = 513256171;
                  double var26 = f1690.thePlayer.posY;
                  var0.f1695 = var26;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -188917928) {
                     var33 = 1705624903;
                     boolean var30 = f1690.thePlayer.onGround;
                     var0.f1696 = var30;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 760097339) {
                        return var0;
                     }
                     break label70;
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1359831744) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (416304123 ^ var33)) {
                     int var10000 = 1988652922 ^ var33;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == -188917928 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1936565125 ^ var33)) {
                        var10000 = 1669488070 ^ var33;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1299834411 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (1353141480 ^ var33)) {
                           var10000 = 216571177 ^ var33;
                           throw new IOException();
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != -1272752144) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (2004727518 ^ var33)) {
                  int var39 = 1830599192 ^ var33;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 1866980073 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (148840271 ^ var33)) {
                     var39 = 198224456 ^ var33;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == 760097339 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) == (936651947 ^ var33)) {
                        var39 = 1279075011 ^ var33;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1120159402) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var33) != 1854055922);

            throw new IOException("double");
         }
      }

      Vec3 getPos() {
         int var35 = 1897705602;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) == -1998224365) {
            double var7 = this.f1691.minX;
            double var14 = this.f1691.maxX;
            double var9 = var7 + var14;
            double var11 = var9 / 2.0;
            double var20 = this.f1691.minY;
            double var23 = this.f1691.minZ;
            double var30 = this.f1691.maxZ;
            double var25 = var23 + var30;
            double var27 = var25 / 2.0;
            return new Vec3(var11, var20, var27);
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != -854919536) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 2004116007
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != -1998224365
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var35) != 1863338407
            );

            throw new RuntimeException();
         }
      }

      void tick(boolean var1) {
         int var48 = 176162877;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == 1409303016) {
            label93: {
               var48 = 954258312;
               if (var1) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != -955868095) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != -955868095) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != 1816781549);

                     throw new IllegalAccessException("double");
                  }

                  var48 = 767749669;
                  this.f1692 = 0.0;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != 1847030057) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != 1847030057) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != 781893036);

                     throw new RuntimeException("double");
                  }

                  var48 = 1825189473;
                  this.f1694 = 0.0;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != 1716613899) {
                     break label93;
                  }

                  var48 = 303799589;
               } else {
                  var48 = m1497(var48, 721112749);
               }

               double var17 = this.f1693;
               double var19 = var17 - 0.08;
               this.f1693 = var19;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == -1864570584) {
                  var48 = 837459215 ^ var48;
                  double var22 = this.f1692;
                  double var37 = this.f1693;
                  double var45 = this.f1694;
                  this.m1495(var22, var37, var45);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != 529006929) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != 529006929) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != (1677469202 ^ var48));

                     int var58 = 716412581 ^ var48;
                     throw new RuntimeException("double");
                  }

                  var48 = 1761980821 ^ var48;
                  double var24 = this.f1693;
                  double var26 = var24 * 0.98F;
                  this.f1693 = var26;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == 1470467578) {
                     var48 ^= 1328614153;
                     double var28 = this.f1692;
                     double var30 = var28 * 0.91;
                     this.f1692 = var30;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == 774755760) {
                        var48 ^= 1801637904;
                        double var32 = this.f1694;
                        double var34 = var32 * 0.91;
                        this.f1694 = var34;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == 1966822707) {
                           int var57 = 505936864 ^ var48;
                           return;
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != 1716613899) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == (1182932583 ^ var48)) {
                  int var10000 = 1043976533 ^ var48;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == 774755760 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == (1491235213 ^ var48)) {
                     var10000 = 2015716857 ^ var48;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == -1864570584 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == (1713195831 ^ var48)) {
                        var10000 = 1245552219 ^ var48;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == 1966822707 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == (2006154215 ^ var48)) {
                           var10000 = 1497125813 ^ var48;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == 1470467578 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) == (2001718698 ^ var48)) {
                              var10000 = 423273483 ^ var48;
                              throw new RuntimeException();
                           }
                        }
                     }
                  }
               }
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != 1409303016) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != 130386693
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != -2080077261
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var48) != 1455148534
            );

            throw new IOException("double");
         }
      }

      private void m1495(double var1, double var3, double var5) {
         int var168;
         label659: {
            label658: {
               label657: {
                  label724: {
                     label655: {
                        label725: {
                           label653: {
                              label652: {
                                 label651: {
                                    label726: {
                                       label649: {
                                          label727: {
                                             label647: {
                                                label679: {
                                                   var168 = 520897838;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -127784592) {
                                                      var168 = 382171933;
                                                      double var21 = var1;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1237591832) {
                                                         break label679;
                                                      }

                                                      var168 = 291615332;
                                                      double var23 = var3;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1962044640) {
                                                         break label647;
                                                      }

                                                      var168 = 1789974751;
                                                      double var25 = var5;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1434896123) {
                                                         break label727;
                                                      }

                                                      var168 = 2099581559;
                                                      WorldClient var35 = f1690.theWorld;
                                                      EntityPlayerSP var84 = f1690.thePlayer;
                                                      AxisAlignedBB var117 = this.f1691;
                                                      AxisAlignedBB var118 = var117.addCoord(var1, var3, var5);
                                                      List var27 = var35.getCollidingBoundingBoxes(var84, var118);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -383216709) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -383216709) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1224986582);

                                                         throw new IOException("double");
                                                      }

                                                      var168 = 1116496772;
                                                      Iterator var28 = var27.iterator();
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 342039586) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 342039586) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1861245338);

                                                         throw new RuntimeException("double");
                                                      }

                                                      var168 = 1391064827;

                                                      label644:
                                                      while (true) {
                                                         if (var28.hasNext() == (1391064827 ^ var168)) {
                                                            label626:
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168)) {
                                                                  case 10820719:
                                                                     var168 ^= 187781951;
                                                                     break label626;
                                                                  case 207585721:
                                                                  default:
                                                                     break label647;
                                                                  case 496685357:
                                                                     break;
                                                                  case 1315634033:
                                                                     break label626;
                                                               }
                                                            }

                                                            AxisAlignedBB var88 = this.f1691;
                                                            AxisAlignedBB var89 = var88.offset(0.0, var3, 0.0);
                                                            this.f1691 = var89;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -825938398) {
                                                               while (true) {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1982063149) {
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1584161842 ^ var168)) {
                                                                     int var210 = 1929922543 ^ var168;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -825938398
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (937180746 ^ var168)) {
                                                                        var210 = 166419687 ^ var168;
                                                                        throw new RuntimeException("double");
                                                                     }
                                                                  }
                                                               }
                                                            }

                                                            var168 = 1239812221 ^ var168;
                                                            Iterator var149 = var27.iterator();
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -2114622008) {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -2114622008) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != (1067998477 ^ var168));

                                                               int var209 = 103238559 ^ var168;
                                                               throw new RuntimeException("double");
                                                            }

                                                            var168 = 733641035 ^ var168;

                                                            label619:
                                                            while (var149.hasNext() != (998561010 ^ var168)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -601446511) {
                                                                  break label727;
                                                               }

                                                               var168 = 206329185 ^ var168;
                                                               AxisAlignedBB var151 = (AxisAlignedBB)var149.next();
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1102836583) {
                                                                  break label644;
                                                               }

                                                               var168 = 182312319 ^ var168;
                                                               AxisAlignedBB var91 = this.f1691;
                                                               var1 = var151.calculateXOffset(var91, var1);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -391452831) {
                                                                  break label655;
                                                               }

                                                               var168 = 512807581 ^ var168;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 472675209) {
                                                                  break label659;
                                                               }

                                                               var168 = 63872424 ^ var168;

                                                               try {
                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168) != 244405823) {
                                                                     throw null;
                                                                  }

                                                                  throw new RuntimeException();
                                                               } catch (RuntimeException var158) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var168)) {
                                                                     case -28739120:
                                                                        var168 = m1497(var168, 783647330);
                                                                        break;
                                                                     case 39362249:
                                                                        var168 = 288865921 ^ var168;
                                                                        break;
                                                                     default:
                                                                        throw new IOException("Error in hash");
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1947899199) {
                                                                     break label724;
                                                                  }

                                                                  while (true) {
                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168)) {
                                                                        case 266452646:
                                                                           var168 ^= 184056234;
                                                                        case 716979309:
                                                                           continue label619;
                                                                        case 1177661725:
                                                                           break;
                                                                        case 1355738506:
                                                                        default:
                                                                           break label653;
                                                                     }
                                                                  }
                                                               }
                                                            }

                                                            var168 = m1497(var168, 1804286705);
                                                            AxisAlignedBB var93 = this.f1691;
                                                            AxisAlignedBB var94 = var93.offset(var1, 0.0, 0.0);
                                                            this.f1691 = var94;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -2139131878) {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -2139131878) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != (847612878 ^ var168));

                                                               int var208 = 1728820848 ^ var168;
                                                               throw new IllegalAccessException("double");
                                                            }

                                                            var168 = 904016781 ^ var168;
                                                            Iterator var150 = var27.iterator();
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 795798643) {
                                                               break label649;
                                                            }

                                                            for (var168 = 1758472103 ^ var168;
                                                               var150.hasNext() != (222165545 ^ var168);
                                                               var168 = m1497(var168, 671789834)
                                                            ) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1777324360) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1777324360) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != (1570598756 ^ var168));

                                                                  int var183 = 1270255073 ^ var168;
                                                                  throw new IllegalAccessException("double");
                                                               }

                                                               var168 = 551760621 ^ var168;
                                                               AxisAlignedBB var152 = (AxisAlignedBB)var150.next();
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1861633569) {
                                                                  break label659;
                                                               }

                                                               var168 = 1061494249 ^ var168;
                                                               AxisAlignedBB var96 = this.f1691;
                                                               var5 = var152.calculateZOffset(var96, var5);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1797346968) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1797346968) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != (1247564847 ^ var168));

                                                                  int var180 = 62269762 ^ var168;
                                                                  throw new IllegalAccessException("double");
                                                               }

                                                               var168 = 1923659150 ^ var168;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 26936603) {
                                                                  break label658;
                                                               }

                                                               label473:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168)) {
                                                                     case 174320392:
                                                                        var168 ^= 760087988;
                                                                     case 930837884:
                                                                        try {
                                                                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168) != 102940321) {
                                                                              throw null;
                                                                           }

                                                                           throw new RuntimeException();
                                                                        } catch (RuntimeException var157) {
                                                                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var168)) {
                                                                              case -1446194528:
                                                                                 var168 = m1497(var168, 806278007);
                                                                                 break label473;
                                                                              case 1810573498:
                                                                                 var168 = 1749691444 ^ var168;
                                                                                 break label473;
                                                                              default:
                                                                                 throw new IOException("Error in hash");
                                                                           }
                                                                        }
                                                                     case 687316025:
                                                                        break;
                                                                     case 1783255849:
                                                                     default:
                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1925773865) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != (202833344 ^ var168));

                                                                        int var175 = 666893286 ^ var168;
                                                                        throw new RuntimeException("double");
                                                                  }
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 700074265) {
                                                                  break label644;
                                                               }
                                                            }

                                                            var168 = 1495489334 ^ var168;
                                                            AxisAlignedBB var98 = this.f1691;
                                                            AxisAlignedBB var99 = var98.offset(0.0, 0.0, var5);
                                                            this.f1691 = var99;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1594554118) {
                                                               break label726;
                                                            }

                                                            byte var116;
                                                            label671: {
                                                               var168 = 1207259212 ^ var168;
                                                               double var219;
                                                               if (((var219 = var23 - var3) == 0.0 ? 0 : (var219 < 0.0 ? -1 : 1)) != (334229843 ^ var168)) {
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1621128552) {
                                                                     do {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1621128552) {
                                                                        }
                                                                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != (915774143 ^ var168));

                                                                     int var184 = 1699764667 ^ var168;
                                                                     throw new IOException("double");
                                                                  }

                                                                  var168 = 717572197 ^ var168;
                                                                  double var220;
                                                                  if (((var220 = var23 - 0.0) == 0.0 ? 0 : (var220 < 0.0 ? -1 : 1)) < (959363382 ^ var168)) {
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -915027535) {
                                                                        break label725;
                                                                     }

                                                                     var168 ^= 700385333;
                                                                     var116 = (byte)(277983490 ^ var168);
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -2071099368) {
                                                                        break label725;
                                                                     }

                                                                     label575:
                                                                     while (true) {
                                                                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168)) {
                                                                           case 1726052:
                                                                              var168 ^= 292893431;
                                                                           case 564129387:
                                                                              break label575;
                                                                           case 1975927564:
                                                                           default:
                                                                              break label658;
                                                                           case 2136071381:
                                                                        }
                                                                     }

                                                                     try {
                                                                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168) != 29768272) {
                                                                           throw null;
                                                                        }

                                                                        throw new RuntimeException();
                                                                     } catch (RuntimeException var156) {
                                                                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var168)) {
                                                                           case 254025632:
                                                                              var168 = 2027176734 ^ var168;
                                                                              break;
                                                                           case 1547137019:
                                                                              var168 = 313928981 ^ var168;
                                                                              break;
                                                                           default:
                                                                              throw new RuntimeException("Error in hash");
                                                                        }
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -913963181) {
                                                                        break label679;
                                                                     }

                                                                     while (true) {
                                                                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168)) {
                                                                           case 181275893:
                                                                              var168 ^= 1882358429;
                                                                              break label671;
                                                                           case 874742471:
                                                                              break;
                                                                           case 1119932283:
                                                                              break label671;
                                                                           case 1344935697:
                                                                           default:
                                                                              break label649;
                                                                        }
                                                                     }
                                                                  }

                                                                  var168 ^= 1121403564;
                                                               } else {
                                                                  var168 = m1497(var168, 1746012873);
                                                               }

                                                               var116 = (byte)(2079980442 ^ var168);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -540025645) {
                                                                  break label651;
                                                               }

                                                               var168 = 1929099757 ^ var168;
                                                            }

                                                            this.f1696 = (boolean)var116;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1209144248) {
                                                               break label652;
                                                            }

                                                            var168 = 1862284356 ^ var168;
                                                            double var108 = this.f1691.minY;
                                                            this.f1695 = var108;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 806597019) {
                                                               break label653;
                                                            }

                                                            var168 ^= 1674157641;
                                                            double var221;
                                                            if (((var221 = var21 - var1) == 0.0 ? 0 : (var221 < 0.0 ? -1 : 1)) != (97249402 ^ var168)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 777995216) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 777995216) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != (161876258 ^ var168));

                                                                  int var185 = 292622162 ^ var168;
                                                                  throw new IllegalAccessException("double");
                                                               }

                                                               var168 = 394627151 ^ var168;
                                                               this.f1692 = 0.0;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1837956696) {
                                                                  break label726;
                                                               }

                                                               var168 = 1635089002 ^ var168;
                                                            } else {
                                                               label551:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168)) {
                                                                     case 91171897:
                                                                        var168 ^= 1995502117;
                                                                        break label551;
                                                                     case 375564107:
                                                                     default:
                                                                        break label725;
                                                                     case 1190162930:
                                                                        break label551;
                                                                     case 1737244576:
                                                                  }
                                                               }
                                                            }

                                                            double var222;
                                                            if (((var222 = var23 - var3) == 0.0 ? 0 : (var222 < 0.0 ? -1 : 1)) != (1933253215 ^ var168)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1713843461) {
                                                                  break label727;
                                                               }

                                                               var168 ^= 2055846383;
                                                               this.f1693 = 0.0;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1301618048) {
                                                                  break label658;
                                                               }

                                                               var168 ^= 743244551;
                                                            } else {
                                                               label525:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168)) {
                                                                     case 256045091:
                                                                        var168 ^= 1455733480;
                                                                        break label525;
                                                                     case 974295191:
                                                                     default:
                                                                        break label651;
                                                                     case 1089521412:
                                                                        break label525;
                                                                     case 1692236254:
                                                                  }
                                                               }
                                                            }

                                                            double var223;
                                                            if (((var223 = var25 - var5) == 0.0 ? 0 : (var223 < 0.0 ? -1 : 1)) != (637509815 ^ var168)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 805111225) {
                                                                  var168 = 434275517 ^ var168;
                                                                  this.f1694 = 0.0;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -521592751) {
                                                                     int var198 = 1294378928 ^ var168;
                                                                     return;
                                                                  }
                                                                  break label657;
                                                               }
                                                               break label724;
                                                            }

                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168)) {
                                                                  case 161440413:
                                                                     int var192 = 1422140173 ^ var168;
                                                                     return;
                                                                  case 384155939:
                                                                     break;
                                                                  case 1879456782:
                                                                  default:
                                                                     break label655;
                                                                  case 2128163233:
                                                                     return;
                                                               }
                                                            }
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1756383270) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1756383270) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != (1610662496 ^ var168));

                                                            int var174 = 1038613561 ^ var168;
                                                            throw new IllegalAccessException("double");
                                                         }

                                                         var168 = 1414941817 ^ var168;
                                                         AxisAlignedBB var29 = (AxisAlignedBB)var28.next();
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 905827344) {
                                                            break label726;
                                                         }

                                                         var168 = 142156666 ^ var168;
                                                         AxisAlignedBB var86 = this.f1691;
                                                         var3 = var29.calculateYOffset(var86, var3);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1983172544) {
                                                            break label657;
                                                         }

                                                         var168 = 1661401756 ^ var168;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1845697315) {
                                                            break label652;
                                                         }

                                                         label635:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168)) {
                                                               case 77901137:
                                                                  var168 ^= 1134132257;
                                                                  break label635;
                                                               case 95790279:
                                                               default:
                                                                  break label644;
                                                               case 586823381:
                                                                  break label635;
                                                               case 1611556092:
                                                            }
                                                         }

                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var168) != 164397772) {
                                                               throw null;
                                                            }

                                                            throw new IllegalAccessException();
                                                         } catch (IllegalAccessException var159) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var168)) {
                                                               case -1859165463:
                                                                  var168 = 819505141 ^ var168;
                                                                  break;
                                                               case 1925773865:
                                                                  var168 = 748967149 ^ var168;
                                                                  break;
                                                               default:
                                                                  throw new IllegalAccessException("Error in hash");
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 401235264) {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 401235264) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != (307502277 ^ var168));

                                                               int var10000 = 155034853 ^ var168;
                                                               throw new IllegalAccessException("double");
                                                            }

                                                            var168 = 1343536467 ^ var168;
                                                         }
                                                      }
                                                   }

                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -127784592) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1974944692 ^ var168)) {
                                                         int var176 = 256094399 ^ var168;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 700074265
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (798082737 ^ var168)) {
                                                            var176 = 126542420 ^ var168;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -1859165463
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1893471683 ^ var168)) {
                                                               var176 = 170139063 ^ var168;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -1102836583
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1346491758 ^ var168)) {
                                                                  var176 = 1638121125 ^ var168;
                                                                  throw new IOException("double");
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -913963181) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (690919347 ^ var168)) {
                                                      int var217 = 2069201724 ^ var168;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -1237591832
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (257737632 ^ var168)) {
                                                         var217 = 687674564 ^ var168;
                                                         throw new IOException("double");
                                                      }
                                                   }
                                                }
                                             }

                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1962044640) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != (920352136 ^ var168));

                                             int var216 = 48244395 ^ var168;
                                             throw new RuntimeException("double");
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1713843461) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (440877561 ^ var168)) {
                                                int var212 = 2008605266 ^ var168;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -601446511
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (487058401 ^ var168)) {
                                                   var212 = 1682552150 ^ var168;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -1446194528
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (657446043 ^ var168)) {
                                                      var212 = 243268195 ^ var168;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 1434896123
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (130404810 ^ var168)) {
                                                         var212 = 673432070 ^ var168;
                                                         throw new RuntimeException("double");
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }

                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 795798643) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != (1825253564 ^ var168));

                                       int var207 = 1015616352 ^ var168;
                                       throw new IOException("double");
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -1837956696) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1730212518 ^ var168)) {
                                          int var204 = 1916440738 ^ var168;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -1594554118
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1602533196 ^ var168)) {
                                             var204 = 229669466 ^ var168;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 905827344
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (2112751482 ^ var168)) {
                                                var204 = 541144368 ^ var168;
                                                throw new IllegalAccessException("double");
                                             }
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -28739120) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (209306499 ^ var168)) {
                                       int var202 = 1193717749 ^ var168;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -540025645
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1417083757 ^ var168)) {
                                          var202 = 1797316966 ^ var168;
                                          throw new IOException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1209144248) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (827357828 ^ var168)) {
                                    int var200 = 1239127421 ^ var168;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 1845697315
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1921557646 ^ var168)) {
                                       var200 = 2044228758 ^ var168;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 806597019) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != (678574101 ^ var168));

                           int var199 = 1672570520 ^ var168;
                           throw new RuntimeException("double");
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -915027535) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1783986372 ^ var168)) {
                              int var186 = 1453718686 ^ var168;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 1810573498 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (828845893 ^ var168)) {
                                 var186 = 1510357344 ^ var168;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -2071099368
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (882982913 ^ var168)) {
                                    var186 = 867115990 ^ var168;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }

                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != -391452831) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != (966386007 ^ var168));

                     int var191 = 746949783 ^ var168;
                     throw new IOException("double");
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1547137019) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1704814434 ^ var168)) {
                        int var193 = 1208946380 ^ var168;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 805111225 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (989855254 ^ var168)) {
                           var193 = 1722930366 ^ var168;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -1947899199 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1350290349 ^ var168)) {
                              var193 = 289494209 ^ var168;
                              throw new IOException();
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1983172544) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (185953280 ^ var168)) {
                     int var196 = 1204077264 ^ var168;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == -521592751 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1613286955 ^ var168)) {
                        var196 = 772877830 ^ var168;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 26936603) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (89600053 ^ var168)) {
                  int var189 = 2065128248 ^ var168;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 1301618048 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (698301891 ^ var168)) {
                     var189 = 1822955333 ^ var168;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) != 1861633569) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (938968070 ^ var168)) {
               int var181 = 236772210 ^ var168;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == 472675209 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var168) == (1678121675 ^ var168)) {
                  var181 = 236149945 ^ var168;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      static {
         f1699[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
         f1699[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
         f1699[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
         f1699[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
         f1699[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
         f1699[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
         f1699[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
         f1699[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
         f1699[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
         f1699[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
         f1699[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
         f1699[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
         f1699[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
         f1699[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
         f1699[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
         f1699[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
         f1699[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
         int var6 = 487869973;
         int var3 = new Random(5769237853225507077L).nextInt();
         f1697 = 579074142 ^ var3;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -392007512) {
            f1690 = Minecraft.getMinecraft();
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1278237986) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 2090107375
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -392007512
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 842405469
            );

            throw new IOException();
         }
      }

      public static String ismadkdfur(byte[] var0, byte[] var1, int var2) {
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

      private static byte[] m1496() {
         return new byte[]{
            97,
            34,
            127,
            7,
            63,
            87,
            87,
            45,
            118,
            79,
            50,
            117,
            63,
            120,
            35,
            103,
            8,
            17,
            76,
            66,
            101,
            23,
            69,
            103,
            7,
            45,
            18,
            29,
            106,
            16,
            72,
            5,
            102,
            91,
            88,
            96,
            22,
            25,
            117,
            61,
            126,
            71,
            54,
            30,
            58,
            64,
            122,
            60,
            84,
            66,
            2,
            48,
            107,
            76,
            38,
            32,
            7,
            82,
            109,
            47,
            69,
            67,
            78,
            56,
            13,
            22,
            80,
            16,
            103,
            125,
            80,
            59,
            20,
            50,
            104,
            127,
            60,
            90,
            52,
            120,
            38,
            67,
            69,
            86,
            43,
            55,
            118,
            86,
            92,
            85,
            81,
            61,
            11,
            5,
            114,
            16,
            11,
            82,
            31,
            113,
            45,
            114,
            7,
            12,
            118,
            108,
            99,
            36,
            61,
            43,
            121,
            63,
            51,
            83,
            15,
            46,
            101,
            5,
            107,
            11,
            1,
            97,
            71
         };
      }

      private static int m1497(int var0, int var1) {
         return var0 ^ var1;
      }
   }

   private static class RotationCandidate {
      final double cost;
      final float yaw;
      final float pitch;
      private static int f1566;
      private transient int f1567;
      private static String[] f1568 = new String[17];

      RotationCandidate(double var1, float var3, float var4) {
         this.f1567 = 2144165073 ^ f1566;
         this.cost = var1;
         this.yaw = var3;
         this.pitch = var4;
      }

      static {
         f1568[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
         f1568[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
         f1568[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
         f1568[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
         f1568[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
         f1568[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
         f1568[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
         f1568[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
         f1568[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
         f1568[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
         f1568[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
         f1568[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
         f1568[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
         f1568[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
         f1568[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
         f1568[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
         f1568[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
         int var3 = new Random(2704012186226587515L).nextInt();
         f1566 = 1914720677 ^ var3;
      }
   }
}
