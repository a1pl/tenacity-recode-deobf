package a.modules.impl.misc;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.logging.Level;
import net.java.games.input.Component;
import net.java.games.input.Controller;
import net.java.games.input.ControllerEnvironment;
import net.java.games.input.Mouse;
import net.java.games.input.Controller.Type;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.util.MouseHelper;
import org.apache.logging.log4j.Logger;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C136 extends C72 {
   private static final long f2952 = 250L;
   private static Field f2953;
   private final C214 f2954;
   private final C295 f2955;
   private final C136.RawMouseHelper f2956;
   private Controller[] f2957;
   private Mouse f2958;
   private long f2959;
   private boolean f2960;
   private static int f2961;
   private transient int f2962;
   private static String[] f2963 = new String[15];

   public C136() {
      int var61 = 1629035595;
      C16 var3 = C16.MISC;
      super("DelayRemover", var3, "Removes jump/click delays and optionally enables raw mouse input.");

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
            case 203474888:
            case 331503723:
               var61 = 208893391;
               this.f2962 = 1123071749 ^ f2961;
               var61 = m3107(var61, 1769439811);
               var61 = 582846906 ^ var61;
               C295[] var24 = new C295[8];
               C295 var7 = new C295("NoJumpDelay", true);
               var24[0] = var7;
               C295 var38 = new C295("NoClickDelay", true);
               var24[1] = var38;
               C295 var39 = new C295("NoSwordBlockDelay", true);
               var24[2] = var39;
               C295 var40 = new C295("FastBreakStart", true);
               var24[3] = var40;
               C295 var41 = new C295("NoInventoryDelay", true);
               var24[4] = var41;
               C295 var42 = new C295("NoRodDelay", true);
               var24[5] = var42;
               C295 var43 = new C295("FastHotbarSwitch", true);
               var24[6] = var43;
               C295 var44 = new C295("RawMouseInput", false);
               var24[7] = var44;
               C214 var14 = new C214("Settings", var24);
               this.f2954 = var14;
               var61 = 92615432 ^ var61;
               C295 var15 = new C295("Status Messages", true);
               this.f2955 = var15;
               var61 = 1508005809 ^ var61;
               C136.RawMouseHelper var16 = new C136.RawMouseHelper(this);
               this.f2956 = var16;
               var61 = 791574031 ^ var61;
               C41[] var18 = new C41[2];
               C214 var28 = this.f2954;
               var18[0] = var28;
               C295 var30 = this.f2955;
               var18[1] = var30;
               this.addSettings(var18);
               int var10000 = 250635755 ^ var61;
               return;
            case 704089673:
               break;
            case 1877355240:
            default:
               throw new RuntimeException();
         }
      }
   }

   @Override
   public void onEnable() {
      int var9 = 716544432;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1437388161) {
         var9 = 1342075234;
         super.onEnable();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 2146667282) {
            var9 = 1740062551;
            C214 var4 = this.f2954;
            String var2 = gmnqjfygwm(m3093(), m3088(), var9);
            if (!var4.isEnabled(var2)) {
               m3107(var9, 254510625);
               return;
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1035598523) {
               var9 = 1793659802;
               this.m3076();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1464376531) {
                  return;
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1437388161) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1576022718 ^ var9)) {
            int var10000 = 1907870143 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1035598523 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (142601999 ^ var9)) {
               var10000 = 1107493345 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1464376531 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (775189754 ^ var9)) {
                  var10000 = 1432370232 ^ var9;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1155910579 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1048546180 ^ var9)) {
                     var10000 = 797027238 ^ var9;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 2146667282 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1421304861 ^ var9)) {
                        var10000 = 1891310212 ^ var9;
                        throw new RuntimeException();
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void onDisable() {
      int var5 = 1394969272;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1725147710) {
         var5 = 1390680332;
         this.m3077();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1759459230) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1759459230) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 177871043);

            throw new IllegalAccessException("double");
         }

         var5 = 825654549;
         super.onDisable();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1984698199) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1725147710) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (187626327 ^ var5)) {
            int var10000 = 1134042917 ^ var5;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1221479062 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (484604050 ^ var5)) {
               var10000 = 502826777 ^ var5;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1984698199 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (184342138 ^ var5)) {
                  var10000 = 1841618348 ^ var5;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   @Override
   public void onTickEvent(C320 var1) {
      int var56 = 716752021;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 1439048873) {
         label335: {
            label334: {
               label333: {
                  label356: {
                     var56 = 1025188931;
                     if (mc.thePlayer == null) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -388423143) {
                           return;
                        }
                     } else {
                        label376: {
                           label346: {
                              var56 = m3107(var56, 1935268599);
                              C214 var6 = this.f2954;
                              String var3 = gmnqjfygwm(m3099(), m3088(), var56);
                              if (var6.isEnabled(var3) != (1313013428 ^ var56)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 1914172834) {
                                    break label356;
                                 }

                                 var56 = 773027377 ^ var56;
                                 m3075((byte)(1615956101 ^ var56));
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 42746923) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 42746923) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != (1666737898 ^ var56));

                                    int var10000 = 237095324 ^ var56;
                                    throw new RuntimeException("double");
                                 }

                                 var56 = 1279717214 ^ var56;
                              } else {
                                 label327:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var56)) {
                                       case 128025406:
                                          var56 ^= 1649777007;
                                          break label327;
                                       case 143921282:
                                          break;
                                       case 810734398:
                                          break label327;
                                       case 1743584788:
                                       default:
                                          break label346;
                                    }
                                 }
                              }

                              C214 var10 = this.f2954;
                              String var44 = gmnqjfygwm(m3096(), m3088(), var56);
                              if (var10.isEnabled(var44) != (739731419 ^ var56)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 1622884057) {
                                    while (true) {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 1622884057) {
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (2060978754 ^ var56)) {
                                          int var65 = 195358209 ^ var56;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 466311130
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1794924797 ^ var56)) {
                                             var65 = 420589067 ^ var56;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 1539654466
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (140380289 ^ var56)) {
                                                var65 = 1586770198 ^ var56;
                                                throw new IllegalAccessException("double");
                                             }
                                          }
                                       }
                                    }
                                 }

                                 var56 = 675916280 ^ var56;
                                 Minecraft var12 = mc;
                                 byte var45 = (byte)(73322019 ^ var56);
                                 var12.leftClickCounter = var45;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 586576152) {
                                    break label335;
                                 }

                                 var56 = 1777505376 ^ var56;
                              } else {
                                 var56 = 1102790040 ^ var56;
                              }

                              C214 var14 = this.f2954;
                              String var46 = gmnqjfygwm(m3098(), m3088(), var56);
                              if (var14.isEnabled(var46) != (1840011843 ^ var56)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 1835192859) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 1835192859) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != (1424011797 ^ var56));

                                    int var69 = 479837131 ^ var56;
                                    throw new RuntimeException("double");
                                 }

                                 var56 = 1874536335 ^ var56;
                                 if (mc.currentScreen == null) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 280751712) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 280751712) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != (1464076117 ^ var56));

                                       int var68 = 1785180441 ^ var56;
                                       throw new RuntimeException("double");
                                    }

                                    var56 = 926353420 ^ var56;
                                    Minecraft var18 = mc;
                                    byte var47 = (byte)(891319744 ^ var56);
                                    var18.leftClickCounter = var47;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -1459376639) {
                                       break label333;
                                    }

                                    var56 = 1806671258 ^ var56;
                                 } else {
                                    var56 = m3107(var56, 1553503638);
                                 }
                              } else {
                                 var56 = 857977369 ^ var56;
                              }

                              C214 var20 = this.f2954;
                              String var48 = gmnqjfygwm(m3095(), m3088(), var56);
                              if (var20.isEnabled(var48) != (1586489434 ^ var56)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -192986414) {
                                    break label376;
                                 }

                                 var56 = 147252157 ^ var56;
                                 PlayerControllerMP var23 = mc.playerController;
                                 byte var49 = (byte)(1447627751 ^ var56);
                                 var23.blockHitDelay = var49;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -1303879878) {
                                    break label335;
                                 }

                                 var56 ^= 721567282;
                              } else {
                                 var56 = 600104335 ^ var56;
                              }

                              C214 var25 = this.f2954;
                              String var50 = gmnqjfygwm(m3094(), m3088(), var56);
                              if (var25.isEnabled(var50) != (2102080981 ^ var56)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -363221333) {
                                    break label335;
                                 }

                                 var56 = 363959831 ^ var56;
                                 if (mc.thePlayer.getHeldItem() != null) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 1205149203) {
                                       break label334;
                                    }

                                    var56 ^= 1389963662;
                                    EntityPlayerSP var31 = mc.thePlayer;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -786673055) {
                                       break label334;
                                    }

                                    var56 ^= 942740213;
                                    Item var33 = var31.getHeldItem().getItem();
                                    ItemFishingRod var51 = Items.fishing_rod;
                                    if (var33 == var51) {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 278185416) {
                                          break label376;
                                       }

                                       var56 ^= 1892840973;
                                       Minecraft var34 = mc;
                                       byte var52 = (byte)(1925246644 ^ var56);
                                       var34.rightClickDelayTimer = var52;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -1777896029) {
                                          break label346;
                                       }

                                       var56 ^= 167525720;
                                    } else {
                                       var56 = m3107(var56, 2033077077);
                                    }
                                 } else {
                                    var56 ^= 331771950;
                                 }
                              } else {
                                 var56 = 108521017 ^ var56;
                              }

                              C214 var36 = this.f2954;
                              String var53 = gmnqjfygwm(m3097(), m3088(), var56);
                              if (var36.isEnabled(var53) != (2067583980 ^ var56)) {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -639197341) {
                                    break label356;
                                 }

                                 var56 = 744184466 ^ var56;
                                 if (this.f2960 != (1466403198 ^ var56)) {
                                    m3107(var56, 309939511);
                                    return;
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -1153676302) {
                                    break label333;
                                 }

                                 var56 = 2122765457 ^ var56;
                                 this.m3076();
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 1326116729) {
                                    break label334;
                                 }

                                 label289:
                                 while (true) {
                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var56)) {
                                       case 19172382:
                                          var56 ^= 1788360468;
                                       case 103062961:
                                          break label289;
                                       case 454766927:
                                          break;
                                       case 616262189:
                                       default:
                                          break label376;
                                    }
                                 }

                                 try {
                                    if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var56) != 45841471) {
                                       throw null;
                                    }

                                    throw new IllegalAccessException();
                                 } catch (IllegalAccessException var57) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var56)) {
                                       case 466311130:
                                          var56 = m3107(var56, 1584256131);
                                          break;
                                       case 1539654466:
                                          var56 = m3107(var56, 1449924112);
                                          break;
                                       default:
                                          throw new IllegalAccessException("Error in hash");
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -391777344) {
                                       while (true) {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 1718953883) {
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (973696304 ^ var56)) {
                                             int var76 = 1186666139 ^ var56;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -391777344
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (120419049 ^ var56)) {
                                                var76 = 990720674 ^ var56;
                                                throw new IOException("double");
                                             }
                                          }
                                       }
                                    }

                                    m3107(var56, 1477081649);
                                    return;
                                 }
                              }

                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var56)) {
                                    case 161284595:
                                       break;
                                    case 247832997:
                                       var56 ^= 1198663848;
                                    case 40049267:
                                       if (this.f2960 == (1011809092 ^ var56)) {
                                          m3107(var56, 2035302157);
                                          return;
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -495461855) {
                                          var56 ^= 1433518994;
                                          this.m3077();
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 1241106099) {
                                             int var75 = 740424863 ^ var56;
                                             return;
                                          }
                                       }
                                       break label376;
                                    case 1185466708:
                                    default:
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 687219274) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != (390667437 ^ var56));

                                       int var74 = 668404553 ^ var56;
                                       throw new RuntimeException("double");
                                 }
                              }
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -1777896029) {
                              }
                           } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != (289117284 ^ var56));

                           int var70 = 1787905779 ^ var56;
                           throw new RuntimeException("double");
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -388423143) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1522954242 ^ var56)) {
                           int var85 = 240492095 ^ var56;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -192986414 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1596694603 ^ var56)) {
                              var85 = 561026677 ^ var56;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -495461855 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (121815020 ^ var56)) {
                                 var85 = 1427588250 ^ var56;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 1241106099 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (298644499 ^ var56)) {
                                    var85 = 1666505890 ^ var56;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 278185416
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1102424312 ^ var56)) {
                                       var85 = 1484854965 ^ var56;
                                       throw new IOException();
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 1914172834) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (938535019 ^ var56)) {
                        int var83 = 20289542 ^ var56;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -639197341 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (408862094 ^ var56)) {
                           var83 = 1110317502 ^ var56;
                           throw new IllegalAccessException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != -1153676302) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (379329641 ^ var56)) {
                     int var81 = 412749850 ^ var56;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -1459376639 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1371648436 ^ var56)) {
                        var81 = 1626005134 ^ var56;
                        throw new IllegalAccessException("double");
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 1205149203) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1685720047 ^ var56)) {
                  int var78 = 1201327854 ^ var56;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -786673055 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1395914002 ^ var56)) {
                     var78 = 1201612080 ^ var56;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == 1326116729 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1358119943 ^ var56)) {
                        var78 = 544985658 ^ var56;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 586576152) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1139527917 ^ var56)) {
               int var71 = 605197766 ^ var56;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -1303879878 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (1097530797 ^ var56)) {
                  var71 = 1811599823 ^ var56;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == -363221333 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) == (96927749 ^ var56)) {
                     var71 = 1457466346 ^ var56;
                     throw new IOException("double");
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 1439048873) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var56) != 2079304290);

         throw new IllegalAccessException("double");
      }
   }

   public static boolean isDelayEnabled(String var0) {
      int var21;
      label185: {
         label184: {
            label205: {
               var21 = 1795944194;
               label157:
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1482651667) {
                  var21 = 1629094493;
                  C342 var4 = C359.INSTANCE.getModuleCollection();
                  C136 var3 = var4.getModule(C136.class);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 147854059) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 147854059) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 651041097);

                     throw new IllegalAccessException("double");
                  }

                  var21 = 957642131;
                  if (var3 != null) {
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -928797543) {
                        break label185;
                     }

                     var21 = 2077156757;
                     if (var3.isEnabled()) {
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -562615125) {
                           break label184;
                        }

                        var21 = 694403829;
                        C214 var11 = var3.f2954;
                        if (var11.getSetting(var0) != null) {
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1260263337) {
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1260263337) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 150214942);

                              throw new IllegalAccessException("double");
                           }

                           var21 = 984237255;
                           C214 var14 = var3.f2954;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -716036551) {
                              break label184;
                           }

                           var21 = 1394701290;
                           if (var14.isEnabled(var0)) {
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -1727291566) {
                                 break label185;
                              }

                              var21 = 807237098;
                              byte var16 = 1;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -2132037807) {
                                 break label205;
                              }

                              label164:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21)) {
                                    case 221848680:
                                       var21 = 905987128;
                                       break label164;
                                    case 353184709:
                                    default:
                                       break label157;
                                    case 1444061399:
                                       break label164;
                                    case 2123883047:
                                 }
                              }

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21) != 144749100) {
                                    throw null;
                                 }

                                 throw new IOException();
                              } catch (IOException var22) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var21)) {
                                    case -1342037567:
                                       var21 = 1554058873 ^ var21;
                                       break;
                                    case -685974959:
                                       var21 = 1346556171 ^ var21;
                                       break;
                                    default:
                                       throw new RuntimeException("Error in hash");
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1426739723) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1426739723) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != (1260379890 ^ var21));

                                    int var27 = 578641506 ^ var21;
                                    throw new RuntimeException("double");
                                 }

                                 int var26 = 1576828312 ^ var21;
                                 return (boolean)var16;
                              }
                           }

                           label148:
                           while (true) {
                              switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21)) {
                                 case 17859508:
                                    var21 = 1754942311;
                                    break label148;
                                 case 416409679:
                                 default:
                                    break label185;
                                 case 1703599571:
                                    break;
                                 case 2029501635:
                                    break label148;
                              }
                           }
                        } else {
                           var21 = m3107(var21, 1106872722);
                        }
                     } else {
                        var21 = m3107(var21, 324316914);
                     }
                  } else {
                     label179:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21)) {
                           case 244816600:
                              var21 = 1754942311;
                           case 581339520:
                              break label179;
                           case 1572215175:
                              break;
                           case 1991957571:
                           default:
                              break label205;
                        }
                     }
                  }

                  byte var38 = (byte)(1754942311 ^ var21);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1154636603) {
                     int var37 = 1606909118 ^ var21;
                     return (boolean)var38;
                  }
                  break label184;
               }

               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1482651667) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != (275708744 ^ var21));

               int var10000 = 2138903551 ^ var21;
               throw new IllegalAccessException("double");
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -2132037807) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1166072952 ^ var21)) {
                  int var30 = 663048885 ^ var21;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -1342037567 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1001123343 ^ var21)) {
                     var30 = 613420691 ^ var21;
                     throw new RuntimeException("double");
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -685974959) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (6063670 ^ var21)) {
               int var32 = 361542473 ^ var21;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -562615125 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1258237136 ^ var21)) {
                  var32 = 336766871 ^ var21;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -716036551 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1433415502 ^ var21)) {
                     var32 = 1188018521 ^ var21;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -1159086391 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (169795238 ^ var21)) {
                        var32 = 617394426 ^ var21;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1154636603 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (359407714 ^ var21)) {
                           var32 = 573175050 ^ var21;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -928797543) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1208934964 ^ var21)) {
            int var28 = 1809257750 ^ var21;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -1727291566 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (758216185 ^ var21)) {
               var28 = 1854624645 ^ var21;
               throw new RuntimeException("double");
            }
         }
      }
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   private static void m3075(int var0) {
      int var21;
      label207: {
         label199: {
            var21 = 2095497046;
            label148:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -415892813) {
               label186: {
                  label185: {
                     label184: {
                        label183: {
                           label182: {
                              label200: {
                                 var21 = 531264411;
                                 if (f2953 == null) {
                                    try {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -44852008) {
                                          break label199;
                                       }

                                       var21 = 1273957967;
                                       String var2 = gmnqjfygwm(m3089(), m3088(), var21);
                                       f2953 = EntityLivingBase.class.getDeclaredField(var2);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1601729146) {
                                          break label148;
                                       }

                                       var21 = 658782753;
                                       Field var7 = f2953;
                                       boolean var10 = true;
                                       var7.setAccessible(var10);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 975294729) {
                                          break label148;
                                       }
                                    } catch (ReflectiveOperationException var20) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var21)) {
                                          case -654951032:
                                             break label200;
                                          case -44852008:
                                             break label182;
                                          case 975294729:
                                             break label183;
                                          case 1601729146:
                                             break label184;
                                          default:
                                             throw new IllegalAccessException("Error in hash");
                                       }
                                    }

                                    var21 = 455002033;
                                 } else {
                                    label179:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21)) {
                                          case 224010326:
                                             var21 = 455002033;
                                             break label179;
                                          case 1197551201:
                                             break;
                                          case 1571056595:
                                             break label179;
                                          case 2007135506:
                                          default:
                                             break label199;
                                       }
                                    }
                                 }

                                 try {
                                    Field var8 = f2953;
                                    EntityPlayerSP var12 = mc.thePlayer;
                                    Integer var13 = var0;
                                    var8.set(var12, var13);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -654951032) {
                                       break label148;
                                    }
                                    break label186;
                                 } catch (ReflectiveOperationException var19) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var21)) {
                                       case -654951032:
                                          break;
                                       case -44852008:
                                          break label182;
                                       case 975294729:
                                          break label183;
                                       case 1601729146:
                                          break label184;
                                       default:
                                          throw new IllegalAccessException("Error in hash");
                                    }
                                 }
                              }

                              var21 = 618469177 ^ var21;
                              break label185;
                           }

                           var21 = 543793939 ^ var21;
                           break label185;
                        }

                        var21 = 411560617 ^ var21;
                        break label185;
                     }

                     var21 = 1949097671 ^ var21;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -31554495) {
                     int var10000 = 1147318702 ^ var21;
                     return;
                  }
                  break label207;
               }

               var21 = 309097045 ^ var21;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1268100896) {
                  var21 = 419732924 ^ var21;

                  label130: {
                     label129: {
                        label128: {
                           try {
                              if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var21) != 266665564) {
                                 throw null;
                              }
                           } catch (RuntimeException var18) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var21)) {
                                 case -2085535040:
                                    break label128;
                                 case -1340056776:
                                    break label129;
                                 default:
                                    throw new RuntimeException("Error in hash");
                              }
                           }

                           try {
                              throw new RuntimeException();
                           } catch (RuntimeException var17) {
                              switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var21)) {
                                 case -2085535040:
                                    break;
                                 case -1340056776:
                                    break label129;
                                 default:
                                    throw new RuntimeException("Error in hash");
                              }
                           }
                        }

                        var21 = m3107(var21, 828136311);
                        break label130;
                     }

                     var21 = 925792328 ^ var21;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 156473721) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 156473721) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != (1667907774 ^ var21));

                     int var29 = 1802879255 ^ var21;
                     throw new RuntimeException("double");
                  }

                  int var28 = 1519063561 ^ var21;
                  return;
               }
               break label207;
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -415892813) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1289132035 ^ var21)) {
                  int var30 = 564261927 ^ var21;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 975294729 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1628457801 ^ var21)) {
                     var30 = 1014922986 ^ var21;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -1340056776 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1250523465 ^ var21)) {
                        var30 = 34014876 ^ var21;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1601729146 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (270181400 ^ var21)) {
                           var30 = 361779317 ^ var21;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -654951032 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1812110617 ^ var21)) {
                              var30 = 1600514247 ^ var21;
                              throw new RuntimeException();
                           }
                        }
                     }
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -44852008) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 128674431);

         throw new RuntimeException("double");
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -31554495) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1794313755 ^ var21)) {
            int var24 = 1894642421 ^ var21;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == 1268100896 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1937330794 ^ var21)) {
               var24 = 835574204 ^ var21;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -2085535040 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (1171039577 ^ var21)) {
                  var24 = 12402504 ^ var21;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -586479309 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == (660548850 ^ var21)) {
                     var24 = 1887028778 ^ var21;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }
      }
   }

   public void rescan() {
      int var6 = 1555282416;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -442642558) {
         var6 = 1108437428;
         this.m3078();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 277564834) {
            var6 = 73807876;
            String var2 = gmnqjfygwm(m3100(), m3088(), var6);
            this.m3086(var2);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 590463008) {
               return;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 277564834) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (214601882 ^ var6)) {
            int var10000 = 566868969 ^ var6;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -442642558 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1306467747 ^ var6)) {
               var10000 = 1352678452 ^ var6;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 590463008 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (915598360 ^ var6)) {
                  var10000 = 1324124038 ^ var6;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -495660568 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1729994456 ^ var6)) {
                     var10000 = 1045944224 ^ var6;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      }
   }

   private void m3076() {
      int var11 = 1339541038;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 2126393714) {
         var11 = 2082612573;
         this.m3078();
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -518968597) {
            var11 = 475804244;
            Minecraft var3 = mc;
            C136.RawMouseHelper var6 = this.f2956;
            var3.mouseHelper = var6;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -488533344) {
               var11 = 1823445475;
               boolean var7 = true;
               this.f2960 = var7;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1702661915) {
                  var11 = 870845584;
                  String var8 = gmnqjfygwm(m3101(), m3088(), var11);
                  this.m3086(var8);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1623169919) {
                     return;
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -903701656) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1378525502 ^ var11)) {
                  int var14 = 90393981 ^ var11;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -488533344 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1686323466 ^ var11)) {
                     var14 = 654051624 ^ var11;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1623169919 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1362238133 ^ var11)) {
                        var14 = 592352314 ^ var11;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1702661915 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (836625240 ^ var11)) {
                           var14 = 290723576 ^ var11;
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -518968597) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (802048565 ^ var11)) {
            int var10000 = 1144494315 ^ var11;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 2126393714 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1211998388 ^ var11)) {
               var10000 = 1081238971 ^ var11;
               throw new IOException("double");
            }
         }
      }
   }

   private void m3077() {
      int var14;
      label75: {
         var14 = 2035558974;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -895397389) {
            var14 = 1761345683;
            this.m3078();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1205863579) {
               break label75;
            }

            var14 = 1177492199;
            if (mc.mouseHelper instanceof C136.RawMouseHelper) {
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 830003002) {
                  break label75;
               }

               var14 = 311451434;
               Minecraft var6 = mc;
               MouseHelper var2 = new MouseHelper();
               var6.mouseHelper = var2;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1803355824) {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1803355824) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1490910026);

                  throw new IOException("double");
               }

               var14 = 379717268;
            } else {
               var14 = 379717268;
            }

            byte var9 = (byte)(379717268 ^ var14);
            this.f2960 = (boolean)var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1257229152) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != -1257229152) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != (539070709 ^ var14));

               int var20 = 332152181 ^ var14;
               throw new RuntimeException("double");
            }

            var14 = 2120503008 ^ var14;
            String var10 = gmnqjfygwm(m3102(), m3088(), var14);
            this.m3086(var10);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1177699235) {
               int var19 = 515894585 ^ var14;
               return;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1177699235) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1566156080 ^ var14)) {
               int var10000 = 207416924 ^ var14;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -1278399893 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (2017570175 ^ var14)) {
                  var10000 = 2075855495 ^ var14;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == -895397389 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1249867864 ^ var14)) {
                     var10000 = 629751867 ^ var14;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 830003002) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1283697199 ^ var14)) {
            int var21 = 1312550431 ^ var14;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1205863579 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == (1814606150 ^ var14)) {
               var21 = 467153083 ^ var14;
               throw new IOException("double");
            }
         }
      }
   }

   private void m3078() {
      int var9 = 726027744;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 1513254657) {
         var9 = 32176097;
         this.f2958 = null;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 257408776) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 257408776) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 984444766);

            throw new IllegalAccessException("double");
         }

         var9 = 494252175;
         this.f2957 = null;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -340949896) {
            var9 = 1120851259;
            this.f2959 = 0L;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 376875482) {
               return;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 1513254657) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1364033154 ^ var9)) {
            int var10000 = 150780790 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 376875482 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (38544133 ^ var9)) {
               var10000 = 345277887 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -340949896 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (469935691 ^ var9)) {
                  var10000 = 874790990 ^ var9;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   private int[] m3079() {
      int[] var26;
      int var61;
      label501: {
         label469: {
            label468: {
               label467: {
                  label466: {
                     label465: {
                        label464: {
                           label463: {
                              label462: {
                                 var61 = 1761607491;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1207958043) {
                                    var61 = 1278272276;
                                    Mouse var7 = this.f2958;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1636243618) {
                                       break label462;
                                    }

                                    var61 = 233918312;
                                    if (var7 == null) {
                                       var61 = m3107(var61, 2121578144);
                                       long var8 = System.currentTimeMillis();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1674588605) {
                                          break label463;
                                       }

                                       var61 = 1041199339 ^ var61;
                                       long var53 = this.f2959;
                                       long var107;
                                       if (((var107 = var8 - var53) == 0L ? 0 : (var107 < 0L ? -1 : 1)) < (1300924707 ^ var61)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1817463066) {
                                             int var101 = 1734607587 ^ var61;
                                             return null;
                                          }
                                          break label465;
                                       }

                                       label455:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                                             case 104604729:
                                                var61 ^= 1166564333;
                                                break label455;
                                             case 1508611683:
                                                break;
                                             case 1859363283:
                                             default:
                                                break label462;
                                             case 1901852174:
                                                break label455;
                                          }
                                       }

                                       long var41 = var8 + 250L;
                                       this.f2959 = var41;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1075222128) {
                                          var61 ^= 1698664108;

                                          ReflectiveOperationException var79;
                                          label441: {
                                             label440: {
                                                label439: {
                                                   label438: {
                                                      label437: {
                                                         label436: {
                                                            label435: {
                                                               label434: {
                                                                  label433: {
                                                                     label432: {
                                                                        label431: {
                                                                           label479: {
                                                                              Mouse var10;
                                                                              try {
                                                                                 var10 = this.m3080();
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1777001235) {
                                                                                    break label464;
                                                                                 }
                                                                              } catch (ReflectiveOperationException var68) {
                                                                                 var79 = var68;
                                                                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var61)) {
                                                                                    case -1413156670:
                                                                                       break label440;
                                                                                    case -61804109:
                                                                                       break label436;
                                                                                    case 1561994704:
                                                                                       break label439;
                                                                                    case 1777001235:
                                                                                       break label438;
                                                                                    case 1845738249:
                                                                                       break label437;
                                                                                    default:
                                                                                       throw new IOException("Error in hash");
                                                                                 }
                                                                              } catch (Throwable var69) {
                                                                                 var79 = var69;
                                                                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var61)) {
                                                                                    case -1413156670:
                                                                                       break label432;
                                                                                    case -61804109:
                                                                                       break label479;
                                                                                    case 1561994704:
                                                                                       break label431;
                                                                                    case 1777001235:
                                                                                       break label433;
                                                                                    case 1845738249:
                                                                                       break label434;
                                                                                    default:
                                                                                       throw new IOException("Error in hash");
                                                                                 }
                                                                              }

                                                                              var61 ^= 313999956;
                                                                              if (var10 == null) {
                                                                                 label372:
                                                                                 while (true) {
                                                                                    switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                                                                                       case 119268610:
                                                                                          var61 ^= 592620788;
                                                                                       case 1501951494:
                                                                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -423258606) {
                                                                                             var61 = m3107(var61, 810580367);

                                                                                             label528: {
                                                                                                label327: {
                                                                                                   label326: {
                                                                                                      try {
                                                                                                         if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)
                                                                                                            != 38364525) {
                                                                                                            throw null;
                                                                                                         }
                                                                                                      } catch (IOException var65) {
                                                                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var61)) {
                                                                                                            case 1087085250:
                                                                                                               break label327;
                                                                                                            case 1682332267:
                                                                                                               break label326;
                                                                                                            default:
                                                                                                               throw new IOException("Error in hash");
                                                                                                         }
                                                                                                      }

                                                                                                      try {
                                                                                                         throw new IOException();
                                                                                                      } catch (IOException var64) {
                                                                                                         switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var61)) {
                                                                                                            case 1087085250:
                                                                                                               break label327;
                                                                                                            case 1682332267:
                                                                                                               break;
                                                                                                            default:
                                                                                                               throw new IOException("Error in hash");
                                                                                                         }
                                                                                                      }
                                                                                                   }

                                                                                                   var61 = 562183016 ^ var61;
                                                                                                   break label528;
                                                                                                }

                                                                                                var61 = 85164925 ^ var61;
                                                                                             }

                                                                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1750565162) {
                                                                                                m3107(var61, 921042212);
                                                                                                return null;
                                                                                             }
                                                                                             break label467;
                                                                                          }
                                                                                       case 438080171:
                                                                                       default:
                                                                                          break label372;
                                                                                       case 1373982313:
                                                                                    }
                                                                                 }

                                                                                 while (true) {
                                                                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1572793082) {
                                                                                    }

                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (620356762 ^ var61)) {
                                                                                       int var87 = 1265111633 ^ var61;
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -423258606
                                                                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1472998485 ^ var61)) {
                                                                                          int var88 = 1397142368 ^ var61;
                                                                                          throw new IOException("double");
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }

                                                                              try {
                                                                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -61804109) {
                                                                                    var61 ^= 720535598;
                                                                                    this.f2958 = var10;
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1413156670) {
                                                                                       break label466;
                                                                                    }

                                                                                    var61 ^= 2025384313;
                                                                                    String var44 = gmnqjfygwm(m3103(), m3088(), var61);
                                                                                    this.m3086(var44);
                                                                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1845738249) {
                                                                                       var61 ^= 644035547;
                                                                                       var26 = m3082(var10);
                                                                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1561994704) {
                                                                                          break label501;
                                                                                       }
                                                                                       break label467;
                                                                                    }
                                                                                 }
                                                                                 break label465;
                                                                              } catch (ReflectiveOperationException var66) {
                                                                                 var79 = var66;
                                                                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var61)) {
                                                                                    case -1413156670:
                                                                                       break label440;
                                                                                    case -61804109:
                                                                                       break label436;
                                                                                    case 1561994704:
                                                                                       break label439;
                                                                                    case 1777001235:
                                                                                       break label438;
                                                                                    case 1845738249:
                                                                                       break label437;
                                                                                    default:
                                                                                       throw new IOException("Error in hash");
                                                                                 }
                                                                              } catch (Throwable var67) {
                                                                                 var79 = var67;
                                                                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var61)) {
                                                                                    case -1413156670:
                                                                                       break label432;
                                                                                    case -61804109:
                                                                                       break;
                                                                                    case 1561994704:
                                                                                       break label431;
                                                                                    case 1777001235:
                                                                                       break label433;
                                                                                    case 1845738249:
                                                                                       break label434;
                                                                                    default:
                                                                                       throw new IOException("Error in hash");
                                                                                 }
                                                                              }
                                                                           }

                                                                           var61 ^= 2034714482;
                                                                           break label435;
                                                                        }

                                                                        var61 ^= 225320446;
                                                                        break label435;
                                                                     }

                                                                     var61 = m3107(var61, 1404421980);
                                                                     break label435;
                                                                  }

                                                                  var61 ^= 1810892070;
                                                                  break label435;
                                                               }

                                                               var61 = m3107(var61, 722284069);
                                                            }

                                                            Throwable var58 = var79;
                                                            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 912968224) {
                                                               var61 ^= 129009898;
                                                               Logger var31 = C359.LOGGER;
                                                               String var48 = gmnqjfygwm(m3105(), m3088(), var61);
                                                               var31.error(var48, var58);
                                                               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 200183152) {
                                                                  var61 = 1882459602 ^ var61;
                                                                  this.f2959 = Long.MAX_VALUE;
                                                                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1974541341) {
                                                                     int var80 = 178704765 ^ var61;
                                                                     return null;
                                                                  }
                                                                  break label469;
                                                               }
                                                               break label467;
                                                            }
                                                            break label466;
                                                         }

                                                         var61 = m3107(var61, 192844064);
                                                         break label441;
                                                      }

                                                      var61 = m3107(var61, 1496643703);
                                                      break label441;
                                                   }

                                                   var61 = 432657268 ^ var61;
                                                   break label441;
                                                }

                                                var61 = m3107(var61, 2136460204);
                                                break label441;
                                             }

                                             var61 = 562827534 ^ var61;
                                          }

                                          ReflectiveOperationException var57 = var79;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1482393421) {
                                             var61 = 2093471616 ^ var61;
                                             Logger var28 = C359.LOGGER;
                                             String var45 = gmnqjfygwm(m3106(), m3088(), var61);
                                             var28.error(var45, var57);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1100661936) {
                                                break label468;
                                             }

                                             var61 ^= 1117488302;
                                             this.f2959 = Long.MAX_VALUE;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1430708674) {
                                                break label468;
                                             }

                                             var61 = 2073144142 ^ var61;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1983136847) {
                                                label347:
                                                while (true) {
                                                   switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                                                      case 257910349:
                                                         var61 ^= 93517296;
                                                      case 1839701280:
                                                         break label347;
                                                      case 1877974964:
                                                         break;
                                                      case 1914525867:
                                                      default:
                                                         break label469;
                                                   }
                                                }

                                                label305: {
                                                   label304: {
                                                      label303: {
                                                         try {
                                                            if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61) != 101480520) {
                                                               throw null;
                                                            }
                                                         } catch (IOException var63) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var61)) {
                                                               case -1520692175:
                                                                  break label303;
                                                               case -12272893:
                                                                  break label304;
                                                               default:
                                                                  throw new RuntimeException("Error in hash");
                                                            }
                                                         }

                                                         try {
                                                            throw new IOException();
                                                         } catch (IOException var62) {
                                                            switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var61)) {
                                                               case -1520692175:
                                                                  break;
                                                               case -12272893:
                                                                  break label304;
                                                               default:
                                                                  throw new RuntimeException("Error in hash");
                                                            }
                                                         }
                                                      }

                                                      var61 = 1664106929 ^ var61;
                                                      break label305;
                                                   }

                                                   var61 = 678646871 ^ var61;
                                                }

                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1126295110) {
                                                   do {
                                                      while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1126295110) {
                                                      }
                                                   } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (703517409 ^ var61));

                                                   int var82 = 387905348 ^ var61;
                                                   throw new IOException("double");
                                                }

                                                m3107(var61, 745852470);
                                                return null;
                                             }
                                          }
                                          break label463;
                                       }
                                       break label462;
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1871346496) {
                                       do {
                                          while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1871346496) {
                                          }
                                       } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 726064840);

                                       throw new RuntimeException("double");
                                    }

                                    var61 = 209697299;
                                    if (var7.poll()) {
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var61)) {
                                             case 137852155:
                                             case 271005313:
                                                return m3082(var7);
                                             case 1131871107:
                                             default:
                                                break label467;
                                             case 1421911983:
                                          }
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1677578392) {
                                       var61 = 583841877;
                                       this.f2958 = null;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 375767721) {
                                          var61 = 1171016922;
                                          String var52 = gmnqjfygwm(m3104(), m3088(), var61);
                                          this.m3086(var52);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 778200786) {
                                             return null;
                                          }

                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -12272893) {
                                             }
                                          } while (
                                             mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1867449185
                                                || mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 778200786
                                                || mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1324793331
                                          );

                                          throw new IOException("double");
                                       }
                                       break label464;
                                    }
                                 }

                                 while (true) {
                                    while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1677578392) {
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (965820502 ^ var61)) {
                                       int var10000 = 775023522 ^ var61;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1207958043
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (564409176 ^ var61)) {
                                          var10000 = 791266308 ^ var61;
                                          throw new IllegalAccessException("double");
                                       }
                                    }
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1075222128) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (466135398 ^ var61)) {
                                    int var105 = 2035750089 ^ var61;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1636243618
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (256761967 ^ var61)) {
                                       var105 = 240997180 ^ var61;
                                       throw new RuntimeException("double");
                                    }
                                 }
                              }
                           }

                           while (true) {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1983136847) {
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (11563829 ^ var61)) {
                                 int var102 = 725445426 ^ var61;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1674588605 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (193909795 ^ var61)
                                    )
                                  {
                                    var102 = 1660016694 ^ var61;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1482393421
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1276362280 ^ var61)) {
                                       var102 = 13439875 ^ var61;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 375767721) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (500512463 ^ var61)) {
                              int var95 = 1049529731 ^ var61;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1777001235 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1779910618 ^ var61)) {
                                 var95 = 794778850 ^ var61;
                                 throw new RuntimeException("double");
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 2056336313) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1233614253 ^ var61)) {
                           int var97 = 937340259 ^ var61;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -61804109 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1508305486 ^ var61)) {
                              var97 = 299246917 ^ var61;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1817463066 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1654632847 ^ var61)) {
                                 var97 = 1116857846 ^ var61;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1845738249 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1091433302 ^ var61)
                                    )
                                  {
                                    var97 = 1381809439 ^ var61;
                                    throw new IllegalAccessException();
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1413156670) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (491585408 ^ var61)) {
                        int var85 = 1657179170 ^ var61;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 912968224 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1336740368 ^ var61)) {
                           var85 = 1933449930 ^ var61;
                           throw new IOException("double");
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1682332267) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (1096009484 ^ var61)) {
                     int var89 = 1790139268 ^ var61;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1750565162 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (993442290 ^ var61)) {
                        var89 = 737261797 ^ var61;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1467244033 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (105022175 ^ var61)) {
                           var89 = 361425244 ^ var61;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 200183152 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (823912442 ^ var61)) {
                              var89 = 736691256 ^ var61;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == -1520692175 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (978924222 ^ var61)) {
                                 var89 = 805372883 ^ var61;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1561994704 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (2077492964 ^ var61)
                                    )
                                  {
                                    var89 = 1637473703 ^ var61;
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
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != 1100661936) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (64804349 ^ var61)) {
                  int var83 = 987326513 ^ var61;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == 1430708674 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) == (961301685 ^ var61)) {
                     var83 = 1852861519 ^ var61;
                     throw new IllegalAccessException("double");
                  }
               }
            }
         }

         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != -1974541341) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var61) != (850305151 ^ var61));

         int var81 = 1440157311 ^ var61;
         throw new IOException("double");
      }

      var61 = 1075091941 ^ var61;
      return var26;
   }

   private Mouse m3080() throws ReflectiveOperationException {
      int var38;
      label269: {
         label268: {
            label267: {
               label266: {
                  label284: {
                     var38 = 607466542;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 564765041) {
                        var38 = 1139998958;
                        Controller[] var3 = this.m3081();
                        int var4 = var3.length;
                        int var5 = 0;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 530057074) {
                           var38 = 2103024872;

                           label263:
                           while (true) {
                              if (var5 >= var4) {
                                 m3107(var38, 1545801050);
                                 return null;
                              }

                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -355670205) {
                                 break label284;
                              }

                              var38 ^= 525855629;
                              Controller var6 = var3[var5];
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 276020011) {
                                 break label284;
                              }

                              var38 = 2107680127 ^ var38;
                              Type var17 = var6.getType();
                              Type var33 = Type.MOUSE;
                              if (var17 != var33) {
                                 var38 ^= 1742338753;
                              } else {
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -42561328) {
                                    break;
                                 }

                                 var38 ^= 880624561;
                                 if (var6 instanceof Mouse != (735285675 ^ var38)) {
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1587318105) {
                                       break label268;
                                    }

                                    var38 ^= 635010703;
                                    if (var6.poll() != (235597604 ^ var38)) {
                                       var38 ^= 1272559272;
                                       Mouse var7 = (Mouse)var6;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 781896802) {
                                          break label269;
                                       }

                                       var38 ^= 731195236;
                                       int[] var8 = m3082(var7);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1916008259) {
                                          break label266;
                                       }

                                       var38 ^= 2068997028;
                                       byte var34 = (byte)(353639756 ^ var38);
                                       if (var8[var34] != (353639756 ^ var38)) {
                                          while (true) {
                                             switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                                case 148303319:
                                                   int var43 = 179126153 ^ var38;
                                                   return var7;
                                                case 236199771:
                                                   break;
                                                case 749084947:
                                                   return var7;
                                                case 864604287:
                                                default:
                                                   break label269;
                                             }
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1465849248) {
                                          break label266;
                                       }

                                       var38 ^= 1494264935;
                                       byte var35 = (byte)(1275375914 ^ var38);
                                       if (var8[var35] != (1275375915 ^ var38)) {
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1613072730) {
                                             int var42 = 1404933102 ^ var38;
                                             return var7;
                                          }
                                          break;
                                       }

                                       var38 ^= 879991280;
                                    } else {
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1884780832) {
                                          break label266;
                                       }

                                       var38 = 1470322691 ^ var38;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -850544326) {
                                          do {
                                             while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -850544326) {
                                             }
                                          } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != (1035268132 ^ var38));

                                          int var10000 = 491000329 ^ var38;
                                          throw new IOException("double");
                                       }

                                       label242:
                                       while (true) {
                                          switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                             case 230198130:
                                                var38 ^= 1125573774;
                                                break label242;
                                             case 1327008909:
                                             default:
                                                break label284;
                                             case 1732455896:
                                                break label242;
                                             case 2122323863:
                                          }
                                       }

                                       try {
                                          if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38) != 64137384) {
                                             throw null;
                                          }

                                          throw new RuntimeException();
                                       } catch (RuntimeException var39) {
                                          switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var38)) {
                                             case -704996024:
                                                var38 = 1597935000 ^ var38;
                                                break;
                                             case 773494507:
                                                var38 = m3107(var38, 541232364);
                                                break;
                                             default:
                                                throw new RuntimeException("Error in hash");
                                          }
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 739176842) {
                                          break label267;
                                       }

                                       var38 ^= 1039595242;
                                    }
                                 } else {
                                    label255:
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                          case 82428392:
                                             var38 ^= 1403304304;
                                             break label255;
                                          case 1018549680:
                                          default:
                                             break label263;
                                          case 1515416038:
                                             break label255;
                                          case 1829237387:
                                       }
                                    }
                                 }
                              }

                              var5 += 2021075162 ^ var38;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -1011267877) {
                                 break label266;
                              }

                              label204:
                              while (true) {
                                 switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38)) {
                                    case 157722463:
                                       var38 ^= 186445621;
                                       break label204;
                                    case 866025216:
                                    default:
                                       break label267;
                                    case 1216105296:
                                       break;
                                    case 1439747038:
                                       break label204;
                                 }
                              }

                              try {
                                 if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var38) != 262185014) {
                                    throw null;
                                 }

                                 throw new IllegalAccessException();
                              } catch (IllegalAccessException var40) {
                                 switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var38)) {
                                    case -1688322189:
                                       var38 ^= 66426269;
                                       break;
                                    case 1450251448:
                                       var38 ^= 2052092132;
                                       break;
                                    default:
                                       throw new RuntimeException("Error in hash");
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -2064477285) {
                                    break label268;
                                 }

                                 var38 = m3107(var38, 231198363);
                              }
                           }
                        }
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -42561328) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1017427717 ^ var38)) {
                           int var45 = 1207493578 ^ var38;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 564765041 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (312791868 ^ var38)) {
                              var45 = 1542722968 ^ var38;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 530057074 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1908115225 ^ var38)) {
                                 var45 = 1709172571 ^ var38;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1613072730 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (2063902536 ^ var38)
                                    )
                                  {
                                    var45 = 162900747 ^ var38;
                                    throw new IllegalAccessException();
                                 }
                              }
                           }
                        }
                     }
                  }

                  while (true) {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != -704996024) {
                     }

                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1279891909 ^ var38)) {
                        int var58 = 666725125 ^ var38;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 276020011 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1634670893 ^ var38)) {
                           var58 = 1925074341 ^ var38;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -355670205 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (261358073 ^ var38)) {
                              var58 = 1597235747 ^ var38;
                              throw new IOException("double");
                           }
                        }
                     }
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1884780832) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1866370901 ^ var38)) {
                     int var54 = 229308581 ^ var38;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1465849248 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (725895395 ^ var38)) {
                        var54 = 738898362 ^ var38;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1916008259 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (863869874 ^ var38)) {
                           var54 = 1825164445 ^ var38;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -1011267877 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (2067324400 ^ var38)) {
                              var54 = 1709650842 ^ var38;
                              throw new RuntimeException("double");
                           }
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 739176842) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (434115007 ^ var38)) {
                  int var49 = 1448145624 ^ var38;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 1450251448 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (1934667409 ^ var38)) {
                     var49 = 1201349722 ^ var38;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == 198479249 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (707689702 ^ var38)) {
                        var49 = 1126844080 ^ var38;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 1587318105) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (244231104 ^ var38)) {
               int var52 = 523043628 ^ var38;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == -2064477285 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) == (2123522453 ^ var38)) {
                  var52 = 1880790458 ^ var38;
                  throw new RuntimeException("double");
               }
            }
         }
      }

      do {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != 781896802) {
         }
      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var38) != (1967366276 ^ var38));

      int var44 = 2089151627 ^ var38;
      throw new RuntimeException("double");
   }

   private Controller[] m3081() throws ReflectiveOperationException {
      int var9 = 602835709;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 527718377) {
         var9 = 1398718738;
         if (this.f2957 != null) {
            return this.f2957;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1695151982) {
            var9 = 967054949;
            Controller[] var2 = m3085();
            this.f2957 = var2;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -853494999) {
               return this.f2957;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != -1695151982) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1719035417 ^ var9)) {
            int var10000 = 956159700 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -853494999 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (7154769 ^ var9)) {
               var10000 = 1308933923 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 527718377 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (501596461 ^ var9)) {
                  var10000 = 695988081 ^ var9;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == -1018011984 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1048681441 ^ var9)) {
                     var10000 = 157005593 ^ var9;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   private static int[] m3082(Mouse var0) {
      int var15 = 65477668;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 523821344) {
         var15 = 1199976699;
         int[] var4 = new int[2];
         byte var2 = 0;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1009879002) {
            var15 = 1463459884;
            int var8 = (int)m3083(var0.getX());
            var4[var2] = var8;
            byte var5 = 1;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1177222814) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -1177222814) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 807699542);

               throw new RuntimeException("double");
            }

            var15 = 888135686;
            int var12 = (int)m3083(var0.getY());
            var4[var5] = var12;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1484849103) {
               return var4;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != -679968213) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (439260660 ^ var15)) {
            int var10000 = 680620985 ^ var15;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 523821344 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (13780495 ^ var15)) {
               var10000 = 904398026 ^ var15;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1009879002 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (287739917 ^ var15)) {
                  var10000 = 918227314 ^ var15;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -1484849103 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1924220655 ^ var15)) {
                     var10000 = 1263290862 ^ var15;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      }
   }

   private static float m3083(Component var0) {
      int var6 = 1120433536;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 373533698) {
         label128: {
            var6 = 1346307335;
            if (var0 != null) {
               var6 = m3107(var6, 945009872);
               float var16 = var0.getPollData();
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1130729147) {
                  int var15 = 757316954 ^ var6;
                  return var16;
               }
            } else {
               label117: {
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -2114443206) {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -2114443206) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1552311051);

                     throw new IOException("double");
                  }

                  var6 = 1953956469;
                  float var3 = 0.0F;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1548217429) {
                     break label128;
                  }

                  label103:
                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var6)) {
                        case 27713717:
                           var6 = 845975502;
                        case 837368826:
                           break label103;
                        case 1651342228:
                           break;
                        case 1789460745:
                        default:
                           break label117;
                     }
                  }

                  try {
                     if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var6) != 28468467) {
                        throw null;
                     }

                     throw new IOException();
                  } catch (IOException var7) {
                     switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var6)) {
                        case -1822130575:
                           var6 = m3107(var6, 161901938);
                           break;
                        case -1399492911:
                           var6 ^= 240668518;
                           break;
                        default:
                           throw new IllegalAccessException("Error in hash");
                     }
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -564718111) {
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var6)) {
                           case 11894629:
                              return var3;
                           case 64564358:
                              int var10 = 2122706481 ^ var6;
                              return var3;
                           case 1436194507:
                              break;
                           case 2057187771:
                           default:
                              do {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1399492911) {
                                 }
                              } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != (1604095906 ^ var6));

                              int var10000 = 931786378 ^ var6;
                              throw new IllegalAccessException("double");
                        }
                     }
                  }
                  break label128;
               }
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1130729147) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != (1595487660 ^ var6));

            int var14 = 1769257012 ^ var6;
            throw new IllegalAccessException("double");
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1548217429) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1365902824 ^ var6)) {
               int var11 = 1548731117 ^ var6;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1822130575 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (1629667237 ^ var6)) {
                  var11 = 1987367088 ^ var6;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -564718111 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == (395079199 ^ var6)) {
                     var11 = 123010617 ^ var6;
                     throw new IOException();
                  }
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 373533698) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1221740447);

         throw new RuntimeException("double");
      }
   }

   private static ControllerEnvironment m3084() throws ReflectiveOperationException {
      int var15 = 1248448949;
      Class var3 = Class.forName(gmnqjfygwm(m3090(), m3088(), var15));
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 1397657002) {
         var15 = 1708838753;
         Constructor[] var4 = var3.getDeclaredConstructors();
         byte var1 = 0;
         Constructor var2 = var4[var1];
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 785808139) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 785808139) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 2043663106);

            throw new IOException("double");
         }

         var15 = 2113273383;
         boolean var10 = true;
         var2.setAccessible(var10);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -273682117) {
            Object[] var12 = new Object[0];
            return (ControllerEnvironment)var2.newInstance(var12);
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) != 1397657002) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (37387849 ^ var15)) {
            int var10000 = 1120341771 ^ var15;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == 767948472 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (1161308131 ^ var15)) {
               var10000 = 1562573383 ^ var15;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == -273682117 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var15) == (180551700 ^ var15)) {
                  var10000 = 195989218 ^ var15;
                  throw new IOException();
               }
            }
         }
      }
   }

   private static Controller[] m3085() throws ReflectiveOperationException {
      int var34 = 1248487936;
      java.util.logging.Logger var2 = java.util.logging.Logger.getLogger(ControllerEnvironment.class.getName());
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1397968898) {
         var34 = 128310499;
         Level var3 = null;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1026483992) {
            var34 = 1806499427;
            byte var4 = 0;
            label404:
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1567093531) {
               var34 = 1928559288;

               label432: {
                  label392: {
                     label391: {
                        label433: {
                           label389: {
                              label409: {
                                 label410: {
                                    try {
                                       Level var14 = var2.getLevel();
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1751394877) {
                                          break label409;
                                       }

                                       var34 = 922221202;
                                       var3 = var14;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1212164975) {
                                          break label389;
                                       }

                                       var34 = 547522574;
                                       Level var1 = Level.WARNING;
                                       var2.setLevel(var1);
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 85213297) {
                                          break label433;
                                       }

                                       var34 = 328194007;
                                       byte var16 = 1;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1669415240) {
                                          break label433;
                                       }

                                       var34 = 1701978909;
                                       var4 = var16;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 730929387) {
                                          break label433;
                                       }
                                    } catch (SecurityException var42) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var34)) {
                                          case -1751394877:
                                             var34 = 1238855354 ^ var34;
                                             break;
                                          case -1669415240:
                                             var34 = 682345429 ^ var34;
                                             break;
                                          case -1212164975:
                                             var34 = 231992976 ^ var34;
                                             break;
                                          case 85213297:
                                             var34 = 461806604 ^ var34;
                                             break;
                                          case 730929387:
                                             var34 = 1582708511 ^ var34;
                                             break;
                                          default:
                                             throw new IOException("Error in hash");
                                       }

                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -652173295) {
                                          break label391;
                                       }

                                       var34 = 633614136 ^ var34;
                                       break label410;
                                    }

                                    var34 = 1350442439;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -2081362374) {
                                       break label433;
                                    }

                                    var34 = m3107(var34, 1277759532);

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34) != 115914400) {
                                          throw null;
                                       }

                                       throw new RuntimeException();
                                    } catch (RuntimeException var37) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var34)) {
                                          case -1189395703:
                                             var34 = m3107(var34, 217430024);
                                             break;
                                          case -491229352:
                                             var34 = 662822274 ^ var34;
                                             break;
                                          default:
                                             throw new RuntimeException("Error in hash");
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -558464183) {
                                       break label433;
                                    }

                                    var34 = m3107(var34, 624356179);
                                 }

                                 Controller[] var5;
                                 try {
                                    var5 = m3084().getControllers();
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -150873648) {
                                       break label392;
                                    }
                                 } catch (Throwable var41) {
                                    Throwable var10000 = var41;
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var34)) {
                                       case -150873648:
                                          var34 = m3107(var34, 1223117319);

                                          Throwable var7;
                                          while (true) {
                                             try {
                                                var7 = var10000;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1338275350) {
                                                   break label432;
                                                }
                                                break;
                                             } catch (Throwable var39) {
                                                var10000 = var39;
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var34)) {
                                                   case -1338275350:
                                                      var34 = m3107(var34, 0);
                                                      break;
                                                   default:
                                                      throw new IOException("Error in hash");
                                                }
                                             }
                                          }

                                          var34 = 1349083136 ^ var34;
                                          if (var4 == (107876669 ^ var34)) {
                                             int var58 = 829479272 ^ var34;
                                             throw var7;
                                          }

                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 863013352) {
                                             break label404;
                                          }

                                          var34 = 1096211958 ^ var34;

                                          try {
                                             var2.setLevel(var3);
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 969303642) {
                                                break label433;
                                             }
                                          } catch (SecurityException var38) {
                                             switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var34)) {
                                                case 969303642:
                                                   var34 = m3107(var34, 194216468);
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1700427514) {
                                                      do {
                                                         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1700427514) {
                                                         }
                                                      } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != (1805550017 ^ var34));

                                                      int var53 = 1058032619 ^ var34;
                                                      throw new RuntimeException("double");
                                                   }

                                                   int var52 = 2075494026 ^ var34;
                                                   throw var7;
                                                default:
                                                   throw new IllegalAccessException("Error in hash");
                                             }
                                          }

                                          var34 ^= 1384116549;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1439044496) {
                                             var34 = 1838092371 ^ var34;

                                             try {
                                                if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34) != 168009748) {
                                                   throw null;
                                                }

                                                throw new IOException();
                                             } catch (IOException var36) {
                                                switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var34)) {
                                                   case -1242043359:
                                                      var34 = 1906871337 ^ var34;
                                                      break;
                                                   case -968790293:
                                                      var34 = 1071537264 ^ var34;
                                                      break;
                                                   default:
                                                      throw new IllegalAccessException("Error in hash");
                                                }
                                             }

                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 951291242) {
                                                m3107(var34, 1879620088);
                                                throw var7;
                                             }
                                          }
                                          break label433;
                                       default:
                                          throw new RuntimeException("Error in hash");
                                    }
                                 }

                                 var34 ^= 1454628079;
                                 if (var4 == (1213458389 ^ var34)) {
                                    while (true) {
                                       switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34)) {
                                          case 203610495:
                                             int var69 = 2133105534 ^ var34;
                                             return var5;
                                          case 295481085:
                                             break;
                                          case 785118549:
                                             return var5;
                                          case 1357711860:
                                          default:
                                             break label392;
                                       }
                                    }
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1117732522) {
                                    do {
                                       while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1117732522) {
                                       }
                                    } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != (995851743 ^ var34));

                                    int var68 = 1270458 ^ var34;
                                    throw new IOException("double");
                                 }

                                 var34 = 1882645776 ^ var34;

                                 try {
                                    var2.setLevel(var3);
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1020783063) {
                                       break label391;
                                    }
                                 } catch (SecurityException var40) {
                                    switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var34)) {
                                       case -1020783063:
                                          var34 = m3107(var34, 545740658);
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -955077192) {
                                             do {
                                                while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -955077192) {
                                                }
                                             } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != (2119665472 ^ var34));

                                             int var62 = 689302810 ^ var34;
                                             throw new IllegalAccessException("double");
                                          }

                                          int var61 = 798304540 ^ var34;
                                          return var5;
                                       default:
                                          throw new RuntimeException("Error in hash");
                                    }
                                 }

                                 var34 = 1376417192 ^ var34;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1400617835) {
                                    var34 = 2128056219 ^ var34;

                                    try {
                                       if (mpmpknulvboktiny.qfpvatzwgxgvduzz(var34) != 136738532) {
                                          throw null;
                                       }

                                       throw new IllegalAccessException();
                                    } catch (IllegalAccessException var35) {
                                       switch (mpmpknulvboktiny.ahxvvthgdzcvrksh(var34)) {
                                          case -1513633872:
                                             var34 = 1198291028 ^ var34;
                                             break;
                                          case 695406810:
                                             var34 = 385540793 ^ var34;
                                             break;
                                          default:
                                             throw new IOException("Error in hash");
                                       }
                                    }

                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1633417966) {
                                       int var63 = 1688468489 ^ var34;
                                       return var5;
                                    }
                                    break label391;
                                 }
                              }

                              while (true) {
                                 while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1400617835) {
                                 }

                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1196404317 ^ var34)) {
                                    int var82 = 1508329439 ^ var34;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1751394877
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1218296308 ^ var34)) {
                                       var82 = 1010568285 ^ var34;
                                       throw new IOException("double");
                                    }
                                 }
                              }
                           }

                           do {
                              while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1212164975) {
                              }
                           } while (
                              mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 953952069
                                 || mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -491229352
                                 || mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 2052455883
                           );

                           throw new RuntimeException("double");
                        }

                        while (true) {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1669415240) {
                           }

                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (35710835 ^ var34)) {
                              int var71 = 1045859220 ^ var34;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 951291242 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1453413593 ^ var34)) {
                                 var71 = 1092275310 ^ var34;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -2081362374 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (835132477 ^ var34)
                                    )
                                  {
                                    var71 = 936898706 ^ var34;
                                    if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 695406810
                                       && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (2062366112 ^ var34)) {
                                       var71 = 1365369288 ^ var34;
                                       if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1191820631
                                          && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (2132866653 ^ var34)) {
                                          var71 = 1375984799 ^ var34;
                                          if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1439044496
                                             && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (489159404 ^ var34)) {
                                             var71 = 1584045464 ^ var34;
                                             if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 730929387
                                                && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1889032526 ^ var34)) {
                                                var71 = 1708417997 ^ var34;
                                                if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 85213297
                                                   && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1152555517 ^ var34)) {
                                                   var71 = 1427212380 ^ var34;
                                                   if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 969303642
                                                      && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1132993072 ^ var34)) {
                                                      var71 = 1975414749 ^ var34;
                                                      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1145313959
                                                         && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1034160465 ^ var34)) {
                                                         var71 = 501452605 ^ var34;
                                                         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -558464183
                                                            && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (606144786 ^ var34)) {
                                                            var71 = 1570142582 ^ var34;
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
                     }

                     while (true) {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -1633417966) {
                        }

                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1863316950 ^ var34)) {
                           int var64 = 2021042530 ^ var34;
                           if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1513633872 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (407007773 ^ var34)) {
                              var64 = 1792149175 ^ var34;
                              if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -652173295 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1224235479 ^ var34)) {
                                 var64 = 333201761 ^ var34;
                                 if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1020783063 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (944413269 ^ var34)
                                    )
                                  {
                                    var64 = 2047958182 ^ var34;
                                    throw new RuntimeException("double");
                                 }
                              }
                           }
                        }
                     }
                  }

                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -150873648) {
                     }
                  } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != (1224805230 ^ var34));

                  int var70 = 1979000131 ^ var34;
                  throw new RuntimeException("double");
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != -968790293) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1973390802 ^ var34)) {
                     int var59 = 970864182 ^ var34;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == -1338275350 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (940240537 ^ var34)) {
                        var59 = 1692928463 ^ var34;
                        throw new RuntimeException("double");
                     }
                  }
               }
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) != 1567093531) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1866517506 ^ var34)) {
            int var54 = 331610822 ^ var34;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1026483992 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (748784093 ^ var34)) {
               var54 = 2028225788 ^ var34;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 1397968898 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (1090007301 ^ var34)) {
                  var54 = 33980592 ^ var34;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == 863013352 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var34) == (849911956 ^ var34)) {
                     var54 = 80444262 ^ var34;
                     throw new RuntimeException("double");
                  }
               }
            }
         }
      }
   }

   private void m3086(String var1) {
      int var11 = 1439279960;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1370662206) {
         var11 = 778121164;
         if (!this.f2955.isEnabled()) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1930002017) {
               return;
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1930002017) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1770752667);

            throw new IllegalAccessException("double");
         }

         var11 = m3107(var11, 571596402);
         Minecraft var6 = mc;
         Runnable var8 = () -> {
            int var11x = 1896955127;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11x) == -2004228165) {
               var11x = 1850806303;
               StringBuilder var1x = new StringBuilder();
               String var6x = gmnqjfygwm(m3091(), m3088(), var11x);
               StringBuilder var2 = var1x.append(var6x);
               StringBuilder var3 = var2.append(var1);
               String var8x = gmnqjfygwm(m3092(), m3088(), var11x);
               C129.print(var3.append(var8x).toString());
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11x) != 1921548539) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var11x) != 951442338
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11x) != -2004228165
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11x) != 1182878822
               );

               throw new IllegalAccessException();
            }
         };
         var6.addScheduledTask(var8);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1669828080) {
            int var16 = 736355191 ^ var11;
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 1016632905) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1989230381 ^ var11)) {
            int var10000 = 1953320505 ^ var11;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1370662206 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (138507777 ^ var11)) {
               var10000 = 1157235716 ^ var11;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 1669828080 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (169092381 ^ var11)) {
                  var10000 = 1182327701 ^ var11;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == -1265890975 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == (1990345905 ^ var11)) {
                     var10000 = 1832306346 ^ var11;
                     throw new RuntimeException();
                  }
               }
            }
         }
      }
   }

   static {
      f2963[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
      f2963[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
      f2963[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
      f2963[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
      f2963[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
      f2963[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
      f2963[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
      f2963[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
      f2963[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
      f2963[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
      f2963[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
      f2963[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
      f2963[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
      f2963[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
      f2963[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
      int var3 = new Random(2990732175848041224L).nextInt();
      f2961 = 70325817 ^ var3;
   }

   public static String gmnqjfygwm(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m3088() {
      return new byte[]{32, 2, 75, 31, 115, 34, 94, 24, 84, 46, 65, 120, 2, 105, 14, 52, 78, 3, 32, 41, 89, 9, 51, 25, 70, 52, 20, 85, 4, 102};
   }

   private static byte[] m3089() {
      return new byte[]{-17, -49, 124, 70, 74, 98, 105, 76, 98, 105, 112, 30, 53, 51, 55, 98, 121, 81, 22, 109};
   }

   private static byte[] m3090() {
      return new byte[]{
         -17,
         -49,
         127,
         73,
         71,
         115,
         102,
         85,
         96,
         57,
         112,
         32,
         54,
         48,
         58,
         118,
         118,
         91,
         20,
         62,
         104,
         92,
         7,
         64,
         114,
         109,
         44,
         9,
         48,
         44,
         17,
         30,
         127,
         78,
         71,
         120,
         102,
         81,
         96,
         98,
         112,
         62,
         54,
         127,
         58,
         68,
         118,
         95,
         20,
         118,
         104,
         90,
         7,
         84,
         114,
         108,
         44,
         24,
         48,
         28,
         17,
         95,
         127,
         73,
         71,
         98,
         102,
         83,
         96,
         120,
         112,
         38,
         54,
         61,
         58,
         101,
         118,
         72,
         20,
         85,
         104,
         85,
         7,
         87,
         114,
         105,
         44,
         30,
         48,
         48,
         17,
         94,
         127,
         74,
         71,
         115,
         102,
         79,
         96,
         99
      };
   }

   private static byte[] m3091() {
      return new byte[]{-17, -59, 126, 107, 75, 119, 104, 71, 100, 124, 112, 57, 55, 11, 54, 97, 120, 93, 16, 117, 104, 71, 6, 76, 126, 118, 34, 70};
   }

   private static byte[] m3092() {
      return new byte[]{-17, -59, 126, 1};
   }

   private static byte[] m3093() {
      return new byte[]{-17, -54, 127, 125, 67, 117, 108, 90, 97, 82, 112, 32, 54, 44, 62, 113, 124, 83, 21, 81, 104, 80, 7, 89, 118, 119, 38, 20};
   }

   private static byte[] m3094() {
      return new byte[]{-20, -52, 123, 99, 67, 117, 110, 115, 108, 112, 115, 45, 50, 31, 62, 105, 126, 86, 24, 121, 107, 65};
   }

   private static byte[] m3095() {
      return new byte[]{-17, -56, 115, 111, 71, 123, 103, 95, 103, 110, 112, 15, 58, 45, 58, 105, 119, 86, 19, 118, 104, 111, 11, 91, 114, 109, 45, 19, 55, 38};
   }

   private static byte[] m3096() {
      return new byte[]{-23, -50, 114, 102, 64, 124, 106, 106, 109, 117, 114, 40, 53, 57, 63, 107, 127, 126, 23, 127, 96, 82, 0, 73, 114, 124};
   }

   private static byte[] m3097() {
      return new byte[]{-20, -51, 125, 122, 70, 123, 109, 86, 108, 83, 115, 39, 52, 43, 59, 127, 125, 95, 24, 80, 107, 87, 5, 94, 115, 121, 39, 24};
   }

   private static byte[] m3098() {
      return new byte[]{
         -17, -59, 127, 97, 67, 124, 111, 105, 96, 115, 112, 54, 54, 60, 62, 107, 127, 79, 20, 117, 104, 67, 7, 80, 118, 65, 37, 8, 48, 57, 17, 91, 127, 86
      };
   }

   private static byte[] m3099() {
      return new byte[]{-17, -50, 122, 98, 67, 124, 109, 102, 102, 99, 112, 38, 51, 42, 62, 65, 125, 82, 18, 125, 104, 91, 2, 83};
   }

   private static byte[] m3100() {
      return new byte[]{
         -23,
         -50,
         115,
         93,
         68,
         127,
         105,
         93,
         99,
         126,
         121,
         41,
         53,
         63,
         57,
         108,
         121,
         89,
         24,
         119,
         110,
         86,
         4,
         15,
         113,
         110,
         44,
         11,
         51,
         46,
         23,
         65,
         124,
         88,
         75,
         50,
         105,
         68,
         99,
         125,
         118,
         61,
         58,
         48,
         57,
         111,
         121,
         80,
         23,
         105
      };
   }

   private static byte[] m3101() {
      return new byte[]{-26, -54, 123, 66, 71, 121, 107, 65, 96, 116, 118, 36, 58, 56, 59, 101};
   }

   private static byte[] m3102() {
      return new byte[]{-17, -54, 126, 76, 75, 121, 107, 90, 96, 127, 112, 45, 55, 50, 54, 99, 123, 86};
   }

   private static byte[] m3103() {
      return new byte[]{-23, -53, 124, 76, 75, 117, 111, 84, 103, 119, 119, 43, 55, 113, 54, 104, 119, 95, 23, 106, 110, 79, 11, 68};
   }

   private static byte[] m3104() {
      return new byte[]{
         -17,
         -52,
         124,
         67,
         67,
         124,
         104,
         84,
         102,
         111,
         112,
         44,
         53,
         120,
         62,
         97,
         120,
         83,
         18,
         104,
         104,
         91,
         4,
         71,
         118,
         107,
         34,
         2,
         54,
         49,
         17,
         80,
         124,
         90,
         67,
         118,
         104,
         69,
         102,
         48,
         112,
         105,
         53,
         42,
         62,
         96,
         120,
         73,
         18,
         120,
         104,
         89,
         4,
         70,
         118,
         107,
         34,
         5,
         54,
         58,
         17,
         84
      };
   }

   private static byte[] m3105() {
      return new byte[]{
         -20,
         -56,
         123,
         127,
         65,
         123,
         103,
         91,
         102,
         59,
         113,
         39,
         48,
         62,
         55,
         117,
         124,
         69,
         16,
         126,
         107,
         17,
         10,
         68,
         116,
         111,
         36,
         23,
         54,
         43,
         25,
         66,
         121,
         10,
         67,
         96,
         108,
         79,
         109,
         118,
         115,
         33,
         50,
         50,
         60,
         98,
         119,
         80,
         18,
         60,
         105,
         93,
         1,
         64,
         127,
         105,
         38,
         12,
         52,
         49,
         18,
         94
      };
   }

   private static byte[] m3106() {
      return new byte[]{
         -17,
         -50,
         124,
         108,
         75,
         113,
         105,
         69,
         102,
         115,
         114,
         42,
         55,
         53,
         60,
         35,
         122,
         69,
         17,
         117,
         110,
         28,
         11,
         72,
         113,
         114,
         38,
         1,
         55,
         48,
         21,
         78,
         121,
         77,
         71,
         48,
         111,
         97,
         99,
         82,
         121,
         36,
         53,
         45,
         60,
         112,
         125,
         64,
         21,
         49,
         107,
         93,
         7,
         68,
         119,
         105,
         35,
         20,
         60,
         38,
         23,
         89,
         121,
         66,
         64,
         121,
         107,
         69,
         102,
         107,
         117,
         106,
         51,
         63,
         57,
         111,
         118,
         71,
         23,
         116,
         107,
         74,
         0,
         65,
         115,
         98,
         38,
         15,
         48,
         49,
         17,
         95,
         124,
         94,
         75,
         48,
         105,
         74,
         102,
         112,
         114,
         61,
         55,
         113,
         60,
         113,
         122,
         80,
         17,
         109,
         110,
         28,
         11,
         70,
         113,
         111,
         38,
         17,
         55,
         34,
         21,
         95,
         121,
         8,
         71,
         121,
         111,
         69,
         99,
         107,
         121,
         63,
         53,
         41
      };
   }

   private static int m3107(int var0, int var1) {
      return var1 ^ var0;
   }

   private static final class RawMouseHelper extends MouseHelper {
      private final C136 f768;
      private static int f769;
      private transient int f770;
      private static String f771 = ByteBuffer.wrap(m588()).asCharBuffer().toString();
      private static String[] f772 = new String[13];

      private RawMouseHelper(C136 var1) {
         int var7 = 473226462;
         super();
         m589(var7, 870353492);
         this.f770 = 1607095542 ^ f769;
         this.f768 = var1;
      }

      @Override
      public void mouseXYChange() {
         int var19;
         label81: {
            label80: {
               var19 = 1364046751;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1972527878) {
                  var19 = 351776669;
                  int[] var4 = C136.access$100(this.f768);
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -1480753944) {
                     break label80;
                  }

                  var19 = 1540293040;
                  if (var4 != null) {
                     label74:
                     while (true) {
                        switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var19)) {
                           case 31541386:
                              var19 = 350306998;
                           case 790013708:
                              break label74;
                           case 1840240521:
                           default:
                              break label80;
                           case 2080284575:
                        }
                     }

                     byte var3 = (byte)(350306998 ^ var19);
                     int var11 = var4[var3];
                     this.deltaX = var11;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1492511312) {
                        var19 = 1921371128 ^ var19;
                        byte var15 = (byte)(1717864783 ^ var19);
                        int var14 = -var4[var15];
                        this.deltaY = var14;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == 858016371) {
                           int var24 = 1530773566 ^ var19;
                           return;
                        }
                        break label81;
                     }
                     break label80;
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -562557566) {
                     var19 = 935967171;
                     super.mouseXYChange();
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1102197223) {
                        return;
                     }
                     break label81;
                  }
               }

               while (true) {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -355841151) {
                  }

                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1559779712 ^ var19)) {
                     int var10000 = 657591319 ^ var19;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1972527878 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1214928733 ^ var19)) {
                        var10000 = 196311272 ^ var19;
                        if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -562557566 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (828244371 ^ var19)) {
                           var10000 = 284856724 ^ var19;
                           throw new IOException("double");
                        }
                     }
                  }
               }
            }

            while (true) {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != -2021359224) {
               }

               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1005678415 ^ var19)) {
                  int var25 = 1609801913 ^ var19;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1480753944 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (52700488 ^ var19)) {
                     var25 = 1123827268 ^ var19;
                     if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1492511312 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1519093379 ^ var19)) {
                        var25 = 281011792 ^ var19;
                        throw new IllegalAccessException();
                     }
                  }
               }
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) != 858016371) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (1196738157 ^ var19)) {
               int var22 = 1847952916 ^ var19;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == -1102197223 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var19) == (335803872 ^ var19)) {
                  var22 = 413060869 ^ var19;
                  throw new IOException("double");
               }
            }
         }
      }

      static {
         f772[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
         f772[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
         f772[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
         f772[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
         f772[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
         f772[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
         f772[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
         f772[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
         f772[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
         f772[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
         f772[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
         f772[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
         f772[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
         int var3 = new Random(2078013709945660708L).nextInt();
         f769 = 1267532913 ^ var3;
      }

      public static String smrguppndi(byte[] var0, int var1) {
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
         String var29 = f771;
         int var84 = var10 + var9;
         String var30 = var29.substring(var10, var84);
         Charset var64 = StandardCharsets.UTF_16BE;
         byte[] var11 = var30.getBytes(var64);
         int var12 = 0;

         while (true) {
            int var66 = var11.length;
            if (var12 >= var66) {
               Charset var89 = StandardCharsets.UTF_16BE;
               return new String(var11, var89);
            }

            byte var86 = var11[var12];
            int var93 = var8.length;
            int var92 = var12 % var93;
            byte var91 = var8[var92];
            byte var88 = (byte)(var86 ^ var91);
            var11[var12] = var88;
            var12++;
         }
      }

      private static byte[] m588() {
         return new byte[0];
      }

      private static int m589(int var0, int var1) {
         return var0 ^ var1;
      }
   }
}
