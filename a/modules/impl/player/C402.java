package a.modules.impl.player;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.particle.EffectRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.potion.Potion;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C402 extends C72 {
   private final C311 f2503;
   public final C60 range;
   public final C60 speed;
   public final C52 ignoreVelocity;
   public final C295 throughWalls;
   public final C295 toolCheck;
   public final C295 whiteList;
   public final C295 swing;
   public final C52 moveFix;
   public final C52 showTarget;
   public final C52 showProgress;
   private BlockPos f2504;
   private int f2505;
   private float f2506;
   private boolean f2507;
   private int f2508;
   private boolean f2509;
   private boolean f2510;
   private boolean f2511;
   private S12PacketEntityVelocity f2512;
   private boolean f2513;
   private static int f2514;
   private transient int f2515;
   private static String f2516 = ByteBuffer.wrap(m2603()).asCharBuffer().toString();
   private static String[] f2517 = new String[19];

   public C402() {
      int var143 = 1938434235;
      C16 var3 = C16.PLAYER;
      super("BedAura", var3, "Automatically breaks enemy beds");

      label24:
      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var143)) {
            case 266067296:
            case 773334246:
               var143 = 1641442082;
               this.f2515 = 1008167334 ^ f2514;

               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var143)) {
                     case 227479111:
                        var143 = 495690772;
                     case 1370144206:
                        break label24;
                     case 1477854927:
                     default:
                        throw new IOException();
                     case 1984258972:
                  }
               }
            case 430414996:
            default:
               throw new IOException();
            case 1344557511:
         }
      }

      var143 = 1344334362 ^ var143;
      C311 var37 = new C311();
      this.f2503 = var37;
      var143 = 1809202182 ^ var143;
      C60 var38 = new C60("Range", 4.5, 6.0, 3.0, 0.1);
      this.range = var38;
      var143 = 1766435520 ^ var143;
      C60 var39 = new C60("Speed", 0.0, 100.0, 0.0, 1.0);
      this.speed = var39;
      var143 = 1957439869 ^ var143;
      String[] var110 = new String[]{"None", "Cancel", "Delay"};
      C52 var40 = new C52("Ignore Velocity", "None", var110);
      this.ignoreVelocity = var40;
      var143 = 1008500085 ^ var143;
      C295 var41 = new C295("Through Walls", false);
      this.throughWalls = var41;
      var143 = 84815781 ^ var143;
      C295 var42 = new C295("Tool Check", true);
      this.toolCheck = var42;
      var143 = 444330472 ^ var143;
      C295 var43 = new C295("Whitelist", true);
      this.whiteList = var43;
      var143 = 1049776763 ^ var143;
      C295 var44 = new C295("Swing", true);
      this.swing = var44;
      var143 = 1313788404 ^ var143;
      String[] var112 = new String[]{"None", "Silent", "Strict"};
      C52 var45 = new C52("Move Fix", "Silent", var112);
      this.moveFix = var45;
      var143 = 1899797951 ^ var143;
      String[] var114 = new String[]{"None", "Default"};
      C52 var46 = new C52("Show Target", "Default", var114);
      this.showTarget = var46;
      var143 = 782135836 ^ var143;
      String[] var116 = new String[]{"None", "Default"};
      C52 var47 = new C52("Show Progress", "Default", var116);
      this.showProgress = var47;
      var143 = 439096915 ^ var143;
      this.f2504 = null;
      var143 = 296833011 ^ var143;
      this.f2505 = 0;
      var143 = 2099435371 ^ var143;
      this.f2506 = 0.0F;
      var143 = 380787773 ^ var143;
      this.f2507 = false;
      var143 = 960320984 ^ var143;
      this.f2508 = -1;
      var143 = 241947742 ^ var143;
      this.f2509 = false;
      var143 = 503174393 ^ var143;
      this.f2510 = false;
      var143 = 1030580966 ^ var143;
      this.f2511 = false;
      var143 = 433466571 ^ var143;
      this.f2512 = null;
      var143 = 971648108 ^ var143;
      this.f2513 = false;
      var143 = 1141647716 ^ var143;
      C41[] var59 = new C41[10];
      C60 var91 = this.range;
      var59[0] = var91;
      C60 var93 = this.speed;
      var59[1] = var93;
      C52 var95 = this.ignoreVelocity;
      var59[2] = var95;
      C295 var97 = this.throughWalls;
      var59[3] = var97;
      C295 var99 = this.toolCheck;
      var59[4] = var99;
      C295 var101 = this.whiteList;
      var59[5] = var101;
      C295 var103 = this.swing;
      var59[6] = var103;
      C52 var105 = this.moveFix;
      var59[7] = var105;
      C52 var107 = this.showTarget;
      var59[8] = var107;
      C52 var109 = this.showProgress;
      var59[9] = var109;
      this.addSettings(var59);
      int var10000 = 1322078323 ^ var143;
   }

   public boolean isReady() {
      int var8;
      var8 = 1714754812;
      label113:
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 833136611) {
         var8 = 1761887276;
         if (this.f2504 != null) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1210196323) {
               break label113;
            }

            var8 = 1019258791;
            if (this.f2509) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -435864263) {
                  var8 = 1299381957;
                  byte var5 = 1;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1805121066) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1805121066) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 473677655);

                     throw new IllegalAccessException("double");
                  }

                  var8 = 1428845562;

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var8) != 84022686) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var9) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var8)) {
                        case -1454137390:
                           var8 = 440464706;
                           break;
                        case 1129583513:
                           var8 = m2604(var8, 841643825);
                           break;
                        default:
                           throw new IOException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -771249648) {
                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 335752144) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1285901034 ^ var8)) {
                              int var14 = 646249970 ^ var8;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -771249648 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1381349788 ^ var8)) {
                                 var14 = 220740127 ^ var8;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1454137390 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (399446424 ^ var8)) {
                                    var14 = 2032852916 ^ var8;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var8)) {
                           case 48087407:
                              int var13 = 415273016 ^ var8;
                              return (boolean)var5;
                           case 71242280:
                           default:
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 1129583513) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != (2077011571 ^ var8));

                              int var10000 = 967444556 ^ var8;
                              throw new RuntimeException("double");
                           case 228210249:
                              break;
                           case 1016811190:
                              return (boolean)var5;
                        }
                     }
                  }
               }
               break label113;
            }

            var8 = m2604(var8, 1325492227);
         } else {
            var8 = 1942081444;
         }

         byte var22 = (byte)(1942081444 ^ var8);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1643217629) {
            int var21 = 1900128990 ^ var8;
            return (boolean)var22;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != -435864263) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (413521635 ^ var8)) {
            int var17 = 642981589 ^ var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 833136611 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1503098142 ^ var8)) {
               var17 = 1279092845 ^ var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -1643217629 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (2052377522 ^ var8)) {
                  var17 = 1065263407 ^ var8;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1210196323 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (2058059843 ^ var8)) {
                     var17 = 158928837 ^ var8;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   public boolean isBreaking() {
      int var10;
      label111: {
         label118: {
            var10 = 852747472;
            label108:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1767954815) {
               var10 = 1528946570;
               if (this.f2504 != null) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -653329326) {
                     break label108;
                  }

                  var10 = 1870068811;
                  if (this.f2510) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 2075648603) {
                        break label111;
                     }

                     var10 = 2138041941;
                     byte var5 = 1;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -75533653) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -75533653) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 635650471);

                        throw new IllegalAccessException("double");
                     }

                     label97:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10)) {
                           case 115909291:
                              var10 = 983207259;
                              break label97;
                           case 148562675:
                           default:
                              break label111;
                           case 1805451096:
                              break label97;
                           case 1885308796:
                        }
                     }

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var10) != 25906042) {
                           throw null;
                        }

                        throw new IllegalAccessException();
                     } catch (IllegalAccessException var9) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var10)) {
                           case -1227619952:
                              var10 = m2604(var10, 1737051000);
                              break;
                           case -724276519:
                              var10 = 1271481873 ^ var10;
                              break;
                           default:
                              throw new IOException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1969333677) {
                        int var10000 = 246490149 ^ var10;
                        return (boolean)var5;
                     }
                     break label118;
                  }

                  var10 = m2604(var10, 752642478);
               } else {
                  var10 = m2604(var10, 411781743);
               }

               byte var19 = (byte)(1135252965 ^ var10);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 492089130) {
                  int var18 = 1011382922 ^ var10;
                  return (boolean)var19;
               }
               break label118;
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -653329326) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1457603263 ^ var10)) {
                  int var13 = 1831222070 ^ var10;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -724276519 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1905146990 ^ var10)) {
                     var13 = 1664081005 ^ var10;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1767954815 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1193194411 ^ var10)) {
                        var13 = 1047718836 ^ var10;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 492089130) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1212058915 ^ var10)) {
               int var16 = 1745561978 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1969333677 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1148535043 ^ var10)) {
                  var16 = 700907018 ^ var10;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 2075648603) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != (1548892627 ^ var10));

      int var12 = 321144446 ^ var10;
      throw new IOException("double");
   }

   private void m2576() {
      int var29;
      label116: {
         var29 = 1771781324;
         label107:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1289348707) {
            var29 = 1451681854;
            if (this.f2504 != null) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1271447054) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -1271447054) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 114545329);

                  throw new IOException("double");
               }

               var29 = 2054411904;
               WorldClient var7 = mc.theWorld;
               int var16 = mc.thePlayer.getEntityId();
               BlockPos var24 = this.f2504;
               byte var4 = -1;
               var7.sendBlockBreakProgress(var16, var24, var4);
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -744573949) {
                  break label107;
               }

               var29 = 4392655;
            } else {
               var29 = 4392655;
            }

            this.f2504 = null;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 35141240) {
               var29 ^= 121824997;
               byte var18 = (byte)(117563434 ^ var29);
               this.f2505 = var18;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 940507472) {
                  var29 = 184364304 ^ var29;
                  this.f2506 = 0.0F;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1877371344) {
                     break label116;
                  }

                  var29 = 1709417667 ^ var29;
                  byte var20 = (byte)(1746889209 ^ var29);
                  this.f2507 = (boolean)var20;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1090211787) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1090211787) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (305600805 ^ var29));

                     int var39 = 1296756745 ^ var29;
                     throw new RuntimeException("double");
                  }

                  var29 = 951607646 ^ var29;
                  byte var21 = (byte)(1353124007 ^ var29);
                  this.f2509 = (boolean)var21;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -2059909830) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != -2059909830) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != (1593228008 ^ var29));

                     int var38 = 200935257 ^ var29;
                     throw new RuntimeException("double");
                  }

                  var29 = 511366768 ^ var29;
                  byte var22 = (byte)(1323163351 ^ var29);
                  this.f2510 = (boolean)var22;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1995372218) {
                     break label116;
                  }

                  var29 = 1873279015 ^ var29;
                  byte var23 = (byte)(561653488 ^ var29);
                  this.f2511 = (boolean)var23;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 198260609) {
                     int var37 = 611772619 ^ var29;
                     return;
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 198260609) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (911753327 ^ var29)) {
               int var10000 = 804690060 ^ var29;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1289348707 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (920023242 ^ var29)) {
                  var10000 = 1340551791 ^ var29;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == -744573949 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1833700766 ^ var29)) {
                     var10000 = 733207197 ^ var29;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 677802456 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (184585937 ^ var29)) {
                        var10000 = 1019944098 ^ var29;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 35141240 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (491682985 ^ var29)) {
                           var10000 = 1561281963 ^ var29;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 940507472 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (1075183726 ^ var29)) {
                              var10000 = 1083276819 ^ var29;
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
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) != 1877371344) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (149944945 ^ var29)) {
            int var40 = 2033025347 ^ var29;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == 1995372218 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var29) == (287793992 ^ var29)) {
               var40 = 798536544 ^ var29;
               throw new IOException("double");
            }
         }
      }
   }

   private void m2577() {
      int var9 = 2052898522;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -756681005) {
         var9 = 2029820108;
         int var3 = this.f2508;
         byte var2 = -1;
         if (var3 != var2) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -941308317) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -941308317) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1009157112);

               throw new IllegalAccessException("double");
            }

            var9 = 78940301;
            C327.release(this);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 631522408) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 631522408) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1052436009);

               throw new RuntimeException("double");
            }

            var9 = 2072397627;
            byte var6 = -1;
            this.f2508 = var6;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -600688165) {
               return;
            }
         } else {
            label61:
            while (true) {
               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
                  case 174657783:
                  case 1155369824:
                     return;
                  case 359467714:
                  default:
                     break label61;
                  case 1377606708:
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -600688165) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1222283099 ^ var9)) {
               int var10000 = 1684810258 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 2128803499 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1131041318 ^ var9)) {
                  var10000 = 1083376455 ^ var9;
                  throw new IOException();
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -756681005) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 2046149419);

         throw new IOException("double");
      }
   }

   private float m2578() {
      int var21 = 1378346711;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -1858128198) {
         var21 = 263637223;
         if (this.f2504 != null) {
            m2604(var21, 660053768);
            float var11 = this.f2506;
            float var17 = this.speed.getValue().floatValue();
            float var18 = var17 / 100.0F;
            float var14 = 0.3F * var18;
            float var13 = 1.0F - var14;
            float var12 = var11 / var13;
            return Math.min(1.0F, var12);
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 2109097784) {
            return 0.0F;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 2109097784) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (383189981 ^ var21)) {
            int var10000 = 1609101879 ^ var21;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -1858128198 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (364717077 ^ var21)) {
               var10000 = 1285575800 ^ var21;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -2093167664 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (612049976 ^ var21)) {
                  var10000 = 1563995564 ^ var21;
                  throw new IOException();
               }
            }
         }
      }
   }

   private float m2579(Block var1, int var2, boolean var3) {
      int var90;
      label478: {
         label477: {
            label528: {
               label529: {
                  label480: {
                     float var9;
                     label530: {
                        label472: {
                           label471: {
                              label531: {
                                 var90 = 1844319023;
                                 label459:
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == 1869650299) {
                                    var90 = 1834544279;
                                    InventoryPlayer var12 = mc.thePlayer.inventory;
                                    ItemStack var8 = var12.getStackInSlot(var2);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1791452347) {
                                       break label531;
                                    }

                                    var90 = 741336829;
                                    float var57;
                                    if (var8 == null) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1635727337) {
                                          break label471;
                                       }

                                       var90 = 1697197165;
                                       var57 = 1.0F;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 692675435) {
                                          break label472;
                                       }

                                       var90 = 496912630;

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90) != 157462722) {
                                             throw null;
                                          }

                                          throw new RuntimeException();
                                       } catch (RuntimeException var94) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var90)) {
                                             case -319666256:
                                                var90 = m2604(var90, 1340557165);
                                                break;
                                             case 1994917995:
                                                var90 = m2604(var90, 1017384598);
                                                break;
                                             default:
                                                throw new RuntimeException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -1815577382) {
                                          break label471;
                                       }

                                       var90 ^= 630653174;
                                    } else {
                                       var90 = m2604(var90, 1019284661);
                                       Item var56 = var8.getItem();
                                       var57 = var56.getStrVsBlock(var8, var1);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -2022223296) {
                                          break label471;
                                       }

                                       var90 ^= 1728111909;
                                    }

                                    var9 = var57;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -1083147413) {
                                       break label471;
                                    }

                                    var90 = 376688919 ^ var90;
                                    float var140;
                                    if (((var140 = var57 - 1.0F) == 0.0F ? 0 : (var140 < 0.0F ? -1 : 1)) > (1637736058 ^ var90)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 216986579) {
                                          break label478;
                                       }

                                       var90 = 1920943060 ^ var90;
                                       int var18 = Enchantment.efficiency.effectId;
                                       int var10 = EnchantmentHelper.getEnchantmentLevel(var18, var8);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -1626018448) {
                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -806995704) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (150773436 ^ var90)) {
                                                int var10000 = 1805099785 ^ var90;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == -1626018448
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (2082442249 ^ var90)) {
                                                   var10000 = 1185199020 ^ var90;
                                                   throw new RuntimeException("double");
                                                }
                                             }
                                          }
                                       }

                                       var90 = 1343696807 ^ var90;
                                       if (var10 > (1140175369 ^ var90)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 531468362) {
                                             break label529;
                                          }

                                          var90 = 1150433870 ^ var90;
                                          int var61 = var10 * var10;
                                          byte var77 = (byte)(124225606 ^ var90);
                                          float var63 = var61 + var77;
                                          var9 = var57 + var63;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 993804856) {
                                             break label528;
                                          }

                                          var90 = 159330114 ^ var90;
                                       } else {
                                          var90 = m2604(var90, 1307383052);
                                       }
                                    } else {
                                       var90 ^= 1871018367;
                                    }

                                    EntityPlayerSP var24 = mc.thePlayer;
                                    Potion var64 = Potion.digSpeed;
                                    if (var24.isPotionActive(var64) != (236496645 ^ var90)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1891973160) {
                                          break label477;
                                       }

                                       var90 = 1425326405 ^ var90;
                                       EntityPlayerSP var79 = mc.thePlayer;
                                       Potion var7 = Potion.digSpeed;
                                       int var81 = var79.getActivePotionEffect(var7).getAmplifier();
                                       byte var86 = (byte)(1525442113 ^ var90);
                                       float var83 = var81 + var86;
                                       float var84 = var83 * 0.2F;
                                       float var66 = 1.0F + var84;
                                       var9 *= var66;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -681364990) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -681364990) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != (1311792617 ^ var90));

                                          int var110 = 2023991708 ^ var90;
                                          throw new IllegalAccessException("double");
                                       }

                                       var90 = 1535939804 ^ var90;
                                    } else {
                                       label466:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90)) {
                                             case 189779329:
                                                var90 ^= 259544473;
                                                break label466;
                                             case 899308198:
                                             default:
                                                break label459;
                                             case 1513893810:
                                                break label466;
                                             case 1701070958:
                                          }
                                       }
                                    }

                                    EntityPlayerSP var29 = mc.thePlayer;
                                    Potion var67 = Potion.digSlowdown;
                                    if (var29.isPotionActive(var67) != (23130780 ^ var90)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 185046240) {
                                          break label477;
                                       }

                                       var90 ^= 1253837525;
                                       EntityPlayerSP var32 = mc.thePlayer;
                                       Potion var68 = Potion.digSlowdown;
                                       int var34 = var32.getActivePotionEffect(var68).getAmplifier();
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34 ^ var90)) {
                                          case 50096845:
                                             label439:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90)) {
                                                   case 50096849:
                                                      var90 ^= 8266500;
                                                      break label439;
                                                   case 547142466:
                                                      break;
                                                   case 1266461649:
                                                   default:
                                                      break label480;
                                                   case 1908358301:
                                                      break label439;
                                                }
                                             }

                                             var9 *= 0.0027F;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1561778794) {
                                                break label531;
                                             }

                                             var90 = 816713741 ^ var90;

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90) != 241742528) {
                                                   throw null;
                                                }

                                                throw new RuntimeException();
                                             } catch (RuntimeException var92) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var90)) {
                                                   case -664380925:
                                                      var90 = 2001091625 ^ var90;
                                                      break;
                                                   case 1515881802:
                                                      var90 = 1191290816 ^ var90;
                                                      break;
                                                   default:
                                                      throw new IOException("Error in hash");
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1649916744) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1649916744) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != (339036076 ^ var90));

                                                   int var119 = 756746026 ^ var90;
                                                   throw new IllegalAccessException("double");
                                                }

                                                var90 = m2604(var90, 397101402);
                                                break;
                                             }
                                          case 50096849:
                                             label446:
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90)) {
                                                   case 50096849:
                                                      var90 ^= 780249952;
                                                      break label446;
                                                   case 385032676:
                                                      break;
                                                   case 835446802:
                                                      break label446;
                                                   case 1004062883:
                                                   default:
                                                      break label478;
                                                }
                                             }

                                             var9 *= 0.3F;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 720017739) {
                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 720017739) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1284554134 ^ var90)) {
                                                      int var117 = 1973890378 ^ var90;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == -664380925
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (867149210 ^ var90)) {
                                                         var117 = 1344607350 ^ var90;
                                                         throw new IllegalAccessException("double");
                                                      }
                                                   }
                                                }
                                             }

                                             var90 = 1982160241 ^ var90;

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90) != 95979698) {
                                                   throw null;
                                                }

                                                throw new IllegalAccessException();
                                             } catch (IllegalAccessException var93) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var90)) {
                                                   case -1681886528:
                                                      var90 = m2604(var90, 924157251);
                                                      break;
                                                   case -446080397:
                                                      var90 = 1489018965 ^ var90;
                                                      break;
                                                   default:
                                                      throw new IOException("Error in hash");
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 594303193) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 594303193) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != (1864794713 ^ var90));

                                                   int var116 = 1548160886 ^ var90;
                                                   throw new RuntimeException("double");
                                                }

                                                var90 = m2604(var90, 1066153256);
                                                break;
                                             }
                                          case 50096855:
                                             var90 = 221036286 ^ var90;
                                             var9 *= 0.09F;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 931280314) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 931280314) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != (1055411668 ^ var90));

                                                int var114 = 946973951 ^ var90;
                                                throw new IOException("double");
                                             }

                                             var90 = m2604(var90, 170683448);

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90) != 82501289) {
                                                   throw null;
                                                }

                                                throw new IllegalAccessException();
                                             } catch (IllegalAccessException var91) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var90)) {
                                                   case -2095946775:
                                                      var90 = 267474022 ^ var90;
                                                      break;
                                                   case 1726043258:
                                                      var90 = 1934570132 ^ var90;
                                                      break;
                                                   default:
                                                      throw new IllegalAccessException("Error in hash");
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -57098023) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -57098023) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != (1012686013 ^ var90));

                                                   int var113 = 1415490092 ^ var90;
                                                   throw new IOException("double");
                                                }

                                                var90 = 611493416 ^ var90;
                                                break;
                                             }
                                          default:
                                             var90 = m2604(var90, 1448916354);
                                             var9 *= 8.1E-4F;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -335385000) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -335385000) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != (1249460879 ^ var90));

                                                int var112 = 1625750861 ^ var90;
                                                throw new RuntimeException("double");
                                             }

                                             var90 = 107082744 ^ var90;
                                       }
                                    } else {
                                       label455:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90)) {
                                             case 21684754:
                                                var90 ^= 444681391;
                                                break label455;
                                             case 81279083:
                                                break;
                                             case 1093144210:
                                             default:
                                                break label472;
                                             case 1237404395:
                                                break label455;
                                          }
                                       }
                                    }

                                    EntityPlayerSP var38 = mc.thePlayer;
                                    Material var70 = Material.water;
                                    if (var38.isInsideOfMaterial(var70) == (467779123 ^ var90)) {
                                       var90 ^= 1010908259;
                                       break label530;
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -552734312) {
                                       break label480;
                                    }

                                    var90 ^= 469150455;
                                    if (EnchantmentHelper.getAquaAffinityModifier(mc.thePlayer) != (1512644 ^ var90)) {
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var90)) {
                                             case 1418080:
                                                var90 ^= 666343060;
                                                break label530;
                                             case 338092112:
                                                break;
                                             case 1340199182:
                                                break label530;
                                             case 1373354098:
                                             default:
                                                break label529;
                                          }
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == 12101152) {
                                       var90 = 264890377 ^ var90;
                                       var9 /= 5.0F;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 2130175592) {
                                          break label528;
                                       }

                                       var90 = 679378589 ^ var90;
                                       break label530;
                                    }
                                    break label531;
                                 }

                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1869650299) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != (1474818653 ^ var90));

                                 int var111 = 695429382 ^ var90;
                                 throw new IllegalAccessException("double");
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1561778794) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1497322850 ^ var90)) {
                                    int var137 = 734855893 ^ var90;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == 1791452347
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (171233592 ^ var90)) {
                                       var137 = 2027427534 ^ var90;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == 12101152
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1502548949 ^ var90)) {
                                          var137 = 875361369 ^ var90;
                                          throw new IOException("double");
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -1815577382) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (2140641455 ^ var90)) {
                                 int var133 = 704784733 ^ var90;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == -2022223296
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (2029826701 ^ var90)) {
                                    var133 = 1686949709 ^ var90;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == -1083147413
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (410426031 ^ var90)) {
                                       var133 = 1993461378 ^ var90;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == 1635727337
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (211494457 ^ var90)) {
                                          var133 = 310870707 ^ var90;
                                          throw new IOException();
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 692675435) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != (2086814065 ^ var90));

                        int var123 = 316520917 ^ var90;
                        throw new IllegalAccessException("double");
                     }

                     if (var3 == (664830544 ^ var90)) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1023677057) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1023677057) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != (1659472561 ^ var90));

                           int var132 = 1709365759 ^ var90;
                           throw new IOException("double");
                        }

                        var90 = 419320899 ^ var90;
                        var9 /= 5.0F;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -84496231) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -84496231) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != (41744911 ^ var90));

                           int var131 = 256315727 ^ var90;
                           throw new RuntimeException("double");
                        }

                        int var130 = 648155442 ^ var90;
                     } else {
                        m2604(var90, 1046234481);
                     }

                     return var9;
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != -552734312) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != (751930543 ^ var90));

                  int var129 = 69921076 ^ var90;
                  throw new IllegalAccessException("double");
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 531468362) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != (632137967 ^ var90));

               int var128 = 886702524 ^ var90;
               throw new IllegalAccessException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 1515881802) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (509495507 ^ var90)) {
                  int var124 = 1919642097 ^ var90;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == 2130175592 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1560938293 ^ var90)) {
                     var124 = 1421717955 ^ var90;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == -446080397 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (770588434 ^ var90)) {
                        var124 = 1696373387 ^ var90;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == 993804856 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (434237438 ^ var90)) {
                           var124 = 88506918 ^ var90;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 185046240) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (1522918763 ^ var90)) {
               int var120 = 767211888 ^ var90;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == 1891973160 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (745962130 ^ var90)) {
                  var120 = 2084713356 ^ var90;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == 1994917995 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) == (679528377 ^ var90)) {
                     var120 = 469297215 ^ var90;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != 216986579) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var90) != (1525222077 ^ var90));

      int var115 = 321443963 ^ var90;
      throw new RuntimeException("double");
   }

   private boolean m2580(Block var1, int var2) {
      int var20;
      label152: {
         label151: {
            var20 = 672548360;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1085419585) {
               var20 = 1033956871;
               if (var1.getMaterial().isToolNotRequired()) {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -318279623) {
                     return true;
                  }
               } else {
                  label155: {
                     var20 = 1632813396;
                     InventoryPlayer var10 = mc.thePlayer.inventory;
                     ItemStack var5 = var10.getStackInSlot(var2);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 177605283) {
                        break label151;
                     }

                     var20 = 995110451;
                     if (var5 != null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -629050983) {
                           break label152;
                        }

                        var20 = 1326092994;
                        if (var5.canHarvestBlock(var1)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 2018809362) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 2018809362) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 985824317);

                              throw new IllegalAccessException("double");
                           }

                           var20 = 1328675808;
                           byte var16 = 1;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 2039471874) {
                              break label152;
                           }

                           label131:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20)) {
                                 case 33344742:
                                    break label131;
                                 case 158373683:
                                    var20 = 885849722;
                                    break label131;
                                 case 291434749:
                                    break;
                                 case 1498933718:
                                 default:
                                    break label152;
                              }
                           }

                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20) != 105716160) {
                                 throw null;
                              }

                              throw new IOException();
                           } catch (IOException var21) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var20)) {
                                 case -1503136815:
                                    var20 ^= 180297332;
                                    break;
                                 case 845362731:
                                    var20 = m2604(var20, 1480558283);
                                    break;
                                 default:
                                    throw new IOException("Error in hash");
                              }
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -207683471) {
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20)) {
                                    case 151043176:
                                       int var23 = 927623053 ^ var20;
                                       return (boolean)var16;
                                    case 459475751:
                                       break;
                                    case 1316387780:
                                       return (boolean)var16;
                                    case 2116423089:
                                    default:
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 1238121496) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != (1761414732 ^ var20));

                                       int var10000 = 1352822606 ^ var20;
                                       throw new RuntimeException("double");
                                 }
                              }
                           }
                           break label155;
                        }

                        var20 = m2604(var20, 1837502075);
                     } else {
                        label145:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var20)) {
                              case 48980690:
                                 var20 = 579640505;
                              case 402671317:
                                 break label145;
                              case 808094238:
                              default:
                                 break label151;
                              case 1160072531:
                           }
                        }
                     }

                     byte var34 = (byte)(579640505 ^ var20);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 342156745) {
                        int var31 = 733289274 ^ var20;
                        return (boolean)var34;
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 342156745) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1508995176 ^ var20)) {
                  int var27 = 1047090181 ^ var20;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -318279623 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (2053862167 ^ var20)) {
                     var27 = 934283430 ^ var20;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -207683471 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (389934045 ^ var20)) {
                        var27 = 2022033337 ^ var20;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1085419585 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (667729627 ^ var20)) {
                           var27 = 988314135 ^ var20;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 845362731) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1247663686 ^ var20)) {
               int var32 = 105960611 ^ var20;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 177605283 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1334721348 ^ var20)) {
                  var32 = 2094078434 ^ var20;
                  throw new IOException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -629050983) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (521610982 ^ var20)) {
            int var24 = 424474284 ^ var20;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 2039471874 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1190821918 ^ var20)) {
               var24 = 1220614981 ^ var20;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == -1503136815 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (535219909 ^ var20)) {
                  var24 = 1905459881 ^ var20;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   private float m2581(IBlockState var1, int var2, boolean var3) {
      int var30;
      label201: {
         label200: {
            label199: {
               var30 = 1626498331;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 127084763) {
                  var30 = 326740430;
                  Block var8 = var1.getBlock();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1681043856) {
                     break label199;
                  }

                  var30 = 962661175;
                  float var9 = var8.getBlockHardness();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -888645191) {
                     break label200;
                  }

                  var30 = 354975266;
                  float var22;
                  if (this.m2580(var8, var2)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1455165168) {
                        break label200;
                     }

                     var30 = 879838243;
                     var22 = 30.0F;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1551228647) {
                        break label199;
                     }

                     var30 = m2604(var30, 2015661085);

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30) != 65437613) {
                           throw null;
                        }

                        throw new IllegalAccessException();
                     } catch (IllegalAccessException var32) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var30)) {
                           case 1556901537:
                              var30 = 1858186672 ^ var30;
                              break;
                           case 1655587314:
                              var30 = 151906394 ^ var30;
                              break;
                           default:
                              throw new IOException("Error in hash");
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 717292322) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 717292322) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != (1193700681 ^ var30));

                           int var10000 = 315376865 ^ var30;
                           throw new IOException("double");
                        }

                        var30 = m2604(var30, 524549698);
                     }
                  } else {
                     var30 = m2604(var30, 1205763199);
                     var22 = 100.0F;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1750068502) {
                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 634575049) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1251752402 ^ var30)) {
                              int var47 = 473358726 ^ var30;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -1750068502 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1032325370 ^ var30)) {
                                 var47 = 806573619 ^ var30;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -2034433494
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (2073333979 ^ var30)) {
                                    var47 = 137131807 ^ var30;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }

                     var30 = 149806203 ^ var30;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -790695630) {
                     break label200;
                  }

                  var30 = 1496926824 ^ var30;
                  float var56;
                  if (((var56 = var9 - 0.0F) == 0.0F ? 0 : (var56 < 0.0F ? -1 : 1)) < (52597838 ^ var30)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 420782704) {
                        break label201;
                     }

                     var30 ^= 101243846;
                     float var21 = 0.0F;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 693271616) {
                        break label201;
                     }

                     var30 = m2604(var30, 126604011);

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30) != 41386285) {
                           throw null;
                        }

                        throw new IllegalAccessException();
                     } catch (IllegalAccessException var31) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var30)) {
                           case -2034433494:
                              var30 = m2604(var30, 1715078896);
                              break;
                           case 353168152:
                              var30 = m2604(var30, 877411286);
                              break;
                           default:
                              throw new RuntimeException("Error in hash");
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -1217579607) {
                        m2604(var30, 307756460);
                        return var21;
                     }
                  } else {
                     label181:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var30)) {
                           case 49309739:
                              var30 ^= 1866978685;
                              break label181;
                           case 791884853:
                           default:
                              break label201;
                           case 873202660:
                              break;
                           case 2027290212:
                              break label181;
                        }
                     }

                     float var19 = this.m2579(var8, var2, var3);
                     float var20 = var19 / var9;
                     float var57 = var20 / var22;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1663699355) {
                        int var46 = 1222580778 ^ var30;
                        return var57;
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 127084763) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (704177175 ^ var30)) {
                     int var43 = 1308108558 ^ var30;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1663699355 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (707200075 ^ var30)) {
                        var43 = 1987389557 ^ var30;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -1217579607 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (676818421 ^ var30)) {
                           var43 = 1765657415 ^ var30;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -1551228647) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1072595304 ^ var30)) {
                  int var54 = 1897549833 ^ var30;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -1681043856 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (190668768 ^ var30)) {
                     var54 = 881028876 ^ var30;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != -888645191) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (303461205 ^ var30)) {
               int var50 = 1434219979 ^ var30;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -1455165168 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1597035621 ^ var30)) {
                  var50 = 266451768 ^ var30;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 1556901537 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (177905332 ^ var30)) {
                     var50 = 574964212 ^ var30;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == -790695630 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1473638474 ^ var30)) {
                        var50 = 1428945930 ^ var30;
                        throw new IOException();
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) != 1655587314) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (921743779 ^ var30)) {
            int var39 = 218460941 ^ var30;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 693271616 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1369755748 ^ var30)) {
               var39 = 1768272663 ^ var30;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 353168152 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (501074441 ^ var30)) {
                  var39 = 723877838 ^ var30;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == 420782704 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var30) == (1993953813 ^ var30)) {
                     var39 = 1170359784 ^ var30;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      }
   }

   private float m2582(BlockPos var1) {
      int var21 = 126062366;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1008498928) {
         var21 = 1370959463;
         WorldClient var8 = mc.theWorld;
         IBlockState var6 = var8.getBlockState(var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -1917226182) {
            var21 = 185686196;
            Block var15 = var6.getBlock();
            int var7 = this.m2583(var15);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1485489568) {
               boolean var18 = mc.thePlayer.onGround;
               return this.m2581(var6, var7, var18);
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1485489568) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 572951314);

            throw new RuntimeException("double");
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -1917226182) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (964483026 ^ var21)) {
            int var10000 = 414855917 ^ var21;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1008498928 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1442641377 ^ var21)) {
               var10000 = 2039275404 ^ var21;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 817736720 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1004164791 ^ var21)) {
                  var10000 = 1148024372 ^ var21;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   private int m2583(Block var1) {
      int var34;
      label190: {
         label202: {
            var34 = 978948722;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -758344815) {
               var34 = 1101076962;
               int var5 = mc.thePlayer.inventory.currentItem;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 218681106) {
                  var34 = 2094934799;
                  float var6 = -1.0F;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -420390789) {
                     break label202;
                  }

                  var34 = 1916315420;
                  int var7 = 0;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1849345821) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1849345821) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 498473120
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 479915769
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 824962520
                     );

                     throw new IOException("double");
                  }

                  var34 = 209125192;

                  label187:
                  while (true) {
                     byte var3 = (byte)(209125185 ^ var34);
                     if (var7 >= var3) {
                        m2604(var34, 1683245102);
                        return var5;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1673001536) {
                        break label190;
                     }

                     var34 ^= 1937034293;
                     InventoryPlayer var19 = mc.thePlayer.inventory;
                     ItemStack var8 = var19.getStackInSlot(var7);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -133063701) {
                        break label202;
                     }

                     var34 ^= 577201025;
                     if (var8 != null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -349534238) {
                           break label190;
                        }

                        var34 = 1590298513 ^ var34;
                        Item var23 = var8.getItem();
                        float var9 = var23.getStrVsBlock(var8, var1);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 494582632) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 494582632) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != (826096935 ^ var34));

                           int var42 = 1558301244 ^ var34;
                           throw new RuntimeException("double");
                        }

                        var34 = 423480673 ^ var34;
                        float var52;
                        if (((var52 = var9 - var6) == 0.0F ? 0 : (var52 < 0.0F ? -1 : 1)) > (445815308 ^ var34)) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -728444832) {
                              break label190;
                           }

                           var34 = 166339387 ^ var34;
                           var6 = var9;
                           var5 = var7;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1681536584) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1681536584) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != (2015854851 ^ var34));

                              int var41 = 1642741959 ^ var34;
                              throw new RuntimeException("double");
                           }

                           var34 = 1116419004 ^ var34;
                        } else {
                           label159:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34)) {
                                 case 58462437:
                                    var34 ^= 1264652423;
                                    break label159;
                                 case 316519622:
                                    break;
                                 case 826176403:
                                    break label159;
                                 case 1130058777:
                                 default:
                                    break label190;
                              }
                           }
                        }
                     } else {
                        label175:
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34)) {
                              case 83104141:
                                 var34 ^= 211212919;
                                 break label175;
                              case 695902506:
                                 break;
                              case 1262004886:
                              default:
                                 break label187;
                              case 1292600562:
                                 break label175;
                           }
                        }
                     }

                     var7 += 1374915210 ^ var34;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1885580198) {
                        break label202;
                     }

                     var34 = 1918949204 ^ var34;

                     try {
                        if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34) != 82683507) {
                           throw null;
                        }

                        throw new IOException();
                     } catch (IOException var35) {
                        switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var34)) {
                           case -1539495359:
                              var34 = 25186088 ^ var34;
                              break;
                           case 479915769:
                              var34 = 378845119 ^ var34;
                              break;
                           default:
                              throw new IOException("Error in hash");
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1472244991) {
                           break label190;
                        }

                        var34 ^= 963712296;
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 218681106) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (628680388 ^ var34)) {
                  int var10000 = 249050443 ^ var34;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -758344815 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (33185754 ^ var34)) {
                     var10000 = 1580610522 ^ var34;
                     throw new IOException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -133063701) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (582353513 ^ var34)) {
               int var49 = 1441072319 ^ var34;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1885580198 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1736929163 ^ var34)) {
                  var49 = 1975185889 ^ var34;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -420390789 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1775858471 ^ var34)) {
                     var49 = 1079632072 ^ var34;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -728444832) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (2128175619 ^ var34)) {
            int var43 = 342000060 ^ var34;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1091943219 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (12811637 ^ var34)) {
               var43 = 355320619 ^ var34;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1472244991 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1321219668 ^ var34)) {
                  var43 = 1504088453 ^ var34;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1539495359 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (139324995 ^ var34)) {
                     var43 = 2073720766 ^ var34;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -349534238 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (2147277385 ^ var34)) {
                        var43 = 553643687 ^ var34;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1673001536 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1042853685 ^ var34)) {
                           var43 = 1317564726 ^ var34;
                           throw new IllegalAccessException();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean m2584(Block var1) {
      int var32;
      label208: {
         label207: {
            label206: {
               label217: {
                  var32 = 563140772;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 210158881) {
                     var32 = 695274294;
                     Material var4 = var1.getMaterial();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1267227057) {
                        break label217;
                     }

                     var32 = 649817822;
                     Material var3 = Material.iron;
                     if (var4 != var3) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 903575281) {
                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 903575281) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 145351201);

                           throw new IllegalAccessException("double");
                        }

                        var32 = 704767990;
                        Material var24 = Material.anvil;
                        if (var4 != var24) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1343176625) {
                              break label206;
                           }

                           var32 = 1405704622;
                           Material var25 = Material.rock;
                           if (var4 != var25) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1639264910) {
                                 return true;
                              }
                              break label217;
                           }

                           var32 = 2101728681;
                        } else {
                           label199:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var32)) {
                                 case 15724283:
                                    break;
                                 case 23305069:
                                    var32 = 2101728681;
                                 case 320132919:
                                    break label199;
                                 case 546726045:
                                 default:
                                    break label208;
                              }
                           }
                        }
                     } else {
                        var32 = m2604(var32, 1543420791);
                     }

                     int var5 = (byte)(2101728681 ^ var32);
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -366039733) {
                        break label217;
                     }

                     var32 = 1930397600 ^ var32;

                     while (true) {
                        byte var26 = (byte)(239751680 ^ var32);
                        if (var5 >= var26) {
                           var32 = m2604(var32, 926148456);
                           return (boolean)((byte)(964277601 ^ var32));
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1918013512) {
                           break;
                        }

                        var32 = 30512431 ^ var32;
                        InventoryPlayer var17 = mc.thePlayer.inventory;
                        ItemStack var6 = var17.getStackInSlot(var5);
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 2094938416) {
                           break label206;
                        }

                        var32 ^= 437498123;
                        if (var6 != null) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1404849816) {
                              break label208;
                           }

                           var32 ^= 41754392;
                           if (var6.getItem() instanceof ItemPickaxe != (401959221 ^ var32)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1079293528) {
                                 var32 = 433932243 ^ var32;
                                 return (boolean)((byte)(237514471 ^ var32));
                              }
                              break label207;
                           }

                           label174:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var32)) {
                                 case 241921059:
                                    var32 ^= 896234919;
                                    break label174;
                                 case 922190802:
                                 default:
                                    break label217;
                                 case 1094071053:
                                    break;
                                 case 1954432998:
                                    break label174;
                              }
                           }
                        } else {
                           var32 = m2604(var32, 924215999);
                        }

                        var5 += 580787347 ^ var32;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 351331473) {
                           break label207;
                        }

                        var32 = 1016810743 ^ var32;

                        try {
                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var32) != 170546630) {
                              throw null;
                           }

                           throw new IOException();
                        } catch (IOException var31) {
                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var32)) {
                              case -1069076045:
                                 var32 = 1269132820 ^ var32;
                                 break;
                              case -265649368:
                                 var32 = 766040135 ^ var32;
                                 break;
                              default:
                                 throw new IllegalAccessException("Error in hash");
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1653849839) {
                              break label217;
                           }

                           var32 = 1038604843 ^ var32;
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 210158881) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (412839103 ^ var32)) {
                        int var42 = 2139077511 ^ var32;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 1918013512 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1995855215 ^ var32)) {
                           var42 = 1332870508 ^ var32;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1069076045) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (75734909 ^ var32)) {
                     int var44 = 237362786 ^ var32;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -265649368 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1792823796 ^ var32)) {
                        var44 = 780472150 ^ var32;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -875713783 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (890070128 ^ var32)) {
                           var44 = 978300645 ^ var32;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1639264910 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1282070492 ^ var32)) {
                              var44 = 601099516 ^ var32;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1653849839 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1691168779 ^ var32)) {
                                 var44 = 1651865440 ^ var32;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -366039733 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (540187144 ^ var32)) {
                                    var44 = 650180779 ^ var32;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 1900115760
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1120158761 ^ var32)) {
                                       var44 = 636879883 ^ var32;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 1267227057
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1603581330 ^ var32)) {
                                          var44 = 1788285781 ^ var32;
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

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != 1343176625) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1118483472 ^ var32)) {
                  int var40 = 456127142 ^ var32;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 2094938416 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1413282152 ^ var32)) {
                     var40 = 220184864 ^ var32;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -318150079) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1447214709 ^ var32)) {
               int var37 = 308322224 ^ var32;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == 351331473 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (721121309 ^ var32)) {
                  var37 = 1802773155 ^ var32;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == -1079293528 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) == (1954193691 ^ var32)) {
                     var37 = 868911793 ^ var32;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != -1404849816) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var32) != (677756928 ^ var32));

      int var10000 = 445968839 ^ var32;
      throw new RuntimeException("double");
   }

   private EnumFacing m2585(BlockPos var1) {
      int var183;
      label724: {
         label723: {
            label722: {
               label786: {
                  label720: {
                     label719: {
                        label718: {
                           label717: {
                              label716: {
                                 label715: {
                                    label714: {
                                       label713: {
                                          label712: {
                                             label745: {
                                                var183 = 649596771;
                                                label696:
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == 901806873) {
                                                   var183 = 1042619423;
                                                   double var5 = mc.thePlayer.posX;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -248979207) {
                                                      break label745;
                                                   }

                                                   var183 = 424886891;
                                                   double var38 = mc.thePlayer.posY;
                                                   double var135 = mc.thePlayer.getEyeHeight();
                                                   double var7 = var38 + var135;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -895872168) {
                                                      break label712;
                                                   }

                                                   var183 = 58082818;
                                                   double var9 = mc.thePlayer.posZ;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 464662544) {
                                                      break label713;
                                                   }

                                                   var183 = 1115037914;
                                                   double var48 = var1.getX();
                                                   double var11 = var48 + 0.5;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 330368722) {
                                                      break label714;
                                                   }

                                                   var183 = 283153771;
                                                   double var54 = var1.getY();
                                                   double var13 = var54 + 0.5;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -2029737128) {
                                                      break label712;
                                                   }

                                                   var183 = 1101732048;
                                                   double var60 = var1.getZ();
                                                   double var15 = var60 + 0.5;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 223921794) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 223921794) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 1110662657);

                                                      throw new RuntimeException("double");
                                                   }

                                                   var183 = 569578563;
                                                   double var17 = var5 - var11;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 261661209) {
                                                      break label715;
                                                   }

                                                   var183 = 1165279993;
                                                   double var19 = var7 - var13;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 732305354) {
                                                      break label716;
                                                   }

                                                   var183 = 971535214;
                                                   double var21 = var9 - var15;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -817652879) {
                                                      break label712;
                                                   }

                                                   var183 = 467866629;
                                                   double var23 = Math.abs(var17);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -552034264) {
                                                      break label717;
                                                   }

                                                   var183 = 682487718;
                                                   double var25 = Math.abs(var19);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 1164934449) {
                                                      break label718;
                                                   }

                                                   var183 = 151815664;
                                                   double var27 = Math.abs(var21);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 1214525312) {
                                                      break label719;
                                                   }

                                                   EnumFacing var165;
                                                   label730: {
                                                      var183 = 905088157;
                                                      if (var23 >= var25) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -1349229335) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -1349229335) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 1851346467);

                                                            throw new IOException("double");
                                                         }

                                                         var183 = 412652365;
                                                         if (var23 >= var27) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -993748376) {
                                                               break label724;
                                                            }

                                                            var183 = 1153733431;
                                                            EnumFacing var113;
                                                            if (var17 > 0.0) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 639932858) {
                                                                  break label724;
                                                               }

                                                               var183 = 730792864;
                                                               var113 = EnumFacing.EAST;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 1551375617) {
                                                                  break label714;
                                                               }

                                                               var183 = 1228373639;

                                                               try {
                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var183) != 232508434) {
                                                                     throw null;
                                                                  }

                                                                  throw new RuntimeException();
                                                               } catch (RuntimeException var173) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var183)) {
                                                                     case 768391755:
                                                                        var183 = 385580362;
                                                                        break;
                                                                     case 1237054522:
                                                                        var183 = 980784260;
                                                                        break;
                                                                     default:
                                                                        throw new IOException("Error in hash");
                                                                  }
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -743660511) {
                                                                  break label723;
                                                               }

                                                               var183 = m2604(var183, 1761905438);
                                                            } else {
                                                               var183 = m2604(var183, 1416349063);
                                                               var113 = EnumFacing.WEST;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -2055555712) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -2055555712) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != (1245657862 ^ var183));

                                                                  int var198 = 1472636967 ^ var183;
                                                                  throw new IOException("double");
                                                               }

                                                               var183 = 1138641194 ^ var183;
                                                            }

                                                            var165 = var113;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -1685521198) {
                                                               while (true) {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -1146892584) {
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (1059345523 ^ var183)) {
                                                                     int var10000 = 573630510 ^ var183;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == -1685521198
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (580451510 ^ var183)) {
                                                                        var10000 = 215459127 ^ var183;
                                                                        throw new RuntimeException("double");
                                                                     }
                                                                  }
                                                               }
                                                            }

                                                            var183 = 1242569860 ^ var183;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -888661776) {
                                                               break label716;
                                                            }

                                                            label652:
                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var183)) {
                                                                  case 19656555:
                                                                     var183 ^= 1759586395;
                                                                     break label652;
                                                                  case 643970381:
                                                                     break;
                                                                  case 708651956:
                                                                     break label652;
                                                                  case 1486282615:
                                                                  default:
                                                                     break label715;
                                                               }
                                                            }

                                                            try {
                                                               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var183) != 199762517) {
                                                                  throw null;
                                                               }

                                                               throw new IllegalAccessException();
                                                            } catch (IllegalAccessException var171) {
                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var183)) {
                                                                  case -1946068437:
                                                                     var183 = m2604(var183, 443908281);
                                                                     break;
                                                                  case -1749972792:
                                                                     var183 ^= 2030279397;
                                                                     break;
                                                                  default:
                                                                     throw new IllegalAccessException("Error in hash");
                                                               }
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 1605197795) {
                                                               break label786;
                                                            }

                                                            var183 = m2604(var183, 1965310985);
                                                            break label730;
                                                         }

                                                         var183 = m2604(var183, 582614612);
                                                      } else {
                                                         var183 = 975269145;
                                                      }

                                                      double var251;
                                                      if (((var251 = var25 - var23) == 0.0 ? 0 : (var251 < 0.0 ? -1 : 1)) >= (975269145 ^ var183)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -787781431) {
                                                            break label715;
                                                         }

                                                         var183 = 1988027987 ^ var183;
                                                         double var252;
                                                         if (((var252 = var25 - var27) == 0.0 ? 0 : (var252 < 0.0 ? -1 : 1)) >= (1281329994 ^ var183)) {
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 1660705362) {
                                                               break label696;
                                                            }

                                                            var183 = 546375368 ^ var183;
                                                            EnumFacing var123;
                                                            double var253;
                                                            if (((var253 = var19 - 0.0) == 0.0 ? 0 : (var253 < 0.0 ? -1 : 1)) > (1825475970 ^ var183)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 1718905875) {
                                                                  break label745;
                                                               }

                                                               var183 = 481050314 ^ var183;
                                                               var123 = EnumFacing.UP;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -2095736253) {
                                                                  break label713;
                                                               }

                                                               var183 = m2604(var183, 1067670155);

                                                               try {
                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var183) != 176683816) {
                                                                     throw null;
                                                                  }

                                                                  throw new RuntimeException();
                                                               } catch (RuntimeException var172) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var183)) {
                                                                     case -14164574:
                                                                        var183 = 519210128 ^ var183;
                                                                        break;
                                                                     case 2114932250:
                                                                        var183 = m2604(var183, 249009895);
                                                                        break;
                                                                     default:
                                                                        throw new RuntimeException("Error in hash");
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 146012450) {
                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 146012450) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (1272176370 ^ var183)) {
                                                                           int var206 = 1265200580 ^ var183;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == 768391755
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (1622221369 ^ var183)) {
                                                                              var206 = 610105909 ^ var183;
                                                                              throw new IllegalAccessException("double");
                                                                           }
                                                                        }
                                                                     }
                                                                  }

                                                                  var183 = 2032723182 ^ var183;
                                                               }
                                                            } else {
                                                               label689:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var183)) {
                                                                     case 47210213:
                                                                        var183 ^= 1448382266;
                                                                     case 1266603983:
                                                                        break label689;
                                                                     case 1521573073:
                                                                        break;
                                                                     case 1600256653:
                                                                     default:
                                                                        while (true) {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 443735747) {
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (123635045 ^ var183)) {
                                                                              int var202 = 2015757454 ^ var183;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == -1102002495
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (1355342337 ^ var183)) {
                                                                                 var202 = 297028113 ^ var183;
                                                                                 throw new RuntimeException("double");
                                                                              }
                                                                           }
                                                                        }
                                                                  }
                                                               }

                                                               var123 = EnumFacing.DOWN;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -724560447) {
                                                                  break label722;
                                                               }

                                                               var183 = 44341618 ^ var183;
                                                            }

                                                            var165 = var123;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -1040916911) {
                                                               break label716;
                                                            }

                                                            var183 = 948136773 ^ var183;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 99583096) {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 99583096) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != (1322144146 ^ var183));

                                                               int var205 = 1984291081 ^ var183;
                                                               throw new IOException("double");
                                                            }

                                                            var183 = 1011943819 ^ var183;

                                                            try {
                                                               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var183) != 101392027) {
                                                                  throw null;
                                                               }

                                                               throw new IllegalAccessException();
                                                            } catch (IllegalAccessException var170) {
                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var183)) {
                                                                  case -1838880509:
                                                                     var183 = m2604(var183, 1360242407);
                                                                     break;
                                                                  case -412628959:
                                                                     var183 = 531874499 ^ var183;
                                                                     break;
                                                                  default:
                                                                     throw new IllegalAccessException("Error in hash");
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 452582969) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 452582969) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != (229133890 ^ var183));

                                                                  int var204 = 1074043282 ^ var183;
                                                                  throw new IllegalAccessException("double");
                                                               }

                                                               var183 = 1032770610 ^ var183;
                                                               break label730;
                                                            }
                                                         }

                                                         var183 = 467458871 ^ var183;
                                                      } else {
                                                         var183 = m2604(var183, 1839349092);
                                                      }

                                                      EnumFacing var127;
                                                      double var254;
                                                      if (((var254 = var21 - 0.0) == 0.0 ? 0 : (var254 < 0.0 ? -1 : 1)) > (1468223613 ^ var183)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -1139112982) {
                                                            break label723;
                                                         }

                                                         var183 = 1435338077 ^ var183;
                                                         var127 = EnumFacing.SOUTH;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 276211968) {
                                                            break label718;
                                                         }

                                                         var183 = 1744260647 ^ var183;

                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var183) != 93583780) {
                                                               throw null;
                                                            }

                                                            throw new IOException();
                                                         } catch (IOException var169) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var183)) {
                                                               case -1146892584:
                                                                  var183 = 1242077621 ^ var183;
                                                                  break;
                                                               case 801953851:
                                                                  var183 = 948271977 ^ var183;
                                                                  break;
                                                               default:
                                                                  throw new RuntimeException("Error in hash");
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -337181838) {
                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -337181838) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != (290625210 ^ var183));

                                                               int var212 = 1025632024 ^ var183;
                                                               throw new RuntimeException("double");
                                                            }
                                                         }

                                                         label603:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var183)) {
                                                               case 86093737:
                                                                  var183 ^= 1699424124;
                                                               case 372295480:
                                                                  break label603;
                                                               case 1007160596:
                                                               default:
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 2114932250) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != (830938023 ^ var183));

                                                                  int var211 = 1904922239 ^ var183;
                                                                  throw new IOException("double");
                                                               case 1049803657:
                                                            }
                                                         }
                                                      } else {
                                                         var183 = 885104407 ^ var183;
                                                         var127 = EnumFacing.NORTH;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 437680979) {
                                                            break label717;
                                                         }

                                                         var183 = 1534396536 ^ var183;
                                                      }

                                                      var165 = var127;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -1044498287) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -1044498287) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != (417544262 ^ var183));

                                                         int var224 = 773840543 ^ var183;
                                                         throw new RuntimeException("double");
                                                      }

                                                      var183 = 652617959 ^ var183;
                                                   }

                                                   WorldClient var98 = mc.theWorld;
                                                   BlockPos var128 = var1.offset(var165);
                                                   if (var98.isAirBlock(var128) != (517074933 ^ var183)) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == -158367832) {
                                                         int var223 = 1454310490 ^ var183;
                                                         return var165;
                                                      }
                                                      break label722;
                                                   }

                                                   label639:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var183)) {
                                                         case 196533819:
                                                            var183 ^= 868907075;
                                                            break label639;
                                                         case 405452821:
                                                            break;
                                                         case 1268211243:
                                                            break label639;
                                                         case 1343971452:
                                                         default:
                                                            break label720;
                                                      }
                                                   }

                                                   EnumFacing[] var29 = EnumFacing.VALUES;
                                                   int var30 = var29.length;
                                                   int var31 = (byte)(756783030 ^ var183);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 1759296945) {
                                                      break label718;
                                                   }

                                                   var183 = 2104568989 ^ var183;

                                                   label632:
                                                   while (var31 < var30) {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -2091525798) {
                                                         break label786;
                                                      }

                                                      var183 = 1887961848 ^ var183;
                                                      EnumFacing var32 = var29[var31];
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 118869657) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 118869657) {
                                                            }
                                                         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != (576159022 ^ var183));

                                                         int var217 = 548298644 ^ var183;
                                                         throw new RuntimeException("double");
                                                      }

                                                      var183 = 787275537 ^ var183;
                                                      WorldClient var109 = mc.theWorld;
                                                      BlockPos var132 = var1.offset(var32);
                                                      if (var109.isAirBlock(var132) != (235824834 ^ var183)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == 1886598672) {
                                                            int var216 = 1832926490 ^ var183;
                                                            return var32;
                                                         }
                                                         break label716;
                                                      }

                                                      var183 = m2604(var183, 1137413319);
                                                      var31 += 1304816132 ^ var183;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 1848594474) {
                                                         break label720;
                                                      }

                                                      var183 = 2047865565 ^ var183;

                                                      try {
                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var183) != 202876904) {
                                                            throw null;
                                                         }

                                                         throw new RuntimeException();
                                                      } catch (RuntimeException var174) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var183)) {
                                                            case -1102002495:
                                                               var183 = 353013664 ^ var183;
                                                               break;
                                                            case -773494926:
                                                               var183 = 2029796246 ^ var183;
                                                               break;
                                                            default:
                                                               throw new RuntimeException("Error in hash");
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 369408961) {
                                                            break label719;
                                                         }

                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var183)) {
                                                               case 55904184:
                                                                  var183 ^= 1923755091;
                                                                  continue label632;
                                                               case 928437444:
                                                               default:
                                                                  break label716;
                                                               case 946777352:
                                                                  continue label632;
                                                               case 1453193376:
                                                            }
                                                         }
                                                      }
                                                   }

                                                   int var220 = 137280932 ^ var183;
                                                   return var165;
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 1660705362) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (2042630835 ^ var183)) {
                                                      int var208 = 561015848 ^ var183;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == -1946068437
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (121667160 ^ var183)) {
                                                         var208 = 316360761 ^ var183;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == 901806873
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (1879209091 ^ var183)) {
                                                            var208 = 2094624985 ^ var183;
                                                            throw new IllegalAccessException("double");
                                                         }
                                                      }
                                                   }
                                                }
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 1718905875) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (981209013 ^ var183)) {
                                                   int var249 = 193679569 ^ var183;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == -248979207
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (1065244209 ^ var183)) {
                                                      var249 = 404843836 ^ var183;
                                                      throw new RuntimeException("double");
                                                   }
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -2029737128) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (910381527 ^ var183)) {
                                                int var244 = 1216001509 ^ var183;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == -412628959
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (349505059 ^ var183)) {
                                                   var244 = 101152712 ^ var183;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == 1237054522
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (843534262 ^ var183)) {
                                                      var244 = 1194153027 ^ var183;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == -895872168
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (1790528039 ^ var183)) {
                                                         var244 = 144304978 ^ var183;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == -817652879
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (602716095 ^ var183)) {
                                                            var244 = 596979762 ^ var183;
                                                            throw new IllegalAccessException("double");
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 464662544) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (1403624010 ^ var183)) {
                                             int var242 = 2053425711 ^ var183;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == -2095736253
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (217956409 ^ var183)) {
                                                var242 = 1508800644 ^ var183;
                                                throw new RuntimeException("double");
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 1551375617) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (1359804290 ^ var183)) {
                                          int var240 = 1569325684 ^ var183;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == 330368722
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (1574076746 ^ var183)) {
                                             var240 = 325042812 ^ var183;
                                             throw new IOException("double");
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -787781431) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (949973965 ^ var183)) {
                                       int var238 = 1624289127 ^ var183;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == 261661209
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (600388130 ^ var183)) {
                                          var238 = 616375511 ^ var183;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -14164574) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (1108239167 ^ var183)) {
                                    int var232 = 1764132041 ^ var183;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == 732305354
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (1379656900 ^ var183)) {
                                       var232 = 1538873544 ^ var183;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == -888661776
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (861952225 ^ var183)) {
                                          var232 = 1567767274 ^ var183;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == -1040916911
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (2055653168 ^ var183)) {
                                             var232 = 2075322989 ^ var183;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == 1886598672
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (613708901 ^ var183)) {
                                                var232 = 1901942633 ^ var183;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == 1140284794
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (462974409 ^ var183)) {
                                                   var232 = 693087402 ^ var183;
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
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -552034264) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (1805648905 ^ var183)) {
                                 int var230 = 2014961685 ^ var183;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == 437680979
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (2055216659 ^ var183)) {
                                    var230 = 167537452 ^ var183;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 1759296945) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (859486242 ^ var183)) {
                              int var227 = 19051960 ^ var183;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == 276211968 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (1308028659 ^ var183)) {
                                 var227 = 1165199701 ^ var183;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == 1164934449
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (2133203389 ^ var183)) {
                                    var227 = 554095765 ^ var183;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 369408961) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (484762347 ^ var183)) {
                           int var225 = 711019648 ^ var183;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == 1214525312 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (736452856 ^ var183)) {
                              var225 = 1067356959 ^ var183;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != 1848594474) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != (655913474 ^ var183));

                  int var215 = 1740266900 ^ var183;
                  throw new IOException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -2091525798) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (1455441173 ^ var183)) {
                     int var218 = 1698883625 ^ var183;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == 1605197795 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (173676593 ^ var183)) {
                        var218 = 1587704484 ^ var183;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -158367832) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (625190829 ^ var183)) {
                  int var221 = 799607937 ^ var183;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == -724560447 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (1623778050 ^ var183)) {
                     var221 = 2013434925 ^ var183;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -743660511) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (1574383926 ^ var183)) {
               int var213 = 377210021 ^ var183;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == -1139112982 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (993236835 ^ var183)) {
                  var213 = 876614006 ^ var183;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) != -1038076806) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (1459291427 ^ var183)) {
            int var199 = 140370202 ^ var183;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == -993748376 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (684343151 ^ var183)) {
               var199 = 996645758 ^ var183;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == 639932858 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var183) == (1548561549 ^ var183)) {
                  var199 = 1486955496 ^ var183;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }
   }

   private boolean m2586(Block var1) {
      int var7 = 1835867953;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 1802041739) {
         return var1.getMaterial().isReplaceable();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1802041739) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1023223901
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 905877841
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 741513658
         );

         throw new IOException();
      }
   }

   private List<BlockPos> m2587(Vec3 var1, Vec3 var2, BlockPos var3, BlockPos var4) {
      int var98;
      label487: {
         label441: {
            label440: {
               label439: {
                  label438: {
                     label437: {
                        var98 = 1067993781;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == -45984343) {
                           var98 = 458698520;
                           ArrayList var5 = new ArrayList();
                           ArrayList var13 = var5;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != -625379136) {
                              break label437;
                           }

                           var98 = 1584509815;
                           HashSet var23 = new HashSet();
                           HashSet var14 = var23;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != -208823366) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != -208823366) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 424773650);

                              throw new IOException("double");
                           }

                           var98 = 452304109;
                           Vec3 var15 = var2.subtract(var1);
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != -676534424) {
                              break label437;
                           }

                           var98 = 1741758294;
                           double var16 = var15.lengthVector();
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == 1049164467) {
                              var98 = 1070096499;
                              if (var16 < 0.001) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == -29162599) {
                                    return var5;
                                 }

                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != -29162599) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 1865255959);

                                 throw new IllegalAccessException("double");
                              }

                              var98 = 1877898749;
                              Vec3 var18 = var15.normalize();
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 2138288107) {
                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 2138288107) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 1025182139);

                                 throw new RuntimeException("double");
                              }

                              var98 = 610151312;
                              Vec3 var19 = var1;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 586243201) {
                                 break label438;
                              }

                              var98 = 1952660716;
                              int var20 = 16;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == -1558583453) {
                                 var98 = 783848108;

                                 while (true) {
                                    int var37 = var20;
                                    var20 += -783848109 ^ var98;
                                    if (var37 <= (783848108 ^ var98)) {
                                       int var134 = 346216564 ^ var98;
                                       return var13;
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 1975817569) {
                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 1975817569) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (186721945 ^ var98)) {
                                             int var132 = 1201552451 ^ var98;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == 293883440
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (893404794 ^ var98)) {
                                                var132 = 568804213 ^ var98;
                                                throw new RuntimeException("double");
                                             }
                                          }
                                       }
                                    }

                                    var98 = 1642974906 ^ var98;
                                    WorldClient var39 = mc.theWorld;
                                    byte var8 = (byte)(1330994198 ^ var98);
                                    byte var9 = (byte)(1330994199 ^ var98);
                                    byte var10 = (byte)(1330994198 ^ var98);
                                    MovingObjectPosition var21 = var39.rayTraceBlocks(var19, var2, (boolean)var8, (boolean)var9, (boolean)var10);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 2058018994) {
                                       break label437;
                                    }

                                    var98 = 1218860101 ^ var98;
                                    if (var21 == null) {
                                       m2604(var98, 1038697099);
                                       return var13;
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 1066943128) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 1066943128) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != (387862197 ^ var98));

                                       int var131 = 144149811 ^ var98;
                                       throw new IOException("double");
                                    }

                                    var98 = 1402740799 ^ var98;
                                    MovingObjectPosition.MovingObjectType var43 = var21.typeOfHit;
                                    MovingObjectPosition.MovingObjectType var60 = MovingObjectPosition.MovingObjectType.BLOCK;
                                    if (var43 != var60) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != -1552333982) {
                                          break label439;
                                       }

                                       var98 = 861059422 ^ var98;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 971803027) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 971803027) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != (2021027132 ^ var98));

                                          int var127 = 2108668986 ^ var98;
                                          throw new RuntimeException("double");
                                       }

                                       var98 = 1695357172 ^ var98;

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var98) != 34439961) {
                                             throw null;
                                          }

                                          throw new RuntimeException();
                                       } catch (RuntimeException var89) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var98)) {
                                             case 293883440:
                                                var98 = m2604(var98, 737775284);
                                                break;
                                             case 1847358274:
                                                var98 = m2604(var98, 1678412058);
                                                break;
                                             default:
                                                throw new IllegalAccessException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == 1313356689) {
                                          int var126 = 332615082 ^ var98;
                                          return var13;
                                       }
                                       break label438;
                                    }

                                    label416:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var98)) {
                                          case 60230206:
                                             var98 ^= 1105509152;
                                          case 224083528:
                                             break label416;
                                          case 997547562:
                                             break;
                                          case 1894547325:
                                          default:
                                             break label438;
                                       }
                                    }

                                    BlockPos var22 = var21.getBlockPos();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != -1403217312) {
                                       break label439;
                                    }

                                    var98 = 1543221942 ^ var98;
                                    if (var22.equals(var3) != (1315971578 ^ var98)) {
                                       m2604(var98, 1953131298);
                                       return var13;
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 1937838034) {
                                       break label440;
                                    }

                                    var98 ^= 61166034;
                                    if (var22.equals(var4) != (1305833512 ^ var98)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == 1856733506) {
                                          var98 = 1789100069 ^ var98;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 1001881705) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 1001881705) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != (429604173 ^ var98));

                                             int var120 = 631722452 ^ var98;
                                             throw new RuntimeException("double");
                                          }

                                          var98 = m2604(var98, 364498420);

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var98) != 41007837) {
                                                throw null;
                                             }

                                             throw new IllegalAccessException();
                                          } catch (IllegalAccessException var88) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var98)) {
                                                case -1770393655:
                                                   var98 = 1857877552 ^ var98;
                                                   break;
                                                case 1338213906:
                                                   var98 = 361478923 ^ var98;
                                                   break;
                                                default:
                                                   throw new IOException("Error in hash");
                                             }
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == -476160438) {
                                             int var119 = 1718190353 ^ var98;
                                             return var13;
                                          }
                                          break label487;
                                       }
                                       break label440;
                                    }

                                    var98 = 778379206 ^ var98;
                                    if (var14.add(var22) == (1672507374 ^ var98)) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 495157107) {
                                          break label441;
                                       }

                                       var98 = 183018421 ^ var98;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == 1254515419) {
                                          var98 = m2604(var98, 383063506);

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var98) != 119712500) {
                                                throw null;
                                             }

                                             throw new IllegalAccessException();
                                          } catch (IllegalAccessException var87) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var98)) {
                                                case -59847605:
                                                   var98 = 1552773261 ^ var98;
                                                   break;
                                                case 478481986:
                                                   var98 = 1620052172 ^ var98;
                                                   break;
                                                default:
                                                   throw new IllegalAccessException("Error in hash");
                                             }
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == 402999329) {
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var98)) {
                                                   case 64054391:
                                                      int var113 = 421192668 ^ var98;
                                                      return var13;
                                                   case 358203915:
                                                      return var13;
                                                   case 1805378106:
                                                   default:
                                                      break label487;
                                                   case 1882016826:
                                                }
                                             }
                                          }
                                          break label440;
                                       }
                                       break label439;
                                    }

                                    label395:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var98)) {
                                          case 19250029:
                                             var98 ^= 503042561;
                                             break label395;
                                          case 545772490:
                                          default:
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != -1770393655) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != (909866799 ^ var98));

                                             int var110 = 410776647 ^ var98;
                                             throw new RuntimeException("double");
                                          case 1566385156:
                                             break;
                                          case 1884205759:
                                             break label395;
                                       }
                                    }

                                    var13.add(var22);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != -228724869) {
                                       break label441;
                                    }

                                    var98 = 595621353 ^ var98;
                                    Vec3 var56 = var21.hitVec;
                                    double var66 = var18.xCoord;
                                    double var68 = var66 * 1.001;
                                    double var74 = var18.yCoord;
                                    double var76 = var74 * 1.001;
                                    double var81 = var18.zCoord;
                                    double var83 = var81 * 1.001;
                                    var19 = var56.addVector(var68, var76, var83);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != -295813070) {
                                       break label487;
                                    }

                                    var98 ^= 469305667;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 831916586) {
                                       break label440;
                                    }

                                    var98 = 286478071 ^ var98;

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var98) != 147935561) {
                                          throw null;
                                       }

                                       throw new IOException();
                                    } catch (IOException var90) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var98)) {
                                          case -1190363758:
                                             var98 = 1845808468 ^ var98;
                                             break;
                                          case -260513896:
                                             var98 = 657086741 ^ var98;
                                             break;
                                          default:
                                             throw new IllegalAccessException("Error in hash");
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != -919988431) {
                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != -1190363758) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (420981753 ^ var98)) {
                                                int var111 = 1969822114 ^ var98;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == -919988431
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (1293968968 ^ var98)) {
                                                   var111 = 656054570 ^ var98;
                                                   throw new IOException("double");
                                                }
                                             }
                                          }
                                       }

                                       var98 = m2604(var98, 396218442);
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != -1558583453) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (1926106239 ^ var98)) {
                              int var10000 = 448576593 ^ var98;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == -791521599 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (89042484 ^ var98)) {
                                 var10000 = 1061657809 ^ var98;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == 1049164467 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (486647435 ^ var98)) {
                                    var10000 = 2131493540 ^ var98;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == -45984343
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (1016233542 ^ var98)) {
                                       var10000 = 1738573587 ^ var98;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != -625379136) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (526571501 ^ var98)) {
                           int var137 = 537694224 ^ var98;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == 2058018994 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (761367365 ^ var98)) {
                              var137 = 2070212906 ^ var98;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == -676534424 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (1397157347 ^ var98)) {
                                 var137 = 610212337 ^ var98;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 586243201) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (387036787 ^ var98)) {
                        int var135 = 1190191752 ^ var98;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == 1313356689 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (240690281 ^ var98)) {
                           var135 = 1566253619 ^ var98;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != -1552333982) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (1498192851 ^ var98)) {
                     int var128 = 1991442153 ^ var98;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == -1403217312 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (1570873943 ^ var98)) {
                        var128 = 807011800 ^ var98;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == 1254515419 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (1576074569 ^ var98)) {
                           var128 = 1604503535 ^ var98;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != -59847605) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (1569306640 ^ var98)) {
                  int var121 = 2139316911 ^ var98;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == 402999329 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (1095806662 ^ var98)) {
                     var121 = 639063047 ^ var98;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == 831916586 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (2073409740 ^ var98)) {
                        var121 = 1038646109 ^ var98;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == 1937838034 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (712771432 ^ var98)) {
                           var121 = 825294892 ^ var98;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == 1856733506 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (1243329326 ^ var98)) {
                              var121 = 1804814452 ^ var98;
                              throw new IllegalAccessException();
                           }
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != 1847358274) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (1192467769 ^ var98)) {
               int var114 = 1629597014 ^ var98;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == -228724869 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (907250142 ^ var98)) {
                  var114 = 701325579 ^ var98;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == 495157107 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (1983524766 ^ var98)) {
                     var114 = 810852138 ^ var98;
                     throw new IOException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) != -476160438) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (24608756 ^ var98)) {
            int var117 = 634437911 ^ var98;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == -295813070 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var98) == (37890605 ^ var98)) {
               var117 = 1515302607 ^ var98;
               throw new RuntimeException("double");
            }
         }
      }
   }

   private BlockPos m2588(BlockPos var1) {
      int var264;
      label744: {
         label743: {
            label742: {
               label741: {
                  label740: {
                     label739: {
                        label738: {
                           label737: {
                              label736: {
                                 label735: {
                                    label734: {
                                       label733: {
                                          label732: {
                                             label731: {
                                                label807: {
                                                   var264 = 1984329195;
                                                   label700:
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == -1305235621) {
                                                      var264 = 970679545;
                                                      WorldClient var33 = mc.theWorld;
                                                      IBlockState var12 = var33.getBlockState(var1);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -824498231) {
                                                         do {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 1750006146) {
                                                            }
                                                         } while (
                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 1490413551
                                                               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -824498231
                                                               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 689441862
                                                         );

                                                         throw new IllegalAccessException("double");
                                                      }

                                                      var264 = 1097744593;
                                                      if (!(var12.getBlock() instanceof BlockBed)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == 192022154) {
                                                            return null;
                                                         }
                                                         break label732;
                                                      }

                                                      var264 = m2604(var264, 1246382783);
                                                      PropertyEnum var103 = BlockBed.PART;
                                                      BlockBed.EnumPartType var13 = var12.getValue(var103);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 1495290736) {
                                                         break label807;
                                                      }

                                                      var264 = 528791699 ^ var264;
                                                      PropertyDirection var104 = BlockBed.FACING;
                                                      EnumFacing var14 = var12.getValue(var104);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -1526360088) {
                                                         break label731;
                                                      }

                                                      var264 = 1051794479 ^ var264;
                                                      BlockBed.EnumPartType var4 = BlockBed.EnumPartType.HEAD;
                                                      EnumFacing var106;
                                                      if (var13 == var4) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 1351448209) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 1351448209) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != (1078545212 ^ var264));

                                                            int var10000 = 359845921 ^ var264;
                                                            throw new IOException("double");
                                                         }

                                                         var264 = 1200543846 ^ var264;
                                                         var106 = var14.getOpposite();
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 1828435363) {
                                                            break label744;
                                                         }

                                                         var264 = 752754106 ^ var264;

                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var264) != 242155050) {
                                                               throw null;
                                                            }

                                                            throw new IOException();
                                                         } catch (IOException var255) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var264)) {
                                                               case 168515698:
                                                                  var264 = m2604(var264, 688310295);
                                                                  break;
                                                               case 1750006146:
                                                                  var264 = m2604(var264, 625900585);
                                                                  break;
                                                               default:
                                                                  throw new IOException("Error in hash");
                                                            }
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 1111300299) {
                                                            break label731;
                                                         }

                                                         var264 = m2604(var264, 254359133);
                                                      } else {
                                                         label695:
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var264)) {
                                                               case 25323687:
                                                                  var264 ^= 1672613267;
                                                               case 1507305960:
                                                                  var106 = var14;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 1293752842) {
                                                                     break label733;
                                                                  }

                                                                  var264 = 785200645 ^ var264;
                                                                  break label695;
                                                               case 606568872:
                                                               default:
                                                                  break label732;
                                                               case 1778862181:
                                                            }
                                                         }
                                                      }

                                                      BlockPos var15 = var1.offset(var106);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 997501475) {
                                                         break label807;
                                                      }

                                                      var264 = 1633082217 ^ var264;
                                                      Vec3 var47 = new Vec3;
                                                      double var126 = mc.thePlayer.posX;
                                                      double var163 = mc.thePlayer.posY;
                                                      EntityPlayerSP var198 = mc.thePlayer;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 834826600) {
                                                         break label734;
                                                      }

                                                      var264 = 446469852 ^ var264;
                                                      double var200 = var198.getEyeHeight();
                                                      double var165 = var163 + var200;
                                                      double var204 = mc.thePlayer.posZ;
                                                      var47.<init>(var126, var165, var204);
                                                      Vec3 var16 = var47;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -450443384) {
                                                         break label735;
                                                      }

                                                      var264 = 729147461 ^ var264;
                                                      double[][] var49 = new double[(byte)(936456370 ^ var264)][];
                                                      byte var128 = (byte)(936456372 ^ var264);
                                                      double[] var145 = new double[(byte)(936456375 ^ var264)];
                                                      byte var7 = (byte)(936456372 ^ var264);
                                                      var145[var7] = 0.5;
                                                      byte var177 = (byte)(936456373 ^ var264);
                                                      var145[var177] = 0.5;
                                                      byte var178 = (byte)(936456374 ^ var264);
                                                      var145[var178] = 0.5;
                                                      var49[var128] = var145;
                                                      byte var129 = (byte)(936456373 ^ var264);
                                                      double[] var147 = new double[(byte)(936456375 ^ var264)];
                                                      byte var179 = (byte)(936456372 ^ var264);
                                                      var147[var179] = 0.5;
                                                      byte var180 = (byte)(936456373 ^ var264);
                                                      var147[var180] = 0.55;
                                                      byte var181 = (byte)(936456374 ^ var264);
                                                      var147[var181] = 0.5;
                                                      var49[var129] = var147;
                                                      byte var130 = (byte)(936456374 ^ var264);
                                                      double[] var149 = new double[(byte)(936456375 ^ var264)];
                                                      byte var182 = (byte)(936456372 ^ var264);
                                                      var149[var182] = 0.05;
                                                      byte var183 = (byte)(936456373 ^ var264);
                                                      var149[var183] = 0.3;
                                                      byte var184 = (byte)(936456374 ^ var264);
                                                      var149[var184] = 0.5;
                                                      var49[var130] = var149;
                                                      byte var131 = (byte)(936456375 ^ var264);
                                                      double[] var151 = new double[(byte)(936456375 ^ var264)];
                                                      byte var185 = (byte)(936456372 ^ var264);
                                                      var151[var185] = 0.95;
                                                      byte var186 = (byte)(936456373 ^ var264);
                                                      var151[var186] = 0.3;
                                                      byte var187 = (byte)(936456374 ^ var264);
                                                      var151[var187] = 0.5;
                                                      var49[var131] = var151;
                                                      byte var132 = (byte)(936456368 ^ var264);
                                                      double[] var153 = new double[(byte)(936456375 ^ var264)];
                                                      byte var188 = (byte)(936456372 ^ var264);
                                                      var153[var188] = 0.5;
                                                      byte var189 = (byte)(936456373 ^ var264);
                                                      var153[var189] = 0.3;
                                                      byte var190 = (byte)(936456374 ^ var264);
                                                      var153[var190] = 0.05;
                                                      var49[var132] = var153;
                                                      byte var133 = (byte)(936456369 ^ var264);
                                                      double[] var155 = new double[(byte)(936456375 ^ var264)];
                                                      byte var191 = (byte)(936456372 ^ var264);
                                                      var155[var191] = 0.5;
                                                      byte var192 = (byte)(936456373 ^ var264);
                                                      var155[var192] = 0.3;
                                                      byte var193 = (byte)(936456374 ^ var264);
                                                      var155[var193] = 0.95;
                                                      var49[var133] = var155;
                                                      double[][] var17 = var49;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -1098283615) {
                                                         break label736;
                                                      }

                                                      var264 = 156721559 ^ var264;
                                                      BlockPos var18 = null;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -198014695) {
                                                         break label737;
                                                      }

                                                      var264 = 1494026231 ^ var264;
                                                      int var19 = 410298667 ^ var264;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 1012577955) {
                                                         break label738;
                                                      }

                                                      var264 = 442458376 ^ var264;
                                                      double var20 = Double.MAX_VALUE;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -291389725) {
                                                         break label739;
                                                      }

                                                      var264 = 623530475 ^ var264;
                                                      BlockPos[] var55 = new BlockPos[(byte)(1493067317 ^ var264)];
                                                      byte var134 = (byte)(1493067319 ^ var264);
                                                      var55[var134] = var1;
                                                      byte var135 = (byte)(1493067318 ^ var264);
                                                      var55[var135] = var15;
                                                      Iterator var22 = Arrays.asList(var55).iterator();
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -940363334) {
                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -940363334) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (333076496 ^ var264)) {
                                                               int var302 = 1294249100 ^ var264;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == 1738129587
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (545874148 ^ var264)) {
                                                                  var302 = 591320007 ^ var264;
                                                                  throw new RuntimeException("double");
                                                               }
                                                            }
                                                         }
                                                      }

                                                      var264 = 353124204 ^ var264;

                                                      label728:
                                                      while (var22.hasNext() != (1307728219 ^ var264)) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 1871891162) {
                                                            break label733;
                                                         }

                                                         var264 = 1057306449 ^ var264;
                                                         BlockPos var23 = (BlockPos)var22.next();
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -1749323693) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -1749323693) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != (883167069 ^ var264));

                                                            int var293 = 94756900 ^ var264;
                                                            throw new RuntimeException("double");
                                                         }

                                                         var264 = 1821299020 ^ var264;
                                                         double[][] var24 = var17;
                                                         int var25 = var17.length;
                                                         int var26 = (byte)(511295302 ^ var264);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -204604880) {
                                                            break label741;
                                                         }

                                                         var264 = 577686782 ^ var264;

                                                         label683:
                                                         while (true) {
                                                            if (var26 >= var25) {
                                                               var264 = m2604(var264, 1039907694);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 258361008) {
                                                                  break label742;
                                                               }

                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var264)) {
                                                                     case 30277028:
                                                                        var264 ^= 1319673811;
                                                                        break label683;
                                                                     case 191970842:
                                                                     default:
                                                                        break label741;
                                                                     case 848629393:
                                                                        break label683;
                                                                     case 1224111570:
                                                                  }
                                                               }
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -524575295) {
                                                               break label738;
                                                            }

                                                            var264 = 1823740901 ^ var264;
                                                            double[] var27 = var24[var26];
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -2061827350) {
                                                               break label735;
                                                            }

                                                            var264 = 770887638 ^ var264;
                                                            double var138 = var23.getX();
                                                            byte var194 = (byte)(2102505355 ^ var264);
                                                            double var168 = var27[var194];
                                                            double var140 = var138 + var168;
                                                            double var172 = var23.getY();
                                                            byte var9 = (byte)(2102505354 ^ var264);
                                                            double var243 = var27[var9];
                                                            double var174 = var172 + var243;
                                                            double var247 = var23.getZ();
                                                            byte var11 = (byte)(2102505353 ^ var264);
                                                            double var251 = var27[var11];
                                                            double var249 = var247 + var251;
                                                            Vec3 var78 = new Vec3(var140, var174, var249);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -359826341) {
                                                               break label740;
                                                            }

                                                            var264 = 1904177287 ^ var264;
                                                            List var29 = this.m2587(var16, var78, var1, var15);
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 1635186784) {
                                                               break label733;
                                                            }

                                                            var264 ^= 1815009022;
                                                            BlockPos var102;
                                                            if (var29.isEmpty() == (1610615282 ^ var264)) {
                                                               var264 = m2604(var264, 1191650020);
                                                               byte var112 = (byte)(654781206 ^ var264);
                                                               var102 = (BlockPos)var29.get(var112);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 943282353) {
                                                                  break label733;
                                                               }

                                                               var264 = 726916746 ^ var264;
                                                            } else {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 20371) {
                                                                  break label733;
                                                               }

                                                               var264 ^= 879389324;
                                                               var102 = var23;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -1554834446) {
                                                                  break label736;
                                                               }

                                                               label669:
                                                               while (true) {
                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var264)) {
                                                                     case 59667630:
                                                                        var264 ^= 1928914817;
                                                                     case 1090953556:
                                                                        break label669;
                                                                     case 1237155724:
                                                                     default:
                                                                        break label734;
                                                                     case 1295589804:
                                                                  }
                                                               }

                                                               try {
                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var264) != 180078396) {
                                                                     throw null;
                                                                  }

                                                                  throw new RuntimeException();
                                                               } catch (RuntimeException var257) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var264)) {
                                                                     case 882124793:
                                                                        var264 = m2604(var264, 752481251);
                                                                        break;
                                                                     case 963376419:
                                                                        var264 ^= 1835403704;
                                                                        break;
                                                                     default:
                                                                        throw new IllegalAccessException("Error in hash");
                                                                  }
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 1381742816) {
                                                                  break label733;
                                                               }

                                                               var264 = 102728320 ^ var264;
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 1655155936) {
                                                               break label737;
                                                            }

                                                            var264 = 753921037 ^ var264;
                                                            double var116 = this.range.getValue();
                                                            if (C358.canReach(var102, var116) == (549132689 ^ var264)) {
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 98094217) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 98094217) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != (1096827591 ^ var264));

                                                                  int var288 = 118143962 ^ var264;
                                                                  throw new IOException("double");
                                                               }

                                                               var264 = 1024698654 ^ var264;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -314211208) {
                                                                  break label741;
                                                               }

                                                               var264 = m2604(var264, 85622860);

                                                               try {
                                                                  if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var264) != 265889483) {
                                                                     throw null;
                                                                  }

                                                                  throw new RuntimeException();
                                                               } catch (RuntimeException var256) {
                                                                  switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var264)) {
                                                                     case -1670684133:
                                                                        var264 = 103479600 ^ var264;
                                                                        break;
                                                                     case -980318696:
                                                                        var264 = m2604(var264, 1830135216);
                                                                        break;
                                                                     default:
                                                                        throw new RuntimeException("Error in hash");
                                                                  }
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -1388532837) {
                                                                  break label731;
                                                               }

                                                               var264 = 914967943 ^ var264;
                                                            } else {
                                                               label764: {
                                                                  var264 = m2604(var264, 1975146694);
                                                                  double var119 = var16.xCoord;
                                                                  double var160 = var16.yCoord;
                                                                  double var196 = var16.zCoord;
                                                                  double var31 = var102.distanceSqToCenter(var119, var160, var196);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -1475736902) {
                                                                     do {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -1475736902) {
                                                                        }
                                                                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != (1956573146 ^ var264));

                                                                     int var284 = 116078017 ^ var264;
                                                                     throw new IOException("double");
                                                                  }

                                                                  var264 = 283896227 ^ var264;
                                                                  int var91 = var29.size();
                                                                  if (var91 >= var19) {
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 794118050) {
                                                                        break label743;
                                                                     }

                                                                     var264 = 1244006808 ^ var264;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 2120551264) {
                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 2120551264) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != (127644890 ^ var264));

                                                                        int var279 = 149131088 ^ var264;
                                                                        throw new IllegalAccessException("double");
                                                                     }

                                                                     var264 = 1685741274 ^ var264;
                                                                     int var93 = var29.size();
                                                                     if (var93 != var19) {
                                                                        var264 = 681060162 ^ var264;
                                                                        break label764;
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 1572339123) {
                                                                        break label738;
                                                                     }

                                                                     var264 = 1906599719 ^ var264;
                                                                     double var337;
                                                                     if (((var337 = var31 - var20) == 0.0 ? 0 : (var337 < 0.0 ? -1 : 1))
                                                                        >= (437426321 ^ var264)) {
                                                                        var264 = 1497120869 ^ var264;
                                                                        break label764;
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -795556728) {
                                                                        break label733;
                                                                     }

                                                                     var264 = 902348811 ^ var264;
                                                                  } else {
                                                                     var264 ^= 1781592174;
                                                                  }

                                                                  var19 = var29.size();
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 2127742161) {
                                                                     break label743;
                                                                  }

                                                                  var264 = 2141025605 ^ var264;
                                                                  var20 = var31;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -2110165254) {
                                                                     break label738;
                                                                  }

                                                                  var264 = 1815624305 ^ var264;
                                                                  var18 = var102;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -470237839) {
                                                                     break label742;
                                                                  }

                                                                  var264 = 2136067930 ^ var264;
                                                               }
                                                            }

                                                            var26 += 1127143669 ^ var264;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 427214754) {
                                                               break label744;
                                                            }

                                                            var264 = 1976477084 ^ var264;

                                                            try {
                                                               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var264) != 173196313) {
                                                                  throw null;
                                                               }

                                                               throw new IOException();
                                                            } catch (IOException var258) {
                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var264)) {
                                                                  case -1224479935:
                                                                     var264 = 199531780 ^ var264;
                                                                     break;
                                                                  case 1840136864:
                                                                     var264 = 816916536 ^ var264;
                                                                     break;
                                                                  default:
                                                                     throw new RuntimeException("Error in hash");
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -400096415) {
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -400096415) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != (1251486012 ^ var264));

                                                                  int var285 = 895622818 ^ var264;
                                                                  throw new RuntimeException("double");
                                                               }

                                                               var264 = 18060244 ^ var264;
                                                            }
                                                         }

                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var264) != 160704477) {
                                                               throw null;
                                                            }

                                                            throw new IllegalAccessException();
                                                         } catch (IllegalAccessException var259) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var264)) {
                                                               case -1534358173:
                                                                  var264 = m2604(var264, 1978590417);
                                                                  break;
                                                               case 2049095722:
                                                                  var264 = 1312539256 ^ var264;
                                                                  break;
                                                               default:
                                                                  throw new RuntimeException("Error in hash");
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 201108456) {
                                                               break label739;
                                                            }

                                                            while (true) {
                                                               switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var264)) {
                                                                  case 23567706:
                                                                     var264 ^= 1284361254;
                                                                     continue label728;
                                                                  case 890419879:
                                                                  default:
                                                                     break label736;
                                                                  case 1863751112:
                                                                     continue label728;
                                                                  case 1976295180:
                                                               }
                                                            }
                                                         }
                                                      }

                                                      var264 = 1543172704 ^ var264;
                                                      if (var18 == null) {
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == -1337632296) {
                                                            int var301 = 145275577 ^ var264;
                                                            return null;
                                                         }
                                                         break label740;
                                                      }

                                                      label707:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var264)) {
                                                            case 99257530:
                                                            default:
                                                               break label700;
                                                            case 179363274:
                                                               var264 ^= 91841964;
                                                            case 1051066359:
                                                               break label707;
                                                            case 1593487195:
                                                         }
                                                      }

                                                      if (var18.equals(var1) != (326225559 ^ var264)) {
                                                         while (true) {
                                                            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var264)) {
                                                               case 95195957:
                                                                  int var297 = 718801217 ^ var264;
                                                                  return var1;
                                                               case 632698502:
                                                                  return var1;
                                                               case 714479213:
                                                                  break;
                                                               case 1278879969:
                                                               default:
                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -1224479935) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != (1186090192 ^ var264));

                                                                  int var296 = 1566042352 ^ var264;
                                                                  throw new RuntimeException("double");
                                                            }
                                                         }
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == -1685162824) {
                                                         var264 = 285654380 ^ var264;
                                                         if (var18.equals(var15) == (41382907 ^ var264)) {
                                                            m2604(var264, 1854163949);
                                                            return var18;
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 331063256) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 331063256) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != (641782445 ^ var264));

                                                            int var295 = 68217941 ^ var264;
                                                            throw new RuntimeException("double");
                                                         }

                                                         int var294 = 1004450861 ^ var264;
                                                         return var1;
                                                      }
                                                      break label737;
                                                   }

                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -1305235621) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != (426019947 ^ var264));

                                                   int var298 = 2077412847 ^ var264;
                                                   throw new IllegalAccessException("double");
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 997501475) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (732722148 ^ var264)) {
                                                      int var333 = 1253557876 ^ var264;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == 1495290736
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (1170457482 ^ var264)) {
                                                         var333 = 1871100488 ^ var264;
                                                         throw new IOException("double");
                                                      }
                                                   }
                                                }
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 1111300299) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (577837907 ^ var264)) {
                                                   int var330 = 572752711 ^ var264;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == -1388532837
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (1111525870 ^ var264)) {
                                                      var330 = 1459848021 ^ var264;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == -1526360088
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (1291389636 ^ var264)) {
                                                         var330 = 640725342 ^ var264;
                                                         throw new RuntimeException("double");
                                                      }
                                                   }
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 2049095722) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (1573262634 ^ var264)) {
                                                int var335 = 745919021 ^ var264;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == 192022154
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (659402313 ^ var264)) {
                                                   var335 = 329403874 ^ var264;
                                                   throw new IOException("double");
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 20371) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (652107116 ^ var264)) {
                                             int var321 = 642944597 ^ var264;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == 1381742816
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (806106499 ^ var264)) {
                                                var321 = 41261385 ^ var264;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == -850510159
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (1991426957 ^ var264)) {
                                                   var321 = 109165797 ^ var264;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == 1293752842
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (2077033039 ^ var264)) {
                                                      var321 = 104412425 ^ var264;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == 1871891162
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (60234817 ^ var264)) {
                                                         var321 = 376513672 ^ var264;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == -795556728
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (1321139940 ^ var264)) {
                                                            var321 = 1705406702 ^ var264;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == 943282353
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (377037534 ^ var264)) {
                                                               var321 = 1090924250 ^ var264;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == 1840136864
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (1450910969 ^ var264)) {
                                                                  var321 = 1859181737 ^ var264;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == 1635186784
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (119131524 ^ var264)) {
                                                                     var321 = 1761361624 ^ var264;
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

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -1534358173) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (1953619799 ^ var264)) {
                                          int var318 = 1804841685 ^ var264;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == 834826600
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (1968615018 ^ var264)) {
                                             var318 = 2102260194 ^ var264;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == -184513520
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (1181610844 ^ var264)) {
                                                var318 = 923278299 ^ var264;
                                                throw new IllegalAccessException("double");
                                             }
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -450443384) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (490032507 ^ var264)) {
                                       int var316 = 786625569 ^ var264;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == -2061827350
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (347192108 ^ var264)) {
                                          var316 = 1801836735 ^ var264;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -1554834446) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (81417402 ^ var264)) {
                                    int var314 = 126614081 ^ var264;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == -1098283615
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (225895972 ^ var264)) {
                                       var314 = 686893055 ^ var264;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 1655155936) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (1457858437 ^ var264)) {
                                 int var311 = 704611583 ^ var264;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == -1685162824
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (534835781 ^ var264)) {
                                    var311 = 1535922828 ^ var264;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == -198014695
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (2033267396 ^ var264)) {
                                       var311 = 521972514 ^ var264;
                                       throw new IllegalAccessException("double");
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 1572339123) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (637332571 ^ var264)) {
                              int var307 = 357360600 ^ var264;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == -2110165254 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (288210646 ^ var264)
                                 )
                               {
                                 var307 = 363347234 ^ var264;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == 1012577955
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (1453539417 ^ var264)) {
                                    var307 = 2071268255 ^ var264;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == -524575295
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (999771289 ^ var264)) {
                                       var307 = 1717311932 ^ var264;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -291389725) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (1836142283 ^ var264)) {
                           int var304 = 1798211926 ^ var264;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == 882124793 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (921599711 ^ var264)) {
                              var304 = 1412565552 ^ var264;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == 201108456 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (1088779013 ^ var264)) {
                                 var304 = 675905191 ^ var264;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -359826341) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (1326047777 ^ var264)) {
                        int var299 = 142066931 ^ var264;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == -1337632296 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (621160268 ^ var264)) {
                           var299 = 1382244373 ^ var264;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -204604880) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (1028897462 ^ var264)) {
                     int var291 = 1926884863 ^ var264;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == -314211208 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (2043298203 ^ var264)) {
                        var291 = 125454381 ^ var264;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 258361008) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (2139517630 ^ var264)) {
                  int var289 = 1739884350 ^ var264;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == -470237839 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (1298336306 ^ var264)) {
                     var289 = 283780446 ^ var264;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != -394628494) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (1507818523 ^ var264)) {
               int var280 = 733332383 ^ var264;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == 794118050 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (1206684150 ^ var264)) {
                  var280 = 627245731 ^ var264;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == 168515698 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (1150155957 ^ var264)) {
                     var280 = 1441179719 ^ var264;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == 2127742161 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (392729973 ^ var264)) {
                        var280 = 835612351 ^ var264;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) != 427214754) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (451101656 ^ var264)) {
            int var286 = 709476872 ^ var264;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == 1828435363 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var264) == (1976335549 ^ var264)) {
               var286 = 290323951 ^ var264;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   private boolean m2589(BlockPos var1) {
      int var27;
      label159: {
         var27 = 310950627;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1807362280) {
            var27 = 1240159250;
            WorldClient var7 = mc.theWorld;
            BlockPos var22 = var1.up();
            if (var7.isAirBlock(var22)) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1331339410) {
                  return false;
               }
            } else {
               label147:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27)) {
                     case 255310601:
                        var27 = 1858786645;
                        break label147;
                     case 460726459:
                     default:
                        break label159;
                     case 828016426:
                        break label147;
                     case 1948730977:
                  }
               }

               Iterator var5 = EnumFacing.Plane.HORIZONTAL.iterator();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1985391275) {
                  break label159;
               }

               var27 ^= 403565207;

               label140:
               while (true) {
                  if (var5.hasNext() == (1992769474 ^ var27)) {
                     var27 = m2604(var27, 2111878051);
                     return (boolean)((byte)(187141216 ^ var27));
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1237713389) {
                     break;
                  }

                  var27 ^= 1133089608;
                  EnumFacing var6 = (EnumFacing)var5.next();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1435147183) {
                     break label159;
                  }

                  var27 ^= 276034899;
                  WorldClient var18 = mc.theWorld;
                  BlockPos var24 = var1.offset(var6);
                  if (var18.isAirBlock(var24) != (624777689 ^ var27)) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 703254217) {
                        var27 = 1175057430 ^ var27;
                        return (boolean)((byte)(1664396751 ^ var27));
                     }
                     break label159;
                  }

                  var27 = m2604(var27, 832191934);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1522851016) {
                     break label159;
                  }

                  label122:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27)) {
                        case 134497824:
                           var27 ^= 1305594756;
                           break label122;
                        case 354148942:
                           break;
                        case 644058687:
                           break label122;
                        case 1152549949:
                        default:
                           break label140;
                     }
                  }

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27) != 223718833) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var28) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var27)) {
                        case -877297894:
                           var27 ^= 690424269;
                           break;
                        case 332188747:
                           var27 = m2604(var27, 304627623);
                           break;
                        default:
                           throw new RuntimeException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -2104675981) {
                        break label159;
                     }

                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var27)) {
                           case 161366440:
                              var27 ^= 110533100;
                              continue label140;
                           case 877254555:
                           default:
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 332188747) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != (1390489813 ^ var27));

                              int var10000 = 965379868 ^ var27;
                              throw new IllegalAccessException("double");
                           case 1814830726:
                              continue label140;
                           case 2016329511:
                        }
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != 1331339410) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (993369845 ^ var27)) {
               int var37 = 646744284 ^ var27;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1237713389 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1042983082 ^ var27)) {
                  var37 = 749405179 ^ var27;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1807362280 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1629813914 ^ var27)) {
                     var37 = 627932797 ^ var27;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1497129736 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (33664344 ^ var27)) {
                        var37 = 274665676 ^ var27;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) != -1522851016) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1962256222 ^ var27)) {
            int var31 = 533981973 ^ var27;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -1435147183 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (398477348 ^ var27)) {
               var31 = 1166064196 ^ var27;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -2104675981 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1530100575 ^ var27)) {
                  var31 = 935068222 ^ var27;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == -877297894 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (874054286 ^ var27)) {
                     var31 = 1735741905 ^ var27;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 703254217 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1826329074 ^ var27)) {
                        var31 = 892602472 ^ var27;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == 1985391275 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var27) == (1445420644 ^ var27)) {
                           var31 = 500827737 ^ var27;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private BlockPos m2590(BlockPos var1) {
      int var143;
      label638: {
         label637: {
            label636: {
               label635: {
                  label634: {
                     label633: {
                        label632: {
                           label631: {
                              label630: {
                                 label629: {
                                    label694: {
                                       var143 = 1140035681;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == 530350858) {
                                          var143 = 1304695755;
                                          WorldClient var23 = mc.theWorld;
                                          IBlockState var10 = var23.getBlockState(var1);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 1847631450) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 1847631450) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 786400983);

                                             throw new RuntimeException("double");
                                          }

                                          var143 = 1931675102;
                                          if (!(var10.getBlock() instanceof BlockBed)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == -1726468365) {
                                                return null;
                                             }
                                             break label694;
                                          }

                                          label625:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var143)) {
                                                case 46797812:
                                                default:
                                                   break label694;
                                                case 252946557:
                                                   var143 = 1955428533;
                                                case 306720237:
                                                   break label625;
                                                case 1935965665:
                                             }
                                          }

                                          PropertyEnum var94 = BlockBed.PART;
                                          BlockBed.EnumPartType var11 = var10.getValue(var94);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != -1536440917) {
                                             break label629;
                                          }

                                          var143 = 376271274 ^ var143;
                                          PropertyDirection var95 = BlockBed.FACING;
                                          EnumFacing var12 = var10.getValue(var95);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 385894651) {
                                             break label630;
                                          }

                                          var143 = 277974555 ^ var143;
                                          BlockBed.EnumPartType var4 = BlockBed.EnumPartType.HEAD;
                                          EnumFacing var97;
                                          if (var11 == var4) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != -1819527133) {
                                                break label637;
                                             }

                                             var143 = 1155127367 ^ var143;
                                             var97 = var12.getOpposite();
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != -1253901799) {
                                                break label632;
                                             }

                                             var143 = 1670075464 ^ var143;

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var143) != 83079238) {
                                                   throw null;
                                                }

                                                throw new IOException();
                                             } catch (IOException var135) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var143)) {
                                                   case -1458022310:
                                                      var143 = 1455246904 ^ var143;
                                                      break;
                                                   case 1305313618:
                                                      var143 = 1244132633 ^ var143;
                                                      break;
                                                   default:
                                                      throw new RuntimeException("Error in hash");
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 485632408) {
                                                break label629;
                                             }

                                             var143 = m2604(var143, 202265937);
                                          } else {
                                             var143 = m2604(var143, 1439015343);
                                             var97 = var12;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 1033975129) {
                                                break label631;
                                             }

                                             var143 = 673461961 ^ var143;
                                          }

                                          BlockPos var13 = var1.offset(var97);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 2088796944) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 2088796944) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != (1975335893 ^ var143));

                                             int var199 = 1314527642 ^ var143;
                                             throw new RuntimeException("double");
                                          }

                                          var143 = 679149773 ^ var143;
                                          if (this.m2589(var1) == (669716655 ^ var143)) {
                                             while (true) {
                                                switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var143)) {
                                                   case 19299405:
                                                      return null;
                                                   case 223827896:
                                                      int var198 = 1364560486 ^ var143;
                                                      return null;
                                                   case 226291528:
                                                      break;
                                                   case 1570568489:
                                                   default:
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != -1558921887) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != (233277919 ^ var143));

                                                      int var197 = 2132501280 ^ var143;
                                                      throw new IOException("double");
                                                }
                                             }
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 1062765945) {
                                             break label632;
                                          }

                                          var143 = 1443975284 ^ var143;
                                          if (this.m2589(var13) == (1912226011 ^ var143)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != -1882061093) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != -1882061093) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != (1092795395 ^ var143));

                                                int var189 = 308974379 ^ var143;
                                                throw new IOException("double");
                                             }

                                             int var188 = 121952786 ^ var143;
                                             return null;
                                          }

                                          label567:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var143)) {
                                                case 215264338:
                                                   var143 ^= 1824725847;
                                                   break label567;
                                                case 1327124857:
                                                   break;
                                                case 1867023800:
                                                   break label567;
                                                case 2128419943:
                                                default:
                                                   break label633;
                                             }
                                          }

                                          ArrayList var40 = new ArrayList();
                                          ArrayList var14 = var40;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != -372581280) {
                                             break label634;
                                          }

                                          var143 = 1936258288 ^ var143;
                                          BlockPos[] var42 = new BlockPos[(byte)(1850847102 ^ var143)];
                                          byte var108 = (byte)(1850847100 ^ var143);
                                          var42[var108] = var1;
                                          byte var109 = (byte)(1850847101 ^ var143);
                                          var42[var109] = var13;
                                          Iterator var15 = Arrays.asList(var42).iterator();
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 1921874915) {
                                             break label631;
                                          }

                                          var143 = 1441996103 ^ var143;

                                          label618:
                                          while (true) {
                                             if (var15.hasNext() == (1000518203 ^ var143)) {
                                                var143 = m2604(var143, 697293212);
                                                if (var14.isEmpty() != (304966567 ^ var143)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == -1855234760) {
                                                      int var185 = 642776075 ^ var143;
                                                      return null;
                                                   }

                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != -1855234760) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != (976627277 ^ var143));

                                                   int var184 = 1332769671 ^ var143;
                                                   throw new RuntimeException("double");
                                                }

                                                var143 = 1072016138 ^ var143;
                                                double var128 = mc.thePlayer.posX;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == 1850082665) {
                                                   var143 ^= 2057095611;
                                                   double var56 = mc.thePlayer.posY;
                                                   double var113 = mc.thePlayer.getEyeHeight();
                                                   double var17 = var56 + var113;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == -1163900750) {
                                                      var143 = 129697757 ^ var143;
                                                      double var20 = mc.thePlayer.posZ;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == -2022148518) {
                                                         var143 = 604890532 ^ var143;
                                                         Comparator var101 = (var7, var8) -> {
                                                            int var38 = 433993012;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -823023200) {
                                                               var38 = 30084780;
                                                               float var19x = this.m2582(var8);
                                                               float var27 = this.m2582(var7);
                                                               int var18 = Float.compare(var19x, var27);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 240678240) {
                                                                  label145: {
                                                                     label169: {
                                                                        var38 = 1849050675;
                                                                        if (var18 != 0) {
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1907503515) {
                                                                              do {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1907503515) {
                                                                                 }
                                                                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1474835476);

                                                                              throw new IOException("double");
                                                                           }

                                                                           var38 = 820778040;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -2023710271) {
                                                                              break label169;
                                                                           }

                                                                           label131:
                                                                           while (true) {
                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                                                                 case 248076224:
                                                                                    var38 = 411944350;
                                                                                 case 621481251:
                                                                                    break label131;
                                                                                 case 1732140959:
                                                                                 default:
                                                                                    break label145;
                                                                                 case 2061105948:
                                                                              }
                                                                           }

                                                                           try {
                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38) != 261273199) {
                                                                                 throw null;
                                                                              }

                                                                              throw new IllegalAccessException();
                                                                           } catch (IllegalAccessException var39) {
                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var38)) {
                                                                                 case -999412496:
                                                                                    var38 = m2604(var38, 705801660);
                                                                                    break;
                                                                                 case -734679848:
                                                                                    var38 = m2604(var38, 672849337);
                                                                                    break;
                                                                                 default:
                                                                                    throw new RuntimeException("Error in hash");
                                                                              }
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1797045999) {
                                                                              while (true) {
                                                                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                                                                    case 3026305:
                                                                                       return var18;
                                                                                    case 34552669:
                                                                                       int var45 = 117929214 ^ var38;
                                                                                       return var18;
                                                                                    case 1780077582:
                                                                                       break;
                                                                                    case 2086109361:
                                                                                    default:
                                                                                       break label169;
                                                                                 }
                                                                              }
                                                                           }
                                                                        } else {
                                                                           label158: {
                                                                              label141:
                                                                              while (true) {
                                                                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                                                                    case 92882484:
                                                                                       var38 = 255677754;
                                                                                       break label141;
                                                                                    case 907681622:
                                                                                       break;
                                                                                    case 1584313913:
                                                                                       break label141;
                                                                                    case 1841300633:
                                                                                    default:
                                                                                       break label158;
                                                                                 }
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 2045422032) {
                                                                                 var38 ^= 987737404;
                                                                                 double var23x = var7.distanceSqToCenter(var128, var17, var20);
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1357397967) {
                                                                                    var38 ^= 969014268;
                                                                                    double var31 = var8.distanceSqToCenter(var128, var17, var20);
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1628970960) {
                                                                                       var38 ^= 2127850528;
                                                                                       int var25 = Double.compare(var23x, var31);
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1749319981) {
                                                                                          int var42x = 1198289670 ^ var38;
                                                                                          return var25;
                                                                                       }
                                                                                       break label145;
                                                                                    }
                                                                                 }
                                                                              }
                                                                              break label169;
                                                                           }
                                                                        }

                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1797045999) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != (1372888354 ^ var38));

                                                                        int var44 = 961394566 ^ var38;
                                                                        throw new IllegalAccessException("double");
                                                                     }

                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1357397967) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (2108871190 ^ var38)) {
                                                                           int var46 = 1923754869 ^ var38;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1395071263
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (69962499 ^ var38)) {
                                                                              var46 = 651500088 ^ var38;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1628970960
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1297648737 ^ var38)) {
                                                                                 var46 = 1242522712 ^ var38;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -999412496
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1915524342 ^ var38)) {
                                                                                    var46 = 1024002768 ^ var38;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -734679848
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1155995166 ^ var38)) {
                                                                                       var46 = 328535407 ^ var38;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 2045422032
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1991378349 ^ var38)) {
                                                                                          var46 = 1347924825 ^ var38;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -2023710271
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (484351491 ^ var38)
                                                                                             )
                                                                                           {
                                                                                             var46 = 640674999 ^ var38;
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

                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1749319981) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != (1890430220 ^ var38));

                                                                  int var43 = 1143515081 ^ var38;
                                                                  throw new RuntimeException("double");
                                                               }
                                                            }

                                                            while (true) {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 240678240) {
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1287073204 ^ var38)) {
                                                                  int var10000x = 639203315 ^ var38;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -823023200
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (2112024044 ^ var38)) {
                                                                     var10000x = 540265847 ^ var38;
                                                                     throw new RuntimeException("double");
                                                                  }
                                                               }
                                                            }
                                                         };
                                                         var14.sort(var101);
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == -1491641477) {
                                                            var143 = 640455555 ^ var143;
                                                            byte var102 = (byte)(1389263084 ^ var143);
                                                            return (BlockPos)var14.get(var102);
                                                         }

                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 1069659243) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (257747013 ^ var143)) {
                                                               int var181 = 1491882007 ^ var143;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == -1024591024
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (690048967 ^ var143)) {
                                                                  var181 = 441340425 ^ var143;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == -1491641477
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (1680433831 ^ var143)) {
                                                                     var181 = 1497482564 ^ var143;
                                                                     throw new RuntimeException("double");
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      }
                                                      break label635;
                                                   }
                                                }
                                                break label632;
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != -585788967) {
                                                break label636;
                                             }

                                             var143 = 94228394 ^ var143;
                                             BlockPos var16 = (BlockPos)var15.next();
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != -235148151) {
                                                break label635;
                                             }

                                             var143 = 326650427 ^ var143;
                                             EnumFacing[] var72 = new EnumFacing[(byte)(759642031 ^ var143)];
                                             byte var117 = (byte)(759642026 ^ var143);
                                             EnumFacing var123 = EnumFacing.UP;
                                             var72[var117] = var123;
                                             byte var118 = (byte)(759642027 ^ var143);
                                             EnumFacing var124 = EnumFacing.NORTH;
                                             var72[var118] = var124;
                                             byte var119 = (byte)(759642024 ^ var143);
                                             EnumFacing var125 = EnumFacing.EAST;
                                             var72[var119] = var125;
                                             byte var120 = (byte)(759642025 ^ var143);
                                             EnumFacing var126 = EnumFacing.SOUTH;
                                             var72[var120] = var126;
                                             byte var121 = (byte)(759642030 ^ var143);
                                             EnumFacing var127 = EnumFacing.WEST;
                                             var72[var121] = var127;
                                             Iterator var130 = Arrays.asList(var72).iterator();
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 1782168913) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 1782168913) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != (1648658356 ^ var143));

                                                int var175 = 619950113 ^ var143;
                                                throw new IOException("double");
                                             }

                                             var143 = 737389704 ^ var143;

                                             label616:
                                             while (var130.hasNext() != (112499490 ^ var143)) {
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 899995920) {
                                                   break label637;
                                                }

                                                var143 = 870991976 ^ var143;
                                                EnumFacing var19 = (EnumFacing)var130.next();
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != -1426679215) {
                                                   break label632;
                                                }

                                                var143 = 319896075 ^ var143;
                                                BlockPos var131 = var16.offset(var19);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 847202825) {
                                                   break label638;
                                                }

                                                var143 = 134182245 ^ var143;
                                                WorldClient var83 = mc.theWorld;
                                                Block var22 = var83.getBlockState(var131).getBlock();
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 226812193) {
                                                   break label694;
                                                }

                                                var143 = 979648216 ^ var143;
                                                if (this.m2586(var22) != (466920188 ^ var143)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != -559605792) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != -559605792) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != (1893967714 ^ var143));

                                                      int var166 = 1252828284 ^ var143;
                                                      throw new IOException("double");
                                                   }

                                                   var143 = 969776085 ^ var143;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 281659721) {
                                                      while (true) {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 281659721) {
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (734164426 ^ var143)) {
                                                            int var163 = 1339619348 ^ var143;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == -1706487006
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (11606544 ^ var143)) {
                                                               var163 = 1722696134 ^ var143;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == -1928875398
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (199716244 ^ var143)) {
                                                                  var163 = 1919855704 ^ var143;
                                                                  throw new IOException("double");
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }

                                                   label480:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var143)) {
                                                         case 34667686:
                                                            var143 ^= 1172377508;
                                                         case 1556246544:
                                                            try {
                                                               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var143) != 158371401) {
                                                                  throw null;
                                                               }

                                                               throw new IllegalAccessException();
                                                            } catch (IllegalAccessException var136) {
                                                               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var143)) {
                                                                  case 569245888:
                                                                     var143 = 1770632718 ^ var143;
                                                                     break label480;
                                                                  case 1069659243:
                                                                     var143 = 172769435 ^ var143;
                                                                     break label480;
                                                                  default:
                                                                     throw new RuntimeException("Error in hash");
                                                               }
                                                            }
                                                         case 721801101:
                                                            break;
                                                         case 2017370526:
                                                         default:
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != -581417696) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != (1901691486 ^ var143));

                                                            int var162 = 70889167 ^ var143;
                                                            throw new IllegalAccessException("double");
                                                      }
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 1839444147) {
                                                      break label634;
                                                   }

                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var143)) {
                                                         case 46655329:
                                                         default:
                                                            break label638;
                                                         case 76401022:
                                                            var143 ^= 1795222836;
                                                         case 742112938:
                                                            continue label616;
                                                         case 1154383671:
                                                      }
                                                   }
                                                } else {
                                                   var143 = m2604(var143, 801537854);
                                                   if (var22 instanceof BlockBed == (873651650 ^ var143)) {
                                                      var143 = m2604(var143, 929452549);
                                                      var14.add(var131);
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 463765048) {
                                                         break label633;
                                                      }

                                                      var143 = 613613383 ^ var143;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 1060340737) {
                                                         break label636;
                                                      }

                                                      var143 = m2604(var143, 516964864);

                                                      try {
                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var143) != 249116910) {
                                                            throw null;
                                                         }

                                                         throw new RuntimeException();
                                                      } catch (RuntimeException var139) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var143)) {
                                                            case -1024591024:
                                                               var143 = 270500859 ^ var143;
                                                               break;
                                                            case -911109119:
                                                               var143 = 829689361 ^ var143;
                                                               break;
                                                            default:
                                                               throw new IOException("Error in hash");
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 1108468872) {
                                                            break label630;
                                                         }

                                                         var143 = m2604(var143, 251045811);
                                                      }
                                                   } else {
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != -1600721391) {
                                                         break label632;
                                                      }

                                                      var143 ^= 1519753780;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 1949974451) {
                                                         break label632;
                                                      }

                                                      label613:
                                                      while (true) {
                                                         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var143)) {
                                                            case 103183851:
                                                               var143 ^= 286589345;
                                                            case 111261268:
                                                               break label613;
                                                            case 1041262402:
                                                            default:
                                                               break label618;
                                                            case 1486255787:
                                                         }
                                                      }

                                                      try {
                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var143) != 120264666) {
                                                            throw null;
                                                         }

                                                         throw new IllegalAccessException();
                                                      } catch (IllegalAccessException var138) {
                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var143)) {
                                                            case -108406216:
                                                               var143 = 1640986809 ^ var143;
                                                               break;
                                                            case -57527621:
                                                               var143 = 23856553 ^ var143;
                                                               break;
                                                            default:
                                                               throw new RuntimeException("Error in hash");
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != -135127053) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != -135127053) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != (1351511148 ^ var143));

                                                            int var159 = 403791121 ^ var143;
                                                            throw new IOException("double");
                                                         }

                                                         var143 = m2604(var143, 2018171100);
                                                      }
                                                   }
                                                }
                                             }

                                             var143 ^= 1798258777;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 1826544603) {
                                                break label637;
                                             }

                                             var143 = 1054013727 ^ var143;

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var143) != 22929896) {
                                                   throw null;
                                                }

                                                throw new IOException();
                                             } catch (IOException var137) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var143)) {
                                                   case -1928875398:
                                                      var143 = 295666143 ^ var143;
                                                      break;
                                                   case -1706487006:
                                                      var143 = 326522356 ^ var143;
                                                      break;
                                                   default:
                                                      throw new RuntimeException("Error in hash");
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 33275010) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 33275010) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != (740099132 ^ var143));

                                                   int var169 = 2083377753 ^ var143;
                                                   throw new IllegalAccessException("double");
                                                }

                                                var143 = m2604(var143, 2073937323);
                                             }
                                          }
                                       }

                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 530350858) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != (831810990 ^ var143));

                                       int var10000 = 666459852 ^ var143;
                                       throw new IOException("double");
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 226812193) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (1971698100 ^ var143)) {
                                          int var206 = 291992892 ^ var143;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == -1726468365
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (1382219063 ^ var143)) {
                                             var206 = 819675830 ^ var143;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != -1536440917) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (809050188 ^ var143)) {
                                       int var204 = 1012033474 ^ var143;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == 485632408
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (1739364999 ^ var143)) {
                                          var204 = 1891273919 ^ var143;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 1108468872) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (146124549 ^ var143)) {
                                    int var202 = 1462038018 ^ var143;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == 385894651
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (130116091 ^ var143)) {
                                       var202 = 319226700 ^ var143;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 1921874915) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (1568229016 ^ var143)) {
                                 int var200 = 1028763687 ^ var143;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == 1033975129
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (1218602845 ^ var143)) {
                                    var200 = 547923509 ^ var143;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 1850082665) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (500170115 ^ var143)) {
                              int var190 = 1202696639 ^ var143;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == -1426679215
                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (2141588821 ^ var143)) {
                                 var190 = 1127395378 ^ var143;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == 1949974451
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (1234414424 ^ var143)) {
                                    var190 = 1264311405 ^ var143;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == -1163900750
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (1047340698 ^ var143)) {
                                       var190 = 852218431 ^ var143;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == -1600721391
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (1259717059 ^ var143)) {
                                          var190 = 1391750217 ^ var143;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == 1062765945
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (1680660802 ^ var143)) {
                                             var190 = 1117928073 ^ var143;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == -1253901799
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (599523501 ^ var143)) {
                                                var190 = 906107836 ^ var143;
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
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != -1770797214) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (2025128168 ^ var143)) {
                           int var160 = 975033610 ^ var143;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == 463765048 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (55903204 ^ var143)) {
                              var160 = 793455722 ^ var143;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != -372581280) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (2123974692 ^ var143)) {
                        int var186 = 1668571822 ^ var143;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == 1839444147 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (767193658 ^ var143)) {
                           var186 = 1563915067 ^ var143;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != -235148151) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (464468220 ^ var143)) {
                     int var178 = 1863433266 ^ var143;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == -1458022310 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (1998922459 ^ var143)) {
                        var178 = 24382663 ^ var143;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == -2022148518 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (1544337284 ^ var143)) {
                           var178 = 1706831677 ^ var143;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != -585788967) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (1689340527 ^ var143)) {
                  int var176 = 1244502853 ^ var143;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == 1060340737 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (1935952274 ^ var143)) {
                     var176 = 1108188542 ^ var143;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != -108406216) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (2103155096 ^ var143)) {
               int var170 = 899009743 ^ var143;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == 899995920 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (1111601001 ^ var143)) {
                  var170 = 656521587 ^ var143;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == 1826544603 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (166700001 ^ var143)) {
                     var170 = 928774720 ^ var143;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == -1819527133 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (593277411 ^ var143)) {
                        var170 = 877663365 ^ var143;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == -1242245557 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (1838837587 ^ var143)) {
                           var170 = 1672636429 ^ var143;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) != 847202825) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (2126707905 ^ var143)) {
            int var167 = 1752159572 ^ var143;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == 1305313618 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var143) == (490510295 ^ var143)) {
               var167 = 1475742890 ^ var143;
               throw new IOException("double");
            }
         }
      }
   }

   private BlockPos m2591() {
      int var174;
      label964: {
         label963: {
            label962: {
               label961: {
                  label960: {
                     label1051: {
                        label958: {
                           label957: {
                              label1052: {
                                 label955: {
                                    label954: {
                                       label953: {
                                          label952: {
                                             label951: {
                                                label950: {
                                                   label1053: {
                                                      label948: {
                                                         label947: {
                                                            label999: {
                                                               var174 = 1527888835;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == -661791206) {
                                                                  var174 = 2079879692;
                                                                  double var8 = mc.thePlayer.posX;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -540831645) {
                                                                     break label999;
                                                                  }

                                                                  var174 = 429119415;
                                                                  double var27 = mc.thePlayer.posY;
                                                                  double var133 = mc.thePlayer.getEyeHeight();
                                                                  double var10 = var27 + var133;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -862011976) {
                                                                     break label947;
                                                                  }

                                                                  var174 = 915482024;
                                                                  double var12 = mc.thePlayer.posZ;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -1266078399) {
                                                                     break label948;
                                                                  }

                                                                  var174 = 2122825207;
                                                                  ArrayList var35 = new ArrayList();
                                                                  ArrayList var14 = var35;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -197267525) {
                                                                     do {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -197267525) {
                                                                        }
                                                                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1096787043);

                                                                     throw new IllegalAccessException("double");
                                                                  }

                                                                  var174 = 215791418;
                                                                  int var15 = MathHelper.floor_double(var8);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1726331344) {
                                                                     break label1053;
                                                                  }

                                                                  var174 = 647473059;
                                                                  int var16 = MathHelper.floor_double(var10);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 884817177) {
                                                                     break label950;
                                                                  }

                                                                  var174 = 2087883479;
                                                                  int var17 = MathHelper.floor_double(var12);
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -476801349) {
                                                                     do {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -476801349) {
                                                                        }
                                                                     } while (
                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1157644747
                                                                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1469034913
                                                                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1790613016
                                                                     );

                                                                     throw new IllegalAccessException("double");
                                                                  }

                                                                  var174 = 501862495;
                                                                  byte var110 = 6;
                                                                  int var18 = var15 - var110;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -280067336) {
                                                                     break label951;
                                                                  }

                                                                  var174 = 880047632;

                                                                  label943:
                                                                  while (true) {
                                                                     byte var135 = (byte)(880047638 ^ var174);
                                                                     int var112 = var15 + var135;
                                                                     if (var18 > var112) {
                                                                        var174 = m2604(var174, 1117812802);
                                                                        if (var14.isEmpty() != (1993608786 ^ var174)) {
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == -1230998893) {
                                                                              int var239 = 1351514858 ^ var174;
                                                                              return null;
                                                                           }
                                                                           break label957;
                                                                        }

                                                                        var174 = 181969124 ^ var174;
                                                                        Comparator var126 = Comparator.comparingDouble(
                                                                           var6 -> {
                                                                              int var17x = 242472713;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17x) == 1939781704) {
                                                                                 return var6.distanceSqToCenter(var8, var10, var12);
                                                                              } else {
                                                                                 do {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17x) != 1766319625) {
                                                                                    }
                                                                                 } while (
                                                                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(var17x) != 185552167
                                                                                       || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17x) != 1939781704
                                                                                       || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17x) != 591553558
                                                                                 );

                                                                                 throw new RuntimeException();
                                                                              }
                                                                           }
                                                                        );
                                                                        var14.sort(var126);
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -530221645) {
                                                                           break label947;
                                                                        }

                                                                        var174 = 894358580 ^ var174;
                                                                        Iterator var149 = var14.iterator();
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1242813458) {
                                                                           break label952;
                                                                        }

                                                                        var174 = 209357051 ^ var174;

                                                                        label938:
                                                                        while (var149.hasNext() != (1161359993 ^ var174)) {
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 700945354) {
                                                                              break label953;
                                                                           }

                                                                           var174 ^= 601424741;
                                                                           BlockPos var150 = (BlockPos)var149.next();
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 923764963) {
                                                                              break label954;
                                                                           }

                                                                           var174 = 1997830310 ^ var174;
                                                                           BlockPos var108;
                                                                           if (this.throughWalls.isEnabled() != (301304250 ^ var174)) {
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -1884533296) {
                                                                                 break label951;
                                                                              }

                                                                              var174 = 1951212511 ^ var174;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 767906603) {
                                                                                 break label1051;
                                                                              }

                                                                              var174 = 1698193618 ^ var174;
                                                                              var108 = this.m2590(var150);
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 67524024) {
                                                                                 break label955;
                                                                              }

                                                                              var174 = m2604(var174, 182933617);

                                                                              try {
                                                                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var174) != 69772856) {
                                                                                    throw null;
                                                                                 }

                                                                                 throw new IllegalAccessException();
                                                                              } catch (IllegalAccessException var156) {
                                                                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var174)) {
                                                                                    case 1188378105:
                                                                                       var174 = m2604(var174, 695526572);
                                                                                       break;
                                                                                    case 1396479536:
                                                                                       var174 = 197775573 ^ var174;
                                                                                       break;
                                                                                    default:
                                                                                       throw new RuntimeException("Error in hash");
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 225579160) {
                                                                                    do {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 225579160) {
                                                                                       }
                                                                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != (1768957478 ^ var174));

                                                                                    int var200 = 907513027 ^ var174;
                                                                                    throw new RuntimeException("double");
                                                                                 }

                                                                                 var174 = m2604(var174, 788778191);
                                                                              }
                                                                           } else {
                                                                              label815:
                                                                              while (true) {
                                                                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var174)) {
                                                                                    case 46902061:
                                                                                       var174 ^= 984768315;
                                                                                    case 1169566113:
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1514058761) {
                                                                                          break label1052;
                                                                                       }

                                                                                       var174 = 626557098 ^ var174;
                                                                                       var108 = this.m2588(var150);
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1895477592) {
                                                                                          do {
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1895477592) {
                                                                                             }
                                                                                          } while (
                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != (528887886 ^ var174)
                                                                                          );

                                                                                          int var221 = 712734892 ^ var174;
                                                                                          throw new RuntimeException("double");
                                                                                       }

                                                                                       var174 = 548591863 ^ var174;
                                                                                       break label815;
                                                                                    case 530091794:
                                                                                    default:
                                                                                       break label955;
                                                                                    case 874195193:
                                                                                 }
                                                                              }
                                                                           }

                                                                           BlockPos var151 = var108;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1970042593) {
                                                                              break label951;
                                                                           }

                                                                           var174 = 572335306 ^ var174;
                                                                           if (this.throughWalls.isEnabled() != (212904470 ^ var174)) {
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1703235760) {
                                                                                 break label962;
                                                                              }

                                                                              var174 = 377990721 ^ var174;
                                                                              if (var108 == null) {
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -776461640) {
                                                                                    break label963;
                                                                                 }

                                                                                 var174 = 1889672385 ^ var174;
                                                                                 var151 = var150;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1420346547) {
                                                                                    break label964;
                                                                                 }

                                                                                 var174 = 1762154682 ^ var174;
                                                                              } else {
                                                                                 var174 = m2604(var174, 430589051);
                                                                              }
                                                                           } else {
                                                                              var174 = m2604(var174, 254667322);
                                                                           }

                                                                           if (var151 == null) {
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 485097824) {
                                                                                 break label961;
                                                                              }

                                                                              var174 = 1794366996 ^ var174;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1265955267) {
                                                                                 break label943;
                                                                              }

                                                                              var174 = m2604(var174, 285008908);

                                                                              try {
                                                                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var174) != 193705302) {
                                                                                    throw null;
                                                                                 }

                                                                                 throw new IllegalAccessException();
                                                                              } catch (IllegalAccessException var163) {
                                                                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var174)) {
                                                                                    case -862727773:
                                                                                       var174 = m2604(var174, 541011687);
                                                                                       break;
                                                                                    case -507739104:
                                                                                       var174 = 1167770711 ^ var174;
                                                                                       break;
                                                                                    default:
                                                                                       throw new IllegalAccessException("Error in hash");
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -848648550) {
                                                                                    break label1052;
                                                                                 }

                                                                                 var174 = m2604(var174, 479569578);
                                                                              }
                                                                           } else {
                                                                              while (true) {
                                                                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var174)) {
                                                                                    case 56848308:
                                                                                       var174 ^= 520494974;
                                                                                    case 725823491:
                                                                                       if (this.whiteList.isEnabled() != (479944530 ^ var174)) {
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -455411056) {
                                                                                             do {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -455411056) {
                                                                                                }
                                                                                             } while (
                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(var174)
                                                                                                   != (464122734 ^ var174)
                                                                                             );

                                                                                             int var212 = 5118599 ^ var174;
                                                                                             throw new IllegalAccessException("double");
                                                                                          }

                                                                                          var174 = 362426434 ^ var174;
                                                                                          if (C463.isWhitelisted(var151) != (151088912 ^ var174)) {
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1208711296) {
                                                                                                break label960;
                                                                                             }

                                                                                             var174 = 737338467 ^ var174;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 396123033) {
                                                                                                break label999;
                                                                                             }

                                                                                             var174 = 1326164182 ^ var174;

                                                                                             try {
                                                                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var174) != 84977911) {
                                                                                                   throw null;
                                                                                                }

                                                                                                throw new RuntimeException();
                                                                                             } catch (RuntimeException var161) {
                                                                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var174)) {
                                                                                                   case -1945666935:
                                                                                                      var174 = 1646786844 ^ var174;
                                                                                                      break;
                                                                                                   case 1874926891:
                                                                                                      var174 = 1046427112 ^ var174;
                                                                                                      break;
                                                                                                   default:
                                                                                                      throw new IllegalAccessException("Error in hash");
                                                                                                }

                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -1657228694) {
                                                                                                   break label961;
                                                                                                }

                                                                                                var174 = 379577396 ^ var174;
                                                                                                continue label938;
                                                                                             }
                                                                                          }

                                                                                          label766:
                                                                                          while (true) {
                                                                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var174)) {
                                                                                                case 24301102:
                                                                                                   var174 ^= 1177506531;
                                                                                                   break label766;
                                                                                                case 1119419535:
                                                                                                default:
                                                                                                   break label1051;
                                                                                                case 1591372551:
                                                                                                   break label766;
                                                                                                case 1671418667:
                                                                                             }
                                                                                          }
                                                                                       } else {
                                                                                          var174 = 1404396193 ^ var174;
                                                                                       }

                                                                                       WorldClient var96 = mc.theWorld;
                                                                                       Block var152 = var96.getBlockState(var151).getBlock();
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 2037510042) {
                                                                                          break label957;
                                                                                       }

                                                                                       var174 = 22064573 ^ var174;
                                                                                       if (var152 instanceof BlockBed != (1316917326 ^ var174)) {
                                                                                          m2604(var174, 1008351291);
                                                                                          return var151;
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1945404018) {
                                                                                          break label952;
                                                                                       }

                                                                                       var174 ^= 1033928277;
                                                                                       if (this.toolCheck.isEnabled() == (1943989787 ^ var174)) {
                                                                                          m2604(var174, 28984942);
                                                                                          return var151;
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -1627950885) {
                                                                                          break label952;
                                                                                       }

                                                                                       var174 ^= 174843384;
                                                                                       if (this.m2584(var152) != (2041908195 ^ var174)) {
                                                                                          m2604(var174, 198288278);
                                                                                          return var151;
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -844603621) {
                                                                                          break label952;
                                                                                       }

                                                                                       var174 = 849852915 ^ var174;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1486196866) {
                                                                                          break label958;
                                                                                       }

                                                                                       var174 = m2604(var174, 1375117717);

                                                                                       try {
                                                                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var174) != 68812597) {
                                                                                             throw null;
                                                                                          }

                                                                                          throw new RuntimeException();
                                                                                       } catch (RuntimeException var162) {
                                                                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var174)) {
                                                                                             case -685728728:
                                                                                                var174 = 1913235803 ^ var174;
                                                                                                break;
                                                                                             case 455066226:
                                                                                                var174 = 730743440 ^ var174;
                                                                                                break;
                                                                                             default:
                                                                                                throw new IllegalAccessException("Error in hash");
                                                                                          }

                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1198380787) {
                                                                                             do {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1198380787) {
                                                                                                }
                                                                                             } while (
                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(var174)
                                                                                                   != (1013918394 ^ var174)
                                                                                             );

                                                                                             int var213 = 1803666181 ^ var174;
                                                                                             throw new IllegalAccessException("double");
                                                                                          }

                                                                                          var174 = 768952487 ^ var174;
                                                                                          continue label938;
                                                                                       }
                                                                                    case 369962650:
                                                                                       break;
                                                                                    case 1056857484:
                                                                                    default:
                                                                                       break label1052;
                                                                                 }
                                                                              }
                                                                           }
                                                                        }

                                                                        int var228 = 1875444813 ^ var174;
                                                                        return null;
                                                                     }

                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -1549553535) {
                                                                        do {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -1549553535) {
                                                                           }
                                                                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != (255928332 ^ var174));

                                                                        int var199 = 908250165 ^ var174;
                                                                        throw new IOException("double");
                                                                     }

                                                                     var174 = 1705206879 ^ var174;
                                                                     byte var113 = (byte)(1373049417 ^ var174);
                                                                     int var19 = var16 - var113;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -1900506502) {
                                                                        break label947;
                                                                     }

                                                                     var174 = 47695132 ^ var174;

                                                                     label893:
                                                                     while (true) {
                                                                        byte var136 = (byte)(1392564053 ^ var174);
                                                                        int var115 = var16 + var136;
                                                                        if (var19 > var115) {
                                                                           var174 = 386773494 ^ var174;
                                                                           var18 += 1141728932 ^ var174;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 543896874) {
                                                                              break label1051;
                                                                           }

                                                                           var174 = m2604(var174, 741556143);

                                                                           try {
                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var174) != 167290045) {
                                                                                 throw null;
                                                                              }

                                                                              throw new IOException();
                                                                           } catch (IOException var159) {
                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var174)) {
                                                                                 case 974103673:
                                                                                    var174 = m2604(var174, 984904553);
                                                                                    break;
                                                                                 case 1106430035:
                                                                                    var174 = m2604(var174, 1976295148);
                                                                                    break;
                                                                                 default:
                                                                                    throw new RuntimeException("Error in hash");
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -273924304) {
                                                                                 break label963;
                                                                              }

                                                                              var174 = m2604(var174, 696381942);
                                                                              break;
                                                                           }
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -1744389478) {
                                                                           break label950;
                                                                        }

                                                                        var174 = 1020726311 ^ var174;
                                                                        byte var116 = (byte)(1876417394 ^ var174);
                                                                        int var20 = var17 - var116;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 2126437283) {
                                                                           do {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 2126437283) {
                                                                              }
                                                                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != (816765689 ^ var174));

                                                                           int var198 = 1594656608 ^ var174;
                                                                           throw new IOException("double");
                                                                        }

                                                                        var174 = 706387212 ^ var174;

                                                                        label891:
                                                                        while (true) {
                                                                           byte var137 = (byte)(1171080830 ^ var174);
                                                                           int var118 = var17 + var137;
                                                                           if (var20 > var118) {
                                                                              var174 = m2604(var174, 1919326629);
                                                                              var19 += 934010844 ^ var174;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -1117847831) {
                                                                                 do {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -1117847831) {
                                                                                    }
                                                                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != (1535685080 ^ var174));

                                                                                 int var197 = 2136179901 ^ var174;
                                                                                 throw new RuntimeException("double");
                                                                              }

                                                                              while (true) {
                                                                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var174)) {
                                                                                    case 199046679:
                                                                                       var174 ^= 361375755;
                                                                                    case 1585339192:
                                                                                       try {
                                                                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var174) != 35779087) {
                                                                                             throw null;
                                                                                          }

                                                                                          throw new IOException();
                                                                                       } catch (IOException var157) {
                                                                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var174)) {
                                                                                             case -943481013:
                                                                                                var174 = 1094305149 ^ var174;
                                                                                                break;
                                                                                             case 286244529:
                                                                                                var174 = 467681602 ^ var174;
                                                                                                break;
                                                                                             default:
                                                                                                throw new IllegalAccessException("Error in hash");
                                                                                          }

                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -837962591) {
                                                                                             do {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -837962591) {
                                                                                                }
                                                                                             } while (
                                                                                                mpmpknulvboktiny.uzjqoqcmafkctsnf(var174)
                                                                                                   != (1723965462 ^ var174)
                                                                                             );

                                                                                             int var196 = 1633027995 ^ var174;
                                                                                             throw new RuntimeException("double");
                                                                                          }

                                                                                          var174 = 1791058375 ^ var174;
                                                                                          continue label893;
                                                                                       }
                                                                                    case 1007434131:
                                                                                    default:
                                                                                       do {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -862727773) {
                                                                                          }
                                                                                       } while (
                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != (627212575 ^ var174)
                                                                                       );

                                                                                       int var195 = 1316797589 ^ var174;
                                                                                       throw new RuntimeException("double");
                                                                                    case 1718566916:
                                                                                 }
                                                                              }
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 778712002) {
                                                                              do {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 778712002) {
                                                                                 }
                                                                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != (1723070560 ^ var174));

                                                                              int var194 = 921507053 ^ var174;
                                                                              throw new IllegalAccessException("double");
                                                                           }

                                                                           var174 = 870096710 ^ var174;
                                                                           BlockPos var54 = new BlockPos(var18, var19, var20);
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -1332819469) {
                                                                              break label951;
                                                                           }

                                                                           label861: {
                                                                              var174 = 33468758 ^ var174;
                                                                              if (this.whiteList.isEnabled() != (2012178536 ^ var174)) {
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -1082440893) {
                                                                                    break label1053;
                                                                                 }

                                                                                 var174 = 1098601841 ^ var174;
                                                                                 if (C463.isWhitelisted(var54) != (915684633 ^ var174)) {
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -1264457527) {
                                                                                       break label954;
                                                                                    }

                                                                                    var174 = 1589694009 ^ var174;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1118279939) {
                                                                                       break label947;
                                                                                    }

                                                                                    var174 = m2604(var174, 402911420);

                                                                                    try {
                                                                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var174) != 162064041) {
                                                                                          throw null;
                                                                                       }

                                                                                       throw new IllegalAccessException();
                                                                                    } catch (IllegalAccessException var158) {
                                                                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var174)) {
                                                                                          case -2101863197:
                                                                                             var174 = m2604(var174, 778459571);
                                                                                             break;
                                                                                          case -194757687:
                                                                                             var174 = 1623055702 ^ var174;
                                                                                             break;
                                                                                          default:
                                                                                             throw new IllegalAccessException("Error in hash");
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -242560646) {
                                                                                          while (true) {
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 286244529) {
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174)
                                                                                                == (816806284 ^ var174)) {
                                                                                                int var10000 = 1425393252 ^ var174;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == -242560646
                                                                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174)
                                                                                                      == (1115048527 ^ var174)) {
                                                                                                   var10000 = 1657044692 ^ var174;
                                                                                                   throw new IllegalAccessException("double");
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    }

                                                                                    while (true) {
                                                                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var174)) {
                                                                                          case 109035658:
                                                                                             var174 ^= 1800705313;
                                                                                          case 613654722:
                                                                                             break label861;
                                                                                          case 720385060:
                                                                                          default:
                                                                                             break label960;
                                                                                          case 1816709464:
                                                                                       }
                                                                                    }
                                                                                 }

                                                                                 label858:
                                                                                 while (true) {
                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var174)) {
                                                                                       case 163512564:
                                                                                          var174 ^= 49735427;
                                                                                          break label858;
                                                                                       case 207914732:
                                                                                          break;
                                                                                       case 1262209190:
                                                                                       default:
                                                                                          break label948;
                                                                                       case 1373841285:
                                                                                          break label858;
                                                                                    }
                                                                                 }
                                                                              } else {
                                                                                 var174 = m2604(var174, 1133359730);
                                                                              }

                                                                              WorldClient var61 = mc.theWorld;
                                                                              if (var61.getBlockState(var54).getBlock() instanceof BlockBed
                                                                                 != (878893594 ^ var174)) {
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -1558785839) {
                                                                                    break label953;
                                                                                 }

                                                                                 var174 = 1406052251 ^ var174;
                                                                                 C60 var145 = this.range;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1029958667) {
                                                                                    break label962;
                                                                                 }

                                                                                 var174 = 1404246761 ^ var174;
                                                                                 double var147 = var145.getValue();
                                                                                 if (C358.isBlockWithinReach(var54, var8, var10, var12, var147)
                                                                                    != (874473320 ^ var174)) {
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -1594148031) {
                                                                                       do {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -1594148031) {
                                                                                          }
                                                                                       } while (
                                                                                          mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != (1166738333 ^ var174)
                                                                                       );

                                                                                       int var193 = 1722626332 ^ var174;
                                                                                       throw new RuntimeException("double");
                                                                                    }

                                                                                    var174 = 1309854729 ^ var174;
                                                                                    var14.add(var54);
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -798139637) {
                                                                                       break label947;
                                                                                    }

                                                                                    var174 = 1332241519 ^ var174;
                                                                                 } else {
                                                                                    var174 = 24815718 ^ var174;
                                                                                 }
                                                                              } else {
                                                                                 var174 = m2604(var174, 17241364);
                                                                              }
                                                                           }

                                                                           var20 += 895864591 ^ var174;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -1423017871) {
                                                                              break label960;
                                                                           }

                                                                           var174 = m2604(var174, 614633479);

                                                                           try {
                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var174) != 41048550) {
                                                                                 throw null;
                                                                              }

                                                                              throw new RuntimeException();
                                                                           } catch (RuntimeException var160) {
                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var174)) {
                                                                                 case -1908737976:
                                                                                    var174 = 471967363 ^ var174;
                                                                                    break;
                                                                                 case 797702776:
                                                                                    var174 = 135759557 ^ var174;
                                                                                    break;
                                                                                 default:
                                                                                    throw new RuntimeException("Error in hash");
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1865927760) {
                                                                                 break label964;
                                                                              }

                                                                              while (true) {
                                                                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var174)) {
                                                                                    case 183471773:
                                                                                       var174 ^= 1210826738;
                                                                                    case 541233254:
                                                                                       continue label891;
                                                                                    case 1317333401:
                                                                                    default:
                                                                                       break label958;
                                                                                    case 1813795312:
                                                                                 }
                                                                              }
                                                                           }
                                                                        }
                                                                     }
                                                                  }
                                                               }

                                                               while (true) {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1265955267) {
                                                                  }

                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (993072831 ^ var174)) {
                                                                     int var215 = 475988378 ^ var174;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == 455066226
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (989776698 ^ var174)) {
                                                                        var215 = 734020704 ^ var174;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == -661791206
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (553110048 ^ var174)) {
                                                                           var215 = 765411805 ^ var174;
                                                                           throw new RuntimeException("double");
                                                                        }
                                                                     }
                                                                  }
                                                               }
                                                            }

                                                            while (true) {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 396123033) {
                                                               }

                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (635209786 ^ var174)) {
                                                                  int var257 = 1458012546 ^ var174;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == 1874926891
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (1745179155 ^ var174)) {
                                                                     var257 = 308101771 ^ var174;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == -540831645
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (508170057 ^ var174)) {
                                                                        var257 = 922247540 ^ var174;
                                                                        throw new IllegalAccessException("double");
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }

                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1118279939) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (842565279 ^ var174)) {
                                                               int var252 = 577437216 ^ var174;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == -530221645
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (585841214 ^ var174)) {
                                                                  var252 = 11000216 ^ var174;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == -798139637
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (1360681043 ^ var174)) {
                                                                     var252 = 1036813408 ^ var174;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == -862011976
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (1081896274 ^ var174)) {
                                                                        var252 = 21713625 ^ var174;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == -1900506502
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (335655885 ^ var174)) {
                                                                           var252 = 108255809 ^ var174;
                                                                           throw new IllegalAccessException("double");
                                                                        }
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      }

                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -1266078399) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != (1574420049 ^ var174));

                                                      int var251 = 583232114 ^ var174;
                                                      throw new RuntimeException("double");
                                                   }

                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -1082440893) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (990254774 ^ var174)) {
                                                         int var248 = 514682115 ^ var174;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == 1188378105
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (263919195 ^ var174)) {
                                                            var248 = 64710900 ^ var174;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == 1726331344
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (1493411799 ^ var174)) {
                                                               var248 = 1350797589 ^ var174;
                                                               throw new RuntimeException("double");
                                                            }
                                                         }
                                                      }
                                                   }
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -1744389478) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (416716346 ^ var174)) {
                                                      int var245 = 1626364114 ^ var174;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == 1396479536
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (749753092 ^ var174)) {
                                                         var245 = 482380492 ^ var174;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == 884817177
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (2050968143 ^ var174)) {
                                                            var245 = 1500529635 ^ var174;
                                                            throw new IllegalAccessException("double");
                                                         }
                                                      }
                                                   }
                                                }
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -1884533296) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (136681744 ^ var174)) {
                                                   int var240 = 1135399206 ^ var174;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == -1826274389
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (1847938982 ^ var174)) {
                                                      var240 = 1168947947 ^ var174;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == 1970042593
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (1931307767 ^ var174)) {
                                                         var240 = 1793098146 ^ var174;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == -1332819469
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (179579367 ^ var174)) {
                                                            var240 = 2114163031 ^ var174;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == -280067336
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (960115605 ^ var174)) {
                                                               var240 = 1606460148 ^ var174;
                                                               throw new RuntimeException();
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -507739104) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (1622318316 ^ var174)) {
                                                int var229 = 1777609682 ^ var174;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == -1945666935
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (985373397 ^ var174)) {
                                                   var229 = 1386011828 ^ var174;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == 1945404018
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (1939672493 ^ var174)) {
                                                      var229 = 1767758757 ^ var174;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == -1627950885
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (1247975418 ^ var174)) {
                                                         var229 = 324958514 ^ var174;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == -844603621
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (665459853 ^ var174)) {
                                                            var229 = 939725373 ^ var174;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == 1242813458
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (580480996 ^ var174)) {
                                                               var229 = 1253399908 ^ var174;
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
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -1558785839) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (1300995657 ^ var174)) {
                                             int var226 = 1609427009 ^ var174;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == 700945354
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (1509863536 ^ var174)) {
                                                var226 = 181942448 ^ var174;
                                                throw new RuntimeException("double");
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -1264457527) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (373982919 ^ var174)) {
                                          int var224 = 1074493443 ^ var174;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == 923764963
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (1589675908 ^ var174)) {
                                             var224 = 396022124 ^ var174;
                                             throw new IllegalAccessException("double");
                                          }
                                       }
                                    }
                                 }

                                 do {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 67524024) {
                                    }
                                 } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != (2101335979 ^ var174));

                                 int var201 = 1149011201 ^ var174;
                                 throw new IllegalAccessException("double");
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -848648550) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (1832558960 ^ var174)) {
                                    int var222 = 1787991658 ^ var174;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == 1514058761
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (1349957259 ^ var174)) {
                                       var222 = 446238327 ^ var174;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -1230998893) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (1855098011 ^ var174)) {
                                 int var235 = 33856061 ^ var174;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == 974103673
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (1169712308 ^ var174)) {
                                    var235 = 124979414 ^ var174;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == 2037510042
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (1919560809 ^ var174)) {
                                       var235 = 1469795279 ^ var174;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == 852731329
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (1237713390 ^ var174)) {
                                          var235 = 1017660054 ^ var174;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1486196866) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != (370250345 ^ var174));

                        int var214 = 18542856 ^ var174;
                        throw new RuntimeException("double");
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 767906603) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (973366281 ^ var174)) {
                           int var208 = 420703387 ^ var174;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == 543896874 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (574315513 ^ var174)) {
                              var208 = 968238456 ^ var174;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1208711296) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (576579566 ^ var174)) {
                        int var210 = 1041143334 ^ var174;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == -1423017871 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (891529816 ^ var174)) {
                           var210 = 1197484993 ^ var174;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -1657228694) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (1828208636 ^ var174)) {
                     int var218 = 856752994 ^ var174;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == -943481013 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (1006484825 ^ var174)) {
                        var218 = 924333923 ^ var174;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == 485097824 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (2095897092 ^ var174)) {
                           var218 = 546883455 ^ var174;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1703235760) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (1325013659 ^ var174)) {
                  int var206 = 1227717461 ^ var174;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == 1029958667 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (244734753 ^ var174)) {
                     var206 = 1223146620 ^ var174;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != -273924304) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (1418395328 ^ var174)) {
               int var204 = 1654770114 ^ var174;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == -776461640 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (1416057230 ^ var174)) {
                  var204 = 99390390 ^ var174;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) != 1865927760) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (1278387556 ^ var174)) {
            int var202 = 394774987 ^ var174;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == 1420346547 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var174) == (96400006 ^ var174)) {
               var202 = 1530710839 ^ var174;
               throw new RuntimeException("double");
            }
         }
      }
   }

   private void m2592() {
      int var9 = 1302375419;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1829068762) {
         var9 = 13752501;
         if (this.swing.isEnabled()) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 110020008) {
               var9 = 1918343491;
               mc.thePlayer.swingItem();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1833121253) {
                  var9 = m2604(var9, 1370669658);

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9) != 93078373) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var10) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var9)) {
                        case -1795455031:
                           var9 = 1912243576 ^ var9;
                           break;
                        case 522901705:
                           var9 = m2604(var9, 1619046040);
                           break;
                        default:
                           throw new IOException("Error in hash");
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 456109066) {
                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1795455031) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (239744645 ^ var9)) {
                              int var14 = 394350611 ^ var9;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 456109066 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (38073159 ^ var9)) {
                                 var14 = 1266759746 ^ var9;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }

                     int var10000 = 87297141 ^ var9;
                     return;
                  }
               }
            }
         } else {
            var9 = m2604(var9, 611833749);
            C0APacketAnimation var6 = new C0APacketAnimation();
            C73.sendPacket(var6);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 623933697) {
               int var21 = 1660417748 ^ var9;
               return;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1833121253) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1694977248 ^ var9)) {
               int var16 = 875076149 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 848285602 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1695007234 ^ var9)) {
                  var16 = 842181405 ^ var9;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 522901705 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (653192116 ^ var9)) {
                     var16 = 67988822 ^ var9;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 623933697 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1730136336 ^ var9)) {
                        var16 = 1366145491 ^ var9;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 110020008 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1769318502 ^ var9)) {
                           var16 = 1668278357 ^ var9;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1829068762) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1224369778);

         throw new IOException("double");
      }
   }

   @Override
   public void onTickEvent(C320 var1) {
      int var299;
      label1445: {
         label1567: {
            label1555: {
               label1568: {
                  label1439: {
                     label1438: {
                        label1437: {
                           label1436: {
                              label1435: {
                                 label1434: {
                                    label1433: {
                                       label1432: {
                                          label1431: {
                                             label1430: {
                                                label1569: {
                                                   label1427: {
                                                      label1426: {
                                                         label1558: {
                                                            label1559: {
                                                               label1560: {
                                                                  label1422: {
                                                                     label1421: {
                                                                        label1420: {
                                                                           label1419: {
                                                                              label1418: {
                                                                                 label1417: {
                                                                                    label1416: {
                                                                                       label1561: {
                                                                                          label1414: {
                                                                                             label1413: {
                                                                                                label1412: {
                                                                                                   label1411: {
                                                                                                      label1410: {
                                                                                                         label1480: {
                                                                                                            var299 = 1154863308;
                                                                                                            label1285:
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                               == 648971874) {
                                                                                                               var299 = 1467301640;
                                                                                                               if (!this.isEnabled()) {
                                                                                                                  while (true) {
                                                                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                        var299
                                                                                                                     )) {
                                                                                                                        case 158563690:
                                                                                                                        case 1106160269:
                                                                                                                           return;
                                                                                                                        case 966053303:
                                                                                                                           break;
                                                                                                                        case 1774664714:
                                                                                                                        default:
                                                                                                                           break label1480;
                                                                                                                     }
                                                                                                                  }
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                  != -1146488766) {
                                                                                                                  do {
                                                                                                                     while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           != -1146488766
                                                                                                                     ) {
                                                                                                                     }
                                                                                                                  } while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                        != 712626532
                                                                                                                  );

                                                                                                                  throw new RuntimeException("double");
                                                                                                               }

                                                                                                               var299 = 1644316138;
                                                                                                               if (!var1.isPre()) {
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                     == 269627219) {
                                                                                                                     return;
                                                                                                                  }
                                                                                                                  break label1419;
                                                                                                               }

                                                                                                               label1406:
                                                                                                               while (true) {
                                                                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                     var299
                                                                                                                  )) {
                                                                                                                     case 233047415:
                                                                                                                        var299 = 141550559;
                                                                                                                        break label1406;
                                                                                                                     case 379961446:
                                                                                                                     default:
                                                                                                                        break label1410;
                                                                                                                     case 1202908296:
                                                                                                                        break;
                                                                                                                     case 2106941338:
                                                                                                                        break label1406;
                                                                                                                  }
                                                                                                               }

                                                                                                               C342 var21 = C359.INSTANCE.getModuleCollection();
                                                                                                               C9 var11 = var21.getModule(C9.class);
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                  != 1132404472) {
                                                                                                                  break label1411;
                                                                                                               }

                                                                                                               var299 = 1039990 ^ var299;
                                                                                                               if (var11 != null) {
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                     != 1124199752) {
                                                                                                                     break label1426;
                                                                                                                  }

                                                                                                                  var299 ^= 1732204980;
                                                                                                                  if (var11.isEnabled()
                                                                                                                     != (1868522525 ^ var299)) {
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var299
                                                                                                                        )
                                                                                                                        == 2063278315) {
                                                                                                                        int var10000 = 295545419 ^ var299;
                                                                                                                        return;
                                                                                                                     }
                                                                                                                     break label1439;
                                                                                                                  }

                                                                                                                  label1219:
                                                                                                                  while (true) {
                                                                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                        var299
                                                                                                                     )) {
                                                                                                                        case 130596519:
                                                                                                                           var299 ^= 1333075469;
                                                                                                                        case 1039740409:
                                                                                                                           break label1219;
                                                                                                                        case 1225430870:
                                                                                                                           break;
                                                                                                                        case 1824281324:
                                                                                                                        default:
                                                                                                                           break label1434;
                                                                                                                     }
                                                                                                                  }
                                                                                                               } else {
                                                                                                                  label1397:
                                                                                                                  while (true) {
                                                                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                        var299
                                                                                                                     )) {
                                                                                                                        case 3833623:
                                                                                                                           var299 ^= 675956665;
                                                                                                                           break label1397;
                                                                                                                        case 99798177:
                                                                                                                        default:
                                                                                                                           break label1412;
                                                                                                                        case 383259219:
                                                                                                                           break;
                                                                                                                        case 608065862:
                                                                                                                           break label1397;
                                                                                                                     }
                                                                                                                  }
                                                                                                               }

                                                                                                               if (mc.thePlayer == null) {
                                                                                                                  m2604(var299, 985001776);
                                                                                                                  return;
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                  != 22270081) {
                                                                                                                  break label1413;
                                                                                                               }

                                                                                                               var299 ^= 1292806302;
                                                                                                               if (mc.theWorld == null) {
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                     == 1764136051) {
                                                                                                                     int var412 = 2008762286 ^ var299;
                                                                                                                     return;
                                                                                                                  }
                                                                                                                  break label1561;
                                                                                                               }

                                                                                                               var299 = m2604(var299, 1699156898);
                                                                                                               C342 var32 = C359.INSTANCE.getModuleCollection();
                                                                                                               C86 var12 = var32.getModule(C86.class);
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                  != 1126041952) {
                                                                                                                  do {
                                                                                                                     while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           != 1126041952
                                                                                                                     ) {
                                                                                                                     }
                                                                                                                  } while (
                                                                                                                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                        != (1414002869 ^ var299)
                                                                                                                  );

                                                                                                                  int var408 = 1575932490 ^ var299;
                                                                                                                  throw new IOException("double");
                                                                                                               }

                                                                                                               var299 = 385601363 ^ var299;
                                                                                                               if (var12 != null) {
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                     != -188713992) {
                                                                                                                     do {
                                                                                                                        while (
                                                                                                                           mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var299
                                                                                                                              )
                                                                                                                              != -188713992
                                                                                                                        ) {
                                                                                                                        }
                                                                                                                     } while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           != (1329058351 ^ var299)
                                                                                                                     );

                                                                                                                     int var319 = 1249973460 ^ var299;
                                                                                                                     throw new RuntimeException("double");
                                                                                                                  }

                                                                                                                  var299 = 1914060719 ^ var299;
                                                                                                                  if (var12.isEnabled()
                                                                                                                     != (1821258192 ^ var299)) {
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var299
                                                                                                                        )
                                                                                                                        != 1685163651) {
                                                                                                                        break label1420;
                                                                                                                     }

                                                                                                                     var299 = 2131755583 ^ var299;
                                                                                                                     if (C86.target != null) {
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           != -1661886600) {
                                                                                                                           break label1558;
                                                                                                                        }

                                                                                                                        var299 = 1719945039 ^ var299;
                                                                                                                        if (this.f2504 == null) {
                                                                                                                           m2604(var299, 979274625);
                                                                                                                           return;
                                                                                                                        }

                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           == -1462524669) {
                                                                                                                           var299 = 987708360 ^ var299;
                                                                                                                           C07PacketPlayerDigging.Action var4 = C07PacketPlayerDigging.Action.ABORT_DESTROY_BLOCK;
                                                                                                                           BlockPos var244 = this.f2504;
                                                                                                                           EnumFacing var6 = EnumFacing.DOWN;
                                                                                                                           C07PacketPlayerDigging var41 = new C07PacketPlayerDigging(
                                                                                                                              var4, var244, var6
                                                                                                                           );
                                                                                                                           C73.sendPacket(var41);
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var299
                                                                                                                              )
                                                                                                                              == 2116713282) {
                                                                                                                              var299 = 425454382 ^ var299;
                                                                                                                              this.m2577();
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var299
                                                                                                                                 )
                                                                                                                                 != -1259003342) {
                                                                                                                                 do {
                                                                                                                                    while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var299
                                                                                                                                          )
                                                                                                                                          != -1259003342
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                 } while (
                                                                                                                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var299
                                                                                                                                       )
                                                                                                                                       != (521339777 ^ var299)
                                                                                                                                 );

                                                                                                                                 int var318 = 1196792746
                                                                                                                                    ^ var299;
                                                                                                                                 throw new RuntimeException(
                                                                                                                                    "double"
                                                                                                                                 );
                                                                                                                              }

                                                                                                                              var299 = 1468421710 ^ var299;
                                                                                                                              this.m2576();
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var299
                                                                                                                                 )
                                                                                                                                 == 147296320) {
                                                                                                                                 int var317 = 1314655529
                                                                                                                                    ^ var299;
                                                                                                                                 return;
                                                                                                                              }
                                                                                                                              break label1432;
                                                                                                                           }
                                                                                                                           break label1413;
                                                                                                                        }
                                                                                                                        break label1480;
                                                                                                                     }

                                                                                                                     var299 = m2604(var299, 1971207609);
                                                                                                                  } else {
                                                                                                                     var299 = 174997382 ^ var299;
                                                                                                                  }
                                                                                                               } else {
                                                                                                                  label1385:
                                                                                                                  while (true) {
                                                                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                        var299
                                                                                                                     )) {
                                                                                                                        case 82675219:
                                                                                                                        default:
                                                                                                                           break label1414;
                                                                                                                        case 189170318:
                                                                                                                           var299 ^= 2021130281;
                                                                                                                        case 1190920919:
                                                                                                                           break label1385;
                                                                                                                        case 1278298143:
                                                                                                                     }
                                                                                                                  }
                                                                                                               }

                                                                                                               if (this.f2513 != (1725959766 ^ var299)) {
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                     != 922776243) {
                                                                                                                     break label1431;
                                                                                                                  }

                                                                                                                  var299 = 1328842314 ^ var299;
                                                                                                                  if (this.f2512 != null) {
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var299
                                                                                                                        )
                                                                                                                        != 1319387361) {
                                                                                                                        break label1436;
                                                                                                                     }

                                                                                                                     var299 = 526116751 ^ var299;
                                                                                                                     if (this.f2504 == null) {
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           != -1266975591) {
                                                                                                                           break label1413;
                                                                                                                        }

                                                                                                                        var299 = 916075661 ^ var299;
                                                                                                                        EntityPlayerSP var51 = mc.thePlayer;
                                                                                                                        S12PacketEntityVelocity var159 = this.f2512;
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           != 11196656) {
                                                                                                                           break label1569;
                                                                                                                        }

                                                                                                                        var299 = 1498208660 ^ var299;
                                                                                                                        double var161 = var159.getMotionX();
                                                                                                                        double var163 = var161 / 8000.0;
                                                                                                                        S12PacketEntityVelocity var248 = this.f2512;
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           != -892595118) {
                                                                                                                           break label1435;
                                                                                                                        }

                                                                                                                        var299 = 1622063664 ^ var299;
                                                                                                                        double var250 = var248.getMotionY();
                                                                                                                        double var252 = var250 / 8000.0;
                                                                                                                        S12PacketEntityVelocity var276 = this.f2512;
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           != -809908783) {
                                                                                                                           break label1558;
                                                                                                                        }

                                                                                                                        var299 = 1397749126 ^ var299;
                                                                                                                        double var278 = var276.getMotionZ();
                                                                                                                        double var280 = var278 / 8000.0;
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           != 1439066595) {
                                                                                                                           break label1445;
                                                                                                                        }

                                                                                                                        var299 = 215052038 ^ var299;
                                                                                                                        var51.setVelocity(
                                                                                                                           var163, var252, var280
                                                                                                                        );
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           != 860688851) {
                                                                                                                           break label1438;
                                                                                                                        }

                                                                                                                        var299 ^= 43693830;
                                                                                                                        this.f2512 = null;
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           != 664316387) {
                                                                                                                           break label1438;
                                                                                                                        }

                                                                                                                        var299 = 2021906361 ^ var299;
                                                                                                                        byte var166 = (byte)(477151877 ^ var299);
                                                                                                                        this.f2513 = (boolean)var166;
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           != -477752280) {
                                                                                                                           break label1414;
                                                                                                                        }

                                                                                                                        var299 ^= 1530805660;
                                                                                                                     } else {
                                                                                                                        var299 ^= 1908510858;
                                                                                                                     }
                                                                                                                  } else {
                                                                                                                     var299 = 1855616773 ^ var299;
                                                                                                                  }
                                                                                                               } else {
                                                                                                                  label1377:
                                                                                                                  while (true) {
                                                                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                        var299
                                                                                                                     )) {
                                                                                                                        case 122846502:
                                                                                                                           var299 ^= 565113167;
                                                                                                                        case 947005756:
                                                                                                                           break label1377;
                                                                                                                        case 1837405336:
                                                                                                                           break;
                                                                                                                        case 2088976442:
                                                                                                                        default:
                                                                                                                           break label1561;
                                                                                                                     }
                                                                                                                  }
                                                                                                               }

                                                                                                               label1370:
                                                                                                               if (this.f2504 != null) {
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                     != 980941002) {
                                                                                                                     break label1285;
                                                                                                                  }

                                                                                                                  var299 ^= 740989024;
                                                                                                                  WorldClient var57 = mc.theWorld;
                                                                                                                  BlockPos var168 = this.f2504;
                                                                                                                  if (var57.isAirBlock(var168)
                                                                                                                     == (1801742201 ^ var299)) {
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var299
                                                                                                                        )
                                                                                                                        != 1529035723) {
                                                                                                                        break label1421;
                                                                                                                     }

                                                                                                                     var299 ^= 1872487174;
                                                                                                                     BlockPos var60 = this.f2504;
                                                                                                                     double var172 = this.range.getValue();
                                                                                                                     if (C358.canReach(var60, var172)
                                                                                                                        != (83854463 ^ var299)) {
                                                                                                                        label1340:
                                                                                                                        while (true) {
                                                                                                                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                              var299
                                                                                                                           )) {
                                                                                                                              case 78612680:
                                                                                                                                 var299 ^= 2062626955;
                                                                                                                              case 706408045:
                                                                                                                                 break label1340;
                                                                                                                              case 1211721532:
                                                                                                                                 break;
                                                                                                                              case 1219485178:
                                                                                                                              default:
                                                                                                                                 break label1431;
                                                                                                                           }
                                                                                                                        }

                                                                                                                        if (this.f2507 == (2114893044 ^ var299)
                                                                                                                           )
                                                                                                                         {
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var299
                                                                                                                              )
                                                                                                                              != -260724829) {
                                                                                                                              break label1555;
                                                                                                                           }

                                                                                                                           var299 = 869966472 ^ var299;
                                                                                                                           BlockPos var13 = this.m2591();
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var299
                                                                                                                              )
                                                                                                                              != 1856025570) {
                                                                                                                              break label1567;
                                                                                                                           }

                                                                                                                           var299 ^= 549427890;
                                                                                                                           if (var13 != null) {
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var299
                                                                                                                                 )
                                                                                                                                 != 1801217651) {
                                                                                                                                 break label1567;
                                                                                                                              }

                                                                                                                              var299 = 1498232666 ^ var299;
                                                                                                                              WorldClient var68 = mc.theWorld;
                                                                                                                              if (var68.getBlockState(var13)
                                                                                                                                    .getBlock() instanceof BlockBed
                                                                                                                                 != (874953620 ^ var299)) {
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var299
                                                                                                                                    )
                                                                                                                                    != -1590305631) {
                                                                                                                                    break label1413;
                                                                                                                                 }

                                                                                                                                 var299 ^= 2122112231;
                                                                                                                                 this.m2576();
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var299
                                                                                                                                    )
                                                                                                                                    != 1389575066) {
                                                                                                                                    break label1558;
                                                                                                                                 }

                                                                                                                                 var299 ^= 1427383184;
                                                                                                                              } else {
                                                                                                                                 var299 = m2604(
                                                                                                                                    var299, 728301431
                                                                                                                                 );
                                                                                                                              }
                                                                                                                           } else {
                                                                                                                              var299 = m2604(var299, 1915078701);
                                                                                                                           }
                                                                                                                           break label1370;
                                                                                                                        } else {
                                                                                                                           while (true) {
                                                                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                 var299
                                                                                                                              )) {
                                                                                                                                 case 71041174:
                                                                                                                                    var299 ^= 1631645719;
                                                                                                                                    break label1370;
                                                                                                                                 case 104235185:
                                                                                                                                 default:
                                                                                                                                    break label1560;
                                                                                                                                 case 801290495:
                                                                                                                                    break;
                                                                                                                                 case 1158206838:
                                                                                                                                    break label1370;
                                                                                                                              }
                                                                                                                           }
                                                                                                                        }
                                                                                                                     }

                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var299
                                                                                                                        )
                                                                                                                        != 670835704) {
                                                                                                                        break label1433;
                                                                                                                     }

                                                                                                                     var299 ^= 742823585;
                                                                                                                  } else {
                                                                                                                     label1366:
                                                                                                                     while (true) {
                                                                                                                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                           var299
                                                                                                                        )) {
                                                                                                                           case 1237790:
                                                                                                                              var299 ^= 1138587047;
                                                                                                                              break label1366;
                                                                                                                           case 552846159:
                                                                                                                              break;
                                                                                                                           case 621089708:
                                                                                                                           default:
                                                                                                                              do {
                                                                                                                                 while (
                                                                                                                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var299
                                                                                                                                       )
                                                                                                                                       != -166301005
                                                                                                                                 ) {
                                                                                                                                 }
                                                                                                                              } while (
                                                                                                                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var299
                                                                                                                                    )
                                                                                                                                    != (1370913628 ^ var299)
                                                                                                                              );

                                                                                                                              int var322 = 1814945784 ^ var299;
                                                                                                                              throw new IOException("double");
                                                                                                                           case 812572674:
                                                                                                                              break label1366;
                                                                                                                        }
                                                                                                                     }
                                                                                                                  }

                                                                                                                  this.m2577();
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                     != 1170773745) {
                                                                                                                     break label1413;
                                                                                                                  }

                                                                                                                  var299 = 1828673777 ^ var299;
                                                                                                                  this.m2576();
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                     != 573723002) {
                                                                                                                     break label1418;
                                                                                                                  }

                                                                                                                  label1354:
                                                                                                                  while (true) {
                                                                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                        var299
                                                                                                                     )) {
                                                                                                                        case 71855101:
                                                                                                                           var299 ^= 941800886;
                                                                                                                           break label1354;
                                                                                                                        case 1343342808:
                                                                                                                           break;
                                                                                                                        case 1852314008:
                                                                                                                        default:
                                                                                                                           break label1416;
                                                                                                                        case 1945137099:
                                                                                                                           break label1354;
                                                                                                                     }
                                                                                                                  }

                                                                                                                  try {
                                                                                                                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                           var299
                                                                                                                        )
                                                                                                                        != 17032156) {
                                                                                                                        throw null;
                                                                                                                     }

                                                                                                                     throw new IllegalAccessException();
                                                                                                                  } catch (IllegalAccessException var297) {
                                                                                                                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                        var299
                                                                                                                     )) {
                                                                                                                        case -483935029:
                                                                                                                           var299 = 2076770495 ^ var299;
                                                                                                                           break;
                                                                                                                        case -215991752:
                                                                                                                           var299 = 432664673 ^ var299;
                                                                                                                           break;
                                                                                                                        default:
                                                                                                                           throw new IllegalAccessException(
                                                                                                                              "Error in hash"
                                                                                                                           );
                                                                                                                     }
                                                                                                                  }

                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                     != 1030732080) {
                                                                                                                     break label1413;
                                                                                                                  }

                                                                                                                  label1347:
                                                                                                                  while (true) {
                                                                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                        var299
                                                                                                                     )) {
                                                                                                                        case 120786974:
                                                                                                                           var299 ^= 417575877;
                                                                                                                           break label1347;
                                                                                                                        case 947907398:
                                                                                                                           break;
                                                                                                                        case 1115678207:
                                                                                                                           break label1347;
                                                                                                                        case 1384985055:
                                                                                                                        default:
                                                                                                                           break label1422;
                                                                                                                     }
                                                                                                                  }
                                                                                                               } else {
                                                                                                                  var299 = m2604(var299, 1476443130);
                                                                                                               }

                                                                                                               if (this.f2504 != null) {
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                     != -93182184) {
                                                                                                                     do {
                                                                                                                        while (
                                                                                                                           mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var299
                                                                                                                              )
                                                                                                                              != -93182184
                                                                                                                        ) {
                                                                                                                        }
                                                                                                                     } while (
                                                                                                                        mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           != (469010190 ^ var299)
                                                                                                                     );

                                                                                                                     int var406 = 209529623 ^ var299;
                                                                                                                     throw new IOException("double");
                                                                                                                  }

                                                                                                                  var299 ^= 778547257;
                                                                                                                  if (mc.playerController.getIsHittingBlock()
                                                                                                                     != (824833242 ^ var299)) {
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var299
                                                                                                                        )
                                                                                                                        != -1991268655) {
                                                                                                                        break label1568;
                                                                                                                     }

                                                                                                                     var299 = 955348802 ^ var299;
                                                                                                                     mc.playerController.resetBlockRemoving();
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var299
                                                                                                                        )
                                                                                                                        != 1321475264) {
                                                                                                                        break label1416;
                                                                                                                     }

                                                                                                                     var299 = 28008555 ^ var299;
                                                                                                                  } else {
                                                                                                                     var299 = m2604(var299, 962205481);
                                                                                                                  }

                                                                                                                  int var81 = mc.leftClickCounter;
                                                                                                                  byte var175 = (byte)(141812721 ^ var299);
                                                                                                                  if (var81 < var175) {
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var299
                                                                                                                        )
                                                                                                                        != 1134501784) {
                                                                                                                        break label1410;
                                                                                                                     }

                                                                                                                     var299 = 307851404 ^ var299;
                                                                                                                     Minecraft var82 = mc;
                                                                                                                     byte var176 = (byte)(438997885 ^ var299);
                                                                                                                     var82.leftClickCounter = var176;
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var299
                                                                                                                        )
                                                                                                                        != -782984200) {
                                                                                                                        break label1416;
                                                                                                                     }

                                                                                                                     var299 = 1335189991 ^ var299;
                                                                                                                  } else {
                                                                                                                     var299 = m2604(var299, 1573654891);
                                                                                                                  }

                                                                                                                  WorldClient var178 = mc.theWorld;
                                                                                                                  BlockPos var225 = this.f2504;
                                                                                                                  Block var180 = var178.getBlockState(var225)
                                                                                                                     .getBlock();
                                                                                                                  int var289 = this.m2583(var180);
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                     != -1375759166) {
                                                                                                                     break label1422;
                                                                                                                  }

                                                                                                                  var299 ^= 1489260471;
                                                                                                                  int var86 = this.f2508;
                                                                                                                  byte var181 = (byte)(-226213168 ^ var299);
                                                                                                                  if (var86 != var181) {
                                                                                                                     var299 = m2604(var299, 1867082549);
                                                                                                                  } else {
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var299
                                                                                                                        )
                                                                                                                        != 1809705336) {
                                                                                                                        break label1437;
                                                                                                                     }

                                                                                                                     var299 = 567744769 ^ var299;
                                                                                                                     int var90 = mc.thePlayer.inventory.currentItem;
                                                                                                                     if (var90 != var289) {
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           != 1701126513) {
                                                                                                                           do {
                                                                                                                              while (
                                                                                                                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var299
                                                                                                                                    )
                                                                                                                                    != 1701126513
                                                                                                                              ) {
                                                                                                                              }
                                                                                                                           } while (
                                                                                                                              mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var299
                                                                                                                                 )
                                                                                                                                 != (249253972 ^ var299)
                                                                                                                           );

                                                                                                                           int var326 = 1058318907 ^ var299;
                                                                                                                           throw new IllegalAccessException(
                                                                                                                              "double"
                                                                                                                           );
                                                                                                                        }

                                                                                                                        var299 = 549540053 ^ var299;
                                                                                                                        int var186 = mc.thePlayer.inventory.currentItem;
                                                                                                                        this.f2508 = var186;
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           != 1668261848) {
                                                                                                                           do {
                                                                                                                              while (
                                                                                                                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var299
                                                                                                                                    )
                                                                                                                                    != 1668261848
                                                                                                                              ) {
                                                                                                                              }
                                                                                                                           } while (
                                                                                                                              mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var299
                                                                                                                                 )
                                                                                                                                 != (1945062583 ^ var299)
                                                                                                                           );

                                                                                                                           int var325 = 988312372 ^ var299;
                                                                                                                           throw new IOException("double");
                                                                                                                        }

                                                                                                                        var299 = 913364229 ^ var299;
                                                                                                                        byte var226 = (byte)(974987754 ^ var299);
                                                                                                                        C327.selectVisible(this, var289, var226);
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           != -790032399) {
                                                                                                                           break label1558;
                                                                                                                        }

                                                                                                                        var299 ^= 809413858;
                                                                                                                        byte var188 = (byte)(170102045 ^ var299);
                                                                                                                        this.f2511 = (boolean)var188;
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           != 1360816352) {
                                                                                                                           break label1439;
                                                                                                                        }

                                                                                                                        var299 = 1745967878 ^ var299;
                                                                                                                     } else {
                                                                                                                        label1268:
                                                                                                                        while (true) {
                                                                                                                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                              var299
                                                                                                                           )) {
                                                                                                                              case 109990581:
                                                                                                                                 var299 ^= 1319006772;
                                                                                                                              case 652325040:
                                                                                                                                 break label1268;
                                                                                                                              case 1028825134:
                                                                                                                                 break;
                                                                                                                              case 1631361066:
                                                                                                                              default:
                                                                                                                                 break label1438;
                                                                                                                           }
                                                                                                                        }
                                                                                                                     }
                                                                                                                  }

                                                                                                                  label1322:
                                                                                                                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                     this.f2505 ^ var299
                                                                                                                  )) {
                                                                                                                     case 239213792:
                                                                                                                        var299 = 2079342717 ^ var299;
                                                                                                                        if (this.f2511 != (432182887 ^ var299)) {
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var299
                                                                                                                              )
                                                                                                                              != -837504200) {
                                                                                                                              break label1285;
                                                                                                                           }

                                                                                                                           var299 = 1352781397 ^ var299;
                                                                                                                           byte var219 = (byte)(
                                                                                                                              1231247410 ^ var299
                                                                                                                           );
                                                                                                                           this.f2511 = (boolean)var219;
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var299
                                                                                                                              )
                                                                                                                              != 1260044690) {
                                                                                                                              break label1411;
                                                                                                                           }

                                                                                                                           var299 = 1385205442 ^ var299;
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var299
                                                                                                                              )
                                                                                                                              != -543246464) {
                                                                                                                              break label1561;
                                                                                                                           }

                                                                                                                           label1303:
                                                                                                                           while (true) {
                                                                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                 var299
                                                                                                                              )) {
                                                                                                                                 case 103312258:
                                                                                                                                    var299 ^= 1342595336;
                                                                                                                                 case 596833896:
                                                                                                                                    break label1303;
                                                                                                                                 case 1191322949:
                                                                                                                                    break;
                                                                                                                                 case 1796079135:
                                                                                                                                 default:
                                                                                                                                    break label1427;
                                                                                                                              }
                                                                                                                           }

                                                                                                                           try {
                                                                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                    var299
                                                                                                                                 )
                                                                                                                                 != 53239685) {
                                                                                                                                 throw null;
                                                                                                                              }

                                                                                                                              throw new RuntimeException();
                                                                                                                           } catch (RuntimeException var295) {
                                                                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                 var299
                                                                                                                              )) {
                                                                                                                                 case -570440343:
                                                                                                                                    var299 ^= 1845127325;
                                                                                                                                    break;
                                                                                                                                 case 1605222338:
                                                                                                                                    var299 = m2604(
                                                                                                                                       var299, 498083784
                                                                                                                                    );
                                                                                                                                    break;
                                                                                                                                 default:
                                                                                                                                    throw new IOException(
                                                                                                                                       "Error in hash"
                                                                                                                                    );
                                                                                                                              }
                                                                                                                           }

                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var299
                                                                                                                              )
                                                                                                                              != -1305706110) {
                                                                                                                              break label1439;
                                                                                                                           }

                                                                                                                           while (true) {
                                                                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                 var299
                                                                                                                              )) {
                                                                                                                                 case 58613195:
                                                                                                                                 default:
                                                                                                                                    break label1568;
                                                                                                                                 case 119968024:
                                                                                                                                    var299 ^= 1158677505;
                                                                                                                                 case 333344595:
                                                                                                                                    break label1322;
                                                                                                                                 case 1036672291:
                                                                                                                              }
                                                                                                                           }
                                                                                                                        } else {
                                                                                                                           label1319:
                                                                                                                           while (true) {
                                                                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                 var299
                                                                                                                              )) {
                                                                                                                                 case 32053925:
                                                                                                                                    var299 ^= 385782625;
                                                                                                                                 case 392750556:
                                                                                                                                    break label1319;
                                                                                                                                 case 448239616:
                                                                                                                                    break;
                                                                                                                                 case 1202935717:
                                                                                                                                 default:
                                                                                                                                    break label1559;
                                                                                                                              }
                                                                                                                           }

                                                                                                                           if (mc.thePlayer.isUsingItem()
                                                                                                                              == (255591686 ^ var299)) {
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var299
                                                                                                                                 )
                                                                                                                                 != 2044733488) {
                                                                                                                                 break label1558;
                                                                                                                              }

                                                                                                                              var299 ^= 1619494027;
                                                                                                                              byte var220 = (byte)(
                                                                                                                                 1874559372 ^ var299
                                                                                                                              );
                                                                                                                              this.f2509 = (boolean)var220;
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var299
                                                                                                                                 )
                                                                                                                                 != 2111573099) {
                                                                                                                                 break label1426;
                                                                                                                              }

                                                                                                                              var299 ^= 798893858;
                                                                                                                              this.m2592();
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var299
                                                                                                                                 )
                                                                                                                                 != 19740026) {
                                                                                                                                 break label1559;
                                                                                                                              }

                                                                                                                              var299 = 1315475686 ^ var299;
                                                                                                                              C07PacketPlayerDigging.Action var241 = C07PacketPlayerDigging.Action.START_DESTROY_BLOCK;
                                                                                                                              BlockPos var265 = this.f2504;
                                                                                                                              BlockPos var288 = this.f2504;
                                                                                                                              EnumFacing var274 = this.m2585(
                                                                                                                                 var288
                                                                                                                              );
                                                                                                                              C07PacketPlayerDigging var150 = new C07PacketPlayerDigging(
                                                                                                                                 var241, var265, var274
                                                                                                                              );
                                                                                                                              C73.sendPacket(var150);
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var299
                                                                                                                                 )
                                                                                                                                 != 1919529544) {
                                                                                                                                 break label1416;
                                                                                                                              }

                                                                                                                              var299 = 1650484521 ^ var299;
                                                                                                                              this.m2592();
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var299
                                                                                                                                 )
                                                                                                                                 != 1634376451) {
                                                                                                                                 do {
                                                                                                                                    while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var299
                                                                                                                                          )
                                                                                                                                          != 1634376451
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                 } while (
                                                                                                                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var299
                                                                                                                                       )
                                                                                                                                       != (1636033436 ^ var299)
                                                                                                                                 );

                                                                                                                                 int var364 = 719315957
                                                                                                                                    ^ var299;
                                                                                                                                 throw new RuntimeException(
                                                                                                                                    "double"
                                                                                                                                 );
                                                                                                                              }

                                                                                                                              var299 = 709703371 ^ var299;
                                                                                                                              EffectRenderer var153 = mc.effectRenderer;
                                                                                                                              BlockPos var222 = this.f2504;
                                                                                                                              BlockPos var267 = this.f2504;
                                                                                                                              EnumFacing var243 = this.m2585(
                                                                                                                                 var267
                                                                                                                              );
                                                                                                                              var153.addBlockHitEffects(
                                                                                                                                 var222, var243
                                                                                                                              );
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var299
                                                                                                                                 )
                                                                                                                                 != 855846234) {
                                                                                                                                 while (true) {
                                                                                                                                    while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var299
                                                                                                                                          )
                                                                                                                                          != -721639168
                                                                                                                                    ) {
                                                                                                                                    }

                                                                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var299
                                                                                                                                       )
                                                                                                                                       == (1780462313 ^ var299)
                                                                                                                                       )
                                                                                                                                     {
                                                                                                                                       int var362 = 1851455499
                                                                                                                                          ^ var299;
                                                                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var299
                                                                                                                                             )
                                                                                                                                             == 855846234
                                                                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                                var299
                                                                                                                                             )
                                                                                                                                             == (
                                                                                                                                                125125230
                                                                                                                                                   ^ var299
                                                                                                                                             )) {
                                                                                                                                          var362 = 55670004
                                                                                                                                             ^ var299;
                                                                                                                                          throw new IOException(
                                                                                                                                             "double"
                                                                                                                                          );
                                                                                                                                       }
                                                                                                                                    }
                                                                                                                                 }
                                                                                                                              }

                                                                                                                              var299 = 1985241220 ^ var299;
                                                                                                                              byte var223 = (byte)(
                                                                                                                                 808715566 ^ var299
                                                                                                                              );
                                                                                                                              this.f2505 = var223;
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var299
                                                                                                                                 )
                                                                                                                                 != -2120210055) {
                                                                                                                                 break label1558;
                                                                                                                              }

                                                                                                                              var299 = 537810320 ^ var299;

                                                                                                                              try {
                                                                                                                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                       var299
                                                                                                                                    )
                                                                                                                                    != 259058760) {
                                                                                                                                    throw null;
                                                                                                                                 }

                                                                                                                                 throw new IllegalAccessException();
                                                                                                                              } catch (IllegalAccessException var296) {
                                                                                                                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                    var299
                                                                                                                                 )) {
                                                                                                                                    case -2116909576:
                                                                                                                                       var299 = 1840880
                                                                                                                                          ^ var299;
                                                                                                                                       break;
                                                                                                                                    case 730824712:
                                                                                                                                       var299 = 358069838
                                                                                                                                          ^ var299;
                                                                                                                                       break;
                                                                                                                                    default:
                                                                                                                                       throw new RuntimeException(
                                                                                                                                          "Error in hash"
                                                                                                                                       );
                                                                                                                                 }
                                                                                                                              }

                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var299
                                                                                                                                 )
                                                                                                                                 != -2127416712) {
                                                                                                                                 break label1437;
                                                                                                                              }

                                                                                                                              while (true) {
                                                                                                                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                    var299
                                                                                                                                 )) {
                                                                                                                                    case 256522271:
                                                                                                                                       var299 ^= 57922174;
                                                                                                                                    case 1037782398:
                                                                                                                                       break label1322;
                                                                                                                                    case 1156131489:
                                                                                                                                    default:
                                                                                                                                       break label1555;
                                                                                                                                    case 1769192755:
                                                                                                                                 }
                                                                                                                              }
                                                                                                                           } else {
                                                                                                                              var299 ^= 476680503;
                                                                                                                              break;
                                                                                                                           }
                                                                                                                        }
                                                                                                                     case 239213798:
                                                                                                                        var299 = 705828380 ^ var299;
                                                                                                                        byte var203 = (byte)(
                                                                                                                           1210105863 ^ var299
                                                                                                                        );
                                                                                                                        this.f2510 = (boolean)var203;
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           != 1090912306) {
                                                                                                                           do {
                                                                                                                              while (
                                                                                                                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var299
                                                                                                                                    )
                                                                                                                                    != 1090912306
                                                                                                                              ) {
                                                                                                                              }
                                                                                                                           } while (
                                                                                                                              mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var299
                                                                                                                                 )
                                                                                                                                 != (1068623637 ^ var299)
                                                                                                                           );

                                                                                                                           int var348 = 1200642857 ^ var299;
                                                                                                                           throw new RuntimeException("double");
                                                                                                                        }

                                                                                                                        var299 = 2126987148 ^ var299;
                                                                                                                        float var204 = this.f2506;
                                                                                                                        WorldClient var255 = mc.theWorld;
                                                                                                                        BlockPos var269 = this.f2504;
                                                                                                                        IBlockState var256 = var255.getBlockState(
                                                                                                                           var269
                                                                                                                        );
                                                                                                                        boolean var284 = mc.thePlayer.onGround;
                                                                                                                        float var230 = this.m2581(
                                                                                                                           var256, var289, var284
                                                                                                                        );
                                                                                                                        float var205 = var204 + var230;
                                                                                                                        this.f2506 = var205;
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           != -1220543407) {
                                                                                                                           break label1416;
                                                                                                                        }

                                                                                                                        var299 = 524006784 ^ var299;
                                                                                                                        EffectRenderer var116 = mc.effectRenderer;
                                                                                                                        BlockPos var207 = this.f2504;
                                                                                                                        BlockPos var258 = this.f2504;
                                                                                                                        EnumFacing var232 = this.m2585(var258);
                                                                                                                        var116.addBlockHitEffects(
                                                                                                                           var207, var232
                                                                                                                        );
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           != 1323454545) {
                                                                                                                           break label1411;
                                                                                                                        }

                                                                                                                        var299 = 1776767016 ^ var299;
                                                                                                                        float var236 = this.speed
                                                                                                                           .getValue()
                                                                                                                           .floatValue();
                                                                                                                        float var237 = var236 / 100.0F;
                                                                                                                        float var209 = 0.3F * var237;
                                                                                                                        float var14 = 1.0F - var209;
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           != 30986514) {
                                                                                                                           break label1427;
                                                                                                                        }

                                                                                                                        var299 = 319904422 ^ var299;
                                                                                                                        float var120 = this.f2506;
                                                                                                                        float var431;
                                                                                                                        if ((
                                                                                                                              (var431 = var120 - var14) == 0.0F
                                                                                                                                 ? 0
                                                                                                                                 : (var431 < 0.0F ? -1 : 1)
                                                                                                                           )
                                                                                                                           >= (1395277956 ^ var299)) {
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var299
                                                                                                                              )
                                                                                                                              != -1722678238) {
                                                                                                                              do {
                                                                                                                                 while (
                                                                                                                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var299
                                                                                                                                       )
                                                                                                                                       != -1722678238
                                                                                                                                 ) {
                                                                                                                                 }
                                                                                                                              } while (
                                                                                                                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var299
                                                                                                                                    )
                                                                                                                                    != (958935560 ^ var299)
                                                                                                                              );

                                                                                                                              int var347 = 934384175 ^ var299;
                                                                                                                              throw new RuntimeException(
                                                                                                                                 "double"
                                                                                                                              );
                                                                                                                           }

                                                                                                                           var299 = 1481972810 ^ var299;
                                                                                                                           byte var211 = (byte)(
                                                                                                                              192896206 ^ var299
                                                                                                                           );
                                                                                                                           this.f2510 = (boolean)var211;
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var299
                                                                                                                              )
                                                                                                                              != 1543169648) {
                                                                                                                              break label1569;
                                                                                                                           }

                                                                                                                           var299 = 1923468884 ^ var299;
                                                                                                                           C07PacketPlayerDigging.Action var238 = C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK;
                                                                                                                           BlockPos var261 = this.f2504;
                                                                                                                           BlockPos var286 = this.f2504;
                                                                                                                           EnumFacing var272 = this.m2585(
                                                                                                                              var286
                                                                                                                           );
                                                                                                                           C07PacketPlayerDigging var123 = new C07PacketPlayerDigging(
                                                                                                                              var238, var261, var272
                                                                                                                           );
                                                                                                                           C73.sendPacket(var123);
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var299
                                                                                                                              )
                                                                                                                              != -824929069) {
                                                                                                                              break label1430;
                                                                                                                           }

                                                                                                                           var299 ^= 1587590772;
                                                                                                                           this.m2592();
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var299
                                                                                                                              )
                                                                                                                              != 1003562865) {
                                                                                                                              break label1427;
                                                                                                                           }

                                                                                                                           var299 = 272850105 ^ var299;
                                                                                                                           WorldClient var126 = mc.theWorld;
                                                                                                                           BlockPos var213 = this.f2504;
                                                                                                                           IBlockState var15 = var126.getBlockState(
                                                                                                                              var213
                                                                                                                           );
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var299
                                                                                                                              )
                                                                                                                              != -1177828679) {
                                                                                                                              break label1411;
                                                                                                                           }

                                                                                                                           var299 = 1244956566 ^ var299;
                                                                                                                           Block var16 = var15.getBlock();
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var299
                                                                                                                              )
                                                                                                                              != -395313653) {
                                                                                                                              break label1431;
                                                                                                                           }

                                                                                                                           var299 = 665876278 ^ var299;
                                                                                                                           Material var131 = var16.getMaterial();
                                                                                                                           Material var214 = Material.air;
                                                                                                                           if (var131 != var214) {
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var299
                                                                                                                                 )
                                                                                                                                 != -705935430) {
                                                                                                                                 break label1435;
                                                                                                                              }

                                                                                                                              var299 = 1498845125 ^ var299;
                                                                                                                              WorldClient var133 = mc.theWorld;
                                                                                                                              short var215 = (short)(
                                                                                                                                 65732835 ^ var299
                                                                                                                              );
                                                                                                                              BlockPos var240 = this.f2504;
                                                                                                                              int var263 = Block.getStateId(
                                                                                                                                 var15
                                                                                                                              );
                                                                                                                              var133.playAuxSFX(
                                                                                                                                 var215, var240, var263
                                                                                                                              );
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var299
                                                                                                                                 )
                                                                                                                                 != 525875600) {
                                                                                                                                 break label1561;
                                                                                                                              }

                                                                                                                              var299 = 1332833720 ^ var299;
                                                                                                                              WorldClient var135 = mc.theWorld;
                                                                                                                              BlockPos var217 = this.f2504;
                                                                                                                              var135.setBlockToAir(var217);
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var299
                                                                                                                                 )
                                                                                                                                 != 1691571282) {
                                                                                                                                 do {
                                                                                                                                    while (
                                                                                                                                       mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                             var299
                                                                                                                                          )
                                                                                                                                          != 1691571282
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                 } while (
                                                                                                                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var299
                                                                                                                                       )
                                                                                                                                       != (580913367 ^ var299)
                                                                                                                                 );

                                                                                                                                 int var330 = 686890053
                                                                                                                                    ^ var299;
                                                                                                                                 throw new IOException("double");
                                                                                                                              }

                                                                                                                              var299 = 318119189 ^ var299;
                                                                                                                           } else {
                                                                                                                              var299 = m2604(var299, 80871272);
                                                                                                                           }

                                                                                                                           if (var16 instanceof BlockBed
                                                                                                                              != (1584166815 ^ var299)) {
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var299
                                                                                                                                 )
                                                                                                                                 != -211567366) {
                                                                                                                                 break label1433;
                                                                                                                              }

                                                                                                                              var299 ^= 1125372101;
                                                                                                                              this.f2503.reset();
                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var299
                                                                                                                                 )
                                                                                                                                 != -335725872) {
                                                                                                                                 break label1434;
                                                                                                                              }

                                                                                                                              var299 ^= 1212206200;
                                                                                                                           } else {
                                                                                                                              label1184:
                                                                                                                              while (true) {
                                                                                                                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                    var299
                                                                                                                                 )) {
                                                                                                                                    case 29340102:
                                                                                                                                    default:
                                                                                                                                       break label1432;
                                                                                                                                    case 116554152:
                                                                                                                                       var299 ^= 189996221;
                                                                                                                                       break label1184;
                                                                                                                                    case 311490490:
                                                                                                                                       break;
                                                                                                                                    case 531377021:
                                                                                                                                       break label1184;
                                                                                                                                 }
                                                                                                                              }
                                                                                                                           }

                                                                                                                           byte var218 = (byte)(
                                                                                                                              1430219552 ^ var299
                                                                                                                           );
                                                                                                                           this.f2505 = var218;
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var299
                                                                                                                              )
                                                                                                                              != -1443145454) {
                                                                                                                              break label1430;
                                                                                                                           }

                                                                                                                           var299 = 555388001 ^ var299;
                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var299
                                                                                                                              )
                                                                                                                              != -1590740453) {
                                                                                                                              break label1480;
                                                                                                                           }

                                                                                                                           label1293:
                                                                                                                           while (true) {
                                                                                                                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                 var299
                                                                                                                              )) {
                                                                                                                                 case 17368116:
                                                                                                                                    var299 ^= 1168546752;
                                                                                                                                    break label1293;
                                                                                                                                 case 610144591:
                                                                                                                                    break;
                                                                                                                                 case 1070217587:
                                                                                                                                    break label1293;
                                                                                                                                 case 1166616900:
                                                                                                                                 default:
                                                                                                                                    break label1417;
                                                                                                                              }
                                                                                                                           }

                                                                                                                           try {
                                                                                                                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                    var299
                                                                                                                                 )
                                                                                                                                 != 267317438) {
                                                                                                                                 throw null;
                                                                                                                              }

                                                                                                                              throw new IOException();
                                                                                                                           } catch (IOException var294) {
                                                                                                                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                                 var299
                                                                                                                              )) {
                                                                                                                                 case -1944329191:
                                                                                                                                    var299 = m2604(
                                                                                                                                       var299, 1274145404
                                                                                                                                    );
                                                                                                                                    break;
                                                                                                                                 case 1426209139:
                                                                                                                                    var299 = 282251729 ^ var299;
                                                                                                                                    break;
                                                                                                                                 default:
                                                                                                                                    throw new RuntimeException(
                                                                                                                                       "Error in hash"
                                                                                                                                    );
                                                                                                                              }
                                                                                                                           }

                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var299
                                                                                                                              )
                                                                                                                              != -745228293) {
                                                                                                                              break label1419;
                                                                                                                           }

                                                                                                                           var299 = 1764164302 ^ var299;
                                                                                                                        } else {
                                                                                                                           var299 = 1082119349 ^ var299;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                     case 239213820:
                                                                                                                        var299 = 1994022668 ^ var299;
                                                                                                                        this.m2577();
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           != -1488697168) {
                                                                                                                           break label1420;
                                                                                                                        }

                                                                                                                        var299 = 1956328303 ^ var299;
                                                                                                                        this.m2576();
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           != 60675019) {
                                                                                                                           break label1436;
                                                                                                                        }

                                                                                                                        var299 = 1931882056 ^ var299;
                                                                                                                        break;
                                                                                                                     default:
                                                                                                                        var299 = 1902592555 ^ var299;
                                                                                                                  }

                                                                                                                  if (this.f2504 != null) {
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var299
                                                                                                                        )
                                                                                                                        == -1699962488) {
                                                                                                                        int var404 = 441124062 ^ var299;
                                                                                                                        return;
                                                                                                                     }
                                                                                                                     break label1560;
                                                                                                                  }

                                                                                                                  var299 = m2604(var299, 100487734);
                                                                                                               } else {
                                                                                                                  var299 = m2604(var299, 166101732);
                                                                                                               }

                                                                                                               if (mc.thePlayer.capabilities.allowEdit
                                                                                                                  == (380159495 ^ var299)) {
                                                                                                                  int var402 = 135293313 ^ var299;
                                                                                                                  return;
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                  != -1253691336) {
                                                                                                                  break label1416;
                                                                                                               }

                                                                                                               var299 = 969917853 ^ var299;
                                                                                                               C311 var106 = this.f2503;
                                                                                                               if (var106.hasTimeElapsed(500L)
                                                                                                                  == (795280282 ^ var299)) {
                                                                                                                  while (true) {
                                                                                                                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                        var299
                                                                                                                     )) {
                                                                                                                        case 80976901:
                                                                                                                        default:
                                                                                                                           while (true) {
                                                                                                                              while (
                                                                                                                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var299
                                                                                                                                    )
                                                                                                                                    != 1605222338
                                                                                                                              ) {
                                                                                                                              }

                                                                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                    var299
                                                                                                                                 )
                                                                                                                                 == (572876285 ^ var299)) {
                                                                                                                                 int var394 = 1482911271
                                                                                                                                    ^ var299;
                                                                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var299
                                                                                                                                       )
                                                                                                                                       == 1223985016
                                                                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var299
                                                                                                                                       )
                                                                                                                                       == (349825623 ^ var299)) {
                                                                                                                                    var394 = 1162679728
                                                                                                                                       ^ var299;
                                                                                                                                    throw new IOException(
                                                                                                                                       "double"
                                                                                                                                    );
                                                                                                                                 }
                                                                                                                              }
                                                                                                                           }
                                                                                                                        case 198687133:
                                                                                                                           int var393 = 836742172 ^ var299;
                                                                                                                           return;
                                                                                                                        case 1315847868:
                                                                                                                           return;
                                                                                                                        case 1449073438:
                                                                                                                     }
                                                                                                                  }
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                  != 2067274961) {
                                                                                                                  break label1417;
                                                                                                               }

                                                                                                               var299 = 1333422263 ^ var299;
                                                                                                               BlockPos var192 = this.m2591();
                                                                                                               this.f2504 = var192;
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                  != 15423851) {
                                                                                                                  break label1418;
                                                                                                               }

                                                                                                               var299 = 1462425536 ^ var299;
                                                                                                               byte var193 = (byte)(926399725 ^ var299);
                                                                                                               this.f2505 = var193;
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                  != -1178736791) {
                                                                                                                  break label1419;
                                                                                                               }

                                                                                                               var299 = 1991770182 ^ var299;
                                                                                                               this.f2506 = 0.0F;
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                  != 209577306) {
                                                                                                                  break label1417;
                                                                                                               }

                                                                                                               byte var202;
                                                                                                               label1473: {
                                                                                                                  var299 = 1794444631 ^ var299;
                                                                                                                  if (this.f2504 != null) {
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var299
                                                                                                                        )
                                                                                                                        != 1540722657) {
                                                                                                                        break label1413;
                                                                                                                     }

                                                                                                                     var299 = 718886756 ^ var299;
                                                                                                                     WorldClient var198 = mc.theWorld;
                                                                                                                     BlockPos var228 = this.f2504;
                                                                                                                     if (var198.getBlockState(var228)
                                                                                                                           .getBlock() instanceof BlockBed
                                                                                                                        != (27518616 ^ var299)) {
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           != 220148928) {
                                                                                                                           break label1420;
                                                                                                                        }

                                                                                                                        var299 = 1257218277 ^ var299;
                                                                                                                        var202 = (byte)(1263289980 ^ var299);
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           != 1516385258) {
                                                                                                                           break label1421;
                                                                                                                        }

                                                                                                                        var299 = 662493355 ^ var299;

                                                                                                                        try {
                                                                                                                           if (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                                 var299
                                                                                                                              )
                                                                                                                              != 27156366) {
                                                                                                                              throw null;
                                                                                                                           }

                                                                                                                           throw new IllegalAccessException();
                                                                                                                        } catch (IllegalAccessException var293) {
                                                                                                                           switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(
                                                                                                                              var299
                                                                                                                           )) {
                                                                                                                              case 1636103859:
                                                                                                                                 var299 = 1080611349 ^ var299;
                                                                                                                                 break;
                                                                                                                              case 1950563482:
                                                                                                                                 var299 = 1657809744 ^ var299;
                                                                                                                                 break;
                                                                                                                              default:
                                                                                                                                 throw new RuntimeException(
                                                                                                                                    "Error in hash"
                                                                                                                                 );
                                                                                                                           }

                                                                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var299
                                                                                                                              )
                                                                                                                              != 1656907289) {
                                                                                                                              do {
                                                                                                                                 while (
                                                                                                                                    mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                          var299
                                                                                                                                       )
                                                                                                                                       != 1656907289
                                                                                                                                 ) {
                                                                                                                                 }
                                                                                                                              } while (
                                                                                                                                 mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                       var299
                                                                                                                                    )
                                                                                                                                    != (60150891 ^ var299)
                                                                                                                              );

                                                                                                                              int var376 = 1280118622 ^ var299;
                                                                                                                              throw new RuntimeException(
                                                                                                                                 "double"
                                                                                                                              );
                                                                                                                           }
                                                                                                                        }

                                                                                                                        while (true) {
                                                                                                                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(
                                                                                                                              var299
                                                                                                                           )) {
                                                                                                                              case 99301601:
                                                                                                                                 var299 ^= 1904438588;
                                                                                                                                 break label1473;
                                                                                                                              case 1093182089:
                                                                                                                              default:
                                                                                                                                 break label1445;
                                                                                                                              case 1212247589:
                                                                                                                                 break;
                                                                                                                              case 1684246241:
                                                                                                                                 break label1473;
                                                                                                                           }
                                                                                                                        }
                                                                                                                     }

                                                                                                                     var299 = m2604(var299, 1746479013);
                                                                                                                  } else {
                                                                                                                     var299 ^= 1119908033;
                                                                                                                  }

                                                                                                                  var202 = (byte)(1773846845 ^ var299);
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                     != 1305872875) {
                                                                                                                     break label1412;
                                                                                                                  }

                                                                                                                  var299 = 878829762 ^ var299;
                                                                                                               }

                                                                                                               this.f2507 = (boolean)var202;
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                  == -287764486) {
                                                                                                                  var299 = 344891002 ^ var299;
                                                                                                                  this.m2577();
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                     == 1252916266) {
                                                                                                                     int var385 = 1475153923 ^ var299;
                                                                                                                     return;
                                                                                                                  }
                                                                                                                  break label1412;
                                                                                                               }
                                                                                                               break label1410;
                                                                                                            }

                                                                                                            while (true) {
                                                                                                               while (
                                                                                                                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                     != -1944329191
                                                                                                               ) {
                                                                                                               }

                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                  == (568092404 ^ var299)) {
                                                                                                                  int var355 = 1418755186 ^ var299;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                        == 980941002
                                                                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var299
                                                                                                                        )
                                                                                                                        == (2043834179 ^ var299)) {
                                                                                                                     var355 = 365543763 ^ var299;
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           == 648971874
                                                                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           == (1202252035 ^ var299)) {
                                                                                                                        var355 = 1001800071 ^ var299;
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var299
                                                                                                                              )
                                                                                                                              == -837504200
                                                                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var299
                                                                                                                              )
                                                                                                                              == (1093411450 ^ var299)) {
                                                                                                                           var355 = 856837970 ^ var299;
                                                                                                                           throw new RuntimeException("double");
                                                                                                                        }
                                                                                                                     }
                                                                                                                  }
                                                                                                               }
                                                                                                            }
                                                                                                         }

                                                                                                         while (true) {
                                                                                                            while (
                                                                                                               mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                  != -1590740453
                                                                                                            ) {
                                                                                                            }

                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                               == (2114601222 ^ var299)) {
                                                                                                               int var429 = 727358638 ^ var299;
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                     == -1462524669
                                                                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                     == (1589984635 ^ var299)) {
                                                                                                                  var429 = 1748275356 ^ var299;
                                                                                                                  throw new IOException("double");
                                                                                                               }
                                                                                                            }
                                                                                                         }
                                                                                                      }

                                                                                                      while (true) {
                                                                                                         while (
                                                                                                            mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                               != -287764486
                                                                                                         ) {
                                                                                                         }

                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                            == (998707133 ^ var299)) {
                                                                                                            int var382 = 1302218887 ^ var299;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                  == -1595327072
                                                                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                  == (784016689 ^ var299)) {
                                                                                                               var382 = 761998765 ^ var299;
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                     == 1134501784
                                                                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                     == (821009526 ^ var299)) {
                                                                                                                  var382 = 659279720 ^ var299;
                                                                                                                  throw new RuntimeException("double");
                                                                                                               }
                                                                                                            }
                                                                                                         }
                                                                                                      }
                                                                                                   }

                                                                                                   while (true) {
                                                                                                      while (
                                                                                                         mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                            != 1260044690
                                                                                                      ) {
                                                                                                      }

                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                         == (263739327 ^ var299)) {
                                                                                                         int var422 = 1384958157 ^ var299;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                               == 1132404472
                                                                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                               == (1570044196 ^ var299)) {
                                                                                                            var422 = 1771407853 ^ var299;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                  == -1177828679
                                                                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                  == (1748181529 ^ var299)) {
                                                                                                               var422 = 1050057396 ^ var299;
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                     == 1323454545
                                                                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                     == (591401838 ^ var299)) {
                                                                                                                  var422 = 1752790544 ^ var299;
                                                                                                                  throw new IOException("double");
                                                                                                               }
                                                                                                            }
                                                                                                         }
                                                                                                      }
                                                                                                   }
                                                                                                }

                                                                                                while (true) {
                                                                                                   while (
                                                                                                      mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != 1305872875
                                                                                                   ) {
                                                                                                   }

                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                      == (1590904362 ^ var299)) {
                                                                                                      int var386 = 1715235747 ^ var299;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                            == 1252916266
                                                                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                            == (455898273 ^ var299)) {
                                                                                                         var386 = 409582179 ^ var299;
                                                                                                         throw new IOException("double");
                                                                                                      }
                                                                                                   }
                                                                                                }
                                                                                             }

                                                                                             while (true) {
                                                                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != 22270081) {
                                                                                                }

                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                   == (223399244 ^ var299)) {
                                                                                                   int var413 = 1517540848 ^ var299;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 730824712
                                                                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                         == (1536624296 ^ var299)) {
                                                                                                      var413 = 1207489021 ^ var299;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                            == 2116713282
                                                                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                            == (2080341578 ^ var299)) {
                                                                                                         var413 = 1335080706 ^ var299;
                                                                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                               == 1030732080
                                                                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                               == (1956755451 ^ var299)) {
                                                                                                            var413 = 1431242156 ^ var299;
                                                                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                  == -2116909576
                                                                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                  == (1418150003 ^ var299)) {
                                                                                                               var413 = 717172190 ^ var299;
                                                                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                     == 1540722657
                                                                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                     == (1494863630 ^ var299)) {
                                                                                                                  var413 = 978900921 ^ var299;
                                                                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                                        == -1266975591
                                                                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                           var299
                                                                                                                        )
                                                                                                                        == (1614148798 ^ var299)) {
                                                                                                                     var413 = 1416488313 ^ var299;
                                                                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           == 1170773745
                                                                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                              var299
                                                                                                                           )
                                                                                                                           == (1088478536 ^ var299)) {
                                                                                                                        var413 = 1780835850 ^ var299;
                                                                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var299
                                                                                                                              )
                                                                                                                              == -1590305631
                                                                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(
                                                                                                                                 var299
                                                                                                                              )
                                                                                                                              == (929925063 ^ var299)) {
                                                                                                                           var413 = 417142233 ^ var299;
                                                                                                                           throw new IllegalAccessException(
                                                                                                                              "double"
                                                                                                                           );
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
                                                                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != -477752280) {
                                                                                             }
                                                                                          } while (
                                                                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != (91917842 ^ var299)
                                                                                          );

                                                                                          int var407 = 1990241729 ^ var299;
                                                                                          throw new RuntimeException("double");
                                                                                       }

                                                                                       while (true) {
                                                                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != -543246464) {
                                                                                          }

                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                             == (1014348282 ^ var299)) {
                                                                                             int var409 = 1793634614 ^ var299;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 525875600
                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                   == (760533697 ^ var299)) {
                                                                                                var409 = 1196782856 ^ var299;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 1764136051
                                                                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                      == (970631673 ^ var299)) {
                                                                                                   var409 = 750297769 ^ var299;
                                                                                                   throw new RuntimeException("double");
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    }

                                                                                    while (true) {
                                                                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != -1220543407) {
                                                                                       }

                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (1073747217 ^ var299)) {
                                                                                          int var396 = 1689969289 ^ var299;
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == -782984200
                                                                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                == (782252100 ^ var299)) {
                                                                                             var396 = 871448976 ^ var299;
                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 1321475264
                                                                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                   == (2067441600 ^ var299)) {
                                                                                                var396 = 149273428 ^ var299;
                                                                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 1426209139
                                                                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                      == (2056837612 ^ var299)) {
                                                                                                   var396 = 140668053 ^ var299;
                                                                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == -1253691336
                                                                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                         == (1929974983 ^ var299)) {
                                                                                                      var396 = 1595024516 ^ var299;
                                                                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                            == 1919529544
                                                                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299)
                                                                                                            == (1710157378 ^ var299)) {
                                                                                                         var396 = 229928982 ^ var299;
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
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != 2067274961) {
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (1029797272 ^ var299)) {
                                                                                       int var391 = 2050741877 ^ var299;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 209577306
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (356757794 ^ var299)) {
                                                                                          var391 = 572211324 ^ var299;
                                                                                          throw new IllegalAccessException("double");
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }

                                                                              while (true) {
                                                                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != 573723002) {
                                                                                 }

                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (875546977 ^ var299)) {
                                                                                    int var388 = 1256809579 ^ var299;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 15423851
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (1830119223 ^ var299)) {
                                                                                       var388 = 686952053 ^ var299;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == -171606992
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (1380656204 ^ var299)
                                                                                          )
                                                                                        {
                                                                                          var388 = 1786919610 ^ var299;
                                                                                          throw new RuntimeException("double");
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }

                                                                           while (true) {
                                                                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != -1178736791) {
                                                                              }

                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (713922255 ^ var299)) {
                                                                                 int var426 = 100233750 ^ var299;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == -745228293
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (1320744925 ^ var299)) {
                                                                                    var426 = 611217527 ^ var299;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 269627219
                                                                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (615721372 ^ var299)) {
                                                                                       var426 = 1029251785 ^ var299;
                                                                                       throw new IOException("double");
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }
                                                                        }

                                                                        while (true) {
                                                                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != -1488697168) {
                                                                           }

                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (1927816479 ^ var299)) {
                                                                              int var379 = 1206558693 ^ var299;
                                                                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 220148928
                                                                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (1870408440 ^ var299)) {
                                                                                 var379 = 2064583337 ^ var299;
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 1685163651
                                                                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (273355137 ^ var299)) {
                                                                                    var379 = 1221807449 ^ var299;
                                                                                    throw new IOException("double");
                                                                                 }
                                                                              }
                                                                           }
                                                                        }
                                                                     }

                                                                     while (true) {
                                                                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != 1529035723) {
                                                                        }

                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (785310215 ^ var299)) {
                                                                           int var377 = 708490986 ^ var299;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 1516385258
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (1997289917 ^ var299)) {
                                                                              var377 = 776345410 ^ var299;
                                                                              throw new RuntimeException("double");
                                                                           }
                                                                        }
                                                                     }
                                                                  }

                                                                  do {
                                                                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != -1375759166) {
                                                                     }
                                                                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != (27987306 ^ var299));

                                                                  int var405 = 751468175 ^ var299;
                                                                  throw new IllegalAccessException("double");
                                                               }

                                                               do {
                                                                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != -1699962488) {
                                                                  }
                                                               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != (1472146513 ^ var299));

                                                               int var403 = 792593000 ^ var299;
                                                               throw new IllegalAccessException("double");
                                                            }

                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != 19740026) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != (1882515262 ^ var299));

                                                            int var365 = 612120483 ^ var299;
                                                            throw new IOException("double");
                                                         }

                                                         while (true) {
                                                            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != 2044733488) {
                                                            }

                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (808745985 ^ var299)) {
                                                               int var368 = 421711669 ^ var299;
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == -809908783
                                                                  && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (1834731396 ^ var299)) {
                                                                  var368 = 1948959247 ^ var299;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 1389575066
                                                                     && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (1615593899 ^ var299)) {
                                                                     var368 = 980377769 ^ var299;
                                                                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == -1661886600
                                                                        && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (1159539912 ^ var299)) {
                                                                        var368 = 456145223 ^ var299;
                                                                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == -2120210055
                                                                           && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (1972001330 ^ var299)) {
                                                                           var368 = 2145987457 ^ var299;
                                                                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == -790032399
                                                                              && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (1840564080 ^ var299)) {
                                                                              var368 = 1001003947 ^ var299;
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
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != 1124199752) {
                                                         }

                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (1106108536 ^ var299)) {
                                                            int var366 = 1659073458 ^ var299;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 2111573099
                                                               && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (709147604 ^ var299)) {
                                                               var366 = 965082371 ^ var299;
                                                               throw new IllegalAccessException("double");
                                                            }
                                                         }
                                                      }
                                                   }

                                                   while (true) {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != 1003562865) {
                                                      }

                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (317729751 ^ var299)) {
                                                         int var349 = 2026311876 ^ var299;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 30986514
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (1848315003 ^ var299)) {
                                                            var349 = 1178863411 ^ var299;
                                                            throw new IllegalAccessException("double");
                                                         }
                                                      }
                                                   }
                                                }

                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != 1543169648) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (943028744 ^ var299)) {
                                                      int var345 = 659086336 ^ var299;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 11196656
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (565479188 ^ var299)) {
                                                         var345 = 1386189106 ^ var299;
                                                         throw new IOException("double");
                                                      }
                                                   }
                                                }
                                             }

                                             while (true) {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != -824929069) {
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (219959082 ^ var299)) {
                                                   int var343 = 1133914664 ^ var299;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == -1443145454
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (1388461047 ^ var299)) {
                                                      var343 = 636467826 ^ var299;
                                                      throw new IllegalAccessException("double");
                                                   }
                                                }
                                             }
                                          }

                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != 922776243) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (605501426 ^ var299)) {
                                                int var341 = 395580966 ^ var299;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == -395313653
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (580519141 ^ var299)) {
                                                   var341 = 576124591 ^ var299;
                                                   throw new IOException("double");
                                                }
                                             }
                                          }
                                       }

                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != 295088339) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (1342760687 ^ var299)) {
                                             int var334 = 1942433307 ^ var299;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 147296320
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (820885327 ^ var299)) {
                                                var334 = 1283800639 ^ var299;
                                                throw new RuntimeException("double");
                                             }
                                          }
                                       }
                                    }

                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != -211567366) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (1795463562 ^ var299)) {
                                          int var338 = 1745302632 ^ var299;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 670835704
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (45827162 ^ var299)) {
                                             var338 = 1034286854 ^ var299;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 2049440010
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (830128240 ^ var299)) {
                                                var338 = 1831109324 ^ var299;
                                                throw new IllegalAccessException("double");
                                             }
                                          }
                                       }
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != -483935029) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (311606048 ^ var299)) {
                                       int var336 = 605136493 ^ var299;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == -335725872
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (2108744957 ^ var299)) {
                                          var336 = 1448178212 ^ var299;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != -892595118) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (1609417154 ^ var299)) {
                                    int var331 = 448490831 ^ var299;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 1636103859
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (1646227251 ^ var299)) {
                                       var331 = 309273994 ^ var299;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == -705935430
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (1839568840 ^ var299)) {
                                          var331 = 2065589046 ^ var299;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != 1950563482) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (1252589691 ^ var299)) {
                                 int var327 = 1384030913 ^ var299;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 1319387361
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (951070233 ^ var299)) {
                                    var327 = 1660634287 ^ var299;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 60675019
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (735470386 ^ var299)) {
                                       var327 = 1910452109 ^ var299;
                                       throw new IllegalAccessException("double");
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != 1809705336) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (722313208 ^ var299)) {
                              int var360 = 1544804758 ^ var299;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == -2127416712
                                 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (1539236219 ^ var299)) {
                                 var360 = 506884432 ^ var299;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != 664316387) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (992540323 ^ var299)) {
                           int var323 = 62561475 ^ var299;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 860688851 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (1178761652 ^ var299)) {
                              var323 = 136958014 ^ var299;
                              throw new IOException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != -1305706110) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (804100549 ^ var299)) {
                        int var352 = 1783991421 ^ var299;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 1360816352 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (651216347 ^ var299)) {
                           var352 = 833952962 ^ var299;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 2063278315 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (244884410 ^ var299)) {
                              var352 = 1313839581 ^ var299;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != -1991268655) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != (1139326600 ^ var299));

               int var351 = 1087329880 ^ var299;
               throw new IOException("double");
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != -260724829) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != (219349808 ^ var299));

            int var359 = 427061046 ^ var299;
            throw new IOException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != 1801217651) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (2059325873 ^ var299)) {
               int var320 = 2129073500 ^ var299;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 1856025570 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (588755230 ^ var299)) {
                  var320 = 2077988617 ^ var299;
                  throw new IOException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) != -570440343) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (1973327069 ^ var299)) {
            int var374 = 1516411777 ^ var299;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == 1439066595 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var299) == (2067369174 ^ var299)) {
               var374 = 305347492 ^ var299;
               throw new IOException("double");
            }
         }
      }
   }

   @Override
   public void onClickEvent(C309 var1) {
      int var17;
      label112: {
         var17 = 1091082575;
         label104:
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 138726010) {
            var17 = 923715192;
            if (!this.isEnabled()) {
               return;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1200213055) {
               break label112;
            }

            var17 = 1076210576;
            if (!this.isReady()) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 19750018) {
                  break label104;
               }

               var17 = 528977126;
               if (this.f2504 == null) {
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                        case 219594618:
                        case 1418380787:
                           return;
                        case 789960611:
                           break;
                        case 1510199064:
                        default:
                           break label112;
                     }
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -63150288) {
                  break label104;
               }

               var17 = 1232177585;
               if (mc.objectMouseOver == null) {
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                        case 239842231:
                        case 524549202:
                           return;
                        case 612638034:
                           break;
                        case 1256996223:
                        default:
                           break label104;
                     }
                  }
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1267486090) {
                  break label104;
               }

               var17 = 192712985;
               MovingObjectPosition.MovingObjectType var13 = mc.objectMouseOver.typeOfHit;
               MovingObjectPosition.MovingObjectType var3 = MovingObjectPosition.MovingObjectType.BLOCK;
               if (var13 != var3) {
                  return;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1541703880) {
                  break label112;
               }

               var17 = 1010778139;
            } else {
               var17 = m2604(var17, 2082139019);
            }

            var1.cancel();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -503709479) {
               int var22 = 1360895157 ^ var17;
               return;
            }
            break label112;
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 19750018) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1277134719 ^ var17)) {
               int var10000 = 1130641133 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 138726010 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (970996886 ^ var17)) {
                  var10000 = 1869298956 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -63150288 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (954619253 ^ var17)) {
                     var10000 = 1109116579 ^ var17;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1763108211 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1170238359 ^ var17)) {
                        var10000 = 562452117 ^ var17;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1267486090 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (700232440 ^ var17)) {
                           var10000 = 119389844 ^ var17;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1541703880) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (702147958 ^ var17)) {
            int var23 = 1088183198 ^ var17;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1200213055 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1172049065 ^ var17)) {
               var23 = 576589534 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -503709479 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (429930036 ^ var17)) {
                  var23 = 496962894 ^ var17;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   @Override
   public void onClickEventRight(C353 var1) {
      int var9 = 2063207276;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -674210973) {
         var9 = 741857814;
         if (!this.isEnabled()) {
            m2604(var9, 1940598653);
            return;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1639895217) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -51926182) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1581821724
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1639895217
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 542478111
            );

            throw new IllegalAccessException();
         }

         var9 = 801691100;
         if (!this.isReady()) {
            return;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 2118561505) {
            var9 = 1918596077;
            var1.cancel();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1831100565) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1831100565) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 866164777);

               throw new IllegalAccessException("double");
            }

            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 2118561505) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (463601401 ^ var9)) {
            int var10000 = 1265034418 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -674210973 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1232492476 ^ var9)) {
               var10000 = 1285945015 ^ var9;
               throw new RuntimeException("double");
            }
         }
      }
   }

   @Override
   public void onBlockEvent(C14 var1) {
      int var17 = 961436801;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -898440183) {
         var17 = 1823289458;
         if (!this.isEnabled()) {
            return;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1701413779) {
            label133: {
               label116: {
                  var17 = 1002991565;
                  if (!this.isReady()) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -566002071) {
                        break label133;
                     }

                     var17 = 306875364;
                     if (this.f2504 == null) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                              case 57703747:
                              case 124191240:
                                 return;
                              case 1220355241:
                                 break;
                              case 1405701700:
                              default:
                                 break label116;
                           }
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1839964384) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1839964384) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1844387841);

                        throw new IllegalAccessException("double");
                     }

                     var17 = 242383891;
                     if (mc.objectMouseOver == null) {
                        return;
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1939071128) {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1939071128) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1286636419);

                        throw new RuntimeException("double");
                     }

                     var17 = 117818609;
                     MovingObjectPosition.MovingObjectType var13 = mc.objectMouseOver.typeOfHit;
                     MovingObjectPosition.MovingObjectType var3 = MovingObjectPosition.MovingObjectType.BLOCK;
                     if (var13 != var3) {
                        while (true) {
                           switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var17)) {
                              case 53598575:
                              default:
                                 break label133;
                              case 110456740:
                              case 272988627:
                                 return;
                              case 162457736:
                           }
                        }
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 942548872) {
                        break label133;
                     }

                     var17 = 1049939148;
                  } else {
                     var17 = m2604(var17, 89957121);
                  }

                  var1.cancel();
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -190421407) {
                     int var26 = 906211094 ^ var17;
                     return;
                  }
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -190421407) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != (580959916 ^ var17));

               int var25 = 865804817 ^ var17;
               throw new IllegalAccessException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 942548872) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1419442740 ^ var17)) {
                  int var22 = 797342401 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -566002071 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1532380628 ^ var17)) {
                     var22 = 2058327820 ^ var17;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1153113808 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (565999157 ^ var17)) {
                        var22 = 1477036258 ^ var17;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1701413779) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (734593341 ^ var17)) {
            int var10000 = 1191958771 ^ var17;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -898440183 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1871750180 ^ var17)) {
               var10000 = 414004760 ^ var17;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   @Override
   public void onMotionEvent(C108 var1) {
      int var100 = 850543802;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -1785584175) {
         var100 = 513713048;
         if (this.isEnabled()) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -185262912) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -185262912) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 1031524849);

               throw new IOException("double");
            } else {
               label236: {
                  label235: {
                     label234: {
                        label233: {
                           label232: {
                              var100 = 802496167;
                              if (!var1.isPre()) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 2125002041) {
                                    return;
                                 }
                              } else {
                                 label230:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var100)) {
                                       case 212649142:
                                          var100 = 983266229;
                                       case 709847949:
                                          if (this.isReady() == (983266229 ^ var100)) {
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -723804759) {
                                                int var128 = 599403258 ^ var100;
                                                return;
                                             }
                                             break label235;
                                          }

                                          var100 = m2604(var100, 1841197430);
                                          double var25 = this.f2504.getX();
                                          double var27 = var25 + 0.5;
                                          double var73 = mc.thePlayer.posX;
                                          double var10 = var27 - var73;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1188555238) {
                                             break label232;
                                          }

                                          var100 = 334236886 ^ var100;
                                          double var34 = this.f2504.getY();
                                          double var36 = var34 + 0.5;
                                          double var79 = mc.thePlayer.posY;
                                          double var38 = var36 - var79;
                                          double var84 = mc.thePlayer.getEyeHeight();
                                          double var12 = var38 - var84;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 642281642) {
                                             break label233;
                                          }

                                          var100 = 1800640198 ^ var100;
                                          double var45 = this.f2504.getZ();
                                          double var47 = var45 + 0.5;
                                          double var90 = mc.thePlayer.posZ;
                                          double var14 = var47 - var90;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 2094319257) {
                                             break label234;
                                          }

                                          var100 = 251708617 ^ var100;
                                          float var96 = var1.getYaw();
                                          float var97 = var1.getPitch();
                                          float[] var16 = C274.getRotationsTo(var10, var12, var14, var96, var97);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 80928977) {
                                             var100 = 452132445 ^ var100;
                                             byte var3 = (byte)(979935815 ^ var100);
                                             float var55 = var16[var3];
                                             byte var94 = (byte)(979935814 ^ var100);
                                             float var63 = var16[var94];
                                             C36.Request var56 = C36.request(var55, var63);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -750448071) {
                                                while (true) {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -812688574) {
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (551795774 ^ var100)) {
                                                      int var118 = 691508863 ^ var100;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -750448071
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (440426616 ^ var100)) {
                                                         var118 = 60086262 ^ var100;
                                                         throw new IllegalAccessException("double");
                                                      }
                                                   }
                                                }
                                             }

                                             var100 = 231427406 ^ var100;
                                             C36.Request var57 = var56.owner(this);
                                             byte var65 = (byte)(933490444 ^ var100);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1122011063) {
                                                break label233;
                                             }

                                             var100 ^= 649770700;
                                             C36.Request var58 = var57.priority(var65);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -1999974872) {
                                                var100 ^= 168017664;
                                                C36.Request var59 = var58.speed(180.0F);
                                                C52 var68 = this.moveFix;
                                                String var95 = duscbyhkpm(m2595(), var100);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -656984536) {
                                                   break label235;
                                                }

                                                var100 = 133020420 ^ var100;
                                                C36.MovementMode var70;
                                                if (var68.is(var95) != (485973441 ^ var100)) {
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -407179768) {
                                                      break label232;
                                                   }

                                                   var100 = 398200895 ^ var100;
                                                   var70 = C36.MovementMode.KEEP_CLIENT;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 1515876336) {
                                                      break label234;
                                                   }

                                                   var100 = m2604(var100, 1649107532);

                                                   try {
                                                      if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var100) != 191903080) {
                                                         throw null;
                                                      }

                                                      throw new IllegalAccessException();
                                                   } catch (IllegalAccessException var101) {
                                                      switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var100)) {
                                                         case 223050545:
                                                            var100 = m2604(var100, 866172729);
                                                            break;
                                                         case 1208057235:
                                                            var100 = 2064252909 ^ var100;
                                                            break;
                                                         default:
                                                            throw new IllegalAccessException("Error in hash");
                                                      }
                                                   }

                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1873902856) {
                                                      break label230;
                                                   }

                                                   label208:
                                                   while (true) {
                                                      switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var100)) {
                                                         case 49484209:
                                                            var100 ^= 1178798600;
                                                            break label208;
                                                         case 415486889:
                                                            break;
                                                         case 1731018848:
                                                         default:
                                                            break label233;
                                                         case 1957072386:
                                                            break label208;
                                                      }
                                                   }
                                                } else {
                                                   var100 = 685925171 ^ var100;
                                                   var70 = C36.MovementMode.FOLLOW_ROTATION;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1599473775) {
                                                      break label236;
                                                   }

                                                   var100 = 1616897189 ^ var100;
                                                }

                                                C36.Request var60 = var59.movement(var70);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -1571368262) {
                                                   var100 = 1546621812 ^ var100;
                                                   C36.submit(var60);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1126844696) {
                                                      int var114 = 1368695371 ^ var100;
                                                      return;
                                                   }
                                                   break label236;
                                                }
                                             }
                                          }
                                          break label230;
                                       case 806027355:
                                          break;
                                       case 1089587060:
                                       default:
                                          break label230;
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 80928977) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (606658880 ^ var100)) {
                                    int var10000 = 1676210379 ^ var100;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 81785378
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1110558647 ^ var100)) {
                                       var10000 = 359577570 ^ var100;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -1999974872
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (686669044 ^ var100)) {
                                          var10000 = 1393767035 ^ var100;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 2125002041
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (861672939 ^ var100)) {
                                             var10000 = 1571879209 ^ var100;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -1873902856
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1126807705 ^ var100)) {
                                                var10000 = 410195545 ^ var100;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -1571368262
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1628142449 ^ var100)) {
                                                   var10000 = 431087527 ^ var100;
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
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1188555238) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (88624749 ^ var100)) {
                                 int var124 = 1755235200 ^ var100;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -407179768
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (853567841 ^ var100)) {
                                    var124 = 954143610 ^ var100;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1122011063) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (701383895 ^ var100)) {
                              int var122 = 327280086 ^ var100;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 642281642 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1791156691 ^ var100)) {
                                 var122 = 1202489656 ^ var100;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 2094319257) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (138031981 ^ var100)) {
                           int var120 = 2126932521 ^ var100;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1515876336 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (2045286525 ^ var100)) {
                              var120 = 1200827065 ^ var100;
                              throw new IllegalAccessException("double");
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -656984536) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (420674506 ^ var100)) {
                        int var126 = 1573667127 ^ var100;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -723804759 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (2071232086 ^ var100)) {
                           var126 = 1067021232 ^ var100;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1599473775) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1169742509 ^ var100)) {
                     int var115 = 1979282624 ^ var100;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == -922039688 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (1314320494 ^ var100)) {
                        var115 = 820245327 ^ var100;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == 1126844696 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) == (2136317468 ^ var100)) {
                           var115 = 1339761566 ^ var100;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }
         } else {
            m2604(var100, 1577410012);
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != -1785584175) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var100) != 515196426);

         throw new IllegalAccessException("double");
      }
   }

   @Override
   public void onMoveInputEvent(C464 var1) {
      int var17;
      label93: {
         var17 = 695984130;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1272905745) {
            var17 = 599611207;
            if (!this.isEnabled()) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 501922361) {
                  return;
               }
            } else {
               var17 = 1848070007;
               C52 var6 = this.moveFix;
               String var3 = duscbyhkpm(m2596(), var17);
               if (!var6.is(var3)) {
                  return;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1899658171) {
                  break label93;
               }

               var17 = 1834265321;
               if (!C31.isActived()) {
                  m2604(var17, 1184143870);
                  return;
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1789220683) {
                  var17 = 1907601347;
                  float var9 = C31.getPriority();
                  if (var9 != 5.0F) {
                     return;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1919058405) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1919058405) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1776430344
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -2103694496
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 2051909421
                     );

                     throw new IOException("double");
                  }

                  var17 = 1814136175;
                  if (!C416.isForwardPressed()) {
                     m2604(var17, 1205974648);
                     return;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1628187515) {
                     var17 = 1695536684;
                     C416.fixStrafe(C31.getSmoothedYaw());
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 679391587) {
                        return;
                     }
                  }
                  break label93;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1577162937) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (752469736 ^ var17)) {
               int var10000 = 1866746236 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 501922361 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1956331757 ^ var17)) {
                  var10000 = 2098066764 ^ var17;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1272905745 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1119136795 ^ var17)) {
                     var10000 = 461399697 ^ var17;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1789220683 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1315720190 ^ var17)) {
                        var10000 = 908391226 ^ var17;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1628187515) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (1845235330 ^ var17)) {
            int var22 = 1116371829 ^ var17;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 679391587 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (143926855 ^ var17)) {
               var22 = 184207649 ^ var17;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1899658171 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == (346234842 ^ var17)) {
                  var22 = 1266002405 ^ var17;
                  throw new RuntimeException("double");
               }
            }
         }
      }
   }

   @Override
   public void onPacketReceiveEvent(C39 var1) {
      int var64;
      label372: {
         label346: {
            label345: {
               label373: {
                  label342: {
                     label341: {
                        var64 = 87866259;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == 702930072) {
                           var64 = 1842636775;
                           if (!this.isEnabled()) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == 1856192315) {
                                 return;
                              }
                              break label346;
                           }

                           var64 = 1093224317;
                           if (this.f2504 == null) {
                              return;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 155859946) {
                              break label341;
                           }

                           var64 = 1625492394;
                           C52 var9 = this.ignoreVelocity;
                           String var3 = duscbyhkpm(m2597(), var64);
                           if (!var9.is(var3)) {
                              var64 = 700349311;
                              C52 var12 = this.ignoreVelocity;
                              String var50 = duscbyhkpm(m2598(), var64);
                              if (!var12.is(var50)) {
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var64)) {
                                       case 14755576:
                                       case 1879551967:
                                          return;
                                       case 213604761:
                                          break;
                                       case 673373015:
                                       default:
                                          break label342;
                                    }
                                 }
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 1307827193) {
                                 break label373;
                              }

                              var64 = 170838478;
                              if (!this.f2513) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 1366707824) {
                                    break label345;
                                 }

                                 var64 = 591318651;
                                 if (var1.getPacket() instanceof S12PacketEntityVelocity) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 435581913) {
                                       break label373;
                                    }

                                    var64 = 2144338343;
                                    S12PacketEntityVelocity var4 = (S12PacketEntityVelocity)var1.getPacket();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != -25162437) {
                                       break label341;
                                    }

                                    var64 = 1236272439;
                                    int var23 = var4.getEntityID();
                                    int var53 = mc.thePlayer.getEntityId();
                                    if (var23 == var53) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 1300244922) {
                                          break label341;
                                       }

                                       var64 = 636056870;
                                       if (var4.getMotionY() > 0) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 793487665) {
                                             break label346;
                                          }

                                          var64 = 1298728854;
                                          this.f2512 = var4;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 1799896242) {
                                             break label345;
                                          }

                                          var64 = 1639117088;
                                          boolean var55 = true;
                                          this.f2513 = var55;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 228034819) {
                                             break label342;
                                          }

                                          var64 = 1831457493;
                                          var1.cancel();
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 1766758059) {
                                             break label341;
                                          }

                                          var64 = 1611424948;
                                       } else {
                                          label304:
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var64)) {
                                                case 158627600:
                                                   var64 = 1611424948;
                                                case 728609641:
                                                   break label304;
                                                case 909164661:
                                                default:
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 1242741424) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 1946788844);

                                                   throw new IOException("double");
                                                case 1238924828:
                                             }
                                          }
                                       }
                                    } else {
                                       var64 = 1611424948;
                                    }
                                 } else {
                                    var64 = 1611424948;
                                 }
                              } else {
                                 var64 = 1611424948;
                              }

                              if (this.f2513 != (1611424948 ^ var64)) {
                                 int var82 = 36046137 ^ var64;
                                 return;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 6497699) {
                                 break label345;
                              }

                              var64 ^= 482463960;
                              if (var1.getPacket() instanceof S27PacketExplosion == (2093855852 ^ var64)) {
                                 int var75 = 518510049 ^ var64;
                                 return;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == -429022365) {
                                 var64 = 31140557 ^ var64;
                                 var1.cancel();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != -390793973) {
                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != -390793973) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (1509748190 ^ var64)) {
                                          int var73 = 139696726 ^ var64;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == 290655339
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (56860204 ^ var64)) {
                                             var73 = 2061211141 ^ var64;
                                             throw new IOException("double");
                                          }
                                       }
                                    }
                                 }

                                 int var72 = 524091180 ^ var64;
                                 return;
                              }
                              break label341;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == 119037267) {
                              var64 = 1527496465;
                              if (var1.getPacket() instanceof S12PacketEntityVelocity) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != -664930166) {
                                    break label372;
                                 }

                                 var64 = 688615307;
                                 S12PacketEntityVelocity var59 = (S12PacketEntityVelocity)var1.getPacket();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 1213955161) {
                                    break label341;
                                 }

                                 var64 = 639503280;
                                 int var42 = var59.getEntityID();
                                 int var58 = mc.thePlayer.getEntityId();
                                 if (var42 == var58) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 821058945) {
                                       break label342;
                                    }

                                    var64 = 380747415;
                                    if (var59.getMotionY() > 0) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != -1248987976) {
                                          break label345;
                                       }

                                       var64 = 469904306;
                                       var1.cancel();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != -535732848) {
                                          break label346;
                                       }

                                       var64 = 1384572695;
                                    } else {
                                       label331:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var64)) {
                                             case 200833013:
                                                var64 = 1384572695;
                                                break label331;
                                             case 458053146:
                                             default:
                                                break label341;
                                             case 731475260:
                                                break label331;
                                             case 1786412786:
                                          }
                                       }
                                    }
                                 } else {
                                    var64 = m2604(var64, 1956179111);
                                 }
                              } else {
                                 label291:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var64)) {
                                       case 6723899:
                                          var64 = 1384572695;
                                          break label291;
                                       case 375400580:
                                       default:
                                          break label345;
                                       case 590325995:
                                          break;
                                       case 1175251510:
                                          break label291;
                                    }
                                 }
                              }

                              if (var1.getPacket() instanceof S27PacketExplosion == (1384572695 ^ var64)) {
                                 int var71 = 816613018 ^ var64;
                                 return;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == -1808320326) {
                                 var64 ^= 746240041;
                                 var1.cancel();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != -136119821) {
                                    break label372;
                                 }

                                 var64 = 2008942696 ^ var64;

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var64) != 32538740) {
                                       throw null;
                                    }

                                    throw new IllegalAccessException();
                                 } catch (IllegalAccessException var63) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var64)) {
                                       case -1870430357:
                                          var64 = 246683619 ^ var64;
                                          break;
                                       case 1242741424:
                                          var64 = 1978019672 ^ var64;
                                          break;
                                       default:
                                          throw new IllegalAccessException("Error in hash");
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == -450641805) {
                                    int var68 = 512629123 ^ var64;
                                    return;
                                 }
                                 break label345;
                              }
                              break label342;
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 702930072) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (1473807117 ^ var64)) {
                              int var10000 = 80530405 ^ var64;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == 119037267 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (285059405 ^ var64)) {
                                 var10000 = 454929764 ^ var64;
                                 throw new IllegalAccessException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 1213955161) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (2030473593 ^ var64)) {
                           int var88 = 194295597 ^ var64;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == -1870430357 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (712498687 ^ var64)) {
                              var88 = 117041854 ^ var64;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == 155859946 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (2042923692 ^ var64)) {
                                 var88 = 1447411519 ^ var64;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == 1300244922 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (42551660 ^ var64)) {
                                    var88 = 1975693429 ^ var64;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == -429022365
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (1031138703 ^ var64)) {
                                       var88 = 1249830500 ^ var64;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == -25162437
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (357336514 ^ var64)) {
                                          var88 = 47917223 ^ var64;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == 1766758059
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (1263434189 ^ var64)) {
                                             var88 = 1823111903 ^ var64;
                                             throw new IllegalAccessException("double");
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
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 228034819) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (1529221063 ^ var64)) {
                        int var85 = 829451212 ^ var64;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == -1808320326 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (1531758078 ^ var64)) {
                           var85 = 2131634571 ^ var64;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == 821058945 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (1452447989 ^ var64)) {
                              var85 = 1657605637 ^ var64;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 1307827193) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (1396183876 ^ var64)) {
                     int var83 = 958173468 ^ var64;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == 435581913 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (955154232 ^ var64)) {
                        var83 = 877687517 ^ var64;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 1799896242) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (753838875 ^ var64)) {
                  int var76 = 943485098 ^ var64;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == -450641805 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (1023288867 ^ var64)) {
                     var76 = 407307080 ^ var64;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == 6497699 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (655924636 ^ var64)) {
                        var76 = 1836636974 ^ var64;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == -1482458560 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (1754361707 ^ var64)) {
                           var76 = 1110319801 ^ var64;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == 1366707824 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (1958949900 ^ var64)) {
                              var76 = 1642527929 ^ var64;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == -1248987976 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (1753220069 ^ var64)) {
                                 var76 = 979844827 ^ var64;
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
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != 793487665) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (1219858380 ^ var64)) {
               int var95 = 1184335790 ^ var64;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == 1856192315 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (1956038978 ^ var64)) {
                  var95 = 1569377844 ^ var64;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == -535732848 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (876979284 ^ var64)) {
                     var95 = 1392683701 ^ var64;
                     throw new IOException("double");
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) != -664930166) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (1094281593 ^ var64)) {
            int var69 = 308997588 ^ var64;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == -136119821 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var64) == (696606282 ^ var64)) {
               var69 = 678174664 ^ var64;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   @Override
   public void onRender2DEvent(C435 var1) {
      int var65;
      label217: {
         label216: {
            label215: {
               label214: {
                  label224: {
                     var65 = 659755055;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == 983073145) {
                        var65 = 465576695;
                        if (!this.isEnabled()) {
                           return;
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == -570353736) {
                           var65 = 893634068;
                           if (this.f2504 == null) {
                              return;
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) != -1440862047) {
                              break label224;
                           }

                           var65 = 1880088579;
                           C52 var14 = this.showProgress;
                           String var3 = duscbyhkpm(m2600(), var65);
                           if (var14.is(var3)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == -2139160549) {
                                 return;
                              }
                           } else {
                              label211:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var65)) {
                                    case 153006602:
                                       var65 = 1986803264;
                                    case 700959855:
                                       if (this.f2507 != (1986803264 ^ var65)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == -1285443069) {
                                             int var78 = 760990574 ^ var65;
                                             return;
                                          }
                                          break label215;
                                       }

                                       var65 = m2604(var65, 778852851);
                                       String var18 = duscbyhkpm(m2599(), var65);
                                       Object[] var30 = new Object[(byte)(1476423602 ^ var65)];
                                       byte var4 = (byte)(1476423603 ^ var65);
                                       float var49 = this.m2578();
                                       Integer var52 = (int)(var49 * 100.0F);
                                       var30[var4] = var52;
                                       String var7 = String.format(var18, var30);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) != -1073513062) {
                                          break label224;
                                       }

                                       var65 = 1221950180 ^ var65;
                                       Minecraft var34 = mc;
                                       ScaledResolution var20 = new ScaledResolution(var34);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) != -2035766600) {
                                          break label214;
                                       }

                                       var65 = 1688033410 ^ var65;
                                       GlStateManager.pushMatrix();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) != -1572704597) {
                                          break label224;
                                       }

                                       var65 = 1180027539 ^ var65;
                                       GlStateManager.disableDepth();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) != -1863566799) {
                                          break label214;
                                       }

                                       var65 = 1558633594 ^ var65;
                                       GlStateManager.enableBlend();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) != 2010831331) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) != 2010831331) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) != (236256117 ^ var65));

                                          int var71 = 1503320755 ^ var65;
                                          throw new IOException("double");
                                       }

                                       var65 = 1759982512 ^ var65;
                                       short var21 = (short)(102525838 ^ var65);
                                       short var31 = (short)(102525839 ^ var65);
                                       GlStateManager.blendFunc(var21, var31);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) != 820200544) {
                                          break label214;
                                       }

                                       var65 = 1037899330 ^ var65;
                                       IFontRenderer var23 = mc.fontRendererObj;
                                       int var9 = (int)var23.getStringWidth(var7);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) != -569641359) {
                                          break label224;
                                       }

                                       var65 ^= 137826631;
                                       IFontRenderer var27 = mc.fontRendererObj;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) != -1615627191) {
                                          break label215;
                                       }

                                       var65 = 2038286400 ^ var65;
                                       float var37 = var20.getScaledWidth();
                                       float var38 = var37 / 2.0F;
                                       float var42 = var9;
                                       float var43 = var42 / 2.0F;
                                       float var39 = var38 - var43;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) != 1415396938) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) != 1415396938) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) != (758031035 ^ var65));

                                          int var70 = 1035109182 ^ var65;
                                          throw new RuntimeException("double");
                                       }

                                       var65 = 97473191 ^ var65;
                                       float var46 = var20.getScaledHeight();
                                       float var47 = var46 / 5.0F;
                                       float var48 = var47 * 2.0F;
                                       int var56 = -440726895 ^ var65;
                                       byte var57 = (byte)(1329919342 ^ var65);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) != 2049420146) {
                                          break label216;
                                       }

                                       var65 = 1571161003 ^ var65;
                                       var27.drawString(var7, var39, var48, var56, (boolean)var57);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) != -1760053720) {
                                          break label217;
                                       }

                                       var65 = 694908791 ^ var65;
                                       GlStateManager.disableBlend();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) != -598995567) {
                                          break label216;
                                       }

                                       var65 = 1783396087 ^ var65;
                                       GlStateManager.enableDepth();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) != -1909474774) {
                                          break label217;
                                       }

                                       var65 = 465770066 ^ var65;
                                       GlStateManager.popMatrix();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == 1345783994) {
                                          int var10000 = 1631464472 ^ var65;
                                          return;
                                       }
                                       break label211;
                                    case 730744222:
                                       break;
                                    case 1734174915:
                                    default:
                                       break label224;
                                 }
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) != -570353736) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == (1599068534 ^ var65)) {
                           int var79 = 745786330 ^ var65;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == -2139160549 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == (32426577 ^ var65)) {
                              var79 = 584668088 ^ var65;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == 1345783994 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == (855960468 ^ var65)) {
                                 var79 = 801035586 ^ var65;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == 983073145 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == (20047676 ^ var65)) {
                                    var79 = 742476125 ^ var65;
                                    throw new IOException("double");
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) != -569641359) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == (1964914248 ^ var65)) {
                        int var83 = 855186430 ^ var65;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == -641734286 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == (1951365902 ^ var65)) {
                           var83 = 1381732523 ^ var65;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == -1073513062 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == (82126861 ^ var65)) {
                              var83 = 2013830584 ^ var65;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == -1572704597 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == (408397381 ^ var65)) {
                                 var83 = 431389384 ^ var65;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == -1440862047
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == (1023182117 ^ var65)) {
                                    var83 = 643984170 ^ var65;
                                    throw new IllegalAccessException();
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) != 820200544) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == (1141828719 ^ var65)) {
                     int var72 = 1407435673 ^ var65;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == -2035766600 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == (734393255 ^ var65)) {
                        var72 = 1086472247 ^ var65;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == -1863566799 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == (807060621 ^ var65)) {
                           var72 = 1675040235 ^ var65;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) != -1758106496) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == (562963951 ^ var65)) {
                  int var75 = 1542761715 ^ var65;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == -1285443069 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == (375781074 ^ var65)) {
                     var75 = 826759747 ^ var65;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == -1615627191 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == (582790844 ^ var65)) {
                        var75 = 528889795 ^ var65;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) != -598995567) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == (1996547081 ^ var65)) {
               int var68 = 1999159909 ^ var65;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == 2049420146 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == (408703622 ^ var65)) {
                  var68 = 68760872 ^ var65;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) != -1909474774) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == (1012794847 ^ var65)) {
            int var66 = 1308558464 ^ var65;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == -1760053720 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var65) == (1941934745 ^ var65)) {
               var66 = 2043843700 ^ var65;
               throw new IllegalAccessException("double");
            }
         }
      }
   }

   @Override
   public void onRender3DEvent(C363 var1) {
      int var177 = 1814444915;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 1630657435) {
         var177 = 1781379275;
         if (this.isEnabled()) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1366132315) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1366132315) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1999622035);

               throw new IOException("double");
            }

            var177 = 1149708554;
            if (this.f2504 == null) {
               m2604(var177, 149675942);
            } else {
               label417: {
                  label351: {
                     label412: {
                        label379: {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 607733842) {
                              var177 = 443658114;
                              WorldClient var21 = mc.theWorld;
                              BlockPos var80 = this.f2504;
                              if (var21.isAirBlock(var80)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -745702384) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -745702384) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 80385576);

                                    throw new IllegalAccessException("double");
                                 }

                                 return;
                              }

                              label347:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var177)) {
                                    case 54287994:
                                       var177 = 29578201;
                                    case 1564634651:
                                       WorldClient var24 = mc.theWorld;
                                       int var83 = mc.thePlayer.getEntityId();
                                       BlockPos var86 = this.f2504;
                                       float var132 = this.m2578();
                                       int var134 = (int)(var132 * 10.0F);
                                       byte var137 = (byte)(29578200 ^ var177);
                                       int var135 = var134 - var137;
                                       var24.sendBlockBreakProgress(var83, var86, var135);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 236625608) {
                                          break label412;
                                       }

                                       var177 = 1620501153 ^ var177;
                                       C52 var26 = this.showTarget;
                                       String var84 = duscbyhkpm(m2601(), var177);
                                       if (var26.is(var84) != (1633005944 ^ var177)) {
                                          m2604(var177, 627726744);
                                          return;
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 179145667) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 179145667) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != (330084249 ^ var177));

                                          int var218 = 1525568016 ^ var177;
                                          throw new RuntimeException("double");
                                       }

                                       var177 = 2058915116 ^ var177;
                                       double var31 = this.f2504.getX();
                                       double var89 = mc.getRenderManager().renderPosX;
                                       double var9 = var31 - var89;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -546708832) {
                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -546708832) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (1261110399 ^ var177)) {
                                                int var215 = 1814049545 ^ var177;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 1667741026
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (1834473160 ^ var177)) {
                                                   var215 = 701556207 ^ var177;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 570377986
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (447528428 ^ var177)) {
                                                      var215 = 1700272631 ^ var177;
                                                      throw new RuntimeException("double");
                                                   }
                                                }
                                             }
                                          }
                                       }

                                       var177 = 1766571546 ^ var177;
                                       double var38 = this.f2504.getY();
                                       double var93 = mc.getRenderManager().renderPosY;
                                       double var11 = var38 - var93;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -1791749517) {
                                          while (true) {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -1791749517) {
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (1018768626 ^ var177)) {
                                                int var213 = 552258894 ^ var177;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == -143699814
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (1527197304 ^ var177)) {
                                                   var213 = 1983234018 ^ var177;
                                                   throw new IOException("double");
                                                }
                                             }
                                          }
                                       }

                                       var177 = 909776755 ^ var177;
                                       double var45 = this.f2504.getZ();
                                       double var97 = mc.getRenderManager().renderPosZ;
                                       double var13 = var45 - var97;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 618965482) {
                                          break label412;
                                       }

                                       var177 ^= 1026000649;
                                       double var51;
                                       if (this.f2507 != (2042303028 ^ var177)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -841444957) {
                                             break label379;
                                          }

                                          var177 = 588180978 ^ var177;
                                          var51 = 0.5625;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -709886414) {
                                             break label351;
                                          }

                                          var177 = m2604(var177, 1847103699);

                                          try {
                                             if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var177) != 101725077) {
                                                throw null;
                                             }

                                             throw new IOException();
                                          } catch (IOException var178) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var177)) {
                                                case -1519683415:
                                                   var177 = m2604(var177, 1381636556);
                                                   break;
                                                case -143699814:
                                                   var177 = 941268170 ^ var177;
                                                   break;
                                                default:
                                                   throw new RuntimeException("Error in hash");
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 935048907) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 935048907) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != (53212831 ^ var177));

                                                int var10000 = 320321529 ^ var177;
                                                throw new IllegalAccessException("double");
                                             }

                                             var177 = m2604(var177, 634185188);
                                          }
                                       } else {
                                          var177 = m2604(var177, 26995133);
                                          var51 = 1.0;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -1056449461) {
                                             break label351;
                                          }

                                          var177 = 991652020 ^ var177;
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 433887722) {
                                          var177 = 1317671025 ^ var177;
                                          C333.enableRenderState();
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1837898336) {
                                             break label417;
                                          }

                                          var177 = 236819550 ^ var177;
                                          GL11.glLineWidth(1.5F);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 492877968) {
                                             var177 = 1214861901 ^ var177;
                                             GL11.glColor4f(1.0F, 0.3F, 0.3F, 0.4F);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1579821818) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1579821818) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != (199021229 ^ var177));

                                                int var206 = 847797399 ^ var177;
                                                throw new RuntimeException("double");
                                             }

                                             var177 = 1032752602 ^ var177;
                                             GL11.glBegin((byte)(1984678018 ^ var177));
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -1302445013) {
                                                break label417;
                                             }

                                             var177 = 1477019341 ^ var177;
                                             GL11.glVertex3d(var9, var11, var13);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1913811521) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1913811521) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != (1567627037 ^ var177));

                                                int var205 = 341830619 ^ var177;
                                                throw new IOException("double");
                                             }

                                             var177 = 338888597 ^ var177;
                                             double var60 = var9 + 1.0;
                                             GL11.glVertex3d(var60, var11, var13);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -745910551) {
                                                do {
                                                   while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -745910551) {
                                                   }
                                                } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != (1271011712 ^ var177));

                                                int var204 = 653599790 ^ var177;
                                                throw new IllegalAccessException("double");
                                             }

                                             var177 = 2125794400 ^ var177;
                                             double var64 = var9 + 1.0;
                                             double var144 = var13 + 1.0;
                                             GL11.glVertex3d(var64, var11, var144);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 639774186) {
                                                var177 = 2063252715 ^ var177;
                                                double var148 = var13 + 1.0;
                                                GL11.glVertex3d(var9, var11, var148);
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == -235418959) {
                                                   var177 = 1538486985 ^ var177;
                                                   double var114 = var11 + var51;
                                                   GL11.glVertex3d(var9, var114, var13);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 745299195) {
                                                      break label417;
                                                   }

                                                   var177 = 347563328 ^ var177;
                                                   double var72 = var9 + 1.0;
                                                   double var120 = var11 + var51;
                                                   GL11.glVertex3d(var72, var120, var13);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -1982368005) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -1982368005) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != (1085407480 ^ var177));

                                                      int var203 = 952816306 ^ var177;
                                                      throw new RuntimeException("double");
                                                   }

                                                   var177 = 468708940 ^ var177;
                                                   double var76 = var9 + 1.0;
                                                   double var126 = var11 + var51;
                                                   double var162 = var13 + 1.0;
                                                   GL11.glVertex3d(var76, var126, var162);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1453851803) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1453851803) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != (1787050467 ^ var177));

                                                      int var202 = 788407864 ^ var177;
                                                      throw new RuntimeException("double");
                                                   }

                                                   var177 = 778046075 ^ var177;
                                                   double var130 = var11 + var51;
                                                   double var168 = var13 + 1.0;
                                                   GL11.glVertex3d(var9, var130, var168);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 631789378) {
                                                      var177 = 385339897 ^ var177;
                                                      GL11.glEnd();
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == -1843996534) {
                                                         var177 = 2090643925 ^ var177;
                                                         C333.disableRenderState();
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1995658785) {
                                                            do {
                                                               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1995658785) {
                                                               }
                                                            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != (2071315179 ^ var177));

                                                            int var201 = 1371185935 ^ var177;
                                                            throw new IllegalAccessException("double");
                                                         }

                                                         int var200 = 1793163812 ^ var177;
                                                         return;
                                                      }
                                                      break label417;
                                                   }
                                                }
                                                break label412;
                                             }
                                          }
                                       }
                                       break label347;
                                    case 885863978:
                                    default:
                                       break label379;
                                    case 1062828229:
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 607733842) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (1979926091 ^ var177)) {
                                 int var196 = 1954901948 ^ var177;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 639774186
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (1774796935 ^ var177)) {
                                    var196 = 1349499775 ^ var177;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 492877968
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (805226129 ^ var177)) {
                                       var196 = 974237017 ^ var177;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 433887722
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (1950988395 ^ var177)) {
                                          var196 = 1611493249 ^ var177;
                                          throw new RuntimeException("double");
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -841444957) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != (1973701644 ^ var177));

                        int var195 = 1495259001 ^ var177;
                        throw new IllegalAccessException("double");
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -235418959) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (263073861 ^ var177)) {
                           int var219 = 1169769355 ^ var177;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 236625608 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (453536719 ^ var177)) {
                              var219 = 500571479 ^ var177;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 618965482 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (656279327 ^ var177)) {
                                 var219 = 283165369 ^ var177;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 631789378
                                    && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (2110657473 ^ var177)) {
                                    var219 = 633961259 ^ var177;
                                    throw new IllegalAccessException("double");
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != -709886414) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (154384072 ^ var177)) {
                        int var211 = 1265305809 ^ var177;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == -1056449461 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (819339539 ^ var177)) {
                           var211 = 694801186 ^ var177;
                           throw new RuntimeException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1837898336) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (1080805478 ^ var177)) {
                     int var207 = 635155263 ^ var177;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == -1302445013 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (161714268 ^ var177)) {
                        var207 = 1897855203 ^ var177;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == -1843996534 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (105063201 ^ var177)) {
                           var207 = 1163625559 ^ var177;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == 745299195 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) == (75746727 ^ var177)) {
                              var207 = 1347867381 ^ var177;
                              throw new RuntimeException();
                           }
                        }
                     }
                  }
               }
            }
         } else {
            m2604(var177, 641812071);
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1630657435) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var177) != 1443843898);

         throw new RuntimeException("double");
      }
   }

   @Override
   public void onWorldEvent(C102 var1) {
      int var10 = 1445752287;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1318883590) {
         var10 = 1114303103;
         this.m2576();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 324490234) {
            var10 = 113144164;
            this.m2577();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 905153312) {
               var10 = 1115018234;
               boolean var3 = false;
               this.f2513 = var3;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 330211282) {
                  var10 = 1736633840;
                  this.f2512 = null;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1008168835) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1008168835) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 382072501);

                     throw new IllegalAccessException("double");
                  }
               } else {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 330211282) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 770870470);

                  throw new IllegalAccessException("double");
               }
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 905153312) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1906069016);

               throw new IOException("double");
            }
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1610417565) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1398604324
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 324490234
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 130832399
            );

            throw new RuntimeException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1318883590) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1854008168);

         throw new RuntimeException("double");
      }
   }

   @Override
   public void onEnable() {
      int var6 = 1709412121;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 790395083) {
         var6 = 714816878;
         this.f2503.reset();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1423567729) {
            var6 = 2003482001;
            super.onEnable();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1152013173) {
               return;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 790395083) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1796152888 ^ var6)) {
            int var10000 = 328339175 ^ var6;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 69228210 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (472164218 ^ var6)) {
               var10000 = 1521363625 ^ var6;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1152013173 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (243421459 ^ var6)) {
                  var10000 = 271599496 ^ var6;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1423567729 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (293350788 ^ var6)) {
                     var10000 = 1993928882 ^ var6;
                     throw new IOException();
                  }
               }
            }
         }
      }
   }

   @Override
   public void onDisable() {
      int var14;
      label76: {
         var14 = 1656600520;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 367902275) {
            var14 = 1431723325;
            this.m2576();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1431115286) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1431115286) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1421523580);

               throw new IllegalAccessException("double");
            }

            var14 = 270483887;
            C327.release(this);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -2131096200) {
               break label76;
            }

            var14 = 147120658;
            byte var2 = -1;
            this.f2508 = var2;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1176965264) {
               break label76;
            }

            var14 = 561587592;
            boolean var8 = false;
            this.f2513 = var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 197733441) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 197733441) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 216547170);

               throw new RuntimeException("double");
            }

            var14 = 364834292;
            this.f2512 = null;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1376292960) {
               var14 = 1535623544;
               super.onDisable();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -599913534) {
                  return;
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -599913534) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (744713300 ^ var14)) {
               int var10000 = 2067492311 ^ var14;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1376292960 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1072016221 ^ var14)) {
                  var10000 = 188406338 ^ var14;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 367902275 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1514361067 ^ var14)) {
                     var10000 = 313690983 ^ var14;
                     throw new IOException();
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -2131096200) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1588940991 ^ var14)) {
            int var18 = 660456405 ^ var14;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1176965264 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1891794790 ^ var14)) {
               var18 = 1881589663 ^ var14;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1926170897 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1403802110 ^ var14)) {
                  var18 = 115036619 ^ var14;
                  throw new IOException("double");
               }
            }
         }
      }
   }

   @Override
   public String getSuffix() {
      int var9;
      label116: {
         var9 = 1271073041;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1578649738) {
            var9 = 1295015129;
            if (!this.throughWalls.isEnabled()) {
               label91:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
                     case 93191892:
                        var9 = 1915817412;
                     case 208580907:
                        break label91;
                     case 858084195:
                     default:
                        break label116;
                     case 1747055211:
                  }
               }

               Object var19 = null;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1853329885) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1853329885) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != (1796132844 ^ var9));

                  int var18 = 373998821 ^ var9;
                  throw new RuntimeException("double");
               }

               int var17 = 1370848551 ^ var9;
               return (String)var19;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1770186442) {
               break label116;
            }

            var9 = 65238905;
            String var4 = duscbyhkpm(m2602(), var9);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 521911240) {
               break label116;
            }

            var9 = 974114827;

            try {
               if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9) != 8296730) {
                  throw null;
               }

               throw new IOException();
            } catch (IOException var8) {
               switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var9)) {
                  case -797015975:
                     var9 = 1915213407;
                     break;
                  case 486565608:
                     var9 = 1267206793;
                     break;
                  default:
                     throw new RuntimeException("Error in hash");
               }
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1858161925) {
               label107:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
                     case 221076863:
                        int var12 = 1369679548 ^ var9;
                        return var4;
                     case 1104536569:
                        break;
                     case 1629163716:
                        return var4;
                     case 2095776272:
                     default:
                        break label107;
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1858161925) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (908968863 ^ var9)) {
               int var10000 = 820519310 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1578649738 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1710535011 ^ var9)) {
                  var10000 = 8569628 ^ var9;
                  throw new IllegalAccessException("double");
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 521911240) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1953739389 ^ var9)) {
            int var13 = 1244871682 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -797015975 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1767507809 ^ var9)) {
               var13 = 1400083361 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1770186442 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1358815772 ^ var9)) {
                  var13 = 479070567 ^ var9;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 472090393 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1196385335 ^ var9)) {
                     var13 = 307815650 ^ var9;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   static {
      f2517[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
      f2517[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
      f2517[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
      f2517[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
      f2517[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
      f2517[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
      f2517[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
      f2517[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
      f2517[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
      f2517[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
      f2517[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f2517[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f2517[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
      f2517[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
      f2517[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
      f2517[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
      f2517[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
      f2517[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
      f2517[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(4164363208982621877L).nextInt();
      f2514 = 1426924095 ^ var3;
   }

   public static String duscbyhkpm(byte[] var0, int var1) {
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
      String var29 = f2516;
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

   private static byte[] m2595() {
      return new byte[]{0, 0, 0, 4, 0, 0, 0, 0};
   }

   private static byte[] m2596() {
      return new byte[]{0, 0, 0, 6, 0, 0, 0, 4};
   }

   private static byte[] m2597() {
      return new byte[]{0, 0, 0, 6, 0, 0, 0, 10};
   }

   private static byte[] m2598() {
      return new byte[]{0, 0, 0, 5, 0, 0, 0, 16};
   }

   private static byte[] m2599() {
      return new byte[]{0, 0, 0, 4, 0, 0, 0, 21};
   }

   private static byte[] m2600() {
      return new byte[]{0, 0, 0, 4, 0, 0, 0, 25};
   }

   private static byte[] m2601() {
      return new byte[]{0, 0, 0, 4, 0, 0, 0, 29};
   }

   private static byte[] m2602() {
      return new byte[]{0, 0, 0, 13, 0, 0, 0, 33};
   }

   private static byte[] m2603() {
      return new byte[]{
         52,
         123,
         52,
         88,
         52,
         89,
         56,
         81,
         49,
         107,
         52,
         81,
         48,
         91,
         48,
         85,
         48,
         89,
         49,
         76,
         49,
         117,
         50,
         84,
         52,
         87,
         50,
         80,
         57,
         81,
         49,
         90,
         55,
         116,
         48,
         86,
         52,
         85,
         51,
         80,
         49,
         78,
         49,
         17,
         55,
         82,
         52,
         23,
         51,
         19,
         49,
         118,
         56,
         95,
         48,
         86,
         56,
         80,
         49,
         120,
         51,
         92,
         48,
         94,
         53,
         92,
         54,
         97,
         50,
         91,
         56,
         75,
         48,
         90,
         54,
         64,
         50,
         84,
         56,
         81,
         48,
         21,
         54,
         98,
         50,
         82,
         56,
         85,
         48,
         89,
         54,
         70
      };
   }

   private static int m2604(int var0, int var1) {
      return var0 ^ var1;
   }
}
